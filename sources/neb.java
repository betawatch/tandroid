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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class neb implements ss7 {
    public static neb K2;
    public String A0;
    public cf9 A1;
    public boolean A2;
    public h4c B0;
    public View B1;
    public xcb B2;
    public rcb C0;
    public View C1;
    public w03 C2;
    public il2 D0;
    public View D1;
    public final jdb D2;
    public final ceb E0;
    public View E1;
    public boolean E2;
    public tdb F0;
    public ge8 F1;
    public boolean F2;
    public n39 G0;
    public final ee8 G1;
    public boolean G2;
    public final s56 H;
    public final ey9 H0;
    public TextureView H1;
    public ydb H2;
    public ValueAnimator I;
    public final o0f I0;
    public wd8 I1;
    public float I2;
    public jeb J;
    public final p0f J0;
    public yd8 J1;
    public ValueAnimator J2;
    public float K;
    public final nl2 K0;
    public File K1;
    public final RectF L;
    public final o0f L0;
    public ArrayList L1;
    public float M;
    public final ml2 M0;
    public ArrayList M1;
    public boolean N;
    public final ppf N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public bbb O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public uw4 Q0;
    public long Q1;
    public long R;
    public vs3 R0;
    public boolean R1;
    public boolean S;
    public final ka9 S0;
    public int S1;
    public final ep T;
    public final k61 T0;
    public boolean T1;
    public Runnable U;
    public final ldb U0;
    public boolean U1;
    public vjf V;
    public final vm4 V0;
    public boolean V1;
    public int W;
    public final vm4 W0;
    public boolean W1;
    public int X;
    public final sj5 X0;
    public float X1;
    public int Y;
    public final sj5 Y0;
    public int Y1;
    public boolean Z;
    public final ucg Z0;
    public boolean Z1;
    public final j63 a;
    public boolean a0;
    public final wj5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final deb b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final oze d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final fpf e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final qr8 f1;
    public boolean f2;
    public final RectF g0;
    public final eeb g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final kdb h1;
    public boolean h2;
    private final Path i0;
    public final fs3 i1;
    public Runnable i2;
    public byte j0;
    public a79 j1;
    public AnimatorSet j2;
    public int k0;
    public final d79 k1;
    public q8b k2;
    public final beb l0;
    public a79 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final meb n;
    public final LinearLayout n0;
    public final i91 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final wj5 o1;
    public boolean o2;
    public final kna p0;
    public final wj5 p1;
    public k86 p2;
    public final FrameLayout q0;
    public final wj5 q1;
    public ur6 q2;
    public final geb r;
    public final vm4 r0;
    public final wj5 r1;
    public ValueAnimator r2;
    public final xm4 s;
    public final e6a s0;
    public final rr8 s1;
    public ata s2;
    public final kpa t0;
    public final qcf t1;
    public Boolean t2;
    public tcb u0;
    public yc1 u1;
    public zcb u2;
    public final nn0 v0;
    public zdb v1;
    public AnimatorSet v2;
    public boolean w;
    public final k20 w0;
    public aeb w1;
    public boolean w2;
    public long x;
    public final ti8 x0;
    public final oze x1;
    public int x2;
    public feb y;
    public boolean y0;
    public final k61 y1;
    public ArrayList y2;
    public long z0;
    public sdb z1;
    public keb z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [jdb] */
    public neb(Activity activity, int i) {
        j63 j63Var = new j63();
        this.a = j63Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new ep((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new rcb();
        this.L1 = null;
        this.M1 = null;
        this.N1 = null;
        this.S1 = 0;
        this.T1 = false;
        this.U1 = false;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = -3;
        this.a2 = false;
        odb odbVar = new odb(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new bx4() { // from class: jdb
            @Override // bx4
            public final void a(yw4 yw4Var, int[] iArr) {
                ka9 ka9Var = neb.this.S0;
                if (ka9Var != null) {
                    ka9Var.h();
                }
            }
        };
        this.b = activity;
        this.c = i;
        this.H = LaunchActivity.d0();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.h = layoutParams;
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.format = -3;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        pm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        meb mebVar = new meb(this, activity);
        this.n = mebVar;
        byte b = 7;
        ddb ddbVar = new ddb(this, b);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(mebVar, ddbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        xm4 xm4Var = new xm4(activity, windowManager, this.n, layoutParams);
        this.s = xm4Var;
        xm4Var.a(new wdb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        meb mebVar2 = this.n;
        geb gebVar = new geb(this, activity);
        this.r = gebVar;
        mebVar2.addView(gebVar);
        geb gebVar2 = this.r;
        beb bebVar = new beb(this, activity);
        this.l0 = bebVar;
        gebVar2.addView(bebVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new nn0(this.l0);
        this.w0 = new k20();
        geb gebVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        gebVar3.addView(frameLayout);
        geb gebVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        gebVar4.addView(frameLayout2);
        geb gebVar5 = this.r;
        kna knaVar = new kna(b, activity, this);
        this.p0 = knaVar;
        gebVar5.addView(knaVar);
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        geb gebVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        gebVar6.addView(frameLayout3);
        c41.a(this.n, new k00((byte) 16));
        ceb cebVar = new ceb(this, activity, this.v0, this.r, j63Var);
        this.E0 = cebVar;
        meb mebVar3 = this.n;
        Objects.requireNonNull(mebVar3);
        cebVar.setCancelGestures(new ocb(mebVar3, (byte) 1));
        this.E0.setResetState(new xcb(this, (byte) 21));
        this.l0.addView(this.E0, g2i.e(-1, -1, ws7.D1));
        this.E0.setOnClickListener(new fdb(this, (byte) 13));
        beb bebVar2 = this.l0;
        boolean z = this.N;
        bebVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        beb bebVar3 = this.l0;
        float M = pm.M(12.0f);
        jk jkVar = yqf.a;
        bebVar3.setOutlineProvider(new wqf(0, M));
        this.l0.setClipToOutline(true);
        xcb xcbVar = new xcb(this, (byte) 22);
        ee8 ee8Var = new ee8(activity);
        ee8Var.a = new TextPaint(1);
        ee8Var.b = new TextPaint(1);
        t43 t43Var = t43.h;
        ee8Var.s = new un(ee8Var, 0L, 350L, t43Var);
        ee8Var.M = new sr7(ee8Var, (byte) 29);
        ee8Var.y = xcbVar;
        this.G1 = ee8Var;
        deb debVar = new deb(this, activity, this.v0, this.w0);
        this.b1 = debVar;
        debVar.setCollageView(this.E0);
        deb debVar2 = this.b1;
        debVar2.w = new xcb(this, (byte) 23);
        byte b2 = 24;
        debVar2.setOnTapListener(new xcb(this, b2));
        this.b1.setVisibility(8);
        deb debVar3 = this.b1;
        byte b3 = 25;
        debVar3.R = new xcb(this, b3);
        this.l0.addView(debVar3, g2i.e(-1, -1, ws7.D1));
        this.l0.addView(this.G1, g2i.e(-1, -1, ws7.D1));
        meb mebVar4 = this.n;
        byte b4 = 16;
        byte b5 = 8;
        eeb eebVar = new eeb(this, activity, mebVar4, mebVar4, this.r, j63Var, this.v0);
        this.g1 = eebVar;
        eebVar.setAccount(i);
        this.g1.setUiBlurBitmap(new qba(b3));
        c41.a(this.p0, new pz(this, b2));
        this.g1.setOnHeightUpdate(new ycb(this, (byte) 14));
        byte b6 = 5;
        this.g1.setOnPeriodUpdate(new ycb(this, b6));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new ycb(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new ycb(this, b));
        ti8 ti8Var = new ti8(b4, activity, this);
        this.x0 = ti8Var;
        this.r.addView(ti8Var);
        oze ozeVar = new oze(activity, this.r, this.l0, j63Var, this.v0);
        this.d1 = ozeVar;
        ozeVar.setOnTimelineClick(new xcb(this, (byte) 17));
        this.d1.setOnHeightChange(new xcb(this, (byte) 18));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, g2i.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d1.setTimeHintContainer(this.c1);
        fpf fpfVar = new fpf(activity);
        this.e1 = fpfVar;
        fpfVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, g2i.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, g2i.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, g2i.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        oze ozeVar2 = new oze(activity, this.r, this.l0, j63Var, this.v0);
        this.x1 = ozeVar2;
        ozeVar2.b1 = true;
        ozeVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, g2i.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        kdb kdbVar = new kdb(this, activity, j63Var, this.v0);
        this.h1 = kdbVar;
        kdbVar.setVisibility(8);
        this.p0.addView(this.h1, g2i.e(-1, -2, 85));
        vm4 vm4Var = new vm4(activity);
        this.r0 = vm4Var;
        vm4Var.setContentDescription(rf6.M0(2131754874, null));
        vm4 vm4Var2 = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        vm4Var2.setScaleType(scaleType);
        this.r0.setImageResource(R.drawable.msg_photo_back);
        vm4 vm4Var3 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vm4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(ave.d0(553648127, 1, -1));
        this.r0.setOnClickListener(new fdb(this, (byte) 2));
        this.m0.addView(this.r0, g2i.e(56, 56, 51));
        this.s.a(this.r0);
        e6a e6aVar = new e6a(activity, i);
        this.s0 = e6aVar;
        e6aVar.a(false, false);
        this.s0.setOnClickListener(new su8(this, activity, (byte) 28));
        this.m0.addView(this.s0, g2i.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        kpa kpaVar = new kpa(activity);
        this.t0 = kpaVar;
        kpaVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(pm.o());
        this.t0.l(rf6.M0(2131745884, null), false);
        this.t0.getPaint().setShadowLayer(pm.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(pm.M(144.0f));
        this.m0.addView(this.t0, g2i.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, g2i.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        ycb ycbVar = new ycb(this, b5);
        meb mebVar5 = this.n;
        fs3 fs3Var = new fs3(activity);
        fs3Var.x = true;
        fs3Var.y = true;
        fs3Var.h = ycbVar;
        fs3Var.a = i;
        fs3Var.b = mebVar5;
        fs3Var.setScaleType(scaleType);
        fs3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        fs3Var.setBackground(ave.d0(553648127, 1, -1));
        fs3Var.setVisibility(8);
        fs3Var.setAlpha(0.0f);
        fs3Var.setOnClickListener(new dg3(fs3Var, (byte) 6));
        fs3Var.f = new mi2(pm.M(18.0f), pm.M(2.0f), -1);
        fs3Var.d();
        this.i1 = fs3Var;
        wj5 wj5Var = new wj5(activity, 1);
        wj5Var.p(1.0f, -71.0f);
        wj5Var.d = 2000L;
        wj5Var.b0 = false;
        wj5Var.L.r(true, false);
        this.o1 = wj5Var;
        wj5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        this.m0.addView(this.o1, g2i.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        d79 d79Var = new d79(activity);
        this.k1 = d79Var;
        d79Var.setScaleType(scaleType);
        d79 d79Var2 = this.k1;
        bbb bbbVar = this.O1;
        d79Var2.setImageResource((bbbVar == null || !bbbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(ave.d0(553648127, 1, -1));
        this.k1.setOnClickListener(new fdb(this, (byte) 3));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        i91 i91Var = new i91(activity);
        this.n1 = i91Var;
        i91Var.setBackground(ave.d0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new fdb(this, (byte) 4));
        this.n0.addView(this.n1, g2i.r(46, 56, 53));
        this.n0.addView(this.k1, g2i.r(46, 56, 53));
        this.n0.addView(this.i1, g2i.e(46, 56, 53));
        o0f o0fVar = new o0f(activity);
        this.I0 = o0fVar;
        o0fVar.setBackground(ave.d0(553648127, 1, -1));
        this.I0.setOnClickListener(new fdb(this, b6));
        this.I0.setOnLongClickListener(new lu(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, g2i.e(56, 56, 53));
        p0f p0fVar = new p0f(activity);
        this.J0 = p0fVar;
        p0fVar.setContentDescription(rf6.M0(2131754882, null));
        this.J0.setOnClickListener(new fdb(this, (byte) 6));
        boolean g0 = au3.g0(activity);
        this.J0.setVisibility(g0 ? 0 : 8);
        this.J0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, g2i.e(56, 56, 53));
        nl2 nl2Var = new nl2(activity);
        this.K0 = nl2Var;
        nl2Var.setContentDescription(rf6.M0(2131754891, null));
        this.K0.setBackground(ave.d0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (il2) il2.a().get(6);
        }
        this.K0.setOnClickListener(new fdb(this, (byte) 7));
        this.K0.a(new jl2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, g2i.e(56, 56, 53));
        o0f o0fVar2 = new o0f(activity);
        this.L0 = o0fVar2;
        o0fVar2.setContentDescription(rf6.M0(2131754890, null));
        this.L0.setBackground(ave.d0(553648127, 1, -1));
        this.L0.a(new jl2(new il2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        this.L0.setOnClickListener(new fdb(this, b5));
        this.s.a(this.L0);
        this.m0.addView(this.L0, g2i.e(56, 56, 53));
        ml2 ml2Var = new ml2(activity, this.s);
        this.M0 = ml2Var;
        ml2Var.a.B0(6);
        this.M0.setSelected((il2) null);
        this.M0.setOnLayoutClick(new ycb(this, (byte) 9));
        this.m0.addView(this.M0, g2i.e(-1, 56, 53));
        wj5 wj5Var2 = new wj5(activity, 1);
        wj5Var2.p(1.0f, -20.0f);
        wj5Var2.d = 5000L;
        wj5Var2.j(true);
        wj5Var2.v(rf6.M0(2131744131, null));
        wj5Var2.u0 = new doa(b5);
        this.p1 = wj5Var2;
        wj5Var2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        this.m0.addView(this.p1, g2i.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        wj5 wj5Var3 = new wj5(activity, 2);
        wj5Var3.p(0.0f, 28.0f);
        wj5Var3.d = 5000L;
        wj5Var3.r(true);
        this.q1 = wj5Var3;
        this.m0.addView(wj5Var3, g2i.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        wj5 wj5Var4 = new wj5(activity, 1);
        wj5Var4.p(1.0f, -20.0f);
        wj5Var4.d = 5000L;
        wj5Var4.v(rf6.M0(2131744118, null));
        this.r1 = wj5Var4;
        wj5Var4.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        this.m0.addView(this.r1, g2i.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ppf ppfVar = new ppf(activity);
        Paint paint = new Paint(1);
        ppfVar.a = paint;
        Paint paint2 = new Paint(1);
        ppfVar.b = paint2;
        ppfVar.e = new un(ppfVar, 0L, 250L, t43Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        wo woVar = new wo(false, true, true);
        ppfVar.c = woVar;
        woVar.n(0.3f, 250L, t43Var);
        woVar.w(pm.M(13.0f));
        woVar.u(-1);
        woVar.x(pm.o());
        woVar.setCallback(ppfVar);
        woVar.b = 1;
        ppfVar.a(0L, false);
        this.N0 = ppfVar;
        i0(false, false);
        this.m0.addView(this.N0, g2i.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        ka9 ka9Var = new ka9(activity);
        this.S0 = ka9Var;
        ka9Var.setDelegate(odbVar);
        ka9 ka9Var2 = this.S0;
        boolean z2 = this.S1 == 1;
        ka9Var2.r0 = -1.0f;
        ka9Var2.s0 = z2;
        ka9Var2.invalidate();
        this.o0.addView(this.S0, g2i.e(-1, 100, 87));
        this.s.a(this.S0);
        this.S0.e(true, this.E0.i() ? this.E0.getFilledProgress() : 0.0f);
        k61 k61Var = new k61(j63Var, activity, true);
        this.T0 = k61Var;
        k61Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(rf6.M0(2131748424, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, g2i.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new fdb(this, (byte) 9));
        wj5 wj5Var5 = new wj5(activity, 3);
        wj5Var5.r(true);
        wj5Var5.v(rf6.M0(2131744129, null));
        wj5Var5.h = pm.M(320.0f);
        wj5Var5.d = 5000L;
        wj5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = wj5Var5;
        this.o0.addView(wj5Var5, g2i.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        ucg ucgVar = new ucg(activity);
        this.Z0 = ucgVar;
        ucgVar.Q = false;
        ucgVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, g2i.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new ddb(this, (byte) 8));
        ucg ucgVar2 = this.Z0;
        this.X1 = 0.0f;
        ucgVar2.b(false, 0.0f);
        ey9 ey9Var = new ey9(activity, i, new xcb(this, (byte) 20));
        this.H0 = ey9Var;
        ey9Var.c = new ycb(this, (byte) 10);
        this.o0.addView(ey9Var, g2i.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        ldb ldbVar = new ldb(this, activity);
        this.U0 = ldbVar;
        ldbVar.setOnSwitchModeListener(new ycb(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new ycb(this, (byte) 12));
        this.q0.addView(this.U0, g2i.e(-1, 48, 55));
        this.s.a(this.U0);
        vm4 vm4Var4 = new vm4(activity);
        this.V0 = vm4Var4;
        vm4Var4.setContentDescription(rf6.M0(2131754747, null));
        this.V0.setImageResource(R.drawable.stream_flip);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(ave.d0(553648127, 1, -1));
        this.q0.addView(this.V0, g2i.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new fdb(this, (byte) 10));
        vm4 vm4Var5 = new vm4(activity);
        this.W0 = vm4Var5;
        vm4Var5.setContentDescription(rf6.M0(2131748426, null));
        this.W0.setImageResource(R.drawable.stream_settings);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(ave.d0(553648127, 1, -1));
        this.q0.addView(this.W0, g2i.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new fdb(this, (byte) 11));
        sj5 sj5Var = new sj5(activity);
        this.X0 = sj5Var;
        this.q0.addView(sj5Var, g2i.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        sj5 sj5Var2 = new sj5(activity);
        this.Y0 = sj5Var2;
        sj5Var2.a.t(rf6.M0(2131744117, null), false, true);
        sj5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, g2i.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        k61 k61Var2 = new k61(j63Var, activity, true);
        k61Var2.setRoundRadius(24);
        this.y1 = k61Var2;
        k61Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(rf6.M0(2131744103, null), false, true);
        this.y1.setOnClickListener(new fdb(this, (byte) 12));
        this.q0.addView(this.y1, g2i.d(-1, 48.0f, ws7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        qr8 qr8Var = new qr8(activity);
        qr8Var.b = new ArrayList();
        qr8Var.e = true;
        qr8Var.h = true;
        View view = new View(activity);
        qr8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        qr8Var.addView(view, g2i.e(-1, -1, ws7.D1));
        qr8Var.a(0, R.drawable.media_draw, rf6.M0(2131754809, null));
        qr8Var.a(2, R.drawable.msg_photo_sticker, rf6.M0(2131754751, null));
        qr8Var.a(1, R.drawable.msg_photo_text2, rf6.M0(2131754802, null));
        qr8Var.a(3, R.drawable.media_crop, rf6.M0(2131751622, null));
        qr8Var.a(4, R.drawable.msg_photo_settings, rf6.M0(2131754806, null));
        String M0 = rf6.M0(2131745163, null);
        qr8Var.d = M0;
        qr8Var.e = true;
        pr8 pr8Var = new pr8(qr8Var, activity, M0, true);
        qr8Var.c = pr8Var;
        pr8Var.setContentDescription(rf6.M0(2131745163, null));
        qr8Var.addView(qr8Var.c, g2i.c(-2.0f, -2));
        qr8Var.e();
        this.f1 = qr8Var;
        qr8Var.setVisibility(8);
        this.f1.setOnClickListener(new ycb(this, (byte) 13));
        this.q0.addView(this.f1, g2i.e(-1, 52, 23));
        qcf qcfVar = new qcf(activity);
        this.t1 = qcfVar;
        qcfVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, g2i.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        rr8 rr8Var = new rr8(activity, i, j63Var);
        this.s1 = rr8Var;
        this.l0.addView(rr8Var, g2i.e(-1, -1, ws7.D1));
        m0(false);
    }

    public static neb D(Activity activity, int i) {
        neb nebVar = K2;
        if (nebVar != null && (nebVar.b != activity || nebVar.c != i)) {
            nebVar.p(false);
            nebVar = null;
            K2 = null;
        }
        if (nebVar != null) {
            return nebVar;
        }
        neb nebVar2 = new neb(activity, i);
        K2 = nebVar2;
        return nebVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = c50.e(context, R.drawable.story_camera);
        int M = pm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new xdb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        neb nebVar = K2;
        if (nebVar != null) {
            nebVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        bbb bbbVar = this.O1;
        if (bbbVar != null) {
            return bbbVar.r();
        }
        return 1;
    }

    public final String B() {
        tdb tdbVar = this.F0;
        if (tdbVar == null || tdbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.F0.isFrontface() || this.F0.getCameraSession().hasFlashModes()) {
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.y2.get(this.x2);
    }

    public final vs3 C() {
        if (this.R0 == null) {
            vs3 vs3Var = new vs3(this.b);
            this.R0 = vs3Var;
            this.o0.addView(vs3Var, g2i.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        tdb tdbVar = this.F0;
        if (tdbVar == null || tdbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.F0.isFrontface() || this.F0.getCameraSession().hasFlashModes()) {
            return this.F0.getCameraSession().getNextFlashMode();
        }
        n();
        ArrayList arrayList = this.y2;
        return (String) arrayList.get(this.x2 + 1 >= arrayList.size() ? 0 : this.x2 + 1);
    }

    public final ImageView F() {
        if (this.m1 == null) {
            a79 a79Var = new a79(R.raw.sun_outline, pm.M(28.0f), pm.M(28.0f), true, null);
            this.l1 = a79Var;
            a79Var.h = true;
            bbb bbbVar = this.O1;
            if (bbbVar == null || !bbbVar.y0) {
                a79Var.L(0);
                this.l1.I(0);
            } else {
                a79Var.I(35);
                this.l1.L(36);
            }
            this.l1.d0 = true;
            int u0 = ave.u0(ave.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(ave.d0(553648127, 1, -1));
            this.m1.setOnClickListener(new fdb(this, (byte) 14));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, g2i.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        sdb sdbVar = this.z1;
        if (sdbVar == null) {
            return;
        }
        this.z2 = null;
        sdbVar.getTopLayout().setAlpha(0.0f);
        this.z1.getTopLayout().setTranslationY(-pm.M(16.0f));
        this.z1.getBottomLayout().setAlpha(0.0f);
        this.z1.getBottomLayout().setTranslationY(pm.M(48.0f));
        this.z1.getWeightChooserView().setTranslationX(-pm.M(32.0f));
        this.z1.setVisibility(8);
    }

    public final boolean H() {
        return !this.e2 && (this.E0.i() ? this.E0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        uw4 uw4Var;
        if (this.a0 || (uw4Var = this.Q0) == null) {
            return false;
        }
        return uw4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) pm.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + pm.m)));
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
        bbb bbbVar;
        bbb bbbVar2;
        k61 k61Var;
        kpa kpaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        bbb bbbVar3;
        bbb bbbVar4;
        bbb bbbVar5;
        bbb bbbVar6;
        tdb tdbVar;
        byte b = this.j0;
        if (i == b) {
            return;
        }
        this.j0 = i;
        AnimatorSet animatorSet = this.m2;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        N(b, i);
        qr8 qr8Var = this.f1;
        if (qr8Var != null) {
            qr8Var.b(i == 1, z);
        }
        ml2 ml2Var = this.M0;
        i0(i == 0 && this.S1 == 1 && !ml2Var.e && !H(), z);
        if (i != 1) {
            this.e1.a(z);
        }
        c0(this.r0, !ml2Var.e, z);
        c0(this.I0, (this.e2 || i != 0 || ml2Var.e || this.c2 == null || H()) ? false : true, z);
        boolean z2 = this.e2;
        ceb cebVar = this.E0;
        c0(this.J0, (z2 || i != 0 || (tdbVar = this.F0) == null || !tdbVar.a || ml2Var.e || cebVar.i()) ? false : true, true);
        c0(this.K0, (this.e2 || i != 0 || ml2Var.e) ? false : true, z);
        m0(z);
        fs3 fs3Var = this.i1;
        i91 i91Var = this.n1;
        d79 d79Var = this.k1;
        oze ozeVar = this.x1;
        oze ozeVar2 = this.d1;
        k61 k61Var2 = this.y1;
        kpa kpaVar2 = this.t0;
        eeb eebVar = this.g1;
        sj5 sj5Var = this.Y0;
        sj5 sj5Var2 = this.X0;
        ey9 ey9Var = this.H0;
        deb debVar = this.b1;
        kna knaVar = this.p0;
        ldb ldbVar = this.U0;
        ka9 ka9Var = this.S0;
        if (!z) {
            tdb tdbVar2 = this.F0;
            if (tdbVar2 != null) {
                tdbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            debVar.setAlpha(((i != 1 || cebVar.i()) && i != 2) ? 0.0f : 1.0f);
            cebVar.setAlpha((i == 0 || (i == 1 && cebVar.i())) ? 1.0f : 0.0f);
            ka9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            ka9Var.setTranslationY(i == 0 ? 0.0f : pm.M(16.0f));
            ey9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            ldbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            ldbVar.setTranslationY((i != 0 || H()) ? pm.M(16.0f) : 0.0f);
            sj5Var2.setAlpha((i == 0 && this.e2 && !H()) ? 1.0f : 0.0f);
            sj5Var.setAlpha((i == 0 && !this.e2 && H()) ? 0.6f : 0.0f);
            knaVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            knaVar.setTranslationY((i == 1 || i == 2) ? 0.0f : pm.M(12.0f));
            eebVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            d79Var.setAlpha((i == 1 && this.S1 == 1) ? 1.0f : 0.0f);
            i91Var.setAlpha((i != 1 || (this.S1 != 1 && ((bbbVar2 = this.O1) == null || TextUtils.isEmpty(bbbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            fs3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.m1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (bbbVar = this.O1) != null && bbbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            ozeVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            ozeVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            kpaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            k61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.m2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        tdb tdbVar3 = this.F0;
        if (tdbVar3 != null) {
            k61Var = k61Var2;
            kpaVar = kpaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(tdbVar3, (Property<tdb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            k61Var = k61Var2;
            kpaVar = kpaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || cebVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(debVar, (Property<deb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && cebVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(cebVar, (Property<ceb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ka9Var, (Property<ka9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : pm.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(ka9Var, (Property<ka9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ey9Var, (Property<ey9, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(ldbVar, (Property<ldb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(ldbVar, (Property<ldb, Float>) property2, (i != 0 || H()) ? pm.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(sj5Var2, (Property<sj5, Float>) property, (i == 0 && this.e2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(sj5Var, (Property<sj5, Float>) property, (i == 0 && !this.e2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(knaVar, (Property<kna, Float>) property, ((i == 1 && ((bbbVar6 = this.O1) == null || bbbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((bbbVar5 = this.O1) == null || bbbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = pm.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(knaVar, (Property<kna, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(eebVar, (Property<eeb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(kpaVar, (Property<kpa, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(k61Var, (Property<k61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(ozeVar2, (Property<oze, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(ozeVar, (Property<oze, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(i91Var, (Property<i91, Float>) property, (i == 1 || (this.S1 != 1 && ((bbbVar4 = this.O1) == null || TextUtils.isEmpty(bbbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(fs3Var, (Property<fs3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.m1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (bbbVar3 = this.O1) != null && bbbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<ucg, Float>) property, 0.0f));
                this.m2.playTogether(arrayList);
                this.m2.addListener(new pdb(this, b, i));
                this.m2.setDuration(460L);
                this.m2.setInterpolator(t43.h);
                this.m2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(knaVar, (Property<kna, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(eebVar, (Property<eeb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(kpaVar, (Property<kpa, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(k61Var, (Property<k61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ozeVar2, (Property<oze, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ozeVar, (Property<oze, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(i91Var, (Property<i91, Float>) property, (i == 1 || (this.S1 != 1 && ((bbbVar4 = this.O1) == null || TextUtils.isEmpty(bbbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(fs3Var, (Property<fs3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.m1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<ucg, Float>) property, 0.0f));
        this.m2.playTogether(arrayList);
        this.m2.addListener(new pdb(this, b, i));
        this.m2.setDuration(460L);
        this.m2.setInterpolator(t43.h);
        this.m2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.W1 || this.O1 == null) {
            return;
        }
        q8b q8bVar = this.k2;
        if (q8bVar != null) {
            pm.r(q8bVar);
        }
        this.l2 = true;
        this.W1 = true;
        this.k2 = new q8b(this, runnable, (byte) 22);
        deb debVar = this.b1;
        debVar.setAlpha(0.0f);
        debVar.setVisibility(0);
        debVar.n(this.O1, this.k2, j);
        debVar.q(this.O1, false);
        pm.i3(this.k2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        bbb bbbVar;
        bbb bbbVar2;
        bbb bbbVar3;
        sdb sdbVar;
        bbb bbbVar4;
        sdb sdbVar2;
        sdb sdbVar3;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            eeb eebVar = this.g1;
            if (eebVar != null && eebVar.R1) {
                eebVar.Q1 = false;
                eebVar.z(false, false);
                return false;
            }
            if (this.U1) {
                ka9 ka9Var = this.S0;
                if (ka9Var.v0) {
                    ka9Var.v0 = false;
                    ka9Var.z0 = SystemClock.elapsedRealtime();
                    ka9Var.y0 = true;
                    ((odb) ka9Var.a).e(false);
                    ka9Var.N.c(false);
                    ka9Var.O.c(false);
                    ka9Var.P.c(false);
                    ka9Var.invalidate();
                    return false;
                }
            } else if (!this.T1 && !eebVar.p()) {
                kdb kdbVar = this.h1;
                if (kdbVar.Q) {
                    kdbVar.d(false, true);
                    return false;
                }
                uw4 uw4Var = this.Q0;
                if (uw4Var != null) {
                    t7 t7Var = uw4Var.K;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.q2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (uw4Var.w.c()) {
                        pm.x1(searchField);
                        return false;
                    }
                    uw4Var.y.G(t7Var.U(true));
                    return false;
                }
                if (this.k0 != 0 || (sdbVar3 = this.z1) == null || !sdbVar3.r0()) {
                    if (this.k0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.j0;
                    ceb cebVar = this.E0;
                    if (b == 0) {
                        ArrayList arrayList = cebVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((ql2) obj).n != null) {
                                cebVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.j0 == 1 && (((bbbVar2 = this.O1) == null || (!bbbVar2.n && !bbbVar2.u)) && !this.y0)) {
                        if (bbbVar2 != null && bbbVar2.g && ((sdbVar2 = this.z1) == null || !sdbVar2.l0())) {
                            bbb bbbVar5 = this.O1;
                            if (!bbbVar5.j) {
                            }
                        }
                        sdb sdbVar4 = this.z1;
                        if (sdbVar4 == null || !sdbVar4.r0()) {
                            if (this.z0 == 0 && (((this.P1 && !cebVar.i() && (((sdbVar = this.z1) == null || !sdbVar.l0()) && ((bbbVar4 = this.O1) == null || bbbVar4.Z0 == null))) || !this.f1.h) && (((bbbVar3 = this.O1) == null || !bbbVar3.g || (!bbbVar3.n && !bbbVar3.u)) && !this.y0 && (bbbVar3 == null || !bbbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.z0 != 0) {
                                p(true);
                                return false;
                            }
                            j63 j63Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j63Var, this.b);
                            String M0 = rf6.M0(2131751328, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            bfVar.X = rf6.M0(2131746810, null);
                            bbb bbbVar6 = this.O1;
                            if (bbbVar6 != null && !bbbVar6.g && !bbbVar6.o) {
                                alertDialog$Builder.h(rf6.M0(bbbVar6.c ? 2131744067 : 2131743899, null), new ddb(this, (byte) 9));
                            }
                            bbb bbbVar7 = this.O1;
                            alertDialog$Builder.j(rf6.M0((bbbVar7 == null || !bbbVar7.c || bbbVar7.g) ? 2131751329 : 2131744100, null), new ddb(this, (byte) 10));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            bfVar.show();
                            View d = bfVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = ave.k7;
                                bwe.X((TextView) d, i2, j63Var);
                                rq9 W = ave.W(en2.p(ave.u0(i2, j63Var), 51), 6, 6);
                                xve g = bwe.g(i2, 51);
                                d.setBackground(W);
                                bwe.j(d, W, null, g, j63Var);
                            }
                        }
                    }
                    if (this.j0 != 2 || (bbbVar = this.O1) == null || bbbVar.b0) {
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
        ka9 ka9Var = this.S0;
        if (i == 0) {
            u(false);
            ka9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        eeb eebVar = this.g1;
        kna knaVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            knaVar.setVisibility(i2 == 1 ? 0 : 8);
            eebVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        fpf fpfVar = this.e1;
        deb debVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            knaVar.setVisibility(i2 == 2 ? 0 : 8);
            this.k1.setVisibility(8);
            this.n1.setVisibility(8);
            this.i1.setVisibility(8);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            debVar.setVisibility(i2 == 2 ? 0 : 8);
            this.d1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.t0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            qcf qcfVar = this.t1;
            qcfVar.setAlpha(0.0f);
            qcfVar.setVisibility(8);
            fpfVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        ee8 ee8Var = this.G1;
        if (i2 == 1) {
            bbb bbbVar = this.O1;
            if (bbbVar == null || !bbbVar.n) {
                t();
                G();
            }
            if (ee8Var != null) {
                ee8Var.setAllowTouch(false);
            }
            debVar.x(2, false);
            debVar.x(3, false);
            debVar.x(4, false);
            debVar.x(5, false);
            debVar.x(7, false);
            bbb bbbVar2 = this.O1;
            j = 0;
            fpfVar.setVisibility((bbbVar2 == null || bbbVar2.h0 < 30000) ? 8 : 0);
            knaVar.setAlpha(1.0f);
            knaVar.setTranslationY(0.0f);
            bbb bbbVar3 = this.O1;
            eebVar.setVisibility((bbbVar3 == null || bbbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            vs3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            qb3 qb3Var = C.h;
            if (qb3Var != null) {
                pm.r(qb3Var);
            }
            qb3 qb3Var2 = new qb3((Object) C, (byte) 19);
            C.h = qb3Var2;
            pm.i3(qb3Var2, 3500L);
            ka9Var.h();
        }
        this.Z1 = false;
        if (ee8Var != null) {
            ee8Var.setAllowTouch(i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1));
        }
        if (eebVar != null) {
            eebVar.h0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            cw6.e0(i4).E(0);
            cw6.e0(i4).Z0(false, true, false, 0);
            cw6.e0(i4).Z0(false, true, false, 2);
            t8b S1 = gg7.w1(i4).S1();
            if (S1.Q == j) {
                S1.R();
            }
            gg7.w1(i4).S1().T();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x054e  */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i, int i2) {
        ceb cebVar;
        ?? r8;
        CharSequence charSequence;
        int i3;
        int i4;
        SpannableStringBuilder append;
        String str;
        bbb bbbVar;
        boolean z;
        String str2;
        ur8 ur8Var;
        wx5 wx5Var;
        boolean z2;
        bbb bbbVar2;
        d79 d79Var;
        CharSequence charSequence2;
        boolean z3;
        bbb bbbVar3;
        boolean z4;
        ez n;
        bbb bbbVar4;
        xlf textureView;
        bbb bbbVar5;
        ceb cebVar2 = this.E0;
        if (i2 == 0) {
            a0(false);
            ka9 ka9Var = this.S0;
            ka9Var.setVisibility(0);
            if (ka9Var != null) {
                ka9Var.g(false);
            }
            this.U0.setVisibility(0);
            ucg ucgVar = this.Z0;
            ucgVar.setVisibility(0);
            ucgVar.setAlpha(0.0f);
            this.N0.a(0L, true);
            bbb bbbVar6 = this.O1;
            if (bbbVar6 != null) {
                bbbVar6.i(false);
                this.O1 = null;
            }
            if (cebVar2 != null) {
                cebVar2.b();
                ka9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new xcb(this, (byte) 11));
            vs3 vs3Var = this.R0;
            if (vs3Var != null) {
                vs3Var.setVisibility(8);
            }
            this.a1.f(true);
            wj5 wj5Var = this.p1;
            if (wj5Var != null) {
                wj5Var.f(true);
            }
        }
        oze ozeVar = this.d1;
        kna knaVar = this.p0;
        d79 d79Var2 = this.k1;
        qr8 qr8Var = this.f1;
        deb debVar = this.b1;
        eeb eebVar = this.g1;
        kpa kpaVar = this.t0;
        int i5 = this.c;
        if (i2 == 1 || i == 1) {
            bbb bbbVar7 = i2 == 1 ? this.O1 : null;
            fs3 fs3Var = this.i1;
            fs3Var.setEntry(bbbVar7);
            int i6 = this.S1;
            cebVar = cebVar2;
            i91 i91Var = this.n1;
            if (i6 == 1) {
                d79Var2.setVisibility(0);
                bbb bbbVar8 = this.O1;
                f0(bbbVar8 != null && bbbVar8.Y, false);
                i91Var.setVisibility(0);
                debVar.x(-9982, false);
                ((vk8) i91Var.c).a(debVar.j(), false);
                kpaVar.setRightPadding(pm.M(144.0f));
                r8 = 0;
            } else {
                bbb bbbVar9 = this.O1;
                if (bbbVar9 == null || TextUtils.isEmpty(bbbVar9.y)) {
                    r8 = 0;
                    kpaVar.setRightPadding(pm.M(48.0f));
                } else {
                    d79Var2.setVisibility(8);
                    r8 = 0;
                    i91Var.setVisibility(0);
                    ((vk8) i91Var.c).a(true, false);
                    kpaVar.setRightPadding(pm.M(48.0f));
                }
            }
            fs3Var.setVisibility(r8);
            bbb bbbVar10 = this.O1;
            if (bbbVar10 == null || !bbbVar10.u) {
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            qr8Var.setVisibility(r8);
            debVar.setVisibility(r8);
            bbb bbbVar11 = this.O1;
            eebVar.setVisibility(((bbbVar11 == null || bbbVar11.J0 == 0) && this.z0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.c1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            bbb bbbVar12 = this.O1;
            layoutParams.bottomMargin = pm.M(((bbbVar12 == null || bbbVar12.J0 == 0) && this.z0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            knaVar.setVisibility(0);
            knaVar.clearFocus();
            bbb bbbVar13 = this.O1;
            eebVar.A(bbbVar13 == null ? 86400 : bbbVar13.I0, false);
            eebVar.setPeriodVisible(!gg7.w1(i5).R3() && ((bbbVar = this.O1) == null || !bbbVar.g));
            bbb bbbVar14 = this.O1;
            eebVar.setHasRoundVideo((bbbVar14 == null || bbbVar14.o0 == null) ? false : true);
            if (eebVar == null) {
                charSequence = "";
                i3 = i5;
            } else {
                bbb bbbVar15 = this.O1;
                if (bbbVar15 == null || !bbbVar15.n) {
                    charSequence = "";
                    i3 = i5;
                    eebVar.v(null, null);
                } else {
                    bnc bncVar = bbbVar15.q;
                    if (bncVar instanceof wnc) {
                        String r = iif.r(gg7.w1(i5).b2(Long.valueOf(bncVar.user_id)));
                        bbb bbbVar16 = this.O1;
                        charSequence = "";
                        append = new SpannableStringBuilder(z77.x6()).append((CharSequence) " ").append((CharSequence) r);
                        bbbVar16.p = append;
                        i4 = i5;
                    } else {
                        charSequence = "";
                        i4 = i5;
                        iqb O0 = gg7.w1(i5).O0(Long.valueOf(-nth.n(bncVar)));
                        CharSequence charSequence3 = O0 == null ? charSequence : O0.title;
                        bbb bbbVar17 = this.O1;
                        append = new SpannableStringBuilder(z77.x6()).append((CharSequence) " ").append(charSequence3);
                        bbbVar17.p = append;
                    }
                    String str3 = this.O1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(rf6.M0(2131744153, null));
                        i3 = i4;
                        spannableString.setSpan(new ul2((byte) 7), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    eebVar.v(append, str);
                }
            }
            bbb bbbVar18 = this.O1;
            boolean z5 = (bbbVar18 != null && bbbVar18.v() && this.O1.t()) ? false : true;
            boolean z6 = ozeVar.n0;
            ozeVar.n0 = z5;
            ozeVar.m0.g(z5, true);
            ozeVar.invalidate();
        } else {
            cebVar = cebVar2;
            charSequence = "";
            i3 = i5;
        }
        k61 k61Var = this.y1;
        oze ozeVar2 = this.x1;
        int i7 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            kpaVar.setVisibility(0);
            ozeVar2.setVisibility(0);
            bbb bbbVar19 = this.O1;
            if (bbbVar19 == null || !bbbVar19.b0) {
                str2 = null;
            } else {
                str2 = null;
                kpaVar.l(rf6.M0(2131745886, null), false);
            }
            knaVar.setVisibility(0);
            k61Var.setVisibility(0);
            i7 = 2;
        } else {
            str2 = null;
            z = false;
        }
        if (i2 == i7) {
            kpaVar.l(rf6.M0(2131745886, str2), z);
        }
        kdb kdbVar = this.h1;
        if (i2 == 1) {
            this.R1 = z;
            bbb bbbVar20 = this.O1;
            boolean z7 = (bbbVar20 == null || bbbVar20.J0 == 0) ? false : true;
            boolean z8 = bbbVar20 != null && bbbVar20.g;
            String M0 = rf6.M0(z8 ? 2131751277 : z7 ? 2131743217 : 2131747786, null);
            boolean z9 = !z7;
            boolean z10 = z8;
            if (TextUtils.equals(M0, qr8Var.d) && z9 == qr8Var.e) {
                d79Var = d79Var2;
            } else {
                qr8Var.removeView(qr8Var.c);
                d79Var = d79Var2;
                Context context = qr8Var.getContext();
                qr8Var.d = M0;
                qr8Var.e = z9;
                pr8 pr8Var = new pr8(qr8Var, context, M0, z9);
                qr8Var.c = pr8Var;
                pr8Var.setContentDescription(M0);
                qr8Var.addView(qr8Var.c, g2i.c(-2.0f, -2));
                qr8Var.e();
            }
            ozeVar2.setVisibility(8);
            k61Var.setVisibility(8);
            if (!this.l2) {
                bbb bbbVar21 = this.O1;
                if (bbbVar21 == null || !bbbVar21.u) {
                    debVar.set(bbbVar21);
                } else {
                    debVar.l(bbbVar21);
                }
            }
            this.l2 = false;
            eebVar.f.getEditText().setOnPremiumMenuLockClickListener(gg7.w1(i3).q5() ? null : new xcb(this, (byte) 12));
            kdbVar.setVisibility(this.L1 == null ? 8 : 0);
            ArrayList arrayList = this.L1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.N1;
                ArrayList arrayList3 = this.M1;
                kdbVar.d(false, false);
                kdbVar.c = arrayList;
                kdbVar.d = arrayList2;
                kdbVar.e = arrayList3;
                kdbVar.x = new ore(Integer.toString(arrayList.size()), 20.0f, pm.r1("fonts/num.otf"));
                kdbVar.O = new ore(rf6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                kdbVar.b.j3.O(false);
                kdbVar.setSelected(this.L1.indexOf(this.O1));
            }
            ozeVar.setMaxCount((z7 || z10 || this.L1 != null || ((bbbVar5 = this.O1) != null && (bbbVar5.v() || !this.O1.K))) ? 1 : 3);
            if (i != 2) {
                bbb bbbVar22 = this.O1;
                if (bbbVar22 == null || !(bbbVar22.c || bbbVar22.g || this.y0)) {
                    eebVar.c0 = true;
                    charSequence2 = charSequence;
                    eebVar.f.setText(charSequence2);
                    bbb bbbVar23 = this.O1;
                    qr8Var.d(4, bbbVar23 != null || ((!bbbVar23.u || bbbVar23.K) && !bbbVar23.v()));
                    boolean z11 = n21.a;
                    qr8Var.d(3, false);
                    if (!this.R1 && !eebVar.o()) {
                        t8b S1 = gg7.w1(i3).S1();
                        int A = A();
                        n = S1.n();
                        if (n != null || !n.a(S1.a, A) || ((bbbVar4 = this.O1) != null && (bbbVar4.g || bbbVar4.J0 != 0))) {
                            z3 = true;
                            qr8Var.setShareEnabled(z3);
                            bbb bbbVar24 = this.O1;
                            d79Var.setImageResource((bbbVar24 == null && bbbVar24.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            debVar.setVisibility(0);
                            ozeVar.setVisibility(0);
                            kpaVar.setVisibility(0);
                            kpaVar.setTranslationX(0.0f);
                            bbbVar3 = this.O1;
                            if (bbbVar3 == null) {
                                if (bbbVar3.J0 != 0) {
                                    kpaVar.l(charSequence2, false);
                                } else if (bbbVar3.g) {
                                    kpaVar.l(rf6.M0(2131745885, null), false);
                                    wx5Var = null;
                                    ur8Var = debVar;
                                    z2 = true;
                                } else if (bbbVar3.u) {
                                    kpaVar.l(rf6.M0(2131745883, null), false);
                                } else if (bbbVar3.n) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    int i8 = i3;
                                    ae0 ae0Var = new ae0(32.0f, i8, kpaVar);
                                    kpaVar.setTranslationX(-pm.M(6.0f));
                                    SpannableString spannableString2 = new SpannableString("a");
                                    spannableString2.setSpan(ae0Var, 0, 1, 33);
                                    if (this.O1.q instanceof wnc) {
                                        s8d b2 = gg7.w1(i8).b2(Long.valueOf(this.O1.q.user_id));
                                        ae0Var.e(b2);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append((CharSequence) iif.r(b2));
                                        ur8Var = debVar;
                                    } else {
                                        ur8Var = debVar;
                                        iqb O02 = gg7.w1(i8).O0(Long.valueOf(-nth.n(this.O1.q)));
                                        ae0Var.b(O02);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append(O02 != null ? O02.title : charSequence2);
                                    }
                                    kpaVar.l(spannableStringBuilder, false);
                                    wx5Var = null;
                                    z2 = true;
                                } else {
                                    z4 = false;
                                }
                                ur8Var = debVar;
                                wx5Var = null;
                                z2 = true;
                            } else {
                                z4 = false;
                            }
                            ur8Var = debVar;
                            wx5Var = null;
                            kpaVar.l(rf6.M0(2131745884, null), z4);
                            z2 = true;
                        }
                    }
                    z3 = false;
                    qr8Var.setShareEnabled(z3);
                    bbb bbbVar242 = this.O1;
                    d79Var.setImageResource((bbbVar242 == null && bbbVar242.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    debVar.setVisibility(0);
                    ozeVar.setVisibility(0);
                    kpaVar.setVisibility(0);
                    kpaVar.setTranslationX(0.0f);
                    bbbVar3 = this.O1;
                    if (bbbVar3 == null) {
                    }
                    ur8Var = debVar;
                    wx5Var = null;
                    kpaVar.l(rf6.M0(2131745884, null), z4);
                    z2 = true;
                } else {
                    if (bbbVar22.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    bbb bbbVar25 = this.O1;
                    if (bbbVar25.K && bbbVar25.a1 != null && (textureView = debVar.getTextureView()) != null) {
                        textureView.setDelegate(new ddb(this, (byte) 2));
                    }
                    eebVar.setText(this.O1.C0);
                }
            }
            charSequence2 = charSequence;
            bbb bbbVar232 = this.O1;
            qr8Var.d(4, bbbVar232 != null || ((!bbbVar232.u || bbbVar232.K) && !bbbVar232.v()));
            boolean z112 = n21.a;
            qr8Var.d(3, false);
            if (!this.R1) {
                t8b S12 = gg7.w1(i3).S1();
                int A2 = A();
                n = S12.n();
                if (n != null) {
                }
                z3 = true;
                qr8Var.setShareEnabled(z3);
                bbb bbbVar2422 = this.O1;
                d79Var.setImageResource((bbbVar2422 == null && bbbVar2422.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                debVar.setVisibility(0);
                ozeVar.setVisibility(0);
                kpaVar.setVisibility(0);
                kpaVar.setTranslationX(0.0f);
                bbbVar3 = this.O1;
                if (bbbVar3 == null) {
                }
                ur8Var = debVar;
                wx5Var = null;
                kpaVar.l(rf6.M0(2131745884, null), z4);
                z2 = true;
            }
            z3 = false;
            qr8Var.setShareEnabled(z3);
            bbb bbbVar24222 = this.O1;
            d79Var.setImageResource((bbbVar24222 == null && bbbVar24222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            debVar.setVisibility(0);
            ozeVar.setVisibility(0);
            kpaVar.setVisibility(0);
            kpaVar.setTranslationX(0.0f);
            bbbVar3 = this.O1;
            if (bbbVar3 == null) {
            }
            ur8Var = debVar;
            wx5Var = null;
            kpaVar.l(rf6.M0(2131745884, null), z4);
            z2 = true;
        } else {
            ur8Var = debVar;
            wx5Var = null;
            z2 = true;
        }
        if (i == z2) {
            wx5 wx5Var2 = eebVar.Y0;
            if (wx5Var2 != null) {
                wx5Var2.v();
                eebVar.Y0 = wx5Var;
            }
            this.o1.f(z2);
            if (kdbVar.Q) {
                kdbVar.d(false, z2);
            }
        }
        if (i2 == 2 && (bbbVar2 = this.O1) != null) {
            long j = bbbVar2.e0;
            if (j < 0) {
                bbbVar2.e0 = 0L;
                j = 0;
            }
            this.Q1 = j;
            long duration = ur8Var.getDuration() < 100 ? this.O1.h0 : ur8Var.getDuration();
            bbb bbbVar26 = this.O1;
            if (bbbVar26.h0 <= 0) {
                bbbVar26.h0 = duration;
            }
            File file = bbbVar26.Z0;
            if (file == null) {
                file = bbbVar26.L;
            }
            String absolutePath = file.getAbsolutePath();
            bbb bbbVar27 = this.O1;
            this.x1.u(false, absolutePath, bbbVar27.h0, bbbVar27.P);
            bbb bbbVar28 = this.O1;
            float f = duration;
            long j2 = (long) (bbbVar28.Z * f);
            long j3 = (long) (bbbVar28.a0 * f);
            ozeVar2.d1 = j2;
            ozeVar2.e1 = j3;
            ize izeVar = ozeVar2.h;
            if (izeVar != null) {
                izeVar.a(true);
            }
            j2b j2bVar = new j2b(this, (byte) 3);
            ozeVar2.setDelegate(new m59(j2bVar, (byte) 18));
            float max = (this.Q1 / Math.max(1L, duration)) * 0.96f;
            ozeVar2.setVideoLeft(max);
            ozeVar2.setVideoRight(0.04f + max);
            j2bVar.a(Boolean.TRUE, Float.valueOf(max));
        }
        ee8 ee8Var = this.G1;
        if (ee8Var != null) {
            ee8Var.setAllowTouch(false);
        }
        wj5 wj5Var2 = this.q1;
        if (wj5Var2 != null) {
            wj5Var2.f(true);
        }
        c41.e();
        if (eebVar != null) {
            lc1 lc1Var = eebVar.f;
            lc1Var.l();
            lc1Var.m(true);
            eebVar.h0 = true;
        }
        if (ur8Var != null) {
            ur8Var.x(8, i2 != 1);
        }
        sdb sdbVar = this.z1;
        if (sdbVar != null) {
            sdbVar.setCoverPreview(i2 != 1);
        }
        wj5 wj5Var3 = this.r1;
        if (wj5Var3 != null) {
            wj5Var3.f(true);
        }
        cebVar.setPreview(i2 == 1 && cebVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            beb bebVar = this.l0;
            bebVar.setAlpha(1.0f);
            bebVar.setTranslationX(0.0f);
            bebVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        xcb xcbVar = this.B2;
        if (xcbVar != null) {
            xcbVar.run();
            this.B2 = null;
        } else {
            P();
        }
        bbb bbbVar = this.O1;
        if (bbbVar != null) {
            if (bbbVar.n) {
                t();
                G();
                r();
            } else if (bbbVar.u) {
                if (bbbVar.K) {
                    this.b1.t(bbbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        af9 af9Var;
        boolean z = false;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.B2 = new xcb(this, (byte) 8);
            }
        }
        eeb eebVar = this.g1;
        if (eebVar != null) {
            eebVar.f.v();
        }
        ka9 ka9Var = this.S0;
        if (ka9Var != null) {
            ka9Var.h();
        }
        byte b = 1;
        rr8 rr8Var = this.s1;
        if (rr8Var != null) {
            t8b S1 = gg7.w1(rr8Var.a).S1();
            qnc qncVar = (qnc) S1.i.f(zhf.h(S1.a).n);
            rr8Var.b = S1.b.m() + (qncVar != null ? qncVar.stories.size() : 0) + 1;
            rr8Var.c.invalidate();
        }
        sdb sdbVar = this.z1;
        if (sdbVar != null && (af9Var = sdbVar.s0.d) != null) {
            af9Var.postRunnable(af9Var.x);
        }
        deb debVar = this.b1;
        if (debVar != null) {
            debVar.x(0, false);
        }
        at3 at3Var = gg7.w1(this.c).S1().w;
        if (at3Var.c || at3Var.d) {
            return;
        }
        at3Var.d = true;
        ws3 ws3Var = new ws3(at3Var, b);
        wi7 c0 = wi7.c0(at3Var.a);
        c0.a.b(new kd7((Object) c0, z, (Object) ws3Var, (byte) 18));
    }

    public final void Q(int i, int i2) {
        sdb sdbVar;
        zdb zdbVar;
        aeb aebVar;
        sdb sdbVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (sdbVar2 = this.z1) != null) {
            sdbVar2.setVisibility(8);
        }
        if (i == -1) {
            this.g1.setVisibility(8);
            this.k1.setVisibility(i2 == 2 ? 0 : 8);
            this.n1.setVisibility(i2 == 2 ? 0 : 8);
            this.i1.setVisibility(i2 == 2 ? 0 : 8);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.setVisibility(i2 == 2 ? 0 : 8);
            }
            this.d1.setVisibility(i2 == 2 ? 0 : 8);
            this.t0.setVisibility(8);
        }
        boolean z = true;
        this.b1.setAllowCropping(i2 == -1);
        if ((i2 == 0 || i == 0) && (sdbVar = this.z1) != null) {
            sdbVar.H0.setLayerType(0, null);
        }
        ee8 ee8Var = this.G1;
        if (ee8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            ee8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            zdb zdbVar2 = this.v1;
            if (zdbVar2 != null) {
                zdbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (zdbVar = this.v1) != null) {
            zdbVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            zdb zdbVar3 = this.v1;
            zdbVar3.y = null;
            r33 r33Var = zdbVar3.f;
            r33Var.P = null;
            r33Var.d = null;
            r33Var.N = false;
            zdbVar3.d.setVisibility(8);
            zdbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            aeb aebVar2 = this.w1;
            if (aebVar2 != null) {
                aebVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (aebVar = this.w1) == null) {
            return;
        }
        aebVar.setVisibility(8);
        this.w1.setAppearProgress(0.0f);
        aeb aebVar3 = this.w1;
        aebVar3.b = null;
        r33 r33Var2 = aebVar3.h;
        r33Var2.P = null;
        r33Var2.d = null;
        r33Var2.N = false;
        aebVar3.e.setVisibility(8);
        aebVar3.setVisibility(8);
    }

    public final void R(ieb iebVar) {
        ez n;
        meb mebVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (gg7.w1(i).B2()) {
            rzg.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (mebVar = this.n) != null && mebVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pm.x3(windowManager, mebVar, layoutParams);
            windowManager.addView(mebVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = gg7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (iebVar != null) {
            this.J = iebVar;
            this.N = iebVar.a;
            rectF.set(iebVar.c);
            this.K = iebVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = pm.M(100.0f);
            Point point = pm.q;
            rectF.set(0.0f, M, point.x, pm.M(100.0f) + point.y);
            this.K = pm.M(8.0f);
        }
        geb gebVar = this.r;
        gebVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        gebVar.setTranslationX(0.0f);
        gebVar.setTranslationY(0.0f);
        gebVar.b(0.0f);
        gebVar.setScaleX(1.0f);
        gebVar.setScaleY(1.0f);
        this.O = 0.0f;
        pm.i2(this.b);
        e(1.0f, true, new xcb(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(heb hebVar, bbb bbbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (gg7.w1(i).B2()) {
            rzg.b(i);
            return;
        }
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pm.x3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.O1 = bbbVar;
        this.S1 = bbbVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (hebVar != null) {
            this.J = hebVar;
            this.N = hebVar.a;
            rectF.set(hebVar.c);
            this.K = hebVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = pm.M(100.0f);
            Point point = pm.q;
            rectF.set(0.0f, M, point.x, pm.M(100.0f) + point.y);
            this.K = pm.M(8.0f);
        }
        geb gebVar = this.r;
        gebVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        gebVar.setTranslationX(0.0f);
        gebVar.setTranslationY(0.0f);
        gebVar.b(0.0f);
        gebVar.setScaleX(1.0f);
        gebVar.setScaleY(1.0f);
        this.O = 0.0f;
        pm.i2(this.b);
        bbb bbbVar2 = this.O1;
        if (bbbVar2 != null) {
            this.g1.setText(bbbVar2.C0);
        }
        K(new xcb(this, (byte) 2), j);
        J(this.O1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.f1.b(false, false);
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void T() {
        wx5 wx5Var;
        byte b = 1;
        deb debVar = this.b1;
        if (debVar != null) {
            debVar.x(4, true);
        }
        eeb eebVar = this.g1;
        if (eebVar != null && (wx5Var = eebVar.Y0) != null) {
            wx5Var.v();
            eebVar.Y0 = null;
        }
        gq8 gq8Var = new gq8((e) new udb(this, (byte) 1), 14, false);
        gq8Var.setOnDismissListener(new hdb(this, b));
        gq8Var.show();
    }

    public final void U(heb hebVar, bbb bbbVar) {
        ez n;
        meb mebVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (gg7.w1(i).B2()) {
            rzg.b(i);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (mebVar = this.n) != null && mebVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pm.x3(windowManager, mebVar, layoutParams);
            windowManager.addView(mebVar, layoutParams);
            g0();
        }
        this.O1 = bbbVar;
        ra1.a(i, bbbVar);
        bbb bbbVar2 = this.O1;
        int i2 = (bbbVar2 == null || !bbbVar2.K) ? 0 : 1;
        this.S1 = i2;
        this.w0.g = bbbVar2 != null && bbbVar2.u && i2 == 1;
        if (this.z0 == 0 && (n = gg7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (hebVar != null) {
            this.J = hebVar;
            this.N = hebVar.a;
            rectF.set(hebVar.c);
            this.K = hebVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = pm.M(100.0f);
            Point point = pm.q;
            rectF.set(0.0f, M, point.x, pm.M(100.0f) + point.y);
            this.K = pm.M(8.0f);
        }
        geb gebVar = this.r;
        gebVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        gebVar.setTranslationX(0.0f);
        gebVar.setTranslationY(0.0f);
        gebVar.b(0.0f);
        gebVar.setScaleX(1.0f);
        gebVar.setScaleY(1.0f);
        this.O = 0.0f;
        pm.i2(this.b);
        bbb bbbVar3 = this.O1;
        if (bbbVar3 != null) {
            this.g1.setText(bbbVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new xcb(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        cf9 cf9Var = this.A1;
        if (cf9Var != null) {
            cf9Var.bringToFront();
        }
        View view = this.B1;
        if (view != null) {
            view.bringToFront();
        }
        View view2 = this.C1;
        if (view2 != null) {
            view2.bringToFront();
        }
        View view3 = this.D1;
        if (view3 != null) {
            view3.bringToFront();
        }
        View view4 = this.E1;
        if (view4 != null) {
            view4.bringToFront();
        }
        qcf qcfVar = this.t1;
        if (qcfVar != null) {
            qcfVar.bringToFront();
        }
        ee8 ee8Var = this.G1;
        if (ee8Var != null) {
            ee8Var.bringToFront();
        }
        wd8 wd8Var = this.I1;
        if (wd8Var != null) {
            wd8Var.bringToFront();
        }
        yd8 yd8Var = this.J1;
        if (yd8Var != null) {
            yd8Var.bringToFront();
        }
        rr8 rr8Var = this.s1;
        if (rr8Var != null) {
            rr8Var.bringToFront();
        }
        yc1 yc1Var = this.u1;
        if (yc1Var != null) {
            yc1Var.bringToFront();
        }
    }

    public final void W(bbb bbbVar, boolean z) {
        bbb bbbVar2;
        boolean z2;
        if (bbbVar == null || this.b1.getWidth() <= 0 || this.b1.getHeight() <= 0) {
            return;
        }
        File file = z ? bbbVar.O0 : bbbVar.N0;
        if (file != null) {
            file.delete();
        }
        View view = this.E0.i() ? this.E0 : this.b1;
        float f = z ? 0.33333334f : 1.0f;
        int width = (int) (view.getWidth() * f);
        Bitmap createBitmap = Bitmap.createBitmap(width, (int) (view.getHeight() * f), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        canvas.save();
        canvas.scale(f, f);
        pm.n0 = true;
        view.draw(canvas);
        pm.n0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        xlf textureView = this.b1.getTextureView();
        if (bbbVar.K && !bbbVar.u && textureView != null) {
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
        File file2 = bbbVar.Q0;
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
                qe4.g(e, true);
            }
        }
        File file3 = bbbVar.P0;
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
                qe4.g(e2, true);
            }
        }
        sdb sdbVar = this.z1;
        if (sdbVar != null && sdbVar.v0 != null) {
            canvas.save();
            canvas.scale(f, f);
            sdb sdbVar2 = this.z1;
            sdbVar2.m0 = true;
            c38 c38Var = sdbVar2.v0;
            c38Var.a = true;
            c38Var.draw(canvas);
            sdb sdbVar3 = this.z1;
            sdbVar3.v0.a = false;
            sdbVar3.m0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = bbb.w(this.c, "jpg");
        if (z) {
            bbbVar2 = bbbVar;
            z2 = z;
            Utilities.g.b(new sd7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) bbbVar2, (byte) 23));
        } else {
            bbbVar2 = bbbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                qe4.g(e3, true);
            }
        }
        if (!z2) {
            bbbVar2.N0 = w;
        }
        bbbVar2.b1 = createScaledBitmap;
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
        ez n;
        ?? r16;
        tcb tcbVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (tcbVar != null) {
            tcbVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        dy0 dy0Var = dy0.H;
        if (z) {
            fs3 fs3Var = this.i1;
            fs3Var.getClass();
            fs3Var.c(rf6.N0("VideoConvertFail"));
            dy0Var.a();
            pr8 pr8Var = this.f1.c;
            int i = -this.Y1;
            this.Y1 = i;
            pm.F3(i, pr8Var, null);
            return;
        }
        eeb eebVar = this.g1;
        if (eebVar != null && eebVar.o()) {
            dy0Var.a();
            xo xoVar = eebVar.w;
            int i2 = -this.Y1;
            this.Y1 = i2;
            pm.F3(i2, xoVar, null);
            eebVar.e();
            return;
        }
        bbb bbbVar = this.O1;
        int i3 = this.c;
        byte b = 0;
        if ((bbbVar == null || (!bbbVar.g && bbbVar.J0 == 0)) && (n = gg7.w1(i3).j0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = gg7.w1(i3).q5();
        j63 j63Var = this.a;
        boolean z2 = true;
        if (eebVar != null && !this.O1.D0) {
            CharSequence text = eebVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((rte[]) spannable.getSpans(0, text.length(), rte.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new j41(this.n, j63Var).Q(R.raw.voip_invite, 36, pm.S2(rf6.M0(2131743995, null), ave.Rc, 0, new idb(this, (byte) 1), j63Var)).k(true);
                    int i4 = -this.Y1;
                    this.Y1 = i4;
                    pm.F3(i4, eebVar, null);
                    return;
                }
            }
        }
        bbb bbbVar2 = this.O1;
        if (bbbVar2.g || bbbVar2.J0 != 0) {
            bbbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.R != 0) {
            bbbVar2.v0 = gg7.w1(i3).n1(this.R);
        }
        deb debVar = this.b1;
        debVar.x(3, true);
        tcb tcbVar2 = new tcb(this.b, this.O1.I0, j63Var);
        tcbVar2.N0(this.O1.E0);
        tcbVar2.M0(this.O1.v0);
        tcbVar2.y1 = this.Q;
        tcbVar2.N1 = new ycb(this, (byte) 15);
        tcbVar2.z0(!this.E0.i());
        ArrayList arrayList = this.M1;
        tcbVar2.J0(arrayList == null ? this.O1.r() : arrayList.size());
        tcbVar2.H0(false);
        CharSequence text2 = eebVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (hff hffVar : (hff[]) ((Spanned) text2).getSpans(0, text2.length(), hff.class)) {
                if (hffVar != null) {
                    try {
                        s8d b2 = gg7.w1(i3).b2(Long.valueOf(Long.parseLong(hffVar.getURL())));
                        if (b2 != null && !iif.D(b2) && iif.p(b2) != null && !arrayList2.contains(b2)) {
                            arrayList2.add(iif.p(b2));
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
                        TLObject g2 = gg7.w1(i3).g2(charSequence);
                        if (g2 instanceof s8d) {
                            s8d s8dVar = (s8d) g2;
                            if (!s8dVar.bot && !iif.D(s8dVar) && s8dVar.id != 777000 && !iif.B(s8dVar) && !arrayList2.contains(charSequence)) {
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
                TLObject g22 = gg7.w1(i3).g2(charSequence2);
                r16 = z4;
                if (g22 instanceof s8d) {
                    s8d s8dVar2 = (s8d) g22;
                    r16 = z4;
                    if (!s8dVar2.bot) {
                        r16 = z4;
                        if (!iif.D(s8dVar2)) {
                            r16 = z4;
                            if (s8dVar2.id != 777000) {
                                r16 = z4;
                                if (!iif.B(s8dVar2)) {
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
        tcbVar2.L1 = arrayList2;
        tcbVar2.P1 = new ycb(this, (byte) 16);
        tcbVar2.Q1 = new ycb(this, (byte) 17);
        tcbVar2.M1 = new ddb(this, (byte) 11);
        this.u0 = tcbVar2;
        bbb bbbVar3 = this.O1;
        if (bbbVar3.K) {
            if (debVar != null && !bbbVar3.f0 && this.j0 != 2) {
                bbbVar3.e0 = debVar.getCurrentPosition();
                ycb ycbVar = new ycb(this, (byte) 18);
                cf9 cf9Var = this.A1;
                View view = this.D1;
                View[] viewArr = new View[3];
                viewArr[0] = debVar;
                viewArr[r16] = cf9Var;
                viewArr[2] = view;
                debVar.g(ycbVar, viewArr);
            }
            tcb tcbVar3 = this.u0;
            Bitmap bitmap = this.O1.g0;
            xcb xcbVar = new xcb(this, (byte) 27);
            if (bitmap != null) {
                tcbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            tcbVar3.U1 = bitmapDrawable;
            tcbVar3.V1 = xcbVar;
            tr1 tr1Var = tcbVar3.k1;
            if (tr1Var != null) {
                for (View view2 : tr1Var.getViewPages()) {
                    if (view2 instanceof ncb) {
                        ncb ncbVar = (ncb) view2;
                        ncbVar.h(false);
                        ncbVar.f(false);
                    }
                }
            }
        }
        this.u0.setOnDismissListener(new hdb(this, b));
        this.u0.show();
    }

    public final void Y(jeb jebVar) {
        int i = 0;
        RectF rectF = this.L;
        if (jebVar != null) {
            this.J = jebVar;
            this.N = jebVar.a;
            rectF.set(jebVar.c);
            this.K = jebVar.b;
        } else {
            this.J = null;
            this.N = false;
            float M = pm.M(100.0f);
            Point point = pm.q;
            rectF.set(0.0f, M, point.x, pm.M(100.0f) + point.y);
            this.K = pm.M(8.0f);
        }
        boolean z = this.N;
        if (!z && z) {
            i = -14737633;
        }
        this.l0.setBackgroundColor(i);
    }

    public final boolean Z() {
        Activity activity = this.b;
        if (activity == null || activity.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, ws7.w1);
        return false;
    }

    public final void a0(boolean z) {
        if (!this.A2 || z) {
            byte b = 0;
            this.w2 = false;
            Activity activity = this.b;
            if (activity != null) {
                boolean z2 = activity.checkSelfPermission("android.permission.CAMERA") != 0;
                this.w2 = z2;
                if (z2) {
                    Drawable mutate = activity.getResources().getDrawable(R.drawable.story_camera).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    in2 in2Var = new in2(new ColorDrawable(-14540254), mutate);
                    int M = pm.M(64.0f);
                    int M2 = pm.M(64.0f);
                    in2Var.e = M;
                    in2Var.f = M2;
                    this.E0.setCameraThumb(in2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = ave.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ave.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder X2 = pm.X2(rf6.M0(2131746840, null));
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.X = X2;
                        alertDialog$Builder.j(rf6.M0(2131746832, null), new ddb(this, (byte) 5));
                        alertDialog$Builder.g(rf6.M0(2131751695, null), null);
                        bfVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, ws7.v1);
                    this.A2 = true;
                }
            }
            if (this.w2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new xcb(this, b));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = cx4.a().c;
        jdb jdbVar = this.D2;
        if (!arrayList.contains(jdbVar)) {
            arrayList.add(jdbVar);
        }
        int i = this.c;
        ws7.f(i).a(this, ws7.H5);
        ws7.f(i).a(this, ws7.e3);
    }

    public final void b0(Runnable runnable) {
        tdb tdbVar = this.F0;
        if (tdbVar == null || tdbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new w7b((Object) this, (Object) this.F0.getTextureView().getBitmap(), (Object) runnable, (byte) 8));
        } catch (Throwable unused) {
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.n2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n2 = null;
        }
        this.o2 = false;
        geb gebVar = this.r;
        float f = gebVar.a;
        float f2 = gebVar.b;
        gebVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new hy1(this, f, f2, (byte) 9));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(t43.h);
        this.n2.addListener(new qdb(this, (byte) 0));
        this.n2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new rdb(this, (byte) 1)).setListener(new ux((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(t43.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        vs3 vs3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            uw4 uw4Var = this.Q0;
            byte b = 0;
            if (uw4Var == null) {
                if (z) {
                    s(false);
                }
                uw4Var = this.Q0;
                if (uw4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (uw4Var.b0) {
                this.u2 = new zcb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            ata ataVar = this.s2;
            if (ataVar != null) {
                ataVar.d();
                this.s2 = null;
            }
            uw4 uw4Var2 = this.Q0;
            if (uw4Var2 == null) {
                if (z) {
                    s(false);
                }
                uw4Var2 = this.Q0;
                if (uw4Var2 == null) {
                    return;
                }
            }
            uw4Var2.O = false;
            if (z && (vs3Var = this.R0) != null) {
                vs3Var.a(false);
            }
            geb gebVar = this.r;
            if (gebVar != null) {
                gebVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.Q0.setImportantForAccessibility(z ? 0 : 4);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            meb mebVar = this.n;
            float height = z ? 0.0f : (mebVar.getHeight() - this.Q0.h()) + (pm.n * 2.5f);
            mebVar.getHeight();
            uw4 uw4Var3 = this.Q0;
            uw4Var3.O = !z;
            this.o2 = this.n2 == null;
            byte b3 = 2;
            if (z) {
                ata ataVar2 = new ata(uw4Var3, ata.p, height);
                this.s2 = ataVar2;
                ataVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new i22(this, height, b3));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new edb(this, b));
                this.r2.addListener(new qdb(this, b2));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(t43.h);
                this.r2.start();
                if (!this.W1) {
                    this.p2 = null;
                }
            }
            if (z || this.j0 != 0 || this.w2) {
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
            qe4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // ss7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ez n;
        if (i == ws7.H5) {
            ka9 ka9Var = this.S0;
            if (ka9Var == null || this.Z1) {
                return;
            }
            ka9Var.h();
            return;
        }
        if (i == ws7.e3) {
            byte b = this.j0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = gg7.w1(i3).S1().n()) != null && n.a(i3, 1)) {
                    bbb bbbVar = this.O1;
                    if (bbbVar == null || bbbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.R1 && !this.g1.o()) {
                t8b S1 = gg7.w1(i3).S1();
                int A = A();
                ez n2 = S1.n();
                if (n2 != null) {
                    if (n2.a(S1.a, A)) {
                        bbb bbbVar2 = this.O1;
                        if (bbbVar2 != null) {
                            if (!bbbVar2.g) {
                            }
                        }
                    }
                }
                this.f1.setShareEnabled(z);
            }
            z = false;
            this.f1.setShareEnabled(z);
        }
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
        }
        geb gebVar = this.r;
        if (!z) {
            this.P = null;
            this.M = f;
            i();
            gebVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.T.d();
        ws7.e().k(ws7.l1, 512);
        this.P = Float.valueOf(this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.I = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new edb(this, b));
        this.I.addListener(new um4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.I.setDuration(250L);
            this.I.setInterpolator(t43.h);
        } else if (f > 0.0f || gebVar.a < pm.M(20.0f)) {
            this.I.setDuration(300L);
            this.I.setInterpolator(new pa4((byte) 1));
        } else if (f >= 0.0f || !this.S) {
            this.I.setDuration(400L);
            this.I.setInterpolator(t43.h);
        } else {
            this.I.setDuration(200L);
            this.I.setInterpolator(t43.h);
            this.S = false;
        }
        this.I.start();
    }

    public final void e0(String str) {
        int i;
        o0f o0fVar = this.I0;
        o0fVar.clearAnimation();
        tdb tdbVar = this.F0;
        if ((tdbVar != null && tdbVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(o0fVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                o0fVar.setContentDescription(rf6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            o0fVar.setContentDescription(rf6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                o0fVar.setContentDescription(rf6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            o0fVar.setContentDescription(rf6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (o0fVar.n != i) {
            o0fVar.n = i;
            ValueAnimator valueAnimator = o0fVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                o0fVar.r = null;
            }
            o0fVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(o0fVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        ml2 ml2Var;
        if (z) {
            wj5 wj5Var = this.p1;
            if (wj5Var != null) {
                wj5Var.f(true);
            }
            wj5 wj5Var2 = this.q1;
            if (wj5Var2 != null) {
                wj5Var2.f(true);
            }
            wj5 wj5Var3 = this.o1;
            if (wj5Var3 != null) {
                wj5Var3.f(true);
            }
            wj5 wj5Var4 = this.a1;
            if (wj5Var4 != null) {
                wj5Var4.f(true);
            }
        }
        if (this.e2 == z && this.f2 == H()) {
            return;
        }
        AnimatorSet animatorSet = this.d2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d2 = null;
        }
        this.e2 = z;
        this.f2 = H();
        if (z && (ml2Var = this.M0) != null && ml2Var.e) {
            ml2Var.a(false, z2);
        }
        m0(z2);
        ldb ldbVar = this.U0;
        sj5 sj5Var = this.Y0;
        sj5 sj5Var2 = this.X0;
        if (!z2) {
            sj5Var2.setAlpha((z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
            sj5Var2.setTranslationY((z && this.j0 == 0 && !H()) ? 0.0f : pm.M(16.0f));
            sj5Var.setAlpha((!z && this.j0 == 0 && H()) ? 0.6f : 0.0f);
            sj5Var.setTranslationY((!z && this.j0 == 0 && H()) ? 0.0f : pm.M(16.0f));
            ldbVar.setAlpha((z || this.j0 != 0 || H()) ? 0.0f : 1.0f);
            ldbVar.setTranslationY((z || this.j0 != 0 || H()) ? pm.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(sj5Var2, (Property<sj5, Float>) property, (z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(sj5Var2, (Property<sj5, Float>) property2, (z && this.j0 == 0 && !H()) ? 0.0f : pm.M(16.0f)), ObjectAnimator.ofFloat(sj5Var, (Property<sj5, Float>) property, (!z && this.j0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(sj5Var, (Property<sj5, Float>) property2, (!z && this.j0 == 0 && H()) ? 0.0f : pm.M(16.0f)), ObjectAnimator.ofFloat(ldbVar, (Property<ldb, Float>) property, (z || this.j0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(ldbVar, (Property<ldb, Float>) property2, (z || this.j0 != 0 || H()) ? pm.M(16.0f) : 0.0f));
        this.d2.setDuration(260L);
        this.d2.setInterpolator(t43.h);
        this.d2.start();
    }

    public final void f0(boolean z, boolean z2) {
        a79 a79Var = this.j1;
        if (a79Var == null) {
            a79 a79Var2 = new a79(R.raw.media_mute_unmute, pm.M(28.0f), pm.M(28.0f), true, null);
            this.j1 = a79Var2;
            a79Var2.J *= 1.5f;
            a79Var = a79Var2;
        }
        this.k1.setAnimation(a79Var);
        a79 a79Var3 = this.j1;
        if (!z2) {
            a79Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (a79Var3.e0 > 20) {
                a79Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
            return;
        }
        int i = a79Var3.e0;
        if (i == 0 || i >= 43) {
            return;
        }
        a79Var3.L(43);
        this.j1.start();
    }

    public final void g(Runnable runnable) {
        bbb bbbVar;
        Runnable runnable2;
        deb debVar;
        ge8 ge8Var = this.F1;
        if (ge8Var == null || (bbbVar = this.O1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        bbbVar.j |= ge8Var.a();
        bbb bbbVar2 = this.O1;
        ge8 ge8Var2 = this.F1;
        File file = bbbVar2.Z0;
        if (file != null) {
            file.delete();
            bbbVar2.Z0 = null;
        }
        fs6 savedFilterState = ge8Var2.getSavedFilterState();
        bbbVar2.a1 = savedFilterState;
        if (bbbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = ge8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = bbbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, bbbVar2.k0 / 2.0f, bbbVar2.l0 / 2.0f);
                    matrix.postRotate(-bbbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    bbbVar2.n0.preScale(bbbVar2.k0 / createBitmap.getWidth(), bbbVar2.l0 / createBitmap.getHeight());
                    bbbVar2.k0 = createBitmap.getWidth();
                    bbbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = bbbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        bbbVar2.Z0.delete();
                    }
                    String k = bbb.k(bbbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    bbbVar2.Z0 = bbb.w(bbbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(bbbVar2.Z0));
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new jf7((Object) bbbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            bbb bbbVar3 = this.O1;
            if (bbbVar3.K || (debVar = this.b1) == null) {
                return;
            }
            debVar.set(bbbVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new iq(this, (byte) 3));
    }

    public final void h() {
        if (this.O1 == null || this.H1 == null) {
            return;
        }
        beb bebVar = this.l0;
        if (bebVar.getMeasuredWidth() <= 0 || bebVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.O1.Q != 0) {
            matrix.postRotate(-r2, bebVar.getMeasuredWidth() / 2.0f, bebVar.getMeasuredHeight() / 2.0f);
            if ((this.O1.Q / 90) % 2 == 1) {
                matrix.postScale(bebVar.getMeasuredWidth() / bebVar.getMeasuredHeight(), bebVar.getMeasuredHeight() / bebVar.getMeasuredWidth(), bebVar.getMeasuredWidth() / 2.0f, bebVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / bebVar.getMeasuredWidth()) * this.O1.k0, (1.0f / bebVar.getMeasuredHeight()) * this.O1.l0);
        matrix.postConcat(this.O1.n0);
        matrix.postScale(bebVar.getMeasuredWidth() / this.O1.i0, bebVar.getMeasuredHeight() / this.O1.j0);
        this.H1.setTransform(matrix);
        this.H1.invalidate();
    }

    public final void h0(ez ezVar, boolean z) {
        if (this.E2) {
            return;
        }
        vdb vdbVar = new vdb(ezVar.b(), this.c, null, this.b, new udb(this, (byte) 0));
        vdbVar.R1 = A();
        vdbVar.setOnDismissListener(new lw1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        vdbVar.show();
    }

    public final void i() {
        eb8 eb8Var;
        if (this.N) {
            beb bebVar = this.l0;
            float left = bebVar.getLeft();
            float top = bebVar.getTop();
            float measuredWidth = bebVar.getMeasuredWidth();
            float measuredHeight = bebVar.getMeasuredHeight();
            RectF rectF = this.h0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            geb gebVar = this.r;
            rectF.offset(gebVar.getX(), gebVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            pm.Z1(f, rectF2, rectF, rectF3);
            bebVar.setAlpha(this.M);
            bebVar.setTranslationX((rectF3.left - bebVar.getLeft()) - gebVar.getX());
            bebVar.setTranslationY((rectF3.top - bebVar.getTop()) - gebVar.getY());
            jeb jebVar = this.J;
            if (jebVar != null && (eb8Var = jebVar.f) != null) {
                eb8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            bebVar.setScaleX(rectF3.width() / bebVar.getMeasuredWidth());
            bebVar.setScaleY(rectF3.height() / bebVar.getMeasuredHeight());
            this.m0.setAlpha(this.M);
            this.o0.setAlpha(this.M);
            this.p0.setAlpha(this.M);
            if (this.j0 == 2) {
                this.y1.setAlpha(this.M);
            }
        }
    }

    public final void i0(boolean z, boolean z2) {
        if (this.h2 != z) {
            this.h2 = z;
            ppf ppfVar = this.N0;
            if (z2) {
                ppfVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(t43.h).withEndAction(new zcb(this, z, (byte) 2)).start();
                return;
            }
            ppfVar.clearAnimation();
            this.N0.setAlpha(z ? 1.0f : 0.0f);
            if (z) {
                return;
            }
            this.N0.b(false, false);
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
        bbb bbbVar;
        ImageReceiver photoImage;
        float f;
        if (this.z1 == null || (bbbVar = this.O1) == null) {
            return;
        }
        bbbVar.f();
        this.O1.j |= this.z1.l0();
        bbb bbbVar2 = this.O1;
        ArrayList arrayList = bbbVar2.T0;
        if (arrayList == null) {
            bbbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        sdb sdbVar = this.z1;
        bbb bbbVar3 = this.O1;
        sdbVar.k0(bbbVar3.T0, false, false, false, false, bbbVar3);
        bbb bbbVar4 = this.O1;
        if (!bbbVar4.K) {
            bbbVar4.S0 = Utilities.k(this.z1.getLcm(), 7500L, 5000L);
        }
        List<c1c> masks = this.z1.getMasks();
        this.O1.U0 = masks != null ? new ArrayList(masks) : null;
        bbb bbbVar5 = this.O1;
        boolean z = bbbVar5.K;
        boolean D = bbbVar5.D();
        this.O1.T0 = new ArrayList();
        sdb sdbVar2 = this.z1;
        bbb bbbVar6 = this.O1;
        Bitmap k0 = sdbVar2.k0(bbbVar6.T0, true, false, false, !z, bbbVar6);
        if (this.O1.T0.isEmpty()) {
            this.O1.T0 = null;
        }
        try {
            File file = this.O1.P0;
            if (file != null) {
                file.delete();
            }
        } catch (Exception unused) {
        }
        try {
            File file2 = this.O1.R0;
            if (file2 != null) {
                file2.delete();
            }
        } catch (Exception unused2) {
        }
        try {
            File file3 = this.O1.Q0;
            if (file3 != null) {
                file3.delete();
            }
        } catch (Exception unused3) {
        }
        bbb bbbVar7 = this.O1;
        bbbVar7.P0 = null;
        bbbVar7.R0 = null;
        bbbVar7.Q0 = null;
        int i = this.c;
        le4.I(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        bbb bbbVar8 = this.O1;
        bbbVar7.P0 = le4.M(sq5.W(k0, compressFormat, bbbVar8.i0, bbbVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        bbb bbbVar9 = this.O1;
        if (bbbVar9.u) {
            File file4 = bbbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                bbbVar9 = this.O1;
                bbbVar9.Y0 = null;
            }
            long j = bbbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = bbbVar9.x0;
                if (drawable == null) {
                    drawable = ur8.d(null, i, j, this.g2);
                }
                if (drawable != null) {
                    this.O1.Y0 = bbb.w(i, "webp");
                    bbb bbbVar10 = this.O1;
                    Bitmap createBitmap = Bitmap.createBitmap(bbbVar10.i0, bbbVar10.j0, Bitmap.Config.ARGB_8888);
                    bbb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.Y0));
                        } catch (Exception e2) {
                            qe4.g(e2, true);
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
        bbb bbbVar11 = this.O1;
        if (bbbVar11.u) {
            File file5 = bbbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
                bbbVar11 = this.O1;
                bbbVar11.X0 = null;
            }
            if (bbbVar11.u && bbbVar11.K) {
                int i2 = bbbVar11.k0;
                int i3 = bbbVar11.l0;
                l77 j0 = this.z1.j0();
                if (j0 != null) {
                    g77 g77Var = j0.w0;
                    if (g77Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((g77Var.getChildAt(0) instanceof hc2) && (photoImage = ((hc2) g77Var.getChildAt(0)).getPhotoImage()) != null) {
                            float f2 = photoImage.Q0;
                            if (((int) f2) > 0) {
                                float f3 = photoImage.R0;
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
                                        int[] iArr = photoImage.a1;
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
                                    RectF rectF = pm.P;
                                    float f8 = (i5 * f) / f;
                                    float f9 = photoImage.Q0 / f;
                                    float f10 = (i6 * f) / f;
                                    float f11 = photoImage.R0 / f;
                                    rectF.set(f8 - f9, f10 - f11, f9 + f8, f11 + f10);
                                    path.addRoundRect(rectF, fArr, Path.Direction.CW);
                                    Paint paint = new Paint(1);
                                    paint.setColor(-1);
                                    canvas.drawPath(path, paint);
                                    try {
                                        this.O1.X0 = bbb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.X0));
                                    } catch (Exception e4) {
                                        qe4.g(e4, true);
                                        this.O1.X0 = null;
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
            sdb sdbVar3 = this.z1;
            ArrayList arrayList2 = new ArrayList();
            bbb bbbVar12 = this.O1;
            int i8 = bbbVar12.i0;
            Bitmap k02 = sdbVar3.k0(arrayList2, false, true, false, false, bbbVar12);
            bbb bbbVar13 = this.O1;
            le4.I(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            bbb bbbVar14 = this.O1;
            bbbVar13.R0 = le4.M(sq5.W(k02, compressFormat2, bbbVar14.i0, bbbVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.z1.s0.getPainting().E) {
            Bitmap blurBitmap = this.z1.getBlurBitmap();
            bbb bbbVar15 = this.O1;
            le4.I(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            bbb bbbVar16 = this.O1;
            bbbVar15.Q0 = le4.M(sq5.W(blurBitmap, compressFormat3, bbbVar16.i0, bbbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        ucg ucgVar = this.Z0;
        if (ucgVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                pm.r(runnable);
            }
            xcb xcbVar = new xcb(this, (byte) 29);
            this.i2 = xcbVar;
            pm.i3(xcbVar, 2000L);
            return;
        }
        if (ucgVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            ucgVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                ucgVar.setVisibility(0);
            }
            this.j2.playTogether(ObjectAnimator.ofFloat(ucgVar, (Property<ucg, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.j2.addListener(new gka(this, z, (byte) 3));
            this.j2.start();
            if (z) {
                idb idbVar = new idb(this, (byte) 0);
                this.i2 = idbVar;
                pm.i3(idbVar, 2000L);
            }
        }
    }

    public final void k() {
        bbb bbbVar;
        if (this.z1 == null || (bbbVar = this.O1) == null || !bbbVar.u) {
            return;
        }
        File file = bbbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                qe4.g(e, true);
            }
            bbbVar = this.O1;
            bbbVar.W0 = null;
        }
        bbbVar.W0 = bbb.w(this.c, "webp");
        sdb sdbVar = this.z1;
        bbb bbbVar2 = this.O1;
        Bitmap k0 = sdbVar.k0(bbbVar2.T0, false, false, true, this.S1 != 1, bbbVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
            try {
                this.O1.W0.delete();
            } catch (Exception e3) {
                qe4.g(e3, true);
            }
            this.O1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        tcb tcbVar = this.u0;
        if (tcbVar != null) {
            tcbVar.dismiss();
            this.u0 = null;
        }
        tcb tcbVar2 = new tcb(this.b, 86400, this.a);
        tcbVar2.L0();
        tcbVar2.N0(this.C0);
        h4c h4cVar = this.B0;
        if (h4cVar == null) {
            h4cVar = this.R != 0 ? gg7.w1(this.c).n1(this.R) : new q4c();
        }
        tcbVar2.M0(h4cVar);
        tcbVar2.y1 = this.Q;
        tcbVar2.N1 = new ycb(this, (byte) 19);
        tcbVar2.z0(false);
        tcbVar2.J0(1);
        tcbVar2.H0(false);
        tcbVar2.P1 = new ycb(this, (byte) 20);
        tcbVar2.M1 = new ddb(this, (byte) 12);
        this.u0 = tcbVar2;
        tcbVar2.show();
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
        zdb zdbVar;
        float f2;
        int i2;
        aeb aebVar;
        int i3;
        float f3;
        bbb bbbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        yd8 yd8Var;
        wd8 wd8Var;
        ImageView imageView2;
        int i6;
        bbb bbbVar2;
        sdb sdbVar;
        sdb sdbVar2;
        int i7 = this.k0;
        if (i7 == i && !z) {
            return;
        }
        eeb eebVar = this.g1;
        if (i != -1 && eebVar != null && eebVar.R1) {
            return;
        }
        this.k0 = i;
        AnimatorSet animatorSet = this.v2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.v2 = null;
        }
        kpa kpaVar = this.t0;
        oze ozeVar = this.d1;
        fs3 fs3Var = this.i1;
        vm4 vm4Var = this.r0;
        i91 i91Var = this.n1;
        d79 d79Var = this.k1;
        if (i7 != i) {
            if (i == -1) {
                vm4Var.setVisibility(0);
                eebVar.setVisibility(0);
                sdb sdbVar3 = this.z1;
                if (sdbVar3 != null) {
                    sdbVar3.w0(null);
                }
                fs3Var.setVisibility(0);
                bbb bbbVar3 = this.O1;
                if (bbbVar3 == null || !bbbVar3.u) {
                    ImageView imageView3 = this.m1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                kpaVar.setVisibility(0);
                if (this.S1 == 1) {
                    d79Var.setVisibility(0);
                    i91Var.setVisibility(0);
                } else {
                    bbb bbbVar4 = this.O1;
                    if (bbbVar4 != null && !TextUtils.isEmpty(bbbVar4.y)) {
                        d79Var.setVisibility(8);
                        i91Var.setVisibility(0);
                    }
                }
                ozeVar.setVisibility(0);
            }
            if (i == 0 && (sdbVar2 = this.z1) != null) {
                sdbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (sdbVar = this.z1) != null) {
                sdbVar.H0.setLayerType(2, null);
            }
            sdb sdbVar4 = this.z1;
            if (sdbVar4 != null) {
                sdbVar4.u1.b(i != 0);
            }
            eebVar.P.b(i != -1);
            c41.e();
            if (this.F1 != null && i7 == 1) {
                g(null);
            }
            ee8 ee8Var = this.G1;
            if (ee8Var != null) {
                ee8Var.setAllowTouch(false);
            }
            this.o1.f(true);
            meb mebVar = this.n;
            deb debVar = this.b1;
            Activity activity = this.b;
            if (i == 3) {
                if (this.v1 == null) {
                    zdb zdbVar2 = new zdb(this, activity, debVar);
                    this.v1 = zdbVar2;
                    mebVar.addView(zdbVar2.d);
                    mebVar.addView(this.v1);
                }
                this.v1.setVisibility(0);
                bbb bbbVar5 = this.O1;
                if (bbbVar5 != null) {
                    this.v1.setEntry(bbbVar5);
                }
            } else if (i7 == 3) {
                debVar.a();
                zdb zdbVar3 = this.v1;
                if (zdbVar3 != null) {
                    zdbVar3.a.setCropEditorDrawing(zdbVar3);
                    zdbVar3.H = true;
                }
            }
            if (i == 4) {
                if (this.w1 == null) {
                    aeb aebVar2 = new aeb(this, activity, debVar);
                    this.w1 = aebVar2;
                    mebVar.addView(aebVar2.e);
                    mebVar.addView(this.w1);
                }
                this.w1.setVisibility(0);
            } else if (i7 == 4) {
                debVar.a();
                aeb aebVar3 = this.w1;
                if (aebVar3 != null) {
                    aebVar3.I = true;
                }
            }
        }
        this.f1.b((i == -1 || i == 2) && this.M > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        ge8 ge8Var = this.F1;
        boolean z4 = ge8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            ge8 ge8Var2 = this.F1;
            this.z2 = ge8Var2;
            FrameLayout toolsView = ge8Var2 != null ? ge8Var2.getToolsView() : null;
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
            if (i7 == 1 && ge8Var != null) {
                this.z2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(ge8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, pm.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.F1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.z2 = this.z1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(vm4Var, (Property<vm4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.z1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -pm.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property2, pm.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -pm.M(32.0f), f));
                } else if (i7 == 0 && this.z1 != null) {
                    this.z2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(vm4Var, (Property<vm4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.z1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -pm.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property4, pm.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -pm.M(32.0f)));
                }
                zdbVar = this.v1;
                if (zdbVar == null) {
                    c43 c43Var = zdbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(c43Var, (Property<c43, Float>) property5, 0.0f, 1.0f));
                        c43 c43Var2 = this.v1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(c43Var2, (Property<c43, Float>) property6, pm.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property6, pm.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.v1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new edb(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(c43Var, (Property<c43, Float>) property7, 1.0f, 0.0f));
                            c43 c43Var3 = this.v1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(c43Var3, (Property<c43, Float>) property8, f, pm.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property8, f, pm.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.v1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new edb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                aebVar = this.w1;
                if (aebVar != null) {
                    c43 c43Var4 = aebVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(c43Var4, (Property<c43, Float>) property9, fArr));
                        c43 c43Var5 = this.w1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = pm.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(c43Var5, (Property<c43, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.w1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.w1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = pm.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.w1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new edb(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(c43Var4, (Property<c43, Float>) property11, fArr6));
                        c43 c43Var6 = this.w1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = pm.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(c43Var6, (Property<c43, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.w1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.w1.r;
                        float M2 = pm.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.w1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new edb(this, (byte) 4));
                        arrayList.add(ofFloat4);
                    }
                }
                Property property13 = View.ALPHA;
                if (i != -1 || i == 2) {
                    i3 = 1;
                    if (this.S1 == 1) {
                        f3 = 1.0f;
                        float[] fArr11 = new float[i3];
                        fArr11[0] = f3;
                        arrayList.add(ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(i91Var, (Property<i91, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((bbbVar = this.O1) == null || TextUtils.isEmpty(bbbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(fs3Var, (Property<fs3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.m1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (bbbVar2 = this.O1) != null && bbbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.j0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(kpaVar, (Property<kpa, Float>) property13, fArr12));
                        beb bebVar = this.l0;
                        if (i == i4) {
                            bebVar.setPivotY(bebVar.getMeasuredHeight() * 0.2f);
                            i5 = pm.M(164.0f);
                        } else if (i == 0) {
                            bebVar.setPivotY(bebVar.getMeasuredHeight() * 0.6f);
                            i5 = pm.M(40.0f);
                        } else if (i == 2) {
                            bebVar.setPivotY(f);
                            i5 = ozeVar.getContentHeight() + pm.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (bebVar.getHeight() - ((int) bebVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(bebVar, (Property<beb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(bebVar, (Property<beb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(bebVar, (Property<beb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        yd8Var = this.J1;
                        if (yd8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(yd8Var, (Property<yd8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        wd8Var = this.I1;
                        if (wd8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(wd8Var, (Property<wd8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(eebVar, (Property<eeb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        kna knaVar = this.p0;
                        arrayList.add(ObjectAnimator.ofFloat(knaVar, (Property<kna, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(knaVar, (Property<kna, Float>) property14, (i != -1 || i == 2) ? f5 : pm.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.c1;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? pm.M(68.0f) : pm.M(64.0f) + (-(pm.M(12.0f) + eebVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.n0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - pm.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(i91Var, (Property<i91, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(fs3Var, (Property<fs3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.m1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.v0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new rdb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (ozeVar != null) {
                            bbb bbbVar6 = this.O1;
                            boolean z5 = (bbbVar6 == null || !bbbVar6.v() || !this.O1.t() || i == 2) ? true : i6;
                            if (ozeVar.n0 != z5 || !z2) {
                                ozeVar.n0 = z5;
                                if (!z2) {
                                    ozeVar.m0.g(z5, true);
                                }
                                ozeVar.invalidate();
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
                        this.v2 = animatorSet2;
                        animatorSet2.playTogether(arrayList);
                        this.v2.setDuration(320L);
                        this.v2.setInterpolator(t43.h);
                        this.v2.addListener(new rx0(this, i7, i, (byte) 3));
                        if (z3) {
                            this.v2.setStartDelay(120L);
                        }
                        this.v2.start();
                        return;
                    }
                } else {
                    i3 = 1;
                }
                f3 = f;
                float[] fArr112 = new float[i3];
                fArr112[0] = f3;
                arrayList.add(ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(i91Var, (Property<i91, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((bbbVar = this.O1) == null || TextUtils.isEmpty(bbbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(fs3Var, (Property<fs3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.m1;
                if (imageView != null) {
                }
                byte b2 = this.j0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(kpaVar, (Property<kpa, Float>) property13, fArr122));
                beb bebVar2 = this.l0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(bebVar2, (Property<beb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(bebVar2, (Property<beb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                yd8Var = this.J1;
                if (yd8Var != null) {
                }
                wd8Var = this.I1;
                if (wd8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(eebVar, (Property<eeb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                kna knaVar2 = this.p0;
                arrayList.add(ObjectAnimator.ofFloat(knaVar2, (Property<kna, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(knaVar2, (Property<kna, Float>) property142, (i != -1 || i == 2) ? f5 : pm.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.c1;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? pm.M(68.0f) : pm.M(64.0f) + (-(pm.M(12.0f) + eebVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.n0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - pm.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(i91Var, (Property<i91, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(fs3Var, (Property<fs3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.m1;
                if (imageView2 != null) {
                }
                if (this.v0.c()) {
                }
                if (ozeVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        zdbVar = this.v1;
        if (zdbVar == null) {
        }
        aebVar = this.w1;
        if (aebVar != null) {
        }
        Property property132 = View.ALPHA;
        if (i != -1) {
        }
        i3 = 1;
        if (this.S1 == 1) {
        }
        f3 = f;
        float[] fArr1122 = new float[i3];
        fArr1122[0] = f3;
        arrayList.add(ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(i91Var, (Property<i91, Float>) property132, ((i != -1 || i == 2) && (this.S1 == i3 || !((bbbVar = this.O1) == null || TextUtils.isEmpty(bbbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(fs3Var, (Property<fs3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.m1;
        if (imageView != null) {
        }
        byte b22 = this.j0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(kpaVar, (Property<kpa, Float>) property132, fArr1222));
        beb bebVar22 = this.l0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(bebVar22, (Property<beb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(bebVar22, (Property<beb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        yd8Var = this.J1;
        if (yd8Var != null) {
        }
        wd8Var = this.I1;
        if (wd8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(eebVar, (Property<eeb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        kna knaVar22 = this.p0;
        arrayList.add(ObjectAnimator.ofFloat(knaVar22, (Property<kna, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(knaVar22, (Property<kna, Float>) property1422, (i != -1 || i == 2) ? f5 : pm.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.c1;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? pm.M(68.0f) : pm.M(64.0f) + (-(pm.M(12.0f) + eebVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.n0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - pm.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(i91Var, (Property<i91, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(d79Var, (Property<d79, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(fs3Var, (Property<fs3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.m1;
        if (imageView2 != null) {
        }
        if (this.v0.c()) {
        }
        if (ozeVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.O != 0.0f || this.M < 1.0f || this.G2;
        if (z == this.F2) {
            return;
        }
        s56 s56Var = this.H;
        if (s56Var != null) {
            s56Var.b(!z);
        }
        this.F2 = z;
    }

    public final void m0(boolean z) {
        tdb tdbVar;
        byte b = this.j0;
        ml2 ml2Var = this.M0;
        boolean z2 = false;
        i0(b == 0 && this.S1 == 1 && !ml2Var.e && !H(), z);
        ceb cebVar = this.E0;
        boolean i = cebVar.i();
        nl2 nl2Var = this.K0;
        nl2Var.setSelected(i);
        c0(this.r0, ml2Var == null || !ml2Var.e, z);
        c0(this.I0, (this.e2 || this.S1 == -1 || this.j0 != 0 || this.c2 == null || ml2Var.e || H()) ? false : true, z);
        c0(this.J0, (this.e2 || this.S1 == -1 || this.j0 != 0 || (tdbVar = this.F0) == null || !tdbVar.a || ml2Var.e || cebVar.i()) ? false : true, z);
        c0(nl2Var, (this.e2 || this.S1 == -1 || this.j0 != 0 || ml2Var.e) ? false : true, z);
        c0(this.L0, ml2Var.e, z);
        this.S0.e(z, cebVar.i() ? cebVar.getFilledProgress() : 0.0f);
        boolean z3 = ml2Var.e;
        wj5 wj5Var = this.r1;
        if (z3) {
            wj5Var.y();
        } else {
            wj5Var.f(true);
        }
        f(this.e2, z);
        pm.U3(this.W0, this.S1 == -1 && this.j0 == 0, true);
        if (this.S1 == -1 && this.j0 == 0) {
            z2 = true;
        }
        pm.U3(this.V0, z2, true);
    }

    public final void n() {
        if (this.x2 < 0) {
            this.x2 = gg7.g1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add(CallAudioDevice.NAME_AUTO);
            this.y2.add("on");
            float f = gg7.g1().getFloat("frontflash_warmth", 0.9f);
            xm4 xm4Var = this.s;
            xm4Var.o = f;
            xm4Var.n = xm4.f(f);
            xm4Var.g();
            xm4Var.p = gg7.g1().getFloat("frontflash_intensity", 1.0f);
            xm4Var.i();
        }
    }

    public final void n0() {
        o0f o0fVar = this.L0;
        o0fVar.setTranslationX(-0.0f);
        float alpha = (o0fVar.getAlpha() * pm.M(46.0f)) + 0.0f;
        p0f p0fVar = this.J0;
        p0fVar.setTranslationX(-alpha);
        float alpha2 = (p0fVar.getAlpha() * pm.M(46.0f)) + alpha;
        nl2 nl2Var = this.K0;
        nl2Var.setTranslationX(-alpha2);
        float alpha3 = (nl2Var.getAlpha() * pm.M(46.0f)) + alpha2;
        o0f o0fVar2 = this.I0;
        o0fVar2.setTranslationX(-alpha3);
        float alpha4 = (o0fVar2.getAlpha() * pm.M(46.0f)) + alpha3;
        vm4 vm4Var = this.r0;
        vm4Var.setTranslationX(0.0f);
        mx mxVar = this.M0.a;
        mxVar.setPadding((int) ((vm4Var.getAlpha() * pm.M(46.0f)) + 0.0f + pm.M(8.0f)), 0, (int) (alpha4 + pm.M(8.0f)), 0);
        mxVar.invalidate();
    }

    public final void o() {
        tdb tdbVar = this.F0;
        if (tdbVar == null || tdbVar.getTextureView() == null) {
            this.g2 = false;
            return;
        }
        Bitmap bitmap = this.F0.getTextureView().getBitmap();
        if (bitmap == null) {
            this.g2 = false;
            return;
        }
        int width = bitmap.getWidth() / 12;
        int height = bitmap.getHeight() / 12;
        float f = 0.0f;
        for (int i = 0; i < 10; i++) {
            int i2 = 0;
            while (i2 < 10) {
                i2++;
                f += pm.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.g2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        a79 a79Var = this.l1;
        if (a79Var != null) {
            int[] iArr = a79Var.e;
            bbb bbbVar = this.O1;
            int i = 0;
            if (!z) {
                int i2 = (bbbVar == null || !bbbVar.y0) ? 0 : iArr[0] - 1;
                a79Var.J(i2, false, true);
                this.l1.L(i2);
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (bbbVar != null && bbbVar.y0) {
                i = iArr[0];
            }
            a79Var.L(i);
            a79 a79Var2 = this.l1;
            if (a79Var2 != null) {
                a79Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            tcb tcbVar = this.u0;
            if (tcbVar != null) {
                tcbVar.dismiss();
                this.u0 = null;
            }
            bbb bbbVar = this.O1;
            long j = 0;
            byte b = 0;
            if (bbbVar != null && !bbbVar.h) {
                if ((this.w && bbbVar.g) || bbbVar.b != 0) {
                    bbbVar.j = false;
                }
                bbbVar.i(false);
            }
            this.O1 = null;
            vjf vjfVar = this.V;
            deb debVar = this.b1;
            if (vjfVar == null || debVar == null) {
                if (debVar != null && !z) {
                    debVar.set(null);
                }
                e(0.0f, z, new xcb(this, (byte) 7));
                boolean z2 = this.N;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.f1.b(false, true);
                }
                cx4.a().c(this.D2);
                int i = this.c;
                ws7.f(i).n(this, ws7.H5);
                ws7.f(i).n(this, ws7.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            bof bofVar = debVar.H;
            if (bofVar != null) {
                bofVar.f0();
                debVar.H.l0();
                debVar.H = null;
            }
            bof bofVar2 = debVar.y;
            if (bofVar2 != null) {
                j = bofVar2.S();
                debVar.y.f0();
                debVar.y.l0();
                debVar.y = null;
            }
            bof bofVar3 = debVar.e;
            if (bofVar3 != null) {
                j = bofVar3.S();
                debVar.e.f0();
                debVar.e.l0();
                debVar.e = null;
            }
            vjfVar.a(Long.valueOf(j), new zcb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        xcb xcbVar = new xcb(this, (byte) 3);
        sdb sdbVar = this.z1;
        bbb bbbVar = this.O1;
        if (sdbVar == null || bbbVar == null) {
            xcbVar.run();
            return;
        }
        bbbVar.f();
        boolean l0 = sdbVar.l0();
        boolean z = sdbVar.s0.getPainting().E;
        Utilities.g.b(new t9a(this, sdbVar, bbbVar.i0, bbbVar.j0, bbbVar, z, l0, xcbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.F0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.F0 = new tdb(this, activity, gg7.g1().getBoolean("stories_camera", false));
        ka9 ka9Var = this.S0;
        if (ka9Var != null) {
            ka9Var.k0 = 0.0f;
            ka9Var.l0.f(true, 0.0f);
        }
        this.F0.recordHevc = !this.E0.i();
        this.F0.setThumbDrawable(z());
        this.F0.initTexture();
        this.F0.setDelegate(new ddb(this, b));
        c0(this.J0, this.F0.a && this.j0 == 0, true);
        this.K0.setTranslationX(this.F0.a ? 0.0f : pm.M(46.0f));
        this.E0.setCameraView(this.F0);
        if (gg7.g1().getInt("storyhint2", 0) < 1) {
            this.a1.y();
            gg7.g1().edit().putInt("storyhint2", gg7.g1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!au3.g0(this.F0.getContext()) || !gg7.g1().getBoolean("dualcam", au3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && gg7.g1().getInt("storydualhint", 0) < 2) {
            this.p1.y();
        }
        n39 n39Var = this.G0;
        if (n39Var == null) {
            n39Var = new n39(activity, new ycb(this, (byte) 4));
            this.G0 = n39Var;
        }
        n39Var.a(this.F0);
        ey9 ey9Var = this.H0;
        if (ey9Var != null) {
            ceb cebVar = this.E0;
            Object blurRenderNode = cebVar.getBlurRenderNode();
            ey9Var.J = cebVar;
            ey9Var.K = blurRenderNode;
            ey9Var.invalidate();
        }
    }

    public final boolean q0() {
        tdb tdbVar;
        if ((!this.T1 && !this.U1) || (tdbVar = this.F0) == null || !tdbVar.isFrontface()) {
            return false;
        }
        int i = this.x2;
        return i == 2 || (i == 1 && this.g2);
    }

    public final void r() {
        bbb bbbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 != null || (bbbVar = this.O1) == null) {
            return;
        }
        boolean z = bbbVar.K;
        byte b = 1;
        deb debVar = this.b1;
        byte b2 = 0;
        if (z) {
            bitmap = null;
        } else {
            if (bbbVar.Z0 == null) {
                q = debVar.getPhotoBitmap();
            } else {
                ddb ddbVar = new ddb(this, (byte) 4);
                Point point = pm.q;
                q = bbb.q(ddbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.O1.K) {
            xlf textureView = debVar.getTextureView();
            int orientation = debVar.getOrientation();
            bbb bbbVar2 = this.O1;
            ge8 ge8Var = new ge8(this.b, textureView, bitmap, null, orientation, bbbVar2 != null ? bbbVar2.a1 : null, null, 0, false, false, this.v0, this.a);
            this.F1 = ge8Var;
            this.r.addView(ge8Var);
            ee8 ee8Var = this.G1;
            if (ee8Var != null) {
                ee8Var.setFilterView(this.F1);
            }
            TextureView myTextureView = this.F1.getMyTextureView();
            this.H1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            debVar.o(this.H1, this.F1);
            TextureView textureView2 = this.H1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.H1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            wd8 blurControl = this.F1.getBlurControl();
            this.I1 = blurControl;
            beb bebVar = this.l0;
            if (blurControl != null) {
                bebVar.addView(blurControl);
            }
            yd8 curveControl = this.F1.getCurveControl();
            this.J1 = curveControl;
            if (curveControl != null) {
                bebVar.addView(curveControl);
            }
            V();
            this.F1.getDoneTextView().setOnClickListener(new fdb(this, b2));
            this.F1.getCancelTextView().setOnClickListener(new fdb(this, b));
            this.F1.getToolsView().setVisibility(8);
            this.F1.getToolsView().setAlpha(0.0f);
            this.F1.getToolsView().setTranslationY(pm.M(186.0f));
            this.F1.m0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        uw4 uw4Var = this.Q0;
        ceb cebVar = this.E0;
        if (uw4Var != null) {
            boolean z2 = cebVar != null && cebVar.i();
            uw4 uw4Var2 = this.Q0;
            if (z2 == uw4Var2.T) {
                return;
            } else {
                uw4Var = uw4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (uw4Var != null) {
            v();
        }
        uw4 uw4Var3 = new uw4(this, this.c, this.b, this.a, this.q2, z, !z, cebVar != null && cebVar.i());
        this.Q0 = uw4Var3;
        uw4Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(cebVar.i());
        this.Q0.setMaxCount(Math.min(10, il2.b() - cebVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new xcb(this, (byte) 16));
        byte b = 2;
        this.Q0.setOnSelectListener(new xo2(this, z, b));
        this.Q0.setOnSelectMultipleListener(new ml6(this, b));
        k86 k86Var = this.p2;
        if (k86Var != null) {
            o22 o22Var = this.Q0.e;
            o22Var.B = k86Var;
            o22Var.k0();
        }
        this.n.addView(this.Q0, g2i.e(-1, -1, ws7.D1));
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
        bbb bbbVar;
        deb debVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        cf9 renderView;
        beb bebVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.z1 != null) {
            return;
        }
        deb debVar2 = this.b1;
        Pair<Integer, Integer> paintSize = debVar2.getPaintSize();
        bbb bbbVar2 = this.O1;
        Bitmap decodeFile = (bbbVar2 == null || !(bbbVar2.c || bbbVar2.g || this.L1 != null) || (file2 = bbbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        bbb bbbVar3 = this.O1;
        boolean z6 = false;
        if (bbbVar3 == null || (!(bbbVar3.c || bbbVar3.g || this.L1 != null) || (file = bbbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                beb bebVar2 = this.l0;
                int measuredWidth = bebVar2.getMeasuredWidth();
                int measuredHeight = bebVar2.getMeasuredHeight();
                bbbVar = this.O1;
                if (bbbVar != null || bbbVar.M) {
                    debVar = debVar2;
                    z2 = false;
                } else {
                    debVar = debVar2;
                    z2 = true;
                }
                File file3 = bbbVar != null ? null : bbbVar.L;
                if (bbbVar == null && bbbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (bbbVar != null || bbbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = debVar.getOrientation();
                bbb bbbVar4 = this.O1;
                ArrayList arrayList = bbbVar4 != null ? bbbVar4.T0 : null;
                wr6 wr6Var = new wr6();
                k20 k20Var = this.w0;
                deb debVar3 = this.b1;
                Activity activity = this.b;
                boolean z7 = z4;
                sdb sdbVar = new sdb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, bbbVar4, measuredWidth, measuredHeight, wr6Var, this.v0, this.a, k20Var, debVar3);
                this.z1 = sdbVar;
                bbb bbbVar5 = this.O1;
                sdbVar.setHasAudio(bbbVar5 == null && bbbVar5.y != null);
                this.z1.setBlurManager(this.v0);
                this.r.addView(this.z1);
                renderView = this.z1.getRenderView();
                this.A1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    bebVar = bebVar2;
                    bebVar.addView(this.A1);
                } else {
                    bebVar = bebVar2;
                }
                renderInputView = this.z1.getRenderInputView();
                this.B1 = renderInputView;
                if (renderInputView != null) {
                    bebVar.addView(renderInputView);
                }
                textDimView = this.z1.getTextDimView();
                this.C1 = textDimView;
                if (textDimView != null) {
                    bebVar.addView(textDimView);
                }
                entitiesView = this.z1.getEntitiesView();
                this.D1 = entitiesView;
                if (entitiesView != null) {
                    bebVar.addView(entitiesView);
                }
                selectionEntitiesView = this.z1.getSelectionEntitiesView();
                this.E1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    bebVar.addView(selectionEntitiesView);
                }
                V();
                this.z1.setOnDoneButtonClickedListener(new xcb(this, (byte) 13));
                this.z1.setOnCancelButtonClickedListener(new xcb(this, (byte) 14));
                sdb sdbVar2 = this.z1;
                sdbVar2.v0.setVisibility(0);
                sdbVar2.s0.setVisibility(0);
                sdbVar2.t0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        beb bebVar22 = this.l0;
        int measuredWidth2 = bebVar22.getMeasuredWidth();
        int measuredHeight2 = bebVar22.getMeasuredHeight();
        bbbVar = this.O1;
        if (bbbVar != null) {
        }
        debVar = debVar2;
        z2 = false;
        if (bbbVar != null) {
        }
        if (bbbVar == null) {
        }
        z3 = false;
        if (bbbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = debVar.getOrientation();
        bbb bbbVar42 = this.O1;
        ArrayList arrayList2 = bbbVar42 != null ? bbbVar42.T0 : null;
        wr6 wr6Var2 = new wr6();
        k20 k20Var2 = this.w0;
        deb debVar32 = this.b1;
        Activity activity2 = this.b;
        boolean z72 = z4;
        sdb sdbVar3 = new sdb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, bbbVar42, measuredWidth2, measuredHeight2, wr6Var2, this.v0, this.a, k20Var2, debVar32);
        this.z1 = sdbVar3;
        bbb bbbVar52 = this.O1;
        sdbVar3.setHasAudio(bbbVar52 == null && bbbVar52.y != null);
        this.z1.setBlurManager(this.v0);
        this.r.addView(this.z1);
        renderView = this.z1.getRenderView();
        this.A1 = renderView;
        if (renderView == null) {
        }
        renderInputView = this.z1.getRenderInputView();
        this.B1 = renderInputView;
        if (renderInputView != null) {
        }
        textDimView = this.z1.getTextDimView();
        this.C1 = textDimView;
        if (textDimView != null) {
        }
        entitiesView = this.z1.getEntitiesView();
        this.D1 = entitiesView;
        if (entitiesView != null) {
        }
        selectionEntitiesView = this.z1.getSelectionEntitiesView();
        this.E1 = selectionEntitiesView;
        if (selectionEntitiesView != null) {
        }
        V();
        this.z1.setOnDoneButtonClickedListener(new xcb(this, (byte) 13));
        this.z1.setOnCancelButtonClickedListener(new xcb(this, (byte) 14));
        sdb sdbVar22 = this.z1;
        sdbVar22.v0.setVisibility(0);
        sdbVar22.s0.setVisibility(0);
        sdbVar22.t0.setVisibility(0);
    }

    public final void u(boolean z) {
        n39 n39Var = this.G0;
        if (n39Var != null) {
            n39Var.f = null;
            Utilities.e.a((k39) n39Var.h);
            this.G0 = null;
            ceb cebVar = this.E0;
            if (cebVar != null) {
                cebVar.c.b(null);
            }
        }
        ey9 ey9Var = this.H0;
        if (ey9Var != null) {
            ey9Var.J = null;
            ey9Var.K = null;
            ey9Var.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new xcb(this, (byte) 9));
                return;
            }
            b0(new xcb(this, (byte) 10));
            this.F0.destroy(true, null);
            pm.F2(this.F0);
            ceb cebVar2 = this.E0;
            if (cebVar2 != null) {
                cebVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        uw4 uw4Var = this.Q0;
        if (uw4Var == null) {
            return;
        }
        this.n.removeView(uw4Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        ata ataVar = this.s2;
        if (ataVar != null) {
            ataVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        ge8 ge8Var = this.F1;
        if (ge8Var == null) {
            return;
        }
        ge8Var.d();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        beb bebVar = this.l0;
        if (textureView != null) {
            bebVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        wd8 wd8Var = this.I1;
        if (wd8Var != null) {
            bebVar.removeView(wd8Var);
            this.I1 = null;
        }
        yd8 yd8Var = this.J1;
        if (yd8Var != null) {
            bebVar.removeView(yd8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        sdb sdbVar = this.z1;
        if (sdbVar != null) {
            sdbVar.v0.removeAllViews();
            sdb sdbVar2 = this.z1;
            hd1 hd1Var = sdbVar2.Q1;
            if (hd1Var != null) {
                hd1Var.b.f();
                id1 id1Var = hd1Var.c;
                if (id1Var != null) {
                    id1Var.b();
                    hd1Var.c = null;
                }
            }
            sdbVar2.s0.h();
            sdbVar2.v0.setVisibility(8);
            sdbVar2.u0.setVisibility(8);
            sdbVar2.i0.postRunnable(new uj6((byte) 14));
            w28 w28Var = sdbVar2.U1;
            if (w28Var != null) {
                w28Var.dismiss();
            }
            cn2 cn2Var = sdbVar2.z1;
            if (cn2Var != null) {
                cn2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            cf9 cf9Var = this.A1;
            beb bebVar = this.l0;
            if (cf9Var != null) {
                bebVar.removeView(cf9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                bebVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                bebVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                bebVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                bebVar.removeView(view4);
                this.E1 = null;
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
