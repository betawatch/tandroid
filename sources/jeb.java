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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class jeb implements ap7 {
    public static jeb G2;
    public jl2 A0;
    public View A1;
    public boolean A2;
    public final xdb B0;
    public View B1;
    public boolean B2;
    public odb C0;
    public ab8 C1;
    public boolean C2;
    public v09 D0;
    public final za8 D1;
    public tdb D2;
    public final g36 E;
    public final mw9 E0;
    public TextureView E1;
    public float E2;
    public ValueAnimator F;
    public final ewb F0;
    public ra8 F1;
    public ValueAnimator F2;
    public eeb G;
    public final fwb G0;
    public ta8 G1;
    public float H;
    public final ol2 H0;
    public File H1;
    public final RectF I;
    public final ewb I0;
    public ArrayList I1;
    public float J;
    public final nl2 J0;
    public ArrayList J1;
    public boolean K;
    public final ijc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public rab L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public wu4 N0;
    public long N1;
    public long O;
    public fr3 O0;
    public boolean O1;
    public boolean P;
    public final c89 P0;
    public int P1;
    public final on Q;
    public final d51 Q0;
    public boolean Q1;
    public Runnable R;
    public final gdb R0;
    public boolean R1;
    public dfc S;
    public final ll4 S0;
    public boolean S1;
    public int T;
    public final ll4 T0;
    public boolean T1;
    public int U;
    public final fh5 U0;
    public float U1;
    public int V;
    public final fh5 V0;
    public int V1;
    public boolean W;
    public final o6d W0;
    public boolean W1;
    public boolean X;
    public final jh5 X0;
    public boolean X1;
    public boolean Y;
    public final ydb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final g63 a;
    public int a0;
    public final avb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final zic b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final no8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final zdb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final fdb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final pq3 f1;
    public Runnable f2;
    public byte g0;
    public j49 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final m49 h1;
    public pbb h2;
    public final wdb i0;
    public j49 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final b81 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final jh5 l1;
    public boolean l2;
    public final wab m0;
    public final jh5 m1;
    public z56 m2;
    public final ieb n;
    public final FrameLayout n0;
    public final jh5 n1;
    public hp6 n2;
    public final ll4 o0;
    public final jh5 o1;
    public ValueAnimator o2;
    public final t4a p0;
    public final oo8 p1;
    public hsa p2;
    public final qoa q0;
    public final a8c q1;
    public Boolean q2;
    public final beb r;
    public ocb r0;
    public zb1 r1;
    public cdb r2;
    public final nl4 s;
    public final tl0 s0;
    public udb s1;
    public AnimatorSet s2;
    public final n00 t0;
    public vdb t1;
    public boolean t2;
    public final vs8 u0;
    public final avb u1;
    public int u2;
    public boolean v0;
    public final d51 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public ndb w1;
    public feb w2;
    public long x;
    public String x0;
    public xc9 x1;
    public boolean x2;
    public aeb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public tcb y2;
    public mcb z0;
    public View z1;
    public rl3 z2;

    public jeb(Activity activity, int i) {
        g63 g63Var = new g63();
        this.a = g63Var;
        this.x = 0L;
        this.I = new RectF();
        byte b = 1;
        this.N = true;
        this.Q = new on(null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new mcb();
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
        jdb jdbVar = new jdb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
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
        ieb iebVar = new ieb(this, activity);
        this.n = iebVar;
        bdb bdbVar = new bdb(this, b);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(iebVar, bdbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        nl4 nl4Var = new nl4(activity, windowManager, this.n, layoutParams);
        this.s = nl4Var;
        nl4Var.a(new rdb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        ieb iebVar2 = this.n;
        beb bebVar = new beb(this, activity);
        this.r = bebVar;
        iebVar2.addView(bebVar);
        beb bebVar2 = this.r;
        wdb wdbVar = new wdb(this, activity);
        this.i0 = wdbVar;
        bebVar2.addView(wdbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new tl0(this.i0);
        this.t0 = new n00();
        beb bebVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        bebVar3.addView(frameLayout);
        beb bebVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        bebVar4.addView(frameLayout2);
        beb bebVar5 = this.r;
        wab wabVar = new wab(b, activity, this);
        this.m0 = wabVar;
        bebVar5.addView(wabVar);
        byte b2 = 8;
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        beb bebVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        bebVar6.addView(frameLayout3);
        byte b3 = 15;
        w21.a(this.n, new oy(b3));
        xdb xdbVar = new xdb(this, activity, this.s0, this.r, g63Var);
        this.B0 = xdbVar;
        ieb iebVar3 = this.n;
        Objects.requireNonNull(iebVar3);
        byte b4 = 4;
        xdbVar.setCancelGestures(new ibb(iebVar3, b4));
        this.B0.setResetState(new tcb(this, (byte) 11));
        this.i0.addView(this.B0, que.e(-1, -1, ep7.D1));
        byte b5 = 12;
        this.B0.setOnClickListener(new wcb(this, b5));
        wdb wdbVar2 = this.i0;
        boolean z = this.K;
        wdbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        wdb wdbVar3 = this.i0;
        float M = gl.M(12.0f);
        xi xiVar = pkc.a;
        wdbVar3.setOutlineProvider(new nkc(0, M));
        this.i0.setClipToOutline(true);
        tcb tcbVar = new tcb(this, b5);
        za8 za8Var = new za8(activity);
        za8Var.a = new TextPaint(1);
        za8Var.b = new TextPaint(1);
        t43 t43Var = t43.h;
        za8Var.s = new lm(za8Var, 0L, 350L, t43Var);
        za8Var.J = new h58(za8Var, (byte) 7);
        za8Var.y = tcbVar;
        this.D1 = za8Var;
        ydb ydbVar = new ydb(this, activity, this.s0, this.t0);
        this.Y0 = ydbVar;
        ydbVar.setCollageView(this.B0);
        ydb ydbVar2 = this.Y0;
        byte b6 = 13;
        ydbVar2.w = new tcb(this, b6);
        ydbVar2.setOnTapListener(new tcb(this, (byte) 14));
        this.Y0.setVisibility(8);
        ydb ydbVar3 = this.Y0;
        ydbVar3.O = new tcb(this, b3);
        this.i0.addView(ydbVar3, que.e(-1, -1, ep7.D1));
        this.i0.addView(this.D1, que.e(-1, -1, ep7.D1));
        ieb iebVar4 = this.n;
        zdb zdbVar = new zdb(this, activity, iebVar4, iebVar4, this.r, g63Var, this.s0);
        this.d1 = zdbVar;
        zdbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new p0b(b4));
        w21.a(this.m0, new s10(this, (byte) 21));
        this.d1.setOnHeightUpdate(new vcb(this, (byte) 12));
        this.d1.setOnPeriodUpdate(new vcb(this, (byte) 3));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new vcb(this, b4));
        this.d1.setOnKeyboardOpen(new vcb(this, (byte) 5));
        vs8 vs8Var = new vs8(b6, activity, this);
        this.u0 = vs8Var;
        this.r.addView(vs8Var);
        avb avbVar = new avb(activity, this.r, this.i0, g63Var, this.s0);
        this.a1 = avbVar;
        avbVar.setOnTimelineClick(new tcb(this, b2));
        this.a1.setOnHeightChange(new tcb(this, (byte) 9));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, que.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        zic zicVar = new zic(activity);
        this.b1 = zicVar;
        zicVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, que.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, que.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, que.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        avb avbVar2 = new avb(activity, this.r, this.i0, g63Var, this.s0);
        this.u1 = avbVar2;
        avbVar2.Y0 = true;
        avbVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, que.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        fdb fdbVar = new fdb(this, activity, g63Var, this.s0);
        this.e1 = fdbVar;
        fdbVar.setVisibility(8);
        this.m0.addView(this.e1, que.e(-1, -2, 85));
        ll4 ll4Var = new ll4(activity);
        this.o0 = ll4Var;
        ll4Var.setContentDescription(sc6.M0(2131754874, null));
        ll4 ll4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ll4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        ll4 ll4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ll4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(pqb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new wcb(this, b));
        this.j0.addView(this.o0, que.e(56, 56, 51));
        this.s.a(this.o0);
        t4a t4aVar = new t4a(activity, i);
        this.p0 = t4aVar;
        t4aVar.a(false, false);
        this.p0.setOnClickListener(new sz8(this, activity, (byte) 27));
        this.j0.addView(this.p0, que.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        qoa qoaVar = new qoa(activity);
        this.q0 = qoaVar;
        qoaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(gl.o());
        this.q0.l(sc6.M0(2131746072, null), false);
        this.q0.getPaint().setShadowLayer(gl.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(gl.M(144.0f));
        this.j0.addView(this.q0, que.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, que.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        vcb vcbVar = new vcb(this, (byte) 6);
        ieb iebVar5 = this.n;
        pq3 pq3Var = new pq3(activity);
        pq3Var.x = true;
        pq3Var.y = true;
        pq3Var.h = vcbVar;
        pq3Var.a = i;
        pq3Var.b = iebVar5;
        pq3Var.setScaleType(scaleType);
        pq3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        pq3Var.setBackground(pqb.f0(553648127, 1, -1));
        pq3Var.setVisibility(8);
        pq3Var.setAlpha(0.0f);
        pq3Var.setOnClickListener(new vh3(pq3Var, b4));
        pq3Var.f = new li2(gl.M(18.0f), gl.M(2.0f), -1);
        pq3Var.d();
        this.f1 = pq3Var;
        jh5 jh5Var = new jh5(activity, 1);
        jh5Var.o(1.0f, -71.0f);
        jh5Var.d = 2000L;
        jh5Var.V = false;
        jh5Var.I.r(true, false);
        this.l1 = jh5Var;
        jh5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.l1, que.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        m49 m49Var = new m49(activity);
        this.h1 = m49Var;
        m49Var.setScaleType(scaleType);
        m49 m49Var2 = this.h1;
        rab rabVar = this.L1;
        m49Var2.setImageResource((rabVar == null || !rabVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(pqb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new wcb(this, (byte) 2));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        b81 b81Var = new b81(activity);
        this.k1 = b81Var;
        b81Var.setBackground(pqb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new wcb(this, (byte) 3));
        this.k0.addView(this.k1, que.r(46, 56, 53));
        this.k0.addView(this.h1, que.r(46, 56, 53));
        this.k0.addView(this.f1, que.e(46, 56, 53));
        ewb ewbVar = new ewb(activity);
        this.F0 = ewbVar;
        ewbVar.setBackground(pqb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new wcb(this, b4));
        this.F0.setOnLongClickListener(new ys(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, que.e(56, 56, 53));
        fwb fwbVar = new fwb(activity);
        this.G0 = fwbVar;
        fwbVar.setContentDescription(sc6.M0(2131754882, null));
        this.G0.setOnClickListener(new wcb(this, (byte) 5));
        boolean g0 = ks3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, que.e(56, 56, 53));
        ol2 ol2Var = new ol2(activity);
        this.H0 = ol2Var;
        ol2Var.setContentDescription(sc6.M0(2131754891, null));
        this.H0.setBackground(pqb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (jl2) jl2.a().get(6);
        }
        this.H0.setOnClickListener(new wcb(this, (byte) 6));
        this.H0.a(new kl2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, que.e(56, 56, 53));
        ewb ewbVar2 = new ewb(activity);
        this.I0 = ewbVar2;
        ewbVar2.setContentDescription(sc6.M0(2131754890, null));
        this.I0.setBackground(pqb.f0(553648127, 1, -1));
        this.I0.a(new kl2(new jl2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new wcb(this, (byte) 7));
        this.s.a(this.I0);
        this.j0.addView(this.I0, que.e(56, 56, 53));
        nl2 nl2Var = new nl2(activity, this.s);
        this.J0 = nl2Var;
        nl2Var.a.y0(6);
        this.J0.setSelected((jl2) null);
        this.J0.setOnLayoutClick(new vcb(this, (byte) 7));
        this.j0.addView(this.J0, que.e(-1, 56, 53));
        jh5 jh5Var2 = new jh5(activity, 1);
        jh5Var2.o(1.0f, -20.0f);
        jh5Var2.d = 5000L;
        jh5Var2.j(true);
        jh5Var2.u(sc6.M0(2131744362, null));
        jh5Var2.r0 = new bva(b4);
        this.m1 = jh5Var2;
        jh5Var2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.m1, que.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        jh5 jh5Var3 = new jh5(activity, 2);
        jh5Var3.o(0.0f, 28.0f);
        jh5Var3.d = 5000L;
        jh5Var3.q(true);
        this.n1 = jh5Var3;
        this.j0.addView(jh5Var3, que.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        jh5 jh5Var4 = new jh5(activity, 1);
        jh5Var4.o(1.0f, -20.0f);
        jh5Var4.d = 5000L;
        jh5Var4.u(sc6.M0(2131744350, null));
        this.o1 = jh5Var4;
        jh5Var4.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.o1, que.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ijc ijcVar = new ijc(activity);
        Paint paint = new Paint(1);
        ijcVar.a = paint;
        Paint paint2 = new Paint(1);
        ijcVar.b = paint2;
        ijcVar.e = new lm(ijcVar, 0L, 250L, t43Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        gn gnVar = new gn(false, true, true);
        ijcVar.c = gnVar;
        gnVar.n(0.3f, 250L, t43Var);
        gnVar.w(gl.M(13.0f));
        gnVar.u(-1);
        gnVar.x(gl.o());
        gnVar.setCallback(ijcVar);
        gnVar.b = 1;
        ijcVar.a(0L, false);
        this.K0 = ijcVar;
        i0(false, false);
        this.j0.addView(this.K0, que.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R(0);
        c89 c89Var = new c89(activity);
        this.P0 = c89Var;
        c89Var.setDelegate(jdbVar);
        c89 c89Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        c89Var2.o0 = -1.0f;
        c89Var2.p0 = z2;
        c89Var2.invalidate();
        this.l0.addView(this.P0, que.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        d51 d51Var = new d51(g63Var, activity, true);
        this.Q0 = d51Var;
        d51Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(sc6.M0(2131748534, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, que.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new wcb(this, (byte) 8));
        jh5 jh5Var5 = new jh5(activity, 3);
        jh5Var5.q(true);
        jh5Var5.u(sc6.M0(2131744360, null));
        jh5Var5.h = gl.M(320.0f);
        jh5Var5.d = 5000L;
        jh5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = jh5Var5;
        this.l0.addView(jh5Var5, que.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        o6d o6dVar = new o6d(activity);
        this.W0 = o6dVar;
        o6dVar.N = false;
        o6dVar.setAlpha(0.0f);
        this.l0.addView(this.W0, que.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new bdb(this, (byte) 4));
        o6d o6dVar2 = this.W0;
        this.U1 = 0.0f;
        o6dVar2.b(false, 0.0f);
        mw9 mw9Var = new mw9(activity, i, new tcb(this, (byte) 10));
        this.E0 = mw9Var;
        mw9Var.c = new vcb(this, (byte) 8);
        this.l0.addView(mw9Var, que.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        gdb gdbVar = new gdb(this, activity);
        this.R0 = gdbVar;
        gdbVar.setOnSwitchModeListener(new vcb(this, (byte) 9));
        this.R0.setOnSwitchingModeListener(new vcb(this, (byte) 10));
        this.n0.addView(this.R0, que.e(-1, 48, 55));
        this.s.a(this.R0);
        ll4 ll4Var4 = new ll4(activity);
        this.S0 = ll4Var4;
        ll4Var4.setContentDescription(sc6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(pqb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, que.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new wcb(this, (byte) 9));
        ll4 ll4Var5 = new ll4(activity);
        this.T0 = ll4Var5;
        ll4Var5.setContentDescription(sc6.M0(2131748536, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(pqb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, que.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new wcb(this, (byte) 10));
        fh5 fh5Var = new fh5(activity);
        this.U0 = fh5Var;
        this.n0.addView(fh5Var, que.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        fh5 fh5Var2 = new fh5(activity);
        this.V0 = fh5Var2;
        fh5Var2.a.t(sc6.M0(2131744349, null), false, true);
        fh5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, que.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        d51 d51Var2 = new d51(g63Var, activity, true);
        d51Var2.setRoundRadius(24);
        this.v1 = d51Var2;
        d51Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(sc6.M0(2131744335, null), false, true);
        byte b7 = 11;
        this.v1.setOnClickListener(new wcb(this, b7));
        this.n0.addView(this.v1, que.d(-1, 48.0f, ep7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        no8 no8Var = new no8(activity);
        no8Var.b = new ArrayList();
        no8Var.e = true;
        no8Var.h = true;
        View view = new View(activity);
        no8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        no8Var.addView(view, que.e(-1, -1, ep7.D1));
        no8Var.a(0, R.drawable.media_draw, sc6.M0(2131754809, null));
        no8Var.a(2, R.drawable.msg_photo_sticker, sc6.M0(2131754751, null));
        no8Var.a(1, R.drawable.msg_photo_text2, sc6.M0(2131754802, null));
        no8Var.a(3, R.drawable.media_crop, sc6.M0(2131751656, null));
        no8Var.a(4, R.drawable.msg_photo_settings, sc6.M0(2131754806, null));
        String M0 = sc6.M0(2131745360, null);
        no8Var.d = M0;
        no8Var.e = true;
        mo8 mo8Var = new mo8(no8Var, activity, M0, true);
        no8Var.c = mo8Var;
        mo8Var.setContentDescription(sc6.M0(2131745360, null));
        no8Var.addView(no8Var.c, que.c(-2.0f, -2));
        no8Var.e();
        this.c1 = no8Var;
        no8Var.setVisibility(8);
        this.c1.setOnClickListener(new vcb(this, b7));
        this.n0.addView(this.c1, que.e(-1, 52, 23));
        a8c a8cVar = new a8c(activity);
        this.q1 = a8cVar;
        a8cVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, que.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        oo8 oo8Var = new oo8(activity, i, g63Var);
        this.p1 = oo8Var;
        this.i0.addView(oo8Var, que.e(-1, -1, ep7.D1));
        m0(false);
    }

    public static jeb D(Activity activity, int i) {
        jeb jebVar = G2;
        if (jebVar != null && (jebVar.b != activity || jebVar.c != i)) {
            jebVar.p(false);
            jebVar = null;
            G2 = null;
        }
        if (jebVar != null) {
            return jebVar;
        }
        jeb jebVar2 = new jeb(activity, i);
        G2 = jebVar2;
        return jebVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = b00.e(context, R.drawable.story_camera);
        int M = gl.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new sdb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        jeb jebVar = G2;
        if (jebVar != null) {
            jebVar.p(false);
        }
        G2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        rab rabVar = this.L1;
        if (rabVar != null) {
            return rabVar.r();
        }
        return 1;
    }

    public final String B() {
        odb odbVar = this.C0;
        if (odbVar == null || odbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.v2.get(this.u2);
    }

    public final fr3 C() {
        if (this.O0 == null) {
            fr3 fr3Var = new fr3(this.b);
            this.O0 = fr3Var;
            this.l0.addView(fr3Var, que.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        odb odbVar = this.C0;
        if (odbVar == null || odbVar.getCameraSession() == null) {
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
            j49 j49Var = new j49(R.raw.sun_outline, gl.M(28.0f), gl.M(28.0f), true, null);
            this.i1 = j49Var;
            j49Var.h = true;
            rab rabVar = this.L1;
            byte b = 0;
            if (rabVar == null || !rabVar.y0) {
                j49Var.K(0);
                this.i1.H(0);
            } else {
                j49Var.H(35);
                this.i1.K(36);
            }
            this.i1.a0 = true;
            int v0 = pqb.v0(pqb.J9, this.a);
            this.i1.L(v0, "Sunny");
            this.i1.L(v0, "Path 6");
            this.i1.L(v0, "Path");
            this.i1.L(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(pqb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new wcb(this, b));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, que.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        ndb ndbVar = this.w1;
        if (ndbVar == null) {
            return;
        }
        this.w2 = null;
        ndbVar.getTopLayout().setAlpha(0.0f);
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
        wu4 wu4Var;
        if (this.X || (wu4Var = this.N0) == null) {
            return false;
        }
        return wu4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) gl.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + gl.m)));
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
        rab rabVar;
        rab rabVar2;
        d51 d51Var;
        qoa qoaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        rab rabVar3;
        rab rabVar4;
        rab rabVar5;
        rab rabVar6;
        odb odbVar;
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
        no8 no8Var = this.c1;
        if (no8Var != null) {
            no8Var.b(i == 1, z);
        }
        nl2 nl2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !nl2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !nl2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || nl2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        xdb xdbVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (odbVar = this.C0) == null || !odbVar.a || nl2Var.e || xdbVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || nl2Var.e) ? false : true, z);
        m0(z);
        pq3 pq3Var = this.f1;
        b81 b81Var = this.k1;
        m49 m49Var = this.h1;
        avb avbVar = this.u1;
        avb avbVar2 = this.a1;
        d51 d51Var2 = this.v1;
        qoa qoaVar2 = this.q0;
        zdb zdbVar = this.d1;
        fh5 fh5Var = this.V0;
        fh5 fh5Var2 = this.U0;
        mw9 mw9Var = this.E0;
        ydb ydbVar = this.Y0;
        wab wabVar = this.m0;
        gdb gdbVar = this.R0;
        c89 c89Var = this.P0;
        if (!z) {
            odb odbVar2 = this.C0;
            if (odbVar2 != null) {
                odbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            ydbVar.setAlpha(((i != 1 || xdbVar.i()) && i != 2) ? 0.0f : 1.0f);
            xdbVar.setAlpha((i == 0 || (i == 1 && xdbVar.i())) ? 1.0f : 0.0f);
            c89Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            c89Var.setTranslationY(i == 0 ? 0.0f : gl.M(16.0f));
            mw9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            gdbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            gdbVar.setTranslationY((i != 0 || H()) ? gl.M(16.0f) : 0.0f);
            fh5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            fh5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            wabVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            wabVar.setTranslationY((i == 1 || i == 2) ? 0.0f : gl.M(12.0f));
            zdbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            m49Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            b81Var.setAlpha((i != 1 || (this.P1 != 1 && ((rabVar2 = this.L1) == null || TextUtils.isEmpty(rabVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            pq3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (rabVar = this.L1) != null && rabVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            avbVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            avbVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            qoaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            d51Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        odb odbVar3 = this.C0;
        if (odbVar3 != null) {
            d51Var = d51Var2;
            qoaVar = qoaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(odbVar3, (Property<odb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            d51Var = d51Var2;
            qoaVar = qoaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || xdbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(ydbVar, (Property<ydb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && xdbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(xdbVar, (Property<xdb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(c89Var, (Property<c89, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : gl.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(c89Var, (Property<c89, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(mw9Var, (Property<mw9, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(gdbVar, (Property<gdb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(gdbVar, (Property<gdb, Float>) property2, (i != 0 || H()) ? gl.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(fh5Var2, (Property<fh5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(fh5Var, (Property<fh5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(wabVar, (Property<wab, Float>) property, ((i == 1 && ((rabVar6 = this.L1) == null || rabVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((rabVar5 = this.L1) == null || rabVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = gl.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(wabVar, (Property<wab, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(zdbVar, (Property<zdb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(qoaVar, (Property<qoa, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(d51Var, (Property<d51, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(avbVar2, (Property<avb, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(avbVar, (Property<avb, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(m49Var, (Property<m49, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property, (i == 1 || (this.P1 != 1 && ((rabVar4 = this.L1) == null || TextUtils.isEmpty(rabVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(pq3Var, (Property<pq3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (rabVar3 = this.L1) != null && rabVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<o6d, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new kdb(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(t43.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(wabVar, (Property<wab, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(zdbVar, (Property<zdb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(qoaVar, (Property<qoa, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(d51Var, (Property<d51, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(avbVar2, (Property<avb, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(avbVar, (Property<avb, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(m49Var, (Property<m49, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property, (i == 1 || (this.P1 != 1 && ((rabVar4 = this.L1) == null || TextUtils.isEmpty(rabVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(pq3Var, (Property<pq3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<o6d, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new kdb(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(t43.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        pbb pbbVar = this.h2;
        if (pbbVar != null) {
            gl.r(pbbVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new pbb((Object) this, (Object) runnable, (byte) 3);
        ydb ydbVar = this.Y0;
        ydbVar.setAlpha(0.0f);
        ydbVar.setVisibility(0);
        ydbVar.n(this.L1, this.h2, j);
        ydbVar.q(this.L1, false);
        gl.e3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        rab rabVar;
        rab rabVar2;
        rab rabVar3;
        ndb ndbVar;
        rab rabVar4;
        ndb ndbVar2;
        ndb ndbVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            zdb zdbVar = this.d1;
            if (zdbVar != null && zdbVar.O1) {
                zdbVar.N1 = false;
                zdbVar.z(false, false);
                return false;
            }
            if (this.R1) {
                c89 c89Var = this.P0;
                if (c89Var.s0) {
                    c89Var.s0 = false;
                    c89Var.w0 = SystemClock.elapsedRealtime();
                    c89Var.v0 = true;
                    ((jdb) c89Var.a).e(false);
                    c89Var.K.c(false);
                    c89Var.L.c(false);
                    c89Var.M.c(false);
                    c89Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !zdbVar.p()) {
                fdb fdbVar = this.e1;
                if (fdbVar.N) {
                    fdbVar.d(false, true);
                    return false;
                }
                wu4 wu4Var = this.N0;
                if (wu4Var != null) {
                    r7 r7Var = wu4Var.H;
                    if (r7Var == null || !r7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = r7Var.getSearchField();
                    if (wu4Var.w.c()) {
                        gl.u1(searchField);
                        return false;
                    }
                    wu4Var.y.C(r7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (ndbVar3 = this.w1) == null || !ndbVar3.x0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    xdb xdbVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = xdbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((sl2) obj).n != null) {
                                xdbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((rabVar2 = this.L1) == null || (!rabVar2.n && !rabVar2.u)) && !this.v0)) {
                        if (rabVar2 != null && rabVar2.g && ((ndbVar2 = this.w1) == null || !ndbVar2.r0())) {
                            rab rabVar5 = this.L1;
                            if (!rabVar5.j) {
                            }
                        }
                        ndb ndbVar4 = this.w1;
                        if (ndbVar4 == null || !ndbVar4.x0()) {
                            if (this.w0 == 0 && (((this.M1 && !xdbVar.i() && (((ndbVar = this.w1) == null || !ndbVar.r0()) && ((rabVar4 = this.L1) == null || rabVar4.Z0 == null))) || !this.c1.h) && (((rabVar3 = this.L1) == null || !rabVar3.g || (!rabVar3.n && !rabVar3.u)) && !this.v0 && (rabVar3 == null || !rabVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            g63 g63Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g63Var, this.b);
                            String M0 = sc6.M0(2131751362, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            hdVar.U = sc6.M0(2131746997, null);
                            rab rabVar6 = this.L1;
                            if (rabVar6 != null && !rabVar6.g && !rabVar6.o) {
                                alertDialog$Builder.h(sc6.M0(rabVar6.c ? 2131744299 : 2131744131, null), new bdb(this, (byte) 7));
                            }
                            rab rabVar7 = this.L1;
                            alertDialog$Builder.j(sc6.M0((rabVar7 == null || !rabVar7.c || rabVar7.g) ? 2131751363 : 2131744332, null), new bdb(this, (byte) 8));
                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                            hdVar.show();
                            View c = hdVar.c(-1);
                            if (c instanceof TextView) {
                                int i2 = pqb.q7;
                                nrb.X((TextView) c, i2, g63Var);
                                hf0 Y = pqb.Y(en2.o(pqb.v0(i2, g63Var), 51), 6, 6);
                                jrb g = nrb.g(i2, 51);
                                c.setBackground(Y);
                                nrb.j(c, Y, null, g, g63Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (rabVar = this.L1) == null || rabVar.b0) {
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
        c89 c89Var = this.P0;
        if (i == 0) {
            u(false);
            c89Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        zdb zdbVar = this.d1;
        wab wabVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            wabVar.setVisibility(i2 == 1 ? 0 : 8);
            zdbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        zic zicVar = this.b1;
        ydb ydbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            wabVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ydbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            a8c a8cVar = this.q1;
            a8cVar.setAlpha(0.0f);
            a8cVar.setVisibility(8);
            zicVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        za8 za8Var = this.D1;
        if (i2 == 1) {
            rab rabVar = this.L1;
            if (rabVar == null || !rabVar.n) {
                t();
                G();
            }
            if (za8Var != null) {
                za8Var.setAllowTouch(false);
            }
            ydbVar.x(2, false);
            ydbVar.x(3, false);
            ydbVar.x(4, false);
            ydbVar.x(5, false);
            ydbVar.x(7, false);
            rab rabVar2 = this.L1;
            j = 0;
            zicVar.setVisibility((rabVar2 == null || rabVar2.h0 < 30000) ? 8 : 0);
            wabVar.setAlpha(1.0f);
            wabVar.setTranslationY(0.0f);
            rab rabVar3 = this.L1;
            zdbVar.setVisibility((rabVar3 == null || rabVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            fr3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            ih3 ih3Var = C.h;
            if (ih3Var != null) {
                gl.r(ih3Var);
            }
            ih3 ih3Var2 = new ih3(C, (byte) 17);
            C.h = ih3Var2;
            gl.e3(ih3Var2, 3500L);
            c89Var.h();
        }
        this.W1 = false;
        if (za8Var != null) {
            za8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (zdbVar != null) {
            zdbVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            ot6.d0(i4).D(0);
            ot6.d0(i4).Y0(false, true, false, 0);
            ot6.d0(i4).Y0(false, true, false, 2);
            s8b O1 = ce7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            ce7.s1(i4).O1().T();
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
        xdb xdbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        rab rabVar;
        boolean z;
        String str2;
        gv5 gv5Var;
        boolean z2;
        rab rabVar2;
        boolean z3;
        CharSequence charSequence2;
        boolean z4;
        rab rabVar3;
        boolean z5;
        wx n;
        rab rabVar4;
        bhc textureView;
        rab rabVar5;
        xdb xdbVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            c89 c89Var = this.P0;
            c89Var.setVisibility(0);
            if (c89Var != null) {
                c89Var.g(false);
            }
            this.R0.setVisibility(0);
            o6d o6dVar = this.W0;
            o6dVar.setVisibility(0);
            o6dVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            rab rabVar6 = this.L1;
            if (rabVar6 != null) {
                rabVar6.i(false);
                this.L1 = null;
            }
            if (xdbVar2 != null) {
                xdbVar2.b();
                c89Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new tcb(this, (byte) 16));
            fr3 fr3Var = this.O0;
            if (fr3Var != null) {
                fr3Var.setVisibility(8);
            }
            this.X0.f(true);
            jh5 jh5Var = this.m1;
            if (jh5Var != null) {
                jh5Var.f(true);
            }
        }
        avb avbVar = this.a1;
        wab wabVar = this.m0;
        m49 m49Var = this.h1;
        no8 no8Var = this.c1;
        ydb ydbVar = this.Y0;
        zdb zdbVar = this.d1;
        qoa qoaVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            rab rabVar7 = i2 == 1 ? this.L1 : null;
            pq3 pq3Var = this.f1;
            pq3Var.setEntry(rabVar7);
            int i5 = this.P1;
            xdbVar = xdbVar2;
            b81 b81Var = this.k1;
            if (i5 == 1) {
                m49Var.setVisibility(0);
                rab rabVar8 = this.L1;
                f0(rabVar8 != null && rabVar8.Y, false);
                b81Var.setVisibility(0);
                ydbVar.x(-9982, false);
                ((oh8) b81Var.c).a(ydbVar.j(), false);
                qoaVar.setRightPadding(gl.M(144.0f));
                r8 = 0;
            } else {
                rab rabVar9 = this.L1;
                if (rabVar9 == null || TextUtils.isEmpty(rabVar9.y)) {
                    r8 = 0;
                    qoaVar.setRightPadding(gl.M(48.0f));
                } else {
                    m49Var.setVisibility(8);
                    r8 = 0;
                    b81Var.setVisibility(0);
                    ((oh8) b81Var.c).a(true, false);
                    qoaVar.setRightPadding(gl.M(48.0f));
                }
            }
            pq3Var.setVisibility(r8);
            rab rabVar10 = this.L1;
            if (rabVar10 == null || !rabVar10.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            no8Var.setVisibility(r8);
            ydbVar.setVisibility(r8);
            rab rabVar11 = this.L1;
            zdbVar.setVisibility(((rabVar11 == null || rabVar11.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            rab rabVar12 = this.L1;
            layoutParams.bottomMargin = gl.M(((rabVar12 == null || rabVar12.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            wabVar.setVisibility(0);
            wabVar.clearFocus();
            rab rabVar13 = this.L1;
            zdbVar.A(rabVar13 == null ? 86400 : rabVar13.I0, false);
            zdbVar.setPeriodVisible(!ce7.s1(i4).M3() && ((rabVar = this.L1) == null || !rabVar.g));
            rab rabVar14 = this.L1;
            zdbVar.setHasRoundVideo((rabVar14 == null || rabVar14.o0 == null) ? false : true);
            if (zdbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                rab rabVar15 = this.L1;
                if (rabVar15 == null || !rabVar15.n) {
                    i3 = i4;
                    charSequence = "";
                    zdbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = rabVar15.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = cec.r(ce7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        rab rabVar16 = this.L1;
                        append = new SpannableStringBuilder(y57.g6()).append((CharSequence) " ").append((CharSequence) r);
                        rabVar16.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = ce7.s1(i4).M0(Long.valueOf(-fg3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        rab rabVar17 = this.L1;
                        append = new SpannableStringBuilder(y57.g6()).append((CharSequence) " ").append(charSequence3);
                        rabVar17.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(sc6.M0(2131744384, null));
                        i3 = i4;
                        spannableString.setSpan(new t47((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    zdbVar.v(append, str);
                }
            }
            rab rabVar18 = this.L1;
            boolean z6 = (rabVar18 != null && rabVar18.v() && this.L1.t()) ? false : true;
            boolean z7 = avbVar.k0;
            avbVar.k0 = z6;
            avbVar.j0.f(z6, true);
            avbVar.invalidate();
        } else {
            xdbVar = xdbVar2;
            i3 = i4;
            charSequence = "";
        }
        d51 d51Var = this.v1;
        avb avbVar2 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            qoaVar.setVisibility(0);
            avbVar2.setVisibility(0);
            rab rabVar19 = this.L1;
            if (rabVar19 == null || !rabVar19.b0) {
                str2 = null;
            } else {
                str2 = null;
                qoaVar.l(sc6.M0(2131746074, null), false);
            }
            wabVar.setVisibility(0);
            d51Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            qoaVar.l(sc6.M0(2131746074, str2), z);
        }
        fdb fdbVar = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            rab rabVar20 = this.L1;
            boolean z8 = (rabVar20 == null || rabVar20.J0 == 0) ? false : true;
            boolean z9 = rabVar20 != null && rabVar20.g;
            String M02 = sc6.M0(z9 ? 2131751311 : z8 ? 2131743451 : 2131747973, null);
            boolean z10 = !z8;
            boolean z11 = z9;
            if (TextUtils.equals(M02, no8Var.d) && z10 == no8Var.e) {
                z3 = z8;
            } else {
                no8Var.removeView(no8Var.c);
                z3 = z8;
                Context context = no8Var.getContext();
                no8Var.d = M02;
                no8Var.e = z10;
                mo8 mo8Var = new mo8(no8Var, context, M02, z10);
                no8Var.c = mo8Var;
                mo8Var.setContentDescription(M02);
                no8Var.addView(no8Var.c, que.c(-2.0f, -2));
                no8Var.e();
            }
            avbVar2.setVisibility(8);
            d51Var.setVisibility(8);
            if (!this.i2) {
                rab rabVar21 = this.L1;
                if (rabVar21 == null || !rabVar21.u) {
                    ydbVar.set(rabVar21);
                } else {
                    ydbVar.l(rabVar21);
                }
            }
            this.i2 = false;
            zdbVar.f.getEditText().setOnPremiumMenuLockClickListener(ce7.s1(i3).l5() ? null : new tcb(this, (byte) 17));
            fdbVar.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                fdbVar.d(false, false);
                fdbVar.c = arrayList;
                fdbVar.d = arrayList2;
                fdbVar.e = arrayList3;
                fdbVar.x = new enb(Integer.toString(arrayList.size()), 20.0f, gl.o1("fonts/num.otf"));
                fdbVar.L = new enb(sc6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                fdbVar.b.g3.O(false);
                fdbVar.setSelected(this.I1.indexOf(this.L1));
            }
            avbVar.setMaxCount((z3 || z11 || this.I1 != null || ((rabVar5 = this.L1) != null && (rabVar5.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                rab rabVar22 = this.L1;
                if (rabVar22 == null || !(rabVar22.c || rabVar22.g || this.v0)) {
                    zdbVar.W = true;
                    charSequence2 = charSequence;
                    zdbVar.f.setText(charSequence2);
                    rab rabVar23 = this.L1;
                    no8Var.d(4, rabVar23 != null || ((!rabVar23.u || rabVar23.K) && !rabVar23.v()));
                    boolean z12 = g11.a;
                    no8Var.d(3, false);
                    if (!this.O1 && !zdbVar.o()) {
                        s8b O1 = ce7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((rabVar4 = this.L1) != null && (rabVar4.g || rabVar4.J0 != 0))) {
                            z4 = true;
                            no8Var.setShareEnabled(z4);
                            rab rabVar24 = this.L1;
                            m49Var.setImageResource((rabVar24 == null && rabVar24.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            ydbVar.setVisibility(0);
                            avbVar.setVisibility(0);
                            qoaVar.setVisibility(0);
                            qoaVar.setTranslationX(0.0f);
                            rabVar3 = this.L1;
                            if (rabVar3 == null) {
                                if (rabVar3.J0 != 0) {
                                    qoaVar.l(charSequence2, false);
                                } else if (rabVar3.g) {
                                    gv5Var = null;
                                    qoaVar.l(sc6.M0(2131746073, null), false);
                                    z2 = true;
                                } else if (rabVar3.u) {
                                    qoaVar.l(sc6.M0(2131746071, null), false);
                                } else if (rabVar3.n) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    int i7 = i3;
                                    gc0 gc0Var = new gc0(32.0f, i7, qoaVar);
                                    qoaVar.setTranslationX(-gl.M(6.0f));
                                    SpannableString spannableString2 = new SpannableString("a");
                                    spannableString2.setSpan(gc0Var, 0, 1, 33);
                                    if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                        TLRPC.User X1 = ce7.s1(i7).X1(Long.valueOf(this.L1.q.user_id));
                                        gc0Var.e(X1);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append((CharSequence) cec.r(X1));
                                    } else {
                                        TLRPC.Chat M03 = ce7.s1(i7).M0(Long.valueOf(-fg3.n(this.L1.q)));
                                        gc0Var.b(M03);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                    }
                                    qoaVar.l(spannableStringBuilder, false);
                                } else {
                                    z5 = false;
                                }
                                z2 = true;
                                gv5Var = null;
                            } else {
                                z5 = false;
                            }
                            gv5Var = null;
                            qoaVar.l(sc6.M0(2131746072, null), z5);
                            z2 = true;
                        }
                    }
                    z4 = false;
                    no8Var.setShareEnabled(z4);
                    rab rabVar242 = this.L1;
                    m49Var.setImageResource((rabVar242 == null && rabVar242.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    ydbVar.setVisibility(0);
                    avbVar.setVisibility(0);
                    qoaVar.setVisibility(0);
                    qoaVar.setTranslationX(0.0f);
                    rabVar3 = this.L1;
                    if (rabVar3 == null) {
                    }
                    gv5Var = null;
                    qoaVar.l(sc6.M0(2131746072, null), z5);
                    z2 = true;
                } else {
                    if (rabVar22.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    rab rabVar25 = this.L1;
                    if (rabVar25.K && rabVar25.a1 != null && (textureView = ydbVar.getTextureView()) != null) {
                        textureView.setDelegate(new bdb(this, (byte) 6));
                    }
                    zdbVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            rab rabVar232 = this.L1;
            no8Var.d(4, rabVar232 != null || ((!rabVar232.u || rabVar232.K) && !rabVar232.v()));
            boolean z122 = g11.a;
            no8Var.d(3, false);
            if (!this.O1) {
                s8b O12 = ce7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z4 = true;
                no8Var.setShareEnabled(z4);
                rab rabVar2422 = this.L1;
                m49Var.setImageResource((rabVar2422 == null && rabVar2422.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                ydbVar.setVisibility(0);
                avbVar.setVisibility(0);
                qoaVar.setVisibility(0);
                qoaVar.setTranslationX(0.0f);
                rabVar3 = this.L1;
                if (rabVar3 == null) {
                }
                gv5Var = null;
                qoaVar.l(sc6.M0(2131746072, null), z5);
                z2 = true;
            }
            z4 = false;
            no8Var.setShareEnabled(z4);
            rab rabVar24222 = this.L1;
            m49Var.setImageResource((rabVar24222 == null && rabVar24222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            ydbVar.setVisibility(0);
            avbVar.setVisibility(0);
            qoaVar.setVisibility(0);
            qoaVar.setTranslationX(0.0f);
            rabVar3 = this.L1;
            if (rabVar3 == null) {
            }
            gv5Var = null;
            qoaVar.l(sc6.M0(2131746072, null), z5);
            z2 = true;
        } else {
            gv5Var = null;
            z2 = true;
        }
        if (i == z2) {
            gv5 gv5Var2 = zdbVar.V0;
            if (gv5Var2 != null) {
                gv5Var2.v();
                zdbVar.V0 = gv5Var;
            }
            this.l1.f(z2);
            if (fdbVar.N) {
                fdbVar.d(false, z2);
            }
        }
        if (i2 == 2 && (rabVar2 = this.L1) != null) {
            long j = rabVar2.e0;
            if (j < 0) {
                rabVar2.e0 = 0L;
                j = 0;
            }
            this.N1 = j;
            long duration = ydbVar.getDuration() < 100 ? this.L1.h0 : ydbVar.getDuration();
            rab rabVar26 = this.L1;
            if (rabVar26.h0 <= 0) {
                rabVar26.h0 = duration;
            }
            File file = rabVar26.Z0;
            if (file == null) {
                file = rabVar26.L;
            }
            String absolutePath = file.getAbsolutePath();
            rab rabVar27 = this.L1;
            this.u1.o(false, absolutePath, rabVar27.h0, rabVar27.P);
            rab rabVar28 = this.L1;
            float f = duration;
            long j2 = (long) (rabVar28.Z * f);
            long j3 = (long) (rabVar28.a0 * f);
            avbVar2.a1 = j2;
            avbVar2.b1 = j3;
            vub vubVar = avbVar2.h;
            byte b = 1;
            if (vubVar != null) {
                vubVar.a(true);
            }
            bbb bbbVar = new bbb(this, b);
            avbVar2.setDelegate(new t29(bbbVar, (byte) 14));
            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
            avbVar2.setVideoLeft(max);
            avbVar2.setVideoRight(0.04f + max);
            bbbVar.a(Boolean.TRUE, Float.valueOf(max));
        }
        za8 za8Var = this.D1;
        if (za8Var != null) {
            za8Var.setAllowTouch(false);
        }
        jh5 jh5Var2 = this.n1;
        if (jh5Var2 != null) {
            jh5Var2.f(true);
        }
        w21.e();
        if (zdbVar != null) {
            mb1 mb1Var = zdbVar.f;
            mb1Var.d();
            mb1Var.k(true);
            zdbVar.e0 = true;
        }
        if (ydbVar != 0) {
            ydbVar.x(8, i2 != 1);
        }
        ndb ndbVar = this.w1;
        if (ndbVar != null) {
            ndbVar.setCoverPreview(i2 != 1);
        }
        jh5 jh5Var3 = this.o1;
        if (jh5Var3 != null) {
            jh5Var3.f(true);
        }
        xdbVar.setPreview(i2 == 1 && xdbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            wdb wdbVar = this.i0;
            wdbVar.setAlpha(1.0f);
            wdbVar.setTranslationX(0.0f);
            wdbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        tcb tcbVar = this.y2;
        if (tcbVar != null) {
            tcbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        rab rabVar = this.L1;
        if (rabVar != null) {
            if (rabVar.n) {
                t();
                G();
                r();
            } else if (rabVar.u) {
                if (rabVar.K) {
                    this.Y0.t(rabVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        vc9 vc9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new tcb(this, (byte) 5);
            }
        }
        zdb zdbVar = this.d1;
        if (zdbVar != null) {
            zdbVar.f.s();
        }
        c89 c89Var = this.P0;
        if (c89Var != null) {
            c89Var.h();
        }
        byte b = 1;
        oo8 oo8Var = this.p1;
        if (oo8Var != null) {
            s8b O1 = ce7.s1(oo8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(pdc.h(O1.a).n);
            oo8Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            oo8Var.c.invalidate();
        }
        ndb ndbVar = this.w1;
        if (ndbVar != null && (vc9Var = ndbVar.y0.d) != null) {
            vc9Var.postRunnable(vc9Var.x);
        }
        ydb ydbVar = this.Y0;
        if (ydbVar != null) {
            ydbVar.x(0, false);
        }
        kr3 kr3Var = ce7.s1(this.c).O1().w;
        if (kr3Var.c || kr3Var.d) {
            return;
        }
        kr3Var.d = true;
        gr3 gr3Var = new gr3(kr3Var, b);
        rg7 a0 = rg7.a0(kr3Var.a);
        a0.a.c(new hb7((Object) a0, z, (Object) gr3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        ndb ndbVar;
        udb udbVar;
        vdb vdbVar;
        ndb ndbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (ndbVar2 = this.w1) != null) {
            ndbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (ndbVar = this.w1) != null) {
            ndbVar.N0.setLayerType(0, null);
        }
        za8 za8Var = this.D1;
        if (za8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            za8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            udb udbVar2 = this.s1;
            if (udbVar2 != null) {
                udbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (udbVar = this.s1) != null) {
            udbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            udb udbVar3 = this.s1;
            udbVar3.y = null;
            r33 r33Var = udbVar3.f;
            r33Var.M = null;
            r33Var.d = null;
            r33Var.K = false;
            udbVar3.d.setVisibility(8);
            udbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            vdb vdbVar2 = this.t1;
            if (vdbVar2 != null) {
                vdbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (vdbVar = this.t1) == null) {
            return;
        }
        vdbVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        vdb vdbVar3 = this.t1;
        vdbVar3.b = null;
        r33 r33Var2 = vdbVar3.h;
        r33Var2.M = null;
        r33Var2.d = null;
        r33Var2.K = false;
        vdbVar3.e.setVisibility(8);
        vdbVar3.setVisibility(8);
    }

    public final void R(deb debVar) {
        wx n;
        ieb iebVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ce7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.C2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (iebVar = this.n) != null && iebVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, iebVar, layoutParams);
            windowManager.addView(iebVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = ce7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (debVar != null) {
            this.G = debVar;
            this.K = debVar.a;
            rectF.set(debVar.c);
            this.H = debVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = gl.M(100.0f);
            Point point = gl.q;
            rectF.set(0.0f, M, point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        beb bebVar = this.r;
        bebVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        bebVar.setTranslationX(0.0f);
        bebVar.setTranslationY(0.0f);
        bebVar.b(0.0f);
        bebVar.setScaleX(1.0f);
        bebVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        e(1.0f, true, new tcb(this, (byte) 22));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(ceb cebVar, rab rabVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ce7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.C2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = rabVar;
        this.P1 = rabVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (cebVar != null) {
            this.G = cebVar;
            this.K = cebVar.a;
            rectF.set(cebVar.c);
            this.H = cebVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = gl.M(100.0f);
            Point point = gl.q;
            rectF.set(0.0f, M, point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        beb bebVar = this.r;
        bebVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        bebVar.setTranslationX(0.0f);
        bebVar.setTranslationY(0.0f);
        bebVar.b(0.0f);
        bebVar.setScaleX(1.0f);
        bebVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        rab rabVar2 = this.L1;
        if (rabVar2 != null) {
            this.d1.setText(rabVar2.C0);
        }
        K(new tcb(this, r2), j);
        J(this.L1.b0 ? (byte) 2 : (byte) 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        gv5 gv5Var;
        ydb ydbVar = this.Y0;
        if (ydbVar != null) {
            ydbVar.x(4, true);
        }
        zdb zdbVar = this.d1;
        if (zdbVar != null && (gv5Var = zdbVar.V0) != null) {
            gv5Var.v();
            zdbVar.V0 = null;
        }
        an8 an8Var = new an8((e) new pdb(this, (byte) 1), 14, false);
        an8Var.setOnDismissListener(new ucb(this, (byte) 0));
        an8Var.show();
    }

    public final void U(ceb cebVar, rab rabVar) {
        wx n;
        ieb iebVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ce7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.C2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (iebVar = this.n) != null && iebVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, iebVar, layoutParams);
            windowManager.addView(iebVar, layoutParams);
            g0();
        }
        this.L1 = rabVar;
        qcb.a(i, rabVar);
        rab rabVar2 = this.L1;
        int i2 = (rabVar2 == null || !rabVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = rabVar2 != null && rabVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = ce7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (cebVar != null) {
            this.G = cebVar;
            this.K = cebVar.a;
            rectF.set(cebVar.c);
            this.H = cebVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = gl.M(100.0f);
            Point point = gl.q;
            rectF.set(0.0f, M, point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        beb bebVar = this.r;
        bebVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        bebVar.setTranslationX(0.0f);
        bebVar.setTranslationY(0.0f);
        bebVar.b(0.0f);
        bebVar.setScaleX(1.0f);
        bebVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        rab rabVar3 = this.L1;
        if (rabVar3 != null) {
            this.d1.setText(rabVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new tcb(this, (byte) 22));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        xc9 xc9Var = this.x1;
        if (xc9Var != null) {
            xc9Var.bringToFront();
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
        a8c a8cVar = this.q1;
        if (a8cVar != null) {
            a8cVar.bringToFront();
        }
        za8 za8Var = this.D1;
        if (za8Var != null) {
            za8Var.bringToFront();
        }
        ra8 ra8Var = this.F1;
        if (ra8Var != null) {
            ra8Var.bringToFront();
        }
        ta8 ta8Var = this.G1;
        if (ta8Var != null) {
            ta8Var.bringToFront();
        }
        oo8 oo8Var = this.p1;
        if (oo8Var != null) {
            oo8Var.bringToFront();
        }
        zb1 zb1Var = this.r1;
        if (zb1Var != null) {
            zb1Var.bringToFront();
        }
    }

    public final void W(rab rabVar, boolean z) {
        rab rabVar2;
        boolean z2;
        if (rabVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? rabVar.O0 : rabVar.N0;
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
        bhc textureView = this.Y0.getTextureView();
        if (rabVar.K && !rabVar.u && textureView != null) {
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
        File file2 = rabVar.Q0;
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
                yc4.g(e, true);
            }
        }
        File file3 = rabVar.P0;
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
                yc4.g(e2, true);
            }
        }
        ndb ndbVar = this.w1;
        if (ndbVar != null && ndbVar.B0 != null) {
            canvas.save();
            canvas.scale(f, f);
            ndb ndbVar2 = this.w1;
            ndbVar2.s0 = true;
            vy7 vy7Var = ndbVar2.B0;
            vy7Var.a = true;
            vy7Var.draw(canvas);
            ndb ndbVar3 = this.w1;
            ndbVar3.B0.a = false;
            ndbVar3.s0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = rab.w(this.c, "jpg");
        if (z) {
            rabVar2 = rabVar;
            z2 = z;
            Utilities.g.c(new dc7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) rabVar2, (byte) 22));
        } else {
            rabVar2 = rabVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                yc4.g(e3, true);
            }
        }
        if (!z2) {
            rabVar2.N0 = w;
        }
        rabVar2.b1 = createScaledBitmap;
    }

    public final void X() {
        wx n;
        ocb ocbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (ocbVar != null) {
            ocbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        yw0 yw0Var = yw0.E;
        if (z) {
            pq3 pq3Var = this.f1;
            pq3Var.getClass();
            pq3Var.c(sc6.N0("VideoConvertFail"));
            yw0Var.a();
            mo8 mo8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            gl.B3(i, mo8Var, null);
            return;
        }
        zdb zdbVar = this.d1;
        if (zdbVar != null && zdbVar.o()) {
            yw0Var.a();
            hn hnVar = zdbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            gl.B3(i2, hnVar, null);
            zdbVar.e();
            return;
        }
        rab rabVar = this.L1;
        int i3 = this.c;
        if ((rabVar == null || (!rabVar.g && rabVar.J0 == 0)) && (n = ce7.s1(i3).e0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = ce7.s1(i3).l5();
        g63 g63Var = this.a;
        byte b = 1;
        if (zdbVar != null && !this.L1.D0) {
            CharSequence text = zdbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((ipb[]) spannable.getSpans(0, text.length(), ipb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new e31(this.n, g63Var).Q(R.raw.voip_invite, 36, gl.O2(sc6.M0(2131744227, null), pqb.Xc, 0, new tcb(this, (byte) 26), g63Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    gl.B3(i4, zdbVar, null);
                    return;
                }
            }
        }
        rab rabVar2 = this.L1;
        if (rabVar2.g || rabVar2.J0 != 0) {
            rabVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            rabVar2.v0 = ce7.s1(i3).j1(this.O);
        }
        ydb ydbVar = this.Y0;
        ydbVar.x(3, true);
        ocb ocbVar2 = new ocb(this.b, this.L1.I0, g63Var);
        ocbVar2.S0(this.L1.E0);
        ocbVar2.R0(this.L1.v0);
        ocbVar2.z1 = this.N;
        ocbVar2.O1 = new vcb(this, (byte) 13);
        ocbVar2.F0(!this.B0.i());
        ArrayList arrayList = this.J1;
        ocbVar2.O0(arrayList == null ? this.L1.r() : arrayList.size());
        ocbVar2.M0(false);
        CharSequence text2 = zdbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (abc abcVar : (abc[]) ((Spanned) text2).getSpans(0, text2.length(), abc.class)) {
                if (abcVar != null) {
                    try {
                        TLRPC.User X1 = ce7.s1(i3).X1(Long.valueOf(Long.parseLong(abcVar.getURL())));
                        if (X1 != null && !cec.D(X1) && cec.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(cec.p(X1));
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (text2 != null) {
            int i5 = -1;
            for (int i6 = 0; i6 < text2.length(); i6++) {
                char charAt = text2.charAt(i6);
                if (charAt == '@') {
                    i5 = i6 + 1;
                } else if (charAt == ' ') {
                    if (i5 != -1) {
                        String charSequence = text2.subSequence(i5, i6).toString();
                        TLObject c2 = ce7.s1(i3).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !cec.D(user) && user.id != 777000 && !cec.B(user) && !arrayList2.contains(charSequence)) {
                                arrayList2.add(charSequence);
                            }
                        }
                    }
                    i5 = -1;
                }
            }
            if (i5 != -1) {
                String charSequence2 = text2.subSequence(i5, text2.length()).toString();
                TLObject c22 = ce7.s1(i3).c2(charSequence2);
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    if (!user2.bot && !cec.D(user2) && user2.id != 777000 && !cec.B(user2) && !arrayList2.contains(charSequence2)) {
                        arrayList2.add(charSequence2);
                    }
                }
            }
        }
        ocbVar2.M1 = arrayList2;
        ocbVar2.Q1 = new vcb(this, (byte) 14);
        ocbVar2.R1 = new vcb(this, (byte) 15);
        ocbVar2.N1 = new bdb(this, (byte) 9);
        this.r0 = ocbVar2;
        rab rabVar3 = this.L1;
        if (rabVar3.K) {
            if (ydbVar != null && !rabVar3.f0 && this.g0 != 2) {
                rabVar3.e0 = ydbVar.getCurrentPosition();
                ydbVar.g(new vcb(this, (byte) 16), ydbVar, this.x1, this.A1);
            }
            ocb ocbVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            tcb tcbVar = new tcb(this, (byte) 19);
            if (bitmap != null) {
                ocbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            ocbVar3.V1 = bitmapDrawable;
            ocbVar3.W1 = tcbVar;
            kr1 kr1Var = ocbVar3.l1;
            if (kr1Var != null) {
                for (View view : kr1Var.getViewPages()) {
                    if (view instanceof jcb) {
                        jcb jcbVar = (jcb) view;
                        jcbVar.h(false);
                        jcbVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new ucb(this, b));
        this.r0.show();
    }

    public final void Y(eeb eebVar) {
        int i = 0;
        RectF rectF = this.I;
        if (eebVar != null) {
            this.G = eebVar;
            this.K = eebVar.a;
            rectF.set(eebVar.c);
            this.H = eebVar.b;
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, ep7.w1);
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
                    in2 in2Var = new in2(new ColorDrawable(-14540254), mutate);
                    int M = gl.M(64.0f);
                    int M2 = gl.M(64.0f);
                    in2Var.e = M;
                    in2Var.f = M2;
                    this.B0.setCameraThumb(in2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = pqb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, pqb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder T2 = gl.T2(sc6.M0(2131747027, null));
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.U = T2;
                        alertDialog$Builder.j(sc6.M0(2131747019, null), new bdb(this, (byte) 12));
                        alertDialog$Builder.g(sc6.M0(2131751729, null), null);
                        hdVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, ep7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new tcb(this, b));
            }
        }
    }

    public final void b() {
        ep7.e().a(this, ep7.r2);
        int i = this.c;
        ep7.f(i).a(this, ep7.B5);
        ep7.f(i).a(this, ep7.d3);
    }

    public final void b0(Runnable runnable) {
        odb odbVar = this.C0;
        if (odbVar == null || odbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.c(new dva((Object) this, (Object) this.C0.getTextureView().getBitmap(), runnable, (byte) 22));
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
        beb bebVar = this.r;
        float f = bebVar.a;
        float f2 = bebVar.b;
        bebVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new jy1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(t43.h);
        this.k2.addListener(new ldb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new mdb(this, (byte) 1)).setListener(new qw((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(t43.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        fr3 fr3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            wu4 wu4Var = this.N0;
            byte b = 0;
            if (wu4Var == null) {
                if (z) {
                    s(false);
                }
                wu4Var = this.N0;
                if (wu4Var == null) {
                    return;
                }
            }
            if (wu4Var.V) {
                this.r2 = new cdb(this, z, b);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            hsa hsaVar = this.p2;
            if (hsaVar != null) {
                hsaVar.d();
                this.p2 = null;
            }
            wu4 wu4Var2 = this.N0;
            if (wu4Var2 == null) {
                if (z) {
                    s(false);
                }
                wu4Var2 = this.N0;
                if (wu4Var2 == null) {
                    return;
                }
            }
            wu4Var2.L = false;
            if (z && (fr3Var = this.O0) != null) {
                fr3Var.a(false);
            }
            beb bebVar = this.r;
            if (bebVar != null) {
                bebVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            ieb iebVar = this.n;
            float height = z ? 0.0f : (iebVar.getHeight() - this.N0.g()) + (gl.n * 2.5f);
            iebVar.getHeight();
            wu4 wu4Var3 = this.N0;
            wu4Var3.L = !z;
            byte b2 = 1;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                hsa hsaVar2 = new hsa(wu4Var3, hsa.p, height);
                this.p2 = hsaVar2;
                hsaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new k22(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new ddb(this, b));
                this.o2.addListener(new ldb(this, b2));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(t43.h);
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
            yc4.g(e, true);
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wx n;
        rab rabVar;
        int i3 = ep7.r2;
        c89 c89Var = this.P0;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        if (i == i3) {
            if (c89Var != null) {
                c89Var.h();
            }
            if (this.n2 == null || MediaController.c2 == null) {
                return;
            }
            for (int i4 = 0; i4 < MediaController.c2.size(); i4++) {
                hp6 hp6Var = (hp6) MediaController.c2.get(i4);
                int i5 = hp6Var.a;
                hp6 hp6Var2 = this.n2;
                if (i5 == hp6Var2.a && hp6Var.b == hp6Var2.b) {
                    this.n2 = hp6Var;
                    return;
                }
            }
            return;
        }
        if (i == ep7.B5) {
            if (c89Var == null || this.W1) {
                return;
            }
            c89Var.h();
            return;
        }
        if (i == ep7.d3) {
            byte b = this.g0;
            int i6 = this.c;
            if (b != 1) {
                if (b == 0 && (n = ce7.s1(i6).O1().n()) != null && n.a(i6, 1)) {
                    rab rabVar2 = this.L1;
                    if (rabVar2 == null || rabVar2.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                s8b O1 = ce7.s1(i6).O1();
                int A = A();
                wx n2 = O1.n();
                if (n2 == null || !n2.a(O1.a, A) || ((rabVar = this.L1) != null && (rabVar.g || rabVar.J0 != 0))) {
                    z = true;
                }
            }
            this.c1.setShareEnabled(z);
        }
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        beb bebVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            bebVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        ep7.e().k(ep7.j1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new ddb(this, b));
        this.F.addListener(new kl4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(t43.h);
        } else if (f > 0.0f || bebVar.a < gl.M(20.0f)) {
            this.F.setDuration(300L);
            this.F.setInterpolator(new g94());
        } else if (f >= 0.0f || !this.P) {
            this.F.setDuration(400L);
            this.F.setInterpolator(t43.h);
        } else {
            this.F.setDuration(200L);
            this.F.setInterpolator(t43.h);
            this.P = false;
        }
        this.F.start();
    }

    public final void e0(String str) {
        int i;
        ewb ewbVar = this.F0;
        ewbVar.clearAnimation();
        odb odbVar = this.C0;
        if ((odbVar != null && odbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(ewbVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                ewbVar.setContentDescription(sc6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            ewbVar.setContentDescription(sc6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                ewbVar.setContentDescription(sc6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            ewbVar.setContentDescription(sc6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (ewbVar.n != i) {
            ewbVar.n = i;
            ValueAnimator valueAnimator = ewbVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                ewbVar.r = null;
            }
            ewbVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(ewbVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        nl2 nl2Var;
        if (z) {
            jh5 jh5Var = this.m1;
            if (jh5Var != null) {
                jh5Var.f(true);
            }
            jh5 jh5Var2 = this.n1;
            if (jh5Var2 != null) {
                jh5Var2.f(true);
            }
            jh5 jh5Var3 = this.l1;
            if (jh5Var3 != null) {
                jh5Var3.f(true);
            }
            jh5 jh5Var4 = this.X0;
            if (jh5Var4 != null) {
                jh5Var4.f(true);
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
        if (z && (nl2Var = this.J0) != null && nl2Var.e) {
            nl2Var.a(false, z2);
        }
        m0(z2);
        gdb gdbVar = this.R0;
        fh5 fh5Var = this.V0;
        fh5 fh5Var2 = this.U0;
        if (!z2) {
            fh5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            fh5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : gl.M(16.0f));
            fh5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            fh5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : gl.M(16.0f));
            gdbVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            gdbVar.setTranslationY((z || this.g0 != 0 || H()) ? gl.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fh5Var2, (Property<fh5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(fh5Var2, (Property<fh5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : gl.M(16.0f)), ObjectAnimator.ofFloat(fh5Var, (Property<fh5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(fh5Var, (Property<fh5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : gl.M(16.0f)), ObjectAnimator.ofFloat(gdbVar, (Property<gdb, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(gdbVar, (Property<gdb, Float>) property2, (z || this.g0 != 0 || H()) ? gl.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(t43.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        j49 j49Var = this.g1;
        if (j49Var == null) {
            j49 j49Var2 = new j49(R.raw.media_mute_unmute, gl.M(28.0f), gl.M(28.0f), true, null);
            this.g1 = j49Var2;
            j49Var2.G *= 1.5f;
            j49Var = j49Var2;
        }
        this.h1.setAnimation(j49Var);
        j49 j49Var3 = this.g1;
        if (!z2) {
            j49Var3.I(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (j49Var3.b0 > 20) {
                j49Var3.I(0, false, false);
            }
            this.g1.K(20);
            this.g1.start();
            return;
        }
        int i = j49Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        j49Var3.K(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        rab rabVar;
        Runnable runnable2;
        ydb ydbVar;
        ab8 ab8Var = this.C1;
        if (ab8Var == null || (rabVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        rabVar.j |= ab8Var.a();
        rab rabVar2 = this.L1;
        ab8 ab8Var2 = this.C1;
        File file = rabVar2.Z0;
        if (file != null) {
            file.delete();
            rabVar2.Z0 = null;
        }
        tp6 savedFilterState = ab8Var2.getSavedFilterState();
        rabVar2.a1 = savedFilterState;
        if (rabVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = ab8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = rabVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, rabVar2.k0 / 2.0f, rabVar2.l0 / 2.0f);
                    matrix.postRotate(-rabVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    rabVar2.n0.preScale(rabVar2.k0 / createBitmap.getWidth(), rabVar2.l0 / createBitmap.getHeight());
                    rabVar2.k0 = createBitmap.getWidth();
                    rabVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = rabVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        rabVar2.Z0.delete();
                    }
                    String k = rab.k(rabVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    rabVar2.Z0 = rab.w(rabVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(rabVar2.Z0));
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.c(new tc7((Object) rabVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            rab rabVar3 = this.L1;
            if (rabVar3.K || (ydbVar = this.Y0) == null) {
                return;
            }
            ydbVar.set(rabVar3);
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
        wdb wdbVar = this.i0;
        if (wdbVar.getMeasuredWidth() <= 0 || wdbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, wdbVar.getMeasuredWidth() / 2.0f, wdbVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(wdbVar.getMeasuredWidth() / wdbVar.getMeasuredHeight(), wdbVar.getMeasuredHeight() / wdbVar.getMeasuredWidth(), wdbVar.getMeasuredWidth() / 2.0f, wdbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / wdbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / wdbVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(wdbVar.getMeasuredWidth() / this.L1.i0, wdbVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(wx wxVar, boolean z) {
        if (this.A2) {
            return;
        }
        qdb qdbVar = new qdb(wxVar.b(), this.c, null, this.b, new pdb(this, (byte) 0));
        qdbVar.S1 = A();
        qdbVar.setOnDismissListener(new ow1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.A2 = true;
        qdbVar.show();
    }

    public final void i() {
        s78 s78Var;
        if (this.K) {
            wdb wdbVar = this.i0;
            float left = wdbVar.getLeft();
            float top = wdbVar.getTop();
            float measuredWidth = wdbVar.getMeasuredWidth();
            float measuredHeight = wdbVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            beb bebVar = this.r;
            rectF.offset(bebVar.getX(), bebVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            gl.W1(f, rectF2, rectF, rectF3);
            wdbVar.setAlpha(this.J);
            wdbVar.setTranslationX((rectF3.left - wdbVar.getLeft()) - bebVar.getX());
            wdbVar.setTranslationY((rectF3.top - wdbVar.getTop()) - bebVar.getY());
            eeb eebVar = this.G;
            if (eebVar != null && (s78Var = eebVar.f) != null) {
                s78Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            wdbVar.setScaleX(rectF3.width() / wdbVar.getMeasuredWidth());
            wdbVar.setScaleY(rectF3.height() / wdbVar.getMeasuredHeight());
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
            ijc ijcVar = this.K0;
            if (z2) {
                ijcVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(t43.h).withEndAction(new cdb(this, z, (byte) 1)).start();
                return;
            }
            ijcVar.clearAnimation();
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
        rab rabVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (rabVar = this.L1) == null) {
            return;
        }
        rabVar.f();
        this.L1.j |= this.w1.r0();
        rab rabVar2 = this.L1;
        ArrayList arrayList = rabVar2.T0;
        if (arrayList == null) {
            rabVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        ndb ndbVar = this.w1;
        rab rabVar3 = this.L1;
        ndbVar.q0(rabVar3.T0, false, false, false, false, rabVar3);
        rab rabVar4 = this.L1;
        if (!rabVar4.K) {
            rabVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        rab rabVar5 = this.L1;
        boolean z = rabVar5.K;
        boolean D = rabVar5.D();
        this.L1.T0 = new ArrayList();
        ndb ndbVar2 = this.w1;
        rab rabVar6 = this.L1;
        Bitmap q0 = ndbVar2.q0(rabVar6.T0, true, false, false, !z, rabVar6);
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
        rab rabVar7 = this.L1;
        rabVar7.P0 = null;
        rabVar7.R0 = null;
        rabVar7.Q0 = null;
        int i = this.c;
        tc4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        rab rabVar8 = this.L1;
        rabVar7.P0 = tc4.K(ho5.V(q0, compressFormat, rabVar8.i0, rabVar8.j0, 87), null, true, true);
        if (q0 != null && !q0.isRecycled()) {
            q0.recycle();
        }
        rab rabVar9 = this.L1;
        if (rabVar9.u) {
            File file4 = rabVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                rabVar9 = this.L1;
                rabVar9.Y0 = null;
            }
            long j = rabVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = rabVar9.x0;
                if (drawable == null) {
                    drawable = ro8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = rab.w(i, "webp");
                    rab rabVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(rabVar10.i0, rabVar10.j0, Bitmap.Config.ARGB_8888);
                    rab.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            yc4.g(e2, true);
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
        rab rabVar11 = this.L1;
        if (rabVar11.u) {
            File file5 = rabVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
                rabVar11 = this.L1;
                rabVar11.X0 = null;
            }
            if (rabVar11.u && rabVar11.K) {
                int i2 = rabVar11.k0;
                int i3 = rabVar11.l0;
                i57 p0 = this.w1.p0();
                if (p0 != null) {
                    b57 b57Var = p0.t0;
                    if (b57Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((b57Var.getChildAt(0) instanceof ec2) && (photoImage = ((ec2) b57Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                        this.L1.X0 = rab.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        yc4.g(e4, true);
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
            ndb ndbVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            rab rabVar12 = this.L1;
            int i8 = rabVar12.i0;
            Bitmap q02 = ndbVar3.q0(arrayList2, false, true, false, false, rabVar12);
            rab rabVar13 = this.L1;
            tc4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            rab rabVar14 = this.L1;
            rabVar13.R0 = tc4.K(ho5.V(q02, compressFormat2, rabVar14.i0, rabVar14.j0, 87), null, true, true);
            if (q02 != null && !q02.isRecycled()) {
                q02.recycle();
            }
        }
        if (this.w1.y0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            rab rabVar15 = this.L1;
            tc4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            rab rabVar16 = this.L1;
            rabVar15.Q0 = tc4.K(ho5.V(blurBitmap, compressFormat3, rabVar16.i0, rabVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        o6d o6dVar = this.W0;
        if (o6dVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                gl.r(runnable);
            }
            tcb tcbVar = new tcb(this, (byte) 24);
            this.f2 = tcbVar;
            gl.e3(tcbVar, 2000L);
            return;
        }
        if (o6dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            o6dVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                o6dVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(o6dVar, (Property<o6d, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new t3a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                tcb tcbVar2 = new tcb(this, (byte) 25);
                this.f2 = tcbVar2;
                gl.e3(tcbVar2, 2000L);
            }
        }
    }

    public final void k() {
        rab rabVar;
        if (this.w1 == null || (rabVar = this.L1) == null || !rabVar.u) {
            return;
        }
        File file = rabVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                yc4.g(e, true);
            }
            rabVar = this.L1;
            rabVar.W0 = null;
        }
        rabVar.W0 = rab.w(this.c, "webp");
        ndb ndbVar = this.w1;
        rab rabVar2 = this.L1;
        Bitmap q0 = ndbVar.q0(rabVar2.T0, false, false, true, this.P1 != 1, rabVar2);
        try {
            try {
                q0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (q0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                yc4.g(e3, true);
            }
            this.L1.W0 = null;
            if (q0 == null || q0.isRecycled()) {
                return;
            }
        }
        q0.recycle();
    }

    public final void k0() {
        ocb ocbVar = this.r0;
        if (ocbVar != null) {
            ocbVar.dismiss();
            this.r0 = null;
        }
        ocb ocbVar2 = new ocb(this.b, 86400, this.a);
        ocbVar2.Q0();
        ocbVar2.S0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? ce7.s1(this.c).j1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        ocbVar2.R0(inputPeer);
        ocbVar2.z1 = this.N;
        ocbVar2.O1 = new vcb(this, (byte) 17);
        ocbVar2.F0(false);
        ocbVar2.O0(1);
        ocbVar2.M0(false);
        ocbVar2.Q1 = new vcb(this, (byte) 18);
        ocbVar2.N1 = new bdb(this, (byte) 11);
        this.r0 = ocbVar2;
        ocbVar2.show();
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
        udb udbVar;
        float f2;
        int i2;
        vdb vdbVar;
        int i3;
        float f3;
        rab rabVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        ta8 ta8Var;
        ra8 ra8Var;
        ImageView imageView2;
        int i6;
        rab rabVar2;
        ndb ndbVar;
        ndb ndbVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        zdb zdbVar = this.d1;
        if (i != -1 && zdbVar != null && zdbVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        qoa qoaVar = this.q0;
        avb avbVar = this.a1;
        pq3 pq3Var = this.f1;
        ll4 ll4Var = this.o0;
        b81 b81Var = this.k1;
        m49 m49Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                ll4Var.setVisibility(0);
                zdbVar.setVisibility(0);
                ndb ndbVar3 = this.w1;
                if (ndbVar3 != null) {
                    ndbVar3.C0(null, true);
                }
                pq3Var.setVisibility(0);
                rab rabVar3 = this.L1;
                if (rabVar3 == null || !rabVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                qoaVar.setVisibility(0);
                if (this.P1 == 1) {
                    m49Var.setVisibility(0);
                    b81Var.setVisibility(0);
                } else {
                    rab rabVar4 = this.L1;
                    if (rabVar4 != null && !TextUtils.isEmpty(rabVar4.y)) {
                        m49Var.setVisibility(8);
                        b81Var.setVisibility(0);
                    }
                }
                avbVar.setVisibility(0);
            }
            if (i == 0 && (ndbVar2 = this.w1) != null) {
                ndbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (ndbVar = this.w1) != null) {
                ndbVar.N0.setLayerType(2, null);
            }
            ndb ndbVar4 = this.w1;
            if (ndbVar4 != null) {
                ndbVar4.y1.b(i != 0);
            }
            zdbVar.M.b(i != -1);
            w21.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            za8 za8Var = this.D1;
            if (za8Var != null) {
                za8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            ieb iebVar = this.n;
            ydb ydbVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    udb udbVar2 = new udb(this, activity, ydbVar);
                    this.s1 = udbVar2;
                    iebVar.addView(udbVar2.d);
                    iebVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                rab rabVar5 = this.L1;
                if (rabVar5 != null) {
                    this.s1.setEntry(rabVar5);
                }
            } else if (i7 == 3) {
                ydbVar.a();
                udb udbVar3 = this.s1;
                if (udbVar3 != null) {
                    udbVar3.a.setCropEditorDrawing(udbVar3);
                    udbVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    vdb vdbVar2 = new vdb(this, activity, ydbVar);
                    this.t1 = vdbVar2;
                    iebVar.addView(vdbVar2.e);
                    iebVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                ydbVar.a();
                vdb vdbVar3 = this.t1;
                if (vdbVar3 != null) {
                    vdbVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        ab8 ab8Var = this.C1;
        boolean z4 = ab8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            ab8 ab8Var2 = this.C1;
            this.w2 = ab8Var2;
            FrameLayout toolsView = ab8Var2 != null ? ab8Var2.getToolsView() : null;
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
            if (i7 == 1 && ab8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(ab8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, gl.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(ll4Var, (Property<ll4, Float>) property, f));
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
                    arrayList.add(ObjectAnimator.ofFloat(ll4Var, (Property<ll4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -gl.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, gl.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -gl.M(32.0f)));
                }
                udbVar = this.s1;
                if (udbVar == null) {
                    c43 c43Var = udbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(c43Var, (Property<c43, Float>) property5, 0.0f, 1.0f));
                        c43 c43Var2 = this.s1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(c43Var2, (Property<c43, Float>) property6, gl.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property6, gl.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new ddb(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(c43Var, (Property<c43, Float>) property7, 1.0f, 0.0f));
                            c43 c43Var3 = this.s1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(c43Var3, (Property<c43, Float>) property8, f, gl.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property8, f, gl.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.s1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new ddb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                vdbVar = this.t1;
                if (vdbVar != null) {
                    c43 c43Var4 = vdbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(c43Var4, (Property<c43, Float>) property9, fArr));
                        c43 c43Var5 = this.t1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = gl.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(c43Var5, (Property<c43, Float>) property10, fArr2));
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
                        ofFloat3.addUpdateListener(new ddb(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(c43Var4, (Property<c43, Float>) property11, fArr6));
                        c43 c43Var6 = this.t1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = gl.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(c43Var6, (Property<c43, Float>) property12, fArr7));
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
                        ofFloat4.addUpdateListener(new ddb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(m49Var, (Property<m49, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((rabVar = this.L1) == null || TextUtils.isEmpty(rabVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(pq3Var, (Property<pq3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (rabVar2 = this.L1) != null && rabVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(qoaVar, (Property<qoa, Float>) property13, fArr12));
                        wdb wdbVar = this.i0;
                        if (i == i4) {
                            wdbVar.setPivotY(wdbVar.getMeasuredHeight() * 0.2f);
                            i5 = gl.M(164.0f);
                        } else if (i == 0) {
                            wdbVar.setPivotY(wdbVar.getMeasuredHeight() * 0.6f);
                            i5 = gl.M(40.0f);
                        } else if (i == 2) {
                            wdbVar.setPivotY(f);
                            i5 = avbVar.getContentHeight() + gl.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (wdbVar.getHeight() - ((int) wdbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(wdbVar, (Property<wdb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(wdbVar, (Property<wdb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(wdbVar, (Property<wdb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        ta8Var = this.G1;
                        if (ta8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(ta8Var, (Property<ta8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        ra8Var = this.F1;
                        if (ra8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(ra8Var, (Property<ra8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(zdbVar, (Property<zdb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        wab wabVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(wabVar, (Property<wab, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(wabVar, (Property<wab, Float>) property14, (i != -1 || i == 2) ? f5 : gl.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? gl.M(68.0f) : gl.M(64.0f) + (-(gl.M(12.0f) + zdbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - gl.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(m49Var, (Property<m49, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(pq3Var, (Property<pq3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new mdb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (avbVar != null) {
                            rab rabVar6 = this.L1;
                            boolean z5 = (rabVar6 == null || !rabVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (avbVar.k0 != z5 || !z2) {
                                avbVar.k0 = z5;
                                if (!z2) {
                                    avbVar.j0.f(z5, true);
                                }
                                avbVar.invalidate();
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
                        this.s2.setInterpolator(t43.h);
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
                arrayList.add(ObjectAnimator.ofFloat(m49Var, (Property<m49, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((rabVar = this.L1) == null || TextUtils.isEmpty(rabVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(pq3Var, (Property<pq3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(qoaVar, (Property<qoa, Float>) property13, fArr122));
                wdb wdbVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(wdbVar2, (Property<wdb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(wdbVar2, (Property<wdb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                ta8Var = this.G1;
                if (ta8Var != null) {
                }
                ra8Var = this.F1;
                if (ra8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(zdbVar, (Property<zdb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                wab wabVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(wabVar2, (Property<wab, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(wabVar2, (Property<wab, Float>) property142, (i != -1 || i == 2) ? f5 : gl.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? gl.M(68.0f) : gl.M(64.0f) + (-(gl.M(12.0f) + zdbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - gl.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(m49Var, (Property<m49, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(pq3Var, (Property<pq3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (avbVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        udbVar = this.s1;
        if (udbVar == null) {
        }
        vdbVar = this.t1;
        if (vdbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(m49Var, (Property<m49, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((rabVar = this.L1) == null || TextUtils.isEmpty(rabVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(pq3Var, (Property<pq3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(qoaVar, (Property<qoa, Float>) property132, fArr1222));
        wdb wdbVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(wdbVar22, (Property<wdb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(wdbVar22, (Property<wdb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        ta8Var = this.G1;
        if (ta8Var != null) {
        }
        ra8Var = this.F1;
        if (ra8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(zdbVar, (Property<zdb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        wab wabVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(wabVar22, (Property<wab, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(wabVar22, (Property<wab, Float>) property1422, (i != -1 || i == 2) ? f5 : gl.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? gl.M(68.0f) : gl.M(64.0f) + (-(gl.M(12.0f) + zdbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - gl.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(m49Var, (Property<m49, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(pq3Var, (Property<pq3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (avbVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.C2;
        if (z == this.B2) {
            return;
        }
        g36 g36Var = this.E;
        if (g36Var != null) {
            g36Var.b(!z);
        }
        this.B2 = z;
    }

    public final void m0(boolean z) {
        odb odbVar;
        byte b = this.g0;
        nl2 nl2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !nl2Var.e && !H(), z);
        xdb xdbVar = this.B0;
        boolean i = xdbVar.i();
        ol2 ol2Var = this.H0;
        ol2Var.setSelected(i);
        c0(this.o0, nl2Var == null || !nl2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || nl2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (odbVar = this.C0) == null || !odbVar.a || nl2Var.e || xdbVar.i()) ? false : true, z);
        c0(ol2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || nl2Var.e) ? false : true, z);
        c0(this.I0, nl2Var.e, z);
        this.P0.e(z, xdbVar.i() ? xdbVar.getFilledProgress() : 0.0f);
        boolean z3 = nl2Var.e;
        jh5 jh5Var = this.o1;
        if (z3) {
            jh5Var.w();
        } else {
            jh5Var.f(true);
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
            this.u2 = ce7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = ce7.e1().getFloat("frontflash_warmth", 0.9f);
            nl4 nl4Var = this.s;
            nl4Var.o = f;
            nl4Var.n = nl4.f(f);
            nl4Var.g();
            nl4Var.p = ce7.e1().getFloat("frontflash_intensity", 1.0f);
            nl4Var.i();
        }
    }

    public final void n0() {
        ewb ewbVar = this.I0;
        ewbVar.setTranslationX(-0.0f);
        float alpha = (ewbVar.getAlpha() * gl.M(46.0f)) + 0.0f;
        fwb fwbVar = this.G0;
        fwbVar.setTranslationX(-alpha);
        float alpha2 = (fwbVar.getAlpha() * gl.M(46.0f)) + alpha;
        ol2 ol2Var = this.H0;
        ol2Var.setTranslationX(-alpha2);
        float alpha3 = (ol2Var.getAlpha() * gl.M(46.0f)) + alpha2;
        ewb ewbVar2 = this.F0;
        ewbVar2.setTranslationX(-alpha3);
        float alpha4 = (ewbVar2.getAlpha() * gl.M(46.0f)) + alpha3;
        ll4 ll4Var = this.o0;
        ll4Var.setTranslationX(0.0f);
        hw hwVar = this.J0.a;
        hwVar.setPadding((int) ((ll4Var.getAlpha() * gl.M(46.0f)) + 0.0f + gl.M(8.0f)), 0, (int) (alpha4 + gl.M(8.0f)), 0);
        hwVar.invalidate();
    }

    public final void o() {
        odb odbVar = this.C0;
        if (odbVar == null || odbVar.getTextureView() == null) {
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
        j49 j49Var = this.i1;
        if (j49Var != null) {
            int[] iArr = j49Var.e;
            rab rabVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (rabVar == null || !rabVar.y0) ? 0 : iArr[0] - 1;
                j49Var.I(i2, false, true);
                this.i1.K(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (rabVar != null && rabVar.y0) {
                i = iArr[0];
            }
            j49Var.K(i);
            j49 j49Var2 = this.i1;
            if (j49Var2 != null) {
                j49Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            ocb ocbVar = this.r0;
            if (ocbVar != null) {
                ocbVar.dismiss();
                this.r0 = null;
            }
            rab rabVar = this.L1;
            long j = 0;
            if (rabVar != null && !rabVar.h) {
                if ((this.w && rabVar.g) || rabVar.b != 0) {
                    rabVar.j = false;
                }
                rabVar.i(false);
            }
            this.L1 = null;
            dfc dfcVar = this.S;
            ydb ydbVar = this.Y0;
            byte b = 1;
            if (dfcVar == null || ydbVar == null) {
                if (ydbVar != null && !z) {
                    ydbVar.set(null);
                }
                e(0.0f, z, new edb(this, b));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                ep7.e().n(this, ep7.r2);
                int i = this.c;
                ep7.f(i).n(this, ep7.B5);
                ep7.f(i).n(this, ep7.d3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            bic bicVar = ydbVar.E;
            if (bicVar != null) {
                bicVar.f0();
                ydbVar.E.l0();
                ydbVar.E = null;
            }
            bic bicVar2 = ydbVar.y;
            if (bicVar2 != null) {
                j = bicVar2.S();
                ydbVar.y.f0();
                ydbVar.y.l0();
                ydbVar.y = null;
            }
            bic bicVar3 = ydbVar.e;
            if (bicVar3 != null) {
                j = bicVar3.S();
                ydbVar.e.f0();
                ydbVar.e.l0();
                ydbVar.e = null;
            }
            dfcVar.a(Long.valueOf(j), new cdb(this, z, (byte) 2), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        edb edbVar = new edb(this, (byte) 0);
        ndb ndbVar = this.w1;
        rab rabVar = this.L1;
        if (ndbVar == null || rabVar == null) {
            edbVar.run();
            return;
        }
        rabVar.f();
        boolean r0 = ndbVar.r0();
        boolean z = ndbVar.y0.getPainting().E;
        Utilities.g.c(new m8a(this, ndbVar, rabVar.i0, rabVar.j0, rabVar, z, r0, edbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new odb(this, activity, ce7.e1().getBoolean("stories_camera", false));
        c89 c89Var = this.P0;
        if (c89Var != null) {
            c89Var.h0 = 0.0f;
            c89Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new bdb(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : gl.M(46.0f));
        this.B0.setCameraView(this.C0);
        byte b2 = 2;
        if (ce7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            ce7.e1().edit().putInt("storyhint2", ce7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!ks3.g0(this.C0.getContext()) || !ce7.e1().getBoolean("dualcam", ks3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && ce7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        v09 v09Var = this.D0;
        if (v09Var == null) {
            v09Var = new v09(activity, new vcb(this, b2));
            this.D0 = v09Var;
        }
        v09Var.a(this.C0);
        mw9 mw9Var = this.E0;
        if (mw9Var != null) {
            xdb xdbVar = this.B0;
            Object blurRenderNode = xdbVar.getBlurRenderNode();
            mw9Var.G = xdbVar;
            mw9Var.H = blurRenderNode;
            mw9Var.invalidate();
        }
    }

    public final boolean q0() {
        odb odbVar;
        if ((!this.Q1 && !this.R1) || (odbVar = this.C0) == null || !odbVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        rab rabVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (rabVar = this.L1) == null) {
            return;
        }
        boolean z = rabVar.K;
        ydb ydbVar = this.Y0;
        if (z) {
            bitmap = null;
        } else {
            if (rabVar.Z0 == null) {
                q = ydbVar.getPhotoBitmap();
            } else {
                bdb bdbVar = new bdb(this, (byte) 10);
                Point point = gl.q;
                q = rab.q(bdbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            bhc textureView = ydbVar.getTextureView();
            int orientation = ydbVar.getOrientation();
            rab rabVar2 = this.L1;
            ab8 ab8Var = new ab8(this.b, textureView, bitmap, null, orientation, rabVar2 != null ? rabVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = ab8Var;
            this.r.addView(ab8Var);
            za8 za8Var = this.D1;
            if (za8Var != null) {
                za8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            ydbVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            ra8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            wdb wdbVar = this.i0;
            if (blurControl != null) {
                wdbVar.addView(blurControl);
            }
            ta8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                wdbVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new wcb(this, (byte) 13));
            this.C1.getCancelTextView().setOnClickListener(new wcb(this, (byte) 14));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(gl.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        wu4 wu4Var = this.N0;
        xdb xdbVar = this.B0;
        if (wu4Var != null) {
            boolean z2 = xdbVar != null && xdbVar.i();
            wu4 wu4Var2 = this.N0;
            if (z2 == wu4Var2.Q) {
                return;
            } else {
                wu4Var = wu4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (wu4Var != null) {
            v();
        }
        wu4 wu4Var3 = new wu4(this, this.c, this.b, this.a, this.n2, z, !z, xdbVar != null && xdbVar.i());
        this.N0 = wu4Var3;
        wu4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(xdbVar.i());
        this.N0.setMaxCount(Math.min(10, jl2.b() - xdbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new tcb(this, (byte) 28));
        byte b = 2;
        this.N0.setOnSelectListener(new xo2(this, z, b));
        this.N0.setOnSelectMultipleListener(new ni6(this, b));
        z56 z56Var = this.m2;
        if (z56Var != null) {
            ar0 ar0Var = this.N0.e;
            ar0Var.B = z56Var;
            ar0Var.k0();
        }
        this.n.addView(this.N0, que.e(-1, -1, ep7.D1));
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
        rab rabVar;
        ydb ydbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        xc9 renderView;
        wdb wdbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        ydb ydbVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = ydbVar2.getPaintSize();
        rab rabVar2 = this.L1;
        Bitmap decodeFile = (rabVar2 == null || !(rabVar2.c || rabVar2.g || this.I1 != null) || (file2 = rabVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        rab rabVar3 = this.L1;
        boolean z6 = false;
        if (rabVar3 == null || (!(rabVar3.c || rabVar3.g || this.I1 != null) || (file = rabVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                wdb wdbVar2 = this.i0;
                int measuredWidth = wdbVar2.getMeasuredWidth();
                int measuredHeight = wdbVar2.getMeasuredHeight();
                rabVar = this.L1;
                if (rabVar != null || rabVar.M) {
                    ydbVar = ydbVar2;
                    z2 = false;
                } else {
                    ydbVar = ydbVar2;
                    z2 = true;
                }
                File file3 = rabVar != null ? null : rabVar.L;
                if (rabVar == null && rabVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (rabVar != null || rabVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = ydbVar.getOrientation();
                rab rabVar4 = this.L1;
                ArrayList arrayList = rabVar4 != null ? rabVar4.T0 : null;
                jp6 jp6Var = new jp6();
                n00 n00Var = this.t0;
                ydb ydbVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                ndb ndbVar = new ndb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, rabVar4, measuredWidth, measuredHeight, jp6Var, this.s0, this.a, n00Var, ydbVar3);
                this.w1 = ndbVar;
                rab rabVar5 = this.L1;
                ndbVar.setHasAudio(rabVar5 == null && rabVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    wdbVar = wdbVar2;
                    wdbVar.addView(this.x1);
                } else {
                    wdbVar = wdbVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    wdbVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    wdbVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    wdbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    wdbVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new tcb(this, (byte) 20));
                this.w1.setOnCancelButtonClickedListener(new tcb(this, (byte) 21));
                ndb ndbVar2 = this.w1;
                ndbVar2.B0.setVisibility(0);
                ndbVar2.y0.setVisibility(0);
                ndbVar2.z0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        wdb wdbVar22 = this.i0;
        int measuredWidth2 = wdbVar22.getMeasuredWidth();
        int measuredHeight2 = wdbVar22.getMeasuredHeight();
        rabVar = this.L1;
        if (rabVar != null) {
        }
        ydbVar = ydbVar2;
        z2 = false;
        if (rabVar != null) {
        }
        if (rabVar == null) {
        }
        z3 = false;
        if (rabVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = ydbVar.getOrientation();
        rab rabVar42 = this.L1;
        ArrayList arrayList2 = rabVar42 != null ? rabVar42.T0 : null;
        jp6 jp6Var2 = new jp6();
        n00 n00Var2 = this.t0;
        ydb ydbVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        ndb ndbVar3 = new ndb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, rabVar42, measuredWidth2, measuredHeight2, jp6Var2, this.s0, this.a, n00Var2, ydbVar32);
        this.w1 = ndbVar3;
        rab rabVar52 = this.L1;
        ndbVar3.setHasAudio(rabVar52 == null && rabVar52.y != null);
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
        this.w1.setOnDoneButtonClickedListener(new tcb(this, (byte) 20));
        this.w1.setOnCancelButtonClickedListener(new tcb(this, (byte) 21));
        ndb ndbVar22 = this.w1;
        ndbVar22.B0.setVisibility(0);
        ndbVar22.y0.setVisibility(0);
        ndbVar22.z0.setVisibility(0);
    }

    public final void u(boolean z) {
        v09 v09Var = this.D0;
        if (v09Var != null) {
            v09Var.f = null;
            Utilities.e.a((s09) v09Var.h);
            this.D0 = null;
            xdb xdbVar = this.B0;
            if (xdbVar != null) {
                xdbVar.c.b(null);
            }
        }
        mw9 mw9Var = this.E0;
        if (mw9Var != null) {
            mw9Var.G = null;
            mw9Var.H = null;
            mw9Var.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new tcb(this, (byte) 6));
                return;
            }
            b0(new tcb(this, (byte) 7));
            this.C0.destroy(true, null);
            gl.C2(this.C0);
            xdb xdbVar2 = this.B0;
            if (xdbVar2 != null) {
                xdbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        wu4 wu4Var = this.N0;
        if (wu4Var == null) {
            return;
        }
        this.n.removeView(wu4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        hsa hsaVar = this.p2;
        if (hsaVar != null) {
            hsaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        ab8 ab8Var = this.C1;
        if (ab8Var == null) {
            return;
        }
        ab8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        wdb wdbVar = this.i0;
        if (textureView != null) {
            wdbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        ra8 ra8Var = this.F1;
        if (ra8Var != null) {
            wdbVar.removeView(ra8Var);
            this.F1 = null;
        }
        ta8 ta8Var = this.G1;
        if (ta8Var != null) {
            wdbVar.removeView(ta8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        ndb ndbVar = this.w1;
        if (ndbVar != null) {
            ndbVar.B0.removeAllViews();
            ndb ndbVar2 = this.w1;
            ic1 ic1Var = ndbVar2.U1;
            if (ic1Var != null) {
                ic1Var.b.c();
                ce4 ce4Var = ic1Var.c;
                if (ce4Var != null) {
                    ce4Var.f = null;
                    w21 w21Var = (w21) ce4Var.g;
                    if (w21Var != null) {
                        w21Var.b();
                        ce4Var.g = null;
                    }
                    ic1Var.c = null;
                }
            }
            ndbVar2.y0.h();
            ndbVar2.B0.setVisibility(8);
            ndbVar2.A0.setVisibility(8);
            ndbVar2.o0.postRunnable(new uh6((byte) 12));
            py7 py7Var = ndbVar2.Y1;
            if (py7Var != null) {
                py7Var.dismiss();
            }
            bn2 bn2Var = ndbVar2.D1;
            if (bn2Var != null) {
                bn2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            xc9 xc9Var = this.x1;
            wdb wdbVar = this.i0;
            if (xc9Var != null) {
                wdbVar.removeView(xc9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                wdbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                wdbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                wdbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                wdbVar.removeView(view4);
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
