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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class nhb implements zr7 {
    public static nhb H2;
    public rm2 A0;
    public View A1;
    public final igb A2;
    public final bhb B0;
    public View B1;
    public boolean B2;
    public sgb C0;
    public be8 C1;
    public boolean C2;
    public gd1 D0;
    public final zd8 D1;
    public boolean D2;
    public final a66 E;
    public final mz9 E0;
    public TextureView E1;
    public xgb E2;
    public ValueAnimator F;
    public final lzb F0;
    public rd8 F1;
    public float F2;
    public ihb G;
    public final mzb G0;
    public td8 G1;
    public ValueAnimator G2;
    public float H;
    public final wm2 H0;
    public File H1;
    public final RectF I;
    public final lzb I0;
    public ArrayList I1;
    public float J;
    public final vm2 J0;
    public ArrayList J1;
    public boolean K;
    public final tmc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public vdb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public zw4 N0;
    public long N1;
    public long O;
    public ws3 O0;
    public boolean O1;
    public boolean P;
    public final db9 P0;
    public int P1;
    public final bo Q;
    public final a61 Q0;
    public boolean Q1;
    public Runnable R;
    public final kgb R0;
    public boolean R1;
    public mic S;
    public final gn4 S0;
    public boolean S1;
    public int T;
    public final gn4 T0;
    public boolean T1;
    public int U;
    public final ak5 U0;
    public float U1;
    public int V;
    public final ak5 V0;
    public int V1;
    public boolean W;
    public final iad W0;
    public boolean W1;
    public boolean X;
    public final ek5 X0;
    public boolean X1;
    public boolean Y;
    public final chb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final w73 a;
    public int a0;
    public final hyb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final kmc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final or8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final dhb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final jgb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final gs3 f1;
    public Runnable f2;
    public byte g0;
    public k79 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final n79 h1;
    public heb h2;
    public final ahb i0;
    public k79 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final y81 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final ek5 l1;
    public boolean l2;
    public final aeb m0;
    public final ek5 m1;
    public t86 m2;
    public final mhb n;
    public final FrameLayout n0;
    public final ek5 n1;
    public as6 n2;
    public final gn4 o0;
    public final ek5 o1;
    public ValueAnimator o2;
    public final s7a p0;
    public final pr8 p1;
    public mva p2;
    public final tra q0;
    public final hbc q1;
    public Boolean q2;
    public final fhb r;
    public rfb r0;
    public wc1 r1;
    public zfb r2;
    public final in4 s;
    public final qm0 s0;
    public ygb s1;
    public AnimatorSet s2;
    public final l10 t0;
    public zgb t1;
    public boolean t2;
    public final xv8 u0;
    public final hyb u1;
    public int u2;
    public boolean v0;
    public final a61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public rgb w1;
    public jhb w2;
    public long x;
    public String x0;
    public yf9 x1;
    public boolean x2;
    public ehb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public wfb y2;
    public pfb z0;
    public View z1;
    public en3 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [igb] */
    public nhb(Activity activity, int i) {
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
        this.z0 = new pfb();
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
        ngb ngbVar = new ngb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new gx4() { // from class: igb
            @Override // gx4
            public final void a(dx4 dx4Var, int[] iArr) {
                db9 db9Var = nhb.this.P0;
                if (db9Var != null) {
                    db9Var.h();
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
        mhb mhbVar = new mhb(this, activity);
        this.n = mhbVar;
        byte b = 7;
        dgb dgbVar = new dgb(this, b);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(mhbVar, dgbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        in4 in4Var = new in4(activity, windowManager, this.n, layoutParams);
        this.s = in4Var;
        in4Var.a(new vgb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        mhb mhbVar2 = this.n;
        fhb fhbVar = new fhb(this, activity);
        this.r = fhbVar;
        mhbVar2.addView(fhbVar);
        fhb fhbVar2 = this.r;
        ahb ahbVar = new ahb(this, activity);
        this.i0 = ahbVar;
        fhbVar2.addView(ahbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new qm0(this.i0);
        this.t0 = new l10();
        fhb fhbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        fhbVar3.addView(frameLayout);
        fhb fhbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        fhbVar4.addView(frameLayout2);
        fhb fhbVar5 = this.r;
        aeb aebVar = new aeb((byte) 1, activity, this);
        this.m0 = aebVar;
        fhbVar5.addView(aebVar);
        byte b2 = 8;
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        fhb fhbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        fhbVar6.addView(frameLayout3);
        t31.a(this.n, new nz((byte) 16));
        bhb bhbVar = new bhb(this, activity, this.s0, this.r, w73Var);
        this.B0 = bhbVar;
        mhb mhbVar3 = this.n;
        Objects.requireNonNull(mhbVar3);
        bhbVar.setCancelGestures(new ncb(mhbVar3, b));
        this.B0.setResetState(new wfb(this, (byte) 22));
        this.i0.addView(this.B0, sye.e(-1, -1, ds7.D1));
        this.B0.setOnClickListener(new xfb(this, (byte) 14));
        ahb ahbVar2 = this.i0;
        boolean z = this.K;
        ahbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        ahb ahbVar3 = this.i0;
        float M = ol.M(12.0f);
        fj fjVar = znc.a;
        ahbVar3.setOutlineProvider(new xnc(0, M));
        this.i0.setClipToOutline(true);
        wfb wfbVar = new wfb(this, (byte) 23);
        zd8 zd8Var = new zd8(activity);
        zd8Var.a = new TextPaint(1);
        zd8Var.b = new TextPaint(1);
        j63 j63Var = j63.h;
        zd8Var.s = new tm(zd8Var, 0L, 350L, j63Var);
        zd8Var.J = new u58(zd8Var, (byte) 11);
        zd8Var.y = wfbVar;
        this.D1 = zd8Var;
        chb chbVar = new chb(this, activity, this.s0, this.t0);
        this.Y0 = chbVar;
        chbVar.setCollageView(this.B0);
        chb chbVar2 = this.Y0;
        chbVar2.w = new wfb(this, (byte) 24);
        chbVar2.setOnTapListener(new wfb(this, (byte) 25));
        this.Y0.setVisibility(8);
        chb chbVar3 = this.Y0;
        chbVar3.O = new wfb(this, (byte) 26);
        this.i0.addView(chbVar3, sye.e(-1, -1, ds7.D1));
        this.i0.addView(this.D1, sye.e(-1, -1, ds7.D1));
        mhb mhbVar4 = this.n;
        byte b3 = 14;
        dhb dhbVar = new dhb(this, activity, mhbVar4, mhbVar4, this.r, w73Var, this.s0);
        this.d1 = dhbVar;
        dhbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new bqa(b3));
        t31.a(this.m0, new sy(this, (byte) 21));
        this.d1.setOnHeightUpdate(new yfb(this, b3));
        this.d1.setOnPeriodUpdate(new yfb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new yfb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new yfb(this, b));
        xv8 xv8Var = new xv8((byte) 12, activity, this);
        this.u0 = xv8Var;
        this.r.addView(xv8Var);
        hyb hybVar = new hyb(activity, this.r, this.i0, w73Var, this.s0);
        this.a1 = hybVar;
        hybVar.setOnTimelineClick(new wfb(this, (byte) 18));
        this.a1.setOnHeightChange(new wfb(this, (byte) 19));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, sye.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        kmc kmcVar = new kmc(activity);
        this.b1 = kmcVar;
        kmcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, sye.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, sye.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, sye.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        hyb hybVar2 = new hyb(activity, this.r, this.i0, w73Var, this.s0);
        this.u1 = hybVar2;
        hybVar2.Y0 = true;
        hybVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, sye.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        jgb jgbVar = new jgb(this, activity, w73Var, this.s0);
        this.e1 = jgbVar;
        jgbVar.setVisibility(8);
        this.m0.addView(this.e1, sye.e(-1, -2, 85));
        gn4 gn4Var = new gn4(activity);
        this.o0 = gn4Var;
        gn4Var.setContentDescription(of6.M0(2131754874, null));
        gn4 gn4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        gn4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        gn4 gn4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        gn4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(wtb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new xfb(this, (byte) 3));
        this.j0.addView(this.o0, sye.e(56, 56, 51));
        this.s.a(this.o0);
        s7a s7aVar = new s7a(activity, i);
        this.p0 = s7aVar;
        s7aVar.a(false, false);
        this.p0.setOnClickListener(new v29(this, activity, (byte) 28));
        this.j0.addView(this.p0, sye.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        tra traVar = new tra(activity);
        this.q0 = traVar;
        traVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(ol.o());
        this.q0.l(of6.M0(2131746067, null), false);
        this.q0.getPaint().setShadowLayer(ol.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(ol.M(144.0f));
        this.j0.addView(this.q0, sye.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, sye.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        yfb yfbVar = new yfb(this, b2);
        mhb mhbVar5 = this.n;
        gs3 gs3Var = new gs3(activity);
        gs3Var.x = true;
        gs3Var.y = true;
        gs3Var.h = yfbVar;
        gs3Var.a = i;
        gs3Var.b = mhbVar5;
        gs3Var.setScaleType(scaleType);
        gs3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        gs3Var.setBackground(wtb.f0(553648127, 1, -1));
        gs3Var.setVisibility(8);
        gs3Var.setAlpha(0.0f);
        gs3Var.setOnClickListener(new kj3(gs3Var, (byte) 4));
        gs3Var.f = new sj2(ol.M(18.0f), ol.M(2.0f), -1);
        gs3Var.d();
        this.f1 = gs3Var;
        ek5 ek5Var = new ek5(activity, 1);
        ek5Var.o(1.0f, -71.0f);
        ek5Var.d = 2000L;
        ek5Var.V = false;
        ek5Var.I.r(true, false);
        this.l1 = ek5Var;
        ek5Var.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        this.j0.addView(this.l1, sye.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        n79 n79Var = new n79(activity);
        this.h1 = n79Var;
        n79Var.setScaleType(scaleType);
        n79 n79Var2 = this.h1;
        vdb vdbVar = this.L1;
        n79Var2.setImageResource((vdbVar == null || !vdbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(wtb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new xfb(this, (byte) 4));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        y81 y81Var = new y81(activity);
        this.k1 = y81Var;
        y81Var.setBackground(wtb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new xfb(this, (byte) 5));
        this.k0.addView(this.k1, sye.r(46, 56, 53));
        this.k0.addView(this.h1, sye.r(46, 56, 53));
        this.k0.addView(this.f1, sye.e(46, 56, 53));
        lzb lzbVar = new lzb(activity);
        this.F0 = lzbVar;
        lzbVar.setBackground(wtb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new xfb(this, (byte) 6));
        this.F0.setOnLongClickListener(new lt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, sye.e(56, 56, 53));
        mzb mzbVar = new mzb(activity);
        this.G0 = mzbVar;
        mzbVar.setContentDescription(of6.M0(2131754882, null));
        this.G0.setOnClickListener(new xfb(this, (byte) 7));
        boolean g0 = cu3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, sye.e(56, 56, 53));
        wm2 wm2Var = new wm2(activity);
        this.H0 = wm2Var;
        wm2Var.setContentDescription(of6.M0(2131754891, null));
        this.H0.setBackground(wtb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (rm2) rm2.a().get(6);
        }
        this.H0.setOnClickListener(new xfb(this, b2));
        this.H0.a(new sm2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, sye.e(56, 56, 53));
        lzb lzbVar2 = new lzb(activity);
        this.I0 = lzbVar2;
        lzbVar2.setContentDescription(of6.M0(2131754890, null));
        this.I0.setBackground(wtb.f0(553648127, 1, -1));
        this.I0.a(new sm2(new rm2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        byte b4 = 9;
        this.I0.setOnClickListener(new xfb(this, b4));
        this.s.a(this.I0);
        this.j0.addView(this.I0, sye.e(56, 56, 53));
        vm2 vm2Var = new vm2(activity, this.s);
        this.J0 = vm2Var;
        vm2Var.a.z0(6);
        this.J0.setSelected((rm2) null);
        this.J0.setOnLayoutClick(new yfb(this, b4));
        this.j0.addView(this.J0, sye.e(-1, 56, 53));
        ek5 ek5Var2 = new ek5(activity, 1);
        ek5Var2.o(1.0f, -20.0f);
        ek5Var2.d = 5000L;
        ek5Var2.j(true);
        ek5Var2.u(of6.M0(2131744356, null));
        ek5Var2.r0 = new gya((byte) 4);
        this.m1 = ek5Var2;
        ek5Var2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        this.j0.addView(this.m1, sye.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ek5 ek5Var3 = new ek5(activity, 2);
        ek5Var3.o(0.0f, 28.0f);
        ek5Var3.d = 5000L;
        ek5Var3.q(true);
        this.n1 = ek5Var3;
        this.j0.addView(ek5Var3, sye.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ek5 ek5Var4 = new ek5(activity, 1);
        ek5Var4.o(1.0f, -20.0f);
        ek5Var4.d = 5000L;
        ek5Var4.u(of6.M0(2131744344, null));
        this.o1 = ek5Var4;
        ek5Var4.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        this.j0.addView(this.o1, sye.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        tmc tmcVar = new tmc(activity);
        Paint paint = new Paint(1);
        tmcVar.a = paint;
        Paint paint2 = new Paint(1);
        tmcVar.b = paint2;
        tmcVar.e = new tm(tmcVar, 0L, 250L, j63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        tn tnVar = new tn(false, true, true);
        tmcVar.c = tnVar;
        tnVar.n(0.3f, 250L, j63Var);
        tnVar.w(ol.M(13.0f));
        tnVar.u(-1);
        tnVar.x(ol.o());
        tnVar.setCallback(tmcVar);
        tnVar.b = 1;
        tmcVar.a(0L, false);
        this.K0 = tmcVar;
        i0(false, false);
        this.j0.addView(this.K0, sye.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.Q();
        db9 db9Var = new db9(activity);
        this.P0 = db9Var;
        db9Var.setDelegate(ngbVar);
        db9 db9Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        db9Var2.o0 = -1.0f;
        db9Var2.p0 = z2;
        db9Var2.invalidate();
        this.l0.addView(this.P0, sye.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        a61 a61Var = new a61(w73Var, activity, true);
        this.Q0 = a61Var;
        a61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(of6.M0(2131748531, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, sye.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new xfb(this, (byte) 10));
        ek5 ek5Var5 = new ek5(activity, 3);
        ek5Var5.q(true);
        ek5Var5.u(of6.M0(2131744354, null));
        ek5Var5.h = ol.M(320.0f);
        ek5Var5.d = 5000L;
        ek5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = ek5Var5;
        this.l0.addView(ek5Var5, sye.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        iad iadVar = new iad(activity);
        this.W0 = iadVar;
        iadVar.N = false;
        iadVar.setAlpha(0.0f);
        this.l0.addView(this.W0, sye.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new dgb(this, b2));
        iad iadVar2 = this.W0;
        this.U1 = 0.0f;
        iadVar2.b(false, 0.0f);
        mz9 mz9Var = new mz9(activity, i, new wfb(this, (byte) 21));
        this.E0 = mz9Var;
        mz9Var.c = new yfb(this, (byte) 10);
        this.l0.addView(mz9Var, sye.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        kgb kgbVar = new kgb(this, activity);
        this.R0 = kgbVar;
        kgbVar.setOnSwitchModeListener(new yfb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new yfb(this, (byte) 12));
        this.n0.addView(this.R0, sye.e(-1, 48, 55));
        this.s.a(this.R0);
        gn4 gn4Var4 = new gn4(activity);
        this.S0 = gn4Var4;
        gn4Var4.setContentDescription(of6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(wtb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, sye.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new xfb(this, (byte) 11));
        gn4 gn4Var5 = new gn4(activity);
        this.T0 = gn4Var5;
        gn4Var5.setContentDescription(of6.M0(2131748533, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(wtb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, sye.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new xfb(this, (byte) 12));
        ak5 ak5Var = new ak5(activity);
        this.U0 = ak5Var;
        this.n0.addView(ak5Var, sye.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        ak5 ak5Var2 = new ak5(activity);
        this.V0 = ak5Var2;
        ak5Var2.a.t(of6.M0(2131744343, null), false, true);
        ak5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, sye.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        a61 a61Var2 = new a61(w73Var, activity, true);
        a61Var2.setRoundRadius(24);
        this.v1 = a61Var2;
        a61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(of6.M0(2131744329, null), false, true);
        this.v1.setOnClickListener(new xfb(this, (byte) 13));
        this.n0.addView(this.v1, sye.d(-1, 48.0f, ds7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        or8 or8Var = new or8(activity);
        or8Var.b = new ArrayList();
        or8Var.e = true;
        or8Var.h = true;
        View view = new View(activity);
        or8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        or8Var.addView(view, sye.e(-1, -1, ds7.D1));
        or8Var.a(0, R.drawable.media_draw, of6.M0(2131754809, null));
        or8Var.a(2, R.drawable.msg_photo_sticker, of6.M0(2131754751, null));
        or8Var.a(1, R.drawable.msg_photo_text2, of6.M0(2131754802, null));
        or8Var.a(3, R.drawable.media_crop, of6.M0(2131751656, null));
        or8Var.a(4, R.drawable.msg_photo_settings, of6.M0(2131754806, null));
        String M0 = of6.M0(2131745355, null);
        or8Var.d = M0;
        or8Var.e = true;
        nr8 nr8Var = new nr8(or8Var, activity, M0, true);
        or8Var.c = nr8Var;
        nr8Var.setContentDescription(of6.M0(2131745355, null));
        or8Var.addView(or8Var.c, sye.c(-2.0f, -2));
        or8Var.e();
        this.c1 = or8Var;
        or8Var.setVisibility(8);
        this.c1.setOnClickListener(new yfb(this, (byte) 13));
        this.n0.addView(this.c1, sye.e(-1, 52, 23));
        hbc hbcVar = new hbc(activity);
        this.q1 = hbcVar;
        hbcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, sye.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        pr8 pr8Var = new pr8(activity, i, w73Var);
        this.p1 = pr8Var;
        this.i0.addView(pr8Var, sye.e(-1, -1, ds7.D1));
        m0(false);
    }

    public static nhb D(Activity activity, int i) {
        nhb nhbVar = H2;
        if (nhbVar != null && (nhbVar.b != activity || nhbVar.c != i)) {
            nhbVar.p(false);
            nhbVar = null;
            H2 = null;
        }
        if (nhbVar != null) {
            return nhbVar;
        }
        nhb nhbVar2 = new nhb(activity, i);
        H2 = nhbVar2;
        return nhbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = z00.e(context, R.drawable.story_camera);
        int M = ol.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new wgb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        nhb nhbVar = H2;
        if (nhbVar != null) {
            nhbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        vdb vdbVar = this.L1;
        if (vdbVar != null) {
            return vdbVar.r();
        }
        return 1;
    }

    public final String B() {
        sgb sgbVar = this.C0;
        if (sgbVar == null || sgbVar.getCameraSession() == null) {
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
            this.l0.addView(ws3Var, sye.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        sgb sgbVar = this.C0;
        if (sgbVar == null || sgbVar.getCameraSession() == null) {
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
            k79 k79Var = new k79(R.raw.sun_outline, ol.M(28.0f), ol.M(28.0f), true, null);
            this.i1 = k79Var;
            k79Var.h = true;
            vdb vdbVar = this.L1;
            byte b = 0;
            if (vdbVar == null || !vdbVar.y0) {
                k79Var.L(0);
                this.i1.I(0);
            } else {
                k79Var.I(35);
                this.i1.L(36);
            }
            this.i1.a0 = true;
            int v0 = wtb.v0(wtb.J9, this.a);
            this.i1.M(v0, "Sunny");
            this.i1.M(v0, "Path 6");
            this.i1.M(v0, "Path");
            this.i1.M(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(wtb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new xfb(this, b));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, sye.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        rgb rgbVar = this.w1;
        if (rgbVar == null) {
            return;
        }
        this.w2 = null;
        rgbVar.getTopLayout().setAlpha(0.0f);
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
        zw4 zw4Var;
        if (this.X || (zw4Var = this.N0) == null) {
            return false;
        }
        return zw4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) ol.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + ol.m)));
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
        vdb vdbVar;
        vdb vdbVar2;
        a61 a61Var;
        tra traVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        vdb vdbVar3;
        vdb vdbVar4;
        vdb vdbVar5;
        vdb vdbVar6;
        sgb sgbVar;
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
        or8 or8Var = this.c1;
        if (or8Var != null) {
            or8Var.b(i == 1, z);
        }
        vm2 vm2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !vm2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !vm2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || vm2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        bhb bhbVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (sgbVar = this.C0) == null || !sgbVar.a || vm2Var.e || bhbVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || vm2Var.e) ? false : true, z);
        m0(z);
        gs3 gs3Var = this.f1;
        y81 y81Var = this.k1;
        n79 n79Var = this.h1;
        hyb hybVar = this.u1;
        hyb hybVar2 = this.a1;
        a61 a61Var2 = this.v1;
        tra traVar2 = this.q0;
        dhb dhbVar = this.d1;
        ak5 ak5Var = this.V0;
        ak5 ak5Var2 = this.U0;
        mz9 mz9Var = this.E0;
        chb chbVar = this.Y0;
        aeb aebVar = this.m0;
        kgb kgbVar = this.R0;
        db9 db9Var = this.P0;
        if (!z) {
            sgb sgbVar2 = this.C0;
            if (sgbVar2 != null) {
                sgbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            chbVar.setAlpha(((i != 1 || bhbVar.i()) && i != 2) ? 0.0f : 1.0f);
            bhbVar.setAlpha((i == 0 || (i == 1 && bhbVar.i())) ? 1.0f : 0.0f);
            db9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            db9Var.setTranslationY(i == 0 ? 0.0f : ol.M(16.0f));
            mz9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            kgbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            kgbVar.setTranslationY((i != 0 || H()) ? ol.M(16.0f) : 0.0f);
            ak5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            ak5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            aebVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            aebVar.setTranslationY((i == 1 || i == 2) ? 0.0f : ol.M(12.0f));
            dhbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            n79Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            y81Var.setAlpha((i != 1 || (this.P1 != 1 && ((vdbVar2 = this.L1) == null || TextUtils.isEmpty(vdbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            gs3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (vdbVar = this.L1) != null && vdbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            hybVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            hybVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            traVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            a61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        sgb sgbVar3 = this.C0;
        if (sgbVar3 != null) {
            a61Var = a61Var2;
            traVar = traVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(sgbVar3, (Property<sgb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            a61Var = a61Var2;
            traVar = traVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || bhbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(chbVar, (Property<chb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && bhbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(bhbVar, (Property<bhb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(db9Var, (Property<db9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : ol.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(db9Var, (Property<db9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(mz9Var, (Property<mz9, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(kgbVar, (Property<kgb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(kgbVar, (Property<kgb, Float>) property2, (i != 0 || H()) ? ol.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ak5Var2, (Property<ak5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ak5Var, (Property<ak5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(aebVar, (Property<aeb, Float>) property, ((i == 1 && ((vdbVar6 = this.L1) == null || vdbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((vdbVar5 = this.L1) == null || vdbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = ol.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(aebVar, (Property<aeb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(dhbVar, (Property<dhb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(traVar, (Property<tra, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(a61Var, (Property<a61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(hybVar2, (Property<hyb, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(hybVar, (Property<hyb, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(n79Var, (Property<n79, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property, (i == 1 || (this.P1 != 1 && ((vdbVar4 = this.L1) == null || TextUtils.isEmpty(vdbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (vdbVar3 = this.L1) != null && vdbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<iad, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new ogb(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(j63.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(aebVar, (Property<aeb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(dhbVar, (Property<dhb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(traVar, (Property<tra, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(a61Var, (Property<a61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(hybVar2, (Property<hyb, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(hybVar, (Property<hyb, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(n79Var, (Property<n79, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property, (i == 1 || (this.P1 != 1 && ((vdbVar4 = this.L1) == null || TextUtils.isEmpty(vdbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<iad, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new ogb(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(j63.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        heb hebVar = this.h2;
        if (hebVar != null) {
            ol.r(hebVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new heb((Object) this, (Object) runnable, (byte) 5);
        chb chbVar = this.Y0;
        chbVar.setAlpha(0.0f);
        chbVar.setVisibility(0);
        chbVar.n(this.L1, this.h2, j);
        chbVar.q(this.L1, false);
        ol.e3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        vdb vdbVar;
        vdb vdbVar2;
        vdb vdbVar3;
        rgb rgbVar;
        vdb vdbVar4;
        rgb rgbVar2;
        rgb rgbVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            dhb dhbVar = this.d1;
            if (dhbVar != null && dhbVar.O1) {
                dhbVar.N1 = false;
                dhbVar.z(false, false);
                return false;
            }
            if (this.R1) {
                db9 db9Var = this.P0;
                if (db9Var.s0) {
                    db9Var.s0 = false;
                    db9Var.w0 = SystemClock.elapsedRealtime();
                    db9Var.v0 = true;
                    ((ngb) db9Var.a).e(false);
                    db9Var.K.c(false);
                    db9Var.L.c(false);
                    db9Var.M.c(false);
                    db9Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !dhbVar.p()) {
                jgb jgbVar = this.e1;
                if (jgbVar.N) {
                    jgbVar.d(false, true);
                    return false;
                }
                zw4 zw4Var = this.N0;
                if (zw4Var != null) {
                    r7 r7Var = zw4Var.H;
                    if (r7Var == null || !r7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = r7Var.getSearchField();
                    if (zw4Var.w.c()) {
                        ol.u1(searchField);
                        return false;
                    }
                    zw4Var.y.F(r7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (rgbVar3 = this.w1) == null || !rgbVar3.z0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    bhb bhbVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = bhbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((an2) obj).n != null) {
                                bhbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((vdbVar2 = this.L1) == null || (!vdbVar2.n && !vdbVar2.u)) && !this.v0)) {
                        if (vdbVar2 != null && vdbVar2.g && ((rgbVar2 = this.w1) == null || !rgbVar2.t0())) {
                            vdb vdbVar5 = this.L1;
                            if (!vdbVar5.j) {
                            }
                        }
                        rgb rgbVar4 = this.w1;
                        if (rgbVar4 == null || !rgbVar4.z0()) {
                            if (this.w0 == 0 && (((this.M1 && !bhbVar.i() && (((rgbVar = this.w1) == null || !rgbVar.t0()) && ((vdbVar4 = this.L1) == null || vdbVar4.Z0 == null))) || !this.c1.h) && (((vdbVar3 = this.L1) == null || !vdbVar3.g || (!vdbVar3.n && !vdbVar3.u)) && !this.v0 && (vdbVar3 == null || !vdbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            w73 w73Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w73Var, this.b);
                            String M0 = of6.M0(2131751362, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            pdVar.U = of6.M0(2131746992, null);
                            vdb vdbVar6 = this.L1;
                            if (vdbVar6 != null && !vdbVar6.g && !vdbVar6.o) {
                                alertDialog$Builder.h(of6.M0(vdbVar6.c ? 2131744293 : 2131744125, null), new dgb(this, (byte) 9));
                            }
                            vdb vdbVar7 = this.L1;
                            alertDialog$Builder.j(of6.M0((vdbVar7 == null || !vdbVar7.c || vdbVar7.g) ? 2131751363 : 2131744326, null), new dgb(this, (byte) 10));
                            alertDialog$Builder.g(of6.M0(2131752562, null), null);
                            pdVar.show();
                            View c = pdVar.c(-1);
                            if (c instanceof TextView) {
                                int i2 = wtb.q7;
                                uub.X((TextView) c, i2, w73Var);
                                eg0 Y = wtb.Y(lo2.o(wtb.v0(i2, w73Var), 51), 6, 6);
                                qub g = uub.g(i2, 51);
                                c.setBackground(Y);
                                uub.j(c, Y, null, g, w73Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (vdbVar = this.L1) == null || vdbVar.b0) {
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
        db9 db9Var = this.P0;
        if (i == 0) {
            u(false);
            db9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        dhb dhbVar = this.d1;
        aeb aebVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            aebVar.setVisibility(i2 == 1 ? 0 : 8);
            dhbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        kmc kmcVar = this.b1;
        chb chbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            aebVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            chbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            hbc hbcVar = this.q1;
            hbcVar.setAlpha(0.0f);
            hbcVar.setVisibility(8);
            kmcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        zd8 zd8Var = this.D1;
        if (i2 == 1) {
            vdb vdbVar = this.L1;
            if (vdbVar == null || !vdbVar.n) {
                t();
                G();
            }
            if (zd8Var != null) {
                zd8Var.setAllowTouch(false);
            }
            chbVar.x(2, false);
            chbVar.x(3, false);
            chbVar.x(4, false);
            chbVar.x(5, false);
            chbVar.x(7, false);
            vdb vdbVar2 = this.L1;
            j = 0;
            kmcVar.setVisibility((vdbVar2 == null || vdbVar2.h0 < 30000) ? 8 : 0);
            aebVar.setAlpha(1.0f);
            aebVar.setTranslationY(0.0f);
            vdb vdbVar3 = this.L1;
            dhbVar.setVisibility((vdbVar3 == null || vdbVar3.J0 == 0) ? 0 : 8);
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
            db9Var.h();
        }
        this.W1 = false;
        if (zd8Var != null) {
            zd8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (dhbVar != null) {
            dhbVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            gw6.d0(i4).D(0);
            gw6.d0(i4).Y0(false, true, false, 0);
            gw6.d0(i4).Y0(false, true, false, 2);
            wbb O1 = yg7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            yg7.s1(i4).O1().T();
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
        bhb bhbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        vdb vdbVar;
        boolean z;
        String str2;
        by5 by5Var;
        boolean z2;
        vdb vdbVar2;
        boolean z3;
        CharSequence charSequence2;
        boolean z4;
        vdb vdbVar3;
        boolean z5;
        jy n;
        vdb vdbVar4;
        kkc textureView;
        vdb vdbVar5;
        bhb bhbVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            db9 db9Var = this.P0;
            db9Var.setVisibility(0);
            if (db9Var != null) {
                db9Var.g(false);
            }
            this.R0.setVisibility(0);
            iad iadVar = this.W0;
            iadVar.setVisibility(0);
            iadVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            vdb vdbVar6 = this.L1;
            if (vdbVar6 != null) {
                vdbVar6.i(false);
                this.L1 = null;
            }
            if (bhbVar2 != null) {
                bhbVar2.b();
                db9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new wfb(this, (byte) 11));
            ws3 ws3Var = this.O0;
            if (ws3Var != null) {
                ws3Var.setVisibility(8);
            }
            this.X0.f(true);
            ek5 ek5Var = this.m1;
            if (ek5Var != null) {
                ek5Var.f(true);
            }
        }
        hyb hybVar = this.a1;
        aeb aebVar = this.m0;
        n79 n79Var = this.h1;
        or8 or8Var = this.c1;
        chb chbVar = this.Y0;
        dhb dhbVar = this.d1;
        tra traVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            vdb vdbVar7 = i2 == 1 ? this.L1 : null;
            gs3 gs3Var = this.f1;
            gs3Var.setEntry(vdbVar7);
            int i5 = this.P1;
            bhbVar = bhbVar2;
            y81 y81Var = this.k1;
            if (i5 == 1) {
                n79Var.setVisibility(0);
                vdb vdbVar8 = this.L1;
                f0(vdbVar8 != null && vdbVar8.Y, false);
                y81Var.setVisibility(0);
                chbVar.x(-9982, false);
                ((rk8) y81Var.c).a(chbVar.j(), false);
                traVar.setRightPadding(ol.M(144.0f));
                r8 = 0;
            } else {
                vdb vdbVar9 = this.L1;
                if (vdbVar9 == null || TextUtils.isEmpty(vdbVar9.y)) {
                    r8 = 0;
                    traVar.setRightPadding(ol.M(48.0f));
                } else {
                    n79Var.setVisibility(8);
                    r8 = 0;
                    y81Var.setVisibility(0);
                    ((rk8) y81Var.c).a(true, false);
                    traVar.setRightPadding(ol.M(48.0f));
                }
            }
            gs3Var.setVisibility(r8);
            vdb vdbVar10 = this.L1;
            if (vdbVar10 == null || !vdbVar10.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            or8Var.setVisibility(r8);
            chbVar.setVisibility(r8);
            vdb vdbVar11 = this.L1;
            dhbVar.setVisibility(((vdbVar11 == null || vdbVar11.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            vdb vdbVar12 = this.L1;
            layoutParams.bottomMargin = ol.M(((vdbVar12 == null || vdbVar12.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            aebVar.setVisibility(0);
            aebVar.clearFocus();
            vdb vdbVar13 = this.L1;
            dhbVar.A(vdbVar13 == null ? 86400 : vdbVar13.I0, false);
            dhbVar.setPeriodVisible(!yg7.s1(i4).L3() && ((vdbVar = this.L1) == null || !vdbVar.g));
            vdb vdbVar14 = this.L1;
            dhbVar.setHasRoundVideo((vdbVar14 == null || vdbVar14.o0 == null) ? false : true);
            if (dhbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                vdb vdbVar15 = this.L1;
                if (vdbVar15 == null || !vdbVar15.n) {
                    i3 = i4;
                    charSequence = "";
                    dhbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = vdbVar15.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = lhc.r(yg7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        vdb vdbVar16 = this.L1;
                        append = new SpannableStringBuilder(s87.h6()).append((CharSequence) " ").append((CharSequence) r);
                        vdbVar16.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = yg7.s1(i4).M0(Long.valueOf(-uh3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        vdb vdbVar17 = this.L1;
                        append = new SpannableStringBuilder(s87.h6()).append((CharSequence) " ").append(charSequence3);
                        vdbVar17.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(of6.M0(2131744378, null));
                        i3 = i4;
                        spannableString.setSpan(new m77((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    dhbVar.v(append, str);
                }
            }
            vdb vdbVar18 = this.L1;
            boolean z6 = (vdbVar18 != null && vdbVar18.v() && this.L1.t()) ? false : true;
            boolean z7 = hybVar.k0;
            hybVar.k0 = z6;
            hybVar.j0.f(z6, true);
            hybVar.invalidate();
        } else {
            bhbVar = bhbVar2;
            i3 = i4;
            charSequence = "";
        }
        a61 a61Var = this.v1;
        hyb hybVar2 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            traVar.setVisibility(0);
            hybVar2.setVisibility(0);
            vdb vdbVar19 = this.L1;
            if (vdbVar19 == null || !vdbVar19.b0) {
                str2 = null;
            } else {
                str2 = null;
                traVar.l(of6.M0(2131746069, null), false);
            }
            aebVar.setVisibility(0);
            a61Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            traVar.l(of6.M0(2131746069, str2), z);
        }
        jgb jgbVar = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            vdb vdbVar20 = this.L1;
            boolean z8 = (vdbVar20 == null || vdbVar20.J0 == 0) ? false : true;
            boolean z9 = vdbVar20 != null && vdbVar20.g;
            String M02 = of6.M0(z9 ? 2131751311 : z8 ? 2131743445 : 2131747968, null);
            boolean z10 = !z8;
            boolean z11 = z9;
            if (TextUtils.equals(M02, or8Var.d) && z10 == or8Var.e) {
                z3 = z8;
            } else {
                or8Var.removeView(or8Var.c);
                z3 = z8;
                Context context = or8Var.getContext();
                or8Var.d = M02;
                or8Var.e = z10;
                nr8 nr8Var = new nr8(or8Var, context, M02, z10);
                or8Var.c = nr8Var;
                nr8Var.setContentDescription(M02);
                or8Var.addView(or8Var.c, sye.c(-2.0f, -2));
                or8Var.e();
            }
            hybVar2.setVisibility(8);
            a61Var.setVisibility(8);
            if (!this.i2) {
                vdb vdbVar21 = this.L1;
                if (vdbVar21 == null || !vdbVar21.u) {
                    chbVar.set(vdbVar21);
                } else {
                    chbVar.l(vdbVar21);
                }
            }
            this.i2 = false;
            dhbVar.f.getEditText().setOnPremiumMenuLockClickListener(yg7.s1(i3).k5() ? null : new wfb(this, (byte) 12));
            jgbVar.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                jgbVar.d(false, false);
                jgbVar.c = arrayList;
                jgbVar.d = arrayList2;
                jgbVar.e = arrayList3;
                jgbVar.x = new mqb(Integer.toString(arrayList.size()), 20.0f, ol.o1("fonts/num.otf"));
                jgbVar.L = new mqb(of6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                jgbVar.b.g3.O(false);
                jgbVar.setSelected(this.I1.indexOf(this.L1));
            }
            hybVar.setMaxCount((z3 || z11 || this.I1 != null || ((vdbVar5 = this.L1) != null && (vdbVar5.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                vdb vdbVar22 = this.L1;
                if (vdbVar22 == null || !(vdbVar22.c || vdbVar22.g || this.v0)) {
                    dhbVar.W = true;
                    charSequence2 = charSequence;
                    dhbVar.f.setText(charSequence2);
                    vdb vdbVar23 = this.L1;
                    or8Var.d(4, vdbVar23 != null || ((!vdbVar23.u || vdbVar23.K) && !vdbVar23.v()));
                    boolean z12 = d21.a;
                    or8Var.d(3, false);
                    if (!this.O1 && !dhbVar.o()) {
                        wbb O1 = yg7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((vdbVar4 = this.L1) != null && (vdbVar4.g || vdbVar4.J0 != 0))) {
                            z4 = true;
                            or8Var.setShareEnabled(z4);
                            vdb vdbVar24 = this.L1;
                            n79Var.setImageResource((vdbVar24 == null && vdbVar24.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            chbVar.setVisibility(0);
                            hybVar.setVisibility(0);
                            traVar.setVisibility(0);
                            traVar.setTranslationX(0.0f);
                            vdbVar3 = this.L1;
                            if (vdbVar3 == null) {
                                if (vdbVar3.J0 != 0) {
                                    traVar.l(charSequence2, false);
                                } else if (vdbVar3.g) {
                                    by5Var = null;
                                    traVar.l(of6.M0(2131746068, null), false);
                                    z2 = true;
                                } else if (vdbVar3.u) {
                                    traVar.l(of6.M0(2131746066, null), false);
                                } else if (vdbVar3.n) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    int i7 = i3;
                                    dd0 dd0Var = new dd0(32.0f, i7, traVar);
                                    traVar.setTranslationX(-ol.M(6.0f));
                                    SpannableString spannableString2 = new SpannableString("a");
                                    spannableString2.setSpan(dd0Var, 0, 1, 33);
                                    if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                        TLRPC.User X1 = yg7.s1(i7).X1(Long.valueOf(this.L1.q.user_id));
                                        dd0Var.e(X1);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append((CharSequence) lhc.r(X1));
                                    } else {
                                        TLRPC.Chat M03 = yg7.s1(i7).M0(Long.valueOf(-uh3.n(this.L1.q)));
                                        dd0Var.b(M03);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                    }
                                    traVar.l(spannableStringBuilder, false);
                                } else {
                                    z5 = false;
                                }
                                z2 = true;
                                by5Var = null;
                            } else {
                                z5 = false;
                            }
                            by5Var = null;
                            traVar.l(of6.M0(2131746067, null), z5);
                            z2 = true;
                        }
                    }
                    z4 = false;
                    or8Var.setShareEnabled(z4);
                    vdb vdbVar242 = this.L1;
                    n79Var.setImageResource((vdbVar242 == null && vdbVar242.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    chbVar.setVisibility(0);
                    hybVar.setVisibility(0);
                    traVar.setVisibility(0);
                    traVar.setTranslationX(0.0f);
                    vdbVar3 = this.L1;
                    if (vdbVar3 == null) {
                    }
                    by5Var = null;
                    traVar.l(of6.M0(2131746067, null), z5);
                    z2 = true;
                } else {
                    if (vdbVar22.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    vdb vdbVar25 = this.L1;
                    if (vdbVar25.K && vdbVar25.a1 != null && (textureView = chbVar.getTextureView()) != null) {
                        textureView.setDelegate(new dgb(this, (byte) 2));
                    }
                    dhbVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            vdb vdbVar232 = this.L1;
            or8Var.d(4, vdbVar232 != null || ((!vdbVar232.u || vdbVar232.K) && !vdbVar232.v()));
            boolean z122 = d21.a;
            or8Var.d(3, false);
            if (!this.O1) {
                wbb O12 = yg7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z4 = true;
                or8Var.setShareEnabled(z4);
                vdb vdbVar2422 = this.L1;
                n79Var.setImageResource((vdbVar2422 == null && vdbVar2422.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                chbVar.setVisibility(0);
                hybVar.setVisibility(0);
                traVar.setVisibility(0);
                traVar.setTranslationX(0.0f);
                vdbVar3 = this.L1;
                if (vdbVar3 == null) {
                }
                by5Var = null;
                traVar.l(of6.M0(2131746067, null), z5);
                z2 = true;
            }
            z4 = false;
            or8Var.setShareEnabled(z4);
            vdb vdbVar24222 = this.L1;
            n79Var.setImageResource((vdbVar24222 == null && vdbVar24222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            chbVar.setVisibility(0);
            hybVar.setVisibility(0);
            traVar.setVisibility(0);
            traVar.setTranslationX(0.0f);
            vdbVar3 = this.L1;
            if (vdbVar3 == null) {
            }
            by5Var = null;
            traVar.l(of6.M0(2131746067, null), z5);
            z2 = true;
        } else {
            by5Var = null;
            z2 = true;
        }
        if (i == z2) {
            by5 by5Var2 = dhbVar.V0;
            if (by5Var2 != null) {
                by5Var2.v();
                dhbVar.V0 = by5Var;
            }
            this.l1.f(z2);
            if (jgbVar.N) {
                jgbVar.d(false, z2);
            }
        }
        if (i2 == 2 && (vdbVar2 = this.L1) != null) {
            long j = vdbVar2.e0;
            if (j < 0) {
                vdbVar2.e0 = 0L;
                j = 0;
            }
            this.N1 = j;
            long duration = chbVar.getDuration() < 100 ? this.L1.h0 : chbVar.getDuration();
            vdb vdbVar26 = this.L1;
            if (vdbVar26.h0 <= 0) {
                vdbVar26.h0 = duration;
            }
            File file = vdbVar26.Z0;
            if (file == null) {
                file = vdbVar26.L;
            }
            String absolutePath = file.getAbsolutePath();
            vdb vdbVar27 = this.L1;
            this.u1.o(false, absolutePath, vdbVar27.h0, vdbVar27.P);
            vdb vdbVar28 = this.L1;
            float f = duration;
            long j2 = (long) (vdbVar28.Z * f);
            long j3 = (long) (vdbVar28.a0 * f);
            hybVar2.a1 = j2;
            hybVar2.b1 = j3;
            byb bybVar = hybVar2.h;
            if (bybVar != null) {
                bybVar.a(true);
            }
            z9b z9bVar = new z9b(this, (byte) 2);
            hybVar2.setDelegate(new u59(z9bVar, (byte) 14));
            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
            hybVar2.setVideoLeft(max);
            hybVar2.setVideoRight(0.04f + max);
            z9bVar.a(Boolean.TRUE, Float.valueOf(max));
        }
        zd8 zd8Var = this.D1;
        if (zd8Var != null) {
            zd8Var.setAllowTouch(false);
        }
        ek5 ek5Var2 = this.n1;
        if (ek5Var2 != null) {
            ek5Var2.f(true);
        }
        t31.e();
        if (dhbVar != null) {
            jc1 jc1Var = dhbVar.f;
            jc1Var.l();
            jc1Var.m(true);
            dhbVar.e0 = true;
        }
        if (chbVar != 0) {
            chbVar.x(8, i2 != 1);
        }
        rgb rgbVar = this.w1;
        if (rgbVar != null) {
            rgbVar.setCoverPreview(i2 != 1);
        }
        ek5 ek5Var3 = this.o1;
        if (ek5Var3 != null) {
            ek5Var3.f(true);
        }
        bhbVar.setPreview(i2 == 1 && bhbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            ahb ahbVar = this.i0;
            ahbVar.setAlpha(1.0f);
            ahbVar.setTranslationX(0.0f);
            ahbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        wfb wfbVar = this.y2;
        if (wfbVar != null) {
            wfbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        vdb vdbVar = this.L1;
        if (vdbVar != null) {
            if (vdbVar.n) {
                t();
                G();
                r();
            } else if (vdbVar.u) {
                if (vdbVar.K) {
                    this.Y0.t(vdbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        wf9 wf9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new wfb(this, (byte) 8);
            }
        }
        dhb dhbVar = this.d1;
        if (dhbVar != null) {
            dhbVar.f.v();
        }
        db9 db9Var = this.P0;
        if (db9Var != null) {
            db9Var.h();
        }
        byte b = 1;
        pr8 pr8Var = this.p1;
        if (pr8Var != null) {
            wbb O1 = yg7.s1(pr8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(xgc.h(O1.a).n);
            pr8Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            pr8Var.c.invalidate();
        }
        rgb rgbVar = this.w1;
        if (rgbVar != null && (wf9Var = rgbVar.I0.d) != null) {
            wf9Var.postRunnable(wf9Var.x);
        }
        chb chbVar = this.Y0;
        if (chbVar != null) {
            chbVar.x(0, false);
        }
        bt3 bt3Var = yg7.s1(this.c).O1().w;
        if (bt3Var.c || bt3Var.d) {
            return;
        }
        bt3Var.d = true;
        xs3 xs3Var = new xs3(bt3Var, b);
        oj7 a0 = oj7.a0(bt3Var.a);
        a0.a.c(new ce7((Object) a0, z, (Object) xs3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        rgb rgbVar;
        ygb ygbVar;
        zgb zgbVar;
        rgb rgbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (rgbVar2 = this.w1) != null) {
            rgbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (rgbVar = this.w1) != null) {
            rgbVar.X0.setLayerType(0, null);
        }
        zd8 zd8Var = this.D1;
        if (zd8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            zd8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            ygb ygbVar2 = this.s1;
            if (ygbVar2 != null) {
                ygbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (ygbVar = this.s1) != null) {
            ygbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            ygb ygbVar3 = this.s1;
            ygbVar3.y = null;
            h53 h53Var = ygbVar3.f;
            h53Var.M = null;
            h53Var.d = null;
            h53Var.K = false;
            ygbVar3.d.setVisibility(8);
            ygbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            zgb zgbVar2 = this.t1;
            if (zgbVar2 != null) {
                zgbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (zgbVar = this.t1) == null) {
            return;
        }
        zgbVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        zgb zgbVar3 = this.t1;
        zgbVar3.b = null;
        h53 h53Var2 = zgbVar3.h;
        h53Var2.M = null;
        h53Var2.d = null;
        h53Var2.K = false;
        zgbVar3.e.setVisibility(8);
        zgbVar3.setVisibility(8);
    }

    public final void R(hhb hhbVar) {
        jy n;
        mhb mhbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (yg7.s1(i).w2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (mhbVar = this.n) != null && mhbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ol.t3(windowManager, mhbVar, layoutParams);
            windowManager.addView(mhbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = yg7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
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
        fhb fhbVar = this.r;
        fhbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        fhbVar.setTranslationX(0.0f);
        fhbVar.setTranslationY(0.0f);
        fhbVar.b(0.0f);
        fhbVar.setScaleX(1.0f);
        fhbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ol.f2(this.b);
        e(1.0f, true, new wfb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(ghb ghbVar, vdb vdbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (yg7.s1(i).w2()) {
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
        this.L1 = vdbVar;
        this.P1 = vdbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (ghbVar != null) {
            this.G = ghbVar;
            this.K = ghbVar.a;
            rectF.set(ghbVar.c);
            this.H = ghbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = ol.M(100.0f);
            Point point = ol.q;
            rectF.set(0.0f, M, point.x, ol.M(100.0f) + point.y);
            this.H = ol.M(8.0f);
        }
        fhb fhbVar = this.r;
        fhbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        fhbVar.setTranslationX(0.0f);
        fhbVar.setTranslationY(0.0f);
        fhbVar.b(0.0f);
        fhbVar.setScaleX(1.0f);
        fhbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ol.f2(this.b);
        vdb vdbVar2 = this.L1;
        if (vdbVar2 != null) {
            this.d1.setText(vdbVar2.C0);
        }
        K(new wfb(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        by5 by5Var;
        byte b = 1;
        chb chbVar = this.Y0;
        if (chbVar != null) {
            chbVar.x(4, true);
        }
        dhb dhbVar = this.d1;
        if (dhbVar != null && (by5Var = dhbVar.V0) != null) {
            by5Var.v();
            dhbVar.V0 = null;
        }
        cq8 cq8Var = new cq8((e) new tgb(this, (byte) 1), 14, false);
        cq8Var.setOnDismissListener(new ggb(this, b));
        cq8Var.show();
    }

    public final void U(ghb ghbVar, vdb vdbVar) {
        jy n;
        mhb mhbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (yg7.s1(i).w2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (mhbVar = this.n) != null && mhbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ol.t3(windowManager, mhbVar, layoutParams);
            windowManager.addView(mhbVar, layoutParams);
            g0();
        }
        this.L1 = vdbVar;
        tfb.a(i, vdbVar);
        vdb vdbVar2 = this.L1;
        int i2 = (vdbVar2 == null || !vdbVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = vdbVar2 != null && vdbVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = yg7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (ghbVar != null) {
            this.G = ghbVar;
            this.K = ghbVar.a;
            rectF.set(ghbVar.c);
            this.H = ghbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = ol.M(100.0f);
            Point point = ol.q;
            rectF.set(0.0f, M, point.x, ol.M(100.0f) + point.y);
            this.H = ol.M(8.0f);
        }
        fhb fhbVar = this.r;
        fhbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        fhbVar.setTranslationX(0.0f);
        fhbVar.setTranslationY(0.0f);
        fhbVar.b(0.0f);
        fhbVar.setScaleX(1.0f);
        fhbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ol.f2(this.b);
        vdb vdbVar3 = this.L1;
        if (vdbVar3 != null) {
            this.d1.setText(vdbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new wfb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        yf9 yf9Var = this.x1;
        if (yf9Var != null) {
            yf9Var.bringToFront();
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
        hbc hbcVar = this.q1;
        if (hbcVar != null) {
            hbcVar.bringToFront();
        }
        zd8 zd8Var = this.D1;
        if (zd8Var != null) {
            zd8Var.bringToFront();
        }
        rd8 rd8Var = this.F1;
        if (rd8Var != null) {
            rd8Var.bringToFront();
        }
        td8 td8Var = this.G1;
        if (td8Var != null) {
            td8Var.bringToFront();
        }
        pr8 pr8Var = this.p1;
        if (pr8Var != null) {
            pr8Var.bringToFront();
        }
        wc1 wc1Var = this.r1;
        if (wc1Var != null) {
            wc1Var.bringToFront();
        }
    }

    public final void W(vdb vdbVar, boolean z) {
        vdb vdbVar2;
        boolean z2;
        if (vdbVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? vdbVar.O0 : vdbVar.N0;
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
        kkc textureView = this.Y0.getTextureView();
        if (vdbVar.K && !vdbVar.u && textureView != null) {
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
        File file2 = vdbVar.Q0;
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
                ue4.g(e, true);
            }
        }
        File file3 = vdbVar.P0;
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
                ue4.g(e2, true);
            }
        }
        rgb rgbVar = this.w1;
        if (rgbVar != null && rgbVar.L0 != null) {
            canvas.save();
            canvas.scale(f, f);
            rgb rgbVar2 = this.w1;
            rgbVar2.C0 = true;
            w18 w18Var = rgbVar2.L0;
            w18Var.a = true;
            w18Var.draw(canvas);
            rgb rgbVar3 = this.w1;
            rgbVar3.L0.a = false;
            rgbVar3.C0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = vdb.w(this.c, "jpg");
        if (z) {
            vdbVar2 = vdbVar;
            z2 = z;
            Utilities.g.c(new ye7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) vdbVar2, (byte) 22));
        } else {
            vdbVar2 = vdbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                ue4.g(e3, true);
            }
        }
        if (!z2) {
            vdbVar2.N0 = w;
        }
        vdbVar2.b1 = createScaledBitmap;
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
        rfb rfbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (rfbVar != null) {
            rfbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        vx0 vx0Var = vx0.E;
        if (z) {
            gs3 gs3Var = this.f1;
            gs3Var.getClass();
            gs3Var.c(of6.N0("VideoConvertFail"));
            vx0Var.a();
            nr8 nr8Var = this.c1.c;
            int i2 = -this.V1;
            this.V1 = i2;
            ol.B3(i2, nr8Var, null);
            return;
        }
        dhb dhbVar = this.d1;
        if (dhbVar != null && dhbVar.o()) {
            vx0Var.a();
            un unVar = dhbVar.w;
            int i3 = -this.V1;
            this.V1 = i3;
            ol.B3(i3, unVar, null);
            dhbVar.e();
            return;
        }
        vdb vdbVar = this.L1;
        int i4 = this.c;
        byte b = 0;
        if ((vdbVar == null || (!vdbVar.g && vdbVar.J0 == 0)) && (n = yg7.s1(i4).e0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = yg7.s1(i4).k5();
        w73 w73Var = this.a;
        boolean z2 = true;
        if (dhbVar != null && !this.L1.D0) {
            CharSequence text = dhbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((psb[]) spannable.getSpans(0, text.length(), psb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new b41(this.n, w73Var).Q(R.raw.voip_invite, 36, ol.O2(of6.M0(2131744221, null), wtb.Xc, 0, new hgb(this, (byte) 2), w73Var)).k(true);
                    int i5 = -this.V1;
                    this.V1 = i5;
                    ol.B3(i5, dhbVar, null);
                    return;
                }
            }
        }
        vdb vdbVar2 = this.L1;
        if (vdbVar2.g || vdbVar2.J0 != 0) {
            vdbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            vdbVar2.v0 = yg7.s1(i4).j1(this.O);
        }
        chb chbVar = this.Y0;
        chbVar.x(3, true);
        rfb rfbVar2 = new rfb(this.b, this.L1.I0, w73Var);
        rfbVar2.M0(this.L1.E0);
        rfbVar2.L0(this.L1.v0);
        rfbVar2.v1 = this.N;
        rfbVar2.K1 = new yfb(this, (byte) 15);
        rfbVar2.z0(!this.B0.i());
        ArrayList arrayList = this.J1;
        rfbVar2.I0(arrayList == null ? this.L1.r() : arrayList.size());
        rfbVar2.G0(false);
        CharSequence text2 = dhbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (iec iecVar : (iec[]) ((Spanned) text2).getSpans(0, text2.length(), iec.class)) {
                if (iecVar != null) {
                    try {
                        TLRPC.User X1 = yg7.s1(i4).X1(Long.valueOf(Long.parseLong(iecVar.getURL())));
                        if (X1 != null && !lhc.D(X1) && lhc.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(lhc.p(X1));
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
                        TLObject c2 = yg7.s1(i4).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !lhc.D(user)) {
                                i = i4;
                                if (user.id != 777000 && !lhc.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject c22 = yg7.s1(i8).c2(charSequence2);
                r17 = z4;
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    r17 = z4;
                    if (!user2.bot) {
                        r17 = z4;
                        if (!lhc.D(user2)) {
                            r17 = z4;
                            if (user2.id != 777000) {
                                r17 = z4;
                                if (!lhc.B(user2)) {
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
        rfbVar2.I1 = arrayList2;
        rfbVar2.M1 = new yfb(this, (byte) 16);
        rfbVar2.N1 = new yfb(this, (byte) 17);
        rfbVar2.J1 = new dgb(this, (byte) 11);
        this.r0 = rfbVar2;
        vdb vdbVar3 = this.L1;
        if (vdbVar3.K) {
            if (chbVar != null && !vdbVar3.f0 && this.g0 != 2) {
                vdbVar3.e0 = chbVar.getCurrentPosition();
                yfb yfbVar = new yfb(this, (byte) 18);
                yf9 yf9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = chbVar;
                viewArr[r17] = yf9Var;
                viewArr[2] = view;
                chbVar.g(yfbVar, viewArr);
            }
            rfb rfbVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            wfb wfbVar = new wfb(this, (byte) 28);
            if (bitmap != null) {
                rfbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            rfbVar3.R1 = bitmapDrawable;
            rfbVar3.S1 = wfbVar;
            is1 is1Var = rfbVar3.h1;
            if (is1Var != null) {
                for (View view2 : is1Var.getViewPages()) {
                    if (view2 instanceof mfb) {
                        mfb mfbVar = (mfb) view2;
                        mfbVar.h(false);
                        mfbVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new ggb(this, b));
        this.r0.show();
    }

    public final void Y(ihb ihbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (ihbVar != null) {
            this.G = ihbVar;
            this.K = ihbVar.a;
            rectF.set(ihbVar.c);
            this.H = ihbVar.b;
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, ds7.w1);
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
                        int i = wtb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, wtb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder T2 = ol.T2(of6.M0(2131747022, null));
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.U = T2;
                        alertDialog$Builder.j(of6.M0(2131747014, null), new dgb(this, (byte) 5));
                        alertDialog$Builder.g(of6.M0(2131751729, null), null);
                        pdVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, ds7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new wfb(this, (byte) 15));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = hx4.a().c;
        igb igbVar = this.A2;
        if (!arrayList.contains(igbVar)) {
            arrayList.add(igbVar);
        }
        int i = this.c;
        ds7.f(i).a(this, ds7.B5);
        ds7.f(i).a(this, ds7.c3);
    }

    public final void b0(Runnable runnable) {
        sgb sgbVar = this.C0;
        if (sgbVar == null || sgbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.c(new iya((Object) this, (Object) this.C0.getTextureView().getBitmap(), runnable, (byte) 22));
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
        fhb fhbVar = this.r;
        float f = fhbVar.a;
        float f2 = fhbVar.b;
        fhbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new iz1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(j63.h);
        this.k2.addListener(new pgb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new qgb(this, (byte) 1)).setListener(new cx((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(j63.h).start();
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
            zw4 zw4Var = this.N0;
            byte b = 0;
            if (zw4Var == null) {
                if (z) {
                    s(false);
                }
                zw4Var = this.N0;
                if (zw4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (zw4Var.V) {
                this.r2 = new zfb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            mva mvaVar = this.p2;
            if (mvaVar != null) {
                mvaVar.d();
                this.p2 = null;
            }
            zw4 zw4Var2 = this.N0;
            if (zw4Var2 == null) {
                if (z) {
                    s(false);
                }
                zw4Var2 = this.N0;
                if (zw4Var2 == null) {
                    return;
                }
            }
            zw4Var2.L = false;
            if (z && (ws3Var = this.O0) != null) {
                ws3Var.a(false);
            }
            fhb fhbVar = this.r;
            if (fhbVar != null) {
                fhbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            mhb mhbVar = this.n;
            float height = z ? 0.0f : (mhbVar.getHeight() - this.N0.h()) + (ol.n * 2.5f);
            mhbVar.getHeight();
            zw4 zw4Var3 = this.N0;
            zw4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                mva mvaVar2 = new mva(zw4Var3, mva.p, height);
                this.p2 = mvaVar2;
                mvaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new n32(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new egb(this, b));
                this.o2.addListener(new pgb(this, b2));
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
            ue4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // zr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jy n;
        if (i == ds7.B5) {
            db9 db9Var = this.P0;
            if (db9Var == null || this.W1) {
                return;
            }
            db9Var.h();
            return;
        }
        if (i == ds7.c3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = yg7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
                    vdb vdbVar = this.L1;
                    if (vdbVar == null || vdbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                wbb O1 = yg7.s1(i3).O1();
                int A = A();
                jy n2 = O1.n();
                if (n2 != null) {
                    if (n2.a(O1.a, A)) {
                        vdb vdbVar2 = this.L1;
                        if (vdbVar2 != null) {
                            if (!vdbVar2.g) {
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
        fhb fhbVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            fhbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        ds7.e().k(ds7.j1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new egb(this, b));
        this.F.addListener(new fn4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(j63.h);
        } else if (f > 0.0f || fhbVar.a < ol.M(20.0f)) {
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
        lzb lzbVar = this.F0;
        lzbVar.clearAnimation();
        sgb sgbVar = this.C0;
        if ((sgbVar != null && sgbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(lzbVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                lzbVar.setContentDescription(of6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            lzbVar.setContentDescription(of6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                lzbVar.setContentDescription(of6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            lzbVar.setContentDescription(of6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (lzbVar.n != i) {
            lzbVar.n = i;
            ValueAnimator valueAnimator = lzbVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                lzbVar.r = null;
            }
            lzbVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(lzbVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        vm2 vm2Var;
        if (z) {
            ek5 ek5Var = this.m1;
            if (ek5Var != null) {
                ek5Var.f(true);
            }
            ek5 ek5Var2 = this.n1;
            if (ek5Var2 != null) {
                ek5Var2.f(true);
            }
            ek5 ek5Var3 = this.l1;
            if (ek5Var3 != null) {
                ek5Var3.f(true);
            }
            ek5 ek5Var4 = this.X0;
            if (ek5Var4 != null) {
                ek5Var4.f(true);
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
        kgb kgbVar = this.R0;
        ak5 ak5Var = this.V0;
        ak5 ak5Var2 = this.U0;
        if (!z2) {
            ak5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            ak5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : ol.M(16.0f));
            ak5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            ak5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : ol.M(16.0f));
            kgbVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            kgbVar.setTranslationY((z || this.g0 != 0 || H()) ? ol.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ak5Var2, (Property<ak5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(ak5Var2, (Property<ak5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : ol.M(16.0f)), ObjectAnimator.ofFloat(ak5Var, (Property<ak5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(ak5Var, (Property<ak5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : ol.M(16.0f)), ObjectAnimator.ofFloat(kgbVar, (Property<kgb, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(kgbVar, (Property<kgb, Float>) property2, (z || this.g0 != 0 || H()) ? ol.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(j63.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        k79 k79Var = this.g1;
        if (k79Var == null) {
            k79 k79Var2 = new k79(R.raw.media_mute_unmute, ol.M(28.0f), ol.M(28.0f), true, null);
            this.g1 = k79Var2;
            k79Var2.G *= 1.5f;
            k79Var = k79Var2;
        }
        this.h1.setAnimation(k79Var);
        k79 k79Var3 = this.g1;
        if (!z2) {
            k79Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (k79Var3.b0 > 20) {
                k79Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
            return;
        }
        int i = k79Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        k79Var3.L(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        vdb vdbVar;
        Runnable runnable2;
        chb chbVar;
        be8 be8Var = this.C1;
        if (be8Var == null || (vdbVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        vdbVar.j |= be8Var.a();
        vdb vdbVar2 = this.L1;
        be8 be8Var2 = this.C1;
        File file = vdbVar2.Z0;
        if (file != null) {
            file.delete();
            vdbVar2.Z0 = null;
        }
        ms6 savedFilterState = be8Var2.getSavedFilterState();
        vdbVar2.a1 = savedFilterState;
        if (vdbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = be8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = vdbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, vdbVar2.k0 / 2.0f, vdbVar2.l0 / 2.0f);
                    matrix.postRotate(-vdbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    vdbVar2.n0.preScale(vdbVar2.k0 / createBitmap.getWidth(), vdbVar2.l0 / createBitmap.getHeight());
                    vdbVar2.k0 = createBitmap.getWidth();
                    vdbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = vdbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        vdbVar2.Z0.delete();
                    }
                    String k = vdb.k(vdbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    vdbVar2.Z0 = vdb.w(vdbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(vdbVar2.Z0));
                        } catch (Exception e) {
                            ue4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.c(new pf7((Object) vdbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            vdb vdbVar3 = this.L1;
            if (vdbVar3.K || (chbVar = this.Y0) == null) {
                return;
            }
            chbVar.set(vdbVar3);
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
        ahb ahbVar = this.i0;
        if (ahbVar.getMeasuredWidth() <= 0 || ahbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, ahbVar.getMeasuredWidth() / 2.0f, ahbVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(ahbVar.getMeasuredWidth() / ahbVar.getMeasuredHeight(), ahbVar.getMeasuredHeight() / ahbVar.getMeasuredWidth(), ahbVar.getMeasuredWidth() / 2.0f, ahbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / ahbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / ahbVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(ahbVar.getMeasuredWidth() / this.L1.i0, ahbVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(jy jyVar, boolean z) {
        if (this.B2) {
            return;
        }
        ugb ugbVar = new ugb(jyVar.b(), this.c, null, this.b, new tgb(this, (byte) 0));
        ugbVar.O1 = A();
        ugbVar.setOnDismissListener(new nx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        ugbVar.show();
    }

    public final void i() {
        sa8 sa8Var;
        if (this.K) {
            ahb ahbVar = this.i0;
            float left = ahbVar.getLeft();
            float top = ahbVar.getTop();
            float measuredWidth = ahbVar.getMeasuredWidth();
            float measuredHeight = ahbVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            fhb fhbVar = this.r;
            rectF.offset(fhbVar.getX(), fhbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            ol.W1(f, rectF2, rectF, rectF3);
            ahbVar.setAlpha(this.J);
            ahbVar.setTranslationX((rectF3.left - ahbVar.getLeft()) - fhbVar.getX());
            ahbVar.setTranslationY((rectF3.top - ahbVar.getTop()) - fhbVar.getY());
            ihb ihbVar = this.G;
            if (ihbVar != null && (sa8Var = ihbVar.f) != null) {
                sa8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            ahbVar.setScaleX(rectF3.width() / ahbVar.getMeasuredWidth());
            ahbVar.setScaleY(rectF3.height() / ahbVar.getMeasuredHeight());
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
            tmc tmcVar = this.K0;
            if (z2) {
                tmcVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(j63.h).withEndAction(new zfb(this, z, (byte) 2)).start();
                return;
            }
            tmcVar.clearAnimation();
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
        vdb vdbVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (vdbVar = this.L1) == null) {
            return;
        }
        vdbVar.f();
        this.L1.j |= this.w1.t0();
        vdb vdbVar2 = this.L1;
        ArrayList arrayList = vdbVar2.T0;
        if (arrayList == null) {
            vdbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        rgb rgbVar = this.w1;
        vdb vdbVar3 = this.L1;
        rgbVar.s0(vdbVar3.T0, false, false, false, false, vdbVar3);
        vdb vdbVar4 = this.L1;
        if (!vdbVar4.K) {
            vdbVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        vdb vdbVar5 = this.L1;
        boolean z = vdbVar5.K;
        boolean D = vdbVar5.D();
        this.L1.T0 = new ArrayList();
        rgb rgbVar2 = this.w1;
        vdb vdbVar6 = this.L1;
        Bitmap s0 = rgbVar2.s0(vdbVar6.T0, true, false, false, !z, vdbVar6);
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
        vdb vdbVar7 = this.L1;
        vdbVar7.P0 = null;
        vdbVar7.R0 = null;
        vdbVar7.Q0 = null;
        int i = this.c;
        pe4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        vdb vdbVar8 = this.L1;
        vdbVar7.P0 = pe4.L(br5.W(s0, compressFormat, vdbVar8.i0, vdbVar8.j0, 87), null, true, true);
        if (s0 != null && !s0.isRecycled()) {
            s0.recycle();
        }
        vdb vdbVar9 = this.L1;
        if (vdbVar9.u) {
            File file4 = vdbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                vdbVar9 = this.L1;
                vdbVar9.Y0 = null;
            }
            long j = vdbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = vdbVar9.x0;
                if (drawable == null) {
                    drawable = sr8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = vdb.w(i, "webp");
                    vdb vdbVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(vdbVar10.i0, vdbVar10.j0, Bitmap.Config.ARGB_8888);
                    vdb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            ue4.g(e2, true);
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
        vdb vdbVar11 = this.L1;
        if (vdbVar11.u) {
            File file5 = vdbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    ue4.g(e3, true);
                }
                vdbVar11 = this.L1;
                vdbVar11.X0 = null;
            }
            if (vdbVar11.u && vdbVar11.K) {
                int i2 = vdbVar11.k0;
                int i3 = vdbVar11.l0;
                c87 r0 = this.w1.r0();
                if (r0 != null) {
                    v77 v77Var = r0.t0;
                    if (v77Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((v77Var.getChildAt(0) instanceof ld2) && (photoImage = ((ld2) v77Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                        this.L1.X0 = vdb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        ue4.g(e4, true);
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
            rgb rgbVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            vdb vdbVar12 = this.L1;
            int i8 = vdbVar12.i0;
            Bitmap s02 = rgbVar3.s0(arrayList2, false, true, false, false, vdbVar12);
            vdb vdbVar13 = this.L1;
            pe4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            vdb vdbVar14 = this.L1;
            vdbVar13.R0 = pe4.L(br5.W(s02, compressFormat2, vdbVar14.i0, vdbVar14.j0, 87), null, true, true);
            if (s02 != null && !s02.isRecycled()) {
                s02.recycle();
            }
        }
        if (this.w1.I0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            vdb vdbVar15 = this.L1;
            pe4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            vdb vdbVar16 = this.L1;
            vdbVar15.Q0 = pe4.L(br5.W(blurBitmap, compressFormat3, vdbVar16.i0, vdbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        iad iadVar = this.W0;
        if (iadVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                ol.r(runnable);
            }
            hgb hgbVar = new hgb(this, (byte) 0);
            this.f2 = hgbVar;
            ol.e3(hgbVar, 2000L);
            return;
        }
        if (iadVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            iadVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                iadVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(iadVar, (Property<iad, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new s6a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                hgb hgbVar2 = new hgb(this, (byte) 1);
                this.f2 = hgbVar2;
                ol.e3(hgbVar2, 2000L);
            }
        }
    }

    public final void k() {
        vdb vdbVar;
        if (this.w1 == null || (vdbVar = this.L1) == null || !vdbVar.u) {
            return;
        }
        File file = vdbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                ue4.g(e, true);
            }
            vdbVar = this.L1;
            vdbVar.W0 = null;
        }
        vdbVar.W0 = vdb.w(this.c, "webp");
        rgb rgbVar = this.w1;
        vdb vdbVar2 = this.L1;
        Bitmap s0 = rgbVar.s0(vdbVar2.T0, false, false, true, this.P1 != 1, vdbVar2);
        try {
            try {
                s0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (s0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                ue4.g(e3, true);
            }
            this.L1.W0 = null;
            if (s0 == null || s0.isRecycled()) {
                return;
            }
        }
        s0.recycle();
    }

    public final void k0() {
        rfb rfbVar = this.r0;
        if (rfbVar != null) {
            rfbVar.dismiss();
            this.r0 = null;
        }
        rfb rfbVar2 = new rfb(this.b, 86400, this.a);
        rfbVar2.K0();
        rfbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? yg7.s1(this.c).j1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        rfbVar2.L0(inputPeer);
        rfbVar2.v1 = this.N;
        rfbVar2.K1 = new yfb(this, (byte) 19);
        rfbVar2.z0(false);
        rfbVar2.I0(1);
        rfbVar2.G0(false);
        rfbVar2.M1 = new yfb(this, (byte) 20);
        rfbVar2.J1 = new dgb(this, (byte) 12);
        this.r0 = rfbVar2;
        rfbVar2.show();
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
        ygb ygbVar;
        float f2;
        int i2;
        zgb zgbVar;
        int i3;
        float f3;
        vdb vdbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        td8 td8Var;
        rd8 rd8Var;
        ImageView imageView2;
        int i6;
        vdb vdbVar2;
        rgb rgbVar;
        rgb rgbVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        dhb dhbVar = this.d1;
        if (i != -1 && dhbVar != null && dhbVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        tra traVar = this.q0;
        hyb hybVar = this.a1;
        gs3 gs3Var = this.f1;
        gn4 gn4Var = this.o0;
        y81 y81Var = this.k1;
        n79 n79Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                gn4Var.setVisibility(0);
                dhbVar.setVisibility(0);
                rgb rgbVar3 = this.w1;
                if (rgbVar3 != null) {
                    rgbVar3.E0(null, true);
                }
                gs3Var.setVisibility(0);
                vdb vdbVar3 = this.L1;
                if (vdbVar3 == null || !vdbVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                traVar.setVisibility(0);
                if (this.P1 == 1) {
                    n79Var.setVisibility(0);
                    y81Var.setVisibility(0);
                } else {
                    vdb vdbVar4 = this.L1;
                    if (vdbVar4 != null && !TextUtils.isEmpty(vdbVar4.y)) {
                        n79Var.setVisibility(8);
                        y81Var.setVisibility(0);
                    }
                }
                hybVar.setVisibility(0);
            }
            if (i == 0 && (rgbVar2 = this.w1) != null) {
                rgbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (rgbVar = this.w1) != null) {
                rgbVar.X0.setLayerType(2, null);
            }
            rgb rgbVar4 = this.w1;
            if (rgbVar4 != null) {
                rgbVar4.I1.b(i != 0);
            }
            dhbVar.M.b(i != -1);
            t31.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            zd8 zd8Var = this.D1;
            if (zd8Var != null) {
                zd8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            mhb mhbVar = this.n;
            chb chbVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    ygb ygbVar2 = new ygb(this, activity, chbVar);
                    this.s1 = ygbVar2;
                    mhbVar.addView(ygbVar2.d);
                    mhbVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                vdb vdbVar5 = this.L1;
                if (vdbVar5 != null) {
                    this.s1.setEntry(vdbVar5);
                }
            } else if (i7 == 3) {
                chbVar.a();
                ygb ygbVar3 = this.s1;
                if (ygbVar3 != null) {
                    ygbVar3.a.setCropEditorDrawing(ygbVar3);
                    ygbVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    zgb zgbVar2 = new zgb(this, activity, chbVar);
                    this.t1 = zgbVar2;
                    mhbVar.addView(zgbVar2.e);
                    mhbVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                chbVar.a();
                zgb zgbVar3 = this.t1;
                if (zgbVar3 != null) {
                    zgbVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        be8 be8Var = this.C1;
        boolean z4 = be8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            be8 be8Var2 = this.C1;
            this.w2 = be8Var2;
            FrameLayout toolsView = be8Var2 != null ? be8Var2.getToolsView() : null;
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
            if (i7 == 1 && be8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(be8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, ol.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(gn4Var, (Property<gn4, Float>) property, f));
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
                    arrayList.add(ObjectAnimator.ofFloat(gn4Var, (Property<gn4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -ol.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, ol.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -ol.M(32.0f)));
                }
                ygbVar = this.s1;
                if (ygbVar == null) {
                    s53 s53Var = ygbVar.h;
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
                        ofFloat.addUpdateListener(new egb(this, (byte) 1));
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
                            ofFloat2.addUpdateListener(new egb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                zgbVar = this.t1;
                if (zgbVar != null) {
                    s53 s53Var4 = zgbVar.n;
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
                        ofFloat3.addUpdateListener(new egb(this, (byte) 3));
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
                        ofFloat4.addUpdateListener(new egb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(n79Var, (Property<n79, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((vdbVar = this.L1) == null || TextUtils.isEmpty(vdbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (vdbVar2 = this.L1) != null && vdbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(traVar, (Property<tra, Float>) property13, fArr12));
                        ahb ahbVar = this.i0;
                        if (i == i4) {
                            ahbVar.setPivotY(ahbVar.getMeasuredHeight() * 0.2f);
                            i5 = ol.M(164.0f);
                        } else if (i == 0) {
                            ahbVar.setPivotY(ahbVar.getMeasuredHeight() * 0.6f);
                            i5 = ol.M(40.0f);
                        } else if (i == 2) {
                            ahbVar.setPivotY(f);
                            i5 = hybVar.getContentHeight() + ol.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (ahbVar.getHeight() - ((int) ahbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(ahbVar, (Property<ahb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(ahbVar, (Property<ahb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(ahbVar, (Property<ahb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        td8Var = this.G1;
                        if (td8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(td8Var, (Property<td8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        rd8Var = this.F1;
                        if (rd8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(rd8Var, (Property<rd8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(dhbVar, (Property<dhb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        aeb aebVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(aebVar, (Property<aeb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(aebVar, (Property<aeb, Float>) property14, (i != -1 || i == 2) ? f5 : ol.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? ol.M(68.0f) : ol.M(64.0f) + (-(ol.M(12.0f) + dhbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - ol.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(n79Var, (Property<n79, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new qgb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (hybVar != null) {
                            vdb vdbVar6 = this.L1;
                            boolean z5 = (vdbVar6 == null || !vdbVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (hybVar.k0 != z5 || !z2) {
                                hybVar.k0 = z5;
                                if (!z2) {
                                    hybVar.j0.f(z5, true);
                                }
                                hybVar.invalidate();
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
                arrayList.add(ObjectAnimator.ofFloat(n79Var, (Property<n79, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((vdbVar = this.L1) == null || TextUtils.isEmpty(vdbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(traVar, (Property<tra, Float>) property13, fArr122));
                ahb ahbVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(ahbVar2, (Property<ahb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(ahbVar2, (Property<ahb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                td8Var = this.G1;
                if (td8Var != null) {
                }
                rd8Var = this.F1;
                if (rd8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(dhbVar, (Property<dhb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                aeb aebVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(aebVar2, (Property<aeb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(aebVar2, (Property<aeb, Float>) property142, (i != -1 || i == 2) ? f5 : ol.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? ol.M(68.0f) : ol.M(64.0f) + (-(ol.M(12.0f) + dhbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - ol.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(n79Var, (Property<n79, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (hybVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        ygbVar = this.s1;
        if (ygbVar == null) {
        }
        zgbVar = this.t1;
        if (zgbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(n79Var, (Property<n79, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((vdbVar = this.L1) == null || TextUtils.isEmpty(vdbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(traVar, (Property<tra, Float>) property132, fArr1222));
        ahb ahbVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(ahbVar22, (Property<ahb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(ahbVar22, (Property<ahb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        td8Var = this.G1;
        if (td8Var != null) {
        }
        rd8Var = this.F1;
        if (rd8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(dhbVar, (Property<dhb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        aeb aebVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(aebVar22, (Property<aeb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(aebVar22, (Property<aeb, Float>) property1422, (i != -1 || i == 2) ? f5 : ol.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? ol.M(68.0f) : ol.M(64.0f) + (-(ol.M(12.0f) + dhbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - ol.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(y81Var, (Property<y81, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(n79Var, (Property<n79, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(gs3Var, (Property<gs3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (hybVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        a66 a66Var = this.E;
        if (a66Var != null) {
            a66Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        sgb sgbVar;
        byte b = this.g0;
        vm2 vm2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !vm2Var.e && !H(), z);
        bhb bhbVar = this.B0;
        boolean i = bhbVar.i();
        wm2 wm2Var = this.H0;
        wm2Var.setSelected(i);
        c0(this.o0, vm2Var == null || !vm2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || vm2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (sgbVar = this.C0) == null || !sgbVar.a || vm2Var.e || bhbVar.i()) ? false : true, z);
        c0(wm2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || vm2Var.e) ? false : true, z);
        c0(this.I0, vm2Var.e, z);
        this.P0.e(z, bhbVar.i() ? bhbVar.getFilledProgress() : 0.0f);
        boolean z3 = vm2Var.e;
        ek5 ek5Var = this.o1;
        if (z3) {
            ek5Var.w();
        } else {
            ek5Var.f(true);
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
            this.u2 = yg7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = yg7.e1().getFloat("frontflash_warmth", 0.9f);
            in4 in4Var = this.s;
            in4Var.o = f;
            in4Var.n = in4.f(f);
            in4Var.g();
            in4Var.p = yg7.e1().getFloat("frontflash_intensity", 1.0f);
            in4Var.i();
        }
    }

    public final void n0() {
        lzb lzbVar = this.I0;
        lzbVar.setTranslationX(-0.0f);
        float alpha = (lzbVar.getAlpha() * ol.M(46.0f)) + 0.0f;
        mzb mzbVar = this.G0;
        mzbVar.setTranslationX(-alpha);
        float alpha2 = (mzbVar.getAlpha() * ol.M(46.0f)) + alpha;
        wm2 wm2Var = this.H0;
        wm2Var.setTranslationX(-alpha2);
        float alpha3 = (wm2Var.getAlpha() * ol.M(46.0f)) + alpha2;
        lzb lzbVar2 = this.F0;
        lzbVar2.setTranslationX(-alpha3);
        float alpha4 = (lzbVar2.getAlpha() * ol.M(46.0f)) + alpha3;
        gn4 gn4Var = this.o0;
        gn4Var.setTranslationX(0.0f);
        tw twVar = this.J0.a;
        twVar.setPadding((int) ((gn4Var.getAlpha() * ol.M(46.0f)) + 0.0f + ol.M(8.0f)), 0, (int) (alpha4 + ol.M(8.0f)), 0);
        twVar.invalidate();
    }

    public final void o() {
        sgb sgbVar = this.C0;
        if (sgbVar == null || sgbVar.getTextureView() == null) {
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
        k79 k79Var = this.i1;
        if (k79Var != null) {
            int[] iArr = k79Var.e;
            vdb vdbVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (vdbVar == null || !vdbVar.y0) ? 0 : iArr[0] - 1;
                k79Var.J(i2, false, true);
                this.i1.L(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (vdbVar != null && vdbVar.y0) {
                i = iArr[0];
            }
            k79Var.L(i);
            k79 k79Var2 = this.i1;
            if (k79Var2 != null) {
                k79Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            rfb rfbVar = this.r0;
            if (rfbVar != null) {
                rfbVar.dismiss();
                this.r0 = null;
            }
            vdb vdbVar = this.L1;
            long j = 0;
            byte b = 0;
            if (vdbVar != null && !vdbVar.h) {
                if ((this.w && vdbVar.g) || vdbVar.b != 0) {
                    vdbVar.j = false;
                }
                vdbVar.i(false);
            }
            this.L1 = null;
            mic micVar = this.S;
            chb chbVar = this.Y0;
            if (micVar == null || chbVar == null) {
                if (chbVar != null && !z) {
                    chbVar.set(null);
                }
                e(0.0f, z, new wfb(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                hx4.a().c(this.A2);
                int i = this.c;
                ds7.f(i).n(this, ds7.B5);
                ds7.f(i).n(this, ds7.c3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            llc llcVar = chbVar.E;
            if (llcVar != null) {
                llcVar.f0();
                chbVar.E.l0();
                chbVar.E = null;
            }
            llc llcVar2 = chbVar.y;
            if (llcVar2 != null) {
                j = llcVar2.S();
                chbVar.y.f0();
                chbVar.y.l0();
                chbVar.y = null;
            }
            llc llcVar3 = chbVar.e;
            if (llcVar3 != null) {
                j = llcVar3.S();
                chbVar.e.f0();
                chbVar.e.l0();
                chbVar.e = null;
            }
            micVar.a(Long.valueOf(j), new zfb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        wfb wfbVar = new wfb(this, (byte) 3);
        rgb rgbVar = this.w1;
        vdb vdbVar = this.L1;
        if (rgbVar == null || vdbVar == null) {
            wfbVar.run();
            return;
        }
        vdbVar.f();
        boolean t0 = rgbVar.t0();
        boolean z = rgbVar.I0.getPainting().E;
        Utilities.g.c(new lba(this, rgbVar, vdbVar.i0, vdbVar.j0, vdbVar, z, t0, wfbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new sgb(this, activity, yg7.e1().getBoolean("stories_camera", false));
        db9 db9Var = this.P0;
        if (db9Var != null) {
            db9Var.h0 = 0.0f;
            db9Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new dgb(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : ol.M(46.0f));
        this.B0.setCameraView(this.C0);
        if (yg7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            yg7.e1().edit().putInt("storyhint2", yg7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!cu3.g0(this.C0.getContext()) || !yg7.e1().getBoolean("dualcam", cu3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && yg7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        gd1 gd1Var = this.D0;
        if (gd1Var == null) {
            gd1Var = new gd1(activity, new yfb(this, (byte) 4));
            this.D0 = gd1Var;
        }
        gd1Var.a(this.C0);
        mz9 mz9Var = this.E0;
        if (mz9Var != null) {
            bhb bhbVar = this.B0;
            Object blurRenderNode = bhbVar.getBlurRenderNode();
            mz9Var.G = bhbVar;
            mz9Var.H = blurRenderNode;
            mz9Var.invalidate();
        }
    }

    public final boolean q0() {
        sgb sgbVar;
        if ((!this.Q1 && !this.R1) || (sgbVar = this.C0) == null || !sgbVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        vdb vdbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (vdbVar = this.L1) == null) {
            return;
        }
        boolean z = vdbVar.K;
        byte b = 1;
        chb chbVar = this.Y0;
        if (z) {
            bitmap = null;
        } else {
            if (vdbVar.Z0 == null) {
                q = chbVar.getPhotoBitmap();
            } else {
                dgb dgbVar = new dgb(this, (byte) 4);
                Point point = ol.q;
                q = vdb.q(dgbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            kkc textureView = chbVar.getTextureView();
            int orientation = chbVar.getOrientation();
            vdb vdbVar2 = this.L1;
            be8 be8Var = new be8(this.b, textureView, bitmap, null, orientation, vdbVar2 != null ? vdbVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = be8Var;
            this.r.addView(be8Var);
            zd8 zd8Var = this.D1;
            if (zd8Var != null) {
                zd8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            chbVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            rd8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            ahb ahbVar = this.i0;
            if (blurControl != null) {
                ahbVar.addView(blurControl);
            }
            td8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                ahbVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new xfb(this, b));
            this.C1.getCancelTextView().setOnClickListener(new xfb(this, (byte) 2));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(ol.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        zw4 zw4Var = this.N0;
        bhb bhbVar = this.B0;
        if (zw4Var != null) {
            boolean z2 = bhbVar != null && bhbVar.i();
            zw4 zw4Var2 = this.N0;
            if (z2 == zw4Var2.Q) {
                return;
            } else {
                zw4Var = zw4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (zw4Var != null) {
            v();
        }
        zw4 zw4Var3 = new zw4(this, this.c, this.b, this.a, this.n2, z, !z, bhbVar != null && bhbVar.i());
        this.N0 = zw4Var3;
        zw4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(bhbVar.i());
        this.N0.setMaxCount(Math.min(10, rm2.b() - bhbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new wfb(this, (byte) 17));
        byte b = 2;
        this.N0.setOnSelectListener(new eq2(this, z, b));
        this.N0.setOnSelectMultipleListener(new jl6(this, b));
        t86 t86Var = this.m2;
        if (t86Var != null) {
            xr0 xr0Var = this.N0.e;
            xr0Var.B = t86Var;
            xr0Var.k0();
        }
        this.n.addView(this.N0, sye.e(-1, -1, ds7.D1));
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
        vdb vdbVar;
        chb chbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        yf9 renderView;
        ahb ahbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        chb chbVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = chbVar2.getPaintSize();
        vdb vdbVar2 = this.L1;
        Bitmap decodeFile = (vdbVar2 == null || !(vdbVar2.c || vdbVar2.g || this.I1 != null) || (file2 = vdbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        vdb vdbVar3 = this.L1;
        boolean z6 = false;
        if (vdbVar3 == null || (!(vdbVar3.c || vdbVar3.g || this.I1 != null) || (file = vdbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                ahb ahbVar2 = this.i0;
                int measuredWidth = ahbVar2.getMeasuredWidth();
                int measuredHeight = ahbVar2.getMeasuredHeight();
                vdbVar = this.L1;
                if (vdbVar != null || vdbVar.M) {
                    chbVar = chbVar2;
                    z2 = false;
                } else {
                    chbVar = chbVar2;
                    z2 = true;
                }
                File file3 = vdbVar != null ? null : vdbVar.L;
                if (vdbVar == null && vdbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (vdbVar != null || vdbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = chbVar.getOrientation();
                vdb vdbVar4 = this.L1;
                ArrayList arrayList = vdbVar4 != null ? vdbVar4.T0 : null;
                cs6 cs6Var = new cs6();
                l10 l10Var = this.t0;
                chb chbVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                rgb rgbVar = new rgb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, vdbVar4, measuredWidth, measuredHeight, cs6Var, this.s0, this.a, l10Var, chbVar3);
                this.w1 = rgbVar;
                vdb vdbVar5 = this.L1;
                rgbVar.setHasAudio(vdbVar5 == null && vdbVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    ahbVar = ahbVar2;
                    ahbVar.addView(this.x1);
                } else {
                    ahbVar = ahbVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    ahbVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    ahbVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    ahbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    ahbVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new wfb(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new wfb(this, (byte) 14));
                rgb rgbVar2 = this.w1;
                rgbVar2.L0.setVisibility(0);
                rgbVar2.I0.setVisibility(0);
                rgbVar2.J0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        ahb ahbVar22 = this.i0;
        int measuredWidth2 = ahbVar22.getMeasuredWidth();
        int measuredHeight2 = ahbVar22.getMeasuredHeight();
        vdbVar = this.L1;
        if (vdbVar != null) {
        }
        chbVar = chbVar2;
        z2 = false;
        if (vdbVar != null) {
        }
        if (vdbVar == null) {
        }
        z3 = false;
        if (vdbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = chbVar.getOrientation();
        vdb vdbVar42 = this.L1;
        ArrayList arrayList2 = vdbVar42 != null ? vdbVar42.T0 : null;
        cs6 cs6Var2 = new cs6();
        l10 l10Var2 = this.t0;
        chb chbVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        rgb rgbVar3 = new rgb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, vdbVar42, measuredWidth2, measuredHeight2, cs6Var2, this.s0, this.a, l10Var2, chbVar32);
        this.w1 = rgbVar3;
        vdb vdbVar52 = this.L1;
        rgbVar3.setHasAudio(vdbVar52 == null && vdbVar52.y != null);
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
        this.w1.setOnDoneButtonClickedListener(new wfb(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new wfb(this, (byte) 14));
        rgb rgbVar22 = this.w1;
        rgbVar22.L0.setVisibility(0);
        rgbVar22.I0.setVisibility(0);
        rgbVar22.J0.setVisibility(0);
    }

    public final void u(boolean z) {
        gd1 gd1Var = this.D0;
        if (gd1Var != null) {
            gd1Var.f = null;
            Utilities.e.a((u39) gd1Var.h);
            this.D0 = null;
            bhb bhbVar = this.B0;
            if (bhbVar != null) {
                bhbVar.c.b(null);
            }
        }
        mz9 mz9Var = this.E0;
        if (mz9Var != null) {
            mz9Var.G = null;
            mz9Var.H = null;
            mz9Var.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new wfb(this, (byte) 9));
                return;
            }
            b0(new wfb(this, (byte) 10));
            this.C0.destroy(true, null);
            ol.C2(this.C0);
            bhb bhbVar2 = this.B0;
            if (bhbVar2 != null) {
                bhbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        zw4 zw4Var = this.N0;
        if (zw4Var == null) {
            return;
        }
        this.n.removeView(zw4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        mva mvaVar = this.p2;
        if (mvaVar != null) {
            mvaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        be8 be8Var = this.C1;
        if (be8Var == null) {
            return;
        }
        be8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        ahb ahbVar = this.i0;
        if (textureView != null) {
            ahbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        rd8 rd8Var = this.F1;
        if (rd8Var != null) {
            ahbVar.removeView(rd8Var);
            this.F1 = null;
        }
        td8 td8Var = this.G1;
        if (td8Var != null) {
            ahbVar.removeView(td8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        rgb rgbVar = this.w1;
        if (rgbVar != null) {
            rgbVar.L0.removeAllViews();
            rgb rgbVar2 = this.w1;
            fd1 fd1Var = rgbVar2.e2;
            if (fd1Var != null) {
                fd1Var.b.c();
                gd1 gd1Var = fd1Var.c;
                if (gd1Var != null) {
                    gd1Var.e();
                    fd1Var.c = null;
                }
            }
            rgbVar2.I0.h();
            rgbVar2.L0.setVisibility(8);
            rgbVar2.K0.setVisibility(8);
            rgbVar2.y0.postRunnable(new qk6((byte) 12));
            q18 q18Var = rgbVar2.i2;
            if (q18Var != null) {
                q18Var.dismiss();
            }
            jo2 jo2Var = rgbVar2.N1;
            if (jo2Var != null) {
                jo2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            yf9 yf9Var = this.x1;
            ahb ahbVar = this.i0;
            if (yf9Var != null) {
                ahbVar.removeView(yf9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                ahbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                ahbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                ahbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                ahbVar.removeView(view4);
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
