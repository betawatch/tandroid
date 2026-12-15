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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ulb implements nv7 {
    public static ulb H2;
    public mn2 A0;
    public View A1;
    public final pkb A2;
    public final ilb B0;
    public View B1;
    public boolean B2;
    public zkb C0;
    public rh8 C1;
    public boolean C2;
    public ud1 D0;
    public final ph8 D1;
    public boolean D2;
    public final t86 E;
    public final a3a E0;
    public TextureView E1;
    public elb E2;
    public ValueAnimator F;
    public final v3c F0;
    public hh8 F1;
    public float F2;
    public plb G;
    public final w3c G0;
    public jh8 G1;
    public ValueAnimator G2;
    public float H;
    public final rn2 H0;
    public File H1;
    public final RectF I;
    public final v3c I0;
    public ArrayList I1;
    public float J;
    public final qn2 J0;
    public ArrayList J1;
    public boolean K;
    public final brc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public dib L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public hy4 N0;
    public long N1;
    public long O;
    public ut3 O0;
    public boolean O1;
    public boolean P;
    public final ve9 P0;
    public int P1;
    public final qo Q;
    public final o61 Q0;
    public boolean Q1;
    public Runnable R;
    public final rkb R0;
    public boolean R1;
    public umc S;
    public final mo4 S0;
    public boolean S1;
    public int T;
    public final mo4 T0;
    public boolean T1;
    public int U;
    public final qm5 U0;
    public float U1;
    public int V;
    public final qm5 V0;
    public int V1;
    public boolean W;
    public final qed W0;
    public boolean W1;
    public boolean X;
    public final um5 X0;
    public boolean X1;
    public boolean Y;
    public final jlb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final s83 a;
    public int a0;
    public final s2c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final sqc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final ev8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final klb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final qkb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final et3 f1;
    public Runnable f2;
    public byte g0;
    public db9 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final gb9 h1;
    public seb h2;
    public final hlb i0;
    public db9 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final n91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final um5 l1;
    public boolean l2;
    public final iib m0;
    public final um5 m1;
    public mb6 m2;
    public final tlb n;
    public final FrameLayout n0;
    public final um5 n1;
    public iu6 n2;
    public final mo4 o0;
    public final um5 o1;
    public ValueAnimator o2;
    public final gba p0;
    public final fv8 p1;
    public mza p2;
    public final vva q0;
    public final rfc q1;
    public Boolean q2;
    public final mlb r;
    public yjb r0;
    public kd1 r1;
    public fkb r2;
    public final oo4 s;
    public final cn0 s0;
    public flb s1;
    public AnimatorSet s2;
    public final v10 t0;
    public glb t1;
    public boolean t2;
    public final pz8 u0;
    public final s2c u1;
    public int u2;
    public boolean v0;
    public final o61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public ykb w1;
    public qlb w2;
    public long x;
    public String x0;
    public oj9 x1;
    public boolean x2;
    public llb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public dkb y2;
    public wjb z0;
    public View z1;
    public f33 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [pkb] */
    public ulb(Activity activity, int i) {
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
        this.z0 = new wjb();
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
        ukb ukbVar = new ukb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new oy4() { // from class: pkb
            @Override // oy4
            public final void a(ly4 ly4Var, int[] iArr) {
                ve9 ve9Var = ulb.this.P0;
                if (ve9Var != null) {
                    ve9Var.h();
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
        tlb tlbVar = new tlb(this, activity);
        this.n = tlbVar;
        byte b = 7;
        jkb jkbVar = new jkb(this, b);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(tlbVar, jkbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        oo4 oo4Var = new oo4(activity, windowManager, this.n, layoutParams);
        this.s = oo4Var;
        oo4Var.a(new clb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        tlb tlbVar2 = this.n;
        mlb mlbVar = new mlb(this, activity);
        this.r = mlbVar;
        tlbVar2.addView(mlbVar);
        mlb mlbVar2 = this.r;
        hlb hlbVar = new hlb(this, activity);
        this.i0 = hlbVar;
        mlbVar2.addView(hlbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new cn0(this.i0);
        this.t0 = new v10();
        mlb mlbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        mlbVar3.addView(frameLayout);
        mlb mlbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        mlbVar4.addView(frameLayout2);
        mlb mlbVar5 = this.r;
        iib iibVar = new iib((byte) 1, activity, this);
        this.m0 = iibVar;
        mlbVar5.addView(iibVar);
        byte b2 = 8;
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        mlb mlbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        mlbVar6.addView(frameLayout3);
        e41.a(this.n, new zz((byte) 16));
        ilb ilbVar = new ilb(this, activity, this.s0, this.r, s83Var);
        this.B0 = ilbVar;
        tlb tlbVar3 = this.n;
        Objects.requireNonNull(tlbVar3);
        byte b3 = 20;
        ilbVar.setCancelGestures(new x8b(tlbVar3, b3));
        this.B0.setResetState(new dkb(this, (byte) 21));
        this.i0.addView(this.B0, h3f.e(-1, -1, rv7.D1));
        this.B0.setOnClickListener(new lkb(this, (byte) 13));
        hlb hlbVar2 = this.i0;
        boolean z = this.K;
        hlbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        hlb hlbVar3 = this.i0;
        float M = bm.M(12.0f);
        sj sjVar = hsc.a;
        hlbVar3.setOutlineProvider(new fsc(0, M));
        this.i0.setClipToOutline(true);
        dkb dkbVar = new dkb(this, (byte) 22);
        ph8 ph8Var = new ph8(activity);
        ph8Var.a = new TextPaint(1);
        ph8Var.b = new TextPaint(1);
        f73 f73Var = f73.h;
        ph8Var.s = new gn(ph8Var, 0L, 350L, f73Var);
        ph8Var.J = new i38(ph8Var, b3);
        ph8Var.y = dkbVar;
        this.D1 = ph8Var;
        jlb jlbVar = new jlb(this, activity, this.s0, this.t0);
        this.Y0 = jlbVar;
        jlbVar.setCollageView(this.B0);
        jlb jlbVar2 = this.Y0;
        jlbVar2.w = new dkb(this, (byte) 23);
        jlbVar2.setOnTapListener(new dkb(this, (byte) 24));
        this.Y0.setVisibility(8);
        jlb jlbVar3 = this.Y0;
        jlbVar3.O = new dkb(this, (byte) 25);
        this.i0.addView(jlbVar3, h3f.e(-1, -1, rv7.D1));
        this.i0.addView(this.D1, h3f.e(-1, -1, rv7.D1));
        tlb tlbVar4 = this.n;
        byte b4 = 13;
        klb klbVar = new klb(this, activity, tlbVar4, tlbVar4, this.r, s83Var, this.s0);
        this.d1 = klbVar;
        klbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new jja((byte) 21));
        e41.a(this.m0, new dz(this, (byte) 23));
        this.d1.setOnHeightUpdate(new ekb(this, (byte) 14));
        byte b5 = 5;
        this.d1.setOnPeriodUpdate(new ekb(this, b5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new ekb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new ekb(this, b));
        pz8 pz8Var = new pz8(b4, activity, this);
        this.u0 = pz8Var;
        this.r.addView(pz8Var);
        s2c s2cVar = new s2c(activity, this.r, this.i0, s83Var, this.s0);
        this.a1 = s2cVar;
        s2cVar.setOnTimelineClick(new dkb(this, (byte) 17));
        this.a1.setOnHeightChange(new dkb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, h3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        sqc sqcVar = new sqc(activity);
        this.b1 = sqcVar;
        sqcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, h3f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, h3f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, h3f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        s2c s2cVar2 = new s2c(activity, this.r, this.i0, s83Var, this.s0);
        this.u1 = s2cVar2;
        s2cVar2.Y0 = true;
        s2cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, h3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        qkb qkbVar = new qkb(this, activity, s83Var, this.s0);
        this.e1 = qkbVar;
        qkbVar.setVisibility(8);
        this.m0.addView(this.e1, h3f.e(-1, -2, 85));
        mo4 mo4Var = new mo4(activity);
        this.o0 = mo4Var;
        mo4Var.setContentDescription(hi6.M0(2131754874, null));
        mo4 mo4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        mo4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        mo4 mo4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mo4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(cyb.c0(553648127, 1, -1));
        this.o0.setOnClickListener(new lkb(this, (byte) 2));
        this.j0.addView(this.o0, h3f.e(56, 56, 51));
        this.s.a(this.o0);
        gba gbaVar = new gba(activity, i);
        this.p0 = gbaVar;
        gbaVar.a(false, false);
        this.p0.setOnClickListener(new ky8(this, activity, (byte) 29));
        this.j0.addView(this.p0, h3f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        vva vvaVar = new vva(activity);
        this.q0 = vvaVar;
        vvaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(bm.o());
        this.q0.l(hi6.M0(2131745995, null), false);
        this.q0.getPaint().setShadowLayer(bm.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(bm.M(144.0f));
        this.j0.addView(this.q0, h3f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, h3f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        ekb ekbVar = new ekb(this, b2);
        tlb tlbVar5 = this.n;
        et3 et3Var = new et3(activity);
        et3Var.x = true;
        et3Var.y = true;
        et3Var.h = ekbVar;
        et3Var.a = i;
        et3Var.b = tlbVar5;
        et3Var.setScaleType(scaleType);
        et3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        et3Var.setBackground(cyb.c0(553648127, 1, -1));
        et3Var.setVisibility(8);
        et3Var.setAlpha(0.0f);
        et3Var.setOnClickListener(new vh3(et3Var, b5));
        et3Var.f = new nk2(bm.M(18.0f), bm.M(2.0f), -1);
        et3Var.d();
        this.f1 = et3Var;
        um5 um5Var = new um5(activity, 1);
        um5Var.o(1.0f, -71.0f);
        um5Var.d = 2000L;
        um5Var.V = false;
        um5Var.I.r(true, false);
        this.l1 = um5Var;
        um5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.l1, h3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        gb9 gb9Var = new gb9(activity);
        this.h1 = gb9Var;
        gb9Var.setScaleType(scaleType);
        gb9 gb9Var2 = this.h1;
        dib dibVar = this.L1;
        gb9Var2.setImageResource((dibVar == null || !dibVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(cyb.c0(553648127, 1, -1));
        this.h1.setOnClickListener(new lkb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        n91 n91Var = new n91(activity);
        this.k1 = n91Var;
        n91Var.setBackground(cyb.c0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new lkb(this, (byte) 4));
        this.k0.addView(this.k1, h3f.r(46, 56, 53));
        this.k0.addView(this.h1, h3f.r(46, 56, 53));
        this.k0.addView(this.f1, h3f.e(46, 56, 53));
        v3c v3cVar = new v3c(activity);
        this.F0 = v3cVar;
        v3cVar.setBackground(cyb.c0(553648127, 1, -1));
        this.F0.setOnClickListener(new lkb(this, b5));
        this.F0.setOnLongClickListener(new yt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, h3f.e(56, 56, 53));
        w3c w3cVar = new w3c(activity);
        this.G0 = w3cVar;
        w3cVar.setContentDescription(hi6.M0(2131754882, null));
        this.G0.setOnClickListener(new lkb(this, (byte) 6));
        boolean g0 = av3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, h3f.e(56, 56, 53));
        rn2 rn2Var = new rn2(activity);
        this.H0 = rn2Var;
        rn2Var.setContentDescription(hi6.M0(2131754891, null));
        this.H0.setBackground(cyb.c0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (mn2) mn2.a().get(6);
        }
        this.H0.setOnClickListener(new lkb(this, (byte) 7));
        this.H0.a(new nn2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, h3f.e(56, 56, 53));
        v3c v3cVar2 = new v3c(activity);
        this.I0 = v3cVar2;
        v3cVar2.setContentDescription(hi6.M0(2131754890, null));
        this.I0.setBackground(cyb.c0(553648127, 1, -1));
        this.I0.a(new nn2(new mn2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new lkb(this, b2));
        this.s.a(this.I0);
        this.j0.addView(this.I0, h3f.e(56, 56, 53));
        qn2 qn2Var = new qn2(activity, this.s);
        this.J0 = qn2Var;
        qn2Var.a.A0(6);
        this.J0.setSelected((mn2) null);
        this.J0.setOnLayoutClick(new ekb(this, (byte) 9));
        this.j0.addView(this.J0, h3f.e(-1, 56, 53));
        um5 um5Var2 = new um5(activity, 1);
        um5Var2.o(1.0f, -20.0f);
        um5Var2.d = 5000L;
        um5Var2.j(true);
        um5Var2.u(hi6.M0(2131744273, null));
        um5Var2.r0 = new gxa((byte) 6);
        this.m1 = um5Var2;
        um5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.m1, h3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        um5 um5Var3 = new um5(activity, 2);
        um5Var3.o(0.0f, 28.0f);
        um5Var3.d = 5000L;
        um5Var3.q(true);
        this.n1 = um5Var3;
        this.j0.addView(um5Var3, h3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        um5 um5Var4 = new um5(activity, 1);
        um5Var4.o(1.0f, -20.0f);
        um5Var4.d = 5000L;
        um5Var4.u(hi6.M0(2131744261, null));
        this.o1 = um5Var4;
        um5Var4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.o1, h3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        brc brcVar = new brc(activity);
        Paint paint = new Paint(1);
        brcVar.a = paint;
        Paint paint2 = new Paint(1);
        brcVar.b = paint2;
        brcVar.e = new gn(brcVar, 0L, 250L, f73Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        io ioVar = new io(false, true, true);
        brcVar.c = ioVar;
        ioVar.n(0.3f, 250L, f73Var);
        ioVar.w(bm.M(13.0f));
        ioVar.u(-1);
        ioVar.x(bm.o());
        ioVar.setCallback(brcVar);
        ioVar.b = 1;
        brcVar.a(0L, false);
        this.K0 = brcVar;
        i0(false, false);
        this.j0.addView(this.K0, h3f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.M();
        ve9 ve9Var = new ve9(activity);
        this.P0 = ve9Var;
        ve9Var.setDelegate(ukbVar);
        ve9 ve9Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        ve9Var2.o0 = -1.0f;
        ve9Var2.p0 = z2;
        ve9Var2.invalidate();
        this.l0.addView(this.P0, h3f.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        o61 o61Var = new o61(s83Var, activity, true);
        this.Q0 = o61Var;
        o61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(hi6.M0(2131748506, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, h3f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new lkb(this, (byte) 9));
        um5 um5Var5 = new um5(activity, 3);
        um5Var5.q(true);
        um5Var5.u(hi6.M0(2131744271, null));
        um5Var5.h = bm.M(320.0f);
        um5Var5.d = 5000L;
        um5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = um5Var5;
        this.l0.addView(um5Var5, h3f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        qed qedVar = new qed(activity);
        this.W0 = qedVar;
        qedVar.N = false;
        qedVar.setAlpha(0.0f);
        this.l0.addView(this.W0, h3f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new jkb(this, b2));
        qed qedVar2 = this.W0;
        this.U1 = 0.0f;
        qedVar2.b(false, 0.0f);
        a3a a3aVar = new a3a(activity, i, new dkb(this, (byte) 20));
        this.E0 = a3aVar;
        a3aVar.c = new ekb(this, (byte) 10);
        this.l0.addView(a3aVar, h3f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        rkb rkbVar = new rkb(this, activity);
        this.R0 = rkbVar;
        rkbVar.setOnSwitchModeListener(new ekb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new ekb(this, (byte) 12));
        this.n0.addView(this.R0, h3f.e(-1, 48, 55));
        this.s.a(this.R0);
        mo4 mo4Var4 = new mo4(activity);
        this.S0 = mo4Var4;
        mo4Var4.setContentDescription(hi6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(cyb.c0(553648127, 1, -1));
        this.n0.addView(this.S0, h3f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new lkb(this, (byte) 10));
        mo4 mo4Var5 = new mo4(activity);
        this.T0 = mo4Var5;
        mo4Var5.setContentDescription(hi6.M0(2131748508, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(cyb.c0(553648127, 1, -1));
        this.n0.addView(this.T0, h3f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new lkb(this, (byte) 11));
        qm5 qm5Var = new qm5(activity);
        this.U0 = qm5Var;
        this.n0.addView(qm5Var, h3f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        qm5 qm5Var2 = new qm5(activity);
        this.V0 = qm5Var2;
        qm5Var2.a.t(hi6.M0(2131744260, null), false, true);
        qm5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, h3f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        o61 o61Var2 = new o61(s83Var, activity, true);
        o61Var2.setRoundRadius(24);
        this.v1 = o61Var2;
        o61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(hi6.M0(2131744246, null), false, true);
        this.v1.setOnClickListener(new lkb(this, (byte) 12));
        this.n0.addView(this.v1, h3f.d(-1, 48.0f, rv7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        ev8 ev8Var = new ev8(activity);
        ev8Var.b = new ArrayList();
        ev8Var.e = true;
        ev8Var.h = true;
        View view = new View(activity);
        ev8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        ev8Var.addView(view, h3f.e(-1, -1, rv7.D1));
        ev8Var.a(0, R.drawable.media_draw, hi6.M0(2131754809, null));
        ev8Var.a(2, R.drawable.msg_photo_sticker, hi6.M0(2131754751, null));
        ev8Var.a(1, R.drawable.msg_photo_text2, hi6.M0(2131754802, null));
        ev8Var.a(3, R.drawable.media_crop, hi6.M0(2131751658, null));
        ev8Var.a(4, R.drawable.msg_photo_settings, hi6.M0(2131754806, null));
        String M0 = hi6.M0(2131745274, null);
        ev8Var.d = M0;
        ev8Var.e = true;
        dv8 dv8Var = new dv8(ev8Var, activity, M0, true);
        ev8Var.c = dv8Var;
        dv8Var.setContentDescription(hi6.M0(2131745274, null));
        ev8Var.addView(ev8Var.c, h3f.c(-2.0f, -2));
        ev8Var.e();
        this.c1 = ev8Var;
        ev8Var.setVisibility(8);
        this.c1.setOnClickListener(new ekb(this, (byte) 13));
        this.n0.addView(this.c1, h3f.e(-1, 52, 23));
        rfc rfcVar = new rfc(activity);
        this.q1 = rfcVar;
        rfcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, h3f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        fv8 fv8Var = new fv8(activity, i, s83Var);
        this.p1 = fv8Var;
        this.i0.addView(fv8Var, h3f.e(-1, -1, rv7.D1));
        m0(false);
    }

    public static ulb D(Activity activity, int i) {
        ulb ulbVar = H2;
        if (ulbVar != null && (ulbVar.b != activity || ulbVar.c != i)) {
            ulbVar.p(false);
            ulbVar = null;
            H2 = null;
        }
        if (ulbVar != null) {
            return ulbVar;
        }
        ulb ulbVar2 = new ulb(activity, i);
        H2 = ulbVar2;
        return ulbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = o40.e(context, R.drawable.story_camera);
        int M = bm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new dlb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        ulb ulbVar = H2;
        if (ulbVar != null) {
            ulbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        dib dibVar = this.L1;
        if (dibVar != null) {
            return dibVar.r();
        }
        return 1;
    }

    public final String B() {
        zkb zkbVar = this.C0;
        if (zkbVar == null || zkbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.v2.get(this.u2);
    }

    public final ut3 C() {
        if (this.O0 == null) {
            ut3 ut3Var = new ut3(this.b);
            this.O0 = ut3Var;
            this.l0.addView(ut3Var, h3f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        zkb zkbVar = this.C0;
        if (zkbVar == null || zkbVar.getCameraSession() == null) {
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
            db9 db9Var = new db9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
            this.i1 = db9Var;
            db9Var.h = true;
            dib dibVar = this.L1;
            if (dibVar == null || !dibVar.y0) {
                db9Var.L(0);
                this.i1.I(0);
            } else {
                db9Var.I(35);
                this.i1.L(36);
            }
            this.i1.a0 = true;
            int u0 = cyb.u0(cyb.D9, this.a);
            this.i1.M(u0, "Sunny");
            this.i1.M(u0, "Path 6");
            this.i1.M(u0, "Path");
            this.i1.M(u0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(cyb.c0(553648127, 1, -1));
            this.j1.setOnClickListener(new lkb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, h3f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        ykb ykbVar = this.w1;
        if (ykbVar == null) {
            return;
        }
        this.w2 = null;
        ykbVar.getTopLayout().setAlpha(0.0f);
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
        hy4 hy4Var;
        if (this.X || (hy4Var = this.N0) == null) {
            return false;
        }
        return hy4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) bm.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m)));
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
        dib dibVar;
        dib dibVar2;
        o61 o61Var;
        vva vvaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        dib dibVar3;
        dib dibVar4;
        dib dibVar5;
        dib dibVar6;
        zkb zkbVar;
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
        ev8 ev8Var = this.c1;
        if (ev8Var != null) {
            ev8Var.b(i == 1, z);
        }
        qn2 qn2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !qn2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !qn2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || qn2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        ilb ilbVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (zkbVar = this.C0) == null || !zkbVar.a || qn2Var.e || ilbVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || qn2Var.e) ? false : true, z);
        m0(z);
        et3 et3Var = this.f1;
        n91 n91Var = this.k1;
        gb9 gb9Var = this.h1;
        s2c s2cVar = this.u1;
        s2c s2cVar2 = this.a1;
        o61 o61Var2 = this.v1;
        vva vvaVar2 = this.q0;
        klb klbVar = this.d1;
        qm5 qm5Var = this.V0;
        qm5 qm5Var2 = this.U0;
        a3a a3aVar = this.E0;
        jlb jlbVar = this.Y0;
        iib iibVar = this.m0;
        rkb rkbVar = this.R0;
        ve9 ve9Var = this.P0;
        if (!z) {
            zkb zkbVar2 = this.C0;
            if (zkbVar2 != null) {
                zkbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            jlbVar.setAlpha(((i != 1 || ilbVar.i()) && i != 2) ? 0.0f : 1.0f);
            ilbVar.setAlpha((i == 0 || (i == 1 && ilbVar.i())) ? 1.0f : 0.0f);
            ve9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            ve9Var.setTranslationY(i == 0 ? 0.0f : bm.M(16.0f));
            a3aVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            rkbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            rkbVar.setTranslationY((i != 0 || H()) ? bm.M(16.0f) : 0.0f);
            qm5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            qm5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            iibVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            iibVar.setTranslationY((i == 1 || i == 2) ? 0.0f : bm.M(12.0f));
            klbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            gb9Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            n91Var.setAlpha((i != 1 || (this.P1 != 1 && ((dibVar2 = this.L1) == null || TextUtils.isEmpty(dibVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            et3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (dibVar = this.L1) != null && dibVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            s2cVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            s2cVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            vvaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            o61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        zkb zkbVar3 = this.C0;
        if (zkbVar3 != null) {
            o61Var = o61Var2;
            vvaVar = vvaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(zkbVar3, (Property<zkb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            o61Var = o61Var2;
            vvaVar = vvaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || ilbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(jlbVar, (Property<jlb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && ilbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ilbVar, (Property<ilb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ve9Var, (Property<ve9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : bm.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(ve9Var, (Property<ve9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(a3aVar, (Property<a3a, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(rkbVar, (Property<rkb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(rkbVar, (Property<rkb, Float>) property2, (i != 0 || H()) ? bm.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(qm5Var2, (Property<qm5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(qm5Var, (Property<qm5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(iibVar, (Property<iib, Float>) property, ((i == 1 && ((dibVar6 = this.L1) == null || dibVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((dibVar5 = this.L1) == null || dibVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = bm.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(iibVar, (Property<iib, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(klbVar, (Property<klb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(vvaVar, (Property<vva, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(o61Var, (Property<o61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(s2cVar2, (Property<s2c, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(s2cVar, (Property<s2c, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(gb9Var, (Property<gb9, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property, (i == 1 || (this.P1 != 1 && ((dibVar4 = this.L1) == null || TextUtils.isEmpty(dibVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(et3Var, (Property<et3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (dibVar3 = this.L1) != null && dibVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<qed, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new vkb(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(f73.h);
                this.j2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(iibVar, (Property<iib, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(klbVar, (Property<klb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(vvaVar, (Property<vva, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(o61Var, (Property<o61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(s2cVar2, (Property<s2c, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(s2cVar, (Property<s2c, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(gb9Var, (Property<gb9, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property, (i == 1 || (this.P1 != 1 && ((dibVar4 = this.L1) == null || TextUtils.isEmpty(dibVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(et3Var, (Property<et3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<qed, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new vkb(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(f73.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        seb sebVar = this.h2;
        if (sebVar != null) {
            bm.r(sebVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new seb((Object) this, (Object) runnable, (byte) 26);
        jlb jlbVar = this.Y0;
        jlbVar.setAlpha(0.0f);
        jlbVar.setVisibility(0);
        jlbVar.n(this.L1, this.h2, j);
        jlbVar.q(this.L1, false);
        bm.g3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        dib dibVar;
        dib dibVar2;
        dib dibVar3;
        ykb ykbVar;
        dib dibVar4;
        ykb ykbVar2;
        ykb ykbVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            klb klbVar = this.d1;
            if (klbVar != null && klbVar.O1) {
                klbVar.N1 = false;
                klbVar.z(false, false);
                return false;
            }
            if (this.R1) {
                ve9 ve9Var = this.P0;
                if (ve9Var.s0) {
                    ve9Var.s0 = false;
                    ve9Var.w0 = SystemClock.elapsedRealtime();
                    ve9Var.v0 = true;
                    ((ukb) ve9Var.a).e(false);
                    ve9Var.K.c(false);
                    ve9Var.L.c(false);
                    ve9Var.M.c(false);
                    ve9Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !klbVar.p()) {
                qkb qkbVar = this.e1;
                if (qkbVar.N) {
                    qkbVar.d(false, true);
                    return false;
                }
                hy4 hy4Var = this.N0;
                if (hy4Var != null) {
                    t7 t7Var = hy4Var.H;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (hy4Var.w.c()) {
                        bm.w1(searchField);
                        return false;
                    }
                    hy4Var.y.G(t7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (ykbVar3 = this.w1) == null || !ykbVar3.r0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    ilb ilbVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = ilbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((vn2) obj).n != null) {
                                ilbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((dibVar2 = this.L1) == null || (!dibVar2.n && !dibVar2.u)) && !this.v0)) {
                        if (dibVar2 != null && dibVar2.g && ((ykbVar2 = this.w1) == null || !ykbVar2.l0())) {
                            dib dibVar5 = this.L1;
                            if (!dibVar5.j) {
                            }
                        }
                        ykb ykbVar4 = this.w1;
                        if (ykbVar4 == null || !ykbVar4.r0()) {
                            if (this.w0 == 0 && (((this.M1 && !ilbVar.i() && (((ykbVar = this.w1) == null || !ykbVar.l0()) && ((dibVar4 = this.L1) == null || dibVar4.Z0 == null))) || !this.c1.h) && (((dibVar3 = this.L1) == null || !dibVar3.g || (!dibVar3.n && !dibVar3.u)) && !this.v0 && (dibVar3 == null || !dibVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            s83 s83Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s83Var, this.b);
                            String M0 = hi6.M0(2131751364, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = hi6.M0(2131746920, null);
                            dib dibVar6 = this.L1;
                            if (dibVar6 != null && !dibVar6.g && !dibVar6.o) {
                                alertDialog$Builder.h(hi6.M0(dibVar6.c ? 2131744210 : 2131744042, null), new jkb(this, (byte) 9));
                            }
                            dib dibVar7 = this.L1;
                            alertDialog$Builder.j(hi6.M0((dibVar7 == null || !dibVar7.c || dibVar7.g) ? 2131751365 : 2131744243, null), new jkb(this, (byte) 10));
                            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                            deVar.show();
                            View d = deVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = cyb.k7;
                                ezb.X((TextView) d, i2, s83Var);
                                wv9 V = cyb.V(hp2.o(cyb.u0(i2, s83Var), 51), 6, 6);
                                azb g = ezb.g(i2, 51);
                                d.setBackground(V);
                                ezb.j(d, V, null, g, s83Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (dibVar = this.L1) == null || dibVar.b0) {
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
        ve9 ve9Var = this.P0;
        if (i == 0) {
            u(false);
            ve9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        klb klbVar = this.d1;
        iib iibVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            iibVar.setVisibility(i2 == 1 ? 0 : 8);
            klbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        sqc sqcVar = this.b1;
        jlb jlbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            iibVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            jlbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            rfc rfcVar = this.q1;
            rfcVar.setAlpha(0.0f);
            rfcVar.setVisibility(8);
            sqcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        ph8 ph8Var = this.D1;
        if (i2 == 1) {
            dib dibVar = this.L1;
            if (dibVar == null || !dibVar.n) {
                t();
                G();
            }
            if (ph8Var != null) {
                ph8Var.setAllowTouch(false);
            }
            jlbVar.x(2, false);
            jlbVar.x(3, false);
            jlbVar.x(4, false);
            jlbVar.x(5, false);
            jlbVar.x(7, false);
            dib dibVar2 = this.L1;
            j = 0;
            sqcVar.setVisibility((dibVar2 == null || dibVar2.h0 < 30000) ? 8 : 0);
            iibVar.setAlpha(1.0f);
            iibVar.setTranslationY(0.0f);
            dib dibVar3 = this.L1;
            klbVar.setVisibility((dibVar3 == null || dibVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            ut3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            xf3 xf3Var = C.h;
            if (xf3Var != null) {
                bm.r(xf3Var);
            }
            xf3 xf3Var2 = new xf3(C, (byte) 18);
            C.h = xf3Var2;
            bm.g3(xf3Var2, 3500L);
            ve9Var.h();
        }
        this.W1 = false;
        if (ph8Var != null) {
            ph8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (klbVar != null) {
            klbVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            py6.d0(i4).D(0);
            py6.d0(i4).Y0(false, true, false, 0);
            py6.d0(i4).Y0(false, true, false, 2);
            bgb O1 = lj7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            lj7.s1(i4).O1().T();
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
        ilb ilbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        dib dibVar;
        boolean z;
        String str2;
        s2c s2cVar;
        qkb qkbVar;
        s06 s06Var;
        boolean z2;
        ph8 ph8Var;
        um5 um5Var;
        ykb ykbVar;
        um5 um5Var2;
        dib dibVar2;
        long j;
        dib dibVar3;
        File file;
        n2c n2cVar;
        gb9 gb9Var;
        CharSequence charSequence2;
        boolean z3;
        dib dibVar4;
        uy n;
        dib dibVar5;
        toc textureView;
        dib dibVar6;
        ilb ilbVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            ve9 ve9Var = this.P0;
            ve9Var.setVisibility(0);
            if (ve9Var != null) {
                ve9Var.g(false);
            }
            this.R0.setVisibility(0);
            qed qedVar = this.W0;
            qedVar.setVisibility(0);
            qedVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            dib dibVar7 = this.L1;
            if (dibVar7 != null) {
                dibVar7.i(false);
                this.L1 = null;
            }
            if (ilbVar2 != null) {
                ilbVar2.b();
                ve9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new dkb(this, (byte) 11));
            ut3 ut3Var = this.O0;
            if (ut3Var != null) {
                ut3Var.setVisibility(8);
            }
            this.X0.f(true);
            um5 um5Var3 = this.m1;
            if (um5Var3 != null) {
                um5Var3.f(true);
            }
        }
        s2c s2cVar2 = this.a1;
        iib iibVar = this.m0;
        gb9 gb9Var2 = this.h1;
        ev8 ev8Var = this.c1;
        jlb jlbVar = this.Y0;
        klb klbVar = this.d1;
        vva vvaVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            dib dibVar8 = i2 == 1 ? this.L1 : null;
            et3 et3Var = this.f1;
            et3Var.setEntry(dibVar8);
            int i5 = this.P1;
            ilbVar = ilbVar2;
            n91 n91Var = this.k1;
            if (i5 == 1) {
                gb9Var2.setVisibility(0);
                dib dibVar9 = this.L1;
                f0(dibVar9 != null && dibVar9.Y, false);
                n91Var.setVisibility(0);
                jlbVar.x(-9982, false);
                ((go8) n91Var.c).a(jlbVar.j(), false);
                vvaVar.setRightPadding(bm.M(144.0f));
                r8 = 0;
            } else {
                dib dibVar10 = this.L1;
                if (dibVar10 == null || TextUtils.isEmpty(dibVar10.y)) {
                    r8 = 0;
                    vvaVar.setRightPadding(bm.M(48.0f));
                } else {
                    gb9Var2.setVisibility(8);
                    r8 = 0;
                    n91Var.setVisibility(0);
                    ((go8) n91Var.c).a(true, false);
                    vvaVar.setRightPadding(bm.M(48.0f));
                }
            }
            et3Var.setVisibility(r8);
            dib dibVar11 = this.L1;
            if (dibVar11 == null || !dibVar11.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            ev8Var.setVisibility(r8);
            jlbVar.setVisibility(r8);
            dib dibVar12 = this.L1;
            klbVar.setVisibility(((dibVar12 == null || dibVar12.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            dib dibVar13 = this.L1;
            layoutParams.bottomMargin = bm.M(((dibVar13 == null || dibVar13.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            iibVar.setVisibility(0);
            iibVar.clearFocus();
            dib dibVar14 = this.L1;
            klbVar.A(dibVar14 == null ? 86400 : dibVar14.I0, false);
            klbVar.setPeriodVisible(!lj7.s1(i4).N3() && ((dibVar = this.L1) == null || !dibVar.g));
            dib dibVar15 = this.L1;
            klbVar.setHasRoundVideo((dibVar15 == null || dibVar15.o0 == null) ? false : true);
            if (klbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                dib dibVar16 = this.L1;
                if (dibVar16 == null || !dibVar16.n) {
                    i3 = i4;
                    charSequence = "";
                    klbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = dibVar16.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = rlc.r(lj7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        dib dibVar17 = this.L1;
                        append = new SpannableStringBuilder(ab7.l6()).append((CharSequence) " ").append((CharSequence) r);
                        dibVar17.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = lj7.s1(i4).M0(Long.valueOf(-si3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        dib dibVar18 = this.L1;
                        append = new SpannableStringBuilder(ab7.l6()).append((CharSequence) " ").append(charSequence3);
                        dibVar18.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(hi6.M0(2131744295, null));
                        i3 = i4;
                        spannableString.setSpan(new u97((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    klbVar.v(append, str);
                }
            }
            dib dibVar19 = this.L1;
            boolean z4 = (dibVar19 != null && dibVar19.v() && this.L1.t()) ? false : true;
            boolean z5 = s2cVar2.k0;
            s2cVar2.k0 = z4;
            s2cVar2.j0.f(z4, true);
            s2cVar2.invalidate();
        } else {
            ilbVar = ilbVar2;
            i3 = i4;
            charSequence = "";
        }
        o61 o61Var = this.v1;
        s2c s2cVar3 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            vvaVar.setVisibility(0);
            s2cVar3.setVisibility(0);
            dib dibVar20 = this.L1;
            if (dibVar20 == null || !dibVar20.b0) {
                str2 = null;
            } else {
                str2 = null;
                vvaVar.l(hi6.M0(2131745997, null), false);
            }
            iibVar.setVisibility(0);
            o61Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            vvaVar.l(hi6.M0(2131745997, str2), z);
        }
        qkb qkbVar2 = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            dib dibVar21 = this.L1;
            boolean z6 = (dibVar21 == null || dibVar21.J0 == 0) ? false : true;
            boolean z7 = dibVar21 != null && dibVar21.g;
            String M02 = hi6.M0(z7 ? 2131751313 : z6 ? 2131743362 : 2131747896, null);
            boolean z8 = !z6;
            boolean z9 = z7;
            if (TextUtils.equals(M02, ev8Var.d) && z8 == ev8Var.e) {
                gb9Var = gb9Var2;
            } else {
                ev8Var.removeView(ev8Var.c);
                gb9Var = gb9Var2;
                Context context = ev8Var.getContext();
                ev8Var.d = M02;
                ev8Var.e = z8;
                dv8 dv8Var = new dv8(ev8Var, context, M02, z8);
                ev8Var.c = dv8Var;
                dv8Var.setContentDescription(M02);
                ev8Var.addView(ev8Var.c, h3f.c(-2.0f, -2));
                ev8Var.e();
            }
            s2cVar3.setVisibility(8);
            o61Var.setVisibility(8);
            if (!this.i2) {
                dib dibVar22 = this.L1;
                if (dibVar22 == null || !dibVar22.u) {
                    jlbVar.set(dibVar22);
                } else {
                    jlbVar.l(dibVar22);
                }
            }
            this.i2 = false;
            klbVar.f.getEditText().setOnPremiumMenuLockClickListener(lj7.s1(i3).m5() ? null : new dkb(this, (byte) 12));
            qkbVar2.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                qkbVar2.d(false, false);
                qkbVar2.c = arrayList;
                qkbVar2.d = arrayList2;
                qkbVar2.e = arrayList3;
                qkbVar2.x = new tub(Integer.toString(arrayList.size()), 20.0f, bm.q1("fonts/num.otf"));
                qkbVar2.L = new tub(hi6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                qkbVar2.b.h3.O(false);
                qkbVar2.setSelected(this.I1.indexOf(this.L1));
            }
            s2cVar2.setMaxCount((z6 || z9 || this.I1 != null || ((dibVar6 = this.L1) != null && (dibVar6.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                dib dibVar23 = this.L1;
                if (dibVar23 == null || !(dibVar23.c || dibVar23.g || this.v0)) {
                    klbVar.W = true;
                    charSequence2 = charSequence;
                    klbVar.f.setText(charSequence2);
                    dib dibVar24 = this.L1;
                    ev8Var.d(4, dibVar24 != null || ((!dibVar24.u || dibVar24.K) && !dibVar24.v()));
                    boolean z10 = o21.a;
                    ev8Var.d(3, false);
                    if (!this.O1 && !klbVar.o()) {
                        bgb O1 = lj7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((dibVar5 = this.L1) != null && (dibVar5.g || dibVar5.J0 != 0))) {
                            z3 = true;
                            ev8Var.setShareEnabled(z3);
                            dib dibVar25 = this.L1;
                            gb9Var.setImageResource((dibVar25 == null && dibVar25.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            boolean z11 = false;
                            jlbVar.setVisibility(0);
                            s2cVar2.setVisibility(0);
                            vvaVar.setVisibility(0);
                            vvaVar.setTranslationX(0.0f);
                            dibVar4 = this.L1;
                            if (dibVar4 != null) {
                                if (dibVar4.J0 != 0) {
                                    vvaVar.l(charSequence2, false);
                                } else if (dibVar4.g) {
                                    s06Var = null;
                                    vvaVar.l(hi6.M0(2131745996, null), false);
                                    s2cVar = s2cVar3;
                                    qkbVar = qkbVar2;
                                } else if (dibVar4.u) {
                                    vvaVar.l(hi6.M0(2131745994, null), false);
                                } else {
                                    if (dibVar4.n) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i7 = i3;
                                        pd0 pd0Var = new pd0(32.0f, i7, vvaVar);
                                        vvaVar.setTranslationX(-bm.M(6.0f));
                                        SpannableString spannableString2 = new SpannableString("a");
                                        spannableString2.setSpan(pd0Var, 0, 1, 33);
                                        if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                            TLRPC.User X1 = lj7.s1(i7).X1(Long.valueOf(this.L1.q.user_id));
                                            pd0Var.e(X1);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) rlc.r(X1));
                                            s2cVar = s2cVar3;
                                            qkbVar = qkbVar2;
                                        } else {
                                            s2cVar = s2cVar3;
                                            qkbVar = qkbVar2;
                                            TLRPC.Chat M03 = lj7.s1(i7).M0(Long.valueOf(-si3.n(this.L1.q)));
                                            pd0Var.b(M03);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                        }
                                        vvaVar.l(spannableStringBuilder, false);
                                        z2 = true;
                                        s06Var = null;
                                        if (i == z2) {
                                            s06 s06Var2 = klbVar.V0;
                                            if (s06Var2 != null) {
                                                s06Var2.v();
                                                klbVar.V0 = s06Var;
                                            }
                                            this.l1.f(z2);
                                            qkb qkbVar3 = qkbVar;
                                            if (qkbVar3.N) {
                                                qkbVar3.d(false, z2);
                                            }
                                        }
                                        if (i2 == 2 && (dibVar2 = this.L1) != null) {
                                            j = dibVar2.e0;
                                            if (j < 0) {
                                                dibVar2.e0 = 0L;
                                                j = 0;
                                            }
                                            this.N1 = j;
                                            long duration = jlbVar.getDuration() >= 100 ? this.L1.h0 : jlbVar.getDuration();
                                            dibVar3 = this.L1;
                                            if (dibVar3.h0 <= 0) {
                                                dibVar3.h0 = duration;
                                            }
                                            file = dibVar3.Z0;
                                            if (file == null) {
                                                file = dibVar3.L;
                                            }
                                            String absolutePath = file.getAbsolutePath();
                                            dib dibVar26 = this.L1;
                                            this.u1.o(false, absolutePath, dibVar26.h0, dibVar26.P);
                                            dib dibVar27 = this.L1;
                                            float f = duration;
                                            long j2 = (long) (dibVar27.Z * f);
                                            long j3 = (long) (dibVar27.a0 * f);
                                            s2cVar.a1 = j2;
                                            s2cVar.b1 = j3;
                                            n2cVar = s2cVar.h;
                                            if (n2cVar != null) {
                                                n2cVar.a(true);
                                            }
                                            f9b f9bVar = new f9b(this, (byte) 3);
                                            s2cVar.setDelegate(new r89((Object) f9bVar, (byte) 15));
                                            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                            s2cVar.setVideoLeft(max);
                                            s2cVar.setVideoRight(0.04f + max);
                                            f9bVar.a(Boolean.TRUE, Float.valueOf(max));
                                        }
                                        ph8Var = this.D1;
                                        if (ph8Var != null) {
                                            ph8Var.setAllowTouch(false);
                                        }
                                        um5Var = this.n1;
                                        if (um5Var != null) {
                                            um5Var.f(true);
                                        }
                                        e41.e();
                                        if (klbVar != null) {
                                            xc1 xc1Var = klbVar.f;
                                            xc1Var.l();
                                            xc1Var.m(true);
                                            klbVar.e0 = true;
                                        }
                                        if (jlbVar != 0) {
                                            jlbVar.x(8, i2 != 1);
                                        }
                                        ykbVar = this.w1;
                                        if (ykbVar != null) {
                                            ykbVar.setCoverPreview(i2 != 1);
                                        }
                                        um5Var2 = this.o1;
                                        if (um5Var2 != null) {
                                            um5Var2.f(true);
                                        }
                                        ilbVar.setPreview(i2 != 1 && ilbVar.i());
                                    }
                                    z11 = false;
                                }
                                s2cVar = s2cVar3;
                                qkbVar = qkbVar2;
                                z2 = true;
                                s06Var = null;
                                if (i == z2) {
                                }
                                if (i2 == 2) {
                                    j = dibVar2.e0;
                                    if (j < 0) {
                                    }
                                    this.N1 = j;
                                    if (jlbVar.getDuration() >= 100) {
                                    }
                                    dibVar3 = this.L1;
                                    if (dibVar3.h0 <= 0) {
                                    }
                                    file = dibVar3.Z0;
                                    if (file == null) {
                                    }
                                    String absolutePath2 = file.getAbsolutePath();
                                    dib dibVar262 = this.L1;
                                    this.u1.o(false, absolutePath2, dibVar262.h0, dibVar262.P);
                                    dib dibVar272 = this.L1;
                                    float f2 = duration;
                                    long j22 = (long) (dibVar272.Z * f2);
                                    long j32 = (long) (dibVar272.a0 * f2);
                                    s2cVar.a1 = j22;
                                    s2cVar.b1 = j32;
                                    n2cVar = s2cVar.h;
                                    if (n2cVar != null) {
                                    }
                                    f9b f9bVar2 = new f9b(this, (byte) 3);
                                    s2cVar.setDelegate(new r89((Object) f9bVar2, (byte) 15));
                                    float max2 = (this.N1 / Math.max(1L, duration)) * 0.96f;
                                    s2cVar.setVideoLeft(max2);
                                    s2cVar.setVideoRight(0.04f + max2);
                                    f9bVar2.a(Boolean.TRUE, Float.valueOf(max2));
                                }
                                ph8Var = this.D1;
                                if (ph8Var != null) {
                                }
                                um5Var = this.n1;
                                if (um5Var != null) {
                                }
                                e41.e();
                                if (klbVar != null) {
                                }
                                if (jlbVar != 0) {
                                }
                                ykbVar = this.w1;
                                if (ykbVar != null) {
                                }
                                um5Var2 = this.o1;
                                if (um5Var2 != null) {
                                }
                                ilbVar.setPreview(i2 != 1 && ilbVar.i());
                            }
                            s2cVar = s2cVar3;
                            qkbVar = qkbVar2;
                            s06Var = null;
                            vvaVar.l(hi6.M0(2131745995, null), z11);
                        }
                    }
                    z3 = false;
                    ev8Var.setShareEnabled(z3);
                    dib dibVar252 = this.L1;
                    gb9Var.setImageResource((dibVar252 == null && dibVar252.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    boolean z112 = false;
                    jlbVar.setVisibility(0);
                    s2cVar2.setVisibility(0);
                    vvaVar.setVisibility(0);
                    vvaVar.setTranslationX(0.0f);
                    dibVar4 = this.L1;
                    if (dibVar4 != null) {
                    }
                    s2cVar = s2cVar3;
                    qkbVar = qkbVar2;
                    s06Var = null;
                    vvaVar.l(hi6.M0(2131745995, null), z112);
                } else {
                    if (dibVar23.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    dib dibVar28 = this.L1;
                    if (dibVar28.K && dibVar28.a1 != null && (textureView = jlbVar.getTextureView()) != null) {
                        textureView.setDelegate(new jkb(this, (byte) 2));
                    }
                    klbVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            dib dibVar242 = this.L1;
            ev8Var.d(4, dibVar242 != null || ((!dibVar242.u || dibVar242.K) && !dibVar242.v()));
            boolean z102 = o21.a;
            ev8Var.d(3, false);
            if (!this.O1) {
                bgb O12 = lj7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z3 = true;
                ev8Var.setShareEnabled(z3);
                dib dibVar2522 = this.L1;
                gb9Var.setImageResource((dibVar2522 == null && dibVar2522.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                boolean z1122 = false;
                jlbVar.setVisibility(0);
                s2cVar2.setVisibility(0);
                vvaVar.setVisibility(0);
                vvaVar.setTranslationX(0.0f);
                dibVar4 = this.L1;
                if (dibVar4 != null) {
                }
                s2cVar = s2cVar3;
                qkbVar = qkbVar2;
                s06Var = null;
                vvaVar.l(hi6.M0(2131745995, null), z1122);
            }
            z3 = false;
            ev8Var.setShareEnabled(z3);
            dib dibVar25222 = this.L1;
            gb9Var.setImageResource((dibVar25222 == null && dibVar25222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            boolean z11222 = false;
            jlbVar.setVisibility(0);
            s2cVar2.setVisibility(0);
            vvaVar.setVisibility(0);
            vvaVar.setTranslationX(0.0f);
            dibVar4 = this.L1;
            if (dibVar4 != null) {
            }
            s2cVar = s2cVar3;
            qkbVar = qkbVar2;
            s06Var = null;
            vvaVar.l(hi6.M0(2131745995, null), z11222);
        } else {
            s2cVar = s2cVar3;
            qkbVar = qkbVar2;
            s06Var = null;
        }
        z2 = true;
        if (i == z2) {
        }
        if (i2 == 2) {
        }
        ph8Var = this.D1;
        if (ph8Var != null) {
        }
        um5Var = this.n1;
        if (um5Var != null) {
        }
        e41.e();
        if (klbVar != null) {
        }
        if (jlbVar != 0) {
        }
        ykbVar = this.w1;
        if (ykbVar != null) {
        }
        um5Var2 = this.o1;
        if (um5Var2 != null) {
        }
        ilbVar.setPreview(i2 != 1 && ilbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            hlb hlbVar = this.i0;
            hlbVar.setAlpha(1.0f);
            hlbVar.setTranslationX(0.0f);
            hlbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        dkb dkbVar = this.y2;
        if (dkbVar != null) {
            dkbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        dib dibVar = this.L1;
        if (dibVar != null) {
            if (dibVar.n) {
                t();
                G();
                r();
            } else if (dibVar.u) {
                if (dibVar.K) {
                    this.Y0.t(dibVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        mj9 mj9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new dkb(this, (byte) 8);
            }
        }
        klb klbVar = this.d1;
        if (klbVar != null) {
            klbVar.f.v();
        }
        ve9 ve9Var = this.P0;
        if (ve9Var != null) {
            ve9Var.h();
        }
        byte b = 1;
        fv8 fv8Var = this.p1;
        if (fv8Var != null) {
            bgb O1 = lj7.s1(fv8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(dlc.h(O1.a).n);
            fv8Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            fv8Var.c.invalidate();
        }
        ykb ykbVar = this.w1;
        if (ykbVar != null && (mj9Var = ykbVar.p0.d) != null) {
            mj9Var.postRunnable(mj9Var.x);
        }
        jlb jlbVar = this.Y0;
        if (jlbVar != null) {
            jlbVar.x(0, false);
        }
        zt3 zt3Var = lj7.s1(this.c).O1().w;
        if (zt3Var.c || zt3Var.d) {
            return;
        }
        zt3Var.d = true;
        vt3 vt3Var = new vt3(zt3Var, b);
        zl7 a0 = zl7.a0(zt3Var.a);
        a0.a.b(new pg7((Object) a0, z, (Object) vt3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        ykb ykbVar;
        flb flbVar;
        glb glbVar;
        ykb ykbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (ykbVar2 = this.w1) != null) {
            ykbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (ykbVar = this.w1) != null) {
            ykbVar.E0.setLayerType(0, null);
        }
        ph8 ph8Var = this.D1;
        if (ph8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            ph8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            flb flbVar2 = this.s1;
            if (flbVar2 != null) {
                flbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (flbVar = this.s1) != null) {
            flbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            flb flbVar3 = this.s1;
            flbVar3.y = null;
            d63 d63Var = flbVar3.f;
            d63Var.M = null;
            d63Var.d = null;
            d63Var.K = false;
            flbVar3.d.setVisibility(8);
            flbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            glb glbVar2 = this.t1;
            if (glbVar2 != null) {
                glbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (glbVar = this.t1) == null) {
            return;
        }
        glbVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        glb glbVar3 = this.t1;
        glbVar3.b = null;
        d63 d63Var2 = glbVar3.h;
        d63Var2.M = null;
        d63Var2.d = null;
        d63Var2.K = false;
        glbVar3.e.setVisibility(8);
        glbVar3.setVisibility(8);
    }

    public final void R(olb olbVar) {
        uy n;
        tlb tlbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (lj7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (tlbVar = this.n) != null && tlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, tlbVar, layoutParams);
            windowManager.addView(tlbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = lj7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (olbVar != null) {
            this.G = olbVar;
            this.K = olbVar.a;
            rectF.set(olbVar.c);
            this.H = olbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        mlb mlbVar = this.r;
        mlbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        mlbVar.setTranslationX(0.0f);
        mlbVar.setTranslationY(0.0f);
        mlbVar.b(0.0f);
        mlbVar.setScaleX(1.0f);
        mlbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        e(1.0f, true, new dkb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(nlb nlbVar, dib dibVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (lj7.s1(i).x2()) {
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
        this.L1 = dibVar;
        this.P1 = dibVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (nlbVar != null) {
            this.G = nlbVar;
            this.K = nlbVar.a;
            rectF.set(nlbVar.c);
            this.H = nlbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        mlb mlbVar = this.r;
        mlbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        mlbVar.setTranslationX(0.0f);
        mlbVar.setTranslationY(0.0f);
        mlbVar.b(0.0f);
        mlbVar.setScaleX(1.0f);
        mlbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        dib dibVar2 = this.L1;
        if (dibVar2 != null) {
            this.d1.setText(dibVar2.C0);
        }
        K(new dkb(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        s06 s06Var;
        byte b = 1;
        jlb jlbVar = this.Y0;
        if (jlbVar != null) {
            jlbVar.x(4, true);
        }
        klb klbVar = this.d1;
        if (klbVar != null && (s06Var = klbVar.V0) != null) {
            s06Var.v();
            klbVar.V0 = null;
        }
        rt8 rt8Var = new rt8((e) new alb(this, (byte) 1), 14, false);
        rt8Var.setOnDismissListener(new nkb(this, b));
        rt8Var.show();
    }

    public final void U(nlb nlbVar, dib dibVar) {
        uy n;
        tlb tlbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (lj7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (tlbVar = this.n) != null && tlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, tlbVar, layoutParams);
            windowManager.addView(tlbVar, layoutParams);
            g0();
        }
        this.L1 = dibVar;
        akb.a(i, dibVar);
        dib dibVar2 = this.L1;
        int i2 = (dibVar2 == null || !dibVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = dibVar2 != null && dibVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = lj7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (nlbVar != null) {
            this.G = nlbVar;
            this.K = nlbVar.a;
            rectF.set(nlbVar.c);
            this.H = nlbVar.b;
            this.G.e();
        } else {
            this.K = false;
            float M = bm.M(100.0f);
            Point point = bm.q;
            rectF.set(0.0f, M, point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        mlb mlbVar = this.r;
        mlbVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        mlbVar.setTranslationX(0.0f);
        mlbVar.setTranslationY(0.0f);
        mlbVar.b(0.0f);
        mlbVar.setScaleX(1.0f);
        mlbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        dib dibVar3 = this.L1;
        if (dibVar3 != null) {
            this.d1.setText(dibVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new dkb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        oj9 oj9Var = this.x1;
        if (oj9Var != null) {
            oj9Var.bringToFront();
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
        rfc rfcVar = this.q1;
        if (rfcVar != null) {
            rfcVar.bringToFront();
        }
        ph8 ph8Var = this.D1;
        if (ph8Var != null) {
            ph8Var.bringToFront();
        }
        hh8 hh8Var = this.F1;
        if (hh8Var != null) {
            hh8Var.bringToFront();
        }
        jh8 jh8Var = this.G1;
        if (jh8Var != null) {
            jh8Var.bringToFront();
        }
        fv8 fv8Var = this.p1;
        if (fv8Var != null) {
            fv8Var.bringToFront();
        }
        kd1 kd1Var = this.r1;
        if (kd1Var != null) {
            kd1Var.bringToFront();
        }
    }

    public final void W(dib dibVar, boolean z) {
        dib dibVar2;
        boolean z2;
        if (dibVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? dibVar.O0 : dibVar.N0;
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
        toc textureView = this.Y0.getTextureView();
        if (dibVar.K && !dibVar.u && textureView != null) {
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
        File file2 = dibVar.Q0;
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
                bg4.g(e, true);
            }
        }
        File file3 = dibVar.P0;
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
                bg4.g(e2, true);
            }
        }
        ykb ykbVar = this.w1;
        if (ykbVar != null && ykbVar.s0 != null) {
            canvas.save();
            canvas.scale(f, f);
            ykb ykbVar2 = this.w1;
            ykbVar2.j0 = true;
            m58 m58Var = ykbVar2.s0;
            m58Var.a = true;
            m58Var.draw(canvas);
            ykb ykbVar3 = this.w1;
            ykbVar3.s0.a = false;
            ykbVar3.j0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = dib.w(this.c, "jpg");
        if (z) {
            dibVar2 = dibVar;
            z2 = z;
            Utilities.g.b(new ih7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) dibVar2, (byte) 22));
        } else {
            dibVar2 = dibVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                bg4.g(e3, true);
            }
        }
        if (!z2) {
            dibVar2.N0 = w;
        }
        dibVar2.b1 = createScaledBitmap;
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
        yjb yjbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (yjbVar != null) {
            yjbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        gy0 gy0Var = gy0.E;
        if (z) {
            et3 et3Var = this.f1;
            et3Var.getClass();
            et3Var.c(hi6.N0("VideoConvertFail"));
            gy0Var.a();
            dv8 dv8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            bm.D3(i, dv8Var, null);
            return;
        }
        klb klbVar = this.d1;
        if (klbVar != null && klbVar.o()) {
            gy0Var.a();
            jo joVar = klbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            bm.D3(i2, joVar, null);
            klbVar.e();
            return;
        }
        dib dibVar = this.L1;
        int i3 = this.c;
        byte b = 0;
        if ((dibVar == null || (!dibVar.g && dibVar.J0 == 0)) && (n = lj7.s1(i3).g0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = lj7.s1(i3).m5();
        s83 s83Var = this.a;
        boolean z2 = true;
        if (klbVar != null && !this.L1.D0) {
            CharSequence text = klbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((wwb[]) spannable.getSpans(0, text.length(), wwb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new m41(this.n, s83Var).Q(R.raw.voip_invite, 36, bm.Q2(hi6.M0(2131744138, null), cyb.Rc, 0, new okb(this, (byte) 1), s83Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    bm.D3(i4, klbVar, null);
                    return;
                }
            }
        }
        dib dibVar2 = this.L1;
        if (dibVar2.g || dibVar2.J0 != 0) {
            dibVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            dibVar2.v0 = lj7.s1(i3).j1(this.O);
        }
        jlb jlbVar = this.Y0;
        jlbVar.x(3, true);
        yjb yjbVar2 = new yjb(this.b, this.L1.I0, s83Var);
        yjbVar2.M0(this.L1.E0);
        yjbVar2.L0(this.L1.v0);
        yjbVar2.v1 = this.N;
        yjbVar2.K1 = new ekb(this, (byte) 15);
        yjbVar2.z0(!this.B0.i());
        ArrayList arrayList = this.J1;
        yjbVar2.I0(arrayList == null ? this.L1.r() : arrayList.size());
        yjbVar2.G0(false);
        CharSequence text2 = klbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (nic nicVar : (nic[]) ((Spanned) text2).getSpans(0, text2.length(), nic.class)) {
                if (nicVar != null) {
                    try {
                        TLRPC.User X1 = lj7.s1(i3).X1(Long.valueOf(Long.parseLong(nicVar.getURL())));
                        if (X1 != null && !rlc.D(X1) && rlc.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(rlc.p(X1));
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
                        TLObject c2 = lj7.s1(i3).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !rlc.D(user) && user.id != 777000 && !rlc.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject c22 = lj7.s1(i3).c2(charSequence2);
                r16 = z4;
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    r16 = z4;
                    if (!user2.bot) {
                        r16 = z4;
                        if (!rlc.D(user2)) {
                            r16 = z4;
                            if (user2.id != 777000) {
                                r16 = z4;
                                if (!rlc.B(user2)) {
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
        yjbVar2.I1 = arrayList2;
        yjbVar2.M1 = new ekb(this, (byte) 16);
        yjbVar2.N1 = new ekb(this, (byte) 17);
        yjbVar2.J1 = new jkb(this, (byte) 11);
        this.r0 = yjbVar2;
        dib dibVar3 = this.L1;
        if (dibVar3.K) {
            if (jlbVar != null && !dibVar3.f0 && this.g0 != 2) {
                dibVar3.e0 = jlbVar.getCurrentPosition();
                ekb ekbVar = new ekb(this, (byte) 18);
                oj9 oj9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = jlbVar;
                viewArr[r16] = oj9Var;
                viewArr[2] = view;
                jlbVar.g(ekbVar, viewArr);
            }
            yjb yjbVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            dkb dkbVar = new dkb(this, (byte) 27);
            if (bitmap != null) {
                yjbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            yjbVar3.R1 = bitmapDrawable;
            yjbVar3.S1 = dkbVar;
            rs1 rs1Var = yjbVar3.h1;
            if (rs1Var != null) {
                for (View view2 : rs1Var.getViewPages()) {
                    if (view2 instanceof sjb) {
                        sjb sjbVar = (sjb) view2;
                        sjbVar.h(false);
                        sjbVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new nkb(this, b));
        this.r0.show();
    }

    public final void Y(plb plbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (plbVar != null) {
            this.G = plbVar;
            this.K = plbVar.a;
            rectF.set(plbVar.c);
            this.H = plbVar.b;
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, rv7.w1);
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
                        int i = cyb.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, cyb.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder V2 = bm.V2(hi6.M0(2131746950, null));
                        de deVar = alertDialog$Builder.a;
                        deVar.U = V2;
                        alertDialog$Builder.j(hi6.M0(2131746942, null), new jkb(this, (byte) 5));
                        alertDialog$Builder.g(hi6.M0(2131751731, null), null);
                        deVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, rv7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new dkb(this, b));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = py4.a().c;
        pkb pkbVar = this.A2;
        if (!arrayList.contains(pkbVar)) {
            arrayList.add(pkbVar);
        }
        int i = this.c;
        rv7.f(i).a(this, rv7.D5);
        rv7.f(i).a(this, rv7.e3);
    }

    public final void b0(Runnable runnable) {
        zkb zkbVar = this.C0;
        if (zkbVar == null || zkbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new jza((Object) this, (Object) this.C0.getTextureView().getBitmap(), (Object) runnable, (byte) 27));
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
        mlb mlbVar = this.r;
        float f = mlbVar.a;
        float f2 = mlbVar.b;
        mlbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new nz1(this, f, f2, (byte) 8));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(f73.h);
        this.k2.addListener(new wkb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new xkb(this, (byte) 1)).setListener(new nx((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(f73.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        ut3 ut3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            hy4 hy4Var = this.N0;
            byte b = 0;
            if (hy4Var == null) {
                if (z) {
                    s(false);
                }
                hy4Var = this.N0;
                if (hy4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (hy4Var.V) {
                this.r2 = new fkb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            mza mzaVar = this.p2;
            if (mzaVar != null) {
                mzaVar.d();
                this.p2 = null;
            }
            hy4 hy4Var2 = this.N0;
            if (hy4Var2 == null) {
                if (z) {
                    s(false);
                }
                hy4Var2 = this.N0;
                if (hy4Var2 == null) {
                    return;
                }
            }
            hy4Var2.L = false;
            if (z && (ut3Var = this.O0) != null) {
                ut3Var.a(false);
            }
            mlb mlbVar = this.r;
            if (mlbVar != null) {
                mlbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            tlb tlbVar = this.n;
            float height = z ? 0.0f : (tlbVar.getHeight() - this.N0.h()) + (bm.n * 2.5f);
            tlbVar.getHeight();
            hy4 hy4Var3 = this.N0;
            hy4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                mza mzaVar2 = new mza(hy4Var3, mza.p, height);
                this.p2 = mzaVar2;
                mzaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new s32(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new kkb(this, b));
                this.o2.addListener(new wkb(this, b2));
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
            bg4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // nv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uy n;
        if (i == rv7.D5) {
            ve9 ve9Var = this.P0;
            if (ve9Var == null || this.W1) {
                return;
            }
            ve9Var.h();
            return;
        }
        if (i == rv7.e3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = lj7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
                    dib dibVar = this.L1;
                    if (dibVar == null || dibVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                bgb O1 = lj7.s1(i3).O1();
                int A = A();
                uy n2 = O1.n();
                if (n2 != null) {
                    if (n2.a(O1.a, A)) {
                        dib dibVar2 = this.L1;
                        if (dibVar2 != null) {
                            if (!dibVar2.g) {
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
        mlb mlbVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            mlbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        rv7.e().k(rv7.l1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new kkb(this, b));
        this.F.addListener(new lo4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(f73.h);
        } else if (f > 0.0f || mlbVar.a < bm.M(20.0f)) {
            this.F.setDuration(300L);
            this.F.setInterpolator(new ub4((byte) 1));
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
        v3c v3cVar = this.F0;
        v3cVar.clearAnimation();
        zkb zkbVar = this.C0;
        if ((zkbVar != null && zkbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(v3cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                v3cVar.setContentDescription(hi6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            v3cVar.setContentDescription(hi6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                v3cVar.setContentDescription(hi6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            v3cVar.setContentDescription(hi6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (v3cVar.n != i) {
            v3cVar.n = i;
            ValueAnimator valueAnimator = v3cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                v3cVar.r = null;
            }
            v3cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(v3cVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        qn2 qn2Var;
        if (z) {
            um5 um5Var = this.m1;
            if (um5Var != null) {
                um5Var.f(true);
            }
            um5 um5Var2 = this.n1;
            if (um5Var2 != null) {
                um5Var2.f(true);
            }
            um5 um5Var3 = this.l1;
            if (um5Var3 != null) {
                um5Var3.f(true);
            }
            um5 um5Var4 = this.X0;
            if (um5Var4 != null) {
                um5Var4.f(true);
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
        rkb rkbVar = this.R0;
        qm5 qm5Var = this.V0;
        qm5 qm5Var2 = this.U0;
        if (!z2) {
            qm5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            qm5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : bm.M(16.0f));
            qm5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            qm5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : bm.M(16.0f));
            rkbVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            rkbVar.setTranslationY((z || this.g0 != 0 || H()) ? bm.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qm5Var2, (Property<qm5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(qm5Var2, (Property<qm5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : bm.M(16.0f)), ObjectAnimator.ofFloat(qm5Var, (Property<qm5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(qm5Var, (Property<qm5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : bm.M(16.0f)), ObjectAnimator.ofFloat(rkbVar, (Property<rkb, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(rkbVar, (Property<rkb, Float>) property2, (z || this.g0 != 0 || H()) ? bm.M(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(f73.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        db9 db9Var = this.g1;
        if (db9Var == null) {
            db9 db9Var2 = new db9(R.raw.media_mute_unmute, bm.M(28.0f), bm.M(28.0f), true, null);
            this.g1 = db9Var2;
            db9Var2.G *= 1.5f;
            db9Var = db9Var2;
        }
        this.h1.setAnimation(db9Var);
        db9 db9Var3 = this.g1;
        if (!z2) {
            db9Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (db9Var3.b0 > 20) {
                db9Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
            return;
        }
        int i = db9Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        db9Var3.L(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        dib dibVar;
        Runnable runnable2;
        jlb jlbVar;
        rh8 rh8Var = this.C1;
        if (rh8Var == null || (dibVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        dibVar.j |= rh8Var.a();
        dib dibVar2 = this.L1;
        rh8 rh8Var2 = this.C1;
        File file = dibVar2.Z0;
        if (file != null) {
            file.delete();
            dibVar2.Z0 = null;
        }
        vu6 savedFilterState = rh8Var2.getSavedFilterState();
        dibVar2.a1 = savedFilterState;
        if (dibVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = rh8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = dibVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, dibVar2.k0 / 2.0f, dibVar2.l0 / 2.0f);
                    matrix.postRotate(-dibVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    dibVar2.n0.preScale(dibVar2.k0 / createBitmap.getWidth(), dibVar2.l0 / createBitmap.getHeight());
                    dibVar2.k0 = createBitmap.getWidth();
                    dibVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = dibVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        dibVar2.Z0.delete();
                    }
                    String k = dib.k(dibVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    dibVar2.Z0 = dib.w(dibVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(dibVar2.Z0));
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new ni7((Object) dibVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            dib dibVar3 = this.L1;
            if (dibVar3.K || (jlbVar = this.Y0) == null) {
                return;
            }
            jlbVar.set(dibVar3);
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
        hlb hlbVar = this.i0;
        if (hlbVar.getMeasuredWidth() <= 0 || hlbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, hlbVar.getMeasuredWidth() / 2.0f, hlbVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(hlbVar.getMeasuredWidth() / hlbVar.getMeasuredHeight(), hlbVar.getMeasuredHeight() / hlbVar.getMeasuredWidth(), hlbVar.getMeasuredWidth() / 2.0f, hlbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / hlbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / hlbVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(hlbVar.getMeasuredWidth() / this.L1.i0, hlbVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(uy uyVar, boolean z) {
        if (this.B2) {
            return;
        }
        blb blbVar = new blb(uyVar.b(), this.c, null, this.b, new alb(this, (byte) 0));
        blbVar.O1 = A();
        blbVar.setOnDismissListener(new tx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        blbVar.show();
    }

    public final void i() {
        ke8 ke8Var;
        if (this.K) {
            hlb hlbVar = this.i0;
            float left = hlbVar.getLeft();
            float top = hlbVar.getTop();
            float measuredWidth = hlbVar.getMeasuredWidth();
            float measuredHeight = hlbVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            mlb mlbVar = this.r;
            rectF.offset(mlbVar.getX(), mlbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            bm.Y1(f, rectF2, rectF, rectF3);
            hlbVar.setAlpha(this.J);
            hlbVar.setTranslationX((rectF3.left - hlbVar.getLeft()) - mlbVar.getX());
            hlbVar.setTranslationY((rectF3.top - hlbVar.getTop()) - mlbVar.getY());
            plb plbVar = this.G;
            if (plbVar != null && (ke8Var = plbVar.f) != null) {
                ke8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            hlbVar.setScaleX(rectF3.width() / hlbVar.getMeasuredWidth());
            hlbVar.setScaleY(rectF3.height() / hlbVar.getMeasuredHeight());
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
            brc brcVar = this.K0;
            if (z2) {
                brcVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(f73.h).withEndAction(new fkb(this, z, (byte) 2)).start();
                return;
            }
            brcVar.clearAnimation();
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
        dib dibVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (dibVar = this.L1) == null) {
            return;
        }
        dibVar.f();
        this.L1.j |= this.w1.l0();
        dib dibVar2 = this.L1;
        ArrayList arrayList = dibVar2.T0;
        if (arrayList == null) {
            dibVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        ykb ykbVar = this.w1;
        dib dibVar3 = this.L1;
        ykbVar.k0(dibVar3.T0, false, false, false, false, dibVar3);
        dib dibVar4 = this.L1;
        if (!dibVar4.K) {
            dibVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        dib dibVar5 = this.L1;
        boolean z = dibVar5.K;
        boolean D = dibVar5.D();
        this.L1.T0 = new ArrayList();
        ykb ykbVar2 = this.w1;
        dib dibVar6 = this.L1;
        Bitmap k0 = ykbVar2.k0(dibVar6.T0, true, false, false, !z, dibVar6);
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
        dib dibVar7 = this.L1;
        dibVar7.P0 = null;
        dibVar7.R0 = null;
        dibVar7.Q0 = null;
        int i = this.c;
        wf4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        dib dibVar8 = this.L1;
        dibVar7.P0 = wf4.L(rt5.W(k0, compressFormat, dibVar8.i0, dibVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        dib dibVar9 = this.L1;
        if (dibVar9.u) {
            File file4 = dibVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    bg4.g(e, true);
                }
                dibVar9 = this.L1;
                dibVar9.Y0 = null;
            }
            long j = dibVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = dibVar9.x0;
                if (drawable == null) {
                    drawable = jv8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = dib.w(i, "webp");
                    dib dibVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(dibVar10.i0, dibVar10.j0, Bitmap.Config.ARGB_8888);
                    dib.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            bg4.g(e2, true);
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
        dib dibVar11 = this.L1;
        if (dibVar11.u) {
            File file5 = dibVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    bg4.g(e3, true);
                }
                dibVar11 = this.L1;
                dibVar11.X0 = null;
            }
            if (dibVar11.u && dibVar11.K) {
                int i2 = dibVar11.k0;
                int i3 = dibVar11.l0;
                ka7 j0 = this.w1.j0();
                if (j0 != null) {
                    ea7 ea7Var = j0.t0;
                    if (ea7Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((ea7Var.getChildAt(0) instanceof yd2) && (photoImage = ((yd2) ea7Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                        this.L1.X0 = dib.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        bg4.g(e4, true);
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
            ykb ykbVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            dib dibVar12 = this.L1;
            int i8 = dibVar12.i0;
            Bitmap k02 = ykbVar3.k0(arrayList2, false, true, false, false, dibVar12);
            dib dibVar13 = this.L1;
            wf4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            dib dibVar14 = this.L1;
            dibVar13.R0 = wf4.L(rt5.W(k02, compressFormat2, dibVar14.i0, dibVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.w1.p0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            dib dibVar15 = this.L1;
            wf4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            dib dibVar16 = this.L1;
            dibVar15.Q0 = wf4.L(rt5.W(blurBitmap, compressFormat3, dibVar16.i0, dibVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        qed qedVar = this.W0;
        if (qedVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                bm.r(runnable);
            }
            dkb dkbVar = new dkb(this, (byte) 29);
            this.f2 = dkbVar;
            bm.g3(dkbVar, 2000L);
            return;
        }
        if (qedVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            qedVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                qedVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(qedVar, (Property<qed, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new haa((byte) 5, this, z));
            this.g2.start();
            if (z) {
                okb okbVar = new okb(this, (byte) 0);
                this.f2 = okbVar;
                bm.g3(okbVar, 2000L);
            }
        }
    }

    public final void k() {
        dib dibVar;
        if (this.w1 == null || (dibVar = this.L1) == null || !dibVar.u) {
            return;
        }
        File file = dibVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                bg4.g(e, true);
            }
            dibVar = this.L1;
            dibVar.W0 = null;
        }
        dibVar.W0 = dib.w(this.c, "webp");
        ykb ykbVar = this.w1;
        dib dibVar2 = this.L1;
        Bitmap k0 = ykbVar.k0(dibVar2.T0, false, false, true, this.P1 != 1, dibVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            bg4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                bg4.g(e3, true);
            }
            this.L1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        yjb yjbVar = this.r0;
        if (yjbVar != null) {
            yjbVar.dismiss();
            this.r0 = null;
        }
        yjb yjbVar2 = new yjb(this.b, 86400, this.a);
        yjbVar2.K0();
        yjbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? lj7.s1(this.c).j1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        yjbVar2.L0(inputPeer);
        yjbVar2.v1 = this.N;
        yjbVar2.K1 = new ekb(this, (byte) 19);
        yjbVar2.z0(false);
        yjbVar2.I0(1);
        yjbVar2.G0(false);
        yjbVar2.M1 = new ekb(this, (byte) 20);
        yjbVar2.J1 = new jkb(this, (byte) 12);
        this.r0 = yjbVar2;
        yjbVar2.show();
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
        flb flbVar;
        float f2;
        int i2;
        glb glbVar;
        int i3;
        float f3;
        dib dibVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        jh8 jh8Var;
        hh8 hh8Var;
        ImageView imageView2;
        int i6;
        dib dibVar2;
        ykb ykbVar;
        ykb ykbVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        klb klbVar = this.d1;
        if (i != -1 && klbVar != null && klbVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        vva vvaVar = this.q0;
        s2c s2cVar = this.a1;
        et3 et3Var = this.f1;
        mo4 mo4Var = this.o0;
        n91 n91Var = this.k1;
        gb9 gb9Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                mo4Var.setVisibility(0);
                klbVar.setVisibility(0);
                ykb ykbVar3 = this.w1;
                if (ykbVar3 != null) {
                    ykbVar3.w0(null);
                }
                et3Var.setVisibility(0);
                dib dibVar3 = this.L1;
                if (dibVar3 == null || !dibVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                vvaVar.setVisibility(0);
                if (this.P1 == 1) {
                    gb9Var.setVisibility(0);
                    n91Var.setVisibility(0);
                } else {
                    dib dibVar4 = this.L1;
                    if (dibVar4 != null && !TextUtils.isEmpty(dibVar4.y)) {
                        gb9Var.setVisibility(8);
                        n91Var.setVisibility(0);
                    }
                }
                s2cVar.setVisibility(0);
            }
            if (i == 0 && (ykbVar2 = this.w1) != null) {
                ykbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (ykbVar = this.w1) != null) {
                ykbVar.E0.setLayerType(2, null);
            }
            ykb ykbVar4 = this.w1;
            if (ykbVar4 != null) {
                ykbVar4.p1.b(i != 0);
            }
            klbVar.M.b(i != -1);
            e41.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            ph8 ph8Var = this.D1;
            if (ph8Var != null) {
                ph8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            tlb tlbVar = this.n;
            jlb jlbVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    flb flbVar2 = new flb(this, activity, jlbVar);
                    this.s1 = flbVar2;
                    tlbVar.addView(flbVar2.d);
                    tlbVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                dib dibVar5 = this.L1;
                if (dibVar5 != null) {
                    this.s1.setEntry(dibVar5);
                }
            } else if (i7 == 3) {
                jlbVar.a();
                flb flbVar3 = this.s1;
                if (flbVar3 != null) {
                    flbVar3.a.setCropEditorDrawing(flbVar3);
                    flbVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    glb glbVar2 = new glb(this, activity, jlbVar);
                    this.t1 = glbVar2;
                    tlbVar.addView(glbVar2.e);
                    tlbVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                jlbVar.a();
                glb glbVar3 = this.t1;
                if (glbVar3 != null) {
                    glbVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        rh8 rh8Var = this.C1;
        boolean z4 = rh8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            rh8 rh8Var2 = this.C1;
            this.w2 = rh8Var2;
            FrameLayout toolsView = rh8Var2 != null ? rh8Var2.getToolsView() : null;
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
            if (i7 == 1 && rh8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(rh8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, bm.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(mo4Var, (Property<mo4, Float>) property, f));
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
                    arrayList.add(ObjectAnimator.ofFloat(mo4Var, (Property<mo4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -bm.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, bm.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -bm.M(32.0f)));
                }
                flbVar = this.s1;
                if (flbVar == null) {
                    o63 o63Var = flbVar.h;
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
                        ofFloat.addUpdateListener(new kkb(this, (byte) 1));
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
                            ofFloat2.addUpdateListener(new kkb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                glbVar = this.t1;
                if (glbVar != null) {
                    o63 o63Var4 = glbVar.n;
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
                        ofFloat3.addUpdateListener(new kkb(this, (byte) 3));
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
                        ofFloat4.addUpdateListener(new kkb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(gb9Var, (Property<gb9, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((dibVar = this.L1) == null || TextUtils.isEmpty(dibVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(et3Var, (Property<et3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (dibVar2 = this.L1) != null && dibVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(vvaVar, (Property<vva, Float>) property13, fArr12));
                        hlb hlbVar = this.i0;
                        if (i == i4) {
                            hlbVar.setPivotY(hlbVar.getMeasuredHeight() * 0.2f);
                            i5 = bm.M(164.0f);
                        } else if (i == 0) {
                            hlbVar.setPivotY(hlbVar.getMeasuredHeight() * 0.6f);
                            i5 = bm.M(40.0f);
                        } else if (i == 2) {
                            hlbVar.setPivotY(f);
                            i5 = s2cVar.getContentHeight() + bm.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (hlbVar.getHeight() - ((int) hlbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(hlbVar, (Property<hlb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(hlbVar, (Property<hlb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(hlbVar, (Property<hlb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        jh8Var = this.G1;
                        if (jh8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(jh8Var, (Property<jh8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        hh8Var = this.F1;
                        if (hh8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(hh8Var, (Property<hh8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(klbVar, (Property<klb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        iib iibVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(iibVar, (Property<iib, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(iibVar, (Property<iib, Float>) property14, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + klbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - bm.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(gb9Var, (Property<gb9, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(et3Var, (Property<et3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new xkb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (s2cVar != null) {
                            dib dibVar6 = this.L1;
                            boolean z5 = (dibVar6 == null || !dibVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (s2cVar.k0 != z5 || !z2) {
                                s2cVar.k0 = z5;
                                if (!z2) {
                                    s2cVar.j0.f(z5, true);
                                }
                                s2cVar.invalidate();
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
                arrayList.add(ObjectAnimator.ofFloat(gb9Var, (Property<gb9, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((dibVar = this.L1) == null || TextUtils.isEmpty(dibVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(et3Var, (Property<et3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(vvaVar, (Property<vva, Float>) property13, fArr122));
                hlb hlbVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(hlbVar2, (Property<hlb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(hlbVar2, (Property<hlb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                jh8Var = this.G1;
                if (jh8Var != null) {
                }
                hh8Var = this.F1;
                if (hh8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(klbVar, (Property<klb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                iib iibVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(iibVar2, (Property<iib, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(iibVar2, (Property<iib, Float>) property142, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + klbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - bm.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(gb9Var, (Property<gb9, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(et3Var, (Property<et3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (s2cVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        flbVar = this.s1;
        if (flbVar == null) {
        }
        glbVar = this.t1;
        if (glbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(gb9Var, (Property<gb9, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((dibVar = this.L1) == null || TextUtils.isEmpty(dibVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(et3Var, (Property<et3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(vvaVar, (Property<vva, Float>) property132, fArr1222));
        hlb hlbVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(hlbVar22, (Property<hlb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(hlbVar22, (Property<hlb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        jh8Var = this.G1;
        if (jh8Var != null) {
        }
        hh8Var = this.F1;
        if (hh8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(klbVar, (Property<klb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        iib iibVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(iibVar22, (Property<iib, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(iibVar22, (Property<iib, Float>) property1422, (i != -1 || i == 2) ? f5 : bm.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + klbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - bm.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(gb9Var, (Property<gb9, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(et3Var, (Property<et3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (s2cVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        t86 t86Var = this.E;
        if (t86Var != null) {
            t86Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        zkb zkbVar;
        byte b = this.g0;
        qn2 qn2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !qn2Var.e && !H(), z);
        ilb ilbVar = this.B0;
        boolean i = ilbVar.i();
        rn2 rn2Var = this.H0;
        rn2Var.setSelected(i);
        c0(this.o0, qn2Var == null || !qn2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || qn2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (zkbVar = this.C0) == null || !zkbVar.a || qn2Var.e || ilbVar.i()) ? false : true, z);
        c0(rn2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || qn2Var.e) ? false : true, z);
        c0(this.I0, qn2Var.e, z);
        this.P0.e(z, ilbVar.i() ? ilbVar.getFilledProgress() : 0.0f);
        boolean z3 = qn2Var.e;
        um5 um5Var = this.o1;
        if (z3) {
            um5Var.w();
        } else {
            um5Var.f(true);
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
            this.u2 = lj7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = lj7.e1().getFloat("frontflash_warmth", 0.9f);
            oo4 oo4Var = this.s;
            oo4Var.o = f;
            oo4Var.n = oo4.f(f);
            oo4Var.g();
            oo4Var.p = lj7.e1().getFloat("frontflash_intensity", 1.0f);
            oo4Var.i();
        }
    }

    public final void n0() {
        v3c v3cVar = this.I0;
        v3cVar.setTranslationX(-0.0f);
        float alpha = (v3cVar.getAlpha() * bm.M(46.0f)) + 0.0f;
        w3c w3cVar = this.G0;
        w3cVar.setTranslationX(-alpha);
        float alpha2 = (w3cVar.getAlpha() * bm.M(46.0f)) + alpha;
        rn2 rn2Var = this.H0;
        rn2Var.setTranslationX(-alpha2);
        float alpha3 = (rn2Var.getAlpha() * bm.M(46.0f)) + alpha2;
        v3c v3cVar2 = this.F0;
        v3cVar2.setTranslationX(-alpha3);
        float alpha4 = (v3cVar2.getAlpha() * bm.M(46.0f)) + alpha3;
        mo4 mo4Var = this.o0;
        mo4Var.setTranslationX(0.0f);
        ex exVar = this.J0.a;
        exVar.setPadding((int) ((mo4Var.getAlpha() * bm.M(46.0f)) + 0.0f + bm.M(8.0f)), 0, (int) (alpha4 + bm.M(8.0f)), 0);
        exVar.invalidate();
    }

    public final void o() {
        zkb zkbVar = this.C0;
        if (zkbVar == null || zkbVar.getTextureView() == null) {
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
        db9 db9Var = this.i1;
        if (db9Var != null) {
            int[] iArr = db9Var.e;
            dib dibVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (dibVar == null || !dibVar.y0) ? 0 : iArr[0] - 1;
                db9Var.J(i2, false, true);
                this.i1.L(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (dibVar != null && dibVar.y0) {
                i = iArr[0];
            }
            db9Var.L(i);
            db9 db9Var2 = this.i1;
            if (db9Var2 != null) {
                db9Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            yjb yjbVar = this.r0;
            if (yjbVar != null) {
                yjbVar.dismiss();
                this.r0 = null;
            }
            dib dibVar = this.L1;
            long j = 0;
            byte b = 0;
            if (dibVar != null && !dibVar.h) {
                if ((this.w && dibVar.g) || dibVar.b != 0) {
                    dibVar.j = false;
                }
                dibVar.i(false);
            }
            this.L1 = null;
            umc umcVar = this.S;
            jlb jlbVar = this.Y0;
            if (umcVar == null || jlbVar == null) {
                if (jlbVar != null && !z) {
                    jlbVar.set(null);
                }
                e(0.0f, z, new dkb(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                py4.a().c(this.A2);
                int i = this.c;
                rv7.f(i).n(this, rv7.D5);
                rv7.f(i).n(this, rv7.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            tpc tpcVar = jlbVar.E;
            if (tpcVar != null) {
                tpcVar.f0();
                jlbVar.E.l0();
                jlbVar.E = null;
            }
            tpc tpcVar2 = jlbVar.y;
            if (tpcVar2 != null) {
                j = tpcVar2.S();
                jlbVar.y.f0();
                jlbVar.y.l0();
                jlbVar.y = null;
            }
            tpc tpcVar3 = jlbVar.e;
            if (tpcVar3 != null) {
                j = tpcVar3.S();
                jlbVar.e.f0();
                jlbVar.e.l0();
                jlbVar.e = null;
            }
            umcVar.a(Long.valueOf(j), new fkb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        dkb dkbVar = new dkb(this, (byte) 3);
        ykb ykbVar = this.w1;
        dib dibVar = this.L1;
        if (ykbVar == null || dibVar == null) {
            dkbVar.run();
            return;
        }
        dibVar.f();
        boolean l0 = ykbVar.l0();
        boolean z = ykbVar.p0.getPainting().E;
        Utilities.g.b(new afa(this, ykbVar, dibVar.i0, dibVar.j0, dibVar, z, l0, dkbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new zkb(this, activity, lj7.e1().getBoolean("stories_camera", false));
        ve9 ve9Var = this.P0;
        if (ve9Var != null) {
            ve9Var.h0 = 0.0f;
            ve9Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new jkb(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : bm.M(46.0f));
        this.B0.setCameraView(this.C0);
        if (lj7.e1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            lj7.e1().edit().putInt("storyhint2", lj7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!av3.g0(this.C0.getContext()) || !lj7.e1().getBoolean("dualcam", av3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && lj7.e1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        ud1 ud1Var = this.D0;
        if (ud1Var == null) {
            ud1Var = new ud1(activity, new ekb(this, (byte) 4));
            this.D0 = ud1Var;
        }
        ud1Var.a(this.C0);
        a3a a3aVar = this.E0;
        if (a3aVar != null) {
            ilb ilbVar = this.B0;
            Object blurRenderNode = ilbVar.getBlurRenderNode();
            a3aVar.G = ilbVar;
            a3aVar.H = blurRenderNode;
            a3aVar.invalidate();
        }
    }

    public final boolean q0() {
        zkb zkbVar;
        if ((!this.Q1 && !this.R1) || (zkbVar = this.C0) == null || !zkbVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        dib dibVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (dibVar = this.L1) == null) {
            return;
        }
        boolean z = dibVar.K;
        byte b = 1;
        jlb jlbVar = this.Y0;
        byte b2 = 0;
        if (z) {
            bitmap = null;
        } else {
            if (dibVar.Z0 == null) {
                q = jlbVar.getPhotoBitmap();
            } else {
                jkb jkbVar = new jkb(this, (byte) 4);
                Point point = bm.q;
                q = dib.q(jkbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            toc textureView = jlbVar.getTextureView();
            int orientation = jlbVar.getOrientation();
            dib dibVar2 = this.L1;
            rh8 rh8Var = new rh8(this.b, textureView, bitmap, null, orientation, dibVar2 != null ? dibVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = rh8Var;
            this.r.addView(rh8Var);
            ph8 ph8Var = this.D1;
            if (ph8Var != null) {
                ph8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            jlbVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            hh8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            hlb hlbVar = this.i0;
            if (blurControl != null) {
                hlbVar.addView(blurControl);
            }
            jh8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                hlbVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new lkb(this, b2));
            this.C1.getCancelTextView().setOnClickListener(new lkb(this, b));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(bm.M(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        hy4 hy4Var = this.N0;
        ilb ilbVar = this.B0;
        if (hy4Var != null) {
            boolean z2 = ilbVar != null && ilbVar.i();
            hy4 hy4Var2 = this.N0;
            if (z2 == hy4Var2.Q) {
                return;
            } else {
                hy4Var = hy4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (hy4Var != null) {
            v();
        }
        hy4 hy4Var3 = new hy4(this, this.c, this.b, this.a, this.n2, z, !z, ilbVar != null && ilbVar.i());
        this.N0 = hy4Var3;
        hy4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(ilbVar.i());
        this.N0.setMaxCount(Math.min(10, mn2.b() - ilbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new dkb(this, (byte) 16));
        byte b = 2;
        this.N0.setOnSelectListener(new zq2(this, z, b));
        this.N0.setOnSelectMultipleListener(new do6(this, b));
        mb6 mb6Var = this.m2;
        if (mb6Var != null) {
            js0 js0Var = this.N0.e;
            js0Var.B = mb6Var;
            js0Var.k0();
        }
        this.n.addView(this.N0, h3f.e(-1, -1, rv7.D1));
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
        dib dibVar;
        jlb jlbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        oj9 renderView;
        hlb hlbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        jlb jlbVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = jlbVar2.getPaintSize();
        dib dibVar2 = this.L1;
        Bitmap decodeFile = (dibVar2 == null || !(dibVar2.c || dibVar2.g || this.I1 != null) || (file2 = dibVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        dib dibVar3 = this.L1;
        boolean z6 = false;
        if (dibVar3 == null || (!(dibVar3.c || dibVar3.g || this.I1 != null) || (file = dibVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                hlb hlbVar2 = this.i0;
                int measuredWidth = hlbVar2.getMeasuredWidth();
                int measuredHeight = hlbVar2.getMeasuredHeight();
                dibVar = this.L1;
                if (dibVar != null || dibVar.M) {
                    jlbVar = jlbVar2;
                    z2 = false;
                } else {
                    jlbVar = jlbVar2;
                    z2 = true;
                }
                File file3 = dibVar != null ? null : dibVar.L;
                if (dibVar == null && dibVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (dibVar != null || dibVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = jlbVar.getOrientation();
                dib dibVar4 = this.L1;
                ArrayList arrayList = dibVar4 != null ? dibVar4.T0 : null;
                ku6 ku6Var = new ku6();
                v10 v10Var = this.t0;
                jlb jlbVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                ykb ykbVar = new ykb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, dibVar4, measuredWidth, measuredHeight, ku6Var, this.s0, this.a, v10Var, jlbVar3);
                this.w1 = ykbVar;
                dib dibVar5 = this.L1;
                ykbVar.setHasAudio(dibVar5 == null && dibVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    hlbVar = hlbVar2;
                    hlbVar.addView(this.x1);
                } else {
                    hlbVar = hlbVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    hlbVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    hlbVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    hlbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    hlbVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new dkb(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new dkb(this, (byte) 14));
                ykb ykbVar2 = this.w1;
                ykbVar2.s0.setVisibility(0);
                ykbVar2.p0.setVisibility(0);
                ykbVar2.q0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        hlb hlbVar22 = this.i0;
        int measuredWidth2 = hlbVar22.getMeasuredWidth();
        int measuredHeight2 = hlbVar22.getMeasuredHeight();
        dibVar = this.L1;
        if (dibVar != null) {
        }
        jlbVar = jlbVar2;
        z2 = false;
        if (dibVar != null) {
        }
        if (dibVar == null) {
        }
        z3 = false;
        if (dibVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = jlbVar.getOrientation();
        dib dibVar42 = this.L1;
        ArrayList arrayList2 = dibVar42 != null ? dibVar42.T0 : null;
        ku6 ku6Var2 = new ku6();
        v10 v10Var2 = this.t0;
        jlb jlbVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        ykb ykbVar3 = new ykb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, dibVar42, measuredWidth2, measuredHeight2, ku6Var2, this.s0, this.a, v10Var2, jlbVar32);
        this.w1 = ykbVar3;
        dib dibVar52 = this.L1;
        ykbVar3.setHasAudio(dibVar52 == null && dibVar52.y != null);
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
        this.w1.setOnDoneButtonClickedListener(new dkb(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new dkb(this, (byte) 14));
        ykb ykbVar22 = this.w1;
        ykbVar22.s0.setVisibility(0);
        ykbVar22.p0.setVisibility(0);
        ykbVar22.q0.setVisibility(0);
    }

    public final void u(boolean z) {
        ud1 ud1Var = this.D0;
        if (ud1Var != null) {
            ud1Var.f = null;
            Utilities.e.a((p79) ud1Var.h);
            this.D0 = null;
            ilb ilbVar = this.B0;
            if (ilbVar != null) {
                ilbVar.c.b(null);
            }
        }
        a3a a3aVar = this.E0;
        if (a3aVar != null) {
            a3aVar.G = null;
            a3aVar.H = null;
            a3aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new dkb(this, (byte) 9));
                return;
            }
            b0(new dkb(this, (byte) 10));
            this.C0.destroy(true, null);
            bm.E2(this.C0);
            ilb ilbVar2 = this.B0;
            if (ilbVar2 != null) {
                ilbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        hy4 hy4Var = this.N0;
        if (hy4Var == null) {
            return;
        }
        this.n.removeView(hy4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        mza mzaVar = this.p2;
        if (mzaVar != null) {
            mzaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        rh8 rh8Var = this.C1;
        if (rh8Var == null) {
            return;
        }
        rh8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        hlb hlbVar = this.i0;
        if (textureView != null) {
            hlbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        hh8 hh8Var = this.F1;
        if (hh8Var != null) {
            hlbVar.removeView(hh8Var);
            this.F1 = null;
        }
        jh8 jh8Var = this.G1;
        if (jh8Var != null) {
            hlbVar.removeView(jh8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        ykb ykbVar = this.w1;
        if (ykbVar != null) {
            ykbVar.s0.removeAllViews();
            ykb ykbVar2 = this.w1;
            td1 td1Var = ykbVar2.L1;
            if (td1Var != null) {
                td1Var.b.f();
                ud1 ud1Var = td1Var.c;
                if (ud1Var != null) {
                    ud1Var.e();
                    td1Var.c = null;
                }
            }
            ykbVar2.p0.h();
            ykbVar2.s0.setVisibility(8);
            ykbVar2.r0.setVisibility(8);
            ykbVar2.f0.postRunnable(new kn6((byte) 12));
            g58 g58Var = ykbVar2.P1;
            if (g58Var != null) {
                g58Var.dismiss();
            }
            fp2 fp2Var = ykbVar2.u1;
            if (fp2Var != null) {
                fp2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            oj9 oj9Var = this.x1;
            hlb hlbVar = this.i0;
            if (oj9Var != null) {
                hlbVar.removeView(oj9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                hlbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                hlbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                hlbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                hlbVar.removeView(view4);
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
