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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class e9b implements fq7 {
    public static e9b K2;
    public String A0;
    public jb9 A1;
    public boolean A2;
    public r2c B0;
    public View B1;
    public n7b B2;
    public h7b C0;
    public View C1;
    public wz2 C2;
    public mk2 D0;
    public View D1;
    public final a8b D2;
    public final t8b E0;
    public View E1;
    public boolean E2;
    public k8b F0;
    public ob8 F1;
    public boolean F2;
    public e09 G0;
    public final mb8 G1;
    public boolean G2;
    public final n36 H;
    public final wt9 H0;
    public TextureView H1;
    public p8b H2;
    public ValueAnimator I;
    public final s0f I0;
    public eb8 I1;
    public float I2;
    public a9b J;
    public final t0f J0;
    public gb8 J1;
    public ValueAnimator J2;
    public float K;
    public final rk2 K0;
    public File K1;
    public final RectF L;
    public final s0f L0;
    public ArrayList L1;
    public float M;
    public final qk2 M0;
    public ArrayList M1;
    public boolean N;
    public final opf N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public s5b O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public av4 Q0;
    public long Q1;
    public long R;
    public mr3 R0;
    public boolean R1;
    public boolean S;
    public final u69 S0;
    public int S1;
    public final ep T;
    public final e61 T0;
    public boolean T1;
    public Runnable U;
    public final c8b U0;
    public boolean U1;
    public ujf V;
    public final bl4 V0;
    public boolean V1;
    public int W;
    public final bl4 W0;
    public boolean W1;
    public int X;
    public final uh5 X0;
    public float X1;
    public int Y;
    public final uh5 Y0;
    public int Y1;
    public boolean Z;
    public final qcg Z0;
    public boolean Z1;
    public final e53 a;
    public boolean a0;
    public final yh5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final u8b b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final sze d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final dpf e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final no8 f1;
    public boolean f2;
    public final RectF g0;
    public final v8b g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final b8b h1;
    public boolean h2;
    private final Path i0;
    public final vq3 i1;
    public Runnable i2;
    public byte j0;
    public n39 j1;
    public AnimatorSet j2;
    public int k0;
    public final p39 k1;
    public l3b k2;
    public final s8b l0;
    public n39 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final d9b n;
    public final LinearLayout n0;
    public final c91 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final yh5 o1;
    public boolean o2;
    public final nia p0;
    public final yh5 p1;
    public g66 p2;
    public final FrameLayout q0;
    public final yh5 q1;
    public mp6 q2;
    public final x8b r;
    public final bl4 r0;
    public final yh5 r1;
    public ValueAnimator r2;
    public final dl4 s;
    public final t1a s0;
    public final oo8 s1;
    public eoa s2;
    public final nka t0;
    public final rcf t1;
    public Boolean t2;
    public j7b u0;
    public sc1 u1;
    public p7b u2;
    public final kn0 v0;
    public q8b v1;
    public AnimatorSet v2;
    public boolean w;
    public final j20 w0;
    public r8b w1;
    public boolean w2;
    public long x;
    public final zf8 x0;
    public final sze x1;
    public int x2;
    public w8b y;
    public boolean y0;
    public final e61 y1;
    public ArrayList y2;
    public long z0;
    public j8b z1;
    public b9b z2;

    /* JADX WARN: Type inference failed for: r3v0, types: [a8b] */
    public e9b(Activity activity, int i) {
        e53 e53Var = new e53();
        this.a = e53Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new ep((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new h7b();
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
        f8b f8bVar = new f8b(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new hv4() { // from class: a8b
            @Override // hv4
            public final void a(ev4 ev4Var, int[] iArr) {
                u69 u69Var = e9b.this.S0;
                if (u69Var != null) {
                    u69Var.h();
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
        pm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        d9b d9bVar = new d9b(this, activity);
        this.n = d9bVar;
        byte b = 7;
        t7b t7bVar = new t7b(this, b);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(d9bVar, t7bVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        dl4 dl4Var = new dl4(activity, windowManager, this.n, layoutParams);
        this.s = dl4Var;
        dl4Var.a(new n8b(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        d9b d9bVar2 = this.n;
        x8b x8bVar = new x8b(this, activity);
        this.r = x8bVar;
        d9bVar2.addView(x8bVar);
        x8b x8bVar2 = this.r;
        s8b s8bVar = new s8b(this, activity);
        this.l0 = s8bVar;
        x8bVar2.addView(s8bVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new kn0(this.l0);
        this.w0 = new j20();
        x8b x8bVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        x8bVar3.addView(frameLayout);
        x8b x8bVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        x8bVar4.addView(frameLayout2);
        x8b x8bVar5 = this.r;
        nia niaVar = new nia(b, activity, this);
        this.p0 = niaVar;
        x8bVar5.addView(niaVar);
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        x8b x8bVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        x8bVar6.addView(frameLayout3);
        w31.a(this.n, new j00((byte) 16));
        t8b t8bVar = new t8b(this, activity, this.v0, this.r, e53Var);
        this.E0 = t8bVar;
        d9b d9bVar3 = this.n;
        Objects.requireNonNull(d9bVar3);
        t8bVar.setCancelGestures(new x7b(d9bVar3, (byte) 0));
        this.E0.setResetState(new n7b(this, (byte) 21));
        this.l0.addView(this.E0, f2i.e(-1, -1, jq7.D1));
        this.E0.setOnClickListener(new v7b(this, (byte) 13));
        s8b s8bVar2 = this.l0;
        boolean z = this.N;
        s8bVar2.setBackgroundColor((z || !z) ? 0 : -14737633);
        s8b s8bVar3 = this.l0;
        float M = pm.M(12.0f);
        jk jkVar = xqf.a;
        s8bVar3.setOutlineProvider(new vqf(0, M));
        this.l0.setClipToOutline(true);
        n7b n7bVar = new n7b(this, (byte) 22);
        mb8 mb8Var = new mb8(activity);
        mb8Var.a = new TextPaint(1);
        mb8Var.b = new TextPaint(1);
        q33 q33Var = q33.h;
        mb8Var.s = new un(mb8Var, 0L, 350L, q33Var);
        mb8Var.M = new xp7(mb8Var, (byte) 28);
        mb8Var.y = n7bVar;
        this.G1 = mb8Var;
        u8b u8bVar = new u8b(this, activity, this.v0, this.w0);
        this.b1 = u8bVar;
        u8bVar.setCollageView(this.E0);
        u8b u8bVar2 = this.b1;
        u8bVar2.w = new n7b(this, (byte) 23);
        byte b2 = 24;
        u8bVar2.setOnTapListener(new n7b(this, b2));
        this.b1.setVisibility(8);
        u8b u8bVar3 = this.b1;
        byte b3 = 25;
        u8bVar3.R = new n7b(this, b3);
        this.l0.addView(u8bVar3, f2i.e(-1, -1, jq7.D1));
        this.l0.addView(this.G1, f2i.e(-1, -1, jq7.D1));
        d9b d9bVar4 = this.n;
        byte b4 = 8;
        v8b v8bVar = new v8b(this, activity, d9bVar4, d9bVar4, this.r, e53Var, this.v0);
        this.g1 = v8bVar;
        v8bVar.setAccount(i);
        this.g1.setUiBlurBitmap(new d7a(b3));
        w31.a(this.p0, new oz(this, b2));
        this.g1.setOnHeightUpdate(new o7b(this, (byte) 14));
        this.g1.setOnPeriodUpdate(new o7b(this, (byte) 5));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new o7b(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new o7b(this, b));
        zf8 zf8Var = new zf8((byte) 17, activity, this);
        this.x0 = zf8Var;
        this.r.addView(zf8Var);
        sze szeVar = new sze(activity, this.r, this.l0, e53Var, this.v0);
        this.d1 = szeVar;
        szeVar.setOnTimelineClick(new n7b(this, (byte) 17));
        this.d1.setOnHeightChange(new n7b(this, (byte) 18));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, f2i.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d1.setTimeHintContainer(this.c1);
        dpf dpfVar = new dpf(activity);
        this.e1 = dpfVar;
        dpfVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, f2i.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, f2i.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, f2i.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        sze szeVar2 = new sze(activity, this.r, this.l0, e53Var, this.v0);
        this.x1 = szeVar2;
        szeVar2.b1 = true;
        szeVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, f2i.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        b8b b8bVar = new b8b(this, activity, e53Var, this.v0);
        this.h1 = b8bVar;
        b8bVar.setVisibility(8);
        this.p0.addView(this.h1, f2i.e(-1, -2, 85));
        bl4 bl4Var = new bl4(activity);
        this.r0 = bl4Var;
        bl4Var.setContentDescription(md6.M0(2131754874, null));
        bl4 bl4Var2 = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        bl4Var2.setScaleType(scaleType);
        this.r0.setImageResource(R.drawable.msg_photo_back);
        bl4 bl4Var3 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bl4Var3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(eve.d0(553648127, 1, -1));
        this.r0.setOnClickListener(new v7b(this, (byte) 2));
        this.m0.addView(this.r0, f2i.e(56, 56, 51));
        this.s.a(this.r0);
        t1a t1aVar = new t1a(activity, i);
        this.s0 = t1aVar;
        t1aVar.a(false, false);
        this.s0.setOnClickListener(new pr8(this, activity, (byte) 28));
        this.m0.addView(this.s0, f2i.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        nka nkaVar = new nka(activity);
        this.t0 = nkaVar;
        nkaVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(pm.o());
        this.t0.l(md6.M0(2131745884, null), false);
        this.t0.getPaint().setShadowLayer(pm.O(1.0f), 0.0f, 1.0f, TLObject.FLAG_30);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(pm.M(144.0f));
        this.m0.addView(this.t0, f2i.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, f2i.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        o7b o7bVar = new o7b(this, b4);
        d9b d9bVar5 = this.n;
        vq3 vq3Var = new vq3(activity);
        vq3Var.x = true;
        vq3Var.y = true;
        vq3Var.h = o7bVar;
        vq3Var.a = i;
        vq3Var.b = d9bVar5;
        vq3Var.setScaleType(scaleType);
        vq3Var.setColorFilter(new PorterDuffColorFilter(-1, mode));
        vq3Var.setBackground(eve.d0(553648127, 1, -1));
        vq3Var.setVisibility(8);
        vq3Var.setAlpha(0.0f);
        vq3Var.setOnClickListener(new af3(vq3Var, (byte) 6));
        vq3Var.f = new qh2(pm.M(18.0f), pm.M(2.0f), -1);
        vq3Var.d();
        this.i1 = vq3Var;
        yh5 yh5Var = new yh5(activity, 1);
        yh5Var.p(1.0f, -71.0f);
        yh5Var.d = 2000L;
        yh5Var.b0 = false;
        yh5Var.L.r(true, false);
        this.o1 = yh5Var;
        yh5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        this.m0.addView(this.o1, f2i.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        p39 p39Var = new p39(activity);
        this.k1 = p39Var;
        p39Var.setScaleType(scaleType);
        p39 p39Var2 = this.k1;
        s5b s5bVar = this.O1;
        p39Var2.setImageResource((s5bVar == null || !s5bVar.Y) ? R.drawable.media_mute : R.drawable.media_unmute);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(eve.d0(553648127, 1, -1));
        this.k1.setOnClickListener(new v7b(this, (byte) 3));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        c91 c91Var = new c91(activity);
        this.n1 = c91Var;
        c91Var.setBackground(eve.d0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new v7b(this, (byte) 4));
        this.n0.addView(this.n1, f2i.r(46, 56, 53));
        this.n0.addView(this.k1, f2i.r(46, 56, 53));
        this.n0.addView(this.i1, f2i.e(46, 56, 53));
        s0f s0fVar = new s0f(activity);
        this.I0 = s0fVar;
        s0fVar.setBackground(eve.d0(553648127, 1, -1));
        this.I0.setOnClickListener(new v7b(this, (byte) 5));
        this.I0.setOnLongClickListener(new lu(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, f2i.e(56, 56, 53));
        t0f t0fVar = new t0f(activity);
        this.J0 = t0fVar;
        t0fVar.setContentDescription(md6.M0(2131754882, null));
        this.J0.setOnClickListener(new v7b(this, (byte) 6));
        boolean g0 = qs3.g0(activity);
        this.J0.setVisibility(g0 ? 0 : 8);
        this.J0.setAlpha(g0 ? 1.0f : 0.0f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, f2i.e(56, 56, 53));
        rk2 rk2Var = new rk2(activity);
        this.K0 = rk2Var;
        rk2Var.setContentDescription(md6.M0(2131754891, null));
        this.K0.setBackground(eve.d0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (mk2) mk2.a().get(6);
        }
        this.K0.setOnClickListener(new v7b(this, (byte) 7));
        this.K0.a(new nk2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, f2i.e(56, 56, 53));
        s0f s0fVar2 = new s0f(activity);
        this.L0 = s0fVar2;
        s0fVar2.setContentDescription(md6.M0(2131754890, null));
        this.L0.setBackground(eve.d0(553648127, 1, -1));
        this.L0.a(new nk2(new mk2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        this.L0.setOnClickListener(new v7b(this, b4));
        this.s.a(this.L0);
        this.m0.addView(this.L0, f2i.e(56, 56, 53));
        qk2 qk2Var = new qk2(activity, this.s);
        this.M0 = qk2Var;
        qk2Var.a.B0(6);
        this.M0.setSelected((mk2) null);
        this.M0.setOnLayoutClick(new o7b(this, (byte) 9));
        this.m0.addView(this.M0, f2i.e(-1, 56, 53));
        yh5 yh5Var2 = new yh5(activity, 1);
        yh5Var2.p(1.0f, -20.0f);
        yh5Var2.d = 5000L;
        yh5Var2.j(true);
        yh5Var2.v(md6.M0(2131744096, null));
        yh5Var2.u0 = new hja(b4);
        this.p1 = yh5Var2;
        yh5Var2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        this.m0.addView(this.p1, f2i.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        yh5 yh5Var3 = new yh5(activity, 2);
        yh5Var3.p(0.0f, 28.0f);
        yh5Var3.d = 5000L;
        yh5Var3.r(true);
        this.q1 = yh5Var3;
        this.m0.addView(yh5Var3, f2i.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        yh5 yh5Var4 = new yh5(activity, 1);
        yh5Var4.p(1.0f, -20.0f);
        yh5Var4.d = 5000L;
        yh5Var4.v(md6.M0(2131744083, null));
        this.r1 = yh5Var4;
        yh5Var4.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        this.m0.addView(this.r1, f2i.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        opf opfVar = new opf(activity);
        Paint paint = new Paint(1);
        opfVar.a = paint;
        Paint paint2 = new Paint(1);
        opfVar.b = paint2;
        opfVar.e = new un(opfVar, 0L, 250L, q33Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        wo woVar = new wo(false, true, true);
        opfVar.c = woVar;
        woVar.n(0.3f, 250L, q33Var);
        woVar.w(pm.M(13.0f));
        woVar.u(-1);
        woVar.x(pm.o());
        woVar.setCallback(opfVar);
        woVar.b = 1;
        opfVar.a(0L, false);
        this.N0 = opfVar;
        i0(false, false);
        this.m0.addView(this.N0, f2i.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        u69 u69Var = new u69(activity);
        this.S0 = u69Var;
        u69Var.setDelegate(f8bVar);
        u69 u69Var2 = this.S0;
        boolean z2 = this.S1 == 1;
        u69Var2.r0 = -1.0f;
        u69Var2.s0 = z2;
        u69Var2.invalidate();
        this.o0.addView(this.S0, f2i.e(-1, 100, 87));
        this.s.a(this.S0);
        this.S0.e(true, this.E0.i() ? this.E0.getFilledProgress() : 0.0f);
        e61 e61Var = new e61(e53Var, activity, true);
        this.T0 = e61Var;
        e61Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(md6.M0(2131748424, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, f2i.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new v7b(this, (byte) 9));
        yh5 yh5Var5 = new yh5(activity, 3);
        yh5Var5.r(true);
        yh5Var5.v(md6.M0(2131744094, null));
        yh5Var5.h = pm.M(320.0f);
        yh5Var5.d = 5000L;
        yh5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = yh5Var5;
        this.o0.addView(yh5Var5, f2i.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        qcg qcgVar = new qcg(activity);
        this.Z0 = qcgVar;
        qcgVar.Q = false;
        qcgVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, f2i.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new t7b(this, (byte) 8));
        qcg qcgVar2 = this.Z0;
        this.X1 = 0.0f;
        qcgVar2.b(false, 0.0f);
        wt9 wt9Var = new wt9(activity, i, new n7b(this, (byte) 20));
        this.H0 = wt9Var;
        wt9Var.c = new o7b(this, (byte) 10);
        this.o0.addView(wt9Var, f2i.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        c8b c8bVar = new c8b(this, activity);
        this.U0 = c8bVar;
        c8bVar.setOnSwitchModeListener(new o7b(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new o7b(this, (byte) 12));
        this.q0.addView(this.U0, f2i.e(-1, 48, 55));
        this.s.a(this.U0);
        bl4 bl4Var4 = new bl4(activity);
        this.V0 = bl4Var4;
        bl4Var4.setContentDescription(md6.M0(2131754747, null));
        this.V0.setImageResource(R.drawable.stream_flip);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(eve.d0(553648127, 1, -1));
        this.q0.addView(this.V0, f2i.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new v7b(this, (byte) 10));
        bl4 bl4Var5 = new bl4(activity);
        this.W0 = bl4Var5;
        bl4Var5.setContentDescription(md6.M0(2131748426, null));
        this.W0.setImageResource(R.drawable.stream_settings);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(eve.d0(553648127, 1, -1));
        this.q0.addView(this.W0, f2i.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new v7b(this, (byte) 11));
        uh5 uh5Var = new uh5(activity);
        this.X0 = uh5Var;
        this.q0.addView(uh5Var, f2i.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        uh5 uh5Var2 = new uh5(activity);
        this.Y0 = uh5Var2;
        uh5Var2.a.t(md6.M0(2131744082, null), false, true);
        uh5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, f2i.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        e61 e61Var2 = new e61(e53Var, activity, true);
        e61Var2.setRoundRadius(24);
        this.y1 = e61Var2;
        e61Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(md6.M0(2131744068, null), false, true);
        this.y1.setOnClickListener(new v7b(this, (byte) 12));
        this.q0.addView(this.y1, f2i.d(-1, 48.0f, jq7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        no8 no8Var = new no8(activity);
        no8Var.b = new ArrayList();
        no8Var.e = true;
        no8Var.h = true;
        View view = new View(activity);
        no8Var.a = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        no8Var.addView(view, f2i.e(-1, -1, jq7.D1));
        no8Var.a(0, R.drawable.media_draw, md6.M0(2131754809, null));
        no8Var.a(2, R.drawable.msg_photo_sticker, md6.M0(2131754751, null));
        no8Var.a(1, R.drawable.msg_photo_text2, md6.M0(2131754802, null));
        no8Var.a(3, R.drawable.media_crop, md6.M0(2131751622, null));
        no8Var.a(4, R.drawable.msg_photo_settings, md6.M0(2131754806, null));
        String M0 = md6.M0(2131745163, null);
        no8Var.d = M0;
        no8Var.e = true;
        mo8 mo8Var = new mo8(no8Var, activity, M0, true);
        no8Var.c = mo8Var;
        mo8Var.setContentDescription(md6.M0(2131745163, null));
        no8Var.addView(no8Var.c, f2i.c(-2.0f, -2));
        no8Var.e();
        this.f1 = no8Var;
        no8Var.setVisibility(8);
        this.f1.setOnClickListener(new o7b(this, (byte) 13));
        this.q0.addView(this.f1, f2i.e(-1, 52, 23));
        rcf rcfVar = new rcf(activity);
        this.t1 = rcfVar;
        rcfVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, f2i.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        oo8 oo8Var = new oo8(activity, i, e53Var);
        this.s1 = oo8Var;
        this.l0.addView(oo8Var, f2i.e(-1, -1, jq7.D1));
        m0(false);
    }

    public static e9b D(Activity activity, int i) {
        e9b e9bVar = K2;
        if (e9bVar != null && (e9bVar.b != activity || e9bVar.c != i)) {
            e9bVar.p(false);
            e9bVar = null;
            K2 = null;
        }
        if (e9bVar != null) {
            return e9bVar;
        }
        e9b e9bVar2 = new e9b(activity, i);
        K2 = e9bVar2;
        return e9bVar2;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = b50.e(context, R.drawable.story_camera);
        int M = pm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new o8b(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        e9b e9bVar = K2;
        if (e9bVar != null) {
            e9bVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        s5b s5bVar = this.O1;
        if (s5bVar != null) {
            return s5bVar.r();
        }
        return 1;
    }

    public final String B() {
        k8b k8bVar = this.F0;
        if (k8bVar == null || k8bVar.getCameraSession() == null) {
            return null;
        }
        if (!this.F0.isFrontface() || this.F0.getCameraSession().hasFlashModes()) {
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        n();
        return (String) this.y2.get(this.x2);
    }

    public final mr3 C() {
        if (this.R0 == null) {
            mr3 mr3Var = new mr3(this.b);
            this.R0 = mr3Var;
            this.o0.addView(mr3Var, f2i.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        k8b k8bVar = this.F0;
        if (k8bVar == null || k8bVar.getCameraSession() == null) {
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
            n39 n39Var = new n39(R.raw.sun_outline, pm.M(28.0f), pm.M(28.0f), true, null);
            this.l1 = n39Var;
            n39Var.h = true;
            s5b s5bVar = this.O1;
            if (s5bVar == null || !s5bVar.y0) {
                n39Var.L(0);
                this.l1.I(0);
            } else {
                n39Var.I(35);
                this.l1.L(36);
            }
            this.l1.d0 = true;
            int u0 = eve.u0(eve.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(eve.d0(553648127, 1, -1));
            this.m1.setOnClickListener(new v7b(this, (byte) 14));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, f2i.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        j8b j8bVar = this.z1;
        if (j8bVar == null) {
            return;
        }
        this.z2 = null;
        j8bVar.getTopLayout().setAlpha(0.0f);
        this.z1.getTopLayout().setTranslationY(-pm.M(16.0f));
        this.z1.getBottomLayout().setAlpha(0.0f);
        this.z1.getBottomLayout().setTranslationY(pm.M(48.0f));
        this.z1.getWeightChooserView().setTranslationX(-pm.M(32.0f));
        this.z1.setVisibility(8);
    }

    public final boolean H() {
        return !this.e2 && (this.E0.i() ? this.E0.getFilledProgress() : 0.0f) >= 1.0f;
    }

    public final boolean I() {
        av4 av4Var;
        if (this.a0 || (av4Var = this.Q0) == null) {
            return false;
        }
        return av4Var.getTranslationY() < ((float) ((this.n.getMeasuredHeight() - ((int) (((float) pm.q.y) * 0.35f))) - (a.getCurrentActionBarHeight() + pm.m)));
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
        s5b s5bVar;
        s5b s5bVar2;
        e61 e61Var;
        nka nkaVar;
        int i2;
        char c;
        float M;
        ImageView imageView;
        s5b s5bVar3;
        s5b s5bVar4;
        s5b s5bVar5;
        s5b s5bVar6;
        k8b k8bVar;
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
        no8 no8Var = this.f1;
        if (no8Var != null) {
            no8Var.b(i == 1, z);
        }
        qk2 qk2Var = this.M0;
        i0(i == 0 && this.S1 == 1 && !qk2Var.e && !H(), z);
        if (i != 1) {
            this.e1.a(z);
        }
        c0(this.r0, !qk2Var.e, z);
        c0(this.I0, (this.e2 || i != 0 || qk2Var.e || this.c2 == null || H()) ? false : true, z);
        boolean z2 = this.e2;
        t8b t8bVar = this.E0;
        c0(this.J0, (z2 || i != 0 || (k8bVar = this.F0) == null || !k8bVar.a || qk2Var.e || t8bVar.i()) ? false : true, true);
        c0(this.K0, (this.e2 || i != 0 || qk2Var.e) ? false : true, z);
        m0(z);
        vq3 vq3Var = this.i1;
        c91 c91Var = this.n1;
        p39 p39Var = this.k1;
        sze szeVar = this.x1;
        sze szeVar2 = this.d1;
        e61 e61Var2 = this.y1;
        nka nkaVar2 = this.t0;
        v8b v8bVar = this.g1;
        uh5 uh5Var = this.Y0;
        uh5 uh5Var2 = this.X0;
        wt9 wt9Var = this.H0;
        u8b u8bVar = this.b1;
        nia niaVar = this.p0;
        c8b c8bVar = this.U0;
        u69 u69Var = this.S0;
        if (!z) {
            k8b k8bVar2 = this.F0;
            if (k8bVar2 != null) {
                k8bVar2.setAlpha(i == 0 ? 1.0f : 0.0f);
            }
            u8bVar.setAlpha(((i != 1 || t8bVar.i()) && i != 2) ? 0.0f : 1.0f);
            t8bVar.setAlpha((i == 0 || (i == 1 && t8bVar.i())) ? 1.0f : 0.0f);
            u69Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            u69Var.setTranslationY(i == 0 ? 0.0f : pm.M(16.0f));
            wt9Var.setAlpha(i == 0 ? 1.0f : 0.0f);
            c8bVar.setAlpha((i != 0 || H()) ? 0.0f : 1.0f);
            c8bVar.setTranslationY((i != 0 || H()) ? pm.M(16.0f) : 0.0f);
            uh5Var2.setAlpha((i == 0 && this.e2 && !H()) ? 1.0f : 0.0f);
            uh5Var.setAlpha((i == 0 && !this.e2 && H()) ? 0.6f : 0.0f);
            niaVar.setAlpha((i == 1 || i == 2) ? 1.0f : 0.0f);
            niaVar.setTranslationY((i == 1 || i == 2) ? 0.0f : pm.M(12.0f));
            v8bVar.setAlpha(i == 2 ? 0.0f : 1.0f);
            p39Var.setAlpha((i == 1 && this.S1 == 1) ? 1.0f : 0.0f);
            c91Var.setAlpha((i != 1 || (this.S1 != 1 && ((s5bVar2 = this.O1) == null || TextUtils.isEmpty(s5bVar2.y)))) ? 0.0f : 1.0f);
            boolean z3 = true;
            vq3Var.setAlpha(i == 1 ? 1.0f : 0.0f);
            ImageView imageView2 = this.m1;
            if (imageView2 != null) {
                imageView2.setAlpha((i == 1 && (s5bVar = this.O1) != null && s5bVar.u) ? 1.0f : 0.0f);
                z3 = true;
            }
            szeVar2.setAlpha(i == z3 ? 1.0f : 0.0f);
            szeVar.setAlpha(i == 2 ? 1.0f : 0.0f);
            nkaVar2.setAlpha((i == z3 || i == 2) ? 1.0f : 0.0f);
            e61Var2.setAlpha(i == 2 ? 1.0f : 0.0f);
            M(b, i);
            return;
        }
        this.m2 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        k8b k8bVar3 = this.F0;
        if (k8bVar3 != null) {
            e61Var = e61Var2;
            nkaVar = nkaVar2;
            i2 = 1;
            arrayList.add(ObjectAnimator.ofFloat(k8bVar3, (Property<k8b, Float>) View.ALPHA, i == 0 ? 1.0f : 0.0f));
        } else {
            e61Var = e61Var2;
            nkaVar = nkaVar2;
            i2 = 1;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i2];
        fArr[0] = ((i != i2 || t8bVar.i()) && i != 2) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(u8bVar, (Property<u8b, Float>) property, fArr));
        float[] fArr2 = new float[i2];
        fArr2[0] = (i == 0 || (i == i2 && t8bVar.i())) ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(t8bVar, (Property<t8b, Float>) property, fArr2));
        float[] fArr3 = new float[i2];
        fArr3[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) property, fArr3));
        Property property2 = View.TRANSLATION_Y;
        float[] fArr4 = new float[i2];
        fArr4[0] = i == 0 ? 0.0f : pm.M(24.0f);
        arrayList.add(ObjectAnimator.ofFloat(u69Var, (Property<u69, Float>) property2, fArr4));
        float[] fArr5 = new float[i2];
        fArr5[0] = i == 0 ? 1.0f : 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(wt9Var, (Property<wt9, Float>) property, fArr5));
        float[] fArr6 = new float[i2];
        fArr6[0] = (i != 0 || H()) ? 0.0f : 1.0f;
        arrayList.add(ObjectAnimator.ofFloat(c8bVar, (Property<c8b, Float>) property, fArr6));
        arrayList.add(ObjectAnimator.ofFloat(c8bVar, (Property<c8b, Float>) property2, (i != 0 || H()) ? pm.M(24.0f) : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(uh5Var2, (Property<uh5, Float>) property, (i == 0 && this.e2 && !H()) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(uh5Var, (Property<uh5, Float>) property, (i == 0 && !this.e2 && H()) ? 0.6f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(niaVar, (Property<nia, Float>) property, ((i == 1 && ((s5bVar6 = this.O1) == null || s5bVar6.J0 == 0)) || i == 2) ? 1.0f : 0.0f));
        if (i == 1 && ((s5bVar5 = this.O1) == null || s5bVar5.J0 == 0)) {
            c = 2;
        } else {
            c = 2;
            if (i != 2) {
                M = pm.M(12.0f);
                arrayList.add(ObjectAnimator.ofFloat(niaVar, (Property<nia, Float>) property2, M));
                arrayList.add(ObjectAnimator.ofFloat(v8bVar, (Property<v8b, Float>) property, i != c ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(nkaVar, (Property<nka, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(e61Var, (Property<e61, Float>) property, i != c ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(szeVar2, (Property<sze, Float>) property, i != 1 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(szeVar, (Property<sze, Float>) property, i != 2 ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) property, (i == 1 || (this.S1 != 1 && ((s5bVar4 = this.O1) == null || TextUtils.isEmpty(s5bVar4.y)))) ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(vq3Var, (Property<vq3, Float>) property, i != 1 ? 1.0f : 0.0f));
                imageView = this.m1;
                if (imageView != null) {
                    arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, (i == 1 && (s5bVar3 = this.O1) != null && s5bVar3.u) ? 1.0f : 0.0f));
                }
                arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<qcg, Float>) property, 0.0f));
                this.m2.playTogether(arrayList);
                this.m2.addListener(new g8b(this, b, i));
                this.m2.setDuration(460L);
                this.m2.setInterpolator(q33.h);
                this.m2.start();
            }
        }
        M = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(niaVar, (Property<nia, Float>) property2, M));
        arrayList.add(ObjectAnimator.ofFloat(v8bVar, (Property<v8b, Float>) property, i != c ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(nkaVar, (Property<nka, Float>) property, (i != 1 || i == c) ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(e61Var, (Property<e61, Float>) property, i != c ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(szeVar2, (Property<sze, Float>) property, i != 1 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(szeVar, (Property<sze, Float>) property, i != 2 ? 1.0f : 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) property, (i == 1 || this.S1 != 1) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) property, (i == 1 || (this.S1 != 1 && ((s5bVar4 = this.O1) == null || TextUtils.isEmpty(s5bVar4.y)))) ? 0.0f : 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(vq3Var, (Property<vq3, Float>) property, i != 1 ? 1.0f : 0.0f));
        imageView = this.m1;
        if (imageView != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(this.Z0, (Property<qcg, Float>) property, 0.0f));
        this.m2.playTogether(arrayList);
        this.m2.addListener(new g8b(this, b, i));
        this.m2.setDuration(460L);
        this.m2.setInterpolator(q33.h);
        this.m2.start();
    }

    public final void K(Runnable runnable, long j) {
        if (this.W1 || this.O1 == null) {
            return;
        }
        l3b l3bVar = this.k2;
        if (l3bVar != null) {
            pm.r(l3bVar);
        }
        this.l2 = true;
        this.W1 = true;
        this.k2 = new l3b(this, runnable, (byte) 22);
        u8b u8bVar = this.b1;
        u8bVar.setAlpha(0.0f);
        u8bVar.setVisibility(0);
        u8bVar.n(this.O1, this.k2, j);
        u8bVar.q(this.O1, false);
        pm.i3(this.k2, 800L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f0, code lost:
    
        if (r0.k == false) goto L142;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L() {
        s5b s5bVar;
        s5b s5bVar2;
        s5b s5bVar3;
        j8b j8bVar;
        s5b s5bVar4;
        j8b j8bVar2;
        j8b j8bVar3;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            v8b v8bVar = this.g1;
            if (v8bVar != null && v8bVar.R1) {
                v8bVar.Q1 = false;
                v8bVar.z(false, false);
                return false;
            }
            if (this.U1) {
                u69 u69Var = this.S0;
                if (u69Var.v0) {
                    u69Var.v0 = false;
                    u69Var.z0 = SystemClock.elapsedRealtime();
                    u69Var.y0 = true;
                    ((f8b) u69Var.a).e(false);
                    u69Var.N.c(false);
                    u69Var.O.c(false);
                    u69Var.P.c(false);
                    u69Var.invalidate();
                    return false;
                }
            } else if (!this.T1 && !v8bVar.p()) {
                b8b b8bVar = this.h1;
                if (b8bVar.Q) {
                    b8bVar.d(false, true);
                    return false;
                }
                av4 av4Var = this.Q0;
                if (av4Var != null) {
                    t7 t7Var = av4Var.K;
                    if (t7Var == null || !t7Var.w()) {
                        d(false);
                        this.q2 = null;
                        return false;
                    }
                    EditTextBoldCursor searchField = t7Var.getSearchField();
                    if (av4Var.w.c()) {
                        pm.x1(searchField);
                        return false;
                    }
                    av4Var.y.G(t7Var.U(true));
                    return false;
                }
                if (this.k0 != 0 || (j8bVar3 = this.z1) == null || !j8bVar3.r0()) {
                    if (this.k0 > -1) {
                        l0(-1, false, true);
                        return false;
                    }
                    byte b = this.j0;
                    t8b t8bVar = this.E0;
                    if (b == 0) {
                        ArrayList arrayList = t8bVar.h;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((uk2) obj).n != null) {
                                t8bVar.b();
                                m0(true);
                                return false;
                            }
                        }
                    }
                    if (this.j0 == 1 && (((s5bVar2 = this.O1) == null || (!s5bVar2.n && !s5bVar2.u)) && !this.y0)) {
                        if (s5bVar2 != null && s5bVar2.g && ((j8bVar2 = this.z1) == null || !j8bVar2.l0())) {
                            s5b s5bVar5 = this.O1;
                            if (!s5bVar5.j) {
                            }
                        }
                        j8b j8bVar4 = this.z1;
                        if (j8bVar4 == null || !j8bVar4.r0()) {
                            if (this.z0 == 0 && (((this.P1 && !t8bVar.i() && (((j8bVar = this.z1) == null || !j8bVar.l0()) && ((s5bVar4 = this.O1) == null || s5bVar4.Z0 == null))) || !this.f1.h) && (((s5bVar3 = this.O1) == null || !s5bVar3.g || (!s5bVar3.n && !s5bVar3.u)) && !this.y0 && (s5bVar3 == null || !s5bVar3.o)))) {
                                J(0, true);
                                return false;
                            }
                            if (this.z0 != 0) {
                                p(true);
                                return false;
                            }
                            e53 e53Var = this.a;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e53Var, this.b);
                            String M0 = md6.M0(2131751328, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            bfVar.X = md6.M0(2131746810, null);
                            s5b s5bVar6 = this.O1;
                            if (s5bVar6 != null && !s5bVar6.g && !s5bVar6.o) {
                                alertDialog$Builder.h(md6.M0(s5bVar6.c ? 2131744032 : 2131743846, null), new t7b(this, (byte) 9));
                            }
                            s5b s5bVar7 = this.O1;
                            alertDialog$Builder.j(md6.M0((s5bVar7 == null || !s5bVar7.c || s5bVar7.g) ? 2131751329 : 2131744065, null), new t7b(this, (byte) 10));
                            alertDialog$Builder.g(md6.M0(2131752532, null), null);
                            bfVar.show();
                            View d = bfVar.d(-1);
                            if (d instanceof TextView) {
                                int i2 = eve.k7;
                                fwe.X((TextView) d, i2, e53Var);
                                km9 W = eve.W(im2.p(eve.u0(i2, e53Var), 51), 6, 6);
                                bwe g = fwe.g(i2, 51);
                                d.setBackground(W);
                                fwe.j(d, W, null, g, e53Var);
                            }
                        }
                    }
                    if (this.j0 != 2 || (s5bVar = this.O1) == null || s5bVar.b0) {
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
        u69 u69Var = this.S0;
        if (i == 0) {
            u(false);
            u69Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        v8b v8bVar = this.g1;
        nia niaVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            niaVar.setVisibility(i2 == 1 ? 0 : 8);
            v8bVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        dpf dpfVar = this.e1;
        u8b u8bVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            niaVar.setVisibility(i2 == 2 ? 0 : 8);
            this.k1.setVisibility(8);
            this.n1.setVisibility(8);
            this.i1.setVisibility(8);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            u8bVar.setVisibility(i2 == 2 ? 0 : 8);
            this.d1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            this.t0.setVisibility(i2 == 2 ? 0 : 8);
            v();
            rcf rcfVar = this.t1;
            rcfVar.setAlpha(0.0f);
            rcfVar.setVisibility(8);
            dpfVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        mb8 mb8Var = this.G1;
        if (i2 == 1) {
            s5b s5bVar = this.O1;
            if (s5bVar == null || !s5bVar.n) {
                t();
                G();
            }
            if (mb8Var != null) {
                mb8Var.setAllowTouch(false);
            }
            u8bVar.x(2, false);
            u8bVar.x(3, false);
            u8bVar.x(4, false);
            u8bVar.x(5, false);
            u8bVar.x(7, false);
            s5b s5bVar2 = this.O1;
            j = 0;
            dpfVar.setVisibility((s5bVar2 == null || s5bVar2.h0 < 30000) ? 8 : 0);
            niaVar.setAlpha(1.0f);
            niaVar.setTranslationY(0.0f);
            s5b s5bVar3 = this.O1;
            v8bVar.setVisibility((s5bVar3 == null || s5bVar3.J0 == 0) ? 0 : 8);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            mr3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            la3 la3Var = C.h;
            if (la3Var != null) {
                pm.r(la3Var);
            }
            la3 la3Var2 = new la3((Object) C, (byte) 19);
            C.h = la3Var2;
            pm.i3(la3Var2, 3500L);
            u69Var.h();
        }
        this.Z1 = false;
        if (mb8Var != null) {
            mb8Var.setAllowTouch(i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1));
        }
        if (v8bVar != null) {
            v8bVar.h0 = i2 != 1;
        }
        if (i2 == 1) {
            int i4 = this.c;
            ut6.e0(i4).E(0);
            ut6.e0(i4).Z0(false, true, false, 0);
            ut6.e0(i4).Z0(false, true, false, 2);
            o3b S1 = rd7.w1(i4).S1();
            if (S1.Q == j) {
                S1.R();
            }
            rd7.w1(i4).S1().T();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x054f  */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(int i, int i2) {
        t8b t8bVar;
        ?? r8;
        CharSequence charSequence;
        int i3;
        int i4;
        SpannableStringBuilder append;
        String str;
        s5b s5bVar;
        boolean z;
        String str2;
        ro8 ro8Var;
        uv5 uv5Var;
        boolean z2;
        s5b s5bVar2;
        p39 p39Var;
        CharSequence charSequence2;
        boolean z3;
        s5b s5bVar3;
        boolean z4;
        dz n;
        s5b s5bVar4;
        xlf textureView;
        s5b s5bVar5;
        t8b t8bVar2 = this.E0;
        if (i2 == 0) {
            a0(false);
            u69 u69Var = this.S0;
            u69Var.setVisibility(0);
            if (u69Var != null) {
                u69Var.g(false);
            }
            this.U0.setVisibility(0);
            qcg qcgVar = this.Z0;
            qcgVar.setVisibility(0);
            qcgVar.setAlpha(0.0f);
            this.N0.a(0L, true);
            s5b s5bVar6 = this.O1;
            if (s5bVar6 != null) {
                s5bVar6.i(false);
                this.O1 = null;
            }
            if (t8bVar2 != null) {
                t8bVar2.b();
                u69Var.e(false, 0.0f);
            }
        }
        if (i == 0) {
            e0(null);
            b0(new n7b(this, (byte) 11));
            mr3 mr3Var = this.R0;
            if (mr3Var != null) {
                mr3Var.setVisibility(8);
            }
            this.a1.f(true);
            yh5 yh5Var = this.p1;
            if (yh5Var != null) {
                yh5Var.f(true);
            }
        }
        sze szeVar = this.d1;
        nia niaVar = this.p0;
        p39 p39Var2 = this.k1;
        no8 no8Var = this.f1;
        u8b u8bVar = this.b1;
        v8b v8bVar = this.g1;
        nka nkaVar = this.t0;
        int i5 = this.c;
        if (i2 == 1 || i == 1) {
            s5b s5bVar7 = i2 == 1 ? this.O1 : null;
            vq3 vq3Var = this.i1;
            vq3Var.setEntry(s5bVar7);
            int i6 = this.S1;
            t8bVar = t8bVar2;
            c91 c91Var = this.n1;
            if (i6 == 1) {
                p39Var2.setVisibility(0);
                s5b s5bVar8 = this.O1;
                f0(s5bVar8 != null && s5bVar8.Y, false);
                c91Var.setVisibility(0);
                u8bVar.x(-9982, false);
                ((bi8) c91Var.c).a(u8bVar.j(), false);
                nkaVar.setRightPadding(pm.M(144.0f));
                r8 = 0;
            } else {
                s5b s5bVar9 = this.O1;
                if (s5bVar9 == null || TextUtils.isEmpty(s5bVar9.y)) {
                    r8 = 0;
                    nkaVar.setRightPadding(pm.M(48.0f));
                } else {
                    p39Var2.setVisibility(8);
                    r8 = 0;
                    c91Var.setVisibility(0);
                    ((bi8) c91Var.c).a(true, false);
                    nkaVar.setRightPadding(pm.M(48.0f));
                }
            }
            vq3Var.setVisibility(r8);
            s5b s5bVar10 = this.O1;
            if (s5bVar10 == null || !s5bVar10.u) {
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                F().setVisibility(r8);
                o0(r8);
            }
            no8Var.setVisibility(r8);
            u8bVar.setVisibility(r8);
            s5b s5bVar11 = this.O1;
            v8bVar.setVisibility(((s5bVar11 == null || s5bVar11.J0 == 0) && this.z0 == 0) ? 0 : 8);
            FrameLayout frameLayout = this.c1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            s5b s5bVar12 = this.O1;
            layoutParams.bottomMargin = pm.M(((s5bVar12 == null || s5bVar12.J0 == 0) && this.z0 == 0) ? 68.0f : 12.0f);
            frameLayout.setLayoutParams(layoutParams);
            niaVar.setVisibility(0);
            niaVar.clearFocus();
            s5b s5bVar13 = this.O1;
            v8bVar.A(s5bVar13 == null ? 86400 : s5bVar13.I0, false);
            v8bVar.setPeriodVisible(!rd7.w1(i5).R3() && ((s5bVar = this.O1) == null || !s5bVar.g));
            s5b s5bVar14 = this.O1;
            v8bVar.setHasRoundVideo((s5bVar14 == null || s5bVar14.o0 == null) ? false : true);
            if (v8bVar == null) {
                charSequence = "";
                i3 = i5;
            } else {
                s5b s5bVar15 = this.O1;
                if (s5bVar15 == null || !s5bVar15.n) {
                    charSequence = "";
                    i3 = i5;
                    v8bVar.v(null, null);
                } else {
                    ylc ylcVar = s5bVar15.q;
                    if (ylcVar instanceof umc) {
                        String r = hif.r(rd7.w1(i5).b2(Long.valueOf(ylcVar.user_id)));
                        s5b s5bVar16 = this.O1;
                        charSequence = "";
                        append = new SpannableStringBuilder(n57.x6()).append((CharSequence) " ").append((CharSequence) r);
                        s5bVar16.p = append;
                        i4 = i5;
                    } else {
                        charSequence = "";
                        i4 = i5;
                        jlb O0 = rd7.w1(i5).O0(Long.valueOf(-pth.n(ylcVar)));
                        CharSequence charSequence3 = O0 == null ? charSequence : O0.title;
                        s5b s5bVar17 = this.O1;
                        append = new SpannableStringBuilder(n57.x6()).append((CharSequence) " ").append(charSequence3);
                        s5bVar17.p = append;
                    }
                    String str3 = this.O1.s;
                    if (TextUtils.isEmpty(str3)) {
                        SpannableString spannableString = new SpannableString(md6.M0(2131744118, null));
                        i3 = i4;
                        spannableString.setSpan(new yk2((byte) 8), 0, spannableString.length(), 33);
                        str = spannableString;
                    } else {
                        i3 = i4;
                        str = str3;
                    }
                    v8bVar.v(append, str);
                }
            }
            s5b s5bVar18 = this.O1;
            boolean z5 = (s5bVar18 != null && s5bVar18.v() && this.O1.t()) ? false : true;
            boolean z6 = szeVar.n0;
            szeVar.n0 = z5;
            szeVar.m0.g(z5, true);
            szeVar.invalidate();
        } else {
            t8bVar = t8bVar2;
            charSequence = "";
            i3 = i5;
        }
        e61 e61Var = this.y1;
        sze szeVar2 = this.x1;
        int i7 = 2;
        if (i2 == 2 || i == 2) {
            z = false;
            nkaVar.setVisibility(0);
            szeVar2.setVisibility(0);
            s5b s5bVar19 = this.O1;
            if (s5bVar19 == null || !s5bVar19.b0) {
                str2 = null;
            } else {
                str2 = null;
                nkaVar.l(md6.M0(2131745886, null), false);
            }
            niaVar.setVisibility(0);
            e61Var.setVisibility(0);
            i7 = 2;
        } else {
            str2 = null;
            z = false;
        }
        if (i2 == i7) {
            nkaVar.l(md6.M0(2131745886, str2), z);
        }
        b8b b8bVar = this.h1;
        if (i2 == 1) {
            this.R1 = z;
            s5b s5bVar20 = this.O1;
            boolean z7 = (s5bVar20 == null || s5bVar20.J0 == 0) ? false : true;
            boolean z8 = s5bVar20 != null && s5bVar20.g;
            String M0 = md6.M0(z8 ? 2131751277 : z7 ? 2131743155 : 2131747786, null);
            boolean z9 = !z7;
            boolean z10 = z8;
            if (TextUtils.equals(M0, no8Var.d) && z9 == no8Var.e) {
                p39Var = p39Var2;
            } else {
                no8Var.removeView(no8Var.c);
                p39Var = p39Var2;
                Context context = no8Var.getContext();
                no8Var.d = M0;
                no8Var.e = z9;
                mo8 mo8Var = new mo8(no8Var, context, M0, z9);
                no8Var.c = mo8Var;
                mo8Var.setContentDescription(M0);
                no8Var.addView(no8Var.c, f2i.c(-2.0f, -2));
                no8Var.e();
            }
            szeVar2.setVisibility(8);
            e61Var.setVisibility(8);
            if (!this.l2) {
                s5b s5bVar21 = this.O1;
                if (s5bVar21 == null || !s5bVar21.u) {
                    u8bVar.set(s5bVar21);
                } else {
                    u8bVar.l(s5bVar21);
                }
            }
            this.l2 = false;
            v8bVar.f.getEditText().setOnPremiumMenuLockClickListener(rd7.w1(i3).q5() ? null : new n7b(this, (byte) 12));
            b8bVar.setVisibility(this.L1 == null ? 8 : 0);
            ArrayList arrayList = this.L1;
            if (arrayList != null) {
                ArrayList arrayList2 = this.N1;
                ArrayList arrayList3 = this.M1;
                b8bVar.d(false, false);
                b8bVar.c = arrayList;
                b8bVar.d = arrayList2;
                b8bVar.e = arrayList3;
                b8bVar.x = new tre(Integer.toString(arrayList.size()), 20.0f, pm.r1("fonts/num.otf"));
                b8bVar.O = new tre(md6.H(',', "HintViewStoriesMultiple", arrayList.size()), 14.0f, null);
                b8bVar.b.j3.O(false);
                b8bVar.setSelected(this.L1.indexOf(this.O1));
            }
            szeVar.setMaxCount((z7 || z10 || this.L1 != null || ((s5bVar5 = this.O1) != null && (s5bVar5.v() || !this.O1.K))) ? 1 : 3);
            if (i != 2) {
                s5b s5bVar22 = this.O1;
                if (s5bVar22 == null || !(s5bVar22.c || s5bVar22.g || this.y0)) {
                    v8bVar.c0 = true;
                    charSequence2 = charSequence;
                    v8bVar.f.setText(charSequence2);
                    s5b s5bVar23 = this.O1;
                    no8Var.d(4, s5bVar23 != null || ((!s5bVar23.u || s5bVar23.K) && !s5bVar23.v()));
                    boolean z11 = i21.a;
                    no8Var.d(3, false);
                    if (!this.R1 && !v8bVar.o()) {
                        o3b S1 = rd7.w1(i3).S1();
                        int A = A();
                        n = S1.n();
                        if (n != null || !n.a(S1.a, A) || ((s5bVar4 = this.O1) != null && (s5bVar4.g || s5bVar4.J0 != 0))) {
                            z3 = true;
                            no8Var.setShareEnabled(z3);
                            s5b s5bVar24 = this.O1;
                            p39Var.setImageResource((s5bVar24 == null && s5bVar24.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                            u8bVar.setVisibility(0);
                            szeVar.setVisibility(0);
                            nkaVar.setVisibility(0);
                            nkaVar.setTranslationX(0.0f);
                            s5bVar3 = this.O1;
                            if (s5bVar3 == null) {
                                if (s5bVar3.J0 != 0) {
                                    nkaVar.l(charSequence2, false);
                                } else if (s5bVar3.g) {
                                    nkaVar.l(md6.M0(2131745885, null), false);
                                    uv5Var = null;
                                    ro8Var = u8bVar;
                                    z2 = true;
                                } else if (s5bVar3.u) {
                                    nkaVar.l(md6.M0(2131745883, null), false);
                                } else if (s5bVar3.n) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    int i8 = i3;
                                    zd0 zd0Var = new zd0(32.0f, i8, nkaVar);
                                    nkaVar.setTranslationX(-pm.M(6.0f));
                                    SpannableString spannableString2 = new SpannableString("a");
                                    spannableString2.setSpan(zd0Var, 0, 1, 33);
                                    if (this.O1.q instanceof umc) {
                                        w8d b2 = rd7.w1(i8).b2(Long.valueOf(this.O1.q.user_id));
                                        zd0Var.e(b2);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append((CharSequence) hif.r(b2));
                                        ro8Var = u8bVar;
                                    } else {
                                        ro8Var = u8bVar;
                                        jlb O02 = rd7.w1(i8).O0(Long.valueOf(-pth.n(this.O1.q)));
                                        zd0Var.b(O02);
                                        spannableStringBuilder.append((CharSequence) spannableString2).append((CharSequence) "  ");
                                        spannableStringBuilder.append(O02 != null ? O02.title : charSequence2);
                                    }
                                    nkaVar.l(spannableStringBuilder, false);
                                    uv5Var = null;
                                    z2 = true;
                                } else {
                                    z4 = false;
                                }
                                ro8Var = u8bVar;
                                uv5Var = null;
                                z2 = true;
                            } else {
                                z4 = false;
                            }
                            ro8Var = u8bVar;
                            uv5Var = null;
                            nkaVar.l(md6.M0(2131745884, null), z4);
                            z2 = true;
                        }
                    }
                    z3 = false;
                    no8Var.setShareEnabled(z3);
                    s5b s5bVar242 = this.O1;
                    p39Var.setImageResource((s5bVar242 == null && s5bVar242.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                    u8bVar.setVisibility(0);
                    szeVar.setVisibility(0);
                    nkaVar.setVisibility(0);
                    nkaVar.setTranslationX(0.0f);
                    s5bVar3 = this.O1;
                    if (s5bVar3 == null) {
                    }
                    ro8Var = u8bVar;
                    uv5Var = null;
                    nkaVar.l(md6.M0(2131745884, null), z4);
                    z2 = true;
                } else {
                    if (s5bVar22.P0 != null) {
                        y();
                        t();
                        G();
                    }
                    s5b s5bVar25 = this.O1;
                    if (s5bVar25.K && s5bVar25.a1 != null && (textureView = u8bVar.getTextureView()) != null) {
                        textureView.setDelegate(new t7b(this, (byte) 2));
                    }
                    v8bVar.setText(this.O1.C0);
                }
            }
            charSequence2 = charSequence;
            s5b s5bVar232 = this.O1;
            no8Var.d(4, s5bVar232 != null || ((!s5bVar232.u || s5bVar232.K) && !s5bVar232.v()));
            boolean z112 = i21.a;
            no8Var.d(3, false);
            if (!this.R1) {
                o3b S12 = rd7.w1(i3).S1();
                int A2 = A();
                n = S12.n();
                if (n != null) {
                }
                z3 = true;
                no8Var.setShareEnabled(z3);
                s5b s5bVar2422 = this.O1;
                p39Var.setImageResource((s5bVar2422 == null && s5bVar2422.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
                u8bVar.setVisibility(0);
                szeVar.setVisibility(0);
                nkaVar.setVisibility(0);
                nkaVar.setTranslationX(0.0f);
                s5bVar3 = this.O1;
                if (s5bVar3 == null) {
                }
                ro8Var = u8bVar;
                uv5Var = null;
                nkaVar.l(md6.M0(2131745884, null), z4);
                z2 = true;
            }
            z3 = false;
            no8Var.setShareEnabled(z3);
            s5b s5bVar24222 = this.O1;
            p39Var.setImageResource((s5bVar24222 == null && s5bVar24222.Y) ? R.drawable.media_unmute : R.drawable.media_mute);
            u8bVar.setVisibility(0);
            szeVar.setVisibility(0);
            nkaVar.setVisibility(0);
            nkaVar.setTranslationX(0.0f);
            s5bVar3 = this.O1;
            if (s5bVar3 == null) {
            }
            ro8Var = u8bVar;
            uv5Var = null;
            nkaVar.l(md6.M0(2131745884, null), z4);
            z2 = true;
        } else {
            ro8Var = u8bVar;
            uv5Var = null;
            z2 = true;
        }
        if (i == z2) {
            uv5 uv5Var2 = v8bVar.Y0;
            if (uv5Var2 != null) {
                uv5Var2.v();
                v8bVar.Y0 = uv5Var;
            }
            this.o1.f(z2);
            if (b8bVar.Q) {
                b8bVar.d(false, z2);
            }
        }
        if (i2 == 2 && (s5bVar2 = this.O1) != null) {
            long j = s5bVar2.e0;
            if (j < 0) {
                s5bVar2.e0 = 0L;
                j = 0;
            }
            this.Q1 = j;
            long duration = ro8Var.getDuration() < 100 ? this.O1.h0 : ro8Var.getDuration();
            s5b s5bVar26 = this.O1;
            if (s5bVar26.h0 <= 0) {
                s5bVar26.h0 = duration;
            }
            File file = s5bVar26.Z0;
            if (file == null) {
                file = s5bVar26.L;
            }
            String absolutePath = file.getAbsolutePath();
            s5b s5bVar27 = this.O1;
            this.x1.u(false, absolutePath, s5bVar27.h0, s5bVar27.P);
            s5b s5bVar28 = this.O1;
            float f = duration;
            long j2 = (long) (s5bVar28.Z * f);
            long j3 = (long) (s5bVar28.a0 * f);
            szeVar2.d1 = j2;
            szeVar2.e1 = j3;
            mze mzeVar = szeVar2.h;
            if (mzeVar != null) {
                mzeVar.a(true);
            }
            kxa kxaVar = new kxa(this, (byte) 3);
            szeVar2.setDelegate(new dk8(kxaVar, (byte) 24));
            float max = (this.Q1 / Math.max(1L, duration)) * 0.96f;
            szeVar2.setVideoLeft(max);
            szeVar2.setVideoRight(0.04f + max);
            kxaVar.a(Boolean.TRUE, Float.valueOf(max));
        }
        mb8 mb8Var = this.G1;
        if (mb8Var != null) {
            mb8Var.setAllowTouch(false);
        }
        yh5 yh5Var2 = this.q1;
        if (yh5Var2 != null) {
            yh5Var2.f(true);
        }
        w31.e();
        if (v8bVar != null) {
            fc1 fc1Var = v8bVar.f;
            fc1Var.l();
            fc1Var.m(true);
            v8bVar.h0 = true;
        }
        if (ro8Var != null) {
            ro8Var.x(8, i2 != 1);
        }
        j8b j8bVar = this.z1;
        if (j8bVar != null) {
            j8bVar.setCoverPreview(i2 != 1);
        }
        yh5 yh5Var3 = this.r1;
        if (yh5Var3 != null) {
            yh5Var3.f(true);
        }
        t8bVar.setPreview(i2 == 1 && t8bVar.i());
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            s8b s8bVar = this.l0;
            s8bVar.setAlpha(1.0f);
            s8bVar.setTranslationX(0.0f);
            s8bVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        n7b n7bVar = this.B2;
        if (n7bVar != null) {
            n7bVar.run();
            this.B2 = null;
        } else {
            P();
        }
        s5b s5bVar = this.O1;
        if (s5bVar != null) {
            if (s5bVar.n) {
                t();
                G();
                r();
            } else if (s5bVar.u) {
                if (s5bVar.K) {
                    this.b1.t(s5bVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        hb9 hb9Var;
        boolean z = false;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a0(false);
            } else {
                this.B2 = new n7b(this, (byte) 8);
            }
        }
        v8b v8bVar = this.g1;
        if (v8bVar != null) {
            v8bVar.f.v();
        }
        u69 u69Var = this.S0;
        if (u69Var != null) {
            u69Var.h();
        }
        byte b = 1;
        oo8 oo8Var = this.s1;
        if (oo8Var != null) {
            o3b S1 = rd7.w1(oo8Var.a).S1();
            nmc nmcVar = (nmc) S1.i.f(yhf.h(S1.a).n);
            oo8Var.b = S1.b.m() + (nmcVar != null ? nmcVar.stories.size() : 0) + 1;
            oo8Var.c.invalidate();
        }
        j8b j8bVar = this.z1;
        if (j8bVar != null && (hb9Var = j8bVar.s0.d) != null) {
            hb9Var.postRunnable(hb9Var.x);
        }
        u8b u8bVar = this.b1;
        if (u8bVar != null) {
            u8bVar.x(0, false);
        }
        rr3 rr3Var = rd7.w1(this.c).S1().w;
        if (rr3Var.c || rr3Var.d) {
            return;
        }
        rr3Var.d = true;
        nr3 nr3Var = new nr3(rr3Var, b);
        hg7 c0 = hg7.c0(rr3Var.a);
        c0.a.b(new xa7((Object) c0, z, (Object) nr3Var, (byte) 18));
    }

    public final void Q(int i, int i2) {
        j8b j8bVar;
        q8b q8bVar;
        r8b r8bVar;
        j8b j8bVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (j8bVar2 = this.z1) != null) {
            j8bVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (j8bVar = this.z1) != null) {
            j8bVar.H0.setLayerType(0, null);
        }
        mb8 mb8Var = this.G1;
        if (mb8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z = false;
            }
            mb8Var.setAllowTouch(z);
        }
        if (i2 == 3) {
            q8b q8bVar2 = this.v1;
            if (q8bVar2 != null) {
                q8bVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (q8bVar = this.v1) != null) {
            q8bVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            q8b q8bVar3 = this.v1;
            q8bVar3.y = null;
            o23 o23Var = q8bVar3.f;
            o23Var.P = null;
            o23Var.d = null;
            o23Var.N = false;
            q8bVar3.d.setVisibility(8);
            q8bVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            r8b r8bVar2 = this.w1;
            if (r8bVar2 != null) {
                r8bVar2.setAppearProgress(1.0f);
                return;
            }
            return;
        }
        if (i != 4 || (r8bVar = this.w1) == null) {
            return;
        }
        r8bVar.setVisibility(8);
        this.w1.setAppearProgress(0.0f);
        r8b r8bVar3 = this.w1;
        r8bVar3.b = null;
        o23 o23Var2 = r8bVar3.h;
        o23Var2.P = null;
        o23Var2.d = null;
        o23Var2.N = false;
        r8bVar3.e.setVisibility(8);
        r8bVar3.setVisibility(8);
    }

    public final void R(z8b z8bVar) {
        dz n;
        d9b d9bVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (rd7.w1(i).B2()) {
            kzg.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (d9bVar = this.n) != null && d9bVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pm.x3(windowManager, d9bVar, layoutParams);
            windowManager.addView(d9bVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = rd7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (z8bVar != null) {
            this.J = z8bVar;
            this.N = z8bVar.a;
            rectF.set(z8bVar.c);
            this.K = z8bVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = pm.M(100.0f);
            Point point = pm.q;
            rectF.set(0.0f, M, point.x, pm.M(100.0f) + point.y);
            this.K = pm.M(8.0f);
        }
        x8b x8bVar = this.r;
        x8bVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        x8bVar.setTranslationX(0.0f);
        x8bVar.setTranslationY(0.0f);
        x8bVar.b(0.0f);
        x8bVar.setScaleX(1.0f);
        x8bVar.setScaleY(1.0f);
        this.O = 0.0f;
        pm.i2(this.b);
        e(1.0f, true, new n7b(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(y8b y8bVar, s5b s5bVar, long j) {
        View view;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (rd7.w1(i).B2()) {
            kzg.b(i);
            return;
        }
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pm.x3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.O1 = s5bVar;
        this.S1 = s5bVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (y8bVar != null) {
            this.J = y8bVar;
            this.N = y8bVar.a;
            rectF.set(y8bVar.c);
            this.K = y8bVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = pm.M(100.0f);
            Point point = pm.q;
            rectF.set(0.0f, M, point.x, pm.M(100.0f) + point.y);
            this.K = pm.M(8.0f);
        }
        x8b x8bVar = this.r;
        x8bVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        x8bVar.setTranslationX(0.0f);
        x8bVar.setTranslationY(0.0f);
        x8bVar.b(0.0f);
        x8bVar.setScaleX(1.0f);
        x8bVar.setScaleY(1.0f);
        this.O = 0.0f;
        pm.i2(this.b);
        s5b s5bVar2 = this.O1;
        if (s5bVar2 != null) {
            this.g1.setText(s5bVar2.C0);
        }
        K(new n7b(this, (byte) 2), j);
        J(this.O1.b0 ? 2 : 1, false);
        l0(-1, false, false);
        this.f1.b(false, false);
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void T() {
        uv5 uv5Var;
        byte b = 1;
        u8b u8bVar = this.b1;
        if (u8bVar != null) {
            u8bVar.x(4, true);
        }
        v8b v8bVar = this.g1;
        if (v8bVar != null && (uv5Var = v8bVar.Y0) != null) {
            uv5Var.v();
            v8bVar.Y0 = null;
        }
        gn8 gn8Var = new gn8((e) new l8b(this, (byte) 1), 14, false);
        gn8Var.setOnDismissListener(new y7b(this, b));
        gn8Var.show();
    }

    public final void U(y8b y8bVar, s5b s5bVar) {
        dz n;
        d9b d9bVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (rd7.w1(i).B2()) {
            kzg.b(i);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (d9bVar = this.n) != null && d9bVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pm.x3(windowManager, d9bVar, layoutParams);
            windowManager.addView(d9bVar, layoutParams);
            g0();
        }
        this.O1 = s5bVar;
        la1.a(i, s5bVar);
        s5b s5bVar2 = this.O1;
        int i2 = (s5bVar2 == null || !s5bVar2.K) ? 0 : 1;
        this.S1 = i2;
        this.w0.g = s5bVar2 != null && s5bVar2.u && i2 == 1;
        if (this.z0 == 0 && (n = rd7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (y8bVar != null) {
            this.J = y8bVar;
            this.N = y8bVar.a;
            rectF.set(y8bVar.c);
            this.K = y8bVar.b;
            this.J.e();
        } else {
            this.N = false;
            float M = pm.M(100.0f);
            Point point = pm.q;
            rectF.set(0.0f, M, point.x, pm.M(100.0f) + point.y);
            this.K = pm.M(8.0f);
        }
        x8b x8bVar = this.r;
        x8bVar.c();
        boolean z = this.N;
        this.l0.setBackgroundColor((z || !z) ? 0 : -14737633);
        x8bVar.setTranslationX(0.0f);
        x8bVar.setTranslationY(0.0f);
        x8bVar.b(0.0f);
        x8bVar.setScaleX(1.0f);
        x8bVar.setScaleY(1.0f);
        this.O = 0.0f;
        pm.i2(this.b);
        s5b s5bVar3 = this.O1;
        if (s5bVar3 != null) {
            this.g1.setText(s5bVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new n7b(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        jb9 jb9Var = this.A1;
        if (jb9Var != null) {
            jb9Var.bringToFront();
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
        rcf rcfVar = this.t1;
        if (rcfVar != null) {
            rcfVar.bringToFront();
        }
        mb8 mb8Var = this.G1;
        if (mb8Var != null) {
            mb8Var.bringToFront();
        }
        eb8 eb8Var = this.I1;
        if (eb8Var != null) {
            eb8Var.bringToFront();
        }
        gb8 gb8Var = this.J1;
        if (gb8Var != null) {
            gb8Var.bringToFront();
        }
        oo8 oo8Var = this.s1;
        if (oo8Var != null) {
            oo8Var.bringToFront();
        }
        sc1 sc1Var = this.u1;
        if (sc1Var != null) {
            sc1Var.bringToFront();
        }
    }

    public final void W(s5b s5bVar, boolean z) {
        s5b s5bVar2;
        boolean z2;
        if (s5bVar == null || this.b1.getWidth() <= 0 || this.b1.getHeight() <= 0) {
            return;
        }
        File file = z ? s5bVar.O0 : s5bVar.N0;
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
        pm.n0 = true;
        view.draw(canvas);
        pm.n0 = false;
        canvas.restore();
        Paint paint = new Paint(2);
        xlf textureView = this.b1.getTextureView();
        if (s5bVar.K && !s5bVar.u && textureView != null) {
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
        File file2 = s5bVar.Q0;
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
                xc4.g(e, true);
            }
        }
        File file3 = s5bVar.P0;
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
                xc4.g(e2, true);
            }
        }
        j8b j8bVar = this.z1;
        if (j8bVar != null && j8bVar.v0 != null) {
            canvas.save();
            canvas.scale(f, f);
            j8b j8bVar2 = this.z1;
            j8bVar2.m0 = true;
            m08 m08Var = j8bVar2.v0;
            m08Var.a = true;
            m08Var.draw(canvas);
            j8b j8bVar3 = this.z1;
            j8bVar3.v0.a = false;
            j8bVar3.m0 = false;
            canvas.restore();
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
        File w = s5b.w(this.c, "jpg");
        if (z) {
            s5bVar2 = s5bVar;
            z2 = z;
            Utilities.g.b(new fb7((Object) this, (Object) createBitmap, z2, (Object) w, (Object) s5bVar2, (byte) 23));
        } else {
            s5bVar2 = s5bVar;
            z2 = z;
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, z2 ? 95 : 99, new FileOutputStream(w));
            } catch (Exception e3) {
                xc4.g(e3, true);
            }
        }
        if (!z2) {
            s5bVar2.N0 = w;
        }
        s5bVar2.b1 = createScaledBitmap;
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
        dz n;
        ?? r16;
        j7b j7bVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (j7bVar != null) {
            j7bVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        yx0 yx0Var = yx0.H;
        if (z) {
            vq3 vq3Var = this.i1;
            vq3Var.getClass();
            vq3Var.c(md6.N0("VideoConvertFail"));
            yx0Var.a();
            mo8 mo8Var = this.f1.c;
            int i = -this.Y1;
            this.Y1 = i;
            pm.F3(i, mo8Var, null);
            return;
        }
        v8b v8bVar = this.g1;
        if (v8bVar != null && v8bVar.o()) {
            yx0Var.a();
            xo xoVar = v8bVar.w;
            int i2 = -this.Y1;
            this.Y1 = i2;
            pm.F3(i2, xoVar, null);
            v8bVar.e();
            return;
        }
        s5b s5bVar = this.O1;
        int i3 = this.c;
        byte b = 0;
        if ((s5bVar == null || (!s5bVar.g && s5bVar.J0 == 0)) && (n = rd7.w1(i3).j0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = rd7.w1(i3).q5();
        e53 e53Var = this.a;
        boolean z2 = true;
        if (v8bVar != null && !this.O1.D0) {
            CharSequence text = v8bVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((vte[]) spannable.getSpans(0, text.length(), vte.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new d41(this.n, e53Var).Q(R.raw.voip_invite, 36, pm.S2(md6.M0(2131743942, null), eve.Rc, 0, new z7b(this, (byte) 1), e53Var)).k(true);
                    int i4 = -this.Y1;
                    this.Y1 = i4;
                    pm.F3(i4, v8bVar, null);
                    return;
                }
            }
        }
        s5b s5bVar2 = this.O1;
        if (s5bVar2.g || s5bVar2.J0 != 0) {
            s5bVar2.l = false;
            g(null);
            p0();
            return;
        }
        if (this.R != 0) {
            s5bVar2.v0 = rd7.w1(i3).n1(this.R);
        }
        u8b u8bVar = this.b1;
        u8bVar.x(3, true);
        j7b j7bVar2 = new j7b(this.b, this.O1.I0, e53Var);
        j7bVar2.N0(this.O1.E0);
        j7bVar2.M0(this.O1.v0);
        j7bVar2.y1 = this.Q;
        j7bVar2.N1 = new o7b(this, (byte) 15);
        j7bVar2.A0(!this.E0.i());
        ArrayList arrayList = this.M1;
        j7bVar2.J0(arrayList == null ? this.O1.r() : arrayList.size());
        j7bVar2.H0(false);
        CharSequence text2 = v8bVar.getText();
        ArrayList arrayList2 = new ArrayList();
        if (text2 instanceof Spanned) {
            for (gff gffVar : (gff[]) ((Spanned) text2).getSpans(0, text2.length(), gff.class)) {
                if (gffVar != null) {
                    try {
                        w8d b2 = rd7.w1(i3).b2(Long.valueOf(Long.parseLong(gffVar.getURL())));
                        if (b2 != null && !hif.D(b2) && hif.p(b2) != null && !arrayList2.contains(b2)) {
                            arrayList2.add(hif.p(b2));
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
                        TLObject g2 = rd7.w1(i3).g2(charSequence);
                        if (g2 instanceof w8d) {
                            w8d w8dVar = (w8d) g2;
                            if (!w8dVar.bot && !hif.D(w8dVar) && w8dVar.id != 777000 && !hif.B(w8dVar) && !arrayList2.contains(charSequence)) {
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
                TLObject g22 = rd7.w1(i3).g2(charSequence2);
                r16 = z4;
                if (g22 instanceof w8d) {
                    w8d w8dVar2 = (w8d) g22;
                    r16 = z4;
                    if (!w8dVar2.bot) {
                        r16 = z4;
                        if (!hif.D(w8dVar2)) {
                            r16 = z4;
                            if (w8dVar2.id != 777000) {
                                r16 = z4;
                                if (!hif.B(w8dVar2)) {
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
        j7bVar2.L1 = arrayList2;
        j7bVar2.P1 = new o7b(this, (byte) 16);
        j7bVar2.Q1 = new o7b(this, (byte) 17);
        j7bVar2.M1 = new t7b(this, (byte) 11);
        this.u0 = j7bVar2;
        s5b s5bVar3 = this.O1;
        if (s5bVar3.K) {
            if (u8bVar != null && !s5bVar3.f0 && this.j0 != 2) {
                s5bVar3.e0 = u8bVar.getCurrentPosition();
                o7b o7bVar = new o7b(this, (byte) 18);
                jb9 jb9Var = this.A1;
                View view = this.D1;
                View[] viewArr = new View[3];
                viewArr[0] = u8bVar;
                viewArr[r16] = jb9Var;
                viewArr[2] = view;
                u8bVar.g(o7bVar, viewArr);
            }
            j7b j7bVar3 = this.u0;
            Bitmap bitmap = this.O1.g0;
            n7b n7bVar = new n7b(this, (byte) 27);
            if (bitmap != null) {
                j7bVar3.getClass();
                bitmapDrawable = new BitmapDrawable(bitmap);
            }
            j7bVar3.U1 = bitmapDrawable;
            j7bVar3.V1 = n7bVar;
            lr1 lr1Var = j7bVar3.k1;
            if (lr1Var != null) {
                for (View view2 : lr1Var.getViewPages()) {
                    if (view2 instanceof e7b) {
                        e7b e7bVar = (e7b) view2;
                        e7bVar.h(false);
                        e7bVar.f(false);
                    }
                }
            }
        }
        this.u0.setOnDismissListener(new y7b(this, b));
        this.u0.show();
    }

    public final void Y(a9b a9bVar) {
        int i = 0;
        RectF rectF = this.L;
        if (a9bVar != null) {
            this.J = a9bVar;
            this.N = a9bVar.a;
            rectF.set(a9bVar.c);
            this.K = a9bVar.b;
        } else {
            this.J = null;
            this.N = false;
            float M = pm.M(100.0f);
            Point point = pm.q;
            rectF.set(0.0f, M, point.x, pm.M(100.0f) + point.y);
            this.K = pm.M(8.0f);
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
        activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, jq7.w1);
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
                    mm2 mm2Var = new mm2(new ColorDrawable(-14540254), mutate);
                    int M = pm.M(64.0f);
                    int M2 = pm.M(64.0f);
                    mm2Var.e = M;
                    mm2Var.f = M2;
                    this.E0.setCameraThumb(mm2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = eve.F5;
                        alertDialog$Builder.l(R.raw.permission_request_camera, 72, eve.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder X2 = pm.X2(md6.M0(2131746840, null));
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.X = X2;
                        alertDialog$Builder.j(md6.M0(2131746832, null), new t7b(this, (byte) 5));
                        alertDialog$Builder.g(md6.M0(2131751695, null), null);
                        bfVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, jq7.v1);
                    this.A2 = true;
                }
            }
            if (this.w2) {
                return;
            }
            if (CameraController.getInstance().isCameraInitied()) {
                q();
            } else {
                CameraController.getInstance().initCamera(new n7b(this, b));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = iv4.a().c;
        a8b a8bVar = this.D2;
        if (!arrayList.contains(a8bVar)) {
            arrayList.add(a8bVar);
        }
        int i = this.c;
        jq7.f(i).a(this, jq7.H5);
        jq7.f(i).a(this, jq7.e3);
    }

    public final void b0(Runnable runnable) {
        k8b k8bVar = this.F0;
        if (k8bVar == null || k8bVar.getTextureView() == null) {
            return;
        }
        try {
            Utilities.i.b(new r2b((Object) this, (Object) this.F0.getTextureView().getBitmap(), (Object) runnable, (byte) 8));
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
        x8b x8bVar = this.r;
        float f = x8bVar.a;
        float f2 = x8bVar.b;
        x8bVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new ux1(this, f, f2, (byte) 9));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(q33.h);
        this.n2.addListener(new h8b(this, (byte) 0));
        this.n2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(z ? 1.0f : 0.0f).setUpdateListener(new i8b(this, (byte) 1)).setListener(new ux((Object) this, z, (Object) view, (byte) 14)).setDuration(320L).setInterpolator(q33.h).start();
        } else {
            view.animate().cancel();
            view.setVisibility(z ? 0 : 8);
            view.setAlpha(z ? 1.0f : 0.0f);
            n0();
        }
    }

    public final void d(boolean z) {
        mr3 mr3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            av4 av4Var = this.Q0;
            byte b = 0;
            if (av4Var == null) {
                if (z) {
                    s(false);
                }
                av4Var = this.Q0;
                if (av4Var == null) {
                    return;
                }
            }
            byte b2 = 1;
            if (av4Var.b0) {
                this.u2 = new p7b(this, z, b2);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            eoa eoaVar = this.s2;
            if (eoaVar != null) {
                eoaVar.d();
                this.s2 = null;
            }
            av4 av4Var2 = this.Q0;
            if (av4Var2 == null) {
                if (z) {
                    s(false);
                }
                av4Var2 = this.Q0;
                if (av4Var2 == null) {
                    return;
                }
            }
            av4Var2.O = false;
            if (z && (mr3Var = this.R0) != null) {
                mr3Var.a(false);
            }
            x8b x8bVar = this.r;
            if (x8bVar != null) {
                x8bVar.setImportantForAccessibility(z ? 4 : 0);
            }
            this.Q0.setImportantForAccessibility(z ? 0 : 4);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            d9b d9bVar = this.n;
            float height = z ? 0.0f : (d9bVar.getHeight() - this.Q0.h()) + (pm.n * 2.5f);
            d9bVar.getHeight();
            av4 av4Var3 = this.Q0;
            av4Var3.O = !z;
            this.o2 = this.n2 == null;
            byte b3 = 2;
            if (z) {
                eoa eoaVar2 = new eoa(av4Var3, eoa.p, height);
                this.s2 = eoaVar2;
                eoaVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new v12(this, height, b3));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new u7b(this, b));
                this.r2.addListener(new h8b(this, b2));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(q33.h);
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
            xc4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        if (r5.J0 == 0) goto L28;
     */
    @Override // fq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dz n;
        if (i == jq7.H5) {
            u69 u69Var = this.S0;
            if (u69Var == null || this.Z1) {
                return;
            }
            u69Var.h();
            return;
        }
        if (i == jq7.e3) {
            byte b = this.j0;
            int i3 = this.c;
            boolean z = true;
            if (b != 1) {
                if (b == 0 && (n = rd7.w1(i3).S1().n()) != null && n.a(i3, 1)) {
                    s5b s5bVar = this.O1;
                    if (s5bVar == null || s5bVar.J0 == 0) {
                        h0(n, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.R1 && !this.g1.o()) {
                o3b S1 = rd7.w1(i3).S1();
                int A = A();
                dz n2 = S1.n();
                if (n2 != null) {
                    if (n2.a(S1.a, A)) {
                        s5b s5bVar2 = this.O1;
                        if (s5bVar2 != null) {
                            if (!s5bVar2.g) {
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
        x8b x8bVar = this.r;
        if (!z) {
            this.P = null;
            this.M = f;
            i();
            x8bVar.invalidate();
            this.n.invalidate();
            runnable.run();
            m();
            return;
        }
        this.T.d();
        jq7.e().k(jq7.l1, 512);
        this.P = Float.valueOf(this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.I = ofFloat;
        byte b = 5;
        ofFloat.addUpdateListener(new u7b(this, b));
        this.I.addListener(new al4(this, f, runnable, b));
        if (f < 1.0f && this.w) {
            this.I.setDuration(250L);
            this.I.setInterpolator(q33.h);
        } else if (f > 0.0f || x8bVar.a < pm.M(20.0f)) {
            this.I.setDuration(300L);
            this.I.setInterpolator(new x84((byte) 1));
        } else if (f >= 0.0f || !this.S) {
            this.I.setDuration(400L);
            this.I.setInterpolator(q33.h);
        } else {
            this.I.setDuration(200L);
            this.I.setInterpolator(q33.h);
            this.S = false;
        }
        this.I.start();
    }

    public final void e0(String str) {
        int i;
        s0f s0fVar = this.I0;
        s0fVar.clearAnimation();
        k8b k8bVar = this.F0;
        if ((k8bVar != null && k8bVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(s0fVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode == 109935) {
                str.equals("off");
            } else if (hashCode == 3005871 && str.equals(CallAudioDevice.NAME_AUTO)) {
                s0fVar.setContentDescription(md6.M0(2131754911, null));
                i = R.drawable.media_photo_flash_auto2;
            }
            s0fVar.setContentDescription(md6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        } else {
            if (str.equals("on")) {
                s0fVar.setContentDescription(md6.M0(2131754909, null));
                i = R.drawable.media_photo_flash_on2;
            }
            s0fVar.setContentDescription(md6.M0(2131754910, null));
            i = R.drawable.media_photo_flash_off2;
        }
        if (s0fVar.n != i) {
            s0fVar.n = i;
            ValueAnimator valueAnimator = s0fVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                s0fVar.r = null;
            }
            s0fVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(s0fVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        qk2 qk2Var;
        if (z) {
            yh5 yh5Var = this.p1;
            if (yh5Var != null) {
                yh5Var.f(true);
            }
            yh5 yh5Var2 = this.q1;
            if (yh5Var2 != null) {
                yh5Var2.f(true);
            }
            yh5 yh5Var3 = this.o1;
            if (yh5Var3 != null) {
                yh5Var3.f(true);
            }
            yh5 yh5Var4 = this.a1;
            if (yh5Var4 != null) {
                yh5Var4.f(true);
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
        if (z && (qk2Var = this.M0) != null && qk2Var.e) {
            qk2Var.a(false, z2);
        }
        m0(z2);
        c8b c8bVar = this.U0;
        uh5 uh5Var = this.Y0;
        uh5 uh5Var2 = this.X0;
        if (!z2) {
            uh5Var2.setAlpha((z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
            uh5Var2.setTranslationY((z && this.j0 == 0 && !H()) ? 0.0f : pm.M(16.0f));
            uh5Var.setAlpha((!z && this.j0 == 0 && H()) ? 0.6f : 0.0f);
            uh5Var.setTranslationY((!z && this.j0 == 0 && H()) ? 0.0f : pm.M(16.0f));
            c8bVar.setAlpha((z || this.j0 != 0 || H()) ? 0.0f : 1.0f);
            c8bVar.setTranslationY((z || this.j0 != 0 || H()) ? pm.M(16.0f) : 0.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d2 = animatorSet2;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(uh5Var2, (Property<uh5, Float>) property, (z && this.j0 == 0 && !H()) ? 1.0f : 0.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(uh5Var2, (Property<uh5, Float>) property2, (z && this.j0 == 0 && !H()) ? 0.0f : pm.M(16.0f)), ObjectAnimator.ofFloat(uh5Var, (Property<uh5, Float>) property, (!z && this.j0 == 0 && H()) ? 0.6f : 0.0f), ObjectAnimator.ofFloat(uh5Var, (Property<uh5, Float>) property2, (!z && this.j0 == 0 && H()) ? 0.0f : pm.M(16.0f)), ObjectAnimator.ofFloat(c8bVar, (Property<c8b, Float>) property, (z || this.j0 != 0 || H()) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(c8bVar, (Property<c8b, Float>) property2, (z || this.j0 != 0 || H()) ? pm.M(16.0f) : 0.0f));
        this.d2.setDuration(260L);
        this.d2.setInterpolator(q33.h);
        this.d2.start();
    }

    public final void f0(boolean z, boolean z2) {
        n39 n39Var = this.j1;
        if (n39Var == null) {
            n39 n39Var2 = new n39(R.raw.media_mute_unmute, pm.M(28.0f), pm.M(28.0f), true, null);
            this.j1 = n39Var2;
            n39Var2.J *= 1.5f;
            n39Var = n39Var2;
        }
        this.k1.setAnimation(n39Var);
        n39 n39Var3 = this.j1;
        if (!z2) {
            n39Var3.J(z ? 20 : 0, false, false);
            return;
        }
        if (z) {
            if (n39Var3.e0 > 20) {
                n39Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
            return;
        }
        int i = n39Var3.e0;
        if (i == 0 || i >= 43) {
            return;
        }
        n39Var3.L(43);
        this.j1.start();
    }

    public final void g(Runnable runnable) {
        s5b s5bVar;
        Runnable runnable2;
        u8b u8bVar;
        ob8 ob8Var = this.F1;
        if (ob8Var == null || (s5bVar = this.O1) == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        s5bVar.j |= ob8Var.a();
        s5b s5bVar2 = this.O1;
        ob8 ob8Var2 = this.F1;
        File file = s5bVar2.Z0;
        if (file != null) {
            file.delete();
            s5bVar2.Z0 = null;
        }
        xp6 savedFilterState = ob8Var2.getSavedFilterState();
        s5bVar2.a1 = savedFilterState;
        if (s5bVar2.K) {
            runnable2 = runnable;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else {
            if (!savedFilterState.a()) {
                Bitmap bitmap = ob8Var2.getBitmap();
                if (bitmap != null) {
                    Matrix matrix = new Matrix();
                    int i = s5bVar2.R;
                    matrix.postScale(i == 1 ? -1.0f : 1.0f, i == 2 ? -1.0f : 1.0f, s5bVar2.k0 / 2.0f, s5bVar2.l0 / 2.0f);
                    matrix.postRotate(-s5bVar2.Q);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    s5bVar2.n0.preScale(s5bVar2.k0 / createBitmap.getWidth(), s5bVar2.l0 / createBitmap.getHeight());
                    s5bVar2.k0 = createBitmap.getWidth();
                    s5bVar2.l0 = createBitmap.getHeight();
                    bitmap.recycle();
                    File file2 = s5bVar2.Z0;
                    if (file2 != null && file2.exists()) {
                        s5bVar2.Z0.delete();
                    }
                    String k = s5b.k(s5bVar2.L);
                    boolean z = "png".equals(k) || "webp".equals(k);
                    s5bVar2.Z0 = s5b.w(s5bVar2.a, z ? "webp" : "jpg");
                    if (runnable == null) {
                        try {
                            createBitmap.compress(z ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(s5bVar2.Z0));
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                        createBitmap.recycle();
                    } else {
                        runnable2 = runnable;
                        Utilities.i.b(new uc7((Object) s5bVar2, (Object) createBitmap, z, (Object) runnable2, (byte) 17));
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
            s5b s5bVar3 = this.O1;
            if (s5bVar3.K || (u8bVar = this.b1) == null) {
                return;
            }
            u8bVar.set(s5bVar3);
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new iq(this, (byte) 3));
    }

    public final void h() {
        if (this.O1 == null || this.H1 == null) {
            return;
        }
        s8b s8bVar = this.l0;
        if (s8bVar.getMeasuredWidth() <= 0 || s8bVar.getMeasuredHeight() <= 0) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        if (this.O1.Q != 0) {
            matrix.postRotate(-r2, s8bVar.getMeasuredWidth() / 2.0f, s8bVar.getMeasuredHeight() / 2.0f);
            if ((this.O1.Q / 90) % 2 == 1) {
                matrix.postScale(s8bVar.getMeasuredWidth() / s8bVar.getMeasuredHeight(), s8bVar.getMeasuredHeight() / s8bVar.getMeasuredWidth(), s8bVar.getMeasuredWidth() / 2.0f, s8bVar.getMeasuredHeight() / 2.0f);
            }
        }
        matrix.postScale((1.0f / s8bVar.getMeasuredWidth()) * this.O1.k0, (1.0f / s8bVar.getMeasuredHeight()) * this.O1.l0);
        matrix.postConcat(this.O1.n0);
        matrix.postScale(s8bVar.getMeasuredWidth() / this.O1.i0, s8bVar.getMeasuredHeight() / this.O1.j0);
        this.H1.setTransform(matrix);
        this.H1.invalidate();
    }

    public final void h0(dz dzVar, boolean z) {
        if (this.E2) {
            return;
        }
        m8b m8bVar = new m8b(dzVar.b(), this.c, null, this.b, new l8b(this, (byte) 0));
        m8bVar.R1 = A();
        m8bVar.setOnDismissListener(new zv1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        m8bVar.show();
    }

    public final void i() {
        m88 m88Var;
        if (this.N) {
            s8b s8bVar = this.l0;
            float left = s8bVar.getLeft();
            float top = s8bVar.getTop();
            float measuredWidth = s8bVar.getMeasuredWidth();
            float measuredHeight = s8bVar.getMeasuredHeight();
            RectF rectF = this.h0;
            rectF.set(left, top, measuredWidth, measuredHeight);
            x8b x8bVar = this.r;
            rectF.offset(x8bVar.getX(), x8bVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            pm.Z1(f, rectF2, rectF, rectF3);
            s8bVar.setAlpha(this.M);
            s8bVar.setTranslationX((rectF3.left - s8bVar.getLeft()) - x8bVar.getX());
            s8bVar.setTranslationY((rectF3.top - s8bVar.getTop()) - x8bVar.getY());
            a9b a9bVar = this.J;
            if (a9bVar != null && (m88Var = a9bVar.f) != null) {
                m88Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            s8bVar.setScaleX(rectF3.width() / s8bVar.getMeasuredWidth());
            s8bVar.setScaleY(rectF3.height() / s8bVar.getMeasuredHeight());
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
            opf opfVar = this.N0;
            if (z2) {
                opfVar.animate().alpha(z ? 1.0f : 0.0f).setDuration(350L).setInterpolator(q33.h).withEndAction(new p7b(this, z, (byte) 2)).start();
                return;
            }
            opfVar.clearAnimation();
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
        s5b s5bVar;
        ImageReceiver photoImage;
        float f;
        if (this.z1 == null || (s5bVar = this.O1) == null) {
            return;
        }
        s5bVar.f();
        this.O1.j |= this.z1.l0();
        s5b s5bVar2 = this.O1;
        ArrayList arrayList = s5bVar2.T0;
        if (arrayList == null) {
            s5bVar2.T0 = new ArrayList();
        } else {
            arrayList.clear();
        }
        j8b j8bVar = this.z1;
        s5b s5bVar3 = this.O1;
        j8bVar.k0(s5bVar3.T0, false, false, false, false, s5bVar3);
        s5b s5bVar4 = this.O1;
        if (!s5bVar4.K) {
            s5bVar4.S0 = Utilities.k(this.z1.getLcm(), 7500L, 5000L);
        }
        List<hzb> masks = this.z1.getMasks();
        this.O1.U0 = masks != null ? new ArrayList(masks) : null;
        s5b s5bVar5 = this.O1;
        boolean z = s5bVar5.K;
        boolean D = s5bVar5.D();
        this.O1.T0 = new ArrayList();
        j8b j8bVar2 = this.z1;
        s5b s5bVar6 = this.O1;
        Bitmap k0 = j8bVar2.k0(s5bVar6.T0, true, false, false, !z, s5bVar6);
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
        s5b s5bVar7 = this.O1;
        s5bVar7.P0 = null;
        s5bVar7.R0 = null;
        s5bVar7.Q0 = null;
        int i = this.c;
        sc4.I(i);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        s5b s5bVar8 = this.O1;
        s5bVar7.P0 = sc4.M(uo5.X(k0, compressFormat, s5bVar8.i0, s5bVar8.j0, 87), null, true, true);
        if (k0 != null && !k0.isRecycled()) {
            k0.recycle();
        }
        s5b s5bVar9 = this.O1;
        if (s5bVar9.u) {
            File file4 = s5bVar9.Y0;
            if (file4 != null) {
                try {
                    file4.delete();
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                s5bVar9 = this.O1;
                s5bVar9.Y0 = null;
            }
            long j = s5bVar9.z0;
            if (j != Long.MIN_VALUE) {
                Drawable drawable = s5bVar9.x0;
                if (drawable == null) {
                    drawable = ro8.d(null, i, j, this.g2);
                }
                if (drawable != null) {
                    this.O1.Y0 = s5b.w(i, "webp");
                    s5b s5bVar10 = this.O1;
                    Bitmap createBitmap = Bitmap.createBitmap(s5bVar10.i0, s5bVar10.j0, Bitmap.Config.ARGB_8888);
                    s5b.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                    try {
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.Y0));
                        } catch (Exception e2) {
                            xc4.g(e2, true);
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
        s5b s5bVar11 = this.O1;
        if (s5bVar11.u) {
            File file5 = s5bVar11.X0;
            if (file5 != null) {
                try {
                    file5.delete();
                } catch (Exception e3) {
                    xc4.g(e3, true);
                }
                s5bVar11 = this.O1;
                s5bVar11.X0 = null;
            }
            if (s5bVar11.u && s5bVar11.K) {
                int i2 = s5bVar11.k0;
                int i3 = s5bVar11.l0;
                z47 j0 = this.z1.j0();
                if (j0 != null) {
                    u47 u47Var = j0.w0;
                    if (u47Var.getChildCount() == 1 && i2 > 0 && i3 > 0) {
                        int i4 = 0;
                        if ((u47Var.getChildAt(0) instanceof nb2) && (photoImage = ((nb2) u47Var.getChildAt(0)).getPhotoImage()) != null) {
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
                                    RectF rectF = pm.P;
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
                                        this.O1.X0 = s5b.w(i, "webp");
                                        createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.X0));
                                    } catch (Exception e4) {
                                        xc4.g(e4, true);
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
            j8b j8bVar3 = this.z1;
            ArrayList arrayList2 = new ArrayList();
            s5b s5bVar12 = this.O1;
            int i8 = s5bVar12.i0;
            Bitmap k02 = j8bVar3.k0(arrayList2, false, true, false, false, s5bVar12);
            s5b s5bVar13 = this.O1;
            sc4.I(i);
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.PNG;
            s5b s5bVar14 = this.O1;
            s5bVar13.R0 = sc4.M(uo5.X(k02, compressFormat2, s5bVar14.i0, s5bVar14.j0, 87), null, true, true);
            if (k02 != null && !k02.isRecycled()) {
                k02.recycle();
            }
        }
        if (this.z1.s0.getPainting().E) {
            Bitmap blurBitmap = this.z1.getBlurBitmap();
            s5b s5bVar15 = this.O1;
            sc4.I(i);
            Bitmap.CompressFormat compressFormat3 = Bitmap.CompressFormat.PNG;
            s5b s5bVar16 = this.O1;
            s5bVar15.Q0 = sc4.M(uo5.X(blurBitmap, compressFormat3, s5bVar16.i0, s5bVar16.j0, 87), null, true, true);
            if (blurBitmap == null || blurBitmap.isRecycled()) {
                return;
            }
            blurBitmap.recycle();
        }
    }

    public final void j0(boolean z) {
        qcg qcgVar = this.Z0;
        if (qcgVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                pm.r(runnable);
            }
            n7b n7bVar = new n7b(this, (byte) 29);
            this.i2 = n7bVar;
            pm.i3(n7bVar, 2000L);
            return;
        }
        if (qcgVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            qcgVar.setTag(z ? 1 : null);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                qcgVar.setVisibility(0);
            }
            this.j2.playTogether(ObjectAnimator.ofFloat(qcgVar, (Property<qcg, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            this.j2.addListener(new qfa(this, z, (byte) 3));
            this.j2.start();
            if (z) {
                z7b z7bVar = new z7b(this, (byte) 0);
                this.i2 = z7bVar;
                pm.i3(z7bVar, 2000L);
            }
        }
    }

    public final void k() {
        s5b s5bVar;
        if (this.z1 == null || (s5bVar = this.O1) == null || !s5bVar.u) {
            return;
        }
        File file = s5bVar.W0;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e) {
                xc4.g(e, true);
            }
            s5bVar = this.O1;
            s5bVar.W0 = null;
        }
        s5bVar.W0 = s5b.w(this.c, "webp");
        j8b j8bVar = this.z1;
        s5b s5bVar2 = this.O1;
        Bitmap k0 = j8bVar.k0(s5bVar2.T0, false, false, true, this.S1 != 1, s5bVar2);
        try {
            try {
                k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.W0));
                if (k0.isRecycled()) {
                    return;
                }
            } finally {
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
            try {
                this.O1.W0.delete();
            } catch (Exception e3) {
                xc4.g(e3, true);
            }
            this.O1.W0 = null;
            if (k0 == null || k0.isRecycled()) {
                return;
            }
        }
        k0.recycle();
    }

    public final void k0() {
        j7b j7bVar = this.u0;
        if (j7bVar != null) {
            j7bVar.dismiss();
            this.u0 = null;
        }
        j7b j7bVar2 = new j7b(this.b, 86400, this.a);
        j7bVar2.L0();
        j7bVar2.N0(this.C0);
        r2c r2cVar = this.B0;
        if (r2cVar == null) {
            r2cVar = this.R != 0 ? rd7.w1(this.c).n1(this.R) : new a3c();
        }
        j7bVar2.M0(r2cVar);
        j7bVar2.y1 = this.Q;
        j7bVar2.N1 = new o7b(this, (byte) 19);
        j7bVar2.A0(false);
        j7bVar2.J0(1);
        j7bVar2.H0(false);
        j7bVar2.P1 = new o7b(this, (byte) 20);
        j7bVar2.M1 = new t7b(this, (byte) 12);
        this.u0 = j7bVar2;
        j7bVar2.show();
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
        q8b q8bVar;
        float f2;
        int i2;
        r8b r8bVar;
        int i3;
        float f3;
        s5b s5bVar;
        ImageView imageView;
        int i4;
        int i5;
        float f4;
        float f5;
        gb8 gb8Var;
        eb8 eb8Var;
        ImageView imageView2;
        int i6;
        s5b s5bVar2;
        j8b j8bVar;
        j8b j8bVar2;
        int i7 = this.k0;
        if (i7 == i && !z) {
            return;
        }
        v8b v8bVar = this.g1;
        if (i != -1 && v8bVar != null && v8bVar.R1) {
            return;
        }
        this.k0 = i;
        AnimatorSet animatorSet = this.v2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.v2 = null;
        }
        nka nkaVar = this.t0;
        sze szeVar = this.d1;
        vq3 vq3Var = this.i1;
        bl4 bl4Var = this.r0;
        c91 c91Var = this.n1;
        p39 p39Var = this.k1;
        if (i7 != i) {
            if (i == -1) {
                bl4Var.setVisibility(0);
                v8bVar.setVisibility(0);
                j8b j8bVar3 = this.z1;
                if (j8bVar3 != null) {
                    j8bVar3.w0(null);
                }
                vq3Var.setVisibility(0);
                s5b s5bVar3 = this.O1;
                if (s5bVar3 == null || !s5bVar3.u) {
                    ImageView imageView3 = this.m1;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    F().setVisibility(0);
                    o0(false);
                }
                nkaVar.setVisibility(0);
                if (this.S1 == 1) {
                    p39Var.setVisibility(0);
                    c91Var.setVisibility(0);
                } else {
                    s5b s5bVar4 = this.O1;
                    if (s5bVar4 != null && !TextUtils.isEmpty(s5bVar4.y)) {
                        p39Var.setVisibility(8);
                        c91Var.setVisibility(0);
                    }
                }
                szeVar.setVisibility(0);
            }
            if (i == 0 && (j8bVar2 = this.z1) != null) {
                j8bVar2.setVisibility(0);
            }
            if ((i == 0 || i7 == 0) && (j8bVar = this.z1) != null) {
                j8bVar.H0.setLayerType(2, null);
            }
            j8b j8bVar4 = this.z1;
            if (j8bVar4 != null) {
                j8bVar4.u1.b(i != 0);
            }
            v8bVar.P.b(i != -1);
            w31.e();
            if (this.F1 != null && i7 == 1) {
                g(null);
            }
            mb8 mb8Var = this.G1;
            if (mb8Var != null) {
                mb8Var.setAllowTouch(false);
            }
            this.o1.f(true);
            d9b d9bVar = this.n;
            u8b u8bVar = this.b1;
            Activity activity = this.b;
            if (i == 3) {
                if (this.v1 == null) {
                    q8b q8bVar2 = new q8b(this, activity, u8bVar);
                    this.v1 = q8bVar2;
                    d9bVar.addView(q8bVar2.d);
                    d9bVar.addView(this.v1);
                }
                this.v1.setVisibility(0);
                s5b s5bVar5 = this.O1;
                if (s5bVar5 != null) {
                    this.v1.setEntry(s5bVar5);
                }
            } else if (i7 == 3) {
                u8bVar.a();
                q8b q8bVar3 = this.v1;
                if (q8bVar3 != null) {
                    q8bVar3.a.setCropEditorDrawing(q8bVar3);
                    q8bVar3.H = true;
                }
            }
            if (i == 4) {
                if (this.w1 == null) {
                    r8b r8bVar2 = new r8b(this, activity, u8bVar);
                    this.w1 = r8bVar2;
                    d9bVar.addView(r8bVar2.e);
                    d9bVar.addView(this.w1);
                }
                this.w1.setVisibility(0);
            } else if (i7 == 4) {
                u8bVar.a();
                r8b r8bVar3 = this.w1;
                if (r8bVar3 != null) {
                    r8bVar3.I = true;
                }
            }
        }
        this.f1.b((i == -1 || i == 2) && this.M > 0.0f, z2);
        ArrayList arrayList = new ArrayList();
        ob8 ob8Var = this.F1;
        boolean z4 = ob8Var == null && i == 1;
        float f6 = 1.0f;
        if (i == 1) {
            r();
            ob8 ob8Var2 = this.F1;
            this.z2 = ob8Var2;
            FrameLayout toolsView = ob8Var2 != null ? ob8Var2.getToolsView() : null;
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
            if (i7 == 1 && ob8Var != null) {
                this.z2 = null;
                z3 = z4;
                arrayList.add(ObjectAnimator.ofFloat(ob8Var.getToolsView(), (Property<FrameLayout, Float>) View.TRANSLATION_Y, pm.M(226.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.F1.getToolsView(), (Property<FrameLayout, Float>) View.ALPHA, 0.0f));
                if (i != 0) {
                    t();
                    this.z2 = this.z1;
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(bl4Var, (Property<bl4, Float>) property, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    View topLayout = this.z1.getTopLayout();
                    Property property2 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout, (Property<View, Float>) property2, -pm.M(16.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property, 0.0f, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property2, pm.M(48.0f), f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -pm.M(32.0f), f));
                } else if (i7 == 0 && this.z1 != null) {
                    this.z2 = null;
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(bl4Var, (Property<bl4, Float>) property3, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getTopLayout(), (Property<View, Float>) property3, f));
                    View topLayout2 = this.z1.getTopLayout();
                    Property property4 = View.TRANSLATION_Y;
                    arrayList.add(ObjectAnimator.ofFloat(topLayout2, (Property<View, Float>) property4, -pm.M(16.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property3, f));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getBottomLayout(), (Property<View, Float>) property4, pm.M(48.0f)));
                    arrayList.add(ObjectAnimator.ofFloat(this.z1.getWeightChooserView(), (Property<View, Float>) View.TRANSLATION_X, -pm.M(32.0f)));
                }
                q8bVar = this.v1;
                if (q8bVar == null) {
                    z23 z23Var = q8bVar.h;
                    if (i == 3) {
                        Property property5 = View.ALPHA;
                        i2 = 2;
                        arrayList.add(ObjectAnimator.ofFloat(z23Var, (Property<z23, Float>) property5, 0.0f, 1.0f));
                        z23 z23Var2 = this.v1.h;
                        Property property6 = View.TRANSLATION_Y;
                        f2 = 52.0f;
                        arrayList.add(ObjectAnimator.ofFloat(z23Var2, (Property<z23, Float>) property6, pm.M(52.0f), f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property5, 0.0f, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property6, pm.M(52.0f), f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.v1.getAppearProgress(), 1.0f);
                        ofFloat.addUpdateListener(new u7b(this, (byte) 1));
                        arrayList.add(ofFloat);
                    } else {
                        f2 = 52.0f;
                        i2 = 2;
                        i2 = 2;
                        if (i7 == 3) {
                            Property property7 = View.ALPHA;
                            arrayList.add(ObjectAnimator.ofFloat(z23Var, (Property<z23, Float>) property7, 1.0f, 0.0f));
                            z23 z23Var3 = this.v1.h;
                            Property property8 = View.TRANSLATION_Y;
                            arrayList.add(ObjectAnimator.ofFloat(z23Var3, (Property<z23, Float>) property8, f, pm.M(52.0f)));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property7, 1.0f, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(this.v1.n, (Property<FrameLayout, Float>) property8, f, pm.M(52.0f)));
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.v1.getAppearProgress(), f);
                            ofFloat2.addUpdateListener(new u7b(this, i2));
                            arrayList.add(ofFloat2);
                        }
                    }
                } else {
                    f2 = 52.0f;
                    i2 = 2;
                }
                r8bVar = this.w1;
                if (r8bVar != null) {
                    z23 z23Var4 = r8bVar.n;
                    if (i == 4) {
                        Property property9 = View.ALPHA;
                        float[] fArr = new float[i2];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(z23Var4, (Property<z23, Float>) property9, fArr));
                        z23 z23Var5 = this.w1.n;
                        Property property10 = View.TRANSLATION_Y;
                        float[] fArr2 = new float[i2];
                        fArr2[0] = pm.M(f2);
                        fArr2[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(z23Var5, (Property<z23, Float>) property10, fArr2));
                        float[] fArr3 = new float[i2];
                        // fill-array-data instruction
                        fArr3[0] = 0.0f;
                        fArr3[1] = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.w1.r, (Property<FrameLayout, Float>) property9, fArr3));
                        FrameLayout frameLayout = this.w1.r;
                        float[] fArr4 = new float[i2];
                        fArr4[0] = pm.M(f2);
                        fArr4[1] = f;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property10, fArr4));
                        float[] fArr5 = new float[i2];
                        fArr5[0] = this.w1.getAppearProgress();
                        fArr5[1] = 1.0f;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr5);
                        ofFloat3.addUpdateListener(new u7b(this, (byte) 3));
                        arrayList.add(ofFloat3);
                    } else if (i7 == 4) {
                        Property property11 = View.ALPHA;
                        float[] fArr6 = new float[i2];
                        // fill-array-data instruction
                        fArr6[0] = 1.0f;
                        fArr6[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(z23Var4, (Property<z23, Float>) property11, fArr6));
                        z23 z23Var6 = this.w1.n;
                        Property property12 = View.TRANSLATION_Y;
                        float M = pm.M(f2);
                        float[] fArr7 = new float[i2];
                        fArr7[0] = f;
                        fArr7[1] = M;
                        arrayList.add(ObjectAnimator.ofFloat(z23Var6, (Property<z23, Float>) property12, fArr7));
                        float[] fArr8 = new float[i2];
                        // fill-array-data instruction
                        fArr8[0] = 1.0f;
                        fArr8[1] = 0.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.w1.r, (Property<FrameLayout, Float>) property11, fArr8));
                        FrameLayout frameLayout2 = this.w1.r;
                        float M2 = pm.M(f2);
                        float[] fArr9 = new float[i2];
                        fArr9[0] = f;
                        fArr9[1] = M2;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property12, fArr9));
                        float[] fArr10 = new float[i2];
                        fArr10[0] = this.w1.getAppearProgress();
                        fArr10[1] = f;
                        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(fArr10);
                        ofFloat4.addUpdateListener(new u7b(this, (byte) 4));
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
                        arrayList.add(ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) property13, fArr11));
                        arrayList.add(ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((s5bVar = this.O1) == null || TextUtils.isEmpty(s5bVar.y)))) ? 1.0f : f));
                        arrayList.add(ObjectAnimator.ofFloat(vq3Var, (Property<vq3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                        imageView = this.m1;
                        if (imageView != null) {
                            i4 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property13, ((i == -1 || i == 2) && (s5bVar2 = this.O1) != null && s5bVar2.u) ? 1.0f : f));
                        } else {
                            i4 = 1;
                        }
                        byte b = this.j0;
                        float[] fArr12 = new float[i4];
                        fArr12[0] = ((b != i4 || b == 2) && i == -1) ? 1.0f : f;
                        arrayList.add(ObjectAnimator.ofFloat(nkaVar, (Property<nka, Float>) property13, fArr12));
                        s8b s8bVar = this.l0;
                        if (i == i4) {
                            s8bVar.setPivotY(s8bVar.getMeasuredHeight() * 0.2f);
                            i5 = pm.M(164.0f);
                        } else if (i == 0) {
                            s8bVar.setPivotY(s8bVar.getMeasuredHeight() * 0.6f);
                            i5 = pm.M(40.0f);
                        } else if (i == 2) {
                            s8bVar.setPivotY(f);
                            i5 = szeVar.getContentHeight() + pm.M(8.0f);
                        } else {
                            i5 = 0;
                        }
                        if (i5 > 0) {
                            f4 = (r10 - i5) / (s8bVar.getHeight() - ((int) s8bVar.getPivotY()));
                        } else {
                            f4 = 1.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(s8bVar, (Property<s8b, Float>) View.SCALE_X, f4));
                        arrayList.add(ObjectAnimator.ofFloat(s8bVar, (Property<s8b, Float>) View.SCALE_Y, f4));
                        if (i == -1) {
                            f5 = 0.0f;
                            arrayList.add(ObjectAnimator.ofFloat(s8bVar, (Property<s8b, Float>) View.TRANSLATION_Y, 0.0f));
                        } else {
                            f5 = 0.0f;
                        }
                        gb8Var = this.J1;
                        if (gb8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(gb8Var, (Property<gb8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        eb8Var = this.I1;
                        if (eb8Var != null) {
                            arrayList.add(ObjectAnimator.ofFloat(eb8Var, (Property<eb8, Float>) property13, i == 1 ? 1.0f : f5));
                        }
                        arrayList.add(ObjectAnimator.ofFloat(v8bVar, (Property<v8b, Float>) property13, i == -1 ? 1.0f : f5));
                        float[] fArr13 = {(i != -1 || i == 2) ? 1.0f : f5};
                        nia niaVar = this.p0;
                        arrayList.add(ObjectAnimator.ofFloat(niaVar, (Property<nia, Float>) property13, fArr13));
                        Property property14 = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(niaVar, (Property<nia, Float>) property14, (i != -1 || i == 2) ? f5 : pm.M(120.0f)));
                        if (i != -1 && i != 2) {
                            f6 = f5;
                        }
                        FrameLayout frameLayout3 = this.c1;
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property13, f6));
                        arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property14, i == 2 ? pm.M(68.0f) : pm.M(64.0f) + (-(pm.M(12.0f) + v8bVar.getEditTextHeight()))));
                        LinearLayout linearLayout = this.n0;
                        linearLayout.setPivotX(linearLayout.getMeasuredWidth() - pm.M(23.0f));
                        Property property15 = View.ROTATION;
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property15, i == 2 ? -90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) property15, i == 2 ? 90.0f : f5));
                        arrayList.add(ObjectAnimator.ofFloat(vq3Var, (Property<vq3, Float>) property15, i == 2 ? 90.0f : f5));
                        imageView2 = this.m1;
                        if (imageView2 != null) {
                            arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property15, i == 2 ? 90.0f : f5));
                        }
                        if (this.v0.c()) {
                            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            i6 = 0;
                            ofFloat5.addUpdateListener(new i8b(this, 0 == true ? 1 : 0));
                            arrayList.add(ofFloat5);
                        } else {
                            i6 = 0;
                        }
                        if (szeVar != null) {
                            s5b s5bVar6 = this.O1;
                            boolean z5 = (s5bVar6 == null || !s5bVar6.v() || !this.O1.t() || i == 2) ? true : i6;
                            if (szeVar.n0 != z5 || !z2) {
                                szeVar.n0 = z5;
                                if (!z2) {
                                    szeVar.m0.g(z5, true);
                                }
                                szeVar.invalidate();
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
                        this.v2.setInterpolator(q33.h);
                        this.v2.addListener(new nx0(this, i7, i, (byte) 3));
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
                arrayList.add(ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) property13, fArr112));
                arrayList.add(ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) property13, ((i != -1 || i == 2) && (this.S1 == i3 || !((s5bVar = this.O1) == null || TextUtils.isEmpty(s5bVar.y)))) ? 1.0f : f));
                arrayList.add(ObjectAnimator.ofFloat(vq3Var, (Property<vq3, Float>) property13, (i != -1 || i == 2) ? 1.0f : f));
                imageView = this.m1;
                if (imageView != null) {
                }
                byte b2 = this.j0;
                float[] fArr122 = new float[i4];
                fArr122[0] = ((b2 != i4 || b2 == 2) && i == -1) ? 1.0f : f;
                arrayList.add(ObjectAnimator.ofFloat(nkaVar, (Property<nka, Float>) property13, fArr122));
                s8b s8bVar2 = this.l0;
                if (i == i4) {
                }
                if (i5 > 0) {
                }
                arrayList.add(ObjectAnimator.ofFloat(s8bVar2, (Property<s8b, Float>) View.SCALE_X, f4));
                arrayList.add(ObjectAnimator.ofFloat(s8bVar2, (Property<s8b, Float>) View.SCALE_Y, f4));
                if (i == -1) {
                }
                gb8Var = this.J1;
                if (gb8Var != null) {
                }
                eb8Var = this.I1;
                if (eb8Var != null) {
                }
                arrayList.add(ObjectAnimator.ofFloat(v8bVar, (Property<v8b, Float>) property13, i == -1 ? 1.0f : f5));
                float[] fArr132 = {(i != -1 || i == 2) ? 1.0f : f5};
                nia niaVar2 = this.p0;
                arrayList.add(ObjectAnimator.ofFloat(niaVar2, (Property<nia, Float>) property13, fArr132));
                Property property142 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(niaVar2, (Property<nia, Float>) property142, (i != -1 || i == 2) ? f5 : pm.M(120.0f)));
                if (i != -1) {
                    f6 = f5;
                }
                FrameLayout frameLayout32 = this.c1;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property13, f6));
                arrayList.add(ObjectAnimator.ofFloat(frameLayout32, (Property<FrameLayout, Float>) property142, i == 2 ? pm.M(68.0f) : pm.M(64.0f) + (-(pm.M(12.0f) + v8bVar.getEditTextHeight()))));
                LinearLayout linearLayout2 = this.n0;
                linearLayout2.setPivotX(linearLayout2.getMeasuredWidth() - pm.M(23.0f));
                Property property152 = View.ROTATION;
                arrayList.add(ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) property152, i == 2 ? -90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) property152, i == 2 ? 90.0f : f5));
                arrayList.add(ObjectAnimator.ofFloat(vq3Var, (Property<vq3, Float>) property152, i == 2 ? 90.0f : f5));
                imageView2 = this.m1;
                if (imageView2 != null) {
                }
                if (this.v0.c()) {
                }
                if (szeVar != null) {
                }
                if (!z2) {
                }
            }
        }
        z3 = z4;
        if (i != 0) {
        }
        q8bVar = this.v1;
        if (q8bVar == null) {
        }
        r8bVar = this.w1;
        if (r8bVar != null) {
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
        arrayList.add(ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) property132, fArr1122));
        arrayList.add(ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) property132, ((i != -1 || i == 2) && (this.S1 == i3 || !((s5bVar = this.O1) == null || TextUtils.isEmpty(s5bVar.y)))) ? 1.0f : f));
        arrayList.add(ObjectAnimator.ofFloat(vq3Var, (Property<vq3, Float>) property132, (i != -1 || i == 2) ? 1.0f : f));
        imageView = this.m1;
        if (imageView != null) {
        }
        byte b22 = this.j0;
        float[] fArr1222 = new float[i4];
        fArr1222[0] = ((b22 != i4 || b22 == 2) && i == -1) ? 1.0f : f;
        arrayList.add(ObjectAnimator.ofFloat(nkaVar, (Property<nka, Float>) property132, fArr1222));
        s8b s8bVar22 = this.l0;
        if (i == i4) {
        }
        if (i5 > 0) {
        }
        arrayList.add(ObjectAnimator.ofFloat(s8bVar22, (Property<s8b, Float>) View.SCALE_X, f4));
        arrayList.add(ObjectAnimator.ofFloat(s8bVar22, (Property<s8b, Float>) View.SCALE_Y, f4));
        if (i == -1) {
        }
        gb8Var = this.J1;
        if (gb8Var != null) {
        }
        eb8Var = this.I1;
        if (eb8Var != null) {
        }
        arrayList.add(ObjectAnimator.ofFloat(v8bVar, (Property<v8b, Float>) property132, i == -1 ? 1.0f : f5));
        float[] fArr1322 = {(i != -1 || i == 2) ? 1.0f : f5};
        nia niaVar22 = this.p0;
        arrayList.add(ObjectAnimator.ofFloat(niaVar22, (Property<nia, Float>) property132, fArr1322));
        Property property1422 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(niaVar22, (Property<nia, Float>) property1422, (i != -1 || i == 2) ? f5 : pm.M(120.0f)));
        if (i != -1) {
        }
        FrameLayout frameLayout322 = this.c1;
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property132, f6));
        arrayList.add(ObjectAnimator.ofFloat(frameLayout322, (Property<FrameLayout, Float>) property1422, i == 2 ? pm.M(68.0f) : pm.M(64.0f) + (-(pm.M(12.0f) + v8bVar.getEditTextHeight()))));
        LinearLayout linearLayout22 = this.n0;
        linearLayout22.setPivotX(linearLayout22.getMeasuredWidth() - pm.M(23.0f));
        Property property1522 = View.ROTATION;
        arrayList.add(ObjectAnimator.ofFloat(linearLayout22, (Property<LinearLayout, Float>) property1522, i == 2 ? -90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(p39Var, (Property<p39, Float>) property1522, i == 2 ? 90.0f : f5));
        arrayList.add(ObjectAnimator.ofFloat(vq3Var, (Property<vq3, Float>) property1522, i == 2 ? 90.0f : f5));
        imageView2 = this.m1;
        if (imageView2 != null) {
        }
        if (this.v0.c()) {
        }
        if (szeVar != null) {
        }
        if (!z2) {
        }
    }

    public final void m() {
        boolean z = this.O != 0.0f || this.M < 1.0f || this.G2;
        if (z == this.F2) {
            return;
        }
        n36 n36Var = this.H;
        if (n36Var != null) {
            n36Var.b(!z);
        }
        this.F2 = z;
    }

    public final void m0(boolean z) {
        k8b k8bVar;
        byte b = this.j0;
        qk2 qk2Var = this.M0;
        boolean z2 = false;
        i0(b == 0 && this.S1 == 1 && !qk2Var.e && !H(), z);
        t8b t8bVar = this.E0;
        boolean i = t8bVar.i();
        rk2 rk2Var = this.K0;
        rk2Var.setSelected(i);
        c0(this.r0, qk2Var == null || !qk2Var.e, z);
        c0(this.I0, (this.e2 || this.S1 == -1 || this.j0 != 0 || this.c2 == null || qk2Var.e || H()) ? false : true, z);
        c0(this.J0, (this.e2 || this.S1 == -1 || this.j0 != 0 || (k8bVar = this.F0) == null || !k8bVar.a || qk2Var.e || t8bVar.i()) ? false : true, z);
        c0(rk2Var, (this.e2 || this.S1 == -1 || this.j0 != 0 || qk2Var.e) ? false : true, z);
        c0(this.L0, qk2Var.e, z);
        this.S0.e(z, t8bVar.i() ? t8bVar.getFilledProgress() : 0.0f);
        boolean z3 = qk2Var.e;
        yh5 yh5Var = this.r1;
        if (z3) {
            yh5Var.y();
        } else {
            yh5Var.f(true);
        }
        f(this.e2, z);
        pm.U3(this.W0, this.S1 == -1 && this.j0 == 0, true);
        if (this.S1 == -1 && this.j0 == 0) {
            z2 = true;
        }
        pm.U3(this.V0, z2, true);
    }

    public final void n() {
        if (this.x2 < 0) {
            this.x2 = rd7.g1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add(CallAudioDevice.NAME_AUTO);
            this.y2.add("on");
            float f = rd7.g1().getFloat("frontflash_warmth", 0.9f);
            dl4 dl4Var = this.s;
            dl4Var.o = f;
            dl4Var.n = dl4.f(f);
            dl4Var.g();
            dl4Var.p = rd7.g1().getFloat("frontflash_intensity", 1.0f);
            dl4Var.i();
        }
    }

    public final void n0() {
        s0f s0fVar = this.L0;
        s0fVar.setTranslationX(-0.0f);
        float alpha = (s0fVar.getAlpha() * pm.M(46.0f)) + 0.0f;
        t0f t0fVar = this.J0;
        t0fVar.setTranslationX(-alpha);
        float alpha2 = (t0fVar.getAlpha() * pm.M(46.0f)) + alpha;
        rk2 rk2Var = this.K0;
        rk2Var.setTranslationX(-alpha2);
        float alpha3 = (rk2Var.getAlpha() * pm.M(46.0f)) + alpha2;
        s0f s0fVar2 = this.I0;
        s0fVar2.setTranslationX(-alpha3);
        float alpha4 = (s0fVar2.getAlpha() * pm.M(46.0f)) + alpha3;
        bl4 bl4Var = this.r0;
        bl4Var.setTranslationX(0.0f);
        mx mxVar = this.M0.a;
        mxVar.setPadding((int) ((bl4Var.getAlpha() * pm.M(46.0f)) + 0.0f + pm.M(8.0f)), 0, (int) (alpha4 + pm.M(8.0f)), 0);
        mxVar.invalidate();
    }

    public final void o() {
        k8b k8bVar = this.F0;
        if (k8bVar == null || k8bVar.getTextureView() == null) {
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
                f += pm.B(bitmap.getPixel((i + 1) * width, i2 * height));
            }
        }
        float f2 = f / 100.0f;
        bitmap.recycle();
        this.g2 = f2 < 0.22f;
    }

    public final void o0(boolean z) {
        n39 n39Var = this.l1;
        if (n39Var != null) {
            int[] iArr = n39Var.e;
            s5b s5bVar = this.O1;
            int i = 0;
            if (!z) {
                int i2 = (s5bVar == null || !s5bVar.y0) ? 0 : iArr[0] - 1;
                n39Var.J(i2, false, true);
                this.l1.L(i2);
                ImageView imageView = this.m1;
                if (imageView != null) {
                    imageView.invalidate();
                    return;
                }
                return;
            }
            if (s5bVar != null && s5bVar.y0) {
                i = iArr[0];
            }
            n39Var.L(i);
            n39 n39Var2 = this.l1;
            if (n39Var2 != null) {
                n39Var2.start();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            j7b j7bVar = this.u0;
            if (j7bVar != null) {
                j7bVar.dismiss();
                this.u0 = null;
            }
            s5b s5bVar = this.O1;
            long j = 0;
            byte b = 0;
            if (s5bVar != null && !s5bVar.h) {
                if ((this.w && s5bVar.g) || s5bVar.b != 0) {
                    s5bVar.j = false;
                }
                s5bVar.i(false);
            }
            this.O1 = null;
            ujf ujfVar = this.V;
            u8b u8bVar = this.b1;
            if (ujfVar == null || u8bVar == null) {
                if (u8bVar != null && !z) {
                    u8bVar.set(null);
                }
                e(0.0f, z, new n7b(this, (byte) 7));
                boolean z2 = this.N;
                if (z2 || !z2) {
                    this.n.setBackgroundColor(0);
                    this.f1.b(false, true);
                }
                iv4.a().c(this.D2);
                int i = this.c;
                jq7.f(i).n(this, jq7.H5);
                jq7.f(i).n(this, jq7.e3);
                return;
            }
            if (this.e) {
                return;
            }
            this.e = true;
            aof aofVar = u8bVar.H;
            if (aofVar != null) {
                aofVar.f0();
                u8bVar.H.l0();
                u8bVar.H = null;
            }
            aof aofVar2 = u8bVar.y;
            if (aofVar2 != null) {
                j = aofVar2.S();
                u8bVar.y.f0();
                u8bVar.y.l0();
                u8bVar.y = null;
            }
            aof aofVar3 = u8bVar.e;
            if (aofVar3 != null) {
                j = aofVar3.S();
                u8bVar.e.f0();
                u8bVar.e.l0();
                u8bVar.e = null;
            }
            ujfVar.a(Long.valueOf(j), new p7b(this, z, b), Boolean.valueOf(this.w), Long.valueOf(this.x));
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        n7b n7bVar = new n7b(this, (byte) 3);
        j8b j8bVar = this.z1;
        s5b s5bVar = this.O1;
        if (j8bVar == null || s5bVar == null) {
            n7bVar.run();
            return;
        }
        s5bVar.f();
        boolean l0 = j8bVar.l0();
        boolean z = j8bVar.s0.getPainting().E;
        Utilities.g.b(new h5a(this, j8bVar, s5bVar.i0, s5bVar.j0, s5bVar, z, l0, n7bVar, (byte) 1));
    }

    public final void q() {
        Activity activity = this.b;
        if (this.F0 != null || activity == null) {
            return;
        }
        byte b = 0;
        this.F0 = new k8b(this, activity, rd7.g1().getBoolean("stories_camera", false));
        u69 u69Var = this.S0;
        if (u69Var != null) {
            u69Var.k0 = 0.0f;
            u69Var.l0.f(true, 0.0f);
        }
        this.F0.recordHevc = !this.E0.i();
        this.F0.setThumbDrawable(z());
        this.F0.initTexture();
        this.F0.setDelegate(new t7b(this, b));
        c0(this.J0, this.F0.a && this.j0 == 0, true);
        this.K0.setTranslationX(this.F0.a ? 0.0f : pm.M(46.0f));
        this.E0.setCameraView(this.F0);
        if (rd7.g1().getInt("storyhint2", 0) < 1) {
            this.a1.y();
            rd7.g1().edit().putInt("storyhint2", rd7.g1().getInt("storyhint2", 0) + 1).apply();
        } else if ((!qs3.g0(this.F0.getContext()) || !rd7.g1().getBoolean("dualcam", qs3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && rd7.g1().getInt("storydualhint", 0) < 2) {
            this.p1.y();
        }
        e09 e09Var = this.G0;
        if (e09Var == null) {
            e09Var = new e09(activity, new o7b(this, (byte) 4));
            this.G0 = e09Var;
        }
        e09Var.a(this.F0);
        wt9 wt9Var = this.H0;
        if (wt9Var != null) {
            t8b t8bVar = this.E0;
            Object blurRenderNode = t8bVar.getBlurRenderNode();
            wt9Var.J = t8bVar;
            wt9Var.K = blurRenderNode;
            wt9Var.invalidate();
        }
    }

    public final boolean q0() {
        k8b k8bVar;
        if ((!this.T1 && !this.U1) || (k8bVar = this.F0) == null || !k8bVar.isFrontface()) {
            return false;
        }
        int i = this.x2;
        return i == 2 || (i == 1 && this.g2);
    }

    public final void r() {
        s5b s5bVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 != null || (s5bVar = this.O1) == null) {
            return;
        }
        boolean z = s5bVar.K;
        byte b = 1;
        u8b u8bVar = this.b1;
        byte b2 = 0;
        if (z) {
            bitmap = null;
        } else {
            if (s5bVar.Z0 == null) {
                q = u8bVar.getPhotoBitmap();
            } else {
                t7b t7bVar = new t7b(this, (byte) 4);
                Point point = pm.q;
                q = s5b.q(t7bVar, point.x, point.y, 0, true);
            }
            bitmap = q;
        }
        if (bitmap != null || this.O1.K) {
            xlf textureView = u8bVar.getTextureView();
            int orientation = u8bVar.getOrientation();
            s5b s5bVar2 = this.O1;
            ob8 ob8Var = new ob8(this.b, textureView, bitmap, null, orientation, s5bVar2 != null ? s5bVar2.a1 : null, null, 0, false, false, this.v0, this.a);
            this.F1 = ob8Var;
            this.r.addView(ob8Var);
            mb8 mb8Var = this.G1;
            if (mb8Var != null) {
                mb8Var.setFilterView(this.F1);
            }
            TextureView myTextureView = this.F1.getMyTextureView();
            this.H1 = myTextureView;
            if (myTextureView != null) {
                myTextureView.setOpaque(false);
            }
            u8bVar.o(this.H1, this.F1);
            TextureView textureView2 = this.H1;
            if (textureView2 != null) {
                textureView2.setAlpha(0.0f);
                this.H1.animate().alpha(1.0f).setDuration(220L).start();
            }
            h();
            eb8 blurControl = this.F1.getBlurControl();
            this.I1 = blurControl;
            s8b s8bVar = this.l0;
            if (blurControl != null) {
                s8bVar.addView(blurControl);
            }
            gb8 curveControl = this.F1.getCurveControl();
            this.J1 = curveControl;
            if (curveControl != null) {
                s8bVar.addView(curveControl);
            }
            V();
            this.F1.getDoneTextView().setOnClickListener(new v7b(this, b2));
            this.F1.getCancelTextView().setOnClickListener(new v7b(this, b));
            this.F1.getToolsView().setVisibility(8);
            this.F1.getToolsView().setAlpha(0.0f);
            this.F1.getToolsView().setTranslationY(pm.M(186.0f));
            this.F1.m0.setVisibility(0);
        }
    }

    public final void s(boolean z) {
        av4 av4Var = this.Q0;
        t8b t8bVar = this.E0;
        if (av4Var != null) {
            boolean z2 = t8bVar != null && t8bVar.i();
            av4 av4Var2 = this.Q0;
            if (z2 == av4Var2.T) {
                return;
            } else {
                av4Var = av4Var2;
            }
        }
        if (this.b == null) {
            return;
        }
        if (av4Var != null) {
            v();
        }
        av4 av4Var3 = new av4(this, this.c, this.b, this.a, this.q2, z, !z, t8bVar != null && t8bVar.i());
        this.Q0 = av4Var3;
        av4Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(t8bVar.i());
        this.Q0.setMaxCount(Math.min(10, mk2.b() - t8bVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new n7b(this, (byte) 16));
        byte b = 2;
        this.Q0.setOnSelectListener(new bo2(this, z, b));
        this.Q0.setOnSelectMultipleListener(new ij6(this, b));
        g66 g66Var = this.p2;
        if (g66Var != null) {
            b22 b22Var = this.Q0.e;
            b22Var.B = g66Var;
            b22Var.k0();
        }
        this.n.addView(this.Q0, f2i.e(-1, -1, jq7.D1));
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
        s5b s5bVar;
        u8b u8bVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        jb9 renderView;
        s8b s8bVar;
        View renderInputView;
        View textDimView;
        View entitiesView;
        View selectionEntitiesView;
        File file;
        File file2;
        if (this.z1 != null) {
            return;
        }
        u8b u8bVar2 = this.b1;
        Pair<Integer, Integer> paintSize = u8bVar2.getPaintSize();
        s5b s5bVar2 = this.O1;
        Bitmap decodeFile = (s5bVar2 == null || !(s5bVar2.c || s5bVar2.g || this.L1 != null) || (file2 = s5bVar2.P0) == null) ? null : BitmapFactory.decodeFile(file2.getPath());
        if (decodeFile == null) {
            decodeFile = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = decodeFile;
        s5b s5bVar3 = this.O1;
        boolean z6 = false;
        if (s5bVar3 == null || (!(s5bVar3.c || s5bVar3.g || this.L1 != null) || (file = s5bVar3.Q0) == null)) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeFile(file.getPath());
            if (bitmap != null) {
                z = true;
                if (bitmap == null) {
                    bitmap = Bitmap.createBitmap(((Integer) paintSize.first).intValue(), ((Integer) paintSize.second).intValue(), Bitmap.Config.ARGB_8888);
                }
                Bitmap bitmap3 = bitmap;
                s8b s8bVar2 = this.l0;
                int measuredWidth = s8bVar2.getMeasuredWidth();
                int measuredHeight = s8bVar2.getMeasuredHeight();
                s5bVar = this.O1;
                if (s5bVar != null || s5bVar.M) {
                    u8bVar = u8bVar2;
                    z2 = false;
                } else {
                    u8bVar = u8bVar2;
                    z2 = true;
                }
                File file3 = s5bVar != null ? null : s5bVar.L;
                if (s5bVar == null && s5bVar.K) {
                    z3 = false;
                    z6 = true;
                } else {
                    z3 = false;
                }
                if (s5bVar != null || s5bVar.J0 == 0) {
                    z4 = z;
                    z5 = z3;
                } else {
                    z4 = z;
                    z5 = true;
                }
                int orientation = u8bVar.getOrientation();
                s5b s5bVar4 = this.O1;
                ArrayList arrayList = s5bVar4 != null ? s5bVar4.T0 : null;
                op6 op6Var = new op6();
                j20 j20Var = this.w0;
                u8b u8bVar3 = this.b1;
                Activity activity = this.b;
                boolean z7 = z4;
                j8b j8bVar = new j8b(this, activity, z2, file3, z6, z5, this.n, activity, this.c, bitmap2, bitmap3, orientation, arrayList, s5bVar4, measuredWidth, measuredHeight, op6Var, this.v0, this.a, j20Var, u8bVar3);
                this.z1 = j8bVar;
                s5b s5bVar5 = this.O1;
                j8bVar.setHasAudio(s5bVar5 == null && s5bVar5.y != null);
                this.z1.setBlurManager(this.v0);
                this.r.addView(this.z1);
                renderView = this.z1.getRenderView();
                this.A1 = renderView;
                if (renderView == null) {
                    renderView.getPainting().E = z7;
                    s8bVar = s8bVar2;
                    s8bVar.addView(this.A1);
                } else {
                    s8bVar = s8bVar2;
                }
                renderInputView = this.z1.getRenderInputView();
                this.B1 = renderInputView;
                if (renderInputView != null) {
                    s8bVar.addView(renderInputView);
                }
                textDimView = this.z1.getTextDimView();
                this.C1 = textDimView;
                if (textDimView != null) {
                    s8bVar.addView(textDimView);
                }
                entitiesView = this.z1.getEntitiesView();
                this.D1 = entitiesView;
                if (entitiesView != null) {
                    s8bVar.addView(entitiesView);
                }
                selectionEntitiesView = this.z1.getSelectionEntitiesView();
                this.E1 = selectionEntitiesView;
                if (selectionEntitiesView != null) {
                    s8bVar.addView(selectionEntitiesView);
                }
                V();
                this.z1.setOnDoneButtonClickedListener(new n7b(this, (byte) 13));
                this.z1.setOnCancelButtonClickedListener(new n7b(this, (byte) 14));
                j8b j8bVar2 = this.z1;
                j8bVar2.v0.setVisibility(0);
                j8bVar2.s0.setVisibility(0);
                j8bVar2.t0.setVisibility(0);
            }
        }
        z = false;
        if (bitmap == null) {
        }
        Bitmap bitmap32 = bitmap;
        s8b s8bVar22 = this.l0;
        int measuredWidth2 = s8bVar22.getMeasuredWidth();
        int measuredHeight2 = s8bVar22.getMeasuredHeight();
        s5bVar = this.O1;
        if (s5bVar != null) {
        }
        u8bVar = u8bVar2;
        z2 = false;
        if (s5bVar != null) {
        }
        if (s5bVar == null) {
        }
        z3 = false;
        if (s5bVar != null) {
        }
        z4 = z;
        z5 = z3;
        int orientation2 = u8bVar.getOrientation();
        s5b s5bVar42 = this.O1;
        ArrayList arrayList2 = s5bVar42 != null ? s5bVar42.T0 : null;
        op6 op6Var2 = new op6();
        j20 j20Var2 = this.w0;
        u8b u8bVar32 = this.b1;
        Activity activity2 = this.b;
        boolean z72 = z4;
        j8b j8bVar3 = new j8b(this, activity2, z2, file3, z6, z5, this.n, activity2, this.c, bitmap2, bitmap32, orientation2, arrayList2, s5bVar42, measuredWidth2, measuredHeight2, op6Var2, this.v0, this.a, j20Var2, u8bVar32);
        this.z1 = j8bVar3;
        s5b s5bVar52 = this.O1;
        j8bVar3.setHasAudio(s5bVar52 == null && s5bVar52.y != null);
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
        this.z1.setOnDoneButtonClickedListener(new n7b(this, (byte) 13));
        this.z1.setOnCancelButtonClickedListener(new n7b(this, (byte) 14));
        j8b j8bVar22 = this.z1;
        j8bVar22.v0.setVisibility(0);
        j8bVar22.s0.setVisibility(0);
        j8bVar22.t0.setVisibility(0);
    }

    public final void u(boolean z) {
        e09 e09Var = this.G0;
        if (e09Var != null) {
            e09Var.f = null;
            Utilities.e.a((b09) e09Var.h);
            this.G0 = null;
            t8b t8bVar = this.E0;
            if (t8bVar != null) {
                t8bVar.c.b(null);
            }
        }
        wt9 wt9Var = this.H0;
        if (wt9Var != null) {
            wt9Var.J = null;
            wt9Var.K = null;
            wt9Var.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new n7b(this, (byte) 9));
                return;
            }
            b0(new n7b(this, (byte) 10));
            this.F0.destroy(true, null);
            pm.F2(this.F0);
            t8b t8bVar2 = this.E0;
            if (t8bVar2 != null) {
                t8bVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        av4 av4Var = this.Q0;
        if (av4Var == null) {
            return;
        }
        this.n.removeView(av4Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        eoa eoaVar = this.s2;
        if (eoaVar != null) {
            eoaVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        ob8 ob8Var = this.F1;
        if (ob8Var == null) {
            return;
        }
        ob8Var.b();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        s8b s8bVar = this.l0;
        if (textureView != null) {
            s8bVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        eb8 eb8Var = this.I1;
        if (eb8Var != null) {
            s8bVar.removeView(eb8Var);
            this.I1 = null;
        }
        gb8 gb8Var = this.J1;
        if (gb8Var != null) {
            s8bVar.removeView(gb8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        j8b j8bVar = this.z1;
        if (j8bVar != null) {
            j8bVar.v0.removeAllViews();
            j8b j8bVar2 = this.z1;
            bd1 bd1Var = j8bVar2.Q1;
            if (bd1Var != null) {
                bd1Var.b.f();
                cd1 cd1Var = bd1Var.c;
                if (cd1Var != null) {
                    cd1Var.b();
                    bd1Var.c = null;
                }
            }
            j8bVar2.s0.h();
            j8bVar2.v0.setVisibility(8);
            j8bVar2.u0.setVisibility(8);
            j8bVar2.i0.postRunnable(new ph6((byte) 14));
            h08 h08Var = j8bVar2.U1;
            if (h08Var != null) {
                h08Var.dismiss();
            }
            gm2 gm2Var = j8bVar2.z1;
            if (gm2Var != null) {
                gm2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            jb9 jb9Var = this.A1;
            s8b s8bVar = this.l0;
            if (jb9Var != null) {
                s8bVar.removeView(jb9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                s8bVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                s8bVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                s8bVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                s8bVar.removeView(view4);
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
