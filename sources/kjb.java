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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class kjb implements ut7 {
    public static kjb H2;
    public vm2 A0;
    public View A1;
    public final fib A2;
    public final yib B0;
    public View B1;
    public boolean B2;
    public pib C0;
    public rf8 C1;
    public boolean C2;
    public md1 D0;
    public final pf8 D1;
    public boolean D2;
    public final q66 E;
    public final f1a E0;
    public TextureView E1;
    public uib E2;
    public ValueAnimator F;
    public final i1c F0;
    public hf8 F1;
    public float F2;
    public fjb G;
    public final j1c G0;
    public jf8 G1;
    public ValueAnimator G2;
    public float H;
    public final an2 H0;
    public File H1;
    public final RectF I;
    public final i1c I0;
    public ArrayList I1;
    public float J;
    public final zm2 J0;
    public ArrayList J1;
    public boolean K;
    public final qoc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public ufb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public px4 N0;
    public long N1;
    public long O;
    public ct3 O0;
    public boolean O1;
    public boolean P;
    public final uc9 P0;
    public int P1;
    public final io Q;
    public final g61 Q0;
    public boolean Q1;
    public Runnable R;
    public final hib R0;
    public boolean R1;
    public jkc S;
    public final sn4 S0;
    public boolean S1;
    public int T;
    public final sn4 T0;
    public boolean T1;
    public int U;
    public final qk5 U0;
    public float U1;
    public int V;
    public final qk5 V0;
    public int V1;
    public boolean W;
    public final dcd W0;
    public boolean W1;
    public boolean X;
    public final uk5 X0;
    public boolean X1;
    public boolean Y;
    public final zib Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final b83 a;
    public int a0;
    public final e0c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final hoc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final ft8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final ajb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final gib e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final ms3 f1;
    public Runnable f2;
    public byte g0;
    public d99 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final g99 h1;
    public geb h2;
    public final xib i0;
    public d99 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final e91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final uk5 l1;
    public boolean l2;
    public final zfb m0;
    public final uk5 m1;
    public k96 m2;
    public final jjb n;
    public final FrameLayout n0;
    public final uk5 n1;
    public ss6 n2;
    public final sn4 o0;
    public final uk5 o1;
    public ValueAnimator o2;
    public final l9a p0;
    public final gt8 p1;
    public jxa p2;
    public final tta q0;
    public final cdc q1;
    public Boolean q2;
    public final cjb r;
    public ohb r0;
    public cd1 r1;
    public whb r2;
    public final un4 s;
    public final wm0 s0;
    public vib s1;
    public AnimatorSet s2;
    public final r10 t0;
    public wib t1;
    public boolean t2;
    public final ox8 u0;
    public final e0c u1;
    public int u2;
    public boolean v0;
    public final g61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public oib w1;
    public gjb w2;
    public long x;
    public String x0;
    public ph9 x1;
    public boolean x2;
    public bjb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public thb y2;
    public mhb z0;
    public View z1;
    public kn3 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [fib] */
    public kjb(Activity activity, int i) {
        b83 b83Var = new b83();
        this.a = b83Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new io((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new mhb();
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
        kib kibVar = new kib(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new wx4() { // from class: fib
            @Override // wx4
            public final void a(tx4 tx4Var, int[] iArr) {
                uc9 uc9Var = kjb.this.P0;
                if (uc9Var != null) {
                    uc9Var.h();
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
        ul.m(layoutParams);
        layoutParams.flags = -2013200128;
        byte b = 16;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        jjb jjbVar = new jjb(this, activity);
        this.n = jjbVar;
        byte b2 = 7;
        aib aibVar = new aib(this, b2);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(jjbVar, aibVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        un4 un4Var = new un4(activity, windowManager, this.n, layoutParams);
        this.s = un4Var;
        un4Var.a(new sib(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        jjb jjbVar2 = this.n;
        cjb cjbVar = new cjb(this, activity);
        this.r = cjbVar;
        jjbVar2.addView(cjbVar);
        cjb cjbVar2 = this.r;
        xib xibVar = new xib(this, activity);
        this.i0 = xibVar;
        cjbVar2.addView(xibVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new wm0(this.i0);
        this.t0 = new r10();
        cjb cjbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        cjbVar3.addView(frameLayout);
        cjb cjbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        cjbVar4.addView(frameLayout2);
        cjb cjbVar5 = this.r;
        zfb zfbVar = new zfb((byte) 1, activity, this);
        this.m0 = zfbVar;
        cjbVar5.addView(zfbVar);
        byte b3 = 8;
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        cjb cjbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        cjbVar6.addView(frameLayout3);
        z31.a(this.n, new tz(b));
        yib yibVar = new yib(this, activity, this.s0, this.r, b83Var);
        this.B0 = yibVar;
        jjb jjbVar3 = this.n;
        Objects.requireNonNull(jjbVar3);
        yibVar.setCancelGestures(new rcb(jjbVar3, (byte) 13));
        this.B0.setResetState(new thb(this, (byte) 22));
        this.i0.addView(this.B0, n0f.e(-1, -1, yt7.D1));
        byte b4 = 14;
        this.B0.setOnClickListener(new uhb(this, b4));
        xib xibVar2 = this.i0;
        boolean z = this.K;
        xibVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        xib xibVar3 = this.i0;
        float M = ul.M(12.0f);
        mj mjVar = wpc.a;
        xibVar3.setOutlineProvider(new upc(0, M));
        this.i0.setClipToOutline(true);
        thb thbVar = new thb(this, (byte) 23);
        pf8 pf8Var = new pf8(activity);
        pf8Var.a = new TextPaint(1);
        pf8Var.b = new TextPaint(1);
        n63 n63Var = n63.h;
        pf8Var.s = new zm(pf8Var, 0L, 350L, n63Var);
        pf8Var.J = new k58(pf8Var, b);
        pf8Var.y = thbVar;
        this.D1 = pf8Var;
        zib zibVar = new zib(this, activity, this.s0, this.t0);
        this.Y0 = zibVar;
        zibVar.setCollageView(this.B0);
        zib zibVar2 = this.Y0;
        zibVar2.w = new thb(this, (byte) 24);
        zibVar2.setOnTapListener(new thb(this, (byte) 25));
        this.Y0.setVisibility(8);
        zib zibVar3 = this.Y0;
        zibVar3.O = new thb(this, (byte) 26);
        this.i0.addView(zibVar3, n0f.e(-1, -1, yt7.D1));
        this.i0.addView(this.D1, n0f.e(-1, -1, yt7.D1));
        jjb jjbVar4 = this.n;
        ajb ajbVar = new ajb(this, activity, jjbVar4, jjbVar4, this.r, b83Var, this.s0);
        this.d1 = ajbVar;
        ajbVar.setAccount(i);
        byte b5 = 18;
        this.d1.setUiBlurBitmap(new dma(b5));
        z31.a(this.m0, new yy(this, (byte) 21));
        this.d1.setOnHeightUpdate(new vhb(this, b4));
        this.d1.setOnPeriodUpdate(new vhb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new vhb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new vhb(this, b2));
        ox8 ox8Var = new ox8((byte) 13, activity, this);
        this.u0 = ox8Var;
        this.r.addView(ox8Var);
        e0c e0cVar = new e0c(activity, this.r, this.i0, b83Var, this.s0);
        this.a1 = e0cVar;
        e0cVar.setOnTimelineClick(new thb(this, b5));
        this.a1.setOnHeightChange(new thb(this, (byte) 19));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, n0f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        hoc hocVar = new hoc(activity);
        this.b1 = hocVar;
        hocVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, n0f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, n0f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, n0f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        e0c e0cVar2 = new e0c(activity, this.r, this.i0, b83Var, this.s0);
        this.u1 = e0cVar2;
        e0cVar2.Y0 = true;
        e0cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, n0f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        gib gibVar = new gib(this, activity, b83Var, this.s0);
        this.e1 = gibVar;
        gibVar.setVisibility(8);
        this.m0.addView(this.e1, n0f.e(-1, -2, 85));
        sn4 sn4Var = new sn4(activity);
        this.o0 = sn4Var;
        sn4Var.setContentDescription(fg6.M0(2131754874, null));
        sn4 sn4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        sn4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        sn4 sn4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        sn4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(svb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new uhb(this, (byte) 3));
        this.j0.addView(this.o0, n0f.e(56, 56, 51));
        this.s.a(this.o0);
        l9a l9aVar = new l9a(activity, i);
        this.p0 = l9aVar;
        l9aVar.a(false, false);
        this.p0.setOnClickListener(new x39(this, activity, (byte) 29));
        this.j0.addView(this.p0, n0f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        tta ttaVar = new tta(activity);
        this.q0 = ttaVar;
        ttaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(ul.o());
        this.q0.l(fg6.M0(2131746028, null), false);
        this.q0.getPaint().setShadowLayer(ul.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(ul.M(144.0f));
        this.j0.addView(this.q0, n0f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, n0f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        vhb vhbVar = new vhb(this, b3);
        jjb jjbVar5 = this.n;
        ms3 ms3Var = new ms3(activity);
        ms3Var.x = true;
        ms3Var.y = true;
        ms3Var.h = vhbVar;
        ms3Var.a = i;
        ms3Var.b = jjbVar5;
        ms3Var.setScaleType(scaleType);
        ms3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        ms3Var.setBackground(svb.f0(553648127, 1, -1));
        ms3Var.setVisibility(8);
        ms3Var.setAlpha(0.0f);
        ms3Var.setOnClickListener(new qj3(ms3Var, (byte) 4));
        ms3Var.f = new xj2(ul.M(18.0f), ul.M(2.0f), -1);
        ms3Var.d();
        this.f1 = ms3Var;
        uk5 uk5Var = new uk5(activity, 1);
        uk5Var.o(1.0f, -71.0f);
        uk5Var.d = 2000L;
        uk5Var.V = false;
        uk5Var.I.r(true, false);
        this.l1 = uk5Var;
        uk5Var.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        this.j0.addView(this.l1, n0f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        g99 g99Var = new g99(activity);
        this.h1 = g99Var;
        g99Var.setScaleType(scaleType);
        g99 g99Var2 = this.h1;
        ufb ufbVar = this.L1;
        g99Var2.setImageResource((ufbVar == null || !ufbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(svb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new uhb(this, (byte) 4));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        e91 e91Var = new e91(activity);
        this.k1 = e91Var;
        e91Var.setBackground(svb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new uhb(this, (byte) 5));
        this.k0.addView(this.k1, n0f.r(46, 56, 53));
        this.k0.addView(this.h1, n0f.r(46, 56, 53));
        this.k0.addView(this.f1, n0f.e(46, 56, 53));
        i1c i1cVar = new i1c(activity);
        this.F0 = i1cVar;
        i1cVar.setBackground(svb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new uhb(this, (byte) 6));
        this.F0.setOnLongClickListener(new rt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, n0f.e(56, 56, 53));
        j1c j1cVar = new j1c(activity);
        this.G0 = j1cVar;
        j1cVar.setContentDescription(fg6.M0(2131754882, null));
        this.G0.setOnClickListener(new uhb(this, (byte) 7));
        boolean g0 = iu3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, n0f.e(56, 56, 53));
        an2 an2Var = new an2(activity);
        this.H0 = an2Var;
        an2Var.setContentDescription(fg6.M0(2131754891, null));
        this.H0.setBackground(svb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (vm2) vm2.a().get(6);
        }
        this.H0.setOnClickListener(new uhb(this, b3));
        this.H0.a(new wm2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, n0f.e(56, 56, 53));
        i1c i1cVar2 = new i1c(activity);
        this.I0 = i1cVar2;
        i1cVar2.setContentDescription(fg6.M0(2131754890, null));
        this.I0.setBackground(svb.f0(553648127, 1, -1));
        this.I0.a(new wm2(new vm2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        byte b6 = 9;
        this.I0.setOnClickListener(new uhb(this, b6));
        this.s.a(this.I0);
        this.j0.addView(this.I0, n0f.e(56, 56, 53));
        zm2 zm2Var = new zm2(activity, this.s);
        this.J0 = zm2Var;
        zm2Var.a.z0(6);
        this.J0.setSelected((vm2) null);
        this.J0.setOnLayoutClick(new vhb(this, b6));
        this.j0.addView(this.J0, n0f.e(-1, 56, 53));
        uk5 uk5Var2 = new uk5(activity, 1);
        uk5Var2.o(1.0f, -20.0f);
        uk5Var2.d = 5000L;
        uk5Var2.j(true);
        uk5Var2.u(fg6.M0(2131744312, null));
        uk5Var2.r0 = new eva((byte) 6);
        this.m1 = uk5Var2;
        uk5Var2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        this.j0.addView(this.m1, n0f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        uk5 uk5Var3 = new uk5(activity, 2);
        uk5Var3.o(0.0f, 28.0f);
        uk5Var3.d = 5000L;
        uk5Var3.q(true);
        this.n1 = uk5Var3;
        this.j0.addView(uk5Var3, n0f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        uk5 uk5Var4 = new uk5(activity, 1);
        uk5Var4.o(1.0f, -20.0f);
        uk5Var4.d = 5000L;
        uk5Var4.u(fg6.M0(2131744300, null));
        this.o1 = uk5Var4;
        uk5Var4.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        this.j0.addView(this.o1, n0f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        qoc qocVar = new qoc(activity);
        Paint paint = new Paint(1);
        qocVar.a = paint;
        Paint paint2 = new Paint(1);
        qocVar.b = paint2;
        qocVar.e = new zm(qocVar, 0L, 250L, n63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        zn znVar = new zn(false, true, true);
        qocVar.c = znVar;
        znVar.n(0.3f, 250L, n63Var);
        znVar.w(ul.M(13.0f));
        znVar.u(-1);
        znVar.x(ul.o());
        znVar.setCallback(qocVar);
        znVar.b = 1;
        qocVar.a(0L, false);
        this.K0 = qocVar;
        i0(false, false);
        this.j0.addView(this.K0, n0f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R();
        uc9 uc9Var = new uc9(activity);
        this.P0 = uc9Var;
        uc9Var.setDelegate(kibVar);
        uc9 uc9Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        uc9Var2.o0 = -1.0f;
        uc9Var2.p0 = z2;
        uc9Var2.invalidate();
        this.l0.addView(this.P0, n0f.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        g61 g61Var = new g61(b83Var, activity, true);
        this.Q0 = g61Var;
        g61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(fg6.M0(2131748532, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, n0f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new uhb(this, (byte) 10));
        uk5 uk5Var5 = new uk5(activity, 3);
        uk5Var5.q(true);
        uk5Var5.u(fg6.M0(2131744310, null));
        uk5Var5.h = ul.M(320.0f);
        uk5Var5.d = 5000L;
        uk5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = uk5Var5;
        this.l0.addView(uk5Var5, n0f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        dcd dcdVar = new dcd(activity);
        this.W0 = dcdVar;
        dcdVar.N = false;
        dcdVar.setAlpha(0.0f);
        this.l0.addView(this.W0, n0f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new aib(this, (byte) 8));
        dcd dcdVar2 = this.W0;
        this.U1 = 0.0f;
        dcdVar2.b(false, 0.0f);
        f1a f1aVar = new f1a(activity, i, new thb(this, (byte) 21));
        this.E0 = f1aVar;
        f1aVar.c = new vhb(this, (byte) 10);
        this.l0.addView(f1aVar, n0f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        hib hibVar = new hib(this, activity);
        this.R0 = hibVar;
        hibVar.setOnSwitchModeListener(new vhb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new vhb(this, (byte) 12));
        this.n0.addView(this.R0, n0f.e(-1, 48, 55));
        this.s.a(this.R0);
        sn4 sn4Var4 = new sn4(activity);
        this.S0 = sn4Var4;
        sn4Var4.setContentDescription(fg6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(svb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, n0f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new uhb(this, (byte) 11));
        sn4 sn4Var5 = new sn4(activity);
        this.T0 = sn4Var5;
        sn4Var5.setContentDescription(fg6.M0(2131748534, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(svb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, n0f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new uhb(this, (byte) 12));
        qk5 qk5Var = new qk5(activity);
        this.U0 = qk5Var;
        this.n0.addView(qk5Var, n0f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        qk5 qk5Var2 = new qk5(activity);
        this.V0 = qk5Var2;
        qk5Var2.a.t(fg6.M0(2131744299, null), false, true);
        qk5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, n0f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        g61 g61Var2 = new g61(b83Var, activity, true);
        g61Var2.setRoundRadius(24);
        this.v1 = g61Var2;
        g61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(fg6.M0(2131744285, null), false, true);
        this.v1.setOnClickListener(new uhb(this, (byte) 13));
        this.n0.addView(this.v1, n0f.d(-1, 48.0f, yt7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        ft8 ft8Var = new ft8(activity);
        ft8Var.b = new ArrayList();
        ft8Var.e = true;
        ft8Var.h = true;
        View view = new View(activity);
        ft8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        ft8Var.addView(view, n0f.e(-1, -1, yt7.D1));
        ft8Var.a(0, R.drawable.media_draw, fg6.M0(2131754809, null));
        ft8Var.a(2, R.drawable.msg_photo_sticker, fg6.M0(2131754751, null));
        ft8Var.a(1, R.drawable.msg_photo_text2, fg6.M0(2131754802, null));
        ft8Var.a(3, R.drawable.media_crop, fg6.M0(2131751657, null));
        ft8Var.a(4, R.drawable.msg_photo_settings, fg6.M0(2131754806, null));
        String M0 = fg6.M0(2131745313, null);
        ft8Var.d = M0;
        ft8Var.e = true;
        et8 et8Var = new et8(ft8Var, activity, M0, true);
        ft8Var.c = et8Var;
        et8Var.setContentDescription(fg6.M0(2131745313, null));
        ft8Var.addView(ft8Var.c, n0f.c(-2.0f, -2));
        ft8Var.e();
        this.c1 = ft8Var;
        ft8Var.setVisibility(8);
        this.c1.setOnClickListener(new vhb(this, (byte) 13));
        this.n0.addView(this.c1, n0f.e(-1, 52, 23));
        cdc cdcVar = new cdc(activity);
        this.q1 = cdcVar;
        cdcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, n0f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        gt8 gt8Var = new gt8(activity, i, b83Var);
        this.p1 = gt8Var;
        this.i0.addView(gt8Var, n0f.e(-1, -1, yt7.D1));
        m0(false);
    }

    public static kjb D(Activity activity, int i) {
        kjb kjbVar = H2;
        if (kjbVar != null && (kjbVar.b != activity || kjbVar.c != i)) {
            kjbVar.p(false);
            kjbVar = null;
            H2 = null;
        }
        if (kjbVar != null) {
            return kjbVar;
        }
        kjb kjbVar2 = new kjb(activity, i);
        H2 = kjbVar2;
        return kjbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = f10.e(context, R.drawable.story_camera);
        int M = ul.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new tib(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        kjb kjbVar = H2;
        if (kjbVar != null) {
            kjbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        ufb ufbVar = this.L1;
        if (ufbVar != null) {
            return ufbVar.r();
        }
        return 1;
    }

    public final String B() {
        pib pibVar = this.C0;
        if (pibVar == null || pibVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.v2.get(this.u2);
    }

    public final ct3 C() {
        if (this.O0 == null) {
            ct3 ct3Var = new ct3(this.b);
            this.O0 = ct3Var;
            this.l0.addView(ct3Var, n0f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        pib pibVar = this.C0;
        if (pibVar == null || pibVar.getCameraSession() == null) {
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
            d99 d99Var = new d99(R.raw.sun_outline, ul.M(28.0f), ul.M(28.0f), true, null);
            this.i1 = d99Var;
            d99Var.h = true;
            ufb ufbVar = this.L1;
            byte b = 0;
            if (ufbVar == null || !ufbVar.y0) {
                d99Var.L(0);
                this.i1.I(0);
            } else {
                d99Var.I(35);
                this.i1.L(36);
            }
            this.i1.a0 = true;
            int w0 = svb.w0(svb.J9, this.a);
            this.i1.M(w0, "Sunny");
            this.i1.M(w0, "Path 6");
            this.i1.M(w0, "Path");
            this.i1.M(w0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(svb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new uhb(this, b));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, n0f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        oib oibVar = this.w1;
        if (oibVar == null) {
            return;
        }
        this.w2 = null;
        oibVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-ul.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(ul.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-ul.M(32.0f));
        this.w1.setVisibility(8);
    }

    public final boolean H() {
        return !this.b2 && (this.B0.i() ? this.B0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        px4 px4Var;
        if (this.X || (px4Var = this.N0) == null) {
            return false;
        }
        return px4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) ul.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + ul.m)));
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
        ufb ufbVar;
        ufb ufbVar2;
        g61 g61Var;
        tta ttaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        ufb ufbVar3;
        ufb ufbVar4;
        ufb ufbVar5;
        ufb ufbVar6;
        pib pibVar;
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
        ft8 ft8Var = this.c1;
        if (ft8Var != null) {
            ft8Var.b(i == 1, z);
        }
        zm2 zm2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !zm2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !zm2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || zm2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        yib yibVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (pibVar = this.C0) == null || !pibVar.a || zm2Var.e || yibVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || zm2Var.e) ? false : true, z);
        m0(z);
        ms3 ms3Var = this.f1;
        e91 e91Var = this.k1;
        g99 g99Var = this.h1;
        e0c e0cVar = this.u1;
        e0c e0cVar2 = this.a1;
        g61 g61Var2 = this.v1;
        tta ttaVar2 = this.q0;
        ajb ajbVar = this.d1;
        qk5 qk5Var = this.V0;
        qk5 qk5Var2 = this.U0;
        f1a f1aVar = this.E0;
        zib zibVar = this.Y0;
        zfb zfbVar = this.m0;
        hib hibVar = this.R0;
        uc9 uc9Var = this.P0;
        if (!z) {
            pib pibVar2 = this.C0;
            if (pibVar2 != null) {
                pibVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            zibVar.setAlpha(((i != 1 || yibVar.i()) && i != 2) ? 0.0f : 1.0f);
            yibVar.setAlpha((i == 0 || (i == 1 && yibVar.i())) ? 1.0f : 0.0f);
            uc9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            uc9Var.setTranslationY(i == 0 ? 0.0f : ul.M(16.0f));
            f1aVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            hibVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            hibVar.setTranslationY((i != 0 || H()) ? ul.M(16.0f) : 0.0f);
            qk5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            qk5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            zfbVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            zfbVar.setTranslationY((i == 1 || i == 2) ? 0.0f : ul.M(12.0f));
            ajbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            g99Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            e91Var.setAlpha((i != 1 || (this.P1 != 1 && ((ufbVar2 = this.L1) == null || TextUtils.isEmpty(ufbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            ms3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (ufbVar = this.L1) != null && ufbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            e0cVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            e0cVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            ttaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            g61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        pib pibVar3 = this.C0;
        if (pibVar3 != null) {
            g61Var = g61Var2;
            ttaVar = ttaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(pibVar3, (Property<pib, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            g61Var = g61Var2;
            ttaVar = ttaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || yibVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(zibVar, (Property<zib, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && yibVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(yibVar, (Property<yib, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(uc9Var, (Property<uc9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : ul.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(uc9Var, (Property<uc9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(f1aVar, (Property<f1a, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(hibVar, (Property<hib, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(hibVar, (Property<hib, Float>) property2, (i != 0 || H()) ? ul.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(qk5Var2, (Property<qk5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(qk5Var, (Property<qk5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(zfbVar, (Property<zfb, Float>) property, ((i == 1 && ((ufbVar6 = this.L1) == null || ufbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((ufbVar5 = this.L1) == null || ufbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = ul.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(zfbVar, (Property<zfb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(ajbVar, (Property<ajb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ttaVar, (Property<tta, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(g61Var, (Property<g61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(e0cVar2, (Property<e0c, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(e0cVar, (Property<e0c, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(g99Var, (Property<g99, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) property, (i == 1 || (this.P1 != 1 && ((ufbVar4 = this.L1) == null || TextUtils.isEmpty(ufbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ms3Var, (Property<ms3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (ufbVar3 = this.L1) != null && ufbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<dcd, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new lib(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(n63.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(zfbVar, (Property<zfb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(ajbVar, (Property<ajb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ttaVar, (Property<tta, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(g61Var, (Property<g61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(e0cVar2, (Property<e0c, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(e0cVar, (Property<e0c, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(g99Var, (Property<g99, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) property, (i == 1 || (this.P1 != 1 && ((ufbVar4 = this.L1) == null || TextUtils.isEmpty(ufbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ms3Var, (Property<ms3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<dcd, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new lib(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(n63.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        geb gebVar = this.h2;
        if (gebVar != null) {
            ul.r(gebVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new geb(this, runnable, (byte) 16);
        zib zibVar = this.Y0;
        zibVar.setAlpha(0.0f);
        zibVar.setVisibility(0);
        zibVar.n(this.L1, this.h2, j);
        zibVar.q(this.L1, false);
        ul.f3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        ufb ufbVar;
        ufb ufbVar2;
        ufb ufbVar3;
        oib oibVar;
        ufb ufbVar4;
        oib oibVar2;
        oib oibVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ajb ajbVar = this.d1;
            if (ajbVar != null && ajbVar.O1) {
                ajbVar.N1 = false;
                ajbVar.z(false, false);
                return false;
            }
            if (this.R1) {
                uc9 uc9Var = this.P0;
                if (uc9Var.s0) {
                    uc9Var.s0 = false;
                    uc9Var.w0 = SystemClock.elapsedRealtime();
                    uc9Var.v0 = true;
                    ((kib) uc9Var.a).e(false);
                    uc9Var.K.c(false);
                    uc9Var.L.c(false);
                    uc9Var.M.c(false);
                    uc9Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !ajbVar.p()) {
                gib gibVar = this.e1;
                if (gibVar.N) {
                    gibVar.d(false, true);
                    return false;
                }
                px4 px4Var = this.N0;
                if (px4Var != null) {
                    t7 t7Var = px4Var.H;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (px4Var.w.c()) {
                        ul.v1(searchField);
                        return false;
                    }
                    px4Var.y.F(t7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (oibVar3 = this.w1) == null || !oibVar3.r0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    yib yibVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = yibVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((en2) obj).n != null) {
                                yibVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((ufbVar2 = this.L1) == null || (!ufbVar2.n && !ufbVar2.u)) && !this.v0)) {
                        if (ufbVar2 != null && ufbVar2.g && ((oibVar2 = this.w1) == null || !oibVar2.l0())) {
                            ufb ufbVar5 = this.L1;
                            if (!ufbVar5.j) {
                            }
                        }
                        oib oibVar4 = this.w1;
                        if (oibVar4 == null || !oibVar4.r0()) {
                            if (this.w0 == 0 && (((this.M1 && !yibVar.i() && (((oibVar = this.w1) == null || !oibVar.l0()) && ((ufbVar4 = this.L1) == null || ufbVar4.Z0 == null))) || !this.c1.h) && (((ufbVar3 = this.L1) == null || !ufbVar3.g || (!ufbVar3.n && !ufbVar3.u)) && !this.v0 && (ufbVar3 == null || !ufbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            b83 b83Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b83Var, this.b);
                            String M0 = fg6.M0(2131751363, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M0;
                            wdVar.U = fg6.M0(2131746953, null);
                            ufb ufbVar6 = this.L1;
                            if (ufbVar6 != null && !ufbVar6.g && !ufbVar6.o) {
                                alertDialog$Builder.h(fg6.M0(ufbVar6.c ? 2131744249 : 2131744081, null), new aib(this, (byte) 9));
                            }
                            ufb ufbVar7 = this.L1;
                            alertDialog$Builder.j(fg6.M0((ufbVar7 == null || !ufbVar7.c || ufbVar7.g) ? 2131751364 : 2131744282, null), new aib(this, (byte) 10));
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            wdVar.show();
                            View f = wdVar.f(-1);
                            if (f instanceof TextView) {
                                int i2 = svb.q7;
                                qwb.X((TextView) f, i2, b83Var);
                                kg0 Y = svb.Y(qo2.o(svb.w0(i2, b83Var), 51), 6, 6);
                                mwb g = qwb.g(i2, 51);
                                f.setBackground(Y);
                                qwb.j(f, Y, null, g, b83Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (ufbVar = this.L1) == null || ufbVar.b0) {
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
        uc9 uc9Var = this.P0;
        if (i == 0) {
            u(false);
            uc9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        ajb ajbVar = this.d1;
        zfb zfbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            zfbVar.setVisibility(i2 == 1 ? 0 : 8);
            ajbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        hoc hocVar = this.b1;
        zib zibVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            zfbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            zibVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            cdc cdcVar = this.q1;
            cdcVar.setAlpha(0.0f);
            cdcVar.setVisibility(8);
            hocVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        pf8 pf8Var = this.D1;
        if (i2 == 1) {
            ufb ufbVar = this.L1;
            if (ufbVar == null || !ufbVar.n) {
                t();
                G();
            }
            if (pf8Var != null) {
                pf8Var.setAllowTouch(false);
            }
            zibVar.x(2, false);
            zibVar.x(3, false);
            zibVar.x(4, false);
            zibVar.x(5, false);
            zibVar.x(7, false);
            ufb ufbVar2 = this.L1;
            j = 0;
            hocVar.setVisibility((ufbVar2 == null || ufbVar2.h0 < 30000) ? 8 : 0);
            zfbVar.setAlpha(1.0f);
            zfbVar.setTranslationY(0.0f);
            ufb ufbVar3 = this.L1;
            ajbVar.setVisibility((ufbVar3 == null || ufbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            ct3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            hf3 hf3Var = C.h;
            if (hf3Var != null) {
                ul.r(hf3Var);
            }
            hf3 hf3Var2 = new hf3(C, (byte) 18);
            C.h = hf3Var2;
            ul.f3(hf3Var2, 3500L);
            uc9Var.h();
        }
        this.W1 = false;
        if (pf8Var != null) {
            pf8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (ajbVar != null) {
            ajbVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            yw6.d0(i4).D(0);
            yw6.d0(i4).Y0(false, true, false, 0);
            yw6.d0(i4).Y0(false, true, false, 2);
            vdb O1 = qh7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            qh7.s1(i4).O1().T();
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
        yib yibVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        ufb ufbVar;
        boolean z;
        String str2;
        e0c e0cVar;
        gib gibVar;
        sy5 sy5Var;
        boolean z2;
        pf8 pf8Var;
        uk5 uk5Var;
        oib oibVar;
        uk5 uk5Var2;
        ufb ufbVar2;
        long j;
        ufb ufbVar3;
        File file;
        zzb zzbVar;
        g99 g99Var;
        CharSequence charSequence2;
        boolean z3;
        ufb ufbVar4;
        py n;
        ufb ufbVar5;
        hmc textureView;
        ufb ufbVar6;
        yib yibVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            uc9 uc9Var = this.P0;
            uc9Var.setVisibility(0);
            if (uc9Var != null) {
                uc9Var.g(false);
            }
            this.R0.setVisibility(0);
            dcd dcdVar = this.W0;
            dcdVar.setVisibility(0);
            dcdVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            ufb ufbVar7 = this.L1;
            if (ufbVar7 != null) {
                ufbVar7.i(false);
                this.L1 = null;
            }
            if (yibVar2 != null) {
                yibVar2.b();
                uc9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new thb(this, (byte) 11));
            ct3 ct3Var = this.O0;
            if (ct3Var != null) {
                ct3Var.setVisibility(8);
            }
            this.X0.f(true);
            uk5 uk5Var3 = this.m1;
            if (uk5Var3 != null) {
                uk5Var3.f(true);
            }
        }
        e0c e0cVar2 = this.a1;
        zfb zfbVar = this.m0;
        g99 g99Var2 = this.h1;
        ft8 ft8Var = this.c1;
        zib zibVar = this.Y0;
        ajb ajbVar = this.d1;
        tta ttaVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            ufb ufbVar8 = i2 == 1 ? this.L1 : null;
            ms3 ms3Var = this.f1;
            ms3Var.setEntry(ufbVar8);
            int i5 = this.P1;
            yibVar = yibVar2;
            e91 e91Var = this.k1;
            if (i5 == 1) {
                g99Var2.setVisibility(0);
                ufb ufbVar9 = this.L1;
                f0(ufbVar9 != null && ufbVar9.Y, false);
                e91Var.setVisibility(0);
                zibVar.x(-9982, false);
                ((gm8) e91Var.c).a(zibVar.j(), false);
                ttaVar.setRightPadding(ul.M(144.0f));
                r8 = 0;
            } else {
                ufb ufbVar10 = this.L1;
                if (ufbVar10 == null || TextUtils.isEmpty(ufbVar10.y)) {
                    r8 = 0;
                    ttaVar.setRightPadding(ul.M(48.0f));
                } else {
                    g99Var2.setVisibility(8);
                    r8 = 0;
                    e91Var.setVisibility(0);
                    ((gm8) e91Var.c).a(true, false);
                    ttaVar.setRightPadding(ul.M(48.0f));
                }
            }
            ms3Var.setVisibility(r8);
            ufb ufbVar11 = this.L1;
            if (ufbVar11 == null || !ufbVar11.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            ft8Var.setVisibility(r8);
            zibVar.setVisibility(r8);
            ufb ufbVar12 = this.L1;
            ajbVar.setVisibility(((ufbVar12 == null || ufbVar12.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            ufb ufbVar13 = this.L1;
            layoutParams.bottomMargin = ul.M(((ufbVar13 == null || ufbVar13.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            zfbVar.setVisibility(0);
            zfbVar.clearFocus();
            ufb ufbVar14 = this.L1;
            ajbVar.A(ufbVar14 == null ? 86400 : ufbVar14.I0, false);
            ajbVar.setPeriodVisible(!qh7.s1(i4).N3() && ((ufbVar = this.L1) == null || !ufbVar.g));
            ufb ufbVar15 = this.L1;
            ajbVar.setHasRoundVideo((ufbVar15 == null || ufbVar15.o0 == null) ? false : true);
            if (ajbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                ufb ufbVar16 = this.L1;
                if (ufbVar16 == null || !ufbVar16.n) {
                    i3 = i4;
                    charSequence = "";
                    ajbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = ufbVar16.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = ijc.r(qh7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        ufb ufbVar17 = this.L1;
                        append = new SpannableStringBuilder(k97.i6()).append((CharSequence) " ").append((CharSequence) r);
                        ufbVar17.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = qh7.s1(i4).M0(Long.valueOf(-ai3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        ufb ufbVar18 = this.L1;
                        append = new SpannableStringBuilder(k97.i6()).append((CharSequence) " ").append(charSequence3);
                        ufbVar18.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(fg6.M0(2131744334, null));
                        i3 = i4;
                        spannableString.setSpan(new e87((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    ajbVar.v(append, str);
                }
            }
            ufb ufbVar19 = this.L1;
            boolean z4 = (ufbVar19 != null && ufbVar19.v() && this.L1.t()) ? false : true;
            boolean z5 = e0cVar2.k0;
            e0cVar2.k0 = z4;
            e0cVar2.j0.f(z4, true);
            e0cVar2.invalidate();
        } else {
            yibVar = yibVar2;
            i3 = i4;
            charSequence = "";
        }
        g61 g61Var = this.v1;
        e0c e0cVar3 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            ttaVar.setVisibility(0);
            e0cVar3.setVisibility(0);
            ufb ufbVar20 = this.L1;
            if (ufbVar20 == null || !ufbVar20.b0) {
                str2 = null;
            } else {
                str2 = null;
                ttaVar.l(fg6.M0(2131746030, null), false);
            }
            zfbVar.setVisibility(0);
            g61Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            ttaVar.l(fg6.M0(2131746030, str2), z);
        }
        gib gibVar2 = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            ufb ufbVar21 = this.L1;
            boolean z6 = (ufbVar21 == null || ufbVar21.J0 == 0) ? false : true;
            boolean z7 = ufbVar21 != null && ufbVar21.g;
            String M02 = fg6.M0(z7 ? 2131751312 : z6 ? 2131743401 : 2131747929, null);
            boolean z8 = !z6;
            boolean z9 = z7;
            if (TextUtils.equals(M02, ft8Var.d) && z8 == ft8Var.e) {
                g99Var = g99Var2;
            } else {
                ft8Var.removeView(ft8Var.c);
                g99Var = g99Var2;
                Context context = ft8Var.getContext();
                ft8Var.d = M02;
                ft8Var.e = z8;
                et8 et8Var = new et8(ft8Var, context, M02, z8);
                ft8Var.c = et8Var;
                et8Var.setContentDescription(M02);
                ft8Var.addView(ft8Var.c, n0f.c(-2.0f, -2));
                ft8Var.e();
            }
            e0cVar3.setVisibility(8);
            g61Var.setVisibility(8);
            if (!this.i2) {
                ufb ufbVar22 = this.L1;
                if (ufbVar22 == null || !ufbVar22.u) {
                    zibVar.set(ufbVar22);
                } else {
                    zibVar.l(ufbVar22);
                }
            }
            this.i2 = false;
            ajbVar.f.getEditText().setOnPremiumMenuLockClickListener(qh7.s1(i3).m5() ? null : new thb(this, (byte) 12));
            gibVar2.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                gibVar2.d(false, false);
                gibVar2.c = arrayList;
                gibVar2.d = arrayList2;
                gibVar2.e = arrayList3;
                gibVar2.x = new hsb(Integer.toString(arrayList.size()), 20.0f, ul.p1("fonts/num.otf"));
                gibVar2.L = new hsb(fg6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                gibVar2.b.h3.O(false);
                gibVar2.setSelected(this.I1.indexOf(this.L1));
            }
            e0cVar2.setMaxCount((z6 || z9 || this.I1 != null || ((ufbVar6 = this.L1) != null && (ufbVar6.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                ufb ufbVar23 = this.L1;
                if (ufbVar23 == null || !(ufbVar23.c || ufbVar23.g || this.v0)) {
                    ajbVar.W = true;
                    charSequence2 = charSequence;
                    ajbVar.f.setText(charSequence2);
                    ufb ufbVar24 = this.L1;
                    ft8Var.d(4, ufbVar24 != null || ((!ufbVar24.u || ufbVar24.K) && !ufbVar24.v()));
                    boolean z10 = j21.a;
                    ft8Var.d(3, false);
                    if (!this.O1 && !ajbVar.o()) {
                        vdb O1 = qh7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((ufbVar5 = this.L1) != null && (ufbVar5.g || ufbVar5.J0 != 0))) {
                            z3 = true;
                            ft8Var.setShareEnabled(z3);
                            ufb ufbVar25 = this.L1;
                            g99Var.setImageResource((ufbVar25 == null && ufbVar25.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            boolean z11 = false;
                            zibVar.setVisibility(0);
                            e0cVar2.setVisibility(0);
                            ttaVar.setVisibility(0);
                            ttaVar.setTranslationX(0.0f);
                            ufbVar4 = this.L1;
                            if (ufbVar4 != null) {
                                if (ufbVar4.J0 != 0) {
                                    ttaVar.l(charSequence2, false);
                                } else if (ufbVar4.g) {
                                    sy5Var = null;
                                    ttaVar.l(fg6.M0(2131746029, null), false);
                                    e0cVar = e0cVar3;
                                    gibVar = gibVar2;
                                } else if (ufbVar4.u) {
                                    ttaVar.l(fg6.M0(2131746027, null), false);
                                } else {
                                    if (ufbVar4.n) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i7 = i3;
                                        jd0 jd0Var = new jd0(32.0f, i7, ttaVar);
                                        ttaVar.setTranslationX(-ul.M(6.0f));
                                        SpannableString spannableString2 = new SpannableString("a");
                                        spannableString2.setSpan(jd0Var, 0, 1, 33);
                                        if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                            TLRPC.User X1 = qh7.s1(i7).X1(Long.valueOf(this.L1.q.user_id));
                                            jd0Var.e(X1);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) ijc.r(X1));
                                            e0cVar = e0cVar3;
                                            gibVar = gibVar2;
                                        } else {
                                            e0cVar = e0cVar3;
                                            gibVar = gibVar2;
                                            TLRPC.Chat M03 = qh7.s1(i7).M0(Long.valueOf(-ai3.n(this.L1.q)));
                                            jd0Var.b(M03);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                        }
                                        ttaVar.l(spannableStringBuilder, false);
                                        z2 = true;
                                        sy5Var = null;
                                        if (i == z2) {
                                            sy5 sy5Var2 = ajbVar.V0;
                                            if (sy5Var2 != null) {
                                                sy5Var2.v();
                                                ajbVar.V0 = sy5Var;
                                            }
                                            this.l1.f(z2);
                                            gib gibVar3 = gibVar;
                                            if (gibVar3.N) {
                                                gibVar3.d(false, z2);
                                            }
                                        }
                                        if (i2 == 2 && (ufbVar2 = this.L1) != null) {
                                            j = ufbVar2.e0;
                                            if (j < 0) {
                                                ufbVar2.e0 = 0L;
                                                j = 0;
                                            }
                                            this.N1 = j;
                                            long duration = zibVar.getDuration() >= 100 ? this.L1.h0 : zibVar.getDuration();
                                            ufbVar3 = this.L1;
                                            if (ufbVar3.h0 <= 0) {
                                                ufbVar3.h0 = duration;
                                            }
                                            file = ufbVar3.Z0;
                                            if (file == null) {
                                                file = ufbVar3.L;
                                            }
                                            String absolutePath = file.getAbsolutePath();
                                            ufb ufbVar26 = this.L1;
                                            this.u1.o(false, absolutePath, ufbVar26.h0, ufbVar26.P);
                                            ufb ufbVar27 = this.L1;
                                            float f = duration;
                                            long j2 = (long) (ufbVar27.Z * f);
                                            long j3 = (long) (ufbVar27.a0 * f);
                                            e0cVar.a1 = j2;
                                            e0cVar.b1 = j3;
                                            zzbVar = e0cVar.h;
                                            if (zzbVar != null) {
                                                zzbVar.a(true);
                                            }
                                            x6b x6bVar = new x6b(this, (byte) 3);
                                            e0cVar.setDelegate(new he9(x6bVar, (byte) 14));
                                            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                            e0cVar.setVideoLeft(max);
                                            e0cVar.setVideoRight(0.04f + max);
                                            x6bVar.a(Boolean.TRUE, Float.valueOf(max));
                                        }
                                        pf8Var = this.D1;
                                        if (pf8Var != null) {
                                            pf8Var.setAllowTouch(false);
                                        }
                                        uk5Var = this.n1;
                                        if (uk5Var != null) {
                                            uk5Var.f(true);
                                        }
                                        z31.e();
                                        if (ajbVar != null) {
                                            pc1 pc1Var = ajbVar.f;
                                            pc1Var.l();
                                            pc1Var.m(true);
                                            ajbVar.e0 = true;
                                        }
                                        if (zibVar != 0) {
                                            zibVar.x(8, i2 != 1);
                                        }
                                        oibVar = this.w1;
                                        if (oibVar != null) {
                                            oibVar.setCoverPreview(i2 != 1);
                                        }
                                        uk5Var2 = this.o1;
                                        if (uk5Var2 != null) {
                                            uk5Var2.f(true);
                                        }
                                        yibVar.setPreview(i2 != 1 && yibVar.i());
                                    }
                                    z11 = false;
                                }
                                e0cVar = e0cVar3;
                                gibVar = gibVar2;
                                z2 = true;
                                sy5Var = null;
                                if (i == z2) {
                                }
                                if (i2 == 2) {
                                    j = ufbVar2.e0;
                                    if (j < 0) {
                                    }
                                    this.N1 = j;
                                    if (zibVar.getDuration() >= 100) {
                                    }
                                    ufbVar3 = this.L1;
                                    if (ufbVar3.h0 <= 0) {
                                    }
                                    file = ufbVar3.Z0;
                                    if (file == null) {
                                    }
                                    String absolutePath2 = file.getAbsolutePath();
                                    ufb ufbVar262 = this.L1;
                                    this.u1.o(false, absolutePath2, ufbVar262.h0, ufbVar262.P);
                                    ufb ufbVar272 = this.L1;
                                    float f2 = duration;
                                    long j22 = (long) (ufbVar272.Z * f2);
                                    long j32 = (long) (ufbVar272.a0 * f2);
                                    e0cVar.a1 = j22;
                                    e0cVar.b1 = j32;
                                    zzbVar = e0cVar.h;
                                    if (zzbVar != null) {
                                    }
                                    x6b x6bVar2 = new x6b(this, (byte) 3);
                                    e0cVar.setDelegate(new he9(x6bVar2, (byte) 14));
                                    float max2 = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                    e0cVar.setVideoLeft(max2);
                                    e0cVar.setVideoRight(0.04f + max2);
                                    x6bVar2.a(Boolean.TRUE, Float.valueOf(max2));
                                }
                                pf8Var = this.D1;
                                if (pf8Var != null) {
                                }
                                uk5Var = this.n1;
                                if (uk5Var != null) {
                                }
                                z31.e();
                                if (ajbVar != null) {
                                }
                                if (zibVar != 0) {
                                }
                                oibVar = this.w1;
                                if (oibVar != null) {
                                }
                                uk5Var2 = this.o1;
                                if (uk5Var2 != null) {
                                }
                                yibVar.setPreview(i2 != 1 && yibVar.i());
                            }
                            e0cVar = e0cVar3;
                            gibVar = gibVar2;
                            sy5Var = null;
                            ttaVar.l(fg6.M0(2131746028, null), z11);
                        }
                    }
                    z3 = false;
                    ft8Var.setShareEnabled(z3);
                    ufb ufbVar252 = this.L1;
                    g99Var.setImageResource((ufbVar252 == null && ufbVar252.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    boolean z112 = false;
                    zibVar.setVisibility(0);
                    e0cVar2.setVisibility(0);
                    ttaVar.setVisibility(0);
                    ttaVar.setTranslationX(0.0f);
                    ufbVar4 = this.L1;
                    if (ufbVar4 != null) {
                    }
                    e0cVar = e0cVar3;
                    gibVar = gibVar2;
                    sy5Var = null;
                    ttaVar.l(fg6.M0(2131746028, null), z112);
                } else {
                    if (ufbVar23.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    ufb ufbVar28 = this.L1;
                    if (ufbVar28.K && ufbVar28.a1 != null && (textureView = zibVar.getTextureView()) != null) {
                        textureView.setDelegate(new aib(this, (byte) 2));
                    }
                    ajbVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            ufb ufbVar242 = this.L1;
            ft8Var.d(4, ufbVar242 != null || ((!ufbVar242.u || ufbVar242.K) && !ufbVar242.v()));
            boolean z102 = j21.a;
            ft8Var.d(3, false);
            if (!this.O1) {
                vdb O12 = qh7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z3 = true;
                ft8Var.setShareEnabled(z3);
                ufb ufbVar2522 = this.L1;
                g99Var.setImageResource((ufbVar2522 == null && ufbVar2522.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                boolean z1122 = false;
                zibVar.setVisibility(0);
                e0cVar2.setVisibility(0);
                ttaVar.setVisibility(0);
                ttaVar.setTranslationX(0.0f);
                ufbVar4 = this.L1;
                if (ufbVar4 != null) {
                }
                e0cVar = e0cVar3;
                gibVar = gibVar2;
                sy5Var = null;
                ttaVar.l(fg6.M0(2131746028, null), z1122);
            }
            z3 = false;
            ft8Var.setShareEnabled(z3);
            ufb ufbVar25222 = this.L1;
            g99Var.setImageResource((ufbVar25222 == null && ufbVar25222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            boolean z11222 = false;
            zibVar.setVisibility(0);
            e0cVar2.setVisibility(0);
            ttaVar.setVisibility(0);
            ttaVar.setTranslationX(0.0f);
            ufbVar4 = this.L1;
            if (ufbVar4 != null) {
            }
            e0cVar = e0cVar3;
            gibVar = gibVar2;
            sy5Var = null;
            ttaVar.l(fg6.M0(2131746028, null), z11222);
        } else {
            e0cVar = e0cVar3;
            gibVar = gibVar2;
            sy5Var = null;
        }
        z2 = true;
        if (i == z2) {
        }
        if (i2 == 2) {
        }
        pf8Var = this.D1;
        if (pf8Var != null) {
        }
        uk5Var = this.n1;
        if (uk5Var != null) {
        }
        z31.e();
        if (ajbVar != null) {
        }
        if (zibVar != 0) {
        }
        oibVar = this.w1;
        if (oibVar != null) {
        }
        uk5Var2 = this.o1;
        if (uk5Var2 != null) {
        }
        yibVar.setPreview(i2 != 1 && yibVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            xib xibVar = this.i0;
            xibVar.setAlpha(1.0f);
            xibVar.setTranslationX(0.0f);
            xibVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        thb thbVar = this.y2;
        if (thbVar != null) {
            thbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        ufb ufbVar = this.L1;
        if (ufbVar != null) {
            if (ufbVar.n) {
                t();
                G();
                r();
            } else if (ufbVar.u) {
                if (ufbVar.K) {
                    this.Y0.t(ufbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        nh9 nh9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new thb(this, (byte) 8);
            }
        }
        ajb ajbVar = this.d1;
        if (ajbVar != null) {
            ajbVar.f.v();
        }
        uc9 uc9Var = this.P0;
        if (uc9Var != null) {
            uc9Var.h();
        }
        byte b = 1;
        gt8 gt8Var = this.p1;
        if (gt8Var != null) {
            vdb O1 = qh7.s1(gt8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(uic.h(O1.a).n);
            gt8Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            gt8Var.c.invalidate();
        }
        oib oibVar = this.w1;
        if (oibVar != null && (nh9Var = oibVar.o0.d) != null) {
            nh9Var.postRunnable(nh9Var.x);
        }
        zib zibVar = this.Y0;
        if (zibVar != null) {
            zibVar.x(0, false);
        }
        ht3 ht3Var = qh7.s1(this.c).O1().w;
        if (ht3Var.c || ht3Var.d) {
            return;
        }
        ht3Var.d = true;
        dt3 dt3Var = new dt3(ht3Var, b);
        gk7 a0 = gk7.a0(ht3Var.a);
        a0.a.b(new we7((Object) a0, z, (Object) dt3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        oib oibVar;
        vib vibVar;
        wib wibVar;
        oib oibVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (oibVar2 = this.w1) != null) {
            oibVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (oibVar = this.w1) != null) {
            oibVar.D0.setLayerType(0, null);
        }
        pf8 pf8Var = this.D1;
        if (pf8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            pf8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            vib vibVar2 = this.s1;
            if (vibVar2 != null) {
                vibVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (vibVar = this.s1) != null) {
            vibVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            vib vibVar3 = this.s1;
            vibVar3.y = null;
            l53 l53Var = vibVar3.f;
            l53Var.M = null;
            l53Var.d = null;
            l53Var.K = false;
            vibVar3.d.setVisibility(8);
            vibVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            wib wibVar2 = this.t1;
            if (wibVar2 != null) {
                wibVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (wibVar = this.t1) == null) {
            return;
        }
        wibVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        wib wibVar3 = this.t1;
        wibVar3.b = null;
        l53 l53Var2 = wibVar3.h;
        l53Var2.M = null;
        l53Var2.d = null;
        l53Var2.K = false;
        wibVar3.e.setVisibility(8);
        wibVar3.setVisibility(8);
    }

    public final void R(ejb ejbVar) {
        py n;
        jjb jjbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (qh7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (jjbVar = this.n) != null && jjbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ul.u3(windowManager, jjbVar, layoutParams);
            windowManager.addView(jjbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = qh7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (ejbVar != null) {
            this.G = ejbVar;
            this.K = ejbVar.a;
            rectF.set(ejbVar.c);
            this.H = ejbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = ul.M(100.0f);
            Point point = ul.q;
            rectF.set(0.0f, M, point.x, ul.M(100.0f) + point.y);
            this.H = ul.M(8.0f);
        }
        cjb cjbVar = this.r;
        cjbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        cjbVar.setTranslationX(0.0f);
        cjbVar.setTranslationY(0.0f);
        cjbVar.b(0.0f);
        cjbVar.setScaleX(1.0f);
        cjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ul.g2(this.b);
        e(1.0f, true, new thb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(djb djbVar, ufb ufbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (qh7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ul.u3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = ufbVar;
        this.P1 = ufbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (djbVar != null) {
            this.G = djbVar;
            this.K = djbVar.a;
            rectF.set(djbVar.c);
            this.H = djbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = ul.M(100.0f);
            Point point = ul.q;
            rectF.set(0.0f, M, point.x, ul.M(100.0f) + point.y);
            this.H = ul.M(8.0f);
        }
        cjb cjbVar = this.r;
        cjbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        cjbVar.setTranslationX(0.0f);
        cjbVar.setTranslationY(0.0f);
        cjbVar.b(0.0f);
        cjbVar.setScaleX(1.0f);
        cjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ul.g2(this.b);
        ufb ufbVar2 = this.L1;
        if (ufbVar2 != null) {
            this.d1.setText(ufbVar2.C0);
        }
        K(new thb(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        sy5 sy5Var;
        byte b = 1;
        zib zibVar = this.Y0;
        if (zibVar != null) {
            zibVar.x(4, true);
        }
        ajb ajbVar = this.d1;
        if (ajbVar != null && (sy5Var = ajbVar.V0) != null) {
            sy5Var.v();
            ajbVar.V0 = null;
        }
        tr8 tr8Var = new tr8((e) new qib(this, (byte) 1), 14, false);
        tr8Var.setOnDismissListener(new dib(this, b));
        tr8Var.show();
    }

    public final void U(djb djbVar, ufb ufbVar) {
        py n;
        jjb jjbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (qh7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (jjbVar = this.n) != null && jjbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ul.u3(windowManager, jjbVar, layoutParams);
            windowManager.addView(jjbVar, layoutParams);
            g0();
        }
        this.L1 = ufbVar;
        qhb.a(i, ufbVar);
        ufb ufbVar2 = this.L1;
        int i2 = (ufbVar2 == null || !ufbVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = ufbVar2 != null && ufbVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = qh7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (djbVar != null) {
            this.G = djbVar;
            this.K = djbVar.a;
            rectF.set(djbVar.c);
            this.H = djbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = ul.M(100.0f);
            Point point = ul.q;
            rectF.set(0.0f, M, point.x, ul.M(100.0f) + point.y);
            this.H = ul.M(8.0f);
        }
        cjb cjbVar = this.r;
        cjbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        cjbVar.setTranslationX(0.0f);
        cjbVar.setTranslationY(0.0f);
        cjbVar.b(0.0f);
        cjbVar.setScaleX(1.0f);
        cjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ul.g2(this.b);
        ufb ufbVar3 = this.L1;
        if (ufbVar3 != null) {
            this.d1.setText(ufbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new thb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        ph9 ph9Var = this.x1;
        if (ph9Var != null) {
            ph9Var.bringToFront();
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
        cdc cdcVar = this.q1;
        if (cdcVar != null) {
            cdcVar.bringToFront();
        }
        pf8 pf8Var = this.D1;
        if (pf8Var != null) {
            pf8Var.bringToFront();
        }
        hf8 hf8Var = this.F1;
        if (hf8Var != null) {
            hf8Var.bringToFront();
        }
        jf8 jf8Var = this.G1;
        if (jf8Var != null) {
            jf8Var.bringToFront();
        }
        gt8 gt8Var = this.p1;
        if (gt8Var != null) {
            gt8Var.bringToFront();
        }
        cd1 cd1Var = this.r1;
        if (cd1Var != null) {
            cd1Var.bringToFront();
        }
    }

    public final void W(ufb ufbVar, boolean z) {
        ufb ufbVar2;
        boolean z2;
        if (ufbVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? ufbVar.O0 : ufbVar.N0;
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
        ul.n0 = true;
        view.draw(canvas);
        ul.n0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        hmc textureView = this.Y0.getTextureView();
        if (ufbVar.K && !ufbVar.u && textureView != null) {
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
        File file2 = ufbVar.Q0;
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
                if4.g(e, true);
            }
        }
        File file3 = ufbVar.P0;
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
                if4.g(e2, true);
            }
        }
        oib oibVar = this.w1;
        if (oibVar != null && oibVar.r0 != null) {
            canvas.save();
            canvas.scale(f, f);
            oib oibVar2 = this.w1;
            oibVar2.i0 = true;
            l38 l38Var = oibVar2.r0;
            l38Var.a = true;
            l38Var.draw(canvas);
            oib oibVar3 = this.w1;
            oibVar3.r0.a = false;
            oibVar3.i0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = ufb.w(this.c, "jpg");
        if (z) {
            ufbVar2 = ufbVar;
            z2 = z;
            Utilities.g.b(new pf7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) ufbVar2, (byte) 22));
        } else {
            ufbVar2 = ufbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                if4.g(e3, true);
            }
        }
        if (!z2) {
            ufbVar2.N0 = w;
        }
        ufbVar2.b1 = createScaledBitmap;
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
        py n;
        ?? r17;
        int i;
        ohb ohbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (ohbVar != null) {
            ohbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        by0 by0Var = by0.E;
        if (z) {
            ms3 ms3Var = this.f1;
            ms3Var.getClass();
            ms3Var.c(fg6.N0("VideoConvertFail"));
            by0Var.a();
            et8 et8Var = this.c1.c;
            int i2 = -this.V1;
            this.V1 = i2;
            ul.C3(i2, et8Var, null);
            return;
        }
        ajb ajbVar = this.d1;
        if (ajbVar != null && ajbVar.o()) {
            by0Var.a();
            ao aoVar = ajbVar.w;
            int i3 = -this.V1;
            this.V1 = i3;
            ul.C3(i3, aoVar, null);
            ajbVar.e();
            return;
        }
        ufb ufbVar = this.L1;
        int i4 = this.c;
        byte b = 0;
        if ((ufbVar == null || (!ufbVar.g && ufbVar.J0 == 0)) && (n = qh7.s1(i4).g0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = qh7.s1(i4).m5();
        b83 b83Var = this.a;
        boolean z2 = true;
        if (ajbVar != null && !this.L1.D0) {
            CharSequence text = ajbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((kub[]) spannable.getSpans(0, text.length(), kub.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new h41(this.n, b83Var).Q(R.raw.voip_invite, 36, ul.P2(fg6.M0(2131744177, null), svb.Xc, 0, new eib(this, (byte) 2), b83Var)).k(true);
                    int i5 = -this.V1;
                    this.V1 = i5;
                    ul.C3(i5, ajbVar, null);
                    return;
                }
            }
        }
        ufb ufbVar2 = this.L1;
        if (ufbVar2.g || ufbVar2.J0 != 0) {
            ufbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            ufbVar2.v0 = qh7.s1(i4).j1(this.O);
        }
        zib zibVar = this.Y0;
        zibVar.x(3, true);
        ohb ohbVar2 = new ohb(this.b, this.L1.I0, b83Var);
        ohbVar2.M0(this.L1.E0);
        ohbVar2.L0(this.L1.v0);
        ohbVar2.v1 = this.N;
        ohbVar2.K1 = new vhb(this, (byte) 15);
        ohbVar2.z0(!this.B0.i());
        ArrayList arrayList = this.J1;
        ohbVar2.I0(arrayList == null ? this.L1.r() : arrayList.size());
        ohbVar2.G0(false);
        CharSequence text2 = ajbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (fgc fgcVar : (fgc[]) ((Spanned) text2).getSpans(0, text2.length(), fgc.class)) {
                if (fgcVar != null) {
                    try {
                        TLRPC.User X1 = qh7.s1(i4).X1(Long.valueOf(Long.parseLong(fgcVar.getURL())));
                        if (X1 != null && !ijc.D(X1) && ijc.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(ijc.p(X1));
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
                        TLObject c2 = qh7.s1(i4).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !ijc.D(user)) {
                                i = i4;
                                if (user.id != 777000 && !ijc.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject c22 = qh7.s1(i8).c2(charSequence2);
                r17 = z4;
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    r17 = z4;
                    if (!user2.bot) {
                        r17 = z4;
                        if (!ijc.D(user2)) {
                            r17 = z4;
                            if (user2.id != 777000) {
                                r17 = z4;
                                if (!ijc.B(user2)) {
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
        ohbVar2.I1 = arrayList2;
        ohbVar2.M1 = new vhb(this, (byte) 16);
        ohbVar2.N1 = new vhb(this, (byte) 17);
        ohbVar2.J1 = new aib(this, (byte) 11);
        this.r0 = ohbVar2;
        ufb ufbVar3 = this.L1;
        if (ufbVar3.K) {
            if (zibVar != null && !ufbVar3.f0 && this.g0 != 2) {
                ufbVar3.e0 = zibVar.getCurrentPosition();
                vhb vhbVar = new vhb(this, (byte) 18);
                ph9 ph9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = zibVar;
                viewArr[r17] = ph9Var;
                viewArr[2] = view;
                zibVar.g(vhbVar, viewArr);
            }
            ohb ohbVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            thb thbVar = new thb(this, (byte) 28);
            if (bitmap != null) {
                ohbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            ohbVar3.R1 = bitmapDrawable;
            ohbVar3.S1 = thbVar;
            os1 os1Var = ohbVar3.h1;
            if (os1Var != null) {
                for (View view2 : os1Var.getViewPages()) {
                    if (view2 instanceof jhb) {
                        jhb jhbVar = (jhb) view2;
                        jhbVar.h(false);
                        jhbVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new dib(this, b));
        this.r0.show();
    }

    public final void Y(fjb fjbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (fjbVar != null) {
            this.G = fjbVar;
            this.K = fjbVar.a;
            rectF.set(fjbVar.c);
            this.H = fjbVar.b;
        } else {
            this.G = null;
            this.K = false;
            float M = ul.M(100.0f);
            Point point = ul.q;
            rectF.set(0.0f, M, point.x, ul.M(100.0f) + point.y);
            this.H = ul.M(8.0f);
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, yt7.w1);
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
                    uo2 uo2Var = new uo2(new ColorDrawable(-14540254), mutate);
                    int M = ul.M(64.0f);
                    int M2 = ul.M(64.0f);
                    uo2Var.e = M;
                    uo2Var.f = M2;
                    this.B0.setCameraThumb(uo2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = svb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, svb.x0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder U2 = ul.U2(fg6.M0(2131746983, null));
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.U = U2;
                        alertDialog$Builder.j(fg6.M0(2131746975, null), new aib(this, (byte) 5));
                        alertDialog$Builder.g(fg6.M0(2131751730, null), null);
                        wdVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, yt7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new thb(this, (byte) 15));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = xx4.a().c;
        fib fibVar = this.A2;
        if (!arrayList.contains(fibVar)) {
            arrayList.add(fibVar);
        }
        int i = this.c;
        yt7.f(i).a(this, yt7.D5);
        yt7.f(i).a(this, yt7.e3);
    }

    public final void b0(Runnable runnable) {
        pib pibVar = this.C0;
        if (pibVar == null || pibVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new vza((Object) this, (Object) this.C0.getTextureView().getBitmap(), (Object) runnable, (byte) 24));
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
        cjb cjbVar = this.r;
        float f = cjbVar.a;
        float f2 = cjbVar.b;
        cjbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new nz1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(n63.h);
        this.k2.addListener(new mib(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new nib(this, (byte) 1)).setListener(new ix((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(n63.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        ct3 ct3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            px4 px4Var = this.N0;
            byte b = 0;
            if (px4Var == null) {
                if (z) {
                    s(false);
                }
                px4Var = this.N0;
                if (px4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (px4Var.V) {
                this.r2 = new whb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            jxa jxaVar = this.p2;
            if (jxaVar != null) {
                jxaVar.d();
                this.p2 = null;
            }
            px4 px4Var2 = this.N0;
            if (px4Var2 == null) {
                if (z) {
                    s(false);
                }
                px4Var2 = this.N0;
                if (px4Var2 == null) {
                    return;
                }
            }
            px4Var2.L = false;
            if (z && (ct3Var = this.O0) != null) {
                ct3Var.a(false);
            }
            cjb cjbVar = this.r;
            if (cjbVar != null) {
                cjbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            jjb jjbVar = this.n;
            float height = z ? 0.0f : (jjbVar.getHeight() - this.N0.h()) + (ul.n * 2.5f);
            jjbVar.getHeight();
            px4 px4Var3 = this.N0;
            px4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                jxa jxaVar2 = new jxa(px4Var3, jxa.p, height);
                this.p2 = jxaVar2;
                jxaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new s32(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new bib(this, b));
                this.o2.addListener(new mib(this, b2));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(n63.h);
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
            if4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // ut7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        py n;
        if (i == yt7.D5) {
            uc9 uc9Var = this.P0;
            if (uc9Var == null || this.W1) {
                return;
            }
            uc9Var.h();
            return;
        }
        if (i == yt7.e3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = qh7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
                    ufb ufbVar = this.L1;
                    if (ufbVar == null || ufbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                vdb O1 = qh7.s1(i3).O1();
                int A = A();
                py n2 = O1.n();
                if (n2 != null) {
                    if (n2.a(O1.a, A)) {
                        ufb ufbVar2 = this.L1;
                        if (ufbVar2 != null) {
                            if (!ufbVar2.g) {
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
        cjb cjbVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            cjbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        yt7.e().k(yt7.l1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new bib(this, b));
        this.F.addListener(new rn4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(n63.h);
        } else if (f > 0.0f || cjbVar.a < ul.M(20.0f)) {
            this.F.setDuration(300L);
            this.F.setInterpolator(new bb4((byte) 1));
        } else if (f >= 0.0f || !this.P) {
            this.F.setDuration(400L);
            this.F.setInterpolator(n63.h);
        } else {
            this.F.setDuration(200L);
            this.F.setInterpolator(n63.h);
            this.P = false;
        }
        this.F.start();
    }

    public final void e0(String str) {
        int i;
        i1c i1cVar = this.F0;
        i1cVar.clearAnimation();
        pib pibVar = this.C0;
        if ((pibVar != null && pibVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(i1cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                i1cVar.setContentDescription(fg6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            i1cVar.setContentDescription(fg6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                i1cVar.setContentDescription(fg6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            i1cVar.setContentDescription(fg6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (i1cVar.n != i) {
            i1cVar.n = i;
            ValueAnimator valueAnimator = i1cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                i1cVar.r = null;
            }
            i1cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(i1cVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        zm2 zm2Var;
        if (z) {
            uk5 uk5Var = this.m1;
            if (uk5Var != null) {
                uk5Var.f(true);
            }
            uk5 uk5Var2 = this.n1;
            if (uk5Var2 != null) {
                uk5Var2.f(true);
            }
            uk5 uk5Var3 = this.l1;
            if (uk5Var3 != null) {
                uk5Var3.f(true);
            }
            uk5 uk5Var4 = this.X0;
            if (uk5Var4 != null) {
                uk5Var4.f(true);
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
        if (z && (zm2Var = this.J0) != null && zm2Var.e) {
            zm2Var.a(false, z2);
        }
        m0(z2);
        hib hibVar = this.R0;
        qk5 qk5Var = this.V0;
        qk5 qk5Var2 = this.U0;
        if (!z2) {
            qk5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            qk5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : ul.M(16.0f));
            qk5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            qk5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : ul.M(16.0f));
            hibVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            hibVar.setTranslationY((z || this.g0 != 0 || H()) ? ul.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qk5Var2, (Property<qk5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(qk5Var2, (Property<qk5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : ul.M(16.0f)), ObjectAnimator.ofFloat(qk5Var, (Property<qk5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(qk5Var, (Property<qk5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : ul.M(16.0f)), ObjectAnimator.ofFloat(hibVar, (Property<hib, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(hibVar, (Property<hib, Float>) property2, (z || this.g0 != 0 || H()) ? ul.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(n63.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        d99 d99Var = this.g1;
        if (d99Var == null) {
            d99 d99Var2 = new d99(R.raw.media_mute_unmute, ul.M(28.0f), ul.M(28.0f), true, null);
            this.g1 = d99Var2;
            d99Var2.G *= 1.5f;
            d99Var = d99Var2;
        }
        this.h1.setAnimation(d99Var);
        d99 d99Var3 = this.g1;
        if (!z2) {
            d99Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (d99Var3.b0 > 20) {
                d99Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
            return;
        }
        int i = d99Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        d99Var3.L(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        ufb ufbVar;
        Runnable runnable2;
        zib zibVar;
        rf8 rf8Var = this.C1;
        if (rf8Var == null || (ufbVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        ufbVar.j |= rf8Var.a();
        ufb ufbVar2 = this.L1;
        rf8 rf8Var2 = this.C1;
        File file = ufbVar2.Z0;
        if (file != null) {
            file.delete();
            ufbVar2.Z0 = null;
        }
        et6 savedFilterState = rf8Var2.getSavedFilterState();
        ufbVar2.a1 = savedFilterState;
        if (ufbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = rf8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = ufbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, ufbVar2.k0 / 2.0f, ufbVar2.l0 / 2.0f);
                    matrix.postRotate(-ufbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    ufbVar2.n0.preScale(ufbVar2.k0 / createBitmap.getWidth(), ufbVar2.l0 / createBitmap.getHeight());
                    ufbVar2.k0 = createBitmap.getWidth();
                    ufbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = ufbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        ufbVar2.Z0.delete();
                    }
                    String k = ufb.k(ufbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    ufbVar2.Z0 = ufb.w(ufbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(ufbVar2.Z0));
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new hg7((Object) ufbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 18));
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
            ufb ufbVar3 = this.L1;
            if (ufbVar3.K || (zibVar = this.Y0) == null) {
                return;
            }
            zibVar.set(ufbVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new mp(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 == null || this.E1 == null) {
            return;
        }
        xib xibVar = this.i0;
        if (xibVar.getMeasuredWidth() <= 0 || xibVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, xibVar.getMeasuredWidth() / 2.0f, xibVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(xibVar.getMeasuredWidth() / xibVar.getMeasuredHeight(), xibVar.getMeasuredHeight() / xibVar.getMeasuredWidth(), xibVar.getMeasuredWidth() / 2.0f, xibVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / xibVar.getMeasuredWidth()) * this.L1.k0, (1.0f / xibVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(xibVar.getMeasuredWidth() / this.L1.i0, xibVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(py pyVar, boolean z) {
        if (this.B2) {
            return;
        }
        rib ribVar = new rib(pyVar.b(), this.c, null, this.b, new qib(this, (byte) 0));
        ribVar.O1 = A();
        ribVar.setOnDismissListener(new sx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        ribVar.show();
    }

    public final void i() {
        kc8 kc8Var;
        if (this.K) {
            xib xibVar = this.i0;
            float left = xibVar.getLeft();
            float top = xibVar.getTop();
            float measuredWidth = xibVar.getMeasuredWidth();
            float measuredHeight = xibVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            cjb cjbVar = this.r;
            rectF.offset(cjbVar.getX(), cjbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            ul.X1(f, rectF2, rectF, rectF3);
            xibVar.setAlpha(this.J);
            xibVar.setTranslationX((rectF3.left - xibVar.getLeft()) - cjbVar.getX());
            xibVar.setTranslationY((rectF3.top - xibVar.getTop()) - cjbVar.getY());
            fjb fjbVar = this.G;
            if (fjbVar != null && (kc8Var = fjbVar.f) != null) {
                kc8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            xibVar.setScaleX(rectF3.width() / xibVar.getMeasuredWidth());
            xibVar.setScaleY(rectF3.height() / xibVar.getMeasuredHeight());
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
            qoc qocVar = this.K0;
            if (z2) {
                qocVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(n63.h).withEndAction(new whb(this, z, (byte) 2)).start();
                return;
            }
            qocVar.clearAnimation();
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
        ufb ufbVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (ufbVar = this.L1) == null) {
            return;
        }
        ufbVar.f();
        this.L1.j |= this.w1.l0();
        ufb ufbVar2 = this.L1;
        ArrayList arrayList = ufbVar2.T0;
        if (arrayList == null) {
            ufbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        oib oibVar = this.w1;
        ufb ufbVar3 = this.L1;
        oibVar.k0(ufbVar3.T0, false, false, false, false, ufbVar3);
        ufb ufbVar4 = this.L1;
        if (!ufbVar4.K) {
            ufbVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        ufb ufbVar5 = this.L1;
        boolean z = ufbVar5.K;
        boolean D = ufbVar5.D();
        this.L1.T0 = new ArrayList();
        oib oibVar2 = this.w1;
        ufb ufbVar6 = this.L1;
        Bitmap k0 = oibVar2.k0(ufbVar6.T0, true, false, false, !z, ufbVar6);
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
        ufb ufbVar7 = this.L1;
        ufbVar7.P0 = null;
        ufbVar7.R0 = null;
        ufbVar7.Q0 = null;
        int i = this.c;
        df4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        ufb ufbVar8 = this.L1;
        ufbVar7.P0 = df4.L(rr5.W(k0, compressFormat, ufbVar8.i0, ufbVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        ufb ufbVar9 = this.L1;
        if (ufbVar9.u) {
            File file4 = ufbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    if4.g(e, true);
                }
                ufbVar9 = this.L1;
                ufbVar9.Y0 = null;
            }
            long j = ufbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = ufbVar9.x0;
                if (drawable == null) {
                    drawable = jt8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = ufb.w(i, "webp");
                    ufb ufbVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(ufbVar10.i0, ufbVar10.j0, Bitmap.Config.ARGB_8888);
                    ufb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            if4.g(e2, true);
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
        ufb ufbVar11 = this.L1;
        if (ufbVar11.u) {
            File file5 = ufbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    if4.g(e3, true);
                }
                ufbVar11 = this.L1;
                ufbVar11.X0 = null;
            }
            if (ufbVar11.u && ufbVar11.K) {
                int i2 = ufbVar11.k0;
                int i3 = ufbVar11.l0;
                u87 j0 = this.w1.j0();
                if (j0 != null) {
                    n87 n87Var = j0.t0;
                    if (n87Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((n87Var.getChildAt(0) instanceof qd2) && (photoImage = ((qd2) n87Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                    RectF rectF = ul.P;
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
                                        this.L1.X0 = ufb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        if4.g(e4, true);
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
            oib oibVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            ufb ufbVar12 = this.L1;
            int i8 = ufbVar12.i0;
            Bitmap k02 = oibVar3.k0(arrayList2, false, true, false, false, ufbVar12);
            ufb ufbVar13 = this.L1;
            df4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            ufb ufbVar14 = this.L1;
            ufbVar13.R0 = df4.L(rr5.W(k02, compressFormat2, ufbVar14.i0, ufbVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.w1.o0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            ufb ufbVar15 = this.L1;
            df4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            ufb ufbVar16 = this.L1;
            ufbVar15.Q0 = df4.L(rr5.W(blurBitmap, compressFormat3, ufbVar16.i0, ufbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        dcd dcdVar = this.W0;
        if (dcdVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                ul.r(runnable);
            }
            eib eibVar = new eib(this, (byte) 0);
            this.f2 = eibVar;
            ul.f3(eibVar, 2000L);
            return;
        }
        if (dcdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            dcdVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                dcdVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(dcdVar, (Property<dcd, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new m8a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                eib eibVar2 = new eib(this, (byte) 1);
                this.f2 = eibVar2;
                ul.f3(eibVar2, 2000L);
            }
        }
    }

    public final void k() {
        ufb ufbVar;
        if (this.w1 == null || (ufbVar = this.L1) == null || !ufbVar.u) {
            return;
        }
        File file = ufbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                if4.g(e, true);
            }
            ufbVar = this.L1;
            ufbVar.W0 = null;
        }
        ufbVar.W0 = ufb.w(this.c, "webp");
        oib oibVar = this.w1;
        ufb ufbVar2 = this.L1;
        Bitmap k0 = oibVar.k0(ufbVar2.T0, false, false, true, this.P1 != 1, ufbVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            if4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                if4.g(e3, true);
            }
            this.L1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        ohb ohbVar = this.r0;
        if (ohbVar != null) {
            ohbVar.dismiss();
            this.r0 = null;
        }
        ohb ohbVar2 = new ohb(this.b, 86400, this.a);
        ohbVar2.K0();
        ohbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? qh7.s1(this.c).j1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        ohbVar2.L0(inputPeer);
        ohbVar2.v1 = this.N;
        ohbVar2.K1 = new vhb(this, (byte) 19);
        ohbVar2.z0(false);
        ohbVar2.I0(1);
        ohbVar2.G0(false);
        ohbVar2.M1 = new vhb(this, (byte) 20);
        ohbVar2.J1 = new aib(this, (byte) 12);
        this.r0 = ohbVar2;
        ohbVar2.show();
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
        vib vibVar;
        float f2;
        int i2;
        wib wibVar;
        int i3;
        float f3;
        ufb ufbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        jf8 jf8Var;
        hf8 hf8Var;
        ImageView imageView2;
        int i6;
        ufb ufbVar2;
        oib oibVar;
        oib oibVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        ajb ajbVar = this.d1;
        if (i != -1 && ajbVar != null && ajbVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        tta ttaVar = this.q0;
        e0c e0cVar = this.a1;
        ms3 ms3Var = this.f1;
        sn4 sn4Var = this.o0;
        e91 e91Var = this.k1;
        g99 g99Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                sn4Var.setVisibility(0);
                ajbVar.setVisibility(0);
                oib oibVar3 = this.w1;
                if (oibVar3 != null) {
                    oibVar3.x0(null, true);
                }
                ms3Var.setVisibility(0);
                ufb ufbVar3 = this.L1;
                if (ufbVar3 == null || !ufbVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                ttaVar.setVisibility(0);
                if (this.P1 == 1) {
                    g99Var.setVisibility(0);
                    e91Var.setVisibility(0);
                } else {
                    ufb ufbVar4 = this.L1;
                    if (ufbVar4 != null && !TextUtils.isEmpty(ufbVar4.y)) {
                        g99Var.setVisibility(8);
                        e91Var.setVisibility(0);
                    }
                }
                e0cVar.setVisibility(0);
            }
            if (i == 0 && (oibVar2 = this.w1) != null) {
                oibVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (oibVar = this.w1) != null) {
                oibVar.D0.setLayerType(2, null);
            }
            oib oibVar4 = this.w1;
            if (oibVar4 != null) {
                oibVar4.o1.b(i != 0);
            }
            ajbVar.M.b(i != -1);
            z31.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            pf8 pf8Var = this.D1;
            if (pf8Var != null) {
                pf8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            jjb jjbVar = this.n;
            zib zibVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    vib vibVar2 = new vib(this, activity, zibVar);
                    this.s1 = vibVar2;
                    jjbVar.addView(vibVar2.d);
                    jjbVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                ufb ufbVar5 = this.L1;
                if (ufbVar5 != null) {
                    this.s1.setEntry(ufbVar5);
                }
            } else if (i7 == 3) {
                zibVar.a();
                vib vibVar3 = this.s1;
                if (vibVar3 != null) {
                    vibVar3.a.setCropEditorDrawing(vibVar3);
                    vibVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    wib wibVar2 = new wib(this, activity, zibVar);
                    this.t1 = wibVar2;
                    jjbVar.addView(wibVar2.e);
                    jjbVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                zibVar.a();
                wib wibVar3 = this.t1;
                if (wibVar3 != null) {
                    wibVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        rf8 rf8Var = this.C1;
        boolean z4 = rf8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            rf8 rf8Var2 = this.C1;
            this.w2 = rf8Var2;
            FrameLayout toolsView = rf8Var2 != null ? rf8Var2.getToolsView() : null;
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
            if (i7 == 1 && rf8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(rf8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, ul.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(sn4Var, (Property<sn4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.w1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -ul.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property2, ul.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -ul.M(32.0f), f));
                } else if (i7 == 0 && this.w1 != null) {
                    this.w2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(sn4Var, (Property<sn4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -ul.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, ul.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -ul.M(32.0f)));
                }
                vibVar = this.s1;
                if (vibVar == null) {
                    w53 w53Var = vibVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(w53Var, (Property<w53, Float>) property5, 0.0f, 1.0f));
                        w53 w53Var2 = this.s1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(w53Var2, (Property<w53, Float>) property6, ul.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property6, ul.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new bib(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(w53Var, (Property<w53, Float>) property7, 1.0f, 0.0f));
                            w53 w53Var3 = this.s1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(w53Var3, (Property<w53, Float>) property8, f, ul.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property8, f, ul.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.s1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new bib(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                wibVar = this.t1;
                if (wibVar != null) {
                    w53 w53Var4 = wibVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(w53Var4, (Property<w53, Float>) property9, fArr));
                        w53 w53Var5 = this.t1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = ul.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(w53Var5, (Property<w53, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.t1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = ul.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.t1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new bib(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(w53Var4, (Property<w53, Float>) property11, fArr6));
                        w53 w53Var6 = this.t1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = ul.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(w53Var6, (Property<w53, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.t1.r;
                        float M2 = ul.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.t1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new bib(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(g99Var, (Property<g99, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((ufbVar = this.L1) == null || TextUtils.isEmpty(ufbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(ms3Var, (Property<ms3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (ufbVar2 = this.L1) != null && ufbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(ttaVar, (Property<tta, Float>) property13, fArr12));
                        xib xibVar = this.i0;
                        if (i == i4) {
                            xibVar.setPivotY(xibVar.getMeasuredHeight() * 0.2f);
                            i5 = ul.M(164.0f);
                        } else if (i == 0) {
                            xibVar.setPivotY(xibVar.getMeasuredHeight() * 0.6f);
                            i5 = ul.M(40.0f);
                        } else if (i == 2) {
                            xibVar.setPivotY(f);
                            i5 = e0cVar.getContentHeight() + ul.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (xibVar.getHeight() - ((int) xibVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(xibVar, (Property<xib, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(xibVar, (Property<xib, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(xibVar, (Property<xib, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        jf8Var = this.G1;
                        if (jf8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(jf8Var, (Property<jf8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        hf8Var = this.F1;
                        if (hf8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(hf8Var, (Property<hf8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(ajbVar, (Property<ajb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        zfb zfbVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(zfbVar, (Property<zfb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(zfbVar, (Property<zfb, Float>) property14, (i != -1 || i == 2) ? f5 : ul.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? ul.M(68.0f) : ul.M(64.0f) + (-(ul.M(12.0f) + ajbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - ul.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(g99Var, (Property<g99, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(ms3Var, (Property<ms3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new nib(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (e0cVar != null) {
                            ufb ufbVar6 = this.L1;
                            boolean z5 = (ufbVar6 == null || !ufbVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (e0cVar.k0 != z5 || !z2) {
                                e0cVar.k0 = z5;
                                if (!z2) {
                                    e0cVar.j0.f(z5, true);
                                }
                                e0cVar.invalidate();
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
                        this.s2.setInterpolator(n63.h);
                        this.s2.addListener(new px0(this, i7, i, (byte) 4));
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
                arrayList.add(ObjectAnimator.ofFloat(g99Var, (Property<g99, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((ufbVar = this.L1) == null || TextUtils.isEmpty(ufbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(ms3Var, (Property<ms3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(ttaVar, (Property<tta, Float>) property13, fArr122));
                xib xibVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(xibVar2, (Property<xib, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(xibVar2, (Property<xib, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                jf8Var = this.G1;
                if (jf8Var != null) {
                }
                hf8Var = this.F1;
                if (hf8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(ajbVar, (Property<ajb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                zfb zfbVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(zfbVar2, (Property<zfb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(zfbVar2, (Property<zfb, Float>) property142, (i != -1 || i == 2) ? f5 : ul.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? ul.M(68.0f) : ul.M(64.0f) + (-(ul.M(12.0f) + ajbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - ul.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(g99Var, (Property<g99, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(ms3Var, (Property<ms3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (e0cVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        vibVar = this.s1;
        if (vibVar == null) {
        }
        wibVar = this.t1;
        if (wibVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(g99Var, (Property<g99, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((ufbVar = this.L1) == null || TextUtils.isEmpty(ufbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(ms3Var, (Property<ms3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(ttaVar, (Property<tta, Float>) property132, fArr1222));
        xib xibVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(xibVar22, (Property<xib, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(xibVar22, (Property<xib, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        jf8Var = this.G1;
        if (jf8Var != null) {
        }
        hf8Var = this.F1;
        if (hf8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(ajbVar, (Property<ajb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        zfb zfbVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(zfbVar22, (Property<zfb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(zfbVar22, (Property<zfb, Float>) property1422, (i != -1 || i == 2) ? f5 : ul.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? ul.M(68.0f) : ul.M(64.0f) + (-(ul.M(12.0f) + ajbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - ul.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(g99Var, (Property<g99, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(ms3Var, (Property<ms3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (e0cVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        q66 q66Var = this.E;
        if (q66Var != null) {
            q66Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        pib pibVar;
        byte b = this.g0;
        zm2 zm2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !zm2Var.e && !H(), z);
        yib yibVar = this.B0;
        boolean i = yibVar.i();
        an2 an2Var = this.H0;
        an2Var.setSelected(i);
        c0(this.o0, zm2Var == null || !zm2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || zm2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (pibVar = this.C0) == null || !pibVar.a || zm2Var.e || yibVar.i()) ? false : true, z);
        c0(an2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || zm2Var.e) ? false : true, z);
        c0(this.I0, zm2Var.e, z);
        this.P0.e(z, yibVar.i() ? yibVar.getFilledProgress() : 0.0f);
        boolean z3 = zm2Var.e;
        uk5 uk5Var = this.o1;
        if (z3) {
            uk5Var.w();
        } else {
            uk5Var.f(true);
        }
        f(this.b2, z);
        ul.R3(this.T0, this.P1 == -1 && this.g0 == 0, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z2 = true;
        }
        ul.R3(this.S0, z2, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = qh7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = qh7.e1().getFloat("frontflash_warmth", 0.9f);
            un4 un4Var = this.s;
            un4Var.o = f;
            un4Var.n = un4.f(f);
            un4Var.g();
            un4Var.p = qh7.e1().getFloat("frontflash_intensity", 1.0f);
            un4Var.i();
        }
    }

    public final void n0() {
        i1c i1cVar = this.I0;
        i1cVar.setTranslationX(-0.0f);
        float alpha = (i1cVar.getAlpha() * ul.M(46.0f)) + 0.0f;
        j1c j1cVar = this.G0;
        j1cVar.setTranslationX(-alpha);
        float alpha2 = (j1cVar.getAlpha() * ul.M(46.0f)) + alpha;
        an2 an2Var = this.H0;
        an2Var.setTranslationX(-alpha2);
        float alpha3 = (an2Var.getAlpha() * ul.M(46.0f)) + alpha2;
        i1c i1cVar2 = this.F0;
        i1cVar2.setTranslationX(-alpha3);
        float alpha4 = (i1cVar2.getAlpha() * ul.M(46.0f)) + alpha3;
        sn4 sn4Var = this.o0;
        sn4Var.setTranslationX(0.0f);
        zw zwVar = this.J0.a;
        zwVar.setPadding((int) ((sn4Var.getAlpha() * ul.M(46.0f)) + 0.0f + ul.M(8.0f)), 0, (int) (alpha4 + ul.M(8.0f)), 0);
        zwVar.invalidate();
    }

    public final void o() {
        pib pibVar = this.C0;
        if (pibVar == null || pibVar.getTextureView() == null) {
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
                f += ul.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.d2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        d99 d99Var = this.i1;
        if (d99Var != null) {
            int[] iArr = d99Var.e;
            ufb ufbVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (ufbVar == null || !ufbVar.y0) ? 0 : iArr[0] - 1;
                d99Var.J(i2, false, true);
                this.i1.L(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (ufbVar != null && ufbVar.y0) {
                i = iArr[0];
            }
            d99Var.L(i);
            d99 d99Var2 = this.i1;
            if (d99Var2 != null) {
                d99Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            ohb ohbVar = this.r0;
            if (ohbVar != null) {
                ohbVar.dismiss();
                this.r0 = null;
            }
            ufb ufbVar = this.L1;
            long j = 0;
            byte b = 0;
            if (ufbVar != null && !ufbVar.h) {
                if ((this.w && ufbVar.g) || ufbVar.b != 0) {
                    ufbVar.j = false;
                }
                ufbVar.i(false);
            }
            this.L1 = null;
            jkc jkcVar = this.S;
            zib zibVar = this.Y0;
            if (jkcVar == null || zibVar == null) {
                if (zibVar != null && !z) {
                    zibVar.set(null);
                }
                e(0.0f, z, new thb(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                xx4.a().c(this.A2);
                int i = this.c;
                yt7.f(i).n(this, yt7.D5);
                yt7.f(i).n(this, yt7.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            inc incVar = zibVar.E;
            if (incVar != null) {
                incVar.f0();
                zibVar.E.l0();
                zibVar.E = null;
            }
            inc incVar2 = zibVar.y;
            if (incVar2 != null) {
                j = incVar2.S();
                zibVar.y.f0();
                zibVar.y.l0();
                zibVar.y = null;
            }
            inc incVar3 = zibVar.e;
            if (incVar3 != null) {
                j = incVar3.S();
                zibVar.e.f0();
                zibVar.e.l0();
                zibVar.e = null;
            }
            jkcVar.a(Long.valueOf(j), new whb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        thb thbVar = new thb(this, (byte) 3);
        oib oibVar = this.w1;
        ufb ufbVar = this.L1;
        if (oibVar == null || ufbVar == null) {
            thbVar.run();
            return;
        }
        ufbVar.f();
        boolean l0 = oibVar.l0();
        boolean z = oibVar.o0.getPainting().E;
        Utilities.g.b(new fda(this, oibVar, ufbVar.i0, ufbVar.j0, ufbVar, z, l0, thbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new pib(this, activity, qh7.e1().getBoolean("stories_camera", false));
        uc9 uc9Var = this.P0;
        if (uc9Var != null) {
            uc9Var.h0 = 0.0f;
            uc9Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new aib(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : ul.M(46.0f));
        this.B0.setCameraView(this.C0);
        if (qh7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            qh7.e1().edit().putInt("storyhint2", qh7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!iu3.g0(this.C0.getContext()) || !qh7.e1().getBoolean("dualcam", iu3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && qh7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        md1 md1Var = this.D0;
        if (md1Var == null) {
            md1Var = new md1(activity, new vhb(this, (byte) 4));
            this.D0 = md1Var;
        }
        md1Var.a(this.C0);
        f1a f1aVar = this.E0;
        if (f1aVar != null) {
            yib yibVar = this.B0;
            Object blurRenderNode = yibVar.getBlurRenderNode();
            f1aVar.G = yibVar;
            f1aVar.H = blurRenderNode;
            f1aVar.invalidate();
        }
    }

    public final boolean q0() {
        pib pibVar;
        if ((!this.Q1 && !this.R1) || (pibVar = this.C0) == null || !pibVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        ufb ufbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (ufbVar = this.L1) == null) {
            return;
        }
        boolean z = ufbVar.K;
        byte b = 1;
        zib zibVar = this.Y0;
        if (z) {
            bitmap = null;
        } else {
            if (ufbVar.Z0 == null) {
                q = zibVar.getPhotoBitmap();
            } else {
                aib aibVar = new aib(this, (byte) 4);
                Point point = ul.q;
                q = ufb.q(aibVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            hmc textureView = zibVar.getTextureView();
            int orientation = zibVar.getOrientation();
            ufb ufbVar2 = this.L1;
            rf8 rf8Var = new rf8(this.b, textureView, bitmap, null, orientation, ufbVar2 != null ? ufbVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = rf8Var;
            this.r.addView(rf8Var);
            pf8 pf8Var = this.D1;
            if (pf8Var != null) {
                pf8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            zibVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            hf8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            xib xibVar = this.i0;
            if (blurControl != null) {
                xibVar.addView(blurControl);
            }
            jf8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                xibVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new uhb(this, b));
            this.C1.getCancelTextView().setOnClickListener(new uhb(this, (byte) 2));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(ul.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        px4 px4Var = this.N0;
        yib yibVar = this.B0;
        if (px4Var != null) {
            boolean z2 = yibVar != null && yibVar.i();
            px4 px4Var2 = this.N0;
            if (z2 == px4Var2.Q) {
                return;
            } else {
                px4Var = px4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (px4Var != null) {
            v();
        }
        px4 px4Var3 = new px4(this, this.c, this.b, this.a, this.n2, z, !z, yibVar != null && yibVar.i());
        this.N0 = px4Var3;
        px4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(yibVar.i());
        this.N0.setMaxCount(Math.min(10, vm2.b() - yibVar.getFilledCount()));
        this.N0.setOnBackClickListener(new thb(this, (byte) 17));
        byte b = 2;
        this.N0.setOnSelectListener(new jq2(this, z, b));
        this.N0.setOnSelectMultipleListener(new am6(this, b));
        k96 k96Var = this.m2;
        if (k96Var != null) {
            ds0 ds0Var = this.N0.e;
            ds0Var.B = k96Var;
            ds0Var.k0();
        }
        this.n.addView(this.N0, n0f.e(-1, -1, yt7.D1));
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
        ufb ufbVar;
        zib zibVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ph9 renderView;
        xib xibVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        zib zibVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = zibVar2.getPaintSize();
        ufb ufbVar2 = this.L1;
        Bitmap decodeFile = (ufbVar2 == null || !(ufbVar2.c || ufbVar2.g || this.I1 != null) || (file2 = ufbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        ufb ufbVar3 = this.L1;
        boolean z6 = false;
        if (ufbVar3 == null || (!(ufbVar3.c || ufbVar3.g || this.I1 != null) || (file = ufbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                xib xibVar2 = this.i0;
                int measuredWidth = xibVar2.getMeasuredWidth();
                int measuredHeight = xibVar2.getMeasuredHeight();
                ufbVar = this.L1;
                if (ufbVar != null || ufbVar.M) {
                    zibVar = zibVar2;
                    z2 = false;
                } else {
                    zibVar = zibVar2;
                    z2 = true;
                }
                File file3 = ufbVar != null ? null : ufbVar.L;
                if (ufbVar == null && ufbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (ufbVar != null || ufbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = zibVar.getOrientation();
                ufb ufbVar4 = this.L1;
                ArrayList arrayList = ufbVar4 != null ? ufbVar4.T0 : null;
                us6 us6Var = new us6();
                r10 r10Var = this.t0;
                zib zibVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                oib oibVar = new oib(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, ufbVar4, measuredWidth, measuredHeight, us6Var, this.s0, this.a, r10Var, zibVar3);
                this.w1 = oibVar;
                ufb ufbVar5 = this.L1;
                oibVar.setHasAudio(ufbVar5 == null && ufbVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    xibVar = xibVar2;
                    xibVar.addView(this.x1);
                } else {
                    xibVar = xibVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    xibVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    xibVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    xibVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    xibVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new thb(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new thb(this, (byte) 14));
                oib oibVar2 = this.w1;
                oibVar2.r0.setVisibility(0);
                oibVar2.o0.setVisibility(0);
                oibVar2.p0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        xib xibVar22 = this.i0;
        int measuredWidth2 = xibVar22.getMeasuredWidth();
        int measuredHeight2 = xibVar22.getMeasuredHeight();
        ufbVar = this.L1;
        if (ufbVar != null) {
        }
        zibVar = zibVar2;
        z2 = false;
        if (ufbVar != null) {
        }
        if (ufbVar == null) {
        }
        z3 = false;
        if (ufbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = zibVar.getOrientation();
        ufb ufbVar42 = this.L1;
        ArrayList arrayList2 = ufbVar42 != null ? ufbVar42.T0 : null;
        us6 us6Var2 = new us6();
        r10 r10Var2 = this.t0;
        zib zibVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        oib oibVar3 = new oib(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, ufbVar42, measuredWidth2, measuredHeight2, us6Var2, this.s0, this.a, r10Var2, zibVar32);
        this.w1 = oibVar3;
        ufb ufbVar52 = this.L1;
        oibVar3.setHasAudio(ufbVar52 == null && ufbVar52.y != null);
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
        this.w1.setOnDoneButtonClickedListener(new thb(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new thb(this, (byte) 14));
        oib oibVar22 = this.w1;
        oibVar22.r0.setVisibility(0);
        oibVar22.o0.setVisibility(0);
        oibVar22.p0.setVisibility(0);
    }

    public final void u(boolean z) {
        md1 md1Var = this.D0;
        if (md1Var != null) {
            md1Var.f = null;
            Utilities.e.a((o59) md1Var.h);
            this.D0 = null;
            yib yibVar = this.B0;
            if (yibVar != null) {
                yibVar.c.b(null);
            }
        }
        f1a f1aVar = this.E0;
        if (f1aVar != null) {
            f1aVar.G = null;
            f1aVar.H = null;
            f1aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new thb(this, (byte) 9));
                return;
            }
            b0(new thb(this, (byte) 10));
            this.C0.destroy(true, null);
            ul.D2(this.C0);
            yib yibVar2 = this.B0;
            if (yibVar2 != null) {
                yibVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        px4 px4Var = this.N0;
        if (px4Var == null) {
            return;
        }
        this.n.removeView(px4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        jxa jxaVar = this.p2;
        if (jxaVar != null) {
            jxaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        rf8 rf8Var = this.C1;
        if (rf8Var == null) {
            return;
        }
        rf8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        xib xibVar = this.i0;
        if (textureView != null) {
            xibVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        hf8 hf8Var = this.F1;
        if (hf8Var != null) {
            xibVar.removeView(hf8Var);
            this.F1 = null;
        }
        jf8 jf8Var = this.G1;
        if (jf8Var != null) {
            xibVar.removeView(jf8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        oib oibVar = this.w1;
        if (oibVar != null) {
            oibVar.r0.removeAllViews();
            oib oibVar2 = this.w1;
            ld1 ld1Var = oibVar2.K1;
            if (ld1Var != null) {
                ld1Var.b.c();
                md1 md1Var = ld1Var.c;
                if (md1Var != null) {
                    md1Var.e();
                    ld1Var.c = null;
                }
            }
            oibVar2.o0.h();
            oibVar2.r0.setVisibility(8);
            oibVar2.q0.setVisibility(8);
            oibVar2.e0.postRunnable(new hl6((byte) 12));
            f38 f38Var = oibVar2.O1;
            if (f38Var != null) {
                f38Var.dismiss();
            }
            oo2 oo2Var = oibVar2.t1;
            if (oo2Var != null) {
                oo2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            ph9 ph9Var = this.x1;
            xib xibVar = this.i0;
            if (ph9Var != null) {
                xibVar.removeView(ph9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                xibVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                xibVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                xibVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                xibVar.removeView(view4);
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
