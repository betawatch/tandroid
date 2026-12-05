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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class bjb implements nt7 {
    public static bjb H2;
    public rm2 A0;
    public View A1;
    public final whb A2;
    public final pib B0;
    public View B1;
    public boolean B2;
    public gib C0;
    public kf8 C1;
    public boolean C2;
    public hd1 D0;
    public final if8 D1;
    public boolean D2;
    public final l66 E;
    public final u0a E0;
    public TextureView E1;
    public lib E2;
    public ValueAnimator F;
    public final b1c F0;
    public af8 F1;
    public float F2;
    public wib G;
    public final c1c G0;
    public cf8 G1;
    public ValueAnimator G2;
    public float H;
    public final wm2 H0;
    public File H1;
    public final RectF I;
    public final b1c I0;
    public ArrayList I1;
    public float J;
    public final vm2 J0;
    public ArrayList J1;
    public boolean K;
    public final joc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public lfb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public jx4 N0;
    public long N1;
    public long O;
    public ys3 O0;
    public boolean O1;
    public boolean P;
    public final lc9 P0;
    public int P1;
    public final co Q;
    public final b61 Q0;
    public boolean Q1;
    public Runnable R;
    public final yhb R0;
    public boolean R1;
    public ckc S;
    public final rn4 S0;
    public boolean S1;
    public int T;
    public final rn4 T0;
    public boolean T1;
    public int U;
    public final kk5 U0;
    public float U1;
    public int V;
    public final kk5 V0;
    public int V1;
    public boolean W;
    public final xbd W0;
    public boolean W1;
    public boolean X;
    public final ok5 X0;
    public boolean X1;
    public boolean Y;
    public final qib Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final w73 a;
    public int a0;
    public final xzb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final aoc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final ys8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final rib d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final xhb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final is3 f1;
    public Runnable f2;
    public byte g0;
    public u89 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final x89 h1;
    public xdb h2;
    public final oib i0;
    public u89 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final z81 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final ok5 l1;
    public boolean l2;
    public final qfb m0;
    public final ok5 m1;
    public f96 m2;
    public final ajb n;
    public final FrameLayout n0;
    public final ok5 n1;
    public ms6 n2;
    public final rn4 o0;
    public final ok5 o1;
    public ValueAnimator o2;
    public final a9a p0;
    public final zs8 p1;
    public axa p2;
    public final gta q0;
    public final xcc q1;
    public Boolean q2;
    public final tib r;
    public fhb r0;
    public xc1 r1;
    public mhb r2;
    public final tn4 s;
    public final rm0 s0;
    public mib s1;
    public AnimatorSet s2;
    public final m10 t0;
    public nib t1;
    public boolean t2;
    public final fx8 u0;
    public final xzb u1;
    public int u2;
    public boolean v0;
    public final b61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public fib w1;
    public xib w2;
    public long x;
    public String x0;
    public eh9 x1;
    public boolean x2;
    public sib y;
    public TLRPC.InputPeer y0;
    public View y1;
    public khb y2;
    public dhb z0;
    public View z1;
    public en3 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [whb] */
    public bjb(Activity activity, int i) {
        w73 w73Var = new w73();
        this.a = w73Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new co((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new dhb();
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
        bib bibVar = new bib(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new qx4() { // from class: whb
            @Override // qx4
            public final void a(nx4 nx4Var, int[] iArr) {
                lc9 lc9Var = bjb.this.P0;
                if (lc9Var != null) {
                    lc9Var.h();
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
        pl.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        ajb ajbVar = new ajb(this, activity);
        this.n = ajbVar;
        byte b = 7;
        qhb qhbVar = new qhb(this, b);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(ajbVar, qhbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        tn4 tn4Var = new tn4(activity, windowManager, this.n, layoutParams);
        this.s = tn4Var;
        tn4Var.a(new jib(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        ajb ajbVar2 = this.n;
        tib tibVar = new tib(this, activity);
        this.r = tibVar;
        ajbVar2.addView(tibVar);
        tib tibVar2 = this.r;
        oib oibVar = new oib(this, activity);
        this.i0 = oibVar;
        tibVar2.addView(oibVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new rm0(this.i0);
        this.t0 = new m10();
        tib tibVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        tibVar3.addView(frameLayout);
        tib tibVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        tibVar4.addView(frameLayout2);
        tib tibVar5 = this.r;
        qfb qfbVar = new qfb((byte) 1, activity, this);
        this.m0 = qfbVar;
        tibVar5.addView(qfbVar);
        byte b2 = 8;
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        tib tibVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        tibVar6.addView(frameLayout3);
        u31.a(this.n, new oz((byte) 16));
        pib pibVar = new pib(this, activity, this.s0, this.r, w73Var);
        this.B0 = pibVar;
        ajb ajbVar3 = this.n;
        Objects.requireNonNull(ajbVar3);
        byte b3 = 13;
        pibVar.setCancelGestures(new icb(ajbVar3, b3));
        this.B0.setResetState(new khb(this, (byte) 21));
        this.i0.addView(this.B0, j0f.e(-1, -1, rt7.D1));
        this.B0.setOnClickListener(new shb(this, b3));
        oib oibVar2 = this.i0;
        boolean z = this.K;
        oibVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        oib oibVar3 = this.i0;
        float M = pl.M(12.0f);
        gj gjVar = ppc.a;
        oibVar3.setOutlineProvider(new npc(0, M));
        this.i0.setClipToOutline(true);
        khb khbVar = new khb(this, (byte) 22);
        if8 if8Var = new if8(activity);
        if8Var.a = new TextPaint(1);
        if8Var.b = new TextPaint(1);
        j63 j63Var = j63.h;
        if8Var.s = new um(if8Var, 0L, 350L, j63Var);
        if8Var.J = new s58(if8Var, (byte) 15);
        if8Var.y = khbVar;
        this.D1 = if8Var;
        qib qibVar = new qib(this, activity, this.s0, this.t0);
        this.Y0 = qibVar;
        qibVar.setCollageView(this.B0);
        qib qibVar2 = this.Y0;
        qibVar2.w = new khb(this, (byte) 23);
        qibVar2.setOnTapListener(new khb(this, (byte) 24));
        this.Y0.setVisibility(8);
        qib qibVar3 = this.Y0;
        qibVar3.O = new khb(this, (byte) 25);
        this.i0.addView(qibVar3, j0f.e(-1, -1, rt7.D1));
        this.i0.addView(this.D1, j0f.e(-1, -1, rt7.D1));
        ajb ajbVar4 = this.n;
        rib ribVar = new rib(this, activity, ajbVar4, ajbVar4, this.r, w73Var, this.s0);
        this.d1 = ribVar;
        ribVar.setAccount(i);
        this.d1.setUiBlurBitmap(new rla((byte) 19));
        u31.a(this.m0, new ty(this, (byte) 21));
        this.d1.setOnHeightUpdate(new lhb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new lhb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new lhb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new lhb(this, b));
        fx8 fx8Var = new fx8((byte) 12, activity, this);
        this.u0 = fx8Var;
        this.r.addView(fx8Var);
        xzb xzbVar = new xzb(activity, this.r, this.i0, w73Var, this.s0);
        this.a1 = xzbVar;
        xzbVar.setOnTimelineClick(new khb(this, (byte) 17));
        this.a1.setOnHeightChange(new khb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, j0f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        aoc aocVar = new aoc(activity);
        this.b1 = aocVar;
        aocVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, j0f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, j0f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, j0f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        xzb xzbVar2 = new xzb(activity, this.r, this.i0, w73Var, this.s0);
        this.u1 = xzbVar2;
        xzbVar2.Y0 = true;
        xzbVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, j0f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        xhb xhbVar = new xhb(this, activity, w73Var, this.s0);
        this.e1 = xhbVar;
        xhbVar.setVisibility(8);
        this.m0.addView(this.e1, j0f.e(-1, -2, 85));
        rn4 rn4Var = new rn4(activity);
        this.o0 = rn4Var;
        rn4Var.setContentDescription(ag6.M0(2131754874, null));
        rn4 rn4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        rn4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        rn4 rn4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        rn4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(lvb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new shb(this, (byte) 2));
        this.j0.addView(this.o0, j0f.e(56, 56, 51));
        this.s.a(this.o0);
        a9a a9aVar = new a9a(activity, i);
        this.p0 = a9aVar;
        a9aVar.a(false, false);
        this.p0.setOnClickListener(new o39(this, activity, (byte) 29));
        this.j0.addView(this.p0, j0f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        gta gtaVar = new gta(activity);
        this.q0 = gtaVar;
        gtaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(pl.o());
        this.q0.l(ag6.M0(2131746027, null), false);
        this.q0.getPaint().setShadowLayer(pl.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(pl.M(144.0f));
        this.j0.addView(this.q0, j0f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, j0f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        lhb lhbVar = new lhb(this, b2);
        ajb ajbVar5 = this.n;
        is3 is3Var = new is3(activity);
        is3Var.x = true;
        is3Var.y = true;
        is3Var.h = lhbVar;
        is3Var.a = i;
        is3Var.b = ajbVar5;
        is3Var.setScaleType(scaleType);
        is3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        is3Var.setBackground(lvb.f0(553648127, 1, -1));
        is3Var.setVisibility(8);
        is3Var.setAlpha(0.0f);
        is3Var.setOnClickListener(new kj3(is3Var, (byte) 4));
        is3Var.f = new sj2(pl.M(18.0f), pl.M(2.0f), -1);
        is3Var.d();
        this.f1 = is3Var;
        ok5 ok5Var = new ok5(activity, 1);
        ok5Var.o(1.0f, -71.0f);
        ok5Var.d = 2000L;
        ok5Var.V = false;
        ok5Var.I.r(true, false);
        this.l1 = ok5Var;
        ok5Var.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        this.j0.addView(this.l1, j0f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        x89 x89Var = new x89(activity);
        this.h1 = x89Var;
        x89Var.setScaleType(scaleType);
        x89 x89Var2 = this.h1;
        lfb lfbVar = this.L1;
        x89Var2.setImageResource((lfbVar == null || !lfbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(lvb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new shb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        z81 z81Var = new z81(activity);
        this.k1 = z81Var;
        z81Var.setBackground(lvb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new shb(this, (byte) 4));
        this.k0.addView(this.k1, j0f.r(46, 56, 53));
        this.k0.addView(this.h1, j0f.r(46, 56, 53));
        this.k0.addView(this.f1, j0f.e(46, 56, 53));
        b1c b1cVar = new b1c(activity);
        this.F0 = b1cVar;
        b1cVar.setBackground(lvb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new shb(this, (byte) 5));
        this.F0.setOnLongClickListener(new mt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, j0f.e(56, 56, 53));
        c1c c1cVar = new c1c(activity);
        this.G0 = c1cVar;
        c1cVar.setContentDescription(ag6.M0(2131754882, null));
        this.G0.setOnClickListener(new shb(this, (byte) 6));
        boolean g0 = eu3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, j0f.e(56, 56, 53));
        wm2 wm2Var = new wm2(activity);
        this.H0 = wm2Var;
        wm2Var.setContentDescription(ag6.M0(2131754891, null));
        this.H0.setBackground(lvb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (rm2) rm2.a().get(6);
        }
        this.H0.setOnClickListener(new shb(this, (byte) 7));
        this.H0.a(new sm2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, j0f.e(56, 56, 53));
        b1c b1cVar2 = new b1c(activity);
        this.I0 = b1cVar2;
        b1cVar2.setContentDescription(ag6.M0(2131754890, null));
        this.I0.setBackground(lvb.f0(553648127, 1, -1));
        this.I0.a(new sm2(new rm2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new shb(this, b2));
        this.s.a(this.I0);
        this.j0.addView(this.I0, j0f.e(56, 56, 53));
        vm2 vm2Var = new vm2(activity, this.s);
        this.J0 = vm2Var;
        vm2Var.a.z0(6);
        this.J0.setSelected((rm2) null);
        this.J0.setOnLayoutClick(new lhb(this, (byte) 9));
        this.j0.addView(this.J0, j0f.e(-1, 56, 53));
        ok5 ok5Var2 = new ok5(activity, 1);
        ok5Var2.o(1.0f, -20.0f);
        ok5Var2.d = 5000L;
        ok5Var2.j(true);
        ok5Var2.u(ag6.M0(2131744311, null));
        ok5Var2.r0 = new wua((byte) 6);
        this.m1 = ok5Var2;
        ok5Var2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        this.j0.addView(this.m1, j0f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ok5 ok5Var3 = new ok5(activity, 2);
        ok5Var3.o(0.0f, 28.0f);
        ok5Var3.d = 5000L;
        ok5Var3.q(true);
        this.n1 = ok5Var3;
        this.j0.addView(ok5Var3, j0f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ok5 ok5Var4 = new ok5(activity, 1);
        ok5Var4.o(1.0f, -20.0f);
        ok5Var4.d = 5000L;
        ok5Var4.u(ag6.M0(2131744299, null));
        this.o1 = ok5Var4;
        ok5Var4.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        this.j0.addView(this.o1, j0f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        joc jocVar = new joc(activity);
        Paint paint = new Paint(1);
        jocVar.a = paint;
        Paint paint2 = new Paint(1);
        jocVar.b = paint2;
        jocVar.e = new um(jocVar, 0L, 250L, j63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        un unVar = new un(false, true, true);
        jocVar.c = unVar;
        unVar.n(0.3f, 250L, j63Var);
        unVar.w(pl.M(13.0f));
        unVar.u(-1);
        unVar.x(pl.o());
        unVar.setCallback(jocVar);
        unVar.b = 1;
        jocVar.a(0L, false);
        this.K0 = jocVar;
        i0(false, false);
        this.j0.addView(this.K0, j0f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R();
        lc9 lc9Var = new lc9(activity);
        this.P0 = lc9Var;
        lc9Var.setDelegate(bibVar);
        lc9 lc9Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        lc9Var2.o0 = -1.0f;
        lc9Var2.p0 = z2;
        lc9Var2.invalidate();
        this.l0.addView(this.P0, j0f.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        b61 b61Var = new b61(w73Var, activity, true);
        this.Q0 = b61Var;
        b61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(ag6.M0(2131748531, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, j0f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new shb(this, (byte) 9));
        ok5 ok5Var5 = new ok5(activity, 3);
        ok5Var5.q(true);
        ok5Var5.u(ag6.M0(2131744309, null));
        ok5Var5.h = pl.M(320.0f);
        ok5Var5.d = 5000L;
        ok5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = ok5Var5;
        this.l0.addView(ok5Var5, j0f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        xbd xbdVar = new xbd(activity);
        this.W0 = xbdVar;
        xbdVar.N = false;
        xbdVar.setAlpha(0.0f);
        this.l0.addView(this.W0, j0f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new qhb(this, b2));
        xbd xbdVar2 = this.W0;
        this.U1 = 0.0f;
        xbdVar2.b(false, 0.0f);
        u0a u0aVar = new u0a(activity, i, new khb(this, (byte) 20));
        this.E0 = u0aVar;
        u0aVar.c = new lhb(this, (byte) 10);
        this.l0.addView(u0aVar, j0f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        yhb yhbVar = new yhb(this, activity);
        this.R0 = yhbVar;
        yhbVar.setOnSwitchModeListener(new lhb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new lhb(this, (byte) 12));
        this.n0.addView(this.R0, j0f.e(-1, 48, 55));
        this.s.a(this.R0);
        rn4 rn4Var4 = new rn4(activity);
        this.S0 = rn4Var4;
        rn4Var4.setContentDescription(ag6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(lvb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, j0f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new shb(this, (byte) 10));
        rn4 rn4Var5 = new rn4(activity);
        this.T0 = rn4Var5;
        rn4Var5.setContentDescription(ag6.M0(2131748533, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(lvb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, j0f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new shb(this, (byte) 11));
        kk5 kk5Var = new kk5(activity);
        this.U0 = kk5Var;
        this.n0.addView(kk5Var, j0f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        kk5 kk5Var2 = new kk5(activity);
        this.V0 = kk5Var2;
        kk5Var2.a.t(ag6.M0(2131744298, null), false, true);
        kk5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, j0f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        b61 b61Var2 = new b61(w73Var, activity, true);
        b61Var2.setRoundRadius(24);
        this.v1 = b61Var2;
        b61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(ag6.M0(2131744284, null), false, true);
        this.v1.setOnClickListener(new shb(this, (byte) 12));
        this.n0.addView(this.v1, j0f.d(-1, 48.0f, rt7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        ys8 ys8Var = new ys8(activity);
        ys8Var.b = new ArrayList();
        ys8Var.e = true;
        ys8Var.h = true;
        View view = new View(activity);
        ys8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        ys8Var.addView(view, j0f.e(-1, -1, rt7.D1));
        ys8Var.a(0, R.drawable.media_draw, ag6.M0(2131754809, null));
        ys8Var.a(2, R.drawable.msg_photo_sticker, ag6.M0(2131754751, null));
        ys8Var.a(1, R.drawable.msg_photo_text2, ag6.M0(2131754802, null));
        ys8Var.a(3, R.drawable.media_crop, ag6.M0(2131751656, null));
        ys8Var.a(4, R.drawable.msg_photo_settings, ag6.M0(2131754806, null));
        String M0 = ag6.M0(2131745312, null);
        ys8Var.d = M0;
        ys8Var.e = true;
        xs8 xs8Var = new xs8(ys8Var, activity, M0, true);
        ys8Var.c = xs8Var;
        xs8Var.setContentDescription(ag6.M0(2131745312, null));
        ys8Var.addView(ys8Var.c, j0f.c(-2.0f, -2));
        ys8Var.e();
        this.c1 = ys8Var;
        ys8Var.setVisibility(8);
        this.c1.setOnClickListener(new lhb(this, (byte) 13));
        this.n0.addView(this.c1, j0f.e(-1, 52, 23));
        xcc xccVar = new xcc(activity);
        this.q1 = xccVar;
        xccVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, j0f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        zs8 zs8Var = new zs8(activity, i, w73Var);
        this.p1 = zs8Var;
        this.i0.addView(zs8Var, j0f.e(-1, -1, rt7.D1));
        m0(false);
    }

    public static bjb D(Activity activity, int i) {
        bjb bjbVar = H2;
        if (bjbVar != null && (bjbVar.b != activity || bjbVar.c != i)) {
            bjbVar.p(false);
            bjbVar = null;
            H2 = null;
        }
        if (bjbVar != null) {
            return bjbVar;
        }
        bjb bjbVar2 = new bjb(activity, i);
        H2 = bjbVar2;
        return bjbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = a10.e(context, R.drawable.story_camera);
        int M = pl.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new kib(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        bjb bjbVar = H2;
        if (bjbVar != null) {
            bjbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        lfb lfbVar = this.L1;
        if (lfbVar != null) {
            return lfbVar.r();
        }
        return 1;
    }

    public final String B() {
        gib gibVar = this.C0;
        if (gibVar == null || gibVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.v2.get(this.u2);
    }

    public final ys3 C() {
        if (this.O0 == null) {
            ys3 ys3Var = new ys3(this.b);
            this.O0 = ys3Var;
            this.l0.addView(ys3Var, j0f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        gib gibVar = this.C0;
        if (gibVar == null || gibVar.getCameraSession() == null) {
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
            u89 u89Var = new u89(R.raw.sun_outline, pl.M(28.0f), pl.M(28.0f), true, null);
            this.i1 = u89Var;
            u89Var.h = true;
            lfb lfbVar = this.L1;
            if (lfbVar == null || !lfbVar.y0) {
                u89Var.L(0);
                this.i1.I(0);
            } else {
                u89Var.I(35);
                this.i1.L(36);
            }
            this.i1.a0 = true;
            int v0 = lvb.v0(lvb.J9, this.a);
            this.i1.M(v0, "Sunny");
            this.i1.M(v0, "Path 6");
            this.i1.M(v0, "Path");
            this.i1.M(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(lvb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new shb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, j0f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        fib fibVar = this.w1;
        if (fibVar == null) {
            return;
        }
        this.w2 = null;
        fibVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-pl.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(pl.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-pl.M(32.0f));
        this.w1.setVisibility(8);
    }

    public final boolean H() {
        return !this.b2 && (this.B0.i() ? this.B0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        jx4 jx4Var;
        if (this.X || (jx4Var = this.N0) == null) {
            return false;
        }
        return jx4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) pl.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + pl.m)));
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
        lfb lfbVar;
        lfb lfbVar2;
        b61 b61Var;
        gta gtaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        lfb lfbVar3;
        lfb lfbVar4;
        lfb lfbVar5;
        lfb lfbVar6;
        gib gibVar;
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
        ys8 ys8Var = this.c1;
        if (ys8Var != null) {
            ys8Var.b(i == 1, z);
        }
        vm2 vm2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !vm2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !vm2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || vm2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        pib pibVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (gibVar = this.C0) == null || !gibVar.a || vm2Var.e || pibVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || vm2Var.e) ? false : true, z);
        m0(z);
        is3 is3Var = this.f1;
        z81 z81Var = this.k1;
        x89 x89Var = this.h1;
        xzb xzbVar = this.u1;
        xzb xzbVar2 = this.a1;
        b61 b61Var2 = this.v1;
        gta gtaVar2 = this.q0;
        rib ribVar = this.d1;
        kk5 kk5Var = this.V0;
        kk5 kk5Var2 = this.U0;
        u0a u0aVar = this.E0;
        qib qibVar = this.Y0;
        qfb qfbVar = this.m0;
        yhb yhbVar = this.R0;
        lc9 lc9Var = this.P0;
        if (!z) {
            gib gibVar2 = this.C0;
            if (gibVar2 != null) {
                gibVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            qibVar.setAlpha(((i != 1 || pibVar.i()) && i != 2) ? 0.0f : 1.0f);
            pibVar.setAlpha((i == 0 || (i == 1 && pibVar.i())) ? 1.0f : 0.0f);
            lc9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            lc9Var.setTranslationY(i == 0 ? 0.0f : pl.M(16.0f));
            u0aVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            yhbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            yhbVar.setTranslationY((i != 0 || H()) ? pl.M(16.0f) : 0.0f);
            kk5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            kk5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            qfbVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            qfbVar.setTranslationY((i == 1 || i == 2) ? 0.0f : pl.M(12.0f));
            ribVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            x89Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            z81Var.setAlpha((i != 1 || (this.P1 != 1 && ((lfbVar2 = this.L1) == null || TextUtils.isEmpty(lfbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            is3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (lfbVar = this.L1) != null && lfbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            xzbVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            xzbVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            gtaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            b61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        gib gibVar3 = this.C0;
        if (gibVar3 != null) {
            b61Var = b61Var2;
            gtaVar = gtaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(gibVar3, (Property<gib, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            b61Var = b61Var2;
            gtaVar = gtaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || pibVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(qibVar, (Property<qib, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && pibVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(pibVar, (Property<pib, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : pl.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(u0aVar, (Property<u0a, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(yhbVar, (Property<yhb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(yhbVar, (Property<yhb, Float>) property2, (i != 0 || H()) ? pl.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(kk5Var2, (Property<kk5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(kk5Var, (Property<kk5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(qfbVar, (Property<qfb, Float>) property, ((i == 1 && ((lfbVar6 = this.L1) == null || lfbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((lfbVar5 = this.L1) == null || lfbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = pl.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(qfbVar, (Property<qfb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(ribVar, (Property<rib, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(gtaVar, (Property<gta, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(b61Var, (Property<b61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(xzbVar2, (Property<xzb, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(xzbVar, (Property<xzb, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(x89Var, (Property<x89, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(z81Var, (Property<z81, Float>) property, (i == 1 || (this.P1 != 1 && ((lfbVar4 = this.L1) == null || TextUtils.isEmpty(lfbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(is3Var, (Property<is3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (lfbVar3 = this.L1) != null && lfbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<xbd, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new cib(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(j63.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(qfbVar, (Property<qfb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(ribVar, (Property<rib, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(gtaVar, (Property<gta, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(b61Var, (Property<b61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(xzbVar2, (Property<xzb, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(xzbVar, (Property<xzb, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(x89Var, (Property<x89, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(z81Var, (Property<z81, Float>) property, (i == 1 || (this.P1 != 1 && ((lfbVar4 = this.L1) == null || TextUtils.isEmpty(lfbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(is3Var, (Property<is3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<xbd, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new cib(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(j63.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        xdb xdbVar = this.h2;
        if (xdbVar != null) {
            pl.r(xdbVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new xdb(this, runnable, (byte) 16);
        qib qibVar = this.Y0;
        qibVar.setAlpha(0.0f);
        qibVar.setVisibility(0);
        qibVar.n(this.L1, this.h2, j);
        qibVar.q(this.L1, false);
        pl.f3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        lfb lfbVar;
        lfb lfbVar2;
        lfb lfbVar3;
        fib fibVar;
        lfb lfbVar4;
        fib fibVar2;
        fib fibVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            rib ribVar = this.d1;
            if (ribVar != null && ribVar.O1) {
                ribVar.N1 = false;
                ribVar.z(false, false);
                return false;
            }
            if (this.R1) {
                lc9 lc9Var = this.P0;
                if (lc9Var.s0) {
                    lc9Var.s0 = false;
                    lc9Var.w0 = SystemClock.elapsedRealtime();
                    lc9Var.v0 = true;
                    ((bib) lc9Var.a).e(false);
                    lc9Var.K.c(false);
                    lc9Var.L.c(false);
                    lc9Var.M.c(false);
                    lc9Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !ribVar.p()) {
                xhb xhbVar = this.e1;
                if (xhbVar.N) {
                    xhbVar.d(false, true);
                    return false;
                }
                jx4 jx4Var = this.N0;
                if (jx4Var != null) {
                    s7 s7Var = jx4Var.H;
                    if (s7Var == null || !s7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = s7Var.getSearchField();
                    if (jx4Var.w.c()) {
                        pl.v1(searchField);
                        return false;
                    }
                    jx4Var.y.F(s7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (fibVar3 = this.w1) == null || !fibVar3.z0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    pib pibVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = pibVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((an2) obj).n != null) {
                                pibVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((lfbVar2 = this.L1) == null || (!lfbVar2.n && !lfbVar2.u)) && !this.v0)) {
                        if (lfbVar2 != null && lfbVar2.g && ((fibVar2 = this.w1) == null || !fibVar2.t0())) {
                            lfb lfbVar5 = this.L1;
                            if (!lfbVar5.j) {
                            }
                        }
                        fib fibVar4 = this.w1;
                        if (fibVar4 == null || !fibVar4.z0()) {
                            if (this.w0 == 0 && (((this.M1 && !pibVar.i() && (((fibVar = this.w1) == null || !fibVar.t0()) && ((lfbVar4 = this.L1) == null || lfbVar4.Z0 == null))) || !this.c1.h) && (((lfbVar3 = this.L1) == null || !lfbVar3.g || (!lfbVar3.n && !lfbVar3.u)) && !this.v0 && (lfbVar3 == null || !lfbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            w73 w73Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w73Var, this.b);
                            String M0 = ag6.M0(2131751362, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            qdVar.U = ag6.M0(2131746952, null);
                            lfb lfbVar6 = this.L1;
                            if (lfbVar6 != null && !lfbVar6.g && !lfbVar6.o) {
                                alertDialog$Builder.h(ag6.M0(lfbVar6.c ? 2131744248 : 2131744080, null), new qhb(this, (byte) 9));
                            }
                            lfb lfbVar7 = this.L1;
                            alertDialog$Builder.j(ag6.M0((lfbVar7 == null || !lfbVar7.c || lfbVar7.g) ? 2131751363 : 2131744281, null), new qhb(this, (byte) 10));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            qdVar.show();
                            View c = qdVar.c(-1);
                            if (c instanceof TextView) {
                                int i2 = lvb.q7;
                                jwb.X((TextView) c, i2, w73Var);
                                fg0 Y = lvb.Y(mo2.o(lvb.v0(i2, w73Var), 51), 6, 6);
                                fwb g = jwb.g(i2, 51);
                                c.setBackground(Y);
                                jwb.j(c, Y, null, g, w73Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (lfbVar = this.L1) == null || lfbVar.b0) {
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
        lc9 lc9Var = this.P0;
        if (i == 0) {
            u(false);
            lc9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        rib ribVar = this.d1;
        qfb qfbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            qfbVar.setVisibility(i2 == 1 ? 0 : 8);
            ribVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        aoc aocVar = this.b1;
        qib qibVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            qfbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            qibVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            xcc xccVar = this.q1;
            xccVar.setAlpha(0.0f);
            xccVar.setVisibility(8);
            aocVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        if8 if8Var = this.D1;
        if (i2 == 1) {
            lfb lfbVar = this.L1;
            if (lfbVar == null || !lfbVar.n) {
                t();
                G();
            }
            if (if8Var != null) {
                if8Var.setAllowTouch(false);
            }
            qibVar.x(2, false);
            qibVar.x(3, false);
            qibVar.x(4, false);
            qibVar.x(5, false);
            qibVar.x(7, false);
            lfb lfbVar2 = this.L1;
            j = 0;
            aocVar.setVisibility((lfbVar2 == null || lfbVar2.h0 < 30000) ? 8 : 0);
            qfbVar.setAlpha(1.0f);
            qfbVar.setTranslationY(0.0f);
            lfb lfbVar3 = this.L1;
            ribVar.setVisibility((lfbVar3 == null || lfbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            ys3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            bf3 bf3Var = C.h;
            if (bf3Var != null) {
                pl.r(bf3Var);
            }
            bf3 bf3Var2 = new bf3(C, (byte) 18);
            C.h = bf3Var2;
            pl.f3(bf3Var2, 3500L);
            lc9Var.h();
        }
        this.W1 = false;
        if (if8Var != null) {
            if8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (ribVar != null) {
            ribVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            sw6.d0(i4).D(0);
            sw6.d0(i4).Y0(false, true, false, 0);
            sw6.d0(i4).Y0(false, true, false, 2);
            mdb O1 = kh7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            kh7.s1(i4).O1().T();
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
        pib pibVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        lfb lfbVar;
        boolean z;
        String str2;
        xzb xzbVar;
        xhb xhbVar;
        ny5 ny5Var;
        boolean z2;
        if8 if8Var;
        ok5 ok5Var;
        fib fibVar;
        ok5 ok5Var2;
        lfb lfbVar2;
        long j;
        lfb lfbVar3;
        File file;
        szb szbVar;
        x89 x89Var;
        CharSequence charSequence2;
        boolean z3;
        lfb lfbVar4;
        ky n;
        lfb lfbVar5;
        amc textureView;
        lfb lfbVar6;
        pib pibVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            lc9 lc9Var = this.P0;
            lc9Var.setVisibility(0);
            if (lc9Var != null) {
                lc9Var.g(false);
            }
            this.R0.setVisibility(0);
            xbd xbdVar = this.W0;
            xbdVar.setVisibility(0);
            xbdVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            lfb lfbVar7 = this.L1;
            if (lfbVar7 != null) {
                lfbVar7.i(false);
                this.L1 = null;
            }
            if (pibVar2 != null) {
                pibVar2.b();
                lc9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new khb(this, (byte) 11));
            ys3 ys3Var = this.O0;
            if (ys3Var != null) {
                ys3Var.setVisibility(8);
            }
            this.X0.f(true);
            ok5 ok5Var3 = this.m1;
            if (ok5Var3 != null) {
                ok5Var3.f(true);
            }
        }
        xzb xzbVar2 = this.a1;
        qfb qfbVar = this.m0;
        x89 x89Var2 = this.h1;
        ys8 ys8Var = this.c1;
        qib qibVar = this.Y0;
        rib ribVar = this.d1;
        gta gtaVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            lfb lfbVar8 = i2 == 1 ? this.L1 : null;
            is3 is3Var = this.f1;
            is3Var.setEntry(lfbVar8);
            int i5 = this.P1;
            pibVar = pibVar2;
            z81 z81Var = this.k1;
            if (i5 == 1) {
                x89Var2.setVisibility(0);
                lfb lfbVar9 = this.L1;
                f0(lfbVar9 != null && lfbVar9.Y, false);
                z81Var.setVisibility(0);
                qibVar.x(-9982, false);
                ((zl8) z81Var.c).a(qibVar.j(), false);
                gtaVar.setRightPadding(pl.M(144.0f));
                r8 = 0;
            } else {
                lfb lfbVar10 = this.L1;
                if (lfbVar10 == null || TextUtils.isEmpty(lfbVar10.y)) {
                    r8 = 0;
                    gtaVar.setRightPadding(pl.M(48.0f));
                } else {
                    x89Var2.setVisibility(8);
                    r8 = 0;
                    z81Var.setVisibility(0);
                    ((zl8) z81Var.c).a(true, false);
                    gtaVar.setRightPadding(pl.M(48.0f));
                }
            }
            is3Var.setVisibility(r8);
            lfb lfbVar11 = this.L1;
            if (lfbVar11 == null || !lfbVar11.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            ys8Var.setVisibility(r8);
            qibVar.setVisibility(r8);
            lfb lfbVar12 = this.L1;
            ribVar.setVisibility(((lfbVar12 == null || lfbVar12.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            lfb lfbVar13 = this.L1;
            layoutParams.bottomMargin = pl.M(((lfbVar13 == null || lfbVar13.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            qfbVar.setVisibility(0);
            qfbVar.clearFocus();
            lfb lfbVar14 = this.L1;
            ribVar.A(lfbVar14 == null ? 86400 : lfbVar14.I0, false);
            ribVar.setPeriodVisible(!kh7.s1(i4).N3() && ((lfbVar = this.L1) == null || !lfbVar.g));
            lfb lfbVar15 = this.L1;
            ribVar.setHasRoundVideo((lfbVar15 == null || lfbVar15.o0 == null) ? false : true);
            if (ribVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                lfb lfbVar16 = this.L1;
                if (lfbVar16 == null || !lfbVar16.n) {
                    i3 = i4;
                    charSequence = "";
                    ribVar.v(null, null);
                } else {
                    TLRPC.Peer peer = lfbVar16.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = bjc.r(kh7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        lfb lfbVar17 = this.L1;
                        append = new SpannableStringBuilder(e97.i6()).append((CharSequence) " ").append((CharSequence) r);
                        lfbVar17.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = kh7.s1(i4).M0(Long.valueOf(-uh3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        lfb lfbVar18 = this.L1;
                        append = new SpannableStringBuilder(e97.i6()).append((CharSequence) " ").append(charSequence3);
                        lfbVar18.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(ag6.M0(2131744333, null));
                        i3 = i4;
                        spannableString.setSpan(new y77((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    ribVar.v(append, str);
                }
            }
            lfb lfbVar19 = this.L1;
            boolean z4 = (lfbVar19 != null && lfbVar19.v() && this.L1.t()) ? false : true;
            boolean z5 = xzbVar2.k0;
            xzbVar2.k0 = z4;
            xzbVar2.j0.f(z4, true);
            xzbVar2.invalidate();
        } else {
            pibVar = pibVar2;
            i3 = i4;
            charSequence = "";
        }
        b61 b61Var = this.v1;
        xzb xzbVar3 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            gtaVar.setVisibility(0);
            xzbVar3.setVisibility(0);
            lfb lfbVar20 = this.L1;
            if (lfbVar20 == null || !lfbVar20.b0) {
                str2 = null;
            } else {
                str2 = null;
                gtaVar.l(ag6.M0(2131746029, null), false);
            }
            qfbVar.setVisibility(0);
            b61Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            gtaVar.l(ag6.M0(2131746029, str2), z);
        }
        xhb xhbVar2 = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            lfb lfbVar21 = this.L1;
            boolean z6 = (lfbVar21 == null || lfbVar21.J0 == 0) ? false : true;
            boolean z7 = lfbVar21 != null && lfbVar21.g;
            String M02 = ag6.M0(z7 ? 2131751311 : z6 ? 2131743400 : 2131747928, null);
            boolean z8 = !z6;
            boolean z9 = z7;
            if (TextUtils.equals(M02, ys8Var.d) && z8 == ys8Var.e) {
                x89Var = x89Var2;
            } else {
                ys8Var.removeView(ys8Var.c);
                x89Var = x89Var2;
                Context context = ys8Var.getContext();
                ys8Var.d = M02;
                ys8Var.e = z8;
                xs8 xs8Var = new xs8(ys8Var, context, M02, z8);
                ys8Var.c = xs8Var;
                xs8Var.setContentDescription(M02);
                ys8Var.addView(ys8Var.c, j0f.c(-2.0f, -2));
                ys8Var.e();
            }
            xzbVar3.setVisibility(8);
            b61Var.setVisibility(8);
            if (!this.i2) {
                lfb lfbVar22 = this.L1;
                if (lfbVar22 == null || !lfbVar22.u) {
                    qibVar.set(lfbVar22);
                } else {
                    qibVar.l(lfbVar22);
                }
            }
            this.i2 = false;
            ribVar.f.getEditText().setOnPremiumMenuLockClickListener(kh7.s1(i3).m5() ? null : new khb(this, (byte) 12));
            xhbVar2.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                xhbVar2.d(false, false);
                xhbVar2.c = arrayList;
                xhbVar2.d = arrayList2;
                xhbVar2.e = arrayList3;
                xhbVar2.x = new asb(Integer.toString(arrayList.size()), 20.0f, pl.p1("fonts/num.otf"));
                xhbVar2.L = new asb(ag6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                xhbVar2.b.g3.O(false);
                xhbVar2.setSelected(this.I1.indexOf(this.L1));
            }
            xzbVar2.setMaxCount((z6 || z9 || this.I1 != null || ((lfbVar6 = this.L1) != null && (lfbVar6.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                lfb lfbVar23 = this.L1;
                if (lfbVar23 == null || !(lfbVar23.c || lfbVar23.g || this.v0)) {
                    ribVar.W = true;
                    charSequence2 = charSequence;
                    ribVar.f.setText(charSequence2);
                    lfb lfbVar24 = this.L1;
                    ys8Var.d(4, lfbVar24 != null || ((!lfbVar24.u || lfbVar24.K) && !lfbVar24.v()));
                    boolean z10 = e21.a;
                    ys8Var.d(3, false);
                    if (!this.O1 && !ribVar.o()) {
                        mdb O1 = kh7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((lfbVar5 = this.L1) != null && (lfbVar5.g || lfbVar5.J0 != 0))) {
                            z3 = true;
                            ys8Var.setShareEnabled(z3);
                            lfb lfbVar25 = this.L1;
                            x89Var.setImageResource((lfbVar25 == null && lfbVar25.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            boolean z11 = false;
                            qibVar.setVisibility(0);
                            xzbVar2.setVisibility(0);
                            gtaVar.setVisibility(0);
                            gtaVar.setTranslationX(0.0f);
                            lfbVar4 = this.L1;
                            if (lfbVar4 != null) {
                                if (lfbVar4.J0 != 0) {
                                    gtaVar.l(charSequence2, false);
                                } else if (lfbVar4.g) {
                                    ny5Var = null;
                                    gtaVar.l(ag6.M0(2131746028, null), false);
                                    xzbVar = xzbVar3;
                                    xhbVar = xhbVar2;
                                } else if (lfbVar4.u) {
                                    gtaVar.l(ag6.M0(2131746026, null), false);
                                } else {
                                    if (lfbVar4.n) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i7 = i3;
                                        ed0 ed0Var = new ed0(32.0f, i7, gtaVar);
                                        gtaVar.setTranslationX(-pl.M(6.0f));
                                        SpannableString spannableString2 = new SpannableString("a");
                                        spannableString2.setSpan(ed0Var, 0, 1, 33);
                                        if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                            TLRPC.User X1 = kh7.s1(i7).X1(Long.valueOf(this.L1.q.user_id));
                                            ed0Var.e(X1);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) bjc.r(X1));
                                            xzbVar = xzbVar3;
                                            xhbVar = xhbVar2;
                                        } else {
                                            xzbVar = xzbVar3;
                                            xhbVar = xhbVar2;
                                            TLRPC.Chat M03 = kh7.s1(i7).M0(Long.valueOf(-uh3.n(this.L1.q)));
                                            ed0Var.b(M03);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                        }
                                        gtaVar.l(spannableStringBuilder, false);
                                        z2 = true;
                                        ny5Var = null;
                                        if (i == z2) {
                                            ny5 ny5Var2 = ribVar.V0;
                                            if (ny5Var2 != null) {
                                                ny5Var2.v();
                                                ribVar.V0 = ny5Var;
                                            }
                                            this.l1.f(z2);
                                            xhb xhbVar3 = xhbVar;
                                            if (xhbVar3.N) {
                                                xhbVar3.d(false, z2);
                                            }
                                        }
                                        if (i2 == 2 && (lfbVar2 = this.L1) != null) {
                                            j = lfbVar2.e0;
                                            if (j < 0) {
                                                lfbVar2.e0 = 0L;
                                                j = 0;
                                            }
                                            this.N1 = j;
                                            long duration = qibVar.getDuration() >= 100 ? this.L1.h0 : qibVar.getDuration();
                                            lfbVar3 = this.L1;
                                            if (lfbVar3.h0 <= 0) {
                                                lfbVar3.h0 = duration;
                                            }
                                            file = lfbVar3.Z0;
                                            if (file == null) {
                                                file = lfbVar3.L;
                                            }
                                            String absolutePath = file.getAbsolutePath();
                                            lfb lfbVar26 = this.L1;
                                            this.u1.o(false, absolutePath, lfbVar26.h0, lfbVar26.P);
                                            lfb lfbVar27 = this.L1;
                                            float f = duration;
                                            long j2 = (long) (lfbVar27.Z * f);
                                            long j3 = (long) (lfbVar27.a0 * f);
                                            xzbVar.a1 = j2;
                                            xzbVar.b1 = j3;
                                            szbVar = xzbVar.h;
                                            if (szbVar != null) {
                                                szbVar.a(true);
                                            }
                                            o6b o6bVar = new o6b(this, (byte) 3);
                                            xzbVar.setDelegate(new ct8(o6bVar, (byte) 18));
                                            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                            xzbVar.setVideoLeft(max);
                                            xzbVar.setVideoRight(0.04f + max);
                                            o6bVar.a(Boolean.TRUE, Float.valueOf(max));
                                        }
                                        if8Var = this.D1;
                                        if (if8Var != null) {
                                            if8Var.setAllowTouch(false);
                                        }
                                        ok5Var = this.n1;
                                        if (ok5Var != null) {
                                            ok5Var.f(true);
                                        }
                                        u31.e();
                                        if (ribVar != null) {
                                            kc1 kc1Var = ribVar.f;
                                            kc1Var.l();
                                            kc1Var.m(true);
                                            ribVar.e0 = true;
                                        }
                                        if (qibVar != 0) {
                                            qibVar.x(8, i2 != 1);
                                        }
                                        fibVar = this.w1;
                                        if (fibVar != null) {
                                            fibVar.setCoverPreview(i2 != 1);
                                        }
                                        ok5Var2 = this.o1;
                                        if (ok5Var2 != null) {
                                            ok5Var2.f(true);
                                        }
                                        pibVar.setPreview(i2 != 1 && pibVar.i());
                                    }
                                    z11 = false;
                                }
                                xzbVar = xzbVar3;
                                xhbVar = xhbVar2;
                                z2 = true;
                                ny5Var = null;
                                if (i == z2) {
                                }
                                if (i2 == 2) {
                                    j = lfbVar2.e0;
                                    if (j < 0) {
                                    }
                                    this.N1 = j;
                                    if (qibVar.getDuration() >= 100) {
                                    }
                                    lfbVar3 = this.L1;
                                    if (lfbVar3.h0 <= 0) {
                                    }
                                    file = lfbVar3.Z0;
                                    if (file == null) {
                                    }
                                    String absolutePath2 = file.getAbsolutePath();
                                    lfb lfbVar262 = this.L1;
                                    this.u1.o(false, absolutePath2, lfbVar262.h0, lfbVar262.P);
                                    lfb lfbVar272 = this.L1;
                                    float f2 = duration;
                                    long j22 = (long) (lfbVar272.Z * f2);
                                    long j32 = (long) (lfbVar272.a0 * f2);
                                    xzbVar.a1 = j22;
                                    xzbVar.b1 = j32;
                                    szbVar = xzbVar.h;
                                    if (szbVar != null) {
                                    }
                                    o6b o6bVar2 = new o6b(this, (byte) 3);
                                    xzbVar.setDelegate(new ct8(o6bVar2, (byte) 18));
                                    float max2 = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                    xzbVar.setVideoLeft(max2);
                                    xzbVar.setVideoRight(0.04f + max2);
                                    o6bVar2.a(Boolean.TRUE, Float.valueOf(max2));
                                }
                                if8Var = this.D1;
                                if (if8Var != null) {
                                }
                                ok5Var = this.n1;
                                if (ok5Var != null) {
                                }
                                u31.e();
                                if (ribVar != null) {
                                }
                                if (qibVar != 0) {
                                }
                                fibVar = this.w1;
                                if (fibVar != null) {
                                }
                                ok5Var2 = this.o1;
                                if (ok5Var2 != null) {
                                }
                                pibVar.setPreview(i2 != 1 && pibVar.i());
                            }
                            xzbVar = xzbVar3;
                            xhbVar = xhbVar2;
                            ny5Var = null;
                            gtaVar.l(ag6.M0(2131746027, null), z11);
                        }
                    }
                    z3 = false;
                    ys8Var.setShareEnabled(z3);
                    lfb lfbVar252 = this.L1;
                    x89Var.setImageResource((lfbVar252 == null && lfbVar252.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    boolean z112 = false;
                    qibVar.setVisibility(0);
                    xzbVar2.setVisibility(0);
                    gtaVar.setVisibility(0);
                    gtaVar.setTranslationX(0.0f);
                    lfbVar4 = this.L1;
                    if (lfbVar4 != null) {
                    }
                    xzbVar = xzbVar3;
                    xhbVar = xhbVar2;
                    ny5Var = null;
                    gtaVar.l(ag6.M0(2131746027, null), z112);
                } else {
                    if (lfbVar23.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    lfb lfbVar28 = this.L1;
                    if (lfbVar28.K && lfbVar28.a1 != null && (textureView = qibVar.getTextureView()) != null) {
                        textureView.setDelegate(new qhb(this, (byte) 2));
                    }
                    ribVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            lfb lfbVar242 = this.L1;
            ys8Var.d(4, lfbVar242 != null || ((!lfbVar242.u || lfbVar242.K) && !lfbVar242.v()));
            boolean z102 = e21.a;
            ys8Var.d(3, false);
            if (!this.O1) {
                mdb O12 = kh7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z3 = true;
                ys8Var.setShareEnabled(z3);
                lfb lfbVar2522 = this.L1;
                x89Var.setImageResource((lfbVar2522 == null && lfbVar2522.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                boolean z1122 = false;
                qibVar.setVisibility(0);
                xzbVar2.setVisibility(0);
                gtaVar.setVisibility(0);
                gtaVar.setTranslationX(0.0f);
                lfbVar4 = this.L1;
                if (lfbVar4 != null) {
                }
                xzbVar = xzbVar3;
                xhbVar = xhbVar2;
                ny5Var = null;
                gtaVar.l(ag6.M0(2131746027, null), z1122);
            }
            z3 = false;
            ys8Var.setShareEnabled(z3);
            lfb lfbVar25222 = this.L1;
            x89Var.setImageResource((lfbVar25222 == null && lfbVar25222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            boolean z11222 = false;
            qibVar.setVisibility(0);
            xzbVar2.setVisibility(0);
            gtaVar.setVisibility(0);
            gtaVar.setTranslationX(0.0f);
            lfbVar4 = this.L1;
            if (lfbVar4 != null) {
            }
            xzbVar = xzbVar3;
            xhbVar = xhbVar2;
            ny5Var = null;
            gtaVar.l(ag6.M0(2131746027, null), z11222);
        } else {
            xzbVar = xzbVar3;
            xhbVar = xhbVar2;
            ny5Var = null;
        }
        z2 = true;
        if (i == z2) {
        }
        if (i2 == 2) {
        }
        if8Var = this.D1;
        if (if8Var != null) {
        }
        ok5Var = this.n1;
        if (ok5Var != null) {
        }
        u31.e();
        if (ribVar != null) {
        }
        if (qibVar != 0) {
        }
        fibVar = this.w1;
        if (fibVar != null) {
        }
        ok5Var2 = this.o1;
        if (ok5Var2 != null) {
        }
        pibVar.setPreview(i2 != 1 && pibVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            oib oibVar = this.i0;
            oibVar.setAlpha(1.0f);
            oibVar.setTranslationX(0.0f);
            oibVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        khb khbVar = this.y2;
        if (khbVar != null) {
            khbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        lfb lfbVar = this.L1;
        if (lfbVar != null) {
            if (lfbVar.n) {
                t();
                G();
                r();
            } else if (lfbVar.u) {
                if (lfbVar.K) {
                    this.Y0.t(lfbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        ch9 ch9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new khb(this, (byte) 8);
            }
        }
        rib ribVar = this.d1;
        if (ribVar != null) {
            ribVar.f.v();
        }
        lc9 lc9Var = this.P0;
        if (lc9Var != null) {
            lc9Var.h();
        }
        byte b = 1;
        zs8 zs8Var = this.p1;
        if (zs8Var != null) {
            mdb O1 = kh7.s1(zs8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(nic.h(O1.a).n);
            zs8Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            zs8Var.c.invalidate();
        }
        fib fibVar = this.w1;
        if (fibVar != null && (ch9Var = fibVar.I0.d) != null) {
            ch9Var.postRunnable(ch9Var.x);
        }
        qib qibVar = this.Y0;
        if (qibVar != null) {
            qibVar.x(0, false);
        }
        dt3 dt3Var = kh7.s1(this.c).O1().w;
        if (dt3Var.c || dt3Var.d) {
            return;
        }
        dt3Var.d = true;
        zs3 zs3Var = new zs3(dt3Var, b);
        ak7 a0 = ak7.a0(dt3Var.a);
        a0.a.b(new re7((Object) a0, z, (Object) zs3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        fib fibVar;
        mib mibVar;
        nib nibVar;
        fib fibVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (fibVar2 = this.w1) != null) {
            fibVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (fibVar = this.w1) != null) {
            fibVar.X0.setLayerType(0, null);
        }
        if8 if8Var = this.D1;
        if (if8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            if8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            mib mibVar2 = this.s1;
            if (mibVar2 != null) {
                mibVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (mibVar = this.s1) != null) {
            mibVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            mib mibVar3 = this.s1;
            mibVar3.y = null;
            h53 h53Var = mibVar3.f;
            h53Var.M = null;
            h53Var.d = null;
            h53Var.K = false;
            mibVar3.d.setVisibility(8);
            mibVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            nib nibVar2 = this.t1;
            if (nibVar2 != null) {
                nibVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (nibVar = this.t1) == null) {
            return;
        }
        nibVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        nib nibVar3 = this.t1;
        nibVar3.b = null;
        h53 h53Var2 = nibVar3.h;
        h53Var2.M = null;
        h53Var2.d = null;
        h53Var2.K = false;
        nibVar3.e.setVisibility(8);
        nibVar3.setVisibility(8);
    }

    public final void R(vib vibVar) {
        ky n;
        ajb ajbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (kh7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (ajbVar = this.n) != null && ajbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pl.u3(windowManager, ajbVar, layoutParams);
            windowManager.addView(ajbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = kh7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (vibVar != null) {
            this.G = vibVar;
            this.K = vibVar.a;
            rectF.set(vibVar.c);
            this.H = vibVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = pl.M(100.0f);
            Point point = pl.q;
            rectF.set(0.0f, M, point.x, pl.M(100.0f) + point.y);
            this.H = pl.M(8.0f);
        }
        tib tibVar = this.r;
        tibVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        tibVar.setTranslationX(0.0f);
        tibVar.setTranslationY(0.0f);
        tibVar.b(0.0f);
        tibVar.setScaleX(1.0f);
        tibVar.setScaleY(1.0f);
        this.L = 0.0f;
        pl.g2(this.b);
        e(1.0f, true, new khb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(uib uibVar, lfb lfbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (kh7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pl.u3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = lfbVar;
        this.P1 = lfbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (uibVar != null) {
            this.G = uibVar;
            this.K = uibVar.a;
            rectF.set(uibVar.c);
            this.H = uibVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = pl.M(100.0f);
            Point point = pl.q;
            rectF.set(0.0f, M, point.x, pl.M(100.0f) + point.y);
            this.H = pl.M(8.0f);
        }
        tib tibVar = this.r;
        tibVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        tibVar.setTranslationX(0.0f);
        tibVar.setTranslationY(0.0f);
        tibVar.b(0.0f);
        tibVar.setScaleX(1.0f);
        tibVar.setScaleY(1.0f);
        this.L = 0.0f;
        pl.g2(this.b);
        lfb lfbVar2 = this.L1;
        if (lfbVar2 != null) {
            this.d1.setText(lfbVar2.C0);
        }
        K(new khb(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        ny5 ny5Var;
        byte b = 1;
        qib qibVar = this.Y0;
        if (qibVar != null) {
            qibVar.x(4, true);
        }
        rib ribVar = this.d1;
        if (ribVar != null && (ny5Var = ribVar.V0) != null) {
            ny5Var.v();
            ribVar.V0 = null;
        }
        mr8 mr8Var = new mr8((e) new hib(this, (byte) 1), 14, false);
        mr8Var.setOnDismissListener(new uhb(this, b));
        mr8Var.show();
    }

    public final void U(uib uibVar, lfb lfbVar) {
        ky n;
        ajb ajbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (kh7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (ajbVar = this.n) != null && ajbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pl.u3(windowManager, ajbVar, layoutParams);
            windowManager.addView(ajbVar, layoutParams);
            g0();
        }
        this.L1 = lfbVar;
        hhb.a(i, lfbVar);
        lfb lfbVar2 = this.L1;
        int i2 = (lfbVar2 == null || !lfbVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = lfbVar2 != null && lfbVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = kh7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (uibVar != null) {
            this.G = uibVar;
            this.K = uibVar.a;
            rectF.set(uibVar.c);
            this.H = uibVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = pl.M(100.0f);
            Point point = pl.q;
            rectF.set(0.0f, M, point.x, pl.M(100.0f) + point.y);
            this.H = pl.M(8.0f);
        }
        tib tibVar = this.r;
        tibVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        tibVar.setTranslationX(0.0f);
        tibVar.setTranslationY(0.0f);
        tibVar.b(0.0f);
        tibVar.setScaleX(1.0f);
        tibVar.setScaleY(1.0f);
        this.L = 0.0f;
        pl.g2(this.b);
        lfb lfbVar3 = this.L1;
        if (lfbVar3 != null) {
            this.d1.setText(lfbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new khb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        eh9 eh9Var = this.x1;
        if (eh9Var != null) {
            eh9Var.bringToFront();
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
        xcc xccVar = this.q1;
        if (xccVar != null) {
            xccVar.bringToFront();
        }
        if8 if8Var = this.D1;
        if (if8Var != null) {
            if8Var.bringToFront();
        }
        af8 af8Var = this.F1;
        if (af8Var != null) {
            af8Var.bringToFront();
        }
        cf8 cf8Var = this.G1;
        if (cf8Var != null) {
            cf8Var.bringToFront();
        }
        zs8 zs8Var = this.p1;
        if (zs8Var != null) {
            zs8Var.bringToFront();
        }
        xc1 xc1Var = this.r1;
        if (xc1Var != null) {
            xc1Var.bringToFront();
        }
    }

    public final void W(lfb lfbVar, boolean z) {
        lfb lfbVar2;
        boolean z2;
        if (lfbVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? lfbVar.O0 : lfbVar.N0;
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
        pl.n0 = true;
        view.draw(canvas);
        pl.n0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        amc textureView = this.Y0.getTextureView();
        if (lfbVar.K && !lfbVar.u && textureView != null) {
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
        File file2 = lfbVar.Q0;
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
                ef4.g(e, true);
            }
        }
        File file3 = lfbVar.P0;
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
                ef4.g(e2, true);
            }
        }
        fib fibVar = this.w1;
        if (fibVar != null && fibVar.L0 != null) {
            canvas.save();
            canvas.scale(f, f);
            fib fibVar2 = this.w1;
            fibVar2.C0 = true;
            e38 e38Var = fibVar2.L0;
            e38Var.a = true;
            e38Var.draw(canvas);
            fib fibVar3 = this.w1;
            fibVar3.L0.a = false;
            fibVar3.C0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = lfb.w(this.c, "jpg");
        if (z) {
            lfbVar2 = lfbVar;
            z2 = z;
            Utilities.g.b(new kf7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) lfbVar2, (byte) 22));
        } else {
            lfbVar2 = lfbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                ef4.g(e3, true);
            }
        }
        if (!z2) {
            lfbVar2.N0 = w;
        }
        lfbVar2.b1 = createScaledBitmap;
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
        ky n;
        ?? r16;
        fhb fhbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (fhbVar != null) {
            fhbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        wx0 wx0Var = wx0.E;
        if (z) {
            is3 is3Var = this.f1;
            is3Var.getClass();
            is3Var.c(ag6.N0("VideoConvertFail"));
            wx0Var.a();
            xs8 xs8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            pl.C3(i, xs8Var, null);
            return;
        }
        rib ribVar = this.d1;
        if (ribVar != null && ribVar.o()) {
            wx0Var.a();
            vn vnVar = ribVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            pl.C3(i2, vnVar, null);
            ribVar.e();
            return;
        }
        lfb lfbVar = this.L1;
        int i3 = this.c;
        byte b = 0;
        if ((lfbVar == null || (!lfbVar.g && lfbVar.J0 == 0)) && (n = kh7.s1(i3).g0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = kh7.s1(i3).m5();
        w73 w73Var = this.a;
        boolean z2 = true;
        if (ribVar != null && !this.L1.D0) {
            CharSequence text = ribVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((dub[]) spannable.getSpans(0, text.length(), dub.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new c41(this.n, w73Var).Q(R.raw.voip_invite, 36, pl.P2(ag6.M0(2131744176, null), lvb.Xc, 0, new vhb(this, (byte) 1), w73Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    pl.C3(i4, ribVar, null);
                    return;
                }
            }
        }
        lfb lfbVar2 = this.L1;
        if (lfbVar2.g || lfbVar2.J0 != 0) {
            lfbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            lfbVar2.v0 = kh7.s1(i3).j1(this.O);
        }
        qib qibVar = this.Y0;
        qibVar.x(3, true);
        fhb fhbVar2 = new fhb(this.b, this.L1.I0, w73Var);
        fhbVar2.M0(this.L1.E0);
        fhbVar2.L0(this.L1.v0);
        fhbVar2.v1 = this.N;
        fhbVar2.K1 = new lhb(this, (byte) 15);
        fhbVar2.z0(!this.B0.i());
        ArrayList arrayList = this.J1;
        fhbVar2.I0(arrayList == null ? this.L1.r() : arrayList.size());
        fhbVar2.G0(false);
        CharSequence text2 = ribVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (yfc yfcVar : (yfc[]) ((Spanned) text2).getSpans(0, text2.length(), yfc.class)) {
                if (yfcVar != null) {
                    try {
                        TLRPC.User X1 = kh7.s1(i3).X1(Long.valueOf(Long.parseLong(yfcVar.getURL())));
                        if (X1 != null && !bjc.D(X1) && bjc.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(bjc.p(X1));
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
                        TLObject c2 = kh7.s1(i3).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !bjc.D(user) && user.id != 777000 && !bjc.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject c22 = kh7.s1(i3).c2(charSequence2);
                r16 = z4;
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    r16 = z4;
                    if (!user2.bot) {
                        r16 = z4;
                        if (!bjc.D(user2)) {
                            r16 = z4;
                            if (user2.id != 777000) {
                                r16 = z4;
                                if (!bjc.B(user2)) {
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
        fhbVar2.I1 = arrayList2;
        fhbVar2.M1 = new lhb(this, (byte) 16);
        fhbVar2.N1 = new lhb(this, (byte) 17);
        fhbVar2.J1 = new qhb(this, (byte) 11);
        this.r0 = fhbVar2;
        lfb lfbVar3 = this.L1;
        if (lfbVar3.K) {
            if (qibVar != null && !lfbVar3.f0 && this.g0 != 2) {
                lfbVar3.e0 = qibVar.getCurrentPosition();
                lhb lhbVar = new lhb(this, (byte) 18);
                eh9 eh9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = qibVar;
                viewArr[r16] = eh9Var;
                viewArr[2] = view;
                qibVar.g(lhbVar, viewArr);
            }
            fhb fhbVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            khb khbVar = new khb(this, (byte) 27);
            if (bitmap != null) {
                fhbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            fhbVar3.R1 = bitmapDrawable;
            fhbVar3.S1 = khbVar;
            is1 is1Var = fhbVar3.h1;
            if (is1Var != null) {
                for (View view2 : is1Var.getViewPages()) {
                    if (view2 instanceof ahb) {
                        ahb ahbVar = (ahb) view2;
                        ahbVar.h(false);
                        ahbVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new uhb(this, b));
        this.r0.show();
    }

    public final void Y(wib wibVar) {
        int i = 0;
        RectF rectF = this.I;
        if (wibVar != null) {
            this.G = wibVar;
            this.K = wibVar.a;
            rectF.set(wibVar.c);
            this.H = wibVar.b;
        } else {
            this.G = null;
            this.K = false;
            float M = pl.M(100.0f);
            Point point = pl.q;
            rectF.set(0.0f, M, point.x, pl.M(100.0f) + point.y);
            this.H = pl.M(8.0f);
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, rt7.w1);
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
                    qo2 qo2Var = new qo2(new ColorDrawable(-14540254), mutate);
                    int M = pl.M(64.0f);
                    int M2 = pl.M(64.0f);
                    qo2Var.e = M;
                    qo2Var.f = M2;
                    this.B0.setCameraThumb(qo2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = lvb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, lvb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder U2 = pl.U2(ag6.M0(2131746982, null));
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.U = U2;
                        alertDialog$Builder.j(ag6.M0(2131746974, null), new qhb(this, (byte) 5));
                        alertDialog$Builder.g(ag6.M0(2131751729, null), null);
                        qdVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, rt7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new khb(this, b));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = rx4.a().c;
        whb whbVar = this.A2;
        if (!arrayList.contains(whbVar)) {
            arrayList.add(whbVar);
        }
        int i = this.c;
        rt7.f(i).a(this, rt7.D5);
        rt7.f(i).a(this, rt7.e3);
    }

    public final void b0(Runnable runnable) {
        gib gibVar = this.C0;
        if (gibVar == null || gibVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new mza((Object) this, (Object) this.C0.getTextureView().getBitmap(), (Object) runnable, (byte) 24));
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
        tib tibVar = this.r;
        float f = tibVar.a;
        float f2 = tibVar.b;
        tibVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new iz1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(j63.h);
        this.k2.addListener(new dib(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new eib(this, (byte) 1)).setListener(new dx((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(j63.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        ys3 ys3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            jx4 jx4Var = this.N0;
            byte b = 0;
            if (jx4Var == null) {
                if (z) {
                    s(false);
                }
                jx4Var = this.N0;
                if (jx4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (jx4Var.V) {
                this.r2 = new mhb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            axa axaVar = this.p2;
            if (axaVar != null) {
                axaVar.d();
                this.p2 = null;
            }
            jx4 jx4Var2 = this.N0;
            if (jx4Var2 == null) {
                if (z) {
                    s(false);
                }
                jx4Var2 = this.N0;
                if (jx4Var2 == null) {
                    return;
                }
            }
            jx4Var2.L = false;
            if (z && (ys3Var = this.O0) != null) {
                ys3Var.a(false);
            }
            tib tibVar = this.r;
            if (tibVar != null) {
                tibVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            ajb ajbVar = this.n;
            float height = z ? 0.0f : (ajbVar.getHeight() - this.N0.h()) + (pl.n * 2.5f);
            ajbVar.getHeight();
            jx4 jx4Var3 = this.N0;
            jx4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                axa axaVar2 = new axa(jx4Var3, axa.p, height);
                this.p2 = axaVar2;
                axaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new n32(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new rhb(this, b));
                this.o2.addListener(new dib(this, b2));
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
            ef4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // nt7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ky n;
        if (i == rt7.D5) {
            lc9 lc9Var = this.P0;
            if (lc9Var == null || this.W1) {
                return;
            }
            lc9Var.h();
            return;
        }
        if (i == rt7.e3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = kh7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
                    lfb lfbVar = this.L1;
                    if (lfbVar == null || lfbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                mdb O1 = kh7.s1(i3).O1();
                int A = A();
                ky n2 = O1.n();
                if (n2 != null) {
                    if (n2.a(O1.a, A)) {
                        lfb lfbVar2 = this.L1;
                        if (lfbVar2 != null) {
                            if (!lfbVar2.g) {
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
        tib tibVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            tibVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        rt7.e().k(rt7.l1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new rhb(this, b));
        this.F.addListener(new qn4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(j63.h);
        } else if (f > 0.0f || tibVar.a < pl.M(20.0f)) {
            this.F.setDuration(300L);
            this.F.setInterpolator(new xa4((byte) 1));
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
        b1c b1cVar = this.F0;
        b1cVar.clearAnimation();
        gib gibVar = this.C0;
        if ((gibVar != null && gibVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(b1cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                b1cVar.setContentDescription(ag6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            b1cVar.setContentDescription(ag6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                b1cVar.setContentDescription(ag6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            b1cVar.setContentDescription(ag6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (b1cVar.n != i) {
            b1cVar.n = i;
            ValueAnimator valueAnimator = b1cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                b1cVar.r = null;
            }
            b1cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(b1cVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        vm2 vm2Var;
        if (z) {
            ok5 ok5Var = this.m1;
            if (ok5Var != null) {
                ok5Var.f(true);
            }
            ok5 ok5Var2 = this.n1;
            if (ok5Var2 != null) {
                ok5Var2.f(true);
            }
            ok5 ok5Var3 = this.l1;
            if (ok5Var3 != null) {
                ok5Var3.f(true);
            }
            ok5 ok5Var4 = this.X0;
            if (ok5Var4 != null) {
                ok5Var4.f(true);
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
        yhb yhbVar = this.R0;
        kk5 kk5Var = this.V0;
        kk5 kk5Var2 = this.U0;
        if (!z2) {
            kk5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            kk5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : pl.M(16.0f));
            kk5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            kk5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : pl.M(16.0f));
            yhbVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            yhbVar.setTranslationY((z || this.g0 != 0 || H()) ? pl.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(kk5Var2, (Property<kk5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(kk5Var2, (Property<kk5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : pl.M(16.0f)), ObjectAnimator.ofFloat(kk5Var, (Property<kk5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(kk5Var, (Property<kk5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : pl.M(16.0f)), ObjectAnimator.ofFloat(yhbVar, (Property<yhb, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(yhbVar, (Property<yhb, Float>) property2, (z || this.g0 != 0 || H()) ? pl.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(j63.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        u89 u89Var = this.g1;
        if (u89Var == null) {
            u89 u89Var2 = new u89(R.raw.media_mute_unmute, pl.M(28.0f), pl.M(28.0f), true, null);
            this.g1 = u89Var2;
            u89Var2.G *= 1.5f;
            u89Var = u89Var2;
        }
        this.h1.setAnimation(u89Var);
        u89 u89Var3 = this.g1;
        if (!z2) {
            u89Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (u89Var3.b0 > 20) {
                u89Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
            return;
        }
        int i = u89Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        u89Var3.L(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        lfb lfbVar;
        Runnable runnable2;
        qib qibVar;
        kf8 kf8Var = this.C1;
        if (kf8Var == null || (lfbVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        lfbVar.j |= kf8Var.a();
        lfb lfbVar2 = this.L1;
        kf8 kf8Var2 = this.C1;
        File file = lfbVar2.Z0;
        if (file != null) {
            file.delete();
            lfbVar2.Z0 = null;
        }
        ys6 savedFilterState = kf8Var2.getSavedFilterState();
        lfbVar2.a1 = savedFilterState;
        if (lfbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = kf8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = lfbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, lfbVar2.k0 / 2.0f, lfbVar2.l0 / 2.0f);
                    matrix.postRotate(-lfbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    lfbVar2.n0.preScale(lfbVar2.k0 / createBitmap.getWidth(), lfbVar2.l0 / createBitmap.getHeight());
                    lfbVar2.k0 = createBitmap.getWidth();
                    lfbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = lfbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        lfbVar2.Z0.delete();
                    }
                    String k = lfb.k(lfbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    lfbVar2.Z0 = lfb.w(lfbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(lfbVar2.Z0));
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new ag7((Object) lfbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 19));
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
            lfb lfbVar3 = this.L1;
            if (lfbVar3.K || (qibVar = this.Y0) == null) {
                return;
            }
            qibVar.set(lfbVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new hp(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 == null || this.E1 == null) {
            return;
        }
        oib oibVar = this.i0;
        if (oibVar.getMeasuredWidth() <= 0 || oibVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, oibVar.getMeasuredWidth() / 2.0f, oibVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(oibVar.getMeasuredWidth() / oibVar.getMeasuredHeight(), oibVar.getMeasuredHeight() / oibVar.getMeasuredWidth(), oibVar.getMeasuredWidth() / 2.0f, oibVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / oibVar.getMeasuredWidth()) * this.L1.k0, (1.0f / oibVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(oibVar.getMeasuredWidth() / this.L1.i0, oibVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(ky kyVar, boolean z) {
        if (this.B2) {
            return;
        }
        iib iibVar = new iib(kyVar.b(), this.c, null, this.b, new hib(this, (byte) 0));
        iibVar.O1 = A();
        iibVar.setOnDismissListener(new nx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        iibVar.show();
    }

    public final void i() {
        dc8 dc8Var;
        if (this.K) {
            oib oibVar = this.i0;
            float left = oibVar.getLeft();
            float top = oibVar.getTop();
            float measuredWidth = oibVar.getMeasuredWidth();
            float measuredHeight = oibVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            tib tibVar = this.r;
            rectF.offset(tibVar.getX(), tibVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            pl.X1(f, rectF2, rectF, rectF3);
            oibVar.setAlpha(this.J);
            oibVar.setTranslationX((rectF3.left - oibVar.getLeft()) - tibVar.getX());
            oibVar.setTranslationY((rectF3.top - oibVar.getTop()) - tibVar.getY());
            wib wibVar = this.G;
            if (wibVar != null && (dc8Var = wibVar.f) != null) {
                dc8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            oibVar.setScaleX(rectF3.width() / oibVar.getMeasuredWidth());
            oibVar.setScaleY(rectF3.height() / oibVar.getMeasuredHeight());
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
            joc jocVar = this.K0;
            if (z2) {
                jocVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(j63.h).withEndAction(new mhb(this, z, (byte) 2)).start();
                return;
            }
            jocVar.clearAnimation();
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
        lfb lfbVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (lfbVar = this.L1) == null) {
            return;
        }
        lfbVar.f();
        this.L1.j |= this.w1.t0();
        lfb lfbVar2 = this.L1;
        ArrayList arrayList = lfbVar2.T0;
        if (arrayList == null) {
            lfbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        fib fibVar = this.w1;
        lfb lfbVar3 = this.L1;
        fibVar.s0(lfbVar3.T0, false, false, false, false, lfbVar3);
        lfb lfbVar4 = this.L1;
        if (!lfbVar4.K) {
            lfbVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        lfb lfbVar5 = this.L1;
        boolean z = lfbVar5.K;
        boolean D = lfbVar5.D();
        this.L1.T0 = new ArrayList();
        fib fibVar2 = this.w1;
        lfb lfbVar6 = this.L1;
        Bitmap s0 = fibVar2.s0(lfbVar6.T0, true, false, false, !z, lfbVar6);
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
        lfb lfbVar7 = this.L1;
        lfbVar7.P0 = null;
        lfbVar7.R0 = null;
        lfbVar7.Q0 = null;
        int i = this.c;
        ze4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        lfb lfbVar8 = this.L1;
        lfbVar7.P0 = ze4.L(kr5.W(s0, compressFormat, lfbVar8.i0, lfbVar8.j0, 87), null, true, true);
        if (s0 != null && !s0.isRecycled()) {
            s0.recycle();
        }
        lfb lfbVar9 = this.L1;
        if (lfbVar9.u) {
            File file4 = lfbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                lfbVar9 = this.L1;
                lfbVar9.Y0 = null;
            }
            long j = lfbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = lfbVar9.x0;
                if (drawable == null) {
                    drawable = dt8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = lfb.w(i, "webp");
                    lfb lfbVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(lfbVar10.i0, lfbVar10.j0, Bitmap.Config.ARGB_8888);
                    lfb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            ef4.g(e2, true);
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
        lfb lfbVar11 = this.L1;
        if (lfbVar11.u) {
            File file5 = lfbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    ef4.g(e3, true);
                }
                lfbVar11 = this.L1;
                lfbVar11.X0 = null;
            }
            if (lfbVar11.u && lfbVar11.K) {
                int i2 = lfbVar11.k0;
                int i3 = lfbVar11.l0;
                o87 r0 = this.w1.r0();
                if (r0 != null) {
                    h87 h87Var = r0.t0;
                    if (h87Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((h87Var.getChildAt(0) instanceof ld2) && (photoImage = ((ld2) h87Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                    RectF rectF = pl.P;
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
                                        this.L1.X0 = lfb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        ef4.g(e4, true);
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
            fib fibVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            lfb lfbVar12 = this.L1;
            int i8 = lfbVar12.i0;
            Bitmap s02 = fibVar3.s0(arrayList2, false, true, false, false, lfbVar12);
            lfb lfbVar13 = this.L1;
            ze4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            lfb lfbVar14 = this.L1;
            lfbVar13.R0 = ze4.L(kr5.W(s02, compressFormat2, lfbVar14.i0, lfbVar14.j0, 87), null, true, true);
            if (s02 != null && !s02.isRecycled()) {
                s02.recycle();
            }
        }
        if (this.w1.I0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            lfb lfbVar15 = this.L1;
            ze4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            lfb lfbVar16 = this.L1;
            lfbVar15.Q0 = ze4.L(kr5.W(blurBitmap, compressFormat3, lfbVar16.i0, lfbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        xbd xbdVar = this.W0;
        if (xbdVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                pl.r(runnable);
            }
            khb khbVar = new khb(this, (byte) 29);
            this.f2 = khbVar;
            pl.f3(khbVar, 2000L);
            return;
        }
        if (xbdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            xbdVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                xbdVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(xbdVar, (Property<xbd, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new b8a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                vhb vhbVar = new vhb(this, (byte) 0);
                this.f2 = vhbVar;
                pl.f3(vhbVar, 2000L);
            }
        }
    }

    public final void k() {
        lfb lfbVar;
        if (this.w1 == null || (lfbVar = this.L1) == null || !lfbVar.u) {
            return;
        }
        File file = lfbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                ef4.g(e, true);
            }
            lfbVar = this.L1;
            lfbVar.W0 = null;
        }
        lfbVar.W0 = lfb.w(this.c, "webp");
        fib fibVar = this.w1;
        lfb lfbVar2 = this.L1;
        Bitmap s0 = fibVar.s0(lfbVar2.T0, false, false, true, this.P1 != 1, lfbVar2);
        try {
            try {
                s0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (s0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            ef4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                ef4.g(e3, true);
            }
            this.L1.W0 = null;
            if (s0 == null || s0.isRecycled()) {
                return;
            }
        }
        s0.recycle();
    }

    public final void k0() {
        fhb fhbVar = this.r0;
        if (fhbVar != null) {
            fhbVar.dismiss();
            this.r0 = null;
        }
        fhb fhbVar2 = new fhb(this.b, 86400, this.a);
        fhbVar2.K0();
        fhbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? kh7.s1(this.c).j1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        fhbVar2.L0(inputPeer);
        fhbVar2.v1 = this.N;
        fhbVar2.K1 = new lhb(this, (byte) 19);
        fhbVar2.z0(false);
        fhbVar2.I0(1);
        fhbVar2.G0(false);
        fhbVar2.M1 = new lhb(this, (byte) 20);
        fhbVar2.J1 = new qhb(this, (byte) 12);
        this.r0 = fhbVar2;
        fhbVar2.show();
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
        mib mibVar;
        float f2;
        int i2;
        nib nibVar;
        int i3;
        float f3;
        lfb lfbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        cf8 cf8Var;
        af8 af8Var;
        ImageView imageView2;
        int i6;
        lfb lfbVar2;
        fib fibVar;
        fib fibVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        rib ribVar = this.d1;
        if (i != -1 && ribVar != null && ribVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        gta gtaVar = this.q0;
        xzb xzbVar = this.a1;
        is3 is3Var = this.f1;
        rn4 rn4Var = this.o0;
        z81 z81Var = this.k1;
        x89 x89Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                rn4Var.setVisibility(0);
                ribVar.setVisibility(0);
                fib fibVar3 = this.w1;
                if (fibVar3 != null) {
                    fibVar3.E0(null, true);
                }
                is3Var.setVisibility(0);
                lfb lfbVar3 = this.L1;
                if (lfbVar3 == null || !lfbVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                gtaVar.setVisibility(0);
                if (this.P1 == 1) {
                    x89Var.setVisibility(0);
                    z81Var.setVisibility(0);
                } else {
                    lfb lfbVar4 = this.L1;
                    if (lfbVar4 != null && !TextUtils.isEmpty(lfbVar4.y)) {
                        x89Var.setVisibility(8);
                        z81Var.setVisibility(0);
                    }
                }
                xzbVar.setVisibility(0);
            }
            if (i == 0 && (fibVar2 = this.w1) != null) {
                fibVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (fibVar = this.w1) != null) {
                fibVar.X0.setLayerType(2, null);
            }
            fib fibVar4 = this.w1;
            if (fibVar4 != null) {
                fibVar4.I1.b(i != 0);
            }
            ribVar.M.b(i != -1);
            u31.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            if8 if8Var = this.D1;
            if (if8Var != null) {
                if8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            ajb ajbVar = this.n;
            qib qibVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    mib mibVar2 = new mib(this, activity, qibVar);
                    this.s1 = mibVar2;
                    ajbVar.addView(mibVar2.d);
                    ajbVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                lfb lfbVar5 = this.L1;
                if (lfbVar5 != null) {
                    this.s1.setEntry(lfbVar5);
                }
            } else if (i7 == 3) {
                qibVar.a();
                mib mibVar3 = this.s1;
                if (mibVar3 != null) {
                    mibVar3.a.setCropEditorDrawing(mibVar3);
                    mibVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    nib nibVar2 = new nib(this, activity, qibVar);
                    this.t1 = nibVar2;
                    ajbVar.addView(nibVar2.e);
                    ajbVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                qibVar.a();
                nib nibVar3 = this.t1;
                if (nibVar3 != null) {
                    nibVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        kf8 kf8Var = this.C1;
        boolean z4 = kf8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            kf8 kf8Var2 = this.C1;
            this.w2 = kf8Var2;
            FrameLayout toolsView = kf8Var2 != null ? kf8Var2.getToolsView() : null;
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
            if (i7 == 1 && kf8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(kf8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, pl.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(rn4Var, (Property<rn4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.w1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -pl.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property2, pl.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -pl.M(32.0f), f));
                } else if (i7 == 0 && this.w1 != null) {
                    this.w2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(rn4Var, (Property<rn4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -pl.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, pl.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -pl.M(32.0f)));
                }
                mibVar = this.s1;
                if (mibVar == null) {
                    s53 s53Var = mibVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(s53Var, (Property<s53, Float>) property5, 0.0f, 1.0f));
                        s53 s53Var2 = this.s1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(s53Var2, (Property<s53, Float>) property6, pl.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property6, pl.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new rhb(this, (byte) 1));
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
                            arrayList.add(ObjectAnimator.ofFloat(s53Var3, (Property<s53, Float>) property8, f, pl.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property8, f, pl.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.s1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new rhb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                nibVar = this.t1;
                if (nibVar != null) {
                    s53 s53Var4 = nibVar.n;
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
                        fArr2[0] = pl.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(s53Var5, (Property<s53, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.t1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = pl.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.t1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new rhb(this, (byte) 3));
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
                        float M = pl.M(f2);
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
                        float M2 = pl.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.t1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new rhb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(x89Var, (Property<x89, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(z81Var, (Property<z81, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((lfbVar = this.L1) == null || TextUtils.isEmpty(lfbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(is3Var, (Property<is3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (lfbVar2 = this.L1) != null && lfbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(gtaVar, (Property<gta, Float>) property13, fArr12));
                        oib oibVar = this.i0;
                        if (i == i4) {
                            oibVar.setPivotY(oibVar.getMeasuredHeight() * 0.2f);
                            i5 = pl.M(164.0f);
                        } else if (i == 0) {
                            oibVar.setPivotY(oibVar.getMeasuredHeight() * 0.6f);
                            i5 = pl.M(40.0f);
                        } else if (i == 2) {
                            oibVar.setPivotY(f);
                            i5 = xzbVar.getContentHeight() + pl.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (oibVar.getHeight() - ((int) oibVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(oibVar, (Property<oib, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(oibVar, (Property<oib, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(oibVar, (Property<oib, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        cf8Var = this.G1;
                        if (cf8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(cf8Var, (Property<cf8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        af8Var = this.F1;
                        if (af8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(af8Var, (Property<af8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(ribVar, (Property<rib, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        qfb qfbVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(qfbVar, (Property<qfb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(qfbVar, (Property<qfb, Float>) property14, (i != -1 || i == 2) ? f5 : pl.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? pl.M(68.0f) : pl.M(64.0f) + (-(pl.M(12.0f) + ribVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - pl.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(z81Var, (Property<z81, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(x89Var, (Property<x89, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(is3Var, (Property<is3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new eib(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (xzbVar != null) {
                            lfb lfbVar6 = this.L1;
                            boolean z5 = (lfbVar6 == null || !lfbVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (xzbVar.k0 != z5 || !z2) {
                                xzbVar.k0 = z5;
                                if (!z2) {
                                    xzbVar.j0.f(z5, true);
                                }
                                xzbVar.invalidate();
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
                        this.s2.addListener(new kx0(this, i7, i, (byte) 4));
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
                arrayList.add(ObjectAnimator.ofFloat(x89Var, (Property<x89, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(z81Var, (Property<z81, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((lfbVar = this.L1) == null || TextUtils.isEmpty(lfbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(is3Var, (Property<is3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(gtaVar, (Property<gta, Float>) property13, fArr122));
                oib oibVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(oibVar2, (Property<oib, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(oibVar2, (Property<oib, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                cf8Var = this.G1;
                if (cf8Var != null) {
                }
                af8Var = this.F1;
                if (af8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(ribVar, (Property<rib, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                qfb qfbVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(qfbVar2, (Property<qfb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(qfbVar2, (Property<qfb, Float>) property142, (i != -1 || i == 2) ? f5 : pl.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? pl.M(68.0f) : pl.M(64.0f) + (-(pl.M(12.0f) + ribVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - pl.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(z81Var, (Property<z81, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(x89Var, (Property<x89, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(is3Var, (Property<is3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (xzbVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        mibVar = this.s1;
        if (mibVar == null) {
        }
        nibVar = this.t1;
        if (nibVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(x89Var, (Property<x89, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(z81Var, (Property<z81, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((lfbVar = this.L1) == null || TextUtils.isEmpty(lfbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(is3Var, (Property<is3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(gtaVar, (Property<gta, Float>) property132, fArr1222));
        oib oibVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(oibVar22, (Property<oib, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(oibVar22, (Property<oib, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        cf8Var = this.G1;
        if (cf8Var != null) {
        }
        af8Var = this.F1;
        if (af8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(ribVar, (Property<rib, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        qfb qfbVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(qfbVar22, (Property<qfb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(qfbVar22, (Property<qfb, Float>) property1422, (i != -1 || i == 2) ? f5 : pl.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? pl.M(68.0f) : pl.M(64.0f) + (-(pl.M(12.0f) + ribVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - pl.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(z81Var, (Property<z81, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(x89Var, (Property<x89, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(is3Var, (Property<is3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (xzbVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        l66 l66Var = this.E;
        if (l66Var != null) {
            l66Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        gib gibVar;
        byte b = this.g0;
        vm2 vm2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !vm2Var.e && !H(), z);
        pib pibVar = this.B0;
        boolean i = pibVar.i();
        wm2 wm2Var = this.H0;
        wm2Var.setSelected(i);
        c0(this.o0, vm2Var == null || !vm2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || vm2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (gibVar = this.C0) == null || !gibVar.a || vm2Var.e || pibVar.i()) ? false : true, z);
        c0(wm2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || vm2Var.e) ? false : true, z);
        c0(this.I0, vm2Var.e, z);
        this.P0.e(z, pibVar.i() ? pibVar.getFilledProgress() : 0.0f);
        boolean z3 = vm2Var.e;
        ok5 ok5Var = this.o1;
        if (z3) {
            ok5Var.w();
        } else {
            ok5Var.f(true);
        }
        f(this.b2, z);
        pl.R3(this.T0, this.P1 == -1 && this.g0 == 0, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z2 = true;
        }
        pl.R3(this.S0, z2, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = kh7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = kh7.e1().getFloat("frontflash_warmth", 0.9f);
            tn4 tn4Var = this.s;
            tn4Var.o = f;
            tn4Var.n = tn4.f(f);
            tn4Var.g();
            tn4Var.p = kh7.e1().getFloat("frontflash_intensity", 1.0f);
            tn4Var.i();
        }
    }

    public final void n0() {
        b1c b1cVar = this.I0;
        b1cVar.setTranslationX(-0.0f);
        float alpha = (b1cVar.getAlpha() * pl.M(46.0f)) + 0.0f;
        c1c c1cVar = this.G0;
        c1cVar.setTranslationX(-alpha);
        float alpha2 = (c1cVar.getAlpha() * pl.M(46.0f)) + alpha;
        wm2 wm2Var = this.H0;
        wm2Var.setTranslationX(-alpha2);
        float alpha3 = (wm2Var.getAlpha() * pl.M(46.0f)) + alpha2;
        b1c b1cVar2 = this.F0;
        b1cVar2.setTranslationX(-alpha3);
        float alpha4 = (b1cVar2.getAlpha() * pl.M(46.0f)) + alpha3;
        rn4 rn4Var = this.o0;
        rn4Var.setTranslationX(0.0f);
        uw uwVar = this.J0.a;
        uwVar.setPadding((int) ((rn4Var.getAlpha() * pl.M(46.0f)) + 0.0f + pl.M(8.0f)), 0, (int) (alpha4 + pl.M(8.0f)), 0);
        uwVar.invalidate();
    }

    public final void o() {
        gib gibVar = this.C0;
        if (gibVar == null || gibVar.getTextureView() == null) {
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
                f += pl.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.d2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        u89 u89Var = this.i1;
        if (u89Var != null) {
            int[] iArr = u89Var.e;
            lfb lfbVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (lfbVar == null || !lfbVar.y0) ? 0 : iArr[0] - 1;
                u89Var.J(i2, false, true);
                this.i1.L(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (lfbVar != null && lfbVar.y0) {
                i = iArr[0];
            }
            u89Var.L(i);
            u89 u89Var2 = this.i1;
            if (u89Var2 != null) {
                u89Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            fhb fhbVar = this.r0;
            if (fhbVar != null) {
                fhbVar.dismiss();
                this.r0 = null;
            }
            lfb lfbVar = this.L1;
            long j = 0;
            byte b = 0;
            if (lfbVar != null && !lfbVar.h) {
                if ((this.w && lfbVar.g) || lfbVar.b != 0) {
                    lfbVar.j = false;
                }
                lfbVar.i(false);
            }
            this.L1 = null;
            ckc ckcVar = this.S;
            qib qibVar = this.Y0;
            if (ckcVar == null || qibVar == null) {
                if (qibVar != null && !z) {
                    qibVar.set(null);
                }
                e(0.0f, z, new khb(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                rx4.a().c(this.A2);
                int i = this.c;
                rt7.f(i).n(this, rt7.D5);
                rt7.f(i).n(this, rt7.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            bnc bncVar = qibVar.E;
            if (bncVar != null) {
                bncVar.f0();
                qibVar.E.l0();
                qibVar.E = null;
            }
            bnc bncVar2 = qibVar.y;
            if (bncVar2 != null) {
                j = bncVar2.S();
                qibVar.y.f0();
                qibVar.y.l0();
                qibVar.y = null;
            }
            bnc bncVar3 = qibVar.e;
            if (bncVar3 != null) {
                j = bncVar3.S();
                qibVar.e.f0();
                qibVar.e.l0();
                qibVar.e = null;
            }
            ckcVar.a(Long.valueOf(j), new mhb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        khb khbVar = new khb(this, (byte) 3);
        fib fibVar = this.w1;
        lfb lfbVar = this.L1;
        if (fibVar == null || lfbVar == null) {
            khbVar.run();
            return;
        }
        lfbVar.f();
        boolean t0 = fibVar.t0();
        boolean z = fibVar.I0.getPainting().E;
        Utilities.g.b(new uca(this, fibVar, lfbVar.i0, lfbVar.j0, lfbVar, z, t0, khbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new gib(this, activity, kh7.e1().getBoolean("stories_camera", false));
        lc9 lc9Var = this.P0;
        if (lc9Var != null) {
            lc9Var.h0 = 0.0f;
            lc9Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new qhb(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : pl.M(46.0f));
        this.B0.setCameraView(this.C0);
        if (kh7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            kh7.e1().edit().putInt("storyhint2", kh7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!eu3.g0(this.C0.getContext()) || !kh7.e1().getBoolean("dualcam", eu3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && kh7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        hd1 hd1Var = this.D0;
        if (hd1Var == null) {
            hd1Var = new hd1(activity, new lhb(this, (byte) 4));
            this.D0 = hd1Var;
        }
        hd1Var.a(this.C0);
        u0a u0aVar = this.E0;
        if (u0aVar != null) {
            pib pibVar = this.B0;
            Object blurRenderNode = pibVar.getBlurRenderNode();
            u0aVar.G = pibVar;
            u0aVar.H = blurRenderNode;
            u0aVar.invalidate();
        }
    }

    public final boolean q0() {
        gib gibVar;
        if ((!this.Q1 && !this.R1) || (gibVar = this.C0) == null || !gibVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        lfb lfbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (lfbVar = this.L1) == null) {
            return;
        }
        boolean z = lfbVar.K;
        byte b = 1;
        qib qibVar = this.Y0;
        byte b2 = 0;
        if (z) {
            bitmap = null;
        } else {
            if (lfbVar.Z0 == null) {
                q = qibVar.getPhotoBitmap();
            } else {
                qhb qhbVar = new qhb(this, (byte) 4);
                Point point = pl.q;
                q = lfb.q(qhbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            amc textureView = qibVar.getTextureView();
            int orientation = qibVar.getOrientation();
            lfb lfbVar2 = this.L1;
            kf8 kf8Var = new kf8(this.b, textureView, bitmap, null, orientation, lfbVar2 != null ? lfbVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = kf8Var;
            this.r.addView(kf8Var);
            if8 if8Var = this.D1;
            if (if8Var != null) {
                if8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            qibVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            af8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            oib oibVar = this.i0;
            if (blurControl != null) {
                oibVar.addView(blurControl);
            }
            cf8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                oibVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new shb(this, b2));
            this.C1.getCancelTextView().setOnClickListener(new shb(this, b));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(pl.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        jx4 jx4Var = this.N0;
        pib pibVar = this.B0;
        if (jx4Var != null) {
            boolean z2 = pibVar != null && pibVar.i();
            jx4 jx4Var2 = this.N0;
            if (z2 == jx4Var2.Q) {
                return;
            } else {
                jx4Var = jx4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (jx4Var != null) {
            v();
        }
        jx4 jx4Var3 = new jx4(this, this.c, this.b, this.a, this.n2, z, !z, pibVar != null && pibVar.i());
        this.N0 = jx4Var3;
        jx4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(pibVar.i());
        this.N0.setMaxCount(Math.min(10, rm2.b() - pibVar.getFilledCount()));
        this.N0.setOnBackClickListener(new khb(this, (byte) 16));
        byte b = 2;
        this.N0.setOnSelectListener(new fq2(this, z, b));
        this.N0.setOnSelectMultipleListener(new vl6(this, b));
        f96 f96Var = this.m2;
        if (f96Var != null) {
            yr0 yr0Var = this.N0.e;
            yr0Var.B = f96Var;
            yr0Var.k0();
        }
        this.n.addView(this.N0, j0f.e(-1, -1, rt7.D1));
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
        lfb lfbVar;
        qib qibVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        eh9 renderView;
        oib oibVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        qib qibVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = qibVar2.getPaintSize();
        lfb lfbVar2 = this.L1;
        Bitmap decodeFile = (lfbVar2 == null || !(lfbVar2.c || lfbVar2.g || this.I1 != null) || (file2 = lfbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        lfb lfbVar3 = this.L1;
        boolean z6 = false;
        if (lfbVar3 == null || (!(lfbVar3.c || lfbVar3.g || this.I1 != null) || (file = lfbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                oib oibVar2 = this.i0;
                int measuredWidth = oibVar2.getMeasuredWidth();
                int measuredHeight = oibVar2.getMeasuredHeight();
                lfbVar = this.L1;
                if (lfbVar != null || lfbVar.M) {
                    qibVar = qibVar2;
                    z2 = false;
                } else {
                    qibVar = qibVar2;
                    z2 = true;
                }
                File file3 = lfbVar != null ? null : lfbVar.L;
                if (lfbVar == null && lfbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (lfbVar != null || lfbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = qibVar.getOrientation();
                lfb lfbVar4 = this.L1;
                ArrayList arrayList = lfbVar4 != null ? lfbVar4.T0 : null;
                os6 os6Var = new os6();
                m10 m10Var = this.t0;
                qib qibVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                fib fibVar = new fib(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, lfbVar4, measuredWidth, measuredHeight, os6Var, this.s0, this.a, m10Var, qibVar3);
                this.w1 = fibVar;
                lfb lfbVar5 = this.L1;
                fibVar.setHasAudio(lfbVar5 == null && lfbVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    oibVar = oibVar2;
                    oibVar.addView(this.x1);
                } else {
                    oibVar = oibVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    oibVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    oibVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    oibVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    oibVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new khb(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new khb(this, (byte) 14));
                fib fibVar2 = this.w1;
                fibVar2.L0.setVisibility(0);
                fibVar2.I0.setVisibility(0);
                fibVar2.J0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        oib oibVar22 = this.i0;
        int measuredWidth2 = oibVar22.getMeasuredWidth();
        int measuredHeight2 = oibVar22.getMeasuredHeight();
        lfbVar = this.L1;
        if (lfbVar != null) {
        }
        qibVar = qibVar2;
        z2 = false;
        if (lfbVar != null) {
        }
        if (lfbVar == null) {
        }
        z3 = false;
        if (lfbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = qibVar.getOrientation();
        lfb lfbVar42 = this.L1;
        ArrayList arrayList2 = lfbVar42 != null ? lfbVar42.T0 : null;
        os6 os6Var2 = new os6();
        m10 m10Var2 = this.t0;
        qib qibVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        fib fibVar3 = new fib(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, lfbVar42, measuredWidth2, measuredHeight2, os6Var2, this.s0, this.a, m10Var2, qibVar32);
        this.w1 = fibVar3;
        lfb lfbVar52 = this.L1;
        fibVar3.setHasAudio(lfbVar52 == null && lfbVar52.y != null);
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
        this.w1.setOnDoneButtonClickedListener(new khb(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new khb(this, (byte) 14));
        fib fibVar22 = this.w1;
        fibVar22.L0.setVisibility(0);
        fibVar22.I0.setVisibility(0);
        fibVar22.J0.setVisibility(0);
    }

    public final void u(boolean z) {
        hd1 hd1Var = this.D0;
        if (hd1Var != null) {
            hd1Var.f = null;
            Utilities.e.a((f59) hd1Var.h);
            this.D0 = null;
            pib pibVar = this.B0;
            if (pibVar != null) {
                pibVar.c.b(null);
            }
        }
        u0a u0aVar = this.E0;
        if (u0aVar != null) {
            u0aVar.G = null;
            u0aVar.H = null;
            u0aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new khb(this, (byte) 9));
                return;
            }
            b0(new khb(this, (byte) 10));
            this.C0.destroy(true, null);
            pl.D2(this.C0);
            pib pibVar2 = this.B0;
            if (pibVar2 != null) {
                pibVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        jx4 jx4Var = this.N0;
        if (jx4Var == null) {
            return;
        }
        this.n.removeView(jx4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        axa axaVar = this.p2;
        if (axaVar != null) {
            axaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        kf8 kf8Var = this.C1;
        if (kf8Var == null) {
            return;
        }
        kf8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        oib oibVar = this.i0;
        if (textureView != null) {
            oibVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        af8 af8Var = this.F1;
        if (af8Var != null) {
            oibVar.removeView(af8Var);
            this.F1 = null;
        }
        cf8 cf8Var = this.G1;
        if (cf8Var != null) {
            oibVar.removeView(cf8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        fib fibVar = this.w1;
        if (fibVar != null) {
            fibVar.L0.removeAllViews();
            fib fibVar2 = this.w1;
            gd1 gd1Var = fibVar2.e2;
            if (gd1Var != null) {
                gd1Var.b.c();
                hd1 hd1Var = gd1Var.c;
                if (hd1Var != null) {
                    hd1Var.e();
                    gd1Var.c = null;
                }
            }
            fibVar2.I0.h();
            fibVar2.L0.setVisibility(8);
            fibVar2.K0.setVisibility(8);
            fibVar2.y0.postRunnable(new cl6((byte) 12));
            y28 y28Var = fibVar2.i2;
            if (y28Var != null) {
                y28Var.dismiss();
            }
            ko2 ko2Var = fibVar2.N1;
            if (ko2Var != null) {
                ko2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            eh9 eh9Var = this.x1;
            oib oibVar = this.i0;
            if (eh9Var != null) {
                oibVar.removeView(eh9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                oibVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                oibVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                oibVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                oibVar.removeView(view4);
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
