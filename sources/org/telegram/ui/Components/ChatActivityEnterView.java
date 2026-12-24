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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class ChatActivityEnterView extends FrameLayout implements f38, h6b, fob, gzb, hg4, e8c {
    public static long r9 = 0;
    public static float s9 = 0.0f;
    public static WeakReference t9 = null;
    public static WeakReference u9 = null;
    public static LinearGradient v9 = null;
    public static float w9 = Float.NaN;
    public static float x9;
    public static boolean y9;
    public static final m93 z9 = new m93(0.3d, 0.0d, 0.15d, 1.0d);
    public float A0;
    public boolean A1;
    public final ImageView A2;
    public boolean A3;
    public boolean A4;
    public io0 A5;
    public qd A6;
    public final Paint A7;
    public final Paint A8;
    public boolean B0;
    public float B1;
    public f02 B2;
    public boolean B3;
    public final g B4;
    public final wuf B5;
    public lu3 B6;
    private final Path B7;
    public float B8;
    public boolean C0;
    public float C1;
    public xz1 C2;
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
    public c12 D5;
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
    public g02 F6;
    public long F7;
    public boolean F8;
    public boolean G0;
    public boolean G1;
    public l G2;
    public final Activity G3;
    public Drawable G4;
    public vj9 G5;
    public long G6;
    public boolean G7;
    public long G8;
    public float H;
    public boolean H0;
    public boolean H1;
    public final d02 H2;
    public final yx1 H3;
    public Drawable H4;
    public vj9 H5;
    public long H6;
    public boolean H7;
    public Paint H8;
    public float I;
    public w02 I0;
    public long I1;
    public final Paint I2;
    public long I3;
    public Drawable I4;
    public ValueAnimator I5;
    public ws5 I6;
    public float I7;
    public Paint I8;
    public float J;
    public final h22 J0;
    public m93 J1;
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
    public my1 K2;
    public byte K3;
    public final Rect K4;
    public float K5;
    public final int[] K6;
    public float K7;
    public final ArrayList K8;
    public float L;
    public iz1 L0;
    public boolean L1;
    public int L2;
    public fi7 L3;
    public final Rect L4;
    public long L5;
    public final int[] L6;
    public float L7;
    public int L8;
    public float M;
    public final ana M0;
    public boolean M1;
    public ps9 M2;
    public fi7 M3;
    public Drawable M4;
    public int M5;
    public final RectF M6;
    public float M7;
    public int M8;
    public boolean N;
    public final e02 N0;
    public ko0 N1;
    public Editable N2;
    public nx1 N3;
    public final h8c N4;
    public float N5;
    public yt3 N6;
    public ValueAnimator N7;
    public boolean N8;
    public TLRPC.UserFull O;
    public int O0;
    public io0 O1;
    public boolean O2;
    public fi7 O3;
    public final boolean O4;
    public bfb O5;
    public final RectF O6;
    public ValueAnimator O7;
    public boolean O8;
    public ws5 P;
    public fk7 P0;
    public io0 P1;
    public boolean P2;
    public TLRPC.WebPage P3;
    public final g02 P4;
    public float P5;
    public lbd P6;
    public ValueAnimator P7;
    public g10 P8;
    public ws5 Q;
    public long Q0;
    public final Paint Q1;
    public boolean Q2;
    public boolean Q3;
    public final sz1 Q4;
    public long Q5;
    public final RectF Q6;
    public ValueAnimator Q7;
    public g76 Q8;
    public ws5 R;
    public r02 R0;
    public float R1;
    public fi7 R2;
    public a22 R3;
    public final sz1 R4;
    public Bitmap R5;
    public String R6;
    public ValueAnimator R7;
    public float R8;
    public boolean S;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout S0;
    public ValueAnimator S1;
    public boolean S2;
    public t12 S3;
    public final sz1 S4;
    public float S5;
    public boolean S6;
    public long S7;
    public long S8;
    public boolean T;
    public final ImageView T0;
    public final int[] T1;
    public TL_account.TL_businessChatLink T2;
    public TLRPC.TL_document T3;
    public final sz1 T4;
    public float T5;
    public boolean T6;
    public x1d T7;
    public int T8;
    public int U;
    public final vz1 U0;
    public final int[] U1;
    public v12 U2;
    public String U3;
    public final sz1 U4;
    public float U5;
    public float U6;
    public n U7;
    public int U8;
    public k5 V;
    public final ImageView V0;
    public nbd V1;
    public TLRPC.ChatFull V2;
    public fi7 V3;
    public boolean V4;
    public float V5;
    public ValueAnimator V6;
    public io0 V7;
    public mv6 V8;
    public boolean W;
    public xz1 W0;
    public boolean W1;
    public boolean W2;
    public n0d W3;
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
    public q12 Y0;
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
    public final my1 Z6;
    public final RectF Z7;
    public final LinearGradient Z8;
    public int a;
    public int a0;
    public boolean a1;
    public long a2;
    public boolean a3;
    public fi7 a4;
    public float a5;
    public boolean a6;
    public final g02 a7;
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
    public iz1 c0;
    public j22 c1;
    public SlideTextView c2;
    public boolean c3;
    public boolean c4;
    public float c5;
    public final Paint c6;
    public boolean c7;
    public final int[] c8;
    public final io c9;
    public LinearLayout d;
    public dl1 d0;
    public final a d1;
    public f22 d2;
    public boolean d3;
    public boolean d4;
    public float d5;
    public boolean d6;
    public vj9 d7;
    public final int[] d8;
    public wqd d9;
    public CharSequence e;
    public boolean e0;
    public boolean e1;
    public final i6b e2;
    public fi7 e3;
    public boolean e4;
    public float e5;
    public final my1 e6;
    public final float[] e7;
    public Drawable e8;
    public b32 e9;
    public String f;
    public NumberTextView f0;
    public final c02 f1;
    public ViewGroup f2;
    public TLRPC.TL_replyKeyboardMarkup f3;
    public boolean f4;
    public float f5;
    public float f6;
    public final float[] f7;
    public ValueAnimator f8;
    public final ig4 f9;
    public int g0;
    public boolean g1;
    public int g2;
    public int g3;
    public int g4;
    public float g5;
    public float g6;
    public final int[] g7;
    public Bitmap g8;
    public final fp0 g9;
    public float h;
    public int h0;
    public b6 h1;
    public final z8c h2;
    public boolean h3;
    public boolean h4;
    public float h5;
    public float h6;
    public boolean h7;
    public float h8;
    public final fp0 h9;
    public e93 i0;
    public tz1 i1;
    public ViewPropertyAnimator i2;
    public PowerManager.WakeLock i3;
    public boolean i4;
    public float i5;
    public float i6;
    public iz1 i7;
    public ValueAnimator i8;
    public final fp0 i9;
    public Runnable j0;
    public h02 j1;
    public final xz1 j2;
    public AnimatorSet j3;
    public final g02 j4;
    public boolean j5;
    public float j6;
    public yc j7;
    public final Paint j8;
    public float j9;
    public boolean k0;
    public yj9 k1;
    public final ud k2;
    public AnimatorSet k3;
    public final bi0 k4;
    public long k5;
    public boolean k6;
    public boolean k7;
    public final RectF k8;
    public float k9;
    public boolean l0;
    public pn9 l1;
    public final ImageView l2;
    public AnimatorSet l3;
    public final s02 l4;
    public boolean l5;
    public boolean l6;
    public final my1 l7;
    public final RectF l8;
    public float l9;
    public String m0;
    public ut3 m1;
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
    public dy1 o0;
    public boolean o1;
    public ImageView o2;
    public boolean o3;
    public final Paint o4;
    public long o5;
    public final Paint o6;
    public final gc o7;
    public ArrayList o8;
    public boolean o9;
    public ds0 p0;
    public boolean p1;
    public xz1 p2;
    public int p3;
    public boolean p4;
    public boolean p5;
    public float p6;
    public boolean p7;
    public boolean p8;
    public int p9;
    public u02 q0;
    public boolean q1;
    public final tz1 q2;
    public int q3;
    public boolean q4;
    public ValueAnimator q5;
    public boolean q6;
    public boolean q7;
    public final Paint q8;
    public int q9;
    public float r;
    public cs0 r0;
    public boolean r1;
    public final tz1 r2;
    public boolean r3;
    public boolean r4;
    public final TextPaint r5;
    public final my1 r6;
    public final pr2[] r7;
    public final Rect r8;
    public float s;
    public boolean s0;
    public Drawable s1;
    public final tz1 s2;
    public int s3;
    public boolean s4;
    public final Paint s5;
    public c8 s6;
    public long s7;
    public final RectF s8;
    public qqa t0;
    public final iz1 t1;
    public final ImageView t2;
    public final boolean t3;
    public AnimatorSet t4;
    public final Paint t5;
    public ArrayList t6;
    public byte t7;
    public vj9 t8;
    public m02 u0;
    public ebd u1;
    public l1a u2;
    public long u3;
    public float u4;
    private final Path u5;
    public boolean u6;
    public byte u7;
    public long u8;
    public my1 v0;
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
    public e02 x2;
    public boolean x3;
    public AnimatedArrowDrawable x4;
    public final int[] x5;
    public boolean x6;
    public final TextPaint x7;
    public long x8;
    public float y;
    public my1 y0;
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
    public n12 z2;
    public boolean z3;
    public boolean z4;
    public io0 z5;
    public z65 z6;
    public final Paint z7;
    public final RectF z8;

    /* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        public final hn0 h;
        public final float[] h0;
        public final float[] i0;
        public final int[] j0;
        public float k0;
        public float l0;
        public long m0;
        public final hn0 n;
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
            hn0 hn0Var = new hn0(11, 360928);
            this.h = hn0Var;
            hn0 hn0Var2 = new hn0(12, 360928);
            this.n = hn0Var2;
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
            m4d.l(this, mVar);
            hn0Var.a = cn.M(47.0f);
            hn0Var.b = cn.M(55.0f);
            hn0Var.b();
            hn0Var2.a = cn.M(47.0f);
            hn0Var2.b = cn.M(55.0f);
            hn0Var2.b();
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
            return i < 0.5f ? xyb.C(i, 4.0f, i, i) : 1.0f - (((float) Math.pow((i * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }

        public static float g(float f) {
            float i = 1.0f - Utilities.i(f, 1.0f, 0.0f);
            return ds1.f(i, i, i, 1.0f);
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
            h8c h8cVar = chatActivityEnterView.N4;
            if (chatActivityEnterView.G4 != null) {
                return;
            }
            Drawable mutate = getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            chatActivityEnterView.G4 = mutate;
            int i = l8c.Nf;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            n9c.x(this, mutate, i, h8cVar, mode);
            Drawable mutate2 = getResources().getDrawable(R.drawable.input_video_pressed).mutate();
            chatActivityEnterView.H4 = mutate2;
            n9c.x(this, mutate2, i, h8cVar, mode);
            Drawable mutate3 = getResources().getDrawable(R.drawable.send_plane_24).mutate();
            chatActivityEnterView.I4 = mutate3;
            n9c.x(this, mutate3, i, h8cVar, mode);
            Drawable mutate4 = getResources().getDrawable(R.drawable.input_mic).mutate();
            chatActivityEnterView.E4 = mutate4;
            int i2 = l8c.Fl;
            n9c.x(this, mutate4, i2, h8cVar, mode);
            Drawable mutate5 = getResources().getDrawable(R.drawable.input_video).mutate();
            chatActivityEnterView.F4 = mutate5;
            n9c.x(this, mutate5, i2, h8cVar, mode);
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
                        drawable.setAlpha(j38.d4);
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
            float B = xyb.B(k2, 0.09f, 1.0f, cn.V1(Math.min(min, f20 * 1.1f) * 0.8f, min, g(f21)));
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
            int f23 = or2.f(f((f13 - 0.6f) / 0.4f), chatActivityEnterView.M0(l8c.Of), chatActivityEnterView.M0(l8c.Je));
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
                pn9 pn9Var = chatActivityEnterView.l1;
                float g2 = (g(f19 / 0.5f) * 0.65f) + 0.35f;
                pn9Var.T.set(rectF2);
                pn9Var.U = g2;
                pn9Var.invalidate();
            } else {
                this.c0.addRoundRect(rectF, f22, f22, direction);
                pn9 pn9Var2 = chatActivityEnterView.l1;
                pn9Var2.T.set(rectF);
                pn9Var2.U = -1.0f;
                pn9Var2.invalidate();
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
                pn9 pn9Var3 = chatActivityEnterView.l1;
                pn9Var3.T.set(rectF2);
                pn9Var3.U = f11;
                pn9Var3.invalidate();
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
            int i = l8c.Of;
            paint.setColor(chatActivityEnterView.M0(i));
            this.h.d.setColor(or2.p(chatActivityEnterView.M0(i), 38));
            this.n.d.setColor(or2.p(chatActivityEnterView.M0(i), 76));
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
            ee2 I0;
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
            pn9 pn9Var;
            pn9 pn9Var2;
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
                                paint3.setAlpha((int) ((1.0f - ChatActivityEnterView.y3(0.015f, 0.09f, currentAnimationTimeMillis)) * 255.0f));
                                canvas.drawBitmap(chatActivityEnterView.R5, chatActivityEnterView.S5, chatActivityEnterView.T5, paint3);
                                canvas.restore();
                            }
                        }
                        bfb bfbVar = chatActivityEnterView.O5;
                        if (bfbVar != null && bfbVar.b(canvas, 1.0f)) {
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
                            float measuredWidth = getMeasuredWidth() - cn.N(26.0f);
                            float M2 = cn.M(170.0f);
                            chatActivityEnterView.c3(false);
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
                            x1d x1dVar = chatActivityEnterView.T7;
                            if (x1dVar == null) {
                                x1dVar = new x1d();
                                chatActivityEnterView.T7 = x1dVar;
                            }
                            x1dVar.a(V12, V13, cn.V1(1.0f, 0.3f, f33), Utilities.i(1.0f - f33, 1.0f, 0.0f), chatActivityEnterView.M0(l8c.Je), canvas);
                            float f34 = O * 2.0f;
                            float V14 = cn.V1(f34, cn.M(38.0f), f33);
                            float V15 = cn.V1(f34, cn.M(38.0f), f33);
                            RectF rectF2 = chatActivityEnterView.E8;
                            float f35 = V14 / 2.0f;
                            float f36 = V15 / 2.0f;
                            rectF2.set(V12 - f35, V13 - f36, V12 + f35, V13 + f36);
                            chatActivityEnterView.X2(canvas, rectF2, cn.V1(1.4f, 1.0f, f33), chatActivityEnterView.V2() ? chatActivityEnterView.M7 : 1.0f);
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
                            if (!chatActivityEnterView.o3() || this.l0 > 0.0f) {
                                invalidate();
                            }
                        } else {
                            f = 0.0f;
                        }
                        float interpolation = chatActivityEnterView.l5 ? m93.g.getInterpolation(1.0f - chatActivityEnterView.a5) * 0.7f : (chatActivityEnterView.a5 * 0.3f) + 0.7f;
                        float f44 = this.s * this.a;
                        float f45 = this.r;
                        float f46 = (f44 + f45) * f39 * interpolation;
                        boolean o3 = chatActivityEnterView.o3();
                        if (o3) {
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
                                    C = ax2.C(f48, 0.38f, 0.25f, 0.0f);
                                }
                                this.e = Math.max(f27, ((chatActivityEnterView.g5 - 0.38f) - f28) / 0.37f);
                                m93 m93Var = m93.j;
                                float interpolation2 = m93Var.getInterpolation(f49);
                                float interpolation3 = m93Var.getInterpolation(C);
                                this.e = m93Var.getInterpolation(this.e);
                                float M4 = cn.M(8.0f);
                                f4 = rl4.z(1.0f, interpolation3, ((cn.M(16.0f) * interpolation2) + f46) - M4, M4);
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
                                            paint4.setColor(or2.f(this.e, chatActivityEnterView.M0(l8c.Of), chatActivityEnterView.M0(l8c.Vf)));
                                        } else {
                                            f12 = f8;
                                            paint4.setColor(chatActivityEnterView.M0(l8c.Of));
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
                                            int z8 = ds1.z(i5, measuredWidth2, drawable);
                                            fArr = fArr2;
                                            int y = ds1.y(i5, M3, drawable);
                                            f14 = f3;
                                            int w = ds1.w(i5, measuredWidth2, drawable);
                                            paint = paint4;
                                            int j = ds1.j(i5, M3, drawable);
                                            rect = rect3;
                                            rect.set(z8, y, w, j);
                                            if (drawable8 != null) {
                                                drawable8.setBounds(ds1.z(2, measuredWidth2, drawable8), ds1.y(2, M3, drawable8), ds1.w(2, measuredWidth2, drawable8), ds1.j(2, M3, drawable8));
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
                                        e = ol6.e(360928);
                                        hn0 hn0Var = this.n;
                                        hn0 hn0Var2 = this.h;
                                        if (e) {
                                            hn0Var2.a = cn.M(47.0f);
                                            f17 = 0.01f;
                                            hn0Var2.b = (cn.M(15.0f) * 0.6f) + cn.M(47.0f);
                                            hn0Var.a = cn.M(50.0f);
                                            hn0Var.b = (cn.M(f15) * 0.6f) + cn.M(50.0f);
                                            hn0Var.f(currentTimeMillis);
                                            hn0Var.e(hn0Var.t, 1.01f);
                                            hn0Var2.f(currentTimeMillis);
                                            hn0Var2.e(hn0Var2.t, 1.02f);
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
                                                f19 = 1.0f - m93.g.getInterpolation(Math.min(1.0f, f57));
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
                                                z2 = Build.VERSION.SDK_INT < 33 && (lVar = chatActivityEnterView.G2) != null && lVar.T0 && l8c.I.o() && cn.B(chatActivityEnterView.M0(l8c.X5)) < 0.5f && (chatActivityEnterView.x3 || chatActivityEnterView.d5 != 0.0f || chatActivityEnterView.g5 != 0.0f || chatActivityEnterView.l5);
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
                                                        lbd lbdVar = chatActivityEnterView.P6;
                                                        if (lbdVar == null) {
                                                            lbdVar = new lbd();
                                                            chatActivityEnterView.P6 = lbdVar;
                                                        }
                                                        if (I0.h == null) {
                                                            I0.h = new g31((Object) chatActivityEnterView, (Object) I0, (byte) 20);
                                                        }
                                                        lbdVar.e = uptimeMillis;
                                                        lbdVar.c = 0.0f;
                                                        lbdVar.d = uptimeMillis;
                                                        for (int i6 = 0; i6 < 160; i6++) {
                                                            lbdVar.o[i6] = false;
                                                        }
                                                        lbdVar.u = 0L;
                                                        lbdVar.p = 0.0f;
                                                    }
                                                    float min = Math.min(50.0f, Math.max(0.0f, uptimeMillis - this.m0));
                                                    ut3 ut3Var = chatActivityEnterView.m1;
                                                    if (ut3Var == null || !ut3Var.q() || chatActivityEnterView.H1) {
                                                        drawable3 = drawable;
                                                    } else {
                                                        drawable3 = drawable;
                                                        this.o0 = ds1.v(min, f16, this.o0, 0.0f);
                                                    }
                                                    float c = c(f22) * m93.g.getInterpolation(c((uptimeMillis - this.n0) / 200.0f)) * this.o0;
                                                    if (c > 0.0f || this.l0 > 0.0f) {
                                                        I0.invalidate();
                                                    }
                                                    this.l0 = c;
                                                    this.m0 = uptimeMillis;
                                                }
                                                if (ol6.e(360928) && f14 != 1.0f && ((f11 < 0.4f || (chatActivityEnterView.H1 && f20 > f17)) && f24 > 0.0f && !chatActivityEnterView.l5)) {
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
                                                    z5 = rl4.z(!z4 ? 1.0f : 0.0f, f62, 0.18f, f62);
                                                    this.a0 = z5;
                                                    if (Math.abs((!z4 ? 1.0f : 0.0f) - z5) > f17) {
                                                        invalidate();
                                                    }
                                                    if (!o3 && !this.Q) {
                                                        float interpolation4 = m93.g.getInterpolation(this.L);
                                                        this.T = true;
                                                        this.U = i2 + chatActivityEnterView.n5;
                                                        this.V = f37;
                                                        this.W = f20 * chatActivityEnterView.Y4 * f21 * f24 * interpolation4;
                                                        if (this.L < 1.0f || this.l0 > 0.0f) {
                                                            invalidate();
                                                        }
                                                    } else if (!this.Q && this.a0 < 0.99f) {
                                                        float interpolation5 = (1.0f - this.a0) * m93.g.getInterpolation(this.L);
                                                        int save = canvas.save();
                                                        float A = xyb.A(hn0Var.t, 1.4f, 0.878f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation5);
                                                        canvas.scale(A, A, i2 + chatActivityEnterView.n5, f37);
                                                        hn0Var.a(i2 + chatActivityEnterView.n5, f37, canvas, hn0Var.d);
                                                        canvas.restoreToCount(save);
                                                        float A2 = xyb.A(hn0Var2.t, 1.4f, 0.926f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation5);
                                                        int save2 = canvas.save();
                                                        canvas.scale(A2, A2, i2 + chatActivityEnterView.n5, f37);
                                                        hn0Var2.a(i2 + chatActivityEnterView.n5, f37, canvas, hn0Var2.d);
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
                                                        boolean z9 = (f64 == 0.0f || !chatActivityEnterView.M1 || chatActivityEnterView.g1 || (pn9Var2 = chatActivityEnterView.l1) == null || pn9Var2.V) ? false : true;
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
                                                            } else if (chatActivityEnterView.g1 || this.e <= 0.0f || (pn9Var = chatActivityEnterView.l1) == null || (chatActivityEnterView.M1 && pn9Var.V)) {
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
                                                                for (View view = (View) pn9Var.getParent(); view != getParent(); view = (View) view.getParent()) {
                                                                    i7 = (int) (view.getY() + i7);
                                                                    i8 = (int) (view.getX() + i8);
                                                                }
                                                                float f71 = i7;
                                                                float y2 = (pn9Var.getY() + f71) - getY();
                                                                float y3 = ((pn9Var.getY() + pn9Var.getMeasuredHeight()) + f71) - getY();
                                                                float f72 = i8;
                                                                float x = (((pn9Var.getX() + pn9Var.getMeasuredWidth()) + f72) - getX()) - chatActivityEnterView.M;
                                                                float x2 = ((pn9Var.getX() + f72) - getX()) + chatActivityEnterView.M;
                                                                rect2 = rect;
                                                                if (!chatActivityEnterView.g1) {
                                                                    pn9Var.getMeasuredHeight();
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
                                                                    pn9 pn9Var3 = chatActivityEnterView.l1;
                                                                    float f73 = this.e;
                                                                    pn9Var3.T.set(rectF3);
                                                                    pn9Var3.U = f73;
                                                                    pn9Var3.invalidate();
                                                                } else {
                                                                    chatActivityEnterView.l1.a(canvas, rectF3, this.e);
                                                                }
                                                            }
                                                            if (z3) {
                                                                int save3 = canvas.save();
                                                                float f74 = f26 - f11;
                                                                canvas.translate(chatActivityEnterView.n5, 0.0f);
                                                                this.k0 = c((f63 - cn.M(19.0f)) / Math.max(f26, f2 - cn.M(19.0f)));
                                                                int h = (int) rl4.h(f26, f14, f74, 255.0f);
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
                                        if (ol6.e(360928)) {
                                            if (this.M) {
                                            }
                                            float f622 = this.a0;
                                            z4 = chatActivityEnterView.w1;
                                            z5 = rl4.z(!z4 ? 1.0f : 0.0f, f622, 0.18f, f622);
                                            this.a0 = z5;
                                            if (Math.abs((!z4 ? 1.0f : 0.0f) - z5) > f17) {
                                            }
                                            if (!o3) {
                                            }
                                            if (!this.Q) {
                                                float interpolation52 = (1.0f - this.a0) * m93.g.getInterpolation(this.L);
                                                int save5 = canvas.save();
                                                float A3 = xyb.A(hn0Var.t, 1.4f, 0.878f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation52);
                                                canvas.scale(A3, A3, i2 + chatActivityEnterView.n5, f37);
                                                hn0Var.a(i2 + chatActivityEnterView.n5, f37, canvas, hn0Var.d);
                                                canvas.restoreToCount(save5);
                                                float A22 = xyb.A(hn0Var2.t, 1.4f, 0.926f, chatActivityEnterView.Y4 * f20 * f21 * f24 * interpolation52);
                                                int save22 = canvas.save();
                                                canvas.scale(A22, A22, i2 + chatActivityEnterView.n5, f37);
                                                hn0Var2.a(i2 + chatActivityEnterView.n5, f37, canvas, hn0Var2.d);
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
                                e = ol6.e(360928);
                                hn0 hn0Var3 = this.n;
                                hn0 hn0Var22 = this.h;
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
                                if (ol6.e(360928)) {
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
                            e = ol6.e(360928);
                            hn0 hn0Var32 = this.n;
                            hn0 hn0Var222 = this.h;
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
                            if (ol6.e(360928)) {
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
                                f84 = ax2.C(f84, 0.6f, 0.4f, 0.0f);
                            }
                            m93 m93Var2 = m93.j;
                            float interpolation6 = m93Var2.getInterpolation(f85);
                            float interpolation7 = m93Var2.getInterpolation(f84);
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
                            if (ol6.e(360928)) {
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
                                    e = ol6.e(360928);
                                    hn0 hn0Var322 = this.n;
                                    hn0 hn0Var2222 = this.h;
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
                                    if (ol6.e(360928)) {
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
                        e = ol6.e(360928);
                        hn0 hn0Var3222 = this.n;
                        hn0 hn0Var22222 = this.h;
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
                        if (ol6.e(360928)) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
    public class SlideTextView extends View {
        public StaticLayout H;
        public StaticLayout I;
        public boolean J;
        public boolean K;
        public final Rect L;
        public l4a M;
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
            dg9.p(textPaint2, cn.M(15.0f));
            int i = l8c.Fl;
            float f = ChatActivityEnterView.s9;
            paint.setColor(ChatActivityEnterView.this.M0(i));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cn.O(z ? 1.0f : 1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            String M0 = xo6.M0(2131744837, null);
            this.d = M0;
            String M02 = xo6.M0(2131752532, "Cancel");
            this.e = M02;
            this.x = M0.toLowerCase().indexOf(M02.toLowerCase());
            b();
        }

        public final void a() {
            this.r = 1.0f;
        }

        public final void b() {
            int i = l8c.Yf;
            float f = ChatActivityEnterView.s9;
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            int M0 = chatActivityEnterView.M0(i);
            TextPaint textPaint = this.a;
            textPaint.setColor(M0);
            int i2 = l8c.Xf;
            int M02 = chatActivityEnterView.M0(i2);
            this.b.setColor(M02);
            textPaint.getAlpha();
            this.s = r4.getAlpha();
            l4a g0 = l8c.g0(cn.M(60.0f), 0, or2.p(chatActivityEnterView.M0(i2), 26));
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
            l4a l4aVar = this.M;
            if (l4aVar != null) {
                l4aVar.jumpToCurrentState();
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
                int M0 = (cn.B(chatActivityEnterView.M0(l8c.X5)) >= 0.5f || (lVar = chatActivityEnterView.G2) == null) ? chatActivityEnterView.M0(l8c.Yf) : lVar.s.getColor();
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
                    boolean o32 = chatActivityEnterView.o3();
                    float translationX = (chatActivityEnterView.F2.getTranslationX() * 0.3f) + ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f));
                    if (o32) {
                        float min = Math.min(0.0f, translationX);
                        float M6 = cn.M(110.0f);
                        float f15 = (1.0f - (1.0f / ((((-min) * 0.55f) / M6) + 1.0f))) * M6;
                        float f16 = ((1.0f - this.r) * ((-getMeasuredWidth()) / 4.0f)) - f15;
                        textPaint.setAlpha((int) (textPaint.getAlpha() * ds1.v(f15, cn.M(140.0f), 1.0f, 0.0f)));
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
                        j22 j22Var = chatActivityEnterView.c1;
                        canvas2.clipRect((j22Var == null ? 0.0f : j22Var.getLeftProperty()) + cn.M(f8), 0.0f, getMeasuredWidth(), getMeasuredHeight());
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
                    chatActivityEnterView.R3.w1(5, 0, chatActivityEnterView.S ? Integer.MAX_VALUE : 0, chatActivityEnterView.G8, 0L, true);
                    e02 e02Var = chatActivityEnterView.N0;
                    chatActivityEnterView.G8 = 0L;
                    e02Var.setEffect(0L);
                } else {
                    chatActivityEnterView.R3.v0(0);
                    MediaController.x().A0(0, 0, false, chatActivityEnterView.S);
                }
                chatActivityEnterView.T3 = null;
                chatActivityEnterView.V3 = null;
                chatActivityEnterView.W3 = null;
                chatActivityEnterView.a2 = 0L;
                chatActivityEnterView.x3 = false;
                x57 e0 = x57.e0(chatActivityEnterView.U);
                long j2 = chatActivityEnterView.I3;
                yx1 yx1Var = chatActivityEnterView.H3;
                if (yx1Var != null && yx1Var.B4) {
                    j = yx1Var.c();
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

    public ChatActivityEnterView(Activity activity, i6b i6bVar, yx1 yx1Var, boolean z, h8c h8cVar) {
        super(activity);
        String str;
        int i;
        a22 a22Var;
        this.h = 1.0f;
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.I = 1.0f;
        this.J = 1.0f;
        this.M = 0.0f;
        byte b = 1;
        this.N = true;
        int i2 = hwc.w0;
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
        this.t1 = new iz1(this, b);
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
        this.j4 = new g02(this, b2);
        this.k4 = new bi0(this);
        this.l4 = new s02(Integer.class, "translationY", b2);
        this.m4 = new b(Float.class, "scale");
        this.n4 = new d(Float.class, "controlsScale");
        this.o4 = new Paint(1);
        this.B4 = new g(this);
        this.C4 = new rp((int[]) null);
        this.D4 = new Paint(1);
        this.J4 = new RectF();
        this.K4 = new Rect();
        this.L4 = new Rect();
        this.P4 = new g02(this, (byte) 3);
        this.Q4 = new sz1(this, (byte) 4);
        this.R4 = new sz1(this, (byte) 0);
        this.S4 = new sz1(this, (byte) 1);
        this.T4 = new sz1(this, (byte) 2);
        this.U4 = new sz1(this, (byte) 3);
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
        this.B5 = new wuf(b3);
        this.c6 = new Paint(2);
        this.e6 = new my1(this, (byte) 7);
        this.h6 = 1.0f;
        this.i6 = 1.0f;
        this.j6 = 1.0f;
        this.l6 = true;
        this.o6 = new Paint();
        this.p6 = 1.0f;
        this.r6 = new my1(this, (byte) 12);
        this.u6 = true;
        this.C6 = -1;
        this.K6 = new int[2];
        this.L6 = new int[2];
        this.M6 = new RectF();
        this.O6 = new RectF();
        this.Q6 = new RectF();
        this.Z6 = new my1(this, b3);
        this.a7 = new g02(this, (byte) 2);
        this.e7 = new float[2];
        this.f7 = new float[2];
        this.g7 = new int[2];
        this.l7 = new my1(this, (byte) 23);
        m93 m93Var = m93.h;
        this.m7 = new io(this, 0L, 280L, m93Var);
        this.n7 = new io(this, 0L, 280L, m93Var);
        this.o7 = new gc(this, (byte) 4);
        this.r7 = new pr2[1];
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
        this.b9 = new io(this, 0L, 280L, m93Var);
        this.c9 = new io(this, 0L, 280L, m93Var);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        m93 m93Var2 = gf2.V;
        this.f9 = new ig4(0, this, m93Var2, 250L);
        this.g9 = new fp0(1, this, m93Var2, 250L, false);
        this.h9 = new fp0(2, this, m93Var, 320L, false);
        this.i9 = new fp0(3, this, m93Var, 320L, false);
        this.m9 = new int[2];
        this.n9 = new int[2];
        this.N4 = h8cVar;
        this.O4 = z;
        this.a3 = z && !cn.E && (yx1Var == null || !yx1Var.isInBubbleMode());
        Paint paint2 = new Paint(1);
        this.I2 = paint2;
        paint2.setColor(M0(l8c.Mf));
        setFocusable(true);
        setFocusableInTouchMode(true);
        byte b4 = 0;
        setWillNotDraw(false);
        setClipChildren(false);
        j38.f(this.U).b(this, j38.n2);
        j38.f(this.U).b(this, j38.q2);
        j38.f(this.U).b(this, j38.r2);
        j38.f(this.U).b(this, j38.o2);
        j38.f(this.U).b(this, j38.d6);
        j38.f(this.U).b(this, j38.g4);
        j38.f(this.U).b(this, j38.p2);
        j38.f(this.U).b(this, j38.m2);
        j38.f(this.U).b(this, j38.s);
        j38.f(this.U).b(this, j38.t2);
        j38.f(this.U).b(this, j38.v2);
        j38.f(this.U).b(this, j38.g2);
        j38.f(this.U).b(this, j38.B0);
        j38.f(this.U).b(this, j38.K);
        j38.f(this.U).b(this, j38.p1);
        j38.f(this.U).b(this, j38.u2);
        j38.f(this.U).b(this, j38.U2);
        j38.f(this.U).b(this, j38.b3);
        j38.f(this.U).b(this, j38.o5);
        j38.f(this.U).b(this, j38.W3);
        j38.e().b(this, j38.r4);
        this.G3 = activity;
        this.H3 = yx1Var;
        if (yx1Var != null) {
            this.y3 = yx1Var.getClassGuid();
        }
        this.e2 = i6bVar;
        this.f2 = i6bVar;
        i6bVar.setDelegate(this);
        this.t3 = pq7.f1().getBoolean("send_by_enter", false);
        tz1 tz1Var = new tz1(this, activity, b4);
        this.r2 = tz1Var;
        tz1Var.setClipChildren(false);
        tz1Var.setClipToPadding(false);
        tz1Var.setPadding(0, cn.M(1.0f), 0, 0);
        addView(tz1Var, mgf.d(-1, -2.0f, 83, 0.0f, 1.0f, 0.0f, 0.0f));
        tz1 tz1Var2 = new tz1(this, activity, b);
        this.q2 = tz1Var2;
        tz1Var2.setClipChildren(false);
        tz1Var.addView(tz1Var2, mgf.d(-1, -2.0f, 80, 0.0f, 0.0f, 44.0f, 0.0f));
        vz1 vz1Var = new vz1(this, activity);
        this.U0 = vz1Var;
        vz1Var.setContentDescription(xo6.M0(2131754880, null));
        vz1Var.setFocusable(true);
        int M = cn.M(7.5f);
        vz1Var.setPadding(M, M, M, M);
        int i3 = l8c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(vz1Var, i3, h8cVar, mode);
        int i4 = l8c.c6;
        int M0 = M0(i4);
        float M2 = cn.M(19.0f);
        int M3 = cn.M(1.0f);
        int M4 = cn.M(3.0f);
        vz1Var.setBackground(l8c.U(M2, M0, M3, M4, M3, M4));
        vz1Var.setOnClickListener(new uy1(this, (byte) 3));
        tz1Var2.addView(vz1Var, mgf.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        U1(false, false);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.menu_delete_old);
        n9c.s(imageView, i3, h8cVar, mode);
        int M02 = M0(i4);
        float M5 = cn.M(19.0f);
        int M6 = cn.M(1.0f);
        int M7 = cn.M(3.0f);
        imageView.setBackground(l8c.U(M5, M02, M6, M7, M6, M7));
        imageView.setVisibility(8);
        imageView.setContentDescription(xo6.M0(2131753991, null));
        imageView.setOnClickListener(new ve1((Object) this, (Object) h8cVar, (byte) 10));
        tz1Var2.addView(imageView, mgf.d(44, 44.0f, 83, 2.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            int i5 = yx1Var != null ? yx1Var.k4 : -1;
            z8c z8cVar = new z8c((byte) 3, activity, this);
            this.h2 = z8cVar;
            z8cVar.setOrientation(0);
            z8cVar.setEnabled(false);
            z8cVar.setClipChildren(false);
            tz1Var2.addView(z8cVar, mgf.d(-2, 44.0f, 85, 0.0f, 0.0f, 44.0f, 0.0f));
            if (i5 != 9) {
                ImageView imageView2 = new ImageView(activity);
                this.A2 = imageView2;
                e93 e93Var = new e93(activity, R.drawable.input_notify_on);
                this.i0 = e93Var;
                imageView2.setImageDrawable(e93Var);
                this.i0.a(this.Y2, false);
                if (this.Y2) {
                    str = "AccDescrChanSilentOn";
                    i = 2131754902;
                } else {
                    str = "AccDescrChanSilentOff";
                    i = 2131754903;
                }
                imageView2.setContentDescription(xo6.M0(i, str));
                n9c.s(imageView2, i3, h8cVar, PorterDuff.Mode.MULTIPLY);
                imageView2.setScaleType(scaleType);
                l4a d0 = l8c.d0(M0(i4), 1, -1);
                j9c M8 = n9c.M(i4);
                imageView2.setBackground(d0);
                n9c.j(imageView2, d0, null, M8, h8cVar);
                imageView2.setVisibility((!this.Z2 || ((a22Var = this.R3) != null && a22Var.a0())) ? 8 : 0);
                z8cVar.addView(imageView2, mgf.o(44, 44));
                imageView2.setOnClickListener(new wz1(this, yx1Var, activity));
            }
            xz1 xz1Var = new xz1(this, activity, b4);
            this.j2 = xz1Var;
            xz1Var.setScaleType(scaleType);
            n9c.s(xz1Var, i3, h8cVar, PorterDuff.Mode.MULTIPLY);
            xz1Var.setImageResource(R.drawable.msg_input_attach2);
            l4a d02 = l8c.d0(M0(i4), 1, -1);
            j9c M9 = n9c.M(i4);
            xz1Var.setBackground(d02);
            n9c.j(xz1Var, d02, null, M9, h8cVar);
            tz1Var2.addView(xz1Var, mgf.e(44, 44, 85));
            xz1Var.setOnClickListener(new uy1(this, (byte) 4));
            xz1Var.setContentDescription(xo6.M0(2131754917, null));
            G2(1);
        }
        ImageView imageView3 = new ImageView(activity);
        this.l2 = imageView3;
        ud udVar = new ud(activity);
        this.k2 = udVar;
        imageView3.setImageDrawable(udVar);
        imageView3.setScaleType(scaleType);
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView3, i3, h8cVar, mode2);
        l4a d03 = l8c.d0(M0(i4), 1, cn.M(16.0f));
        j9c M10 = n9c.M(i4);
        imageView3.setBackground(d03);
        n9c.j(imageView3, d03, null, M10, h8cVar);
        tz1Var.addView(imageView3, mgf.d(44, 44.0f, 51, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView3.setContentDescription(xo6.M0(2131755003, null));
        anf.a(imageView3);
        imageView3.setOnClickListener(new uy1(this, (byte) 8));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        ImageView imageView4 = new ImageView(activity);
        this.m2 = imageView4;
        imageView4.setImageResource(R.drawable.iv_fullscreen);
        imageView4.setScaleType(scaleType);
        n9c.s(imageView4, i3, h8cVar, mode2);
        l4a d04 = l8c.d0(M0(i4), 1, cn.M(16.0f));
        j9c M11 = n9c.M(i4);
        imageView4.setBackground(d04);
        n9c.j(imageView4, d04, null, M11, h8cVar);
        tz1Var.addView(imageView4, mgf.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(xo6.M0(2131753986, null));
        anf.a(imageView4);
        imageView4.setOnClickListener(new uy1(this, (byte) 10));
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
        n9c.s(imageView5, l8c.Ql, h8cVar, mode);
        tz1Var.addView(imageView5, mgf.e(44, 44, 85));
        tz1 tz1Var3 = new tz1(this, activity, (byte) 2);
        this.s2 = tz1Var3;
        tz1Var3.setClipChildren(false);
        tz1Var3.setClipToPadding(false);
        tz1Var.addView(tz1Var3, mgf.e(100, 44, 85));
        a aVar = new a(this, activity, h8cVar);
        this.d1 = aVar;
        aVar.setSoundEffectsEnabled(false);
        tz1Var3.addView(aVar, mgf.e(44, 44, 85));
        aVar.setFocusable(true);
        aVar.setImportantForAccessibility(1);
        Drawable mutate = getResources().getDrawable(R.drawable.input_mic).mutate();
        this.E4 = mutate;
        n9c.x(this, mutate, i3, h8cVar, mode2);
        Drawable mutate2 = getResources().getDrawable(R.drawable.input_video).mutate();
        this.F4 = mutate2;
        n9c.x(this, mutate2, i3, h8cVar, mode2);
        c02 c02Var = new c02(this, activity);
        this.f1 = c02Var;
        c02Var.setImportantForAccessibility(2);
        int M12 = cn.M(10.0f);
        c02Var.setPadding(M12, M12, M12, M12);
        aVar.addView(c02Var, mgf.c(44.0f, 44));
        ImageView imageView6 = new ImageView(activity);
        this.T0 = imageView6;
        imageView6.setVisibility(4);
        imageView6.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        d02 d02Var = new d02();
        this.H2 = d02Var;
        imageView6.setImageDrawable(d02Var);
        imageView6.setContentDescription(xo6.M0(2131752532, "Cancel"));
        imageView6.setSoundEffectsEnabled(false);
        imageView6.setScaleX(0.1f);
        imageView6.setScaleY(0.1f);
        imageView6.setAlpha(0.0f);
        l4a d05 = l8c.d0(M0(i4), 1, -1);
        j9c M13 = n9c.M(i4);
        imageView6.setBackground(d05);
        n9c.j(imageView6, d05, null, M13, h8cVar);
        tz1Var3.addView(imageView6, mgf.e(44, 44, 85));
        imageView6.setOnClickListener(new uy1(this, (byte) 12));
        e02 e02Var = new e02(this, activity, d() ? R.drawable.input_schedule : R.drawable.send_plane_24, h8cVar);
        this.N0 = e02Var;
        e02Var.setVisibility(4);
        e02Var.setContentDescription(xo6.M0(2131745193, null));
        e02Var.setSoundEffectsEnabled(false);
        e02Var.setScaleX(0.1f);
        e02Var.setScaleY(0.1f);
        e02Var.setAlpha(0.0f);
        tz1Var3.addView(e02Var, mgf.e(100, 44, 85));
        e02Var.setOnClickListener(new uy1(this, (byte) 16));
        byte b5 = 1;
        e02Var.setOnLongClickListener(new sy1(this, b5));
        if (cn.E1()) {
            tz1Var3.setOnLongClickListener(new sy1(this, b5));
        }
        ana anaVar = new ana(activity, h8cVar);
        this.M0 = anaVar;
        anaVar.setVisibility(4);
        anaVar.setOnClickListener(new uy1(this, (byte) 19));
        tz1Var3.addView(anaVar, mgf.e(44, 44, 85));
        h22 h22Var = new h22(activity);
        p5b p5bVar = (p5b) h22Var.c;
        this.J0 = h22Var;
        p5bVar.setTextSize(16);
        h22Var.invalidate();
        h22Var.setVisibility(4);
        h22Var.setSoundEffectsEnabled(false);
        h22Var.setScaleX(0.1f);
        h22Var.setScaleY(0.1f);
        h22Var.setAlpha(0.0f);
        h22Var.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        p5bVar.setGravity(21);
        h22Var.invalidate();
        p5bVar.setTextColor(M0(i3));
        h22Var.invalidate();
        tz1Var3.addView(h22Var, mgf.e(74, 44, 85));
        h22Var.setOnClickListener(new uy1(this, (byte) 22));
        h22Var.setOnLongClickListener(new sy1(this, b4));
        SharedPreferences e1 = pq7.e1();
        this.p3 = e1.getInt("kbd_height", cn.M(200.0f));
        this.q3 = e1.getInt("kbd_height_land3", cn.M(200.0f));
        d2(false, false);
        R(false);
        L();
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
    public static boolean O(int i, long j, org.telegram.ui.ActionBar.e eVar, CharSequence charSequence) {
        co[] coVarArr;
        boolean z;
        int i2;
        int i3;
        TLRPC.ChatFull O0;
        TLRPC.TL_messages_stickerSet b0;
        Object obj;
        int i4;
        ArrayList<TLRPC.Document> arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        Object obj2;
        ArrayList<TLRPC.Document> arrayList3;
        boolean z2 = false;
        if (charSequence != null && eVar != null && !hwc.h(i).p() && hwc.h(i).e() != j && (charSequence instanceof Spanned) && (coVarArr = (co[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), co.class)) != null) {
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
                        ArrayList u0 = x57.e0(i3).u0(5);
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
                        ArrayList arrayList5 = x57.e0(i3).w0[1];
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
                                        TLRPC.TL_messages_stickerSet o0 = x57.e0(i3).o0(tL_inputStickerSetID, true);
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
                    if (document != null && (O0 = pq7.v1(i3).O0(-j)) != null && O0.emojiset != null && (b0 = x57.e0(i3).b0(O0.emojiset)) != null) {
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
                    if (document == null || !fi7.y3(document)) {
                        d61.b0(eVar).r(document, cn.W2(xo6.M0(2131743310, "UnlockPremiumEmojiHint")), xo6.M0(2131746596, "PremiumMore"), new ti0(eVar, (byte) 1)).j();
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
    public fi7 getThreadMessage() {
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            return yx1Var.q4;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getThreadMessageId() {
        fi7 fi7Var;
        yx1 yx1Var = this.H3;
        if (yx1Var == null || (fi7Var = yx1Var.q4) == null) {
            return 0;
        }
        return fi7Var.i1();
    }

    private String getTopicKeyString() {
        yx1 yx1Var = this.H3;
        if (yx1Var == null || !yx1Var.B4) {
            return String.valueOf(this.I3);
        }
        return this.I3 + "_" + yx1Var.c();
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
        ofFloat.setInterpolator(new TimeInterpolator() { // from class: xy1
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f7) {
                float f8 = ChatActivityEnterView.s9;
                float d = v1d.d(f5 * f7, f3, f6);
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
        Collections.sort(arrayList, x57.j2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(lx4.a(charSequence, false));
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
                            otc otcVar = new otc("" + ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id, 3, null);
                            int i2 = messageEntity.offset;
                            spannableStringBuilder.setSpan(otcVar, i2, messageEntity.length + i2, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                            if (messageEntity.offset + messageEntity.length < spannableStringBuilder.length() && spannableStringBuilder.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            otc otcVar2 = new otc("" + ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id, 3, null);
                            int i3 = messageEntity.offset;
                            spannableStringBuilder.setSpan(otcVar2, i3, messageEntity.length + i3, 33);
                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCode) {
                            c7c c7cVar = new c7c();
                            c7cVar.a |= 4;
                            d7c d7cVar = new d7c(c7cVar, 0);
                            int i4 = messageEntity.offset;
                            x57.f(d7cVar, i4, messageEntity.length + i4, spannableStringBuilder, true);
                        } else if (!(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                            if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                c7c c7cVar2 = new c7c();
                                c7cVar2.a |= 1;
                                d7c d7cVar2 = new d7c(c7cVar2, 0);
                                int i5 = messageEntity.offset;
                                x57.f(d7cVar2, i5, messageEntity.length + i5, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                c7c c7cVar3 = new c7c();
                                c7cVar3.a |= 2;
                                d7c d7cVar3 = new d7c(c7cVar3, 0);
                                int i6 = messageEntity.offset;
                                x57.f(d7cVar3, i6, messageEntity.length + i6, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                c7c c7cVar4 = new c7c();
                                c7cVar4.a |= 8;
                                d7c d7cVar4 = new d7c(c7cVar4, 0);
                                int i7 = messageEntity.offset;
                                x57.f(d7cVar4, i7, messageEntity.length + i7, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                c7c c7cVar5 = new c7c();
                                c7cVar5.a |= 16;
                                d7c d7cVar5 = new d7c(c7cVar5, 0);
                                int i8 = messageEntity.offset;
                                x57.f(d7cVar5, i8, messageEntity.length + i8, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                ntc ntcVar = new ntc(messageEntity.url, null);
                                int i9 = messageEntity.offset;
                                spannableStringBuilder.setSpan(ntcVar, i9, messageEntity.length + i9, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityFormattedDate) {
                                c7c c7cVar6 = new c7c();
                                c7cVar6.a |= 128;
                                int i10 = messageEntity.offset;
                                c7cVar6.b = i10;
                                c7cVar6.c = i10 + messageEntity.length;
                                c7cVar6.d = messageEntity;
                                int i11 = messageEntity.offset;
                                lx4 lx4Var = new lx4(spannableStringBuilder.subSequence(i11, messageEntity.length + i11).toString(), c7cVar6, (TLRPC.TL_messageEntityFormattedDate) messageEntity);
                                int i12 = messageEntity.offset;
                                spannableStringBuilder.setSpan(lx4Var, i12, messageEntity.length + i12, 33);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                c7c c7cVar7 = new c7c();
                                c7cVar7.a |= 256;
                                d7c d7cVar6 = new d7c(c7cVar7, 0);
                                int i13 = messageEntity.offset;
                                x57.f(d7cVar6, i13, messageEntity.length + i13, spannableStringBuilder, true);
                            } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                co coVar = tL_messageEntityCustomEmoji.document != null ? new co(tL_messageEntityCustomEmoji.document, fontMetricsInt) : new co(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                int i14 = messageEntity.offset;
                                spannableStringBuilder.setSpan(coVar, i14, messageEntity.length + i14, 33);
                            }
                        }
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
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
                        lj9.e(spannableStringBuilder, i18, i21, z4);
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
                lj9.e(spannableStringBuilder, i18, spannableStringBuilder.length(), z4);
            }
        } else {
            z = true;
        }
        CharSequence m = u24.m(new SpannableStringBuilder(spannableStringBuilder), fontMetricsInt, false, null, 0);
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
                tk4.g(e2, z);
            }
        }
        return m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHintGlass(ws5 ws5Var) {
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            ws5Var.l(yx1Var.P, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSlowModeButtonVisible(boolean z) {
        int i;
        int i2 = z ? 0 : 8;
        h22 h22Var = this.J0;
        h22Var.setVisibility(i2);
        if (z) {
            i = cn.M(h22Var.b ? 26.0f : 16.0f);
        } else {
            i = 0;
        }
        w02 w02Var = this.I0;
        if (w02Var == null || w02Var.getPaddingRight() == i) {
            return;
        }
        this.I0.setPadding(0, cn.M(9.0f), i, cn.M(10.0f));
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
        return xyb.B(i, 2.0f, 3.0f, i * i);
    }

    public static float z3(float f, float f2, float f3, float f4, float f5, float f6) {
        return xyb.A(f6, 0.2f, 0.9f, Utilities.i((((float) Math.hypot(f3 - f, f4 - f2)) / Math.max(1.0f, Math.abs(f5))) * 1.1f, 0.6f, 0.26f));
    }

    public final boolean A(boolean z) {
        return SystemClock.uptimeMillis() < this.W8 || z || this.T3 != null || c1() || r3();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(FrameLayout frameLayout, Canvas canvas, float f, float f2, float f3, float f4) {
        io0 io0Var;
        pn9 pn9Var = this.l1;
        float trimProgress = (pn9Var == null || !this.M1) ? 0.0f : pn9Var.getTrimProgress();
        if (trimProgress <= 0.0f || this.l1.getVisibility() != 0) {
            return;
        }
        pn9 pn9Var2 = this.l1;
        if (pn9Var2.V0 == null && f4 > f3) {
            pn9Var2.getLocationInWindow(this.x5);
            float trimHandleX = this.l1.getTrimHandleX() + r10[0];
            float O = cn.O(6.0f);
            float O2 = cn.O(11.0f);
            float trimWindowTop = ((this.l1.getTrimWindowTop() + r10[1]) - cn.O(4.0f)) - O;
            ebd ebdVar = this.u1;
            io0 io0Var2 = null;
            vad vadVar = ebdVar != null ? ebdVar.R : null;
            float fieldBottomInWindow = vadVar != null ? vadVar.getFieldBottomInWindow() : Float.NaN;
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
            ko0 ko0Var = this.N1;
            if (ko0Var != null) {
                boolean z = frameLayout != this;
                io0Var2 = z ? this.z5 : this.A5;
                if (io0Var2 == null) {
                    io0Var = ko0Var.c(frameLayout, this.B5, false);
                    io0Var.s(0.0f);
                    io0Var.a0 = 0.0f;
                    if (z) {
                        this.z5 = io0Var;
                    } else {
                        this.A5 = io0Var;
                    }
                    if (io0Var != null) {
                        canvas.save();
                        canvas.clipPath(this.u5);
                        canvas.translate(f, f2);
                        io0Var.setBounds((int) Math.floor(rectF.left - f), (int) Math.floor(rectF.top - f2), (int) Math.ceil(rectF.right - f), (int) Math.ceil(f7 - f2));
                        io0Var.setAlpha((int) (trimProgress * 255.0f));
                        io0Var.draw(canvas);
                        canvas.restore();
                    }
                    int q1 = l8c.q1((io0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
                    Paint paint = this.s5;
                    paint.setColor(q1);
                    canvas.drawPath(this.u5, paint);
                    Paint.Style style = Paint.Style.STROKE;
                    Paint paint2 = this.t5;
                    paint2.setStyle(style);
                    paint2.setStrokeWidth(cn.O(0.66f));
                    paint2.setColor(l8c.q1(0.16f * trimProgress, -1));
                    canvas.drawPath(this.u5, paint2);
                    textPaint.setAlpha((int) (trimProgress * 255.0f));
                    canvas.drawText(trimBubbleText, rectF.centerX() - (measureText / 2.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
                    canvas.restore();
                }
            }
            io0Var = io0Var2;
            if (io0Var != null) {
            }
            int q12 = l8c.q1((io0Var == null ? 0.5f : 0.6f) * trimProgress, -16777216);
            Paint paint3 = this.s5;
            paint3.setColor(q12);
            canvas.drawPath(this.u5, paint3);
            Paint.Style style2 = Paint.Style.STROKE;
            Paint paint22 = this.t5;
            paint22.setStyle(style2);
            paint22.setStrokeWidth(cn.O(0.66f));
            paint22.setColor(l8c.q1(0.16f * trimProgress, -1));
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
        xz1 xz1Var;
        if (this.O4) {
            yx1 yx1Var = this.H3;
            boolean z2 = (yx1Var == null || yx1Var.j6) ? z : false;
            boolean N0 = N0();
            boolean z3 = this.p9 != 1 && this.I3 > 0;
            xz1 xz1Var2 = this.p2;
            boolean z4 = xz1Var2 != null && xz1Var2.getVisibility() == 0;
            byte b = 8;
            if (!N0 && !this.h3 && this.f3 == null) {
                xz1 xz1Var3 = this.p2;
                if (xz1Var3 != null) {
                    xz1Var3.setVisibility(8);
                }
            } else if (this.f3 != null) {
                if (Z0() && this.X2 == 1 && this.f3.is_persistent) {
                    xz1 xz1Var4 = this.p2;
                    if (xz1Var4 != null && xz1Var4.getVisibility() != 8) {
                        this.p2.setVisibility(8);
                    }
                } else {
                    X();
                    if (this.p2.getVisibility() != 0) {
                        this.p2.setVisibility(0);
                    }
                    this.M2.a(R.drawable.input_bot2, true);
                    this.p2.setContentDescription(xo6.M0(2131754914, "AccDescrBotKeyboard"));
                }
            } else if (z3) {
                xz1 xz1Var5 = this.p2;
                if (xz1Var5 != null) {
                    xz1Var5.setVisibility(8);
                }
            } else {
                X();
                this.M2.a(R.drawable.input_bot1, true);
                this.p2.setContentDescription(xo6.M0(2131754915, "AccDescrBotCommands"));
                this.p2.setVisibility(0);
            }
            if (z3) {
                Y();
            }
            xz1 xz1Var6 = this.p2;
            boolean z5 = (xz1Var6 != null && xz1Var6.getVisibility() == 0) != z4;
            ds0 ds0Var = this.p0;
            byte b2 = 2;
            if (ds0Var != null) {
                boolean z6 = ds0Var.x;
                ds0Var.setWebView(this.p9 == 3);
                ds0 ds0Var2 = this.p0;
                String M0 = this.p9 == 2 ? xo6.M0(2131752834, null) : this.m0;
                if (M0 == null) {
                    ds0Var2.getClass();
                    M0 = xo6.M0(2131752834, null);
                }
                String str = ds0Var2.n;
                boolean z7 = str == null || !str.equals(M0);
                ds0Var2.n = M0;
                ds0Var2.r = null;
                ds0Var2.requestLayout();
                cn.X3(this.p0, z3, 0.5f, true, z2);
                z5 = z5 || z7 || z6 != this.p0.x;
            }
            if (z5 && z2) {
                vz1 vz1Var = this.U0;
                Float valueOf = Float.valueOf(vz1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(vz1Var, valueOf);
                w02 w02Var = this.I0;
                if (w02Var != null) {
                    hashMap.put(w02Var, Float.valueOf(w02Var.getX()));
                }
                xz1 xz1Var7 = this.p2;
                boolean z8 = xz1Var7 != null && xz1Var7.getVisibility() == 0;
                if (z8 != z4 && (xz1Var = this.p2) != null) {
                    xz1Var.setVisibility(0);
                    if (z8) {
                        this.p2.setAlpha(0.0f);
                        this.p2.setScaleX(0.1f);
                        this.p2.setScaleY(0.1f);
                    } else if (!z8) {
                        this.p2.setAlpha(1.0f);
                        this.p2.setScaleX(1.0f);
                        this.p2.setScaleY(1.0f);
                    }
                    cn.W3(this.p2, z8, 0.1f, true, 1.0f, true, new qy1(this, b));
                }
            }
            xz1 xz1Var8 = this.p2;
            if (xz1Var8 != null && xz1Var8.getVisibility() == 0) {
                w02 w02Var2 = this.I0;
            }
            b2 = this.t7;
            G2(b2);
        }
    }

    public final AnimatorSet B() {
        AnimatorSet animatorSet = new AnimatorSet();
        z8c z8cVar = this.h2;
        animatorSet.playTogether(ObjectAnimator.ofFloat(z8cVar, (Property<z8c, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(z8cVar, (Property<z8c, Float>) View.SCALE_Y, 1.0f));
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
    public final void B0(Canvas canvas, h02 h02Var) {
        float f;
        Bitmap bitmap;
        Paint paint;
        long j = this.a2;
        if (j <= 0) {
            j = h02Var.getVideoLength();
        }
        if (j <= 0 || h02Var.getWidth() == 0) {
            return;
        }
        long e = dg9.e((long) (Math.max(0.0f, h02Var.getRightProgress() - h02Var.getLeftProgress()) * j), 1000.0f, 1);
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
        float width = h02Var.getWidth() - cn.M(24.0f);
        float leftProgress = (h02Var.getLeftProgress() * width) + cn.M(12.0f);
        float rightProgress = (h02Var.getRightProgress() * width) + cn.M(12.0f);
        float f2 = (leftProgress + rightProgress) / 2.0f;
        float height = h02Var.getHeight() / 2.0f;
        if (rightProgress - leftProgress >= cn.M(16.0f) + O) {
            RectF rectF = cn.P;
            float f3 = O / 2.0f;
            float f4 = O2 / 2.0f;
            rectF.set(f2 - f3, height - f4, f2 + f3, height + f4);
            canvas.save();
            this.C7.rewind();
            this.C7.addRoundRect(rectF, f4, f4, Path.Direction.CW);
            canvas.clipPath(this.C7);
            ArrayList arrayList = h02Var.w;
            RectF rectF2 = h02Var.j0;
            boolean z = h02Var.S;
            RectF rectF3 = this.D7;
            if (z && !arrayList.isEmpty() && h02Var.getMeasuredWidth() != 0) {
                h02Var.g(rectF2);
                if (h02Var.h0 != null) {
                    f = 2.0f;
                } else {
                    f = 2.0f;
                }
                int max = Math.max(8, (int) (rectF2.width() / 8.0f));
                int max2 = Math.max(4, (int) (rectF2.height() / 8.0f));
                try {
                    Bitmap bitmap2 = h02Var.h0;
                    if (bitmap2 == null || bitmap2.getWidth() != max || h02Var.h0.getHeight() != max2) {
                        Bitmap bitmap3 = h02Var.h0;
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                        }
                        h02Var.h0 = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                    }
                    h02Var.h0.eraseColor(0);
                    Canvas canvas2 = new Canvas(h02Var.h0);
                    canvas2.scale(max / rectF2.width(), max2 / rectF2.height());
                    canvas2.translate(-rectF2.left, -rectF2.top);
                    h02Var.b(canvas2, (int) rectF2.top, new Paint(2));
                    Utilities.stackBlurBitmap(h02Var.h0, 3);
                    h02Var.i0 = arrayList.size();
                    rectF3.set(rectF2);
                    bitmap = h02Var.h0;
                } catch (Throwable th) {
                    tk4.g(th, true);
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
        di6 di6Var;
        int K0;
        View m;
        u02 u02Var = this.q0;
        if (u02Var != null) {
            int childCount = u02Var.c.getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.q0.c.getChildAt(i2);
                if (i2 < 4) {
                    i += childAt.getMeasuredHeight();
                }
            }
            i6b i6bVar = this.e2;
            if (i > 0) {
                d = y50.d(childCount > 4 ? 12.0f : 0.0f, (i6bVar.getMeasuredHeight() - i) - cn.M(8.0f), 0);
            } else {
                d = this.r0.c.size() > 4 ? y50.d(162.8f, i6bVar.getMeasuredHeight(), 0) : y50.d((Math.max(1, Math.min(4, this.r0.c.size())) * 36) + 8, i6bVar.getMeasuredHeight(), 0);
            }
            if (this.q0.c.getPaddingTop() != d) {
                this.q0.c.setTopGlowOffset(d);
                if (this.T8 == -1 && this.q0.getVisibility() == 0 && this.q0.c.getLayoutManager() != null && (K0 = (di6Var = (di6) this.q0.c.getLayoutManager()).K0()) >= 0 && (m = di6Var.m(K0)) != null) {
                    this.T8 = K0;
                    this.U8 = m.getTop() - this.q0.c.getPaddingTop();
                }
                this.q0.c.setPadding(0, d, 0, cn.M(8.0f));
            }
        }
    }

    public final boolean C() {
        ds0 ds0Var = this.p0;
        return ds0Var != null && ds0Var.w;
    }

    public final void C0(boolean z) {
        xz1 xz1Var = this.j2;
        if (xz1Var != null) {
            xz1Var.invalidate();
        }
        z8c z8cVar = this.h2;
        if (z8cVar == null || this.Q2 || this.x3 || r3() || this.T3 != null) {
            return;
        }
        w02 w02Var = this.I0;
        if (w02Var == null || w02Var.length() <= 0) {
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
            ofFloat.addUpdateListener(new qy1(this, (byte) 18));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(z8cVar, this.R4, 1.0f), ofFloat, B());
            if (xz1Var != null) {
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                if (z || xz1Var.getAlpha() < 0.05f) {
                    this.n2 = 0.0f;
                    xz1Var.setAlpha(0.0f);
                    xz1Var.setScaleX(0.88f);
                    xz1Var.setScaleY(0.88f);
                }
                this.n2 = 1.0f;
                animatorSet.playTogether(ObjectAnimator.ofFloat(xz1Var, (Property<xz1, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(xz1Var, (Property<xz1, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(xz1Var, (Property<xz1, Float>) View.SCALE_Y, 1.0f));
            }
            animatorSet.setDuration(220L);
            animatorSet.setInterpolator(m93.h);
            animatorSet.start();
        }
    }

    public final void C1(ws5 ws5Var) {
        float f;
        e02 e02Var = this.N0;
        if (e02Var == null || getWidth() == 0) {
            return;
        }
        w02 w02Var = this.I0;
        Editable text = w02Var != null ? w02Var.getText() : null;
        if (text == null || TextUtils.isEmpty(text.toString().trim())) {
            if (ws5Var.c0) {
                ws5Var.f(true);
                return;
            }
            return;
        }
        getLocationInWindow(this.K6);
        boolean z = e02Var.getParent() instanceof View;
        int[] iArr = this.L6;
        if (z) {
            ((View) e02Var.getParent()).getLocationInWindow(iArr);
            iArr[0] = e02Var.getLeft() + iArr[0];
            iArr[1] = e02Var.getTop() + iArr[1];
        } else {
            e02Var.getLocationInWindow(iArr);
        }
        float width = e02Var.getWidth() / 2.0f;
        RectF rectF = this.M6;
        e02Var.d(rectF);
        if (rectF.width() > 0.0f) {
            float f2 = rectF.top;
            float centerX = rectF.centerX();
            f = f2;
            width = centerX;
        } else {
            f = 0.0f;
        }
        RectF rectF2 = e02Var.B0;
        if (rectF2 != null && rectF2.width() > 0.0f && Math.abs(rectF2.width() - rectF2.height()) < 1.0f) {
            width = rectF2.centerX();
        }
        float f3 = (iArr[0] - r1[0]) + width;
        float M = ((iArr[1] - r1[1]) + f) - cn.M(5.0f);
        int max = Math.max(0, Math.min(cn.M(8.0f), (int) Math.floor((getWidth() - f3) - cn.M(28.0f))));
        if (ws5Var.getPaddingRight() != max) {
            ws5Var.setPadding(cn.M(8.0f), 0, max, 0);
        }
        ws5Var.q(1.0f, -((getWidth() - max) - f3));
        float M2 = M - cn.M(200.0f);
        if (Math.abs(ws5Var.getTranslationY() - M2) > 0.5f) {
            ws5Var.setTranslationY(M2);
        }
    }

    public final void C2(boolean z) {
        if (this.p9 != 1 && this.I3 > 0) {
            Y();
        }
        ds0 ds0Var = this.p0;
        if (ds0Var != null) {
            ds0Var.setWebView(N0());
        }
        A2(z);
    }

    public final boolean D() {
        v12 E = E();
        return (TextUtils.equals(E.a, this.U2.a) && x57.N(this.U2.b, E.b)) ? false : true;
    }

    public final j12 D0(fi7 fi7Var, boolean z) {
        j12 j12Var = new j12(fi7Var.K1, fi7Var.k, true, true);
        if (z) {
            w02 w02Var = this.I0;
            CharSequence[] charSequenceArr = {w02Var == null ? "" : w02Var.getTextToUse()};
            ArrayList Z = x57.e0(this.U).Z(charSequenceArr, true, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceArr[0].toString());
            fi7.b(spannableStringBuilder, Z, true, true, false, true, 0);
            j12Var.z = fi7.O5(u24.m(spannableStringBuilder, l8c.i2.getFontMetricsInt(), false, null, 0), Z, l8c.i2.getFontMetricsInt(), false);
        }
        return j12Var;
    }

    public final void D1() {
        z8c z8cVar = this.h2;
        if (z8cVar != null) {
            boolean z = this.I < 0.05f || z8cVar.getVisibility() != 0 || z8cVar.getAlpha() < 0.05f;
            if (z && this.I >= 0.05f) {
                this.I = 0.0f;
                z2();
            }
            if (z && this.y > cn.M(8.0f)) {
                this.y = cn.M(8.0f);
                z2();
            }
            if (z) {
                z8cVar.setPivotX(z8cVar.getWidth());
                z8cVar.setPivotY(z8cVar.getHeight() / 2.0f);
                z8cVar.setScaleX(0.88f);
                z8cVar.setScaleY(0.88f);
            }
        }
    }

    public final void D2() {
        w02 w02Var = this.I0;
        boolean z = false;
        j2((w02Var == null || w02Var.getLineCount() <= 2 || this.I0.getText() == null || TextUtils.isEmpty(this.I0.getText().toString().trim())) ? false : true);
        w02 w02Var2 = this.I0;
        if (w02Var2 != null && w02Var2.getLineCount() > 2 && this.I0.getText() != null && !TextUtils.isEmpty(this.I0.getText().toString().trim())) {
            z = true;
        }
        q2(z);
    }

    public final v12 E() {
        w02 w02Var = this.I0;
        CharSequence[] charSequenceArr = {cn.q1(w02Var == null ? "" : w02Var.getTextToUse())};
        ArrayList Z = x57.e0(this.U).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        int size = Z.size();
        for (int i = 0; i < size; i++) {
            TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) Z.get(i);
            if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                messageEntity.length = charSequence.length() - messageEntity.offset;
            }
        }
        v12 v12Var = new v12();
        v12Var.a = charSequence.toString();
        v12Var.b = Z;
        return v12Var;
    }

    public final void E0() {
        if (this.B6 != null || this.I0 == null) {
            return;
        }
        lu3 lu3Var = new lu3(this.I0);
        this.B6 = lu3Var;
        lu3Var.C = true;
        lu3Var.D = true;
        lu3Var.F = 0.0f;
        lu3Var.E = cn.M(5.0f);
        ee2 I0 = I0();
        if (I0 != null) {
            if (this.N6 == null) {
                this.N6 = new yt3();
            }
            if (I0.n == null) {
                I0.n = new g31((Object) this, (Object) I0, (byte) 20);
            }
        }
        int max = Math.max(this.I0.getWidth(), cn.q.x);
        lu3 lu3Var2 = this.B6;
        int M = cn.M(160.0f);
        lu3Var2.getClass();
        bfb bfbVar = lu3Var2.c;
        if (max <= 0 || M <= 0) {
            return;
        }
        int M2 = (cn.M(4.0f) + max) * M;
        int[] iArr = lu3Var2.G;
        if (iArr == null || iArr.length < M2) {
            try {
                lu3Var2.G = new int[M2];
            } catch (Throwable unused) {
            }
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(cn.M(24.0f), cn.M(12.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-16777216);
            int i = lu3Var2.w;
            int i2 = lu3Var2.x;
            lu3Var2.w = 0;
            lu3Var2.x = createBitmap.getHeight();
            int f = lu3Var2.f(64, createBitmap, true);
            for (int i3 = 0; i3 < f; i3++) {
                float[] fArr = lu3Var2.i;
                int i4 = i3 * 3;
                bfbVar.h(fArr[i4], fArr[i4 + 1], 1.0f, -1.0f, 0.05f, 0.0f);
            }
            bfbVar.b(canvas, 1.0f);
            bfbVar.a();
            lu3Var2.k = 0;
            lu3Var2.w = i;
            lu3Var2.x = i2;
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
                u24.m(spannableStringBuilder, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
            }
            this.I0.setText(spannableStringBuilder);
            this.I0.setSelection(i + charSequence.length());
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void E2() {
        float f = (1.0f - this.D1) * this.B1;
        float V1 = f > 0.0f ? cn.V1(1.0f, 0.6f, f) : 1.0f;
        float f2 = this.r * this.h * V1;
        vz1 vz1Var = this.U0;
        vz1Var.setScaleX(f2);
        vz1Var.setScaleY(this.r * this.h * V1);
        vz1Var.setAlpha((1.0f - f) * this.s * this.n);
    }

    public final float F(boolean z) {
        float f;
        float f2;
        fp0 fp0Var = this.g9;
        ig4 ig4Var = this.f9;
        if (z) {
            f = ig4Var.h ? ig4Var.g : ig4Var.f;
            f2 = fp0Var.f ? 1.0f : 0.0f;
        } else {
            f = ig4Var.f;
            f2 = fp0Var.e;
        }
        return ((this.y2 != null ? r2.getMeasuredHeight() : 0) * f2) + f;
    }

    public final ut3 F0() {
        ut3 ut3Var = this.m1;
        if (ut3Var != null) {
            return ut3Var;
        }
        ut3 ut3Var2 = new ut3(getContext(), new e(this));
        this.m1 = ut3Var2;
        return ut3Var2;
    }

    public final void F1() {
        g2(false, true, false, true);
        o2(0, 0, false, true);
        if (getEditField() != null && !TextUtils.isEmpty(getEditField().getText())) {
            getEditField().setText("");
        }
        this.x3 = false;
        c02 c02Var = this.f1;
        if (c02Var != null) {
            c02Var.setVisibility(0);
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
        fi7 fi7Var;
        TLRPC.ReplyMarkup replyMarkup;
        TLRPC.ReplyMarkup replyMarkup2;
        w02 w02Var = this.I0;
        if (w02Var != null) {
            CharSequence charSequence = this.e;
            boolean z4 = false;
            if (charSequence != null) {
                w02Var.s(charSequence, z);
                w02 w02Var2 = this.I0;
                String str3 = this.f;
                l04 l04Var = w02Var2.y0;
                if (l04Var != null) {
                    if (!xo6.a0 && z) {
                        z4 = true;
                    }
                    l04Var.t(str3, z4, true);
                    return;
                }
                return;
            }
            if (!this.D0 && !Y0()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" d ".concat(xo6.M0(2131746782, "PlainTextRestrictedHint")));
                spannableStringBuilder.setSpan(new pr2(R.drawable.msg_mini_lock3, 0), 1, 2, 0);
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
            yx1 yx1Var = this.H3;
            boolean z5 = yx1Var != null && yx1Var.k4 == 8 && yx1Var.m4;
            long P1 = yx1Var != null ? yx1Var.getMessagesController().P1(yx1Var.a()) : 0L;
            if (P1 > 0) {
                P1 *= getMessagesCount();
            }
            int i2 = yx1Var != null ? yx1Var.k4 : -1;
            if (i2 == 9) {
                this.I0.setHintText(xo6.M0(2131742238, null));
                return;
            }
            if (i2 == 5) {
                if ("hello".equalsIgnoreCase(yx1Var.j4)) {
                    this.I0.setHintText(xo6.M0(2131752710, null));
                    return;
                }
                boolean equalsIgnoreCase = "away".equalsIgnoreCase(yx1Var.j4);
                w02 w02Var3 = this.I0;
                if (equalsIgnoreCase) {
                    w02Var3.setHintText(xo6.M0(2131752779, null));
                    return;
                } else {
                    w02Var3.setHintText(xo6.M0(2131752615, null));
                    return;
                }
            }
            pr2[] pr2VarArr = this.r7;
            if (z5) {
                this.I0.setHintText(P1 > 0 ? djb.b1(xo6.a0(null, null, 2131743849, xo6.E((int) P1, ','), pr2VarArr)) : xo6.a0(null, null, 2131743850, new Object[0]));
                pr2 pr2Var = pr2VarArr[0];
                if (pr2Var != null) {
                    pr2Var.K = 0.9f;
                    return;
                }
                return;
            }
            if (this.T2 != null) {
                this.I0.setHintText(xo6.M0(2131752649, null));
                return;
            }
            fi7 fi7Var2 = this.L3;
            if (fi7Var2 != null && (replyMarkup2 = fi7Var2.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup2.placeholder)) {
                this.I0.s(this.L3.k.reply_markup.placeholder, z);
                return;
            }
            if (this.R2 != null) {
                this.I0.setHintText(this.S2 ? xo6.M0(2131752504, null) : xo6.M0(2131743374, null));
                return;
            }
            if (P1 > 0) {
                this.I0.setHintText(djb.h1(false, xo6.a0(null, null, 2131743372, xo6.E((int) P1, ',')), pr2VarArr));
                pr2 pr2Var2 = pr2VarArr[0];
                if (pr2Var2 != null) {
                    pr2Var2.K = 0.9f;
                    return;
                }
                return;
            }
            if (this.b1 && (fi7Var = this.e3) != null && (replyMarkup = fi7Var.k.reply_markup) != null && !TextUtils.isEmpty(replyMarkup.placeholder)) {
                this.I0.s(this.e3.k.reply_markup.placeholder, z);
                return;
            }
            if (yx1Var != null && yx1Var.Z7()) {
                fi7 fi7Var3 = this.M3;
                if (fi7Var3 != null && (tL_forumTopic = fi7Var3.j1) != null && (str2 = tL_forumTopic.title) != null) {
                    this.I0.s(xo6.a0(null, null, 2131743371, str2), z);
                    return;
                }
                TLRPC.TL_forumTopic g = pq7.v1(this.U).m4.g(yx1Var.e.id, 1L);
                if (g == null || (str = g.title) == null) {
                    this.I0.s(xo6.M0(2131743374, null), z);
                    return;
                } else {
                    this.I0.s(xo6.a0(null, null, 2131743371, str), z);
                    return;
                }
            }
            if (km3.y(this.I3)) {
                TLRPC.Chat N0 = pq7.v1(this.V.a).N0(Long.valueOf(-this.I3));
                TLRPC.ChatFull O0 = pq7.v1(this.V.a).O0(-this.I3);
                z3 = hh2.V(N0);
                z2 = !z3 && hh2.M(N0, O0, false) == (-this.I3);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z2) {
                this.I0.setHintText(xo6.M0(2131745191, "SendAnonymously"));
                return;
            }
            TLRPC.User a2 = pq7.v1(this.V.a).a2(Long.valueOf(this.I3));
            if (a2 != null && a2.bot_forum_view && !a2.bot_forum_can_manage_topics && yx1Var != null && !yx1Var.B4) {
                this.I0.setHintText(xo6.M0(2131745186, null));
                return;
            }
            if (yx1Var != null && yx1Var.q8() && !yx1Var.B4) {
                boolean z6 = yx1Var.q4 != null && yx1Var.z4;
                w02 w02Var4 = this.I0;
                if (z6) {
                    w02Var4.setHintText(xo6.M0(2131751928, null));
                    return;
                } else {
                    w02Var4.setHintText(xo6.M0(2131745822, "Reply"));
                    return;
                }
            }
            if (!z3) {
                this.I0.setHintText(xo6.M0(2131743374, null));
                return;
            }
            boolean z7 = this.Y2;
            w02 w02Var5 = this.I0;
            if (z7) {
                w02Var5.s(xo6.M0(2131752216, "ChannelSilentBroadcast"), z);
            } else {
                w02Var5.s(xo6.M0(2131752383, "ChannelBroadcast"), z);
            }
        }
    }

    public final boolean G() {
        w02 w02Var;
        Editable text;
        yx1 yx1Var = this.H3;
        if (yx1Var == null || yx1Var.B() || this.n6) {
            return false;
        }
        ut3 ut3Var = this.m1;
        if (ut3Var == null || !ut3Var.q()) {
            return this.v2 ? this.w2 != null : (this.T3 != null || (w02Var = this.I0) == null || (text = w02Var.getText()) == null || TextUtils.isEmpty(text.toString().trim())) ? false : true;
        }
        return false;
    }

    public final ebd G0() {
        ebd ebdVar = this.u1;
        if (ebdVar != null) {
            return ebdVar;
        }
        ebd ebdVar2 = new ebd(getContext(), new c(this));
        this.u1 = ebdVar2;
        return ebdVar2;
    }

    public final void G1() {
        if (this.M1 || this.V1 != null) {
            cn.r(this.Z1);
            ValueAnimator valueAnimator = this.Y1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Y1 = null;
            }
            nbd nbdVar = this.V1;
            if (nbdVar != null) {
                if (nbdVar.c.hasFocus()) {
                    cn.x1(this.V1.c);
                    this.V1.c.clearFocus();
                }
                this.V1.setCollapsing(true);
            }
            this.W1 = false;
            this.d6 = false;
            b2(false);
            x(0.0f);
            pn9 pn9Var = this.l1;
            if (pn9Var != null) {
                pn9Var.setVisibility(8);
            }
            yj9 yj9Var = this.k1;
            if (yj9Var != null) {
                yj9Var.setVisibility(0);
            }
            l lVar = this.G2;
            if (lVar != null) {
                this.f6 = 0.0f;
                lVar.setTranslationY(this.g6 + this.l9);
            }
            e02 e02Var = this.N0;
            if (e02Var != null) {
                cn.r(this.e6);
                e02Var.setIconDimmed(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G2(int i) {
        ImageView imageView;
        f02 f02Var;
        int M;
        f02 f02Var2;
        xz1 xz1Var;
        ut3 ut3Var;
        int M2;
        a aVar;
        this.t7 = i;
        if (this.I0 != null) {
            fi7 fi7Var = this.R2;
            if (fi7Var == null || fi7Var.D5()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I0.getLayoutParams();
                int i2 = layoutParams.rightMargin;
                boolean z = this.n6;
                e02 e02Var = this.N0;
                if (z && this.o9) {
                    layoutParams.rightMargin = Math.max(0, e02Var.l() - cn.M(44.0f)) + cn.M(this.p5 ? 50.0f : 2.0f);
                } else if ((i == 1 || i == 2) && !(this.o1 && (ut3Var = this.m1) != null && ut3Var.r())) {
                    xz1 xz1Var2 = this.p2;
                    if (xz1Var2 == null || xz1Var2.getVisibility() != 0 || (f02Var2 = this.B2) == null || f02Var2.getVisibility() != 0 || (xz1Var = this.j2) == null || xz1Var.getVisibility() != 0) {
                        xz1 xz1Var3 = this.p2;
                        if ((xz1Var3 == null || xz1Var3.getVisibility() != 0) && (((imageView = this.A2) == null || imageView.getVisibility() != 0) && ((f02Var = this.B2) == null || f02Var.getTag() == null))) {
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
                    f02 f02Var3 = this.B2;
                    if (f02Var3 == null || f02Var3.getTag() == null) {
                        layoutParams.rightMargin = cn.M(2.0f);
                    } else {
                        layoutParams.rightMargin = cn.M(50.0f);
                    }
                }
                if (l0() && this.x3) {
                    w02 w02Var = this.I0;
                    View view = w02Var == null ? null : (View) w02Var.getParent();
                    if (view == null || view.getWidth() == 0 || (aVar = this.d1) == null || aVar.getWidth() == 0) {
                        M2 = cn.M(28.0f);
                    } else {
                        tz1 tz1Var = this.s2;
                        if (tz1Var != null && tz1Var.getWidth() > 0 && view.getParent() == tz1Var.getParent() && aVar.getParent() == tz1Var) {
                            M2 = Math.max(cn.M(2.0f), Math.round((view.getWidth() + view.getLeft()) - ((((aVar.getWidth() / 2.0f) + (aVar.getLeft() + tz1Var.getLeft())) - cn.O(41.0f)) - cn.M(8.0f))));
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
                    layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, e02Var.l() - cn.M(44.0f)));
                    e02 e02Var2 = this.x2;
                    if (e02Var2 != null && e02Var2.getVisibility() == 0) {
                        layoutParams.rightMargin = Math.max(layoutParams.rightMargin, Math.max(0, this.x2.l() - cn.M(44.0f)));
                    }
                }
                if (i2 != layoutParams.rightMargin) {
                    this.I0.setLayoutParams(layoutParams);
                }
                tz1 tz1Var2 = this.i1;
                if (tz1Var2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) tz1Var2.getLayoutParams();
                    layoutParams2.rightMargin = this.R2 == null ? y50.d(44.0f, e02Var.l(), 0) : 0;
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
        O2(true);
    }

    public final void H1() {
        if (this.G7 && this.H7) {
            k3();
            this.x8 = SystemClock.uptimeMillis();
        }
        g3(true);
        pn9 pn9Var = this.l1;
        if (pn9Var != null) {
            pn9Var.setPlaying(false);
        }
        if (this.W3 != null) {
            this.R3.w1(2, 0, this.S ? Integer.MAX_VALUE : 0, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            fi7 fi7Var = MediaController.x().y0;
            if (fi7Var != null && fi7Var == this.V3) {
                MediaController.x().l(true, true, false, false);
            }
        }
        if (this.U3 != null) {
            if (g41.a) {
                dg9.s(this.U3, new StringBuilder("delete file "));
            }
            new File(this.U3).delete();
        }
        MediaController.x().i(true);
        x57 e0 = x57.e0(this.U);
        long j = this.I3;
        yx1 yx1Var = this.H3;
        e0.F1(j, (yx1Var == null || !yx1Var.B4) ? 0L : yx1Var.c(), null);
        MediaController.x().A0(0, 0, false, false);
        this.a2 = 0L;
        S0(false);
        R(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a5, code lost:
    
        if (pq7.v1(r14.U).d4.getBoolean("show_gift_for_" + r14.H3.a(), true) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00db, code lost:
    
        if (pq7.v1(r14.U).d4.getBoolean(java.util.Calendar.getInstance().get(1) + "show_gift_for_" + r14.H3.a(), true) == false) goto L37;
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
        h8c h8cVar;
        ws5 ws5Var;
        TLRPC.UserFull userFull = getParentFragment() == null ? null : getParentFragment().y8;
        TLRPC.UserFull b2 = pq7.v1(this.U).b2(hwc.h(this.U).e());
        TLRPC.User j = getParentFragment() == null ? null : getParentFragment().j();
        byte b = 1;
        if (!pq7.v1(this.U).S3() && getParentFragment() != null && j != null) {
            boolean z3 = g41.a;
            if ((!uwc.D(j) || (b2 != null && b2.display_gifts_button)) && !uwc.v(j) && !pq7.N2(j) && userFull != null) {
                if (!j.premium && pq7.v1(this.U).r4.R0.f && pq7.v1(this.U).r4.Q0.f) {
                }
                if (km0.e(userFull.birthday)) {
                }
                if (!userFull.display_gifts_button) {
                    if (b2 != null) {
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
                yx1 yx1Var = this.H3;
                if (yx1Var != null && yx1Var.k4 == 0) {
                    z2 = true;
                    if (!z2 && (ws5Var = this.P) != null) {
                        ws5Var.f(true);
                    }
                    if (z2 && this.C2 == null) {
                        return;
                    }
                    h8cVar = this.N4;
                    if (this.C2 == null && this.H3 != null) {
                        xz1 xz1Var = new xz1(this, getContext(), b);
                        this.C2 = xz1Var;
                        xz1Var.setImageResource(R.drawable.msg_input_gift);
                        n9c.s(this.C2, l8c.Fl, h8cVar, PorterDuff.Mode.MULTIPLY);
                        this.C2.setVisibility(8);
                        this.C2.setContentDescription(xo6.M0(2131749366, null));
                        this.C2.setScaleType(ImageView.ScaleType.CENTER);
                        xz1 xz1Var2 = this.C2;
                        int i = l8c.c6;
                        n9c.R(xz1Var2, l8c.d0(M0(i), 1, -1), null, n9c.M(i), h8cVar);
                        this.h2.addView(this.C2, 0, mgf.e(44, 44, 21));
                        this.C2.setOnClickListener(new uy1(this, (byte) 20));
                    }
                    cn.W3(this.C2, z2, 1.0f, true, 1.0f, z, new qy1(this, (byte) 13));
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
            ws5Var.f(true);
        }
        if (z2) {
        }
        h8cVar = this.N4;
        if (this.C2 == null) {
            xz1 xz1Var3 = new xz1(this, getContext(), b);
            this.C2 = xz1Var3;
            xz1Var3.setImageResource(R.drawable.msg_input_gift);
            n9c.s(this.C2, l8c.Fl, h8cVar, PorterDuff.Mode.MULTIPLY);
            this.C2.setVisibility(8);
            this.C2.setContentDescription(xo6.M0(2131749366, null));
            this.C2.setScaleType(ImageView.ScaleType.CENTER);
            xz1 xz1Var22 = this.C2;
            int i2 = l8c.c6;
            n9c.R(xz1Var22, l8c.d0(M0(i2), 1, -1), null, n9c.M(i2), h8cVar);
            this.h2.addView(this.C2, 0, mgf.e(44, 44, 21));
            this.C2.setOnClickListener(new uy1(this, (byte) 20));
        }
        cn.W3(this.C2, z2, 1.0f, true, 1.0f, z, new qy1(this, (byte) 13));
        if (z2) {
        }
    }

    public final void I() {
        if (this.W2 && this.g1) {
            this.R3.w1(5, 0, this.S ? Integer.MAX_VALUE : 0, this.G8, 0L, true);
            this.G8 = 0L;
            this.N0.setEffect(0L);
        } else {
            this.R3.v0(0);
            MediaController.x().A0(0, 0, false, false);
        }
        this.x3 = false;
        K2(2, true);
    }

    public final ee2 I0() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ee2) {
                return (ee2) parent;
            }
        }
        return null;
    }

    public final void I1(TL_iv.RichMessage richMessage) {
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            x57.e0(this.U).V1(yx1Var.a(), yx1Var.T5(yx1Var.J5), "", null, null, null, null, 0L, false, false, richMessage);
        }
        setRichDraftPreview(richMessage);
    }

    public final void I2() {
        w02 w02Var = this.I0;
        if (w02Var != null) {
            w02Var.setTranslationX(this.L + this.K);
        }
    }

    public final void J() {
        xz1 xz1Var;
        yx1 yx1Var;
        if (this.P != null || (xz1Var = this.C2) == null || xz1Var.getRight() == 0 || (yx1Var = this.H3) == null || !km0.d(yx1Var.y8)) {
            return;
        }
        if (pq7.v1(this.U).d4.getBoolean(Calendar.getInstance().get(1) + "bdayhint_" + yx1Var.a(), true)) {
            pq7.v1(this.U).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + yx1Var.a(), false).apply();
            ws5 ws5Var = new ws5(getContext(), 3);
            this.P = ws5Var;
            ws5Var.s(13.0f);
            setHintGlass(this.P);
            this.P.r(true);
            N1();
            this.P.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
            this.P.q(1.0f, -((getWidth() - cn.M(12.0f)) - ((this.C2.getMeasuredWidth() / 2.0f) + (this.C2.getX() + (this.h2.getX() + this.q2.getX())))));
            addView(this.P, mgf.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
            ws5 ws5Var2 = this.P;
            ws5Var2.u0 = new my1(this, (byte) 0);
            ws5Var2.d = 8000L;
            ws5Var2.y();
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
        u24.m(spannableStringBuilder2, this.I0.getPaint().getFontMetricsInt(), false, null, 0);
        co[] coVarArr = (co[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), co.class);
        if (coVarArr != null) {
            for (co coVar : coVarArr) {
                coVar.applyFontMetrics(this.I0.getPaint().getFontMetricsInt(), rn.f());
            }
        }
        lj9.c(spannableStringBuilder2);
        V();
        setFieldText(spannableStringBuilder2);
        L1(z, i, i2, 0L, true);
    }

    public final void J2(TLRPC.Chat chat, TLRPC.UserFull userFull) {
        q12 q12Var;
        this.E0 = false;
        boolean z = true;
        this.b = true;
        this.D0 = true;
        this.B0 = true;
        this.C0 = true;
        if (chat != null) {
            this.e1 = (hh2.v(chat) || (hh2.s(chat) && this.W2)) ? false : true;
            this.b = hh2.t(chat);
            boolean q = hh2.q(chat);
            this.D0 = q;
            boolean z2 = (this.b || q) ? false : true;
            this.E0 = z2;
            this.n = z2 ? 0.5f : 1.0f;
            E2();
            if (!this.E0 && (q12Var = this.Y0) != null) {
                q12Var.J(-this.I3, !this.D0, !this.b);
            }
            this.B0 = hh2.s(chat);
            this.C0 = hh2.v(chat);
        } else if (userFull != null) {
            this.e1 = userFull.voice_messages_forbidden;
            this.O = userFull;
        }
        if (chat != null || userFull != null) {
            this.q1 = this.e1;
            this.n1 = chat != null ? !hh2.v(chat) : userFull.voice_messages_forbidden;
            this.r1 = chat != null && hh2.s(chat) && this.W2;
        }
        boolean z3 = this.n1 && this.D0 && !this.o9 && j7f.a(getContext());
        this.o1 = z3;
        this.e1 = this.q1 && !z3;
        n0();
        if (this.n1 && !this.p1) {
            this.p1 = true;
            DictationAsr.p(this.t1);
            if (!ju3.h()) {
                ju3.k();
            }
        }
        float f = this.e1 ? 0.5f : 1.0f;
        a aVar = this.d1;
        aVar.setAlpha(f);
        aVar.invalidate();
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.e1 ? M0(l8c.Fl) : -1, PorterDuff.Mode.SRC_IN);
        c02 c02Var = this.f1;
        c02Var.setColorFilter(porterDuffColorFilter);
        c02Var.invalidate();
        F2(false);
        boolean z4 = this.g1;
        if (!this.B0 && z4) {
            z4 = false;
        }
        if (this.o1 && this.r1) {
            z4 = pq7.f1().getBoolean("currentModeVideo", false);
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
        f22 f22Var = this.d2;
        if (f22Var != null) {
            f22Var.e(l0());
        }
        c02Var.invalidate();
    }

    public final void K() {
        w02 w02Var = this.I0;
        boolean z = ((w02Var != null && !TextUtils.isEmpty(w02Var.getText())) || this.r3 || this.c4 || Z0()) ? false : true;
        if (z) {
            Y();
        }
        ds0 ds0Var = this.p0;
        if (ds0Var != null) {
            boolean z2 = ds0Var.f;
            if (z2 != z) {
                ds0Var.f = z;
                ds0Var.requestLayout();
                ds0Var.invalidate();
            }
            if (z2 != this.p0.f) {
                vz1 vz1Var = this.U0;
                Float valueOf = Float.valueOf(vz1Var.getX());
                HashMap hashMap = this.F0;
                hashMap.put(vz1Var, valueOf);
                w02 w02Var2 = this.I0;
                if (w02Var2 != null) {
                    hashMap.put(w02Var2, Float.valueOf(w02Var2.getX()));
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
        ut3 ut3Var = this.m1;
        byte b2 = 0;
        if (ut3Var != null && ut3Var.r == 4) {
            return false;
        }
        boolean z = this.E6;
        yx1 yx1Var = this.H3;
        if (!z) {
            if (this.D6) {
                return true;
            }
            if (this.I0 != null && this.R2 == null && !this.v2 && !d() && ((yx1Var == null || !yx1Var.B()) && (b = sd.b(this.U, n())) != null)) {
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
                    ej2 ej2Var = new ej2((Object) this, (Object) obj, (byte) 9);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    CharSequence[] charSequenceArr = {spannableStringBuilder};
                    tL_textWithEntities.entities = x57.e0(i).Z(charSequenceArr, true, true);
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
                    this.C6 = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_messages_composeMessageWithAI, new oc(b2), new c(ej2Var, (byte) 8));
                    return true;
                }
            }
        }
        boolean z2 = this.v2;
        h8c h8cVar = this.N4;
        if (z2 && !hwc.h(this.U).p()) {
            ly9.z0(h8cVar, getContext(), new iz1(this, (byte) 18), new iz1(this, (byte) 19));
            return true;
        }
        if (!d()) {
            return L1(true, 0, 0, 0L, true);
        }
        el.I(this.G3, yx1Var.a(), new i02(this, (byte) 3), h8cVar);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102, types: [android.view.View, b6] */
    /* JADX WARN: Type inference failed for: r0v103, types: [android.view.View, org.telegram.ui.Components.ChatActivityEnterView$RecordCircle] */
    /* JADX WARN: Type inference failed for: r0v104, types: [android.view.View, org.telegram.ui.Components.l] */
    /* JADX WARN: Type inference failed for: r0v116, types: [org.telegram.ui.Components.ChatActivityEnterView$RecordCircle] */
    /* JADX WARN: Type inference failed for: r0v144, types: [se1] */
    /* JADX WARN: Type inference failed for: r0v22, types: [b32] */
    /* JADX WARN: Type inference failed for: r0v96, types: [p94, q12] */
    /* JADX WARN: Type inference failed for: r0v99, types: [a22] */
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
    /* JADX WARN: Type inference failed for: r3v28, types: [b32] */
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
        j22 j22Var;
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
        m22 m22Var = m22.a;
        m22 m22Var2 = m22.b;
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
                x57 e0 = x57.e0(this.U);
                long j2 = this.I3;
                yx1 yx1Var = this.H3;
                e0.i2(j2, (yx1Var == null || !yx1Var.B4) ? 0L : yx1Var.c(), this.S);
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
                tk4.f(e);
            }
            cn.h2(this.G3);
            ?? r02 = this.R3;
            if (r02 != 0) {
                r02.v0(r14);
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
            f22 f22Var = this.d2;
            if (f22Var != null) {
                f22Var.d();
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
            f22 f22Var2 = this.d2;
            if (f22Var2 != null) {
                f22Var2.e(l0());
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
            vz1 vz1Var = this.U0;
            sz1 sz1Var = this.Q4;
            float[] fArr = new float[i4];
            fArr[r14] = 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vz1Var, sz1Var, fArr);
            vz1 vz1Var2 = this.U0;
            sz1 sz1Var2 = this.S4;
            float[] fArr2 = new float[i4];
            fArr2[r14] = 0.0f;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(vz1Var2, sz1Var2, fArr2);
            f22 f22Var3 = this.d2;
            float[] fArr3 = new float[i4];
            fArr3[r14] = 1.0f;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(f22Var3, (Property<f22, Float>) property4, fArr3);
            f22 f22Var4 = this.d2;
            float[] fArr4 = new float[i4];
            fArr4[r14] = 1.0f;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(f22Var4, (Property<f22, Float>) property3, fArr4);
            j22 j22Var2 = this.c1;
            boolean z10 = r14;
            float[] fArr5 = new float[i4];
            fArr5[z10 ? 1 : 0] = 0.0f;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(j22Var2, (Property<j22, Float>) property, fArr5);
            j22 j22Var3 = this.c1;
            float[] fArr6 = new float[i4];
            fArr6[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(j22Var3, (Property<j22, Float>) property2, fArr6);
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
            ds0 ds0Var = this.p0;
            if (ds0Var != null) {
                float[] fArr11 = new float[i4];
                fArr11[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(ds0Var, (Property<ds0, Float>) property4, fArr11);
                ds0 ds0Var2 = this.p0;
                float[] fArr12 = new float[i4];
                fArr12[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(ds0Var2, (Property<ds0, Float>) property3, fArr12);
                ds0 ds0Var3 = this.p0;
                float[] fArr13 = new float[i4];
                fArr13[z10 ? 1 : 0] = f4;
                ObjectAnimator ofFloat13 = ObjectAnimator.ofFloat(ds0Var3, (Property<ds0, Float>) property2, fArr13);
                Animator[] animatorArr6 = new Animator[3];
                animatorArr6[z10 ? 1 : 0] = ofFloat11;
                animatorArr6[i4] = ofFloat12;
                animatorArr6[i2] = ofFloat13;
                animatorSet3.playTogether(animatorArr6);
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            w02 w02Var = this.I0;
            float[] fArr14 = new float[i4];
            fArr14[z10 ? 1 : 0] = l0() ? 1.0f : 0.0f;
            ObjectAnimator ofFloat14 = ObjectAnimator.ofFloat(w02Var, (Property<w02, Float>) property2, fArr14);
            tz1 tz1Var = this.i1;
            float[] fArr15 = new float[i4];
            fArr15[z10 ? 1 : 0] = 1.0f;
            ObjectAnimator ofFloat15 = ObjectAnimator.ofFloat(tz1Var, (Property<tz1, Float>) property2, fArr15);
            Animator[] animatorArr7 = new Animator[i2];
            animatorArr7[z10 ? 1 : 0] = ofFloat14;
            animatorArr7[i4] = ofFloat15;
            animatorSet4.playTogether(animatorArr7);
            if (!l0()) {
                w02 w02Var2 = this.I0;
                sz1 sz1Var3 = this.U4;
                float[] fArr16 = new float[i4];
                fArr16[z10 ? 1 : 0] = cn.M(20.0f);
                ObjectAnimator ofFloat16 = ObjectAnimator.ofFloat(w02Var2, sz1Var3, fArr16);
                Animator[] animatorArr8 = new Animator[i4];
                animatorArr8[z10 ? 1 : 0] = ofFloat16;
                animatorSet4.playTogether(animatorArr8);
            }
            if (r5 != false) {
                pn9 pn9Var = this.l1;
                float[] fArr17 = new float[i4];
                fArr17[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat17 = ObjectAnimator.ofFloat(pn9Var, (Property<pn9, Float>) property2, fArr17);
                Animator[] animatorArr9 = new Animator[i4];
                animatorArr9[z10 ? 1 : 0] = ofFloat17;
                animatorSet4.playTogether(animatorArr9);
                yj9 yj9Var = this.k1;
                float[] fArr18 = new float[i4];
                fArr18[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat18 = ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) property2, fArr18);
                Animator[] animatorArr10 = new Animator[i4];
                animatorArr10[z10 ? 1 : 0] = ofFloat18;
                animatorSet4.playTogether(animatorArr10);
                yj9 yj9Var2 = this.k1;
                float[] fArr19 = new float[i4];
                fArr19[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat19 = ObjectAnimator.ofFloat(yj9Var2, (Property<yj9, Float>) property3, fArr19);
                Animator[] animatorArr11 = new Animator[i4];
                animatorArr11[z10 ? 1 : 0] = ofFloat19;
                animatorSet4.playTogether(animatorArr11);
                yj9 yj9Var3 = this.k1;
                float[] fArr20 = new float[i4];
                fArr20[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat20 = ObjectAnimator.ofFloat(yj9Var3, (Property<yj9, Float>) property4, fArr20);
                Animator[] animatorArr12 = new Animator[i4];
                animatorArr12[z10 ? 1 : 0] = ofFloat20;
                animatorSet4.playTogether(animatorArr12);
                boolean o3 = o3();
                h02 h02Var = this.j1;
                if (o3) {
                    h02Var.animate().cancel();
                    this.j1.animate().alpha(0.0f).setStartDelay(0L).setDuration(90L).setInterpolator(m93.g).start();
                } else {
                    float[] fArr21 = new float[i4];
                    fArr21[z10 ? 1 : 0] = 0.0f;
                    ObjectAnimator ofFloat21 = ObjectAnimator.ofFloat(h02Var, (Property<h02, Float>) property2, fArr21);
                    Animator[] animatorArr13 = new Animator[i4];
                    animatorArr13[z10 ? 1 : 0] = ofFloat21;
                    animatorSet4.playTogether(animatorArr13);
                }
            }
            if (this.B2 != null) {
                ValueAnimator p = p(cn.M(30.0f));
                f02 f02Var = this.B2;
                float[] fArr22 = new float[i4];
                fArr22[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(f02Var, (Property<f02, Float>) property2, fArr22);
                Animator[] animatorArr14 = new Animator[2];
                animatorArr14[z10 ? 1 : 0] = p;
                animatorArr14[i4] = ofFloat22;
                animatorSet4.playTogether(animatorArr14);
            }
            z8c z8cVar = this.h2;
            if (z8cVar != null) {
                sz1 sz1Var4 = this.T4;
                float[] fArr23 = new float[i4];
                fArr23[z10 ? 1 : 0] = cn.M(30.0f);
                ObjectAnimator ofFloat23 = ObjectAnimator.ofFloat(z8cVar, sz1Var4, fArr23);
                z8c z8cVar2 = this.h2;
                sz1 sz1Var5 = this.R4;
                float[] fArr24 = new float[i4];
                fArr24[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat24 = ObjectAnimator.ofFloat(z8cVar2, sz1Var5, fArr24);
                Animator[] animatorArr15 = new Animator[2];
                animatorArr15[z10 ? 1 : 0] = ofFloat23;
                animatorArr15[i4] = ofFloat24;
                animatorSet4.playTogether(animatorArr15);
                ViewPropertyAnimator viewPropertyAnimator = this.i2;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    this.i2 = null;
                }
                xz1 xz1Var = this.j2;
                this.n2 = 0.0f;
                float[] fArr25 = new float[i4];
                fArr25[z10 ? 1 : 0] = 0.0f;
                ObjectAnimator ofFloat25 = ObjectAnimator.ofFloat(xz1Var, (Property<xz1, Float>) property2, fArr25);
                xz1 xz1Var2 = this.j2;
                float[] fArr26 = new float[i4];
                fArr26[z10 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat26 = ObjectAnimator.ofFloat(xz1Var2, (Property<xz1, Float>) property3, fArr26);
                xz1 xz1Var3 = this.j2;
                float[] fArr27 = new float[i4];
                fArr27[z10 ? 1 : 0] = 0.5f;
                ObjectAnimator ofFloat27 = ObjectAnimator.ofFloat(xz1Var3, (Property<xz1, Float>) property4, fArr27);
                Animator[] animatorArr16 = new Animator[3];
                animatorArr16[z10 ? 1 : 0] = ofFloat25;
                animatorArr16[i4] = ofFloat26;
                animatorArr16[2] = ofFloat27;
                animatorSet4.playTogether(animatorArr16);
            }
            b32 b32Var = this.e9;
            if (b32Var != null) {
                b32Var.e(z10 ? 1 : 0, z10, i4);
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
                    tk4.f(e2);
                }
            }
            cn.O3(this.G3);
            this.e4 = false;
            if (!this.o3) {
                this.u7 = i;
                return;
            }
            this.V.b().T4(this.I3, getThreadMessageId());
            this.o3 = false;
            q12 q12Var = this.Y0;
            if (q12Var != null) {
                q12Var.setEnabled(i4);
            }
            AnimatorSet animatorSet7 = this.l3;
            if (animatorSet7 != null) {
                z2 = animatorSet7.isRunning();
                c02 c02Var = this.f1;
                if (c02Var != null) {
                    c02Var.setScaleX(1.0f);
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
            w02 w02Var3 = this.I0;
            if (w02Var3 != null) {
                w02Var3.setVisibility(0);
            }
            this.l3 = new AnimatorSet();
            if (z2 || i == i3) {
                float f5 = 0.5f;
                c02 c02Var2 = this.f1;
                if (c02Var2 != null) {
                    c02Var2.setVisibility(0);
                }
                AnimatorSet animatorSet9 = this.l3;
                ObjectAnimator ofFloat28 = ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f);
                vz1 vz1Var3 = this.U0;
                sz1 sz1Var6 = this.S4;
                if (!this.E0) {
                    f5 = 1.0f;
                }
                animatorSet9.playTogether(ofFloat28, ObjectAnimator.ofFloat(vz1Var3, sz1Var6, f5), ObjectAnimator.ofFloat(this.d2, (Property<f22, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<f22, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.F2, this.m4, 0.0f), ObjectAnimator.ofFloat(this.F2, this.n4, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.c1, (Property<j22, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.I0, (Property<w02, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.I0, this.U4, 0.0f), ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f));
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
                ds0 ds0Var4 = this.p0;
                if (ds0Var4 != null) {
                    AnimatorSet animatorSet10 = this.l3;
                    float[] fArr30 = new float[i5];
                    f = 1.0f;
                    fArr30[c] = 1.0f;
                    ObjectAnimator ofFloat29 = ObjectAnimator.ofFloat(ds0Var4, (Property<ds0, Float>) property4, fArr30);
                    ds0 ds0Var5 = this.p0;
                    float[] fArr31 = new float[i5];
                    fArr31[c] = 1.0f;
                    ObjectAnimator ofFloat30 = ObjectAnimator.ofFloat(ds0Var5, (Property<ds0, Float>) property3, fArr31);
                    ds0 ds0Var6 = this.p0;
                    float[] fArr32 = new float[i5];
                    fArr32[c] = 1.0f;
                    ObjectAnimator ofFloat31 = ObjectAnimator.ofFloat(ds0Var6, (Property<ds0, Float>) property2, fArr32);
                    Animator[] animatorArr19 = new Animator[3];
                    animatorArr19[c] = ofFloat29;
                    animatorArr19[i5] = ofFloat30;
                    animatorArr19[2] = ofFloat31;
                    animatorSet10.playTogether(animatorArr19);
                } else {
                    f = 1.0f;
                }
                c02 c02Var3 = this.f1;
                if (c02Var3 != null) {
                    c02Var3.setScaleX(f);
                    this.f1.setScaleY(f);
                    i6 = 1;
                    this.l3.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, f));
                    this.f1.j(this.g1 ? m22Var2 : m22Var, true);
                } else {
                    i6 = 1;
                }
                if (this.B2 != null) {
                    AnimatorSet animatorSet11 = this.l3;
                    ValueAnimator p2 = p(0.0f);
                    f02 f02Var2 = this.B2;
                    float[] fArr33 = new float[i6];
                    fArr33[0] = 1.0f;
                    ObjectAnimator ofFloat32 = ObjectAnimator.ofFloat(f02Var2, (Property<f02, Float>) property2, fArr33);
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
                    this.l3.playTogether(B());
                    AnimatorSet animatorSet12 = this.l3;
                    xz1 xz1Var4 = this.j2;
                    this.n2 = 1.0f;
                    animatorSet12.playTogether(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<xz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<xz1, Float>) property4, 1.0f));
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
                        pn9 pn9Var2 = this.l1;
                        if (pn9Var2 != null) {
                            pn9Var2.setVisibility(8);
                        }
                        tz1 tz1Var2 = this.i1;
                        if (tz1Var2 != null) {
                            tz1Var2.setAlpha(1.0f);
                            this.i1.setVisibility(0);
                        }
                        yj9 yj9Var4 = this.k1;
                        if (yj9Var4 != null) {
                            yj9Var4.setProgress(0.0f);
                            this.k1.i();
                        }
                        f3 = 1.0f;
                    } else {
                        h02 h02Var2 = this.j1;
                        if (h02Var2 != null) {
                            h02Var2.setVisibility(8);
                            d1();
                        }
                        tz1 tz1Var3 = this.i1;
                        if (tz1Var3 != null) {
                            i12 = 0;
                            tz1Var3.setVisibility(0);
                            f3 = 1.0f;
                            this.i1.setAlpha(1.0f);
                        } else {
                            f3 = 1.0f;
                            i12 = 0;
                        }
                        pn9 pn9Var3 = this.l1;
                        if (pn9Var3 != null) {
                            pn9Var3.setVisibility(i12);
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
                    yj9 yj9Var5 = this.k1;
                    if (yj9Var5 != null) {
                        yj9Var5.setAlpha(0.0f);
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
                        ofFloat33.addUpdateListener(new qy1(this, (byte) 15));
                        ofFloat33.addListener(new i(this));
                        ofFloat33.setDuration(this.g1 ? 490L : this.M1 ? 560L : 580L);
                        if (this.M1 && !this.g1) {
                            ofFloat33.setInterpolator(new LinearInterpolator());
                        }
                        AnimatorSet animatorSet14 = new AnimatorSet();
                        f22 f22Var5 = this.d2;
                        float[] fArr34 = new float[i4];
                        fArr34[0] = 0.0f;
                        ObjectAnimator ofFloat34 = ObjectAnimator.ofFloat(f22Var5, (Property<f22, Float>) property4, fArr34);
                        f22 f22Var6 = this.d2;
                        float[] fArr35 = new float[i4];
                        fArr35[0] = 0.0f;
                        ObjectAnimator ofFloat35 = ObjectAnimator.ofFloat(f22Var6, (Property<f22, Float>) property3, fArr35);
                        j22 j22Var4 = this.c1;
                        float[] fArr36 = new float[i4];
                        fArr36[0] = 0.0f;
                        ObjectAnimator ofFloat36 = ObjectAnimator.ofFloat(j22Var4, (Property<j22, Float>) property2, fArr36);
                        ObjectAnimator ofFloat37 = ObjectAnimator.ofFloat(this.c1, (Property<j22, Float>) property, -cn.M(20.0f));
                        ObjectAnimator ofFloat38 = ObjectAnimator.ofFloat(this.c2, (Property<SlideTextView, Float>) property2, 0.0f);
                        ObjectAnimator ofFloat39 = ObjectAnimator.ofFloat(this.k1, (Property<yj9, Float>) property2, 1.0f);
                        ObjectAnimator ofFloat40 = ObjectAnimator.ofFloat(this.k1, (Property<yj9, Float>) property4, 1.0f);
                        ObjectAnimator ofFloat41 = ObjectAnimator.ofFloat(this.k1, (Property<yj9, Float>) property3, 1.0f);
                        ObjectAnimator ofFloat42 = ObjectAnimator.ofFloat(this.U0, this.Q4, 0.0f);
                        ObjectAnimator ofFloat43 = ObjectAnimator.ofFloat(this.U0, this.S4, 0.0f);
                        ObjectAnimator ofFloat44 = ObjectAnimator.ofFloat(this.I0, (Property<w02, Float>) property2, 0.0f);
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
                            this.f1.j(this.g1 ? m22Var2 : m22Var, true);
                        } else {
                            i13 = 1;
                        }
                        ds0 ds0Var7 = this.p0;
                        if (ds0Var7 != null) {
                            float[] fArr37 = new float[i13];
                            fArr37[0] = 0.0f;
                            ObjectAnimator ofFloat45 = ObjectAnimator.ofFloat(ds0Var7, (Property<ds0, Float>) property2, fArr37);
                            ds0 ds0Var8 = this.p0;
                            float[] fArr38 = new float[i13];
                            fArr38[0] = 0.0f;
                            ObjectAnimator ofFloat46 = ObjectAnimator.ofFloat(ds0Var8, (Property<ds0, Float>) property3, fArr38);
                            ds0 ds0Var9 = this.p0;
                            float[] fArr39 = new float[i13];
                            fArr39[0] = 0.0f;
                            ObjectAnimator ofFloat47 = ObjectAnimator.ofFloat(ds0Var9, (Property<ds0, Float>) property4, fArr39);
                            Animator[] animatorArr22 = new Animator[3];
                            animatorArr22[0] = ofFloat45;
                            animatorArr22[i13] = ofFloat46;
                            animatorArr22[2] = ofFloat47;
                            animatorSet14.playTogether(animatorArr22);
                        }
                        animatorSet14.addListener(new rz1(this, (byte) 11));
                        boolean z11 = this.M1 && !this.g1;
                        animatorSet14.setDuration(z11 ? 120L : 150L);
                        animatorSet14.setStartDelay(z11 ? 0L : 150L);
                        if (this.g1) {
                            this.j1.animate().cancel();
                            this.j1.setAlpha(0.0f);
                            animatorSet13.playTogether(ObjectAnimator.ofFloat(this.j1, (Property<h02, Float>) property2, 1.0f));
                            animatorSet13.setDuration(o3() ? 220L : 150L);
                            animatorSet13.setStartDelay(o3() ? 120L : 430L);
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
                                float interpolation = m93.j.getInterpolation(Math.max(0.0f, ((f7 - 0.38f) - 0.25f) / 0.37f));
                                pn9 pn9Var4 = this.l1;
                                if (this.M1) {
                                    interpolation = 1.0f;
                                }
                                pn9Var4.setAlpha(interpolation);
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
                        c02 c02Var4 = this.f1;
                        if (c02Var4 != null) {
                            c02Var4.j(this.g1 ? m22Var2 : m22Var, z);
                            this.d1.setAlpha(1.0f);
                            this.d1.setScaleX(1.0f);
                            this.d1.setScaleY(1.0f);
                        }
                        ds0 ds0Var10 = this.p0;
                        if (ds0Var10 != null) {
                            ds0Var10.setAlpha(0.0f);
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
                    c02 c02Var5 = this.f1;
                    if (c02Var5 != null) {
                        c02Var5.setVisibility(0);
                    }
                    this.c3 = true;
                    d1();
                    ValueAnimator f0 = f0();
                    if (f0 != null) {
                        cn.h3(new iz1(this, (byte) 23), 80L);
                    }
                    AnimatorSet animatorSet15 = new AnimatorSet();
                    if (f0 == null) {
                        c2 = 0;
                        i7 = 1;
                        animatorSet15.playTogether(ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f), ObjectAnimator.ofFloat(this.U0, this.S4, this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.d2, (Property<f22, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<f22, Float>) property3, 0.0f));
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
                        ofFloat48.setInterpolator(m93.g);
                        AnimatorSet animatorSet16 = this.l3;
                        Animator[] animatorArr23 = new Animator[i14];
                        animatorArr23[c2] = ofFloat48;
                        animatorSet16.playTogether(animatorArr23);
                        this.G2.h();
                    }
                    ds0 ds0Var11 = this.p0;
                    if (ds0Var11 != null) {
                        float[] fArr41 = new float[i14];
                        fArr41[c2] = 1.0f;
                        ObjectAnimator ofFloat49 = ObjectAnimator.ofFloat(ds0Var11, (Property<ds0, Float>) property4, fArr41);
                        ds0 ds0Var12 = this.p0;
                        float[] fArr42 = new float[i14];
                        fArr42[c2] = 1.0f;
                        ObjectAnimator ofFloat50 = ObjectAnimator.ofFloat(ds0Var12, (Property<ds0, Float>) property3, fArr42);
                        ds0 ds0Var13 = this.p0;
                        float[] fArr43 = new float[i14];
                        fArr43[c2] = 1.0f;
                        ObjectAnimator ofFloat51 = ObjectAnimator.ofFloat(ds0Var13, (Property<ds0, Float>) property2, fArr43);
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
                        j22 j22Var5 = this.c1;
                        float[] fArr45 = new float[i14];
                        fArr45[c2] = 0.0f;
                        ObjectAnimator ofFloat53 = ObjectAnimator.ofFloat(j22Var5, (Property<j22, Float>) property2, fArr45);
                        j22 j22Var6 = this.c1;
                        float[] fArr46 = new float[i14];
                        fArr46[c2] = -cn.M(20.0f);
                        ObjectAnimator ofFloat54 = ObjectAnimator.ofFloat(j22Var6, (Property<j22, Float>) property, fArr46);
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
                        xz1 xz1Var5 = this.j2;
                        if (xz1Var5 != null && xz1Var5.getVisibility() == 0) {
                            this.j2.setScaleX(0.5f);
                            this.j2.setScaleY(0.5f);
                        }
                        xz1 xz1Var6 = this.p2;
                        if (xz1Var6 != null && xz1Var6.getVisibility() == 0) {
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
                            animatorSet15.playTogether(B());
                            xz1 xz1Var7 = this.j2;
                            this.n2 = 1.0f;
                            z5 = false;
                            animatorSet15.playTogether(ObjectAnimator.ofFloat(xz1Var7, (Property<xz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<xz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<xz1, Float>) property4, 1.0f));
                        } else {
                            i10 = 1;
                            z5 = false;
                        }
                        b32 b32Var2 = this.e9;
                        boolean z12 = z5;
                        if (b32Var2 != null) {
                            b32Var2.e(z12 ? 1 : 0, z12, i10);
                        }
                        xz1 xz1Var8 = this.p2;
                        if (xz1Var8 != null) {
                            float[] fArr49 = new float[i10];
                            fArr49[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat57 = ObjectAnimator.ofFloat(xz1Var8, (Property<xz1, Float>) property3, fArr49);
                            xz1 xz1Var9 = this.p2;
                            float[] fArr50 = new float[i10];
                            fArr50[z12 ? 1 : 0] = 1.0f;
                            ObjectAnimator ofFloat58 = ObjectAnimator.ofFloat(xz1Var9, (Property<xz1, Float>) property4, fArr50);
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
                            this.f1.j(this.g1 ? m22Var2 : m22Var, i10);
                        }
                        f02 f02Var3 = this.B2;
                        if (f02Var3 != null) {
                            float[] fArr54 = new float[i10];
                            fArr54[0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat62 = ObjectAnimator.ofFloat(f02Var3, (Property<f02, Float>) property2, fArr54);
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
                            animatorSet18.playTogether(B());
                            xz1 xz1Var10 = this.j2;
                            this.n2 = 1.0f;
                            z4 = false;
                            animatorSet18.playTogether(ObjectAnimator.ofFloat(xz1Var10, (Property<xz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<xz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<xz1, Float>) property4, 1.0f));
                        } else {
                            z4 = false;
                            r42 = true;
                        }
                        b32 b32Var3 = this.e9;
                        boolean z13 = z4;
                        int i15 = r42;
                        if (b32Var3 != null) {
                            b32Var3.e(z13 ? 1 : 0, z13, i15);
                        }
                        f02 f02Var4 = this.B2;
                        if (f02Var4 != null) {
                            float[] fArr55 = new float[i15];
                            fArr55[z13 ? 1 : 0] = this.X6 ? 0.0f : 1.0f;
                            ObjectAnimator ofFloat63 = ObjectAnimator.ofFloat(f02Var4, (Property<f02, Float>) property2, fArr55);
                            ValueAnimator p4 = p(0.0f);
                            Animator[] animatorArr32 = new Animator[2];
                            animatorArr32[z13 ? 1 : 0] = ofFloat63;
                            animatorArr32[i15] = p4;
                            animatorSet18.playTogether(animatorArr32);
                        }
                        j = 150;
                        animatorSet18.setDuration(150L);
                        animatorSet18.setStartDelay(110L);
                        animatorSet18.addListener(new rz1(this, (byte) 12));
                        AnimatorSet animatorSet19 = this.l3;
                        Animator[] animatorArr33 = new Animator[i15];
                        animatorArr33[0] = animatorSet18;
                        animatorSet19.playTogether(animatorArr33);
                    }
                    animatorSet15.setDuration(j);
                    animatorSet15.setStartDelay(this.G1 ? 0L : 700L);
                    animatorSet17.setDuration(this.G1 ? 110L : valueAnimator != null ? 140L : 200L);
                    animatorSet17.setStartDelay((this.G1 || valueAnimator != null) ? 0L : 200L);
                    if (valueAnimator == null || (j22Var = this.c1) == null) {
                        i8 = 1;
                        c3 = 0;
                    } else {
                        j22Var.animate().cancel();
                        this.c1.setPivotX(0.0f);
                        this.c1.setPivotY(r4.getHeight() / 2.0f);
                        AnimatorSet animatorSet20 = new AnimatorSet();
                        i8 = 1;
                        c3 = 0;
                        ObjectAnimator ofFloat64 = ObjectAnimator.ofFloat(this.c1, (Property<j22, Float>) property2, 0.0f);
                        j22 j22Var7 = this.c1;
                        animatorSet20.playTogether(ofFloat64, ObjectAnimator.ofFloat(j22Var7, (Property<j22, Float>) property, j22Var7.getTranslationX() - cn.M(6.0f)), ObjectAnimator.ofFloat(this.c1, (Property<j22, Float>) property3, 0.94f), ObjectAnimator.ofFloat(this.c1, (Property<j22, Float>) property4, 0.94f));
                        animatorSet20.setDuration(140L);
                        animatorSet20.setInterpolator(m93.g);
                        this.l3.playTogether(animatorSet20);
                    }
                    this.K = 0.0f;
                    I2();
                    w02 w02Var4 = this.I0;
                    float[] fArr56 = new float[i8];
                    fArr56[c3] = 1.0f;
                    ObjectAnimator ofFloat65 = ObjectAnimator.ofFloat(w02Var4, (Property<w02, Float>) property2, fArr56);
                    ofFloat65.setStartDelay(this.G1 ? 110L : this.s == 1.0f ? 300L : 700L);
                    ofFloat65.setDuration(200L);
                    if (valueAnimator != null) {
                        ofFloat65.setStartDelay((long) Math.max(300.0f, this.X5 - 120.0f));
                        ofFloat65.setDuration(320L);
                        ofFloat65.setInterpolator(m93.g);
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
                        duration6.setInterpolator(m93.j);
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
                    f22 f22Var7 = this.d2;
                    if (f22Var7 != null) {
                        if (this.G1) {
                            f22Var7.setScaleX(0.0f);
                            this.d2.setScaleY(0.0f);
                        } else if (valueAnimator == null) {
                            boolean o32 = o3();
                            f22 f22Var8 = this.d2;
                            if (o32) {
                                f22Var8.c();
                            } else {
                                f22Var8.b();
                            }
                        }
                    }
                } else {
                    c02 c02Var6 = this.f1;
                    if (c02Var6 != null) {
                        c02Var6.setVisibility(0);
                    }
                    AnimatorSet animatorSet23 = new AnimatorSet();
                    animatorSet23.playTogether(ObjectAnimator.ofFloat(this.U0, this.Q4, 1.0f), ObjectAnimator.ofFloat(this.U0, this.S4, this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(this.d2, (Property<f22, Float>) property4, 0.0f), ObjectAnimator.ofFloat(this.d2, (Property<f22, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, 1.0f));
                    l lVar6 = this.G2;
                    if (lVar6 != null) {
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(lVar6, (Property<l, Float>) property2, 0.0f));
                        this.G2.h();
                    }
                    ds0 ds0Var14 = this.p0;
                    if (ds0Var14 != null) {
                        f2 = 1.0f;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(ds0Var14, (Property<ds0, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<ds0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<ds0, Float>) property2, 1.0f));
                    } else {
                        f2 = 1.0f;
                    }
                    c02 c02Var7 = this.f1;
                    if (c02Var7 != null) {
                        c02Var7.setScaleX(f2);
                        this.f1.setScaleY(f2);
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(this.d1, (Property<a, Float>) property2, f2));
                        this.f1.j(this.g1 ? m22Var2 : m22Var, true);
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
                        animatorSet23.playTogether(B());
                        xz1 xz1Var11 = this.j2;
                        this.n2 = 1.0f;
                        animatorSet23.playTogether(ObjectAnimator.ofFloat(xz1Var11, (Property<xz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<xz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.j2, (Property<xz1, Float>) property4, 1.0f));
                    } else {
                        r143 = 0;
                        i11 = 1;
                    }
                    ?? r3 = this.e9;
                    if (r3 != 0) {
                        r3.e(r143, r143, i11);
                    }
                    f02 f02Var5 = this.B2;
                    if (f02Var5 != null) {
                        float[] fArr60 = new float[i11];
                        fArr60[r143] = this.X6 ? 0.0f : 1.0f;
                        ObjectAnimator ofFloat67 = ObjectAnimator.ofFloat(f02Var5, (Property<f02, Float>) property2, fArr60);
                        ValueAnimator p5 = p(0.0f);
                        Animator[] animatorArr36 = new Animator[2];
                        animatorArr36[r143] = ofFloat67;
                        animatorArr36[i11] = p5;
                        animatorSet23.playTogether(animatorArr36);
                    }
                    animatorSet23.setDuration(150L);
                    animatorSet23.setStartDelay(200L);
                    AnimatorSet animatorSet24 = new AnimatorSet();
                    j22 j22Var8 = this.c1;
                    float[] fArr61 = new float[i11];
                    fArr61[r143] = 0.0f;
                    ObjectAnimator ofFloat68 = ObjectAnimator.ofFloat(j22Var8, (Property<j22, Float>) property2, fArr61);
                    j22 j22Var9 = this.c1;
                    float[] fArr62 = new float[i11];
                    fArr62[r143] = cn.M(40.0f);
                    ObjectAnimator ofFloat69 = ObjectAnimator.ofFloat(j22Var9, (Property<j22, Float>) property, fArr62);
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
                    w02 w02Var5 = this.I0;
                    float[] fArr66 = new float[i11];
                    fArr66[r143] = 1.0f;
                    ObjectAnimator ofFloat73 = ObjectAnimator.ofFloat(w02Var5, (Property<w02, Float>) property2, fArr66);
                    ofFloat73.setStartDelay(this.s == 1.0f ? 150L : 450L);
                    ofFloat73.setDuration(200L);
                    this.l3.playTogether(animatorSet23, animatorSet24, ofFloat73, ofFloat72);
                }
            }
            this.l3.addListener(new j(this, i));
            this.l3.start();
            j22 j22Var10 = this.c1;
            if (j22Var10 != null) {
                j22Var10.c();
            }
        }
        this.R3.a();
        O2(true);
        this.u7 = i;
        t0();
        if (this.o1) {
            G2(this.t7);
        }
    }

    public final void L() {
        yx1 yx1Var = this.H3;
        if (yx1Var == null) {
            return;
        }
        J2(yx1Var.e, yx1Var.y8);
    }

    public final boolean L0(float[] fArr) {
        e02 e02Var = this.N0;
        if (e02Var != null && e02Var.s0) {
            int[] iArr = new int[2];
            e02Var.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - Math.round(e02Var.getTranslationX());
            iArr[1] = iArr[1] - Math.round(e02Var.getTranslationY());
            View rootView = e02Var.getRootView();
            if (rootView == null || rootView.getWidth() <= 0 || ((iArr[0] + e02Var.n0) - e02Var.p0 <= rootView.getWidth() && iArr[0] + e02Var.n0 + e02Var.p0 >= 0.0f)) {
                fArr[0] = iArr[0] + e02Var.n0;
                fArr[1] = iArr[1] + e02Var.o0;
                fArr[2] = e02Var.p0;
                fArr[3] = r4 + e02Var.q0;
                fArr[4] = r0 + e02Var.r0;
                return true;
            }
        }
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v18 org.telegram.ui.Components.ChatActivityEnterView, still in use, count: 2, list:
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView) from 0x00ee: INVOKE 
          (r11v18 org.telegram.ui.Components.ChatActivityEnterView)
          (wrap:az1:0x00ea: CONSTRUCTOR 
          (r39v0 'this' org.telegram.ui.Components.ChatActivityEnterView A[IMMUTABLE_TYPE, THIS])
          (r40v0 boolean)
          (r41v0 int)
          (r42v0 int)
          (r43v0 long)
         A[MD:(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void (m), WRAPPED] (LINE:235) call: az1.<init>(org.telegram.ui.Components.ChatActivityEnterView, boolean, int, int, long):void type: CONSTRUCTOR)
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
    /* JADX WARN: Type inference failed for: r3v10, types: [fi7, org.telegram.tgnet.TLRPC$WebPage] */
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
        int M0 = M0(l8c.Uf);
        int M02 = M0(l8c.De);
        int M03 = M0(l8c.Pf);
        yj9 yj9Var = this.k1;
        if (yj9Var != null) {
            yj9Var.h(M0, "Cup Red");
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
        h8c h8cVar;
        BlendMode blendMode;
        int i = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.K8;
        ImageView imageView = this.A2;
        xz1 xz1Var = this.j2;
        vz1 vz1Var = this.U0;
        boolean z = false;
        if (i < 29 || ((h8cVar = this.N4) == null ? !l8c.I.o() : !h8cVar.a())) {
            if (this.J8) {
                this.J8 = false;
                Z1(vz1Var, false, null);
                Z1(xz1Var, false, null);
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
        this.H8.setAlpha(j38.I2);
        this.H8.setColorFilter(new PorterDuffColorFilter(or2.f(0.2f, -1, M0(l8c.Je) | (-16777216)), PorterDuff.Mode.SRC_IN));
        this.I8.setAlpha(j38.T1);
        this.J8 = true;
        Z1(vz1Var, true, this.H8);
        Z1(xz1Var, true, this.H8);
        boolean h1 = l8c.h1(h8cVar);
        Z1(this.p2, h1, this.H8);
        Z1(imageView, h1, this.H8);
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            Z1((View) obj2, h1, this.H8);
        }
        w02 w02Var = this.I0;
        if (w02Var != null && w02Var.length() == 0) {
            z = true;
        }
        Z1(w02Var, z, this.I8);
    }

    public final int M0(int i) {
        if (i == l8c.Of) {
            i = l8c.Je;
        }
        h8c h8cVar = this.N4;
        return h8cVar != null ? h8cVar.h(i) : l8c.v0(null, i, false);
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
        q12 q12Var = this.Y0;
        if (q12Var != null) {
            q12Var.H(true, z, z2, true);
        }
        U1(false, !this.b3);
    }

    public final void M2() {
        l1a l1aVar = this.u2;
        if (l1aVar != null) {
            boolean z = this.v2;
            boolean z2 = this.w2 != null && this.R2 == null;
            this.v2 = z2;
            e02 e02Var = this.N0;
            ImageView imageView = this.V0;
            vz1 vz1Var = this.U0;
            if (z2) {
                l1aVar.setResourcesProvider(this.N4);
                this.u2.set(this.w2);
                this.u2.setVisibility(0);
                w02 w02Var = this.I0;
                if (w02Var != null) {
                    w02Var.setVisibility(8);
                }
                vz1Var.setVisibility(8);
                imageView.setVisibility(0);
                e02Var.setLocked(!hwc.h(this.U).p());
            } else {
                l1aVar.setVisibility(8);
                w02 w02Var2 = this.I0;
                if (w02Var2 != null) {
                    w02Var2.setVisibility(0);
                }
                vz1Var.setVisibility(0);
                imageView.setVisibility(8);
                e02Var.setLocked(false);
            }
            D2();
            if (z != this.v2) {
                R(true);
            }
        }
    }

    public final void N(boolean z) {
        fi7 fi7Var;
        boolean z2 = this.I3 < 0 && this.O4 && this.R2 == null && (qb4.g(this.U).e(getEditText() != null ? getEditText().toString() : null, this.V8) > 0 || ((fi7Var = this.L3) != null && fi7.o3(fi7Var.k)));
        fp0 fp0Var = this.i9;
        boolean z3 = fp0Var.f != z2;
        fp0Var.a(z2, z);
        e02 e02Var = this.N0;
        if (e02Var != null) {
            e02Var.y = z2;
            e02Var.invalidate();
        }
        if (z3) {
            R(z);
        }
    }

    public final boolean N0() {
        return this.p9 == 3;
    }

    public final void N1() {
        ws5 ws5Var = this.P;
        if (ws5Var == null) {
            return;
        }
        ws5Var.v(u24.p(cn.W2(xo6.a0(null, null, 2131743208, uwc.k(this.H3.j(), true))), this.P.getTextPaint().getFontMetricsInt(), 20, new my1(this, (byte) 11)));
        ws5 ws5Var2 = this.P;
        ws5Var2.h = ws5.a(ws5Var2.getText(), this.P.getTextPaint());
    }

    public final void N2(boolean z) {
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean y = km3.y(this.I3);
        ImageView imageView = this.A2;
        if (y) {
            TLRPC.Chat N0 = pq7.v1(this.V.a).N0(Long.valueOf(-this.I3));
            this.Y2 = pq7.v1(this.U).c4.getBoolean("silent_" + this.I3, false);
            z2 = hh2.T(N0) && (N0.creator || ((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.post_messages)) && !N0.megagroup;
            this.Z2 = z2;
            if (imageView != null) {
                e93 e93Var = this.i0;
                if (e93Var == null) {
                    e93Var = new e93(getContext(), R.drawable.input_notify_on);
                    this.i0 = e93Var;
                }
                e93Var.a(this.Y2, false);
                imageView.setImageDrawable(this.i0);
            } else {
                z2 = false;
            }
            z8c z8cVar = this.h2;
            if (z8cVar != null) {
                G2(z8cVar.getVisibility() == 0 ? 1 : 0);
            }
        } else {
            z2 = false;
        }
        boolean z3 = (this.R3 == null || d() || !this.R3.a0()) ? false : true;
        boolean z4 = (!z3 || this.D2 || this.x3) ? false : true;
        if (z4) {
            i0();
        }
        f02 f02Var = this.B2;
        if (f02Var != null) {
            if ((f02Var.getTag() != null && z4) || (this.B2.getTag() == null && !z4)) {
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
            f02 f02Var2 = this.B2;
            if (f02Var2 != null) {
                if (z4) {
                    f02Var2.setVisibility(0);
                }
                this.B2.setPivotX(cn.M(24.0f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.E2 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.B2, (Property<f02, Float>) View.ALPHA, z4 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.B2, (Property<f02, Float>) View.SCALE_X, z4 ? 1.0f : 0.1f), ObjectAnimator.ofFloat(this.B2, (Property<f02, Float>) View.SCALE_Y, z4 ? 1.0f : 0.1f));
                this.E2.setDuration(180L);
                this.E2.addListener(new qz1(this, z4, (byte) 4));
                this.E2.start();
                return;
            }
            return;
        }
        f02 f02Var3 = this.B2;
        if (f02Var3 == null) {
            if (imageView != null) {
                imageView.setVisibility(z2 ? 0 : 8);
                return;
            }
            return;
        }
        f02Var3.setVisibility(z4 ? 0 : 8);
        this.B2.setAlpha(z4 ? 1.0f : 0.0f);
        this.B2.setScaleX(z4 ? 1.0f : 0.1f);
        this.B2.setScaleY(z4 ? 1.0f : 0.1f);
        if (imageView != null) {
            imageView.setVisibility((!z2 || this.B2.getVisibility() == 0) ? 8 : 0);
        }
        this.B2.setTranslationX(0.0f);
    }

    public final boolean O0() {
        w02 w02Var = this.I0;
        return w02Var != null && w02Var.length() > 0;
    }

    public final void O1(mv6 mv6Var, boolean z) {
        this.V8 = mv6Var;
        if (mv6Var.m() == 1 && ((TL_bots.BotInfo) mv6Var.n(0)).user_id == this.I3) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) mv6Var.n(0);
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
        cs0 cs0Var = this.r0;
        if (cs0Var != null) {
            cs0Var.E(mv6Var);
        }
        A2(z);
        N(z);
    }

    public void O2(boolean z) {
        P2(false, z);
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
        if (km3.y(this.I3)) {
            TLRPC.Chat N0 = pq7.v1(this.V.a).N0(Long.valueOf(-this.I3));
            z = hh2.T(N0) && !N0.megagroup;
            if (z && !N0.creator && ((tL_chatAdminRights = N0.admin_rights) == null || !tL_chatAdminRights.post_messages)) {
                this.W2 = false;
            }
            this.B0 = hh2.s(N0);
            this.C0 = hh2.v(N0);
        } else {
            z = false;
        }
        if (!yxa.t0) {
            this.W2 = false;
        }
        if (this.W2) {
            if (yxa.L0) {
                CameraController.getInstance().initCamera(null);
            }
            z2 = pq7.f1().getBoolean(z ? "currentModeVideoChannel" : "currentModeVideo", z);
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
        ws5 ws5Var = this.R;
        if (ws5Var != null) {
            ws5Var.f(true);
        }
        ws5 ws5Var2 = this.P;
        if (ws5Var2 != null) {
            ws5Var2.f(true);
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
        w02 w02Var;
        qqa qqaVar;
        qqa qqaVar2;
        AnimatorSet animatorSet;
        tz1 tz1Var;
        if (this.R3 != null) {
            d0();
            if (this.o9) {
                peer = this.R3.g();
                chat = null;
            } else {
                TLRPC.Chat N0 = pq7.v1(this.U).N0(Long.valueOf(-this.I3));
                TLRPC.ChatFull O0 = pq7.v1(this.U).O0(-this.I3);
                TLRPC.Peer peer2 = O0 != null ? O0.default_send_as : null;
                chat = N0;
                peer = peer2;
            }
            if (peer == null && this.R3.r() != null && !this.R3.r().peers.isEmpty()) {
                peer = this.R3.r().peers.get(0).peer;
            }
            yx1 yx1Var = this.H3;
            boolean z3 = (z || peer == null || (this.R3.r() != null && this.R3.r().peers.size() <= 1) || Y0() || c1() || (((animatorSet = this.l3) != null && animatorSet.isRunning() && !this.b6) || (((tz1Var = this.i1) != null && tz1Var.getVisibility() == 0) || ((!this.o9 && ((hh2.V(chat) && !hh2.k(chat)) || hh2.p0(chat))) || (yx1Var != null && yx1Var.k4 == 9))))) ? false : true;
            if (z3) {
                j0();
            }
            if (peer != null) {
                long j = peer.channel_id;
                int i = this.U;
                if (j != 0) {
                    TLRPC.Chat N02 = pq7.v1(i).N0(Long.valueOf(peer.channel_id));
                    if (N02 != null && (qqaVar2 = this.t0) != null) {
                        qqaVar2.setAvatar(N02);
                        this.t0.setContentDescription(xo6.a0(null, null, 2131754771, N02.title));
                    }
                } else {
                    TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(peer.user_id));
                    if (a2 != null && (qqaVar = this.t0) != null) {
                        qqaVar.setAvatar(a2);
                        this.t0.setContentDescription(xo6.a0(null, null, 2131754771, j03.m(0, a2.first_name, a2.last_name)));
                    }
                }
            }
            qqa qqaVar3 = this.t0;
            boolean z4 = qqaVar3 != null && qqaVar3.getVisibility() == 0;
            int M = cn.M(2.0f);
            float f4 = 1.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
                f4 = 0.0f;
            }
            qqa qqaVar4 = this.t0;
            if (qqaVar4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qqaVar4.getLayoutParams();
                qqa qqaVar5 = this.t0;
                if (z3) {
                    f3 = ((-qqaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f2 = 0.0f;
                } else {
                    f2 = ((-qqaVar5.getLayoutParams().width) - marginLayoutParams.leftMargin) - M;
                    f3 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            if (z4 != z3) {
                qqa qqaVar6 = this.t0;
                ValueAnimator valueAnimator = qqaVar6 == null ? null : (ValueAnimator) qqaVar6.getTag();
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.t0.setTag(null);
                }
                vz1 vz1Var = this.U0;
                if (!z3 && this.t0 != null && l0() && this.x3 && (w02Var = this.I0) != null && z2) {
                    float translationX = this.I0.getTranslationX() + w02Var.getLeft();
                    float translationX2 = vz1Var.getTranslationX() + vz1Var.getLeft();
                    this.t0.setVisibility(8);
                    this.t0.setTranslationX(0.0f);
                    this.t0.setAlpha(0.0f);
                    w02 w02Var2 = this.I0;
                    w02Var2.getViewTreeObserver().addOnPreDrawListener(new l12(this, w02Var2, translationX, translationX2));
                    return;
                }
                if ((this.o9 || (yx1Var != null && yx1Var.h7() == 0 && yx1Var.k6)) && z2) {
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    qqa qqaVar7 = this.t0;
                    if (qqaVar7 != null) {
                        qqaVar7.setTranslationX(f3);
                    }
                    this.K = f3;
                    I2();
                    float f5 = f2;
                    float f6 = f4;
                    float f7 = f3;
                    duration.addUpdateListener(new ry1(this, f7, f5, f, f6, (byte) 1));
                    duration.addListener(new m12(this, z3, f, f7, f6, f5));
                    duration.start();
                    qqa qqaVar8 = this.t0;
                    if (qqaVar8 != null) {
                        qqaVar8.setTag(duration);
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
                qqa qqaVar9 = this.t0;
                if (qqaVar9 != null) {
                    qqaVar9.setVisibility(z5 ? 0 : 8);
                    this.t0.setTranslationX(f9);
                }
                float f10 = z5 ? f9 : 0.0f;
                vz1Var.setTranslationX(f10);
                this.K = f10;
                I2();
                qqa qqaVar10 = this.t0;
                if (qqaVar10 != null) {
                    qqaVar10.setAlpha(f8);
                    this.t0.setTag(null);
                }
            }
        }
    }

    @Override // h6b
    public final void Q(int i, boolean z) {
        fi7 fi7Var;
        w02 w02Var;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        boolean z2;
        int i2;
        int i3;
        wqd wqdVar;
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
                pq7.e1().edit().putInt("kbd_height_land3", this.q3).commit();
            } else {
                this.p3 = i;
                pq7.e1().edit().putInt("kbd_height", this.p3).commit();
            }
        }
        if (this.r3 && this.a1 && this.Y0 == null) {
            this.a1 = false;
        }
        boolean Z0 = Z0();
        i6b i6bVar = this.e2;
        yx1 yx1Var = this.H3;
        if (Z0) {
            int i4 = z ? this.q3 : this.p3;
            if (yx1Var != null && yx1Var.getParentLayout() != null) {
                i4 -= ((ActionBarLayout) yx1Var.getParentLayout()).u(false);
            }
            if (this.X2 == 1) {
                n12 n12Var = this.z2;
                if (!n12Var.f) {
                    i4 = Math.min(n12Var.getKeyboardHeight(), i4);
                }
            }
            int i5 = this.X2;
            View view = i5 == 0 ? this.Y0 : i5 == 1 ? this.z2 : null;
            n12 n12Var2 = this.z2;
            if (n12Var2 != null) {
                n12Var2.setPanelHeight(i4);
                wqd wqdVar2 = this.d9;
                if (wqdVar2 != null && i4 > 0 && this.X2 == 1) {
                    ((zqd) wqdVar2).h(i4);
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (!this.s4 && !this.r4 && (((i2 = layoutParams.width) != (i3 = cn.q.x) || layoutParams.height != i4) && ((wqdVar = this.d9) == null || i2 != -1 || layoutParams.height != -1))) {
                    if (wqdVar == null) {
                        layoutParams.width = i3;
                        layoutParams.height = i4;
                        view.setLayoutParams(layoutParams);
                    }
                    if (i6bVar != null) {
                        int i6 = this.s3;
                        this.s3 = layoutParams.height;
                        i6bVar.requestLayout();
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
                            this.Z0.addListener(new rz1(this, z3 ? 1 : 0));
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
        } else if (!this.r3 && !Z0() && (fi7Var = this.e3) != null && this.L3 != fi7Var && !N0() && !C() && !org.telegram.ui.ActionBar.e.hasSheets(yx1Var) && (((w02Var = this.I0) == null || TextUtils.isEmpty(w02Var.getText())) && (tL_replyKeyboardMarkup = this.f3) != null && !tL_replyKeyboardMarkup.rows.isEmpty())) {
            kb kbVar = i6bVar.L;
            if (kbVar.f) {
                kbVar.j();
            } else {
                kbVar.v = true;
            }
            o2(1, 1, false, true);
        }
        if (this.s3 != 0 && !(z2 = this.r3) && z2 != z4 && !Z0()) {
            this.s3 = 0;
            i6bVar.requestLayout();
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
    public final void Q1(fi7 fi7Var, boolean z, boolean z2) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        w02 w02Var;
        fi7 fi7Var2 = this.L3;
        if (fi7Var2 != null && fi7Var2 == this.e3 && fi7Var2 != fi7Var) {
            this.O3 = fi7Var;
            return;
        }
        fi7 fi7Var3 = this.e3;
        if (fi7Var3 != null) {
            if (fi7Var3 == fi7Var) {
                return;
            }
        } else if (fi7Var == null) {
            return;
        }
        if (this.z2 == null) {
            n12 n12Var = new n12(this, this.G3, this.N4);
            this.z2 = n12Var;
            n12Var.setVisibility(8);
            this.b1 = false;
            this.z2.setDelegate(new jz1(this));
            this.f2.addView(this.z2);
        }
        this.e3 = fi7Var;
        if (fi7Var != null) {
            TLRPC.ReplyMarkup replyMarkup = fi7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyKeyboardMarkup) {
                tL_replyKeyboardMarkup = (TLRPC.TL_replyKeyboardMarkup) replyMarkup;
                this.f3 = tL_replyKeyboardMarkup;
                n12 n12Var2 = this.z2;
                Point point = cn.q;
                n12Var2.setPanelHeight(point.x <= point.y ? this.q3 : this.p3);
                if (this.f3 == null) {
                    SharedPreferences sharedPreferences = pq7.v1(this.U).d4;
                    if (this.e3 != this.L3 && fi7Var != null) {
                        if (this.f3.single_use) {
                        }
                        if (!this.f3.is_persistent) {
                        }
                    }
                    boolean z3 = true;
                    boolean z4 = z ? z3 : false;
                    this.z2.setButtons(this.f3);
                    if (z4 && (((w02Var = this.I0) == null || w02Var.length() == 0) && !Z0())) {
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
        n12 n12Var22 = this.z2;
        Point point2 = cn.q;
        n12Var22.setPanelHeight(point2.x <= point2.y ? this.q3 : this.p3);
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
            boolean y = y();
            int i = this.U;
            if (y) {
                int[] iArr = pq7.v1(i).Z3;
                b = (iArr == null || iArr.length <= 2) ? 400 : iArr[2];
            } else {
                b = ps5.b(i, (int) starsPrice, 1);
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
                        this.f0.setTextColor(M0(i2 < 0 ? l8c.j7 : l8c.s6));
                        return;
                    }
                }
                NumberTextView numberTextView2 = this.f0;
                if (numberTextView2 != null) {
                    numberTextView2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new rz1(this, (byte) 3));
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
        e02 e02Var;
        String str;
        a aVar;
        ImageView imageView;
        int i;
        boolean z2;
        AnimatorSet animatorSet;
        ?? r15;
        ImageView imageView2;
        boolean z3;
        xz1 xz1Var;
        xz1 xz1Var2;
        AnimatorSet animatorSet2;
        int i2;
        float f;
        xz1 xz1Var3;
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
        w02 w02Var = this.I0;
        CharSequence q1 = w02Var == null ? "" : cn.q1(w02Var.getTextToUse());
        int i4 = this.K0;
        e02 e02Var2 = this.N0;
        sz1 sz1Var = this.R4;
        a aVar2 = this.d1;
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Property property3 = View.ALPHA;
        z8c z8cVar = this.h2;
        c02 c02Var = this.f1;
        h22 h22Var = this.J0;
        xz1 xz1Var4 = this.j2;
        ImageView imageView4 = this.T0;
        boolean z6 = z5;
        if (i4 <= 0 || i4 == Integer.MAX_VALUE || f1()) {
            int length = q1.length();
            fp0 fp0Var = this.h9;
            if (length > 0 || this.z3 || this.v2 || this.T3 != null || this.W3 != null || ((this.K0 == Integer.MAX_VALUE && !f1()) || ((this.o9 && getStarsPrice() > 0) || fp0Var.f))) {
                w02 w02Var2 = this.I0;
                String caption = w02Var2 == null ? null : w02Var2.getCaption();
                boolean z7 = caption != null && (getSendButtonInternal().getVisibility() == 0 || ((xz1Var2 = this.W0) != null && xz1Var2.getVisibility() == 0));
                boolean z8 = caption == null && (imageView4.getVisibility() == 0 || ((xz1Var = this.W0) != null && xz1Var.getVisibility() == 0));
                int M0 = (this.K0 != Integer.MAX_VALUE || f1()) ? M0(l8c.Je) : M0(l8c.Fl);
                boolean X0 = X0();
                e02Var = e02Var2;
                if (M0 != this.O0) {
                    this.O0 = M0;
                    Drawable background = e02Var.getBackground();
                    int i5 = M0;
                    int red = Color.red(i5);
                    aVar = aVar2;
                    int green = Color.green(i5);
                    str = caption;
                    int blue = Color.blue(i5);
                    imageView = imageView4;
                    l8c.G1(background, Color.argb(24, red, green, blue), true);
                } else {
                    str = caption;
                    aVar = aVar2;
                    imageView = imageView4;
                }
                if (aVar.getVisibility() != 0 && h22Var.getVisibility() != 0 && !z7 && !z8 && !fp0Var.f) {
                    b32 b32Var = this.e9;
                    if (b32Var != null) {
                        b32Var.e(0, X0 && !r3(), true);
                        if (xz1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator = this.i2;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.i2 = null;
                            }
                            ViewPropertyAnimator animate = xz1Var4.animate();
                            float f2 = A(X0) ? 0.0f : 1.0f;
                            this.n2 = f2;
                            ViewPropertyAnimator duration = animate.alpha(f2).scaleX(A(X0) ? 0.5f : 1.0f).scaleY(A(X0) ? 0.5f : 1.0f).setInterpolator(m93.h).setDuration(320L);
                            this.i2 = duration;
                            duration.start();
                        }
                    }
                } else {
                    if (!z6) {
                        ImageView imageView5 = imageView;
                        String str2 = str;
                        c02Var.setScaleX(0.1f);
                        c02Var.setScaleY(0.1f);
                        c02Var.setAlpha(0.0f);
                        aVar.setVisibility(8);
                        if (h22Var.getVisibility() == 0) {
                            h22Var.setScaleX(0.1f);
                            h22Var.setScaleY(0.1f);
                            h22Var.setAlpha(0.0f);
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
                        xz1 xz1Var5 = this.W0;
                        if (xz1Var5 == null || xz1Var5.getVisibility() != 0) {
                            i = 8;
                        } else {
                            this.W0.setScaleX(0.1f);
                            this.W0.setScaleY(0.1f);
                            this.W0.setAlpha(0.0f);
                            i = 8;
                            this.W0.setVisibility(8);
                        }
                        if (z8cVar != null) {
                            z8cVar.setVisibility(i);
                            if (this.R3 != null && getVisibility() == 0) {
                                this.R3.M();
                            }
                            G2(0);
                            b32 b32Var2 = this.e9;
                            if (b32Var2 != null) {
                                b32Var2.e(0, X0 && !r3(), true);
                                if (xz1Var4 != null) {
                                    float f3 = A(X0) ? 0.0f : 1.0f;
                                    this.n2 = f3;
                                    xz1Var4.setAlpha(f3);
                                    xz1Var4.setScaleX(A(X0) ? 0.5f : 1.0f);
                                    xz1Var4.setScaleY(A(X0) ? 0.5f : 1.0f);
                                }
                            } else if (xz1Var4 != null) {
                                this.n2 = 0.0f;
                                xz1Var4.setAlpha(0.0f);
                                xz1Var4.setScaleX(0.5f);
                                xz1Var4.setScaleY(0.5f);
                            }
                        }
                        z2 = true;
                        this.D2 = true;
                        if (this.B2 != null) {
                            a22 a22Var = this.R3;
                            if (a22Var != null && a22Var.a0()) {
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
                            imageView3.animate().translationX(z3 ? -y50.d(64.0f, e02Var.l(), 0) : cn.M(42.0f)).setDuration(320L).setInterpolator(m93.h).start();
                            return;
                        } else {
                            imageView3.setTranslationX(z3 ? -y50.d(64.0f, e02Var.l(), 0) : cn.M(42.0f));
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
                    if (z8cVar != null) {
                        this.k3 = new AnimatorSet();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ObjectAnimator.ofFloat(z8cVar, sz1Var, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(z8cVar, (Property<z8c, Float>) property, 0.5f));
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        b32 b32Var3 = this.e9;
                        if (b32Var3 != null) {
                            b32Var3.e(0, X0 && !r3(), true);
                            if (xz1Var4 != null) {
                                float f4 = A(X0) ? 0.0f : 1.0f;
                                this.n2 = f4;
                                arrayList.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property3, f4));
                                arrayList.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property, A(X0) ? 0.5f : 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property2, A(X0) ? 0.5f : 1.0f));
                            }
                        } else if (xz1Var4 != null) {
                            this.n2 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property3, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property, 0.5f));
                            arrayList.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property2, 0.5f));
                        }
                        a22 a22Var2 = this.R3;
                        boolean z10 = a22Var2 != null && a22Var2.a0();
                        this.D2 = true;
                        f02 f02Var = this.B2;
                        if (f02Var != null) {
                            f02Var.setScaleY(1.0f);
                            f02 f02Var2 = this.B2;
                            if (z10) {
                                f02Var2.setTag(null);
                                arrayList.add(ObjectAnimator.ofFloat(this.B2, (Property<f02, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(this.B2, (Property<f02, Float>) property, 0.0f));
                                arrayList.add(p(0.0f));
                            } else {
                                f02Var2.setAlpha(0.0f);
                                this.B2.setScaleX(0.0f);
                                this.B2.setTranslationX(0.0f);
                            }
                        }
                        this.k3.playTogether(arrayList);
                        this.k3.setDuration(100L);
                        this.k3.addListener(new qz1(this, z10, b2));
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
                        arrayList2.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property2, 0.1f));
                        arrayList2.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property3, 0.0f));
                    } else {
                        r15 = 0;
                    }
                    xz1 xz1Var6 = this.W0;
                    if (xz1Var6 != null && xz1Var6.getVisibility() == 0) {
                        xz1 xz1Var7 = this.W0;
                        float[] fArr = new float[1];
                        fArr[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(xz1Var7, (Property<xz1, Float>) property, fArr));
                        xz1 xz1Var8 = this.W0;
                        float[] fArr2 = new float[1];
                        fArr2[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(xz1Var8, (Property<xz1, Float>) property2, fArr2));
                        xz1 xz1Var9 = this.W0;
                        float[] fArr3 = new float[1];
                        fArr3[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(xz1Var9, (Property<xz1, Float>) property3, fArr3));
                    }
                    if (h22Var.getVisibility() == 0) {
                        float[] fArr4 = new float[1];
                        fArr4[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(h22Var, (Property<h22, Float>) property, fArr4));
                        float[] fArr5 = new float[1];
                        fArr5[r15] = 0.1f;
                        arrayList2.add(ObjectAnimator.ofFloat(h22Var, (Property<h22, Float>) property2, fArr5));
                        float[] fArr6 = new float[1];
                        fArr6[r15] = 0.0f;
                        arrayList2.add(ObjectAnimator.ofFloat(h22Var, (Property<h22, Float>) property3, fArr6));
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
                        this.j3.setInterpolator(m93.h);
                        this.j3.addListener(new v5((Object) this, (Object) str, (byte) 13));
                        this.j3.start();
                    }
                    imageView2 = imageView;
                    if (str == null) {
                    }
                    this.j3.playTogether(arrayList2);
                    this.j3.setDuration(220L);
                    this.j3.setInterpolator(m93.h);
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
                if (getSendButtonInternal().getVisibility() == 0 || imageView4.getVisibility() == 0 || (((xz1Var3 = this.W0) != null && xz1Var3.getVisibility() == 0) || h22Var.getVisibility() == 0)) {
                    if (!z6) {
                        h22Var.setScaleX(0.1f);
                        h22Var.setScaleY(0.1f);
                        h22Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        getSendButtonInternal().setVisibility(8);
                        imageView4.setScaleX(0.1f);
                        imageView4.setScaleY(0.1f);
                        imageView4.setAlpha(0.0f);
                        imageView4.setVisibility(8);
                        xz1 xz1Var10 = this.W0;
                        if (xz1Var10 != null) {
                            xz1Var10.setScaleX(0.1f);
                            this.W0.setScaleY(0.1f);
                            this.W0.setAlpha(0.0f);
                            this.W0.setVisibility(8);
                        }
                        c02Var.setScaleX(1.0f);
                        c02Var.setScaleY(1.0f);
                        c02Var.setAlpha(1.0f);
                        aVar2.setVisibility(0);
                        if (z8cVar != null) {
                            if (getVisibility() == 0) {
                                this.R3.A1();
                            }
                            this.I = 1.0f;
                            z2();
                            z8cVar.setScaleX(1.0f);
                            z8cVar.setVisibility(0);
                            G2(1);
                        }
                        if (xz1Var4 != null) {
                            ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                            if (viewPropertyAnimator3 != null) {
                                viewPropertyAnimator3.cancel();
                                this.i2 = null;
                            }
                            this.n2 = 1.0f;
                            xz1Var4.setAlpha(1.0f);
                            xz1Var4.setScaleX(1.0f);
                            xz1Var4.setScaleY(1.0f);
                        }
                        this.D2 = false;
                        a22 a22Var3 = this.R3;
                        if (a22Var3 != null && a22Var3.a0()) {
                            i0();
                        }
                        if (this.B2 != null) {
                            a22 a22Var4 = this.R3;
                            if (a22Var4 != null && a22Var4.a0()) {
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
                        if (z8cVar != null) {
                            if (z8cVar.getVisibility() != 0) {
                                z8cVar.setVisibility(0);
                                this.I = 0.0f;
                                z2();
                                z8cVar.setScaleX(0.0f);
                            }
                            this.k3 = new AnimatorSet();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ObjectAnimator.ofFloat(z8cVar, sz1Var, 1.0f));
                            arrayList3.add(ObjectAnimator.ofFloat(z8cVar, (Property<z8c, Float>) property, 1.0f));
                            b32 b32Var4 = this.e9;
                            if (b32Var4 != null) {
                                b32Var4.e(0, false, true);
                            }
                            if (xz1Var4 != null) {
                                ViewPropertyAnimator viewPropertyAnimator4 = this.i2;
                                if (viewPropertyAnimator4 != null) {
                                    viewPropertyAnimator4.cancel();
                                    this.i2 = null;
                                }
                                this.n2 = 1.0f;
                                arrayList3.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property3, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property, 1.0f));
                                arrayList3.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property2, 1.0f));
                            }
                            a22 a22Var5 = this.R3;
                            boolean z11 = a22Var5 != null && a22Var5.a0();
                            this.D2 = false;
                            if (z11) {
                                i0();
                            }
                            f02 f02Var3 = this.B2;
                            if (f02Var3 != null) {
                                if (z11) {
                                    f02Var3.setVisibility(0);
                                    this.B2.setTag(1);
                                    this.B2.setPivotX(cn.M(44.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.B2, (Property<f02, Float>) property3, 1.0f));
                                    arrayList3.add(ObjectAnimator.ofFloat(this.B2, (Property<f02, Float>) property, 1.0f));
                                    arrayList3.add(p(0.0f));
                                    ImageView imageView7 = this.A2;
                                    if (imageView7 != null && imageView7.getVisibility() == 0) {
                                        imageView7.setVisibility(8);
                                    }
                                } else {
                                    f02Var3.setAlpha(1.0f);
                                    this.B2.setScaleX(1.0f);
                                    this.B2.setScaleY(1.0f);
                                    this.B2.setTranslationX(0.0f);
                                }
                            }
                            this.k3.playTogether(arrayList3);
                            this.k3.setDuration(100L);
                            this.k3.addListener(new rz1(this, (byte) 9));
                            this.k3.start();
                            G2(1);
                            if (getVisibility() == 0) {
                                this.R3.A1();
                            }
                        }
                        aVar2.setVisibility(0);
                        this.j3 = new AnimatorSet();
                        this.n3 = (byte) 2;
                        ArrayList arrayList4 = new ArrayList();
                        yx1 yx1Var = this.H3;
                        TLRPC.Chat e = yx1Var == null ? null : yx1Var.e();
                        TLRPC.UserFull userFull = yx1Var == null ? this.O : yx1Var.y8;
                        if (e != null) {
                            if (!hh2.v(e)) {
                                if (!hh2.s(e)) {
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
                            arrayList4.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property, fArr13));
                            float[] fArr14 = new float[i2];
                            fArr14[0] = 1.0f;
                            arrayList4.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property2, fArr14));
                            float[] fArr15 = new float[i2];
                            fArr15[0] = f;
                            arrayList4.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property3, fArr15));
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
                                xz1 xz1Var11 = this.W0;
                                if (xz1Var11 != null && xz1Var11.getVisibility() == 0) {
                                    xz1 xz1Var12 = this.W0;
                                    float[] fArr19 = new float[i2];
                                    fArr19[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(xz1Var12, (Property<xz1, Float>) property, fArr19));
                                    xz1 xz1Var13 = this.W0;
                                    float[] fArr20 = new float[i2];
                                    fArr20[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(xz1Var13, (Property<xz1, Float>) property2, fArr20));
                                    xz1 xz1Var14 = this.W0;
                                    float[] fArr21 = new float[i2];
                                    fArr21[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(xz1Var14, (Property<xz1, Float>) property3, fArr21));
                                } else if (h22Var.getVisibility() == 0) {
                                    float[] fArr22 = new float[i2];
                                    fArr22[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(h22Var, (Property<h22, Float>) property, fArr22));
                                    float[] fArr23 = new float[i2];
                                    fArr23[0] = 0.1f;
                                    arrayList4.add(ObjectAnimator.ofFloat(h22Var, (Property<h22, Float>) property2, fArr23));
                                    float[] fArr24 = new float[i2];
                                    fArr24[0] = 0.0f;
                                    arrayList4.add(ObjectAnimator.ofFloat(h22Var, (Property<h22, Float>) property3, fArr24));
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
                            this.j3.addListener(new rz1(this, (byte) 10));
                            this.j3.start();
                        }
                        i2 = 1;
                        float[] fArr132 = new float[i2];
                        fArr132[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property, fArr132));
                        float[] fArr142 = new float[i2];
                        fArr142[0] = 1.0f;
                        arrayList4.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property2, fArr142));
                        float[] fArr152 = new float[i2];
                        fArr152[0] = f;
                        arrayList4.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property3, fArr152));
                        if (imageView4.getVisibility() != 0) {
                        }
                        this.j3.playTogether(arrayList4);
                        this.j3.setDuration(150L);
                        this.j3.addListener(new rz1(this, (byte) 10));
                        this.j3.start();
                    }
                }
            } else if (!z6) {
                h22Var.setScaleX(0.1f);
                h22Var.setScaleY(0.1f);
                h22Var.setAlpha(0.0f);
                setSlowModeButtonVisible(false);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                c02Var.setScaleX(0.1f);
                c02Var.setScaleY(0.1f);
                c02Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                c0();
                this.W0.setScaleX(1.0f);
                this.W0.setScaleY(1.0f);
                this.W0.setAlpha(1.0f);
                this.W0.setVisibility(0);
                if (z8cVar != null) {
                    if (getVisibility() == 0) {
                        this.R3.A1();
                    }
                    z8cVar.setVisibility(0);
                    G2(1);
                }
                this.D2 = false;
                a22 a22Var6 = this.R3;
                boolean z12 = a22Var6 != null && a22Var6.a0();
                if (z12) {
                    i0();
                }
                f02 f02Var4 = this.B2;
                if (f02Var4 != null) {
                    if (z12) {
                        f02Var4.setVisibility(0);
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
                if (z8cVar != null && !this.o3) {
                    z8cVar.setVisibility(0);
                    this.k3 = new AnimatorSet();
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(ObjectAnimator.ofFloat(z8cVar, sz1Var, 1.0f));
                    arrayList5.add(ObjectAnimator.ofFloat(z8cVar, (Property<z8c, Float>) property, 1.0f));
                    b32 b32Var5 = this.e9;
                    if (b32Var5 != null) {
                        b32Var5.e(0, false, true);
                    }
                    if (xz1Var4 != null) {
                        ViewPropertyAnimator viewPropertyAnimator5 = this.i2;
                        if (viewPropertyAnimator5 != null) {
                            viewPropertyAnimator5.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 1.0f;
                        arrayList5.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property3, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property, 1.0f));
                        arrayList5.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property2, 1.0f));
                    }
                    a22 a22Var7 = this.R3;
                    boolean z13 = a22Var7 != null && a22Var7.a0();
                    this.D2 = false;
                    if (z13) {
                        i0();
                    }
                    f02 f02Var5 = this.B2;
                    if (f02Var5 != null) {
                        f02Var5.setScaleY(1.0f);
                        f02 f02Var6 = this.B2;
                        if (z13) {
                            f02Var6.setVisibility(0);
                            this.B2.setTag(1);
                            this.B2.setPivotX(cn.M(44.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.B2, (Property<f02, Float>) property3, 1.0f));
                            arrayList5.add(ObjectAnimator.ofFloat(this.B2, (Property<f02, Float>) property, 1.0f));
                            arrayList5.add(p(0.0f));
                        } else {
                            f02Var6.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                            this.B2.setTranslationX(0.0f);
                        }
                    }
                    this.k3.playTogether(arrayList5);
                    this.k3.setDuration(100L);
                    this.k3.addListener(new rz1(this, (byte) 7));
                    this.k3.start();
                    G2(1);
                    if (getVisibility() == 0) {
                        this.R3.A1();
                    }
                }
                c0();
                this.W0.setVisibility(0);
                this.j3 = new AnimatorSet();
                this.n3 = (byte) 4;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<xz1, Float>) property, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<xz1, Float>) property2, 1.0f));
                arrayList6.add(ObjectAnimator.ofFloat(this.W0, (Property<xz1, Float>) property3, 1.0f));
                if (imageView4.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(imageView4, (Property<ImageView, Float>) property3, 0.0f));
                } else if (aVar2.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property3, 0.0f));
                } else if (h22Var.getVisibility() == 0) {
                    arrayList6.add(ObjectAnimator.ofFloat(h22Var, (Property<h22, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(h22Var, (Property<h22, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(h22Var, (Property<h22, Float>) property3, 0.0f));
                } else {
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property2, 0.1f));
                    arrayList6.add(ObjectAnimator.ofFloat(getSendButtonInternal(), (Property<View, Float>) property3, 0.0f));
                }
                this.j3.playTogether(arrayList6);
                this.j3.setDuration(250L);
                this.j3.addListener(new rz1(this, (byte) 8));
                this.j3.start();
            }
        } else if (h22Var.getVisibility() != 0) {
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
                if (z8cVar != null) {
                    this.k3 = new AnimatorSet();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(ObjectAnimator.ofFloat(z8cVar, sz1Var, 0.0f));
                    arrayList7.add(ObjectAnimator.ofFloat(z8cVar, (Property<z8c, Float>) property, 0.5f));
                    this.D2 = false;
                    a22 a22Var8 = this.R3;
                    boolean z14 = a22Var8 != null && a22Var8.a0();
                    if (z14) {
                        i0();
                    }
                    b32 b32Var6 = this.e9;
                    if (b32Var6 != null) {
                        b32Var6.e(0, false, true);
                    }
                    if (xz1Var4 != null) {
                        this.n2 = 0.0f;
                        arrayList7.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property3, 0.0f));
                        arrayList7.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property, 0.5f));
                        arrayList7.add(ObjectAnimator.ofFloat(xz1Var4, (Property<xz1, Float>) property2, 0.5f));
                    }
                    f02 f02Var7 = this.B2;
                    if (f02Var7 != null) {
                        f02Var7.setScaleY(1.0f);
                        f02 f02Var8 = this.B2;
                        if (z14) {
                            f02Var8.setVisibility(0);
                            this.B2.setTag(1);
                            this.B2.setPivotX(cn.M(44.0f));
                            arrayList7.add(p(0.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.B2, (Property<f02, Float>) property3, 1.0f));
                            arrayList7.add(ObjectAnimator.ofFloat(this.B2, (Property<f02, Float>) property, 1.0f));
                        } else {
                            f02Var8.setTranslationX(0.0f);
                            this.B2.setAlpha(1.0f);
                            this.B2.setScaleX(1.0f);
                        }
                    }
                    this.k3.playTogether(arrayList7);
                    this.k3.setDuration(100L);
                    this.k3.addListener(new rz1(this, (byte) 5));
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
                    arrayList8.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property2, 0.1f));
                    arrayList8.add(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property3, 0.0f));
                } else {
                    r152 = 0;
                }
                xz1 xz1Var15 = this.W0;
                if (xz1Var15 != null && xz1Var15.getVisibility() == 0) {
                    xz1 xz1Var16 = this.W0;
                    float[] fArr28 = new float[1];
                    fArr28[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(xz1Var16, (Property<xz1, Float>) property, fArr28));
                    xz1 xz1Var17 = this.W0;
                    float[] fArr29 = new float[1];
                    fArr29[r152] = 0.1f;
                    arrayList8.add(ObjectAnimator.ofFloat(xz1Var17, (Property<xz1, Float>) property2, fArr29));
                    xz1 xz1Var18 = this.W0;
                    float[] fArr30 = new float[1];
                    fArr30[r152] = 0.0f;
                    arrayList8.add(ObjectAnimator.ofFloat(xz1Var18, (Property<xz1, Float>) property3, fArr30));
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
                arrayList8.add(ObjectAnimator.ofFloat(h22Var, (Property<h22, Float>) property, fArr34));
                float[] fArr35 = new float[1];
                fArr35[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(h22Var, (Property<h22, Float>) property2, fArr35));
                float[] fArr36 = new float[1];
                fArr36[r152] = 1.0f;
                arrayList8.add(ObjectAnimator.ofFloat(h22Var, (Property<h22, Float>) property3, fArr36));
                setSlowModeButtonVisible(true);
                this.j3.playTogether(arrayList8);
                this.j3.setDuration(220L);
                this.j3.setInterpolator(m93.h);
                this.j3.addListener(new rz1(this, (byte) 6));
                this.j3.start();
            } else {
                h22Var.setScaleX(1.0f);
                h22Var.setScaleY(1.0f);
                h22Var.setAlpha(1.0f);
                setSlowModeButtonVisible(true);
                c02Var.setScaleX(0.1f);
                c02Var.setScaleY(0.1f);
                c02Var.setAlpha(0.0f);
                aVar2.setVisibility(8);
                getSendButtonInternal().setScaleX(0.1f);
                getSendButtonInternal().setScaleY(0.1f);
                getSendButtonInternal().setAlpha(0.0f);
                getSendButtonInternal().setVisibility(8);
                imageView4.setScaleX(0.1f);
                imageView4.setScaleY(0.1f);
                imageView4.setAlpha(0.0f);
                imageView4.setVisibility(8);
                xz1 xz1Var19 = this.W0;
                if (xz1Var19 == null || xz1Var19.getVisibility() != 0) {
                    i3 = 8;
                } else {
                    this.W0.setScaleX(0.1f);
                    this.W0.setScaleY(0.1f);
                    this.W0.setAlpha(0.0f);
                    i3 = 8;
                    this.W0.setVisibility(8);
                }
                if (z8cVar != null) {
                    z8cVar.setVisibility(i3);
                    if (this.R3 != null && getVisibility() == 0) {
                        this.R3.M();
                    }
                    z4 = false;
                    G2(0);
                    b32 b32Var7 = this.e9;
                    if (b32Var7 != null) {
                        b32Var7.e(0, false, false);
                    }
                    if (xz1Var4 != null) {
                        this.n2 = 0.0f;
                        xz1Var4.setAlpha(0.0f);
                        xz1Var4.setScaleX(0.5f);
                        xz1Var4.setScaleY(0.5f);
                    }
                } else {
                    z4 = false;
                }
                this.D2 = z4;
                a22 a22Var9 = this.R3;
                boolean z15 = a22Var9 != null && a22Var9.a0();
                if (z15) {
                    i0();
                }
                f02 f02Var9 = this.B2;
                if (f02Var9 != null) {
                    if (z15) {
                        f02Var9.setVisibility(0);
                        this.B2.setTag(1);
                    }
                    this.B2.setTranslationX(0.0f);
                    this.B2.setAlpha(1.0f);
                    this.B2.setScaleX(1.0f);
                    this.B2.setScaleY(1.0f);
                }
            }
        }
        e02Var = e02Var2;
        z3 = false;
        if (this.n6) {
        }
    }

    public final boolean R0(boolean z, boolean z2, boolean z3) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        if (Z0()) {
            if (this.X2 == 1 && (tL_replyKeyboardMarkup = this.f3) != null && z && this.e3 != null) {
                if (!tL_replyKeyboardMarkup.is_persistent) {
                    pq7.v1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.i1()).apply();
                }
            }
            if ((z && this.J2 != 0) || z2) {
                f2(0, true);
                q12 q12Var = this.Y0;
                if (q12Var != null) {
                    q12Var.r(true);
                }
                w02 w02Var = this.I0;
                if (w02Var != null) {
                    w02Var.requestFocus();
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
                w02 w02Var2 = this.I0;
                if (w02Var2 != null) {
                    w02Var2.requestFocus();
                }
            }
            return true;
        }
        return false;
    }

    public final void R1(fi7 fi7Var, String str, boolean z, boolean z2) {
        w02 w02Var;
        cqa b;
        String str2;
        if (str == null || getVisibility() != 0 || (w02Var = this.I0) == null) {
            return;
        }
        r16 = null;
        TLRPC.User user = null;
        if (!z) {
            if (this.K0 > 0 && !d()) {
                a22 a22Var = this.R3;
                if (a22Var != null) {
                    h22 h22Var = this.J0;
                    a22Var.N0(h22Var, ((p5b) h22Var.c).getText(), true);
                    return;
                }
                return;
            }
            TLRPC.User a2 = (fi7Var == null || !km3.y(this.I3)) ? null : pq7.v1(this.V.a).a2(Long.valueOf(fi7Var.k.from_id.user_id));
            if ((this.g3 != 1 || z2) && a2 != null && a2.bot && !str.contains("@")) {
                Locale locale = Locale.US;
                b = cqa.b(yz6.m(str, "@", uwc.p(a2)), this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            } else {
                b = cqa.b(str, this.I3, this.L3, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
            }
            yx1 yx1Var = this.H3;
            b.K = yx1Var != null ? yx1Var.e7() : null;
            b.Q = this.G8;
            this.G8 = 0L;
            this.N0.setEffect(0L);
            v(b);
            eqa.B(this.U).q0(b);
            return;
        }
        String obj = w02Var.getText().toString();
        if (fi7Var != null && km3.y(this.I3)) {
            user = pq7.v1(this.V.a).a2(Long.valueOf(fi7Var.k.from_id.user_id));
        }
        TLRPC.User user2 = user;
        if ((this.g3 != 1 || z2) && user2 != null && user2.bot && !str.contains("@")) {
            Locale locale2 = Locale.US;
            str2 = yz6.m(str, "@", uwc.p(user2)) + " " + obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", "");
        } else {
            StringBuilder l = y50.l(str, " ");
            l.append(obj.replaceFirst("^/[a-zA-Z@\\d_]{1,255}(\\s|$)", ""));
            str2 = l.toString();
        }
        this.J3 = true;
        this.I0.setText(str2);
        w02 w02Var2 = this.I0;
        w02Var2.setSelection(w02Var2.getText().length());
        this.J3 = false;
        a22 a22Var2 = this.R3;
        if (a22Var2 != null) {
            a22Var2.D0(this.I0.getText(), true, false);
        }
        if (this.r3 || this.X2 != -1) {
            return;
        }
        u1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (((java.lang.Integer) eqa.B(r9.U).f.g(r9.I3, 0)).intValue() > 0) goto L15;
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
        cn.r(this.L0);
        this.L0 = null;
        TLRPC.ChatFull chatFull = this.V2;
        if (chatFull != null && chatFull.slowmode_seconds != 0 && chatFull.slowmode_next_send_date <= currentTime) {
            boolean z = ((Integer) eqa.B(this.U).h.g(this.I3, 0)).intValue() > 0;
            if (!z) {
            }
            if (!hh2.N(pq7.v1(this.V.a).N0(Long.valueOf(this.V2.id))) && !hh2.i0(this.V2)) {
                i = this.V2.slowmode_seconds;
                this.K0 = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : 2147483646;
                if (this.K0 != 0 || i <= 0) {
                    this.K0 = 0;
                } else {
                    String i0 = cn.i0(Math.max(1, i), false);
                    h22 h22Var = this.J0;
                    ((p5b) h22Var.c).l(i0, false);
                    h22Var.invalidate();
                    a22 a22Var = this.R3;
                    if (a22Var != null) {
                        a22Var.N0(h22Var, ((p5b) h22Var.c).getText(), false);
                    }
                    iz1 iz1Var = new iz1(this, (byte) 2);
                    this.L0 = iz1Var;
                    cn.h3(iz1Var, 100L);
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
                pq7.v1(this.V.a).i3(0, this.V2.id, true);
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
                s02 s02Var = this.l4;
                if (i2 > M) {
                    iz1 iz1Var = new iz1(this, b2);
                    this.Y0.setLayerType(2, null);
                    if (this.w) {
                        this.x = iz1Var;
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        wqd wqdVar = this.d9;
                        int i3 = this.v4 - i;
                        if (wqdVar != null) {
                            animatorSet2.playTogether(ValueAnimator.ofInt(-i3), ValueAnimator.ofInt(-(this.v4 - i)));
                        } else {
                            animatorSet2.playTogether(ObjectAnimator.ofInt(this, s02Var, -i3), ObjectAnimator.ofInt(this.Y0, s02Var, -(this.v4 - i)));
                            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new qy1(this, (byte) 9));
                        }
                        animatorSet2.setDuration(300L);
                        animatorSet2.setInterpolator(m93.f);
                        animatorSet2.addListener(new v5((Object) this, (Object) iz1Var, (byte) 12));
                        this.t4 = animatorSet2;
                        animatorSet2.start();
                    }
                } else {
                    if (this.d9 == null) {
                        this.Y0.getLayoutParams().height = this.v4;
                    }
                    this.e2.requestLayout();
                    w02 w02Var = this.I0;
                    if (w02Var != null) {
                        int selectionStart = w02Var.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        w02 w02Var2 = this.I0;
                        w02Var2.setText(w02Var2.getText());
                        this.I0.setSelection(selectionStart, selectionEnd);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    wqd wqdVar2 = this.d9;
                    int i4 = this.v4 - i;
                    if (wqdVar2 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(-i4), ValueAnimator.ofInt(-(this.v4 - i)));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, s02Var, -i4), ObjectAnimator.ofInt(this.Y0, s02Var, -(this.v4 - i)));
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new qy1(this, (byte) 10));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(m93.f);
                    animatorSet3.addListener(new rz1(this, b));
                    this.t4 = animatorSet3;
                    this.Y0.setLayerType(2, null);
                    animatorSet3.start();
                }
                wqd wqdVar3 = this.d9;
                if (wqdVar3 != null) {
                    ((zqd) wqdVar3).h(M);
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
        w02 w02Var;
        ArrayList arrayList2;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        ds0 ds0Var;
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
            h02 h02Var = this.j1;
            if (h02Var != null) {
                h02Var.a(true);
            }
            c02 c02Var = this.f1;
            if (c02Var != null) {
                c02Var.setVisibility(0);
            }
            sz1 sz1Var = this.U4;
            sz1 sz1Var2 = this.Q4;
            sz1 sz1Var3 = this.S4;
            Property property = View.SCALE_Y;
            Property property2 = View.SCALE_X;
            vz1 vz1Var = this.U0;
            Property property3 = View.ALPHA;
            xz1 xz1Var = this.j2;
            if (z) {
                if (xz1Var != null) {
                    this.n2 = 0.0f;
                    xz1Var.setAlpha(0.0f);
                    xz1Var.setScaleX(0.0f);
                    xz1Var.setScaleY(0.0f);
                }
                this.n = 0.0f;
                this.h = 0.0f;
                E2();
                this.m3 = new AnimatorSet();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(ObjectAnimator.ofFloat(vz1Var, sz1Var3, this.E0 ? 0.5f : 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(vz1Var, sz1Var2, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<yj9, Float>) property3, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<yj9, Float>) property2, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.k1, (Property<yj9, Float>) property, 0.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.i1, (Property<tz1, Float>) property3, 0.0f));
                if (xz1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator = this.i2;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                        this.i2 = null;
                    }
                    this.n2 = 1.0f;
                    arrayList3.add(ObjectAnimator.ofFloat(xz1Var, (Property<xz1, Float>) property3, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(xz1Var, (Property<xz1, Float>) property2, 1.0f));
                    arrayList3.add(ObjectAnimator.ofFloat(xz1Var, (Property<xz1, Float>) property, 1.0f));
                }
                arrayList3.add(ObjectAnimator.ofFloat(this.I0, (Property<w02, Float>) property3, 1.0f));
                arrayList3.add(ObjectAnimator.ofFloat(this.I0, sz1Var, 0.0f));
                l lVar = this.G2;
                if (lVar != null) {
                    arrayList3.add(ObjectAnimator.ofFloat(lVar, (Property<l, Float>) property3, 0.0f));
                    this.G2.h();
                }
                this.m3.playTogether(arrayList3);
                ds0 ds0Var2 = this.p0;
                if (ds0Var2 != null) {
                    ds0Var2.setAlpha(0.0f);
                    this.p0.setScaleY(0.0f);
                    this.p0.setScaleX(0.0f);
                    this.m3.playTogether(ObjectAnimator.ofFloat(this.p0, (Property<ds0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<ds0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<ds0, Float>) property, 1.0f));
                }
                this.m3.setDuration(150L);
                this.m3.addListener(new rz1(this, (byte) 4));
            } else {
                boolean z2 = this.C5;
                yj9 yj9Var = this.k1;
                if (yj9Var != null && !z2) {
                    yj9Var.d();
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ArrayList arrayList4 = new ArrayList();
                boolean z3 = this.g1;
                long j = 600;
                Property property4 = View.TRANSLATION_X;
                if (z3) {
                    arrayList4.add(ObjectAnimator.ofFloat(this.j1, (Property<h02, Float>) property3, 0.0f));
                    arrayList4.add(ObjectAnimator.ofFloat(this.j1, (Property<h02, Float>) property4, -cn.M(20.0f)));
                    arrayList4.add(ObjectAnimator.ofFloat(this.I0, sz1Var, 0.0f));
                    l lVar2 = this.G2;
                    if (lVar2 != null) {
                        arrayList4.add(ObjectAnimator.ofFloat(lVar2, (Property<l, Float>) property3, 0.0f));
                        this.G2.h();
                    }
                    animatorSet4.playTogether(arrayList4);
                    float f = this.s;
                    w02 w02Var2 = this.I0;
                    if (f == 1.0f) {
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(w02Var2, (Property<w02, Float>) property3, 1.0f));
                    } else {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w02Var2, (Property<w02, Float>) property3, 1.0f);
                        ofFloat.setStartDelay(750L);
                        ofFloat.setDuration(200L);
                        animatorSet4.playTogether(ofFloat);
                    }
                } else {
                    w02 w02Var3 = this.I0;
                    if (w02Var3 == null || this.s != 1.0f || z2) {
                        this.K = 0.0f;
                        I2();
                        if (z2 && (w02Var = this.I0) != null) {
                            w02Var.setAlpha(0.0f);
                        }
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I0, (Property<w02, Float>) property3, 1.0f);
                        arrayList = arrayList4;
                        ofFloat2.setStartDelay(z2 ? 600L : 750L);
                        ofFloat2.setDuration(z2 ? 360L : 200L);
                        if (z2) {
                            ofFloat2.setInterpolator(m93.g);
                        }
                        i = 1;
                        animatorSet4.playTogether(ofFloat2);
                    } else {
                        w02Var3.setAlpha(1.0f);
                        this.K = 0.0f;
                        I2();
                        arrayList = arrayList4;
                        i = 1;
                    }
                    if (z2) {
                        arrayList2 = arrayList;
                    } else {
                        pn9 pn9Var = this.l1;
                        float[] fArr = new float[i];
                        fArr[0] = 0.0f;
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(pn9Var, (Property<pn9, Float>) property3, fArr);
                        arrayList2 = arrayList;
                        arrayList2.add(ofFloat3);
                        pn9 pn9Var2 = this.l1;
                        float[] fArr2 = new float[i];
                        fArr2[0] = -cn.M(20.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(pn9Var2, (Property<pn9, Float>) property4, fArr2));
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
                    if (xz1Var != null) {
                        ViewPropertyAnimator viewPropertyAnimator2 = this.i2;
                        if (viewPropertyAnimator2 != null) {
                            viewPropertyAnimator2.cancel();
                            this.i2 = null;
                        }
                        this.n2 = 0.0f;
                        xz1Var.setAlpha(0.0f);
                    }
                    z2();
                    cn.h3(new my1(this, (byte) 8), 260L);
                } else if (xz1Var != null) {
                    ViewPropertyAnimator viewPropertyAnimator3 = this.i2;
                    if (viewPropertyAnimator3 != null) {
                        viewPropertyAnimator3.cancel();
                        this.i2 = null;
                    }
                    this.n2 = 0.0f;
                    xz1Var.setAlpha(0.0f);
                    xz1Var.setScaleX(0.0f);
                    xz1Var.setScaleY(0.0f);
                    animatorSet = new AnimatorSet();
                    this.n2 = 1.0f;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(xz1Var, (Property<xz1, Float>) property3, 1.0f), ObjectAnimator.ofFloat(xz1Var, (Property<xz1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(xz1Var, (Property<xz1, Float>) property, 1.0f));
                    animatorSet.setDuration(150L);
                    this.n = 0.0f;
                    this.h = !z2 ? 0.6f : 0.0f;
                    E2();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    float f2 = z2 ? 0.6f : 0.0f;
                    animatorSet2 = animatorSet;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this.k1, (Property<yj9, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<yj9, Float>) property2, f2), ObjectAnimator.ofFloat(this.k1, (Property<yj9, Float>) property, f2), ObjectAnimator.ofFloat(vz1Var, sz1Var3, !this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(vz1Var, sz1Var2, 1.0f));
                    ds0Var = this.p0;
                    if (ds0Var != null) {
                        ds0Var.setAlpha(0.0f);
                        this.p0.setScaleY(0.0f);
                        this.p0.setScaleX(0.0f);
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.p0, (Property<ds0, Float>) property3, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<ds0, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.p0, (Property<ds0, Float>) property, 1.0f));
                    }
                    animatorSet5.setDuration(!z2 ? 260L : 150L);
                    if (z2) {
                        animatorSet5.setInterpolator(m93.g);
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
                animatorSet52.playTogether(ObjectAnimator.ofFloat(this.k1, (Property<yj9, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<yj9, Float>) property2, f2), ObjectAnimator.ofFloat(this.k1, (Property<yj9, Float>) property, f2), ObjectAnimator.ofFloat(vz1Var, sz1Var3, !this.E0 ? 0.5f : 1.0f), ObjectAnimator.ofFloat(vz1Var, sz1Var2, 1.0f));
                ds0Var = this.p0;
                if (ds0Var != null) {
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
        cn.g3(new iz1(this, (byte) 4));
        if (this.U != i) {
            this.C4.e();
            j38 f = j38.f(this.U);
            int i2 = j38.n2;
            f.n(this, i2);
            j38 f2 = j38.f(this.U);
            int i3 = j38.q2;
            f2.n(this, i3);
            j38 f3 = j38.f(this.U);
            int i4 = j38.r2;
            f3.n(this, i4);
            j38 f4 = j38.f(this.U);
            int i5 = j38.o2;
            f4.n(this, i5);
            j38 f5 = j38.f(this.U);
            int i6 = j38.d6;
            f5.n(this, i6);
            j38 f6 = j38.f(this.U);
            int i7 = j38.g4;
            f6.n(this, i7);
            j38 f7 = j38.f(this.U);
            int i8 = j38.p2;
            f7.n(this, i8);
            j38 f8 = j38.f(this.U);
            int i9 = j38.m2;
            f8.n(this, i9);
            j38 f9 = j38.f(this.U);
            int i10 = j38.s;
            f9.n(this, i10);
            j38 f10 = j38.f(this.U);
            int i11 = j38.t2;
            f10.n(this, i11);
            j38 f11 = j38.f(this.U);
            int i12 = j38.v2;
            f11.n(this, i12);
            j38 f12 = j38.f(this.U);
            int i13 = j38.g2;
            f12.n(this, i13);
            j38 f13 = j38.f(this.U);
            int i14 = j38.B0;
            f13.n(this, i14);
            j38 f14 = j38.f(this.U);
            int i15 = j38.K;
            f14.n(this, i15);
            j38 f15 = j38.f(this.U);
            int i16 = j38.p1;
            f15.n(this, i16);
            j38 f16 = j38.f(this.U);
            int i17 = j38.u2;
            f16.n(this, i17);
            j38 f17 = j38.f(this.U);
            int i18 = j38.U2;
            f17.n(this, i18);
            j38 f18 = j38.f(this.U);
            int i19 = j38.b3;
            f18.n(this, i19);
            j38 f19 = j38.f(this.U);
            int i20 = j38.o5;
            f19.n(this, i20);
            j38 f20 = j38.f(this.U);
            int i21 = j38.W3;
            f20.n(this, i21);
            this.U = i;
            this.V = k5.a(i);
            j38.f(this.U).b(this, i2);
            j38.f(this.U).b(this, i3);
            j38.f(this.U).b(this, i4);
            j38.f(this.U).b(this, i5);
            j38.f(this.U).b(this, i6);
            j38.f(this.U).b(this, i7);
            j38.f(this.U).b(this, i8);
            j38.f(this.U).b(this, i9);
            j38.f(this.U).b(this, i10);
            j38.f(this.U).b(this, i11);
            j38.f(this.U).b(this, i12);
            j38.f(this.U).b(this, i13);
            j38.f(this.U).b(this, i14);
            j38.f(this.U).b(this, i15);
            j38.f(this.U).b(this, i16);
            j38.f(this.U).b(this, i17);
            j38.f(this.U).b(this, i18);
            j38.f(this.U).b(this, i19);
            j38.f(this.U).b(this, i20);
            j38.f(this.U).b(this, i21);
        }
        this.D0 = true;
        if (km3.y(this.I3)) {
            this.D0 = hh2.q(pq7.v1(this.V.a).N0(Long.valueOf(-this.I3)));
        }
        N2(false);
        H2(false);
        w2();
        P();
        L();
        F2(false);
        if (this.I0 != null) {
            yx1 yx1Var = this.H3;
            O2(yx1Var != null && yx1Var.getFragmentBeginToShow());
        }
    }

    public final void S2() {
        e02 e02Var = this.N0;
        if (e02Var == null) {
            return;
        }
        boolean z = this.M1 && this.W1 && !this.x3 && !B1();
        my1 my1Var = this.e6;
        cn.r(my1Var);
        if (z) {
            cn.h3(my1Var, 250L);
        } else {
            e02Var.setIconDimmed(false);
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
        h02 h02Var = this.j1;
        if (h02Var != null) {
            h02Var.a(true);
        }
        pn9 pn9Var = this.l1;
        if (pn9Var != null) {
            pn9Var.setAlpha(1.0f);
            this.l1.setTranslationX(0.0f);
        }
        h02 h02Var2 = this.j1;
        if (h02Var2 != null) {
            h02Var2.setAlpha(1.0f);
            this.j1.setTranslationX(0.0f);
        }
        w02 w02Var = this.I0;
        if (w02Var != null) {
            w02Var.setAlpha(1.0f);
            this.K = 0.0f;
            I2();
            this.I0.requestFocus();
        }
        tz1 tz1Var = this.i1;
        if (tz1Var != null) {
            tz1Var.setVisibility(8);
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
    public final void T1(fi7 fi7Var, ai7 ai7Var, boolean z) {
        float f;
        float f2;
        int i;
        tz1 tz1Var;
        CharSequence charSequence;
        CharSequence charSequence2;
        int i2;
        w02 w02Var;
        w02 w02Var2;
        tz1 tz1Var2;
        boolean z2;
        f02 f02Var;
        if (this.T3 == null && this.W3 == null && this.R2 != fi7Var) {
            d0();
            byte b = 1;
            boolean z3 = this.R2 != null;
            this.R2 = fi7Var;
            this.S2 = z;
            tz1 tz1Var3 = this.s2;
            z8c z8cVar = this.h2;
            ImageView imageView = this.T0;
            xz1 xz1Var = this.j2;
            a aVar = this.d1;
            if (fi7Var != null) {
                this.F8 = ai7Var != null ? ai7Var.j : fi7Var.k.invert_media;
                a0(false);
                this.x2.setOnClickListener(new uy1(this, (byte) 21));
                if (this.R2.D5()) {
                    long j = this.o5;
                    if (j > 0) {
                        this.x2.i(1, j, true);
                        this.x2.setLayoutParams(mgf.e(44, 44, 85));
                        this.x2.requestLayout();
                        tz1Var = tz1Var3;
                        this.x2.setOnLongClickListener(new r(this, fi7Var, ai7Var, b));
                        this.x2.setVisibility(0);
                        this.x2.setScaleX(0.1f);
                        this.x2.setScaleY(0.1f);
                        this.x2.setAlpha(0.0f);
                        this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(m93.f).start();
                        k5 k5Var = this.V;
                        if (z) {
                            this.g0 = pq7.v1(k5Var.a).w1();
                            charSequence = this.R2.v;
                        } else {
                            this.g0 = pq7.v1(k5Var.a).I0();
                            charSequence = this.R2.z;
                        }
                        if (charSequence == null) {
                            w02 w02Var3 = this.I0;
                            TextPaint paint = w02Var3 != null ? w02Var3.getPaint() : null;
                            if (paint == null) {
                                paint = new TextPaint();
                                paint.setTextSize(cn.M(18.0f));
                            }
                            charSequence2 = s(this.R2.k.entities, charSequence, paint.getFontMetricsInt());
                        } else {
                            charSequence2 = "";
                        }
                        if (this.N2 == null && !z3) {
                            w02 w02Var4 = this.I0;
                            this.N2 = (w02Var4 != null || w02Var4.length() <= 0) ? null : this.I0.getText();
                            this.O2 = this.Q3;
                        }
                        fi7 fi7Var2 = this.R2;
                        TLRPC.MessageMedia messageMedia = fi7Var2.k.media;
                        this.Q3 = ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia.manual) && ((i2 = fi7Var2.D) == 0 || i2 == 19);
                        if (this.r3) {
                            dl1 dl1Var = new dl1(this, charSequence2, (byte) 29);
                            this.d0 = dl1Var;
                            cn.h3(dl1Var, 200L);
                        } else {
                            dl1 dl1Var2 = this.d0;
                            if (dl1Var2 != null) {
                                cn.r(dl1Var2);
                                this.d0 = null;
                            }
                            setFieldText(charSequence2);
                        }
                        w02Var = this.I0;
                        if (w02Var != null) {
                            w02Var.requestFocus();
                        }
                        u1();
                        w02Var2 = this.I0;
                        if (w02Var2 != null) {
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w02Var2.getLayoutParams();
                            layoutParams.rightMargin = cn.M(4.0f);
                            this.I0.setLayoutParams(layoutParams);
                        }
                        tz1Var2 = this.i1;
                        if (tz1Var2 == null) {
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) tz1Var2.getLayoutParams();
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
                        z8cVar.setVisibility(8);
                        if (xz1Var != null) {
                            this.n2 = 0.0f;
                            xz1Var.setAlpha(0.0f);
                            xz1Var.setScaleX(0.5f);
                            xz1Var.setScaleY(0.5f);
                        }
                        tz1Var.setVisibility(8);
                        f02Var = this.B2;
                        if (f02Var != null) {
                            f02Var.setVisibility(8);
                        }
                    }
                }
                tz1Var = tz1Var3;
                this.x2.i(1, 0L, true);
                this.x2.setLayoutParams(mgf.e(44, 44, 85));
                this.x2.requestLayout();
                this.x2.setOnLongClickListener(new r(this, fi7Var, ai7Var, b));
                this.x2.setVisibility(0);
                this.x2.setScaleX(0.1f);
                this.x2.setScaleY(0.1f);
                this.x2.setAlpha(0.0f);
                this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(m93.f).start();
                k5 k5Var2 = this.V;
                if (z) {
                }
                if (charSequence == null) {
                }
                if (this.N2 == null) {
                    w02 w02Var42 = this.I0;
                    this.N2 = (w02Var42 != null || w02Var42.length() <= 0) ? null : this.I0.getText();
                    this.O2 = this.Q3;
                }
                fi7 fi7Var22 = this.R2;
                TLRPC.MessageMedia messageMedia2 = fi7Var22.k.media;
                this.Q3 = ((messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) || !messageMedia2.manual) && ((i2 = fi7Var22.D) == 0 || i2 == 19);
                if (this.r3) {
                }
                w02Var = this.I0;
                if (w02Var != null) {
                }
                u1();
                w02Var2 = this.I0;
                if (w02Var2 != null) {
                }
                tz1Var2 = this.i1;
                if (tz1Var2 == null) {
                }
                getSendButtonInternal().setVisibility(8);
                setSlowModeButtonVisible(z2);
                imageView.setVisibility(8);
                aVar.setVisibility(8);
                z8cVar.setVisibility(8);
                if (xz1Var != null) {
                }
                tz1Var.setVisibility(8);
                f02Var = this.B2;
                if (f02Var != null) {
                }
            } else {
                dl1 dl1Var3 = this.d0;
                if (dl1Var3 != null) {
                    cn.r(dl1Var3);
                    this.d0 = null;
                }
                e02 e02Var = this.x2;
                if (e02Var != null) {
                    e02Var.setVisibility(8);
                }
                this.g0 = -1;
                this.R3.h();
                tz1Var3.setVisibility(0);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                imageView.setAlpha(0.0f);
                imageView.setVisibility(8);
                int i3 = this.K0;
                h22 h22Var = this.J0;
                if (i3 <= 0 || d()) {
                    getSendButtonInternal().setScaleX(0.1f);
                    getSendButtonInternal().setScaleY(0.1f);
                    getSendButtonInternal().setAlpha(0.0f);
                    getSendButtonInternal().setVisibility(8);
                    h22Var.setScaleX(0.1f);
                    h22Var.setScaleY(0.1f);
                    h22Var.setAlpha(0.0f);
                    setSlowModeButtonVisible(false);
                    f = 1.0f;
                    z8cVar.setScaleX(1.0f);
                    this.I = 1.0f;
                    z2();
                    z8cVar.setVisibility(0);
                    if (xz1Var != null) {
                        this.n2 = 1.0f;
                        xz1Var.setAlpha(1.0f);
                        xz1Var.setScaleX(1.0f);
                        xz1Var.setScaleY(1.0f);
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
                        h22Var.setScaleX(0.1f);
                        h22Var.setScaleY(0.1f);
                        f2 = 0.0f;
                        h22Var.setAlpha(0.0f);
                        setSlowModeButtonVisible(false);
                        i = 8;
                    } else {
                        f2 = 0.0f;
                        getSendButtonInternal().setScaleX(0.1f);
                        getSendButtonInternal().setScaleY(0.1f);
                        getSendButtonInternal().setAlpha(0.0f);
                        i = 8;
                        getSendButtonInternal().setVisibility(8);
                        h22Var.setScaleX(1.0f);
                        h22Var.setScaleY(1.0f);
                        h22Var.setAlpha(1.0f);
                        setSlowModeButtonVisible(true);
                    }
                    z8cVar.setScaleX(0.01f);
                    this.I = f2;
                    z2();
                    z8cVar.setVisibility(i);
                    if (xz1Var != null) {
                        this.n2 = f2;
                        xz1Var.setAlpha(f2);
                        xz1Var.setScaleX(0.5f);
                        xz1Var.setScaleY(0.5f);
                    }
                    aVar.setScaleX(0.1f);
                    aVar.setScaleY(0.1f);
                    aVar.setAlpha(f2);
                    aVar.setVisibility(i);
                    f = 1.0f;
                }
                i0();
                f02 f02Var2 = this.B2;
                if (f02Var2 != null && f02Var2.getTag() != null) {
                    this.B2.setScaleX(f);
                    this.B2.setScaleY(f);
                    this.B2.setAlpha(f);
                    this.B2.setVisibility(0);
                }
                yx1 yx1Var = this.H3;
                if (yx1Var != null) {
                    yx1Var.L5 = null;
                    yx1Var.c6 = null;
                    ji7 ji7Var = yx1Var.B5;
                    if (ji7Var != null) {
                        ji7Var.e(this.U, null, "", null, null, null);
                    }
                    this.P3 = null;
                    this.Q3 = true;
                    yx1Var.K6();
                }
                d0();
                w02 w02Var5 = this.I0;
                if (w02Var5 != null) {
                    w02Var5.setText(this.N2);
                    w02 w02Var6 = this.I0;
                    w02Var6.setSelection(w02Var6.length());
                }
                this.N2 = null;
                this.Q3 = this.O2;
                if (getVisibility() == 0) {
                    this.R3.A1();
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
        m93 m93Var;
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
            ee2 I0 = I0();
            if (I0 != null) {
                I0.setInputBubbleExtraAlpha(0.0f);
            }
            e02 e02Var = this.N0;
            if (e02Var != null) {
                e02Var.invalidate();
            }
        }
        if (this.G7) {
            this.H7 = z;
            if (!z && (lVar = this.G2) != null) {
                lVar.h();
            }
            if (z) {
                m93Var = m93.g;
                f = 1.0f;
            } else {
                m93Var = m93.h;
                f = 0.0f;
            }
            LinearLayout linearLayout = this.d;
            if (linearLayout != null) {
                ViewPropertyAnimator startDelay = linearLayout.animate().alpha(z ? 0.0f : 1.0f).setStartDelay(z ? 0L : 110L);
                c = 1;
                f2 = f;
                startDelay.setDuration(z ? 80L : 180L).setInterpolator(m93Var).start();
            } else {
                c = 1;
                f2 = f;
            }
            SlideTextView slideTextView = this.c2;
            if (slideTextView != null) {
                slideTextView.animate().alpha(z ? 0.0f : 1.0f).setStartDelay(z ? 0L : 110L).setDuration(z ? 80L : 180L).setInterpolator(m93Var).start();
            }
            byte b = 3;
            byte b2 = 2;
            byte b3 = 4;
            if (!z) {
                float f5 = f2;
                this.N7 = i3(this.N7, this.I7, f5, 0.3f, 0.06f, new qy1(this, b2));
                this.S7 = AnimationUtils.currentAnimationTimeMillis();
                this.O7 = i3(this.O7, this.J7, f5, 0.4f, 0.06f, new qy1(this, b));
                ValueAnimator valueAnimator2 = this.P7;
                float f6 = this.K7;
                if (z) {
                    f3 = 0.44f;
                    f4 = 0.22f;
                } else {
                    f3 = 0.38f;
                    f4 = 0.1f;
                }
                this.P7 = i3(valueAnimator2, f6, f5, f3, f4, new qy1(this, b3));
                ValueAnimator i3 = i3(this.Q7, this.L7, f5, 0.46f, 0.2f, new qy1(this, (byte) 5));
                this.Q7 = i3;
                if (z) {
                    return;
                }
                i3.addListener(new rz1(this, (byte) 13));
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
            ofFloat.addUpdateListener(new ry1(this, f7, f8, f9, f10, (byte) 0));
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
            tz1 tz1Var = this.r2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tz1Var.getLayoutParams();
            int i = z ? this.y2.getLayoutParams().height : 0;
            layoutParams.topMargin = i;
            layoutParams.topMargin = cn.M(9.0f) + i;
            tz1Var.setLayoutParams(layoutParams);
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
        iz1 iz1Var = this.c0;
        if (iz1Var != null) {
            cn.r(iz1Var);
        }
        this.X3 = false;
        this.Y3 = false;
        if (this.Z3) {
            this.g9.a(false, z);
        }
    }

    public final void U1(boolean z, boolean z2) {
        m22 m22Var;
        w02 w02Var;
        tz1 tz1Var;
        vz1 vz1Var = this.U0;
        if (vz1Var != null) {
            if (this.o3 || ((tz1Var = this.i1) != null && tz1Var.getVisibility() == 0)) {
                this.h = 0.0f;
                this.n = 0.0f;
                E2();
                z2 = false;
            }
            m22 m22Var2 = m22.f;
            m22 m22Var3 = m22.e;
            if (!z || this.X2 != 0) {
                q12 q12Var = this.Y0;
                int i = q12Var == null ? pq7.e1().getInt("selected_page", 0) : q12Var.getCurrentPage();
                m22Var = (i == 0 || !((this.B3 || this.C3) && ((w02Var = this.I0) == null || TextUtils.isEmpty(w02Var.getText())))) ? m22Var3 : i == 1 ? m22.c : m22Var2;
            } else if (!this.D0) {
                return;
            } else {
                m22Var = m22.d;
            }
            if (!this.D0 && m22Var == m22Var3) {
                m22Var3 = m22Var2;
            } else if (this.b || m22Var == m22Var3) {
                m22Var3 = m22Var;
            }
            vz1Var.j(m22Var3, z2);
            if (m22Var3 == m22Var2 && this.Y0 == null) {
                x57.e0(this.U).Z0(true, true, false, 0);
                ArrayList arrayList = pq7.v1(this.U).D3;
                int min = Math.min(10, arrayList.size());
                for (int i2 = 0; i2 < min; i2++) {
                    u24.k((CharSequence) arrayList.get(i2));
                }
            }
        }
    }

    public final void U2() {
        ee2 I0 = I0();
        boolean z = cn.B(M0(l8c.X5)) < 0.5f;
        boolean z2 = s9 > 0.0f;
        io0[] io0VarArr = {I0 != null ? I0.r : null, this.V7, null};
        for (int i = 0; i < 3; i++) {
            io0 io0Var = io0VarArr[i];
            if (io0Var != null) {
                ao0 ao0Var = io0Var.w;
                if (z2 && ao0Var != null && !(ao0Var instanceof k22)) {
                    io0Var.q(new k22(ao0Var, z));
                } else if (!z2 && (ao0Var instanceof k22)) {
                    io0Var.q(((k22) ao0Var).a);
                }
                io0Var.updateColors();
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
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            x57.e0(this.U).V1(yx1Var.a(), yx1Var.T5(yx1Var.J5), "", null, null, null, null, 0L, false, true, null);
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
            tk4.g(e, true);
        }
    }

    public final boolean V2() {
        return this.J7 >= 0.999f && this.K7 >= 0.999f;
    }

    public final void W() {
        cn.x1(this.I0);
    }

    public final boolean W0() {
        yc ycVar = this.j7;
        return ycVar != null && ycVar.getVisibility() == 0;
    }

    public final void W1(CharSequence charSequence, boolean z) {
        w02 w02Var = this.I0;
        if (w02Var != null) {
            this.J3 = true;
            w02Var.setText(charSequence);
            this.I0.g(true);
            w02 w02Var2 = this.I0;
            w02Var2.setSelection(w02Var2.getText().length());
            this.J3 = false;
            a22 a22Var = this.R3;
            if (a22Var != null) {
                a22Var.D0(this.I0.getText(), true, z);
            }
        }
    }

    public final float W2() {
        return this.v8 ? m93.g.getInterpolation(Math.min(1.0f, (1.0f - this.M7) * 1.6f)) : Math.min(1.0f, (1.0f - this.M7) * 3.0f);
    }

    public final void X() {
        if (this.p2 != null) {
            return;
        }
        xz1 xz1Var = new xz1(this, getContext(), (byte) 2);
        this.p2 = xz1Var;
        ps9 ps9Var = new ps9(getContext());
        this.M2 = ps9Var;
        xz1Var.setImageDrawable(ps9Var);
        xz1 xz1Var2 = this.p2;
        int i = l8c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        h8c h8cVar = this.N4;
        n9c.s(xz1Var2, i, h8cVar, mode);
        this.M2.a(R.drawable.input_bot2, false);
        this.p2.setScaleType(ImageView.ScaleType.CENTER);
        xz1 xz1Var3 = this.p2;
        int i2 = l8c.c6;
        n9c.R(xz1Var3, l8c.d0(M0(i2), 1, -1), null, n9c.M(i2), h8cVar);
        this.p2.setVisibility(8);
        cn.X3(this.p2, false, 0.1f, true, false);
        if (this.J8 && l8c.h1(h8cVar)) {
            Z1(this.p2, true, this.H8);
        }
        this.h2.addView(this.p2, 0, mgf.o(44, 44));
        this.p2.setOnClickListener(new uy1(this, (byte) 18));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        if ((r3.getLineRight(0) + r0) >= ((r5.getWidth() - r5.getPaddingLeft()) - r5.getPaddingRight())) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X0() {
        if (!W0()) {
            w02 w02Var = this.I0;
            if (w02Var != null) {
                if (TextUtils.isEmpty(w02Var.getCaption())) {
                    w02 w02Var2 = this.I0;
                    int M = cn.M(44.0f);
                    Layout layout = w02Var2.getLayout();
                    if (layout != null) {
                        if (layout.getLineCount() > 0) {
                            if (layout.getLineCount() <= 1) {
                            }
                        }
                    }
                }
                return true;
            }
            if (xo6.a0) {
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
        int M0 = M0(l8c.Je);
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
            ds0 ds0Var = new ds0(getContext());
            this.p0 = ds0Var;
            ds0Var.setOnClickListener(new uy1(this, (byte) 9));
            this.q2.addView(this.p0, mgf.d(-2, 32.0f, 83, 8.0f, 6.0f, 8.0f, 6.0f));
            cn.X3(this.p0, false, 1.0f, true, false);
            ds0 ds0Var2 = this.p0;
            if (!ds0Var2.f) {
                ds0Var2.f = true;
                ds0Var2.h = 1.0f;
                ds0Var2.requestLayout();
                ds0Var2.invalidate();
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
            qqa qqaVar = this.t0;
            M = M2 + ((qqaVar == null || qqaVar.getVisibility() != 0) ? 0 : cn.M(18.0f));
        }
        this.L = f7 - (M * f4);
        yj9 yj9Var = this.k1;
        if (yj9Var != null) {
            yj9Var.setTranslationX(f7);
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
        tz1 tz1Var = this.s2;
        tz1Var.setTranslationX(f6);
        this.C1 = f3;
        tz1Var.setAlpha((1.0f - this.B1) * f3);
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
            pn9 pn9Var = this.l1;
            if (pn9Var != null) {
                pn9Var.setTranslationX(f8);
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

    public final void Y2(Canvas canvas, float f, float f2) {
        float f3;
        if (this.t8 == null) {
            vj9 vj9Var = new vj9(R.raw.chat_audio_record_delete_outline, cn.M(28.0f), cn.M(28.0f), false, null);
            this.t8 = vj9Var;
            vj9Var.F(true);
            this.t8.setCallback(this);
        }
        this.t8.setColorFilter(new PorterDuffColorFilter(M0(l8c.Pf), PorterDuff.Mode.SRC_IN));
        if (this.v8) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.u8;
            f3 = (uptimeMillis < 130 ? m93.g.getInterpolation(uptimeMillis / 130.0f) * 8.0f : uptimeMillis < 1000 ? yz6.b(uptimeMillis - 130, 22.0f, 870.0f, 8.0f) : Math.min(52.0f, (((uptimeMillis - 1000) * 22.0f) / 250.0f) + 30.0f)) / 52.0f;
        } else {
            f3 = 0.0f;
        }
        this.t8.P(false, f3);
        float M = cn.M(28.0f) * f2;
        vj9 vj9Var2 = this.t8;
        RectF rectF = this.Y7;
        float f4 = M / 2.0f;
        vj9Var2.setBounds((int) (rectF.centerX() - f4), (int) (rectF.centerY() - f4), (int) (rectF.centerX() + f4), (int) (rectF.centerY() + f4));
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
        this.f0.setTextColor(M0(l8c.s6));
        this.f0.setTypeface(cn.o());
        this.f0.setCenterAlign(true);
        addView(this.f0, Math.min(2, getChildCount()), mgf.d(44, 20.0f, 85, 3.0f, 0.0f, 0.0f, 44.0f));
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
        ofFloat.addUpdateListener(new qy1(this, (byte) 1));
        this.i8.setStartDelay(j);
        this.i8.setDuration(j2);
        this.i8.setInterpolator(m93.h);
        this.i8.start();
    }

    @Override // gzb
    public final boolean a() {
        ut3 ut3Var = this.m1;
        return ut3Var != null && ut3Var.s();
    }

    public final void a0(boolean z) {
        if (this.x2 != null) {
            return;
        }
        e02 e02Var = new e02(this, getContext(), this.N4);
        this.x2 = e02Var;
        e02Var.setContentDescription(xo6.M0(2131751197, null));
        if (z) {
            anf.a(this.x2);
        }
        this.r2.addView(this.x2, mgf.e(44, 44, 85));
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

    public final void a3() {
        vz1 vz1Var = this.U0;
        if (vz1Var != null && vz1Var.getAlpha() != 1.0f) {
            vz1Var.setAlpha(1.0f);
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
        yj9 yj9Var = this.k1;
        if (yj9Var != null) {
            yj9Var.setAlpha(1.0f);
        }
        ValueAnimator valueAnimator = this.i8;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M7 = 1.0f;
        ee2 I0 = I0();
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
        e02 e02Var = this.N0;
        if (e02Var != null) {
            e02Var.invalidate();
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
        post(new my1(this, (byte) 9));
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.De));
        hashSet.add(Integer.valueOf(l8c.Pf));
        hashSet.add(Integer.valueOf(l8c.j7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.Nf));
        hashSet.add(Integer.valueOf(l8c.Mf));
        hashSet.add(Integer.valueOf(l8c.Je));
    }

    @Override // fob
    public final boolean b() {
        yx1 yx1Var = this.H3;
        return yx1Var != null && yx1Var.S4();
    }

    public final void b0() {
        q12 q12Var = this.Y0;
        if (q12Var != null && q12Var.g1 != hwc.w0) {
            this.f2.removeView(q12Var);
            q12Var = null;
            this.Y0 = null;
        }
        if (q12Var != null) {
            return;
        }
        q12 q12Var2 = new q12(this, this.H3, this.A3, getContext(), this.V2, this.e2, this.l6, this.N4, this.X0, this.d9 != null);
        this.Y0 = q12Var2;
        q12Var2.z0 = true;
        if (!this.l6) {
            q12Var2.updateColors();
        }
        this.Y0.H(true, this.B3, this.C3, true);
        this.Y0.setVisibility(8);
        this.Y0.setShowing(false);
        if (this.d9 != null) {
            q12 q12Var3 = this.Y0;
            q12Var3.A0 = false;
            q12Var3.setShouldDrawBackground(false);
            this.Y0.Z0 = true;
        }
        this.Y0.setDelegate(new u12(this));
        this.Y0.setDragListener(new xyc(this));
        q12 q12Var4 = this.Y0;
        if (q12Var4 != null) {
            q12Var4.J(-this.I3, !this.D0, !this.b);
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
                ofFloat.addUpdateListener(new qy1(this, (byte) 7));
                this.S1.setDuration(200L);
                this.S1.setInterpolator(m93.g);
                this.S1.start();
                return;
            }
        }
        this.R1 = 0.0f;
        ee2 I0 = I0();
        if (I0 != null) {
            I0.setInputBubbleExtraAlpha(1.0f);
        }
        tz1 tz1Var = this.i1;
        if (tz1Var != null) {
            tz1Var.invalidate();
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
        ofFloat.addUpdateListener(new jm(lVar, (byte) 1));
        this.f8.setDuration(120L);
        this.f8.setInterpolator(m93.h);
        this.f8.start();
    }

    @Override // gzb
    public final void c(TextWatcher textWatcher) {
        w02 w02Var = this.I0;
        if (w02Var != null) {
            w02Var.addTextChangedListener(textWatcher);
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
        xz1 xz1Var = new xz1(this, getContext(), (byte) 3);
        this.W0 = xz1Var;
        xz1Var.setScaleType(ImageView.ScaleType.CENTER);
        xz1 xz1Var2 = this.W0;
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(M0(l8c.Fl), false);
        this.x4 = animatedArrowDrawable;
        xz1Var2.setImageDrawable(animatedArrowDrawable);
        this.W0.setVisibility(8);
        this.W0.setScaleX(0.1f);
        this.W0.setScaleY(0.1f);
        this.W0.setAlpha(0.0f);
        xz1 xz1Var3 = this.W0;
        int i = l8c.c6;
        n9c.R(xz1Var3, l8c.d0(M0(i), 1, -1), null, n9c.M(i), this.N4);
        this.s2.addView(this.W0, mgf.e(44, 44, 85));
        this.W0.setOnClickListener(new uy1(this, (byte) 7));
        this.W0.setContentDescription(xo6.M0(2131754879, "AccDescrExpandPanel"));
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
        ee2 I0 = I0();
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
        yj9 yj9Var = this.k1;
        if (yj9Var != null && yj9Var.getWidth() > 0 && (this.k1.getParent() instanceof View)) {
            ((View) this.k1.getParent()).getLocationInWindow(iArr2);
            M = (this.k1.getWidth() / 2.0f) + this.k1.getLeft() + (iArr2[0] - iArr[0]);
        }
        float M2 = cn.M(14.0f);
        this.Y7.set(M - M2, centerY - M2, M + M2, M2 + centerY);
        this.Z7.set(rectF.left, rectF.top, cn.M(22.0f) + width, rectF.bottom);
        this.a8.set(width - cn.M(19.0f), centerY - cn.M(19.0f), width + cn.M(19.0f), centerY + cn.M(19.0f));
        return true;
    }

    @Override // fob
    public final boolean d() {
        yx1 yx1Var = this.H3;
        return yx1Var != null && yx1Var.b8();
    }

    public final void d0() {
        if (this.I0 != null) {
            return;
        }
        Context context = getContext();
        h8c h8cVar = this.N4;
        w02 w02Var = new w02(this, context, h8cVar);
        this.I0 = w02Var;
        int i = Build.VERSION.SDK_INT;
        byte b = 0;
        if (i >= 28) {
            w02Var.setFallbackLineSpacing(false);
        }
        if (i >= 35) {
            this.I0.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        this.I0.setDelegate(new jz1(this));
        yx1 yx1Var = this.H3;
        if (yx1Var == null || yx1Var.getParentLayout() == null || !((ActionBarLayout) yx1Var.getParentLayout()).b) {
            this.I0.setWindowView(this.G3.getWindow().getDecorView());
        } else {
            this.I0.setWindowView(yx1Var.getParentLayout().getWindow().getDecorView());
        }
        TLRPC.EncryptedChat encryptedChat = yx1Var != null ? yx1Var.h : null;
        this.I0.setAllowTextEntitiesIntersection(u2());
        String string = Settings.Secure.getString(getContext().getContentResolver(), "default_input_method");
        int i2 = ((string == null || !string.startsWith("com.samsung")) && encryptedChat != null) ? 285212672 : TLObject.FLAG_28;
        this.I0.setIncludeFontPadding(false);
        this.I0.setImeOptions(i2);
        w02 w02Var2 = this.I0;
        int inputType = w02Var2.getInputType() | 147456;
        this.a = inputType;
        w02Var2.setInputType(inputType);
        F2(false);
        this.I0.setSingleLine(false);
        this.I0.setMaxLines(6);
        this.I0.setTextSize(1, 18.0f);
        this.I0.setGravity(80);
        this.I0.setPadding(0, cn.M(9.0f), 0, cn.M(10.0f));
        this.I0.setBackgroundDrawable(null);
        n9c.X(this.I0, l8c.Fe, h8cVar);
        n9c.G(this.I0, l8c.Sc, h8cVar);
        n9c.C(this.I0, l8c.fg, h8cVar);
        w02 w02Var3 = this.I0;
        int i3 = l8c.Ge;
        n9c.A(w02Var3, i3, h8cVar);
        n9c.D(this.I0, i3, h8cVar);
        n9c.v(this.I0, l8c.He, h8cVar);
        n9c.y(this.I0, l8c.gg, h8cVar);
        w02 w02Var4 = this.I0;
        boolean z = this.O4;
        FrameLayout.LayoutParams d = mgf.d(-1, -2.0f, 80, 52.0f, 0.0f, z ? 50.0f : 2.0f, 1.5f);
        tz1 tz1Var = this.q2;
        tz1Var.addView(w02Var4, 1, d);
        l1a l1aVar = new l1a(this.U, h8cVar, getContext());
        this.u2 = l1aVar;
        l1aVar.setAllowActions(false);
        this.u2.setMaxHeight(cn.M(150.0f));
        this.u2.setMinHeight(cn.M(88.0f));
        this.u2.setVisibility(8);
        this.u2.setPadding(cn.M(8.0f), cn.M(9.0f), cn.M(8.0f), cn.M(10.0f));
        this.u2.setOnClickListener(new uy1(this, (byte) 11));
        tz1Var.addView(this.u2, 2, mgf.d(-1, -2.0f, 80, 44.0f, 0.0f, (z ? 50 : 2) - 8, 1.5f));
        w2();
        this.I0.setOnKeyListener(new x02(this));
        this.I0.setOnEditorActionListener(new y02(this, b));
        this.I0.addTextChangedListener(new z02(this));
        this.I0.addTextChangedListener(new a12(this));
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
        O2(yx1Var != null && yx1Var.getFragmentBeginToShow());
        if (yx1Var != null) {
            yx1Var.N4(false, false);
        }
        G2(this.t7);
    }

    public final void d2(boolean z, boolean z2) {
        String M0;
        c02 c02Var = this.f1;
        if (c02Var == null) {
            return;
        }
        boolean z3 = false;
        if (V0()) {
            z = false;
        }
        this.g1 = z;
        if (z2) {
            SharedPreferences f1 = pq7.f1();
            if (km3.y(this.I3)) {
                TLRPC.Chat N0 = pq7.v1(this.V.a).N0(Long.valueOf(-this.I3));
                if (hh2.T(N0) && !N0.megagroup) {
                    z3 = true;
                }
            }
            f1.edit().putBoolean(z3 ? "currentModeVideoChannel" : "currentModeVideo", z).apply();
        }
        c02Var.j(this.g1 ? m22.b : m22.a, z2);
        c02Var.setContentDescription(xo6.M0(this.g1 ? 2131754731 : 2131754729, null));
        if (l0()) {
            M0 = xo6.M0(2131754870, null);
        } else {
            M0 = xo6.M0(this.g1 ? 2131754731 : 2131754729, null);
        }
        this.d1.setContentDescription(M0);
        n0();
        f22 f22Var = this.d2;
        if (f22Var != null) {
            f22Var.e(l0());
        }
        c02Var.sendAccessibilityEvent(8);
    }

    public final boolean d3() {
        a22 a22Var;
        return o3() && (a22Var = this.R3) != null && !a22Var.F0() && this.I3 == hwc.h(this.U).e();
    }

    /* JADX WARN: Removed duplicated region for block: B:326:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:328:? A[RETURN, SYNTHETIC] */
    @Override // f38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        e02 e02Var;
        TLRPC.ChatFull chatFull;
        TLRPC.Chat N0;
        double d;
        byte[] bArr;
        l02 l02Var;
        xz1 xz1Var;
        int i4 = j38.p2;
        if (i == j38.g4) {
            if (i2 == this.U) {
                w2();
                return;
            }
            return;
        }
        if (i == j38.d6) {
            if (i2 == this.U && objArr.length > 0 && ((Long) objArr[0]).longValue() == n()) {
                x2();
                return;
            }
            return;
        }
        if (i == j38.r4) {
            q12 q12Var = this.Y0;
            if (q12Var != null) {
                q12Var.T.n1();
            }
            n12 n12Var = this.z2;
            if (n12Var != null) {
                ArrayList arrayList = n12Var.n;
                while (r6 < arrayList.size()) {
                    ((lt0) arrayList.get(r6)).invalidate();
                    r6++;
                }
            }
            w02 w02Var = this.I0;
            if (w02Var != null) {
                w02Var.postInvalidate();
                this.I0.q();
                return;
            }
            return;
        }
        if (i == j38.m2) {
            if (((Integer) objArr[0]).intValue() == this.y3) {
                if (this.o3 && !this.e4 && !d()) {
                    this.e4 = true;
                    pq7.v1(this.V.a).U4(this.g1 ? 7 : 1, 0, this.I3, getThreadMessageId(), null);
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
        if (i == j38.s) {
            w02 w02Var2 = this.I0;
            if (w02Var2 == null || !w02Var2.isFocused()) {
                return;
            }
            cn.x1(this.I0);
            return;
        }
        int i5 = 5;
        byte b = 4;
        if (i != j38.o2 && i != i4) {
            if (i == j38.n2) {
                if (((Integer) objArr[0]).intValue() == this.y3) {
                    boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                    this.g1 = !booleanValue;
                    c02 c02Var = this.f1;
                    if (c02Var != null) {
                        c02Var.j(booleanValue ? m22.a : m22.b, true);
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
                    j22 j22Var = this.c1;
                    if (j22Var != null) {
                        j22Var.b(this.a2);
                    }
                    f22 f22Var = this.d2;
                    if (f22Var != null) {
                        f22Var.e = false;
                        return;
                    }
                    return;
                }
                return;
            }
            byte b2 = 9;
            if (i == j38.q2) {
                this.x3 = false;
                this.T3 = null;
                this.W3 = null;
                long j = this.g1 ? 1500L : 800L;
                this.s7 = SystemClock.uptimeMillis() + j;
                cn.h3(new iz1(this, b2), j + 16);
                return;
            }
            if (i == j38.r2) {
                this.s7 = 0L;
                this.T3 = null;
                this.W3 = null;
                j22 j22Var2 = this.c1;
                if (j22Var2 != null) {
                    j22Var2.b(this.a2);
                }
                R(true);
                this.x3 = true;
                K2(0, true);
                return;
            }
            if (i != j38.t2) {
                if (i == j38.v2) {
                    if (this.G3 != null) {
                        this.G3.setVolumeControlStream(((Boolean) objArr[0]).booleanValue() ? 0 : TLObject.FLAG_31);
                        return;
                    }
                    return;
                }
                if (i == j38.g2) {
                    if (this.V3 == null || !MediaController.x().H(this.V3)) {
                        return;
                    }
                    fi7 fi7Var = MediaController.x().y0;
                    fi7 fi7Var2 = this.V3;
                    fi7Var2.b0 = fi7Var.b0;
                    fi7Var2.i0 = fi7Var.i0;
                    return;
                }
                if (i == j38.B0) {
                    vz1 vz1Var = this.U0;
                    if (vz1Var != null) {
                        vz1Var.invalidate();
                        return;
                    }
                    return;
                }
                if (i == j38.K) {
                    if (((Boolean) objArr[6]).booleanValue()) {
                        return;
                    }
                    long longValue = ((Long) objArr[3]).longValue();
                    Integer num = (Integer) objArr[1];
                    if (longValue != this.I3 || (chatFull = this.V2) == null || chatFull.slowmode_seconds == 0 || fi7.r3(num.intValue()) || (N0 = pq7.v1(this.V.a).N0(Long.valueOf(this.V2.id))) == null || hh2.N(N0) || hh2.h0(N0)) {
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
                if (i == j38.p1) {
                    if (this.V2 != null) {
                        R2();
                        return;
                    }
                    return;
                }
                if (i == j38.u2) {
                    this.T3 = null;
                    this.W3 = null;
                    K2(4, true);
                    return;
                }
                if (i != j38.U2) {
                    if (i == j38.b3) {
                        H2(true);
                        return;
                    }
                    if (i != j38.o5) {
                        if (i == j38.W3) {
                            q0();
                            return;
                        }
                        return;
                    } else {
                        if (this.v2 && (e02Var = this.N0) != null) {
                            e02Var.setLocked(!hwc.h(this.U).p());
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
                if (obj instanceof n0d) {
                    this.W3 = (n0d) obj;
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
                    h02 h02Var = this.j1;
                    if (h02Var != null) {
                        String str = this.U3;
                        h02Var.a(false);
                        h02Var.b = 0.0f;
                        h02Var.c = 1.0f;
                        h02Var.a = j2;
                        Utilities.e.b(new fec(h02Var, str, h02Var.k0, b));
                        h02Var.invalidate();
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
                    a22 a22Var = this.R3;
                    if (a22Var != null) {
                        a22Var.p(null, true, 0, 0, 0L);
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
                    long e = hwc.h(this.U).e();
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
                    this.V3 = new fi7(hwc.w0, tL_message, false, true);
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
                    if (z && (xz1Var = this.j2) != null) {
                        this.n2 = 0.0f;
                        xz1Var.setAlpha(0.0f);
                        this.j2.setScaleX(0.0f);
                        this.j2.setScaleY(0.0f);
                    }
                    this.a2 = (long) (1000.0d * d);
                    pn9 pn9Var = this.l1;
                    String str2 = this.U3;
                    if (!pn9Var.W) {
                        pn9Var.r = (float) d;
                        pn9Var.s = floatValue;
                        pn9Var.w = floatValue2;
                        pn9Var.x = false;
                        pn9Var.h.t(cn.h0((int) Math.round(Math.max(1.0d, d)), false, false), false, true);
                        pn9Var.f.a(false, false);
                        m2d m2dVar = pn9Var.n;
                        if (m2dVar == null) {
                            m2dVar = new m2d();
                            pn9Var.n = m2dVar;
                            m2dVar.N = new zp8(pn9Var, b2);
                        }
                        m2dVar.i0(Uri.fromFile(new File(str2)), "other");
                        pn9Var.i(false);
                        pn9Var.O = 0;
                        pn9Var.P = bArr;
                        Bitmap bitmap2 = pn9Var.V0;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            l02Var = null;
                            pn9Var.V0 = null;
                        } else {
                            l02Var = null;
                        }
                        pn9Var.Y0 = l02Var;
                        pn9Var.Z0 = false;
                        pn9Var.S0 = -1;
                        pn9Var.L0.a();
                        pn9Var.K0.a();
                        pn9Var.invalidate();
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
                    if (!z || !pq7.f1().getBoolean("design_voice_live_field", true) || this.Q2 || this.T3 == null) {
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
        q12 q12Var;
        pn9 pn9Var;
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
        ee2 I0;
        io0 io0Var;
        ao0 ao0Var;
        boolean z2 = this.G7;
        RectF rectF = this.a8;
        if (z2) {
            c3(false);
            float i5 = Utilities.i(this.I7, 1.2f, -0.2f);
            RectF rectF2 = this.W7;
            float f8 = rectF2.left;
            RectF rectF3 = this.Z7;
            float z3 = rl4.z(rectF3.left, f8, i5, f8);
            float f9 = rectF2.top;
            float z4 = rl4.z(rectF3.top, f9, i5, f9);
            float f10 = rectF2.right;
            float z5 = rl4.z(rectF3.right, f10, i5, f10);
            float f11 = rectF2.bottom;
            float z6 = rl4.z(rectF3.bottom, f11, i5, f11);
            RectF rectF4 = this.X7;
            rectF4.set(z3, z4, z5, z6);
            io0 io0Var2 = this.V7;
            if (io0Var2 == null && this.N1 != null && (I0 = I0()) != null && (io0Var = I0.r) != null && (ao0Var = io0Var.w) != null) {
                io0Var2 = this.N1.c(this, ao0Var, false);
                this.V7 = io0Var2;
            }
            io0 io0Var3 = io0Var2;
            if (io0Var3 != null) {
                io0Var3.s(rectF4.height() / 2.0f);
                io0Var3.setBounds((int) rectF4.left, (int) rectF4.top, (int) rectF4.right, (int) rectF4.bottom);
                boolean z7 = this.v8;
                float f12 = this.M7;
                if (z7) {
                    f12 = Math.min(f12, 1.0f - n3());
                }
                if (f12 < 1.0f) {
                    f = 2.0f;
                    canvas2 = canvas;
                    int saveLayerAlpha = canvas2.saveLayerAlpha(rectF4.left - cn.M(4.0f), rectF4.top - cn.M(4.0f), rectF4.right + cn.M(4.0f), rectF4.bottom + cn.M(4.0f), (int) (f12 * 255.0f));
                    io0Var3.setAlpha(j38.d4);
                    io0Var3.draw(canvas2);
                    canvas2.restoreToCount(saveLayerAlpha);
                } else {
                    canvas2 = canvas;
                    f = 2.0f;
                    io0Var3.setAlpha(j38.d4);
                    io0Var3.draw(canvas2);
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
                        paint.setAlpha((int) xyb.C(i6, 255.0f, 0.45f, 1.0f - n3()));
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
                        float n3 = f5 - n3();
                        if (n3 <= f6) {
                            this.w8.recycle();
                            this.w8 = null;
                        } else {
                            Paint paint2 = this.A8;
                            paint2.setAlpha((int) (i6 * f7 * n3));
                            canvas2.drawBitmap(this.w8, (Rect) null, this.y8, paint2);
                            invalidate();
                        }
                    }
                    canvas2.restoreToCount(save);
                    Y2(canvas2, i6, (((float) Math.sin(Utilities.i((r5 - 0.55f) / f4, r2, f6) * 3.141592653589793d)) * 0.14f) + f5);
                } else {
                    View view = null;
                    h02 h02Var = this.j1;
                    if (h02Var != null && (h02Var.getParent() instanceof View)) {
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
                    long e = dg9.e(this.a2, 1000.0f, 1);
                    float M11 = cn.M(12.0f);
                    TextPaint textPaint = this.x7;
                    dg9.p(textPaint, M11);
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
                    textPaint.setAlpha(j38.d4);
                    Y2(canvas2, i6, 1.0f);
                }
                q12Var = this.Y0;
                if (q12Var == null && q12Var.getVisibility() == 0 && this.Y0.getStickersExpandOffset() != 0.0f) {
                    canvas2.save();
                    canvas2.clipRect(i, cn.M(f), getMeasuredWidth(), getMeasuredHeight());
                    canvas2.translate(0.0f, -this.Y0.getStickersExpandOffset());
                    super.dispatchDraw(canvas);
                    canvas2.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                if (this.G7 && (V2() || (this.J7 >= 0.999f && this.K7 >= 0.999f))) {
                    c3(false);
                    z = this.v8;
                    float f27 = this.M7;
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 1.0f;
                        f27 *= 1.0f - n3();
                    }
                    X2(canvas2, rectF, f2, f27);
                    if (this.v8 && n3() < f2) {
                        invalidate();
                    }
                }
                if (this.M1 || (pn9Var = this.l1) == null || pn9Var.getTrimProgress() <= 0.0f) {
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
        q12Var = this.Y0;
        if (q12Var == null) {
        }
        super.dispatchDraw(canvas);
        if (this.G7) {
            c3(false);
            z = this.v8;
            float f272 = this.M7;
            if (z) {
            }
            X2(canvas2, rectF, f2, f272);
            if (this.v8) {
                invalidate();
            }
        }
        if (this.M1) {
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        tz1 tz1Var = this.r2;
        if (view != tz1Var || !this.v8 || !this.G7) {
            boolean z = view == this.y2 || view == tz1Var;
            if (z) {
                float measuredHeight = getMeasuredHeight() - this.f9.f;
                canvas.save();
                if (view == tz1Var) {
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
        vz1 vz1Var = this.U0;
        if (vz1Var != null) {
            vz1Var.setAlpha(W2());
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

    @Override // fob
    public final void e(TLRPC.Document document, String str, Object obj, bi7 bi7Var, boolean z, boolean z2, int i, int i2) {
        if (this.o9) {
            return;
        }
        nx1 nx1Var = this.N3;
        yx1 yx1Var = this.H3;
        if (nx1Var != null && yx1Var != null && nx1Var.f) {
            yx1Var.Fc();
            return;
        }
        if (!d() || i != 0) {
            el.X(this.U, this.I3, 1, new oy1(this, document, str, bi7Var, z2, i, i2, obj, z));
            return;
        }
        el.I(this.G3, yx1Var.a(), new ny1(this, document, str, obj, bi7Var, z), this.N4);
    }

    public final void e0() {
        if (this.i1 != null) {
            return;
        }
        tz1 tz1Var = new tz1(this, getContext(), (byte) 3);
        this.i1 = tz1Var;
        byte b = 0;
        tz1Var.setVisibility(this.T3 == null ? 8 : 0);
        this.i1.setFocusable(true);
        this.i1.setFocusableInTouchMode(true);
        this.i1.setClickable(true);
        this.q2.addView(this.i1, mgf.e(-1, 44, 80));
        yj9 yj9Var = new yj9(getContext());
        this.k1 = yj9Var;
        yj9Var.setScaleType(ImageView.ScaleType.CENTER);
        this.k1.f(R.raw.chat_audio_record_delete_2, 28, 28, null);
        this.k1.getAnimatedDrawable().q0 = true;
        this.H5 = this.k1.getAnimatedDrawable();
        L2();
        this.k1.setContentDescription(xo6.M0(2131751521, "Delete"));
        yj9 yj9Var2 = this.k1;
        int i = l8c.c6;
        l4a d0 = l8c.d0(M0(i), 1, -1);
        j9c M = n9c.M(i);
        h8c h8cVar = this.N4;
        n9c.R(yj9Var2, d0, null, M, h8cVar);
        this.i1.addView(this.k1, mgf.c(44.0f, 44));
        this.k1.setOnClickListener(new uy1(this, (byte) 17));
        h02 h02Var = new h02(this, getContext());
        this.j1 = h02Var;
        h02Var.setVisibility(4);
        h02 h02Var2 = this.j1;
        h02Var2.W = !this.l6;
        h02Var2.setRoundFrames(true);
        this.j1.setDelegate(new i02(this, b));
        this.i1.addView(this.j1, mgf.d(-1, -1.0f, 19, 56.0f, 0.0f, 8.0f, 0.0f));
        Context context = getContext();
        t3d t3dVar = new t3d(context);
        TextPaint textPaint = new TextPaint(1);
        t3dVar.d = textPaint;
        t3dVar.e = -1L;
        textPaint.setTextSize(cn.M(14.0f));
        t3dVar.b = context.getDrawable(R.drawable.tooltip_arrow);
        t3dVar.a = l8c.Z(cn.M(5.0f), l8c.v0(null, l8c.bg, false));
        t3dVar.b();
        t3dVar.setTime(0);
        this.j1.setTimeHintView(t3dVar);
        this.e2.addView(t3dVar, mgf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 52.0f));
        pn9 pn9Var = new pn9(getContext(), h8cVar);
        this.l1 = pn9Var;
        this.i1.addView(pn9Var, mgf.d(-1, 32.0f, 19, 44.0f, 0.0f, 4.0f, 0.0f));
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

    public final void e2(fi7 fi7Var, nx1 nx1Var, fi7 fi7Var2) {
        fi7 fi7Var3;
        yx1 yx1Var = this.H3;
        boolean z = (yx1Var == null || !yx1Var.Z7() || this.M3 == fi7Var2) ? false : true;
        if (fi7Var != null) {
            if (this.O3 == null && (fi7Var3 = this.e3) != this.L3) {
                this.O3 = fi7Var3;
            }
            this.L3 = fi7Var;
            this.N3 = nx1Var;
            this.M3 = fi7Var2;
            if (yx1Var == null || !yx1Var.B4 || yx1Var.q4 != fi7Var) {
                Q1(fi7Var, true, true);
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
        a22 a22Var = this.R3;
        TL_stories.StoryItem y0 = a22Var != null ? a22Var.y0() : null;
        MediaController x = MediaController.x();
        fi7 threadMessage = getThreadMessage();
        x.q1 = fi7Var;
        x.r1 = threadMessage;
        x.s1 = y0;
        F2(z);
    }

    public final boolean e3() {
        return d3() ? this.w7 : this.S;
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
        if (this.d2 == null || this.F2 == null || this.G1 || !ol6.e(360928) || !this.F2.isShown()) {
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
            int M0 = M0(l8c.Of) | (-16777216);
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
                iArr2[i12] = or2.f(f19, M0, i7);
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
            bfb bfbVar = this.O5;
            if (bfbVar == null) {
                bfbVar = new bfb(2400);
                this.O5 = bfbVar;
            }
            bfbVar.a();
            this.O5.e(false);
            bfb bfbVar2 = this.O5;
            bfbVar2.u = iArr2;
            bfbVar2.t = true;
            bfbVar2.v = l8c.I.o() ? 0.12f : 0.0f;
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
            bfb bfbVar3 = this.O5;
            bfbVar3.T = 0.0f;
            bfbVar3.S = 0.0f;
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
                            float y = y50.y(f32, 3.0f, f23, f12);
                            float y2 = y50.y(f28, 2.0f, f23, measuredHeight);
                            if (z2) {
                                A = z3(min2, f33, y, y2, max3, v3(i32 + 15));
                                f13 = f18;
                                f14 = f17;
                                this.O5.k(min2, f33, ds1.g(v32, 0.2f, 0.38f, min2 - y, y), Math.min(f33, measuredHeight) - (((v34 * 10.0f) + 6.0f) * f23), y, y2, A, f35, u3(iArr6, w3(i28)));
                                bfb bfbVar4 = this.O5;
                                float abs = (Math.abs(y - min2) * 1.35f) / A;
                                bfbVar4.f(Math.max(-abs, Math.min(abs, max3)));
                            } else {
                                f13 = f18;
                                f14 = f17;
                                A = xyb.A(i33, 0.16f, 0.92f, (v3(i32 + 15) * 0.16f) + 0.5f);
                                this.O5.k(min2, f33, ds1.g(v32, 0.25f, f25, f12 - min2, min2), Math.min(f33, measuredHeight) - (((v34 * 22.0f) + 8.0f) * f23), y, y2, A, f35, u3(iArr6, w3(i28)));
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
                            if (sqrt < cn.M(1.0f)) {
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
                            float y3 = y50.y(f45, 3.0f, f23, f39);
                            float y4 = y50.y(f41, 2.0f, f23, measuredHeight);
                            if (z2) {
                                f8 = f49;
                                f5 = max3;
                                v3 = z3(min4, f46, y3, y4, max3, v3(i40 + 10)) * 1.08f;
                                f4 = f23;
                                f9 = f6;
                                this.O5.k(min4, f46, ds1.g(v35, 0.2f, 0.38f, min4 - y3, y3), Math.min(f46, measuredHeight) - (((v36 * 10.0f) + 6.0f) * f4), y3, y4, v3, f8, u3(iArr6, w3(i38)));
                                bfb bfbVar5 = this.O5;
                                float abs2 = (Math.abs(y3 - min4) * 1.35f) / v3;
                                bfbVar5.f(Math.max(-abs2, Math.min(abs2, f5)));
                            } else {
                                f8 = f49;
                                f4 = f23;
                                f9 = f6;
                                f5 = max3;
                                v3 = (v3(i40 + 10) * 0.2f) + 0.56f;
                                this.O5.k(min4, f46, ds1.g(v35, 0.25f, 0.3f, f39 - min4, min4), Math.min(f46, measuredHeight) - (((v36 * 22.0f) + 8.0f) * f4), y3, y4, v3, f8, u3(iArr6, w3(i38)));
                            }
                            bfb bfbVar6 = this.O5;
                            int i42 = bfbVar6.D;
                            int i43 = ((i42 + r15) - 1) % bfbVar6.c;
                            bfbVar6.x[i43] = f50 * v38;
                            bfbVar6.y[i43] = f9 * v38;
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
            ofFloat.addUpdateListener(new vy1(this, this.d2, cn.M(3.0f) + cn.M(12.0f), this.F2));
            ofFloat.addListener(new qz1(this));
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
                ofFloat.addUpdateListener(new qy1(this, (byte) 11));
                this.z0.addListener(new qz1(this, z2, b));
                this.z0.setDuration(220L);
                this.z0.setInterpolator(m93.f);
                this.z0.start();
            } else {
                this.A0 = z2 ? 1.0f : 0.0f;
                q12 q12Var = this.Y0;
                if (q12Var != null) {
                    q12Var.Y();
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

    public final void g0() {
        t9 = new WeakReference(this);
        l lVar = this.G2;
        i6b i6bVar = this.e2;
        if (lVar == null) {
            l lVar2 = new l(this, getContext());
            this.G2 = lVar2;
            lVar2.setVisibility(8);
            i6bVar.addView(this.G2, mgf.e(-1, -2, 80));
        }
        if (this.F2 != null) {
            return;
        }
        RecordCircle recordCircle = new RecordCircle(getContext());
        this.F2 = recordCircle;
        recordCircle.setVisibility(8);
        i6bVar.addView(this.F2, mgf.e(-1, -2, 80));
        n nVar = new n(this, getContext());
        this.U7 = nVar;
        i6bVar.addView(nVar, i6bVar.indexOfChild(this.F2), mgf.e(j38.P2, j38.P2, 51));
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
            a22 a22Var = this.R3;
            if (a22Var != null) {
                a22Var.K0();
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
            s02 s02Var = this.l4;
            final byte b4 = 0;
            i6b i6bVar = this.e2;
            if (z5) {
                if (z4) {
                    j38.e().k(j38.l1, 1);
                }
                int height = i6bVar.getHeight();
                this.g2 = height;
                int M = ((((height - cn.m) - cn.n) - cn.M(6.0f)) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - getHeight();
                this.v4 = M;
                if (this.J2 == 2) {
                    this.v4 = Math.min(M, cn.M(175.0f) + i);
                }
                if (this.d9 == null) {
                    this.Y0.getLayoutParams().height = this.v4;
                }
                i6bVar.requestLayout();
                if (this.l6) {
                    i6bVar.setForeground(new ce1(this));
                }
                w02 w02Var = this.I0;
                if (w02Var != null) {
                    int selectionStart = w02Var.getSelectionStart();
                    int selectionEnd = this.I0.getSelectionEnd();
                    w02 w02Var2 = this.I0;
                    w02Var2.setText(w02Var2.getText());
                    this.I0.setSelection(selectionStart, selectionEnd);
                }
                if (z2) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    wqd wqdVar = this.d9;
                    int i2 = this.v4 - i;
                    if (wqdVar != null) {
                        animatorSet2.playTogether(ValueAnimator.ofInt(-i2), ValueAnimator.ofInt(-(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofInt(this, s02Var, -i2), ObjectAnimator.ofInt(this.Y0, s02Var, -(this.v4 - i)), ObjectAnimator.ofFloat(this.x4, "animationProgress", 1.0f));
                    }
                    animatorSet2.setDuration(300L);
                    animatorSet2.setInterpolator(m93.f);
                    if (this.d9 == null) {
                        ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: hz1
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
                    animatorSet2.addListener(new rz1(this, b3));
                    this.t4 = animatorSet2;
                    this.Y0.setLayerType(2, null);
                    rpVar.d();
                    this.u4 = 0.0f;
                    i6bVar.invalidate();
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
                wqd wqdVar2 = this.d9;
                if (wqdVar2 != null) {
                    ((zqd) wqdVar2).h(this.v4);
                }
            } else {
                if (z4) {
                    j38.e().k(j38.m1, 1);
                }
                if (z2) {
                    this.s4 = true;
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    if (this.d9 != null) {
                        animatorSet3.playTogether(ValueAnimator.ofInt(0), ValueAnimator.ofInt(0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                    } else {
                        animatorSet3.playTogether(ObjectAnimator.ofInt(this, s02Var, 0), ObjectAnimator.ofInt(this.Y0, s02Var, 0), ObjectAnimator.ofFloat(this.x4, "animationProgress", 0.0f));
                    }
                    animatorSet3.setDuration(300L);
                    animatorSet3.setInterpolator(m93.f);
                    if (this.d9 == null) {
                        ((ObjectAnimator) animatorSet3.getChildAnimations().get(0)).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: hz1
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
                    i6bVar.invalidate();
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
                    i6bVar.requestLayout();
                    i6bVar.setForeground(null);
                    i6bVar.setWillNotDraw(false);
                    AnimatedArrowDrawable animatedArrowDrawable2 = this.x4;
                    if (animatedArrowDrawable2 != null) {
                        animatedArrowDrawable2.setAnimationProgress(0.0f);
                    }
                }
                wqd wqdVar3 = this.d9;
                if (wqdVar3 != null) {
                    ((zqd) wqdVar3).h(i);
                }
            }
            xz1 xz1Var = this.W0;
            if (xz1Var != null) {
                if (this.r4) {
                    xz1Var.setContentDescription(xo6.M0(2131754889, "AccDescrCollapsePanel"));
                } else {
                    xz1Var.setContentDescription(xo6.M0(2131754879, "AccDescrExpandPanel"));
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
            ee2 I0 = I0();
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

    public dy1 getBotWebViewButton() {
        if (this.o0 == null) {
            dy1 dy1Var = new dy1(getContext());
            this.o0 = dy1Var;
            dy1Var.setVisibility(8);
            Y();
            this.o0.setBotMenuButton(this.p0);
            this.q2.addView(this.o0, mgf.e(-1, -1, 80));
        }
        return this.o0;
    }

    public int getCursorPosition() {
        w02 w02Var = this.I0;
        if (w02Var == null) {
            return 0;
        }
        return w02Var.getSelectionStart();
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

    @Override // gzb
    public float getEditFieldBottomOffset() {
        if (this.I0 == null) {
            return 0.0f;
        }
        return ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin - cn.M(1.5f);
    }

    @Override // gzb
    public Editable getEditText() {
        w02 w02Var = this.I0;
        if (w02Var == null) {
            return null;
        }
        return w02Var.getText();
    }

    public fi7 getEditingMessageObject() {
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

    public p94 getEmojiView() {
        return this.Y0;
    }

    public float getExitTransition() {
        return this.d5;
    }

    @Override // gzb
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
        ji7 ji7Var;
        hi7 hi7Var;
        yx1 yx1Var = this.H3;
        int size = (yx1Var == null || (ji7Var = yx1Var.B5) == null || (hi7Var = ji7Var.b) == null) ? 0 : hi7Var.g.size();
        w02 w02Var = this.I0;
        if (w02Var == null || TextUtils.isEmpty(w02Var.getText())) {
            if (this.V3 == null) {
            }
            size++;
        } else {
            String obj = this.I0.getText().toString();
            pv3 pv3Var = eqa.M;
            String trim = obj.trim();
            if (trim.length() != 0) {
                while (obj.startsWith("\n")) {
                    obj = obj.substring(1);
                }
                while (obj.endsWith("\n")) {
                    obj = ax2.n(1, 0, obj);
                }
                trim = obj;
            }
            int w1 = pq7.v1(this.V.a).w1();
            if (trim.length() != 0) {
                size += (int) Math.ceil(trim.length() / w1);
            }
            size++;
        }
        return Math.max(1, size);
    }

    public RecordCircle getRecordCircle() {
        return this.F2;
    }

    public long getRecordTimerStartTime() {
        j22 j22Var = this.c1;
        if (j22Var == null || !j22Var.a) {
            return 0L;
        }
        return j22Var.d;
    }

    public fi7 getReplyingMessageObject() {
        return this.L3;
    }

    public int getRestingFieldHeight() {
        w02 w02Var = this.I0;
        if (w02Var == null) {
            return cn.M(44.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w02Var.getLayoutParams();
        return Math.max(cn.M(44.0f), this.I0.getLineHeight() + this.I0.getPaddingBottom() + this.I0.getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin);
    }

    public int getSelectionLength() {
        w02 w02Var = this.I0;
        if (w02Var == null) {
            return 0;
        }
        try {
            return w02Var.getSelectionEnd() - this.I0.getSelectionStart();
        } catch (Exception e) {
            tk4.g(e, true);
            return 0;
        }
    }

    public View getSendButton() {
        return getSendButtonInternal().getVisibility() == 0 ? getSendButtonInternal() : this.d1;
    }

    public View getSendButtonInternal() {
        return this.N0;
    }

    public uk7 getSendMessageSuggestionParams() {
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            return yx1Var.C5;
        }
        return null;
    }

    public long getSendMonoForumPeerId() {
        yx1 yx1Var = this.H3;
        if (yx1Var != null) {
            return yx1Var.q7();
        }
        return 0L;
    }

    public qqa getSenderSelectView() {
        return this.t0;
    }

    public i6b getSizeNotifierLayout() {
        return this.e2;
    }

    public float getSlideToCancelProgress() {
        return this.a5;
    }

    public CharSequence getSlowModeTimer() {
        if (this.K0 > 0) {
            return ((p5b) this.J0.c).getText();
        }
        return null;
    }

    public long getStarsPrice() {
        yx1 yx1Var = this.H3;
        return yx1Var != null ? yx1Var.getMessagesController().P1(yx1Var.a()) : pq7.v1(this.U).P1(this.I3);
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
        tL_textWithEntities.entities = x57.e0(hwc.w0).Z(charSequenceArr, true, true);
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

    public vqc getTrendingStickersAlert() {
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
        this.q2.addView(this.h1, mgf.c(44.0f, -1));
        this.h1.setOnTouchListener(new s8((byte) 26));
        b6 b6Var2 = this.h1;
        SlideTextView slideTextView = new SlideTextView(getContext());
        this.c2 = slideTextView;
        b6Var2.addView(slideTextView, mgf.d(-1, -1.0f, 0, 45.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        this.d.setPadding(cn.M(13.0f), 0, 0, 0);
        this.d.setFocusable(false);
        LinearLayout linearLayout2 = this.d;
        f22 f22Var = new f22(this, getContext());
        this.d2 = f22Var;
        linearLayout2.addView(f22Var, mgf.t(28, 28, 16, 0, 0, 0, 0));
        this.d2.e(l0());
        this.d2.setOnClickListener(new uy1(this, (byte) 0));
        LinearLayout linearLayout3 = this.d;
        j22 j22Var = new j22(this, getContext());
        this.c1 = j22Var;
        linearLayout3.addView(j22Var, mgf.t(-1, -1, 16, 6, 0, 0, 0));
        this.h1.addView(this.d, mgf.e(-1, -1, 16));
    }

    public final void h1(TLRPC.Document document, String str, bi7 bi7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        if (this.K0 > 0 && !d()) {
            a22 a22Var = this.R3;
            if (a22Var != null) {
                h22 h22Var = this.J0;
                a22Var.N0(h22Var, ((p5b) h22Var.c).getText(), true);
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
        a22 a22Var2 = this.R3;
        TL_stories.StoryItem y0 = a22Var2 != null ? a22Var2.y0() : null;
        eqa B = eqa.B(this.U);
        long j = this.I3;
        fi7 fi7Var = this.L3;
        fi7 threadMessage = getThreadMessage();
        nx1 nx1Var = this.N3;
        boolean z3 = obj instanceof TLRPC.TL_messages_stickerSet;
        yx1 yx1Var = this.H3;
        B.t0(document, str, j, fi7Var, threadMessage, y0, nx1Var, bi7Var, z, i, i2, z3, obj, yx1Var != null ? yx1Var.e7() : null, l.longValue(), getSendMonoForumPeerId(), getSendMessageSuggestionParams());
        a22 a22Var3 = this.R3;
        if (a22Var3 != null) {
            a22Var3.p(null, true, i, 0, 0L);
        }
        if (z2) {
            setFieldText("");
        }
        x57.e0(this.U).d(0, obj, document, (int) (System.currentTimeMillis() / 1000), false);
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
                int i = l8c.Fl;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                h8c h8cVar = this.N4;
                n9c.s(imageView3, i, h8cVar, mode);
                this.o2.setImageResource(R.drawable.input_suggest_paid_24);
                ImageView imageView4 = this.o2;
                int i2 = l8c.c6;
                n9c.R(imageView4, l8c.d0(M0(i2), 1, -1), null, n9c.M(i2), h8cVar);
                if (this.o9) {
                    this.o2.setTranslationX(cn.M(42.0f));
                    this.r2.addView(this.o2, mgf.d(44, 44.0f, 85, 0.0f, 0.0f, 50.0f, 0.0f));
                } else {
                    this.h2.addView(this.o2, 0, mgf.o(44, 44));
                }
                this.o2.setOnClickListener(new uy1(this, b));
                this.o2.setContentDescription(xo6.M0(2131754917, null));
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
            ofFloat.addUpdateListener(new qy1(this, (byte) 16));
            this.q5.addListener(new qz1(this, z, b));
            this.q5.setDuration(220L);
            this.q5.setInterpolator(m93.h);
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
        if (this.B2 != null || this.H3 == null) {
            return;
        }
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.input_calendar1).mutate();
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.input_calendar2).mutate();
        int i = l8c.Fl;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        h8c h8cVar = this.N4;
        n9c.x(this, mutate, i, h8cVar, mode);
        n9c.x(this, mutate2, l8c.Uf, h8cVar, mode);
        sr2 sr2Var = new sr2(mutate, mutate2);
        f02 f02Var = new f02(this, getContext());
        this.B2 = f02Var;
        f02Var.setImageDrawable(sr2Var);
        this.B2.setVisibility(8);
        this.B2.setContentDescription(xo6.M0(2131745407, null));
        this.B2.setScaleType(ImageView.ScaleType.CENTER);
        f02 f02Var2 = this.B2;
        int i2 = l8c.c6;
        n9c.R(f02Var2, l8c.d0(M0(i2), 1, -1), null, n9c.M(i2), h8cVar);
        this.q2.addView(this.B2, 2, mgf.e(44, 44, 85));
        this.B2.setOnClickListener(new uy1(this, (byte) 5));
        this.B2.setTranslationX(0.0f);
    }

    public final void i1(TL_keyboard.KeyboardButton keyboardButton) {
        yx1 yx1Var;
        boolean z = this.L3 != null && (yx1Var = this.H3) != null && yx1Var.B4 && yx1Var.c() == ((long) this.L3.i1());
        fi7 fi7Var = ((this.L3 == null || z) && !vs0.d(this.U, this.I3)) ? km3.y(this.I3) ? this.e3 : null : this.L3;
        fi7 fi7Var2 = this.L3;
        if (fi7Var2 == null || z) {
            fi7Var2 = this.e3;
        }
        boolean w0 = w0(keyboardButton, fi7Var, fi7Var2, null);
        if (this.L3 == null || z) {
            fi7 fi7Var3 = this.e3;
            if (fi7Var3 != null && fi7Var3.k.reply_markup.single_use) {
                if (w0) {
                    v1();
                } else {
                    o2(0, 0, true, true);
                }
                pq7.v1(this.U).d4.edit().putInt("answered_" + getTopicKeyString(), this.e3.i1()).commit();
            }
        } else {
            v1();
            Q1(this.O3, true, false);
        }
        a22 a22Var = this.R3;
        if (a22Var != null) {
            a22Var.p(null, true, 0, 0, 0L);
        }
    }

    public final void i2(boolean z, boolean z2) {
        nbd nbdVar;
        if (!this.M1 || (nbdVar = this.V1) == null) {
            this.W1 = false;
            return;
        }
        if (this.W1 == z && z2) {
            return;
        }
        this.W1 = z;
        pn9 pn9Var = this.l1;
        if (pn9Var != null) {
            nbdVar.c(Math.round(Math.max(1.0f, (pn9Var.w - pn9Var.s) * pn9Var.r)));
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
            ofFloat.addUpdateListener(new qy1(this, (byte) 17));
            this.Y1.setDuration(360L);
            this.Y1.setInterpolator(m93.h);
            this.Y1.start();
        } else {
            x(f);
        }
        S2();
        l lVar = this.G2;
        if (lVar != null) {
            lVar.invalidate();
        }
    }

    public final void j(TLRPC.Document document) {
        x57.e0(this.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
        q12 q12Var = this.Y0;
        if (q12Var == null || document == null) {
            return;
        }
        boolean isEmpty = q12Var.m1.isEmpty();
        q12Var.W();
        if (isEmpty) {
            q12Var.X(false);
        }
    }

    public final void j0() {
        if (this.t0 != null || getContext() == null) {
            return;
        }
        qqa qqaVar = new qqa(getContext());
        ImageReceiver imageReceiver = new ImageReceiver(qqaVar);
        qqaVar.a = imageReceiver;
        qqaVar.b = new le0((h8c) null);
        qqaVar.d = new Paint(1);
        Paint paint = new Paint(1);
        qqaVar.e = paint;
        imageReceiver.p0(cn.M(28.0f));
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        qqaVar.updateColors();
        qqaVar.setContentDescription(xo6.a0("AccDescrSendAsPeer", null, 2131754770, ""));
        this.t0 = qqaVar;
        qqaVar.setOnClickListener(new uy1(this, (byte) 2));
        this.t0.setVisibility(8);
        this.q2.addView(this.t0, mgf.d(36, 36.0f, 83, 4.66f, 4.0f, 4.66f, 4.0f));
    }

    public final ud j1() {
        ud udVar = new ud(getContext());
        Drawable drawable = (Drawable) udVar.b;
        udVar.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        cn.h3(new td(udVar, (byte) 2), 160L);
        return udVar;
    }

    public final void j2(boolean z) {
        yx1 yx1Var;
        ut3 ut3Var;
        byte b = 1;
        boolean z2 = (z || this.v2) && (yx1Var = this.H3) != null && !yx1Var.B() && ((ut3Var = this.m1) == null || !ut3Var.q()) && !W0();
        if (this.w6 != z2) {
            if (z2) {
                pq7.v1(this.U).T1().b();
            }
            this.w6 = z2;
            ImageView imageView = this.l2;
            imageView.setVisibility(0);
            imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f).setInterpolator(m93.h).setDuration(420L).withEndAction(new wy1(this, z2, b)).start();
            if (!z2) {
                ws5 ws5Var = this.Q;
                if (ws5Var != null) {
                    ws5Var.f(true);
                    this.Q = null;
                    return;
                }
                return;
            }
            ud udVar = this.k2;
            Objects.requireNonNull(udVar);
            imageView.postDelayed(new td(udVar, (byte) 1), 220L);
            ws5 ws5Var2 = this.Q;
            if (ws5Var2 != null) {
                ws5Var2.f(true);
                this.Q = null;
            }
            if (pq7.f1().getInt("aihintshown", 0) < 3) {
                ws5 ws5Var3 = new ws5(getContext(), 3);
                this.Q = ws5Var3;
                ws5Var3.r(true);
                this.Q.v(xo6.M0(2131754989, null));
                setHintGlass(this.Q);
                this.Q.q(0.0f, (imageView.getWidth() / 2.0f) + cn.M(4.0f));
                addView(this.Q, mgf.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                ws5 ws5Var4 = this.Q;
                ws5Var4.u0 = new cz1(this, ws5Var3, b);
                ws5Var4.d = 4000L;
                ws5Var4.y();
                pq7.f1().edit().putInt("aihintshown", pq7.f1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public final void k(TLRPC.Document document) {
        b0();
        q12 q12Var = this.Y0;
        int i = q12Var.g1;
        x57.e0(i).d(0, null, document, (int) (System.currentTimeMillis() / 1000), false);
        boolean isEmpty = q12Var.n1.isEmpty();
        q12Var.n1 = x57.e0(i).k0(0, true);
        h94 h94Var = q12Var.C0;
        if (h94Var != null) {
            h94Var.f();
        }
        if (isEmpty) {
            q12Var.X(false);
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
        w02 w02Var = this.I0;
        Editable text = w02Var != null ? w02Var.getText() : null;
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
        SharedPreferences f1 = pq7.f1();
        if (f1.getInt(sb2, 0) < 2) {
            ws5 ws5Var = this.I6;
            if (ws5Var != null && ws5Var.c0 && this.J6 == z) {
                return;
            }
            byte b2 = 1;
            f1.edit().putInt(sb2, f1.getInt(sb2, 0) + 1).apply();
            this.J6 = z;
            ws5 ws5Var2 = this.I6;
            if (ws5Var2 != null) {
                ws5Var2.f(true);
                this.I6 = null;
            }
            ws5 ws5Var3 = new ws5(getContext(), 3);
            this.I6 = ws5Var3;
            ws5Var3.s(13.0f);
            setHintGlass(ws5Var3);
            ws5Var3.r(true);
            ws5Var3.v(cn.W2(xo6.M0(z ? 2131755005 : 2131755006, null)));
            addView(ws5Var3, mgf.d(-1, 200.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            C1(ws5Var3);
            getViewTreeObserver().addOnPreDrawListener(new y(this, ws5Var3, b2));
            ws5Var3.u0 = new cz1(this, ws5Var3, b);
            ws5Var3.d = 3500L;
            ws5Var3.y();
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
        h02 h02Var = this.j1;
        if (h02Var == null || h02Var.getWidth() <= 0 || h02Var.getHeight() <= 0 || !h02Var.isShown()) {
            return;
        }
        try {
            this.w8 = Bitmap.createBitmap(h02Var.getWidth(), h02Var.getHeight(), Bitmap.Config.ARGB_8888);
            h02Var.draw(new Canvas(this.w8));
            h02Var.getLocationInWindow(iArr2);
            getLocationInWindow(iArr);
            rectF2.set(iArr2[0] - iArr[0], iArr2[1] - iArr[1], r7 + h02Var.getWidth(), (iArr2[1] - iArr[1]) + h02Var.getHeight());
            rectF.set(rectF2);
            if (h02Var.a0) {
                h02Var.g(rectF);
                float e = h02Var.e();
                rectF.left = e;
                rectF.right = Math.max(e, h02Var.f());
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
            if (this.J8 && l8c.h1(this.N4)) {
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
        yx1 yx1Var = this.H3;
        if (yx1Var == null || !hh2.V(yx1Var.e)) {
            return;
        }
        d61.b0(yx1Var).f(pq7.v1(this.U).r4.w1.f(), new my1(this, (byte) 13)).j();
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
        ofFloat.addUpdateListener(new qy1(this, (byte) 0));
        this.R7.setStartDelay(j);
        this.R7.setDuration(this.v8 ? 250L : 200L);
        this.R7.setInterpolator(this.v8 ? m93.j : m93.h);
        this.R7.addListener(new rz1(this, (byte) 14));
        this.R7.start();
    }

    public final void m(boolean z) {
        yx1 yx1Var;
        if (this.C6 >= 0) {
            ConnectionsManager.getInstance(this.U).cancelRequest(this.C6, true);
            this.C6 = -1;
        }
        g02 g02Var = this.F6;
        if (g02Var != null) {
            cn.r(g02Var);
            this.F6 = null;
        }
        this.D6 = false;
        qd qdVar = this.A6;
        if (qdVar != null) {
            qdVar.e(false);
        }
        o();
        if (!z || (yx1Var = this.H3) == null) {
            return;
        }
        d61.b0(yx1Var).Q(R.raw.error, 36, "Couldn't rewrite the message. It wasn't sent.").j();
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
        ebd ebdVar = this.u1;
        byte b = 1;
        if (ebdVar != null) {
            ebdVar.j("destroy", true);
            hbd hbdVar = ebdVar.h;
            if (hbdVar != null) {
                cn.F2(hbdVar);
                ebdVar.h = null;
            }
            vad vadVar = ebdVar.R;
            if (vadVar != null) {
                cn.F2(vadVar);
                ebdVar.R = null;
            }
            this.u1 = null;
        }
        if (this.p1) {
            this.p1 = false;
            DictationAsr.t0(this.t1);
        }
        ut3 ut3Var = this.m1;
        if (ut3Var != null) {
            DictationAsr.t0(ut3Var.q0);
            ut3Var.n();
            cv3 cv3Var = ut3Var.I;
            if (cv3Var != null) {
                cv3Var.a();
            }
            ee2 ee2Var = ut3Var.e0;
            if (ee2Var != null) {
                ee2Var.f = null;
            }
            cn.F2(ut3Var.s);
            cn.F2(ut3Var.w);
            this.m1 = null;
        }
        pn9 pn9Var = this.l1;
        if (pn9Var != null) {
            pn9Var.W = true;
            m2d m2dVar = pn9Var.n;
            if (m2dVar != null) {
                m2dVar.t0(false);
                pn9Var.n.l0();
                pn9Var.n = null;
            }
        }
        if (this.l1 != null && this.T3 != null) {
            x57 e0 = x57.e0(this.U);
            long j = this.I3;
            yx1 yx1Var = this.H3;
            long c = (yx1Var == null || !yx1Var.B4) ? 0L : yx1Var.c();
            pn9 pn9Var2 = this.l1;
            float audioLeft = pn9Var2 == null ? 0.0f : pn9Var2.getAudioLeft();
            pn9 pn9Var3 = this.l1;
            e0.f2(audioLeft, pn9Var3 == null ? 1.0f : pn9Var3.getAudioRight(), j, c);
        }
        this.Q2 = true;
        j38.f(this.U).n(this, j38.n2);
        j38.f(this.U).n(this, j38.q2);
        j38.f(this.U).n(this, j38.r2);
        j38.f(this.U).n(this, j38.o2);
        j38.f(this.U).n(this, j38.d6);
        j38.f(this.U).n(this, j38.g4);
        j38.f(this.U).n(this, j38.p2);
        j38.f(this.U).n(this, j38.m2);
        j38.f(this.U).n(this, j38.s);
        j38.f(this.U).n(this, j38.t2);
        j38.f(this.U).n(this, j38.v2);
        j38.f(this.U).n(this, j38.g2);
        j38.f(this.U).n(this, j38.B0);
        j38.f(this.U).n(this, j38.K);
        j38.f(this.U).n(this, j38.p1);
        j38.f(this.U).n(this, j38.u2);
        j38.f(this.U).n(this, j38.U2);
        j38.f(this.U).n(this, j38.b3);
        j38.f(this.U).n(this, j38.o5);
        j38.f(this.U).n(this, j38.W3);
        j38.e().n(this, j38.r4);
        q12 q12Var = this.Y0;
        if (q12Var != null) {
            q12Var.A();
        }
        iz1 iz1Var = this.L0;
        if (iz1Var != null) {
            cn.r(iz1Var);
            this.L0 = null;
        }
        PowerManager.WakeLock wakeLock = this.i3;
        if (wakeLock != null) {
            try {
                wakeLock.release();
                this.i3 = null;
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        if (this.o3 && !this.g1) {
            cn.g3(new p9(this.G3, b));
        }
        i6b i6bVar = this.e2;
        if (i6bVar != null) {
            i6bVar.setDelegate(null);
        }
        m02 m02Var = this.u0;
        if (m02Var != null) {
            m02Var.e = false;
            m02Var.dismiss();
        }
    }

    public boolean m2(Runnable runnable) {
        return false;
    }

    public final void m3(boolean z) {
        h02 h02Var = this.j1;
        if (h02Var == null || !(h02Var.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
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

    public final long n() {
        yx1 yx1Var = this.H3;
        return yx1Var != null ? yx1Var.a() : this.I3;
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

    public final float n3() {
        return m93.f.getInterpolation(Utilities.i(((SystemClock.uptimeMillis() - this.u8) - 60.0f) / 220.0f, 1.0f, 0.0f));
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
                cn.h3(new iz1(this, (byte) 20), 120L);
            } catch (Throwable th) {
                this.G1 = false;
                throw th;
            }
        }
    }

    public final void o1() {
        this.b3 = true;
        ebd ebdVar = this.u1;
        if (ebdVar != null) {
            ebdVar.j("chat paused", true);
        }
        if (l0() && this.x3) {
            p0();
        }
        m02 m02Var = this.u0;
        if (m02Var != null) {
            m02Var.e = false;
            m02Var.dismiss();
        }
        if (this.r3) {
            this.d3 = true;
        }
        iz1 iz1Var = new iz1(this, (byte) 12);
        this.i7 = iz1Var;
        cn.h3(iz1Var, 500L);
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
            g02 g02Var = this.P4;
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
                    n12 n12Var = this.z2;
                    if (n12Var == null || n12Var.getVisibility() == 8) {
                        i3 = 0;
                    } else {
                        this.z2.setVisibility(8);
                        this.b1 = false;
                        i3 = this.z2.getMeasuredHeight();
                    }
                    this.Y0.setShowing(true);
                    q12 q12Var = this.Y0;
                    this.g4 = 0;
                    viewGroup = q12Var;
                } else if (i2 == 1) {
                    if (this.b1) {
                        this.z2.getVisibility();
                    }
                    this.b1 = true;
                    q12 q12Var2 = this.Y0;
                    if (q12Var2 == null || q12Var2.getVisibility() == 8) {
                        i4 = 0;
                    } else {
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                        this.a1 = false;
                        i4 = this.Y0.getMeasuredHeight();
                    }
                    this.z2.setVisibility(0);
                    n12 n12Var2 = this.z2;
                    this.g4 = 1;
                    pq7.v1(this.U).d4.edit().remove("closed_botkeyboard_" + getTopicKeyString()).apply();
                    i3 = i4;
                    viewGroup = n12Var2;
                } else {
                    i3 = 0;
                    viewGroup = null;
                }
                this.X2 = i2;
                if (this.p3 <= 0) {
                    f = 200.0f;
                    this.p3 = pq7.e1().getInt("kbd_height", cn.M(200.0f));
                } else {
                    f = 200.0f;
                }
                int i5 = this.q3;
                if (i5 <= 0) {
                    i5 = pq7.e1().getInt("kbd_height_land3", cn.M(f));
                    this.q3 = i5;
                }
                Point point = cn.q;
                if (point.x <= point.y) {
                    i5 = this.p3;
                }
                yx1 yx1Var = this.H3;
                if (yx1Var != null && yx1Var.getParentLayout() != null) {
                    i5 -= ((ActionBarLayout) yx1Var.getParentLayout()).u(false);
                }
                if (i2 == 1) {
                    i5 = Math.min(this.z2.getKeyboardHeight(), i5);
                }
                n12 n12Var3 = this.z2;
                if (n12Var3 != null) {
                    n12Var3.setPanelHeight(i5);
                }
                if (viewGroup != null && this.d9 == null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.height = i5;
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (!cn.E) {
                    cn.x1(this.I0);
                }
                i6b i6bVar = this.e2;
                if (i6bVar != null) {
                    this.s3 = i5;
                    i6bVar.requestLayout();
                    U1(true, true);
                    A2(true);
                    r1();
                    if (this.a3 && !this.r3 && i5 != i3 && z) {
                        iz1 iz1Var = new iz1(this, (byte) 3);
                        if (this.w) {
                            this.x = iz1Var;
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
                            this.Z0.addListener(new v5((Object) this, (Object) iz1Var, (byte) 10));
                            cn.h3(g02Var, 50L);
                            rpVar.d();
                        }
                        requestLayout();
                    }
                }
                wqd wqdVar = this.d9;
                if (wqdVar != null) {
                    ((zqd) wqdVar).h(i5);
                }
            } else {
                if (this.U0 != null) {
                    U1(false, true);
                }
                this.X2 = -1;
                q12 q12Var3 = this.Y0;
                if (q12Var3 != null) {
                    if (i == 2 && !cn.D && !cn.E) {
                        this.y4 = false;
                        a22 a22Var = this.R3;
                        if (a22Var != null) {
                            a22Var.i(0.0f);
                        }
                        this.f2.removeView(this.Y0);
                        this.Y0 = null;
                    } else if (!this.a3 || this.r3 || this.r4) {
                        a22 a22Var2 = this.R3;
                        if (a22Var2 != null) {
                            a22Var2.i(0.0f);
                        }
                        z5 = false;
                        this.s3 = 0;
                        this.f2.removeView(this.Y0);
                        this.Y0.setVisibility(8);
                        this.Y0.setShowing(false);
                    } else {
                        this.a1 = true;
                        this.g4 = 0;
                        q12Var3.setShowing(false);
                        kz1 kz1Var = new kz1(this, i, z6 ? 1 : 0);
                        if (this.w) {
                            z3 = false;
                            this.x = kz1Var;
                        } else {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.Z0 = animatorSet2;
                            wqd wqdVar2 = this.d9;
                            q12 q12Var4 = this.Y0;
                            if (wqdVar2 != null) {
                                z3 = false;
                                animatorSet2.playTogether(ValueAnimator.ofFloat(q12Var4.getMeasuredHeight()), ValueAnimator.ofFloat(0.0f, 1.0f));
                            } else {
                                z3 = false;
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(q12Var4, (Property<q12, Float>) property, q12Var4.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            rpVar.d();
                            this.Z0.addListener(new v5((Object) this, (Object) kz1Var, (byte) 11));
                        }
                        cn.h3(g02Var, 50L);
                        requestLayout();
                        z5 = z3;
                    }
                    this.a1 = z5;
                }
                n12 n12Var4 = this.z2;
                if (n12Var4 != null && n12Var4.getVisibility() == 0) {
                    if (i != 2 || cn.D || cn.E) {
                        if (this.a3 && !this.r3) {
                            if (this.b1) {
                                this.g4 = 1;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.Z0 = animatorSet3;
                            wqd wqdVar3 = this.d9;
                            n12 n12Var5 = this.z2;
                            if (wqdVar3 != null) {
                                b = 0;
                                animatorSet3.playTogether(ValueAnimator.ofFloat(n12Var5.getMeasuredHeight()));
                            } else {
                                b = 0;
                                animatorSet3.playTogether(ObjectAnimator.ofFloat(n12Var5, (Property<n12, Float>) property, n12Var5.getMeasuredHeight()));
                            }
                            this.Z0.setInterpolator(kb.w);
                            this.Z0.setDuration(250L);
                            this.Z0.addListener(new pz1(this, i, b));
                            rpVar.d();
                            cn.h3(g02Var, 50L);
                            requestLayout();
                        } else if (!this.c4) {
                            this.z2.setVisibility(8);
                        }
                    }
                    this.b1 = false;
                }
                if (i2 == 1 && this.e3 != null) {
                    pq7.v1(this.U).d4.edit().putInt("closed_botkeyboard_" + getTopicKeyString(), this.e3.i1()).apply();
                }
                A2(true);
                wqd wqdVar4 = this.d9;
                if (wqdVar4 != null) {
                    ((zqd) wqdVar4).i(z2);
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

    public final boolean o3() {
        return this.g1 && this.W2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        M();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m02 m02Var = this.u0;
        if (m02Var != null) {
            m02Var.e = false;
            m02Var.dismiss();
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
        u02 u02Var;
        super.onLayout(z, i, i2, i3, i4);
        if (this.T8 == -1 || (u02Var = this.q0) == null) {
            return;
        }
        di6 di6Var = (di6) u02Var.c.getLayoutManager();
        if (di6Var != null) {
            di6Var.g1(this.T8, this.U8);
        }
        this.T8 = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        tz1 tz1Var = this.r2;
        int measuredHeight = tz1Var.getMeasuredHeight();
        ds0 ds0Var = this.p0;
        ImageView imageView = this.V0;
        vz1 vz1Var = this.U0;
        int i3 = 0;
        if (ds0Var == null || ds0Var.getTag() == null) {
            qqa qqaVar = this.t0;
            if (qqaVar == null || qqaVar.getVisibility() != 0) {
                ((ViewGroup.MarginLayoutParams) vz1Var.getLayoutParams()).leftMargin = cn.M(3.0f);
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = cn.M(3.0f);
                }
                w02 w02Var = this.I0;
                if (w02Var != null) {
                    ((ViewGroup.MarginLayoutParams) w02Var.getLayoutParams()).leftMargin = cn.M(50.0f);
                }
                l1a l1aVar = this.u2;
                if (l1aVar != null) {
                    ((ViewGroup.MarginLayoutParams) l1aVar.getLayoutParams()).leftMargin = cn.M(50.0f);
                }
            } else {
                int i4 = this.t0.getLayoutParams().width;
                this.t0.measure(View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.t0.getLayoutParams().height, TLObject.FLAG_30));
                ((ViewGroup.MarginLayoutParams) vz1Var.getLayoutParams()).leftMargin = cn.M(7.0f) + i4;
                if (imageView != null) {
                    ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = cn.M(7.0f) + i4;
                }
                w02 w02Var2 = this.I0;
                if (w02Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) w02Var2.getLayoutParams()).leftMargin = cn.M(54.0f) + i4;
                }
                l1a l1aVar2 = this.u2;
                if (l1aVar2 != null) {
                    ((ViewGroup.MarginLayoutParams) l1aVar2.getLayoutParams()).leftMargin = cn.M(54.0f) + i4;
                }
            }
        } else {
            this.p0.measure(i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vz1Var.getLayoutParams();
            int M = cn.M(10.0f);
            ds0 ds0Var2 = this.p0;
            marginLayoutParams.leftMargin = M + (ds0Var2 == null ? 0 : ds0Var2.getMeasuredWidth());
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int M2 = cn.M(10.0f);
                ds0 ds0Var3 = this.p0;
                marginLayoutParams2.leftMargin = M2 + (ds0Var3 == null ? 0 : ds0Var3.getMeasuredWidth());
            }
            w02 w02Var3 = this.I0;
            if (w02Var3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) w02Var3.getLayoutParams();
                int M3 = cn.M(57.0f);
                ds0 ds0Var4 = this.p0;
                marginLayoutParams3.leftMargin = M3 + (ds0Var4 == null ? 0 : ds0Var4.getMeasuredWidth());
            }
            l1a l1aVar3 = this.u2;
            if (l1aVar3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) l1aVar3.getLayoutParams();
                int M4 = cn.M(57.0f);
                ds0 ds0Var5 = this.p0;
                marginLayoutParams4.leftMargin = M4 + (ds0Var5 == null ? 0 : ds0Var5.getMeasuredWidth());
            }
        }
        if (W0() && !this.p7) {
            ((ViewGroup.MarginLayoutParams) this.j7.getLayoutParams()).leftMargin = cn.M(48.0f) + ((ViewGroup.MarginLayoutParams) vz1Var.getLayoutParams()).leftMargin;
            w02 w02Var4 = this.I0;
            if (w02Var4 != null) {
                ((ViewGroup.MarginLayoutParams) w02Var4.getLayoutParams()).leftMargin = cn.M(14.0f);
            }
            l1a l1aVar4 = this.u2;
            if (l1aVar4 != null) {
                ((ViewGroup.MarginLayoutParams) l1aVar4.getLayoutParams()).leftMargin = cn.M(6.0f);
            }
        }
        B2();
        super.onMeasure(i, i2);
        dy1 dy1Var = this.o0;
        if (dy1Var != null) {
            ds0 ds0Var6 = this.p0;
            if (ds0Var6 != null) {
                dy1Var.setMeasuredButtonWidth(ds0Var6.getMeasuredWidth());
            }
            this.o0.getLayoutParams().height = getMeasuredHeight() - cn.M(2.0f);
            measureChild(this.o0, i, i2);
        }
        T();
        U();
        if (measuredHeight <= 0 || tz1Var.getMeasuredHeight() == measuredHeight) {
            return;
        }
        while (i3 < 2) {
            ImageView imageView2 = i3 == 0 ? this.l2 : this.m2;
            imageView2.setTranslationY((imageView2.getTranslationY() + tz1Var.getMeasuredHeight()) - measuredHeight);
            imageView2.animate().translationY(0.0f).setInterpolator(m93.h).setDuration(420L).start();
            i3++;
        }
        ws5 ws5Var = this.Q;
        if (ws5Var != null) {
            ws5Var.setTranslationY((ws5Var.getTranslationY() + tz1Var.getMeasuredHeight()) - measuredHeight);
            j19.u(this.Q.animate().translationY(0.0f), m93.h, 420L);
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
        h02 h02Var = this.j1;
        if (h02Var != null) {
            ArrayList arrayList = h02Var.w;
            if (h02Var.R.isEmpty()) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    Bitmap bitmap = (Bitmap) arrayList.get(i5);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            h02Var.i0 = -1;
            arrayList.clear();
            s3d s3dVar = h02Var.x;
            if (s3dVar != null) {
                s3dVar.cancel(true);
                h02Var.x = null;
            }
            h02Var.invalidate();
        }
    }

    public final ValueAnimator p(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B2.a, f);
        ofFloat.addUpdateListener(new qy1(this, (byte) 12));
        return ofFloat;
    }

    public final void p0() {
        w02 w02Var;
        k0();
        ut3 ut3Var = this.m1;
        if (ut3Var != null && ut3Var.s0 && ut3Var.r == 1) {
            ut3Var.w();
        }
        w02 w02Var2 = this.I0;
        if (w02Var2 != null && w02Var2.length() > 0) {
            sz1 sz1Var = this.Q4;
            sz1Var.getClass();
            ChatActivityEnterView chatActivityEnterView = sz1Var.b;
            chatActivityEnterView.h = 1.0f;
            chatActivityEnterView.E2();
            float f = this.E0 ? 0.5f : 1.0f;
            sz1 sz1Var2 = this.S4;
            sz1Var2.getClass();
            ChatActivityEnterView chatActivityEnterView2 = sz1Var2.b;
            chatActivityEnterView2.n = f;
            chatActivityEnterView2.E2();
        }
        this.X6 = this.x3 && (w02Var = this.I0) != null && w02Var.length() > 0;
        try {
            o0();
            this.X6 = false;
            vz1 vz1Var = this.U0;
            if (vz1Var != null) {
                vz1Var.invalidate();
            }
        } catch (Throwable th) {
            this.X6 = false;
            throw th;
        }
    }

    public final void p1() {
        w02 w02Var;
        this.b3 = false;
        if (pq7.f1().getBoolean("design_voice_live_field", true)) {
            long[] jArr = {150, 500, 1200};
            for (int i = 0; i < 3; i++) {
                cn.h3(new iz1(this, (byte) 6), jArr[i]);
            }
        }
        iz1 iz1Var = this.i7;
        if (iz1Var != null) {
            cn.r(iz1Var);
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
        a22 a22Var = this.R3;
        if (a22Var != null) {
            a22Var.J0();
        }
        if (this.J2 == 0 && (w02Var = this.I0) != null) {
            w02Var.requestFocus();
        }
        cn.I3(this.I0);
        if (cn.D || this.r3 || cn.E) {
            return;
        }
        this.c4 = true;
        g02 g02Var = this.j4;
        cn.r(g02Var);
        cn.h3(g02Var, 100L);
    }

    public final void p2() {
        a22 a22Var = this.R3;
        if ((a22Var == null || !a22Var.d()) && km3.y(this.I3)) {
            TLRPC.Chat N0 = pq7.v1(this.V.a).N0(Long.valueOf(-this.I3));
            d61 b0 = d61.b0(this.H3);
            StringBuilder sb = new StringBuilder();
            if (hh2.p(N0)) {
                sb.append(xo6.M0(2131745160, null));
            }
            if (hh2.u(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745157, null));
            }
            if (hh2.t(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745158, null));
            }
            if (hh2.o(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745161, null));
            }
            if (hh2.l(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745162, null));
            }
            if (hh2.v(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745156, null));
            }
            if (hh2.s(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745159, null));
            }
            if (hh2.m(N0)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745163, null));
            }
            b0.G(R.raw.passcode_lock_close, 3, xo6.a0("SendPlainTextRestrictionHint", null, 2131745145, sb.toString())).j();
        }
    }

    public final long p3(String str, Runnable runnable) {
        long j;
        jr1 jr1Var;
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
                    jr1Var = new jr1(this, str, runnable, (byte) 6);
                    if (j <= 0 || runnable == null) {
                        cn.h3(jr1Var, j);
                        return j;
                    }
                    jr1Var.run();
                    return j;
                }
            }
            I();
            jr1Var = new jr1(this, str, runnable, (byte) 6);
            if (j <= 0) {
            }
            cn.h3(jr1Var, j);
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
        if (z && alpha < 0.25f && (getSendButtonInternal() instanceof g22) && SystemClock.uptimeMillis() > this.K1) {
            g22 g22Var = (g22) getSendButtonInternal();
            g22Var.t0.f(true, 0.0f);
            g22Var.invalidate();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: lz1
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
        ut3 ut3Var = this.m1;
        if (ut3Var == null || !ut3Var.q()) {
            if ((this.D0 && !this.o9 && j7f.a(getContext())) != this.o1) {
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
        w02 w02Var;
        ji7 ji7Var;
        hi7 hi7Var;
        ArrayList arrayList;
        h8c h8cVar;
        byte b;
        s sVar;
        boolean z;
        ji7 ji7Var2;
        g22 s;
        g76 g76Var;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        ArrayList arrayList2;
        w02 w02Var2;
        byte b2 = 0;
        if (!d()) {
            byte b3 = 5;
            yx1 yx1Var = this.H3;
            if ((yx1Var == null || yx1Var.k4 != 5) && !this.i9.f) {
                boolean z5 = this.n6;
                e02 e02Var = this.N0;
                h8c h8cVar2 = this.N4;
                byte b4 = 1;
                if (z5 || !(((w02Var = this.I0) != null && !TextUtils.isEmpty(w02Var.getText())) || yx1Var == null || (ji7Var = yx1Var.B5) == null || (hi7Var = ji7Var.b) == null || (arrayList = hi7Var.e) == null || arrayList.isEmpty())) {
                    boolean z6 = yx1Var != null && uwc.D(yx1Var.j());
                    if (this.S0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(this.G3, h8cVar2);
                        this.S0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        this.S0.setOnTouchListener(new q02(this));
                        this.S0.setDispatchKeyEventListener(new jz1(this));
                        this.S0.setShownFromBottom(false);
                        boolean z7 = yx1Var != null && yx1Var.S4();
                        boolean z8 = !z6 && (this.K0 <= 0 || d());
                        if (z7) {
                            boolean z10 = !z8;
                            c8 c8Var = new c8(0, this.N4, getContext(), true, z10);
                            this.s6 = c8Var;
                            if (z6) {
                                c8Var.k(xo6.M0(2131745067, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8Var.k(xo6.M0(2131745418, null), R.drawable.msg_calendar2, null);
                            }
                            this.s6.setMinimumWidth(cn.M(196.0f));
                            this.s6.setOnClickListener(new uy1(this, (byte) 13));
                            this.S0.a(this.s6, mgf.o(-1, 44));
                            boolean z11 = yxa.a;
                            SharedPreferences.Editor edit = pq7.f1().edit();
                            edit.putInt("scheduledHintShows", 3);
                            edit.apply();
                            if (!z6 && this.I3 > 0) {
                                c8 c8Var2 = new c8(0, this.N4, getContext(), true, z10);
                                this.c = c8Var2;
                                c8Var2.k(xo6.M0(2131745139, null), R.drawable.msg_online, null);
                                this.c.setMinimumWidth(cn.M(196.0f));
                                this.c.setOnClickListener(new uy1(this, (byte) 14));
                                this.S0.a(this.c, mgf.o(-1, 44));
                            }
                        }
                        if (z8) {
                            c8 c8Var3 = new c8(0, this.N4, getContext(), !z7, true);
                            user = null;
                            c8Var3.k(xo6.M0(2131745136, null), R.drawable.input_notify_off, null);
                            c8Var3.setMinimumWidth(cn.M(196.0f));
                            c8Var3.setOnClickListener(new uy1(this, (byte) 15));
                            this.S0.a(c8Var3, mgf.o(-1, 44));
                        } else {
                            user = null;
                        }
                        r02 r02Var = new r02(this, this.S0);
                        this.R0 = r02Var;
                        r02Var.b = false;
                        r02Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        this.R0.setOutsideTouchable(true);
                        this.R0.setClippingEnabled(true);
                        this.R0.setInputMethodMode(2);
                        this.R0.setSoftInputMode(0);
                        this.R0.getContentView().setFocusableInTouchMode(true);
                        boolean z12 = yxa.a;
                        SharedPreferences.Editor edit2 = pq7.f1().edit();
                        edit2.putInt("scheduledOrNoSoundHintShows", 3);
                        edit2.apply();
                        a22 a22Var = this.R3;
                        if (a22Var != null) {
                            a22Var.z1();
                        }
                    } else {
                        user = null;
                    }
                    c8 c8Var4 = this.s6;
                    if (c8Var4 != null) {
                        c8Var4.setVisibility(this.S ? 8 : 0);
                    }
                    if (this.c != null) {
                        TLRPC.User j = yx1Var == null ? user : yx1Var.j();
                        if (j != null && !j.bot) {
                            TLRPC.UserStatus userStatus = j.status;
                            if (!(userStatus instanceof TLRPC.TL_userStatusEmpty) && !(userStatus instanceof TLRPC.TL_userStatusOnline) && !(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) {
                                this.c.setVisibility(0);
                            }
                        }
                        this.c.setVisibility(8);
                    }
                    this.S0.setupRadialSelectors(M0(l8c.C5));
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
                            e02Var.invalidate();
                            view.performHapticFeedback(3, 2);
                            return true;
                        }
                    }
                    measuredHeight = (iArr[1] - this.S0.getMeasuredHeight()) - cn.M(2.0f);
                    this.R0.showAtLocation(view, 51, cn.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - this.S0.getMeasuredWidth()), measuredHeight);
                    this.R0.b();
                    e02Var.invalidate();
                    view.performHapticFeedback(3, 2);
                    return true;
                }
                fk7 fk7Var = this.P0;
                if (fk7Var != null) {
                    fk7Var.f(false);
                }
                cn.r(this.r6);
                t02 t02Var = new t02(this, getContext(), h8cVar2, b2);
                this.P0 = t02Var;
                t02Var.setOnDismissListener(new ez1(this, b4));
                boolean z13 = (this.V3 == null && ((w02Var2 = this.I0) == null || TextUtils.isEmpty(w02Var2.getText()))) ? false : true;
                ArrayList arrayList3 = new ArrayList();
                if (this.w2 != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.id = 0;
                    tL_message.out = true;
                    b = 16;
                    tL_message.peer_id = pq7.v1(this.U).B1(this.I3);
                    h8cVar = h8cVar2;
                    tL_message.from_id = pq7.v1(this.U).B1(hwc.h(this.U).e());
                    tL_message.rich_message = this.w2;
                    fi7 fi7Var = new fi7(this.U, tL_message, false, true);
                    fi7 fi7Var2 = this.L3;
                    if (fi7Var2 != null && !fi7Var2.p) {
                        fi7Var.C = fi7Var2;
                    }
                    fi7Var.c3 = Boolean.TRUE;
                    fi7Var.o0(null);
                    fi7Var.w1 = true;
                    fi7Var.B0 = true;
                    arrayList3.add(fi7Var);
                } else {
                    h8cVar = h8cVar2;
                    b = 16;
                    if (this.T3 != null) {
                        TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                        tL_message2.id = 0;
                        tL_message2.out = true;
                        tL_message2.peer_id = pq7.v1(this.U).B1(this.I3);
                        tL_message2.from_id = pq7.v1(this.U).B1(hwc.h(this.U).e());
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                        tL_message2.media = tL_messageMediaDocument;
                        tL_messageMediaDocument.voice = true;
                        tL_messageMediaDocument.document = this.T3;
                        tL_message2.send_state = 1;
                        tL_message2.attachPath = this.U3;
                        fi7 fi7Var3 = new fi7(this.U, tL_message2, false, true);
                        fi7 fi7Var4 = this.L3;
                        if (fi7Var4 != null && !fi7Var4.p) {
                            fi7Var3.C = fi7Var4;
                        }
                        fi7Var3.c3 = Boolean.TRUE;
                        fi7Var3.o0(null);
                        fi7Var3.w1 = true;
                        fi7Var3.B0 = true;
                        arrayList3.add(fi7Var3);
                    } else if (z13) {
                        TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                        tL_message3.id = 0;
                        tL_message3.out = true;
                        tL_message3.peer_id = pq7.v1(this.U).B1(this.I3);
                        tL_message3.from_id = pq7.v1(this.U).B1(hwc.h(this.U).e());
                        w02 w02Var3 = this.I0;
                        CharSequence[] charSequenceArr = {new SpannableStringBuilder(w02Var3 == null ? "" : w02Var3.getTextToUse())};
                        fi7.d(charSequenceArr[0], true);
                        tL_message3.entities.addAll(x57.e0(this.U).Z(charSequenceArr, true, true));
                        tL_message3.message = charSequenceArr[0].toString();
                        fi7 fi7Var5 = this.L3;
                        if (fi7Var5 != null && !fi7Var5.p) {
                            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                            fi7 fi7Var6 = this.M3;
                            if (fi7Var6 != null) {
                                tL_messageReplyHeader.flags |= 2;
                                tL_messageReplyHeader.reply_to_top_id = fi7Var6.i1();
                            }
                            tL_messageReplyHeader.flags |= 16;
                            tL_messageReplyHeader.reply_to_msg_id = this.L3.i1();
                            tL_message3.reply_to = tL_messageReplyHeader;
                        }
                        if (this.P3 != null) {
                            TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                            tL_messageMediaWebPage.webpage = this.P3;
                            if (yx1Var != null && (ji7Var2 = yx1Var.B5) != null && ji7Var2.o) {
                                boolean z14 = ji7Var2.q;
                                tL_messageMediaWebPage.force_small_media = z14;
                                tL_messageMediaWebPage.force_large_media = !z14;
                                tL_message3.invert_media = ji7Var2.r;
                            }
                            tL_message3.media = tL_messageMediaWebPage;
                        }
                        fi7 fi7Var7 = new fi7(this.U, tL_message3, false, false);
                        fi7 fi7Var8 = this.L3;
                        if (fi7Var8 != null && !fi7Var8.p) {
                            fi7Var7.C = fi7Var8;
                        }
                        fi7Var7.B0 = true;
                        fi7Var7.c3 = Boolean.TRUE;
                        fi7Var7.D = 0;
                        fi7Var7.o0(null);
                        fi7Var7.w1 = true;
                        arrayList3.add(fi7Var7);
                    } else if (yx1Var != null && (sVar = yx1Var.u3) != null && sVar.getTextureView() != null) {
                        fk7 fk7Var2 = this.P0;
                        TextureView textureView = yx1Var.u3.getTextureView();
                        fk7Var2.getClass();
                        if (textureView != null) {
                            fk7Var2.o0 = new RectF();
                            int[] iArr2 = new int[2];
                            textureView.getLocationOnScreen(iArr2);
                            fk7Var2.o0.set(iArr2[0], iArr2[1], textureView.getWidth() + r10, textureView.getHeight() + iArr2[1]);
                        }
                        z = true;
                        this.P0.r(arrayList3);
                        if (z13 && this.T3 == null) {
                            fk7 fk7Var3 = this.P0;
                            w02 w02Var4 = this.I0;
                            c cVar = new c(this, (byte) 26);
                            mz1 mz1Var = new mz1(this, b2);
                            fk7Var3.V = w02Var4;
                            fk7Var3.X = cVar;
                            fk7Var3.Y = mz1Var;
                        }
                        s = this.P0.s(e02Var, true, new x6(b4, this, z13));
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
                            this.P0.a(yx1Var);
                            this.P0.p(this.G8);
                        }
                        g76 I = g76.I(this, h8cVar, e02Var);
                        if (yx1Var == null && !yx1Var.B() && !this.n6 && n() != 0 && sd.b(this.U, n()) != null) {
                            I.a(0, j1(), xo6.M0(2131755004, null), null, l8c.z8, l8c.y8, new iz1(this, (byte) 17));
                            z2 = true;
                            g76Var = I;
                        } else if (G()) {
                            g76Var = I;
                            z2 = false;
                        } else {
                            I.a(0, j1(), xo6.M0(2131754948, null), null, l8c.z8, l8c.y8, new iz1(this, (byte) 13));
                            g76Var = I;
                            z2 = true;
                        }
                        z3 = yx1Var == null && uwc.D(yx1Var.j());
                        z4 = yx1Var == null && yx1Var.S4();
                        if (!z3 || (this.K0 > 0 && !d())) {
                            b4 = 0;
                        }
                        if (z2 && (z4 || b4 != 0 || (yx1Var != null && this.R3 != null && hh2.p0(yx1Var.e)))) {
                            g76Var.k();
                        }
                        if (z4) {
                            g76Var.b(R.drawable.msg_calendar2, xo6.M0(z3 ? 2131745067 : 2131745418, null), new iz1(this, (byte) 14), false);
                            if (!z3 && this.I3 > 0) {
                                g76Var.b(R.drawable.msg_online, xo6.M0(2131745139, null), new iz1(this, (byte) 15), false);
                                this.c = g76Var.B();
                            }
                        }
                        if (yx1Var == null && this.R3 != null && hh2.p0(yx1Var.e)) {
                            str = null;
                            g76Var.b(R.drawable.input_suggest_paid_24, xo6.M0(2131746632, null), new iz1(this, b), false);
                        } else {
                            str = null;
                        }
                        if (b4 != 0) {
                            g76Var.b(R.drawable.input_notify_off, xo6.M0(2131745136, str), new wy1(this, z13, (byte) 3), false);
                        }
                        g76Var.b0();
                        if (this.c != null) {
                            TLRPC.User j2 = yx1Var == null ? null : yx1Var.j();
                            if (j2 != null && !j2.bot) {
                                TLRPC.UserStatus userStatus2 = j2.status;
                                if (!(userStatus2 instanceof TLRPC.TL_userStatusEmpty) && !(userStatus2 instanceof TLRPC.TL_userStatusOnline) && !(userStatus2 instanceof TLRPC.TL_userStatusRecently) && !(userStatus2 instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus2 instanceof TLRPC.TL_userStatusLastWeek)) {
                                    this.c.setVisibility(0);
                                }
                            }
                            this.c.setVisibility(8);
                        }
                        this.P0.q(g76Var);
                        this.P0.show();
                        view.performHapticFeedback(3, 2);
                        return false;
                    }
                }
                z = false;
                this.P0.r(arrayList3);
                if (z13) {
                    fk7 fk7Var32 = this.P0;
                    w02 w02Var42 = this.I0;
                    c cVar2 = new c(this, (byte) 26);
                    mz1 mz1Var2 = new mz1(this, b2);
                    fk7Var32.V = w02Var42;
                    fk7Var32.X = cVar2;
                    fk7Var32.Y = mz1Var2;
                }
                s = this.P0.s(e02Var, true, new x6(b4, this, z13));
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
                this.P0.a(yx1Var);
                this.P0.p(this.G8);
                g76 I2 = g76.I(this, h8cVar, e02Var);
                if (yx1Var == null) {
                }
                if (G()) {
                }
                if (yx1Var == null) {
                }
                if (yx1Var == null) {
                }
                if (!z3) {
                }
                b4 = 0;
                if (z2) {
                    g76Var.k();
                }
                if (z4) {
                }
                if (yx1Var == null) {
                }
                str = null;
                if (b4 != 0) {
                }
                g76Var.b0();
                if (this.c != null) {
                }
                this.P0.q(g76Var);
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
        yx1 yx1Var;
        ut3 ut3Var = this.m1;
        boolean z2 = true;
        boolean z3 = ut3Var != null && ut3Var.q();
        if (!z3 && ((this.v2 || z) && (yx1Var = this.H3) != null && !yx1Var.B() && this.R2 == null)) {
            pq7.v1(this.U);
            boolean z4 = g41.a;
        }
        z2 = false;
        if (this.x6 == z2) {
            return;
        }
        this.x6 = z2;
        ImageView imageView = this.m2;
        imageView.setVisibility(0);
        imageView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : z3 ? 0.85f : 0.6f).scaleY(z2 ? 1.0f : z3 ? 0.85f : 0.6f).setInterpolator(m93.h).setDuration((z3 || this.y6) ? 150L : 420L).withEndAction(new wy1(this, z2, (byte) 2)).start();
    }

    public final void q3() {
        xu3 xu3Var;
        if (this.u1 == null || this.S || km3.B(this.I3)) {
            return;
        }
        y17 y17Var = new y17();
        ebd ebdVar = this.u1;
        hj2 hj2Var = new hj2(y17Var, (byte) 15);
        if (ebdVar.Q && ebdVar.c == 2) {
            if (ebdVar.L != null) {
                ebdVar.h(true);
            }
            if (pq7.f1().getBoolean("voice_field_save_text", true)) {
                n7 n7Var = ebdVar.e0;
                if (n7Var == null && ebdVar.m0 == null && (xu3Var = ebdVar.f) != null) {
                    ebdVar.f = null;
                    if (orf.a == ebdVar) {
                        orf.a = null;
                    }
                    lt3 lt3Var = ebdVar.d;
                    if (lt3Var != null) {
                        lt3Var.d();
                    }
                    ebdVar.K = xu3Var;
                    ebdVar.L = hj2Var;
                    xu3Var.p();
                    cn.h3(ebdVar.M, 1200L);
                    tk4.b("VoiceLive: field: sent while listening, waiting for the last words");
                } else {
                    hj2Var.a(ebdVar.n(0L, -1L, (n7Var == null || n7Var.getText() == null) ? ebdVar.n : ebdVar.e0.getText().toString()));
                }
            } else {
                hj2Var.a(null);
            }
            MediaController.x().L1 = y17Var;
        }
    }

    public final void r() {
        float min;
        yj9 yj9Var = this.k1;
        if (yj9Var == null || yj9Var.getAnimatedDrawable() != this.G5) {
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
                pn9 pn9Var = this.l1;
                float sin = ((float) Math.sin(radians)) * M2;
                float cos = (1.0f - ((float) Math.cos(radians))) * M2;
                bfb bfbVar = pn9Var.L0;
                bfbVar.S = sin;
                bfbVar.T = cos;
                pn9Var.invalidate();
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
            ofFloat.addUpdateListener(new qy1(this, (byte) 14));
            this.V6.setDuration(220L);
            this.V6.setInterpolator(m93.g);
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
        a22 a22Var = this.R3;
        if (a22Var != null) {
            a22Var.m1(height);
        }
        if (this.y2 != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cn.M(72.0f);
            boolean z = this.Z3;
            fp0 fp0Var = this.g9;
            if (height < currentActionBarHeight) {
                if (z) {
                    this.Z3 = false;
                    if (this.Y3) {
                        fp0Var.a(false, false);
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
                fp0Var.a(true, false);
            }
        }
    }

    public final boolean r2() {
        ImageView imageView;
        if (this.R != null || (imageView = this.o2) == null || imageView.getVisibility() != 0 || pq7.f1().getInt("channelsuggesthint2", 0) >= 2) {
            return false;
        }
        ws5 ws5Var = new ws5(getContext(), 3);
        this.R = ws5Var;
        ws5Var.s(13.0f);
        setHintGlass(this.R);
        this.R.r(true);
        this.R.v(xo6.a0(null, null, 2131743868, px4.h(this.U, this.I3)));
        this.R.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        this.R.q(1.0f, -((getWidth() - cn.M(12.0f)) - ((this.o2.getMeasuredWidth() / 2.0f) + (this.o2.getX() + (this.h2.getX() + this.q2.getX())))));
        addView(this.R, mgf.d(-1, 200.0f, 48, 0.0f, -192.0f, 0.0f, 0.0f));
        ws5 ws5Var2 = this.R;
        ws5Var2.u0 = new iz1(this, (byte) 5);
        ws5Var2.d = 8000L;
        ws5Var2.y();
        pq7.f1().edit().putInt("channelsuggesthint2", pq7.f1().getInt("channelsuggesthint2", 0) + 1).apply();
        return true;
    }

    public final boolean r3() {
        w02 w02Var;
        if (this.S6) {
            return true;
        }
        if (this.v1 && ((w02Var = this.I0) == null || w02Var.length() == 0)) {
            this.v1 = false;
        }
        return this.v1;
    }

    public final boolean s0() {
        ut3 ut3Var;
        w02 w02Var;
        if (this.c7) {
            return true;
        }
        if (!this.o1 || (ut3Var = this.m1) == null || !ut3Var.r() || this.x3) {
            return false;
        }
        return (!this.m1.s() || this.m1.r == 2) && (w02Var = this.I0) != null && w02Var.length() > 0;
    }

    public final void s1() {
        pq7.f1().edit().putInt("aihintshown", 3).apply();
        pq7.v1(this.U).T1().b();
        yx1 yx1Var = this.H3;
        long a = yx1Var != null ? yx1Var.a() : this.I3;
        if (!this.v2) {
            w02 w02Var = this.I0;
            if (w02Var == null) {
                return;
            }
            t1(w02Var.getText(), new mz1(this, (byte) 2));
            return;
        }
        if (this.w2 != null) {
            a1 a1Var = new a1(getContext(), this.N4);
            a1Var.k1(this.w2);
            a1Var.e2 = new mz1(this, (byte) 1);
            nz1 nz1Var = new nz1(this, a, (byte) 0);
            a1Var.f2 = a;
            a1Var.i2 = nz1Var;
            a1Var.show();
        }
    }

    public final void s2(boolean z, boolean z2) {
        if (this.y2 == null || this.X3 || getVisibility() != 0) {
            tz1 tz1Var = this.i1;
            if ((tz1Var == null || tz1Var.getVisibility() != 0) && !this.z3 && this.N3 == null && this.L3 == null) {
                u1();
                return;
            }
            return;
        }
        tz1 tz1Var2 = this.i1;
        boolean z3 = (tz1Var2 == null || tz1Var2.getVisibility() != 0) && !this.z3 && this.N3 == null && (this.f3 == null || this.R2 != null);
        if (!z2 && z && z3 && !this.r3 && !Z0()) {
            u1();
            iz1 iz1Var = this.c0;
            if (iz1Var != null) {
                cn.r(iz1Var);
            }
            iz1 iz1Var2 = new iz1(this, (byte) 21);
            this.c0 = iz1Var2;
            cn.h3(iz1Var2, 200L);
            return;
        }
        this.Y3 = true;
        this.X3 = true;
        if (this.Z3) {
            this.g9.a(true, z);
            if (z3) {
                w02 w02Var = this.I0;
                if (w02Var != null) {
                    w02Var.requestFocus();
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
        if (this.u1 != null || pq7.f1().getBoolean("asr_live_text", true)) {
            ebd ebdVar = this.u1;
            byte b2 = 10;
            if (ebdVar != null && ebdVar.Q && ((b = ebdVar.c) == 2 || b == 4)) {
                if (i != 1 && i != 2 && i != 4 && i != 5) {
                    cn.g3(new my1(this, b2));
                    return;
                }
                ebdVar.j("field: record state " + i, true);
                return;
            }
            if (ebdVar == null || ebdVar.c != 3) {
                if (i == 0) {
                    cn.g3(new my1(this, b2));
                    return;
                } else {
                    if (ebdVar != null) {
                        ebdVar.j("record state " + i, true);
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 2 || i == 4 || i == 5 || i == 0) {
                ebdVar.j("review: record state " + i, true);
            }
        }
    }

    public void setAdjustPanLayoutHelper(kb kbVar) {
        this.b0 = kbVar;
    }

    public void setAnimatedTop(int i) {
        this.L2 = i;
    }

    public void setBotInfo(mv6 mv6Var) {
        O1(mv6Var, true);
    }

    public void setBotWebViewButtonOffsetX(float f) {
        this.U0.setTranslationX(f);
        if (this.I0 != null) {
            this.K = f;
            I2();
        }
        this.j2.setTranslationX(this.H + this.y + f);
        this.f1.setTranslationX(f);
        xz1 xz1Var = this.p2;
        if (xz1Var != null) {
            xz1Var.setTranslationX(f);
        }
    }

    public void setButtons(fi7 fi7Var) {
        Q1(fi7Var, true, true);
    }

    public void setCaption(String str) {
        w02 w02Var = this.I0;
        if (w02Var != null) {
            w02Var.setCaption(str);
            R(true);
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.V2 = chatFull;
        q12 q12Var = this.Y0;
        if (q12Var != null) {
            q12Var.setChatInfo(chatFull);
        }
        h22 h22Var = this.J0;
        if (h22Var != null) {
            h22Var.b = chatFull != null && chatFull.boosts_unrestrict > 0;
            h22Var.invalidate();
        }
        if (hh2.i0(chatFull)) {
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

    public void setDelegate(a22 a22Var) {
        this.R3 = a22Var;
    }

    public void setEditingBusinessLink(TL_account.TL_businessChatLink tL_businessChatLink) {
        String str;
        this.T2 = tL_businessChatLink;
        F2(false);
        if (this.T2 != null) {
            a0(true);
            this.x2.setOnClickListener(new uy1(this, (byte) 6));
            this.x2.setContentDescription(xo6.M0(2131751277, null));
            this.x2.setVisibility(0);
            this.x2.setScaleX(0.1f);
            this.x2.setScaleY(0.1f);
            this.x2.setAlpha(0.0f);
            this.x2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(m93.f).start();
            this.g0 = pq7.v1(this.V.a).w1();
            w02 w02Var = this.I0;
            TextPaint paint = w02Var != null ? w02Var.getPaint() : null;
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
            z8c z8cVar = this.h2;
            if (z8cVar != null) {
                z8cVar.setVisibility(8);
            }
            xz1 xz1Var = this.j2;
            if (xz1Var != null) {
                this.n2 = 0.0f;
                xz1Var.setAlpha(0.0f);
                xz1Var.setScaleX(0.5f);
                xz1Var.setScaleY(0.5f);
            }
            this.s2.setVisibility(8);
            f02 f02Var = this.B2;
            if (f02Var != null) {
                f02Var.setVisibility(8);
            }
        }
    }

    public void setEffectId(long j) {
        this.G8 = j;
        e02 e02Var = this.N0;
        if (e02Var != null) {
            e02Var.setEffect(j);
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
            my1 my1Var = new my1(this, (byte) 29);
            this.K2 = my1Var;
            cn.h3(my1Var, 600L);
            return;
        }
        w02 w02Var = this.I0;
        if (w02Var == null || !w02Var.isFocused()) {
            return;
        }
        if (!this.r3 || this.b3) {
            this.I0.clearFocus();
        }
    }

    @Override // gzb
    public void setFieldText(CharSequence charSequence) {
        W1(charSequence, false);
    }

    public void setInAppInsetsController(wqd wqdVar) {
        this.d9 = wqdVar;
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
            onLongClickListener = new sy1(this, (byte) 1);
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
        pq7.v1(this.U);
        boolean z = g41.a;
        this.w2 = richMessage;
        M2();
    }

    public void setRoundVideoUiFrameClockActive(boolean z) {
        if (this.b2 != z) {
            this.b2 = z;
            j22 j22Var = this.c1;
            if (j22Var != null) {
                j22Var.setExternalFrameClock(z);
            }
            f22 f22Var = this.d2;
            if (f22Var != null) {
                f22Var.f = z;
                System.currentTimeMillis();
                f22Var.h = -1L;
                f22Var.invalidate();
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
        w02 w02Var = this.I0;
        if (w02Var == null) {
            return;
        }
        w02Var.setSelection(i, w02Var.length());
    }

    public void setSideButtonsForAttach(b32 b32Var) {
        z8c z8cVar;
        b32 b32Var2 = this.e9;
        if (b32Var2 != b32Var) {
            if (b32Var2 != null) {
                b32Var2.e(0, false, true);
            }
            this.e9 = b32Var;
            xz1 xz1Var = this.j2;
            if (xz1Var == null || (z8cVar = this.h2) == null || z8cVar.getVisibility() == 0) {
                return;
            }
            boolean z = b32Var != null && X0();
            boolean z2 = (b32Var == null || z) ? false : true;
            if (b32Var != null) {
                b32Var.e(0, z && !r3(), true);
            }
            ViewPropertyAnimator viewPropertyAnimator = this.i2;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator animate = xz1Var.animate();
            float f = z2 ? 1.0f : 0.0f;
            this.n2 = f;
            ViewPropertyAnimator duration = animate.alpha(f).scaleX(z2 ? 1.0f : 0.5f).scaleY(z2 ? 1.0f : 0.5f).setInterpolator(m93.h).setDuration(320L);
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
                this.N5 = rl4.z(1.0f, (float) Math.exp((-j2) / 20.0f), (((this.n5 - this.M5) * 1000.0f) / j2) - f2, f2);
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
        w02 w02Var = this.I0;
        if (w02Var != null) {
            w02Var.setEnabled(z);
        }
    }

    public void setVoiceDraft(s57 s57Var) {
        boolean z;
        File file;
        String str;
        String str2;
        if (s57Var != null) {
            boolean z2 = s57Var.c;
            this.S = z2;
            l lVar = this.G2;
            if (lVar != null) {
                lVar.H.f(1, z2, true);
            }
            a22 a22Var = this.R3;
            TL_stories.StoryItem y0 = a22Var != null ? a22Var.y0() : null;
            MediaController x = MediaController.x();
            int i = this.U;
            long j = this.I3;
            fi7 fi7Var = this.L3;
            fi7 threadMessage = getThreadMessage();
            int i2 = this.y3;
            yx1 yx1Var = this.H3;
            pna e7 = yx1Var != null ? yx1Var.e7() : null;
            long sendMonoForumPeerId = getSendMonoForumPeerId();
            uk7 sendMessageSuggestionParams = getSendMessageSuggestionParams();
            if (x.B1) {
                s57 s57Var2 = x.F1;
                z = true;
                if (s57Var2 != null && (str2 = s57Var.a) != null && str2.equals(s57Var2.a)) {
                    x.F1 = s57Var;
                    x.i1 = i2;
                    x.q1 = fi7Var;
                    x.r1 = threadMessage;
                    x.s1 = y0;
                    x.t1 = e7;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    return;
                }
                if (x.z1 != null && x.z1.b() && x.h1 != null && (file = x.k1) != null && (str = s57Var.a) != null && str.equals(file.getAbsolutePath())) {
                    x.i1 = i2;
                    x.q1 = fi7Var;
                    x.r1 = threadMessage;
                    x.s1 = y0;
                    x.t1 = e7;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    j38.f(x.j1).k(j38.q2, new Object[0]);
                    j38.f(x.j1).k(j38.t2, Integer.valueOf(x.i1), x.h1, x.k1.getAbsolutePath(), Boolean.TRUE, Float.valueOf(s57Var.d), Float.valueOf(s57Var.e));
                    return;
                }
                if (!x.V()) {
                    return;
                }
            } else {
                z = true;
            }
            long i22 = threadMessage == null ? 0L : fi7.i2(i, threadMessage.k, false, false);
            File file2 = s57Var.a == null ? null : new File(s57Var.a);
            if (file2 != null && file2.isFile()) {
                File file3 = file2;
                long j2 = s57Var.b;
                if (j2 > 0) {
                    x.B1 = z;
                    x.C1 = false;
                    x.D1 = s57Var.c;
                    x.F1 = s57Var;
                    x.B0 = false;
                    x.v1 = (byte) 0;
                    x.j1 = i;
                    x.i1 = i2;
                    x.m1 = j;
                    long j3 = i22;
                    x.n1 = j3;
                    x.o1 = sendMonoForumPeerId;
                    x.p1 = sendMessageSuggestionParams;
                    x.q1 = fi7Var;
                    x.r1 = threadMessage;
                    x.s1 = y0;
                    x.t1 = e7;
                    x.l1 = j2;
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    x.h1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = TLObject.FLAG_31;
                    tL_document.id = yxa.p();
                    x.h1.user_id = hwc.h(i).e();
                    x.h1.mime_type = "audio/ogg";
                    yxa.z();
                    x.k1 = file3;
                    Set set = n90.a;
                    String absolutePath = file3.getAbsolutePath();
                    if (absolutePath != null) {
                        n90.a.add(absolutePath);
                    }
                    try {
                        x.z1 = new m50(org.telegram.messenger.a.b, ok4.B(1), new l17(x));
                        if (x.z1.c(s57Var.b, file3)) {
                            return;
                        } else {
                            throw new IllegalStateException("Unable to restore AudioRecorderV2 draft");
                        }
                    } catch (Exception e) {
                        tk4.e("AudioRecorderV2 draft restore failed", e);
                        x57.e0(i).F1(j, j3, null);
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
            tk4.d("voice draft is unusable: path=" + s57Var.a + ", durationMs=" + s57Var.b);
            x57.e0(i).F1(j, i22, null);
        }
    }

    public final void t(boolean z) {
        vj9 vj9Var;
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
        h02 h02Var = this.j1;
        if (h02Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) h02Var.getLayoutParams();
            layoutParams2.leftMargin = cn.M(z2 ? 45.0f : 56.0f);
            layoutParams2.rightMargin = cn.M(z2 ? 5.0f : 8.0f);
            this.j1.setLayoutParams(layoutParams2);
        }
        yj9 yj9Var = this.k1;
        if (yj9Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) yj9Var.getLayoutParams();
            layoutParams3.gravity = z2 ? 83 : 51;
            this.k1.setLayoutParams(layoutParams3);
            if (z2) {
                if (this.G5 == null) {
                    vj9 vj9Var2 = new vj9(R.raw.chat_audio_record_delete_outline, cn.M(28.0f), cn.M(28.0f), false, null);
                    this.G5 = vj9Var2;
                    vj9Var2.F(true);
                }
                vj9Var = this.G5;
            } else {
                vj9Var = this.H5;
            }
            if (vj9Var != null && this.k1.getAnimatedDrawable() != vj9Var) {
                this.k1.setAnimation(vj9Var);
                vj9Var.q0 = vj9Var != this.G5;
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
            nbd nbdVar = this.V1;
            if (nbdVar != null) {
                this.i1.removeView(nbdVar);
                this.V1 = null;
                return;
            }
            return;
        }
        this.l1.setNewStyleDelegate(new j02(this));
        if (this.V1 == null) {
            nbd nbdVar2 = new nbd(getContext(), this.N4, new k02(this));
            this.V1 = nbdVar2;
            this.i1.addView(nbdVar2, mgf.d(-1, -2.0f, 80, 48.0f, 0.0f, 0.0f, 0.0f));
        }
        i2(false, false);
        b2(z);
        cn.r(wdVar);
        cn.h3(wdVar, 700L);
    }

    public final void t0() {
        float f;
        ee2 I0;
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
    public final void t1(CharSequence charSequence, kyc kycVar) {
        if (this.I0 == null) {
            return;
        }
        yx1 yx1Var = this.H3;
        long a = yx1Var != null ? yx1Var.a() : this.I3;
        Object[] objArr = 0;
        byte b = 1;
        boolean z = sd.b(this.U, n()) != null;
        a1 a1Var = new a1(getContext(), this.N4);
        a1Var.J0 = new oz1(this, z, objArr == true ? 1 : 0);
        a1Var.l1(charSequence);
        a1Var.S2 = new iz1(this, (byte) 26);
        a1Var.d2 = new ww1(this, kycVar, b);
        a1Var.j1(a, this.R2 != null, new nz1(this, a, b));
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
        ofFloat2.setInterpolator(m93.h);
        ofFloat2.setDuration(250L);
        boolean z = yxa.a;
        SharedPreferences.Editor edit = pq7.f1().edit();
        edit.putInt("lockRecordAudioVideoHint", 3);
        edit.apply();
        animatorSet.playTogether(ofFloat2, ofFloat, ObjectAnimator.ofFloat(this, "slideToCancelProgress", 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.c2, "cancelToProgress", 1.0f));
        animatorSet.start();
        t3();
    }

    public final void t3() {
        if ((this.u1 == null && !mrf.a()) || this.Q2 || this.o1) {
            return;
        }
        G0().v();
    }

    public final void u(float f) {
        float i = Utilities.i((f - 0.1f) / 0.9f, 1.0f, 0.0f);
        this.n = y3(0.12f, 0.6f, f) * (this.E0 ? 0.5f : 1.0f);
        float i2 = Utilities.i(i, 1.0f, 0.0f) - 1.0f;
        this.h = cn.V1(0.55f, 1.0f, y50.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
        E2();
        this.U0.setRotation((1.0f - m93.h.getInterpolation(i)) * (-20.0f));
    }

    public final boolean u0() {
        if (!DictationAsr.Z() || this.H3 == null || this.I0 == null) {
            return false;
        }
        if ((this.W2 && this.g1) || !this.C0 || this.o1) {
            return false;
        }
        return (mrf.a() && pq7.f1().getBoolean("design_voice_live_field", true)) ? false : true;
    }

    public void u1() {
        if ((N0() && C()) || org.telegram.ui.ActionBar.e.hasSheets(this.H3)) {
            return;
        }
        a22 a22Var = this.R3;
        if (a22Var != null) {
            a22Var.J0();
        }
        w02 w02Var = this.I0;
        if (w02Var == null || cn.I3(w02Var)) {
            return;
        }
        this.I0.clearFocus();
        this.I0.requestFocus();
    }

    public final boolean u2() {
        yx1 yx1Var = this.H3;
        TLRPC.EncryptedChat encryptedChat = yx1Var != null ? yx1Var.h : null;
        return encryptedChat == null || cn.Z0(encryptedChat.layer) >= 101;
    }

    @Override // e8c
    public final void updateColors() {
        TextPaint textPaint;
        h8c h8cVar = this.N4;
        try {
            w02 w02Var = this.I0;
            if (w02Var != null) {
                n9c.l(w02Var, 34, l8c.Ge, h8cVar);
                n9c.v(this.I0, l8c.He, h8cVar);
                n9c.y(this.I0, l8c.gg, h8cVar);
            }
            Paint paint = this.I2;
            if (paint != null) {
                paint.setColor(M0(l8c.Mf));
            }
            h22 h22Var = this.J0;
            if (h22Var != null) {
                ((p5b) h22Var.c).setTextColor(M0(l8c.Fl));
                h22Var.invalidate();
            }
            AnimatedArrowDrawable animatedArrowDrawable = this.x4;
            if (animatedArrowDrawable != null) {
                animatedArrowDrawable.a.setColor(M0(l8c.Fl));
                animatedArrowDrawable.invalidateSelf();
            }
            e02 e02Var = this.N0;
            if (e02Var != null && this.O0 != 0 && e02Var.getBackground() != null) {
                int M0 = M0((this.K0 != Integer.MAX_VALUE || f1()) ? l8c.Je : l8c.Fl);
                if (M0 != this.O0) {
                    this.O0 = M0;
                    l8c.G1(e02Var.getBackground(), Color.argb(24, Color.red(M0), Color.green(M0), Color.blue(M0)), true);
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        M();
        ut3 ut3Var = this.m1;
        if (ut3Var != null) {
            ut3Var.P();
        }
        L2();
        RecordCircle recordCircle = this.F2;
        if (recordCircle != null) {
            recordCircle.j();
        }
        f22 f22Var = this.d2;
        if (f22Var != null) {
            f22Var.h();
        }
        SlideTextView slideTextView = this.c2;
        if (slideTextView != null) {
            slideTextView.b();
        }
        j22 j22Var = this.c1;
        if (j22Var != null && (textPaint = j22Var.J) != null) {
            textPaint.setColor(j22Var.P.M0(l8c.A6));
        }
        h02 h02Var = this.j1;
        if (h02Var != null) {
            h02Var.e.setColor(l8c.v0(null, l8c.U6, false));
            h02Var.P = 0;
            t3d t3dVar = h02Var.T;
            if (t3dVar != null) {
                t3dVar.b();
            }
        }
        NumberTextView numberTextView = this.f0;
        if (numberTextView != null && this.I0 != null) {
            if (this.h0 - this.g0 < 0) {
                numberTextView.setTextColor(M0(l8c.j7));
            } else {
                numberTextView.setTextColor(M0(l8c.s6));
            }
        }
        M0(l8c.Nf);
        u02 u02Var = this.q0;
        if (u02Var != null) {
            u02Var.d.setColor(l8c.v0(null, l8c.rj, false));
            io0 io0Var = u02Var.r;
            if (io0Var != null) {
                io0Var.updateColors();
            }
            u02Var.invalidate();
        }
        n12 n12Var = this.z2;
        if (n12Var != null) {
            n12Var.d();
        }
        int M02 = this.e1 ? M0(l8c.Fl) : -1;
        c02 c02Var = this.f1;
        if (c02Var != null && (!this.N8 || M02 != this.L8)) {
            this.N8 = true;
            this.L8 = M02;
            c02Var.setColorFilter(new PorterDuffColorFilter(M02, PorterDuff.Mode.SRC_IN));
        }
        int M03 = M0(l8c.c6);
        if (this.O8 && M03 == this.M8) {
            return;
        }
        this.O8 = true;
        this.M8 = M03;
        vz1 vz1Var = this.U0;
        if (vz1Var != null) {
            vz1Var.setBackground(l8c.d0(M03, 1, -1));
        }
        ImageView imageView = this.V0;
        if (imageView != null) {
            float M = cn.M(19.0f);
            int M2 = cn.M(1.0f);
            int M3 = cn.M(3.0f);
            imageView.setBackground(l8c.U(M, M03, M2, M3, M2, M3));
        }
    }

    public final void v(cqa cqaVar) {
        a22 a22Var = this.R3;
        if (a22Var != null) {
            cqaVar.H = a22Var.y0();
            cqaVar.J = this.R3.K();
        }
    }

    public final void v1() {
        if (N0() && C()) {
            return;
        }
        yx1 yx1Var = this.H3;
        if (org.telegram.ui.ActionBar.e.hasSheets(yx1Var)) {
            return;
        }
        o2((cn.D || cn.E || (yx1Var != null && yx1Var.isInBubbleMode()) || this.b3) ? 0 : 2, 0, true, true);
        a22 a22Var = this.R3;
        if (a22Var != null) {
            a22Var.J0();
        }
        w02 w02Var = this.I0;
        if (w02Var != null) {
            w02Var.requestFocus();
        }
        cn.I3(this.I0);
        if (this.b3) {
            this.d3 = true;
            return;
        }
        if (cn.D || this.r3 || cn.E) {
            return;
        }
        if (yx1Var == null || !yx1Var.isInBubbleMode()) {
            this.c4 = true;
            q12 q12Var = this.Y0;
            if (q12Var != null) {
                q12Var.onTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
            g02 g02Var = this.j4;
            cn.r(g02Var);
            cn.h3(g02Var, 100L);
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
            l1a l1aVar = this.u2;
            if (l1aVar != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) l1aVar.getLayoutParams();
                if (layoutParams2.bottomMargin != M) {
                    layoutParams2.bottomMargin = M;
                    this.u2.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        tz1 tz1Var;
        float f3 = 0.0f;
        if (i == 0) {
            nbd nbdVar = this.V1;
            if (nbdVar != null) {
                nbdVar.setVisibleHeight(f);
            }
            if (this.G2 != null) {
                if (this.M1 && this.d6 && (tz1Var = this.i1) != null && tz1Var.getVisibility() == 0) {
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
                ana anaVar = this.M0;
                anaVar.setAlpha(f);
                anaVar.setScaleX(cn.V1(0.5f, 1.0f, f));
                anaVar.setScaleY(cn.V1(0.5f, 1.0f, f));
                anaVar.setVisibility(f <= 0.0f ? 4 : 0);
            } else if (i == 3) {
                float V1 = cn.V1(1.0f, 0.79f, f);
                tz1 tz1Var2 = this.s2;
                tz1Var2.setScaleX(V1);
                tz1Var2.setScaleY(cn.V1(1.0f, 0.79f, f));
                float V12 = cn.V1(0.79f, 1.0f, f);
                ImageView imageView = this.t2;
                imageView.setScaleX(V12);
                imageView.setScaleY(cn.V1(0.79f, 1.0f, f));
                imageView.setVisibility(f <= 0.0f ? 8 : 0);
                imageView.setAlpha(f);
                e02 e02Var = this.N0;
                if (e02Var != null) {
                    e02Var.setSameWidthFactor(f);
                }
            }
        }
        invalidate();
    }

    public final boolean w0(TL_keyboard.KeyboardButtonProto keyboardButtonProto, fi7 fi7Var, fi7 fi7Var2, ct1 ct1Var) {
        yx1 yx1Var;
        int i;
        int i2 = 0;
        if (keyboardButtonProto != null && fi7Var2 != null && ((yx1Var = this.H3) == null || yx1Var.k4 != 5)) {
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = (TL_keyboard.TL_inlineButtonTypeUserProfile) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class);
            TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) p1c.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class);
            TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class);
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (tL_inlineButtonTypeCopy != null) {
                cn.g(tL_inlineButtonTypeCopy.copy_text);
                d61.b0(yx1Var).i(xo6.a0(null, null, 2131750807, tL_inlineButtonTypeCopy.copy_text)).k(true);
                return true;
            }
            if (keyboardButtonProto instanceof TL_keyboard.TL_keyboardButton) {
                TL_keyboard.TL_keyboardButton tL_keyboardButton = (TL_keyboard.TL_keyboardButton) keyboardButtonProto;
                if (tL_keyboardButton.type instanceof TL_keyboard.TL_buttonTypeDefault) {
                    cqa b = cqa.b(tL_keyboardButton.text, this.I3, fi7Var, getThreadMessage(), null, false, null, null, null, true, 0, 0, null, false);
                    b.K = yx1Var != null ? yx1Var.e7() : null;
                    b.Q = this.G8;
                    this.G8 = 0L;
                    this.N0.setEffect(0L);
                    eqa.B(this.U).q0(b);
                    return true;
                }
            }
            Activity activity = this.G3;
            if (tL_inlineButtonTypeUrl != null) {
                if (m31.A(tL_inlineButtonTypeUrl.url)) {
                    m31.s(activity, Uri.parse(tL_inlineButtonTypeUrl.url), true, true, ct1Var);
                    return true;
                }
                el.o0(this.H3, tL_inlineButtonTypeUrl.url, false, true, true, false, ct1Var, null, this.N4);
                return true;
            }
            if (p1c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPhone.class)) {
                yx1Var.cc(2, fi7Var2);
                return true;
            }
            if (!p1c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class)) {
                if (p1c.b(keyboardButtonProto)) {
                    TLRPC.Message message = fi7Var2.k;
                    long j = message.via_bot_id;
                    if (j == 0) {
                        j = message.from_id.user_id;
                    }
                    long j2 = j;
                    o12 o12Var = new o12(this, fi7Var2, j2, keyboardButtonProto, fi7Var, pq7.v1(this.U).a2(Long.valueOf(j)));
                    if (nnf.b(this.U, j2) || pq7.v1(this.U).Y3.contains(Long.valueOf(j2))) {
                        o12Var.run();
                        return true;
                    }
                    el.n(yx1Var, pq7.v1(this.U).a2(Long.valueOf(this.I3)), new ij2((Object) this, (Object) o12Var, j2, (byte) 16), null);
                    return true;
                }
                if (p1c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = xo6.M0(2131744976, "ShareYouLocationTitle");
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131744978, "ShareYouLocationInfo");
                    alertDialog$Builder.j(xo6.M0(2131747393, "OK"), new eg((Object) this, (Object) fi7Var2, (Object) keyboardButtonProto, (byte) 17));
                    alertDialog$Builder.g(xo6.M0(2131752532, "Cancel"), null);
                    yx1Var.showDialog(efVar);
                    return true;
                }
                if (p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    eqa.B(this.U).m0(true, fi7Var2, keyboardButtonProto, null, null, yx1Var);
                    return true;
                }
                if (tL_inlineButtonTypeSwitchInline != null) {
                    if (!yx1Var.bb(tL_inlineButtonTypeSwitchInline)) {
                        if (!tL_inlineButtonTypeSwitchInline.same_peer) {
                            Bundle k = rl4.k(1, "onlySelect", "dialogsType", true);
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
                            gq3 gq3Var = new gq3(k);
                            gq3Var.H2 = new eg((Object) this, (Object) fi7Var2, (Object) tL_inlineButtonTypeSwitchInline, (byte) 18);
                            yx1Var.presentFragment(gq3Var);
                            return true;
                        }
                        TLRPC.Message message2 = fi7Var2.k;
                        long j3 = message2.from_id.user_id;
                        long j4 = message2.via_bot_id;
                        if (j4 != 0) {
                            j3 = j4;
                        }
                        TLRPC.User a2 = pq7.v1(this.V.a).a2(Long.valueOf(j3));
                        if (a2 != null) {
                            setFieldText("@" + uwc.p(a2) + " " + tL_inlineButtonTypeSwitchInline.query);
                            return true;
                        }
                    }
                } else if (tL_inlineButtonTypeUserProfile != null) {
                    if (pq7.v1(this.U).a2(Long.valueOf(tL_inlineButtonTypeUserProfile.user_id)) != null) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", tL_inlineButtonTypeUserProfile.user_id);
                        yx1Var.presentFragment(new ProfileActivity(bundle, null));
                        return true;
                    }
                } else if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType == null || fi7Var2.k == null) {
                        tk4.d("button.peer_type is null");
                    } else {
                        if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot)) {
                            if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                                TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                                Boolean bool = tL_requestPeerTypeUser.bot;
                                Boolean bool2 = tL_requestPeerTypeUser.premium;
                                ty1 ty1Var = new ty1(this, fi7Var2, tL_buttonTypeRequestPeer);
                                kw7 kw7Var = kw7.o2;
                                org.telegram.ui.ActionBar.e R = LaunchActivity.R();
                                if (R == null || kw7.o2 != null) {
                                    return false;
                                }
                                kw7 kw7Var2 = new kw7(R, i, bool, bool2, ty1Var);
                                kw7Var2.show();
                                kw7.o2 = kw7Var2;
                                return false;
                            }
                            Bundle k2 = rl4.k(15, "onlySelect", "dialogsType", true);
                            TLRPC.Message message3 = fi7Var2.k;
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
                                tk4.g(e, true);
                            }
                            gq3 gq3Var2 = new gq3(k2);
                            gq3Var2.H2 = new ty1(this, fi7Var2, tL_buttonTypeRequestPeer);
                            yx1Var.presentFragment(gq3Var2);
                            return false;
                        }
                        TLRPC.User j5 = getParentFragment() != null ? getParentFragment().j() : pq7.v1(this.U).a2(Long.valueOf(this.I3));
                        if (j5 != null) {
                            s53.e(getContext(), this.U, j5, (TLRPC.TL_requestPeerTypeCreateBot) tL_buttonTypeRequestPeer.peer_type, false, new gx0(this, fi7Var2, tL_buttonTypeRequestPeer, j5), this.N4, null);
                            return false;
                        }
                    }
                }
                return true;
            }
            TL_keyboard.TL_buttonTypeRequestPoll tL_buttonTypeRequestPoll = (TL_keyboard.TL_buttonTypeRequestPoll) p1c.a(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPoll.class);
            Boolean valueOf = (tL_buttonTypeRequestPoll.flags & 1) != 0 ? Boolean.valueOf(tL_buttonTypeRequestPoll.quiz) : null;
            yx1Var.ta();
            f71 f71Var = yx1Var.c2;
            if (f71Var != null) {
                f71Var.e2 = false;
                f71Var.E2.setVisibility(8);
                f71Var.f1(false, valueOf);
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
        yx1 yx1Var;
        Editable editable;
        ly9 ly9Var;
        CharSequence[] charSequenceArr;
        ArrayList Z;
        if (this.I0 == null || (yx1Var = this.H3) == null) {
            return;
        }
        pq7.v1(this.U);
        boolean z = g41.a;
        TL_iv.RichMessage richMessage = this.w2;
        if (richMessage != null) {
            ly9Var = new ly9(richMessage);
        } else {
            Editable text = this.I0.getText();
            if (!TextUtils.isEmpty(text) && TextUtils.indexOf((CharSequence) text, '`') >= 0) {
                try {
                    charSequenceArr = new CharSequence[]{new SpannableStringBuilder(text)};
                    Z = x57.e0(this.U).Z(charSequenceArr, true, true);
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                if (Z != null && !Z.isEmpty()) {
                    editable = new SpannableStringBuilder(charSequenceArr[0]);
                    fi7.b(editable, Z, false, false, false, false, 0);
                    ly9 ly9Var2 = new ly9(editable);
                    if (editable == text) {
                        int selectionStart = this.I0.getSelectionStart();
                        int selectionEnd = this.I0.getSelectionEnd();
                        if (selectionStart < 0) {
                            selectionStart = this.I0.length();
                        }
                        if (selectionEnd < 0) {
                            selectionEnd = selectionStart;
                        }
                        ly9Var2.c = selectionStart;
                        ly9Var2.d = selectionEnd;
                    }
                    ly9Var2.P = new iz1(this, (byte) 10);
                    ly9Var = ly9Var2;
                }
            }
            editable = text;
            ly9 ly9Var22 = new ly9(editable);
            if (editable == text) {
            }
            ly9Var22.P = new iz1(this, (byte) 10);
            ly9Var = ly9Var22;
        }
        ly9Var.setResourceProvider(this.N4);
        ly9Var.N = yx1Var;
        ly9Var.s = yx1Var.Y;
        ly9Var.w = yx1Var.e0;
        ly9Var.O = new iz1(this, (byte) 11);
        yx1Var.presentFragment(ly9Var);
    }

    public final void w2() {
        tz1 tz1Var;
        TL_agent.settings settingsVar;
        if (this.I0 == null || (tz1Var = this.q2) == null) {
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
            tz1Var.addView(this.j7, mgf.d(-1, 44.0f, 83, 52.0f, 0.0f, 0.0f, 0.0f));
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
        pn9 pn9Var = this.l1;
        if (pn9Var != null) {
            pn9Var.setNewContentAlpha(1.0f);
            this.l1.setAlpha(Math.max(0.0f, 1.0f - (1.8f * f)));
            float V1 = cn.V1(1.0f, 0.94f, f);
            this.l1.setPivotX(cn.M(17.0f));
            this.l1.setPivotY(r4.getHeight() / 2.0f);
            this.l1.setScaleX(V1);
            this.l1.setScaleY(V1);
            this.l1.setTranslationX((-cn.M(20.0f)) * f);
            this.l1.setVisibility(f >= 1.0f ? 4 : 0);
        }
        nbd nbdVar = this.V1;
        if (nbdVar != null) {
            nbdVar.setModeProgress(f);
            this.V1.setVisibility(f <= 0.0f ? 8 : 0);
        }
    }

    public final void x0() {
        ji7 ji7Var;
        uk7 b;
        TLRPC.Chat chat;
        int i;
        uk7 b2;
        fi7 fi7Var = this.R2;
        if (fi7Var != null) {
            boolean D5 = fi7Var.D5();
            yx1 yx1Var = this.H3;
            if (D5 && !hh2.z(this.U, 24, fi7.E0(this.R2.k))) {
                if (yx1Var == null || (b2 = yx1Var.C5) == null) {
                    b2 = uk7.b(this.R2.k.suggested_post);
                }
                if (!ygb.R(this.U, b2.a)) {
                    if (yx1Var != null) {
                        yx1Var.Hc(b2);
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
                if (pq7.v1(this.U).R3() || pq7.v1(this.U).r4.w1.f() <= this.h0) {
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
                    cn.h3(new my1(this, b3), 200L);
                }
            }
            w02 w02Var = this.I0;
            CharSequence textToUse = w02Var == null ? "" : w02Var.getTextToUse();
            fi7 fi7Var2 = this.R2;
            if (fi7Var2 == null || fi7Var2.D != 19) {
                textToUse = cn.q1(textToUse);
            }
            CharSequence[] charSequenceArr = {textToUse};
            if (TextUtils.isEmpty(charSequenceArr[0])) {
                TLRPC.MessageMedia messageMedia = this.R2.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || messageMedia == null) {
                    cn.E3(-3.0f, this.I0, null);
                    tz0.H.a();
                    return;
                }
            }
            ArrayList Z = x57.e0(this.U).Z(charSequenceArr, u2(), true);
            if (!TextUtils.equals(charSequenceArr[0], this.R2.v) || ((Z != null && !Z.isEmpty()) || !this.R2.k.entities.isEmpty() || (this.R2.k.media instanceof TLRPC.TL_messageMediaWebPage))) {
                fi7 fi7Var3 = this.R2;
                fi7Var3.y1 = charSequenceArr[0];
                fi7Var3.z1 = Z;
                fi7Var3.A1 = this.Q3;
                if (yx1Var != null && (chat = yx1Var.e) != null && (((i = fi7Var3.D) == 0 || i == 19) && !hh2.m(chat))) {
                    fi7 fi7Var4 = this.R2;
                    fi7Var4.A1 = false;
                    TLRPC.Message message = fi7Var4.k;
                    message.flags &= -513;
                    message.media = null;
                } else if (yx1Var == null || (ji7Var = yx1Var.B5) == null) {
                    fi7 fi7Var5 = this.R2;
                    fi7Var5.A1 = false;
                    int i2 = fi7Var5.D;
                    if (i2 == 0 || i2 == 19) {
                        TLRPC.Message message2 = fi7Var5.k;
                        message2.flags |= 512;
                        message2.media = new TLRPC.TL_messageMediaEmpty();
                    }
                } else {
                    if (yx1Var.c6 instanceof TLRPC.TL_webPagePending) {
                        fi7 fi7Var6 = this.R2;
                        fi7Var6.A1 = false;
                        int i3 = fi7Var6.D;
                        if (i3 == 0 || i3 == 19) {
                            fi7Var6.k.media = new TLRPC.TL_messageMediaEmpty();
                            this.R2.k.flags |= 512;
                        }
                    } else {
                        TLRPC.WebPage webPage = ji7Var.v;
                        fi7 fi7Var7 = this.R2;
                        if (webPage != null) {
                            fi7Var7.A1 = false;
                            TLRPC.Message message3 = fi7Var7.k;
                            message3.flags |= 512;
                            message3.media = new TLRPC.TL_messageMediaWebPage();
                            this.R2.k.media.webpage = yx1Var.B5.v;
                        } else {
                            fi7Var7.A1 = false;
                            int i4 = fi7Var7.D;
                            if (i4 == 0 || i4 == 19) {
                                TLRPC.Message message4 = fi7Var7.k;
                                message4.flags |= 512;
                                message4.media = new TLRPC.TL_messageMediaEmpty();
                            }
                        }
                    }
                    TLRPC.Message message5 = this.R2.k;
                    ji7 ji7Var2 = yx1Var.B5;
                    message5.invert_media = ji7Var2.r;
                    if (ji7Var2.o) {
                        TLRPC.MessageMedia messageMedia2 = message5.media;
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                            boolean z = ji7Var2.q;
                            messageMedia2.force_small_media = z;
                            messageMedia2.force_large_media = !z;
                        }
                    }
                }
                if (this.R2.D5()) {
                    cqa a = cqa.a(fi7.E0(this.R2.k), this.R2.y1.toString());
                    if (yx1Var == null || (b = yx1Var.C5) == null) {
                        b = uk7.b(this.R2.k.suggested_post);
                    }
                    a.V = b;
                    a.T = km3.n(this.R2.k.saved_peer_id);
                    a.G = this.R2.C2();
                    fi7 fi7Var8 = this.R2;
                    a.r = fi7Var8;
                    a.D = fi7Var8;
                    boolean z2 = fi7Var8.I0() instanceof TLRPC.TL_document;
                    fi7 fi7Var9 = this.R2;
                    if (z2) {
                        a.g = (TLRPC.TL_document) fi7Var9.I0();
                        a.b = a.a;
                        a.a = null;
                    } else {
                        TLRPC.MessageMedia messageMedia3 = fi7Var9.k.media;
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
                    eqa.B(this.U).q0(a);
                } else {
                    eqa B = eqa.B(this.U);
                    fi7 fi7Var10 = this.R2;
                    B.s(fi7Var10, null, null, null, null, null, null, null, false, fi7Var10.C2(), null);
                }
            }
            T1(null, null, false);
        }
    }

    public final void x1(CharSequence charSequence, CharSequence charSequence2, String str) {
        yx1 yx1Var;
        if (this.I0 == null || (yx1Var = this.H3) == null) {
            return;
        }
        pq7.v1(this.U);
        boolean z = g41.a;
        ly9 ly9Var = new ly9(str);
        ly9Var.h = charSequence;
        ly9Var.n = charSequence2;
        ly9Var.setResourceProvider(this.N4);
        ly9Var.N = yx1Var;
        ly9Var.s = yx1Var.Y;
        ly9Var.w = yx1Var.e0;
        ly9Var.P = new my1(this, (byte) 20);
        ly9Var.O = new my1(this, (byte) 21);
        yx1Var.presentFragment(ly9Var);
    }

    public final void x2() {
        e02 e02Var = this.N0;
        if (e02Var != null) {
            boolean z = sd.b(this.U, n()) != null;
            qd qdVar = this.A6;
            if (qdVar == null) {
                if (!z) {
                    return;
                }
                qdVar = new qd(e02Var);
                this.A6 = qdVar;
                e02Var.k0 = qdVar;
                e02Var.m0 = this;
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
        c02 c02Var;
        a aVar = this.d1;
        if (aVar == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        boolean z = this.g1;
        Property property = View.SCALE_Y;
        Property property2 = View.SCALE_X;
        Property property3 = View.ALPHA;
        if (!z || (c02Var = this.f1) == null) {
            animatorSet.playTogether(ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(aVar, (Property<a, Float>) property, 0.6f, 1.0f));
        } else {
            aVar.setAlpha(1.0f);
            aVar.setScaleX(1.0f);
            aVar.setScaleY(1.0f);
            c02Var.setAlpha(0.0f);
            animatorSet.playTogether(ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property2, 0.6f, 1.0f), ObjectAnimator.ofFloat(c02Var, (Property<c02, Float>) property, 0.6f, 1.0f));
            animatorSet.addListener(new q01(c02Var, (byte) 13));
        }
        animatorSet.setStartDelay(60L);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(m93.g);
        return animatorSet;
    }

    public boolean y() {
        return false;
    }

    public final void y0(Canvas canvas, boolean z) {
        if (this.l6) {
            int z2 = (int) rl4.z(1.0f, this.p6, l8c.c3.getIntrinsicHeight(), this.L2);
            View view = this.y2;
            if (view != null && view.getVisibility() == 0) {
                z2 = (int) (((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + z2);
            }
            int intrinsicHeight = l8c.c3.getIntrinsicHeight() + z2;
            if (z) {
                l8c.c3.setAlpha((int) (this.p6 * 255.0f));
                l8c.c3.setBounds(0, z2, getMeasuredWidth(), intrinsicHeight);
                l8c.c3.draw(canvas);
            }
            int M0 = M0(l8c.De);
            Paint paint = this.o6;
            paint.setColor(M0);
            canvas.drawRect(0.0f, intrinsicHeight, getWidth(), getHeight(), paint);
        }
    }

    public final void y1() {
        my1 my1Var = new my1(this, (byte) 4);
        if (nnf.b(this.U, this.I3) || pq7.v1(this.U).Y3.contains(Long.valueOf(this.I3))) {
            my1Var.run();
            return;
        }
        el.n(this.H3, pq7.v1(this.U).a2(Long.valueOf(this.I3)), new dl1(this, my1Var, (byte) 25), new my1(this, (byte) 5));
    }

    public final void y2() {
        float f;
        xz1 xz1Var = this.j2;
        if (xz1Var == null) {
            return;
        }
        float f2 = this.H + this.y + this.X8;
        e02 e02Var = this.N0;
        if (e02Var != null) {
            f = e02Var.getAlpha() * (-y50.d(56.0f, e02Var.l(), 0));
        } else {
            f = 0.0f;
        }
        xz1Var.setTranslationX(f2 + f);
    }

    public final void z() {
        if (this.Y0.getParent() == null) {
            wqd wqdVar = this.d9;
            ViewGroup viewGroup = this.f2;
            q12 q12Var = this.Y0;
            if (wqdVar == null) {
                viewGroup.addView(q12Var);
            } else {
                viewGroup.addView(q12Var, mgf.c(-1.0f, -1));
            }
        }
    }

    public final boolean z0(Canvas canvas, cyc cycVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float e = this.b9.e(this.I0.canScrollVertically(-1));
        float e2 = this.c9.e(this.I0.canScrollVertically(1));
        if (e <= 0.0f && e2 <= 0.0f) {
            return ((Boolean) cycVar.run()).booleanValue();
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, this.I0.getX() + this.I0.getMeasuredWidth() + cn.M(5.0f), this.I0.getY() + this.I0.getMeasuredHeight() + cn.M(2.0f), j38.d4, 31);
        boolean booleanValue = ((Boolean) cycVar.run()).booleanValue();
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
        z8c z8cVar = this.h2;
        if (z8cVar != null) {
            z8cVar.setTranslationX(this.H + this.y + this.X8);
            z8cVar.setAlpha(SystemClock.uptimeMillis() < this.W8 ? 0.0f : this.I * this.J);
            z8cVar.setVisibility(z8cVar.getAlpha() > 0.0f ? 0 : 8);
            xz1 xz1Var = this.j2;
            if (xz1Var != null && this.n6) {
                xz1Var.setAlpha(this.n2 * this.J);
            }
        }
        f02 f02Var = this.B2;
        if (f02Var != null) {
            f02Var.setTranslationX(f02Var.a);
        }
    }

    @Override // gzb
    public t04 getEditField() {
        return this.I0;
    }

    @Override // gzb
    public yx1 getParentFragment() {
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

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
