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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class seb implements kp7 {
    public static seb H2;
    public hm2 A0;
    public View A1;
    public final ndb A2;
    public final geb B0;
    public View B1;
    public boolean B2;
    public xdb C0;
    public kb8 C1;
    public boolean C2;
    public d19 D0;
    public final jb8 D1;
    public boolean D2;
    public final b46 E;
    public final ww9 E0;
    public TextureView E1;
    public ceb E2;
    public ValueAnimator F;
    public final owb F0;
    public bb8 F1;
    public float F2;
    public neb G;
    public final pwb G0;
    public db8 G1;
    public ValueAnimator G2;
    public float H;
    public final mm2 H0;
    public File H1;
    public final RectF I;
    public final owb I0;
    public ArrayList I1;
    public float J;
    public final lm2 J0;
    public ArrayList J1;
    public boolean K;
    public final tjc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public zab L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public jv4 N0;
    public long N1;
    public long O;
    public cs3 O0;
    public boolean O1;
    public boolean P;
    public final k89 P0;
    public int P1;
    public final qo Q;
    public final c61 Q0;
    public boolean Q1;
    public Runnable R;
    public final pdb R0;
    public boolean R1;
    public ofc S;
    public final tl4 S0;
    public boolean S1;
    public int T;
    public final tl4 T0;
    public boolean T1;
    public int U;
    public final ai5 U0;
    public float U1;
    public int V;
    public final ai5 V0;
    public int V1;
    public boolean W;
    public final a7d W0;
    public boolean W1;
    public boolean X;
    public final ei5 X0;
    public boolean X1;
    public boolean Y;
    public final heb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final f73 a;
    public int a0;
    public final mvb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final kjc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final wo8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final ieb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final odb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final mr3 f1;
    public Runnable f2;
    public byte g0;
    public q49 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final t49 h1;
    public wbb h2;
    public final feb i0;
    public q49 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final b91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final ei5 l1;
    public boolean l2;
    public final ebb m0;
    public final ei5 m1;
    public u66 m2;
    public final reb n;
    public final FrameLayout n0;
    public final ei5 n1;
    public bq6 n2;
    public final tl4 o0;
    public final ei5 o1;
    public ValueAnimator o2;
    public final a5a p0;
    public final xo8 p1;
    public qsa p2;
    public final yoa q0;
    public final k8c q1;
    public Boolean q2;
    public final keb r;
    public wcb r0;
    public zc1 r1;
    public edb r2;
    public final vl4 s;
    public final tm0 s0;
    public deb s1;
    public AnimatorSet s2;
    public final n10 t0;
    public eeb t1;
    public boolean t2;
    public final fi9 u0;
    public final mvb u1;
    public int u2;
    public boolean v0;
    public final c61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public wdb w1;
    public oeb w2;
    public long x;
    public String x0;
    public hd9 x1;
    public boolean x2;
    public jeb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public bdb y2;
    public ucb z0;
    public View z1;
    public om3 z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [ndb] */
    public seb(Activity activity, int i) {
        f73 f73Var = new f73();
        this.a = f73Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new qo((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new ucb();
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
        sdb sdbVar = new sdb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new qv4() { // from class: ndb
            @Override // qv4
            public final void a(nv4 nv4Var, int[] iArr) {
                k89 k89Var = seb.this.P0;
                if (k89Var != null) {
                    k89Var.h();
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
        hm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        reb rebVar = new reb(this, activity);
        this.n = rebVar;
        byte b = 7;
        idb idbVar = new idb(this, b);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(rebVar, idbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        vl4 vl4Var = new vl4(activity, windowManager, this.n, layoutParams);
        this.s = vl4Var;
        vl4Var.a(new aeb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        reb rebVar2 = this.n;
        keb kebVar = new keb(this, activity);
        this.r = kebVar;
        rebVar2.addView(kebVar);
        keb kebVar2 = this.r;
        feb febVar = new feb(this, activity);
        this.i0 = febVar;
        kebVar2.addView(febVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new tm0(this.i0);
        this.t0 = new n10();
        keb kebVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        kebVar3.addView(frameLayout);
        keb kebVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        kebVar4.addView(frameLayout2);
        keb kebVar5 = this.r;
        ebb ebbVar = new ebb((byte) 1, activity, this);
        this.m0 = ebbVar;
        kebVar5.addView(ebbVar);
        byte b2 = 8;
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        keb kebVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        kebVar6.addView(frameLayout3);
        v31.a(this.n, new oz((byte) 15));
        geb gebVar = new geb(this, activity, this.s0, this.r, f73Var);
        this.B0 = gebVar;
        reb rebVar3 = this.n;
        Objects.requireNonNull(rebVar3);
        byte b3 = 6;
        gebVar.setCancelGestures(new bab(rebVar3, b3));
        this.B0.setResetState(new bdb(this, (byte) 22));
        this.i0.addView(this.B0, dve.e(-1, -1, op7.D1));
        this.B0.setOnClickListener(new cdb(this, (byte) 14));
        feb febVar2 = this.i0;
        boolean z = this.K;
        febVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        feb febVar3 = this.i0;
        float L = hm.L(12.0f);
        yj yjVar = blc.a;
        febVar3.setOutlineProvider(new zkc(0, L));
        this.i0.setClipToOutline(true);
        bdb bdbVar = new bdb(this, (byte) 23);
        jb8 jb8Var = new jb8(activity);
        jb8Var.a = new TextPaint(1);
        jb8Var.b = new TextPaint(1);
        r53 r53Var = r53.h;
        jb8Var.s = new mn(jb8Var, 0L, 350L, r53Var);
        jb8Var.J = new z48(jb8Var, (byte) 9);
        jb8Var.y = bdbVar;
        this.D1 = jb8Var;
        heb hebVar = new heb(this, activity, this.s0, this.t0);
        this.Y0 = hebVar;
        hebVar.setCollageView(this.B0);
        heb hebVar2 = this.Y0;
        hebVar2.w = new bdb(this, (byte) 24);
        hebVar2.setOnTapListener(new bdb(this, (byte) 25));
        this.Y0.setVisibility(8);
        heb hebVar3 = this.Y0;
        hebVar3.O = new bdb(this, (byte) 26);
        this.i0.addView(hebVar3, dve.e(-1, -1, op7.D1));
        this.i0.addView(this.D1, dve.e(-1, -1, op7.D1));
        reb rebVar4 = this.n;
        ieb iebVar = new ieb(this, activity, rebVar4, rebVar4, this.r, f73Var, this.s0);
        this.d1 = iebVar;
        iebVar.setAccount(i);
        this.d1.setUiBlurBitmap(new vpa((byte) 10));
        v31.a(this.m0, new s20(this, (byte) 21));
        this.d1.setOnHeightUpdate(new ddb(this, (byte) 14));
        byte b4 = 5;
        this.d1.setOnPeriodUpdate(new ddb(this, b4));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new ddb(this, b3));
        this.d1.setOnKeyboardOpen(new ddb(this, b));
        fi9 fi9Var = new fi9((byte) 12, activity, this);
        this.u0 = fi9Var;
        this.r.addView(fi9Var);
        mvb mvbVar = new mvb(activity, this.r, this.i0, f73Var, this.s0);
        this.a1 = mvbVar;
        mvbVar.setOnTimelineClick(new bdb(this, (byte) 18));
        this.a1.setOnHeightChange(new bdb(this, (byte) 19));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, dve.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        kjc kjcVar = new kjc(activity);
        this.b1 = kjcVar;
        kjcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, dve.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, dve.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, dve.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        mvb mvbVar2 = new mvb(activity, this.r, this.i0, f73Var, this.s0);
        this.u1 = mvbVar2;
        mvbVar2.Y0 = true;
        mvbVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, dve.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        odb odbVar = new odb(this, activity, f73Var, this.s0);
        this.e1 = odbVar;
        odbVar.setVisibility(8);
        this.m0.addView(this.e1, dve.e(-1, -2, 85));
        tl4 tl4Var = new tl4(activity);
        this.o0 = tl4Var;
        tl4Var.setContentDescription(nd6.M0(2131754874, null));
        tl4 tl4Var2 = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        tl4Var2.setScaleType(scaleType);
        this.o0.setImageResource(R.drawable.msg_photo_back);
        tl4 tl4Var3 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        tl4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(brb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new cdb(this, (byte) 3));
        this.j0.addView(this.o0, dve.e(56, 56, 51));
        this.s.a(this.o0);
        a5a a5aVar = new a5a(activity, i);
        this.p0 = a5aVar;
        a5aVar.a(false, false);
        this.p0.setOnClickListener(new y09(this, activity, (byte) 26));
        this.j0.addView(this.p0, dve.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        yoa yoaVar = new yoa(activity);
        this.q0 = yoaVar;
        yoaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(hm.o());
        this.q0.l(nd6.M0(2131746048, null), false);
        this.q0.getPaint().setShadowLayer(hm.N(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(hm.L(144.0f));
        this.j0.addView(this.q0, dve.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, dve.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        ddb ddbVar = new ddb(this, b2);
        reb rebVar5 = this.n;
        mr3 mr3Var = new mr3(activity);
        mr3Var.x = true;
        mr3Var.y = true;
        mr3Var.h = ddbVar;
        mr3Var.a = i;
        mr3Var.b = rebVar5;
        mr3Var.setScaleType(scaleType);
        mr3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        mr3Var.setBackground(brb.f0(553648127, 1, -1));
        mr3Var.setVisibility(8);
        mr3Var.setAlpha(0.0f);
        mr3Var.setOnClickListener(new jg3(mr3Var, b4));
        mr3Var.f = new kj2(hm.L(18.0f), hm.L(2.0f), -1);
        mr3Var.d();
        this.f1 = mr3Var;
        ei5 ei5Var = new ei5(activity, 1);
        ei5Var.o(1.0f, -71.0f);
        ei5Var.d = 2000L;
        ei5Var.V = false;
        ei5Var.I.r(true, false);
        this.l1 = ei5Var;
        ei5Var.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        this.j0.addView(this.l1, dve.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        t49 t49Var = new t49(activity);
        this.h1 = t49Var;
        t49Var.setScaleType(scaleType);
        t49 t49Var2 = this.h1;
        zab zabVar = this.L1;
        t49Var2.setImageResource((zabVar == null || !zabVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(brb.f0(553648127, 1, -1));
        byte b5 = 4;
        this.h1.setOnClickListener(new cdb(this, b5));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        b91 b91Var = new b91(activity);
        this.k1 = b91Var;
        b91Var.setBackground(brb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new cdb(this, (byte) 5));
        this.k0.addView(this.k1, dve.r(46, 56, 53));
        this.k0.addView(this.h1, dve.r(46, 56, 53));
        this.k0.addView(this.f1, dve.e(46, 56, 53));
        owb owbVar = new owb(activity);
        this.F0 = owbVar;
        owbVar.setBackground(brb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new cdb(this, (byte) 6));
        this.F0.setOnLongClickListener(new zt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, dve.e(56, 56, 53));
        pwb pwbVar = new pwb(activity);
        this.G0 = pwbVar;
        pwbVar.setContentDescription(nd6.M0(2131754882, null));
        this.G0.setOnClickListener(new cdb(this, (byte) 7));
        boolean g0 = jt3.g0(activity);
        this.G0.setVisibility(g0 ? 0 : 8);
        this.G0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, dve.e(56, 56, 53));
        mm2 mm2Var = new mm2(activity);
        this.H0 = mm2Var;
        mm2Var.setContentDescription(nd6.M0(2131754891, null));
        this.H0.setBackground(brb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (hm2) hm2.a().get(6);
        }
        this.H0.setOnClickListener(new cdb(this, b2));
        this.H0.a(new im2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, dve.e(56, 56, 53));
        owb owbVar2 = new owb(activity);
        this.I0 = owbVar2;
        owbVar2.setContentDescription(nd6.M0(2131754890, null));
        this.I0.setBackground(brb.f0(553648127, 1, -1));
        this.I0.a(new im2(new hm2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new cdb(this, (byte) 9));
        this.s.a(this.I0);
        this.j0.addView(this.I0, dve.e(56, 56, 53));
        lm2 lm2Var = new lm2(activity, this.s);
        this.J0 = lm2Var;
        lm2Var.a.x0(6);
        this.J0.setSelected((hm2) null);
        this.J0.setOnLayoutClick(new ddb(this, (byte) 9));
        this.j0.addView(this.J0, dve.e(-1, 56, 53));
        ei5 ei5Var2 = new ei5(activity, 1);
        ei5Var2.o(1.0f, -20.0f);
        ei5Var2.d = 5000L;
        ei5Var2.j(true);
        ei5Var2.u(nd6.M0(2131744338, null));
        ei5Var2.r0 = new jva(b5);
        this.m1 = ei5Var2;
        ei5Var2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        this.j0.addView(this.m1, dve.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ei5 ei5Var3 = new ei5(activity, 2);
        ei5Var3.o(0.0f, 28.0f);
        ei5Var3.d = 5000L;
        ei5Var3.q(true);
        this.n1 = ei5Var3;
        this.j0.addView(ei5Var3, dve.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ei5 ei5Var4 = new ei5(activity, 1);
        ei5Var4.o(1.0f, -20.0f);
        ei5Var4.d = 5000L;
        ei5Var4.u(nd6.M0(2131744326, null));
        this.o1 = ei5Var4;
        ei5Var4.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        this.j0.addView(this.o1, dve.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        tjc tjcVar = new tjc(activity);
        Paint paint = new Paint(1);
        tjcVar.a = paint;
        Paint paint2 = new Paint(1);
        tjcVar.b = paint2;
        tjcVar.e = new mn(tjcVar, 0L, 250L, r53Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        io ioVar = new io(false, true, true);
        tjcVar.c = ioVar;
        ioVar.n(0.3f, 250L, r53Var);
        ioVar.w(hm.L(13.0f));
        ioVar.u(-1);
        ioVar.x(hm.o());
        ioVar.setCallback(tjcVar);
        ioVar.b = 1;
        tjcVar.a(0L, false);
        this.K0 = tjcVar;
        i0(false, false);
        this.j0.addView(this.K0, dve.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R();
        k89 k89Var = new k89(activity);
        this.P0 = k89Var;
        k89Var.setDelegate(sdbVar);
        k89 k89Var2 = this.P0;
        boolean z2 = this.P1 == 1;
        k89Var2.o0 = -1.0f;
        k89Var2.p0 = z2;
        k89Var2.invalidate();
        this.l0.addView(this.P0, dve.e(-1, 100, 87));
        this.s.a(this.P0);
        this.P0.e(true, this.B0.i() ? this.B0.getFilledProgress() : 0.0f);
        c61 c61Var = new c61(f73Var, activity, true);
        this.Q0 = c61Var;
        c61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(nd6.M0(2131748510, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, dve.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new cdb(this, (byte) 10));
        ei5 ei5Var5 = new ei5(activity, 3);
        ei5Var5.q(true);
        ei5Var5.u(nd6.M0(2131744336, null));
        ei5Var5.h = hm.L(320.0f);
        ei5Var5.d = 5000L;
        ei5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = ei5Var5;
        this.l0.addView(ei5Var5, dve.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        a7d a7dVar = new a7d(activity);
        this.W0 = a7dVar;
        a7dVar.N = false;
        a7dVar.setAlpha(0.0f);
        this.l0.addView(this.W0, dve.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new idb(this, (byte) 8));
        a7d a7dVar2 = this.W0;
        this.U1 = 0.0f;
        a7dVar2.b(false, 0.0f);
        ww9 ww9Var = new ww9(activity, i, new bdb(this, (byte) 21));
        this.E0 = ww9Var;
        ww9Var.c = new ddb(this, (byte) 10);
        this.l0.addView(ww9Var, dve.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        pdb pdbVar = new pdb(this, activity);
        this.R0 = pdbVar;
        pdbVar.setOnSwitchModeListener(new ddb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new ddb(this, (byte) 12));
        this.n0.addView(this.R0, dve.e(-1, 48, 55));
        this.s.a(this.R0);
        tl4 tl4Var4 = new tl4(activity);
        this.S0 = tl4Var4;
        tl4Var4.setContentDescription(nd6.M0(2131754747, null));
        this.S0.setImageResource(R.drawable.stream_flip);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(brb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, dve.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new cdb(this, (byte) 11));
        tl4 tl4Var5 = new tl4(activity);
        this.T0 = tl4Var5;
        tl4Var5.setContentDescription(nd6.M0(2131748512, null));
        this.T0.setImageResource(R.drawable.stream_settings);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(brb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, dve.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new cdb(this, (byte) 12));
        ai5 ai5Var = new ai5(activity);
        this.U0 = ai5Var;
        this.n0.addView(ai5Var, dve.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        ai5 ai5Var2 = new ai5(activity);
        this.V0 = ai5Var2;
        ai5Var2.a.t(nd6.M0(2131744325, null), false, true);
        ai5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, dve.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        c61 c61Var2 = new c61(f73Var, activity, true);
        c61Var2.setRoundRadius(24);
        this.v1 = c61Var2;
        c61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(nd6.M0(2131744311, null), false, true);
        this.v1.setOnClickListener(new cdb(this, (byte) 13));
        this.n0.addView(this.v1, dve.d(-1, 48.0f, op7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        wo8 wo8Var = new wo8(activity);
        wo8Var.b = new ArrayList();
        wo8Var.e = true;
        wo8Var.h = true;
        View view = new View(activity);
        wo8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        wo8Var.addView(view, dve.e(-1, -1, op7.D1));
        wo8Var.a(0, R.drawable.media_draw, nd6.M0(2131754809, null));
        wo8Var.a(2, R.drawable.msg_photo_sticker, nd6.M0(2131754751, null));
        wo8Var.a(1, R.drawable.msg_photo_text2, nd6.M0(2131754802, null));
        wo8Var.a(3, R.drawable.media_crop, nd6.M0(2131751632, null));
        wo8Var.a(4, R.drawable.msg_photo_settings, nd6.M0(2131754806, null));
        String M0 = nd6.M0(2131745336, null);
        wo8Var.d = M0;
        wo8Var.e = true;
        vo8 vo8Var = new vo8(wo8Var, activity, M0, true);
        wo8Var.c = vo8Var;
        vo8Var.setContentDescription(nd6.M0(2131745336, null));
        wo8Var.addView(wo8Var.c, dve.c(-2.0f, -2));
        wo8Var.e();
        this.c1 = wo8Var;
        wo8Var.setVisibility(8);
        this.c1.setOnClickListener(new ddb(this, (byte) 13));
        this.n0.addView(this.c1, dve.e(-1, 52, 23));
        k8c k8cVar = new k8c(activity);
        this.q1 = k8cVar;
        k8cVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, dve.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        xo8 xo8Var = new xo8(activity, i, f73Var);
        this.p1 = xo8Var;
        this.i0.addView(xo8Var, dve.e(-1, -1, op7.D1));
        m0(false);
    }

    public static seb D(Activity activity, int i) {
        seb sebVar = H2;
        if (sebVar != null && (sebVar.b != activity || sebVar.c != i)) {
            sebVar.p(false);
            sebVar = null;
            H2 = null;
        }
        if (sebVar != null) {
            return sebVar;
        }
        seb sebVar2 = new seb(activity, i);
        H2 = sebVar2;
        return sebVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = b10.e(context, R.drawable.story_camera);
        int L = hm.L(35.0f);
        int i = -L;
        e.setBounds(i / 4, i, (L / 4) * 3, 0);
        spannableString.setSpan(new beb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        seb sebVar = H2;
        if (sebVar != null) {
            sebVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        zab zabVar = this.L1;
        if (zabVar != null) {
            return zabVar.r();
        }
        return 1;
    }

    public final String B() {
        xdb xdbVar = this.C0;
        if (xdbVar == null || xdbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.C0.isFrontface() || this.C0.getCameraSession().hasFlashModes()) {
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.v2.get(this.u2);
    }

    public final cs3 C() {
        if (this.O0 == null) {
            cs3 cs3Var = new cs3(this.b);
            this.O0 = cs3Var;
            this.l0.addView(cs3Var, dve.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        xdb xdbVar = this.C0;
        if (xdbVar == null || xdbVar.getCameraSession() == null) {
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
            q49 q49Var = new q49(R.raw.sun_outline, hm.L(28.0f), hm.L(28.0f), true, null);
            this.i1 = q49Var;
            q49Var.h = true;
            zab zabVar = this.L1;
            byte b = 0;
            if (zabVar == null || !zabVar.y0) {
                q49Var.K(0);
                this.i1.H(0);
            } else {
                q49Var.H(35);
                this.i1.K(36);
            }
            this.i1.a0 = true;
            int v0 = brb.v0(brb.J9, this.a);
            this.i1.L(v0, "Sunny");
            this.i1.L(v0, "Path 6");
            this.i1.L(v0, "Path");
            this.i1.L(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(brb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new cdb(this, b));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, dve.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        wdb wdbVar = this.w1;
        if (wdbVar == null) {
            return;
        }
        this.w2 = null;
        wdbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-hm.L(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(hm.L(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-hm.L(32.0f));
        this.w1.setVisibility(8);
    }

    public final boolean H() {
        return !this.b2 && (this.B0.i() ? this.B0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        jv4 jv4Var;
        if (this.X || (jv4Var = this.N0) == null) {
            return false;
        }
        return jv4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) hm.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + hm.m)));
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
        zab zabVar;
        zab zabVar2;
        c61 c61Var;
        yoa yoaVar;
        int i2;
        char c;
        float L;
        ImageView imageView;
        zab zabVar3;
        zab zabVar4;
        zab zabVar5;
        zab zabVar6;
        xdb xdbVar;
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
        wo8 wo8Var = this.c1;
        if (wo8Var != null) {
            wo8Var.b(i == 1, z);
        }
        lm2 lm2Var = this.J0;
        i0(i == 0 && this.P1 == 1 && !lm2Var.e && !H(), z);
        if (i != 1) {
            this.b1.a(z);
        }
        c0(this.o0, !lm2Var.e, z);
        c0(this.F0, (this.b2 || i != 0 || lm2Var.e || this.Z1 == null || H()) ? false : true, z);
        boolean z2 = this.b2;
        geb gebVar = this.B0;
        c0(this.G0, (z2 || i != 0 || (xdbVar = this.C0) == null || !xdbVar.a || lm2Var.e || gebVar.i()) ? false : true, true);
        c0(this.H0, (this.b2 || i != 0 || lm2Var.e) ? false : true, z);
        m0(z);
        mr3 mr3Var = this.f1;
        b91 b91Var = this.k1;
        t49 t49Var = this.h1;
        mvb mvbVar = this.u1;
        mvb mvbVar2 = this.a1;
        c61 c61Var2 = this.v1;
        yoa yoaVar2 = this.q0;
        ieb iebVar = this.d1;
        ai5 ai5Var = this.V0;
        ai5 ai5Var2 = this.U0;
        ww9 ww9Var = this.E0;
        heb hebVar = this.Y0;
        ebb ebbVar = this.m0;
        pdb pdbVar = this.R0;
        k89 k89Var = this.P0;
        if (!z) {
            xdb xdbVar2 = this.C0;
            if (xdbVar2 != null) {
                xdbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            hebVar.setAlpha(((i != 1 || gebVar.i()) && i != 2) ? 0.0f : 1.0f);
            gebVar.setAlpha((i == 0 || (i == 1 && gebVar.i())) ? 1.0f : 0.0f);
            k89Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            k89Var.setTranslationY(i == 0 ? 0.0f : hm.L(16.0f));
            ww9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            pdbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            pdbVar.setTranslationY((i != 0 || H()) ? hm.L(16.0f) : 0.0f);
            ai5Var2.setAlpha((i == 0 && this.b2 && !H()) ? 1.0f : 0.0f);
            ai5Var.setAlpha((i == 0 && !this.b2 && H()) ? 0.6f : 0.0f);
            ebbVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            ebbVar.setTranslationY((i == 1 || i == 2) ? 0.0f : hm.L(12.0f));
            iebVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            t49Var.setAlpha((i == 1 && this.P1 == 1) ? 1.0f : 0.0f);
            b91Var.setAlpha((i != 1 || (this.P1 != 1 && ((zabVar2 = this.L1) == null || TextUtils.isEmpty(zabVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            mr3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.j1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (zabVar = this.L1) != null && zabVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            mvbVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            mvbVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            yoaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            c61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.j2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        xdb xdbVar3 = this.C0;
        if (xdbVar3 != null) {
            c61Var = c61Var2;
            yoaVar = yoaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(xdbVar3, (Property<xdb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            c61Var = c61Var2;
            yoaVar = yoaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || gebVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(hebVar, (Property<heb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && gebVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(gebVar, (Property<geb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(k89Var, (Property<k89, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : hm.L(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(k89Var, (Property<k89, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ww9Var, (Property<ww9, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(pdbVar, (Property<pdb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(pdbVar, (Property<pdb, Float>) property2, (i != 0 || H()) ? hm.L(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ai5Var2, (Property<ai5, Float>) property, (i == 0 && this.b2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ai5Var, (Property<ai5, Float>) property, (i == 0 && !this.b2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ebbVar, (Property<ebb, Float>) property, ((i == 1 && ((zabVar6 = this.L1) == null || zabVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((zabVar5 = this.L1) == null || zabVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                L = hm.L(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(ebbVar, (Property<ebb, Float>) property2, L));
                arrayList.add(ObjectAnimator.ofFloat(iebVar, (Property<ieb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(yoaVar, (Property<yoa, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(c61Var, (Property<c61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(mvbVar2, (Property<mvb, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(mvbVar, (Property<mvb, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(t49Var, (Property<t49, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b91Var, (Property<b91, Float>) property, (i == 1 || (this.P1 != 1 && ((zabVar4 = this.L1) == null || TextUtils.isEmpty(zabVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.j1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (zabVar3 = this.L1) != null && zabVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<a7d, Float>) property, 0.0f));
                this.j2.playTogether(arrayList);
                this.j2.addListener(new tdb(this, b, i));
                this.j2.setDuration(460L);
                this.j2.setInterpolator(r53.h);
                this.j2.start();
            }
        }
        L = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ebbVar, (Property<ebb, Float>) property2, L));
        arrayList.add(ObjectAnimator.ofFloat(iebVar, (Property<ieb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(yoaVar, (Property<yoa, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(c61Var, (Property<c61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(mvbVar2, (Property<mvb, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(mvbVar, (Property<mvb, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(t49Var, (Property<t49, Float>) property, (i == 1 || this.P1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(b91Var, (Property<b91, Float>) property, (i == 1 || (this.P1 != 1 && ((zabVar4 = this.L1) == null || TextUtils.isEmpty(zabVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.j1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.W0, (Property<a7d, Float>) property, 0.0f));
        this.j2.playTogether(arrayList);
        this.j2.addListener(new tdb(this, b, i));
        this.j2.setDuration(460L);
        this.j2.setInterpolator(r53.h);
        this.j2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.T1 || this.L1 == null) {
            return;
        }
        wbb wbbVar = this.h2;
        if (wbbVar != null) {
            hm.r(wbbVar);
        }
        this.i2 = true;
        this.T1 = true;
        this.h2 = new wbb((Object) this, (Object) runnable, (byte) 1);
        heb hebVar = this.Y0;
        hebVar.setAlpha(0.0f);
        hebVar.setVisibility(0);
        hebVar.n(this.L1, this.h2, j);
        hebVar.q(this.L1, false);
        hm.d3(this.h2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        zab zabVar;
        zab zabVar2;
        zab zabVar3;
        wdb wdbVar;
        zab zabVar4;
        wdb wdbVar2;
        wdb wdbVar3;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ieb iebVar = this.d1;
            if (iebVar != null && iebVar.O1) {
                iebVar.N1 = false;
                iebVar.z(false, false);
                return false;
            }
            if (this.R1) {
                k89 k89Var = this.P0;
                if (k89Var.s0) {
                    k89Var.s0 = false;
                    k89Var.w0 = SystemClock.elapsedRealtime();
                    k89Var.v0 = true;
                    ((sdb) k89Var.a).e(false);
                    k89Var.K.c(false);
                    k89Var.L.c(false);
                    k89Var.M.c(false);
                    k89Var.invalidate();
                    return false;
                }
            } else if (!this.Q1 && !iebVar.p()) {
                odb odbVar = this.e1;
                if (odbVar.N) {
                    odbVar.d(false, true);
                    return false;
                }
                jv4 jv4Var = this.N0;
                if (jv4Var != null) {
                    r7 r7Var = jv4Var.H;
                    if (r7Var == null || !r7Var.w()) {
                        d(false);
                        this.n2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = r7Var.getSearchField();
                    if (jv4Var.w.c()) {
                        hm.t1(searchField);
                        return false;
                    }
                    jv4Var.y.D(r7Var.T(true));
                    return false;
                }
                if (this.h0 != 0 || (wdbVar3 = this.w1) == null || !wdbVar3.x0()) {
                    if (this.h0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.g0;
                    geb gebVar = this.B0;
                    if (b == 0) {
                        ArrayList arrayList = gebVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((qm2) obj).n != null) {
                                gebVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.g0 == 1 && (((zabVar2 = this.L1) == null || (!zabVar2.n && !zabVar2.u)) && !this.v0)) {
                        if (zabVar2 != null && zabVar2.g && ((wdbVar2 = this.w1) == null || !wdbVar2.r0())) {
                            zab zabVar5 = this.L1;
                            if (!zabVar5.j) {
                            }
                        }
                        wdb wdbVar4 = this.w1;
                        if (wdbVar4 == null || !wdbVar4.x0()) {
                            if (this.w0 == 0 && (((this.M1 && !gebVar.i() && (((wdbVar = this.w1) == null || !wdbVar.r0()) && ((zabVar4 = this.L1) == null || zabVar4.Z0 == null))) || !this.c1.h) && (((zabVar3 = this.L1) == null || !zabVar3.g || (!zabVar3.n && !zabVar3.u)) && !this.v0 && (zabVar3 == null || !zabVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.w0 != 0) {
                                p(true);
                                return false;
                            }
                            f73 f73Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f73Var, this.b);
                            String M0 = nd6.M0(2131751338, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            ieVar.U = nd6.M0(2131746973, null);
                            zab zabVar6 = this.L1;
                            if (zabVar6 != null && !zabVar6.g && !zabVar6.o) {
                                alertDialog$Builder.h(nd6.M0(zabVar6.c ? 2131744275 : 2131744107, null), new idb(this, (byte) 9));
                            }
                            zab zabVar7 = this.L1;
                            alertDialog$Builder.j(nd6.M0((zabVar7 == null || !zabVar7.c || zabVar7.g) ? 2131751339 : 2131744308, null), new idb(this, (byte) 10));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            ieVar.show();
                            View c = ieVar.c(-1);
                            if (c instanceof TextView) {
                                int i2 = brb.q7;
                                asb.X((TextView) c, i2, f73Var);
                                hg0 Y = brb.Y(co2.p(brb.v0(i2, f73Var), 51), 6, 6);
                                wrb g = asb.g(i2, 51);
                                c.setBackground(Y);
                                asb.j(c, Y, null, g, f73Var);
                            }
                        }
                    }
                    if (this.g0 != 2 || (zabVar = this.L1) == null || zabVar.b0) {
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
        k89 k89Var = this.P0;
        if (i == 0) {
            u(false);
            k89Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        ieb iebVar = this.d1;
        ebb ebbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            ebbVar.setVisibility(i2 == 1 ? 0 : 8);
            iebVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        kjc kjcVar = this.b1;
        heb hebVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            ebbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            hebVar.setVisibility(i2 == 2 ? 0 : 8);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.q0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            k8c k8cVar = this.q1;
            k8cVar.setAlpha(0.0f);
            k8cVar.setVisibility(8);
            kjcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        jb8 jb8Var = this.D1;
        if (i2 == 1) {
            zab zabVar = this.L1;
            if (zabVar == null || !zabVar.n) {
                t();
                G();
            }
            if (jb8Var != null) {
                jb8Var.setAllowTouch(false);
            }
            hebVar.x(2, false);
            hebVar.x(3, false);
            hebVar.x(4, false);
            hebVar.x(5, false);
            hebVar.x(7, false);
            zab zabVar2 = this.L1;
            j = 0;
            kjcVar.setVisibility((zabVar2 == null || zabVar2.h0 < 30000) ? 8 : 0);
            ebbVar.setAlpha(1.0f);
            ebbVar.setTranslationY(0.0f);
            zab zabVar3 = this.L1;
            iebVar.setVisibility((zabVar3 == null || zabVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            cs3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            ke3 ke3Var = C.h;
            if (ke3Var != null) {
                hm.r(ke3Var);
            }
            ke3 ke3Var2 = new ke3(C, (byte) 19);
            C.h = ke3Var2;
            hm.d3(ke3Var2, 3500L);
            k89Var.h();
        }
        this.W1 = false;
        if (jb8Var != null) {
            jb8Var.setAllowTouch(i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1));
        }
        if (iebVar != null) {
            iebVar.e0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            iu6.d0(i4).D(0);
            iu6.d0(i4).Y0(false, true, false, 0);
            iu6.d0(i4).Y0(false, true, false, 2);
            z8b P1 = ye7.t1(i4).P1();
            if (P1.Q == j) {
                P1.R();
            }
            ye7.t1(i4).P1().T();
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
        geb gebVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        zab zabVar;
        boolean z;
        String str2;
        bw5 bw5Var;
        boolean z2;
        zab zabVar2;
        boolean z3;
        CharSequence charSequence2;
        boolean z4;
        zab zabVar3;
        boolean z5;
        xy n;
        zab zabVar4;
        mhc textureView;
        zab zabVar5;
        geb gebVar2 = this.B0;
        if (i2 == 0) {
            a0(false);
            k89 k89Var = this.P0;
            k89Var.setVisibility(0);
            if (k89Var != null) {
                k89Var.g(false);
            }
            this.R0.setVisibility(0);
            a7d a7dVar = this.W0;
            a7dVar.setVisibility(0);
            a7dVar.setAlpha(0.0f);
            this.K0.a(0L, true);
            zab zabVar6 = this.L1;
            if (zabVar6 != null) {
                zabVar6.i(false);
                this.L1 = null;
            }
            if (gebVar2 != null) {
                gebVar2.b();
                k89Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new bdb(this, (byte) 11));
            cs3 cs3Var = this.O0;
            if (cs3Var != null) {
                cs3Var.setVisibility(8);
            }
            this.X0.f(true);
            ei5 ei5Var = this.m1;
            if (ei5Var != null) {
                ei5Var.f(true);
            }
        }
        mvb mvbVar = this.a1;
        ebb ebbVar = this.m0;
        t49 t49Var = this.h1;
        wo8 wo8Var = this.c1;
        heb hebVar = this.Y0;
        ieb iebVar = this.d1;
        yoa yoaVar = this.q0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            zab zabVar7 = i2 == 1 ? this.L1 : null;
            mr3 mr3Var = this.f1;
            mr3Var.setEntry(zabVar7);
            int i5 = this.P1;
            gebVar = gebVar2;
            b91 b91Var = this.k1;
            if (i5 == 1) {
                t49Var.setVisibility(0);
                zab zabVar8 = this.L1;
                f0(zabVar8 != null && zabVar8.Y, false);
                b91Var.setVisibility(0);
                hebVar.x(-9982, false);
                ((xh8) b91Var.c).a(hebVar.j(), false);
                yoaVar.setRightPadding(hm.L(144.0f));
                r8 = 0;
            } else {
                zab zabVar9 = this.L1;
                if (zabVar9 == null || TextUtils.isEmpty(zabVar9.y)) {
                    r8 = 0;
                    yoaVar.setRightPadding(hm.L(48.0f));
                } else {
                    t49Var.setVisibility(8);
                    r8 = 0;
                    b91Var.setVisibility(0);
                    ((xh8) b91Var.c).a(true, false);
                    yoaVar.setRightPadding(hm.L(48.0f));
                }
            }
            mr3Var.setVisibility(r8);
            zab zabVar10 = this.L1;
            if (zabVar10 == null || !zabVar10.u) {
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            wo8Var.setVisibility(r8);
            hebVar.setVisibility(r8);
            zab zabVar11 = this.L1;
            iebVar.setVisibility(((zabVar11 == null || zabVar11.J0 == 0) && this.w0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.Z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            zab zabVar12 = this.L1;
            layoutParams.bottomMargin = hm.L(((zabVar12 == null || zabVar12.J0 == 0) && this.w0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            ebbVar.setVisibility(0);
            ebbVar.clearFocus();
            zab zabVar13 = this.L1;
            iebVar.A(zabVar13 == null ? 86400 : zabVar13.I0, false);
            iebVar.setPeriodVisible(!ye7.t1(i4).N3() && ((zabVar = this.L1) == null || !zabVar.g));
            zab zabVar14 = this.L1;
            iebVar.setHasRoundVideo((zabVar14 == null || zabVar14.o0 == null) ? false : true);
            if (iebVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                zab zabVar15 = this.L1;
                if (zabVar15 == null || !zabVar15.n) {
                    i3 = i4;
                    charSequence = "";
                    iebVar.v(null, null);
                } else {
                    TLRPC.Peer peer = zabVar15.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = nec.r(ye7.t1(i4).Y1(Long.valueOf(peer.user_id)));
                        zab zabVar16 = this.L1;
                        append = new SpannableStringBuilder(s67.g6()).append((CharSequence) " ").append((CharSequence) r);
                        zabVar16.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat N0 = ye7.t1(i4).N0(Long.valueOf(-fh3.n(peer)));
                        CharSequence charSequence3 = N0 == null ? charSequence : N0.title;
                        zab zabVar17 = this.L1;
                        append = new SpannableStringBuilder(s67.g6()).append((CharSequence) " ").append(charSequence3);
                        zabVar17.p = append;
                    }
                    String str3 = this.L1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(nd6.M0(2131744360, null));
                        i3 = i4;
                        spannableString.setSpan(new n57((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    iebVar.v(append, str);
                }
            }
            zab zabVar18 = this.L1;
            boolean z6 = (zabVar18 != null && zabVar18.v() && this.L1.t()) ? false : true;
            boolean z7 = mvbVar.k0;
            mvbVar.k0 = z6;
            mvbVar.j0.f(z6, true);
            mvbVar.invalidate();
        } else {
            gebVar = gebVar2;
            i3 = i4;
            charSequence = "";
        }
        c61 c61Var = this.v1;
        mvb mvbVar2 = this.u1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            yoaVar.setVisibility(0);
            mvbVar2.setVisibility(0);
            zab zabVar19 = this.L1;
            if (zabVar19 == null || !zabVar19.b0) {
                str2 = null;
            } else {
                str2 = null;
                yoaVar.l(nd6.M0(2131746050, null), false);
            }
            ebbVar.setVisibility(0);
            c61Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            yoaVar.l(nd6.M0(2131746050, str2), z);
        }
        odb odbVar = this.e1;
        if (i2 == 1) {
            this.O1 = z;
            zab zabVar20 = this.L1;
            boolean z8 = (zabVar20 == null || zabVar20.J0 == 0) ? false : true;
            boolean z9 = zabVar20 != null && zabVar20.g;
            String M0 = nd6.M0(z9 ? 2131751287 : z8 ? 2131743427 : 2131747949, null);
            boolean z10 = !z8;
            boolean z11 = z9;
            if (TextUtils.equals(M0, wo8Var.d) && z10 == wo8Var.e) {
                z3 = z8;
            } else {
                wo8Var.removeView(wo8Var.c);
                z3 = z8;
                Context context = wo8Var.getContext();
                wo8Var.d = M0;
                wo8Var.e = z10;
                vo8 vo8Var = new vo8(wo8Var, context, M0, z10);
                wo8Var.c = vo8Var;
                vo8Var.setContentDescription(M0);
                wo8Var.addView(wo8Var.c, dve.c(-2.0f, -2));
                wo8Var.e();
            }
            mvbVar2.setVisibility(8);
            c61Var.setVisibility(8);
            if (!this.i2) {
                zab zabVar21 = this.L1;
                if (zabVar21 == null || !zabVar21.u) {
                    hebVar.set(zabVar21);
                } else {
                    hebVar.l(zabVar21);
                }
            }
            this.i2 = false;
            iebVar.f.getEditText().setOnPremiumMenuLockClickListener(ye7.t1(i3).m5() ? null : new bdb(this, (byte) 12));
            odbVar.setVisibility(this.I1 == null ? 8 : 0);
            ArrayList arrayList = this.I1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.K1;
                ArrayList arrayList3 = this.J1;
                odbVar.d(false, false);
                odbVar.c = arrayList;
                odbVar.d = arrayList2;
                odbVar.e = arrayList3;
                odbVar.x = new qnb(Integer.toString(arrayList.size()), 20.0f, hm.n1("fonts/num.otf"));
                odbVar.L = new qnb(nd6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                odbVar.b.g3.O(false);
                odbVar.setSelected(this.I1.indexOf(this.L1));
            }
            mvbVar.setMaxCount((z3 || z11 || this.I1 != null || ((zabVar5 = this.L1) != null && (zabVar5.v() || !this.L1.K))) ? 1 : 3);
            if (i != 2) {
                zab zabVar22 = this.L1;
                if (zabVar22 == null || !(zabVar22.c || zabVar22.g || this.v0)) {
                    iebVar.W = true;
                    charSequence2 = charSequence;
                    iebVar.f.setText(charSequence2);
                    zab zabVar23 = this.L1;
                    wo8Var.d(4, zabVar23 != null || ((!zabVar23.u || zabVar23.K) && !zabVar23.v()));
                    boolean z12 = f21.a;
                    wo8Var.d(3, false);
                    if (!this.O1 && !iebVar.o()) {
                        z8b P1 = ye7.t1(i3).P1();
                        int A = A();
                        n = P1.n();
                        if (n != null || !n.a(P1.a, A) || ((zabVar4 = this.L1) != null && (zabVar4.g || zabVar4.J0 != 0))) {
                            z4 = true;
                            wo8Var.setShareEnabled(z4);
                            zab zabVar24 = this.L1;
                            t49Var.setImageResource((zabVar24 == null && zabVar24.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            hebVar.setVisibility(0);
                            mvbVar.setVisibility(0);
                            yoaVar.setVisibility(0);
                            yoaVar.setTranslationX(0.0f);
                            zabVar3 = this.L1;
                            if (zabVar3 == null) {
                                if (zabVar3.J0 != 0) {
                                    yoaVar.l(charSequence2, false);
                                } else if (zabVar3.g) {
                                    bw5Var = null;
                                    yoaVar.l(nd6.M0(2131746049, null), false);
                                    z2 = true;
                                } else if (zabVar3.u) {
                                    yoaVar.l(nd6.M0(2131746047, null), false);
                                } else if (zabVar3.n) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    int i7 = i3;
                                    gd0 gd0Var = new gd0(32.0f, i7, yoaVar);
                                    yoaVar.setTranslationX(-hm.L(6.0f));
                                    SpannableString spannableString2 = new SpannableString("a");
                                    spannableString2.setSpan(gd0Var, 0, 1, 33);
                                    if (this.L1.q instanceof TLRPC.TL_peerUser) {
                                        TLRPC.User Y1 = ye7.t1(i7).Y1(Long.valueOf(this.L1.q.user_id));
                                        gd0Var.e(Y1);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append((CharSequence) nec.r(Y1));
                                    } else {
                                        TLRPC.Chat N02 = ye7.t1(i7).N0(Long.valueOf(-fh3.n(this.L1.q)));
                                        gd0Var.b(N02);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append(N02 != null ? N02.title : charSequence2);
                                    }
                                    yoaVar.l(spannableStringBuilder, false);
                                } else {
                                    z5 = false;
                                }
                                z2 = true;
                                bw5Var = null;
                            } else {
                                z5 = false;
                            }
                            bw5Var = null;
                            yoaVar.l(nd6.M0(2131746048, null), z5);
                            z2 = true;
                        }
                    }
                    z4 = false;
                    wo8Var.setShareEnabled(z4);
                    zab zabVar242 = this.L1;
                    t49Var.setImageResource((zabVar242 == null && zabVar242.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    hebVar.setVisibility(0);
                    mvbVar.setVisibility(0);
                    yoaVar.setVisibility(0);
                    yoaVar.setTranslationX(0.0f);
                    zabVar3 = this.L1;
                    if (zabVar3 == null) {
                    }
                    bw5Var = null;
                    yoaVar.l(nd6.M0(2131746048, null), z5);
                    z2 = true;
                } else {
                    if (zabVar22.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    zab zabVar25 = this.L1;
                    if (zabVar25.K && zabVar25.a1 != null && (textureView = hebVar.getTextureView()) != null) {
                        textureView.setDelegate(new idb(this, (byte) 2));
                    }
                    iebVar.setText(this.L1.C0);
                }
            }
            charSequence2 = charSequence;
            zab zabVar232 = this.L1;
            wo8Var.d(4, zabVar232 != null || ((!zabVar232.u || zabVar232.K) && !zabVar232.v()));
            boolean z122 = f21.a;
            wo8Var.d(3, false);
            if (!this.O1) {
                z8b P12 = ye7.t1(i3).P1();
                int A2 = A();
                n = P12.n();
                if (n != null) {
                }
                z4 = true;
                wo8Var.setShareEnabled(z4);
                zab zabVar2422 = this.L1;
                t49Var.setImageResource((zabVar2422 == null && zabVar2422.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                hebVar.setVisibility(0);
                mvbVar.setVisibility(0);
                yoaVar.setVisibility(0);
                yoaVar.setTranslationX(0.0f);
                zabVar3 = this.L1;
                if (zabVar3 == null) {
                }
                bw5Var = null;
                yoaVar.l(nd6.M0(2131746048, null), z5);
                z2 = true;
            }
            z4 = false;
            wo8Var.setShareEnabled(z4);
            zab zabVar24222 = this.L1;
            t49Var.setImageResource((zabVar24222 == null && zabVar24222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            hebVar.setVisibility(0);
            mvbVar.setVisibility(0);
            yoaVar.setVisibility(0);
            yoaVar.setTranslationX(0.0f);
            zabVar3 = this.L1;
            if (zabVar3 == null) {
            }
            bw5Var = null;
            yoaVar.l(nd6.M0(2131746048, null), z5);
            z2 = true;
        } else {
            bw5Var = null;
            z2 = true;
        }
        if (i == z2) {
            bw5 bw5Var2 = iebVar.V0;
            if (bw5Var2 != null) {
                bw5Var2.u();
                iebVar.V0 = bw5Var;
            }
            this.l1.f(z2);
            if (odbVar.N) {
                odbVar.d(false, z2);
            }
        }
        if (i2 == 2 && (zabVar2 = this.L1) != null) {
            long j = zabVar2.e0;
            if (j < 0) {
                zabVar2.e0 = 0L;
                j = 0;
            }
            this.N1 = j;
            long duration = hebVar.getDuration() < 100 ? this.L1.h0 : hebVar.getDuration();
            zab zabVar26 = this.L1;
            if (zabVar26.h0 <= 0) {
                zabVar26.h0 = duration;
            }
            File file = zabVar26.Z0;
            if (file == null) {
                file = zabVar26.L;
            }
            String absolutePath = file.getAbsolutePath();
            zab zabVar27 = this.L1;
            this.u1.o(false, absolutePath, zabVar27.h0, zabVar27.P);
            zab zabVar28 = this.L1;
            float f = duration;
            long j2 = (long) (zabVar28.Z * f);
            long j3 = (long) (zabVar28.a0 * f);
            mvbVar2.a1 = j2;
            mvbVar2.b1 = j3;
            hvb hvbVar = mvbVar2.h;
            byte b = 1;
            if (hvbVar != null) {
                hvbVar.a(true);
            }
            jbb jbbVar = new jbb(this, b);
            mvbVar2.setDelegate(new e29(jbbVar, (byte) 15));
            float max = (this.N1 / Math.max(1L, duration)) * 0.96f;
            mvbVar2.setVideoLeft(max);
            mvbVar2.setVideoRight(0.04f + max);
            jbbVar.a(Boolean.TRUE, Float.valueOf(max));
        }
        jb8 jb8Var = this.D1;
        if (jb8Var != null) {
            jb8Var.setAllowTouch(false);
        }
        ei5 ei5Var2 = this.n1;
        if (ei5Var2 != null) {
            ei5Var2.f(true);
        }
        v31.e();
        if (iebVar != null) {
            lc1 lc1Var = iebVar.f;
            lc1Var.d();
            lc1Var.k(true);
            iebVar.e0 = true;
        }
        if (hebVar != 0) {
            hebVar.x(8, i2 != 1);
        }
        wdb wdbVar = this.w1;
        if (wdbVar != null) {
            wdbVar.setCoverPreview(i2 != 1);
        }
        ei5 ei5Var3 = this.o1;
        if (ei5Var3 != null) {
            ei5Var3.f(true);
        }
        gebVar.setPreview(i2 == 1 && gebVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            feb febVar = this.i0;
            febVar.setAlpha(1.0f);
            febVar.setTranslationX(0.0f);
            febVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        bdb bdbVar = this.y2;
        if (bdbVar != null) {
            bdbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        zab zabVar = this.L1;
        if (zabVar != null) {
            if (zabVar.n) {
                t();
                G();
                r();
            } else if (zabVar.u) {
                if (zabVar.K) {
                    this.Y0.t(zabVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        fd9 fd9Var;
        boolean z = false;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.y2 = new bdb(this, (byte) 8);
            }
        }
        ieb iebVar = this.d1;
        if (iebVar != null) {
            iebVar.f.s();
        }
        k89 k89Var = this.P0;
        if (k89Var != null) {
            k89Var.h();
        }
        byte b = 1;
        xo8 xo8Var = this.p1;
        if (xo8Var != null) {
            z8b P1 = ye7.t1(xo8Var.a).P1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) P1.i.f(aec.h(P1.a).n);
            xo8Var.b = P1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            xo8Var.c.invalidate();
        }
        wdb wdbVar = this.w1;
        if (wdbVar != null && (fd9Var = wdbVar.E0.d) != null) {
            fd9Var.postRunnable(fd9Var.x);
        }
        heb hebVar = this.Y0;
        if (hebVar != null) {
            hebVar.x(0, false);
        }
        hs3 hs3Var = ye7.t1(this.c).P1().w;
        if (hs3Var.c || hs3Var.d) {
            return;
        }
        hs3Var.d = true;
        ds3 ds3Var = new ds3(hs3Var, b);
        nh7 a0 = nh7.a0(hs3Var.a);
        a0.a.c(new ec7((Object) a0, z, (Object) ds3Var, (byte) 17));
    }

    public final void Q(int i, int i2) {
        wdb wdbVar;
        deb debVar;
        eeb eebVar;
        wdb wdbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (wdbVar2 = this.w1) != null) {
            wdbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (wdbVar = this.w1) != null) {
            wdbVar.T0.setLayerType(0, null);
        }
        jb8 jb8Var = this.D1;
        if (jb8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            jb8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            deb debVar2 = this.s1;
            if (debVar2 != null) {
                debVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (debVar = this.s1) != null) {
            debVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            deb debVar3 = this.s1;
            debVar3.y = null;
            p43 p43Var = debVar3.f;
            p43Var.M = null;
            p43Var.d = null;
            p43Var.K = false;
            debVar3.d.setVisibility(8);
            debVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            eeb eebVar2 = this.t1;
            if (eebVar2 != null) {
                eebVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (eebVar = this.t1) == null) {
            return;
        }
        eebVar.setVisibility(8);
        this.t1.setAppearProgress(0.0f);
        eeb eebVar3 = this.t1;
        eebVar3.b = null;
        p43 p43Var2 = eebVar3.h;
        p43Var2.M = null;
        p43Var2.d = null;
        p43Var2.K = false;
        eebVar3.e.setVisibility(8);
        eebVar3.setVisibility(8);
    }

    public final void R(meb mebVar) {
        xy n;
        reb rebVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ye7.t1(i).y2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (rebVar = this.n) != null && rebVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            hm.s3(windowManager, rebVar, layoutParams);
            windowManager.addView(rebVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = ye7.t1(i).P1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (mebVar != null) {
            this.G = mebVar;
            this.K = mebVar.a;
            rectF.set(mebVar.c);
            this.H = mebVar.b;
            this.G.e();
        } else {
            this.K = false;
            float L = hm.L(100.0f);
            Point point = hm.q;
            rectF.set(0.0f, L, point.x, hm.L(100.0f) + point.y);
            this.H = hm.L(8.0f);
        }
        keb kebVar = this.r;
        kebVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        kebVar.setTranslationX(0.0f);
        kebVar.setTranslationY(0.0f);
        kebVar.b(0.0f);
        kebVar.setScaleX(1.0f);
        kebVar.setScaleY(1.0f);
        this.L = 0.0f;
        hm.e2(this.b);
        e(1.0f, true, new bdb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(leb lebVar, zab zabVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ye7.t1(i).y2()) {
            i5.b(i);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            hm.s3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = zabVar;
        this.P1 = zabVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (lebVar != null) {
            this.G = lebVar;
            this.K = lebVar.a;
            rectF.set(lebVar.c);
            this.H = lebVar.b;
            this.G.e();
        } else {
            this.K = false;
            float L = hm.L(100.0f);
            Point point = hm.q;
            rectF.set(0.0f, L, point.x, hm.L(100.0f) + point.y);
            this.H = hm.L(8.0f);
        }
        keb kebVar = this.r;
        kebVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        kebVar.setTranslationX(0.0f);
        kebVar.setTranslationY(0.0f);
        kebVar.b(0.0f);
        kebVar.setScaleX(1.0f);
        kebVar.setScaleY(1.0f);
        this.L = 0.0f;
        hm.e2(this.b);
        zab zabVar2 = this.L1;
        if (zabVar2 != null) {
            this.d1.setText(zabVar2.C0);
        }
        K(new bdb(this, (byte) 2), j);
        J(this.L1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        bw5 bw5Var;
        byte b = 1;
        heb hebVar = this.Y0;
        if (hebVar != null) {
            hebVar.x(4, true);
        }
        ieb iebVar = this.d1;
        if (iebVar != null && (bw5Var = iebVar.V0) != null) {
            bw5Var.u();
            iebVar.V0 = null;
        }
        jn8 jn8Var = new jn8((e) new ydb(this, (byte) 1), 14, false);
        jn8Var.setOnDismissListener(new ldb(this, b));
        jn8Var.show();
    }

    public final void U(leb lebVar, zab zabVar) {
        xy n;
        reb rebVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ye7.t1(i).y2()) {
            i5.b(i);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (rebVar = this.n) != null && rebVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            hm.s3(windowManager, rebVar, layoutParams);
            windowManager.addView(rebVar, layoutParams);
            g0();
        }
        this.L1 = zabVar;
        ycb.a(i, zabVar);
        zab zabVar2 = this.L1;
        int i2 = (zabVar2 == null || !zabVar2.K) ? 0 : 1;
        this.P1 = i2;
        this.t0.g = zabVar2 != null && zabVar2.u && i2 == 1;
        if (this.w0 == 0 && (n = ye7.t1(i).P1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (lebVar != null) {
            this.G = lebVar;
            this.K = lebVar.a;
            rectF.set(lebVar.c);
            this.H = lebVar.b;
            this.G.e();
        } else {
            this.K = false;
            float L = hm.L(100.0f);
            Point point = hm.q;
            rectF.set(0.0f, L, point.x, hm.L(100.0f) + point.y);
            this.H = hm.L(8.0f);
        }
        keb kebVar = this.r;
        kebVar.c();
        boolean z = this.K;
        this.i0.setBackgroundColor((z || !z) ? 0 : -14737633);
        kebVar.setTranslationX(0.0f);
        kebVar.setTranslationY(0.0f);
        kebVar.b(0.0f);
        kebVar.setScaleX(1.0f);
        kebVar.setScaleY(1.0f);
        this.L = 0.0f;
        hm.e2(this.b);
        zab zabVar3 = this.L1;
        if (zabVar3 != null) {
            this.d1.setText(zabVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new bdb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        hd9 hd9Var = this.x1;
        if (hd9Var != null) {
            hd9Var.bringToFront();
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
        k8c k8cVar = this.q1;
        if (k8cVar != null) {
            k8cVar.bringToFront();
        }
        jb8 jb8Var = this.D1;
        if (jb8Var != null) {
            jb8Var.bringToFront();
        }
        bb8 bb8Var = this.F1;
        if (bb8Var != null) {
            bb8Var.bringToFront();
        }
        db8 db8Var = this.G1;
        if (db8Var != null) {
            db8Var.bringToFront();
        }
        xo8 xo8Var = this.p1;
        if (xo8Var != null) {
            xo8Var.bringToFront();
        }
        zc1 zc1Var = this.r1;
        if (zc1Var != null) {
            zc1Var.bringToFront();
        }
    }

    public final void W(zab zabVar, boolean z) {
        zab zabVar2;
        boolean z2;
        if (zabVar == null || this.Y0.getWidth() <= 0 || this.Y0.getHeight() <= 0) {
            return;
        }
        File file = z ? zabVar.O0 : zabVar.N0;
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
        hm.m0 = true;
        view.draw(canvas);
        hm.m0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        mhc textureView = this.Y0.getTextureView();
        if (zabVar.K && !zabVar.u && textureView != null) {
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
        File file2 = zabVar.Q0;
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
                fd4.g(e, true);
            }
        }
        File file3 = zabVar.P0;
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
                fd4.g(e2, true);
            }
        }
        wdb wdbVar = this.w1;
        if (wdbVar != null && wdbVar.H0 != null) {
            canvas.save();
            canvas.scale(f, f);
            wdb wdbVar2 = this.w1;
            wdbVar2.y0 = true;
            hz7 hz7Var = wdbVar2.H0;
            hz7Var.a = true;
            hz7Var.draw(canvas);
            wdb wdbVar3 = this.w1;
            wdbVar3.H0.a = false;
            wdbVar3.y0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = zab.w(this.c, "jpg");
        if (z) {
            zabVar2 = zabVar;
            z2 = z;
            Utilities.g.c(new zc7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) zabVar2, (byte) 22));
        } else {
            zabVar2 = zabVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                fd4.g(e3, true);
            }
        }
        if (!z2) {
            zabVar2.N0 = w;
        }
        zabVar2.b1 = createScaledBitmap;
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
        xy n;
        ?? r17;
        int i;
        wcb wcbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (wcbVar != null) {
            wcbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        xx0 xx0Var = xx0.E;
        if (z) {
            mr3 mr3Var = this.f1;
            mr3Var.getClass();
            mr3Var.c(nd6.N0("VideoConvertFail"));
            xx0Var.a();
            vo8 vo8Var = this.c1.c;
            int i2 = -this.V1;
            this.V1 = i2;
            hm.A3(i2, vo8Var, null);
            return;
        }
        ieb iebVar = this.d1;
        if (iebVar != null && iebVar.o()) {
            xx0Var.a();
            jo joVar = iebVar.w;
            int i3 = -this.V1;
            this.V1 = i3;
            hm.A3(i3, joVar, null);
            iebVar.e();
            return;
        }
        zab zabVar = this.L1;
        int i4 = this.c;
        byte b = 0;
        if ((zabVar == null || (!zabVar.g && zabVar.J0 == 0)) && (n = ye7.t1(i4).e0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = ye7.t1(i4).m5();
        f73 f73Var = this.a;
        boolean z2 = true;
        if (iebVar != null && !this.L1.D0) {
            CharSequence text = iebVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((tpb[]) spannable.getSpans(0, text.length(), tpb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new d41(this.n, f73Var).Q(R.raw.voip_invite, 36, hm.N2(nd6.M0(2131744203, null), brb.Xc, 0, new mdb(this, (byte) 2), f73Var)).k(true);
                    int i5 = -this.V1;
                    this.V1 = i5;
                    hm.A3(i5, iebVar, null);
                    return;
                }
            }
        }
        zab zabVar2 = this.L1;
        if (zabVar2.g || zabVar2.J0 != 0) {
            zabVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.O != 0) {
            zabVar2.v0 = ye7.t1(i4).k1(this.O);
        }
        heb hebVar = this.Y0;
        hebVar.x(3, true);
        wcb wcbVar2 = new wcb(this.b, this.L1.I0, f73Var);
        wcbVar2.S0(this.L1.E0);
        wcbVar2.R0(this.L1.v0);
        wcbVar2.z1 = this.N;
        wcbVar2.O1 = new ddb(this, (byte) 15);
        wcbVar2.F0(!this.B0.i());
        ArrayList arrayList = this.J1;
        wcbVar2.O0(arrayList == null ? this.L1.r() : arrayList.size());
        wcbVar2.M0(false);
        CharSequence text2 = iebVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (lbc lbcVar : (lbc[]) ((Spanned) text2).getSpans(0, text2.length(), lbc.class)) {
                if (lbcVar != null) {
                    try {
                        TLRPC.User Y1 = ye7.t1(i4).Y1(Long.valueOf(Long.parseLong(lbcVar.getURL())));
                        if (Y1 != null && !nec.D(Y1) && nec.p(Y1) != null && !arrayList2.contains(Y1)) {
                            arrayList2.add(nec.p(Y1));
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
                        TLObject d2 = ye7.t1(i4).d2(charSequence);
                        if (d2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) d2;
                            if (!user.bot && !nec.D(user)) {
                                i = i4;
                                if (user.id != 777000 && !nec.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject d22 = ye7.t1(i8).d2(charSequence2);
                r17 = z4;
                if (d22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) d22;
                    r17 = z4;
                    if (!user2.bot) {
                        r17 = z4;
                        if (!nec.D(user2)) {
                            r17 = z4;
                            if (user2.id != 777000) {
                                r17 = z4;
                                if (!nec.B(user2)) {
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
        wcbVar2.M1 = arrayList2;
        wcbVar2.Q1 = new ddb(this, (byte) 16);
        wcbVar2.R1 = new ddb(this, (byte) 17);
        wcbVar2.N1 = new idb(this, (byte) 11);
        this.r0 = wcbVar2;
        zab zabVar3 = this.L1;
        if (zabVar3.K) {
            if (hebVar != null && !zabVar3.f0 && this.g0 != 2) {
                zabVar3.e0 = hebVar.getCurrentPosition();
                ddb ddbVar = new ddb(this, (byte) 18);
                hd9 hd9Var = this.x1;
                View view = this.A1;
                View[] viewArr = new View[3];
                viewArr[0] = hebVar;
                viewArr[r17] = hd9Var;
                viewArr[2] = view;
                hebVar.g(ddbVar, viewArr);
            }
            wcb wcbVar3 = this.r0;
            Bitmap bitmap = this.L1.g0;
            bdb bdbVar = new bdb(this, (byte) 28);
            if (bitmap != null) {
                wcbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            wcbVar3.V1 = bitmapDrawable;
            wcbVar3.W1 = bdbVar;
            is1 is1Var = wcbVar3.l1;
            if (is1Var != null) {
                for (View view2 : is1Var.getViewPages()) {
                    if (view2 instanceof rcb) {
                        rcb rcbVar = (rcb) view2;
                        rcbVar.h(false);
                        rcbVar.f(false);
                    }
                }
            }
        }
        this.r0.setOnDismissListener(new ldb(this, b));
        this.r0.show();
    }

    public final void Y(neb nebVar) {
        int i = 0;
        RectF rectF = this.I;
        if (nebVar != null) {
            this.G = nebVar;
            this.K = nebVar.a;
            rectF.set(nebVar.c);
            this.H = nebVar.b;
        } else {
            this.G = null;
            this.K = false;
            float L = hm.L(100.0f);
            Point point = hm.q;
            rectF.set(0.0f, L, point.x, hm.L(100.0f) + point.y);
            this.H = hm.L(8.0f);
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, op7.w1);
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
                    go2 go2Var = new go2(new ColorDrawable(-14540254), mutate);
                    int L = hm.L(64.0f);
                    int L2 = hm.L(64.0f);
                    go2Var.e = L;
                    go2Var.f = L2;
                    this.B0.setCameraThumb(go2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = brb.L5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, brb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder S2 = hm.S2(nd6.M0(2131747003, null));
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.U = S2;
                        alertDialog$Builder.j(nd6.M0(2131746995, null), new idb(this, (byte) 5));
                        alertDialog$Builder.g(nd6.M0(2131751705, null), null);
                        ieVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, op7.v1);
                    this.x2 = true;
                }
            }
            if (this.t2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new bdb(this, (byte) 15));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = rv4.a().c;
        ndb ndbVar = this.A2;
        if (!arrayList.contains(ndbVar)) {
            arrayList.add(ndbVar);
        }
        int i = this.c;
        op7.f(i).a(this, op7.B5);
        op7.f(i).a(this, op7.c3);
    }

    public final void b0(Runnable runnable) {
        xdb xdbVar = this.C0;
        if (xdbVar == null || xdbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.c(new kza(this, this.C0.getTextureView().getBitmap(), runnable, (byte) 16));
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
        keb kebVar = this.r;
        float f = kebVar.a;
        float f2 = kebVar.b;
        kebVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new gz1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(r53.h);
        this.k2.addListener(new udb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new vdb(this, (byte) 1)).setListener(new qx((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(r53.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        cs3 cs3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            jv4 jv4Var = this.N0;
            byte b = 0;
            if (jv4Var == null) {
                if (z) {
                    s(false);
                }
                jv4Var = this.N0;
                if (jv4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (jv4Var.V) {
                this.r2 = new edb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            qsa qsaVar = this.p2;
            if (qsaVar != null) {
                qsaVar.d();
                this.p2 = null;
            }
            jv4 jv4Var2 = this.N0;
            if (jv4Var2 == null) {
                if (z) {
                    s(false);
                }
                jv4Var2 = this.N0;
                if (jv4Var2 == null) {
                    return;
                }
            }
            jv4Var2.L = false;
            if (z && (cs3Var = this.O0) != null) {
                cs3Var.a(false);
            }
            keb kebVar = this.r;
            if (kebVar != null) {
                kebVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.N0.setImportantForAccessibility(z ? 0 : 4);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            reb rebVar = this.n;
            float height = z ? 0.0f : (rebVar.getHeight() - this.N0.h()) + (hm.n * 2.5f);
            rebVar.getHeight();
            jv4 jv4Var3 = this.N0;
            jv4Var3.L = !z;
            this.l2 = this.k2 == null;
            byte b3 = 2;
            if (z) {
                qsa qsaVar2 = new qsa(jv4Var3, qsa.p, height);
                this.p2 = qsaVar2;
                qsaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new g32(this, height, b3));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new jdb(this, b));
                this.o2.addListener(new udb(this, b2));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(r53.h);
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
            fd4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // kp7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xy n;
        if (i == op7.B5) {
            k89 k89Var = this.P0;
            if (k89Var == null || this.W1) {
                return;
            }
            k89Var.h();
            return;
        }
        if (i == op7.c3) {
            byte b = this.g0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = ye7.t1(i3).P1().n()) != null && n.a(i3, 1)) {
                    zab zabVar = this.L1;
                    if (zabVar == null || zabVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.O1 && !this.d1.o()) {
                z8b P1 = ye7.t1(i3).P1();
                int A = A();
                xy n2 = P1.n();
                if (n2 != null) {
                    if (n2.a(P1.a, A)) {
                        zab zabVar2 = this.L1;
                        if (zabVar2 != null) {
                            if (!zabVar2.g) {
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
        keb kebVar = this.r;
        if (!z) {
            this.M = null;
            this.J = f;
            i();
            kebVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.Q.d();
        op7.e().k(op7.j1, 512);
        this.M = Float.valueOf(this.L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.F = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new jdb(this, b));
        this.F.addListener(new sl4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.F.setDuration(250L);
            this.F.setInterpolator(r53.h);
        } else if (f > 0.0f || kebVar.a < hm.L(20.0f)) {
            this.F.setDuration(300L);
            this.F.setInterpolator(new aa4());
        } else if (f >= 0.0f || !this.P) {
            this.F.setDuration(400L);
            this.F.setInterpolator(r53.h);
        } else {
            this.F.setDuration(200L);
            this.F.setInterpolator(r53.h);
            this.P = false;
        }
        this.F.start();
    }

    public final void e0(String str) {
        int i;
        owb owbVar = this.F0;
        owbVar.clearAnimation();
        xdb xdbVar = this.C0;
        if ((xdbVar != null && xdbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(owbVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                owbVar.setContentDescription(nd6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            owbVar.setContentDescription(nd6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                owbVar.setContentDescription(nd6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            owbVar.setContentDescription(nd6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (owbVar.n != i) {
            owbVar.n = i;
            ValueAnimator valueAnimator = owbVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                owbVar.r = null;
            }
            owbVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(owbVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        lm2 lm2Var;
        if (z) {
            ei5 ei5Var = this.m1;
            if (ei5Var != null) {
                ei5Var.f(true);
            }
            ei5 ei5Var2 = this.n1;
            if (ei5Var2 != null) {
                ei5Var2.f(true);
            }
            ei5 ei5Var3 = this.l1;
            if (ei5Var3 != null) {
                ei5Var3.f(true);
            }
            ei5 ei5Var4 = this.X0;
            if (ei5Var4 != null) {
                ei5Var4.f(true);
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
        if (z && (lm2Var = this.J0) != null && lm2Var.e) {
            lm2Var.a(false, z2);
        }
        m0(z2);
        pdb pdbVar = this.R0;
        ai5 ai5Var = this.V0;
        ai5 ai5Var2 = this.U0;
        if (!z2) {
            ai5Var2.setAlpha((z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
            ai5Var2.setTranslationY((z && this.g0 == 0 && !H()) ? 0.0f : hm.L(16.0f));
            ai5Var.setAlpha((!z && this.g0 == 0 && H()) ? 0.6f : 0.0f);
            ai5Var.setTranslationY((!z && this.g0 == 0 && H()) ? 0.0f : hm.L(16.0f));
            pdbVar.setAlpha((z || this.g0 != 0 || H()) ? 0.0f : 1.0f);
            pdbVar.setTranslationY((z || this.g0 != 0 || H()) ? hm.L(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ai5Var2, (Property<ai5, Float>) property, (z && this.g0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(ai5Var2, (Property<ai5, Float>) property2, (z && this.g0 == 0 && !H()) ? 0.0f : hm.L(16.0f)), ObjectAnimator.ofFloat(ai5Var, (Property<ai5, Float>) property, (!z && this.g0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(ai5Var, (Property<ai5, Float>) property2, (!z && this.g0 == 0 && H()) ? 0.0f : hm.L(16.0f)), ObjectAnimator.ofFloat(pdbVar, (Property<pdb, Float>) property, (z || this.g0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(pdbVar, (Property<pdb, Float>) property2, (z || this.g0 != 0 || H()) ? hm.L(16.0f) : 0.0f));
        this.a2.setDuration(260L);
        this.a2.setInterpolator(r53.h);
        this.a2.start();
    }

    public final void f0(boolean z, boolean z2) {
        q49 q49Var = this.g1;
        if (q49Var == null) {
            q49 q49Var2 = new q49(R.raw.media_mute_unmute, hm.L(28.0f), hm.L(28.0f), true, null);
            this.g1 = q49Var2;
            q49Var2.G *= 1.5f;
            q49Var = q49Var2;
        }
        this.h1.setAnimation(q49Var);
        q49 q49Var3 = this.g1;
        if (!z2) {
            q49Var3.I(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (q49Var3.b0 > 20) {
                q49Var3.I(0, false, false);
            }
            this.g1.K(20);
            this.g1.start();
            return;
        }
        int i = q49Var3.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        q49Var3.K(43);
        this.g1.start();
    }

    public final void g(Runnable runnable) {
        zab zabVar;
        Runnable runnable2;
        heb hebVar;
        kb8 kb8Var = this.C1;
        if (kb8Var == null || (zabVar = this.L1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        zabVar.j |= kb8Var.a();
        zab zabVar2 = this.L1;
        kb8 kb8Var2 = this.C1;
        File file = zabVar2.Z0;
        if (file != null) {
            file.delete();
            zabVar2.Z0 = null;
        }
        nq6 savedFilterState = kb8Var2.getSavedFilterState();
        zabVar2.a1 = savedFilterState;
        if (zabVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = kb8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = zabVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, zabVar2.k0 / 2.0f, zabVar2.l0 / 2.0f);
                    matrix.postRotate(-zabVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    zabVar2.n0.preScale(zabVar2.k0 / createBitmap.getWidth(), zabVar2.l0 / createBitmap.getHeight());
                    zabVar2.k0 = createBitmap.getWidth();
                    zabVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = zabVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        zabVar2.Z0.delete();
                    }
                    String k = zab.k(zabVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    zabVar2.Z0 = zab.w(zabVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(zabVar2.Z0));
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.c(new pd7((Object) zabVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 16));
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
            zab zabVar3 = this.L1;
            if (zabVar3.K || (hebVar = this.Y0) == null) {
                return;
            }
            hebVar.set(zabVar3);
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
        feb febVar = this.i0;
        if (febVar.getMeasuredWidth() <= 0 || febVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.L1.Q != 0) {
            matrix.postRotate(-r2, febVar.getMeasuredWidth() / 2.0f, febVar.getMeasuredHeight() / 2.0f);
            if ((this.L1.Q / 90) % 2 == 1) {
                matrix.postScale(febVar.getMeasuredWidth() / febVar.getMeasuredHeight(), febVar.getMeasuredHeight() / febVar.getMeasuredWidth(), febVar.getMeasuredWidth() / 2.0f, febVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / febVar.getMeasuredWidth()) * this.L1.k0, (1.0f / febVar.getMeasuredHeight()) * this.L1.l0);
        matrix.postConcat(this.L1.n0);
        matrix.postScale(febVar.getMeasuredWidth() / this.L1.i0, febVar.getMeasuredHeight() / this.L1.j0);
        this.E1.setTransform(matrix);
        this.E1.invalidate();
    }

    public final void h0(xy xyVar, boolean z) {
        if (this.B2) {
            return;
        }
        zdb zdbVar = new zdb(xyVar.b(), this.c, null, this.b, new ydb(this, (byte) 0));
        zdbVar.S1 = A();
        zdbVar.setOnDismissListener(new nx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        zdbVar.show();
    }

    public final void i() {
        c88 c88Var;
        if (this.K) {
            feb febVar = this.i0;
            float left = febVar.getLeft();
            float top = febVar.getTop();
            float measuredWidth = febVar.getMeasuredWidth();
            float measuredHeight = febVar.getMeasuredHeight();
            RectF rectF = this.e0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            keb kebVar = this.r;
            rectF.offset(kebVar.getX(), kebVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            hm.X1(rectF2, rectF, f, rectF3);
            febVar.setAlpha(this.J);
            febVar.setTranslationX((rectF3.left - febVar.getLeft()) - kebVar.getX());
            febVar.setTranslationY((rectF3.top - febVar.getTop()) - kebVar.getY());
            neb nebVar = this.G;
            if (nebVar != null && (c88Var = nebVar.f) != null) {
                c88Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            febVar.setScaleX(rectF3.width() / febVar.getMeasuredWidth());
            febVar.setScaleY(rectF3.height() / febVar.getMeasuredHeight());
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
            tjc tjcVar = this.K0;
            if (z2) {
                tjcVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(r53.h).withEndAction(new edb(this, z, (byte) 2)).start();
                return;
            }
            tjcVar.clearAnimation();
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
        zab zabVar;
        ImageReceiver photoImage;
        float f;
        if (this.w1 == null || (zabVar = this.L1) == null) {
            return;
        }
        zabVar.f();
        this.L1.j |= this.w1.r0();
        zab zabVar2 = this.L1;
        ArrayList arrayList = zabVar2.T0;
        if (arrayList == null) {
            zabVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        wdb wdbVar = this.w1;
        zab zabVar3 = this.L1;
        wdbVar.q0(zabVar3.T0, false, false, false, false, zabVar3);
        zab zabVar4 = this.L1;
        if (!zabVar4.K) {
            zabVar4.S0 = Utilities.k(this.w1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.w1.getMasks();
        this.L1.U0 = masks != null ? new ArrayList(masks) : null;
        zab zabVar5 = this.L1;
        boolean z = zabVar5.K;
        boolean D = zabVar5.D();
        this.L1.T0 = new ArrayList();
        wdb wdbVar2 = this.w1;
        zab zabVar6 = this.L1;
        Bitmap q0 = wdbVar2.q0(zabVar6.T0, true, false, false, !z, zabVar6);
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
        zab zabVar7 = this.L1;
        zabVar7.P0 = null;
        zabVar7.R0 = null;
        zabVar7.Q0 = null;
        int i = this.c;
        ad4.G(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        zab zabVar8 = this.L1;
        zabVar7.P0 = ad4.J(dp5.V(q0, compressFormat, zabVar8.i0, zabVar8.j0, 87), null, true, true);
        if (q0 != null && !q0.isRecycled()) {
            q0.recycle();
        }
        zab zabVar9 = this.L1;
        if (zabVar9.u) {
            File file4 = zabVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                zabVar9 = this.L1;
                zabVar9.Y0 = null;
            }
            long j = zabVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = zabVar9.x0;
                if (drawable == null) {
                    drawable = ap8.d(null, i, j, this.d2);
                }
                if (drawable != null) {
                    this.L1.Y0 = zab.w(i, "webp");
                    zab zabVar10 = this.L1;
                    Bitmap createBitmap = Bitmap.createBitmap(zabVar10.i0, zabVar10.j0, Bitmap.Config.ARGB_8888);
                    zab.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.Y0));
                        } catch (Exception e2) {
                            fd4.g(e2, true);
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
        zab zabVar11 = this.L1;
        if (zabVar11.u) {
            File file5 = zabVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    fd4.g(e3, true);
                }
                zabVar11 = this.L1;
                zabVar11.X0 = null;
            }
            if (zabVar11.u && zabVar11.K) {
                int i2 = zabVar11.k0;
                int i3 = zabVar11.l0;
                c67 p0 = this.w1.p0();
                if (p0 != null) {
                    v57 v57Var = p0.t0;
                    if (v57Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((v57Var.getChildAt(0) instanceof bd2) && (photoImage = ((bd2) v57Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                    RectF rectF = hm.P;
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
                                        this.L1.X0 = zab.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.X0));
                                    } catch (Exception e4) {
                                        fd4.g(e4, true);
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
            wdb wdbVar3 = this.w1;
            ArrayList arrayList2 = new ArrayList();
            zab zabVar12 = this.L1;
            int i8 = zabVar12.i0;
            Bitmap q02 = wdbVar3.q0(arrayList2, false, true, false, false, zabVar12);
            zab zabVar13 = this.L1;
            ad4.G(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            zab zabVar14 = this.L1;
            zabVar13.R0 = ad4.J(dp5.V(q02, compressFormat2, zabVar14.i0, zabVar14.j0, 87), null, true, true);
            if (q02 != null && !q02.isRecycled()) {
                q02.recycle();
            }
        }
        if (this.w1.E0.getPainting().E) {
            Bitmap blurBitmap = this.w1.getBlurBitmap();
            zab zabVar15 = this.L1;
            ad4.G(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            zab zabVar16 = this.L1;
            zabVar15.Q0 = ad4.J(dp5.V(blurBitmap, compressFormat3, zabVar16.i0, zabVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        a7d a7dVar = this.W0;
        if (a7dVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                hm.r(runnable);
            }
            mdb mdbVar = new mdb(this, (byte) 0);
            this.f2 = mdbVar;
            hm.d3(mdbVar, 2000L);
            return;
        }
        if (a7dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            a7dVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                a7dVar.setVisibility(0);
            }
            this.g2.playTogether(ObjectAnimator.ofFloat(a7dVar, (Property<a7d, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.g2.addListener(new b4a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                mdb mdbVar2 = new mdb(this, (byte) 1);
                this.f2 = mdbVar2;
                hm.d3(mdbVar2, 2000L);
            }
        }
    }

    public final void k() {
        zab zabVar;
        if (this.w1 == null || (zabVar = this.L1) == null || !zabVar.u) {
            return;
        }
        File file = zabVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                fd4.g(e, true);
            }
            zabVar = this.L1;
            zabVar.W0 = null;
        }
        zabVar.W0 = zab.w(this.c, "webp");
        wdb wdbVar = this.w1;
        zab zabVar2 = this.L1;
        Bitmap q0 = wdbVar.q0(zabVar2.T0, false, false, true, this.P1 != 1, zabVar2);
        try {
            try {
                q0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                if (q0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
            try {
                this.L1.W0.delete();
            } catch (Exception e3) {
                fd4.g(e3, true);
            }
            this.L1.W0 = null;
            if (q0 == null || q0.isRecycled()) {
                return;
            }
        }
        q0.recycle();
    }

    public final void k0() {
        wcb wcbVar = this.r0;
        if (wcbVar != null) {
            wcbVar.dismiss();
            this.r0 = null;
        }
        wcb wcbVar2 = new wcb(this.b, 86400, this.a);
        wcbVar2.Q0();
        wcbVar2.S0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            inputPeer = this.O != 0 ? ye7.t1(this.c).k1(this.O) : new TLRPC.TL_inputPeerSelf();
        }
        wcbVar2.R0(inputPeer);
        wcbVar2.z1 = this.N;
        wcbVar2.O1 = new ddb(this, (byte) 19);
        wcbVar2.F0(false);
        wcbVar2.O0(1);
        wcbVar2.M0(false);
        wcbVar2.Q1 = new ddb(this, (byte) 20);
        wcbVar2.N1 = new idb(this, (byte) 12);
        this.r0 = wcbVar2;
        wcbVar2.show();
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
        deb debVar;
        float f2;
        int i2;
        eeb eebVar;
        int i3;
        float f3;
        zab zabVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        db8 db8Var;
        bb8 bb8Var;
        ImageView imageView2;
        int i6;
        zab zabVar2;
        wdb wdbVar;
        wdb wdbVar2;
        int i7 = this.h0;
        if (i7 == i && !z) {
            return;
        }
        ieb iebVar = this.d1;
        if (i != -1 && iebVar != null && iebVar.O1) {
            return;
        }
        this.h0 = i;
        AnimatorSet animatorSet = this.s2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s2 = null;
        }
        yoa yoaVar = this.q0;
        mvb mvbVar = this.a1;
        mr3 mr3Var = this.f1;
        tl4 tl4Var = this.o0;
        b91 b91Var = this.k1;
        t49 t49Var = this.h1;
        if (i7 != i) {
            if (i == -1) {
                tl4Var.setVisibility(0);
                iebVar.setVisibility(0);
                wdb wdbVar3 = this.w1;
                if (wdbVar3 != null) {
                    wdbVar3.C0(null, true);
                }
                mr3Var.setVisibility(0);
                zab zabVar3 = this.L1;
                if (zabVar3 == null || !zabVar3.u) {
                    ImageView imageView3 = this.j1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                yoaVar.setVisibility(0);
                if (this.P1 == 1) {
                    t49Var.setVisibility(0);
                    b91Var.setVisibility(0);
                } else {
                    zab zabVar4 = this.L1;
                    if (zabVar4 != null && !TextUtils.isEmpty(zabVar4.y)) {
                        t49Var.setVisibility(8);
                        b91Var.setVisibility(0);
                    }
                }
                mvbVar.setVisibility(0);
            }
            if (i == 0 && (wdbVar2 = this.w1) != null) {
                wdbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (wdbVar = this.w1) != null) {
                wdbVar.T0.setLayerType(2, null);
            }
            wdb wdbVar4 = this.w1;
            if (wdbVar4 != null) {
                wdbVar4.E1.b(i != 0);
            }
            iebVar.M.b(i != -1);
            v31.e();
            if (this.C1 != null && i7 == 1) {
                g(null);
            }
            jb8 jb8Var = this.D1;
            if (jb8Var != null) {
                jb8Var.setAllowTouch(false);
            }
            this.l1.f(true);
            reb rebVar = this.n;
            heb hebVar = this.Y0;
            Activity activity = this.b;
            if (i == 3) {
                if (this.s1 == null) {
                    deb debVar2 = new deb(this, activity, hebVar);
                    this.s1 = debVar2;
                    rebVar.addView(debVar2.d);
                    rebVar.addView(this.s1);
                }
                this.s1.setVisibility(0);
                zab zabVar5 = this.L1;
                if (zabVar5 != null) {
                    this.s1.setEntry(zabVar5);
                }
            } else if (i7 == 3) {
                hebVar.a();
                deb debVar3 = this.s1;
                if (debVar3 != null) {
                    debVar3.a.setCropEditorDrawing(debVar3);
                    debVar3.E = true;
                }
            }
            if (i == 4) {
                if (this.t1 == null) {
                    eeb eebVar2 = new eeb(this, activity, hebVar);
                    this.t1 = eebVar2;
                    rebVar.addView(eebVar2.e);
                    rebVar.addView(this.t1);
                }
                this.t1.setVisibility(0);
            } else if (i7 == 4) {
                hebVar.a();
                eeb eebVar3 = this.t1;
                if (eebVar3 != null) {
                    eebVar3.F = true;
                }
            }
        }
        this.c1.b((i == -1 || i == 2) && this.J > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        kb8 kb8Var = this.C1;
        boolean z4 = kb8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            kb8 kb8Var2 = this.C1;
            this.w2 = kb8Var2;
            FrameLayout toolsView = kb8Var2 != null ? kb8Var2.getToolsView() : null;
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
            if (i7 == 1 && kb8Var != null) {
                this.w2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(kb8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, hm.L(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.C1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.w2 = this.w1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(tl4Var, (Property<tl4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.w1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -hm.L(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property2, hm.L(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -hm.L(32.0f), f));
                } else if (i7 == 0 && this.w1 != null) {
                    this.w2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(tl4Var, (Property<tl4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.w1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -hm.L(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getBottomLayout(), (Property<View, Float>) property4, hm.L(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.w1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -hm.L(32.0f)));
                }
                debVar = this.s1;
                if (debVar == null) {
                    a53 a53Var = debVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(a53Var, (Property<a53, Float>) property5, 0.0f, 1.0f));
                        a53 a53Var2 = this.s1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(a53Var2, (Property<a53, Float>) property6, hm.L(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property6, hm.L(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new jdb(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(a53Var, (Property<a53, Float>) property7, 1.0f, 0.0f));
                            a53 a53Var3 = this.s1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(a53Var3, (Property<a53, Float>) property8, f, hm.L(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.s1.n, (Property<FrameLayout, Float>) property8, f, hm.L(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.s1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new jdb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                eebVar = this.t1;
                if (eebVar != null) {
                    a53 a53Var4 = eebVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(a53Var4, (Property<a53, Float>) property9, fArr));
                        a53 a53Var5 = this.t1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = hm.L(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(a53Var5, (Property<a53, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.t1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = hm.L(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.t1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new jdb(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(a53Var4, (Property<a53, Float>) property11, fArr6));
                        a53 a53Var6 = this.t1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float L = hm.L(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = L;
                        arrayList.add(ObjectAnimator.ofFloat(a53Var6, (Property<a53, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.t1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.t1.r;
                        float L2 = hm.L(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = L2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.t1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new jdb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(t49Var, (Property<t49, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(b91Var, (Property<b91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((zabVar = this.L1) == null || TextUtils.isEmpty(zabVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.j1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (zabVar2 = this.L1) != null && zabVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.g0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(yoaVar, (Property<yoa, Float>) property13, fArr12));
                        feb febVar = this.i0;
                        if (i == i4) {
                            febVar.setPivotY(febVar.getMeasuredHeight() * 0.2f);
                            i5 = hm.L(164.0f);
                        } else if (i == 0) {
                            febVar.setPivotY(febVar.getMeasuredHeight() * 0.6f);
                            i5 = hm.L(40.0f);
                        } else if (i == 2) {
                            febVar.setPivotY(f);
                            i5 = mvbVar.getContentHeight() + hm.L(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (febVar.getHeight() - ((int) febVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(febVar, (Property<feb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(febVar, (Property<feb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(febVar, (Property<feb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        db8Var = this.G1;
                        if (db8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(db8Var, (Property<db8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        bb8Var = this.F1;
                        if (bb8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(bb8Var, (Property<bb8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(iebVar, (Property<ieb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        ebb ebbVar = this.m0;
                        arrayList.add(ObjectAnimator.ofFloat(ebbVar, (Property<ebb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(ebbVar, (Property<ebb, Float>) property14, (i != -1 || i == 2) ? f5 : hm.L(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.Z0;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? hm.L(68.0f) : hm.L(64.0f) + (-(hm.L(12.0f) + iebVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.k0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - hm.L(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(b91Var, (Property<b91, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(t49Var, (Property<t49, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.j1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.s0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new vdb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (mvbVar != null) {
                            zab zabVar6 = this.L1;
                            boolean z5 = (zabVar6 == null || !zabVar6.v() || !this.L1.t() || i == 2) ? true : i6;
                            if (mvbVar.k0 != z5 || !z2) {
                                mvbVar.k0 = z5;
                                if (!z2) {
                                    mvbVar.j0.f(z5, true);
                                }
                                mvbVar.invalidate();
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
                        this.s2.setInterpolator(r53.h);
                        this.s2.addListener(new lx0(this, i7, i, (byte) 4));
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
                arrayList.add(ObjectAnimator.ofFloat(t49Var, (Property<t49, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(b91Var, (Property<b91, Float>) property13, ((i != -1 || i == 2) && (this.P1 == i3 || !((zabVar = this.L1) == null || TextUtils.isEmpty(zabVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.j1;
                if (imageView != null) {
                }
                byte b2 = this.g0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(yoaVar, (Property<yoa, Float>) property13, fArr122));
                feb febVar2 = this.i0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(febVar2, (Property<feb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(febVar2, (Property<feb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                db8Var = this.G1;
                if (db8Var != null) {
                }
                bb8Var = this.F1;
                if (bb8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(iebVar, (Property<ieb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                ebb ebbVar2 = this.m0;
                arrayList.add(ObjectAnimator.ofFloat(ebbVar2, (Property<ebb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(ebbVar2, (Property<ebb, Float>) property142, (i != -1 || i == 2) ? f5 : hm.L(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.Z0;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? hm.L(68.0f) : hm.L(64.0f) + (-(hm.L(12.0f) + iebVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.k0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - hm.L(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(b91Var, (Property<b91, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(t49Var, (Property<t49, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.j1;
                if (imageView2 != null) {
                }
                if (this.s0.c()) {
                }
                if (mvbVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        debVar = this.s1;
        if (debVar == null) {
        }
        eebVar = this.t1;
        if (eebVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(t49Var, (Property<t49, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(b91Var, (Property<b91, Float>) property132, ((i != -1 || i == 2) && (this.P1 == i3 || !((zabVar = this.L1) == null || TextUtils.isEmpty(zabVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.j1;
        if (imageView != null) {
        }
        byte b22 = this.g0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(yoaVar, (Property<yoa, Float>) property132, fArr1222));
        feb febVar22 = this.i0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(febVar22, (Property<feb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(febVar22, (Property<feb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        db8Var = this.G1;
        if (db8Var != null) {
        }
        bb8Var = this.F1;
        if (bb8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(iebVar, (Property<ieb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        ebb ebbVar22 = this.m0;
        arrayList.add(ObjectAnimator.ofFloat(ebbVar22, (Property<ebb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(ebbVar22, (Property<ebb, Float>) property1422, (i != -1 || i == 2) ? f5 : hm.L(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.Z0;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? hm.L(68.0f) : hm.L(64.0f) + (-(hm.L(12.0f) + iebVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.k0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - hm.L(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(b91Var, (Property<b91, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(t49Var, (Property<t49, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(mr3Var, (Property<mr3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.j1;
        if (imageView2 != null) {
        }
        if (this.s0.c()) {
        }
        if (mvbVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.L != 0.0f || this.J < 1.0f || this.D2;
        if (z == this.C2) {
            return;
        }
        b46 b46Var = this.E;
        if (b46Var != null) {
            b46Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        xdb xdbVar;
        byte b = this.g0;
        lm2 lm2Var = this.J0;
        boolean z2 = false;
        i0(b == 0 && this.P1 == 1 && !lm2Var.e && !H(), z);
        geb gebVar = this.B0;
        boolean i = gebVar.i();
        mm2 mm2Var = this.H0;
        mm2Var.setSelected(i);
        c0(this.o0, lm2Var == null || !lm2Var.e, z);
        c0(this.F0, (this.b2 || this.P1 == -1 || this.g0 != 0 || this.Z1 == null || lm2Var.e || H()) ? false : true, z);
        c0(this.G0, (this.b2 || this.P1 == -1 || this.g0 != 0 || (xdbVar = this.C0) == null || !xdbVar.a || lm2Var.e || gebVar.i()) ? false : true, z);
        c0(mm2Var, (this.b2 || this.P1 == -1 || this.g0 != 0 || lm2Var.e) ? false : true, z);
        c0(this.I0, lm2Var.e, z);
        this.P0.e(z, gebVar.i() ? gebVar.getFilledProgress() : 0.0f);
        boolean z3 = lm2Var.e;
        ei5 ei5Var = this.o1;
        if (z3) {
            ei5Var.w();
        } else {
            ei5Var.f(true);
        }
        f(this.b2, z);
        hm.P3(this.T0, this.P1 == -1 && this.g0 == 0, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z2 = true;
        }
        hm.P3(this.S0, z2, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = ye7.f1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add(CallAudioDevice.NAME_AUTO);
            this.v2.add("on");
            float f = ye7.f1().getFloat("frontflash_warmth", 0.9f);
            vl4 vl4Var = this.s;
            vl4Var.o = f;
            vl4Var.n = vl4.f(f);
            vl4Var.g();
            vl4Var.p = ye7.f1().getFloat("frontflash_intensity", 1.0f);
            vl4Var.i();
        }
    }

    public final void n0() {
        owb owbVar = this.I0;
        owbVar.setTranslationX(-0.0f);
        float alpha = (owbVar.getAlpha() * hm.L(46.0f)) + 0.0f;
        pwb pwbVar = this.G0;
        pwbVar.setTranslationX(-alpha);
        float alpha2 = (pwbVar.getAlpha() * hm.L(46.0f)) + alpha;
        mm2 mm2Var = this.H0;
        mm2Var.setTranslationX(-alpha2);
        float alpha3 = (mm2Var.getAlpha() * hm.L(46.0f)) + alpha2;
        owb owbVar2 = this.F0;
        owbVar2.setTranslationX(-alpha3);
        float alpha4 = (owbVar2.getAlpha() * hm.L(46.0f)) + alpha3;
        tl4 tl4Var = this.o0;
        tl4Var.setTranslationX(0.0f);
        hx hxVar = this.J0.a;
        hxVar.setPadding((int) ((tl4Var.getAlpha() * hm.L(46.0f)) + 0.0f + hm.L(8.0f)), 0, (int) (alpha4 + hm.L(8.0f)), 0);
        hxVar.invalidate();
    }

    public final void o() {
        xdb xdbVar = this.C0;
        if (xdbVar == null || xdbVar.getTextureView() == null) {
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
                f += hm.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.d2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        q49 q49Var = this.i1;
        if (q49Var != null) {
            int[] iArr = q49Var.e;
            zab zabVar = this.L1;
            int i = 0;
            if (!z) {
                int i2 = (zabVar == null || !zabVar.y0) ? 0 : iArr[0] - 1;
                q49Var.I(i2, false, true);
                this.i1.K(i2);
                ImageView imageView = this.j1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (zabVar != null && zabVar.y0) {
                i = iArr[0];
            }
            q49Var.K(i);
            q49 q49Var2 = this.i1;
            if (q49Var2 != null) {
                q49Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            wcb wcbVar = this.r0;
            if (wcbVar != null) {
                wcbVar.dismiss();
                this.r0 = null;
            }
            zab zabVar = this.L1;
            long j = 0;
            byte b = 0;
            if (zabVar != null && !zabVar.h) {
                if ((this.w && zabVar.g) || zabVar.b != 0) {
                    zabVar.j = false;
                }
                zabVar.i(false);
            }
            this.L1 = null;
            ofc ofcVar = this.S;
            heb hebVar = this.Y0;
            if (ofcVar == null || hebVar == null) {
                if (hebVar != null && !z) {
                    hebVar.set(null);
                }
                e(0.0f, z, new bdb(this, (byte) 7));
                boolean z2 = this.K;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.c1.b(false, true);
                }
                rv4.a().c(this.A2);
                int i = this.c;
                op7.f(i).n(this, op7.B5);
                op7.f(i).n(this, op7.c3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            mic micVar = hebVar.E;
            if (micVar != null) {
                micVar.f0();
                hebVar.E.l0();
                hebVar.E = null;
            }
            mic micVar2 = hebVar.y;
            if (micVar2 != null) {
                j = micVar2.S();
                hebVar.y.f0();
                hebVar.y.l0();
                hebVar.y = null;
            }
            mic micVar3 = hebVar.e;
            if (micVar3 != null) {
                j = micVar3.S();
                hebVar.e.f0();
                hebVar.e.l0();
                hebVar.e = null;
            }
            ofcVar.a(Long.valueOf(j), new edb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        bdb bdbVar = new bdb(this, (byte) 3);
        wdb wdbVar = this.w1;
        zab zabVar = this.L1;
        if (wdbVar == null || zabVar == null) {
            bdbVar.run();
            return;
        }
        zabVar.f();
        boolean r0 = wdbVar.r0();
        boolean z = wdbVar.E0.getPainting().E;
        Utilities.g.c(new t8a(this, wdbVar, zabVar.i0, zabVar.j0, zabVar, z, r0, bdbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.C0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.C0 = new xdb(this, activity, ye7.f1().getBoolean("stories_camera", false));
        k89 k89Var = this.P0;
        if (k89Var != null) {
            k89Var.h0 = 0.0f;
            k89Var.i0.e(true, 0.0f);
        }
        this.C0.recordHevc = !this.B0.i();
        this.C0.setThumbDrawable(z());
        this.C0.initTexture();
        this.C0.setDelegate(new idb(this, b));
        c0(this.G0, this.C0.a && this.g0 == 0, true);
        this.H0.setTranslationX(this.C0.a ? 0.0f : hm.L(46.0f));
        this.B0.setCameraView(this.C0);
        if (ye7.f1().getInt("storyhint2", 0) < 1) {
            this.X0.w();
            ye7.f1().edit().putInt("storyhint2", ye7.f1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!jt3.g0(this.C0.getContext()) || !ye7.f1().getBoolean("dualcam", jt3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && ye7.f1().getInt("storydualhint", 0) < 2) {
            this.m1.w();
        }
        d19 d19Var = this.D0;
        if (d19Var == null) {
            d19Var = new d19(activity, new ddb(this, (byte) 4));
            this.D0 = d19Var;
        }
        d19Var.a(this.C0);
        ww9 ww9Var = this.E0;
        if (ww9Var != null) {
            geb gebVar = this.B0;
            Object blurRenderNode = gebVar.getBlurRenderNode();
            ww9Var.G = gebVar;
            ww9Var.H = blurRenderNode;
            ww9Var.invalidate();
        }
    }

    public final boolean q0() {
        xdb xdbVar;
        if ((!this.Q1 && !this.R1) || (xdbVar = this.C0) == null || !xdbVar.isFrontface()) {
            return false;
        }
        int i = this.u2;
        return i == 2 || (i == 1 && this.d2);
    }

    public final void r() {
        zab zabVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 != null || (zabVar = this.L1) == null) {
            return;
        }
        boolean z = zabVar.K;
        byte b = 1;
        heb hebVar = this.Y0;
        if (z) {
            bitmap = null;
        } else {
            if (zabVar.Z0 == null) {
                q = hebVar.getPhotoBitmap();
            } else {
                idb idbVar = new idb(this, (byte) 4);
                Point point = hm.q;
                q = zab.q(idbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.L1.K) {
            mhc textureView = hebVar.getTextureView();
            int orientation = hebVar.getOrientation();
            zab zabVar2 = this.L1;
            kb8 kb8Var = new kb8(this.b, textureView, bitmap, null, orientation, zabVar2 != null ? zabVar2.a1 : null, null, 0, false, false, this.s0, this.a);
            this.C1 = kb8Var;
            this.r.addView(kb8Var);
            jb8 jb8Var = this.D1;
            if (jb8Var != null) {
                jb8Var.setFilterView(this.C1);
            }
            TextureView myTextureView = this.C1.getMyTextureView();
            this.E1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            hebVar.o(this.E1, this.C1);
            TextureView textureView2 = this.E1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.E1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            bb8 blurControl = this.C1.getBlurControl();
            this.F1 = blurControl;
            feb febVar = this.i0;
            if (blurControl != null) {
                febVar.addView(blurControl);
            }
            db8 curveControl = this.C1.getCurveControl();
            this.G1 = curveControl;
            if (curveControl != null) {
                febVar.addView(curveControl);
            }
            V();
            this.C1.getDoneTextView().setOnClickListener(new cdb(this, b));
            this.C1.getCancelTextView().setOnClickListener(new cdb(this, (byte) 2));
            this.C1.getToolsView().setVisibility(8);
            this.C1.getToolsView().setAlpha(0.0f);
            this.C1.getToolsView().setTranslationY(hm.L(186.0f));
            this.C1.j0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        jv4 jv4Var = this.N0;
        geb gebVar = this.B0;
        if (jv4Var != null) {
            boolean z2 = gebVar != null && gebVar.i();
            jv4 jv4Var2 = this.N0;
            if (z2 == jv4Var2.Q) {
                return;
            } else {
                jv4Var = jv4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (jv4Var != null) {
            v();
        }
        jv4 jv4Var3 = new jv4(this, this.c, this.b, this.a, this.n2, z, !z, gebVar != null && gebVar.i());
        this.N0 = jv4Var3;
        jv4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(gebVar.i());
        this.N0.setMaxCount(Math.min(10, hm2.b() - gebVar.getFilledCount()));
        this.N0.setOnBackClickListener(new bdb(this, (byte) 17));
        byte b = 2;
        this.N0.setOnSelectListener(new up2(this, z, b));
        this.N0.setOnSelectMultipleListener(new kj6(this, b));
        u66 u66Var = this.m2;
        if (u66Var != null) {
            as0 as0Var = this.N0.e;
            as0Var.B = u66Var;
            as0Var.k0();
        }
        this.n.addView(this.N0, dve.e(-1, -1, op7.D1));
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
        zab zabVar;
        heb hebVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        hd9 renderView;
        feb febVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.w1 != null) {
            return;
        }
        heb hebVar2 = this.Y0;
        Pair<Integer, Integer> paintSize = hebVar2.getPaintSize();
        zab zabVar2 = this.L1;
        Bitmap decodeFile = (zabVar2 == null || !(zabVar2.c || zabVar2.g || this.I1 != null) || (file2 = zabVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        zab zabVar3 = this.L1;
        boolean z6 = false;
        if (zabVar3 == null || (!(zabVar3.c || zabVar3.g || this.I1 != null) || (file = zabVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                feb febVar2 = this.i0;
                int measuredWidth = febVar2.getMeasuredWidth();
                int measuredHeight = febVar2.getMeasuredHeight();
                zabVar = this.L1;
                if (zabVar != null || zabVar.M) {
                    hebVar = hebVar2;
                    z2 = false;
                } else {
                    hebVar = hebVar2;
                    z2 = true;
                }
                File file3 = zabVar != null ? null : zabVar.L;
                if (zabVar == null && zabVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (zabVar != null || zabVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = hebVar.getOrientation();
                zab zabVar4 = this.L1;
                ArrayList arrayList = zabVar4 != null ? zabVar4.T0 : null;
                dq6 dq6Var = new dq6();
                n10 n10Var = this.t0;
                heb hebVar3 = this.Y0;
                Activity activity = this.b;
                boolean z7 = z4;
                wdb wdbVar = new wdb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, zabVar4, measuredWidth, measuredHeight, dq6Var, this.s0, this.a, n10Var, hebVar3);
                this.w1 = wdbVar;
                zab zabVar5 = this.L1;
                wdbVar.setHasAudio(zabVar5 == null && zabVar5.y != null);
                this.w1.setBlurManager(this.s0);
                this.r.addView(this.w1);
                renderView = this.w1.getRenderView();
                this.x1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    febVar = febVar2;
                    febVar.addView(this.x1);
                } else {
                    febVar = febVar2;
                }
                renderInputView = this.w1.getRenderInputView();
                this.y1 = renderInputView;
                if (renderInputView != null) {
                    febVar.addView(renderInputView);
                }
                textDimView = this.w1.getTextDimView();
                this.z1 = textDimView;
                if (textDimView != null) {
                    febVar.addView(textDimView);
                }
                entitiesView = this.w1.getEntitiesView();
                this.A1 = entitiesView;
                if (entitiesView != null) {
                    febVar.addView(entitiesView);
                }
                selectionEntitiesView = this.w1.getSelectionEntitiesView();
                this.B1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    febVar.addView(selectionEntitiesView);
                }
                V();
                this.w1.setOnDoneButtonClickedListener(new bdb(this, (byte) 13));
                this.w1.setOnCancelButtonClickedListener(new bdb(this, (byte) 14));
                wdb wdbVar2 = this.w1;
                wdbVar2.H0.setVisibility(0);
                wdbVar2.E0.setVisibility(0);
                wdbVar2.F0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        feb febVar22 = this.i0;
        int measuredWidth2 = febVar22.getMeasuredWidth();
        int measuredHeight2 = febVar22.getMeasuredHeight();
        zabVar = this.L1;
        if (zabVar != null) {
        }
        hebVar = hebVar2;
        z2 = false;
        if (zabVar != null) {
        }
        if (zabVar == null) {
        }
        z3 = false;
        if (zabVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = hebVar.getOrientation();
        zab zabVar42 = this.L1;
        ArrayList arrayList2 = zabVar42 != null ? zabVar42.T0 : null;
        dq6 dq6Var2 = new dq6();
        n10 n10Var2 = this.t0;
        heb hebVar32 = this.Y0;
        Activity activity2 = this.b;
        boolean z72 = z4;
        wdb wdbVar3 = new wdb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, zabVar42, measuredWidth2, measuredHeight2, dq6Var2, this.s0, this.a, n10Var2, hebVar32);
        this.w1 = wdbVar3;
        zab zabVar52 = this.L1;
        wdbVar3.setHasAudio(zabVar52 == null && zabVar52.y != null);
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
        this.w1.setOnDoneButtonClickedListener(new bdb(this, (byte) 13));
        this.w1.setOnCancelButtonClickedListener(new bdb(this, (byte) 14));
        wdb wdbVar22 = this.w1;
        wdbVar22.H0.setVisibility(0);
        wdbVar22.E0.setVisibility(0);
        wdbVar22.F0.setVisibility(0);
    }

    public final void u(boolean z) {
        d19 d19Var = this.D0;
        if (d19Var != null) {
            d19Var.f = null;
            Utilities.e.a((a19) d19Var.h);
            this.D0 = null;
            geb gebVar = this.B0;
            if (gebVar != null) {
                gebVar.c.b(null);
            }
        }
        ww9 ww9Var = this.E0;
        if (ww9Var != null) {
            ww9Var.G = null;
            ww9Var.H = null;
            ww9Var.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new bdb(this, (byte) 9));
                return;
            }
            b0(new bdb(this, (byte) 10));
            this.C0.destroy(true, null);
            hm.B2(this.C0);
            geb gebVar2 = this.B0;
            if (gebVar2 != null) {
                gebVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        jv4 jv4Var = this.N0;
        if (jv4Var == null) {
            return;
        }
        this.n.removeView(jv4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        qsa qsaVar = this.p2;
        if (qsaVar != null) {
            qsaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        kb8 kb8Var = this.C1;
        if (kb8Var == null) {
            return;
        }
        kb8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        feb febVar = this.i0;
        if (textureView != null) {
            febVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        bb8 bb8Var = this.F1;
        if (bb8Var != null) {
            febVar.removeView(bb8Var);
            this.F1 = null;
        }
        db8 db8Var = this.G1;
        if (db8Var != null) {
            febVar.removeView(db8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        wdb wdbVar = this.w1;
        if (wdbVar != null) {
            wdbVar.H0.removeAllViews();
            wdb wdbVar2 = this.w1;
            id1 id1Var = wdbVar2.a2;
            if (id1Var != null) {
                id1Var.b.c();
                je4 je4Var = id1Var.c;
                if (je4Var != null) {
                    je4Var.f = null;
                    v31 v31Var = (v31) je4Var.g;
                    if (v31Var != null) {
                        v31Var.b();
                        je4Var.g = null;
                    }
                    id1Var.c = null;
                }
            }
            wdbVar2.E0.h();
            wdbVar2.H0.setVisibility(8);
            wdbVar2.G0.setVisibility(8);
            wdbVar2.u0.postRunnable(new qi6((byte) 12));
            az7 az7Var = wdbVar2.e2;
            if (az7Var != null) {
                az7Var.dismiss();
            }
            zn2 zn2Var = wdbVar2.J1;
            if (zn2Var != null) {
                zn2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            hd9 hd9Var = this.x1;
            feb febVar = this.i0;
            if (hd9Var != null) {
                febVar.removeView(hd9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                febVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                febVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                febVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                febVar.removeView(view4);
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
