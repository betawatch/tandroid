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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class svb implements f38 {
    public static svb K2;
    public String A0;
    public fs9 A1;
    public boolean A2;
    public TLRPC.InputPeer B0;
    public View B1;
    public bub B2;
    public utb C0;
    public View C1;
    public n53 C2;
    public rp2 D0;
    public View D1;
    public final nub D2;
    public final hvb E0;
    public View E1;
    public boolean E2;
    public yub F0;
    public wp8 F1;
    public boolean F2;
    public lf1 G0;
    public final up8 G1;
    public boolean G2;
    public final jf6 H;
    public final hca H0;
    public TextureView H1;
    public dvb H2;
    public ValueAnimator I;
    public final nec I0;
    public mp8 I1;
    public float I2;
    public ovb J;
    public final oec J0;
    public op8 J1;
    public ValueAnimator J2;
    public float K;
    public final wp2 K0;
    public File K1;
    public final RectF L;
    public final nec L0;
    public ArrayList L1;
    public float M;
    public final vp2 M0;
    public ArrayList M1;
    public boolean N;
    public final w3d N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public bsb O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public p35 Q0;
    public long Q1;
    public long R;
    public sx3 R0;
    public boolean R1;
    public boolean S;
    public final nn9 S0;
    public int S1;
    public final rp T;
    public final f81 T0;
    public boolean T1;
    public Runnable U;
    public final pub U0;
    public boolean U1;
    public hyc V;
    public final lt4 V0;
    public boolean V1;
    public int W;
    public final lt4 W0;
    public boolean W1;
    public int X;
    public final ss5 X0;
    public float X1;
    public int Y;
    public final ss5 Y0;
    public int Y1;
    public boolean Z;
    public final urd Z0;
    public boolean Z1;
    public final cb3 a;
    public boolean a0;
    public final ws5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final ivb b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final kdc d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final n3d e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final n39 f1;
    public boolean f2;
    public final RectF g0;
    public final jvb g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final oub h1;
    public boolean h2;
    private final Path i0;
    public final cx3 i1;
    public Runnable i2;
    public byte j0;
    public vj9 j1;
    public AnimatorSet j2;
    public int k0;
    public final yj9 k1;
    public rpb k2;
    public final gvb l0;
    public vj9 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final rvb n;
    public final LinearLayout n0;
    public final eb1 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final ws5 o1;
    public boolean o2;
    public final gsb p0;
    public final ws5 p1;
    public ci6 p2;
    public final FrameLayout q0;
    public final ws5 q1;
    public q17 q2;
    public final lvb r;
    public final lt4 r0;
    public final ws5 r1;
    public ValueAnimator r2;
    public final nt4 s;
    public final uka s0;
    public final o39 s1;
    public g9b s2;
    public final p5b t0;
    public final qqc t1;
    public Boolean t2;
    public wtb u0;
    public bf1 u1;
    public eub u2;
    public final to0 v0;
    public evb v1;
    public AnimatorSet v2;
    public boolean w;
    public final g30 w0;
    public fvb w1;
    public boolean w2;
    public long x;
    public final x79 x0;
    public final kdc x1;
    public int x2;
    public kvb y;
    public boolean y0;
    public final f81 y1;
    public ArrayList y2;
    public long z0;
    public xub z1;
    public pvb z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [nub] */
    public svb(Activity activity, int i) {
        cb3 cb3Var = new cb3();
        this.a = cb3Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new rp((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new utb();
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
        sub subVar = new sub(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new w35() { // from class: nub
            @Override // w35
            public final void a(t35 t35Var, int[] iArr) {
                nn9 nn9Var = svb.this.S0;
                if (nn9Var != null) {
                    nn9Var.h();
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
        rvb rvbVar = new rvb(this, activity);
        this.n = rvbVar;
        byte b = 7;
        iub iubVar = new iub(this, b);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(rvbVar, iubVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        nt4 nt4Var = new nt4(activity, windowManager, this.n, layoutParams);
        this.s = nt4Var;
        nt4Var.a(new bvb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        rvb rvbVar2 = this.n;
        lvb lvbVar = new lvb(this, activity);
        this.r = lvbVar;
        rvbVar2.addView(lvbVar);
        lvb lvbVar2 = this.r;
        gvb gvbVar = new gvb(this, activity);
        this.l0 = gvbVar;
        lvbVar2.addView(gvbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new to0(this.l0);
        this.w0 = new g30();
        lvb lvbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        lvbVar3.addView(frameLayout);
        lvb lvbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        lvbVar4.addView(frameLayout2);
        lvb lvbVar5 = this.r;
        gsb gsbVar = new gsb((byte) 1, activity, this);
        this.p0 = gsbVar;
        lvbVar5.addView(gsbVar);
        byte b2 = 8;
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        lvb lvbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        lvbVar6.addView(frameLayout3);
        w51.a(this.n, new f10((byte) 15));
        hvb hvbVar = new hvb(this, activity, this.v0, this.r, cb3Var);
        this.E0 = hvbVar;
        rvb rvbVar3 = this.n;
        Objects.requireNonNull(rvbVar3);
        hvbVar.setCancelGestures(new adb((Object) rvbVar3, (byte) 29));
        this.E0.setResetState(new bub(this, (byte) 22));
        this.l0.addView(this.E0, mgf.e(-1, -1, j38.D1));
        this.E0.setOnClickListener(new cub(this, (byte) 14));
        gvb gvbVar2 = this.l0;
        boolean z = this.N;
        gvbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        gvb gvbVar3 = this.l0;
        float M = cn.M(12.0f);
        tk tkVar = d5d.a;
        gvbVar3.setOutlineProvider(new b5d(0, M));
        this.l0.setClipToOutline(true);
        bub bubVar = new bub(this, (byte) 23);
        up8 up8Var = new up8(activity);
        up8Var.a = new TextPaint(1);
        up8Var.b = new TextPaint(1);
        m93 m93Var = m93.h;
        up8Var.s = new io(up8Var, 0L, 350L, m93Var);
        up8Var.M = new x28(up8Var, (byte) 28);
        up8Var.y = bubVar;
        this.G1 = up8Var;
        ivb ivbVar = new ivb(this, activity, this.v0, this.w0);
        this.b1 = ivbVar;
        ivbVar.setCollageView(this.E0);
        ivb ivbVar2 = this.b1;
        byte b3 = 24;
        ivbVar2.w = new bub(this, b3);
        ivbVar2.setOnTapListener(new bub(this, (byte) 25));
        this.b1.setVisibility(8);
        ivb ivbVar3 = this.b1;
        ivbVar3.R = new bub(this, (byte) 26);
        this.l0.addView(ivbVar3, mgf.e(-1, -1, j38.D1));
        this.l0.addView(this.G1, mgf.e(-1, -1, j38.D1));
        rvb rvbVar4 = this.n;
        jvb jvbVar = new jvb(this, activity, rvbVar4, rvbVar4, this.r, cb3Var, this.v0);
        this.g1 = jvbVar;
        jvbVar.setAccount(i);
        this.g1.setUiBlurBitmap(new vga((byte) 26));
        w51.a(this.p0, new k00(this, b3));
        this.g1.setOnHeightUpdate(new dub(this, (byte) 14));
        byte b4 = 5;
        this.g1.setOnPeriodUpdate(new dub(this, b4));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new dub(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new dub(this, b));
        x79 x79Var = new x79((byte) 13, activity, this);
        this.x0 = x79Var;
        this.r.addView(x79Var);
        kdc kdcVar = new kdc(activity, this.r, this.l0, cb3Var, this.v0);
        this.d1 = kdcVar;
        kdcVar.setOnTimelineClick(new bub(this, (byte) 18));
        this.d1.setOnHeightChange(new bub(this, (byte) 19));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, mgf.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d1.setTimeHintContainer(this.c1);
        n3d n3dVar = new n3d(activity);
        this.e1 = n3dVar;
        n3dVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, mgf.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, mgf.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, mgf.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        kdc kdcVar2 = new kdc(activity, this.r, this.l0, cb3Var, this.v0);
        this.x1 = kdcVar2;
        kdcVar2.b1 = true;
        kdcVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, mgf.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        oub oubVar = new oub(this, activity, cb3Var, this.v0);
        this.h1 = oubVar;
        oubVar.setVisibility(8);
        this.p0.addView(this.h1, mgf.e(-1, -2, 85));
        lt4 lt4Var = new lt4(activity);
        this.r0 = lt4Var;
        lt4Var.setContentDescription(xo6.M0(2131754874, null));
        lt4 lt4Var2 = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        lt4Var2.setScaleType(scaleType);
        this.r0.setImageResource(R.drawable.msg_photo_back);
        lt4 lt4Var3 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lt4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(l8c.d0(553648127, 1, -1));
        this.r0.setOnClickListener(new cub(this, (byte) 3));
        this.m0.addView(this.r0, mgf.e(56, 56, 51));
        this.s.a(this.r0);
        uka ukaVar = new uka(activity, i);
        this.s0 = ukaVar;
        ukaVar.a(false, false);
        this.s0.setOnClickListener(new s69(this, activity, (byte) 29));
        this.m0.addView(this.s0, mgf.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        p5b p5bVar = new p5b(activity);
        this.t0 = p5bVar;
        p5bVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(cn.o());
        this.t0.l(xo6.M0(2131745914, null), false);
        this.t0.getPaint().setShadowLayer(cn.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(cn.M(144.0f));
        this.m0.addView(this.t0, mgf.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, mgf.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        dub dubVar = new dub(this, b2);
        rvb rvbVar5 = this.n;
        cx3 cx3Var = new cx3(activity);
        cx3Var.x = true;
        cx3Var.y = true;
        cx3Var.h = dubVar;
        cx3Var.a = i;
        cx3Var.b = rvbVar5;
        cx3Var.setScaleType(scaleType);
        cx3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        cx3Var.setBackground(l8c.d0(553648127, 1, -1));
        cx3Var.setVisibility(8);
        cx3Var.setAlpha(0.0f);
        cx3Var.setOnClickListener(new xk3(cx3Var, (byte) 6));
        cx3Var.f = new tm2(cn.M(18.0f), cn.M(2.0f), -1);
        cx3Var.d();
        this.i1 = cx3Var;
        ws5 ws5Var = new ws5(activity, 1);
        ws5Var.p(1.0f, -71.0f);
        ws5Var.d = 2000L;
        ws5Var.b0 = false;
        ws5Var.L.r(true, false);
        this.o1 = ws5Var;
        ws5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.m0.addView(this.o1, mgf.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        yj9 yj9Var = new yj9(activity);
        this.k1 = yj9Var;
        yj9Var.setScaleType(scaleType);
        yj9 yj9Var2 = this.k1;
        bsb bsbVar = this.O1;
        yj9Var2.setImageResource((bsbVar == null || !bsbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(l8c.d0(553648127, 1, -1));
        this.k1.setOnClickListener(new cub(this, (byte) 4));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        eb1 eb1Var = new eb1(activity);
        this.n1 = eb1Var;
        eb1Var.setBackground(l8c.d0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new cub(this, b4));
        this.n0.addView(this.n1, mgf.r(46, 56, 53));
        this.n0.addView(this.k1, mgf.r(46, 56, 53));
        this.n0.addView(this.i1, mgf.e(46, 56, 53));
        nec necVar = new nec(activity);
        this.I0 = necVar;
        necVar.setBackground(l8c.d0(553648127, 1, -1));
        this.I0.setOnClickListener(new cub(this, (byte) 6));
        this.I0.setOnLongClickListener(new av(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, mgf.e(56, 56, 53));
        oec oecVar = new oec(activity);
        this.J0 = oecVar;
        oecVar.setContentDescription(xo6.M0(2131754882, null));
        this.J0.setOnClickListener(new cub(this, (byte) 7));
        boolean g0 = wy3.g0(activity);
        this.J0.setVisibility(g0 ? 0 : 8);
        this.J0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, mgf.e(56, 56, 53));
        wp2 wp2Var = new wp2(activity);
        this.K0 = wp2Var;
        wp2Var.setContentDescription(xo6.M0(2131754891, null));
        this.K0.setBackground(l8c.d0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (rp2) rp2.a().get(6);
        }
        this.K0.setOnClickListener(new cub(this, b2));
        this.K0.a(new sp2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, mgf.e(56, 56, 53));
        nec necVar2 = new nec(activity);
        this.L0 = necVar2;
        necVar2.setContentDescription(xo6.M0(2131754890, null));
        this.L0.setBackground(l8c.d0(553648127, 1, -1));
        this.L0.a(new sp2(new rp2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        byte b5 = 9;
        this.L0.setOnClickListener(new cub(this, b5));
        this.s.a(this.L0);
        this.m0.addView(this.L0, mgf.e(56, 56, 53));
        vp2 vp2Var = new vp2(activity, this.s);
        this.M0 = vp2Var;
        vp2Var.a.B0(6);
        this.M0.setSelected((rp2) null);
        this.M0.setOnLayoutClick(new dub(this, b5));
        this.m0.addView(this.M0, mgf.e(-1, 56, 53));
        ws5 ws5Var2 = new ws5(activity, 1);
        ws5Var2.p(1.0f, -20.0f);
        ws5Var2.d = 5000L;
        ws5Var2.j(true);
        ws5Var2.v(xo6.M0(2131744163, null));
        ws5Var2.u0 = new ccb((byte) 5);
        this.p1 = ws5Var2;
        ws5Var2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.m0.addView(this.p1, mgf.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ws5 ws5Var3 = new ws5(activity, 2);
        ws5Var3.p(0.0f, 28.0f);
        ws5Var3.d = 5000L;
        ws5Var3.r(true);
        this.q1 = ws5Var3;
        this.m0.addView(ws5Var3, mgf.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ws5 ws5Var4 = new ws5(activity, 1);
        ws5Var4.p(1.0f, -20.0f);
        ws5Var4.d = 5000L;
        ws5Var4.v(xo6.M0(2131744151, null));
        this.r1 = ws5Var4;
        ws5Var4.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.m0.addView(this.r1, mgf.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        w3d w3dVar = new w3d(activity);
        Paint paint = new Paint(1);
        w3dVar.a = paint;
        Paint paint2 = new Paint(1);
        w3dVar.b = paint2;
        w3dVar.e = new io(w3dVar, 0L, 250L, m93Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        jp jpVar = new jp(false, true, true);
        w3dVar.c = jpVar;
        jpVar.n(0.3f, 250L, m93Var);
        jpVar.w(cn.M(13.0f));
        jpVar.u(-1);
        jpVar.x(cn.o());
        jpVar.setCallback(w3dVar);
        jpVar.b = 1;
        w3dVar.a(0L, false);
        this.N0 = w3dVar;
        i0(false, false);
        this.m0.addView(this.N0, mgf.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        nn9 nn9Var = new nn9(activity);
        this.S0 = nn9Var;
        nn9Var.setDelegate(subVar);
        nn9 nn9Var2 = this.S0;
        boolean z2 = this.S1 == 1;
        nn9Var2.r0 = -1.0f;
        nn9Var2.s0 = z2;
        nn9Var2.invalidate();
        this.o0.addView(this.S0, mgf.e(-1, 100, 87));
        this.s.a(this.S0);
        this.S0.e(true, this.E0.i() ? this.E0.getFilledProgress() : 0.0f);
        f81 f81Var = new f81(cb3Var, activity, true);
        this.T0 = f81Var;
        f81Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(xo6.M0(2131748424, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, mgf.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new cub(this, (byte) 10));
        ws5 ws5Var5 = new ws5(activity, 3);
        ws5Var5.r(true);
        ws5Var5.v(xo6.M0(2131744161, null));
        ws5Var5.h = cn.M(320.0f);
        ws5Var5.d = 5000L;
        ws5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = ws5Var5;
        this.o0.addView(ws5Var5, mgf.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        urd urdVar = new urd(activity);
        this.Z0 = urdVar;
        urdVar.Q = false;
        urdVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, mgf.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new iub(this, (byte) 8));
        urd urdVar2 = this.Z0;
        this.X1 = 0.0f;
        urdVar2.b(false, 0.0f);
        hca hcaVar = new hca(activity, i, new bub(this, (byte) 21));
        this.H0 = hcaVar;
        hcaVar.c = new dub(this, (byte) 10);
        this.o0.addView(hcaVar, mgf.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        pub pubVar = new pub(this, activity);
        this.U0 = pubVar;
        pubVar.setOnSwitchModeListener(new dub(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new dub(this, (byte) 12));
        this.q0.addView(this.U0, mgf.e(-1, 48, 55));
        this.s.a(this.U0);
        lt4 lt4Var4 = new lt4(activity);
        this.V0 = lt4Var4;
        lt4Var4.setContentDescription(xo6.M0(2131754747, null));
        this.V0.setImageResource(R.drawable.stream_flip);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(l8c.d0(553648127, 1, -1));
        this.q0.addView(this.V0, mgf.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new cub(this, (byte) 11));
        lt4 lt4Var5 = new lt4(activity);
        this.W0 = lt4Var5;
        lt4Var5.setContentDescription(xo6.M0(2131748426, null));
        this.W0.setImageResource(R.drawable.stream_settings);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(l8c.d0(553648127, 1, -1));
        this.q0.addView(this.W0, mgf.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new cub(this, (byte) 12));
        ss5 ss5Var = new ss5(activity);
        this.X0 = ss5Var;
        this.q0.addView(ss5Var, mgf.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        ss5 ss5Var2 = new ss5(activity);
        this.Y0 = ss5Var2;
        ss5Var2.a.t(xo6.M0(2131744150, null), false, true);
        ss5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, mgf.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        f81 f81Var2 = new f81(cb3Var, activity, true);
        f81Var2.setRoundRadius(24);
        this.y1 = f81Var2;
        f81Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(xo6.M0(2131744136, null), false, true);
        this.y1.setOnClickListener(new cub(this, (byte) 13));
        this.q0.addView(this.y1, mgf.d(-1, 48.0f, j38.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        n39 n39Var = new n39(activity);
        n39Var.b = new ArrayList();
        n39Var.e = true;
        n39Var.h = true;
        View view = new View(activity);
        n39Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        n39Var.addView(view, mgf.e(-1, -1, j38.D1));
        n39Var.a(0, R.drawable.media_draw, xo6.M0(2131754809, null));
        n39Var.a(2, R.drawable.msg_photo_sticker, xo6.M0(2131754751, null));
        n39Var.a(1, R.drawable.msg_photo_text2, xo6.M0(2131754802, null));
        n39Var.a(3, R.drawable.media_crop, xo6.M0(2131751622, null));
        n39Var.a(4, R.drawable.msg_photo_settings, xo6.M0(2131754806, null));
        String M0 = xo6.M0(2131745193, null);
        n39Var.d = M0;
        n39Var.e = true;
        m39 m39Var = new m39(n39Var, activity, M0, true);
        n39Var.c = m39Var;
        m39Var.setContentDescription(xo6.M0(2131745193, null));
        n39Var.addView(n39Var.c, mgf.c(-2.0f, -2));
        n39Var.e();
        this.f1 = n39Var;
        n39Var.setVisibility(8);
        this.f1.setOnClickListener(new dub(this, (byte) 13));
        this.q0.addView(this.f1, mgf.e(-1, 52, 23));
        qqc qqcVar = new qqc(activity);
        this.t1 = qqcVar;
        qqcVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, mgf.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        o39 o39Var = new o39(activity, i, cb3Var);
        this.s1 = o39Var;
        this.l0.addView(o39Var, mgf.e(-1, -1, j38.D1));
        m0(false);
    }

    public static svb D(Activity activity, int i) {
        svb svbVar = K2;
        if (svbVar != null && (svbVar.b != activity || svbVar.c != i)) {
            svbVar.p(false);
            svbVar = null;
            K2 = null;
        }
        if (svbVar != null) {
            return svbVar;
        }
        svb svbVar2 = new svb(activity, i);
        K2 = svbVar2;
        return svbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = y50.e(context, R.drawable.story_camera);
        int M = cn.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new cvb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        svb svbVar = K2;
        if (svbVar != null) {
            svbVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        bsb bsbVar = this.O1;
        if (bsbVar != null) {
            return bsbVar.r();
        }
        return 1;
    }

    public final String B() {
        yub yubVar = this.F0;
        if (yubVar == null || yubVar.getCameraSession() == null) {
            return null;
        }
        if (!this.F0.isFrontface() || this.F0.getCameraSession().hasFlashModes()) {
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.y2.get(this.x2);
    }

    public final sx3 C() {
        if (this.R0 == null) {
            sx3 sx3Var = new sx3(this.b);
            this.R0 = sx3Var;
            this.o0.addView(sx3Var, mgf.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        yub yubVar = this.F0;
        if (yubVar == null || yubVar.getCameraSession() == null) {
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
            vj9 vj9Var = new vj9(R.raw.sun_outline, cn.M(28.0f), cn.M(28.0f), true, null);
            this.l1 = vj9Var;
            vj9Var.h = true;
            bsb bsbVar = this.O1;
            byte b = 0;
            if (bsbVar == null || !bsbVar.y0) {
                vj9Var.L(0);
                this.l1.I(0);
            } else {
                vj9Var.I(35);
                this.l1.L(36);
            }
            this.l1.d0 = true;
            int u0 = l8c.u0(l8c.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(l8c.d0(553648127, 1, -1));
            this.m1.setOnClickListener(new cub(this, b));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, mgf.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        xub xubVar = this.z1;
        if (xubVar == null) {
            return;
        }
        this.z2 = null;
        xubVar.getTopLayout().setAlpha(0.0f);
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
        p35 p35Var;
        if (this.a0 || (p35Var = this.Q0) == null) {
            return false;
        }
        return p35Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) cn.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + cn.m)));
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
        bsb bsbVar;
        bsb bsbVar2;
        f81 f81Var;
        p5b p5bVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        bsb bsbVar3;
        bsb bsbVar4;
        bsb bsbVar5;
        bsb bsbVar6;
        yub yubVar;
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
        n39 n39Var = this.f1;
        if (n39Var != null) {
            n39Var.b(i == 1, z);
        }
        vp2 vp2Var = this.M0;
        i0(i == 0 && this.S1 == 1 && !vp2Var.e && !H(), z);
        if (i != 1) {
            this.e1.a(z);
        }
        c0(this.r0, !vp2Var.e, z);
        c0(this.I0, (this.e2 || i != 0 || vp2Var.e || this.c2 == null || H()) ? false : true, z);
        boolean z2 = this.e2;
        hvb hvbVar = this.E0;
        c0(this.J0, (z2 || i != 0 || (yubVar = this.F0) == null || !yubVar.a || vp2Var.e || hvbVar.i()) ? false : true, true);
        c0(this.K0, (this.e2 || i != 0 || vp2Var.e) ? false : true, z);
        m0(z);
        cx3 cx3Var = this.i1;
        eb1 eb1Var = this.n1;
        yj9 yj9Var = this.k1;
        kdc kdcVar = this.x1;
        kdc kdcVar2 = this.d1;
        f81 f81Var2 = this.y1;
        p5b p5bVar2 = this.t0;
        jvb jvbVar = this.g1;
        ss5 ss5Var = this.Y0;
        ss5 ss5Var2 = this.X0;
        hca hcaVar = this.H0;
        ivb ivbVar = this.b1;
        gsb gsbVar = this.p0;
        pub pubVar = this.U0;
        nn9 nn9Var = this.S0;
        if (!z) {
            yub yubVar2 = this.F0;
            if (yubVar2 != null) {
                yubVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            ivbVar.setAlpha(((i != 1 || hvbVar.i()) && i != 2) ? 0.0f : 1.0f);
            hvbVar.setAlpha((i == 0 || (i == 1 && hvbVar.i())) ? 1.0f : 0.0f);
            nn9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            nn9Var.setTranslationY(i == 0 ? 0.0f : cn.M(16.0f));
            hcaVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            pubVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            pubVar.setTranslationY((i != 0 || H()) ? cn.M(16.0f) : 0.0f);
            ss5Var2.setAlpha((i == 0 && this.e2 && !H()) ? 1.0f : 0.0f);
            ss5Var.setAlpha((i == 0 && !this.e2 && H()) ? 0.6f : 0.0f);
            gsbVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            gsbVar.setTranslationY((i == 1 || i == 2) ? 0.0f : cn.M(12.0f));
            jvbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            yj9Var.setAlpha((i == 1 && this.S1 == 1) ? 1.0f : 0.0f);
            eb1Var.setAlpha((i != 1 || (this.S1 != 1 && ((bsbVar2 = this.O1) == null || TextUtils.isEmpty(bsbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            cx3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.m1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (bsbVar = this.O1) != null && bsbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            kdcVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            kdcVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            p5bVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            f81Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.m2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        yub yubVar3 = this.F0;
        if (yubVar3 != null) {
            f81Var = f81Var2;
            p5bVar = p5bVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(yubVar3, (Property<yub, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            f81Var = f81Var2;
            p5bVar = p5bVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || hvbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(ivbVar, (Property<ivb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && hvbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(hvbVar, (Property<hvb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(nn9Var, (Property<nn9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : cn.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(nn9Var, (Property<nn9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(hcaVar, (Property<hca, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(pubVar, (Property<pub, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(pubVar, (Property<pub, Float>) property2, (i != 0 || H()) ? cn.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ss5Var2, (Property<ss5, Float>) property, (i == 0 && this.e2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ss5Var, (Property<ss5, Float>) property, (i == 0 && !this.e2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(gsbVar, (Property<gsb, Float>) property, ((i == 1 && ((bsbVar6 = this.O1) == null || bsbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((bsbVar5 = this.O1) == null || bsbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = cn.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(gsbVar, (Property<gsb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(jvbVar, (Property<jvb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(p5bVar, (Property<p5b, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(f81Var, (Property<f81, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(kdcVar2, (Property<kdc, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(kdcVar, (Property<kdc, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(eb1Var, (Property<eb1, Float>) property, (i == 1 || (this.S1 != 1 && ((bsbVar4 = this.O1) == null || TextUtils.isEmpty(bsbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(cx3Var, (Property<cx3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.m1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (bsbVar3 = this.O1) != null && bsbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<urd, Float>) property, 0.0f));
                this.m2.playTogether(arrayList);
                this.m2.addListener(new tub(this, b, i));
                this.m2.setDuration(460L);
                this.m2.setInterpolator(m93.h);
                this.m2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(gsbVar, (Property<gsb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(jvbVar, (Property<jvb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(p5bVar, (Property<p5b, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(f81Var, (Property<f81, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(kdcVar2, (Property<kdc, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(kdcVar, (Property<kdc, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(eb1Var, (Property<eb1, Float>) property, (i == 1 || (this.S1 != 1 && ((bsbVar4 = this.O1) == null || TextUtils.isEmpty(bsbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(cx3Var, (Property<cx3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.m1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<urd, Float>) property, 0.0f));
        this.m2.playTogether(arrayList);
        this.m2.addListener(new tub(this, b, i));
        this.m2.setDuration(460L);
        this.m2.setInterpolator(m93.h);
        this.m2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.W1 || this.O1 == null) {
            return;
        }
        rpb rpbVar = this.k2;
        if (rpbVar != null) {
            cn.r(rpbVar);
        }
        this.l2 = true;
        this.W1 = true;
        this.k2 = new rpb(this, runnable, (byte) 22);
        ivb ivbVar = this.b1;
        ivbVar.setAlpha(0.0f);
        ivbVar.setVisibility(0);
        ivbVar.n(this.O1, this.k2, j);
        ivbVar.q(this.O1, false);
        cn.h3(this.k2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        bsb bsbVar;
        bsb bsbVar2;
        bsb bsbVar3;
        xub xubVar;
        bsb bsbVar4;
        xub xubVar2;
        xub xubVar3;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            jvb jvbVar = this.g1;
            if (jvbVar != null && jvbVar.R1) {
                jvbVar.Q1 = false;
                jvbVar.z(false, false);
                return false;
            }
            if (this.U1) {
                nn9 nn9Var = this.S0;
                if (nn9Var.v0) {
                    nn9Var.v0 = false;
                    nn9Var.z0 = SystemClock.elapsedRealtime();
                    nn9Var.y0 = true;
                    ((sub) nn9Var.a).e(false);
                    nn9Var.N.c(false);
                    nn9Var.O.c(false);
                    nn9Var.P.c(false);
                    nn9Var.invalidate();
                    return false;
                }
            } else if (!this.T1 && !jvbVar.p()) {
                oub oubVar = this.h1;
                if (oubVar.Q) {
                    oubVar.d(false, true);
                    return false;
                }
                p35 p35Var = this.Q0;
                if (p35Var != null) {
                    t7 t7Var = p35Var.K;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.q2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (p35Var.w.c()) {
                        cn.x1(searchField);
                        return false;
                    }
                    p35Var.y.G(t7Var.T(true));
                    return false;
                }
                if (this.k0 != 0 || (xubVar3 = this.z1) == null || !xubVar3.r0()) {
                    if (this.k0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.j0;
                    hvb hvbVar = this.E0;
                    if (b == 0) {
                        ArrayList arrayList = hvbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((aq2) obj).n != null) {
                                hvbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.j0 == 1 && (((bsbVar2 = this.O1) == null || (!bsbVar2.n && !bsbVar2.u)) && !this.y0)) {
                        if (bsbVar2 != null && bsbVar2.g && ((xubVar2 = this.z1) == null || !xubVar2.l0())) {
                            bsb bsbVar5 = this.O1;
                            if (!bsbVar5.j) {
                            }
                        }
                        xub xubVar4 = this.z1;
                        if (xubVar4 == null || !xubVar4.r0()) {
                            if (this.z0 == 0 && (((this.P1 && !hvbVar.i() && (((xubVar = this.z1) == null || !xubVar.l0()) && ((bsbVar4 = this.O1) == null || bsbVar4.Z0 == null))) || !this.f1.h) && (((bsbVar3 = this.O1) == null || !bsbVar3.g || (!bsbVar3.n && !bsbVar3.u)) && !this.y0 && (bsbVar3 == null || !bsbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.z0 != 0) {
                                p(true);
                                return false;
                            }
                            cb3 cb3Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cb3Var, this.b);
                            String M0 = xo6.M0(2131751328, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            efVar.X = xo6.M0(2131746840, null);
                            bsb bsbVar6 = this.O1;
                            if (bsbVar6 != null && !bsbVar6.g && !bsbVar6.o) {
                                alertDialog$Builder.h(xo6.M0(bsbVar6.c ? 2131744100 : 2131743932, null), new iub(this, (byte) 9));
                            }
                            bsb bsbVar7 = this.O1;
                            alertDialog$Builder.j(xo6.M0((bsbVar7 == null || !bsbVar7.c || bsbVar7.g) ? 2131751329 : 2131744133, null), new iub(this, (byte) 10));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            efVar.show();
                            View d = efVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = l8c.k7;
                                n9c.X((TextView) d, i2, cb3Var);
                                l4a W = l8c.W(or2.p(l8c.u0(i2, cb3Var), 51), 6, 6);
                                j9c g = n9c.g(i2, 51);
                                d.setBackground(W);
                                n9c.j(d, W, null, g, cb3Var);
                            }
                        }
                    }
                    if (this.j0 != 2 || (bsbVar = this.O1) == null || bsbVar.b0) {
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
        nn9 nn9Var = this.S0;
        if (i == 0) {
            u(false);
            nn9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        jvb jvbVar = this.g1;
        gsb gsbVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            gsbVar.setVisibility(i2 == 1 ? 0 : 8);
            jvbVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        n3d n3dVar = this.e1;
        ivb ivbVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            gsbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.k1.setVisibility(8);
            this.n1.setVisibility(8);
            this.i1.setVisibility(8);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ivbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.d1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.t0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            qqc qqcVar = this.t1;
            qqcVar.setAlpha(0.0f);
            qqcVar.setVisibility(8);
            n3dVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        up8 up8Var = this.G1;
        if (i2 == 1) {
            bsb bsbVar = this.O1;
            if (bsbVar == null || !bsbVar.n) {
                t();
                G();
            }
            if (up8Var != null) {
                up8Var.setAllowTouch(false);
            }
            ivbVar.x(2, false);
            ivbVar.x(3, false);
            ivbVar.x(4, false);
            ivbVar.x(5, false);
            ivbVar.x(7, false);
            bsb bsbVar2 = this.O1;
            j = 0;
            n3dVar.setVisibility((bsbVar2 == null || bsbVar2.h0 < 30000) ? 8 : 0);
            gsbVar.setAlpha(1.0f);
            gsbVar.setTranslationY(0.0f);
            bsb bsbVar3 = this.O1;
            jvbVar.setVisibility((bsbVar3 == null || bsbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            sx3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            kg3 kg3Var = C.h;
            if (kg3Var != null) {
                cn.r(kg3Var);
            }
            kg3 kg3Var2 = new kg3((Object) C, (byte) 21);
            C.h = kg3Var2;
            cn.h3(kg3Var2, 3500L);
            nn9Var.h();
        }
        this.Z1 = false;
        if (up8Var != null) {
            up8Var.setAllowTouch(i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1));
        }
        if (jvbVar != null) {
            jvbVar.h0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            x57.e0(i4).E(0);
            x57.e0(i4).Z0(false, true, false, 0);
            x57.e0(i4).Z0(false, true, false, 2);
            upb R1 = pq7.v1(i4).R1();
            if (R1.Q == j) {
                R1.R();
            }
            pq7.v1(i4).R1().T();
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
        hvb hvbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        bsb bsbVar;
        boolean z;
        String str2;
        kdc kdcVar;
        oub oubVar;
        g76 g76Var;
        boolean z2;
        up8 up8Var;
        ws5 ws5Var;
        xub xubVar;
        ws5 ws5Var2;
        bsb bsbVar2;
        long j;
        bsb bsbVar3;
        File file;
        edc edcVar;
        yj9 yj9Var;
        CharSequence charSequence2;
        boolean z3;
        bsb bsbVar4;
        zz n;
        bsb bsbVar5;
        j0d textureView;
        bsb bsbVar6;
        hvb hvbVar2 = this.E0;
        if (i2 == 0) {
            a0(false);
            nn9 nn9Var = this.S0;
            nn9Var.setVisibility(0);
            if (nn9Var != null) {
                nn9Var.g(false);
            }
            this.U0.setVisibility(0);
            urd urdVar = this.Z0;
            urdVar.setVisibility(0);
            urdVar.setAlpha(0.0f);
            this.N0.a(0L, true);
            bsb bsbVar7 = this.O1;
            if (bsbVar7 != null) {
                bsbVar7.i(false);
                this.O1 = null;
            }
            if (hvbVar2 != null) {
                hvbVar2.b();
                nn9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new bub(this, (byte) 11));
            sx3 sx3Var = this.R0;
            if (sx3Var != null) {
                sx3Var.setVisibility(8);
            }
            this.a1.f(true);
            ws5 ws5Var3 = this.p1;
            if (ws5Var3 != null) {
                ws5Var3.f(true);
            }
        }
        kdc kdcVar2 = this.d1;
        gsb gsbVar = this.p0;
        yj9 yj9Var2 = this.k1;
        n39 n39Var = this.f1;
        ivb ivbVar = this.b1;
        jvb jvbVar = this.g1;
        p5b p5bVar = this.t0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            bsb bsbVar8 = i2 == 1 ? this.O1 : null;
            cx3 cx3Var = this.i1;
            cx3Var.setEntry(bsbVar8);
            int i5 = this.S1;
            hvbVar = hvbVar2;
            eb1 eb1Var = this.n1;
            if (i5 == 1) {
                yj9Var2.setVisibility(0);
                bsb bsbVar9 = this.O1;
                f0(bsbVar9 != null && bsbVar9.Y, false);
                eb1Var.setVisibility(0);
                ivbVar.x(-9982, false);
                ((mw8) eb1Var.c).a(ivbVar.j(), false);
                p5bVar.setRightPadding(cn.M(144.0f));
                r8 = 0;
            } else {
                bsb bsbVar10 = this.O1;
                if (bsbVar10 == null || TextUtils.isEmpty(bsbVar10.y)) {
                    r8 = 0;
                    p5bVar.setRightPadding(cn.M(48.0f));
                } else {
                    yj9Var2.setVisibility(8);
                    r8 = 0;
                    eb1Var.setVisibility(0);
                    ((mw8) eb1Var.c).a(true, false);
                    p5bVar.setRightPadding(cn.M(48.0f));
                }
            }
            cx3Var.setVisibility(r8);
            bsb bsbVar11 = this.O1;
            if (bsbVar11 == null || !bsbVar11.u) {
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            n39Var.setVisibility(r8);
            ivbVar.setVisibility(r8);
            bsb bsbVar12 = this.O1;
            jvbVar.setVisibility(((bsbVar12 == null || bsbVar12.J0 == 0) && this.z0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.c1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            bsb bsbVar13 = this.O1;
            layoutParams.bottomMargin = cn.M(((bsbVar13 == null || bsbVar13.J0 == 0) && this.z0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            gsbVar.setVisibility(0);
            gsbVar.clearFocus();
            bsb bsbVar14 = this.O1;
            jvbVar.A(bsbVar14 == null ? 86400 : bsbVar14.I0, false);
            jvbVar.setPeriodVisible(!pq7.v1(i4).R3() && ((bsbVar = this.O1) == null || !bsbVar.g));
            bsb bsbVar15 = this.O1;
            jvbVar.setHasRoundVideo((bsbVar15 == null || bsbVar15.o0 == null) ? false : true);
            if (jvbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                bsb bsbVar16 = this.O1;
                if (bsbVar16 == null || !bsbVar16.n) {
                    i3 = i4;
                    charSequence = "";
                    jvbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = bsbVar16.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = uwc.r(pq7.v1(i4).a2(Long.valueOf(peer.user_id)));
                        bsb bsbVar17 = this.O1;
                        append = new SpannableStringBuilder(fi7.v6()).append((CharSequence) " ").append((CharSequence) r);
                        bsbVar17.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat N0 = pq7.v1(i4).N0(Long.valueOf(-km3.n(peer)));
                        CharSequence charSequence3 = N0 == null ? charSequence : N0.title;
                        bsb bsbVar18 = this.O1;
                        append = new SpannableStringBuilder(fi7.v6()).append((CharSequence) " ").append(charSequence3);
                        bsbVar18.p = append;
                    }
                    String str3 = this.O1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(xo6.M0(2131744185, null));
                        i3 = i4;
                        spannableString.setSpan(new ah7((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    jvbVar.v(append, str);
                }
            }
            bsb bsbVar19 = this.O1;
            boolean z4 = (bsbVar19 != null && bsbVar19.v() && this.O1.t()) ? false : true;
            boolean z5 = kdcVar2.n0;
            kdcVar2.n0 = z4;
            kdcVar2.m0.g(z4, true);
            kdcVar2.invalidate();
        } else {
            hvbVar = hvbVar2;
            i3 = i4;
            charSequence = "";
        }
        f81 f81Var = this.y1;
        kdc kdcVar3 = this.x1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            p5bVar.setVisibility(0);
            kdcVar3.setVisibility(0);
            bsb bsbVar20 = this.O1;
            if (bsbVar20 == null || !bsbVar20.b0) {
                str2 = null;
            } else {
                str2 = null;
                p5bVar.l(xo6.M0(2131745916, null), false);
            }
            gsbVar.setVisibility(0);
            f81Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            p5bVar.l(xo6.M0(2131745916, str2), z);
        }
        oub oubVar2 = this.h1;
        if (i2 == 1) {
            this.R1 = z;
            bsb bsbVar21 = this.O1;
            boolean z6 = (bsbVar21 == null || bsbVar21.J0 == 0) ? false : true;
            boolean z7 = bsbVar21 != null && bsbVar21.g;
            String M0 = xo6.M0(z7 ? 2131751277 : z6 ? 2131743250 : 2131747816, null);
            boolean z8 = !z6;
            boolean z9 = z7;
            if (TextUtils.equals(M0, n39Var.d) && z8 == n39Var.e) {
                yj9Var = yj9Var2;
            } else {
                n39Var.removeView(n39Var.c);
                yj9Var = yj9Var2;
                Context context = n39Var.getContext();
                n39Var.d = M0;
                n39Var.e = z8;
                m39 m39Var = new m39(n39Var, context, M0, z8);
                n39Var.c = m39Var;
                m39Var.setContentDescription(M0);
                n39Var.addView(n39Var.c, mgf.c(-2.0f, -2));
                n39Var.e();
            }
            kdcVar3.setVisibility(8);
            f81Var.setVisibility(8);
            if (!this.l2) {
                bsb bsbVar22 = this.O1;
                if (bsbVar22 == null || !bsbVar22.u) {
                    ivbVar.set(bsbVar22);
                } else {
                    ivbVar.l(bsbVar22);
                }
            }
            this.l2 = false;
            jvbVar.f.getEditText().setOnPremiumMenuLockClickListener(pq7.v1(i3).q5() ? null : new bub(this, (byte) 12));
            oubVar2.setVisibility(this.L1 == null ? 8 : 0);
            ArrayList arrayList = this.L1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.N1;
                ArrayList arrayList3 = this.M1;
                oubVar2.d(false, false);
                oubVar2.c = arrayList;
                oubVar2.d = arrayList2;
                oubVar2.e = arrayList3;
                oubVar2.x = new z4c(Integer.toString(arrayList.size()), 20.0f, cn.r1("fonts/num.otf"));
                oubVar2.O = new z4c(xo6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                oubVar2.b.j3.O(false);
                oubVar2.setSelected(this.L1.indexOf(this.O1));
            }
            kdcVar2.setMaxCount((z6 || z9 || this.L1 != null || ((bsbVar6 = this.O1) != null && (bsbVar6.v() || !this.O1.K))) ? 1 : 3);
            if (i != 2) {
                bsb bsbVar23 = this.O1;
                if (bsbVar23 == null || !(bsbVar23.c || bsbVar23.g || this.y0)) {
                    jvbVar.c0 = true;
                    charSequence2 = charSequence;
                    jvbVar.f.setText(charSequence2);
                    bsb bsbVar24 = this.O1;
                    n39Var.d(4, bsbVar24 != null || ((!bsbVar24.u || bsbVar24.K) && !bsbVar24.v()));
                    boolean z10 = g41.a;
                    n39Var.d(3, false);
                    if (!this.R1 && !jvbVar.o()) {
                        upb R1 = pq7.v1(i3).R1();
                        int A = A();
                        n = R1.n();
                        if (n != null || !n.a(R1.a, A) || ((bsbVar5 = this.O1) != null && (bsbVar5.g || bsbVar5.J0 != 0))) {
                            z3 = true;
                            n39Var.setShareEnabled(z3);
                            bsb bsbVar25 = this.O1;
                            yj9Var.setImageResource((bsbVar25 == null && bsbVar25.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            boolean z11 = false;
                            ivbVar.setVisibility(0);
                            kdcVar2.setVisibility(0);
                            p5bVar.setVisibility(0);
                            p5bVar.setTranslationX(0.0f);
                            bsbVar4 = this.O1;
                            if (bsbVar4 != null) {
                                if (bsbVar4.J0 != 0) {
                                    p5bVar.l(charSequence2, false);
                                } else if (bsbVar4.g) {
                                    g76Var = null;
                                    p5bVar.l(xo6.M0(2131745915, null), false);
                                    kdcVar = kdcVar3;
                                    oubVar = oubVar2;
                                } else if (bsbVar4.u) {
                                    p5bVar.l(xo6.M0(2131745913, null), false);
                                } else {
                                    if (bsbVar4.n) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i7 = i3;
                                        af0 af0Var = new af0(32.0f, i7, p5bVar);
                                        p5bVar.setTranslationX(-cn.M(6.0f));
                                        SpannableString spannableString2 = new SpannableString("a");
                                        spannableString2.setSpan(af0Var, 0, 1, 33);
                                        if (this.O1.q instanceof TLRPC.TL_peerUser) {
                                            TLRPC.User a2 = pq7.v1(i7).a2(Long.valueOf(this.O1.q.user_id));
                                            af0Var.e(a2);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) uwc.r(a2));
                                            kdcVar = kdcVar3;
                                            oubVar = oubVar2;
                                        } else {
                                            kdcVar = kdcVar3;
                                            oubVar = oubVar2;
                                            TLRPC.Chat N02 = pq7.v1(i7).N0(Long.valueOf(-km3.n(this.O1.q)));
                                            af0Var.b(N02);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append(N02 != null ? N02.title : charSequence2);
                                        }
                                        p5bVar.l(spannableStringBuilder, false);
                                        z2 = true;
                                        g76Var = null;
                                        if (i == z2) {
                                            g76 g76Var2 = jvbVar.Y0;
                                            if (g76Var2 != null) {
                                                g76Var2.v();
                                                jvbVar.Y0 = g76Var;
                                            }
                                            this.o1.f(z2);
                                            oub oubVar3 = oubVar;
                                            if (oubVar3.Q) {
                                                oubVar3.d(false, z2);
                                            }
                                        }
                                        if (i2 == 2 && (bsbVar2 = this.O1) != null) {
                                            j = bsbVar2.e0;
                                            if (j < 0) {
                                                bsbVar2.e0 = 0L;
                                                j = 0;
                                            }
                                            this.Q1 = j;
                                            long duration = ivbVar.getDuration() >= 100 ? this.O1.h0 : ivbVar.getDuration();
                                            bsbVar3 = this.O1;
                                            if (bsbVar3.h0 <= 0) {
                                                bsbVar3.h0 = duration;
                                            }
                                            file = bsbVar3.Z0;
                                            if (file == null) {
                                                file = bsbVar3.L;
                                            }
                                            String absolutePath = file.getAbsolutePath();
                                            bsb bsbVar26 = this.O1;
                                            this.x1.u(false, absolutePath, bsbVar26.h0, bsbVar26.P);
                                            bsb bsbVar27 = this.O1;
                                            float f = duration;
                                            long j2 = (long) (bsbVar27.Z * f);
                                            long j3 = (long) (bsbVar27.a0 * f);
                                            kdcVar.d1 = j2;
                                            kdcVar.e1 = j3;
                                            edcVar = kdcVar.h;
                                            if (edcVar != null) {
                                                edcVar.a(true);
                                            }
                                            zib zibVar = new zib(this, (byte) 3);
                                            kdcVar.setDelegate(new zp8(zibVar, (byte) 24));
                                            float max = (this.Q1 / Math.max(1L, duration)) * 0.96f;
                                            kdcVar.setVideoLeft(max);
                                            kdcVar.setVideoRight(0.04f + max);
                                            zibVar.a(Boolean.TRUE, Float.valueOf(max));
                                        }
                                        up8Var = this.G1;
                                        if (up8Var != null) {
                                            up8Var.setAllowTouch(false);
                                        }
                                        ws5Var = this.q1;
                                        if (ws5Var != null) {
                                            ws5Var.f(true);
                                        }
                                        w51.e();
                                        if (jvbVar != null) {
                                            ne1 ne1Var = jvbVar.f;
                                            ne1Var.l();
                                            ne1Var.m(true);
                                            jvbVar.h0 = true;
                                        }
                                        if (ivbVar != 0) {
                                            ivbVar.x(8, i2 != 1);
                                        }
                                        xubVar = this.z1;
                                        if (xubVar != null) {
                                            xubVar.setCoverPreview(i2 != 1);
                                        }
                                        ws5Var2 = this.r1;
                                        if (ws5Var2 != null) {
                                            ws5Var2.f(true);
                                        }
                                        hvbVar.setPreview(i2 != 1 && hvbVar.i());
                                    }
                                    z11 = false;
                                }
                                kdcVar = kdcVar3;
                                oubVar = oubVar2;
                                z2 = true;
                                g76Var = null;
                                if (i == z2) {
                                }
                                if (i2 == 2) {
                                    j = bsbVar2.e0;
                                    if (j < 0) {
                                    }
                                    this.Q1 = j;
                                    if (ivbVar.getDuration() >= 100) {
                                    }
                                    bsbVar3 = this.O1;
                                    if (bsbVar3.h0 <= 0) {
                                    }
                                    file = bsbVar3.Z0;
                                    if (file == null) {
                                    }
                                    String absolutePath2 = file.getAbsolutePath();
                                    bsb bsbVar262 = this.O1;
                                    this.x1.u(false, absolutePath2, bsbVar262.h0, bsbVar262.P);
                                    bsb bsbVar272 = this.O1;
                                    float f2 = duration;
                                    long j22 = (long) (bsbVar272.Z * f2);
                                    long j32 = (long) (bsbVar272.a0 * f2);
                                    kdcVar.d1 = j22;
                                    kdcVar.e1 = j32;
                                    edcVar = kdcVar.h;
                                    if (edcVar != null) {
                                    }
                                    zib zibVar2 = new zib(this, (byte) 3);
                                    kdcVar.setDelegate(new zp8(zibVar2, (byte) 24));
                                    float max2 = (this.Q1 / Math.max(1L, duration)) * 0.96f;
                                    kdcVar.setVideoLeft(max2);
                                    kdcVar.setVideoRight(0.04f + max2);
                                    zibVar2.a(Boolean.TRUE, Float.valueOf(max2));
                                }
                                up8Var = this.G1;
                                if (up8Var != null) {
                                }
                                ws5Var = this.q1;
                                if (ws5Var != null) {
                                }
                                w51.e();
                                if (jvbVar != null) {
                                }
                                if (ivbVar != 0) {
                                }
                                xubVar = this.z1;
                                if (xubVar != null) {
                                }
                                ws5Var2 = this.r1;
                                if (ws5Var2 != null) {
                                }
                                hvbVar.setPreview(i2 != 1 && hvbVar.i());
                            }
                            kdcVar = kdcVar3;
                            oubVar = oubVar2;
                            g76Var = null;
                            p5bVar.l(xo6.M0(2131745914, null), z11);
                        }
                    }
                    z3 = false;
                    n39Var.setShareEnabled(z3);
                    bsb bsbVar252 = this.O1;
                    yj9Var.setImageResource((bsbVar252 == null && bsbVar252.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    boolean z112 = false;
                    ivbVar.setVisibility(0);
                    kdcVar2.setVisibility(0);
                    p5bVar.setVisibility(0);
                    p5bVar.setTranslationX(0.0f);
                    bsbVar4 = this.O1;
                    if (bsbVar4 != null) {
                    }
                    kdcVar = kdcVar3;
                    oubVar = oubVar2;
                    g76Var = null;
                    p5bVar.l(xo6.M0(2131745914, null), z112);
                } else {
                    if (bsbVar23.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    bsb bsbVar28 = this.O1;
                    if (bsbVar28.K && bsbVar28.a1 != null && (textureView = ivbVar.getTextureView()) != null) {
                        textureView.setDelegate(new iub(this, (byte) 2));
                    }
                    jvbVar.setText(this.O1.C0);
                }
            }
            charSequence2 = charSequence;
            bsb bsbVar242 = this.O1;
            n39Var.d(4, bsbVar242 != null || ((!bsbVar242.u || bsbVar242.K) && !bsbVar242.v()));
            boolean z102 = g41.a;
            n39Var.d(3, false);
            if (!this.R1) {
                upb R12 = pq7.v1(i3).R1();
                int A2 = A();
                n = R12.n();
                if (n != null) {
                }
                z3 = true;
                n39Var.setShareEnabled(z3);
                bsb bsbVar2522 = this.O1;
                yj9Var.setImageResource((bsbVar2522 == null && bsbVar2522.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                boolean z1122 = false;
                ivbVar.setVisibility(0);
                kdcVar2.setVisibility(0);
                p5bVar.setVisibility(0);
                p5bVar.setTranslationX(0.0f);
                bsbVar4 = this.O1;
                if (bsbVar4 != null) {
                }
                kdcVar = kdcVar3;
                oubVar = oubVar2;
                g76Var = null;
                p5bVar.l(xo6.M0(2131745914, null), z1122);
            }
            z3 = false;
            n39Var.setShareEnabled(z3);
            bsb bsbVar25222 = this.O1;
            yj9Var.setImageResource((bsbVar25222 == null && bsbVar25222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            boolean z11222 = false;
            ivbVar.setVisibility(0);
            kdcVar2.setVisibility(0);
            p5bVar.setVisibility(0);
            p5bVar.setTranslationX(0.0f);
            bsbVar4 = this.O1;
            if (bsbVar4 != null) {
            }
            kdcVar = kdcVar3;
            oubVar = oubVar2;
            g76Var = null;
            p5bVar.l(xo6.M0(2131745914, null), z11222);
        } else {
            kdcVar = kdcVar3;
            oubVar = oubVar2;
            g76Var = null;
        }
        z2 = true;
        if (i == z2) {
        }
        if (i2 == 2) {
        }
        up8Var = this.G1;
        if (up8Var != null) {
        }
        ws5Var = this.q1;
        if (ws5Var != null) {
        }
        w51.e();
        if (jvbVar != null) {
        }
        if (ivbVar != 0) {
        }
        xubVar = this.z1;
        if (xubVar != null) {
        }
        ws5Var2 = this.r1;
        if (ws5Var2 != null) {
        }
        hvbVar.setPreview(i2 != 1 && hvbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            gvb gvbVar = this.l0;
            gvbVar.setAlpha(1.0f);
            gvbVar.setTranslationX(0.0f);
            gvbVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        bub bubVar = this.B2;
        if (bubVar != null) {
            bubVar.run();
            this.B2 = null;
        } else {
            P();
        }
        bsb bsbVar = this.O1;
        if (bsbVar != null) {
            if (bsbVar.n) {
                t();
                G();
                r();
            } else if (bsbVar.u) {
                if (bsbVar.K) {
                    this.b1.t(bsbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        ds9 ds9Var;
        boolean z = false;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.B2 = new bub(this, (byte) 8);
            }
        }
        jvb jvbVar = this.g1;
        if (jvbVar != null) {
            jvbVar.f.v();
        }
        nn9 nn9Var = this.S0;
        if (nn9Var != null) {
            nn9Var.h();
        }
        byte b = 1;
        o39 o39Var = this.s1;
        if (o39Var != null) {
            upb R1 = pq7.v1(o39Var.a).R1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) R1.i.f(hwc.h(R1.a).n);
            o39Var.b = R1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            o39Var.c.invalidate();
        }
        xub xubVar = this.z1;
        if (xubVar != null && (ds9Var = xubVar.s0.d) != null) {
            ds9Var.postRunnable(ds9Var.x);
        }
        ivb ivbVar = this.b1;
        if (ivbVar != null) {
            ivbVar.x(0, false);
        }
        xx3 xx3Var = pq7.v1(this.c).R1().w;
        if (xx3Var.c || xx3Var.d) {
            return;
        }
        xx3Var.d = true;
        tx3 tx3Var = new tx3(xx3Var, b);
        et7 a0 = et7.a0(xx3Var.a);
        a0.a.b(new xn7((Object) a0, z, (Object) tx3Var, (byte) 18));
    }

    public final void Q(int i, int i2) {
        xub xubVar;
        evb evbVar;
        fvb fvbVar;
        xub xubVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (xubVar2 = this.z1) != null) {
            xubVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (xubVar = this.z1) != null) {
            xubVar.H0.setLayerType(0, null);
        }
        up8 up8Var = this.G1;
        if (up8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            up8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            evb evbVar2 = this.v1;
            if (evbVar2 != null) {
                evbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (evbVar = this.v1) != null) {
            evbVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            evb evbVar3 = this.v1;
            evbVar3.y = null;
            k83 k83Var = evbVar3.f;
            k83Var.P = null;
            k83Var.d = null;
            k83Var.N = false;
            evbVar3.d.setVisibility(8);
            evbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            fvb fvbVar2 = this.w1;
            if (fvbVar2 != null) {
                fvbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (fvbVar = this.w1) == null) {
            return;
        }
        fvbVar.setVisibility(8);
        this.w1.setAppearProgress(0.0f);
        fvb fvbVar3 = this.w1;
        fvbVar3.b = null;
        k83 k83Var2 = fvbVar3.h;
        k83Var2.P = null;
        k83Var2.d = null;
        k83Var2.N = false;
        fvbVar3.e.setVisibility(8);
        fvbVar3.setVisibility(8);
    }

    public final void R(nvb nvbVar) {
        zz n;
        rvb rvbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (pq7.v1(i).A2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (rvbVar = this.n) != null && rvbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cn.w3(windowManager, rvbVar, layoutParams);
            windowManager.addView(rvbVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = pq7.v1(i).R1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (nvbVar != null) {
            this.J = nvbVar;
            this.N = nvbVar.a;
            rectF.set(nvbVar.c);
            this.K = nvbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = cn.M(100.0f);
            Point point = cn.q;
            rectF.set(0.0f, M, point.x, cn.M(100.0f) + point.y);
            this.K = cn.M(8.0f);
        }
        lvb lvbVar = this.r;
        lvbVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        lvbVar.setTranslationX(0.0f);
        lvbVar.setTranslationY(0.0f);
        lvbVar.b(0.0f);
        lvbVar.setScaleX(1.0f);
        lvbVar.setScaleY(1.0f);
        this.O = 0.0f;
        cn.i2(this.b);
        e(1.0f, true, new bub(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(mvb mvbVar, bsb bsbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (pq7.v1(i).A2()) {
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
        this.O1 = bsbVar;
        this.S1 = bsbVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (mvbVar != null) {
            this.J = mvbVar;
            this.N = mvbVar.a;
            rectF.set(mvbVar.c);
            this.K = mvbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = cn.M(100.0f);
            Point point = cn.q;
            rectF.set(0.0f, M, point.x, cn.M(100.0f) + point.y);
            this.K = cn.M(8.0f);
        }
        lvb lvbVar = this.r;
        lvbVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        lvbVar.setTranslationX(0.0f);
        lvbVar.setTranslationY(0.0f);
        lvbVar.b(0.0f);
        lvbVar.setScaleX(1.0f);
        lvbVar.setScaleY(1.0f);
        this.O = 0.0f;
        cn.i2(this.b);
        bsb bsbVar2 = this.O1;
        if (bsbVar2 != null) {
            this.g1.setText(bsbVar2.C0);
        }
        K(new bub(this, (byte) 2), j);
        J(this.O1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.f1.b(false, false);
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void T() {
        g76 g76Var;
        byte b = 1;
        ivb ivbVar = this.b1;
        if (ivbVar != null) {
            ivbVar.x(4, true);
        }
        jvb jvbVar = this.g1;
        if (jvbVar != null && (g76Var = jvbVar.Y0) != null) {
            g76Var.v();
            jvbVar.Y0 = null;
        }
        z19 z19Var = new z19((e) new zub(this, (byte) 1), 14, false);
        z19Var.setOnDismissListener(new lub(this, b));
        z19Var.show();
    }

    public final void U(mvb mvbVar, bsb bsbVar) {
        zz n;
        rvb rvbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (pq7.v1(i).A2()) {
            i5.b(i);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (rvbVar = this.n) != null && rvbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cn.w3(windowManager, rvbVar, layoutParams);
            windowManager.addView(rvbVar, layoutParams);
            g0();
        }
        this.O1 = bsbVar;
        ytb.a(i, bsbVar);
        bsb bsbVar2 = this.O1;
        int i2 = (bsbVar2 == null || !bsbVar2.K) ? 0 : 1;
        this.S1 = i2;
        this.w0.g = bsbVar2 != null && bsbVar2.u && i2 == 1;
        if (this.z0 == 0 && (n = pq7.v1(i).R1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (mvbVar != null) {
            this.J = mvbVar;
            this.N = mvbVar.a;
            rectF.set(mvbVar.c);
            this.K = mvbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = cn.M(100.0f);
            Point point = cn.q;
            rectF.set(0.0f, M, point.x, cn.M(100.0f) + point.y);
            this.K = cn.M(8.0f);
        }
        lvb lvbVar = this.r;
        lvbVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        lvbVar.setTranslationX(0.0f);
        lvbVar.setTranslationY(0.0f);
        lvbVar.b(0.0f);
        lvbVar.setScaleX(1.0f);
        lvbVar.setScaleY(1.0f);
        this.O = 0.0f;
        cn.i2(this.b);
        bsb bsbVar3 = this.O1;
        if (bsbVar3 != null) {
            this.g1.setText(bsbVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new bub(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        fs9 fs9Var = this.A1;
        if (fs9Var != null) {
            fs9Var.bringToFront();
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
        qqc qqcVar = this.t1;
        if (qqcVar != null) {
            qqcVar.bringToFront();
        }
        up8 up8Var = this.G1;
        if (up8Var != null) {
            up8Var.bringToFront();
        }
        mp8 mp8Var = this.I1;
        if (mp8Var != null) {
            mp8Var.bringToFront();
        }
        op8 op8Var = this.J1;
        if (op8Var != null) {
            op8Var.bringToFront();
        }
        o39 o39Var = this.s1;
        if (o39Var != null) {
            o39Var.bringToFront();
        }
        bf1 bf1Var = this.u1;
        if (bf1Var != null) {
            bf1Var.bringToFront();
        }
    }

    public final void W(bsb bsbVar, boolean z) {
        bsb bsbVar2;
        boolean z2;
        if (bsbVar == null || this.b1.getWidth() <= 0 || this.b1.getHeight() <= 0) {
            return;
        }
        File file = z ? bsbVar.O0 : bsbVar.N0;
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
        j0d textureView = this.b1.getTextureView();
        if (bsbVar.K && !bsbVar.u && textureView != null) {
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
        File file2 = bsbVar.Q0;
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
                tk4.g(e, true);
            }
        }
        File file3 = bsbVar.P0;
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
                tk4.g(e2, true);
            }
        }
        xub xubVar = this.z1;
        if (xubVar != null && xubVar.v0 != null) {
            canvas.save();
            canvas.scale(f, f);
            xub xubVar2 = this.z1;
            xubVar2.m0 = true;
            td8 td8Var = xubVar2.v0;
            td8Var.a = true;
            td8Var.draw(canvas);
            xub xubVar3 = this.z1;
            xubVar3.v0.a = false;
            xubVar3.m0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = bsb.w(this.c, "jpg");
        if (z) {
            bsbVar2 = bsbVar;
            z2 = z;
            Utilities.g.b(new oo7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) bsbVar2, (byte) 23));
        } else {
            bsbVar2 = bsbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                tk4.g(e3, true);
            }
        }
        if (!z2) {
            bsbVar2.N0 = w;
        }
        bsbVar2.b1 = createScaledBitmap;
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
        wtb wtbVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (wtbVar != null) {
            wtbVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        tz0 tz0Var = tz0.H;
        if (z) {
            cx3 cx3Var = this.i1;
            cx3Var.getClass();
            cx3Var.c(xo6.N0("VideoConvertFail"));
            tz0Var.a();
            m39 m39Var = this.f1.c;
            int i2 = -this.Y1;
            this.Y1 = i2;
            cn.E3(i2, m39Var, null);
            return;
        }
        jvb jvbVar = this.g1;
        if (jvbVar != null && jvbVar.o()) {
            tz0Var.a();
            kp kpVar = jvbVar.w;
            int i3 = -this.Y1;
            this.Y1 = i3;
            cn.E3(i3, kpVar, null);
            jvbVar.e();
            return;
        }
        bsb bsbVar = this.O1;
        int i4 = this.c;
        byte b = 0;
        if ((bsbVar == null || (!bsbVar.g && bsbVar.J0 == 0)) && (n = pq7.v1(i4).j0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = pq7.v1(i4).q5();
        cb3 cb3Var = this.a;
        boolean z2 = true;
        if (jvbVar != null && !this.O1.D0) {
            CharSequence text = jvbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((d7c[]) spannable.getSpans(0, text.length(), d7c.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new d61(this.n, cb3Var).Q(R.raw.voip_invite, 36, cn.R2(xo6.M0(2131744028, null), l8c.Rc, 0, new mub(this, (byte) 2), cb3Var)).k(true);
                    int i5 = -this.Y1;
                    this.Y1 = i5;
                    cn.E3(i5, jvbVar, null);
                    return;
                }
            }
        }
        bsb bsbVar2 = this.O1;
        if (bsbVar2.g || bsbVar2.J0 != 0) {
            bsbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.R != 0) {
            bsbVar2.v0 = pq7.v1(i4).m1(this.R);
        }
        ivb ivbVar = this.b1;
        ivbVar.x(3, true);
        wtb wtbVar2 = new wtb(this.b, this.O1.I0, cb3Var);
        wtbVar2.N0(this.O1.E0);
        wtbVar2.M0(this.O1.v0);
        wtbVar2.y1 = this.Q;
        wtbVar2.N1 = new dub(this, (byte) 15);
        wtbVar2.A0(!this.E0.i());
        ArrayList arrayList = this.M1;
        wtbVar2.J0(arrayList == null ? this.O1.r() : arrayList.size());
        wtbVar2.H0(false);
        CharSequence text2 = jvbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (otc otcVar : (otc[]) ((Spanned) text2).getSpans(0, text2.length(), otc.class)) {
                if (otcVar != null) {
                    try {
                        TLRPC.User a2 = pq7.v1(i4).a2(Long.valueOf(Long.parseLong(otcVar.getURL())));
                        if (a2 != null && !uwc.D(a2) && uwc.p(a2) != null && !arrayList2.contains(a2)) {
                            arrayList2.add(uwc.p(a2));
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
                        TLObject f2 = pq7.v1(i4).f2(charSequence);
                        if (f2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) f2;
                            if (!user.bot && !uwc.D(user)) {
                                i = i4;
                                if (user.id != 777000 && !uwc.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject f22 = pq7.v1(i8).f2(charSequence2);
                r17 = z4;
                if (f22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) f22;
                    r17 = z4;
                    if (!user2.bot) {
                        r17 = z4;
                        if (!uwc.D(user2)) {
                            r17 = z4;
                            if (user2.id != 777000) {
                                r17 = z4;
                                if (!uwc.B(user2)) {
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
        wtbVar2.L1 = arrayList2;
        wtbVar2.P1 = new dub(this, (byte) 16);
        wtbVar2.Q1 = new dub(this, (byte) 17);
        wtbVar2.M1 = new iub(this, (byte) 11);
        this.u0 = wtbVar2;
        bsb bsbVar3 = this.O1;
        if (bsbVar3.K) {
            if (ivbVar != null && !bsbVar3.f0 && this.j0 != 2) {
                bsbVar3.e0 = ivbVar.getCurrentPosition();
                dub dubVar = new dub(this, (byte) 18);
                fs9 fs9Var = this.A1;
                View view = this.D1;
                View[] viewArr = new View[3];
                viewArr[0] = ivbVar;
                viewArr[r17] = fs9Var;
                viewArr[2] = view;
                ivbVar.g(dubVar, viewArr);
            }
            wtb wtbVar3 = this.u0;
            Bitmap bitmap = this.O1.g0;
            bub bubVar = new bub(this, (byte) 28);
            if (bitmap != null) {
                wtbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            wtbVar3.U1 = bitmapDrawable;
            wtbVar3.V1 = bubVar;
            gu1 gu1Var = wtbVar3.k1;
            if (gu1Var != null) {
                for (View view2 : gu1Var.getViewPages()) {
                    if (view2 instanceof rtb) {
                        rtb rtbVar = (rtb) view2;
                        rtbVar.h(false);
                        rtbVar.f(false);
                    }
                }
            }
        }
        this.u0.setOnDismissListener(new lub(this, b));
        this.u0.show();
    }

    public final void Y(ovb ovbVar) {
        int i = 0;
        RectF rectF = this.L;
        if (ovbVar != null) {
            this.J = ovbVar;
            this.N = ovbVar.a;
            rectF.set(ovbVar.c);
            this.K = ovbVar.b;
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, j38.w1);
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
                    sr2 sr2Var = new sr2(new ColorDrawable(-14540254), mutate);
                    int M = cn.M(64.0f);
                    int M2 = cn.M(64.0f);
                    sr2Var.e = M;
                    sr2Var.f = M2;
                    this.E0.setCameraThumb(sr2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = l8c.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, l8c.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder W2 = cn.W2(xo6.M0(2131746870, null));
                        ef efVar = alertDialog$Builder.a;
                        efVar.X = W2;
                        alertDialog$Builder.j(xo6.M0(2131746862, null), new iub(this, (byte) 5));
                        alertDialog$Builder.g(xo6.M0(2131751695, null), null);
                        efVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, j38.v1);
                    this.A2 = true;
                }
            }
            if (this.w2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new bub(this, (byte) 15));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = x35.a().c;
        nub nubVar = this.D2;
        if (!arrayList.contains(nubVar)) {
            arrayList.add(nubVar);
        }
        int i = this.c;
        j38.f(i).a(this, j38.H5);
        j38.f(i).a(this, j38.e3);
    }

    public final void b0(Runnable runnable) {
        yub yubVar = this.F0;
        if (yubVar == null || yubVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new fpb((Object) this, (Object) this.F0.getTextureView().getBitmap(), (Object) runnable, (byte) 7));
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
        lvb lvbVar = this.r;
        float f = lvbVar.a;
        float f2 = lvbVar.b;
        lvbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new k12(this, f, f2, (byte) 9));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(m93.h);
        this.n2.addListener(new uub(this, (byte) 0));
        this.n2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new wub(this, (byte) 1)).setListener(new qy((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(m93.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        sx3 sx3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            p35 p35Var = this.Q0;
            byte b = 0;
            if (p35Var == null) {
                if (z) {
                    s(false);
                }
                p35Var = this.Q0;
                if (p35Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (p35Var.b0) {
                this.u2 = new eub(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            g9b g9bVar = this.s2;
            if (g9bVar != null) {
                g9bVar.d();
                this.s2 = null;
            }
            p35 p35Var2 = this.Q0;
            if (p35Var2 == null) {
                if (z) {
                    s(false);
                }
                p35Var2 = this.Q0;
                if (p35Var2 == null) {
                    return;
                }
            }
            p35Var2.O = false;
            if (z && (sx3Var = this.R0) != null) {
                sx3Var.a(false);
            }
            lvb lvbVar = this.r;
            if (lvbVar != null) {
                lvbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.Q0.setImportantForAccessibility(z ? 0 : 4);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            rvb rvbVar = this.n;
            float height = z ? 0.0f : (rvbVar.getHeight() - this.Q0.h()) + (cn.n * 2.5f);
            rvbVar.getHeight();
            p35 p35Var3 = this.Q0;
            p35Var3.O = !z;
            this.o2 = this.n2 == null;
            byte b3 = 2;
            if (z) {
                g9b g9bVar2 = new g9b(p35Var3, g9b.p, height);
                this.s2 = g9bVar2;
                g9bVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new q52(this, height, b3));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new jub(this, b));
                this.r2.addListener(new uub(this, b2));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(m93.h);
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
            tk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // f38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zz n;
        if (i == j38.H5) {
            nn9 nn9Var = this.S0;
            if (nn9Var == null || this.Z1) {
                return;
            }
            nn9Var.h();
            return;
        }
        if (i == j38.e3) {
            byte b = this.j0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = pq7.v1(i3).R1().n()) != null && n.a(i3, 1)) {
                    bsb bsbVar = this.O1;
                    if (bsbVar == null || bsbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.R1 && !this.g1.o()) {
                upb R1 = pq7.v1(i3).R1();
                int A = A();
                zz n2 = R1.n();
                if (n2 != null) {
                    if (n2.a(R1.a, A)) {
                        bsb bsbVar2 = this.O1;
                        if (bsbVar2 != null) {
                            if (!bsbVar2.g) {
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
        lvb lvbVar = this.r;
        if (!z) {
            this.P = null;
            this.M = f;
            i();
            lvbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.T.d();
        j38.e().k(j38.l1, 512);
        this.P = Float.valueOf(this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.I = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new jub(this, b));
        this.I.addListener(new kt4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.I.setDuration(250L);
            this.I.setInterpolator(m93.h);
        } else if (f > 0.0f || lvbVar.a < cn.M(20.0f)) {
            this.I.setDuration(300L);
            this.I.setInterpolator(new mg4((byte) 1));
        } else if (f >= 0.0f || !this.S) {
            this.I.setDuration(400L);
            this.I.setInterpolator(m93.h);
        } else {
            this.I.setDuration(200L);
            this.I.setInterpolator(m93.h);
            this.S = false;
        }
        this.I.start();
    }

    public final void e0(String str) {
        int i;
        nec necVar = this.I0;
        necVar.clearAnimation();
        yub yubVar = this.F0;
        if ((yubVar != null && yubVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(necVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                necVar.setContentDescription(xo6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            necVar.setContentDescription(xo6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                necVar.setContentDescription(xo6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            necVar.setContentDescription(xo6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (necVar.n != i) {
            necVar.n = i;
            ValueAnimator valueAnimator = necVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                necVar.r = null;
            }
            necVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(necVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        vp2 vp2Var;
        if (z) {
            ws5 ws5Var = this.p1;
            if (ws5Var != null) {
                ws5Var.f(true);
            }
            ws5 ws5Var2 = this.q1;
            if (ws5Var2 != null) {
                ws5Var2.f(true);
            }
            ws5 ws5Var3 = this.o1;
            if (ws5Var3 != null) {
                ws5Var3.f(true);
            }
            ws5 ws5Var4 = this.a1;
            if (ws5Var4 != null) {
                ws5Var4.f(true);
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
        if (z && (vp2Var = this.M0) != null && vp2Var.e) {
            vp2Var.a(false, z2);
        }
        m0(z2);
        pub pubVar = this.U0;
        ss5 ss5Var = this.Y0;
        ss5 ss5Var2 = this.X0;
        if (!z2) {
            ss5Var2.setAlpha((z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
            ss5Var2.setTranslationY((z && this.j0 == 0 && !H()) ? 0.0f : cn.M(16.0f));
            ss5Var.setAlpha((!z && this.j0 == 0 && H()) ? 0.6f : 0.0f);
            ss5Var.setTranslationY((!z && this.j0 == 0 && H()) ? 0.0f : cn.M(16.0f));
            pubVar.setAlpha((z || this.j0 != 0 || H()) ? 0.0f : 1.0f);
            pubVar.setTranslationY((z || this.j0 != 0 || H()) ? cn.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ss5Var2, (Property<ss5, Float>) property, (z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(ss5Var2, (Property<ss5, Float>) property2, (z && this.j0 == 0 && !H()) ? 0.0f : cn.M(16.0f)), ObjectAnimator.ofFloat(ss5Var, (Property<ss5, Float>) property, (!z && this.j0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(ss5Var, (Property<ss5, Float>) property2, (!z && this.j0 == 0 && H()) ? 0.0f : cn.M(16.0f)), ObjectAnimator.ofFloat(pubVar, (Property<pub, Float>) property, (z || this.j0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(pubVar, (Property<pub, Float>) property2, (z || this.j0 != 0 || H()) ? cn.M(16.0f) : 0.0f));
        this.d2.setDuration(260L);
        this.d2.setInterpolator(m93.h);
        this.d2.start();
    }

    public final void f0(boolean z, boolean z2) {
        vj9 vj9Var = this.j1;
        if (vj9Var == null) {
            vj9 vj9Var2 = new vj9(R.raw.media_mute_unmute, cn.M(28.0f), cn.M(28.0f), true, null);
            this.j1 = vj9Var2;
            vj9Var2.J *= 1.5f;
            vj9Var = vj9Var2;
        }
        this.k1.setAnimation(vj9Var);
        vj9 vj9Var3 = this.j1;
        if (!z2) {
            vj9Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (vj9Var3.e0 > 20) {
                vj9Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
            return;
        }
        int i = vj9Var3.e0;
        if (i == 0 || i >= 43) {
            return;
        }
        vj9Var3.L(43);
        this.j1.start();
    }

    public final void g(Runnable runnable) {
        bsb bsbVar;
        Runnable runnable2;
        ivb ivbVar;
        wp8 wp8Var = this.F1;
        if (wp8Var == null || (bsbVar = this.O1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        bsbVar.j |= wp8Var.a();
        bsb bsbVar2 = this.O1;
        wp8 wp8Var2 = this.F1;
        File file = bsbVar2.Z0;
        if (file != null) {
            file.delete();
            bsbVar2.Z0 = null;
        }
        c27 savedFilterState = wp8Var2.getSavedFilterState();
        bsbVar2.a1 = savedFilterState;
        if (bsbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = wp8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = bsbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, bsbVar2.k0 / 2.0f, bsbVar2.l0 / 2.0f);
                    matrix.postRotate(-bsbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    bsbVar2.n0.preScale(bsbVar2.k0 / createBitmap.getWidth(), bsbVar2.l0 / createBitmap.getHeight());
                    bsbVar2.k0 = createBitmap.getWidth();
                    bsbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = bsbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        bsbVar2.Z0.delete();
                    }
                    String k = bsb.k(bsbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    bsbVar2.Z0 = bsb.w(bsbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(bsbVar2.Z0));
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new sp7((Object) bsbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            bsb bsbVar3 = this.O1;
            if (bsbVar3.K || (ivbVar = this.b1) == null) {
                return;
            }
            ivbVar.set(bsbVar3);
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
        gvb gvbVar = this.l0;
        if (gvbVar.getMeasuredWidth() <= 0 || gvbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.O1.Q != 0) {
            matrix.postRotate(-r2, gvbVar.getMeasuredWidth() / 2.0f, gvbVar.getMeasuredHeight() / 2.0f);
            if ((this.O1.Q / 90) % 2 == 1) {
                matrix.postScale(gvbVar.getMeasuredWidth() / gvbVar.getMeasuredHeight(), gvbVar.getMeasuredHeight() / gvbVar.getMeasuredWidth(), gvbVar.getMeasuredWidth() / 2.0f, gvbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / gvbVar.getMeasuredWidth()) * this.O1.k0, (1.0f / gvbVar.getMeasuredHeight()) * this.O1.l0);
        matrix.postConcat(this.O1.n0);
        matrix.postScale(gvbVar.getMeasuredWidth() / this.O1.i0, gvbVar.getMeasuredHeight() / this.O1.j0);
        this.H1.setTransform(matrix);
        this.H1.invalidate();
    }

    public final void h0(zz zzVar, boolean z) {
        if (this.E2) {
            return;
        }
        avb avbVar = new avb(zzVar.b(), this.c, null, this.b, new zub(this, (byte) 0));
        avbVar.R1 = A();
        avbVar.setOnDismissListener(new oz1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        avbVar.show();
    }

    public final void i() {
        qm8 qm8Var;
        if (this.N) {
            gvb gvbVar = this.l0;
            float left = gvbVar.getLeft();
            float top = gvbVar.getTop();
            float measuredWidth = gvbVar.getMeasuredWidth();
            float measuredHeight = gvbVar.getMeasuredHeight();
            RectF rectF = this.h0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            lvb lvbVar = this.r;
            rectF.offset(lvbVar.getX(), lvbVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            cn.Z1(f, rectF2, rectF, rectF3);
            gvbVar.setAlpha(this.M);
            gvbVar.setTranslationX((rectF3.left - gvbVar.getLeft()) - lvbVar.getX());
            gvbVar.setTranslationY((rectF3.top - gvbVar.getTop()) - lvbVar.getY());
            ovb ovbVar = this.J;
            if (ovbVar != null && (qm8Var = ovbVar.f) != null) {
                qm8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            gvbVar.setScaleX(rectF3.width() / gvbVar.getMeasuredWidth());
            gvbVar.setScaleY(rectF3.height() / gvbVar.getMeasuredHeight());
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
            w3d w3dVar = this.N0;
            if (z2) {
                w3dVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(m93.h).withEndAction(new eub(this, z, (byte) 2)).start();
                return;
            }
            w3dVar.clearAnimation();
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
        bsb bsbVar;
        ImageReceiver photoImage;
        float f;
        if (this.z1 == null || (bsbVar = this.O1) == null) {
            return;
        }
        bsbVar.f();
        this.O1.j |= this.z1.l0();
        bsb bsbVar2 = this.O1;
        ArrayList arrayList = bsbVar2.T0;
        if (arrayList == null) {
            bsbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        xub xubVar = this.z1;
        bsb bsbVar3 = this.O1;
        xubVar.k0(bsbVar3.T0, false, false, false, false, bsbVar3);
        bsb bsbVar4 = this.O1;
        if (!bsbVar4.K) {
            bsbVar4.S0 = Utilities.k(this.z1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.z1.getMasks();
        this.O1.U0 = masks != null ? new ArrayList(masks) : null;
        bsb bsbVar5 = this.O1;
        boolean z = bsbVar5.K;
        boolean D = bsbVar5.D();
        this.O1.T0 = new ArrayList();
        xub xubVar2 = this.z1;
        bsb bsbVar6 = this.O1;
        Bitmap k0 = xubVar2.k0(bsbVar6.T0, true, false, false, !z, bsbVar6);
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
        bsb bsbVar7 = this.O1;
        bsbVar7.P0 = null;
        bsbVar7.R0 = null;
        bsbVar7.Q0 = null;
        int i = this.c;
        ok4.I(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        bsb bsbVar8 = this.O1;
        bsbVar7.P0 = ok4.M(wz5.W(k0, compressFormat, bsbVar8.i0, bsbVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        bsb bsbVar9 = this.O1;
        if (bsbVar9.u) {
            File file4 = bsbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                bsbVar9 = this.O1;
                bsbVar9.Y0 = null;
            }
            long j = bsbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = bsbVar9.x0;
                if (drawable == null) {
                    drawable = s39.d(null, i, j, this.g2);
                }
                if (drawable != null) {
                    this.O1.Y0 = bsb.w(i, "webp");
                    bsb bsbVar10 = this.O1;
                    Bitmap createBitmap = Bitmap.createBitmap(bsbVar10.i0, bsbVar10.j0, Bitmap.Config.ARGB_8888);
                    bsb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.Y0));
                        } catch (Exception e2) {
                            tk4.g(e2, true);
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
        bsb bsbVar11 = this.O1;
        if (bsbVar11.u) {
            File file5 = bsbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    tk4.g(e3, true);
                }
                bsbVar11 = this.O1;
                bsbVar11.X0 = null;
            }
            if (bsbVar11.u && bsbVar11.K) {
                int i2 = bsbVar11.k0;
                int i3 = bsbVar11.l0;
                ph7 j0 = this.z1.j0();
                if (j0 != null) {
                    jh7 jh7Var = j0.w0;
                    if (jh7Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((jh7Var.getChildAt(0) instanceof eg2) && (photoImage = ((eg2) jh7Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                        this.O1.X0 = bsb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.X0));
                                    } catch (Exception e4) {
                                        tk4.g(e4, true);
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
            xub xubVar3 = this.z1;
            ArrayList arrayList2 = new ArrayList();
            bsb bsbVar12 = this.O1;
            int i8 = bsbVar12.i0;
            Bitmap k02 = xubVar3.k0(arrayList2, false, true, false, false, bsbVar12);
            bsb bsbVar13 = this.O1;
            ok4.I(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            bsb bsbVar14 = this.O1;
            bsbVar13.R0 = ok4.M(wz5.W(k02, compressFormat2, bsbVar14.i0, bsbVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.z1.s0.getPainting().E) {
            Bitmap blurBitmap = this.z1.getBlurBitmap();
            bsb bsbVar15 = this.O1;
            ok4.I(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            bsb bsbVar16 = this.O1;
            bsbVar15.Q0 = ok4.M(wz5.W(blurBitmap, compressFormat3, bsbVar16.i0, bsbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        urd urdVar = this.Z0;
        if (urdVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                cn.r(runnable);
            }
            mub mubVar = new mub(this, (byte) 0);
            this.i2 = mubVar;
            cn.h3(mubVar, 2000L);
            return;
        }
        if (urdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            urdVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                urdVar.setVisibility(0);
            }
            this.j2.playTogether(ObjectAnimator.ofFloat(urdVar, (Property<urd, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.j2.addListener(new kua((byte) 4, this, z));
            this.j2.start();
            if (z) {
                mub mubVar2 = new mub(this, (byte) 1);
                this.i2 = mubVar2;
                cn.h3(mubVar2, 2000L);
            }
        }
    }

    public final void k() {
        bsb bsbVar;
        if (this.z1 == null || (bsbVar = this.O1) == null || !bsbVar.u) {
            return;
        }
        File file = bsbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                tk4.g(e, true);
            }
            bsbVar = this.O1;
            bsbVar.W0 = null;
        }
        bsbVar.W0 = bsb.w(this.c, "webp");
        xub xubVar = this.z1;
        bsb bsbVar2 = this.O1;
        Bitmap k0 = xubVar.k0(bsbVar2.T0, false, false, true, this.S1 != 1, bsbVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
            try {
                this.O1.W0.delete();
            } catch (Exception e3) {
                tk4.g(e3, true);
            }
            this.O1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        wtb wtbVar = this.u0;
        if (wtbVar != null) {
            wtbVar.dismiss();
            this.u0 = null;
        }
        wtb wtbVar2 = new wtb(this.b, 86400, this.a);
        wtbVar2.L0();
        wtbVar2.N0(this.C0);
        TLRPC.InputPeer inputPeer = this.B0;
        if (inputPeer == null) {
            inputPeer = this.R != 0 ? pq7.v1(this.c).m1(this.R) : new TLRPC.TL_inputPeerSelf();
        }
        wtbVar2.M0(inputPeer);
        wtbVar2.y1 = this.Q;
        wtbVar2.N1 = new dub(this, (byte) 19);
        wtbVar2.A0(false);
        wtbVar2.J0(1);
        wtbVar2.H0(false);
        wtbVar2.P1 = new dub(this, (byte) 20);
        wtbVar2.M1 = new iub(this, (byte) 12);
        this.u0 = wtbVar2;
        wtbVar2.show();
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
        evb evbVar;
        float f2;
        int i2;
        fvb fvbVar;
        int i3;
        float f3;
        bsb bsbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        op8 op8Var;
        mp8 mp8Var;
        ImageView imageView2;
        int i6;
        bsb bsbVar2;
        xub xubVar;
        xub xubVar2;
        int i7 = this.k0;
        if (i7 == i && !z) {
            return;
        }
        jvb jvbVar = this.g1;
        if (i != -1 && jvbVar != null && jvbVar.R1) {
            return;
        }
        this.k0 = i;
        AnimatorSet animatorSet = this.v2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.v2 = null;
        }
        p5b p5bVar = this.t0;
        kdc kdcVar = this.d1;
        cx3 cx3Var = this.i1;
        lt4 lt4Var = this.r0;
        eb1 eb1Var = this.n1;
        yj9 yj9Var = this.k1;
        if (i7 != i) {
            if (i == -1) {
                lt4Var.setVisibility(0);
                jvbVar.setVisibility(0);
                xub xubVar3 = this.z1;
                if (xubVar3 != null) {
                    xubVar3.w0(null);
                }
                cx3Var.setVisibility(0);
                bsb bsbVar3 = this.O1;
                if (bsbVar3 == null || !bsbVar3.u) {
                    ImageView imageView3 = this.m1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                p5bVar.setVisibility(0);
                if (this.S1 == 1) {
                    yj9Var.setVisibility(0);
                    eb1Var.setVisibility(0);
                } else {
                    bsb bsbVar4 = this.O1;
                    if (bsbVar4 != null && !TextUtils.isEmpty(bsbVar4.y)) {
                        yj9Var.setVisibility(8);
                        eb1Var.setVisibility(0);
                    }
                }
                kdcVar.setVisibility(0);
            }
            if (i == 0 && (xubVar2 = this.z1) != null) {
                xubVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (xubVar = this.z1) != null) {
                xubVar.H0.setLayerType(2, null);
            }
            xub xubVar4 = this.z1;
            if (xubVar4 != null) {
                xubVar4.u1.b(i != 0);
            }
            jvbVar.P.b(i != -1);
            w51.e();
            if (this.F1 != null && i7 == 1) {
                g(null);
            }
            up8 up8Var = this.G1;
            if (up8Var != null) {
                up8Var.setAllowTouch(false);
            }
            this.o1.f(true);
            rvb rvbVar = this.n;
            ivb ivbVar = this.b1;
            Activity activity = this.b;
            if (i == 3) {
                if (this.v1 == null) {
                    evb evbVar2 = new evb(this, activity, ivbVar);
                    this.v1 = evbVar2;
                    rvbVar.addView(evbVar2.d);
                    rvbVar.addView(this.v1);
                }
                this.v1.setVisibility(0);
                bsb bsbVar5 = this.O1;
                if (bsbVar5 != null) {
                    this.v1.setEntry(bsbVar5);
                }
            } else if (i7 == 3) {
                ivbVar.a();
                evb evbVar3 = this.v1;
                if (evbVar3 != null) {
                    evbVar3.a.setCropEditorDrawing(evbVar3);
                    evbVar3.H = true;
                }
            }
            if (i == 4) {
                if (this.w1 == null) {
                    fvb fvbVar2 = new fvb(this, activity, ivbVar);
                    this.w1 = fvbVar2;
                    rvbVar.addView(fvbVar2.e);
                    rvbVar.addView(this.w1);
                }
                this.w1.setVisibility(0);
            } else if (i7 == 4) {
                ivbVar.a();
                fvb fvbVar3 = this.w1;
                if (fvbVar3 != null) {
                    fvbVar3.I = true;
                }
            }
        }
        this.f1.b((i == -1 || i == 2) && this.M > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        wp8 wp8Var = this.F1;
        boolean z4 = wp8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            wp8 wp8Var2 = this.F1;
            this.z2 = wp8Var2;
            FrameLayout toolsView = wp8Var2 != null ? wp8Var2.getToolsView() : null;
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
            if (i7 == 1 && wp8Var != null) {
                this.z2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(wp8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, cn.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.F1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.z2 = this.z1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(lt4Var, (Property<lt4, Float>) property, f));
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
                    arrayList.add(ObjectAnimator.ofFloat(lt4Var, (Property<lt4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.z1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -cn.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property4, cn.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -cn.M(32.0f)));
                }
                evbVar = this.v1;
                if (evbVar == null) {
                    v83 v83Var = evbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(v83Var, (Property<v83, Float>) property5, 0.0f, 1.0f));
                        v83 v83Var2 = this.v1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(v83Var2, (Property<v83, Float>) property6, cn.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property6, cn.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.v1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new jub(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(v83Var, (Property<v83, Float>) property7, 1.0f, 0.0f));
                            v83 v83Var3 = this.v1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(v83Var3, (Property<v83, Float>) property8, f, cn.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property8, f, cn.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.v1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new jub(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                fvbVar = this.w1;
                if (fvbVar != null) {
                    v83 v83Var4 = fvbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(v83Var4, (Property<v83, Float>) property9, fArr));
                        v83 v83Var5 = this.w1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = cn.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(v83Var5, (Property<v83, Float>) property10, fArr2));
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
                        ofFloat3.addUpdateListener(new jub(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(v83Var4, (Property<v83, Float>) property11, fArr6));
                        v83 v83Var6 = this.w1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = cn.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(v83Var6, (Property<v83, Float>) property12, fArr7));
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
                        ofFloat4.addUpdateListener(new jub(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(eb1Var, (Property<eb1, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((bsbVar = this.O1) == null || TextUtils.isEmpty(bsbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(cx3Var, (Property<cx3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.m1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (bsbVar2 = this.O1) != null && bsbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.j0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(p5bVar, (Property<p5b, Float>) property13, fArr12));
                        gvb gvbVar = this.l0;
                        if (i == i4) {
                            gvbVar.setPivotY(gvbVar.getMeasuredHeight() * 0.2f);
                            i5 = cn.M(164.0f);
                        } else if (i == 0) {
                            gvbVar.setPivotY(gvbVar.getMeasuredHeight() * 0.6f);
                            i5 = cn.M(40.0f);
                        } else if (i == 2) {
                            gvbVar.setPivotY(f);
                            i5 = kdcVar.getContentHeight() + cn.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (gvbVar.getHeight() - ((int) gvbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(gvbVar, (Property<gvb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(gvbVar, (Property<gvb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(gvbVar, (Property<gvb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        op8Var = this.J1;
                        if (op8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(op8Var, (Property<op8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        mp8Var = this.I1;
                        if (mp8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(mp8Var, (Property<mp8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(jvbVar, (Property<jvb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        gsb gsbVar = this.p0;
                        arrayList.add(ObjectAnimator.ofFloat(gsbVar, (Property<gsb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(gsbVar, (Property<gsb, Float>) property14, (i != -1 || i == 2) ? f5 : cn.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.c1;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? cn.M(68.0f) : cn.M(64.0f) + (-(cn.M(12.0f) + jvbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.n0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - cn.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(eb1Var, (Property<eb1, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(cx3Var, (Property<cx3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.m1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.v0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new wub(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (kdcVar != null) {
                            bsb bsbVar6 = this.O1;
                            boolean z5 = (bsbVar6 == null || !bsbVar6.v() || !this.O1.t() || i == 2) ? true : i6;
                            if (kdcVar.n0 != z5 || !z2) {
                                kdcVar.n0 = z5;
                                if (!z2) {
                                    kdcVar.m0.g(z5, true);
                                }
                                kdcVar.invalidate();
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
                        this.v2.setInterpolator(m93.h);
                        this.v2.addListener(new hz0(this, i7, i, (byte) 3));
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
                arrayList.add(ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(eb1Var, (Property<eb1, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((bsbVar = this.O1) == null || TextUtils.isEmpty(bsbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(cx3Var, (Property<cx3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.m1;
                if (imageView != null) {
                }
                byte b2 = this.j0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(p5bVar, (Property<p5b, Float>) property13, fArr122));
                gvb gvbVar2 = this.l0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(gvbVar2, (Property<gvb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(gvbVar2, (Property<gvb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                op8Var = this.J1;
                if (op8Var != null) {
                }
                mp8Var = this.I1;
                if (mp8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(jvbVar, (Property<jvb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                gsb gsbVar2 = this.p0;
                arrayList.add(ObjectAnimator.ofFloat(gsbVar2, (Property<gsb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(gsbVar2, (Property<gsb, Float>) property142, (i != -1 || i == 2) ? f5 : cn.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.c1;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? cn.M(68.0f) : cn.M(64.0f) + (-(cn.M(12.0f) + jvbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.n0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - cn.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(eb1Var, (Property<eb1, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(cx3Var, (Property<cx3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.m1;
                if (imageView2 != null) {
                }
                if (this.v0.c()) {
                }
                if (kdcVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        evbVar = this.v1;
        if (evbVar == null) {
        }
        fvbVar = this.w1;
        if (fvbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(eb1Var, (Property<eb1, Float>) property132, ((i != -1 || i == 2) && (this.S1 == i3 || !((bsbVar = this.O1) == null || TextUtils.isEmpty(bsbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(cx3Var, (Property<cx3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.m1;
        if (imageView != null) {
        }
        byte b22 = this.j0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(p5bVar, (Property<p5b, Float>) property132, fArr1222));
        gvb gvbVar22 = this.l0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(gvbVar22, (Property<gvb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(gvbVar22, (Property<gvb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        op8Var = this.J1;
        if (op8Var != null) {
        }
        mp8Var = this.I1;
        if (mp8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(jvbVar, (Property<jvb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        gsb gsbVar22 = this.p0;
        arrayList.add(ObjectAnimator.ofFloat(gsbVar22, (Property<gsb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(gsbVar22, (Property<gsb, Float>) property1422, (i != -1 || i == 2) ? f5 : cn.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.c1;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? cn.M(68.0f) : cn.M(64.0f) + (-(cn.M(12.0f) + jvbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.n0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - cn.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(eb1Var, (Property<eb1, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(yj9Var, (Property<yj9, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(cx3Var, (Property<cx3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.m1;
        if (imageView2 != null) {
        }
        if (this.v0.c()) {
        }
        if (kdcVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.O != 0.0f || this.M < 1.0f || this.G2;
        if (z == this.F2) {
            return;
        }
        jf6 jf6Var = this.H;
        if (jf6Var != null) {
            jf6Var.b(!z);
        }
        this.F2 = z;
    }

    public final void m0(boolean z) {
        yub yubVar;
        byte b = this.j0;
        vp2 vp2Var = this.M0;
        boolean z2 = false;
        i0(b == 0 && this.S1 == 1 && !vp2Var.e && !H(), z);
        hvb hvbVar = this.E0;
        boolean i = hvbVar.i();
        wp2 wp2Var = this.K0;
        wp2Var.setSelected(i);
        c0(this.r0, vp2Var == null || !vp2Var.e, z);
        c0(this.I0, (this.e2 || this.S1 == -1 || this.j0 != 0 || this.c2 == null || vp2Var.e || H()) ? false : true, z);
        c0(this.J0, (this.e2 || this.S1 == -1 || this.j0 != 0 || (yubVar = this.F0) == null || !yubVar.a || vp2Var.e || hvbVar.i()) ? false : true, z);
        c0(wp2Var, (this.e2 || this.S1 == -1 || this.j0 != 0 || vp2Var.e) ? false : true, z);
        c0(this.L0, vp2Var.e, z);
        this.S0.e(z, hvbVar.i() ? hvbVar.getFilledProgress() : 0.0f);
        boolean z3 = vp2Var.e;
        ws5 ws5Var = this.r1;
        if (z3) {
            ws5Var.y();
        } else {
            ws5Var.f(true);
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
            this.x2 = pq7.f1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add(CallAudioDevice.NAME_AUTO);
            this.y2.add("on");
            float f = pq7.f1().getFloat("frontflash_warmth", 0.9f);
            nt4 nt4Var = this.s;
            nt4Var.o = f;
            nt4Var.n = nt4.f(f);
            nt4Var.g();
            nt4Var.p = pq7.f1().getFloat("frontflash_intensity", 1.0f);
            nt4Var.i();
        }
    }

    public final void n0() {
        nec necVar = this.L0;
        necVar.setTranslationX(-0.0f);
        float alpha = (necVar.getAlpha() * cn.M(46.0f)) + 0.0f;
        oec oecVar = this.J0;
        oecVar.setTranslationX(-alpha);
        float alpha2 = (oecVar.getAlpha() * cn.M(46.0f)) + alpha;
        wp2 wp2Var = this.K0;
        wp2Var.setTranslationX(-alpha2);
        float alpha3 = (wp2Var.getAlpha() * cn.M(46.0f)) + alpha2;
        nec necVar2 = this.I0;
        necVar2.setTranslationX(-alpha3);
        float alpha4 = (necVar2.getAlpha() * cn.M(46.0f)) + alpha3;
        lt4 lt4Var = this.r0;
        lt4Var.setTranslationX(0.0f);
        hy hyVar = this.M0.a;
        hyVar.setPadding((int) ((lt4Var.getAlpha() * cn.M(46.0f)) + 0.0f + cn.M(8.0f)), 0, (int) (alpha4 + cn.M(8.0f)), 0);
        hyVar.invalidate();
    }

    public final void o() {
        yub yubVar = this.F0;
        if (yubVar == null || yubVar.getTextureView() == null) {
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
        vj9 vj9Var = this.l1;
        if (vj9Var != null) {
            int[] iArr = vj9Var.e;
            bsb bsbVar = this.O1;
            int i = 0;
            if (!z) {
                int i2 = (bsbVar == null || !bsbVar.y0) ? 0 : iArr[0] - 1;
                vj9Var.J(i2, false, true);
                this.l1.L(i2);
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (bsbVar != null && bsbVar.y0) {
                i = iArr[0];
            }
            vj9Var.L(i);
            vj9 vj9Var2 = this.l1;
            if (vj9Var2 != null) {
                vj9Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            wtb wtbVar = this.u0;
            if (wtbVar != null) {
                wtbVar.dismiss();
                this.u0 = null;
            }
            bsb bsbVar = this.O1;
            long j = 0;
            byte b = 0;
            if (bsbVar != null && !bsbVar.h) {
                if ((this.w && bsbVar.g) || bsbVar.b != 0) {
                    bsbVar.j = false;
                }
                bsbVar.i(false);
            }
            this.O1 = null;
            hyc hycVar = this.V;
            ivb ivbVar = this.b1;
            if (hycVar == null || ivbVar == null) {
                if (ivbVar != null && !z) {
                    ivbVar.set(null);
                }
                e(0.0f, z, new bub(this, (byte) 7));
                boolean z2 = this.N;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.f1.b(false, true);
                }
                x35.a().c(this.D2);
                int i = this.c;
                j38.f(i).n(this, j38.H5);
                j38.f(i).n(this, j38.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            m2d m2dVar = ivbVar.H;
            if (m2dVar != null) {
                m2dVar.f0();
                ivbVar.H.l0();
                ivbVar.H = null;
            }
            m2d m2dVar2 = ivbVar.y;
            if (m2dVar2 != null) {
                j = m2dVar2.S();
                ivbVar.y.f0();
                ivbVar.y.l0();
                ivbVar.y = null;
            }
            m2d m2dVar3 = ivbVar.e;
            if (m2dVar3 != null) {
                j = m2dVar3.S();
                ivbVar.e.f0();
                ivbVar.e.l0();
                ivbVar.e = null;
            }
            hycVar.a(Long.valueOf(j), new eub(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        bub bubVar = new bub(this, (byte) 3);
        xub xubVar = this.z1;
        bsb bsbVar = this.O1;
        if (xubVar == null || bsbVar == null) {
            bubVar.run();
            return;
        }
        bsbVar.f();
        boolean l0 = xubVar.l0();
        boolean z = xubVar.s0.getPainting().E;
        Utilities.g.b(new ooa(this, xubVar, bsbVar.i0, bsbVar.j0, bsbVar, z, l0, bubVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.F0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.F0 = new yub(this, activity, pq7.f1().getBoolean("stories_camera", false));
        nn9 nn9Var = this.S0;
        if (nn9Var != null) {
            nn9Var.k0 = 0.0f;
            nn9Var.l0.f(true, 0.0f);
        }
        this.F0.recordHevc = !this.E0.i();
        this.F0.setThumbDrawable(z());
        this.F0.initTexture();
        this.F0.setDelegate(new iub(this, b));
        c0(this.J0, this.F0.a && this.j0 == 0, true);
        this.K0.setTranslationX(this.F0.a ? 0.0f : cn.M(46.0f));
        this.E0.setCameraView(this.F0);
        if (pq7.f1().getInt("storyhint2", 0) < 1) {
            this.a1.y();
            pq7.f1().edit().putInt("storyhint2", pq7.f1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!wy3.g0(this.F0.getContext()) || !pq7.f1().getBoolean("dualcam", wy3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && pq7.f1().getInt("storydualhint", 0) < 2) {
            this.p1.y();
        }
        lf1 lf1Var = this.G0;
        if (lf1Var == null) {
            lf1Var = new lf1(activity, new dub(this, (byte) 4));
            this.G0 = lf1Var;
        }
        lf1Var.a(this.F0);
        hca hcaVar = this.H0;
        if (hcaVar != null) {
            hvb hvbVar = this.E0;
            Object blurRenderNode = hvbVar.getBlurRenderNode();
            hcaVar.J = hvbVar;
            hcaVar.K = blurRenderNode;
            hcaVar.invalidate();
        }
    }

    public final boolean q0() {
        yub yubVar;
        if ((!this.T1 && !this.U1) || (yubVar = this.F0) == null || !yubVar.isFrontface()) {
            return false;
        }
        int i = this.x2;
        return i == 2 || (i == 1 && this.g2);
    }

    public final void r() {
        bsb bsbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 != null || (bsbVar = this.O1) == null) {
            return;
        }
        boolean z = bsbVar.K;
        byte b = 1;
        ivb ivbVar = this.b1;
        if (z) {
            bitmap = null;
        } else {
            if (bsbVar.Z0 == null) {
                q = ivbVar.getPhotoBitmap();
            } else {
                iub iubVar = new iub(this, (byte) 4);
                Point point = cn.q;
                q = bsb.q(iubVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.O1.K) {
            j0d textureView = ivbVar.getTextureView();
            int orientation = ivbVar.getOrientation();
            bsb bsbVar2 = this.O1;
            wp8 wp8Var = new wp8(this.b, textureView, bitmap, null, orientation, bsbVar2 != null ? bsbVar2.a1 : null, null, 0, false, false, this.v0, this.a);
            this.F1 = wp8Var;
            this.r.addView(wp8Var);
            up8 up8Var = this.G1;
            if (up8Var != null) {
                up8Var.setFilterView(this.F1);
            }
            TextureView myTextureView = this.F1.getMyTextureView();
            this.H1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            ivbVar.o(this.H1, this.F1);
            TextureView textureView2 = this.H1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.H1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            mp8 blurControl = this.F1.getBlurControl();
            this.I1 = blurControl;
            gvb gvbVar = this.l0;
            if (blurControl != null) {
                gvbVar.addView(blurControl);
            }
            op8 curveControl = this.F1.getCurveControl();
            this.J1 = curveControl;
            if (curveControl != null) {
                gvbVar.addView(curveControl);
            }
            V();
            this.F1.getDoneTextView().setOnClickListener(new cub(this, b));
            this.F1.getCancelTextView().setOnClickListener(new cub(this, (byte) 2));
            this.F1.getToolsView().setVisibility(8);
            this.F1.getToolsView().setAlpha(0.0f);
            this.F1.getToolsView().setTranslationY(cn.M(186.0f));
            this.F1.m0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        p35 p35Var = this.Q0;
        hvb hvbVar = this.E0;
        if (p35Var != null) {
            boolean z2 = hvbVar != null && hvbVar.i();
            p35 p35Var2 = this.Q0;
            if (z2 == p35Var2.T) {
                return;
            } else {
                p35Var = p35Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (p35Var != null) {
            v();
        }
        p35 p35Var3 = new p35(this, this.c, this.b, this.a, this.q2, z, !z, hvbVar != null && hvbVar.i());
        this.Q0 = p35Var3;
        p35Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(hvbVar.i());
        this.Q0.setMaxCount(Math.min(10, rp2.b() - hvbVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new bub(this, (byte) 17));
        byte b = 2;
        this.Q0.setOnSelectListener(new it2(this, z, b));
        this.Q0.setOnSelectMultipleListener(new xu6(this, b));
        ci6 ci6Var = this.p2;
        if (ci6Var != null) {
            w52 w52Var = this.Q0.e;
            w52Var.B = ci6Var;
            w52Var.k0();
        }
        this.n.addView(this.Q0, mgf.e(-1, -1, j38.D1));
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
        bsb bsbVar;
        ivb ivbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        fs9 renderView;
        gvb gvbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.z1 != null) {
            return;
        }
        ivb ivbVar2 = this.b1;
        Pair<Integer, Integer> paintSize = ivbVar2.getPaintSize();
        bsb bsbVar2 = this.O1;
        Bitmap decodeFile = (bsbVar2 == null || !(bsbVar2.c || bsbVar2.g || this.L1 != null) || (file2 = bsbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        bsb bsbVar3 = this.O1;
        boolean z6 = false;
        if (bsbVar3 == null || (!(bsbVar3.c || bsbVar3.g || this.L1 != null) || (file = bsbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                gvb gvbVar2 = this.l0;
                int measuredWidth = gvbVar2.getMeasuredWidth();
                int measuredHeight = gvbVar2.getMeasuredHeight();
                bsbVar = this.O1;
                if (bsbVar != null || bsbVar.M) {
                    ivbVar = ivbVar2;
                    z2 = false;
                } else {
                    ivbVar = ivbVar2;
                    z2 = true;
                }
                File file3 = bsbVar != null ? null : bsbVar.L;
                if (bsbVar == null && bsbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (bsbVar != null || bsbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = ivbVar.getOrientation();
                bsb bsbVar4 = this.O1;
                ArrayList arrayList = bsbVar4 != null ? bsbVar4.T0 : null;
                s17 s17Var = new s17();
                g30 g30Var = this.w0;
                ivb ivbVar3 = this.b1;
                Activity activity = this.b;
                boolean z7 = z4;
                xub xubVar = new xub(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, bsbVar4, measuredWidth, measuredHeight, s17Var, this.v0, this.a, g30Var, ivbVar3);
                this.z1 = xubVar;
                bsb bsbVar5 = this.O1;
                xubVar.setHasAudio(bsbVar5 == null && bsbVar5.y != null);
                this.z1.setBlurManager(this.v0);
                this.r.addView(this.z1);
                renderView = this.z1.getRenderView();
                this.A1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    gvbVar = gvbVar2;
                    gvbVar.addView(this.A1);
                } else {
                    gvbVar = gvbVar2;
                }
                renderInputView = this.z1.getRenderInputView();
                this.B1 = renderInputView;
                if (renderInputView != null) {
                    gvbVar.addView(renderInputView);
                }
                textDimView = this.z1.getTextDimView();
                this.C1 = textDimView;
                if (textDimView != null) {
                    gvbVar.addView(textDimView);
                }
                entitiesView = this.z1.getEntitiesView();
                this.D1 = entitiesView;
                if (entitiesView != null) {
                    gvbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.z1.getSelectionEntitiesView();
                this.E1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    gvbVar.addView(selectionEntitiesView);
                }
                V();
                this.z1.setOnDoneButtonClickedListener(new bub(this, (byte) 13));
                this.z1.setOnCancelButtonClickedListener(new bub(this, (byte) 14));
                xub xubVar2 = this.z1;
                xubVar2.v0.setVisibility(0);
                xubVar2.s0.setVisibility(0);
                xubVar2.t0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        gvb gvbVar22 = this.l0;
        int measuredWidth2 = gvbVar22.getMeasuredWidth();
        int measuredHeight2 = gvbVar22.getMeasuredHeight();
        bsbVar = this.O1;
        if (bsbVar != null) {
        }
        ivbVar = ivbVar2;
        z2 = false;
        if (bsbVar != null) {
        }
        if (bsbVar == null) {
        }
        z3 = false;
        if (bsbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = ivbVar.getOrientation();
        bsb bsbVar42 = this.O1;
        ArrayList arrayList2 = bsbVar42 != null ? bsbVar42.T0 : null;
        s17 s17Var2 = new s17();
        g30 g30Var2 = this.w0;
        ivb ivbVar32 = this.b1;
        Activity activity2 = this.b;
        boolean z72 = z4;
        xub xubVar3 = new xub(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, bsbVar42, measuredWidth2, measuredHeight2, s17Var2, this.v0, this.a, g30Var2, ivbVar32);
        this.z1 = xubVar3;
        bsb bsbVar52 = this.O1;
        xubVar3.setHasAudio(bsbVar52 == null && bsbVar52.y != null);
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
        this.z1.setOnDoneButtonClickedListener(new bub(this, (byte) 13));
        this.z1.setOnCancelButtonClickedListener(new bub(this, (byte) 14));
        xub xubVar22 = this.z1;
        xubVar22.v0.setVisibility(0);
        xubVar22.s0.setVisibility(0);
        xubVar22.t0.setVisibility(0);
    }

    public final void u(boolean z) {
        lf1 lf1Var = this.G0;
        if (lf1Var != null) {
            lf1Var.f = null;
            Utilities.e.a((fg9) lf1Var.h);
            this.G0 = null;
            hvb hvbVar = this.E0;
            if (hvbVar != null) {
                hvbVar.c.b(null);
            }
        }
        hca hcaVar = this.H0;
        if (hcaVar != null) {
            hcaVar.J = null;
            hcaVar.K = null;
            hcaVar.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new bub(this, (byte) 9));
                return;
            }
            b0(new bub(this, (byte) 10));
            this.F0.destroy(true, null);
            cn.F2(this.F0);
            hvb hvbVar2 = this.E0;
            if (hvbVar2 != null) {
                hvbVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        p35 p35Var = this.Q0;
        if (p35Var == null) {
            return;
        }
        this.n.removeView(p35Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        g9b g9bVar = this.s2;
        if (g9bVar != null) {
            g9bVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        wp8 wp8Var = this.F1;
        if (wp8Var == null) {
            return;
        }
        wp8Var.b();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        gvb gvbVar = this.l0;
        if (textureView != null) {
            gvbVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        mp8 mp8Var = this.I1;
        if (mp8Var != null) {
            gvbVar.removeView(mp8Var);
            this.I1 = null;
        }
        op8 op8Var = this.J1;
        if (op8Var != null) {
            gvbVar.removeView(op8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        xub xubVar = this.z1;
        if (xubVar != null) {
            xubVar.v0.removeAllViews();
            xub xubVar2 = this.z1;
            kf1 kf1Var = xubVar2.Q1;
            if (kf1Var != null) {
                kf1Var.b.e();
                lf1 lf1Var = kf1Var.c;
                if (lf1Var != null) {
                    lf1Var.e();
                    kf1Var.c = null;
                }
            }
            xubVar2.s0.h();
            xubVar2.v0.setVisibility(8);
            xubVar2.u0.setVisibility(8);
            xubVar2.i0.postRunnable(new hz6((byte) 11));
            nd8 nd8Var = xubVar2.U1;
            if (nd8Var != null) {
                nd8Var.dismiss();
            }
            mr2 mr2Var = xubVar2.z1;
            if (mr2Var != null) {
                mr2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            fs9 fs9Var = this.A1;
            gvb gvbVar = this.l0;
            if (fs9Var != null) {
                gvbVar.removeView(fs9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                gvbVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                gvbVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                gvbVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                gvbVar.removeView(view4);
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
