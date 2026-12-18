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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class qtb implements r18 {
    public static qtb K2;
    public String A0;
    public nq9 A1;
    public boolean A2;
    public TLRPC.InputPeer B0;
    public View B1;
    public zrb B2;
    public srb C0;
    public View C1;
    public k43 C2;
    public po2 D0;
    public View D1;
    public final msb D2;
    public final ftb E0;
    public View E1;
    public boolean E2;
    public wsb F0;
    public ko8 F1;
    public boolean F2;
    public le1 G0;
    public final io8 G1;
    public boolean G2;
    public final ae6 H;
    public final taa H0;
    public TextureView H1;
    public btb H2;
    public ValueAnimator I;
    public final hcc I0;
    public ao8 I1;
    public float I2;
    public mtb J;
    public final icc J0;
    public co8 J1;
    public ValueAnimator J2;
    public float K;
    public final uo2 K0;
    public File K1;
    public final RectF L;
    public final hcc L0;
    public ArrayList L1;
    public float M;
    public final to2 M0;
    public ArrayList M1;
    public boolean N;
    public final m1d N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public aqb O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public l25 Q0;
    public long Q1;
    public long R;
    public lw3 R0;
    public boolean R1;
    public boolean S;
    public final tl9 S0;
    public int S1;
    public final ro T;
    public final f71 T0;
    public boolean T1;
    public Runnable U;
    public final osb U0;
    public boolean U1;
    public vvc V;
    public final fs4 V0;
    public boolean V1;
    public int W;
    public final fs4 W0;
    public boolean W1;
    public int X;
    public final lr5 X0;
    public float X1;
    public int Y;
    public final lr5 Y0;
    public int Y1;
    public boolean Z;
    public final fpd Z0;
    public boolean Z1;
    public final y93 a;
    public boolean a0;
    public final pr5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final gtb b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final fbc d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final d1d e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final a29 f1;
    public boolean f2;
    public final RectF g0;
    public final htb g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final nsb h1;
    public boolean h2;
    private final Path i0;
    public final vv3 i1;
    public Runnable i2;
    public byte j0;
    public bi9 j1;
    public AnimatorSet j2;
    public int k0;
    public final ei9 k1;
    public hob k2;
    public final etb l0;
    public bi9 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final ptb n;
    public final LinearLayout n0;
    public final ea1 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final pr5 o1;
    public boolean o2;
    public final ylb p0;
    public final pr5 p1;
    public tg6 p2;
    public final FrameLayout q0;
    public final pr5 q1;
    public f07 q2;
    public final jtb r;
    public final fs4 r0;
    public final pr5 r1;
    public ValueAnimator r2;
    public final hs4 s;
    public final cja s0;
    public final b29 s1;
    public j7b s2;
    public final t3b t0;
    public final koc t1;
    public Boolean t2;
    public urb u0;
    public be1 u1;
    public bsb u2;
    public final tn0 v0;
    public ctb v1;
    public AnimatorSet v2;
    public boolean w;
    public final f20 w0;
    public dtb w1;
    public boolean w2;
    public long x;
    public final l69 x0;
    public final fbc x1;
    public int x2;
    public itb y;
    public boolean y0;
    public final f71 y1;
    public ArrayList y2;
    public long z0;
    public vsb z1;
    public ntb z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [msb] */
    public qtb(Activity activity, int i) {
        y93 y93Var = new y93();
        this.a = y93Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new ro((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new srb();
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
        rsb rsbVar = new rsb(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new s25() { // from class: msb
            @Override // s25
            public final void a(p25 p25Var, int[] iArr) {
                tl9 tl9Var = qtb.this.S0;
                if (tl9Var != null) {
                    tl9Var.h();
                }
            }
        };
        this.b = activity;
        this.c = i;
        this.H = LaunchActivity.c0();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.h = layoutParams;
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.format = -3;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        cm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        ptb ptbVar = new ptb(this, activity);
        this.n = ptbVar;
        byte b = 7;
        fsb fsbVar = new fsb(this, b);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(ptbVar, fsbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        hs4 hs4Var = new hs4(activity, windowManager, this.n, layoutParams);
        this.s = hs4Var;
        hs4Var.a(new zsb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        ptb ptbVar2 = this.n;
        jtb jtbVar = new jtb(this, activity);
        this.r = jtbVar;
        ptbVar2.addView(jtbVar);
        jtb jtbVar2 = this.r;
        etb etbVar = new etb(this, activity);
        this.l0 = etbVar;
        jtbVar2.addView(etbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new tn0(this.l0);
        this.w0 = new f20();
        jtb jtbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        jtbVar3.addView(frameLayout);
        jtb jtbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        jtbVar4.addView(frameLayout2);
        jtb jtbVar5 = this.r;
        ylb ylbVar = new ylb((byte) 2, activity, this);
        this.p0 = ylbVar;
        jtbVar5.addView(ylbVar);
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        jtb jtbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        jtbVar6.addView(frameLayout3);
        w41.a(this.n, new f00((byte) 16));
        ftb ftbVar = new ftb(this, activity, this.v0, this.r, y93Var);
        this.E0 = ftbVar;
        ptb ptbVar3 = this.n;
        Objects.requireNonNull(ptbVar3);
        byte b2 = 26;
        ftbVar.setCancelGestures(new ibb(ptbVar3, b2));
        this.E0.setResetState(new zrb(this, (byte) 21));
        this.l0.addView(this.E0, zdf.e(-1, -1, v18.D1));
        this.E0.setOnClickListener(new isb(this, (byte) 13));
        etb etbVar2 = this.l0;
        boolean z = this.N;
        etbVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        etb etbVar3 = this.l0;
        float M = cm.M(12.0f);
        tj tjVar = t2d.a;
        etbVar3.setOutlineProvider(new r2d(0, M));
        this.l0.setClipToOutline(true);
        byte b3 = 22;
        zrb zrbVar = new zrb(this, b3);
        io8 io8Var = new io8(activity);
        io8Var.a = new TextPaint(1);
        io8Var.b = new TextPaint(1);
        i83 i83Var = i83.h;
        io8Var.s = new hn(io8Var, 0L, 350L, i83Var);
        io8Var.M = new p88(io8Var, b3);
        io8Var.y = zrbVar;
        this.G1 = io8Var;
        gtb gtbVar = new gtb(this, activity, this.v0, this.w0);
        this.b1 = gtbVar;
        gtbVar.setCollageView(this.E0);
        gtb gtbVar2 = this.b1;
        byte b4 = 23;
        gtbVar2.w = new zrb(this, b4);
        gtbVar2.setOnTapListener(new zrb(this, (byte) 24));
        this.b1.setVisibility(8);
        gtb gtbVar3 = this.b1;
        gtbVar3.R = new zrb(this, (byte) 25);
        this.l0.addView(gtbVar3, zdf.e(-1, -1, v18.D1));
        this.l0.addView(this.G1, zdf.e(-1, -1, v18.D1));
        ptb ptbVar4 = this.n;
        byte b5 = 13;
        byte b6 = 8;
        htb htbVar = new htb(this, activity, ptbVar4, ptbVar4, this.r, y93Var, this.v0);
        this.g1 = htbVar;
        htbVar.setAccount(i);
        this.g1.setUiBlurBitmap(new ffa(b2));
        w41.a(this.p0, new iz(this, b4));
        this.g1.setOnHeightUpdate(new asb(this, (byte) 14));
        byte b7 = 5;
        this.g1.setOnPeriodUpdate(new asb(this, b7));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new asb(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new asb(this, b));
        l69 l69Var = new l69(b5, activity, this);
        this.x0 = l69Var;
        this.r.addView(l69Var);
        fbc fbcVar = new fbc(activity, this.r, this.l0, y93Var, this.v0);
        this.d1 = fbcVar;
        fbcVar.setOnTimelineClick(new zrb(this, (byte) 17));
        this.d1.setOnHeightChange(new zrb(this, (byte) 18));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, zdf.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        d1d d1dVar = new d1d(activity);
        this.e1 = d1dVar;
        d1dVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, zdf.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, zdf.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, zdf.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        fbc fbcVar2 = new fbc(activity, this.r, this.l0, y93Var, this.v0);
        this.x1 = fbcVar2;
        fbcVar2.b1 = true;
        fbcVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, zdf.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        nsb nsbVar = new nsb(this, activity, y93Var, this.v0);
        this.h1 = nsbVar;
        nsbVar.setVisibility(8);
        this.p0.addView(this.h1, zdf.e(-1, -2, 85));
        fs4 fs4Var = new fs4(activity);
        this.r0 = fs4Var;
        fs4Var.setContentDescription(on6.M0(2131754874, null));
        fs4 fs4Var2 = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        fs4Var2.setScaleType(scaleType);
        this.r0.setImageResource(R.drawable.msg_photo_back);
        fs4 fs4Var3 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fs4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(j6c.c0(553648127, 1, -1));
        this.r0.setOnClickListener(new isb(this, (byte) 2));
        this.m0.addView(this.r0, zdf.e(56, 56, 51));
        this.s.a(this.r0);
        cja cjaVar = new cja(activity, i);
        this.s0 = cjaVar;
        cjaVar.a(false, false);
        this.s0.setOnClickListener(new g59(this, activity, (byte) 29));
        this.m0.addView(this.s0, zdf.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        t3b t3bVar = new t3b(activity);
        this.t0 = t3bVar;
        t3bVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(cm.o());
        this.t0.l(on6.M0(2131745959, null), false);
        this.t0.getPaint().setShadowLayer(cm.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(cm.M(144.0f));
        this.m0.addView(this.t0, zdf.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, zdf.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        asb asbVar = new asb(this, b6);
        ptb ptbVar5 = this.n;
        vv3 vv3Var = new vv3(activity);
        vv3Var.x = true;
        vv3Var.y = true;
        vv3Var.h = asbVar;
        vv3Var.a = i;
        vv3Var.b = ptbVar5;
        vv3Var.setScaleType(scaleType);
        vv3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        vv3Var.setBackground(j6c.c0(553648127, 1, -1));
        vv3Var.setVisibility(8);
        vv3Var.setAlpha(0.0f);
        vv3Var.setOnClickListener(new kk3(vv3Var, b7));
        vv3Var.f = new ql2(cm.M(18.0f), cm.M(2.0f), -1);
        vv3Var.d();
        this.i1 = vv3Var;
        pr5 pr5Var = new pr5(activity, 1);
        pr5Var.p(1.0f, -71.0f);
        pr5Var.d = 2000L;
        pr5Var.b0 = false;
        pr5Var.L.r(true, false);
        this.o1 = pr5Var;
        pr5Var.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        this.m0.addView(this.o1, zdf.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ei9 ei9Var = new ei9(activity);
        this.k1 = ei9Var;
        ei9Var.setScaleType(scaleType);
        ei9 ei9Var2 = this.k1;
        aqb aqbVar = this.O1;
        ei9Var2.setImageResource((aqbVar == null || !aqbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(j6c.c0(553648127, 1, -1));
        this.k1.setOnClickListener(new isb(this, (byte) 3));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        ea1 ea1Var = new ea1(activity);
        this.n1 = ea1Var;
        ea1Var.setBackground(j6c.c0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new isb(this, (byte) 4));
        this.n0.addView(this.n1, zdf.r(46, 56, 53));
        this.n0.addView(this.k1, zdf.r(46, 56, 53));
        this.n0.addView(this.i1, zdf.e(46, 56, 53));
        hcc hccVar = new hcc(activity);
        this.I0 = hccVar;
        hccVar.setBackground(j6c.c0(553648127, 1, -1));
        this.I0.setOnClickListener(new isb(this, b7));
        this.I0.setOnLongClickListener(new au(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, zdf.e(56, 56, 53));
        icc iccVar = new icc(activity);
        this.J0 = iccVar;
        iccVar.setContentDescription(on6.M0(2131754882, null));
        this.J0.setOnClickListener(new isb(this, (byte) 6));
        boolean g0 = ox3.g0(activity);
        this.J0.setVisibility(g0 ? 0 : 8);
        this.J0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, zdf.e(56, 56, 53));
        uo2 uo2Var = new uo2(activity);
        this.K0 = uo2Var;
        uo2Var.setContentDescription(on6.M0(2131754891, null));
        this.K0.setBackground(j6c.c0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (po2) po2.a().get(6);
        }
        this.K0.setOnClickListener(new isb(this, (byte) 7));
        this.K0.a(new qo2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, zdf.e(56, 56, 53));
        hcc hccVar2 = new hcc(activity);
        this.L0 = hccVar2;
        hccVar2.setContentDescription(on6.M0(2131754890, null));
        this.L0.setBackground(j6c.c0(553648127, 1, -1));
        this.L0.a(new qo2(new po2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        this.L0.setOnClickListener(new isb(this, b6));
        this.s.a(this.L0);
        this.m0.addView(this.L0, zdf.e(56, 56, 53));
        to2 to2Var = new to2(activity, this.s);
        this.M0 = to2Var;
        to2Var.a.B0(6);
        this.M0.setSelected((po2) null);
        this.M0.setOnLayoutClick(new asb(this, (byte) 9));
        this.m0.addView(this.M0, zdf.e(-1, 56, 53));
        pr5 pr5Var2 = new pr5(activity, 1);
        pr5Var2.p(1.0f, -20.0f);
        pr5Var2.d = 5000L;
        pr5Var2.j(true);
        pr5Var2.v(on6.M0(2131744237, null));
        pr5Var2.u0 = new f5b((byte) 6);
        this.p1 = pr5Var2;
        pr5Var2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        this.m0.addView(this.p1, zdf.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        pr5 pr5Var3 = new pr5(activity, 2);
        pr5Var3.p(0.0f, 28.0f);
        pr5Var3.d = 5000L;
        pr5Var3.r(true);
        this.q1 = pr5Var3;
        this.m0.addView(pr5Var3, zdf.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        pr5 pr5Var4 = new pr5(activity, 1);
        pr5Var4.p(1.0f, -20.0f);
        pr5Var4.d = 5000L;
        pr5Var4.v(on6.M0(2131744225, null));
        this.r1 = pr5Var4;
        pr5Var4.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        this.m0.addView(this.r1, zdf.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        m1d m1dVar = new m1d(activity);
        Paint paint = new Paint(1);
        m1dVar.a = paint;
        Paint paint2 = new Paint(1);
        m1dVar.b = paint2;
        m1dVar.e = new hn(m1dVar, 0L, 250L, i83Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        jo joVar = new jo(false, true, true);
        m1dVar.c = joVar;
        joVar.n(0.3f, 250L, i83Var);
        joVar.w(cm.M(13.0f));
        joVar.u(-1);
        joVar.x(cm.o());
        joVar.setCallback(m1dVar);
        joVar.b = 1;
        m1dVar.a(0L, false);
        this.N0 = m1dVar;
        i0(false, false);
        this.m0.addView(this.N0, zdf.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        tl9 tl9Var = new tl9(activity);
        this.S0 = tl9Var;
        tl9Var.setDelegate(rsbVar);
        tl9 tl9Var2 = this.S0;
        boolean z2 = this.S1 == 1;
        tl9Var2.r0 = -1.0f;
        tl9Var2.s0 = z2;
        tl9Var2.invalidate();
        this.o0.addView(this.S0, zdf.e(-1, 100, 87));
        this.s.a(this.S0);
        this.S0.e(true, this.E0.i() ? this.E0.getFilledProgress() : 0.0f);
        f71 f71Var = new f71(y93Var, activity, true);
        this.T0 = f71Var;
        f71Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(on6.M0(2131748470, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, zdf.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new isb(this, (byte) 9));
        pr5 pr5Var5 = new pr5(activity, 3);
        pr5Var5.r(true);
        pr5Var5.v(on6.M0(2131744235, null));
        pr5Var5.h = cm.M(320.0f);
        pr5Var5.d = 5000L;
        pr5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = pr5Var5;
        this.o0.addView(pr5Var5, zdf.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        fpd fpdVar = new fpd(activity);
        this.Z0 = fpdVar;
        fpdVar.Q = false;
        fpdVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, zdf.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new fsb(this, (byte) 8));
        fpd fpdVar2 = this.Z0;
        this.X1 = 0.0f;
        fpdVar2.b(false, 0.0f);
        taa taaVar = new taa(activity, i, new zrb(this, (byte) 20));
        this.H0 = taaVar;
        taaVar.c = new asb(this, (byte) 10);
        this.o0.addView(taaVar, zdf.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        osb osbVar = new osb(this, activity);
        this.U0 = osbVar;
        osbVar.setOnSwitchModeListener(new asb(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new asb(this, (byte) 12));
        this.q0.addView(this.U0, zdf.e(-1, 48, 55));
        this.s.a(this.U0);
        fs4 fs4Var4 = new fs4(activity);
        this.V0 = fs4Var4;
        fs4Var4.setContentDescription(on6.M0(2131754747, null));
        this.V0.setImageResource(R.drawable.stream_flip);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(j6c.c0(553648127, 1, -1));
        this.q0.addView(this.V0, zdf.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new isb(this, (byte) 10));
        fs4 fs4Var5 = new fs4(activity);
        this.W0 = fs4Var5;
        fs4Var5.setContentDescription(on6.M0(2131748472, null));
        this.W0.setImageResource(R.drawable.stream_settings);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(j6c.c0(553648127, 1, -1));
        this.q0.addView(this.W0, zdf.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new isb(this, (byte) 11));
        lr5 lr5Var = new lr5(activity);
        this.X0 = lr5Var;
        this.q0.addView(lr5Var, zdf.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        lr5 lr5Var2 = new lr5(activity);
        this.Y0 = lr5Var2;
        lr5Var2.a.t(on6.M0(2131744224, null), false, true);
        lr5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, zdf.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        f71 f71Var2 = new f71(y93Var, activity, true);
        f71Var2.setRoundRadius(24);
        this.y1 = f71Var2;
        f71Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(on6.M0(2131744210, null), false, true);
        this.y1.setOnClickListener(new isb(this, (byte) 12));
        this.q0.addView(this.y1, zdf.d(-1, 48.0f, v18.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        a29 a29Var = new a29(activity);
        a29Var.b = new ArrayList();
        a29Var.e = true;
        a29Var.h = true;
        View view = new View(activity);
        a29Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        a29Var.addView(view, zdf.e(-1, -1, v18.D1));
        a29Var.a(0, R.drawable.media_draw, on6.M0(2131754809, null));
        a29Var.a(2, R.drawable.msg_photo_sticker, on6.M0(2131754751, null));
        a29Var.a(1, R.drawable.msg_photo_text2, on6.M0(2131754802, null));
        a29Var.a(3, R.drawable.media_crop, on6.M0(2131751658, null));
        a29Var.a(4, R.drawable.msg_photo_settings, on6.M0(2131754806, null));
        String M0 = on6.M0(2131745238, null);
        a29Var.d = M0;
        a29Var.e = true;
        z19 z19Var = new z19(a29Var, activity, M0, true);
        a29Var.c = z19Var;
        z19Var.setContentDescription(on6.M0(2131745238, null));
        a29Var.addView(a29Var.c, zdf.c(-2.0f, -2));
        a29Var.e();
        this.f1 = a29Var;
        a29Var.setVisibility(8);
        this.f1.setOnClickListener(new asb(this, (byte) 13));
        this.q0.addView(this.f1, zdf.e(-1, 52, 23));
        koc kocVar = new koc(activity);
        this.t1 = kocVar;
        kocVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, zdf.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        b29 b29Var = new b29(activity, i, y93Var);
        this.s1 = b29Var;
        this.l0.addView(b29Var, zdf.e(-1, -1, v18.D1));
        m0(false);
    }

    public static qtb D(Activity activity, int i) {
        qtb qtbVar = K2;
        if (qtbVar != null && (qtbVar.b != activity || qtbVar.c != i)) {
            qtbVar.p(false);
            qtbVar = null;
            K2 = null;
        }
        if (qtbVar != null) {
            return qtbVar;
        }
        qtb qtbVar2 = new qtb(activity, i);
        K2 = qtbVar2;
        return qtbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = y40.e(context, R.drawable.story_camera);
        int M = cm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new atb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        qtb qtbVar = K2;
        if (qtbVar != null) {
            qtbVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        aqb aqbVar = this.O1;
        if (aqbVar != null) {
            return aqbVar.r();
        }
        return 1;
    }

    public final String B() {
        wsb wsbVar = this.F0;
        if (wsbVar == null || wsbVar.getCameraSession() == null) {
            return null;
        }
        if (!this.F0.isFrontface() || this.F0.getCameraSession().hasFlashModes()) {
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.y2.get(this.x2);
    }

    public final lw3 C() {
        if (this.R0 == null) {
            lw3 lw3Var = new lw3(this.b);
            this.R0 = lw3Var;
            this.o0.addView(lw3Var, zdf.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        wsb wsbVar = this.F0;
        if (wsbVar == null || wsbVar.getCameraSession() == null) {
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
            bi9 bi9Var = new bi9(R.raw.sun_outline, cm.M(28.0f), cm.M(28.0f), true, null);
            this.l1 = bi9Var;
            bi9Var.h = true;
            aqb aqbVar = this.O1;
            if (aqbVar == null || !aqbVar.y0) {
                bi9Var.L(0);
                this.l1.I(0);
            } else {
                bi9Var.I(35);
                this.l1.L(36);
            }
            this.l1.d0 = true;
            int u0 = j6c.u0(j6c.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(j6c.c0(553648127, 1, -1));
            this.m1.setOnClickListener(new isb(this, (byte) 14));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, zdf.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        vsb vsbVar = this.z1;
        if (vsbVar == null) {
            return;
        }
        this.z2 = null;
        vsbVar.getTopLayout().setAlpha(0.0f);
        this.z1.getTopLayout().setTranslationY(-cm.M(16.0f));
        this.z1.getBottomLayout().setAlpha(0.0f);
        this.z1.getBottomLayout().setTranslationY(cm.M(48.0f));
        this.z1.getWeightChooserView().setTranslationX(-cm.M(32.0f));
        this.z1.setVisibility(8);
    }

    public final boolean H() {
        return !this.e2 && (this.E0.i() ? this.E0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        l25 l25Var;
        if (this.a0 || (l25Var = this.Q0) == null) {
            return false;
        }
        return l25Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) cm.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + cm.m)));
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
        aqb aqbVar;
        aqb aqbVar2;
        f71 f71Var;
        t3b t3bVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        aqb aqbVar3;
        aqb aqbVar4;
        aqb aqbVar5;
        aqb aqbVar6;
        wsb wsbVar;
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
        a29 a29Var = this.f1;
        if (a29Var != null) {
            a29Var.b(i == 1, z);
        }
        to2 to2Var = this.M0;
        i0(i == 0 && this.S1 == 1 && !to2Var.e && !H(), z);
        if (i != 1) {
            this.e1.a(z);
        }
        c0(this.r0, !to2Var.e, z);
        c0(this.I0, (this.e2 || i != 0 || to2Var.e || this.c2 == null || H()) ? false : true, z);
        boolean z2 = this.e2;
        ftb ftbVar = this.E0;
        c0(this.J0, (z2 || i != 0 || (wsbVar = this.F0) == null || !wsbVar.a || to2Var.e || ftbVar.i()) ? false : true, true);
        c0(this.K0, (this.e2 || i != 0 || to2Var.e) ? false : true, z);
        m0(z);
        vv3 vv3Var = this.i1;
        ea1 ea1Var = this.n1;
        ei9 ei9Var = this.k1;
        fbc fbcVar = this.x1;
        fbc fbcVar2 = this.d1;
        f71 f71Var2 = this.y1;
        t3b t3bVar2 = this.t0;
        htb htbVar = this.g1;
        lr5 lr5Var = this.Y0;
        lr5 lr5Var2 = this.X0;
        taa taaVar = this.H0;
        gtb gtbVar = this.b1;
        ylb ylbVar = this.p0;
        osb osbVar = this.U0;
        tl9 tl9Var = this.S0;
        if (!z) {
            wsb wsbVar2 = this.F0;
            if (wsbVar2 != null) {
                wsbVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            gtbVar.setAlpha(((i != 1 || ftbVar.i()) && i != 2) ? 0.0f : 1.0f);
            ftbVar.setAlpha((i == 0 || (i == 1 && ftbVar.i())) ? 1.0f : 0.0f);
            tl9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            tl9Var.setTranslationY(i == 0 ? 0.0f : cm.M(16.0f));
            taaVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            osbVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            osbVar.setTranslationY((i != 0 || H()) ? cm.M(16.0f) : 0.0f);
            lr5Var2.setAlpha((i == 0 && this.e2 && !H()) ? 1.0f : 0.0f);
            lr5Var.setAlpha((i == 0 && !this.e2 && H()) ? 0.6f : 0.0f);
            ylbVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            ylbVar.setTranslationY((i == 1 || i == 2) ? 0.0f : cm.M(12.0f));
            htbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            ei9Var.setAlpha((i == 1 && this.S1 == 1) ? 1.0f : 0.0f);
            ea1Var.setAlpha((i != 1 || (this.S1 != 1 && ((aqbVar2 = this.O1) == null || TextUtils.isEmpty(aqbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            vv3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.m1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (aqbVar = this.O1) != null && aqbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            fbcVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            fbcVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            t3bVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            f71Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.m2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        wsb wsbVar3 = this.F0;
        if (wsbVar3 != null) {
            f71Var = f71Var2;
            t3bVar = t3bVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(wsbVar3, (Property<wsb, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            f71Var = f71Var2;
            t3bVar = t3bVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || ftbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(gtbVar, (Property<gtb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && ftbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ftbVar, (Property<ftb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(tl9Var, (Property<tl9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : cm.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(tl9Var, (Property<tl9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(taaVar, (Property<taa, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(osbVar, (Property<osb, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(osbVar, (Property<osb, Float>) property2, (i != 0 || H()) ? cm.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(lr5Var2, (Property<lr5, Float>) property, (i == 0 && this.e2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(lr5Var, (Property<lr5, Float>) property, (i == 0 && !this.e2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ylbVar, (Property<ylb, Float>) property, ((i == 1 && ((aqbVar6 = this.O1) == null || aqbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((aqbVar5 = this.O1) == null || aqbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = cm.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(ylbVar, (Property<ylb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(htbVar, (Property<htb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(t3bVar, (Property<t3b, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(f71Var, (Property<f71, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(fbcVar2, (Property<fbc, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(fbcVar, (Property<fbc, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(ei9Var, (Property<ei9, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ea1Var, (Property<ea1, Float>) property, (i == 1 || (this.S1 != 1 && ((aqbVar4 = this.O1) == null || TextUtils.isEmpty(aqbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(vv3Var, (Property<vv3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.m1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (aqbVar3 = this.O1) != null && aqbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<fpd, Float>) property, 0.0f));
                this.m2.playTogether(arrayList);
                this.m2.addListener(new ssb(this, b, i));
                this.m2.setDuration(460L);
                this.m2.setInterpolator(i83.h);
                this.m2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ylbVar, (Property<ylb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(htbVar, (Property<htb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(t3bVar, (Property<t3b, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(f71Var, (Property<f71, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(fbcVar2, (Property<fbc, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(fbcVar, (Property<fbc, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ei9Var, (Property<ei9, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ea1Var, (Property<ea1, Float>) property, (i == 1 || (this.S1 != 1 && ((aqbVar4 = this.O1) == null || TextUtils.isEmpty(aqbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(vv3Var, (Property<vv3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.m1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<fpd, Float>) property, 0.0f));
        this.m2.playTogether(arrayList);
        this.m2.addListener(new ssb(this, b, i));
        this.m2.setDuration(460L);
        this.m2.setInterpolator(i83.h);
        this.m2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.W1 || this.O1 == null) {
            return;
        }
        hob hobVar = this.k2;
        if (hobVar != null) {
            cm.r(hobVar);
        }
        this.l2 = true;
        this.W1 = true;
        this.k2 = new hob(this, runnable, (byte) 12);
        gtb gtbVar = this.b1;
        gtbVar.setAlpha(0.0f);
        gtbVar.setVisibility(0);
        gtbVar.n(this.O1, this.k2, j);
        gtbVar.q(this.O1, false);
        cm.g3(this.k2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        aqb aqbVar;
        aqb aqbVar2;
        aqb aqbVar3;
        vsb vsbVar;
        aqb aqbVar4;
        vsb vsbVar2;
        vsb vsbVar3;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            htb htbVar = this.g1;
            if (htbVar != null && htbVar.R1) {
                htbVar.Q1 = false;
                htbVar.z(false, false);
                return false;
            }
            if (this.U1) {
                tl9 tl9Var = this.S0;
                if (tl9Var.v0) {
                    tl9Var.v0 = false;
                    tl9Var.z0 = SystemClock.elapsedRealtime();
                    tl9Var.y0 = true;
                    ((rsb) tl9Var.a).e(false);
                    tl9Var.N.c(false);
                    tl9Var.O.c(false);
                    tl9Var.P.c(false);
                    tl9Var.invalidate();
                    return false;
                }
            } else if (!this.T1 && !htbVar.p()) {
                nsb nsbVar = this.h1;
                if (nsbVar.Q) {
                    nsbVar.d(false, true);
                    return false;
                }
                l25 l25Var = this.Q0;
                if (l25Var != null) {
                    t7 t7Var = l25Var.K;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.q2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (l25Var.w.c()) {
                        cm.w1(searchField);
                        return false;
                    }
                    l25Var.y.E(t7Var.T(true));
                    return false;
                }
                if (this.k0 != 0 || (vsbVar3 = this.z1) == null || !vsbVar3.r0()) {
                    if (this.k0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.j0;
                    ftb ftbVar = this.E0;
                    if (b == 0) {
                        ArrayList arrayList = ftbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((yo2) obj).n != null) {
                                ftbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.j0 == 1 && (((aqbVar2 = this.O1) == null || (!aqbVar2.n && !aqbVar2.u)) && !this.y0)) {
                        if (aqbVar2 != null && aqbVar2.g && ((vsbVar2 = this.z1) == null || !vsbVar2.l0())) {
                            aqb aqbVar5 = this.O1;
                            if (!aqbVar5.j) {
                            }
                        }
                        vsb vsbVar4 = this.z1;
                        if (vsbVar4 == null || !vsbVar4.r0()) {
                            if (this.z0 == 0 && (((this.P1 && !ftbVar.i() && (((vsbVar = this.z1) == null || !vsbVar.l0()) && ((aqbVar4 = this.O1) == null || aqbVar4.Z0 == null))) || !this.f1.h) && (((aqbVar3 = this.O1) == null || !aqbVar3.g || (!aqbVar3.n && !aqbVar3.u)) && !this.y0 && (aqbVar3 == null || !aqbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.z0 != 0) {
                                p(true);
                                return false;
                            }
                            y93 y93Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, y93Var, this.b);
                            String M0 = on6.M0(2131751364, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            eeVar.X = on6.M0(2131746884, null);
                            aqb aqbVar6 = this.O1;
                            if (aqbVar6 != null && !aqbVar6.g && !aqbVar6.o) {
                                alertDialog$Builder.h(on6.M0(aqbVar6.c ? 2131744174 : 2131744006, null), new fsb(this, (byte) 9));
                            }
                            aqb aqbVar7 = this.O1;
                            alertDialog$Builder.j(on6.M0((aqbVar7 == null || !aqbVar7.c || aqbVar7.g) ? 2131751365 : 2131744207, null), new fsb(this, (byte) 10));
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            eeVar.show();
                            View d = eeVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = j6c.k7;
                                m7c.X((TextView) d, i2, y93Var);
                                w2a V = j6c.V(lq2.o(j6c.u0(i2, y93Var), 51), 6, 6);
                                i7c g = m7c.g(i2, 51);
                                d.setBackground(V);
                                m7c.j(d, V, null, g, y93Var);
                            }
                        }
                    }
                    if (this.j0 != 2 || (aqbVar = this.O1) == null || aqbVar.b0) {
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
        tl9 tl9Var = this.S0;
        if (i == 0) {
            u(false);
            tl9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        htb htbVar = this.g1;
        ylb ylbVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            ylbVar.setVisibility(i2 == 1 ? 0 : 8);
            htbVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        d1d d1dVar = this.e1;
        gtb gtbVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            ylbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.k1.setVisibility(8);
            this.n1.setVisibility(8);
            this.i1.setVisibility(8);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            gtbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.d1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.t0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            koc kocVar = this.t1;
            kocVar.setAlpha(0.0f);
            kocVar.setVisibility(8);
            d1dVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        io8 io8Var = this.G1;
        if (i2 == 1) {
            aqb aqbVar = this.O1;
            if (aqbVar == null || !aqbVar.n) {
                t();
                G();
            }
            if (io8Var != null) {
                io8Var.setAllowTouch(false);
            }
            gtbVar.x(2, false);
            gtbVar.x(3, false);
            gtbVar.x(4, false);
            gtbVar.x(5, false);
            gtbVar.x(7, false);
            aqb aqbVar2 = this.O1;
            j = 0;
            d1dVar.setVisibility((aqbVar2 == null || aqbVar2.h0 < 30000) ? 8 : 0);
            ylbVar.setAlpha(1.0f);
            ylbVar.setTranslationY(0.0f);
            aqb aqbVar3 = this.O1;
            htbVar.setVisibility((aqbVar3 == null || aqbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            lw3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            pi3 pi3Var = C.h;
            if (pi3Var != null) {
                cm.r(pi3Var);
            }
            pi3 pi3Var2 = new pi3((Object) C, (byte) 17);
            C.h = pi3Var2;
            cm.g3(pi3Var2, 3500L);
            tl9Var.h();
        }
        this.Z1 = false;
        if (io8Var != null) {
            io8Var.setAllowTouch(i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1));
        }
        if (htbVar != null) {
            htbVar.h0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            l47.d0(i4).D(0);
            l47.d0(i4).Y0(false, true, false, 0);
            l47.d0(i4).Y0(false, true, false, 2);
            vnb O1 = ep7.s1(i4).O1();
            if (O1.Q == j) {
                O1.R();
            }
            ep7.s1(i4).O1().T();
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
        ftb ftbVar;
        ?? r8;
        int i3;
        CharSequence charSequence;
        SpannableStringBuilder append;
        String str;
        aqb aqbVar;
        boolean z;
        String str2;
        fbc fbcVar;
        nsb nsbVar;
        y56 y56Var;
        boolean z2;
        io8 io8Var;
        pr5 pr5Var;
        vsb vsbVar;
        pr5 pr5Var2;
        aqb aqbVar2;
        long j;
        aqb aqbVar3;
        File file;
        abc abcVar;
        ei9 ei9Var;
        CharSequence charSequence2;
        boolean z3;
        aqb aqbVar4;
        zy n;
        aqb aqbVar5;
        xxc textureView;
        aqb aqbVar6;
        ftb ftbVar2 = this.E0;
        if (i2 == 0) {
            a0(false);
            tl9 tl9Var = this.S0;
            tl9Var.setVisibility(0);
            if (tl9Var != null) {
                tl9Var.g(false);
            }
            this.U0.setVisibility(0);
            fpd fpdVar = this.Z0;
            fpdVar.setVisibility(0);
            fpdVar.setAlpha(0.0f);
            this.N0.a(0L, true);
            aqb aqbVar7 = this.O1;
            if (aqbVar7 != null) {
                aqbVar7.i(false);
                this.O1 = null;
            }
            if (ftbVar2 != null) {
                ftbVar2.b();
                tl9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new zrb(this, (byte) 11));
            lw3 lw3Var = this.R0;
            if (lw3Var != null) {
                lw3Var.setVisibility(8);
            }
            this.a1.f(true);
            pr5 pr5Var3 = this.p1;
            if (pr5Var3 != null) {
                pr5Var3.f(true);
            }
        }
        fbc fbcVar2 = this.d1;
        ylb ylbVar = this.p0;
        ei9 ei9Var2 = this.k1;
        a29 a29Var = this.f1;
        gtb gtbVar = this.b1;
        htb htbVar = this.g1;
        t3b t3bVar = this.t0;
        int i4 = this.c;
        if (i2 == 1 || i == 1) {
            aqb aqbVar8 = i2 == 1 ? this.O1 : null;
            vv3 vv3Var = this.i1;
            vv3Var.setEntry(aqbVar8);
            int i5 = this.S1;
            ftbVar = ftbVar2;
            ea1 ea1Var = this.n1;
            if (i5 == 1) {
                ei9Var2.setVisibility(0);
                aqb aqbVar9 = this.O1;
                f0(aqbVar9 != null && aqbVar9.Y, false);
                ea1Var.setVisibility(0);
                gtbVar.x(-9982, false);
                ((zu8) ea1Var.c).a(gtbVar.j(), false);
                t3bVar.setRightPadding(cm.M(144.0f));
                r8 = 0;
            } else {
                aqb aqbVar10 = this.O1;
                if (aqbVar10 == null || TextUtils.isEmpty(aqbVar10.y)) {
                    r8 = 0;
                    t3bVar.setRightPadding(cm.M(48.0f));
                } else {
                    ei9Var2.setVisibility(8);
                    r8 = 0;
                    ea1Var.setVisibility(0);
                    ((zu8) ea1Var.c).a(true, false);
                    t3bVar.setRightPadding(cm.M(48.0f));
                }
            }
            vv3Var.setVisibility(r8);
            aqb aqbVar11 = this.O1;
            if (aqbVar11 == null || !aqbVar11.u) {
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            a29Var.setVisibility(r8);
            gtbVar.setVisibility(r8);
            aqb aqbVar12 = this.O1;
            htbVar.setVisibility(((aqbVar12 == null || aqbVar12.J0 == 0) && this.z0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.c1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            aqb aqbVar13 = this.O1;
            layoutParams.bottomMargin = cm.M(((aqbVar13 == null || aqbVar13.J0 == 0) && this.z0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            ylbVar.setVisibility(0);
            ylbVar.clearFocus();
            aqb aqbVar14 = this.O1;
            htbVar.A(aqbVar14 == null ? 86400 : aqbVar14.I0, false);
            htbVar.setPeriodVisible(!ep7.s1(i4).N3() && ((aqbVar = this.O1) == null || !aqbVar.g));
            aqb aqbVar15 = this.O1;
            htbVar.setHasRoundVideo((aqbVar15 == null || aqbVar15.o0 == null) ? false : true);
            if (htbVar == null) {
                i3 = i4;
                charSequence = "";
            } else {
                aqb aqbVar16 = this.O1;
                if (aqbVar16 == null || !aqbVar16.n) {
                    i3 = i4;
                    charSequence = "";
                    htbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = aqbVar16.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        charSequence = "";
                        String r = muc.r(ep7.s1(i4).X1(Long.valueOf(peer.user_id)));
                        aqb aqbVar17 = this.O1;
                        append = new SpannableStringBuilder(ug7.o6()).append((CharSequence) " ").append((CharSequence) r);
                        aqbVar17.p = append;
                    } else {
                        charSequence = "";
                        TLRPC.Chat M0 = ep7.s1(i4).M0(Long.valueOf(-gl3.n(peer)));
                        CharSequence charSequence3 = M0 == null ? charSequence : M0.title;
                        aqb aqbVar18 = this.O1;
                        append = new SpannableStringBuilder(ug7.o6()).append((CharSequence) " ").append(charSequence3);
                        aqbVar18.p = append;
                    }
                    String str3 = this.O1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(on6.M0(2131744259, null));
                        i3 = i4;
                        spannableString.setSpan(new nf7((byte) 4), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    htbVar.v(append, str);
                }
            }
            aqb aqbVar19 = this.O1;
            boolean z4 = (aqbVar19 != null && aqbVar19.v() && this.O1.t()) ? false : true;
            boolean z5 = fbcVar2.n0;
            fbcVar2.n0 = z4;
            fbcVar2.m0.f(z4, true);
            fbcVar2.invalidate();
        } else {
            ftbVar = ftbVar2;
            i3 = i4;
            charSequence = "";
        }
        f71 f71Var = this.y1;
        fbc fbcVar3 = this.x1;
        int i6 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            t3bVar.setVisibility(0);
            fbcVar3.setVisibility(0);
            aqb aqbVar20 = this.O1;
            if (aqbVar20 == null || !aqbVar20.b0) {
                str2 = null;
            } else {
                str2 = null;
                t3bVar.l(on6.M0(2131745961, null), false);
            }
            ylbVar.setVisibility(0);
            f71Var.setVisibility(0);
            i6 = 2;
        } else {
            z = false;
            str2 = null;
        }
        if (i2 == i6) {
            t3bVar.l(on6.M0(2131745961, str2), z);
        }
        nsb nsbVar2 = this.h1;
        if (i2 == 1) {
            this.R1 = z;
            aqb aqbVar21 = this.O1;
            boolean z6 = (aqbVar21 == null || aqbVar21.J0 == 0) ? false : true;
            boolean z7 = aqbVar21 != null && aqbVar21.g;
            String M02 = on6.M0(z7 ? 2131751313 : z6 ? 2131743326 : 2131747860, null);
            boolean z8 = !z6;
            boolean z9 = z7;
            if (TextUtils.equals(M02, a29Var.d) && z8 == a29Var.e) {
                ei9Var = ei9Var2;
            } else {
                a29Var.removeView(a29Var.c);
                ei9Var = ei9Var2;
                Context context = a29Var.getContext();
                a29Var.d = M02;
                a29Var.e = z8;
                z19 z19Var = new z19(a29Var, context, M02, z8);
                a29Var.c = z19Var;
                z19Var.setContentDescription(M02);
                a29Var.addView(a29Var.c, zdf.c(-2.0f, -2));
                a29Var.e();
            }
            fbcVar3.setVisibility(8);
            f71Var.setVisibility(8);
            if (!this.l2) {
                aqb aqbVar22 = this.O1;
                if (aqbVar22 == null || !aqbVar22.u) {
                    gtbVar.set(aqbVar22);
                } else {
                    gtbVar.l(aqbVar22);
                }
            }
            this.l2 = false;
            htbVar.f.getEditText().setOnPremiumMenuLockClickListener(ep7.s1(i3).m5() ? null : new zrb(this, (byte) 12));
            nsbVar2.setVisibility(this.L1 == null ? 8 : 0);
            ArrayList arrayList = this.L1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.N1;
                ArrayList arrayList3 = this.M1;
                nsbVar2.d(false, false);
                nsbVar2.c = arrayList;
                nsbVar2.d = arrayList2;
                nsbVar2.e = arrayList3;
                nsbVar2.x = new y2c(Integer.toString(arrayList.size()), 20.0f, cm.q1("fonts/num.otf"));
                nsbVar2.O = new y2c(on6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                nsbVar2.b.k3.O(false);
                nsbVar2.setSelected(this.L1.indexOf(this.O1));
            }
            fbcVar2.setMaxCount((z6 || z9 || this.L1 != null || ((aqbVar6 = this.O1) != null && (aqbVar6.v() || !this.O1.K))) ? 1 : 3);
            if (i != 2) {
                aqb aqbVar23 = this.O1;
                if (aqbVar23 == null || !(aqbVar23.c || aqbVar23.g || this.y0)) {
                    htbVar.c0 = true;
                    charSequence2 = charSequence;
                    htbVar.f.setText(charSequence2);
                    aqb aqbVar24 = this.O1;
                    a29Var.d(4, aqbVar24 != null || ((!aqbVar24.u || aqbVar24.K) && !aqbVar24.v()));
                    boolean z10 = g31.a;
                    a29Var.d(3, false);
                    if (!this.R1 && !htbVar.o()) {
                        vnb O1 = ep7.s1(i3).O1();
                        int A = A();
                        n = O1.n();
                        if (n != null || !n.a(O1.a, A) || ((aqbVar5 = this.O1) != null && (aqbVar5.g || aqbVar5.J0 != 0))) {
                            z3 = true;
                            a29Var.setShareEnabled(z3);
                            aqb aqbVar25 = this.O1;
                            ei9Var.setImageResource((aqbVar25 == null && aqbVar25.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            boolean z11 = false;
                            gtbVar.setVisibility(0);
                            fbcVar2.setVisibility(0);
                            t3bVar.setVisibility(0);
                            t3bVar.setTranslationX(0.0f);
                            aqbVar4 = this.O1;
                            if (aqbVar4 != null) {
                                if (aqbVar4.J0 != 0) {
                                    t3bVar.l(charSequence2, false);
                                } else if (aqbVar4.g) {
                                    y56Var = null;
                                    t3bVar.l(on6.M0(2131745960, null), false);
                                    fbcVar = fbcVar3;
                                    nsbVar = nsbVar2;
                                } else if (aqbVar4.u) {
                                    t3bVar.l(on6.M0(2131745958, null), false);
                                } else {
                                    if (aqbVar4.n) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        int i7 = i3;
                                        ae0 ae0Var = new ae0(32.0f, i7, t3bVar);
                                        t3bVar.setTranslationX(-cm.M(6.0f));
                                        SpannableString spannableString2 = new SpannableString("a");
                                        spannableString2.setSpan(ae0Var, 0, 1, 33);
                                        if (this.O1.q instanceof TLRPC.TL_peerUser) {
                                            TLRPC.User X1 = ep7.s1(i7).X1(Long.valueOf(this.O1.q.user_id));
                                            ae0Var.e(X1);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append((CharSequence) muc.r(X1));
                                            fbcVar = fbcVar3;
                                            nsbVar = nsbVar2;
                                        } else {
                                            fbcVar = fbcVar3;
                                            nsbVar = nsbVar2;
                                            TLRPC.Chat M03 = ep7.s1(i7).M0(Long.valueOf(-gl3.n(this.O1.q)));
                                            ae0Var.b(M03);
                                            spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                            spannableStringBuilder.append(M03 != null ? M03.title : charSequence2);
                                        }
                                        t3bVar.l(spannableStringBuilder, false);
                                        z2 = true;
                                        y56Var = null;
                                        if (i == z2) {
                                            y56 y56Var2 = htbVar.Y0;
                                            if (y56Var2 != null) {
                                                y56Var2.v();
                                                htbVar.Y0 = y56Var;
                                            }
                                            this.o1.f(z2);
                                            nsb nsbVar3 = nsbVar;
                                            if (nsbVar3.Q) {
                                                nsbVar3.d(false, z2);
                                            }
                                        }
                                        if (i2 == 2 && (aqbVar2 = this.O1) != null) {
                                            j = aqbVar2.e0;
                                            if (j < 0) {
                                                aqbVar2.e0 = 0L;
                                                j = 0;
                                            }
                                            this.Q1 = j;
                                            long duration = gtbVar.getDuration() >= 100 ? this.O1.h0 : gtbVar.getDuration();
                                            aqbVar3 = this.O1;
                                            if (aqbVar3.h0 <= 0) {
                                                aqbVar3.h0 = duration;
                                            }
                                            file = aqbVar3.Z0;
                                            if (file == null) {
                                                file = aqbVar3.L;
                                            }
                                            String absolutePath = file.getAbsolutePath();
                                            aqb aqbVar26 = this.O1;
                                            this.x1.o(false, absolutePath, aqbVar26.h0, aqbVar26.P);
                                            aqb aqbVar27 = this.O1;
                                            float f = duration;
                                            long j2 = (long) (aqbVar27.Z * f);
                                            long j3 = (long) (aqbVar27.a0 * f);
                                            fbcVar.d1 = j2;
                                            fbcVar.e1 = j3;
                                            abcVar = fbcVar.h;
                                            if (abcVar != null) {
                                                abcVar.a(true);
                                            }
                                            bhb bhbVar = new bhb(this, (byte) 3);
                                            fbcVar.setDelegate(new pf9((Object) bhbVar, (byte) 15));
                                            float max = (this.Q1 / Math.max(1L, duration)) * 0.96f;
                                            fbcVar.setVideoLeft(max);
                                            fbcVar.setVideoRight(0.04f + max);
                                            bhbVar.a(Boolean.TRUE, Float.valueOf(max));
                                        }
                                        io8Var = this.G1;
                                        if (io8Var != null) {
                                            io8Var.setAllowTouch(false);
                                        }
                                        pr5Var = this.q1;
                                        if (pr5Var != null) {
                                            pr5Var.f(true);
                                        }
                                        w41.e();
                                        if (htbVar != null) {
                                            od1 od1Var = htbVar.f;
                                            od1Var.l();
                                            od1Var.m(true);
                                            htbVar.h0 = true;
                                        }
                                        if (gtbVar != 0) {
                                            gtbVar.x(8, i2 != 1);
                                        }
                                        vsbVar = this.z1;
                                        if (vsbVar != null) {
                                            vsbVar.setCoverPreview(i2 != 1);
                                        }
                                        pr5Var2 = this.r1;
                                        if (pr5Var2 != null) {
                                            pr5Var2.f(true);
                                        }
                                        ftbVar.setPreview(i2 != 1 && ftbVar.i());
                                    }
                                    z11 = false;
                                }
                                fbcVar = fbcVar3;
                                nsbVar = nsbVar2;
                                z2 = true;
                                y56Var = null;
                                if (i == z2) {
                                }
                                if (i2 == 2) {
                                    j = aqbVar2.e0;
                                    if (j < 0) {
                                    }
                                    this.Q1 = j;
                                    if (gtbVar.getDuration() >= 100) {
                                    }
                                    aqbVar3 = this.O1;
                                    if (aqbVar3.h0 <= 0) {
                                    }
                                    file = aqbVar3.Z0;
                                    if (file == null) {
                                    }
                                    String absolutePath2 = file.getAbsolutePath();
                                    aqb aqbVar262 = this.O1;
                                    this.x1.o(false, absolutePath2, aqbVar262.h0, aqbVar262.P);
                                    aqb aqbVar272 = this.O1;
                                    float f2 = duration;
                                    long j22 = (long) (aqbVar272.Z * f2);
                                    long j32 = (long) (aqbVar272.a0 * f2);
                                    fbcVar.d1 = j22;
                                    fbcVar.e1 = j32;
                                    abcVar = fbcVar.h;
                                    if (abcVar != null) {
                                    }
                                    bhb bhbVar2 = new bhb(this, (byte) 3);
                                    fbcVar.setDelegate(new pf9((Object) bhbVar2, (byte) 15));
                                    float max2 = (this.Q1 / Math.max(1L, duration)) * 0.96f;
                                    fbcVar.setVideoLeft(max2);
                                    fbcVar.setVideoRight(0.04f + max2);
                                    bhbVar2.a(Boolean.TRUE, Float.valueOf(max2));
                                }
                                io8Var = this.G1;
                                if (io8Var != null) {
                                }
                                pr5Var = this.q1;
                                if (pr5Var != null) {
                                }
                                w41.e();
                                if (htbVar != null) {
                                }
                                if (gtbVar != 0) {
                                }
                                vsbVar = this.z1;
                                if (vsbVar != null) {
                                }
                                pr5Var2 = this.r1;
                                if (pr5Var2 != null) {
                                }
                                ftbVar.setPreview(i2 != 1 && ftbVar.i());
                            }
                            fbcVar = fbcVar3;
                            nsbVar = nsbVar2;
                            y56Var = null;
                            t3bVar.l(on6.M0(2131745959, null), z11);
                        }
                    }
                    z3 = false;
                    a29Var.setShareEnabled(z3);
                    aqb aqbVar252 = this.O1;
                    ei9Var.setImageResource((aqbVar252 == null && aqbVar252.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    boolean z112 = false;
                    gtbVar.setVisibility(0);
                    fbcVar2.setVisibility(0);
                    t3bVar.setVisibility(0);
                    t3bVar.setTranslationX(0.0f);
                    aqbVar4 = this.O1;
                    if (aqbVar4 != null) {
                    }
                    fbcVar = fbcVar3;
                    nsbVar = nsbVar2;
                    y56Var = null;
                    t3bVar.l(on6.M0(2131745959, null), z112);
                } else {
                    if (aqbVar23.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    aqb aqbVar28 = this.O1;
                    if (aqbVar28.K && aqbVar28.a1 != null && (textureView = gtbVar.getTextureView()) != null) {
                        textureView.setDelegate(new fsb(this, (byte) 2));
                    }
                    htbVar.setText(this.O1.C0);
                }
            }
            charSequence2 = charSequence;
            aqb aqbVar242 = this.O1;
            a29Var.d(4, aqbVar242 != null || ((!aqbVar242.u || aqbVar242.K) && !aqbVar242.v()));
            boolean z102 = g31.a;
            a29Var.d(3, false);
            if (!this.R1) {
                vnb O12 = ep7.s1(i3).O1();
                int A2 = A();
                n = O12.n();
                if (n != null) {
                }
                z3 = true;
                a29Var.setShareEnabled(z3);
                aqb aqbVar2522 = this.O1;
                ei9Var.setImageResource((aqbVar2522 == null && aqbVar2522.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                boolean z1122 = false;
                gtbVar.setVisibility(0);
                fbcVar2.setVisibility(0);
                t3bVar.setVisibility(0);
                t3bVar.setTranslationX(0.0f);
                aqbVar4 = this.O1;
                if (aqbVar4 != null) {
                }
                fbcVar = fbcVar3;
                nsbVar = nsbVar2;
                y56Var = null;
                t3bVar.l(on6.M0(2131745959, null), z1122);
            }
            z3 = false;
            a29Var.setShareEnabled(z3);
            aqb aqbVar25222 = this.O1;
            ei9Var.setImageResource((aqbVar25222 == null && aqbVar25222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            boolean z11222 = false;
            gtbVar.setVisibility(0);
            fbcVar2.setVisibility(0);
            t3bVar.setVisibility(0);
            t3bVar.setTranslationX(0.0f);
            aqbVar4 = this.O1;
            if (aqbVar4 != null) {
            }
            fbcVar = fbcVar3;
            nsbVar = nsbVar2;
            y56Var = null;
            t3bVar.l(on6.M0(2131745959, null), z11222);
        } else {
            fbcVar = fbcVar3;
            nsbVar = nsbVar2;
            y56Var = null;
        }
        z2 = true;
        if (i == z2) {
        }
        if (i2 == 2) {
        }
        io8Var = this.G1;
        if (io8Var != null) {
        }
        pr5Var = this.q1;
        if (pr5Var != null) {
        }
        w41.e();
        if (htbVar != null) {
        }
        if (gtbVar != 0) {
        }
        vsbVar = this.z1;
        if (vsbVar != null) {
        }
        pr5Var2 = this.r1;
        if (pr5Var2 != null) {
        }
        ftbVar.setPreview(i2 != 1 && ftbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            etb etbVar = this.l0;
            etbVar.setAlpha(1.0f);
            etbVar.setTranslationX(0.0f);
            etbVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        zrb zrbVar = this.B2;
        if (zrbVar != null) {
            zrbVar.run();
            this.B2 = null;
        } else {
            P();
        }
        aqb aqbVar = this.O1;
        if (aqbVar != null) {
            if (aqbVar.n) {
                t();
                G();
                r();
            } else if (aqbVar.u) {
                if (aqbVar.K) {
                    this.b1.t(aqbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        lq9 lq9Var;
        boolean z = false;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.B2 = new zrb(this, (byte) 8);
            }
        }
        htb htbVar = this.g1;
        if (htbVar != null) {
            htbVar.f.v();
        }
        tl9 tl9Var = this.S0;
        if (tl9Var != null) {
            tl9Var.h();
        }
        byte b = 1;
        b29 b29Var = this.s1;
        if (b29Var != null) {
            vnb O1 = ep7.s1(b29Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(ztc.h(O1.a).n);
            b29Var.b = O1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            b29Var.c.invalidate();
        }
        vsb vsbVar = this.z1;
        if (vsbVar != null && (lq9Var = vsbVar.s0.d) != null) {
            lq9Var.postRunnable(lq9Var.x);
        }
        gtb gtbVar = this.b1;
        if (gtbVar != null) {
            gtbVar.x(0, false);
        }
        qw3 qw3Var = ep7.s1(this.c).O1().w;
        if (qw3Var.c || qw3Var.d) {
            return;
        }
        qw3Var.d = true;
        mw3 mw3Var = new mw3(qw3Var, b);
        sr7 a0 = sr7.a0(qw3Var.a);
        a0.a.b(new hm7((Object) a0, z, (Object) mw3Var, (byte) 18));
    }

    public final void Q(int i, int i2) {
        vsb vsbVar;
        ctb ctbVar;
        dtb dtbVar;
        vsb vsbVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (vsbVar2 = this.z1) != null) {
            vsbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (vsbVar = this.z1) != null) {
            vsbVar.H0.setLayerType(0, null);
        }
        io8 io8Var = this.G1;
        if (io8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            io8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            ctb ctbVar2 = this.v1;
            if (ctbVar2 != null) {
                ctbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (ctbVar = this.v1) != null) {
            ctbVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            ctb ctbVar3 = this.v1;
            ctbVar3.y = null;
            g73 g73Var = ctbVar3.f;
            g73Var.P = null;
            g73Var.d = null;
            g73Var.N = false;
            ctbVar3.d.setVisibility(8);
            ctbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            dtb dtbVar2 = this.w1;
            if (dtbVar2 != null) {
                dtbVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (dtbVar = this.w1) == null) {
            return;
        }
        dtbVar.setVisibility(8);
        this.w1.setAppearProgress(0.0f);
        dtb dtbVar3 = this.w1;
        dtbVar3.b = null;
        g73 g73Var2 = dtbVar3.h;
        g73Var2.P = null;
        g73Var2.d = null;
        g73Var2.N = false;
        dtbVar3.e.setVisibility(8);
        dtbVar3.setVisibility(8);
    }

    public final void R(ltb ltbVar) {
        zy n;
        ptb ptbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ep7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (ptbVar = this.n) != null && ptbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cm.v3(windowManager, ptbVar, layoutParams);
            windowManager.addView(ptbVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = ep7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (ltbVar != null) {
            this.J = ltbVar;
            this.N = ltbVar.a;
            rectF.set(ltbVar.c);
            this.K = ltbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = cm.M(100.0f);
            Point point = cm.q;
            rectF.set(0.0f, M, point.x, cm.M(100.0f) + point.y);
            this.K = cm.M(8.0f);
        }
        jtb jtbVar = this.r;
        jtbVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        jtbVar.setTranslationX(0.0f);
        jtbVar.setTranslationY(0.0f);
        jtbVar.b(0.0f);
        jtbVar.setScaleX(1.0f);
        jtbVar.setScaleY(1.0f);
        this.O = 0.0f;
        cm.h2(this.b);
        e(1.0f, true, new zrb(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(ktb ktbVar, aqb aqbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ep7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cm.v3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.O1 = aqbVar;
        this.S1 = aqbVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (ktbVar != null) {
            this.J = ktbVar;
            this.N = ktbVar.a;
            rectF.set(ktbVar.c);
            this.K = ktbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = cm.M(100.0f);
            Point point = cm.q;
            rectF.set(0.0f, M, point.x, cm.M(100.0f) + point.y);
            this.K = cm.M(8.0f);
        }
        jtb jtbVar = this.r;
        jtbVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        jtbVar.setTranslationX(0.0f);
        jtbVar.setTranslationY(0.0f);
        jtbVar.b(0.0f);
        jtbVar.setScaleX(1.0f);
        jtbVar.setScaleY(1.0f);
        this.O = 0.0f;
        cm.h2(this.b);
        aqb aqbVar2 = this.O1;
        if (aqbVar2 != null) {
            this.g1.setText(aqbVar2.C0);
        }
        K(new zrb(this, (byte) 2), j);
        J(this.O1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.f1.b(false, false);
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void T() {
        y56 y56Var;
        byte b = 1;
        gtb gtbVar = this.b1;
        if (gtbVar != null) {
            gtbVar.x(4, true);
        }
        htb htbVar = this.g1;
        if (htbVar != null && (y56Var = htbVar.Y0) != null) {
            y56Var.v();
            htbVar.Y0 = null;
        }
        m09 m09Var = new m09((e) new xsb(this, (byte) 1), 14, false);
        m09Var.setOnDismissListener(new ksb(this, b));
        m09Var.show();
    }

    public final void U(ktb ktbVar, aqb aqbVar) {
        zy n;
        ptb ptbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ep7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (ptbVar = this.n) != null && ptbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cm.v3(windowManager, ptbVar, layoutParams);
            windowManager.addView(ptbVar, layoutParams);
            g0();
        }
        this.O1 = aqbVar;
        wrb.a(i, aqbVar);
        aqb aqbVar2 = this.O1;
        int i2 = (aqbVar2 == null || !aqbVar2.K) ? 0 : 1;
        this.S1 = i2;
        this.w0.g = aqbVar2 != null && aqbVar2.u && i2 == 1;
        if (this.z0 == 0 && (n = ep7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (ktbVar != null) {
            this.J = ktbVar;
            this.N = ktbVar.a;
            rectF.set(ktbVar.c);
            this.K = ktbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = cm.M(100.0f);
            Point point = cm.q;
            rectF.set(0.0f, M, point.x, cm.M(100.0f) + point.y);
            this.K = cm.M(8.0f);
        }
        jtb jtbVar = this.r;
        jtbVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        jtbVar.setTranslationX(0.0f);
        jtbVar.setTranslationY(0.0f);
        jtbVar.b(0.0f);
        jtbVar.setScaleX(1.0f);
        jtbVar.setScaleY(1.0f);
        this.O = 0.0f;
        cm.h2(this.b);
        aqb aqbVar3 = this.O1;
        if (aqbVar3 != null) {
            this.g1.setText(aqbVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new zrb(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        nq9 nq9Var = this.A1;
        if (nq9Var != null) {
            nq9Var.bringToFront();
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
        koc kocVar = this.t1;
        if (kocVar != null) {
            kocVar.bringToFront();
        }
        io8 io8Var = this.G1;
        if (io8Var != null) {
            io8Var.bringToFront();
        }
        ao8 ao8Var = this.I1;
        if (ao8Var != null) {
            ao8Var.bringToFront();
        }
        co8 co8Var = this.J1;
        if (co8Var != null) {
            co8Var.bringToFront();
        }
        b29 b29Var = this.s1;
        if (b29Var != null) {
            b29Var.bringToFront();
        }
        be1 be1Var = this.u1;
        if (be1Var != null) {
            be1Var.bringToFront();
        }
    }

    public final void W(aqb aqbVar, boolean z) {
        aqb aqbVar2;
        boolean z2;
        if (aqbVar == null || this.b1.getWidth() <= 0 || this.b1.getHeight() <= 0) {
            return;
        }
        File file = z ? aqbVar.O0 : aqbVar.N0;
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
        cm.n0 = true;
        view.draw(canvas);
        cm.n0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        xxc textureView = this.b1.getTextureView();
        if (aqbVar.K && !aqbVar.u && textureView != null) {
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
        File file2 = aqbVar.Q0;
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
                pj4.g(e, true);
            }
        }
        File file3 = aqbVar.P0;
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
                pj4.g(e2, true);
            }
        }
        vsb vsbVar = this.z1;
        if (vsbVar != null && vsbVar.v0 != null) {
            canvas.save();
            canvas.scale(f, f);
            vsb vsbVar2 = this.z1;
            vsbVar2.m0 = true;
            dc8 dc8Var = vsbVar2.v0;
            dc8Var.a = true;
            dc8Var.draw(canvas);
            vsb vsbVar3 = this.z1;
            vsbVar3.v0.a = false;
            vsbVar3.m0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = aqb.w(this.c, "jpg");
        if (z) {
            aqbVar2 = aqbVar;
            z2 = z;
            Utilities.g.b(new bn7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) aqbVar2, (byte) 22));
        } else {
            aqbVar2 = aqbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                pj4.g(e3, true);
            }
        }
        if (!z2) {
            aqbVar2.N0 = w;
        }
        aqbVar2.b1 = createScaledBitmap;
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
        zy n;
        ?? r16;
        urb urbVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (urbVar != null) {
            urbVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        uy0 uy0Var = uy0.H;
        if (z) {
            vv3 vv3Var = this.i1;
            vv3Var.getClass();
            vv3Var.c(on6.N0("VideoConvertFail"));
            uy0Var.a();
            z19 z19Var = this.f1.c;
            int i = -this.Y1;
            this.Y1 = i;
            cm.D3(i, z19Var, null);
            return;
        }
        htb htbVar = this.g1;
        if (htbVar != null && htbVar.o()) {
            uy0Var.a();
            ko koVar = htbVar.w;
            int i2 = -this.Y1;
            this.Y1 = i2;
            cm.D3(i2, koVar, null);
            htbVar.e();
            return;
        }
        aqb aqbVar = this.O1;
        int i3 = this.c;
        byte b = 0;
        if ((aqbVar == null || (!aqbVar.g && aqbVar.J0 == 0)) && (n = ep7.s1(i3).j0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = ep7.s1(i3).m5();
        y93 y93Var = this.a;
        boolean z2 = true;
        if (htbVar != null && !this.O1.D0) {
            CharSequence text = htbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((b5c[]) spannable.getSpans(0, text.length(), b5c.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new d51(this.n, y93Var).Q(R.raw.voip_invite, 36, cm.Q2(on6.M0(2131744102, null), j6c.Rc, 0, new lsb(this, (byte) 1), y93Var)).k(true);
                    int i4 = -this.Y1;
                    this.Y1 = i4;
                    cm.D3(i4, htbVar, null);
                    return;
                }
            }
        }
        aqb aqbVar2 = this.O1;
        if (aqbVar2.g || aqbVar2.J0 != 0) {
            aqbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.R != 0) {
            aqbVar2.v0 = ep7.s1(i3).j1(this.R);
        }
        gtb gtbVar = this.b1;
        gtbVar.x(3, true);
        urb urbVar2 = new urb(this.b, this.O1.I0, y93Var);
        urbVar2.M0(this.O1.E0);
        urbVar2.L0(this.O1.v0);
        urbVar2.y1 = this.Q;
        urbVar2.N1 = new asb(this, (byte) 15);
        urbVar2.y0(!this.E0.i());
        ArrayList arrayList = this.M1;
        urbVar2.I0(arrayList == null ? this.O1.r() : arrayList.size());
        urbVar2.G0(false);
        CharSequence text2 = htbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (grc grcVar : (grc[]) ((Spanned) text2).getSpans(0, text2.length(), grc.class)) {
                if (grcVar != null) {
                    try {
                        TLRPC.User X1 = ep7.s1(i3).X1(Long.valueOf(Long.parseLong(grcVar.getURL())));
                        if (X1 != null && !muc.D(X1) && muc.p(X1) != null && !arrayList2.contains(X1)) {
                            arrayList2.add(muc.p(X1));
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
                        TLObject c2 = ep7.s1(i3).c2(charSequence);
                        if (c2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) c2;
                            if (!user.bot && !muc.D(user) && user.id != 777000 && !muc.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject c22 = ep7.s1(i3).c2(charSequence2);
                r16 = z4;
                if (c22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) c22;
                    r16 = z4;
                    if (!user2.bot) {
                        r16 = z4;
                        if (!muc.D(user2)) {
                            r16 = z4;
                            if (user2.id != 777000) {
                                r16 = z4;
                                if (!muc.B(user2)) {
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
        urbVar2.L1 = arrayList2;
        urbVar2.P1 = new asb(this, (byte) 16);
        urbVar2.Q1 = new asb(this, (byte) 17);
        urbVar2.M1 = new fsb(this, (byte) 11);
        this.u0 = urbVar2;
        aqb aqbVar3 = this.O1;
        if (aqbVar3.K) {
            if (gtbVar != null && !aqbVar3.f0 && this.j0 != 2) {
                aqbVar3.e0 = gtbVar.getCurrentPosition();
                asb asbVar = new asb(this, (byte) 18);
                nq9 nq9Var = this.A1;
                View view = this.D1;
                View[] viewArr = new View[3];
                viewArr[0] = gtbVar;
                viewArr[r16] = nq9Var;
                viewArr[2] = view;
                gtbVar.g(asbVar, viewArr);
            }
            urb urbVar3 = this.u0;
            Bitmap bitmap = this.O1.g0;
            zrb zrbVar = new zrb(this, (byte) 27);
            if (bitmap != null) {
                urbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            urbVar3.U1 = bitmapDrawable;
            urbVar3.V1 = zrbVar;
            jt1 jt1Var = urbVar3.k1;
            if (jt1Var != null) {
                for (View view2 : jt1Var.getViewPages()) {
                    if (view2 instanceof prb) {
                        prb prbVar = (prb) view2;
                        prbVar.h(false);
                        prbVar.f(false);
                    }
                }
            }
        }
        this.u0.setOnDismissListener(new ksb(this, b));
        this.u0.show();
    }

    public final void Y(mtb mtbVar) {
        int i = 0;
        RectF rectF = this.L;
        if (mtbVar != null) {
            this.J = mtbVar;
            this.N = mtbVar.a;
            rectF.set(mtbVar.c);
            this.K = mtbVar.b;
        } else {
            this.J = null;
            this.N = false;
            float M = cm.M(100.0f);
            Point point = cm.q;
            rectF.set(0.0f, M, point.x, cm.M(100.0f) + point.y);
            this.K = cm.M(8.0f);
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, v18.w1);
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
                    pq2 pq2Var = new pq2(new ColorDrawable(-14540254), mutate);
                    int M = cm.M(64.0f);
                    int M2 = cm.M(64.0f);
                    pq2Var.e = M;
                    pq2Var.f = M2;
                    this.E0.setCameraThumb(pq2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = j6c.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, j6c.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder V2 = cm.V2(on6.M0(2131746914, null));
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.X = V2;
                        alertDialog$Builder.j(on6.M0(2131746906, null), new fsb(this, (byte) 5));
                        alertDialog$Builder.g(on6.M0(2131751731, null), null);
                        eeVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, v18.v1);
                    this.A2 = true;
                }
            }
            if (this.w2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new zrb(this, b));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = t25.a().c;
        msb msbVar = this.D2;
        if (!arrayList.contains(msbVar)) {
            arrayList.add(msbVar);
        }
        int i = this.c;
        v18.f(i).a(this, v18.D5);
        v18.f(i).a(this, v18.e3);
    }

    public final void b0(Runnable runnable) {
        wsb wsbVar = this.F0;
        if (wsbVar == null || wsbVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new hsb(this, this.F0.getTextureView().getBitmap(), runnable, (byte) 0));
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
        jtb jtbVar = this.r;
        float f = jtbVar.a;
        float f2 = jtbVar.b;
        jtbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new m02(this, f, f2, (byte) 9));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(i83.h);
        this.n2.addListener(new tsb(this, (byte) 0));
        this.n2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new usb(this, (byte) 1)).setListener(new px((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(i83.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        lw3 lw3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            l25 l25Var = this.Q0;
            byte b = 0;
            if (l25Var == null) {
                if (z) {
                    s(false);
                }
                l25Var = this.Q0;
                if (l25Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (l25Var.b0) {
                this.u2 = new bsb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            j7b j7bVar = this.s2;
            if (j7bVar != null) {
                j7bVar.d();
                this.s2 = null;
            }
            l25 l25Var2 = this.Q0;
            if (l25Var2 == null) {
                if (z) {
                    s(false);
                }
                l25Var2 = this.Q0;
                if (l25Var2 == null) {
                    return;
                }
            }
            l25Var2.O = false;
            if (z && (lw3Var = this.R0) != null) {
                lw3Var.a(false);
            }
            jtb jtbVar = this.r;
            if (jtbVar != null) {
                jtbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.Q0.setImportantForAccessibility(z ? 0 : 4);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            ptb ptbVar = this.n;
            float height = z ? 0.0f : (ptbVar.getHeight() - this.Q0.h()) + (cm.n * 2.5f);
            ptbVar.getHeight();
            l25 l25Var3 = this.Q0;
            l25Var3.O = !z;
            this.o2 = this.n2 == null;
            byte b3 = 2;
            if (z) {
                j7b j7bVar2 = new j7b(l25Var3, j7b.p, height);
                this.s2 = j7bVar2;
                j7bVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new t42(this, height, b3));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new gsb(this, b));
                this.r2.addListener(new tsb(this, b2));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(i83.h);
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
            pj4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // r18
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zy n;
        if (i == v18.D5) {
            tl9 tl9Var = this.S0;
            if (tl9Var == null || this.Z1) {
                return;
            }
            tl9Var.h();
            return;
        }
        if (i == v18.e3) {
            byte b = this.j0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = ep7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
                    aqb aqbVar = this.O1;
                    if (aqbVar == null || aqbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.R1 && !this.g1.o()) {
                vnb O1 = ep7.s1(i3).O1();
                int A = A();
                zy n2 = O1.n();
                if (n2 != null) {
                    if (n2.a(O1.a, A)) {
                        aqb aqbVar2 = this.O1;
                        if (aqbVar2 != null) {
                            if (!aqbVar2.g) {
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
        jtb jtbVar = this.r;
        if (!z) {
            this.P = null;
            this.M = f;
            i();
            jtbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.T.d();
        v18.e().k(v18.l1, 512);
        this.P = Float.valueOf(this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.I = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new gsb(this, b));
        this.I.addListener(new es4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.I.setDuration(250L);
            this.I.setInterpolator(i83.h);
        } else if (f > 0.0f || jtbVar.a < cm.M(20.0f)) {
            this.I.setDuration(300L);
            this.I.setInterpolator(new if4((byte) 1));
        } else if (f >= 0.0f || !this.S) {
            this.I.setDuration(400L);
            this.I.setInterpolator(i83.h);
        } else {
            this.I.setDuration(200L);
            this.I.setInterpolator(i83.h);
            this.S = false;
        }
        this.I.start();
    }

    public final void e0(String str) {
        int i;
        hcc hccVar = this.I0;
        hccVar.clearAnimation();
        wsb wsbVar = this.F0;
        if ((wsbVar != null && wsbVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(hccVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                hccVar.setContentDescription(on6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            hccVar.setContentDescription(on6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                hccVar.setContentDescription(on6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            hccVar.setContentDescription(on6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (hccVar.n != i) {
            hccVar.n = i;
            ValueAnimator valueAnimator = hccVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                hccVar.r = null;
            }
            hccVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(hccVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        to2 to2Var;
        if (z) {
            pr5 pr5Var = this.p1;
            if (pr5Var != null) {
                pr5Var.f(true);
            }
            pr5 pr5Var2 = this.q1;
            if (pr5Var2 != null) {
                pr5Var2.f(true);
            }
            pr5 pr5Var3 = this.o1;
            if (pr5Var3 != null) {
                pr5Var3.f(true);
            }
            pr5 pr5Var4 = this.a1;
            if (pr5Var4 != null) {
                pr5Var4.f(true);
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
        if (z && (to2Var = this.M0) != null && to2Var.e) {
            to2Var.a(false, z2);
        }
        m0(z2);
        osb osbVar = this.U0;
        lr5 lr5Var = this.Y0;
        lr5 lr5Var2 = this.X0;
        if (!z2) {
            lr5Var2.setAlpha((z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
            lr5Var2.setTranslationY((z && this.j0 == 0 && !H()) ? 0.0f : cm.M(16.0f));
            lr5Var.setAlpha((!z && this.j0 == 0 && H()) ? 0.6f : 0.0f);
            lr5Var.setTranslationY((!z && this.j0 == 0 && H()) ? 0.0f : cm.M(16.0f));
            osbVar.setAlpha((z || this.j0 != 0 || H()) ? 0.0f : 1.0f);
            osbVar.setTranslationY((z || this.j0 != 0 || H()) ? cm.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(lr5Var2, (Property<lr5, Float>) property, (z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(lr5Var2, (Property<lr5, Float>) property2, (z && this.j0 == 0 && !H()) ? 0.0f : cm.M(16.0f)), ObjectAnimator.ofFloat(lr5Var, (Property<lr5, Float>) property, (!z && this.j0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(lr5Var, (Property<lr5, Float>) property2, (!z && this.j0 == 0 && H()) ? 0.0f : cm.M(16.0f)), ObjectAnimator.ofFloat(osbVar, (Property<osb, Float>) property, (z || this.j0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(osbVar, (Property<osb, Float>) property2, (z || this.j0 != 0 || H()) ? cm.M(16.0f) : 0.0f));
        this.d2.setDuration(260L);
        this.d2.setInterpolator(i83.h);
        this.d2.start();
    }

    public final void f0(boolean z, boolean z2) {
        bi9 bi9Var = this.j1;
        if (bi9Var == null) {
            bi9 bi9Var2 = new bi9(R.raw.media_mute_unmute, cm.M(28.0f), cm.M(28.0f), true, null);
            this.j1 = bi9Var2;
            bi9Var2.J *= 1.5f;
            bi9Var = bi9Var2;
        }
        this.k1.setAnimation(bi9Var);
        bi9 bi9Var3 = this.j1;
        if (!z2) {
            bi9Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (bi9Var3.e0 > 20) {
                bi9Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
            return;
        }
        int i = bi9Var3.e0;
        if (i == 0 || i >= 43) {
            return;
        }
        bi9Var3.L(43);
        this.j1.start();
    }

    public final void g(Runnable runnable) {
        aqb aqbVar;
        Runnable runnable2;
        gtb gtbVar;
        ko8 ko8Var = this.F1;
        if (ko8Var == null || (aqbVar = this.O1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        aqbVar.j |= ko8Var.a();
        aqb aqbVar2 = this.O1;
        ko8 ko8Var2 = this.F1;
        File file = aqbVar2.Z0;
        if (file != null) {
            file.delete();
            aqbVar2.Z0 = null;
        }
        r07 savedFilterState = ko8Var2.getSavedFilterState();
        aqbVar2.a1 = savedFilterState;
        if (aqbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = ko8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = aqbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, aqbVar2.k0 / 2.0f, aqbVar2.l0 / 2.0f);
                    matrix.postRotate(-aqbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    aqbVar2.n0.preScale(aqbVar2.k0 / createBitmap.getWidth(), aqbVar2.l0 / createBitmap.getHeight());
                    aqbVar2.k0 = createBitmap.getWidth();
                    aqbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = aqbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        aqbVar2.Z0.delete();
                    }
                    String k = aqb.k(aqbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    aqbVar2.Z0 = aqb.w(aqbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(aqbVar2.Z0));
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new ho7((Object) aqbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            aqb aqbVar3 = this.O1;
            if (aqbVar3.K || (gtbVar = this.b1) == null) {
                return;
            }
            gtbVar.set(aqbVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new vp(this, (byte) 3));
    }

    public final void h() {
        if (this.O1 == null || this.H1 == null) {
            return;
        }
        etb etbVar = this.l0;
        if (etbVar.getMeasuredWidth() <= 0 || etbVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.O1.Q != 0) {
            matrix.postRotate(-r2, etbVar.getMeasuredWidth() / 2.0f, etbVar.getMeasuredHeight() / 2.0f);
            if ((this.O1.Q / 90) % 2 == 1) {
                matrix.postScale(etbVar.getMeasuredWidth() / etbVar.getMeasuredHeight(), etbVar.getMeasuredHeight() / etbVar.getMeasuredWidth(), etbVar.getMeasuredWidth() / 2.0f, etbVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / etbVar.getMeasuredWidth()) * this.O1.k0, (1.0f / etbVar.getMeasuredHeight()) * this.O1.l0);
        matrix.postConcat(this.O1.n0);
        matrix.postScale(etbVar.getMeasuredWidth() / this.O1.i0, etbVar.getMeasuredHeight() / this.O1.j0);
        this.H1.setTransform(matrix);
        this.H1.invalidate();
    }

    public final void h0(zy zyVar, boolean z) {
        if (this.E2) {
            return;
        }
        ysb ysbVar = new ysb(zyVar.b(), this.c, null, this.b, new xsb(this, (byte) 0));
        ysbVar.R1 = A();
        ysbVar.setOnDismissListener(new oy1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        ysbVar.show();
    }

    public final void i() {
        el8 el8Var;
        if (this.N) {
            etb etbVar = this.l0;
            float left = etbVar.getLeft();
            float top = etbVar.getTop();
            float measuredWidth = etbVar.getMeasuredWidth();
            float measuredHeight = etbVar.getMeasuredHeight();
            RectF rectF = this.h0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            jtb jtbVar = this.r;
            rectF.offset(jtbVar.getX(), jtbVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            cm.Y1(f, rectF2, rectF, rectF3);
            etbVar.setAlpha(this.M);
            etbVar.setTranslationX((rectF3.left - etbVar.getLeft()) - jtbVar.getX());
            etbVar.setTranslationY((rectF3.top - etbVar.getTop()) - jtbVar.getY());
            mtb mtbVar = this.J;
            if (mtbVar != null && (el8Var = mtbVar.f) != null) {
                el8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            etbVar.setScaleX(rectF3.width() / etbVar.getMeasuredWidth());
            etbVar.setScaleY(rectF3.height() / etbVar.getMeasuredHeight());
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
            m1d m1dVar = this.N0;
            if (z2) {
                m1dVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(i83.h).withEndAction(new bsb(this, z, (byte) 2)).start();
                return;
            }
            m1dVar.clearAnimation();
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
        aqb aqbVar;
        ImageReceiver photoImage;
        float f;
        if (this.z1 == null || (aqbVar = this.O1) == null) {
            return;
        }
        aqbVar.f();
        this.O1.j |= this.z1.l0();
        aqb aqbVar2 = this.O1;
        ArrayList arrayList = aqbVar2.T0;
        if (arrayList == null) {
            aqbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        vsb vsbVar = this.z1;
        aqb aqbVar3 = this.O1;
        vsbVar.k0(aqbVar3.T0, false, false, false, false, aqbVar3);
        aqb aqbVar4 = this.O1;
        if (!aqbVar4.K) {
            aqbVar4.S0 = Utilities.k(this.z1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.z1.getMasks();
        this.O1.U0 = masks != null ? new ArrayList(masks) : null;
        aqb aqbVar5 = this.O1;
        boolean z = aqbVar5.K;
        boolean D = aqbVar5.D();
        this.O1.T0 = new ArrayList();
        vsb vsbVar2 = this.z1;
        aqb aqbVar6 = this.O1;
        Bitmap k0 = vsbVar2.k0(aqbVar6.T0, true, false, false, !z, aqbVar6);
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
        aqb aqbVar7 = this.O1;
        aqbVar7.P0 = null;
        aqbVar7.R0 = null;
        aqbVar7.Q0 = null;
        int i = this.c;
        kj4.H(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        aqb aqbVar8 = this.O1;
        aqbVar7.P0 = kj4.L(py5.W(k0, compressFormat, aqbVar8.i0, aqbVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        aqb aqbVar9 = this.O1;
        if (aqbVar9.u) {
            File file4 = aqbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                aqbVar9 = this.O1;
                aqbVar9.Y0 = null;
            }
            long j = aqbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = aqbVar9.x0;
                if (drawable == null) {
                    drawable = f29.d(null, i, j, this.g2);
                }
                if (drawable != null) {
                    this.O1.Y0 = aqb.w(i, "webp");
                    aqb aqbVar10 = this.O1;
                    Bitmap createBitmap = Bitmap.createBitmap(aqbVar10.i0, aqbVar10.j0, Bitmap.Config.ARGB_8888);
                    aqb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.Y0));
                        } catch (Exception e2) {
                            pj4.g(e2, true);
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
        aqb aqbVar11 = this.O1;
        if (aqbVar11.u) {
            File file5 = aqbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    pj4.g(e3, true);
                }
                aqbVar11 = this.O1;
                aqbVar11.X0 = null;
            }
            if (aqbVar11.u && aqbVar11.K) {
                int i2 = aqbVar11.k0;
                int i3 = aqbVar11.l0;
                dg7 j0 = this.z1.j0();
                if (j0 != null) {
                    xf7 xf7Var = j0.w0;
                    if (xf7Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((xf7Var.getChildAt(0) instanceof bf2) && (photoImage = ((bf2) xf7Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                    RectF rectF = cm.P;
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
                                        this.O1.X0 = aqb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.X0));
                                    } catch (Exception e4) {
                                        pj4.g(e4, true);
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
            vsb vsbVar3 = this.z1;
            ArrayList arrayList2 = new ArrayList();
            aqb aqbVar12 = this.O1;
            int i8 = aqbVar12.i0;
            Bitmap k02 = vsbVar3.k0(arrayList2, false, true, false, false, aqbVar12);
            aqb aqbVar13 = this.O1;
            kj4.H(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            aqb aqbVar14 = this.O1;
            aqbVar13.R0 = kj4.L(py5.W(k02, compressFormat2, aqbVar14.i0, aqbVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.z1.s0.getPainting().E) {
            Bitmap blurBitmap = this.z1.getBlurBitmap();
            aqb aqbVar15 = this.O1;
            kj4.H(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            aqb aqbVar16 = this.O1;
            aqbVar15.Q0 = kj4.L(py5.W(blurBitmap, compressFormat3, aqbVar16.i0, aqbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        fpd fpdVar = this.Z0;
        if (fpdVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                cm.r(runnable);
            }
            zrb zrbVar = new zrb(this, (byte) 29);
            this.i2 = zrbVar;
            cm.g3(zrbVar, 2000L);
            return;
        }
        if (fpdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            fpdVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                fpdVar.setVisibility(0);
            }
            this.j2.playTogether(ObjectAnimator.ofFloat(fpdVar, (Property<fpd, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.j2.addListener(new tsa((byte) 4, this, z));
            this.j2.start();
            if (z) {
                lsb lsbVar = new lsb(this, (byte) 0);
                this.i2 = lsbVar;
                cm.g3(lsbVar, 2000L);
            }
        }
    }

    public final void k() {
        aqb aqbVar;
        if (this.z1 == null || (aqbVar = this.O1) == null || !aqbVar.u) {
            return;
        }
        File file = aqbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                pj4.g(e, true);
            }
            aqbVar = this.O1;
            aqbVar.W0 = null;
        }
        aqbVar.W0 = aqb.w(this.c, "webp");
        vsb vsbVar = this.z1;
        aqb aqbVar2 = this.O1;
        Bitmap k0 = vsbVar.k0(aqbVar2.T0, false, false, true, this.S1 != 1, aqbVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
            try {
                this.O1.W0.delete();
            } catch (Exception e3) {
                pj4.g(e3, true);
            }
            this.O1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        urb urbVar = this.u0;
        if (urbVar != null) {
            urbVar.dismiss();
            this.u0 = null;
        }
        urb urbVar2 = new urb(this.b, 86400, this.a);
        urbVar2.K0();
        urbVar2.M0(this.C0);
        TLRPC.InputPeer inputPeer = this.B0;
        if (inputPeer == null) {
            inputPeer = this.R != 0 ? ep7.s1(this.c).j1(this.R) : new TLRPC.TL_inputPeerSelf();
        }
        urbVar2.L0(inputPeer);
        urbVar2.y1 = this.Q;
        urbVar2.N1 = new asb(this, (byte) 19);
        urbVar2.y0(false);
        urbVar2.I0(1);
        urbVar2.G0(false);
        urbVar2.P1 = new asb(this, (byte) 20);
        urbVar2.M1 = new fsb(this, (byte) 12);
        this.u0 = urbVar2;
        urbVar2.show();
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
        ctb ctbVar;
        float f2;
        int i2;
        dtb dtbVar;
        int i3;
        float f3;
        aqb aqbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        co8 co8Var;
        ao8 ao8Var;
        ImageView imageView2;
        int i6;
        aqb aqbVar2;
        vsb vsbVar;
        vsb vsbVar2;
        int i7 = this.k0;
        if (i7 == i && !z) {
            return;
        }
        htb htbVar = this.g1;
        if (i != -1 && htbVar != null && htbVar.R1) {
            return;
        }
        this.k0 = i;
        AnimatorSet animatorSet = this.v2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.v2 = null;
        }
        t3b t3bVar = this.t0;
        fbc fbcVar = this.d1;
        vv3 vv3Var = this.i1;
        fs4 fs4Var = this.r0;
        ea1 ea1Var = this.n1;
        ei9 ei9Var = this.k1;
        if (i7 != i) {
            if (i == -1) {
                fs4Var.setVisibility(0);
                htbVar.setVisibility(0);
                vsb vsbVar3 = this.z1;
                if (vsbVar3 != null) {
                    vsbVar3.w0(null);
                }
                vv3Var.setVisibility(0);
                aqb aqbVar3 = this.O1;
                if (aqbVar3 == null || !aqbVar3.u) {
                    ImageView imageView3 = this.m1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                t3bVar.setVisibility(0);
                if (this.S1 == 1) {
                    ei9Var.setVisibility(0);
                    ea1Var.setVisibility(0);
                } else {
                    aqb aqbVar4 = this.O1;
                    if (aqbVar4 != null && !TextUtils.isEmpty(aqbVar4.y)) {
                        ei9Var.setVisibility(8);
                        ea1Var.setVisibility(0);
                    }
                }
                fbcVar.setVisibility(0);
            }
            if (i == 0 && (vsbVar2 = this.z1) != null) {
                vsbVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (vsbVar = this.z1) != null) {
                vsbVar.H0.setLayerType(2, null);
            }
            vsb vsbVar4 = this.z1;
            if (vsbVar4 != null) {
                vsbVar4.s1.b(i != 0);
            }
            htbVar.P.b(i != -1);
            w41.e();
            if (this.F1 != null && i7 == 1) {
                g(null);
            }
            io8 io8Var = this.G1;
            if (io8Var != null) {
                io8Var.setAllowTouch(false);
            }
            this.o1.f(true);
            ptb ptbVar = this.n;
            gtb gtbVar = this.b1;
            Activity activity = this.b;
            if (i == 3) {
                if (this.v1 == null) {
                    ctb ctbVar2 = new ctb(this, activity, gtbVar);
                    this.v1 = ctbVar2;
                    ptbVar.addView(ctbVar2.d);
                    ptbVar.addView(this.v1);
                }
                this.v1.setVisibility(0);
                aqb aqbVar5 = this.O1;
                if (aqbVar5 != null) {
                    this.v1.setEntry(aqbVar5);
                }
            } else if (i7 == 3) {
                gtbVar.a();
                ctb ctbVar3 = this.v1;
                if (ctbVar3 != null) {
                    ctbVar3.a.setCropEditorDrawing(ctbVar3);
                    ctbVar3.H = true;
                }
            }
            if (i == 4) {
                if (this.w1 == null) {
                    dtb dtbVar2 = new dtb(this, activity, gtbVar);
                    this.w1 = dtbVar2;
                    ptbVar.addView(dtbVar2.e);
                    ptbVar.addView(this.w1);
                }
                this.w1.setVisibility(0);
            } else if (i7 == 4) {
                gtbVar.a();
                dtb dtbVar3 = this.w1;
                if (dtbVar3 != null) {
                    dtbVar3.I = true;
                }
            }
        }
        this.f1.b((i == -1 || i == 2) && this.M > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        ko8 ko8Var = this.F1;
        boolean z4 = ko8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            ko8 ko8Var2 = this.F1;
            this.z2 = ko8Var2;
            FrameLayout toolsView = ko8Var2 != null ? ko8Var2.getToolsView() : null;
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
            if (i7 == 1 && ko8Var != null) {
                this.z2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(ko8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, cm.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.F1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.z2 = this.z1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(fs4Var, (Property<fs4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.z1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -cm.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property2, cm.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -cm.M(32.0f), f));
                } else if (i7 == 0 && this.z1 != null) {
                    this.z2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(fs4Var, (Property<fs4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.z1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -cm.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property4, cm.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -cm.M(32.0f)));
                }
                ctbVar = this.v1;
                if (ctbVar == null) {
                    r73 r73Var = ctbVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(r73Var, (Property<r73, Float>) property5, 0.0f, 1.0f));
                        r73 r73Var2 = this.v1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(r73Var2, (Property<r73, Float>) property6, cm.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property6, cm.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.v1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new gsb(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(r73Var, (Property<r73, Float>) property7, 1.0f, 0.0f));
                            r73 r73Var3 = this.v1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(r73Var3, (Property<r73, Float>) property8, f, cm.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property8, f, cm.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.v1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new gsb(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                dtbVar = this.w1;
                if (dtbVar != null) {
                    r73 r73Var4 = dtbVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(r73Var4, (Property<r73, Float>) property9, fArr));
                        r73 r73Var5 = this.w1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = cm.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(r73Var5, (Property<r73, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.w1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.w1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = cm.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.w1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new gsb(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(r73Var4, (Property<r73, Float>) property11, fArr6));
                        r73 r73Var6 = this.w1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = cm.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(r73Var6, (Property<r73, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.w1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.w1.r;
                        float M2 = cm.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.w1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new gsb(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(ei9Var, (Property<ei9, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(ea1Var, (Property<ea1, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((aqbVar = this.O1) == null || TextUtils.isEmpty(aqbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(vv3Var, (Property<vv3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.m1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (aqbVar2 = this.O1) != null && aqbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.j0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(t3bVar, (Property<t3b, Float>) property13, fArr12));
                        etb etbVar = this.l0;
                        if (i == i4) {
                            etbVar.setPivotY(etbVar.getMeasuredHeight() * 0.2f);
                            i5 = cm.M(164.0f);
                        } else if (i == 0) {
                            etbVar.setPivotY(etbVar.getMeasuredHeight() * 0.6f);
                            i5 = cm.M(40.0f);
                        } else if (i == 2) {
                            etbVar.setPivotY(f);
                            i5 = fbcVar.getContentHeight() + cm.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (etbVar.getHeight() - ((int) etbVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(etbVar, (Property<etb, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(etbVar, (Property<etb, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(etbVar, (Property<etb, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        co8Var = this.J1;
                        if (co8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(co8Var, (Property<co8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        ao8Var = this.I1;
                        if (ao8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(ao8Var, (Property<ao8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(htbVar, (Property<htb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        ylb ylbVar = this.p0;
                        arrayList.add(ObjectAnimator.ofFloat(ylbVar, (Property<ylb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(ylbVar, (Property<ylb, Float>) property14, (i != -1 || i == 2) ? f5 : cm.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.c1;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? cm.M(68.0f) : cm.M(64.0f) + (-(cm.M(12.0f) + htbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.n0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - cm.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(ea1Var, (Property<ea1, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(ei9Var, (Property<ei9, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(vv3Var, (Property<vv3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.m1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.v0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new usb(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (fbcVar != null) {
                            aqb aqbVar6 = this.O1;
                            boolean z5 = (aqbVar6 == null || !aqbVar6.v() || !this.O1.t() || i == 2) ? true : i6;
                            if (fbcVar.n0 != z5 || !z2) {
                                fbcVar.n0 = z5;
                                if (!z2) {
                                    fbcVar.m0.f(z5, true);
                                }
                                fbcVar.invalidate();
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
                        this.v2.setInterpolator(i83.h);
                        this.v2.addListener(new iy0(this, i7, i, (byte) 3));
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
                arrayList.add(ObjectAnimator.ofFloat(ei9Var, (Property<ei9, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(ea1Var, (Property<ea1, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((aqbVar = this.O1) == null || TextUtils.isEmpty(aqbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(vv3Var, (Property<vv3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.m1;
                if (imageView != null) {
                }
                byte b2 = this.j0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(t3bVar, (Property<t3b, Float>) property13, fArr122));
                etb etbVar2 = this.l0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(etbVar2, (Property<etb, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(etbVar2, (Property<etb, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                co8Var = this.J1;
                if (co8Var != null) {
                }
                ao8Var = this.I1;
                if (ao8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(htbVar, (Property<htb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                ylb ylbVar2 = this.p0;
                arrayList.add(ObjectAnimator.ofFloat(ylbVar2, (Property<ylb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(ylbVar2, (Property<ylb, Float>) property142, (i != -1 || i == 2) ? f5 : cm.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.c1;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? cm.M(68.0f) : cm.M(64.0f) + (-(cm.M(12.0f) + htbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.n0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - cm.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(ea1Var, (Property<ea1, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(ei9Var, (Property<ei9, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(vv3Var, (Property<vv3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.m1;
                if (imageView2 != null) {
                }
                if (this.v0.c()) {
                }
                if (fbcVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        ctbVar = this.v1;
        if (ctbVar == null) {
        }
        dtbVar = this.w1;
        if (dtbVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(ei9Var, (Property<ei9, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(ea1Var, (Property<ea1, Float>) property132, ((i != -1 || i == 2) && (this.S1 == i3 || !((aqbVar = this.O1) == null || TextUtils.isEmpty(aqbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(vv3Var, (Property<vv3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.m1;
        if (imageView != null) {
        }
        byte b22 = this.j0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(t3bVar, (Property<t3b, Float>) property132, fArr1222));
        etb etbVar22 = this.l0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(etbVar22, (Property<etb, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(etbVar22, (Property<etb, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        co8Var = this.J1;
        if (co8Var != null) {
        }
        ao8Var = this.I1;
        if (ao8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(htbVar, (Property<htb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        ylb ylbVar22 = this.p0;
        arrayList.add(ObjectAnimator.ofFloat(ylbVar22, (Property<ylb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(ylbVar22, (Property<ylb, Float>) property1422, (i != -1 || i == 2) ? f5 : cm.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.c1;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? cm.M(68.0f) : cm.M(64.0f) + (-(cm.M(12.0f) + htbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.n0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - cm.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(ea1Var, (Property<ea1, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(ei9Var, (Property<ei9, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(vv3Var, (Property<vv3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.m1;
        if (imageView2 != null) {
        }
        if (this.v0.c()) {
        }
        if (fbcVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.O != 0.0f || this.M < 1.0f || this.G2;
        if (z == this.F2) {
            return;
        }
        ae6 ae6Var = this.H;
        if (ae6Var != null) {
            ae6Var.b(!z);
        }
        this.F2 = z;
    }

    public final void m0(boolean z) {
        wsb wsbVar;
        byte b = this.j0;
        to2 to2Var = this.M0;
        boolean z2 = false;
        i0(b == 0 && this.S1 == 1 && !to2Var.e && !H(), z);
        ftb ftbVar = this.E0;
        boolean i = ftbVar.i();
        uo2 uo2Var = this.K0;
        uo2Var.setSelected(i);
        c0(this.r0, to2Var == null || !to2Var.e, z);
        c0(this.I0, (this.e2 || this.S1 == -1 || this.j0 != 0 || this.c2 == null || to2Var.e || H()) ? false : true, z);
        c0(this.J0, (this.e2 || this.S1 == -1 || this.j0 != 0 || (wsbVar = this.F0) == null || !wsbVar.a || to2Var.e || ftbVar.i()) ? false : true, z);
        c0(uo2Var, (this.e2 || this.S1 == -1 || this.j0 != 0 || to2Var.e) ? false : true, z);
        c0(this.L0, to2Var.e, z);
        this.S0.e(z, ftbVar.i() ? ftbVar.getFilledProgress() : 0.0f);
        boolean z3 = to2Var.e;
        pr5 pr5Var = this.r1;
        if (z3) {
            pr5Var.x();
        } else {
            pr5Var.f(true);
        }
        f(this.e2, z);
        cm.S3(this.W0, this.S1 == -1 && this.j0 == 0, true);
        if (this.S1 == -1 && this.j0 == 0) {
            z2 = true;
        }
        cm.S3(this.V0, z2, true);
    }

    public final void n() {
        if (this.x2 < 0) {
            this.x2 = ep7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add(CallAudioDevice.NAME_AUTO);
            this.y2.add("on");
            float f = ep7.e1().getFloat("frontflash_warmth", 0.9f);
            hs4 hs4Var = this.s;
            hs4Var.o = f;
            hs4Var.n = hs4.f(f);
            hs4Var.g();
            hs4Var.p = ep7.e1().getFloat("frontflash_intensity", 1.0f);
            hs4Var.i();
        }
    }

    public final void n0() {
        hcc hccVar = this.L0;
        hccVar.setTranslationX(-0.0f);
        float alpha = (hccVar.getAlpha() * cm.M(46.0f)) + 0.0f;
        icc iccVar = this.J0;
        iccVar.setTranslationX(-alpha);
        float alpha2 = (iccVar.getAlpha() * cm.M(46.0f)) + alpha;
        uo2 uo2Var = this.K0;
        uo2Var.setTranslationX(-alpha2);
        float alpha3 = (uo2Var.getAlpha() * cm.M(46.0f)) + alpha2;
        hcc hccVar2 = this.I0;
        hccVar2.setTranslationX(-alpha3);
        float alpha4 = (hccVar2.getAlpha() * cm.M(46.0f)) + alpha3;
        fs4 fs4Var = this.r0;
        fs4Var.setTranslationX(0.0f);
        gx gxVar = this.M0.a;
        gxVar.setPadding((int) ((fs4Var.getAlpha() * cm.M(46.0f)) + 0.0f + cm.M(8.0f)), 0, (int) (alpha4 + cm.M(8.0f)), 0);
        gxVar.invalidate();
    }

    public final void o() {
        wsb wsbVar = this.F0;
        if (wsbVar == null || wsbVar.getTextureView() == null) {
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
                f += cm.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.g2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        bi9 bi9Var = this.l1;
        if (bi9Var != null) {
            int[] iArr = bi9Var.e;
            aqb aqbVar = this.O1;
            int i = 0;
            if (!z) {
                int i2 = (aqbVar == null || !aqbVar.y0) ? 0 : iArr[0] - 1;
                bi9Var.J(i2, false, true);
                this.l1.L(i2);
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (aqbVar != null && aqbVar.y0) {
                i = iArr[0];
            }
            bi9Var.L(i);
            bi9 bi9Var2 = this.l1;
            if (bi9Var2 != null) {
                bi9Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            urb urbVar = this.u0;
            if (urbVar != null) {
                urbVar.dismiss();
                this.u0 = null;
            }
            aqb aqbVar = this.O1;
            long j = 0;
            byte b = 0;
            if (aqbVar != null && !aqbVar.h) {
                if ((this.w && aqbVar.g) || aqbVar.b != 0) {
                    aqbVar.j = false;
                }
                aqbVar.i(false);
            }
            this.O1 = null;
            vvc vvcVar = this.V;
            gtb gtbVar = this.b1;
            if (vvcVar == null || gtbVar == null) {
                if (gtbVar != null && !z) {
                    gtbVar.set(null);
                }
                e(0.0f, z, new zrb(this, (byte) 7));
                boolean z2 = this.N;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.f1.b(false, true);
                }
                t25.a().c(this.D2);
                int i = this.c;
                v18.f(i).n(this, v18.D5);
                v18.f(i).n(this, v18.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            b0d b0dVar = gtbVar.H;
            if (b0dVar != null) {
                b0dVar.f0();
                gtbVar.H.l0();
                gtbVar.H = null;
            }
            b0d b0dVar2 = gtbVar.y;
            if (b0dVar2 != null) {
                j = b0dVar2.S();
                gtbVar.y.f0();
                gtbVar.y.l0();
                gtbVar.y = null;
            }
            b0d b0dVar3 = gtbVar.e;
            if (b0dVar3 != null) {
                j = b0dVar3.S();
                gtbVar.e.f0();
                gtbVar.e.l0();
                gtbVar.e = null;
            }
            vvcVar.a(Long.valueOf(j), new bsb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        zrb zrbVar = new zrb(this, (byte) 3);
        vsb vsbVar = this.z1;
        aqb aqbVar = this.O1;
        if (vsbVar == null || aqbVar == null) {
            zrbVar.run();
            return;
        }
        aqbVar.f();
        boolean l0 = vsbVar.l0();
        boolean z = vsbVar.s0.getPainting().E;
        Utilities.g.b(new xma(this, vsbVar, aqbVar.i0, aqbVar.j0, aqbVar, z, l0, zrbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.F0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.F0 = new wsb(this, activity, ep7.e1().getBoolean("stories_camera", false));
        tl9 tl9Var = this.S0;
        if (tl9Var != null) {
            tl9Var.k0 = 0.0f;
            tl9Var.l0.e(true, 0.0f);
        }
        this.F0.recordHevc = !this.E0.i();
        this.F0.setThumbDrawable(z());
        this.F0.initTexture();
        this.F0.setDelegate(new fsb(this, b));
        c0(this.J0, this.F0.a && this.j0 == 0, true);
        this.K0.setTranslationX(this.F0.a ? 0.0f : cm.M(46.0f));
        this.E0.setCameraView(this.F0);
        if (ep7.e1().getInt("storyhint2", 0) < 1) {
            this.a1.x();
            ep7.e1().edit().putInt("storyhint2", ep7.e1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!ox3.g0(this.F0.getContext()) || !ep7.e1().getBoolean("dualcam", ox3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && ep7.e1().getInt("storydualhint", 0) < 2) {
            this.p1.x();
        }
        le1 le1Var = this.G0;
        if (le1Var == null) {
            le1Var = new le1(activity, new asb(this, (byte) 4));
            this.G0 = le1Var;
        }
        le1Var.a(this.F0);
        taa taaVar = this.H0;
        if (taaVar != null) {
            ftb ftbVar = this.E0;
            Object blurRenderNode = ftbVar.getBlurRenderNode();
            taaVar.J = ftbVar;
            taaVar.K = blurRenderNode;
            taaVar.invalidate();
        }
    }

    public final boolean q0() {
        wsb wsbVar;
        if ((!this.T1 && !this.U1) || (wsbVar = this.F0) == null || !wsbVar.isFrontface()) {
            return false;
        }
        int i = this.x2;
        return i == 2 || (i == 1 && this.g2);
    }

    public final void r() {
        aqb aqbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 != null || (aqbVar = this.O1) == null) {
            return;
        }
        boolean z = aqbVar.K;
        byte b = 1;
        gtb gtbVar = this.b1;
        byte b2 = 0;
        if (z) {
            bitmap = null;
        } else {
            if (aqbVar.Z0 == null) {
                q = gtbVar.getPhotoBitmap();
            } else {
                fsb fsbVar = new fsb(this, (byte) 4);
                Point point = cm.q;
                q = aqb.q(fsbVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.O1.K) {
            xxc textureView = gtbVar.getTextureView();
            int orientation = gtbVar.getOrientation();
            aqb aqbVar2 = this.O1;
            ko8 ko8Var = new ko8(this.b, textureView, bitmap, null, orientation, aqbVar2 != null ? aqbVar2.a1 : null, null, 0, false, false, this.v0, this.a);
            this.F1 = ko8Var;
            this.r.addView(ko8Var);
            io8 io8Var = this.G1;
            if (io8Var != null) {
                io8Var.setFilterView(this.F1);
            }
            TextureView myTextureView = this.F1.getMyTextureView();
            this.H1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            gtbVar.o(this.H1, this.F1);
            TextureView textureView2 = this.H1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.H1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            ao8 blurControl = this.F1.getBlurControl();
            this.I1 = blurControl;
            etb etbVar = this.l0;
            if (blurControl != null) {
                etbVar.addView(blurControl);
            }
            co8 curveControl = this.F1.getCurveControl();
            this.J1 = curveControl;
            if (curveControl != null) {
                etbVar.addView(curveControl);
            }
            V();
            this.F1.getDoneTextView().setOnClickListener(new isb(this, b2));
            this.F1.getCancelTextView().setOnClickListener(new isb(this, b));
            this.F1.getToolsView().setVisibility(8);
            this.F1.getToolsView().setAlpha(0.0f);
            this.F1.getToolsView().setTranslationY(cm.M(186.0f));
            this.F1.m0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        l25 l25Var = this.Q0;
        ftb ftbVar = this.E0;
        if (l25Var != null) {
            boolean z2 = ftbVar != null && ftbVar.i();
            l25 l25Var2 = this.Q0;
            if (z2 == l25Var2.T) {
                return;
            } else {
                l25Var = l25Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (l25Var != null) {
            v();
        }
        l25 l25Var3 = new l25(this, this.c, this.b, this.a, this.q2, z, !z, ftbVar != null && ftbVar.i());
        this.Q0 = l25Var3;
        l25Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(ftbVar.i());
        this.Q0.setMaxCount(Math.min(10, po2.b() - ftbVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new zrb(this, (byte) 16));
        byte b = 2;
        this.Q0.setOnSelectListener(new es2(this, z, b));
        this.Q0.setOnSelectMultipleListener(new nt6(this, b));
        tg6 tg6Var = this.p2;
        if (tg6Var != null) {
            z42 z42Var = this.Q0.e;
            z42Var.B = tg6Var;
            z42Var.k0();
        }
        this.n.addView(this.Q0, zdf.e(-1, -1, v18.D1));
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
        aqb aqbVar;
        gtb gtbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        nq9 renderView;
        etb etbVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.z1 != null) {
            return;
        }
        gtb gtbVar2 = this.b1;
        Pair<Integer, Integer> paintSize = gtbVar2.getPaintSize();
        aqb aqbVar2 = this.O1;
        Bitmap decodeFile = (aqbVar2 == null || !(aqbVar2.c || aqbVar2.g || this.L1 != null) || (file2 = aqbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        aqb aqbVar3 = this.O1;
        boolean z6 = false;
        if (aqbVar3 == null || (!(aqbVar3.c || aqbVar3.g || this.L1 != null) || (file = aqbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                etb etbVar2 = this.l0;
                int measuredWidth = etbVar2.getMeasuredWidth();
                int measuredHeight = etbVar2.getMeasuredHeight();
                aqbVar = this.O1;
                if (aqbVar != null || aqbVar.M) {
                    gtbVar = gtbVar2;
                    z2 = false;
                } else {
                    gtbVar = gtbVar2;
                    z2 = true;
                }
                File file3 = aqbVar != null ? null : aqbVar.L;
                if (aqbVar == null && aqbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (aqbVar != null || aqbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = gtbVar.getOrientation();
                aqb aqbVar4 = this.O1;
                ArrayList arrayList = aqbVar4 != null ? aqbVar4.T0 : null;
                h07 h07Var = new h07();
                f20 f20Var = this.w0;
                gtb gtbVar3 = this.b1;
                Activity activity = this.b;
                boolean z7 = z4;
                vsb vsbVar = new vsb(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, aqbVar4, measuredWidth, measuredHeight, h07Var, this.v0, this.a, f20Var, gtbVar3);
                this.z1 = vsbVar;
                aqb aqbVar5 = this.O1;
                vsbVar.setHasAudio(aqbVar5 == null && aqbVar5.y != null);
                this.z1.setBlurManager(this.v0);
                this.r.addView(this.z1);
                renderView = this.z1.getRenderView();
                this.A1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    etbVar = etbVar2;
                    etbVar.addView(this.A1);
                } else {
                    etbVar = etbVar2;
                }
                renderInputView = this.z1.getRenderInputView();
                this.B1 = renderInputView;
                if (renderInputView != null) {
                    etbVar.addView(renderInputView);
                }
                textDimView = this.z1.getTextDimView();
                this.C1 = textDimView;
                if (textDimView != null) {
                    etbVar.addView(textDimView);
                }
                entitiesView = this.z1.getEntitiesView();
                this.D1 = entitiesView;
                if (entitiesView != null) {
                    etbVar.addView(entitiesView);
                }
                selectionEntitiesView = this.z1.getSelectionEntitiesView();
                this.E1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    etbVar.addView(selectionEntitiesView);
                }
                V();
                this.z1.setOnDoneButtonClickedListener(new zrb(this, (byte) 13));
                this.z1.setOnCancelButtonClickedListener(new zrb(this, (byte) 14));
                vsb vsbVar2 = this.z1;
                vsbVar2.v0.setVisibility(0);
                vsbVar2.s0.setVisibility(0);
                vsbVar2.t0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        etb etbVar22 = this.l0;
        int measuredWidth2 = etbVar22.getMeasuredWidth();
        int measuredHeight2 = etbVar22.getMeasuredHeight();
        aqbVar = this.O1;
        if (aqbVar != null) {
        }
        gtbVar = gtbVar2;
        z2 = false;
        if (aqbVar != null) {
        }
        if (aqbVar == null) {
        }
        z3 = false;
        if (aqbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = gtbVar.getOrientation();
        aqb aqbVar42 = this.O1;
        ArrayList arrayList2 = aqbVar42 != null ? aqbVar42.T0 : null;
        h07 h07Var2 = new h07();
        f20 f20Var2 = this.w0;
        gtb gtbVar32 = this.b1;
        Activity activity2 = this.b;
        boolean z72 = z4;
        vsb vsbVar3 = new vsb(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, aqbVar42, measuredWidth2, measuredHeight2, h07Var2, this.v0, this.a, f20Var2, gtbVar32);
        this.z1 = vsbVar3;
        aqb aqbVar52 = this.O1;
        vsbVar3.setHasAudio(aqbVar52 == null && aqbVar52.y != null);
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
        this.z1.setOnDoneButtonClickedListener(new zrb(this, (byte) 13));
        this.z1.setOnCancelButtonClickedListener(new zrb(this, (byte) 14));
        vsb vsbVar22 = this.z1;
        vsbVar22.v0.setVisibility(0);
        vsbVar22.s0.setVisibility(0);
        vsbVar22.t0.setVisibility(0);
    }

    public final void u(boolean z) {
        le1 le1Var = this.G0;
        if (le1Var != null) {
            le1Var.f = null;
            Utilities.e.a((me9) le1Var.h);
            this.G0 = null;
            ftb ftbVar = this.E0;
            if (ftbVar != null) {
                ftbVar.c.b(null);
            }
        }
        taa taaVar = this.H0;
        if (taaVar != null) {
            taaVar.J = null;
            taaVar.K = null;
            taaVar.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new zrb(this, (byte) 9));
                return;
            }
            b0(new zrb(this, (byte) 10));
            this.F0.destroy(true, null);
            cm.E2(this.F0);
            ftb ftbVar2 = this.E0;
            if (ftbVar2 != null) {
                ftbVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        l25 l25Var = this.Q0;
        if (l25Var == null) {
            return;
        }
        this.n.removeView(l25Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        j7b j7bVar = this.s2;
        if (j7bVar != null) {
            j7bVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        ko8 ko8Var = this.F1;
        if (ko8Var == null) {
            return;
        }
        ko8Var.b();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        etb etbVar = this.l0;
        if (textureView != null) {
            etbVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        ao8 ao8Var = this.I1;
        if (ao8Var != null) {
            etbVar.removeView(ao8Var);
            this.I1 = null;
        }
        co8 co8Var = this.J1;
        if (co8Var != null) {
            etbVar.removeView(co8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        vsb vsbVar = this.z1;
        if (vsbVar != null) {
            vsbVar.v0.removeAllViews();
            vsb vsbVar2 = this.z1;
            ke1 ke1Var = vsbVar2.O1;
            if (ke1Var != null) {
                ke1Var.b.f();
                le1 le1Var = ke1Var.c;
                if (le1Var != null) {
                    le1Var.e();
                    ke1Var.c = null;
                }
            }
            vsbVar2.s0.h();
            vsbVar2.v0.setVisibility(8);
            vsbVar2.u0.setVisibility(8);
            vsbVar2.i0.postRunnable(new us6((byte) 12));
            xb8 xb8Var = vsbVar2.S1;
            if (xb8Var != null) {
                xb8Var.dismiss();
            }
            jq2 jq2Var = vsbVar2.x1;
            if (jq2Var != null) {
                jq2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            nq9 nq9Var = this.A1;
            etb etbVar = this.l0;
            if (nq9Var != null) {
                etbVar.removeView(nq9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                etbVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                etbVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                etbVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                etbVar.removeView(view4);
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
