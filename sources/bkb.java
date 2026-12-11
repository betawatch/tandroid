// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.Pair;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class bkb implements nu7 {
    public static bkb H2;
    public an2 A0;
    public View A1;
    public final wib A2;
    public final pjb B0;
    public View B1;
    public boolean B2;
    public gjb C0;
    public ng8 C1;
    public boolean C2;
    public rd1 D0;
    public final lg8 D1;
    public boolean D2;
    public final v76 E;
    public final r1a E0;
    public TextureView E1;
    public ljb E2;
    public ValueAnimator F;
    public final w1c F0;
    public dg8 F1;
    public float F2;
    public wjb G;
    public final x1c G0;
    public fg8 G1;
    public ValueAnimator G2;
    public float H;
    public final fn2 H0;
    public File H1;
    public final RectF I;
    public final w1c I0;
    public ArrayList I1;
    public float J;
    public final en2 J0;
    public ArrayList J1;
    public boolean K;
    public final apc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public kgb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public rx4 N0;
    public long N1;
    public long O;
    public et3 O0;
    public boolean O1;
    public boolean P;
    public final qd9 P0;
    public int P1;
    public final po Q;
    public final l61 Q0;
    public boolean Q1;
    public Runnable R;
    public final yib R0;
    public boolean R1;
    public ukc S;
    public final wn4 S0;
    public boolean S1;
    public int T;
    public final wn4 T0;
    public boolean T1;
    public int U;
    public final tl5 U0;
    public float U1;
    public int V;
    public final tl5 V0;
    public int V1;
    public boolean W;
    public final ocd W0;
    public boolean W1;
    public boolean X;
    public final xl5 X0;
    public boolean X1;
    public boolean Y;
    public final qjb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final e83 a;
    public int a0;
    public final t0c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final roc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final bu8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final rjb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final xib e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final os3 f1;
    public Runnable f2;
    public byte g0;
    public z99 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final ca9 h1;
    public sdb h2;
    public final ojb i0;
    public z99 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final k91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final xl5 l1;
    public boolean l2;
    public final pgb m0;
    public final xl5 m1;
    public oa6 m2;
    public final akb n;
    public final FrameLayout n0;
    public final xl5 n1;
    public lt6 n2;
    public final wn4 o0;
    public final xl5 o1;
    public ValueAnimator o2;
    public final y9a p0;
    public final cu8 p1;
    public zxa p2;
    public final kua q0;
    public final rdc q1;
    public Boolean q2;
    public final tjb r;
    public eib r0;
    public hd1 r1;
    public lib r2;
    public final yn4 s;
    public final cn0 s0;
    public mjb s1;
    public AnimatorSet s2;
    public final v10 t0;
    public njb t1;
    public boolean t2;
    public final ly8 u0;
    public final t0c u1;
    public int u2;
    public boolean v0;
    public final l61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public fjb w1;
    public xjb w2;
    public long x;
    public String x0;
    public ji9 x1;
    public boolean x2;
    public sjb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public jib y2;
    public cib z0;
    public View z1;
    public t23 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [wib] */
    public bkb(Activity activity, int i) {
        e83 e83Var = new e83();
        this.a = e83Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new po((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new cib();
        this.I1 = null;
        this.J1 = null;
        this.K1 = null;
        this.P1 = 0;
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        this.T1 = false;
        this.V1 = -3;
        this.X1 = false;
        bjb bjbVar = new bjb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new yx4() { // from class: wib
            @Override // yx4
            public final void a(vx4 vx4Var, int[] iArr) {
                qd9 qd9Var = bkb.this.P0;
                if (qd9Var != null) {
                    qd9Var.h();
                }
            }
        };
        this.b = activity;
        this.c = i;
        this.E = LaunchActivity.c0();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.h = layoutParams;
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.format = -3;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        am.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        akb akbVar = new akb(this, activity);
        this.n = akbVar;
        byte b = 7;
        pib pibVar = new pib(this, b);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(akbVar, pibVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        yn4 yn4Var = new yn4(activity, windowManager, this.n, layoutParams);
        this.s = yn4Var;
        yn4Var.a(new jjb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        akb akbVar2 = this.n;
        tjb tjbVar = new tjb(this, activity);
        this.r = tjbVar;
        akbVar2.addView(tjbVar);
        tjb tjbVar2 = this.r;
        ojb ojbVar = new ojb(this, activity);
        this.i0 = ojbVar;
        tjbVar2.addView(ojbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new cn0(this.i0);
        this.t0 = new v10();
        tjb tjbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        tjbVar3.addView(frameLayout);
        tjb tjbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        tjbVar4.addView(frameLayout2);
        tjb tjbVar5 = this.r;
        pgb pgbVar = new pgb((byte) 1, activity, this);
        this.m0 = pgbVar;
        tjbVar5.addView(pgbVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        tjb tjbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        tjbVar6.addView(frameLayout3);
        e41.a(this.n, new yz((byte) 16));
        pjb pjbVar = new pjb(this, activity, this.s0, this.r, e83Var);
        this.B0 = pjbVar;
        akb akbVar3 = this.n;
        Objects.requireNonNull(akbVar3);
        byte b2 = 17;
        pjbVar.setCancelGestures(new lab(akbVar3, b2));
        this.B0.setResetState(new jib(this, (byte) 21));
        this.i0.addView(this.B0, b1f.e(-1, -1, ru7.D1));
        this.B0.setOnClickListener(new rib(this, (byte) 13));
        ojb ojbVar2 = this.i0;
        boolean z = this.K;
        ojbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        ojb ojbVar3 = this.i0;
        float M = am.M(12.0f);
        rj rjVar = gqc.a;
        ojbVar3.setOutlineProvider(new eqc(0, M));
        this.i0.setClipToOutline(true);
        jib jibVar = new jib(this, (byte) 22);
        lg8 lg8Var = new lg8(activity);
        lg8Var.a = new TextPaint(1);
        lg8Var.b = new TextPaint(1);
        r63 r63Var = r63.h;
        lg8Var.s = new fn(lg8Var, 0L, 350L, r63Var);
        byte b3 = 18;
        lg8Var.J = new w48(lg8Var, b3);
        lg8Var.y = jibVar;
        this.D1 = lg8Var;
        qjb qjbVar = new qjb(this, activity, this.s0, this.t0);
        this.Y0 = qjbVar;
        qjbVar.setCollageView(this.B0);
        qjb qjbVar2 = this.Y0;
        qjbVar2.w = new jib(this, (byte) 23);
        qjbVar2.setOnTapListener(new jib(this, (byte) 24));
        this.Y0.setVisibility(8);
        qjb qjbVar3 = this.Y0;
        qjbVar3.O = new jib(this, (byte) 25);
        this.i0.addView(qjbVar3, b1f.e(-1, -1, ru7.D1));
        this.i0.addView(this.D1, b1f.e(-1, -1, ru7.D1));
        akb akbVar4 = this.n;
        byte b4 = 8;
        byte b5 = 13;
        rjb rjbVar = new rjb(this, activity, akbVar4, akbVar4, this.r, e83Var, this.s0);
        this.d1 = rjbVar;
        rjbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new sma((byte) 19));
        e41.a(this.m0, new cz(this, (byte) 22));
        this.d1.setOnHeightUpdate(new kib(this, (byte) 14));
        byte b6 = 5;
        this.d1.setOnPeriodUpdate(new kib(this, b6));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new kib(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new kib(this, b));
        ly8 ly8Var = new ly8(b5, activity, this);
        this.u0 = ly8Var;
        this.r.addView(ly8Var);
        t0c t0cVar = new t0c(activity, this.r, this.i0, e83Var, this.s0);
        this.a1 = t0cVar;
        t0cVar.setOnTimelineClick(new jib(this, b2));
        this.a1.setOnHeightChange(new jib(this, b3));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, b1f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        roc rocVar = new roc(activity);
        this.b1 = rocVar;
        rocVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, b1f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, b1f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, b1f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        t0c t0cVar2 = new t0c(activity, this.r, this.i0, e83Var, this.s0);
        this.u1 = t0cVar2;
        t0cVar2.Y0 = true;
        t0cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, b1f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        xib xibVar = new xib(this, activity, e83Var, this.s0);
        this.e1 = xibVar;
        xibVar.setVisibility(8);
        this.m0.addView(this.e1, b1f.e(-1, -2, 85));
        wn4 wn4Var = new wn4(activity);
        this.o0 = wn4Var;
        wn4Var.setContentDescription(jh6.M0(2131754874, null));
        wn4 wn4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        wn4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        wn4 wn4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wn4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(jwb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new rib(this, (byte) 2));
        this.j0.addView(this.o0, b1f.e(56, 56, 51));
        this.s.a(this.o0);
        y9a y9aVar = new y9a(activity, i);
        this.p0 = y9aVar;
        y9aVar.a(false, false);
        this.p0.setOnClickListener(new tib(this, activity, (byte) 0));
        this.j0.addView(this.p0, b1f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        kua kuaVar = new kua(activity);
        this.q0 = kuaVar;
        kuaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(am.o());
        this.q0.l(jh6.M0(2131746011, null), false);
        this.q0.getPaint().setShadowLayer(am.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(am.M(144.0f));
        this.j0.addView(this.q0, b1f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, b1f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        kib kibVar = new kib(this, b4);
        akb akbVar5 = this.n;
        os3 os3Var = new os3(activity);
        os3Var.x = true;
        os3Var.y = true;
        os3Var.h = kibVar;
        os3Var.a = i;
        os3Var.b = akbVar5;
        os3Var.setScaleType(scaleType);
        os3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        os3Var.setBackground(jwb.f0(553648127, 1, -1));
        os3Var.setVisibility(8);
        os3Var.setAlpha(0.0f);
        os3Var.setOnClickListener(new jh3(os3Var, b6));
        os3Var.f = new bk2(am.M(18.0f), am.M(2.0f), -1);
        os3Var.d();
        this.f1 = os3Var;
        xl5 xl5Var = new xl5(activity, 1);
        xl5Var.o(1.0f, -71.0f);
        xl5Var.d = 2000L;
        xl5Var.V = false;
        xl5Var.I.r(true, false);
        this.l1 = xl5Var;
        xl5Var.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        this.j0.addView(this.l1, b1f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ca9 ca9Var = new ca9(activity);
        this.h1 = ca9Var;
        ca9Var.setScaleType(scaleType);
        ca9 ca9Var2 = this.h1;
        kgb kgbVar = this.L1;
        ca9Var2.setImageResource((kgbVar == null || !kgbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(jwb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new rib(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        k91 k91Var = new k91(activity);
        this.k1 = k91Var;
        k91Var.setBackground(jwb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new rib(this, (byte) 4));
        this.k0.addView(this.k1, b1f.r(46, 56, 53));
        this.k0.addView(this.h1, b1f.r(46, 56, 53));
        this.k0.addView(this.f1, b1f.e(46, 56, 53));
        w1c w1cVar = new w1c(activity);
        this.F0 = w1cVar;
        w1cVar.setBackground(jwb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new rib(this, b6));
        this.F0.setOnLongClickListener(new xt(this, b3));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, b1f.e(56, 56, 53));
        x1c x1cVar = new x1c(activity);
        this.G0 = x1cVar;
        x1cVar.setContentDescription(jh6.M0(2131754882, null));
        this.G0.setOnClickListener(new rib(this, (byte) 6));
        boolean g0 = ku3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, b1f.e(56, 56, 53));
        fn2 fn2Var = new fn2(activity);
        this.H0 = fn2Var;
        fn2Var.setContentDescription(jh6.M0(2131754891, null));
        this.H0.setBackground(jwb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (an2) an2.a().get(6);
        }
        this.H0.setOnClickListener(new rib(this, (byte) 7));
        this.H0.a(new bn2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, b1f.e(56, 56, 53));
        w1c w1cVar2 = new w1c(activity);
        this.I0 = w1cVar2;
        w1cVar2.setContentDescription(jh6.M0(2131754890, null));
        this.I0.setBackground(jwb.f0(553648127, 1, -1));
        this.I0.a(new bn2(new an2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new rib(this, b4));
        this.s.a(this.I0);
        this.j0.addView(this.I0, b1f.e(56, 56, 53));
        en2 en2Var = new en2(activity, this.s);
        this.J0 = en2Var;
        en2Var.a.z0(6);
        this.J0.setSelected((an2) null);
        this.J0.setOnLayoutClick(new kib(this, (byte) 9));
        this.j0.addView(this.J0, b1f.e(-1, 56, 53));
        xl5 xl5Var2 = new xl5(activity, 1);
        xl5Var2.o(1.0f, -20.0f);
        xl5Var2.d = 5000L;
        xl5Var2.j(true);
        xl5Var2.u(jh6.M0(2131744289, null));
        xl5Var2.r0 = new fta((byte) 7);
        this.m1 = xl5Var2;
        xl5Var2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        this.j0.addView(this.m1, b1f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        xl5 xl5Var3 = new xl5(activity, 2);
        xl5Var3.o(0.0f, 28.0f);
        xl5Var3.d = 5000L;
        xl5Var3.q(true);
        this.n1 = xl5Var3;
        this.j0.addView(xl5Var3, b1f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        xl5 xl5Var4 = new xl5(activity, 1);
        xl5Var4.o(1.0f, -20.0f);
        xl5Var4.d = 5000L;
        xl5Var4.u(jh6.M0(2131744277, null));
        this.o1 = xl5Var4;
        xl5Var4.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        this.j0.addView(this.o1, b1f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        apc apcVar = new apc(activity);
        Paint paint = new Paint(1);
        apcVar.a = paint;
        Paint paint2 = new Paint(1);
        apcVar.b = paint2;
        apcVar.e = new fn(apcVar, 0L, 250L, r63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        ho hoVar = new ho(false, true, true);
        apcVar.c = hoVar;
        hoVar.n(0.3f, 250L, r63Var);
        hoVar.w(am.M(13.0f));
        hoVar.u(-1);
        hoVar.x(am.o());
        hoVar.setCallback(apcVar);
        hoVar.b = 1;
        apcVar.a(0L, false);
        this.K0 = apcVar;
        i0(false, false);
        this.j0.addView(this.K0, b1f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.N();
        qd9 qd9Var = new qd9(activity);
        this.P0 = qd9Var;
        qd9Var.setDelegate(bjbVar);
        qd9 qd9Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        qd9Var2.o0 = -1.0f;
        qd9Var2.p0 = z2;
        qd9Var2.invalidate();
        this.l0.addView(this.P0, b1f.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        l61 l61Var = new l61(e83Var, activity, true);
        this.Q0 = l61Var;
        l61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(jh6.M0(2131748515, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, b1f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new rib(this, (byte) 9));
        xl5 xl5Var5 = new xl5(activity, 3);
        xl5Var5.q(true);
        xl5Var5.u(jh6.M0(2131744287, null));
        xl5Var5.h = am.M(320.0f);
        xl5Var5.d = 5000L;
        xl5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = xl5Var5;
        this.l0.addView(xl5Var5, b1f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        ocd ocdVar = new ocd(activity);
        this.W0 = ocdVar;
        ocdVar.N = false;
        ocdVar.setAlpha(0.0f);
        this.l0.addView(this.W0, b1f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new pib(this, b4));
        ocd ocdVar2 = this.W0;
        this.U1 = 0.0f;
        ocdVar2.b(false, 0.0f);
        r1a r1aVar = new r1a(activity, i, new jib(this, (byte) 20));
        this.E0 = r1aVar;
        r1aVar.c = new kib(this, (byte) 10);
        this.l0.addView(r1aVar, b1f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        yib yibVar = new yib(this, activity);
        this.R0 = yibVar;
        yibVar.setOnSwitchModeListener(new kib(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new kib(this, (byte) 12));
        this.n0.addView(this.R0, b1f.e(-1, 48, 55));
        this.s.a(this.R0);
        wn4 wn4Var4 = new wn4(activity);
        this.S0 = wn4Var4;
        wn4Var4.setContentDescription(jh6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(jwb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, b1f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new rib(this, (byte) 10));
        wn4 wn4Var5 = new wn4(activity);
        this.T0 = wn4Var5;
        wn4Var5.setContentDescription(jh6.M0(2131748517, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(jwb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, b1f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new rib(this, (byte) 11));
        tl5 tl5Var = new tl5(activity);
        this.U0 = tl5Var;
        this.n0.addView(tl5Var, b1f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        tl5 tl5Var2 = new tl5(activity);
        this.V0 = tl5Var2;
        tl5Var2.a.t(jh6.M0(2131744276, null), false, true);
        tl5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, b1f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        l61 l61Var2 = new l61(e83Var, activity, true);
        l61Var2.setRoundRadius(24);
        this.v1 = l61Var2;
        l61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(jh6.M0(2131744262, null), false, true);
        this.v1.setOnClickListener(new rib(this, (byte) 12));
        this.n0.addView(this.v1, b1f.d(-1, 48.0f, ru7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        bu8 bu8Var = new bu8(activity);
        bu8Var.b = new ArrayList();
        bu8Var.e = true;
        bu8Var.h = true;
        View view = new View(activity);
        bu8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        bu8Var.addView(view, b1f.e(-1, -1, ru7.D1));
        bu8Var.a(0, R.drawable.media_draw, jh6.M0(2131754809, null));
        bu8Var.a(2, R.drawable.msg_photo_sticker, jh6.M0(2131754751, null));
        bu8Var.a(1, R.drawable.msg_photo_text2, jh6.M0(2131754802, null));
        bu8Var.a(3, R.drawable.media_crop, jh6.M0(2131751658, null));
        bu8Var.a(4, R.drawable.msg_photo_settings, jh6.M0(2131754806, null));
        String M0 = jh6.M0(2131745290, null);
        bu8Var.d = M0;
        bu8Var.e = true;
        au8 au8Var = new au8(bu8Var, activity, M0, true);
        bu8Var.c = au8Var;
        au8Var.setContentDescription(jh6.M0(2131745290, null));
        bu8Var.addView(bu8Var.c, b1f.c(-2.0f, -2));
        bu8Var.e();
        this.c1 = bu8Var;
        bu8Var.setVisibility(8);
        this.c1.setOnClickListener(new kib(this, (byte) 13));
        this.n0.addView(this.c1, b1f.e(-1, 52, 23));
        rdc rdcVar = new rdc(activity);
        this.q1 = rdcVar;
        rdcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, b1f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        cu8 cu8Var = new cu8(activity, i, e83Var);
        this.p1 = cu8Var;
        this.i0.addView(cu8Var, b1f.e(-1, -1, ru7.D1));
        m0(false);
    }

    public static bkb D(Activity activity, int i) {
        bkb bkbVar = H2;
        if (bkbVar != null && (bkbVar.b != activity || bkbVar.c != i)) {
            bkbVar.p(false);
            bkbVar = null;
            H2 = null;
        }
        if (bkbVar != null) {
            return bkbVar;
        }
        bkb bkbVar2 = new bkb(activity, i);
        H2 = bkbVar2;
        return bkbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = j10.e(context, R.drawable.story_camera);
        int M = am.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new kjb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        bkb bkbVar = H2;
        if (bkbVar != null) {
            bkbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        kgb kgbVar = this.L1;
        if (kgbVar != null) {
            return kgbVar.r();
        }
        return 1;
    }

    public final String B() {
        gjb gjbVar = this.C0;
        if (gjbVar == null || gjbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.v2.get(this.u2);
    }

    public final et3 C() {
        if (this.O0 == null) {
            et3 et3Var = new et3(this.b);
            this.O0 = et3Var;
            this.l0.addView(et3Var, b1f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        gjb gjbVar = this.C0;
        if (gjbVar == null || gjbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getNextFlashMode();
        }
        n();
        ArrayList arrayList = this.v2;
        return (String) arrayList.get(this.u2 + 1 >= arrayList.size() ? 0 : this.u2 + 1);
    }

    public final ImageView F() {
        if (this.j1 == null) {
            z99 z99Var = new z99(R.raw.sun_outline, am.M(28.0f), am.M(28.0f), true, null);
            this.i1 = z99Var;
            z99Var.h = true;
            kgb kgbVar = this.L1;
            if (kgbVar == null || !kgbVar.y0) {
                z99Var.L(0);
                this.i1.I(0);
            } else {
                z99Var.I(35);
                this.i1.L(36);
            }
            this.i1.a0 = true;
            int w0 = jwb.w0(jwb.J9, this.a);
            this.i1.M(w0, "Sunny");
            this.i1.M(w0, "Path 6");
            this.i1.M(w0, "Path");
            this.i1.M(w0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(jwb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new rib(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, b1f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        fjb fjbVar = this.w1;
        if (fjbVar == null) {
            return;
        }
        this.w2 = null;
        fjbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-am.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(am.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-am.M(32.0f));
        this.w1.setVisibility(8);
    }

    public final boolean H() {
        return !this.b2 && (this.B0.i() ? this.B0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        rx4 rx4Var;
        if (this.X || (rx4Var = this.N0) == null) {
            return false;
        }
        return rx4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) am.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + am.m)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0236  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(int i, boolean z) {
        kgb kgbVar;
        kgb kgbVar2;
        l61 l61Var;
        kua kuaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        kgb kgbVar3;
        kgb kgbVar4;
        kgb kgbVar5;
        kgb kgbVar6;
        gjb gjbVar;
        byte b = this.g0;
        if (i == b) {
            return;
        }
        this.g0 = i;
        AnimatorSet animatorSet = this.j2;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        N(b, i);
        bu8 bu8Var = this.c1;
        if (bu8Var != null) {
            bu8Var.b(i == 1, z);
        }
        en2 en2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !en2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !en2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || en2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        pjb pjbVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (gjbVar = this.C0) == null || !gjbVar.a || en2Var.e || pjbVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || en2Var.e) ? false : true, z);
        m0(z);
        os3 os3Var = this.f1;
        k91 k91Var = this.k1;
        ca9 ca9Var = this.h1;
        t0c t0cVar = this.u1;
        t0c t0cVar2 = this.a1;
        l61 l61Var2 = this.v1;
        kua kuaVar2 = this.q0;
        rjb rjbVar = this.d1;
        tl5 tl5Var = this.V0;
        tl5 tl5Var2 = this.U0;
        r1a r1aVar = this.E0;
        qjb qjbVar = this.Y0;
        pgb pgbVar = this.m0;
        yib yibVar = this.R0;
        qd9 qd9Var = this.P0;
        if (!z) {
            gjb gjbVar2 = this.C0;
            if (gjbVar2 != null) {
                gjbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            qjbVar.setAlpha(((i != 1 || pjbVar.i()) && i != 2) ? 0.0f : 1.0f);
            pjbVar.setAlpha((i == 0 || (i == 1 && pjbVar.i())) ? 1.0f : 0.0f);
            qd9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            qd9Var.setTranslationY(i == 0 ? 0.0f : am.M(16.0f));
            r1aVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            yibVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            yibVar.setTranslationY((i != 0 || H()) ? am.M(16.0f) : 0.0f);
            tl5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            tl5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            pgbVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            pgbVar.setTranslationY((i == 1 || i == 2) ? 0.0f : am.M(12.0f));
            rjbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            ca9Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            k91Var.setAlpha((i != 1 || (this.P1 != 1 && ((kgbVar2 = this.L1) == null || TextUtils.isEmpty(kgbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            os3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (kgbVar = this.L1) != null && kgbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            t0cVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            t0cVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            kuaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            l61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        gjb gjbVar3 = this.C0;
        if (gjbVar3 != null) {
            l61Var = l61Var2;
            kuaVar = kuaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(gjbVar3, (Property<gjb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            l61Var = l61Var2;
            kuaVar = kuaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || pjbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(qjbVar, (Property<qjb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && pjbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(pjbVar, (Property<pjb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(qd9Var, (Property<qd9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : am.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(qd9Var, (Property<qd9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(r1aVar, (Property<r1a, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(yibVar, (Property<yib, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(yibVar, (Property<yib, Float>) property2, (i != 0 || H()) ? am.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(tl5Var2, (Property<tl5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(tl5Var, (Property<tl5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(pgbVar, (Property<pgb, Float>) property, ((i == 1 && ((kgbVar6 = this.L1) == null || kgbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((kgbVar5 = this.L1) == null || kgbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = am.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(pgbVar, (Property<pgb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(rjbVar, (Property<rjb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(kuaVar, (Property<kua, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(l61Var, (Property<l61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(t0cVar2, (Property<t0c, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(t0cVar, (Property<t0c, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(ca9Var, (Property<ca9, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property, (i == 1 || (this.P1 != 1 && ((kgbVar4 = this.L1) == null || TextUtils.isEmpty(kgbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(os3Var, (Property<os3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (kgbVar3 = this.L1) != null && kgbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<ocd, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new cjb(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(r63.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(pgbVar, (Property<pgb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(rjbVar, (Property<rjb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(kuaVar, (Property<kua, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(l61Var, (Property<l61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(t0cVar2, (Property<t0c, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(t0cVar, (Property<t0c, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ca9Var, (Property<ca9, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property, (i == 1 || (this.P1 != 1 && ((kgbVar4 = this.L1) == null || TextUtils.isEmpty(kgbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(os3Var, (Property<os3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<ocd, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new cjb(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(r63.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        sdb sdbVar = this.h2;
        if (sdbVar != null) {
            am.r(sdbVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new sdb(this, runnable, (byte) 26);
        qjb qjbVar = this.Y0;
        qjbVar.setAlpha(0.0f);
        qjbVar.setVisibility(0);
        qjbVar.n(this.L1, this.h2, j);
        qjbVar.q(this.L1, false);
        am.g3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        kgb kgbVar;
        kgb kgbVar2;
        kgb kgbVar3;
        fjb fjbVar;
        kgb kgbVar4;
        fjb fjbVar2;
        fjb fjbVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            rjb rjbVar = this.d1;
            if (rjbVar != null && rjbVar.O1) {
                rjbVar.N1 = false;
                rjbVar.A(false, false);
                return false;
            }
            if (this.R1) {
                qd9 qd9Var = this.P0;
                if (qd9Var.s0) {
                    qd9Var.s0 = false;
                    qd9Var.w0 = SystemClock.elapsedRealtime();
                    qd9Var.v0 = true;
                    ((bjb) qd9Var.a).e(false);
                    qd9Var.K.c(false);
                    qd9Var.L.c(false);
                    qd9Var.M.c(false);
                    qd9Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !rjbVar.p()) {
                xib xibVar = this.e1;
                if (xibVar.N) {
                    xibVar.d(false, true);
                    return false;
                }
                rx4 rx4Var = this.N0;
                if (rx4Var != null) {
                    t7 t7Var = rx4Var.H;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (rx4Var.w.c()) {
                        am.w1(searchField);
                        return false;
                    }
                    rx4Var.y.F(t7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (fjbVar3 = this.w1) == null || !fjbVar3.r0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    pjb pjbVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = pjbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((jn2) obj).n != null) {
                                pjbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((kgbVar2 = this.L1) == null || (!kgbVar2.n && !kgbVar2.u)) && !this.v0)) {
                        if (kgbVar2 != null && kgbVar2.g && ((fjbVar2 = this.w1) == null || !fjbVar2.l0())) {
                            kgb kgbVar5 = this.L1;
                            if (!kgbVar5.j) {
                            }
                        }
                        fjb fjbVar4 = this.w1;
                        if (fjbVar4 == null || !fjbVar4.r0()) {
                            if (this.w0 == 0 && (((this.M1 && !pjbVar.i() && (((fjbVar = this.w1) == null || !fjbVar.l0()) && ((kgbVar4 = this.L1) == null || kgbVar4.Z0 == null))) || !this.c1.h) && (((kgbVar3 = this.L1) == null || !kgbVar3.g || (!kgbVar3.n && !kgbVar3.u)) && !this.v0 && (kgbVar3 == null || !kgbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            e83 e83Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e83Var, this.b);
                            String M0 = jh6.M0(2131751364, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            ceVar.U = jh6.M0(2131746936, null);
                            kgb kgbVar6 = this.L1;
                            if (kgbVar6 != null && !kgbVar6.g && !kgbVar6.o) {
                                alertDialog$Builder.h(jh6.M0(kgbVar6.c ? 2131744226 : 2131744058, null), new pib(this, (byte) 9));
                            }
                            kgb kgbVar7 = this.L1;
                            alertDialog$Builder.j(jh6.M0((kgbVar7 == null || !kgbVar7.c || kgbVar7.g) ? 2131751365 : 2131744259, null), new pib(this, (byte) 10));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            ceVar.show();
                            View d = ceVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = jwb.q7;
                                hxb.X((TextView) d, i2, e83Var);
                                pg0 Y = jwb.Y(vo2.o(jwb.w0(i2, e83Var), 51), 6, 6);
                                dxb g = hxb.g(i2, 51);
                                d.setBackground(Y);
                                hxb.j(d, Y, null, g, e83Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (kgbVar = this.L1) == null || kgbVar.b0) {
                        p(true);
                        return true;
                    }
                    X();
                    J(1, true);
                    return false;
                }
            }
        }
        return false;
    }

    public final void M(int i, int i2) {
        long j;
        int i3;
        qd9 qd9Var = this.P0;
        if (i == 0) {
            u(false);
            qd9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        rjb rjbVar = this.d1;
        pgb pgbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            pgbVar.setVisibility(i2 == 1 ? 0 : 8);
            rjbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        roc rocVar = this.b1;
        qjb qjbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            pgbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            qjbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            rdc rdcVar = this.q1;
            rdcVar.setAlpha(0.0f);
            rdcVar.setVisibility(8);
            rocVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        lg8 lg8Var = this.D1;
        if (i2 == 1) {
            kgb kgbVar = this.L1;
            if (kgbVar == null || !kgbVar.n) {
                t();
                G();
            }
            if (lg8Var != null) {
                lg8Var.setAllowTouch(false);
            }
            qjbVar.x(2, false);
            qjbVar.x(3, false);
            qjbVar.x(4, false);
            qjbVar.x(5, false);
            qjbVar.x(7, false);
            kgb kgbVar2 = this.L1;
            j = 0;
            rocVar.setVisibility((kgbVar2 == null || kgbVar2.h0 < 30000) ? 8 : 0);
            pgbVar.setAlpha(1.0f);
            pgbVar.setTranslationY(0.0f);
            kgb kgbVar3 = this.L1;
            rjbVar.setVisibility((kgbVar3 == null || kgbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            et3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            kf3 kf3Var = C.h;
            if (kf3Var != null) {
                am.r(kf3Var);
            }
            kf3 kf3Var2 = new kf3(C, (byte) 18);
            C.h = kf3Var2;
            am.g3(kf3Var2, 3500L);
            qd9Var.h();
        }
        this.W1 = false;
        if (lg8Var != null) {
            lg8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (rjbVar != null) {
            rjbVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            rx6.d0(i4).D(0);
            rx6.d0(i4).Y0(false, true, false, 0);
            rx6.d0(i4).Y0(false, true, false, 2);
            meb O1 = li7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            li7.s1(i4).O1().T();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x048a  */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i, int i2) {
        pjb pjbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        kgb kgbVar;
        boolean z;
        String str2;
        gu8 gu8Var;
        rjb rjbVar;
        boolean z2;
        kgb kgbVar2;
        ca9 ca9Var;
        CharSequence charSequence2;
        boolean z3;
        kgb kgbVar3;
        ty n;
        kgb kgbVar4;
        smc textureView;
        kgb kgbVar5;
        pjb pjbVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            qd9 qd9Var = this.P0;
            qd9Var.setVisibility(0);
            if (qd9Var != null) {
                qd9Var.g(false);
            }
            this.R0.setVisibility(0);
            ocd ocdVar = this.W0;
            ocdVar.setVisibility(0);
            ocdVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            kgb kgbVar6 = this.L1;
            if (kgbVar6 != null) {
                kgbVar6.i(false);
                this.L1 = null;
            }
            if (pjbVar2 != null) {
                pjbVar2.b();
                qd9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new jib(this, (byte) 11));
            et3 et3Var = this.O0;
            if (et3Var != null) {
                et3Var.setVisibility(8);
            }
            this.X0.f(true);
            xl5 xl5Var = this.m1;
            if (xl5Var != null) {
                xl5Var.f(true);
            }
        }
        t0c t0cVar = this.a1;
        pgb pgbVar = this.m0;
        ca9 ca9Var2 = this.h1;
        bu8 bu8Var = this.c1;
        qjb qjbVar = this.Y0;
        rjb rjbVar2 = this.d1;
        kua kuaVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            kgb kgbVar7 = i2 == 1 ? this.L1 : null;
            os3 os3Var = this.f1;
            os3Var.setEntry(kgbVar7);
            int i5 = this.P1;
            pjbVar = pjbVar2;
            k91 k91Var = this.k1;
            if (i5 == 1) {
                ca9Var2.setVisibility(0);
                kgb kgbVar8 = this.L1;
                f0(kgbVar8 != null && kgbVar8.Y, false);
                k91Var.setVisibility(0);
                qjbVar.x(-9982, false);
                ((dn8) k91Var.c).a(qjbVar.j(), false);
                kuaVar.setRightPadding(am.M(144.0f));
                r8 = 0;
            } else {
                kgb kgbVar9 = this.L1;
                if (kgbVar9 == null || TextUtils.isEmpty(kgbVar9.y)) {
                    r8 = 0;
                    kuaVar.setRightPadding(am.M(48.0f));
                } else {
                    ca9Var2.setVisibility(8);
                    r8 = 0;
                    k91Var.setVisibility(0);
                    ((dn8) k91Var.c).a(true, false);
                    kuaVar.setRightPadding(am.M(48.0f));
                }
            }
            os3Var.setVisibility(r8);
            kgb kgbVar10 = this.L1;
            if (kgbVar10 == null || !kgbVar10.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            bu8Var.setVisibility(r8);
            qjbVar.setVisibility(r8);
            kgb kgbVar11 = this.L1;
            rjbVar2.setVisibility(((kgbVar11 == null || kgbVar11.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            kgb kgbVar12 = this.L1;
            layoutParams.bottomMargin = am.M(((kgbVar12 == null || kgbVar12.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            pgbVar.setVisibility(0);
            pgbVar.clearFocus();
            kgb kgbVar13 = this.L1;
            rjbVar2.B(kgbVar13 == null ? 86400 : kgbVar13.I0, false);
            rjbVar2.setPeriodVisible(!li7.s1(i4).N3() && ((kgbVar = this.L1) == null || !kgbVar.g));
            kgb kgbVar14 = this.L1;
            rjbVar2.setHasRoundVideo((kgbVar14 == null || kgbVar14.o0 == null) ? false : true);
            if (rjbVar2 == null) {
                i3 = i4;
                charSequence = "";
            } else {
                kgb kgbVar15 = this.L1;
                if (kgbVar15 == null || !kgbVar15.n) {
                    i3 = i4;
                    charSequence = "";
                    rjbVar2.v(null, null);
                } else {
                    TLRPC.Peer peer = kgbVar15.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = rjc.r(li7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        kgb kgbVar16 = this.L1;
                        append = new SpannableStringBuilder(ca7.j6()).append((CharSequence) " ").append((CharSequence) r);
                        kgbVar16.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = li7.s1(i4).M0(Long.valueOf(-fi3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        kgb kgbVar17 = this.L1;
                        append = new SpannableStringBuilder(ca7.j6()).append((CharSequence) " ").append(charSequence3);
                        kgbVar17.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(jh6.M0(2131744311, null));
                        i3 = i4;
                        spannableString.setSpan(new w87((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    rjbVar2.v(append, str);
                }
            }
            kgb kgbVar18 = this.L1;
            boolean z4 = (kgbVar18 != null && kgbVar18.v() && this.L1.t()) ? false : true;
            boolean z5 = t0cVar.k0;
            t0cVar.k0 = z4;
            t0cVar.j0.f(z4, true);
            t0cVar.invalidate();
        } else {
            pjbVar = pjbVar2;
            i3 = i4;
            charSequence = "";
        }
        l61 l61Var = this.v1;
        t0c t0cVar2 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            kuaVar.setVisibility(0);
            t0cVar2.setVisibility(0);
            kgb kgbVar19 = this.L1;
            if (kgbVar19 == null || !kgbVar19.b0) {
                str2 = null;
            } else {
                str2 = null;
                kuaVar.l(jh6.M0(2131746013, null), false);
            }
            pgbVar.setVisibility(0);
            l61Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            kuaVar.l(jh6.M0(2131746013, str2), z);
        }
        xib xibVar = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            kgb kgbVar20 = this.L1;
            boolean z6 = (kgbVar20 == null || kgbVar20.J0 == 0) ? false : true;
            boolean z7 = kgbVar20 != null && kgbVar20.g;
            String M02 = jh6.M0(z7 ? 2131751313 : z6 ? 2131743378 : 2131747912, null);
            boolean z8 = !z6;
            boolean z9 = z7;
            if (TextUtils.equals(M02, bu8Var.d) && z8 == bu8Var.e) {
                ca9Var = ca9Var2;
            } else {
                bu8Var.removeView(bu8Var.c);
                ca9Var = ca9Var2;
                Context context = bu8Var.getContext();
                bu8Var.d = M02;
                bu8Var.e = z8;
                au8 au8Var = new au8(bu8Var, context, M02, z8);
                bu8Var.c = au8Var;
                au8Var.setContentDescription(M02);
                bu8Var.addView(bu8Var.c, b1f.c(-2.0f, -2));
                bu8Var.e();
            }
            t0cVar2.setVisibility(8);
            l61Var.setVisibility(8);
            if (!this.i2) {
                kgb kgbVar21 = this.L1;
                if (kgbVar21 == null || !kgbVar21.u) {
                    qjbVar.set(kgbVar21);
                } else {
                    qjbVar.l(kgbVar21);
                }
            }
            this.i2 = false;
            rjbVar2.f.getEditText().setOnPremiumMenuLockClickListener(li7.s1(i3).m5() ? null : new jib(this, (byte) 12));
            xibVar.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                xibVar.d(false, false);
                xibVar.c = arrayList;
                xibVar.d = arrayList2;
                xibVar.e = arrayList3;
                xibVar.x = new ysb(Integer.toString(arrayList.size()), 20.0f, am.q1("fonts/num.otf"));
                xibVar.L = new ysb(jh6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                xibVar.b.h3.O(false);
                xibVar.setSelected(this.I1.indexOf(this.L1));
            }
            t0cVar.setMaxCount((z6 || z9 || this.I1 != null || ((kgbVar5 = this.L1) != null && (kgbVar5.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                kgb kgbVar22 = this.L1;
                if (kgbVar22 == null || !(kgbVar22.c || kgbVar22.g || this.v0)) {
                    rjbVar2.W = true;
                    charSequence2 = charSequence;
                    rjbVar2.f.setText(charSequence2);
                    kgb kgbVar23 = this.L1;
                    bu8Var.d(4, kgbVar23 != null || ((!kgbVar23.u || kgbVar23.K) && !kgbVar23.v()));
                    boolean z10 = o21.a;
                    bu8Var.d(3, false);
                    if (!this.O1 && !rjbVar2.o()) {
                        meb O1 = li7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((kgbVar4 = this.L1) != null && (kgbVar4.g || kgbVar4.J0 != 0))) {
                            z3 = true;
                            bu8Var.setShareEnabled(z3);
                            kgb kgbVar24 = this.L1;
                            ca9Var.setImageResource((kgbVar24 == null && kgbVar24.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            z = false;
                            qjbVar.setVisibility(0);
                            t0cVar.setVisibility(0);
                            kuaVar.setVisibility(0);
                            kuaVar.setTranslationX(0.0f);
                            kgbVar3 = this.L1;
                            if (kgbVar3 != null) {
                                if (kgbVar3.J0 != 0) {
                                    kuaVar.l(charSequence2, false);
                                } else if (kgbVar3.g) {
                                    kuaVar.l(jh6.M0(2131746012, null), false);
                                } else if (kgbVar3.u) {
                                    kuaVar.l(jh6.M0(2131746010, null), false);
                                } else if (kgbVar3.n) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    int i7 = i3;
                                    od0 od0Var = new od0(32.0f, i7, kuaVar);
                                    kuaVar.setTranslationX(-am.M(6.0f));
                                    SpannableString spannableString2 = new SpannableString("a");
                                    spannableString2.setSpan(od0Var, 0, 1, 33);
                                    if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                        TLRPC.User X1 = li7.s1(i7).X1(Long.valueOf(this.L1.q.user_id));
                                        od0Var.e(X1);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append((CharSequence) rjc.r(X1));
                                        gu8Var = qjbVar;
                                        rjbVar = rjbVar2;
                                    } else {
                                        gu8Var = qjbVar;
                                        rjbVar = rjbVar2;
                                        TLRPC.Chat M03 = li7.s1(i7).M0(Long.valueOf(-fi3.n(this.L1.q)));
                                        od0Var.b(M03);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                    }
                                    z = false;
                                    kuaVar.l(spannableStringBuilder, false);
                                    z2 = true;
                                } else {
                                    z = false;
                                }
                                gu8Var = qjbVar;
                                rjbVar = rjbVar2;
                                z2 = true;
                            }
                            gu8Var = qjbVar;
                            rjbVar = rjbVar2;
                            kuaVar.l(jh6.M0(2131746011, null), z);
                            z2 = true;
                        }
                    }
                    z3 = false;
                    bu8Var.setShareEnabled(z3);
                    kgb kgbVar242 = this.L1;
                    ca9Var.setImageResource((kgbVar242 == null && kgbVar242.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    z = false;
                    qjbVar.setVisibility(0);
                    t0cVar.setVisibility(0);
                    kuaVar.setVisibility(0);
                    kuaVar.setTranslationX(0.0f);
                    kgbVar3 = this.L1;
                    if (kgbVar3 != null) {
                    }
                    gu8Var = qjbVar;
                    rjbVar = rjbVar2;
                    kuaVar.l(jh6.M0(2131746011, null), z);
                    z2 = true;
                } else {
                    if (kgbVar22.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    kgb kgbVar25 = this.L1;
                    if (kgbVar25.K && kgbVar25.a1 != null && (textureView = qjbVar.getTextureView()) != null) {
                        textureView.setDelegate(new pib(this, (byte) 2));
                    }
                    rjbVar2.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            kgb kgbVar232 = this.L1;
            bu8Var.d(4, kgbVar232 != null || ((!kgbVar232.u || kgbVar232.K) && !kgbVar232.v()));
            boolean z102 = o21.a;
            bu8Var.d(3, false);
            if (!this.O1) {
                meb O12 = li7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z3 = true;
                bu8Var.setShareEnabled(z3);
                kgb kgbVar2422 = this.L1;
                ca9Var.setImageResource((kgbVar2422 == null && kgbVar2422.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                z = false;
                qjbVar.setVisibility(0);
                t0cVar.setVisibility(0);
                kuaVar.setVisibility(0);
                kuaVar.setTranslationX(0.0f);
                kgbVar3 = this.L1;
                if (kgbVar3 != null) {
                }
                gu8Var = qjbVar;
                rjbVar = rjbVar2;
                kuaVar.l(jh6.M0(2131746011, null), z);
                z2 = true;
            }
            z3 = false;
            bu8Var.setShareEnabled(z3);
            kgb kgbVar24222 = this.L1;
            ca9Var.setImageResource((kgbVar24222 == null && kgbVar24222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            z = false;
            qjbVar.setVisibility(0);
            t0cVar.setVisibility(0);
            kuaVar.setVisibility(0);
            kuaVar.setTranslationX(0.0f);
            kgbVar3 = this.L1;
            if (kgbVar3 != null) {
            }
            gu8Var = qjbVar;
            rjbVar = rjbVar2;
            kuaVar.l(jh6.M0(2131746011, null), z);
            z2 = true;
        } else {
            gu8Var = qjbVar;
            rjbVar = rjbVar2;
            z2 = true;
        }
        if (i == z2) {
            rjbVar.z();
            this.l1.f(z2);
            if (xibVar.N) {
                xibVar.d(z, z2);
            }
        }
        if (i2 == 2 && (kgbVar2 = this.L1) != null) {
            long j = kgbVar2.e0;
            if (j < 0) {
                kgbVar2.e0 = 0L;
                j = 0;
            }
            this.N1 = j;
            long duration = gu8Var.getDuration() < 100 ? this.L1.h0 : gu8Var.getDuration();
            kgb kgbVar26 = this.L1;
            if (kgbVar26.h0 <= 0) {
                kgbVar26.h0 = duration;
            }
            File file = kgbVar26.Z0;
            if (file == null) {
                file = kgbVar26.L;
            }
            String absolutePath = file.getAbsolutePath();
            kgb kgbVar27 = this.L1;
            this.u1.o(false, absolutePath, kgbVar27.h0, kgbVar27.P);
            kgb kgbVar28 = this.L1;
            float f = duration;
            long j2 = (long) (kgbVar28.Z * f);
            long j3 = (long) (kgbVar28.a0 * f);
            t0cVar2.a1 = j2;
            t0cVar2.b1 = j3;
            o0c o0cVar = t0cVar2.h;
            if (o0cVar != null) {
                o0cVar.a(true);
            }
            p7b p7bVar = new p7b(this, (byte) 3);
            t0cVar2.setDelegate(new fu8(p7bVar, (byte) 19));
            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
            t0cVar2.setVideoLeft(max);
            t0cVar2.setVideoRight(0.04f + max);
            p7bVar.a(Boolean.TRUE, Float.valueOf(max));
        }
        lg8 lg8Var = this.D1;
        if (lg8Var != null) {
            lg8Var.setAllowTouch(false);
        }
        xl5 xl5Var2 = this.n1;
        if (xl5Var2 != null) {
            xl5Var2.f(true);
        }
        e41.e();
        if (rjbVar != null) {
            rjb rjbVar3 = rjbVar;
            uc1 uc1Var = rjbVar3.f;
            uc1Var.l();
            uc1Var.m(true);
            rjbVar3.e0 = true;
        }
        if (gu8Var != null) {
            gu8Var.x(8, i2 != 1);
        }
        fjb fjbVar = this.w1;
        if (fjbVar != null) {
            fjbVar.setCoverPreview(i2 != 1);
        }
        xl5 xl5Var3 = this.o1;
        if (xl5Var3 != null) {
            xl5Var3.f(true);
        }
        pjbVar.setPreview(i2 == 1 && pjbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            ojb ojbVar = this.i0;
            ojbVar.setAlpha(1.0f);
            ojbVar.setTranslationX(0.0f);
            ojbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        jib jibVar = this.y2;
        if (jibVar != null) {
            jibVar.run();
            this.y2 = null;
        } else {
            P();
        }
        kgb kgbVar = this.L1;
        if (kgbVar != null) {
            if (kgbVar.n) {
                t();
                G();
                r();
            } else if (kgbVar.u) {
                if (kgbVar.K) {
                    this.Y0.t(kgbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        hi9 hi9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new jib(this, (byte) 8);
            }
        }
        rjb rjbVar = this.d1;
        if (rjbVar != null) {
            rjbVar.f.v();
        }
        qd9 qd9Var = this.P0;
        if (qd9Var != null) {
            qd9Var.h();
        }
        byte b = 1;
        cu8 cu8Var = this.p1;
        if (cu8Var != null) {
            meb O1 = li7.s1(cu8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(djc.h(O1.a).n);
            cu8Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            cu8Var.c.invalidate();
        }
        fjb fjbVar = this.w1;
        if (fjbVar != null && (hi9Var = fjbVar.o0.d) != null) {
            hi9Var.postRunnable(hi9Var.x);
        }
        qjb qjbVar = this.Y0;
        if (qjbVar != null) {
            qjbVar.x(0, false);
        }
        jt3 jt3Var = li7.s1(this.c).O1().w;
        if (jt3Var.c || jt3Var.d) {
            return;
        }
        jt3Var.d = true;
        ft3 ft3Var = new ft3(jt3Var, b);
        zk7 a0 = zk7.a0(jt3Var.a);
        a0.a.b(new pf7((Object) a0, z, (Object) ft3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        fjb fjbVar;
        mjb mjbVar;
        njb njbVar;
        fjb fjbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (fjbVar2 = this.w1) != null) {
            fjbVar2.setVisibility(8);
        }
        if (i == -1) {
            this.d1.setVisibility(8);
            this.h1.setVisibility(i2 == 2 ? 0 : 8);
            this.k1.setVisibility(i2 == 2 ? 0 : 8);
            this.f1.setVisibility(i2 == 2 ? 0 : 8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(i2 == 2 ? 0 : 8);
            }
            this.a1.setVisibility(i2 == 2 ? 0 : 8);
            this.q0.setVisibility(8);
        }
        boolean z = true;
        this.Y0.setAllowCropping(i2 == -1);
        if ((i2 == 0 || i == 0) && (fjbVar = this.w1) != null) {
            fjbVar.D0.setLayerType(0, null);
        }
        lg8 lg8Var = this.D1;
        if (lg8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            lg8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            mjb mjbVar2 = this.s1;
            if (mjbVar2 != null) {
                mjbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (mjbVar = this.s1) != null) {
            mjbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            mjb mjbVar3 = this.s1;
            mjbVar3.y = null;
            p53 p53Var = mjbVar3.f;
            p53Var.M = null;
            p53Var.d = null;
            p53Var.K = false;
            mjbVar3.d.setVisibility(8);
            mjbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            njb njbVar2 = this.t1;
            if (njbVar2 != null) {
                njbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (njbVar = this.t1) == null) {
            return;
        }
        njbVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        njb njbVar3 = this.t1;
        njbVar3.b = null;
        p53 p53Var2 = njbVar3.h;
        p53Var2.M = null;
        p53Var2.d = null;
        p53Var2.K = false;
        njbVar3.e.setVisibility(8);
        njbVar3.setVisibility(8);
    }

    public final void R(vjb vjbVar) {
        ty n;
        akb akbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (li7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (akbVar = this.n) != null && akbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            am.v3(windowManager, akbVar, layoutParams);
            windowManager.addView(akbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = li7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (vjbVar != null) {
            this.G = vjbVar;
            this.K = vjbVar.a;
            rectF.set(vjbVar.c);
            this.H = vjbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = am.M(100.0f);
            Point point = am.q;
            rectF.set(0.0f, M, point.x, am.M(100.0f) + point.y);
            this.H = am.M(8.0f);
        }
        tjb tjbVar = this.r;
        tjbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        tjbVar.setTranslationX(0.0f);
        tjbVar.setTranslationY(0.0f);
        tjbVar.b(0.0f);
        tjbVar.setScaleX(1.0f);
        tjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        am.h2(this.b);
        e(1.0f, true, new jib(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(ujb ujbVar, kgb kgbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (li7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            am.v3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = kgbVar;
        this.P1 = kgbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (ujbVar != null) {
            this.G = ujbVar;
            this.K = ujbVar.a;
            rectF.set(ujbVar.c);
            this.H = ujbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = am.M(100.0f);
            Point point = am.q;
            rectF.set(0.0f, M, point.x, am.M(100.0f) + point.y);
            this.H = am.M(8.0f);
        }
        tjb tjbVar = this.r;
        tjbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        tjbVar.setTranslationX(0.0f);
        tjbVar.setTranslationY(0.0f);
        tjbVar.b(0.0f);
        tjbVar.setScaleX(1.0f);
        tjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        am.h2(this.b);
        kgb kgbVar2 = this.L1;
        if (kgbVar2 != null) {
            this.d1.setText(kgbVar2.C0);
        }
        K(new jib(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        byte b = 1;
        qjb qjbVar = this.Y0;
        if (qjbVar != null) {
            qjbVar.x(4, true);
        }
        rjb rjbVar = this.d1;
        if (rjbVar != null) {
            rjbVar.z();
        }
        os8 os8Var = new os8((e) new hjb(this, (byte) 1), 14, false);
        os8Var.setOnDismissListener(new uib(this, b));
        os8Var.show();
    }

    public final void U(ujb ujbVar, kgb kgbVar) {
        ty n;
        akb akbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (li7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (akbVar = this.n) != null && akbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            am.v3(windowManager, akbVar, layoutParams);
            windowManager.addView(akbVar, layoutParams);
            g0();
        }
        this.L1 = kgbVar;
        gib.a(i, kgbVar);
        kgb kgbVar2 = this.L1;
        int i2 = (kgbVar2 == null || !kgbVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = kgbVar2 != null && kgbVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = li7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (ujbVar != null) {
            this.G = ujbVar;
            this.K = ujbVar.a;
            rectF.set(ujbVar.c);
            this.H = ujbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = am.M(100.0f);
            Point point = am.q;
            rectF.set(0.0f, M, point.x, am.M(100.0f) + point.y);
            this.H = am.M(8.0f);
        }
        tjb tjbVar = this.r;
        tjbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        tjbVar.setTranslationX(0.0f);
        tjbVar.setTranslationY(0.0f);
        tjbVar.b(0.0f);
        tjbVar.setScaleX(1.0f);
        tjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        am.h2(this.b);
        kgb kgbVar3 = this.L1;
        if (kgbVar3 != null) {
            this.d1.setText(kgbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new jib(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        ji9 ji9Var = this.x1;
        if (ji9Var != null) {
            ji9Var.bringToFront();
        }
        View view = this.y1;
        if (view != null) {
            view.bringToFront();
        }
        View view2 = this.z1;
        if (view2 != null) {
            view2.bringToFront();
        }
        View view3 = this.A1;
        if (view3 != null) {
            view3.bringToFront();
        }
        View view4 = this.B1;
        if (view4 != null) {
            view4.bringToFront();
        }
        rdc rdcVar = this.q1;
        if (rdcVar != null) {
            rdcVar.bringToFront();
        }
        lg8 lg8Var = this.D1;
        if (lg8Var != null) {
            lg8Var.bringToFront();
        }
        dg8 dg8Var = this.F1;
        if (dg8Var != null) {
            dg8Var.bringToFront();
        }
        fg8 fg8Var = this.G1;
        if (fg8Var != null) {
            fg8Var.bringToFront();
        }
        cu8 cu8Var = this.p1;
        if (cu8Var != null) {
            cu8Var.bringToFront();
        }
        hd1 hd1Var = this.r1;
        if (hd1Var != null) {
            hd1Var.bringToFront();
        }
    }

    public final void W(kgb kgbVar, boolean z) {
        kgb kgbVar2;
        boolean z2;
        if (kgbVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? kgbVar.O0 : kgbVar.N0;
        if (file != null) {
            file.delete();
        }
        View view = this.B0.i() ? this.B0 : this.Y0;
        float f = z ? 0.33333334f : 1.0f;
        int width = (int) (view.getWidth() * f);
        Bitmap createBitmap = Bitmap.createBitmap(width, (int) (view.getHeight() * f), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        canvas.save();
        canvas.scale(f, f);
        am.n0 = true;
        view.draw(canvas);
        am.n0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        smc textureView = this.Y0.getTextureView();
        if (kgbVar.K && !kgbVar.u && textureView != null) {
            Bitmap bitmap = textureView.getBitmap();
            Matrix transform = textureView.getTransform(null);
            if (transform != null) {
                Matrix matrix = new Matrix(transform);
                matrix.postScale(f, f);
                transform = matrix;
            }
            canvas.drawBitmap(bitmap, transform, paint);
            bitmap.recycle();
        }
        File file2 = kgbVar.Q0;
        if (file2 != null) {
            try {
                Bitmap decodeFile = BitmapFactory.decodeFile(file2.getPath());
                canvas.save();
                float width2 = width / decodeFile.getWidth();
                canvas.scale(width2, width2);
                canvas.drawBitmap(decodeFile, 0.0f, 0.0f, paint);
                canvas.restore();
                decodeFile.recycle();
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        File file3 = kgbVar.P0;
        if (file3 != null) {
            try {
                Bitmap decodeFile2 = BitmapFactory.decodeFile(file3.getPath());
                canvas.save();
                float width3 = width / decodeFile2.getWidth();
                canvas.scale(width3, width3);
                canvas.drawBitmap(decodeFile2, 0.0f, 0.0f, paint);
                canvas.restore();
                decodeFile2.recycle();
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
        }
        fjb fjbVar = this.w1;
        if (fjbVar != null && fjbVar.r0 != null) {
            canvas.save();
            canvas.scale(f, f);
            fjb fjbVar2 = this.w1;
            fjbVar2.i0 = true;
            g48 g48Var = fjbVar2.r0;
            g48Var.a = true;
            g48Var.draw(canvas);
            fjb fjbVar3 = this.w1;
            fjbVar3.r0.a = false;
            fjbVar3.i0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = kgb.w(this.c, "jpg");
        if (z) {
            kgbVar2 = kgbVar;
            z2 = z;
            Utilities.g.b(new ig7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) kgbVar2, (byte) 22));
        } else {
            kgbVar2 = kgbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                lf4.g(e3, true);
            }
        }
        if (!z2) {
            kgbVar2.N0 = w;
        }
        kgbVar2.b1 = createScaledBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    public final void X() {
        ty n;
        ?? r16;
        eib eibVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (eibVar != null) {
            eibVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        gy0 gy0Var = gy0.E;
        if (z) {
            os3 os3Var = this.f1;
            os3Var.getClass();
            os3Var.c(jh6.N0("VideoConvertFail"));
            gy0Var.a();
            au8 au8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            am.D3(i, au8Var, null);
            return;
        }
        rjb rjbVar = this.d1;
        if (rjbVar != null && rjbVar.o()) {
            gy0Var.a();
            io ioVar = rjbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            am.D3(i2, ioVar, null);
            rjbVar.e();
            return;
        }
        kgb kgbVar = this.L1;
        int i3 = this.c;
        byte b = 0;
        if ((kgbVar == null || (!kgbVar.g && kgbVar.J0 == 0)) && (n = li7.s1(i3).g0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = li7.s1(i3).m5();
        e83 e83Var = this.a;
        boolean z2 = true;
        if (rjbVar != null && !this.L1.D0) {
            CharSequence text = rjbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((cvb[]) spannable.getSpans(0, text.length(), cvb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new m41(this.n, e83Var).Q(R.raw.voip_invite, 36, am.Q2(jh6.M0(2131744154, null), jwb.Xc, 0, new vib(this, (byte) 1), e83Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    am.D3(i4, rjbVar, null);
                    return;
                }
            }
        }
        kgb kgbVar2 = this.L1;
        if (kgbVar2.g || kgbVar2.J0 != 0) {
            kgbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            kgbVar2.v0 = li7.s1(i3).j1(this.O);
        }
        qjb qjbVar = this.Y0;
        qjbVar.x(3, true);
        eib eibVar2 = new eib(this.b, this.L1.I0, e83Var);
        eibVar2.M0(this.L1.E0);
        eibVar2.L0(this.L1.v0);
        eibVar2.v1 = this.N;
        eibVar2.K1 = new kib(this, (byte) 15);
        eibVar2.z0(!this.B0.i());
        ArrayList arrayList = this.J1;
        eibVar2.I0(arrayList == null ? this.L1.r() : arrayList.size());
        eibVar2.G0(false);
        CharSequence text2 = rjbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (ngc ngcVar : (ngc[]) ((Spanned) text2).getSpans(0, text2.length(), ngc.class)) {
                if (ngcVar != null) {
                    try {
                        TLRPC.User X1 = li7.s1(i3).X1(Long.valueOf(Long.parseLong(ngcVar.getURL())));
                        if (X1 != null && !rjc.D(X1) && rjc.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(rjc.p(X1));
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (text2 != null) {
            int i5 = 0;
            int i6 = -1;
            while (i5 < text2.length()) {
                char charAt = text2.charAt(i5);
                boolean z3 = z2;
                if (charAt == '@') {
                    i6 = i5 + 1;
                } else if (charAt == ' ') {
                    if (i6 != -1) {
                        String charSequence = text2.subSequence(i6, i5).toString();
                        TLObject c2 = li7.s1(i3).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !rjc.D(user) && user.id != 777000 && !rjc.B(user) && !arrayList2.contains(charSequence)) {
                                arrayList2.add(charSequence);
                            }
                        }
                    }
                    i6 = -1;
                }
                i5++;
                z2 = z3;
            }
            boolean z4 = z2;
            r16 = z4;
            if (i6 != -1) {
                String charSequence2 = text2.subSequence(i6, text2.length()).toString();
                TLObject c22 = li7.s1(i3).c2(charSequence2);
                r16 = z4;
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    r16 = z4;
                    if (!user2.bot) {
                        r16 = z4;
                        if (!rjc.D(user2)) {
                            r16 = z4;
                            if (user2.id != 777000) {
                                r16 = z4;
                                if (!rjc.B(user2)) {
                                    r16 = z4;
                                    if (!arrayList2.contains(charSequence2)) {
                                        arrayList2.add(charSequence2);
                                        r16 = z4;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            r16 = 1;
        }
        eibVar2.I1 = arrayList2;
        eibVar2.M1 = new kib(this, (byte) 16);
        eibVar2.N1 = new kib(this, (byte) 17);
        eibVar2.J1 = new pib(this, (byte) 11);
        this.r0 = eibVar2;
        kgb kgbVar3 = this.L1;
        if (kgbVar3.K) {
            if (qjbVar != null && !kgbVar3.f0 && this.g0 != 2) {
                kgbVar3.e0 = qjbVar.getCurrentPosition();
                kib kibVar = new kib(this, (byte) 18);
                ji9 ji9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = qjbVar;
                viewArr[r16] = ji9Var;
                viewArr[2] = view;
                qjbVar.g(kibVar, viewArr);
            }
            eib eibVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            jib jibVar = new jib(this, (byte) 27);
            if (bitmap != null) {
                eibVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            eibVar3.R1 = bitmapDrawable;
            eibVar3.S1 = jibVar;
            rs1 rs1Var = eibVar3.h1;
            if (rs1Var != null) {
                for (View view2 : rs1Var.getViewPages()) {
                    if (view2 instanceof zhb) {
                        zhb zhbVar = (zhb) view2;
                        zhbVar.h(false);
                        zhbVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new uib(this, b));
        this.r0.show();
    }

    public final void Y(wjb wjbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (wjbVar != null) {
            this.G = wjbVar;
            this.K = wjbVar.a;
            rectF.set(wjbVar.c);
            this.H = wjbVar.b;
        } else {
            this.G = null;
            this.K = false;
            float M = am.M(100.0f);
            Point point = am.q;
            rectF.set(0.0f, M, point.x, am.M(100.0f) + point.y);
            this.H = am.M(8.0f);
        }
        boolean z = this.K;
        if (!z && z) {
            i = -14737633;
        }
        this.i0.setBackgroundColor(i);
    }

    public final boolean Z() {
        Activity activity = this.b;
        if (activity == null || activity.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, ru7.w1);
        return false;
    }

    public final void a0(boolean z) {
        if (!this.x2 || z) {
            byte b = 0;
            this.t2 = false;
            Activity activity = this.b;
            if (activity != null) {
                boolean z2 = activity.checkSelfPermission("android.permission.CAMERA") != 0;
                this.t2 = z2;
                if (z2) {
                    Drawable mutate = activity.getResources().getDrawable(R.drawable.story_camera).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    zo2 zo2Var = new zo2(new ColorDrawable(-14540254), mutate);
                    int M = am.M(64.0f);
                    int M2 = am.M(64.0f);
                    zo2Var.e = M;
                    zo2Var.f = M2;
                    this.B0.setCameraThumb(zo2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = jwb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, jwb.x0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder V2 = am.V2(jh6.M0(2131746966, null));
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.U = V2;
                        alertDialog$Builder.j(jh6.M0(2131746958, null), new pib(this, (byte) 5));
                        alertDialog$Builder.g(jh6.M0(2131751731, null), null);
                        ceVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, ru7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new jib(this, b));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = zx4.a().c;
        wib wibVar = this.A2;
        if (!arrayList.contains(wibVar)) {
            arrayList.add(wibVar);
        }
        int i = this.c;
        ru7.f(i).a(this, ru7.D5);
        ru7.f(i).a(this, ru7.e3);
    }

    public final void b0(Runnable runnable) {
        gjb gjbVar = this.C0;
        if (gjbVar == null || gjbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new j0b((Object) this, (Object) this.C0.getTextureView().getBitmap(), (Object) runnable, (byte) 25));
        } catch (Throwable unused) {
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.k2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.k2 = null;
        }
        this.l2 = false;
        tjb tjbVar = this.r;
        float f = tjbVar.a;
        float f2 = tjbVar.b;
        tjbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new nz1(this, f, f2, (byte) 7));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(r63.h);
        this.k2.addListener(new djb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new ejb(this, (byte) 1)).setListener(new mx((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(r63.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        et3 et3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            rx4 rx4Var = this.N0;
            byte b = 0;
            if (rx4Var == null) {
                if (z) {
                    s(false);
                }
                rx4Var = this.N0;
                if (rx4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (rx4Var.V) {
                this.r2 = new lib(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            zxa zxaVar = this.p2;
            if (zxaVar != null) {
                zxaVar.d();
                this.p2 = null;
            }
            rx4 rx4Var2 = this.N0;
            if (rx4Var2 == null) {
                if (z) {
                    s(false);
                }
                rx4Var2 = this.N0;
                if (rx4Var2 == null) {
                    return;
                }
            }
            rx4Var2.L = false;
            if (z && (et3Var = this.O0) != null) {
                et3Var.a(false);
            }
            tjb tjbVar = this.r;
            if (tjbVar != null) {
                tjbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            akb akbVar = this.n;
            float height = z ? 0.0f : (akbVar.getHeight() - this.N0.h()) + (am.n * 2.5f);
            akbVar.getHeight();
            rx4 rx4Var3 = this.N0;
            rx4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                zxa zxaVar2 = new zxa(rx4Var3, zxa.p, height);
                this.p2 = zxaVar2;
                zxaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new s32(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new qib(this, b));
                this.o2.addListener(new djb(this, b2));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(r63.h);
                this.o2.start();
                if (!this.T1) {
                    this.m2 = null;
                }
            }
            if (z || this.g0 != 0 || this.t2) {
                return;
            }
            q();
        }
    }

    public final void d0(boolean z) {
        WindowManager.LayoutParams layoutParams = this.h;
        if (z) {
            layoutParams.flags |= 128;
        } else {
            layoutParams.flags &= -129;
        }
        try {
            this.f.updateViewLayout(this.n, layoutParams);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // nu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ty n;
        if (i == ru7.D5) {
            qd9 qd9Var = this.P0;
            if (qd9Var == null || this.W1) {
                return;
            }
            qd9Var.h();
            return;
        }
        if (i == ru7.e3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = li7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
                    kgb kgbVar = this.L1;
                    if (kgbVar == null || kgbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                meb O1 = li7.s1(i3).O1();
                int A = A();
                ty n2 = O1.n();
                if (n2 != null) {
                    if (n2.a(O1.a, A)) {
                        kgb kgbVar2 = this.L1;
                        if (kgbVar2 != null) {
                            if (!kgbVar2.g) {
                            }
                        }
                    }
                }
                this.c1.setShareEnabled(z);
            }
            z = false;
            this.c1.setShareEnabled(z);
        }
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        tjb tjbVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            tjbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        ru7.e().k(ru7.l1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new qib(this, b));
        this.F.addListener(new vn4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(r63.h);
        } else if (f > 0.0f || tjbVar.a < am.M(20.0f)) {
            this.F.setDuration(300L);
            this.F.setInterpolator(new eb4((byte) 1));
        } else if (f >= 0.0f || !this.P) {
            this.F.setDuration(400L);
            this.F.setInterpolator(r63.h);
        } else {
            this.F.setDuration(200L);
            this.F.setInterpolator(r63.h);
            this.P = false;
        }
        this.F.start();
    }

    public final void e0(String str) {
        int i;
        w1c w1cVar = this.F0;
        w1cVar.clearAnimation();
        gjb gjbVar = this.C0;
        if ((gjbVar != null && gjbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(w1cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                w1cVar.setContentDescription(jh6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            w1cVar.setContentDescription(jh6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                w1cVar.setContentDescription(jh6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            w1cVar.setContentDescription(jh6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (w1cVar.n != i) {
            w1cVar.n = i;
            ValueAnimator valueAnimator = w1cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                w1cVar.r = null;
            }
            w1cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(w1cVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        en2 en2Var;
        if (z) {
            xl5 xl5Var = this.m1;
            if (xl5Var != null) {
                xl5Var.f(true);
            }
            xl5 xl5Var2 = this.n1;
            if (xl5Var2 != null) {
                xl5Var2.f(true);
            }
            xl5 xl5Var3 = this.l1;
            if (xl5Var3 != null) {
                xl5Var3.f(true);
            }
            xl5 xl5Var4 = this.X0;
            if (xl5Var4 != null) {
                xl5Var4.f(true);
            }
        }
        if (this.b2 == z && this.c2 == H()) {
            return;
        }
        AnimatorSet animatorSet = this.a2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.a2 = null;
        }
        this.b2 = z;
        this.c2 = H();
        if (z && (en2Var = this.J0) != null && en2Var.e) {
            en2Var.a(false, z2);
        }
        m0(z2);
        yib yibVar = this.R0;
        tl5 tl5Var = this.V0;
        tl5 tl5Var2 = this.U0;
        if (!z2) {
            tl5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            tl5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : am.M(16.0f));
            tl5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            tl5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : am.M(16.0f));
            yibVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            yibVar.setTranslationY((z || this.g0 != 0 || H()) ? am.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tl5Var2, (Property<tl5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(tl5Var2, (Property<tl5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : am.M(16.0f)), ObjectAnimator.ofFloat(tl5Var, (Property<tl5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(tl5Var, (Property<tl5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : am.M(16.0f)), ObjectAnimator.ofFloat(yibVar, (Property<yib, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(yibVar, (Property<yib, Float>) property2, (z || this.g0 != 0 || H()) ? am.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(r63.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        z99 z99Var = this.g1;
        if (z99Var == null) {
            z99 z99Var2 = new z99(R.raw.media_mute_unmute, am.M(28.0f), am.M(28.0f), true, null);
            this.g1 = z99Var2;
            z99Var2.G *= 1.5f;
            z99Var = z99Var2;
        }
        this.h1.setAnimation(z99Var);
        z99 z99Var3 = this.g1;
        if (!z2) {
            z99Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (z99Var3.b0 > 20) {
                z99Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
            return;
        }
        int i = z99Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        z99Var3.L(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        kgb kgbVar;
        Runnable runnable2;
        qjb qjbVar;
        ng8 ng8Var = this.C1;
        if (ng8Var == null || (kgbVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        kgbVar.j |= ng8Var.a();
        kgb kgbVar2 = this.L1;
        ng8 ng8Var2 = this.C1;
        File file = kgbVar2.Z0;
        if (file != null) {
            file.delete();
            kgbVar2.Z0 = null;
        }
        xt6 savedFilterState = ng8Var2.getSavedFilterState();
        kgbVar2.a1 = savedFilterState;
        if (kgbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = ng8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = kgbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, kgbVar2.k0 / 2.0f, kgbVar2.l0 / 2.0f);
                    matrix.postRotate(-kgbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    kgbVar2.n0.preScale(kgbVar2.k0 / createBitmap.getWidth(), kgbVar2.l0 / createBitmap.getHeight());
                    kgbVar2.k0 = createBitmap.getWidth();
                    kgbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = kgbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        kgbVar2.Z0.delete();
                    }
                    String k = kgb.k(kgbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    kgbVar2.Z0 = kgb.w(kgbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(kgbVar2.Z0));
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new nh7((Object) kgbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
                    }
                } else if (runnable != null) {
                    runnable.run();
                }
            } else if (runnable != null) {
                runnable.run();
            }
            runnable2 = runnable;
        }
        if (runnable2 == null) {
            kgb kgbVar3 = this.L1;
            if (kgbVar3.K || (qjbVar = this.Y0) == null) {
                return;
            }
            qjbVar.set(kgbVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new tp(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 == null || this.E1 == null) {
            return;
        }
        ojb ojbVar = this.i0;
        if (ojbVar.getMeasuredWidth() <= 0 || ojbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, ojbVar.getMeasuredWidth() / 2.0f, ojbVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(ojbVar.getMeasuredWidth() / ojbVar.getMeasuredHeight(), ojbVar.getMeasuredHeight() / ojbVar.getMeasuredWidth(), ojbVar.getMeasuredWidth() / 2.0f, ojbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / ojbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / ojbVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(ojbVar.getMeasuredWidth() / this.L1.i0, ojbVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(ty tyVar, boolean z) {
        if (this.B2) {
            return;
        }
        ijb ijbVar = new ijb(tyVar.b(), this.c, null, this.b, new hjb(this, (byte) 0));
        ijbVar.O1 = A();
        ijbVar.setOnDismissListener(new sx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        ijbVar.show();
    }

    public final void i() {
        fd8 fd8Var;
        if (this.K) {
            ojb ojbVar = this.i0;
            float left = ojbVar.getLeft();
            float top = ojbVar.getTop();
            float measuredWidth = ojbVar.getMeasuredWidth();
            float measuredHeight = ojbVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            tjb tjbVar = this.r;
            rectF.offset(tjbVar.getX(), tjbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            am.Y1(f, rectF2, rectF, rectF3);
            ojbVar.setAlpha(this.J);
            ojbVar.setTranslationX((rectF3.left - ojbVar.getLeft()) - tjbVar.getX());
            ojbVar.setTranslationY((rectF3.top - ojbVar.getTop()) - tjbVar.getY());
            wjb wjbVar = this.G;
            if (wjbVar != null && (fd8Var = wjbVar.f) != null) {
                fd8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            ojbVar.setScaleX(rectF3.width() / ojbVar.getMeasuredWidth());
            ojbVar.setScaleY(rectF3.height() / ojbVar.getMeasuredHeight());
            this.j0.setAlpha(this.J);
            this.l0.setAlpha(this.J);
            this.m0.setAlpha(this.J);
            if (this.g0 == 2) {
                this.v1.setAlpha(this.J);
            }
        }
    }

    public final void i0(boolean z, boolean z2) {
        if (this.e2 != z) {
            this.e2 = z;
            apc apcVar = this.K0;
            if (z2) {
                apcVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(r63.h).withEndAction(new lib(this, z, (byte) 2)).start();
                return;
            }
            apcVar.clearAnimation();
            this.K0.setAlpha(z ? 1.0f : 0.0f);
            if (z) {
                return;
            }
            this.K0.b(false, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x013e, code lost:
    
        if (r2.isRecycled() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x014b, code lost:
    
        r2.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0149, code lost:
    
        if (r2.isRecycled() != false) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        kgb kgbVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (kgbVar = this.L1) == null) {
            return;
        }
        kgbVar.f();
        this.L1.j |= this.w1.l0();
        kgb kgbVar2 = this.L1;
        ArrayList arrayList = kgbVar2.T0;
        if (arrayList == null) {
            kgbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        fjb fjbVar = this.w1;
        kgb kgbVar3 = this.L1;
        fjbVar.k0(kgbVar3.T0, false, false, false, false, kgbVar3);
        kgb kgbVar4 = this.L1;
        if (!kgbVar4.K) {
            kgbVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        kgb kgbVar5 = this.L1;
        boolean z = kgbVar5.K;
        boolean D = kgbVar5.D();
        this.L1.T0 = new ArrayList();
        fjb fjbVar2 = this.w1;
        kgb kgbVar6 = this.L1;
        Bitmap k0 = fjbVar2.k0(kgbVar6.T0, true, false, false, !z, kgbVar6);
        if (this.L1.T0.isEmpty()) {
            this.L1.T0 = null;
        }
        try {
            File file = this.L1.P0;
            if (file != null) {
                file.delete();
            }
        } catch (Exception unused) {
        }
        try {
            File file2 = this.L1.R0;
            if (file2 != null) {
                file2.delete();
            }
        } catch (Exception unused2) {
        }
        try {
            File file3 = this.L1.Q0;
            if (file3 != null) {
                file3.delete();
            }
        } catch (Exception unused3) {
        }
        kgb kgbVar7 = this.L1;
        kgbVar7.P0 = null;
        kgbVar7.R0 = null;
        kgbVar7.Q0 = null;
        int i = this.c;
        gf4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        kgb kgbVar8 = this.L1;
        kgbVar7.P0 = gf4.L(us5.W(k0, compressFormat, kgbVar8.i0, kgbVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        kgb kgbVar9 = this.L1;
        if (kgbVar9.u) {
            File file4 = kgbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                kgbVar9 = this.L1;
                kgbVar9.Y0 = null;
            }
            long j = kgbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = kgbVar9.x0;
                if (drawable == null) {
                    drawable = gu8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = kgb.w(i, "webp");
                    kgb kgbVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(kgbVar10.i0, kgbVar10.j0, Bitmap.Config.ARGB_8888);
                    kgb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            lf4.g(e2, true);
                        }
                    } catch (Throwable th) {
                        if (!createBitmap.isRecycled()) {
                            createBitmap.recycle();
                        }
                        throw th;
                    }
                }
            }
        }
        kgb kgbVar11 = this.L1;
        if (kgbVar11.u) {
            File file5 = kgbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    lf4.g(e3, true);
                }
                kgbVar11 = this.L1;
                kgbVar11.X0 = null;
            }
            if (kgbVar11.u && kgbVar11.K) {
                int i2 = kgbVar11.k0;
                int i3 = kgbVar11.l0;
                m97 j0 = this.w1.j0();
                if (j0 != null) {
                    f97 f97Var = j0.t0;
                    if (f97Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((f97Var.getChildAt(0) instanceof td2) && (photoImage = ((td2) f97Var.getChildAt(0)).getPhotoImage()) != null) {
                            float f2 = photoImage.N0;
                            if (((int) f2) > 0) {
                                float f3 = photoImage.O0;
                                if (((int) f3) > 0) {
                                    float f4 = i2;
                                    float f5 = i3;
                                    float max = Math.max(f2 / f4, f3 / f5);
                                    float f6 = 2.0f;
                                    int i5 = (int) ((f4 * max) / 2.0f);
                                    int i6 = (int) ((f5 * max) / 2.0f);
                                    Bitmap createBitmap2 = Bitmap.createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
                                    float[] fArr = new float[8];
                                    while (true) {
                                        int[] iArr = photoImage.X0;
                                        f = f6;
                                        if (i4 >= iArr.length) {
                                            break;
                                        }
                                        int i7 = i4 << 1;
                                        float f7 = iArr[i4];
                                        fArr[i7] = f7;
                                        fArr[i7 + 1] = f7;
                                        i4++;
                                        f6 = f;
                                    }
                                    Canvas canvas = new Canvas(createBitmap2);
                                    Path path = new Path();
                                    canvas.scale(0.5f, 0.5f);
                                    RectF rectF = am.P;
                                    float f8 = (i5 * f) / f;
                                    float f9 = photoImage.N0 / f;
                                    float f10 = (i6 * f) / f;
                                    float f11 = photoImage.O0 / f;
                                    rectF.set(f8 - f9, f10 - f11, f9 + f8, f11 + f10);
                                    path.addRoundRect(rectF, fArr, Path.Direction.CW);
                                    Paint paint = new Paint(1);
                                    paint.setColor(-1);
                                    canvas.drawPath(path, paint);
                                    try {
                                        this.L1.X0 = kgb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        lf4.g(e4, true);
                                        this.L1.X0 = null;
                                    }
                                    createBitmap2.recycle();
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!D) {
            fjb fjbVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            kgb kgbVar12 = this.L1;
            int i8 = kgbVar12.i0;
            Bitmap k02 = fjbVar3.k0(arrayList2, false, true, false, false, kgbVar12);
            kgb kgbVar13 = this.L1;
            gf4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            kgb kgbVar14 = this.L1;
            kgbVar13.R0 = gf4.L(us5.W(k02, compressFormat2, kgbVar14.i0, kgbVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.w1.o0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            kgb kgbVar15 = this.L1;
            gf4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            kgb kgbVar16 = this.L1;
            kgbVar15.Q0 = gf4.L(us5.W(blurBitmap, compressFormat3, kgbVar16.i0, kgbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        ocd ocdVar = this.W0;
        if (ocdVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                am.r(runnable);
            }
            jib jibVar = new jib(this, (byte) 29);
            this.f2 = jibVar;
            am.g3(jibVar, 2000L);
            return;
        }
        if (ocdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            ocdVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                ocdVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(ocdVar, (Property<ocd, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new z8a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                vib vibVar = new vib(this, (byte) 0);
                this.f2 = vibVar;
                am.g3(vibVar, 2000L);
            }
        }
    }

    public final void k() {
        kgb kgbVar;
        if (this.w1 == null || (kgbVar = this.L1) == null || !kgbVar.u) {
            return;
        }
        File file = kgbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                lf4.g(e, true);
            }
            kgbVar = this.L1;
            kgbVar.W0 = null;
        }
        kgbVar.W0 = kgb.w(this.c, "webp");
        fjb fjbVar = this.w1;
        kgb kgbVar2 = this.L1;
        Bitmap k0 = fjbVar.k0(kgbVar2.T0, false, false, true, this.P1 != 1, kgbVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                lf4.g(e3, true);
            }
            this.L1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        eib eibVar = this.r0;
        if (eibVar != null) {
            eibVar.dismiss();
            this.r0 = null;
        }
        eib eibVar2 = new eib(this.b, 86400, this.a);
        eibVar2.K0();
        eibVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? li7.s1(this.c).j1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        eibVar2.L0(inputPeer);
        eibVar2.v1 = this.N;
        eibVar2.K1 = new kib(this, (byte) 19);
        eibVar2.z0(false);
        eibVar2.I0(1);
        eibVar2.G0(false);
        eibVar2.M1 = new kib(this, (byte) 20);
        eibVar2.J1 = new pib(this, (byte) 12);
        this.r0 = eibVar2;
        eibVar2.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0682 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0710  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x07b5 A[LOOP:0: B:238:0x07b5->B:240:0x07bb, LOOP_START, PHI: r15
      0x07b5: PHI (r15v17 int) = (r15v16 int), (r15v18 int) binds: [B:232:0x0781, B:240:0x07bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0272  */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v34, types: [byte] */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(int i, boolean z, boolean z2) {
        float f;
        boolean z3;
        mjb mjbVar;
        float f2;
        int i2;
        njb njbVar;
        int i3;
        float f3;
        kgb kgbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        fg8 fg8Var;
        dg8 dg8Var;
        ImageView imageView2;
        int i6;
        kgb kgbVar2;
        fjb fjbVar;
        fjb fjbVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        rjb rjbVar = this.d1;
        if (i != -1 && rjbVar != null && rjbVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        kua kuaVar = this.q0;
        t0c t0cVar = this.a1;
        os3 os3Var = this.f1;
        wn4 wn4Var = this.o0;
        k91 k91Var = this.k1;
        ca9 ca9Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                wn4Var.setVisibility(0);
                rjbVar.setVisibility(0);
                fjb fjbVar3 = this.w1;
                if (fjbVar3 != null) {
                    fjbVar3.x0(null, true);
                }
                os3Var.setVisibility(0);
                kgb kgbVar3 = this.L1;
                if (kgbVar3 == null || !kgbVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                kuaVar.setVisibility(0);
                if (this.P1 == 1) {
                    ca9Var.setVisibility(0);
                    k91Var.setVisibility(0);
                } else {
                    kgb kgbVar4 = this.L1;
                    if (kgbVar4 != null && !TextUtils.isEmpty(kgbVar4.y)) {
                        ca9Var.setVisibility(8);
                        k91Var.setVisibility(0);
                    }
                }
                t0cVar.setVisibility(0);
            }
            if (i == 0 && (fjbVar2 = this.w1) != null) {
                fjbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (fjbVar = this.w1) != null) {
                fjbVar.D0.setLayerType(2, null);
            }
            fjb fjbVar4 = this.w1;
            if (fjbVar4 != null) {
                fjbVar4.o1.b(i != 0);
            }
            rjbVar.M.b(i != -1);
            e41.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            lg8 lg8Var = this.D1;
            if (lg8Var != null) {
                lg8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            akb akbVar = this.n;
            qjb qjbVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    mjb mjbVar2 = new mjb(this, activity, qjbVar);
                    this.s1 = mjbVar2;
                    akbVar.addView(mjbVar2.d);
                    akbVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                kgb kgbVar5 = this.L1;
                if (kgbVar5 != null) {
                    this.s1.setEntry(kgbVar5);
                }
            } else if (i7 == 3) {
                qjbVar.a();
                mjb mjbVar3 = this.s1;
                if (mjbVar3 != null) {
                    mjbVar3.a.setCropEditorDrawing(mjbVar3);
                    mjbVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    njb njbVar2 = new njb(this, activity, qjbVar);
                    this.t1 = njbVar2;
                    akbVar.addView(njbVar2.e);
                    akbVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                qjbVar.a();
                njb njbVar3 = this.t1;
                if (njbVar3 != null) {
                    njbVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        ng8 ng8Var = this.C1;
        boolean z4 = ng8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            ng8 ng8Var2 = this.C1;
            this.w2 = ng8Var2;
            FrameLayout toolsView = ng8Var2 != null ? ng8Var2.getToolsView() : null;
            if (toolsView != null) {
                toolsView.setAlpha(0.0f);
                toolsView.setVisibility(0);
                f = 0.0f;
                arrayList.add(ObjectAnimator.ofFloat(toolsView, (Property<FrameLayout, Float>) View.TRANSLATION_Y, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(toolsView, (Property<FrameLayout, Float>) View.ALPHA, 1.0f));
            } else {
                f = 0.0f;
            }
        } else {
            f = 0.0f;
            if (i7 == 1 && ng8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(ng8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, am.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(wn4Var, (Property<wn4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.w1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -am.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property2, am.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -am.M(32.0f), f));
                } else if (i7 == 0 && this.w1 != null) {
                    this.w2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(wn4Var, (Property<wn4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -am.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, am.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -am.M(32.0f)));
                }
                mjbVar = this.s1;
                if (mjbVar == null) {
                    a63 a63Var = mjbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(a63Var, (Property<a63, Float>) property5, 0.0f, 1.0f));
                        a63 a63Var2 = this.s1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(a63Var2, (Property<a63, Float>) property6, am.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property6, am.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new qib(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(a63Var, (Property<a63, Float>) property7, 1.0f, 0.0f));
                            a63 a63Var3 = this.s1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(a63Var3, (Property<a63, Float>) property8, f, am.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property8, f, am.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.s1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new qib(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                njbVar = this.t1;
                if (njbVar != null) {
                    a63 a63Var4 = njbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(a63Var4, (Property<a63, Float>) property9, fArr));
                        a63 a63Var5 = this.t1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = am.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(a63Var5, (Property<a63, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.t1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = am.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.t1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new qib(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(a63Var4, (Property<a63, Float>) property11, fArr6));
                        a63 a63Var6 = this.t1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = am.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(a63Var6, (Property<a63, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.t1.r;
                        float M2 = am.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.t1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new qib(this, (byte) 4));
                        arrayList.add(ofFloat4);
                    }
                }
                Property property13 = View.ALPHA;
                if (i != -1 || i == 2) {
                    i3 = 1;
                    if (this.P1 == 1) {
                        f3 = 1.0f;
                        float[] fArr11 = new float[i3];
                        fArr11[0] = f3;
                        arrayList.add(ObjectAnimator.ofFloat(ca9Var, (Property<ca9, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((kgbVar = this.L1) == null || TextUtils.isEmpty(kgbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(os3Var, (Property<os3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (kgbVar2 = this.L1) != null && kgbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(kuaVar, (Property<kua, Float>) property13, fArr12));
                        ojb ojbVar = this.i0;
                        if (i == i4) {
                            ojbVar.setPivotY(ojbVar.getMeasuredHeight() * 0.2f);
                            i5 = am.M(164.0f);
                        } else if (i == 0) {
                            ojbVar.setPivotY(ojbVar.getMeasuredHeight() * 0.6f);
                            i5 = am.M(40.0f);
                        } else if (i == 2) {
                            ojbVar.setPivotY(f);
                            i5 = t0cVar.getContentHeight() + am.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (ojbVar.getHeight() - ((int) ojbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(ojbVar, (Property<ojb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(ojbVar, (Property<ojb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(ojbVar, (Property<ojb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        fg8Var = this.G1;
                        if (fg8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(fg8Var, (Property<fg8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        dg8Var = this.F1;
                        if (dg8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(dg8Var, (Property<dg8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(rjbVar, (Property<rjb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        pgb pgbVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(pgbVar, (Property<pgb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(pgbVar, (Property<pgb, Float>) property14, (i != -1 || i == 2) ? f5 : am.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? am.M(68.0f) : am.M(64.0f) + (-(am.M(12.0f) + rjbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - am.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(ca9Var, (Property<ca9, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(os3Var, (Property<os3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new ejb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (t0cVar != null) {
                            kgb kgbVar6 = this.L1;
                            boolean z5 = (kgbVar6 == null || !kgbVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (t0cVar.k0 != z5 || !z2) {
                                t0cVar.k0 = z5;
                                if (!z2) {
                                    t0cVar.j0.f(z5, true);
                                }
                                t0cVar.invalidate();
                            }
                        }
                        if (!z2) {
                            while (i6 < arrayList.size()) {
                                Animator animator = (Animator) arrayList.get(i6);
                                animator.setDuration(1L);
                                animator.start();
                                i6++;
                            }
                            if (i7 != i) {
                                Q(i7, i);
                                return;
                            }
                            return;
                        }
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.s2 = animatorSet2;
                        animatorSet2.playTogether(arrayList);
                        this.s2.setDuration(320L);
                        this.s2.setInterpolator(r63.h);
                        this.s2.addListener(new ux0(this, i7, i, (byte) 4));
                        if (z3) {
                            this.s2.setStartDelay(120L);
                        }
                        this.s2.start();
                        return;
                    }
                } else {
                    i3 = 1;
                }
                f3 = f;
                float[] fArr112 = new float[i3];
                fArr112[0] = f3;
                arrayList.add(ObjectAnimator.ofFloat(ca9Var, (Property<ca9, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((kgbVar = this.L1) == null || TextUtils.isEmpty(kgbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(os3Var, (Property<os3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(kuaVar, (Property<kua, Float>) property13, fArr122));
                ojb ojbVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(ojbVar2, (Property<ojb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(ojbVar2, (Property<ojb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                fg8Var = this.G1;
                if (fg8Var != null) {
                }
                dg8Var = this.F1;
                if (dg8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(rjbVar, (Property<rjb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                pgb pgbVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(pgbVar2, (Property<pgb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(pgbVar2, (Property<pgb, Float>) property142, (i != -1 || i == 2) ? f5 : am.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? am.M(68.0f) : am.M(64.0f) + (-(am.M(12.0f) + rjbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - am.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(ca9Var, (Property<ca9, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(os3Var, (Property<os3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (t0cVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        mjbVar = this.s1;
        if (mjbVar == null) {
        }
        njbVar = this.t1;
        if (njbVar != null) {
        }
        Property property132 = View.ALPHA;
        if (i != -1) {
        }
        i3 = 1;
        if (this.P1 == 1) {
        }
        f3 = f;
        float[] fArr1122 = new float[i3];
        fArr1122[0] = f3;
        arrayList.add(ObjectAnimator.ofFloat(ca9Var, (Property<ca9, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((kgbVar = this.L1) == null || TextUtils.isEmpty(kgbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(os3Var, (Property<os3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(kuaVar, (Property<kua, Float>) property132, fArr1222));
        ojb ojbVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(ojbVar22, (Property<ojb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(ojbVar22, (Property<ojb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        fg8Var = this.G1;
        if (fg8Var != null) {
        }
        dg8Var = this.F1;
        if (dg8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(rjbVar, (Property<rjb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        pgb pgbVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(pgbVar22, (Property<pgb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(pgbVar22, (Property<pgb, Float>) property1422, (i != -1 || i == 2) ? f5 : am.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? am.M(68.0f) : am.M(64.0f) + (-(am.M(12.0f) + rjbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - am.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(ca9Var, (Property<ca9, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(os3Var, (Property<os3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (t0cVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        v76 v76Var = this.E;
        if (v76Var != null) {
            v76Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        gjb gjbVar;
        byte b = this.g0;
        en2 en2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !en2Var.e && !H(), z);
        pjb pjbVar = this.B0;
        boolean i = pjbVar.i();
        fn2 fn2Var = this.H0;
        fn2Var.setSelected(i);
        c0(this.o0, en2Var == null || !en2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || en2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (gjbVar = this.C0) == null || !gjbVar.a || en2Var.e || pjbVar.i()) ? false : true, z);
        c0(fn2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || en2Var.e) ? false : true, z);
        c0(this.I0, en2Var.e, z);
        this.P0.e(z, pjbVar.i() ? pjbVar.getFilledProgress() : 0.0f);
        boolean z3 = en2Var.e;
        xl5 xl5Var = this.o1;
        if (z3) {
            xl5Var.w();
        } else {
            xl5Var.f(true);
        }
        f(this.b2, z);
        am.S3(this.T0, this.P1 == -1 && this.g0 == 0, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z2 = true;
        }
        am.S3(this.S0, z2, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = li7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = li7.e1().getFloat("frontflash_warmth", 0.9f);
            yn4 yn4Var = this.s;
            yn4Var.o = f;
            yn4Var.n = yn4.f(f);
            yn4Var.g();
            yn4Var.p = li7.e1().getFloat("frontflash_intensity", 1.0f);
            yn4Var.i();
        }
    }

    public final void n0() {
        w1c w1cVar = this.I0;
        w1cVar.setTranslationX(-0.0f);
        float alpha = (w1cVar.getAlpha() * am.M(46.0f)) + 0.0f;
        x1c x1cVar = this.G0;
        x1cVar.setTranslationX(-alpha);
        float alpha2 = (x1cVar.getAlpha() * am.M(46.0f)) + alpha;
        fn2 fn2Var = this.H0;
        fn2Var.setTranslationX(-alpha2);
        float alpha3 = (fn2Var.getAlpha() * am.M(46.0f)) + alpha2;
        w1c w1cVar2 = this.F0;
        w1cVar2.setTranslationX(-alpha3);
        float alpha4 = (w1cVar2.getAlpha() * am.M(46.0f)) + alpha3;
        wn4 wn4Var = this.o0;
        wn4Var.setTranslationX(0.0f);
        dx dxVar = this.J0.a;
        dxVar.setPadding((int) ((wn4Var.getAlpha() * am.M(46.0f)) + 0.0f + am.M(8.0f)), 0, (int) (alpha4 + am.M(8.0f)), 0);
        dxVar.invalidate();
    }

    public final void o() {
        gjb gjbVar = this.C0;
        if (gjbVar == null || gjbVar.getTextureView() == null) {
            this.d2 = false;
            return;
        }
        Bitmap bitmap = this.C0.getTextureView().getBitmap();
        if (bitmap == null) {
            this.d2 = false;
            return;
        }
        int width = bitmap.getWidth() / 12;
        int height = bitmap.getHeight() / 12;
        float f = 0.0f;
        for (int i = 0; i < 10; i++) {
            int i2 = 0;
            while (i2 < 10) {
                i2++;
                f += am.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.d2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        z99 z99Var = this.i1;
        if (z99Var != null) {
            int[] iArr = z99Var.e;
            kgb kgbVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (kgbVar == null || !kgbVar.y0) ? 0 : iArr[0] - 1;
                z99Var.J(i2, false, true);
                this.i1.L(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (kgbVar != null && kgbVar.y0) {
                i = iArr[0];
            }
            z99Var.L(i);
            z99 z99Var2 = this.i1;
            if (z99Var2 != null) {
                z99Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            eib eibVar = this.r0;
            if (eibVar != null) {
                eibVar.dismiss();
                this.r0 = null;
            }
            kgb kgbVar = this.L1;
            long j = 0;
            byte b = 0;
            if (kgbVar != null && !kgbVar.h) {
                if ((this.w && kgbVar.g) || kgbVar.b != 0) {
                    kgbVar.j = false;
                }
                kgbVar.i(false);
            }
            this.L1 = null;
            ukc ukcVar = this.S;
            qjb qjbVar = this.Y0;
            if (ukcVar == null || qjbVar == null) {
                if (qjbVar != null && !z) {
                    qjbVar.set(null);
                }
                e(0.0f, z, new jib(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                zx4.a().c(this.A2);
                int i = this.c;
                ru7.f(i).n(this, ru7.D5);
                ru7.f(i).n(this, ru7.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            tnc tncVar = qjbVar.E;
            if (tncVar != null) {
                tncVar.f0();
                qjbVar.E.l0();
                qjbVar.E = null;
            }
            tnc tncVar2 = qjbVar.y;
            if (tncVar2 != null) {
                j = tncVar2.S();
                qjbVar.y.f0();
                qjbVar.y.l0();
                qjbVar.y = null;
            }
            tnc tncVar3 = qjbVar.e;
            if (tncVar3 != null) {
                j = tncVar3.S();
                qjbVar.e.f0();
                qjbVar.e.l0();
                qjbVar.e = null;
            }
            ukcVar.a(Long.valueOf(j), new lib(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        jib jibVar = new jib(this, (byte) 3);
        fjb fjbVar = this.w1;
        kgb kgbVar = this.L1;
        if (fjbVar == null || kgbVar == null) {
            jibVar.run();
            return;
        }
        kgbVar.f();
        boolean l0 = fjbVar.l0();
        boolean z = fjbVar.o0.getPainting().E;
        Utilities.g.b(new sda(this, fjbVar, kgbVar.i0, kgbVar.j0, kgbVar, z, l0, jibVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new gjb(this, activity, li7.e1().getBoolean("stories_camera", false));
        qd9 qd9Var = this.P0;
        if (qd9Var != null) {
            qd9Var.h0 = 0.0f;
            qd9Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new pib(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : am.M(46.0f));
        this.B0.setCameraView(this.C0);
        if (li7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            li7.e1().edit().putInt("storyhint2", li7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!ku3.g0(this.C0.getContext()) || !li7.e1().getBoolean("dualcam", ku3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && li7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        rd1 rd1Var = this.D0;
        if (rd1Var == null) {
            rd1Var = new rd1(activity, new kib(this, (byte) 4));
            this.D0 = rd1Var;
        }
        rd1Var.a(this.C0);
        r1a r1aVar = this.E0;
        if (r1aVar != null) {
            pjb pjbVar = this.B0;
            Object blurRenderNode = pjbVar.getBlurRenderNode();
            r1aVar.G = pjbVar;
            r1aVar.H = blurRenderNode;
            r1aVar.invalidate();
        }
    }

    public final boolean q0() {
        gjb gjbVar;
        if ((!this.Q1 && !this.R1) || (gjbVar = this.C0) == null || !gjbVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        kgb kgbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (kgbVar = this.L1) == null) {
            return;
        }
        boolean z = kgbVar.K;
        byte b = 1;
        qjb qjbVar = this.Y0;
        byte b2 = 0;
        if (z) {
            bitmap = null;
        } else {
            if (kgbVar.Z0 == null) {
                q = qjbVar.getPhotoBitmap();
            } else {
                pib pibVar = new pib(this, (byte) 4);
                Point point = am.q;
                q = kgb.q(pibVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            smc textureView = qjbVar.getTextureView();
            int orientation = qjbVar.getOrientation();
            kgb kgbVar2 = this.L1;
            ng8 ng8Var = new ng8(this.b, textureView, bitmap, null, orientation, kgbVar2 != null ? kgbVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = ng8Var;
            this.r.addView(ng8Var);
            lg8 lg8Var = this.D1;
            if (lg8Var != null) {
                lg8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            qjbVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            dg8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            ojb ojbVar = this.i0;
            if (blurControl != null) {
                ojbVar.addView(blurControl);
            }
            fg8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                ojbVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new rib(this, b2));
            this.C1.getCancelTextView().setOnClickListener(new rib(this, b));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(am.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        rx4 rx4Var = this.N0;
        pjb pjbVar = this.B0;
        if (rx4Var != null) {
            boolean z2 = pjbVar != null && pjbVar.i();
            rx4 rx4Var2 = this.N0;
            if (z2 == rx4Var2.Q) {
                return;
            } else {
                rx4Var = rx4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (rx4Var != null) {
            v();
        }
        rx4 rx4Var3 = new rx4(this, this.c, this.b, this.a, this.n2, z, !z, pjbVar != null && pjbVar.i());
        this.N0 = rx4Var3;
        rx4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(pjbVar.i());
        this.N0.setMaxCount(Math.min(10, an2.b() - pjbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new jib(this, (byte) 16));
        byte b = 2;
        this.N0.setOnSelectListener(new nq2(this, z, b));
        this.N0.setOnSelectMultipleListener(new fn6(this, b));
        oa6 oa6Var = this.m2;
        if (oa6Var != null) {
            js0 js0Var = this.N0.e;
            js0Var.B = oa6Var;
            js0Var.k0();
        }
        this.n.addView(this.N0, b1f.e(-1, -1, ru7.D1));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t() {
        Bitmap bitmap;
        boolean z;
        kgb kgbVar;
        qjb qjbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ji9 renderView;
        ojb ojbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        qjb qjbVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = qjbVar2.getPaintSize();
        kgb kgbVar2 = this.L1;
        Bitmap decodeFile = (kgbVar2 == null || !(kgbVar2.c || kgbVar2.g || this.I1 != null) || (file2 = kgbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        kgb kgbVar3 = this.L1;
        boolean z6 = false;
        if (kgbVar3 == null || (!(kgbVar3.c || kgbVar3.g || this.I1 != null) || (file = kgbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                ojb ojbVar2 = this.i0;
                int measuredWidth = ojbVar2.getMeasuredWidth();
                int measuredHeight = ojbVar2.getMeasuredHeight();
                kgbVar = this.L1;
                if (kgbVar != null || kgbVar.M) {
                    qjbVar = qjbVar2;
                    z2 = false;
                } else {
                    qjbVar = qjbVar2;
                    z2 = true;
                }
                File file3 = kgbVar != null ? null : kgbVar.L;
                if (kgbVar == null && kgbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (kgbVar != null || kgbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = qjbVar.getOrientation();
                kgb kgbVar4 = this.L1;
                ArrayList arrayList = kgbVar4 != null ? kgbVar4.T0 : null;
                nt6 nt6Var = new nt6();
                v10 v10Var = this.t0;
                qjb qjbVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                fjb fjbVar = new fjb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, kgbVar4, measuredWidth, measuredHeight, nt6Var, this.s0, this.a, v10Var, qjbVar3);
                this.w1 = fjbVar;
                kgb kgbVar5 = this.L1;
                fjbVar.setHasAudio(kgbVar5 == null && kgbVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    ojbVar = ojbVar2;
                    ojbVar.addView(this.x1);
                } else {
                    ojbVar = ojbVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    ojbVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    ojbVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    ojbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    ojbVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new jib(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new jib(this, (byte) 14));
                fjb fjbVar2 = this.w1;
                fjbVar2.r0.setVisibility(0);
                fjbVar2.o0.setVisibility(0);
                fjbVar2.p0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        ojb ojbVar22 = this.i0;
        int measuredWidth2 = ojbVar22.getMeasuredWidth();
        int measuredHeight2 = ojbVar22.getMeasuredHeight();
        kgbVar = this.L1;
        if (kgbVar != null) {
        }
        qjbVar = qjbVar2;
        z2 = false;
        if (kgbVar != null) {
        }
        if (kgbVar == null) {
        }
        z3 = false;
        if (kgbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = qjbVar.getOrientation();
        kgb kgbVar42 = this.L1;
        ArrayList arrayList2 = kgbVar42 != null ? kgbVar42.T0 : null;
        nt6 nt6Var2 = new nt6();
        v10 v10Var2 = this.t0;
        qjb qjbVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        fjb fjbVar3 = new fjb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, kgbVar42, measuredWidth2, measuredHeight2, nt6Var2, this.s0, this.a, v10Var2, qjbVar32);
        this.w1 = fjbVar3;
        kgb kgbVar52 = this.L1;
        fjbVar3.setHasAudio(kgbVar52 == null && kgbVar52.y != null);
        this.w1.setBlurManager(this.s0);
        this.r.addView(this.w1);
        renderView = this.w1.getRenderView();
        this.x1 = renderView;
        if (renderView == null) {
        }
        renderInputView = this.w1.getRenderInputView();
        this.y1 = renderInputView;
        if (renderInputView != null) {
        }
        textDimView = this.w1.getTextDimView();
        this.z1 = textDimView;
        if (textDimView != null) {
        }
        entitiesView = this.w1.getEntitiesView();
        this.A1 = entitiesView;
        if (entitiesView != null) {
        }
        selectionEntitiesView = this.w1.getSelectionEntitiesView();
        this.B1 = selectionEntitiesView;
        if (selectionEntitiesView != null) {
        }
        V();
        this.w1.setOnDoneButtonClickedListener(new jib(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new jib(this, (byte) 14));
        fjb fjbVar22 = this.w1;
        fjbVar22.r0.setVisibility(0);
        fjbVar22.o0.setVisibility(0);
        fjbVar22.p0.setVisibility(0);
    }

    public final void u(boolean z) {
        rd1 rd1Var = this.D0;
        if (rd1Var != null) {
            rd1Var.f = null;
            Utilities.e.a((l69) rd1Var.h);
            this.D0 = null;
            pjb pjbVar = this.B0;
            if (pjbVar != null) {
                pjbVar.c.b(null);
            }
        }
        r1a r1aVar = this.E0;
        if (r1aVar != null) {
            r1aVar.G = null;
            r1aVar.H = null;
            r1aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new jib(this, (byte) 9));
                return;
            }
            b0(new jib(this, (byte) 10));
            this.C0.destroy(true, null);
            am.E2(this.C0);
            pjb pjbVar2 = this.B0;
            if (pjbVar2 != null) {
                pjbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        rx4 rx4Var = this.N0;
        if (rx4Var == null) {
            return;
        }
        this.n.removeView(rx4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        zxa zxaVar = this.p2;
        if (zxaVar != null) {
            zxaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        ng8 ng8Var = this.C1;
        if (ng8Var == null) {
            return;
        }
        ng8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        ojb ojbVar = this.i0;
        if (textureView != null) {
            ojbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        dg8 dg8Var = this.F1;
        if (dg8Var != null) {
            ojbVar.removeView(dg8Var);
            this.F1 = null;
        }
        fg8 fg8Var = this.G1;
        if (fg8Var != null) {
            ojbVar.removeView(fg8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        fjb fjbVar = this.w1;
        if (fjbVar != null) {
            fjbVar.r0.removeAllViews();
            fjb fjbVar2 = this.w1;
            qd1 qd1Var = fjbVar2.K1;
            if (qd1Var != null) {
                qd1Var.b.c();
                rd1 rd1Var = qd1Var.c;
                if (rd1Var != null) {
                    rd1Var.e();
                    qd1Var.c = null;
                }
            }
            fjbVar2.o0.h();
            fjbVar2.r0.setVisibility(8);
            fjbVar2.q0.setVisibility(8);
            fjbVar2.e0.postRunnable(new km6((byte) 13));
            a48 a48Var = fjbVar2.O1;
            if (a48Var != null) {
                a48Var.dismiss();
            }
            to2 to2Var = fjbVar2.t1;
            if (to2Var != null) {
                to2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            ji9 ji9Var = this.x1;
            ojb ojbVar = this.i0;
            if (ji9Var != null) {
                ojbVar.removeView(ji9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                ojbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                ojbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                ojbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                ojbVar.removeView(view4);
                this.B1 = null;
            }
        }
    }

    public final Drawable z() {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "cthumb.jpg").getAbsolutePath());
        } catch (Throwable unused) {
            bitmap = null;
        }
        return bitmap != null ? new BitmapDrawable(bitmap) : this.b.getResources().getDrawable(R.drawable.icplaceholder);
    }
}
