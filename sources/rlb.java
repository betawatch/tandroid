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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class rlb implements ax7 {
    public static rlb K2;
    public String A0;
    public mk9 A1;
    public boolean A2;
    public g8c B0;
    public View B1;
    public bkb B2;
    public vjb C0;
    public View C1;
    public l23 C2;
    public vm2 D0;
    public View D1;
    public final nkb D2;
    public final glb E0;
    public View E1;
    public boolean E2;
    public xkb F0;
    public cj8 F1;
    public boolean F2;
    public w89 G0;
    public final aj8 G1;
    public boolean G2;
    public final d96 H;
    public final c4a H0;
    public TextureView H1;
    public clb H2;
    public ValueAnimator I;
    public final sre I0;
    public si8 I1;
    public float I2;
    public nlb J;
    public final tre J0;
    public ui8 J1;
    public ValueAnimator J2;
    public float K;
    public final an2 K0;
    public File K1;
    public final RectF L;
    public final sre L0;
    public ArrayList L1;
    public float M;
    public final zm2 M0;
    public ArrayList M1;
    public boolean N;
    public final lhf N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public fib O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public kz4 Q0;
    public long Q1;
    public long R;
    public lu3 R0;
    public boolean R1;
    public boolean S;
    public final vf9 S0;
    public int S1;
    public final cp T;
    public final w61 T0;
    public boolean T1;
    public Runnable U;
    public final pkb U0;
    public boolean U1;
    public rbf V;
    public final hp4 V0;
    public boolean V1;
    public int W;
    public final hp4 W0;
    public boolean W1;
    public int X;
    public final wm5 X0;
    public float X1;
    public int Y;
    public final wm5 Y0;
    public int Y1;
    public boolean Z;
    public final e5g Z0;
    public boolean Z1;
    public final y73 a;
    public boolean a0;
    public final an5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final hlb b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final rqe d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final chf e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final pw8 f1;
    public boolean f2;
    public final RectF g0;
    public final ilb g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final okb h1;
    public boolean h2;
    private final Path i0;
    public final vt3 i1;
    public Runnable i2;
    public byte j0;
    public ic9 j1;
    public AnimatorSet j2;
    public int k0;
    public final lc9 k1;
    public ufb k2;
    public final flb l0;
    public ic9 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final qlb n;
    public final LinearLayout n0;
    public final u91 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final an5 o1;
    public boolean o2;
    public final c3b p0;
    public final an5 p1;
    public wb6 p2;
    public final FrameLayout q0;
    public final an5 q1;
    public rv6 q2;
    public final klb r;
    public final hp4 r0;
    public final an5 r1;
    public ValueAnimator r2;
    public final jp4 s;
    public final eca s0;
    public final qw8 s1;
    public sza s2;
    public final bwa t0;
    public final j4f t1;
    public Boolean t2;
    public xjb u0;
    public nd1 u1;
    public ekb u2;
    public final tn0 v0;
    public dlb v1;
    public AnimatorSet v2;
    public boolean w;
    public final p20 w0;
    public elb w1;
    public boolean w2;
    public long x;
    public final vv8 x0;
    public final rqe x1;
    public int x2;
    public jlb y;
    public boolean y0;
    public final w61 y1;
    public ArrayList y2;
    public long z0;
    public wkb z1;
    public olb z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [nkb] */
    public rlb(Activity activity, int i) {
        y73 y73Var = new y73();
        this.a = y73Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new cp((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new vjb();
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
        skb skbVar = new skb(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new rz4() { // from class: nkb
            @Override // rz4
            public final void a(oz4 oz4Var, int[] iArr) {
                vf9 vf9Var = rlb.this.S0;
                if (vf9Var != null) {
                    vf9Var.h();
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
        nm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        qlb qlbVar = new qlb(this, activity);
        this.n = qlbVar;
        byte b = 7;
        ikb ikbVar = new ikb(this, b);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(qlbVar, ikbVar);
        this.n.setFocusable(true);
        byte b2 = 2;
        this.n.setImportantForAccessibility(2);
        jp4 jp4Var = new jp4(activity, windowManager, this.n, layoutParams);
        this.s = jp4Var;
        jp4Var.a(new alb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        qlb qlbVar2 = this.n;
        klb klbVar = new klb(this, activity);
        this.r = klbVar;
        qlbVar2.addView(klbVar);
        klb klbVar2 = this.r;
        flb flbVar = new flb(this, activity);
        this.l0 = flbVar;
        klbVar2.addView(flbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new tn0(this.l0);
        this.w0 = new p20();
        klb klbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        klbVar3.addView(frameLayout);
        klb klbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        klbVar4.addView(frameLayout2);
        klb klbVar5 = this.r;
        c3b c3bVar = new c3b((byte) 5, activity, this);
        this.p0 = c3bVar;
        klbVar5.addView(c3bVar);
        byte b3 = 8;
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        klb klbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        klbVar6.addView(frameLayout3);
        o41.a(this.n, new o00((byte) 16));
        glb glbVar = new glb(this, activity, this.v0, this.r, y73Var);
        this.E0 = glbVar;
        qlb qlbVar3 = this.n;
        Objects.requireNonNull(qlbVar3);
        glbVar.setCancelGestures(new vib(qlbVar3, (byte) 4));
        this.E0.setResetState(new bkb(this, (byte) 22));
        this.l0.addView(this.E0, euh.e(-1, -1, ex7.D1));
        this.E0.setOnClickListener(new ckb(this, (byte) 14));
        flb flbVar2 = this.l0;
        boolean z = this.N;
        flbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        flb flbVar3 = this.l0;
        float M = nm.M(12.0f);
        hk hkVar = uif.a;
        flbVar3.setOutlineProvider(new sif(0, M));
        this.l0.setClipToOutline(true);
        bkb bkbVar = new bkb(this, (byte) 23);
        aj8 aj8Var = new aj8(activity);
        aj8Var.a = new TextPaint(1);
        aj8Var.b = new TextPaint(1);
        i63 i63Var = i63.h;
        aj8Var.s = new sn(aj8Var, 0L, 350L, i63Var);
        aj8Var.M = new zh8(aj8Var, b2);
        aj8Var.y = bkbVar;
        this.G1 = aj8Var;
        hlb hlbVar = new hlb(this, activity, this.v0, this.w0);
        this.b1 = hlbVar;
        hlbVar.setCollageView(this.E0);
        hlb hlbVar2 = this.b1;
        hlbVar2.w = new bkb(this, (byte) 24);
        byte b4 = 25;
        hlbVar2.setOnTapListener(new bkb(this, b4));
        this.b1.setVisibility(8);
        hlb hlbVar3 = this.b1;
        hlbVar3.R = new bkb(this, (byte) 26);
        this.l0.addView(hlbVar3, euh.e(-1, -1, ex7.D1));
        this.l0.addView(this.G1, euh.e(-1, -1, ex7.D1));
        qlb qlbVar4 = this.n;
        byte b5 = 14;
        byte b6 = 5;
        ilb ilbVar = new ilb(this, activity, qlbVar4, qlbVar4, this.r, y73Var, this.v0);
        this.g1 = ilbVar;
        ilbVar.setAccount(i);
        this.g1.setUiBlurBitmap(new xha(b4));
        o41.a(this.p0, new tz(this, (byte) 24));
        this.g1.setOnHeightUpdate(new dkb(this, b5));
        this.g1.setOnPeriodUpdate(new dkb(this, b6));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new dkb(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new dkb(this, b));
        vv8 vv8Var = new vv8(b5, activity, this);
        this.x0 = vv8Var;
        this.r.addView(vv8Var);
        rqe rqeVar = new rqe(activity, this.r, this.l0, y73Var, this.v0);
        this.d1 = rqeVar;
        rqeVar.setOnTimelineClick(new bkb(this, (byte) 18));
        this.d1.setOnHeightChange(new bkb(this, (byte) 19));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, euh.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d1.setTimeHintContainer(this.c1);
        chf chfVar = new chf(activity);
        this.e1 = chfVar;
        chfVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, euh.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, euh.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, euh.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        rqe rqeVar2 = new rqe(activity, this.r, this.l0, y73Var, this.v0);
        this.x1 = rqeVar2;
        rqeVar2.b1 = true;
        rqeVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, euh.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        okb okbVar = new okb(this, activity, y73Var, this.v0);
        this.h1 = okbVar;
        okbVar.setVisibility(8);
        this.p0.addView(this.h1, euh.e(-1, -2, 85));
        hp4 hp4Var = new hp4(activity);
        this.r0 = hp4Var;
        hp4Var.setContentDescription(fj6.M0(2131754874, null));
        hp4 hp4Var2 = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        hp4Var2.setScaleType(scaleType);
        this.r0.setImageResource(R.drawable.msg_photo_back);
        hp4 hp4Var3 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hp4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(yle.d0(553648127, 1, -1));
        this.r0.setOnClickListener(new ckb(this, (byte) 3));
        this.m0.addView(this.r0, euh.e(56, 56, 51));
        this.s.a(this.r0);
        eca ecaVar = new eca(activity, i);
        this.s0 = ecaVar;
        ecaVar.a(false, false);
        this.s0.setOnClickListener(new rz8(this, activity, (byte) 29));
        this.m0.addView(this.s0, euh.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        bwa bwaVar = new bwa(activity);
        this.t0 = bwaVar;
        bwaVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(nm.o());
        this.t0.l(fj6.M0(2131745884, null), false);
        this.t0.getPaint().setShadowLayer(nm.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(nm.M(144.0f));
        this.m0.addView(this.t0, euh.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, euh.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        dkb dkbVar = new dkb(this, b3);
        qlb qlbVar5 = this.n;
        vt3 vt3Var = new vt3(activity);
        vt3Var.x = true;
        vt3Var.y = true;
        vt3Var.h = dkbVar;
        vt3Var.a = i;
        vt3Var.b = qlbVar5;
        vt3Var.setScaleType(scaleType);
        vt3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        vt3Var.setBackground(yle.d0(553648127, 1, -1));
        vt3Var.setVisibility(8);
        vt3Var.setAlpha(0.0f);
        vt3Var.setOnClickListener(new uh3(vt3Var, (byte) 6));
        vt3Var.f = new yj2(nm.M(18.0f), nm.M(2.0f), -1);
        vt3Var.d();
        this.i1 = vt3Var;
        an5 an5Var = new an5(activity, 1);
        an5Var.p(1.0f, -71.0f);
        an5Var.d = 2000L;
        an5Var.b0 = false;
        an5Var.L.r(true, false);
        this.o1 = an5Var;
        an5Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        this.m0.addView(this.o1, euh.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        lc9 lc9Var = new lc9(activity);
        this.k1 = lc9Var;
        lc9Var.setScaleType(scaleType);
        lc9 lc9Var2 = this.k1;
        fib fibVar = this.O1;
        lc9Var2.setImageResource((fibVar == null || !fibVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(yle.d0(553648127, 1, -1));
        this.k1.setOnClickListener(new ckb(this, (byte) 4));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        u91 u91Var = new u91(activity);
        this.n1 = u91Var;
        u91Var.setBackground(yle.d0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new ckb(this, b6));
        this.n0.addView(this.n1, euh.r(46, 56, 53));
        this.n0.addView(this.k1, euh.r(46, 56, 53));
        this.n0.addView(this.i1, euh.e(46, 56, 53));
        sre sreVar = new sre(activity);
        this.I0 = sreVar;
        sreVar.setBackground(yle.d0(553648127, 1, -1));
        this.I0.setOnClickListener(new ckb(this, (byte) 6));
        this.I0.setOnLongClickListener(new ku(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, euh.e(56, 56, 53));
        tre treVar = new tre(activity);
        this.J0 = treVar;
        treVar.setContentDescription(fj6.M0(2131754882, null));
        this.J0.setOnClickListener(new ckb(this, b));
        boolean g0 = qv3.g0(activity);
        this.J0.setVisibility(g0 ? 0 : 8);
        this.J0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, euh.e(56, 56, 53));
        an2 an2Var = new an2(activity);
        this.K0 = an2Var;
        an2Var.setContentDescription(fj6.M0(2131754891, null));
        this.K0.setBackground(yle.d0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (vm2) vm2.a().get(6);
        }
        this.K0.setOnClickListener(new ckb(this, b3));
        this.K0.a(new wm2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, euh.e(56, 56, 53));
        sre sreVar2 = new sre(activity);
        this.L0 = sreVar2;
        sreVar2.setContentDescription(fj6.M0(2131754890, null));
        this.L0.setBackground(yle.d0(553648127, 1, -1));
        this.L0.a(new wm2(new vm2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        byte b7 = 9;
        this.L0.setOnClickListener(new ckb(this, b7));
        this.s.a(this.L0);
        this.m0.addView(this.L0, euh.e(56, 56, 53));
        zm2 zm2Var = new zm2(activity, this.s);
        this.M0 = zm2Var;
        zm2Var.a.B0(6);
        this.M0.setSelected((vm2) null);
        this.M0.setOnLayoutClick(new dkb(this, b7));
        this.m0.addView(this.M0, euh.e(-1, 56, 53));
        an5 an5Var2 = new an5(activity, 1);
        an5Var2.p(1.0f, -20.0f);
        an5Var2.d = 5000L;
        an5Var2.j(true);
        an5Var2.v(fj6.M0(2131744133, null));
        an5Var2.u0 = new uua(b3);
        this.p1 = an5Var2;
        an5Var2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        this.m0.addView(this.p1, euh.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        an5 an5Var3 = new an5(activity, 2);
        an5Var3.p(0.0f, 28.0f);
        an5Var3.d = 5000L;
        an5Var3.r(true);
        this.q1 = an5Var3;
        this.m0.addView(an5Var3, euh.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        an5 an5Var4 = new an5(activity, 1);
        an5Var4.p(1.0f, -20.0f);
        an5Var4.d = 5000L;
        an5Var4.v(fj6.M0(2131744120, null));
        this.r1 = an5Var4;
        an5Var4.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        this.m0.addView(this.r1, euh.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        lhf lhfVar = new lhf(activity);
        Paint paint = new Paint(1);
        lhfVar.a = paint;
        Paint paint2 = new Paint(1);
        lhfVar.b = paint2;
        lhfVar.e = new sn(lhfVar, 0L, 250L, i63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        uo uoVar = new uo(false, true, true);
        lhfVar.c = uoVar;
        uoVar.n(0.3f, 250L, i63Var);
        uoVar.w(nm.M(13.0f));
        uoVar.u(-1);
        uoVar.x(nm.o());
        uoVar.setCallback(lhfVar);
        uoVar.b = 1;
        lhfVar.a(0L, false);
        this.N0 = lhfVar;
        i0(false, false);
        this.m0.addView(this.N0, euh.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        vf9 vf9Var = new vf9(activity);
        this.S0 = vf9Var;
        vf9Var.setDelegate(skbVar);
        vf9 vf9Var2 = this.S0;
        boolean z2 = this.S1 == 1;
        vf9Var2.r0 = -1.0f;
        vf9Var2.s0 = z2;
        vf9Var2.invalidate();
        this.o0.addView(this.S0, euh.e(-1, 100, 87));
        this.s.a(this.S0);
        this.S0.e(true, this.E0.i() ? this.E0.getFilledProgress() : 0.0f);
        w61 w61Var = new w61(y73Var, activity, true);
        this.T0 = w61Var;
        w61Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(fj6.M0(2131748424, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, euh.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new ckb(this, (byte) 10));
        an5 an5Var5 = new an5(activity, 3);
        an5Var5.r(true);
        an5Var5.v(fj6.M0(2131744131, null));
        an5Var5.h = nm.M(320.0f);
        an5Var5.d = 5000L;
        an5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = an5Var5;
        this.o0.addView(an5Var5, euh.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        e5g e5gVar = new e5g(activity);
        this.Z0 = e5gVar;
        e5gVar.Q = false;
        e5gVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, euh.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new ikb(this, b3));
        e5g e5gVar2 = this.Z0;
        this.X1 = 0.0f;
        e5gVar2.b(false, 0.0f);
        c4a c4aVar = new c4a(activity, i, new bkb(this, (byte) 21));
        this.H0 = c4aVar;
        c4aVar.c = new dkb(this, (byte) 10);
        this.o0.addView(c4aVar, euh.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        pkb pkbVar = new pkb(this, activity);
        this.U0 = pkbVar;
        pkbVar.setOnSwitchModeListener(new dkb(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new dkb(this, (byte) 12));
        this.q0.addView(this.U0, euh.e(-1, 48, 55));
        this.s.a(this.U0);
        hp4 hp4Var4 = new hp4(activity);
        this.V0 = hp4Var4;
        hp4Var4.setContentDescription(fj6.M0(2131754747, null));
        this.V0.setImageResource(R.drawable.stream_flip);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(yle.d0(553648127, 1, -1));
        this.q0.addView(this.V0, euh.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new ckb(this, (byte) 11));
        hp4 hp4Var5 = new hp4(activity);
        this.W0 = hp4Var5;
        hp4Var5.setContentDescription(fj6.M0(2131748426, null));
        this.W0.setImageResource(R.drawable.stream_settings);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(yle.d0(553648127, 1, -1));
        this.q0.addView(this.W0, euh.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new ckb(this, (byte) 12));
        wm5 wm5Var = new wm5(activity);
        this.X0 = wm5Var;
        this.q0.addView(wm5Var, euh.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        wm5 wm5Var2 = new wm5(activity);
        this.Y0 = wm5Var2;
        wm5Var2.a.t(fj6.M0(2131744119, null), false, true);
        wm5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, euh.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        w61 w61Var2 = new w61(y73Var, activity, true);
        w61Var2.setRoundRadius(24);
        this.y1 = w61Var2;
        w61Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(fj6.M0(2131744105, null), false, true);
        this.y1.setOnClickListener(new ckb(this, (byte) 13));
        this.q0.addView(this.y1, euh.d(-1, 48.0f, ex7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        pw8 pw8Var = new pw8(activity);
        pw8Var.b = new ArrayList();
        pw8Var.e = true;
        pw8Var.h = true;
        View view = new View(activity);
        pw8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        pw8Var.addView(view, euh.e(-1, -1, ex7.D1));
        pw8Var.a(0, R.drawable.media_draw, fj6.M0(2131754809, null));
        pw8Var.a(2, R.drawable.msg_photo_sticker, fj6.M0(2131754751, null));
        pw8Var.a(1, R.drawable.msg_photo_text2, fj6.M0(2131754802, null));
        pw8Var.a(3, R.drawable.media_crop, fj6.M0(2131751622, null));
        pw8Var.a(4, R.drawable.msg_photo_settings, fj6.M0(2131754806, null));
        String M0 = fj6.M0(2131745163, null);
        pw8Var.d = M0;
        pw8Var.e = true;
        ow8 ow8Var = new ow8(pw8Var, activity, M0, true);
        pw8Var.c = ow8Var;
        ow8Var.setContentDescription(fj6.M0(2131745163, null));
        pw8Var.addView(pw8Var.c, euh.c(-2.0f, -2));
        pw8Var.e();
        this.f1 = pw8Var;
        pw8Var.setVisibility(8);
        this.f1.setOnClickListener(new dkb(this, (byte) 13));
        this.q0.addView(this.f1, euh.e(-1, 52, 23));
        j4f j4fVar = new j4f(activity);
        this.t1 = j4fVar;
        j4fVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, euh.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        qw8 qw8Var = new qw8(activity, i, y73Var);
        this.s1 = qw8Var;
        this.l0.addView(qw8Var, euh.e(-1, -1, ex7.D1));
        m0(false);
    }

    public static rlb D(Activity activity, int i) {
        rlb rlbVar = K2;
        if (rlbVar != null && (rlbVar.b != activity || rlbVar.c != i)) {
            rlbVar.p(false);
            rlbVar = null;
            K2 = null;
        }
        if (rlbVar != null) {
            return rlbVar;
        }
        rlb rlbVar2 = new rlb(activity, i);
        K2 = rlbVar2;
        return rlbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = h50.e(context, R.drawable.story_camera);
        int M = nm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new blb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        rlb rlbVar = K2;
        if (rlbVar != null) {
            rlbVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        fib fibVar = this.O1;
        if (fibVar != null) {
            return fibVar.r();
        }
        return 1;
    }

    public final String B() {
        xkb xkbVar = this.F0;
        if (xkbVar == null || xkbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.F0.isFrontface() || this.F0.getCameraSession().hasFlashModes()) {
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.y2.get(this.x2);
    }

    public final lu3 C() {
        if (this.R0 == null) {
            lu3 lu3Var = new lu3(this.b);
            this.R0 = lu3Var;
            this.o0.addView(lu3Var, euh.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        xkb xkbVar = this.F0;
        if (xkbVar == null || xkbVar.getCameraSession() == null) {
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
            ic9 ic9Var = new ic9(R.raw.sun_outline, nm.M(28.0f), nm.M(28.0f), true, null);
            this.l1 = ic9Var;
            ic9Var.h = true;
            fib fibVar = this.O1;
            byte b = 0;
            if (fibVar == null || !fibVar.y0) {
                ic9Var.L(0);
                this.l1.I(0);
            } else {
                ic9Var.I(35);
                this.l1.L(36);
            }
            this.l1.d0 = true;
            int u0 = yle.u0(yle.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(yle.d0(553648127, 1, -1));
            this.m1.setOnClickListener(new ckb(this, b));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, euh.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        wkb wkbVar = this.z1;
        if (wkbVar == null) {
            return;
        }
        this.z2 = null;
        wkbVar.getTopLayout().setAlpha(0.0f);
        this.z1.getTopLayout().setTranslationY(-nm.M(16.0f));
        this.z1.getBottomLayout().setAlpha(0.0f);
        this.z1.getBottomLayout().setTranslationY(nm.M(48.0f));
        this.z1.getWeightChooserView().setTranslationX(-nm.M(32.0f));
        this.z1.setVisibility(8);
    }

    public final boolean H() {
        return !this.e2 && (this.E0.i() ? this.E0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        kz4 kz4Var;
        if (this.a0 || (kz4Var = this.Q0) == null) {
            return false;
        }
        return kz4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) nm.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + nm.m)));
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
        fib fibVar;
        fib fibVar2;
        w61 w61Var;
        bwa bwaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        fib fibVar3;
        fib fibVar4;
        fib fibVar5;
        fib fibVar6;
        xkb xkbVar;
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
        pw8 pw8Var = this.f1;
        if (pw8Var != null) {
            pw8Var.b(i == 1, z);
        }
        zm2 zm2Var = this.M0;
        i0(i == 0 && this.S1 == 1 && !zm2Var.e && !H(), z);
        if (i != 1) {
            this.e1.a(z);
        }
        c0(this.r0, !zm2Var.e, z);
        c0(this.I0, (this.e2 || i != 0 || zm2Var.e || this.c2 == null || H()) ? false : true, z);
        boolean z2 = this.e2;
        glb glbVar = this.E0;
        c0(this.J0, (z2 || i != 0 || (xkbVar = this.F0) == null || !xkbVar.a || zm2Var.e || glbVar.i()) ? false : true, true);
        c0(this.K0, (this.e2 || i != 0 || zm2Var.e) ? false : true, z);
        m0(z);
        vt3 vt3Var = this.i1;
        u91 u91Var = this.n1;
        lc9 lc9Var = this.k1;
        rqe rqeVar = this.x1;
        rqe rqeVar2 = this.d1;
        w61 w61Var2 = this.y1;
        bwa bwaVar2 = this.t0;
        ilb ilbVar = this.g1;
        wm5 wm5Var = this.Y0;
        wm5 wm5Var2 = this.X0;
        c4a c4aVar = this.H0;
        hlb hlbVar = this.b1;
        c3b c3bVar = this.p0;
        pkb pkbVar = this.U0;
        vf9 vf9Var = this.S0;
        if (!z) {
            xkb xkbVar2 = this.F0;
            if (xkbVar2 != null) {
                xkbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            hlbVar.setAlpha(((i != 1 || glbVar.i()) && i != 2) ? 0.0f : 1.0f);
            glbVar.setAlpha((i == 0 || (i == 1 && glbVar.i())) ? 1.0f : 0.0f);
            vf9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            vf9Var.setTranslationY(i == 0 ? 0.0f : nm.M(16.0f));
            c4aVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            pkbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            pkbVar.setTranslationY((i != 0 || H()) ? nm.M(16.0f) : 0.0f);
            wm5Var2.setAlpha((i == 0 && this.e2 && !H()) ? 1.0f : 0.0f);
            wm5Var.setAlpha((i == 0 && !this.e2 && H()) ? 0.6f : 0.0f);
            c3bVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            c3bVar.setTranslationY((i == 1 || i == 2) ? 0.0f : nm.M(12.0f));
            ilbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            lc9Var.setAlpha((i == 1 && this.S1 == 1) ? 1.0f : 0.0f);
            u91Var.setAlpha((i != 1 || (this.S1 != 1 && ((fibVar2 = this.O1) == null || TextUtils.isEmpty(fibVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            vt3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.m1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (fibVar = this.O1) != null && fibVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            rqeVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            rqeVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            bwaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            w61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.m2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        xkb xkbVar3 = this.F0;
        if (xkbVar3 != null) {
            w61Var = w61Var2;
            bwaVar = bwaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(xkbVar3, (Property<xkb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            w61Var = w61Var2;
            bwaVar = bwaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || glbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(hlbVar, (Property<hlb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && glbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(glbVar, (Property<glb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(vf9Var, (Property<vf9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : nm.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(vf9Var, (Property<vf9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(c4aVar, (Property<c4a, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(pkbVar, (Property<pkb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(pkbVar, (Property<pkb, Float>) property2, (i != 0 || H()) ? nm.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(wm5Var2, (Property<wm5, Float>) property, (i == 0 && this.e2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(wm5Var, (Property<wm5, Float>) property, (i == 0 && !this.e2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(c3bVar, (Property<c3b, Float>) property, ((i == 1 && ((fibVar6 = this.O1) == null || fibVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((fibVar5 = this.O1) == null || fibVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = nm.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(c3bVar, (Property<c3b, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(ilbVar, (Property<ilb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(bwaVar, (Property<bwa, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(w61Var, (Property<w61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(rqeVar2, (Property<rqe, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(rqeVar, (Property<rqe, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(u91Var, (Property<u91, Float>) property, (i == 1 || (this.S1 != 1 && ((fibVar4 = this.O1) == null || TextUtils.isEmpty(fibVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(vt3Var, (Property<vt3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.m1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (fibVar3 = this.O1) != null && fibVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<e5g, Float>) property, 0.0f));
                this.m2.playTogether(arrayList);
                this.m2.addListener(new tkb(this, b, i));
                this.m2.setDuration(460L);
                this.m2.setInterpolator(i63.h);
                this.m2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(c3bVar, (Property<c3b, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(ilbVar, (Property<ilb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(bwaVar, (Property<bwa, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(w61Var, (Property<w61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(rqeVar2, (Property<rqe, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(rqeVar, (Property<rqe, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(u91Var, (Property<u91, Float>) property, (i == 1 || (this.S1 != 1 && ((fibVar4 = this.O1) == null || TextUtils.isEmpty(fibVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(vt3Var, (Property<vt3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.m1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<e5g, Float>) property, 0.0f));
        this.m2.playTogether(arrayList);
        this.m2.addListener(new tkb(this, b, i));
        this.m2.setDuration(460L);
        this.m2.setInterpolator(i63.h);
        this.m2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.W1 || this.O1 == null) {
            return;
        }
        ufb ufbVar = this.k2;
        if (ufbVar != null) {
            nm.r(ufbVar);
        }
        this.l2 = true;
        this.W1 = true;
        this.k2 = new ufb(this, runnable, (byte) 22);
        hlb hlbVar = this.b1;
        hlbVar.setAlpha(0.0f);
        hlbVar.setVisibility(0);
        hlbVar.n(this.O1, this.k2, j);
        hlbVar.q(this.O1, false);
        nm.i3(this.k2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        fib fibVar;
        fib fibVar2;
        fib fibVar3;
        wkb wkbVar;
        fib fibVar4;
        wkb wkbVar2;
        wkb wkbVar3;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ilb ilbVar = this.g1;
            if (ilbVar != null && ilbVar.R1) {
                ilbVar.Q1 = false;
                ilbVar.z(false, false);
                return false;
            }
            if (this.U1) {
                vf9 vf9Var = this.S0;
                if (vf9Var.v0) {
                    vf9Var.v0 = false;
                    vf9Var.z0 = SystemClock.elapsedRealtime();
                    vf9Var.y0 = true;
                    ((skb) vf9Var.a).e(false);
                    vf9Var.N.c(false);
                    vf9Var.O.c(false);
                    vf9Var.P.c(false);
                    vf9Var.invalidate();
                    return false;
                }
            } else if (!this.T1 && !ilbVar.p()) {
                okb okbVar = this.h1;
                if (okbVar.Q) {
                    okbVar.d(false, true);
                    return false;
                }
                kz4 kz4Var = this.Q0;
                if (kz4Var != null) {
                    r7 r7Var = kz4Var.K;
                    if (r7Var == null || !r7Var.w()) {
                        d(false);
                        this.q2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = r7Var.getSearchField();
                    if (kz4Var.w.c()) {
                        nm.x1(searchField);
                        return false;
                    }
                    kz4Var.y.H(r7Var.U(true));
                    return false;
                }
                if (this.k0 != 0 || (wkbVar3 = this.z1) == null || !wkbVar3.r0()) {
                    if (this.k0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.j0;
                    glb glbVar = this.E0;
                    if (b == 0) {
                        ArrayList arrayList = glbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((en2) obj).n != null) {
                                glbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.j0 == 1 && (((fibVar2 = this.O1) == null || (!fibVar2.n && !fibVar2.u)) && !this.y0)) {
                        if (fibVar2 != null && fibVar2.g && ((wkbVar2 = this.z1) == null || !wkbVar2.l0())) {
                            fib fibVar5 = this.O1;
                            if (!fibVar5.j) {
                            }
                        }
                        wkb wkbVar4 = this.z1;
                        if (wkbVar4 == null || !wkbVar4.r0()) {
                            if (this.z0 == 0 && (((this.P1 && !glbVar.i() && (((wkbVar = this.z1) == null || !wkbVar.l0()) && ((fibVar4 = this.O1) == null || fibVar4.Z0 == null))) || !this.f1.h) && (((fibVar3 = this.O1) == null || !fibVar3.g || (!fibVar3.n && !fibVar3.u)) && !this.y0 && (fibVar3 == null || !fibVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.z0 != 0) {
                                p(true);
                                return false;
                            }
                            y73 y73Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, y73Var, this.b);
                            String M0 = fj6.M0(2131751328, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            zeVar.X = fj6.M0(2131746810, null);
                            fib fibVar6 = this.O1;
                            if (fibVar6 != null && !fibVar6.g && !fibVar6.o) {
                                alertDialog$Builder.h(fj6.M0(fibVar6.c ? 2131744069 : 2131743901, null), new ikb(this, (byte) 9));
                            }
                            fib fibVar7 = this.O1;
                            alertDialog$Builder.j(fj6.M0((fibVar7 == null || !fibVar7.c || fibVar7.g) ? 2131751329 : 2131744102, null), new ikb(this, (byte) 10));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            zeVar.show();
                            View d = zeVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = yle.k7;
                                ane.X((TextView) d, i2, y73Var);
                                qw9 W = yle.W(so2.p(yle.u0(i2, y73Var), 51), 6, 6);
                                wme g = ane.g(i2, 51);
                                d.setBackground(W);
                                ane.j(d, W, null, g, y73Var);
                            }
                        }
                    }
                    if (this.j0 != 2 || (fibVar = this.O1) == null || fibVar.b0) {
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
        vf9 vf9Var = this.S0;
        if (i == 0) {
            u(false);
            vf9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        ilb ilbVar = this.g1;
        c3b c3bVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            c3bVar.setVisibility(i2 == 1 ? 0 : 8);
            ilbVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        chf chfVar = this.e1;
        hlb hlbVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            c3bVar.setVisibility(i2 == 2 ? 0 : 8);
            this.k1.setVisibility(8);
            this.n1.setVisibility(8);
            this.i1.setVisibility(8);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            hlbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.d1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.t0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            j4f j4fVar = this.t1;
            j4fVar.setAlpha(0.0f);
            j4fVar.setVisibility(8);
            chfVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        aj8 aj8Var = this.G1;
        if (i2 == 1) {
            fib fibVar = this.O1;
            if (fibVar == null || !fibVar.n) {
                t();
                G();
            }
            if (aj8Var != null) {
                aj8Var.setAllowTouch(false);
            }
            hlbVar.x(2, false);
            hlbVar.x(3, false);
            hlbVar.x(4, false);
            hlbVar.x(5, false);
            hlbVar.x(7, false);
            fib fibVar2 = this.O1;
            j = 0;
            chfVar.setVisibility((fibVar2 == null || fibVar2.h0 < 30000) ? 8 : 0);
            c3bVar.setAlpha(1.0f);
            c3bVar.setTranslationY(0.0f);
            fib fibVar3 = this.O1;
            ilbVar.setVisibility((fibVar3 == null || fibVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            lu3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            fd3 fd3Var = C.h;
            if (fd3Var != null) {
                nm.r(fd3Var);
            }
            fd3 fd3Var2 = new fd3((Object) C, (byte) 22);
            C.h = fd3Var2;
            nm.i3(fd3Var2, 3500L);
            vf9Var.h();
        }
        this.Z1 = false;
        if (aj8Var != null) {
            aj8Var.setAllowTouch(i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1));
        }
        if (ilbVar != null) {
            ilbVar.h0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            zz6.e0(i4).E(0);
            zz6.e0(i4).Z0(false, true, false, 0);
            zz6.e0(i4).Z0(false, true, false, 2);
            xfb S1 = mk7.w1(i4).S1();
            if (S1.Q == j) {
                S1.R();
            }
            mk7.w1(i4).S1().T();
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
        glb glbVar;
        ?? r8;
        CharSequence charSequence;
        int i3;
        int i4;
        SpannableStringBuilder append;
        String str;
        fib fibVar;
        boolean z;
        String str2;
        tw8 tw8Var;
        h16 h16Var;
        boolean z2;
        fib fibVar2;
        lc9 lc9Var;
        CharSequence charSequence2;
        boolean z3;
        fib fibVar3;
        boolean z4;
        iz n;
        fib fibVar4;
        udf textureView;
        fib fibVar5;
        glb glbVar2 = this.E0;
        if (i2 == 0) {
            a0(false);
            vf9 vf9Var = this.S0;
            vf9Var.setVisibility(0);
            if (vf9Var != null) {
                vf9Var.g(false);
            }
            this.U0.setVisibility(0);
            e5g e5gVar = this.Z0;
            e5gVar.setVisibility(0);
            e5gVar.setAlpha(0.0f);
            this.N0.a(0L, true);
            fib fibVar6 = this.O1;
            if (fibVar6 != null) {
                fibVar6.i(false);
                this.O1 = null;
            }
            if (glbVar2 != null) {
                glbVar2.b();
                vf9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new bkb(this, (byte) 11));
            lu3 lu3Var = this.R0;
            if (lu3Var != null) {
                lu3Var.setVisibility(8);
            }
            this.a1.f(true);
            an5 an5Var = this.p1;
            if (an5Var != null) {
                an5Var.f(true);
            }
        }
        rqe rqeVar = this.d1;
        c3b c3bVar = this.p0;
        lc9 lc9Var2 = this.k1;
        pw8 pw8Var = this.f1;
        hlb hlbVar = this.b1;
        ilb ilbVar = this.g1;
        bwa bwaVar = this.t0;
        int i5 = this.c;
        if (i2 == 1 || i == 1) {
            fib fibVar7 = i2 == 1 ? this.O1 : null;
            vt3 vt3Var = this.i1;
            vt3Var.setEntry(fibVar7);
            int i6 = this.S1;
            glbVar = glbVar2;
            u91 u91Var = this.n1;
            if (i6 == 1) {
                lc9Var2.setVisibility(0);
                fib fibVar8 = this.O1;
                f0(fibVar8 != null && fibVar8.Y, false);
                u91Var.setVisibility(0);
                hlbVar.x(-9982, false);
                ((pp8) u91Var.c).a(hlbVar.j(), false);
                bwaVar.setRightPadding(nm.M(144.0f));
                r8 = 0;
            } else {
                fib fibVar9 = this.O1;
                if (fibVar9 == null || TextUtils.isEmpty(fibVar9.y)) {
                    r8 = 0;
                    bwaVar.setRightPadding(nm.M(48.0f));
                } else {
                    lc9Var2.setVisibility(8);
                    r8 = 0;
                    u91Var.setVisibility(0);
                    ((pp8) u91Var.c).a(true, false);
                    bwaVar.setRightPadding(nm.M(48.0f));
                }
            }
            vt3Var.setVisibility(r8);
            fib fibVar10 = this.O1;
            if (fibVar10 == null || !fibVar10.u) {
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            pw8Var.setVisibility(r8);
            hlbVar.setVisibility(r8);
            fib fibVar11 = this.O1;
            ilbVar.setVisibility(((fibVar11 == null || fibVar11.J0 == 0) && this.z0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.c1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            fib fibVar12 = this.O1;
            layoutParams.bottomMargin = nm.M(((fibVar12 == null || fibVar12.J0 == 0) && this.z0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            c3bVar.setVisibility(0);
            c3bVar.clearFocus();
            fib fibVar13 = this.O1;
            ilbVar.A(fibVar13 == null ? 86400 : fibVar13.I0, false);
            ilbVar.setPeriodVisible(!mk7.w1(i5).R3() && ((fibVar = this.O1) == null || !fibVar.g));
            fib fibVar14 = this.O1;
            ilbVar.setHasRoundVideo((fibVar14 == null || fibVar14.o0 == null) ? false : true);
            if (ilbVar == null) {
                charSequence = "";
                i3 = i5;
            } else {
                fib fibVar15 = this.O1;
                if (fibVar15 == null || !fibVar15.n) {
                    charSequence = "";
                    i3 = i5;
                    ilbVar.v(null, null);
                } else {
                    ukc ukcVar = fibVar15.q;
                    if (ukcVar instanceof llc) {
                        String r = faf.r(mk7.w1(i5).b2(Long.valueOf(ukcVar.user_id)));
                        fib fibVar16 = this.O1;
                        charSequence = "";
                        append = new SpannableStringBuilder(dc7.x6()).append((CharSequence) " ").append((CharSequence) r);
                        fibVar16.p = append;
                        i4 = i5;
                    } else {
                        charSequence = "";
                        i4 = i5;
                        bxb O0 = mk7.w1(i5).O0(Long.valueOf(-gj3.n(ukcVar)));
                        CharSequence charSequence3 = O0 == null ? charSequence : O0.title;
                        fib fibVar17 = this.O1;
                        append = new SpannableStringBuilder(dc7.x6()).append((CharSequence) " ").append(charSequence3);
                        fibVar17.p = append;
                    }
                    String str3 = this.O1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(fj6.M0(2131744155, null));
                        i3 = i4;
                        spannableString.setSpan(new zv4((byte) 6), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    ilbVar.v(append, str);
                }
            }
            fib fibVar18 = this.O1;
            boolean z5 = (fibVar18 != null && fibVar18.v() && this.O1.t()) ? false : true;
            boolean z6 = rqeVar.n0;
            rqeVar.n0 = z5;
            rqeVar.m0.g(z5, true);
            rqeVar.invalidate();
        } else {
            glbVar = glbVar2;
            charSequence = "";
            i3 = i5;
        }
        w61 w61Var = this.y1;
        rqe rqeVar2 = this.x1;
        int i7 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            bwaVar.setVisibility(0);
            rqeVar2.setVisibility(0);
            fib fibVar19 = this.O1;
            if (fibVar19 == null || !fibVar19.b0) {
                str2 = null;
            } else {
                str2 = null;
                bwaVar.l(fj6.M0(2131745886, null), false);
            }
            c3bVar.setVisibility(0);
            w61Var.setVisibility(0);
            i7 = 2;
        } else {
            str2 = null;
            z = false;
        }
        if (i2 == i7) {
            bwaVar.l(fj6.M0(2131745886, str2), z);
        }
        okb okbVar = this.h1;
        if (i2 == 1) {
            this.R1 = z;
            fib fibVar20 = this.O1;
            boolean z7 = (fibVar20 == null || fibVar20.J0 == 0) ? false : true;
            boolean z8 = fibVar20 != null && fibVar20.g;
            String M0 = fj6.M0(z8 ? 2131751277 : z7 ? 2131743219 : 2131747786, null);
            boolean z9 = !z7;
            boolean z10 = z8;
            if (TextUtils.equals(M0, pw8Var.d) && z9 == pw8Var.e) {
                lc9Var = lc9Var2;
            } else {
                pw8Var.removeView(pw8Var.c);
                lc9Var = lc9Var2;
                Context context = pw8Var.getContext();
                pw8Var.d = M0;
                pw8Var.e = z9;
                ow8 ow8Var = new ow8(pw8Var, context, M0, z9);
                pw8Var.c = ow8Var;
                ow8Var.setContentDescription(M0);
                pw8Var.addView(pw8Var.c, euh.c(-2.0f, -2));
                pw8Var.e();
            }
            rqeVar2.setVisibility(8);
            w61Var.setVisibility(8);
            if (!this.l2) {
                fib fibVar21 = this.O1;
                if (fibVar21 == null || !fibVar21.u) {
                    hlbVar.set(fibVar21);
                } else {
                    hlbVar.l(fibVar21);
                }
            }
            this.l2 = false;
            ilbVar.f.getEditText().setOnPremiumMenuLockClickListener(mk7.w1(i3).q5() ? null : new bkb(this, (byte) 12));
            okbVar.setVisibility(this.L1 == null ? 8 : 0);
            ArrayList arrayList = this.L1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.N1;
                ArrayList arrayList3 = this.M1;
                okbVar.d(false, false);
                okbVar.c = arrayList;
                okbVar.d = arrayList2;
                okbVar.e = arrayList3;
                okbVar.x = new mie(Integer.toString(arrayList.size()), 20.0f, nm.r1("fonts/num.otf"));
                okbVar.O = new mie(fj6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                okbVar.b.j3.O(false);
                okbVar.setSelected(this.L1.indexOf(this.O1));
            }
            rqeVar.setMaxCount((z7 || z10 || this.L1 != null || ((fibVar5 = this.O1) != null && (fibVar5.v() || !this.O1.K))) ? 1 : 3);
            if (i != 2) {
                fib fibVar22 = this.O1;
                if (fibVar22 == null || !(fibVar22.c || fibVar22.g || this.y0)) {
                    ilbVar.c0 = true;
                    charSequence2 = charSequence;
                    ilbVar.f.setText(charSequence2);
                    fib fibVar23 = this.O1;
                    pw8Var.d(4, fibVar23 != null || ((!fibVar23.u || fibVar23.K) && !fibVar23.v()));
                    boolean z11 = z21.a;
                    pw8Var.d(3, false);
                    if (!this.R1 && !ilbVar.o()) {
                        xfb S1 = mk7.w1(i3).S1();
                        int A = A();
                        n = S1.n();
                        if (n != null || !n.a(S1.a, A) || ((fibVar4 = this.O1) != null && (fibVar4.g || fibVar4.J0 != 0))) {
                            z3 = true;
                            pw8Var.setShareEnabled(z3);
                            fib fibVar24 = this.O1;
                            lc9Var.setImageResource((fibVar24 == null && fibVar24.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            hlbVar.setVisibility(0);
                            rqeVar.setVisibility(0);
                            bwaVar.setVisibility(0);
                            bwaVar.setTranslationX(0.0f);
                            fibVar3 = this.O1;
                            if (fibVar3 == null) {
                                if (fibVar3.J0 != 0) {
                                    bwaVar.l(charSequence2, false);
                                } else if (fibVar3.g) {
                                    bwaVar.l(fj6.M0(2131745885, null), false);
                                    h16Var = null;
                                    tw8Var = hlbVar;
                                    z2 = true;
                                } else if (fibVar3.u) {
                                    bwaVar.l(fj6.M0(2131745883, null), false);
                                } else if (fibVar3.n) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    int i8 = i3;
                                    fe0 fe0Var = new fe0(32.0f, i8, bwaVar);
                                    bwaVar.setTranslationX(-nm.M(6.0f));
                                    SpannableString spannableString2 = new SpannableString("a");
                                    spannableString2.setSpan(fe0Var, 0, 1, 33);
                                    if (this.O1.q instanceof llc) {
                                        k2d b2 = mk7.w1(i8).b2(Long.valueOf(this.O1.q.user_id));
                                        fe0Var.e(b2);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append((CharSequence) faf.r(b2));
                                        tw8Var = hlbVar;
                                    } else {
                                        tw8Var = hlbVar;
                                        bxb O02 = mk7.w1(i8).O0(Long.valueOf(-gj3.n(this.O1.q)));
                                        fe0Var.b(O02);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append(O02 != null ? O02.title : charSequence2);
                                    }
                                    bwaVar.l(spannableStringBuilder, false);
                                    h16Var = null;
                                    z2 = true;
                                } else {
                                    z4 = false;
                                }
                                tw8Var = hlbVar;
                                h16Var = null;
                                z2 = true;
                            } else {
                                z4 = false;
                            }
                            tw8Var = hlbVar;
                            h16Var = null;
                            bwaVar.l(fj6.M0(2131745884, null), z4);
                            z2 = true;
                        }
                    }
                    z3 = false;
                    pw8Var.setShareEnabled(z3);
                    fib fibVar242 = this.O1;
                    lc9Var.setImageResource((fibVar242 == null && fibVar242.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    hlbVar.setVisibility(0);
                    rqeVar.setVisibility(0);
                    bwaVar.setVisibility(0);
                    bwaVar.setTranslationX(0.0f);
                    fibVar3 = this.O1;
                    if (fibVar3 == null) {
                    }
                    tw8Var = hlbVar;
                    h16Var = null;
                    bwaVar.l(fj6.M0(2131745884, null), z4);
                    z2 = true;
                } else {
                    if (fibVar22.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    fib fibVar25 = this.O1;
                    if (fibVar25.K && fibVar25.a1 != null && (textureView = hlbVar.getTextureView()) != null) {
                        textureView.setDelegate(new ikb(this, (byte) 2));
                    }
                    ilbVar.setText(this.O1.C0);
                }
            }
            charSequence2 = charSequence;
            fib fibVar232 = this.O1;
            pw8Var.d(4, fibVar232 != null || ((!fibVar232.u || fibVar232.K) && !fibVar232.v()));
            boolean z112 = z21.a;
            pw8Var.d(3, false);
            if (!this.R1) {
                xfb S12 = mk7.w1(i3).S1();
                int A2 = A();
                n = S12.n();
                if (n != null) {
                }
                z3 = true;
                pw8Var.setShareEnabled(z3);
                fib fibVar2422 = this.O1;
                lc9Var.setImageResource((fibVar2422 == null && fibVar2422.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                hlbVar.setVisibility(0);
                rqeVar.setVisibility(0);
                bwaVar.setVisibility(0);
                bwaVar.setTranslationX(0.0f);
                fibVar3 = this.O1;
                if (fibVar3 == null) {
                }
                tw8Var = hlbVar;
                h16Var = null;
                bwaVar.l(fj6.M0(2131745884, null), z4);
                z2 = true;
            }
            z3 = false;
            pw8Var.setShareEnabled(z3);
            fib fibVar24222 = this.O1;
            lc9Var.setImageResource((fibVar24222 == null && fibVar24222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            hlbVar.setVisibility(0);
            rqeVar.setVisibility(0);
            bwaVar.setVisibility(0);
            bwaVar.setTranslationX(0.0f);
            fibVar3 = this.O1;
            if (fibVar3 == null) {
            }
            tw8Var = hlbVar;
            h16Var = null;
            bwaVar.l(fj6.M0(2131745884, null), z4);
            z2 = true;
        } else {
            tw8Var = hlbVar;
            h16Var = null;
            z2 = true;
        }
        if (i == z2) {
            h16 h16Var2 = ilbVar.Y0;
            if (h16Var2 != null) {
                h16Var2.v();
                ilbVar.Y0 = h16Var;
            }
            this.o1.f(z2);
            if (okbVar.Q) {
                okbVar.d(false, z2);
            }
        }
        if (i2 == 2 && (fibVar2 = this.O1) != null) {
            long j = fibVar2.e0;
            if (j < 0) {
                fibVar2.e0 = 0L;
                j = 0;
            }
            this.Q1 = j;
            long duration = tw8Var.getDuration() < 100 ? this.O1.h0 : tw8Var.getDuration();
            fib fibVar26 = this.O1;
            if (fibVar26.h0 <= 0) {
                fibVar26.h0 = duration;
            }
            File file = fibVar26.Z0;
            if (file == null) {
                file = fibVar26.L;
            }
            String absolutePath = file.getAbsolutePath();
            fib fibVar27 = this.O1;
            this.x1.u(false, absolutePath, fibVar27.h0, fibVar27.P);
            fib fibVar28 = this.O1;
            float f = duration;
            long j2 = (long) (fibVar28.Z * f);
            long j3 = (long) (fibVar28.a0 * f);
            rqeVar2.d1 = j2;
            rqeVar2.e1 = j3;
            lqe lqeVar = rqeVar2.h;
            if (lqeVar != null) {
                lqeVar.a(true);
            }
            h9b h9bVar = new h9b(this, (byte) 3);
            rqeVar2.setDelegate(new h39(h9bVar, (byte) 18));
            float max = (this.Q1 / Math.max(1L, duration)) * 0.96f;
            rqeVar2.setVideoLeft(max);
            rqeVar2.setVideoRight(0.04f + max);
            h9bVar.a(Boolean.TRUE, Float.valueOf(max));
        }
        aj8 aj8Var = this.G1;
        if (aj8Var != null) {
            aj8Var.setAllowTouch(false);
        }
        an5 an5Var2 = this.q1;
        if (an5Var2 != null) {
            an5Var2.f(true);
        }
        o41.e();
        if (ilbVar != null) {
            ad1 ad1Var = ilbVar.f;
            ad1Var.l();
            ad1Var.m(true);
            ilbVar.h0 = true;
        }
        if (tw8Var != null) {
            tw8Var.x(8, i2 != 1);
        }
        wkb wkbVar = this.z1;
        if (wkbVar != null) {
            wkbVar.setCoverPreview(i2 != 1);
        }
        an5 an5Var3 = this.r1;
        if (an5Var3 != null) {
            an5Var3.f(true);
        }
        glbVar.setPreview(i2 == 1 && glbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            flb flbVar = this.l0;
            flbVar.setAlpha(1.0f);
            flbVar.setTranslationX(0.0f);
            flbVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        bkb bkbVar = this.B2;
        if (bkbVar != null) {
            bkbVar.run();
            this.B2 = null;
        } else {
            P();
        }
        fib fibVar = this.O1;
        if (fibVar != null) {
            if (fibVar.n) {
                t();
                G();
                r();
            } else if (fibVar.u) {
                if (fibVar.K) {
                    this.b1.t(fibVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        kk9 kk9Var;
        boolean z = false;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.B2 = new bkb(this, (byte) 8);
            }
        }
        ilb ilbVar = this.g1;
        if (ilbVar != null) {
            ilbVar.f.v();
        }
        vf9 vf9Var = this.S0;
        if (vf9Var != null) {
            vf9Var.h();
        }
        byte b = 1;
        qw8 qw8Var = this.s1;
        if (qw8Var != null) {
            xfb S1 = mk7.w1(qw8Var.a).S1();
            flc flcVar = (flc) S1.i.f(t9f.h(S1.a).n);
            qw8Var.b = S1.b.m() + (flcVar != null ? flcVar.stories.size() : 0) + 1;
            qw8Var.c.invalidate();
        }
        wkb wkbVar = this.z1;
        if (wkbVar != null && (kk9Var = wkbVar.s0.d) != null) {
            kk9Var.postRunnable(kk9Var.x);
        }
        hlb hlbVar = this.b1;
        if (hlbVar != null) {
            hlbVar.x(0, false);
        }
        qu3 qu3Var = mk7.w1(this.c).S1().w;
        if (qu3Var.c || qu3Var.d) {
            return;
        }
        qu3Var.d = true;
        mu3 mu3Var = new mu3(qu3Var, b);
        cn7 c0 = cn7.c0(qu3Var.a);
        c0.a.b(new lh7((Object) c0, z, (Object) mu3Var, (byte) 18));
    }

    public final void Q(int i, int i2) {
        wkb wkbVar;
        dlb dlbVar;
        elb elbVar;
        wkb wkbVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (wkbVar2 = this.z1) != null) {
            wkbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (wkbVar = this.z1) != null) {
            wkbVar.H0.setLayerType(0, null);
        }
        aj8 aj8Var = this.G1;
        if (aj8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            aj8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            dlb dlbVar2 = this.v1;
            if (dlbVar2 != null) {
                dlbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (dlbVar = this.v1) != null) {
            dlbVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            dlb dlbVar3 = this.v1;
            dlbVar3.y = null;
            g53 g53Var = dlbVar3.f;
            g53Var.P = null;
            g53Var.d = null;
            g53Var.N = false;
            dlbVar3.d.setVisibility(8);
            dlbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            elb elbVar2 = this.w1;
            if (elbVar2 != null) {
                elbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (elbVar = this.w1) == null) {
            return;
        }
        elbVar.setVisibility(8);
        this.w1.setAppearProgress(0.0f);
        elb elbVar3 = this.w1;
        elbVar3.b = null;
        g53 g53Var2 = elbVar3.h;
        g53Var2.P = null;
        g53Var2.d = null;
        g53Var2.N = false;
        elbVar3.e.setVisibility(8);
        elbVar3.setVisibility(8);
    }

    public final void R(mlb mlbVar) {
        iz n;
        qlb qlbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (mk7.w1(i).B2()) {
            csg.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (qlbVar = this.n) != null && qlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            nm.x3(windowManager, qlbVar, layoutParams);
            windowManager.addView(qlbVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = mk7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (mlbVar != null) {
            this.J = mlbVar;
            this.N = mlbVar.a;
            rectF.set(mlbVar.c);
            this.K = mlbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = nm.M(100.0f);
            Point point = nm.q;
            rectF.set(0.0f, M, point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
        }
        klb klbVar = this.r;
        klbVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        klbVar.setTranslationX(0.0f);
        klbVar.setTranslationY(0.0f);
        klbVar.b(0.0f);
        klbVar.setScaleX(1.0f);
        klbVar.setScaleY(1.0f);
        this.O = 0.0f;
        nm.i2(this.b);
        e(1.0f, true, new bkb(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(llb llbVar, fib fibVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (mk7.w1(i).B2()) {
            csg.b(i);
            return;
        }
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            nm.x3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.O1 = fibVar;
        this.S1 = fibVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (llbVar != null) {
            this.J = llbVar;
            this.N = llbVar.a;
            rectF.set(llbVar.c);
            this.K = llbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = nm.M(100.0f);
            Point point = nm.q;
            rectF.set(0.0f, M, point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
        }
        klb klbVar = this.r;
        klbVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        klbVar.setTranslationX(0.0f);
        klbVar.setTranslationY(0.0f);
        klbVar.b(0.0f);
        klbVar.setScaleX(1.0f);
        klbVar.setScaleY(1.0f);
        this.O = 0.0f;
        nm.i2(this.b);
        fib fibVar2 = this.O1;
        if (fibVar2 != null) {
            this.g1.setText(fibVar2.C0);
        }
        K(new bkb(this, (byte) 2), j);
        J(this.O1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.f1.b(false, false);
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void T() {
        h16 h16Var;
        byte b = 1;
        hlb hlbVar = this.b1;
        if (hlbVar != null) {
            hlbVar.x(4, true);
        }
        ilb ilbVar = this.g1;
        if (ilbVar != null && (h16Var = ilbVar.Y0) != null) {
            h16Var.v();
            ilbVar.Y0 = null;
        }
        dv8 dv8Var = new dv8((e) new ykb(this, (byte) 1), 14, false);
        dv8Var.setOnDismissListener(new lkb(this, b));
        dv8Var.show();
    }

    public final void U(llb llbVar, fib fibVar) {
        iz n;
        qlb qlbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (mk7.w1(i).B2()) {
            csg.b(i);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (qlbVar = this.n) != null && qlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            nm.x3(windowManager, qlbVar, layoutParams);
            windowManager.addView(qlbVar, layoutParams);
            g0();
        }
        this.O1 = fibVar;
        gb1.a(i, fibVar);
        fib fibVar2 = this.O1;
        int i2 = (fibVar2 == null || !fibVar2.K) ? 0 : 1;
        this.S1 = i2;
        this.w0.g = fibVar2 != null && fibVar2.u && i2 == 1;
        if (this.z0 == 0 && (n = mk7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (llbVar != null) {
            this.J = llbVar;
            this.N = llbVar.a;
            rectF.set(llbVar.c);
            this.K = llbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = nm.M(100.0f);
            Point point = nm.q;
            rectF.set(0.0f, M, point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
        }
        klb klbVar = this.r;
        klbVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        klbVar.setTranslationX(0.0f);
        klbVar.setTranslationY(0.0f);
        klbVar.b(0.0f);
        klbVar.setScaleX(1.0f);
        klbVar.setScaleY(1.0f);
        this.O = 0.0f;
        nm.i2(this.b);
        fib fibVar3 = this.O1;
        if (fibVar3 != null) {
            this.g1.setText(fibVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new bkb(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        mk9 mk9Var = this.A1;
        if (mk9Var != null) {
            mk9Var.bringToFront();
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
        j4f j4fVar = this.t1;
        if (j4fVar != null) {
            j4fVar.bringToFront();
        }
        aj8 aj8Var = this.G1;
        if (aj8Var != null) {
            aj8Var.bringToFront();
        }
        si8 si8Var = this.I1;
        if (si8Var != null) {
            si8Var.bringToFront();
        }
        ui8 ui8Var = this.J1;
        if (ui8Var != null) {
            ui8Var.bringToFront();
        }
        qw8 qw8Var = this.s1;
        if (qw8Var != null) {
            qw8Var.bringToFront();
        }
        nd1 nd1Var = this.u1;
        if (nd1Var != null) {
            nd1Var.bringToFront();
        }
    }

    public final void W(fib fibVar, boolean z) {
        fib fibVar2;
        boolean z2;
        if (fibVar == null || this.b1.getWidth() <= 0 || this.b1.getHeight() <= 0) {
            return;
        }
        File file = z ? fibVar.O0 : fibVar.N0;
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
        nm.n0 = true;
        view.draw(canvas);
        nm.n0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        udf textureView = this.b1.getTextureView();
        if (fibVar.K && !fibVar.u && textureView != null) {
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
        File file2 = fibVar.Q0;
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
                ug4.g(e, true);
            }
        }
        File file3 = fibVar.P0;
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
                ug4.g(e2, true);
            }
        }
        wkb wkbVar = this.z1;
        if (wkbVar != null && wkbVar.v0 != null) {
            canvas.save();
            canvas.scale(f, f);
            wkb wkbVar2 = this.z1;
            wkbVar2.m0 = true;
            m78 m78Var = wkbVar2.v0;
            m78Var.a = true;
            m78Var.draw(canvas);
            wkb wkbVar3 = this.z1;
            wkbVar3.v0.a = false;
            wkbVar3.m0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = fib.w(this.c, "jpg");
        if (z) {
            fibVar2 = fibVar;
            z2 = z;
            Utilities.g.b(new li7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) fibVar2, (byte) 23));
        } else {
            fibVar2 = fibVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                ug4.g(e3, true);
            }
        }
        if (!z2) {
            fibVar2.N0 = w;
        }
        fibVar2.b1 = createScaledBitmap;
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
        iz n;
        ?? r17;
        int i;
        xjb xjbVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (xjbVar != null) {
            xjbVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        oy0 oy0Var = oy0.H;
        if (z) {
            vt3 vt3Var = this.i1;
            vt3Var.getClass();
            vt3Var.c(fj6.N0("VideoConvertFail"));
            oy0Var.a();
            ow8 ow8Var = this.f1.c;
            int i2 = -this.Y1;
            this.Y1 = i2;
            nm.F3(i2, ow8Var, null);
            return;
        }
        ilb ilbVar = this.g1;
        if (ilbVar != null && ilbVar.o()) {
            oy0Var.a();
            vo voVar = ilbVar.w;
            int i3 = -this.Y1;
            this.Y1 = i3;
            nm.F3(i3, voVar, null);
            ilbVar.e();
            return;
        }
        fib fibVar = this.O1;
        int i4 = this.c;
        byte b = 0;
        if ((fibVar == null || (!fibVar.g && fibVar.J0 == 0)) && (n = mk7.w1(i4).j0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = mk7.w1(i4).q5();
        y73 y73Var = this.a;
        boolean z2 = true;
        if (ilbVar != null && !this.O1.D0) {
            CharSequence text = ilbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((pke[]) spannable.getSpans(0, text.length(), pke.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new v41(this.n, y73Var).Q(R.raw.voip_invite, 36, nm.S2(fj6.M0(2131743997, null), yle.Rc, 0, new mkb(this, (byte) 2), y73Var)).k(true);
                    int i5 = -this.Y1;
                    this.Y1 = i5;
                    nm.F3(i5, ilbVar, null);
                    return;
                }
            }
        }
        fib fibVar2 = this.O1;
        if (fibVar2.g || fibVar2.J0 != 0) {
            fibVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.R != 0) {
            fibVar2.v0 = mk7.w1(i4).n1(this.R);
        }
        hlb hlbVar = this.b1;
        hlbVar.x(3, true);
        xjb xjbVar2 = new xjb(this.b, this.O1.I0, y73Var);
        xjbVar2.N0(this.O1.E0);
        xjbVar2.M0(this.O1.v0);
        xjbVar2.y1 = this.Q;
        xjbVar2.N1 = new dkb(this, (byte) 15);
        xjbVar2.A0(!this.E0.i());
        ArrayList arrayList = this.M1;
        xjbVar2.J0(arrayList == null ? this.O1.r() : arrayList.size());
        xjbVar2.H0(false);
        CharSequence text2 = ilbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (c7f c7fVar : (c7f[]) ((Spanned) text2).getSpans(0, text2.length(), c7f.class)) {
                if (c7fVar != null) {
                    try {
                        k2d b2 = mk7.w1(i4).b2(Long.valueOf(Long.parseLong(c7fVar.getURL())));
                        if (b2 != null && !faf.D(b2) && faf.p(b2) != null && !arrayList2.contains(b2)) {
                            arrayList2.add(faf.p(b2));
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
                        TLObject g2 = mk7.w1(i4).g2(charSequence);
                        if (g2 instanceof k2d) {
                            k2d k2dVar = (k2d) g2;
                            if (!k2dVar.bot && !faf.D(k2dVar)) {
                                i = i4;
                                if (k2dVar.id != 777000 && !faf.B(k2dVar) && !arrayList2.contains(charSequence)) {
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
                TLObject g22 = mk7.w1(i8).g2(charSequence2);
                r17 = z4;
                if (g22 instanceof k2d) {
                    k2d k2dVar2 = (k2d) g22;
                    r17 = z4;
                    if (!k2dVar2.bot) {
                        r17 = z4;
                        if (!faf.D(k2dVar2)) {
                            r17 = z4;
                            if (k2dVar2.id != 777000) {
                                r17 = z4;
                                if (!faf.B(k2dVar2)) {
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
        xjbVar2.L1 = arrayList2;
        xjbVar2.P1 = new dkb(this, (byte) 16);
        xjbVar2.Q1 = new dkb(this, (byte) 17);
        xjbVar2.M1 = new ikb(this, (byte) 11);
        this.u0 = xjbVar2;
        fib fibVar3 = this.O1;
        if (fibVar3.K) {
            if (hlbVar != null && !fibVar3.f0 && this.j0 != 2) {
                fibVar3.e0 = hlbVar.getCurrentPosition();
                dkb dkbVar = new dkb(this, (byte) 18);
                mk9 mk9Var = this.A1;
                View view = this.D1;
                View[] viewArr = new View[3];
                viewArr[0] = hlbVar;
                viewArr[r17] = mk9Var;
                viewArr[2] = view;
                hlbVar.g(dkbVar, viewArr);
            }
            xjb xjbVar3 = this.u0;
            Bitmap bitmap = this.O1.g0;
            bkb bkbVar = new bkb(this, (byte) 28);
            if (bitmap != null) {
                xjbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            xjbVar3.U1 = bitmapDrawable;
            xjbVar3.V1 = bkbVar;
            os1 os1Var = xjbVar3.k1;
            if (os1Var != null) {
                for (View view2 : os1Var.getViewPages()) {
                    if (view2 instanceof sjb) {
                        sjb sjbVar = (sjb) view2;
                        sjbVar.h(false);
                        sjbVar.f(false);
                    }
                }
            }
        }
        this.u0.setOnDismissListener(new lkb(this, b));
        this.u0.show();
    }

    public final void Y(nlb nlbVar) {
        int i = 0;
        RectF rectF = this.L;
        if (nlbVar != null) {
            this.J = nlbVar;
            this.N = nlbVar.a;
            rectF.set(nlbVar.c);
            this.K = nlbVar.b;
        } else {
            this.J = null;
            this.N = false;
            float M = nm.M(100.0f);
            Point point = nm.q;
            rectF.set(0.0f, M, point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, ex7.w1);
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
                    wo2 wo2Var = new wo2(new ColorDrawable(-14540254), mutate);
                    int M = nm.M(64.0f);
                    int M2 = nm.M(64.0f);
                    wo2Var.e = M;
                    wo2Var.f = M2;
                    this.E0.setCameraThumb(wo2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = yle.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, yle.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder X2 = nm.X2(fj6.M0(2131746840, null));
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.X = X2;
                        alertDialog$Builder.j(fj6.M0(2131746832, null), new ikb(this, (byte) 5));
                        alertDialog$Builder.g(fj6.M0(2131751695, null), null);
                        zeVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, ex7.v1);
                    this.A2 = true;
                }
            }
            if (this.w2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new bkb(this, (byte) 15));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = sz4.a().c;
        nkb nkbVar = this.D2;
        if (!arrayList.contains(nkbVar)) {
            arrayList.add(nkbVar);
        }
        int i = this.c;
        ex7.f(i).a(this, ex7.H5);
        ex7.f(i).a(this, ex7.e3);
    }

    public final void b0(Runnable runnable) {
        xkb xkbVar = this.F0;
        if (xkbVar == null || xkbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new bfb((Object) this, (Object) this.F0.getTextureView().getBitmap(), (Object) runnable, (byte) 8));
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
        klb klbVar = this.r;
        float f = klbVar.a;
        float f2 = klbVar.b;
        klbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new jz1(this, f, f2, (byte) 9));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(i63.h);
        this.n2.addListener(new ukb(this, (byte) 0));
        this.n2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new vkb(this, (byte) 1)).setListener(new yx((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(i63.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        lu3 lu3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            kz4 kz4Var = this.Q0;
            byte b = 0;
            if (kz4Var == null) {
                if (z) {
                    s(false);
                }
                kz4Var = this.Q0;
                if (kz4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (kz4Var.b0) {
                this.u2 = new ekb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            sza szaVar = this.s2;
            if (szaVar != null) {
                szaVar.d();
                this.s2 = null;
            }
            kz4 kz4Var2 = this.Q0;
            if (kz4Var2 == null) {
                if (z) {
                    s(false);
                }
                kz4Var2 = this.Q0;
                if (kz4Var2 == null) {
                    return;
                }
            }
            kz4Var2.O = false;
            if (z && (lu3Var = this.R0) != null) {
                lu3Var.a(false);
            }
            klb klbVar = this.r;
            if (klbVar != null) {
                klbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.Q0.setImportantForAccessibility(z ? 0 : 4);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            qlb qlbVar = this.n;
            float height = z ? 0.0f : (qlbVar.getHeight() - this.Q0.h()) + (nm.n * 2.5f);
            qlbVar.getHeight();
            kz4 kz4Var3 = this.Q0;
            kz4Var3.O = !z;
            this.o2 = this.n2 == null;
            byte b3 = 2;
            if (z) {
                sza szaVar2 = new sza(kz4Var3, sza.p, height);
                this.s2 = szaVar2;
                szaVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new m32(this, height, b3));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new jkb(this, b));
                this.r2.addListener(new ukb(this, b2));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(i63.h);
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
            ug4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // ax7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        iz n;
        if (i == ex7.H5) {
            vf9 vf9Var = this.S0;
            if (vf9Var == null || this.Z1) {
                return;
            }
            vf9Var.h();
            return;
        }
        if (i == ex7.e3) {
            byte b = this.j0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = mk7.w1(i3).S1().n()) != null && n.a(i3, 1)) {
                    fib fibVar = this.O1;
                    if (fibVar == null || fibVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.R1 && !this.g1.o()) {
                xfb S1 = mk7.w1(i3).S1();
                int A = A();
                iz n2 = S1.n();
                if (n2 != null) {
                    if (n2.a(S1.a, A)) {
                        fib fibVar2 = this.O1;
                        if (fibVar2 != null) {
                            if (!fibVar2.g) {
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
        klb klbVar = this.r;
        if (!z) {
            this.P = null;
            this.M = f;
            i();
            klbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.T.d();
        ex7.e().k(ex7.l1, 512);
        this.P = Float.valueOf(this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.I = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new jkb(this, b));
        this.I.addListener(new gp4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.I.setDuration(250L);
            this.I.setInterpolator(i63.h);
        } else if (f > 0.0f || klbVar.a < nm.M(20.0f)) {
            this.I.setDuration(300L);
            this.I.setInterpolator(new qc4((byte) 1));
        } else if (f >= 0.0f || !this.S) {
            this.I.setDuration(400L);
            this.I.setInterpolator(i63.h);
        } else {
            this.I.setDuration(200L);
            this.I.setInterpolator(i63.h);
            this.S = false;
        }
        this.I.start();
    }

    public final void e0(String str) {
        int i;
        sre sreVar = this.I0;
        sreVar.clearAnimation();
        xkb xkbVar = this.F0;
        if ((xkbVar != null && xkbVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(sreVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                sreVar.setContentDescription(fj6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            sreVar.setContentDescription(fj6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                sreVar.setContentDescription(fj6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            sreVar.setContentDescription(fj6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (sreVar.n != i) {
            sreVar.n = i;
            ValueAnimator valueAnimator = sreVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                sreVar.r = null;
            }
            sreVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(sreVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        zm2 zm2Var;
        if (z) {
            an5 an5Var = this.p1;
            if (an5Var != null) {
                an5Var.f(true);
            }
            an5 an5Var2 = this.q1;
            if (an5Var2 != null) {
                an5Var2.f(true);
            }
            an5 an5Var3 = this.o1;
            if (an5Var3 != null) {
                an5Var3.f(true);
            }
            an5 an5Var4 = this.a1;
            if (an5Var4 != null) {
                an5Var4.f(true);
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
        if (z && (zm2Var = this.M0) != null && zm2Var.e) {
            zm2Var.a(false, z2);
        }
        m0(z2);
        pkb pkbVar = this.U0;
        wm5 wm5Var = this.Y0;
        wm5 wm5Var2 = this.X0;
        if (!z2) {
            wm5Var2.setAlpha((z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
            wm5Var2.setTranslationY((z && this.j0 == 0 && !H()) ? 0.0f : nm.M(16.0f));
            wm5Var.setAlpha((!z && this.j0 == 0 && H()) ? 0.6f : 0.0f);
            wm5Var.setTranslationY((!z && this.j0 == 0 && H()) ? 0.0f : nm.M(16.0f));
            pkbVar.setAlpha((z || this.j0 != 0 || H()) ? 0.0f : 1.0f);
            pkbVar.setTranslationY((z || this.j0 != 0 || H()) ? nm.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wm5Var2, (Property<wm5, Float>) property, (z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(wm5Var2, (Property<wm5, Float>) property2, (z && this.j0 == 0 && !H()) ? 0.0f : nm.M(16.0f)), ObjectAnimator.ofFloat(wm5Var, (Property<wm5, Float>) property, (!z && this.j0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(wm5Var, (Property<wm5, Float>) property2, (!z && this.j0 == 0 && H()) ? 0.0f : nm.M(16.0f)), ObjectAnimator.ofFloat(pkbVar, (Property<pkb, Float>) property, (z || this.j0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(pkbVar, (Property<pkb, Float>) property2, (z || this.j0 != 0 || H()) ? nm.M(16.0f) : 0.0f));
        this.d2.setDuration(260L);
        this.d2.setInterpolator(i63.h);
        this.d2.start();
    }

    public final void f0(boolean z, boolean z2) {
        ic9 ic9Var = this.j1;
        if (ic9Var == null) {
            ic9 ic9Var2 = new ic9(R.raw.media_mute_unmute, nm.M(28.0f), nm.M(28.0f), true, null);
            this.j1 = ic9Var2;
            ic9Var2.J *= 1.5f;
            ic9Var = ic9Var2;
        }
        this.k1.setAnimation(ic9Var);
        ic9 ic9Var3 = this.j1;
        if (!z2) {
            ic9Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (ic9Var3.e0 > 20) {
                ic9Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
            return;
        }
        int i = ic9Var3.e0;
        if (i == 0 || i >= 43) {
            return;
        }
        ic9Var3.L(43);
        this.j1.start();
    }

    public final void g(Runnable runnable) {
        fib fibVar;
        Runnable runnable2;
        hlb hlbVar;
        cj8 cj8Var = this.F1;
        if (cj8Var == null || (fibVar = this.O1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        fibVar.j |= cj8Var.a();
        fib fibVar2 = this.O1;
        cj8 cj8Var2 = this.F1;
        File file = fibVar2.Z0;
        if (file != null) {
            file.delete();
            fibVar2.Z0 = null;
        }
        dw6 savedFilterState = cj8Var2.getSavedFilterState();
        fibVar2.a1 = savedFilterState;
        if (fibVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = cj8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = fibVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, fibVar2.k0 / 2.0f, fibVar2.l0 / 2.0f);
                    matrix.postRotate(-fibVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    fibVar2.n0.preScale(fibVar2.k0 / createBitmap.getWidth(), fibVar2.l0 / createBitmap.getHeight());
                    fibVar2.k0 = createBitmap.getWidth();
                    fibVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = fibVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        fibVar2.Z0.delete();
                    }
                    String k = fib.k(fibVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    fibVar2.Z0 = fib.w(fibVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(fibVar2.Z0));
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new pj7((Object) fibVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            fib fibVar3 = this.O1;
            if (fibVar3.K || (hlbVar = this.b1) == null) {
                return;
            }
            hlbVar.set(fibVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new gq(this, (byte) 3));
    }

    public final void h() {
        if (this.O1 == null || this.H1 == null) {
            return;
        }
        flb flbVar = this.l0;
        if (flbVar.getMeasuredWidth() <= 0 || flbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.O1.Q != 0) {
            matrix.postRotate(-r2, flbVar.getMeasuredWidth() / 2.0f, flbVar.getMeasuredHeight() / 2.0f);
            if ((this.O1.Q / 90) % 2 == 1) {
                matrix.postScale(flbVar.getMeasuredWidth() / flbVar.getMeasuredHeight(), flbVar.getMeasuredHeight() / flbVar.getMeasuredWidth(), flbVar.getMeasuredWidth() / 2.0f, flbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / flbVar.getMeasuredWidth()) * this.O1.k0, (1.0f / flbVar.getMeasuredHeight()) * this.O1.l0);
        matrix.postConcat(this.O1.n0);
        matrix.postScale(flbVar.getMeasuredWidth() / this.O1.i0, flbVar.getMeasuredHeight() / this.O1.j0);
        this.H1.setTransform(matrix);
        this.H1.invalidate();
    }

    public final void h0(iz izVar, boolean z) {
        if (this.E2) {
            return;
        }
        zkb zkbVar = new zkb(izVar.b(), this.c, null, this.b, new ykb(this, (byte) 0));
        zkbVar.R1 = A();
        zkbVar.setOnDismissListener(new nx1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        zkbVar.show();
    }

    public final void i() {
        ag8 ag8Var;
        if (this.N) {
            flb flbVar = this.l0;
            float left = flbVar.getLeft();
            float top = flbVar.getTop();
            float measuredWidth = flbVar.getMeasuredWidth();
            float measuredHeight = flbVar.getMeasuredHeight();
            RectF rectF = this.h0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            klb klbVar = this.r;
            rectF.offset(klbVar.getX(), klbVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            nm.Z1(f, rectF2, rectF, rectF3);
            flbVar.setAlpha(this.M);
            flbVar.setTranslationX((rectF3.left - flbVar.getLeft()) - klbVar.getX());
            flbVar.setTranslationY((rectF3.top - flbVar.getTop()) - klbVar.getY());
            nlb nlbVar = this.J;
            if (nlbVar != null && (ag8Var = nlbVar.f) != null) {
                ag8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            flbVar.setScaleX(rectF3.width() / flbVar.getMeasuredWidth());
            flbVar.setScaleY(rectF3.height() / flbVar.getMeasuredHeight());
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
            lhf lhfVar = this.N0;
            if (z2) {
                lhfVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(i63.h).withEndAction(new ekb(this, z, (byte) 2)).start();
                return;
            }
            lhfVar.clearAnimation();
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
        fib fibVar;
        ImageReceiver photoImage;
        float f;
        if (this.z1 == null || (fibVar = this.O1) == null) {
            return;
        }
        fibVar.f();
        this.O1.j |= this.z1.l0();
        fib fibVar2 = this.O1;
        ArrayList arrayList = fibVar2.T0;
        if (arrayList == null) {
            fibVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        wkb wkbVar = this.z1;
        fib fibVar3 = this.O1;
        wkbVar.k0(fibVar3.T0, false, false, false, false, fibVar3);
        fib fibVar4 = this.O1;
        if (!fibVar4.K) {
            fibVar4.S0 = Utilities.k(this.z1.getLcm(), 7500L, 5000L);
        }
        List<y5c> masks = this.z1.getMasks();
        this.O1.U0 = masks != null ? new ArrayList(masks) : null;
        fib fibVar5 = this.O1;
        boolean z = fibVar5.K;
        boolean D = fibVar5.D();
        this.O1.T0 = new ArrayList();
        wkb wkbVar2 = this.z1;
        fib fibVar6 = this.O1;
        Bitmap k0 = wkbVar2.k0(fibVar6.T0, true, false, false, !z, fibVar6);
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
        fib fibVar7 = this.O1;
        fibVar7.P0 = null;
        fibVar7.R0 = null;
        fibVar7.Q0 = null;
        int i = this.c;
        pg4.I(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        fib fibVar8 = this.O1;
        fibVar7.P0 = pg4.M(zt5.W(k0, compressFormat, fibVar8.i0, fibVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        fib fibVar9 = this.O1;
        if (fibVar9.u) {
            File file4 = fibVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                fibVar9 = this.O1;
                fibVar9.Y0 = null;
            }
            long j = fibVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = fibVar9.x0;
                if (drawable == null) {
                    drawable = tw8.d(null, i, j, this.g2);
                }
                if (drawable != null) {
                    this.O1.Y0 = fib.w(i, "webp");
                    fib fibVar10 = this.O1;
                    Bitmap createBitmap = Bitmap.createBitmap(fibVar10.i0, fibVar10.j0, Bitmap.Config.ARGB_8888);
                    fib.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.Y0));
                        } catch (Exception e2) {
                            ug4.g(e2, true);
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
        fib fibVar11 = this.O1;
        if (fibVar11.u) {
            File file5 = fibVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
                fibVar11 = this.O1;
                fibVar11.X0 = null;
            }
            if (fibVar11.u && fibVar11.K) {
                int i2 = fibVar11.k0;
                int i3 = fibVar11.l0;
                nb7 j0 = this.z1.j0();
                if (j0 != null) {
                    hb7 hb7Var = j0.w0;
                    if (hb7Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((hb7Var.getChildAt(0) instanceof pd2) && (photoImage = ((pd2) hb7Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                    RectF rectF = nm.P;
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
                                        this.O1.X0 = fib.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.X0));
                                    } catch (Exception e4) {
                                        ug4.g(e4, true);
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
            wkb wkbVar3 = this.z1;
            ArrayList arrayList2 = new ArrayList();
            fib fibVar12 = this.O1;
            int i8 = fibVar12.i0;
            Bitmap k02 = wkbVar3.k0(arrayList2, false, true, false, false, fibVar12);
            fib fibVar13 = this.O1;
            pg4.I(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            fib fibVar14 = this.O1;
            fibVar13.R0 = pg4.M(zt5.W(k02, compressFormat2, fibVar14.i0, fibVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.z1.s0.getPainting().E) {
            Bitmap blurBitmap = this.z1.getBlurBitmap();
            fib fibVar15 = this.O1;
            pg4.I(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            fib fibVar16 = this.O1;
            fibVar15.Q0 = pg4.M(zt5.W(blurBitmap, compressFormat3, fibVar16.i0, fibVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        e5g e5gVar = this.Z0;
        if (e5gVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                nm.r(runnable);
            }
            mkb mkbVar = new mkb(this, (byte) 0);
            this.i2 = mkbVar;
            nm.i3(mkbVar, 2000L);
            return;
        }
        if (e5gVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            e5gVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                e5gVar.setVisibility(0);
            }
            this.j2.playTogether(ObjectAnimator.ofFloat(e5gVar, (Property<e5g, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.j2.addListener(new uqa(this, z, (byte) 3));
            this.j2.start();
            if (z) {
                mkb mkbVar2 = new mkb(this, (byte) 1);
                this.i2 = mkbVar2;
                nm.i3(mkbVar2, 2000L);
            }
        }
    }

    public final void k() {
        fib fibVar;
        if (this.z1 == null || (fibVar = this.O1) == null || !fibVar.u) {
            return;
        }
        File file = fibVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                ug4.g(e, true);
            }
            fibVar = this.O1;
            fibVar.W0 = null;
        }
        fibVar.W0 = fib.w(this.c, "webp");
        wkb wkbVar = this.z1;
        fib fibVar2 = this.O1;
        Bitmap k0 = wkbVar.k0(fibVar2.T0, false, false, true, this.S1 != 1, fibVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
            try {
                this.O1.W0.delete();
            } catch (Exception e3) {
                ug4.g(e3, true);
            }
            this.O1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        xjb xjbVar = this.u0;
        if (xjbVar != null) {
            xjbVar.dismiss();
            this.u0 = null;
        }
        xjb xjbVar2 = new xjb(this.b, 86400, this.a);
        xjbVar2.L0();
        xjbVar2.N0(this.C0);
        g8c g8cVar = this.B0;
        if (g8cVar == null) {
            g8cVar = this.R != 0 ? mk7.w1(this.c).n1(this.R) : new p8c();
        }
        xjbVar2.M0(g8cVar);
        xjbVar2.y1 = this.Q;
        xjbVar2.N1 = new dkb(this, (byte) 19);
        xjbVar2.A0(false);
        xjbVar2.J0(1);
        xjbVar2.H0(false);
        xjbVar2.P1 = new dkb(this, (byte) 20);
        xjbVar2.M1 = new ikb(this, (byte) 12);
        this.u0 = xjbVar2;
        xjbVar2.show();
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
        dlb dlbVar;
        float f2;
        int i2;
        elb elbVar;
        int i3;
        float f3;
        fib fibVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        ui8 ui8Var;
        si8 si8Var;
        ImageView imageView2;
        int i6;
        fib fibVar2;
        wkb wkbVar;
        wkb wkbVar2;
        int i7 = this.k0;
        if (i7 == i && !z) {
            return;
        }
        ilb ilbVar = this.g1;
        if (i != -1 && ilbVar != null && ilbVar.R1) {
            return;
        }
        this.k0 = i;
        AnimatorSet animatorSet = this.v2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.v2 = null;
        }
        bwa bwaVar = this.t0;
        rqe rqeVar = this.d1;
        vt3 vt3Var = this.i1;
        hp4 hp4Var = this.r0;
        u91 u91Var = this.n1;
        lc9 lc9Var = this.k1;
        if (i7 != i) {
            if (i == -1) {
                hp4Var.setVisibility(0);
                ilbVar.setVisibility(0);
                wkb wkbVar3 = this.z1;
                if (wkbVar3 != null) {
                    wkbVar3.w0(null);
                }
                vt3Var.setVisibility(0);
                fib fibVar3 = this.O1;
                if (fibVar3 == null || !fibVar3.u) {
                    ImageView imageView3 = this.m1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                bwaVar.setVisibility(0);
                if (this.S1 == 1) {
                    lc9Var.setVisibility(0);
                    u91Var.setVisibility(0);
                } else {
                    fib fibVar4 = this.O1;
                    if (fibVar4 != null && !TextUtils.isEmpty(fibVar4.y)) {
                        lc9Var.setVisibility(8);
                        u91Var.setVisibility(0);
                    }
                }
                rqeVar.setVisibility(0);
            }
            if (i == 0 && (wkbVar2 = this.z1) != null) {
                wkbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (wkbVar = this.z1) != null) {
                wkbVar.H0.setLayerType(2, null);
            }
            wkb wkbVar4 = this.z1;
            if (wkbVar4 != null) {
                wkbVar4.u1.b(i != 0);
            }
            ilbVar.P.b(i != -1);
            o41.e();
            if (this.F1 != null && i7 == 1) {
                g(null);
            }
            aj8 aj8Var = this.G1;
            if (aj8Var != null) {
                aj8Var.setAllowTouch(false);
            }
            this.o1.f(true);
            qlb qlbVar = this.n;
            hlb hlbVar = this.b1;
            Activity activity = this.b;
            if (i == 3) {
                if (this.v1 == null) {
                    dlb dlbVar2 = new dlb(this, activity, hlbVar);
                    this.v1 = dlbVar2;
                    qlbVar.addView(dlbVar2.d);
                    qlbVar.addView(this.v1);
                }
                this.v1.setVisibility(0);
                fib fibVar5 = this.O1;
                if (fibVar5 != null) {
                    this.v1.setEntry(fibVar5);
                }
            } else if (i7 == 3) {
                hlbVar.a();
                dlb dlbVar3 = this.v1;
                if (dlbVar3 != null) {
                    dlbVar3.a.setCropEditorDrawing(dlbVar3);
                    dlbVar3.H = true;
                }
            }
            if (i == 4) {
                if (this.w1 == null) {
                    elb elbVar2 = new elb(this, activity, hlbVar);
                    this.w1 = elbVar2;
                    qlbVar.addView(elbVar2.e);
                    qlbVar.addView(this.w1);
                }
                this.w1.setVisibility(0);
            } else if (i7 == 4) {
                hlbVar.a();
                elb elbVar3 = this.w1;
                if (elbVar3 != null) {
                    elbVar3.I = true;
                }
            }
        }
        this.f1.b((i == -1 || i == 2) && this.M > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        cj8 cj8Var = this.F1;
        boolean z4 = cj8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            cj8 cj8Var2 = this.F1;
            this.z2 = cj8Var2;
            FrameLayout toolsView = cj8Var2 != null ? cj8Var2.getToolsView() : null;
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
            if (i7 == 1 && cj8Var != null) {
                this.z2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(cj8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, nm.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.F1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.z2 = this.z1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(hp4Var, (Property<hp4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.z1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -nm.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property2, nm.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -nm.M(32.0f), f));
                } else if (i7 == 0 && this.z1 != null) {
                    this.z2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(hp4Var, (Property<hp4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.z1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -nm.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property4, nm.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -nm.M(32.0f)));
                }
                dlbVar = this.v1;
                if (dlbVar == null) {
                    r53 r53Var = dlbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(r53Var, (Property<r53, Float>) property5, 0.0f, 1.0f));
                        r53 r53Var2 = this.v1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(r53Var2, (Property<r53, Float>) property6, nm.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property6, nm.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.v1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new jkb(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(r53Var, (Property<r53, Float>) property7, 1.0f, 0.0f));
                            r53 r53Var3 = this.v1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(r53Var3, (Property<r53, Float>) property8, f, nm.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property8, f, nm.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.v1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new jkb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                elbVar = this.w1;
                if (elbVar != null) {
                    r53 r53Var4 = elbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(r53Var4, (Property<r53, Float>) property9, fArr));
                        r53 r53Var5 = this.w1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = nm.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(r53Var5, (Property<r53, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.w1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.w1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = nm.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.w1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new jkb(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(r53Var4, (Property<r53, Float>) property11, fArr6));
                        r53 r53Var6 = this.w1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = nm.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(r53Var6, (Property<r53, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.w1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.w1.r;
                        float M2 = nm.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.w1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new jkb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(u91Var, (Property<u91, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((fibVar = this.O1) == null || TextUtils.isEmpty(fibVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(vt3Var, (Property<vt3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.m1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (fibVar2 = this.O1) != null && fibVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.j0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(bwaVar, (Property<bwa, Float>) property13, fArr12));
                        flb flbVar = this.l0;
                        if (i == i4) {
                            flbVar.setPivotY(flbVar.getMeasuredHeight() * 0.2f);
                            i5 = nm.M(164.0f);
                        } else if (i == 0) {
                            flbVar.setPivotY(flbVar.getMeasuredHeight() * 0.6f);
                            i5 = nm.M(40.0f);
                        } else if (i == 2) {
                            flbVar.setPivotY(f);
                            i5 = rqeVar.getContentHeight() + nm.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (flbVar.getHeight() - ((int) flbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(flbVar, (Property<flb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(flbVar, (Property<flb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(flbVar, (Property<flb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        ui8Var = this.J1;
                        if (ui8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(ui8Var, (Property<ui8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        si8Var = this.I1;
                        if (si8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(si8Var, (Property<si8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(ilbVar, (Property<ilb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        c3b c3bVar = this.p0;
                        arrayList.add(ObjectAnimator.ofFloat(c3bVar, (Property<c3b, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(c3bVar, (Property<c3b, Float>) property14, (i != -1 || i == 2) ? f5 : nm.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.c1;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? nm.M(68.0f) : nm.M(64.0f) + (-(nm.M(12.0f) + ilbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.n0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - nm.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(u91Var, (Property<u91, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(vt3Var, (Property<vt3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.m1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.v0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new vkb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (rqeVar != null) {
                            fib fibVar6 = this.O1;
                            boolean z5 = (fibVar6 == null || !fibVar6.v() || !this.O1.t() || i == 2) ? true : i6;
                            if (rqeVar.n0 != z5 || !z2) {
                                rqeVar.n0 = z5;
                                if (!z2) {
                                    rqeVar.m0.g(z5, true);
                                }
                                rqeVar.invalidate();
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
                        this.v2.setInterpolator(i63.h);
                        this.v2.addListener(new cy0(this, i7, i, (byte) 3));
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
                arrayList.add(ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(u91Var, (Property<u91, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((fibVar = this.O1) == null || TextUtils.isEmpty(fibVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(vt3Var, (Property<vt3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.m1;
                if (imageView != null) {
                }
                byte b2 = this.j0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(bwaVar, (Property<bwa, Float>) property13, fArr122));
                flb flbVar2 = this.l0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(flbVar2, (Property<flb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(flbVar2, (Property<flb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                ui8Var = this.J1;
                if (ui8Var != null) {
                }
                si8Var = this.I1;
                if (si8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(ilbVar, (Property<ilb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                c3b c3bVar2 = this.p0;
                arrayList.add(ObjectAnimator.ofFloat(c3bVar2, (Property<c3b, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(c3bVar2, (Property<c3b, Float>) property142, (i != -1 || i == 2) ? f5 : nm.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.c1;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? nm.M(68.0f) : nm.M(64.0f) + (-(nm.M(12.0f) + ilbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.n0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - nm.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(u91Var, (Property<u91, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(vt3Var, (Property<vt3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.m1;
                if (imageView2 != null) {
                }
                if (this.v0.c()) {
                }
                if (rqeVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        dlbVar = this.v1;
        if (dlbVar == null) {
        }
        elbVar = this.w1;
        if (elbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(u91Var, (Property<u91, Float>) property132, ((i != -1 || i == 2) && (this.S1 == i3 || !((fibVar = this.O1) == null || TextUtils.isEmpty(fibVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(vt3Var, (Property<vt3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.m1;
        if (imageView != null) {
        }
        byte b22 = this.j0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(bwaVar, (Property<bwa, Float>) property132, fArr1222));
        flb flbVar22 = this.l0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(flbVar22, (Property<flb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(flbVar22, (Property<flb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        ui8Var = this.J1;
        if (ui8Var != null) {
        }
        si8Var = this.I1;
        if (si8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(ilbVar, (Property<ilb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        c3b c3bVar22 = this.p0;
        arrayList.add(ObjectAnimator.ofFloat(c3bVar22, (Property<c3b, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(c3bVar22, (Property<c3b, Float>) property1422, (i != -1 || i == 2) ? f5 : nm.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.c1;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? nm.M(68.0f) : nm.M(64.0f) + (-(nm.M(12.0f) + ilbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.n0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - nm.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(u91Var, (Property<u91, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(lc9Var, (Property<lc9, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(vt3Var, (Property<vt3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.m1;
        if (imageView2 != null) {
        }
        if (this.v0.c()) {
        }
        if (rqeVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.O != 0.0f || this.M < 1.0f || this.G2;
        if (z == this.F2) {
            return;
        }
        d96 d96Var = this.H;
        if (d96Var != null) {
            d96Var.b(!z);
        }
        this.F2 = z;
    }

    public final void m0(boolean z) {
        xkb xkbVar;
        byte b = this.j0;
        zm2 zm2Var = this.M0;
        boolean z2 = false;
        i0(b == 0 && this.S1 == 1 && !zm2Var.e && !H(), z);
        glb glbVar = this.E0;
        boolean i = glbVar.i();
        an2 an2Var = this.K0;
        an2Var.setSelected(i);
        c0(this.r0, zm2Var == null || !zm2Var.e, z);
        c0(this.I0, (this.e2 || this.S1 == -1 || this.j0 != 0 || this.c2 == null || zm2Var.e || H()) ? false : true, z);
        c0(this.J0, (this.e2 || this.S1 == -1 || this.j0 != 0 || (xkbVar = this.F0) == null || !xkbVar.a || zm2Var.e || glbVar.i()) ? false : true, z);
        c0(an2Var, (this.e2 || this.S1 == -1 || this.j0 != 0 || zm2Var.e) ? false : true, z);
        c0(this.L0, zm2Var.e, z);
        this.S0.e(z, glbVar.i() ? glbVar.getFilledProgress() : 0.0f);
        boolean z3 = zm2Var.e;
        an5 an5Var = this.r1;
        if (z3) {
            an5Var.y();
        } else {
            an5Var.f(true);
        }
        f(this.e2, z);
        nm.U3(this.W0, this.S1 == -1 && this.j0 == 0, true);
        if (this.S1 == -1 && this.j0 == 0) {
            z2 = true;
        }
        nm.U3(this.V0, z2, true);
    }

    public final void n() {
        if (this.x2 < 0) {
            this.x2 = mk7.g1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add(CallAudioDevice.NAME_AUTO);
            this.y2.add("on");
            float f = mk7.g1().getFloat("frontflash_warmth", 0.9f);
            jp4 jp4Var = this.s;
            jp4Var.o = f;
            jp4Var.n = jp4.f(f);
            jp4Var.g();
            jp4Var.p = mk7.g1().getFloat("frontflash_intensity", 1.0f);
            jp4Var.i();
        }
    }

    public final void n0() {
        sre sreVar = this.L0;
        sreVar.setTranslationX(-0.0f);
        float alpha = (sreVar.getAlpha() * nm.M(46.0f)) + 0.0f;
        tre treVar = this.J0;
        treVar.setTranslationX(-alpha);
        float alpha2 = (treVar.getAlpha() * nm.M(46.0f)) + alpha;
        an2 an2Var = this.K0;
        an2Var.setTranslationX(-alpha2);
        float alpha3 = (an2Var.getAlpha() * nm.M(46.0f)) + alpha2;
        sre sreVar2 = this.I0;
        sreVar2.setTranslationX(-alpha3);
        float alpha4 = (sreVar2.getAlpha() * nm.M(46.0f)) + alpha3;
        hp4 hp4Var = this.r0;
        hp4Var.setTranslationX(0.0f);
        qx qxVar = this.M0.a;
        qxVar.setPadding((int) ((hp4Var.getAlpha() * nm.M(46.0f)) + 0.0f + nm.M(8.0f)), 0, (int) (alpha4 + nm.M(8.0f)), 0);
        qxVar.invalidate();
    }

    public final void o() {
        xkb xkbVar = this.F0;
        if (xkbVar == null || xkbVar.getTextureView() == null) {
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
                f += nm.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.g2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        ic9 ic9Var = this.l1;
        if (ic9Var != null) {
            int[] iArr = ic9Var.e;
            fib fibVar = this.O1;
            int i = 0;
            if (!z) {
                int i2 = (fibVar == null || !fibVar.y0) ? 0 : iArr[0] - 1;
                ic9Var.J(i2, false, true);
                this.l1.L(i2);
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (fibVar != null && fibVar.y0) {
                i = iArr[0];
            }
            ic9Var.L(i);
            ic9 ic9Var2 = this.l1;
            if (ic9Var2 != null) {
                ic9Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            xjb xjbVar = this.u0;
            if (xjbVar != null) {
                xjbVar.dismiss();
                this.u0 = null;
            }
            fib fibVar = this.O1;
            long j = 0;
            byte b = 0;
            if (fibVar != null && !fibVar.h) {
                if ((this.w && fibVar.g) || fibVar.b != 0) {
                    fibVar.j = false;
                }
                fibVar.i(false);
            }
            this.O1 = null;
            rbf rbfVar = this.V;
            hlb hlbVar = this.b1;
            if (rbfVar == null || hlbVar == null) {
                if (hlbVar != null && !z) {
                    hlbVar.set(null);
                }
                e(0.0f, z, new bkb(this, (byte) 7));
                boolean z2 = this.N;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.f1.b(false, true);
                }
                sz4.a().c(this.D2);
                int i = this.c;
                ex7.f(i).n(this, ex7.H5);
                ex7.f(i).n(this, ex7.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            yff yffVar = hlbVar.H;
            if (yffVar != null) {
                yffVar.f0();
                hlbVar.H.l0();
                hlbVar.H = null;
            }
            yff yffVar2 = hlbVar.y;
            if (yffVar2 != null) {
                j = yffVar2.S();
                hlbVar.y.f0();
                hlbVar.y.l0();
                hlbVar.y = null;
            }
            yff yffVar3 = hlbVar.e;
            if (yffVar3 != null) {
                j = yffVar3.S();
                hlbVar.e.f0();
                hlbVar.e.l0();
                hlbVar.e = null;
            }
            rbfVar.a(Long.valueOf(j), new ekb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        bkb bkbVar = new bkb(this, (byte) 3);
        wkb wkbVar = this.z1;
        fib fibVar = this.O1;
        if (wkbVar == null || fibVar == null) {
            bkbVar.run();
            return;
        }
        fibVar.f();
        boolean l0 = wkbVar.l0();
        boolean z = wkbVar.s0.getPainting().E;
        Utilities.g.b(new yfa(this, wkbVar, fibVar.i0, fibVar.j0, fibVar, z, l0, bkbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.F0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.F0 = new xkb(this, activity, mk7.g1().getBoolean("stories_camera", false));
        vf9 vf9Var = this.S0;
        if (vf9Var != null) {
            vf9Var.k0 = 0.0f;
            vf9Var.l0.f(true, 0.0f);
        }
        this.F0.recordHevc = !this.E0.i();
        this.F0.setThumbDrawable(z());
        this.F0.initTexture();
        this.F0.setDelegate(new ikb(this, b));
        c0(this.J0, this.F0.a && this.j0 == 0, true);
        this.K0.setTranslationX(this.F0.a ? 0.0f : nm.M(46.0f));
        this.E0.setCameraView(this.F0);
        if (mk7.g1().getInt("storyhint2", 0) < 1) {
            this.a1.y();
            mk7.g1().edit().putInt("storyhint2", mk7.g1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!qv3.g0(this.F0.getContext()) || !mk7.g1().getBoolean("dualcam", qv3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && mk7.g1().getInt("storydualhint", 0) < 2) {
            this.p1.y();
        }
        w89 w89Var = this.G0;
        if (w89Var == null) {
            w89Var = new w89(activity, new dkb(this, (byte) 4));
            this.G0 = w89Var;
        }
        w89Var.a(this.F0);
        c4a c4aVar = this.H0;
        if (c4aVar != null) {
            glb glbVar = this.E0;
            Object blurRenderNode = glbVar.getBlurRenderNode();
            c4aVar.J = glbVar;
            c4aVar.K = blurRenderNode;
            c4aVar.invalidate();
        }
    }

    public final boolean q0() {
        xkb xkbVar;
        if ((!this.T1 && !this.U1) || (xkbVar = this.F0) == null || !xkbVar.isFrontface()) {
            return false;
        }
        int i = this.x2;
        return i == 2 || (i == 1 && this.g2);
    }

    public final void r() {
        fib fibVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 != null || (fibVar = this.O1) == null) {
            return;
        }
        boolean z = fibVar.K;
        byte b = 1;
        hlb hlbVar = this.b1;
        if (z) {
            bitmap = null;
        } else {
            if (fibVar.Z0 == null) {
                q = hlbVar.getPhotoBitmap();
            } else {
                ikb ikbVar = new ikb(this, (byte) 4);
                Point point = nm.q;
                q = fib.q(ikbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.O1.K) {
            udf textureView = hlbVar.getTextureView();
            int orientation = hlbVar.getOrientation();
            fib fibVar2 = this.O1;
            cj8 cj8Var = new cj8(this.b, textureView, bitmap, null, orientation, fibVar2 != null ? fibVar2.a1 : null, null, 0, false, false, this.v0, this.a);
            this.F1 = cj8Var;
            this.r.addView(cj8Var);
            aj8 aj8Var = this.G1;
            if (aj8Var != null) {
                aj8Var.setFilterView(this.F1);
            }
            TextureView myTextureView = this.F1.getMyTextureView();
            this.H1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            hlbVar.o(this.H1, this.F1);
            TextureView textureView2 = this.H1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.H1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            si8 blurControl = this.F1.getBlurControl();
            this.I1 = blurControl;
            flb flbVar = this.l0;
            if (blurControl != null) {
                flbVar.addView(blurControl);
            }
            ui8 curveControl = this.F1.getCurveControl();
            this.J1 = curveControl;
            if (curveControl != null) {
                flbVar.addView(curveControl);
            }
            V();
            this.F1.getDoneTextView().setOnClickListener(new ckb(this, b));
            this.F1.getCancelTextView().setOnClickListener(new ckb(this, (byte) 2));
            this.F1.getToolsView().setVisibility(8);
            this.F1.getToolsView().setAlpha(0.0f);
            this.F1.getToolsView().setTranslationY(nm.M(186.0f));
            this.F1.m0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        kz4 kz4Var = this.Q0;
        glb glbVar = this.E0;
        if (kz4Var != null) {
            boolean z2 = glbVar != null && glbVar.i();
            kz4 kz4Var2 = this.Q0;
            if (z2 == kz4Var2.T) {
                return;
            } else {
                kz4Var = kz4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (kz4Var != null) {
            v();
        }
        kz4 kz4Var3 = new kz4(this, this.c, this.b, this.a, this.q2, z, !z, glbVar != null && glbVar.i());
        this.Q0 = kz4Var3;
        kz4Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(glbVar.i());
        this.Q0.setMaxCount(Math.min(10, vm2.b() - glbVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new bkb(this, (byte) 17));
        byte b = 2;
        this.Q0.setOnSelectListener(new mq2(this, z, b));
        this.Q0.setOnSelectMultipleListener(new dp6(this, b));
        wb6 wb6Var = this.p2;
        if (wb6Var != null) {
            s32 s32Var = this.Q0.e;
            s32Var.B = wb6Var;
            s32Var.k0();
        }
        this.n.addView(this.Q0, euh.e(-1, -1, ex7.D1));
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
        fib fibVar;
        hlb hlbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        mk9 renderView;
        flb flbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.z1 != null) {
            return;
        }
        hlb hlbVar2 = this.b1;
        Pair<Integer, Integer> paintSize = hlbVar2.getPaintSize();
        fib fibVar2 = this.O1;
        Bitmap decodeFile = (fibVar2 == null || !(fibVar2.c || fibVar2.g || this.L1 != null) || (file2 = fibVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        fib fibVar3 = this.O1;
        boolean z6 = false;
        if (fibVar3 == null || (!(fibVar3.c || fibVar3.g || this.L1 != null) || (file = fibVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                flb flbVar2 = this.l0;
                int measuredWidth = flbVar2.getMeasuredWidth();
                int measuredHeight = flbVar2.getMeasuredHeight();
                fibVar = this.O1;
                if (fibVar != null || fibVar.M) {
                    hlbVar = hlbVar2;
                    z2 = false;
                } else {
                    hlbVar = hlbVar2;
                    z2 = true;
                }
                File file3 = fibVar != null ? null : fibVar.L;
                if (fibVar == null && fibVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (fibVar != null || fibVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = hlbVar.getOrientation();
                fib fibVar4 = this.O1;
                ArrayList arrayList = fibVar4 != null ? fibVar4.T0 : null;
                tv6 tv6Var = new tv6();
                p20 p20Var = this.w0;
                hlb hlbVar3 = this.b1;
                Activity activity = this.b;
                boolean z7 = z4;
                wkb wkbVar = new wkb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, fibVar4, measuredWidth, measuredHeight, tv6Var, this.v0, this.a, p20Var, hlbVar3);
                this.z1 = wkbVar;
                fib fibVar5 = this.O1;
                wkbVar.setHasAudio(fibVar5 == null && fibVar5.y != null);
                this.z1.setBlurManager(this.v0);
                this.r.addView(this.z1);
                renderView = this.z1.getRenderView();
                this.A1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    flbVar = flbVar2;
                    flbVar.addView(this.A1);
                } else {
                    flbVar = flbVar2;
                }
                renderInputView = this.z1.getRenderInputView();
                this.B1 = renderInputView;
                if (renderInputView != null) {
                    flbVar.addView(renderInputView);
                }
                textDimView = this.z1.getTextDimView();
                this.C1 = textDimView;
                if (textDimView != null) {
                    flbVar.addView(textDimView);
                }
                entitiesView = this.z1.getEntitiesView();
                this.D1 = entitiesView;
                if (entitiesView != null) {
                    flbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.z1.getSelectionEntitiesView();
                this.E1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    flbVar.addView(selectionEntitiesView);
                }
                V();
                this.z1.setOnDoneButtonClickedListener(new bkb(this, (byte) 13));
                this.z1.setOnCancelButtonClickedListener(new bkb(this, (byte) 14));
                wkb wkbVar2 = this.z1;
                wkbVar2.v0.setVisibility(0);
                wkbVar2.s0.setVisibility(0);
                wkbVar2.t0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        flb flbVar22 = this.l0;
        int measuredWidth2 = flbVar22.getMeasuredWidth();
        int measuredHeight2 = flbVar22.getMeasuredHeight();
        fibVar = this.O1;
        if (fibVar != null) {
        }
        hlbVar = hlbVar2;
        z2 = false;
        if (fibVar != null) {
        }
        if (fibVar == null) {
        }
        z3 = false;
        if (fibVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = hlbVar.getOrientation();
        fib fibVar42 = this.O1;
        ArrayList arrayList2 = fibVar42 != null ? fibVar42.T0 : null;
        tv6 tv6Var2 = new tv6();
        p20 p20Var2 = this.w0;
        hlb hlbVar32 = this.b1;
        Activity activity2 = this.b;
        boolean z72 = z4;
        wkb wkbVar3 = new wkb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, fibVar42, measuredWidth2, measuredHeight2, tv6Var2, this.v0, this.a, p20Var2, hlbVar32);
        this.z1 = wkbVar3;
        fib fibVar52 = this.O1;
        wkbVar3.setHasAudio(fibVar52 == null && fibVar52.y != null);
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
        this.z1.setOnDoneButtonClickedListener(new bkb(this, (byte) 13));
        this.z1.setOnCancelButtonClickedListener(new bkb(this, (byte) 14));
        wkb wkbVar22 = this.z1;
        wkbVar22.v0.setVisibility(0);
        wkbVar22.s0.setVisibility(0);
        wkbVar22.t0.setVisibility(0);
    }

    public final void u(boolean z) {
        w89 w89Var = this.G0;
        if (w89Var != null) {
            w89Var.f = null;
            Utilities.e.a((t89) w89Var.h);
            this.G0 = null;
            glb glbVar = this.E0;
            if (glbVar != null) {
                glbVar.c.b(null);
            }
        }
        c4a c4aVar = this.H0;
        if (c4aVar != null) {
            c4aVar.J = null;
            c4aVar.K = null;
            c4aVar.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new bkb(this, (byte) 9));
                return;
            }
            b0(new bkb(this, (byte) 10));
            this.F0.destroy(true, null);
            nm.F2(this.F0);
            glb glbVar2 = this.E0;
            if (glbVar2 != null) {
                glbVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        kz4 kz4Var = this.Q0;
        if (kz4Var == null) {
            return;
        }
        this.n.removeView(kz4Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        sza szaVar = this.s2;
        if (szaVar != null) {
            szaVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        cj8 cj8Var = this.F1;
        if (cj8Var == null) {
            return;
        }
        cj8Var.b();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        flb flbVar = this.l0;
        if (textureView != null) {
            flbVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        si8 si8Var = this.I1;
        if (si8Var != null) {
            flbVar.removeView(si8Var);
            this.I1 = null;
        }
        ui8 ui8Var = this.J1;
        if (ui8Var != null) {
            flbVar.removeView(ui8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        wkb wkbVar = this.z1;
        if (wkbVar != null) {
            wkbVar.v0.removeAllViews();
            wkb wkbVar2 = this.z1;
            wd1 wd1Var = wkbVar2.Q1;
            if (wd1Var != null) {
                wd1Var.b.f();
                xd1 xd1Var = wd1Var.c;
                if (xd1Var != null) {
                    xd1Var.b();
                    wd1Var.c = null;
                }
            }
            wkbVar2.s0.h();
            wkbVar2.v0.setVisibility(8);
            wkbVar2.u0.setVisibility(8);
            wkbVar2.i0.postRunnable(new ln6((byte) 14));
            g78 g78Var = wkbVar2.U1;
            if (g78Var != null) {
                g78Var.dismiss();
            }
            qo2 qo2Var = wkbVar2.z1;
            if (qo2Var != null) {
                qo2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            mk9 mk9Var = this.A1;
            flb flbVar = this.l0;
            if (mk9Var != null) {
                flbVar.removeView(mk9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                flbVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                flbVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                flbVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                flbVar.removeView(view4);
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
