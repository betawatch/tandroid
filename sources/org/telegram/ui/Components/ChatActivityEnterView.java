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
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ChatActivityEnterView extends FrameLayout implements m28, b5b, zmb, txb, zf4, ypd {
    public static long r9 = 0;
    public static float s9 = 0.0f;
    public static WeakReference t9 = null;
    public static WeakReference u9 = null;
    public static LinearGradient v9 = null;
    public static float w9 = Float.NaN;
    public static float x9;
    public static boolean y9;
    public static final c93 z9 = new c93(0.3d, 0.0d, 0.15d, 1.0d);
    public float A0;
    public boolean A1;
    public final ImageView A2;
    public boolean A3;
    public boolean A4;
    public eo0 A5;
    public qd A6;
    public final Paint A7;
    public final Paint A8;
    public boolean B0;
    public float B1;
    public xz1 B2;
    public boolean B3;
    public final g B4;
    public final nch B5;
    public eu3 B6;
    private final Path B7;
    public float B8;
    public boolean C0;
    public float C1;
    public pz1 C2;
    public boolean C3;
    public final pp C4;
    public boolean C5;
    public int C6;
    private final Path C7;
    public final int[] C8;
    public boolean D0;
    public float D1;
    public boolean D2;
    public int D3;
    public final Paint D4;
    public u02 D5;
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
    public yz1 F6;
    public long F7;
    public boolean F8;
    public boolean G0;
    public boolean G1;
    public l G2;
    public final Activity G3;
    public Drawable G4;
    public qi9 G5;
    public long G6;
    public boolean G7;
    public long G8;
    public float H;
    public boolean H0;
    public boolean H1;
    public final vz1 H2;
    public final qx1 H3;
    public Drawable H4;
    public qi9 H5;
    public long H6;
    public boolean H7;
    public Paint H8;
    public float I;
    public o02 I0;
    public long I1;
    public final Paint I2;
    public long I3;
    public Drawable I4;
    public ValueAnimator I5;
    public ls5 I6;
    public float I7;
    public Paint I8;
    public float J;
    public final z12 J0;
    public c93 J1;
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
    public ey1 K2;
    public byte K3;
    public final Rect K4;
    public float K5;
    public final int[] K6;
    public float K7;
    public final ArrayList K8;
    public float L;
    public az1 L0;
    public boolean L1;
    public int L2;
    public hh7 L3;
    public final Rect L4;
    public long L5;
    public final int[] L6;
    public float L7;
    public int L8;
    public float M;
    public final sla M0;
    public boolean M1;
    public kr9 M2;
    public hh7 M3;
    public Drawable M4;
    public int M5;
    public final RectF M6;
    public float M7;
    public int M8;
    public boolean N;
    public final wz1 N0;
    public go0 N1;
    public Editable N2;
    public fx1 N3;
    public final bqd N4;
    public float N5;
    public qt3 N6;
    public ValueAnimator N7;
    public boolean N8;
    public TLRPC.UserFull O;
    public int O0;
    public eo0 O1;
    public boolean O2;
    public hh7 O3;
    public final boolean O4;
    public wdb O5;
    public final RectF O6;
    public ValueAnimator O7;
    public boolean O8;
    public ls5 P;
    public hj7 P0;
    public eo0 P1;
    public boolean P2;
    public TLRPC.WebPage P3;
    public final yz1 P4;
    public float P5;
    public ete P6;
    public ValueAnimator P7;
    public e10 P8;
    public ls5 Q;
    public long Q0;
    public final Paint Q1;
    public boolean Q2;
    public boolean Q3;
    public final kz1 Q4;
    public long Q5;
    public final RectF Q6;
    public ValueAnimator Q7;
    public w66 Q8;
    public ls5 R;
    public j02 R0;
    public float R1;
    public hh7 R2;
    public s12 R3;
    public final kz1 R4;
    public Bitmap R5;
    public String R6;
    public ValueAnimator R7;
    public float R8;
    public boolean S;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout S0;
    public ValueAnimator S1;
    public boolean S2;
    public l12 S3;
    public final kz1 S4;
    public float S5;
    public boolean S6;
    public long S7;
    public long S8;
    public boolean T;
    public final ImageView T0;
    public final int[] T1;
    public TL_account.TL_businessChatLink T2;
    public TLRPC.TL_document T3;
    public final kz1 T4;
    public float T5;
    public boolean T6;
    public nje T7;
    public int T8;
    public int U;
    public final nz1 U0;
    public final int[] U1;
    public n12 U2;
    public String U3;
    public final kz1 U4;
    public float U5;
    public float U6;
    public n U7;
    public int U8;
    public k5 V;
    public final ImageView V0;
    public gte V1;
    public TLRPC.ChatFull V2;
    public hh7 V3;
    public boolean V4;
    public float V5;
    public ValueAnimator V6;
    public eo0 V7;
    public dv6 V8;
    public boolean W;
    public pz1 W0;
    public boolean W1;
    public boolean W2;
    public die W3;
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
    public i12 Y0;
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
    public final ey1 Z6;
    public final RectF Z7;
    public final LinearGradient Z8;
    public int a;
    public int a0;
    public boolean a1;
    public long a2;
    public boolean a3;
    public hh7 a4;
    public float a5;
    public boolean a6;
    public final yz1 a7;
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
    public final go b9;
    public c8 c;
    public az1 c0;
    public b22 c1;
    public SlideTextView c2;
    public boolean c3;
    public boolean c4;
    public float c5;
    public final Paint c6;
    public boolean c7;
    public final int[] c8;
    public final go c9;
    public LinearLayout d;
    public wk1 d0;
    public final a d1;
    public x12 d2;
    public boolean d3;
    public boolean d4;
    public float d5;
    public boolean d6;
    public qi9 d7;
    public final int[] d8;
    public m8f d9;
    public CharSequence e;
    public boolean e0;
    public boolean e1;
    public final c5b e2;
    public hh7 e3;
    public boolean e4;
    public float e5;
    public final ey1 e6;
    public final float[] e7;
    public Drawable e8;
    public t22 e9;
    public String f;
    public NumberTextView f0;
    public final uz1 f1;
    public ViewGroup f2;
    public TLRPC.TL_replyKeyboardMarkup f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public ValueAnimator f8;
    public final ag4 f9;
    public int g0;
    public boolean g1;
    public int g2;
    public int g3;
    public int g4;
    public float g5;
    public float g6;
    public final int[] g7;
    public Bitmap g8;
    public final bp0 g9;
    public float h;
    public int h0;
    public b6 h1;
    public final tqd h2;
    public boolean h3;
    public boolean h4;
    public float h5;
    public float h6;
    public boolean h7;
    public float h8;
    public final bp0 h9;
    public u83 i0;
    public lz1 i1;
    public ViewPropertyAnimator i2;
    public PowerManager.WakeLock i3;
    public boolean i4;
    public float i5;
    public float i6;
    public az1 i7;
    public ValueAnimator i8;
    public final bp0 i9;
    public Runnable j0;
    public zz1 j1;
    public final pz1 j2;
    public AnimatorSet j3;
    public final yz1 j4;
    public boolean j5;
    public float j6;
    public yc j7;
    public final Paint j8;
    public float j9;
    public boolean k0;
    public ti9 k1;
    public final ud k2;
    public AnimatorSet k3;
    public final yh0 k4;
    public long k5;
    public boolean k6;
    public boolean k7;
    public final RectF k8;
    public float k9;
    public boolean l0;
    public km9 l1;
    public final ImageView l2;
    public AnimatorSet l3;
    public final k02 l4;
    public boolean l5;
    public boolean l6;
    public final ey1 l7;
    public final RectF l8;
    public float l9;
    public String m0;
    public mt3 m1;
    public final ImageView m2;
    public AnimatorSet m3;
    public final b m4;
    public boolean m5;
    public boolean m6;
    public final go m7;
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
    public final go n7;
    private final Path n8;
    public final int[] n9;
    public vx1 o0;
    public boolean o1;
    public ImageView o2;
    public boolean o3;
    public final Paint o4;
    public long o5;
    public final Paint o6;
    public final gc o7;
    public ArrayList o8;
    public boolean o9;
    public yr0 p0;
    public boolean p1;
    public pz1 p2;
    public int p3;
    public boolean p4;
    public boolean p5;
    public float p6;
    public boolean p7;
    public boolean p8;
    public int p9;
    public m02 q0;
    public boolean q1;
    public final lz1 q2;
    public int q3;
    public boolean q4;
    public ValueAnimator q5;
    public boolean q6;
    public boolean q7;
    public final Paint q8;
    public int q9;
    public float r;
    public xr0 r0;
    public boolean r1;
    public final lz1 r2;
    public boolean r3;
    public boolean r4;
    public final TextPaint r5;
    public final ey1 r6;
    public final gr2[] r7;
    public final Rect r8;
    public float s;
    public boolean s0;
    public Drawable s1;
    public final lz1 s2;
    public int s3;
    public boolean s4;
    public final Paint s5;
    public c8 s6;
    public long s7;
    public final RectF s8;
    public jpa t0;
    public final az1 t1;
    public final ImageView t2;
    public final boolean t3;
    public AnimatorSet t4;
    public final Paint t5;
    public ArrayList t6;
    public byte t7;
    public qi9 t8;
    public e02 u0;
    public xse u1;
    public f0a u2;
    public long u3;
    public float u4;
    private final Path u5;
    public boolean u6;
    public byte u7;
    public long u8;
    public ey1 v0;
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
    public j6c w2;
    public float w3;
    public boolean w4;
    public final RectF w5;
    public boolean w6;
    public boolean w7;
    public Bitmap w8;
    public Runnable x;
    public int x0;
    public float x1;
    public wz1 x2;
    public boolean x3;
    public AnimatedArrowDrawable x4;
    public final int[] x5;
    public boolean x6;
    public final TextPaint x7;
    public long x8;
    public float y;
    public ey1 y0;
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
    public f12 z2;
    public boolean z3;
    public boolean z4;
    public eo0 z5;
    public s65 z6;
    public final Paint z7;
    public final RectF z8;

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        public final dn0 h;
        public final float[] h0;
        public final float[] i0;
        public final int[] j0;
        public float k0;
        public float l0;
        public long m0;
        public final dn0 n;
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
            dn0 dn0Var = new dn0(11, 360928);
            this.h = dn0Var;
            dn0 dn0Var2 = new dn0(12, 360928);
            this.n = dn0Var2;
            this.r = an.O(41.0f);
            this.s = an.M(30.0f);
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
            dme.l(this, mVar);
            dn0Var.a = an.M(47.0f);
            dn0Var.b = an.M(55.0f);
            dn0Var.b();
            dn0Var2.a = an.M(47.0f);
            dn0Var2.b = an.M(55.0f);
            dn0Var2.b();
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
            return i < 0.5f ? uwb.C(i, 4.0f, i, i) : 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return wr1.f(i, i, i, 1.0f);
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
            bqd bqdVar = chatActivityEnterView.N4;
            if (chatActivityEnterView.G4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            chatActivityEnterView.G4 = mutate;
            int i = fqd.Nf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hrd.x(this, mutate, i, bqdVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.input_video_pressed).mutate();
            chatActivityEnterView.H4 = mutate2;
            hrd.x(this, mutate2, i, bqdVar, mode);
            Drawable mutate3 = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            chatActivityEnterView.I4 = mutate3;
            hrd.x(this, mutate3, i, bqdVar, mode);
            Drawable mutate4 = getResources().getDrawable(R.drawable.input_mic).mutate();
            chatActivityEnterView.E4 = mutate4;
            int i2 = fqd.Fl;
            hrd.x(this, mutate4, i2, bqdVar, mode);
            Drawable mutate5 = getResources().getDrawable(R.drawable.input_video).mutate();
            chatActivityEnterView.F4 = mutate5;
            hrd.x(this, mutate5, i2, bqdVar, mode);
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
                        drawable.setAlpha(q28.d4);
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
            float min = Math.min(measuredHeight - y, an.M(32.0f));
            float f16 = (y + measuredHeight) / 2.0f;
            float O = an.O(19.0f);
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
                    f4 = ((aVar.getWidth() + (r9[0] - iArr5[0])) - an.O(3.0f)) - O;
                    f5 = ((aVar.getHeight() + (r9[1] - iArr5[1])) - an.O(3.0f)) - O;
                }
                z = false;
            }
            float f18 = f(f13 / 0.62f);
            float f19 = f13 - 0.5f;
            float max = 0.56f * Math.max(0.0f, f19);
            float k = k(max, 5.2f);
            float k2 = k(max - 0.02f, 4.4f);
            float f20 = ((0.07f * k * (1.0f - f(f19 / 0.32f))) + 1.0f) * an.V1(f3, O, f18);
            float V1 = an.V1(f, f4, f18);
            float V12 = an.V1(f2, f5, f18);
            float g = g(f13 / 0.58f);
            float f21 = f13 / 0.5f;
            float B = uwb.B(k2, 0.09f, 1.0f, an.V1(Math.min(min, f20 * 1.1f) * 0.8f, min, g(f21)));
            float M = an.M(16.0f);
            if (f13 < 0.5f) {
                f6 = B;
                cos = an.V1(V1 - (f20 * 0.35f), x2 - M, g(f21));
            } else {
                f6 = B;
                cos = x2 - (M * ((float) (Math.cos(((max * 3.141592653589793d) * 2.0d) * 2.6d) * Math.exp((-max) * 13.0f))));
            }
            float V13 = an.V1((V1 - (f20 * 0.35f)) - f6, x, f((f13 - 0.16f) / 0.6f)) - (an.M(5.0f) * k2);
            float V14 = an.V1(V12, f16, g);
            float min2 = Math.min(V13, cos - f6);
            float f22 = f6 / 2.0f;
            RectF rectF = this.e0;
            rectF.set(min2, V14 - f22, cos, V14 + f22);
            int f23 = fr2.f(f((f13 - 0.6f) / 0.4f), chatActivityEnterView.M0(fqd.Of), chatActivityEnterView.M0(fqd.Je));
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
                float max2 = Math.max(an.O(0.6f), 0.85f * f22 * ((float) Math.pow(1.0d - Math.pow(f21, 1.4d), 1.2d)));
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
                    path2.cubicTo(an.V1(cos2, f26, 0.55f), an.V1(sin, f28, 0.9f), an.V1(f26, cos2, 0.3f), f28, f26, f28);
                    path2.cubicTo(an.V1(f26, cos3, 0.3f), f28, an.V1(cos3, f26, 0.55f), an.V1(sin3, f28, 0.9f), cos3, sin3);
                    path2.lineTo(cos3, sin4);
                    float f29 = f27 + max2;
                    path2.cubicTo(an.V1(cos3, f26, 0.55f), an.V1(sin4, f29, 0.9f), an.V1(f26, cos3, 0.3f), f29, f26, f29);
                    path2.cubicTo(an.V1(f26, cos2, 0.3f), f29, an.V1(cos2, f26, 0.55f), an.V1(sin2, f29, 0.9f), cos2, sin2);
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
                km9 km9Var = chatActivityEnterView.l1;
                float g2 = (g(f19 / 0.5f) * 0.65f) + 0.35f;
                km9Var.T.set(rectF2);
                km9Var.U = g2;
                km9Var.invalidate();
            } else {
                this.c0.addRoundRect(rectF, f22, f22, direction);
                km9 km9Var2 = chatActivityEnterView.l1;
                km9Var2.T.set(rectF);
                km9Var2.U = -1.0f;
                km9Var2.invalidate();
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
                    centerX = an.V1(centerX, f33, f12);
                    f32 = an.V1(f32, f34, f12);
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
                km9 km9Var3 = chatActivityEnterView.l1;
                km9Var3.T.set(rectF2);
                km9Var3.U = f11;
                km9Var3.invalidate();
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
            int i = fqd.Of;
            paint.setColor(chatActivityEnterView.M0(i));
            this.h.d.setColor(fr2.p(chatActivityEnterView.M0(i), 38));
            this.n.d.setColor(fr2.p(chatActivityEnterView.M0(i), 76));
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
            vd2 I0;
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
            km9 km9Var;
            km9 km9Var2;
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
                            float V1 = an.V1(chatActivityEnterView.U5, chatActivityEnterView.V5, i4);
                            if (i4 < 1.0f) {
                                canvas.save();
                                canvas.translate(Math.min(currentAnimationTimeMillis, 0.09f) * chatActivityEnterView.P5, 0.0f);
                                canvas.clipRect(V1, chatActivityEnterView.T5, chatActivityEnterView.S5 + chatActivityEnterView.R5.getWidth(), chatActivityEnterView.T5 + chatActivityEnterView.R5.getHeight());
                                paint3.setAlpha((int) ((1.0f - ChatActivityEnterView.y3(0.015f, 0.09f, currentAnimationTimeMillis)) * 255.0f));
                                canvas.drawBitmap(chatActivityEnterView.R5, chatActivityEnterView.S5, chatActivityEnterView.T5, paint3);
                                canvas.restore();
                            }
                        }
                        wdb wdbVar = chatActivityEnterView.O5;
                        if (wdbVar != null && wdbVar.b(canvas, 1.0f)) {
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
                        if (!chatActivityEnterView.V2() || (chatActivityEnterView.H7 && AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.S7 < 480)) {
                            float measuredWidth = getMeasuredWidth() - an.N(26.0f);
                            float M2 = an.M(170.0f);
                            chatActivityEnterView.c3(false);
                            int[] iArr5 = chatActivityEnterView.d8;
                            getLocationInWindow(iArr5);
                            int[] iArr6 = chatActivityEnterView.c8;
                            chatActivityEnterView.getLocationInWindow(iArr6);
                            float f30 = iArr6[0] - iArr5[0];
                            float f31 = iArr6[1] - iArr5[1];
                            float f32 = chatActivityEnterView.J7;
                            float f33 = chatActivityEnterView.K7;
                            float O = an.O(45.0f);
                            RectF rectF = chatActivityEnterView.a8;
                            float V12 = an.V1(measuredWidth, rectF.centerX() + f30, f32);
                            float V13 = an.V1(M2, rectF.centerY() + f31, f32);
                            nje njeVar = chatActivityEnterView.T7;
                            if (njeVar == null) {
                                njeVar = new nje();
                                chatActivityEnterView.T7 = njeVar;
                            }
                            njeVar.a(V12, V13, an.V1(1.0f, 0.3f, f33), Utilities.i(1.0f - f33, 1.0f, 0.0f), chatActivityEnterView.M0(fqd.Je), canvas);
                            float f34 = O * 2.0f;
                            float V14 = an.V1(f34, an.M(38.0f), f33);
                            float V15 = an.V1(f34, an.M(38.0f), f33);
                            RectF rectF2 = chatActivityEnterView.E8;
                            float f35 = V14 / 2.0f;
                            float f36 = V15 / 2.0f;
                            rectF2.set(V12 - f35, V13 - f36, V12 + f35, V13 + f36);
                            chatActivityEnterView.X2(canvas, rectF2, an.V1(1.4f, 1.0f, f33), chatActivityEnterView.V2() ? chatActivityEnterView.M7 : 1.0f);
                            invalidate();
                            chatActivityEnterView.invalidate();
                        }
                        this.d = System.currentTimeMillis();
                    } else {
                        int measuredWidth2 = getMeasuredWidth() - an.N(26.0f);
                        int M3 = (int) (an.M(170.0f) + 0.0f);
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
                            if (!chatActivityEnterView.o3() || this.l0 > 0.0f) {
                                invalidate();
                            }
                        } else {
                            f = 0.0f;
                        }
                        float interpolation = chatActivityEnterView.l5 ? c93.g.getInterpolation(1.0f - chatActivityEnterView.a5) * 0.7f : (chatActivityEnterView.a5 * 0.3f) + 0.7f;
                        float f44 = this.s * this.a;
                        float f45 = this.r;
                        float f46 = (f44 + f45) * f39 * interpolation;
                        boolean o3 = chatActivityEnterView.o3();
                        if (o3) {
                            f46 = an.O(45.0f) * f39 * interpolation;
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
                                    C = rw2.C(f48, 0.38f, 0.25f, 0.0f);
                                }
                                this.e = Math.max(f27, ((chatActivityEnterView.g5 - 0.38f) - f28) / 0.37f);
                                c93 c93Var = c93.j;
                                float interpolation2 = c93Var.getInterpolation(f49);
                                float interpolation3 = c93Var.getInterpolation(C);
                                this.e = c93Var.getInterpolation(this.e);
                                float M4 = an.M(8.0f);
                                f4 = jl4.z(1.0f, interpolation3, ((an.M(16.0f) * interpolation2) + f46) - M4, M4);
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
                                        float M5 = an.M(19.0f);
                                        if (chatActivityEnterView.L0(fArr2)) {
                                            M5 = fArr2[i];
                                        }
                                        f11 = f6;
                                        f4 = an.V1(f4, M5, chatActivityEnterView.U6);
                                        if (this.e > 0.0f) {
                                            f12 = f8;
                                            paint4.setColor(fr2.f(this.e, chatActivityEnterView.M0(fqd.Of), chatActivityEnterView.M0(fqd.Vf)));
                                        } else {
                                            f12 = f8;
                                            paint4.setColor(chatActivityEnterView.M0(fqd.Of));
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
                                            int z8 = wr1.z(i5, measuredWidth2, drawable);
                                            fArr = fArr2;
                                            int y = wr1.y(i5, M3, drawable);
                                            f14 = f3;
                                            int w = wr1.w(i5, measuredWidth2, drawable);
                                            paint = paint4;
                                            int j = wr1.j(i5, M3, drawable);
                                            rect = rect3;
                                            rect.set(z8, y, w, j);
                                            if (drawable8 != null) {
                                                drawable8.setBounds(wr1.z(2, measuredWidth2, drawable8), wr1.y(2, M3, drawable8), wr1.w(2, measuredWidth2, drawable8), wr1.j(2, M3, drawable8));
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
                                            rect.set(measuredWidth2 - an.M(12.0f), M3 - an.M(12.0f), an.M(12.0f) + measuredWidth2, an.M(12.0f) + M3);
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
                                        e = gl6.e(360928);
                                        dn0 dn0Var = this.n;
                                        dn0 dn0Var2 = this.h;
                                        if (e) {
                                            dn0Var2.a = an.M(47.0f);
                                            f17 = 0.01f;
                                            dn0Var2.b = (an.M(15.0f) * 0.6f) + an.M(47.0f);
                                            dn0Var.a = an.M(50.0f);
                                            dn0Var.b = (an.M(f15) * 0.6f) + an.M(50.0f);
                                            dn0Var.f(currentTimeMillis);
                                            dn0Var.e(dn0Var.t, 1.01f);
                                            dn0Var2.f(currentTimeMillis);
                                            dn0Var2.e(dn0Var2.t, 1.02f);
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
                                                f19 = 1.0f - c93.g.getInterpolation(Math.min(1.0f, f57));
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
                                                z2 = Build.VERSION.SDK_INT < 33 && (lVar = chatActivityEnterView.G2) != null && lVar.T0 && fqd.I.o() && an.B(chatActivityEnterView.M0(fqd.X5)) < 0.5f && (chatActivityEnterView.x3 || chatActivityEnterView.d5 != 0.0f || chatActivityEnterView.g5 != 0.0f || chatActivityEnterView.l5);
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
                                                        ete eteVar = chatActivityEnterView.P6;
                                                        if (eteVar == null) {
                                                            eteVar = new ete();
                                                            chatActivityEnterView.P6 = eteVar;
                                                        }
                                                        if (I0.h == null) {
                                                            I0.h = new z21((Object) chatActivityEnterView, (Object) I0, (byte) 20);
                                                        }
                                                        eteVar.e = uptimeMillis;
                                                        eteVar.c = 0.0f;
                                                        eteVar.d = uptimeMillis;
                                                        for (int i6 = 0; i6 < 160; i6++) {
                                                            eteVar.o[i6] = false;
                                                        }
                                                        eteVar.u = 0L;
                                                        eteVar.p = 0.0f;
                                                    }
                                                    float min = Math.min(50.0f, Math.max(0.0f, uptimeMillis - this.m0));
                                                    mt3 mt3Var = chatActivityEnterView.m1;
                                                    if (mt3Var == null || !mt3Var.q() || chatActivityEnterView.H1) {
                                                        drawable3 = drawable;
                                                    } else {
                                                        drawable3 = drawable;
                                                        this.o0 = wr1.v(min, f16, this.o0, 0.0f);
                                                    }
                                                    float c = c(f22) * c93.g.getInterpolation(c((uptimeMillis - this.n0) / 200.0f)) * this.o0;
                                                    if (c > 0.0f || this.l0 > 0.0f) {
                                                        I0.invalidate();
                                                    }
                                                    this.l0 = c;
                                                    this.m0 = uptimeMillis;
                                                }
                                                if (gl6.e(360928) && f14 != 1.0f && ((f11 < 0.4f || (chatActivityEnterView.H1 && f20 > f17)) && f24 > 0.0f && !chatActivityEnterView.l5)) {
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
                                                    z5 = jl4.z(!z4 ? 1.0f : 0.0f, f62, 0.18f, f62);
                                                    this.a0 = z5;
                                                    if (Math.abs((!z4 ? 1.0f : 0.0f) - z5) > f17) {
                                                        invalidate();
                                                    }
                                                    if (!o3 && !this.Q) {
                                                        float interpolation4 = c93.g.getInterpolation(this.L);
                                                        this.T = true;
                                                        this.U = i2 + chatActivityEnterView.n5;
                                                        this.V = f37;
                                                        this.W = f20 * chatActivityEnterView.Y4 * f21 * f24 * interpolation4;
                                                        if (this.L < 1.0f || this.l0 > 0.0f) {
                                                            invalidate();
                                                        }
                                                    } else if (!this.Q && this.a0 < 0.99f) {
                                                        float interpolation5 = (1.0f - this.a0) * c93.g.getInterpolation(this.L);
                                                        int save = canvas.save();
                                                        float A = uwb.A(dn0Var.t, 1.4f, 0.878f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation5);
                                                        canvas.scale(A, A, i2 + chatActivityEnterView.n5, f37);
                                                        dn0Var.a(i2 + chatActivityEnterView.n5, f37, canvas, dn0Var.d);
                                                        canvas.restoreToCount(save);
                                                        float A2 = uwb.A(dn0Var2.t, 1.4f, 0.926f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation5);
                                                        int save2 = canvas.save();
                                                        canvas.scale(A2, A2, i2 + chatActivityEnterView.n5, f37);
                                                        dn0Var2.a(i2 + chatActivityEnterView.n5, f37, canvas, dn0Var2.d);
                                                        canvas.restoreToCount(save2);
                                                    }
                                                }
                                                if (chatActivityEnterView.l5 && chatActivityEnterView.a5 < 1.0f) {
                                                    f4 = Math.max(f4, an.M(19.0f));
                                                }
                                                float f63 = f4;
                                                if (this.Q) {
                                                    paint2 = paint;
                                                    paint2.setAlpha((int) (this.H * f12));
                                                    if (chatActivityEnterView.Y4 == 1.0f) {
                                                        float f64 = chatActivityEnterView.g5;
                                                        boolean z9 = (f64 == 0.0f || !chatActivityEnterView.M1 || chatActivityEnterView.g1 || (km9Var2 = chatActivityEnterView.l1) == null || km9Var2.V) ? false : true;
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
                                                            } else if (chatActivityEnterView.g1 || this.e <= 0.0f || (km9Var = chatActivityEnterView.l1) == null || (chatActivityEnterView.M1 && km9Var.V)) {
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
                                                                for (View view = (View) km9Var.getParent(); view != getParent(); view = (View) view.getParent()) {
                                                                    i7 = (int) (view.getY() + i7);
                                                                    i8 = (int) (view.getX() + i8);
                                                                }
                                                                float f71 = i7;
                                                                float y2 = (km9Var.getY() + f71) - getY();
                                                                float y3 = ((km9Var.getY() + km9Var.getMeasuredHeight()) + f71) - getY();
                                                                float f72 = i8;
                                                                float x = (((km9Var.getX() + km9Var.getMeasuredWidth()) + f72) - getX()) - chatActivityEnterView.M;
                                                                float x2 = ((km9Var.getX() + f72) - getX()) + chatActivityEnterView.M;
                                                                rect2 = rect;
                                                                if (!chatActivityEnterView.g1) {
                                                                    km9Var.getMeasuredHeight();
                                                                }
                                                                float V16 = an.V1(f67, y2, this.e);
                                                                float V17 = an.V1(f66, y3, this.e);
                                                                float V18 = an.V1(f70, x2, this.e);
                                                                float V19 = an.V1(f69, x, this.e);
                                                                RectF rectF3 = this.w;
                                                                rectF3.set(V18, V16, V19, V17);
                                                                if (chatActivityEnterView.M1) {
                                                                    getLocationInWindow(iArr2);
                                                                    chatActivityEnterView.l1.getLocationInWindow(iArr);
                                                                    rectF3.offset(r2[0] - r4[0], r2[1] - r4[1]);
                                                                    km9 km9Var3 = chatActivityEnterView.l1;
                                                                    float f73 = this.e;
                                                                    km9Var3.T.set(rectF3);
                                                                    km9Var3.U = f73;
                                                                    km9Var3.invalidate();
                                                                } else {
                                                                    chatActivityEnterView.l1.a(canvas, rectF3, this.e);
                                                                }
                                                            }
                                                            if (z3) {
                                                                int save3 = canvas.save();
                                                                float f74 = f26 - f11;
                                                                canvas.translate(chatActivityEnterView.n5, 0.0f);
                                                                this.k0 = c((f63 - an.M(19.0f)) / Math.max(f26, f2 - an.M(19.0f)));
                                                                int h = (int) jl4.h(f26, f14, f74, 255.0f);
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
                                                                        int round = Math.round(an.V1(f77, f75, f79));
                                                                        int round2 = Math.round(an.V1(f78, f76, f79));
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
                                                                    float V110 = an.V1(0.6f, 1.0f, this.a0) * an.O(6.5f);
                                                                    Paint paint5 = this.b0;
                                                                    paint5.setColor(-1);
                                                                    paint5.setAlpha((int) (f81 * this.a0));
                                                                    RectF rectF4 = an.P;
                                                                    i3 = i2;
                                                                    float f82 = i3;
                                                                    rectF4.set(f82 - V110, f37 - V110, f82 + V110, V110 + f37);
                                                                    canvas.drawRoundRect(rectF4, an.O(3.0f), an.O(3.0f), paint5);
                                                                    drawable4 = drawable12;
                                                                }
                                                                canvas.restoreToCount(save3);
                                                                if (chatActivityEnterView.Y4 != 1.0f) {
                                                                    canvas.drawCircle(chatActivityEnterView.n5 + i3, f37, f63, paint2);
                                                                    float f83 = chatActivityEnterView.l5 ? 1.0f - chatActivityEnterView.a5 : 1.0f;
                                                                    int save4 = canvas.save();
                                                                    canvas.translate(chatActivityEnterView.n5, 0.0f);
                                                                    this.k0 = c((f63 - an.M(19.0f)) / Math.max(1.0f, f2 - an.M(19.0f)));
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
                                        if (gl6.e(360928)) {
                                            if (this.M) {
                                            }
                                            float f622 = this.a0;
                                            z4 = chatActivityEnterView.w1;
                                            z5 = jl4.z(!z4 ? 1.0f : 0.0f, f622, 0.18f, f622);
                                            this.a0 = z5;
                                            if (Math.abs((!z4 ? 1.0f : 0.0f) - z5) > f17) {
                                            }
                                            if (!o3) {
                                            }
                                            if (!this.Q) {
                                                float interpolation52 = (1.0f - this.a0) * c93.g.getInterpolation(this.L);
                                                int save5 = canvas.save();
                                                float A3 = uwb.A(dn0Var.t, 1.4f, 0.878f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation52);
                                                canvas.scale(A3, A3, i2 + chatActivityEnterView.n5, f37);
                                                dn0Var.a(i2 + chatActivityEnterView.n5, f37, canvas, dn0Var.d);
                                                canvas.restoreToCount(save5);
                                                float A22 = uwb.A(dn0Var2.t, 1.4f, 0.926f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation52);
                                                int save22 = canvas.save();
                                                canvas.scale(A22, A22, i2 + chatActivityEnterView.n5, f37);
                                                dn0Var2.a(i2 + chatActivityEnterView.n5, f37, canvas, dn0Var2.d);
                                                canvas.restoreToCount(save22);
                                            }
                                        }
                                        if (chatActivityEnterView.l5) {
                                            f4 = Math.max(f4, an.M(19.0f));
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
                                e = gl6.e(360928);
                                dn0 dn0Var3 = this.n;
                                dn0 dn0Var22 = this.h;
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
                                if (gl6.e(360928)) {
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
                            e = gl6.e(360928);
                            dn0 dn0Var32 = this.n;
                            dn0 dn0Var222 = this.h;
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
                            if (gl6.e(360928)) {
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
                                f84 = rw2.C(f84, 0.6f, 0.4f, 0.0f);
                            }
                            c93 c93Var2 = c93.j;
                            float interpolation6 = c93Var2.getInterpolation(f85);
                            float interpolation7 = c93Var2.getInterpolation(f84);
                            if (!chatActivityEnterView.m0()) {
                                M = (an.M(16.0f) * interpolation6) + f46;
                            } else if (chatActivityEnterView.U6 > f9) {
                                float M6 = an.M(19.0f);
                                if (chatActivityEnterView.L0(fArr2)) {
                                    M6 = fArr2[i];
                                }
                                M = an.V1(f46, M6, chatActivityEnterView.U6);
                            } else {
                                M = f46;
                            }
                            f4 = M * (1.0f - interpolation7);
                            if (gl6.e(360928)) {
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
                                    e = gl6.e(360928);
                                    dn0 dn0Var322 = this.n;
                                    dn0 dn0Var2222 = this.h;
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
                                    if (gl6.e(360928)) {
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
                        e = gl6.e(360928);
                        dn0 dn0Var3222 = this.n;
                        dn0 dn0Var22222 = this.h;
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
                        if (gl6.e(360928)) {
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(194.0f), TLObject.FLAG_30));
            float measuredWidth = getMeasuredWidth() * 0.35f;
            if (measuredWidth > an.M(140.0f)) {
                measuredWidth = an.M(140.0f);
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
    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public class SlideTextView extends View {
        public StaticLayout H;
        public StaticLayout I;
        public boolean J;
        public boolean K;
        public final Rect L;
        public f3a M;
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
            boolean z = an.q.x <= an.M(320.0f);
            this.O = z;
            TextPaint textPaint = new TextPaint(1);
            this.a = textPaint;
            textPaint.setTextSize(an.M(z ? 13.0f : 15.0f));
            TextPaint textPaint2 = new TextPaint(1);
            this.b = textPaint2;
            dd9.o(textPaint2, an.M(15.0f));
            int i = fqd.Fl;
            float f = ChatActivityEnterView.s9;
            paint.setColor(ChatActivityEnterView.this.M0(i));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(an.O(z ? 1.0f : 1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = oo6.M0(2131744840, null);
            this.d = M0;
            String M02 = oo6.M0(2131752532, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = fqd.Yf;
            float f = ChatActivityEnterView.s9;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int M0 = chatActivityEnterView.M0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(M0);
            int i2 = fqd.Xf;
            int M02 = chatActivityEnterView.M0(i2);
            this.b.setColor(M02);
            textPaint.getAlpha();
            this.s = r4.getAlpha();
            f3a g0 = fqd.g0(an.M(60.0f), 0, fr2.p(chatActivityEnterView.M0(i2), 26));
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
            f3a f3aVar = this.M;
            if (f3aVar != null) {
                f3aVar.jumpToCurrentState();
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
                int M2 = an.M(16.0f) + staticLayout.getWidth();
                int M0 = (an.B(chatActivityEnterView.M0(fqd.X5)) >= 0.5f || (lVar = chatActivityEnterView.G2) == null) ? chatActivityEnterView.M0(fqd.Yf) : lVar.s.getColor();
                TextPaint textPaint = this.a;
                textPaint.setColor(M0);
                boolean o3 = chatActivityEnterView.o3();
                float alpha = Color.alpha(M0);
                float f9 = this.n;
                textPaint.setAlpha((int) (alpha * (o3 ? Utilities.i(1.0f - (f9 / 0.4f), 1.0f, 0.0f) : 1.0f - f9) * this.r));
                float f10 = this.s;
                float f11 = this.n;
                if (o3) {
                    f11 = Utilities.i((f11 - 0.4f) / 0.6f, 1.0f, 0.0f);
                }
                this.b.setAlpha((int) (f10 * f11));
                int color = textPaint.getColor();
                Paint paint = this.c;
                paint.setColor(color);
                boolean z = this.O;
                if (z) {
                    this.w = an.M(16.0f);
                } else {
                    System.currentTimeMillis();
                    System.currentTimeMillis();
                    if (this.n == 0.0f && this.r > 0.8f) {
                        float currentTimeMillis = (System.currentTimeMillis() % 2000) / 2000.0f;
                        this.w = (-an.M(6.0f)) * (currentTimeMillis < 0.5f ? (currentTimeMillis * 4.0f) - 1.0f : 3.0f - (currentTimeMillis * 4.0f));
                    }
                }
                int i3 = this.x;
                boolean z2 = i3 >= 0;
                int M3 = an.M(5.0f) + ((int) ((getMeasuredWidth() - this.f) / 2.0f));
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
                float M4 = (((((1.0f - f14) * f13) * this.r) + f12) - (f * f14)) + an.M(16.0f);
                float M5 = z2 ? 0.0f : this.n * an.M(12.0f);
                if (this.n != 1.0f) {
                    boolean o32 = chatActivityEnterView.o3();
                    float translationX = (chatActivityEnterView.F2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f));
                    if (o32) {
                        float min = Math.min(0.0f, translationX);
                        float M6 = an.M(110.0f);
                        float f15 = (1.0f - (1.0f / ((((-min) * 0.55f) / M6) + 1.0f))) * M6;
                        float f16 = ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f)) - f15;
                        textPaint.setAlpha((int) (textPaint.getAlpha() * wr1.v(f15, an.M(140.0f), 1.0f, 0.0f)));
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
                    if (!o32) {
                        b22 b22Var = chatActivityEnterView.c1;
                        canvas2.clipRect((b22Var == null ? 0.0f : b22Var.getLeftProperty()) + an.M(f8), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    }
                    canvas2.save();
                    int i4 = (int) f4;
                    canvas2.translate((i4 - an.M(z ? 7.0f : 10.0f)) + f7, f5);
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
                    M = (f4 + f2) - (an.M(f6) * this.n);
                } else {
                    measuredHeight -= an.M(12.0f) - f5;
                    M = i;
                }
                Rect rect = this.L;
                rect.set((int) M, (int) measuredHeight, (int) (this.I.getWidth() + M), (int) (this.I.getHeight() + measuredHeight));
                rect.inset(-an.M(f6), -an.M(f6));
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
                    path.setLastPoint(an.O(2.5f), f - an.O(3.12f));
                    this.y.lineTo(0.0f, f);
                    this.y.lineTo(an.O(2.5f), an.O(3.12f) + f);
                } else {
                    float f2 = measuredHeight2;
                    path.setLastPoint(an.O(4.0f), f2 - an.O(5.0f));
                    this.y.lineTo(0.0f, f2);
                    this.y.lineTo(an.O(4.0f), an.O(5.0f) + f2);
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
                    chatActivityEnterView.R3.o1(5, 0, chatActivityEnterView.S ? Integer.MAX_VALUE : 0, chatActivityEnterView.G8, 0L, true);
                    wz1 wz1Var = chatActivityEnterView.N0;
                    chatActivityEnterView.G8 = 0L;
                    wz1Var.setEffect(0L);
                } else {
                    chatActivityEnterView.R3.l0(0);
                    MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                }
                chatActivityEnterView.T3 = null;
                chatActivityEnterView.V3 = null;
                chatActivityEnterView.W3 = null;
                chatActivityEnterView.a2 = 0L;
                chatActivityEnterView.x3 = false;
                c57 e0 = c57.e0(chatActivityEnterView.U);
                long j2 = chatActivityEnterView.I3;
                qx1 qx1Var = chatActivityEnterView.H3;
                if (qx1Var != null && qx1Var.B4) {
                    j = qx1Var.c();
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

    public ChatActivityEnterView(Activity activity, c5b c5bVar, qx1 qx1Var, boolean z, bqd bqdVar) {
        super(activity);
        String str;
        int i;
        s12 s12Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.I = 1.0f;
        this.J = 1.0f;
        this.M = 0.0f;
        byte b = 1;
        this.N = true;
        int i2 = aee.w0;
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
        this.t1 = new az1(this, b);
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
        this.w3 = an.M(80.0f);
        this.F3 = new int[2];
        this.Q3 = true;
        this.g4 = -1;
        this.i4 = true;
        this.j4 = new yz1(this, b2);
        this.k4 = new yh0(this);
        this.l4 = new k02(Integer.class, "translationY", b2);
        this.m4 = new b(Float.class, "scale");
        this.n4 = new d(Float.class, "controlsScale");
        this.o4 = new Paint(1);
        this.B4 = new g(this);
        this.C4 = new pp((int[]) null);
        this.D4 = new Paint(1);
        this.J4 = new RectF();
        this.K4 = new Rect();
        this.L4 = new Rect();
        this.P4 = new yz1(this, (byte) 3);
        this.Q4 = new kz1(this, (byte) 4);
        this.R4 = new kz1(this, (byte) 0);
        this.S4 = new kz1(this, (byte) 1);
        this.T4 = new kz1(this, (byte) 2);
        this.U4 = new kz1(this, (byte) 3);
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
        this.B5 = new nch(b3);
        this.c6 = new Paint(2);
        this.e6 = new ey1(this, (byte) 7);
        this.h6 = 1.0f;
        this.i6 = 1.0f;
        this.j6 = 1.0f;
        this.l6 = true;
        this.o6 = new Paint();
        this.p6 = 1.0f;
        this.r6 = new ey1(this, (byte) 12);
        this.u6 = true;
        this.C6 = -1;
        this.K6 = new int[2];
        this.L6 = new int[2];
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Q6 = new RectF();
        this.Z6 = new ey1(this, b3);
        this.a7 = new yz1(this, (byte) 2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.l7 = new ey1(this, (byte) 23);
        c93 c93Var = c93.h;
        this.m7 = new go(this, 0L, 280L, c93Var);
        this.n7 = new go(this, 0L, 280L, c93Var);
        this.o7 = new gc(this, (byte) 4);
        this.r7 = new gr2[1];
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
        this.b9 = new go(this, 0L, 280L, c93Var);
        this.c9 = new go(this, 0L, 280L, c93Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        c93 c93Var2 = xe2.V;
        this.f9 = new ag4(0, this, c93Var2, 250L);
        this.g9 = new bp0(1, this, c93Var2, 250L, false);
        this.h9 = new bp0(2, this, c93Var, 320L, false);
        this.i9 = new bp0(3, this, c93Var, 320L, false);
        this.m9 = new int[2];
        this.n9 = new int[2];
        this.N4 = bqdVar;
        this.O4 = z;
        this.a3 = z && !an.E && (qx1Var == null || !qx1Var.isInBubbleMode());
        Paint paint2 = new Paint(1);
        this.I2 = paint2;
        paint2.setColor(M0(fqd.Mf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        byte b4 = 0;
        setWillNotDraw(false);
        setClipChildren(false);
        q28.f(this.U).b(this, q28.n2);
        q28.f(this.U).b(this, q28.q2);
        q28.f(this.U).b(this, q28.r2);
        q28.f(this.U).b(this, q28.o2);
        q28.f(this.U).b(this, q28.d6);
        q28.f(this.U).b(this, q28.g4);
        q28.f(this.U).b(this, q28.p2);
        q28.f(this.U).b(this, q28.m2);
        q28.f(this.U).b(this, q28.s);
        q28.f(this.U).b(this, q28.t2);
        q28.f(this.U).b(this, q28.v2);
        q28.f(this.U).b(this, q28.g2);
        q28.f(this.U).b(this, q28.B0);
        q28.f(this.U).b(this, q28.K);
        q28.f(this.U).b(this, q28.p1);
        q28.f(this.U).b(this, q28.u2);
        q28.f(this.U).b(this, q28.U2);
        q28.f(this.U).b(this, q28.b3);
        q28.f(this.U).b(this, q28.o5);
        q28.f(this.U).b(this, q28.W3);
        q28.e().b(this, q28.r4);
        this.G3 = activity;
        this.H3 = qx1Var;
        if (qx1Var != null) {
            this.y3 = qx1Var.getClassGuid();
        }
        this.e2 = c5bVar;
        this.f2 = c5bVar;
        c5bVar.setDelegate(this);
        this.t3 = wp7.g1().getBoolean("send_by_enter", false);
        lz1 lz1Var = new lz1(this, activity, b4);
        this.r2 = lz1Var;
        lz1Var.setClipChildren(false);
        lz1Var.setClipToPadding(false);
        lz1Var.setPadding(0, an.M(1.0f), 0, 0);
        addView(lz1Var, hyg.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        lz1 lz1Var2 = new lz1(this, activity, b);
        this.q2 = lz1Var2;
        lz1Var2.setClipChildren(false);
        lz1Var.addView(lz1Var2, hyg.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        nz1 nz1Var = new nz1(this, activity);
        this.U0 = nz1Var;
        nz1Var.setContentDescription(oo6.M0(2131754880, null));
        nz1Var.setFocusable(true);
        int M = an.M(7.5f);
        nz1Var.setPadding(M, M, M, M);
        int i3 = fqd.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hrd.s(nz1Var, i3, bqdVar, mode);
        int i4 = fqd.c6;
        int M0 = M0(i4);
        float M2 = an.M(19.0f);
        int M3 = an.M(1.0f);
        int M4 = an.M(3.0f);
        nz1Var.setBackground(fqd.U(M2, M0, M3, M4, M3, M4));
        nz1Var.setOnClickListener(new my1(this, (byte) 3));
        lz1Var2.addView(nz1Var, hyg.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        U1(false, false);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.menu_delete_old);
        hrd.s(imageView, i3, bqdVar, mode);
        int M02 = M0(i4);
        float M5 = an.M(19.0f);
        int M6 = an.M(1.0f);
        int M7 = an.M(3.0f);
        imageView.setBackground(fqd.U(M5, M02, M6, M7, M6, M7));
        imageView.setVisibility(8);
        imageView.setContentDescription(oo6.M0(2131753991, null));
        imageView.setOnClickListener(new oe1((Object) this, (Object) bqdVar, (byte) 10));
        lz1Var2.addView(imageView, hyg.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            int i5 = qx1Var != null ? qx1Var.k4 : -1;
            tqd tqdVar = new tqd((byte) 3, activity, this);
            this.h2 = tqdVar;
            tqdVar.setOrientation(0);
            tqdVar.setEnabled(false);
            tqdVar.setClipChildren(false);
            lz1Var2.addView(tqdVar, hyg.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i5 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.A2 = imageView2;
                u83 u83Var = new u83(activity, R.drawable.input_notify_on);
                this.i0 = u83Var;
                imageView2.setImageDrawable(u83Var);
                this.i0.a(this.Y2, false);
                if (this.Y2) {
                    str = "AccDescrChanSilentOn";
                    i = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i = 2131754903;
                }
                imageView2.setContentDescription(oo6.M0(i, str));
                hrd.s(imageView2, i3, bqdVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                f3a d0 = fqd.d0(M0(i4), 1, -1);
                drd M8 = hrd.M(i4);
                imageView2.setBackground(d0);
                hrd.j(imageView2, d0, null, M8, bqdVar);
                imageView2.setVisibility((!this.Z2 || ((s12Var = this.R3) != null && s12Var.N())) ? 8 : 0);
                tqdVar.addView(imageView2, hyg.o(44, 44));
                imageView2.setOnClickListener(new oz1(this, qx1Var, activity));
            }
            pz1 pz1Var = new pz1(this, activity, b4);
            this.j2 = pz1Var;
            pz1Var.setScaleType(scaleType);
            hrd.s(pz1Var, i3, bqdVar, PorterDuff.Mode.MULTIPLY);
            pz1Var.setImageResource(R.drawable.msg_input_attach2);
            f3a d02 = fqd.d0(M0(i4), 1, -1);
            drd M9 = hrd.M(i4);
            pz1Var.setBackground(d02);
            hrd.j(pz1Var, d02, null, M9, bqdVar);
            lz1Var2.addView(pz1Var, hyg.e(44, 44, 85));
            pz1Var.setOnClickListener(new my1(this, (byte) 4));
            pz1Var.setContentDescription(oo6.M0(2131754917, null));
            G2(1);
        }
        ImageView imageView3 = new ImageView(activity);
        this.l2 = imageView3;
        ud udVar = new ud(activity);
        this.k2 = udVar;
        imageView3.setImageDrawable(udVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        hrd.s(imageView3, i3, bqdVar, mode2);
        f3a d03 = fqd.d0(M0(i4), 1, an.M(16.0f));
        drd M10 = hrd.M(i4);
        imageView3.setBackground(d03);
        hrd.j(imageView3, d03, null, M10, bqdVar);
        lz1Var.addView(imageView3, hyg.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(oo6.M0(2131755003, null));
        y4h.a(imageView3);
        imageView3.setOnClickListener(new my1(this, (byte) 8));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.m2 = imageView4;
        imageView4.setImageResource(R.drawable.iv_fullscreen);
        imageView4.setScaleType(scaleType);
        hrd.s(imageView4, i3, bqdVar, mode2);
        f3a d04 = fqd.d0(M0(i4), 1, an.M(16.0f));
        drd M11 = hrd.M(i4);
        imageView4.setBackground(d04);
        hrd.j(imageView4, d04, null, M11, bqdVar);
        lz1Var.addView(imageView4, hyg.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(oo6.M0(2131753986, null));
        y4h.a(imageView4);
        imageView4.setOnClickListener(new my1(this, (byte) 10));
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        if (this.T3 != null) {
            f0();
        }
        ImageView imageView5 = new ImageView(activity);
        this.t2 = imageView5;
        imageView5.setImageResource(R.drawable.send_outline);
        imageView5.setScaleType(scaleType);
        imageView5.setVisibility(8);
        hrd.s(imageView5, fqd.Ql, bqdVar, mode);
        lz1Var.addView(imageView5, hyg.e(44, 44, 85));
        lz1 lz1Var3 = new lz1(this, activity, (byte) 2);
        this.s2 = lz1Var3;
        lz1Var3.setClipChildren(false);
        lz1Var3.setClipToPadding(false);
        lz1Var.addView(lz1Var3, hyg.e(100, 44, 85));
        a aVar = new a(this, activity, bqdVar);
        this.d1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        lz1Var3.addView(aVar, hyg.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.E4 = mutate;
        hrd.x(this, mutate, i3, bqdVar, mode2);
        Drawable mutate2 = getResources().getDrawable(R.drawable.input_video).mutate();
        this.F4 = mutate2;
        hrd.x(this, mutate2, i3, bqdVar, mode2);
        uz1 uz1Var = new uz1(this, activity);
        this.f1 = uz1Var;
        uz1Var.setImportantForAccessibility(2);
        int M12 = an.M(10.0f);
        uz1Var.setPadding(M12, M12, M12, M12);
        aVar.addView(uz1Var, hyg.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.T0 = imageView6;
        imageView6.setVisibility(4);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        vz1 vz1Var = new vz1();
        this.H2 = vz1Var;
        imageView6.setImageDrawable(vz1Var);
        imageView6.setContentDescription(oo6.M0(2131752532, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        f3a d05 = fqd.d0(M0(i4), 1, -1);
        drd M13 = hrd.M(i4);
        imageView6.setBackground(d05);
        hrd.j(imageView6, d05, null, M13, bqdVar);
        lz1Var3.addView(imageView6, hyg.e(44, 44, 85));
        imageView6.setOnClickListener(new my1(this, (byte) 12));
        wz1 wz1Var = new wz1(this, activity, d() ? R.drawable.input_schedule : R.drawable.send_plane_24, bqdVar);
        this.N0 = wz1Var;
        wz1Var.setVisibility(4);
        wz1Var.setContentDescription(oo6.M0(2131745196, null));
        wz1Var.setSoundEffectsEnabled(false);
        wz1Var.setScaleX(0.1f);
        wz1Var.setScaleY(0.1f);
        wz1Var.setAlpha(0.0f);
        lz1Var3.addView(wz1Var, hyg.e(100, 44, 85));
        wz1Var.setOnClickListener(new my1(this, (byte) 16));
        byte b5 = 1;
        wz1Var.setOnLongClickListener(new ky1(this, b5));
        if (an.E1()) {
            lz1Var3.setOnLongClickListener(new ky1(this, b5));
        }
        sla slaVar = new sla(activity, bqdVar);
        this.M0 = slaVar;
        slaVar.setVisibility(4);
        slaVar.setOnClickListener(new my1(this, (byte) 19));
        lz1Var3.addView(slaVar, hyg.e(44, 44, 85));
        z12 z12Var = new z12(activity);
        j4b j4bVar = (j4b) z12Var.c;
        this.J0 = z12Var;
        j4bVar.setTextSize(16);
        z12Var.invalidate();
        z12Var.setVisibility(4);
        z12Var.setSoundEffectsEnabled(false);
        z12Var.setScaleX(0.1f);
        z12Var.setScaleY(0.1f);
        z12Var.setAlpha(0.0f);
        z12Var.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        j4bVar.setGravity(21);
        z12Var.invalidate();
        j4bVar.setTextColor(M0(i3));
        z12Var.invalidate();
        lz1Var3.addView(z12Var, hyg.e(74, 44, 85));
        z12Var.setOnClickListener(new my1(this, (byte) 22));
        z12Var.setOnLongClickListener(new ky1(this, b4));
        SharedPreferences f1 = wp7.f1();
        this.p3 = f1.getInt("kbd_height", an.M(200.0f));
        this.q3 = f1.getInt("kbd_height_land3", an.M(200.0f));
        d2(false, false);
        R(false);
        K();
        d0();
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
        ao[] aoVarArr;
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
        if (charSequence != null && eVar != null && !aee.h(i).p() && aee.h(i).e() != j && (charSequence instanceof Spanned) && (aoVarArr = (ao[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ao.class)) != null) {
            int i5 = 0;
            while (i5 < aoVarArr.length) {
                ao aoVar = aoVarArr[i5];
                if (aoVar != null) {
                    TLRPC.Document document = aoVar.document;
                    if (document == null) {
                        i3 = i;
                        document = pn.e(i3, aoVar.getDocumentId());
                    } else {
                        i3 = i;
                    }
                    long documentId = aoVarArr[i5].getDocumentId();
                    if (document == null) {
                        ArrayList u0 = c57.e0(i3).u0(5);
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
                        ArrayList arrayList5 = c57.e0(i3).w0[1];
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
                                        TLRPC.TL_messages_stickerSet o0 = c57.e0(i3).o0(tL_inputStickerSetID, true);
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
                    if (document != null && (P0 = wp7.w1(i3).P0(-j)) != null && P0.emojiset != null && (b0 = c57.e0(i3).b0(P0.emojiset)) != null) {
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
                    if (document == null || !hh7.y3(document)) {
                        w51.b0(eVar).r(document, an.X2(oo6.M0(2131743313, "UnlockPremiumEmojiHint")), oo6.M0(2131746599, "PremiumMore"), new qi0(eVar, (byte) 1)).j();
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
    public hh7 getThreadMessage() {
        qx1 qx1Var = this.H3;
        if (qx1Var != null) {
            return qx1Var.q4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getThreadMessageId() {
        hh7 hh7Var;
        qx1 qx1Var = this.H3;
        if (qx1Var == null || (hh7Var = qx1Var.q4) == null) {
            return 0;
        }
        return hh7Var.i1();
    }

    private String getTopicKeyString() {
        qx1 qx1Var = this.H3;
        if (qx1Var == null || !qx1Var.B4) {
            return String.valueOf(this.I3);
        }
        return this.I3 + "_" + qx1Var.c();
    }

    public static ValueAnimator i3(ValueAnimator valueAnimator, float f, float f2, final float f3, float f4, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(animatorUpdateListener);
        final float f5 = 1.6f * f3;
        ofFloat.setDuration((long) (1000.0f * f5));
        ofFloat.setStartDelay(0L);
        final float f6 = 1.0f - f4;
        ofFloat.setInterpolator(new TimeInterpolator() { // from class: py1
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f7) {
                float f8 = ChatActivityEnterView.s9;
                float d = lje.d(f5 * f7, f3, f6);
                if (f7 >= 1.0f) {
                    return 1.0f;
                }
                return d;
            }
        });
        ofFloat.start();
        return ofFloat;
    }

    public static float j3(View view) {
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
        Collections.sort(arrayList, c57.j2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ex4.a(charSequence, false));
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
                            gbe gbeVar = new gbe("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i2 = messageEntity.offset;
                            spannableStringBuilder.setSpan(gbeVar, i2, messageEntity.length + i2, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            gbe gbeVar2 = new gbe("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i3 = messageEntity.offset;
                            spannableStringBuilder.setSpan(gbeVar2, i3, messageEntity.length + i3, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            xod xodVar = new xod();
                            xodVar.a |= 4;
                            yod yodVar = new yod(xodVar, 0);
                            int i4 = messageEntity.offset;
                            c57.f(yodVar, i4, messageEntity.length + i4, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                xod xodVar2 = new xod();
                                xodVar2.a |= 1;
                                yod yodVar2 = new yod(xodVar2, 0);
                                int i5 = messageEntity.offset;
                                c57.f(yodVar2, i5, messageEntity.length + i5, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                xod xodVar3 = new xod();
                                xodVar3.a |= 2;
                                yod yodVar3 = new yod(xodVar3, 0);
                                int i6 = messageEntity.offset;
                                c57.f(yodVar3, i6, messageEntity.length + i6, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                xod xodVar4 = new xod();
                                xodVar4.a |= 8;
                                yod yodVar4 = new yod(xodVar4, 0);
                                int i7 = messageEntity.offset;
                                c57.f(yodVar4, i7, messageEntity.length + i7, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                xod xodVar5 = new xod();
                                xodVar5.a |= 16;
                                yod yodVar5 = new yod(xodVar5, 0);
                                int i8 = messageEntity.offset;
                                c57.f(yodVar5, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                fbe fbeVar = new fbe(messageEntity.url, null);
                                int i9 = messageEntity.offset;
                                spannableStringBuilder.setSpan(fbeVar, i9, messageEntity.length + i9, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                xod xodVar6 = new xod();
                                xodVar6.a |= 128;
                                int i10 = messageEntity.offset;
                                xodVar6.b = i10;
                                xodVar6.c = i10 + messageEntity.length;
                                xodVar6.d = messageEntity;
                                int i11 = messageEntity.offset;
                                ex4 ex4Var = new ex4(spannableStringBuilder.subSequence(i11, messageEntity.length + i11).toString(), xodVar6, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(ex4Var, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                xod xodVar7 = new xod();
                                xodVar7.a |= 256;
                                yod yodVar6 = new yod(xodVar7, 0);
                                int i13 = messageEntity.offset;
                                c57.f(yodVar6, i13, messageEntity.length + i13, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                ao aoVar = tL_messageEntityCustomEmoji.document != null ? new ao(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new ao(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                int i14 = messageEntity.offset;
                                spannableStringBuilder.setSpan(aoVar, i14, messageEntity.length + i14, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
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
                        gi9.e(spannableStringBuilder, i18, i21, z4);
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
                gi9.e(spannableStringBuilder, i18, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = o24.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                lk4.g(e2, z);
            }
        }
        return m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHintGlass(ls5 ls5Var) {
        qx1 qx1Var = this.H3;
        if (qx1Var != null) {
            ls5Var.l(qx1Var.P, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2 = z ? 0 : 8;
        z12 z12Var = this.J0;
        z12Var.setVisibility(i2);
        if (z) {
            i = an.M(z12Var.b ? 26.0f : 16.0f);
        } else {
            i = 0;
        }
        o02 o02Var = this.I0;
        if (o02Var == null || o02Var.getPaddingRight() == i) {
            return;
        }
        this.I0.setPadding(0, an.M(9.0f), i, an.M(10.0f));
    }

    public static int u3(int[] iArr, int i) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (i <= iArr[i2]) {
                return i2;
            }
        }
        return 7;
    }

    public static float v3(int i) {
        int i2 = i * 668265261;
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144789);
        return ((i3 ^ (i3 >>> 13)) >>> 8) / 1.6777216E7f;
    }

    public static int w3(int i) {
        return (Color.blue(i) + ((Color.green(i) * 6) + (Color.red(i) * 3))) / 10;
    }

    public static float y3(float f, float f2, float f3) {
        float i = Utilities.i((f3 - f) / (f2 - f), 1.0f, 0.0f);
        return uwb.B(i, 2.0f, 3.0f, i * i);
    }

    public static float z3(float f, float f2, float f3, float f4, float f5, float f6) {
        return uwb.A(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    public final AnimatorSet A() {
        AnimatorSet animatorSet = new AnimatorSet();
        tqd tqdVar = this.h2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(tqdVar, (Property<tqd, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(tqdVar, (Property<tqd, Float>) View.SCALE_Y, 1.0f));
        return animatorSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(FrameLayout frameLayout, Canvas canvas, float f, float f2, float f3, float f4) {
        eo0 eo0Var;
        km9 km9Var = this.l1;
        float trimProgress = (km9Var == null || !this.M1) ? 0.0f : km9Var.getTrimProgress();
        if (trimProgress <= 0.0f || this.l1.getVisibility() != 0) {
            return;
        }
        km9 km9Var2 = this.l1;
        if (km9Var2.V0 == null && f4 > f3) {
            km9Var2.getLocationInWindow(this.x5);
            float trimHandleX = this.l1.getTrimHandleX() + r10[0];
            float O = an.O(6.0f);
            float O2 = an.O(11.0f);
            float trimWindowTop = ((this.l1.getTrimWindowTop() + r10[1]) - an.O(4.0f)) - O;
            xse xseVar = this.u1;
            eo0 eo0Var2 = null;
            mse mseVar = xseVar != null ? xseVar.R : null;
            float fieldBottomInWindow = mseVar != null ? mseVar.getFieldBottomInWindow() : Float.NaN;
            if (!Float.isNaN(fieldBottomInWindow) && trimWindowTop < an.O(2.0f) + fieldBottomInWindow && trimWindowTop > fieldBottomInWindow - an.O(40.0f)) {
                trimWindowTop = Math.min(an.O(2.0f) + fieldBottomInWindow, (trimWindowTop + O) - an.O(2.0f));
            }
            String trimBubbleText = this.l1.getTrimBubbleText();
            float M = an.M(13.0f);
            TextPaint textPaint = this.r5;
            textPaint.setTextSize(M);
            textPaint.setTypeface(an.r1("fonts/rmedium.ttf"));
            textPaint.setColor(-1);
            float measureText = textPaint.measureText(trimBubbleText);
            float O3 = an.O(23.0f) + measureText;
            float O4 = an.O(29.0f);
            float max = Math.max(an.M(8.0f), Math.min((an.q.x - an.M(8.0f)) - O3, trimHandleX - (O3 / 2.0f)));
            RectF rectF = this.w5;
            rectF.set(max, trimWindowTop - O4, max + O3, trimWindowTop);
            float i = Utilities.i(trimHandleX, rectF.right - an.M(16.0f), rectF.left + an.M(16.0f));
            this.u5.rewind();
            float f5 = O4 / 2.0f;
            this.u5.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            this.v5.rewind();
            float f6 = i - O2;
            this.v5.moveTo(f6, trimWindowTop - an.O(2.0f));
            this.v5.lineTo(f6, trimWindowTop);
            float f7 = trimWindowTop + O;
            float f8 = trimWindowTop;
            this.v5.cubicTo(i - an.O(6.5f), f8, i - an.O(3.2f), f7, i, f7);
            Path path = this.v5;
            float O5 = an.O(3.2f) + i;
            float O6 = an.O(6.5f) + i;
            float f9 = i + O2;
            path.cubicTo(O5, f7, O6, f8, f9, f8);
            this.v5.lineTo(f9, f8 - an.O(2.0f));
            this.v5.close();
            this.u5.op(this.v5, Path.Op.UNION);
            canvas.save();
            canvas.translate(-f, -f2);
            canvas.clipRect(-100000.0f, f3, 100000.0f, f4);
            float V1 = an.V1(0.8f, 1.0f, trimProgress);
            canvas.scale(V1, V1, i, f7);
            canvas.translate(0.0f, (1.0f - trimProgress) * an.M(6.0f));
            go0 go0Var = this.N1;
            if (go0Var != null) {
                boolean z = frameLayout != this;
                eo0Var2 = z ? this.z5 : this.A5;
                if (eo0Var2 == null) {
                    eo0Var = go0Var.c(frameLayout, this.B5, false);
                    eo0Var.s(0.0f);
                    eo0Var.a0 = 0.0f;
                    if (z) {
                        this.z5 = eo0Var;
                    } else {
                        this.A5 = eo0Var;
                    }
                    if (eo0Var != null) {
                        canvas.save();
                        canvas.clipPath(this.u5);
                        canvas.translate(f, f2);
                        eo0Var.setBounds((int) Math.floor(rectF.left - f), (int) Math.floor(rectF.top - f2), (int) Math.ceil(rectF.right - f), (int) Math.ceil(f7 - f2));
                        eo0Var.setAlpha((int) (trimProgress * 255.0f));
                        eo0Var.draw(canvas);
                        canvas.restore();
                    }
                    int q1 = fqd.q1((eo0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
                    Paint paint = this.s5;
                    paint.setColor(q1);
                    canvas.drawPath(this.u5, paint);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint2 = this.t5;
                    paint2.setStyle(style);
                    paint2.setStrokeWidth(an.O(0.66f));
                    paint2.setColor(fqd.q1(0.16f * trimProgress, -1));
                    canvas.drawPath(this.u5, paint2);
                    textPaint.setAlpha((int) (trimProgress * 255.0f));
                    canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
                    canvas.restore();
                }
            }
            eo0Var = eo0Var2;
            if (eo0Var != null) {
            }
            int q12 = fqd.q1((eo0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
            Paint paint3 = this.s5;
            paint3.setColor(q12);
            canvas.drawPath(this.u5, paint3);
            Paint.Style style2 = Paint.Style.STROKE;
            Paint paint22 = this.t5;
            paint22.setStyle(style2);
            paint22.setStrokeWidth(an.O(0.66f));
            paint22.setColor(fqd.q1(0.16f * trimProgress, -1));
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
    
        if (android.text.TextUtils.isEmpty(r1 == null ? "" : an.q1(r1.getTextToUse())) == false) goto L120;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A2(boolean z) {
        pz1 pz1Var;
        if (this.O4) {
            qx1 qx1Var = this.H3;
            boolean z2 = (qx1Var == null || qx1Var.k6) ? z : false;
            boolean N0 = N0();
            boolean z3 = this.p9 != 1 && this.I3 > 0;
            pz1 pz1Var2 = this.p2;
            boolean z4 = pz1Var2 != null && pz1Var2.getVisibility() == 0;
            byte b = 8;
            if (!N0 && !this.h3 && this.f3 == null) {
                pz1 pz1Var3 = this.p2;
                if (pz1Var3 != null) {
                    pz1Var3.setVisibility(8);
                }
            } else if (this.f3 != null) {
                if (Z0() && this.X2 == 1 && this.f3.is_persistent) {
                    pz1 pz1Var4 = this.p2;
                    if (pz1Var4 != null && pz1Var4.getVisibility() != 8) {
                        this.p2.setVisibility(8);
                    }
                } else {
                    X();
                    if (this.p2.getVisibility() != 0) {
                        this.p2.setVisibility(0);
                    }
                    this.M2.a(R.drawable.input_bot2, true);
                    this.p2.setContentDescription(oo6.M0(2131754914, "AccDescrBotKeyboard"));
                }
            } else if (z3) {
                pz1 pz1Var5 = this.p2;
                if (pz1Var5 != null) {
                    pz1Var5.setVisibility(8);
                }
            } else {
                X();
                this.M2.a(R.drawable.input_bot1, true);
                this.p2.setContentDescription(oo6.M0(2131754915, "AccDescrBotCommands"));
                this.p2.setVisibility(0);
            }
            if (z3) {
                Y();
            }
            pz1 pz1Var6 = this.p2;
            boolean z5 = (pz1Var6 != null && pz1Var6.getVisibility() == 0) != z4;
            yr0 yr0Var = this.p0;
            byte b2 = 2;
            if (yr0Var != null) {
                boolean z6 = yr0Var.x;
                yr0Var.setWebView(this.p9 == 3);
                yr0 yr0Var2 = this.p0;
                String M0 = this.p9 == 2 ? oo6.M0(2131752834, null) : this.m0;
                if (M0 == null) {
                    yr0Var2.getClass();
                    M0 = oo6.M0(2131752834, null);
                }
                String str = yr0Var2.n;
                boolean z7 = str == null || !str.equals(M0);
                yr0Var2.n = M0;
                yr0Var2.r = null;
                yr0Var2.requestLayout();
                an.Y3(this.p0, z3, 0.5f, true, z2);
                z5 = z5 || z7 || z6 != this.p0.x;
            }
            if (z5 && z2) {
                nz1 nz1Var = this.U0;
                Float valueOf = Float.valueOf(nz1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(nz1Var, valueOf);
                o02 o02Var = this.I0;
                if (o02Var != null) {
                    hashMap.put(o02Var, Float.valueOf(o02Var.getX()));
                }
                pz1 pz1Var7 = this.p2;
                boolean z8 = pz1Var7 != null && pz1Var7.getVisibility() == 0;
                if (z8 != z4 && (pz1Var = this.p2) != null) {
                    pz1Var.setVisibility(0);
                    if (z8) {
                        this.p2.setAlpha(0.0f);
                        this.p2.setScaleX(0.1f);
                        this.p2.setScaleY(0.1f);
                    } else if (!z8) {
                        this.p2.setAlpha(1.0f);
                        this.p2.setScaleX(1.0f);
                        this.p2.setScaleY(1.0f);
                    }
                    an.X3(this.p2, z8, 0.1f, true, 1.0f, true, new iy1(this, b));
                }
            }
            pz1 pz1Var8 = this.p2;
            if (pz1Var8 != null && pz1Var8.getVisibility() == 0) {
                o02 o02Var2 = this.I0;
            }
            b2 = this.t7;
            G2(b2);
        }
    }

    public final boolean B() {
        yr0 yr0Var = this.p0;
        return yr0Var != null && yr0Var.w;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0114, code lost:
    
        if (r21.i0 != r3.size()) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0(Canvas canvas, zz1 zz1Var) {
        float f;
        Bitmap bitmap;
        Paint paint;
        long j = this.a2;
        if (j <= 0) {
            j = zz1Var.getVideoLength();
        }
        if (j <= 0 || zz1Var.getWidth() == 0) {
            return;
        }
        long e = dd9.e((long) (Math.max(0.0f, zz1Var.getRightProgress() - zz1Var.getLeftProgress()) * j), 1000.0f, 1);
        if (e != this.F7 || this.E7 == null) {
            this.F7 = e;
            this.E7 = String.format(Locale.US, "%d:%02d", Long.valueOf(e / 60), Long.valueOf(e % 60));
        }
        float M = an.M(12.0f);
        TextPaint textPaint = this.x7;
        textPaint.setTextSize(M);
        textPaint.setTypeface(an.o());
        textPaint.setColor(-1);
        float O = an.O(9.0f) + an.O(24.0f) + textPaint.measureText(this.E7);
        float O2 = an.O(22.0f);
        float width = zz1Var.getWidth() - an.M(24.0f);
        float leftProgress = (zz1Var.getLeftProgress() * width) + an.M(12.0f);
        float rightProgress = (zz1Var.getRightProgress() * width) + an.M(12.0f);
        float f2 = (leftProgress + rightProgress) / 2.0f;
        float height = zz1Var.getHeight() / 2.0f;
        if (rightProgress - leftProgress >= an.M(16.0f) + O) {
            RectF rectF = an.P;
            float f3 = O / 2.0f;
            float f4 = O2 / 2.0f;
            rectF.set(f2 - f3, height - f4, f2 + f3, height + f4);
            canvas.save();
            this.C7.rewind();
            this.C7.addRoundRect(rectF, f4, f4, Path.Direction.CW);
            canvas.clipPath(this.C7);
            ArrayList arrayList = zz1Var.w;
            RectF rectF2 = zz1Var.j0;
            boolean z = zz1Var.S;
            RectF rectF3 = this.D7;
            if (z && !arrayList.isEmpty() && zz1Var.getMeasuredWidth() != 0) {
                zz1Var.g(rectF2);
                if (zz1Var.h0 != null) {
                    f = 2.0f;
                } else {
                    f = 2.0f;
                }
                int max = Math.max(8, (int) (rectF2.width() / 8.0f));
                int max2 = Math.max(4, (int) (rectF2.height() / 8.0f));
                try {
                    Bitmap bitmap2 = zz1Var.h0;
                    if (bitmap2 == null || bitmap2.getWidth() != max || zz1Var.h0.getHeight() != max2) {
                        Bitmap bitmap3 = zz1Var.h0;
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                        }
                        zz1Var.h0 = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                    }
                    zz1Var.h0.eraseColor(0);
                    Canvas canvas2 = new Canvas(zz1Var.h0);
                    canvas2.scale(max / rectF2.width(), max2 / rectF2.height());
                    canvas2.translate(-rectF2.left, -rectF2.top);
                    zz1Var.b(canvas2, (int) rectF2.top, new Paint(2));
                    Utilities.stackBlurBitmap(zz1Var.h0, 3);
                    zz1Var.i0 = arrayList.size();
                    rectF3.set(rectF2);
                    bitmap = zz1Var.h0;
                } catch (Throwable th) {
                    lk4.g(th, true);
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, rectF3, this.A7);
                }
                canvas.drawColor(1711276032);
                canvas.restore();
                float O3 = an.O(1.0f) + ((an.O(6.0f) + (an.O(7.0f) + rectF.left)) - an.O(4.8f));
                float O4 = an.O(11.0f);
                this.B7.rewind();
                float f5 = O4 / f;
                this.B7.moveTo(O3, height - f5);
                this.B7.lineTo(an.O(9.6f) + O3, height);
                this.B7.lineTo(O3, f5 + height);
                this.B7.close();
                paint = this.y7;
                paint.setColor(-1);
                if (!(paint.getPathEffect() instanceof CornerPathEffect)) {
                    paint.setPathEffect(new CornerPathEffect(an.O(1.6f)));
                }
                canvas.drawPath(this.B7, paint);
                canvas.drawText(this.E7, an.O(24.0f) + rectF.left, height - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
            }
            f = 2.0f;
            bitmap = null;
            if (bitmap != null) {
            }
            canvas.drawColor(1711276032);
            canvas.restore();
            float O32 = an.O(1.0f) + ((an.O(6.0f) + (an.O(7.0f) + rectF.left)) - an.O(4.8f));
            float O42 = an.O(11.0f);
            this.B7.rewind();
            float f52 = O42 / f;
            this.B7.moveTo(O32, height - f52);
            this.B7.lineTo(an.O(9.6f) + O32, height);
            this.B7.lineTo(O32, f52 + height);
            this.B7.close();
            paint = this.y7;
            paint.setColor(-1);
            if (!(paint.getPathEffect() instanceof CornerPathEffect)) {
            }
            canvas.drawPath(this.B7, paint);
            canvas.drawText(this.E7, an.O(24.0f) + rectF.left, height - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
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
        vh6 vh6Var;
        int K0;
        View m;
        m02 m02Var = this.q0;
        if (m02Var != null) {
            int childCount = m02Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.q0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            c5b c5bVar = this.e2;
            if (i > 0) {
                d = w50.d(childCount > 4 ? 12.0f : 0.0f, (c5bVar.getMeasuredHeight() - i) - an.M(8.0f), 0);
            } else {
                d = this.r0.c.size() > 4 ? w50.d(162.8f, c5bVar.getMeasuredHeight(), 0) : w50.d((Math.max(1, Math.min(4, this.r0.c.size())) * 36) + 8, c5bVar.getMeasuredHeight(), 0);
            }
            if (this.q0.c.getPaddingTop() != d) {
                this.q0.c.setTopGlowOffset(d);
                if (this.T8 == -1 && this.q0.getVisibility() == 0 && this.q0.c.getLayoutManager() != null && (K0 = (vh6Var = (vh6) this.q0.c.getLayoutManager()).K0()) >= 0 && (m = vh6Var.m(K0)) != null) {
                    this.T8 = K0;
                    this.U8 = m.getTop() - this.q0.c.getPaddingTop();
                }
                this.q0.c.setPadding(0, d, 0, an.M(8.0f));
            }
        }
    }

    public final boolean C() {
        n12 D = D();
        return (TextUtils.equals(D.a, this.U2.a) && c57.N(this.U2.b, D.b)) ? false : true;
    }

    public final void C0(boolean z) {
        pz1 pz1Var = this.j2;
        if (pz1Var != null) {
            pz1Var.invalidate();
        }
        tqd tqdVar = this.h2;
        if (tqdVar == null || this.Q2 || this.x3 || r3() || this.T3 != null) {
            return;
        }
        o02 o02Var = this.I0;
        if (o02Var == null || o02Var.length() <= 0) {
            this.W8 = 0L;
            if (z) {
                this.I = 0.0f;
                z2();
            }
            D1();
            this.y = 0.0f;
            this.X8 = an.M(8.0f);
            z2();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(an.M(8.0f), 0.0f);
            ofFloat.addUpdateListener(new iy1(this, (byte) 18));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(tqdVar, this.R4, 1.0f), ofFloat, A());
            if (pz1Var != null) {
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                if (z || pz1Var.getAlpha() < 0.05f) {
                    this.n2 = 0.0f;
                    pz1Var.setAlpha(0.0f);
                    pz1Var.setScaleX(0.88f);
                    pz1Var.setScaleY(0.88f);
                }
                this.n2 = 1.0f;
                animatorSet.playTogether(ObjectAnimator.ofFloat(pz1Var, (Property<pz1, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(pz1Var, (Property<pz1, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(pz1Var, (Property<pz1, Float>) View.SCALE_Y, 1.0f));
            }
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(c93.h);
            animatorSet.start();
        }
    }

    public final void C1(ls5 ls5Var) {
        float f;
        wz1 wz1Var = this.N0;
        if (wz1Var == null || getWidth() == 0) {
            return;
        }
        o02 o02Var = this.I0;
        Editable text = o02Var != null ? o02Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim())) {
            if (ls5Var.c0) {
                ls5Var.f(true);
                return;
            }
            return;
        }
        getLocationInWindow(this.K6);
        boolean z = wz1Var.getParent() instanceof View;
        int[] iArr = this.L6;
        if (z) {
            ((View) wz1Var.getParent()).getLocationInWindow(iArr);
            iArr[0] = wz1Var.getLeft() + iArr[0];
            iArr[1] = wz1Var.getTop() + iArr[1];
        } else {
            wz1Var.getLocationInWindow(iArr);
        }
        float width = wz1Var.getWidth() / 2.0f;
        RectF rectF = this.M6;
        wz1Var.d(rectF);
        if (rectF.width() > 0.0f) {
            float f2 = rectF.top;
            float centerX = rectF.centerX();
            f = f2;
            width = centerX;
        } else {
            f = 0.0f;
        }
        RectF rectF2 = wz1Var.B0;
        if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
            width = rectF2.centerX();
        }
        float f3 = (iArr[0] - r1[0]) + width;
        float M = ((iArr[1] - r1[1]) + f) - an.M(5.0f);
        int max = Math.max(0, Math.min(an.M(8.0f), (int) Math.floor((getWidth() - f3) - an.M(28.0f))));
        if (ls5Var.getPaddingRight() != max) {
            ls5Var.setPadding(an.M(8.0f), 0, max, 0);
        }
        ls5Var.q(1.0f, -((getWidth() - max) - f3));
        float M2 = M - an.M(200.0f);
        if (Math.abs(ls5Var.getTranslationY() - M2) > 0.5f) {
            ls5Var.setTranslationY(M2);
        }
    }

    public final void C2(boolean z) {
        if (this.p9 != 1 && this.I3 > 0) {
            Y();
        }
        yr0 yr0Var = this.p0;
        if (yr0Var != null) {
            yr0Var.setWebView(N0());
        }
        A2(z);
    }

    public final n12 D() {
        o02 o02Var = this.I0;
        CharSequence[] charSequenceArr = {an.q1(o02Var == null ? "" : o02Var.getTextToUse())};
        ArrayList Z = c57.e0(this.U).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Z.size();
        for (int i = 0; i < size; i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) Z.get(i);
            if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                messageEntity.length = charSequence.length() - messageEntity.offset;
            }
        }
        n12 n12Var = new n12();
        n12Var.a = charSequence.toString();
        n12Var.b = Z;
        return n12Var;
    }

    public final b12 D0(hh7 hh7Var, boolean z) {
        b12 b12Var = new b12(hh7Var.K1, hh7Var.k, true, true);
        if (z) {
            o02 o02Var = this.I0;
            CharSequence[] charSequenceArr = {o02Var == null ? "" : o02Var.getTextToUse()};
            ArrayList Z = c57.e0(this.U).Z(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            hh7.b(spannableStringBuilder, Z, true, true, false, true, 0);
            b12Var.z = hh7.O5(o24.m(spannableStringBuilder, fqd.i2.getFontMetricsInt(), false, null, 0), Z, fqd.i2.getFontMetricsInt(), false);
        }
        return b12Var;
    }

    public final void D1() {
        tqd tqdVar = this.h2;
        if (tqdVar != null) {
            boolean z = this.I < 0.05f || tqdVar.getVisibility() != 0 || tqdVar.getAlpha() < 0.05f;
            if (z && this.I >= 0.05f) {
                this.I = 0.0f;
                z2();
            }
            if (z && this.y > an.M(8.0f)) {
                this.y = an.M(8.0f);
                z2();
            }
            if (z) {
                tqdVar.setPivotX(tqdVar.getWidth());
                tqdVar.setPivotY(tqdVar.getHeight() / 2.0f);
                tqdVar.setScaleX(0.88f);
                tqdVar.setScaleY(0.88f);
            }
        }
    }

    public final void D2() {
        o02 o02Var = this.I0;
        boolean z = false;
        j2((o02Var == null || o02Var.getLineCount() <= 2 || this.I0.getText() == null || TextUtils.isEmpty(this.I0.getText().toString().trim())) ? false : true);
        o02 o02Var2 = this.I0;
        if (o02Var2 != null && o02Var2.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z = true;
        }
        q2(z);
    }

    public final float E(boolean z) {
        float f;
        float f2;
        bp0 bp0Var = this.g9;
        ag4 ag4Var = this.f9;
        if (z) {
            f = ag4Var.h ? ag4Var.g : ag4Var.f;
            f2 = bp0Var.f ? 1.0f : 0.0f;
        } else {
            f = ag4Var.f;
            f2 = bp0Var.e;
        }
        return ((this.y2 != null ? r2.getMeasuredHeight() : 0) * f2) + f;
    }

    public final void E0() {
        if (this.B6 != null || this.I0 == null) {
            return;
        }
        eu3 eu3Var = new eu3(this.I0);
        this.B6 = eu3Var;
        eu3Var.C = true;
        eu3Var.D = true;
        eu3Var.F = 0.0f;
        eu3Var.E = an.M(5.0f);
        vd2 I0 = I0();
        if (I0 != null) {
            if (this.N6 == null) {
                this.N6 = new qt3();
            }
            if (I0.n == null) {
                I0.n = new z21((Object) this, (Object) I0, (byte) 20);
            }
        }
        int max = Math.max(this.I0.getWidth(), an.q.x);
        eu3 eu3Var2 = this.B6;
        int M = an.M(160.0f);
        eu3Var2.getClass();
        wdb wdbVar = eu3Var2.c;
        if (max <= 0 || M <= 0) {
            return;
        }
        int M2 = (an.M(4.0f) + max) * M;
        int[] iArr = eu3Var2.G;
        if (iArr == null || iArr.length < M2) {
            try {
                eu3Var2.G = new int[M2];
            } catch (Throwable unused) {
            }
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(an.M(24.0f), an.M(12.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-16777216);
            int i = eu3Var2.w;
            int i2 = eu3Var2.x;
            eu3Var2.w = 0;
            eu3Var2.x = createBitmap.getHeight();
            int f = eu3Var2.f(64, createBitmap, true);
            for (int i3 = 0; i3 < f; i3++) {
                float[] fArr = eu3Var2.i;
                int i4 = i3 * 3;
                wdbVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
            }
            wdbVar.b(canvas, 1.0f);
            wdbVar.a();
            eu3Var2.k = 0;
            eu3Var2.w = i;
            eu3Var2.x = i2;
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
                o24.m(spannableStringBuilder, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.I0.setText(spannableStringBuilder);
            this.I0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void E2() {
        float f = (1.0f - this.D1) * this.B1;
        float V1 = f > 0.0f ? an.V1(1.0f, 0.6f, f) : 1.0f;
        float f2 = this.r * this.h * V1;
        nz1 nz1Var = this.U0;
        nz1Var.setScaleX(f2);
        nz1Var.setScaleY(this.r * this.h * V1);
        nz1Var.setAlpha((1.0f - f) * this.s * this.n);
    }

    public final boolean F() {
        o02 o02Var;
        Editable text;
        qx1 qx1Var = this.H3;
        if (qx1Var == null || qx1Var.B() || this.n6) {
            return false;
        }
        mt3 mt3Var = this.m1;
        if (mt3Var == null || !mt3Var.q()) {
            return this.v2 ? this.w2 != null : (this.T3 != null || (o02Var = this.I0) == null || (text = o02Var.getText()) == null || TextUtils.isEmpty(text.toString().trim())) ? false : true;
        }
        return false;
    }

    public final mt3 F0() {
        mt3 mt3Var = this.m1;
        if (mt3Var != null) {
            return mt3Var;
        }
        mt3 mt3Var2 = new mt3(getContext(), new e(this));
        this.m1 = mt3Var2;
        return mt3Var2;
    }

    public final void F1() {
        g2(false, true, false, true);
        o2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.x3 = false;
        uz1 uz1Var = this.f1;
        if (uz1Var != null) {
            uz1Var.setVisibility(0);
        }
        this.c3 = true;
        d1();
        G();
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
        hh7 hh7Var;
        TLRPC.ReplyMarkup replyMarkup;
        TLRPC.ReplyMarkup replyMarkup2;
        o02 o02Var = this.I0;
        if (o02Var != null) {
            CharSequence charSequence = this.e;
            boolean z4 = false;
            if (charSequence != null) {
                o02Var.s(charSequence, z);
                o02 o02Var2 = this.I0;
                String str3 = this.f;
                e04 e04Var = o02Var2.y0;
                if (e04Var != null) {
                    if (!oo6.a0 && z) {
                        z4 = true;
                    }
                    e04Var.t(str3, z4, true);
                    return;
                }
                return;
            }
            if (!this.D0 && !Y0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(oo6.M0(2131746785, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new gr2(R.drawable.msg_mini_lock3, 0), 1, 2, 0);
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
            Q2();
            qx1 qx1Var = this.H3;
            boolean z5 = qx1Var != null && qx1Var.k4 == 8 && qx1Var.m4;
            long Q1 = qx1Var != null ? qx1Var.getMessagesController().Q1(qx1Var.a()) : 0L;
            if (Q1 > 0) {
                Q1 *= getMessagesCount();
            }
            int i2 = qx1Var != null ? qx1Var.k4 : -1;
            if (i2 == 9) {
                this.I0.setHintText(oo6.M0(2131742241, null));
                return;
            }
            if (i2 == 5) {
                if ("hello".equalsIgnoreCase(qx1Var.j4)) {
                    this.I0.setHintText(oo6.M0(2131752710, null));
                    return;
                }
                boolean equalsIgnoreCase = "away".equalsIgnoreCase(qx1Var.j4);
                o02 o02Var3 = this.I0;
                if (equalsIgnoreCase) {
                    o02Var3.setHintText(oo6.M0(2131752779, null));
                    return;
                } else {
                    o02Var3.setHintText(oo6.M0(2131752615, null));
                    return;
                }
            }
            gr2[] gr2VarArr = this.r7;
            if (z5) {
                this.I0.setHintText(Q1 > 0 ? xhb.b1(oo6.a0(null, null, 2131743852, oo6.E((int) Q1, ','), gr2VarArr)) : oo6.a0(null, null, 2131743853, new Object[0]));
                gr2 gr2Var = gr2VarArr[0];
                if (gr2Var != null) {
                    gr2Var.K = 0.9f;
                    return;
                }
                return;
            }
            if (this.T2 != null) {
                this.I0.setHintText(oo6.M0(2131752649, null));
                return;
            }
            hh7 hh7Var2 = this.L3;
            if (hh7Var2 != null && (replyMarkup2 = hh7Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                this.I0.s(this.L3.k.reply_markup.placeholder, z);
                return;
            }
            if (this.R2 != null) {
                this.I0.setHintText(this.S2 ? oo6.M0(2131752504, null) : oo6.M0(2131743377, null));
                return;
            }
            if (Q1 > 0) {
                this.I0.setHintText(xhb.h1(false, oo6.a0(null, null, 2131743375, oo6.E((int) Q1, ',')), gr2VarArr));
                gr2 gr2Var2 = gr2VarArr[0];
                if (gr2Var2 != null) {
                    gr2Var2.K = 0.9f;
                    return;
                }
                return;
            }
            if (this.b1 && (hh7Var = this.e3) != null && (replyMarkup = hh7Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                this.I0.s(this.e3.k.reply_markup.placeholder, z);
                return;
            }
            if (qx1Var != null && qx1Var.d8()) {
                hh7 hh7Var3 = this.M3;
                if (hh7Var3 != null && (tL_forumTopic = hh7Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                    this.I0.s(oo6.a0(null, null, 2131743374, str2), z);
                    return;
                }
                TLRPC.TL_forumTopic g = wp7.w1(this.U).m4.g(qx1Var.e.id, 1L);
                if (g == null || (str = g.title) == null) {
                    this.I0.s(oo6.M0(2131743377, null), z);
                    return;
                } else {
                    this.I0.s(oo6.a0(null, null, 2131743374, str), z);
                    return;
                }
            }
            if (cm3.y(this.I3)) {
                TLRPC.Chat O0 = wp7.w1(this.V.a).O0(Long.valueOf(-this.I3));
                TLRPC.ChatFull P0 = wp7.w1(this.V.a).P0(-this.I3);
                z3 = xg2.V(O0);
                z2 = !z3 && xg2.M(O0, P0, false) == (-this.I3);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                this.I0.setHintText(oo6.M0(2131745194, "SendAnonymously"));
                return;
            }
            TLRPC.User b2 = wp7.w1(this.V.a).b2(Long.valueOf(this.I3));
            if (b2 != null && b2.bot_forum_view && !b2.bot_forum_can_manage_topics && qx1Var != null && !qx1Var.B4) {
                this.I0.setHintText(oo6.M0(2131745189, null));
                return;
            }
            if (qx1Var != null && qx1Var.u8() && !qx1Var.B4) {
                boolean z6 = qx1Var.q4 != null && qx1Var.z4;
                o02 o02Var4 = this.I0;
                if (z6) {
                    o02Var4.setHintText(oo6.M0(2131751928, null));
                    return;
                } else {
                    o02Var4.setHintText(oo6.M0(2131745825, "Reply"));
                    return;
                }
            }
            if (!z3) {
                this.I0.setHintText(oo6.M0(2131743377, null));
                return;
            }
            boolean z7 = this.Y2;
            o02 o02Var5 = this.I0;
            if (z7) {
                o02Var5.s(oo6.M0(2131752216, "ChannelSilentBroadcast"), z);
            } else {
                o02Var5.s(oo6.M0(2131752383, "ChannelBroadcast"), z);
            }
        }
    }

    public final void G() {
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
        O2(true);
    }

    public final xse G0() {
        xse xseVar = this.u1;
        if (xseVar != null) {
            return xseVar;
        }
        xse xseVar2 = new xse(getContext(), new c(this));
        this.u1 = xseVar2;
        return xseVar2;
    }

    public final void G1() {
        if (this.M1 || this.V1 != null) {
            an.r(this.Z1);
            ValueAnimator valueAnimator = this.Y1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Y1 = null;
            }
            gte gteVar = this.V1;
            if (gteVar != null) {
                if (gteVar.c.hasFocus()) {
                    an.x1(this.V1.c);
                    this.V1.c.clearFocus();
                }
                this.V1.setCollapsing(true);
            }
            this.W1 = false;
            this.d6 = false;
            b2(false);
            w(0.0f);
            km9 km9Var = this.l1;
            if (km9Var != null) {
                km9Var.setVisibility(8);
            }
            ti9 ti9Var = this.k1;
            if (ti9Var != null) {
                ti9Var.setVisibility(0);
            }
            l lVar = this.G2;
            if (lVar != null) {
                this.f6 = 0.0f;
                lVar.setTranslationY(this.g6 + this.l9);
            }
            wz1 wz1Var = this.N0;
            if (wz1Var != null) {
                an.r(this.e6);
                wz1Var.setIconDimmed(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G2(int i) {
        ImageView imageView;
        xz1 xz1Var;
        int M;
        xz1 xz1Var2;
        pz1 pz1Var;
        mt3 mt3Var;
        int M2;
        a aVar;
        this.t7 = i;
        if (this.I0 != null) {
            hh7 hh7Var = this.R2;
            if (hh7Var == null || hh7Var.D5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.n6;
                wz1 wz1Var = this.N0;
                if (z && this.o9) {
                    layoutParams.rightMargin = Math.max(0, wz1Var.l() - an.M(44.0f)) + an.M(this.p5 ? 50.0f : 2.0f);
                } else if ((i == 1 || i == 2) && !(this.o1 && (mt3Var = this.m1) != null && mt3Var.r())) {
                    pz1 pz1Var2 = this.p2;
                    if (pz1Var2 == null || pz1Var2.getVisibility() != 0 || (xz1Var2 = this.B2) == null || xz1Var2.getVisibility() != 0 || (pz1Var = this.j2) == null || pz1Var.getVisibility() != 0) {
                        pz1 pz1Var3 = this.p2;
                        if ((pz1Var3 == null || pz1Var3.getVisibility() != 0) && (((imageView = this.A2) == null || imageView.getVisibility() != 0) && ((xz1Var = this.B2) == null || xz1Var.getTag() == null))) {
                            M = an.M(50.0f);
                            layoutParams.rightMargin = M;
                        } else {
                            M = an.M(98.0f);
                            layoutParams.rightMargin = M;
                        }
                    } else {
                        M = an.M(146.0f);
                        layoutParams.rightMargin = M;
                    }
                    if (this.p5) {
                        layoutParams.rightMargin = an.M(48.0f) + M;
                    }
                } else {
                    xz1 xz1Var3 = this.B2;
                    if (xz1Var3 == null || xz1Var3.getTag() == null) {
                        layoutParams.rightMargin = an.M(2.0f);
                    } else {
                        layoutParams.rightMargin = an.M(50.0f);
                    }
                }
                if (m0() && this.x3) {
                    o02 o02Var = this.I0;
                    View view = o02Var == null ? null : (View) o02Var.getParent();
                    if (view == null || view.getWidth() == 0 || (aVar = this.d1) == null || aVar.getWidth() == 0) {
                        M2 = an.M(28.0f);
                    } else {
                        lz1 lz1Var = this.s2;
                        if (lz1Var != null && lz1Var.getWidth() > 0 && view.getParent() == lz1Var.getParent() && aVar.getParent() == lz1Var) {
                            M2 = Math.max(an.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + lz1Var.getLeft())) - an.O(41.0f)) - an.M(8.0f))));
                        } else if (view.isAttachedToWindow() && aVar.isAttachedToWindow()) {
                            view.getLocationInWindow(new int[2]);
                            aVar.getLocationInWindow(new int[2]);
                            M2 = Math.max(an.M(2.0f), Math.round((view.getWidth() + r2[0]) - ((((aVar.getWidth() / 2.0f) + (r3[0] - aVar.getTranslationX())) - an.O(41.0f)) - an.M(8.0f))));
                        } else {
                            M2 = an.M(28.0f);
                        }
                    }
                    layoutParams.rightMargin = M2;
                }
                if (W0()) {
                    layoutParams.rightMargin = an.M(14.0f) - an.M(44.0f);
                } else {
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, wz1Var.l() - an.M(44.0f)));
                    wz1 wz1Var2 = this.x2;
                    if (wz1Var2 != null && wz1Var2.getVisibility() == 0) {
                        layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.x2.l() - an.M(44.0f)));
                    }
                }
                if (i2 != layoutParams.rightMargin) {
                    this.I0.setLayoutParams(layoutParams);
                }
                lz1 lz1Var2 = this.i1;
                if (lz1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) lz1Var2.getLayoutParams();
                    layoutParams2.rightMargin = this.R2 == null ? w50.d(44.0f, wz1Var.l(), 0) : 0;
                    this.i1.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final void H() {
        if (this.W2 && this.g1) {
            this.R3.o1(5, 0, this.S ? Integer.MAX_VALUE : 0, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            this.R3.l0(0);
            MediaController.x().A0(0, 0, false, false);
        }
        this.x3 = false;
        K2(2, true);
    }

    public final void H1() {
        if (this.G7 && this.H7) {
            k3();
            this.x8 = SystemClock.uptimeMillis();
        }
        g3(true);
        km9 km9Var = this.l1;
        if (km9Var != null) {
            km9Var.setPlaying(false);
        }
        if (this.W3 != null) {
            this.R3.o1(2, 0, this.S ? Integer.MAX_VALUE : 0, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            hh7 hh7Var = MediaController.x().y0;
            if (hh7Var != null && hh7Var == this.V3) {
                MediaController.x().l(true, true, false, false);
            }
        }
        if (this.U3 != null) {
            if (z31.a) {
                dd9.r(this.U3, new StringBuilder("delete file "));
            }
            new File(this.U3).delete();
        }
        MediaController.x().i(true);
        c57 e0 = c57.e0(this.U);
        long j = this.I3;
        qx1 qx1Var = this.H3;
        e0.F1(j, (qx1Var == null || !qx1Var.B4) ? 0L : qx1Var.c(), null);
        MediaController.x().A0(0, 0, false, false);
        this.a2 = 0L;
        S0(false);
        R(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
    
        if (wp7.w1(r14.U).d4.getBoolean("show_gift_for_" + r14.H3.a(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        if (wp7.w1(r14.U).d4.getBoolean(java.util.Calendar.getInstance().get(1) + "show_gift_for_" + r14.H3.a(), true) == false) goto L37;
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
        bqd bqdVar;
        ls5 ls5Var;
        TLRPC.UserFull userFull = getParentFragment() == null ? null : getParentFragment().z8;
        TLRPC.UserFull c2 = wp7.w1(this.U).c2(aee.h(this.U).e());
        TLRPC.User j = getParentFragment() == null ? null : getParentFragment().j();
        byte b = 1;
        if (!wp7.w1(this.U).U3() && getParentFragment() != null && j != null) {
            boolean z3 = z31.a;
            if ((!nee.D(j) || (c2 != null && c2.display_gifts_button)) && !nee.v(j) && !wp7.O2(j) && userFull != null) {
                if (!j.premium && wp7.w1(this.U).r4.S0.f && wp7.w1(this.U).r4.R0.f) {
                }
                if (hm0.e(userFull.birthday)) {
                }
                if (!userFull.display_gifts_button) {
                    if (c2 != null) {
                    }
                }
                h1c h1cVar = userFull.disallowed_stargifts;
                if (h1cVar != null) {
                    if (h1cVar.disallow_premium_gifts) {
                        if (h1cVar.disallow_limited_stargifts) {
                            if (h1cVar.disallow_unlimited_stargifts) {
                            }
                        }
                    }
                }
                qx1 qx1Var = this.H3;
                if (qx1Var != null && qx1Var.k4 == 0) {
                    z2 = true;
                    if (!z2 && (ls5Var = this.P) != null) {
                        ls5Var.f(true);
                    }
                    if (z2 && this.C2 == null) {
                        return;
                    }
                    bqdVar = this.N4;
                    if (this.C2 == null && this.H3 != null) {
                        pz1 pz1Var = new pz1(this, getContext(), b);
                        this.C2 = pz1Var;
                        pz1Var.setImageResource(R.drawable.msg_input_gift);
                        hrd.s(this.C2, fqd.Fl, bqdVar, PorterDuff.Mode.MULTIPLY);
                        this.C2.setVisibility(8);
                        this.C2.setContentDescription(oo6.M0(2131749369, null));
                        this.C2.setScaleType(ImageView.ScaleType.CENTER);
                        pz1 pz1Var2 = this.C2;
                        int i = fqd.c6;
                        hrd.R(pz1Var2, fqd.d0(M0(i), 1, -1), null, hrd.M(i), bqdVar);
                        this.h2.addView(this.C2, 0, hyg.e(44, 44, 21));
                        this.C2.setOnClickListener(new my1(this, (byte) 20));
                    }
                    an.X3(this.C2, z2, 1.0f, true, 1.0f, z, new iy1(this, (byte) 13));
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
            ls5Var.f(true);
        }
        if (z2) {
        }
        bqdVar = this.N4;
        if (this.C2 == null) {
            pz1 pz1Var3 = new pz1(this, getContext(), b);
            this.C2 = pz1Var3;
            pz1Var3.setImageResource(R.drawable.msg_input_gift);
            hrd.s(this.C2, fqd.Fl, bqdVar, PorterDuff.Mode.MULTIPLY);
            this.C2.setVisibility(8);
            this.C2.setContentDescription(oo6.M0(2131749369, null));
            this.C2.setScaleType(ImageView.ScaleType.CENTER);
            pz1 pz1Var22 = this.C2;
            int i2 = fqd.c6;
            hrd.R(pz1Var22, fqd.d0(M0(i2), 1, -1), null, hrd.M(i2), bqdVar);
            this.h2.addView(this.C2, 0, hyg.e(44, 44, 21));
            this.C2.setOnClickListener(new my1(this, (byte) 20));
        }
        an.X3(this.C2, z2, 1.0f, true, 1.0f, z, new iy1(this, (byte) 13));
        if (z2) {
        }
    }

    public final void I() {
        pz1 pz1Var;
        qx1 qx1Var;
        if (this.P != null || (pz1Var = this.C2) == null || pz1Var.getRight() == 0 || (qx1Var = this.H3) == null || !hm0.d(qx1Var.z8)) {
            return;
        }
        if (wp7.w1(this.U).d4.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + qx1Var.a(), true)) {
            wp7.w1(this.U).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + qx1Var.a(), false).apply();
            ls5 ls5Var = new ls5(getContext(), 3);
            this.P = ls5Var;
            ls5Var.s(13.0f);
            setHintGlass(this.P);
            this.P.r(true);
            N1();
            this.P.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
            this.P.q(1.0f, -((getWidth() - an.M(12.0f)) - ((this.C2.getMeasuredWidth() / 2.0f) + (this.C2.getX() + (this.h2.getX() + this.q2.getX())))));
            addView(this.P, hyg.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
            ls5 ls5Var2 = this.P;
            ls5Var2.u0 = new ey1(this, (byte) 0);
            ls5Var2.d = 8000L;
            ls5Var2.y();
        }
    }

    public final vd2 I0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof vd2) {
                return (vd2) parent;
            }
        }
        return null;
    }

    public final void I1(j6c j6cVar) {
        qx1 qx1Var = this.H3;
        if (qx1Var != null) {
            c57.e0(this.U).V1(qx1Var.a(), qx1Var.U5(qx1Var.K5), "", null, null, null, null, 0L, false, false, j6cVar);
        }
        setRichDraftPreview(j6cVar);
    }

    public final void I2() {
        o02 o02Var = this.I0;
        if (o02Var != null) {
            o02Var.setTranslationX(this.L + this.K);
        }
    }

    public final void J() {
        o02 o02Var = this.I0;
        boolean z = ((o02Var != null && !TextUtils.isEmpty(o02Var.getText())) || this.r3 || this.c4 || Z0()) ? false : true;
        if (z) {
            Y();
        }
        yr0 yr0Var = this.p0;
        if (yr0Var != null) {
            boolean z2 = yr0Var.f;
            if (z2 != z) {
                yr0Var.f = z;
                yr0Var.requestLayout();
                yr0Var.invalidate();
            }
            if (z2 != this.p0.f) {
                nz1 nz1Var = this.U0;
                Float valueOf = Float.valueOf(nz1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(nz1Var, valueOf);
                o02 o02Var2 = this.I0;
                if (o02Var2 != null) {
                    hashMap.put(o02Var2, Float.valueOf(o02Var2.getX()));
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

    public final void J1(SpannableStringBuilder spannableStringBuilder, boolean z, int i, int i2) {
        if (this.I0 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        o24.m(spannableStringBuilder2, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
        ao[] aoVarArr = (ao[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ao.class);
        if (aoVarArr != null) {
            for (ao aoVar : aoVarArr) {
                aoVar.applyFontMetrics(this.I0.getPaint().getFontMetricsInt(), pn.f());
            }
        }
        gi9.c(spannableStringBuilder2);
        V();
        setFieldText(spannableStringBuilder2);
        L1(z, i, i2, 0L, true);
    }

    public final void J2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
        i12 i12Var;
        this.E0 = false;
        boolean z = true;
        this.b = true;
        this.D0 = true;
        this.B0 = true;
        this.C0 = true;
        if (chat != null) {
            this.e1 = (xg2.v(chat) || (xg2.s(chat) && this.W2)) ? false : true;
            this.b = xg2.t(chat);
            boolean q = xg2.q(chat);
            this.D0 = q;
            boolean z2 = (this.b || q) ? false : true;
            this.E0 = z2;
            this.n = z2 ? 0.5f : 1.0f;
            E2();
            if (!this.E0 && (i12Var = this.Y0) != null) {
                i12Var.I(-this.I3, !this.D0, !this.b);
            }
            this.B0 = xg2.s(chat);
            this.C0 = xg2.v(chat);
        } else if (userFull != null) {
            this.e1 = userFull.voice_messages_forbidden;
            this.O = userFull;
        }
        if (chat != null || userFull != null) {
            this.q1 = this.e1;
            this.n1 = chat != null ? !xg2.v(chat) : userFull.voice_messages_forbidden;
            this.r1 = chat != null && xg2.s(chat) && this.W2;
        }
        boolean z3 = this.n1 && this.D0 && !this.o9 && fpg.a(getContext());
        this.o1 = z3;
        this.e1 = this.q1 && !z3;
        o0();
        if (this.n1 && !this.p1) {
            this.p1 = true;
            DictationAsr.p(this.t1);
            if (!cu3.h()) {
                cu3.k();
            }
        }
        float f = this.e1 ? 0.5f : 1.0f;
        a aVar = this.d1;
        aVar.setAlpha(f);
        aVar.invalidate();
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.e1 ? M0(fqd.Fl) : -1, PorterDuff.Mode.SRC_IN);
        uz1 uz1Var = this.f1;
        uz1Var.setColorFilter(porterDuffColorFilter);
        uz1Var.invalidate();
        F2(false);
        boolean z4 = this.g1;
        if (!this.B0 && z4) {
            z4 = false;
        }
        if (this.o1 && this.r1) {
            z4 = wp7.g1().getBoolean("currentModeVideo", false);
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
        x12 x12Var = this.d2;
        if (x12Var != null) {
            x12Var.e(m0());
        }
        uz1Var.invalidate();
    }

    public final void K() {
        qx1 qx1Var = this.H3;
        if (qx1Var == null) {
            return;
        }
        J2(qx1Var.e, qx1Var.z8);
    }

    public final boolean K0(int[] iArr) {
        int[] iArr2 = this.v7;
        a aVar = this.d1;
        if (aVar != null && aVar.getWidth() > 0 && (aVar.getParent() instanceof View)) {
            ((View) aVar.getParent()).getLocationInWindow(iArr2);
            iArr[0] = ((aVar.getWidth() / 2) + (aVar.getLeft() + iArr2[0])) - an.M(12.0f);
            iArr[1] = ((aVar.getHeight() / 2) + (aVar.getTop() + iArr2[1])) - an.M(97.0f);
            return true;
        }
        RecordCircle recordCircle = this.F2;
        if (recordCircle == null || recordCircle.getMeasuredWidth() == 0) {
            return false;
        }
        this.F2.getLocationInWindow(iArr2);
        iArr[0] = ((this.F2.getMeasuredWidth() + iArr2[0]) - an.N(26.0f)) - an.M(12.0f);
        iArr[1] = (an.M(170.0f) + iArr2[1]) - an.M(97.0f);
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
        mt3 mt3Var = this.m1;
        byte b2 = 0;
        if (mt3Var != null && mt3Var.r == 4) {
            return false;
        }
        boolean z = this.E6;
        qx1 qx1Var = this.H3;
        if (!z) {
            if (this.D6) {
                return true;
            }
            if (this.I0 != null && this.R2 == null && !this.v2 && !d() && ((qx1Var == null || !qx1Var.B()) && (b = sd.b(this.U, n())) != null)) {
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
                    ui2 ui2Var = new ui2((Object) this, (Object) obj, (byte) 9);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    CharSequence[] charSequenceArr = {spannableStringBuilder};
                    tL_textWithEntities.entities = c57.e0(i).Z(charSequenceArr, true, true);
                    CharSequence charSequence = charSequenceArr[0];
                    tL_textWithEntities.text = charSequence != null ? charSequence.toString() : "";
                    n2d n2dVar = new n2d();
                    n2dVar.text = tL_textWithEntities;
                    n2dVar.proofread = b.a;
                    n2dVar.emojify = b.b;
                    n2dVar.translate_to_lang = b.c;
                    TL_aicompose.InputAiComposeTone inputAiComposeTone = b.d;
                    if (!(inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse)) {
                        inputAiComposeTone = sd.d(inputAiComposeTone);
                    }
                    n2dVar.tone = inputAiComposeTone;
                    this.C6 = ConnectionsManager.getInstance(i).sendRequestTyped(n2dVar, new oc(b2), new d(ui2Var, (byte) 8));
                    return true;
                }
            }
        }
        boolean z2 = this.v2;
        bqd bqdVar = this.N4;
        if (z2 && !aee.h(this.U).p()) {
            fx9.z0(bqdVar, getContext(), new az1(this, (byte) 18), new az1(this, (byte) 19));
            return true;
        }
        if (!d()) {
            return L1(true, 0, 0, 0L, true);
        }
        dl.I(this.G3, qx1Var.a(), new a02(this, (byte) 3), bqdVar);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102, types: [android.view.View, b6] */
    /* JADX WARN: Type inference failed for: r0v103, types: [android.view.View, org.telegram.ui.Components.ChatActivityEnterView$RecordCircle] */
    /* JADX WARN: Type inference failed for: r0v104, types: [android.view.View, org.telegram.ui.Components.l] */
    /* JADX WARN: Type inference failed for: r0v116, types: [org.telegram.ui.Components.ChatActivityEnterView$RecordCircle] */
    /* JADX WARN: Type inference failed for: r0v144, types: [le1] */
    /* JADX WARN: Type inference failed for: r0v22, types: [t22] */
    /* JADX WARN: Type inference failed for: r0v96, types: [i12, i94] */
    /* JADX WARN: Type inference failed for: r0v99, types: [s12] */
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
    /* JADX WARN: Type inference failed for: r3v28, types: [t22] */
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
        b22 b22Var;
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
        e22 e22Var = e22.a;
        e22 e22Var2 = e22.b;
        Float valueOf = Float.valueOf(0.0f);
        if (i == 0 || i == 3) {
            h3();
        }
        if (i == 1 || i == 2 || i == 4 || i == 5) {
            i2 = 2;
            i3 = 4;
            i4 = 1;
            r14 = 0;
            g3(z);
        } else if (i == 0 && this.G7 && this.H7) {
            T2(false);
            i3 = 4;
            i4 = 1;
            i2 = 2;
            r14 = 0;
            Z2(0.0f, 0L, 160L);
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
                    Z2(0.0f, 640L, 120L);
                    r14 = z7;
                    i4 = z6;
                }
            }
        }
        this.K1 = SystemClock.uptimeMillis() + 1500;
        s3(i);
        Runnable runnable = this.j0;
        if (runnable != null) {
            an.r(runnable);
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
                c57 e0 = c57.e0(this.U);
                long j2 = this.I3;
                qx1 qx1Var = this.H3;
                e0.i2(j2, (qx1Var == null || !qx1Var.B4) ? 0L : qx1Var.c(), this.S);
                this.a2 = 0L;
            }
            f0();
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
                lk4.f(e);
            }
            an.h2(this.G3);
            ?? r02 = this.R3;
            if (r02 != 0) {
                r02.l0(r14);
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
            x12 x12Var = this.d2;
            if (x12Var != null) {
                x12Var.d();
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
            x12 x12Var2 = this.d2;
            if (x12Var2 != null) {
                x12Var2.e(m0());
            }
            this.c1.setTranslationX(an.M(20.0f));
            this.c1.setAlpha(0.0f);
            byte b = this.u7;
            SlideTextView slideTextView2 = this.c2;
            if (b != 3) {
                slideTextView2.setTranslationX(an.M(20.0f));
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
            nz1 nz1Var = this.U0;
            kz1 kz1Var = this.Q4;
            float[] fArr = new float[i4];
            fArr[r14] = 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(nz1Var, kz1Var, fArr);
            nz1 nz1Var2 = this.U0;
            kz1 kz1Var2 = this.S4;
            float[] fArr2 = new float[i4];
            fArr2[r14] = 0.0f;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(nz1Var2, kz1Var2, fArr2);
            x12 x12Var3 = this.d2;
            float[] fArr3 = new float[i4];
            fArr3[r14] = 1.0f;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(x12Var3, (Property<x12, Float>) property4, fArr3);
            x12 x12Var4 = this.d2;
            float[] fArr4 = new float[i4];
            fArr4[r14] = 1.0f;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(x12Var4, (Property<x12, Float>) property3, fArr4);
            b22 b22Var2 = this.c1;
            boolean z10 = r14;
            float[] fArr5 = new float[i4];
            fArr5[z10 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(b22Var2, (Property<b22, Float>) property, fArr5);
            b22 b22Var3 = this.c1;
            float[] fArr6 = new float[i4];
            fArr6[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(b22Var3, (Property<b22, Float>) property2, fArr6);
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
            yr0 yr0Var = this.p0;
            if (yr0Var != null) {
                float[] fArr11 = new float[i4];
                fArr11[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(yr0Var, (Property<yr0, Float>) property4, fArr11);
                yr0 yr0Var2 = this.p0;
                float[] fArr12 = new float[i4];
                fArr12[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(yr0Var2, (Property<yr0, Float>) property3, fArr12);
                yr0 yr0Var3 = this.p0;
                float[] fArr13 = new float[i4];
                fArr13[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(yr0Var3, (Property<yr0, Float>) property2, fArr13);
                Animator[] animatorArr6 = new Animator[3];
                animatorArr6[z10 ? 1 : 0] = ofFloat11;
                animatorArr6[i4] = ofFloat12;
                animatorArr6[i2] = ofFloat13;
                animatorSet3.playTogether(animatorArr6);
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            o02 o02Var = this.I0;
            float[] fArr14 = new float[i4];
            fArr14[z10 ? 1 : 0] = m0() ? 1.0f : 0.0f;
            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(o02Var, (Property<o02, Float>) property2, fArr14);
            lz1 lz1Var = this.i1;
            float[] fArr15 = new float[i4];
            fArr15[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(lz1Var, (Property<lz1, Float>) property2, fArr15);
            Animator[] animatorArr7 = new Animator[i2];
            animatorArr7[z10 ? 1 : 0] = ofFloat14;
            animatorArr7[i4] = ofFloat15;
            animatorSet4.playTogether(animatorArr7);
            if (!m0()) {
                o02 o02Var2 = this.I0;
                kz1 kz1Var3 = this.U4;
                float[] fArr16 = new float[i4];
                fArr16[z10 ? 1 : 0] = an.M(20.0f);
                ObjectAnimator ofFloat16 = ObjectAnimator.ofFloat(o02Var2, kz1Var3, fArr16);
                Animator[] animatorArr8 = new Animator[i4];
                animatorArr8[z10 ? 1 : 0] = ofFloat16;
                animatorSet4.playTogether(animatorArr8);
            }
            if (r5 != false) {
                km9 km9Var = this.l1;
                float[] fArr17 = new float[i4];
                fArr17[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(km9Var, (Property<km9, Float>) property2, fArr17);
                Animator[] animatorArr9 = new Animator[i4];
                animatorArr9[z10 ? 1 : 0] = ofFloat17;
                animatorSet4.playTogether(animatorArr9);
                ti9 ti9Var = this.k1;
                float[] fArr18 = new float[i4];
                fArr18[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) property2, fArr18);
                Animator[] animatorArr10 = new Animator[i4];
                animatorArr10[z10 ? 1 : 0] = ofFloat18;
                animatorSet4.playTogether(animatorArr10);
                ti9 ti9Var2 = this.k1;
                float[] fArr19 = new float[i4];
                fArr19[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(ti9Var2, (Property<ti9, Float>) property3, fArr19);
                Animator[] animatorArr11 = new Animator[i4];
                animatorArr11[z10 ? 1 : 0] = ofFloat19;
                animatorSet4.playTogether(animatorArr11);
                ti9 ti9Var3 = this.k1;
                float[] fArr20 = new float[i4];
                fArr20[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat20 = ObjectAnimator.ofFloat(ti9Var3, (Property<ti9, Float>) property4, fArr20);
                Animator[] animatorArr12 = new Animator[i4];
                animatorArr12[z10 ? 1 : 0] = ofFloat20;
                animatorSet4.playTogether(animatorArr12);
                boolean o3 = o3();
                zz1 zz1Var = this.j1;
                if (o3) {
                    zz1Var.animate().cancel();
                    this.j1.animate().alpha(0.0f).setStartDelay(0L).setDuration(90L).setInterpolator(c93.g).start();
                } else {
                    float[] fArr21 = new float[i4];
                    fArr21[z10 ? 1 : 0] = 0.0f;
                    ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(zz1Var, (Property<zz1, Float>) property2, fArr21);
                    Animator[] animatorArr13 = new Animator[i4];
                    animatorArr13[z10 ? 1 : 0] = ofFloat21;
                    animatorSet4.playTogether(animatorArr13);
                }
            }
            if (this.B2 != null) {
                ValueAnimator p = p(an.M(30.0f));
                xz1 xz1Var = this.B2;
                float[] fArr22 = new float[i4];
                fArr22[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(xz1Var, (Property<xz1, Float>) property2, fArr22);
                Animator[] animatorArr14 = new Animator[2];
                animatorArr14[z10 ? 1 : 0] = p;
                animatorArr14[i4] = ofFloat22;
                animatorSet4.playTogether(animatorArr14);
            }
            tqd tqdVar = this.h2;
            if (tqdVar != null) {
                kz1 kz1Var4 = this.T4;
                float[] fArr23 = new float[i4];
                fArr23[z10 ? 1 : 0] = an.M(30.0f);
                ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(tqdVar, kz1Var4, fArr23);
                tqd tqdVar2 = this.h2;
                kz1 kz1Var5 = this.R4;
                float[] fArr24 = new float[i4];
                fArr24[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat24 = ObjectAnimator.ofFloat(tqdVar2, kz1Var5, fArr24);
                Animator[] animatorArr15 = new Animator[2];
                animatorArr15[z10 ? 1 : 0] = ofFloat23;
                animatorArr15[i4] = ofFloat24;
                animatorSet4.playTogether(animatorArr15);
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                pz1 pz1Var = this.j2;
                this.n2 = 0.0f;
                float[] fArr25 = new float[i4];
                fArr25[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(pz1Var, (Property<pz1, Float>) property2, fArr25);
                pz1 pz1Var2 = this.j2;
                float[] fArr26 = new float[i4];
                fArr26[z10 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(pz1Var2, (Property<pz1, Float>) property3, fArr26);
                pz1 pz1Var3 = this.j2;
                float[] fArr27 = new float[i4];
                fArr27[z10 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat27 = ObjectAnimator.ofFloat(pz1Var3, (Property<pz1, Float>) property4, fArr27);
                Animator[] animatorArr16 = new Animator[3];
                animatorArr16[z10 ? 1 : 0] = ofFloat25;
                animatorArr16[i4] = ofFloat26;
                animatorArr16[2] = ofFloat27;
                animatorSet4.playTogether(animatorArr16);
            }
            t22 t22Var = this.e9;
            if (t22Var != null) {
                t22Var.e(z10 ? 1 : 0, z10, i4);
            }
            if (r5 != false && o3()) {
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
                    lk4.f(e2);
                }
            }
            an.P3(this.G3);
            this.e4 = false;
            if (!this.o3) {
                this.u7 = i;
                return;
            }
            this.V.b().V4(this.I3, getThreadMessageId());
            this.o3 = false;
            i12 i12Var = this.Y0;
            if (i12Var != null) {
                i12Var.setEnabled(i4);
            }
            AnimatorSet animatorSet7 = this.l3;
            if (animatorSet7 != null) {
                z2 = animatorSet7.isRunning();
                uz1 uz1Var = this.f1;
                if (uz1Var != null) {
                    uz1Var.setScaleX(1.0f);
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
            o02 o02Var3 = this.I0;
            if (o02Var3 != null) {
                o02Var3.setVisibility(0);
            }
            this.l3 = new AnimatorSet();
            if (z2 || i == i3) {
                float f5 = 0.5f;
                uz1 uz1Var2 = this.f1;
                if (uz1Var2 != null) {
                    uz1Var2.setVisibility(0);
                }
                AnimatorSet animatorSet9 = this.l3;
                ObjectAnimator ofFloat28 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                nz1 nz1Var3 = this.U0;
                kz1 kz1Var6 = this.S4;
                if (!this.E0) {
                    f5 = 1.0f;
                }
                animatorSet9.playTogether(ofFloat28, ObjectAnimator.ofFloat(nz1Var3, kz1Var6, f5), ObjectAnimator.ofFloat(this.d2, (Property<x12, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<x12, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.F2, this.m4, 0.0f), ObjectAnimator.ofFloat(this.F2, this.n4, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.c1, (Property<b22, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.I0, (Property<o02, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.I0, this.U4, 0.0f), ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f));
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
                yr0 yr0Var4 = this.p0;
                if (yr0Var4 != null) {
                    AnimatorSet animatorSet10 = this.l3;
                    float[] fArr30 = new float[i5];
                    f = 1.0f;
                    fArr30[c] = 1.0f;
                    ObjectAnimator ofFloat29 = ObjectAnimator.ofFloat(yr0Var4, (Property<yr0, Float>) property4, fArr30);
                    yr0 yr0Var5 = this.p0;
                    float[] fArr31 = new float[i5];
                    fArr31[c] = 1.0f;
                    ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(yr0Var5, (Property<yr0, Float>) property3, fArr31);
                    yr0 yr0Var6 = this.p0;
                    float[] fArr32 = new float[i5];
                    fArr32[c] = 1.0f;
                    ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(yr0Var6, (Property<yr0, Float>) property2, fArr32);
                    Animator[] animatorArr19 = new Animator[3];
                    animatorArr19[c] = ofFloat29;
                    animatorArr19[i5] = ofFloat30;
                    animatorArr19[2] = ofFloat31;
                    animatorSet10.playTogether(animatorArr19);
                } else {
                    f = 1.0f;
                }
                uz1 uz1Var3 = this.f1;
                if (uz1Var3 != null) {
                    uz1Var3.setScaleX(f);
                    this.f1.setScaleY(f);
                    i6 = 1;
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, f));
                    this.f1.j(this.g1 ? e22Var2 : e22Var, true);
                } else {
                    i6 = 1;
                }
                if (this.B2 != null) {
                    AnimatorSet animatorSet11 = this.l3;
                    ValueAnimator p2 = p(0.0f);
                    xz1 xz1Var2 = this.B2;
                    float[] fArr33 = new float[i6];
                    fArr33[0] = 1.0f;
                    ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(xz1Var2, (Property<xz1, Float>) property2, fArr33);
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
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f), ObjectAnimator.ofFloat(this.h2, this.R4, r3() ? 0.0f : 1.0f));
                    this.l3.playTogether(A());
                    AnimatorSet animatorSet12 = this.l3;
                    pz1 pz1Var4 = this.j2;
                    this.n2 = 1.0f;
                    animatorSet12.playTogether(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<pz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<pz1, Float>) property4, 1.0f));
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
                    f0();
                    h0();
                    t(z);
                    SlideTextView slideTextView5 = this.c2;
                    if (slideTextView5 != null) {
                        slideTextView5.setEnabled(false);
                    }
                    if (this.g1) {
                        km9 km9Var2 = this.l1;
                        if (km9Var2 != null) {
                            km9Var2.setVisibility(8);
                        }
                        lz1 lz1Var2 = this.i1;
                        if (lz1Var2 != null) {
                            lz1Var2.setAlpha(1.0f);
                            this.i1.setVisibility(0);
                        }
                        ti9 ti9Var4 = this.k1;
                        if (ti9Var4 != null) {
                            ti9Var4.setProgress(0.0f);
                            this.k1.i();
                        }
                        f3 = 1.0f;
                    } else {
                        zz1 zz1Var2 = this.j1;
                        if (zz1Var2 != null) {
                            zz1Var2.setVisibility(8);
                            d1();
                        }
                        lz1 lz1Var3 = this.i1;
                        if (lz1Var3 != null) {
                            i12 = 0;
                            lz1Var3.setVisibility(0);
                            f3 = 1.0f;
                            this.i1.setAlpha(1.0f);
                        } else {
                            f3 = 1.0f;
                            i12 = 0;
                        }
                        km9 km9Var3 = this.l1;
                        if (km9Var3 != null) {
                            km9Var3.setVisibility(i12);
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
                    ti9 ti9Var5 = this.k1;
                    if (ti9Var5 != null) {
                        ti9Var5.setAlpha(0.0f);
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
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(viewGroup.getMeasuredWidth() - (this.R2 == null ? w50.d(44.0f, this.N0.l(), 0) : 0), an.M(44.0f));
                        layoutParams2.gravity = 80;
                        layoutParams2.leftMargin = an.M(7.0f);
                        layoutParams2.rightMargin = an.M(7.0f);
                        this.e2.addView(this.i1, layoutParams2);
                        this.j1.setVisibility(8);
                    }
                    d1();
                    AnimatorSet animatorSet13 = new AnimatorSet();
                    if (z) {
                        this.l1.setAllowDraw(false);
                        ValueAnimator ofFloat33 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat33.addUpdateListener(new iy1(this, (byte) 15));
                        ofFloat33.addListener(new i(this));
                        ofFloat33.setDuration(this.g1 ? 490L : this.M1 ? 560L : 580L);
                        if (this.M1 && !this.g1) {
                            ofFloat33.setInterpolator(new LinearInterpolator());
                        }
                        AnimatorSet animatorSet14 = new AnimatorSet();
                        x12 x12Var5 = this.d2;
                        float[] fArr34 = new float[i4];
                        fArr34[0] = 0.0f;
                        ObjectAnimator ofFloat34 = ObjectAnimator.ofFloat(x12Var5, (Property<x12, Float>) property4, fArr34);
                        x12 x12Var6 = this.d2;
                        float[] fArr35 = new float[i4];
                        fArr35[0] = 0.0f;
                        ObjectAnimator ofFloat35 = ObjectAnimator.ofFloat(x12Var6, (Property<x12, Float>) property3, fArr35);
                        b22 b22Var4 = this.c1;
                        float[] fArr36 = new float[i4];
                        fArr36[0] = 0.0f;
                        ObjectAnimator ofFloat36 = ObjectAnimator.ofFloat(b22Var4, (Property<b22, Float>) property2, fArr36);
                        ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(this.c1, (Property<b22, Float>) property, -an.M(20.0f));
                        ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(this.c2, (Property<SlideTextView, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat39 = ObjectAnimator.ofFloat(this.k1, (Property<ti9, Float>) property2, 1.0f);
                        ObjectAnimator ofFloat40 = ObjectAnimator.ofFloat(this.k1, (Property<ti9, Float>) property4, 1.0f);
                        ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(this.k1, (Property<ti9, Float>) property3, 1.0f);
                        ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(this.U0, this.Q4, 0.0f);
                        ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(this.U0, this.S4, 0.0f);
                        ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(this.I0, (Property<o02, Float>) property2, 0.0f);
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
                            float f6 = (o3() && this.g1) ? 1.0f : 0.0f;
                            this.k1.setAlpha(0.0f);
                            this.k1.setScaleX(f6);
                            this.k1.setScaleY(f6);
                        }
                        if (this.f1 != null) {
                            i13 = 1;
                            animatorSet14.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property4, 1.0f));
                            this.f1.j(this.g1 ? e22Var2 : e22Var, true);
                        } else {
                            i13 = 1;
                        }
                        yr0 yr0Var7 = this.p0;
                        if (yr0Var7 != null) {
                            float[] fArr37 = new float[i13];
                            fArr37[0] = 0.0f;
                            ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(yr0Var7, (Property<yr0, Float>) property2, fArr37);
                            yr0 yr0Var8 = this.p0;
                            float[] fArr38 = new float[i13];
                            fArr38[0] = 0.0f;
                            ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(yr0Var8, (Property<yr0, Float>) property3, fArr38);
                            yr0 yr0Var9 = this.p0;
                            float[] fArr39 = new float[i13];
                            fArr39[0] = 0.0f;
                            ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(yr0Var9, (Property<yr0, Float>) property4, fArr39);
                            Animator[] animatorArr22 = new Animator[3];
                            animatorArr22[0] = ofFloat45;
                            animatorArr22[i13] = ofFloat46;
                            animatorArr22[2] = ofFloat47;
                            animatorSet14.playTogether(animatorArr22);
                        }
                        animatorSet14.addListener(new jz1(this, (byte) 11));
                        boolean z11 = this.M1 && !this.g1;
                        animatorSet14.setDuration(z11 ? 120L : 150L);
                        animatorSet14.setStartDelay(z11 ? 0L : 150L);
                        if (this.g1) {
                            this.j1.animate().cancel();
                            this.j1.setAlpha(0.0f);
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.j1, (Property<zz1, Float>) property2, 1.0f));
                            animatorSet13.setDuration(o3() ? 220L : 150L);
                            animatorSet13.setStartDelay(o3() ? 120L : 430L);
                        }
                        this.l3.playTogether(animatorSet14, ofFloat33, animatorSet13);
                        this.l3.addListener(new k8(this, viewGroup, layoutParams, (byte) 3));
                    } else {
                        i0();
                        this.m4.set(this.F2, Float.valueOf(1.0f));
                        this.F2.setTransformToSeekbar(1.0f);
                        if (!this.g1) {
                            float f7 = this.g5;
                            if (f7 != 0.0f && this.l1 != null) {
                                float interpolation = c93.j.getInterpolation(Math.max(0.0f, ((f7 - 0.38f) - 0.25f) / 0.37f));
                                km9 km9Var4 = this.l1;
                                if (this.M1) {
                                    interpolation = 1.0f;
                                }
                                km9Var4.setAlpha(interpolation);
                                this.l1.invalidate();
                            }
                        }
                        this.d2.setScaleY(0.0f);
                        this.d2.setScaleX(0.0f);
                        this.c1.setAlpha(0.0f);
                        this.c1.setTranslationX(-an.M(20.0f));
                        this.c2.setAlpha(0.0f);
                        this.k1.setAlpha(1.0f);
                        this.k1.setScaleY(1.0f);
                        this.k1.setScaleX(1.0f);
                        this.Q4.set(this.U0, valueOf);
                        this.S4.set(this.U0, valueOf);
                        this.I0.setAlpha(0.0f);
                        uz1 uz1Var4 = this.f1;
                        if (uz1Var4 != null) {
                            uz1Var4.j(this.g1 ? e22Var2 : e22Var, z);
                            this.d1.setAlpha(1.0f);
                            this.d1.setScaleX(1.0f);
                            this.d1.setScaleY(1.0f);
                        }
                        yr0 yr0Var10 = this.p0;
                        if (yr0Var10 != null) {
                            yr0Var10.setAlpha(0.0f);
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
                    uz1 uz1Var5 = this.f1;
                    if (uz1Var5 != null) {
                        uz1Var5.setVisibility(0);
                    }
                    this.c3 = true;
                    d1();
                    ValueAnimator g0 = g0();
                    if (g0 != null) {
                        an.i3(new az1(this, (byte) 23), 80L);
                    }
                    AnimatorSet animatorSet15 = new AnimatorSet();
                    if (g0 == null) {
                        c2 = 0;
                        i7 = 1;
                        animatorSet15.playTogether(ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f), ObjectAnimator.ofFloat(this.U0, this.S4, this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.d2, (Property<x12, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<x12, Float>) property3, 0.0f));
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
                        ofFloat48.setInterpolator(c93.g);
                        AnimatorSet animatorSet16 = this.l3;
                        Animator[] animatorArr23 = new Animator[i14];
                        animatorArr23[c2] = ofFloat48;
                        animatorSet16.playTogether(animatorArr23);
                        this.G2.h();
                    }
                    yr0 yr0Var11 = this.p0;
                    if (yr0Var11 != null) {
                        float[] fArr41 = new float[i14];
                        fArr41[c2] = 1.0f;
                        ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(yr0Var11, (Property<yr0, Float>) property4, fArr41);
                        yr0 yr0Var12 = this.p0;
                        float[] fArr42 = new float[i14];
                        fArr42[c2] = 1.0f;
                        ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(yr0Var12, (Property<yr0, Float>) property3, fArr42);
                        yr0 yr0Var13 = this.p0;
                        float[] fArr43 = new float[i14];
                        fArr43[c2] = 1.0f;
                        ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(yr0Var13, (Property<yr0, Float>) property2, fArr43);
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
                        b22 b22Var5 = this.c1;
                        float[] fArr45 = new float[i14];
                        fArr45[c2] = 0.0f;
                        ObjectAnimator ofFloat53 = ObjectAnimator.ofFloat(b22Var5, (Property<b22, Float>) property2, fArr45);
                        b22 b22Var6 = this.c1;
                        float[] fArr46 = new float[i14];
                        fArr46[c2] = -an.M(20.0f);
                        ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(b22Var6, (Property<b22, Float>) property, fArr46);
                        SlideTextView slideTextView8 = this.c2;
                        float[] fArr47 = new float[i14];
                        fArr47[c2] = 0.0f;
                        ObjectAnimator ofFloat55 = ObjectAnimator.ofFloat(slideTextView8, (Property<SlideTextView, Float>) property2, fArr47);
                        SlideTextView slideTextView9 = this.c2;
                        valueAnimator = g0;
                        float[] fArr48 = new float[1];
                        fArr48[c2] = -an.M(20.0f);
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
                        pz1 pz1Var5 = this.j2;
                        if (pz1Var5 != null && pz1Var5.getVisibility() == 0) {
                            this.j2.setScaleX(0.5f);
                            this.j2.setScaleY(0.5f);
                        }
                        pz1 pz1Var6 = this.p2;
                        if (pz1Var6 != null && pz1Var6.getVisibility() == 0) {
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
                            animatorSet15.playTogether(ObjectAnimator.ofFloat(this.h2, this.R4, (r3() || this.X6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                            animatorSet15.playTogether(A());
                            pz1 pz1Var7 = this.j2;
                            this.n2 = 1.0f;
                            z5 = false;
                            animatorSet15.playTogether(ObjectAnimator.ofFloat(pz1Var7, (Property<pz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<pz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<pz1, Float>) property4, 1.0f));
                        } else {
                            i10 = 1;
                            z5 = false;
                        }
                        t22 t22Var2 = this.e9;
                        boolean z12 = z5;
                        if (t22Var2 != null) {
                            t22Var2.e(z12 ? 1 : 0, z12, i10);
                        }
                        pz1 pz1Var8 = this.p2;
                        if (pz1Var8 != null) {
                            float[] fArr49 = new float[i10];
                            fArr49[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(pz1Var8, (Property<pz1, Float>) property3, fArr49);
                            pz1 pz1Var9 = this.p2;
                            float[] fArr50 = new float[i10];
                            fArr50[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat58 = ObjectAnimator.ofFloat(pz1Var9, (Property<pz1, Float>) property4, fArr50);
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
                            this.f1.j(this.g1 ? e22Var2 : e22Var, i10);
                        }
                        xz1 xz1Var3 = this.B2;
                        if (xz1Var3 != null) {
                            float[] fArr54 = new float[i10];
                            fArr54[0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat62 = ObjectAnimator.ofFloat(xz1Var3, (Property<xz1, Float>) property2, fArr54);
                            ValueAnimator p3 = p(0.0f);
                            Animator[] animatorArr31 = new Animator[2];
                            animatorArr31[0] = ofFloat62;
                            animatorArr31[i10] = p3;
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
                            animatorSet18.playTogether(ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f), ObjectAnimator.ofFloat(this.h2, this.R4, (r3() || this.X6) ? 0.0f : 1.0f));
                            animatorSet18.playTogether(A());
                            pz1 pz1Var10 = this.j2;
                            this.n2 = 1.0f;
                            z4 = false;
                            animatorSet18.playTogether(ObjectAnimator.ofFloat(pz1Var10, (Property<pz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<pz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<pz1, Float>) property4, 1.0f));
                        } else {
                            z4 = false;
                            r42 = true;
                        }
                        t22 t22Var3 = this.e9;
                        boolean z13 = z4;
                        int i15 = r42;
                        if (t22Var3 != null) {
                            t22Var3.e(z13 ? 1 : 0, z13, i15);
                        }
                        xz1 xz1Var4 = this.B2;
                        if (xz1Var4 != null) {
                            float[] fArr55 = new float[i15];
                            fArr55[z13 ? 1 : 0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat63 = ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property2, fArr55);
                            ValueAnimator p4 = p(0.0f);
                            Animator[] animatorArr32 = new Animator[2];
                            animatorArr32[z13 ? 1 : 0] = ofFloat63;
                            animatorArr32[i15] = p4;
                            animatorSet18.playTogether(animatorArr32);
                        }
                        j = 150;
                        animatorSet18.setDuration(150L);
                        animatorSet18.setStartDelay(110L);
                        animatorSet18.addListener(new jz1(this, (byte) 12));
                        AnimatorSet animatorSet19 = this.l3;
                        Animator[] animatorArr33 = new Animator[i15];
                        animatorArr33[0] = animatorSet18;
                        animatorSet19.playTogether(animatorArr33);
                    }
                    animatorSet15.setDuration(j);
                    animatorSet15.setStartDelay(this.G1 ? 0L : 700L);
                    animatorSet17.setDuration(this.G1 ? 110L : valueAnimator != null ? 140L : 200L);
                    animatorSet17.setStartDelay((this.G1 || valueAnimator != null) ? 0L : 200L);
                    if (valueAnimator == null || (b22Var = this.c1) == null) {
                        i8 = 1;
                        c3 = 0;
                    } else {
                        b22Var.animate().cancel();
                        this.c1.setPivotX(0.0f);
                        this.c1.setPivotY(r4.getHeight() / 2.0f);
                        AnimatorSet animatorSet20 = new AnimatorSet();
                        i8 = 1;
                        c3 = 0;
                        ObjectAnimator ofFloat64 = ObjectAnimator.ofFloat(this.c1, (Property<b22, Float>) property2, 0.0f);
                        b22 b22Var7 = this.c1;
                        animatorSet20.playTogether(ofFloat64, ObjectAnimator.ofFloat(b22Var7, (Property<b22, Float>) property, b22Var7.getTranslationX() - an.M(6.0f)), ObjectAnimator.ofFloat(this.c1, (Property<b22, Float>) property3, 0.94f), ObjectAnimator.ofFloat(this.c1, (Property<b22, Float>) property4, 0.94f));
                        animatorSet20.setDuration(140L);
                        animatorSet20.setInterpolator(c93.g);
                        this.l3.playTogether(animatorSet20);
                    }
                    this.K = 0.0f;
                    I2();
                    o02 o02Var4 = this.I0;
                    float[] fArr56 = new float[i8];
                    fArr56[c3] = 1.0f;
                    ObjectAnimator ofFloat65 = ObjectAnimator.ofFloat(o02Var4, (Property<o02, Float>) property2, fArr56);
                    ofFloat65.setStartDelay(this.G1 ? 110L : this.s == 1.0f ? 300L : 700L);
                    ofFloat65.setDuration(200L);
                    if (valueAnimator != null) {
                        ofFloat65.setStartDelay((long) Math.max(300.0f, this.X5 - 120.0f));
                        ofFloat65.setDuration(320L);
                        ofFloat65.setInterpolator(c93.g);
                        i9 = 1;
                        c4 = 0;
                        this.l3.playTogether(valueAnimator);
                        AnimatorSet x3 = x3();
                        if (x3 != null) {
                            this.l3.playTogether(x3);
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
                        duration6.setInterpolator(c93.j);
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
                    x12 x12Var7 = this.d2;
                    if (x12Var7 != null) {
                        if (this.G1) {
                            x12Var7.setScaleX(0.0f);
                            this.d2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            boolean o32 = o3();
                            x12 x12Var8 = this.d2;
                            if (o32) {
                                x12Var8.c();
                            } else {
                                x12Var8.b();
                            }
                        }
                    }
                } else {
                    uz1 uz1Var6 = this.f1;
                    if (uz1Var6 != null) {
                        uz1Var6.setVisibility(0);
                    }
                    AnimatorSet animatorSet23 = new AnimatorSet();
                    animatorSet23.playTogether(ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f), ObjectAnimator.ofFloat(this.U0, this.S4, this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.d2, (Property<x12, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<x12, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f));
                    l lVar6 = this.G2;
                    if (lVar6 != null) {
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(lVar6, (Property<l, Float>) property2, 0.0f));
                        this.G2.h();
                    }
                    yr0 yr0Var14 = this.p0;
                    if (yr0Var14 != null) {
                        f2 = 1.0f;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(yr0Var14, (Property<yr0, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<yr0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<yr0, Float>) property2, 1.0f));
                    } else {
                        f2 = 1.0f;
                    }
                    uz1 uz1Var7 = this.f1;
                    if (uz1Var7 != null) {
                        uz1Var7.setScaleX(f2);
                        this.f1.setScaleY(f2);
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, f2));
                        this.f1.j(this.g1 ? e22Var2 : e22Var, true);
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
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(this.h2, this.R4, (r3() || this.X6) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(this.h2, this.T4, 0.0f));
                        animatorSet23.playTogether(A());
                        pz1 pz1Var11 = this.j2;
                        this.n2 = 1.0f;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(pz1Var11, (Property<pz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<pz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<pz1, Float>) property4, 1.0f));
                    } else {
                        r143 = 0;
                        i11 = 1;
                    }
                    ?? r3 = this.e9;
                    if (r3 != 0) {
                        r3.e(r143, r143, i11);
                    }
                    xz1 xz1Var5 = this.B2;
                    if (xz1Var5 != null) {
                        float[] fArr60 = new float[i11];
                        fArr60[r143] = this.X6 ? 0.0f : 1.0f;
                        ObjectAnimator ofFloat67 = ObjectAnimator.ofFloat(xz1Var5, (Property<xz1, Float>) property2, fArr60);
                        ValueAnimator p5 = p(0.0f);
                        Animator[] animatorArr36 = new Animator[2];
                        animatorArr36[r143] = ofFloat67;
                        animatorArr36[i11] = p5;
                        animatorSet23.playTogether(animatorArr36);
                    }
                    animatorSet23.setDuration(150L);
                    animatorSet23.setStartDelay(200L);
                    AnimatorSet animatorSet24 = new AnimatorSet();
                    b22 b22Var8 = this.c1;
                    float[] fArr61 = new float[i11];
                    fArr61[r143] = 0.0f;
                    ObjectAnimator ofFloat68 = ObjectAnimator.ofFloat(b22Var8, (Property<b22, Float>) property2, fArr61);
                    b22 b22Var9 = this.c1;
                    float[] fArr62 = new float[i11];
                    fArr62[r143] = an.M(40.0f);
                    ObjectAnimator ofFloat69 = ObjectAnimator.ofFloat(b22Var9, (Property<b22, Float>) property, fArr62);
                    SlideTextView slideTextView10 = this.c2;
                    float[] fArr63 = new float[i11];
                    fArr63[r143] = 0.0f;
                    ObjectAnimator ofFloat70 = ObjectAnimator.ofFloat(slideTextView10, (Property<SlideTextView, Float>) property2, fArr63);
                    SlideTextView slideTextView11 = this.c2;
                    float[] fArr64 = new float[i11];
                    fArr64[r143] = an.M(40.0f);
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
                    o02 o02Var5 = this.I0;
                    float[] fArr66 = new float[i11];
                    fArr66[r143] = 1.0f;
                    ObjectAnimator ofFloat73 = ObjectAnimator.ofFloat(o02Var5, (Property<o02, Float>) property2, fArr66);
                    ofFloat73.setStartDelay(this.s == 1.0f ? 150L : 450L);
                    ofFloat73.setDuration(200L);
                    this.l3.playTogether(animatorSet23, animatorSet24, ofFloat73, ofFloat72);
                }
            }
            this.l3.addListener(new j(this, i));
            this.l3.start();
            b22 b22Var10 = this.c1;
            if (b22Var10 != null) {
                b22Var10.c();
            }
        }
        this.R3.a();
        O2(true);
        this.u7 = i;
        u0();
        if (this.o1) {
            G2(this.t7);
        }
    }

    public final void L() {
        bqd bqdVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.K8;
        ImageView imageView = this.A2;
        pz1 pz1Var = this.j2;
        nz1 nz1Var = this.U0;
        boolean z = false;
        if (i < 29 || ((bqdVar = this.N4) == null ? !fqd.I.o() : !bqdVar.a())) {
            if (this.J8) {
                this.J8 = false;
                Z1(nz1Var, false, null);
                Z1(pz1Var, false, null);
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
        this.H8.setAlpha(q28.I2);
        this.H8.setColorFilter(new PorterDuffColorFilter(fr2.f(0.2f, -1, M0(fqd.Je) | (-16777216)), PorterDuff.Mode.SRC_IN));
        this.I8.setAlpha(q28.T1);
        this.J8 = true;
        Z1(nz1Var, true, this.H8);
        Z1(pz1Var, true, this.H8);
        boolean h1 = fqd.h1(bqdVar);
        Z1(this.p2, h1, this.H8);
        Z1(imageView, h1, this.H8);
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            Z1((View) obj2, h1, this.H8);
        }
        o02 o02Var = this.I0;
        if (o02Var != null && o02Var.length() == 0) {
            z = true;
        }
        Z1(o02Var, z, this.I8);
    }

    public final boolean L0(float[] fArr) {
        wz1 wz1Var = this.N0;
        if (wz1Var != null && wz1Var.s0) {
            int[] iArr = new int[2];
            wz1Var.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - Math.round(wz1Var.getTranslationX());
            iArr[1] = iArr[1] - Math.round(wz1Var.getTranslationY());
            View rootView = wz1Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + wz1Var.n0) - wz1Var.p0 <= rootView.getWidth() && iArr[0] + wz1Var.n0 + wz1Var.p0 >= 0.0f)) {
                fArr[0] = iArr[0] + wz1Var.n0;
                fArr[1] = iArr[1] + wz1Var.o0;
                fArr[2] = wz1Var.p0;
                fArr[3] = r4 + wz1Var.q0;
                fArr[4] = r0 + wz1Var.r0;
                return true;
            }
        }
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v18 org.telegram.ui.Components.ChatActivityEnterView, still in use, count: 2, list:
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView) from 0x00ee: INVOKE 
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView)
          (wrap:sy1:0x00ea: CONSTRUCTOR 
          (r39v0 'this' org.telegram.ui.Components.ChatActivityEnterView A[IMMUTABLE_TYPE, THIS])
          (r40v0 boolean)
          (r41v0 int)
          (r42v0 int)
          (r43v0 long)
         A[MD:(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void (m), WRAPPED] (LINE:235) call: sy1.<init>(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void type: CONSTRUCTOR)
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
    /* JADX WARN: Type inference failed for: r3v10, types: [hh7, org.telegram.tgnet.TLRPC$WebPage] */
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
            Method dump skipped, instructions count: 1878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatActivityEnterView.L1(boolean, int, int, long, boolean):boolean");
    }

    public final void L2() {
        int M0 = M0(fqd.Uf);
        int M02 = M0(fqd.De);
        int M03 = M0(fqd.Pf);
        ti9 ti9Var = this.k1;
        if (ti9Var != null) {
            ti9Var.h(M0, "Cup Red");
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

    public final void M(boolean z) {
        hh7 hh7Var;
        boolean z2 = this.I3 < 0 && this.O4 && this.R2 == null && (jb4.g(this.U).e(getEditText() != null ? getEditText().toString() : null, this.V8) > 0 || ((hh7Var = this.L3) != null && hh7.o3(hh7Var.k)));
        bp0 bp0Var = this.i9;
        boolean z3 = bp0Var.f != z2;
        bp0Var.a(z2, z);
        wz1 wz1Var = this.N0;
        if (wz1Var != null) {
            wz1Var.y = z2;
            wz1Var.invalidate();
        }
        if (z3) {
            R(z);
        }
    }

    public final int M0(int i) {
        if (i == fqd.Of) {
            i = fqd.Je;
        }
        bqd bqdVar = this.N4;
        return bqdVar != null ? bqdVar.h(i) : fqd.v0(null, i, false);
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
        i12 i12Var = this.Y0;
        if (i12Var != null) {
            i12Var.G(true, z, z2, true);
        }
        U1(false, !this.b3);
    }

    public final void M2() {
        f0a f0aVar = this.u2;
        if (f0aVar != null) {
            boolean z = this.v2;
            boolean z2 = this.w2 != null && this.R2 == null;
            this.v2 = z2;
            wz1 wz1Var = this.N0;
            ImageView imageView = this.V0;
            nz1 nz1Var = this.U0;
            if (z2) {
                f0aVar.setResourcesProvider(this.N4);
                this.u2.set(this.w2);
                this.u2.setVisibility(0);
                o02 o02Var = this.I0;
                if (o02Var != null) {
                    o02Var.setVisibility(8);
                }
                nz1Var.setVisibility(8);
                imageView.setVisibility(0);
                wz1Var.setLocked(!aee.h(this.U).p());
            } else {
                f0aVar.setVisibility(8);
                o02 o02Var2 = this.I0;
                if (o02Var2 != null) {
                    o02Var2.setVisibility(0);
                }
                nz1Var.setVisibility(0);
                imageView.setVisibility(8);
                wz1Var.setLocked(false);
            }
            D2();
            if (z != this.v2) {
                R(true);
            }
        }
    }

    public final boolean N0() {
        return this.p9 == 3;
    }

    public final void N1() {
        ls5 ls5Var = this.P;
        if (ls5Var == null) {
            return;
        }
        ls5Var.v(o24.p(an.X2(oo6.a0(null, null, 2131743211, nee.k(this.H3.j(), true))), this.P.getTextPaint().getFontMetricsInt(), 20, new ey1(this, (byte) 11)));
        ls5 ls5Var2 = this.P;
        ls5Var2.h = ls5.a(ls5Var2.getText(), this.P.getTextPaint());
    }

    public final void N2(boolean z) {
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean y = cm3.y(this.I3);
        ImageView imageView = this.A2;
        if (y) {
            TLRPC.Chat O0 = wp7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            this.Y2 = wp7.w1(this.U).c4.getBoolean("silent_" + this.I3, false);
            z2 = xg2.T(O0) && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !O0.megagroup;
            this.Z2 = z2;
            if (imageView != null) {
                u83 u83Var = this.i0;
                if (u83Var == null) {
                    u83Var = new u83(getContext(), R.drawable.input_notify_on);
                    this.i0 = u83Var;
                }
                u83Var.a(this.Y2, false);
                imageView.setImageDrawable(this.i0);
            } else {
                z2 = false;
            }
            tqd tqdVar = this.h2;
            if (tqdVar != null) {
                G2(tqdVar.getVisibility() == 0 ? 1 : 0);
            }
        } else {
            z2 = false;
        }
        boolean z3 = (this.R3 == null || d() || !this.R3.N()) ? false : true;
        boolean z4 = (!z3 || this.D2 || this.x3) ? false : true;
        if (z4) {
            j0();
        }
        xz1 xz1Var = this.B2;
        if (xz1Var != null) {
            if ((xz1Var.getTag() != null && z4) || (this.B2.getTag() == null && !z4)) {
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
            xz1 xz1Var2 = this.B2;
            if (xz1Var2 != null) {
                if (z4) {
                    xz1Var2.setVisibility(0);
                }
                this.B2.setPivotX(an.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.E2 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.B2, (Property<xz1, Float>) View.ALPHA, z4 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.B2, (Property<xz1, Float>) View.SCALE_X, z4 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(this.B2, (Property<xz1, Float>) View.SCALE_Y, z4 ? 1.0f : 0.1f));
                this.E2.setDuration(180L);
                this.E2.addListener(new iz1(this, z4, (byte) 4));
                this.E2.start();
                return;
            }
            return;
        }
        xz1 xz1Var3 = this.B2;
        if (xz1Var3 == null) {
            if (imageView != null) {
                imageView.setVisibility(z2 ? 0 : 8);
                return;
            }
            return;
        }
        xz1Var3.setVisibility(z4 ? 0 : 8);
        this.B2.setAlpha(z4 ? 1.0f : 0.0f);
        this.B2.setScaleX(z4 ? 1.0f : 0.1f);
        this.B2.setScaleY(z4 ? 1.0f : 0.1f);
        if (imageView != null) {
            imageView.setVisibility((!z2 || this.B2.getVisibility() == 0) ? 8 : 0);
        }
        this.B2.setTranslationX(0.0f);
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
            d2(false, false);
            return;
        }
        boolean z3 = true;
        this.W2 = true;
        this.B0 = true;
        this.C0 = true;
        if (cm3.y(this.I3)) {
            TLRPC.Chat O0 = wp7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            z = xg2.T(O0) && !O0.megagroup;
            if (z && !O0.creator && ((tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.W2 = false;
            }
            this.B0 = xg2.s(O0);
            this.C0 = xg2.v(O0);
        } else {
            z = false;
        }
        if (!pwa.t0) {
            this.W2 = false;
        }
        if (this.W2) {
            if (pwa.L0) {
                CameraController.getInstance().initCamera(null);
            }
            z2 = wp7.g1().getBoolean(z ? "currentModeVideoChannel" : "currentModeVideo", z);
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

    public final boolean O0() {
        o02 o02Var = this.I0;
        return o02Var != null && o02Var.length() > 0;
    }

    public final void O1(dv6 dv6Var, boolean z) {
        this.V8 = dv6Var;
        if (dv6Var.m() == 1 && ((TL_bots.BotInfo) dv6Var.n(0)).user_id == this.I3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) dv6Var.n(0);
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
        xr0 xr0Var = this.r0;
        if (xr0Var != null) {
            xr0Var.E(dv6Var);
        }
        A2(z);
        M(z);
    }

    public void O2(boolean z) {
        P2(false, z);
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        lz1 lz1Var;
        float f3 = 0.0f;
        if (i == 0) {
            gte gteVar = this.V1;
            if (gteVar != null) {
                gteVar.setVisibleHeight(f);
            }
            if (this.G2 != null) {
                if (this.M1 && this.d6 && (lz1Var = this.i1) != null && lz1Var.getVisibility() == 0) {
                    f3 = -Math.max(0.0f, f - an.M(44.0f));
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
                sla slaVar = this.M0;
                slaVar.setAlpha(f);
                slaVar.setScaleX(an.V1(0.5f, 1.0f, f));
                slaVar.setScaleY(an.V1(0.5f, 1.0f, f));
                slaVar.setVisibility(f <= 0.0f ? 4 : 0);
            } else if (i == 3) {
                float V1 = an.V1(1.0f, 0.79f, f);
                lz1 lz1Var2 = this.s2;
                lz1Var2.setScaleX(V1);
                lz1Var2.setScaleY(an.V1(1.0f, 0.79f, f));
                float V12 = an.V1(0.79f, 1.0f, f);
                ImageView imageView = this.t2;
                imageView.setScaleX(V12);
                imageView.setScaleY(an.V1(0.79f, 1.0f, f));
                imageView.setVisibility(f <= 0.0f ? 8 : 0);
                imageView.setAlpha(f);
                wz1 wz1Var = this.N0;
                if (wz1Var != null) {
                    wz1Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final void P0() {
        ls5 ls5Var = this.R;
        if (ls5Var != null) {
            ls5Var.f(true);
        }
        ls5 ls5Var2 = this.P;
        if (ls5Var2 != null) {
            ls5Var2.f(true);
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

    public final void P2(boolean z, boolean z2) {
        TLRPC.Chat chat;
        TLRPC.Peer peer;
        float f;
        float f2;
        float f3;
        o02 o02Var;
        jpa jpaVar;
        jpa jpaVar2;
        AnimatorSet animatorSet;
        lz1 lz1Var;
        if (this.R3 != null) {
            d0();
            if (this.o9) {
                peer = this.R3.f();
                chat = null;
            } else {
                TLRPC.Chat O0 = wp7.w1(this.U).O0(Long.valueOf(-this.I3));
                TLRPC.ChatFull P0 = wp7.w1(this.U).P0(-this.I3);
                TLRPC.Peer peer2 = P0 != null ? P0.default_send_as : null;
                chat = O0;
                peer = peer2;
            }
            if (peer == null && this.R3.p() != null && !this.R3.p().peers.isEmpty()) {
                peer = this.R3.p().peers.get(0).peer;
            }
            qx1 qx1Var = this.H3;
            boolean z3 = (z || peer == null || (this.R3.p() != null && this.R3.p().peers.size() <= 1) || Y0() || c1() || (((animatorSet = this.l3) != null && animatorSet.isRunning() && !this.b6) || (((lz1Var = this.i1) != null && lz1Var.getVisibility() == 0) || ((!this.o9 && ((xg2.V(chat) && !xg2.k(chat)) || xg2.p0(chat))) || (qx1Var != null && qx1Var.k4 == 9))))) ? false : true;
            if (z3) {
                k0();
            }
            if (peer != null) {
                long j = peer.channel_id;
                int i = this.U;
                if (j != 0) {
                    TLRPC.Chat O02 = wp7.w1(i).O0(Long.valueOf(peer.channel_id));
                    if (O02 != null && (jpaVar2 = this.t0) != null) {
                        jpaVar2.setAvatar(O02);
                        this.t0.setContentDescription(oo6.a0(null, null, 2131754771, O02.title));
                    }
                } else {
                    TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(peer.user_id));
                    if (b2 != null && (jpaVar = this.t0) != null) {
                        jpaVar.setAvatar(b2);
                        this.t0.setContentDescription(oo6.a0(null, null, 2131754771, a03.m(0, b2.first_name, b2.last_name)));
                    }
                }
            }
            jpa jpaVar3 = this.t0;
            boolean z4 = jpaVar3 != null && jpaVar3.getVisibility() == 0;
            int M = an.M(2.0f);
            float f4 = 1.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            jpa jpaVar4 = this.t0;
            if (jpaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jpaVar4.getLayoutParams();
                jpa jpaVar5 = this.t0;
                if (z3) {
                    f3 = ((-jpaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-jpaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                jpa jpaVar6 = this.t0;
                ValueAnimator valueAnimator = jpaVar6 == null ? null : (ValueAnimator) jpaVar6.getTag();
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.t0.setTag(null);
                }
                nz1 nz1Var = this.U0;
                if (!z3 && this.t0 != null && m0() && this.x3 && (o02Var = this.I0) != null && z2) {
                    float translationX = this.I0.getTranslationX() + o02Var.getLeft();
                    float translationX2 = nz1Var.getTranslationX() + nz1Var.getLeft();
                    this.t0.setVisibility(8);
                    this.t0.setTranslationX(0.0f);
                    this.t0.setAlpha(0.0f);
                    o02 o02Var2 = this.I0;
                    o02Var2.getViewTreeObserver().addOnPreDrawListener(new d12(this, o02Var2, translationX, translationX2));
                    return;
                }
                if ((this.o9 || (qx1Var != null && qx1Var.k7() == 0 && qx1Var.l6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    jpa jpaVar7 = this.t0;
                    if (jpaVar7 != null) {
                        jpaVar7.setTranslationX(f3);
                    }
                    this.K = f3;
                    I2();
                    float f5 = f2;
                    float f6 = f4;
                    float f7 = f3;
                    duration.addUpdateListener(new jy1(this, f7, f5, f, f6, (byte) 1));
                    duration.addListener(new e12(this, z3, f, f7, f6, f5));
                    duration.start();
                    jpa jpaVar8 = this.t0;
                    if (jpaVar8 != null) {
                        jpaVar8.setTag(duration);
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
                jpa jpaVar9 = this.t0;
                if (jpaVar9 != null) {
                    jpaVar9.setVisibility(z5 ? 0 : 8);
                    this.t0.setTranslationX(f9);
                }
                float f10 = z5 ? f9 : 0.0f;
                nz1Var.setTranslationX(f10);
                this.K = f10;
                I2();
                jpa jpaVar10 = this.t0;
                if (jpaVar10 != null) {
                    jpaVar10.setAlpha(f8);
                    this.t0.setTag(null);
                }
            }
        }
    }

    @Override // b5b
    public final void Q(int i, boolean z) {
        hh7 hh7Var;
        o02 o02Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z2;
        int i2;
        int i3;
        m8f m8fVar;
        boolean z3 = false;
        if (this.J2 != 0) {
            this.D3 = i;
            this.E3 = z;
            this.r3 = i > 0;
            J();
            return;
        }
        if (i > an.M(50.0f) && this.r3 && !an.E) {
            if (z) {
                this.q3 = i;
                wp7.f1().edit().putInt("kbd_height_land3", this.q3).commit();
            } else {
                this.p3 = i;
                wp7.f1().edit().putInt("kbd_height", this.p3).commit();
            }
        }
        if (this.r3 && this.a1 && this.Y0 == null) {
            this.a1 = false;
        }
        boolean Z0 = Z0();
        c5b c5bVar = this.e2;
        qx1 qx1Var = this.H3;
        if (Z0) {
            int i4 = z ? this.q3 : this.p3;
            if (qx1Var != null && qx1Var.getParentLayout() != null) {
                i4 -= ((ActionBarLayout) qx1Var.getParentLayout()).u(false);
            }
            if (this.X2 == 1) {
                f12 f12Var = this.z2;
                if (!f12Var.f) {
                    i4 = Math.min(f12Var.getKeyboardHeight(), i4);
                }
            }
            int i5 = this.X2;
            View view = i5 == 0 ? this.Y0 : i5 == 1 ? this.z2 : null;
            f12 f12Var2 = this.z2;
            if (f12Var2 != null) {
                f12Var2.setPanelHeight(i4);
                m8f m8fVar2 = this.d9;
                if (m8fVar2 != null && i4 > 0 && this.X2 == 1) {
                    ((p8f) m8fVar2).h(i4);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.s4 && !this.r4 && (((i2 = layoutParams.width) != (i3 = an.q.x) || layoutParams.height != i4) && ((m8fVar = this.d9) == null || i2 != -1 || layoutParams.height != -1))) {
                    if (m8fVar == null) {
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        view.setLayoutParams(layoutParams);
                    }
                    if (c5bVar != null) {
                        int i6 = this.s3;
                        this.s3 = layoutParams.height;
                        c5bVar.requestLayout();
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
                            this.Z0.addListener(new jz1(this, z3 ? 1 : 0));
                            an.i3(this.P4, 50L);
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
        J();
        if (this.r3 && Z0() && this.t4 == null) {
            o2(0, this.X2, true, true);
        } else if (!this.r3 && !Z0() && (hh7Var = this.e3) != null && this.L3 != hh7Var && !N0() && !B() && !org.telegram.ui.ActionBar.e.hasSheets(qx1Var) && (((o02Var = this.I0) == null || TextUtils.isEmpty(o02Var.getText())) && (tL_replyKeyboardMarkup = this.f3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            kb kbVar = c5bVar.L;
            if (kbVar.f) {
                kbVar.j();
            } else {
                kbVar.v = true;
            }
            o2(1, 1, false, true);
        }
        if (this.s3 != 0 && !(z2 = this.r3) && z2 != z4 && !Z0()) {
            this.s3 = 0;
            c5bVar.requestLayout();
        }
        if (this.r3 && this.c4) {
            this.c4 = false;
            if (this.h4) {
                this.h4 = false;
                this.z2.setButtons(this.f3);
            }
            an.r(this.j4);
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
    public final void Q1(hh7 hh7Var, boolean z, boolean z2) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        o02 o02Var;
        hh7 hh7Var2 = this.L3;
        if (hh7Var2 != null && hh7Var2 == this.e3 && hh7Var2 != hh7Var) {
            this.O3 = hh7Var;
            return;
        }
        hh7 hh7Var3 = this.e3;
        if (hh7Var3 != null) {
            if (hh7Var3 == hh7Var) {
                return;
            }
        } else if (hh7Var == null) {
            return;
        }
        if (this.z2 == null) {
            f12 f12Var = new f12(this, this.G3, this.N4);
            this.z2 = f12Var;
            f12Var.setVisibility(8);
            this.b1 = false;
            this.z2.setDelegate(new bz1(this));
            this.f2.addView(this.z2);
        }
        this.e3 = hh7Var;
        if (hh7Var != null) {
            TLRPC.ReplyMarkup replyMarkup = hh7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyKeyboardMarkup) {
                tL_replyKeyboardMarkup = (TLRPC.TL_replyKeyboardMarkup) replyMarkup;
                this.f3 = tL_replyKeyboardMarkup;
                f12 f12Var2 = this.z2;
                Point point = an.q;
                f12Var2.setPanelHeight(point.x <= point.y ? this.q3 : this.p3);
                if (this.f3 == null) {
                    SharedPreferences sharedPreferences = wp7.w1(this.U).d4;
                    if (this.e3 != this.L3 && hh7Var != null) {
                        if (this.f3.single_use) {
                        }
                        if (!this.f3.is_persistent) {
                        }
                    }
                    boolean z3 = true;
                    boolean z4 = z ? z3 : false;
                    this.z2.setButtons(this.f3);
                    if (z4 && (((o02Var = this.I0) == null || o02Var.length() == 0) && !Z0())) {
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
        f12 f12Var22 = this.z2;
        Point point2 = an.q;
        f12Var22.setPanelHeight(point2.x <= point2.y ? this.q3 : this.p3);
        if (this.f3 == null) {
        }
        A2(true);
    }

    public final void Q2() {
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
            boolean x = x();
            int i = this.U;
            if (x) {
                int[] iArr = wp7.w1(i).Z3;
                b = (iArr == null || iArr.length <= 2) ? 400 : iArr[2];
            } else {
                b = es5.b(i, (int) starsPrice, 1);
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
                        this.f0.setTextColor(M0(i2 < 0 ? fqd.j7 : fqd.s6));
                        return;
                    }
                }
                NumberTextView numberTextView2 = this.f0;
                if (numberTextView2 != null) {
                    numberTextView2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new jz1(this, (byte) 3));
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
        wz1 wz1Var;
        String str;
        a aVar;
        ImageView imageView;
        int i;
        boolean z2;
        AnimatorSet animatorSet;
        ?? r15;
        ImageView imageView2;
        boolean z3;
        pz1 pz1Var;
        pz1 pz1Var2;
        AnimatorSet animatorSet2;
        int i2;
        float f;
        pz1 pz1Var3;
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
        Q2();
        o02 o02Var = this.I0;
        CharSequence q1 = o02Var == null ? "" : an.q1(o02Var.getTextToUse());
        int i4 = this.K0;
        wz1 wz1Var2 = this.N0;
        kz1 kz1Var = this.R4;
        a aVar2 = this.d1;
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Property property3 = View.ALPHA;
        tqd tqdVar = this.h2;
        uz1 uz1Var = this.f1;
        z12 z12Var = this.J0;
        pz1 pz1Var4 = this.j2;
        ImageView imageView4 = this.T0;
        boolean z6 = z5;
        if (i4 <= 0 || i4 == Integer.MAX_VALUE || f1()) {
            int length = q1.length();
            bp0 bp0Var = this.h9;
            if (length > 0 || this.z3 || this.v2 || this.T3 != null || this.W3 != null || ((this.K0 == Integer.MAX_VALUE && !f1()) || ((this.o9 && getStarsPrice() > 0) || bp0Var.f))) {
                o02 o02Var2 = this.I0;
                String caption = o02Var2 == null ? null : o02Var2.getCaption();
                boolean z7 = caption != null && (getSendButtonInternal().getVisibility() == 0 || ((pz1Var2 = this.W0) != null && pz1Var2.getVisibility() == 0));
                boolean z8 = caption == null && (imageView4.getVisibility() == 0 || ((pz1Var = this.W0) != null && pz1Var.getVisibility() == 0));
                int M0 = (this.K0 != Integer.MAX_VALUE || f1()) ? M0(fqd.Je) : M0(fqd.Fl);
                boolean X0 = X0();
                wz1Var = wz1Var2;
                if (M0 != this.O0) {
                    this.O0 = M0;
                    Drawable background = wz1Var.getBackground();
                    int i5 = M0;
                    int red = Color.red(i5);
                    aVar = aVar2;
                    int green = Color.green(i5);
                    str = caption;
                    int blue = Color.blue(i5);
                    imageView = imageView4;
                    fqd.G1(background, Color.argb(24, red, green, blue), true);
                } else {
                    str = caption;
                    aVar = aVar2;
                    imageView = imageView4;
                }
                if (aVar.getVisibility() != 0 && z12Var.getVisibility() != 0 && !z7 && !z8 && !bp0Var.f) {
                    t22 t22Var = this.e9;
                    if (t22Var != null) {
                        t22Var.e(0, X0 && !r3(), true);
                        if (pz1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator = this.i2;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.i2 = null;
                            }
                            ViewPropertyAnimator animate = pz1Var4.animate();
                            float f2 = z(X0) ? 0.0f : 1.0f;
                            this.n2 = f2;
                            ViewPropertyAnimator duration = animate.alpha(f2).scaleX(z(X0) ? 0.5f : 1.0f).scaleY(z(X0) ? 0.5f : 1.0f).setInterpolator(c93.h).setDuration(320L);
                            this.i2 = duration;
                            duration.start();
                        }
                    }
                } else {
                    if (!z6) {
                        ImageView imageView5 = imageView;
                        String str2 = str;
                        uz1Var.setScaleX(0.1f);
                        uz1Var.setScaleY(0.1f);
                        uz1Var.setAlpha(0.0f);
                        aVar.setVisibility(8);
                        if (z12Var.getVisibility() == 0) {
                            z12Var.setScaleX(0.1f);
                            z12Var.setScaleY(0.1f);
                            z12Var.setAlpha(0.0f);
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
                        pz1 pz1Var5 = this.W0;
                        if (pz1Var5 == null || pz1Var5.getVisibility() != 0) {
                            i = 8;
                        } else {
                            this.W0.setScaleX(0.1f);
                            this.W0.setScaleY(0.1f);
                            this.W0.setAlpha(0.0f);
                            i = 8;
                            this.W0.setVisibility(8);
                        }
                        if (tqdVar != null) {
                            tqdVar.setVisibility(i);
                            if (this.R3 != null && getVisibility() == 0) {
                                this.R3.I();
                            }
                            G2(0);
                            t22 t22Var2 = this.e9;
                            if (t22Var2 != null) {
                                t22Var2.e(0, X0 && !r3(), true);
                                if (pz1Var4 != null) {
                                    float f3 = z(X0) ? 0.0f : 1.0f;
                                    this.n2 = f3;
                                    pz1Var4.setAlpha(f3);
                                    pz1Var4.setScaleX(z(X0) ? 0.5f : 1.0f);
                                    pz1Var4.setScaleY(z(X0) ? 0.5f : 1.0f);
                                }
                            } else if (pz1Var4 != null) {
                                this.n2 = 0.0f;
                                pz1Var4.setAlpha(0.0f);
                                pz1Var4.setScaleX(0.5f);
                                pz1Var4.setScaleY(0.5f);
                            }
                        }
                        z2 = true;
                        this.D2 = true;
                        if (this.B2 != null) {
                            s12 s12Var = this.R3;
                            if (s12Var != null && s12Var.N()) {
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
                            imageView3.animate().translationX(z3 ? -w50.d(64.0f, wz1Var.l(), 0) : an.M(42.0f)).setDuration(320L).setInterpolator(c93.h).start();
                            return;
                        } else {
                            imageView3.setTranslationX(z3 ? -w50.d(64.0f, wz1Var.l(), 0) : an.M(42.0f));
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
                    if (tqdVar != null) {
                        this.k3 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(tqdVar, kz1Var, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(tqdVar, (Property<tqd, Float>) property, 0.5f));
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        t22 t22Var3 = this.e9;
                        if (t22Var3 != null) {
                            t22Var3.e(0, X0 && !r3(), true);
                            if (pz1Var4 != null) {
                                float f4 = z(X0) ? 0.0f : 1.0f;
                                this.n2 = f4;
                                arrayList.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property3, f4));
                                arrayList.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property, z(X0) ? 0.5f : 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property2, z(X0) ? 0.5f : 1.0f));
                            }
                        } else if (pz1Var4 != null) {
                            this.n2 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property3, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property, 0.5f));
                            arrayList.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property2, 0.5f));
                        }
                        s12 s12Var2 = this.R3;
                        boolean z10 = s12Var2 != null && s12Var2.N();
                        this.D2 = true;
                        xz1 xz1Var = this.B2;
                        if (xz1Var != null) {
                            xz1Var.setScaleY(1.0f);
                            xz1 xz1Var2 = this.B2;
                            if (z10) {
                                xz1Var2.setTag(null);
                                arrayList.add(ObjectAnimator.ofFloat(this.B2, (Property<xz1, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(this.B2, (Property<xz1, Float>) property, 0.0f));
                                arrayList.add(p(0.0f));
                            } else {
                                xz1Var2.setAlpha(0.0f);
                                this.B2.setScaleX(0.0f);
                                this.B2.setTranslationX(0.0f);
                            }
                        }
                        this.k3.playTogether(arrayList);
                        this.k3.setDuration(100L);
                        this.k3.addListener(new iz1(this, z10, b2));
                        this.k3.start();
                        G2(0);
                        if (this.R3 != null && getVisibility() == 0) {
                            this.R3.I();
                        }
                    }
                    this.j3 = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    if (aVar.getVisibility() == 0) {
                        r15 = 0;
                        arrayList2.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property2, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property3, 0.0f));
                    } else {
                        r15 = 0;
                    }
                    pz1 pz1Var6 = this.W0;
                    if (pz1Var6 != null && pz1Var6.getVisibility() == 0) {
                        pz1 pz1Var7 = this.W0;
                        float[] fArr = new float[1];
                        fArr[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(pz1Var7, (Property<pz1, Float>) property, fArr));
                        pz1 pz1Var8 = this.W0;
                        float[] fArr2 = new float[1];
                        fArr2[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(pz1Var8, (Property<pz1, Float>) property2, fArr2));
                        pz1 pz1Var9 = this.W0;
                        float[] fArr3 = new float[1];
                        fArr3[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(pz1Var9, (Property<pz1, Float>) property3, fArr3));
                    }
                    if (z12Var.getVisibility() == 0) {
                        float[] fArr4 = new float[1];
                        fArr4[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property, fArr4));
                        float[] fArr5 = new float[1];
                        fArr5[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property2, fArr5));
                        float[] fArr6 = new float[1];
                        fArr6[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property3, fArr6));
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
                        this.j3.setInterpolator(c93.h);
                        this.j3.addListener(new v5((Object) this, (Object) str, (byte) 13));
                        this.j3.start();
                    }
                    imageView2 = imageView;
                    if (str == null) {
                    }
                    this.j3.playTogether(arrayList2);
                    this.j3.setDuration(220L);
                    this.j3.setInterpolator(c93.h);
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
            if (this.Y0 == null || !this.a1 || (!(this.p4 || (this.q4 && this.J2 == 2)) || an.E || this.o9)) {
                if (getSendButtonInternal().getVisibility() == 0 || imageView4.getVisibility() == 0 || (((pz1Var3 = this.W0) != null && pz1Var3.getVisibility() == 0) || z12Var.getVisibility() == 0)) {
                    if (!z6) {
                        z12Var.setScaleX(0.1f);
                        z12Var.setScaleY(0.1f);
                        z12Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        getSendButtonInternal().setVisibility(8);
                        imageView4.setScaleX(0.1f);
                        imageView4.setScaleY(0.1f);
                        imageView4.setAlpha(0.0f);
                        imageView4.setVisibility(8);
                        pz1 pz1Var10 = this.W0;
                        if (pz1Var10 != null) {
                            pz1Var10.setScaleX(0.1f);
                            this.W0.setScaleY(0.1f);
                            this.W0.setAlpha(0.0f);
                            this.W0.setVisibility(8);
                        }
                        uz1Var.setScaleX(1.0f);
                        uz1Var.setScaleY(1.0f);
                        uz1Var.setAlpha(1.0f);
                        aVar2.setVisibility(0);
                        if (tqdVar != null) {
                            if (getVisibility() == 0) {
                                this.R3.s1();
                            }
                            this.I = 1.0f;
                            z2();
                            tqdVar.setScaleX(1.0f);
                            tqdVar.setVisibility(0);
                            G2(1);
                        }
                        if (pz1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.i2 = null;
                            }
                            this.n2 = 1.0f;
                            pz1Var4.setAlpha(1.0f);
                            pz1Var4.setScaleX(1.0f);
                            pz1Var4.setScaleY(1.0f);
                        }
                        this.D2 = false;
                        s12 s12Var3 = this.R3;
                        if (s12Var3 != null && s12Var3.N()) {
                            j0();
                        }
                        if (this.B2 != null) {
                            s12 s12Var4 = this.R3;
                            if (s12Var4 != null && s12Var4.N()) {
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
                        if (tqdVar != null) {
                            if (tqdVar.getVisibility() != 0) {
                                tqdVar.setVisibility(0);
                                this.I = 0.0f;
                                z2();
                                tqdVar.setScaleX(0.0f);
                            }
                            this.k3 = new AnimatorSet();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ObjectAnimator.ofFloat(tqdVar, kz1Var, 1.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(tqdVar, (Property<tqd, Float>) property, 1.0f));
                            t22 t22Var4 = this.e9;
                            if (t22Var4 != null) {
                                t22Var4.e(0, false, true);
                            }
                            if (pz1Var4 != null) {
                                ViewPropertyAnimator viewPropertyAnimator4 = this.i2;
                                if (viewPropertyAnimator4 != null) {
                                    viewPropertyAnimator4.cancel();
                                    this.i2 = null;
                                }
                                this.n2 = 1.0f;
                                arrayList3.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property3, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property2, 1.0f));
                            }
                            s12 s12Var5 = this.R3;
                            boolean z11 = s12Var5 != null && s12Var5.N();
                            this.D2 = false;
                            if (z11) {
                                j0();
                            }
                            xz1 xz1Var3 = this.B2;
                            if (xz1Var3 != null) {
                                if (z11) {
                                    xz1Var3.setVisibility(0);
                                    this.B2.setTag(1);
                                    this.B2.setPivotX(an.M(44.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.B2, (Property<xz1, Float>) property3, 1.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.B2, (Property<xz1, Float>) property, 1.0f));
                                    arrayList3.add(p(0.0f));
                                    ImageView imageView7 = this.A2;
                                    if (imageView7 != null && imageView7.getVisibility() == 0) {
                                        imageView7.setVisibility(8);
                                    }
                                } else {
                                    xz1Var3.setAlpha(1.0f);
                                    this.B2.setScaleX(1.0f);
                                    this.B2.setScaleY(1.0f);
                                    this.B2.setTranslationX(0.0f);
                                }
                            }
                            this.k3.playTogether(arrayList3);
                            this.k3.setDuration(100L);
                            this.k3.addListener(new jz1(this, (byte) 9));
                            this.k3.start();
                            G2(1);
                            if (getVisibility() == 0) {
                                this.R3.s1();
                            }
                        }
                        aVar2.setVisibility(0);
                        this.j3 = new AnimatorSet();
                        this.n3 = (byte) 2;
                        ArrayList arrayList4 = new ArrayList();
                        qx1 qx1Var = this.H3;
                        TLRPC.Chat e = qx1Var == null ? null : qx1Var.e();
                        TLRPC.UserFull userFull = qx1Var == null ? this.O : qx1Var.z8;
                        if (e != null) {
                            if (!xg2.v(e)) {
                                if (!xg2.s(e)) {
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
                            arrayList4.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property, fArr13));
                            float[] fArr14 = new float[i2];
                            fArr14[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property2, fArr14));
                            float[] fArr15 = new float[i2];
                            fArr15[0] = f;
                            arrayList4.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property3, fArr15));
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
                                pz1 pz1Var11 = this.W0;
                                if (pz1Var11 != null && pz1Var11.getVisibility() == 0) {
                                    pz1 pz1Var12 = this.W0;
                                    float[] fArr19 = new float[i2];
                                    fArr19[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(pz1Var12, (Property<pz1, Float>) property, fArr19));
                                    pz1 pz1Var13 = this.W0;
                                    float[] fArr20 = new float[i2];
                                    fArr20[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(pz1Var13, (Property<pz1, Float>) property2, fArr20));
                                    pz1 pz1Var14 = this.W0;
                                    float[] fArr21 = new float[i2];
                                    fArr21[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(pz1Var14, (Property<pz1, Float>) property3, fArr21));
                                } else if (z12Var.getVisibility() == 0) {
                                    float[] fArr22 = new float[i2];
                                    fArr22[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property, fArr22));
                                    float[] fArr23 = new float[i2];
                                    fArr23[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property2, fArr23));
                                    float[] fArr24 = new float[i2];
                                    fArr24[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property3, fArr24));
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
                            this.j3.addListener(new jz1(this, (byte) 10));
                            this.j3.start();
                        }
                        i2 = 1;
                        float[] fArr132 = new float[i2];
                        fArr132[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property, fArr132));
                        float[] fArr142 = new float[i2];
                        fArr142[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property2, fArr142));
                        float[] fArr152 = new float[i2];
                        fArr152[0] = f;
                        arrayList4.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property3, fArr152));
                        if (imageView4.getVisibility() != 0) {
                        }
                        this.j3.playTogether(arrayList4);
                        this.j3.setDuration(150L);
                        this.j3.addListener(new jz1(this, (byte) 10));
                        this.j3.start();
                    }
                }
            } else if (!z6) {
                z12Var.setScaleX(0.1f);
                z12Var.setScaleY(0.1f);
                z12Var.setAlpha(0.0f);
                setSlowModeButtonVisible(false);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                uz1Var.setScaleX(0.1f);
                uz1Var.setScaleY(0.1f);
                uz1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                c0();
                this.W0.setScaleX(1.0f);
                this.W0.setScaleY(1.0f);
                this.W0.setAlpha(1.0f);
                this.W0.setVisibility(0);
                if (tqdVar != null) {
                    if (getVisibility() == 0) {
                        this.R3.s1();
                    }
                    tqdVar.setVisibility(0);
                    G2(1);
                }
                this.D2 = false;
                s12 s12Var6 = this.R3;
                boolean z12 = s12Var6 != null && s12Var6.N();
                if (z12) {
                    j0();
                }
                xz1 xz1Var4 = this.B2;
                if (xz1Var4 != null) {
                    if (z12) {
                        xz1Var4.setVisibility(0);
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
                if (tqdVar != null && !this.o3) {
                    tqdVar.setVisibility(0);
                    this.k3 = new AnimatorSet();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ObjectAnimator.ofFloat(tqdVar, kz1Var, 1.0f));
                    arrayList5.add(ObjectAnimator.ofFloat(tqdVar, (Property<tqd, Float>) property, 1.0f));
                    t22 t22Var5 = this.e9;
                    if (t22Var5 != null) {
                        t22Var5.e(0, false, true);
                    }
                    if (pz1Var4 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.i2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 1.0f;
                        arrayList5.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property3, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property2, 1.0f));
                    }
                    s12 s12Var7 = this.R3;
                    boolean z13 = s12Var7 != null && s12Var7.N();
                    this.D2 = false;
                    if (z13) {
                        j0();
                    }
                    xz1 xz1Var5 = this.B2;
                    if (xz1Var5 != null) {
                        xz1Var5.setScaleY(1.0f);
                        xz1 xz1Var6 = this.B2;
                        if (z13) {
                            xz1Var6.setVisibility(0);
                            this.B2.setTag(1);
                            this.B2.setPivotX(an.M(44.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.B2, (Property<xz1, Float>) property3, 1.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.B2, (Property<xz1, Float>) property, 1.0f));
                            arrayList5.add(p(0.0f));
                        } else {
                            xz1Var6.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                            this.B2.setTranslationX(0.0f);
                        }
                    }
                    this.k3.playTogether(arrayList5);
                    this.k3.setDuration(100L);
                    this.k3.addListener(new jz1(this, (byte) 7));
                    this.k3.start();
                    G2(1);
                    if (getVisibility() == 0) {
                        this.R3.s1();
                    }
                }
                c0();
                this.W0.setVisibility(0);
                this.j3 = new AnimatorSet();
                this.n3 = (byte) 4;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<pz1, Float>) property, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<pz1, Float>) property2, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<pz1, Float>) property3, 1.0f));
                if (imageView4.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property3, 0.0f));
                } else if (aVar2.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property3, 0.0f));
                } else if (z12Var.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property3, 0.0f));
                } else {
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property3, 0.0f));
                }
                this.j3.playTogether(arrayList6);
                this.j3.setDuration(250L);
                this.j3.addListener(new jz1(this, (byte) 8));
                this.j3.start();
            }
        } else if (z12Var.getVisibility() != 0) {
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
                if (tqdVar != null) {
                    this.k3 = new AnimatorSet();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(ObjectAnimator.ofFloat(tqdVar, kz1Var, 0.0f));
                    arrayList7.add(ObjectAnimator.ofFloat(tqdVar, (Property<tqd, Float>) property, 0.5f));
                    this.D2 = false;
                    s12 s12Var8 = this.R3;
                    boolean z14 = s12Var8 != null && s12Var8.N();
                    if (z14) {
                        j0();
                    }
                    t22 t22Var6 = this.e9;
                    if (t22Var6 != null) {
                        t22Var6.e(0, false, true);
                    }
                    if (pz1Var4 != null) {
                        this.n2 = 0.0f;
                        arrayList7.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property3, 0.0f));
                        arrayList7.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property, 0.5f));
                        arrayList7.add(ObjectAnimator.ofFloat(pz1Var4, (Property<pz1, Float>) property2, 0.5f));
                    }
                    xz1 xz1Var7 = this.B2;
                    if (xz1Var7 != null) {
                        xz1Var7.setScaleY(1.0f);
                        xz1 xz1Var8 = this.B2;
                        if (z14) {
                            xz1Var8.setVisibility(0);
                            this.B2.setTag(1);
                            this.B2.setPivotX(an.M(44.0f));
                            arrayList7.add(p(0.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.B2, (Property<xz1, Float>) property3, 1.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.B2, (Property<xz1, Float>) property, 1.0f));
                        } else {
                            xz1Var8.setTranslationX(0.0f);
                            this.B2.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                        }
                    }
                    this.k3.playTogether(arrayList7);
                    this.k3.setDuration(100L);
                    this.k3.addListener(new jz1(this, (byte) 5));
                    this.k3.start();
                    G2(0);
                    if (this.R3 != null && getVisibility() == 0) {
                        this.R3.I();
                    }
                    b3 = 5;
                }
                this.n3 = b3;
                this.j3 = new AnimatorSet();
                ArrayList arrayList8 = new ArrayList();
                if (aVar2.getVisibility() == 0) {
                    r152 = 0;
                    arrayList8.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property2, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property3, 0.0f));
                } else {
                    r152 = 0;
                }
                pz1 pz1Var15 = this.W0;
                if (pz1Var15 != null && pz1Var15.getVisibility() == 0) {
                    pz1 pz1Var16 = this.W0;
                    float[] fArr28 = new float[1];
                    fArr28[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(pz1Var16, (Property<pz1, Float>) property, fArr28));
                    pz1 pz1Var17 = this.W0;
                    float[] fArr29 = new float[1];
                    fArr29[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(pz1Var17, (Property<pz1, Float>) property2, fArr29));
                    pz1 pz1Var18 = this.W0;
                    float[] fArr30 = new float[1];
                    fArr30[r152] = 0.0f;
                    arrayList8.add(ObjectAnimator.ofFloat(pz1Var18, (Property<pz1, Float>) property3, fArr30));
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
                arrayList8.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property, fArr34));
                float[] fArr35 = new float[1];
                fArr35[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property2, fArr35));
                float[] fArr36 = new float[1];
                fArr36[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(z12Var, (Property<z12, Float>) property3, fArr36));
                setSlowModeButtonVisible(true);
                this.j3.playTogether(arrayList8);
                this.j3.setDuration(220L);
                this.j3.setInterpolator(c93.h);
                this.j3.addListener(new jz1(this, (byte) 6));
                this.j3.start();
            } else {
                z12Var.setScaleX(1.0f);
                z12Var.setScaleY(1.0f);
                z12Var.setAlpha(1.0f);
                setSlowModeButtonVisible(true);
                uz1Var.setScaleX(0.1f);
                uz1Var.setScaleY(0.1f);
                uz1Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                pz1 pz1Var19 = this.W0;
                if (pz1Var19 == null || pz1Var19.getVisibility() != 0) {
                    i3 = 8;
                } else {
                    this.W0.setScaleX(0.1f);
                    this.W0.setScaleY(0.1f);
                    this.W0.setAlpha(0.0f);
                    i3 = 8;
                    this.W0.setVisibility(8);
                }
                if (tqdVar != null) {
                    tqdVar.setVisibility(i3);
                    if (this.R3 != null && getVisibility() == 0) {
                        this.R3.I();
                    }
                    z4 = false;
                    G2(0);
                    t22 t22Var7 = this.e9;
                    if (t22Var7 != null) {
                        t22Var7.e(0, false, false);
                    }
                    if (pz1Var4 != null) {
                        this.n2 = 0.0f;
                        pz1Var4.setAlpha(0.0f);
                        pz1Var4.setScaleX(0.5f);
                        pz1Var4.setScaleY(0.5f);
                    }
                } else {
                    z4 = false;
                }
                this.D2 = z4;
                s12 s12Var9 = this.R3;
                boolean z15 = s12Var9 != null && s12Var9.N();
                if (z15) {
                    j0();
                }
                xz1 xz1Var9 = this.B2;
                if (xz1Var9 != null) {
                    if (z15) {
                        xz1Var9.setVisibility(0);
                        this.B2.setTag(1);
                    }
                    this.B2.setTranslationX(0.0f);
                    this.B2.setAlpha(1.0f);
                    this.B2.setScaleX(1.0f);
                    this.B2.setScaleY(1.0f);
                }
            }
        }
        wz1Var = wz1Var2;
        z3 = false;
        if (this.n6) {
        }
    }

    public final boolean R0(boolean z, boolean z2, boolean z3) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (Z0()) {
            if (this.X2 == 1 && (tL_replyKeyboardMarkup = this.f3) != null && z && this.e3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    wp7.w1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.i1()).apply();
                }
            }
            if ((z && this.J2 != 0) || z2) {
                f2(0, true);
                i12 i12Var = this.Y0;
                if (i12Var != null) {
                    i12Var.r(true);
                }
                o02 o02Var = this.I0;
                if (o02Var != null) {
                    o02Var.requestFocus();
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
                o02 o02Var2 = this.I0;
                if (o02Var2 != null) {
                    o02Var2.requestFocus();
                }
            }
            return true;
        }
        return false;
    }

    public final void R1(hh7 hh7Var, String str, boolean z, boolean z2) {
        o02 o02Var;
        voa b;
        String str2;
        if (str == null || getVisibility() != 0 || (o02Var = this.I0) == null) {
            return;
        }
        r16 = null;
        TLRPC.User user = null;
        if (!z) {
            if (this.K0 > 0 && !d()) {
                s12 s12Var = this.R3;
                if (s12Var != null) {
                    z12 z12Var = this.J0;
                    s12Var.I0(z12Var, ((j4b) z12Var.c).getText(), true);
                    return;
                }
                return;
            }
            TLRPC.User b2 = (hh7Var == null || !cm3.y(this.I3)) ? null : wp7.w1(this.V.a).b2(Long.valueOf(hh7Var.k.from_id.user_id));
            if ((this.g3 != 1 || z2) && b2 != null && b2.bot && !str.contains("@")) {
                Locale locale = Locale.US;
                b = voa.b(cz6.n(str, "@", nee.p(b2)), this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            } else {
                b = voa.b(str, this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            }
            qx1 qx1Var = this.H3;
            b.K = qx1Var != null ? qx1Var.h7() : null;
            b.Q = this.G8;
            this.G8 = 0L;
            this.N0.setEffect(0L);
            v(b);
            xoa.B(this.U).q0(b);
            return;
        }
        String obj = o02Var.getText().toString();
        if (hh7Var != null && cm3.y(this.I3)) {
            user = wp7.w1(this.V.a).b2(Long.valueOf(hh7Var.k.from_id.user_id));
        }
        TLRPC.User user2 = user;
        if ((this.g3 != 1 || z2) && user2 != null && user2.bot && !str.contains("@")) {
            Locale locale2 = Locale.US;
            str2 = cz6.n(str, "@", nee.p(user2)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
        } else {
            StringBuilder l = w50.l(str, " ");
            l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
            str2 = l.toString();
        }
        this.J3 = true;
        this.I0.setText(str2);
        o02 o02Var2 = this.I0;
        o02Var2.setSelection(o02Var2.getText().length());
        this.J3 = false;
        s12 s12Var2 = this.R3;
        if (s12Var2 != null) {
            s12Var2.z0(this.I0.getText(), true, false);
        }
        if (this.r3 || this.X2 != -1) {
            return;
        }
        u1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (((java.lang.Integer) xoa.B(r9.U).f.g(r9.I3, 0)).intValue() > 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R2() {
        int i;
        int currentTime = ConnectionsManager.getInstance(this.U).getCurrentTime();
        an.r(this.L0);
        this.L0 = null;
        TLRPC.ChatFull chatFull = this.V2;
        if (chatFull != null && chatFull.slowmode_seconds != 0 && chatFull.slowmode_next_send_date <= currentTime) {
            boolean z = ((Integer) xoa.B(this.U).h.g(this.I3, 0)).intValue() > 0;
            if (!z) {
            }
            if (!xg2.N(wp7.w1(this.V.a).O0(Long.valueOf(this.V2.id))) && !xg2.i0(this.V2)) {
                i = this.V2.slowmode_seconds;
                this.K0 = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 2147483646;
                if (this.K0 != 0 || i <= 0) {
                    this.K0 = 0;
                } else {
                    String i0 = an.i0(Math.max(1, i), false);
                    z12 z12Var = this.J0;
                    ((j4b) z12Var.c).l(i0, false);
                    z12Var.invalidate();
                    s12 s12Var = this.R3;
                    if (s12Var != null) {
                        s12Var.I0(z12Var, ((j4b) z12Var.c).getText(), false);
                    }
                    az1 az1Var = new az1(this, (byte) 2);
                    this.L0 = az1Var;
                    an.i3(az1Var, 100L);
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
                wp7.w1(this.V.a).j3(0, this.V2.id, true);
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

    public final void S() {
        if (this.Y0 != null) {
            Point point = an.q;
            int i = point.x > point.y ? this.q3 : this.p3;
            int M = ((((this.g2 - an.m) - an.n) - an.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
            if (this.J2 == 2) {
                M = Math.min(M, an.M(175.0f) + i);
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
                k02 k02Var = this.l4;
                if (i2 > M) {
                    az1 az1Var = new az1(this, b2);
                    this.Y0.setLayerType(2, null);
                    if (this.w) {
                        this.x = az1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        m8f m8fVar = this.d9;
                        int i3 = this.v4 - i;
                        if (m8fVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.v4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, k02Var, -i3), ObjectAnimator.ofInt(this.Y0, k02Var, -(this.v4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new iy1(this, (byte) 9));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(c93.f);
                        animatorSet2.addListener(new v5((Object) this, (Object) az1Var, (byte) 12));
                        this.t4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.d9 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    this.e2.requestLayout();
                    o02 o02Var = this.I0;
                    if (o02Var != null) {
                        int selectionStart = o02Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        o02 o02Var2 = this.I0;
                        o02Var2.setText(o02Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    m8f m8fVar2 = this.d9;
                    int i4 = this.v4 - i;
                    if (m8fVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.v4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, k02Var, -i4), ObjectAnimator.ofInt(this.Y0, k02Var, -(this.v4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new iy1(this, (byte) 10));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(c93.f);
                    animatorSet3.addListener(new jz1(this, b));
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    animatorSet3.start();
                }
                m8f m8fVar3 = this.d9;
                if (m8fVar3 != null) {
                    ((p8f) m8fVar3).h(M);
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
        o02 o02Var;
        ArrayList arrayList2;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        yr0 yr0Var;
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
            zz1 zz1Var = this.j1;
            if (zz1Var != null) {
                zz1Var.a(true);
            }
            uz1 uz1Var = this.f1;
            if (uz1Var != null) {
                uz1Var.setVisibility(0);
            }
            kz1 kz1Var = this.U4;
            kz1 kz1Var2 = this.Q4;
            kz1 kz1Var3 = this.S4;
            Property property = View.SCALE_Y;
            Property property2 = View.SCALE_X;
            nz1 nz1Var = this.U0;
            Property property3 = View.ALPHA;
            pz1 pz1Var = this.j2;
            if (z) {
                if (pz1Var != null) {
                    this.n2 = 0.0f;
                    pz1Var.setAlpha(0.0f);
                    pz1Var.setScaleX(0.0f);
                    pz1Var.setScaleY(0.0f);
                }
                this.n = 0.0f;
                this.h = 0.0f;
                E2();
                this.m3 = new AnimatorSet();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ObjectAnimator.ofFloat(nz1Var, kz1Var3, this.E0 ? 0.5f : 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(nz1Var, kz1Var2, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<ti9, Float>) property3, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<ti9, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<ti9, Float>) property, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.i1, (Property<lz1, Float>) property3, 0.0f));
                if (pz1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.i2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.i2 = null;
                    }
                    this.n2 = 1.0f;
                    arrayList3.add(ObjectAnimator.ofFloat(pz1Var, (Property<pz1, Float>) property3, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(pz1Var, (Property<pz1, Float>) property2, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(pz1Var, (Property<pz1, Float>) property, 1.0f));
                }
                arrayList3.add(ObjectAnimator.ofFloat(this.I0, (Property<o02, Float>) property3, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.I0, kz1Var, 0.0f));
                l lVar = this.G2;
                if (lVar != null) {
                    arrayList3.add(ObjectAnimator.ofFloat(lVar, (Property<l, Float>) property3, 0.0f));
                    this.G2.h();
                }
                this.m3.playTogether(arrayList3);
                yr0 yr0Var2 = this.p0;
                if (yr0Var2 != null) {
                    yr0Var2.setAlpha(0.0f);
                    this.p0.setScaleY(0.0f);
                    this.p0.setScaleX(0.0f);
                    this.m3.playTogether(ObjectAnimator.ofFloat(this.p0, (Property<yr0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<yr0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<yr0, Float>) property, 1.0f));
                }
                this.m3.setDuration(150L);
                this.m3.addListener(new jz1(this, (byte) 4));
            } else {
                boolean z2 = this.C5;
                ti9 ti9Var = this.k1;
                if (ti9Var != null && !z2) {
                    ti9Var.d();
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ArrayList arrayList4 = new ArrayList();
                boolean z3 = this.g1;
                long j = 600;
                Property property4 = View.TRANSLATION_X;
                if (z3) {
                    arrayList4.add(ObjectAnimator.ofFloat(this.j1, (Property<zz1, Float>) property3, 0.0f));
                    arrayList4.add(ObjectAnimator.ofFloat(this.j1, (Property<zz1, Float>) property4, -an.M(20.0f)));
                    arrayList4.add(ObjectAnimator.ofFloat(this.I0, kz1Var, 0.0f));
                    l lVar2 = this.G2;
                    if (lVar2 != null) {
                        arrayList4.add(ObjectAnimator.ofFloat(lVar2, (Property<l, Float>) property3, 0.0f));
                        this.G2.h();
                    }
                    animatorSet4.playTogether(arrayList4);
                    float f = this.s;
                    o02 o02Var2 = this.I0;
                    if (f == 1.0f) {
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(o02Var2, (Property<o02, Float>) property3, 1.0f));
                    } else {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(o02Var2, (Property<o02, Float>) property3, 1.0f);
                        ofFloat.setStartDelay(750L);
                        ofFloat.setDuration(200L);
                        animatorSet4.playTogether(ofFloat);
                    }
                } else {
                    o02 o02Var3 = this.I0;
                    if (o02Var3 == null || this.s != 1.0f || z2) {
                        this.K = 0.0f;
                        I2();
                        if (z2 && (o02Var = this.I0) != null) {
                            o02Var.setAlpha(0.0f);
                        }
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<o02, Float>) property3, 1.0f);
                        arrayList = arrayList4;
                        ofFloat2.setStartDelay(z2 ? 600L : 750L);
                        ofFloat2.setDuration(z2 ? 360L : 200L);
                        if (z2) {
                            ofFloat2.setInterpolator(c93.g);
                        }
                        i = 1;
                        animatorSet4.playTogether(ofFloat2);
                    } else {
                        o02Var3.setAlpha(1.0f);
                        this.K = 0.0f;
                        I2();
                        arrayList = arrayList4;
                        i = 1;
                    }
                    if (z2) {
                        arrayList2 = arrayList;
                    } else {
                        km9 km9Var = this.l1;
                        float[] fArr = new float[i];
                        fArr[0] = 0.0f;
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(km9Var, (Property<km9, Float>) property3, fArr);
                        arrayList2 = arrayList;
                        arrayList2.add(ofFloat3);
                        km9 km9Var2 = this.l1;
                        float[] fArr2 = new float[i];
                        fArr2[0] = -an.M(20.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(km9Var2, (Property<km9, Float>) property4, fArr2));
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
                    if (pz1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 0.0f;
                        pz1Var.setAlpha(0.0f);
                    }
                    z2();
                    an.i3(new ey1(this, (byte) 8), 260L);
                } else if (pz1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                    if (viewPropertyAnimator3 != null) {
                        viewPropertyAnimator3.cancel();
                        this.i2 = null;
                    }
                    this.n2 = 0.0f;
                    pz1Var.setAlpha(0.0f);
                    pz1Var.setScaleX(0.0f);
                    pz1Var.setScaleY(0.0f);
                    animatorSet = new AnimatorSet();
                    this.n2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(pz1Var, (Property<pz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(pz1Var, (Property<pz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(pz1Var, (Property<pz1, Float>) property, 1.0f));
                    animatorSet.setDuration(150L);
                    this.n = 0.0f;
                    this.h = !z2 ? 0.6f : 0.0f;
                    E2();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    float f2 = z2 ? 0.6f : 0.0f;
                    animatorSet2 = animatorSet;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this.k1, (Property<ti9, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<ti9, Float>) property2, f2), ObjectAnimator.ofFloat(this.k1, (Property<ti9, Float>) property, f2), ObjectAnimator.ofFloat(nz1Var, kz1Var3, !this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(nz1Var, kz1Var2, 1.0f));
                    yr0Var = this.p0;
                    if (yr0Var != null) {
                        yr0Var.setAlpha(0.0f);
                        this.p0.setScaleY(0.0f);
                        this.p0.setScaleX(0.0f);
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.p0, (Property<yr0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<yr0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<yr0, Float>) property, 1.0f));
                    }
                    animatorSet5.setDuration(!z2 ? 260L : 150L);
                    if (z2) {
                        animatorSet5.setInterpolator(c93.g);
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
                animatorSet52.playTogether(ObjectAnimator.ofFloat(this.k1, (Property<ti9, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<ti9, Float>) property2, f2), ObjectAnimator.ofFloat(this.k1, (Property<ti9, Float>) property, f2), ObjectAnimator.ofFloat(nz1Var, kz1Var3, !this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(nz1Var, kz1Var2, 1.0f));
                yr0Var = this.p0;
                if (yr0Var != null) {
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
        an.h3(new az1(this, (byte) 4));
        if (this.U != i) {
            this.C4.e();
            q28 f = q28.f(this.U);
            int i2 = q28.n2;
            f.n(this, i2);
            q28 f2 = q28.f(this.U);
            int i3 = q28.q2;
            f2.n(this, i3);
            q28 f3 = q28.f(this.U);
            int i4 = q28.r2;
            f3.n(this, i4);
            q28 f4 = q28.f(this.U);
            int i5 = q28.o2;
            f4.n(this, i5);
            q28 f5 = q28.f(this.U);
            int i6 = q28.d6;
            f5.n(this, i6);
            q28 f6 = q28.f(this.U);
            int i7 = q28.g4;
            f6.n(this, i7);
            q28 f7 = q28.f(this.U);
            int i8 = q28.p2;
            f7.n(this, i8);
            q28 f8 = q28.f(this.U);
            int i9 = q28.m2;
            f8.n(this, i9);
            q28 f9 = q28.f(this.U);
            int i10 = q28.s;
            f9.n(this, i10);
            q28 f10 = q28.f(this.U);
            int i11 = q28.t2;
            f10.n(this, i11);
            q28 f11 = q28.f(this.U);
            int i12 = q28.v2;
            f11.n(this, i12);
            q28 f12 = q28.f(this.U);
            int i13 = q28.g2;
            f12.n(this, i13);
            q28 f13 = q28.f(this.U);
            int i14 = q28.B0;
            f13.n(this, i14);
            q28 f14 = q28.f(this.U);
            int i15 = q28.K;
            f14.n(this, i15);
            q28 f15 = q28.f(this.U);
            int i16 = q28.p1;
            f15.n(this, i16);
            q28 f16 = q28.f(this.U);
            int i17 = q28.u2;
            f16.n(this, i17);
            q28 f17 = q28.f(this.U);
            int i18 = q28.U2;
            f17.n(this, i18);
            q28 f18 = q28.f(this.U);
            int i19 = q28.b3;
            f18.n(this, i19);
            q28 f19 = q28.f(this.U);
            int i20 = q28.o5;
            f19.n(this, i20);
            q28 f20 = q28.f(this.U);
            int i21 = q28.W3;
            f20.n(this, i21);
            this.U = i;
            this.V = k5.a(i);
            q28.f(this.U).b(this, i2);
            q28.f(this.U).b(this, i3);
            q28.f(this.U).b(this, i4);
            q28.f(this.U).b(this, i5);
            q28.f(this.U).b(this, i6);
            q28.f(this.U).b(this, i7);
            q28.f(this.U).b(this, i8);
            q28.f(this.U).b(this, i9);
            q28.f(this.U).b(this, i10);
            q28.f(this.U).b(this, i11);
            q28.f(this.U).b(this, i12);
            q28.f(this.U).b(this, i13);
            q28.f(this.U).b(this, i14);
            q28.f(this.U).b(this, i15);
            q28.f(this.U).b(this, i16);
            q28.f(this.U).b(this, i17);
            q28.f(this.U).b(this, i18);
            q28.f(this.U).b(this, i19);
            q28.f(this.U).b(this, i20);
            q28.f(this.U).b(this, i21);
        }
        this.D0 = true;
        if (cm3.y(this.I3)) {
            this.D0 = xg2.q(wp7.w1(this.V.a).O0(Long.valueOf(-this.I3)));
        }
        N2(false);
        H2(false);
        w2();
        O();
        K();
        F2(false);
        if (this.I0 != null) {
            qx1 qx1Var = this.H3;
            O2(qx1Var != null && qx1Var.getFragmentBeginToShow());
        }
    }

    public final void S2() {
        wz1 wz1Var = this.N0;
        if (wz1Var == null) {
            return;
        }
        boolean z = this.M1 && this.W1 && !this.x3 && !B1();
        ey1 ey1Var = this.e6;
        an.r(ey1Var);
        if (z) {
            an.i3(ey1Var, 250L);
        } else {
            wz1Var.setIconDimmed(false);
        }
    }

    public final void T() {
        this.k9 = E(true);
        u0();
        float E = E(false);
        if (this.j9 != E) {
            this.j9 = E;
            l1(E);
        }
    }

    public final void T0() {
        G1();
        this.U3 = null;
        this.T3 = null;
        this.V3 = null;
        this.W3 = null;
        zz1 zz1Var = this.j1;
        if (zz1Var != null) {
            zz1Var.a(true);
        }
        km9 km9Var = this.l1;
        if (km9Var != null) {
            km9Var.setAlpha(1.0f);
            this.l1.setTranslationX(0.0f);
        }
        zz1 zz1Var2 = this.j1;
        if (zz1Var2 != null) {
            zz1Var2.setAlpha(1.0f);
            this.j1.setTranslationX(0.0f);
        }
        o02 o02Var = this.I0;
        if (o02Var != null) {
            o02Var.setAlpha(1.0f);
            this.K = 0.0f;
            I2();
            this.I0.requestFocus();
        }
        lz1 lz1Var = this.i1;
        if (lz1Var != null) {
            lz1Var.setVisibility(8);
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
    public final void T1(hh7 hh7Var, ch7 ch7Var, boolean z) {
        float f;
        float f2;
        int i;
        lz1 lz1Var;
        CharSequence charSequence;
        CharSequence charSequence2;
        int i2;
        o02 o02Var;
        o02 o02Var2;
        lz1 lz1Var2;
        boolean z2;
        xz1 xz1Var;
        if (this.T3 == null && this.W3 == null && this.R2 != hh7Var) {
            d0();
            byte b = 1;
            boolean z3 = this.R2 != null;
            this.R2 = hh7Var;
            this.S2 = z;
            lz1 lz1Var3 = this.s2;
            tqd tqdVar = this.h2;
            ImageView imageView = this.T0;
            pz1 pz1Var = this.j2;
            a aVar = this.d1;
            if (hh7Var != null) {
                this.F8 = ch7Var != null ? ch7Var.j : hh7Var.k.invert_media;
                a0(false);
                this.x2.setOnClickListener(new my1(this, (byte) 21));
                if (this.R2.D5()) {
                    long j = this.o5;
                    if (j > 0) {
                        this.x2.i(1, j, true);
                        this.x2.setLayoutParams(hyg.e(44, 44, 85));
                        this.x2.requestLayout();
                        lz1Var = lz1Var3;
                        this.x2.setOnLongClickListener(new r(this, hh7Var, ch7Var, b));
                        this.x2.setVisibility(0);
                        this.x2.setScaleX(0.1f);
                        this.x2.setScaleY(0.1f);
                        this.x2.setAlpha(0.0f);
                        this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(c93.f).start();
                        k5 k5Var = this.V;
                        if (z) {
                            this.g0 = wp7.w1(k5Var.a).x1();
                            charSequence = this.R2.v;
                        } else {
                            this.g0 = wp7.w1(k5Var.a).J0();
                            charSequence = this.R2.z;
                        }
                        if (charSequence == null) {
                            o02 o02Var3 = this.I0;
                            TextPaint paint = o02Var3 != null ? o02Var3.getPaint() : null;
                            if (paint == null) {
                                paint = new TextPaint();
                                paint.setTextSize(an.M(18.0f));
                            }
                            charSequence2 = s(this.R2.k.entities, charSequence, paint.getFontMetricsInt());
                        } else {
                            charSequence2 = "";
                        }
                        if (this.N2 == null && !z3) {
                            o02 o02Var4 = this.I0;
                            this.N2 = (o02Var4 != null || o02Var4.length() <= 0) ? null : this.I0.getText();
                            this.O2 = this.Q3;
                        }
                        hh7 hh7Var2 = this.R2;
                        TLRPC.MessageMedia messageMedia = hh7Var2.k.media;
                        this.Q3 = ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia.manual) && ((i2 = hh7Var2.D) == 0 || i2 == 19);
                        if (this.r3) {
                            wk1 wk1Var = new wk1(this, charSequence2, (byte) 29);
                            this.d0 = wk1Var;
                            an.i3(wk1Var, 200L);
                        } else {
                            wk1 wk1Var2 = this.d0;
                            if (wk1Var2 != null) {
                                an.r(wk1Var2);
                                this.d0 = null;
                            }
                            setFieldText(charSequence2);
                        }
                        o02Var = this.I0;
                        if (o02Var != null) {
                            o02Var.requestFocus();
                        }
                        u1();
                        o02Var2 = this.I0;
                        if (o02Var2 != null) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) o02Var2.getLayoutParams();
                            layoutParams.rightMargin = an.M(4.0f);
                            this.I0.setLayoutParams(layoutParams);
                        }
                        lz1Var2 = this.i1;
                        if (lz1Var2 == null) {
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) lz1Var2.getLayoutParams();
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
                        tqdVar.setVisibility(8);
                        if (pz1Var != null) {
                            this.n2 = 0.0f;
                            pz1Var.setAlpha(0.0f);
                            pz1Var.setScaleX(0.5f);
                            pz1Var.setScaleY(0.5f);
                        }
                        lz1Var.setVisibility(8);
                        xz1Var = this.B2;
                        if (xz1Var != null) {
                            xz1Var.setVisibility(8);
                        }
                    }
                }
                lz1Var = lz1Var3;
                this.x2.i(1, 0L, true);
                this.x2.setLayoutParams(hyg.e(44, 44, 85));
                this.x2.requestLayout();
                this.x2.setOnLongClickListener(new r(this, hh7Var, ch7Var, b));
                this.x2.setVisibility(0);
                this.x2.setScaleX(0.1f);
                this.x2.setScaleY(0.1f);
                this.x2.setAlpha(0.0f);
                this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(c93.f).start();
                k5 k5Var2 = this.V;
                if (z) {
                }
                if (charSequence == null) {
                }
                if (this.N2 == null) {
                    o02 o02Var42 = this.I0;
                    this.N2 = (o02Var42 != null || o02Var42.length() <= 0) ? null : this.I0.getText();
                    this.O2 = this.Q3;
                }
                hh7 hh7Var22 = this.R2;
                TLRPC.MessageMedia messageMedia2 = hh7Var22.k.media;
                this.Q3 = ((messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia2.manual) && ((i2 = hh7Var22.D) == 0 || i2 == 19);
                if (this.r3) {
                }
                o02Var = this.I0;
                if (o02Var != null) {
                }
                u1();
                o02Var2 = this.I0;
                if (o02Var2 != null) {
                }
                lz1Var2 = this.i1;
                if (lz1Var2 == null) {
                }
                getSendButtonInternal().setVisibility(8);
                setSlowModeButtonVisible(z2);
                imageView.setVisibility(8);
                aVar.setVisibility(8);
                tqdVar.setVisibility(8);
                if (pz1Var != null) {
                }
                lz1Var.setVisibility(8);
                xz1Var = this.B2;
                if (xz1Var != null) {
                }
            } else {
                wk1 wk1Var3 = this.d0;
                if (wk1Var3 != null) {
                    an.r(wk1Var3);
                    this.d0 = null;
                }
                wz1 wz1Var = this.x2;
                if (wz1Var != null) {
                    wz1Var.setVisibility(8);
                }
                this.g0 = -1;
                this.R3.g();
                lz1Var3.setVisibility(0);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                imageView.setAlpha(0.0f);
                imageView.setVisibility(8);
                int i3 = this.K0;
                z12 z12Var = this.J0;
                if (i3 <= 0 || d()) {
                    getSendButtonInternal().setScaleX(0.1f);
                    getSendButtonInternal().setScaleY(0.1f);
                    getSendButtonInternal().setAlpha(0.0f);
                    getSendButtonInternal().setVisibility(8);
                    z12Var.setScaleX(0.1f);
                    z12Var.setScaleY(0.1f);
                    z12Var.setAlpha(0.0f);
                    setSlowModeButtonVisible(false);
                    f = 1.0f;
                    tqdVar.setScaleX(1.0f);
                    this.I = 1.0f;
                    z2();
                    tqdVar.setVisibility(0);
                    if (pz1Var != null) {
                        this.n2 = 1.0f;
                        pz1Var.setAlpha(1.0f);
                        pz1Var.setScaleX(1.0f);
                        pz1Var.setScaleY(1.0f);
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
                        z12Var.setScaleX(0.1f);
                        z12Var.setScaleY(0.1f);
                        f2 = 0.0f;
                        z12Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        i = 8;
                    } else {
                        f2 = 0.0f;
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        i = 8;
                        getSendButtonInternal().setVisibility(8);
                        z12Var.setScaleX(1.0f);
                        z12Var.setScaleY(1.0f);
                        z12Var.setAlpha(1.0f);
                        setSlowModeButtonVisible(true);
                    }
                    tqdVar.setScaleX(0.01f);
                    this.I = f2;
                    z2();
                    tqdVar.setVisibility(i);
                    if (pz1Var != null) {
                        this.n2 = f2;
                        pz1Var.setAlpha(f2);
                        pz1Var.setScaleX(0.5f);
                        pz1Var.setScaleY(0.5f);
                    }
                    aVar.setScaleX(0.1f);
                    aVar.setScaleY(0.1f);
                    aVar.setAlpha(f2);
                    aVar.setVisibility(i);
                    f = 1.0f;
                }
                j0();
                xz1 xz1Var2 = this.B2;
                if (xz1Var2 != null && xz1Var2.getTag() != null) {
                    this.B2.setScaleX(f);
                    this.B2.setScaleY(f);
                    this.B2.setAlpha(f);
                    this.B2.setVisibility(0);
                }
                qx1 qx1Var = this.H3;
                if (qx1Var != null) {
                    qx1Var.M5 = null;
                    qx1Var.d6 = null;
                    lh7 lh7Var = qx1Var.C5;
                    if (lh7Var != null) {
                        lh7Var.e(this.U, null, "", null, null, null);
                    }
                    this.P3 = null;
                    this.Q3 = true;
                    qx1Var.L6();
                }
                d0();
                o02 o02Var5 = this.I0;
                if (o02Var5 != null) {
                    o02Var5.setText(this.N2);
                    o02 o02Var6 = this.I0;
                    o02Var6.setSelection(o02Var6.length());
                }
                this.N2 = null;
                this.Q3 = this.O2;
                if (getVisibility() == 0) {
                    this.R3.s1();
                }
                G2(1);
            }
            F2(true);
            O2(true);
            D2();
            M2();
        }
    }

    public final void T2(boolean z) {
        c93 c93Var;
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
            if (!c3(true)) {
                return;
            }
            this.G7 = true;
            this.M7 = 1.0f;
            m3(true);
            ValueAnimator valueAnimator = this.R7;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            vd2 I0 = I0();
            if (I0 != null) {
                I0.setInputBubbleExtraAlpha(0.0f);
            }
            wz1 wz1Var = this.N0;
            if (wz1Var != null) {
                wz1Var.invalidate();
            }
        }
        if (this.G7) {
            this.H7 = z;
            if (!z && (lVar = this.G2) != null) {
                lVar.h();
            }
            if (z) {
                c93Var = c93.g;
                f = 1.0f;
            } else {
                c93Var = c93.h;
                f = 0.0f;
            }
            LinearLayout linearLayout = this.d;
            if (linearLayout != null) {
                ViewPropertyAnimator startDelay = linearLayout.animate().alpha(z ? 0.0f : 1.0f).setStartDelay(z ? 0L : 110L);
                c = 1;
                f2 = f;
                startDelay.setDuration(z ? 80L : 180L).setInterpolator(c93Var).start();
            } else {
                c = 1;
                f2 = f;
            }
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                slideTextView.animate().alpha(z ? 0.0f : 1.0f).setStartDelay(z ? 0L : 110L).setDuration(z ? 80L : 180L).setInterpolator(c93Var).start();
            }
            byte b = 3;
            byte b2 = 2;
            byte b3 = 4;
            if (!z) {
                float f5 = f2;
                this.N7 = i3(this.N7, this.I7, f5, 0.3f, 0.06f, new iy1(this, b2));
                this.S7 = AnimationUtils.currentAnimationTimeMillis();
                this.O7 = i3(this.O7, this.J7, f5, 0.4f, 0.06f, new iy1(this, b));
                ValueAnimator valueAnimator2 = this.P7;
                float f6 = this.K7;
                if (z) {
                    f3 = 0.44f;
                    f4 = 0.22f;
                } else {
                    f3 = 0.38f;
                    f4 = 0.1f;
                }
                this.P7 = i3(valueAnimator2, f6, f5, f3, f4, new iy1(this, b3));
                ValueAnimator i3 = i3(this.Q7, this.L7, f5, 0.46f, 0.2f, new iy1(this, (byte) 5));
                this.Q7 = i3;
                if (z) {
                    return;
                }
                i3.addListener(new jz1(this, (byte) 13));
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
            ofFloat.addUpdateListener(new jy1(this, f7, f8, f9, f10, (byte) 0));
            ofFloat.setDuration(360L);
            ofFloat.setInterpolator(z9);
            ofFloat.start();
            this.N7 = ofFloat;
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
            lz1 lz1Var = this.r2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lz1Var.getLayoutParams();
            int i = z ? this.y2.getLayoutParams().height : 0;
            layoutParams.topMargin = i;
            layoutParams.topMargin = an.M(9.0f) + i;
            lz1Var.setLayoutParams(layoutParams);
            this.h7 = z;
            setMinimumHeight(an.M(44.0f) + (z ? this.y2.getLayoutParams().height : 0));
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
        az1 az1Var = this.c0;
        if (az1Var != null) {
            an.r(az1Var);
        }
        this.X3 = false;
        this.Y3 = false;
        if (this.Z3) {
            this.g9.a(false, z);
        }
    }

    public final void U1(boolean z, boolean z2) {
        e22 e22Var;
        o02 o02Var;
        lz1 lz1Var;
        nz1 nz1Var = this.U0;
        if (nz1Var != null) {
            if (this.o3 || ((lz1Var = this.i1) != null && lz1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                E2();
                z2 = false;
            }
            e22 e22Var2 = e22.f;
            e22 e22Var3 = e22.e;
            if (!z || this.X2 != 0) {
                i12 i12Var = this.Y0;
                int i = i12Var == null ? wp7.f1().getInt("selected_page", 0) : i12Var.getCurrentPage();
                e22Var = (i == 0 || !((this.B3 || this.C3) && ((o02Var = this.I0) == null || TextUtils.isEmpty(o02Var.getText())))) ? e22Var3 : i == 1 ? e22.c : e22Var2;
            } else if (!this.D0) {
                return;
            } else {
                e22Var = e22.d;
            }
            if (!this.D0 && e22Var == e22Var3) {
                e22Var3 = e22Var2;
            } else if (this.b || e22Var == e22Var3) {
                e22Var3 = e22Var;
            }
            nz1Var.j(e22Var3, z2);
            if (e22Var3 == e22Var2 && this.Y0 == null) {
                c57.e0(this.U).Z0(true, true, false, 0);
                ArrayList arrayList = wp7.w1(this.U).D3;
                int min = Math.min(10, arrayList.size());
                for (int i2 = 0; i2 < min; i2++) {
                    o24.k((CharSequence) arrayList.get(i2));
                }
            }
        }
    }

    public final void U2() {
        vd2 I0 = I0();
        boolean z = an.B(M0(fqd.X5)) < 0.5f;
        boolean z2 = s9 > 0.0f;
        eo0[] eo0VarArr = {I0 != null ? I0.r : null, this.V7, null};
        for (int i = 0; i < 3; i++) {
            eo0 eo0Var = eo0VarArr[i];
            if (eo0Var != null) {
                wn0 wn0Var = eo0Var.w;
                if (z2 && wn0Var != null && !(wn0Var instanceof c22)) {
                    eo0Var.q(new c22(wn0Var, z));
                } else if (!z2 && (wn0Var instanceof c22)) {
                    eo0Var.q(((c22) wn0Var).a);
                }
                eo0Var.updateColors();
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

    public final void V() {
        qx1 qx1Var = this.H3;
        if (qx1Var != null) {
            c57.e0(this.U).V1(qx1Var.a(), qx1Var.U5(qx1Var.K5), "", null, null, null, null, 0L, false, true, null);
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
            lk4.g(e, true);
        }
    }

    public final boolean V2() {
        return this.J7 >= 0.999f && this.K7 >= 0.999f;
    }

    public final void W() {
        an.x1(this.I0);
    }

    public final boolean W0() {
        yc ycVar = this.j7;
        return ycVar != null && ycVar.getVisibility() == 0;
    }

    public final void W1(CharSequence charSequence, boolean z) {
        o02 o02Var = this.I0;
        if (o02Var != null) {
            this.J3 = true;
            o02Var.setText(charSequence);
            this.I0.g(true);
            o02 o02Var2 = this.I0;
            o02Var2.setSelection(o02Var2.getText().length());
            this.J3 = false;
            s12 s12Var = this.R3;
            if (s12Var != null) {
                s12Var.z0(this.I0.getText(), true, z);
            }
        }
    }

    public final float W2() {
        return this.v8 ? c93.g.getInterpolation(Math.min(1.0f, (1.0f - this.M7) * 1.6f)) : Math.min(1.0f, (1.0f - this.M7) * 3.0f);
    }

    public final void X() {
        if (this.p2 != null) {
            return;
        }
        pz1 pz1Var = new pz1(this, getContext(), (byte) 2);
        this.p2 = pz1Var;
        kr9 kr9Var = new kr9(getContext());
        this.M2 = kr9Var;
        pz1Var.setImageDrawable(kr9Var);
        pz1 pz1Var2 = this.p2;
        int i = fqd.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bqd bqdVar = this.N4;
        hrd.s(pz1Var2, i, bqdVar, mode);
        this.M2.a(R.drawable.input_bot2, false);
        this.p2.setScaleType(ImageView.ScaleType.CENTER);
        pz1 pz1Var3 = this.p2;
        int i2 = fqd.c6;
        hrd.R(pz1Var3, fqd.d0(M0(i2), 1, -1), null, hrd.M(i2), bqdVar);
        this.p2.setVisibility(8);
        an.Y3(this.p2, false, 0.1f, true, false);
        if (this.J8 && fqd.h1(bqdVar)) {
            Z1(this.p2, true, this.H8);
        }
        this.h2.addView(this.p2, 0, hyg.o(44, 44));
        this.p2.setOnClickListener(new my1(this, (byte) 18));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        if ((r3.getLineRight(0) + r0) >= ((r5.getWidth() - r5.getPaddingLeft()) - r5.getPaddingRight())) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X0() {
        if (!W0()) {
            o02 o02Var = this.I0;
            if (o02Var != null) {
                if (TextUtils.isEmpty(o02Var.getCaption())) {
                    o02 o02Var2 = this.I0;
                    int M = an.M(44.0f);
                    Layout layout = o02Var2.getLayout();
                    if (layout != null) {
                        if (layout.getLineCount() > 0) {
                            if (layout.getLineCount() <= 1) {
                            }
                        }
                    }
                }
                return true;
            }
            if (oo6.a0) {
                return true;
            }
        }
        return false;
    }

    public final void X1(boolean z, boolean z2) {
        this.z3 = z;
        R(z2);
    }

    public final void X2(Canvas canvas, RectF rectF, float f, float f2) {
        int M0 = M0(fqd.Je);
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

    public final void Y() {
        if (this.p0 == null) {
            yr0 yr0Var = new yr0(getContext());
            this.p0 = yr0Var;
            yr0Var.setOnClickListener(new my1(this, (byte) 9));
            this.q2.addView(this.p0, hyg.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            an.Y3(this.p0, false, 1.0f, true, false);
            yr0 yr0Var2 = this.p0;
            if (!yr0Var2.f) {
                yr0Var2.f = true;
                yr0Var2.h = 1.0f;
                yr0Var2.requestLayout();
                yr0Var2.invalidate();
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
            int M2 = an.M(40.0f);
            jpa jpaVar = this.t0;
            M = M2 + ((jpaVar == null || jpaVar.getVisibility() != 0) ? 0 : an.M(18.0f));
        }
        this.L = f7 - (M * f4);
        ti9 ti9Var = this.k1;
        if (ti9Var != null) {
            ti9Var.setTranslationX(f7);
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
        lz1 lz1Var = this.s2;
        lz1Var.setTranslationX(f6);
        this.C1 = f3;
        lz1Var.setAlpha((1.0f - this.B1) * f3);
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
            km9 km9Var = this.l1;
            if (km9Var != null) {
                km9Var.setTranslationX(f8);
                this.l1.invalidate();
            }
        }
        if (this.I0 != null) {
            float V1 = an.V1(0.88f, 1.0f, f3);
            this.I0.setPivotX(0.0f);
            this.I0.setPivotY(r9.getMeasuredHeight() / 2.0f);
            this.I0.setScaleX(V1);
            this.I0.setScaleY(V1);
            this.I0.setHintRightOffset(an.Y1(f3, an.M(60.0f), 0));
        }
    }

    public final void Y2(Canvas canvas, float f, float f2) {
        float f3;
        if (this.t8 == null) {
            qi9 qi9Var = new qi9(R.raw.chat_audio_record_delete_outline, an.M(28.0f), an.M(28.0f), false, null);
            this.t8 = qi9Var;
            qi9Var.F(true);
            this.t8.setCallback(this);
        }
        this.t8.setColorFilter(new PorterDuffColorFilter(M0(fqd.Pf), PorterDuff.Mode.SRC_IN));
        if (this.v8) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.u8;
            f3 = (uptimeMillis < 130 ? c93.g.getInterpolation(uptimeMillis / 130.0f) * 8.0f : uptimeMillis < 1000 ? cz6.c(uptimeMillis - 130, 22.0f, 870.0f, 8.0f) : Math.min(52.0f, (((uptimeMillis - 1000) * 22.0f) / 250.0f) + 30.0f)) / 52.0f;
        } else {
            f3 = 0.0f;
        }
        this.t8.P(false, f3);
        float M = an.M(28.0f) * f2;
        qi9 qi9Var2 = this.t8;
        RectF rectF = this.Y7;
        float f4 = M / 2.0f;
        qi9Var2.setBounds((int) (rectF.centerX() - f4), (int) (rectF.centerY() - f4), (int) (rectF.centerX() + f4), (int) (rectF.centerY() + f4));
        this.t8.setAlpha((int) (f * 255.0f));
        this.t8.draw(canvas);
        if (f3 <= 0.0f || f3 >= 1.0f) {
            return;
        }
        invalidate();
    }

    public final void Z() {
        if (this.f0 != null) {
            return;
        }
        NumberTextView numberTextView = new NumberTextView(getContext());
        this.f0 = numberTextView;
        numberTextView.setVisibility(8);
        this.f0.setTextSize(15);
        this.f0.setTextColor(M0(fqd.s6));
        this.f0.setTypeface(an.o());
        this.f0.setCenterAlign(true);
        addView(this.f0, Math.min(2, getChildCount()), hyg.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
    }

    public final boolean Z0() {
        return this.a1 || this.b1;
    }

    public final void Z2(float f, long j, long j2) {
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h8, f);
        this.i8 = ofFloat;
        ofFloat.addUpdateListener(new iy1(this, (byte) 1));
        this.i8.setStartDelay(j);
        this.i8.setDuration(j2);
        this.i8.setInterpolator(c93.h);
        this.i8.start();
    }

    @Override // txb
    public final boolean a() {
        mt3 mt3Var = this.m1;
        return mt3Var != null && mt3Var.s();
    }

    public final void a0(boolean z) {
        if (this.x2 != null) {
            return;
        }
        wz1 wz1Var = new wz1(this, getContext(), this.N4);
        this.x2 = wz1Var;
        wz1Var.setContentDescription(oo6.M0(2131751197, null));
        if (z) {
            y4h.a(this.x2);
        }
        this.r2.addView(this.x2, hyg.e(44, 44, 85));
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
            an.F2(this.A2);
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

    public final void a3() {
        nz1 nz1Var = this.U0;
        if (nz1Var != null && nz1Var.getAlpha() != 1.0f) {
            nz1Var.setAlpha(1.0f);
        }
        m3(false);
        if (s9 != 0.0f) {
            s9 = 0.0f;
            U2();
        }
        this.G7 = false;
        this.H7 = false;
        this.L7 = 0.0f;
        this.K7 = 0.0f;
        this.J7 = 0.0f;
        this.I7 = 0.0f;
        this.h8 = 0.0f;
        f3();
        this.v8 = false;
        ti9 ti9Var = this.k1;
        if (ti9Var != null) {
            ti9Var.setAlpha(1.0f);
        }
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M7 = 1.0f;
        vd2 I0 = I0();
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
        wz1 wz1Var = this.N0;
        if (wz1Var != null) {
            wz1Var.invalidate();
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
        post(new ey1(this, (byte) 9));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.De));
        hashSet.add(Integer.valueOf(fqd.Pf));
        hashSet.add(Integer.valueOf(fqd.j7));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.Nf));
        hashSet.add(Integer.valueOf(fqd.Mf));
        hashSet.add(Integer.valueOf(fqd.Je));
    }

    @Override // zmb
    public final boolean b() {
        qx1 qx1Var = this.H3;
        return qx1Var != null && qx1Var.T4();
    }

    public final void b0() {
        i12 i12Var = this.Y0;
        if (i12Var != null && i12Var.g1 != aee.w0) {
            this.f2.removeView(i12Var);
            i12Var = null;
            this.Y0 = null;
        }
        if (i12Var != null) {
            return;
        }
        i12 i12Var2 = new i12(this, this.H3, this.A3, getContext(), this.V2, this.e2, this.l6, this.N4, this.X0, this.d9 != null);
        this.Y0 = i12Var2;
        i12Var2.z0 = true;
        if (!this.l6) {
            i12Var2.updateColors();
        }
        this.Y0.G(true, this.B3, this.C3, true);
        this.Y0.setVisibility(8);
        this.Y0.setShowing(false);
        if (this.d9 != null) {
            i12 i12Var3 = this.Y0;
            i12Var3.A0 = false;
            i12Var3.setShouldDrawBackground(false);
            this.Y0.Z0 = true;
        }
        this.Y0.setDelegate(new m12(this));
        this.Y0.setDragListener(new rge(this));
        i12 i12Var4 = this.Y0;
        if (i12Var4 != null) {
            i12Var4.I(-this.I3, !this.D0, !this.b);
        }
        y();
        K();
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
                ofFloat.addUpdateListener(new iy1(this, (byte) 7));
                this.S1.setDuration(200L);
                this.S1.setInterpolator(c93.g);
                this.S1.start();
                return;
            }
        }
        this.R1 = 0.0f;
        vd2 I0 = I0();
        if (I0 != null) {
            I0.setInputBubbleExtraAlpha(1.0f);
        }
        lz1 lz1Var = this.i1;
        if (lz1Var != null) {
            lz1Var.invalidate();
        }
    }

    public final void b3() {
        if (!o3() || this.G2 == null) {
            return;
        }
        ValueAnimator valueAnimator = this.f8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        l lVar = this.G2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(lVar.getAlpha(), 0.0f);
        this.f8 = ofFloat;
        ofFloat.addUpdateListener(new hm(lVar, (byte) 1));
        this.f8.setDuration(120L);
        this.f8.setInterpolator(c93.h);
        this.f8.start();
    }

    @Override // txb
    public final void c(TextWatcher textWatcher) {
        o02 o02Var = this.I0;
        if (o02Var != null) {
            o02Var.addTextChangedListener(textWatcher);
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
        pz1 pz1Var = new pz1(this, getContext(), (byte) 3);
        this.W0 = pz1Var;
        pz1Var.setScaleType(ImageView.ScaleType.CENTER);
        pz1 pz1Var2 = this.W0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(M0(fqd.Fl), false);
        this.x4 = animatedArrowDrawable;
        pz1Var2.setImageDrawable(animatedArrowDrawable);
        this.W0.setVisibility(8);
        this.W0.setScaleX(0.1f);
        this.W0.setScaleY(0.1f);
        this.W0.setAlpha(0.0f);
        pz1 pz1Var3 = this.W0;
        int i = fqd.c6;
        hrd.R(pz1Var3, fqd.d0(M0(i), 1, -1), null, hrd.M(i), this.N4);
        this.s2.addView(this.W0, hyg.e(44, 44, 85));
        this.W0.setOnClickListener(new my1(this, (byte) 7));
        this.W0.setContentDescription(oo6.M0(2131754879, "AccDescrExpandPanel"));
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

    public final boolean c3(boolean z) {
        a aVar;
        vd2 I0 = I0();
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
        float M = rectF.left + an.M(24.0f);
        ti9 ti9Var = this.k1;
        if (ti9Var != null && ti9Var.getWidth() > 0 && (this.k1.getParent() instanceof View)) {
            ((View) this.k1.getParent()).getLocationInWindow(iArr2);
            M = (this.k1.getWidth() / 2.0f) + this.k1.getLeft() + (iArr2[0] - iArr[0]);
        }
        float M2 = an.M(14.0f);
        this.Y7.set(M - M2, centerY - M2, M + M2, M2 + centerY);
        this.Z7.set(rectF.left, rectF.top, an.M(22.0f) + width, rectF.bottom);
        this.a8.set(width - an.M(19.0f), centerY - an.M(19.0f), width + an.M(19.0f), centerY + an.M(19.0f));
        return true;
    }

    @Override // zmb
    public final boolean d() {
        qx1 qx1Var = this.H3;
        return qx1Var != null && qx1Var.f8();
    }

    public final void d0() {
        if (this.I0 != null) {
            return;
        }
        Context context = getContext();
        bqd bqdVar = this.N4;
        o02 o02Var = new o02(this, context, bqdVar);
        this.I0 = o02Var;
        int i = Build.VERSION.SDK_INT;
        byte b = 0;
        if (i >= 28) {
            o02Var.setFallbackLineSpacing(false);
        }
        if (i >= 35) {
            this.I0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.I0.setDelegate(new bz1(this));
        qx1 qx1Var = this.H3;
        if (qx1Var == null || qx1Var.getParentLayout() == null || !((ActionBarLayout) qx1Var.getParentLayout()).b) {
            this.I0.setWindowView(this.G3.getWindow().getDecorView());
        } else {
            this.I0.setWindowView(qx1Var.getParentLayout().getWindow().getDecorView());
        }
        TLRPC.EncryptedChat encryptedChat = qx1Var != null ? qx1Var.h : null;
        this.I0.setAllowTextEntitiesIntersection(u2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        int i2 = ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) ? 285212672 : TLObject.FLAG_28;
        this.I0.setIncludeFontPadding(false);
        this.I0.setImeOptions(i2);
        o02 o02Var2 = this.I0;
        int inputType = o02Var2.getInputType() | 147456;
        this.a = inputType;
        o02Var2.setInputType(inputType);
        F2(false);
        this.I0.setSingleLine(false);
        this.I0.setMaxLines(6);
        this.I0.setTextSize(1, 18.0f);
        this.I0.setGravity(80);
        this.I0.setPadding(0, an.M(9.0f), 0, an.M(10.0f));
        this.I0.setBackgroundDrawable(null);
        hrd.X(this.I0, fqd.Fe, bqdVar);
        hrd.G(this.I0, fqd.Sc, bqdVar);
        hrd.C(this.I0, fqd.fg, bqdVar);
        o02 o02Var3 = this.I0;
        int i3 = fqd.Ge;
        hrd.A(o02Var3, i3, bqdVar);
        hrd.D(this.I0, i3, bqdVar);
        hrd.v(this.I0, fqd.He, bqdVar);
        hrd.y(this.I0, fqd.gg, bqdVar);
        o02 o02Var4 = this.I0;
        boolean z = this.O4;
        FrameLayout.LayoutParams d = hyg.d(-1, -2.0f, 80, 52.0f, 0.0f, z ? 50.0f : 2.0f, 1.5f);
        lz1 lz1Var = this.q2;
        lz1Var.addView(o02Var4, 1, d);
        f0a f0aVar = new f0a(this.U, bqdVar, getContext());
        this.u2 = f0aVar;
        f0aVar.setAllowActions(false);
        this.u2.setMaxHeight(an.M(150.0f));
        this.u2.setMinHeight(an.M(88.0f));
        this.u2.setVisibility(8);
        this.u2.setPadding(an.M(8.0f), an.M(9.0f), an.M(8.0f), an.M(10.0f));
        this.u2.setOnClickListener(new my1(this, (byte) 11));
        lz1Var.addView(this.u2, 2, hyg.d(-1, -2.0f, 80, 44.0f, 0.0f, (z ? 50 : 2) - 8, 1.5f));
        w2();
        this.I0.setOnKeyListener(new p02(this));
        this.I0.setOnEditorActionListener(new q02(this, b));
        this.I0.addTextChangedListener(new r02(this));
        this.I0.addTextChangedListener(new s02(this));
        this.I0.addTextChangedListener(new ak());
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
        O2(qx1Var != null && qx1Var.getFragmentBeginToShow());
        if (qx1Var != null) {
            qx1Var.N4(false, false);
        }
        G2(this.t7);
    }

    public final void d2(boolean z, boolean z2) {
        String M0;
        uz1 uz1Var = this.f1;
        if (uz1Var == null) {
            return;
        }
        boolean z3 = false;
        if (V0()) {
            z = false;
        }
        this.g1 = z;
        if (z2) {
            SharedPreferences g1 = wp7.g1();
            if (cm3.y(this.I3)) {
                TLRPC.Chat O0 = wp7.w1(this.V.a).O0(Long.valueOf(-this.I3));
                if (xg2.T(O0) && !O0.megagroup) {
                    z3 = true;
                }
            }
            g1.edit().putBoolean(z3 ? "currentModeVideoChannel" : "currentModeVideo", z).apply();
        }
        uz1Var.j(this.g1 ? e22.b : e22.a, z2);
        uz1Var.setContentDescription(oo6.M0(this.g1 ? 2131754731 : 2131754729, null));
        if (m0()) {
            M0 = oo6.M0(2131754870, null);
        } else {
            M0 = oo6.M0(this.g1 ? 2131754731 : 2131754729, null);
        }
        this.d1.setContentDescription(M0);
        o0();
        x12 x12Var = this.d2;
        if (x12Var != null) {
            x12Var.e(m0());
        }
        uz1Var.sendAccessibilityEvent(8);
    }

    public final boolean d3() {
        s12 s12Var;
        return o3() && (s12Var = this.R3) != null && !s12Var.D0() && this.I3 == aee.h(this.U).e();
    }

    /* JADX WARN: Removed duplicated region for block: B:325:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:327:? A[RETURN, SYNTHETIC] */
    @Override // m28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        wz1 wz1Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat O0;
        double d;
        byte[] bArr;
        pz1 pz1Var;
        int i4 = q28.p2;
        if (i == q28.g4) {
            if (i2 == this.U) {
                w2();
                return;
            }
            return;
        }
        if (i == q28.d6) {
            if (i2 == this.U && objArr.length > 0 && ((Long) objArr[0]).longValue() == n()) {
                x2();
                return;
            }
            return;
        }
        if (i == q28.r4) {
            i12 i12Var = this.Y0;
            if (i12Var != null) {
                i12Var.T.n1();
            }
            f12 f12Var = this.z2;
            if (f12Var != null) {
                ArrayList arrayList = f12Var.n;
                while (r6 < arrayList.size()) {
                    ((gt0) arrayList.get(r6)).invalidate();
                    r6++;
                }
            }
            o02 o02Var = this.I0;
            if (o02Var != null) {
                o02Var.postInvalidate();
                this.I0.q();
                return;
            }
            return;
        }
        if (i == q28.m2) {
            if (((Integer) objArr[0]).intValue() == this.y3) {
                if (this.o3 && !this.e4 && !d()) {
                    this.e4 = true;
                    wp7.w1(this.V.a).W4(this.g1 ? 7 : 1, 0, this.I3, getThreadMessageId(), null);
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
        if (i == q28.s) {
            o02 o02Var2 = this.I0;
            if (o02Var2 == null || !o02Var2.isFocused()) {
                return;
            }
            an.x1(this.I0);
            return;
        }
        byte b = 6;
        int i5 = 5;
        if (i != q28.o2 && i != i4) {
            if (i == q28.n2) {
                if (((Integer) objArr[0]).intValue() == this.y3) {
                    boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                    this.g1 = !booleanValue;
                    uz1 uz1Var = this.f1;
                    if (uz1Var != null) {
                        uz1Var.j(booleanValue ? e22.a : e22.b, true);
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
                    b22 b22Var = this.c1;
                    if (b22Var != null) {
                        b22Var.b(this.a2);
                    }
                    x12 x12Var = this.d2;
                    if (x12Var != null) {
                        x12Var.e = false;
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == q28.q2) {
                this.x3 = false;
                this.T3 = null;
                this.W3 = null;
                long j = this.g1 ? 1500L : 800L;
                this.s7 = SystemClock.uptimeMillis() + j;
                an.i3(new az1(this, (byte) 9), j + 16);
                return;
            }
            if (i == q28.r2) {
                this.s7 = 0L;
                this.T3 = null;
                this.W3 = null;
                b22 b22Var2 = this.c1;
                if (b22Var2 != null) {
                    b22Var2.b(this.a2);
                }
                R(true);
                this.x3 = true;
                K2(0, true);
                return;
            }
            if (i != q28.t2) {
                if (i == q28.v2) {
                    if (this.G3 != null) {
                        this.G3.setVolumeControlStream(((Boolean) objArr[0]).booleanValue() ? 0 : TLObject.FLAG_31);
                        return;
                    }
                    return;
                }
                if (i == q28.g2) {
                    if (this.V3 == null || !MediaController.x().H(this.V3)) {
                        return;
                    }
                    hh7 hh7Var = MediaController.x().y0;
                    hh7 hh7Var2 = this.V3;
                    hh7Var2.b0 = hh7Var.b0;
                    hh7Var2.i0 = hh7Var.i0;
                    return;
                }
                if (i == q28.B0) {
                    nz1 nz1Var = this.U0;
                    if (nz1Var != null) {
                        nz1Var.invalidate();
                        return;
                    }
                    return;
                }
                if (i == q28.K) {
                    if (((Boolean) objArr[6]).booleanValue()) {
                        return;
                    }
                    long longValue = ((Long) objArr[3]).longValue();
                    Integer num = (Integer) objArr[1];
                    if (longValue != this.I3 || (chatFull = this.V2) == null || chatFull.slowmode_seconds == 0 || hh7.r3(num.intValue()) || (O0 = wp7.w1(this.V.a).O0(Long.valueOf(this.V2.id))) == null || xg2.N(O0) || xg2.h0(O0)) {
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
                if (i == q28.p1) {
                    if (this.V2 != null) {
                        R2();
                        return;
                    }
                    return;
                }
                if (i == q28.u2) {
                    this.T3 = null;
                    this.W3 = null;
                    K2(4, true);
                    return;
                }
                if (i != q28.U2) {
                    if (i == q28.b3) {
                        H2(true);
                        return;
                    }
                    if (i != q28.o5) {
                        if (i == q28.W3) {
                            r0();
                            return;
                        }
                        return;
                    } else {
                        if (this.v2 && (wz1Var = this.N0) != null) {
                            wz1Var.setLocked(!aee.h(this.U).p());
                        }
                        r0();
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
                if (obj instanceof die) {
                    this.W3 = (die) obj;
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
                    zz1 zz1Var = this.j1;
                    if (zz1Var != null) {
                        String str = this.U3;
                        zz1Var.a(false);
                        zz1Var.b = 0.0f;
                        zz1Var.c = 1.0f;
                        zz1Var.a = j2;
                        Utilities.e.b(new ktd(zz1Var, str, zz1Var.k0, b));
                        zz1Var.invalidate();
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
                    s12 s12Var = this.R3;
                    if (s12Var != null) {
                        s12Var.o(null, true, 0, 0, 0L);
                        return;
                    }
                    return;
                }
                f0();
                if (this.i1 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.out = true;
                    tL_message.id = 0;
                    tL_message.peer_id = new TLRPC.TL_peerUser();
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    tL_message.from_id = tL_peerUser;
                    TLRPC.Peer peer = tL_message.peer_id;
                    long e = aee.h(this.U).e();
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
                    this.V3 = new hh7(aee.w0, tL_message, false, true);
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
                    if (z && (pz1Var = this.j2) != null) {
                        this.n2 = 0.0f;
                        pz1Var.setAlpha(0.0f);
                        this.j2.setScaleX(0.0f);
                        this.j2.setScaleY(0.0f);
                    }
                    this.a2 = (long) (1000.0d * d);
                    km9 km9Var = this.l1;
                    String str2 = this.U3;
                    if (!km9Var.W) {
                        km9Var.r = (float) d;
                        km9Var.s = floatValue;
                        km9Var.w = floatValue2;
                        km9Var.x = false;
                        km9Var.h.t(an.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                        km9Var.f.a(false, false);
                        cke ckeVar = km9Var.n;
                        if (ckeVar == null) {
                            ckeVar = new cke();
                            km9Var.n = ckeVar;
                            ckeVar.N = new qr8(km9Var, b);
                        }
                        ckeVar.i0(Uri.fromFile(new File(str2)), "other");
                        km9Var.i(false);
                        km9Var.O = 0;
                        km9Var.P = bArr;
                        Bitmap bitmap2 = km9Var.V0;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            km9Var.V0 = null;
                        }
                        km9Var.Y0 = null;
                        km9Var.Z0 = false;
                        km9Var.S0 = -1;
                        km9Var.L0.a();
                        km9Var.K0.a();
                        km9Var.invalidate();
                    }
                    R(false);
                    if (z) {
                        h0();
                        i0();
                        f0();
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
                    if (!z || !wp7.g1().getBoolean("design_voice_live_field", true) || this.Q2 || this.T3 == null) {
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

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0321, code lost:
    
        if (r14.width() <= an.M(40.0f)) goto L81;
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
        i12 i12Var;
        km9 km9Var;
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
        vd2 I0;
        eo0 eo0Var;
        wn0 wn0Var;
        boolean z2 = this.G7;
        RectF rectF = this.a8;
        if (z2) {
            c3(false);
            float i5 = Utilities.i(this.I7, 1.2f, -0.2f);
            RectF rectF2 = this.W7;
            float f7 = rectF2.left;
            RectF rectF3 = this.Z7;
            float z3 = jl4.z(rectF3.left, f7, i5, f7);
            float f8 = rectF2.top;
            float z4 = jl4.z(rectF3.top, f8, i5, f8);
            float f9 = rectF2.right;
            float z5 = jl4.z(rectF3.right, f9, i5, f9);
            float f10 = rectF2.bottom;
            float z6 = jl4.z(rectF3.bottom, f10, i5, f10);
            RectF rectF4 = this.X7;
            rectF4.set(z3, z4, z5, z6);
            eo0 eo0Var2 = this.V7;
            if (eo0Var2 == null && this.N1 != null && (I0 = I0()) != null && (eo0Var = I0.r) != null && (wn0Var = eo0Var.w) != null) {
                eo0Var2 = this.N1.c(this, wn0Var, false);
                this.V7 = eo0Var2;
            }
            eo0 eo0Var3 = eo0Var2;
            if (eo0Var3 != null) {
                eo0Var3.s(rectF4.height() / 2.0f);
                eo0Var3.setBounds((int) rectF4.left, (int) rectF4.top, (int) rectF4.right, (int) rectF4.bottom);
                boolean z7 = this.v8;
                float f11 = this.M7;
                if (z7) {
                    f11 = Math.min(f11, 1.0f - n3());
                }
                if (f11 < 1.0f) {
                    f = 2.0f;
                    canvas2 = canvas;
                    int saveLayerAlpha = canvas2.saveLayerAlpha(rectF4.left - an.M(4.0f), rectF4.top - an.M(4.0f), rectF4.right + an.M(4.0f), rectF4.bottom + an.M(4.0f), (int) (f11 * 255.0f));
                    eo0Var3.setAlpha(q28.d4);
                    eo0Var3.draw(canvas2);
                    canvas2.restoreToCount(saveLayerAlpha);
                } else {
                    canvas2 = canvas;
                    f = 2.0f;
                    eo0Var3.setAlpha(q28.d4);
                    eo0Var3.draw(canvas2);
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
                        f4 = 1.0f;
                        f5 = 0.0f;
                        f6 = 255.0f;
                    } else {
                        f4 = 1.0f;
                        f5 = 0.0f;
                        rectF7.set(rectF5.centerX() + an.M(35.0f), rectF4.centerY() - an.M(16.0f), rectF.left - an.M(11.0f), rectF4.centerY() + an.M(16.0f));
                        canvas2.save();
                        this.n8.rewind();
                        this.n8.addRoundRect(rectF7, an.M(9.0f), an.M(9.0f), Path.Direction.CW);
                        canvas2.clipPath(this.n8);
                        paint.setAlpha((int) uwb.C(i6, 255.0f, 0.45f, 1.0f - n3()));
                        int width = this.g8.getWidth();
                        int height = this.g8.getHeight();
                        float M2 = an.M(28.0f);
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
                        float n3 = f4 - n3();
                        if (n3 <= f5) {
                            this.w8.recycle();
                            this.w8 = null;
                        } else {
                            Paint paint2 = this.A8;
                            paint2.setAlpha((int) (i6 * f6 * n3));
                            canvas2.drawBitmap(this.w8, (Rect) null, this.y8, paint2);
                            invalidate();
                        }
                    }
                    canvas2.restoreToCount(save);
                    Y2(canvas2, i6, (((float) Math.sin(Utilities.i((r5 - 0.55f) / 0.45f, r2, f5) * 3.141592653589793d)) * 0.14f) + f4);
                } else {
                    zz1 zz1Var = this.j1;
                    View view = (zz1Var == null || !(zz1Var.getParent() instanceof View)) ? null : (View) this.j1.getParent();
                    View view2 = (view == null || view.getWidth() > 0 || !(view.getParent() instanceof View)) ? view : (View) view.getParent();
                    if (view2 != null && view2.getWidth() > 0 && (this.j1.getLayoutParams() instanceof FrameLayout.LayoutParams) && (view.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j1.getLayoutParams();
                        if (view2 == view) {
                            M = view.getHeight();
                            i4 = 0;
                        } else {
                            i4 = ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin;
                            M = an.M(44.0f);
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
                        rectF7.set(f16, height3 - an.M(16.0f), width2, height3 + an.M(16.0f));
                    }
                    rectF7.set(rectF5.centerX() + an.M(35.0f), rectF4.centerY() - an.M(16.0f), rectF.left - an.M(11.0f), rectF4.centerY() + an.M(16.0f));
                    ArrayList arrayList = this.o8;
                    if (arrayList == null || arrayList.isEmpty()) {
                        Bitmap bitmap3 = this.g8;
                        if (bitmap3 != null && !bitmap3.isRecycled()) {
                            canvas2.save();
                            this.n8.rewind();
                            this.n8.addRoundRect(rectF7, an.M(9.0f), an.M(9.0f), Path.Direction.CW);
                            canvas2.clipPath(this.n8);
                            paint.setAlpha((int) (i6 * 255.0f));
                            int width3 = this.g8.getWidth();
                            int height4 = this.g8.getHeight();
                            float M3 = an.M(28.0f);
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
                        this.n8.addRoundRect(rectF7, an.M(9.0f), an.M(9.0f), Path.Direction.CW);
                        canvas2.clipPath(this.n8);
                        Paint paint3 = this.q8;
                        paint3.setAlpha((int) (i6 * 255.0f));
                        int M4 = an.M(56.0f);
                        int size = this.o8.size();
                        int max = Math.max(1, (int) Math.ceil((rectF7.width() - an.M(16.0f)) / (M4 / f)));
                        float f21 = size / max;
                        int M5 = an.M(14.0f);
                        int M6 = an.M(14.0f);
                        int M7 = an.M(42.0f);
                        int M8 = an.M(42.0f);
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
                                float M9 = an.M(28.0f) + i12;
                                f3 = f21;
                                float M10 = an.M(32.0f) + round2;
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
                    long e = dd9.e(this.a2, 1000.0f, 1);
                    float M11 = an.M(12.0f);
                    TextPaint textPaint = this.x7;
                    dd9.o(textPaint, M11);
                    String format = String.format(Locale.US, "%d:%02d", Long.valueOf(e / 60), Long.valueOf(e % 60));
                    float O = an.O(9.0f) + an.O(24.0f) + textPaint.measureText(format);
                    float O2 = an.O(22.0f);
                    float centerX = rectF7.centerX();
                    float centerY = rectF7.centerY();
                    RectF rectF9 = an.P;
                    float f23 = O / f;
                    float f24 = O2 / f;
                    rectF9.set(centerX - f23, centerY - f24, centerX + f23, centerY + f24);
                    Paint paint4 = this.z7;
                    paint4.setColor(1711276032);
                    paint4.setAlpha((int) (102.0f * i6));
                    canvas2.drawRoundRect(rectF9, f24, f24, paint4);
                    float O3 = an.O(1.0f) + ((an.O(6.0f) + (an.O(7.0f) + rectF9.left)) - an.O(4.8f));
                    float O4 = an.O(11.0f);
                    this.B7.rewind();
                    float f25 = O4 / f;
                    this.B7.moveTo(O3, centerY - f25);
                    this.B7.lineTo(an.O(9.6f) + O3, centerY);
                    this.B7.lineTo(O3, f25 + centerY);
                    this.B7.close();
                    Paint paint5 = this.y7;
                    if (!(paint5.getPathEffect() instanceof CornerPathEffect)) {
                        paint5.setPathEffect(new CornerPathEffect(an.O(1.6f)));
                    }
                    paint5.setColor(-1);
                    int i13 = (int) (i6 * 255.0f);
                    paint5.setAlpha(i13);
                    canvas2.drawPath(this.B7, paint5);
                    textPaint.setColor(-1);
                    textPaint.setAlpha(i13);
                    canvas2.drawText(format, an.O(24.0f) + rectF9.left, centerY - ((textPaint.ascent() + textPaint.descent()) / f), textPaint);
                    textPaint.setAlpha(q28.d4);
                    Y2(canvas2, i6, 1.0f);
                }
                i12Var = this.Y0;
                if (i12Var == null && i12Var.getVisibility() == 0 && this.Y0.getStickersExpandOffset() != 0.0f) {
                    canvas2.save();
                    canvas2.clipRect(i, an.M(f), getMeasuredWidth(), getMeasuredHeight());
                    canvas2.translate(0.0f, -this.Y0.getStickersExpandOffset());
                    super.dispatchDraw(canvas);
                    canvas2.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                if (this.G7 && (V2() || (this.J7 >= 0.999f && this.K7 >= 0.999f))) {
                    c3(false);
                    z = this.v8;
                    float f26 = this.M7;
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 1.0f;
                        f26 *= 1.0f - n3();
                    }
                    X2(canvas2, rectF, f2, f26);
                    if (this.v8 && n3() < f2) {
                        invalidate();
                    }
                }
                if (this.M1 || (km9Var = this.l1) == null || km9Var.getTrimProgress() <= 0.0f) {
                    return;
                }
                int[] iArr3 = this.y5;
                getLocationInWindow(iArr3);
                float f27 = iArr3[0];
                float f28 = iArr3[1];
                A0(this, canvas, f27, f28, f28, 100000.0f);
                return;
            }
        } else {
            canvas2 = canvas;
            f = 2.0f;
        }
        i = 0;
        i12Var = this.Y0;
        if (i12Var == null) {
        }
        super.dispatchDraw(canvas);
        if (this.G7) {
            c3(false);
            z = this.v8;
            float f262 = this.M7;
            if (z) {
            }
            X2(canvas2, rectF, f2, f262);
            if (this.v8) {
                invalidate();
            }
        }
        if (this.M1) {
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lz1 lz1Var = this.r2;
        if (view != lz1Var || !this.v8 || !this.G7) {
            boolean z = view == this.y2 || view == lz1Var;
            if (z) {
                float measuredHeight = getMeasuredHeight() - this.f9.f;
                canvas.save();
                if (view == lz1Var) {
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
        float max = Math.max(W2(), n3());
        nz1 nz1Var = this.U0;
        if (nz1Var != null) {
            nz1Var.setAlpha(W2());
        }
        if (max < 1.0f) {
            invalidate();
        }
        if (max <= 0.001f) {
            return false;
        }
        int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * max));
        canvas.translate(0.0f, (1.0f - max) * an.M(6.0f));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restoreToCount(saveLayerAlpha);
        return drawChild2;
    }

    @Override // zmb
    public final void e(TLRPC.Document document, String str, Object obj, dh7 dh7Var, boolean z, boolean z2, int i, int i2) {
        if (this.o9) {
            return;
        }
        fx1 fx1Var = this.N3;
        qx1 qx1Var = this.H3;
        if (fx1Var != null && qx1Var != null && fx1Var.f) {
            qx1Var.Jc();
            return;
        }
        if (!d() || i != 0) {
            dl.X(this.U, this.I3, 1, new gy1(this, document, str, dh7Var, z2, i, i2, obj, z));
            return;
        }
        dl.I(this.G3, qx1Var.a(), new fy1(this, document, str, obj, dh7Var, z), this.N4);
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

    public final void e2(hh7 hh7Var, fx1 fx1Var, hh7 hh7Var2) {
        hh7 hh7Var3;
        qx1 qx1Var = this.H3;
        boolean z = (qx1Var == null || !qx1Var.d8() || this.M3 == hh7Var2) ? false : true;
        if (hh7Var != null) {
            if (this.O3 == null && (hh7Var3 = this.e3) != this.L3) {
                this.O3 = hh7Var3;
            }
            this.L3 = hh7Var;
            this.N3 = fx1Var;
            this.M3 = hh7Var2;
            if (qx1Var == null || !qx1Var.B4 || qx1Var.q4 != hh7Var) {
                Q1(hh7Var, true, true);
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
        M(true);
        s12 s12Var = this.R3;
        TL_stories.StoryItem v0 = s12Var != null ? s12Var.v0() : null;
        MediaController x = MediaController.x();
        hh7 threadMessage = getThreadMessage();
        x.q1 = hh7Var;
        x.r1 = threadMessage;
        x.s1 = v0;
        F2(z);
    }

    public final boolean e3() {
        return d3() ? this.w7 : this.S;
    }

    public final void f0() {
        if (this.i1 != null) {
            return;
        }
        lz1 lz1Var = new lz1(this, getContext(), (byte) 3);
        this.i1 = lz1Var;
        byte b = 0;
        lz1Var.setVisibility(this.T3 == null ? 8 : 0);
        this.i1.setFocusable(true);
        this.i1.setFocusableInTouchMode(true);
        this.i1.setClickable(true);
        this.q2.addView(this.i1, hyg.e(-1, 44, 80));
        ti9 ti9Var = new ti9(getContext());
        this.k1 = ti9Var;
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        this.k1.f(R.raw.chat_audio_record_delete_2, 28, 28, null);
        this.k1.getAnimatedDrawable().q0 = true;
        this.H5 = this.k1.getAnimatedDrawable();
        L2();
        this.k1.setContentDescription(oo6.M0(2131751521, "Delete"));
        ti9 ti9Var2 = this.k1;
        int i = fqd.c6;
        f3a d0 = fqd.d0(M0(i), 1, -1);
        drd M = hrd.M(i);
        bqd bqdVar = this.N4;
        hrd.R(ti9Var2, d0, null, M, bqdVar);
        this.i1.addView(this.k1, hyg.c(44.0f, 44));
        this.k1.setOnClickListener(new my1(this, (byte) 17));
        zz1 zz1Var = new zz1(this, getContext());
        this.j1 = zz1Var;
        zz1Var.setVisibility(4);
        zz1 zz1Var2 = this.j1;
        zz1Var2.W = !this.l6;
        zz1Var2.setRoundFrames(true);
        this.j1.setDelegate(new a02(this, b));
        this.i1.addView(this.j1, hyg.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        kle kleVar = new kle(context);
        TextPaint textPaint = new TextPaint(1);
        kleVar.d = textPaint;
        kleVar.e = -1L;
        textPaint.setTextSize(an.M(14.0f));
        kleVar.b = context.getDrawable(R.drawable.tooltip_arrow);
        kleVar.a = fqd.Z(an.M(5.0f), fqd.v0(null, fqd.bg, false));
        kleVar.b();
        kleVar.setTime(0);
        this.j1.setTimeHintView(kleVar);
        this.e2.addView(kleVar, hyg.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        km9 km9Var = new km9(getContext(), bqdVar);
        this.l1 = km9Var;
        this.i1.addView(km9Var, hyg.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
        G2(this.t7);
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
                ofFloat.addUpdateListener(new iy1(this, (byte) 11));
                this.z0.addListener(new iz1(this, z2, b));
                this.z0.setDuration(220L);
                this.z0.setInterpolator(c93.f);
                this.z0.start();
            } else {
                this.A0 = z2 ? 1.0f : 0.0f;
                i12 i12Var = this.Y0;
                if (i12Var != null) {
                    i12Var.Y();
                }
            }
        }
        this.J2 = i;
    }

    public final void f3() {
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
        float v3;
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
        if (this.d2 == null || this.F2 == null || this.G1 || !gl6.e(360928) || !this.F2.isShown()) {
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
        float measuredHeight = ((this.d2.getMeasuredHeight() / 2.0f) - an.M(3.0f)) + (r5[1] - r6[1]);
        RecordCircle recordCircle2 = this.F2;
        float f15 = recordCircle2.N;
        float f16 = recordCircle2.O;
        float max = (Math.max(recordCircle2.P, an.M(10.0f)) * 1.5f) + an.M(6.0f);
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
            int max2 = Math.max(1, Math.round(an.p * 0.75f));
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
            int M0 = M0(fqd.Of) | (-16777216);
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
                iArr2[i12] = fr2.f(f19, M0, i7);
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
                        iArr4[i15] = w3(i17);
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
            wdb wdbVar = this.O5;
            if (wdbVar == null) {
                wdbVar = new wdb(2400);
                this.O5 = wdbVar;
            }
            wdbVar.a();
            this.O5.e(false);
            wdb wdbVar2 = this.O5;
            wdbVar2.u = iArr2;
            wdbVar2.t = true;
            wdbVar2.v = fqd.I.o() ? 0.12f : 0.0f;
            this.O5.U = 0L;
            float f20 = -an.M(2400.0f);
            int i22 = i9;
            if (SystemClock.uptimeMillis() - this.L5 < 80) {
                f = this.N5;
                f2 = 0.0f;
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            float max3 = Math.max(f20, Math.min(f2, f));
            boolean z = max3 < ((float) (-an.M(150.0f)));
            this.P5 = z ? max3 : 0.0f;
            this.Q5 = AnimationUtils.currentAnimationTimeMillis();
            float f21 = z ? 0.12f : 0.2f;
            wdb wdbVar3 = this.O5;
            wdbVar3.T = 0.0f;
            wdbVar3.S = 0.0f;
            float f22 = i22;
            float min = Math.min(1.0f, 1400.0f / f22);
            float f23 = an.p;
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
                        if (v3(i32 + 3) > (((i30 * 0.7f) / 255.0f) + f25) * min) {
                            i6 = i23;
                            f13 = f18;
                            i25 = i31;
                        } else {
                            float v32 = v3(i32 + 11);
                            float v33 = v3(i32 + 12);
                            float v34 = v3(i32 + 14);
                            float f27 = i27 + f17;
                            float f28 = v32 - 0.5f;
                            i5 = i27;
                            float f29 = max2;
                            float f30 = (f28 * f29) + f27;
                            float f31 = i23 + f18;
                            i6 = i23;
                            float f32 = v33 - 0.5f;
                            float f33 = (f32 * f29) + f31;
                            float f34 = this.U5;
                            f10 = f21;
                            f11 = min;
                            float i33 = Utilities.i((f30 - f34) / (this.V5 - f34), 1.0f, 0.0f);
                            float f35 = (0.03f * v34) + (i33 * f10) + 0.04f;
                            float min2 = (Math.min(f35, 0.09f) * this.P5) + f30;
                            f12 = f24;
                            float y = w50.y(f32, 3.0f, f23, f12);
                            float y2 = w50.y(f28, 2.0f, f23, measuredHeight);
                            if (z2) {
                                A = z3(min2, f33, y, y2, max3, v3(i32 + 15));
                                f13 = f18;
                                f14 = f17;
                                this.O5.k(min2, f33, wr1.g(v32, 0.2f, 0.38f, min2 - y, y), Math.min(f33, measuredHeight) - (((v34 * 10.0f) + 6.0f) * f23), y, y2, A, f35, u3(iArr6, w3(i28)));
                                wdb wdbVar4 = this.O5;
                                float abs = (Math.abs(y - min2) * 1.35f) / A;
                                wdbVar4.f(Math.max(-abs, Math.min(abs, max3)));
                            } else {
                                f13 = f18;
                                f14 = f17;
                                A = uwb.A(i33, 0.16f, 0.92f, (v3(i32 + 15) * 0.16f) + 0.5f);
                                this.O5.k(min2, f33, wr1.g(v32, 0.25f, f25, f12 - min2, min2), Math.min(f33, measuredHeight) - (((v34 * 22.0f) + 8.0f) * f23), y, y2, A, f35, u3(iArr6, w3(i28)));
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
                        if (v3(i40 + 5) <= (((i39 * 0.7f) / 255.0f) + 0.3f) * f40) {
                            float v35 = v3(i40 + 6);
                            float v36 = v3(i40 + 7);
                            float v37 = v3(i40 + 8);
                            i = i8;
                            float f41 = v35 - 0.5f;
                            int i41 = i24;
                            float f42 = max2;
                            float f43 = (f41 * f42) + f38 + i36;
                            i3 = max2;
                            float f44 = f36 + i34;
                            i2 = i34;
                            float f45 = v36 - 0.5f;
                            float f46 = (f42 * f45) + f44;
                            float f47 = f43 - f3;
                            float f48 = f46 - f37;
                            float sqrt = (float) Math.sqrt((f48 * f48) + (f47 * f47));
                            if (sqrt < an.M(1.0f)) {
                                double d = v37 * 3.141592653589793d * 2.0d;
                                float cos = (float) Math.cos(d);
                                f6 = (float) Math.sin(d);
                                f7 = cos;
                            } else {
                                f6 = f48 / sqrt;
                                f7 = f47 / sqrt;
                            }
                            float v38 = ((v3(i40 + 9) * 13.0f) + 7.0f) * f23 * (z2 ? 0.6f : 1.0f);
                            float f49 = v37 * 0.05f;
                            float f50 = f7;
                            float min4 = (Math.min(f49, 0.09f) * this.P5) + f43;
                            float y3 = w50.y(f45, 3.0f, f23, f39);
                            float y4 = w50.y(f41, 2.0f, f23, measuredHeight);
                            if (z2) {
                                f8 = f49;
                                f5 = max3;
                                v3 = z3(min4, f46, y3, y4, max3, v3(i40 + 10)) * 1.08f;
                                f4 = f23;
                                f9 = f6;
                                this.O5.k(min4, f46, wr1.g(v35, 0.2f, 0.38f, min4 - y3, y3), Math.min(f46, measuredHeight) - (((v36 * 10.0f) + 6.0f) * f4), y3, y4, v3, f8, u3(iArr6, w3(i38)));
                                wdb wdbVar5 = this.O5;
                                float abs2 = (Math.abs(y3 - min4) * 1.35f) / v3;
                                wdbVar5.f(Math.max(-abs2, Math.min(abs2, f5)));
                            } else {
                                f8 = f49;
                                f4 = f23;
                                f9 = f6;
                                f5 = max3;
                                v3 = (v3(i40 + 10) * 0.2f) + 0.56f;
                                this.O5.k(min4, f46, wr1.g(v35, 0.25f, 0.3f, f39 - min4, min4), Math.min(f46, measuredHeight) - (((v36 * 22.0f) + 8.0f) * f4), y3, y4, v3, f8, u3(iArr6, w3(i38)));
                            }
                            wdb wdbVar6 = this.O5;
                            int i42 = wdbVar6.D;
                            int i43 = ((i42 + r15) - 1) % wdbVar6.c;
                            wdbVar6.x[i43] = f50 * v38;
                            wdbVar6.y[i43] = f9 * v38;
                            i4 = i41 + 1;
                            fArr2[i41] = (v3 * 0.95f) + f8;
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
            ofFloat.addUpdateListener(new ny1(this, this.d2, an.M(3.0f) + an.M(12.0f), this.F2));
            ofFloat.addListener(new iz1(this));
            return ofFloat;
        } catch (Throwable unused) {
            return null;
        }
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
            s12 s12Var = this.R3;
            if (s12Var != null) {
                s12Var.G0();
            }
            Point point = an.q;
            final int i = point.x > point.y ? this.q3 : this.p3;
            AnimatorSet animatorSet = this.t4;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.t4 = null;
            }
            boolean z5 = this.r4;
            byte b2 = 3;
            pp ppVar = this.C4;
            byte b3 = 2;
            k02 k02Var = this.l4;
            final byte b4 = 0;
            c5b c5bVar = this.e2;
            if (z5) {
                if (z4) {
                    q28.e().k(q28.l1, 1);
                }
                int height = c5bVar.getHeight();
                this.g2 = height;
                int M = ((((height - an.m) - an.n) - an.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                this.v4 = M;
                if (this.J2 == 2) {
                    this.v4 = Math.min(M, an.M(175.0f) + i);
                }
                if (this.d9 == null) {
                    this.Y0.getLayoutParams().height = this.v4;
                }
                c5bVar.requestLayout();
                if (this.l6) {
                    c5bVar.setForeground(new vd1(this));
                }
                o02 o02Var = this.I0;
                if (o02Var != null) {
                    int selectionStart = o02Var.getSelectionStart();
                    int selectionEnd = this.I0.getSelectionEnd();
                    o02 o02Var2 = this.I0;
                    o02Var2.setText(o02Var2.getText());
                    this.I0.setSelection(selectionStart, selectionEnd);
                }
                if (z2) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    m8f m8fVar = this.d9;
                    int i2 = this.v4 - i;
                    if (m8fVar != null) {
                        animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofInt(this, k02Var, -i2), ObjectAnimator.ofInt(this.Y0, k02Var, -(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                    }
                    animatorSet2.setDuration(300L);
                    animatorSet2.setInterpolator(c93.f);
                    if (this.d9 == null) {
                        ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: zy1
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
                    animatorSet2.addListener(new jz1(this, b3));
                    this.t4 = animatorSet2;
                    this.Y0.setLayerType(2, null);
                    ppVar.d();
                    this.u4 = 0.0f;
                    c5bVar.invalidate();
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
                m8f m8fVar2 = this.d9;
                if (m8fVar2 != null) {
                    ((p8f) m8fVar2).h(this.v4);
                }
            } else {
                if (z4) {
                    q28.e().k(q28.m1, 1);
                }
                if (z2) {
                    this.s4 = true;
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    if (this.d9 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, k02Var, 0), ObjectAnimator.ofInt(this.Y0, k02Var, 0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(c93.f);
                    if (this.d9 == null) {
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: zy1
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
                    animatorSet3.addListener(new dp(this, i, b2));
                    this.u4 = 1.0f;
                    c5bVar.invalidate();
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    ppVar.d();
                    animatorSet3.start();
                } else {
                    this.u4 = 0.0f;
                    if (this.d9 == null) {
                        setTranslationY(0.0f);
                        this.Y0.setTranslationY(0.0f);
                        this.Y0.getLayoutParams().height = i;
                    }
                    c5bVar.requestLayout();
                    c5bVar.setForeground(null);
                    c5bVar.setWillNotDraw(false);
                    AnimatedArrowDrawable animatedArrowDrawable2 = this.x4;
                    if (animatedArrowDrawable2 != null) {
                        animatedArrowDrawable2.setAnimationProgress(0.0f);
                    }
                }
                m8f m8fVar3 = this.d9;
                if (m8fVar3 != null) {
                    ((p8f) m8fVar3).h(i);
                }
            }
            pz1 pz1Var = this.W0;
            if (pz1Var != null) {
                if (this.r4) {
                    pz1Var.setContentDescription(oo6.M0(2131754889, "AccDescrCollapsePanel"));
                } else {
                    pz1Var.setContentDescription(oo6.M0(2131754879, "AccDescrExpandPanel"));
                }
            }
        }
    }

    public final void g3(boolean z) {
        if (this.G7) {
            ValueAnimator[] valueAnimatorArr = {this.N7, this.O7, this.P7, this.Q7};
            for (int i = 0; i < 4; i++) {
                ValueAnimator valueAnimator = valueAnimatorArr[i];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }
            if (!z) {
                a3();
                return;
            }
            vd2 I0 = I0();
            if (I0 != null && !this.v8) {
                I0.setInputBubbleExtraAlpha(1.0f);
            }
            l3(this.v8 ? Math.max(0L, 1000 - (SystemClock.uptimeMillis() - this.u8)) : 0L);
        }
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

    public vx1 getBotWebViewButton() {
        if (this.o0 == null) {
            vx1 vx1Var = new vx1(getContext());
            this.o0 = vx1Var;
            vx1Var.setVisibility(8);
            Y();
            this.o0.setBotMenuButton(this.p0);
            this.q2.addView(this.o0, hyg.e(-1, -1, 80));
        }
        return this.o0;
    }

    public int getCursorPosition() {
        o02 o02Var = this.I0;
        if (o02Var == null) {
            return 0;
        }
        return o02Var.getSelectionStart();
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

    @Override // txb
    public float getEditFieldBottomOffset() {
        if (this.I0 == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin - an.M(1.5f);
    }

    @Override // txb
    public Editable getEditText() {
        o02 o02Var = this.I0;
        if (o02Var == null) {
            return null;
        }
        return o02Var.getText();
    }

    public hh7 getEditingMessageObject() {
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

    public i94 getEmojiView() {
        return this.Y0;
    }

    public float getExitTransition() {
        return this.d5;
    }

    @Override // txb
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
        lh7 lh7Var;
        jh7 jh7Var;
        qx1 qx1Var = this.H3;
        int size = (qx1Var == null || (lh7Var = qx1Var.C5) == null || (jh7Var = lh7Var.b) == null) ? 0 : jh7Var.g.size();
        o02 o02Var = this.I0;
        if (o02Var == null || TextUtils.isEmpty(o02Var.getText())) {
            if (this.V3 == null) {
            }
            size++;
        } else {
            String obj = this.I0.getText().toString();
            iv3 iv3Var = xoa.M;
            String trim = obj.trim();
            if (trim.length() != 0) {
                while (obj.startsWith("\n")) {
                    obj = obj.substring(1);
                }
                while (obj.endsWith("\n")) {
                    obj = rw2.n(1, 0, obj);
                }
                trim = obj;
            }
            int x1 = wp7.w1(this.V.a).x1();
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
        b22 b22Var = this.c1;
        if (b22Var == null || !b22Var.a) {
            return 0L;
        }
        return b22Var.d;
    }

    public hh7 getReplyingMessageObject() {
        return this.L3;
    }

    public int getRestingFieldHeight() {
        o02 o02Var = this.I0;
        if (o02Var == null) {
            return an.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) o02Var.getLayoutParams();
        return Math.max(an.M(44.0f), this.I0.getLineHeight() + this.I0.getPaddingBottom() + this.I0.getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        o02 o02Var = this.I0;
        if (o02Var == null) {
            return 0;
        }
        try {
            return o02Var.getSelectionEnd() - this.I0.getSelectionStart();
        } catch (Exception e) {
            lk4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        return getSendButtonInternal().getVisibility() == 0 ? getSendButtonInternal() : this.d1;
    }

    public View getSendButtonInternal() {
        return this.N0;
    }

    public wj7 getSendMessageSuggestionParams() {
        qx1 qx1Var = this.H3;
        if (qx1Var != null) {
            return qx1Var.D5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        qx1 qx1Var = this.H3;
        if (qx1Var != null) {
            return qx1Var.t7();
        }
        return 0L;
    }

    public jpa getSenderSelectView() {
        return this.t0;
    }

    public c5b getSizeNotifierLayout() {
        return this.e2;
    }

    public float getSlideToCancelProgress() {
        return this.a5;
    }

    public CharSequence getSlowModeTimer() {
        if (this.K0 > 0) {
            return ((j4b) this.J0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        qx1 qx1Var = this.H3;
        return qx1Var != null ? qx1Var.getMessagesController().Q1(qx1Var.a()) : wp7.w1(this.U).Q1(this.I3);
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
        tL_textWithEntities.entities = c57.e0(aee.w0).Z(charSequenceArr, true, true);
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

    public n8e getTrendingStickersAlert() {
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
        c5b c5bVar = this.e2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.G2 = lVar2;
            lVar2.setVisibility(8);
            c5bVar.addView(this.G2, hyg.e(-1, -2, 80));
        }
        if (this.F2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.F2 = recordCircle;
        recordCircle.setVisibility(8);
        c5bVar.addView(this.F2, hyg.e(-1, -2, 80));
        n nVar = new n(this, getContext());
        this.U7 = nVar;
        c5bVar.addView(nVar, c5bVar.indexOfChild(this.F2), hyg.e(q28.P2, q28.P2, 51));
    }

    public final void h1(TLRPC.Document document, String str, dh7 dh7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        if (this.K0 > 0 && !d()) {
            s12 s12Var = this.R3;
            if (s12Var != null) {
                z12 z12Var = this.J0;
                s12Var.I0(z12Var, ((j4b) z12Var.c).getText(), true);
                return;
            }
            return;
        }
        if (this.J2 != 0) {
            f2(0, true);
            this.Y0.r(true);
            this.Y0.y();
        }
        g2(false, true, false, true);
        s12 s12Var2 = this.R3;
        TL_stories.StoryItem v0 = s12Var2 != null ? s12Var2.v0() : null;
        xoa B = xoa.B(this.U);
        long j = this.I3;
        hh7 hh7Var = this.L3;
        hh7 threadMessage = getThreadMessage();
        fx1 fx1Var = this.N3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        qx1 qx1Var = this.H3;
        B.t0(document, str, j, hh7Var, threadMessage, v0, fx1Var, dh7Var, z, i, i2, z3, obj, qx1Var != null ? qx1Var.h7() : null, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        s12 s12Var3 = this.R3;
        if (s12Var3 != null) {
            s12Var3.o(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        c57.e0(this.U).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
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
                int i = fqd.Fl;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                bqd bqdVar = this.N4;
                hrd.s(imageView3, i, bqdVar, mode);
                this.o2.setImageResource(R.drawable.input_suggest_paid_24);
                ImageView imageView4 = this.o2;
                int i2 = fqd.c6;
                hrd.R(imageView4, fqd.d0(M0(i2), 1, -1), null, hrd.M(i2), bqdVar);
                if (this.o9) {
                    this.o2.setTranslationX(an.M(42.0f));
                    this.r2.addView(this.o2, hyg.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                } else {
                    this.h2.addView(this.o2, 0, hyg.o(44, 44));
                }
                this.o2.setOnClickListener(new my1(this, b));
                this.o2.setContentDescription(oo6.M0(2131754917, null));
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
            ofFloat.addUpdateListener(new iy1(this, (byte) 16));
            this.q5.addListener(new iz1(this, z, b));
            this.q5.setDuration(220L);
            this.q5.setInterpolator(c93.h);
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

    public final void h3() {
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

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i0() {
        if (this.h1 != null || getContext() == null) {
            return;
        }
        b6 b6Var = new b6(getContext(), (byte) 6);
        this.h1 = b6Var;
        b6Var.setClipChildren(false);
        this.h1.setVisibility(8);
        this.q2.addView(this.h1, hyg.c(44.0f, -1));
        this.h1.setOnTouchListener(new s8((byte) 26));
        b6 b6Var2 = this.h1;
        SlideTextView slideTextView = new SlideTextView(getContext());
        this.c2 = slideTextView;
        b6Var2.addView(slideTextView, hyg.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setPadding(an.M(13.0f), 0, 0, 0);
        this.d.setFocusable(false);
        LinearLayout linearLayout2 = this.d;
        x12 x12Var = new x12(this, getContext());
        this.d2 = x12Var;
        linearLayout2.addView(x12Var, hyg.t(28, 28, 16, 0, 0, 0, 0));
        this.d2.e(m0());
        this.d2.setOnClickListener(new my1(this, (byte) 0));
        LinearLayout linearLayout3 = this.d;
        b22 b22Var = new b22(this, getContext());
        this.c1 = b22Var;
        linearLayout3.addView(b22Var, hyg.t(-1, -1, 16, 6, 0, 0, 0));
        this.h1.addView(this.d, hyg.e(-1, -1, 16));
    }

    public final void i1(TL_keyboard.KeyboardButton keyboardButton) {
        qx1 qx1Var;
        boolean z = this.L3 != null && (qx1Var = this.H3) != null && qx1Var.B4 && qx1Var.c() == ((long) this.L3.i1());
        hh7 hh7Var = ((this.L3 == null || z) && !qs0.d(this.U, this.I3)) ? cm3.y(this.I3) ? this.e3 : null : this.L3;
        hh7 hh7Var2 = this.L3;
        if (hh7Var2 == null || z) {
            hh7Var2 = this.e3;
        }
        boolean w0 = w0(keyboardButton, hh7Var, hh7Var2, null);
        if (this.L3 == null || z) {
            hh7 hh7Var3 = this.e3;
            if (hh7Var3 != null && hh7Var3.k.reply_markup.single_use) {
                if (w0) {
                    v1();
                } else {
                    o2(0, 0, true, true);
                }
                wp7.w1(this.U).d4.edit().putInt("answered_" + getTopicKeyString(), this.e3.i1()).commit();
            }
        } else {
            v1();
            Q1(this.O3, true, false);
        }
        s12 s12Var = this.R3;
        if (s12Var != null) {
            s12Var.o(null, true, 0, 0, 0L);
        }
    }

    public final void i2(boolean z, boolean z2) {
        gte gteVar;
        if (!this.M1 || (gteVar = this.V1) == null) {
            this.W1 = false;
            return;
        }
        if (this.W1 == z && z2) {
            return;
        }
        this.W1 = z;
        km9 km9Var = this.l1;
        if (km9Var != null) {
            gteVar.c(Math.round(Math.max(1.0f, (km9Var.w - km9Var.s) * km9Var.r)));
        }
        if (z) {
            an.r(this.Z1);
        } else if (this.V1.c.hasFocus()) {
            an.x1(this.V1.c);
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
            ofFloat.addUpdateListener(new iy1(this, (byte) 17));
            this.Y1.setDuration(360L);
            this.Y1.setInterpolator(c93.h);
            this.Y1.start();
        } else {
            w(f);
        }
        S2();
        l lVar = this.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
    }

    public final void j(TLRPC.Document document) {
        c57.e0(this.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
        i12 i12Var = this.Y0;
        if (i12Var == null || document == null) {
            return;
        }
        boolean isEmpty = i12Var.m1.isEmpty();
        i12Var.W();
        if (isEmpty) {
            i12Var.X(false);
        }
    }

    public final void j0() {
        if (this.B2 != null || this.H3 == null) {
            return;
        }
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.input_calendar1).mutate();
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.input_calendar2).mutate();
        int i = fqd.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bqd bqdVar = this.N4;
        hrd.x(this, mutate, i, bqdVar, mode);
        hrd.x(this, mutate2, fqd.Uf, bqdVar, mode);
        jr2 jr2Var = new jr2(mutate, mutate2);
        xz1 xz1Var = new xz1(this, getContext());
        this.B2 = xz1Var;
        xz1Var.setImageDrawable(jr2Var);
        this.B2.setVisibility(8);
        this.B2.setContentDescription(oo6.M0(2131745410, null));
        this.B2.setScaleType(ImageView.ScaleType.CENTER);
        xz1 xz1Var2 = this.B2;
        int i2 = fqd.c6;
        hrd.R(xz1Var2, fqd.d0(M0(i2), 1, -1), null, hrd.M(i2), bqdVar);
        this.q2.addView(this.B2, 2, hyg.e(44, 44, 85));
        this.B2.setOnClickListener(new my1(this, (byte) 5));
        this.B2.setTranslationX(0.0f);
    }

    public final ud j1() {
        ud udVar = new ud(getContext());
        Drawable drawable = (Drawable) udVar.b;
        udVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        an.i3(new td(udVar, (byte) 2), 160L);
        return udVar;
    }

    public final void j2(boolean z) {
        qx1 qx1Var;
        mt3 mt3Var;
        byte b = 1;
        boolean z2 = (z || this.v2) && (qx1Var = this.H3) != null && !qx1Var.B() && ((mt3Var = this.m1) == null || !mt3Var.q()) && !W0();
        if (this.w6 != z2) {
            if (z2) {
                wp7.w1(this.U).U1().b();
            }
            this.w6 = z2;
            ImageView imageView = this.l2;
            imageView.setVisibility(0);
            imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(c93.h).setDuration(420L).withEndAction(new oy1(this, z2, b)).start();
            if (!z2) {
                ls5 ls5Var = this.Q;
                if (ls5Var != null) {
                    ls5Var.f(true);
                    this.Q = null;
                    return;
                }
                return;
            }
            ud udVar = this.k2;
            Objects.requireNonNull(udVar);
            imageView.postDelayed(new td(udVar, (byte) 1), 220L);
            ls5 ls5Var2 = this.Q;
            if (ls5Var2 != null) {
                ls5Var2.f(true);
                this.Q = null;
            }
            if (wp7.g1().getInt("aihintshown", 0) < 3) {
                ls5 ls5Var3 = new ls5(getContext(), 3);
                this.Q = ls5Var3;
                ls5Var3.r(true);
                this.Q.v(oo6.M0(2131754989, null));
                setHintGlass(this.Q);
                this.Q.q(0.0f, (imageView.getWidth() / 2.0f) + an.M(4.0f));
                addView(this.Q, hyg.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                ls5 ls5Var4 = this.Q;
                ls5Var4.u0 = new uy1(this, ls5Var3, b);
                ls5Var4.d = 4000L;
                ls5Var4.y();
                wp7.g1().edit().putInt("aihintshown", wp7.g1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public final void k(TLRPC.Document document) {
        b0();
        i12 i12Var = this.Y0;
        int i = i12Var.g1;
        c57.e0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = i12Var.n1.isEmpty();
        i12Var.n1 = c57.e0(i).k0(0, true);
        a94 a94Var = i12Var.C0;
        if (a94Var != null) {
            a94Var.f();
        }
        if (isEmpty) {
            i12Var.X(false);
        }
    }

    public final void k0() {
        if (this.t0 != null || getContext() == null) {
            return;
        }
        jpa jpaVar = new jpa(getContext());
        ImageReceiver imageReceiver = new ImageReceiver(jpaVar);
        jpaVar.a = imageReceiver;
        jpaVar.b = new je0((bqd) null);
        jpaVar.d = new Paint(1);
        Paint paint = new Paint(1);
        jpaVar.e = paint;
        imageReceiver.p0(an.M(28.0f));
        paint.setStrokeWidth(an.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        jpaVar.updateColors();
        jpaVar.setContentDescription(oo6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
        this.t0 = jpaVar;
        jpaVar.setOnClickListener(new my1(this, (byte) 2));
        this.t0.setVisibility(8);
        this.q2.addView(this.t0, hyg.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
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
        return frameLayout.getHeight() - an.M(44.0f);
    }

    public final void k2(boolean z) {
        if (this.Q2 || this.N0 == null || getWidth() == 0) {
            return;
        }
        o02 o02Var = this.I0;
        Editable text = o02Var != null ? o02Var.getText() : null;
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
        SharedPreferences g1 = wp7.g1();
        if (g1.getInt(sb2, 0) < 2) {
            ls5 ls5Var = this.I6;
            if (ls5Var != null && ls5Var.c0 && this.J6 == z) {
                return;
            }
            byte b2 = 1;
            g1.edit().putInt(sb2, g1.getInt(sb2, 0) + 1).apply();
            this.J6 = z;
            ls5 ls5Var2 = this.I6;
            if (ls5Var2 != null) {
                ls5Var2.f(true);
                this.I6 = null;
            }
            ls5 ls5Var3 = new ls5(getContext(), 3);
            this.I6 = ls5Var3;
            ls5Var3.s(13.0f);
            setHintGlass(ls5Var3);
            ls5Var3.r(true);
            ls5Var3.v(an.X2(oo6.M0(z ? 2131755005 : 2131755006, null)));
            addView(ls5Var3, hyg.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            C1(ls5Var3);
            getViewTreeObserver().addOnPreDrawListener(new y(this, ls5Var3, b2));
            ls5Var3.u0 = new uy1(this, ls5Var3, b);
            ls5Var3.d = 3500L;
            ls5Var3.y();
        }
    }

    public final void k3() {
        RectF rectF = this.z8;
        RectF rectF2 = this.y8;
        int[] iArr = this.c8;
        int[] iArr2 = this.d8;
        Bitmap bitmap = this.w8;
        if (bitmap != null) {
            bitmap.recycle();
            this.w8 = null;
        }
        zz1 zz1Var = this.j1;
        if (zz1Var == null || zz1Var.getWidth() <= 0 || zz1Var.getHeight() <= 0 || !zz1Var.isShown()) {
            return;
        }
        try {
            this.w8 = Bitmap.createBitmap(zz1Var.getWidth(), zz1Var.getHeight(), Bitmap.Config.ARGB_8888);
            zz1Var.draw(new Canvas(this.w8));
            zz1Var.getLocationInWindow(iArr2);
            getLocationInWindow(iArr);
            rectF2.set(iArr2[0] - iArr[0], iArr2[1] - iArr[1], r7 + zz1Var.getWidth(), (iArr2[1] - iArr[1]) + zz1Var.getHeight());
            rectF.set(rectF2);
            if (zz1Var.a0) {
                zz1Var.g(rectF);
                float e = zz1Var.e();
                rectF.left = e;
                rectF.right = Math.max(e, zz1Var.f());
                rectF.offset(rectF2.left, rectF2.top);
            }
        } catch (Throwable unused) {
            this.w8 = null;
        }
    }

    public final void l(ImageView imageView) {
        if (imageView != null) {
            ArrayList arrayList = this.K8;
            if (arrayList.contains(imageView)) {
                return;
            }
            arrayList.add(imageView);
            if (this.J8 && fqd.h1(this.N4)) {
                imageView.setLayerType(2, this.H8);
            }
        }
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

    public final void l2() {
        qx1 qx1Var = this.H3;
        if (qx1Var == null || !xg2.V(qx1Var.e)) {
            return;
        }
        w51.b0(qx1Var).f(wp7.w1(this.U).r4.x1.f(), new ey1(this, (byte) 13)).j();
    }

    public final void l3(long j) {
        ValueAnimator valueAnimator = this.R7;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.R7.removeAllUpdateListeners();
            this.R7.cancel();
        }
        this.M7 = 1.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.R7 = ofFloat;
        ofFloat.addUpdateListener(new iy1(this, (byte) 0));
        this.R7.setStartDelay(j);
        this.R7.setDuration(this.v8 ? 250L : 200L);
        this.R7.setInterpolator(this.v8 ? c93.j : c93.h);
        this.R7.addListener(new jz1(this, (byte) 14));
        this.R7.start();
    }

    public final void m(boolean z) {
        qx1 qx1Var;
        if (this.C6 >= 0) {
            ConnectionsManager.getInstance(this.U).cancelRequest(this.C6, true);
            this.C6 = -1;
        }
        yz1 yz1Var = this.F6;
        if (yz1Var != null) {
            an.r(yz1Var);
            this.F6 = null;
        }
        this.D6 = false;
        qd qdVar = this.A6;
        if (qdVar != null) {
            qdVar.e(false);
        }
        o();
        if (!z || (qx1Var = this.H3) == null) {
            return;
        }
        w51.b0(qx1Var).Q(R.raw.error, 36, "Couldn't rewrite the message. It wasn't sent.").j();
    }

    public final boolean m0() {
        if (this.o1) {
            return (this.W2 && this.g1) ? false : true;
        }
        return false;
    }

    public final void m1() {
        m(false);
        xse xseVar = this.u1;
        byte b = 1;
        if (xseVar != null) {
            xseVar.k("destroy", true);
            ate ateVar = xseVar.h;
            if (ateVar != null) {
                an.F2(ateVar);
                xseVar.h = null;
            }
            mse mseVar = xseVar.R;
            if (mseVar != null) {
                an.F2(mseVar);
                xseVar.R = null;
            }
            this.u1 = null;
        }
        if (this.p1) {
            this.p1 = false;
            DictationAsr.t0(this.t1);
        }
        mt3 mt3Var = this.m1;
        if (mt3Var != null) {
            DictationAsr.t0(mt3Var.q0);
            mt3Var.o();
            vu3 vu3Var = mt3Var.I;
            if (vu3Var != null) {
                vu3Var.a();
            }
            vd2 vd2Var = mt3Var.e0;
            if (vd2Var != null) {
                vd2Var.f = null;
            }
            an.F2(mt3Var.s);
            an.F2(mt3Var.w);
            this.m1 = null;
        }
        km9 km9Var = this.l1;
        if (km9Var != null) {
            km9Var.W = true;
            cke ckeVar = km9Var.n;
            if (ckeVar != null) {
                ckeVar.t0(false);
                km9Var.n.l0();
                km9Var.n = null;
            }
        }
        if (this.l1 != null && this.T3 != null) {
            c57 e0 = c57.e0(this.U);
            long j = this.I3;
            qx1 qx1Var = this.H3;
            long c = (qx1Var == null || !qx1Var.B4) ? 0L : qx1Var.c();
            km9 km9Var2 = this.l1;
            float audioLeft = km9Var2 == null ? 0.0f : km9Var2.getAudioLeft();
            km9 km9Var3 = this.l1;
            e0.f2(audioLeft, km9Var3 == null ? 1.0f : km9Var3.getAudioRight(), j, c);
        }
        this.Q2 = true;
        q28.f(this.U).n(this, q28.n2);
        q28.f(this.U).n(this, q28.q2);
        q28.f(this.U).n(this, q28.r2);
        q28.f(this.U).n(this, q28.o2);
        q28.f(this.U).n(this, q28.d6);
        q28.f(this.U).n(this, q28.g4);
        q28.f(this.U).n(this, q28.p2);
        q28.f(this.U).n(this, q28.m2);
        q28.f(this.U).n(this, q28.s);
        q28.f(this.U).n(this, q28.t2);
        q28.f(this.U).n(this, q28.v2);
        q28.f(this.U).n(this, q28.g2);
        q28.f(this.U).n(this, q28.B0);
        q28.f(this.U).n(this, q28.K);
        q28.f(this.U).n(this, q28.p1);
        q28.f(this.U).n(this, q28.u2);
        q28.f(this.U).n(this, q28.U2);
        q28.f(this.U).n(this, q28.b3);
        q28.f(this.U).n(this, q28.o5);
        q28.f(this.U).n(this, q28.W3);
        q28.e().n(this, q28.r4);
        i12 i12Var = this.Y0;
        if (i12Var != null) {
            i12Var.z();
        }
        az1 az1Var = this.L0;
        if (az1Var != null) {
            an.r(az1Var);
            this.L0 = null;
        }
        PowerManager.WakeLock wakeLock = this.i3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.i3 = null;
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        if (this.o3 && !this.g1) {
            an.h3(new p9(this.G3, b));
        }
        c5b c5bVar = this.e2;
        if (c5bVar != null) {
            c5bVar.setDelegate(null);
        }
        e02 e02Var = this.u0;
        if (e02Var != null) {
            e02Var.e = false;
            e02Var.dismiss();
        }
    }

    public boolean m2(Runnable runnable) {
        return false;
    }

    public final void m3(boolean z) {
        zz1 zz1Var = this.j1;
        if (zz1Var == null || !(zz1Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j1.getLayoutParams();
        int M = an.M((z || this.M1) ? 45.0f : 56.0f);
        int M2 = an.M((z || this.M1) ? 5.0f : 8.0f);
        if (layoutParams.leftMargin == M && layoutParams.rightMargin == M2) {
            return;
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = M2;
        this.j1.setLayoutParams(layoutParams);
    }

    public final long n() {
        qx1 qx1Var = this.H3;
        return qx1Var != null ? qx1Var.a() : this.I3;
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

    public final void n2() {
        o2(1, 0, true, true);
    }

    public final float n3() {
        return c93.f.getInterpolation(Utilities.i(((SystemClock.uptimeMillis() - this.u8) - 60.0f) / 220.0f, 1.0f, 0.0f));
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
        b6 b6Var = this.h1;
        if (b6Var == null || !(b6Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h1.getLayoutParams();
        int i = m0() ? 80 : 0;
        if (layoutParams.gravity != i) {
            layoutParams.gravity = i;
            this.h1.setLayoutParams(layoutParams);
        }
    }

    public final void o1() {
        this.b3 = true;
        xse xseVar = this.u1;
        if (xseVar != null) {
            xseVar.k("chat paused", true);
        }
        if (m0() && this.x3) {
            q0();
        }
        e02 e02Var = this.u0;
        if (e02Var != null) {
            e02Var.e = false;
            e02Var.dismiss();
        }
        if (this.r3) {
            this.d3 = true;
        }
        az1 az1Var = new az1(this, (byte) 12);
        this.i7 = az1Var;
        an.i3(az1Var, 500L);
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
            pp ppVar = this.C4;
            yz1 yz1Var = this.P4;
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
                    f12 f12Var = this.z2;
                    if (f12Var == null || f12Var.getVisibility() == 8) {
                        i3 = 0;
                    } else {
                        this.z2.setVisibility(8);
                        this.b1 = false;
                        i3 = this.z2.getMeasuredHeight();
                    }
                    this.Y0.setShowing(true);
                    i12 i12Var = this.Y0;
                    this.g4 = 0;
                    viewGroup = i12Var;
                } else if (i2 == 1) {
                    if (this.b1) {
                        this.z2.getVisibility();
                    }
                    this.b1 = true;
                    i12 i12Var2 = this.Y0;
                    if (i12Var2 == null || i12Var2.getVisibility() == 8) {
                        i4 = 0;
                    } else {
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                        this.a1 = false;
                        i4 = this.Y0.getMeasuredHeight();
                    }
                    this.z2.setVisibility(0);
                    f12 f12Var2 = this.z2;
                    this.g4 = 1;
                    wp7.w1(this.U).d4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = f12Var2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.X2 = i2;
                if (this.p3 <= 0) {
                    f = 200.0f;
                    this.p3 = wp7.f1().getInt("kbd_height", an.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.q3;
                if (i5 <= 0) {
                    i5 = wp7.f1().getInt("kbd_height_land3", an.M(f));
                    this.q3 = i5;
                }
                Point point = an.q;
                if (point.x <= point.y) {
                    i5 = this.p3;
                }
                qx1 qx1Var = this.H3;
                if (qx1Var != null && qx1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) qx1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.z2.getKeyboardHeight(), i5);
                }
                f12 f12Var3 = this.z2;
                if (f12Var3 != null) {
                    f12Var3.setPanelHeight(i5);
                }
                if (viewGroup != null && this.d9 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!an.E) {
                    an.x1(this.I0);
                }
                c5b c5bVar = this.e2;
                if (c5bVar != null) {
                    this.s3 = i5;
                    c5bVar.requestLayout();
                    U1(true, true);
                    A2(true);
                    r1();
                    if (this.a3 && !this.r3 && i5 != i3 && z) {
                        az1 az1Var = new az1(this, (byte) 3);
                        if (this.w) {
                            this.x = az1Var;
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
                            this.Z0.addListener(new v5((Object) this, (Object) az1Var, (byte) 10));
                            an.i3(yz1Var, 50L);
                            ppVar.d();
                        }
                        requestLayout();
                    }
                }
                m8f m8fVar = this.d9;
                if (m8fVar != null) {
                    ((p8f) m8fVar).h(i5);
                }
            } else {
                if (this.U0 != null) {
                    U1(false, true);
                }
                this.X2 = -1;
                i12 i12Var3 = this.Y0;
                if (i12Var3 != null) {
                    if (i == 2 && !an.D && !an.E) {
                        this.y4 = false;
                        s12 s12Var = this.R3;
                        if (s12Var != null) {
                            s12Var.h(0.0f);
                        }
                        this.f2.removeView(this.Y0);
                        this.Y0 = null;
                    } else if (!this.a3 || this.r3 || this.r4) {
                        s12 s12Var2 = this.R3;
                        if (s12Var2 != null) {
                            s12Var2.h(0.0f);
                        }
                        z5 = false;
                        this.s3 = 0;
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                    } else {
                        this.a1 = true;
                        this.g4 = 0;
                        i12Var3.setShowing(false);
                        cz1 cz1Var = new cz1(this, i, z6 ? 1 : 0);
                        if (this.w) {
                            z3 = false;
                            this.x = cz1Var;
                        } else {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.Z0 = animatorSet2;
                            m8f m8fVar2 = this.d9;
                            i12 i12Var4 = this.Y0;
                            if (m8fVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(i12Var4.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(i12Var4, (Property<i12, Float>) property, i12Var4.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            ppVar.d();
                            this.Z0.addListener(new v5((Object) this, (Object) cz1Var, (byte) 11));
                        }
                        an.i3(yz1Var, 50L);
                        requestLayout();
                        z5 = z3;
                    }
                    this.a1 = z5;
                }
                f12 f12Var4 = this.z2;
                if (f12Var4 != null && f12Var4.getVisibility() == 0) {
                    if (i != 2 || an.D || an.E) {
                        if (this.a3 && !this.r3) {
                            if (this.b1) {
                                this.g4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.Z0 = animatorSet3;
                            m8f m8fVar3 = this.d9;
                            f12 f12Var5 = this.z2;
                            if (m8fVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(f12Var5.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(f12Var5, (Property<f12, Float>) property, f12Var5.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new hz1(this, i, b));
                            ppVar.d();
                            an.i3(yz1Var, 50L);
                            requestLayout();
                        } else if (!this.c4) {
                            this.z2.setVisibility(8);
                        }
                    }
                    this.b1 = false;
                }
                if (i2 == 1 && this.e3 != null) {
                    wp7.w1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.i1()).apply();
                }
                A2(true);
                m8f m8fVar4 = this.d9;
                if (m8fVar4 != null) {
                    ((p8f) m8fVar4).i(z2);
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
            J();
        }
    }

    public final boolean o3() {
        return this.g1 && this.W2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        L();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        e02 e02Var = this.u0;
        if (e02Var != null) {
            e02Var.e = false;
            e02Var.dismiss();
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
        if (motionEvent.getAction() == 0 && (Y = an.Y(this, motionEvent.getX(), motionEvent.getY())) != this.P && Y != this.Q) {
            P0();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m02 m02Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.T8 == -1 || (m02Var = this.q0) == null) {
            return;
        }
        vh6 vh6Var = (vh6) m02Var.c.getLayoutManager();
        if (vh6Var != null) {
            vh6Var.g1(this.T8, this.U8);
        }
        this.T8 = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        lz1 lz1Var = this.r2;
        int measuredHeight = lz1Var.getMeasuredHeight();
        yr0 yr0Var = this.p0;
        ImageView imageView = this.V0;
        nz1 nz1Var = this.U0;
        int i3 = 0;
        if (yr0Var == null || yr0Var.getTag() == null) {
            jpa jpaVar = this.t0;
            if (jpaVar == null || jpaVar.getVisibility() != 0) {
                ((ViewGroup.MarginLayoutParams) nz1Var.getLayoutParams()).leftMargin = an.M(3.0f);
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = an.M(3.0f);
                }
                o02 o02Var = this.I0;
                if (o02Var != null) {
                    ((ViewGroup.MarginLayoutParams) o02Var.getLayoutParams()).leftMargin = an.M(50.0f);
                }
                f0a f0aVar = this.u2;
                if (f0aVar != null) {
                    ((ViewGroup.MarginLayoutParams) f0aVar.getLayoutParams()).leftMargin = an.M(50.0f);
                }
            } else {
                int i4 = this.t0.getLayoutParams().width;
                this.t0.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.t0.getLayoutParams().height, TLObject.FLAG_30));
                ((ViewGroup.MarginLayoutParams) nz1Var.getLayoutParams()).leftMargin = an.M(7.0f) + i4;
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = an.M(7.0f) + i4;
                }
                o02 o02Var2 = this.I0;
                if (o02Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) o02Var2.getLayoutParams()).leftMargin = an.M(54.0f) + i4;
                }
                f0a f0aVar2 = this.u2;
                if (f0aVar2 != null) {
                    ((ViewGroup.MarginLayoutParams) f0aVar2.getLayoutParams()).leftMargin = an.M(54.0f) + i4;
                }
            }
        } else {
            this.p0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nz1Var.getLayoutParams();
            int M = an.M(10.0f);
            yr0 yr0Var2 = this.p0;
            marginLayoutParams.leftMargin = M + (yr0Var2 == null ? 0 : yr0Var2.getMeasuredWidth());
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int M2 = an.M(10.0f);
                yr0 yr0Var3 = this.p0;
                marginLayoutParams2.leftMargin = M2 + (yr0Var3 == null ? 0 : yr0Var3.getMeasuredWidth());
            }
            o02 o02Var3 = this.I0;
            if (o02Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) o02Var3.getLayoutParams();
                int M3 = an.M(57.0f);
                yr0 yr0Var4 = this.p0;
                marginLayoutParams3.leftMargin = M3 + (yr0Var4 == null ? 0 : yr0Var4.getMeasuredWidth());
            }
            f0a f0aVar3 = this.u2;
            if (f0aVar3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) f0aVar3.getLayoutParams();
                int M4 = an.M(57.0f);
                yr0 yr0Var5 = this.p0;
                marginLayoutParams4.leftMargin = M4 + (yr0Var5 == null ? 0 : yr0Var5.getMeasuredWidth());
            }
        }
        if (W0() && !this.p7) {
            ((ViewGroup.MarginLayoutParams) this.j7.getLayoutParams()).leftMargin = an.M(48.0f) + ((ViewGroup.MarginLayoutParams) nz1Var.getLayoutParams()).leftMargin;
            o02 o02Var4 = this.I0;
            if (o02Var4 != null) {
                ((ViewGroup.MarginLayoutParams) o02Var4.getLayoutParams()).leftMargin = an.M(14.0f);
            }
            f0a f0aVar4 = this.u2;
            if (f0aVar4 != null) {
                ((ViewGroup.MarginLayoutParams) f0aVar4.getLayoutParams()).leftMargin = an.M(6.0f);
            }
        }
        B2();
        super.onMeasure(i, i2);
        vx1 vx1Var = this.o0;
        if (vx1Var != null) {
            yr0 yr0Var6 = this.p0;
            if (yr0Var6 != null) {
                vx1Var.setMeasuredButtonWidth(yr0Var6.getMeasuredWidth());
            }
            this.o0.getLayoutParams().height = getMeasuredHeight() - an.M(2.0f);
            measureChild(this.o0, i, i2);
        }
        T();
        U();
        if (measuredHeight <= 0 || lz1Var.getMeasuredHeight() == measuredHeight) {
            return;
        }
        while (i3 < 2) {
            ImageView imageView2 = i3 == 0 ? this.l2 : this.m2;
            imageView2.setTranslationY((imageView2.getTranslationY() + lz1Var.getMeasuredHeight()) - measuredHeight);
            imageView2.animate().translationY(0.0f).setInterpolator(c93.h).setDuration(420L).start();
            i3++;
        }
        ls5 ls5Var = this.Q;
        if (ls5Var != null) {
            ls5Var.setTranslationY((ls5Var.getTranslationY() + lz1Var.getMeasuredHeight()) - measuredHeight);
            g09.u(this.Q.animate().translationY(0.0f), c93.h, 420L);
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
        zz1 zz1Var = this.j1;
        if (zz1Var != null) {
            ArrayList arrayList = zz1Var.w;
            if (zz1Var.R.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            zz1Var.i0 = -1;
            arrayList.clear();
            jle jleVar = zz1Var.x;
            if (jleVar != null) {
                jleVar.cancel(true);
                zz1Var.x = null;
            }
            zz1Var.invalidate();
        }
    }

    public final ValueAnimator p(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B2.a, f);
        ofFloat.addUpdateListener(new iy1(this, (byte) 12));
        return ofFloat;
    }

    public final void p0() {
        RecordCircle recordCircle;
        if (this.x3 || ((recordCircle = this.F2) != null && ChatActivityEnterView.this.m5)) {
            this.x3 = false;
            this.a2 = 0L;
            this.G1 = true;
            try {
                K2(2, true);
                this.G1 = false;
                an.i3(new az1(this, (byte) 20), 120L);
            } catch (Throwable th) {
                this.G1 = false;
                throw th;
            }
        }
    }

    public final void p1() {
        o02 o02Var;
        this.b3 = false;
        if (wp7.g1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                an.i3(new az1(this, (byte) 6), jArr[i]);
            }
        }
        az1 az1Var = this.i7;
        if (az1Var != null) {
            an.r(az1Var);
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
        s12 s12Var = this.R3;
        if (s12Var != null) {
            s12Var.F0();
        }
        if (this.J2 == 0 && (o02Var = this.I0) != null) {
            o02Var.requestFocus();
        }
        an.J3(this.I0);
        if (an.D || this.r3 || an.E) {
            return;
        }
        this.c4 = true;
        yz1 yz1Var = this.j4;
        an.r(yz1Var);
        an.i3(yz1Var, 100L);
    }

    public final void p2() {
        s12 s12Var = this.R3;
        if ((s12Var == null || !s12Var.d()) && cm3.y(this.I3)) {
            TLRPC.Chat O0 = wp7.w1(this.V.a).O0(Long.valueOf(-this.I3));
            w51 b0 = w51.b0(this.H3);
            StringBuilder sb = new StringBuilder();
            if (xg2.p(O0)) {
                sb.append(oo6.M0(2131745163, null));
            }
            if (xg2.u(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(oo6.M0(2131745160, null));
            }
            if (xg2.t(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(oo6.M0(2131745161, null));
            }
            if (xg2.o(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(oo6.M0(2131745164, null));
            }
            if (xg2.l(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(oo6.M0(2131745165, null));
            }
            if (xg2.v(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(oo6.M0(2131745159, null));
            }
            if (xg2.s(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(oo6.M0(2131745162, null));
            }
            if (xg2.m(O0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(oo6.M0(2131745166, null));
            }
            b0.G(R.raw.passcode_lock_close, 3, oo6.a0("SendPlainTextRestrictionHint", null, 2131745148, sb.toString())).j();
        }
    }

    public final long p3(String str, Runnable runnable) {
        long j;
        cr1 cr1Var;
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
                        H();
                    }
                    cr1Var = new cr1(this, str, runnable, (byte) 6);
                    if (j <= 0 || runnable == null) {
                        an.i3(cr1Var, j);
                        return j;
                    }
                    cr1Var.run();
                    return j;
                }
            }
            H();
            cr1Var = new cr1(this, str, runnable, (byte) 6);
            if (j <= 0) {
            }
            an.i3(cr1Var, j);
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

    public final ValueAnimator q(boolean z) {
        final float alpha = getSendButtonInternal().getAlpha();
        final float f = z ? 1.0f : 0.0f;
        final float scaleX = getSendButtonInternal().getScaleX();
        final float f2 = z ? 1.0f : 0.1f;
        final float scaleY = getSendButtonInternal().getScaleY();
        final float f3 = z ? 1.0f : 0.1f;
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof y12) && SystemClock.uptimeMillis() > this.K1) {
            y12 y12Var = (y12) getSendButtonInternal();
            y12Var.t0.f(true, 0.0f);
            y12Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dz1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float f4 = ChatActivityEnterView.s9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
                chatActivityEnterView.getSendButtonInternal().setAlpha(an.V1(alpha, f, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleX(an.V1(scaleX, f2, floatValue));
                chatActivityEnterView.getSendButtonInternal().setScaleY(an.V1(scaleY, f3, floatValue));
            }
        });
        return ofFloat;
    }

    public final void q0() {
        o02 o02Var;
        l0();
        mt3 mt3Var = this.m1;
        if (mt3Var != null && mt3Var.s0 && mt3Var.r == 1) {
            mt3Var.w();
        }
        o02 o02Var2 = this.I0;
        if (o02Var2 != null && o02Var2.length() > 0) {
            kz1 kz1Var = this.Q4;
            kz1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = kz1Var.b;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.E2();
            float f = this.E0 ? 0.5f : 1.0f;
            kz1 kz1Var2 = this.S4;
            kz1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = kz1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.E2();
        }
        this.X6 = this.x3 && (o02Var = this.I0) != null && o02Var.length() > 0;
        try {
            p0();
            this.X6 = false;
            nz1 nz1Var = this.U0;
            if (nz1Var != null) {
                nz1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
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
        o02 o02Var;
        lh7 lh7Var;
        jh7 jh7Var;
        ArrayList arrayList;
        bqd bqdVar;
        byte b;
        s sVar;
        boolean z;
        lh7 lh7Var2;
        y12 s;
        w66 w66Var;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        ArrayList arrayList2;
        o02 o02Var2;
        byte b2 = 0;
        if (!d()) {
            byte b3 = 5;
            qx1 qx1Var = this.H3;
            if ((qx1Var == null || qx1Var.k4 != 5) && !this.i9.f) {
                boolean z5 = this.n6;
                wz1 wz1Var = this.N0;
                bqd bqdVar2 = this.N4;
                byte b4 = 1;
                if (z5 || !(((o02Var = this.I0) != null && !TextUtils.isEmpty(o02Var.getText())) || qx1Var == null || (lh7Var = qx1Var.C5) == null || (jh7Var = lh7Var.b) == null || (arrayList = jh7Var.e) == null || arrayList.isEmpty())) {
                    boolean z6 = qx1Var != null && nee.D(qx1Var.j());
                    if (this.S0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(this.G3, bqdVar2);
                        this.S0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        this.S0.setOnTouchListener(new i02(this));
                        this.S0.setDispatchKeyEventListener(new bz1(this));
                        this.S0.setShownFromBottom(false);
                        boolean z7 = qx1Var != null && qx1Var.T4();
                        boolean z8 = !z6 && (this.K0 <= 0 || d());
                        if (z7) {
                            boolean z10 = !z8;
                            c8 c8Var = new c8(0, this.N4, getContext(), true, z10);
                            this.s6 = c8Var;
                            if (z6) {
                                c8Var.k(oo6.M0(2131745070, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8Var.k(oo6.M0(2131745421, null), R.drawable.msg_calendar2, null);
                            }
                            this.s6.setMinimumWidth(an.M(196.0f));
                            this.s6.setOnClickListener(new my1(this, (byte) 13));
                            this.S0.a(this.s6, hyg.o(-1, 44));
                            boolean z11 = pwa.a;
                            SharedPreferences.Editor edit = wp7.g1().edit();
                            edit.putInt("scheduledHintShows", 3);
                            edit.apply();
                            if (!z6 && this.I3 > 0) {
                                c8 c8Var2 = new c8(0, this.N4, getContext(), true, z10);
                                this.c = c8Var2;
                                c8Var2.k(oo6.M0(2131745142, null), R.drawable.msg_online, null);
                                this.c.setMinimumWidth(an.M(196.0f));
                                this.c.setOnClickListener(new my1(this, (byte) 14));
                                this.S0.a(this.c, hyg.o(-1, 44));
                            }
                        }
                        if (z8) {
                            c8 c8Var3 = new c8(0, this.N4, getContext(), !z7, true);
                            user = null;
                            c8Var3.k(oo6.M0(2131745139, null), R.drawable.input_notify_off, null);
                            c8Var3.setMinimumWidth(an.M(196.0f));
                            c8Var3.setOnClickListener(new my1(this, (byte) 15));
                            this.S0.a(c8Var3, hyg.o(-1, 44));
                        } else {
                            user = null;
                        }
                        j02 j02Var = new j02(this, this.S0);
                        this.R0 = j02Var;
                        j02Var.b = false;
                        j02Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        this.R0.setOutsideTouchable(true);
                        this.R0.setClippingEnabled(true);
                        this.R0.setInputMethodMode(2);
                        this.R0.setSoftInputMode(0);
                        this.R0.getContentView().setFocusableInTouchMode(true);
                        boolean z12 = pwa.a;
                        SharedPreferences.Editor edit2 = wp7.g1().edit();
                        edit2.putInt("scheduledOrNoSoundHintShows", 3);
                        edit2.apply();
                        s12 s12Var = this.R3;
                        if (s12Var != null) {
                            s12Var.p1();
                        }
                    } else {
                        user = null;
                    }
                    c8 c8Var4 = this.s6;
                    if (c8Var4 != null) {
                        c8Var4.setVisibility(this.S ? 8 : 0);
                    }
                    if (this.c != null) {
                        TLRPC.User j = qx1Var == null ? user : qx1Var.j();
                        if (j != null && !j.bot) {
                            TLRPC.UserStatus userStatus = j.status;
                            if (!(userStatus instanceof TLRPC.TL_userStatusEmpty) && !(userStatus instanceof TLRPC.TL_userStatusOnline) && !(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.S0.setupRadialSelectors(M0(fqd.C5));
                    this.S0.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                    this.R0.setFocusable(true);
                    int[] iArr = this.F3;
                    view.getLocationInWindow(iArr);
                    if (this.r3) {
                        int measuredHeight2 = getMeasuredHeight();
                        View view2 = this.y2;
                        if (measuredHeight2 > an.M((view2 == null || view2.getVisibility() != 0) ? 58.0f : 102.0f)) {
                            measuredHeight = view.getMeasuredHeight() + iArr[1];
                            this.R0.showAtLocation(view, 51, an.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.S0.getMeasuredWidth()), measuredHeight);
                            this.R0.b();
                            wz1Var.invalidate();
                            view.performHapticFeedback(3, 2);
                            return true;
                        }
                    }
                    measuredHeight = (iArr[1] - this.S0.getMeasuredHeight()) - an.M(2.0f);
                    this.R0.showAtLocation(view, 51, an.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.S0.getMeasuredWidth()), measuredHeight);
                    this.R0.b();
                    wz1Var.invalidate();
                    view.performHapticFeedback(3, 2);
                    return true;
                }
                hj7 hj7Var = this.P0;
                if (hj7Var != null) {
                    hj7Var.f(false);
                }
                an.r(this.r6);
                l02 l02Var = new l02(this, getContext(), bqdVar2, b2);
                this.P0 = l02Var;
                l02Var.setOnDismissListener(new wy1(this, b4));
                boolean z13 = (this.V3 == null && ((o02Var2 = this.I0) == null || TextUtils.isEmpty(o02Var2.getText()))) ? false : true;
                ArrayList arrayList3 = new ArrayList();
                if (this.w2 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.out = true;
                    b = 16;
                    tL_message.peer_id = wp7.w1(this.U).C1(this.I3);
                    bqdVar = bqdVar2;
                    tL_message.from_id = wp7.w1(this.U).C1(aee.h(this.U).e());
                    tL_message.rich_message = this.w2;
                    hh7 hh7Var = new hh7(this.U, tL_message, false, true);
                    hh7 hh7Var2 = this.L3;
                    if (hh7Var2 != null && !hh7Var2.p) {
                        hh7Var.C = hh7Var2;
                    }
                    hh7Var.c3 = Boolean.TRUE;
                    hh7Var.o0(null);
                    hh7Var.w1 = true;
                    hh7Var.B0 = true;
                    arrayList3.add(hh7Var);
                } else {
                    bqdVar = bqdVar2;
                    b = 16;
                    if (this.T3 != null) {
                        TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                        tL_message2.id = 0;
                        tL_message2.out = true;
                        tL_message2.peer_id = wp7.w1(this.U).C1(this.I3);
                        tL_message2.from_id = wp7.w1(this.U).C1(aee.h(this.U).e());
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                        tL_message2.media = tL_messageMediaDocument;
                        tL_messageMediaDocument.voice = true;
                        tL_messageMediaDocument.document = this.T3;
                        tL_message2.send_state = 1;
                        tL_message2.attachPath = this.U3;
                        hh7 hh7Var3 = new hh7(this.U, tL_message2, false, true);
                        hh7 hh7Var4 = this.L3;
                        if (hh7Var4 != null && !hh7Var4.p) {
                            hh7Var3.C = hh7Var4;
                        }
                        hh7Var3.c3 = Boolean.TRUE;
                        hh7Var3.o0(null);
                        hh7Var3.w1 = true;
                        hh7Var3.B0 = true;
                        arrayList3.add(hh7Var3);
                    } else if (z13) {
                        TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                        tL_message3.id = 0;
                        tL_message3.out = true;
                        tL_message3.peer_id = wp7.w1(this.U).C1(this.I3);
                        tL_message3.from_id = wp7.w1(this.U).C1(aee.h(this.U).e());
                        o02 o02Var3 = this.I0;
                        CharSequence[] charSequenceArr = {new SpannableStringBuilder(o02Var3 == null ? "" : o02Var3.getTextToUse())};
                        hh7.d(charSequenceArr[0], true);
                        tL_message3.entities.addAll(c57.e0(this.U).Z(charSequenceArr, true, true));
                        tL_message3.message = charSequenceArr[0].toString();
                        hh7 hh7Var5 = this.L3;
                        if (hh7Var5 != null && !hh7Var5.p) {
                            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                            hh7 hh7Var6 = this.M3;
                            if (hh7Var6 != null) {
                                tL_messageReplyHeader.flags |= 2;
                                tL_messageReplyHeader.reply_to_top_id = hh7Var6.i1();
                            }
                            tL_messageReplyHeader.flags |= 16;
                            tL_messageReplyHeader.reply_to_msg_id = this.L3.i1();
                            tL_message3.reply_to = tL_messageReplyHeader;
                        }
                        if (this.P3 != null) {
                            TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                            tL_messageMediaWebPage.webpage = this.P3;
                            if (qx1Var != null && (lh7Var2 = qx1Var.C5) != null && lh7Var2.o) {
                                boolean z14 = lh7Var2.q;
                                tL_messageMediaWebPage.force_small_media = z14;
                                tL_messageMediaWebPage.force_large_media = !z14;
                                tL_message3.invert_media = lh7Var2.r;
                            }
                            tL_message3.media = tL_messageMediaWebPage;
                        }
                        hh7 hh7Var7 = new hh7(this.U, tL_message3, false, false);
                        hh7 hh7Var8 = this.L3;
                        if (hh7Var8 != null && !hh7Var8.p) {
                            hh7Var7.C = hh7Var8;
                        }
                        hh7Var7.B0 = true;
                        hh7Var7.c3 = Boolean.TRUE;
                        hh7Var7.D = 0;
                        hh7Var7.o0(null);
                        hh7Var7.w1 = true;
                        arrayList3.add(hh7Var7);
                    } else if (qx1Var != null && (sVar = qx1Var.u3) != null && sVar.getTextureView() != null) {
                        hj7 hj7Var2 = this.P0;
                        TextureView textureView = qx1Var.u3.getTextureView();
                        hj7Var2.getClass();
                        if (textureView != null) {
                            hj7Var2.o0 = new RectF();
                            int[] iArr2 = new int[2];
                            textureView.getLocationOnScreen(iArr2);
                            hj7Var2.o0.set(iArr2[0], iArr2[1], textureView.getWidth() + r10, textureView.getHeight() + iArr2[1]);
                        }
                        z = true;
                        this.P0.r(arrayList3);
                        if (z13 && this.T3 == null) {
                            hj7 hj7Var3 = this.P0;
                            o02 o02Var4 = this.I0;
                            d dVar = new d(this, (byte) 26);
                            ez1 ez1Var = new ez1(this, b2);
                            hj7Var3.V = o02Var4;
                            hj7Var3.X = dVar;
                            hj7Var3.Y = ez1Var;
                        }
                        s = this.P0.s(wz1Var, true, new x6(b4, this, z13));
                        if (s != null && this.A6 != null && z13 && this.T3 == null && sd.b(this.U, n()) != null) {
                            qd qdVar = this.A6;
                            s.k0 = qdVar;
                            arrayList2 = qdVar.Q;
                            if (!arrayList2.contains(s)) {
                                arrayList2.add(s);
                            }
                            s.invalidate();
                            this.P0.setOnDismissListener(new xg(this, this.A6, s, b3));
                        }
                        if ((!z13 || z) && this.I3 >= 0) {
                            this.P0.a(qx1Var);
                            this.P0.p(this.G8);
                        }
                        w66 I = w66.I(this, bqdVar, wz1Var);
                        if (qx1Var == null && !qx1Var.B() && !this.n6 && n() != 0 && sd.b(this.U, n()) != null) {
                            I.a(0, j1(), oo6.M0(2131755004, null), null, fqd.z8, fqd.y8, new az1(this, (byte) 17));
                            z2 = true;
                            w66Var = I;
                        } else if (F()) {
                            w66Var = I;
                            z2 = false;
                        } else {
                            I.a(0, j1(), oo6.M0(2131754948, null), null, fqd.z8, fqd.y8, new az1(this, (byte) 13));
                            w66Var = I;
                            z2 = true;
                        }
                        z3 = qx1Var == null && nee.D(qx1Var.j());
                        z4 = qx1Var == null && qx1Var.T4();
                        if (!z3 || (this.K0 > 0 && !d())) {
                            b4 = 0;
                        }
                        if (z2 && (z4 || b4 != 0 || (qx1Var != null && this.R3 != null && xg2.p0(qx1Var.e)))) {
                            w66Var.k();
                        }
                        if (z4) {
                            w66Var.b(R.drawable.msg_calendar2, oo6.M0(z3 ? 2131745070 : 2131745421, null), new az1(this, (byte) 14), false);
                            if (!z3 && this.I3 > 0) {
                                w66Var.b(R.drawable.msg_online, oo6.M0(2131745142, null), new az1(this, (byte) 15), false);
                                this.c = w66Var.B();
                            }
                        }
                        if (qx1Var == null && this.R3 != null && xg2.p0(qx1Var.e)) {
                            str = null;
                            w66Var.b(R.drawable.input_suggest_paid_24, oo6.M0(2131746635, null), new az1(this, b), false);
                        } else {
                            str = null;
                        }
                        if (b4 != 0) {
                            w66Var.b(R.drawable.input_notify_off, oo6.M0(2131745139, str), new oy1(this, z13, (byte) 3), false);
                        }
                        w66Var.b0();
                        if (this.c != null) {
                            TLRPC.User j2 = qx1Var == null ? null : qx1Var.j();
                            if (j2 != null && !j2.bot) {
                                TLRPC.UserStatus userStatus2 = j2.status;
                                if (!(userStatus2 instanceof TLRPC.TL_userStatusEmpty) && !(userStatus2 instanceof TLRPC.TL_userStatusOnline) && !(userStatus2 instanceof TLRPC.TL_userStatusRecently) && !(userStatus2 instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus2 instanceof TLRPC.TL_userStatusLastWeek)) {
                                    this.c.setVisibility(0);
                                }
                            }
                            this.c.setVisibility(8);
                        }
                        this.P0.q(w66Var);
                        this.P0.show();
                        view.performHapticFeedback(3, 2);
                        return false;
                    }
                }
                z = false;
                this.P0.r(arrayList3);
                if (z13) {
                    hj7 hj7Var32 = this.P0;
                    o02 o02Var42 = this.I0;
                    d dVar2 = new d(this, (byte) 26);
                    ez1 ez1Var2 = new ez1(this, b2);
                    hj7Var32.V = o02Var42;
                    hj7Var32.X = dVar2;
                    hj7Var32.Y = ez1Var2;
                }
                s = this.P0.s(wz1Var, true, new x6(b4, this, z13));
                if (s != null) {
                    qd qdVar2 = this.A6;
                    s.k0 = qdVar2;
                    arrayList2 = qdVar2.Q;
                    if (!arrayList2.contains(s)) {
                    }
                    s.invalidate();
                    this.P0.setOnDismissListener(new xg(this, this.A6, s, b3));
                }
                if (!z13) {
                }
                this.P0.a(qx1Var);
                this.P0.p(this.G8);
                w66 I2 = w66.I(this, bqdVar, wz1Var);
                if (qx1Var == null) {
                }
                if (F()) {
                }
                if (qx1Var == null) {
                }
                if (qx1Var == null) {
                }
                if (!z3) {
                }
                b4 = 0;
                if (z2) {
                    w66Var.k();
                }
                if (z4) {
                }
                if (qx1Var == null) {
                }
                str = null;
                if (b4 != 0) {
                }
                w66Var.b0();
                if (this.c != null) {
                }
                this.P0.q(w66Var);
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
        qx1 qx1Var;
        mt3 mt3Var = this.m1;
        boolean z2 = true;
        boolean z3 = mt3Var != null && mt3Var.q();
        if (!z3 && ((this.v2 || z) && (qx1Var = this.H3) != null && !qx1Var.B() && this.R2 == null)) {
            wp7.w1(this.U);
            boolean z4 = z31.a;
        }
        z2 = false;
        if (this.x6 == z2) {
            return;
        }
        this.x6 = z2;
        ImageView imageView = this.m2;
        imageView.setVisibility(0);
        imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : z3 ? 0.85f : 0.6f).scaleY(z2 ? 1.0f : z3 ? 0.85f : 0.6f).setInterpolator(c93.h).setDuration((z3 || this.y6) ? 150L : 420L).withEndAction(new oy1(this, z2, (byte) 2)).start();
    }

    public final void q3() {
        qu3 qu3Var;
        if (this.u1 == null || this.S || cm3.B(this.I3)) {
            return;
        }
        d17 d17Var = new d17();
        xse xseVar = this.u1;
        xi2 xi2Var = new xi2(d17Var, (byte) 15);
        if (xseVar.Q && xseVar.c == 2) {
            if (xseVar.L != null) {
                xseVar.h(true);
            }
            if (wp7.g1().getBoolean("voice_field_save_text", true)) {
                n7 n7Var = xseVar.e0;
                if (n7Var == null && xseVar.m0 == null && (qu3Var = xseVar.f) != null) {
                    xseVar.f = null;
                    if (o9h.a == xseVar) {
                        o9h.a = null;
                    }
                    dt3 dt3Var = xseVar.d;
                    if (dt3Var != null) {
                        dt3Var.d();
                    }
                    xseVar.K = qu3Var;
                    xseVar.L = xi2Var;
                    qu3Var.p();
                    an.i3(xseVar.M, 1200L);
                    lk4.b("VoiceLive: field: sent while listening, waiting for the last words");
                } else {
                    xi2Var.a(xseVar.o(0L, -1L, (n7Var == null || n7Var.getText() == null) ? xseVar.n : xseVar.e0.getText().toString()));
                }
            } else {
                xi2Var.a(null);
            }
            MediaController.x().L1 = d17Var;
        }
    }

    public final void r() {
        float min;
        ti9 ti9Var = this.k1;
        if (ti9Var == null || ti9Var.getAnimatedDrawable() != this.G5) {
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
            float M = an.M(12.0f);
            this.k1.setPivotX(r5.getWidth() / 2.0f);
            this.k1.setPivotY((r5.getHeight() / 2.0f) + M);
            this.k1.setRotation(f4);
            if (this.l1 != null) {
                double radians = Math.toRadians(f4);
                float M2 = M + an.M(3.0f);
                km9 km9Var = this.l1;
                float sin = ((float) Math.sin(radians)) * M2;
                float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                wdb wdbVar = km9Var.L0;
                wdbVar.S = sin;
                wdbVar.T = cos;
                km9Var.invalidate();
            }
        }
    }

    public final void r0() {
        if (!this.n1 || this.Q2 || this.x3) {
            return;
        }
        mt3 mt3Var = this.m1;
        if (mt3Var == null || !mt3Var.q()) {
            if ((this.D0 && !this.o9 && fpg.a(getContext())) != this.o1) {
                this.t1.run();
            }
        }
    }

    public final void r1() {
        int height = this.e2.getHeight();
        if (!this.r3) {
            height -= this.s3;
        }
        s12 s12Var = this.R3;
        if (s12Var != null) {
            s12Var.d1(height);
        }
        if (this.y2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + an.M(72.0f);
            boolean z = this.Z3;
            bp0 bp0Var = this.g9;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.Z3 = false;
                    if (this.Y3) {
                        bp0Var.a(false, false);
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
                bp0Var.a(true, false);
            }
        }
    }

    public final boolean r2() {
        ImageView imageView;
        if (this.R != null || (imageView = this.o2) == null || imageView.getVisibility() != 0 || wp7.g1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        ls5 ls5Var = new ls5(getContext(), 3);
        this.R = ls5Var;
        ls5Var.s(13.0f);
        setHintGlass(this.R);
        this.R.r(true);
        this.R.v(oo6.a0(null, null, 2131743871, ix4.h(this.U, this.I3)));
        this.R.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        this.R.q(1.0f, -((getWidth() - an.M(12.0f)) - ((this.o2.getMeasuredWidth() / 2.0f) + (this.o2.getX() + (this.h2.getX() + this.q2.getX())))));
        addView(this.R, hyg.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        ls5 ls5Var2 = this.R;
        ls5Var2.u0 = new az1(this, (byte) 5);
        ls5Var2.d = 8000L;
        ls5Var2.y();
        wp7.g1().edit().putInt("channelsuggesthint2", wp7.g1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final boolean r3() {
        o02 o02Var;
        if (this.S6) {
            return true;
        }
        if (this.v1 && ((o02Var = this.I0) == null || o02Var.length() == 0)) {
            this.v1 = false;
        }
        return this.v1;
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
            ofFloat.addUpdateListener(new iy1(this, (byte) 14));
            this.V6.setDuration(220L);
            this.V6.setInterpolator(c93.g);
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
        wp7.g1().edit().putInt("aihintshown", 3).apply();
        wp7.w1(this.U).U1().b();
        qx1 qx1Var = this.H3;
        long a = qx1Var != null ? qx1Var.a() : this.I3;
        if (!this.v2) {
            o02 o02Var = this.I0;
            if (o02Var == null) {
                return;
            }
            t1(o02Var.getText(), new ez1(this, (byte) 2));
            return;
        }
        if (this.w2 != null) {
            a1 a1Var = new a1(getContext(), this.N4);
            a1Var.k1(this.w2);
            a1Var.e2 = new ez1(this, (byte) 1);
            fz1 fz1Var = new fz1(this, a, (byte) 0);
            a1Var.f2 = a;
            a1Var.i2 = fz1Var;
            a1Var.show();
        }
    }

    public final void s2(boolean z, boolean z2) {
        if (this.y2 == null || this.X3 || getVisibility() != 0) {
            lz1 lz1Var = this.i1;
            if ((lz1Var == null || lz1Var.getVisibility() != 0) && !this.z3 && this.N3 == null && this.L3 == null) {
                u1();
                return;
            }
            return;
        }
        lz1 lz1Var2 = this.i1;
        boolean z3 = (lz1Var2 == null || lz1Var2.getVisibility() != 0) && !this.z3 && this.N3 == null && (this.f3 == null || this.R2 != null);
        if (!z2 && z && z3 && !this.r3 && !Z0()) {
            u1();
            az1 az1Var = this.c0;
            if (az1Var != null) {
                an.r(az1Var);
            }
            az1 az1Var2 = new az1(this, (byte) 21);
            this.c0 = az1Var2;
            an.i3(az1Var2, 200L);
            return;
        }
        this.Y3 = true;
        this.X3 = true;
        if (this.Z3) {
            this.g9.a(true, z);
            if (z3) {
                o02 o02Var = this.I0;
                if (o02Var != null) {
                    o02Var.requestFocus();
                }
                u1();
            }
        }
    }

    public final void s3(int i) {
        byte b;
        if (this.o1) {
            return;
        }
        if (this.u1 != null || wp7.g1().getBoolean("asr_live_text", true)) {
            xse xseVar = this.u1;
            byte b2 = 10;
            if (xseVar != null && xseVar.Q && ((b = xseVar.c) == 2 || b == 4)) {
                if (i != 1 && i != 2 && i != 4 && i != 5) {
                    an.h3(new ey1(this, b2));
                    return;
                }
                xseVar.k("field: record state " + i, true);
                return;
            }
            if (xseVar == null || xseVar.c != 3) {
                if (i == 0) {
                    an.h3(new ey1(this, b2));
                    return;
                } else {
                    if (xseVar != null) {
                        xseVar.k("record state " + i, true);
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                xseVar.k("review: record state " + i, true);
            }
        }
    }

    public void setAdjustPanLayoutHelper(kb kbVar) {
        this.b0 = kbVar;
    }

    public void setAnimatedTop(int i) {
        this.L2 = i;
    }

    public void setBotInfo(dv6 dv6Var) {
        O1(dv6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.U0.setTranslationX(f);
        if (this.I0 != null) {
            this.K = f;
            I2();
        }
        this.j2.setTranslationX(this.H + this.y + f);
        this.f1.setTranslationX(f);
        pz1 pz1Var = this.p2;
        if (pz1Var != null) {
            pz1Var.setTranslationX(f);
        }
    }

    public void setButtons(hh7 hh7Var) {
        Q1(hh7Var, true, true);
    }

    public void setCaption(String str) {
        o02 o02Var = this.I0;
        if (o02Var != null) {
            o02Var.setCaption(str);
            R(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.V2 = chatFull;
        i12 i12Var = this.Y0;
        if (i12Var != null) {
            i12Var.setChatInfo(chatFull);
        }
        z12 z12Var = this.J0;
        if (z12Var != null) {
            z12Var.b = chatFull != null && chatFull.boosts_unrestrict > 0;
            z12Var.invalidate();
        }
        if (xg2.i0(chatFull)) {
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

    public void setDelegate(s12 s12Var) {
        this.R3 = s12Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.T2 = tL_businessChatLink;
        F2(false);
        if (this.T2 != null) {
            a0(true);
            this.x2.setOnClickListener(new my1(this, (byte) 6));
            this.x2.setContentDescription(oo6.M0(2131751277, null));
            this.x2.setVisibility(0);
            this.x2.setScaleX(0.1f);
            this.x2.setScaleY(0.1f);
            this.x2.setAlpha(0.0f);
            this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(c93.f).start();
            this.g0 = wp7.w1(this.V.a).x1();
            o02 o02Var = this.I0;
            TextPaint paint = o02Var != null ? o02Var.getPaint() : null;
            if (paint == null) {
                paint = new TextPaint();
                paint.setTextSize(an.M(18.0f));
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
            this.U2 = D();
            M1(false, false, false);
            getSendButtonInternal().setVisibility(8);
            setSlowModeButtonVisible(false);
            this.T0.setVisibility(8);
            this.d1.setVisibility(8);
            tqd tqdVar = this.h2;
            if (tqdVar != null) {
                tqdVar.setVisibility(8);
            }
            pz1 pz1Var = this.j2;
            if (pz1Var != null) {
                this.n2 = 0.0f;
                pz1Var.setAlpha(0.0f);
                pz1Var.setScaleX(0.5f);
                pz1Var.setScaleY(0.5f);
            }
            this.s2.setVisibility(8);
            xz1 xz1Var = this.B2;
            if (xz1Var != null) {
                xz1Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.G8 = j;
        wz1 wz1Var = this.N0;
        if (wz1Var != null) {
            wz1Var.setEffect(j);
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
            ey1 ey1Var = new ey1(this, (byte) 29);
            this.K2 = ey1Var;
            an.i3(ey1Var, 600L);
            return;
        }
        o02 o02Var = this.I0;
        if (o02Var == null || !o02Var.isFocused()) {
            return;
        }
        if (!this.r3 || this.b3) {
            this.I0.clearFocus();
        }
    }

    @Override // txb
    public void setFieldText(CharSequence charSequence) {
        W1(charSequence, false);
    }

    public void setInAppInsetsController(m8f m8fVar) {
        this.d9 = m8fVar;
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
            onLongClickListener = new ky1(this, (byte) 1);
        }
        this.N0.setOnLongClickListener(onLongClickListener);
    }

    public void setOverrideHint(CharSequence charSequence) {
        c2(charSequence, false);
    }

    public void setOverrideKeyboardAnimation(boolean z) {
        this.w = z;
    }

    public void setRichDraftPreview(j6c j6cVar) {
        if (this.u2 == null) {
            return;
        }
        wp7.w1(this.U);
        boolean z = z31.a;
        this.w2 = j6cVar;
        M2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.b2 != z) {
            this.b2 = z;
            b22 b22Var = this.c1;
            if (b22Var != null) {
                b22Var.setExternalFrameClock(z);
            }
            x12 x12Var = this.d2;
            if (x12Var != null) {
                x12Var.f = z;
                System.currentTimeMillis();
                x12Var.h = -1L;
                x12Var.invalidate();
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
        o02 o02Var = this.I0;
        if (o02Var == null) {
            return;
        }
        o02Var.setSelection(i, o02Var.length());
    }

    public void setSideButtonsForAttach(t22 t22Var) {
        tqd tqdVar;
        t22 t22Var2 = this.e9;
        if (t22Var2 != t22Var) {
            if (t22Var2 != null) {
                t22Var2.e(0, false, true);
            }
            this.e9 = t22Var;
            pz1 pz1Var = this.j2;
            if (pz1Var == null || (tqdVar = this.h2) == null || tqdVar.getVisibility() == 0) {
                return;
            }
            boolean z = t22Var != null && X0();
            boolean z2 = (t22Var == null || z) ? false : true;
            if (t22Var != null) {
                t22Var.e(0, z && !r3(), true);
            }
            ViewPropertyAnimator viewPropertyAnimator = this.i2;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator animate = pz1Var.animate();
            float f = z2 ? 1.0f : 0.0f;
            this.n2 = f;
            ViewPropertyAnimator duration = animate.alpha(f).scaleX(z2 ? 1.0f : 0.5f).scaleY(z2 ? 1.0f : 0.5f).setInterpolator(c93.h).setDuration(320L);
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
        if (measuredWidth > an.M(140.0f)) {
            measuredWidth = an.M(140.0f);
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
                this.N5 = jl4.z(1.0f, (float) Math.exp((-j2) / 20.0f), (((this.n5 - this.M5) * 1000.0f) / j2) - f2, f2);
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
        R2();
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
        o02 o02Var = this.I0;
        if (o02Var != null) {
            o02Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(x47 x47Var) {
        boolean z;
        File file;
        String str;
        String str2;
        if (x47Var != null) {
            boolean z2 = x47Var.c;
            this.S = z2;
            l lVar = this.G2;
            if (lVar != null) {
                lVar.H.f(1, z2, true);
            }
            s12 s12Var = this.R3;
            TL_stories.StoryItem v0 = s12Var != null ? s12Var.v0() : null;
            MediaController x = MediaController.x();
            int i = this.U;
            long j = this.I3;
            hh7 hh7Var = this.L3;
            hh7 threadMessage = getThreadMessage();
            int i2 = this.y3;
            qx1 qx1Var = this.H3;
            hma h7 = qx1Var != null ? qx1Var.h7() : null;
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            wj7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (x.B1) {
                x47 x47Var2 = x.F1;
                z = true;
                if (x47Var2 != null && (str2 = x47Var.a) != null && str2.equals(x47Var2.a)) {
                    x.F1 = x47Var;
                    x.i1 = i2;
                    x.q1 = hh7Var;
                    x.r1 = threadMessage;
                    x.s1 = v0;
                    x.t1 = h7;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    return;
                }
                if (x.z1 != null && x.z1.b() && x.h1 != null && (file = x.k1) != null && (str = x47Var.a) != null && str.equals(file.getAbsolutePath())) {
                    x.i1 = i2;
                    x.q1 = hh7Var;
                    x.r1 = threadMessage;
                    x.s1 = v0;
                    x.t1 = h7;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    q28.f(x.j1).k(q28.q2, new Object[0]);
                    q28.f(x.j1).k(q28.t2, Integer.valueOf(x.i1), x.h1, x.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(x47Var.d), Float.valueOf(x47Var.e));
                    return;
                }
                if (!x.V()) {
                    return;
                }
            } else {
                z = true;
            }
            long i22 = threadMessage == null ? 0L : hh7.i2(i, threadMessage.k, false, false);
            File file2 = x47Var.a == null ? null : new File(x47Var.a);
            if (file2 != null && file2.isFile()) {
                File file3 = file2;
                long j2 = x47Var.b;
                if (j2 > 0) {
                    x.B1 = z;
                    x.C1 = false;
                    x.D1 = x47Var.c;
                    x.F1 = x47Var;
                    x.B0 = false;
                    x.v1 = (byte) 0;
                    x.j1 = i;
                    x.i1 = i2;
                    x.m1 = j;
                    long j3 = i22;
                    x.n1 = j3;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    x.q1 = hh7Var;
                    x.r1 = threadMessage;
                    x.s1 = v0;
                    x.t1 = h7;
                    x.l1 = j2;
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    x.h1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = TLObject.FLAG_31;
                    tL_document.id = pwa.p();
                    x.h1.user_id = aee.h(i).e();
                    x.h1.mime_type = "audio/ogg";
                    pwa.z();
                    x.k1 = file3;
                    Set set = l90.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        l90.a.add(absolutePath);
                    }
                    try {
                        x.z1 = new k50(org.telegram.messenger.a.b, gk4.B(1), new q07(x));
                        if (x.z1.c(x47Var.b, file3)) {
                            return;
                        } else {
                            throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                        }
                    } catch (Exception e) {
                        lk4.e("AudioRecorderV2 draft restore failed", e);
                        c57.e0(i).F1(j, j3, null);
                        if (x.z1 != null) {
                            k50 k50Var = x.z1;
                            k50Var.b.q();
                            k50Var.i = true;
                            x.z1 = null;
                        }
                        String absolutePath2 = file3.getAbsolutePath();
                        if (absolutePath2 != null) {
                            l90.a.remove(absolutePath2);
                        }
                        x.X();
                        return;
                    }
                }
            }
            lk4.d("voice draft is unusable: path=" + x47Var.a + ", durationMs=" + x47Var.b);
            c57.e0(i).F1(j, i22, null);
        }
    }

    public final void t(boolean z) {
        qi9 qi9Var;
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
                an.r(wdVar);
                an.i3(wdVar, 700L);
                return;
            }
        }
        this.M1 = z2;
        this.l1.setNewStyle(z2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.l1.getLayoutParams();
        layoutParams.height = an.M(32.0f);
        layoutParams.gravity = z2 ? 83 : 19;
        layoutParams.bottomMargin = z2 ? an.M(6.0f) : 0;
        layoutParams.leftMargin = an.M(z2 ? 45.0f : 44.0f);
        layoutParams.rightMargin = an.M(z2 ? 5.0f : 4.0f);
        this.l1.setLayoutParams(layoutParams);
        zz1 zz1Var = this.j1;
        if (zz1Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zz1Var.getLayoutParams();
            layoutParams2.leftMargin = an.M(z2 ? 45.0f : 56.0f);
            layoutParams2.rightMargin = an.M(z2 ? 5.0f : 8.0f);
            this.j1.setLayoutParams(layoutParams2);
        }
        ti9 ti9Var = this.k1;
        if (ti9Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ti9Var.getLayoutParams();
            layoutParams3.gravity = z2 ? 83 : 51;
            this.k1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.G5 == null) {
                    qi9 qi9Var2 = new qi9(R.raw.chat_audio_record_delete_outline, an.M(28.0f), an.M(28.0f), false, null);
                    this.G5 = qi9Var2;
                    qi9Var2.F(true);
                }
                qi9Var = this.G5;
            } else {
                qi9Var = this.H5;
            }
            if (qi9Var != null && this.k1.getAnimatedDrawable() != qi9Var) {
                this.k1.setAnimation(qi9Var);
                qi9Var.q0 = qi9Var != this.G5;
                L2();
                this.k1.setProgress(0.0f);
            }
        }
        this.i1.setClipChildren(!z2);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.i1.getLayoutParams();
        layoutParams4.height = z2 ? -2 : an.M(44.0f);
        this.i1.setLayoutParams(layoutParams4);
        this.i1.setMinimumHeight(z2 ? an.M(44.0f) : 0);
        if (!z2) {
            b2(false);
            this.l1.setNewStyleDelegate(null);
            gte gteVar = this.V1;
            if (gteVar != null) {
                this.i1.removeView(gteVar);
                this.V1 = null;
                return;
            }
            return;
        }
        this.l1.setNewStyleDelegate(new b02(this));
        if (this.V1 == null) {
            gte gteVar2 = new gte(getContext(), this.N4, new c02(this));
            this.V1 = gteVar2;
            this.i1.addView(gteVar2, hyg.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        i2(false, false);
        b2(z);
        an.r(wdVar);
        an.i3(wdVar, 700L);
    }

    public final boolean t0() {
        mt3 mt3Var;
        o02 o02Var;
        if (this.c7) {
            return true;
        }
        if (!this.o1 || (mt3Var = this.m1) == null || !mt3Var.r() || this.x3) {
            return false;
        }
        return (!this.m1.s() || this.m1.r == 2) && (o02Var = this.I0) != null && o02Var.length() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t1(CharSequence charSequence, ege egeVar) {
        if (this.I0 == null) {
            return;
        }
        qx1 qx1Var = this.H3;
        long a = qx1Var != null ? qx1Var.a() : this.I3;
        Object[] objArr = 0;
        byte b = 1;
        boolean z = sd.b(this.U, n()) != null;
        a1 a1Var = new a1(getContext(), this.N4);
        a1Var.J0 = new gz1(this, z, objArr == true ? 1 : 0);
        a1Var.l1(charSequence);
        a1Var.S2 = new az1(this, (byte) 26);
        a1Var.d2 = new ow1(this, egeVar, b);
        a1Var.j1(a, this.R2 != null, new fz1(this, a, b));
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
        ofFloat2.setInterpolator(c93.h);
        ofFloat2.setDuration(250L);
        boolean z = pwa.a;
        SharedPreferences.Editor edit = wp7.g1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.c2, "cancelToProgress", 1.0f));
        animatorSet.start();
        t3();
    }

    public final void t3() {
        if ((this.u1 == null && !k9h.a()) || this.Q2 || this.o1) {
            return;
        }
        G0().v();
    }

    public final void u(float f) {
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        this.n = y3(0.12f, 0.6f, f) * (this.E0 ? 0.5f : 1.0f);
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = an.V1(0.55f, 1.0f, w50.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        E2();
        this.U0.setRotation((1.0f - c93.h.getInterpolation(i)) * (-20.0f));
    }

    public final void u0() {
        float f;
        vd2 I0;
        if (this.G2 != null) {
            if (m0() && this.x3) {
                RectF rectF = this.J4;
                if (!rectF.isEmpty() && this.G2.getHeight() > 0 && (I0 = I0()) != null) {
                    this.G2.getLocationInWindow(this.m9);
                    I0.getLocationInWindow(this.n9);
                    f = Math.min(0.0f, (((I0.getInputBubbleTop() + r3[1]) - an.M(8.0f)) - an.M(18.0f)) - (rectF.centerY() + (((r4[1] - this.G2.getTranslationY()) + this.f6) + this.g6)));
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

    public void u1() {
        if ((N0() && B()) || org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            return;
        }
        s12 s12Var = this.R3;
        if (s12Var != null) {
            s12Var.F0();
        }
        o02 o02Var = this.I0;
        if (o02Var == null || an.J3(o02Var)) {
            return;
        }
        this.I0.clearFocus();
        this.I0.requestFocus();
    }

    public final boolean u2() {
        qx1 qx1Var = this.H3;
        TLRPC.EncryptedChat encryptedChat = qx1Var != null ? qx1Var.h : null;
        return encryptedChat == null || an.Z0(encryptedChat.layer) >= 101;
    }

    @Override // ypd
    public final void updateColors() {
        TextPaint textPaint;
        bqd bqdVar = this.N4;
        try {
            o02 o02Var = this.I0;
            if (o02Var != null) {
                hrd.l(o02Var, 34, fqd.Ge, bqdVar);
                hrd.v(this.I0, fqd.He, bqdVar);
                hrd.y(this.I0, fqd.gg, bqdVar);
            }
            Paint paint = this.I2;
            if (paint != null) {
                paint.setColor(M0(fqd.Mf));
            }
            z12 z12Var = this.J0;
            if (z12Var != null) {
                ((j4b) z12Var.c).setTextColor(M0(fqd.Fl));
                z12Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.x4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(M0(fqd.Fl));
                animatedArrowDrawable.invalidateSelf();
            }
            wz1 wz1Var = this.N0;
            if (wz1Var != null && this.O0 != 0 && wz1Var.getBackground() != null) {
                int M0 = M0((this.K0 != Integer.MAX_VALUE || f1()) ? fqd.Je : fqd.Fl);
                if (M0 != this.O0) {
                    this.O0 = M0;
                    fqd.G1(wz1Var.getBackground(), Color.argb(24, Color.red(M0), Color.green(M0), Color.blue(M0)), true);
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        L();
        mt3 mt3Var = this.m1;
        if (mt3Var != null) {
            mt3Var.P();
        }
        L2();
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        x12 x12Var = this.d2;
        if (x12Var != null) {
            x12Var.h();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.b();
        }
        b22 b22Var = this.c1;
        if (b22Var != null && (textPaint = b22Var.J) != null) {
            textPaint.setColor(b22Var.P.M0(fqd.A6));
        }
        zz1 zz1Var = this.j1;
        if (zz1Var != null) {
            zz1Var.e.setColor(fqd.v0(null, fqd.U6, false));
            zz1Var.P = 0;
            kle kleVar = zz1Var.T;
            if (kleVar != null) {
                kleVar.b();
            }
        }
        NumberTextView numberTextView = this.f0;
        if (numberTextView != null && this.I0 != null) {
            if (this.h0 - this.g0 < 0) {
                numberTextView.setTextColor(M0(fqd.j7));
            } else {
                numberTextView.setTextColor(M0(fqd.s6));
            }
        }
        M0(fqd.Nf);
        m02 m02Var = this.q0;
        if (m02Var != null) {
            m02Var.d.setColor(fqd.v0(null, fqd.rj, false));
            eo0 eo0Var = m02Var.r;
            if (eo0Var != null) {
                eo0Var.updateColors();
            }
            m02Var.invalidate();
        }
        f12 f12Var = this.z2;
        if (f12Var != null) {
            f12Var.d();
        }
        int M02 = this.e1 ? M0(fqd.Fl) : -1;
        uz1 uz1Var = this.f1;
        if (uz1Var != null && (!this.N8 || M02 != this.L8)) {
            this.N8 = true;
            this.L8 = M02;
            uz1Var.setColorFilter(new PorterDuffColorFilter(M02, PorterDuff.Mode.SRC_IN));
        }
        int M03 = M0(fqd.c6);
        if (this.O8 && M03 == this.M8) {
            return;
        }
        this.O8 = true;
        this.M8 = M03;
        nz1 nz1Var = this.U0;
        if (nz1Var != null) {
            nz1Var.setBackground(fqd.d0(M03, 1, -1));
        }
        ImageView imageView = this.V0;
        if (imageView != null) {
            float M = an.M(19.0f);
            int M2 = an.M(1.0f);
            int M3 = an.M(3.0f);
            imageView.setBackground(fqd.U(M, M03, M2, M3, M2, M3));
        }
    }

    public final void v(voa voaVar) {
        s12 s12Var = this.R3;
        if (s12Var != null) {
            voaVar.H = s12Var.v0();
            voaVar.J = this.R3.D();
        }
    }

    public final boolean v0() {
        if (!DictationAsr.Z() || this.H3 == null || this.I0 == null) {
            return false;
        }
        if ((this.W2 && this.g1) || !this.C0 || this.o1) {
            return false;
        }
        return (k9h.a() && wp7.g1().getBoolean("design_voice_live_field", true)) ? false : true;
    }

    public final void v1() {
        if (N0() && B()) {
            return;
        }
        qx1 qx1Var = this.H3;
        if (org.telegram.ui.ActionBar.e.hasSheets(qx1Var)) {
            return;
        }
        o2((an.D || an.E || (qx1Var != null && qx1Var.isInBubbleMode()) || this.b3) ? 0 : 2, 0, true, true);
        s12 s12Var = this.R3;
        if (s12Var != null) {
            s12Var.F0();
        }
        o02 o02Var = this.I0;
        if (o02Var != null) {
            o02Var.requestFocus();
        }
        an.J3(this.I0);
        if (this.b3) {
            this.d3 = true;
            return;
        }
        if (an.D || this.r3 || an.E) {
            return;
        }
        if (qx1Var == null || !qx1Var.isInBubbleMode()) {
            this.c4 = true;
            i12 i12Var = this.Y0;
            if (i12Var != null) {
                i12Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
            yz1 yz1Var = this.j4;
            an.r(yz1Var);
            an.i3(yz1Var, 100L);
        }
    }

    public final void v2() {
        if (this.I0 != null) {
            int M = an.M(1.5f + ((!W0() || this.p7) ? 0 : 38));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
            if (layoutParams.bottomMargin != M) {
                layoutParams.bottomMargin = M;
                this.I0.setLayoutParams(layoutParams);
            }
            f0a f0aVar = this.u2;
            if (f0aVar != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) f0aVar.getLayoutParams();
                if (layoutParams2.bottomMargin != M) {
                    layoutParams2.bottomMargin = M;
                    this.u2.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final void w(float f) {
        this.X1 = f;
        km9 km9Var = this.l1;
        if (km9Var != null) {
            km9Var.setNewContentAlpha(1.0f);
            this.l1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float V1 = an.V1(1.0f, 0.94f, f);
            this.l1.setPivotX(an.M(17.0f));
            this.l1.setPivotY(r4.getHeight() / 2.0f);
            this.l1.setScaleX(V1);
            this.l1.setScaleY(V1);
            this.l1.setTranslationX((-an.M(20.0f)) * f);
            this.l1.setVisibility(f >= 1.0f ? 4 : 0);
        }
        gte gteVar = this.V1;
        if (gteVar != null) {
            gteVar.setModeProgress(f);
            this.V1.setVisibility(f <= 0.0f ? 8 : 0);
        }
    }

    public final boolean w0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, hh7 hh7Var, hh7 hh7Var2, vs1 vs1Var) {
        qx1 qx1Var;
        int i;
        int i2 = 0;
        if (keyboardButtonProto != null && hh7Var2 != null && ((qx1Var = this.H3) == null || qx1Var.k4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) wpc.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) wpc.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) wpc.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) wpc.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) wpc.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (tL_inlineButtonTypeCopy != null) {
                an.g(tL_inlineButtonTypeCopy.copy_text);
                w51.b0(qx1Var).i(oo6.a0(null, null, 2131750807, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    voa b = voa.b(tL_keyboardButton.text, this.I3, hh7Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    b.K = qx1Var != null ? qx1Var.h7() : null;
                    b.Q = this.G8;
                    this.G8 = 0L;
                    this.N0.setEffect(0L);
                    xoa.B(this.U).q0(b);
                    return true;
                }
            }
            Activity activity = this.G3;
            if (tL_inlineButtonTypeUrl != null) {
                if (f31.A(tL_inlineButtonTypeUrl.url)) {
                    f31.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, vs1Var);
                    return true;
                }
                dl.o0(this.H3, tL_inlineButtonTypeUrl.url, false, true, true, false, vs1Var, null, this.N4);
                return true;
            }
            if (wpc.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                qx1Var.gc(2, hh7Var2);
                return true;
            }
            if (!wpc.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                if (wpc.b(keyboardButtonProto)) {
                    TLRPC.Message message = hh7Var2.k;
                    long j = message.via_bot_id;
                    if (j == 0) {
                        j = message.from_id.user_id;
                    }
                    long j2 = j;
                    g12 g12Var = new g12(this, hh7Var2, j2, keyboardButtonProto, hh7Var, wp7.w1(this.U).b2(Long.valueOf(j)));
                    if (k5h.b(this.U, j2) || wp7.w1(this.U).Y3.contains(Long.valueOf(j2))) {
                        g12Var.run();
                        return true;
                    }
                    dl.n(qx1Var, wp7.w1(this.U).b2(Long.valueOf(this.I3)), new yi2((Object) this, (Object) g12Var, j2, (byte) 16), null);
                    return true;
                }
                if (wpc.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = oo6.M0(2131744979, "ShareYouLocationTitle");
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = oo6.M0(2131744981, "ShareYouLocationInfo");
                    alertDialog$Builder.j(oo6.M0(2131747396, "OK"), new dg((Object) this, (Object) hh7Var2, (Object) keyboardButtonProto, (byte) 17));
                    alertDialog$Builder.g(oo6.M0(2131752532, "Cancel"), null);
                    qx1Var.showDialog(dfVar);
                    return true;
                }
                if (wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    xoa.B(this.U).m0(true, hh7Var2, keyboardButtonProto, null, null, qx1Var);
                    return true;
                }
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!qx1Var.fb(tL_inlineButtonTypeSwitchInline)) {
                        if (!tL_inlineButtonTypeSwitchInline.same_peer) {
                            Bundle k = jl4.k(1, "onlySelect", "dialogsType", true);
                            if ((tL_inlineButtonTypeSwitchInline.flags & 2) != 0) {
                                k.putBoolean("allowGroups", false);
                                k.putBoolean("allowMegagroups", false);
                                k.putBoolean("allowLegacyGroups", false);
                                k.putBoolean("allowUsers", false);
                                k.putBoolean("allowChannels", false);
                                k.putBoolean("allowBots", false);
                                ArrayList<i2c> arrayList = tL_inlineButtonTypeSwitchInline.peer_types;
                                int size = arrayList.size();
                                while (i2 < size) {
                                    i2c i2cVar = arrayList.get(i2);
                                    i2++;
                                    i2c i2cVar2 = i2cVar;
                                    if (i2cVar2 == i2c.e) {
                                        k.putBoolean("allowUsers", true);
                                    } else if (i2cVar2 == i2c.a) {
                                        k.putBoolean("allowBots", true);
                                    } else if (i2cVar2 == i2c.b) {
                                        k.putBoolean("allowChannels", true);
                                    } else if (i2cVar2 == i2c.c) {
                                        k.putBoolean("allowLegacyGroups", true);
                                    } else if (i2cVar2 == i2c.d) {
                                        k.putBoolean("allowMegagroups", true);
                                    }
                                }
                            }
                            yp3 yp3Var = new yp3(k);
                            yp3Var.H2 = new dg((Object) this, (Object) hh7Var2, (Object) tL_inlineButtonTypeSwitchInline, (byte) 18);
                            qx1Var.presentFragment(yp3Var);
                            return true;
                        }
                        TLRPC.Message message2 = hh7Var2.k;
                        long j3 = message2.from_id.user_id;
                        long j4 = message2.via_bot_id;
                        if (j4 != 0) {
                            j3 = j4;
                        }
                        TLRPC.User b2 = wp7.w1(this.V.a).b2(Long.valueOf(j3));
                        if (b2 != null) {
                            setFieldText("@" + nee.p(b2) + " " + tL_inlineButtonTypeSwitchInline.query);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (wp7.w1(this.U).b2(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        qx1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType == null || hh7Var2.k == null) {
                        lk4.d("button.peer_type is null");
                    } else {
                        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot)) {
                            if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                                TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                                Boolean bool = tL_requestPeerTypeUser.bot;
                                Boolean bool2 = tL_requestPeerTypeUser.premium;
                                ly1 ly1Var = new ly1(this, hh7Var2, tL_buttonTypeRequestPeer);
                                sv7 sv7Var = sv7.o2;
                                org.telegram.ui.ActionBar.e R = LaunchActivity.R();
                                if (R == null || sv7.o2 != null) {
                                    return false;
                                }
                                sv7 sv7Var2 = new sv7(R, i, bool, bool2, ly1Var);
                                sv7Var2.show();
                                sv7.o2 = sv7Var2;
                                return false;
                            }
                            Bundle k2 = jl4.k(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = hh7Var2.k;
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
                                lk4.g(e, true);
                            }
                            yp3 yp3Var2 = new yp3(k2);
                            yp3Var2.H2 = new ly1(this, hh7Var2, tL_buttonTypeRequestPeer);
                            qx1Var.presentFragment(yp3Var2);
                            return false;
                        }
                        TLRPC.User j5 = getParentFragment() != null ? getParentFragment().j() : wp7.w1(this.U).b2(Long.valueOf(this.I3));
                        if (j5 != null) {
                            j53.e(getContext(), this.U, j5, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new bx0(this, hh7Var2, tL_buttonTypeRequestPeer, j5, false, (byte) 3), this.N4, null);
                            return false;
                        }
                    }
                }
                return true;
            }
            TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) wpc.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
            Boolean valueOf = (tL_buttonTypeRequestPoll.flags & 1) != 0 ? Boolean.valueOf(tL_buttonTypeRequestPoll.quiz) : null;
            qx1Var.xa();
            y61 y61Var = qx1Var.c2;
            if (y61Var != null) {
                y61Var.e2 = false;
                y61Var.E2.setVisibility(8);
                y61Var.f1(false, valueOf);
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
        qx1 qx1Var;
        Editable editable;
        fx9 fx9Var;
        CharSequence[] charSequenceArr;
        ArrayList Z;
        if (this.I0 == null || (qx1Var = this.H3) == null) {
            return;
        }
        wp7.w1(this.U);
        boolean z = z31.a;
        j6c j6cVar = this.w2;
        if (j6cVar != null) {
            fx9Var = new fx9(j6cVar);
        } else {
            Editable text = this.I0.getText();
            if (!TextUtils.isEmpty(text) && TextUtils.indexOf((CharSequence) text, '`') >= 0) {
                try {
                    charSequenceArr = new CharSequence[]{new SpannableStringBuilder(text)};
                    Z = c57.e0(this.U).Z(charSequenceArr, true, true);
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                if (Z != null && !Z.isEmpty()) {
                    editable = new SpannableStringBuilder(charSequenceArr[0]);
                    hh7.b(editable, Z, false, false, false, false, 0);
                    fx9 fx9Var2 = new fx9(editable);
                    if (editable == text) {
                        int selectionStart = this.I0.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        if (selectionStart < 0) {
                            selectionStart = this.I0.length();
                        }
                        if (selectionEnd < 0) {
                            selectionEnd = selectionStart;
                        }
                        fx9Var2.c = selectionStart;
                        fx9Var2.d = selectionEnd;
                    }
                    fx9Var2.P = new az1(this, (byte) 10);
                    fx9Var = fx9Var2;
                }
            }
            editable = text;
            fx9 fx9Var22 = new fx9(editable);
            if (editable == text) {
            }
            fx9Var22.P = new az1(this, (byte) 10);
            fx9Var = fx9Var22;
        }
        fx9Var.setResourceProvider(this.N4);
        fx9Var.N = qx1Var;
        fx9Var.s = qx1Var.Y;
        fx9Var.w = qx1Var.e0;
        fx9Var.O = new az1(this, (byte) 11);
        qx1Var.presentFragment(fx9Var);
    }

    public final void w2() {
        lz1 lz1Var;
        TL_agent.settings settingsVar;
        if (this.I0 == null || (lz1Var = this.q2) == null) {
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
            lz1Var.addView(this.j7, hyg.d(-1, 44.0f, 83, 52.0f, 0.0f, 0.0f, 0.0f));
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

    public boolean x() {
        return false;
    }

    public final void x0() {
        lh7 lh7Var;
        wj7 b;
        TLRPC.Chat chat;
        int i;
        wj7 b2;
        hh7 hh7Var = this.R2;
        if (hh7Var != null) {
            boolean D5 = hh7Var.D5();
            qx1 qx1Var = this.H3;
            if (D5 && !xg2.z(this.U, 24, hh7.E0(this.R2.k))) {
                if (qx1Var == null || (b2 = qx1Var.D5) == null) {
                    b2 = wj7.b(this.R2.k.suggested_post);
                }
                if (!tfb.R(this.U, b2.a)) {
                    if (qx1Var != null) {
                        qx1Var.Lc(b2);
                        return;
                    }
                    return;
                }
            }
            if (this.g0 - this.h0 < 0) {
                NumberTextView numberTextView = this.f0;
                if (numberTextView != null) {
                    an.F3(3.5f, numberTextView, null);
                    try {
                        this.f0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                if (wp7.w1(this.U).T3() || wp7.w1(this.U).r4.x1.f() <= this.h0) {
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
                    an.i3(new ey1(this, b3), 200L);
                }
            }
            o02 o02Var = this.I0;
            CharSequence textToUse = o02Var == null ? "" : o02Var.getTextToUse();
            hh7 hh7Var2 = this.R2;
            if (hh7Var2 == null || hh7Var2.D != 19) {
                textToUse = an.q1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.R2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    an.F3(-3.0f, this.I0, null);
                    oz0.H.a();
                    return;
                }
            }
            ArrayList Z = c57.e0(this.U).Z(charSequenceArr, u2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.R2.v) || ((Z != null && !Z.isEmpty()) || !this.R2.k.entities.isEmpty() || (this.R2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                hh7 hh7Var3 = this.R2;
                hh7Var3.y1 = charSequenceArr[0];
                hh7Var3.z1 = Z;
                hh7Var3.A1 = this.Q3;
                if (qx1Var != null && (chat = qx1Var.e) != null && (((i = hh7Var3.D) == 0 || i == 19) && !xg2.m(chat))) {
                    hh7 hh7Var4 = this.R2;
                    hh7Var4.A1 = false;
                    TLRPC.Message message = hh7Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (qx1Var == null || (lh7Var = qx1Var.C5) == null) {
                    hh7 hh7Var5 = this.R2;
                    hh7Var5.A1 = false;
                    int i2 = hh7Var5.D;
                    if (i2 == 0 || i2 == 19) {
                        TLRPC.Message message2 = hh7Var5.k;
                        message2.flags |= 512;
                        message2.media = new TLRPC.TL_messageMediaEmpty();
                    }
                } else {
                    if (qx1Var.d6 instanceof TLRPC.TL_webPagePending) {
                        hh7 hh7Var6 = this.R2;
                        hh7Var6.A1 = false;
                        int i3 = hh7Var6.D;
                        if (i3 == 0 || i3 == 19) {
                            hh7Var6.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.R2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = lh7Var.v;
                        hh7 hh7Var7 = this.R2;
                        if (webPage != null) {
                            hh7Var7.A1 = false;
                            TLRPC.Message message3 = hh7Var7.k;
                            message3.flags |= 512;
                            message3.media = new TLRPC.TL_messageMediaWebPage();
                            this.R2.k.media.webpage = qx1Var.C5.v;
                        } else {
                            hh7Var7.A1 = false;
                            int i4 = hh7Var7.D;
                            if (i4 == 0 || i4 == 19) {
                                TLRPC.Message message4 = hh7Var7.k;
                                message4.flags |= 512;
                                message4.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message5 = this.R2.k;
                    lh7 lh7Var2 = qx1Var.C5;
                    message5.invert_media = lh7Var2.r;
                    if (lh7Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message5.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = lh7Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                }
                if (this.R2.D5()) {
                    voa a = voa.a(hh7.E0(this.R2.k), this.R2.y1.toString());
                    if (qx1Var == null || (b = qx1Var.D5) == null) {
                        b = wj7.b(this.R2.k.suggested_post);
                    }
                    a.V = b;
                    a.T = cm3.n(this.R2.k.saved_peer_id);
                    a.G = this.R2.C2();
                    hh7 hh7Var8 = this.R2;
                    a.r = hh7Var8;
                    a.D = hh7Var8;
                    boolean z2 = hh7Var8.I0() instanceof TLRPC.TL_document;
                    hh7 hh7Var9 = this.R2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) hh7Var9.I0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = hh7Var9.k.media;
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
                    xoa.B(this.U).q0(a);
                } else {
                    xoa B = xoa.B(this.U);
                    hh7 hh7Var10 = this.R2;
                    B.s(hh7Var10, null, null, null, null, null, null, null, false, hh7Var10.C2(), null);
                }
            }
            T1(null, null, false);
        }
    }

    public final void x1(CharSequence charSequence, CharSequence charSequence2, String str) {
        qx1 qx1Var;
        if (this.I0 == null || (qx1Var = this.H3) == null) {
            return;
        }
        wp7.w1(this.U);
        boolean z = z31.a;
        fx9 fx9Var = new fx9(str);
        fx9Var.h = charSequence;
        fx9Var.n = charSequence2;
        fx9Var.setResourceProvider(this.N4);
        fx9Var.N = qx1Var;
        fx9Var.s = qx1Var.Y;
        fx9Var.w = qx1Var.e0;
        fx9Var.P = new ey1(this, (byte) 20);
        fx9Var.O = new ey1(this, (byte) 21);
        qx1Var.presentFragment(fx9Var);
    }

    public final void x2() {
        wz1 wz1Var = this.N0;
        if (wz1Var != null) {
            boolean z = sd.b(this.U, n()) != null;
            qd qdVar = this.A6;
            if (qdVar == null) {
                if (!z) {
                    return;
                }
                qdVar = new qd(wz1Var);
                this.A6 = qdVar;
                wz1Var.k0 = qdVar;
                wz1Var.m0 = this;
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

    public final AnimatorSet x3() {
        uz1 uz1Var;
        a aVar = this.d1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        boolean z = this.g1;
        Property property = View.SCALE_Y;
        Property property2 = View.SCALE_X;
        Property property3 = View.ALPHA;
        if (!z || (uz1Var = this.f1) == null) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property, 0.6f, 1.0f));
        } else {
            aVar.setAlpha(1.0f);
            aVar.setScaleX(1.0f);
            aVar.setScaleY(1.0f);
            uz1Var.setAlpha(0.0f);
            animatorSet.playTogether(ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(uz1Var, (Property<uz1, Float>) property, 0.6f, 1.0f));
            animatorSet.addListener(new k01(uz1Var, (byte) 13));
        }
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(c93.g);
        return animatorSet;
    }

    public final void y() {
        if (this.Y0.getParent() == null) {
            m8f m8fVar = this.d9;
            ViewGroup viewGroup = this.f2;
            i12 i12Var = this.Y0;
            if (m8fVar == null) {
                viewGroup.addView(i12Var);
            } else {
                viewGroup.addView(i12Var, hyg.c(-1.0f, -1));
            }
        }
    }

    public final void y0(Canvas canvas, boolean z) {
        if (this.l6) {
            int z2 = (int) jl4.z(1.0f, this.p6, fqd.c3.getIntrinsicHeight(), this.L2);
            View view = this.y2;
            if (view != null && view.getVisibility() == 0) {
                z2 = (int) (((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + z2);
            }
            int intrinsicHeight = fqd.c3.getIntrinsicHeight() + z2;
            if (z) {
                fqd.c3.setAlpha((int) (this.p6 * 255.0f));
                fqd.c3.setBounds(0, z2, getMeasuredWidth(), intrinsicHeight);
                fqd.c3.draw(canvas);
            }
            int M0 = M0(fqd.De);
            Paint paint = this.o6;
            paint.setColor(M0);
            canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
        }
    }

    public final void y1() {
        ey1 ey1Var = new ey1(this, (byte) 4);
        if (k5h.b(this.U, this.I3) || wp7.w1(this.U).Y3.contains(Long.valueOf(this.I3))) {
            ey1Var.run();
            return;
        }
        dl.n(this.H3, wp7.w1(this.U).b2(Long.valueOf(this.I3)), new wk1(this, ey1Var, (byte) 25), new ey1(this, (byte) 5));
    }

    public final void y2() {
        float f;
        pz1 pz1Var = this.j2;
        if (pz1Var == null) {
            return;
        }
        float f2 = this.H + this.y + this.X8;
        wz1 wz1Var = this.N0;
        if (wz1Var != null) {
            f = wz1Var.getAlpha() * (-w50.d(56.0f, wz1Var.l(), 0));
        } else {
            f = 0.0f;
        }
        pz1Var.setTranslationX(f2 + f);
    }

    public final boolean z(boolean z) {
        return SystemClock.uptimeMillis() < this.W8 || z || this.T3 != null || c1() || r3();
    }

    public final boolean z0(Canvas canvas, wfe wfeVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float e = this.b9.e(this.I0.canScrollVertically(-1));
        float e2 = this.c9.e(this.I0.canScrollVertically(1));
        if (e <= 0.0f && e2 <= 0.0f) {
            return ((Boolean) wfeVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.I0.getX() + this.I0.getMeasuredWidth() + an.M(5.0f), this.I0.getY() + this.I0.getMeasuredHeight() + an.M(2.0f), q28.d4, 31);
        boolean booleanValue = ((Boolean) wfeVar.run()).booleanValue();
        canvas.save();
        LinearGradient linearGradient = this.Z8;
        Paint paint = this.Y8;
        Matrix matrix = this.a9;
        if (e > 0.0f) {
            RectF rectF = an.P;
            f3 = 255.0f;
            f4 = 16.0f;
            f = 0.0f;
            f2 = 5.0f;
            rectF.set(this.I0.getX() - an.M(5.0f), (this.I0.getY() + this.L2) - 1.0f, this.I0.getX() + this.I0.getMeasuredWidth() + an.M(5.0f), this.I0.getY() + this.L2 + an.M(13.0f));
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
            RectF rectF2 = an.P;
            rectF2.set(this.I0.getX() - an.M(f2), (this.I0.getY() + this.I0.getMeasuredHeight()) - an.M(15.0f), this.I0.getX() + this.I0.getMeasuredWidth() + an.M(f2), this.I0.getY() + this.I0.getMeasuredHeight() + an.M(2.0f) + 1.0f);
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
        tqd tqdVar = this.h2;
        if (tqdVar != null) {
            tqdVar.setTranslationX(this.H + this.y + this.X8);
            tqdVar.setAlpha(SystemClock.uptimeMillis() < this.W8 ? 0.0f : this.I * this.J);
            tqdVar.setVisibility(tqdVar.getAlpha() > 0.0f ? 0 : 8);
            pz1 pz1Var = this.j2;
            if (pz1Var != null && this.n6) {
                pz1Var.setAlpha(this.n2 * this.J);
            }
        }
        xz1 xz1Var = this.B2;
        if (xz1Var != null) {
            xz1Var.setTranslationX(xz1Var.a);
        }
    }

    @Override // txb
    public n04 getEditField() {
        return this.I0;
    }

    @Override // txb
    public qx1 getParentFragment() {
        return this.H3;
    }

    public void d1() {
    }

    public void H0(Menu menu) {
    }

    public void l1(float f) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }

    public void n1(int i, int i2) {
    }
}
