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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class ohb implements as7 {
    public static ohb H2;
    public rm2 A0;
    public View A1;
    public final jgb A2;
    public final chb B0;
    public View B1;
    public boolean B2;
    public tgb C0;
    public ce8 C1;
    public boolean C2;
    public gd1 D0;
    public final ae8 D1;
    public boolean D2;
    public final b66 E;
    public final nz9 E0;
    public TextureView E1;
    public ygb E2;
    public ValueAnimator F;
    public final mzb F0;
    public sd8 F1;
    public float F2;
    public jhb G;
    public final nzb G0;
    public ud8 G1;
    public ValueAnimator G2;
    public float H;
    public final wm2 H0;
    public File H1;
    public final RectF I;
    public final mzb I0;
    public ArrayList I1;
    public float J;
    public final vm2 J0;
    public ArrayList J1;
    public boolean K;
    public final umc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public wdb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public ax4 N0;
    public long N1;
    public long O;
    public ws3 O0;
    public boolean O1;
    public boolean P;
    public final eb9 P0;
    public int P1;
    public final bo Q;
    public final a61 Q0;
    public boolean Q1;
    public Runnable R;
    public final lgb R0;
    public boolean R1;
    public nic S;
    public final hn4 S0;
    public boolean S1;
    public int T;
    public final hn4 T0;
    public boolean T1;
    public int U;
    public final bk5 U0;
    public float U1;
    public int V;
    public final bk5 V0;
    public int V1;
    public boolean W;
    public final jad W0;
    public boolean W1;
    public boolean X;
    public final fk5 X0;
    public boolean X1;
    public boolean Y;
    public final dhb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final w73 a;
    public int a0;
    public final iyb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final lmc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final pr8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final ehb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final kgb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final gs3 f1;
    public Runnable f2;
    public byte g0;
    public l79 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final o79 h1;
    public ieb h2;
    public final bhb i0;
    public l79 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final y81 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final fk5 l1;
    public boolean l2;
    public final beb m0;
    public final fk5 m1;
    public u86 m2;
    public final nhb n;
    public final FrameLayout n0;
    public final fk5 n1;
    public bs6 n2;
    public final hn4 o0;
    public final fk5 o1;
    public ValueAnimator o2;
    public final t7a p0;
    public final qr8 p1;
    public nva p2;
    public final ura q0;
    public final ibc q1;
    public Boolean q2;
    public final ghb r;
    public sfb r0;
    public wc1 r1;
    public agb r2;
    public final jn4 s;
    public final qm0 s0;
    public zgb s1;
    public AnimatorSet s2;
    public final l10 t0;
    public ahb t1;
    public boolean t2;
    public final yv8 u0;
    public final iyb u1;
    public int u2;
    public boolean v0;
    public final a61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public sgb w1;
    public khb w2;
    public long x;
    public String x0;
    public zf9 x1;
    public boolean x2;
    public fhb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public xfb y2;
    public qfb z0;
    public View z1;
    public en3 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [jgb] */
    public ohb(Activity activity, int i) {
        w73 w73Var = new w73();
        this.a = w73Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new bo((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new qfb();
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
        ogb ogbVar = new ogb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new hx4() { // from class: jgb
            @Override // hx4
            public final void a(ex4 ex4Var, int[] iArr) {
                eb9 eb9Var = ohb.this.P0;
                if (eb9Var != null) {
                    eb9Var.h();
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
        ol.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        nhb nhbVar = new nhb(this, activity);
        this.n = nhbVar;
        byte b = 7;
        egb egbVar = new egb(this, b);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(nhbVar, egbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        jn4 jn4Var = new jn4(activity, windowManager, this.n, layoutParams);
        this.s = jn4Var;
        jn4Var.a(new wgb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        nhb nhbVar2 = this.n;
        ghb ghbVar = new ghb(this, activity);
        this.r = ghbVar;
        nhbVar2.addView(ghbVar);
        ghb ghbVar2 = this.r;
        bhb bhbVar = new bhb(this, activity);
        this.i0 = bhbVar;
        ghbVar2.addView(bhbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new qm0(this.i0);
        this.t0 = new l10();
        ghb ghbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        ghbVar3.addView(frameLayout);
        ghb ghbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        ghbVar4.addView(frameLayout2);
        ghb ghbVar5 = this.r;
        beb bebVar = new beb((byte) 1, activity, this);
        this.m0 = bebVar;
        ghbVar5.addView(bebVar);
        byte b2 = 8;
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        ghb ghbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        ghbVar6.addView(frameLayout3);
        t31.a(this.n, new nz((byte) 16));
        chb chbVar = new chb(this, activity, this.s0, this.r, w73Var);
        this.B0 = chbVar;
        nhb nhbVar3 = this.n;
        Objects.requireNonNull(nhbVar3);
        chbVar.setCancelGestures(new ocb(nhbVar3, b));
        this.B0.setResetState(new xfb(this, (byte) 22));
        this.i0.addView(this.B0, tye.e(-1, -1, es7.D1));
        this.B0.setOnClickListener(new yfb(this, (byte) 14));
        bhb bhbVar2 = this.i0;
        boolean z = this.K;
        bhbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        bhb bhbVar3 = this.i0;
        float M = ol.M(12.0f);
        fj fjVar = aoc.a;
        bhbVar3.setOutlineProvider(new ync(0, M));
        this.i0.setClipToOutline(true);
        xfb xfbVar = new xfb(this, (byte) 23);
        ae8 ae8Var = new ae8(activity);
        ae8Var.a = new TextPaint(1);
        ae8Var.b = new TextPaint(1);
        j63 j63Var = j63.h;
        ae8Var.s = new tm(ae8Var, 0L, 350L, j63Var);
        ae8Var.J = new v58(ae8Var, (byte) 11);
        ae8Var.y = xfbVar;
        this.D1 = ae8Var;
        dhb dhbVar = new dhb(this, activity, this.s0, this.t0);
        this.Y0 = dhbVar;
        dhbVar.setCollageView(this.B0);
        dhb dhbVar2 = this.Y0;
        dhbVar2.w = new xfb(this, (byte) 24);
        dhbVar2.setOnTapListener(new xfb(this, (byte) 25));
        this.Y0.setVisibility(8);
        dhb dhbVar3 = this.Y0;
        dhbVar3.O = new xfb(this, (byte) 26);
        this.i0.addView(dhbVar3, tye.e(-1, -1, es7.D1));
        this.i0.addView(this.D1, tye.e(-1, -1, es7.D1));
        nhb nhbVar4 = this.n;
        byte b3 = 14;
        ehb ehbVar = new ehb(this, activity, nhbVar4, nhbVar4, this.r, w73Var, this.s0);
        this.d1 = ehbVar;
        ehbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new cqa(b3));
        t31.a(this.m0, new sy(this, (byte) 21));
        this.d1.setOnHeightUpdate(new zfb(this, b3));
        this.d1.setOnPeriodUpdate(new zfb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new zfb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new zfb(this, b));
        yv8 yv8Var = new yv8((byte) 12, activity, this);
        this.u0 = yv8Var;
        this.r.addView(yv8Var);
        iyb iybVar = new iyb(activity, this.r, this.i0, w73Var, this.s0);
        this.a1 = iybVar;
        iybVar.setOnTimelineClick(new xfb(this, (byte) 18));
        this.a1.setOnHeightChange(new xfb(this, (byte) 19));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, tye.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        lmc lmcVar = new lmc(activity);
        this.b1 = lmcVar;
        lmcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, tye.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, tye.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, tye.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        iyb iybVar2 = new iyb(activity, this.r, this.i0, w73Var, this.s0);
        this.u1 = iybVar2;
        iybVar2.Y0 = true;
        iybVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, tye.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        kgb kgbVar = new kgb(this, activity, w73Var, this.s0);
        this.e1 = kgbVar;
        kgbVar.setVisibility(8);
        this.m0.addView(this.e1, tye.e(-1, -2, 85));
        hn4 hn4Var = new hn4(activity);
        this.o0 = hn4Var;
        hn4Var.setContentDescription(pf6.M0(2131754874, null));
        hn4 hn4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        hn4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        hn4 hn4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hn4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(xtb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new yfb(this, (byte) 3));
        this.j0.addView(this.o0, tye.e(56, 56, 51));
        this.s.a(this.o0);
        t7a t7aVar = new t7a(activity, i);
        this.p0 = t7aVar;
        t7aVar.a(false, false);
        this.p0.setOnClickListener(new w29(this, activity, (byte) 28));
        this.j0.addView(this.p0, tye.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        ura uraVar = new ura(activity);
        this.q0 = uraVar;
        uraVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(ol.o());
        this.q0.l(pf6.M0(2131746067, null), false);
        this.q0.getPaint().setShadowLayer(ol.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(ol.M(144.0f));
        this.j0.addView(this.q0, tye.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, tye.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        zfb zfbVar = new zfb(this, b2);
        nhb nhbVar5 = this.n;
        gs3 gs3Var = new gs3(activity);
        gs3Var.x = true;
        gs3Var.y = true;
        gs3Var.h = zfbVar;
        gs3Var.a = i;
        gs3Var.b = nhbVar5;
        gs3Var.setScaleType(scaleType);
        gs3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        gs3Var.setBackground(xtb.f0(553648127, 1, -1));
        gs3Var.setVisibility(8);
        gs3Var.setAlpha(0.0f);
        gs3Var.setOnClickListener(new kj3(gs3Var, (byte) 4));
        gs3Var.f = new sj2(ol.M(18.0f), ol.M(2.0f), -1);
        gs3Var.d();
        this.f1 = gs3Var;
        fk5 fk5Var = new fk5(activity, 1);
        fk5Var.o(1.0f, -71.0f);
        fk5Var.d = 2000L;
        fk5Var.V = false;
        fk5Var.I.r(true, false);
        this.l1 = fk5Var;
        fk5Var.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        this.j0.addView(this.l1, tye.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        o79 o79Var = new o79(activity);
        this.h1 = o79Var;
        o79Var.setScaleType(scaleType);
        o79 o79Var2 = this.h1;
        wdb wdbVar = this.L1;
        o79Var2.setImageResource((wdbVar == null || !wdbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(xtb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new yfb(this, (byte) 4));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        y81 y81Var = new y81(activity);
        this.k1 = y81Var;
        y81Var.setBackground(xtb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new yfb(this, (byte) 5));
        this.k0.addView(this.k1, tye.r(46, 56, 53));
        this.k0.addView(this.h1, tye.r(46, 56, 53));
        this.k0.addView(this.f1, tye.e(46, 56, 53));
        mzb mzbVar = new mzb(activity);
        this.F0 = mzbVar;
        mzbVar.setBackground(xtb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new yfb(this, (byte) 6));
        this.F0.setOnLongClickListener(new lt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, tye.e(56, 56, 53));
        nzb nzbVar = new nzb(activity);
        this.G0 = nzbVar;
        nzbVar.setContentDescription(pf6.M0(2131754882, null));
        this.G0.setOnClickListener(new yfb(this, (byte) 7));
        boolean g0 = cu3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, tye.e(56, 56, 53));
        wm2 wm2Var = new wm2(activity);
        this.H0 = wm2Var;
        wm2Var.setContentDescription(pf6.M0(2131754891, null));
        this.H0.setBackground(xtb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (rm2) rm2.a().get(6);
        }
        this.H0.setOnClickListener(new yfb(this, b2));
        this.H0.a(new sm2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, tye.e(56, 56, 53));
        mzb mzbVar2 = new mzb(activity);
        this.I0 = mzbVar2;
        mzbVar2.setContentDescription(pf6.M0(2131754890, null));
        this.I0.setBackground(xtb.f0(553648127, 1, -1));
        this.I0.a(new sm2(new rm2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        byte b4 = 9;
        this.I0.setOnClickListener(new yfb(this, b4));
        this.s.a(this.I0);
        this.j0.addView(this.I0, tye.e(56, 56, 53));
        vm2 vm2Var = new vm2(activity, this.s);
        this.J0 = vm2Var;
        vm2Var.a.z0(6);
        this.J0.setSelected((rm2) null);
        this.J0.setOnLayoutClick(new zfb(this, b4));
        this.j0.addView(this.J0, tye.e(-1, 56, 53));
        fk5 fk5Var2 = new fk5(activity, 1);
        fk5Var2.o(1.0f, -20.0f);
        fk5Var2.d = 5000L;
        fk5Var2.j(true);
        fk5Var2.u(pf6.M0(2131744356, null));
        fk5Var2.r0 = new hya((byte) 4);
        this.m1 = fk5Var2;
        fk5Var2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        this.j0.addView(this.m1, tye.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        fk5 fk5Var3 = new fk5(activity, 2);
        fk5Var3.o(0.0f, 28.0f);
        fk5Var3.d = 5000L;
        fk5Var3.q(true);
        this.n1 = fk5Var3;
        this.j0.addView(fk5Var3, tye.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        fk5 fk5Var4 = new fk5(activity, 1);
        fk5Var4.o(1.0f, -20.0f);
        fk5Var4.d = 5000L;
        fk5Var4.u(pf6.M0(2131744344, null));
        this.o1 = fk5Var4;
        fk5Var4.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        this.j0.addView(this.o1, tye.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        umc umcVar = new umc(activity);
        Paint paint = new Paint(1);
        umcVar.a = paint;
        Paint paint2 = new Paint(1);
        umcVar.b = paint2;
        umcVar.e = new tm(umcVar, 0L, 250L, j63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        tn tnVar = new tn(false, true, true);
        umcVar.c = tnVar;
        tnVar.n(0.3f, 250L, j63Var);
        tnVar.w(ol.M(13.0f));
        tnVar.u(-1);
        tnVar.x(ol.o());
        tnVar.setCallback(umcVar);
        tnVar.b = 1;
        umcVar.a(0L, false);
        this.K0 = umcVar;
        i0(false, false);
        this.j0.addView(this.K0, tye.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.Q();
        eb9 eb9Var = new eb9(activity);
        this.P0 = eb9Var;
        eb9Var.setDelegate(ogbVar);
        eb9 eb9Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        eb9Var2.o0 = -1.0f;
        eb9Var2.p0 = z2;
        eb9Var2.invalidate();
        this.l0.addView(this.P0, tye.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        a61 a61Var = new a61(w73Var, activity, true);
        this.Q0 = a61Var;
        a61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(pf6.M0(2131748531, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, tye.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new yfb(this, (byte) 10));
        fk5 fk5Var5 = new fk5(activity, 3);
        fk5Var5.q(true);
        fk5Var5.u(pf6.M0(2131744354, null));
        fk5Var5.h = ol.M(320.0f);
        fk5Var5.d = 5000L;
        fk5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = fk5Var5;
        this.l0.addView(fk5Var5, tye.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        jad jadVar = new jad(activity);
        this.W0 = jadVar;
        jadVar.N = false;
        jadVar.setAlpha(0.0f);
        this.l0.addView(this.W0, tye.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new egb(this, b2));
        jad jadVar2 = this.W0;
        this.U1 = 0.0f;
        jadVar2.b(false, 0.0f);
        nz9 nz9Var = new nz9(activity, i, new xfb(this, (byte) 21));
        this.E0 = nz9Var;
        nz9Var.c = new zfb(this, (byte) 10);
        this.l0.addView(nz9Var, tye.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        lgb lgbVar = new lgb(this, activity);
        this.R0 = lgbVar;
        lgbVar.setOnSwitchModeListener(new zfb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new zfb(this, (byte) 12));
        this.n0.addView(this.R0, tye.e(-1, 48, 55));
        this.s.a(this.R0);
        hn4 hn4Var4 = new hn4(activity);
        this.S0 = hn4Var4;
        hn4Var4.setContentDescription(pf6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(xtb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, tye.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new yfb(this, (byte) 11));
        hn4 hn4Var5 = new hn4(activity);
        this.T0 = hn4Var5;
        hn4Var5.setContentDescription(pf6.M0(2131748533, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(xtb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, tye.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new yfb(this, (byte) 12));
        bk5 bk5Var = new bk5(activity);
        this.U0 = bk5Var;
        this.n0.addView(bk5Var, tye.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        bk5 bk5Var2 = new bk5(activity);
        this.V0 = bk5Var2;
        bk5Var2.a.t(pf6.M0(2131744343, null), false, true);
        bk5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, tye.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        a61 a61Var2 = new a61(w73Var, activity, true);
        a61Var2.setRoundRadius(24);
        this.v1 = a61Var2;
        a61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(pf6.M0(2131744329, null), false, true);
        this.v1.setOnClickListener(new yfb(this, (byte) 13));
        this.n0.addView(this.v1, tye.d(-1, 48.0f, es7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        pr8 pr8Var = new pr8(activity);
        pr8Var.b = new ArrayList();
        pr8Var.e = true;
        pr8Var.h = true;
        View view = new View(activity);
        pr8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        pr8Var.addView(view, tye.e(-1, -1, es7.D1));
        pr8Var.a(0, R.drawable.media_draw, pf6.M0(2131754809, null));
        pr8Var.a(2, R.drawable.msg_photo_sticker, pf6.M0(2131754751, null));
        pr8Var.a(1, R.drawable.msg_photo_text2, pf6.M0(2131754802, null));
        pr8Var.a(3, R.drawable.media_crop, pf6.M0(2131751656, null));
        pr8Var.a(4, R.drawable.msg_photo_settings, pf6.M0(2131754806, null));
        String M0 = pf6.M0(2131745355, null);
        pr8Var.d = M0;
        pr8Var.e = true;
        or8 or8Var = new or8(pr8Var, activity, M0, true);
        pr8Var.c = or8Var;
        or8Var.setContentDescription(pf6.M0(2131745355, null));
        pr8Var.addView(pr8Var.c, tye.c(-2.0f, -2));
        pr8Var.e();
        this.c1 = pr8Var;
        pr8Var.setVisibility(8);
        this.c1.setOnClickListener(new zfb(this, (byte) 13));
        this.n0.addView(this.c1, tye.e(-1, 52, 23));
        ibc ibcVar = new ibc(activity);
        this.q1 = ibcVar;
        ibcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, tye.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        qr8 qr8Var = new qr8(activity, i, w73Var);
        this.p1 = qr8Var;
        this.i0.addView(qr8Var, tye.e(-1, -1, es7.D1));
        m0(false);
    }

    public static ohb D(Activity activity, int i) {
        ohb ohbVar = H2;
        if (ohbVar != null && (ohbVar.b != activity || ohbVar.c != i)) {
            ohbVar.p(false);
            ohbVar = null;
            H2 = null;
        }
        if (ohbVar != null) {
            return ohbVar;
        }
        ohb ohbVar2 = new ohb(activity, i);
        H2 = ohbVar2;
        return ohbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = z00.e(context, R.drawable.story_camera);
        int M = ol.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new xgb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        ohb ohbVar = H2;
        if (ohbVar != null) {
            ohbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        wdb wdbVar = this.L1;
        if (wdbVar != null) {
            return wdbVar.r();
        }
        return 1;
    }

    public final String B() {
        tgb tgbVar = this.C0;
        if (tgbVar == null || tgbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.v2.get(this.u2);
    }

    public final ws3 C() {
        if (this.O0 == null) {
            ws3 ws3Var = new ws3(this.b);
            this.O0 = ws3Var;
            this.l0.addView(ws3Var, tye.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        tgb tgbVar = this.C0;
        if (tgbVar == null || tgbVar.getCameraSession() == null) {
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
            l79 l79Var = new l79(R.raw.sun_outline, ol.M(28.0f), ol.M(28.0f), true, null);
            this.i1 = l79Var;
            l79Var.h = true;
            wdb wdbVar = this.L1;
            byte b = 0;
            if (wdbVar == null || !wdbVar.y0) {
                l79Var.K(0);
                this.i1.H(0);
            } else {
                l79Var.H(35);
                this.i1.K(36);
            }
            this.i1.a0 = true;
            int v0 = xtb.v0(xtb.J9, this.a);
            this.i1.L(v0, "Sunny");
            this.i1.L(v0, "Path 6");
            this.i1.L(v0, "Path");
            this.i1.L(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(xtb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new yfb(this, b));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, tye.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        sgb sgbVar = this.w1;
        if (sgbVar == null) {
            return;
        }
        this.w2 = null;
        sgbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-ol.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(ol.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-ol.M(32.0f));
        this.w1.setVisibility(8);
    }

    public final boolean H() {
        return !this.b2 && (this.B0.i() ? this.B0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        ax4 ax4Var;
        if (this.X || (ax4Var = this.N0) == null) {
            return false;
        }
        return ax4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) ol.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + ol.m)));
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
        wdb wdbVar;
        wdb wdbVar2;
        a61 a61Var;
        ura uraVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        wdb wdbVar3;
        wdb wdbVar4;
        wdb wdbVar5;
        wdb wdbVar6;
        tgb tgbVar;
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
        pr8 pr8Var = this.c1;
        if (pr8Var != null) {
            pr8Var.b(i == 1, z);
        }
        vm2 vm2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !vm2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !vm2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || vm2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        chb chbVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (tgbVar = this.C0) == null || !tgbVar.a || vm2Var.e || chbVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || vm2Var.e) ? false : true, z);
        m0(z);
        gs3 gs3Var = this.f1;
        y81 y81Var = this.k1;
        o79 o79Var = this.h1;
        iyb iybVar = this.u1;
        iyb iybVar2 = this.a1;
        a61 a61Var2 = this.v1;
        ura uraVar2 = this.q0;
        ehb ehbVar = this.d1;
        bk5 bk5Var = this.V0;
        bk5 bk5Var2 = this.U0;
        nz9 nz9Var = this.E0;
        dhb dhbVar = this.Y0;
        beb bebVar = this.m0;
        lgb lgbVar = this.R0;
        eb9 eb9Var = this.P0;
        if (!z) {
            tgb tgbVar2 = this.C0;
            if (tgbVar2 != null) {
                tgbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            dhbVar.setAlpha(((i != 1 || chbVar.i()) && i != 2) ? 0.0f : 1.0f);
            chbVar.setAlpha((i == 0 || (i == 1 && chbVar.i())) ? 1.0f : 0.0f);
            eb9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            eb9Var.setTranslationY(i == 0 ? 0.0f : ol.M(16.0f));
            nz9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            lgbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            lgbVar.setTranslationY((i != 0 || H()) ? ol.M(16.0f) : 0.0f);
            bk5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            bk5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            bebVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            bebVar.setTranslationY((i == 1 || i == 2) ? 0.0f : ol.M(12.0f));
            ehbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            o79Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            y81Var.setAlpha((i != 1 || (this.P1 != 1 && ((wdbVar2 = this.L1) == null || TextUtils.isEmpty(wdbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            gs3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (wdbVar = this.L1) != null && wdbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            iybVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            iybVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            uraVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            a61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        tgb tgbVar3 = this.C0;
        if (tgbVar3 != null) {
            a61Var = a61Var2;
            uraVar = uraVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(tgbVar3, (Property<tgb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            a61Var = a61Var2;
            uraVar = uraVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || chbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(dhbVar, (Property<dhb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && chbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(chbVar, (Property<chb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(eb9Var, (Property<eb9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : ol.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(eb9Var, (Property<eb9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(nz9Var, (Property<nz9, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(lgbVar, (Property<lgb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(lgbVar, (Property<lgb, Float>) property2, (i != 0 || H()) ? ol.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(bk5Var2, (Property<bk5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(bk5Var, (Property<bk5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(bebVar, (Property<beb, Float>) property, ((i == 1 && ((wdbVar6 = this.L1) == null || wdbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((wdbVar5 = this.L1) == null || wdbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = ol.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(bebVar, (Property<beb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(ehbVar, (Property<ehb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(a61Var, (Property<a61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(iybVar2, (Property<iyb, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(iybVar, (Property<iyb, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(o79Var, (Property<o79, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property, (i == 1 || (this.P1 != 1 && ((wdbVar4 = this.L1) == null || TextUtils.isEmpty(wdbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (wdbVar3 = this.L1) != null && wdbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<jad, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new pgb(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(j63.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(bebVar, (Property<beb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(ehbVar, (Property<ehb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(a61Var, (Property<a61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(iybVar2, (Property<iyb, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(iybVar, (Property<iyb, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(o79Var, (Property<o79, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property, (i == 1 || (this.P1 != 1 && ((wdbVar4 = this.L1) == null || TextUtils.isEmpty(wdbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<jad, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new pgb(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(j63.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        ieb iebVar = this.h2;
        if (iebVar != null) {
            ol.r(iebVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new ieb((Object) this, (Object) runnable, (byte) 5);
        dhb dhbVar = this.Y0;
        dhbVar.setAlpha(0.0f);
        dhbVar.setVisibility(0);
        dhbVar.n(this.L1, this.h2, j);
        dhbVar.q(this.L1, false);
        ol.e3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        wdb wdbVar;
        wdb wdbVar2;
        wdb wdbVar3;
        sgb sgbVar;
        wdb wdbVar4;
        sgb sgbVar2;
        sgb sgbVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ehb ehbVar = this.d1;
            if (ehbVar != null && ehbVar.O1) {
                ehbVar.N1 = false;
                ehbVar.z(false, false);
                return false;
            }
            if (this.R1) {
                eb9 eb9Var = this.P0;
                if (eb9Var.s0) {
                    eb9Var.s0 = false;
                    eb9Var.w0 = SystemClock.elapsedRealtime();
                    eb9Var.v0 = true;
                    ((ogb) eb9Var.a).e(false);
                    eb9Var.K.c(false);
                    eb9Var.L.c(false);
                    eb9Var.M.c(false);
                    eb9Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !ehbVar.p()) {
                kgb kgbVar = this.e1;
                if (kgbVar.N) {
                    kgbVar.d(false, true);
                    return false;
                }
                ax4 ax4Var = this.N0;
                if (ax4Var != null) {
                    r7 r7Var = ax4Var.H;
                    if (r7Var == null || !r7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = r7Var.getSearchField();
                    if (ax4Var.w.c()) {
                        ol.u1(searchField);
                        return false;
                    }
                    ax4Var.y.F(r7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (sgbVar3 = this.w1) == null || !sgbVar3.z0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    chb chbVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = chbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((an2) obj).n != null) {
                                chbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((wdbVar2 = this.L1) == null || (!wdbVar2.n && !wdbVar2.u)) && !this.v0)) {
                        if (wdbVar2 != null && wdbVar2.g && ((sgbVar2 = this.w1) == null || !sgbVar2.t0())) {
                            wdb wdbVar5 = this.L1;
                            if (!wdbVar5.j) {
                            }
                        }
                        sgb sgbVar4 = this.w1;
                        if (sgbVar4 == null || !sgbVar4.z0()) {
                            if (this.w0 == 0 && (((this.M1 && !chbVar.i() && (((sgbVar = this.w1) == null || !sgbVar.t0()) && ((wdbVar4 = this.L1) == null || wdbVar4.Z0 == null))) || !this.c1.h) && (((wdbVar3 = this.L1) == null || !wdbVar3.g || (!wdbVar3.n && !wdbVar3.u)) && !this.v0 && (wdbVar3 == null || !wdbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            w73 w73Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w73Var, this.b);
                            String M0 = pf6.M0(2131751362, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            pdVar.U = pf6.M0(2131746992, null);
                            wdb wdbVar6 = this.L1;
                            if (wdbVar6 != null && !wdbVar6.g && !wdbVar6.o) {
                                alertDialog$Builder.h(pf6.M0(wdbVar6.c ? 2131744293 : 2131744125, null), new egb(this, (byte) 9));
                            }
                            wdb wdbVar7 = this.L1;
                            alertDialog$Builder.j(pf6.M0((wdbVar7 == null || !wdbVar7.c || wdbVar7.g) ? 2131751363 : 2131744326, null), new egb(this, (byte) 10));
                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                            pdVar.show();
                            View c = pdVar.c(-1);
                            if (c instanceof TextView) {
                                int i2 = xtb.q7;
                                vub.X((TextView) c, i2, w73Var);
                                eg0 Y = xtb.Y(lo2.o(xtb.v0(i2, w73Var), 51), 6, 6);
                                rub g = vub.g(i2, 51);
                                c.setBackground(Y);
                                vub.j(c, Y, null, g, w73Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (wdbVar = this.L1) == null || wdbVar.b0) {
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
        eb9 eb9Var = this.P0;
        if (i == 0) {
            u(false);
            eb9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        ehb ehbVar = this.d1;
        beb bebVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            bebVar.setVisibility(i2 == 1 ? 0 : 8);
            ehbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        lmc lmcVar = this.b1;
        dhb dhbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            bebVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            dhbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            ibc ibcVar = this.q1;
            ibcVar.setAlpha(0.0f);
            ibcVar.setVisibility(8);
            lmcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        ae8 ae8Var = this.D1;
        if (i2 == 1) {
            wdb wdbVar = this.L1;
            if (wdbVar == null || !wdbVar.n) {
                t();
                G();
            }
            if (ae8Var != null) {
                ae8Var.setAllowTouch(false);
            }
            dhbVar.x(2, false);
            dhbVar.x(3, false);
            dhbVar.x(4, false);
            dhbVar.x(5, false);
            dhbVar.x(7, false);
            wdb wdbVar2 = this.L1;
            j = 0;
            lmcVar.setVisibility((wdbVar2 == null || wdbVar2.h0 < 30000) ? 8 : 0);
            bebVar.setAlpha(1.0f);
            bebVar.setTranslationY(0.0f);
            wdb wdbVar3 = this.L1;
            ehbVar.setVisibility((wdbVar3 == null || wdbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            ws3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            bf3 bf3Var = C.h;
            if (bf3Var != null) {
                ol.r(bf3Var);
            }
            bf3 bf3Var2 = new bf3(C, (byte) 18);
            C.h = bf3Var2;
            ol.e3(bf3Var2, 3500L);
            eb9Var.h();
        }
        this.W1 = false;
        if (ae8Var != null) {
            ae8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (ehbVar != null) {
            ehbVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            hw6.d0(i4).D(0);
            hw6.d0(i4).Y0(false, true, false, 0);
            hw6.d0(i4).Y0(false, true, false, 2);
            xbb O1 = zg7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            zg7.s1(i4).O1().T();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x053f  */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i, int i2) {
        chb chbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        wdb wdbVar;
        boolean z;
        String str2;
        cy5 cy5Var;
        boolean z2;
        wdb wdbVar2;
        boolean z3;
        CharSequence charSequence2;
        boolean z4;
        wdb wdbVar3;
        boolean z5;
        jy n;
        wdb wdbVar4;
        lkc textureView;
        wdb wdbVar5;
        chb chbVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            eb9 eb9Var = this.P0;
            eb9Var.setVisibility(0);
            if (eb9Var != null) {
                eb9Var.g(false);
            }
            this.R0.setVisibility(0);
            jad jadVar = this.W0;
            jadVar.setVisibility(0);
            jadVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            wdb wdbVar6 = this.L1;
            if (wdbVar6 != null) {
                wdbVar6.i(false);
                this.L1 = null;
            }
            if (chbVar2 != null) {
                chbVar2.b();
                eb9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new xfb(this, (byte) 11));
            ws3 ws3Var = this.O0;
            if (ws3Var != null) {
                ws3Var.setVisibility(8);
            }
            this.X0.f(true);
            fk5 fk5Var = this.m1;
            if (fk5Var != null) {
                fk5Var.f(true);
            }
        }
        iyb iybVar = this.a1;
        beb bebVar = this.m0;
        o79 o79Var = this.h1;
        pr8 pr8Var = this.c1;
        dhb dhbVar = this.Y0;
        ehb ehbVar = this.d1;
        ura uraVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            wdb wdbVar7 = i2 == 1 ? this.L1 : null;
            gs3 gs3Var = this.f1;
            gs3Var.setEntry(wdbVar7);
            int i5 = this.P1;
            chbVar = chbVar2;
            y81 y81Var = this.k1;
            if (i5 == 1) {
                o79Var.setVisibility(0);
                wdb wdbVar8 = this.L1;
                f0(wdbVar8 != null && wdbVar8.Y, false);
                y81Var.setVisibility(0);
                dhbVar.x(-9982, false);
                ((sk8) y81Var.c).a(dhbVar.j(), false);
                uraVar.setRightPadding(ol.M(144.0f));
                r8 = 0;
            } else {
                wdb wdbVar9 = this.L1;
                if (wdbVar9 == null || TextUtils.isEmpty(wdbVar9.y)) {
                    r8 = 0;
                    uraVar.setRightPadding(ol.M(48.0f));
                } else {
                    o79Var.setVisibility(8);
                    r8 = 0;
                    y81Var.setVisibility(0);
                    ((sk8) y81Var.c).a(true, false);
                    uraVar.setRightPadding(ol.M(48.0f));
                }
            }
            gs3Var.setVisibility(r8);
            wdb wdbVar10 = this.L1;
            if (wdbVar10 == null || !wdbVar10.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            pr8Var.setVisibility(r8);
            dhbVar.setVisibility(r8);
            wdb wdbVar11 = this.L1;
            ehbVar.setVisibility(((wdbVar11 == null || wdbVar11.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            wdb wdbVar12 = this.L1;
            layoutParams.bottomMargin = ol.M(((wdbVar12 == null || wdbVar12.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            bebVar.setVisibility(0);
            bebVar.clearFocus();
            wdb wdbVar13 = this.L1;
            ehbVar.A(wdbVar13 == null ? 86400 : wdbVar13.I0, false);
            ehbVar.setPeriodVisible(!zg7.s1(i4).L3() && ((wdbVar = this.L1) == null || !wdbVar.g));
            wdb wdbVar14 = this.L1;
            ehbVar.setHasRoundVideo((wdbVar14 == null || wdbVar14.o0 == null) ? false : true);
            if (ehbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                wdb wdbVar15 = this.L1;
                if (wdbVar15 == null || !wdbVar15.n) {
                    i3 = i4;
                    charSequence = "";
                    ehbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = wdbVar15.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = mhc.r(zg7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        wdb wdbVar16 = this.L1;
                        append = new SpannableStringBuilder(t87.h6()).append((CharSequence) " ").append((CharSequence) r);
                        wdbVar16.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = zg7.s1(i4).M0(Long.valueOf(-uh3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        wdb wdbVar17 = this.L1;
                        append = new SpannableStringBuilder(t87.h6()).append((CharSequence) " ").append(charSequence3);
                        wdbVar17.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(pf6.M0(2131744378, null));
                        i3 = i4;
                        spannableString.setSpan(new n77((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    ehbVar.v(append, str);
                }
            }
            wdb wdbVar18 = this.L1;
            boolean z6 = (wdbVar18 != null && wdbVar18.v() && this.L1.t()) ? false : true;
            boolean z7 = iybVar.k0;
            iybVar.k0 = z6;
            iybVar.j0.f(z6, true);
            iybVar.invalidate();
        } else {
            chbVar = chbVar2;
            i3 = i4;
            charSequence = "";
        }
        a61 a61Var = this.v1;
        iyb iybVar2 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            uraVar.setVisibility(0);
            iybVar2.setVisibility(0);
            wdb wdbVar19 = this.L1;
            if (wdbVar19 == null || !wdbVar19.b0) {
                str2 = null;
            } else {
                str2 = null;
                uraVar.l(pf6.M0(2131746069, null), false);
            }
            bebVar.setVisibility(0);
            a61Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            uraVar.l(pf6.M0(2131746069, str2), z);
        }
        kgb kgbVar = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            wdb wdbVar20 = this.L1;
            boolean z8 = (wdbVar20 == null || wdbVar20.J0 == 0) ? false : true;
            boolean z9 = wdbVar20 != null && wdbVar20.g;
            String M02 = pf6.M0(z9 ? 2131751311 : z8 ? 2131743445 : 2131747968, null);
            boolean z10 = !z8;
            boolean z11 = z9;
            if (TextUtils.equals(M02, pr8Var.d) && z10 == pr8Var.e) {
                z3 = z8;
            } else {
                pr8Var.removeView(pr8Var.c);
                z3 = z8;
                Context context = pr8Var.getContext();
                pr8Var.d = M02;
                pr8Var.e = z10;
                or8 or8Var = new or8(pr8Var, context, M02, z10);
                pr8Var.c = or8Var;
                or8Var.setContentDescription(M02);
                pr8Var.addView(pr8Var.c, tye.c(-2.0f, -2));
                pr8Var.e();
            }
            iybVar2.setVisibility(8);
            a61Var.setVisibility(8);
            if (!this.i2) {
                wdb wdbVar21 = this.L1;
                if (wdbVar21 == null || !wdbVar21.u) {
                    dhbVar.set(wdbVar21);
                } else {
                    dhbVar.l(wdbVar21);
                }
            }
            this.i2 = false;
            ehbVar.f.getEditText().setOnPremiumMenuLockClickListener(zg7.s1(i3).k5() ? null : new xfb(this, (byte) 12));
            kgbVar.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                kgbVar.d(false, false);
                kgbVar.c = arrayList;
                kgbVar.d = arrayList2;
                kgbVar.e = arrayList3;
                kgbVar.x = new nqb(Integer.toString(arrayList.size()), 20.0f, ol.o1("fonts/num.otf"));
                kgbVar.L = new nqb(pf6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                kgbVar.b.g3.O(false);
                kgbVar.setSelected(this.I1.indexOf(this.L1));
            }
            iybVar.setMaxCount((z3 || z11 || this.I1 != null || ((wdbVar5 = this.L1) != null && (wdbVar5.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                wdb wdbVar22 = this.L1;
                if (wdbVar22 == null || !(wdbVar22.c || wdbVar22.g || this.v0)) {
                    ehbVar.W = true;
                    charSequence2 = charSequence;
                    ehbVar.f.setText(charSequence2);
                    wdb wdbVar23 = this.L1;
                    pr8Var.d(4, wdbVar23 != null || ((!wdbVar23.u || wdbVar23.K) && !wdbVar23.v()));
                    boolean z12 = d21.a;
                    pr8Var.d(3, false);
                    if (!this.O1 && !ehbVar.o()) {
                        xbb O1 = zg7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((wdbVar4 = this.L1) != null && (wdbVar4.g || wdbVar4.J0 != 0))) {
                            z4 = true;
                            pr8Var.setShareEnabled(z4);
                            wdb wdbVar24 = this.L1;
                            o79Var.setImageResource((wdbVar24 == null && wdbVar24.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            dhbVar.setVisibility(0);
                            iybVar.setVisibility(0);
                            uraVar.setVisibility(0);
                            uraVar.setTranslationX(0.0f);
                            wdbVar3 = this.L1;
                            if (wdbVar3 == null) {
                                if (wdbVar3.J0 != 0) {
                                    uraVar.l(charSequence2, false);
                                } else if (wdbVar3.g) {
                                    cy5Var = null;
                                    uraVar.l(pf6.M0(2131746068, null), false);
                                    z2 = true;
                                } else if (wdbVar3.u) {
                                    uraVar.l(pf6.M0(2131746066, null), false);
                                } else if (wdbVar3.n) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    int i7 = i3;
                                    dd0 dd0Var = new dd0(32.0f, i7, uraVar);
                                    uraVar.setTranslationX(-ol.M(6.0f));
                                    SpannableString spannableString2 = new SpannableString("a");
                                    spannableString2.setSpan(dd0Var, 0, 1, 33);
                                    if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                        TLRPC.User X1 = zg7.s1(i7).X1(Long.valueOf(this.L1.q.user_id));
                                        dd0Var.e(X1);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append((CharSequence) mhc.r(X1));
                                    } else {
                                        TLRPC.Chat M03 = zg7.s1(i7).M0(Long.valueOf(-uh3.n(this.L1.q)));
                                        dd0Var.b(M03);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                    }
                                    uraVar.l(spannableStringBuilder, false);
                                } else {
                                    z5 = false;
                                }
                                z2 = true;
                                cy5Var = null;
                            } else {
                                z5 = false;
                            }
                            cy5Var = null;
                            uraVar.l(pf6.M0(2131746067, null), z5);
                            z2 = true;
                        }
                    }
                    z4 = false;
                    pr8Var.setShareEnabled(z4);
                    wdb wdbVar242 = this.L1;
                    o79Var.setImageResource((wdbVar242 == null && wdbVar242.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    dhbVar.setVisibility(0);
                    iybVar.setVisibility(0);
                    uraVar.setVisibility(0);
                    uraVar.setTranslationX(0.0f);
                    wdbVar3 = this.L1;
                    if (wdbVar3 == null) {
                    }
                    cy5Var = null;
                    uraVar.l(pf6.M0(2131746067, null), z5);
                    z2 = true;
                } else {
                    if (wdbVar22.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    wdb wdbVar25 = this.L1;
                    if (wdbVar25.K && wdbVar25.a1 != null && (textureView = dhbVar.getTextureView()) != null) {
                        textureView.setDelegate(new egb(this, (byte) 2));
                    }
                    ehbVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            wdb wdbVar232 = this.L1;
            pr8Var.d(4, wdbVar232 != null || ((!wdbVar232.u || wdbVar232.K) && !wdbVar232.v()));
            boolean z122 = d21.a;
            pr8Var.d(3, false);
            if (!this.O1) {
                xbb O12 = zg7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z4 = true;
                pr8Var.setShareEnabled(z4);
                wdb wdbVar2422 = this.L1;
                o79Var.setImageResource((wdbVar2422 == null && wdbVar2422.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                dhbVar.setVisibility(0);
                iybVar.setVisibility(0);
                uraVar.setVisibility(0);
                uraVar.setTranslationX(0.0f);
                wdbVar3 = this.L1;
                if (wdbVar3 == null) {
                }
                cy5Var = null;
                uraVar.l(pf6.M0(2131746067, null), z5);
                z2 = true;
            }
            z4 = false;
            pr8Var.setShareEnabled(z4);
            wdb wdbVar24222 = this.L1;
            o79Var.setImageResource((wdbVar24222 == null && wdbVar24222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            dhbVar.setVisibility(0);
            iybVar.setVisibility(0);
            uraVar.setVisibility(0);
            uraVar.setTranslationX(0.0f);
            wdbVar3 = this.L1;
            if (wdbVar3 == null) {
            }
            cy5Var = null;
            uraVar.l(pf6.M0(2131746067, null), z5);
            z2 = true;
        } else {
            cy5Var = null;
            z2 = true;
        }
        if (i == z2) {
            cy5 cy5Var2 = ehbVar.V0;
            if (cy5Var2 != null) {
                cy5Var2.v();
                ehbVar.V0 = cy5Var;
            }
            this.l1.f(z2);
            if (kgbVar.N) {
                kgbVar.d(false, z2);
            }
        }
        if (i2 == 2 && (wdbVar2 = this.L1) != null) {
            long j = wdbVar2.e0;
            if (j < 0) {
                wdbVar2.e0 = 0L;
                j = 0;
            }
            this.N1 = j;
            long duration = dhbVar.getDuration() < 100 ? this.L1.h0 : dhbVar.getDuration();
            wdb wdbVar26 = this.L1;
            if (wdbVar26.h0 <= 0) {
                wdbVar26.h0 = duration;
            }
            File file = wdbVar26.Z0;
            if (file == null) {
                file = wdbVar26.L;
            }
            String absolutePath = file.getAbsolutePath();
            wdb wdbVar27 = this.L1;
            this.u1.o(false, absolutePath, wdbVar27.h0, wdbVar27.P);
            wdb wdbVar28 = this.L1;
            float f = duration;
            long j2 = (long) (wdbVar28.Z * f);
            long j3 = (long) (wdbVar28.a0 * f);
            iybVar2.a1 = j2;
            iybVar2.b1 = j3;
            cyb cybVar = iybVar2.h;
            if (cybVar != null) {
                cybVar.a(true);
            }
            aab aabVar = new aab(this, (byte) 2);
            iybVar2.setDelegate(new v59(aabVar, (byte) 14));
            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
            iybVar2.setVideoLeft(max);
            iybVar2.setVideoRight(0.04f + max);
            aabVar.a(Boolean.TRUE, Float.valueOf(max));
        }
        ae8 ae8Var = this.D1;
        if (ae8Var != null) {
            ae8Var.setAllowTouch(false);
        }
        fk5 fk5Var2 = this.n1;
        if (fk5Var2 != null) {
            fk5Var2.f(true);
        }
        t31.e();
        if (ehbVar != null) {
            jc1 jc1Var = ehbVar.f;
            jc1Var.l();
            jc1Var.m(true);
            ehbVar.e0 = true;
        }
        if (dhbVar != 0) {
            dhbVar.x(8, i2 != 1);
        }
        sgb sgbVar = this.w1;
        if (sgbVar != null) {
            sgbVar.setCoverPreview(i2 != 1);
        }
        fk5 fk5Var3 = this.o1;
        if (fk5Var3 != null) {
            fk5Var3.f(true);
        }
        chbVar.setPreview(i2 == 1 && chbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            bhb bhbVar = this.i0;
            bhbVar.setAlpha(1.0f);
            bhbVar.setTranslationX(0.0f);
            bhbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        xfb xfbVar = this.y2;
        if (xfbVar != null) {
            xfbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        wdb wdbVar = this.L1;
        if (wdbVar != null) {
            if (wdbVar.n) {
                t();
                G();
                r();
            } else if (wdbVar.u) {
                if (wdbVar.K) {
                    this.Y0.t(wdbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        xf9 xf9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new xfb(this, (byte) 8);
            }
        }
        ehb ehbVar = this.d1;
        if (ehbVar != null) {
            ehbVar.f.v();
        }
        eb9 eb9Var = this.P0;
        if (eb9Var != null) {
            eb9Var.h();
        }
        byte b = 1;
        qr8 qr8Var = this.p1;
        if (qr8Var != null) {
            xbb O1 = zg7.s1(qr8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(ygc.h(O1.a).n);
            qr8Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            qr8Var.c.invalidate();
        }
        sgb sgbVar = this.w1;
        if (sgbVar != null && (xf9Var = sgbVar.I0.d) != null) {
            xf9Var.postRunnable(xf9Var.x);
        }
        dhb dhbVar = this.Y0;
        if (dhbVar != null) {
            dhbVar.x(0, false);
        }
        bt3 bt3Var = zg7.s1(this.c).O1().w;
        if (bt3Var.c || bt3Var.d) {
            return;
        }
        bt3Var.d = true;
        xs3 xs3Var = new xs3(bt3Var, b);
        pj7 a0 = pj7.a0(bt3Var.a);
        a0.a.c(new de7((Object) a0, z, (Object) xs3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        sgb sgbVar;
        zgb zgbVar;
        ahb ahbVar;
        sgb sgbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (sgbVar2 = this.w1) != null) {
            sgbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (sgbVar = this.w1) != null) {
            sgbVar.X0.setLayerType(0, null);
        }
        ae8 ae8Var = this.D1;
        if (ae8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            ae8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            zgb zgbVar2 = this.s1;
            if (zgbVar2 != null) {
                zgbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (zgbVar = this.s1) != null) {
            zgbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            zgb zgbVar3 = this.s1;
            zgbVar3.y = null;
            h53 h53Var = zgbVar3.f;
            h53Var.M = null;
            h53Var.d = null;
            h53Var.K = false;
            zgbVar3.d.setVisibility(8);
            zgbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            ahb ahbVar2 = this.t1;
            if (ahbVar2 != null) {
                ahbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (ahbVar = this.t1) == null) {
            return;
        }
        ahbVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        ahb ahbVar3 = this.t1;
        ahbVar3.b = null;
        h53 h53Var2 = ahbVar3.h;
        h53Var2.M = null;
        h53Var2.d = null;
        h53Var2.K = false;
        ahbVar3.e.setVisibility(8);
        ahbVar3.setVisibility(8);
    }

    public final void R(ihb ihbVar) {
        jy n;
        nhb nhbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (zg7.s1(i).w2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (nhbVar = this.n) != null && nhbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ol.t3(windowManager, nhbVar, layoutParams);
            windowManager.addView(nhbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = zg7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (ihbVar != null) {
            this.G = ihbVar;
            this.K = ihbVar.a;
            rectF.set(ihbVar.c);
            this.H = ihbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = ol.M(100.0f);
            Point point = ol.q;
            rectF.set(0.0f, M, point.x, ol.M(100.0f) + point.y);
            this.H = ol.M(8.0f);
        }
        ghb ghbVar = this.r;
        ghbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        ghbVar.setTranslationX(0.0f);
        ghbVar.setTranslationY(0.0f);
        ghbVar.b(0.0f);
        ghbVar.setScaleX(1.0f);
        ghbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ol.f2(this.b);
        e(1.0f, true, new xfb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(hhb hhbVar, wdb wdbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (zg7.s1(i).w2()) {
            i5.b(i);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ol.t3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = wdbVar;
        this.P1 = wdbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (hhbVar != null) {
            this.G = hhbVar;
            this.K = hhbVar.a;
            rectF.set(hhbVar.c);
            this.H = hhbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = ol.M(100.0f);
            Point point = ol.q;
            rectF.set(0.0f, M, point.x, ol.M(100.0f) + point.y);
            this.H = ol.M(8.0f);
        }
        ghb ghbVar = this.r;
        ghbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        ghbVar.setTranslationX(0.0f);
        ghbVar.setTranslationY(0.0f);
        ghbVar.b(0.0f);
        ghbVar.setScaleX(1.0f);
        ghbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ol.f2(this.b);
        wdb wdbVar2 = this.L1;
        if (wdbVar2 != null) {
            this.d1.setText(wdbVar2.C0);
        }
        K(new xfb(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        cy5 cy5Var;
        byte b = 1;
        dhb dhbVar = this.Y0;
        if (dhbVar != null) {
            dhbVar.x(4, true);
        }
        ehb ehbVar = this.d1;
        if (ehbVar != null && (cy5Var = ehbVar.V0) != null) {
            cy5Var.v();
            ehbVar.V0 = null;
        }
        dq8 dq8Var = new dq8((e) new ugb(this, (byte) 1), 14, false);
        dq8Var.setOnDismissListener(new hgb(this, b));
        dq8Var.show();
    }

    public final void U(hhb hhbVar, wdb wdbVar) {
        jy n;
        nhb nhbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (zg7.s1(i).w2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (nhbVar = this.n) != null && nhbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ol.t3(windowManager, nhbVar, layoutParams);
            windowManager.addView(nhbVar, layoutParams);
            g0();
        }
        this.L1 = wdbVar;
        ufb.a(i, wdbVar);
        wdb wdbVar2 = this.L1;
        int i2 = (wdbVar2 == null || !wdbVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = wdbVar2 != null && wdbVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = zg7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (hhbVar != null) {
            this.G = hhbVar;
            this.K = hhbVar.a;
            rectF.set(hhbVar.c);
            this.H = hhbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = ol.M(100.0f);
            Point point = ol.q;
            rectF.set(0.0f, M, point.x, ol.M(100.0f) + point.y);
            this.H = ol.M(8.0f);
        }
        ghb ghbVar = this.r;
        ghbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        ghbVar.setTranslationX(0.0f);
        ghbVar.setTranslationY(0.0f);
        ghbVar.b(0.0f);
        ghbVar.setScaleX(1.0f);
        ghbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ol.f2(this.b);
        wdb wdbVar3 = this.L1;
        if (wdbVar3 != null) {
            this.d1.setText(wdbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new xfb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        zf9 zf9Var = this.x1;
        if (zf9Var != null) {
            zf9Var.bringToFront();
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
        ibc ibcVar = this.q1;
        if (ibcVar != null) {
            ibcVar.bringToFront();
        }
        ae8 ae8Var = this.D1;
        if (ae8Var != null) {
            ae8Var.bringToFront();
        }
        sd8 sd8Var = this.F1;
        if (sd8Var != null) {
            sd8Var.bringToFront();
        }
        ud8 ud8Var = this.G1;
        if (ud8Var != null) {
            ud8Var.bringToFront();
        }
        qr8 qr8Var = this.p1;
        if (qr8Var != null) {
            qr8Var.bringToFront();
        }
        wc1 wc1Var = this.r1;
        if (wc1Var != null) {
            wc1Var.bringToFront();
        }
    }

    public final void W(wdb wdbVar, boolean z) {
        wdb wdbVar2;
        boolean z2;
        if (wdbVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? wdbVar.O0 : wdbVar.N0;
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
        ol.m0 = true;
        view.draw(canvas);
        ol.m0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        lkc textureView = this.Y0.getTextureView();
        if (wdbVar.K && !wdbVar.u && textureView != null) {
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
        File file2 = wdbVar.Q0;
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
                ve4.g(e, true);
            }
        }
        File file3 = wdbVar.P0;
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
                ve4.g(e2, true);
            }
        }
        sgb sgbVar = this.w1;
        if (sgbVar != null && sgbVar.L0 != null) {
            canvas.save();
            canvas.scale(f, f);
            sgb sgbVar2 = this.w1;
            sgbVar2.C0 = true;
            x18 x18Var = sgbVar2.L0;
            x18Var.a = true;
            x18Var.draw(canvas);
            sgb sgbVar3 = this.w1;
            sgbVar3.L0.a = false;
            sgbVar3.C0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = wdb.w(this.c, "jpg");
        if (z) {
            wdbVar2 = wdbVar;
            z2 = z;
            Utilities.g.c(new ze7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) wdbVar2, (byte) 22));
        } else {
            wdbVar2 = wdbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                ve4.g(e3, true);
            }
        }
        if (!z2) {
            wdbVar2.N0 = w;
        }
        wdbVar2.b1 = createScaledBitmap;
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
        jy n;
        ?? r17;
        int i;
        sfb sfbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (sfbVar != null) {
            sfbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        vx0 vx0Var = vx0.E;
        if (z) {
            gs3 gs3Var = this.f1;
            gs3Var.getClass();
            gs3Var.c(pf6.N0("VideoConvertFail"));
            vx0Var.a();
            or8 or8Var = this.c1.c;
            int i2 = -this.V1;
            this.V1 = i2;
            ol.B3(i2, or8Var, null);
            return;
        }
        ehb ehbVar = this.d1;
        if (ehbVar != null && ehbVar.o()) {
            vx0Var.a();
            un unVar = ehbVar.w;
            int i3 = -this.V1;
            this.V1 = i3;
            ol.B3(i3, unVar, null);
            ehbVar.e();
            return;
        }
        wdb wdbVar = this.L1;
        int i4 = this.c;
        byte b = 0;
        if ((wdbVar == null || (!wdbVar.g && wdbVar.J0 == 0)) && (n = zg7.s1(i4).e0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = zg7.s1(i4).k5();
        w73 w73Var = this.a;
        boolean z2 = true;
        if (ehbVar != null && !this.L1.D0) {
            CharSequence text = ehbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((qsb[]) spannable.getSpans(0, text.length(), qsb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new b41(this.n, w73Var).Q(R.raw.voip_invite, 36, ol.O2(pf6.M0(2131744221, null), xtb.Xc, 0, new igb(this, (byte) 2), w73Var)).k(true);
                    int i5 = -this.V1;
                    this.V1 = i5;
                    ol.B3(i5, ehbVar, null);
                    return;
                }
            }
        }
        wdb wdbVar2 = this.L1;
        if (wdbVar2.g || wdbVar2.J0 != 0) {
            wdbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            wdbVar2.v0 = zg7.s1(i4).j1(this.O);
        }
        dhb dhbVar = this.Y0;
        dhbVar.x(3, true);
        sfb sfbVar2 = new sfb(this.b, this.L1.I0, w73Var);
        sfbVar2.M0(this.L1.E0);
        sfbVar2.L0(this.L1.v0);
        sfbVar2.v1 = this.N;
        sfbVar2.K1 = new zfb(this, (byte) 15);
        sfbVar2.z0(!this.B0.i());
        ArrayList arrayList = this.J1;
        sfbVar2.I0(arrayList == null ? this.L1.r() : arrayList.size());
        sfbVar2.G0(false);
        CharSequence text2 = ehbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (jec jecVar : (jec[]) ((Spanned) text2).getSpans(0, text2.length(), jec.class)) {
                if (jecVar != null) {
                    try {
                        TLRPC.User X1 = zg7.s1(i4).X1(Long.valueOf(Long.parseLong(jecVar.getURL())));
                        if (X1 != null && !mhc.D(X1) && mhc.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(mhc.p(X1));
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
                        TLObject c2 = zg7.s1(i4).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !mhc.D(user)) {
                                i = i4;
                                if (user.id != 777000 && !mhc.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject c22 = zg7.s1(i8).c2(charSequence2);
                r17 = z4;
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    r17 = z4;
                    if (!user2.bot) {
                        r17 = z4;
                        if (!mhc.D(user2)) {
                            r17 = z4;
                            if (user2.id != 777000) {
                                r17 = z4;
                                if (!mhc.B(user2)) {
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
        sfbVar2.I1 = arrayList2;
        sfbVar2.M1 = new zfb(this, (byte) 16);
        sfbVar2.N1 = new zfb(this, (byte) 17);
        sfbVar2.J1 = new egb(this, (byte) 11);
        this.r0 = sfbVar2;
        wdb wdbVar3 = this.L1;
        if (wdbVar3.K) {
            if (dhbVar != null && !wdbVar3.f0 && this.g0 != 2) {
                wdbVar3.e0 = dhbVar.getCurrentPosition();
                zfb zfbVar = new zfb(this, (byte) 18);
                zf9 zf9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = dhbVar;
                viewArr[r17] = zf9Var;
                viewArr[2] = view;
                dhbVar.g(zfbVar, viewArr);
            }
            sfb sfbVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            xfb xfbVar = new xfb(this, (byte) 28);
            if (bitmap != null) {
                sfbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            sfbVar3.R1 = bitmapDrawable;
            sfbVar3.S1 = xfbVar;
            is1 is1Var = sfbVar3.h1;
            if (is1Var != null) {
                for (View view2 : is1Var.getViewPages()) {
                    if (view2 instanceof nfb) {
                        nfb nfbVar = (nfb) view2;
                        nfbVar.h(false);
                        nfbVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new hgb(this, b));
        this.r0.show();
    }

    public final void Y(jhb jhbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (jhbVar != null) {
            this.G = jhbVar;
            this.K = jhbVar.a;
            rectF.set(jhbVar.c);
            this.H = jhbVar.b;
        } else {
            this.G = null;
            this.K = false;
            float M = ol.M(100.0f);
            Point point = ol.q;
            rectF.set(0.0f, M, point.x, ol.M(100.0f) + point.y);
            this.H = ol.M(8.0f);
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, es7.w1);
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
                    po2 po2Var = new po2(new ColorDrawable(-14540254), mutate);
                    int M = ol.M(64.0f);
                    int M2 = ol.M(64.0f);
                    po2Var.e = M;
                    po2Var.f = M2;
                    this.B0.setCameraThumb(po2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = xtb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, xtb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder T2 = ol.T2(pf6.M0(2131747022, null));
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.U = T2;
                        alertDialog$Builder.j(pf6.M0(2131747014, null), new egb(this, (byte) 5));
                        alertDialog$Builder.g(pf6.M0(2131751729, null), null);
                        pdVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, es7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new xfb(this, (byte) 15));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = ix4.a().c;
        jgb jgbVar = this.A2;
        if (!arrayList.contains(jgbVar)) {
            arrayList.add(jgbVar);
        }
        int i = this.c;
        es7.f(i).a(this, es7.B5);
        es7.f(i).a(this, es7.c3);
    }

    public final void b0(Runnable runnable) {
        tgb tgbVar = this.C0;
        if (tgbVar == null || tgbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.c(new jya((Object) this, (Object) this.C0.getTextureView().getBitmap(), runnable, (byte) 22));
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
        ghb ghbVar = this.r;
        float f = ghbVar.a;
        float f2 = ghbVar.b;
        ghbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new iz1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(j63.h);
        this.k2.addListener(new qgb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new rgb(this, (byte) 1)).setListener(new cx((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(j63.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        ws3 ws3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            ax4 ax4Var = this.N0;
            byte b = 0;
            if (ax4Var == null) {
                if (z) {
                    s(false);
                }
                ax4Var = this.N0;
                if (ax4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (ax4Var.V) {
                this.r2 = new agb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            nva nvaVar = this.p2;
            if (nvaVar != null) {
                nvaVar.d();
                this.p2 = null;
            }
            ax4 ax4Var2 = this.N0;
            if (ax4Var2 == null) {
                if (z) {
                    s(false);
                }
                ax4Var2 = this.N0;
                if (ax4Var2 == null) {
                    return;
                }
            }
            ax4Var2.L = false;
            if (z && (ws3Var = this.O0) != null) {
                ws3Var.a(false);
            }
            ghb ghbVar = this.r;
            if (ghbVar != null) {
                ghbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            nhb nhbVar = this.n;
            float height = z ? 0.0f : (nhbVar.getHeight() - this.N0.h()) + (ol.n * 2.5f);
            nhbVar.getHeight();
            ax4 ax4Var3 = this.N0;
            ax4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                nva nvaVar2 = new nva(ax4Var3, nva.p, height);
                this.p2 = nvaVar2;
                nvaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new n32(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new fgb(this, b));
                this.o2.addListener(new qgb(this, b2));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(j63.h);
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
            ve4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // as7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jy n;
        if (i == es7.B5) {
            eb9 eb9Var = this.P0;
            if (eb9Var == null || this.W1) {
                return;
            }
            eb9Var.h();
            return;
        }
        if (i == es7.c3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = zg7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
                    wdb wdbVar = this.L1;
                    if (wdbVar == null || wdbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                xbb O1 = zg7.s1(i3).O1();
                int A = A();
                jy n2 = O1.n();
                if (n2 != null) {
                    if (n2.a(O1.a, A)) {
                        wdb wdbVar2 = this.L1;
                        if (wdbVar2 != null) {
                            if (!wdbVar2.g) {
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
        ghb ghbVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            ghbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        es7.e().k(es7.j1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new fgb(this, b));
        this.F.addListener(new gn4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(j63.h);
        } else if (f > 0.0f || ghbVar.a < ol.M(20.0f)) {
            this.F.setDuration(300L);
            this.F.setInterpolator(new ya4((byte) 1));
        } else if (f >= 0.0f || !this.P) {
            this.F.setDuration(400L);
            this.F.setInterpolator(j63.h);
        } else {
            this.F.setDuration(200L);
            this.F.setInterpolator(j63.h);
            this.P = false;
        }
        this.F.start();
    }

    public final void e0(String str) {
        int i;
        mzb mzbVar = this.F0;
        mzbVar.clearAnimation();
        tgb tgbVar = this.C0;
        if ((tgbVar != null && tgbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(mzbVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                mzbVar.setContentDescription(pf6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            mzbVar.setContentDescription(pf6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                mzbVar.setContentDescription(pf6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            mzbVar.setContentDescription(pf6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (mzbVar.n != i) {
            mzbVar.n = i;
            ValueAnimator valueAnimator = mzbVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                mzbVar.r = null;
            }
            mzbVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(mzbVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        vm2 vm2Var;
        if (z) {
            fk5 fk5Var = this.m1;
            if (fk5Var != null) {
                fk5Var.f(true);
            }
            fk5 fk5Var2 = this.n1;
            if (fk5Var2 != null) {
                fk5Var2.f(true);
            }
            fk5 fk5Var3 = this.l1;
            if (fk5Var3 != null) {
                fk5Var3.f(true);
            }
            fk5 fk5Var4 = this.X0;
            if (fk5Var4 != null) {
                fk5Var4.f(true);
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
        if (z && (vm2Var = this.J0) != null && vm2Var.e) {
            vm2Var.a(false, z2);
        }
        m0(z2);
        lgb lgbVar = this.R0;
        bk5 bk5Var = this.V0;
        bk5 bk5Var2 = this.U0;
        if (!z2) {
            bk5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            bk5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : ol.M(16.0f));
            bk5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            bk5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : ol.M(16.0f));
            lgbVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            lgbVar.setTranslationY((z || this.g0 != 0 || H()) ? ol.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bk5Var2, (Property<bk5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(bk5Var2, (Property<bk5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : ol.M(16.0f)), ObjectAnimator.ofFloat(bk5Var, (Property<bk5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(bk5Var, (Property<bk5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : ol.M(16.0f)), ObjectAnimator.ofFloat(lgbVar, (Property<lgb, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(lgbVar, (Property<lgb, Float>) property2, (z || this.g0 != 0 || H()) ? ol.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(j63.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        l79 l79Var = this.g1;
        if (l79Var == null) {
            l79 l79Var2 = new l79(R.raw.media_mute_unmute, ol.M(28.0f), ol.M(28.0f), true, null);
            this.g1 = l79Var2;
            l79Var2.G *= 1.5f;
            l79Var = l79Var2;
        }
        this.h1.setAnimation(l79Var);
        l79 l79Var3 = this.g1;
        if (!z2) {
            l79Var3.I(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (l79Var3.b0 > 20) {
                l79Var3.I(0, false, false);
            }
            this.g1.K(20);
            this.g1.start();
            return;
        }
        int i = l79Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        l79Var3.K(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        wdb wdbVar;
        Runnable runnable2;
        dhb dhbVar;
        ce8 ce8Var = this.C1;
        if (ce8Var == null || (wdbVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        wdbVar.j |= ce8Var.a();
        wdb wdbVar2 = this.L1;
        ce8 ce8Var2 = this.C1;
        File file = wdbVar2.Z0;
        if (file != null) {
            file.delete();
            wdbVar2.Z0 = null;
        }
        ns6 savedFilterState = ce8Var2.getSavedFilterState();
        wdbVar2.a1 = savedFilterState;
        if (wdbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = ce8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = wdbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, wdbVar2.k0 / 2.0f, wdbVar2.l0 / 2.0f);
                    matrix.postRotate(-wdbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    wdbVar2.n0.preScale(wdbVar2.k0 / createBitmap.getWidth(), wdbVar2.l0 / createBitmap.getHeight());
                    wdbVar2.k0 = createBitmap.getWidth();
                    wdbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = wdbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        wdbVar2.Z0.delete();
                    }
                    String k = wdb.k(wdbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    wdbVar2.Z0 = wdb.w(wdbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(wdbVar2.Z0));
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.c(new qf7((Object) wdbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            wdb wdbVar3 = this.L1;
            if (wdbVar3.K || (dhbVar = this.Y0) == null) {
                return;
            }
            dhbVar.set(wdbVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new gp(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 == null || this.E1 == null) {
            return;
        }
        bhb bhbVar = this.i0;
        if (bhbVar.getMeasuredWidth() <= 0 || bhbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, bhbVar.getMeasuredWidth() / 2.0f, bhbVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(bhbVar.getMeasuredWidth() / bhbVar.getMeasuredHeight(), bhbVar.getMeasuredHeight() / bhbVar.getMeasuredWidth(), bhbVar.getMeasuredWidth() / 2.0f, bhbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / bhbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / bhbVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(bhbVar.getMeasuredWidth() / this.L1.i0, bhbVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(jy jyVar, boolean z) {
        if (this.B2) {
            return;
        }
        vgb vgbVar = new vgb(jyVar.b(), this.c, null, this.b, new ugb(this, (byte) 0));
        vgbVar.O1 = A();
        vgbVar.setOnDismissListener(new nx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        vgbVar.show();
    }

    public final void i() {
        ta8 ta8Var;
        if (this.K) {
            bhb bhbVar = this.i0;
            float left = bhbVar.getLeft();
            float top = bhbVar.getTop();
            float measuredWidth = bhbVar.getMeasuredWidth();
            float measuredHeight = bhbVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            ghb ghbVar = this.r;
            rectF.offset(ghbVar.getX(), ghbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            ol.W1(f, rectF2, rectF, rectF3);
            bhbVar.setAlpha(this.J);
            bhbVar.setTranslationX((rectF3.left - bhbVar.getLeft()) - ghbVar.getX());
            bhbVar.setTranslationY((rectF3.top - bhbVar.getTop()) - ghbVar.getY());
            jhb jhbVar = this.G;
            if (jhbVar != null && (ta8Var = jhbVar.f) != null) {
                ta8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            bhbVar.setScaleX(rectF3.width() / bhbVar.getMeasuredWidth());
            bhbVar.setScaleY(rectF3.height() / bhbVar.getMeasuredHeight());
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
            umc umcVar = this.K0;
            if (z2) {
                umcVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(j63.h).withEndAction(new agb(this, z, (byte) 2)).start();
                return;
            }
            umcVar.clearAnimation();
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
        wdb wdbVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (wdbVar = this.L1) == null) {
            return;
        }
        wdbVar.f();
        this.L1.j |= this.w1.t0();
        wdb wdbVar2 = this.L1;
        ArrayList arrayList = wdbVar2.T0;
        if (arrayList == null) {
            wdbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        sgb sgbVar = this.w1;
        wdb wdbVar3 = this.L1;
        sgbVar.s0(wdbVar3.T0, false, false, false, false, wdbVar3);
        wdb wdbVar4 = this.L1;
        if (!wdbVar4.K) {
            wdbVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        wdb wdbVar5 = this.L1;
        boolean z = wdbVar5.K;
        boolean D = wdbVar5.D();
        this.L1.T0 = new ArrayList();
        sgb sgbVar2 = this.w1;
        wdb wdbVar6 = this.L1;
        Bitmap s0 = sgbVar2.s0(wdbVar6.T0, true, false, false, !z, wdbVar6);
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
        wdb wdbVar7 = this.L1;
        wdbVar7.P0 = null;
        wdbVar7.R0 = null;
        wdbVar7.Q0 = null;
        int i = this.c;
        qe4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        wdb wdbVar8 = this.L1;
        wdbVar7.P0 = qe4.L(cr5.W(s0, compressFormat, wdbVar8.i0, wdbVar8.j0, 87), null, true, true);
        if (s0 != null && !s0.isRecycled()) {
            s0.recycle();
        }
        wdb wdbVar9 = this.L1;
        if (wdbVar9.u) {
            File file4 = wdbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                wdbVar9 = this.L1;
                wdbVar9.Y0 = null;
            }
            long j = wdbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = wdbVar9.x0;
                if (drawable == null) {
                    drawable = tr8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = wdb.w(i, "webp");
                    wdb wdbVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(wdbVar10.i0, wdbVar10.j0, Bitmap.Config.ARGB_8888);
                    wdb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            ve4.g(e2, true);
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
        wdb wdbVar11 = this.L1;
        if (wdbVar11.u) {
            File file5 = wdbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    ve4.g(e3, true);
                }
                wdbVar11 = this.L1;
                wdbVar11.X0 = null;
            }
            if (wdbVar11.u && wdbVar11.K) {
                int i2 = wdbVar11.k0;
                int i3 = wdbVar11.l0;
                d87 r0 = this.w1.r0();
                if (r0 != null) {
                    w77 w77Var = r0.t0;
                    if (w77Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((w77Var.getChildAt(0) instanceof ld2) && (photoImage = ((ld2) w77Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                    RectF rectF = ol.P;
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
                                        this.L1.X0 = wdb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        ve4.g(e4, true);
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
            sgb sgbVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            wdb wdbVar12 = this.L1;
            int i8 = wdbVar12.i0;
            Bitmap s02 = sgbVar3.s0(arrayList2, false, true, false, false, wdbVar12);
            wdb wdbVar13 = this.L1;
            qe4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            wdb wdbVar14 = this.L1;
            wdbVar13.R0 = qe4.L(cr5.W(s02, compressFormat2, wdbVar14.i0, wdbVar14.j0, 87), null, true, true);
            if (s02 != null && !s02.isRecycled()) {
                s02.recycle();
            }
        }
        if (this.w1.I0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            wdb wdbVar15 = this.L1;
            qe4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            wdb wdbVar16 = this.L1;
            wdbVar15.Q0 = qe4.L(cr5.W(blurBitmap, compressFormat3, wdbVar16.i0, wdbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        jad jadVar = this.W0;
        if (jadVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                ol.r(runnable);
            }
            igb igbVar = new igb(this, (byte) 0);
            this.f2 = igbVar;
            ol.e3(igbVar, 2000L);
            return;
        }
        if (jadVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            jadVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                jadVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(jadVar, (Property<jad, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new t6a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                igb igbVar2 = new igb(this, (byte) 1);
                this.f2 = igbVar2;
                ol.e3(igbVar2, 2000L);
            }
        }
    }

    public final void k() {
        wdb wdbVar;
        if (this.w1 == null || (wdbVar = this.L1) == null || !wdbVar.u) {
            return;
        }
        File file = wdbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                ve4.g(e, true);
            }
            wdbVar = this.L1;
            wdbVar.W0 = null;
        }
        wdbVar.W0 = wdb.w(this.c, "webp");
        sgb sgbVar = this.w1;
        wdb wdbVar2 = this.L1;
        Bitmap s0 = sgbVar.s0(wdbVar2.T0, false, false, true, this.P1 != 1, wdbVar2);
        try {
            try {
                s0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (s0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                ve4.g(e3, true);
            }
            this.L1.W0 = null;
            if (s0 == null || s0.isRecycled()) {
                return;
            }
        }
        s0.recycle();
    }

    public final void k0() {
        sfb sfbVar = this.r0;
        if (sfbVar != null) {
            sfbVar.dismiss();
            this.r0 = null;
        }
        sfb sfbVar2 = new sfb(this.b, 86400, this.a);
        sfbVar2.K0();
        sfbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? zg7.s1(this.c).j1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        sfbVar2.L0(inputPeer);
        sfbVar2.v1 = this.N;
        sfbVar2.K1 = new zfb(this, (byte) 19);
        sfbVar2.z0(false);
        sfbVar2.I0(1);
        sfbVar2.G0(false);
        sfbVar2.M1 = new zfb(this, (byte) 20);
        sfbVar2.J1 = new egb(this, (byte) 12);
        this.r0 = sfbVar2;
        sfbVar2.show();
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
        zgb zgbVar;
        float f2;
        int i2;
        ahb ahbVar;
        int i3;
        float f3;
        wdb wdbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        ud8 ud8Var;
        sd8 sd8Var;
        ImageView imageView2;
        int i6;
        wdb wdbVar2;
        sgb sgbVar;
        sgb sgbVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        ehb ehbVar = this.d1;
        if (i != -1 && ehbVar != null && ehbVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        ura uraVar = this.q0;
        iyb iybVar = this.a1;
        gs3 gs3Var = this.f1;
        hn4 hn4Var = this.o0;
        y81 y81Var = this.k1;
        o79 o79Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                hn4Var.setVisibility(0);
                ehbVar.setVisibility(0);
                sgb sgbVar3 = this.w1;
                if (sgbVar3 != null) {
                    sgbVar3.E0(null, true);
                }
                gs3Var.setVisibility(0);
                wdb wdbVar3 = this.L1;
                if (wdbVar3 == null || !wdbVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                uraVar.setVisibility(0);
                if (this.P1 == 1) {
                    o79Var.setVisibility(0);
                    y81Var.setVisibility(0);
                } else {
                    wdb wdbVar4 = this.L1;
                    if (wdbVar4 != null && !TextUtils.isEmpty(wdbVar4.y)) {
                        o79Var.setVisibility(8);
                        y81Var.setVisibility(0);
                    }
                }
                iybVar.setVisibility(0);
            }
            if (i == 0 && (sgbVar2 = this.w1) != null) {
                sgbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (sgbVar = this.w1) != null) {
                sgbVar.X0.setLayerType(2, null);
            }
            sgb sgbVar4 = this.w1;
            if (sgbVar4 != null) {
                sgbVar4.I1.b(i != 0);
            }
            ehbVar.M.b(i != -1);
            t31.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            ae8 ae8Var = this.D1;
            if (ae8Var != null) {
                ae8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            nhb nhbVar = this.n;
            dhb dhbVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    zgb zgbVar2 = new zgb(this, activity, dhbVar);
                    this.s1 = zgbVar2;
                    nhbVar.addView(zgbVar2.d);
                    nhbVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                wdb wdbVar5 = this.L1;
                if (wdbVar5 != null) {
                    this.s1.setEntry(wdbVar5);
                }
            } else if (i7 == 3) {
                dhbVar.a();
                zgb zgbVar3 = this.s1;
                if (zgbVar3 != null) {
                    zgbVar3.a.setCropEditorDrawing(zgbVar3);
                    zgbVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    ahb ahbVar2 = new ahb(this, activity, dhbVar);
                    this.t1 = ahbVar2;
                    nhbVar.addView(ahbVar2.e);
                    nhbVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                dhbVar.a();
                ahb ahbVar3 = this.t1;
                if (ahbVar3 != null) {
                    ahbVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        ce8 ce8Var = this.C1;
        boolean z4 = ce8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            ce8 ce8Var2 = this.C1;
            this.w2 = ce8Var2;
            FrameLayout toolsView = ce8Var2 != null ? ce8Var2.getToolsView() : null;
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
            if (i7 == 1 && ce8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(ce8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, ol.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(hn4Var, (Property<hn4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.w1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -ol.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property2, ol.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -ol.M(32.0f), f));
                } else if (i7 == 0 && this.w1 != null) {
                    this.w2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(hn4Var, (Property<hn4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -ol.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, ol.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -ol.M(32.0f)));
                }
                zgbVar = this.s1;
                if (zgbVar == null) {
                    s53 s53Var = zgbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(s53Var, (Property<s53, Float>) property5, 0.0f, 1.0f));
                        s53 s53Var2 = this.s1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(s53Var2, (Property<s53, Float>) property6, ol.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property6, ol.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new fgb(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(s53Var, (Property<s53, Float>) property7, 1.0f, 0.0f));
                            s53 s53Var3 = this.s1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(s53Var3, (Property<s53, Float>) property8, f, ol.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property8, f, ol.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.s1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new fgb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                ahbVar = this.t1;
                if (ahbVar != null) {
                    s53 s53Var4 = ahbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(s53Var4, (Property<s53, Float>) property9, fArr));
                        s53 s53Var5 = this.t1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = ol.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(s53Var5, (Property<s53, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.t1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = ol.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.t1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new fgb(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(s53Var4, (Property<s53, Float>) property11, fArr6));
                        s53 s53Var6 = this.t1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = ol.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(s53Var6, (Property<s53, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.t1.r;
                        float M2 = ol.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.t1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new fgb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(o79Var, (Property<o79, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((wdbVar = this.L1) == null || TextUtils.isEmpty(wdbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (wdbVar2 = this.L1) != null && wdbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property13, fArr12));
                        bhb bhbVar = this.i0;
                        if (i == i4) {
                            bhbVar.setPivotY(bhbVar.getMeasuredHeight() * 0.2f);
                            i5 = ol.M(164.0f);
                        } else if (i == 0) {
                            bhbVar.setPivotY(bhbVar.getMeasuredHeight() * 0.6f);
                            i5 = ol.M(40.0f);
                        } else if (i == 2) {
                            bhbVar.setPivotY(f);
                            i5 = iybVar.getContentHeight() + ol.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (bhbVar.getHeight() - ((int) bhbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(bhbVar, (Property<bhb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(bhbVar, (Property<bhb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(bhbVar, (Property<bhb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        ud8Var = this.G1;
                        if (ud8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(ud8Var, (Property<ud8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        sd8Var = this.F1;
                        if (sd8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(sd8Var, (Property<sd8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(ehbVar, (Property<ehb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        beb bebVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(bebVar, (Property<beb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(bebVar, (Property<beb, Float>) property14, (i != -1 || i == 2) ? f5 : ol.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? ol.M(68.0f) : ol.M(64.0f) + (-(ol.M(12.0f) + ehbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - ol.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(o79Var, (Property<o79, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new rgb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (iybVar != null) {
                            wdb wdbVar6 = this.L1;
                            boolean z5 = (wdbVar6 == null || !wdbVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (iybVar.k0 != z5 || !z2) {
                                iybVar.k0 = z5;
                                if (!z2) {
                                    iybVar.j0.f(z5, true);
                                }
                                iybVar.invalidate();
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
                        this.s2.setInterpolator(j63.h);
                        this.s2.addListener(new jx0(this, i7, i, (byte) 4));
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
                arrayList.add(ObjectAnimator.ofFloat(o79Var, (Property<o79, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((wdbVar = this.L1) == null || TextUtils.isEmpty(wdbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property13, fArr122));
                bhb bhbVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(bhbVar2, (Property<bhb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(bhbVar2, (Property<bhb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                ud8Var = this.G1;
                if (ud8Var != null) {
                }
                sd8Var = this.F1;
                if (sd8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(ehbVar, (Property<ehb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                beb bebVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(bebVar2, (Property<beb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(bebVar2, (Property<beb, Float>) property142, (i != -1 || i == 2) ? f5 : ol.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? ol.M(68.0f) : ol.M(64.0f) + (-(ol.M(12.0f) + ehbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - ol.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(o79Var, (Property<o79, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (iybVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        zgbVar = this.s1;
        if (zgbVar == null) {
        }
        ahbVar = this.t1;
        if (ahbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(o79Var, (Property<o79, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((wdbVar = this.L1) == null || TextUtils.isEmpty(wdbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property132, fArr1222));
        bhb bhbVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(bhbVar22, (Property<bhb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(bhbVar22, (Property<bhb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        ud8Var = this.G1;
        if (ud8Var != null) {
        }
        sd8Var = this.F1;
        if (sd8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(ehbVar, (Property<ehb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        beb bebVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(bebVar22, (Property<beb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(bebVar22, (Property<beb, Float>) property1422, (i != -1 || i == 2) ? f5 : ol.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? ol.M(68.0f) : ol.M(64.0f) + (-(ol.M(12.0f) + ehbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - ol.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(o79Var, (Property<o79, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (iybVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        b66 b66Var = this.E;
        if (b66Var != null) {
            b66Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        tgb tgbVar;
        byte b = this.g0;
        vm2 vm2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !vm2Var.e && !H(), z);
        chb chbVar = this.B0;
        boolean i = chbVar.i();
        wm2 wm2Var = this.H0;
        wm2Var.setSelected(i);
        c0(this.o0, vm2Var == null || !vm2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || vm2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (tgbVar = this.C0) == null || !tgbVar.a || vm2Var.e || chbVar.i()) ? false : true, z);
        c0(wm2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || vm2Var.e) ? false : true, z);
        c0(this.I0, vm2Var.e, z);
        this.P0.e(z, chbVar.i() ? chbVar.getFilledProgress() : 0.0f);
        boolean z3 = vm2Var.e;
        fk5 fk5Var = this.o1;
        if (z3) {
            fk5Var.w();
        } else {
            fk5Var.f(true);
        }
        f(this.b2, z);
        ol.Q3(this.T0, this.P1 == -1 && this.g0 == 0, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z2 = true;
        }
        ol.Q3(this.S0, z2, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = zg7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = zg7.e1().getFloat("frontflash_warmth", 0.9f);
            jn4 jn4Var = this.s;
            jn4Var.o = f;
            jn4Var.n = jn4.f(f);
            jn4Var.g();
            jn4Var.p = zg7.e1().getFloat("frontflash_intensity", 1.0f);
            jn4Var.i();
        }
    }

    public final void n0() {
        mzb mzbVar = this.I0;
        mzbVar.setTranslationX(-0.0f);
        float alpha = (mzbVar.getAlpha() * ol.M(46.0f)) + 0.0f;
        nzb nzbVar = this.G0;
        nzbVar.setTranslationX(-alpha);
        float alpha2 = (nzbVar.getAlpha() * ol.M(46.0f)) + alpha;
        wm2 wm2Var = this.H0;
        wm2Var.setTranslationX(-alpha2);
        float alpha3 = (wm2Var.getAlpha() * ol.M(46.0f)) + alpha2;
        mzb mzbVar2 = this.F0;
        mzbVar2.setTranslationX(-alpha3);
        float alpha4 = (mzbVar2.getAlpha() * ol.M(46.0f)) + alpha3;
        hn4 hn4Var = this.o0;
        hn4Var.setTranslationX(0.0f);
        tw twVar = this.J0.a;
        twVar.setPadding((int) ((hn4Var.getAlpha() * ol.M(46.0f)) + 0.0f + ol.M(8.0f)), 0, (int) (alpha4 + ol.M(8.0f)), 0);
        twVar.invalidate();
    }

    public final void o() {
        tgb tgbVar = this.C0;
        if (tgbVar == null || tgbVar.getTextureView() == null) {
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
                f += ol.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.d2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        l79 l79Var = this.i1;
        if (l79Var != null) {
            int[] iArr = l79Var.e;
            wdb wdbVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (wdbVar == null || !wdbVar.y0) ? 0 : iArr[0] - 1;
                l79Var.I(i2, false, true);
                this.i1.K(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (wdbVar != null && wdbVar.y0) {
                i = iArr[0];
            }
            l79Var.K(i);
            l79 l79Var2 = this.i1;
            if (l79Var2 != null) {
                l79Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            sfb sfbVar = this.r0;
            if (sfbVar != null) {
                sfbVar.dismiss();
                this.r0 = null;
            }
            wdb wdbVar = this.L1;
            long j = 0;
            byte b = 0;
            if (wdbVar != null && !wdbVar.h) {
                if ((this.w && wdbVar.g) || wdbVar.b != 0) {
                    wdbVar.j = false;
                }
                wdbVar.i(false);
            }
            this.L1 = null;
            nic nicVar = this.S;
            dhb dhbVar = this.Y0;
            if (nicVar == null || dhbVar == null) {
                if (dhbVar != null && !z) {
                    dhbVar.set(null);
                }
                e(0.0f, z, new xfb(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                ix4.a().c(this.A2);
                int i = this.c;
                es7.f(i).n(this, es7.B5);
                es7.f(i).n(this, es7.c3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            mlc mlcVar = dhbVar.E;
            if (mlcVar != null) {
                mlcVar.f0();
                dhbVar.E.l0();
                dhbVar.E = null;
            }
            mlc mlcVar2 = dhbVar.y;
            if (mlcVar2 != null) {
                j = mlcVar2.S();
                dhbVar.y.f0();
                dhbVar.y.l0();
                dhbVar.y = null;
            }
            mlc mlcVar3 = dhbVar.e;
            if (mlcVar3 != null) {
                j = mlcVar3.S();
                dhbVar.e.f0();
                dhbVar.e.l0();
                dhbVar.e = null;
            }
            nicVar.a(Long.valueOf(j), new agb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        xfb xfbVar = new xfb(this, (byte) 3);
        sgb sgbVar = this.w1;
        wdb wdbVar = this.L1;
        if (sgbVar == null || wdbVar == null) {
            xfbVar.run();
            return;
        }
        wdbVar.f();
        boolean t0 = sgbVar.t0();
        boolean z = sgbVar.I0.getPainting().E;
        Utilities.g.c(new mba(this, sgbVar, wdbVar.i0, wdbVar.j0, wdbVar, z, t0, xfbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new tgb(this, activity, zg7.e1().getBoolean("stories_camera", false));
        eb9 eb9Var = this.P0;
        if (eb9Var != null) {
            eb9Var.h0 = 0.0f;
            eb9Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new egb(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : ol.M(46.0f));
        this.B0.setCameraView(this.C0);
        if (zg7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            zg7.e1().edit().putInt("storyhint2", zg7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!cu3.g0(this.C0.getContext()) || !zg7.e1().getBoolean("dualcam", cu3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && zg7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        gd1 gd1Var = this.D0;
        if (gd1Var == null) {
            gd1Var = new gd1(activity, new zfb(this, (byte) 4));
            this.D0 = gd1Var;
        }
        gd1Var.a(this.C0);
        nz9 nz9Var = this.E0;
        if (nz9Var != null) {
            chb chbVar = this.B0;
            Object blurRenderNode = chbVar.getBlurRenderNode();
            nz9Var.G = chbVar;
            nz9Var.H = blurRenderNode;
            nz9Var.invalidate();
        }
    }

    public final boolean q0() {
        tgb tgbVar;
        if ((!this.Q1 && !this.R1) || (tgbVar = this.C0) == null || !tgbVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        wdb wdbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (wdbVar = this.L1) == null) {
            return;
        }
        boolean z = wdbVar.K;
        byte b = 1;
        dhb dhbVar = this.Y0;
        if (z) {
            bitmap = null;
        } else {
            if (wdbVar.Z0 == null) {
                q = dhbVar.getPhotoBitmap();
            } else {
                egb egbVar = new egb(this, (byte) 4);
                Point point = ol.q;
                q = wdb.q(egbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            lkc textureView = dhbVar.getTextureView();
            int orientation = dhbVar.getOrientation();
            wdb wdbVar2 = this.L1;
            ce8 ce8Var = new ce8(this.b, textureView, bitmap, null, orientation, wdbVar2 != null ? wdbVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = ce8Var;
            this.r.addView(ce8Var);
            ae8 ae8Var = this.D1;
            if (ae8Var != null) {
                ae8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            dhbVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            sd8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            bhb bhbVar = this.i0;
            if (blurControl != null) {
                bhbVar.addView(blurControl);
            }
            ud8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                bhbVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new yfb(this, b));
            this.C1.getCancelTextView().setOnClickListener(new yfb(this, (byte) 2));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(ol.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        ax4 ax4Var = this.N0;
        chb chbVar = this.B0;
        if (ax4Var != null) {
            boolean z2 = chbVar != null && chbVar.i();
            ax4 ax4Var2 = this.N0;
            if (z2 == ax4Var2.Q) {
                return;
            } else {
                ax4Var = ax4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (ax4Var != null) {
            v();
        }
        ax4 ax4Var3 = new ax4(this, this.c, this.b, this.a, this.n2, z, !z, chbVar != null && chbVar.i());
        this.N0 = ax4Var3;
        ax4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(chbVar.i());
        this.N0.setMaxCount(Math.min(10, rm2.b() - chbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new xfb(this, (byte) 17));
        byte b = 2;
        this.N0.setOnSelectListener(new eq2(this, z, b));
        this.N0.setOnSelectMultipleListener(new kl6(this, b));
        u86 u86Var = this.m2;
        if (u86Var != null) {
            xr0 xr0Var = this.N0.e;
            xr0Var.B = u86Var;
            xr0Var.k0();
        }
        this.n.addView(this.N0, tye.e(-1, -1, es7.D1));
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
        wdb wdbVar;
        dhb dhbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        zf9 renderView;
        bhb bhbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        dhb dhbVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = dhbVar2.getPaintSize();
        wdb wdbVar2 = this.L1;
        Bitmap decodeFile = (wdbVar2 == null || !(wdbVar2.c || wdbVar2.g || this.I1 != null) || (file2 = wdbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        wdb wdbVar3 = this.L1;
        boolean z6 = false;
        if (wdbVar3 == null || (!(wdbVar3.c || wdbVar3.g || this.I1 != null) || (file = wdbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                bhb bhbVar2 = this.i0;
                int measuredWidth = bhbVar2.getMeasuredWidth();
                int measuredHeight = bhbVar2.getMeasuredHeight();
                wdbVar = this.L1;
                if (wdbVar != null || wdbVar.M) {
                    dhbVar = dhbVar2;
                    z2 = false;
                } else {
                    dhbVar = dhbVar2;
                    z2 = true;
                }
                File file3 = wdbVar != null ? null : wdbVar.L;
                if (wdbVar == null && wdbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (wdbVar != null || wdbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = dhbVar.getOrientation();
                wdb wdbVar4 = this.L1;
                ArrayList arrayList = wdbVar4 != null ? wdbVar4.T0 : null;
                ds6 ds6Var = new ds6();
                l10 l10Var = this.t0;
                dhb dhbVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                sgb sgbVar = new sgb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, wdbVar4, measuredWidth, measuredHeight, ds6Var, this.s0, this.a, l10Var, dhbVar3);
                this.w1 = sgbVar;
                wdb wdbVar5 = this.L1;
                sgbVar.setHasAudio(wdbVar5 == null && wdbVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    bhbVar = bhbVar2;
                    bhbVar.addView(this.x1);
                } else {
                    bhbVar = bhbVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    bhbVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    bhbVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    bhbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    bhbVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new xfb(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new xfb(this, (byte) 14));
                sgb sgbVar2 = this.w1;
                sgbVar2.L0.setVisibility(0);
                sgbVar2.I0.setVisibility(0);
                sgbVar2.J0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        bhb bhbVar22 = this.i0;
        int measuredWidth2 = bhbVar22.getMeasuredWidth();
        int measuredHeight2 = bhbVar22.getMeasuredHeight();
        wdbVar = this.L1;
        if (wdbVar != null) {
        }
        dhbVar = dhbVar2;
        z2 = false;
        if (wdbVar != null) {
        }
        if (wdbVar == null) {
        }
        z3 = false;
        if (wdbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = dhbVar.getOrientation();
        wdb wdbVar42 = this.L1;
        ArrayList arrayList2 = wdbVar42 != null ? wdbVar42.T0 : null;
        ds6 ds6Var2 = new ds6();
        l10 l10Var2 = this.t0;
        dhb dhbVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        sgb sgbVar3 = new sgb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, wdbVar42, measuredWidth2, measuredHeight2, ds6Var2, this.s0, this.a, l10Var2, dhbVar32);
        this.w1 = sgbVar3;
        wdb wdbVar52 = this.L1;
        sgbVar3.setHasAudio(wdbVar52 == null && wdbVar52.y != null);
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
        this.w1.setOnDoneButtonClickedListener(new xfb(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new xfb(this, (byte) 14));
        sgb sgbVar22 = this.w1;
        sgbVar22.L0.setVisibility(0);
        sgbVar22.I0.setVisibility(0);
        sgbVar22.J0.setVisibility(0);
    }

    public final void u(boolean z) {
        gd1 gd1Var = this.D0;
        if (gd1Var != null) {
            gd1Var.f = null;
            Utilities.e.a((v39) gd1Var.h);
            this.D0 = null;
            chb chbVar = this.B0;
            if (chbVar != null) {
                chbVar.c.b(null);
            }
        }
        nz9 nz9Var = this.E0;
        if (nz9Var != null) {
            nz9Var.G = null;
            nz9Var.H = null;
            nz9Var.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new xfb(this, (byte) 9));
                return;
            }
            b0(new xfb(this, (byte) 10));
            this.C0.destroy(true, null);
            ol.C2(this.C0);
            chb chbVar2 = this.B0;
            if (chbVar2 != null) {
                chbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        ax4 ax4Var = this.N0;
        if (ax4Var == null) {
            return;
        }
        this.n.removeView(ax4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        nva nvaVar = this.p2;
        if (nvaVar != null) {
            nvaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        ce8 ce8Var = this.C1;
        if (ce8Var == null) {
            return;
        }
        ce8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        bhb bhbVar = this.i0;
        if (textureView != null) {
            bhbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        sd8 sd8Var = this.F1;
        if (sd8Var != null) {
            bhbVar.removeView(sd8Var);
            this.F1 = null;
        }
        ud8 ud8Var = this.G1;
        if (ud8Var != null) {
            bhbVar.removeView(ud8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        sgb sgbVar = this.w1;
        if (sgbVar != null) {
            sgbVar.L0.removeAllViews();
            sgb sgbVar2 = this.w1;
            fd1 fd1Var = sgbVar2.e2;
            if (fd1Var != null) {
                fd1Var.b.c();
                gd1 gd1Var = fd1Var.c;
                if (gd1Var != null) {
                    gd1Var.e();
                    fd1Var.c = null;
                }
            }
            sgbVar2.I0.h();
            sgbVar2.L0.setVisibility(8);
            sgbVar2.K0.setVisibility(8);
            sgbVar2.y0.postRunnable(new rk6((byte) 12));
            r18 r18Var = sgbVar2.i2;
            if (r18Var != null) {
                r18Var.dismiss();
            }
            jo2 jo2Var = sgbVar2.N1;
            if (jo2Var != null) {
                jo2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            zf9 zf9Var = this.x1;
            bhb bhbVar = this.i0;
            if (zf9Var != null) {
                bhbVar.removeView(zf9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                bhbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                bhbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                bhbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                bhbVar.removeView(view4);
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
