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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ugb implements jr7 {
    public static ugb H2;
    public dm2 A0;
    public View A1;
    public final pfb A2;
    public final igb B0;
    public View B1;
    public boolean B2;
    public zfb C0;
    public ld8 C1;
    public boolean C2;
    public uc1 D0;
    public final jd8 D1;
    public boolean D2;
    public final h56 E;
    public final wy9 E0;
    public TextureView E1;
    public egb E2;
    public ValueAnimator F;
    public final ryb F0;
    public bd8 F1;
    public float F2;
    public pgb G;
    public final syb G0;
    public dd8 G1;
    public ValueAnimator G2;
    public float H;
    public final im2 H0;
    public File H1;
    public final RectF I;
    public final ryb I0;
    public ArrayList I1;
    public float J;
    public final hm2 J0;
    public ArrayList J1;
    public boolean K;
    public final vlc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public cdb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public gw4 N0;
    public long N1;
    public long O;
    public ds3 O0;
    public boolean O1;
    public boolean P;
    public final la9 P0;
    public int P1;
    public final on Q;
    public final o51 Q0;
    public boolean Q1;
    public Runnable R;
    public final rfb R0;
    public boolean R1;
    public phc S;
    public final om4 S0;
    public boolean S1;
    public int T;
    public final om4 T0;
    public boolean T1;
    public int U;
    public final hj5 U0;
    public float U1;
    public int V;
    public final hj5 V0;
    public int V1;
    public boolean W;
    public final j9d W0;
    public boolean W1;
    public boolean X;
    public final lj5 X0;
    public boolean X1;
    public boolean Y;
    public final jgb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final d73 a;
    public int a0;
    public final nxb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final mlc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final zq8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final kgb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final qfb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final nr3 f1;
    public Runnable f2;
    public byte g0;
    public r69 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final u69 h1;
    public sdb h2;
    public final hgb i0;
    public r69 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final m81 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final lj5 l1;
    public boolean l2;
    public final hdb m0;
    public final lj5 m1;
    public a86 m2;
    public final tgb n;
    public final FrameLayout n0;
    public final lj5 n1;
    public ir6 n2;
    public final om4 o0;
    public final lj5 o1;
    public ValueAnimator o2;
    public final d7a p0;
    public final ar8 p1;
    public tua p2;
    public final dra q0;
    public final mac q1;
    public Boolean q2;
    public final mgb r;
    public yeb r0;
    public kc1 r1;
    public ffb r2;
    public final qm4 s;
    public final em0 s0;
    public fgb s1;
    public AnimatorSet s2;
    public final y00 t0;
    public ggb t1;
    public boolean t2;
    public final hv8 u0;
    public final nxb u1;
    public int u2;
    public boolean v0;
    public final o51 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public yfb w1;
    public qgb w2;
    public long x;
    public String x0;
    public if9 x1;
    public boolean x2;
    public lgb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public dfb y2;
    public web z0;
    public View z1;
    public lm3 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [pfb] */
    public ugb(Activity activity, int i) {
        d73 d73Var = new d73();
        this.a = d73Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new on((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new web();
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
        ufb ufbVar = new ufb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new nw4() { // from class: pfb
            @Override // nw4
            public final void a(kw4 kw4Var, int[] iArr) {
                la9 la9Var = ugb.this.P0;
                if (la9Var != null) {
                    la9Var.h();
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
        gl.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        tgb tgbVar = new tgb(this, activity);
        this.n = tgbVar;
        byte b = 7;
        jfb jfbVar = new jfb(this, b);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(tgbVar, jfbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        qm4 qm4Var = new qm4(activity, windowManager, this.n, layoutParams);
        this.s = qm4Var;
        qm4Var.a(new cgb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        tgb tgbVar2 = this.n;
        mgb mgbVar = new mgb(this, activity);
        this.r = mgbVar;
        tgbVar2.addView(mgbVar);
        mgb mgbVar2 = this.r;
        hgb hgbVar = new hgb(this, activity);
        this.i0 = hgbVar;
        mgbVar2.addView(hgbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new em0(this.i0);
        this.t0 = new y00();
        mgb mgbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        mgbVar3.addView(frameLayout);
        mgb mgbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        mgbVar4.addView(frameLayout2);
        mgb mgbVar5 = this.r;
        hdb hdbVar = new hdb((byte) 1, activity, this);
        this.m0 = hdbVar;
        mgbVar5.addView(hdbVar);
        byte b2 = 8;
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        mgb mgbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        mgbVar6.addView(frameLayout3);
        h31.a(this.n, new az((byte) 16));
        igb igbVar = new igb(this, activity, this.s0, this.r, d73Var);
        this.B0 = igbVar;
        tgb tgbVar3 = this.n;
        Objects.requireNonNull(tgbVar3);
        igbVar.setCancelGestures(new ubb(tgbVar3, b));
        this.B0.setResetState(new dfb(this, (byte) 21));
        this.i0.addView(this.B0, uxe.e(-1, -1, nr7.D1));
        this.B0.setOnClickListener(new lfb(this, (byte) 13));
        hgb hgbVar2 = this.i0;
        boolean z = this.K;
        hgbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        hgb hgbVar3 = this.i0;
        float M = gl.M(12.0f);
        xi xiVar = bnc.a;
        hgbVar3.setOutlineProvider(new zmc(0, M));
        this.i0.setClipToOutline(true);
        dfb dfbVar = new dfb(this, (byte) 22);
        jd8 jd8Var = new jd8(activity);
        jd8Var.a = new TextPaint(1);
        jd8Var.b = new TextPaint(1);
        q53 q53Var = q53.h;
        jd8Var.s = new lm(jd8Var, 0L, 350L, q53Var);
        jd8Var.J = new a78(jd8Var, (byte) 9);
        jd8Var.y = dfbVar;
        this.D1 = jd8Var;
        jgb jgbVar = new jgb(this, activity, this.s0, this.t0);
        this.Y0 = jgbVar;
        jgbVar.setCollageView(this.B0);
        jgb jgbVar2 = this.Y0;
        jgbVar2.w = new dfb(this, (byte) 23);
        jgbVar2.setOnTapListener(new dfb(this, (byte) 24));
        this.Y0.setVisibility(8);
        jgb jgbVar3 = this.Y0;
        jgbVar3.O = new dfb(this, (byte) 25);
        this.i0.addView(jgbVar3, uxe.e(-1, -1, nr7.D1));
        this.i0.addView(this.D1, uxe.e(-1, -1, nr7.D1));
        tgb tgbVar4 = this.n;
        byte b3 = 13;
        kgb kgbVar = new kgb(this, activity, tgbVar4, tgbVar4, this.r, d73Var, this.s0);
        this.d1 = kgbVar;
        kgbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new vka((byte) 15));
        h31.a(this.m0, new fy(this, (byte) 21));
        this.d1.setOnHeightUpdate(new efb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new efb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new efb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new efb(this, b));
        hv8 hv8Var = new hv8(b3, activity, this);
        this.u0 = hv8Var;
        this.r.addView(hv8Var);
        nxb nxbVar = new nxb(activity, this.r, this.i0, d73Var, this.s0);
        this.a1 = nxbVar;
        nxbVar.setOnTimelineClick(new dfb(this, (byte) 17));
        this.a1.setOnHeightChange(new dfb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, uxe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        mlc mlcVar = new mlc(activity);
        this.b1 = mlcVar;
        mlcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, uxe.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, uxe.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, uxe.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        nxb nxbVar2 = new nxb(activity, this.r, this.i0, d73Var, this.s0);
        this.u1 = nxbVar2;
        nxbVar2.Y0 = true;
        nxbVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, uxe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        qfb qfbVar = new qfb(this, activity, d73Var, this.s0);
        this.e1 = qfbVar;
        qfbVar.setVisibility(8);
        this.m0.addView(this.e1, uxe.e(-1, -2, 85));
        om4 om4Var = new om4(activity);
        this.o0 = om4Var;
        om4Var.setContentDescription(ve6.M0(2131754874, null));
        om4 om4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        om4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        om4 om4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        om4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(ctb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new lfb(this, (byte) 2));
        this.j0.addView(this.o0, uxe.e(56, 56, 51));
        this.s.a(this.o0);
        d7a d7aVar = new d7a(activity, i);
        this.p0 = d7aVar;
        d7aVar.a(false, false);
        this.p0.setOnClickListener(new e29(this, activity, (byte) 28));
        this.j0.addView(this.p0, uxe.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        dra draVar = new dra(activity);
        this.q0 = draVar;
        draVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(gl.o());
        this.q0.l(ve6.M0(2131746072, null), false);
        this.q0.getPaint().setShadowLayer(gl.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(gl.M(144.0f));
        this.j0.addView(this.q0, uxe.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, uxe.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        efb efbVar = new efb(this, b2);
        tgb tgbVar5 = this.n;
        nr3 nr3Var = new nr3(activity);
        nr3Var.x = true;
        nr3Var.y = true;
        nr3Var.h = efbVar;
        nr3Var.a = i;
        nr3Var.b = tgbVar5;
        nr3Var.setScaleType(scaleType);
        nr3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        nr3Var.setBackground(ctb.f0(553648127, 1, -1));
        nr3Var.setVisibility(8);
        nr3Var.setAlpha(0.0f);
        nr3Var.setOnClickListener(new ri3(nr3Var, (byte) 4));
        nr3Var.f = new fj2(gl.M(18.0f), gl.M(2.0f), -1);
        nr3Var.d();
        this.f1 = nr3Var;
        lj5 lj5Var = new lj5(activity, 1);
        lj5Var.o(1.0f, -71.0f);
        lj5Var.d = 2000L;
        lj5Var.V = false;
        lj5Var.I.r(true, false);
        this.l1 = lj5Var;
        lj5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.l1, uxe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        u69 u69Var = new u69(activity);
        this.h1 = u69Var;
        u69Var.setScaleType(scaleType);
        u69 u69Var2 = this.h1;
        cdb cdbVar = this.L1;
        u69Var2.setImageResource((cdbVar == null || !cdbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(ctb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new lfb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        m81 m81Var = new m81(activity);
        this.k1 = m81Var;
        m81Var.setBackground(ctb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new lfb(this, (byte) 4));
        this.k0.addView(this.k1, uxe.r(46, 56, 53));
        this.k0.addView(this.h1, uxe.r(46, 56, 53));
        this.k0.addView(this.f1, uxe.e(46, 56, 53));
        ryb rybVar = new ryb(activity);
        this.F0 = rybVar;
        rybVar.setBackground(ctb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new lfb(this, (byte) 5));
        this.F0.setOnLongClickListener(new xs(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, uxe.e(56, 56, 53));
        syb sybVar = new syb(activity);
        this.G0 = sybVar;
        sybVar.setContentDescription(ve6.M0(2131754882, null));
        this.G0.setOnClickListener(new lfb(this, (byte) 6));
        boolean g0 = jt3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, uxe.e(56, 56, 53));
        im2 im2Var = new im2(activity);
        this.H0 = im2Var;
        im2Var.setContentDescription(ve6.M0(2131754891, null));
        this.H0.setBackground(ctb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (dm2) dm2.a().get(6);
        }
        this.H0.setOnClickListener(new lfb(this, (byte) 7));
        this.H0.a(new em2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, uxe.e(56, 56, 53));
        ryb rybVar2 = new ryb(activity);
        this.I0 = rybVar2;
        rybVar2.setContentDescription(ve6.M0(2131754890, null));
        this.I0.setBackground(ctb.f0(553648127, 1, -1));
        this.I0.a(new em2(new dm2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new lfb(this, b2));
        this.s.a(this.I0);
        this.j0.addView(this.I0, uxe.e(56, 56, 53));
        hm2 hm2Var = new hm2(activity, this.s);
        this.J0 = hm2Var;
        hm2Var.a.z0(6);
        this.J0.setSelected((dm2) null);
        this.J0.setOnLayoutClick(new efb(this, (byte) 9));
        this.j0.addView(this.J0, uxe.e(-1, 56, 53));
        lj5 lj5Var2 = new lj5(activity, 1);
        lj5Var2.o(1.0f, -20.0f);
        lj5Var2.d = 5000L;
        lj5Var2.j(true);
        lj5Var2.u(ve6.M0(2131744362, null));
        lj5Var2.r0 = new nxa((byte) 4);
        this.m1 = lj5Var2;
        lj5Var2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.m1, uxe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        lj5 lj5Var3 = new lj5(activity, 2);
        lj5Var3.o(0.0f, 28.0f);
        lj5Var3.d = 5000L;
        lj5Var3.q(true);
        this.n1 = lj5Var3;
        this.j0.addView(lj5Var3, uxe.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        lj5 lj5Var4 = new lj5(activity, 1);
        lj5Var4.o(1.0f, -20.0f);
        lj5Var4.d = 5000L;
        lj5Var4.u(ve6.M0(2131744350, null));
        this.o1 = lj5Var4;
        lj5Var4.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.o1, uxe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        vlc vlcVar = new vlc(activity);
        Paint paint = new Paint(1);
        vlcVar.a = paint;
        Paint paint2 = new Paint(1);
        vlcVar.b = paint2;
        vlcVar.e = new lm(vlcVar, 0L, 250L, q53Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        gn gnVar = new gn(false, true, true);
        vlcVar.c = gnVar;
        gnVar.n(0.3f, 250L, q53Var);
        gnVar.w(gl.M(13.0f));
        gnVar.u(-1);
        gnVar.x(gl.o());
        gnVar.setCallback(vlcVar);
        gnVar.b = 1;
        vlcVar.a(0L, false);
        this.K0 = vlcVar;
        i0(false, false);
        this.j0.addView(this.K0, uxe.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R();
        la9 la9Var = new la9(activity);
        this.P0 = la9Var;
        la9Var.setDelegate(ufbVar);
        la9 la9Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        la9Var2.o0 = -1.0f;
        la9Var2.p0 = z2;
        la9Var2.invalidate();
        this.l0.addView(this.P0, uxe.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        o51 o51Var = new o51(d73Var, activity, true);
        this.Q0 = o51Var;
        o51Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(ve6.M0(2131748534, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, uxe.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new lfb(this, (byte) 9));
        lj5 lj5Var5 = new lj5(activity, 3);
        lj5Var5.q(true);
        lj5Var5.u(ve6.M0(2131744360, null));
        lj5Var5.h = gl.M(320.0f);
        lj5Var5.d = 5000L;
        lj5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = lj5Var5;
        this.l0.addView(lj5Var5, uxe.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        j9d j9dVar = new j9d(activity);
        this.W0 = j9dVar;
        j9dVar.N = false;
        j9dVar.setAlpha(0.0f);
        this.l0.addView(this.W0, uxe.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new jfb(this, (byte) 8));
        j9d j9dVar2 = this.W0;
        this.U1 = 0.0f;
        j9dVar2.b(false, 0.0f);
        wy9 wy9Var = new wy9(activity, i, new dfb(this, (byte) 20));
        this.E0 = wy9Var;
        wy9Var.c = new efb(this, (byte) 10);
        this.l0.addView(wy9Var, uxe.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        rfb rfbVar = new rfb(this, activity);
        this.R0 = rfbVar;
        rfbVar.setOnSwitchModeListener(new efb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new efb(this, (byte) 12));
        this.n0.addView(this.R0, uxe.e(-1, 48, 55));
        this.s.a(this.R0);
        om4 om4Var4 = new om4(activity);
        this.S0 = om4Var4;
        om4Var4.setContentDescription(ve6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(ctb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, uxe.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new lfb(this, (byte) 10));
        om4 om4Var5 = new om4(activity);
        this.T0 = om4Var5;
        om4Var5.setContentDescription(ve6.M0(2131748536, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(ctb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, uxe.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new lfb(this, (byte) 11));
        hj5 hj5Var = new hj5(activity);
        this.U0 = hj5Var;
        this.n0.addView(hj5Var, uxe.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        hj5 hj5Var2 = new hj5(activity);
        this.V0 = hj5Var2;
        hj5Var2.a.t(ve6.M0(2131744349, null), false, true);
        hj5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, uxe.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        o51 o51Var2 = new o51(d73Var, activity, true);
        o51Var2.setRoundRadius(24);
        this.v1 = o51Var2;
        o51Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(ve6.M0(2131744335, null), false, true);
        this.v1.setOnClickListener(new lfb(this, (byte) 12));
        this.n0.addView(this.v1, uxe.d(-1, 48.0f, nr7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        zq8 zq8Var = new zq8(activity);
        zq8Var.b = new ArrayList();
        zq8Var.e = true;
        zq8Var.h = true;
        View view = new View(activity);
        zq8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        zq8Var.addView(view, uxe.e(-1, -1, nr7.D1));
        zq8Var.a(0, R.drawable.media_draw, ve6.M0(2131754809, null));
        zq8Var.a(2, R.drawable.msg_photo_sticker, ve6.M0(2131754751, null));
        zq8Var.a(1, R.drawable.msg_photo_text2, ve6.M0(2131754802, null));
        zq8Var.a(3, R.drawable.media_crop, ve6.M0(2131751656, null));
        zq8Var.a(4, R.drawable.msg_photo_settings, ve6.M0(2131754806, null));
        String M0 = ve6.M0(2131745360, null);
        zq8Var.d = M0;
        zq8Var.e = true;
        yq8 yq8Var = new yq8(zq8Var, activity, M0, true);
        zq8Var.c = yq8Var;
        yq8Var.setContentDescription(ve6.M0(2131745360, null));
        zq8Var.addView(zq8Var.c, uxe.c(-2.0f, -2));
        zq8Var.e();
        this.c1 = zq8Var;
        zq8Var.setVisibility(8);
        this.c1.setOnClickListener(new efb(this, (byte) 13));
        this.n0.addView(this.c1, uxe.e(-1, 52, 23));
        mac macVar = new mac(activity);
        this.q1 = macVar;
        macVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, uxe.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        ar8 ar8Var = new ar8(activity, i, d73Var);
        this.p1 = ar8Var;
        this.i0.addView(ar8Var, uxe.e(-1, -1, nr7.D1));
        m0(false);
    }

    public static ugb D(Activity activity, int i) {
        ugb ugbVar = H2;
        if (ugbVar != null && (ugbVar.b != activity || ugbVar.c != i)) {
            ugbVar.p(false);
            ugbVar = null;
            H2 = null;
        }
        if (ugbVar != null) {
            return ugbVar;
        }
        ugb ugbVar2 = new ugb(activity, i);
        H2 = ugbVar2;
        return ugbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = m00.e(context, R.drawable.story_camera);
        int M = gl.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new dgb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        ugb ugbVar = H2;
        if (ugbVar != null) {
            ugbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        cdb cdbVar = this.L1;
        if (cdbVar != null) {
            return cdbVar.r();
        }
        return 1;
    }

    public final String B() {
        zfb zfbVar = this.C0;
        if (zfbVar == null || zfbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.v2.get(this.u2);
    }

    public final ds3 C() {
        if (this.O0 == null) {
            ds3 ds3Var = new ds3(this.b);
            this.O0 = ds3Var;
            this.l0.addView(ds3Var, uxe.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        zfb zfbVar = this.C0;
        if (zfbVar == null || zfbVar.getCameraSession() == null) {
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
            r69 r69Var = new r69(R.raw.sun_outline, gl.M(28.0f), gl.M(28.0f), true, null);
            this.i1 = r69Var;
            r69Var.h = true;
            cdb cdbVar = this.L1;
            if (cdbVar == null || !cdbVar.y0) {
                r69Var.K(0);
                this.i1.H(0);
            } else {
                r69Var.H(35);
                this.i1.K(36);
            }
            this.i1.a0 = true;
            int v0 = ctb.v0(ctb.J9, this.a);
            this.i1.L(v0, "Sunny");
            this.i1.L(v0, "Path 6");
            this.i1.L(v0, "Path");
            this.i1.L(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(ctb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new lfb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, uxe.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        yfb yfbVar = this.w1;
        if (yfbVar == null) {
            return;
        }
        this.w2 = null;
        yfbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-gl.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(gl.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-gl.M(32.0f));
        this.w1.setVisibility(8);
    }

    public final boolean H() {
        return !this.b2 && (this.B0.i() ? this.B0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        gw4 gw4Var;
        if (this.X || (gw4Var = this.N0) == null) {
            return false;
        }
        return gw4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) gl.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + gl.m)));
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
        cdb cdbVar;
        cdb cdbVar2;
        o51 o51Var;
        dra draVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        cdb cdbVar3;
        cdb cdbVar4;
        cdb cdbVar5;
        cdb cdbVar6;
        zfb zfbVar;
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
        zq8 zq8Var = this.c1;
        if (zq8Var != null) {
            zq8Var.b(i == 1, z);
        }
        hm2 hm2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !hm2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !hm2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || hm2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        igb igbVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (zfbVar = this.C0) == null || !zfbVar.a || hm2Var.e || igbVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || hm2Var.e) ? false : true, z);
        m0(z);
        nr3 nr3Var = this.f1;
        m81 m81Var = this.k1;
        u69 u69Var = this.h1;
        nxb nxbVar = this.u1;
        nxb nxbVar2 = this.a1;
        o51 o51Var2 = this.v1;
        dra draVar2 = this.q0;
        kgb kgbVar = this.d1;
        hj5 hj5Var = this.V0;
        hj5 hj5Var2 = this.U0;
        wy9 wy9Var = this.E0;
        jgb jgbVar = this.Y0;
        hdb hdbVar = this.m0;
        rfb rfbVar = this.R0;
        la9 la9Var = this.P0;
        if (!z) {
            zfb zfbVar2 = this.C0;
            if (zfbVar2 != null) {
                zfbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            jgbVar.setAlpha(((i != 1 || igbVar.i()) && i != 2) ? 0.0f : 1.0f);
            igbVar.setAlpha((i == 0 || (i == 1 && igbVar.i())) ? 1.0f : 0.0f);
            la9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            la9Var.setTranslationY(i == 0 ? 0.0f : gl.M(16.0f));
            wy9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            rfbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            rfbVar.setTranslationY((i != 0 || H()) ? gl.M(16.0f) : 0.0f);
            hj5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            hj5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            hdbVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            hdbVar.setTranslationY((i == 1 || i == 2) ? 0.0f : gl.M(12.0f));
            kgbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            u69Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            m81Var.setAlpha((i != 1 || (this.P1 != 1 && ((cdbVar2 = this.L1) == null || TextUtils.isEmpty(cdbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            nr3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (cdbVar = this.L1) != null && cdbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            nxbVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            nxbVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            draVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            o51Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        zfb zfbVar3 = this.C0;
        if (zfbVar3 != null) {
            o51Var = o51Var2;
            draVar = draVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(zfbVar3, (Property<zfb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            o51Var = o51Var2;
            draVar = draVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || igbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(jgbVar, (Property<jgb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && igbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(igbVar, (Property<igb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(la9Var, (Property<la9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : gl.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(la9Var, (Property<la9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(wy9Var, (Property<wy9, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(rfbVar, (Property<rfb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(rfbVar, (Property<rfb, Float>) property2, (i != 0 || H()) ? gl.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(hj5Var2, (Property<hj5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(hj5Var, (Property<hj5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(hdbVar, (Property<hdb, Float>) property, ((i == 1 && ((cdbVar6 = this.L1) == null || cdbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((cdbVar5 = this.L1) == null || cdbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = gl.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(hdbVar, (Property<hdb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(kgbVar, (Property<kgb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(draVar, (Property<dra, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(o51Var, (Property<o51, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(nxbVar2, (Property<nxb, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(nxbVar, (Property<nxb, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property, (i == 1 || (this.P1 != 1 && ((cdbVar4 = this.L1) == null || TextUtils.isEmpty(cdbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(nr3Var, (Property<nr3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (cdbVar3 = this.L1) != null && cdbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<j9d, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new vfb(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(q53.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(hdbVar, (Property<hdb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(kgbVar, (Property<kgb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(draVar, (Property<dra, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(o51Var, (Property<o51, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(nxbVar2, (Property<nxb, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(nxbVar, (Property<nxb, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property, (i == 1 || (this.P1 != 1 && ((cdbVar4 = this.L1) == null || TextUtils.isEmpty(cdbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(nr3Var, (Property<nr3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<j9d, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new vfb(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(q53.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        sdb sdbVar = this.h2;
        if (sdbVar != null) {
            gl.r(sdbVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new sdb((Object) this, (Object) runnable, (byte) 4);
        jgb jgbVar = this.Y0;
        jgbVar.setAlpha(0.0f);
        jgbVar.setVisibility(0);
        jgbVar.n(this.L1, this.h2, j);
        jgbVar.q(this.L1, false);
        gl.e3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        cdb cdbVar;
        cdb cdbVar2;
        cdb cdbVar3;
        yfb yfbVar;
        cdb cdbVar4;
        yfb yfbVar2;
        yfb yfbVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            kgb kgbVar = this.d1;
            if (kgbVar != null && kgbVar.O1) {
                kgbVar.N1 = false;
                kgbVar.z(false, false);
                return false;
            }
            if (this.R1) {
                la9 la9Var = this.P0;
                if (la9Var.s0) {
                    la9Var.s0 = false;
                    la9Var.w0 = SystemClock.elapsedRealtime();
                    la9Var.v0 = true;
                    ((ufb) la9Var.a).e(false);
                    la9Var.K.c(false);
                    la9Var.L.c(false);
                    la9Var.M.c(false);
                    la9Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !kgbVar.p()) {
                qfb qfbVar = this.e1;
                if (qfbVar.N) {
                    qfbVar.d(false, true);
                    return false;
                }
                gw4 gw4Var = this.N0;
                if (gw4Var != null) {
                    r7 r7Var = gw4Var.H;
                    if (r7Var == null || !r7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = r7Var.getSearchField();
                    if (gw4Var.w.c()) {
                        gl.u1(searchField);
                        return false;
                    }
                    gw4Var.y.G(r7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (yfbVar3 = this.w1) == null || !yfbVar3.x0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    igb igbVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = igbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((mm2) obj).n != null) {
                                igbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((cdbVar2 = this.L1) == null || (!cdbVar2.n && !cdbVar2.u)) && !this.v0)) {
                        if (cdbVar2 != null && cdbVar2.g && ((yfbVar2 = this.w1) == null || !yfbVar2.r0())) {
                            cdb cdbVar5 = this.L1;
                            if (!cdbVar5.j) {
                            }
                        }
                        yfb yfbVar4 = this.w1;
                        if (yfbVar4 == null || !yfbVar4.x0()) {
                            if (this.w0 == 0 && (((this.M1 && !igbVar.i() && (((yfbVar = this.w1) == null || !yfbVar.r0()) && ((cdbVar4 = this.L1) == null || cdbVar4.Z0 == null))) || !this.c1.h) && (((cdbVar3 = this.L1) == null || !cdbVar3.g || (!cdbVar3.n && !cdbVar3.u)) && !this.v0 && (cdbVar3 == null || !cdbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            d73 d73Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d73Var, this.b);
                            String M0 = ve6.M0(2131751362, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            hdVar.U = ve6.M0(2131746997, null);
                            cdb cdbVar6 = this.L1;
                            if (cdbVar6 != null && !cdbVar6.g && !cdbVar6.o) {
                                alertDialog$Builder.h(ve6.M0(cdbVar6.c ? 2131744299 : 2131744131, null), new jfb(this, (byte) 9));
                            }
                            cdb cdbVar7 = this.L1;
                            alertDialog$Builder.j(ve6.M0((cdbVar7 == null || !cdbVar7.c || cdbVar7.g) ? 2131751363 : 2131744332, null), new jfb(this, (byte) 10));
                            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                            hdVar.show();
                            View c = hdVar.c(-1);
                            if (c instanceof TextView) {
                                int i2 = ctb.q7;
                                aub.X((TextView) c, i2, d73Var);
                                rf0 Y = ctb.Y(yn2.o(ctb.v0(i2, d73Var), 51), 6, 6);
                                wtb g = aub.g(i2, 51);
                                c.setBackground(Y);
                                aub.j(c, Y, null, g, d73Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (cdbVar = this.L1) == null || cdbVar.b0) {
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
        la9 la9Var = this.P0;
        if (i == 0) {
            u(false);
            la9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        kgb kgbVar = this.d1;
        hdb hdbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            hdbVar.setVisibility(i2 == 1 ? 0 : 8);
            kgbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        mlc mlcVar = this.b1;
        jgb jgbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            hdbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            jgbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            mac macVar = this.q1;
            macVar.setAlpha(0.0f);
            macVar.setVisibility(8);
            mlcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        jd8 jd8Var = this.D1;
        if (i2 == 1) {
            cdb cdbVar = this.L1;
            if (cdbVar == null || !cdbVar.n) {
                t();
                G();
            }
            if (jd8Var != null) {
                jd8Var.setAllowTouch(false);
            }
            jgbVar.x(2, false);
            jgbVar.x(3, false);
            jgbVar.x(4, false);
            jgbVar.x(5, false);
            jgbVar.x(7, false);
            cdb cdbVar2 = this.L1;
            j = 0;
            mlcVar.setVisibility((cdbVar2 == null || cdbVar2.h0 < 30000) ? 8 : 0);
            hdbVar.setAlpha(1.0f);
            hdbVar.setTranslationY(0.0f);
            cdb cdbVar3 = this.L1;
            kgbVar.setVisibility((cdbVar3 == null || cdbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            ds3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            ie3 ie3Var = C.h;
            if (ie3Var != null) {
                gl.r(ie3Var);
            }
            ie3 ie3Var2 = new ie3(C, (byte) 17);
            C.h = ie3Var2;
            gl.e3(ie3Var2, 3500L);
            la9Var.h();
        }
        this.W1 = false;
        if (jd8Var != null) {
            jd8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (kgbVar != null) {
            kgbVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            ov6.d0(i4).D(0);
            ov6.d0(i4).Y0(false, true, false, 0);
            ov6.d0(i4).Y0(false, true, false, 2);
            dbb O1 = fg7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            fg7.s1(i4).O1().T();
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
        igb igbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        cdb cdbVar;
        boolean z;
        String str2;
        ix5 ix5Var;
        boolean z2;
        cdb cdbVar2;
        boolean z3;
        CharSequence charSequence2;
        boolean z4;
        cdb cdbVar3;
        boolean z5;
        vx n;
        cdb cdbVar4;
        ojc textureView;
        cdb cdbVar5;
        igb igbVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            la9 la9Var = this.P0;
            la9Var.setVisibility(0);
            if (la9Var != null) {
                la9Var.g(false);
            }
            this.R0.setVisibility(0);
            j9d j9dVar = this.W0;
            j9dVar.setVisibility(0);
            j9dVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            cdb cdbVar6 = this.L1;
            if (cdbVar6 != null) {
                cdbVar6.i(false);
                this.L1 = null;
            }
            if (igbVar2 != null) {
                igbVar2.b();
                la9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new dfb(this, (byte) 11));
            ds3 ds3Var = this.O0;
            if (ds3Var != null) {
                ds3Var.setVisibility(8);
            }
            this.X0.f(true);
            lj5 lj5Var = this.m1;
            if (lj5Var != null) {
                lj5Var.f(true);
            }
        }
        nxb nxbVar = this.a1;
        hdb hdbVar = this.m0;
        u69 u69Var = this.h1;
        zq8 zq8Var = this.c1;
        jgb jgbVar = this.Y0;
        kgb kgbVar = this.d1;
        dra draVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            cdb cdbVar7 = i2 == 1 ? this.L1 : null;
            nr3 nr3Var = this.f1;
            nr3Var.setEntry(cdbVar7);
            int i5 = this.P1;
            igbVar = igbVar2;
            m81 m81Var = this.k1;
            if (i5 == 1) {
                u69Var.setVisibility(0);
                cdb cdbVar8 = this.L1;
                f0(cdbVar8 != null && cdbVar8.Y, false);
                m81Var.setVisibility(0);
                jgbVar.x(-9982, false);
                ((ak8) m81Var.c).a(jgbVar.j(), false);
                draVar.setRightPadding(gl.M(144.0f));
                r8 = 0;
            } else {
                cdb cdbVar9 = this.L1;
                if (cdbVar9 == null || TextUtils.isEmpty(cdbVar9.y)) {
                    r8 = 0;
                    draVar.setRightPadding(gl.M(48.0f));
                } else {
                    u69Var.setVisibility(8);
                    r8 = 0;
                    m81Var.setVisibility(0);
                    ((ak8) m81Var.c).a(true, false);
                    draVar.setRightPadding(gl.M(48.0f));
                }
            }
            nr3Var.setVisibility(r8);
            cdb cdbVar10 = this.L1;
            if (cdbVar10 == null || !cdbVar10.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            zq8Var.setVisibility(r8);
            jgbVar.setVisibility(r8);
            cdb cdbVar11 = this.L1;
            kgbVar.setVisibility(((cdbVar11 == null || cdbVar11.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            cdb cdbVar12 = this.L1;
            layoutParams.bottomMargin = gl.M(((cdbVar12 == null || cdbVar12.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            hdbVar.setVisibility(0);
            hdbVar.clearFocus();
            cdb cdbVar13 = this.L1;
            kgbVar.A(cdbVar13 == null ? 86400 : cdbVar13.I0, false);
            kgbVar.setPeriodVisible(!fg7.s1(i4).M3() && ((cdbVar = this.L1) == null || !cdbVar.g));
            cdb cdbVar14 = this.L1;
            kgbVar.setHasRoundVideo((cdbVar14 == null || cdbVar14.o0 == null) ? false : true);
            if (kgbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                cdb cdbVar15 = this.L1;
                if (cdbVar15 == null || !cdbVar15.n) {
                    i3 = i4;
                    charSequence = "";
                    kgbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = cdbVar15.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = ogc.r(fg7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        cdb cdbVar16 = this.L1;
                        append = new SpannableStringBuilder(a87.g6()).append((CharSequence) " ").append((CharSequence) r);
                        cdbVar16.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = fg7.s1(i4).M0(Long.valueOf(-bh3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        cdb cdbVar17 = this.L1;
                        append = new SpannableStringBuilder(a87.g6()).append((CharSequence) " ").append(charSequence3);
                        cdbVar17.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(ve6.M0(2131744384, null));
                        i3 = i4;
                        spannableString.setSpan(new u67((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    kgbVar.v(append, str);
                }
            }
            cdb cdbVar18 = this.L1;
            boolean z6 = (cdbVar18 != null && cdbVar18.v() && this.L1.t()) ? false : true;
            boolean z7 = nxbVar.k0;
            nxbVar.k0 = z6;
            nxbVar.j0.f(z6, true);
            nxbVar.invalidate();
        } else {
            igbVar = igbVar2;
            i3 = i4;
            charSequence = "";
        }
        o51 o51Var = this.v1;
        nxb nxbVar2 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            draVar.setVisibility(0);
            nxbVar2.setVisibility(0);
            cdb cdbVar19 = this.L1;
            if (cdbVar19 == null || !cdbVar19.b0) {
                str2 = null;
            } else {
                str2 = null;
                draVar.l(ve6.M0(2131746074, null), false);
            }
            hdbVar.setVisibility(0);
            o51Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            draVar.l(ve6.M0(2131746074, str2), z);
        }
        qfb qfbVar = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            cdb cdbVar20 = this.L1;
            boolean z8 = (cdbVar20 == null || cdbVar20.J0 == 0) ? false : true;
            boolean z9 = cdbVar20 != null && cdbVar20.g;
            String M02 = ve6.M0(z9 ? 2131751311 : z8 ? 2131743451 : 2131747973, null);
            boolean z10 = !z8;
            boolean z11 = z9;
            if (TextUtils.equals(M02, zq8Var.d) && z10 == zq8Var.e) {
                z3 = z8;
            } else {
                zq8Var.removeView(zq8Var.c);
                z3 = z8;
                Context context = zq8Var.getContext();
                zq8Var.d = M02;
                zq8Var.e = z10;
                yq8 yq8Var = new yq8(zq8Var, context, M02, z10);
                zq8Var.c = yq8Var;
                yq8Var.setContentDescription(M02);
                zq8Var.addView(zq8Var.c, uxe.c(-2.0f, -2));
                zq8Var.e();
            }
            nxbVar2.setVisibility(8);
            o51Var.setVisibility(8);
            if (!this.i2) {
                cdb cdbVar21 = this.L1;
                if (cdbVar21 == null || !cdbVar21.u) {
                    jgbVar.set(cdbVar21);
                } else {
                    jgbVar.l(cdbVar21);
                }
            }
            this.i2 = false;
            kgbVar.f.getEditText().setOnPremiumMenuLockClickListener(fg7.s1(i3).l5() ? null : new dfb(this, (byte) 12));
            qfbVar.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                qfbVar.d(false, false);
                qfbVar.c = arrayList;
                qfbVar.d = arrayList2;
                qfbVar.e = arrayList3;
                qfbVar.x = new spb(Integer.toString(arrayList.size()), 20.0f, gl.o1("fonts/num.otf"));
                qfbVar.L = new spb(ve6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                qfbVar.b.g3.O(false);
                qfbVar.setSelected(this.I1.indexOf(this.L1));
            }
            nxbVar.setMaxCount((z3 || z11 || this.I1 != null || ((cdbVar5 = this.L1) != null && (cdbVar5.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                cdb cdbVar22 = this.L1;
                if (cdbVar22 == null || !(cdbVar22.c || cdbVar22.g || this.v0)) {
                    kgbVar.W = true;
                    charSequence2 = charSequence;
                    kgbVar.f.setText(charSequence2);
                    cdb cdbVar23 = this.L1;
                    zq8Var.d(4, cdbVar23 != null || ((!cdbVar23.u || cdbVar23.K) && !cdbVar23.v()));
                    boolean z12 = r11.a;
                    zq8Var.d(3, false);
                    if (!this.O1 && !kgbVar.o()) {
                        dbb O1 = fg7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((cdbVar4 = this.L1) != null && (cdbVar4.g || cdbVar4.J0 != 0))) {
                            z4 = true;
                            zq8Var.setShareEnabled(z4);
                            cdb cdbVar24 = this.L1;
                            u69Var.setImageResource((cdbVar24 == null && cdbVar24.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            jgbVar.setVisibility(0);
                            nxbVar.setVisibility(0);
                            draVar.setVisibility(0);
                            draVar.setTranslationX(0.0f);
                            cdbVar3 = this.L1;
                            if (cdbVar3 == null) {
                                if (cdbVar3.J0 != 0) {
                                    draVar.l(charSequence2, false);
                                } else if (cdbVar3.g) {
                                    ix5Var = null;
                                    draVar.l(ve6.M0(2131746073, null), false);
                                    z2 = true;
                                } else if (cdbVar3.u) {
                                    draVar.l(ve6.M0(2131746071, null), false);
                                } else if (cdbVar3.n) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    int i7 = i3;
                                    qc0 qc0Var = new qc0(32.0f, i7, draVar);
                                    draVar.setTranslationX(-gl.M(6.0f));
                                    SpannableString spannableString2 = new SpannableString("a");
                                    spannableString2.setSpan(qc0Var, 0, 1, 33);
                                    if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                        TLRPC.User X1 = fg7.s1(i7).X1(Long.valueOf(this.L1.q.user_id));
                                        qc0Var.e(X1);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append((CharSequence) ogc.r(X1));
                                    } else {
                                        TLRPC.Chat M03 = fg7.s1(i7).M0(Long.valueOf(-bh3.n(this.L1.q)));
                                        qc0Var.b(M03);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                    }
                                    draVar.l(spannableStringBuilder, false);
                                } else {
                                    z5 = false;
                                }
                                z2 = true;
                                ix5Var = null;
                            } else {
                                z5 = false;
                            }
                            ix5Var = null;
                            draVar.l(ve6.M0(2131746072, null), z5);
                            z2 = true;
                        }
                    }
                    z4 = false;
                    zq8Var.setShareEnabled(z4);
                    cdb cdbVar242 = this.L1;
                    u69Var.setImageResource((cdbVar242 == null && cdbVar242.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    jgbVar.setVisibility(0);
                    nxbVar.setVisibility(0);
                    draVar.setVisibility(0);
                    draVar.setTranslationX(0.0f);
                    cdbVar3 = this.L1;
                    if (cdbVar3 == null) {
                    }
                    ix5Var = null;
                    draVar.l(ve6.M0(2131746072, null), z5);
                    z2 = true;
                } else {
                    if (cdbVar22.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    cdb cdbVar25 = this.L1;
                    if (cdbVar25.K && cdbVar25.a1 != null && (textureView = jgbVar.getTextureView()) != null) {
                        textureView.setDelegate(new jfb(this, (byte) 2));
                    }
                    kgbVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            cdb cdbVar232 = this.L1;
            zq8Var.d(4, cdbVar232 != null || ((!cdbVar232.u || cdbVar232.K) && !cdbVar232.v()));
            boolean z122 = r11.a;
            zq8Var.d(3, false);
            if (!this.O1) {
                dbb O12 = fg7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z4 = true;
                zq8Var.setShareEnabled(z4);
                cdb cdbVar2422 = this.L1;
                u69Var.setImageResource((cdbVar2422 == null && cdbVar2422.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                jgbVar.setVisibility(0);
                nxbVar.setVisibility(0);
                draVar.setVisibility(0);
                draVar.setTranslationX(0.0f);
                cdbVar3 = this.L1;
                if (cdbVar3 == null) {
                }
                ix5Var = null;
                draVar.l(ve6.M0(2131746072, null), z5);
                z2 = true;
            }
            z4 = false;
            zq8Var.setShareEnabled(z4);
            cdb cdbVar24222 = this.L1;
            u69Var.setImageResource((cdbVar24222 == null && cdbVar24222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            jgbVar.setVisibility(0);
            nxbVar.setVisibility(0);
            draVar.setVisibility(0);
            draVar.setTranslationX(0.0f);
            cdbVar3 = this.L1;
            if (cdbVar3 == null) {
            }
            ix5Var = null;
            draVar.l(ve6.M0(2131746072, null), z5);
            z2 = true;
        } else {
            ix5Var = null;
            z2 = true;
        }
        if (i == z2) {
            ix5 ix5Var2 = kgbVar.V0;
            if (ix5Var2 != null) {
                ix5Var2.v();
                kgbVar.V0 = ix5Var;
            }
            this.l1.f(z2);
            if (qfbVar.N) {
                qfbVar.d(false, z2);
            }
        }
        if (i2 == 2 && (cdbVar2 = this.L1) != null) {
            long j = cdbVar2.e0;
            if (j < 0) {
                cdbVar2.e0 = 0L;
                j = 0;
            }
            this.N1 = j;
            long duration = jgbVar.getDuration() < 100 ? this.L1.h0 : jgbVar.getDuration();
            cdb cdbVar26 = this.L1;
            if (cdbVar26.h0 <= 0) {
                cdbVar26.h0 = duration;
            }
            File file = cdbVar26.Z0;
            if (file == null) {
                file = cdbVar26.L;
            }
            String absolutePath = file.getAbsolutePath();
            cdb cdbVar27 = this.L1;
            this.u1.o(false, absolutePath, cdbVar27.h0, cdbVar27.P);
            cdb cdbVar28 = this.L1;
            float f = duration;
            long j2 = (long) (cdbVar28.Z * f);
            long j3 = (long) (cdbVar28.a0 * f);
            nxbVar2.a1 = j2;
            nxbVar2.b1 = j3;
            hxb hxbVar = nxbVar2.h;
            if (hxbVar != null) {
                hxbVar.a(true);
            }
            g9b g9bVar = new g9b(this, (byte) 2);
            nxbVar2.setDelegate(new qu8(g9bVar, (byte) 17));
            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
            nxbVar2.setVideoLeft(max);
            nxbVar2.setVideoRight(0.04f + max);
            g9bVar.a(Boolean.TRUE, Float.valueOf(max));
        }
        jd8 jd8Var = this.D1;
        if (jd8Var != null) {
            jd8Var.setAllowTouch(false);
        }
        lj5 lj5Var2 = this.n1;
        if (lj5Var2 != null) {
            lj5Var2.f(true);
        }
        h31.e();
        if (kgbVar != null) {
            xb1 xb1Var = kgbVar.f;
            xb1Var.l();
            xb1Var.m(true);
            kgbVar.e0 = true;
        }
        if (jgbVar != 0) {
            jgbVar.x(8, i2 != 1);
        }
        yfb yfbVar = this.w1;
        if (yfbVar != null) {
            yfbVar.setCoverPreview(i2 != 1);
        }
        lj5 lj5Var3 = this.o1;
        if (lj5Var3 != null) {
            lj5Var3.f(true);
        }
        igbVar.setPreview(i2 == 1 && igbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            hgb hgbVar = this.i0;
            hgbVar.setAlpha(1.0f);
            hgbVar.setTranslationX(0.0f);
            hgbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        dfb dfbVar = this.y2;
        if (dfbVar != null) {
            dfbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        cdb cdbVar = this.L1;
        if (cdbVar != null) {
            if (cdbVar.n) {
                t();
                G();
                r();
            } else if (cdbVar.u) {
                if (cdbVar.K) {
                    this.Y0.t(cdbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        gf9 gf9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new dfb(this, (byte) 8);
            }
        }
        kgb kgbVar = this.d1;
        if (kgbVar != null) {
            kgbVar.f.v();
        }
        la9 la9Var = this.P0;
        if (la9Var != null) {
            la9Var.h();
        }
        byte b = 1;
        ar8 ar8Var = this.p1;
        if (ar8Var != null) {
            dbb O1 = fg7.s1(ar8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(bgc.h(O1.a).n);
            ar8Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            ar8Var.c.invalidate();
        }
        yfb yfbVar = this.w1;
        if (yfbVar != null && (gf9Var = yfbVar.E0.d) != null) {
            gf9Var.postRunnable(gf9Var.x);
        }
        jgb jgbVar = this.Y0;
        if (jgbVar != null) {
            jgbVar.x(0, false);
        }
        is3 is3Var = fg7.s1(this.c).O1().w;
        if (is3Var.c || is3Var.d) {
            return;
        }
        is3Var.d = true;
        es3 es3Var = new es3(is3Var, b);
        vi7 a0 = vi7.a0(is3Var.a);
        a0.a.c(new kd7((Object) a0, z, (Object) es3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        yfb yfbVar;
        fgb fgbVar;
        ggb ggbVar;
        yfb yfbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (yfbVar2 = this.w1) != null) {
            yfbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (yfbVar = this.w1) != null) {
            yfbVar.T0.setLayerType(0, null);
        }
        jd8 jd8Var = this.D1;
        if (jd8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            jd8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            fgb fgbVar2 = this.s1;
            if (fgbVar2 != null) {
                fgbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (fgbVar = this.s1) != null) {
            fgbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            fgb fgbVar3 = this.s1;
            fgbVar3.y = null;
            o43 o43Var = fgbVar3.f;
            o43Var.M = null;
            o43Var.d = null;
            o43Var.K = false;
            fgbVar3.d.setVisibility(8);
            fgbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            ggb ggbVar2 = this.t1;
            if (ggbVar2 != null) {
                ggbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (ggbVar = this.t1) == null) {
            return;
        }
        ggbVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        ggb ggbVar3 = this.t1;
        ggbVar3.b = null;
        o43 o43Var2 = ggbVar3.h;
        o43Var2.M = null;
        o43Var2.d = null;
        o43Var2.K = false;
        ggbVar3.e.setVisibility(8);
        ggbVar3.setVisibility(8);
    }

    public final void R(ogb ogbVar) {
        vx n;
        tgb tgbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (fg7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (tgbVar = this.n) != null && tgbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, tgbVar, layoutParams);
            windowManager.addView(tgbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = fg7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (ogbVar != null) {
            this.G = ogbVar;
            this.K = ogbVar.a;
            rectF.set(ogbVar.c);
            this.H = ogbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = gl.M(100.0f);
            Point point = gl.q;
            rectF.set(0.0f, M, point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        mgb mgbVar = this.r;
        mgbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        mgbVar.setTranslationX(0.0f);
        mgbVar.setTranslationY(0.0f);
        mgbVar.b(0.0f);
        mgbVar.setScaleX(1.0f);
        mgbVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        e(1.0f, true, new dfb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(ngb ngbVar, cdb cdbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (fg7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = cdbVar;
        this.P1 = cdbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (ngbVar != null) {
            this.G = ngbVar;
            this.K = ngbVar.a;
            rectF.set(ngbVar.c);
            this.H = ngbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = gl.M(100.0f);
            Point point = gl.q;
            rectF.set(0.0f, M, point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        mgb mgbVar = this.r;
        mgbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        mgbVar.setTranslationX(0.0f);
        mgbVar.setTranslationY(0.0f);
        mgbVar.b(0.0f);
        mgbVar.setScaleX(1.0f);
        mgbVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        cdb cdbVar2 = this.L1;
        if (cdbVar2 != null) {
            this.d1.setText(cdbVar2.C0);
        }
        K(new dfb(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        ix5 ix5Var;
        byte b = 1;
        jgb jgbVar = this.Y0;
        if (jgbVar != null) {
            jgbVar.x(4, true);
        }
        kgb kgbVar = this.d1;
        if (kgbVar != null && (ix5Var = kgbVar.V0) != null) {
            ix5Var.v();
            kgbVar.V0 = null;
        }
        np8 np8Var = new np8((e) new agb(this, (byte) 1), 14, false);
        np8Var.setOnDismissListener(new nfb(this, b));
        np8Var.show();
    }

    public final void U(ngb ngbVar, cdb cdbVar) {
        vx n;
        tgb tgbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (fg7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (tgbVar = this.n) != null && tgbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, tgbVar, layoutParams);
            windowManager.addView(tgbVar, layoutParams);
            g0();
        }
        this.L1 = cdbVar;
        afb.a(i, cdbVar);
        cdb cdbVar2 = this.L1;
        int i2 = (cdbVar2 == null || !cdbVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = cdbVar2 != null && cdbVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = fg7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (ngbVar != null) {
            this.G = ngbVar;
            this.K = ngbVar.a;
            rectF.set(ngbVar.c);
            this.H = ngbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = gl.M(100.0f);
            Point point = gl.q;
            rectF.set(0.0f, M, point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        mgb mgbVar = this.r;
        mgbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        mgbVar.setTranslationX(0.0f);
        mgbVar.setTranslationY(0.0f);
        mgbVar.b(0.0f);
        mgbVar.setScaleX(1.0f);
        mgbVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        cdb cdbVar3 = this.L1;
        if (cdbVar3 != null) {
            this.d1.setText(cdbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new dfb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        if9 if9Var = this.x1;
        if (if9Var != null) {
            if9Var.bringToFront();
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
        mac macVar = this.q1;
        if (macVar != null) {
            macVar.bringToFront();
        }
        jd8 jd8Var = this.D1;
        if (jd8Var != null) {
            jd8Var.bringToFront();
        }
        bd8 bd8Var = this.F1;
        if (bd8Var != null) {
            bd8Var.bringToFront();
        }
        dd8 dd8Var = this.G1;
        if (dd8Var != null) {
            dd8Var.bringToFront();
        }
        ar8 ar8Var = this.p1;
        if (ar8Var != null) {
            ar8Var.bringToFront();
        }
        kc1 kc1Var = this.r1;
        if (kc1Var != null) {
            kc1Var.bringToFront();
        }
    }

    public final void W(cdb cdbVar, boolean z) {
        cdb cdbVar2;
        boolean z2;
        if (cdbVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? cdbVar.O0 : cdbVar.N0;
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
        gl.m0 = true;
        view.draw(canvas);
        gl.m0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        ojc textureView = this.Y0.getTextureView();
        if (cdbVar.K && !cdbVar.u && textureView != null) {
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
        File file2 = cdbVar.Q0;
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
                ae4.g(e, true);
            }
        }
        File file3 = cdbVar.P0;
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
                ae4.g(e2, true);
            }
        }
        yfb yfbVar = this.w1;
        if (yfbVar != null && yfbVar.H0 != null) {
            canvas.save();
            canvas.scale(f, f);
            yfb yfbVar2 = this.w1;
            yfbVar2.y0 = true;
            g18 g18Var = yfbVar2.H0;
            g18Var.a = true;
            g18Var.draw(canvas);
            yfb yfbVar3 = this.w1;
            yfbVar3.H0.a = false;
            yfbVar3.y0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = cdb.w(this.c, "jpg");
        if (z) {
            cdbVar2 = cdbVar;
            z2 = z;
            Utilities.g.c(new ge7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) cdbVar2, (byte) 22));
        } else {
            cdbVar2 = cdbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                ae4.g(e3, true);
            }
        }
        if (!z2) {
            cdbVar2.N0 = w;
        }
        cdbVar2.b1 = createScaledBitmap;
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
        vx n;
        ?? r16;
        yeb yebVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (yebVar != null) {
            yebVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        jx0 jx0Var = jx0.E;
        if (z) {
            nr3 nr3Var = this.f1;
            nr3Var.getClass();
            nr3Var.c(ve6.N0("VideoConvertFail"));
            jx0Var.a();
            yq8 yq8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            gl.B3(i, yq8Var, null);
            return;
        }
        kgb kgbVar = this.d1;
        if (kgbVar != null && kgbVar.o()) {
            jx0Var.a();
            hn hnVar = kgbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            gl.B3(i2, hnVar, null);
            kgbVar.e();
            return;
        }
        cdb cdbVar = this.L1;
        int i3 = this.c;
        byte b = 0;
        if ((cdbVar == null || (!cdbVar.g && cdbVar.J0 == 0)) && (n = fg7.s1(i3).e0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = fg7.s1(i3).l5();
        d73 d73Var = this.a;
        boolean z2 = true;
        if (kgbVar != null && !this.L1.D0) {
            CharSequence text = kgbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((vrb[]) spannable.getSpans(0, text.length(), vrb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new p31(this.n, d73Var).Q(R.raw.voip_invite, 36, gl.O2(ve6.M0(2131744227, null), ctb.Xc, 0, new ofb(this, (byte) 1), d73Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    gl.B3(i4, kgbVar, null);
                    return;
                }
            }
        }
        cdb cdbVar2 = this.L1;
        if (cdbVar2.g || cdbVar2.J0 != 0) {
            cdbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            cdbVar2.v0 = fg7.s1(i3).j1(this.O);
        }
        jgb jgbVar = this.Y0;
        jgbVar.x(3, true);
        yeb yebVar2 = new yeb(this.b, this.L1.I0, d73Var);
        yebVar2.M0(this.L1.E0);
        yebVar2.L0(this.L1.v0);
        yebVar2.v1 = this.N;
        yebVar2.K1 = new efb(this, (byte) 15);
        yebVar2.z0(!this.B0.i());
        ArrayList arrayList = this.J1;
        yebVar2.I0(arrayList == null ? this.L1.r() : arrayList.size());
        yebVar2.G0(false);
        CharSequence text2 = kgbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (mdc mdcVar : (mdc[]) ((Spanned) text2).getSpans(0, text2.length(), mdc.class)) {
                if (mdcVar != null) {
                    try {
                        TLRPC.User X1 = fg7.s1(i3).X1(Long.valueOf(Long.parseLong(mdcVar.getURL())));
                        if (X1 != null && !ogc.D(X1) && ogc.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(ogc.p(X1));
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
                        TLObject c2 = fg7.s1(i3).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !ogc.D(user) && user.id != 777000 && !ogc.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject c22 = fg7.s1(i3).c2(charSequence2);
                r16 = z4;
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    r16 = z4;
                    if (!user2.bot) {
                        r16 = z4;
                        if (!ogc.D(user2)) {
                            r16 = z4;
                            if (user2.id != 777000) {
                                r16 = z4;
                                if (!ogc.B(user2)) {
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
        yebVar2.I1 = arrayList2;
        yebVar2.M1 = new efb(this, (byte) 16);
        yebVar2.N1 = new efb(this, (byte) 17);
        yebVar2.J1 = new jfb(this, (byte) 11);
        this.r0 = yebVar2;
        cdb cdbVar3 = this.L1;
        if (cdbVar3.K) {
            if (jgbVar != null && !cdbVar3.f0 && this.g0 != 2) {
                cdbVar3.e0 = jgbVar.getCurrentPosition();
                efb efbVar = new efb(this, (byte) 18);
                if9 if9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = jgbVar;
                viewArr[r16] = if9Var;
                viewArr[2] = view;
                jgbVar.g(efbVar, viewArr);
            }
            yeb yebVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            dfb dfbVar = new dfb(this, (byte) 27);
            if (bitmap != null) {
                yebVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            yebVar3.R1 = bitmapDrawable;
            yebVar3.S1 = dfbVar;
            vr1 vr1Var = yebVar3.h1;
            if (vr1Var != null) {
                for (View view2 : vr1Var.getViewPages()) {
                    if (view2 instanceof teb) {
                        teb tebVar = (teb) view2;
                        tebVar.h(false);
                        tebVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new nfb(this, b));
        this.r0.show();
    }

    public final void Y(pgb pgbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (pgbVar != null) {
            this.G = pgbVar;
            this.K = pgbVar.a;
            rectF.set(pgbVar.c);
            this.H = pgbVar.b;
        } else {
            this.G = null;
            this.K = false;
            float M = gl.M(100.0f);
            Point point = gl.q;
            rectF.set(0.0f, M, point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, nr7.w1);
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
                    co2 co2Var = new co2(new ColorDrawable(-14540254), mutate);
                    int M = gl.M(64.0f);
                    int M2 = gl.M(64.0f);
                    co2Var.e = M;
                    co2Var.f = M2;
                    this.B0.setCameraThumb(co2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = ctb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ctb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder T2 = gl.T2(ve6.M0(2131747027, null));
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.U = T2;
                        alertDialog$Builder.j(ve6.M0(2131747019, null), new jfb(this, (byte) 5));
                        alertDialog$Builder.g(ve6.M0(2131751729, null), null);
                        hdVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, nr7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new dfb(this, b));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = ow4.a().c;
        pfb pfbVar = this.A2;
        if (!arrayList.contains(pfbVar)) {
            arrayList.add(pfbVar);
        }
        int i = this.c;
        nr7.f(i).a(this, nr7.B5);
        nr7.f(i).a(this, nr7.c3);
    }

    public final void b0(Runnable runnable) {
        zfb zfbVar = this.C0;
        if (zfbVar == null || zfbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.c(new pxa((Object) this, (Object) this.C0.getTextureView().getBitmap(), runnable, (byte) 21));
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
        mgb mgbVar = this.r;
        float f = mgbVar.a;
        float f2 = mgbVar.b;
        mgbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new vy1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(q53.h);
        this.k2.addListener(new wfb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new xfb(this, (byte) 1)).setListener(new pw((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(q53.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        ds3 ds3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            gw4 gw4Var = this.N0;
            byte b = 0;
            if (gw4Var == null) {
                if (z) {
                    s(false);
                }
                gw4Var = this.N0;
                if (gw4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (gw4Var.V) {
                this.r2 = new ffb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            tua tuaVar = this.p2;
            if (tuaVar != null) {
                tuaVar.d();
                this.p2 = null;
            }
            gw4 gw4Var2 = this.N0;
            if (gw4Var2 == null) {
                if (z) {
                    s(false);
                }
                gw4Var2 = this.N0;
                if (gw4Var2 == null) {
                    return;
                }
            }
            gw4Var2.L = false;
            if (z && (ds3Var = this.O0) != null) {
                ds3Var.a(false);
            }
            mgb mgbVar = this.r;
            if (mgbVar != null) {
                mgbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            tgb tgbVar = this.n;
            float height = z ? 0.0f : (tgbVar.getHeight() - this.N0.h()) + (gl.n * 2.5f);
            tgbVar.getHeight();
            gw4 gw4Var3 = this.N0;
            gw4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                tua tuaVar2 = new tua(gw4Var3, tua.p, height);
                this.p2 = tuaVar2;
                tuaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new a32(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new kfb(this, b));
                this.o2.addListener(new wfb(this, b2));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(q53.h);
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
            ae4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // jr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vx n;
        if (i == nr7.B5) {
            la9 la9Var = this.P0;
            if (la9Var == null || this.W1) {
                return;
            }
            la9Var.h();
            return;
        }
        if (i == nr7.c3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = fg7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
                    cdb cdbVar = this.L1;
                    if (cdbVar == null || cdbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                dbb O1 = fg7.s1(i3).O1();
                int A = A();
                vx n2 = O1.n();
                if (n2 != null) {
                    if (n2.a(O1.a, A)) {
                        cdb cdbVar2 = this.L1;
                        if (cdbVar2 != null) {
                            if (!cdbVar2.g) {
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
        mgb mgbVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            mgbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        nr7.e().k(nr7.j1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new kfb(this, b));
        this.F.addListener(new nm4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(q53.h);
        } else if (f > 0.0f || mgbVar.a < gl.M(20.0f)) {
            this.F.setDuration(300L);
            this.F.setInterpolator(new ea4((byte) 1));
        } else if (f >= 0.0f || !this.P) {
            this.F.setDuration(400L);
            this.F.setInterpolator(q53.h);
        } else {
            this.F.setDuration(200L);
            this.F.setInterpolator(q53.h);
            this.P = false;
        }
        this.F.start();
    }

    public final void e0(String str) {
        int i;
        ryb rybVar = this.F0;
        rybVar.clearAnimation();
        zfb zfbVar = this.C0;
        if ((zfbVar != null && zfbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(rybVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                rybVar.setContentDescription(ve6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            rybVar.setContentDescription(ve6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                rybVar.setContentDescription(ve6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            rybVar.setContentDescription(ve6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (rybVar.n != i) {
            rybVar.n = i;
            ValueAnimator valueAnimator = rybVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                rybVar.r = null;
            }
            rybVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(rybVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        hm2 hm2Var;
        if (z) {
            lj5 lj5Var = this.m1;
            if (lj5Var != null) {
                lj5Var.f(true);
            }
            lj5 lj5Var2 = this.n1;
            if (lj5Var2 != null) {
                lj5Var2.f(true);
            }
            lj5 lj5Var3 = this.l1;
            if (lj5Var3 != null) {
                lj5Var3.f(true);
            }
            lj5 lj5Var4 = this.X0;
            if (lj5Var4 != null) {
                lj5Var4.f(true);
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
        if (z && (hm2Var = this.J0) != null && hm2Var.e) {
            hm2Var.a(false, z2);
        }
        m0(z2);
        rfb rfbVar = this.R0;
        hj5 hj5Var = this.V0;
        hj5 hj5Var2 = this.U0;
        if (!z2) {
            hj5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            hj5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : gl.M(16.0f));
            hj5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            hj5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : gl.M(16.0f));
            rfbVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            rfbVar.setTranslationY((z || this.g0 != 0 || H()) ? gl.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(hj5Var2, (Property<hj5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(hj5Var2, (Property<hj5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : gl.M(16.0f)), ObjectAnimator.ofFloat(hj5Var, (Property<hj5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(hj5Var, (Property<hj5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : gl.M(16.0f)), ObjectAnimator.ofFloat(rfbVar, (Property<rfb, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(rfbVar, (Property<rfb, Float>) property2, (z || this.g0 != 0 || H()) ? gl.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(q53.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        r69 r69Var = this.g1;
        if (r69Var == null) {
            r69 r69Var2 = new r69(R.raw.media_mute_unmute, gl.M(28.0f), gl.M(28.0f), true, null);
            this.g1 = r69Var2;
            r69Var2.G *= 1.5f;
            r69Var = r69Var2;
        }
        this.h1.setAnimation(r69Var);
        r69 r69Var3 = this.g1;
        if (!z2) {
            r69Var3.I(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (r69Var3.b0 > 20) {
                r69Var3.I(0, false, false);
            }
            this.g1.K(20);
            this.g1.start();
            return;
        }
        int i = r69Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        r69Var3.K(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        cdb cdbVar;
        Runnable runnable2;
        jgb jgbVar;
        ld8 ld8Var = this.C1;
        if (ld8Var == null || (cdbVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        cdbVar.j |= ld8Var.a();
        cdb cdbVar2 = this.L1;
        ld8 ld8Var2 = this.C1;
        File file = cdbVar2.Z0;
        if (file != null) {
            file.delete();
            cdbVar2.Z0 = null;
        }
        ur6 savedFilterState = ld8Var2.getSavedFilterState();
        cdbVar2.a1 = savedFilterState;
        if (cdbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = ld8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = cdbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, cdbVar2.k0 / 2.0f, cdbVar2.l0 / 2.0f);
                    matrix.postRotate(-cdbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    cdbVar2.n0.preScale(cdbVar2.k0 / createBitmap.getWidth(), cdbVar2.l0 / createBitmap.getHeight());
                    cdbVar2.k0 = createBitmap.getWidth();
                    cdbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = cdbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        cdbVar2.Z0.delete();
                    }
                    String k = cdb.k(cdbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    cdbVar2.Z0 = cdb.w(cdbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(cdbVar2.Z0));
                        } catch (Exception e) {
                            ae4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.c(new we7((Object) cdbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            cdb cdbVar3 = this.L1;
            if (cdbVar3.K || (jgbVar = this.Y0) == null) {
                return;
            }
            jgbVar.set(cdbVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new to(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 == null || this.E1 == null) {
            return;
        }
        hgb hgbVar = this.i0;
        if (hgbVar.getMeasuredWidth() <= 0 || hgbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, hgbVar.getMeasuredWidth() / 2.0f, hgbVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(hgbVar.getMeasuredWidth() / hgbVar.getMeasuredHeight(), hgbVar.getMeasuredHeight() / hgbVar.getMeasuredWidth(), hgbVar.getMeasuredWidth() / 2.0f, hgbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / hgbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / hgbVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(hgbVar.getMeasuredWidth() / this.L1.i0, hgbVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(vx vxVar, boolean z) {
        if (this.B2) {
            return;
        }
        bgb bgbVar = new bgb(vxVar.b(), this.c, null, this.b, new agb(this, (byte) 0));
        bgbVar.O1 = A();
        bgbVar.setOnDismissListener(new ax1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        bgbVar.show();
    }

    public final void i() {
        ca8 ca8Var;
        if (this.K) {
            hgb hgbVar = this.i0;
            float left = hgbVar.getLeft();
            float top = hgbVar.getTop();
            float measuredWidth = hgbVar.getMeasuredWidth();
            float measuredHeight = hgbVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            mgb mgbVar = this.r;
            rectF.offset(mgbVar.getX(), mgbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            gl.W1(f, rectF2, rectF, rectF3);
            hgbVar.setAlpha(this.J);
            hgbVar.setTranslationX((rectF3.left - hgbVar.getLeft()) - mgbVar.getX());
            hgbVar.setTranslationY((rectF3.top - hgbVar.getTop()) - mgbVar.getY());
            pgb pgbVar = this.G;
            if (pgbVar != null && (ca8Var = pgbVar.f) != null) {
                ca8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            hgbVar.setScaleX(rectF3.width() / hgbVar.getMeasuredWidth());
            hgbVar.setScaleY(rectF3.height() / hgbVar.getMeasuredHeight());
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
            vlc vlcVar = this.K0;
            if (z2) {
                vlcVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(q53.h).withEndAction(new ffb(this, z, (byte) 2)).start();
                return;
            }
            vlcVar.clearAnimation();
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
        cdb cdbVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (cdbVar = this.L1) == null) {
            return;
        }
        cdbVar.f();
        this.L1.j |= this.w1.r0();
        cdb cdbVar2 = this.L1;
        ArrayList arrayList = cdbVar2.T0;
        if (arrayList == null) {
            cdbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        yfb yfbVar = this.w1;
        cdb cdbVar3 = this.L1;
        yfbVar.q0(cdbVar3.T0, false, false, false, false, cdbVar3);
        cdb cdbVar4 = this.L1;
        if (!cdbVar4.K) {
            cdbVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        cdb cdbVar5 = this.L1;
        boolean z = cdbVar5.K;
        boolean D = cdbVar5.D();
        this.L1.T0 = new ArrayList();
        yfb yfbVar2 = this.w1;
        cdb cdbVar6 = this.L1;
        Bitmap q0 = yfbVar2.q0(cdbVar6.T0, true, false, false, !z, cdbVar6);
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
        cdb cdbVar7 = this.L1;
        cdbVar7.P0 = null;
        cdbVar7.R0 = null;
        cdbVar7.Q0 = null;
        int i = this.c;
        vd4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        cdb cdbVar8 = this.L1;
        cdbVar7.P0 = vd4.L(iq5.V(q0, compressFormat, cdbVar8.i0, cdbVar8.j0, 87), null, true, true);
        if (q0 != null && !q0.isRecycled()) {
            q0.recycle();
        }
        cdb cdbVar9 = this.L1;
        if (cdbVar9.u) {
            File file4 = cdbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                cdbVar9 = this.L1;
                cdbVar9.Y0 = null;
            }
            long j = cdbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = cdbVar9.x0;
                if (drawable == null) {
                    drawable = dr8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = cdb.w(i, "webp");
                    cdb cdbVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(cdbVar10.i0, cdbVar10.j0, Bitmap.Config.ARGB_8888);
                    cdb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            ae4.g(e2, true);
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
        cdb cdbVar11 = this.L1;
        if (cdbVar11.u) {
            File file5 = cdbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    ae4.g(e3, true);
                }
                cdbVar11 = this.L1;
                cdbVar11.X0 = null;
            }
            if (cdbVar11.u && cdbVar11.K) {
                int i2 = cdbVar11.k0;
                int i3 = cdbVar11.l0;
                k77 p0 = this.w1.p0();
                if (p0 != null) {
                    d77 d77Var = p0.t0;
                    if (d77Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((d77Var.getChildAt(0) instanceof yc2) && (photoImage = ((yc2) d77Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                    RectF rectF = gl.P;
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
                                        this.L1.X0 = cdb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        ae4.g(e4, true);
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
            yfb yfbVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            cdb cdbVar12 = this.L1;
            int i8 = cdbVar12.i0;
            Bitmap q02 = yfbVar3.q0(arrayList2, false, true, false, false, cdbVar12);
            cdb cdbVar13 = this.L1;
            vd4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            cdb cdbVar14 = this.L1;
            cdbVar13.R0 = vd4.L(iq5.V(q02, compressFormat2, cdbVar14.i0, cdbVar14.j0, 87), null, true, true);
            if (q02 != null && !q02.isRecycled()) {
                q02.recycle();
            }
        }
        if (this.w1.E0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            cdb cdbVar15 = this.L1;
            vd4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            cdb cdbVar16 = this.L1;
            cdbVar15.Q0 = vd4.L(iq5.V(blurBitmap, compressFormat3, cdbVar16.i0, cdbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        j9d j9dVar = this.W0;
        if (j9dVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                gl.r(runnable);
            }
            dfb dfbVar = new dfb(this, (byte) 29);
            this.f2 = dfbVar;
            gl.e3(dfbVar, 2000L);
            return;
        }
        if (j9dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            j9dVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                j9dVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(j9dVar, (Property<j9d, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new c6a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                ofb ofbVar = new ofb(this, (byte) 0);
                this.f2 = ofbVar;
                gl.e3(ofbVar, 2000L);
            }
        }
    }

    public final void k() {
        cdb cdbVar;
        if (this.w1 == null || (cdbVar = this.L1) == null || !cdbVar.u) {
            return;
        }
        File file = cdbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                ae4.g(e, true);
            }
            cdbVar = this.L1;
            cdbVar.W0 = null;
        }
        cdbVar.W0 = cdb.w(this.c, "webp");
        yfb yfbVar = this.w1;
        cdb cdbVar2 = this.L1;
        Bitmap q0 = yfbVar.q0(cdbVar2.T0, false, false, true, this.P1 != 1, cdbVar2);
        try {
            try {
                q0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (q0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            ae4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                ae4.g(e3, true);
            }
            this.L1.W0 = null;
            if (q0 == null || q0.isRecycled()) {
                return;
            }
        }
        q0.recycle();
    }

    public final void k0() {
        yeb yebVar = this.r0;
        if (yebVar != null) {
            yebVar.dismiss();
            this.r0 = null;
        }
        yeb yebVar2 = new yeb(this.b, 86400, this.a);
        yebVar2.K0();
        yebVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? fg7.s1(this.c).j1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        yebVar2.L0(inputPeer);
        yebVar2.v1 = this.N;
        yebVar2.K1 = new efb(this, (byte) 19);
        yebVar2.z0(false);
        yebVar2.I0(1);
        yebVar2.G0(false);
        yebVar2.M1 = new efb(this, (byte) 20);
        yebVar2.J1 = new jfb(this, (byte) 12);
        this.r0 = yebVar2;
        yebVar2.show();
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
        fgb fgbVar;
        float f2;
        int i2;
        ggb ggbVar;
        int i3;
        float f3;
        cdb cdbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        dd8 dd8Var;
        bd8 bd8Var;
        ImageView imageView2;
        int i6;
        cdb cdbVar2;
        yfb yfbVar;
        yfb yfbVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        kgb kgbVar = this.d1;
        if (i != -1 && kgbVar != null && kgbVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        dra draVar = this.q0;
        nxb nxbVar = this.a1;
        nr3 nr3Var = this.f1;
        om4 om4Var = this.o0;
        m81 m81Var = this.k1;
        u69 u69Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                om4Var.setVisibility(0);
                kgbVar.setVisibility(0);
                yfb yfbVar3 = this.w1;
                if (yfbVar3 != null) {
                    yfbVar3.C0(null, true);
                }
                nr3Var.setVisibility(0);
                cdb cdbVar3 = this.L1;
                if (cdbVar3 == null || !cdbVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                draVar.setVisibility(0);
                if (this.P1 == 1) {
                    u69Var.setVisibility(0);
                    m81Var.setVisibility(0);
                } else {
                    cdb cdbVar4 = this.L1;
                    if (cdbVar4 != null && !TextUtils.isEmpty(cdbVar4.y)) {
                        u69Var.setVisibility(8);
                        m81Var.setVisibility(0);
                    }
                }
                nxbVar.setVisibility(0);
            }
            if (i == 0 && (yfbVar2 = this.w1) != null) {
                yfbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (yfbVar = this.w1) != null) {
                yfbVar.T0.setLayerType(2, null);
            }
            yfb yfbVar4 = this.w1;
            if (yfbVar4 != null) {
                yfbVar4.E1.b(i != 0);
            }
            kgbVar.M.b(i != -1);
            h31.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            jd8 jd8Var = this.D1;
            if (jd8Var != null) {
                jd8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            tgb tgbVar = this.n;
            jgb jgbVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    fgb fgbVar2 = new fgb(this, activity, jgbVar);
                    this.s1 = fgbVar2;
                    tgbVar.addView(fgbVar2.d);
                    tgbVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                cdb cdbVar5 = this.L1;
                if (cdbVar5 != null) {
                    this.s1.setEntry(cdbVar5);
                }
            } else if (i7 == 3) {
                jgbVar.a();
                fgb fgbVar3 = this.s1;
                if (fgbVar3 != null) {
                    fgbVar3.a.setCropEditorDrawing(fgbVar3);
                    fgbVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    ggb ggbVar2 = new ggb(this, activity, jgbVar);
                    this.t1 = ggbVar2;
                    tgbVar.addView(ggbVar2.e);
                    tgbVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                jgbVar.a();
                ggb ggbVar3 = this.t1;
                if (ggbVar3 != null) {
                    ggbVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        ld8 ld8Var = this.C1;
        boolean z4 = ld8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            ld8 ld8Var2 = this.C1;
            this.w2 = ld8Var2;
            FrameLayout toolsView = ld8Var2 != null ? ld8Var2.getToolsView() : null;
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
            if (i7 == 1 && ld8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(ld8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, gl.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(om4Var, (Property<om4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.w1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -gl.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property2, gl.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -gl.M(32.0f), f));
                } else if (i7 == 0 && this.w1 != null) {
                    this.w2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(om4Var, (Property<om4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -gl.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, gl.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -gl.M(32.0f)));
                }
                fgbVar = this.s1;
                if (fgbVar == null) {
                    z43 z43Var = fgbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(z43Var, (Property<z43, Float>) property5, 0.0f, 1.0f));
                        z43 z43Var2 = this.s1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(z43Var2, (Property<z43, Float>) property6, gl.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property6, gl.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new kfb(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(z43Var, (Property<z43, Float>) property7, 1.0f, 0.0f));
                            z43 z43Var3 = this.s1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(z43Var3, (Property<z43, Float>) property8, f, gl.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property8, f, gl.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.s1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new kfb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                ggbVar = this.t1;
                if (ggbVar != null) {
                    z43 z43Var4 = ggbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(z43Var4, (Property<z43, Float>) property9, fArr));
                        z43 z43Var5 = this.t1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = gl.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(z43Var5, (Property<z43, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.t1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = gl.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.t1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new kfb(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(z43Var4, (Property<z43, Float>) property11, fArr6));
                        z43 z43Var6 = this.t1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = gl.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(z43Var6, (Property<z43, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.t1.r;
                        float M2 = gl.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.t1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new kfb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((cdbVar = this.L1) == null || TextUtils.isEmpty(cdbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(nr3Var, (Property<nr3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (cdbVar2 = this.L1) != null && cdbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(draVar, (Property<dra, Float>) property13, fArr12));
                        hgb hgbVar = this.i0;
                        if (i == i4) {
                            hgbVar.setPivotY(hgbVar.getMeasuredHeight() * 0.2f);
                            i5 = gl.M(164.0f);
                        } else if (i == 0) {
                            hgbVar.setPivotY(hgbVar.getMeasuredHeight() * 0.6f);
                            i5 = gl.M(40.0f);
                        } else if (i == 2) {
                            hgbVar.setPivotY(f);
                            i5 = nxbVar.getContentHeight() + gl.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (hgbVar.getHeight() - ((int) hgbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(hgbVar, (Property<hgb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(hgbVar, (Property<hgb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(hgbVar, (Property<hgb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        dd8Var = this.G1;
                        if (dd8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(dd8Var, (Property<dd8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        bd8Var = this.F1;
                        if (bd8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(bd8Var, (Property<bd8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(kgbVar, (Property<kgb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        hdb hdbVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(hdbVar, (Property<hdb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(hdbVar, (Property<hdb, Float>) property14, (i != -1 || i == 2) ? f5 : gl.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? gl.M(68.0f) : gl.M(64.0f) + (-(gl.M(12.0f) + kgbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - gl.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(nr3Var, (Property<nr3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new xfb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (nxbVar != null) {
                            cdb cdbVar6 = this.L1;
                            boolean z5 = (cdbVar6 == null || !cdbVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (nxbVar.k0 != z5 || !z2) {
                                nxbVar.k0 = z5;
                                if (!z2) {
                                    nxbVar.j0.f(z5, true);
                                }
                                nxbVar.invalidate();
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
                        this.s2.setInterpolator(q53.h);
                        this.s2.addListener(new xw0(this, i7, i, (byte) 4));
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
                arrayList.add(ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((cdbVar = this.L1) == null || TextUtils.isEmpty(cdbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(nr3Var, (Property<nr3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(draVar, (Property<dra, Float>) property13, fArr122));
                hgb hgbVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(hgbVar2, (Property<hgb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(hgbVar2, (Property<hgb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                dd8Var = this.G1;
                if (dd8Var != null) {
                }
                bd8Var = this.F1;
                if (bd8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(kgbVar, (Property<kgb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                hdb hdbVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(hdbVar2, (Property<hdb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(hdbVar2, (Property<hdb, Float>) property142, (i != -1 || i == 2) ? f5 : gl.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? gl.M(68.0f) : gl.M(64.0f) + (-(gl.M(12.0f) + kgbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - gl.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(nr3Var, (Property<nr3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (nxbVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        fgbVar = this.s1;
        if (fgbVar == null) {
        }
        ggbVar = this.t1;
        if (ggbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((cdbVar = this.L1) == null || TextUtils.isEmpty(cdbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(nr3Var, (Property<nr3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(draVar, (Property<dra, Float>) property132, fArr1222));
        hgb hgbVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(hgbVar22, (Property<hgb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(hgbVar22, (Property<hgb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        dd8Var = this.G1;
        if (dd8Var != null) {
        }
        bd8Var = this.F1;
        if (bd8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(kgbVar, (Property<kgb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        hdb hdbVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(hdbVar22, (Property<hdb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(hdbVar22, (Property<hdb, Float>) property1422, (i != -1 || i == 2) ? f5 : gl.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? gl.M(68.0f) : gl.M(64.0f) + (-(gl.M(12.0f) + kgbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - gl.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(nr3Var, (Property<nr3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (nxbVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        h56 h56Var = this.E;
        if (h56Var != null) {
            h56Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        zfb zfbVar;
        byte b = this.g0;
        hm2 hm2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !hm2Var.e && !H(), z);
        igb igbVar = this.B0;
        boolean i = igbVar.i();
        im2 im2Var = this.H0;
        im2Var.setSelected(i);
        c0(this.o0, hm2Var == null || !hm2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || hm2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (zfbVar = this.C0) == null || !zfbVar.a || hm2Var.e || igbVar.i()) ? false : true, z);
        c0(im2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || hm2Var.e) ? false : true, z);
        c0(this.I0, hm2Var.e, z);
        this.P0.e(z, igbVar.i() ? igbVar.getFilledProgress() : 0.0f);
        boolean z3 = hm2Var.e;
        lj5 lj5Var = this.o1;
        if (z3) {
            lj5Var.w();
        } else {
            lj5Var.f(true);
        }
        f(this.b2, z);
        gl.Q3(this.T0, this.P1 == -1 && this.g0 == 0, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z2 = true;
        }
        gl.Q3(this.S0, z2, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = fg7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = fg7.e1().getFloat("frontflash_warmth", 0.9f);
            qm4 qm4Var = this.s;
            qm4Var.o = f;
            qm4Var.n = qm4.f(f);
            qm4Var.g();
            qm4Var.p = fg7.e1().getFloat("frontflash_intensity", 1.0f);
            qm4Var.i();
        }
    }

    public final void n0() {
        ryb rybVar = this.I0;
        rybVar.setTranslationX(-0.0f);
        float alpha = (rybVar.getAlpha() * gl.M(46.0f)) + 0.0f;
        syb sybVar = this.G0;
        sybVar.setTranslationX(-alpha);
        float alpha2 = (sybVar.getAlpha() * gl.M(46.0f)) + alpha;
        im2 im2Var = this.H0;
        im2Var.setTranslationX(-alpha2);
        float alpha3 = (im2Var.getAlpha() * gl.M(46.0f)) + alpha2;
        ryb rybVar2 = this.F0;
        rybVar2.setTranslationX(-alpha3);
        float alpha4 = (rybVar2.getAlpha() * gl.M(46.0f)) + alpha3;
        om4 om4Var = this.o0;
        om4Var.setTranslationX(0.0f);
        gw gwVar = this.J0.a;
        gwVar.setPadding((int) ((om4Var.getAlpha() * gl.M(46.0f)) + 0.0f + gl.M(8.0f)), 0, (int) (alpha4 + gl.M(8.0f)), 0);
        gwVar.invalidate();
    }

    public final void o() {
        zfb zfbVar = this.C0;
        if (zfbVar == null || zfbVar.getTextureView() == null) {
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
                f += gl.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.d2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        r69 r69Var = this.i1;
        if (r69Var != null) {
            int[] iArr = r69Var.e;
            cdb cdbVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (cdbVar == null || !cdbVar.y0) ? 0 : iArr[0] - 1;
                r69Var.I(i2, false, true);
                this.i1.K(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (cdbVar != null && cdbVar.y0) {
                i = iArr[0];
            }
            r69Var.K(i);
            r69 r69Var2 = this.i1;
            if (r69Var2 != null) {
                r69Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            yeb yebVar = this.r0;
            if (yebVar != null) {
                yebVar.dismiss();
                this.r0 = null;
            }
            cdb cdbVar = this.L1;
            long j = 0;
            byte b = 0;
            if (cdbVar != null && !cdbVar.h) {
                if ((this.w && cdbVar.g) || cdbVar.b != 0) {
                    cdbVar.j = false;
                }
                cdbVar.i(false);
            }
            this.L1 = null;
            phc phcVar = this.S;
            jgb jgbVar = this.Y0;
            if (phcVar == null || jgbVar == null) {
                if (jgbVar != null && !z) {
                    jgbVar.set(null);
                }
                e(0.0f, z, new dfb(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                ow4.a().c(this.A2);
                int i = this.c;
                nr7.f(i).n(this, nr7.B5);
                nr7.f(i).n(this, nr7.c3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            okc okcVar = jgbVar.E;
            if (okcVar != null) {
                okcVar.f0();
                jgbVar.E.l0();
                jgbVar.E = null;
            }
            okc okcVar2 = jgbVar.y;
            if (okcVar2 != null) {
                j = okcVar2.S();
                jgbVar.y.f0();
                jgbVar.y.l0();
                jgbVar.y = null;
            }
            okc okcVar3 = jgbVar.e;
            if (okcVar3 != null) {
                j = okcVar3.S();
                jgbVar.e.f0();
                jgbVar.e.l0();
                jgbVar.e = null;
            }
            phcVar.a(Long.valueOf(j), new ffb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        dfb dfbVar = new dfb(this, (byte) 3);
        yfb yfbVar = this.w1;
        cdb cdbVar = this.L1;
        if (yfbVar == null || cdbVar == null) {
            dfbVar.run();
            return;
        }
        cdbVar.f();
        boolean r0 = yfbVar.r0();
        boolean z = yfbVar.E0.getPainting().E;
        Utilities.g.c(new waa(this, yfbVar, cdbVar.i0, cdbVar.j0, cdbVar, z, r0, dfbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new zfb(this, activity, fg7.e1().getBoolean("stories_camera", false));
        la9 la9Var = this.P0;
        if (la9Var != null) {
            la9Var.h0 = 0.0f;
            la9Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new jfb(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : gl.M(46.0f));
        this.B0.setCameraView(this.C0);
        if (fg7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            fg7.e1().edit().putInt("storyhint2", fg7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!jt3.g0(this.C0.getContext()) || !fg7.e1().getBoolean("dualcam", jt3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && fg7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        uc1 uc1Var = this.D0;
        if (uc1Var == null) {
            uc1Var = new uc1(activity, new efb(this, (byte) 4));
            this.D0 = uc1Var;
        }
        uc1Var.a(this.C0);
        wy9 wy9Var = this.E0;
        if (wy9Var != null) {
            igb igbVar = this.B0;
            Object blurRenderNode = igbVar.getBlurRenderNode();
            wy9Var.G = igbVar;
            wy9Var.H = blurRenderNode;
            wy9Var.invalidate();
        }
    }

    public final boolean q0() {
        zfb zfbVar;
        if ((!this.Q1 && !this.R1) || (zfbVar = this.C0) == null || !zfbVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        cdb cdbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (cdbVar = this.L1) == null) {
            return;
        }
        boolean z = cdbVar.K;
        byte b = 1;
        jgb jgbVar = this.Y0;
        byte b2 = 0;
        if (z) {
            bitmap = null;
        } else {
            if (cdbVar.Z0 == null) {
                q = jgbVar.getPhotoBitmap();
            } else {
                jfb jfbVar = new jfb(this, (byte) 4);
                Point point = gl.q;
                q = cdb.q(jfbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            ojc textureView = jgbVar.getTextureView();
            int orientation = jgbVar.getOrientation();
            cdb cdbVar2 = this.L1;
            ld8 ld8Var = new ld8(this.b, textureView, bitmap, null, orientation, cdbVar2 != null ? cdbVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = ld8Var;
            this.r.addView(ld8Var);
            jd8 jd8Var = this.D1;
            if (jd8Var != null) {
                jd8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            jgbVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            bd8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            hgb hgbVar = this.i0;
            if (blurControl != null) {
                hgbVar.addView(blurControl);
            }
            dd8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                hgbVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new lfb(this, b2));
            this.C1.getCancelTextView().setOnClickListener(new lfb(this, b));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(gl.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        gw4 gw4Var = this.N0;
        igb igbVar = this.B0;
        if (gw4Var != null) {
            boolean z2 = igbVar != null && igbVar.i();
            gw4 gw4Var2 = this.N0;
            if (z2 == gw4Var2.Q) {
                return;
            } else {
                gw4Var = gw4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (gw4Var != null) {
            v();
        }
        gw4 gw4Var3 = new gw4(this, this.c, this.b, this.a, this.n2, z, !z, igbVar != null && igbVar.i());
        this.N0 = gw4Var3;
        gw4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(igbVar.i());
        this.N0.setMaxCount(Math.min(10, dm2.b() - igbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new dfb(this, (byte) 16));
        byte b = 2;
        this.N0.setOnSelectListener(new rp2(this, z, b));
        this.N0.setOnSelectMultipleListener(new qk6(this, b));
        a86 a86Var = this.m2;
        if (a86Var != null) {
            lr0 lr0Var = this.N0.e;
            lr0Var.B = a86Var;
            lr0Var.k0();
        }
        this.n.addView(this.N0, uxe.e(-1, -1, nr7.D1));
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
        cdb cdbVar;
        jgb jgbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if9 renderView;
        hgb hgbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        jgb jgbVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = jgbVar2.getPaintSize();
        cdb cdbVar2 = this.L1;
        Bitmap decodeFile = (cdbVar2 == null || !(cdbVar2.c || cdbVar2.g || this.I1 != null) || (file2 = cdbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        cdb cdbVar3 = this.L1;
        boolean z6 = false;
        if (cdbVar3 == null || (!(cdbVar3.c || cdbVar3.g || this.I1 != null) || (file = cdbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                hgb hgbVar2 = this.i0;
                int measuredWidth = hgbVar2.getMeasuredWidth();
                int measuredHeight = hgbVar2.getMeasuredHeight();
                cdbVar = this.L1;
                if (cdbVar != null || cdbVar.M) {
                    jgbVar = jgbVar2;
                    z2 = false;
                } else {
                    jgbVar = jgbVar2;
                    z2 = true;
                }
                File file3 = cdbVar != null ? null : cdbVar.L;
                if (cdbVar == null && cdbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (cdbVar != null || cdbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = jgbVar.getOrientation();
                cdb cdbVar4 = this.L1;
                ArrayList arrayList = cdbVar4 != null ? cdbVar4.T0 : null;
                kr6 kr6Var = new kr6();
                y00 y00Var = this.t0;
                jgb jgbVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                yfb yfbVar = new yfb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, cdbVar4, measuredWidth, measuredHeight, kr6Var, this.s0, this.a, y00Var, jgbVar3);
                this.w1 = yfbVar;
                cdb cdbVar5 = this.L1;
                yfbVar.setHasAudio(cdbVar5 == null && cdbVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    hgbVar = hgbVar2;
                    hgbVar.addView(this.x1);
                } else {
                    hgbVar = hgbVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    hgbVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    hgbVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    hgbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    hgbVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new dfb(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new dfb(this, (byte) 14));
                yfb yfbVar2 = this.w1;
                yfbVar2.H0.setVisibility(0);
                yfbVar2.E0.setVisibility(0);
                yfbVar2.F0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        hgb hgbVar22 = this.i0;
        int measuredWidth2 = hgbVar22.getMeasuredWidth();
        int measuredHeight2 = hgbVar22.getMeasuredHeight();
        cdbVar = this.L1;
        if (cdbVar != null) {
        }
        jgbVar = jgbVar2;
        z2 = false;
        if (cdbVar != null) {
        }
        if (cdbVar == null) {
        }
        z3 = false;
        if (cdbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = jgbVar.getOrientation();
        cdb cdbVar42 = this.L1;
        ArrayList arrayList2 = cdbVar42 != null ? cdbVar42.T0 : null;
        kr6 kr6Var2 = new kr6();
        y00 y00Var2 = this.t0;
        jgb jgbVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        yfb yfbVar3 = new yfb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, cdbVar42, measuredWidth2, measuredHeight2, kr6Var2, this.s0, this.a, y00Var2, jgbVar32);
        this.w1 = yfbVar3;
        cdb cdbVar52 = this.L1;
        yfbVar3.setHasAudio(cdbVar52 == null && cdbVar52.y != null);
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
        this.w1.setOnDoneButtonClickedListener(new dfb(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new dfb(this, (byte) 14));
        yfb yfbVar22 = this.w1;
        yfbVar22.H0.setVisibility(0);
        yfbVar22.E0.setVisibility(0);
        yfbVar22.F0.setVisibility(0);
    }

    public final void u(boolean z) {
        uc1 uc1Var = this.D0;
        if (uc1Var != null) {
            uc1Var.f = null;
            Utilities.e.a((d39) uc1Var.h);
            this.D0 = null;
            igb igbVar = this.B0;
            if (igbVar != null) {
                igbVar.c.b(null);
            }
        }
        wy9 wy9Var = this.E0;
        if (wy9Var != null) {
            wy9Var.G = null;
            wy9Var.H = null;
            wy9Var.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new dfb(this, (byte) 9));
                return;
            }
            b0(new dfb(this, (byte) 10));
            this.C0.destroy(true, null);
            gl.C2(this.C0);
            igb igbVar2 = this.B0;
            if (igbVar2 != null) {
                igbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        gw4 gw4Var = this.N0;
        if (gw4Var == null) {
            return;
        }
        this.n.removeView(gw4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        tua tuaVar = this.p2;
        if (tuaVar != null) {
            tuaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        ld8 ld8Var = this.C1;
        if (ld8Var == null) {
            return;
        }
        ld8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        hgb hgbVar = this.i0;
        if (textureView != null) {
            hgbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        bd8 bd8Var = this.F1;
        if (bd8Var != null) {
            hgbVar.removeView(bd8Var);
            this.F1 = null;
        }
        dd8 dd8Var = this.G1;
        if (dd8Var != null) {
            hgbVar.removeView(dd8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        yfb yfbVar = this.w1;
        if (yfbVar != null) {
            yfbVar.H0.removeAllViews();
            yfb yfbVar2 = this.w1;
            tc1 tc1Var = yfbVar2.a2;
            if (tc1Var != null) {
                tc1Var.b.c();
                uc1 uc1Var = tc1Var.c;
                if (uc1Var != null) {
                    uc1Var.e();
                    tc1Var.c = null;
                }
            }
            yfbVar2.E0.h();
            yfbVar2.H0.setVisibility(8);
            yfbVar2.G0.setVisibility(8);
            yfbVar2.u0.postRunnable(new xj6((byte) 12));
            a18 a18Var = yfbVar2.e2;
            if (a18Var != null) {
                a18Var.dismiss();
            }
            vn2 vn2Var = yfbVar2.J1;
            if (vn2Var != null) {
                vn2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            if9 if9Var = this.x1;
            hgb hgbVar = this.i0;
            if (if9Var != null) {
                hgbVar.removeView(if9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                hgbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                hgbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                hgbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                hgbVar.removeView(view4);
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
