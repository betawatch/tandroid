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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class uub implements r28 {
    public static uub K2;
    public String A0;
    public fr9 A1;
    public boolean A2;
    public TLRPC.InputPeer B0;
    public View B1;
    public dtb B2;
    public wsb C0;
    public View C1;
    public l53 C2;
    public pp2 D0;
    public View D1;
    public final ptb D2;
    public final iub E0;
    public View E1;
    public boolean E2;
    public ztb F0;
    public xo8 F1;
    public boolean F2;
    public jf1 G0;
    public final vo8 G1;
    public boolean G2;
    public final gf6 H;
    public final hba H0;
    public TextureView H1;
    public eub H2;
    public ValueAnimator I;
    public final ddc I0;
    public mo8 I1;
    public float I2;
    public pub J;
    public final edc J0;
    public oo8 J1;
    public ValueAnimator J2;
    public float K;
    public final up2 K0;
    public File K1;
    public final RectF L;
    public final ddc L0;
    public ArrayList L1;
    public float M;
    public final tp2 M0;
    public ArrayList M1;
    public boolean N;
    public final l2d N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public crb O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public n35 Q0;
    public long Q1;
    public long R;
    public qx3 R0;
    public boolean R1;
    public boolean S;
    public final nm9 S0;
    public int S1;
    public final rp T;
    public final d81 T0;
    public boolean T1;
    public Runnable U;
    public final rtb U0;
    public boolean U1;
    public zwc V;
    public final jt4 V0;
    public boolean V1;
    public int W;
    public final jt4 W0;
    public boolean W1;
    public int X;
    public final os5 X0;
    public float X1;
    public int Y;
    public final os5 Y0;
    public int Y1;
    public boolean Z;
    public final lqd Z0;
    public boolean Z1;
    public final ab3 a;
    public boolean a0;
    public final ss5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final jub b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final acc d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final c2d e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final n29 f1;
    public boolean f2;
    public final RectF g0;
    public final kub g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final qtb h1;
    public boolean h2;
    private final Path i0;
    public final ax3 i1;
    public Runnable i2;
    public byte j0;
    public vi9 j1;
    public AnimatorSet j2;
    public int k0;
    public final yi9 k1;
    public epb k2;
    public final hub l0;
    public vi9 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final tub n;
    public final LinearLayout n0;
    public final cb1 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final ss5 o1;
    public boolean o2;
    public final irb p0;
    public final ss5 p1;
    public ai6 p2;
    public final FrameLayout q0;
    public final ss5 q1;
    public b17 q2;
    public final mub r;
    public final jt4 r0;
    public final ss5 r1;
    public ValueAnimator r2;
    public final lt4 s;
    public final tja s0;
    public final o29 s1;
    public h8b s2;
    public final q4b t0;
    public final hpc t1;
    public Boolean t2;
    public ysb u0;
    public ze1 u1;
    public gtb u2;
    public final so0 v0;
    public fub v1;
    public AnimatorSet v2;
    public boolean w;
    public final g30 w0;
    public gub w1;
    public boolean w2;
    public long x;
    public final a79 x0;
    public final acc x1;
    public int x2;
    public lub y;
    public boolean y0;
    public final d81 y1;
    public ArrayList y2;
    public long z0;
    public ytb z1;
    public qub z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [ptb] */
    public uub(Activity activity, int i) {
        ab3 ab3Var = new ab3();
        this.a = ab3Var;
        this.x = 0L;
        this.L = new RectF();
        byte b = 1;
        this.Q = true;
        this.T = new rp((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        byte b2 = 0;
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new wsb();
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
        utb utbVar = new utb(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new u35() { // from class: ptb
            @Override // u35
            public final void a(r35 r35Var, int[] iArr) {
                nm9 nm9Var = uub.this.S0;
                if (nm9Var != null) {
                    nm9Var.h();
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
        cn.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        tub tubVar = new tub(this, activity);
        this.n = tubVar;
        byte b3 = 7;
        ktb ktbVar = new ktb(this, b3);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(tubVar, ktbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        lt4 lt4Var = new lt4(activity, windowManager, this.n, layoutParams);
        this.s = lt4Var;
        lt4Var.a(new cub(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        tub tubVar2 = this.n;
        mub mubVar = new mub(this, activity);
        this.r = mubVar;
        tubVar2.addView(mubVar);
        mub mubVar2 = this.r;
        hub hubVar = new hub(this, activity);
        this.l0 = hubVar;
        mubVar2.addView(hubVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new so0(this.l0);
        this.w0 = new g30();
        mub mubVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        mubVar3.addView(frameLayout);
        mub mubVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        mubVar4.addView(frameLayout2);
        mub mubVar5 = this.r;
        irb irbVar = new irb(b, activity, this);
        this.p0 = irbVar;
        mubVar5.addView(irbVar);
        byte b4 = 8;
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        mub mubVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        mubVar6.addView(frameLayout3);
        u51.a(this.n, new f10((byte) 15));
        iub iubVar = new iub(this, activity, this.v0, this.r, ab3Var);
        this.E0 = iubVar;
        tub tubVar3 = this.n;
        Objects.requireNonNull(tubVar3);
        iubVar.setCancelGestures(new tsb(tubVar3, b));
        this.E0.setResetState(new dtb(this, (byte) 22));
        this.l0.addView(this.E0, eff.e(-1, -1, v28.D1));
        this.E0.setOnClickListener(new etb(this, (byte) 14));
        hub hubVar2 = this.l0;
        boolean z = this.N;
        hubVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        hub hubVar3 = this.l0;
        float M = cn.M(12.0f);
        tk tkVar = s3d.a;
        hubVar3.setOutlineProvider(new q3d(0, M));
        this.l0.setClipToOutline(true);
        dtb dtbVar = new dtb(this, (byte) 23);
        vo8 vo8Var = new vo8(activity);
        vo8Var.a = new TextPaint(1);
        vo8Var.b = new TextPaint(1);
        k93 k93Var = k93.h;
        vo8Var.s = new io(vo8Var, 0L, 350L, k93Var);
        vo8Var.M = new uo8(vo8Var, b2);
        vo8Var.y = dtbVar;
        this.G1 = vo8Var;
        jub jubVar = new jub(this, activity, this.v0, this.w0);
        this.b1 = jubVar;
        jubVar.setCollageView(this.E0);
        jub jubVar2 = this.b1;
        jubVar2.w = new dtb(this, (byte) 24);
        jubVar2.setOnTapListener(new dtb(this, (byte) 25));
        this.b1.setVisibility(8);
        jub jubVar3 = this.b1;
        jubVar3.R = new dtb(this, (byte) 26);
        this.l0.addView(jubVar3, eff.e(-1, -1, v28.D1));
        this.l0.addView(this.G1, eff.e(-1, -1, v28.D1));
        tub tubVar4 = this.n;
        kub kubVar = new kub(this, activity, tubVar4, tubVar4, this.r, ab3Var, this.v0);
        this.g1 = kubVar;
        kubVar.setAccount(i);
        this.g1.setUiBlurBitmap(new wfa((byte) 26));
        u51.a(this.p0, new k00(this, (byte) 24));
        this.g1.setOnHeightUpdate(new ftb(this, (byte) 14));
        byte b5 = 5;
        this.g1.setOnPeriodUpdate(new ftb(this, b5));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new ftb(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new ftb(this, b3));
        a79 a79Var = new a79((byte) 13, activity, this);
        this.x0 = a79Var;
        this.r.addView(a79Var);
        acc accVar = new acc(activity, this.r, this.l0, ab3Var, this.v0);
        this.d1 = accVar;
        accVar.setOnTimelineClick(new dtb(this, (byte) 18));
        this.d1.setOnHeightChange(new dtb(this, (byte) 19));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, eff.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d1.setTimeHintContainer(this.c1);
        c2d c2dVar = new c2d(activity);
        this.e1 = c2dVar;
        c2dVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, eff.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, eff.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, eff.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        acc accVar2 = new acc(activity, this.r, this.l0, ab3Var, this.v0);
        this.x1 = accVar2;
        accVar2.b1 = true;
        accVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, eff.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        qtb qtbVar = new qtb(this, activity, ab3Var, this.v0);
        this.h1 = qtbVar;
        qtbVar.setVisibility(8);
        this.p0.addView(this.h1, eff.e(-1, -2, 85));
        jt4 jt4Var = new jt4(activity);
        this.r0 = jt4Var;
        jt4Var.setContentDescription(uo6.M0(2131754874, null));
        jt4 jt4Var2 = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        jt4Var2.setScaleType(scaleType);
        this.r0.setImageResource(R.drawable.msg_photo_back);
        jt4 jt4Var3 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jt4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(d7c.d0(553648127, 1, -1));
        this.r0.setOnClickListener(new etb(this, (byte) 3));
        this.m0.addView(this.r0, eff.e(56, 56, 51));
        this.s.a(this.r0);
        tja tjaVar = new tja(activity, i);
        this.s0 = tjaVar;
        tjaVar.a(false, false);
        this.s0.setOnClickListener(new t59(this, activity, (byte) 29));
        this.m0.addView(this.s0, eff.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        q4b q4bVar = new q4b(activity);
        this.t0 = q4bVar;
        q4bVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(cn.o());
        this.t0.l(uo6.M0(2131745917, null), false);
        this.t0.getPaint().setShadowLayer(cn.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(cn.M(144.0f));
        this.m0.addView(this.t0, eff.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, eff.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        ftb ftbVar = new ftb(this, b4);
        tub tubVar5 = this.n;
        ax3 ax3Var = new ax3(activity);
        ax3Var.x = true;
        ax3Var.y = true;
        ax3Var.h = ftbVar;
        ax3Var.a = i;
        ax3Var.b = tubVar5;
        ax3Var.setScaleType(scaleType);
        ax3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        ax3Var.setBackground(d7c.d0(553648127, 1, -1));
        ax3Var.setVisibility(8);
        ax3Var.setAlpha(0.0f);
        ax3Var.setOnClickListener(new vk3(ax3Var, (byte) 6));
        ax3Var.f = new rm2(cn.M(18.0f), cn.M(2.0f), -1);
        ax3Var.d();
        this.i1 = ax3Var;
        ss5 ss5Var = new ss5(activity, 1);
        ss5Var.p(1.0f, -71.0f);
        ss5Var.d = 2000L;
        ss5Var.b0 = false;
        ss5Var.L.r(true, false);
        this.o1 = ss5Var;
        ss5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.m0.addView(this.o1, eff.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        yi9 yi9Var = new yi9(activity);
        this.k1 = yi9Var;
        yi9Var.setScaleType(scaleType);
        yi9 yi9Var2 = this.k1;
        crb crbVar = this.O1;
        yi9Var2.setImageResource((crbVar == null || !crbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(d7c.d0(553648127, 1, -1));
        this.k1.setOnClickListener(new etb(this, (byte) 4));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        cb1 cb1Var = new cb1(activity);
        this.n1 = cb1Var;
        cb1Var.setBackground(d7c.d0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new etb(this, b5));
        this.n0.addView(this.n1, eff.r(46, 56, 53));
        this.n0.addView(this.k1, eff.r(46, 56, 53));
        this.n0.addView(this.i1, eff.e(46, 56, 53));
        ddc ddcVar = new ddc(activity);
        this.I0 = ddcVar;
        ddcVar.setBackground(d7c.d0(553648127, 1, -1));
        this.I0.setOnClickListener(new etb(this, (byte) 6));
        this.I0.setOnLongClickListener(new av(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, eff.e(56, 56, 53));
        edc edcVar = new edc(activity);
        this.J0 = edcVar;
        edcVar.setContentDescription(uo6.M0(2131754882, null));
        this.J0.setOnClickListener(new etb(this, (byte) 7));
        boolean g0 = uy3.g0(activity);
        this.J0.setVisibility(g0 ? 0 : 8);
        this.J0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, eff.e(56, 56, 53));
        up2 up2Var = new up2(activity);
        this.K0 = up2Var;
        up2Var.setContentDescription(uo6.M0(2131754891, null));
        this.K0.setBackground(d7c.d0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (pp2) pp2.a().get(6);
        }
        this.K0.setOnClickListener(new etb(this, b4));
        this.K0.a(new qp2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, eff.e(56, 56, 53));
        ddc ddcVar2 = new ddc(activity);
        this.L0 = ddcVar2;
        ddcVar2.setContentDescription(uo6.M0(2131754890, null));
        this.L0.setBackground(d7c.d0(553648127, 1, -1));
        this.L0.a(new qp2(new pp2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        byte b6 = 9;
        this.L0.setOnClickListener(new etb(this, b6));
        this.s.a(this.L0);
        this.m0.addView(this.L0, eff.e(56, 56, 53));
        tp2 tp2Var = new tp2(activity, this.s);
        this.M0 = tp2Var;
        tp2Var.a.B0(6);
        this.M0.setSelected((pp2) null);
        this.M0.setOnLayoutClick(new ftb(this, b6));
        this.m0.addView(this.M0, eff.e(-1, 56, 53));
        ss5 ss5Var2 = new ss5(activity, 1);
        ss5Var2.p(1.0f, -20.0f);
        ss5Var2.d = 5000L;
        ss5Var2.j(true);
        ss5Var2.v(uo6.M0(2131744166, null));
        ss5Var2.u0 = new ebb(b5);
        this.p1 = ss5Var2;
        ss5Var2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.m0.addView(this.p1, eff.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ss5 ss5Var3 = new ss5(activity, 2);
        ss5Var3.p(0.0f, 28.0f);
        ss5Var3.d = 5000L;
        ss5Var3.r(true);
        this.q1 = ss5Var3;
        this.m0.addView(ss5Var3, eff.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ss5 ss5Var4 = new ss5(activity, 1);
        ss5Var4.p(1.0f, -20.0f);
        ss5Var4.d = 5000L;
        ss5Var4.v(uo6.M0(2131744154, null));
        this.r1 = ss5Var4;
        ss5Var4.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.m0.addView(this.r1, eff.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        l2d l2dVar = new l2d(activity);
        Paint paint = new Paint(1);
        l2dVar.a = paint;
        Paint paint2 = new Paint(1);
        l2dVar.b = paint2;
        l2dVar.e = new io(l2dVar, 0L, 250L, k93Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        jp jpVar = new jp(false, true, true);
        l2dVar.c = jpVar;
        jpVar.n(0.3f, 250L, k93Var);
        jpVar.w(cn.M(13.0f));
        jpVar.u(-1);
        jpVar.x(cn.o());
        jpVar.setCallback(l2dVar);
        jpVar.b = 1;
        l2dVar.a(0L, false);
        this.N0 = l2dVar;
        i0(false, false);
        this.m0.addView(this.N0, eff.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        nm9 nm9Var = new nm9(activity);
        this.S0 = nm9Var;
        nm9Var.setDelegate(utbVar);
        nm9 nm9Var2 = this.S0;
        boolean z2 = this.S1 == 1;
        nm9Var2.r0 = -1.0f;
        nm9Var2.s0 = z2;
        nm9Var2.invalidate();
        this.o0.addView(this.S0, eff.e(-1, 100, 87));
        this.s.a(this.S0);
        this.S0.e(true, this.E0.i() ? this.E0.getFilledProgress() : 0.0f);
        d81 d81Var = new d81(ab3Var, activity, true);
        this.T0 = d81Var;
        d81Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(uo6.M0(2131748427, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, eff.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new etb(this, (byte) 10));
        ss5 ss5Var5 = new ss5(activity, 3);
        ss5Var5.r(true);
        ss5Var5.v(uo6.M0(2131744164, null));
        ss5Var5.h = cn.M(320.0f);
        ss5Var5.d = 5000L;
        ss5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = ss5Var5;
        this.o0.addView(ss5Var5, eff.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        lqd lqdVar = new lqd(activity);
        this.Z0 = lqdVar;
        lqdVar.Q = false;
        lqdVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, eff.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new ktb(this, (byte) 8));
        lqd lqdVar2 = this.Z0;
        this.X1 = 0.0f;
        lqdVar2.b(false, 0.0f);
        hba hbaVar = new hba(activity, i, new dtb(this, (byte) 21));
        this.H0 = hbaVar;
        hbaVar.c = new ftb(this, (byte) 10);
        this.o0.addView(hbaVar, eff.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        rtb rtbVar = new rtb(this, activity);
        this.U0 = rtbVar;
        rtbVar.setOnSwitchModeListener(new ftb(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new ftb(this, (byte) 12));
        this.q0.addView(this.U0, eff.e(-1, 48, 55));
        this.s.a(this.U0);
        jt4 jt4Var4 = new jt4(activity);
        this.V0 = jt4Var4;
        jt4Var4.setContentDescription(uo6.M0(2131754747, null));
        this.V0.setImageResource(R.drawable.stream_flip);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(d7c.d0(553648127, 1, -1));
        this.q0.addView(this.V0, eff.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new etb(this, (byte) 11));
        jt4 jt4Var5 = new jt4(activity);
        this.W0 = jt4Var5;
        jt4Var5.setContentDescription(uo6.M0(2131748429, null));
        this.W0.setImageResource(R.drawable.stream_settings);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(d7c.d0(553648127, 1, -1));
        this.q0.addView(this.W0, eff.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new etb(this, (byte) 12));
        os5 os5Var = new os5(activity);
        this.X0 = os5Var;
        this.q0.addView(os5Var, eff.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        os5 os5Var2 = new os5(activity);
        this.Y0 = os5Var2;
        os5Var2.a.t(uo6.M0(2131744153, null), false, true);
        os5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, eff.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        d81 d81Var2 = new d81(ab3Var, activity, true);
        d81Var2.setRoundRadius(24);
        this.y1 = d81Var2;
        d81Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(uo6.M0(2131744139, null), false, true);
        this.y1.setOnClickListener(new etb(this, (byte) 13));
        this.q0.addView(this.y1, eff.d(-1, 48.0f, v28.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        n29 n29Var = new n29(activity);
        n29Var.b = new ArrayList();
        n29Var.e = true;
        n29Var.h = true;
        View view = new View(activity);
        n29Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        n29Var.addView(view, eff.e(-1, -1, v28.D1));
        n29Var.a(0, R.drawable.media_draw, uo6.M0(2131754809, null));
        n29Var.a(2, R.drawable.msg_photo_sticker, uo6.M0(2131754751, null));
        n29Var.a(1, R.drawable.msg_photo_text2, uo6.M0(2131754802, null));
        n29Var.a(3, R.drawable.media_crop, uo6.M0(2131751622, null));
        n29Var.a(4, R.drawable.msg_photo_settings, uo6.M0(2131754806, null));
        String M0 = uo6.M0(2131745196, null);
        n29Var.d = M0;
        n29Var.e = true;
        m29 m29Var = new m29(n29Var, activity, M0, true);
        n29Var.c = m29Var;
        m29Var.setContentDescription(uo6.M0(2131745196, null));
        n29Var.addView(n29Var.c, eff.c(-2.0f, -2));
        n29Var.e();
        this.f1 = n29Var;
        n29Var.setVisibility(8);
        this.f1.setOnClickListener(new ftb(this, (byte) 13));
        this.q0.addView(this.f1, eff.e(-1, 52, 23));
        hpc hpcVar = new hpc(activity);
        this.t1 = hpcVar;
        hpcVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, eff.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        o29 o29Var = new o29(activity, i, ab3Var);
        this.s1 = o29Var;
        this.l0.addView(o29Var, eff.e(-1, -1, v28.D1));
        m0(false);
    }

    public static uub D(Activity activity, int i) {
        uub uubVar = K2;
        if (uubVar != null && (uubVar.b != activity || uubVar.c != i)) {
            uubVar.p(false);
            uubVar = null;
            K2 = null;
        }
        if (uubVar != null) {
            return uubVar;
        }
        uub uubVar2 = new uub(activity, i);
        K2 = uubVar2;
        return uubVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = y50.e(context, R.drawable.story_camera);
        int M = cn.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new dub(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        uub uubVar = K2;
        if (uubVar != null) {
            uubVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        crb crbVar = this.O1;
        if (crbVar != null) {
            return crbVar.r();
        }
        return 1;
    }

    public final String B() {
        ztb ztbVar = this.F0;
        if (ztbVar == null || ztbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.F0.isFrontface() || this.F0.getCameraSession().hasFlashModes()) {
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.y2.get(this.x2);
    }

    public final qx3 C() {
        if (this.R0 == null) {
            qx3 qx3Var = new qx3(this.b);
            this.R0 = qx3Var;
            this.o0.addView(qx3Var, eff.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        ztb ztbVar = this.F0;
        if (ztbVar == null || ztbVar.getCameraSession() == null) {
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
            vi9 vi9Var = new vi9(R.raw.sun_outline, cn.M(28.0f), cn.M(28.0f), true, null);
            this.l1 = vi9Var;
            vi9Var.h = true;
            crb crbVar = this.O1;
            byte b = 0;
            if (crbVar == null || !crbVar.y0) {
                vi9Var.L(0);
                this.l1.I(0);
            } else {
                vi9Var.I(35);
                this.l1.L(36);
            }
            this.l1.d0 = true;
            int u0 = d7c.u0(d7c.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(d7c.d0(553648127, 1, -1));
            this.m1.setOnClickListener(new etb(this, b));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, eff.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        ytb ytbVar = this.z1;
        if (ytbVar == null) {
            return;
        }
        this.z2 = null;
        ytbVar.getTopLayout().setAlpha(0.0f);
        this.z1.getTopLayout().setTranslationY(-cn.M(16.0f));
        this.z1.getBottomLayout().setAlpha(0.0f);
        this.z1.getBottomLayout().setTranslationY(cn.M(48.0f));
        this.z1.getWeightChooserView().setTranslationX(-cn.M(32.0f));
        this.z1.setVisibility(8);
    }

    public final boolean H() {
        return !this.e2 && (this.E0.i() ? this.E0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        n35 n35Var;
        if (this.a0 || (n35Var = this.Q0) == null) {
            return false;
        }
        return n35Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) cn.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + cn.m)));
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
        crb crbVar;
        crb crbVar2;
        d81 d81Var;
        q4b q4bVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        crb crbVar3;
        crb crbVar4;
        crb crbVar5;
        crb crbVar6;
        ztb ztbVar;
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
        n29 n29Var = this.f1;
        if (n29Var != null) {
            n29Var.b(i == 1, z);
        }
        tp2 tp2Var = this.M0;
        i0(i == 0 && this.S1 == 1 && !tp2Var.e && !H(), z);
        if (i != 1) {
            this.e1.a(z);
        }
        c0(this.r0, !tp2Var.e, z);
        c0(this.I0, (this.e2 || i != 0 || tp2Var.e || this.c2 == null || H()) ? false : true, z);
        boolean z2 = this.e2;
        iub iubVar = this.E0;
        c0(this.J0, (z2 || i != 0 || (ztbVar = this.F0) == null || !ztbVar.a || tp2Var.e || iubVar.i()) ? false : true, true);
        c0(this.K0, (this.e2 || i != 0 || tp2Var.e) ? false : true, z);
        m0(z);
        ax3 ax3Var = this.i1;
        cb1 cb1Var = this.n1;
        yi9 yi9Var = this.k1;
        acc accVar = this.x1;
        acc accVar2 = this.d1;
        d81 d81Var2 = this.y1;
        q4b q4bVar2 = this.t0;
        kub kubVar = this.g1;
        os5 os5Var = this.Y0;
        os5 os5Var2 = this.X0;
        hba hbaVar = this.H0;
        jub jubVar = this.b1;
        irb irbVar = this.p0;
        rtb rtbVar = this.U0;
        nm9 nm9Var = this.S0;
        if (!z) {
            ztb ztbVar2 = this.F0;
            if (ztbVar2 != null) {
                ztbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            jubVar.setAlpha(((i != 1 || iubVar.i()) && i != 2) ? 0.0f : 1.0f);
            iubVar.setAlpha((i == 0 || (i == 1 && iubVar.i())) ? 1.0f : 0.0f);
            nm9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            nm9Var.setTranslationY(i == 0 ? 0.0f : cn.M(16.0f));
            hbaVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            rtbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            rtbVar.setTranslationY((i != 0 || H()) ? cn.M(16.0f) : 0.0f);
            os5Var2.setAlpha((i == 0 && this.e2 && !H()) ? 1.0f : 0.0f);
            os5Var.setAlpha((i == 0 && !this.e2 && H()) ? 0.6f : 0.0f);
            irbVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            irbVar.setTranslationY((i == 1 || i == 2) ? 0.0f : cn.M(12.0f));
            kubVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            yi9Var.setAlpha((i == 1 && this.S1 == 1) ? 1.0f : 0.0f);
            cb1Var.setAlpha((i != 1 || (this.S1 != 1 && ((crbVar2 = this.O1) == null || TextUtils.isEmpty(crbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            ax3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.m1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (crbVar = this.O1) != null && crbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            accVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            accVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            q4bVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            d81Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.m2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ztb ztbVar3 = this.F0;
        if (ztbVar3 != null) {
            d81Var = d81Var2;
            q4bVar = q4bVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(ztbVar3, (Property<ztb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            d81Var = d81Var2;
            q4bVar = q4bVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || iubVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(jubVar, (Property<jub, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && iubVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(iubVar, (Property<iub, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(nm9Var, (Property<nm9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : cn.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(nm9Var, (Property<nm9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(hbaVar, (Property<hba, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(rtbVar, (Property<rtb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(rtbVar, (Property<rtb, Float>) property2, (i != 0 || H()) ? cn.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(os5Var2, (Property<os5, Float>) property, (i == 0 && this.e2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(os5Var, (Property<os5, Float>) property, (i == 0 && !this.e2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(irbVar, (Property<irb, Float>) property, ((i == 1 && ((crbVar6 = this.O1) == null || crbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((crbVar5 = this.O1) == null || crbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = cn.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(irbVar, (Property<irb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(kubVar, (Property<kub, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(q4bVar, (Property<q4b, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(d81Var, (Property<d81, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(accVar2, (Property<acc, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(accVar, (Property<acc, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(yi9Var, (Property<yi9, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(cb1Var, (Property<cb1, Float>) property, (i == 1 || (this.S1 != 1 && ((crbVar4 = this.O1) == null || TextUtils.isEmpty(crbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ax3Var, (Property<ax3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.m1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (crbVar3 = this.O1) != null && crbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<lqd, Float>) property, 0.0f));
                this.m2.playTogether(arrayList);
                this.m2.addListener(new vtb(this, b, i));
                this.m2.setDuration(460L);
                this.m2.setInterpolator(k93.h);
                this.m2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(irbVar, (Property<irb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(kubVar, (Property<kub, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(q4bVar, (Property<q4b, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(d81Var, (Property<d81, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(accVar2, (Property<acc, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(accVar, (Property<acc, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(yi9Var, (Property<yi9, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(cb1Var, (Property<cb1, Float>) property, (i == 1 || (this.S1 != 1 && ((crbVar4 = this.O1) == null || TextUtils.isEmpty(crbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ax3Var, (Property<ax3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.m1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<lqd, Float>) property, 0.0f));
        this.m2.playTogether(arrayList);
        this.m2.addListener(new vtb(this, b, i));
        this.m2.setDuration(460L);
        this.m2.setInterpolator(k93.h);
        this.m2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.W1 || this.O1 == null) {
            return;
        }
        epb epbVar = this.k2;
        if (epbVar != null) {
            cn.r(epbVar);
        }
        this.l2 = true;
        this.W1 = true;
        this.k2 = new epb(this, runnable, (byte) 18);
        jub jubVar = this.b1;
        jubVar.setAlpha(0.0f);
        jubVar.setVisibility(0);
        jubVar.n(this.O1, this.k2, j);
        jubVar.q(this.O1, false);
        cn.h3(this.k2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        crb crbVar;
        crb crbVar2;
        crb crbVar3;
        ytb ytbVar;
        crb crbVar4;
        ytb ytbVar2;
        ytb ytbVar3;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            kub kubVar = this.g1;
            if (kubVar != null && kubVar.R1) {
                kubVar.Q1 = false;
                kubVar.z(false, false);
                return false;
            }
            if (this.U1) {
                nm9 nm9Var = this.S0;
                if (nm9Var.v0) {
                    nm9Var.v0 = false;
                    nm9Var.z0 = SystemClock.elapsedRealtime();
                    nm9Var.y0 = true;
                    ((utb) nm9Var.a).e(false);
                    nm9Var.N.c(false);
                    nm9Var.O.c(false);
                    nm9Var.P.c(false);
                    nm9Var.invalidate();
                    return false;
                }
            } else if (!this.T1 && !kubVar.p()) {
                qtb qtbVar = this.h1;
                if (qtbVar.Q) {
                    qtbVar.d(false, true);
                    return false;
                }
                n35 n35Var = this.Q0;
                if (n35Var != null) {
                    t7 t7Var = n35Var.K;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.q2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (n35Var.w.c()) {
                        cn.x1(searchField);
                        return false;
                    }
                    n35Var.y.H(t7Var.T(true));
                    return false;
                }
                if (this.k0 != 0 || (ytbVar3 = this.z1) == null || !ytbVar3.r0()) {
                    if (this.k0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.j0;
                    iub iubVar = this.E0;
                    if (b == 0) {
                        ArrayList arrayList = iubVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((yp2) obj).n != null) {
                                iubVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.j0 == 1 && (((crbVar2 = this.O1) == null || (!crbVar2.n && !crbVar2.u)) && !this.y0)) {
                        if (crbVar2 != null && crbVar2.g && ((ytbVar2 = this.z1) == null || !ytbVar2.l0())) {
                            crb crbVar5 = this.O1;
                            if (!crbVar5.j) {
                            }
                        }
                        ytb ytbVar4 = this.z1;
                        if (ytbVar4 == null || !ytbVar4.r0()) {
                            if (this.z0 == 0 && (((this.P1 && !iubVar.i() && (((ytbVar = this.z1) == null || !ytbVar.l0()) && ((crbVar4 = this.O1) == null || crbVar4.Z0 == null))) || !this.f1.h) && (((crbVar3 = this.O1) == null || !crbVar3.g || (!crbVar3.n && !crbVar3.u)) && !this.y0 && (crbVar3 == null || !crbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.z0 != 0) {
                                p(true);
                                return false;
                            }
                            ab3 ab3Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ab3Var, this.b);
                            String M0 = uo6.M0(2131751328, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            efVar.X = uo6.M0(2131746843, null);
                            crb crbVar6 = this.O1;
                            if (crbVar6 != null && !crbVar6.g && !crbVar6.o) {
                                alertDialog$Builder.h(uo6.M0(crbVar6.c ? 2131744103 : 2131743935, null), new ktb(this, (byte) 9));
                            }
                            crb crbVar7 = this.O1;
                            alertDialog$Builder.j(uo6.M0((crbVar7 == null || !crbVar7.c || crbVar7.g) ? 2131751329 : 2131744136, null), new ktb(this, (byte) 10));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            efVar.show();
                            View d = efVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = d7c.k7;
                                f8c.X((TextView) d, i2, ab3Var);
                                k3a W = d7c.W(mr2.p(d7c.u0(i2, ab3Var), 51), 6, 6);
                                b8c g = f8c.g(i2, 51);
                                d.setBackground(W);
                                f8c.j(d, W, null, g, ab3Var);
                            }
                        }
                    }
                    if (this.j0 != 2 || (crbVar = this.O1) == null || crbVar.b0) {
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
        nm9 nm9Var = this.S0;
        if (i == 0) {
            u(false);
            nm9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        kub kubVar = this.g1;
        irb irbVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            irbVar.setVisibility(i2 == 1 ? 0 : 8);
            kubVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        c2d c2dVar = this.e1;
        jub jubVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            irbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.k1.setVisibility(8);
            this.n1.setVisibility(8);
            this.i1.setVisibility(8);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            jubVar.setVisibility(i2 == 2 ? 0 : 8);
            this.d1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.t0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            hpc hpcVar = this.t1;
            hpcVar.setAlpha(0.0f);
            hpcVar.setVisibility(8);
            c2dVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        vo8 vo8Var = this.G1;
        if (i2 == 1) {
            crb crbVar = this.O1;
            if (crbVar == null || !crbVar.n) {
                t();
                G();
            }
            if (vo8Var != null) {
                vo8Var.setAllowTouch(false);
            }
            jubVar.x(2, false);
            jubVar.x(3, false);
            jubVar.x(4, false);
            jubVar.x(5, false);
            jubVar.x(7, false);
            crb crbVar2 = this.O1;
            j = 0;
            c2dVar.setVisibility((crbVar2 == null || crbVar2.h0 < 30000) ? 8 : 0);
            irbVar.setAlpha(1.0f);
            irbVar.setTranslationY(0.0f);
            crb crbVar3 = this.O1;
            kubVar.setVisibility((crbVar3 == null || crbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            qx3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            hg3 hg3Var = C.h;
            if (hg3Var != null) {
                cn.r(hg3Var);
            }
            hg3 hg3Var2 = new hg3((Object) C, (byte) 22);
            C.h = hg3Var2;
            cn.h3(hg3Var2, 3500L);
            nm9Var.h();
        }
        this.Z1 = false;
        if (vo8Var != null) {
            vo8Var.setAllowTouch(i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1));
        }
        if (kubVar != null) {
            kubVar.h0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            i57.e0(i4).E(0);
            i57.e0(i4).Z0(false, true, false, 0);
            i57.e0(i4).Z0(false, true, false, 2);
            uob S1 = cq7.w1(i4).S1();
            if (S1.Q == j) {
                S1.R();
            }
            cq7.w1(i4).S1().T();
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
        iub iubVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        crb crbVar;
        boolean z;
        String str2;
        acc accVar;
        qtb qtbVar;
        d76 d76Var;
        boolean z2;
        vo8 vo8Var;
        ss5 ss5Var;
        ytb ytbVar;
        ss5 ss5Var2;
        crb crbVar2;
        long j;
        crb crbVar3;
        File file;
        tbc tbcVar;
        yi9 yi9Var;
        CharSequence charSequence2;
        boolean z3;
        crb crbVar4;
        zz n;
        crb crbVar5;
        xyc textureView;
        crb crbVar6;
        iub iubVar2 = this.E0;
        if (i2 == 0) {
            a0(false);
            nm9 nm9Var = this.S0;
            nm9Var.setVisibility(0);
            if (nm9Var != null) {
                nm9Var.g(false);
            }
            this.U0.setVisibility(0);
            lqd lqdVar = this.Z0;
            lqdVar.setVisibility(0);
            lqdVar.setAlpha(0.0f);
            this.N0.a(0L, true);
            crb crbVar7 = this.O1;
            if (crbVar7 != null) {
                crbVar7.i(false);
                this.O1 = null;
            }
            if (iubVar2 != null) {
                iubVar2.b();
                nm9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new dtb(this, (byte) 11));
            qx3 qx3Var = this.R0;
            if (qx3Var != null) {
                qx3Var.setVisibility(8);
            }
            this.a1.f(true);
            ss5 ss5Var3 = this.p1;
            if (ss5Var3 != null) {
                ss5Var3.f(true);
            }
        }
        acc accVar2 = this.d1;
        irb irbVar = this.p0;
        yi9 yi9Var2 = this.k1;
        n29 n29Var = this.f1;
        jub jubVar = this.b1;
        kub kubVar = this.g1;
        q4b q4bVar = this.t0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            crb crbVar8 = i2 == 1 ? this.O1 : null;
            ax3 ax3Var = this.i1;
            ax3Var.setEntry(crbVar8);
            int i5 = this.S1;
            iubVar = iubVar2;
            cb1 cb1Var = this.n1;
            if (i5 == 1) {
                yi9Var2.setVisibility(0);
                crb crbVar9 = this.O1;
                f0(crbVar9 != null && crbVar9.Y, false);
                cb1Var.setVisibility(0);
                jubVar.x(-9982, false);
                ((mv8) cb1Var.c).a(jubVar.j(), false);
                q4bVar.setRightPadding(cn.M(144.0f));
                r8 = 0;
            } else {
                crb crbVar10 = this.O1;
                if (crbVar10 == null || TextUtils.isEmpty(crbVar10.y)) {
                    r8 = 0;
                    q4bVar.setRightPadding(cn.M(48.0f));
                } else {
                    yi9Var2.setVisibility(8);
                    r8 = 0;
                    cb1Var.setVisibility(0);
                    ((mv8) cb1Var.c).a(true, false);
                    q4bVar.setRightPadding(cn.M(48.0f));
                }
            }
            ax3Var.setVisibility(r8);
            crb crbVar11 = this.O1;
            if (crbVar11 == null || !crbVar11.u) {
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            n29Var.setVisibility(r8);
            jubVar.setVisibility(r8);
            crb crbVar12 = this.O1;
            kubVar.setVisibility(((crbVar12 == null || crbVar12.J0 == 0) && this.z0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.c1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            crb crbVar13 = this.O1;
            layoutParams.bottomMargin = cn.M(((crbVar13 == null || crbVar13.J0 == 0) && this.z0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            irbVar.setVisibility(0);
            irbVar.clearFocus();
            crb crbVar14 = this.O1;
            kubVar.A(crbVar14 == null ? 86400 : crbVar14.I0, false);
            kubVar.setPeriodVisible(!cq7.w1(i4).S3() && ((crbVar = this.O1) == null || !crbVar.g));
            crb crbVar15 = this.O1;
            kubVar.setHasRoundVideo((crbVar15 == null || crbVar15.o0 == null) ? false : true);
            if (kubVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                crb crbVar16 = this.O1;
                if (crbVar16 == null || !crbVar16.n) {
                    i3 = i4;
                    charSequence = "";
                    kubVar.v(null, null);
                } else {
                    TLRPC.Peer peer = crbVar16.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = lvc.r(cq7.w1(i4).b2(Long.valueOf(peer.user_id)));
                        crb crbVar17 = this.O1;
                        append = new SpannableStringBuilder(qh7.v6()).append((CharSequence) " ").append((CharSequence) r);
                        crbVar17.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat O0 = cq7.w1(i4).O0(Long.valueOf(-im3.n(peer)));
                        CharSequence charSequence3 = O0 == null ? charSequence : O0.title;
                        crb crbVar18 = this.O1;
                        append = new SpannableStringBuilder(qh7.v6()).append((CharSequence) " ").append(charSequence3);
                        crbVar18.p = append;
                    }
                    String str3 = this.O1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(uo6.M0(2131744188, null));
                        i3 = i4;
                        spannableString.setSpan(new lg7((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    kubVar.v(append, str);
                }
            }
            crb crbVar19 = this.O1;
            boolean z4 = (crbVar19 != null && crbVar19.v() && this.O1.t()) ? false : true;
            boolean z5 = accVar2.n0;
            accVar2.n0 = z4;
            accVar2.m0.g(z4, true);
            accVar2.invalidate();
        } else {
            iubVar = iubVar2;
            i3 = i4;
            charSequence = "";
        }
        d81 d81Var = this.y1;
        acc accVar3 = this.x1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            q4bVar.setVisibility(0);
            accVar3.setVisibility(0);
            crb crbVar20 = this.O1;
            if (crbVar20 == null || !crbVar20.b0) {
                str2 = null;
            } else {
                str2 = null;
                q4bVar.l(uo6.M0(2131745919, null), false);
            }
            irbVar.setVisibility(0);
            d81Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            q4bVar.l(uo6.M0(2131745919, str2), z);
        }
        qtb qtbVar2 = this.h1;
        if (i2 == 1) {
            this.R1 = z;
            crb crbVar21 = this.O1;
            boolean z6 = (crbVar21 == null || crbVar21.J0 == 0) ? false : true;
            boolean z7 = crbVar21 != null && crbVar21.g;
            String M0 = uo6.M0(z7 ? 2131751277 : z6 ? 2131743253 : 2131747819, null);
            boolean z8 = !z6;
            boolean z9 = z7;
            if (TextUtils.equals(M0, n29Var.d) && z8 == n29Var.e) {
                yi9Var = yi9Var2;
            } else {
                n29Var.removeView(n29Var.c);
                yi9Var = yi9Var2;
                Context context = n29Var.getContext();
                n29Var.d = M0;
                n29Var.e = z8;
                m29 m29Var = new m29(n29Var, context, M0, z8);
                n29Var.c = m29Var;
                m29Var.setContentDescription(M0);
                n29Var.addView(n29Var.c, eff.c(-2.0f, -2));
                n29Var.e();
            }
            accVar3.setVisibility(8);
            d81Var.setVisibility(8);
            if (!this.l2) {
                crb crbVar22 = this.O1;
                if (crbVar22 == null || !crbVar22.u) {
                    jubVar.set(crbVar22);
                } else {
                    jubVar.l(crbVar22);
                }
            }
            this.l2 = false;
            kubVar.f.getEditText().setOnPremiumMenuLockClickListener(cq7.w1(i3).r5() ? null : new dtb(this, (byte) 12));
            qtbVar2.setVisibility(this.L1 == null ? 8 : 0);
            ArrayList arrayList = this.L1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.N1;
                ArrayList arrayList3 = this.M1;
                qtbVar2.d(false, false);
                qtbVar2.c = arrayList;
                qtbVar2.d = arrayList2;
                qtbVar2.e = arrayList3;
                qtbVar2.x = new t3c(Integer.toString(arrayList.size()), 20.0f, cn.r1("fonts/num.otf"));
                qtbVar2.O = new t3c(uo6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                qtbVar2.b.j3.O(false);
                qtbVar2.setSelected(this.L1.indexOf(this.O1));
            }
            accVar2.setMaxCount((z6 || z9 || this.L1 != null || ((crbVar6 = this.O1) != null && (crbVar6.v() || !this.O1.K))) ? 1 : 3);
            if (i != 2) {
                crb crbVar23 = this.O1;
                if (crbVar23 == null || !(crbVar23.c || crbVar23.g || this.y0)) {
                    kubVar.c0 = true;
                    charSequence2 = charSequence;
                    kubVar.f.setText(charSequence2);
                    crb crbVar24 = this.O1;
                    n29Var.d(4, crbVar24 != null || ((!crbVar24.u || crbVar24.K) && !crbVar24.v()));
                    boolean z10 = e41.a;
                    n29Var.d(3, false);
                    if (!this.R1 && !kubVar.o()) {
                        uob S1 = cq7.w1(i3).S1();
                        int A = A();
                        n = S1.n();
                        if (n != null || !n.a(S1.a, A) || ((crbVar5 = this.O1) != null && (crbVar5.g || crbVar5.J0 != 0))) {
                            z3 = true;
                            n29Var.setShareEnabled(z3);
                            crb crbVar25 = this.O1;
                            yi9Var.setImageResource((crbVar25 == null && crbVar25.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            boolean z11 = false;
                            jubVar.setVisibility(0);
                            accVar2.setVisibility(0);
                            q4bVar.setVisibility(0);
                            q4bVar.setTranslationX(0.0f);
                            crbVar4 = this.O1;
                            if (crbVar4 != null) {
                                if (crbVar4.J0 != 0) {
                                    q4bVar.l(charSequence2, false);
                                } else if (crbVar4.g) {
                                    d76Var = null;
                                    q4bVar.l(uo6.M0(2131745918, null), false);
                                    accVar = accVar3;
                                    qtbVar = qtbVar2;
                                } else if (crbVar4.u) {
                                    q4bVar.l(uo6.M0(2131745916, null), false);
                                } else {
                                    if (crbVar4.n) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i7 = i3;
                                        af0 af0Var = new af0(32.0f, i7, q4bVar);
                                        q4bVar.setTranslationX(-cn.M(6.0f));
                                        SpannableString spannableString2 = new SpannableString("a");
                                        spannableString2.setSpan(af0Var, 0, 1, 33);
                                        if (this.O1.q instanceof TLRPC.TL_peerUser) {
                                            TLRPC.User b2 = cq7.w1(i7).b2(Long.valueOf(this.O1.q.user_id));
                                            af0Var.e(b2);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) lvc.r(b2));
                                            accVar = accVar3;
                                            qtbVar = qtbVar2;
                                        } else {
                                            accVar = accVar3;
                                            qtbVar = qtbVar2;
                                            TLRPC.Chat O02 = cq7.w1(i7).O0(Long.valueOf(-im3.n(this.O1.q)));
                                            af0Var.b(O02);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append(O02 != null ? O02.title : charSequence2);
                                        }
                                        q4bVar.l(spannableStringBuilder, false);
                                        z2 = true;
                                        d76Var = null;
                                        if (i == z2) {
                                            d76 d76Var2 = kubVar.Y0;
                                            if (d76Var2 != null) {
                                                d76Var2.v();
                                                kubVar.Y0 = d76Var;
                                            }
                                            this.o1.f(z2);
                                            qtb qtbVar3 = qtbVar;
                                            if (qtbVar3.Q) {
                                                qtbVar3.d(false, z2);
                                            }
                                        }
                                        if (i2 == 2 && (crbVar2 = this.O1) != null) {
                                            j = crbVar2.e0;
                                            if (j < 0) {
                                                crbVar2.e0 = 0L;
                                                j = 0;
                                            }
                                            this.Q1 = j;
                                            long duration = jubVar.getDuration() >= 100 ? this.O1.h0 : jubVar.getDuration();
                                            crbVar3 = this.O1;
                                            if (crbVar3.h0 <= 0) {
                                                crbVar3.h0 = duration;
                                            }
                                            file = crbVar3.Z0;
                                            if (file == null) {
                                                file = crbVar3.L;
                                            }
                                            String absolutePath = file.getAbsolutePath();
                                            crb crbVar26 = this.O1;
                                            this.x1.u(false, absolutePath, crbVar26.h0, crbVar26.P);
                                            crb crbVar27 = this.O1;
                                            float f = duration;
                                            long j2 = (long) (crbVar27.Z * f);
                                            long j3 = (long) (crbVar27.a0 * f);
                                            accVar.d1 = j2;
                                            accVar.e1 = j3;
                                            tbcVar = accVar.h;
                                            if (tbcVar != null) {
                                                tbcVar.a(true);
                                            }
                                            aib aibVar = new aib(this, (byte) 3);
                                            accVar.setDelegate(new ap8(aibVar, (byte) 24));
                                            float max = (this.Q1 / Math.max(1L, duration)) * 0.96f;
                                            accVar.setVideoLeft(max);
                                            accVar.setVideoRight(0.04f + max);
                                            aibVar.a(Boolean.TRUE, Float.valueOf(max));
                                        }
                                        vo8Var = this.G1;
                                        if (vo8Var != null) {
                                            vo8Var.setAllowTouch(false);
                                        }
                                        ss5Var = this.q1;
                                        if (ss5Var != null) {
                                            ss5Var.f(true);
                                        }
                                        u51.e();
                                        if (kubVar != null) {
                                            le1 le1Var = kubVar.f;
                                            le1Var.l();
                                            le1Var.m(true);
                                            kubVar.h0 = true;
                                        }
                                        if (jubVar != 0) {
                                            jubVar.x(8, i2 != 1);
                                        }
                                        ytbVar = this.z1;
                                        if (ytbVar != null) {
                                            ytbVar.setCoverPreview(i2 != 1);
                                        }
                                        ss5Var2 = this.r1;
                                        if (ss5Var2 != null) {
                                            ss5Var2.f(true);
                                        }
                                        iubVar.setPreview(i2 != 1 && iubVar.i());
                                    }
                                    z11 = false;
                                }
                                accVar = accVar3;
                                qtbVar = qtbVar2;
                                z2 = true;
                                d76Var = null;
                                if (i == z2) {
                                }
                                if (i2 == 2) {
                                    j = crbVar2.e0;
                                    if (j < 0) {
                                    }
                                    this.Q1 = j;
                                    if (jubVar.getDuration() >= 100) {
                                    }
                                    crbVar3 = this.O1;
                                    if (crbVar3.h0 <= 0) {
                                    }
                                    file = crbVar3.Z0;
                                    if (file == null) {
                                    }
                                    String absolutePath2 = file.getAbsolutePath();
                                    crb crbVar262 = this.O1;
                                    this.x1.u(false, absolutePath2, crbVar262.h0, crbVar262.P);
                                    crb crbVar272 = this.O1;
                                    float f2 = duration;
                                    long j22 = (long) (crbVar272.Z * f2);
                                    long j32 = (long) (crbVar272.a0 * f2);
                                    accVar.d1 = j22;
                                    accVar.e1 = j32;
                                    tbcVar = accVar.h;
                                    if (tbcVar != null) {
                                    }
                                    aib aibVar2 = new aib(this, (byte) 3);
                                    accVar.setDelegate(new ap8(aibVar2, (byte) 24));
                                    float max2 = (this.Q1 / Math.max(1L, duration)) * 0.96f;
                                    accVar.setVideoLeft(max2);
                                    accVar.setVideoRight(0.04f + max2);
                                    aibVar2.a(Boolean.TRUE, Float.valueOf(max2));
                                }
                                vo8Var = this.G1;
                                if (vo8Var != null) {
                                }
                                ss5Var = this.q1;
                                if (ss5Var != null) {
                                }
                                u51.e();
                                if (kubVar != null) {
                                }
                                if (jubVar != 0) {
                                }
                                ytbVar = this.z1;
                                if (ytbVar != null) {
                                }
                                ss5Var2 = this.r1;
                                if (ss5Var2 != null) {
                                }
                                iubVar.setPreview(i2 != 1 && iubVar.i());
                            }
                            accVar = accVar3;
                            qtbVar = qtbVar2;
                            d76Var = null;
                            q4bVar.l(uo6.M0(2131745917, null), z11);
                        }
                    }
                    z3 = false;
                    n29Var.setShareEnabled(z3);
                    crb crbVar252 = this.O1;
                    yi9Var.setImageResource((crbVar252 == null && crbVar252.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    boolean z112 = false;
                    jubVar.setVisibility(0);
                    accVar2.setVisibility(0);
                    q4bVar.setVisibility(0);
                    q4bVar.setTranslationX(0.0f);
                    crbVar4 = this.O1;
                    if (crbVar4 != null) {
                    }
                    accVar = accVar3;
                    qtbVar = qtbVar2;
                    d76Var = null;
                    q4bVar.l(uo6.M0(2131745917, null), z112);
                } else {
                    if (crbVar23.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    crb crbVar28 = this.O1;
                    if (crbVar28.K && crbVar28.a1 != null && (textureView = jubVar.getTextureView()) != null) {
                        textureView.setDelegate(new ktb(this, (byte) 2));
                    }
                    kubVar.setText(this.O1.C0);
                }
            }
            charSequence2 = charSequence;
            crb crbVar242 = this.O1;
            n29Var.d(4, crbVar242 != null || ((!crbVar242.u || crbVar242.K) && !crbVar242.v()));
            boolean z102 = e41.a;
            n29Var.d(3, false);
            if (!this.R1) {
                uob S12 = cq7.w1(i3).S1();
                int A2 = A();
                n = S12.n();
                if (n != null) {
                }
                z3 = true;
                n29Var.setShareEnabled(z3);
                crb crbVar2522 = this.O1;
                yi9Var.setImageResource((crbVar2522 == null && crbVar2522.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                boolean z1122 = false;
                jubVar.setVisibility(0);
                accVar2.setVisibility(0);
                q4bVar.setVisibility(0);
                q4bVar.setTranslationX(0.0f);
                crbVar4 = this.O1;
                if (crbVar4 != null) {
                }
                accVar = accVar3;
                qtbVar = qtbVar2;
                d76Var = null;
                q4bVar.l(uo6.M0(2131745917, null), z1122);
            }
            z3 = false;
            n29Var.setShareEnabled(z3);
            crb crbVar25222 = this.O1;
            yi9Var.setImageResource((crbVar25222 == null && crbVar25222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            boolean z11222 = false;
            jubVar.setVisibility(0);
            accVar2.setVisibility(0);
            q4bVar.setVisibility(0);
            q4bVar.setTranslationX(0.0f);
            crbVar4 = this.O1;
            if (crbVar4 != null) {
            }
            accVar = accVar3;
            qtbVar = qtbVar2;
            d76Var = null;
            q4bVar.l(uo6.M0(2131745917, null), z11222);
        } else {
            accVar = accVar3;
            qtbVar = qtbVar2;
            d76Var = null;
        }
        z2 = true;
        if (i == z2) {
        }
        if (i2 == 2) {
        }
        vo8Var = this.G1;
        if (vo8Var != null) {
        }
        ss5Var = this.q1;
        if (ss5Var != null) {
        }
        u51.e();
        if (kubVar != null) {
        }
        if (jubVar != 0) {
        }
        ytbVar = this.z1;
        if (ytbVar != null) {
        }
        ss5Var2 = this.r1;
        if (ss5Var2 != null) {
        }
        iubVar.setPreview(i2 != 1 && iubVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            hub hubVar = this.l0;
            hubVar.setAlpha(1.0f);
            hubVar.setTranslationX(0.0f);
            hubVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        dtb dtbVar = this.B2;
        if (dtbVar != null) {
            dtbVar.run();
            this.B2 = null;
        } else {
            P();
        }
        crb crbVar = this.O1;
        if (crbVar != null) {
            if (crbVar.n) {
                t();
                G();
                r();
            } else if (crbVar.u) {
                if (crbVar.K) {
                    this.b1.t(crbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        dr9 dr9Var;
        boolean z = false;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.B2 = new dtb(this, (byte) 8);
            }
        }
        kub kubVar = this.g1;
        if (kubVar != null) {
            kubVar.f.v();
        }
        nm9 nm9Var = this.S0;
        if (nm9Var != null) {
            nm9Var.h();
        }
        byte b = 1;
        o29 o29Var = this.s1;
        if (o29Var != null) {
            uob S1 = cq7.w1(o29Var.a).S1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) S1.i.f(yuc.h(S1.a).n);
            o29Var.b = S1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            o29Var.c.invalidate();
        }
        ytb ytbVar = this.z1;
        if (ytbVar != null && (dr9Var = ytbVar.s0.d) != null) {
            dr9Var.postRunnable(dr9Var.x);
        }
        jub jubVar = this.b1;
        if (jubVar != null) {
            jubVar.x(0, false);
        }
        vx3 vx3Var = cq7.w1(this.c).S1().w;
        if (vx3Var.c || vx3Var.d) {
            return;
        }
        vx3Var.d = true;
        rx3 rx3Var = new rx3(vx3Var, b);
        qs7 a0 = qs7.a0(vx3Var.a);
        a0.a.b(new jn7((Object) a0, z, (Object) rx3Var, (byte) 18));
    }

    public final void Q(int i, int i2) {
        ytb ytbVar;
        fub fubVar;
        gub gubVar;
        ytb ytbVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (ytbVar2 = this.z1) != null) {
            ytbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (ytbVar = this.z1) != null) {
            ytbVar.H0.setLayerType(0, null);
        }
        vo8 vo8Var = this.G1;
        if (vo8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            vo8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            fub fubVar2 = this.v1;
            if (fubVar2 != null) {
                fubVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (fubVar = this.v1) != null) {
            fubVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            fub fubVar3 = this.v1;
            fubVar3.y = null;
            i83 i83Var = fubVar3.f;
            i83Var.P = null;
            i83Var.d = null;
            i83Var.N = false;
            fubVar3.d.setVisibility(8);
            fubVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            gub gubVar2 = this.w1;
            if (gubVar2 != null) {
                gubVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (gubVar = this.w1) == null) {
            return;
        }
        gubVar.setVisibility(8);
        this.w1.setAppearProgress(0.0f);
        gub gubVar3 = this.w1;
        gubVar3.b = null;
        i83 i83Var2 = gubVar3.h;
        i83Var2.P = null;
        i83Var2.d = null;
        i83Var2.N = false;
        gubVar3.e.setVisibility(8);
        gubVar3.setVisibility(8);
    }

    public final void R(oub oubVar) {
        zz n;
        tub tubVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (cq7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (tubVar = this.n) != null && tubVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cn.w3(windowManager, tubVar, layoutParams);
            windowManager.addView(tubVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = cq7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (oubVar != null) {
            this.J = oubVar;
            this.N = oubVar.a;
            rectF.set(oubVar.c);
            this.K = oubVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = cn.M(100.0f);
            Point point = cn.q;
            rectF.set(0.0f, M, point.x, cn.M(100.0f) + point.y);
            this.K = cn.M(8.0f);
        }
        mub mubVar = this.r;
        mubVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        mubVar.setTranslationX(0.0f);
        mubVar.setTranslationY(0.0f);
        mubVar.b(0.0f);
        mubVar.setScaleX(1.0f);
        mubVar.setScaleY(1.0f);
        this.O = 0.0f;
        cn.i2(this.b);
        e(1.0f, true, new dtb(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(nub nubVar, crb crbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (cq7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cn.w3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.O1 = crbVar;
        this.S1 = crbVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (nubVar != null) {
            this.J = nubVar;
            this.N = nubVar.a;
            rectF.set(nubVar.c);
            this.K = nubVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = cn.M(100.0f);
            Point point = cn.q;
            rectF.set(0.0f, M, point.x, cn.M(100.0f) + point.y);
            this.K = cn.M(8.0f);
        }
        mub mubVar = this.r;
        mubVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        mubVar.setTranslationX(0.0f);
        mubVar.setTranslationY(0.0f);
        mubVar.b(0.0f);
        mubVar.setScaleX(1.0f);
        mubVar.setScaleY(1.0f);
        this.O = 0.0f;
        cn.i2(this.b);
        crb crbVar2 = this.O1;
        if (crbVar2 != null) {
            this.g1.setText(crbVar2.C0);
        }
        K(new dtb(this, (byte) 2), j);
        J(this.O1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.f1.b(false, false);
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void T() {
        d76 d76Var;
        byte b = 1;
        jub jubVar = this.b1;
        if (jubVar != null) {
            jubVar.x(4, true);
        }
        kub kubVar = this.g1;
        if (kubVar != null && (d76Var = kubVar.Y0) != null) {
            d76Var.v();
            kubVar.Y0 = null;
        }
        a19 a19Var = new a19((e) new aub(this, (byte) 1), 14, false);
        a19Var.setOnDismissListener(new ntb(this, b));
        a19Var.show();
    }

    public final void U(nub nubVar, crb crbVar) {
        zz n;
        tub tubVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (cq7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (tubVar = this.n) != null && tubVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cn.w3(windowManager, tubVar, layoutParams);
            windowManager.addView(tubVar, layoutParams);
            g0();
        }
        this.O1 = crbVar;
        atb.a(i, crbVar);
        crb crbVar2 = this.O1;
        int i2 = (crbVar2 == null || !crbVar2.K) ? 0 : 1;
        this.S1 = i2;
        this.w0.g = crbVar2 != null && crbVar2.u && i2 == 1;
        if (this.z0 == 0 && (n = cq7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (nubVar != null) {
            this.J = nubVar;
            this.N = nubVar.a;
            rectF.set(nubVar.c);
            this.K = nubVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = cn.M(100.0f);
            Point point = cn.q;
            rectF.set(0.0f, M, point.x, cn.M(100.0f) + point.y);
            this.K = cn.M(8.0f);
        }
        mub mubVar = this.r;
        mubVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        mubVar.setTranslationX(0.0f);
        mubVar.setTranslationY(0.0f);
        mubVar.b(0.0f);
        mubVar.setScaleX(1.0f);
        mubVar.setScaleY(1.0f);
        this.O = 0.0f;
        cn.i2(this.b);
        crb crbVar3 = this.O1;
        if (crbVar3 != null) {
            this.g1.setText(crbVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new dtb(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        fr9 fr9Var = this.A1;
        if (fr9Var != null) {
            fr9Var.bringToFront();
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
        hpc hpcVar = this.t1;
        if (hpcVar != null) {
            hpcVar.bringToFront();
        }
        vo8 vo8Var = this.G1;
        if (vo8Var != null) {
            vo8Var.bringToFront();
        }
        mo8 mo8Var = this.I1;
        if (mo8Var != null) {
            mo8Var.bringToFront();
        }
        oo8 oo8Var = this.J1;
        if (oo8Var != null) {
            oo8Var.bringToFront();
        }
        o29 o29Var = this.s1;
        if (o29Var != null) {
            o29Var.bringToFront();
        }
        ze1 ze1Var = this.u1;
        if (ze1Var != null) {
            ze1Var.bringToFront();
        }
    }

    public final void W(crb crbVar, boolean z) {
        crb crbVar2;
        boolean z2;
        if (crbVar == null || this.b1.getWidth() <= 0 || this.b1.getHeight() <= 0) {
            return;
        }
        File file = z ? crbVar.O0 : crbVar.N0;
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
        cn.n0 = true;
        view.draw(canvas);
        cn.n0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        xyc textureView = this.b1.getTextureView();
        if (crbVar.K && !crbVar.u && textureView != null) {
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
        File file2 = crbVar.Q0;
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
                rk4.g(e, true);
            }
        }
        File file3 = crbVar.P0;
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
                rk4.g(e2, true);
            }
        }
        ytb ytbVar = this.z1;
        if (ytbVar != null && ytbVar.v0 != null) {
            canvas.save();
            canvas.scale(f, f);
            ytb ytbVar2 = this.z1;
            ytbVar2.m0 = true;
            tc8 tc8Var = ytbVar2.v0;
            tc8Var.a = true;
            tc8Var.draw(canvas);
            ytb ytbVar3 = this.z1;
            ytbVar3.v0.a = false;
            ytbVar3.m0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = crb.w(this.c, "jpg");
        if (z) {
            crbVar2 = crbVar;
            z2 = z;
            Utilities.g.b(new bo7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) crbVar2, (byte) 23));
        } else {
            crbVar2 = crbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                rk4.g(e3, true);
            }
        }
        if (!z2) {
            crbVar2.N0 = w;
        }
        crbVar2.b1 = createScaledBitmap;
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
        zz n;
        ?? r17;
        int i;
        ysb ysbVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (ysbVar != null) {
            ysbVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        sz0 sz0Var = sz0.H;
        if (z) {
            ax3 ax3Var = this.i1;
            ax3Var.getClass();
            ax3Var.c(uo6.N0("VideoConvertFail"));
            sz0Var.a();
            m29 m29Var = this.f1.c;
            int i2 = -this.Y1;
            this.Y1 = i2;
            cn.E3(i2, m29Var, null);
            return;
        }
        kub kubVar = this.g1;
        if (kubVar != null && kubVar.o()) {
            sz0Var.a();
            kp kpVar = kubVar.w;
            int i3 = -this.Y1;
            this.Y1 = i3;
            cn.E3(i3, kpVar, null);
            kubVar.e();
            return;
        }
        crb crbVar = this.O1;
        int i4 = this.c;
        byte b = 0;
        if ((crbVar == null || (!crbVar.g && crbVar.J0 == 0)) && (n = cq7.w1(i4).j0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = cq7.w1(i4).r5();
        ab3 ab3Var = this.a;
        boolean z2 = true;
        if (kubVar != null && !this.O1.D0) {
            CharSequence text = kubVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((w5c[]) spannable.getSpans(0, text.length(), w5c.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new b61(this.n, ab3Var).Q(R.raw.voip_invite, 36, cn.R2(uo6.M0(2131744031, null), d7c.Rc, 0, new otb(this, (byte) 2), ab3Var)).k(true);
                    int i5 = -this.Y1;
                    this.Y1 = i5;
                    cn.E3(i5, kubVar, null);
                    return;
                }
            }
        }
        crb crbVar2 = this.O1;
        if (crbVar2.g || crbVar2.J0 != 0) {
            crbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.R != 0) {
            crbVar2.v0 = cq7.w1(i4).n1(this.R);
        }
        jub jubVar = this.b1;
        jubVar.x(3, true);
        ysb ysbVar2 = new ysb(this.b, this.O1.I0, ab3Var);
        ysbVar2.N0(this.O1.E0);
        ysbVar2.M0(this.O1.v0);
        ysbVar2.y1 = this.Q;
        ysbVar2.N1 = new ftb(this, (byte) 15);
        ysbVar2.A0(!this.E0.i());
        ArrayList arrayList = this.M1;
        ysbVar2.J0(arrayList == null ? this.O1.r() : arrayList.size());
        ysbVar2.H0(false);
        CharSequence text2 = kubVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (fsc fscVar : (fsc[]) ((Spanned) text2).getSpans(0, text2.length(), fsc.class)) {
                if (fscVar != null) {
                    try {
                        TLRPC.User b2 = cq7.w1(i4).b2(Long.valueOf(Long.parseLong(fscVar.getURL())));
                        if (b2 != null && !lvc.D(b2) && lvc.p(b2) != null && !arrayList2.contains(b2)) {
                            arrayList2.add(lvc.p(b2));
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
                        TLObject g2 = cq7.w1(i4).g2(charSequence);
                        if (g2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) g2;
                            if (!user.bot && !lvc.D(user)) {
                                i = i4;
                                if (user.id != 777000 && !lvc.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject g22 = cq7.w1(i8).g2(charSequence2);
                r17 = z4;
                if (g22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) g22;
                    r17 = z4;
                    if (!user2.bot) {
                        r17 = z4;
                        if (!lvc.D(user2)) {
                            r17 = z4;
                            if (user2.id != 777000) {
                                r17 = z4;
                                if (!lvc.B(user2)) {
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
        ysbVar2.L1 = arrayList2;
        ysbVar2.P1 = new ftb(this, (byte) 16);
        ysbVar2.Q1 = new ftb(this, (byte) 17);
        ysbVar2.M1 = new ktb(this, (byte) 11);
        this.u0 = ysbVar2;
        crb crbVar3 = this.O1;
        if (crbVar3.K) {
            if (jubVar != null && !crbVar3.f0 && this.j0 != 2) {
                crbVar3.e0 = jubVar.getCurrentPosition();
                ftb ftbVar = new ftb(this, (byte) 18);
                fr9 fr9Var = this.A1;
                View view = this.D1;
                View[] viewArr = new View[3];
                viewArr[0] = jubVar;
                viewArr[r17] = fr9Var;
                viewArr[2] = view;
                jubVar.g(ftbVar, viewArr);
            }
            ysb ysbVar3 = this.u0;
            Bitmap bitmap = this.O1.g0;
            dtb dtbVar = new dtb(this, (byte) 28);
            if (bitmap != null) {
                ysbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            ysbVar3.U1 = bitmapDrawable;
            ysbVar3.V1 = dtbVar;
            eu1 eu1Var = ysbVar3.k1;
            if (eu1Var != null) {
                for (View view2 : eu1Var.getViewPages()) {
                    if (view2 instanceof ssb) {
                        ssb ssbVar = (ssb) view2;
                        ssbVar.h(false);
                        ssbVar.f(false);
                    }
                }
            }
        }
        this.u0.setOnDismissListener(new ntb(this, b));
        this.u0.show();
    }

    public final void Y(pub pubVar) {
        int i = 0;
        RectF rectF = this.L;
        if (pubVar != null) {
            this.J = pubVar;
            this.N = pubVar.a;
            rectF.set(pubVar.c);
            this.K = pubVar.b;
        } else {
            this.J = null;
            this.N = false;
            float M = cn.M(100.0f);
            Point point = cn.q;
            rectF.set(0.0f, M, point.x, cn.M(100.0f) + point.y);
            this.K = cn.M(8.0f);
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, v28.w1);
        return false;
    }

    public final void a0(boolean z) {
        if (!this.A2 || z) {
            this.w2 = false;
            Activity activity = this.b;
            if (activity != null) {
                boolean z2 = activity.checkSelfPermission("android.permission.CAMERA") != 0;
                this.w2 = z2;
                if (z2) {
                    Drawable mutate = activity.getResources().getDrawable(R.drawable.story_camera).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    qr2 qr2Var = new qr2(new ColorDrawable(-14540254), mutate);
                    int M = cn.M(64.0f);
                    int M2 = cn.M(64.0f);
                    qr2Var.e = M;
                    qr2Var.f = M2;
                    this.E0.setCameraThumb(qr2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = d7c.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, d7c.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder W2 = cn.W2(uo6.M0(2131746873, null));
                        ef efVar = alertDialog$Builder.a;
                        efVar.X = W2;
                        alertDialog$Builder.j(uo6.M0(2131746865, null), new ktb(this, (byte) 5));
                        alertDialog$Builder.g(uo6.M0(2131751695, null), null);
                        efVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, v28.v1);
                    this.A2 = true;
                }
            }
            if (this.w2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new dtb(this, (byte) 15));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = v35.a().c;
        ptb ptbVar = this.D2;
        if (!arrayList.contains(ptbVar)) {
            arrayList.add(ptbVar);
        }
        int i = this.c;
        v28.f(i).a(this, v28.H5);
        v28.f(i).a(this, v28.e3);
    }

    public final void b0(Runnable runnable) {
        ztb ztbVar = this.F0;
        if (ztbVar == null || ztbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new gob(this, this.F0.getTextureView().getBitmap(), runnable, (byte) 6));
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
        mub mubVar = this.r;
        float f = mubVar.a;
        float f2 = mubVar.b;
        mubVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new i12(this, f, f2, (byte) 8));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(k93.h);
        this.n2.addListener(new wtb(this, (byte) 0));
        this.n2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new xtb(this, (byte) 1)).setListener(new qy((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(k93.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        qx3 qx3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            n35 n35Var = this.Q0;
            byte b = 0;
            if (n35Var == null) {
                if (z) {
                    s(false);
                }
                n35Var = this.Q0;
                if (n35Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (n35Var.b0) {
                this.u2 = new gtb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            h8b h8bVar = this.s2;
            if (h8bVar != null) {
                h8bVar.d();
                this.s2 = null;
            }
            n35 n35Var2 = this.Q0;
            if (n35Var2 == null) {
                if (z) {
                    s(false);
                }
                n35Var2 = this.Q0;
                if (n35Var2 == null) {
                    return;
                }
            }
            n35Var2.O = false;
            if (z && (qx3Var = this.R0) != null) {
                qx3Var.a(false);
            }
            mub mubVar = this.r;
            if (mubVar != null) {
                mubVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.Q0.setImportantForAccessibility(z ? 0 : 4);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            tub tubVar = this.n;
            float height = z ? 0.0f : (tubVar.getHeight() - this.Q0.h()) + (cn.n * 2.5f);
            tubVar.getHeight();
            n35 n35Var3 = this.Q0;
            n35Var3.O = !z;
            this.o2 = this.n2 == null;
            byte b3 = 2;
            if (z) {
                h8b h8bVar2 = new h8b(n35Var3, h8b.p, height);
                this.s2 = h8bVar2;
                h8bVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new o52(this, height, b3));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new ltb(this, b));
                this.r2.addListener(new wtb(this, b2));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(k93.h);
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
            rk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // r28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zz n;
        if (i == v28.H5) {
            nm9 nm9Var = this.S0;
            if (nm9Var == null || this.Z1) {
                return;
            }
            nm9Var.h();
            return;
        }
        if (i == v28.e3) {
            byte b = this.j0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = cq7.w1(i3).S1().n()) != null && n.a(i3, 1)) {
                    crb crbVar = this.O1;
                    if (crbVar == null || crbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.R1 && !this.g1.o()) {
                uob S1 = cq7.w1(i3).S1();
                int A = A();
                zz n2 = S1.n();
                if (n2 != null) {
                    if (n2.a(S1.a, A)) {
                        crb crbVar2 = this.O1;
                        if (crbVar2 != null) {
                            if (!crbVar2.g) {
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
        mub mubVar = this.r;
        if (!z) {
            this.P = null;
            this.M = f;
            i();
            mubVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.T.d();
        v28.e().k(v28.l1, 512);
        this.P = Float.valueOf(this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.I = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new ltb(this, b));
        this.I.addListener(new it4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.I.setDuration(250L);
            this.I.setInterpolator(k93.h);
        } else if (f > 0.0f || mubVar.a < cn.M(20.0f)) {
            this.I.setDuration(300L);
            this.I.setInterpolator(new kg4((byte) 1));
        } else if (f >= 0.0f || !this.S) {
            this.I.setDuration(400L);
            this.I.setInterpolator(k93.h);
        } else {
            this.I.setDuration(200L);
            this.I.setInterpolator(k93.h);
            this.S = false;
        }
        this.I.start();
    }

    public final void e0(String str) {
        int i;
        ddc ddcVar = this.I0;
        ddcVar.clearAnimation();
        ztb ztbVar = this.F0;
        if ((ztbVar != null && ztbVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(ddcVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                ddcVar.setContentDescription(uo6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            ddcVar.setContentDescription(uo6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                ddcVar.setContentDescription(uo6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            ddcVar.setContentDescription(uo6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (ddcVar.n != i) {
            ddcVar.n = i;
            ValueAnimator valueAnimator = ddcVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                ddcVar.r = null;
            }
            ddcVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(ddcVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        tp2 tp2Var;
        if (z) {
            ss5 ss5Var = this.p1;
            if (ss5Var != null) {
                ss5Var.f(true);
            }
            ss5 ss5Var2 = this.q1;
            if (ss5Var2 != null) {
                ss5Var2.f(true);
            }
            ss5 ss5Var3 = this.o1;
            if (ss5Var3 != null) {
                ss5Var3.f(true);
            }
            ss5 ss5Var4 = this.a1;
            if (ss5Var4 != null) {
                ss5Var4.f(true);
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
        if (z && (tp2Var = this.M0) != null && tp2Var.e) {
            tp2Var.a(false, z2);
        }
        m0(z2);
        rtb rtbVar = this.U0;
        os5 os5Var = this.Y0;
        os5 os5Var2 = this.X0;
        if (!z2) {
            os5Var2.setAlpha((z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
            os5Var2.setTranslationY((z && this.j0 == 0 && !H()) ? 0.0f : cn.M(16.0f));
            os5Var.setAlpha((!z && this.j0 == 0 && H()) ? 0.6f : 0.0f);
            os5Var.setTranslationY((!z && this.j0 == 0 && H()) ? 0.0f : cn.M(16.0f));
            rtbVar.setAlpha((z || this.j0 != 0 || H()) ? 0.0f : 1.0f);
            rtbVar.setTranslationY((z || this.j0 != 0 || H()) ? cn.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(os5Var2, (Property<os5, Float>) property, (z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(os5Var2, (Property<os5, Float>) property2, (z && this.j0 == 0 && !H()) ? 0.0f : cn.M(16.0f)), ObjectAnimator.ofFloat(os5Var, (Property<os5, Float>) property, (!z && this.j0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(os5Var, (Property<os5, Float>) property2, (!z && this.j0 == 0 && H()) ? 0.0f : cn.M(16.0f)), ObjectAnimator.ofFloat(rtbVar, (Property<rtb, Float>) property, (z || this.j0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(rtbVar, (Property<rtb, Float>) property2, (z || this.j0 != 0 || H()) ? cn.M(16.0f) : 0.0f));
        this.d2.setDuration(260L);
        this.d2.setInterpolator(k93.h);
        this.d2.start();
    }

    public final void f0(boolean z, boolean z2) {
        vi9 vi9Var = this.j1;
        if (vi9Var == null) {
            vi9 vi9Var2 = new vi9(R.raw.media_mute_unmute, cn.M(28.0f), cn.M(28.0f), true, null);
            this.j1 = vi9Var2;
            vi9Var2.J *= 1.5f;
            vi9Var = vi9Var2;
        }
        this.k1.setAnimation(vi9Var);
        vi9 vi9Var3 = this.j1;
        if (!z2) {
            vi9Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (vi9Var3.e0 > 20) {
                vi9Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
            return;
        }
        int i = vi9Var3.e0;
        if (i == 0 || i >= 43) {
            return;
        }
        vi9Var3.L(43);
        this.j1.start();
    }

    public final void g(Runnable runnable) {
        crb crbVar;
        Runnable runnable2;
        jub jubVar;
        xo8 xo8Var = this.F1;
        if (xo8Var == null || (crbVar = this.O1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        crbVar.j |= xo8Var.a();
        crb crbVar2 = this.O1;
        xo8 xo8Var2 = this.F1;
        File file = crbVar2.Z0;
        if (file != null) {
            file.delete();
            crbVar2.Z0 = null;
        }
        n17 savedFilterState = xo8Var2.getSavedFilterState();
        crbVar2.a1 = savedFilterState;
        if (crbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = xo8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = crbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, crbVar2.k0 / 2.0f, crbVar2.l0 / 2.0f);
                    matrix.postRotate(-crbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    crbVar2.n0.preScale(crbVar2.k0 / createBitmap.getWidth(), crbVar2.l0 / createBitmap.getHeight());
                    crbVar2.k0 = createBitmap.getWidth();
                    crbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = crbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        crbVar2.Z0.delete();
                    }
                    String k = crb.k(crbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    crbVar2.Z0 = crb.w(crbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(crbVar2.Z0));
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new fp7((Object) crbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            crb crbVar3 = this.O1;
            if (crbVar3.K || (jubVar = this.b1) == null) {
                return;
            }
            jubVar.set(crbVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new vq(this, (byte) 3));
    }

    public final void h() {
        if (this.O1 == null || this.H1 == null) {
            return;
        }
        hub hubVar = this.l0;
        if (hubVar.getMeasuredWidth() <= 0 || hubVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.O1.Q != 0) {
            matrix.postRotate(-r2, hubVar.getMeasuredWidth() / 2.0f, hubVar.getMeasuredHeight() / 2.0f);
            if ((this.O1.Q / 90) % 2 == 1) {
                matrix.postScale(hubVar.getMeasuredWidth() / hubVar.getMeasuredHeight(), hubVar.getMeasuredHeight() / hubVar.getMeasuredWidth(), hubVar.getMeasuredWidth() / 2.0f, hubVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / hubVar.getMeasuredWidth()) * this.O1.k0, (1.0f / hubVar.getMeasuredHeight()) * this.O1.l0);
        matrix.postConcat(this.O1.n0);
        matrix.postScale(hubVar.getMeasuredWidth() / this.O1.i0, hubVar.getMeasuredHeight() / this.O1.j0);
        this.H1.setTransform(matrix);
        this.H1.invalidate();
    }

    public final void h0(zz zzVar, boolean z) {
        if (this.E2) {
            return;
        }
        bub bubVar = new bub(zzVar.b(), this.c, null, this.b, new aub(this, (byte) 0));
        bubVar.R1 = A();
        bubVar.setOnDismissListener(new mz1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        bubVar.show();
    }

    public final void i() {
        ql8 ql8Var;
        if (this.N) {
            hub hubVar = this.l0;
            float left = hubVar.getLeft();
            float top = hubVar.getTop();
            float measuredWidth = hubVar.getMeasuredWidth();
            float measuredHeight = hubVar.getMeasuredHeight();
            RectF rectF = this.h0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            mub mubVar = this.r;
            rectF.offset(mubVar.getX(), mubVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            cn.Z1(f, rectF2, rectF, rectF3);
            hubVar.setAlpha(this.M);
            hubVar.setTranslationX((rectF3.left - hubVar.getLeft()) - mubVar.getX());
            hubVar.setTranslationY((rectF3.top - hubVar.getTop()) - mubVar.getY());
            pub pubVar = this.J;
            if (pubVar != null && (ql8Var = pubVar.f) != null) {
                ql8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            hubVar.setScaleX(rectF3.width() / hubVar.getMeasuredWidth());
            hubVar.setScaleY(rectF3.height() / hubVar.getMeasuredHeight());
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
            l2d l2dVar = this.N0;
            if (z2) {
                l2dVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(k93.h).withEndAction(new gtb(this, z, (byte) 2)).start();
                return;
            }
            l2dVar.clearAnimation();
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
        crb crbVar;
        ImageReceiver photoImage;
        float f;
        if (this.z1 == null || (crbVar = this.O1) == null) {
            return;
        }
        crbVar.f();
        this.O1.j |= this.z1.l0();
        crb crbVar2 = this.O1;
        ArrayList arrayList = crbVar2.T0;
        if (arrayList == null) {
            crbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        ytb ytbVar = this.z1;
        crb crbVar3 = this.O1;
        ytbVar.k0(crbVar3.T0, false, false, false, false, crbVar3);
        crb crbVar4 = this.O1;
        if (!crbVar4.K) {
            crbVar4.S0 = Utilities.k(this.z1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.z1.getMasks();
        this.O1.U0 = masks != null ? new ArrayList(masks) : null;
        crb crbVar5 = this.O1;
        boolean z = crbVar5.K;
        boolean D = crbVar5.D();
        this.O1.T0 = new ArrayList();
        ytb ytbVar2 = this.z1;
        crb crbVar6 = this.O1;
        Bitmap k0 = ytbVar2.k0(crbVar6.T0, true, false, false, !z, crbVar6);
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
        crb crbVar7 = this.O1;
        crbVar7.P0 = null;
        crbVar7.R0 = null;
        crbVar7.Q0 = null;
        int i = this.c;
        mk4.I(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        crb crbVar8 = this.O1;
        crbVar7.P0 = mk4.M(sz5.W(k0, compressFormat, crbVar8.i0, crbVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        crb crbVar9 = this.O1;
        if (crbVar9.u) {
            File file4 = crbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                crbVar9 = this.O1;
                crbVar9.Y0 = null;
            }
            long j = crbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = crbVar9.x0;
                if (drawable == null) {
                    drawable = s29.d(null, i, j, this.g2);
                }
                if (drawable != null) {
                    this.O1.Y0 = crb.w(i, "webp");
                    crb crbVar10 = this.O1;
                    Bitmap createBitmap = Bitmap.createBitmap(crbVar10.i0, crbVar10.j0, Bitmap.Config.ARGB_8888);
                    crb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.Y0));
                        } catch (Exception e2) {
                            rk4.g(e2, true);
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
        crb crbVar11 = this.O1;
        if (crbVar11.u) {
            File file5 = crbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    rk4.g(e3, true);
                }
                crbVar11 = this.O1;
                crbVar11.X0 = null;
            }
            if (crbVar11.u && crbVar11.K) {
                int i2 = crbVar11.k0;
                int i3 = crbVar11.l0;
                ah7 j0 = this.z1.j0();
                if (j0 != null) {
                    ug7 ug7Var = j0.w0;
                    if (ug7Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((ug7Var.getChildAt(0) instanceof dg2) && (photoImage = ((dg2) ug7Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                    RectF rectF = cn.P;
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
                                        this.O1.X0 = crb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.X0));
                                    } catch (Exception e4) {
                                        rk4.g(e4, true);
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
            ytb ytbVar3 = this.z1;
            ArrayList arrayList2 = new ArrayList();
            crb crbVar12 = this.O1;
            int i8 = crbVar12.i0;
            Bitmap k02 = ytbVar3.k0(arrayList2, false, true, false, false, crbVar12);
            crb crbVar13 = this.O1;
            mk4.I(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            crb crbVar14 = this.O1;
            crbVar13.R0 = mk4.M(sz5.W(k02, compressFormat2, crbVar14.i0, crbVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.z1.s0.getPainting().E) {
            Bitmap blurBitmap = this.z1.getBlurBitmap();
            crb crbVar15 = this.O1;
            mk4.I(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            crb crbVar16 = this.O1;
            crbVar15.Q0 = mk4.M(sz5.W(blurBitmap, compressFormat3, crbVar16.i0, crbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        lqd lqdVar = this.Z0;
        if (lqdVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                cn.r(runnable);
            }
            otb otbVar = new otb(this, (byte) 0);
            this.i2 = otbVar;
            cn.h3(otbVar, 2000L);
            return;
        }
        if (lqdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            lqdVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                lqdVar.setVisibility(0);
            }
            this.j2.playTogether(ObjectAnimator.ofFloat(lqdVar, (Property<lqd, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.j2.addListener(new kta((byte) 4, this, z));
            this.j2.start();
            if (z) {
                otb otbVar2 = new otb(this, (byte) 1);
                this.i2 = otbVar2;
                cn.h3(otbVar2, 2000L);
            }
        }
    }

    public final void k() {
        crb crbVar;
        if (this.z1 == null || (crbVar = this.O1) == null || !crbVar.u) {
            return;
        }
        File file = crbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                rk4.g(e, true);
            }
            crbVar = this.O1;
            crbVar.W0 = null;
        }
        crbVar.W0 = crb.w(this.c, "webp");
        ytb ytbVar = this.z1;
        crb crbVar2 = this.O1;
        Bitmap k0 = ytbVar.k0(crbVar2.T0, false, false, true, this.S1 != 1, crbVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
            try {
                this.O1.W0.delete();
            } catch (Exception e3) {
                rk4.g(e3, true);
            }
            this.O1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        ysb ysbVar = this.u0;
        if (ysbVar != null) {
            ysbVar.dismiss();
            this.u0 = null;
        }
        ysb ysbVar2 = new ysb(this.b, 86400, this.a);
        ysbVar2.L0();
        ysbVar2.N0(this.C0);
        TLRPC.InputPeer inputPeer = this.B0;
        if (inputPeer == null) {
            inputPeer = this.R != 0 ? cq7.w1(this.c).n1(this.R) : new TLRPC.TL_inputPeerSelf();
        }
        ysbVar2.M0(inputPeer);
        ysbVar2.y1 = this.Q;
        ysbVar2.N1 = new ftb(this, (byte) 19);
        ysbVar2.A0(false);
        ysbVar2.J0(1);
        ysbVar2.H0(false);
        ysbVar2.P1 = new ftb(this, (byte) 20);
        ysbVar2.M1 = new ktb(this, (byte) 12);
        this.u0 = ysbVar2;
        ysbVar2.show();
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
        fub fubVar;
        float f2;
        int i2;
        gub gubVar;
        int i3;
        float f3;
        crb crbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        oo8 oo8Var;
        mo8 mo8Var;
        ImageView imageView2;
        int i6;
        crb crbVar2;
        ytb ytbVar;
        ytb ytbVar2;
        int i7 = this.k0;
        if (i7 == i && !z) {
            return;
        }
        kub kubVar = this.g1;
        if (i != -1 && kubVar != null && kubVar.R1) {
            return;
        }
        this.k0 = i;
        AnimatorSet animatorSet = this.v2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.v2 = null;
        }
        q4b q4bVar = this.t0;
        acc accVar = this.d1;
        ax3 ax3Var = this.i1;
        jt4 jt4Var = this.r0;
        cb1 cb1Var = this.n1;
        yi9 yi9Var = this.k1;
        if (i7 != i) {
            if (i == -1) {
                jt4Var.setVisibility(0);
                kubVar.setVisibility(0);
                ytb ytbVar3 = this.z1;
                if (ytbVar3 != null) {
                    ytbVar3.w0(null);
                }
                ax3Var.setVisibility(0);
                crb crbVar3 = this.O1;
                if (crbVar3 == null || !crbVar3.u) {
                    ImageView imageView3 = this.m1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                q4bVar.setVisibility(0);
                if (this.S1 == 1) {
                    yi9Var.setVisibility(0);
                    cb1Var.setVisibility(0);
                } else {
                    crb crbVar4 = this.O1;
                    if (crbVar4 != null && !TextUtils.isEmpty(crbVar4.y)) {
                        yi9Var.setVisibility(8);
                        cb1Var.setVisibility(0);
                    }
                }
                accVar.setVisibility(0);
            }
            if (i == 0 && (ytbVar2 = this.z1) != null) {
                ytbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (ytbVar = this.z1) != null) {
                ytbVar.H0.setLayerType(2, null);
            }
            ytb ytbVar4 = this.z1;
            if (ytbVar4 != null) {
                ytbVar4.u1.b(i != 0);
            }
            kubVar.P.b(i != -1);
            u51.e();
            if (this.F1 != null && i7 == 1) {
                g(null);
            }
            vo8 vo8Var = this.G1;
            if (vo8Var != null) {
                vo8Var.setAllowTouch(false);
            }
            this.o1.f(true);
            tub tubVar = this.n;
            jub jubVar = this.b1;
            Activity activity = this.b;
            if (i == 3) {
                if (this.v1 == null) {
                    fub fubVar2 = new fub(this, activity, jubVar);
                    this.v1 = fubVar2;
                    tubVar.addView(fubVar2.d);
                    tubVar.addView(this.v1);
                }
                this.v1.setVisibility(0);
                crb crbVar5 = this.O1;
                if (crbVar5 != null) {
                    this.v1.setEntry(crbVar5);
                }
            } else if (i7 == 3) {
                jubVar.a();
                fub fubVar3 = this.v1;
                if (fubVar3 != null) {
                    fubVar3.a.setCropEditorDrawing(fubVar3);
                    fubVar3.H = true;
                }
            }
            if (i == 4) {
                if (this.w1 == null) {
                    gub gubVar2 = new gub(this, activity, jubVar);
                    this.w1 = gubVar2;
                    tubVar.addView(gubVar2.e);
                    tubVar.addView(this.w1);
                }
                this.w1.setVisibility(0);
            } else if (i7 == 4) {
                jubVar.a();
                gub gubVar3 = this.w1;
                if (gubVar3 != null) {
                    gubVar3.I = true;
                }
            }
        }
        this.f1.b((i == -1 || i == 2) && this.M > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        xo8 xo8Var = this.F1;
        boolean z4 = xo8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            xo8 xo8Var2 = this.F1;
            this.z2 = xo8Var2;
            FrameLayout toolsView = xo8Var2 != null ? xo8Var2.getToolsView() : null;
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
            if (i7 == 1 && xo8Var != null) {
                this.z2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(xo8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, cn.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.F1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.z2 = this.z1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(jt4Var, (Property<jt4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.z1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -cn.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property2, cn.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -cn.M(32.0f), f));
                } else if (i7 == 0 && this.z1 != null) {
                    this.z2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(jt4Var, (Property<jt4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.z1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -cn.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property4, cn.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -cn.M(32.0f)));
                }
                fubVar = this.v1;
                if (fubVar == null) {
                    t83 t83Var = fubVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(t83Var, (Property<t83, Float>) property5, 0.0f, 1.0f));
                        t83 t83Var2 = this.v1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(t83Var2, (Property<t83, Float>) property6, cn.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property6, cn.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.v1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new ltb(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(t83Var, (Property<t83, Float>) property7, 1.0f, 0.0f));
                            t83 t83Var3 = this.v1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(t83Var3, (Property<t83, Float>) property8, f, cn.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property8, f, cn.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.v1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new ltb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                gubVar = this.w1;
                if (gubVar != null) {
                    t83 t83Var4 = gubVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(t83Var4, (Property<t83, Float>) property9, fArr));
                        t83 t83Var5 = this.w1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = cn.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(t83Var5, (Property<t83, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.w1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.w1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = cn.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.w1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new ltb(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(t83Var4, (Property<t83, Float>) property11, fArr6));
                        t83 t83Var6 = this.w1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = cn.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(t83Var6, (Property<t83, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.w1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.w1.r;
                        float M2 = cn.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.w1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new ltb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(yi9Var, (Property<yi9, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(cb1Var, (Property<cb1, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((crbVar = this.O1) == null || TextUtils.isEmpty(crbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(ax3Var, (Property<ax3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.m1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (crbVar2 = this.O1) != null && crbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.j0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(q4bVar, (Property<q4b, Float>) property13, fArr12));
                        hub hubVar = this.l0;
                        if (i == i4) {
                            hubVar.setPivotY(hubVar.getMeasuredHeight() * 0.2f);
                            i5 = cn.M(164.0f);
                        } else if (i == 0) {
                            hubVar.setPivotY(hubVar.getMeasuredHeight() * 0.6f);
                            i5 = cn.M(40.0f);
                        } else if (i == 2) {
                            hubVar.setPivotY(f);
                            i5 = accVar.getContentHeight() + cn.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (hubVar.getHeight() - ((int) hubVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(hubVar, (Property<hub, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(hubVar, (Property<hub, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(hubVar, (Property<hub, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        oo8Var = this.J1;
                        if (oo8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(oo8Var, (Property<oo8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        mo8Var = this.I1;
                        if (mo8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(mo8Var, (Property<mo8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(kubVar, (Property<kub, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        irb irbVar = this.p0;
                        arrayList.add(ObjectAnimator.ofFloat(irbVar, (Property<irb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(irbVar, (Property<irb, Float>) property14, (i != -1 || i == 2) ? f5 : cn.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.c1;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? cn.M(68.0f) : cn.M(64.0f) + (-(cn.M(12.0f) + kubVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.n0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - cn.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(cb1Var, (Property<cb1, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(yi9Var, (Property<yi9, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(ax3Var, (Property<ax3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.m1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.v0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new xtb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (accVar != null) {
                            crb crbVar6 = this.O1;
                            boolean z5 = (crbVar6 == null || !crbVar6.v() || !this.O1.t() || i == 2) ? true : i6;
                            if (accVar.n0 != z5 || !z2) {
                                accVar.n0 = z5;
                                if (!z2) {
                                    accVar.m0.g(z5, true);
                                }
                                accVar.invalidate();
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
                        this.v2.setInterpolator(k93.h);
                        this.v2.addListener(new gz0(this, i7, i, (byte) 3));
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
                arrayList.add(ObjectAnimator.ofFloat(yi9Var, (Property<yi9, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(cb1Var, (Property<cb1, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((crbVar = this.O1) == null || TextUtils.isEmpty(crbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(ax3Var, (Property<ax3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.m1;
                if (imageView != null) {
                }
                byte b2 = this.j0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(q4bVar, (Property<q4b, Float>) property13, fArr122));
                hub hubVar2 = this.l0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(hubVar2, (Property<hub, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(hubVar2, (Property<hub, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                oo8Var = this.J1;
                if (oo8Var != null) {
                }
                mo8Var = this.I1;
                if (mo8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(kubVar, (Property<kub, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                irb irbVar2 = this.p0;
                arrayList.add(ObjectAnimator.ofFloat(irbVar2, (Property<irb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(irbVar2, (Property<irb, Float>) property142, (i != -1 || i == 2) ? f5 : cn.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.c1;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? cn.M(68.0f) : cn.M(64.0f) + (-(cn.M(12.0f) + kubVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.n0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - cn.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(cb1Var, (Property<cb1, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(yi9Var, (Property<yi9, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(ax3Var, (Property<ax3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.m1;
                if (imageView2 != null) {
                }
                if (this.v0.c()) {
                }
                if (accVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        fubVar = this.v1;
        if (fubVar == null) {
        }
        gubVar = this.w1;
        if (gubVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(yi9Var, (Property<yi9, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(cb1Var, (Property<cb1, Float>) property132, ((i != -1 || i == 2) && (this.S1 == i3 || !((crbVar = this.O1) == null || TextUtils.isEmpty(crbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(ax3Var, (Property<ax3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.m1;
        if (imageView != null) {
        }
        byte b22 = this.j0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(q4bVar, (Property<q4b, Float>) property132, fArr1222));
        hub hubVar22 = this.l0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(hubVar22, (Property<hub, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(hubVar22, (Property<hub, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        oo8Var = this.J1;
        if (oo8Var != null) {
        }
        mo8Var = this.I1;
        if (mo8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(kubVar, (Property<kub, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        irb irbVar22 = this.p0;
        arrayList.add(ObjectAnimator.ofFloat(irbVar22, (Property<irb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(irbVar22, (Property<irb, Float>) property1422, (i != -1 || i == 2) ? f5 : cn.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.c1;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? cn.M(68.0f) : cn.M(64.0f) + (-(cn.M(12.0f) + kubVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.n0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - cn.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(cb1Var, (Property<cb1, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(yi9Var, (Property<yi9, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(ax3Var, (Property<ax3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.m1;
        if (imageView2 != null) {
        }
        if (this.v0.c()) {
        }
        if (accVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.O != 0.0f || this.M < 1.0f || this.G2;
        if (z == this.F2) {
            return;
        }
        gf6 gf6Var = this.H;
        if (gf6Var != null) {
            gf6Var.b(!z);
        }
        this.F2 = z;
    }

    public final void m0(boolean z) {
        ztb ztbVar;
        byte b = this.j0;
        tp2 tp2Var = this.M0;
        boolean z2 = false;
        i0(b == 0 && this.S1 == 1 && !tp2Var.e && !H(), z);
        iub iubVar = this.E0;
        boolean i = iubVar.i();
        up2 up2Var = this.K0;
        up2Var.setSelected(i);
        c0(this.r0, tp2Var == null || !tp2Var.e, z);
        c0(this.I0, (this.e2 || this.S1 == -1 || this.j0 != 0 || this.c2 == null || tp2Var.e || H()) ? false : true, z);
        c0(this.J0, (this.e2 || this.S1 == -1 || this.j0 != 0 || (ztbVar = this.F0) == null || !ztbVar.a || tp2Var.e || iubVar.i()) ? false : true, z);
        c0(up2Var, (this.e2 || this.S1 == -1 || this.j0 != 0 || tp2Var.e) ? false : true, z);
        c0(this.L0, tp2Var.e, z);
        this.S0.e(z, iubVar.i() ? iubVar.getFilledProgress() : 0.0f);
        boolean z3 = tp2Var.e;
        ss5 ss5Var = this.r1;
        if (z3) {
            ss5Var.y();
        } else {
            ss5Var.f(true);
        }
        f(this.e2, z);
        cn.T3(this.W0, this.S1 == -1 && this.j0 == 0, true);
        if (this.S1 == -1 && this.j0 == 0) {
            z2 = true;
        }
        cn.T3(this.V0, z2, true);
    }

    public final void n() {
        if (this.x2 < 0) {
            this.x2 = cq7.g1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add(CallAudioDevice.NAME_AUTO);
            this.y2.add("on");
            float f = cq7.g1().getFloat("frontflash_warmth", 0.9f);
            lt4 lt4Var = this.s;
            lt4Var.o = f;
            lt4Var.n = lt4.f(f);
            lt4Var.g();
            lt4Var.p = cq7.g1().getFloat("frontflash_intensity", 1.0f);
            lt4Var.i();
        }
    }

    public final void n0() {
        ddc ddcVar = this.L0;
        ddcVar.setTranslationX(-0.0f);
        float alpha = (ddcVar.getAlpha() * cn.M(46.0f)) + 0.0f;
        edc edcVar = this.J0;
        edcVar.setTranslationX(-alpha);
        float alpha2 = (edcVar.getAlpha() * cn.M(46.0f)) + alpha;
        up2 up2Var = this.K0;
        up2Var.setTranslationX(-alpha2);
        float alpha3 = (up2Var.getAlpha() * cn.M(46.0f)) + alpha2;
        ddc ddcVar2 = this.I0;
        ddcVar2.setTranslationX(-alpha3);
        float alpha4 = (ddcVar2.getAlpha() * cn.M(46.0f)) + alpha3;
        jt4 jt4Var = this.r0;
        jt4Var.setTranslationX(0.0f);
        hy hyVar = this.M0.a;
        hyVar.setPadding((int) ((jt4Var.getAlpha() * cn.M(46.0f)) + 0.0f + cn.M(8.0f)), 0, (int) (alpha4 + cn.M(8.0f)), 0);
        hyVar.invalidate();
    }

    public final void o() {
        ztb ztbVar = this.F0;
        if (ztbVar == null || ztbVar.getTextureView() == null) {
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
                f += cn.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.g2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        vi9 vi9Var = this.l1;
        if (vi9Var != null) {
            int[] iArr = vi9Var.e;
            crb crbVar = this.O1;
            int i = 0;
            if (!z) {
                int i2 = (crbVar == null || !crbVar.y0) ? 0 : iArr[0] - 1;
                vi9Var.J(i2, false, true);
                this.l1.L(i2);
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (crbVar != null && crbVar.y0) {
                i = iArr[0];
            }
            vi9Var.L(i);
            vi9 vi9Var2 = this.l1;
            if (vi9Var2 != null) {
                vi9Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            ysb ysbVar = this.u0;
            if (ysbVar != null) {
                ysbVar.dismiss();
                this.u0 = null;
            }
            crb crbVar = this.O1;
            long j = 0;
            byte b = 0;
            if (crbVar != null && !crbVar.h) {
                if ((this.w && crbVar.g) || crbVar.b != 0) {
                    crbVar.j = false;
                }
                crbVar.i(false);
            }
            this.O1 = null;
            zwc zwcVar = this.V;
            jub jubVar = this.b1;
            if (zwcVar == null || jubVar == null) {
                if (jubVar != null && !z) {
                    jubVar.set(null);
                }
                e(0.0f, z, new dtb(this, (byte) 7));
                boolean z2 = this.N;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.f1.b(false, true);
                }
                v35.a().c(this.D2);
                int i = this.c;
                v28.f(i).n(this, v28.H5);
                v28.f(i).n(this, v28.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            a1d a1dVar = jubVar.H;
            if (a1dVar != null) {
                a1dVar.f0();
                jubVar.H.l0();
                jubVar.H = null;
            }
            a1d a1dVar2 = jubVar.y;
            if (a1dVar2 != null) {
                j = a1dVar2.S();
                jubVar.y.f0();
                jubVar.y.l0();
                jubVar.y = null;
            }
            a1d a1dVar3 = jubVar.e;
            if (a1dVar3 != null) {
                j = a1dVar3.S();
                jubVar.e.f0();
                jubVar.e.l0();
                jubVar.e = null;
            }
            zwcVar.a(Long.valueOf(j), new gtb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        dtb dtbVar = new dtb(this, (byte) 3);
        ytb ytbVar = this.z1;
        crb crbVar = this.O1;
        if (ytbVar == null || crbVar == null) {
            dtbVar.run();
            return;
        }
        crbVar.f();
        boolean l0 = ytbVar.l0();
        boolean z = ytbVar.s0.getPainting().E;
        Utilities.g.b(new ona(this, ytbVar, crbVar.i0, crbVar.j0, crbVar, z, l0, dtbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.F0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.F0 = new ztb(this, activity, cq7.g1().getBoolean("stories_camera", false));
        nm9 nm9Var = this.S0;
        if (nm9Var != null) {
            nm9Var.k0 = 0.0f;
            nm9Var.l0.f(true, 0.0f);
        }
        this.F0.recordHevc = !this.E0.i();
        this.F0.setThumbDrawable(z());
        this.F0.initTexture();
        this.F0.setDelegate(new ktb(this, b));
        c0(this.J0, this.F0.a && this.j0 == 0, true);
        this.K0.setTranslationX(this.F0.a ? 0.0f : cn.M(46.0f));
        this.E0.setCameraView(this.F0);
        if (cq7.g1().getInt("storyhint2", 0) < 1) {
            this.a1.y();
            cq7.g1().edit().putInt("storyhint2", cq7.g1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!uy3.g0(this.F0.getContext()) || !cq7.g1().getBoolean("dualcam", uy3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && cq7.g1().getInt("storydualhint", 0) < 2) {
            this.p1.y();
        }
        jf1 jf1Var = this.G0;
        if (jf1Var == null) {
            jf1Var = new jf1(activity, new ftb(this, (byte) 4));
            this.G0 = jf1Var;
        }
        jf1Var.a(this.F0);
        hba hbaVar = this.H0;
        if (hbaVar != null) {
            iub iubVar = this.E0;
            Object blurRenderNode = iubVar.getBlurRenderNode();
            hbaVar.J = iubVar;
            hbaVar.K = blurRenderNode;
            hbaVar.invalidate();
        }
    }

    public final boolean q0() {
        ztb ztbVar;
        if ((!this.T1 && !this.U1) || (ztbVar = this.F0) == null || !ztbVar.isFrontface()) {
            return false;
        }
        int i = this.x2;
        return i == 2 || (i == 1 && this.g2);
    }

    public final void r() {
        crb crbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 != null || (crbVar = this.O1) == null) {
            return;
        }
        boolean z = crbVar.K;
        byte b = 1;
        jub jubVar = this.b1;
        if (z) {
            bitmap = null;
        } else {
            if (crbVar.Z0 == null) {
                q = jubVar.getPhotoBitmap();
            } else {
                ktb ktbVar = new ktb(this, (byte) 4);
                Point point = cn.q;
                q = crb.q(ktbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.O1.K) {
            xyc textureView = jubVar.getTextureView();
            int orientation = jubVar.getOrientation();
            crb crbVar2 = this.O1;
            xo8 xo8Var = new xo8(this.b, textureView, bitmap, null, orientation, crbVar2 != null ? crbVar2.a1 : null, null, 0, false, false, this.v0, this.a);
            this.F1 = xo8Var;
            this.r.addView(xo8Var);
            vo8 vo8Var = this.G1;
            if (vo8Var != null) {
                vo8Var.setFilterView(this.F1);
            }
            TextureView myTextureView = this.F1.getMyTextureView();
            this.H1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            jubVar.o(this.H1, this.F1);
            TextureView textureView2 = this.H1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.H1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            mo8 blurControl = this.F1.getBlurControl();
            this.I1 = blurControl;
            hub hubVar = this.l0;
            if (blurControl != null) {
                hubVar.addView(blurControl);
            }
            oo8 curveControl = this.F1.getCurveControl();
            this.J1 = curveControl;
            if (curveControl != null) {
                hubVar.addView(curveControl);
            }
            V();
            this.F1.getDoneTextView().setOnClickListener(new etb(this, b));
            this.F1.getCancelTextView().setOnClickListener(new etb(this, (byte) 2));
            this.F1.getToolsView().setVisibility(8);
            this.F1.getToolsView().setAlpha(0.0f);
            this.F1.getToolsView().setTranslationY(cn.M(186.0f));
            this.F1.m0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        n35 n35Var = this.Q0;
        iub iubVar = this.E0;
        if (n35Var != null) {
            boolean z2 = iubVar != null && iubVar.i();
            n35 n35Var2 = this.Q0;
            if (z2 == n35Var2.T) {
                return;
            } else {
                n35Var = n35Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (n35Var != null) {
            v();
        }
        n35 n35Var3 = new n35(this, this.c, this.b, this.a, this.q2, z, !z, iubVar != null && iubVar.i());
        this.Q0 = n35Var3;
        n35Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(iubVar.i());
        this.Q0.setMaxCount(Math.min(10, pp2.b() - iubVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new dtb(this, (byte) 17));
        byte b = 2;
        this.Q0.setOnSelectListener(new gt2(this, z, b));
        this.Q0.setOnSelectMultipleListener(new uu6(this, b));
        ai6 ai6Var = this.p2;
        if (ai6Var != null) {
            u52 u52Var = this.Q0.e;
            u52Var.B = ai6Var;
            u52Var.k0();
        }
        this.n.addView(this.Q0, eff.e(-1, -1, v28.D1));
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
        crb crbVar;
        jub jubVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        fr9 renderView;
        hub hubVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.z1 != null) {
            return;
        }
        jub jubVar2 = this.b1;
        Pair<Integer, Integer> paintSize = jubVar2.getPaintSize();
        crb crbVar2 = this.O1;
        Bitmap decodeFile = (crbVar2 == null || !(crbVar2.c || crbVar2.g || this.L1 != null) || (file2 = crbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        crb crbVar3 = this.O1;
        boolean z6 = false;
        if (crbVar3 == null || (!(crbVar3.c || crbVar3.g || this.L1 != null) || (file = crbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                hub hubVar2 = this.l0;
                int measuredWidth = hubVar2.getMeasuredWidth();
                int measuredHeight = hubVar2.getMeasuredHeight();
                crbVar = this.O1;
                if (crbVar != null || crbVar.M) {
                    jubVar = jubVar2;
                    z2 = false;
                } else {
                    jubVar = jubVar2;
                    z2 = true;
                }
                File file3 = crbVar != null ? null : crbVar.L;
                if (crbVar == null && crbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (crbVar != null || crbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = jubVar.getOrientation();
                crb crbVar4 = this.O1;
                ArrayList arrayList = crbVar4 != null ? crbVar4.T0 : null;
                d17 d17Var = new d17();
                g30 g30Var = this.w0;
                jub jubVar3 = this.b1;
                Activity activity = this.b;
                boolean z7 = z4;
                ytb ytbVar = new ytb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, crbVar4, measuredWidth, measuredHeight, d17Var, this.v0, this.a, g30Var, jubVar3);
                this.z1 = ytbVar;
                crb crbVar5 = this.O1;
                ytbVar.setHasAudio(crbVar5 == null && crbVar5.y != null);
                this.z1.setBlurManager(this.v0);
                this.r.addView(this.z1);
                renderView = this.z1.getRenderView();
                this.A1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    hubVar = hubVar2;
                    hubVar.addView(this.A1);
                } else {
                    hubVar = hubVar2;
                }
                renderInputView = this.z1.getRenderInputView();
                this.B1 = renderInputView;
                if (renderInputView != null) {
                    hubVar.addView(renderInputView);
                }
                textDimView = this.z1.getTextDimView();
                this.C1 = textDimView;
                if (textDimView != null) {
                    hubVar.addView(textDimView);
                }
                entitiesView = this.z1.getEntitiesView();
                this.D1 = entitiesView;
                if (entitiesView != null) {
                    hubVar.addView(entitiesView);
                }
                selectionEntitiesView = this.z1.getSelectionEntitiesView();
                this.E1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    hubVar.addView(selectionEntitiesView);
                }
                V();
                this.z1.setOnDoneButtonClickedListener(new dtb(this, (byte) 13));
                this.z1.setOnCancelButtonClickedListener(new dtb(this, (byte) 14));
                ytb ytbVar2 = this.z1;
                ytbVar2.v0.setVisibility(0);
                ytbVar2.s0.setVisibility(0);
                ytbVar2.t0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        hub hubVar22 = this.l0;
        int measuredWidth2 = hubVar22.getMeasuredWidth();
        int measuredHeight2 = hubVar22.getMeasuredHeight();
        crbVar = this.O1;
        if (crbVar != null) {
        }
        jubVar = jubVar2;
        z2 = false;
        if (crbVar != null) {
        }
        if (crbVar == null) {
        }
        z3 = false;
        if (crbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = jubVar.getOrientation();
        crb crbVar42 = this.O1;
        ArrayList arrayList2 = crbVar42 != null ? crbVar42.T0 : null;
        d17 d17Var2 = new d17();
        g30 g30Var2 = this.w0;
        jub jubVar32 = this.b1;
        Activity activity2 = this.b;
        boolean z72 = z4;
        ytb ytbVar3 = new ytb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, crbVar42, measuredWidth2, measuredHeight2, d17Var2, this.v0, this.a, g30Var2, jubVar32);
        this.z1 = ytbVar3;
        crb crbVar52 = this.O1;
        ytbVar3.setHasAudio(crbVar52 == null && crbVar52.y != null);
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
        this.z1.setOnDoneButtonClickedListener(new dtb(this, (byte) 13));
        this.z1.setOnCancelButtonClickedListener(new dtb(this, (byte) 14));
        ytb ytbVar22 = this.z1;
        ytbVar22.v0.setVisibility(0);
        ytbVar22.s0.setVisibility(0);
        ytbVar22.t0.setVisibility(0);
    }

    public final void u(boolean z) {
        jf1 jf1Var = this.G0;
        if (jf1Var != null) {
            jf1Var.f = null;
            Utilities.e.a((ff9) jf1Var.h);
            this.G0 = null;
            iub iubVar = this.E0;
            if (iubVar != null) {
                iubVar.c.b(null);
            }
        }
        hba hbaVar = this.H0;
        if (hbaVar != null) {
            hbaVar.J = null;
            hbaVar.K = null;
            hbaVar.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new dtb(this, (byte) 9));
                return;
            }
            b0(new dtb(this, (byte) 10));
            this.F0.destroy(true, null);
            cn.F2(this.F0);
            iub iubVar2 = this.E0;
            if (iubVar2 != null) {
                iubVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        n35 n35Var = this.Q0;
        if (n35Var == null) {
            return;
        }
        this.n.removeView(n35Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        h8b h8bVar = this.s2;
        if (h8bVar != null) {
            h8bVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        xo8 xo8Var = this.F1;
        if (xo8Var == null) {
            return;
        }
        xo8Var.b();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        hub hubVar = this.l0;
        if (textureView != null) {
            hubVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        mo8 mo8Var = this.I1;
        if (mo8Var != null) {
            hubVar.removeView(mo8Var);
            this.I1 = null;
        }
        oo8 oo8Var = this.J1;
        if (oo8Var != null) {
            hubVar.removeView(oo8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        ytb ytbVar = this.z1;
        if (ytbVar != null) {
            ytbVar.v0.removeAllViews();
            ytb ytbVar2 = this.z1;
            if1 if1Var = ytbVar2.Q1;
            if (if1Var != null) {
                if1Var.b.e();
                jf1 jf1Var = if1Var.c;
                if (jf1Var != null) {
                    jf1Var.e();
                    if1Var.c = null;
                }
            }
            ytbVar2.s0.h();
            ytbVar2.v0.setVisibility(8);
            ytbVar2.u0.setVisibility(8);
            ytbVar2.i0.postRunnable(new sy6((byte) 11));
            nc8 nc8Var = ytbVar2.U1;
            if (nc8Var != null) {
                nc8Var.dismiss();
            }
            kr2 kr2Var = ytbVar2.z1;
            if (kr2Var != null) {
                kr2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            fr9 fr9Var = this.A1;
            hub hubVar = this.l0;
            if (fr9Var != null) {
                hubVar.removeView(fr9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                hubVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                hubVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                hubVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                hubVar.removeView(view4);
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
