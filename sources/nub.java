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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nub implements m28 {
    public static nub K2;
    public String A0;
    public ar9 A1;
    public boolean A2;
    public TLRPC.InputPeer B0;
    public View B1;
    public vsb B2;
    public osb C0;
    public View C1;
    public e53 C2;
    public ip2 D0;
    public View D1;
    public final htb D2;
    public final bub E0;
    public View E1;
    public boolean E2;
    public stb F0;
    public so8 F1;
    public boolean F2;
    public ef1 G0;
    public final qo8 G1;
    public boolean G2;
    public final ze6 H;
    public final aba H0;
    public TextureView H1;
    public xtb H2;
    public ValueAnimator I;
    public final ewd I0;
    public io8 I1;
    public float I2;
    public iub J;
    public final fwd J0;
    public ko8 J1;
    public ValueAnimator J2;
    public float K;
    public final np2 K0;
    public File K1;
    public final RectF L;
    public final ewd L0;
    public ArrayList L1;
    public float M;
    public final mp2 M0;
    public ArrayList M1;
    public boolean N;
    public final nle N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public vqb O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public j35 Q0;
    public long Q1;
    public long R;
    public lx3 R0;
    public boolean R1;
    public boolean S;
    public final im9 S0;
    public int S1;
    public final pp T;
    public final y71 T0;
    public boolean T1;
    public Runnable U;
    public final jtb U0;
    public boolean U1;
    public bge V;
    public final dt4 V0;
    public boolean V1;
    public int W;
    public final dt4 W0;
    public boolean W1;
    public int X;
    public final hs5 X0;
    public float X1;
    public int Y;
    public final hs5 Y0;
    public int Y1;
    public boolean Z;
    public final l9f Z0;
    public boolean Z1;
    public final ta3 a;
    public boolean a0;
    public final ls5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final cub b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final bvd d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final ele e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final j29 f1;
    public boolean f2;
    public final RectF g0;
    public final dub g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final itb h1;
    public boolean h2;
    private final Path i0;
    public final vw3 i1;
    public Runnable i2;
    public byte j0;
    public qi9 j1;
    public AnimatorSet j2;
    public int k0;
    public final ti9 k1;
    public yob k2;
    public final aub l0;
    public qi9 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final mub n;
    public final LinearLayout n0;
    public final xa1 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final ls5 o1;
    public boolean o2;
    public final brb p0;
    public final ls5 p1;
    public uh6 p2;
    public final FrameLayout q0;
    public final ls5 q1;
    public v07 q2;
    public final fub r;
    public final dt4 r0;
    public final ls5 r1;
    public ValueAnimator r2;
    public final ft4 s;
    public final mja s0;
    public final k29 s1;
    public a8b s2;
    public final j4b t0;
    public final i8e t1;
    public Boolean t2;
    public qsb u0;
    public ue1 u1;
    public xsb u2;
    public final po0 v0;
    public ytb v1;
    public AnimatorSet v2;
    public boolean w;
    public final e30 w0;
    public ztb w1;
    public boolean w2;
    public long x;
    public final v69 x0;
    public final bvd x1;
    public int x2;
    public eub y;
    public boolean y0;
    public final y71 y1;
    public ArrayList y2;
    public long z0;
    public rtb z1;
    public jub z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [htb] */
    public nub(Activity activity, int i) {
        ta3 ta3Var = new ta3();
        this.a = ta3Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new pp((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new osb();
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
        mtb mtbVar = new mtb(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new q35() { // from class: htb
            @Override // q35
            public final void a(n35 n35Var, int[] iArr) {
                im9 im9Var = nub.this.S0;
                if (im9Var != null) {
                    im9Var.h();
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
        an.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        mub mubVar = new mub(this, activity);
        this.n = mubVar;
        byte b = 7;
        btb btbVar = new btb(this, b);
        WeakHashMap weakHashMap = dme.a;
        vle.i(mubVar, btbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        ft4 ft4Var = new ft4(activity, windowManager, this.n, layoutParams);
        this.s = ft4Var;
        ft4Var.a(new vtb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        mub mubVar2 = this.n;
        fub fubVar = new fub(this, activity);
        this.r = fubVar;
        mubVar2.addView(fubVar);
        fub fubVar2 = this.r;
        aub aubVar = new aub(this, activity);
        this.l0 = aubVar;
        fubVar2.addView(aubVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new po0(this.l0);
        this.w0 = new e30();
        fub fubVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        fubVar3.addView(frameLayout);
        fub fubVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        fubVar4.addView(frameLayout2);
        fub fubVar5 = this.r;
        brb brbVar = new brb((byte) 1, activity, this);
        this.p0 = brbVar;
        fubVar5.addView(brbVar);
        byte b2 = 8;
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        fub fubVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        fubVar6.addView(frameLayout3);
        p51.a(this.n, new d10((byte) 15));
        bub bubVar = new bub(this, activity, this.v0, this.r, ta3Var);
        this.E0 = bubVar;
        mub mubVar3 = this.n;
        Objects.requireNonNull(mubVar3);
        bubVar.setCancelGestures(new ubb((Object) mubVar3, (byte) 29));
        this.E0.setResetState(new vsb(this, (byte) 21));
        this.l0.addView(this.E0, hyg.e(-1, -1, q28.D1));
        this.E0.setOnClickListener(new dtb(this, (byte) 13));
        aub aubVar2 = this.l0;
        boolean z = this.N;
        aubVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        aub aubVar3 = this.l0;
        float M = an.M(12.0f);
        sk skVar = ume.a;
        aubVar3.setOutlineProvider(new sme(0, M));
        this.l0.setClipToOutline(true);
        vsb vsbVar = new vsb(this, (byte) 22);
        qo8 qo8Var = new qo8(activity);
        qo8Var.a = new TextPaint(1);
        qo8Var.b = new TextPaint(1);
        c93 c93Var = c93.h;
        qo8Var.s = new go(qo8Var, 0L, 350L, c93Var);
        qo8Var.M = new e28(qo8Var, (byte) 28);
        qo8Var.y = vsbVar;
        this.G1 = qo8Var;
        cub cubVar = new cub(this, activity, this.v0, this.w0);
        this.b1 = cubVar;
        cubVar.setCollageView(this.E0);
        cub cubVar2 = this.b1;
        cubVar2.w = new vsb(this, (byte) 23);
        cubVar2.setOnTapListener(new vsb(this, (byte) 24));
        this.b1.setVisibility(8);
        cub cubVar3 = this.b1;
        cubVar3.R = new vsb(this, (byte) 25);
        this.l0.addView(cubVar3, hyg.e(-1, -1, q28.D1));
        this.l0.addView(this.G1, hyg.e(-1, -1, q28.D1));
        mub mubVar4 = this.n;
        byte b3 = 13;
        dub dubVar = new dub(this, activity, mubVar4, mubVar4, this.r, ta3Var, this.v0);
        this.g1 = dubVar;
        dubVar.setAccount(i);
        this.g1.setUiBlurBitmap(new pfa((byte) 26));
        p51.a(this.p0, new i00(this, (byte) 24));
        this.g1.setOnHeightUpdate(new wsb(this, (byte) 14));
        this.g1.setOnPeriodUpdate(new wsb(this, (byte) 5));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new wsb(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new wsb(this, b));
        v69 v69Var = new v69(b3, activity, this);
        this.x0 = v69Var;
        this.r.addView(v69Var);
        bvd bvdVar = new bvd(activity, this.r, this.l0, ta3Var, this.v0);
        this.d1 = bvdVar;
        bvdVar.setOnTimelineClick(new vsb(this, (byte) 17));
        this.d1.setOnHeightChange(new vsb(this, (byte) 18));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, hyg.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d1.setTimeHintContainer(this.c1);
        ele eleVar = new ele(activity);
        this.e1 = eleVar;
        eleVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, hyg.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, hyg.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, hyg.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        bvd bvdVar2 = new bvd(activity, this.r, this.l0, ta3Var, this.v0);
        this.x1 = bvdVar2;
        bvdVar2.b1 = true;
        bvdVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, hyg.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        itb itbVar = new itb(this, activity, ta3Var, this.v0);
        this.h1 = itbVar;
        itbVar.setVisibility(8);
        this.p0.addView(this.h1, hyg.e(-1, -2, 85));
        dt4 dt4Var = new dt4(activity);
        this.r0 = dt4Var;
        dt4Var.setContentDescription(oo6.M0(2131754874, null));
        dt4 dt4Var2 = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        dt4Var2.setScaleType(scaleType);
        this.r0.setImageResource(R.drawable.msg_photo_back);
        dt4 dt4Var3 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        dt4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(fqd.d0(553648127, 1, -1));
        this.r0.setOnClickListener(new dtb(this, (byte) 2));
        this.m0.addView(this.r0, hyg.e(56, 56, 51));
        this.s.a(this.r0);
        mja mjaVar = new mja(activity, i);
        this.s0 = mjaVar;
        mjaVar.a(false, false);
        this.s0.setOnClickListener(new o59(this, activity, (byte) 29));
        this.m0.addView(this.s0, hyg.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        j4b j4bVar = new j4b(activity);
        this.t0 = j4bVar;
        j4bVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(an.o());
        this.t0.l(oo6.M0(2131745917, null), false);
        this.t0.getPaint().setShadowLayer(an.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(an.M(144.0f));
        this.m0.addView(this.t0, hyg.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, hyg.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        wsb wsbVar = new wsb(this, b2);
        mub mubVar5 = this.n;
        vw3 vw3Var = new vw3(activity);
        vw3Var.x = true;
        vw3Var.y = true;
        vw3Var.h = wsbVar;
        vw3Var.a = i;
        vw3Var.b = mubVar5;
        vw3Var.setScaleType(scaleType);
        vw3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        vw3Var.setBackground(fqd.d0(553648127, 1, -1));
        vw3Var.setVisibility(8);
        vw3Var.setAlpha(0.0f);
        vw3Var.setOnClickListener(new ok3(vw3Var, (byte) 6));
        vw3Var.f = new km2(an.M(18.0f), an.M(2.0f), -1);
        vw3Var.d();
        this.i1 = vw3Var;
        ls5 ls5Var = new ls5(activity, 1);
        ls5Var.p(1.0f, -71.0f);
        ls5Var.d = 2000L;
        ls5Var.b0 = false;
        ls5Var.L.r(true, false);
        this.o1 = ls5Var;
        ls5Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        this.m0.addView(this.o1, hyg.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ti9 ti9Var = new ti9(activity);
        this.k1 = ti9Var;
        ti9Var.setScaleType(scaleType);
        ti9 ti9Var2 = this.k1;
        vqb vqbVar = this.O1;
        ti9Var2.setImageResource((vqbVar == null || !vqbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(fqd.d0(553648127, 1, -1));
        this.k1.setOnClickListener(new dtb(this, (byte) 3));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        xa1 xa1Var = new xa1(activity);
        this.n1 = xa1Var;
        xa1Var.setBackground(fqd.d0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new dtb(this, (byte) 4));
        this.n0.addView(this.n1, hyg.r(46, 56, 53));
        this.n0.addView(this.k1, hyg.r(46, 56, 53));
        this.n0.addView(this.i1, hyg.e(46, 56, 53));
        ewd ewdVar = new ewd(activity);
        this.I0 = ewdVar;
        ewdVar.setBackground(fqd.d0(553648127, 1, -1));
        this.I0.setOnClickListener(new dtb(this, (byte) 5));
        this.I0.setOnLongClickListener(new yu(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, hyg.e(56, 56, 53));
        fwd fwdVar = new fwd(activity);
        this.J0 = fwdVar;
        fwdVar.setContentDescription(oo6.M0(2131754882, null));
        this.J0.setOnClickListener(new dtb(this, (byte) 6));
        boolean g0 = py3.g0(activity);
        this.J0.setVisibility(g0 ? 0 : 8);
        this.J0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, hyg.e(56, 56, 53));
        np2 np2Var = new np2(activity);
        this.K0 = np2Var;
        np2Var.setContentDescription(oo6.M0(2131754891, null));
        this.K0.setBackground(fqd.d0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (ip2) ip2.a().get(6);
        }
        this.K0.setOnClickListener(new dtb(this, (byte) 7));
        this.K0.a(new jp2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, hyg.e(56, 56, 53));
        ewd ewdVar2 = new ewd(activity);
        this.L0 = ewdVar2;
        ewdVar2.setContentDescription(oo6.M0(2131754890, null));
        this.L0.setBackground(fqd.d0(553648127, 1, -1));
        this.L0.a(new jp2(new ip2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        this.L0.setOnClickListener(new dtb(this, b2));
        this.s.a(this.L0);
        this.m0.addView(this.L0, hyg.e(56, 56, 53));
        mp2 mp2Var = new mp2(activity, this.s);
        this.M0 = mp2Var;
        mp2Var.a.B0(6);
        this.M0.setSelected((ip2) null);
        this.M0.setOnLayoutClick(new wsb(this, (byte) 9));
        this.m0.addView(this.M0, hyg.e(-1, 56, 53));
        ls5 ls5Var2 = new ls5(activity, 1);
        ls5Var2.p(1.0f, -20.0f);
        ls5Var2.d = 5000L;
        ls5Var2.j(true);
        ls5Var2.v(oo6.M0(2131744166, null));
        ls5Var2.u0 = new xab((byte) 4);
        this.p1 = ls5Var2;
        ls5Var2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        this.m0.addView(this.p1, hyg.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ls5 ls5Var3 = new ls5(activity, 2);
        ls5Var3.p(0.0f, 28.0f);
        ls5Var3.d = 5000L;
        ls5Var3.r(true);
        this.q1 = ls5Var3;
        this.m0.addView(ls5Var3, hyg.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ls5 ls5Var4 = new ls5(activity, 1);
        ls5Var4.p(1.0f, -20.0f);
        ls5Var4.d = 5000L;
        ls5Var4.v(oo6.M0(2131744154, null));
        this.r1 = ls5Var4;
        ls5Var4.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        this.m0.addView(this.r1, hyg.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        nle nleVar = new nle(activity);
        Paint paint = new Paint(1);
        nleVar.a = paint;
        Paint paint2 = new Paint(1);
        nleVar.b = paint2;
        nleVar.e = new go(nleVar, 0L, 250L, c93Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        hp hpVar = new hp(false, true, true);
        nleVar.c = hpVar;
        hpVar.n(0.3f, 250L, c93Var);
        hpVar.w(an.M(13.0f));
        hpVar.u(-1);
        hpVar.x(an.o());
        hpVar.setCallback(nleVar);
        hpVar.b = 1;
        nleVar.a(0L, false);
        this.N0 = nleVar;
        i0(false, false);
        this.m0.addView(this.N0, hyg.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        im9 im9Var = new im9(activity);
        this.S0 = im9Var;
        im9Var.setDelegate(mtbVar);
        im9 im9Var2 = this.S0;
        boolean z2 = this.S1 == 1;
        im9Var2.r0 = -1.0f;
        im9Var2.s0 = z2;
        im9Var2.invalidate();
        this.o0.addView(this.S0, hyg.e(-1, 100, 87));
        this.s.a(this.S0);
        this.S0.e(true, this.E0.i() ? this.E0.getFilledProgress() : 0.0f);
        y71 y71Var = new y71(ta3Var, activity, true);
        this.T0 = y71Var;
        y71Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(oo6.M0(2131748427, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, hyg.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new dtb(this, (byte) 9));
        ls5 ls5Var5 = new ls5(activity, 3);
        ls5Var5.r(true);
        ls5Var5.v(oo6.M0(2131744164, null));
        ls5Var5.h = an.M(320.0f);
        ls5Var5.d = 5000L;
        ls5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = ls5Var5;
        this.o0.addView(ls5Var5, hyg.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        l9f l9fVar = new l9f(activity);
        this.Z0 = l9fVar;
        l9fVar.Q = false;
        l9fVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, hyg.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new btb(this, (byte) 8));
        l9f l9fVar2 = this.Z0;
        this.X1 = 0.0f;
        l9fVar2.b(false, 0.0f);
        aba abaVar = new aba(activity, i, new vsb(this, (byte) 20));
        this.H0 = abaVar;
        abaVar.c = new wsb(this, (byte) 10);
        this.o0.addView(abaVar, hyg.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        jtb jtbVar = new jtb(this, activity);
        this.U0 = jtbVar;
        jtbVar.setOnSwitchModeListener(new wsb(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new wsb(this, (byte) 12));
        this.q0.addView(this.U0, hyg.e(-1, 48, 55));
        this.s.a(this.U0);
        dt4 dt4Var4 = new dt4(activity);
        this.V0 = dt4Var4;
        dt4Var4.setContentDescription(oo6.M0(2131754747, null));
        this.V0.setImageResource(R.drawable.stream_flip);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(fqd.d0(553648127, 1, -1));
        this.q0.addView(this.V0, hyg.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new dtb(this, (byte) 10));
        dt4 dt4Var5 = new dt4(activity);
        this.W0 = dt4Var5;
        dt4Var5.setContentDescription(oo6.M0(2131748429, null));
        this.W0.setImageResource(R.drawable.stream_settings);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(fqd.d0(553648127, 1, -1));
        this.q0.addView(this.W0, hyg.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new dtb(this, (byte) 11));
        hs5 hs5Var = new hs5(activity);
        this.X0 = hs5Var;
        this.q0.addView(hs5Var, hyg.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        hs5 hs5Var2 = new hs5(activity);
        this.Y0 = hs5Var2;
        hs5Var2.a.t(oo6.M0(2131744153, null), false, true);
        hs5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, hyg.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        y71 y71Var2 = new y71(ta3Var, activity, true);
        y71Var2.setRoundRadius(24);
        this.y1 = y71Var2;
        y71Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(oo6.M0(2131744139, null), false, true);
        this.y1.setOnClickListener(new dtb(this, (byte) 12));
        this.q0.addView(this.y1, hyg.d(-1, 48.0f, q28.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        j29 j29Var = new j29(activity);
        j29Var.b = new ArrayList();
        j29Var.e = true;
        j29Var.h = true;
        View view = new View(activity);
        j29Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        j29Var.addView(view, hyg.e(-1, -1, q28.D1));
        j29Var.a(0, R.drawable.media_draw, oo6.M0(2131754809, null));
        j29Var.a(2, R.drawable.msg_photo_sticker, oo6.M0(2131754751, null));
        j29Var.a(1, R.drawable.msg_photo_text2, oo6.M0(2131754802, null));
        j29Var.a(3, R.drawable.media_crop, oo6.M0(2131751622, null));
        j29Var.a(4, R.drawable.msg_photo_settings, oo6.M0(2131754806, null));
        String M0 = oo6.M0(2131745196, null);
        j29Var.d = M0;
        j29Var.e = true;
        i29 i29Var = new i29(j29Var, activity, M0, true);
        j29Var.c = i29Var;
        i29Var.setContentDescription(oo6.M0(2131745196, null));
        j29Var.addView(j29Var.c, hyg.c(-2.0f, -2));
        j29Var.e();
        this.f1 = j29Var;
        j29Var.setVisibility(8);
        this.f1.setOnClickListener(new wsb(this, (byte) 13));
        this.q0.addView(this.f1, hyg.e(-1, 52, 23));
        i8e i8eVar = new i8e(activity);
        this.t1 = i8eVar;
        i8eVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, hyg.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        k29 k29Var = new k29(activity, i, ta3Var);
        this.s1 = k29Var;
        this.l0.addView(k29Var, hyg.e(-1, -1, q28.D1));
        m0(false);
    }

    public static nub D(Activity activity, int i) {
        nub nubVar = K2;
        if (nubVar != null && (nubVar.b != activity || nubVar.c != i)) {
            nubVar.p(false);
            nubVar = null;
            K2 = null;
        }
        if (nubVar != null) {
            return nubVar;
        }
        nub nubVar2 = new nub(activity, i);
        K2 = nubVar2;
        return nubVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = w50.e(context, R.drawable.story_camera);
        int M = an.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new wtb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        nub nubVar = K2;
        if (nubVar != null) {
            nubVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        vqb vqbVar = this.O1;
        if (vqbVar != null) {
            return vqbVar.r();
        }
        return 1;
    }

    public final String B() {
        stb stbVar = this.F0;
        if (stbVar == null || stbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.F0.isFrontface() || this.F0.getCameraSession().hasFlashModes()) {
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.y2.get(this.x2);
    }

    public final lx3 C() {
        if (this.R0 == null) {
            lx3 lx3Var = new lx3(this.b);
            this.R0 = lx3Var;
            this.o0.addView(lx3Var, hyg.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        stb stbVar = this.F0;
        if (stbVar == null || stbVar.getCameraSession() == null) {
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
            qi9 qi9Var = new qi9(R.raw.sun_outline, an.M(28.0f), an.M(28.0f), true, null);
            this.l1 = qi9Var;
            qi9Var.h = true;
            vqb vqbVar = this.O1;
            if (vqbVar == null || !vqbVar.y0) {
                qi9Var.L(0);
                this.l1.I(0);
            } else {
                qi9Var.I(35);
                this.l1.L(36);
            }
            this.l1.d0 = true;
            int u0 = fqd.u0(fqd.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(fqd.d0(553648127, 1, -1));
            this.m1.setOnClickListener(new dtb(this, (byte) 14));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, hyg.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        rtb rtbVar = this.z1;
        if (rtbVar == null) {
            return;
        }
        this.z2 = null;
        rtbVar.getTopLayout().setAlpha(0.0f);
        this.z1.getTopLayout().setTranslationY(-an.M(16.0f));
        this.z1.getBottomLayout().setAlpha(0.0f);
        this.z1.getBottomLayout().setTranslationY(an.M(48.0f));
        this.z1.getWeightChooserView().setTranslationX(-an.M(32.0f));
        this.z1.setVisibility(8);
    }

    public final boolean H() {
        return !this.e2 && (this.E0.i() ? this.E0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        j35 j35Var;
        if (this.a0 || (j35Var = this.Q0) == null) {
            return false;
        }
        return j35Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) an.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + an.m)));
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
        vqb vqbVar;
        vqb vqbVar2;
        y71 y71Var;
        j4b j4bVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        vqb vqbVar3;
        vqb vqbVar4;
        vqb vqbVar5;
        vqb vqbVar6;
        stb stbVar;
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
        j29 j29Var = this.f1;
        if (j29Var != null) {
            j29Var.b(i == 1, z);
        }
        mp2 mp2Var = this.M0;
        i0(i == 0 && this.S1 == 1 && !mp2Var.e && !H(), z);
        if (i != 1) {
            this.e1.a(z);
        }
        c0(this.r0, !mp2Var.e, z);
        c0(this.I0, (this.e2 || i != 0 || mp2Var.e || this.c2 == null || H()) ? false : true, z);
        boolean z2 = this.e2;
        bub bubVar = this.E0;
        c0(this.J0, (z2 || i != 0 || (stbVar = this.F0) == null || !stbVar.a || mp2Var.e || bubVar.i()) ? false : true, true);
        c0(this.K0, (this.e2 || i != 0 || mp2Var.e) ? false : true, z);
        m0(z);
        vw3 vw3Var = this.i1;
        xa1 xa1Var = this.n1;
        ti9 ti9Var = this.k1;
        bvd bvdVar = this.x1;
        bvd bvdVar2 = this.d1;
        y71 y71Var2 = this.y1;
        j4b j4bVar2 = this.t0;
        dub dubVar = this.g1;
        hs5 hs5Var = this.Y0;
        hs5 hs5Var2 = this.X0;
        aba abaVar = this.H0;
        cub cubVar = this.b1;
        brb brbVar = this.p0;
        jtb jtbVar = this.U0;
        im9 im9Var = this.S0;
        if (!z) {
            stb stbVar2 = this.F0;
            if (stbVar2 != null) {
                stbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            cubVar.setAlpha(((i != 1 || bubVar.i()) && i != 2) ? 0.0f : 1.0f);
            bubVar.setAlpha((i == 0 || (i == 1 && bubVar.i())) ? 1.0f : 0.0f);
            im9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            im9Var.setTranslationY(i == 0 ? 0.0f : an.M(16.0f));
            abaVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            jtbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            jtbVar.setTranslationY((i != 0 || H()) ? an.M(16.0f) : 0.0f);
            hs5Var2.setAlpha((i == 0 && this.e2 && !H()) ? 1.0f : 0.0f);
            hs5Var.setAlpha((i == 0 && !this.e2 && H()) ? 0.6f : 0.0f);
            brbVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            brbVar.setTranslationY((i == 1 || i == 2) ? 0.0f : an.M(12.0f));
            dubVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            ti9Var.setAlpha((i == 1 && this.S1 == 1) ? 1.0f : 0.0f);
            xa1Var.setAlpha((i != 1 || (this.S1 != 1 && ((vqbVar2 = this.O1) == null || TextUtils.isEmpty(vqbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            vw3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.m1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (vqbVar = this.O1) != null && vqbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            bvdVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            bvdVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            j4bVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            y71Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.m2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        stb stbVar3 = this.F0;
        if (stbVar3 != null) {
            y71Var = y71Var2;
            j4bVar = j4bVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(stbVar3, (Property<stb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            y71Var = y71Var2;
            j4bVar = j4bVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || bubVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(cubVar, (Property<cub, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && bubVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(bubVar, (Property<bub, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(im9Var, (Property<im9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : an.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(im9Var, (Property<im9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(abaVar, (Property<aba, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(jtbVar, (Property<jtb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(jtbVar, (Property<jtb, Float>) property2, (i != 0 || H()) ? an.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(hs5Var2, (Property<hs5, Float>) property, (i == 0 && this.e2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(hs5Var, (Property<hs5, Float>) property, (i == 0 && !this.e2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(brbVar, (Property<brb, Float>) property, ((i == 1 && ((vqbVar6 = this.O1) == null || vqbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((vqbVar5 = this.O1) == null || vqbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = an.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(brbVar, (Property<brb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(dubVar, (Property<dub, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(j4bVar, (Property<j4b, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(y71Var, (Property<y71, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(bvdVar2, (Property<bvd, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(bvdVar, (Property<bvd, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(xa1Var, (Property<xa1, Float>) property, (i == 1 || (this.S1 != 1 && ((vqbVar4 = this.O1) == null || TextUtils.isEmpty(vqbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(vw3Var, (Property<vw3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.m1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (vqbVar3 = this.O1) != null && vqbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<l9f, Float>) property, 0.0f));
                this.m2.playTogether(arrayList);
                this.m2.addListener(new ntb(this, b, i));
                this.m2.setDuration(460L);
                this.m2.setInterpolator(c93.h);
                this.m2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(brbVar, (Property<brb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(dubVar, (Property<dub, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(j4bVar, (Property<j4b, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(y71Var, (Property<y71, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(bvdVar2, (Property<bvd, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(bvdVar, (Property<bvd, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(xa1Var, (Property<xa1, Float>) property, (i == 1 || (this.S1 != 1 && ((vqbVar4 = this.O1) == null || TextUtils.isEmpty(vqbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(vw3Var, (Property<vw3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.m1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<l9f, Float>) property, 0.0f));
        this.m2.playTogether(arrayList);
        this.m2.addListener(new ntb(this, b, i));
        this.m2.setDuration(460L);
        this.m2.setInterpolator(c93.h);
        this.m2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.W1 || this.O1 == null) {
            return;
        }
        yob yobVar = this.k2;
        if (yobVar != null) {
            an.r(yobVar);
        }
        this.l2 = true;
        this.W1 = true;
        this.k2 = new yob(this, runnable, (byte) 17);
        cub cubVar = this.b1;
        cubVar.setAlpha(0.0f);
        cubVar.setVisibility(0);
        cubVar.n(this.O1, this.k2, j);
        cubVar.q(this.O1, false);
        an.i3(this.k2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        vqb vqbVar;
        vqb vqbVar2;
        vqb vqbVar3;
        rtb rtbVar;
        vqb vqbVar4;
        rtb rtbVar2;
        rtb rtbVar3;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            dub dubVar = this.g1;
            if (dubVar != null && dubVar.R1) {
                dubVar.Q1 = false;
                dubVar.z(false, false);
                return false;
            }
            if (this.U1) {
                im9 im9Var = this.S0;
                if (im9Var.v0) {
                    im9Var.v0 = false;
                    im9Var.z0 = SystemClock.elapsedRealtime();
                    im9Var.y0 = true;
                    ((mtb) im9Var.a).e(false);
                    im9Var.N.c(false);
                    im9Var.O.c(false);
                    im9Var.P.c(false);
                    im9Var.invalidate();
                    return false;
                }
            } else if (!this.T1 && !dubVar.p()) {
                itb itbVar = this.h1;
                if (itbVar.Q) {
                    itbVar.d(false, true);
                    return false;
                }
                j35 j35Var = this.Q0;
                if (j35Var != null) {
                    t7 t7Var = j35Var.K;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.q2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (j35Var.w.c()) {
                        an.x1(searchField);
                        return false;
                    }
                    j35Var.y.G(t7Var.T(true));
                    return false;
                }
                if (this.k0 != 0 || (rtbVar3 = this.z1) == null || !rtbVar3.r0()) {
                    if (this.k0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.j0;
                    bub bubVar = this.E0;
                    if (b == 0) {
                        ArrayList arrayList = bubVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((rp2) obj).n != null) {
                                bubVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.j0 == 1 && (((vqbVar2 = this.O1) == null || (!vqbVar2.n && !vqbVar2.u)) && !this.y0)) {
                        if (vqbVar2 != null && vqbVar2.g && ((rtbVar2 = this.z1) == null || !rtbVar2.l0())) {
                            vqb vqbVar5 = this.O1;
                            if (!vqbVar5.j) {
                            }
                        }
                        rtb rtbVar4 = this.z1;
                        if (rtbVar4 == null || !rtbVar4.r0()) {
                            if (this.z0 == 0 && (((this.P1 && !bubVar.i() && (((rtbVar = this.z1) == null || !rtbVar.l0()) && ((vqbVar4 = this.O1) == null || vqbVar4.Z0 == null))) || !this.f1.h) && (((vqbVar3 = this.O1) == null || !vqbVar3.g || (!vqbVar3.n && !vqbVar3.u)) && !this.y0 && (vqbVar3 == null || !vqbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.z0 != 0) {
                                p(true);
                                return false;
                            }
                            ta3 ta3Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ta3Var, this.b);
                            String M0 = oo6.M0(2131751328, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            dfVar.X = oo6.M0(2131746843, null);
                            vqb vqbVar6 = this.O1;
                            if (vqbVar6 != null && !vqbVar6.g && !vqbVar6.o) {
                                alertDialog$Builder.h(oo6.M0(vqbVar6.c ? 2131744103 : 2131743935, null), new btb(this, (byte) 9));
                            }
                            vqb vqbVar7 = this.O1;
                            alertDialog$Builder.j(oo6.M0((vqbVar7 == null || !vqbVar7.c || vqbVar7.g) ? 2131751329 : 2131744136, null), new btb(this, (byte) 10));
                            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                            dfVar.show();
                            View d = dfVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = fqd.k7;
                                hrd.X((TextView) d, i2, ta3Var);
                                f3a W = fqd.W(fr2.p(fqd.u0(i2, ta3Var), 51), 6, 6);
                                drd g = hrd.g(i2, 51);
                                d.setBackground(W);
                                hrd.j(d, W, null, g, ta3Var);
                            }
                        }
                    }
                    if (this.j0 != 2 || (vqbVar = this.O1) == null || vqbVar.b0) {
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
        im9 im9Var = this.S0;
        if (i == 0) {
            u(false);
            im9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        dub dubVar = this.g1;
        brb brbVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            brbVar.setVisibility(i2 == 1 ? 0 : 8);
            dubVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        ele eleVar = this.e1;
        cub cubVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            brbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.k1.setVisibility(8);
            this.n1.setVisibility(8);
            this.i1.setVisibility(8);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            cubVar.setVisibility(i2 == 2 ? 0 : 8);
            this.d1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.t0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            i8e i8eVar = this.t1;
            i8eVar.setAlpha(0.0f);
            i8eVar.setVisibility(8);
            eleVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        qo8 qo8Var = this.G1;
        if (i2 == 1) {
            vqb vqbVar = this.O1;
            if (vqbVar == null || !vqbVar.n) {
                t();
                G();
            }
            if (qo8Var != null) {
                qo8Var.setAllowTouch(false);
            }
            cubVar.x(2, false);
            cubVar.x(3, false);
            cubVar.x(4, false);
            cubVar.x(5, false);
            cubVar.x(7, false);
            vqb vqbVar2 = this.O1;
            j = 0;
            eleVar.setVisibility((vqbVar2 == null || vqbVar2.h0 < 30000) ? 8 : 0);
            brbVar.setAlpha(1.0f);
            brbVar.setTranslationY(0.0f);
            vqb vqbVar3 = this.O1;
            dubVar.setVisibility((vqbVar3 == null || vqbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            lx3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            ag3 ag3Var = C.h;
            if (ag3Var != null) {
                an.r(ag3Var);
            }
            ag3 ag3Var2 = new ag3((Object) C, (byte) 20);
            C.h = ag3Var2;
            an.i3(ag3Var2, 3500L);
            im9Var.h();
        }
        this.Z1 = false;
        if (qo8Var != null) {
            qo8Var.setAllowTouch(i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1));
        }
        if (dubVar != null) {
            dubVar.h0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            c57.e0(i4).E(0);
            c57.e0(i4).Z0(false, true, false, 0);
            c57.e0(i4).Z0(false, true, false, 2);
            nob S1 = wp7.w1(i4).S1();
            if (S1.Q == j) {
                S1.R();
            }
            wp7.w1(i4).S1().T();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x054e  */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i, int i2) {
        bub bubVar;
        ?? r8;
        CharSequence charSequence;
        int i3;
        int i4;
        SpannableStringBuilder append;
        String str;
        vqb vqbVar;
        boolean z;
        String str2;
        n29 n29Var;
        w66 w66Var;
        boolean z2;
        vqb vqbVar2;
        ti9 ti9Var;
        CharSequence charSequence2;
        boolean z3;
        vqb vqbVar3;
        boolean z4;
        xz n;
        vqb vqbVar4;
        zhe textureView;
        vqb vqbVar5;
        bub bubVar2 = this.E0;
        if (i2 == 0) {
            a0(false);
            im9 im9Var = this.S0;
            im9Var.setVisibility(0);
            if (im9Var != null) {
                im9Var.g(false);
            }
            this.U0.setVisibility(0);
            l9f l9fVar = this.Z0;
            l9fVar.setVisibility(0);
            l9fVar.setAlpha(0.0f);
            this.N0.a(0L, true);
            vqb vqbVar6 = this.O1;
            if (vqbVar6 != null) {
                vqbVar6.i(false);
                this.O1 = null;
            }
            if (bubVar2 != null) {
                bubVar2.b();
                im9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new vsb(this, (byte) 11));
            lx3 lx3Var = this.R0;
            if (lx3Var != null) {
                lx3Var.setVisibility(8);
            }
            this.a1.f(true);
            ls5 ls5Var = this.p1;
            if (ls5Var != null) {
                ls5Var.f(true);
            }
        }
        bvd bvdVar = this.d1;
        brb brbVar = this.p0;
        ti9 ti9Var2 = this.k1;
        j29 j29Var = this.f1;
        cub cubVar = this.b1;
        dub dubVar = this.g1;
        j4b j4bVar = this.t0;
        int i5 = this.c;
        if (i2 == 1 || i == 1) {
            vqb vqbVar7 = i2 == 1 ? this.O1 : null;
            vw3 vw3Var = this.i1;
            vw3Var.setEntry(vqbVar7);
            int i6 = this.S1;
            bubVar = bubVar2;
            xa1 xa1Var = this.n1;
            if (i6 == 1) {
                ti9Var2.setVisibility(0);
                vqb vqbVar8 = this.O1;
                f0(vqbVar8 != null && vqbVar8.Y, false);
                xa1Var.setVisibility(0);
                cubVar.x(-9982, false);
                ((hv8) xa1Var.c).a(cubVar.j(), false);
                j4bVar.setRightPadding(an.M(144.0f));
                r8 = 0;
            } else {
                vqb vqbVar9 = this.O1;
                if (vqbVar9 == null || TextUtils.isEmpty(vqbVar9.y)) {
                    r8 = 0;
                    j4bVar.setRightPadding(an.M(48.0f));
                } else {
                    ti9Var2.setVisibility(8);
                    r8 = 0;
                    xa1Var.setVisibility(0);
                    ((hv8) xa1Var.c).a(true, false);
                    j4bVar.setRightPadding(an.M(48.0f));
                }
            }
            vw3Var.setVisibility(r8);
            vqb vqbVar10 = this.O1;
            if (vqbVar10 == null || !vqbVar10.u) {
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            j29Var.setVisibility(r8);
            cubVar.setVisibility(r8);
            vqb vqbVar11 = this.O1;
            dubVar.setVisibility(((vqbVar11 == null || vqbVar11.J0 == 0) && this.z0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.c1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            vqb vqbVar12 = this.O1;
            layoutParams.bottomMargin = an.M(((vqbVar12 == null || vqbVar12.J0 == 0) && this.z0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            brbVar.setVisibility(0);
            brbVar.clearFocus();
            vqb vqbVar13 = this.O1;
            dubVar.A(vqbVar13 == null ? 86400 : vqbVar13.I0, false);
            dubVar.setPeriodVisible(!wp7.w1(i5).T3() && ((vqbVar = this.O1) == null || !vqbVar.g));
            vqb vqbVar14 = this.O1;
            dubVar.setHasRoundVideo((vqbVar14 == null || vqbVar14.o0 == null) ? false : true);
            if (dubVar == null) {
                charSequence = "";
                i3 = i5;
            } else {
                vqb vqbVar15 = this.O1;
                if (vqbVar15 == null || !vqbVar15.n) {
                    charSequence = "";
                    i3 = i5;
                    dubVar.v(null, null);
                } else {
                    TLRPC.Peer peer = vqbVar15.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        String r = nee.r(wp7.w1(i5).b2(Long.valueOf(peer.user_id)));
                        vqb vqbVar16 = this.O1;
                        charSequence = "";
                        append = new SpannableStringBuilder(hh7.v6()).append((CharSequence) " ").append((CharSequence) r);
                        vqbVar16.p = append;
                        i4 = i5;
                    } else {
                        charSequence = "";
                        i4 = i5;
                        TLRPC.Chat O0 = wp7.w1(i5).O0(Long.valueOf(-cm3.n(peer)));
                        CharSequence charSequence3 = O0 == null ? charSequence : O0.title;
                        vqb vqbVar17 = this.O1;
                        append = new SpannableStringBuilder(hh7.v6()).append((CharSequence) " ").append(charSequence3);
                        vqbVar17.p = append;
                    }
                    String str3 = this.O1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(oo6.M0(2131744188, null));
                        i3 = i4;
                        spannableString.setSpan(new xz4((byte) 5), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    dubVar.v(append, str);
                }
            }
            vqb vqbVar18 = this.O1;
            boolean z5 = (vqbVar18 != null && vqbVar18.v() && this.O1.t()) ? false : true;
            boolean z6 = bvdVar.n0;
            bvdVar.n0 = z5;
            bvdVar.m0.g(z5, true);
            bvdVar.invalidate();
        } else {
            bubVar = bubVar2;
            charSequence = "";
            i3 = i5;
        }
        y71 y71Var = this.y1;
        bvd bvdVar2 = this.x1;
        int i7 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            j4bVar.setVisibility(0);
            bvdVar2.setVisibility(0);
            vqb vqbVar19 = this.O1;
            if (vqbVar19 == null || !vqbVar19.b0) {
                str2 = null;
            } else {
                str2 = null;
                j4bVar.l(oo6.M0(2131745919, null), false);
            }
            brbVar.setVisibility(0);
            y71Var.setVisibility(0);
            i7 = 2;
        } else {
            str2 = null;
            z = false;
        }
        if (i2 == i7) {
            j4bVar.l(oo6.M0(2131745919, str2), z);
        }
        itb itbVar = this.h1;
        if (i2 == 1) {
            this.R1 = z;
            vqb vqbVar20 = this.O1;
            boolean z7 = (vqbVar20 == null || vqbVar20.J0 == 0) ? false : true;
            boolean z8 = vqbVar20 != null && vqbVar20.g;
            String M0 = oo6.M0(z8 ? 2131751277 : z7 ? 2131743253 : 2131747819, null);
            boolean z9 = !z7;
            boolean z10 = z8;
            if (TextUtils.equals(M0, j29Var.d) && z9 == j29Var.e) {
                ti9Var = ti9Var2;
            } else {
                j29Var.removeView(j29Var.c);
                ti9Var = ti9Var2;
                Context context = j29Var.getContext();
                j29Var.d = M0;
                j29Var.e = z9;
                i29 i29Var = new i29(j29Var, context, M0, z9);
                j29Var.c = i29Var;
                i29Var.setContentDescription(M0);
                j29Var.addView(j29Var.c, hyg.c(-2.0f, -2));
                j29Var.e();
            }
            bvdVar2.setVisibility(8);
            y71Var.setVisibility(8);
            if (!this.l2) {
                vqb vqbVar21 = this.O1;
                if (vqbVar21 == null || !vqbVar21.u) {
                    cubVar.set(vqbVar21);
                } else {
                    cubVar.l(vqbVar21);
                }
            }
            this.l2 = false;
            dubVar.f.getEditText().setOnPremiumMenuLockClickListener(wp7.w1(i3).s5() ? null : new vsb(this, (byte) 12));
            itbVar.setVisibility(this.L1 == null ? 8 : 0);
            ArrayList arrayList = this.L1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.N1;
                ArrayList arrayList3 = this.M1;
                itbVar.d(false, false);
                itbVar.c = arrayList;
                itbVar.d = arrayList2;
                itbVar.e = arrayList3;
                itbVar.x = new vmd(Integer.toString(arrayList.size()), 20.0f, an.r1("fonts/num.otf"));
                itbVar.O = new vmd(oo6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                itbVar.b.j3.O(false);
                itbVar.setSelected(this.L1.indexOf(this.O1));
            }
            bvdVar.setMaxCount((z7 || z10 || this.L1 != null || ((vqbVar5 = this.O1) != null && (vqbVar5.v() || !this.O1.K))) ? 1 : 3);
            if (i != 2) {
                vqb vqbVar22 = this.O1;
                if (vqbVar22 == null || !(vqbVar22.c || vqbVar22.g || this.y0)) {
                    dubVar.c0 = true;
                    charSequence2 = charSequence;
                    dubVar.f.setText(charSequence2);
                    vqb vqbVar23 = this.O1;
                    j29Var.d(4, vqbVar23 != null || ((!vqbVar23.u || vqbVar23.K) && !vqbVar23.v()));
                    boolean z11 = z31.a;
                    j29Var.d(3, false);
                    if (!this.R1 && !dubVar.o()) {
                        nob S1 = wp7.w1(i3).S1();
                        int A = A();
                        n = S1.n();
                        if (n != null || !n.a(S1.a, A) || ((vqbVar4 = this.O1) != null && (vqbVar4.g || vqbVar4.J0 != 0))) {
                            z3 = true;
                            j29Var.setShareEnabled(z3);
                            vqb vqbVar24 = this.O1;
                            ti9Var.setImageResource((vqbVar24 == null && vqbVar24.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            cubVar.setVisibility(0);
                            bvdVar.setVisibility(0);
                            j4bVar.setVisibility(0);
                            j4bVar.setTranslationX(0.0f);
                            vqbVar3 = this.O1;
                            if (vqbVar3 == null) {
                                if (vqbVar3.J0 != 0) {
                                    j4bVar.l(charSequence2, false);
                                } else if (vqbVar3.g) {
                                    j4bVar.l(oo6.M0(2131745918, null), false);
                                    w66Var = null;
                                    n29Var = cubVar;
                                    z2 = true;
                                } else if (vqbVar3.u) {
                                    j4bVar.l(oo6.M0(2131745916, null), false);
                                } else if (vqbVar3.n) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    int i8 = i3;
                                    ye0 ye0Var = new ye0(32.0f, i8, j4bVar);
                                    j4bVar.setTranslationX(-an.M(6.0f));
                                    SpannableString spannableString2 = new SpannableString("a");
                                    spannableString2.setSpan(ye0Var, 0, 1, 33);
                                    if (this.O1.q instanceof TLRPC.TL_peerUser) {
                                        TLRPC.User b2 = wp7.w1(i8).b2(Long.valueOf(this.O1.q.user_id));
                                        ye0Var.e(b2);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append((CharSequence) nee.r(b2));
                                        n29Var = cubVar;
                                    } else {
                                        n29Var = cubVar;
                                        TLRPC.Chat O02 = wp7.w1(i8).O0(Long.valueOf(-cm3.n(this.O1.q)));
                                        ye0Var.b(O02);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append(O02 != null ? O02.title : charSequence2);
                                    }
                                    j4bVar.l(spannableStringBuilder, false);
                                    w66Var = null;
                                    z2 = true;
                                } else {
                                    z4 = false;
                                }
                                n29Var = cubVar;
                                w66Var = null;
                                z2 = true;
                            } else {
                                z4 = false;
                            }
                            n29Var = cubVar;
                            w66Var = null;
                            j4bVar.l(oo6.M0(2131745917, null), z4);
                            z2 = true;
                        }
                    }
                    z3 = false;
                    j29Var.setShareEnabled(z3);
                    vqb vqbVar242 = this.O1;
                    ti9Var.setImageResource((vqbVar242 == null && vqbVar242.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    cubVar.setVisibility(0);
                    bvdVar.setVisibility(0);
                    j4bVar.setVisibility(0);
                    j4bVar.setTranslationX(0.0f);
                    vqbVar3 = this.O1;
                    if (vqbVar3 == null) {
                    }
                    n29Var = cubVar;
                    w66Var = null;
                    j4bVar.l(oo6.M0(2131745917, null), z4);
                    z2 = true;
                } else {
                    if (vqbVar22.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    vqb vqbVar25 = this.O1;
                    if (vqbVar25.K && vqbVar25.a1 != null && (textureView = cubVar.getTextureView()) != null) {
                        textureView.setDelegate(new btb(this, (byte) 2));
                    }
                    dubVar.setText(this.O1.C0);
                }
            }
            charSequence2 = charSequence;
            vqb vqbVar232 = this.O1;
            j29Var.d(4, vqbVar232 != null || ((!vqbVar232.u || vqbVar232.K) && !vqbVar232.v()));
            boolean z112 = z31.a;
            j29Var.d(3, false);
            if (!this.R1) {
                nob S12 = wp7.w1(i3).S1();
                int A2 = A();
                n = S12.n();
                if (n != null) {
                }
                z3 = true;
                j29Var.setShareEnabled(z3);
                vqb vqbVar2422 = this.O1;
                ti9Var.setImageResource((vqbVar2422 == null && vqbVar2422.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                cubVar.setVisibility(0);
                bvdVar.setVisibility(0);
                j4bVar.setVisibility(0);
                j4bVar.setTranslationX(0.0f);
                vqbVar3 = this.O1;
                if (vqbVar3 == null) {
                }
                n29Var = cubVar;
                w66Var = null;
                j4bVar.l(oo6.M0(2131745917, null), z4);
                z2 = true;
            }
            z3 = false;
            j29Var.setShareEnabled(z3);
            vqb vqbVar24222 = this.O1;
            ti9Var.setImageResource((vqbVar24222 == null && vqbVar24222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            cubVar.setVisibility(0);
            bvdVar.setVisibility(0);
            j4bVar.setVisibility(0);
            j4bVar.setTranslationX(0.0f);
            vqbVar3 = this.O1;
            if (vqbVar3 == null) {
            }
            n29Var = cubVar;
            w66Var = null;
            j4bVar.l(oo6.M0(2131745917, null), z4);
            z2 = true;
        } else {
            n29Var = cubVar;
            w66Var = null;
            z2 = true;
        }
        if (i == z2) {
            w66 w66Var2 = dubVar.Y0;
            if (w66Var2 != null) {
                w66Var2.v();
                dubVar.Y0 = w66Var;
            }
            this.o1.f(z2);
            if (itbVar.Q) {
                itbVar.d(false, z2);
            }
        }
        if (i2 == 2 && (vqbVar2 = this.O1) != null) {
            long j = vqbVar2.e0;
            if (j < 0) {
                vqbVar2.e0 = 0L;
                j = 0;
            }
            this.Q1 = j;
            long duration = n29Var.getDuration() < 100 ? this.O1.h0 : n29Var.getDuration();
            vqb vqbVar26 = this.O1;
            if (vqbVar26.h0 <= 0) {
                vqbVar26.h0 = duration;
            }
            File file = vqbVar26.Z0;
            if (file == null) {
                file = vqbVar26.L;
            }
            String absolutePath = file.getAbsolutePath();
            vqb vqbVar27 = this.O1;
            this.x1.u(false, absolutePath, vqbVar27.h0, vqbVar27.P);
            vqb vqbVar28 = this.O1;
            float f = duration;
            long j2 = (long) (vqbVar28.Z * f);
            long j3 = (long) (vqbVar28.a0 * f);
            bvdVar2.d1 = j2;
            bvdVar2.e1 = j3;
            vud vudVar = bvdVar2.h;
            if (vudVar != null) {
                vudVar.a(true);
            }
            thb thbVar = new thb(this, (byte) 3);
            bvdVar2.setDelegate(new qr8((Object) thbVar, (byte) 19));
            float max = (this.Q1 / Math.max(1L, duration)) * 0.96f;
            bvdVar2.setVideoLeft(max);
            bvdVar2.setVideoRight(0.04f + max);
            thbVar.a(Boolean.TRUE, Float.valueOf(max));
        }
        qo8 qo8Var = this.G1;
        if (qo8Var != null) {
            qo8Var.setAllowTouch(false);
        }
        ls5 ls5Var2 = this.q1;
        if (ls5Var2 != null) {
            ls5Var2.f(true);
        }
        p51.e();
        if (dubVar != null) {
            ge1 ge1Var = dubVar.f;
            ge1Var.l();
            ge1Var.m(true);
            dubVar.h0 = true;
        }
        if (n29Var != null) {
            n29Var.x(8, i2 != 1);
        }
        rtb rtbVar = this.z1;
        if (rtbVar != null) {
            rtbVar.setCoverPreview(i2 != 1);
        }
        ls5 ls5Var3 = this.r1;
        if (ls5Var3 != null) {
            ls5Var3.f(true);
        }
        bubVar.setPreview(i2 == 1 && bubVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            aub aubVar = this.l0;
            aubVar.setAlpha(1.0f);
            aubVar.setTranslationX(0.0f);
            aubVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        vsb vsbVar = this.B2;
        if (vsbVar != null) {
            vsbVar.run();
            this.B2 = null;
        } else {
            P();
        }
        vqb vqbVar = this.O1;
        if (vqbVar != null) {
            if (vqbVar.n) {
                t();
                G();
                r();
            } else if (vqbVar.u) {
                if (vqbVar.K) {
                    this.b1.t(vqbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        yq9 yq9Var;
        boolean z = false;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.B2 = new vsb(this, (byte) 8);
            }
        }
        dub dubVar = this.g1;
        if (dubVar != null) {
            dubVar.f.v();
        }
        im9 im9Var = this.S0;
        if (im9Var != null) {
            im9Var.h();
        }
        byte b = 1;
        k29 k29Var = this.s1;
        if (k29Var != null) {
            nob S1 = wp7.w1(k29Var.a).S1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) S1.i.f(aee.h(S1.a).n);
            k29Var.b = S1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            k29Var.c.invalidate();
        }
        rtb rtbVar = this.z1;
        if (rtbVar != null && (yq9Var = rtbVar.s0.d) != null) {
            yq9Var.postRunnable(yq9Var.x);
        }
        cub cubVar = this.b1;
        if (cubVar != null) {
            cubVar.x(0, false);
        }
        qx3 qx3Var = wp7.w1(this.c).S1().w;
        if (qx3Var.c || qx3Var.d) {
            return;
        }
        qx3Var.d = true;
        mx3 mx3Var = new mx3(qx3Var, b);
        ms7 b0 = ms7.b0(qx3Var.a);
        b0.a.b(new an7((Object) b0, z, (Object) mx3Var, (byte) 18));
    }

    public final void Q(int i, int i2) {
        rtb rtbVar;
        ytb ytbVar;
        ztb ztbVar;
        rtb rtbVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (rtbVar2 = this.z1) != null) {
            rtbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (rtbVar = this.z1) != null) {
            rtbVar.H0.setLayerType(0, null);
        }
        qo8 qo8Var = this.G1;
        if (qo8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            qo8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            ytb ytbVar2 = this.v1;
            if (ytbVar2 != null) {
                ytbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (ytbVar = this.v1) != null) {
            ytbVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            ytb ytbVar3 = this.v1;
            ytbVar3.y = null;
            a83 a83Var = ytbVar3.f;
            a83Var.P = null;
            a83Var.d = null;
            a83Var.N = false;
            ytbVar3.d.setVisibility(8);
            ytbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            ztb ztbVar2 = this.w1;
            if (ztbVar2 != null) {
                ztbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (ztbVar = this.w1) == null) {
            return;
        }
        ztbVar.setVisibility(8);
        this.w1.setAppearProgress(0.0f);
        ztb ztbVar3 = this.w1;
        ztbVar3.b = null;
        a83 a83Var2 = ztbVar3.h;
        a83Var2.P = null;
        a83Var2.d = null;
        a83Var2.N = false;
        ztbVar3.e.setVisibility(8);
        ztbVar3.setVisibility(8);
    }

    public final void R(hub hubVar) {
        xz n;
        mub mubVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (wp7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (mubVar = this.n) != null && mubVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            an.x3(windowManager, mubVar, layoutParams);
            windowManager.addView(mubVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = wp7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (hubVar != null) {
            this.J = hubVar;
            this.N = hubVar.a;
            rectF.set(hubVar.c);
            this.K = hubVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = an.M(100.0f);
            Point point = an.q;
            rectF.set(0.0f, M, point.x, an.M(100.0f) + point.y);
            this.K = an.M(8.0f);
        }
        fub fubVar = this.r;
        fubVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        fubVar.setTranslationX(0.0f);
        fubVar.setTranslationY(0.0f);
        fubVar.b(0.0f);
        fubVar.setScaleX(1.0f);
        fubVar.setScaleY(1.0f);
        this.O = 0.0f;
        an.i2(this.b);
        e(1.0f, true, new vsb(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(gub gubVar, vqb vqbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (wp7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            an.x3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.O1 = vqbVar;
        this.S1 = vqbVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (gubVar != null) {
            this.J = gubVar;
            this.N = gubVar.a;
            rectF.set(gubVar.c);
            this.K = gubVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = an.M(100.0f);
            Point point = an.q;
            rectF.set(0.0f, M, point.x, an.M(100.0f) + point.y);
            this.K = an.M(8.0f);
        }
        fub fubVar = this.r;
        fubVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        fubVar.setTranslationX(0.0f);
        fubVar.setTranslationY(0.0f);
        fubVar.b(0.0f);
        fubVar.setScaleX(1.0f);
        fubVar.setScaleY(1.0f);
        this.O = 0.0f;
        an.i2(this.b);
        vqb vqbVar2 = this.O1;
        if (vqbVar2 != null) {
            this.g1.setText(vqbVar2.C0);
        }
        K(new vsb(this, (byte) 2), j);
        J(this.O1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.f1.b(false, false);
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void T() {
        w66 w66Var;
        byte b = 1;
        cub cubVar = this.b1;
        if (cubVar != null) {
            cubVar.x(4, true);
        }
        dub dubVar = this.g1;
        if (dubVar != null && (w66Var = dubVar.Y0) != null) {
            w66Var.v();
            dubVar.Y0 = null;
        }
        w09 w09Var = new w09((e) new ttb(this, (byte) 1), 14, false);
        w09Var.setOnDismissListener(new ftb(this, b));
        w09Var.show();
    }

    public final void U(gub gubVar, vqb vqbVar) {
        xz n;
        mub mubVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (wp7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (mubVar = this.n) != null && mubVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            an.x3(windowManager, mubVar, layoutParams);
            windowManager.addView(mubVar, layoutParams);
            g0();
        }
        this.O1 = vqbVar;
        ssb.a(i, vqbVar);
        vqb vqbVar2 = this.O1;
        int i2 = (vqbVar2 == null || !vqbVar2.K) ? 0 : 1;
        this.S1 = i2;
        this.w0.g = vqbVar2 != null && vqbVar2.u && i2 == 1;
        if (this.z0 == 0 && (n = wp7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (gubVar != null) {
            this.J = gubVar;
            this.N = gubVar.a;
            rectF.set(gubVar.c);
            this.K = gubVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = an.M(100.0f);
            Point point = an.q;
            rectF.set(0.0f, M, point.x, an.M(100.0f) + point.y);
            this.K = an.M(8.0f);
        }
        fub fubVar = this.r;
        fubVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        fubVar.setTranslationX(0.0f);
        fubVar.setTranslationY(0.0f);
        fubVar.b(0.0f);
        fubVar.setScaleX(1.0f);
        fubVar.setScaleY(1.0f);
        this.O = 0.0f;
        an.i2(this.b);
        vqb vqbVar3 = this.O1;
        if (vqbVar3 != null) {
            this.g1.setText(vqbVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new vsb(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        ar9 ar9Var = this.A1;
        if (ar9Var != null) {
            ar9Var.bringToFront();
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
        i8e i8eVar = this.t1;
        if (i8eVar != null) {
            i8eVar.bringToFront();
        }
        qo8 qo8Var = this.G1;
        if (qo8Var != null) {
            qo8Var.bringToFront();
        }
        io8 io8Var = this.I1;
        if (io8Var != null) {
            io8Var.bringToFront();
        }
        ko8 ko8Var = this.J1;
        if (ko8Var != null) {
            ko8Var.bringToFront();
        }
        k29 k29Var = this.s1;
        if (k29Var != null) {
            k29Var.bringToFront();
        }
        ue1 ue1Var = this.u1;
        if (ue1Var != null) {
            ue1Var.bringToFront();
        }
    }

    public final void W(vqb vqbVar, boolean z) {
        vqb vqbVar2;
        boolean z2;
        if (vqbVar == null || this.b1.getWidth() <= 0 || this.b1.getHeight() <= 0) {
            return;
        }
        File file = z ? vqbVar.O0 : vqbVar.N0;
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
        an.n0 = true;
        view.draw(canvas);
        an.n0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        zhe textureView = this.b1.getTextureView();
        if (vqbVar.K && !vqbVar.u && textureView != null) {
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
        File file2 = vqbVar.Q0;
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
                lk4.g(e, true);
            }
        }
        File file3 = vqbVar.P0;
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
                lk4.g(e2, true);
            }
        }
        rtb rtbVar = this.z1;
        if (rtbVar != null && rtbVar.v0 != null) {
            canvas.save();
            canvas.scale(f, f);
            rtb rtbVar2 = this.z1;
            rtbVar2.m0 = true;
            oc8 oc8Var = rtbVar2.v0;
            oc8Var.a = true;
            oc8Var.draw(canvas);
            rtb rtbVar3 = this.z1;
            rtbVar3.v0.a = false;
            rtbVar3.m0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = vqb.w(this.c, "jpg");
        if (z) {
            vqbVar2 = vqbVar;
            z2 = z;
            Utilities.g.b(new un7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) vqbVar2, (byte) 23));
        } else {
            vqbVar2 = vqbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                lk4.g(e3, true);
            }
        }
        if (!z2) {
            vqbVar2.N0 = w;
        }
        vqbVar2.b1 = createScaledBitmap;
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
        xz n;
        ?? r16;
        qsb qsbVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (qsbVar != null) {
            qsbVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        oz0 oz0Var = oz0.H;
        if (z) {
            vw3 vw3Var = this.i1;
            vw3Var.getClass();
            vw3Var.c(oo6.N0("VideoConvertFail"));
            oz0Var.a();
            i29 i29Var = this.f1.c;
            int i = -this.Y1;
            this.Y1 = i;
            an.F3(i, i29Var, null);
            return;
        }
        dub dubVar = this.g1;
        if (dubVar != null && dubVar.o()) {
            oz0Var.a();
            ip ipVar = dubVar.w;
            int i2 = -this.Y1;
            this.Y1 = i2;
            an.F3(i2, ipVar, null);
            dubVar.e();
            return;
        }
        vqb vqbVar = this.O1;
        int i3 = this.c;
        byte b = 0;
        if ((vqbVar == null || (!vqbVar.g && vqbVar.J0 == 0)) && (n = wp7.w1(i3).j0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = wp7.w1(i3).s5();
        ta3 ta3Var = this.a;
        boolean z2 = true;
        if (dubVar != null && !this.O1.D0) {
            CharSequence text = dubVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((yod[]) spannable.getSpans(0, text.length(), yod.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new w51(this.n, ta3Var).Q(R.raw.voip_invite, 36, an.S2(oo6.M0(2131744031, null), fqd.Rc, 0, new gtb(this, (byte) 1), ta3Var)).k(true);
                    int i4 = -this.Y1;
                    this.Y1 = i4;
                    an.F3(i4, dubVar, null);
                    return;
                }
            }
        }
        vqb vqbVar2 = this.O1;
        if (vqbVar2.g || vqbVar2.J0 != 0) {
            vqbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.R != 0) {
            vqbVar2.v0 = wp7.w1(i3).n1(this.R);
        }
        cub cubVar = this.b1;
        cubVar.x(3, true);
        qsb qsbVar2 = new qsb(this.b, this.O1.I0, ta3Var);
        qsbVar2.N0(this.O1.E0);
        qsbVar2.M0(this.O1.v0);
        qsbVar2.y1 = this.Q;
        qsbVar2.N1 = new wsb(this, (byte) 15);
        qsbVar2.A0(!this.E0.i());
        ArrayList arrayList = this.M1;
        qsbVar2.J0(arrayList == null ? this.O1.r() : arrayList.size());
        qsbVar2.H0(false);
        CharSequence text2 = dubVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (gbe gbeVar : (gbe[]) ((Spanned) text2).getSpans(0, text2.length(), gbe.class)) {
                if (gbeVar != null) {
                    try {
                        TLRPC.User b2 = wp7.w1(i3).b2(Long.valueOf(Long.parseLong(gbeVar.getURL())));
                        if (b2 != null && !nee.D(b2) && nee.p(b2) != null && !arrayList2.contains(b2)) {
                            arrayList2.add(nee.p(b2));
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
                        TLObject g2 = wp7.w1(i3).g2(charSequence);
                        if (g2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) g2;
                            if (!user.bot && !nee.D(user) && user.id != 777000 && !nee.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject g22 = wp7.w1(i3).g2(charSequence2);
                r16 = z4;
                if (g22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) g22;
                    r16 = z4;
                    if (!user2.bot) {
                        r16 = z4;
                        if (!nee.D(user2)) {
                            r16 = z4;
                            if (user2.id != 777000) {
                                r16 = z4;
                                if (!nee.B(user2)) {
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
        qsbVar2.L1 = arrayList2;
        qsbVar2.P1 = new wsb(this, (byte) 16);
        qsbVar2.Q1 = new wsb(this, (byte) 17);
        qsbVar2.M1 = new btb(this, (byte) 11);
        this.u0 = qsbVar2;
        vqb vqbVar3 = this.O1;
        if (vqbVar3.K) {
            if (cubVar != null && !vqbVar3.f0 && this.j0 != 2) {
                vqbVar3.e0 = cubVar.getCurrentPosition();
                wsb wsbVar = new wsb(this, (byte) 18);
                ar9 ar9Var = this.A1;
                View view = this.D1;
                View[] viewArr = new View[3];
                viewArr[0] = cubVar;
                viewArr[r16] = ar9Var;
                viewArr[2] = view;
                cubVar.g(wsbVar, viewArr);
            }
            qsb qsbVar3 = this.u0;
            Bitmap bitmap = this.O1.g0;
            vsb vsbVar = new vsb(this, (byte) 27);
            if (bitmap != null) {
                qsbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            qsbVar3.U1 = bitmapDrawable;
            qsbVar3.V1 = vsbVar;
            yt1 yt1Var = qsbVar3.k1;
            if (yt1Var != null) {
                for (View view2 : yt1Var.getViewPages()) {
                    if (view2 instanceof lsb) {
                        lsb lsbVar = (lsb) view2;
                        lsbVar.h(false);
                        lsbVar.f(false);
                    }
                }
            }
        }
        this.u0.setOnDismissListener(new ftb(this, b));
        this.u0.show();
    }

    public final void Y(iub iubVar) {
        int i = 0;
        RectF rectF = this.L;
        if (iubVar != null) {
            this.J = iubVar;
            this.N = iubVar.a;
            rectF.set(iubVar.c);
            this.K = iubVar.b;
        } else {
            this.J = null;
            this.N = false;
            float M = an.M(100.0f);
            Point point = an.q;
            rectF.set(0.0f, M, point.x, an.M(100.0f) + point.y);
            this.K = an.M(8.0f);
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, q28.w1);
        return false;
    }

    public final void a0(boolean z) {
        if (!this.A2 || z) {
            byte b = 0;
            this.w2 = false;
            Activity activity = this.b;
            if (activity != null) {
                boolean z2 = activity.checkSelfPermission("android.permission.CAMERA") != 0;
                this.w2 = z2;
                if (z2) {
                    Drawable mutate = activity.getResources().getDrawable(R.drawable.story_camera).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    jr2 jr2Var = new jr2(new ColorDrawable(-14540254), mutate);
                    int M = an.M(64.0f);
                    int M2 = an.M(64.0f);
                    jr2Var.e = M;
                    jr2Var.f = M2;
                    this.E0.setCameraThumb(jr2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = fqd.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, fqd.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder X2 = an.X2(oo6.M0(2131746873, null));
                        df dfVar = alertDialog$Builder.a;
                        dfVar.X = X2;
                        alertDialog$Builder.j(oo6.M0(2131746865, null), new btb(this, (byte) 5));
                        alertDialog$Builder.g(oo6.M0(2131751695, null), null);
                        dfVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, q28.v1);
                    this.A2 = true;
                }
            }
            if (this.w2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new vsb(this, b));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = r35.a().c;
        htb htbVar = this.D2;
        if (!arrayList.contains(htbVar)) {
            arrayList.add(htbVar);
        }
        int i = this.c;
        q28.f(i).a(this, q28.H5);
        q28.f(i).a(this, q28.e3);
    }

    public final void b0(Runnable runnable) {
        stb stbVar = this.F0;
        if (stbVar == null || stbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new znb(this, this.F0.getTextureView().getBitmap(), runnable, (byte) 6));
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
        fub fubVar = this.r;
        float f = fubVar.a;
        float f2 = fubVar.b;
        fubVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new c12(this, f, f2, (byte) 8));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(c93.h);
        this.n2.addListener(new otb(this, (byte) 0));
        this.n2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new qtb(this, (byte) 1)).setListener(new oy((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(c93.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        lx3 lx3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            j35 j35Var = this.Q0;
            byte b = 0;
            if (j35Var == null) {
                if (z) {
                    s(false);
                }
                j35Var = this.Q0;
                if (j35Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (j35Var.b0) {
                this.u2 = new xsb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            a8b a8bVar = this.s2;
            if (a8bVar != null) {
                a8bVar.d();
                this.s2 = null;
            }
            j35 j35Var2 = this.Q0;
            if (j35Var2 == null) {
                if (z) {
                    s(false);
                }
                j35Var2 = this.Q0;
                if (j35Var2 == null) {
                    return;
                }
            }
            j35Var2.O = false;
            if (z && (lx3Var = this.R0) != null) {
                lx3Var.a(false);
            }
            fub fubVar = this.r;
            if (fubVar != null) {
                fubVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.Q0.setImportantForAccessibility(z ? 0 : 4);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            mub mubVar = this.n;
            float height = z ? 0.0f : (mubVar.getHeight() - this.Q0.h()) + (an.n * 2.5f);
            mubVar.getHeight();
            j35 j35Var3 = this.Q0;
            j35Var3.O = !z;
            this.o2 = this.n2 == null;
            byte b3 = 2;
            if (z) {
                a8b a8bVar2 = new a8b(j35Var3, a8b.p, height);
                this.s2 = a8bVar2;
                a8bVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new i52(this, height, b3));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new ctb(this, b));
                this.r2.addListener(new otb(this, b2));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(c93.h);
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
            lk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // m28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xz n;
        if (i == q28.H5) {
            im9 im9Var = this.S0;
            if (im9Var == null || this.Z1) {
                return;
            }
            im9Var.h();
            return;
        }
        if (i == q28.e3) {
            byte b = this.j0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = wp7.w1(i3).S1().n()) != null && n.a(i3, 1)) {
                    vqb vqbVar = this.O1;
                    if (vqbVar == null || vqbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.R1 && !this.g1.o()) {
                nob S1 = wp7.w1(i3).S1();
                int A = A();
                xz n2 = S1.n();
                if (n2 != null) {
                    if (n2.a(S1.a, A)) {
                        vqb vqbVar2 = this.O1;
                        if (vqbVar2 != null) {
                            if (!vqbVar2.g) {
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
        fub fubVar = this.r;
        if (!z) {
            this.P = null;
            this.M = f;
            i();
            fubVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.T.d();
        q28.e().k(q28.l1, 512);
        this.P = Float.valueOf(this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.I = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new ctb(this, b));
        this.I.addListener(new ct4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.I.setDuration(250L);
            this.I.setInterpolator(c93.h);
        } else if (f > 0.0f || fubVar.a < an.M(20.0f)) {
            this.I.setDuration(300L);
            this.I.setInterpolator(new eg4((byte) 1));
        } else if (f >= 0.0f || !this.S) {
            this.I.setDuration(400L);
            this.I.setInterpolator(c93.h);
        } else {
            this.I.setDuration(200L);
            this.I.setInterpolator(c93.h);
            this.S = false;
        }
        this.I.start();
    }

    public final void e0(String str) {
        int i;
        ewd ewdVar = this.I0;
        ewdVar.clearAnimation();
        stb stbVar = this.F0;
        if ((stbVar != null && stbVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(ewdVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                ewdVar.setContentDescription(oo6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            ewdVar.setContentDescription(oo6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                ewdVar.setContentDescription(oo6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            ewdVar.setContentDescription(oo6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (ewdVar.n != i) {
            ewdVar.n = i;
            ValueAnimator valueAnimator = ewdVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                ewdVar.r = null;
            }
            ewdVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(ewdVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        mp2 mp2Var;
        if (z) {
            ls5 ls5Var = this.p1;
            if (ls5Var != null) {
                ls5Var.f(true);
            }
            ls5 ls5Var2 = this.q1;
            if (ls5Var2 != null) {
                ls5Var2.f(true);
            }
            ls5 ls5Var3 = this.o1;
            if (ls5Var3 != null) {
                ls5Var3.f(true);
            }
            ls5 ls5Var4 = this.a1;
            if (ls5Var4 != null) {
                ls5Var4.f(true);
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
        if (z && (mp2Var = this.M0) != null && mp2Var.e) {
            mp2Var.a(false, z2);
        }
        m0(z2);
        jtb jtbVar = this.U0;
        hs5 hs5Var = this.Y0;
        hs5 hs5Var2 = this.X0;
        if (!z2) {
            hs5Var2.setAlpha((z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
            hs5Var2.setTranslationY((z && this.j0 == 0 && !H()) ? 0.0f : an.M(16.0f));
            hs5Var.setAlpha((!z && this.j0 == 0 && H()) ? 0.6f : 0.0f);
            hs5Var.setTranslationY((!z && this.j0 == 0 && H()) ? 0.0f : an.M(16.0f));
            jtbVar.setAlpha((z || this.j0 != 0 || H()) ? 0.0f : 1.0f);
            jtbVar.setTranslationY((z || this.j0 != 0 || H()) ? an.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(hs5Var2, (Property<hs5, Float>) property, (z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(hs5Var2, (Property<hs5, Float>) property2, (z && this.j0 == 0 && !H()) ? 0.0f : an.M(16.0f)), ObjectAnimator.ofFloat(hs5Var, (Property<hs5, Float>) property, (!z && this.j0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(hs5Var, (Property<hs5, Float>) property2, (!z && this.j0 == 0 && H()) ? 0.0f : an.M(16.0f)), ObjectAnimator.ofFloat(jtbVar, (Property<jtb, Float>) property, (z || this.j0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(jtbVar, (Property<jtb, Float>) property2, (z || this.j0 != 0 || H()) ? an.M(16.0f) : 0.0f));
        this.d2.setDuration(260L);
        this.d2.setInterpolator(c93.h);
        this.d2.start();
    }

    public final void f0(boolean z, boolean z2) {
        qi9 qi9Var = this.j1;
        if (qi9Var == null) {
            qi9 qi9Var2 = new qi9(R.raw.media_mute_unmute, an.M(28.0f), an.M(28.0f), true, null);
            this.j1 = qi9Var2;
            qi9Var2.J *= 1.5f;
            qi9Var = qi9Var2;
        }
        this.k1.setAnimation(qi9Var);
        qi9 qi9Var3 = this.j1;
        if (!z2) {
            qi9Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (qi9Var3.e0 > 20) {
                qi9Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
            return;
        }
        int i = qi9Var3.e0;
        if (i == 0 || i >= 43) {
            return;
        }
        qi9Var3.L(43);
        this.j1.start();
    }

    public final void g(Runnable runnable) {
        vqb vqbVar;
        Runnable runnable2;
        cub cubVar;
        so8 so8Var = this.F1;
        if (so8Var == null || (vqbVar = this.O1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        vqbVar.j |= so8Var.a();
        vqb vqbVar2 = this.O1;
        so8 so8Var2 = this.F1;
        File file = vqbVar2.Z0;
        if (file != null) {
            file.delete();
            vqbVar2.Z0 = null;
        }
        h17 savedFilterState = so8Var2.getSavedFilterState();
        vqbVar2.a1 = savedFilterState;
        if (vqbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = so8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = vqbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, vqbVar2.k0 / 2.0f, vqbVar2.l0 / 2.0f);
                    matrix.postRotate(-vqbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    vqbVar2.n0.preScale(vqbVar2.k0 / createBitmap.getWidth(), vqbVar2.l0 / createBitmap.getHeight());
                    vqbVar2.k0 = createBitmap.getWidth();
                    vqbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = vqbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        vqbVar2.Z0.delete();
                    }
                    String k = vqb.k(vqbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    vqbVar2.Z0 = vqb.w(vqbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(vqbVar2.Z0));
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new zo7((Object) vqbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            vqb vqbVar3 = this.O1;
            if (vqbVar3.K || (cubVar = this.b1) == null) {
                return;
            }
            cubVar.set(vqbVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new tq(this, (byte) 3));
    }

    public final void h() {
        if (this.O1 == null || this.H1 == null) {
            return;
        }
        aub aubVar = this.l0;
        if (aubVar.getMeasuredWidth() <= 0 || aubVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.O1.Q != 0) {
            matrix.postRotate(-r2, aubVar.getMeasuredWidth() / 2.0f, aubVar.getMeasuredHeight() / 2.0f);
            if ((this.O1.Q / 90) % 2 == 1) {
                matrix.postScale(aubVar.getMeasuredWidth() / aubVar.getMeasuredHeight(), aubVar.getMeasuredHeight() / aubVar.getMeasuredWidth(), aubVar.getMeasuredWidth() / 2.0f, aubVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / aubVar.getMeasuredWidth()) * this.O1.k0, (1.0f / aubVar.getMeasuredHeight()) * this.O1.l0);
        matrix.postConcat(this.O1.n0);
        matrix.postScale(aubVar.getMeasuredWidth() / this.O1.i0, aubVar.getMeasuredHeight() / this.O1.j0);
        this.H1.setTransform(matrix);
        this.H1.invalidate();
    }

    public final void h0(xz xzVar, boolean z) {
        if (this.E2) {
            return;
        }
        utb utbVar = new utb(xzVar.b(), this.c, null, this.b, new ttb(this, (byte) 0));
        utbVar.R1 = A();
        utbVar.setOnDismissListener(new gz1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        utbVar.show();
    }

    public final void i() {
        ml8 ml8Var;
        if (this.N) {
            aub aubVar = this.l0;
            float left = aubVar.getLeft();
            float top = aubVar.getTop();
            float measuredWidth = aubVar.getMeasuredWidth();
            float measuredHeight = aubVar.getMeasuredHeight();
            RectF rectF = this.h0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            fub fubVar = this.r;
            rectF.offset(fubVar.getX(), fubVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            an.Z1(f, rectF2, rectF, rectF3);
            aubVar.setAlpha(this.M);
            aubVar.setTranslationX((rectF3.left - aubVar.getLeft()) - fubVar.getX());
            aubVar.setTranslationY((rectF3.top - aubVar.getTop()) - fubVar.getY());
            iub iubVar = this.J;
            if (iubVar != null && (ml8Var = iubVar.f) != null) {
                ml8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            aubVar.setScaleX(rectF3.width() / aubVar.getMeasuredWidth());
            aubVar.setScaleY(rectF3.height() / aubVar.getMeasuredHeight());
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
            nle nleVar = this.N0;
            if (z2) {
                nleVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(c93.h).withEndAction(new xsb(this, z, (byte) 2)).start();
                return;
            }
            nleVar.clearAnimation();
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
        vqb vqbVar;
        ImageReceiver photoImage;
        float f;
        if (this.z1 == null || (vqbVar = this.O1) == null) {
            return;
        }
        vqbVar.f();
        this.O1.j |= this.z1.l0();
        vqb vqbVar2 = this.O1;
        ArrayList arrayList = vqbVar2.T0;
        if (arrayList == null) {
            vqbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        rtb rtbVar = this.z1;
        vqb vqbVar3 = this.O1;
        rtbVar.k0(vqbVar3.T0, false, false, false, false, vqbVar3);
        vqb vqbVar4 = this.O1;
        if (!vqbVar4.K) {
            vqbVar4.S0 = Utilities.k(this.z1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.z1.getMasks();
        this.O1.U0 = masks != null ? new ArrayList(masks) : null;
        vqb vqbVar5 = this.O1;
        boolean z = vqbVar5.K;
        boolean D = vqbVar5.D();
        this.O1.T0 = new ArrayList();
        rtb rtbVar2 = this.z1;
        vqb vqbVar6 = this.O1;
        Bitmap k0 = rtbVar2.k0(vqbVar6.T0, true, false, false, !z, vqbVar6);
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
        vqb vqbVar7 = this.O1;
        vqbVar7.P0 = null;
        vqbVar7.R0 = null;
        vqbVar7.Q0 = null;
        int i = this.c;
        gk4.I(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        vqb vqbVar8 = this.O1;
        vqbVar7.P0 = gk4.M(lz5.W(k0, compressFormat, vqbVar8.i0, vqbVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        vqb vqbVar9 = this.O1;
        if (vqbVar9.u) {
            File file4 = vqbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                vqbVar9 = this.O1;
                vqbVar9.Y0 = null;
            }
            long j = vqbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = vqbVar9.x0;
                if (drawable == null) {
                    drawable = n29.d(null, i, j, this.g2);
                }
                if (drawable != null) {
                    this.O1.Y0 = vqb.w(i, "webp");
                    vqb vqbVar10 = this.O1;
                    Bitmap createBitmap = Bitmap.createBitmap(vqbVar10.i0, vqbVar10.j0, Bitmap.Config.ARGB_8888);
                    vqb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.Y0));
                        } catch (Exception e2) {
                            lk4.g(e2, true);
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
        vqb vqbVar11 = this.O1;
        if (vqbVar11.u) {
            File file5 = vqbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    lk4.g(e3, true);
                }
                vqbVar11 = this.O1;
                vqbVar11.X0 = null;
            }
            if (vqbVar11.u && vqbVar11.K) {
                int i2 = vqbVar11.k0;
                int i3 = vqbVar11.l0;
                rg7 j0 = this.z1.j0();
                if (j0 != null) {
                    lg7 lg7Var = j0.w0;
                    if (lg7Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((lg7Var.getChildAt(0) instanceof vf2) && (photoImage = ((vf2) lg7Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                    RectF rectF = an.P;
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
                                        this.O1.X0 = vqb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.X0));
                                    } catch (Exception e4) {
                                        lk4.g(e4, true);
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
            rtb rtbVar3 = this.z1;
            ArrayList arrayList2 = new ArrayList();
            vqb vqbVar12 = this.O1;
            int i8 = vqbVar12.i0;
            Bitmap k02 = rtbVar3.k0(arrayList2, false, true, false, false, vqbVar12);
            vqb vqbVar13 = this.O1;
            gk4.I(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            vqb vqbVar14 = this.O1;
            vqbVar13.R0 = gk4.M(lz5.W(k02, compressFormat2, vqbVar14.i0, vqbVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.z1.s0.getPainting().E) {
            Bitmap blurBitmap = this.z1.getBlurBitmap();
            vqb vqbVar15 = this.O1;
            gk4.I(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            vqb vqbVar16 = this.O1;
            vqbVar15.Q0 = gk4.M(lz5.W(blurBitmap, compressFormat3, vqbVar16.i0, vqbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        l9f l9fVar = this.Z0;
        if (l9fVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                an.r(runnable);
            }
            vsb vsbVar = new vsb(this, (byte) 29);
            this.i2 = vsbVar;
            an.i3(vsbVar, 2000L);
            return;
        }
        if (l9fVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            l9fVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                l9fVar.setVisibility(0);
            }
            this.j2.playTogether(ObjectAnimator.ofFloat(l9fVar, (Property<l9f, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.j2.addListener(new tya((byte) 3, this, z));
            this.j2.start();
            if (z) {
                gtb gtbVar = new gtb(this, (byte) 0);
                this.i2 = gtbVar;
                an.i3(gtbVar, 2000L);
            }
        }
    }

    public final void k() {
        vqb vqbVar;
        if (this.z1 == null || (vqbVar = this.O1) == null || !vqbVar.u) {
            return;
        }
        File file = vqbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                lk4.g(e, true);
            }
            vqbVar = this.O1;
            vqbVar.W0 = null;
        }
        vqbVar.W0 = vqb.w(this.c, "webp");
        rtb rtbVar = this.z1;
        vqb vqbVar2 = this.O1;
        Bitmap k0 = rtbVar.k0(vqbVar2.T0, false, false, true, this.S1 != 1, vqbVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            lk4.g(e2, true);
            try {
                this.O1.W0.delete();
            } catch (Exception e3) {
                lk4.g(e3, true);
            }
            this.O1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        qsb qsbVar = this.u0;
        if (qsbVar != null) {
            qsbVar.dismiss();
            this.u0 = null;
        }
        qsb qsbVar2 = new qsb(this.b, 86400, this.a);
        qsbVar2.L0();
        qsbVar2.N0(this.C0);
        TLRPC.InputPeer inputPeer = this.B0;
        if (inputPeer == null) {
            inputPeer = this.R != 0 ? wp7.w1(this.c).n1(this.R) : new TLRPC.TL_inputPeerSelf();
        }
        qsbVar2.M0(inputPeer);
        qsbVar2.y1 = this.Q;
        qsbVar2.N1 = new wsb(this, (byte) 19);
        qsbVar2.A0(false);
        qsbVar2.J0(1);
        qsbVar2.H0(false);
        qsbVar2.P1 = new wsb(this, (byte) 20);
        qsbVar2.M1 = new btb(this, (byte) 12);
        this.u0 = qsbVar2;
        qsbVar2.show();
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
        ytb ytbVar;
        float f2;
        int i2;
        ztb ztbVar;
        int i3;
        float f3;
        vqb vqbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        ko8 ko8Var;
        io8 io8Var;
        ImageView imageView2;
        int i6;
        vqb vqbVar2;
        rtb rtbVar;
        rtb rtbVar2;
        int i7 = this.k0;
        if (i7 == i && !z) {
            return;
        }
        dub dubVar = this.g1;
        if (i != -1 && dubVar != null && dubVar.R1) {
            return;
        }
        this.k0 = i;
        AnimatorSet animatorSet = this.v2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.v2 = null;
        }
        j4b j4bVar = this.t0;
        bvd bvdVar = this.d1;
        vw3 vw3Var = this.i1;
        dt4 dt4Var = this.r0;
        xa1 xa1Var = this.n1;
        ti9 ti9Var = this.k1;
        if (i7 != i) {
            if (i == -1) {
                dt4Var.setVisibility(0);
                dubVar.setVisibility(0);
                rtb rtbVar3 = this.z1;
                if (rtbVar3 != null) {
                    rtbVar3.w0(null);
                }
                vw3Var.setVisibility(0);
                vqb vqbVar3 = this.O1;
                if (vqbVar3 == null || !vqbVar3.u) {
                    ImageView imageView3 = this.m1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                j4bVar.setVisibility(0);
                if (this.S1 == 1) {
                    ti9Var.setVisibility(0);
                    xa1Var.setVisibility(0);
                } else {
                    vqb vqbVar4 = this.O1;
                    if (vqbVar4 != null && !TextUtils.isEmpty(vqbVar4.y)) {
                        ti9Var.setVisibility(8);
                        xa1Var.setVisibility(0);
                    }
                }
                bvdVar.setVisibility(0);
            }
            if (i == 0 && (rtbVar2 = this.z1) != null) {
                rtbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (rtbVar = this.z1) != null) {
                rtbVar.H0.setLayerType(2, null);
            }
            rtb rtbVar4 = this.z1;
            if (rtbVar4 != null) {
                rtbVar4.u1.b(i != 0);
            }
            dubVar.P.b(i != -1);
            p51.e();
            if (this.F1 != null && i7 == 1) {
                g(null);
            }
            qo8 qo8Var = this.G1;
            if (qo8Var != null) {
                qo8Var.setAllowTouch(false);
            }
            this.o1.f(true);
            mub mubVar = this.n;
            cub cubVar = this.b1;
            Activity activity = this.b;
            if (i == 3) {
                if (this.v1 == null) {
                    ytb ytbVar2 = new ytb(this, activity, cubVar);
                    this.v1 = ytbVar2;
                    mubVar.addView(ytbVar2.d);
                    mubVar.addView(this.v1);
                }
                this.v1.setVisibility(0);
                vqb vqbVar5 = this.O1;
                if (vqbVar5 != null) {
                    this.v1.setEntry(vqbVar5);
                }
            } else if (i7 == 3) {
                cubVar.a();
                ytb ytbVar3 = this.v1;
                if (ytbVar3 != null) {
                    ytbVar3.a.setCropEditorDrawing(ytbVar3);
                    ytbVar3.H = true;
                }
            }
            if (i == 4) {
                if (this.w1 == null) {
                    ztb ztbVar2 = new ztb(this, activity, cubVar);
                    this.w1 = ztbVar2;
                    mubVar.addView(ztbVar2.e);
                    mubVar.addView(this.w1);
                }
                this.w1.setVisibility(0);
            } else if (i7 == 4) {
                cubVar.a();
                ztb ztbVar3 = this.w1;
                if (ztbVar3 != null) {
                    ztbVar3.I = true;
                }
            }
        }
        this.f1.b((i == -1 || i == 2) && this.M > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        so8 so8Var = this.F1;
        boolean z4 = so8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            so8 so8Var2 = this.F1;
            this.z2 = so8Var2;
            FrameLayout toolsView = so8Var2 != null ? so8Var2.getToolsView() : null;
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
            if (i7 == 1 && so8Var != null) {
                this.z2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(so8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, an.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.F1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.z2 = this.z1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(dt4Var, (Property<dt4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.z1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -an.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property2, an.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -an.M(32.0f), f));
                } else if (i7 == 0 && this.z1 != null) {
                    this.z2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(dt4Var, (Property<dt4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.z1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -an.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property4, an.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -an.M(32.0f)));
                }
                ytbVar = this.v1;
                if (ytbVar == null) {
                    l83 l83Var = ytbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(l83Var, (Property<l83, Float>) property5, 0.0f, 1.0f));
                        l83 l83Var2 = this.v1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(l83Var2, (Property<l83, Float>) property6, an.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property6, an.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.v1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new ctb(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(l83Var, (Property<l83, Float>) property7, 1.0f, 0.0f));
                            l83 l83Var3 = this.v1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(l83Var3, (Property<l83, Float>) property8, f, an.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property8, f, an.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.v1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new ctb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                ztbVar = this.w1;
                if (ztbVar != null) {
                    l83 l83Var4 = ztbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(l83Var4, (Property<l83, Float>) property9, fArr));
                        l83 l83Var5 = this.w1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = an.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(l83Var5, (Property<l83, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.w1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.w1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = an.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.w1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new ctb(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(l83Var4, (Property<l83, Float>) property11, fArr6));
                        l83 l83Var6 = this.w1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = an.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(l83Var6, (Property<l83, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.w1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.w1.r;
                        float M2 = an.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.w1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new ctb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(xa1Var, (Property<xa1, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((vqbVar = this.O1) == null || TextUtils.isEmpty(vqbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(vw3Var, (Property<vw3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.m1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (vqbVar2 = this.O1) != null && vqbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.j0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(j4bVar, (Property<j4b, Float>) property13, fArr12));
                        aub aubVar = this.l0;
                        if (i == i4) {
                            aubVar.setPivotY(aubVar.getMeasuredHeight() * 0.2f);
                            i5 = an.M(164.0f);
                        } else if (i == 0) {
                            aubVar.setPivotY(aubVar.getMeasuredHeight() * 0.6f);
                            i5 = an.M(40.0f);
                        } else if (i == 2) {
                            aubVar.setPivotY(f);
                            i5 = bvdVar.getContentHeight() + an.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (aubVar.getHeight() - ((int) aubVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(aubVar, (Property<aub, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(aubVar, (Property<aub, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(aubVar, (Property<aub, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        ko8Var = this.J1;
                        if (ko8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(ko8Var, (Property<ko8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        io8Var = this.I1;
                        if (io8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(io8Var, (Property<io8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(dubVar, (Property<dub, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        brb brbVar = this.p0;
                        arrayList.add(ObjectAnimator.ofFloat(brbVar, (Property<brb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(brbVar, (Property<brb, Float>) property14, (i != -1 || i == 2) ? f5 : an.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.c1;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? an.M(68.0f) : an.M(64.0f) + (-(an.M(12.0f) + dubVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.n0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - an.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(xa1Var, (Property<xa1, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(vw3Var, (Property<vw3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.m1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.v0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new qtb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (bvdVar != null) {
                            vqb vqbVar6 = this.O1;
                            boolean z5 = (vqbVar6 == null || !vqbVar6.v() || !this.O1.t() || i == 2) ? true : i6;
                            if (bvdVar.n0 != z5 || !z2) {
                                bvdVar.n0 = z5;
                                if (!z2) {
                                    bvdVar.m0.g(z5, true);
                                }
                                bvdVar.invalidate();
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
                        this.v2.setInterpolator(c93.h);
                        this.v2.addListener(new cz0(this, i7, i, (byte) 3));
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
                arrayList.add(ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(xa1Var, (Property<xa1, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((vqbVar = this.O1) == null || TextUtils.isEmpty(vqbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(vw3Var, (Property<vw3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.m1;
                if (imageView != null) {
                }
                byte b2 = this.j0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(j4bVar, (Property<j4b, Float>) property13, fArr122));
                aub aubVar2 = this.l0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(aubVar2, (Property<aub, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(aubVar2, (Property<aub, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                ko8Var = this.J1;
                if (ko8Var != null) {
                }
                io8Var = this.I1;
                if (io8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(dubVar, (Property<dub, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                brb brbVar2 = this.p0;
                arrayList.add(ObjectAnimator.ofFloat(brbVar2, (Property<brb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(brbVar2, (Property<brb, Float>) property142, (i != -1 || i == 2) ? f5 : an.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.c1;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? an.M(68.0f) : an.M(64.0f) + (-(an.M(12.0f) + dubVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.n0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - an.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(xa1Var, (Property<xa1, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(vw3Var, (Property<vw3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.m1;
                if (imageView2 != null) {
                }
                if (this.v0.c()) {
                }
                if (bvdVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        ytbVar = this.v1;
        if (ytbVar == null) {
        }
        ztbVar = this.w1;
        if (ztbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(xa1Var, (Property<xa1, Float>) property132, ((i != -1 || i == 2) && (this.S1 == i3 || !((vqbVar = this.O1) == null || TextUtils.isEmpty(vqbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(vw3Var, (Property<vw3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.m1;
        if (imageView != null) {
        }
        byte b22 = this.j0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(j4bVar, (Property<j4b, Float>) property132, fArr1222));
        aub aubVar22 = this.l0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(aubVar22, (Property<aub, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(aubVar22, (Property<aub, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        ko8Var = this.J1;
        if (ko8Var != null) {
        }
        io8Var = this.I1;
        if (io8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(dubVar, (Property<dub, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        brb brbVar22 = this.p0;
        arrayList.add(ObjectAnimator.ofFloat(brbVar22, (Property<brb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(brbVar22, (Property<brb, Float>) property1422, (i != -1 || i == 2) ? f5 : an.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.c1;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? an.M(68.0f) : an.M(64.0f) + (-(an.M(12.0f) + dubVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.n0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - an.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(xa1Var, (Property<xa1, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(ti9Var, (Property<ti9, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(vw3Var, (Property<vw3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.m1;
        if (imageView2 != null) {
        }
        if (this.v0.c()) {
        }
        if (bvdVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.O != 0.0f || this.M < 1.0f || this.G2;
        if (z == this.F2) {
            return;
        }
        ze6 ze6Var = this.H;
        if (ze6Var != null) {
            ze6Var.b(!z);
        }
        this.F2 = z;
    }

    public final void m0(boolean z) {
        stb stbVar;
        byte b = this.j0;
        mp2 mp2Var = this.M0;
        boolean z2 = false;
        i0(b == 0 && this.S1 == 1 && !mp2Var.e && !H(), z);
        bub bubVar = this.E0;
        boolean i = bubVar.i();
        np2 np2Var = this.K0;
        np2Var.setSelected(i);
        c0(this.r0, mp2Var == null || !mp2Var.e, z);
        c0(this.I0, (this.e2 || this.S1 == -1 || this.j0 != 0 || this.c2 == null || mp2Var.e || H()) ? false : true, z);
        c0(this.J0, (this.e2 || this.S1 == -1 || this.j0 != 0 || (stbVar = this.F0) == null || !stbVar.a || mp2Var.e || bubVar.i()) ? false : true, z);
        c0(np2Var, (this.e2 || this.S1 == -1 || this.j0 != 0 || mp2Var.e) ? false : true, z);
        c0(this.L0, mp2Var.e, z);
        this.S0.e(z, bubVar.i() ? bubVar.getFilledProgress() : 0.0f);
        boolean z3 = mp2Var.e;
        ls5 ls5Var = this.r1;
        if (z3) {
            ls5Var.y();
        } else {
            ls5Var.f(true);
        }
        f(this.e2, z);
        an.U3(this.W0, this.S1 == -1 && this.j0 == 0, true);
        if (this.S1 == -1 && this.j0 == 0) {
            z2 = true;
        }
        an.U3(this.V0, z2, true);
    }

    public final void n() {
        if (this.x2 < 0) {
            this.x2 = wp7.g1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add(CallAudioDevice.NAME_AUTO);
            this.y2.add("on");
            float f = wp7.g1().getFloat("frontflash_warmth", 0.9f);
            ft4 ft4Var = this.s;
            ft4Var.o = f;
            ft4Var.n = ft4.f(f);
            ft4Var.g();
            ft4Var.p = wp7.g1().getFloat("frontflash_intensity", 1.0f);
            ft4Var.i();
        }
    }

    public final void n0() {
        ewd ewdVar = this.L0;
        ewdVar.setTranslationX(-0.0f);
        float alpha = (ewdVar.getAlpha() * an.M(46.0f)) + 0.0f;
        fwd fwdVar = this.J0;
        fwdVar.setTranslationX(-alpha);
        float alpha2 = (fwdVar.getAlpha() * an.M(46.0f)) + alpha;
        np2 np2Var = this.K0;
        np2Var.setTranslationX(-alpha2);
        float alpha3 = (np2Var.getAlpha() * an.M(46.0f)) + alpha2;
        ewd ewdVar2 = this.I0;
        ewdVar2.setTranslationX(-alpha3);
        float alpha4 = (ewdVar2.getAlpha() * an.M(46.0f)) + alpha3;
        dt4 dt4Var = this.r0;
        dt4Var.setTranslationX(0.0f);
        fy fyVar = this.M0.a;
        fyVar.setPadding((int) ((dt4Var.getAlpha() * an.M(46.0f)) + 0.0f + an.M(8.0f)), 0, (int) (alpha4 + an.M(8.0f)), 0);
        fyVar.invalidate();
    }

    public final void o() {
        stb stbVar = this.F0;
        if (stbVar == null || stbVar.getTextureView() == null) {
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
                f += an.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.g2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        qi9 qi9Var = this.l1;
        if (qi9Var != null) {
            int[] iArr = qi9Var.e;
            vqb vqbVar = this.O1;
            int i = 0;
            if (!z) {
                int i2 = (vqbVar == null || !vqbVar.y0) ? 0 : iArr[0] - 1;
                qi9Var.J(i2, false, true);
                this.l1.L(i2);
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (vqbVar != null && vqbVar.y0) {
                i = iArr[0];
            }
            qi9Var.L(i);
            qi9 qi9Var2 = this.l1;
            if (qi9Var2 != null) {
                qi9Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            qsb qsbVar = this.u0;
            if (qsbVar != null) {
                qsbVar.dismiss();
                this.u0 = null;
            }
            vqb vqbVar = this.O1;
            long j = 0;
            byte b = 0;
            if (vqbVar != null && !vqbVar.h) {
                if ((this.w && vqbVar.g) || vqbVar.b != 0) {
                    vqbVar.j = false;
                }
                vqbVar.i(false);
            }
            this.O1 = null;
            bge bgeVar = this.V;
            cub cubVar = this.b1;
            if (bgeVar == null || cubVar == null) {
                if (cubVar != null && !z) {
                    cubVar.set(null);
                }
                e(0.0f, z, new vsb(this, (byte) 7));
                boolean z2 = this.N;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.f1.b(false, true);
                }
                r35.a().c(this.D2);
                int i = this.c;
                q28.f(i).n(this, q28.H5);
                q28.f(i).n(this, q28.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            cke ckeVar = cubVar.H;
            if (ckeVar != null) {
                ckeVar.f0();
                cubVar.H.l0();
                cubVar.H = null;
            }
            cke ckeVar2 = cubVar.y;
            if (ckeVar2 != null) {
                j = ckeVar2.S();
                cubVar.y.f0();
                cubVar.y.l0();
                cubVar.y = null;
            }
            cke ckeVar3 = cubVar.e;
            if (ckeVar3 != null) {
                j = ckeVar3.S();
                cubVar.e.f0();
                cubVar.e.l0();
                cubVar.e = null;
            }
            bgeVar.a(Long.valueOf(j), new xsb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        vsb vsbVar = new vsb(this, (byte) 3);
        rtb rtbVar = this.z1;
        vqb vqbVar = this.O1;
        if (rtbVar == null || vqbVar == null) {
            vsbVar.run();
            return;
        }
        vqbVar.f();
        boolean l0 = rtbVar.l0();
        boolean z = rtbVar.s0.getPainting().E;
        Utilities.g.b(new hna(this, rtbVar, vqbVar.i0, vqbVar.j0, vqbVar, z, l0, vsbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.F0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.F0 = new stb(this, activity, wp7.g1().getBoolean("stories_camera", false));
        im9 im9Var = this.S0;
        if (im9Var != null) {
            im9Var.k0 = 0.0f;
            im9Var.l0.f(true, 0.0f);
        }
        this.F0.recordHevc = !this.E0.i();
        this.F0.setThumbDrawable(z());
        this.F0.initTexture();
        this.F0.setDelegate(new btb(this, b));
        c0(this.J0, this.F0.a && this.j0 == 0, true);
        this.K0.setTranslationX(this.F0.a ? 0.0f : an.M(46.0f));
        this.E0.setCameraView(this.F0);
        if (wp7.g1().getInt("storyhint2", 0) < 1) {
            this.a1.y();
            wp7.g1().edit().putInt("storyhint2", wp7.g1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!py3.g0(this.F0.getContext()) || !wp7.g1().getBoolean("dualcam", py3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && wp7.g1().getInt("storydualhint", 0) < 2) {
            this.p1.y();
        }
        ef1 ef1Var = this.G0;
        if (ef1Var == null) {
            ef1Var = new ef1(activity, new wsb(this, (byte) 4));
            this.G0 = ef1Var;
        }
        ef1Var.a(this.F0);
        aba abaVar = this.H0;
        if (abaVar != null) {
            bub bubVar = this.E0;
            Object blurRenderNode = bubVar.getBlurRenderNode();
            abaVar.J = bubVar;
            abaVar.K = blurRenderNode;
            abaVar.invalidate();
        }
    }

    public final boolean q0() {
        stb stbVar;
        if ((!this.T1 && !this.U1) || (stbVar = this.F0) == null || !stbVar.isFrontface()) {
            return false;
        }
        int i = this.x2;
        return i == 2 || (i == 1 && this.g2);
    }

    public final void r() {
        vqb vqbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 != null || (vqbVar = this.O1) == null) {
            return;
        }
        boolean z = vqbVar.K;
        byte b = 1;
        cub cubVar = this.b1;
        byte b2 = 0;
        if (z) {
            bitmap = null;
        } else {
            if (vqbVar.Z0 == null) {
                q = cubVar.getPhotoBitmap();
            } else {
                btb btbVar = new btb(this, (byte) 4);
                Point point = an.q;
                q = vqb.q(btbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.O1.K) {
            zhe textureView = cubVar.getTextureView();
            int orientation = cubVar.getOrientation();
            vqb vqbVar2 = this.O1;
            so8 so8Var = new so8(this.b, textureView, bitmap, null, orientation, vqbVar2 != null ? vqbVar2.a1 : null, null, 0, false, false, this.v0, this.a);
            this.F1 = so8Var;
            this.r.addView(so8Var);
            qo8 qo8Var = this.G1;
            if (qo8Var != null) {
                qo8Var.setFilterView(this.F1);
            }
            TextureView myTextureView = this.F1.getMyTextureView();
            this.H1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            cubVar.o(this.H1, this.F1);
            TextureView textureView2 = this.H1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.H1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            io8 blurControl = this.F1.getBlurControl();
            this.I1 = blurControl;
            aub aubVar = this.l0;
            if (blurControl != null) {
                aubVar.addView(blurControl);
            }
            ko8 curveControl = this.F1.getCurveControl();
            this.J1 = curveControl;
            if (curveControl != null) {
                aubVar.addView(curveControl);
            }
            V();
            this.F1.getDoneTextView().setOnClickListener(new dtb(this, b2));
            this.F1.getCancelTextView().setOnClickListener(new dtb(this, b));
            this.F1.getToolsView().setVisibility(8);
            this.F1.getToolsView().setAlpha(0.0f);
            this.F1.getToolsView().setTranslationY(an.M(186.0f));
            this.F1.m0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        j35 j35Var = this.Q0;
        bub bubVar = this.E0;
        if (j35Var != null) {
            boolean z2 = bubVar != null && bubVar.i();
            j35 j35Var2 = this.Q0;
            if (z2 == j35Var2.T) {
                return;
            } else {
                j35Var = j35Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (j35Var != null) {
            v();
        }
        j35 j35Var3 = new j35(this, this.c, this.b, this.a, this.q2, z, !z, bubVar != null && bubVar.i());
        this.Q0 = j35Var3;
        j35Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(bubVar.i());
        this.Q0.setMaxCount(Math.min(10, ip2.b() - bubVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new vsb(this, (byte) 16));
        byte b = 2;
        this.Q0.setOnSelectListener(new zs2(this, z, b));
        this.Q0.setOnSelectMultipleListener(new ou6(this, b));
        uh6 uh6Var = this.p2;
        if (uh6Var != null) {
            o52 o52Var = this.Q0.e;
            o52Var.B = uh6Var;
            o52Var.k0();
        }
        this.n.addView(this.Q0, hyg.e(-1, -1, q28.D1));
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
        vqb vqbVar;
        cub cubVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ar9 renderView;
        aub aubVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.z1 != null) {
            return;
        }
        cub cubVar2 = this.b1;
        Pair<Integer, Integer> paintSize = cubVar2.getPaintSize();
        vqb vqbVar2 = this.O1;
        Bitmap decodeFile = (vqbVar2 == null || !(vqbVar2.c || vqbVar2.g || this.L1 != null) || (file2 = vqbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        vqb vqbVar3 = this.O1;
        boolean z6 = false;
        if (vqbVar3 == null || (!(vqbVar3.c || vqbVar3.g || this.L1 != null) || (file = vqbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                aub aubVar2 = this.l0;
                int measuredWidth = aubVar2.getMeasuredWidth();
                int measuredHeight = aubVar2.getMeasuredHeight();
                vqbVar = this.O1;
                if (vqbVar != null || vqbVar.M) {
                    cubVar = cubVar2;
                    z2 = false;
                } else {
                    cubVar = cubVar2;
                    z2 = true;
                }
                File file3 = vqbVar != null ? null : vqbVar.L;
                if (vqbVar == null && vqbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (vqbVar != null || vqbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = cubVar.getOrientation();
                vqb vqbVar4 = this.O1;
                ArrayList arrayList = vqbVar4 != null ? vqbVar4.T0 : null;
                x07 x07Var = new x07();
                e30 e30Var = this.w0;
                cub cubVar3 = this.b1;
                Activity activity = this.b;
                boolean z7 = z4;
                rtb rtbVar = new rtb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, vqbVar4, measuredWidth, measuredHeight, x07Var, this.v0, this.a, e30Var, cubVar3);
                this.z1 = rtbVar;
                vqb vqbVar5 = this.O1;
                rtbVar.setHasAudio(vqbVar5 == null && vqbVar5.y != null);
                this.z1.setBlurManager(this.v0);
                this.r.addView(this.z1);
                renderView = this.z1.getRenderView();
                this.A1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    aubVar = aubVar2;
                    aubVar.addView(this.A1);
                } else {
                    aubVar = aubVar2;
                }
                renderInputView = this.z1.getRenderInputView();
                this.B1 = renderInputView;
                if (renderInputView != null) {
                    aubVar.addView(renderInputView);
                }
                textDimView = this.z1.getTextDimView();
                this.C1 = textDimView;
                if (textDimView != null) {
                    aubVar.addView(textDimView);
                }
                entitiesView = this.z1.getEntitiesView();
                this.D1 = entitiesView;
                if (entitiesView != null) {
                    aubVar.addView(entitiesView);
                }
                selectionEntitiesView = this.z1.getSelectionEntitiesView();
                this.E1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    aubVar.addView(selectionEntitiesView);
                }
                V();
                this.z1.setOnDoneButtonClickedListener(new vsb(this, (byte) 13));
                this.z1.setOnCancelButtonClickedListener(new vsb(this, (byte) 14));
                rtb rtbVar2 = this.z1;
                rtbVar2.v0.setVisibility(0);
                rtbVar2.s0.setVisibility(0);
                rtbVar2.t0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        aub aubVar22 = this.l0;
        int measuredWidth2 = aubVar22.getMeasuredWidth();
        int measuredHeight2 = aubVar22.getMeasuredHeight();
        vqbVar = this.O1;
        if (vqbVar != null) {
        }
        cubVar = cubVar2;
        z2 = false;
        if (vqbVar != null) {
        }
        if (vqbVar == null) {
        }
        z3 = false;
        if (vqbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = cubVar.getOrientation();
        vqb vqbVar42 = this.O1;
        ArrayList arrayList2 = vqbVar42 != null ? vqbVar42.T0 : null;
        x07 x07Var2 = new x07();
        e30 e30Var2 = this.w0;
        cub cubVar32 = this.b1;
        Activity activity2 = this.b;
        boolean z72 = z4;
        rtb rtbVar3 = new rtb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, vqbVar42, measuredWidth2, measuredHeight2, x07Var2, this.v0, this.a, e30Var2, cubVar32);
        this.z1 = rtbVar3;
        vqb vqbVar52 = this.O1;
        rtbVar3.setHasAudio(vqbVar52 == null && vqbVar52.y != null);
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
        this.z1.setOnDoneButtonClickedListener(new vsb(this, (byte) 13));
        this.z1.setOnCancelButtonClickedListener(new vsb(this, (byte) 14));
        rtb rtbVar22 = this.z1;
        rtbVar22.v0.setVisibility(0);
        rtbVar22.s0.setVisibility(0);
        rtbVar22.t0.setVisibility(0);
    }

    public final void u(boolean z) {
        ef1 ef1Var = this.G0;
        if (ef1Var != null) {
            ef1Var.f = null;
            Utilities.e.a((af9) ef1Var.h);
            this.G0 = null;
            bub bubVar = this.E0;
            if (bubVar != null) {
                bubVar.c.b(null);
            }
        }
        aba abaVar = this.H0;
        if (abaVar != null) {
            abaVar.J = null;
            abaVar.K = null;
            abaVar.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new vsb(this, (byte) 9));
                return;
            }
            b0(new vsb(this, (byte) 10));
            this.F0.destroy(true, null);
            an.F2(this.F0);
            bub bubVar2 = this.E0;
            if (bubVar2 != null) {
                bubVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        j35 j35Var = this.Q0;
        if (j35Var == null) {
            return;
        }
        this.n.removeView(j35Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        a8b a8bVar = this.s2;
        if (a8bVar != null) {
            a8bVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        so8 so8Var = this.F1;
        if (so8Var == null) {
            return;
        }
        so8Var.b();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        aub aubVar = this.l0;
        if (textureView != null) {
            aubVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        io8 io8Var = this.I1;
        if (io8Var != null) {
            aubVar.removeView(io8Var);
            this.I1 = null;
        }
        ko8 ko8Var = this.J1;
        if (ko8Var != null) {
            aubVar.removeView(ko8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        rtb rtbVar = this.z1;
        if (rtbVar != null) {
            rtbVar.v0.removeAllViews();
            rtb rtbVar2 = this.z1;
            df1 df1Var = rtbVar2.Q1;
            if (df1Var != null) {
                df1Var.b.e();
                ef1 ef1Var = df1Var.c;
                if (ef1Var != null) {
                    ef1Var.e();
                    df1Var.c = null;
                }
            }
            rtbVar2.s0.h();
            rtbVar2.v0.setVisibility(8);
            rtbVar2.u0.setVisibility(8);
            rtbVar2.i0.postRunnable(new i07((byte) 10));
            ic8 ic8Var = rtbVar2.U1;
            if (ic8Var != null) {
                ic8Var.dismiss();
            }
            dr2 dr2Var = rtbVar2.z1;
            if (dr2Var != null) {
                dr2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            ar9 ar9Var = this.A1;
            aub aubVar = this.l0;
            if (ar9Var != null) {
                aubVar.removeView(ar9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                aubVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                aubVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                aubVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                aubVar.removeView(view4);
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
