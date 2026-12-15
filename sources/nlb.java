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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class nlb implements kv7 {
    public static nlb H2;
    public mn2 A0;
    public View A1;
    public final ikb A2;
    public final blb B0;
    public View B1;
    public boolean B2;
    public skb C0;
    public oh8 C1;
    public boolean C2;
    public ud1 D0;
    public final mh8 D1;
    public boolean D2;
    public final r86 E;
    public final x2a E0;
    public TextureView E1;
    public xkb E2;
    public ValueAnimator F;
    public final o3c F0;
    public eh8 F1;
    public float F2;
    public ilb G;
    public final p3c G0;
    public gh8 G1;
    public ValueAnimator G2;
    public float H;
    public final rn2 H0;
    public File H1;
    public final RectF I;
    public final o3c I0;
    public ArrayList I1;
    public float J;
    public final qn2 J0;
    public ArrayList J1;
    public boolean K;
    public final tqc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public whb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public fy4 N0;
    public long N1;
    public long O;
    public st3 O0;
    public boolean O1;
    public boolean P;
    public final se9 P0;
    public int P1;
    public final qo Q;
    public final o61 Q0;
    public boolean Q1;
    public Runnable R;
    public final kkb R0;
    public boolean R1;
    public nmc S;
    public final ko4 S0;
    public boolean S1;
    public int T;
    public final ko4 T0;
    public boolean T1;
    public int U;
    public final om5 U0;
    public float U1;
    public int V;
    public final om5 V0;
    public int V1;
    public boolean W;
    public final hed W0;
    public boolean W1;
    public boolean X;
    public final sm5 X0;
    public boolean X1;
    public boolean Y;
    public final clb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final s83 a;
    public int a0;
    public final k2c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final kqc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final bv8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final dlb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final jkb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final ct3 f1;
    public Runnable f2;
    public byte g0;
    public ab9 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final db9 h1;
    public efb h2;
    public final alb i0;
    public ab9 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final n91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final sm5 l1;
    public boolean l2;
    public final bib m0;
    public final sm5 m1;
    public kb6 m2;
    public final mlb n;
    public final FrameLayout n0;
    public final sm5 n1;
    public gu6 n2;
    public final ko4 o0;
    public final sm5 o1;
    public ValueAnimator o2;
    public final dba p0;
    public final cv8 p1;
    public jza p2;
    public final sva q0;
    public final kfc q1;
    public Boolean q2;
    public final flb r;
    public rjb r0;
    public kd1 r1;
    public yjb r2;
    public final mo4 s;
    public final cn0 s0;
    public ykb s1;
    public AnimatorSet s2;
    public final v10 t0;
    public zkb t1;
    public boolean t2;
    public final lz8 u0;
    public final k2c u1;
    public int u2;
    public boolean v0;
    public final o61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public rkb w1;
    public jlb w2;
    public long x;
    public String x0;
    public lj9 x1;
    public boolean x2;
    public elb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public wjb y2;
    public pjb z0;
    public View z1;
    public f33 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [ikb] */
    public nlb(Activity activity, int i) {
        s83 s83Var = new s83();
        this.a = s83Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new qo((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new pjb();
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
        nkb nkbVar = new nkb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new my4() { // from class: ikb
            @Override // my4
            public final void a(jy4 jy4Var, int[] iArr) {
                se9 se9Var = nlb.this.P0;
                if (se9Var != null) {
                    se9Var.h();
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
        bm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        mlb mlbVar = new mlb(this, activity);
        this.n = mlbVar;
        byte b = 7;
        ckb ckbVar = new ckb(this, b);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(mlbVar, ckbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        mo4 mo4Var = new mo4(activity, windowManager, this.n, layoutParams);
        this.s = mo4Var;
        mo4Var.a(new vkb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        mlb mlbVar2 = this.n;
        flb flbVar = new flb(this, activity);
        this.r = flbVar;
        mlbVar2.addView(flbVar);
        flb flbVar2 = this.r;
        alb albVar = new alb(this, activity);
        this.i0 = albVar;
        flbVar2.addView(albVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new cn0(this.i0);
        this.t0 = new v10();
        flb flbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        flbVar3.addView(frameLayout);
        flb flbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        flbVar4.addView(frameLayout2);
        flb flbVar5 = this.r;
        bib bibVar = new bib((byte) 1, activity, this);
        this.m0 = bibVar;
        flbVar5.addView(bibVar);
        byte b2 = 8;
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        flb flbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        flbVar6.addView(frameLayout3);
        e41.a(this.n, new zz((byte) 16));
        blb blbVar = new blb(this, activity, this.s0, this.r, s83Var);
        this.B0 = blbVar;
        mlb mlbVar3 = this.n;
        Objects.requireNonNull(mlbVar3);
        byte b3 = 20;
        blbVar.setCancelGestures(new u8b(mlbVar3, b3));
        this.B0.setResetState(new wjb(this, (byte) 21));
        this.i0.addView(this.B0, x2f.e(-1, -1, ov7.D1));
        this.B0.setOnClickListener(new ekb(this, (byte) 13));
        alb albVar2 = this.i0;
        boolean z = this.K;
        albVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        alb albVar3 = this.i0;
        float M = bm.M(12.0f);
        sj sjVar = zrc.a;
        albVar3.setOutlineProvider(new xrc(0, M));
        this.i0.setClipToOutline(true);
        wjb wjbVar = new wjb(this, (byte) 22);
        mh8 mh8Var = new mh8(activity);
        mh8Var.a = new TextPaint(1);
        mh8Var.b = new TextPaint(1);
        f73 f73Var = f73.h;
        mh8Var.s = new gn(mh8Var, 0L, 350L, f73Var);
        mh8Var.J = new e38(mh8Var, b3);
        mh8Var.y = wjbVar;
        this.D1 = mh8Var;
        clb clbVar = new clb(this, activity, this.s0, this.t0);
        this.Y0 = clbVar;
        clbVar.setCollageView(this.B0);
        clb clbVar2 = this.Y0;
        clbVar2.w = new wjb(this, (byte) 23);
        clbVar2.setOnTapListener(new wjb(this, (byte) 24));
        this.Y0.setVisibility(8);
        clb clbVar3 = this.Y0;
        clbVar3.O = new wjb(this, (byte) 25);
        this.i0.addView(clbVar3, x2f.e(-1, -1, ov7.D1));
        this.i0.addView(this.D1, x2f.e(-1, -1, ov7.D1));
        mlb mlbVar4 = this.n;
        byte b4 = 13;
        dlb dlbVar = new dlb(this, activity, mlbVar4, mlbVar4, this.r, s83Var, this.s0);
        this.d1 = dlbVar;
        dlbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new gja((byte) 21));
        e41.a(this.m0, new dz(this, (byte) 23));
        this.d1.setOnHeightUpdate(new xjb(this, (byte) 14));
        byte b5 = 5;
        this.d1.setOnPeriodUpdate(new xjb(this, b5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new xjb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new xjb(this, b));
        lz8 lz8Var = new lz8(b4, activity, this);
        this.u0 = lz8Var;
        this.r.addView(lz8Var);
        k2c k2cVar = new k2c(activity, this.r, this.i0, s83Var, this.s0);
        this.a1 = k2cVar;
        k2cVar.setOnTimelineClick(new wjb(this, (byte) 17));
        this.a1.setOnHeightChange(new wjb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, x2f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        kqc kqcVar = new kqc(activity);
        this.b1 = kqcVar;
        kqcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, x2f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, x2f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, x2f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        k2c k2cVar2 = new k2c(activity, this.r, this.i0, s83Var, this.s0);
        this.u1 = k2cVar2;
        k2cVar2.Y0 = true;
        k2cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, x2f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        jkb jkbVar = new jkb(this, activity, s83Var, this.s0);
        this.e1 = jkbVar;
        jkbVar.setVisibility(8);
        this.m0.addView(this.e1, x2f.e(-1, -2, 85));
        ko4 ko4Var = new ko4(activity);
        this.o0 = ko4Var;
        ko4Var.setContentDescription(fi6.M0(2131754874, null));
        ko4 ko4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ko4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        ko4 ko4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ko4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(vxb.c0(553648127, 1, -1));
        this.o0.setOnClickListener(new ekb(this, (byte) 2));
        this.j0.addView(this.o0, x2f.e(56, 56, 51));
        this.s.a(this.o0);
        dba dbaVar = new dba(activity, i);
        this.p0 = dbaVar;
        dbaVar.a(false, false);
        this.p0.setOnClickListener(new gy8(this, activity, (byte) 29));
        this.j0.addView(this.p0, x2f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        sva svaVar = new sva(activity);
        this.q0 = svaVar;
        svaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(bm.o());
        this.q0.l(fi6.M0(2131745995, null), false);
        this.q0.getPaint().setShadowLayer(bm.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(bm.M(144.0f));
        this.j0.addView(this.q0, x2f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, x2f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        xjb xjbVar = new xjb(this, b2);
        mlb mlbVar5 = this.n;
        ct3 ct3Var = new ct3(activity);
        ct3Var.x = true;
        ct3Var.y = true;
        ct3Var.h = xjbVar;
        ct3Var.a = i;
        ct3Var.b = mlbVar5;
        ct3Var.setScaleType(scaleType);
        ct3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        ct3Var.setBackground(vxb.c0(553648127, 1, -1));
        ct3Var.setVisibility(8);
        ct3Var.setAlpha(0.0f);
        ct3Var.setOnClickListener(new vh3(ct3Var, b5));
        ct3Var.f = new nk2(bm.M(18.0f), bm.M(2.0f), -1);
        ct3Var.d();
        this.f1 = ct3Var;
        sm5 sm5Var = new sm5(activity, 1);
        sm5Var.o(1.0f, -71.0f);
        sm5Var.d = 2000L;
        sm5Var.V = false;
        sm5Var.I.r(true, false);
        this.l1 = sm5Var;
        sm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.l1, x2f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        db9 db9Var = new db9(activity);
        this.h1 = db9Var;
        db9Var.setScaleType(scaleType);
        db9 db9Var2 = this.h1;
        whb whbVar = this.L1;
        db9Var2.setImageResource((whbVar == null || !whbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(vxb.c0(553648127, 1, -1));
        this.h1.setOnClickListener(new ekb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        n91 n91Var = new n91(activity);
        this.k1 = n91Var;
        n91Var.setBackground(vxb.c0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new ekb(this, (byte) 4));
        this.k0.addView(this.k1, x2f.r(46, 56, 53));
        this.k0.addView(this.h1, x2f.r(46, 56, 53));
        this.k0.addView(this.f1, x2f.e(46, 56, 53));
        o3c o3cVar = new o3c(activity);
        this.F0 = o3cVar;
        o3cVar.setBackground(vxb.c0(553648127, 1, -1));
        this.F0.setOnClickListener(new ekb(this, b5));
        this.F0.setOnLongClickListener(new yt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, x2f.e(56, 56, 53));
        p3c p3cVar = new p3c(activity);
        this.G0 = p3cVar;
        p3cVar.setContentDescription(fi6.M0(2131754882, null));
        this.G0.setOnClickListener(new ekb(this, (byte) 6));
        boolean g0 = yu3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, x2f.e(56, 56, 53));
        rn2 rn2Var = new rn2(activity);
        this.H0 = rn2Var;
        rn2Var.setContentDescription(fi6.M0(2131754891, null));
        this.H0.setBackground(vxb.c0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (mn2) mn2.a().get(6);
        }
        this.H0.setOnClickListener(new ekb(this, (byte) 7));
        this.H0.a(new nn2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, x2f.e(56, 56, 53));
        o3c o3cVar2 = new o3c(activity);
        this.I0 = o3cVar2;
        o3cVar2.setContentDescription(fi6.M0(2131754890, null));
        this.I0.setBackground(vxb.c0(553648127, 1, -1));
        this.I0.a(new nn2(new mn2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new ekb(this, b2));
        this.s.a(this.I0);
        this.j0.addView(this.I0, x2f.e(56, 56, 53));
        qn2 qn2Var = new qn2(activity, this.s);
        this.J0 = qn2Var;
        qn2Var.a.A0(6);
        this.J0.setSelected((mn2) null);
        this.J0.setOnLayoutClick(new xjb(this, (byte) 9));
        this.j0.addView(this.J0, x2f.e(-1, 56, 53));
        sm5 sm5Var2 = new sm5(activity, 1);
        sm5Var2.o(1.0f, -20.0f);
        sm5Var2.d = 5000L;
        sm5Var2.j(true);
        sm5Var2.u(fi6.M0(2131744273, null));
        sm5Var2.r0 = new dxa((byte) 6);
        this.m1 = sm5Var2;
        sm5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.m1, x2f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        sm5 sm5Var3 = new sm5(activity, 2);
        sm5Var3.o(0.0f, 28.0f);
        sm5Var3.d = 5000L;
        sm5Var3.q(true);
        this.n1 = sm5Var3;
        this.j0.addView(sm5Var3, x2f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        sm5 sm5Var4 = new sm5(activity, 1);
        sm5Var4.o(1.0f, -20.0f);
        sm5Var4.d = 5000L;
        sm5Var4.u(fi6.M0(2131744261, null));
        this.o1 = sm5Var4;
        sm5Var4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.o1, x2f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        tqc tqcVar = new tqc(activity);
        Paint paint = new Paint(1);
        tqcVar.a = paint;
        Paint paint2 = new Paint(1);
        tqcVar.b = paint2;
        tqcVar.e = new gn(tqcVar, 0L, 250L, f73Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        io ioVar = new io(false, true, true);
        tqcVar.c = ioVar;
        ioVar.n(0.3f, 250L, f73Var);
        ioVar.w(bm.M(13.0f));
        ioVar.u(-1);
        ioVar.x(bm.o());
        ioVar.setCallback(tqcVar);
        ioVar.b = 1;
        tqcVar.a(0L, false);
        this.K0 = tqcVar;
        i0(false, false);
        this.j0.addView(this.K0, x2f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.M();
        se9 se9Var = new se9(activity);
        this.P0 = se9Var;
        se9Var.setDelegate(nkbVar);
        se9 se9Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        se9Var2.o0 = -1.0f;
        se9Var2.p0 = z2;
        se9Var2.invalidate();
        this.l0.addView(this.P0, x2f.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        o61 o61Var = new o61(s83Var, activity, true);
        this.Q0 = o61Var;
        o61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(fi6.M0(2131748506, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, x2f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new ekb(this, (byte) 9));
        sm5 sm5Var5 = new sm5(activity, 3);
        sm5Var5.q(true);
        sm5Var5.u(fi6.M0(2131744271, null));
        sm5Var5.h = bm.M(320.0f);
        sm5Var5.d = 5000L;
        sm5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = sm5Var5;
        this.l0.addView(sm5Var5, x2f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        hed hedVar = new hed(activity);
        this.W0 = hedVar;
        hedVar.N = false;
        hedVar.setAlpha(0.0f);
        this.l0.addView(this.W0, x2f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new ckb(this, b2));
        hed hedVar2 = this.W0;
        this.U1 = 0.0f;
        hedVar2.b(false, 0.0f);
        x2a x2aVar = new x2a(activity, i, new wjb(this, (byte) 20));
        this.E0 = x2aVar;
        x2aVar.c = new xjb(this, (byte) 10);
        this.l0.addView(x2aVar, x2f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        kkb kkbVar = new kkb(this, activity);
        this.R0 = kkbVar;
        kkbVar.setOnSwitchModeListener(new xjb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new xjb(this, (byte) 12));
        this.n0.addView(this.R0, x2f.e(-1, 48, 55));
        this.s.a(this.R0);
        ko4 ko4Var4 = new ko4(activity);
        this.S0 = ko4Var4;
        ko4Var4.setContentDescription(fi6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(vxb.c0(553648127, 1, -1));
        this.n0.addView(this.S0, x2f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new ekb(this, (byte) 10));
        ko4 ko4Var5 = new ko4(activity);
        this.T0 = ko4Var5;
        ko4Var5.setContentDescription(fi6.M0(2131748508, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(vxb.c0(553648127, 1, -1));
        this.n0.addView(this.T0, x2f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new ekb(this, (byte) 11));
        om5 om5Var = new om5(activity);
        this.U0 = om5Var;
        this.n0.addView(om5Var, x2f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        om5 om5Var2 = new om5(activity);
        this.V0 = om5Var2;
        om5Var2.a.t(fi6.M0(2131744260, null), false, true);
        om5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, x2f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        o61 o61Var2 = new o61(s83Var, activity, true);
        o61Var2.setRoundRadius(24);
        this.v1 = o61Var2;
        o61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(fi6.M0(2131744246, null), false, true);
        this.v1.setOnClickListener(new ekb(this, (byte) 12));
        this.n0.addView(this.v1, x2f.d(-1, 48.0f, ov7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        bv8 bv8Var = new bv8(activity);
        bv8Var.b = new ArrayList();
        bv8Var.e = true;
        bv8Var.h = true;
        View view = new View(activity);
        bv8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        bv8Var.addView(view, x2f.e(-1, -1, ov7.D1));
        bv8Var.a(0, R.drawable.media_draw, fi6.M0(2131754809, null));
        bv8Var.a(2, R.drawable.msg_photo_sticker, fi6.M0(2131754751, null));
        bv8Var.a(1, R.drawable.msg_photo_text2, fi6.M0(2131754802, null));
        bv8Var.a(3, R.drawable.media_crop, fi6.M0(2131751658, null));
        bv8Var.a(4, R.drawable.msg_photo_settings, fi6.M0(2131754806, null));
        String M0 = fi6.M0(2131745274, null);
        bv8Var.d = M0;
        bv8Var.e = true;
        av8 av8Var = new av8(bv8Var, activity, M0, true);
        bv8Var.c = av8Var;
        av8Var.setContentDescription(fi6.M0(2131745274, null));
        bv8Var.addView(bv8Var.c, x2f.c(-2.0f, -2));
        bv8Var.e();
        this.c1 = bv8Var;
        bv8Var.setVisibility(8);
        this.c1.setOnClickListener(new xjb(this, (byte) 13));
        this.n0.addView(this.c1, x2f.e(-1, 52, 23));
        kfc kfcVar = new kfc(activity);
        this.q1 = kfcVar;
        kfcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, x2f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        cv8 cv8Var = new cv8(activity, i, s83Var);
        this.p1 = cv8Var;
        this.i0.addView(cv8Var, x2f.e(-1, -1, ov7.D1));
        m0(false);
    }

    public static nlb D(Activity activity, int i) {
        nlb nlbVar = H2;
        if (nlbVar != null && (nlbVar.b != activity || nlbVar.c != i)) {
            nlbVar.p(false);
            nlbVar = null;
            H2 = null;
        }
        if (nlbVar != null) {
            return nlbVar;
        }
        nlb nlbVar2 = new nlb(activity, i);
        H2 = nlbVar2;
        return nlbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = o40.e(context, R.drawable.story_camera);
        int M = bm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new wkb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        nlb nlbVar = H2;
        if (nlbVar != null) {
            nlbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        whb whbVar = this.L1;
        if (whbVar != null) {
            return whbVar.r();
        }
        return 1;
    }

    public final String B() {
        skb skbVar = this.C0;
        if (skbVar == null || skbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.v2.get(this.u2);
    }

    public final st3 C() {
        if (this.O0 == null) {
            st3 st3Var = new st3(this.b);
            this.O0 = st3Var;
            this.l0.addView(st3Var, x2f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        skb skbVar = this.C0;
        if (skbVar == null || skbVar.getCameraSession() == null) {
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
            ab9 ab9Var = new ab9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
            this.i1 = ab9Var;
            ab9Var.h = true;
            whb whbVar = this.L1;
            if (whbVar == null || !whbVar.y0) {
                ab9Var.L(0);
                this.i1.I(0);
            } else {
                ab9Var.I(35);
                this.i1.L(36);
            }
            this.i1.a0 = true;
            int u0 = vxb.u0(vxb.D9, this.a);
            this.i1.M(u0, "Sunny");
            this.i1.M(u0, "Path 6");
            this.i1.M(u0, "Path");
            this.i1.M(u0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(vxb.c0(553648127, 1, -1));
            this.j1.setOnClickListener(new ekb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, x2f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        rkb rkbVar = this.w1;
        if (rkbVar == null) {
            return;
        }
        this.w2 = null;
        rkbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-bm.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(bm.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-bm.M(32.0f));
        this.w1.setVisibility(8);
    }

    public final boolean H() {
        return !this.b2 && (this.B0.i() ? this.B0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        fy4 fy4Var;
        if (this.X || (fy4Var = this.N0) == null) {
            return false;
        }
        return fy4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) bm.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m)));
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
        whb whbVar;
        whb whbVar2;
        o61 o61Var;
        sva svaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        whb whbVar3;
        whb whbVar4;
        whb whbVar5;
        whb whbVar6;
        skb skbVar;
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
        bv8 bv8Var = this.c1;
        if (bv8Var != null) {
            bv8Var.b(i == 1, z);
        }
        qn2 qn2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !qn2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !qn2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || qn2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        blb blbVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (skbVar = this.C0) == null || !skbVar.a || qn2Var.e || blbVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || qn2Var.e) ? false : true, z);
        m0(z);
        ct3 ct3Var = this.f1;
        n91 n91Var = this.k1;
        db9 db9Var = this.h1;
        k2c k2cVar = this.u1;
        k2c k2cVar2 = this.a1;
        o61 o61Var2 = this.v1;
        sva svaVar2 = this.q0;
        dlb dlbVar = this.d1;
        om5 om5Var = this.V0;
        om5 om5Var2 = this.U0;
        x2a x2aVar = this.E0;
        clb clbVar = this.Y0;
        bib bibVar = this.m0;
        kkb kkbVar = this.R0;
        se9 se9Var = this.P0;
        if (!z) {
            skb skbVar2 = this.C0;
            if (skbVar2 != null) {
                skbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            clbVar.setAlpha(((i != 1 || blbVar.i()) && i != 2) ? 0.0f : 1.0f);
            blbVar.setAlpha((i == 0 || (i == 1 && blbVar.i())) ? 1.0f : 0.0f);
            se9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            se9Var.setTranslationY(i == 0 ? 0.0f : bm.M(16.0f));
            x2aVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            kkbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            kkbVar.setTranslationY((i != 0 || H()) ? bm.M(16.0f) : 0.0f);
            om5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            om5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            bibVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            bibVar.setTranslationY((i == 1 || i == 2) ? 0.0f : bm.M(12.0f));
            dlbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            db9Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            n91Var.setAlpha((i != 1 || (this.P1 != 1 && ((whbVar2 = this.L1) == null || TextUtils.isEmpty(whbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            ct3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (whbVar = this.L1) != null && whbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            k2cVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            k2cVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            svaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            o61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        skb skbVar3 = this.C0;
        if (skbVar3 != null) {
            o61Var = o61Var2;
            svaVar = svaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(skbVar3, (Property<skb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            o61Var = o61Var2;
            svaVar = svaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || blbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(clbVar, (Property<clb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && blbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(blbVar, (Property<blb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(se9Var, (Property<se9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : bm.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(se9Var, (Property<se9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(x2aVar, (Property<x2a, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(kkbVar, (Property<kkb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(kkbVar, (Property<kkb, Float>) property2, (i != 0 || H()) ? bm.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(om5Var2, (Property<om5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(om5Var, (Property<om5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(bibVar, (Property<bib, Float>) property, ((i == 1 && ((whbVar6 = this.L1) == null || whbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((whbVar5 = this.L1) == null || whbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = bm.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(bibVar, (Property<bib, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(dlbVar, (Property<dlb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(svaVar, (Property<sva, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(o61Var, (Property<o61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(k2cVar2, (Property<k2c, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(k2cVar, (Property<k2c, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(db9Var, (Property<db9, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property, (i == 1 || (this.P1 != 1 && ((whbVar4 = this.L1) == null || TextUtils.isEmpty(whbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ct3Var, (Property<ct3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (whbVar3 = this.L1) != null && whbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<hed, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new okb(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(f73.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(bibVar, (Property<bib, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(dlbVar, (Property<dlb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(svaVar, (Property<sva, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(o61Var, (Property<o61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(k2cVar2, (Property<k2c, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(k2cVar, (Property<k2c, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(db9Var, (Property<db9, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property, (i == 1 || (this.P1 != 1 && ((whbVar4 = this.L1) == null || TextUtils.isEmpty(whbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ct3Var, (Property<ct3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<hed, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new okb(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(f73.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        efb efbVar = this.h2;
        if (efbVar != null) {
            bm.r(efbVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new efb(this, runnable, (byte) 26);
        clb clbVar = this.Y0;
        clbVar.setAlpha(0.0f);
        clbVar.setVisibility(0);
        clbVar.n(this.L1, this.h2, j);
        clbVar.q(this.L1, false);
        bm.g3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        whb whbVar;
        whb whbVar2;
        whb whbVar3;
        rkb rkbVar;
        whb whbVar4;
        rkb rkbVar2;
        rkb rkbVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            dlb dlbVar = this.d1;
            if (dlbVar != null && dlbVar.O1) {
                dlbVar.N1 = false;
                dlbVar.z(false, false);
                return false;
            }
            if (this.R1) {
                se9 se9Var = this.P0;
                if (se9Var.s0) {
                    se9Var.s0 = false;
                    se9Var.w0 = SystemClock.elapsedRealtime();
                    se9Var.v0 = true;
                    ((nkb) se9Var.a).e(false);
                    se9Var.K.c(false);
                    se9Var.L.c(false);
                    se9Var.M.c(false);
                    se9Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !dlbVar.p()) {
                jkb jkbVar = this.e1;
                if (jkbVar.N) {
                    jkbVar.d(false, true);
                    return false;
                }
                fy4 fy4Var = this.N0;
                if (fy4Var != null) {
                    t7 t7Var = fy4Var.H;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (fy4Var.w.c()) {
                        bm.w1(searchField);
                        return false;
                    }
                    fy4Var.y.G(t7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (rkbVar3 = this.w1) == null || !rkbVar3.r0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    blb blbVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = blbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((vn2) obj).n != null) {
                                blbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((whbVar2 = this.L1) == null || (!whbVar2.n && !whbVar2.u)) && !this.v0)) {
                        if (whbVar2 != null && whbVar2.g && ((rkbVar2 = this.w1) == null || !rkbVar2.l0())) {
                            whb whbVar5 = this.L1;
                            if (!whbVar5.j) {
                            }
                        }
                        rkb rkbVar4 = this.w1;
                        if (rkbVar4 == null || !rkbVar4.r0()) {
                            if (this.w0 == 0 && (((this.M1 && !blbVar.i() && (((rkbVar = this.w1) == null || !rkbVar.l0()) && ((whbVar4 = this.L1) == null || whbVar4.Z0 == null))) || !this.c1.h) && (((whbVar3 = this.L1) == null || !whbVar3.g || (!whbVar3.n && !whbVar3.u)) && !this.v0 && (whbVar3 == null || !whbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            s83 s83Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s83Var, this.b);
                            String M0 = fi6.M0(2131751364, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = fi6.M0(2131746920, null);
                            whb whbVar6 = this.L1;
                            if (whbVar6 != null && !whbVar6.g && !whbVar6.o) {
                                alertDialog$Builder.h(fi6.M0(whbVar6.c ? 2131744210 : 2131744042, null), new ckb(this, (byte) 9));
                            }
                            whb whbVar7 = this.L1;
                            alertDialog$Builder.j(fi6.M0((whbVar7 == null || !whbVar7.c || whbVar7.g) ? 2131751365 : 2131744243, null), new ckb(this, (byte) 10));
                            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                            deVar.show();
                            View d = deVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = vxb.k7;
                                xyb.X((TextView) d, i2, s83Var);
                                tv9 V = vxb.V(hp2.o(vxb.u0(i2, s83Var), 51), 6, 6);
                                tyb g = xyb.g(i2, 51);
                                d.setBackground(V);
                                xyb.j(d, V, null, g, s83Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (whbVar = this.L1) == null || whbVar.b0) {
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
        se9 se9Var = this.P0;
        if (i == 0) {
            u(false);
            se9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        dlb dlbVar = this.d1;
        bib bibVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            bibVar.setVisibility(i2 == 1 ? 0 : 8);
            dlbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        kqc kqcVar = this.b1;
        clb clbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            bibVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            clbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            kfc kfcVar = this.q1;
            kfcVar.setAlpha(0.0f);
            kfcVar.setVisibility(8);
            kqcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        mh8 mh8Var = this.D1;
        if (i2 == 1) {
            whb whbVar = this.L1;
            if (whbVar == null || !whbVar.n) {
                t();
                G();
            }
            if (mh8Var != null) {
                mh8Var.setAllowTouch(false);
            }
            clbVar.x(2, false);
            clbVar.x(3, false);
            clbVar.x(4, false);
            clbVar.x(5, false);
            clbVar.x(7, false);
            whb whbVar2 = this.L1;
            j = 0;
            kqcVar.setVisibility((whbVar2 == null || whbVar2.h0 < 30000) ? 8 : 0);
            bibVar.setAlpha(1.0f);
            bibVar.setTranslationY(0.0f);
            whb whbVar3 = this.L1;
            dlbVar.setVisibility((whbVar3 == null || whbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            st3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            xf3 xf3Var = C.h;
            if (xf3Var != null) {
                bm.r(xf3Var);
            }
            xf3 xf3Var2 = new xf3(C, (byte) 18);
            C.h = xf3Var2;
            bm.g3(xf3Var2, 3500L);
            se9Var.h();
        }
        this.W1 = false;
        if (mh8Var != null) {
            mh8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (dlbVar != null) {
            dlbVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            my6.d0(i4).D(0);
            my6.d0(i4).Y0(false, true, false, 0);
            my6.d0(i4).Y0(false, true, false, 2);
            yfb O1 = ij7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            ij7.s1(i4).O1().T();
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
        blb blbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        whb whbVar;
        boolean z;
        String str2;
        k2c k2cVar;
        jkb jkbVar;
        q06 q06Var;
        boolean z2;
        mh8 mh8Var;
        sm5 sm5Var;
        rkb rkbVar;
        sm5 sm5Var2;
        whb whbVar2;
        long j;
        whb whbVar3;
        File file;
        f2c f2cVar;
        db9 db9Var;
        CharSequence charSequence2;
        boolean z3;
        whb whbVar4;
        uy n;
        whb whbVar5;
        moc textureView;
        whb whbVar6;
        blb blbVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            se9 se9Var = this.P0;
            se9Var.setVisibility(0);
            if (se9Var != null) {
                se9Var.g(false);
            }
            this.R0.setVisibility(0);
            hed hedVar = this.W0;
            hedVar.setVisibility(0);
            hedVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            whb whbVar7 = this.L1;
            if (whbVar7 != null) {
                whbVar7.i(false);
                this.L1 = null;
            }
            if (blbVar2 != null) {
                blbVar2.b();
                se9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new wjb(this, (byte) 11));
            st3 st3Var = this.O0;
            if (st3Var != null) {
                st3Var.setVisibility(8);
            }
            this.X0.f(true);
            sm5 sm5Var3 = this.m1;
            if (sm5Var3 != null) {
                sm5Var3.f(true);
            }
        }
        k2c k2cVar2 = this.a1;
        bib bibVar = this.m0;
        db9 db9Var2 = this.h1;
        bv8 bv8Var = this.c1;
        clb clbVar = this.Y0;
        dlb dlbVar = this.d1;
        sva svaVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            whb whbVar8 = i2 == 1 ? this.L1 : null;
            ct3 ct3Var = this.f1;
            ct3Var.setEntry(whbVar8);
            int i5 = this.P1;
            blbVar = blbVar2;
            n91 n91Var = this.k1;
            if (i5 == 1) {
                db9Var2.setVisibility(0);
                whb whbVar9 = this.L1;
                f0(whbVar9 != null && whbVar9.Y, false);
                n91Var.setVisibility(0);
                clbVar.x(-9982, false);
                ((do8) n91Var.c).a(clbVar.j(), false);
                svaVar.setRightPadding(bm.M(144.0f));
                r8 = 0;
            } else {
                whb whbVar10 = this.L1;
                if (whbVar10 == null || TextUtils.isEmpty(whbVar10.y)) {
                    r8 = 0;
                    svaVar.setRightPadding(bm.M(48.0f));
                } else {
                    db9Var2.setVisibility(8);
                    r8 = 0;
                    n91Var.setVisibility(0);
                    ((do8) n91Var.c).a(true, false);
                    svaVar.setRightPadding(bm.M(48.0f));
                }
            }
            ct3Var.setVisibility(r8);
            whb whbVar11 = this.L1;
            if (whbVar11 == null || !whbVar11.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            bv8Var.setVisibility(r8);
            clbVar.setVisibility(r8);
            whb whbVar12 = this.L1;
            dlbVar.setVisibility(((whbVar12 == null || whbVar12.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            whb whbVar13 = this.L1;
            layoutParams.bottomMargin = bm.M(((whbVar13 == null || whbVar13.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            bibVar.setVisibility(0);
            bibVar.clearFocus();
            whb whbVar14 = this.L1;
            dlbVar.A(whbVar14 == null ? 86400 : whbVar14.I0, false);
            dlbVar.setPeriodVisible(!ij7.s1(i4).N3() && ((whbVar = this.L1) == null || !whbVar.g));
            whb whbVar15 = this.L1;
            dlbVar.setHasRoundVideo((whbVar15 == null || whbVar15.o0 == null) ? false : true);
            if (dlbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                whb whbVar16 = this.L1;
                if (whbVar16 == null || !whbVar16.n) {
                    i3 = i4;
                    charSequence = "";
                    dlbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = whbVar16.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = klc.r(ij7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        whb whbVar17 = this.L1;
                        append = new SpannableStringBuilder(xa7.l6()).append((CharSequence) " ").append((CharSequence) r);
                        whbVar17.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = ij7.s1(i4).M0(Long.valueOf(-ri3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        whb whbVar18 = this.L1;
                        append = new SpannableStringBuilder(xa7.l6()).append((CharSequence) " ").append(charSequence3);
                        whbVar18.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(fi6.M0(2131744295, null));
                        i3 = i4;
                        spannableString.setSpan(new r97((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    dlbVar.v(append, str);
                }
            }
            whb whbVar19 = this.L1;
            boolean z4 = (whbVar19 != null && whbVar19.v() && this.L1.t()) ? false : true;
            boolean z5 = k2cVar2.k0;
            k2cVar2.k0 = z4;
            k2cVar2.j0.f(z4, true);
            k2cVar2.invalidate();
        } else {
            blbVar = blbVar2;
            i3 = i4;
            charSequence = "";
        }
        o61 o61Var = this.v1;
        k2c k2cVar3 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            svaVar.setVisibility(0);
            k2cVar3.setVisibility(0);
            whb whbVar20 = this.L1;
            if (whbVar20 == null || !whbVar20.b0) {
                str2 = null;
            } else {
                str2 = null;
                svaVar.l(fi6.M0(2131745997, null), false);
            }
            bibVar.setVisibility(0);
            o61Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            svaVar.l(fi6.M0(2131745997, str2), z);
        }
        jkb jkbVar2 = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            whb whbVar21 = this.L1;
            boolean z6 = (whbVar21 == null || whbVar21.J0 == 0) ? false : true;
            boolean z7 = whbVar21 != null && whbVar21.g;
            String M02 = fi6.M0(z7 ? 2131751313 : z6 ? 2131743362 : 2131747896, null);
            boolean z8 = !z6;
            boolean z9 = z7;
            if (TextUtils.equals(M02, bv8Var.d) && z8 == bv8Var.e) {
                db9Var = db9Var2;
            } else {
                bv8Var.removeView(bv8Var.c);
                db9Var = db9Var2;
                Context context = bv8Var.getContext();
                bv8Var.d = M02;
                bv8Var.e = z8;
                av8 av8Var = new av8(bv8Var, context, M02, z8);
                bv8Var.c = av8Var;
                av8Var.setContentDescription(M02);
                bv8Var.addView(bv8Var.c, x2f.c(-2.0f, -2));
                bv8Var.e();
            }
            k2cVar3.setVisibility(8);
            o61Var.setVisibility(8);
            if (!this.i2) {
                whb whbVar22 = this.L1;
                if (whbVar22 == null || !whbVar22.u) {
                    clbVar.set(whbVar22);
                } else {
                    clbVar.l(whbVar22);
                }
            }
            this.i2 = false;
            dlbVar.f.getEditText().setOnPremiumMenuLockClickListener(ij7.s1(i3).m5() ? null : new wjb(this, (byte) 12));
            jkbVar2.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                jkbVar2.d(false, false);
                jkbVar2.c = arrayList;
                jkbVar2.d = arrayList2;
                jkbVar2.e = arrayList3;
                jkbVar2.x = new mub(Integer.toString(arrayList.size()), 20.0f, bm.q1("fonts/num.otf"));
                jkbVar2.L = new mub(fi6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                jkbVar2.b.h3.O(false);
                jkbVar2.setSelected(this.I1.indexOf(this.L1));
            }
            k2cVar2.setMaxCount((z6 || z9 || this.I1 != null || ((whbVar6 = this.L1) != null && (whbVar6.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                whb whbVar23 = this.L1;
                if (whbVar23 == null || !(whbVar23.c || whbVar23.g || this.v0)) {
                    dlbVar.W = true;
                    charSequence2 = charSequence;
                    dlbVar.f.setText(charSequence2);
                    whb whbVar24 = this.L1;
                    bv8Var.d(4, whbVar24 != null || ((!whbVar24.u || whbVar24.K) && !whbVar24.v()));
                    boolean z10 = o21.a;
                    bv8Var.d(3, false);
                    if (!this.O1 && !dlbVar.o()) {
                        yfb O1 = ij7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((whbVar5 = this.L1) != null && (whbVar5.g || whbVar5.J0 != 0))) {
                            z3 = true;
                            bv8Var.setShareEnabled(z3);
                            whb whbVar25 = this.L1;
                            db9Var.setImageResource((whbVar25 == null && whbVar25.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            boolean z11 = false;
                            clbVar.setVisibility(0);
                            k2cVar2.setVisibility(0);
                            svaVar.setVisibility(0);
                            svaVar.setTranslationX(0.0f);
                            whbVar4 = this.L1;
                            if (whbVar4 != null) {
                                if (whbVar4.J0 != 0) {
                                    svaVar.l(charSequence2, false);
                                } else if (whbVar4.g) {
                                    q06Var = null;
                                    svaVar.l(fi6.M0(2131745996, null), false);
                                    k2cVar = k2cVar3;
                                    jkbVar = jkbVar2;
                                } else if (whbVar4.u) {
                                    svaVar.l(fi6.M0(2131745994, null), false);
                                } else {
                                    if (whbVar4.n) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i7 = i3;
                                        pd0 pd0Var = new pd0(32.0f, i7, svaVar);
                                        svaVar.setTranslationX(-bm.M(6.0f));
                                        SpannableString spannableString2 = new SpannableString("a");
                                        spannableString2.setSpan(pd0Var, 0, 1, 33);
                                        if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                            TLRPC.User X1 = ij7.s1(i7).X1(Long.valueOf(this.L1.q.user_id));
                                            pd0Var.e(X1);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) klc.r(X1));
                                            k2cVar = k2cVar3;
                                            jkbVar = jkbVar2;
                                        } else {
                                            k2cVar = k2cVar3;
                                            jkbVar = jkbVar2;
                                            TLRPC.Chat M03 = ij7.s1(i7).M0(Long.valueOf(-ri3.n(this.L1.q)));
                                            pd0Var.b(M03);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                        }
                                        svaVar.l(spannableStringBuilder, false);
                                        z2 = true;
                                        q06Var = null;
                                        if (i == z2) {
                                            q06 q06Var2 = dlbVar.V0;
                                            if (q06Var2 != null) {
                                                q06Var2.v();
                                                dlbVar.V0 = q06Var;
                                            }
                                            this.l1.f(z2);
                                            jkb jkbVar3 = jkbVar;
                                            if (jkbVar3.N) {
                                                jkbVar3.d(false, z2);
                                            }
                                        }
                                        if (i2 == 2 && (whbVar2 = this.L1) != null) {
                                            j = whbVar2.e0;
                                            if (j < 0) {
                                                whbVar2.e0 = 0L;
                                                j = 0;
                                            }
                                            this.N1 = j;
                                            long duration = clbVar.getDuration() >= 100 ? this.L1.h0 : clbVar.getDuration();
                                            whbVar3 = this.L1;
                                            if (whbVar3.h0 <= 0) {
                                                whbVar3.h0 = duration;
                                            }
                                            file = whbVar3.Z0;
                                            if (file == null) {
                                                file = whbVar3.L;
                                            }
                                            String absolutePath = file.getAbsolutePath();
                                            whb whbVar26 = this.L1;
                                            this.u1.o(false, absolutePath, whbVar26.h0, whbVar26.P);
                                            whb whbVar27 = this.L1;
                                            float f = duration;
                                            long j2 = (long) (whbVar27.Z * f);
                                            long j3 = (long) (whbVar27.a0 * f);
                                            k2cVar.a1 = j2;
                                            k2cVar.b1 = j3;
                                            f2cVar = k2cVar.h;
                                            if (f2cVar != null) {
                                                f2cVar.a(true);
                                            }
                                            c9b c9bVar = new c9b(this, (byte) 3);
                                            k2cVar.setDelegate(new o89((Object) c9bVar, (byte) 15));
                                            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                            k2cVar.setVideoLeft(max);
                                            k2cVar.setVideoRight(0.04f + max);
                                            c9bVar.a(Boolean.TRUE, Float.valueOf(max));
                                        }
                                        mh8Var = this.D1;
                                        if (mh8Var != null) {
                                            mh8Var.setAllowTouch(false);
                                        }
                                        sm5Var = this.n1;
                                        if (sm5Var != null) {
                                            sm5Var.f(true);
                                        }
                                        e41.e();
                                        if (dlbVar != null) {
                                            xc1 xc1Var = dlbVar.f;
                                            xc1Var.l();
                                            xc1Var.m(true);
                                            dlbVar.e0 = true;
                                        }
                                        if (clbVar != 0) {
                                            clbVar.x(8, i2 != 1);
                                        }
                                        rkbVar = this.w1;
                                        if (rkbVar != null) {
                                            rkbVar.setCoverPreview(i2 != 1);
                                        }
                                        sm5Var2 = this.o1;
                                        if (sm5Var2 != null) {
                                            sm5Var2.f(true);
                                        }
                                        blbVar.setPreview(i2 != 1 && blbVar.i());
                                    }
                                    z11 = false;
                                }
                                k2cVar = k2cVar3;
                                jkbVar = jkbVar2;
                                z2 = true;
                                q06Var = null;
                                if (i == z2) {
                                }
                                if (i2 == 2) {
                                    j = whbVar2.e0;
                                    if (j < 0) {
                                    }
                                    this.N1 = j;
                                    if (clbVar.getDuration() >= 100) {
                                    }
                                    whbVar3 = this.L1;
                                    if (whbVar3.h0 <= 0) {
                                    }
                                    file = whbVar3.Z0;
                                    if (file == null) {
                                    }
                                    String absolutePath2 = file.getAbsolutePath();
                                    whb whbVar262 = this.L1;
                                    this.u1.o(false, absolutePath2, whbVar262.h0, whbVar262.P);
                                    whb whbVar272 = this.L1;
                                    float f2 = duration;
                                    long j22 = (long) (whbVar272.Z * f2);
                                    long j32 = (long) (whbVar272.a0 * f2);
                                    k2cVar.a1 = j22;
                                    k2cVar.b1 = j32;
                                    f2cVar = k2cVar.h;
                                    if (f2cVar != null) {
                                    }
                                    c9b c9bVar2 = new c9b(this, (byte) 3);
                                    k2cVar.setDelegate(new o89((Object) c9bVar2, (byte) 15));
                                    float max2 = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                    k2cVar.setVideoLeft(max2);
                                    k2cVar.setVideoRight(0.04f + max2);
                                    c9bVar2.a(Boolean.TRUE, Float.valueOf(max2));
                                }
                                mh8Var = this.D1;
                                if (mh8Var != null) {
                                }
                                sm5Var = this.n1;
                                if (sm5Var != null) {
                                }
                                e41.e();
                                if (dlbVar != null) {
                                }
                                if (clbVar != 0) {
                                }
                                rkbVar = this.w1;
                                if (rkbVar != null) {
                                }
                                sm5Var2 = this.o1;
                                if (sm5Var2 != null) {
                                }
                                blbVar.setPreview(i2 != 1 && blbVar.i());
                            }
                            k2cVar = k2cVar3;
                            jkbVar = jkbVar2;
                            q06Var = null;
                            svaVar.l(fi6.M0(2131745995, null), z11);
                        }
                    }
                    z3 = false;
                    bv8Var.setShareEnabled(z3);
                    whb whbVar252 = this.L1;
                    db9Var.setImageResource((whbVar252 == null && whbVar252.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    boolean z112 = false;
                    clbVar.setVisibility(0);
                    k2cVar2.setVisibility(0);
                    svaVar.setVisibility(0);
                    svaVar.setTranslationX(0.0f);
                    whbVar4 = this.L1;
                    if (whbVar4 != null) {
                    }
                    k2cVar = k2cVar3;
                    jkbVar = jkbVar2;
                    q06Var = null;
                    svaVar.l(fi6.M0(2131745995, null), z112);
                } else {
                    if (whbVar23.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    whb whbVar28 = this.L1;
                    if (whbVar28.K && whbVar28.a1 != null && (textureView = clbVar.getTextureView()) != null) {
                        textureView.setDelegate(new ckb(this, (byte) 2));
                    }
                    dlbVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            whb whbVar242 = this.L1;
            bv8Var.d(4, whbVar242 != null || ((!whbVar242.u || whbVar242.K) && !whbVar242.v()));
            boolean z102 = o21.a;
            bv8Var.d(3, false);
            if (!this.O1) {
                yfb O12 = ij7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z3 = true;
                bv8Var.setShareEnabled(z3);
                whb whbVar2522 = this.L1;
                db9Var.setImageResource((whbVar2522 == null && whbVar2522.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                boolean z1122 = false;
                clbVar.setVisibility(0);
                k2cVar2.setVisibility(0);
                svaVar.setVisibility(0);
                svaVar.setTranslationX(0.0f);
                whbVar4 = this.L1;
                if (whbVar4 != null) {
                }
                k2cVar = k2cVar3;
                jkbVar = jkbVar2;
                q06Var = null;
                svaVar.l(fi6.M0(2131745995, null), z1122);
            }
            z3 = false;
            bv8Var.setShareEnabled(z3);
            whb whbVar25222 = this.L1;
            db9Var.setImageResource((whbVar25222 == null && whbVar25222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            boolean z11222 = false;
            clbVar.setVisibility(0);
            k2cVar2.setVisibility(0);
            svaVar.setVisibility(0);
            svaVar.setTranslationX(0.0f);
            whbVar4 = this.L1;
            if (whbVar4 != null) {
            }
            k2cVar = k2cVar3;
            jkbVar = jkbVar2;
            q06Var = null;
            svaVar.l(fi6.M0(2131745995, null), z11222);
        } else {
            k2cVar = k2cVar3;
            jkbVar = jkbVar2;
            q06Var = null;
        }
        z2 = true;
        if (i == z2) {
        }
        if (i2 == 2) {
        }
        mh8Var = this.D1;
        if (mh8Var != null) {
        }
        sm5Var = this.n1;
        if (sm5Var != null) {
        }
        e41.e();
        if (dlbVar != null) {
        }
        if (clbVar != 0) {
        }
        rkbVar = this.w1;
        if (rkbVar != null) {
        }
        sm5Var2 = this.o1;
        if (sm5Var2 != null) {
        }
        blbVar.setPreview(i2 != 1 && blbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            alb albVar = this.i0;
            albVar.setAlpha(1.0f);
            albVar.setTranslationX(0.0f);
            albVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        wjb wjbVar = this.y2;
        if (wjbVar != null) {
            wjbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        whb whbVar = this.L1;
        if (whbVar != null) {
            if (whbVar.n) {
                t();
                G();
                r();
            } else if (whbVar.u) {
                if (whbVar.K) {
                    this.Y0.t(whbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        jj9 jj9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new wjb(this, (byte) 8);
            }
        }
        dlb dlbVar = this.d1;
        if (dlbVar != null) {
            dlbVar.f.v();
        }
        se9 se9Var = this.P0;
        if (se9Var != null) {
            se9Var.h();
        }
        byte b = 1;
        cv8 cv8Var = this.p1;
        if (cv8Var != null) {
            yfb O1 = ij7.s1(cv8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(wkc.h(O1.a).n);
            cv8Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            cv8Var.c.invalidate();
        }
        rkb rkbVar = this.w1;
        if (rkbVar != null && (jj9Var = rkbVar.p0.d) != null) {
            jj9Var.postRunnable(jj9Var.x);
        }
        clb clbVar = this.Y0;
        if (clbVar != null) {
            clbVar.x(0, false);
        }
        xt3 xt3Var = ij7.s1(this.c).O1().w;
        if (xt3Var.c || xt3Var.d) {
            return;
        }
        xt3Var.d = true;
        tt3 tt3Var = new tt3(xt3Var, b);
        wl7 a0 = wl7.a0(xt3Var.a);
        a0.a.b(new mg7((Object) a0, z, (Object) tt3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        rkb rkbVar;
        ykb ykbVar;
        zkb zkbVar;
        rkb rkbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (rkbVar2 = this.w1) != null) {
            rkbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (rkbVar = this.w1) != null) {
            rkbVar.E0.setLayerType(0, null);
        }
        mh8 mh8Var = this.D1;
        if (mh8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            mh8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            ykb ykbVar2 = this.s1;
            if (ykbVar2 != null) {
                ykbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (ykbVar = this.s1) != null) {
            ykbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            ykb ykbVar3 = this.s1;
            ykbVar3.y = null;
            d63 d63Var = ykbVar3.f;
            d63Var.M = null;
            d63Var.d = null;
            d63Var.K = false;
            ykbVar3.d.setVisibility(8);
            ykbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            zkb zkbVar2 = this.t1;
            if (zkbVar2 != null) {
                zkbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (zkbVar = this.t1) == null) {
            return;
        }
        zkbVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        zkb zkbVar3 = this.t1;
        zkbVar3.b = null;
        d63 d63Var2 = zkbVar3.h;
        d63Var2.M = null;
        d63Var2.d = null;
        d63Var2.K = false;
        zkbVar3.e.setVisibility(8);
        zkbVar3.setVisibility(8);
    }

    public final void R(hlb hlbVar) {
        uy n;
        mlb mlbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ij7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (mlbVar = this.n) != null && mlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, mlbVar, layoutParams);
            windowManager.addView(mlbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = ij7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (hlbVar != null) {
            this.G = hlbVar;
            this.K = hlbVar.a;
            rectF.set(hlbVar.c);
            this.H = hlbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        flb flbVar = this.r;
        flbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        flbVar.setTranslationX(0.0f);
        flbVar.setTranslationY(0.0f);
        flbVar.b(0.0f);
        flbVar.setScaleX(1.0f);
        flbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        e(1.0f, true, new wjb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(glb glbVar, whb whbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ij7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = whbVar;
        this.P1 = whbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (glbVar != null) {
            this.G = glbVar;
            this.K = glbVar.a;
            rectF.set(glbVar.c);
            this.H = glbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        flb flbVar = this.r;
        flbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        flbVar.setTranslationX(0.0f);
        flbVar.setTranslationY(0.0f);
        flbVar.b(0.0f);
        flbVar.setScaleX(1.0f);
        flbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        whb whbVar2 = this.L1;
        if (whbVar2 != null) {
            this.d1.setText(whbVar2.C0);
        }
        K(new wjb(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        q06 q06Var;
        byte b = 1;
        clb clbVar = this.Y0;
        if (clbVar != null) {
            clbVar.x(4, true);
        }
        dlb dlbVar = this.d1;
        if (dlbVar != null && (q06Var = dlbVar.V0) != null) {
            q06Var.v();
            dlbVar.V0 = null;
        }
        ot8 ot8Var = new ot8((e) new tkb(this, (byte) 1), 14, false);
        ot8Var.setOnDismissListener(new gkb(this, b));
        ot8Var.show();
    }

    public final void U(glb glbVar, whb whbVar) {
        uy n;
        mlb mlbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ij7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (mlbVar = this.n) != null && mlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, mlbVar, layoutParams);
            windowManager.addView(mlbVar, layoutParams);
            g0();
        }
        this.L1 = whbVar;
        tjb.a(i, whbVar);
        whb whbVar2 = this.L1;
        int i2 = (whbVar2 == null || !whbVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = whbVar2 != null && whbVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = ij7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (glbVar != null) {
            this.G = glbVar;
            this.K = glbVar.a;
            rectF.set(glbVar.c);
            this.H = glbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        flb flbVar = this.r;
        flbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        flbVar.setTranslationX(0.0f);
        flbVar.setTranslationY(0.0f);
        flbVar.b(0.0f);
        flbVar.setScaleX(1.0f);
        flbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        whb whbVar3 = this.L1;
        if (whbVar3 != null) {
            this.d1.setText(whbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new wjb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        lj9 lj9Var = this.x1;
        if (lj9Var != null) {
            lj9Var.bringToFront();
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
        kfc kfcVar = this.q1;
        if (kfcVar != null) {
            kfcVar.bringToFront();
        }
        mh8 mh8Var = this.D1;
        if (mh8Var != null) {
            mh8Var.bringToFront();
        }
        eh8 eh8Var = this.F1;
        if (eh8Var != null) {
            eh8Var.bringToFront();
        }
        gh8 gh8Var = this.G1;
        if (gh8Var != null) {
            gh8Var.bringToFront();
        }
        cv8 cv8Var = this.p1;
        if (cv8Var != null) {
            cv8Var.bringToFront();
        }
        kd1 kd1Var = this.r1;
        if (kd1Var != null) {
            kd1Var.bringToFront();
        }
    }

    public final void W(whb whbVar, boolean z) {
        whb whbVar2;
        boolean z2;
        if (whbVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? whbVar.O0 : whbVar.N0;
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
        bm.n0 = true;
        view.draw(canvas);
        bm.n0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        moc textureView = this.Y0.getTextureView();
        if (whbVar.K && !whbVar.u && textureView != null) {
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
        File file2 = whbVar.Q0;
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
                zf4.g(e, true);
            }
        }
        File file3 = whbVar.P0;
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
                zf4.g(e2, true);
            }
        }
        rkb rkbVar = this.w1;
        if (rkbVar != null && rkbVar.s0 != null) {
            canvas.save();
            canvas.scale(f, f);
            rkb rkbVar2 = this.w1;
            rkbVar2.j0 = true;
            j58 j58Var = rkbVar2.s0;
            j58Var.a = true;
            j58Var.draw(canvas);
            rkb rkbVar3 = this.w1;
            rkbVar3.s0.a = false;
            rkbVar3.j0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = whb.w(this.c, "jpg");
        if (z) {
            whbVar2 = whbVar;
            z2 = z;
            Utilities.g.b(new fh7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) whbVar2, (byte) 22));
        } else {
            whbVar2 = whbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                zf4.g(e3, true);
            }
        }
        if (!z2) {
            whbVar2.N0 = w;
        }
        whbVar2.b1 = createScaledBitmap;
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
        uy n;
        ?? r16;
        rjb rjbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (rjbVar != null) {
            rjbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        gy0 gy0Var = gy0.E;
        if (z) {
            ct3 ct3Var = this.f1;
            ct3Var.getClass();
            ct3Var.c(fi6.N0("VideoConvertFail"));
            gy0Var.a();
            av8 av8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            bm.D3(i, av8Var, null);
            return;
        }
        dlb dlbVar = this.d1;
        if (dlbVar != null && dlbVar.o()) {
            gy0Var.a();
            jo joVar = dlbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            bm.D3(i2, joVar, null);
            dlbVar.e();
            return;
        }
        whb whbVar = this.L1;
        int i3 = this.c;
        byte b = 0;
        if ((whbVar == null || (!whbVar.g && whbVar.J0 == 0)) && (n = ij7.s1(i3).g0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = ij7.s1(i3).m5();
        s83 s83Var = this.a;
        boolean z2 = true;
        if (dlbVar != null && !this.L1.D0) {
            CharSequence text = dlbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((pwb[]) spannable.getSpans(0, text.length(), pwb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new m41(this.n, s83Var).Q(R.raw.voip_invite, 36, bm.Q2(fi6.M0(2131744138, null), vxb.Rc, 0, new hkb(this, (byte) 1), s83Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    bm.D3(i4, dlbVar, null);
                    return;
                }
            }
        }
        whb whbVar2 = this.L1;
        if (whbVar2.g || whbVar2.J0 != 0) {
            whbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            whbVar2.v0 = ij7.s1(i3).j1(this.O);
        }
        clb clbVar = this.Y0;
        clbVar.x(3, true);
        rjb rjbVar2 = new rjb(this.b, this.L1.I0, s83Var);
        rjbVar2.M0(this.L1.E0);
        rjbVar2.L0(this.L1.v0);
        rjbVar2.v1 = this.N;
        rjbVar2.K1 = new xjb(this, (byte) 15);
        rjbVar2.z0(!this.B0.i());
        ArrayList arrayList = this.J1;
        rjbVar2.I0(arrayList == null ? this.L1.r() : arrayList.size());
        rjbVar2.G0(false);
        CharSequence text2 = dlbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (gic gicVar : (gic[]) ((Spanned) text2).getSpans(0, text2.length(), gic.class)) {
                if (gicVar != null) {
                    try {
                        TLRPC.User X1 = ij7.s1(i3).X1(Long.valueOf(Long.parseLong(gicVar.getURL())));
                        if (X1 != null && !klc.D(X1) && klc.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(klc.p(X1));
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
                        TLObject c2 = ij7.s1(i3).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !klc.D(user) && user.id != 777000 && !klc.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject c22 = ij7.s1(i3).c2(charSequence2);
                r16 = z4;
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    r16 = z4;
                    if (!user2.bot) {
                        r16 = z4;
                        if (!klc.D(user2)) {
                            r16 = z4;
                            if (user2.id != 777000) {
                                r16 = z4;
                                if (!klc.B(user2)) {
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
        rjbVar2.I1 = arrayList2;
        rjbVar2.M1 = new xjb(this, (byte) 16);
        rjbVar2.N1 = new xjb(this, (byte) 17);
        rjbVar2.J1 = new ckb(this, (byte) 11);
        this.r0 = rjbVar2;
        whb whbVar3 = this.L1;
        if (whbVar3.K) {
            if (clbVar != null && !whbVar3.f0 && this.g0 != 2) {
                whbVar3.e0 = clbVar.getCurrentPosition();
                xjb xjbVar = new xjb(this, (byte) 18);
                lj9 lj9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = clbVar;
                viewArr[r16] = lj9Var;
                viewArr[2] = view;
                clbVar.g(xjbVar, viewArr);
            }
            rjb rjbVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            wjb wjbVar = new wjb(this, (byte) 27);
            if (bitmap != null) {
                rjbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            rjbVar3.R1 = bitmapDrawable;
            rjbVar3.S1 = wjbVar;
            rs1 rs1Var = rjbVar3.h1;
            if (rs1Var != null) {
                for (View view2 : rs1Var.getViewPages()) {
                    if (view2 instanceof ljb) {
                        ljb ljbVar = (ljb) view2;
                        ljbVar.h(false);
                        ljbVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new gkb(this, b));
        this.r0.show();
    }

    public final void Y(ilb ilbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (ilbVar != null) {
            this.G = ilbVar;
            this.K = ilbVar.a;
            rectF.set(ilbVar.c);
            this.H = ilbVar.b;
        } else {
            this.G = null;
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, ov7.w1);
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
                    lp2 lp2Var = new lp2(new ColorDrawable(-14540254), mutate);
                    int M = bm.M(64.0f);
                    int M2 = bm.M(64.0f);
                    lp2Var.e = M;
                    lp2Var.f = M2;
                    this.B0.setCameraThumb(lp2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = vxb.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, vxb.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder V2 = bm.V2(fi6.M0(2131746950, null));
                        de deVar = alertDialog$Builder.a;
                        deVar.U = V2;
                        alertDialog$Builder.j(fi6.M0(2131746942, null), new ckb(this, (byte) 5));
                        alertDialog$Builder.g(fi6.M0(2131751731, null), null);
                        deVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, ov7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new wjb(this, b));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = ny4.a().c;
        ikb ikbVar = this.A2;
        if (!arrayList.contains(ikbVar)) {
            arrayList.add(ikbVar);
        }
        int i = this.c;
        ov7.f(i).a(this, ov7.D5);
        ov7.f(i).a(this, ov7.e3);
    }

    public final void b0(Runnable runnable) {
        skb skbVar = this.C0;
        if (skbVar == null || skbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new gza((Object) this, (Object) this.C0.getTextureView().getBitmap(), (Object) runnable, (byte) 27));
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
        flb flbVar = this.r;
        float f = flbVar.a;
        float f2 = flbVar.b;
        flbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new nz1(this, f, f2, (byte) 8));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(f73.h);
        this.k2.addListener(new pkb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new qkb(this, (byte) 1)).setListener(new nx((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(f73.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        st3 st3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            fy4 fy4Var = this.N0;
            byte b = 0;
            if (fy4Var == null) {
                if (z) {
                    s(false);
                }
                fy4Var = this.N0;
                if (fy4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (fy4Var.V) {
                this.r2 = new yjb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            jza jzaVar = this.p2;
            if (jzaVar != null) {
                jzaVar.d();
                this.p2 = null;
            }
            fy4 fy4Var2 = this.N0;
            if (fy4Var2 == null) {
                if (z) {
                    s(false);
                }
                fy4Var2 = this.N0;
                if (fy4Var2 == null) {
                    return;
                }
            }
            fy4Var2.L = false;
            if (z && (st3Var = this.O0) != null) {
                st3Var.a(false);
            }
            flb flbVar = this.r;
            if (flbVar != null) {
                flbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            mlb mlbVar = this.n;
            float height = z ? 0.0f : (mlbVar.getHeight() - this.N0.h()) + (bm.n * 2.5f);
            mlbVar.getHeight();
            fy4 fy4Var3 = this.N0;
            fy4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                jza jzaVar2 = new jza(fy4Var3, jza.p, height);
                this.p2 = jzaVar2;
                jzaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new s32(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new dkb(this, b));
                this.o2.addListener(new pkb(this, b2));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(f73.h);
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
            zf4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // kv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uy n;
        if (i == ov7.D5) {
            se9 se9Var = this.P0;
            if (se9Var == null || this.W1) {
                return;
            }
            se9Var.h();
            return;
        }
        if (i == ov7.e3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = ij7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
                    whb whbVar = this.L1;
                    if (whbVar == null || whbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                yfb O1 = ij7.s1(i3).O1();
                int A = A();
                uy n2 = O1.n();
                if (n2 != null) {
                    if (n2.a(O1.a, A)) {
                        whb whbVar2 = this.L1;
                        if (whbVar2 != null) {
                            if (!whbVar2.g) {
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
        flb flbVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            flbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        ov7.e().k(ov7.l1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new dkb(this, b));
        this.F.addListener(new jo4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(f73.h);
        } else if (f > 0.0f || flbVar.a < bm.M(20.0f)) {
            this.F.setDuration(300L);
            this.F.setInterpolator(new sb4((byte) 1));
        } else if (f >= 0.0f || !this.P) {
            this.F.setDuration(400L);
            this.F.setInterpolator(f73.h);
        } else {
            this.F.setDuration(200L);
            this.F.setInterpolator(f73.h);
            this.P = false;
        }
        this.F.start();
    }

    public final void e0(String str) {
        int i;
        o3c o3cVar = this.F0;
        o3cVar.clearAnimation();
        skb skbVar = this.C0;
        if ((skbVar != null && skbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(o3cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                o3cVar.setContentDescription(fi6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            o3cVar.setContentDescription(fi6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                o3cVar.setContentDescription(fi6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            o3cVar.setContentDescription(fi6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (o3cVar.n != i) {
            o3cVar.n = i;
            ValueAnimator valueAnimator = o3cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                o3cVar.r = null;
            }
            o3cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(o3cVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        qn2 qn2Var;
        if (z) {
            sm5 sm5Var = this.m1;
            if (sm5Var != null) {
                sm5Var.f(true);
            }
            sm5 sm5Var2 = this.n1;
            if (sm5Var2 != null) {
                sm5Var2.f(true);
            }
            sm5 sm5Var3 = this.l1;
            if (sm5Var3 != null) {
                sm5Var3.f(true);
            }
            sm5 sm5Var4 = this.X0;
            if (sm5Var4 != null) {
                sm5Var4.f(true);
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
        if (z && (qn2Var = this.J0) != null && qn2Var.e) {
            qn2Var.a(false, z2);
        }
        m0(z2);
        kkb kkbVar = this.R0;
        om5 om5Var = this.V0;
        om5 om5Var2 = this.U0;
        if (!z2) {
            om5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            om5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : bm.M(16.0f));
            om5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            om5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : bm.M(16.0f));
            kkbVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            kkbVar.setTranslationY((z || this.g0 != 0 || H()) ? bm.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(om5Var2, (Property<om5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(om5Var2, (Property<om5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : bm.M(16.0f)), ObjectAnimator.ofFloat(om5Var, (Property<om5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(om5Var, (Property<om5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : bm.M(16.0f)), ObjectAnimator.ofFloat(kkbVar, (Property<kkb, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(kkbVar, (Property<kkb, Float>) property2, (z || this.g0 != 0 || H()) ? bm.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(f73.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        ab9 ab9Var = this.g1;
        if (ab9Var == null) {
            ab9 ab9Var2 = new ab9(R.raw.media_mute_unmute, bm.M(28.0f), bm.M(28.0f), true, null);
            this.g1 = ab9Var2;
            ab9Var2.G *= 1.5f;
            ab9Var = ab9Var2;
        }
        this.h1.setAnimation(ab9Var);
        ab9 ab9Var3 = this.g1;
        if (!z2) {
            ab9Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (ab9Var3.b0 > 20) {
                ab9Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
            return;
        }
        int i = ab9Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        ab9Var3.L(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        whb whbVar;
        Runnable runnable2;
        clb clbVar;
        oh8 oh8Var = this.C1;
        if (oh8Var == null || (whbVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        whbVar.j |= oh8Var.a();
        whb whbVar2 = this.L1;
        oh8 oh8Var2 = this.C1;
        File file = whbVar2.Z0;
        if (file != null) {
            file.delete();
            whbVar2.Z0 = null;
        }
        su6 savedFilterState = oh8Var2.getSavedFilterState();
        whbVar2.a1 = savedFilterState;
        if (whbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = oh8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = whbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, whbVar2.k0 / 2.0f, whbVar2.l0 / 2.0f);
                    matrix.postRotate(-whbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    whbVar2.n0.preScale(whbVar2.k0 / createBitmap.getWidth(), whbVar2.l0 / createBitmap.getHeight());
                    whbVar2.k0 = createBitmap.getWidth();
                    whbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = whbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        whbVar2.Z0.delete();
                    }
                    String k = whb.k(whbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    whbVar2.Z0 = whb.w(whbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(whbVar2.Z0));
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new ki7((Object) whbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            whb whbVar3 = this.L1;
            if (whbVar3.K || (clbVar = this.Y0) == null) {
                return;
            }
            clbVar.set(whbVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new up(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 == null || this.E1 == null) {
            return;
        }
        alb albVar = this.i0;
        if (albVar.getMeasuredWidth() <= 0 || albVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, albVar.getMeasuredWidth() / 2.0f, albVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(albVar.getMeasuredWidth() / albVar.getMeasuredHeight(), albVar.getMeasuredHeight() / albVar.getMeasuredWidth(), albVar.getMeasuredWidth() / 2.0f, albVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / albVar.getMeasuredWidth()) * this.L1.k0, (1.0f / albVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(albVar.getMeasuredWidth() / this.L1.i0, albVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(uy uyVar, boolean z) {
        if (this.B2) {
            return;
        }
        ukb ukbVar = new ukb(uyVar.b(), this.c, null, this.b, new tkb(this, (byte) 0));
        ukbVar.O1 = A();
        ukbVar.setOnDismissListener(new sx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        ukbVar.show();
    }

    public final void i() {
        he8 he8Var;
        if (this.K) {
            alb albVar = this.i0;
            float left = albVar.getLeft();
            float top = albVar.getTop();
            float measuredWidth = albVar.getMeasuredWidth();
            float measuredHeight = albVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            flb flbVar = this.r;
            rectF.offset(flbVar.getX(), flbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            bm.Y1(f, rectF2, rectF, rectF3);
            albVar.setAlpha(this.J);
            albVar.setTranslationX((rectF3.left - albVar.getLeft()) - flbVar.getX());
            albVar.setTranslationY((rectF3.top - albVar.getTop()) - flbVar.getY());
            ilb ilbVar = this.G;
            if (ilbVar != null && (he8Var = ilbVar.f) != null) {
                he8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            albVar.setScaleX(rectF3.width() / albVar.getMeasuredWidth());
            albVar.setScaleY(rectF3.height() / albVar.getMeasuredHeight());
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
            tqc tqcVar = this.K0;
            if (z2) {
                tqcVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(f73.h).withEndAction(new yjb(this, z, (byte) 2)).start();
                return;
            }
            tqcVar.clearAnimation();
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
        whb whbVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (whbVar = this.L1) == null) {
            return;
        }
        whbVar.f();
        this.L1.j |= this.w1.l0();
        whb whbVar2 = this.L1;
        ArrayList arrayList = whbVar2.T0;
        if (arrayList == null) {
            whbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        rkb rkbVar = this.w1;
        whb whbVar3 = this.L1;
        rkbVar.k0(whbVar3.T0, false, false, false, false, whbVar3);
        whb whbVar4 = this.L1;
        if (!whbVar4.K) {
            whbVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        whb whbVar5 = this.L1;
        boolean z = whbVar5.K;
        boolean D = whbVar5.D();
        this.L1.T0 = new ArrayList();
        rkb rkbVar2 = this.w1;
        whb whbVar6 = this.L1;
        Bitmap k0 = rkbVar2.k0(whbVar6.T0, true, false, false, !z, whbVar6);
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
        whb whbVar7 = this.L1;
        whbVar7.P0 = null;
        whbVar7.R0 = null;
        whbVar7.Q0 = null;
        int i = this.c;
        uf4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        whb whbVar8 = this.L1;
        whbVar7.P0 = uf4.L(pt5.W(k0, compressFormat, whbVar8.i0, whbVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        whb whbVar9 = this.L1;
        if (whbVar9.u) {
            File file4 = whbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                whbVar9 = this.L1;
                whbVar9.Y0 = null;
            }
            long j = whbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = whbVar9.x0;
                if (drawable == null) {
                    drawable = gv8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = whb.w(i, "webp");
                    whb whbVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(whbVar10.i0, whbVar10.j0, Bitmap.Config.ARGB_8888);
                    whb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            zf4.g(e2, true);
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
        whb whbVar11 = this.L1;
        if (whbVar11.u) {
            File file5 = whbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                whbVar11 = this.L1;
                whbVar11.X0 = null;
            }
            if (whbVar11.u && whbVar11.K) {
                int i2 = whbVar11.k0;
                int i3 = whbVar11.l0;
                ha7 j0 = this.w1.j0();
                if (j0 != null) {
                    ba7 ba7Var = j0.t0;
                    if (ba7Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((ba7Var.getChildAt(0) instanceof yd2) && (photoImage = ((yd2) ba7Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                    RectF rectF = bm.P;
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
                                        this.L1.X0 = whb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        zf4.g(e4, true);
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
            rkb rkbVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            whb whbVar12 = this.L1;
            int i8 = whbVar12.i0;
            Bitmap k02 = rkbVar3.k0(arrayList2, false, true, false, false, whbVar12);
            whb whbVar13 = this.L1;
            uf4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            whb whbVar14 = this.L1;
            whbVar13.R0 = uf4.L(pt5.W(k02, compressFormat2, whbVar14.i0, whbVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.w1.p0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            whb whbVar15 = this.L1;
            uf4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            whb whbVar16 = this.L1;
            whbVar15.Q0 = uf4.L(pt5.W(blurBitmap, compressFormat3, whbVar16.i0, whbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        hed hedVar = this.W0;
        if (hedVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                bm.r(runnable);
            }
            wjb wjbVar = new wjb(this, (byte) 29);
            this.f2 = wjbVar;
            bm.g3(wjbVar, 2000L);
            return;
        }
        if (hedVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            hedVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                hedVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(hedVar, (Property<hed, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new eaa((byte) 5, this, z));
            this.g2.start();
            if (z) {
                hkb hkbVar = new hkb(this, (byte) 0);
                this.f2 = hkbVar;
                bm.g3(hkbVar, 2000L);
            }
        }
    }

    public final void k() {
        whb whbVar;
        if (this.w1 == null || (whbVar = this.L1) == null || !whbVar.u) {
            return;
        }
        File file = whbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                zf4.g(e, true);
            }
            whbVar = this.L1;
            whbVar.W0 = null;
        }
        whbVar.W0 = whb.w(this.c, "webp");
        rkb rkbVar = this.w1;
        whb whbVar2 = this.L1;
        Bitmap k0 = rkbVar.k0(whbVar2.T0, false, false, true, this.P1 != 1, whbVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                zf4.g(e3, true);
            }
            this.L1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        rjb rjbVar = this.r0;
        if (rjbVar != null) {
            rjbVar.dismiss();
            this.r0 = null;
        }
        rjb rjbVar2 = new rjb(this.b, 86400, this.a);
        rjbVar2.K0();
        rjbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? ij7.s1(this.c).j1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        rjbVar2.L0(inputPeer);
        rjbVar2.v1 = this.N;
        rjbVar2.K1 = new xjb(this, (byte) 19);
        rjbVar2.z0(false);
        rjbVar2.I0(1);
        rjbVar2.G0(false);
        rjbVar2.M1 = new xjb(this, (byte) 20);
        rjbVar2.J1 = new ckb(this, (byte) 12);
        this.r0 = rjbVar2;
        rjbVar2.show();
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
        ykb ykbVar;
        float f2;
        int i2;
        zkb zkbVar;
        int i3;
        float f3;
        whb whbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        gh8 gh8Var;
        eh8 eh8Var;
        ImageView imageView2;
        int i6;
        whb whbVar2;
        rkb rkbVar;
        rkb rkbVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        dlb dlbVar = this.d1;
        if (i != -1 && dlbVar != null && dlbVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        sva svaVar = this.q0;
        k2c k2cVar = this.a1;
        ct3 ct3Var = this.f1;
        ko4 ko4Var = this.o0;
        n91 n91Var = this.k1;
        db9 db9Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                ko4Var.setVisibility(0);
                dlbVar.setVisibility(0);
                rkb rkbVar3 = this.w1;
                if (rkbVar3 != null) {
                    rkbVar3.w0(null);
                }
                ct3Var.setVisibility(0);
                whb whbVar3 = this.L1;
                if (whbVar3 == null || !whbVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                svaVar.setVisibility(0);
                if (this.P1 == 1) {
                    db9Var.setVisibility(0);
                    n91Var.setVisibility(0);
                } else {
                    whb whbVar4 = this.L1;
                    if (whbVar4 != null && !TextUtils.isEmpty(whbVar4.y)) {
                        db9Var.setVisibility(8);
                        n91Var.setVisibility(0);
                    }
                }
                k2cVar.setVisibility(0);
            }
            if (i == 0 && (rkbVar2 = this.w1) != null) {
                rkbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (rkbVar = this.w1) != null) {
                rkbVar.E0.setLayerType(2, null);
            }
            rkb rkbVar4 = this.w1;
            if (rkbVar4 != null) {
                rkbVar4.p1.b(i != 0);
            }
            dlbVar.M.b(i != -1);
            e41.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            mh8 mh8Var = this.D1;
            if (mh8Var != null) {
                mh8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            mlb mlbVar = this.n;
            clb clbVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    ykb ykbVar2 = new ykb(this, activity, clbVar);
                    this.s1 = ykbVar2;
                    mlbVar.addView(ykbVar2.d);
                    mlbVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                whb whbVar5 = this.L1;
                if (whbVar5 != null) {
                    this.s1.setEntry(whbVar5);
                }
            } else if (i7 == 3) {
                clbVar.a();
                ykb ykbVar3 = this.s1;
                if (ykbVar3 != null) {
                    ykbVar3.a.setCropEditorDrawing(ykbVar3);
                    ykbVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    zkb zkbVar2 = new zkb(this, activity, clbVar);
                    this.t1 = zkbVar2;
                    mlbVar.addView(zkbVar2.e);
                    mlbVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                clbVar.a();
                zkb zkbVar3 = this.t1;
                if (zkbVar3 != null) {
                    zkbVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        oh8 oh8Var = this.C1;
        boolean z4 = oh8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            oh8 oh8Var2 = this.C1;
            this.w2 = oh8Var2;
            FrameLayout toolsView = oh8Var2 != null ? oh8Var2.getToolsView() : null;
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
            if (i7 == 1 && oh8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(oh8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, bm.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(ko4Var, (Property<ko4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.w1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -bm.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property2, bm.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -bm.M(32.0f), f));
                } else if (i7 == 0 && this.w1 != null) {
                    this.w2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(ko4Var, (Property<ko4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -bm.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, bm.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -bm.M(32.0f)));
                }
                ykbVar = this.s1;
                if (ykbVar == null) {
                    o63 o63Var = ykbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(o63Var, (Property<o63, Float>) property5, 0.0f, 1.0f));
                        o63 o63Var2 = this.s1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(o63Var2, (Property<o63, Float>) property6, bm.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property6, bm.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new dkb(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(o63Var, (Property<o63, Float>) property7, 1.0f, 0.0f));
                            o63 o63Var3 = this.s1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(o63Var3, (Property<o63, Float>) property8, f, bm.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property8, f, bm.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.s1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new dkb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                zkbVar = this.t1;
                if (zkbVar != null) {
                    o63 o63Var4 = zkbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(o63Var4, (Property<o63, Float>) property9, fArr));
                        o63 o63Var5 = this.t1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = bm.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(o63Var5, (Property<o63, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.t1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = bm.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.t1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new dkb(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(o63Var4, (Property<o63, Float>) property11, fArr6));
                        o63 o63Var6 = this.t1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = bm.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(o63Var6, (Property<o63, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.t1.r;
                        float M2 = bm.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.t1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new dkb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(db9Var, (Property<db9, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((whbVar = this.L1) == null || TextUtils.isEmpty(whbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(ct3Var, (Property<ct3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (whbVar2 = this.L1) != null && whbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(svaVar, (Property<sva, Float>) property13, fArr12));
                        alb albVar = this.i0;
                        if (i == i4) {
                            albVar.setPivotY(albVar.getMeasuredHeight() * 0.2f);
                            i5 = bm.M(164.0f);
                        } else if (i == 0) {
                            albVar.setPivotY(albVar.getMeasuredHeight() * 0.6f);
                            i5 = bm.M(40.0f);
                        } else if (i == 2) {
                            albVar.setPivotY(f);
                            i5 = k2cVar.getContentHeight() + bm.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (albVar.getHeight() - ((int) albVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(albVar, (Property<alb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(albVar, (Property<alb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(albVar, (Property<alb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        gh8Var = this.G1;
                        if (gh8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(gh8Var, (Property<gh8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        eh8Var = this.F1;
                        if (eh8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(eh8Var, (Property<eh8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(dlbVar, (Property<dlb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        bib bibVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(bibVar, (Property<bib, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(bibVar, (Property<bib, Float>) property14, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + dlbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - bm.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(db9Var, (Property<db9, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(ct3Var, (Property<ct3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new qkb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (k2cVar != null) {
                            whb whbVar6 = this.L1;
                            boolean z5 = (whbVar6 == null || !whbVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (k2cVar.k0 != z5 || !z2) {
                                k2cVar.k0 = z5;
                                if (!z2) {
                                    k2cVar.j0.f(z5, true);
                                }
                                k2cVar.invalidate();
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
                        this.s2.setInterpolator(f73.h);
                        this.s2.addListener(new ux0(this, i7, i, (byte) 4));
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
                arrayList.add(ObjectAnimator.ofFloat(db9Var, (Property<db9, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((whbVar = this.L1) == null || TextUtils.isEmpty(whbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(ct3Var, (Property<ct3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(svaVar, (Property<sva, Float>) property13, fArr122));
                alb albVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(albVar2, (Property<alb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(albVar2, (Property<alb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                gh8Var = this.G1;
                if (gh8Var != null) {
                }
                eh8Var = this.F1;
                if (eh8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(dlbVar, (Property<dlb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                bib bibVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(bibVar2, (Property<bib, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(bibVar2, (Property<bib, Float>) property142, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + dlbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - bm.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(db9Var, (Property<db9, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(ct3Var, (Property<ct3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (k2cVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        ykbVar = this.s1;
        if (ykbVar == null) {
        }
        zkbVar = this.t1;
        if (zkbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(db9Var, (Property<db9, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((whbVar = this.L1) == null || TextUtils.isEmpty(whbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(ct3Var, (Property<ct3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(svaVar, (Property<sva, Float>) property132, fArr1222));
        alb albVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(albVar22, (Property<alb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(albVar22, (Property<alb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        gh8Var = this.G1;
        if (gh8Var != null) {
        }
        eh8Var = this.F1;
        if (eh8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(dlbVar, (Property<dlb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        bib bibVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(bibVar22, (Property<bib, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(bibVar22, (Property<bib, Float>) property1422, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + dlbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - bm.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(db9Var, (Property<db9, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(ct3Var, (Property<ct3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (k2cVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        r86 r86Var = this.E;
        if (r86Var != null) {
            r86Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        skb skbVar;
        byte b = this.g0;
        qn2 qn2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !qn2Var.e && !H(), z);
        blb blbVar = this.B0;
        boolean i = blbVar.i();
        rn2 rn2Var = this.H0;
        rn2Var.setSelected(i);
        c0(this.o0, qn2Var == null || !qn2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || qn2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (skbVar = this.C0) == null || !skbVar.a || qn2Var.e || blbVar.i()) ? false : true, z);
        c0(rn2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || qn2Var.e) ? false : true, z);
        c0(this.I0, qn2Var.e, z);
        this.P0.e(z, blbVar.i() ? blbVar.getFilledProgress() : 0.0f);
        boolean z3 = qn2Var.e;
        sm5 sm5Var = this.o1;
        if (z3) {
            sm5Var.w();
        } else {
            sm5Var.f(true);
        }
        f(this.b2, z);
        bm.S3(this.T0, this.P1 == -1 && this.g0 == 0, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z2 = true;
        }
        bm.S3(this.S0, z2, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = ij7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = ij7.e1().getFloat("frontflash_warmth", 0.9f);
            mo4 mo4Var = this.s;
            mo4Var.o = f;
            mo4Var.n = mo4.f(f);
            mo4Var.g();
            mo4Var.p = ij7.e1().getFloat("frontflash_intensity", 1.0f);
            mo4Var.i();
        }
    }

    public final void n0() {
        o3c o3cVar = this.I0;
        o3cVar.setTranslationX(-0.0f);
        float alpha = (o3cVar.getAlpha() * bm.M(46.0f)) + 0.0f;
        p3c p3cVar = this.G0;
        p3cVar.setTranslationX(-alpha);
        float alpha2 = (p3cVar.getAlpha() * bm.M(46.0f)) + alpha;
        rn2 rn2Var = this.H0;
        rn2Var.setTranslationX(-alpha2);
        float alpha3 = (rn2Var.getAlpha() * bm.M(46.0f)) + alpha2;
        o3c o3cVar2 = this.F0;
        o3cVar2.setTranslationX(-alpha3);
        float alpha4 = (o3cVar2.getAlpha() * bm.M(46.0f)) + alpha3;
        ko4 ko4Var = this.o0;
        ko4Var.setTranslationX(0.0f);
        ex exVar = this.J0.a;
        exVar.setPadding((int) ((ko4Var.getAlpha() * bm.M(46.0f)) + 0.0f + bm.M(8.0f)), 0, (int) (alpha4 + bm.M(8.0f)), 0);
        exVar.invalidate();
    }

    public final void o() {
        skb skbVar = this.C0;
        if (skbVar == null || skbVar.getTextureView() == null) {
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
                f += bm.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.d2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        ab9 ab9Var = this.i1;
        if (ab9Var != null) {
            int[] iArr = ab9Var.e;
            whb whbVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (whbVar == null || !whbVar.y0) ? 0 : iArr[0] - 1;
                ab9Var.J(i2, false, true);
                this.i1.L(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (whbVar != null && whbVar.y0) {
                i = iArr[0];
            }
            ab9Var.L(i);
            ab9 ab9Var2 = this.i1;
            if (ab9Var2 != null) {
                ab9Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            rjb rjbVar = this.r0;
            if (rjbVar != null) {
                rjbVar.dismiss();
                this.r0 = null;
            }
            whb whbVar = this.L1;
            long j = 0;
            byte b = 0;
            if (whbVar != null && !whbVar.h) {
                if ((this.w && whbVar.g) || whbVar.b != 0) {
                    whbVar.j = false;
                }
                whbVar.i(false);
            }
            this.L1 = null;
            nmc nmcVar = this.S;
            clb clbVar = this.Y0;
            if (nmcVar == null || clbVar == null) {
                if (clbVar != null && !z) {
                    clbVar.set(null);
                }
                e(0.0f, z, new wjb(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                ny4.a().c(this.A2);
                int i = this.c;
                ov7.f(i).n(this, ov7.D5);
                ov7.f(i).n(this, ov7.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            mpc mpcVar = clbVar.E;
            if (mpcVar != null) {
                mpcVar.f0();
                clbVar.E.l0();
                clbVar.E = null;
            }
            mpc mpcVar2 = clbVar.y;
            if (mpcVar2 != null) {
                j = mpcVar2.S();
                clbVar.y.f0();
                clbVar.y.l0();
                clbVar.y = null;
            }
            mpc mpcVar3 = clbVar.e;
            if (mpcVar3 != null) {
                j = mpcVar3.S();
                clbVar.e.f0();
                clbVar.e.l0();
                clbVar.e = null;
            }
            nmcVar.a(Long.valueOf(j), new yjb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        wjb wjbVar = new wjb(this, (byte) 3);
        rkb rkbVar = this.w1;
        whb whbVar = this.L1;
        if (rkbVar == null || whbVar == null) {
            wjbVar.run();
            return;
        }
        whbVar.f();
        boolean l0 = rkbVar.l0();
        boolean z = rkbVar.p0.getPainting().E;
        Utilities.g.b(new xea(this, rkbVar, whbVar.i0, whbVar.j0, whbVar, z, l0, wjbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new skb(this, activity, ij7.e1().getBoolean("stories_camera", false));
        se9 se9Var = this.P0;
        if (se9Var != null) {
            se9Var.h0 = 0.0f;
            se9Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new ckb(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : bm.M(46.0f));
        this.B0.setCameraView(this.C0);
        if (ij7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            ij7.e1().edit().putInt("storyhint2", ij7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!yu3.g0(this.C0.getContext()) || !ij7.e1().getBoolean("dualcam", yu3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && ij7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        ud1 ud1Var = this.D0;
        if (ud1Var == null) {
            ud1Var = new ud1(activity, new xjb(this, (byte) 4));
            this.D0 = ud1Var;
        }
        ud1Var.a(this.C0);
        x2a x2aVar = this.E0;
        if (x2aVar != null) {
            blb blbVar = this.B0;
            Object blurRenderNode = blbVar.getBlurRenderNode();
            x2aVar.G = blbVar;
            x2aVar.H = blurRenderNode;
            x2aVar.invalidate();
        }
    }

    public final boolean q0() {
        skb skbVar;
        if ((!this.Q1 && !this.R1) || (skbVar = this.C0) == null || !skbVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        whb whbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (whbVar = this.L1) == null) {
            return;
        }
        boolean z = whbVar.K;
        byte b = 1;
        clb clbVar = this.Y0;
        byte b2 = 0;
        if (z) {
            bitmap = null;
        } else {
            if (whbVar.Z0 == null) {
                q = clbVar.getPhotoBitmap();
            } else {
                ckb ckbVar = new ckb(this, (byte) 4);
                Point point = bm.q;
                q = whb.q(ckbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            moc textureView = clbVar.getTextureView();
            int orientation = clbVar.getOrientation();
            whb whbVar2 = this.L1;
            oh8 oh8Var = new oh8(this.b, textureView, bitmap, null, orientation, whbVar2 != null ? whbVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = oh8Var;
            this.r.addView(oh8Var);
            mh8 mh8Var = this.D1;
            if (mh8Var != null) {
                mh8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            clbVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            eh8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            alb albVar = this.i0;
            if (blurControl != null) {
                albVar.addView(blurControl);
            }
            gh8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                albVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new ekb(this, b2));
            this.C1.getCancelTextView().setOnClickListener(new ekb(this, b));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(bm.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        fy4 fy4Var = this.N0;
        blb blbVar = this.B0;
        if (fy4Var != null) {
            boolean z2 = blbVar != null && blbVar.i();
            fy4 fy4Var2 = this.N0;
            if (z2 == fy4Var2.Q) {
                return;
            } else {
                fy4Var = fy4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (fy4Var != null) {
            v();
        }
        fy4 fy4Var3 = new fy4(this, this.c, this.b, this.a, this.n2, z, !z, blbVar != null && blbVar.i());
        this.N0 = fy4Var3;
        fy4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(blbVar.i());
        this.N0.setMaxCount(Math.min(10, mn2.b() - blbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new wjb(this, (byte) 16));
        byte b = 2;
        this.N0.setOnSelectListener(new zq2(this, z, b));
        this.N0.setOnSelectMultipleListener(new bo6(this, b));
        kb6 kb6Var = this.m2;
        if (kb6Var != null) {
            js0 js0Var = this.N0.e;
            js0Var.B = kb6Var;
            js0Var.k0();
        }
        this.n.addView(this.N0, x2f.e(-1, -1, ov7.D1));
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
        whb whbVar;
        clb clbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        lj9 renderView;
        alb albVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        clb clbVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = clbVar2.getPaintSize();
        whb whbVar2 = this.L1;
        Bitmap decodeFile = (whbVar2 == null || !(whbVar2.c || whbVar2.g || this.I1 != null) || (file2 = whbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        whb whbVar3 = this.L1;
        boolean z6 = false;
        if (whbVar3 == null || (!(whbVar3.c || whbVar3.g || this.I1 != null) || (file = whbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                alb albVar2 = this.i0;
                int measuredWidth = albVar2.getMeasuredWidth();
                int measuredHeight = albVar2.getMeasuredHeight();
                whbVar = this.L1;
                if (whbVar != null || whbVar.M) {
                    clbVar = clbVar2;
                    z2 = false;
                } else {
                    clbVar = clbVar2;
                    z2 = true;
                }
                File file3 = whbVar != null ? null : whbVar.L;
                if (whbVar == null && whbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (whbVar != null || whbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = clbVar.getOrientation();
                whb whbVar4 = this.L1;
                ArrayList arrayList = whbVar4 != null ? whbVar4.T0 : null;
                iu6 iu6Var = new iu6();
                v10 v10Var = this.t0;
                clb clbVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                rkb rkbVar = new rkb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, whbVar4, measuredWidth, measuredHeight, iu6Var, this.s0, this.a, v10Var, clbVar3);
                this.w1 = rkbVar;
                whb whbVar5 = this.L1;
                rkbVar.setHasAudio(whbVar5 == null && whbVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    albVar = albVar2;
                    albVar.addView(this.x1);
                } else {
                    albVar = albVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    albVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    albVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    albVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    albVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new wjb(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new wjb(this, (byte) 14));
                rkb rkbVar2 = this.w1;
                rkbVar2.s0.setVisibility(0);
                rkbVar2.p0.setVisibility(0);
                rkbVar2.q0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        alb albVar22 = this.i0;
        int measuredWidth2 = albVar22.getMeasuredWidth();
        int measuredHeight2 = albVar22.getMeasuredHeight();
        whbVar = this.L1;
        if (whbVar != null) {
        }
        clbVar = clbVar2;
        z2 = false;
        if (whbVar != null) {
        }
        if (whbVar == null) {
        }
        z3 = false;
        if (whbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = clbVar.getOrientation();
        whb whbVar42 = this.L1;
        ArrayList arrayList2 = whbVar42 != null ? whbVar42.T0 : null;
        iu6 iu6Var2 = new iu6();
        v10 v10Var2 = this.t0;
        clb clbVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        rkb rkbVar3 = new rkb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, whbVar42, measuredWidth2, measuredHeight2, iu6Var2, this.s0, this.a, v10Var2, clbVar32);
        this.w1 = rkbVar3;
        whb whbVar52 = this.L1;
        rkbVar3.setHasAudio(whbVar52 == null && whbVar52.y != null);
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
        this.w1.setOnDoneButtonClickedListener(new wjb(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new wjb(this, (byte) 14));
        rkb rkbVar22 = this.w1;
        rkbVar22.s0.setVisibility(0);
        rkbVar22.p0.setVisibility(0);
        rkbVar22.q0.setVisibility(0);
    }

    public final void u(boolean z) {
        ud1 ud1Var = this.D0;
        if (ud1Var != null) {
            ud1Var.f = null;
            Utilities.e.a((m79) ud1Var.h);
            this.D0 = null;
            blb blbVar = this.B0;
            if (blbVar != null) {
                blbVar.c.b(null);
            }
        }
        x2a x2aVar = this.E0;
        if (x2aVar != null) {
            x2aVar.G = null;
            x2aVar.H = null;
            x2aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new wjb(this, (byte) 9));
                return;
            }
            b0(new wjb(this, (byte) 10));
            this.C0.destroy(true, null);
            bm.E2(this.C0);
            blb blbVar2 = this.B0;
            if (blbVar2 != null) {
                blbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        fy4 fy4Var = this.N0;
        if (fy4Var == null) {
            return;
        }
        this.n.removeView(fy4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        jza jzaVar = this.p2;
        if (jzaVar != null) {
            jzaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        oh8 oh8Var = this.C1;
        if (oh8Var == null) {
            return;
        }
        oh8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        alb albVar = this.i0;
        if (textureView != null) {
            albVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        eh8 eh8Var = this.F1;
        if (eh8Var != null) {
            albVar.removeView(eh8Var);
            this.F1 = null;
        }
        gh8 gh8Var = this.G1;
        if (gh8Var != null) {
            albVar.removeView(gh8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        rkb rkbVar = this.w1;
        if (rkbVar != null) {
            rkbVar.s0.removeAllViews();
            rkb rkbVar2 = this.w1;
            td1 td1Var = rkbVar2.L1;
            if (td1Var != null) {
                td1Var.b.c();
                ud1 ud1Var = td1Var.c;
                if (ud1Var != null) {
                    ud1Var.e();
                    td1Var.c = null;
                }
            }
            rkbVar2.p0.h();
            rkbVar2.s0.setVisibility(8);
            rkbVar2.r0.setVisibility(8);
            rkbVar2.f0.postRunnable(new in6((byte) 12));
            d58 d58Var = rkbVar2.P1;
            if (d58Var != null) {
                d58Var.dismiss();
            }
            fp2 fp2Var = rkbVar2.u1;
            if (fp2Var != null) {
                fp2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            lj9 lj9Var = this.x1;
            alb albVar = this.i0;
            if (lj9Var != null) {
                albVar.removeView(lj9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                albVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                albVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                albVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                albVar.removeView(view4);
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
