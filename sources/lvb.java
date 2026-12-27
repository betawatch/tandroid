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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class lvb implements a38 {
    public static lvb K2;
    public String A0;
    public zr9 A1;
    public boolean A2;
    public TLRPC.InputPeer B0;
    public View B1;
    public utb B2;
    public ntb C0;
    public View C1;
    public f53 C2;
    public jp2 D0;
    public View D1;
    public final gub D2;
    public final avb E0;
    public View E1;
    public boolean E2;
    public rub F0;
    public sp8 F1;
    public boolean F2;
    public ff1 G0;
    public final qp8 G1;
    public boolean G2;
    public final bf6 H;
    public final zba H0;
    public TextureView H1;
    public wub H2;
    public ValueAnimator I;
    public final qxd I0;
    public ip8 I1;
    public float I2;
    public hvb J;
    public final rxd J0;
    public kp8 J1;
    public ValueAnimator J2;
    public float K;
    public final op2 K0;
    public File K1;
    public final RectF L;
    public final qxd L0;
    public ArrayList L1;
    public float M;
    public final np2 M0;
    public ArrayList M1;
    public boolean N;
    public final cne N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public urb O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public k35 Q0;
    public long Q1;
    public long R;
    public mx3 R0;
    public boolean R1;
    public boolean S;
    public final hn9 S0;
    public int S1;
    public final pp T;
    public final z71 T0;
    public boolean T1;
    public Runnable U;
    public final iub U0;
    public boolean U1;
    public nhe V;
    public final et4 V0;
    public boolean V1;
    public int W;
    public final et4 W0;
    public boolean W1;
    public int X;
    public final js5 X0;
    public float X1;
    public int Y;
    public final js5 Y0;
    public int Y1;
    public boolean Z;
    public final abf Z0;
    public boolean Z1;
    public final ua3 a;
    public boolean a0;
    public final ns5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final bvb b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final owd d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final tme e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final j39 f1;
    public boolean f2;
    public final RectF g0;
    public final cvb g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final hub h1;
    public boolean h2;
    private final Path i0;
    public final ww3 i1;
    public Runnable i2;
    public byte j0;
    public qj9 j1;
    public AnimatorSet j2;
    public int k0;
    public final tj9 k1;
    public lpb k2;
    public final zub l0;
    public qj9 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final kvb n;
    public final LinearLayout n0;
    public final ya1 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final ns5 o1;
    public boolean o2;
    public final asb p0;
    public final ns5 p1;
    public wh6 p2;
    public final FrameLayout q0;
    public final ns5 q1;
    public j17 q2;
    public final evb r;
    public final et4 r0;
    public final ns5 r1;
    public ValueAnimator r2;
    public final gt4 s;
    public final nka s0;
    public final k39 s1;
    public z8b s2;
    public final i5b t0;
    public final u9e t1;
    public Boolean t2;
    public ptb u0;
    public ve1 u1;
    public wtb u2;
    public final po0 v0;
    public xub v1;
    public AnimatorSet v2;
    public boolean w;
    public final e30 w0;
    public yub w1;
    public boolean w2;
    public long x;
    public final u79 x0;
    public final owd x1;
    public int x2;
    public dvb y;
    public boolean y0;
    public final z71 y1;
    public ArrayList y2;
    public long z0;
    public qub z1;
    public ivb z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [gub] */
    public lvb(Activity activity, int i) {
        ua3 ua3Var = new ua3();
        this.a = ua3Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new pp((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new ntb();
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
        lub lubVar = new lub(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new r35() { // from class: gub
            @Override // r35
            public final void a(o35 o35Var, int[] iArr) {
                hn9 hn9Var = lvb.this.S0;
                if (hn9Var != null) {
                    hn9Var.h();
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
        kvb kvbVar = new kvb(this, activity);
        this.n = kvbVar;
        byte b = 7;
        aub aubVar = new aub(this, b);
        WeakHashMap weakHashMap = sne.a;
        kne.i(kvbVar, aubVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        gt4 gt4Var = new gt4(activity, windowManager, this.n, layoutParams);
        this.s = gt4Var;
        gt4Var.a(new uub(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        kvb kvbVar2 = this.n;
        evb evbVar = new evb(this, activity);
        this.r = evbVar;
        kvbVar2.addView(evbVar);
        evb evbVar2 = this.r;
        zub zubVar = new zub(this, activity);
        this.l0 = zubVar;
        evbVar2.addView(zubVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new po0(this.l0);
        this.w0 = new e30();
        evb evbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        evbVar3.addView(frameLayout);
        evb evbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        evbVar4.addView(frameLayout2);
        evb evbVar5 = this.r;
        asb asbVar = new asb((byte) 1, activity, this);
        this.p0 = asbVar;
        evbVar5.addView(asbVar);
        byte b2 = 8;
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        evb evbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        evbVar6.addView(frameLayout3);
        q51.a(this.n, new d10((byte) 15));
        avb avbVar = new avb(this, activity, this.v0, this.r, ua3Var);
        this.E0 = avbVar;
        kvb kvbVar3 = this.n;
        Objects.requireNonNull(kvbVar3);
        avbVar.setCancelGestures(new tcb((Object) kvbVar3, (byte) 29));
        this.E0.setResetState(new utb(this, (byte) 21));
        this.l0.addView(this.E0, tzg.e(-1, -1, e38.D1));
        this.E0.setOnClickListener(new cub(this, (byte) 13));
        zub zubVar2 = this.l0;
        boolean z = this.N;
        zubVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        zub zubVar3 = this.l0;
        float M = an.M(12.0f);
        sk skVar = joe.a;
        zubVar3.setOutlineProvider(new hoe(0, M));
        this.l0.setClipToOutline(true);
        utb utbVar = new utb(this, (byte) 22);
        qp8 qp8Var = new qp8(activity);
        qp8Var.a = new TextPaint(1);
        qp8Var.b = new TextPaint(1);
        d93 d93Var = d93.h;
        qp8Var.s = new go(qp8Var, 0L, 350L, d93Var);
        qp8Var.M = new s28(qp8Var, (byte) 28);
        qp8Var.y = utbVar;
        this.G1 = qp8Var;
        bvb bvbVar = new bvb(this, activity, this.v0, this.w0);
        this.b1 = bvbVar;
        bvbVar.setCollageView(this.E0);
        bvb bvbVar2 = this.b1;
        bvbVar2.w = new utb(this, (byte) 23);
        bvbVar2.setOnTapListener(new utb(this, (byte) 24));
        this.b1.setVisibility(8);
        bvb bvbVar3 = this.b1;
        bvbVar3.R = new utb(this, (byte) 25);
        this.l0.addView(bvbVar3, tzg.e(-1, -1, e38.D1));
        this.l0.addView(this.G1, tzg.e(-1, -1, e38.D1));
        kvb kvbVar4 = this.n;
        byte b3 = 13;
        cvb cvbVar = new cvb(this, activity, kvbVar4, kvbVar4, this.r, ua3Var, this.v0);
        this.g1 = cvbVar;
        cvbVar.setAccount(i);
        this.g1.setUiBlurBitmap(new oga((byte) 26));
        q51.a(this.p0, new i00(this, (byte) 24));
        this.g1.setOnHeightUpdate(new vtb(this, (byte) 14));
        this.g1.setOnPeriodUpdate(new vtb(this, (byte) 5));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new vtb(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new vtb(this, b));
        u79 u79Var = new u79(b3, activity, this);
        this.x0 = u79Var;
        this.r.addView(u79Var);
        owd owdVar = new owd(activity, this.r, this.l0, ua3Var, this.v0);
        this.d1 = owdVar;
        owdVar.setOnTimelineClick(new utb(this, (byte) 17));
        this.d1.setOnHeightChange(new utb(this, (byte) 18));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, tzg.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d1.setTimeHintContainer(this.c1);
        tme tmeVar = new tme(activity);
        this.e1 = tmeVar;
        tmeVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, tzg.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, tzg.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, tzg.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        owd owdVar2 = new owd(activity, this.r, this.l0, ua3Var, this.v0);
        this.x1 = owdVar2;
        owdVar2.b1 = true;
        owdVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, tzg.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        hub hubVar = new hub(this, activity, ua3Var, this.v0);
        this.h1 = hubVar;
        hubVar.setVisibility(8);
        this.p0.addView(this.h1, tzg.e(-1, -2, 85));
        et4 et4Var = new et4(activity);
        this.r0 = et4Var;
        et4Var.setContentDescription(qo6.M0(2131754874, null));
        et4 et4Var2 = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        et4Var2.setScaleType(scaleType);
        this.r0.setImageResource(R.drawable.msg_photo_back);
        et4 et4Var3 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        et4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(ord.d0(553648127, 1, -1));
        this.r0.setOnClickListener(new cub(this, (byte) 2));
        this.m0.addView(this.r0, tzg.e(56, 56, 51));
        this.s.a(this.r0);
        nka nkaVar = new nka(activity, i);
        this.s0 = nkaVar;
        nkaVar.a(false, false);
        this.s0.setOnClickListener(new n69(this, activity, (byte) 29));
        this.m0.addView(this.s0, tzg.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        i5b i5bVar = new i5b(activity);
        this.t0 = i5bVar;
        i5bVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(an.o());
        this.t0.l(qo6.M0(2131745917, null), false);
        this.t0.getPaint().setShadowLayer(an.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(an.M(144.0f));
        this.m0.addView(this.t0, tzg.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, tzg.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        vtb vtbVar = new vtb(this, b2);
        kvb kvbVar5 = this.n;
        ww3 ww3Var = new ww3(activity);
        ww3Var.x = true;
        ww3Var.y = true;
        ww3Var.h = vtbVar;
        ww3Var.a = i;
        ww3Var.b = kvbVar5;
        ww3Var.setScaleType(scaleType);
        ww3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        ww3Var.setBackground(ord.d0(553648127, 1, -1));
        ww3Var.setVisibility(8);
        ww3Var.setAlpha(0.0f);
        ww3Var.setOnClickListener(new pk3(ww3Var, (byte) 6));
        ww3Var.f = new lm2(an.M(18.0f), an.M(2.0f), -1);
        ww3Var.d();
        this.i1 = ww3Var;
        ns5 ns5Var = new ns5(activity, 1);
        ns5Var.p(1.0f, -71.0f);
        ns5Var.d = 2000L;
        ns5Var.b0 = false;
        ns5Var.L.r(true, false);
        this.o1 = ns5Var;
        ns5Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        this.m0.addView(this.o1, tzg.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        tj9 tj9Var = new tj9(activity);
        this.k1 = tj9Var;
        tj9Var.setScaleType(scaleType);
        tj9 tj9Var2 = this.k1;
        urb urbVar = this.O1;
        tj9Var2.setImageResource((urbVar == null || !urbVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(ord.d0(553648127, 1, -1));
        this.k1.setOnClickListener(new cub(this, (byte) 3));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        ya1 ya1Var = new ya1(activity);
        this.n1 = ya1Var;
        ya1Var.setBackground(ord.d0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new cub(this, (byte) 4));
        this.n0.addView(this.n1, tzg.r(46, 56, 53));
        this.n0.addView(this.k1, tzg.r(46, 56, 53));
        this.n0.addView(this.i1, tzg.e(46, 56, 53));
        qxd qxdVar = new qxd(activity);
        this.I0 = qxdVar;
        qxdVar.setBackground(ord.d0(553648127, 1, -1));
        this.I0.setOnClickListener(new cub(this, (byte) 5));
        this.I0.setOnLongClickListener(new yu(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, tzg.e(56, 56, 53));
        rxd rxdVar = new rxd(activity);
        this.J0 = rxdVar;
        rxdVar.setContentDescription(qo6.M0(2131754882, null));
        this.J0.setOnClickListener(new cub(this, (byte) 6));
        boolean g0 = qy3.g0(activity);
        this.J0.setVisibility(g0 ? 0 : 8);
        this.J0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, tzg.e(56, 56, 53));
        op2 op2Var = new op2(activity);
        this.K0 = op2Var;
        op2Var.setContentDescription(qo6.M0(2131754891, null));
        this.K0.setBackground(ord.d0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (jp2) jp2.a().get(6);
        }
        this.K0.setOnClickListener(new cub(this, (byte) 7));
        this.K0.a(new kp2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, tzg.e(56, 56, 53));
        qxd qxdVar2 = new qxd(activity);
        this.L0 = qxdVar2;
        qxdVar2.setContentDescription(qo6.M0(2131754890, null));
        this.L0.setBackground(ord.d0(553648127, 1, -1));
        this.L0.a(new kp2(new jp2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        this.L0.setOnClickListener(new cub(this, b2));
        this.s.a(this.L0);
        this.m0.addView(this.L0, tzg.e(56, 56, 53));
        np2 np2Var = new np2(activity, this.s);
        this.M0 = np2Var;
        np2Var.a.B0(6);
        this.M0.setSelected((jp2) null);
        this.M0.setOnLayoutClick(new vtb(this, (byte) 9));
        this.m0.addView(this.M0, tzg.e(-1, 56, 53));
        ns5 ns5Var2 = new ns5(activity, 1);
        ns5Var2.p(1.0f, -20.0f);
        ns5Var2.d = 5000L;
        ns5Var2.j(true);
        ns5Var2.v(qo6.M0(2131744166, null));
        ns5Var2.u0 = new wbb((byte) 4);
        this.p1 = ns5Var2;
        ns5Var2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        this.m0.addView(this.p1, tzg.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ns5 ns5Var3 = new ns5(activity, 2);
        ns5Var3.p(0.0f, 28.0f);
        ns5Var3.d = 5000L;
        ns5Var3.r(true);
        this.q1 = ns5Var3;
        this.m0.addView(ns5Var3, tzg.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ns5 ns5Var4 = new ns5(activity, 1);
        ns5Var4.p(1.0f, -20.0f);
        ns5Var4.d = 5000L;
        ns5Var4.v(qo6.M0(2131744154, null));
        this.r1 = ns5Var4;
        ns5Var4.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        this.m0.addView(this.r1, tzg.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        cne cneVar = new cne(activity);
        Paint paint = new Paint(1);
        cneVar.a = paint;
        Paint paint2 = new Paint(1);
        cneVar.b = paint2;
        cneVar.e = new go(cneVar, 0L, 250L, d93Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        hp hpVar = new hp(false, true, true);
        cneVar.c = hpVar;
        hpVar.n(0.3f, 250L, d93Var);
        hpVar.w(an.M(13.0f));
        hpVar.u(-1);
        hpVar.x(an.o());
        hpVar.setCallback(cneVar);
        hpVar.b = 1;
        cneVar.a(0L, false);
        this.N0 = cneVar;
        i0(false, false);
        this.m0.addView(this.N0, tzg.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        hn9 hn9Var = new hn9(activity);
        this.S0 = hn9Var;
        hn9Var.setDelegate(lubVar);
        hn9 hn9Var2 = this.S0;
        boolean z2 = this.S1 == 1;
        hn9Var2.r0 = -1.0f;
        hn9Var2.s0 = z2;
        hn9Var2.invalidate();
        this.o0.addView(this.S0, tzg.e(-1, 100, 87));
        this.s.a(this.S0);
        this.S0.e(true, this.E0.i() ? this.E0.getFilledProgress() : 0.0f);
        z71 z71Var = new z71(ua3Var, activity, true);
        this.T0 = z71Var;
        z71Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(qo6.M0(2131748427, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, tzg.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new cub(this, (byte) 9));
        ns5 ns5Var5 = new ns5(activity, 3);
        ns5Var5.r(true);
        ns5Var5.v(qo6.M0(2131744164, null));
        ns5Var5.h = an.M(320.0f);
        ns5Var5.d = 5000L;
        ns5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = ns5Var5;
        this.o0.addView(ns5Var5, tzg.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        abf abfVar = new abf(activity);
        this.Z0 = abfVar;
        abfVar.Q = false;
        abfVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, tzg.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new aub(this, (byte) 8));
        abf abfVar2 = this.Z0;
        this.X1 = 0.0f;
        abfVar2.b(false, 0.0f);
        zba zbaVar = new zba(activity, i, new utb(this, (byte) 20));
        this.H0 = zbaVar;
        zbaVar.c = new vtb(this, (byte) 10);
        this.o0.addView(zbaVar, tzg.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        iub iubVar = new iub(this, activity);
        this.U0 = iubVar;
        iubVar.setOnSwitchModeListener(new vtb(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new vtb(this, (byte) 12));
        this.q0.addView(this.U0, tzg.e(-1, 48, 55));
        this.s.a(this.U0);
        et4 et4Var4 = new et4(activity);
        this.V0 = et4Var4;
        et4Var4.setContentDescription(qo6.M0(2131754747, null));
        this.V0.setImageResource(R.drawable.stream_flip);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(ord.d0(553648127, 1, -1));
        this.q0.addView(this.V0, tzg.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new cub(this, (byte) 10));
        et4 et4Var5 = new et4(activity);
        this.W0 = et4Var5;
        et4Var5.setContentDescription(qo6.M0(2131748429, null));
        this.W0.setImageResource(R.drawable.stream_settings);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(ord.d0(553648127, 1, -1));
        this.q0.addView(this.W0, tzg.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new cub(this, (byte) 11));
        js5 js5Var = new js5(activity);
        this.X0 = js5Var;
        this.q0.addView(js5Var, tzg.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        js5 js5Var2 = new js5(activity);
        this.Y0 = js5Var2;
        js5Var2.a.t(qo6.M0(2131744153, null), false, true);
        js5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, tzg.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        z71 z71Var2 = new z71(ua3Var, activity, true);
        z71Var2.setRoundRadius(24);
        this.y1 = z71Var2;
        z71Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(qo6.M0(2131744139, null), false, true);
        this.y1.setOnClickListener(new cub(this, (byte) 12));
        this.q0.addView(this.y1, tzg.d(-1, 48.0f, e38.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        j39 j39Var = new j39(activity);
        j39Var.b = new ArrayList();
        j39Var.e = true;
        j39Var.h = true;
        View view = new View(activity);
        j39Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        j39Var.addView(view, tzg.e(-1, -1, e38.D1));
        j39Var.a(0, R.drawable.media_draw, qo6.M0(2131754809, null));
        j39Var.a(2, R.drawable.msg_photo_sticker, qo6.M0(2131754751, null));
        j39Var.a(1, R.drawable.msg_photo_text2, qo6.M0(2131754802, null));
        j39Var.a(3, R.drawable.media_crop, qo6.M0(2131751622, null));
        j39Var.a(4, R.drawable.msg_photo_settings, qo6.M0(2131754806, null));
        String M0 = qo6.M0(2131745196, null);
        j39Var.d = M0;
        j39Var.e = true;
        i39 i39Var = new i39(j39Var, activity, M0, true);
        j39Var.c = i39Var;
        i39Var.setContentDescription(qo6.M0(2131745196, null));
        j39Var.addView(j39Var.c, tzg.c(-2.0f, -2));
        j39Var.e();
        this.f1 = j39Var;
        j39Var.setVisibility(8);
        this.f1.setOnClickListener(new vtb(this, (byte) 13));
        this.q0.addView(this.f1, tzg.e(-1, 52, 23));
        u9e u9eVar = new u9e(activity);
        this.t1 = u9eVar;
        u9eVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, tzg.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        k39 k39Var = new k39(activity, i, ua3Var);
        this.s1 = k39Var;
        this.l0.addView(k39Var, tzg.e(-1, -1, e38.D1));
        m0(false);
    }

    public static lvb D(Activity activity, int i) {
        lvb lvbVar = K2;
        if (lvbVar != null && (lvbVar.b != activity || lvbVar.c != i)) {
            lvbVar.p(false);
            lvbVar = null;
            K2 = null;
        }
        if (lvbVar != null) {
            return lvbVar;
        }
        lvb lvbVar2 = new lvb(activity, i);
        K2 = lvbVar2;
        return lvbVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = w50.e(context, R.drawable.story_camera);
        int M = an.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new vub(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        lvb lvbVar = K2;
        if (lvbVar != null) {
            lvbVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        urb urbVar = this.O1;
        if (urbVar != null) {
            return urbVar.r();
        }
        return 1;
    }

    public final String B() {
        rub rubVar = this.F0;
        if (rubVar == null || rubVar.getCameraSession() == null) {
            return null;
        }
        if (!this.F0.isFrontface() || this.F0.getCameraSession().hasFlashModes()) {
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.y2.get(this.x2);
    }

    public final mx3 C() {
        if (this.R0 == null) {
            mx3 mx3Var = new mx3(this.b);
            this.R0 = mx3Var;
            this.o0.addView(mx3Var, tzg.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        rub rubVar = this.F0;
        if (rubVar == null || rubVar.getCameraSession() == null) {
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
            qj9 qj9Var = new qj9(R.raw.sun_outline, an.M(28.0f), an.M(28.0f), true, null);
            this.l1 = qj9Var;
            qj9Var.h = true;
            urb urbVar = this.O1;
            if (urbVar == null || !urbVar.y0) {
                qj9Var.L(0);
                this.l1.I(0);
            } else {
                qj9Var.I(35);
                this.l1.L(36);
            }
            this.l1.d0 = true;
            int u0 = ord.u0(ord.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(ord.d0(553648127, 1, -1));
            this.m1.setOnClickListener(new cub(this, (byte) 14));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, tzg.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        qub qubVar = this.z1;
        if (qubVar == null) {
            return;
        }
        this.z2 = null;
        qubVar.getTopLayout().setAlpha(0.0f);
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
        k35 k35Var;
        if (this.a0 || (k35Var = this.Q0) == null) {
            return false;
        }
        return k35Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) an.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + an.m)));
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
        urb urbVar;
        urb urbVar2;
        z71 z71Var;
        i5b i5bVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        urb urbVar3;
        urb urbVar4;
        urb urbVar5;
        urb urbVar6;
        rub rubVar;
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
        j39 j39Var = this.f1;
        if (j39Var != null) {
            j39Var.b(i == 1, z);
        }
        np2 np2Var = this.M0;
        i0(i == 0 && this.S1 == 1 && !np2Var.e && !H(), z);
        if (i != 1) {
            this.e1.a(z);
        }
        c0(this.r0, !np2Var.e, z);
        c0(this.I0, (this.e2 || i != 0 || np2Var.e || this.c2 == null || H()) ? false : true, z);
        boolean z2 = this.e2;
        avb avbVar = this.E0;
        c0(this.J0, (z2 || i != 0 || (rubVar = this.F0) == null || !rubVar.a || np2Var.e || avbVar.i()) ? false : true, true);
        c0(this.K0, (this.e2 || i != 0 || np2Var.e) ? false : true, z);
        m0(z);
        ww3 ww3Var = this.i1;
        ya1 ya1Var = this.n1;
        tj9 tj9Var = this.k1;
        owd owdVar = this.x1;
        owd owdVar2 = this.d1;
        z71 z71Var2 = this.y1;
        i5b i5bVar2 = this.t0;
        cvb cvbVar = this.g1;
        js5 js5Var = this.Y0;
        js5 js5Var2 = this.X0;
        zba zbaVar = this.H0;
        bvb bvbVar = this.b1;
        asb asbVar = this.p0;
        iub iubVar = this.U0;
        hn9 hn9Var = this.S0;
        if (!z) {
            rub rubVar2 = this.F0;
            if (rubVar2 != null) {
                rubVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            bvbVar.setAlpha(((i != 1 || avbVar.i()) && i != 2) ? 0.0f : 1.0f);
            avbVar.setAlpha((i == 0 || (i == 1 && avbVar.i())) ? 1.0f : 0.0f);
            hn9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            hn9Var.setTranslationY(i == 0 ? 0.0f : an.M(16.0f));
            zbaVar.setAlpha(i == 0 ? 1.0f : 0.0f);
            iubVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            iubVar.setTranslationY((i != 0 || H()) ? an.M(16.0f) : 0.0f);
            js5Var2.setAlpha((i == 0 && this.e2 && !H()) ? 1.0f : 0.0f);
            js5Var.setAlpha((i == 0 && !this.e2 && H()) ? 0.6f : 0.0f);
            asbVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            asbVar.setTranslationY((i == 1 || i == 2) ? 0.0f : an.M(12.0f));
            cvbVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            tj9Var.setAlpha((i == 1 && this.S1 == 1) ? 1.0f : 0.0f);
            ya1Var.setAlpha((i != 1 || (this.S1 != 1 && ((urbVar2 = this.O1) == null || TextUtils.isEmpty(urbVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            ww3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.m1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (urbVar = this.O1) != null && urbVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            owdVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            owdVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            i5bVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            z71Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.m2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        rub rubVar3 = this.F0;
        if (rubVar3 != null) {
            z71Var = z71Var2;
            i5bVar = i5bVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(rubVar3, (Property<rub, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            z71Var = z71Var2;
            i5bVar = i5bVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || avbVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(bvbVar, (Property<bvb, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && avbVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(avbVar, (Property<avb, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(hn9Var, (Property<hn9, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : an.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(hn9Var, (Property<hn9, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(zbaVar, (Property<zba, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(iubVar, (Property<iub, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(iubVar, (Property<iub, Float>) property2, (i != 0 || H()) ? an.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(js5Var2, (Property<js5, Float>) property, (i == 0 && this.e2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(js5Var, (Property<js5, Float>) property, (i == 0 && !this.e2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(asbVar, (Property<asb, Float>) property, ((i == 1 && ((urbVar6 = this.O1) == null || urbVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((urbVar5 = this.O1) == null || urbVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = an.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(asbVar, (Property<asb, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(cvbVar, (Property<cvb, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(i5bVar, (Property<i5b, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(z71Var, (Property<z71, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(owdVar2, (Property<owd, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(owdVar, (Property<owd, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(tj9Var, (Property<tj9, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ya1Var, (Property<ya1, Float>) property, (i == 1 || (this.S1 != 1 && ((urbVar4 = this.O1) == null || TextUtils.isEmpty(urbVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ww3Var, (Property<ww3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.m1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (urbVar3 = this.O1) != null && urbVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<abf, Float>) property, 0.0f));
                this.m2.playTogether(arrayList);
                this.m2.addListener(new mub(this, b, i));
                this.m2.setDuration(460L);
                this.m2.setInterpolator(d93.h);
                this.m2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(asbVar, (Property<asb, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(cvbVar, (Property<cvb, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(i5bVar, (Property<i5b, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(z71Var, (Property<z71, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(owdVar2, (Property<owd, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(owdVar, (Property<owd, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(tj9Var, (Property<tj9, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ya1Var, (Property<ya1, Float>) property, (i == 1 || (this.S1 != 1 && ((urbVar4 = this.O1) == null || TextUtils.isEmpty(urbVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ww3Var, (Property<ww3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.m1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<abf, Float>) property, 0.0f));
        this.m2.playTogether(arrayList);
        this.m2.addListener(new mub(this, b, i));
        this.m2.setDuration(460L);
        this.m2.setInterpolator(d93.h);
        this.m2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.W1 || this.O1 == null) {
            return;
        }
        lpb lpbVar = this.k2;
        if (lpbVar != null) {
            an.r(lpbVar);
        }
        this.l2 = true;
        this.W1 = true;
        this.k2 = new lpb(this, runnable, (byte) 20);
        bvb bvbVar = this.b1;
        bvbVar.setAlpha(0.0f);
        bvbVar.setVisibility(0);
        bvbVar.n(this.O1, this.k2, j);
        bvbVar.q(this.O1, false);
        an.i3(this.k2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        urb urbVar;
        urb urbVar2;
        urb urbVar3;
        qub qubVar;
        urb urbVar4;
        qub qubVar2;
        qub qubVar3;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            cvb cvbVar = this.g1;
            if (cvbVar != null && cvbVar.R1) {
                cvbVar.Q1 = false;
                cvbVar.z(false, false);
                return false;
            }
            if (this.U1) {
                hn9 hn9Var = this.S0;
                if (hn9Var.v0) {
                    hn9Var.v0 = false;
                    hn9Var.z0 = SystemClock.elapsedRealtime();
                    hn9Var.y0 = true;
                    ((lub) hn9Var.a).e(false);
                    hn9Var.N.c(false);
                    hn9Var.O.c(false);
                    hn9Var.P.c(false);
                    hn9Var.invalidate();
                    return false;
                }
            } else if (!this.T1 && !cvbVar.p()) {
                hub hubVar = this.h1;
                if (hubVar.Q) {
                    hubVar.d(false, true);
                    return false;
                }
                k35 k35Var = this.Q0;
                if (k35Var != null) {
                    t7 t7Var = k35Var.K;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.q2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (k35Var.w.c()) {
                        an.x1(searchField);
                        return false;
                    }
                    k35Var.y.G(t7Var.T(true));
                    return false;
                }
                if (this.k0 != 0 || (qubVar3 = this.z1) == null || !qubVar3.r0()) {
                    if (this.k0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.j0;
                    avb avbVar = this.E0;
                    if (b == 0) {
                        ArrayList arrayList = avbVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((sp2) obj).n != null) {
                                avbVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.j0 == 1 && (((urbVar2 = this.O1) == null || (!urbVar2.n && !urbVar2.u)) && !this.y0)) {
                        if (urbVar2 != null && urbVar2.g && ((qubVar2 = this.z1) == null || !qubVar2.l0())) {
                            urb urbVar5 = this.O1;
                            if (!urbVar5.j) {
                            }
                        }
                        qub qubVar4 = this.z1;
                        if (qubVar4 == null || !qubVar4.r0()) {
                            if (this.z0 == 0 && (((this.P1 && !avbVar.i() && (((qubVar = this.z1) == null || !qubVar.l0()) && ((urbVar4 = this.O1) == null || urbVar4.Z0 == null))) || !this.f1.h) && (((urbVar3 = this.O1) == null || !urbVar3.g || (!urbVar3.n && !urbVar3.u)) && !this.y0 && (urbVar3 == null || !urbVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.z0 != 0) {
                                p(true);
                                return false;
                            }
                            ua3 ua3Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ua3Var, this.b);
                            String M0 = qo6.M0(2131751328, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            dfVar.X = qo6.M0(2131746843, null);
                            urb urbVar6 = this.O1;
                            if (urbVar6 != null && !urbVar6.g && !urbVar6.o) {
                                alertDialog$Builder.h(qo6.M0(urbVar6.c ? 2131744103 : 2131743935, null), new aub(this, (byte) 9));
                            }
                            urb urbVar7 = this.O1;
                            alertDialog$Builder.j(qo6.M0((urbVar7 == null || !urbVar7.c || urbVar7.g) ? 2131751329 : 2131744136, null), new aub(this, (byte) 10));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            dfVar.show();
                            View d = dfVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = ord.k7;
                                qsd.X((TextView) d, i2, ua3Var);
                                e4a W = ord.W(gr2.p(ord.u0(i2, ua3Var), 51), 6, 6);
                                msd g = qsd.g(i2, 51);
                                d.setBackground(W);
                                qsd.j(d, W, null, g, ua3Var);
                            }
                        }
                    }
                    if (this.j0 != 2 || (urbVar = this.O1) == null || urbVar.b0) {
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
        hn9 hn9Var = this.S0;
        if (i == 0) {
            u(false);
            hn9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        cvb cvbVar = this.g1;
        asb asbVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            asbVar.setVisibility(i2 == 1 ? 0 : 8);
            cvbVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        tme tmeVar = this.e1;
        bvb bvbVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            asbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.k1.setVisibility(8);
            this.n1.setVisibility(8);
            this.i1.setVisibility(8);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            bvbVar.setVisibility(i2 == 2 ? 0 : 8);
            this.d1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.t0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            u9e u9eVar = this.t1;
            u9eVar.setAlpha(0.0f);
            u9eVar.setVisibility(8);
            tmeVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        qp8 qp8Var = this.G1;
        if (i2 == 1) {
            urb urbVar = this.O1;
            if (urbVar == null || !urbVar.n) {
                t();
                G();
            }
            if (qp8Var != null) {
                qp8Var.setAllowTouch(false);
            }
            bvbVar.x(2, false);
            bvbVar.x(3, false);
            bvbVar.x(4, false);
            bvbVar.x(5, false);
            bvbVar.x(7, false);
            urb urbVar2 = this.O1;
            j = 0;
            tmeVar.setVisibility((urbVar2 == null || urbVar2.h0 < 30000) ? 8 : 0);
            asbVar.setAlpha(1.0f);
            asbVar.setTranslationY(0.0f);
            urb urbVar3 = this.O1;
            cvbVar.setVisibility((urbVar3 == null || urbVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            mx3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            bg3 bg3Var = C.h;
            if (bg3Var != null) {
                an.r(bg3Var);
            }
            bg3 bg3Var2 = new bg3((Object) C, (byte) 20);
            C.h = bg3Var2;
            an.i3(bg3Var2, 3500L);
            hn9Var.h();
        }
        this.Z1 = false;
        if (qp8Var != null) {
            qp8Var.setAllowTouch(i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1));
        }
        if (cvbVar != null) {
            cvbVar.h0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            q57.e0(i4).E(0);
            q57.e0(i4).Z0(false, true, false, 0);
            q57.e0(i4).Z0(false, true, false, 2);
            npb S1 = kq7.w1(i4).S1();
            if (S1.Q == j) {
                S1.R();
            }
            kq7.w1(i4).S1().T();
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
        avb avbVar;
        ?? r8;
        CharSequence charSequence;
        int i3;
        int i4;
        SpannableStringBuilder append;
        String str;
        urb urbVar;
        boolean z;
        String str2;
        n39 n39Var;
        y66 y66Var;
        boolean z2;
        urb urbVar2;
        tj9 tj9Var;
        CharSequence charSequence2;
        boolean z3;
        urb urbVar3;
        boolean z4;
        xz n;
        urb urbVar4;
        oje textureView;
        urb urbVar5;
        avb avbVar2 = this.E0;
        if (i2 == 0) {
            a0(false);
            hn9 hn9Var = this.S0;
            hn9Var.setVisibility(0);
            if (hn9Var != null) {
                hn9Var.g(false);
            }
            this.U0.setVisibility(0);
            abf abfVar = this.Z0;
            abfVar.setVisibility(0);
            abfVar.setAlpha(0.0f);
            this.N0.a(0L, true);
            urb urbVar6 = this.O1;
            if (urbVar6 != null) {
                urbVar6.i(false);
                this.O1 = null;
            }
            if (avbVar2 != null) {
                avbVar2.b();
                hn9Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new utb(this, (byte) 11));
            mx3 mx3Var = this.R0;
            if (mx3Var != null) {
                mx3Var.setVisibility(8);
            }
            this.a1.f(true);
            ns5 ns5Var = this.p1;
            if (ns5Var != null) {
                ns5Var.f(true);
            }
        }
        owd owdVar = this.d1;
        asb asbVar = this.p0;
        tj9 tj9Var2 = this.k1;
        j39 j39Var = this.f1;
        bvb bvbVar = this.b1;
        cvb cvbVar = this.g1;
        i5b i5bVar = this.t0;
        int i5 = this.c;
        if (i2 == 1 || i == 1) {
            urb urbVar7 = i2 == 1 ? this.O1 : null;
            ww3 ww3Var = this.i1;
            ww3Var.setEntry(urbVar7);
            int i6 = this.S1;
            avbVar = avbVar2;
            ya1 ya1Var = this.n1;
            if (i6 == 1) {
                tj9Var2.setVisibility(0);
                urb urbVar8 = this.O1;
                f0(urbVar8 != null && urbVar8.Y, false);
                ya1Var.setVisibility(0);
                bvbVar.x(-9982, false);
                ((hw8) ya1Var.c).a(bvbVar.j(), false);
                i5bVar.setRightPadding(an.M(144.0f));
                r8 = 0;
            } else {
                urb urbVar9 = this.O1;
                if (urbVar9 == null || TextUtils.isEmpty(urbVar9.y)) {
                    r8 = 0;
                    i5bVar.setRightPadding(an.M(48.0f));
                } else {
                    tj9Var2.setVisibility(8);
                    r8 = 0;
                    ya1Var.setVisibility(0);
                    ((hw8) ya1Var.c).a(true, false);
                    i5bVar.setRightPadding(an.M(48.0f));
                }
            }
            ww3Var.setVisibility(r8);
            urb urbVar10 = this.O1;
            if (urbVar10 == null || !urbVar10.u) {
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            j39Var.setVisibility(r8);
            bvbVar.setVisibility(r8);
            urb urbVar11 = this.O1;
            cvbVar.setVisibility(((urbVar11 == null || urbVar11.J0 == 0) && this.z0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.c1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            urb urbVar12 = this.O1;
            layoutParams.bottomMargin = an.M(((urbVar12 == null || urbVar12.J0 == 0) && this.z0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            asbVar.setVisibility(0);
            asbVar.clearFocus();
            urb urbVar13 = this.O1;
            cvbVar.A(urbVar13 == null ? 86400 : urbVar13.I0, false);
            cvbVar.setPeriodVisible(!kq7.w1(i5).T3() && ((urbVar = this.O1) == null || !urbVar.g));
            urb urbVar14 = this.O1;
            cvbVar.setHasRoundVideo((urbVar14 == null || urbVar14.o0 == null) ? false : true);
            if (cvbVar == null) {
                charSequence = "";
                i3 = i5;
            } else {
                urb urbVar15 = this.O1;
                if (urbVar15 == null || !urbVar15.n) {
                    charSequence = "";
                    i3 = i5;
                    cvbVar.v(null, null);
                } else {
                    TLRPC.Peer peer = urbVar15.q;
                    if (peer instanceof TLRPC.TL_peerUser) {
                        String r = zfe.r(kq7.w1(i5).b2(Long.valueOf(peer.user_id)));
                        urb urbVar16 = this.O1;
                        charSequence = "";
                        append = new SpannableStringBuilder(vh7.v6()).append((CharSequence) " ").append((CharSequence) r);
                        urbVar16.p = append;
                        i4 = i5;
                    } else {
                        charSequence = "";
                        i4 = i5;
                        TLRPC.Chat O0 = kq7.w1(i5).O0(Long.valueOf(-dm3.n(peer)));
                        CharSequence charSequence3 = O0 == null ? charSequence : O0.title;
                        urb urbVar17 = this.O1;
                        append = new SpannableStringBuilder(vh7.v6()).append((CharSequence) " ").append(charSequence3);
                        urbVar17.p = append;
                    }
                    String str3 = this.O1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(qo6.M0(2131744188, null));
                        i3 = i4;
                        spannableString.setSpan(new yz4((byte) 5), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    cvbVar.v(append, str);
                }
            }
            urb urbVar18 = this.O1;
            boolean z5 = (urbVar18 != null && urbVar18.v() && this.O1.t()) ? false : true;
            boolean z6 = owdVar.n0;
            owdVar.n0 = z5;
            owdVar.m0.g(z5, true);
            owdVar.invalidate();
        } else {
            avbVar = avbVar2;
            charSequence = "";
            i3 = i5;
        }
        z71 z71Var = this.y1;
        owd owdVar2 = this.x1;
        int i7 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            i5bVar.setVisibility(0);
            owdVar2.setVisibility(0);
            urb urbVar19 = this.O1;
            if (urbVar19 == null || !urbVar19.b0) {
                str2 = null;
            } else {
                str2 = null;
                i5bVar.l(qo6.M0(2131745919, null), false);
            }
            asbVar.setVisibility(0);
            z71Var.setVisibility(0);
            i7 = 2;
        } else {
            str2 = null;
            z = false;
        }
        if (i2 == i7) {
            i5bVar.l(qo6.M0(2131745919, str2), z);
        }
        hub hubVar = this.h1;
        if (i2 == 1) {
            this.R1 = z;
            urb urbVar20 = this.O1;
            boolean z7 = (urbVar20 == null || urbVar20.J0 == 0) ? false : true;
            boolean z8 = urbVar20 != null && urbVar20.g;
            String M0 = qo6.M0(z8 ? 2131751277 : z7 ? 2131743253 : 2131747819, null);
            boolean z9 = !z7;
            boolean z10 = z8;
            if (TextUtils.equals(M0, j39Var.d) && z9 == j39Var.e) {
                tj9Var = tj9Var2;
            } else {
                j39Var.removeView(j39Var.c);
                tj9Var = tj9Var2;
                Context context = j39Var.getContext();
                j39Var.d = M0;
                j39Var.e = z9;
                i39 i39Var = new i39(j39Var, context, M0, z9);
                j39Var.c = i39Var;
                i39Var.setContentDescription(M0);
                j39Var.addView(j39Var.c, tzg.c(-2.0f, -2));
                j39Var.e();
            }
            owdVar2.setVisibility(8);
            z71Var.setVisibility(8);
            if (!this.l2) {
                urb urbVar21 = this.O1;
                if (urbVar21 == null || !urbVar21.u) {
                    bvbVar.set(urbVar21);
                } else {
                    bvbVar.l(urbVar21);
                }
            }
            this.l2 = false;
            cvbVar.f.getEditText().setOnPremiumMenuLockClickListener(kq7.w1(i3).s5() ? null : new utb(this, (byte) 12));
            hubVar.setVisibility(this.L1 == null ? 8 : 0);
            ArrayList arrayList = this.L1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.N1;
                ArrayList arrayList3 = this.M1;
                hubVar.d(false, false);
                hubVar.c = arrayList;
                hubVar.d = arrayList2;
                hubVar.e = arrayList3;
                hubVar.x = new eod(Integer.toString(arrayList.size()), 20.0f, an.r1("fonts/num.otf"));
                hubVar.O = new eod(qo6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                hubVar.b.j3.O(false);
                hubVar.setSelected(this.L1.indexOf(this.O1));
            }
            owdVar.setMaxCount((z7 || z10 || this.L1 != null || ((urbVar5 = this.O1) != null && (urbVar5.v() || !this.O1.K))) ? 1 : 3);
            if (i != 2) {
                urb urbVar22 = this.O1;
                if (urbVar22 == null || !(urbVar22.c || urbVar22.g || this.y0)) {
                    cvbVar.c0 = true;
                    charSequence2 = charSequence;
                    cvbVar.f.setText(charSequence2);
                    urb urbVar23 = this.O1;
                    j39Var.d(4, urbVar23 != null || ((!urbVar23.u || urbVar23.K) && !urbVar23.v()));
                    boolean z11 = a41.a;
                    j39Var.d(3, false);
                    if (!this.R1 && !cvbVar.o()) {
                        npb S1 = kq7.w1(i3).S1();
                        int A = A();
                        n = S1.n();
                        if (n != null || !n.a(S1.a, A) || ((urbVar4 = this.O1) != null && (urbVar4.g || urbVar4.J0 != 0))) {
                            z3 = true;
                            j39Var.setShareEnabled(z3);
                            urb urbVar24 = this.O1;
                            tj9Var.setImageResource((urbVar24 == null && urbVar24.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            bvbVar.setVisibility(0);
                            owdVar.setVisibility(0);
                            i5bVar.setVisibility(0);
                            i5bVar.setTranslationX(0.0f);
                            urbVar3 = this.O1;
                            if (urbVar3 == null) {
                                if (urbVar3.J0 != 0) {
                                    i5bVar.l(charSequence2, false);
                                } else if (urbVar3.g) {
                                    i5bVar.l(qo6.M0(2131745918, null), false);
                                    y66Var = null;
                                    n39Var = bvbVar;
                                    z2 = true;
                                } else if (urbVar3.u) {
                                    i5bVar.l(qo6.M0(2131745916, null), false);
                                } else if (urbVar3.n) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    int i8 = i3;
                                    ye0 ye0Var = new ye0(32.0f, i8, i5bVar);
                                    i5bVar.setTranslationX(-an.M(6.0f));
                                    SpannableString spannableString2 = new SpannableString("a");
                                    spannableString2.setSpan(ye0Var, 0, 1, 33);
                                    if (this.O1.q instanceof TLRPC.TL_peerUser) {
                                        TLRPC.User b2 = kq7.w1(i8).b2(Long.valueOf(this.O1.q.user_id));
                                        ye0Var.e(b2);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append((CharSequence) zfe.r(b2));
                                        n39Var = bvbVar;
                                    } else {
                                        n39Var = bvbVar;
                                        TLRPC.Chat O02 = kq7.w1(i8).O0(Long.valueOf(-dm3.n(this.O1.q)));
                                        ye0Var.b(O02);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append(O02 != null ? O02.title : charSequence2);
                                    }
                                    i5bVar.l(spannableStringBuilder, false);
                                    y66Var = null;
                                    z2 = true;
                                } else {
                                    z4 = false;
                                }
                                n39Var = bvbVar;
                                y66Var = null;
                                z2 = true;
                            } else {
                                z4 = false;
                            }
                            n39Var = bvbVar;
                            y66Var = null;
                            i5bVar.l(qo6.M0(2131745917, null), z4);
                            z2 = true;
                        }
                    }
                    z3 = false;
                    j39Var.setShareEnabled(z3);
                    urb urbVar242 = this.O1;
                    tj9Var.setImageResource((urbVar242 == null && urbVar242.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    bvbVar.setVisibility(0);
                    owdVar.setVisibility(0);
                    i5bVar.setVisibility(0);
                    i5bVar.setTranslationX(0.0f);
                    urbVar3 = this.O1;
                    if (urbVar3 == null) {
                    }
                    n39Var = bvbVar;
                    y66Var = null;
                    i5bVar.l(qo6.M0(2131745917, null), z4);
                    z2 = true;
                } else {
                    if (urbVar22.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    urb urbVar25 = this.O1;
                    if (urbVar25.K && urbVar25.a1 != null && (textureView = bvbVar.getTextureView()) != null) {
                        textureView.setDelegate(new aub(this, (byte) 2));
                    }
                    cvbVar.setText(this.O1.C0);
                }
            }
            charSequence2 = charSequence;
            urb urbVar232 = this.O1;
            j39Var.d(4, urbVar232 != null || ((!urbVar232.u || urbVar232.K) && !urbVar232.v()));
            boolean z112 = a41.a;
            j39Var.d(3, false);
            if (!this.R1) {
                npb S12 = kq7.w1(i3).S1();
                int A2 = A();
                n = S12.n();
                if (n != null) {
                }
                z3 = true;
                j39Var.setShareEnabled(z3);
                urb urbVar2422 = this.O1;
                tj9Var.setImageResource((urbVar2422 == null && urbVar2422.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                bvbVar.setVisibility(0);
                owdVar.setVisibility(0);
                i5bVar.setVisibility(0);
                i5bVar.setTranslationX(0.0f);
                urbVar3 = this.O1;
                if (urbVar3 == null) {
                }
                n39Var = bvbVar;
                y66Var = null;
                i5bVar.l(qo6.M0(2131745917, null), z4);
                z2 = true;
            }
            z3 = false;
            j39Var.setShareEnabled(z3);
            urb urbVar24222 = this.O1;
            tj9Var.setImageResource((urbVar24222 == null && urbVar24222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            bvbVar.setVisibility(0);
            owdVar.setVisibility(0);
            i5bVar.setVisibility(0);
            i5bVar.setTranslationX(0.0f);
            urbVar3 = this.O1;
            if (urbVar3 == null) {
            }
            n39Var = bvbVar;
            y66Var = null;
            i5bVar.l(qo6.M0(2131745917, null), z4);
            z2 = true;
        } else {
            n39Var = bvbVar;
            y66Var = null;
            z2 = true;
        }
        if (i == z2) {
            y66 y66Var2 = cvbVar.Y0;
            if (y66Var2 != null) {
                y66Var2.v();
                cvbVar.Y0 = y66Var;
            }
            this.o1.f(z2);
            if (hubVar.Q) {
                hubVar.d(false, z2);
            }
        }
        if (i2 == 2 && (urbVar2 = this.O1) != null) {
            long j = urbVar2.e0;
            if (j < 0) {
                urbVar2.e0 = 0L;
                j = 0;
            }
            this.Q1 = j;
            long duration = n39Var.getDuration() < 100 ? this.O1.h0 : n39Var.getDuration();
            urb urbVar26 = this.O1;
            if (urbVar26.h0 <= 0) {
                urbVar26.h0 = duration;
            }
            File file = urbVar26.Z0;
            if (file == null) {
                file = urbVar26.L;
            }
            String absolutePath = file.getAbsolutePath();
            urb urbVar27 = this.O1;
            this.x1.u(false, absolutePath, urbVar27.h0, urbVar27.P);
            urb urbVar28 = this.O1;
            float f = duration;
            long j2 = (long) (urbVar28.Z * f);
            long j3 = (long) (urbVar28.a0 * f);
            owdVar2.d1 = j2;
            owdVar2.e1 = j3;
            iwd iwdVar = owdVar2.h;
            if (iwdVar != null) {
                iwdVar.a(true);
            }
            sib sibVar = new sib(this, (byte) 3);
            owdVar2.setDelegate(new qs8((Object) sibVar, (byte) 19));
            float max = (this.Q1 / Math.max(1L, duration)) * 0.96f;
            owdVar2.setVideoLeft(max);
            owdVar2.setVideoRight(0.04f + max);
            sibVar.a(Boolean.TRUE, Float.valueOf(max));
        }
        qp8 qp8Var = this.G1;
        if (qp8Var != null) {
            qp8Var.setAllowTouch(false);
        }
        ns5 ns5Var2 = this.q1;
        if (ns5Var2 != null) {
            ns5Var2.f(true);
        }
        q51.e();
        if (cvbVar != null) {
            he1 he1Var = cvbVar.f;
            he1Var.l();
            he1Var.m(true);
            cvbVar.h0 = true;
        }
        if (n39Var != null) {
            n39Var.x(8, i2 != 1);
        }
        qub qubVar = this.z1;
        if (qubVar != null) {
            qubVar.setCoverPreview(i2 != 1);
        }
        ns5 ns5Var3 = this.r1;
        if (ns5Var3 != null) {
            ns5Var3.f(true);
        }
        avbVar.setPreview(i2 == 1 && avbVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            zub zubVar = this.l0;
            zubVar.setAlpha(1.0f);
            zubVar.setTranslationX(0.0f);
            zubVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        utb utbVar = this.B2;
        if (utbVar != null) {
            utbVar.run();
            this.B2 = null;
        } else {
            P();
        }
        urb urbVar = this.O1;
        if (urbVar != null) {
            if (urbVar.n) {
                t();
                G();
                r();
            } else if (urbVar.u) {
                if (urbVar.K) {
                    this.b1.t(urbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        xr9 xr9Var;
        boolean z = false;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.B2 = new utb(this, (byte) 8);
            }
        }
        cvb cvbVar = this.g1;
        if (cvbVar != null) {
            cvbVar.f.v();
        }
        hn9 hn9Var = this.S0;
        if (hn9Var != null) {
            hn9Var.h();
        }
        byte b = 1;
        k39 k39Var = this.s1;
        if (k39Var != null) {
            npb S1 = kq7.w1(k39Var.a).S1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) S1.i.f(mfe.h(S1.a).n);
            k39Var.b = S1.b.m() + (peerStories != null ? peerStories.stories.size() : 0) + 1;
            k39Var.c.invalidate();
        }
        qub qubVar = this.z1;
        if (qubVar != null && (xr9Var = qubVar.s0.d) != null) {
            xr9Var.postRunnable(xr9Var.x);
        }
        bvb bvbVar = this.b1;
        if (bvbVar != null) {
            bvbVar.x(0, false);
        }
        rx3 rx3Var = kq7.w1(this.c).S1().w;
        if (rx3Var.c || rx3Var.d) {
            return;
        }
        rx3Var.d = true;
        nx3 nx3Var = new nx3(rx3Var, b);
        at7 b0 = at7.b0(rx3Var.a);
        b0.a.b(new pn7((Object) b0, z, (Object) nx3Var, (byte) 18));
    }

    public final void Q(int i, int i2) {
        qub qubVar;
        xub xubVar;
        yub yubVar;
        qub qubVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (qubVar2 = this.z1) != null) {
            qubVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (qubVar = this.z1) != null) {
            qubVar.H0.setLayerType(0, null);
        }
        qp8 qp8Var = this.G1;
        if (qp8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            qp8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            xub xubVar2 = this.v1;
            if (xubVar2 != null) {
                xubVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (xubVar = this.v1) != null) {
            xubVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            xub xubVar3 = this.v1;
            xubVar3.y = null;
            b83 b83Var = xubVar3.f;
            b83Var.P = null;
            b83Var.d = null;
            b83Var.N = false;
            xubVar3.d.setVisibility(8);
            xubVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            yub yubVar2 = this.w1;
            if (yubVar2 != null) {
                yubVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (yubVar = this.w1) == null) {
            return;
        }
        yubVar.setVisibility(8);
        this.w1.setAppearProgress(0.0f);
        yub yubVar3 = this.w1;
        yubVar3.b = null;
        b83 b83Var2 = yubVar3.h;
        b83Var2.P = null;
        b83Var2.d = null;
        b83Var2.N = false;
        yubVar3.e.setVisibility(8);
        yubVar3.setVisibility(8);
    }

    public final void R(gvb gvbVar) {
        xz n;
        kvb kvbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (kq7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (kvbVar = this.n) != null && kvbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            an.x3(windowManager, kvbVar, layoutParams);
            windowManager.addView(kvbVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = kq7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (gvbVar != null) {
            this.J = gvbVar;
            this.N = gvbVar.a;
            rectF.set(gvbVar.c);
            this.K = gvbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = an.M(100.0f);
            Point point = an.q;
            rectF.set(0.0f, M, point.x, an.M(100.0f) + point.y);
            this.K = an.M(8.0f);
        }
        evb evbVar = this.r;
        evbVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        evbVar.setTranslationX(0.0f);
        evbVar.setTranslationY(0.0f);
        evbVar.b(0.0f);
        evbVar.setScaleX(1.0f);
        evbVar.setScaleY(1.0f);
        this.O = 0.0f;
        an.i2(this.b);
        e(1.0f, true, new utb(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(fvb fvbVar, urb urbVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (kq7.w1(i).B2()) {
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
        this.O1 = urbVar;
        this.S1 = urbVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (fvbVar != null) {
            this.J = fvbVar;
            this.N = fvbVar.a;
            rectF.set(fvbVar.c);
            this.K = fvbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = an.M(100.0f);
            Point point = an.q;
            rectF.set(0.0f, M, point.x, an.M(100.0f) + point.y);
            this.K = an.M(8.0f);
        }
        evb evbVar = this.r;
        evbVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        evbVar.setTranslationX(0.0f);
        evbVar.setTranslationY(0.0f);
        evbVar.b(0.0f);
        evbVar.setScaleX(1.0f);
        evbVar.setScaleY(1.0f);
        this.O = 0.0f;
        an.i2(this.b);
        urb urbVar2 = this.O1;
        if (urbVar2 != null) {
            this.g1.setText(urbVar2.C0);
        }
        K(new utb(this, (byte) 2), j);
        J(this.O1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.f1.b(false, false);
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void T() {
        y66 y66Var;
        byte b = 1;
        bvb bvbVar = this.b1;
        if (bvbVar != null) {
            bvbVar.x(4, true);
        }
        cvb cvbVar = this.g1;
        if (cvbVar != null && (y66Var = cvbVar.Y0) != null) {
            y66Var.v();
            cvbVar.Y0 = null;
        }
        w19 w19Var = new w19((e) new sub(this, (byte) 1), 14, false);
        w19Var.setOnDismissListener(new eub(this, b));
        w19Var.show();
    }

    public final void U(fvb fvbVar, urb urbVar) {
        xz n;
        kvb kvbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (kq7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (kvbVar = this.n) != null && kvbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            an.x3(windowManager, kvbVar, layoutParams);
            windowManager.addView(kvbVar, layoutParams);
            g0();
        }
        this.O1 = urbVar;
        rtb.a(i, urbVar);
        urb urbVar2 = this.O1;
        int i2 = (urbVar2 == null || !urbVar2.K) ? 0 : 1;
        this.S1 = i2;
        this.w0.g = urbVar2 != null && urbVar2.u && i2 == 1;
        if (this.z0 == 0 && (n = kq7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (fvbVar != null) {
            this.J = fvbVar;
            this.N = fvbVar.a;
            rectF.set(fvbVar.c);
            this.K = fvbVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = an.M(100.0f);
            Point point = an.q;
            rectF.set(0.0f, M, point.x, an.M(100.0f) + point.y);
            this.K = an.M(8.0f);
        }
        evb evbVar = this.r;
        evbVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        evbVar.setTranslationX(0.0f);
        evbVar.setTranslationY(0.0f);
        evbVar.b(0.0f);
        evbVar.setScaleX(1.0f);
        evbVar.setScaleY(1.0f);
        this.O = 0.0f;
        an.i2(this.b);
        urb urbVar3 = this.O1;
        if (urbVar3 != null) {
            this.g1.setText(urbVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new utb(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        zr9 zr9Var = this.A1;
        if (zr9Var != null) {
            zr9Var.bringToFront();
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
        u9e u9eVar = this.t1;
        if (u9eVar != null) {
            u9eVar.bringToFront();
        }
        qp8 qp8Var = this.G1;
        if (qp8Var != null) {
            qp8Var.bringToFront();
        }
        ip8 ip8Var = this.I1;
        if (ip8Var != null) {
            ip8Var.bringToFront();
        }
        kp8 kp8Var = this.J1;
        if (kp8Var != null) {
            kp8Var.bringToFront();
        }
        k39 k39Var = this.s1;
        if (k39Var != null) {
            k39Var.bringToFront();
        }
        ve1 ve1Var = this.u1;
        if (ve1Var != null) {
            ve1Var.bringToFront();
        }
    }

    public final void W(urb urbVar, boolean z) {
        urb urbVar2;
        boolean z2;
        if (urbVar == null || this.b1.getWidth() <= 0 || this.b1.getHeight() <= 0) {
            return;
        }
        File file = z ? urbVar.O0 : urbVar.N0;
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
        oje textureView = this.b1.getTextureView();
        if (urbVar.K && !urbVar.u && textureView != null) {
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
        File file2 = urbVar.Q0;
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
                mk4.g(e, true);
            }
        }
        File file3 = urbVar.P0;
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
                mk4.g(e2, true);
            }
        }
        qub qubVar = this.z1;
        if (qubVar != null && qubVar.v0 != null) {
            canvas.save();
            canvas.scale(f, f);
            qub qubVar2 = this.z1;
            qubVar2.m0 = true;
            od8 od8Var = qubVar2.v0;
            od8Var.a = true;
            od8Var.draw(canvas);
            qub qubVar3 = this.z1;
            qubVar3.v0.a = false;
            qubVar3.m0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = urb.w(this.c, "jpg");
        if (z) {
            urbVar2 = urbVar;
            z2 = z;
            Utilities.g.b(new io7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) urbVar2, (byte) 23));
        } else {
            urbVar2 = urbVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                mk4.g(e3, true);
            }
        }
        if (!z2) {
            urbVar2.N0 = w;
        }
        urbVar2.b1 = createScaledBitmap;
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
        ptb ptbVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (ptbVar != null) {
            ptbVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        oz0 oz0Var = oz0.H;
        if (z) {
            ww3 ww3Var = this.i1;
            ww3Var.getClass();
            ww3Var.c(qo6.N0("VideoConvertFail"));
            oz0Var.a();
            i39 i39Var = this.f1.c;
            int i = -this.Y1;
            this.Y1 = i;
            an.F3(i, i39Var, null);
            return;
        }
        cvb cvbVar = this.g1;
        if (cvbVar != null && cvbVar.o()) {
            oz0Var.a();
            ip ipVar = cvbVar.w;
            int i2 = -this.Y1;
            this.Y1 = i2;
            an.F3(i2, ipVar, null);
            cvbVar.e();
            return;
        }
        urb urbVar = this.O1;
        int i3 = this.c;
        byte b = 0;
        if ((urbVar == null || (!urbVar.g && urbVar.J0 == 0)) && (n = kq7.w1(i3).j0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = kq7.w1(i3).s5();
        ua3 ua3Var = this.a;
        boolean z2 = true;
        if (cvbVar != null && !this.O1.D0) {
            CharSequence text = cvbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((hqd[]) spannable.getSpans(0, text.length(), hqd.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new x51(this.n, ua3Var).Q(R.raw.voip_invite, 36, an.S2(qo6.M0(2131744031, null), ord.Rc, 0, new fub(this, (byte) 1), ua3Var)).k(true);
                    int i4 = -this.Y1;
                    this.Y1 = i4;
                    an.F3(i4, cvbVar, null);
                    return;
                }
            }
        }
        urb urbVar2 = this.O1;
        if (urbVar2.g || urbVar2.J0 != 0) {
            urbVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.R != 0) {
            urbVar2.v0 = kq7.w1(i3).n1(this.R);
        }
        bvb bvbVar = this.b1;
        bvbVar.x(3, true);
        ptb ptbVar2 = new ptb(this.b, this.O1.I0, ua3Var);
        ptbVar2.N0(this.O1.E0);
        ptbVar2.M0(this.O1.v0);
        ptbVar2.y1 = this.Q;
        ptbVar2.N1 = new vtb(this, (byte) 15);
        ptbVar2.A0(!this.E0.i());
        ArrayList arrayList = this.M1;
        ptbVar2.J0(arrayList == null ? this.O1.r() : arrayList.size());
        ptbVar2.H0(false);
        CharSequence text2 = cvbVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (sce sceVar : (sce[]) ((Spanned) text2).getSpans(0, text2.length(), sce.class)) {
                if (sceVar != null) {
                    try {
                        TLRPC.User b2 = kq7.w1(i3).b2(Long.valueOf(Long.parseLong(sceVar.getURL())));
                        if (b2 != null && !zfe.D(b2) && zfe.p(b2) != null && !arrayList2.contains(b2)) {
                            arrayList2.add(zfe.p(b2));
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
                        TLObject g2 = kq7.w1(i3).g2(charSequence);
                        if (g2 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) g2;
                            if (!user.bot && !zfe.D(user) && user.id != 777000 && !zfe.B(user) && !arrayList2.contains(charSequence)) {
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
                TLObject g22 = kq7.w1(i3).g2(charSequence2);
                r16 = z4;
                if (g22 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) g22;
                    r16 = z4;
                    if (!user2.bot) {
                        r16 = z4;
                        if (!zfe.D(user2)) {
                            r16 = z4;
                            if (user2.id != 777000) {
                                r16 = z4;
                                if (!zfe.B(user2)) {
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
        ptbVar2.L1 = arrayList2;
        ptbVar2.P1 = new vtb(this, (byte) 16);
        ptbVar2.Q1 = new vtb(this, (byte) 17);
        ptbVar2.M1 = new aub(this, (byte) 11);
        this.u0 = ptbVar2;
        urb urbVar3 = this.O1;
        if (urbVar3.K) {
            if (bvbVar != null && !urbVar3.f0 && this.j0 != 2) {
                urbVar3.e0 = bvbVar.getCurrentPosition();
                vtb vtbVar = new vtb(this, (byte) 18);
                zr9 zr9Var = this.A1;
                View view = this.D1;
                View[] viewArr = new View[3];
                viewArr[0] = bvbVar;
                viewArr[r16] = zr9Var;
                viewArr[2] = view;
                bvbVar.g(vtbVar, viewArr);
            }
            ptb ptbVar3 = this.u0;
            Bitmap bitmap = this.O1.g0;
            utb utbVar = new utb(this, (byte) 27);
            if (bitmap != null) {
                ptbVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            ptbVar3.U1 = bitmapDrawable;
            ptbVar3.V1 = utbVar;
            zt1 zt1Var = ptbVar3.k1;
            if (zt1Var != null) {
                for (View view2 : zt1Var.getViewPages()) {
                    if (view2 instanceof ktb) {
                        ktb ktbVar = (ktb) view2;
                        ktbVar.h(false);
                        ktbVar.f(false);
                    }
                }
            }
        }
        this.u0.setOnDismissListener(new eub(this, b));
        this.u0.show();
    }

    public final void Y(hvb hvbVar) {
        int i = 0;
        RectF rectF = this.L;
        if (hvbVar != null) {
            this.J = hvbVar;
            this.N = hvbVar.a;
            rectF.set(hvbVar.c);
            this.K = hvbVar.b;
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, e38.w1);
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
                    kr2 kr2Var = new kr2(new ColorDrawable(-14540254), mutate);
                    int M = an.M(64.0f);
                    int M2 = an.M(64.0f);
                    kr2Var.e = M;
                    kr2Var.f = M2;
                    this.E0.setCameraThumb(kr2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = ord.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ord.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder X2 = an.X2(qo6.M0(2131746873, null));
                        df dfVar = alertDialog$Builder.a;
                        dfVar.X = X2;
                        alertDialog$Builder.j(qo6.M0(2131746865, null), new aub(this, (byte) 5));
                        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
                        dfVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, e38.v1);
                    this.A2 = true;
                }
            }
            if (this.w2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new utb(this, b));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = s35.a().c;
        gub gubVar = this.D2;
        if (!arrayList.contains(gubVar)) {
            arrayList.add(gubVar);
        }
        int i = this.c;
        e38.f(i).a(this, e38.H5);
        e38.f(i).a(this, e38.e3);
    }

    public final void b0(Runnable runnable) {
        rub rubVar = this.F0;
        if (rubVar == null || rubVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new yob((Object) this, (Object) this.F0.getTextureView().getBitmap(), (Object) runnable, (byte) 7));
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
        evb evbVar = this.r;
        float f = evbVar.a;
        float f2 = evbVar.b;
        evbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new d12(this, f, f2, (byte) 9));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(d93.h);
        this.n2.addListener(new nub(this, (byte) 0));
        this.n2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new pub(this, (byte) 1)).setListener(new oy((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(d93.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        mx3 mx3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            k35 k35Var = this.Q0;
            byte b = 0;
            if (k35Var == null) {
                if (z) {
                    s(false);
                }
                k35Var = this.Q0;
                if (k35Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (k35Var.b0) {
                this.u2 = new wtb(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            z8b z8bVar = this.s2;
            if (z8bVar != null) {
                z8bVar.d();
                this.s2 = null;
            }
            k35 k35Var2 = this.Q0;
            if (k35Var2 == null) {
                if (z) {
                    s(false);
                }
                k35Var2 = this.Q0;
                if (k35Var2 == null) {
                    return;
                }
            }
            k35Var2.O = false;
            if (z && (mx3Var = this.R0) != null) {
                mx3Var.a(false);
            }
            evb evbVar = this.r;
            if (evbVar != null) {
                evbVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.Q0.setImportantForAccessibility(z ? 0 : 4);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            kvb kvbVar = this.n;
            float height = z ? 0.0f : (kvbVar.getHeight() - this.Q0.h()) + (an.n * 2.5f);
            kvbVar.getHeight();
            k35 k35Var3 = this.Q0;
            k35Var3.O = !z;
            this.o2 = this.n2 == null;
            byte b3 = 2;
            if (z) {
                z8b z8bVar2 = new z8b(k35Var3, z8b.p, height);
                this.s2 = z8bVar2;
                z8bVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new j52(this, height, b3));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new bub(this, b));
                this.r2.addListener(new nub(this, b2));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(d93.h);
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
            mk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // a38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xz n;
        if (i == e38.H5) {
            hn9 hn9Var = this.S0;
            if (hn9Var == null || this.Z1) {
                return;
            }
            hn9Var.h();
            return;
        }
        if (i == e38.e3) {
            byte b = this.j0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = kq7.w1(i3).S1().n()) != null && n.a(i3, 1)) {
                    urb urbVar = this.O1;
                    if (urbVar == null || urbVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.R1 && !this.g1.o()) {
                npb S1 = kq7.w1(i3).S1();
                int A = A();
                xz n2 = S1.n();
                if (n2 != null) {
                    if (n2.a(S1.a, A)) {
                        urb urbVar2 = this.O1;
                        if (urbVar2 != null) {
                            if (!urbVar2.g) {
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
        evb evbVar = this.r;
        if (!z) {
            this.P = null;
            this.M = f;
            i();
            evbVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.T.d();
        e38.e().k(e38.l1, 512);
        this.P = Float.valueOf(this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.I = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new bub(this, b));
        this.I.addListener(new dt4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.I.setDuration(250L);
            this.I.setInterpolator(d93.h);
        } else if (f > 0.0f || evbVar.a < an.M(20.0f)) {
            this.I.setDuration(300L);
            this.I.setInterpolator(new fg4((byte) 1));
        } else if (f >= 0.0f || !this.S) {
            this.I.setDuration(400L);
            this.I.setInterpolator(d93.h);
        } else {
            this.I.setDuration(200L);
            this.I.setInterpolator(d93.h);
            this.S = false;
        }
        this.I.start();
    }

    public final void e0(String str) {
        int i;
        qxd qxdVar = this.I0;
        qxdVar.clearAnimation();
        rub rubVar = this.F0;
        if ((rubVar != null && rubVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(qxdVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                qxdVar.setContentDescription(qo6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            qxdVar.setContentDescription(qo6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                qxdVar.setContentDescription(qo6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            qxdVar.setContentDescription(qo6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (qxdVar.n != i) {
            qxdVar.n = i;
            ValueAnimator valueAnimator = qxdVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                qxdVar.r = null;
            }
            qxdVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(qxdVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        np2 np2Var;
        if (z) {
            ns5 ns5Var = this.p1;
            if (ns5Var != null) {
                ns5Var.f(true);
            }
            ns5 ns5Var2 = this.q1;
            if (ns5Var2 != null) {
                ns5Var2.f(true);
            }
            ns5 ns5Var3 = this.o1;
            if (ns5Var3 != null) {
                ns5Var3.f(true);
            }
            ns5 ns5Var4 = this.a1;
            if (ns5Var4 != null) {
                ns5Var4.f(true);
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
        if (z && (np2Var = this.M0) != null && np2Var.e) {
            np2Var.a(false, z2);
        }
        m0(z2);
        iub iubVar = this.U0;
        js5 js5Var = this.Y0;
        js5 js5Var2 = this.X0;
        if (!z2) {
            js5Var2.setAlpha((z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
            js5Var2.setTranslationY((z && this.j0 == 0 && !H()) ? 0.0f : an.M(16.0f));
            js5Var.setAlpha((!z && this.j0 == 0 && H()) ? 0.6f : 0.0f);
            js5Var.setTranslationY((!z && this.j0 == 0 && H()) ? 0.0f : an.M(16.0f));
            iubVar.setAlpha((z || this.j0 != 0 || H()) ? 0.0f : 1.0f);
            iubVar.setTranslationY((z || this.j0 != 0 || H()) ? an.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(js5Var2, (Property<js5, Float>) property, (z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(js5Var2, (Property<js5, Float>) property2, (z && this.j0 == 0 && !H()) ? 0.0f : an.M(16.0f)), ObjectAnimator.ofFloat(js5Var, (Property<js5, Float>) property, (!z && this.j0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(js5Var, (Property<js5, Float>) property2, (!z && this.j0 == 0 && H()) ? 0.0f : an.M(16.0f)), ObjectAnimator.ofFloat(iubVar, (Property<iub, Float>) property, (z || this.j0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(iubVar, (Property<iub, Float>) property2, (z || this.j0 != 0 || H()) ? an.M(16.0f) : 0.0f));
        this.d2.setDuration(260L);
        this.d2.setInterpolator(d93.h);
        this.d2.start();
    }

    public final void f0(boolean z, boolean z2) {
        qj9 qj9Var = this.j1;
        if (qj9Var == null) {
            qj9 qj9Var2 = new qj9(R.raw.media_mute_unmute, an.M(28.0f), an.M(28.0f), true, null);
            this.j1 = qj9Var2;
            qj9Var2.J *= 1.5f;
            qj9Var = qj9Var2;
        }
        this.k1.setAnimation(qj9Var);
        qj9 qj9Var3 = this.j1;
        if (!z2) {
            qj9Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (qj9Var3.e0 > 20) {
                qj9Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
            return;
        }
        int i = qj9Var3.e0;
        if (i == 0 || i >= 43) {
            return;
        }
        qj9Var3.L(43);
        this.j1.start();
    }

    public final void g(Runnable runnable) {
        urb urbVar;
        Runnable runnable2;
        bvb bvbVar;
        sp8 sp8Var = this.F1;
        if (sp8Var == null || (urbVar = this.O1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        urbVar.j |= sp8Var.a();
        urb urbVar2 = this.O1;
        sp8 sp8Var2 = this.F1;
        File file = urbVar2.Z0;
        if (file != null) {
            file.delete();
            urbVar2.Z0 = null;
        }
        v17 savedFilterState = sp8Var2.getSavedFilterState();
        urbVar2.a1 = savedFilterState;
        if (urbVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = sp8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = urbVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, urbVar2.k0 / 2.0f, urbVar2.l0 / 2.0f);
                    matrix.postRotate(-urbVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    urbVar2.n0.preScale(urbVar2.k0 / createBitmap.getWidth(), urbVar2.l0 / createBitmap.getHeight());
                    urbVar2.k0 = createBitmap.getWidth();
                    urbVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = urbVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        urbVar2.Z0.delete();
                    }
                    String k = urb.k(urbVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    urbVar2.Z0 = urb.w(urbVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(urbVar2.Z0));
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new np7((Object) urbVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            urb urbVar3 = this.O1;
            if (urbVar3.K || (bvbVar = this.b1) == null) {
                return;
            }
            bvbVar.set(urbVar3);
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
        zub zubVar = this.l0;
        if (zubVar.getMeasuredWidth() <= 0 || zubVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.O1.Q != 0) {
            matrix.postRotate(-r2, zubVar.getMeasuredWidth() / 2.0f, zubVar.getMeasuredHeight() / 2.0f);
            if ((this.O1.Q / 90) % 2 == 1) {
                matrix.postScale(zubVar.getMeasuredWidth() / zubVar.getMeasuredHeight(), zubVar.getMeasuredHeight() / zubVar.getMeasuredWidth(), zubVar.getMeasuredWidth() / 2.0f, zubVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / zubVar.getMeasuredWidth()) * this.O1.k0, (1.0f / zubVar.getMeasuredHeight()) * this.O1.l0);
        matrix.postConcat(this.O1.n0);
        matrix.postScale(zubVar.getMeasuredWidth() / this.O1.i0, zubVar.getMeasuredHeight() / this.O1.j0);
        this.H1.setTransform(matrix);
        this.H1.invalidate();
    }

    public final void h0(xz xzVar, boolean z) {
        if (this.E2) {
            return;
        }
        tub tubVar = new tub(xzVar.b(), this.c, null, this.b, new sub(this, (byte) 0));
        tubVar.R1 = A();
        tubVar.setOnDismissListener(new hz1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        tubVar.show();
    }

    public final void i() {
        mm8 mm8Var;
        if (this.N) {
            zub zubVar = this.l0;
            float left = zubVar.getLeft();
            float top = zubVar.getTop();
            float measuredWidth = zubVar.getMeasuredWidth();
            float measuredHeight = zubVar.getMeasuredHeight();
            RectF rectF = this.h0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            evb evbVar = this.r;
            rectF.offset(evbVar.getX(), evbVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            an.Z1(f, rectF2, rectF, rectF3);
            zubVar.setAlpha(this.M);
            zubVar.setTranslationX((rectF3.left - zubVar.getLeft()) - evbVar.getX());
            zubVar.setTranslationY((rectF3.top - zubVar.getTop()) - evbVar.getY());
            hvb hvbVar = this.J;
            if (hvbVar != null && (mm8Var = hvbVar.f) != null) {
                mm8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            zubVar.setScaleX(rectF3.width() / zubVar.getMeasuredWidth());
            zubVar.setScaleY(rectF3.height() / zubVar.getMeasuredHeight());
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
            cne cneVar = this.N0;
            if (z2) {
                cneVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(d93.h).withEndAction(new wtb(this, z, (byte) 2)).start();
                return;
            }
            cneVar.clearAnimation();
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
        urb urbVar;
        ImageReceiver photoImage;
        float f;
        if (this.z1 == null || (urbVar = this.O1) == null) {
            return;
        }
        urbVar.f();
        this.O1.j |= this.z1.l0();
        urb urbVar2 = this.O1;
        ArrayList arrayList = urbVar2.T0;
        if (arrayList == null) {
            urbVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        qub qubVar = this.z1;
        urb urbVar3 = this.O1;
        qubVar.k0(urbVar3.T0, false, false, false, false, urbVar3);
        urb urbVar4 = this.O1;
        if (!urbVar4.K) {
            urbVar4.S0 = Utilities.k(this.z1.getLcm(), 7500L, 5000L);
        }
        List<TLRPC.InputDocument> masks = this.z1.getMasks();
        this.O1.U0 = masks != null ? new ArrayList(masks) : null;
        urb urbVar5 = this.O1;
        boolean z = urbVar5.K;
        boolean D = urbVar5.D();
        this.O1.T0 = new ArrayList();
        qub qubVar2 = this.z1;
        urb urbVar6 = this.O1;
        Bitmap k0 = qubVar2.k0(urbVar6.T0, true, false, false, !z, urbVar6);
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
        urb urbVar7 = this.O1;
        urbVar7.P0 = null;
        urbVar7.R0 = null;
        urbVar7.Q0 = null;
        int i = this.c;
        hk4.I(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        urb urbVar8 = this.O1;
        urbVar7.P0 = hk4.M(nz5.W(k0, compressFormat, urbVar8.i0, urbVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        urb urbVar9 = this.O1;
        if (urbVar9.u) {
            File file4 = urbVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                urbVar9 = this.O1;
                urbVar9.Y0 = null;
            }
            long j = urbVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = urbVar9.x0;
                if (drawable == null) {
                    drawable = n39.d(null, i, j, this.g2);
                }
                if (drawable != null) {
                    this.O1.Y0 = urb.w(i, "webp");
                    urb urbVar10 = this.O1;
                    Bitmap createBitmap = Bitmap.createBitmap(urbVar10.i0, urbVar10.j0, Bitmap.Config.ARGB_8888);
                    urb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.Y0));
                        } catch (Exception e2) {
                            mk4.g(e2, true);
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
        urb urbVar11 = this.O1;
        if (urbVar11.u) {
            File file5 = urbVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    mk4.g(e3, true);
                }
                urbVar11 = this.O1;
                urbVar11.X0 = null;
            }
            if (urbVar11.u && urbVar11.K) {
                int i2 = urbVar11.k0;
                int i3 = urbVar11.l0;
                fh7 j0 = this.z1.j0();
                if (j0 != null) {
                    zg7 zg7Var = j0.w0;
                    if (zg7Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((zg7Var.getChildAt(0) instanceof wf2) && (photoImage = ((wf2) zg7Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                        this.O1.X0 = urb.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.X0));
                                    } catch (Exception e4) {
                                        mk4.g(e4, true);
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
            qub qubVar3 = this.z1;
            ArrayList arrayList2 = new ArrayList();
            urb urbVar12 = this.O1;
            int i8 = urbVar12.i0;
            Bitmap k02 = qubVar3.k0(arrayList2, false, true, false, false, urbVar12);
            urb urbVar13 = this.O1;
            hk4.I(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            urb urbVar14 = this.O1;
            urbVar13.R0 = hk4.M(nz5.W(k02, compressFormat2, urbVar14.i0, urbVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.z1.s0.getPainting().E) {
            Bitmap blurBitmap = this.z1.getBlurBitmap();
            urb urbVar15 = this.O1;
            hk4.I(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            urb urbVar16 = this.O1;
            urbVar15.Q0 = hk4.M(nz5.W(blurBitmap, compressFormat3, urbVar16.i0, urbVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        abf abfVar = this.Z0;
        if (abfVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                an.r(runnable);
            }
            utb utbVar = new utb(this, (byte) 29);
            this.i2 = utbVar;
            an.i3(utbVar, 2000L);
            return;
        }
        if (abfVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            abfVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                abfVar.setVisibility(0);
            }
            this.j2.playTogether(ObjectAnimator.ofFloat(abfVar, (Property<abf, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.j2.addListener(new sza((byte) 3, this, z));
            this.j2.start();
            if (z) {
                fub fubVar = new fub(this, (byte) 0);
                this.i2 = fubVar;
                an.i3(fubVar, 2000L);
            }
        }
    }

    public final void k() {
        urb urbVar;
        if (this.z1 == null || (urbVar = this.O1) == null || !urbVar.u) {
            return;
        }
        File file = urbVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                mk4.g(e, true);
            }
            urbVar = this.O1;
            urbVar.W0 = null;
        }
        urbVar.W0 = urb.w(this.c, "webp");
        qub qubVar = this.z1;
        urb urbVar2 = this.O1;
        Bitmap k0 = qubVar.k0(urbVar2.T0, false, false, true, this.S1 != 1, urbVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
            try {
                this.O1.W0.delete();
            } catch (Exception e3) {
                mk4.g(e3, true);
            }
            this.O1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        ptb ptbVar = this.u0;
        if (ptbVar != null) {
            ptbVar.dismiss();
            this.u0 = null;
        }
        ptb ptbVar2 = new ptb(this.b, 86400, this.a);
        ptbVar2.L0();
        ptbVar2.N0(this.C0);
        TLRPC.InputPeer inputPeer = this.B0;
        if (inputPeer == null) {
            inputPeer = this.R != 0 ? kq7.w1(this.c).n1(this.R) : new TLRPC.TL_inputPeerSelf();
        }
        ptbVar2.M0(inputPeer);
        ptbVar2.y1 = this.Q;
        ptbVar2.N1 = new vtb(this, (byte) 19);
        ptbVar2.A0(false);
        ptbVar2.J0(1);
        ptbVar2.H0(false);
        ptbVar2.P1 = new vtb(this, (byte) 20);
        ptbVar2.M1 = new aub(this, (byte) 12);
        this.u0 = ptbVar2;
        ptbVar2.show();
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
        xub xubVar;
        float f2;
        int i2;
        yub yubVar;
        int i3;
        float f3;
        urb urbVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        kp8 kp8Var;
        ip8 ip8Var;
        ImageView imageView2;
        int i6;
        urb urbVar2;
        qub qubVar;
        qub qubVar2;
        int i7 = this.k0;
        if (i7 == i && !z) {
            return;
        }
        cvb cvbVar = this.g1;
        if (i != -1 && cvbVar != null && cvbVar.R1) {
            return;
        }
        this.k0 = i;
        AnimatorSet animatorSet = this.v2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.v2 = null;
        }
        i5b i5bVar = this.t0;
        owd owdVar = this.d1;
        ww3 ww3Var = this.i1;
        et4 et4Var = this.r0;
        ya1 ya1Var = this.n1;
        tj9 tj9Var = this.k1;
        if (i7 != i) {
            if (i == -1) {
                et4Var.setVisibility(0);
                cvbVar.setVisibility(0);
                qub qubVar3 = this.z1;
                if (qubVar3 != null) {
                    qubVar3.w0(null);
                }
                ww3Var.setVisibility(0);
                urb urbVar3 = this.O1;
                if (urbVar3 == null || !urbVar3.u) {
                    ImageView imageView3 = this.m1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                i5bVar.setVisibility(0);
                if (this.S1 == 1) {
                    tj9Var.setVisibility(0);
                    ya1Var.setVisibility(0);
                } else {
                    urb urbVar4 = this.O1;
                    if (urbVar4 != null && !TextUtils.isEmpty(urbVar4.y)) {
                        tj9Var.setVisibility(8);
                        ya1Var.setVisibility(0);
                    }
                }
                owdVar.setVisibility(0);
            }
            if (i == 0 && (qubVar2 = this.z1) != null) {
                qubVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (qubVar = this.z1) != null) {
                qubVar.H0.setLayerType(2, null);
            }
            qub qubVar4 = this.z1;
            if (qubVar4 != null) {
                qubVar4.u1.b(i != 0);
            }
            cvbVar.P.b(i != -1);
            q51.e();
            if (this.F1 != null && i7 == 1) {
                g(null);
            }
            qp8 qp8Var = this.G1;
            if (qp8Var != null) {
                qp8Var.setAllowTouch(false);
            }
            this.o1.f(true);
            kvb kvbVar = this.n;
            bvb bvbVar = this.b1;
            Activity activity = this.b;
            if (i == 3) {
                if (this.v1 == null) {
                    xub xubVar2 = new xub(this, activity, bvbVar);
                    this.v1 = xubVar2;
                    kvbVar.addView(xubVar2.d);
                    kvbVar.addView(this.v1);
                }
                this.v1.setVisibility(0);
                urb urbVar5 = this.O1;
                if (urbVar5 != null) {
                    this.v1.setEntry(urbVar5);
                }
            } else if (i7 == 3) {
                bvbVar.a();
                xub xubVar3 = this.v1;
                if (xubVar3 != null) {
                    xubVar3.a.setCropEditorDrawing(xubVar3);
                    xubVar3.H = true;
                }
            }
            if (i == 4) {
                if (this.w1 == null) {
                    yub yubVar2 = new yub(this, activity, bvbVar);
                    this.w1 = yubVar2;
                    kvbVar.addView(yubVar2.e);
                    kvbVar.addView(this.w1);
                }
                this.w1.setVisibility(0);
            } else if (i7 == 4) {
                bvbVar.a();
                yub yubVar3 = this.w1;
                if (yubVar3 != null) {
                    yubVar3.I = true;
                }
            }
        }
        this.f1.b((i == -1 || i == 2) && this.M > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        sp8 sp8Var = this.F1;
        boolean z4 = sp8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            sp8 sp8Var2 = this.F1;
            this.z2 = sp8Var2;
            FrameLayout toolsView = sp8Var2 != null ? sp8Var2.getToolsView() : null;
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
            if (i7 == 1 && sp8Var != null) {
                this.z2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(sp8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, an.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.F1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.z2 = this.z1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(et4Var, (Property<et4, Float>) property, f));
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
                    arrayList.add(ObjectAnimator.ofFloat(et4Var, (Property<et4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.z1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -an.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property4, an.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -an.M(32.0f)));
                }
                xubVar = this.v1;
                if (xubVar == null) {
                    m83 m83Var = xubVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(m83Var, (Property<m83, Float>) property5, 0.0f, 1.0f));
                        m83 m83Var2 = this.v1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(m83Var2, (Property<m83, Float>) property6, an.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property6, an.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.v1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new bub(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(m83Var, (Property<m83, Float>) property7, 1.0f, 0.0f));
                            m83 m83Var3 = this.v1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(m83Var3, (Property<m83, Float>) property8, f, an.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property8, f, an.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.v1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new bub(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                yubVar = this.w1;
                if (yubVar != null) {
                    m83 m83Var4 = yubVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(m83Var4, (Property<m83, Float>) property9, fArr));
                        m83 m83Var5 = this.w1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = an.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(m83Var5, (Property<m83, Float>) property10, fArr2));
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
                        ofFloat3.addUpdateListener(new bub(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(m83Var4, (Property<m83, Float>) property11, fArr6));
                        m83 m83Var6 = this.w1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = an.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(m83Var6, (Property<m83, Float>) property12, fArr7));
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
                        ofFloat4.addUpdateListener(new bub(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(tj9Var, (Property<tj9, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(ya1Var, (Property<ya1, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((urbVar = this.O1) == null || TextUtils.isEmpty(urbVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(ww3Var, (Property<ww3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.m1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (urbVar2 = this.O1) != null && urbVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.j0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(i5bVar, (Property<i5b, Float>) property13, fArr12));
                        zub zubVar = this.l0;
                        if (i == i4) {
                            zubVar.setPivotY(zubVar.getMeasuredHeight() * 0.2f);
                            i5 = an.M(164.0f);
                        } else if (i == 0) {
                            zubVar.setPivotY(zubVar.getMeasuredHeight() * 0.6f);
                            i5 = an.M(40.0f);
                        } else if (i == 2) {
                            zubVar.setPivotY(f);
                            i5 = owdVar.getContentHeight() + an.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (zubVar.getHeight() - ((int) zubVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(zubVar, (Property<zub, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(zubVar, (Property<zub, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(zubVar, (Property<zub, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        kp8Var = this.J1;
                        if (kp8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(kp8Var, (Property<kp8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        ip8Var = this.I1;
                        if (ip8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(ip8Var, (Property<ip8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(cvbVar, (Property<cvb, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        asb asbVar = this.p0;
                        arrayList.add(ObjectAnimator.ofFloat(asbVar, (Property<asb, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(asbVar, (Property<asb, Float>) property14, (i != -1 || i == 2) ? f5 : an.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.c1;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? an.M(68.0f) : an.M(64.0f) + (-(an.M(12.0f) + cvbVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.n0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - an.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(ya1Var, (Property<ya1, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(tj9Var, (Property<tj9, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(ww3Var, (Property<ww3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.m1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.v0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new pub(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (owdVar != null) {
                            urb urbVar6 = this.O1;
                            boolean z5 = (urbVar6 == null || !urbVar6.v() || !this.O1.t() || i == 2) ? true : i6;
                            if (owdVar.n0 != z5 || !z2) {
                                owdVar.n0 = z5;
                                if (!z2) {
                                    owdVar.m0.g(z5, true);
                                }
                                owdVar.invalidate();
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
                        this.v2.setInterpolator(d93.h);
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
                arrayList.add(ObjectAnimator.ofFloat(tj9Var, (Property<tj9, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(ya1Var, (Property<ya1, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((urbVar = this.O1) == null || TextUtils.isEmpty(urbVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(ww3Var, (Property<ww3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.m1;
                if (imageView != null) {
                }
                byte b2 = this.j0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(i5bVar, (Property<i5b, Float>) property13, fArr122));
                zub zubVar2 = this.l0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(zubVar2, (Property<zub, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(zubVar2, (Property<zub, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                kp8Var = this.J1;
                if (kp8Var != null) {
                }
                ip8Var = this.I1;
                if (ip8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(cvbVar, (Property<cvb, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                asb asbVar2 = this.p0;
                arrayList.add(ObjectAnimator.ofFloat(asbVar2, (Property<asb, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(asbVar2, (Property<asb, Float>) property142, (i != -1 || i == 2) ? f5 : an.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.c1;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? an.M(68.0f) : an.M(64.0f) + (-(an.M(12.0f) + cvbVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.n0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - an.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(ya1Var, (Property<ya1, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(tj9Var, (Property<tj9, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(ww3Var, (Property<ww3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.m1;
                if (imageView2 != null) {
                }
                if (this.v0.c()) {
                }
                if (owdVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        xubVar = this.v1;
        if (xubVar == null) {
        }
        yubVar = this.w1;
        if (yubVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(tj9Var, (Property<tj9, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(ya1Var, (Property<ya1, Float>) property132, ((i != -1 || i == 2) && (this.S1 == i3 || !((urbVar = this.O1) == null || TextUtils.isEmpty(urbVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(ww3Var, (Property<ww3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.m1;
        if (imageView != null) {
        }
        byte b22 = this.j0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(i5bVar, (Property<i5b, Float>) property132, fArr1222));
        zub zubVar22 = this.l0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(zubVar22, (Property<zub, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(zubVar22, (Property<zub, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        kp8Var = this.J1;
        if (kp8Var != null) {
        }
        ip8Var = this.I1;
        if (ip8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(cvbVar, (Property<cvb, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        asb asbVar22 = this.p0;
        arrayList.add(ObjectAnimator.ofFloat(asbVar22, (Property<asb, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(asbVar22, (Property<asb, Float>) property1422, (i != -1 || i == 2) ? f5 : an.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.c1;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? an.M(68.0f) : an.M(64.0f) + (-(an.M(12.0f) + cvbVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.n0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - an.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(ya1Var, (Property<ya1, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(tj9Var, (Property<tj9, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(ww3Var, (Property<ww3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.m1;
        if (imageView2 != null) {
        }
        if (this.v0.c()) {
        }
        if (owdVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.O != 0.0f || this.M < 1.0f || this.G2;
        if (z == this.F2) {
            return;
        }
        bf6 bf6Var = this.H;
        if (bf6Var != null) {
            bf6Var.b(!z);
        }
        this.F2 = z;
    }

    public final void m0(boolean z) {
        rub rubVar;
        byte b = this.j0;
        np2 np2Var = this.M0;
        boolean z2 = false;
        i0(b == 0 && this.S1 == 1 && !np2Var.e && !H(), z);
        avb avbVar = this.E0;
        boolean i = avbVar.i();
        op2 op2Var = this.K0;
        op2Var.setSelected(i);
        c0(this.r0, np2Var == null || !np2Var.e, z);
        c0(this.I0, (this.e2 || this.S1 == -1 || this.j0 != 0 || this.c2 == null || np2Var.e || H()) ? false : true, z);
        c0(this.J0, (this.e2 || this.S1 == -1 || this.j0 != 0 || (rubVar = this.F0) == null || !rubVar.a || np2Var.e || avbVar.i()) ? false : true, z);
        c0(op2Var, (this.e2 || this.S1 == -1 || this.j0 != 0 || np2Var.e) ? false : true, z);
        c0(this.L0, np2Var.e, z);
        this.S0.e(z, avbVar.i() ? avbVar.getFilledProgress() : 0.0f);
        boolean z3 = np2Var.e;
        ns5 ns5Var = this.r1;
        if (z3) {
            ns5Var.y();
        } else {
            ns5Var.f(true);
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
            this.x2 = kq7.g1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add(CallAudioDevice.NAME_AUTO);
            this.y2.add("on");
            float f = kq7.g1().getFloat("frontflash_warmth", 0.9f);
            gt4 gt4Var = this.s;
            gt4Var.o = f;
            gt4Var.n = gt4.f(f);
            gt4Var.g();
            gt4Var.p = kq7.g1().getFloat("frontflash_intensity", 1.0f);
            gt4Var.i();
        }
    }

    public final void n0() {
        qxd qxdVar = this.L0;
        qxdVar.setTranslationX(-0.0f);
        float alpha = (qxdVar.getAlpha() * an.M(46.0f)) + 0.0f;
        rxd rxdVar = this.J0;
        rxdVar.setTranslationX(-alpha);
        float alpha2 = (rxdVar.getAlpha() * an.M(46.0f)) + alpha;
        op2 op2Var = this.K0;
        op2Var.setTranslationX(-alpha2);
        float alpha3 = (op2Var.getAlpha() * an.M(46.0f)) + alpha2;
        qxd qxdVar2 = this.I0;
        qxdVar2.setTranslationX(-alpha3);
        float alpha4 = (qxdVar2.getAlpha() * an.M(46.0f)) + alpha3;
        et4 et4Var = this.r0;
        et4Var.setTranslationX(0.0f);
        fy fyVar = this.M0.a;
        fyVar.setPadding((int) ((et4Var.getAlpha() * an.M(46.0f)) + 0.0f + an.M(8.0f)), 0, (int) (alpha4 + an.M(8.0f)), 0);
        fyVar.invalidate();
    }

    public final void o() {
        rub rubVar = this.F0;
        if (rubVar == null || rubVar.getTextureView() == null) {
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
        qj9 qj9Var = this.l1;
        if (qj9Var != null) {
            int[] iArr = qj9Var.e;
            urb urbVar = this.O1;
            int i = 0;
            if (!z) {
                int i2 = (urbVar == null || !urbVar.y0) ? 0 : iArr[0] - 1;
                qj9Var.J(i2, false, true);
                this.l1.L(i2);
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (urbVar != null && urbVar.y0) {
                i = iArr[0];
            }
            qj9Var.L(i);
            qj9 qj9Var2 = this.l1;
            if (qj9Var2 != null) {
                qj9Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            ptb ptbVar = this.u0;
            if (ptbVar != null) {
                ptbVar.dismiss();
                this.u0 = null;
            }
            urb urbVar = this.O1;
            long j = 0;
            byte b = 0;
            if (urbVar != null && !urbVar.h) {
                if ((this.w && urbVar.g) || urbVar.b != 0) {
                    urbVar.j = false;
                }
                urbVar.i(false);
            }
            this.O1 = null;
            nhe nheVar = this.V;
            bvb bvbVar = this.b1;
            if (nheVar == null || bvbVar == null) {
                if (bvbVar != null && !z) {
                    bvbVar.set(null);
                }
                e(0.0f, z, new utb(this, (byte) 7));
                boolean z2 = this.N;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.f1.b(false, true);
                }
                s35.a().c(this.D2);
                int i = this.c;
                e38.f(i).n(this, e38.H5);
                e38.f(i).n(this, e38.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            rle rleVar = bvbVar.H;
            if (rleVar != null) {
                rleVar.f0();
                bvbVar.H.l0();
                bvbVar.H = null;
            }
            rle rleVar2 = bvbVar.y;
            if (rleVar2 != null) {
                j = rleVar2.S();
                bvbVar.y.f0();
                bvbVar.y.l0();
                bvbVar.y = null;
            }
            rle rleVar3 = bvbVar.e;
            if (rleVar3 != null) {
                j = rleVar3.S();
                bvbVar.e.f0();
                bvbVar.e.l0();
                bvbVar.e = null;
            }
            nheVar.a(Long.valueOf(j), new wtb(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        utb utbVar = new utb(this, (byte) 3);
        qub qubVar = this.z1;
        urb urbVar = this.O1;
        if (qubVar == null || urbVar == null) {
            utbVar.run();
            return;
        }
        urbVar.f();
        boolean l0 = qubVar.l0();
        boolean z = qubVar.s0.getPainting().E;
        Utilities.g.b(new goa(this, qubVar, urbVar.i0, urbVar.j0, urbVar, z, l0, utbVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.F0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.F0 = new rub(this, activity, kq7.g1().getBoolean("stories_camera", false));
        hn9 hn9Var = this.S0;
        if (hn9Var != null) {
            hn9Var.k0 = 0.0f;
            hn9Var.l0.f(true, 0.0f);
        }
        this.F0.recordHevc = !this.E0.i();
        this.F0.setThumbDrawable(z());
        this.F0.initTexture();
        this.F0.setDelegate(new aub(this, b));
        c0(this.J0, this.F0.a && this.j0 == 0, true);
        this.K0.setTranslationX(this.F0.a ? 0.0f : an.M(46.0f));
        this.E0.setCameraView(this.F0);
        if (kq7.g1().getInt("storyhint2", 0) < 1) {
            this.a1.y();
            kq7.g1().edit().putInt("storyhint2", kq7.g1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!qy3.g0(this.F0.getContext()) || !kq7.g1().getBoolean("dualcam", qy3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && kq7.g1().getInt("storydualhint", 0) < 2) {
            this.p1.y();
        }
        ff1 ff1Var = this.G0;
        if (ff1Var == null) {
            ff1Var = new ff1(activity, new vtb(this, (byte) 4));
            this.G0 = ff1Var;
        }
        ff1Var.a(this.F0);
        zba zbaVar = this.H0;
        if (zbaVar != null) {
            avb avbVar = this.E0;
            Object blurRenderNode = avbVar.getBlurRenderNode();
            zbaVar.J = avbVar;
            zbaVar.K = blurRenderNode;
            zbaVar.invalidate();
        }
    }

    public final boolean q0() {
        rub rubVar;
        if ((!this.T1 && !this.U1) || (rubVar = this.F0) == null || !rubVar.isFrontface()) {
            return false;
        }
        int i = this.x2;
        return i == 2 || (i == 1 && this.g2);
    }

    public final void r() {
        urb urbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 != null || (urbVar = this.O1) == null) {
            return;
        }
        boolean z = urbVar.K;
        byte b = 1;
        bvb bvbVar = this.b1;
        byte b2 = 0;
        if (z) {
            bitmap = null;
        } else {
            if (urbVar.Z0 == null) {
                q = bvbVar.getPhotoBitmap();
            } else {
                aub aubVar = new aub(this, (byte) 4);
                Point point = an.q;
                q = urb.q(aubVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.O1.K) {
            oje textureView = bvbVar.getTextureView();
            int orientation = bvbVar.getOrientation();
            urb urbVar2 = this.O1;
            sp8 sp8Var = new sp8(this.b, textureView, bitmap, null, orientation, urbVar2 != null ? urbVar2.a1 : null, null, 0, false, false, this.v0, this.a);
            this.F1 = sp8Var;
            this.r.addView(sp8Var);
            qp8 qp8Var = this.G1;
            if (qp8Var != null) {
                qp8Var.setFilterView(this.F1);
            }
            TextureView myTextureView = this.F1.getMyTextureView();
            this.H1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            bvbVar.o(this.H1, this.F1);
            TextureView textureView2 = this.H1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.H1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            ip8 blurControl = this.F1.getBlurControl();
            this.I1 = blurControl;
            zub zubVar = this.l0;
            if (blurControl != null) {
                zubVar.addView(blurControl);
            }
            kp8 curveControl = this.F1.getCurveControl();
            this.J1 = curveControl;
            if (curveControl != null) {
                zubVar.addView(curveControl);
            }
            V();
            this.F1.getDoneTextView().setOnClickListener(new cub(this, b2));
            this.F1.getCancelTextView().setOnClickListener(new cub(this, b));
            this.F1.getToolsView().setVisibility(8);
            this.F1.getToolsView().setAlpha(0.0f);
            this.F1.getToolsView().setTranslationY(an.M(186.0f));
            this.F1.m0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        k35 k35Var = this.Q0;
        avb avbVar = this.E0;
        if (k35Var != null) {
            boolean z2 = avbVar != null && avbVar.i();
            k35 k35Var2 = this.Q0;
            if (z2 == k35Var2.T) {
                return;
            } else {
                k35Var = k35Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (k35Var != null) {
            v();
        }
        k35 k35Var3 = new k35(this, this.c, this.b, this.a, this.q2, z, !z, avbVar != null && avbVar.i());
        this.Q0 = k35Var3;
        k35Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(avbVar.i());
        this.Q0.setMaxCount(Math.min(10, jp2.b() - avbVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new utb(this, (byte) 16));
        byte b = 2;
        this.Q0.setOnSelectListener(new at2(this, z, b));
        this.Q0.setOnSelectMultipleListener(new qu6(this, b));
        wh6 wh6Var = this.p2;
        if (wh6Var != null) {
            p52 p52Var = this.Q0.e;
            p52Var.B = wh6Var;
            p52Var.k0();
        }
        this.n.addView(this.Q0, tzg.e(-1, -1, e38.D1));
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
        urb urbVar;
        bvb bvbVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        zr9 renderView;
        zub zubVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.z1 != null) {
            return;
        }
        bvb bvbVar2 = this.b1;
        Pair<Integer, Integer> paintSize = bvbVar2.getPaintSize();
        urb urbVar2 = this.O1;
        Bitmap decodeFile = (urbVar2 == null || !(urbVar2.c || urbVar2.g || this.L1 != null) || (file2 = urbVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        urb urbVar3 = this.O1;
        boolean z6 = false;
        if (urbVar3 == null || (!(urbVar3.c || urbVar3.g || this.L1 != null) || (file = urbVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                zub zubVar2 = this.l0;
                int measuredWidth = zubVar2.getMeasuredWidth();
                int measuredHeight = zubVar2.getMeasuredHeight();
                urbVar = this.O1;
                if (urbVar != null || urbVar.M) {
                    bvbVar = bvbVar2;
                    z2 = false;
                } else {
                    bvbVar = bvbVar2;
                    z2 = true;
                }
                File file3 = urbVar != null ? null : urbVar.L;
                if (urbVar == null && urbVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (urbVar != null || urbVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = bvbVar.getOrientation();
                urb urbVar4 = this.O1;
                ArrayList arrayList = urbVar4 != null ? urbVar4.T0 : null;
                l17 l17Var = new l17();
                e30 e30Var = this.w0;
                bvb bvbVar3 = this.b1;
                Activity activity = this.b;
                boolean z7 = z4;
                qub qubVar = new qub(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, urbVar4, measuredWidth, measuredHeight, l17Var, this.v0, this.a, e30Var, bvbVar3);
                this.z1 = qubVar;
                urb urbVar5 = this.O1;
                qubVar.setHasAudio(urbVar5 == null && urbVar5.y != null);
                this.z1.setBlurManager(this.v0);
                this.r.addView(this.z1);
                renderView = this.z1.getRenderView();
                this.A1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    zubVar = zubVar2;
                    zubVar.addView(this.A1);
                } else {
                    zubVar = zubVar2;
                }
                renderInputView = this.z1.getRenderInputView();
                this.B1 = renderInputView;
                if (renderInputView != null) {
                    zubVar.addView(renderInputView);
                }
                textDimView = this.z1.getTextDimView();
                this.C1 = textDimView;
                if (textDimView != null) {
                    zubVar.addView(textDimView);
                }
                entitiesView = this.z1.getEntitiesView();
                this.D1 = entitiesView;
                if (entitiesView != null) {
                    zubVar.addView(entitiesView);
                }
                selectionEntitiesView = this.z1.getSelectionEntitiesView();
                this.E1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    zubVar.addView(selectionEntitiesView);
                }
                V();
                this.z1.setOnDoneButtonClickedListener(new utb(this, (byte) 13));
                this.z1.setOnCancelButtonClickedListener(new utb(this, (byte) 14));
                qub qubVar2 = this.z1;
                qubVar2.v0.setVisibility(0);
                qubVar2.s0.setVisibility(0);
                qubVar2.t0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        zub zubVar22 = this.l0;
        int measuredWidth2 = zubVar22.getMeasuredWidth();
        int measuredHeight2 = zubVar22.getMeasuredHeight();
        urbVar = this.O1;
        if (urbVar != null) {
        }
        bvbVar = bvbVar2;
        z2 = false;
        if (urbVar != null) {
        }
        if (urbVar == null) {
        }
        z3 = false;
        if (urbVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = bvbVar.getOrientation();
        urb urbVar42 = this.O1;
        ArrayList arrayList2 = urbVar42 != null ? urbVar42.T0 : null;
        l17 l17Var2 = new l17();
        e30 e30Var2 = this.w0;
        bvb bvbVar32 = this.b1;
        Activity activity2 = this.b;
        boolean z72 = z4;
        qub qubVar3 = new qub(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, urbVar42, measuredWidth2, measuredHeight2, l17Var2, this.v0, this.a, e30Var2, bvbVar32);
        this.z1 = qubVar3;
        urb urbVar52 = this.O1;
        qubVar3.setHasAudio(urbVar52 == null && urbVar52.y != null);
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
        this.z1.setOnDoneButtonClickedListener(new utb(this, (byte) 13));
        this.z1.setOnCancelButtonClickedListener(new utb(this, (byte) 14));
        qub qubVar22 = this.z1;
        qubVar22.v0.setVisibility(0);
        qubVar22.s0.setVisibility(0);
        qubVar22.t0.setVisibility(0);
    }

    public final void u(boolean z) {
        ff1 ff1Var = this.G0;
        if (ff1Var != null) {
            ff1Var.f = null;
            Utilities.e.a((ag9) ff1Var.h);
            this.G0 = null;
            avb avbVar = this.E0;
            if (avbVar != null) {
                avbVar.c.b(null);
            }
        }
        zba zbaVar = this.H0;
        if (zbaVar != null) {
            zbaVar.J = null;
            zbaVar.K = null;
            zbaVar.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new utb(this, (byte) 9));
                return;
            }
            b0(new utb(this, (byte) 10));
            this.F0.destroy(true, null);
            an.F2(this.F0);
            avb avbVar2 = this.E0;
            if (avbVar2 != null) {
                avbVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        k35 k35Var = this.Q0;
        if (k35Var == null) {
            return;
        }
        this.n.removeView(k35Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        z8b z8bVar = this.s2;
        if (z8bVar != null) {
            z8bVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        sp8 sp8Var = this.F1;
        if (sp8Var == null) {
            return;
        }
        sp8Var.b();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        zub zubVar = this.l0;
        if (textureView != null) {
            zubVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        ip8 ip8Var = this.I1;
        if (ip8Var != null) {
            zubVar.removeView(ip8Var);
            this.I1 = null;
        }
        kp8 kp8Var = this.J1;
        if (kp8Var != null) {
            zubVar.removeView(kp8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        qub qubVar = this.z1;
        if (qubVar != null) {
            qubVar.v0.removeAllViews();
            qub qubVar2 = this.z1;
            ef1 ef1Var = qubVar2.Q1;
            if (ef1Var != null) {
                ef1Var.b.e();
                ff1 ff1Var = ef1Var.c;
                if (ff1Var != null) {
                    ff1Var.e();
                    ef1Var.c = null;
                }
            }
            qubVar2.s0.h();
            qubVar2.v0.setVisibility(8);
            qubVar2.u0.setVisibility(8);
            qubVar2.i0.postRunnable(new w07((byte) 10));
            id8 id8Var = qubVar2.U1;
            if (id8Var != null) {
                id8Var.dismiss();
            }
            er2 er2Var = qubVar2.z1;
            if (er2Var != null) {
                er2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            zr9 zr9Var = this.A1;
            zub zubVar = this.l0;
            if (zr9Var != null) {
                zubVar.removeView(zr9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                zubVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                zubVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                zubVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                zubVar.removeView(view4);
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
