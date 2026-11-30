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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class qfb implements hq7 {
    public static qfb H2;
    public kl2 A0;
    public View A1;
    public final leb A2;
    public final efb B0;
    public View B1;
    public boolean B2;
    public veb C0;
    public hc8 C1;
    public boolean C2;
    public jc1 D0;
    public final gc8 D1;
    public boolean D2;
    public final j46 E;
    public final ux9 E0;
    public TextureView E1;
    public afb E2;
    public ValueAnimator F;
    public final lxb F0;
    public yb8 F1;
    public float F2;
    public lfb G;
    public final mxb G0;
    public ac8 G1;
    public ValueAnimator G2;
    public float H;
    public final pl2 H0;
    public File H1;
    public final RectF I;
    public final lxb I0;
    public ArrayList I1;
    public float J;
    public final ol2 J0;
    public ArrayList J1;
    public boolean K;
    public final qkc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public zbb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public jv4 N0;
    public long N1;
    public long O;
    public ir3 O0;
    public boolean O1;
    public boolean P;
    public final i99 P0;
    public int P1;
    public final pn Q;
    public final d51 Q0;
    public boolean Q1;
    public Runnable R;
    public final neb R0;
    public boolean R1;
    public kgc S;
    public final ql4 S0;
    public boolean S1;
    public int T;
    public final ql4 T0;
    public boolean T1;
    public int U;
    public final ji5 U0;
    public float U1;
    public int V;
    public final ji5 V0;
    public int V1;
    public boolean W;
    public final g8d W0;
    public boolean W1;
    public boolean X;
    public final ni5 X0;
    public boolean X1;
    public boolean Y;
    public final ffb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final j63 a;
    public int a0;
    public final hwb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final hkc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final vp8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final gfb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final meb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final sq3 f1;
    public Runnable f2;
    public byte g0;
    public p59 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final s59 h1;
    public pcb h2;
    public final dfb i0;
    public p59 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final b81 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final ni5 l1;
    public boolean l2;
    public final ecb m0;
    public final ni5 m1;
    public d76 m2;
    public final pfb n;
    public final FrameLayout n0;
    public final ni5 n1;
    public kq6 n2;
    public final ql4 o0;
    public final ni5 o1;
    public ValueAnimator o2;
    public final a6a p0;
    public final wp8 p1;
    public pta p2;
    public final xpa q0;
    public final h9c q1;
    public Boolean q2;
    public final ifb r;
    public udb r0;
    public zb1 r1;
    public beb r2;
    public final sl4 s;
    public final tl0 s0;
    public bfb s1;
    public AnimatorSet s2;
    public final n00 t0;
    public cfb t1;
    public boolean t2;
    public final eu8 u0;
    public final hwb u1;
    public int u2;
    public boolean v0;
    public final d51 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public ueb w1;
    public mfb w2;
    public long x;
    public String x0;
    public ee9 x1;
    public boolean x2;
    public hfb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public zdb y2;
    public sdb z0;
    public View z1;
    public tl3 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [leb] */
    public qfb(Activity activity, int i) {
        j63 j63Var = new j63();
        this.a = j63Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new pn((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new sdb();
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
        qeb qebVar = new qeb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new qv4() { // from class: leb
            @Override // qv4
            public final void a(nv4 nv4Var, int[] iArr) {
                i99 i99Var = qfb.this.P0;
                if (i99Var != null) {
                    i99Var.h();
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
        hl.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        pfb pfbVar = new pfb(this, activity);
        this.n = pfbVar;
        feb febVar = new feb(this, (byte) 7);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(pfbVar, febVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        sl4 sl4Var = new sl4(activity, windowManager, this.n, layoutParams);
        this.s = sl4Var;
        sl4Var.a(new yeb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        pfb pfbVar2 = this.n;
        ifb ifbVar = new ifb(this, activity);
        this.r = ifbVar;
        pfbVar2.addView(ifbVar);
        ifb ifbVar2 = this.r;
        dfb dfbVar = new dfb(this, activity);
        this.i0 = dfbVar;
        ifbVar2.addView(dfbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new tl0(this.i0);
        this.t0 = new n00();
        ifb ifbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        ifbVar3.addView(frameLayout);
        ifb ifbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        ifbVar4.addView(frameLayout2);
        ifb ifbVar5 = this.r;
        ecb ecbVar = new ecb((byte) 1, activity, this);
        this.m0 = ecbVar;
        ifbVar5.addView(ecbVar);
        byte b = 8;
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        ifb ifbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        ifbVar6.addView(frameLayout3);
        byte b2 = 15;
        w21.a(this.n, new oy(b2));
        efb efbVar = new efb(this, activity, this.s0, this.r, j63Var);
        this.B0 = efbVar;
        pfb pfbVar3 = this.n;
        Objects.requireNonNull(pfbVar3);
        byte b3 = 5;
        efbVar.setCancelGestures(new qbb(pfbVar3, b3));
        this.B0.setResetState(new zdb(this, (byte) 21));
        this.i0.addView(this.B0, rwe.e(-1, -1, lq7.D1));
        this.B0.setOnClickListener(new heb(this, (byte) 13));
        dfb dfbVar2 = this.i0;
        boolean z = this.K;
        dfbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        dfb dfbVar3 = this.i0;
        float M = hl.M(12.0f);
        yi yiVar = xlc.a;
        dfbVar3.setOutlineProvider(new vlc(0, M));
        this.i0.setClipToOutline(true);
        zdb zdbVar = new zdb(this, (byte) 22);
        gc8 gc8Var = new gc8(activity);
        gc8Var.a = new TextPaint(1);
        gc8Var.b = new TextPaint(1);
        v43 v43Var = v43.h;
        gc8Var.s = new mm(gc8Var, 0L, 350L, v43Var);
        gc8Var.J = new a68(gc8Var, b);
        gc8Var.y = zdbVar;
        this.D1 = gc8Var;
        ffb ffbVar = new ffb(this, activity, this.s0, this.t0);
        this.Y0 = ffbVar;
        ffbVar.setCollageView(this.B0);
        ffb ffbVar2 = this.Y0;
        ffbVar2.w = new zdb(this, (byte) 23);
        ffbVar2.setOnTapListener(new zdb(this, (byte) 24));
        this.Y0.setVisibility(8);
        ffb ffbVar3 = this.Y0;
        ffbVar3.O = new zdb(this, (byte) 25);
        this.i0.addView(ffbVar3, rwe.e(-1, -1, lq7.D1));
        this.i0.addView(this.D1, rwe.e(-1, -1, lq7.D1));
        pfb pfbVar4 = this.n;
        byte b4 = 13;
        gfb gfbVar = new gfb(this, activity, pfbVar4, pfbVar4, this.r, j63Var, this.s0);
        this.d1 = gfbVar;
        gfbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new qja(b2));
        w21.a(this.m0, new s10(this, (byte) 21));
        this.d1.setOnHeightUpdate(new aeb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new aeb(this, b3));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new aeb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new aeb(this, (byte) 7));
        eu8 eu8Var = new eu8(b4, activity, this);
        this.u0 = eu8Var;
        this.r.addView(eu8Var);
        hwb hwbVar = new hwb(activity, this.r, this.i0, j63Var, this.s0);
        this.a1 = hwbVar;
        hwbVar.setOnTimelineClick(new zdb(this, (byte) 17));
        this.a1.setOnHeightChange(new zdb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, rwe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        hkc hkcVar = new hkc(activity);
        this.b1 = hkcVar;
        hkcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, rwe.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, rwe.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, rwe.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        hwb hwbVar2 = new hwb(activity, this.r, this.i0, j63Var, this.s0);
        this.u1 = hwbVar2;
        hwbVar2.Y0 = true;
        hwbVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, rwe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        meb mebVar = new meb(this, activity, j63Var, this.s0);
        this.e1 = mebVar;
        mebVar.setVisibility(8);
        this.m0.addView(this.e1, rwe.e(-1, -2, 85));
        ql4 ql4Var = new ql4(activity);
        this.o0 = ql4Var;
        ql4Var.setContentDescription(xd6.M0(2131754874, null));
        ql4 ql4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ql4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        ql4 ql4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ql4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(xrb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new heb(this, (byte) 2));
        this.j0.addView(this.o0, rwe.e(56, 56, 51));
        this.s.a(this.o0);
        a6a a6aVar = new a6a(activity, i);
        this.p0 = a6aVar;
        a6aVar.a(false, false);
        this.p0.setOnClickListener(new b19(this, activity, (byte) 27));
        this.j0.addView(this.p0, rwe.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        xpa xpaVar = new xpa(activity);
        this.q0 = xpaVar;
        xpaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(hl.o());
        this.q0.l(xd6.M0(2131746072, null), false);
        this.q0.getPaint().setShadowLayer(hl.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(hl.M(144.0f));
        this.j0.addView(this.q0, rwe.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, rwe.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        aeb aebVar = new aeb(this, b);
        pfb pfbVar5 = this.n;
        sq3 sq3Var = new sq3(activity);
        sq3Var.x = true;
        sq3Var.y = true;
        sq3Var.h = aebVar;
        sq3Var.a = i;
        sq3Var.b = pfbVar5;
        sq3Var.setScaleType(scaleType);
        sq3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        sq3Var.setBackground(xrb.f0(553648127, 1, -1));
        sq3Var.setVisibility(8);
        sq3Var.setAlpha(0.0f);
        sq3Var.setOnClickListener(new yh3(sq3Var, (byte) 4));
        sq3Var.f = new mi2(hl.M(18.0f), hl.M(2.0f), -1);
        sq3Var.d();
        this.f1 = sq3Var;
        ni5 ni5Var = new ni5(activity, 1);
        ni5Var.o(1.0f, -71.0f);
        ni5Var.d = 2000L;
        ni5Var.V = false;
        ni5Var.I.r(true, false);
        this.l1 = ni5Var;
        ni5Var.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        this.j0.addView(this.l1, rwe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        s59 s59Var = new s59(activity);
        this.h1 = s59Var;
        s59Var.setScaleType(scaleType);
        s59 s59Var2 = this.h1;
        zbb zbbVar = this.L1;
        s59Var2.setImageResource((zbbVar == null || !zbbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(xrb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new heb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        b81 b81Var = new b81(activity);
        this.k1 = b81Var;
        b81Var.setBackground(xrb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new heb(this, (byte) 4));
        this.k0.addView(this.k1, rwe.r(46, 56, 53));
        this.k0.addView(this.h1, rwe.r(46, 56, 53));
        this.k0.addView(this.f1, rwe.e(46, 56, 53));
        lxb lxbVar = new lxb(activity);
        this.F0 = lxbVar;
        lxbVar.setBackground(xrb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new heb(this, b3));
        this.F0.setOnLongClickListener(new ys(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, rwe.e(56, 56, 53));
        mxb mxbVar = new mxb(activity);
        this.G0 = mxbVar;
        mxbVar.setContentDescription(xd6.M0(2131754882, null));
        this.G0.setOnClickListener(new heb(this, (byte) 6));
        boolean g0 = os3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, rwe.e(56, 56, 53));
        pl2 pl2Var = new pl2(activity);
        this.H0 = pl2Var;
        pl2Var.setContentDescription(xd6.M0(2131754891, null));
        this.H0.setBackground(xrb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (kl2) kl2.a().get(6);
        }
        this.H0.setOnClickListener(new heb(this, (byte) 7));
        this.H0.a(new ll2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, rwe.e(56, 56, 53));
        lxb lxbVar2 = new lxb(activity);
        this.I0 = lxbVar2;
        lxbVar2.setContentDescription(xd6.M0(2131754890, null));
        this.I0.setBackground(xrb.f0(553648127, 1, -1));
        this.I0.a(new ll2(new kl2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new heb(this, b));
        this.s.a(this.I0);
        this.j0.addView(this.I0, rwe.e(56, 56, 53));
        ol2 ol2Var = new ol2(activity, this.s);
        this.J0 = ol2Var;
        ol2Var.a.y0(6);
        this.J0.setSelected((kl2) null);
        this.J0.setOnLayoutClick(new aeb(this, (byte) 9));
        this.j0.addView(this.J0, rwe.e(-1, 56, 53));
        ni5 ni5Var2 = new ni5(activity, 1);
        ni5Var2.o(1.0f, -20.0f);
        ni5Var2.d = 5000L;
        ni5Var2.j(true);
        ni5Var2.u(xd6.M0(2131744362, null));
        ni5Var2.r0 = new jwa((byte) 4);
        this.m1 = ni5Var2;
        ni5Var2.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        this.j0.addView(this.m1, rwe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ni5 ni5Var3 = new ni5(activity, 2);
        ni5Var3.o(0.0f, 28.0f);
        ni5Var3.d = 5000L;
        ni5Var3.q(true);
        this.n1 = ni5Var3;
        this.j0.addView(ni5Var3, rwe.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ni5 ni5Var4 = new ni5(activity, 1);
        ni5Var4.o(1.0f, -20.0f);
        ni5Var4.d = 5000L;
        ni5Var4.u(xd6.M0(2131744350, null));
        this.o1 = ni5Var4;
        ni5Var4.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        this.j0.addView(this.o1, rwe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        qkc qkcVar = new qkc(activity);
        Paint paint = new Paint(1);
        qkcVar.a = paint;
        Paint paint2 = new Paint(1);
        qkcVar.b = paint2;
        qkcVar.e = new mm(qkcVar, 0L, 250L, v43Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        hn hnVar = new hn(false, true, true);
        qkcVar.c = hnVar;
        hnVar.n(0.3f, 250L, v43Var);
        hnVar.w(hl.M(13.0f));
        hnVar.u(-1);
        hnVar.x(hl.o());
        hnVar.setCallback(qkcVar);
        hnVar.b = 1;
        qkcVar.a(0L, false);
        this.K0 = qkcVar;
        i0(false, false);
        this.j0.addView(this.K0, rwe.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R();
        i99 i99Var = new i99(activity);
        this.P0 = i99Var;
        i99Var.setDelegate(qebVar);
        i99 i99Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        i99Var2.o0 = -1.0f;
        i99Var2.p0 = z2;
        i99Var2.invalidate();
        this.l0.addView(this.P0, rwe.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        d51 d51Var = new d51(j63Var, activity, true);
        this.Q0 = d51Var;
        d51Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(xd6.M0(2131748534, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, rwe.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new heb(this, (byte) 9));
        ni5 ni5Var5 = new ni5(activity, 3);
        ni5Var5.q(true);
        ni5Var5.u(xd6.M0(2131744360, null));
        ni5Var5.h = hl.M(320.0f);
        ni5Var5.d = 5000L;
        ni5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = ni5Var5;
        this.l0.addView(ni5Var5, rwe.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        g8d g8dVar = new g8d(activity);
        this.W0 = g8dVar;
        g8dVar.N = false;
        g8dVar.setAlpha(0.0f);
        this.l0.addView(this.W0, rwe.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new feb(this, (byte) 8));
        g8d g8dVar2 = this.W0;
        this.U1 = 0.0f;
        g8dVar2.b(false, 0.0f);
        ux9 ux9Var = new ux9(activity, i, new zdb(this, (byte) 20));
        this.E0 = ux9Var;
        ux9Var.c = new aeb(this, (byte) 10);
        this.l0.addView(ux9Var, rwe.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        neb nebVar = new neb(this, activity);
        this.R0 = nebVar;
        nebVar.setOnSwitchModeListener(new aeb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new aeb(this, (byte) 12));
        this.n0.addView(this.R0, rwe.e(-1, 48, 55));
        this.s.a(this.R0);
        ql4 ql4Var4 = new ql4(activity);
        this.S0 = ql4Var4;
        ql4Var4.setContentDescription(xd6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(xrb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, rwe.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new heb(this, (byte) 10));
        ql4 ql4Var5 = new ql4(activity);
        this.T0 = ql4Var5;
        ql4Var5.setContentDescription(xd6.M0(2131748536, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(xrb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, rwe.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new heb(this, (byte) 11));
        ji5 ji5Var = new ji5(activity);
        this.U0 = ji5Var;
        this.n0.addView(ji5Var, rwe.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        ji5 ji5Var2 = new ji5(activity);
        this.V0 = ji5Var2;
        ji5Var2.a.t(xd6.M0(2131744349, null), false, true);
        ji5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, rwe.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        d51 d51Var2 = new d51(j63Var, activity, true);
        d51Var2.setRoundRadius(24);
        this.v1 = d51Var2;
        d51Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(xd6.M0(2131744335, null), false, true);
        this.v1.setOnClickListener(new heb(this, (byte) 12));
        this.n0.addView(this.v1, rwe.d(-1, 48.0f, lq7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        vp8 vp8Var = new vp8(activity);
        vp8Var.b = new ArrayList();
        vp8Var.e = true;
        vp8Var.h = true;
        View view = new View(activity);
        vp8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        vp8Var.addView(view, rwe.e(-1, -1, lq7.D1));
        vp8Var.a(0, R.drawable.media_draw, xd6.M0(2131754809, null));
        vp8Var.a(2, R.drawable.msg_photo_sticker, xd6.M0(2131754751, null));
        vp8Var.a(1, R.drawable.msg_photo_text2, xd6.M0(2131754802, null));
        vp8Var.a(3, R.drawable.media_crop, xd6.M0(2131751656, null));
        vp8Var.a(4, R.drawable.msg_photo_settings, xd6.M0(2131754806, null));
        String M0 = xd6.M0(2131745360, null);
        vp8Var.d = M0;
        vp8Var.e = true;
        up8 up8Var = new up8(vp8Var, activity, M0, true);
        vp8Var.c = up8Var;
        up8Var.setContentDescription(xd6.M0(2131745360, null));
        vp8Var.addView(vp8Var.c, rwe.c(-2.0f, -2));
        vp8Var.e();
        this.c1 = vp8Var;
        vp8Var.setVisibility(8);
        this.c1.setOnClickListener(new aeb(this, (byte) 13));
        this.n0.addView(this.c1, rwe.e(-1, 52, 23));
        h9c h9cVar = new h9c(activity);
        this.q1 = h9cVar;
        h9cVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, rwe.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        wp8 wp8Var = new wp8(activity, i, j63Var);
        this.p1 = wp8Var;
        this.i0.addView(wp8Var, rwe.e(-1, -1, lq7.D1));
        m0(false);
    }

    public static qfb D(Activity activity, int i) {
        qfb qfbVar = H2;
        if (qfbVar != null && (qfbVar.b != activity || qfbVar.c != i)) {
            qfbVar.p(false);
            qfbVar = null;
            H2 = null;
        }
        if (qfbVar != null) {
            return qfbVar;
        }
        qfb qfbVar2 = new qfb(activity, i);
        H2 = qfbVar2;
        return qfbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = b00.e(context, R.drawable.story_camera);
        int M = hl.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new zeb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        qfb qfbVar = H2;
        if (qfbVar != null) {
            qfbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        zbb zbbVar = this.L1;
        if (zbbVar != null) {
            return zbbVar.r();
        }
        return 1;
    }

    public final String B() {
        veb vebVar = this.C0;
        if (vebVar == null || vebVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.v2.get(this.u2);
    }

    public final ir3 C() {
        if (this.O0 == null) {
            ir3 ir3Var = new ir3(this.b);
            this.O0 = ir3Var;
            this.l0.addView(ir3Var, rwe.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        veb vebVar = this.C0;
        if (vebVar == null || vebVar.getCameraSession() == null) {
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
            p59 p59Var = new p59(R.raw.sun_outline, hl.M(28.0f), hl.M(28.0f), true, null);
            this.i1 = p59Var;
            p59Var.h = true;
            zbb zbbVar = this.L1;
            if (zbbVar == null || !zbbVar.y0) {
                p59Var.K(0);
                this.i1.H(0);
            } else {
                p59Var.H(35);
                this.i1.K(36);
            }
            this.i1.a0 = true;
            int v0 = xrb.v0(xrb.J9, this.a);
            this.i1.L(v0, "Sunny");
            this.i1.L(v0, "Path 6");
            this.i1.L(v0, "Path");
            this.i1.L(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(xrb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new heb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, rwe.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        ueb uebVar = this.w1;
        if (uebVar == null) {
            return;
        }
        this.w2 = null;
        uebVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-hl.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(hl.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-hl.M(32.0f));
        this.w1.setVisibility(8);
    }

    public final boolean H() {
        return !this.b2 && (this.B0.i() ? this.B0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        jv4 jv4Var;
        if (this.X || (jv4Var = this.N0) == null) {
            return false;
        }
        return jv4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) hl.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + hl.m)));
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
        zbb zbbVar;
        zbb zbbVar2;
        d51 d51Var;
        xpa xpaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        zbb zbbVar3;
        zbb zbbVar4;
        zbb zbbVar5;
        zbb zbbVar6;
        veb vebVar;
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
        vp8 vp8Var = this.c1;
        if (vp8Var != null) {
            vp8Var.b(i == 1, z);
        }
        ol2 ol2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !ol2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !ol2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || ol2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        efb efbVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (vebVar = this.C0) == null || !vebVar.a || ol2Var.e || efbVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || ol2Var.e) ? false : true, z);
        m0(z);
        sq3 sq3Var = this.f1;
        b81 b81Var = this.k1;
        s59 s59Var = this.h1;
        hwb hwbVar = this.u1;
        hwb hwbVar2 = this.a1;
        d51 d51Var2 = this.v1;
        xpa xpaVar2 = this.q0;
        gfb gfbVar = this.d1;
        ji5 ji5Var = this.V0;
        ji5 ji5Var2 = this.U0;
        ux9 ux9Var = this.E0;
        ffb ffbVar = this.Y0;
        ecb ecbVar = this.m0;
        neb nebVar = this.R0;
        i99 i99Var = this.P0;
        if (!z) {
            veb vebVar2 = this.C0;
            if (vebVar2 != null) {
                vebVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            ffbVar.setAlpha(((i != 1 || efbVar.i()) && i != 2) ? 0.0f : 1.0f);
            efbVar.setAlpha((i == 0 || (i == 1 && efbVar.i())) ? 1.0f : 0.0f);
            i99Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            i99Var.setTranslationY(i == 0 ? 0.0f : hl.M(16.0f));
            ux9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            nebVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            nebVar.setTranslationY((i != 0 || H()) ? hl.M(16.0f) : 0.0f);
            ji5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            ji5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            ecbVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            ecbVar.setTranslationY((i == 1 || i == 2) ? 0.0f : hl.M(12.0f));
            gfbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            s59Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            b81Var.setAlpha((i != 1 || (this.P1 != 1 && ((zbbVar2 = this.L1) == null || TextUtils.isEmpty(zbbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            sq3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (zbbVar = this.L1) != null && zbbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            hwbVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            hwbVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            xpaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            d51Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        veb vebVar3 = this.C0;
        if (vebVar3 != null) {
            d51Var = d51Var2;
            xpaVar = xpaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(vebVar3, (Property<veb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            d51Var = d51Var2;
            xpaVar = xpaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || efbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(ffbVar, (Property<ffb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && efbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(efbVar, (Property<efb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(i99Var, (Property<i99, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : hl.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(i99Var, (Property<i99, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ux9Var, (Property<ux9, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(nebVar, (Property<neb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(nebVar, (Property<neb, Float>) property2, (i != 0 || H()) ? hl.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ji5Var2, (Property<ji5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ji5Var, (Property<ji5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ecbVar, (Property<ecb, Float>) property, ((i == 1 && ((zbbVar6 = this.L1) == null || zbbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((zbbVar5 = this.L1) == null || zbbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = hl.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(ecbVar, (Property<ecb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(gfbVar, (Property<gfb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(xpaVar, (Property<xpa, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(d51Var, (Property<d51, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(hwbVar2, (Property<hwb, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(hwbVar, (Property<hwb, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(s59Var, (Property<s59, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property, (i == 1 || (this.P1 != 1 && ((zbbVar4 = this.L1) == null || TextUtils.isEmpty(zbbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(sq3Var, (Property<sq3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (zbbVar3 = this.L1) != null && zbbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<g8d, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new reb(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(v43.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ecbVar, (Property<ecb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(gfbVar, (Property<gfb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(xpaVar, (Property<xpa, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(d51Var, (Property<d51, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(hwbVar2, (Property<hwb, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(hwbVar, (Property<hwb, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(s59Var, (Property<s59, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property, (i == 1 || (this.P1 != 1 && ((zbbVar4 = this.L1) == null || TextUtils.isEmpty(zbbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(sq3Var, (Property<sq3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<g8d, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new reb(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(v43.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        pcb pcbVar = this.h2;
        if (pcbVar != null) {
            hl.r(pcbVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new pcb((Object) this, (Object) runnable, (byte) 4);
        ffb ffbVar = this.Y0;
        ffbVar.setAlpha(0.0f);
        ffbVar.setVisibility(0);
        ffbVar.n(this.L1, this.h2, j);
        ffbVar.q(this.L1, false);
        hl.e3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        zbb zbbVar;
        zbb zbbVar2;
        zbb zbbVar3;
        ueb uebVar;
        zbb zbbVar4;
        ueb uebVar2;
        ueb uebVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            gfb gfbVar = this.d1;
            if (gfbVar != null && gfbVar.O1) {
                gfbVar.N1 = false;
                gfbVar.z(false, false);
                return false;
            }
            if (this.R1) {
                i99 i99Var = this.P0;
                if (i99Var.s0) {
                    i99Var.s0 = false;
                    i99Var.w0 = SystemClock.elapsedRealtime();
                    i99Var.v0 = true;
                    ((qeb) i99Var.a).e(false);
                    i99Var.K.c(false);
                    i99Var.L.c(false);
                    i99Var.M.c(false);
                    i99Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !gfbVar.p()) {
                meb mebVar = this.e1;
                if (mebVar.N) {
                    mebVar.d(false, true);
                    return false;
                }
                jv4 jv4Var = this.N0;
                if (jv4Var != null) {
                    r7 r7Var = jv4Var.H;
                    if (r7Var == null || !r7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = r7Var.getSearchField();
                    if (jv4Var.w.c()) {
                        hl.u1(searchField);
                        return false;
                    }
                    jv4Var.y.C(r7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (uebVar3 = this.w1) == null || !uebVar3.x0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    efb efbVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = efbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((tl2) obj).n != null) {
                                efbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((zbbVar2 = this.L1) == null || (!zbbVar2.n && !zbbVar2.u)) && !this.v0)) {
                        if (zbbVar2 != null && zbbVar2.g && ((uebVar2 = this.w1) == null || !uebVar2.r0())) {
                            zbb zbbVar5 = this.L1;
                            if (!zbbVar5.j) {
                            }
                        }
                        ueb uebVar4 = this.w1;
                        if (uebVar4 == null || !uebVar4.x0()) {
                            if (this.w0 == 0 && (((this.M1 && !efbVar.i() && (((uebVar = this.w1) == null || !uebVar.r0()) && ((zbbVar4 = this.L1) == null || zbbVar4.Z0 == null))) || !this.c1.h) && (((zbbVar3 = this.L1) == null || !zbbVar3.g || (!zbbVar3.n && !zbbVar3.u)) && !this.v0 && (zbbVar3 == null || !zbbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            j63 j63Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j63Var, this.b);
                            String M0 = xd6.M0(2131751362, null);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = M0;
                            idVar.U = xd6.M0(2131746997, null);
                            zbb zbbVar6 = this.L1;
                            if (zbbVar6 != null && !zbbVar6.g && !zbbVar6.o) {
                                alertDialog$Builder.h(xd6.M0(zbbVar6.c ? 2131744299 : 2131744131, null), new feb(this, (byte) 9));
                            }
                            zbb zbbVar7 = this.L1;
                            alertDialog$Builder.j(xd6.M0((zbbVar7 == null || !zbbVar7.c || zbbVar7.g) ? 2131751363 : 2131744332, null), new feb(this, (byte) 10));
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            idVar.show();
                            View c = idVar.c(-1);
                            if (c instanceof TextView) {
                                int i2 = xrb.q7;
                                vsb.X((TextView) c, i2, j63Var);
                                hf0 Y = xrb.Y(fn2.o(xrb.v0(i2, j63Var), 51), 6, 6);
                                rsb g = vsb.g(i2, 51);
                                c.setBackground(Y);
                                vsb.j(c, Y, null, g, j63Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (zbbVar = this.L1) == null || zbbVar.b0) {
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
        i99 i99Var = this.P0;
        if (i == 0) {
            u(false);
            i99Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        gfb gfbVar = this.d1;
        ecb ecbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            ecbVar.setVisibility(i2 == 1 ? 0 : 8);
            gfbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        hkc hkcVar = this.b1;
        ffb ffbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            ecbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ffbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            h9c h9cVar = this.q1;
            h9cVar.setAlpha(0.0f);
            h9cVar.setVisibility(8);
            hkcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        gc8 gc8Var = this.D1;
        if (i2 == 1) {
            zbb zbbVar = this.L1;
            if (zbbVar == null || !zbbVar.n) {
                t();
                G();
            }
            if (gc8Var != null) {
                gc8Var.setAllowTouch(false);
            }
            ffbVar.x(2, false);
            ffbVar.x(3, false);
            ffbVar.x(4, false);
            ffbVar.x(5, false);
            ffbVar.x(7, false);
            zbb zbbVar2 = this.L1;
            j = 0;
            hkcVar.setVisibility((zbbVar2 == null || zbbVar2.h0 < 30000) ? 8 : 0);
            ecbVar.setAlpha(1.0f);
            ecbVar.setTranslationY(0.0f);
            zbb zbbVar3 = this.L1;
            gfbVar.setVisibility((zbbVar3 == null || zbbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            ir3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            lh3 lh3Var = C.h;
            if (lh3Var != null) {
                hl.r(lh3Var);
            }
            lh3 lh3Var2 = new lh3(C, (byte) 17);
            C.h = lh3Var2;
            hl.e3(lh3Var2, 3500L);
            i99Var.h();
        }
        this.W1 = false;
        if (gc8Var != null) {
            gc8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (gfbVar != null) {
            gfbVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            qu6.d0(i4).D(0);
            qu6.d0(i4).Y0(false, true, false, 0);
            qu6.d0(i4).Y0(false, true, false, 2);
            z9b O1 = ef7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            ef7.s1(i4).O1().T();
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
        efb efbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        zbb zbbVar;
        boolean z;
        String str2;
        jw5 jw5Var;
        boolean z2;
        zbb zbbVar2;
        boolean z3;
        CharSequence charSequence2;
        boolean z4;
        zbb zbbVar3;
        boolean z5;
        wx n;
        zbb zbbVar4;
        jic textureView;
        zbb zbbVar5;
        efb efbVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            i99 i99Var = this.P0;
            i99Var.setVisibility(0);
            if (i99Var != null) {
                i99Var.g(false);
            }
            this.R0.setVisibility(0);
            g8d g8dVar = this.W0;
            g8dVar.setVisibility(0);
            g8dVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            zbb zbbVar6 = this.L1;
            if (zbbVar6 != null) {
                zbbVar6.i(false);
                this.L1 = null;
            }
            if (efbVar2 != null) {
                efbVar2.b();
                i99Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new zdb(this, (byte) 11));
            ir3 ir3Var = this.O0;
            if (ir3Var != null) {
                ir3Var.setVisibility(8);
            }
            this.X0.f(true);
            ni5 ni5Var = this.m1;
            if (ni5Var != null) {
                ni5Var.f(true);
            }
        }
        hwb hwbVar = this.a1;
        ecb ecbVar = this.m0;
        s59 s59Var = this.h1;
        vp8 vp8Var = this.c1;
        ffb ffbVar = this.Y0;
        gfb gfbVar = this.d1;
        xpa xpaVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            zbb zbbVar7 = i2 == 1 ? this.L1 : null;
            sq3 sq3Var = this.f1;
            sq3Var.setEntry(zbbVar7);
            int i5 = this.P1;
            efbVar = efbVar2;
            b81 b81Var = this.k1;
            if (i5 == 1) {
                s59Var.setVisibility(0);
                zbb zbbVar8 = this.L1;
                f0(zbbVar8 != null && zbbVar8.Y, false);
                b81Var.setVisibility(0);
                ffbVar.x(-9982, false);
                ((wi8) b81Var.c).a(ffbVar.j(), false);
                xpaVar.setRightPadding(hl.M(144.0f));
                r8 = 0;
            } else {
                zbb zbbVar9 = this.L1;
                if (zbbVar9 == null || TextUtils.isEmpty(zbbVar9.y)) {
                    r8 = 0;
                    xpaVar.setRightPadding(hl.M(48.0f));
                } else {
                    s59Var.setVisibility(8);
                    r8 = 0;
                    b81Var.setVisibility(0);
                    ((wi8) b81Var.c).a(true, false);
                    xpaVar.setRightPadding(hl.M(48.0f));
                }
            }
            sq3Var.setVisibility(r8);
            zbb zbbVar10 = this.L1;
            if (zbbVar10 == null || !zbbVar10.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            vp8Var.setVisibility(r8);
            ffbVar.setVisibility(r8);
            zbb zbbVar11 = this.L1;
            gfbVar.setVisibility(((zbbVar11 == null || zbbVar11.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            zbb zbbVar12 = this.L1;
            layoutParams.bottomMargin = hl.M(((zbbVar12 == null || zbbVar12.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            ecbVar.setVisibility(0);
            ecbVar.clearFocus();
            zbb zbbVar13 = this.L1;
            gfbVar.A(zbbVar13 == null ? 86400 : zbbVar13.I0, false);
            gfbVar.setPeriodVisible(!ef7.s1(i4).M3() && ((zbbVar = this.L1) == null || !zbbVar.g));
            zbb zbbVar14 = this.L1;
            gfbVar.setHasRoundVideo((zbbVar14 == null || zbbVar14.o0 == null) ? false : true);
            if (gfbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                zbb zbbVar15 = this.L1;
                if (zbbVar15 == null || !zbbVar15.n) {
                    i3 = i4;
                    charSequence = "";
                    gfbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = zbbVar15.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = jfc.r(ef7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        zbb zbbVar16 = this.L1;
                        append = new SpannableStringBuilder(a77.g6()).append((CharSequence) " ").append((CharSequence) r);
                        zbbVar16.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = ef7.s1(i4).M0(Long.valueOf(-ig3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        zbb zbbVar17 = this.L1;
                        append = new SpannableStringBuilder(a77.g6()).append((CharSequence) " ").append(charSequence3);
                        zbbVar17.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(xd6.M0(2131744384, null));
                        i3 = i4;
                        spannableString.setSpan(new v57((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    gfbVar.v(append, str);
                }
            }
            zbb zbbVar18 = this.L1;
            boolean z6 = (zbbVar18 != null && zbbVar18.v() && this.L1.t()) ? false : true;
            boolean z7 = hwbVar.k0;
            hwbVar.k0 = z6;
            hwbVar.j0.f(z6, true);
            hwbVar.invalidate();
        } else {
            efbVar = efbVar2;
            i3 = i4;
            charSequence = "";
        }
        d51 d51Var = this.v1;
        hwb hwbVar2 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            xpaVar.setVisibility(0);
            hwbVar2.setVisibility(0);
            zbb zbbVar19 = this.L1;
            if (zbbVar19 == null || !zbbVar19.b0) {
                str2 = null;
            } else {
                str2 = null;
                xpaVar.l(xd6.M0(2131746074, null), false);
            }
            ecbVar.setVisibility(0);
            d51Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            xpaVar.l(xd6.M0(2131746074, str2), z);
        }
        meb mebVar = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            zbb zbbVar20 = this.L1;
            boolean z8 = (zbbVar20 == null || zbbVar20.J0 == 0) ? false : true;
            boolean z9 = zbbVar20 != null && zbbVar20.g;
            String M02 = xd6.M0(z9 ? 2131751311 : z8 ? 2131743451 : 2131747973, null);
            boolean z10 = !z8;
            boolean z11 = z9;
            if (TextUtils.equals(M02, vp8Var.d) && z10 == vp8Var.e) {
                z3 = z8;
            } else {
                vp8Var.removeView(vp8Var.c);
                z3 = z8;
                Context context = vp8Var.getContext();
                vp8Var.d = M02;
                vp8Var.e = z10;
                up8 up8Var = new up8(vp8Var, context, M02, z10);
                vp8Var.c = up8Var;
                up8Var.setContentDescription(M02);
                vp8Var.addView(vp8Var.c, rwe.c(-2.0f, -2));
                vp8Var.e();
            }
            hwbVar2.setVisibility(8);
            d51Var.setVisibility(8);
            if (!this.i2) {
                zbb zbbVar21 = this.L1;
                if (zbbVar21 == null || !zbbVar21.u) {
                    ffbVar.set(zbbVar21);
                } else {
                    ffbVar.l(zbbVar21);
                }
            }
            this.i2 = false;
            gfbVar.f.getEditText().setOnPremiumMenuLockClickListener(ef7.s1(i3).l5() ? null : new zdb(this, (byte) 12));
            mebVar.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                mebVar.d(false, false);
                mebVar.c = arrayList;
                mebVar.d = arrayList2;
                mebVar.e = arrayList3;
                mebVar.x = new mob(Integer.toString(arrayList.size()), 20.0f, hl.o1("fonts/num.otf"));
                mebVar.L = new mob(xd6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                mebVar.b.g3.O(false);
                mebVar.setSelected(this.I1.indexOf(this.L1));
            }
            hwbVar.setMaxCount((z3 || z11 || this.I1 != null || ((zbbVar5 = this.L1) != null && (zbbVar5.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                zbb zbbVar22 = this.L1;
                if (zbbVar22 == null || !(zbbVar22.c || zbbVar22.g || this.v0)) {
                    gfbVar.W = true;
                    charSequence2 = charSequence;
                    gfbVar.f.setText(charSequence2);
                    zbb zbbVar23 = this.L1;
                    vp8Var.d(4, zbbVar23 != null || ((!zbbVar23.u || zbbVar23.K) && !zbbVar23.v()));
                    boolean z12 = g11.a;
                    vp8Var.d(3, false);
                    if (!this.O1 && !gfbVar.o()) {
                        z9b O1 = ef7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((zbbVar4 = this.L1) != null && (zbbVar4.g || zbbVar4.J0 != 0))) {
                            z4 = true;
                            vp8Var.setShareEnabled(z4);
                            zbb zbbVar24 = this.L1;
                            s59Var.setImageResource((zbbVar24 == null && zbbVar24.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            ffbVar.setVisibility(0);
                            hwbVar.setVisibility(0);
                            xpaVar.setVisibility(0);
                            xpaVar.setTranslationX(0.0f);
                            zbbVar3 = this.L1;
                            if (zbbVar3 == null) {
                                if (zbbVar3.J0 != 0) {
                                    xpaVar.l(charSequence2, false);
                                } else if (zbbVar3.g) {
                                    jw5Var = null;
                                    xpaVar.l(xd6.M0(2131746073, null), false);
                                    z2 = true;
                                } else if (zbbVar3.u) {
                                    xpaVar.l(xd6.M0(2131746071, null), false);
                                } else if (zbbVar3.n) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    int i7 = i3;
                                    gc0 gc0Var = new gc0(32.0f, i7, xpaVar);
                                    xpaVar.setTranslationX(-hl.M(6.0f));
                                    SpannableString spannableString2 = new SpannableString("a");
                                    spannableString2.setSpan(gc0Var, 0, 1, 33);
                                    if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                        TLRPC.User X1 = ef7.s1(i7).X1(Long.valueOf(this.L1.q.user_id));
                                        gc0Var.e(X1);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append((CharSequence) jfc.r(X1));
                                    } else {
                                        TLRPC.Chat M03 = ef7.s1(i7).M0(Long.valueOf(-ig3.n(this.L1.q)));
                                        gc0Var.b(M03);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                    }
                                    xpaVar.l(spannableStringBuilder, false);
                                } else {
                                    z5 = false;
                                }
                                z2 = true;
                                jw5Var = null;
                            } else {
                                z5 = false;
                            }
                            jw5Var = null;
                            xpaVar.l(xd6.M0(2131746072, null), z5);
                            z2 = true;
                        }
                    }
                    z4 = false;
                    vp8Var.setShareEnabled(z4);
                    zbb zbbVar242 = this.L1;
                    s59Var.setImageResource((zbbVar242 == null && zbbVar242.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    ffbVar.setVisibility(0);
                    hwbVar.setVisibility(0);
                    xpaVar.setVisibility(0);
                    xpaVar.setTranslationX(0.0f);
                    zbbVar3 = this.L1;
                    if (zbbVar3 == null) {
                    }
                    jw5Var = null;
                    xpaVar.l(xd6.M0(2131746072, null), z5);
                    z2 = true;
                } else {
                    if (zbbVar22.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    zbb zbbVar25 = this.L1;
                    if (zbbVar25.K && zbbVar25.a1 != null && (textureView = ffbVar.getTextureView()) != null) {
                        textureView.setDelegate(new feb(this, (byte) 2));
                    }
                    gfbVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            zbb zbbVar232 = this.L1;
            vp8Var.d(4, zbbVar232 != null || ((!zbbVar232.u || zbbVar232.K) && !zbbVar232.v()));
            boolean z122 = g11.a;
            vp8Var.d(3, false);
            if (!this.O1) {
                z9b O12 = ef7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z4 = true;
                vp8Var.setShareEnabled(z4);
                zbb zbbVar2422 = this.L1;
                s59Var.setImageResource((zbbVar2422 == null && zbbVar2422.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                ffbVar.setVisibility(0);
                hwbVar.setVisibility(0);
                xpaVar.setVisibility(0);
                xpaVar.setTranslationX(0.0f);
                zbbVar3 = this.L1;
                if (zbbVar3 == null) {
                }
                jw5Var = null;
                xpaVar.l(xd6.M0(2131746072, null), z5);
                z2 = true;
            }
            z4 = false;
            vp8Var.setShareEnabled(z4);
            zbb zbbVar24222 = this.L1;
            s59Var.setImageResource((zbbVar24222 == null && zbbVar24222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            ffbVar.setVisibility(0);
            hwbVar.setVisibility(0);
            xpaVar.setVisibility(0);
            xpaVar.setTranslationX(0.0f);
            zbbVar3 = this.L1;
            if (zbbVar3 == null) {
            }
            jw5Var = null;
            xpaVar.l(xd6.M0(2131746072, null), z5);
            z2 = true;
        } else {
            jw5Var = null;
            z2 = true;
        }
        if (i == z2) {
            jw5 jw5Var2 = gfbVar.V0;
            if (jw5Var2 != null) {
                jw5Var2.v();
                gfbVar.V0 = jw5Var;
            }
            this.l1.f(z2);
            if (mebVar.N) {
                mebVar.d(false, z2);
            }
        }
        if (i2 == 2 && (zbbVar2 = this.L1) != null) {
            long j = zbbVar2.e0;
            if (j < 0) {
                zbbVar2.e0 = 0L;
                j = 0;
            }
            this.N1 = j;
            long duration = ffbVar.getDuration() < 100 ? this.L1.h0 : ffbVar.getDuration();
            zbb zbbVar26 = this.L1;
            if (zbbVar26.h0 <= 0) {
                zbbVar26.h0 = duration;
            }
            File file = zbbVar26.Z0;
            if (file == null) {
                file = zbbVar26.L;
            }
            String absolutePath = file.getAbsolutePath();
            zbb zbbVar27 = this.L1;
            this.u1.o(false, absolutePath, zbbVar27.h0, zbbVar27.P);
            zbb zbbVar28 = this.L1;
            float f = duration;
            long j2 = (long) (zbbVar28.Z * f);
            long j3 = (long) (zbbVar28.a0 * f);
            hwbVar2.a1 = j2;
            hwbVar2.b1 = j3;
            cwb cwbVar = hwbVar2.h;
            if (cwbVar != null) {
                cwbVar.a(true);
            }
            b8b b8bVar = new b8b(this, (byte) 2);
            hwbVar2.setDelegate(new d39(b8bVar, (byte) 15));
            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
            hwbVar2.setVideoLeft(max);
            hwbVar2.setVideoRight(0.04f + max);
            b8bVar.a(Boolean.TRUE, Float.valueOf(max));
        }
        gc8 gc8Var = this.D1;
        if (gc8Var != null) {
            gc8Var.setAllowTouch(false);
        }
        ni5 ni5Var2 = this.n1;
        if (ni5Var2 != null) {
            ni5Var2.f(true);
        }
        w21.e();
        if (gfbVar != null) {
            mb1 mb1Var = gfbVar.f;
            mb1Var.d();
            mb1Var.k(true);
            gfbVar.e0 = true;
        }
        if (ffbVar != 0) {
            ffbVar.x(8, i2 != 1);
        }
        ueb uebVar = this.w1;
        if (uebVar != null) {
            uebVar.setCoverPreview(i2 != 1);
        }
        ni5 ni5Var3 = this.o1;
        if (ni5Var3 != null) {
            ni5Var3.f(true);
        }
        efbVar.setPreview(i2 == 1 && efbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            dfb dfbVar = this.i0;
            dfbVar.setAlpha(1.0f);
            dfbVar.setTranslationX(0.0f);
            dfbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        zdb zdbVar = this.y2;
        if (zdbVar != null) {
            zdbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        zbb zbbVar = this.L1;
        if (zbbVar != null) {
            if (zbbVar.n) {
                t();
                G();
                r();
            } else if (zbbVar.u) {
                if (zbbVar.K) {
                    this.Y0.t(zbbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        ce9 ce9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new zdb(this, (byte) 8);
            }
        }
        gfb gfbVar = this.d1;
        if (gfbVar != null) {
            gfbVar.f.s();
        }
        i99 i99Var = this.P0;
        if (i99Var != null) {
            i99Var.h();
        }
        byte b = 1;
        wp8 wp8Var = this.p1;
        if (wp8Var != null) {
            z9b O1 = ef7.s1(wp8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(wec.h(O1.a).n);
            wp8Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            wp8Var.c.invalidate();
        }
        ueb uebVar = this.w1;
        if (uebVar != null && (ce9Var = uebVar.E0.d) != null) {
            ce9Var.postRunnable(ce9Var.x);
        }
        ffb ffbVar = this.Y0;
        if (ffbVar != null) {
            ffbVar.x(0, false);
        }
        nr3 nr3Var = ef7.s1(this.c).O1().w;
        if (nr3Var.c || nr3Var.d) {
            return;
        }
        nr3Var.d = true;
        jr3 jr3Var = new jr3(nr3Var, b);
        uh7 a0 = uh7.a0(nr3Var.a);
        a0.a.c(new jc7((Object) a0, z, (Object) jr3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        ueb uebVar;
        bfb bfbVar;
        cfb cfbVar;
        ueb uebVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (uebVar2 = this.w1) != null) {
            uebVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (uebVar = this.w1) != null) {
            uebVar.T0.setLayerType(0, null);
        }
        gc8 gc8Var = this.D1;
        if (gc8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            gc8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            bfb bfbVar2 = this.s1;
            if (bfbVar2 != null) {
                bfbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (bfbVar = this.s1) != null) {
            bfbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            bfb bfbVar3 = this.s1;
            bfbVar3.y = null;
            t33 t33Var = bfbVar3.f;
            t33Var.M = null;
            t33Var.d = null;
            t33Var.K = false;
            bfbVar3.d.setVisibility(8);
            bfbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            cfb cfbVar2 = this.t1;
            if (cfbVar2 != null) {
                cfbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (cfbVar = this.t1) == null) {
            return;
        }
        cfbVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        cfb cfbVar3 = this.t1;
        cfbVar3.b = null;
        t33 t33Var2 = cfbVar3.h;
        t33Var2.M = null;
        t33Var2.d = null;
        t33Var2.K = false;
        cfbVar3.e.setVisibility(8);
        cfbVar3.setVisibility(8);
    }

    public final void R(kfb kfbVar) {
        wx n;
        pfb pfbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ef7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (pfbVar = this.n) != null && pfbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            hl.t3(windowManager, pfbVar, layoutParams);
            windowManager.addView(pfbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = ef7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (kfbVar != null) {
            this.G = kfbVar;
            this.K = kfbVar.a;
            rectF.set(kfbVar.c);
            this.H = kfbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = hl.M(100.0f);
            Point point = hl.q;
            rectF.set(0.0f, M, point.x, hl.M(100.0f) + point.y);
            this.H = hl.M(8.0f);
        }
        ifb ifbVar = this.r;
        ifbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        ifbVar.setTranslationX(0.0f);
        ifbVar.setTranslationY(0.0f);
        ifbVar.b(0.0f);
        ifbVar.setScaleX(1.0f);
        ifbVar.setScaleY(1.0f);
        this.L = 0.0f;
        hl.f2(this.b);
        e(1.0f, true, new zdb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(jfb jfbVar, zbb zbbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ef7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            hl.t3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = zbbVar;
        this.P1 = zbbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (jfbVar != null) {
            this.G = jfbVar;
            this.K = jfbVar.a;
            rectF.set(jfbVar.c);
            this.H = jfbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = hl.M(100.0f);
            Point point = hl.q;
            rectF.set(0.0f, M, point.x, hl.M(100.0f) + point.y);
            this.H = hl.M(8.0f);
        }
        ifb ifbVar = this.r;
        ifbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        ifbVar.setTranslationX(0.0f);
        ifbVar.setTranslationY(0.0f);
        ifbVar.b(0.0f);
        ifbVar.setScaleX(1.0f);
        ifbVar.setScaleY(1.0f);
        this.L = 0.0f;
        hl.f2(this.b);
        zbb zbbVar2 = this.L1;
        if (zbbVar2 != null) {
            this.d1.setText(zbbVar2.C0);
        }
        K(new zdb(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        jw5 jw5Var;
        byte b = 1;
        ffb ffbVar = this.Y0;
        if (ffbVar != null) {
            ffbVar.x(4, true);
        }
        gfb gfbVar = this.d1;
        if (gfbVar != null && (jw5Var = gfbVar.V0) != null) {
            jw5Var.v();
            gfbVar.V0 = null;
        }
        io8 io8Var = new io8((e) new web(this, (byte) 1), 14, false);
        io8Var.setOnDismissListener(new jeb(this, b));
        io8Var.show();
    }

    public final void U(jfb jfbVar, zbb zbbVar) {
        wx n;
        pfb pfbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ef7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (pfbVar = this.n) != null && pfbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            hl.t3(windowManager, pfbVar, layoutParams);
            windowManager.addView(pfbVar, layoutParams);
            g0();
        }
        this.L1 = zbbVar;
        wdb.a(i, zbbVar);
        zbb zbbVar2 = this.L1;
        int i2 = (zbbVar2 == null || !zbbVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = zbbVar2 != null && zbbVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = ef7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (jfbVar != null) {
            this.G = jfbVar;
            this.K = jfbVar.a;
            rectF.set(jfbVar.c);
            this.H = jfbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = hl.M(100.0f);
            Point point = hl.q;
            rectF.set(0.0f, M, point.x, hl.M(100.0f) + point.y);
            this.H = hl.M(8.0f);
        }
        ifb ifbVar = this.r;
        ifbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        ifbVar.setTranslationX(0.0f);
        ifbVar.setTranslationY(0.0f);
        ifbVar.b(0.0f);
        ifbVar.setScaleX(1.0f);
        ifbVar.setScaleY(1.0f);
        this.L = 0.0f;
        hl.f2(this.b);
        zbb zbbVar3 = this.L1;
        if (zbbVar3 != null) {
            this.d1.setText(zbbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new zdb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        ee9 ee9Var = this.x1;
        if (ee9Var != null) {
            ee9Var.bringToFront();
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
        h9c h9cVar = this.q1;
        if (h9cVar != null) {
            h9cVar.bringToFront();
        }
        gc8 gc8Var = this.D1;
        if (gc8Var != null) {
            gc8Var.bringToFront();
        }
        yb8 yb8Var = this.F1;
        if (yb8Var != null) {
            yb8Var.bringToFront();
        }
        ac8 ac8Var = this.G1;
        if (ac8Var != null) {
            ac8Var.bringToFront();
        }
        wp8 wp8Var = this.p1;
        if (wp8Var != null) {
            wp8Var.bringToFront();
        }
        zb1 zb1Var = this.r1;
        if (zb1Var != null) {
            zb1Var.bringToFront();
        }
    }

    public final void W(zbb zbbVar, boolean z) {
        zbb zbbVar2;
        boolean z2;
        if (zbbVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? zbbVar.O0 : zbbVar.N0;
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
        hl.m0 = true;
        view.draw(canvas);
        hl.m0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        jic textureView = this.Y0.getTextureView();
        if (zbbVar.K && !zbbVar.u && textureView != null) {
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
        File file2 = zbbVar.Q0;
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
                ed4.g(e, true);
            }
        }
        File file3 = zbbVar.P0;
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
                ed4.g(e2, true);
            }
        }
        ueb uebVar = this.w1;
        if (uebVar != null && uebVar.H0 != null) {
            canvas.save();
            canvas.scale(f, f);
            ueb uebVar2 = this.w1;
            uebVar2.y0 = true;
            c08 c08Var = uebVar2.H0;
            c08Var.a = true;
            c08Var.draw(canvas);
            ueb uebVar3 = this.w1;
            uebVar3.H0.a = false;
            uebVar3.y0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = zbb.w(this.c, "jpg");
        if (z) {
            zbbVar2 = zbbVar;
            z2 = z;
            Utilities.g.c(new fd7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) zbbVar2, (byte) 22));
        } else {
            zbbVar2 = zbbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                ed4.g(e3, true);
            }
        }
        if (!z2) {
            zbbVar2.N0 = w;
        }
        zbbVar2.b1 = createScaledBitmap;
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
        wx n;
        ?? r16;
        udb udbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (udbVar != null) {
            udbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        yw0 yw0Var = yw0.E;
        if (z) {
            sq3 sq3Var = this.f1;
            sq3Var.getClass();
            sq3Var.c(xd6.N0("VideoConvertFail"));
            yw0Var.a();
            up8 up8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            hl.B3(i, up8Var, null);
            return;
        }
        gfb gfbVar = this.d1;
        if (gfbVar != null && gfbVar.o()) {
            yw0Var.a();
            in inVar = gfbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            hl.B3(i2, inVar, null);
            gfbVar.e();
            return;
        }
        zbb zbbVar = this.L1;
        int i3 = this.c;
        byte b = 0;
        if ((zbbVar == null || (!zbbVar.g && zbbVar.J0 == 0)) && (n = ef7.s1(i3).e0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = ef7.s1(i3).l5();
        j63 j63Var = this.a;
        boolean z2 = true;
        if (gfbVar != null && !this.L1.D0) {
            CharSequence text = gfbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((qqb[]) spannable.getSpans(0, text.length(), qqb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new e31(this.n, j63Var).Q(R.raw.voip_invite, 36, hl.O2(xd6.M0(2131744227, null), xrb.Xc, 0, new keb(this, (byte) 1), j63Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    hl.B3(i4, gfbVar, null);
                    return;
                }
            }
        }
        zbb zbbVar2 = this.L1;
        if (zbbVar2.g || zbbVar2.J0 != 0) {
            zbbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            zbbVar2.v0 = ef7.s1(i3).j1(this.O);
        }
        ffb ffbVar = this.Y0;
        ffbVar.x(3, true);
        udb udbVar2 = new udb(this.b, this.L1.I0, j63Var);
        udbVar2.S0(this.L1.E0);
        udbVar2.R0(this.L1.v0);
        udbVar2.z1 = this.N;
        udbVar2.O1 = new aeb(this, (byte) 15);
        udbVar2.F0(!this.B0.i());
        ArrayList arrayList = this.J1;
        udbVar2.O0(arrayList == null ? this.L1.r() : arrayList.size());
        udbVar2.M0(false);
        CharSequence text2 = gfbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (hcc hccVar : (hcc[]) ((Spanned) text2).getSpans(0, text2.length(), hcc.class)) {
                if (hccVar != null) {
                    try {
                        TLRPC.User X1 = ef7.s1(i3).X1(Long.valueOf(Long.parseLong(hccVar.getURL())));
                        if (X1 != null && !jfc.D(X1) && jfc.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(jfc.p(X1));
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
                        TLObject c2 = ef7.s1(i3).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !jfc.D(user) && user.id != 777000 && !jfc.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject c22 = ef7.s1(i3).c2(charSequence2);
                r16 = z4;
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    r16 = z4;
                    if (!user2.bot) {
                        r16 = z4;
                        if (!jfc.D(user2)) {
                            r16 = z4;
                            if (user2.id != 777000) {
                                r16 = z4;
                                if (!jfc.B(user2)) {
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
        udbVar2.M1 = arrayList2;
        udbVar2.Q1 = new aeb(this, (byte) 16);
        udbVar2.R1 = new aeb(this, (byte) 17);
        udbVar2.N1 = new feb(this, (byte) 11);
        this.r0 = udbVar2;
        zbb zbbVar3 = this.L1;
        if (zbbVar3.K) {
            if (ffbVar != null && !zbbVar3.f0 && this.g0 != 2) {
                zbbVar3.e0 = ffbVar.getCurrentPosition();
                aeb aebVar = new aeb(this, (byte) 18);
                ee9 ee9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = ffbVar;
                viewArr[r16] = ee9Var;
                viewArr[2] = view;
                ffbVar.g(aebVar, viewArr);
            }
            udb udbVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            zdb zdbVar = new zdb(this, (byte) 27);
            if (bitmap != null) {
                udbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            udbVar3.V1 = bitmapDrawable;
            udbVar3.W1 = zdbVar;
            kr1 kr1Var = udbVar3.l1;
            if (kr1Var != null) {
                for (View view2 : kr1Var.getViewPages()) {
                    if (view2 instanceof pdb) {
                        pdb pdbVar = (pdb) view2;
                        pdbVar.h(false);
                        pdbVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new jeb(this, b));
        this.r0.show();
    }

    public final void Y(lfb lfbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (lfbVar != null) {
            this.G = lfbVar;
            this.K = lfbVar.a;
            rectF.set(lfbVar.c);
            this.H = lfbVar.b;
        } else {
            this.G = null;
            this.K = false;
            float M = hl.M(100.0f);
            Point point = hl.q;
            rectF.set(0.0f, M, point.x, hl.M(100.0f) + point.y);
            this.H = hl.M(8.0f);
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, lq7.w1);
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
                    jn2 jn2Var = new jn2(new ColorDrawable(-14540254), mutate);
                    int M = hl.M(64.0f);
                    int M2 = hl.M(64.0f);
                    jn2Var.e = M;
                    jn2Var.f = M2;
                    this.B0.setCameraThumb(jn2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = xrb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, xrb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder T2 = hl.T2(xd6.M0(2131747027, null));
                        id idVar = alertDialog$Builder.a;
                        idVar.U = T2;
                        alertDialog$Builder.j(xd6.M0(2131747019, null), new feb(this, (byte) 5));
                        alertDialog$Builder.g(xd6.M0(2131751729, null), null);
                        idVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, lq7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new zdb(this, b));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = rv4.a().c;
        leb lebVar = this.A2;
        if (!arrayList.contains(lebVar)) {
            arrayList.add(lebVar);
        }
        int i = this.c;
        lq7.f(i).a(this, lq7.B5);
        lq7.f(i).a(this, lq7.c3);
    }

    public final void b0(Runnable runnable) {
        veb vebVar = this.C0;
        if (vebVar == null || vebVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.c(new lwa((Object) this, (Object) this.C0.getTextureView().getBitmap(), runnable, (byte) 22));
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
        ifb ifbVar = this.r;
        float f = ifbVar.a;
        float f2 = ifbVar.b;
        ifbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new jy1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(v43.h);
        this.k2.addListener(new seb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new teb(this, (byte) 1)).setListener(new qw((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(v43.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        ir3 ir3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            jv4 jv4Var = this.N0;
            byte b = 0;
            if (jv4Var == null) {
                if (z) {
                    s(false);
                }
                jv4Var = this.N0;
                if (jv4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (jv4Var.V) {
                this.r2 = new beb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            pta ptaVar = this.p2;
            if (ptaVar != null) {
                ptaVar.d();
                this.p2 = null;
            }
            jv4 jv4Var2 = this.N0;
            if (jv4Var2 == null) {
                if (z) {
                    s(false);
                }
                jv4Var2 = this.N0;
                if (jv4Var2 == null) {
                    return;
                }
            }
            jv4Var2.L = false;
            if (z && (ir3Var = this.O0) != null) {
                ir3Var.a(false);
            }
            ifb ifbVar = this.r;
            if (ifbVar != null) {
                ifbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            pfb pfbVar = this.n;
            float height = z ? 0.0f : (pfbVar.getHeight() - this.N0.h()) + (hl.n * 2.5f);
            pfbVar.getHeight();
            jv4 jv4Var3 = this.N0;
            jv4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                pta ptaVar2 = new pta(jv4Var3, pta.p, height);
                this.p2 = ptaVar2;
                ptaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new k22(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new geb(this, b));
                this.o2.addListener(new seb(this, b2));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(v43.h);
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
            ed4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // hq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wx n;
        if (i == lq7.B5) {
            i99 i99Var = this.P0;
            if (i99Var == null || this.W1) {
                return;
            }
            i99Var.h();
            return;
        }
        if (i == lq7.c3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = ef7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
                    zbb zbbVar = this.L1;
                    if (zbbVar == null || zbbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                z9b O1 = ef7.s1(i3).O1();
                int A = A();
                wx n2 = O1.n();
                if (n2 != null) {
                    if (n2.a(O1.a, A)) {
                        zbb zbbVar2 = this.L1;
                        if (zbbVar2 != null) {
                            if (!zbbVar2.g) {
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
        ifb ifbVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            ifbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        lq7.e().k(lq7.j1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new geb(this, b));
        this.F.addListener(new pl4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(v43.h);
        } else if (f > 0.0f || ifbVar.a < hl.M(20.0f)) {
            this.F.setDuration(300L);
            this.F.setInterpolator(new i94());
        } else if (f >= 0.0f || !this.P) {
            this.F.setDuration(400L);
            this.F.setInterpolator(v43.h);
        } else {
            this.F.setDuration(200L);
            this.F.setInterpolator(v43.h);
            this.P = false;
        }
        this.F.start();
    }

    public final void e0(String str) {
        int i;
        lxb lxbVar = this.F0;
        lxbVar.clearAnimation();
        veb vebVar = this.C0;
        if ((vebVar != null && vebVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(lxbVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                lxbVar.setContentDescription(xd6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            lxbVar.setContentDescription(xd6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                lxbVar.setContentDescription(xd6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            lxbVar.setContentDescription(xd6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (lxbVar.n != i) {
            lxbVar.n = i;
            ValueAnimator valueAnimator = lxbVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                lxbVar.r = null;
            }
            lxbVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(lxbVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        ol2 ol2Var;
        if (z) {
            ni5 ni5Var = this.m1;
            if (ni5Var != null) {
                ni5Var.f(true);
            }
            ni5 ni5Var2 = this.n1;
            if (ni5Var2 != null) {
                ni5Var2.f(true);
            }
            ni5 ni5Var3 = this.l1;
            if (ni5Var3 != null) {
                ni5Var3.f(true);
            }
            ni5 ni5Var4 = this.X0;
            if (ni5Var4 != null) {
                ni5Var4.f(true);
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
        if (z && (ol2Var = this.J0) != null && ol2Var.e) {
            ol2Var.a(false, z2);
        }
        m0(z2);
        neb nebVar = this.R0;
        ji5 ji5Var = this.V0;
        ji5 ji5Var2 = this.U0;
        if (!z2) {
            ji5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            ji5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : hl.M(16.0f));
            ji5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            ji5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : hl.M(16.0f));
            nebVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            nebVar.setTranslationY((z || this.g0 != 0 || H()) ? hl.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ji5Var2, (Property<ji5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(ji5Var2, (Property<ji5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : hl.M(16.0f)), ObjectAnimator.ofFloat(ji5Var, (Property<ji5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(ji5Var, (Property<ji5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : hl.M(16.0f)), ObjectAnimator.ofFloat(nebVar, (Property<neb, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(nebVar, (Property<neb, Float>) property2, (z || this.g0 != 0 || H()) ? hl.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(v43.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        p59 p59Var = this.g1;
        if (p59Var == null) {
            p59 p59Var2 = new p59(R.raw.media_mute_unmute, hl.M(28.0f), hl.M(28.0f), true, null);
            this.g1 = p59Var2;
            p59Var2.G *= 1.5f;
            p59Var = p59Var2;
        }
        this.h1.setAnimation(p59Var);
        p59 p59Var3 = this.g1;
        if (!z2) {
            p59Var3.I(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (p59Var3.b0 > 20) {
                p59Var3.I(0, false, false);
            }
            this.g1.K(20);
            this.g1.start();
            return;
        }
        int i = p59Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        p59Var3.K(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        zbb zbbVar;
        Runnable runnable2;
        ffb ffbVar;
        hc8 hc8Var = this.C1;
        if (hc8Var == null || (zbbVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        zbbVar.j |= hc8Var.a();
        zbb zbbVar2 = this.L1;
        hc8 hc8Var2 = this.C1;
        File file = zbbVar2.Z0;
        if (file != null) {
            file.delete();
            zbbVar2.Z0 = null;
        }
        wq6 savedFilterState = hc8Var2.getSavedFilterState();
        zbbVar2.a1 = savedFilterState;
        if (zbbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = hc8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = zbbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, zbbVar2.k0 / 2.0f, zbbVar2.l0 / 2.0f);
                    matrix.postRotate(-zbbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    zbbVar2.n0.preScale(zbbVar2.k0 / createBitmap.getWidth(), zbbVar2.l0 / createBitmap.getHeight());
                    zbbVar2.k0 = createBitmap.getWidth();
                    zbbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = zbbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        zbbVar2.Z0.delete();
                    }
                    String k = zbb.k(zbbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    zbbVar2.Z0 = zbb.w(zbbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(zbbVar2.Z0));
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.c(new vd7((Object) zbbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            zbb zbbVar3 = this.L1;
            if (zbbVar3.K || (ffbVar = this.Y0) == null) {
                return;
            }
            ffbVar.set(zbbVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new uo(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 == null || this.E1 == null) {
            return;
        }
        dfb dfbVar = this.i0;
        if (dfbVar.getMeasuredWidth() <= 0 || dfbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, dfbVar.getMeasuredWidth() / 2.0f, dfbVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(dfbVar.getMeasuredWidth() / dfbVar.getMeasuredHeight(), dfbVar.getMeasuredHeight() / dfbVar.getMeasuredWidth(), dfbVar.getMeasuredWidth() / 2.0f, dfbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / dfbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / dfbVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(dfbVar.getMeasuredWidth() / this.L1.i0, dfbVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(wx wxVar, boolean z) {
        if (this.B2) {
            return;
        }
        xeb xebVar = new xeb(wxVar.b(), this.c, null, this.b, new web(this, (byte) 0));
        xebVar.S1 = A();
        xebVar.setOnDismissListener(new ow1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        xebVar.show();
    }

    public final void i() {
        z88 z88Var;
        if (this.K) {
            dfb dfbVar = this.i0;
            float left = dfbVar.getLeft();
            float top = dfbVar.getTop();
            float measuredWidth = dfbVar.getMeasuredWidth();
            float measuredHeight = dfbVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            ifb ifbVar = this.r;
            rectF.offset(ifbVar.getX(), ifbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            hl.W1(f, rectF2, rectF, rectF3);
            dfbVar.setAlpha(this.J);
            dfbVar.setTranslationX((rectF3.left - dfbVar.getLeft()) - ifbVar.getX());
            dfbVar.setTranslationY((rectF3.top - dfbVar.getTop()) - ifbVar.getY());
            lfb lfbVar = this.G;
            if (lfbVar != null && (z88Var = lfbVar.f) != null) {
                z88Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            dfbVar.setScaleX(rectF3.width() / dfbVar.getMeasuredWidth());
            dfbVar.setScaleY(rectF3.height() / dfbVar.getMeasuredHeight());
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
            qkc qkcVar = this.K0;
            if (z2) {
                qkcVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(v43.h).withEndAction(new beb(this, z, (byte) 2)).start();
                return;
            }
            qkcVar.clearAnimation();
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
        zbb zbbVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (zbbVar = this.L1) == null) {
            return;
        }
        zbbVar.f();
        this.L1.j |= this.w1.r0();
        zbb zbbVar2 = this.L1;
        ArrayList arrayList = zbbVar2.T0;
        if (arrayList == null) {
            zbbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        ueb uebVar = this.w1;
        zbb zbbVar3 = this.L1;
        uebVar.q0(zbbVar3.T0, false, false, false, false, zbbVar3);
        zbb zbbVar4 = this.L1;
        if (!zbbVar4.K) {
            zbbVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        zbb zbbVar5 = this.L1;
        boolean z = zbbVar5.K;
        boolean D = zbbVar5.D();
        this.L1.T0 = new ArrayList();
        ueb uebVar2 = this.w1;
        zbb zbbVar6 = this.L1;
        Bitmap q0 = uebVar2.q0(zbbVar6.T0, true, false, false, !z, zbbVar6);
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
        zbb zbbVar7 = this.L1;
        zbbVar7.P0 = null;
        zbbVar7.R0 = null;
        zbbVar7.Q0 = null;
        int i = this.c;
        zc4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        zbb zbbVar8 = this.L1;
        zbbVar7.P0 = zc4.K(lp5.V(q0, compressFormat, zbbVar8.i0, zbbVar8.j0, 87), null, true, true);
        if (q0 != null && !q0.isRecycled()) {
            q0.recycle();
        }
        zbb zbbVar9 = this.L1;
        if (zbbVar9.u) {
            File file4 = zbbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                zbbVar9 = this.L1;
                zbbVar9.Y0 = null;
            }
            long j = zbbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = zbbVar9.x0;
                if (drawable == null) {
                    drawable = zp8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = zbb.w(i, "webp");
                    zbb zbbVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(zbbVar10.i0, zbbVar10.j0, Bitmap.Config.ARGB_8888);
                    zbb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            ed4.g(e2, true);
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
        zbb zbbVar11 = this.L1;
        if (zbbVar11.u) {
            File file5 = zbbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    ed4.g(e3, true);
                }
                zbbVar11 = this.L1;
                zbbVar11.X0 = null;
            }
            if (zbbVar11.u && zbbVar11.K) {
                int i2 = zbbVar11.k0;
                int i3 = zbbVar11.l0;
                k67 p0 = this.w1.p0();
                if (p0 != null) {
                    d67 d67Var = p0.t0;
                    if (d67Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((d67Var.getChildAt(0) instanceof fc2) && (photoImage = ((fc2) d67Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                    RectF rectF = hl.P;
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
                                        this.L1.X0 = zbb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        ed4.g(e4, true);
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
            ueb uebVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            zbb zbbVar12 = this.L1;
            int i8 = zbbVar12.i0;
            Bitmap q02 = uebVar3.q0(arrayList2, false, true, false, false, zbbVar12);
            zbb zbbVar13 = this.L1;
            zc4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            zbb zbbVar14 = this.L1;
            zbbVar13.R0 = zc4.K(lp5.V(q02, compressFormat2, zbbVar14.i0, zbbVar14.j0, 87), null, true, true);
            if (q02 != null && !q02.isRecycled()) {
                q02.recycle();
            }
        }
        if (this.w1.E0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            zbb zbbVar15 = this.L1;
            zc4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            zbb zbbVar16 = this.L1;
            zbbVar15.Q0 = zc4.K(lp5.V(blurBitmap, compressFormat3, zbbVar16.i0, zbbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        g8d g8dVar = this.W0;
        if (g8dVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                hl.r(runnable);
            }
            zdb zdbVar = new zdb(this, (byte) 29);
            this.f2 = zdbVar;
            hl.e3(zdbVar, 2000L);
            return;
        }
        if (g8dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            g8dVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                g8dVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(g8dVar, (Property<g8d, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new a5a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                keb kebVar = new keb(this, (byte) 0);
                this.f2 = kebVar;
                hl.e3(kebVar, 2000L);
            }
        }
    }

    public final void k() {
        zbb zbbVar;
        if (this.w1 == null || (zbbVar = this.L1) == null || !zbbVar.u) {
            return;
        }
        File file = zbbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                ed4.g(e, true);
            }
            zbbVar = this.L1;
            zbbVar.W0 = null;
        }
        zbbVar.W0 = zbb.w(this.c, "webp");
        ueb uebVar = this.w1;
        zbb zbbVar2 = this.L1;
        Bitmap q0 = uebVar.q0(zbbVar2.T0, false, false, true, this.P1 != 1, zbbVar2);
        try {
            try {
                q0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (q0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                ed4.g(e3, true);
            }
            this.L1.W0 = null;
            if (q0 == null || q0.isRecycled()) {
                return;
            }
        }
        q0.recycle();
    }

    public final void k0() {
        udb udbVar = this.r0;
        if (udbVar != null) {
            udbVar.dismiss();
            this.r0 = null;
        }
        udb udbVar2 = new udb(this.b, 86400, this.a);
        udbVar2.Q0();
        udbVar2.S0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? ef7.s1(this.c).j1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        udbVar2.R0(inputPeer);
        udbVar2.z1 = this.N;
        udbVar2.O1 = new aeb(this, (byte) 19);
        udbVar2.F0(false);
        udbVar2.O0(1);
        udbVar2.M0(false);
        udbVar2.Q1 = new aeb(this, (byte) 20);
        udbVar2.N1 = new feb(this, (byte) 12);
        this.r0 = udbVar2;
        udbVar2.show();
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
        bfb bfbVar;
        float f2;
        int i2;
        cfb cfbVar;
        int i3;
        float f3;
        zbb zbbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        ac8 ac8Var;
        yb8 yb8Var;
        ImageView imageView2;
        int i6;
        zbb zbbVar2;
        ueb uebVar;
        ueb uebVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        gfb gfbVar = this.d1;
        if (i != -1 && gfbVar != null && gfbVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        xpa xpaVar = this.q0;
        hwb hwbVar = this.a1;
        sq3 sq3Var = this.f1;
        ql4 ql4Var = this.o0;
        b81 b81Var = this.k1;
        s59 s59Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                ql4Var.setVisibility(0);
                gfbVar.setVisibility(0);
                ueb uebVar3 = this.w1;
                if (uebVar3 != null) {
                    uebVar3.C0(null, true);
                }
                sq3Var.setVisibility(0);
                zbb zbbVar3 = this.L1;
                if (zbbVar3 == null || !zbbVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                xpaVar.setVisibility(0);
                if (this.P1 == 1) {
                    s59Var.setVisibility(0);
                    b81Var.setVisibility(0);
                } else {
                    zbb zbbVar4 = this.L1;
                    if (zbbVar4 != null && !TextUtils.isEmpty(zbbVar4.y)) {
                        s59Var.setVisibility(8);
                        b81Var.setVisibility(0);
                    }
                }
                hwbVar.setVisibility(0);
            }
            if (i == 0 && (uebVar2 = this.w1) != null) {
                uebVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (uebVar = this.w1) != null) {
                uebVar.T0.setLayerType(2, null);
            }
            ueb uebVar4 = this.w1;
            if (uebVar4 != null) {
                uebVar4.E1.b(i != 0);
            }
            gfbVar.M.b(i != -1);
            w21.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            gc8 gc8Var = this.D1;
            if (gc8Var != null) {
                gc8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            pfb pfbVar = this.n;
            ffb ffbVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    bfb bfbVar2 = new bfb(this, activity, ffbVar);
                    this.s1 = bfbVar2;
                    pfbVar.addView(bfbVar2.d);
                    pfbVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                zbb zbbVar5 = this.L1;
                if (zbbVar5 != null) {
                    this.s1.setEntry(zbbVar5);
                }
            } else if (i7 == 3) {
                ffbVar.a();
                bfb bfbVar3 = this.s1;
                if (bfbVar3 != null) {
                    bfbVar3.a.setCropEditorDrawing(bfbVar3);
                    bfbVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    cfb cfbVar2 = new cfb(this, activity, ffbVar);
                    this.t1 = cfbVar2;
                    pfbVar.addView(cfbVar2.e);
                    pfbVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                ffbVar.a();
                cfb cfbVar3 = this.t1;
                if (cfbVar3 != null) {
                    cfbVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        hc8 hc8Var = this.C1;
        boolean z4 = hc8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            hc8 hc8Var2 = this.C1;
            this.w2 = hc8Var2;
            FrameLayout toolsView = hc8Var2 != null ? hc8Var2.getToolsView() : null;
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
            if (i7 == 1 && hc8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(hc8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, hl.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(ql4Var, (Property<ql4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.w1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -hl.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property2, hl.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -hl.M(32.0f), f));
                } else if (i7 == 0 && this.w1 != null) {
                    this.w2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(ql4Var, (Property<ql4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -hl.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, hl.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -hl.M(32.0f)));
                }
                bfbVar = this.s1;
                if (bfbVar == null) {
                    e43 e43Var = bfbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(e43Var, (Property<e43, Float>) property5, 0.0f, 1.0f));
                        e43 e43Var2 = this.s1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(e43Var2, (Property<e43, Float>) property6, hl.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property6, hl.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new geb(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(e43Var, (Property<e43, Float>) property7, 1.0f, 0.0f));
                            e43 e43Var3 = this.s1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(e43Var3, (Property<e43, Float>) property8, f, hl.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property8, f, hl.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.s1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new geb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                cfbVar = this.t1;
                if (cfbVar != null) {
                    e43 e43Var4 = cfbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(e43Var4, (Property<e43, Float>) property9, fArr));
                        e43 e43Var5 = this.t1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = hl.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(e43Var5, (Property<e43, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.t1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = hl.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.t1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new geb(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(e43Var4, (Property<e43, Float>) property11, fArr6));
                        e43 e43Var6 = this.t1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = hl.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(e43Var6, (Property<e43, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.t1.r;
                        float M2 = hl.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.t1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new geb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(s59Var, (Property<s59, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((zbbVar = this.L1) == null || TextUtils.isEmpty(zbbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(sq3Var, (Property<sq3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (zbbVar2 = this.L1) != null && zbbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(xpaVar, (Property<xpa, Float>) property13, fArr12));
                        dfb dfbVar = this.i0;
                        if (i == i4) {
                            dfbVar.setPivotY(dfbVar.getMeasuredHeight() * 0.2f);
                            i5 = hl.M(164.0f);
                        } else if (i == 0) {
                            dfbVar.setPivotY(dfbVar.getMeasuredHeight() * 0.6f);
                            i5 = hl.M(40.0f);
                        } else if (i == 2) {
                            dfbVar.setPivotY(f);
                            i5 = hwbVar.getContentHeight() + hl.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (dfbVar.getHeight() - ((int) dfbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(dfbVar, (Property<dfb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(dfbVar, (Property<dfb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(dfbVar, (Property<dfb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        ac8Var = this.G1;
                        if (ac8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(ac8Var, (Property<ac8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        yb8Var = this.F1;
                        if (yb8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(yb8Var, (Property<yb8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(gfbVar, (Property<gfb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        ecb ecbVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(ecbVar, (Property<ecb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(ecbVar, (Property<ecb, Float>) property14, (i != -1 || i == 2) ? f5 : hl.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? hl.M(68.0f) : hl.M(64.0f) + (-(hl.M(12.0f) + gfbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - hl.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(s59Var, (Property<s59, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(sq3Var, (Property<sq3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new teb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (hwbVar != null) {
                            zbb zbbVar6 = this.L1;
                            boolean z5 = (zbbVar6 == null || !zbbVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (hwbVar.k0 != z5 || !z2) {
                                hwbVar.k0 = z5;
                                if (!z2) {
                                    hwbVar.j0.f(z5, true);
                                }
                                hwbVar.invalidate();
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
                        this.s2.setInterpolator(v43.h);
                        this.s2.addListener(new mw0(this, i7, i, (byte) 4));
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
                arrayList.add(ObjectAnimator.ofFloat(s59Var, (Property<s59, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((zbbVar = this.L1) == null || TextUtils.isEmpty(zbbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(sq3Var, (Property<sq3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(xpaVar, (Property<xpa, Float>) property13, fArr122));
                dfb dfbVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(dfbVar2, (Property<dfb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(dfbVar2, (Property<dfb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                ac8Var = this.G1;
                if (ac8Var != null) {
                }
                yb8Var = this.F1;
                if (yb8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(gfbVar, (Property<gfb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                ecb ecbVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(ecbVar2, (Property<ecb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(ecbVar2, (Property<ecb, Float>) property142, (i != -1 || i == 2) ? f5 : hl.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? hl.M(68.0f) : hl.M(64.0f) + (-(hl.M(12.0f) + gfbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - hl.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(s59Var, (Property<s59, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(sq3Var, (Property<sq3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (hwbVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        bfbVar = this.s1;
        if (bfbVar == null) {
        }
        cfbVar = this.t1;
        if (cfbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(s59Var, (Property<s59, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((zbbVar = this.L1) == null || TextUtils.isEmpty(zbbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(sq3Var, (Property<sq3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(xpaVar, (Property<xpa, Float>) property132, fArr1222));
        dfb dfbVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(dfbVar22, (Property<dfb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(dfbVar22, (Property<dfb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        ac8Var = this.G1;
        if (ac8Var != null) {
        }
        yb8Var = this.F1;
        if (yb8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(gfbVar, (Property<gfb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        ecb ecbVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(ecbVar22, (Property<ecb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(ecbVar22, (Property<ecb, Float>) property1422, (i != -1 || i == 2) ? f5 : hl.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? hl.M(68.0f) : hl.M(64.0f) + (-(hl.M(12.0f) + gfbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - hl.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(s59Var, (Property<s59, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(sq3Var, (Property<sq3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (hwbVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        j46 j46Var = this.E;
        if (j46Var != null) {
            j46Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        veb vebVar;
        byte b = this.g0;
        ol2 ol2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !ol2Var.e && !H(), z);
        efb efbVar = this.B0;
        boolean i = efbVar.i();
        pl2 pl2Var = this.H0;
        pl2Var.setSelected(i);
        c0(this.o0, ol2Var == null || !ol2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || ol2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (vebVar = this.C0) == null || !vebVar.a || ol2Var.e || efbVar.i()) ? false : true, z);
        c0(pl2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || ol2Var.e) ? false : true, z);
        c0(this.I0, ol2Var.e, z);
        this.P0.e(z, efbVar.i() ? efbVar.getFilledProgress() : 0.0f);
        boolean z3 = ol2Var.e;
        ni5 ni5Var = this.o1;
        if (z3) {
            ni5Var.w();
        } else {
            ni5Var.f(true);
        }
        f(this.b2, z);
        hl.Q3(this.T0, this.P1 == -1 && this.g0 == 0, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z2 = true;
        }
        hl.Q3(this.S0, z2, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = ef7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = ef7.e1().getFloat("frontflash_warmth", 0.9f);
            sl4 sl4Var = this.s;
            sl4Var.o = f;
            sl4Var.n = sl4.f(f);
            sl4Var.g();
            sl4Var.p = ef7.e1().getFloat("frontflash_intensity", 1.0f);
            sl4Var.i();
        }
    }

    public final void n0() {
        lxb lxbVar = this.I0;
        lxbVar.setTranslationX(-0.0f);
        float alpha = (lxbVar.getAlpha() * hl.M(46.0f)) + 0.0f;
        mxb mxbVar = this.G0;
        mxbVar.setTranslationX(-alpha);
        float alpha2 = (mxbVar.getAlpha() * hl.M(46.0f)) + alpha;
        pl2 pl2Var = this.H0;
        pl2Var.setTranslationX(-alpha2);
        float alpha3 = (pl2Var.getAlpha() * hl.M(46.0f)) + alpha2;
        lxb lxbVar2 = this.F0;
        lxbVar2.setTranslationX(-alpha3);
        float alpha4 = (lxbVar2.getAlpha() * hl.M(46.0f)) + alpha3;
        ql4 ql4Var = this.o0;
        ql4Var.setTranslationX(0.0f);
        hw hwVar = this.J0.a;
        hwVar.setPadding((int) ((ql4Var.getAlpha() * hl.M(46.0f)) + 0.0f + hl.M(8.0f)), 0, (int) (alpha4 + hl.M(8.0f)), 0);
        hwVar.invalidate();
    }

    public final void o() {
        veb vebVar = this.C0;
        if (vebVar == null || vebVar.getTextureView() == null) {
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
                f += hl.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.d2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        p59 p59Var = this.i1;
        if (p59Var != null) {
            int[] iArr = p59Var.e;
            zbb zbbVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (zbbVar == null || !zbbVar.y0) ? 0 : iArr[0] - 1;
                p59Var.I(i2, false, true);
                this.i1.K(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (zbbVar != null && zbbVar.y0) {
                i = iArr[0];
            }
            p59Var.K(i);
            p59 p59Var2 = this.i1;
            if (p59Var2 != null) {
                p59Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            udb udbVar = this.r0;
            if (udbVar != null) {
                udbVar.dismiss();
                this.r0 = null;
            }
            zbb zbbVar = this.L1;
            long j = 0;
            byte b = 0;
            if (zbbVar != null && !zbbVar.h) {
                if ((this.w && zbbVar.g) || zbbVar.b != 0) {
                    zbbVar.j = false;
                }
                zbbVar.i(false);
            }
            this.L1 = null;
            kgc kgcVar = this.S;
            ffb ffbVar = this.Y0;
            if (kgcVar == null || ffbVar == null) {
                if (ffbVar != null && !z) {
                    ffbVar.set(null);
                }
                e(0.0f, z, new zdb(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                rv4.a().c(this.A2);
                int i = this.c;
                lq7.f(i).n(this, lq7.B5);
                lq7.f(i).n(this, lq7.c3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            jjc jjcVar = ffbVar.E;
            if (jjcVar != null) {
                jjcVar.f0();
                ffbVar.E.l0();
                ffbVar.E = null;
            }
            jjc jjcVar2 = ffbVar.y;
            if (jjcVar2 != null) {
                j = jjcVar2.S();
                ffbVar.y.f0();
                ffbVar.y.l0();
                ffbVar.y = null;
            }
            jjc jjcVar3 = ffbVar.e;
            if (jjcVar3 != null) {
                j = jjcVar3.S();
                ffbVar.e.f0();
                ffbVar.e.l0();
                ffbVar.e = null;
            }
            kgcVar.a(Long.valueOf(j), new beb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        zdb zdbVar = new zdb(this, (byte) 3);
        ueb uebVar = this.w1;
        zbb zbbVar = this.L1;
        if (uebVar == null || zbbVar == null) {
            zdbVar.run();
            return;
        }
        zbbVar.f();
        boolean r0 = uebVar.r0();
        boolean z = uebVar.E0.getPainting().E;
        Utilities.g.c(new t9a(this, uebVar, zbbVar.i0, zbbVar.j0, zbbVar, z, r0, zdbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new veb(this, activity, ef7.e1().getBoolean("stories_camera", false));
        i99 i99Var = this.P0;
        if (i99Var != null) {
            i99Var.h0 = 0.0f;
            i99Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new feb(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : hl.M(46.0f));
        this.B0.setCameraView(this.C0);
        if (ef7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            ef7.e1().edit().putInt("storyhint2", ef7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!os3.g0(this.C0.getContext()) || !ef7.e1().getBoolean("dualcam", os3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && ef7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        jc1 jc1Var = this.D0;
        if (jc1Var == null) {
            jc1Var = new jc1(activity, new aeb(this, (byte) 4));
            this.D0 = jc1Var;
        }
        jc1Var.a(this.C0);
        ux9 ux9Var = this.E0;
        if (ux9Var != null) {
            efb efbVar = this.B0;
            Object blurRenderNode = efbVar.getBlurRenderNode();
            ux9Var.G = efbVar;
            ux9Var.H = blurRenderNode;
            ux9Var.invalidate();
        }
    }

    public final boolean q0() {
        veb vebVar;
        if ((!this.Q1 && !this.R1) || (vebVar = this.C0) == null || !vebVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        zbb zbbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (zbbVar = this.L1) == null) {
            return;
        }
        boolean z = zbbVar.K;
        byte b = 1;
        ffb ffbVar = this.Y0;
        byte b2 = 0;
        if (z) {
            bitmap = null;
        } else {
            if (zbbVar.Z0 == null) {
                q = ffbVar.getPhotoBitmap();
            } else {
                feb febVar = new feb(this, (byte) 4);
                Point point = hl.q;
                q = zbb.q(febVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            jic textureView = ffbVar.getTextureView();
            int orientation = ffbVar.getOrientation();
            zbb zbbVar2 = this.L1;
            hc8 hc8Var = new hc8(this.b, textureView, bitmap, null, orientation, zbbVar2 != null ? zbbVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = hc8Var;
            this.r.addView(hc8Var);
            gc8 gc8Var = this.D1;
            if (gc8Var != null) {
                gc8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            ffbVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            yb8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            dfb dfbVar = this.i0;
            if (blurControl != null) {
                dfbVar.addView(blurControl);
            }
            ac8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                dfbVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new heb(this, b2));
            this.C1.getCancelTextView().setOnClickListener(new heb(this, b));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(hl.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        jv4 jv4Var = this.N0;
        efb efbVar = this.B0;
        if (jv4Var != null) {
            boolean z2 = efbVar != null && efbVar.i();
            jv4 jv4Var2 = this.N0;
            if (z2 == jv4Var2.Q) {
                return;
            } else {
                jv4Var = jv4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (jv4Var != null) {
            v();
        }
        jv4 jv4Var3 = new jv4(this, this.c, this.b, this.a, this.n2, z, !z, efbVar != null && efbVar.i());
        this.N0 = jv4Var3;
        jv4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(efbVar.i());
        this.N0.setMaxCount(Math.min(10, kl2.b() - efbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new zdb(this, (byte) 16));
        byte b = 2;
        this.N0.setOnSelectListener(new yo2(this, z, b));
        this.N0.setOnSelectMultipleListener(new sj6(this, b));
        d76 d76Var = this.m2;
        if (d76Var != null) {
            ar0 ar0Var = this.N0.e;
            ar0Var.B = d76Var;
            ar0Var.k0();
        }
        this.n.addView(this.N0, rwe.e(-1, -1, lq7.D1));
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
        zbb zbbVar;
        ffb ffbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ee9 renderView;
        dfb dfbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        ffb ffbVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = ffbVar2.getPaintSize();
        zbb zbbVar2 = this.L1;
        Bitmap decodeFile = (zbbVar2 == null || !(zbbVar2.c || zbbVar2.g || this.I1 != null) || (file2 = zbbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        zbb zbbVar3 = this.L1;
        boolean z6 = false;
        if (zbbVar3 == null || (!(zbbVar3.c || zbbVar3.g || this.I1 != null) || (file = zbbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                dfb dfbVar2 = this.i0;
                int measuredWidth = dfbVar2.getMeasuredWidth();
                int measuredHeight = dfbVar2.getMeasuredHeight();
                zbbVar = this.L1;
                if (zbbVar != null || zbbVar.M) {
                    ffbVar = ffbVar2;
                    z2 = false;
                } else {
                    ffbVar = ffbVar2;
                    z2 = true;
                }
                File file3 = zbbVar != null ? null : zbbVar.L;
                if (zbbVar == null && zbbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (zbbVar != null || zbbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = ffbVar.getOrientation();
                zbb zbbVar4 = this.L1;
                ArrayList arrayList = zbbVar4 != null ? zbbVar4.T0 : null;
                mq6 mq6Var = new mq6();
                n00 n00Var = this.t0;
                ffb ffbVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                ueb uebVar = new ueb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, zbbVar4, measuredWidth, measuredHeight, mq6Var, this.s0, this.a, n00Var, ffbVar3);
                this.w1 = uebVar;
                zbb zbbVar5 = this.L1;
                uebVar.setHasAudio(zbbVar5 == null && zbbVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    dfbVar = dfbVar2;
                    dfbVar.addView(this.x1);
                } else {
                    dfbVar = dfbVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    dfbVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    dfbVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    dfbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    dfbVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new zdb(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new zdb(this, (byte) 14));
                ueb uebVar2 = this.w1;
                uebVar2.H0.setVisibility(0);
                uebVar2.E0.setVisibility(0);
                uebVar2.F0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        dfb dfbVar22 = this.i0;
        int measuredWidth2 = dfbVar22.getMeasuredWidth();
        int measuredHeight2 = dfbVar22.getMeasuredHeight();
        zbbVar = this.L1;
        if (zbbVar != null) {
        }
        ffbVar = ffbVar2;
        z2 = false;
        if (zbbVar != null) {
        }
        if (zbbVar == null) {
        }
        z3 = false;
        if (zbbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = ffbVar.getOrientation();
        zbb zbbVar42 = this.L1;
        ArrayList arrayList2 = zbbVar42 != null ? zbbVar42.T0 : null;
        mq6 mq6Var2 = new mq6();
        n00 n00Var2 = this.t0;
        ffb ffbVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        ueb uebVar3 = new ueb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, zbbVar42, measuredWidth2, measuredHeight2, mq6Var2, this.s0, this.a, n00Var2, ffbVar32);
        this.w1 = uebVar3;
        zbb zbbVar52 = this.L1;
        uebVar3.setHasAudio(zbbVar52 == null && zbbVar52.y != null);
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
        this.w1.setOnDoneButtonClickedListener(new zdb(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new zdb(this, (byte) 14));
        ueb uebVar22 = this.w1;
        uebVar22.H0.setVisibility(0);
        uebVar22.E0.setVisibility(0);
        uebVar22.F0.setVisibility(0);
    }

    public final void u(boolean z) {
        jc1 jc1Var = this.D0;
        if (jc1Var != null) {
            jc1Var.f = null;
            Utilities.e.a((a29) jc1Var.h);
            this.D0 = null;
            efb efbVar = this.B0;
            if (efbVar != null) {
                efbVar.c.b(null);
            }
        }
        ux9 ux9Var = this.E0;
        if (ux9Var != null) {
            ux9Var.G = null;
            ux9Var.H = null;
            ux9Var.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new zdb(this, (byte) 9));
                return;
            }
            b0(new zdb(this, (byte) 10));
            this.C0.destroy(true, null);
            hl.C2(this.C0);
            efb efbVar2 = this.B0;
            if (efbVar2 != null) {
                efbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        jv4 jv4Var = this.N0;
        if (jv4Var == null) {
            return;
        }
        this.n.removeView(jv4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        pta ptaVar = this.p2;
        if (ptaVar != null) {
            ptaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        hc8 hc8Var = this.C1;
        if (hc8Var == null) {
            return;
        }
        hc8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        dfb dfbVar = this.i0;
        if (textureView != null) {
            dfbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        yb8 yb8Var = this.F1;
        if (yb8Var != null) {
            dfbVar.removeView(yb8Var);
            this.F1 = null;
        }
        ac8 ac8Var = this.G1;
        if (ac8Var != null) {
            dfbVar.removeView(ac8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        ueb uebVar = this.w1;
        if (uebVar != null) {
            uebVar.H0.removeAllViews();
            ueb uebVar2 = this.w1;
            ic1 ic1Var = uebVar2.a2;
            if (ic1Var != null) {
                ic1Var.b.c();
                jc1 jc1Var = ic1Var.c;
                if (jc1Var != null) {
                    jc1Var.e();
                    ic1Var.c = null;
                }
            }
            uebVar2.E0.h();
            uebVar2.H0.setVisibility(8);
            uebVar2.G0.setVisibility(8);
            uebVar2.u0.postRunnable(new zi6((byte) 12));
            wz7 wz7Var = uebVar2.e2;
            if (wz7Var != null) {
                wz7Var.dismiss();
            }
            cn2 cn2Var = uebVar2.J1;
            if (cn2Var != null) {
                cn2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            ee9 ee9Var = this.x1;
            dfb dfbVar = this.i0;
            if (ee9Var != null) {
                dfbVar.removeView(ee9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                dfbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                dfbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                dfbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                dfbVar.removeView(view4);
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
