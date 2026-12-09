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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class gkb implements zu7 {
    public static gkb H2;
    public an2 A0;
    public View A1;
    public final bjb A2;
    public final ujb B0;
    public View B1;
    public boolean B2;
    public ljb C0;
    public wg8 C1;
    public boolean C2;
    public rd1 D0;
    public final ug8 D1;
    public boolean D2;
    public final x76 E;
    public final a2a E0;
    public TextureView E1;
    public qjb E2;
    public ValueAnimator F;
    public final c2c F0;
    public mg8 F1;
    public float F2;
    public bkb G;
    public final d2c G0;
    public og8 G1;
    public ValueAnimator G2;
    public float H;
    public final fn2 H0;
    public File H1;
    public final RectF I;
    public final c2c I0;
    public ArrayList I1;
    public float J;
    public final en2 J0;
    public ArrayList J1;
    public boolean K;
    public final kpc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public pgb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public tx4 N0;
    public long N1;
    public long O;
    public gt3 O0;
    public boolean O1;
    public boolean P;
    public final zd9 P0;
    public int P1;
    public final po Q;
    public final l61 Q0;
    public boolean Q1;
    public Runnable R;
    public final djb R0;
    public boolean R1;
    public dlc S;
    public final xn4 S0;
    public boolean S1;
    public int T;
    public final xn4 T0;
    public boolean T1;
    public int U;
    public final ul5 U0;
    public float U1;
    public int V;
    public final ul5 V0;
    public int V1;
    public boolean W;
    public final wcd W0;
    public boolean W1;
    public boolean X;
    public final yl5 X0;
    public boolean X1;
    public boolean Y;
    public final vjb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final g83 a;
    public int a0;
    public final y0c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final bpc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final lu8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final wjb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final cjb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final qs3 f1;
    public Runnable f2;
    public byte g0;
    public ia9 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final la9 h1;
    public xdb h2;
    public final tjb i0;
    public ia9 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final k91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final yl5 l1;
    public boolean l2;
    public final rcb m0;
    public final yl5 m1;
    public qa6 m2;
    public final fkb n;
    public final FrameLayout n0;
    public final yl5 n1;
    public xt6 n2;
    public final xn4 o0;
    public final yl5 o1;
    public ValueAnimator o2;
    public final gaa p0;
    public final mu8 p1;
    public fya p2;
    public final qua q0;
    public final wdc q1;
    public Boolean q2;
    public final yjb r;
    public kib r0;
    public hd1 r1;
    public sib r2;
    public final zn4 s;
    public final bn0 s0;
    public rjb s1;
    public AnimatorSet s2;
    public final w10 t0;
    public sjb t1;
    public boolean t2;
    public final uy8 u0;
    public final y0c u1;
    public int u2;
    public boolean v0;
    public final l61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public kjb w1;
    public ckb w2;
    public long x;
    public String x0;
    public si9 x1;
    public boolean x2;
    public xjb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public pib y2;
    public iib z0;
    public View z1;
    public v23 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [bjb] */
    public gkb(Activity activity, int i) {
        g83 g83Var = new g83();
        this.a = g83Var;
        this.x = 0L;
        this.I = new RectF();
        byte b = 1;
        this.N = true;
        this.Q = new po((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new iib();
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
        gjb gjbVar = new gjb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new ay4() { // from class: bjb
            @Override // ay4
            public final void a(xx4 xx4Var, int[] iArr) {
                zd9 zd9Var = gkb.this.P0;
                if (zd9Var != null) {
                    zd9Var.h();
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
        bm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        fkb fkbVar = new fkb(this, activity);
        this.n = fkbVar;
        byte b2 = 7;
        wib wibVar = new wib(this, b2);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(fkbVar, wibVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        zn4 zn4Var = new zn4(activity, windowManager, this.n, layoutParams);
        this.s = zn4Var;
        zn4Var.a(new ojb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        fkb fkbVar2 = this.n;
        yjb yjbVar = new yjb(this, activity);
        this.r = yjbVar;
        fkbVar2.addView(yjbVar);
        yjb yjbVar2 = this.r;
        tjb tjbVar = new tjb(this, activity);
        this.i0 = tjbVar;
        yjbVar2.addView(tjbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new bn0(this.i0);
        this.t0 = new w10();
        yjb yjbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        yjbVar3.addView(frameLayout);
        yjb yjbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        yjbVar4.addView(frameLayout2);
        yjb yjbVar5 = this.r;
        rcb rcbVar = new rcb((byte) 2, activity, this);
        this.m0 = rcbVar;
        yjbVar5.addView(rcbVar);
        byte b3 = 8;
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        yjb yjbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        yjbVar6.addView(frameLayout3);
        e41.a(this.n, new zz((byte) 16));
        ujb ujbVar = new ujb(this, activity, this.s0, this.r, g83Var);
        this.B0 = ujbVar;
        fkb fkbVar3 = this.n;
        Objects.requireNonNull(fkbVar3);
        byte b4 = 19;
        ujbVar.setCancelGestures(new n7b(fkbVar3, b4));
        this.B0.setResetState(new pib(this, (byte) 22));
        this.i0.addView(this.B0, k1f.e(-1, -1, dv7.D1));
        this.B0.setOnClickListener(new qib(this, (byte) 14));
        tjb tjbVar2 = this.i0;
        boolean z = this.K;
        tjbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        tjb tjbVar3 = this.i0;
        float M = bm.M(12.0f);
        sj sjVar = qqc.a;
        tjbVar3.setOutlineProvider(new oqc(0, M));
        this.i0.setClipToOutline(true);
        pib pibVar = new pib(this, (byte) 23);
        ug8 ug8Var = new ug8(activity);
        ug8Var.a = new TextPaint(1);
        ug8Var.b = new TextPaint(1);
        t63 t63Var = t63.h;
        ug8Var.s = new gn(ug8Var, 0L, 350L, t63Var);
        ug8Var.J = new o28(ug8Var, (byte) 20);
        ug8Var.y = pibVar;
        this.D1 = ug8Var;
        vjb vjbVar = new vjb(this, activity, this.s0, this.t0);
        this.Y0 = vjbVar;
        vjbVar.setCollageView(this.B0);
        vjb vjbVar2 = this.Y0;
        vjbVar2.w = new pib(this, (byte) 24);
        vjbVar2.setOnTapListener(new pib(this, (byte) 25));
        this.Y0.setVisibility(8);
        vjb vjbVar3 = this.Y0;
        vjbVar3.O = new pib(this, (byte) 26);
        this.i0.addView(vjbVar3, k1f.e(-1, -1, dv7.D1));
        this.i0.addView(this.D1, k1f.e(-1, -1, dv7.D1));
        fkb fkbVar4 = this.n;
        wjb wjbVar = new wjb(this, activity, fkbVar4, fkbVar4, this.r, g83Var, this.s0);
        this.d1 = wjbVar;
        wjbVar.setAccount(i);
        byte b5 = 18;
        this.d1.setUiBlurBitmap(new zma(b5));
        e41.a(this.m0, new ez(this, (byte) 21));
        this.d1.setOnHeightUpdate(new rib(this, (byte) 14));
        byte b6 = 5;
        this.d1.setOnPeriodUpdate(new rib(this, b6));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new rib(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new rib(this, b2));
        uy8 uy8Var = new uy8((byte) 13, activity, this);
        this.u0 = uy8Var;
        this.r.addView(uy8Var);
        y0c y0cVar = new y0c(activity, this.r, this.i0, g83Var, this.s0);
        this.a1 = y0cVar;
        y0cVar.setOnTimelineClick(new pib(this, b5));
        this.a1.setOnHeightChange(new pib(this, b4));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, k1f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        bpc bpcVar = new bpc(activity);
        this.b1 = bpcVar;
        bpcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, k1f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, k1f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, k1f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        y0c y0cVar2 = new y0c(activity, this.r, this.i0, g83Var, this.s0);
        this.u1 = y0cVar2;
        y0cVar2.Y0 = true;
        y0cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, k1f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        cjb cjbVar = new cjb(this, activity, g83Var, this.s0);
        this.e1 = cjbVar;
        cjbVar.setVisibility(8);
        this.m0.addView(this.e1, k1f.e(-1, -2, 85));
        xn4 xn4Var = new xn4(activity);
        this.o0 = xn4Var;
        xn4Var.setContentDescription(kh6.M0(2131754874, null));
        xn4 xn4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        xn4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        xn4 xn4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xn4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(nwb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new qib(this, (byte) 3));
        this.j0.addView(this.o0, k1f.e(56, 56, 51));
        this.s.a(this.o0);
        gaa gaaVar = new gaa(activity, i);
        this.p0 = gaaVar;
        gaaVar.a(false, false);
        this.p0.setOnClickListener(new ahb(this, activity, b));
        this.j0.addView(this.p0, k1f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        qua quaVar = new qua(activity);
        this.q0 = quaVar;
        quaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(bm.o());
        this.q0.l(kh6.M0(2131746019, null), false);
        this.q0.getPaint().setShadowLayer(bm.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(bm.M(144.0f));
        this.j0.addView(this.q0, k1f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, k1f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        rib ribVar = new rib(this, b3);
        fkb fkbVar5 = this.n;
        qs3 qs3Var = new qs3(activity);
        qs3Var.x = true;
        qs3Var.y = true;
        qs3Var.h = ribVar;
        qs3Var.a = i;
        qs3Var.b = fkbVar5;
        qs3Var.setScaleType(scaleType);
        qs3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        qs3Var.setBackground(nwb.f0(553648127, 1, -1));
        qs3Var.setVisibility(8);
        qs3Var.setAlpha(0.0f);
        qs3Var.setOnClickListener(new kh3(qs3Var, b6));
        qs3Var.f = new bk2(bm.M(18.0f), bm.M(2.0f), -1);
        qs3Var.d();
        this.f1 = qs3Var;
        yl5 yl5Var = new yl5(activity, 1);
        yl5Var.o(1.0f, -71.0f);
        yl5Var.d = 2000L;
        yl5Var.V = false;
        yl5Var.I.r(true, false);
        this.l1 = yl5Var;
        yl5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.l1, k1f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        la9 la9Var = new la9(activity);
        this.h1 = la9Var;
        la9Var.setScaleType(scaleType);
        la9 la9Var2 = this.h1;
        pgb pgbVar = this.L1;
        la9Var2.setImageResource((pgbVar == null || !pgbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(nwb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new qib(this, (byte) 4));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        k91 k91Var = new k91(activity);
        this.k1 = k91Var;
        k91Var.setBackground(nwb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new qib(this, (byte) 5));
        this.k0.addView(this.k1, k1f.r(46, 56, 53));
        this.k0.addView(this.h1, k1f.r(46, 56, 53));
        this.k0.addView(this.f1, k1f.e(46, 56, 53));
        c2c c2cVar = new c2c(activity);
        this.F0 = c2cVar;
        c2cVar.setBackground(nwb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new qib(this, (byte) 6));
        this.F0.setOnLongClickListener(new xt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, k1f.e(56, 56, 53));
        d2c d2cVar = new d2c(activity);
        this.G0 = d2cVar;
        d2cVar.setContentDescription(kh6.M0(2131754882, null));
        this.G0.setOnClickListener(new qib(this, (byte) 7));
        boolean g0 = mu3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, k1f.e(56, 56, 53));
        fn2 fn2Var = new fn2(activity);
        this.H0 = fn2Var;
        fn2Var.setContentDescription(kh6.M0(2131754891, null));
        this.H0.setBackground(nwb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (an2) an2.a().get(6);
        }
        this.H0.setOnClickListener(new qib(this, b3));
        this.H0.a(new bn2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, k1f.e(56, 56, 53));
        c2c c2cVar2 = new c2c(activity);
        this.I0 = c2cVar2;
        c2cVar2.setContentDescription(kh6.M0(2131754890, null));
        this.I0.setBackground(nwb.f0(553648127, 1, -1));
        this.I0.a(new bn2(new an2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        byte b7 = 9;
        this.I0.setOnClickListener(new qib(this, b7));
        this.s.a(this.I0);
        this.j0.addView(this.I0, k1f.e(56, 56, 53));
        en2 en2Var = new en2(activity, this.s);
        this.J0 = en2Var;
        en2Var.a.z0(6);
        this.J0.setSelected((an2) null);
        this.J0.setOnLayoutClick(new rib(this, b7));
        this.j0.addView(this.J0, k1f.e(-1, 56, 53));
        yl5 yl5Var2 = new yl5(activity, 1);
        yl5Var2.o(1.0f, -20.0f);
        yl5Var2.d = 5000L;
        yl5Var2.j(true);
        yl5Var2.u(kh6.M0(2131744303, null));
        yl5Var2.r0 = new mta((byte) 7);
        this.m1 = yl5Var2;
        yl5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.m1, k1f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        yl5 yl5Var3 = new yl5(activity, 2);
        yl5Var3.o(0.0f, 28.0f);
        yl5Var3.d = 5000L;
        yl5Var3.q(true);
        this.n1 = yl5Var3;
        this.j0.addView(yl5Var3, k1f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        yl5 yl5Var4 = new yl5(activity, 1);
        yl5Var4.o(1.0f, -20.0f);
        yl5Var4.d = 5000L;
        yl5Var4.u(kh6.M0(2131744291, null));
        this.o1 = yl5Var4;
        yl5Var4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.o1, k1f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        kpc kpcVar = new kpc(activity);
        Paint paint = new Paint(1);
        kpcVar.a = paint;
        Paint paint2 = new Paint(1);
        kpcVar.b = paint2;
        kpcVar.e = new gn(kpcVar, 0L, 250L, t63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        ho hoVar = new ho(false, true, true);
        kpcVar.c = hoVar;
        hoVar.n(0.3f, 250L, t63Var);
        hoVar.w(bm.M(13.0f));
        hoVar.u(-1);
        hoVar.x(bm.o());
        hoVar.setCallback(kpcVar);
        hoVar.b = 1;
        kpcVar.a(0L, false);
        this.K0 = kpcVar;
        i0(false, false);
        this.j0.addView(this.K0, k1f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R();
        zd9 zd9Var = new zd9(activity);
        this.P0 = zd9Var;
        zd9Var.setDelegate(gjbVar);
        zd9 zd9Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        zd9Var2.o0 = -1.0f;
        zd9Var2.p0 = z2;
        zd9Var2.invalidate();
        this.l0.addView(this.P0, k1f.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        l61 l61Var = new l61(g83Var, activity, true);
        this.Q0 = l61Var;
        l61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(kh6.M0(2131748523, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, k1f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new qib(this, (byte) 10));
        yl5 yl5Var5 = new yl5(activity, 3);
        yl5Var5.q(true);
        yl5Var5.u(kh6.M0(2131744301, null));
        yl5Var5.h = bm.M(320.0f);
        yl5Var5.d = 5000L;
        yl5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = yl5Var5;
        this.l0.addView(yl5Var5, k1f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        wcd wcdVar = new wcd(activity);
        this.W0 = wcdVar;
        wcdVar.N = false;
        wcdVar.setAlpha(0.0f);
        this.l0.addView(this.W0, k1f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new wib(this, (byte) 8));
        wcd wcdVar2 = this.W0;
        this.U1 = 0.0f;
        wcdVar2.b(false, 0.0f);
        a2a a2aVar = new a2a(activity, i, new pib(this, (byte) 21));
        this.E0 = a2aVar;
        a2aVar.c = new rib(this, (byte) 10);
        this.l0.addView(a2aVar, k1f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        djb djbVar = new djb(this, activity);
        this.R0 = djbVar;
        djbVar.setOnSwitchModeListener(new rib(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new rib(this, (byte) 12));
        this.n0.addView(this.R0, k1f.e(-1, 48, 55));
        this.s.a(this.R0);
        xn4 xn4Var4 = new xn4(activity);
        this.S0 = xn4Var4;
        xn4Var4.setContentDescription(kh6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(nwb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, k1f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new qib(this, (byte) 11));
        xn4 xn4Var5 = new xn4(activity);
        this.T0 = xn4Var5;
        xn4Var5.setContentDescription(kh6.M0(2131748525, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(nwb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, k1f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new qib(this, (byte) 12));
        ul5 ul5Var = new ul5(activity);
        this.U0 = ul5Var;
        this.n0.addView(ul5Var, k1f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        ul5 ul5Var2 = new ul5(activity);
        this.V0 = ul5Var2;
        ul5Var2.a.t(kh6.M0(2131744290, null), false, true);
        ul5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, k1f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        l61 l61Var2 = new l61(g83Var, activity, true);
        l61Var2.setRoundRadius(24);
        this.v1 = l61Var2;
        l61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(kh6.M0(2131744276, null), false, true);
        this.v1.setOnClickListener(new qib(this, (byte) 13));
        this.n0.addView(this.v1, k1f.d(-1, 48.0f, dv7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        lu8 lu8Var = new lu8(activity);
        lu8Var.b = new ArrayList();
        lu8Var.e = true;
        lu8Var.h = true;
        View view = new View(activity);
        lu8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        lu8Var.addView(view, k1f.e(-1, -1, dv7.D1));
        lu8Var.a(0, R.drawable.media_draw, kh6.M0(2131754809, null));
        lu8Var.a(2, R.drawable.msg_photo_sticker, kh6.M0(2131754751, null));
        lu8Var.a(1, R.drawable.msg_photo_text2, kh6.M0(2131754802, null));
        lu8Var.a(3, R.drawable.media_crop, kh6.M0(2131751657, null));
        lu8Var.a(4, R.drawable.msg_photo_settings, kh6.M0(2131754806, null));
        String M0 = kh6.M0(2131745304, null);
        lu8Var.d = M0;
        lu8Var.e = true;
        ku8 ku8Var = new ku8(lu8Var, activity, M0, true);
        lu8Var.c = ku8Var;
        ku8Var.setContentDescription(kh6.M0(2131745304, null));
        lu8Var.addView(lu8Var.c, k1f.c(-2.0f, -2));
        lu8Var.e();
        this.c1 = lu8Var;
        lu8Var.setVisibility(8);
        this.c1.setOnClickListener(new rib(this, (byte) 13));
        this.n0.addView(this.c1, k1f.e(-1, 52, 23));
        wdc wdcVar = new wdc(activity);
        this.q1 = wdcVar;
        wdcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, k1f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        mu8 mu8Var = new mu8(activity, i, g83Var);
        this.p1 = mu8Var;
        this.i0.addView(mu8Var, k1f.e(-1, -1, dv7.D1));
        m0(false);
    }

    public static gkb D(Activity activity, int i) {
        gkb gkbVar = H2;
        if (gkbVar != null && (gkbVar.b != activity || gkbVar.c != i)) {
            gkbVar.p(false);
            gkbVar = null;
            H2 = null;
        }
        if (gkbVar != null) {
            return gkbVar;
        }
        gkb gkbVar2 = new gkb(activity, i);
        H2 = gkbVar2;
        return gkbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = k10.e(context, R.drawable.story_camera);
        int M = bm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new pjb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        gkb gkbVar = H2;
        if (gkbVar != null) {
            gkbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        pgb pgbVar = this.L1;
        if (pgbVar != null) {
            return pgbVar.r();
        }
        return 1;
    }

    public final String B() {
        ljb ljbVar = this.C0;
        if (ljbVar == null || ljbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.v2.get(this.u2);
    }

    public final gt3 C() {
        if (this.O0 == null) {
            gt3 gt3Var = new gt3(this.b);
            this.O0 = gt3Var;
            this.l0.addView(gt3Var, k1f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        ljb ljbVar = this.C0;
        if (ljbVar == null || ljbVar.getCameraSession() == null) {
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
            ia9 ia9Var = new ia9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
            this.i1 = ia9Var;
            ia9Var.h = true;
            pgb pgbVar = this.L1;
            byte b = 0;
            if (pgbVar == null || !pgbVar.y0) {
                ia9Var.L(0);
                this.i1.I(0);
            } else {
                ia9Var.I(35);
                this.i1.L(36);
            }
            this.i1.a0 = true;
            int w0 = nwb.w0(nwb.J9, this.a);
            this.i1.M(w0, "Sunny");
            this.i1.M(w0, "Path 6");
            this.i1.M(w0, "Path");
            this.i1.M(w0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(nwb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new qib(this, b));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, k1f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        kjb kjbVar = this.w1;
        if (kjbVar == null) {
            return;
        }
        this.w2 = null;
        kjbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-bm.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(bm.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-bm.M(32.0f));
        this.w1.setVisibility(8);
    }

    public final boolean H() {
        return !this.b2 && (this.B0.i() ? this.B0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        tx4 tx4Var;
        if (this.X || (tx4Var = this.N0) == null) {
            return false;
        }
        return tx4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) bm.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m)));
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
        pgb pgbVar;
        pgb pgbVar2;
        l61 l61Var;
        qua quaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        pgb pgbVar3;
        pgb pgbVar4;
        pgb pgbVar5;
        pgb pgbVar6;
        ljb ljbVar;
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
        lu8 lu8Var = this.c1;
        if (lu8Var != null) {
            lu8Var.b(i == 1, z);
        }
        en2 en2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !en2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !en2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || en2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        ujb ujbVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (ljbVar = this.C0) == null || !ljbVar.a || en2Var.e || ujbVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || en2Var.e) ? false : true, z);
        m0(z);
        qs3 qs3Var = this.f1;
        k91 k91Var = this.k1;
        la9 la9Var = this.h1;
        y0c y0cVar = this.u1;
        y0c y0cVar2 = this.a1;
        l61 l61Var2 = this.v1;
        qua quaVar2 = this.q0;
        wjb wjbVar = this.d1;
        ul5 ul5Var = this.V0;
        ul5 ul5Var2 = this.U0;
        a2a a2aVar = this.E0;
        vjb vjbVar = this.Y0;
        rcb rcbVar = this.m0;
        djb djbVar = this.R0;
        zd9 zd9Var = this.P0;
        if (!z) {
            ljb ljbVar2 = this.C0;
            if (ljbVar2 != null) {
                ljbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            vjbVar.setAlpha(((i != 1 || ujbVar.i()) && i != 2) ? 0.0f : 1.0f);
            ujbVar.setAlpha((i == 0 || (i == 1 && ujbVar.i())) ? 1.0f : 0.0f);
            zd9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            zd9Var.setTranslationY(i == 0 ? 0.0f : bm.M(16.0f));
            a2aVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            djbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            djbVar.setTranslationY((i != 0 || H()) ? bm.M(16.0f) : 0.0f);
            ul5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            ul5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            rcbVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            rcbVar.setTranslationY((i == 1 || i == 2) ? 0.0f : bm.M(12.0f));
            wjbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            la9Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            k91Var.setAlpha((i != 1 || (this.P1 != 1 && ((pgbVar2 = this.L1) == null || TextUtils.isEmpty(pgbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            qs3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (pgbVar = this.L1) != null && pgbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            y0cVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            y0cVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            quaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            l61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ljb ljbVar3 = this.C0;
        if (ljbVar3 != null) {
            l61Var = l61Var2;
            quaVar = quaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(ljbVar3, (Property<ljb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            l61Var = l61Var2;
            quaVar = quaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || ujbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(vjbVar, (Property<vjb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && ujbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ujbVar, (Property<ujb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(zd9Var, (Property<zd9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : bm.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(zd9Var, (Property<zd9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(a2aVar, (Property<a2a, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(djbVar, (Property<djb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(djbVar, (Property<djb, Float>) property2, (i != 0 || H()) ? bm.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ul5Var2, (Property<ul5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ul5Var, (Property<ul5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(rcbVar, (Property<rcb, Float>) property, ((i == 1 && ((pgbVar6 = this.L1) == null || pgbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((pgbVar5 = this.L1) == null || pgbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = bm.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(rcbVar, (Property<rcb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(wjbVar, (Property<wjb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(quaVar, (Property<qua, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(l61Var, (Property<l61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(y0cVar2, (Property<y0c, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(y0cVar, (Property<y0c, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(la9Var, (Property<la9, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property, (i == 1 || (this.P1 != 1 && ((pgbVar4 = this.L1) == null || TextUtils.isEmpty(pgbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(qs3Var, (Property<qs3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (pgbVar3 = this.L1) != null && pgbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<wcd, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new hjb(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(t63.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(rcbVar, (Property<rcb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(wjbVar, (Property<wjb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(quaVar, (Property<qua, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(l61Var, (Property<l61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(y0cVar2, (Property<y0c, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(y0cVar, (Property<y0c, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(la9Var, (Property<la9, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property, (i == 1 || (this.P1 != 1 && ((pgbVar4 = this.L1) == null || TextUtils.isEmpty(pgbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(qs3Var, (Property<qs3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<wcd, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new hjb(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(t63.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        xdb xdbVar = this.h2;
        if (xdbVar != null) {
            bm.r(xdbVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new xdb(this, runnable, (byte) 26);
        vjb vjbVar = this.Y0;
        vjbVar.setAlpha(0.0f);
        vjbVar.setVisibility(0);
        vjbVar.n(this.L1, this.h2, j);
        vjbVar.q(this.L1, false);
        bm.g3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        pgb pgbVar;
        pgb pgbVar2;
        pgb pgbVar3;
        kjb kjbVar;
        pgb pgbVar4;
        kjb kjbVar2;
        kjb kjbVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            wjb wjbVar = this.d1;
            if (wjbVar != null && wjbVar.O1) {
                wjbVar.N1 = false;
                wjbVar.z(false, false);
                return false;
            }
            if (this.R1) {
                zd9 zd9Var = this.P0;
                if (zd9Var.s0) {
                    zd9Var.s0 = false;
                    zd9Var.w0 = SystemClock.elapsedRealtime();
                    zd9Var.v0 = true;
                    ((gjb) zd9Var.a).e(false);
                    zd9Var.K.c(false);
                    zd9Var.L.c(false);
                    zd9Var.M.c(false);
                    zd9Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !wjbVar.p()) {
                cjb cjbVar = this.e1;
                if (cjbVar.N) {
                    cjbVar.d(false, true);
                    return false;
                }
                tx4 tx4Var = this.N0;
                if (tx4Var != null) {
                    t7 t7Var = tx4Var.H;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (tx4Var.w.c()) {
                        bm.w1(searchField);
                        return false;
                    }
                    tx4Var.y.G(t7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (kjbVar3 = this.w1) == null || !kjbVar3.r0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    ujb ujbVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = ujbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((jn2) obj).n != null) {
                                ujbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((pgbVar2 = this.L1) == null || (!pgbVar2.n && !pgbVar2.u)) && !this.v0)) {
                        if (pgbVar2 != null && pgbVar2.g && ((kjbVar2 = this.w1) == null || !kjbVar2.l0())) {
                            pgb pgbVar5 = this.L1;
                            if (!pgbVar5.j) {
                            }
                        }
                        kjb kjbVar4 = this.w1;
                        if (kjbVar4 == null || !kjbVar4.r0()) {
                            if (this.w0 == 0 && (((this.M1 && !ujbVar.i() && (((kjbVar = this.w1) == null || !kjbVar.l0()) && ((pgbVar4 = this.L1) == null || pgbVar4.Z0 == null))) || !this.c1.h) && (((pgbVar3 = this.L1) == null || !pgbVar3.g || (!pgbVar3.n && !pgbVar3.u)) && !this.v0 && (pgbVar3 == null || !pgbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            g83 g83Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g83Var, this.b);
                            String M0 = kh6.M0(2131751363, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = kh6.M0(2131746944, null);
                            pgb pgbVar6 = this.L1;
                            if (pgbVar6 != null && !pgbVar6.g && !pgbVar6.o) {
                                alertDialog$Builder.h(kh6.M0(pgbVar6.c ? 2131744240 : 2131744072, null), new wib(this, (byte) 9));
                            }
                            pgb pgbVar7 = this.L1;
                            alertDialog$Builder.j(kh6.M0((pgbVar7 == null || !pgbVar7.c || pgbVar7.g) ? 2131751364 : 2131744273, null), new wib(this, (byte) 10));
                            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                            deVar.show();
                            View d = deVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = nwb.q7;
                                lxb.X((TextView) d, i2, g83Var);
                                pg0 Y = nwb.Y(vo2.o(nwb.w0(i2, g83Var), 51), 6, 6);
                                hxb g = lxb.g(i2, 51);
                                d.setBackground(Y);
                                lxb.j(d, Y, null, g, g83Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (pgbVar = this.L1) == null || pgbVar.b0) {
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
        zd9 zd9Var = this.P0;
        if (i == 0) {
            u(false);
            zd9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        wjb wjbVar = this.d1;
        rcb rcbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            rcbVar.setVisibility(i2 == 1 ? 0 : 8);
            wjbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        bpc bpcVar = this.b1;
        vjb vjbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            rcbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            vjbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            wdc wdcVar = this.q1;
            wdcVar.setAlpha(0.0f);
            wdcVar.setVisibility(8);
            bpcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        ug8 ug8Var = this.D1;
        if (i2 == 1) {
            pgb pgbVar = this.L1;
            if (pgbVar == null || !pgbVar.n) {
                t();
                G();
            }
            if (ug8Var != null) {
                ug8Var.setAllowTouch(false);
            }
            vjbVar.x(2, false);
            vjbVar.x(3, false);
            vjbVar.x(4, false);
            vjbVar.x(5, false);
            vjbVar.x(7, false);
            pgb pgbVar2 = this.L1;
            j = 0;
            bpcVar.setVisibility((pgbVar2 == null || pgbVar2.h0 < 30000) ? 8 : 0);
            rcbVar.setAlpha(1.0f);
            rcbVar.setTranslationY(0.0f);
            pgb pgbVar3 = this.L1;
            wjbVar.setVisibility((pgbVar3 == null || pgbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            gt3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            ed3 ed3Var = C.h;
            if (ed3Var != null) {
                bm.r(ed3Var);
            }
            ed3 ed3Var2 = new ed3(C, (byte) 20);
            C.h = ed3Var2;
            bm.g3(ed3Var2, 3500L);
            zd9Var.h();
        }
        this.W1 = false;
        if (ug8Var != null) {
            ug8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (wjbVar != null) {
            wjbVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            dy6.d0(i4).D(0);
            dy6.d0(i4).Y0(false, true, false, 0);
            dy6.d0(i4).Y0(false, true, false, 2);
            reb O1 = xi7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            xi7.s1(i4).O1().T();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0652  */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i, int i2) {
        ujb ujbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        pgb pgbVar;
        boolean z;
        String str2;
        y0c y0cVar;
        cjb cjbVar;
        wz5 wz5Var;
        boolean z2;
        ug8 ug8Var;
        yl5 yl5Var;
        kjb kjbVar;
        yl5 yl5Var2;
        pgb pgbVar2;
        long j;
        pgb pgbVar3;
        File file;
        t0c t0cVar;
        la9 la9Var;
        CharSequence charSequence2;
        boolean z3;
        pgb pgbVar4;
        uy n;
        pgb pgbVar5;
        cnc textureView;
        pgb pgbVar6;
        ujb ujbVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            zd9 zd9Var = this.P0;
            zd9Var.setVisibility(0);
            if (zd9Var != null) {
                zd9Var.g(false);
            }
            this.R0.setVisibility(0);
            wcd wcdVar = this.W0;
            wcdVar.setVisibility(0);
            wcdVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            pgb pgbVar7 = this.L1;
            if (pgbVar7 != null) {
                pgbVar7.i(false);
                this.L1 = null;
            }
            if (ujbVar2 != null) {
                ujbVar2.b();
                zd9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new pib(this, (byte) 11));
            gt3 gt3Var = this.O0;
            if (gt3Var != null) {
                gt3Var.setVisibility(8);
            }
            this.X0.f(true);
            yl5 yl5Var3 = this.m1;
            if (yl5Var3 != null) {
                yl5Var3.f(true);
            }
        }
        y0c y0cVar2 = this.a1;
        rcb rcbVar = this.m0;
        la9 la9Var2 = this.h1;
        lu8 lu8Var = this.c1;
        vjb vjbVar = this.Y0;
        wjb wjbVar = this.d1;
        qua quaVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            pgb pgbVar8 = i2 == 1 ? this.L1 : null;
            qs3 qs3Var = this.f1;
            qs3Var.setEntry(pgbVar8);
            int i5 = this.P1;
            ujbVar = ujbVar2;
            k91 k91Var = this.k1;
            if (i5 == 1) {
                la9Var2.setVisibility(0);
                pgb pgbVar9 = this.L1;
                f0(pgbVar9 != null && pgbVar9.Y, false);
                k91Var.setVisibility(0);
                vjbVar.x(-9982, false);
                ((nn8) k91Var.c).a(vjbVar.j(), false);
                quaVar.setRightPadding(bm.M(144.0f));
                r8 = 0;
            } else {
                pgb pgbVar10 = this.L1;
                if (pgbVar10 == null || TextUtils.isEmpty(pgbVar10.y)) {
                    r8 = 0;
                    quaVar.setRightPadding(bm.M(48.0f));
                } else {
                    la9Var2.setVisibility(8);
                    r8 = 0;
                    k91Var.setVisibility(0);
                    ((nn8) k91Var.c).a(true, false);
                    quaVar.setRightPadding(bm.M(48.0f));
                }
            }
            qs3Var.setVisibility(r8);
            pgb pgbVar11 = this.L1;
            if (pgbVar11 == null || !pgbVar11.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            lu8Var.setVisibility(r8);
            vjbVar.setVisibility(r8);
            pgb pgbVar12 = this.L1;
            wjbVar.setVisibility(((pgbVar12 == null || pgbVar12.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            pgb pgbVar13 = this.L1;
            layoutParams.bottomMargin = bm.M(((pgbVar13 == null || pgbVar13.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            rcbVar.setVisibility(0);
            rcbVar.clearFocus();
            pgb pgbVar14 = this.L1;
            wjbVar.A(pgbVar14 == null ? 86400 : pgbVar14.I0, false);
            wjbVar.setPeriodVisible(!xi7.s1(i4).N3() && ((pgbVar = this.L1) == null || !pgbVar.g));
            pgb pgbVar15 = this.L1;
            wjbVar.setHasRoundVideo((pgbVar15 == null || pgbVar15.o0 == null) ? false : true);
            if (wjbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                pgb pgbVar16 = this.L1;
                if (pgbVar16 == null || !pgbVar16.n) {
                    i3 = i4;
                    charSequence = "";
                    wjbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = pgbVar16.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = bkc.r(xi7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        pgb pgbVar17 = this.L1;
                        append = new SpannableStringBuilder(pa7.i6()).append((CharSequence) " ").append((CharSequence) r);
                        pgbVar17.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = xi7.s1(i4).M0(Long.valueOf(-gi3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        pgb pgbVar18 = this.L1;
                        append = new SpannableStringBuilder(pa7.i6()).append((CharSequence) " ").append(charSequence3);
                        pgbVar18.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(kh6.M0(2131744325, null));
                        i3 = i4;
                        spannableString.setSpan(new i97((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    wjbVar.v(append, str);
                }
            }
            pgb pgbVar19 = this.L1;
            boolean z4 = (pgbVar19 != null && pgbVar19.v() && this.L1.t()) ? false : true;
            boolean z5 = y0cVar2.k0;
            y0cVar2.k0 = z4;
            y0cVar2.j0.f(z4, true);
            y0cVar2.invalidate();
        } else {
            ujbVar = ujbVar2;
            i3 = i4;
            charSequence = "";
        }
        l61 l61Var = this.v1;
        y0c y0cVar3 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            quaVar.setVisibility(0);
            y0cVar3.setVisibility(0);
            pgb pgbVar20 = this.L1;
            if (pgbVar20 == null || !pgbVar20.b0) {
                str2 = null;
            } else {
                str2 = null;
                quaVar.l(kh6.M0(2131746021, null), false);
            }
            rcbVar.setVisibility(0);
            l61Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            quaVar.l(kh6.M0(2131746021, str2), z);
        }
        cjb cjbVar2 = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            pgb pgbVar21 = this.L1;
            boolean z6 = (pgbVar21 == null || pgbVar21.J0 == 0) ? false : true;
            boolean z7 = pgbVar21 != null && pgbVar21.g;
            String M02 = kh6.M0(z7 ? 2131751312 : z6 ? 2131743392 : 2131747920, null);
            boolean z8 = !z6;
            boolean z9 = z7;
            if (TextUtils.equals(M02, lu8Var.d) && z8 == lu8Var.e) {
                la9Var = la9Var2;
            } else {
                lu8Var.removeView(lu8Var.c);
                la9Var = la9Var2;
                Context context = lu8Var.getContext();
                lu8Var.d = M02;
                lu8Var.e = z8;
                ku8 ku8Var = new ku8(lu8Var, context, M02, z8);
                lu8Var.c = ku8Var;
                ku8Var.setContentDescription(M02);
                lu8Var.addView(lu8Var.c, k1f.c(-2.0f, -2));
                lu8Var.e();
            }
            y0cVar3.setVisibility(8);
            l61Var.setVisibility(8);
            if (!this.i2) {
                pgb pgbVar22 = this.L1;
                if (pgbVar22 == null || !pgbVar22.u) {
                    vjbVar.set(pgbVar22);
                } else {
                    vjbVar.l(pgbVar22);
                }
            }
            this.i2 = false;
            wjbVar.f.getEditText().setOnPremiumMenuLockClickListener(xi7.s1(i3).m5() ? null : new pib(this, (byte) 12));
            cjbVar2.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                cjbVar2.d(false, false);
                cjbVar2.c = arrayList;
                cjbVar2.d = arrayList2;
                cjbVar2.e = arrayList3;
                cjbVar2.x = new dtb(Integer.toString(arrayList.size()), 20.0f, bm.q1("fonts/num.otf"));
                cjbVar2.L = new dtb(kh6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                cjbVar2.b.h3.O(false);
                cjbVar2.setSelected(this.I1.indexOf(this.L1));
            }
            y0cVar2.setMaxCount((z6 || z9 || this.I1 != null || ((pgbVar6 = this.L1) != null && (pgbVar6.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                pgb pgbVar23 = this.L1;
                if (pgbVar23 == null || !(pgbVar23.c || pgbVar23.g || this.v0)) {
                    wjbVar.W = true;
                    charSequence2 = charSequence;
                    wjbVar.f.setText(charSequence2);
                    pgb pgbVar24 = this.L1;
                    lu8Var.d(4, pgbVar24 != null || ((!pgbVar24.u || pgbVar24.K) && !pgbVar24.v()));
                    boolean z10 = o21.a;
                    lu8Var.d(3, false);
                    if (!this.O1 && !wjbVar.o()) {
                        reb O1 = xi7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((pgbVar5 = this.L1) != null && (pgbVar5.g || pgbVar5.J0 != 0))) {
                            z3 = true;
                            lu8Var.setShareEnabled(z3);
                            pgb pgbVar25 = this.L1;
                            la9Var.setImageResource((pgbVar25 == null && pgbVar25.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            boolean z11 = false;
                            vjbVar.setVisibility(0);
                            y0cVar2.setVisibility(0);
                            quaVar.setVisibility(0);
                            quaVar.setTranslationX(0.0f);
                            pgbVar4 = this.L1;
                            if (pgbVar4 != null) {
                                if (pgbVar4.J0 != 0) {
                                    quaVar.l(charSequence2, false);
                                } else if (pgbVar4.g) {
                                    wz5Var = null;
                                    quaVar.l(kh6.M0(2131746020, null), false);
                                    y0cVar = y0cVar3;
                                    cjbVar = cjbVar2;
                                } else if (pgbVar4.u) {
                                    quaVar.l(kh6.M0(2131746018, null), false);
                                } else {
                                    if (pgbVar4.n) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i7 = i3;
                                        od0 od0Var = new od0(32.0f, i7, quaVar);
                                        quaVar.setTranslationX(-bm.M(6.0f));
                                        SpannableString spannableString2 = new SpannableString("a");
                                        spannableString2.setSpan(od0Var, 0, 1, 33);
                                        if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                            TLRPC.User X1 = xi7.s1(i7).X1(Long.valueOf(this.L1.q.user_id));
                                            od0Var.e(X1);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) bkc.r(X1));
                                            y0cVar = y0cVar3;
                                            cjbVar = cjbVar2;
                                        } else {
                                            y0cVar = y0cVar3;
                                            cjbVar = cjbVar2;
                                            TLRPC.Chat M03 = xi7.s1(i7).M0(Long.valueOf(-gi3.n(this.L1.q)));
                                            od0Var.b(M03);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                        }
                                        quaVar.l(spannableStringBuilder, false);
                                        z2 = true;
                                        wz5Var = null;
                                        if (i == z2) {
                                            wz5 wz5Var2 = wjbVar.V0;
                                            if (wz5Var2 != null) {
                                                wz5Var2.v();
                                                wjbVar.V0 = wz5Var;
                                            }
                                            this.l1.f(z2);
                                            cjb cjbVar3 = cjbVar;
                                            if (cjbVar3.N) {
                                                cjbVar3.d(false, z2);
                                            }
                                        }
                                        if (i2 == 2 && (pgbVar2 = this.L1) != null) {
                                            j = pgbVar2.e0;
                                            if (j < 0) {
                                                pgbVar2.e0 = 0L;
                                                j = 0;
                                            }
                                            this.N1 = j;
                                            long duration = vjbVar.getDuration() >= 100 ? this.L1.h0 : vjbVar.getDuration();
                                            pgbVar3 = this.L1;
                                            if (pgbVar3.h0 <= 0) {
                                                pgbVar3.h0 = duration;
                                            }
                                            file = pgbVar3.Z0;
                                            if (file == null) {
                                                file = pgbVar3.L;
                                            }
                                            String absolutePath = file.getAbsolutePath();
                                            pgb pgbVar26 = this.L1;
                                            this.u1.o(false, absolutePath, pgbVar26.h0, pgbVar26.P);
                                            pgb pgbVar27 = this.L1;
                                            float f = duration;
                                            long j2 = (long) (pgbVar27.Z * f);
                                            long j3 = (long) (pgbVar27.a0 * f);
                                            y0cVar.a1 = j2;
                                            y0cVar.b1 = j3;
                                            t0cVar = y0cVar.h;
                                            if (t0cVar != null) {
                                                t0cVar.a(true);
                                            }
                                            u7b u7bVar = new u7b(this, (byte) 3);
                                            y0cVar.setDelegate(new n19(u7bVar, (byte) 17));
                                            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                            y0cVar.setVideoLeft(max);
                                            y0cVar.setVideoRight(0.04f + max);
                                            u7bVar.a(Boolean.TRUE, Float.valueOf(max));
                                        }
                                        ug8Var = this.D1;
                                        if (ug8Var != null) {
                                            ug8Var.setAllowTouch(false);
                                        }
                                        yl5Var = this.n1;
                                        if (yl5Var != null) {
                                            yl5Var.f(true);
                                        }
                                        e41.e();
                                        if (wjbVar != null) {
                                            uc1 uc1Var = wjbVar.f;
                                            uc1Var.l();
                                            uc1Var.m(true);
                                            wjbVar.e0 = true;
                                        }
                                        if (vjbVar != 0) {
                                            vjbVar.x(8, i2 != 1);
                                        }
                                        kjbVar = this.w1;
                                        if (kjbVar != null) {
                                            kjbVar.setCoverPreview(i2 != 1);
                                        }
                                        yl5Var2 = this.o1;
                                        if (yl5Var2 != null) {
                                            yl5Var2.f(true);
                                        }
                                        ujbVar.setPreview(i2 != 1 && ujbVar.i());
                                    }
                                    z11 = false;
                                }
                                y0cVar = y0cVar3;
                                cjbVar = cjbVar2;
                                z2 = true;
                                wz5Var = null;
                                if (i == z2) {
                                }
                                if (i2 == 2) {
                                    j = pgbVar2.e0;
                                    if (j < 0) {
                                    }
                                    this.N1 = j;
                                    if (vjbVar.getDuration() >= 100) {
                                    }
                                    pgbVar3 = this.L1;
                                    if (pgbVar3.h0 <= 0) {
                                    }
                                    file = pgbVar3.Z0;
                                    if (file == null) {
                                    }
                                    String absolutePath2 = file.getAbsolutePath();
                                    pgb pgbVar262 = this.L1;
                                    this.u1.o(false, absolutePath2, pgbVar262.h0, pgbVar262.P);
                                    pgb pgbVar272 = this.L1;
                                    float f2 = duration;
                                    long j22 = (long) (pgbVar272.Z * f2);
                                    long j32 = (long) (pgbVar272.a0 * f2);
                                    y0cVar.a1 = j22;
                                    y0cVar.b1 = j32;
                                    t0cVar = y0cVar.h;
                                    if (t0cVar != null) {
                                    }
                                    u7b u7bVar2 = new u7b(this, (byte) 3);
                                    y0cVar.setDelegate(new n19(u7bVar2, (byte) 17));
                                    float max2 = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                    y0cVar.setVideoLeft(max2);
                                    y0cVar.setVideoRight(0.04f + max2);
                                    u7bVar2.a(Boolean.TRUE, Float.valueOf(max2));
                                }
                                ug8Var = this.D1;
                                if (ug8Var != null) {
                                }
                                yl5Var = this.n1;
                                if (yl5Var != null) {
                                }
                                e41.e();
                                if (wjbVar != null) {
                                }
                                if (vjbVar != 0) {
                                }
                                kjbVar = this.w1;
                                if (kjbVar != null) {
                                }
                                yl5Var2 = this.o1;
                                if (yl5Var2 != null) {
                                }
                                ujbVar.setPreview(i2 != 1 && ujbVar.i());
                            }
                            y0cVar = y0cVar3;
                            cjbVar = cjbVar2;
                            wz5Var = null;
                            quaVar.l(kh6.M0(2131746019, null), z11);
                        }
                    }
                    z3 = false;
                    lu8Var.setShareEnabled(z3);
                    pgb pgbVar252 = this.L1;
                    la9Var.setImageResource((pgbVar252 == null && pgbVar252.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    boolean z112 = false;
                    vjbVar.setVisibility(0);
                    y0cVar2.setVisibility(0);
                    quaVar.setVisibility(0);
                    quaVar.setTranslationX(0.0f);
                    pgbVar4 = this.L1;
                    if (pgbVar4 != null) {
                    }
                    y0cVar = y0cVar3;
                    cjbVar = cjbVar2;
                    wz5Var = null;
                    quaVar.l(kh6.M0(2131746019, null), z112);
                } else {
                    if (pgbVar23.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    pgb pgbVar28 = this.L1;
                    if (pgbVar28.K && pgbVar28.a1 != null && (textureView = vjbVar.getTextureView()) != null) {
                        textureView.setDelegate(new wib(this, (byte) 2));
                    }
                    wjbVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            pgb pgbVar242 = this.L1;
            lu8Var.d(4, pgbVar242 != null || ((!pgbVar242.u || pgbVar242.K) && !pgbVar242.v()));
            boolean z102 = o21.a;
            lu8Var.d(3, false);
            if (!this.O1) {
                reb O12 = xi7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z3 = true;
                lu8Var.setShareEnabled(z3);
                pgb pgbVar2522 = this.L1;
                la9Var.setImageResource((pgbVar2522 == null && pgbVar2522.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                boolean z1122 = false;
                vjbVar.setVisibility(0);
                y0cVar2.setVisibility(0);
                quaVar.setVisibility(0);
                quaVar.setTranslationX(0.0f);
                pgbVar4 = this.L1;
                if (pgbVar4 != null) {
                }
                y0cVar = y0cVar3;
                cjbVar = cjbVar2;
                wz5Var = null;
                quaVar.l(kh6.M0(2131746019, null), z1122);
            }
            z3 = false;
            lu8Var.setShareEnabled(z3);
            pgb pgbVar25222 = this.L1;
            la9Var.setImageResource((pgbVar25222 == null && pgbVar25222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            boolean z11222 = false;
            vjbVar.setVisibility(0);
            y0cVar2.setVisibility(0);
            quaVar.setVisibility(0);
            quaVar.setTranslationX(0.0f);
            pgbVar4 = this.L1;
            if (pgbVar4 != null) {
            }
            y0cVar = y0cVar3;
            cjbVar = cjbVar2;
            wz5Var = null;
            quaVar.l(kh6.M0(2131746019, null), z11222);
        } else {
            y0cVar = y0cVar3;
            cjbVar = cjbVar2;
            wz5Var = null;
        }
        z2 = true;
        if (i == z2) {
        }
        if (i2 == 2) {
        }
        ug8Var = this.D1;
        if (ug8Var != null) {
        }
        yl5Var = this.n1;
        if (yl5Var != null) {
        }
        e41.e();
        if (wjbVar != null) {
        }
        if (vjbVar != 0) {
        }
        kjbVar = this.w1;
        if (kjbVar != null) {
        }
        yl5Var2 = this.o1;
        if (yl5Var2 != null) {
        }
        ujbVar.setPreview(i2 != 1 && ujbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            tjb tjbVar = this.i0;
            tjbVar.setAlpha(1.0f);
            tjbVar.setTranslationX(0.0f);
            tjbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        pib pibVar = this.y2;
        if (pibVar != null) {
            pibVar.run();
            this.y2 = null;
        } else {
            P();
        }
        pgb pgbVar = this.L1;
        if (pgbVar != null) {
            if (pgbVar.n) {
                t();
                G();
                r();
            } else if (pgbVar.u) {
                if (pgbVar.K) {
                    this.Y0.t(pgbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        qi9 qi9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new pib(this, (byte) 8);
            }
        }
        wjb wjbVar = this.d1;
        if (wjbVar != null) {
            wjbVar.f.v();
        }
        zd9 zd9Var = this.P0;
        if (zd9Var != null) {
            zd9Var.h();
        }
        byte b = 1;
        mu8 mu8Var = this.p1;
        if (mu8Var != null) {
            reb O1 = xi7.s1(mu8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(njc.h(O1.a).n);
            mu8Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            mu8Var.c.invalidate();
        }
        kjb kjbVar = this.w1;
        if (kjbVar != null && (qi9Var = kjbVar.o0.d) != null) {
            qi9Var.postRunnable(qi9Var.x);
        }
        vjb vjbVar = this.Y0;
        if (vjbVar != null) {
            vjbVar.x(0, false);
        }
        lt3 lt3Var = xi7.s1(this.c).O1().w;
        if (lt3Var.c || lt3Var.d) {
            return;
        }
        lt3Var.d = true;
        ht3 ht3Var = new ht3(lt3Var, b);
        ml7 a0 = ml7.a0(lt3Var.a);
        a0.a.b(new bg7((Object) a0, z, (Object) ht3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        kjb kjbVar;
        rjb rjbVar;
        sjb sjbVar;
        kjb kjbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (kjbVar2 = this.w1) != null) {
            kjbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (kjbVar = this.w1) != null) {
            kjbVar.D0.setLayerType(0, null);
        }
        ug8 ug8Var = this.D1;
        if (ug8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            ug8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            rjb rjbVar2 = this.s1;
            if (rjbVar2 != null) {
                rjbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (rjbVar = this.s1) != null) {
            rjbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            rjb rjbVar3 = this.s1;
            rjbVar3.y = null;
            r53 r53Var = rjbVar3.f;
            r53Var.M = null;
            r53Var.d = null;
            r53Var.K = false;
            rjbVar3.d.setVisibility(8);
            rjbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            sjb sjbVar2 = this.t1;
            if (sjbVar2 != null) {
                sjbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (sjbVar = this.t1) == null) {
            return;
        }
        sjbVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        sjb sjbVar3 = this.t1;
        sjbVar3.b = null;
        r53 r53Var2 = sjbVar3.h;
        r53Var2.M = null;
        r53Var2.d = null;
        r53Var2.K = false;
        sjbVar3.e.setVisibility(8);
        sjbVar3.setVisibility(8);
    }

    public final void R(akb akbVar) {
        uy n;
        fkb fkbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (xi7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (fkbVar = this.n) != null && fkbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, fkbVar, layoutParams);
            windowManager.addView(fkbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = xi7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (akbVar != null) {
            this.G = akbVar;
            this.K = akbVar.a;
            rectF.set(akbVar.c);
            this.H = akbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        yjb yjbVar = this.r;
        yjbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        yjbVar.setTranslationX(0.0f);
        yjbVar.setTranslationY(0.0f);
        yjbVar.b(0.0f);
        yjbVar.setScaleX(1.0f);
        yjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        e(1.0f, true, new pib(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(zjb zjbVar, pgb pgbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (xi7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = pgbVar;
        this.P1 = pgbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (zjbVar != null) {
            this.G = zjbVar;
            this.K = zjbVar.a;
            rectF.set(zjbVar.c);
            this.H = zjbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        yjb yjbVar = this.r;
        yjbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        yjbVar.setTranslationX(0.0f);
        yjbVar.setTranslationY(0.0f);
        yjbVar.b(0.0f);
        yjbVar.setScaleX(1.0f);
        yjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        pgb pgbVar2 = this.L1;
        if (pgbVar2 != null) {
            this.d1.setText(pgbVar2.C0);
        }
        K(new pib(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        wz5 wz5Var;
        byte b = 1;
        vjb vjbVar = this.Y0;
        if (vjbVar != null) {
            vjbVar.x(4, true);
        }
        wjb wjbVar = this.d1;
        if (wjbVar != null && (wz5Var = wjbVar.V0) != null) {
            wz5Var.v();
            wjbVar.V0 = null;
        }
        ys8 ys8Var = new ys8((e) new mjb(this, (byte) 1), 14, false);
        ys8Var.setOnDismissListener(new zib(this, b));
        ys8Var.show();
    }

    public final void U(zjb zjbVar, pgb pgbVar) {
        uy n;
        fkb fkbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (xi7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (fkbVar = this.n) != null && fkbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, fkbVar, layoutParams);
            windowManager.addView(fkbVar, layoutParams);
            g0();
        }
        this.L1 = pgbVar;
        mib.a(i, pgbVar);
        pgb pgbVar2 = this.L1;
        int i2 = (pgbVar2 == null || !pgbVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = pgbVar2 != null && pgbVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = xi7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (zjbVar != null) {
            this.G = zjbVar;
            this.K = zjbVar.a;
            rectF.set(zjbVar.c);
            this.H = zjbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        yjb yjbVar = this.r;
        yjbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        yjbVar.setTranslationX(0.0f);
        yjbVar.setTranslationY(0.0f);
        yjbVar.b(0.0f);
        yjbVar.setScaleX(1.0f);
        yjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        pgb pgbVar3 = this.L1;
        if (pgbVar3 != null) {
            this.d1.setText(pgbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new pib(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        si9 si9Var = this.x1;
        if (si9Var != null) {
            si9Var.bringToFront();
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
        wdc wdcVar = this.q1;
        if (wdcVar != null) {
            wdcVar.bringToFront();
        }
        ug8 ug8Var = this.D1;
        if (ug8Var != null) {
            ug8Var.bringToFront();
        }
        mg8 mg8Var = this.F1;
        if (mg8Var != null) {
            mg8Var.bringToFront();
        }
        og8 og8Var = this.G1;
        if (og8Var != null) {
            og8Var.bringToFront();
        }
        mu8 mu8Var = this.p1;
        if (mu8Var != null) {
            mu8Var.bringToFront();
        }
        hd1 hd1Var = this.r1;
        if (hd1Var != null) {
            hd1Var.bringToFront();
        }
    }

    public final void W(pgb pgbVar, boolean z) {
        pgb pgbVar2;
        boolean z2;
        if (pgbVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? pgbVar.O0 : pgbVar.N0;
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
        bm.n0 = true;
        view.draw(canvas);
        bm.n0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        cnc textureView = this.Y0.getTextureView();
        if (pgbVar.K && !pgbVar.u && textureView != null) {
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
        File file2 = pgbVar.Q0;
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
                mf4.g(e, true);
            }
        }
        File file3 = pgbVar.P0;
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
                mf4.g(e2, true);
            }
        }
        kjb kjbVar = this.w1;
        if (kjbVar != null && kjbVar.r0 != null) {
            canvas.save();
            canvas.scale(f, f);
            kjb kjbVar2 = this.w1;
            kjbVar2.i0 = true;
            s48 s48Var = kjbVar2.r0;
            s48Var.a = true;
            s48Var.draw(canvas);
            kjb kjbVar3 = this.w1;
            kjbVar3.r0.a = false;
            kjbVar3.i0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = pgb.w(this.c, "jpg");
        if (z) {
            pgbVar2 = pgbVar;
            z2 = z;
            Utilities.g.b(new vg7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) pgbVar2, (byte) 22));
        } else {
            pgbVar2 = pgbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                mf4.g(e3, true);
            }
        }
        if (!z2) {
            pgbVar2.N0 = w;
        }
        pgbVar2.b1 = createScaledBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    public final void X() {
        uy n;
        ?? r17;
        int i;
        kib kibVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (kibVar != null) {
            kibVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        gy0 gy0Var = gy0.E;
        if (z) {
            qs3 qs3Var = this.f1;
            qs3Var.getClass();
            qs3Var.c(kh6.N0("VideoConvertFail"));
            gy0Var.a();
            ku8 ku8Var = this.c1.c;
            int i2 = -this.V1;
            this.V1 = i2;
            bm.D3(i2, ku8Var, null);
            return;
        }
        wjb wjbVar = this.d1;
        if (wjbVar != null && wjbVar.o()) {
            gy0Var.a();
            io ioVar = wjbVar.w;
            int i3 = -this.V1;
            this.V1 = i3;
            bm.D3(i3, ioVar, null);
            wjbVar.e();
            return;
        }
        pgb pgbVar = this.L1;
        int i4 = this.c;
        byte b = 0;
        if ((pgbVar == null || (!pgbVar.g && pgbVar.J0 == 0)) && (n = xi7.s1(i4).g0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = xi7.s1(i4).m5();
        g83 g83Var = this.a;
        boolean z2 = true;
        if (wjbVar != null && !this.L1.D0) {
            CharSequence text = wjbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((gvb[]) spannable.getSpans(0, text.length(), gvb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new m41(this.n, g83Var).Q(R.raw.voip_invite, 36, bm.Q2(kh6.M0(2131744168, null), nwb.Xc, 0, new ajb(this, (byte) 2), g83Var)).k(true);
                    int i5 = -this.V1;
                    this.V1 = i5;
                    bm.D3(i5, wjbVar, null);
                    return;
                }
            }
        }
        pgb pgbVar2 = this.L1;
        if (pgbVar2.g || pgbVar2.J0 != 0) {
            pgbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            pgbVar2.v0 = xi7.s1(i4).j1(this.O);
        }
        vjb vjbVar = this.Y0;
        vjbVar.x(3, true);
        kib kibVar2 = new kib(this.b, this.L1.I0, g83Var);
        kibVar2.M0(this.L1.E0);
        kibVar2.L0(this.L1.v0);
        kibVar2.v1 = this.N;
        kibVar2.K1 = new rib(this, (byte) 15);
        kibVar2.z0(!this.B0.i());
        ArrayList arrayList = this.J1;
        kibVar2.I0(arrayList == null ? this.L1.r() : arrayList.size());
        kibVar2.G0(false);
        CharSequence text2 = wjbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (zgc zgcVar : (zgc[]) ((Spanned) text2).getSpans(0, text2.length(), zgc.class)) {
                if (zgcVar != null) {
                    try {
                        TLRPC.User X1 = xi7.s1(i4).X1(Long.valueOf(Long.parseLong(zgcVar.getURL())));
                        if (X1 != null && !bkc.D(X1) && bkc.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(bkc.p(X1));
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (text2 != null) {
            int i6 = 0;
            int i7 = -1;
            while (i6 < text2.length()) {
                char charAt = text2.charAt(i6);
                boolean z3 = z2;
                if (charAt == '@') {
                    i7 = i6 + 1;
                } else if (charAt == ' ') {
                    if (i7 != -1) {
                        String charSequence = text2.subSequence(i7, i6).toString();
                        TLObject c2 = xi7.s1(i4).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !bkc.D(user)) {
                                i = i4;
                                if (user.id != 777000 && !bkc.B(user) && !arrayList2.contains(charSequence)) {
                                    arrayList2.add(charSequence);
                                }
                                i7 = -1;
                                i6++;
                                i4 = i;
                                z2 = z3;
                            }
                        }
                    }
                    i = i4;
                    i7 = -1;
                    i6++;
                    i4 = i;
                    z2 = z3;
                }
                i = i4;
                i6++;
                i4 = i;
                z2 = z3;
            }
            int i8 = i4;
            boolean z4 = z2;
            r17 = z4;
            if (i7 != -1) {
                String charSequence2 = text2.subSequence(i7, text2.length()).toString();
                TLObject c22 = xi7.s1(i8).c2(charSequence2);
                r17 = z4;
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    r17 = z4;
                    if (!user2.bot) {
                        r17 = z4;
                        if (!bkc.D(user2)) {
                            r17 = z4;
                            if (user2.id != 777000) {
                                r17 = z4;
                                if (!bkc.B(user2)) {
                                    r17 = z4;
                                    if (!arrayList2.contains(charSequence2)) {
                                        arrayList2.add(charSequence2);
                                        r17 = z4;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            r17 = 1;
        }
        kibVar2.I1 = arrayList2;
        kibVar2.M1 = new rib(this, (byte) 16);
        kibVar2.N1 = new rib(this, (byte) 17);
        kibVar2.J1 = new wib(this, (byte) 11);
        this.r0 = kibVar2;
        pgb pgbVar3 = this.L1;
        if (pgbVar3.K) {
            if (vjbVar != null && !pgbVar3.f0 && this.g0 != 2) {
                pgbVar3.e0 = vjbVar.getCurrentPosition();
                rib ribVar = new rib(this, (byte) 18);
                si9 si9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = vjbVar;
                viewArr[r17] = si9Var;
                viewArr[2] = view;
                vjbVar.g(ribVar, viewArr);
            }
            kib kibVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            pib pibVar = new pib(this, (byte) 28);
            if (bitmap != null) {
                kibVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            kibVar3.R1 = bitmapDrawable;
            kibVar3.S1 = pibVar;
            ts1 ts1Var = kibVar3.h1;
            if (ts1Var != null) {
                for (View view2 : ts1Var.getViewPages()) {
                    if (view2 instanceof fib) {
                        fib fibVar = (fib) view2;
                        fibVar.h(false);
                        fibVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new zib(this, b));
        this.r0.show();
    }

    public final void Y(bkb bkbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (bkbVar != null) {
            this.G = bkbVar;
            this.K = bkbVar.a;
            rectF.set(bkbVar.c);
            this.H = bkbVar.b;
        } else {
            this.G = null;
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, dv7.w1);
        return false;
    }

    public final void a0(boolean z) {
        if (!this.x2 || z) {
            this.t2 = false;
            Activity activity = this.b;
            if (activity != null) {
                boolean z2 = activity.checkSelfPermission("android.permission.CAMERA") != 0;
                this.t2 = z2;
                if (z2) {
                    Drawable mutate = activity.getResources().getDrawable(R.drawable.story_camera).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    zo2 zo2Var = new zo2(new ColorDrawable(-14540254), mutate);
                    int M = bm.M(64.0f);
                    int M2 = bm.M(64.0f);
                    zo2Var.e = M;
                    zo2Var.f = M2;
                    this.B0.setCameraThumb(zo2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = nwb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, nwb.x0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder V2 = bm.V2(kh6.M0(2131746974, null));
                        de deVar = alertDialog$Builder.a;
                        deVar.U = V2;
                        alertDialog$Builder.j(kh6.M0(2131746966, null), new wib(this, (byte) 5));
                        alertDialog$Builder.g(kh6.M0(2131751730, null), null);
                        deVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, dv7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new pib(this, (byte) 15));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = by4.a().c;
        bjb bjbVar = this.A2;
        if (!arrayList.contains(bjbVar)) {
            arrayList.add(bjbVar);
        }
        int i = this.c;
        dv7.f(i).a(this, dv7.D5);
        dv7.f(i).a(this, dv7.e3);
    }

    public final void b0(Runnable runnable) {
        ljb ljbVar = this.C0;
        if (ljbVar == null || ljbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new n0b((Object) this, (Object) this.C0.getTextureView().getBitmap(), (Object) runnable, (byte) 24));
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
        yjb yjbVar = this.r;
        float f = yjbVar.a;
        float f2 = yjbVar.b;
        yjbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new rz1(this, f, f2, (byte) 7));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(t63.h);
        this.k2.addListener(new ijb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new jjb(this, (byte) 1)).setListener(new nx((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(t63.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        gt3 gt3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            tx4 tx4Var = this.N0;
            byte b = 0;
            if (tx4Var == null) {
                if (z) {
                    s(false);
                }
                tx4Var = this.N0;
                if (tx4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (tx4Var.V) {
                this.r2 = new sib(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            fya fyaVar = this.p2;
            if (fyaVar != null) {
                fyaVar.d();
                this.p2 = null;
            }
            tx4 tx4Var2 = this.N0;
            if (tx4Var2 == null) {
                if (z) {
                    s(false);
                }
                tx4Var2 = this.N0;
                if (tx4Var2 == null) {
                    return;
                }
            }
            tx4Var2.L = false;
            if (z && (gt3Var = this.O0) != null) {
                gt3Var.a(false);
            }
            yjb yjbVar = this.r;
            if (yjbVar != null) {
                yjbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            fkb fkbVar = this.n;
            float height = z ? 0.0f : (fkbVar.getHeight() - this.N0.h()) + (bm.n * 2.5f);
            fkbVar.getHeight();
            tx4 tx4Var3 = this.N0;
            tx4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                fya fyaVar2 = new fya(tx4Var3, fya.p, height);
                this.p2 = fyaVar2;
                fyaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new w32(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new xib(this, b));
                this.o2.addListener(new ijb(this, b2));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(t63.h);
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
            mf4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // zu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uy n;
        if (i == dv7.D5) {
            zd9 zd9Var = this.P0;
            if (zd9Var == null || this.W1) {
                return;
            }
            zd9Var.h();
            return;
        }
        if (i == dv7.e3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = xi7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
                    pgb pgbVar = this.L1;
                    if (pgbVar == null || pgbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                reb O1 = xi7.s1(i3).O1();
                int A = A();
                uy n2 = O1.n();
                if (n2 != null) {
                    if (n2.a(O1.a, A)) {
                        pgb pgbVar2 = this.L1;
                        if (pgbVar2 != null) {
                            if (!pgbVar2.g) {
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
        yjb yjbVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            yjbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        dv7.e().k(dv7.l1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new xib(this, b));
        this.F.addListener(new wn4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(t63.h);
        } else if (f > 0.0f || yjbVar.a < bm.M(20.0f)) {
            this.F.setDuration(300L);
            this.F.setInterpolator(new fb4((byte) 1));
        } else if (f >= 0.0f || !this.P) {
            this.F.setDuration(400L);
            this.F.setInterpolator(t63.h);
        } else {
            this.F.setDuration(200L);
            this.F.setInterpolator(t63.h);
            this.P = false;
        }
        this.F.start();
    }

    public final void e0(String str) {
        int i;
        c2c c2cVar = this.F0;
        c2cVar.clearAnimation();
        ljb ljbVar = this.C0;
        if ((ljbVar != null && ljbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(c2cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                c2cVar.setContentDescription(kh6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            c2cVar.setContentDescription(kh6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                c2cVar.setContentDescription(kh6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            c2cVar.setContentDescription(kh6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (c2cVar.n != i) {
            c2cVar.n = i;
            ValueAnimator valueAnimator = c2cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                c2cVar.r = null;
            }
            c2cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(c2cVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        en2 en2Var;
        if (z) {
            yl5 yl5Var = this.m1;
            if (yl5Var != null) {
                yl5Var.f(true);
            }
            yl5 yl5Var2 = this.n1;
            if (yl5Var2 != null) {
                yl5Var2.f(true);
            }
            yl5 yl5Var3 = this.l1;
            if (yl5Var3 != null) {
                yl5Var3.f(true);
            }
            yl5 yl5Var4 = this.X0;
            if (yl5Var4 != null) {
                yl5Var4.f(true);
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
        djb djbVar = this.R0;
        ul5 ul5Var = this.V0;
        ul5 ul5Var2 = this.U0;
        if (!z2) {
            ul5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            ul5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : bm.M(16.0f));
            ul5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            ul5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : bm.M(16.0f));
            djbVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            djbVar.setTranslationY((z || this.g0 != 0 || H()) ? bm.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ul5Var2, (Property<ul5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(ul5Var2, (Property<ul5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : bm.M(16.0f)), ObjectAnimator.ofFloat(ul5Var, (Property<ul5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(ul5Var, (Property<ul5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : bm.M(16.0f)), ObjectAnimator.ofFloat(djbVar, (Property<djb, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(djbVar, (Property<djb, Float>) property2, (z || this.g0 != 0 || H()) ? bm.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(t63.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        ia9 ia9Var = this.g1;
        if (ia9Var == null) {
            ia9 ia9Var2 = new ia9(R.raw.media_mute_unmute, bm.M(28.0f), bm.M(28.0f), true, null);
            this.g1 = ia9Var2;
            ia9Var2.G *= 1.5f;
            ia9Var = ia9Var2;
        }
        this.h1.setAnimation(ia9Var);
        ia9 ia9Var3 = this.g1;
        if (!z2) {
            ia9Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (ia9Var3.b0 > 20) {
                ia9Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
            return;
        }
        int i = ia9Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        ia9Var3.L(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        pgb pgbVar;
        Runnable runnable2;
        vjb vjbVar;
        wg8 wg8Var = this.C1;
        if (wg8Var == null || (pgbVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        pgbVar.j |= wg8Var.a();
        pgb pgbVar2 = this.L1;
        wg8 wg8Var2 = this.C1;
        File file = pgbVar2.Z0;
        if (file != null) {
            file.delete();
            pgbVar2.Z0 = null;
        }
        ju6 savedFilterState = wg8Var2.getSavedFilterState();
        pgbVar2.a1 = savedFilterState;
        if (pgbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = wg8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = pgbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, pgbVar2.k0 / 2.0f, pgbVar2.l0 / 2.0f);
                    matrix.postRotate(-pgbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    pgbVar2.n0.preScale(pgbVar2.k0 / createBitmap.getWidth(), pgbVar2.l0 / createBitmap.getHeight());
                    pgbVar2.k0 = createBitmap.getWidth();
                    pgbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = pgbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        pgbVar2.Z0.delete();
                    }
                    String k = pgb.k(pgbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    pgbVar2.Z0 = pgb.w(pgbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(pgbVar2.Z0));
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new nh7((Object) pgbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 18));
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
            pgb pgbVar3 = this.L1;
            if (pgbVar3.K || (vjbVar = this.Y0) == null) {
                return;
            }
            vjbVar.set(pgbVar3);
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
        tjb tjbVar = this.i0;
        if (tjbVar.getMeasuredWidth() <= 0 || tjbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, tjbVar.getMeasuredWidth() / 2.0f, tjbVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(tjbVar.getMeasuredWidth() / tjbVar.getMeasuredHeight(), tjbVar.getMeasuredHeight() / tjbVar.getMeasuredWidth(), tjbVar.getMeasuredWidth() / 2.0f, tjbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / tjbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / tjbVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(tjbVar.getMeasuredWidth() / this.L1.i0, tjbVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(uy uyVar, boolean z) {
        if (this.B2) {
            return;
        }
        njb njbVar = new njb(uyVar.b(), this.c, null, this.b, new mjb(this, (byte) 0));
        njbVar.O1 = A();
        njbVar.setOnDismissListener(new wx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        njbVar.show();
    }

    public final void i() {
        od8 od8Var;
        if (this.K) {
            tjb tjbVar = this.i0;
            float left = tjbVar.getLeft();
            float top = tjbVar.getTop();
            float measuredWidth = tjbVar.getMeasuredWidth();
            float measuredHeight = tjbVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            yjb yjbVar = this.r;
            rectF.offset(yjbVar.getX(), yjbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            bm.Y1(f, rectF2, rectF, rectF3);
            tjbVar.setAlpha(this.J);
            tjbVar.setTranslationX((rectF3.left - tjbVar.getLeft()) - yjbVar.getX());
            tjbVar.setTranslationY((rectF3.top - tjbVar.getTop()) - yjbVar.getY());
            bkb bkbVar = this.G;
            if (bkbVar != null && (od8Var = bkbVar.f) != null) {
                od8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            tjbVar.setScaleX(rectF3.width() / tjbVar.getMeasuredWidth());
            tjbVar.setScaleY(rectF3.height() / tjbVar.getMeasuredHeight());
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
            kpc kpcVar = this.K0;
            if (z2) {
                kpcVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(t63.h).withEndAction(new sib(this, z, (byte) 2)).start();
                return;
            }
            kpcVar.clearAnimation();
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
        pgb pgbVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (pgbVar = this.L1) == null) {
            return;
        }
        pgbVar.f();
        this.L1.j |= this.w1.l0();
        pgb pgbVar2 = this.L1;
        ArrayList arrayList = pgbVar2.T0;
        if (arrayList == null) {
            pgbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        kjb kjbVar = this.w1;
        pgb pgbVar3 = this.L1;
        kjbVar.k0(pgbVar3.T0, false, false, false, false, pgbVar3);
        pgb pgbVar4 = this.L1;
        if (!pgbVar4.K) {
            pgbVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        pgb pgbVar5 = this.L1;
        boolean z = pgbVar5.K;
        boolean D = pgbVar5.D();
        this.L1.T0 = new ArrayList();
        kjb kjbVar2 = this.w1;
        pgb pgbVar6 = this.L1;
        Bitmap k0 = kjbVar2.k0(pgbVar6.T0, true, false, false, !z, pgbVar6);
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
        pgb pgbVar7 = this.L1;
        pgbVar7.P0 = null;
        pgbVar7.R0 = null;
        pgbVar7.Q0 = null;
        int i = this.c;
        hf4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        pgb pgbVar8 = this.L1;
        pgbVar7.P0 = hf4.L(vs5.W(k0, compressFormat, pgbVar8.i0, pgbVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        pgb pgbVar9 = this.L1;
        if (pgbVar9.u) {
            File file4 = pgbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                pgbVar9 = this.L1;
                pgbVar9.Y0 = null;
            }
            long j = pgbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = pgbVar9.x0;
                if (drawable == null) {
                    drawable = pu8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = pgb.w(i, "webp");
                    pgb pgbVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(pgbVar10.i0, pgbVar10.j0, Bitmap.Config.ARGB_8888);
                    pgb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            mf4.g(e2, true);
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
        pgb pgbVar11 = this.L1;
        if (pgbVar11.u) {
            File file5 = pgbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    mf4.g(e3, true);
                }
                pgbVar11 = this.L1;
                pgbVar11.X0 = null;
            }
            if (pgbVar11.u && pgbVar11.K) {
                int i2 = pgbVar11.k0;
                int i3 = pgbVar11.l0;
                z97 j0 = this.w1.j0();
                if (j0 != null) {
                    s97 s97Var = j0.t0;
                    if (s97Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((s97Var.getChildAt(0) instanceof vd2) && (photoImage = ((vd2) s97Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                    RectF rectF = bm.P;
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
                                        this.L1.X0 = pgb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        mf4.g(e4, true);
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
            kjb kjbVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            pgb pgbVar12 = this.L1;
            int i8 = pgbVar12.i0;
            Bitmap k02 = kjbVar3.k0(arrayList2, false, true, false, false, pgbVar12);
            pgb pgbVar13 = this.L1;
            hf4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            pgb pgbVar14 = this.L1;
            pgbVar13.R0 = hf4.L(vs5.W(k02, compressFormat2, pgbVar14.i0, pgbVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.w1.o0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            pgb pgbVar15 = this.L1;
            hf4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            pgb pgbVar16 = this.L1;
            pgbVar15.Q0 = hf4.L(vs5.W(blurBitmap, compressFormat3, pgbVar16.i0, pgbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        wcd wcdVar = this.W0;
        if (wcdVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                bm.r(runnable);
            }
            ajb ajbVar = new ajb(this, (byte) 0);
            this.f2 = ajbVar;
            bm.g3(ajbVar, 2000L);
            return;
        }
        if (wcdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            wcdVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                wcdVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(wcdVar, (Property<wcd, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new h9a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                ajb ajbVar2 = new ajb(this, (byte) 1);
                this.f2 = ajbVar2;
                bm.g3(ajbVar2, 2000L);
            }
        }
    }

    public final void k() {
        pgb pgbVar;
        if (this.w1 == null || (pgbVar = this.L1) == null || !pgbVar.u) {
            return;
        }
        File file = pgbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                mf4.g(e, true);
            }
            pgbVar = this.L1;
            pgbVar.W0 = null;
        }
        pgbVar.W0 = pgb.w(this.c, "webp");
        kjb kjbVar = this.w1;
        pgb pgbVar2 = this.L1;
        Bitmap k0 = kjbVar.k0(pgbVar2.T0, false, false, true, this.P1 != 1, pgbVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                mf4.g(e3, true);
            }
            this.L1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        kib kibVar = this.r0;
        if (kibVar != null) {
            kibVar.dismiss();
            this.r0 = null;
        }
        kib kibVar2 = new kib(this.b, 86400, this.a);
        kibVar2.K0();
        kibVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? xi7.s1(this.c).j1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        kibVar2.L0(inputPeer);
        kibVar2.v1 = this.N;
        kibVar2.K1 = new rib(this, (byte) 19);
        kibVar2.z0(false);
        kibVar2.I0(1);
        kibVar2.G0(false);
        kibVar2.M1 = new rib(this, (byte) 20);
        kibVar2.J1 = new wib(this, (byte) 12);
        this.r0 = kibVar2;
        kibVar2.show();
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
        rjb rjbVar;
        float f2;
        int i2;
        sjb sjbVar;
        int i3;
        float f3;
        pgb pgbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        og8 og8Var;
        mg8 mg8Var;
        ImageView imageView2;
        int i6;
        pgb pgbVar2;
        kjb kjbVar;
        kjb kjbVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        wjb wjbVar = this.d1;
        if (i != -1 && wjbVar != null && wjbVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        qua quaVar = this.q0;
        y0c y0cVar = this.a1;
        qs3 qs3Var = this.f1;
        xn4 xn4Var = this.o0;
        k91 k91Var = this.k1;
        la9 la9Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                xn4Var.setVisibility(0);
                wjbVar.setVisibility(0);
                kjb kjbVar3 = this.w1;
                if (kjbVar3 != null) {
                    kjbVar3.x0(null, true);
                }
                qs3Var.setVisibility(0);
                pgb pgbVar3 = this.L1;
                if (pgbVar3 == null || !pgbVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                quaVar.setVisibility(0);
                if (this.P1 == 1) {
                    la9Var.setVisibility(0);
                    k91Var.setVisibility(0);
                } else {
                    pgb pgbVar4 = this.L1;
                    if (pgbVar4 != null && !TextUtils.isEmpty(pgbVar4.y)) {
                        la9Var.setVisibility(8);
                        k91Var.setVisibility(0);
                    }
                }
                y0cVar.setVisibility(0);
            }
            if (i == 0 && (kjbVar2 = this.w1) != null) {
                kjbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (kjbVar = this.w1) != null) {
                kjbVar.D0.setLayerType(2, null);
            }
            kjb kjbVar4 = this.w1;
            if (kjbVar4 != null) {
                kjbVar4.o1.b(i != 0);
            }
            wjbVar.M.b(i != -1);
            e41.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            ug8 ug8Var = this.D1;
            if (ug8Var != null) {
                ug8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            fkb fkbVar = this.n;
            vjb vjbVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    rjb rjbVar2 = new rjb(this, activity, vjbVar);
                    this.s1 = rjbVar2;
                    fkbVar.addView(rjbVar2.d);
                    fkbVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                pgb pgbVar5 = this.L1;
                if (pgbVar5 != null) {
                    this.s1.setEntry(pgbVar5);
                }
            } else if (i7 == 3) {
                vjbVar.a();
                rjb rjbVar3 = this.s1;
                if (rjbVar3 != null) {
                    rjbVar3.a.setCropEditorDrawing(rjbVar3);
                    rjbVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    sjb sjbVar2 = new sjb(this, activity, vjbVar);
                    this.t1 = sjbVar2;
                    fkbVar.addView(sjbVar2.e);
                    fkbVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                vjbVar.a();
                sjb sjbVar3 = this.t1;
                if (sjbVar3 != null) {
                    sjbVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        wg8 wg8Var = this.C1;
        boolean z4 = wg8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            wg8 wg8Var2 = this.C1;
            this.w2 = wg8Var2;
            FrameLayout toolsView = wg8Var2 != null ? wg8Var2.getToolsView() : null;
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
            if (i7 == 1 && wg8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(wg8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, bm.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(xn4Var, (Property<xn4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.w1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -bm.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property2, bm.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -bm.M(32.0f), f));
                } else if (i7 == 0 && this.w1 != null) {
                    this.w2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(xn4Var, (Property<xn4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -bm.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, bm.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -bm.M(32.0f)));
                }
                rjbVar = this.s1;
                if (rjbVar == null) {
                    c63 c63Var = rjbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(c63Var, (Property<c63, Float>) property5, 0.0f, 1.0f));
                        c63 c63Var2 = this.s1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(c63Var2, (Property<c63, Float>) property6, bm.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property6, bm.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new xib(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(c63Var, (Property<c63, Float>) property7, 1.0f, 0.0f));
                            c63 c63Var3 = this.s1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(c63Var3, (Property<c63, Float>) property8, f, bm.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property8, f, bm.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.s1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new xib(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                sjbVar = this.t1;
                if (sjbVar != null) {
                    c63 c63Var4 = sjbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(c63Var4, (Property<c63, Float>) property9, fArr));
                        c63 c63Var5 = this.t1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = bm.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(c63Var5, (Property<c63, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.t1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = bm.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.t1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new xib(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(c63Var4, (Property<c63, Float>) property11, fArr6));
                        c63 c63Var6 = this.t1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = bm.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(c63Var6, (Property<c63, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.t1.r;
                        float M2 = bm.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.t1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new xib(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(la9Var, (Property<la9, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((pgbVar = this.L1) == null || TextUtils.isEmpty(pgbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(qs3Var, (Property<qs3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (pgbVar2 = this.L1) != null && pgbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(quaVar, (Property<qua, Float>) property13, fArr12));
                        tjb tjbVar = this.i0;
                        if (i == i4) {
                            tjbVar.setPivotY(tjbVar.getMeasuredHeight() * 0.2f);
                            i5 = bm.M(164.0f);
                        } else if (i == 0) {
                            tjbVar.setPivotY(tjbVar.getMeasuredHeight() * 0.6f);
                            i5 = bm.M(40.0f);
                        } else if (i == 2) {
                            tjbVar.setPivotY(f);
                            i5 = y0cVar.getContentHeight() + bm.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (tjbVar.getHeight() - ((int) tjbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(tjbVar, (Property<tjb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(tjbVar, (Property<tjb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(tjbVar, (Property<tjb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        og8Var = this.G1;
                        if (og8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(og8Var, (Property<og8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        mg8Var = this.F1;
                        if (mg8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(mg8Var, (Property<mg8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(wjbVar, (Property<wjb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        rcb rcbVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(rcbVar, (Property<rcb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(rcbVar, (Property<rcb, Float>) property14, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + wjbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - bm.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(la9Var, (Property<la9, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(qs3Var, (Property<qs3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new jjb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (y0cVar != null) {
                            pgb pgbVar6 = this.L1;
                            boolean z5 = (pgbVar6 == null || !pgbVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (y0cVar.k0 != z5 || !z2) {
                                y0cVar.k0 = z5;
                                if (!z2) {
                                    y0cVar.j0.f(z5, true);
                                }
                                y0cVar.invalidate();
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
                        this.s2.setInterpolator(t63.h);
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
                arrayList.add(ObjectAnimator.ofFloat(la9Var, (Property<la9, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((pgbVar = this.L1) == null || TextUtils.isEmpty(pgbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(qs3Var, (Property<qs3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(quaVar, (Property<qua, Float>) property13, fArr122));
                tjb tjbVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(tjbVar2, (Property<tjb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(tjbVar2, (Property<tjb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                og8Var = this.G1;
                if (og8Var != null) {
                }
                mg8Var = this.F1;
                if (mg8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(wjbVar, (Property<wjb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                rcb rcbVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(rcbVar2, (Property<rcb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(rcbVar2, (Property<rcb, Float>) property142, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + wjbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - bm.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(la9Var, (Property<la9, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(qs3Var, (Property<qs3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (y0cVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        rjbVar = this.s1;
        if (rjbVar == null) {
        }
        sjbVar = this.t1;
        if (sjbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(la9Var, (Property<la9, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((pgbVar = this.L1) == null || TextUtils.isEmpty(pgbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(qs3Var, (Property<qs3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(quaVar, (Property<qua, Float>) property132, fArr1222));
        tjb tjbVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(tjbVar22, (Property<tjb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(tjbVar22, (Property<tjb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        og8Var = this.G1;
        if (og8Var != null) {
        }
        mg8Var = this.F1;
        if (mg8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(wjbVar, (Property<wjb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        rcb rcbVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(rcbVar22, (Property<rcb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(rcbVar22, (Property<rcb, Float>) property1422, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + wjbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - bm.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(la9Var, (Property<la9, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(qs3Var, (Property<qs3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (y0cVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        x76 x76Var = this.E;
        if (x76Var != null) {
            x76Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        ljb ljbVar;
        byte b = this.g0;
        en2 en2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !en2Var.e && !H(), z);
        ujb ujbVar = this.B0;
        boolean i = ujbVar.i();
        fn2 fn2Var = this.H0;
        fn2Var.setSelected(i);
        c0(this.o0, en2Var == null || !en2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || en2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (ljbVar = this.C0) == null || !ljbVar.a || en2Var.e || ujbVar.i()) ? false : true, z);
        c0(fn2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || en2Var.e) ? false : true, z);
        c0(this.I0, en2Var.e, z);
        this.P0.e(z, ujbVar.i() ? ujbVar.getFilledProgress() : 0.0f);
        boolean z3 = en2Var.e;
        yl5 yl5Var = this.o1;
        if (z3) {
            yl5Var.w();
        } else {
            yl5Var.f(true);
        }
        f(this.b2, z);
        bm.S3(this.T0, this.P1 == -1 && this.g0 == 0, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z2 = true;
        }
        bm.S3(this.S0, z2, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = xi7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = xi7.e1().getFloat("frontflash_warmth", 0.9f);
            zn4 zn4Var = this.s;
            zn4Var.o = f;
            zn4Var.n = zn4.f(f);
            zn4Var.g();
            zn4Var.p = xi7.e1().getFloat("frontflash_intensity", 1.0f);
            zn4Var.i();
        }
    }

    public final void n0() {
        c2c c2cVar = this.I0;
        c2cVar.setTranslationX(-0.0f);
        float alpha = (c2cVar.getAlpha() * bm.M(46.0f)) + 0.0f;
        d2c d2cVar = this.G0;
        d2cVar.setTranslationX(-alpha);
        float alpha2 = (d2cVar.getAlpha() * bm.M(46.0f)) + alpha;
        fn2 fn2Var = this.H0;
        fn2Var.setTranslationX(-alpha2);
        float alpha3 = (fn2Var.getAlpha() * bm.M(46.0f)) + alpha2;
        c2c c2cVar2 = this.F0;
        c2cVar2.setTranslationX(-alpha3);
        float alpha4 = (c2cVar2.getAlpha() * bm.M(46.0f)) + alpha3;
        xn4 xn4Var = this.o0;
        xn4Var.setTranslationX(0.0f);
        ex exVar = this.J0.a;
        exVar.setPadding((int) ((xn4Var.getAlpha() * bm.M(46.0f)) + 0.0f + bm.M(8.0f)), 0, (int) (alpha4 + bm.M(8.0f)), 0);
        exVar.invalidate();
    }

    public final void o() {
        ljb ljbVar = this.C0;
        if (ljbVar == null || ljbVar.getTextureView() == null) {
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
                f += bm.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.d2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        ia9 ia9Var = this.i1;
        if (ia9Var != null) {
            int[] iArr = ia9Var.e;
            pgb pgbVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (pgbVar == null || !pgbVar.y0) ? 0 : iArr[0] - 1;
                ia9Var.J(i2, false, true);
                this.i1.L(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (pgbVar != null && pgbVar.y0) {
                i = iArr[0];
            }
            ia9Var.L(i);
            ia9 ia9Var2 = this.i1;
            if (ia9Var2 != null) {
                ia9Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            kib kibVar = this.r0;
            if (kibVar != null) {
                kibVar.dismiss();
                this.r0 = null;
            }
            pgb pgbVar = this.L1;
            long j = 0;
            byte b = 0;
            if (pgbVar != null && !pgbVar.h) {
                if ((this.w && pgbVar.g) || pgbVar.b != 0) {
                    pgbVar.j = false;
                }
                pgbVar.i(false);
            }
            this.L1 = null;
            dlc dlcVar = this.S;
            vjb vjbVar = this.Y0;
            if (dlcVar == null || vjbVar == null) {
                if (vjbVar != null && !z) {
                    vjbVar.set(null);
                }
                e(0.0f, z, new pib(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                by4.a().c(this.A2);
                int i = this.c;
                dv7.f(i).n(this, dv7.D5);
                dv7.f(i).n(this, dv7.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            doc docVar = vjbVar.E;
            if (docVar != null) {
                docVar.f0();
                vjbVar.E.l0();
                vjbVar.E = null;
            }
            doc docVar2 = vjbVar.y;
            if (docVar2 != null) {
                j = docVar2.S();
                vjbVar.y.f0();
                vjbVar.y.l0();
                vjbVar.y = null;
            }
            doc docVar3 = vjbVar.e;
            if (docVar3 != null) {
                j = docVar3.S();
                vjbVar.e.f0();
                vjbVar.e.l0();
                vjbVar.e = null;
            }
            dlcVar.a(Long.valueOf(j), new sib(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        pib pibVar = new pib(this, (byte) 3);
        kjb kjbVar = this.w1;
        pgb pgbVar = this.L1;
        if (kjbVar == null || pgbVar == null) {
            pibVar.run();
            return;
        }
        pgbVar.f();
        boolean l0 = kjbVar.l0();
        boolean z = kjbVar.o0.getPainting().E;
        Utilities.g.b(new zda(this, kjbVar, pgbVar.i0, pgbVar.j0, pgbVar, z, l0, pibVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new ljb(this, activity, xi7.e1().getBoolean("stories_camera", false));
        zd9 zd9Var = this.P0;
        if (zd9Var != null) {
            zd9Var.h0 = 0.0f;
            zd9Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new wib(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : bm.M(46.0f));
        this.B0.setCameraView(this.C0);
        if (xi7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            xi7.e1().edit().putInt("storyhint2", xi7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!mu3.g0(this.C0.getContext()) || !xi7.e1().getBoolean("dualcam", mu3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && xi7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        rd1 rd1Var = this.D0;
        if (rd1Var == null) {
            rd1Var = new rd1(activity, new rib(this, (byte) 4));
            this.D0 = rd1Var;
        }
        rd1Var.a(this.C0);
        a2a a2aVar = this.E0;
        if (a2aVar != null) {
            ujb ujbVar = this.B0;
            Object blurRenderNode = ujbVar.getBlurRenderNode();
            a2aVar.G = ujbVar;
            a2aVar.H = blurRenderNode;
            a2aVar.invalidate();
        }
    }

    public final boolean q0() {
        ljb ljbVar;
        if ((!this.Q1 && !this.R1) || (ljbVar = this.C0) == null || !ljbVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        pgb pgbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (pgbVar = this.L1) == null) {
            return;
        }
        boolean z = pgbVar.K;
        byte b = 1;
        vjb vjbVar = this.Y0;
        if (z) {
            bitmap = null;
        } else {
            if (pgbVar.Z0 == null) {
                q = vjbVar.getPhotoBitmap();
            } else {
                wib wibVar = new wib(this, (byte) 4);
                Point point = bm.q;
                q = pgb.q(wibVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            cnc textureView = vjbVar.getTextureView();
            int orientation = vjbVar.getOrientation();
            pgb pgbVar2 = this.L1;
            wg8 wg8Var = new wg8(this.b, textureView, bitmap, null, orientation, pgbVar2 != null ? pgbVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = wg8Var;
            this.r.addView(wg8Var);
            ug8 ug8Var = this.D1;
            if (ug8Var != null) {
                ug8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            vjbVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            mg8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            tjb tjbVar = this.i0;
            if (blurControl != null) {
                tjbVar.addView(blurControl);
            }
            og8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                tjbVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new qib(this, b));
            this.C1.getCancelTextView().setOnClickListener(new qib(this, (byte) 2));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(bm.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        tx4 tx4Var = this.N0;
        ujb ujbVar = this.B0;
        if (tx4Var != null) {
            boolean z2 = ujbVar != null && ujbVar.i();
            tx4 tx4Var2 = this.N0;
            if (z2 == tx4Var2.Q) {
                return;
            } else {
                tx4Var = tx4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (tx4Var != null) {
            v();
        }
        tx4 tx4Var3 = new tx4(this, this.c, this.b, this.a, this.n2, z, !z, ujbVar != null && ujbVar.i());
        this.N0 = tx4Var3;
        tx4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(ujbVar.i());
        this.N0.setMaxCount(Math.min(10, an2.b() - ujbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new pib(this, (byte) 17));
        byte b = 2;
        this.N0.setOnSelectListener(new oq2(this, z, b));
        this.N0.setOnSelectMultipleListener(new gn6(this, b));
        qa6 qa6Var = this.m2;
        if (qa6Var != null) {
            is0 is0Var = this.N0.e;
            is0Var.B = qa6Var;
            is0Var.k0();
        }
        this.n.addView(this.N0, k1f.e(-1, -1, dv7.D1));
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
        pgb pgbVar;
        vjb vjbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        si9 renderView;
        tjb tjbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        vjb vjbVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = vjbVar2.getPaintSize();
        pgb pgbVar2 = this.L1;
        Bitmap decodeFile = (pgbVar2 == null || !(pgbVar2.c || pgbVar2.g || this.I1 != null) || (file2 = pgbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        pgb pgbVar3 = this.L1;
        boolean z6 = false;
        if (pgbVar3 == null || (!(pgbVar3.c || pgbVar3.g || this.I1 != null) || (file = pgbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                tjb tjbVar2 = this.i0;
                int measuredWidth = tjbVar2.getMeasuredWidth();
                int measuredHeight = tjbVar2.getMeasuredHeight();
                pgbVar = this.L1;
                if (pgbVar != null || pgbVar.M) {
                    vjbVar = vjbVar2;
                    z2 = false;
                } else {
                    vjbVar = vjbVar2;
                    z2 = true;
                }
                File file3 = pgbVar != null ? null : pgbVar.L;
                if (pgbVar == null && pgbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (pgbVar != null || pgbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = vjbVar.getOrientation();
                pgb pgbVar4 = this.L1;
                ArrayList arrayList = pgbVar4 != null ? pgbVar4.T0 : null;
                zt6 zt6Var = new zt6();
                w10 w10Var = this.t0;
                vjb vjbVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                kjb kjbVar = new kjb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, pgbVar4, measuredWidth, measuredHeight, zt6Var, this.s0, this.a, w10Var, vjbVar3);
                this.w1 = kjbVar;
                pgb pgbVar5 = this.L1;
                kjbVar.setHasAudio(pgbVar5 == null && pgbVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    tjbVar = tjbVar2;
                    tjbVar.addView(this.x1);
                } else {
                    tjbVar = tjbVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    tjbVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    tjbVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    tjbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    tjbVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new pib(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new pib(this, (byte) 14));
                kjb kjbVar2 = this.w1;
                kjbVar2.r0.setVisibility(0);
                kjbVar2.o0.setVisibility(0);
                kjbVar2.p0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        tjb tjbVar22 = this.i0;
        int measuredWidth2 = tjbVar22.getMeasuredWidth();
        int measuredHeight2 = tjbVar22.getMeasuredHeight();
        pgbVar = this.L1;
        if (pgbVar != null) {
        }
        vjbVar = vjbVar2;
        z2 = false;
        if (pgbVar != null) {
        }
        if (pgbVar == null) {
        }
        z3 = false;
        if (pgbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = vjbVar.getOrientation();
        pgb pgbVar42 = this.L1;
        ArrayList arrayList2 = pgbVar42 != null ? pgbVar42.T0 : null;
        zt6 zt6Var2 = new zt6();
        w10 w10Var2 = this.t0;
        vjb vjbVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        kjb kjbVar3 = new kjb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, pgbVar42, measuredWidth2, measuredHeight2, zt6Var2, this.s0, this.a, w10Var2, vjbVar32);
        this.w1 = kjbVar3;
        pgb pgbVar52 = this.L1;
        kjbVar3.setHasAudio(pgbVar52 == null && pgbVar52.y != null);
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
        this.w1.setOnDoneButtonClickedListener(new pib(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new pib(this, (byte) 14));
        kjb kjbVar22 = this.w1;
        kjbVar22.r0.setVisibility(0);
        kjbVar22.o0.setVisibility(0);
        kjbVar22.p0.setVisibility(0);
    }

    public final void u(boolean z) {
        rd1 rd1Var = this.D0;
        if (rd1Var != null) {
            rd1Var.f = null;
            Utilities.e.a((v69) rd1Var.h);
            this.D0 = null;
            ujb ujbVar = this.B0;
            if (ujbVar != null) {
                ujbVar.c.b(null);
            }
        }
        a2a a2aVar = this.E0;
        if (a2aVar != null) {
            a2aVar.G = null;
            a2aVar.H = null;
            a2aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new pib(this, (byte) 9));
                return;
            }
            b0(new pib(this, (byte) 10));
            this.C0.destroy(true, null);
            bm.E2(this.C0);
            ujb ujbVar2 = this.B0;
            if (ujbVar2 != null) {
                ujbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        tx4 tx4Var = this.N0;
        if (tx4Var == null) {
            return;
        }
        this.n.removeView(tx4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        fya fyaVar = this.p2;
        if (fyaVar != null) {
            fyaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        wg8 wg8Var = this.C1;
        if (wg8Var == null) {
            return;
        }
        wg8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        tjb tjbVar = this.i0;
        if (textureView != null) {
            tjbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        mg8 mg8Var = this.F1;
        if (mg8Var != null) {
            tjbVar.removeView(mg8Var);
            this.F1 = null;
        }
        og8 og8Var = this.G1;
        if (og8Var != null) {
            tjbVar.removeView(og8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        kjb kjbVar = this.w1;
        if (kjbVar != null) {
            kjbVar.r0.removeAllViews();
            kjb kjbVar2 = this.w1;
            qd1 qd1Var = kjbVar2.K1;
            if (qd1Var != null) {
                qd1Var.b.c();
                rd1 rd1Var = qd1Var.c;
                if (rd1Var != null) {
                    rd1Var.e();
                    qd1Var.c = null;
                }
            }
            kjbVar2.o0.h();
            kjbVar2.r0.setVisibility(8);
            kjbVar2.q0.setVisibility(8);
            kjbVar2.e0.postRunnable(new lm6((byte) 13));
            m48 m48Var = kjbVar2.O1;
            if (m48Var != null) {
                m48Var.dismiss();
            }
            to2 to2Var = kjbVar2.t1;
            if (to2Var != null) {
                to2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            si9 si9Var = this.x1;
            tjb tjbVar = this.i0;
            if (si9Var != null) {
                tjbVar.removeView(si9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                tjbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                tjbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                tjbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                tjbVar.removeView(view4);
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
