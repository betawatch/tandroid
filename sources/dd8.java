// default package

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class dd8 extends kua implements ut7 {
    public static final /* synthetic */ int E3 = 0;
    public boolean A0;
    public mo7 A1;
    public FrameLayout A2;
    private final Path A3;
    public boolean B0;
    public wb8 B1;
    public zb B2;
    public boolean B3;
    public final kc8 C0;
    public b12 C1;
    public boolean C2;
    public ValueAnimator C3;
    public final FrameLayout D0;
    public uk5 D1;
    public yb8 D2;
    public float D3;
    public final am E0;
    public ValueAnimator E1;
    public float E2;
    public final ImageReceiver F0;
    public ib9 F1;
    public boolean F2;
    public final ImageReceiver G0;
    public LinearLayout G1;
    public boolean G2;
    public final ArrayList H0;
    public TextView H1;
    public boolean H2;
    public Runnable I0;
    public TextView I1;
    public boolean I2;
    public final hc8 J0;
    public vfb J1;
    public boolean J2;
    public final cy3 K0;
    public ViewPropertyAnimator K1;
    public boolean K2;
    public jaa L0;
    public final lm0 L1;
    public final ImageReceiver L2;
    public float M0;
    public final lm0 M1;
    public lm M2;
    public final uc0 N0;
    public final Paint N1;
    public final ImageReceiver N2;
    public final ad8 O0;
    public int O1;
    public jm O2;
    public final wfb P0;
    public ValueAnimator P1;
    public boolean P2;
    public ktf Q0;
    public float Q1;
    public boolean Q2;
    public int R0;
    public float R1;
    public ib9 R2;
    public c8 S0;
    public float S1;
    public boolean S2;
    public final ImageView T;
    public yc8 T0;
    public int T1;
    public float T2;
    public final ImageView U;
    public TL_stories.PeerStories U0;
    public boolean U1;
    public boolean U2;
    public final b6 V;
    public final ArrayList V0;
    public boolean V1;
    public float V2;
    public final g99 W;
    public final ArrayList W0;
    public boolean W1;
    public int W2;
    public final bd8 X0;
    public boolean X1;
    public int X2;
    public final du9 Y0;
    public int Y1;
    public int Y2;
    public ArrayList Z0;
    public final int Z1;
    public kb8 Z2;
    public final ImageView a0;
    public int a1;
    public TextView a2;
    public float a3;
    public final b83 b0;
    public long b1;
    public s02 b2;
    public boolean b3;
    public final phb c0;
    public boolean c1;
    public int c2;
    public f27 c3;
    public final ec8 d0;
    public boolean d1;
    public int d2;
    public c8 d3;
    public zdb e0;
    public boolean e1;
    public boolean e2;
    public c8 e3;
    public uk5 f0;
    public boolean f1;
    public e91 f2;
    public final nm0 f3;
    public uk5 g0;
    public boolean g1;
    public boolean g2;
    public final q35 g3;
    public uk5 h0;
    public long h1;
    public float h2;
    public final em0 h3;
    public int i0;
    public final float i1;
    public j51 i2;
    public TL_stories.TL_premium_boostsStatus i3;
    public final dkb j0;
    public int j1;
    public r j2;
    public di1 j3;
    public final oc8 k0;
    public boolean k1;
    public int k2;
    public long k3;
    public final rb8 l0;
    public int l1;
    public boolean l2;
    public long l3;
    public final View m0;
    public int m1;
    public final f40 m2;
    public boolean m3;
    public final ImageView n0;
    public int n1;
    public final io n2;
    public TLRPC.TL_channels_sendAsPeers n3;
    public final LinearLayout o0;
    public final cd8 o1;
    public final zm o2;
    public final kb8 o3;
    public final ec8 p0;
    public final wp p1;
    public final zm p2;
    public int p3;
    public zn q0;
    public zc8 q1;
    public float q2;
    public final kb8 q3;
    public zn r0;
    public boolean r1;
    public long r2;
    public final ArrayList r3;
    public zm s0;
    public vdb s1;
    public boolean s2;
    public final ArrayList s3;
    public zm t0;
    public boolean t1;
    public boolean t2;
    public boolean t3;
    public boolean u0;
    public boolean u1;
    public boolean u2;
    public boolean u3;
    public boolean v0;
    public boolean v1;
    public boolean v2;
    public final q97 v3;
    public long w0;
    public ec8 w1;
    public vk5 w2;
    public final zm w3;
    public long x0;
    public xo2 x1;
    public final xk8 x2;
    public final zm x3;
    public boolean y0;
    public n18 y1;
    public boolean y2;
    public final zm y3;
    public boolean z0;
    public o18 z1;
    public cc8 z2;
    public float z3;

    /* JADX WARN: Multi-variable type inference failed */
    public dd8(Context context, final dkb dkbVar, bd8 bd8Var, b83 b83Var) {
        super(context, null);
        this.B0 = true;
        this.H0 = new ArrayList();
        this.R0 = -5;
        this.i1 = 1.0f;
        cd8 cd8Var = new cd8(this);
        this.o1 = cd8Var;
        this.Q1 = -1.0f;
        this.R1 = -1.0f;
        this.S1 = -1.0f;
        this.Z1 = ConnectionsManager.generateClassGuid();
        this.o2 = new zm(this);
        this.p2 = new zm(this);
        xk8 xk8Var = new xk8();
        this.x2 = xk8Var;
        this.E2 = 1.0f;
        this.o3 = new kb8(this, (byte) 0);
        this.q3 = new kb8(this, (byte) 1);
        this.r3 = new ArrayList();
        this.s3 = new ArrayList();
        this.v3 = new q97(this, (byte) 8);
        this.w3 = new zm(this);
        this.x3 = new zm(this);
        this.y3 = new zm(this);
        this.A3 = new Path();
        xk8Var.E = new kt4((Object) this, (byte) 21);
        f40 f40Var = new f40();
        f40Var.g = new ArrayList();
        this.m2 = f40Var;
        this.n2 = new io((int[]) null);
        this.V0 = new ArrayList();
        this.W0 = new ArrayList();
        am amVar = new am(this, (byte) 5);
        this.E0 = amVar;
        amVar.B0 = false;
        amVar.A1 = true;
        amVar.y = true;
        amVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.L2 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.N2 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.F0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.G0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        amVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.N0 = new uc0((nvb) null);
        this.j0 = dkbVar;
        this.X0 = bd8Var;
        this.p1 = bd8Var.g;
        this.s1 = qh7.s1(uic.t0).O1();
        bd8Var.l.setColor(-16777216);
        this.N1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.b0 = b83Var;
        setClipChildren(false);
        hc8 hc8Var = new hc8(this, context, this.C0, b83Var, dkbVar);
        this.J0 = hc8Var;
        em0 em0Var = new em0(b83Var, svb.Je, 0.8f);
        this.h3 = em0Var;
        n35 n35Var = new n35();
        n35Var.a(qo2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !fma.e()) {
            this.g3 = null;
        } else {
            q35 q35Var = new q35(n35Var);
            this.g3 = q35Var;
            q35Var.k(ul.M(8.0f));
            n35Var = q35Var;
        }
        wqc wqcVar = new wqc(this);
        nm0 nm0Var = new nm0(n35Var, n35Var, n35Var);
        nm0Var.h = wqcVar;
        nm0Var.i = this;
        this.f3 = nm0Var;
        this.L1 = nm0Var.c(this, em0Var, false);
        lm0 c = nm0Var.c(this, em0Var, false);
        this.M1 = c;
        c.v(ul.M(32.0f));
        kc8 kc8Var = new kc8(this, context, bd8Var, dkbVar);
        this.C0 = kc8Var;
        kc8Var.setClipChildren(false);
        this.K0 = new cy3(this.c2, kc8Var);
        kc8Var.addView(hc8Var, n0f.c(-1.0f, -1));
        oc8 oc8Var = new oc8(this, getContext(), dkbVar.E, dkbVar, b83Var);
        this.k0 = oc8Var;
        oc8Var.b0.setOnClickListener(new lb8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.n0 = imageView;
        imageView.setImageDrawable(bd8Var.m);
        int M = ul.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new lb8(this, (byte) 2));
        imageView.setContentDescription(fg6.M0(2131745132, null));
        b7f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(bd8Var.n);
        imageView2.setPadding(M, M, M, M);
        ec8 ec8Var = new ec8(this, getContext(), (byte) 1);
        this.p0 = ec8Var;
        zn znVar = this.r0;
        if (znVar != null) {
            znVar.setCallback(ec8Var);
        }
        ec8Var.setWillNotDraw(false);
        ec8Var.setOnClickListener(new lb8(this, (byte) 3));
        ec8 ec8Var2 = new ec8(this, getContext(), (byte) 2);
        this.d0 = ec8Var2;
        zn znVar2 = this.q0;
        if (znVar2 != null) {
            znVar2.setCallback(ec8Var2);
        }
        ec8Var2.setWillNotDraw(false);
        byte b = 4;
        ec8Var2.setOnClickListener(new lb8(this, b));
        ec8Var2.setOnLongClickListener(new v0(this, dkbVar, b));
        zdb zdbVar = new zdb(context, bd8Var);
        this.e0 = zdbVar;
        zdbVar.setPadding(M, M, M, M);
        ec8Var2.addView(this.e0, n0f.e(40, 40, 3));
        ec8Var.addView(imageView2, n0f.e(40, 40, 3));
        b7f.b(ec8Var2, 0.3f, 5.0f);
        b7f.b(ec8Var, 0.3f, 5.0f);
        final byte b2 = 1;
        amVar.A1 = true;
        amVar.p0(kc8Var);
        du9 du9Var = new du9(10);
        this.Y0 = du9Var;
        kc8Var.setOutlineProvider(du9Var);
        kc8Var.setClipToOutline(true);
        addView(kc8Var);
        ad8 ad8Var = new ad8(context, cd8Var);
        this.O0 = ad8Var;
        ad8Var.setOnClickListener(new View.OnClickListener(this) { // from class: mb8
            public final /* synthetic */ dd8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                dkb dkbVar2 = dkbVar;
                dd8 dd8Var = this.b;
                switch (b3) {
                    case 0:
                        if (!dd8Var.o1.h()) {
                            dd8Var.R0(true);
                            break;
                        } else {
                            dkbVar2.T();
                            if (!dkb.D1) {
                                qh7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            dd8Var.V.setContentDescription(fg6.M0(!dkb.D1 ? 2131748058 : 2131743446, null));
                            break;
                        }
                    default:
                        long j = uic.h(dd8Var.c2).n;
                        long j2 = dd8Var.b1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                dkbVar2.L(gw1.ga(j2));
                                break;
                            } else {
                                dkbVar2.L(ProfileActivity.a3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = ez6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", dd8Var.b1);
                            dkbVar2.L(new vq6(j3, null));
                            break;
                        }
                }
            }
        });
        kc8Var.addView(ad8Var, n0f.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.D0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.o0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, n0f.r(40, 40, 5));
        linearLayout.addView(ec8Var, n0f.r(40, 40, 5));
        linearLayout.addView(ec8Var2, n0f.r(40, 40, 5));
        addView(linearLayout, n0f.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.T = imageView3;
        imageView3.setImageDrawable(bd8Var.q);
        imageView3.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        imageView3.setBackground(svb.f0(-1, 1, -1));
        imageView3.setContentDescription(fg6.M0(2131754834, null));
        kc8Var.addView(imageView3, n0f.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.U = imageView4;
        imageView4.setImageDrawable(bd8Var.r);
        imageView4.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        imageView4.setBackground(svb.f0(-1, 1, -1));
        imageView4.setContentDescription(fg6.M0(2131754803, null));
        kc8Var.addView(imageView4, n0f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new os7(dkbVar, (byte) 9));
        imageView3.setOnClickListener(new bi(this, b83Var, dkbVar, context, bd8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.V = b6Var;
        kc8Var.addView(b6Var, n0f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        g99 g99Var = new g99(context);
        this.W = g99Var;
        g99Var.setPadding(ul.M(6.0f), ul.M(6.0f), ul.M(6.0f), ul.M(6.0f));
        b6Var.addView(g99Var);
        ImageView imageView5 = new ImageView(context);
        this.a0 = imageView5;
        imageView5.setPadding(ul.M(6.0f), ul.M(6.0f), ul.M(6.0f), ul.M(6.0f));
        imageView5.setImageDrawable(bd8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        phb phbVar = new phb(context);
        this.c0 = phbVar;
        phbVar.setOnClickListener(new lb8(this, (byte) 0));
        kc8Var.addView(phbVar, n0f.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b3 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: mb8
            public final /* synthetic */ dd8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                dkb dkbVar2 = dkbVar;
                dd8 dd8Var = this.b;
                switch (b32) {
                    case 0:
                        if (!dd8Var.o1.h()) {
                            dd8Var.R0(true);
                            break;
                        } else {
                            dkbVar2.T();
                            if (!dkb.D1) {
                                qh7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            dd8Var.V.setContentDescription(fg6.M0(!dkb.D1 ? 2131748058 : 2131743446, null));
                            break;
                        }
                    default:
                        long j = uic.h(dd8Var.c2).n;
                        long j2 = dd8Var.b1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                dkbVar2.L(gw1.ga(j2));
                                break;
                            } else {
                                dkbVar2.L(ProfileActivity.a3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = ez6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", dd8Var.b1);
                            dkbVar2.L(new vq6(j3, null));
                            break;
                        }
                }
            }
        });
        this.P0 = new wfb(this, bd8Var);
        kc8Var.addView(oc8Var, n0f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.m0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        rb8 rb8Var = new rb8(this, context, dkbVar, dkbVar.w, view, frameLayout, dkbVar);
        this.l0 = rb8Var;
        kc8Var.addView(view, n0f.e(-1, yt7.d3, 87));
        kc8Var.addView(rb8Var, n0f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        kc8Var.addView(frameLayout, n0f.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = ul.M(20.0f);
        int o = qo2.o(-1, 100);
        b6Var.setBackground(svb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = ul.M(20.0f);
        int o2 = qo2.o(-1, 100);
        imageView3.setBackground(svb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = ul.M(20.0f);
        int o3 = qo2.o(-1, 100);
        imageView4.setBackground(svb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = ul.M(20.0f);
        int o4 = qo2.o(-1, 100);
        imageView.setBackground(svb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = ul.M(20.0f);
        int o5 = qo2.o(-1, 100);
        ec8Var2.setBackground(svb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = ul.M(20.0f);
        int o6 = qo2.o(-1, 100);
        ec8Var.setBackground(svb.i0(M7, M7, M7, M7, 0, o6, o6));
        cub cubVar = oc8Var.W;
        View m = cubVar.m(context);
        ul.D2(m);
        addView(m);
        cubVar.D = new at1(this, (byte) 2);
        cubVar.Q(this);
    }

    public static void K0(udb udbVar, ImageReceiver imageReceiver, String str) {
        if (udbVar.s) {
            imageReceiver.Y(null, null, sr5.g(udbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(sr5.g(udbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.c2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.o2.c;
        kba kbaVar = this.j0.x;
        return (1.0f - (kbaVar == null ? 0.0f : kbaVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        dkb dkbVar;
        if (!this.o1.f || (dkbVar = this.j0) == null || dkbVar.B0 == null || p0(true)) {
            return 0L;
        }
        return dkbVar.B0.m();
    }

    public final boolean A0() {
        wb8 wb8Var = this.B1;
        if (wb8Var == null) {
            return false;
        }
        boolean z = wb8Var.o3;
        if (z) {
            wb8Var.g2();
        }
        ul.f3(new kb8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        qb8 qb8Var;
        qy0 qy0Var;
        int i;
        qh7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.B1.getTextWithEntities();
        long e = uic.h(this.c2).e();
        TLRPC.Peer l = this.j0.B0.l();
        if (l != null) {
            e = ai3.n(l);
        }
        Context context = getContext();
        int i2 = this.c2;
        String r = ai3.r(i2, this.b1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.k3;
        qb8 qb8Var2 = new qb8(this, (byte) 0);
        b83 b83Var = new b83();
        qy0 qy0Var2 = new qy0(1, (nvb) b83Var, context, false);
        qy0Var2.F();
        qy0Var2.u0 = false;
        LinearLayout j3 = to9.j(context, 1);
        qy0Var2.N = j3;
        int[] iArr = qh7.s1(i2).W3;
        CharSequence j0 = k97.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j2;
            qb8Var = qb8Var2;
            qy0Var = qy0Var2;
            i = ((um[]) spannable.getSpans(0, j0.length(), um.class)).length + ((vx3[]) spannable.getSpans(0, j0.length(), vx3.class)).length;
        } else {
            j = j2;
            qb8Var = qb8Var2;
            qy0Var = qy0Var2;
            i = 0;
        }
        int max = (int) Math.max(messageMinPrice, j <= 0 ? 100L : j);
        int length = (iArr.length / 7) - 1;
        while (true) {
            if (length < 0) {
                break;
            }
            int i3 = length * 7;
            int i4 = iArr[i3];
            int[] iArr2 = iArr;
            int i5 = iArr2[i3 + 2];
            if (i <= iArr2[i3 + 3] && j0.length() <= i5) {
                max = Math.max(max, i4);
                break;
            } else {
                length--;
                iArr = iArr2;
            }
        }
        long[] jArr = {max};
        View g61Var = new g61(null, context, true);
        de6 de6Var = new de6();
        de6Var.c = e;
        de6Var.f = textWithEntities;
        de6Var.g = jArr[0];
        yd6 yd6Var = new yd6(i2, context, true);
        LinearLayout j4 = to9.j(context, 0);
        ld ldVar = new ld(context, fg6.M0(2131748558, null), b83Var);
        j4.addView(ldVar, n0f.q(-1, -1, 1.0f, yt7.w1, 0, 0, 5, 0));
        ld ldVar2 = new ld(context, fg6.M0(2131748559, null), b83Var);
        j4.addView(ldVar2, n0f.q(-1, -1, 1.0f, yt7.w1, 5, 0, 5, 0));
        ld ldVar3 = new ld(context, fg6.M0(2131748560, null), b83Var);
        j4.addView(ldVar3, n0f.q(-1, -1, 1.0f, yt7.w1, 5, 0, 0, 0));
        mk5 mk5Var = new mk5(context, b83Var, r6);
        qb8 qb8Var3 = qb8Var;
        mkc[] mkcVarArr = {new lk5(jArr, g61Var, new ro2[1], de6Var, yd6Var, i2, ldVar, ldVar2, ldVar3, mk5Var, new boolean[]{true}, (byte) 0)};
        yd6Var.set(de6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = qh7.s1(i2).n4.W2.f();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                break;
            }
            int[] iArr4 = iArr3;
            if (iArr3[i7] >= messageMinPrice) {
                if (i7 > 0 && arrayList.isEmpty() && iArr4[i7] > messageMinPrice) {
                    arrayList.add(Integer.valueOf((int) messageMinPrice));
                }
                int i8 = iArr4[i7];
                if (i8 > f) {
                    arrayList.add(Integer.valueOf(f));
                    break;
                } else {
                    arrayList.add(Integer.valueOf(i8));
                    if (iArr4[i7] == f) {
                        break;
                    }
                }
            }
            i7++;
            iArr3 = iArr4;
            i6 = 9;
        }
        if (arrayList.isEmpty() || ((Integer) f10.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        mk5Var.f0 = iArr5;
        mk5Var.setValue((int) jArr[0]);
        j3.addView(mk5Var, n0f.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        mkcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j3.addView(j4, n0f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = svb.j5;
        TextView b = s8f.b(context, 20.0f, i10, true, b83Var);
        to9.q(b, 17, null, 2131748555);
        j3.addView(b, n0f.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = s8f.b(context, 14.0f, i10, false, b83Var);
        b2.setGravity(17);
        to9.r(null, null, 2131748556, new Object[]{r}, b2);
        j3.addView(b2, n0f.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j3.addView(yd6Var, n0f.t(-2, -2, 17, 42, 22, 42, 20));
        j3.addView(g61Var, n0f.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        qy0Var.show();
        g61Var.setOnClickListener(new j05(qb8Var3, jArr, qy0Var, (byte) 4));
    }

    public final void C0() {
        cd8 cd8Var = this.o1;
        if (cd8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = cd8Var.a.id;
        tL_stories_exportStoryLink.peer = qh7.s1(this.c2).j1(this.b1);
        ConnectionsManager.getInstance(this.c2).sendRequest(tL_stories_exportStoryLink, new dc8());
    }

    public final void D0() {
        if (this.B1 == null) {
            return;
        }
        d0();
        this.i2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.i2.X0(-1, true);
        j51 j51Var = this.i2;
        j51Var.a1 = this.b1;
        j51Var.v0();
        this.i2.j0().setText(this.B1.getFieldText());
        ((ujb) this.q1).h(this.i2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.b1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = qh7.s1(this.c2).S0(this.b1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.j0.L(new gw1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((nx9) r5).U == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((fx9) r5).b0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        ne6 ne6Var;
        gl8 gl8Var;
        gl8 gl8Var2;
        if (!this.k1) {
            this.m2.e = null;
            return;
        }
        cd8 cd8Var = this.o1;
        if (!cd8Var.f) {
            if (!cd8Var.e) {
                if4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((ujb) this.q1).c(null, null, 0L, this.m2);
                f40 f40Var = this.m2;
                f40Var.e = null;
                f40Var.a = false;
                return;
            }
            if (cd8Var.c() == null || !new File(this.o1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.o1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.b1;
                    try {
                        document2 = vdb.B(this.c2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.o1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = df4.H(this.c2).G(this.o1.a);
                            }
                            StringBuilder sb = new StringBuilder("?account=");
                            sb.append(this.c2);
                            sb.append("&id=");
                            sb.append(document2.id);
                            sb.append("&hash=");
                            sb.append(document2.access_hash);
                            sb.append("&dc=");
                            sb.append(document2.dc_id);
                            sb.append("&size=");
                            sb.append(document2.size);
                            sb.append("&mime=");
                            sb.append(URLEncoder.encode(document2.mime_type, "UTF-8"));
                            sb.append("&rid=");
                            sb.append(this.o1.a.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(df4.C(document2), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = document2.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(this.o1.a.id);
                            sb.append("&did=");
                            sb.append(this.o1.a.dialogId);
                            Uri parse = Uri.parse("tg://" + df4.s(null, document2) + sb.toString());
                            if4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.r2 = (long) (k97.H0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((ujb) this.q1).c(document, uri, j, this.m2);
                            this.C0.invalidate();
                            return;
                        }
                    } catch (Exception unused2) {
                        document2 = null;
                    }
                } else {
                    document = null;
                    uri = null;
                }
            } else {
                Uri fromFile = Uri.fromFile(new File(this.o1.c()));
                if4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.r2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                if4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((ujb) this.q1).c(document, uri, j, this.m2);
            this.C0.invalidate();
            return;
        }
        zc8 zc8Var = this.q1;
        TL_stories.StoryItem storyItem3 = cd8Var.a;
        long j2 = this.b1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        f40 f40Var2 = this.m2;
        ujb ujbVar = (ujb) zc8Var;
        ujbVar.i(true, true);
        ne6 ne6Var2 = ujbVar.d.B0;
        if (ne6Var2 == null || ne6Var2.b != j2 || !ne6Var2.i(inputGroupCall)) {
            oe6 oe6Var = ujbVar.d.E0;
            if (oe6Var != null) {
                oe6Var.e(j2, null);
                oe6 oe6Var2 = ujbVar.d.E0;
                oe6Var2.getClass();
                tub tubVar = oe6Var2.c;
                if (tubVar != null) {
                    tubVar.a();
                }
                ue6 ue6Var = oe6Var2.e;
                if (ue6Var != null) {
                    if (ue6Var.d != 0 || ue6Var.e != 0) {
                        ue6Var.e = 0;
                        ue6Var.d = 0;
                        ue6Var.requestLayout();
                    }
                    e91 e91Var = oe6Var2.f;
                    e91Var.c = null;
                    e91Var.invalidate();
                }
                oe6Var2.y = false;
                oe6Var2.f(false, false);
            }
            re6 re6Var = re6.E;
            if (re6Var == null || re6Var.b == null || (gl8Var2 = re6Var.a) == null || !gl8Var2.g() || !re6Var.b.i(inputGroupCall)) {
                ne6Var = null;
            } else {
                ne6Var = re6Var.b;
                if (re6Var.a != null) {
                    el8 el8Var = re6Var.e;
                    re6Var.e = null;
                    qe6 qe6Var = re6Var.d;
                    if (qe6Var != null) {
                        qe6Var.a = null;
                    }
                    te6 te6Var = re6Var.f;
                    re6Var.f = null;
                    re6Var.a.a(new j75(el8Var, te6Var, (byte) 8));
                }
            }
            dkb dkbVar = ujbVar.d;
            ne6 ne6Var3 = dkbVar.B0;
            if (ne6Var3 != null && ne6Var3 != ne6Var) {
                if (ne6Var3.n || re6.a(ne6Var3)) {
                    if (ne6Var == null) {
                        dkb dkbVar2 = ujbVar.d;
                        oe6 oe6Var3 = dkbVar2.E0;
                        ne6 ne6Var4 = dkbVar2.B0;
                        if (ne6Var4 instanceof nx9) {
                            ue6 ue6Var2 = oe6Var3.e;
                            if (ue6Var2 != null) {
                            }
                        } else if (ne6Var4 instanceof fx9) {
                            tub tubVar2 = oe6Var3.c;
                            if (tubVar2 == null) {
                                tubVar2 = null;
                            }
                            if (tubVar2 != null) {
                            }
                        } else {
                            oe6Var3.getClass();
                        }
                    }
                    ujbVar.d.B0.d();
                } else {
                    ujbVar.d.B0.h();
                }
                dkbVar = ujbVar.d;
                dkbVar.B0 = null;
            }
            if (ne6Var != null) {
                dkbVar.B0 = ne6Var;
            }
            re6 re6Var2 = re6.E;
            if (re6Var2 != null && (gl8Var = re6Var2.a) != null && gl8Var.g()) {
                re6Var2.a.b();
            }
            dkb dkbVar3 = ujbVar.d;
            ckb ckbVar = dkbVar3.A0;
            if (ckbVar != null) {
                ckbVar.release(null);
                dkbVar3 = ujbVar.d;
                dkbVar3.A0 = null;
            }
            f40 f40Var3 = dkbVar3.G0;
            if (f40Var3 != null) {
                f40Var3.c = null;
                f40Var3.b = null;
                f40Var3.a = false;
                f40Var3.e = null;
                f40Var3.f = null;
                f40Var3.d = null;
                f40Var3.m();
                dkbVar3 = ujbVar.d;
                dkbVar3.G0 = null;
            }
            if (dkbVar3.B0 == null) {
                ne6 ne6Var5 = ne6.N;
                if (ne6Var5 == null || !ne6Var5.i(inputGroupCall)) {
                    dkb dkbVar4 = ujbVar.d;
                    dkbVar4.B0 = ne6.g(ujbVar.c, dkbVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    ujbVar.d.B0 = ne6.N;
                }
            }
            dkb dkbVar5 = ujbVar.d;
            dkbVar5.E0.a(dkbVar5.B0);
            dkb dkbVar6 = ujbVar.d;
            ne6 ne6Var6 = dkbVar6.B0;
            re6 re6Var3 = re6.E;
            if (re6Var3 == null) {
                re6Var3 = new re6();
                re6.E = re6Var3;
            }
            gl8 gl8Var3 = re6Var3.a;
            if (gl8Var3 != null && gl8Var3.f()) {
                gl8 gl8Var4 = re6Var3.a;
                if (gl8Var4.c != 0) {
                    if (re6Var3.b != ne6Var6) {
                        gl8Var4.b();
                    }
                    dkb dkbVar7 = ujbVar.d;
                    dkbVar7.G0 = f40Var2;
                    f40Var2.a = false;
                    f40Var2.e = dkbVar7.z0;
                    f40Var2.f = dkbVar7.E0.getVideoTextureView();
                    dkb dkbVar8 = ujbVar.d;
                    f40 f40Var4 = dkbVar8.G0;
                    oe6 oe6Var4 = dkbVar8.E0;
                    oe6Var4.getClass();
                    f40Var4.d = null;
                    f40Var4.b = dkbVar8.B0;
                    oe6Var4.e(j2, f40Var4);
                    ujbVar.d.G0.m();
                }
            }
            re6Var3.c = dkbVar6;
            re6Var3.c(ne6Var6);
            gl8 gl8Var5 = re6Var3.a;
            if (gl8Var5 == null || !gl8Var5.f()) {
                re6Var3.a = ke3.b().h(re6Var3);
            }
            pe6 pe6Var = re6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.H1;
            LaunchActivity launchActivity2 = re6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.a1.remove(pe6Var);
                }
                re6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.a1.add(pe6Var);
                }
            }
            re6Var3.a.e();
            dkb dkbVar72 = ujbVar.d;
            dkbVar72.G0 = f40Var2;
            f40Var2.a = false;
            f40Var2.e = dkbVar72.z0;
            f40Var2.f = dkbVar72.E0.getVideoTextureView();
            dkb dkbVar82 = ujbVar.d;
            f40 f40Var42 = dkbVar82.G0;
            oe6 oe6Var42 = dkbVar82.E0;
            oe6Var42.getClass();
            f40Var42.d = null;
            f40Var42.b = dkbVar82.B0;
            oe6Var42.e(j2, f40Var42);
            ujbVar.d.G0.m();
        }
        this.C0.invalidate();
    }

    public final void G0() {
        cd8 cd8Var = this.o1;
        TL_stories.StoryItem storyItem = cd8Var.a;
        if ((storyItem == null && cd8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = cd8Var.f();
        boolean z = cd8Var.e;
        if (f == null || !f.exists()) {
            P0();
            return;
        }
        MediaController.g0(f.toString(), getContext(), z ? 1 : 0, null, null, new ua((byte) 4, this, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(Uri uri) {
        TL_stories.StoryItem storyItem;
        String str;
        int indexOf;
        Uri parse;
        String str2;
        if (uri == null || (storyItem = this.o1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        String uri2 = uri.toString();
        boolean z = true;
        if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
            try {
                str = uri2.split("/1/")[1];
                indexOf = str.indexOf("/ACTUAL");
            } catch (Exception e) {
                if4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String T0 = ul.T0(parse);
                if (j21.b) {
                    if (T0 == null) {
                        String uri3 = parse.toString();
                        String q = MediaController.q(-1L, parse, "file");
                        if (q == null) {
                            O0();
                            return;
                        }
                        str2 = uri3;
                        T0 = q;
                        z = false;
                        if (z) {
                            vea.S(getAccountInstance(), null, null, parse, null, null, this.b1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            vea.S(getAccountInstance(), T0, str2, null, null, null, this.b1, null, null, storyItem, null, true, null, null);
                            return;
                        }
                    }
                    z = false;
                }
                str2 = T0;
                if (z) {
                }
            }
        }
        parse = uri;
        String T02 = ul.T0(parse);
        if (j21.b) {
        }
        str2 = T02;
        if (z) {
        }
    }

    public final void I0(long j, boolean z) {
        if (this.k1 != z) {
            this.k1 = z;
            g99 g99Var = this.W;
            if (z) {
                if (this.j0.a && Build.VERSION.SDK_INT < 33) {
                    dkb dkbVar = ((ujb) this.q1).d;
                    dkbVar.l1 = true;
                    dkbVar.U();
                    q97 q97Var = this.v3;
                    ul.r(q97Var);
                    ul.f3(q97Var, 100L);
                }
                F0(j);
                X0();
                g99Var.setAnimation(this.X0.u);
                this.k1 = true;
                this.O0.a.getImageReceiver().v0(true, true);
                cd8 cd8Var = this.o1;
                if (cd8Var.a != null) {
                    if4.b("StoryViewer displayed story dialogId=" + this.b1 + " storyId=" + cd8Var.a.id + " " + cd8Var.d());
                }
            } else {
                Z();
                g99Var.a();
                this.L0 = null;
                this.l2 = false;
                this.o2.e(true, 0.0f);
                this.C0.invalidate();
                invalidate();
                a0();
                dkb dkbVar2 = ((ujb) this.q1).d;
                dkbVar2.I0 = false;
                dkbVar2.U();
            }
            this.E0.T(this.k1 ? 3 : 2);
            this.F0.T(this.k1 ? 2 : 0);
            this.G0.T(this.k1 ? 2 : 0);
            if (this.c1 || this.d1) {
                vdb vdbVar = this.s1;
                long j2 = this.b1;
                boolean z2 = this.k1;
                qm6 qm6Var = vdbVar.m;
                frc frcVar = (frc) qm6Var.f(j2);
                if (frcVar == null) {
                    frcVar = new frc(vdbVar.a, j2, vdbVar);
                    qm6Var.k(j2, frcVar);
                }
                frcVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.b1 != j) {
            cd8 cd8Var = this.o1;
            cd8Var.b = null;
            cd8Var.a = null;
        }
        this.b1 = j;
        this.Z0 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.j0.Q0;
        vdb vdbVar = this.s1;
        boolean z = true;
        if (peerStories != null) {
            vdbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = vdbVar.x(j);
        if (x == null) {
            x = vdbVar.y(j);
        } else {
            z = false;
        }
        vdbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.l3 && this.m3 == z2) {
            return;
        }
        this.l3 = j;
        this.m3 = z2;
        ad8 ad8Var = this.O0;
        if (j < 0) {
            TLRPC.Chat M0 = qh7.s1(this.c2).M0(Long.valueOf(-j));
            ig0 ig0Var = ad8Var.b;
            ig0 ig0Var2 = ad8Var.b;
            ig0Var.l(ul.C2(M0 == null ? "" : M0.title), false);
            if (M0 == null || !M0.verified) {
                ig0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(yt7.d4);
            uo2 uo2Var = new uo2(mutate, null);
            uo2Var.x = true;
            int M = ul.M(16.0f);
            int M2 = ul.M(16.0f);
            uo2Var.h = M;
            uo2Var.n = M2;
            ig0Var2.i(uo2Var);
            return;
        }
        if (this.c1 && !z2) {
            ad8Var.b.l(fg6.M0(2131745314, null), false);
            ad8Var.b.i(null);
            return;
        }
        TLRPC.User X1 = qh7.s1(this.c2).X1(Long.valueOf(j));
        if (X1 == null || !X1.verified) {
            ad8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(yt7.d4);
            uo2 uo2Var2 = new uo2(mutate2, null);
            uo2Var2.x = true;
            int M3 = ul.M(16.0f);
            int M4 = ul.M(16.0f);
            uo2Var2.h = M3;
            uo2Var2.n = M4;
            ad8Var.b.i(uo2Var2);
        }
        if (X1 != null) {
            ad8Var.b.l(yx3.m(ul.C2(nx2.p(X1)), ad8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            ad8Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, jaa jaaVar) {
        this.M0 = f;
        this.a3 = 1.0f / f2;
        if (this.L0 != jaaVar) {
            this.L0 = jaaVar;
            if (jaaVar != null) {
                ImageReceiver imageReceiver = jaaVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    am amVar = this.E0;
                    amVar.d0 = null;
                    amVar.a1.setShader(null);
                    amVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        cd8 cd8Var = this.o1;
        if (cd8Var.a != null) {
            dkb dkbVar = this.j0;
            if (dkbVar.f != null) {
                String b = cd8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, fg6.M0(2131744445, null)), 500);
                    return;
                }
                cc8 cc8Var = new cc8(this, dkbVar.f.getContext(), b, b, qh7.s1(this.c2).l5() && (!(this.d1 || ijc.C(this.b1)) || se2.t0(this.d1 ? qh7.s1(this.c2).M0(Long.valueOf(-this.b1)) : null)), new tv0(this.b0, (byte) 5));
                this.z2 = cc8Var;
                cc8Var.Z1 = true;
                TL_stories.StoryItem storyItem = cd8Var.a;
                storyItem.dialogId = this.b1;
                cc8Var.w2 = storyItem;
                cc8Var.j2 = new xu4((Object) this, (byte) 20);
                ((ujb) this.q1).h(cc8Var);
            }
        }
    }

    public final void O0() {
        kc8 kc8Var = this.C0;
        b83 b83Var = this.b0;
        new h41(kc8Var, b83Var).t(fg6.M0(2131743430, null), b83Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
        String M0 = fg6.M0(R.string.AppName, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
        wdVar.U = fg6.M0(2131746893, null);
        ((ujb) this.q1).h(wdVar);
    }

    public final void Q0(boolean z) {
        if (this.S2 != z) {
            cd8 cd8Var = this.o1;
            if (cd8Var.a != null) {
                this.S2 = z;
                byte b = 0;
                if (z) {
                    this.R2.setVisibility(0);
                }
                this.R2.setStoryItem(cd8Var.a);
                dkb dkbVar = ((ujb) this.q1).d;
                dkbVar.p1 = z;
                dkbVar.U();
                if (!z) {
                    if (this.R2.getReactionsWindow() != null) {
                        this.R2.getReactionsWindow().e();
                    }
                    this.R2.animate().alpha(0.0f).setDuration(150L).setListener(new ub8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T2, z ? 1.0f : 0.0f);
                this.R2.setTransitionProgress(this.T2);
                ofFloat.addUpdateListener(new ob8(this, (byte) 1));
                ofFloat.addListener(new tb8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(n63.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.g0 == null) {
            uk5 uk5Var = new uk5(getContext(), 1);
            uk5Var.o(1.0f, -56.0f);
            this.g0 = uk5Var;
            uk5Var.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
            this.C0.addView(this.g0, n0f.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.g0.u(fg6.M0(z ? 2131744203 : 2131744053, null));
        this.g0.w();
    }

    public final void S0() {
        if (this.g1) {
            return;
        }
        byte b = 1;
        if (this.e1) {
            if (this.i3 != null && this.j3 != null) {
                z86.i1(new uv0(this, (byte) 9), this.i3, this.j3, this.b1, true);
                return;
            }
            dkb dkbVar = this.j0;
            if (dkbVar != null) {
                dkbVar.k1 = true;
                dkbVar.U();
            }
            qh7.s1(this.c2).G0().a(this.b1, new qb8(this, b));
            return;
        }
        wb8 wb8Var = this.B1;
        int i = -this.R0;
        this.R0 = i;
        ul.C3(i, wb8Var, null);
        by0.E.a();
        String r = this.b1 >= 0 ? ijc.r(qh7.s1(this.c2).X1(Long.valueOf(this.b1))) : "";
        boolean N3 = qh7.s1(this.c2).N3();
        b83 b83Var = this.b0;
        kc8 kc8Var = this.C0;
        (N3 ? new h41(kc8Var, b83Var).Q(R.raw.star_premium_2, 36, ul.U2(fg6.a0(null, null, 2131743355, r))) : new h41(kc8Var, b83Var).K(R.raw.star_premium_2, ul.U2(fg6.a0(null, null, 2131743355, r)), fg6.M0(2131743356, null), new kb8(this, (byte) 11))).j();
    }

    public final boolean T0(boolean z) {
        if (this.j0.R0) {
            z = !z;
        }
        int i = this.j1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.j1++;
                W0(false);
                return true;
            }
        } else if (i > 0) {
            this.j1 = i - 1;
            W0(false);
            return true;
        }
        return false;
    }

    public final void U(boolean z) {
        dd8 currentPeerView;
        r rVar = this.j2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.b1;
        TL_stories.StoryItem storyItem = this.o1.a;
        dkb dkbVar = this.j0;
        dkbVar.getClass();
        if (j != 0 && storyItem != null) {
            dkb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.I2 = true;
        tjb tjbVar = dkbVar.o0;
        if (tjbVar != null && (currentPeerView = tjbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            z31 J = new h41(this.C0, this.b0).J(R.raw.forward, fg6.M0(2131748227, null), fg6.M0(2131743146, null), 5000, false, new kb8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        qh7.s1(this.c2).r0(this.b1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.c2;
        if (j > 0) {
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            chat = X1;
        } else {
            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            chat = M0;
        }
        ul.f3(new yt0(this, qh7.s1(this.c2), j, !z, str, chat), 200L);
    }

    public final void V() {
        zdb zdbVar = this.e0;
        zdbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new il(zdbVar, (byte) 1)).setDuration(150L).start();
        int M = ul.M(8.0f);
        zdb zdbVar2 = new zdb(getContext(), this.X0);
        this.e0 = zdbVar2;
        zdbVar2.setPadding(M, M, M, M);
        this.e0.setAlpha(0.0f);
        this.e0.setScaleX(0.8f);
        this.e0.setScaleY(0.8f);
        this.e0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.d0.addView(this.e0, n0f.e(40, 40, 3));
        this.Q2 = false;
    }

    public final void V0() {
        if (qh7.s1(this.c2).l5()) {
            File f = this.o1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            cc8 cc8Var = this.z2;
            if (cc8Var != null) {
                cc8Var.dismiss();
            }
            ul.f3(new kb8(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.C3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D3, z ? 1.0f : 0.0f);
        this.C3 = ofFloat;
        ofFloat.addUpdateListener(new ob8(this, (byte) 2));
        this.C3.addListener(new tb8(this, z, (byte) 1));
        this.C3.setDuration(420L);
        this.C3.setInterpolator(n63.h);
        this.C3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, jbc.C0()))) goto L413;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x093a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0975  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x09b4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0b39  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0b53  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0b7c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0bc2  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0c13  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0c5a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0c92  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0cdd  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0cf6  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0d70  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0d8f  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0da4  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0dbe A[EDGE_INSN: B:316:0x0dbe->B:317:0x0dbe BREAK  A[LOOP:0: B:305:0x0d98->B:314:0x0dbb], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0dce  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0ddd  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0e47  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0e8c  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0e9b  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0ec0  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0f5e  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0f95  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0faa  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0fd0  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0ff1  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x1026  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x1044  */
    /* JADX WARN: Removed duplicated region for block: B:415:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x1006  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0f08  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0e95  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0e5a  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0e3e  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0d29  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0c61  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0c73  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x09fb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:702:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:708:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:714:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x05e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x090e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W0(boolean z) {
        TL_stories.StoryItem storyItem;
        udb udbVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        akb akbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        udb udbVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        ufb ufbVar;
        ufb ufbVar2;
        dkb dkbVar;
        boolean z7;
        wb8 wb8Var;
        udb udbVar3;
        z31 z31Var;
        TL_stories.StoryItem storyItem5;
        udb udbVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        ne6 ne6Var;
        TLRPC.MessageMedia messageMedia2;
        uk5 uk5Var;
        uk5 uk5Var2;
        odb odbVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        cd8 cd8Var;
        zc8 zc8Var;
        boolean z8;
        LinearLayout linearLayout;
        wb8 wb8Var2;
        byte b3;
        wb8 wb8Var3;
        b12 b12Var;
        xo2 xo2Var;
        mo7 mo7Var;
        cd8 cd8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        udb udbVar5;
        udb udbVar6;
        uk5 uk5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        cd8 cd8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        ne6 ne6Var2;
        boolean z12;
        dkb dkbVar2;
        ne6 ne6Var3;
        String str;
        ne6 ne6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        udb udbVar7;
        TLRPC.MessageMedia messageMedia3;
        odb odbVar2;
        if (this.V0.isEmpty() && this.W0.isEmpty()) {
            return;
        }
        this.v2 = true;
        cd8 cd8Var4 = this.o1;
        TL_stories.StoryItem storyItem12 = cd8Var4.a;
        udb udbVar8 = cd8Var4.b;
        String s = meb.s();
        this.z0 = false;
        this.C2 = false;
        int i7 = this.j1;
        boolean z13 = this.t1;
        boolean z14 = this.u1;
        boolean z15 = this.v1;
        dkb dkbVar3 = this.j0;
        if (dkbVar3 == null || (odbVar2 = dkbVar3.O0) == null || odbVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.V0.size()) ? null : (TL_stories.StoryItem) this.V0.get(i7);
            int size = i7 - this.V0.size();
            udbVar = (size < 0 || size >= this.W0.size()) ? null : (udb) this.W0.get(size);
        } else {
            udbVar = (i7 < 0 || i7 >= this.W0.size()) ? null : (udb) this.W0.get(i7);
            int size2 = i7 - this.W0.size();
            storyItem = (size2 < 0 || size2 >= this.V0.size()) ? null : (TL_stories.StoryItem) this.V0.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.o1.c = null;
        if (udbVar != null) {
            this.u1 = false;
            boolean z16 = udbVar.J;
            this.v1 = z16;
            this.t1 = !z16;
            am amVar = this.E0;
            amVar.B0 = false;
            amVar.t1 = (short) 150;
            Bitmap bitmap = udbVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (udbVar.s || udbVar.I) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                udbVar7 = udbVar;
                this.E0.Y(null, null, sr5.g(udbVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                udbVar7 = udbVar;
                this.E0.Y(null, null, sr5.g(udbVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            cd8 cd8Var5 = this.o1;
            cd8Var5.b = udbVar7;
            cd8Var5.j = null;
            cd8Var5.i = null;
            cd8Var5.a = null;
            cd8Var5.d = false;
            cd8Var5.e = cd8Var5.j();
            TL_stories.StoryItem storyItem14 = cd8Var5.a;
            cd8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.J0.d(null, mgb.a(udbVar7.c), this.K0);
            this.u2 = false;
            this.t2 = false;
            this.s2 = false;
        } else {
            i = i7;
            z2 = z13;
            z3 = z14;
            z4 = z15;
            this.t1 = false;
            this.u1 = false;
            this.v1 = false;
            if (storyItem13 == null) {
                dkb dkbVar4 = this.j0;
                if (dkbVar4 != null) {
                    dkbVar4.o(true);
                    return;
                }
                return;
            }
            udb s2 = this.s1.s(this.b1, storyItem13);
            if (s2 != null) {
                this.u1 = true;
                am amVar2 = this.E0;
                amVar2.B0 = false;
                amVar2.t1 = this.I0 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    udbVar2 = s2;
                    amVar2.Z(null, null, sr5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    udbVar2 = s2;
                    amVar2.Z(null, null, sr5.g(str2), s, null, 0L, null, null, 0);
                }
                cd8 cd8Var6 = this.o1;
                cd8Var6.b = udbVar2;
                cd8Var6.j = null;
                cd8Var6.i = null;
                cd8Var6.a = null;
                cd8Var6.d = false;
                cd8Var6.e = cd8Var6.j();
                TL_stories.StoryItem storyItem15 = cd8Var6.a;
                cd8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.J0.d(null, mgb.a(udbVar2.c), this.K0);
                this.o1.c = storyItem13;
                this.u2 = false;
                this.t2 = false;
                this.s2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && k97.K4(messageMedia4.getDocument());
                storyItem13.dialogId = this.b1;
                am amVar3 = this.E0;
                amVar3.B0 = z3;
                amVar3.t1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.C2 = true;
                    qh7.s1(this.c2).O1().o(storyItem13.id, this.b1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? rr5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (rr5.z().F(sr5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.E0.Y(null, null, sr5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.E0.Y(null, null, sr5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? rr5.i(photo.sizes) : null;
                            am amVar4 = this.E0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                amVar4.Z(sr5.g(str4), s, sr5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                amVar4.Z(sr5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        dkb dkbVar5 = this.j0;
                        Drawable t = ((dkbVar5.O0 != null || dkbVar5.N0) && (akbVar = dkbVar5.t0) != null && (imageReceiver = akbVar.c) != null && akbVar.o == storyItem13.id) ? imageReceiver.t() : null;
                        storyItem13.dialogId = this.b1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize v = df4.v(1000, messageMedia7.getDocument().thumbs);
                            if (t == null) {
                                t = rr5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.E0.Y(null, null, sr5.b(vdb.B(this.c2, storyItem13)), s.concat("_pframe"), sr5.c(v, storyItem13.media.getDocument()), s, t, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.E0.f();
                            } else {
                                if (t == null) {
                                    t = rr5.i(arrayList);
                                }
                                TLRPC.PhotoSize v2 = df4.v(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                df4.v(800, photo2.sizes);
                                am amVar5 = this.E0;
                                sr5 i10 = sr5.i(v2, photo2);
                                z6 = z5;
                                amVar5.Y(null, null, i10, s, null, null, t, 0L, null, storyItem13, 0);
                            }
                        }
                    }
                    z6 = z5;
                }
                storyItem13.dialogId = this.b1;
                this.J0.c(z ? null : storyItem13, this.K0);
                this.o1.k(storyItem13);
                boolean z19 = (this.C2 || (storyItem3 = this.o1.a) == null || (storyItem3 instanceof TL_stories.TL_storyItemDeleted) || (storyItem3 instanceof TL_stories.TL_storyItemSkipped)) ? false : true;
                this.u2 = z19;
                this.s2 = z19;
                if (z19) {
                    z19 = this.o1.a() && this.o1.a.isPublic;
                    this.s2 = z19;
                }
                if (z19) {
                    TL_stories.StoryItem storyItem16 = this.o1.a;
                    z19 = storyItem16.pinned || !meb.w(this.c2, storyItem16);
                    this.s2 = z19;
                }
                this.t2 = z19;
                if (z19 && this.d1) {
                    TLRPC.Chat M0 = qh7.s1(this.c2).M0(Long.valueOf(-this.b1));
                    this.t2 = M0 != null && se2.t0(M0);
                }
                if (this.u2) {
                    boolean z20 = this.d1;
                    int i11 = this.c2;
                    if (z20) {
                        TLRPC.Chat M02 = qh7.s1(i11).M0(Long.valueOf(-this.b1));
                        this.u2 = (M02 == null || se2.K(M02, false) == null) ? false : true;
                    } else {
                        TLRPC.User X1 = qh7.s1(i11).X1(Long.valueOf(this.b1));
                        this.u2 = (X1 == null || ijc.p(X1) == null || !this.o1.a.isPublic) ? false : true;
                    }
                }
                xv7.l0.b(new nv7(xv7.n(this.c2), this.b1, storyItem13.id, (byte) 1));
                storyItem4 = this.o1.a;
                if (storyItem4 != null && !z) {
                    this.j0.P0 = storyItem4.id;
                }
                this.j0.o0.A();
                this.y2 = true;
                if (!this.c1 || this.d1) {
                    c1(false);
                }
                cd8 cd8Var7 = this.o1;
                TL_stories.StoryItem storyItem17 = cd8Var7.a;
                udb udbVar9 = cd8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (udbVar9 == null || (ufbVar = udbVar9.c) == null) ? 0 : ufbVar.f) == (storyItem12 == null ? storyItem12.id : (udbVar8 == null || (ufbVar2 = udbVar8.c) == null) ? 0 : ufbVar2.f) && (udbVar8 == null || storyItem17 == null || !TextUtils.equals(udbVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.u1 == z6 && this.t1 == z2 && this.v1 == z4)) ? false : true;
                dkbVar = this.j0;
                if (dkbVar != null && (ne6Var4 = dkbVar.B0) != null) {
                    i6 = this.p3;
                    groupCall = ne6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((udbVar8 != null || (str = udbVar8.e) == null || !str.equals(this.o1.c())) && (storyItem12 == null || (storyItem5 = this.o1.a) == null || storyItem12.id != storyItem5.id)) {
                            wb8Var = this.B1;
                            if (wb8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(wb8Var.getEditField().getText())) {
                                    dkb dkbVar6 = this.j0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.B1.getEditField().getText();
                                    dkbVar6.getClass();
                                    dkb.N(j2, storyItem12, text);
                                }
                                fw3 editField = this.B1.getEditField();
                                dkb dkbVar7 = this.j0;
                                long j3 = this.b1;
                                TL_stories.StoryItem storyItem18 = this.o1.a;
                                dkbVar7.getClass();
                                editField.setText(dkb.y(j3, storyItem18));
                                boolean z23 = this.o1.f;
                                wb8 wb8Var4 = this.B1;
                                if (z23) {
                                    wb8Var4.F1(false, false, false);
                                } else {
                                    wb8Var4.F1(true, true, false);
                                }
                            }
                            if (this.o1.f) {
                                z0();
                            }
                            this.K0.c();
                            this.w0 = 0L;
                            this.y0 = false;
                            udbVar3 = this.o1.b;
                            if (udbVar3 != null) {
                                i99 i99Var = this.O0.d;
                                if (i99Var != null) {
                                    i99Var.e(false, udbVar3.h);
                                }
                                this.O0.a.invalidate();
                            } else if (!z22) {
                                this.O0.h = 0.0f;
                            }
                            kc8 kc8Var = this.C0;
                            z31Var = z31.x;
                            if (z31Var != null && z31Var.h == kc8Var) {
                                z31Var.b();
                            }
                            this.k0.J();
                            a0();
                            z7 = true;
                        }
                        if (!z7 || (udbVar8 != null && this.o1.b == null)) {
                            this.O0.setOnSubtitleClick(null);
                            this.p3 = 0;
                            L0(this.b1, false, this.o1.f);
                            udbVar4 = this.o1.b;
                            if (udbVar4 != null) {
                                charSequence2 = udbVar4.J ? fg6.L0(2131750802) : meb.u(this.O0.c[0], this.u1);
                            } else {
                                boolean u0 = u0();
                                cd8 cd8Var8 = this.o1;
                                if (u0) {
                                    TL_stories.StoryItem storyItem19 = cd8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = fg6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = fg6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        dkb dkbVar8 = this.j0;
                                        if (dkbVar8 != null && (odbVar = dkbVar8.O0) != null && (storyItem7 = this.o1.a) != null && odbVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new ro2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.O0.b(charSequence, z22);
                                    }
                                    uk5Var = this.f0;
                                    if (uk5Var != null) {
                                        uk5Var.f(false);
                                    }
                                    uk5Var2 = this.g0;
                                    if (uk5Var2 != null) {
                                        uk5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = cd8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.L0(2131748569));
                                        spannableStringBuilder.setSpan(new vd6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        dkb dkbVar9 = this.j0;
                                        if (dkbVar9 == null || (ne6Var = dkbVar9.B0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = ne6Var.s;
                                            i2 = 1;
                                            this.p3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) fg6.I(Math.max(i2, this.p3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = fg6.L0(2131752618);
                                    } else {
                                        b2 = 2;
                                        if (cd8Var8.g() != null) {
                                            ueb g = this.o1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new ro2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                jd0 jd0Var = new jd0(15.0f, this.c2, this.O0.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(jd0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.c2;
                                                if (longValue > 0) {
                                                    TLRPC.User X12 = qh7.s1(i12).X1(g.b);
                                                    jd0Var.e(X12);
                                                    spannableStringBuilder2.append((CharSequence) ijc.r(X12));
                                                } else {
                                                    TLRPC.Chat M03 = qh7.s1(i12).M0(Long.valueOf(-g.b.longValue()));
                                                    jd0Var.b(M03);
                                                    if (M03 != null) {
                                                        spannableStringBuilder2.append((CharSequence) M03.title);
                                                    }
                                                }
                                            } else {
                                                String str5 = this.o1.a.fwd_from.from_name;
                                                if (str5 != null) {
                                                    spannableStringBuilder2.append((CharSequence) str5);
                                                }
                                            }
                                            this.O0.setOnSubtitleClick(new hy5(this, g, (byte) 19));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            ur3 ur3Var = new ur3();
                                            ur3Var.b = ul.M(1.5f);
                                            ur3Var.c = 5.0f;
                                            spannableString4.setSpan(ur3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) fg6.P(this.o1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.e1 || (storyItem6 = this.o1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = fg6.X(this.o1.a.date);
                                                String str6 = X;
                                                if (this.o1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    ur3 ur3Var2 = new ur3();
                                                    ur3Var2.b = ul.M(1.5f);
                                                    ur3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(ur3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) fg6.L0(2131751168));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                jd0 jd0Var2 = new jd0(15.0f, this.c2, this.O0.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(jd0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = ai3.n(this.o1.a.from_id);
                                                int i13 = this.c2;
                                                if (n > 0) {
                                                    TLRPC.User X13 = qh7.s1(i13).X1(Long.valueOf(n));
                                                    jd0Var2.e(X13);
                                                    spannableStringBuilder3.append((CharSequence) ijc.r(X13));
                                                } else {
                                                    TLRPC.Chat M04 = qh7.s1(i13).M0(Long.valueOf(-n));
                                                    jd0Var2.b(M04);
                                                    if (M04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) M04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.O0.setOnSubtitleClick(new qz(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                ur3 ur3Var3 = new ur3();
                                                ur3Var3.b = ul.M(1.5f);
                                                ur3Var3.c = 5.0f;
                                                spannableString6.setSpan(ur3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) fg6.P(this.o1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    uk5Var = this.f0;
                                    if (uk5Var != null) {
                                    }
                                    uk5Var2 = this.g0;
                                    if (uk5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            uk5Var = this.f0;
                            if (uk5Var != null) {
                            }
                            uk5Var2 = this.g0;
                            if (uk5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        cd8 cd8Var9 = this.o1;
                        storyItem8 = cd8Var9.a;
                        if (storyItem12 == storyItem8 && udbVar8 == cd8Var9.b) {
                        }
                        this.o1.l();
                        cd8Var = this.o1;
                        if ((!cd8Var.g || storyItem12 != cd8Var.a) && (zc8Var = this.q1) != null) {
                            dkb dkbVar10 = ((ujb) zc8Var).d;
                            dkbVar10.Z0 = false;
                            dkbVar10.U();
                        }
                        cd8 cd8Var10 = this.o1;
                        z8 = (cd8Var10.f || (dkbVar2 = this.j0) == null || (ne6Var3 = dkbVar2.B0) == null || !cd8Var10.i(ne6Var3.j()) || !this.j0.B0.e()) ? false : true;
                        if (z8 != this.g1) {
                            this.g1 = z8;
                            if (z8) {
                                j0();
                            }
                            if (this.G1 != null && (this.f1 || this.g1)) {
                                Y0();
                            }
                            wb8 wb8Var5 = this.B1;
                            if (wb8Var5 != null) {
                                wb8Var5.setEnabled((!this.f1 || this.o1.f) && !this.g1);
                                z12 = true;
                                this.B1.F2(true);
                            } else {
                                z12 = true;
                            }
                            b0(z12);
                        }
                        linearLayout = this.G1;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(((!this.f1 || this.o1.f) && !this.g1) ? 8 : 0);
                        }
                        if (this.C2) {
                            n0();
                            k0();
                            this.A2.setVisibility(0);
                            this.B2.setVisibility(0);
                            this.u2 = false;
                            this.t2 = false;
                            this.s2 = false;
                            wb8 wb8Var6 = this.B1;
                            if (wb8Var6 != null) {
                                wb8Var6.setVisibility(8);
                            }
                            ec8 ec8Var = this.w1;
                            if (ec8Var != null) {
                                ec8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.o0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat M05 = this.b1 < j ? qh7.s1(this.c2).M0(Long.valueOf(-this.b1)) : null;
                            if (this.o1.f) {
                                if (this.B1 == null) {
                                    f0();
                                }
                                e0();
                                i0();
                                h0();
                                b3 = 0;
                                this.B1.setVisibility(0);
                            } else {
                                if ((ijc.C(this.b1) || u0()) && (wb8Var2 = this.B1) != null) {
                                    wb8Var2.setVisibility(8);
                                } else if (!this.c1 && ((!this.d1 || (this.e1 && (se2.q(M05) || se2.s0(M05)))) && (wb8Var3 = this.B1) != null)) {
                                    b3 = 0;
                                    wb8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            wb8 wb8Var7 = this.B1;
                            if (wb8Var7 != null) {
                                wb8Var7.setOnSendButtonLongClick(this.o1.f ? new nb8(this, b3) : null);
                                wb8 wb8Var8 = this.B1;
                                boolean z24 = this.o1.f;
                                p0(true);
                                wb8Var8.T1(z24);
                                this.B1.a2(this.o1.f && !p0(true) && (this.V1 || this.B1.X0), true);
                            }
                            if (this.f1 && this.G1 == null) {
                                j0();
                            }
                            if (this.G1 != null) {
                                if (this.f1 || this.g1) {
                                    Y0();
                                }
                                this.G1.setVisibility(((!this.f1 || this.o1.f) && !this.g1) ? 8 : 0);
                            }
                            wb8 wb8Var9 = this.B1;
                            if (wb8Var9 != null) {
                                wb8Var9.setEnabled((!this.f1 || this.o1.f) && !this.g1);
                            }
                            ec8 ec8Var2 = this.w1;
                            if (ec8Var2 != null) {
                                ec8Var2.setVisibility((!this.c1 || this.o1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.A2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (ijc.C(this.b1)) {
                                k0();
                                this.B2.setVisibility(0);
                            } else {
                                zb zbVar = this.B2;
                                if (zbVar != null) {
                                    zbVar.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.o0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(u0() ? 8 : 0);
                            }
                        }
                        b12Var = this.C1;
                        if (b12Var != null) {
                            wb8 wb8Var10 = this.B1;
                            b12Var.setVisibility((wb8Var10 == null || wb8Var10.getVisibility() != 0 || this.o1.f) ? 8 : 0);
                        }
                        xo2Var = this.x1;
                        if (xo2Var != null) {
                            xo2Var.setVisibility((this.C2 || !this.o1.f) ? 8 : 0);
                            this.x1.a(this.l0.g0, false);
                            this.x1.setCount(this.l0.getUnreadMessagesCount());
                        }
                        mo7Var = this.A1;
                        if (mo7Var != null) {
                            if (!this.C2) {
                                cd8 cd8Var11 = this.o1;
                                if (cd8Var11.f && (ne6Var2 = ne6.N) != null && cd8Var11.i(ne6Var2.j())) {
                                    i5 = 0;
                                    mo7Var.setVisibility(i5);
                                    mo7 mo7Var2 = this.A1;
                                    ne6 ne6Var5 = ne6.N;
                                    mo7Var2.b(ne6Var5 == null && ne6Var5.r(), true);
                                    mo7 mo7Var3 = this.A1;
                                    ne6 ne6Var6 = ne6.N;
                                    mo7Var3.a(ne6Var6 != null || ne6Var6.G, true);
                                }
                            }
                            i5 = 8;
                            mo7Var.setVisibility(i5);
                            mo7 mo7Var22 = this.A1;
                            ne6 ne6Var52 = ne6.N;
                            mo7Var22.b(ne6Var52 == null && ne6Var52.r(), true);
                            mo7 mo7Var32 = this.A1;
                            ne6 ne6Var62 = ne6.N;
                            mo7Var32.a(ne6Var62 != null || ne6Var62.G, true);
                        }
                        if (this.z1 != null) {
                            this.y1.setVisibility((this.C2 || !this.o1.f) ? 8 : 0);
                            this.z1.setVisibility((this.C2 || !this.o1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.z1.getLayoutParams();
                            mo7 mo7Var4 = this.A1;
                            int M = ul.M((mo7Var4 == null || mo7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.z1.setLayoutParams(layoutParams);
                            }
                        }
                        cd8Var2 = this.o1;
                        if (!cd8Var2.f || ((cd8Var2.h == null && cd8Var2.g() == null && this.o1.e() == null) || this.C2)) {
                            if (this.k1) {
                                dkb dkbVar11 = ((ujb) this.q1).d;
                                dkbVar11.L0 = false;
                                dkbVar11.U();
                                zc8 zc8Var2 = this.q1;
                                this.J2 = false;
                                ((ujb) zc8Var2).e();
                            }
                            this.k0.setVisibility(8);
                        } else {
                            yeb yebVar = this.k0.b0;
                            cd8 cd8Var12 = this.o1;
                            CharSequence charSequence3 = cd8Var12.h;
                            ueb g2 = cd8Var12.g();
                            ueb e = this.o1.e();
                            if (this.j0.Z0) {
                                cd8 cd8Var13 = this.o1;
                                if (!cd8Var13.g && (storyItem11 = cd8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    yebVar.b(charSequence3, g2, e, z11, storyItem12 != this.o1.a);
                                    this.k0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            yebVar.b(charSequence3, g2, e, z11, storyItem12 != this.o1.a);
                            this.k0.setVisibility(0);
                        }
                        storyItem9 = this.o1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.l0.q(this.b1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.l0.p(false, false);
                                    this.k3 = j;
                                    wb8 wb8Var11 = this.B1;
                                    if (wb8Var11 != null) {
                                        wb8Var11.Q(true);
                                        this.B1.H2();
                                        b0(true);
                                    }
                                }
                                this.l0.setVisibility(0);
                                this.C0.invalidate();
                                if (this.q1 != null && w0()) {
                                    ((ujb) this.q1).a(this.j1, this.b1);
                                }
                                z9 = this.d1;
                                ImageView imageView3 = this.n0;
                                boolean z25 = this.s2;
                                if (z9) {
                                    if (z25 && !this.o1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    ec8 ec8Var3 = this.p0;
                                    if (ec8Var3 != null) {
                                        ec8Var3.setVisibility(8);
                                    }
                                    this.d0.setVisibility((this.c1 || this.o1.f) ? 8 : 0);
                                    this.d0.getLayoutParams().width = ul.M(40.0f);
                                } else {
                                    if (z25 && !this.o1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    ec8 ec8Var4 = this.p0;
                                    if (ec8Var4 != null) {
                                        ec8Var4.setVisibility((!this.t2 || this.o1.f) ? 8 : 0);
                                    }
                                    this.d0.setVisibility((this.v1 || this.o1.f) ? 8 : 0);
                                }
                                this.d0.requestLayout();
                                this.j0.e1.append(this.b1, i);
                                if (this.k1) {
                                    F0(0L);
                                    X0();
                                    this.E0.b();
                                }
                                this.l0.setLivePlayer(this.j0.B0);
                                this.l1 = 0;
                                if (this.j0.O0 != null && (storyItem10 = this.o1.a) != null) {
                                    int i14 = storyItem10.id;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < this.j0.O0.i.size()) {
                                            k97 k97Var = (k97) this.j0.O0.i.get(i4);
                                            if (k97Var != null && k97Var.f1() == i14) {
                                                this.l1 = i4;
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                int i15 = this.j1;
                                this.m1 = i15;
                                int i16 = this.a1;
                                this.n1 = i16;
                                if (this.j0.R0) {
                                    this.m1 = (i16 - 1) - i15;
                                }
                                z10 = this.o1.e;
                                b6 b6Var = this.V;
                                if (z10) {
                                    b6Var.setVisibility(8);
                                } else {
                                    b6Var.setVisibility(0);
                                    this.E2 = this.o1.h() ? 1.0f : 0.5f;
                                    boolean h = this.o1.h();
                                    g99 g99Var = this.W;
                                    if (h) {
                                        g99Var.setVisibility(0);
                                        this.a0.setVisibility(8);
                                        b6 b6Var2 = this.V;
                                        this.j0.getClass();
                                        b6Var2.setContentDescription(fg6.L0(!dkb.D1 ? 2131748058 : 2131743446));
                                    } else {
                                        g99Var.setVisibility(8);
                                        this.a0.setVisibility(0);
                                        this.V.setContentDescription(fg6.L0(2131747830));
                                    }
                                    this.V.setAlpha((1.0f - this.D3) * this.E2);
                                }
                                cd8 cd8Var14 = this.o1;
                                udbVar5 = cd8Var14.b;
                                if (udbVar5 == null) {
                                    this.c0.a(this.c1, udbVar5, z21 && this.B3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = cd8Var14.a;
                                    phb phbVar = this.c0;
                                    boolean z26 = this.c1;
                                    if (storyItem21 != null) {
                                        phbVar.b(z26, storyItem21, z21 && this.B3);
                                    } else {
                                        phbVar.b(z26, null, z21 && this.B3);
                                    }
                                }
                                this.B3 = false;
                                this.c0.setTranslationX(this.V.getVisibility() != 0 ? -ul.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.Q2 = false;
                                    TL_stories.StoryItem storyItem22 = this.o1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.e0.setReaction(null);
                                    } else {
                                        this.e0.setReaction(wb9.d(reaction));
                                    }
                                }
                                udbVar6 = this.o1.b;
                                if (udbVar6 == null && udbVar6.J) {
                                    g0();
                                    this.J1.set(this.o1.b.c.x);
                                    this.J1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.K1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.K1 = null;
                                    }
                                    vfb vfbVar = this.J1;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = vfbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(n63.h);
                                        this.K1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        vfbVar.setAlpha(1.0f);
                                    }
                                } else if (this.J1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.K1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.K1 = null;
                                    }
                                    if (z21 && this.J1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.J1.animate().alpha(0.0f).setDuration(180L).setInterpolator(n63.h).withEndAction(new kb8(this, b2));
                                        this.K1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.J1.setAlpha(0.0f);
                                        this.J1.setVisibility(8);
                                    }
                                }
                                bd8 bd8Var = this.X0;
                                this.j0.getClass();
                                bd8Var.a(dkb.D1, false);
                                if (this.k1 && this.o1.a != null) {
                                    if4.b("StoryViewer displayed story dialogId=" + this.b1 + " storyId=" + this.o1.a.id + " " + this.o1.d());
                                }
                                if (this.c1) {
                                    cba.d(this.c2, this.b1, this.o1.a);
                                }
                                ig0 ig0Var = this.O0.b;
                                odb odbVar3 = this.j0.O0;
                                ig0Var.setPadding(0, 0, (odbVar3 != null || odbVar3.g() == this.n1) ? 0 : ul.M(56.0f), 0);
                                qh7.s1(this.c2).l4.l(this.o1.a);
                                if (!z && !this.c1 && this.Z2 == null && !fma.S && fma.T) {
                                    kb8 kb8Var = new kb8(this, (byte) 3);
                                    this.Z2 = kb8Var;
                                    ul.f3(kb8Var, 500L);
                                }
                                uk5Var3 = this.g0;
                                if ((uk5Var3 != null || !uk5Var3.W) && this.o1.h()) {
                                    this.j0.getClass();
                                    if (dkb.D1) {
                                        i3 = 0;
                                        if (qh7.e1().getInt("taptostorysoundhint", 0) < 2) {
                                            ul.r(this.q3);
                                            ul.f3(this.q3, 250L);
                                        }
                                        imageView = this.T;
                                        if (imageView != null) {
                                            imageView.setVisibility((!u0() || v0() || ((cd8Var3 = this.o1) != null && cd8Var3.e)) ? i3 : 8);
                                        }
                                        imageView2 = this.U;
                                        if (imageView2 != null) {
                                            imageView2.setVisibility((!this.o1.f || this.c0.f) ? 8 : i3);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                i3 = 0;
                                imageView = this.T;
                                if (imageView != null) {
                                }
                                imageView2 = this.U;
                                if (imageView2 != null) {
                                }
                            }
                        }
                        this.l0.q(this.b1, null);
                        this.l0.setVisibility(8);
                        this.C0.invalidate();
                        if (this.q1 != null) {
                            ((ujb) this.q1).a(this.j1, this.b1);
                        }
                        z9 = this.d1;
                        ImageView imageView32 = this.n0;
                        boolean z252 = this.s2;
                        if (z9) {
                        }
                        this.d0.requestLayout();
                        this.j0.e1.append(this.b1, i);
                        if (this.k1) {
                        }
                        this.l0.setLivePlayer(this.j0.B0);
                        this.l1 = 0;
                        if (this.j0.O0 != null) {
                            int i142 = storyItem10.id;
                            i4 = 0;
                            while (true) {
                                if (i4 < this.j0.O0.i.size()) {
                                }
                                i4++;
                            }
                        }
                        int i152 = this.j1;
                        this.m1 = i152;
                        int i162 = this.a1;
                        this.n1 = i162;
                        if (this.j0.R0) {
                        }
                        z10 = this.o1.e;
                        b6 b6Var3 = this.V;
                        if (z10) {
                        }
                        cd8 cd8Var142 = this.o1;
                        udbVar5 = cd8Var142.b;
                        if (udbVar5 == null) {
                        }
                        this.B3 = false;
                        this.c0.setTranslationX(this.V.getVisibility() != 0 ? -ul.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        udbVar6 = this.o1.b;
                        if (udbVar6 == null) {
                        }
                        if (this.J1 != null) {
                        }
                        bd8 bd8Var2 = this.X0;
                        this.j0.getClass();
                        bd8Var2.a(dkb.D1, false);
                        if (this.k1) {
                            if4.b("StoryViewer displayed story dialogId=" + this.b1 + " storyId=" + this.o1.a.id + " " + this.o1.d());
                        }
                        if (this.c1) {
                        }
                        ig0 ig0Var2 = this.O0.b;
                        odb odbVar32 = this.j0.O0;
                        ig0Var2.setPadding(0, 0, (odbVar32 != null || odbVar32.g() == this.n1) ? 0 : ul.M(56.0f), 0);
                        qh7.s1(this.c2).l4.l(this.o1.a);
                        if (!z) {
                            kb8 kb8Var2 = new kb8(this, (byte) 3);
                            this.Z2 = kb8Var2;
                            ul.f3(kb8Var2, 500L);
                        }
                        uk5Var3 = this.g0;
                        if (uk5Var3 != null) {
                        }
                        this.j0.getClass();
                        if (dkb.D1) {
                        }
                        i3 = 0;
                        imageView = this.T;
                        if (imageView != null) {
                        }
                        imageView2 = this.U;
                        if (imageView2 != null) {
                        }
                    }
                }
                z7 = false;
                if (udbVar8 != null) {
                }
                wb8Var = this.B1;
                if (wb8Var != null) {
                }
                if (this.o1.f) {
                }
                this.K0.c();
                this.w0 = 0L;
                this.y0 = false;
                udbVar3 = this.o1.b;
                if (udbVar3 != null) {
                }
                kc8 kc8Var2 = this.C0;
                z31Var = z31.x;
                if (z31Var != null) {
                    z31Var.b();
                }
                this.k0.J();
                a0();
                z7 = true;
                if (z7) {
                }
                this.O0.setOnSubtitleClick(null);
                this.p3 = 0;
                L0(this.b1, false, this.o1.f);
                udbVar4 = this.o1.b;
                if (udbVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                uk5Var = this.f0;
                if (uk5Var != null) {
                }
                uk5Var2 = this.g0;
                if (uk5Var2 != null) {
                }
                cd8 cd8Var92 = this.o1;
                storyItem8 = cd8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.o1.l();
                cd8Var = this.o1;
                if (!cd8Var.g) {
                }
                dkb dkbVar102 = ((ujb) zc8Var).d;
                dkbVar102.Z0 = false;
                dkbVar102.U();
                cd8 cd8Var102 = this.o1;
                if (cd8Var102.f) {
                }
                if (z8 != this.g1) {
                }
                linearLayout = this.G1;
                if (linearLayout != null) {
                }
                if (this.C2) {
                }
                b12Var = this.C1;
                if (b12Var != null) {
                }
                xo2Var = this.x1;
                if (xo2Var != null) {
                }
                mo7Var = this.A1;
                if (mo7Var != null) {
                }
                if (this.z1 != null) {
                }
                cd8Var2 = this.o1;
                if (cd8Var2.f) {
                }
                if (this.k1) {
                }
                this.k0.setVisibility(8);
                storyItem9 = this.o1.a;
                if (storyItem9 != null) {
                }
                this.l0.q(this.b1, null);
                this.l0.setVisibility(8);
                this.C0.invalidate();
                if (this.q1 != null) {
                }
                z9 = this.d1;
                ImageView imageView322 = this.n0;
                boolean z2522 = this.s2;
                if (z9) {
                }
                this.d0.requestLayout();
                this.j0.e1.append(this.b1, i);
                if (this.k1) {
                }
                this.l0.setLivePlayer(this.j0.B0);
                this.l1 = 0;
                if (this.j0.O0 != null) {
                }
                int i1522 = this.j1;
                this.m1 = i1522;
                int i1622 = this.a1;
                this.n1 = i1622;
                if (this.j0.R0) {
                }
                z10 = this.o1.e;
                b6 b6Var32 = this.V;
                if (z10) {
                }
                cd8 cd8Var1422 = this.o1;
                udbVar5 = cd8Var1422.b;
                if (udbVar5 == null) {
                }
                this.B3 = false;
                this.c0.setTranslationX(this.V.getVisibility() != 0 ? -ul.M(44.0f) : 0.0f);
                if (z7) {
                }
                udbVar6 = this.o1.b;
                if (udbVar6 == null) {
                }
                if (this.J1 != null) {
                }
                bd8 bd8Var22 = this.X0;
                this.j0.getClass();
                bd8Var22.a(dkb.D1, false);
                if (this.k1) {
                }
                if (this.c1) {
                }
                ig0 ig0Var22 = this.O0.b;
                odb odbVar322 = this.j0.O0;
                ig0Var22.setPadding(0, 0, (odbVar322 != null || odbVar322.g() == this.n1) ? 0 : ul.M(56.0f), 0);
                qh7.s1(this.c2).l4.l(this.o1.a);
                if (!z) {
                }
                uk5Var3 = this.g0;
                if (uk5Var3 != null) {
                }
                this.j0.getClass();
                if (dkb.D1) {
                }
                i3 = 0;
                imageView = this.T;
                if (imageView != null) {
                }
                imageView2 = this.U;
                if (imageView2 != null) {
                }
            }
        }
        z6 = z3;
        storyItem4 = this.o1.a;
        if (storyItem4 != null) {
            this.j0.P0 = storyItem4.id;
        }
        this.j0.o0.A();
        this.y2 = true;
        if (!this.c1) {
        }
        c1(false);
        cd8 cd8Var72 = this.o1;
        TL_stories.StoryItem storyItem172 = cd8Var72.a;
        udb udbVar92 = cd8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (udbVar92 == null || (ufbVar = udbVar92.c) == null) ? 0 : ufbVar.f) == (storyItem12 == null ? storyItem12.id : (udbVar8 == null || (ufbVar2 = udbVar8.c) == null) ? 0 : ufbVar2.f)) {
        }
        if (z21) {
        }
        dkbVar = this.j0;
        if (dkbVar != null) {
            i6 = this.p3;
            groupCall = ne6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (udbVar8 != null) {
        }
        wb8Var = this.B1;
        if (wb8Var != null) {
        }
        if (this.o1.f) {
        }
        this.K0.c();
        this.w0 = 0L;
        this.y0 = false;
        udbVar3 = this.o1.b;
        if (udbVar3 != null) {
        }
        kc8 kc8Var22 = this.C0;
        z31Var = z31.x;
        if (z31Var != null) {
        }
        this.k0.J();
        a0();
        z7 = true;
        if (z7) {
        }
        this.O0.setOnSubtitleClick(null);
        this.p3 = 0;
        L0(this.b1, false, this.o1.f);
        udbVar4 = this.o1.b;
        if (udbVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        uk5Var = this.f0;
        if (uk5Var != null) {
        }
        uk5Var2 = this.g0;
        if (uk5Var2 != null) {
        }
        cd8 cd8Var922 = this.o1;
        storyItem8 = cd8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.o1.l();
        cd8Var = this.o1;
        if (!cd8Var.g) {
        }
        dkb dkbVar1022 = ((ujb) zc8Var).d;
        dkbVar1022.Z0 = false;
        dkbVar1022.U();
        cd8 cd8Var1022 = this.o1;
        if (cd8Var1022.f) {
        }
        if (z8 != this.g1) {
        }
        linearLayout = this.G1;
        if (linearLayout != null) {
        }
        if (this.C2) {
        }
        b12Var = this.C1;
        if (b12Var != null) {
        }
        xo2Var = this.x1;
        if (xo2Var != null) {
        }
        mo7Var = this.A1;
        if (mo7Var != null) {
        }
        if (this.z1 != null) {
        }
        cd8Var2 = this.o1;
        if (cd8Var2.f) {
        }
        if (this.k1) {
        }
        this.k0.setVisibility(8);
        storyItem9 = this.o1.a;
        if (storyItem9 != null) {
        }
        this.l0.q(this.b1, null);
        this.l0.setVisibility(8);
        this.C0.invalidate();
        if (this.q1 != null) {
        }
        z9 = this.d1;
        ImageView imageView3222 = this.n0;
        boolean z25222 = this.s2;
        if (z9) {
        }
        this.d0.requestLayout();
        this.j0.e1.append(this.b1, i);
        if (this.k1) {
        }
        this.l0.setLivePlayer(this.j0.B0);
        this.l1 = 0;
        if (this.j0.O0 != null) {
        }
        int i15222 = this.j1;
        this.m1 = i15222;
        int i16222 = this.a1;
        this.n1 = i16222;
        if (this.j0.R0) {
        }
        z10 = this.o1.e;
        b6 b6Var322 = this.V;
        if (z10) {
        }
        cd8 cd8Var14222 = this.o1;
        udbVar5 = cd8Var14222.b;
        if (udbVar5 == null) {
        }
        this.B3 = false;
        this.c0.setTranslationX(this.V.getVisibility() != 0 ? -ul.M(44.0f) : 0.0f);
        if (z7) {
        }
        udbVar6 = this.o1.b;
        if (udbVar6 == null) {
        }
        if (this.J1 != null) {
        }
        bd8 bd8Var222 = this.X0;
        this.j0.getClass();
        bd8Var222.a(dkb.D1, false);
        if (this.k1) {
        }
        if (this.c1) {
        }
        ig0 ig0Var222 = this.O0.b;
        odb odbVar3222 = this.j0.O0;
        ig0Var222.setPadding(0, 0, (odbVar3222 != null || odbVar3222.g() == this.n1) ? 0 : ul.M(56.0f), 0);
        qh7.s1(this.c2).l4.l(this.o1.a);
        if (!z) {
        }
        uk5Var3 = this.g0;
        if (uk5Var3 != null) {
        }
        this.j0.getClass();
        if (dkb.D1) {
        }
        i3 = 0;
        imageView = this.T;
        if (imageView != null) {
        }
        imageView2 = this.U;
        if (imageView2 != null) {
        }
    }

    public final void X(Runnable runnable) {
        if (qh7.s1(this.c2).x2()) {
            i5.b(this.c2);
            return;
        }
        int i = fma.a0;
        if (i <= 0 || !this.K2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        fma.a0 = i2;
        fma.P(i2);
        wd wdVar = new wd(0, this.b0, getContext());
        wdVar.setTitle(fg6.M0(2131744484, null));
        wdVar.p(fg6.M0(2131744485, null));
        String M0 = fg6.M0(2131746420, null);
        he heVar = new he(runnable, (byte) 15);
        wdVar.m0 = M0;
        wdVar.n0 = heVar;
        String M02 = fg6.M0(2131752563, null);
        hb8 hb8Var = new hb8((byte) 2);
        wdVar.o0 = M02;
        wdVar.p0 = hb8Var;
        wdVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X0() {
        ArrayList arrayList;
        int i;
        ImageReceiver imageReceiver;
        boolean isEmpty;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int i2;
        String str;
        TL_stories.StoryItem storyItem;
        ArrayList<TLRPC.PhotoSize> arrayList6;
        int i3;
        String str2;
        TL_stories.StoryItem storyItem2;
        int i4;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        String sb;
        int max = (int) (Math.max(ul.d1().x, ul.d1().y) / ul.p);
        String m = xg4.m(max, max, "_");
        ArrayList arrayList11 = this.r3;
        arrayList11.clear();
        ArrayList arrayList12 = this.s3;
        arrayList12.clear();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.H0;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((qa9) arrayList.get(i6)).b(false);
            i6++;
        }
        arrayList.clear();
        int i7 = 0;
        while (i7 < 2) {
            int i8 = this.j1;
            if (i7 == 0) {
                i = i8 - 1;
                imageReceiver = this.F0;
                if (i < 0) {
                    imageReceiver.f();
                    int i9 = i5;
                    arrayList7 = arrayList11;
                    i4 = i9;
                    arrayList9 = arrayList;
                    arrayList8 = arrayList12;
                    i7++;
                    ArrayList arrayList13 = arrayList7;
                    i5 = i4;
                    arrayList11 = arrayList13;
                    arrayList12 = arrayList8;
                    arrayList = arrayList9;
                }
                ArrayList arrayList14 = this.W0;
                isEmpty = arrayList14.isEmpty();
                arrayList2 = this.V0;
                if (isEmpty && i >= arrayList2.size()) {
                    K0((udb) arrayList14.get(i - arrayList2.size()), imageReceiver, m);
                } else if (!arrayList2.isEmpty()) {
                    if (i < 0) {
                        i = i5;
                    }
                    if (i >= arrayList2.size()) {
                        i = arrayList2.size() - 1;
                    }
                    TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList2.get(i);
                    long j = this.b1;
                    storyItem3.dialogId = j;
                    udb s = this.s1.s(j, storyItem3);
                    if (s != null) {
                        K0(s, imageReceiver, m);
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        i4 = i5;
                        arrayList5 = arrayList;
                        i2 = i7;
                        str = null;
                        storyItem = storyItem3;
                    } else {
                        TLRPC.MessageMedia messageMedia = storyItem3.media;
                        int i10 = (messageMedia == null || !k97.K4(messageMedia.getDocument())) ? i5 : 1;
                        String str3 = storyItem3.attachPath;
                        TLRPC.MessageMedia messageMedia2 = storyItem3.media;
                        int i11 = i10;
                        if (str3 != null) {
                            if (messageMedia2 == null) {
                                i11 = str3.toLowerCase().endsWith(".mp4");
                            }
                            String str4 = storyItem3.attachPath;
                            if (i11 != 0) {
                                str2 = null;
                                arrayList3 = arrayList11;
                                i2 = i7;
                                arrayList4 = arrayList12;
                                storyItem2 = storyItem3;
                                arrayList5 = arrayList;
                                i3 = i5;
                                imageReceiver.Y(sr5.g(str4), m.concat("_pframe"), sr5.g(storyItem3.firstFramePath), m, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = m;
                                imageReceiver.Z(sr5.g(str4), str5, null, null, null, 0L, null, null, 0);
                                m = str5;
                            }
                            str = str2;
                            storyItem = storyItem2;
                            i4 = i3;
                        } else {
                            arrayList3 = arrayList11;
                            arrayList4 = arrayList12;
                            boolean z = i5;
                            arrayList5 = arrayList;
                            i2 = i7;
                            ImageReceiver imageReceiver2 = imageReceiver;
                            if (i10 != 0) {
                                TLRPC.PhotoSize x = df4.x(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                sr5 b = sr5.b(vdb.B(this.c2, storyItem3));
                                String concat = m.concat("_pframe");
                                sr5 c = sr5.c(x, storyItem3.media.getDocument());
                                storyItem = storyItem3;
                                str = null;
                                imageReceiver2.Y(b, concat, c, m, null, null, null, 0L, null, storyItem, 0);
                                i4 = z;
                            } else {
                                str = null;
                                storyItem = storyItem3;
                                TLRPC.Photo photo = messageMedia2 != null ? messageMedia2.photo : null;
                                if (photo == null || (arrayList6 = photo.sizes) == null) {
                                    imageReceiver2.f();
                                    i4 = z;
                                } else {
                                    TLRPC.PhotoSize x2 = df4.x(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    df4.v(800, photo.sizes);
                                    imageReceiver2.Y(null, null, sr5.i(x2, photo), m, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !k97.K4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = vdb.B(this.c2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = df4.H(this.c2).G(storyItem);
                        }
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("?account=");
                            sb2.append(this.c2);
                            sb2.append("&id=");
                            sb2.append(B.id);
                            sb2.append("&hash=");
                            sb2.append(B.access_hash);
                            sb2.append("&dc=");
                            sb2.append(B.dc_id);
                            sb2.append("&size=");
                            sb2.append(B.size);
                            sb2.append("&mime=");
                            sb2.append(URLEncoder.encode(B.mime_type, "UTF-8"));
                            sb2.append("&rid=");
                            sb2.append(storyItem.fileReference);
                            sb2.append("&name=");
                            sb2.append(URLEncoder.encode(df4.C(B), "UTF-8"));
                            sb2.append("&reference=");
                            byte[] bArr = B.file_reference;
                            if (bArr == null) {
                                bArr = new byte[i4];
                            }
                            sb2.append(Utilities.f(bArr));
                            sb2.append("&sid=");
                            sb2.append(storyItem.id);
                            sb2.append("&did=");
                            sb2.append(storyItem.dialogId);
                            sb = sb2.toString();
                            arrayList7 = arrayList3;
                        } catch (UnsupportedEncodingException e) {
                            e = e;
                            arrayList7 = arrayList3;
                        }
                        try {
                            arrayList7.add(Uri.parse("tg://" + df4.s(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (ws3.d()) {
                                            df4.H(this.c2).Z(B, storyItem, 1, 1);
                                        }
                                    } catch (UnsupportedEncodingException e2) {
                                        e = e2;
                                        e.printStackTrace();
                                        if (storyItem.media_areas != null) {
                                        }
                                        arrayList9 = arrayList5;
                                        i7++;
                                        ArrayList arrayList132 = arrayList7;
                                        i5 = i4;
                                        arrayList11 = arrayList132;
                                        arrayList12 = arrayList8;
                                        arrayList = arrayList9;
                                    }
                                }
                            } catch (UnsupportedEncodingException e3) {
                                e = e3;
                                i7 = i2;
                            }
                        } catch (UnsupportedEncodingException e4) {
                            e = e4;
                            i7 = i2;
                            arrayList8 = arrayList4;
                            e.printStackTrace();
                            if (storyItem.media_areas != null) {
                            }
                            arrayList9 = arrayList5;
                            i7++;
                            ArrayList arrayList1322 = arrayList7;
                            i5 = i4;
                            arrayList11 = arrayList1322;
                            arrayList12 = arrayList8;
                            arrayList = arrayList9;
                        }
                    }
                    if (storyItem.media_areas != null) {
                        int i12 = i4;
                        while (i12 < storyItem.media_areas.size()) {
                            if (storyItem.media_areas.get(i12) instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = (TL_stories.TL_mediaAreaSuggestedReaction) storyItem.media_areas.get(i12);
                                qa9 qa9Var = new qa9(this);
                                qa9Var.e(wb9.d(tL_mediaAreaSuggestedReaction.reaction));
                                qa9Var.b(this.A0);
                                arrayList10 = arrayList5;
                                arrayList10.add(qa9Var);
                            } else {
                                arrayList10 = arrayList5;
                            }
                            i12++;
                            arrayList5 = arrayList10;
                        }
                    }
                    arrayList9 = arrayList5;
                    i7++;
                    ArrayList arrayList13222 = arrayList7;
                    i5 = i4;
                    arrayList11 = arrayList13222;
                    arrayList12 = arrayList8;
                    arrayList = arrayList9;
                }
                int i92 = i5;
                arrayList7 = arrayList11;
                i4 = i92;
                arrayList9 = arrayList;
                arrayList8 = arrayList12;
                i7++;
                ArrayList arrayList132222 = arrayList7;
                i5 = i4;
                arrayList11 = arrayList132222;
                arrayList12 = arrayList8;
                arrayList = arrayList9;
            } else {
                i = i8 + 1;
                int storiesCount = getStoriesCount();
                ImageReceiver imageReceiver3 = this.G0;
                if (i >= storiesCount) {
                    imageReceiver3.f();
                    int i922 = i5;
                    arrayList7 = arrayList11;
                    i4 = i922;
                    arrayList9 = arrayList;
                    arrayList8 = arrayList12;
                    i7++;
                    ArrayList arrayList1322222 = arrayList7;
                    i5 = i4;
                    arrayList11 = arrayList1322222;
                    arrayList12 = arrayList8;
                    arrayList = arrayList9;
                } else {
                    imageReceiver = imageReceiver3;
                    ArrayList arrayList142 = this.W0;
                    isEmpty = arrayList142.isEmpty();
                    arrayList2 = this.V0;
                    if (isEmpty) {
                    }
                    if (!arrayList2.isEmpty()) {
                    }
                    int i9222 = i5;
                    arrayList7 = arrayList11;
                    i4 = i9222;
                    arrayList9 = arrayList;
                    arrayList8 = arrayList12;
                    i7++;
                    ArrayList arrayList13222222 = arrayList7;
                    i5 = i4;
                    arrayList11 = arrayList13222222;
                    arrayList12 = arrayList8;
                    arrayList = arrayList9;
                }
            }
        }
        int i13 = i5;
        ArrayList arrayList15 = arrayList11;
        ArrayList arrayList16 = arrayList12;
        ujb ujbVar = (ujb) this.q1;
        dkb dkbVar = ujbVar.d;
        if (fma.j() && fma.b()) {
            boolean z2 = dkbVar.H0;
            ArrayList arrayList17 = dkbVar.M0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((ckb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                ckb ckbVar = new ckb(dkbVar, dkbVar.D0, dkbVar.C0);
                ckbVar.setOnSeekUpdate(new geb(ujbVar, ckbVar, (byte) 18));
                ckbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                ckbVar.document = document;
                if (document != null) {
                    og4.J.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = og4.I;
                }
                ckbVar.preparePlayer(uri, dkb.D1, dkb.B1);
                arrayList17.add(ckbVar);
                if (arrayList17.size() > 2) {
                    ((ckb) arrayList17.remove(i13)).release(null);
                }
            }
        }
    }

    public final void Y(int i) {
        this.e2 = false;
        this.v2 = true;
        this.b3 = false;
        this.d1 = false;
        this.e1 = false;
        long j = this.b1;
        ad8 ad8Var = this.O0;
        uc0 uc0Var = this.N0;
        if (j >= 0) {
            this.c1 = j == uic.h(this.c2).e();
            TLRPC.User X1 = qh7.s1(this.c2).X1(Long.valueOf(this.b1));
            TL_account.RequirementToContact P2 = qh7.s1(this.c2).P2(this.b1);
            this.f1 = !uic.h(this.c2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            this.h1 = ai3.j(P2);
            uc0Var.q(X1);
            ad8Var.a.getImageReceiver().U(X1, uc0Var, null);
            L0(this.b1, true, false);
        } else {
            this.c1 = false;
            this.d1 = true;
            if (this.s1.g(j)) {
                this.b3 = true;
            } else {
                boolean z = j21.a;
            }
            TLRPC.Chat M0 = qh7.s1(this.c2).M0(Long.valueOf(-this.b1));
            boolean V = se2.V(M0);
            this.e1 = !V;
            if (!V && qh7.s1(this.c2).N0(-this.b1) == null) {
                gk7.a0(this.c2).F0(-this.b1, true, new CountDownLatch(1), false, false, 0);
            }
            this.f1 = this.e1 && !se2.q(M0);
            this.h1 = qh7.s1(this.c2).M1(this.b1);
            uc0Var.p(M0);
            ad8Var.a.getImageReceiver().U(M0, uc0Var, null);
            L0(this.b1, true, false);
        }
        if (this.k1 && (this.c1 || this.d1)) {
            vdb vdbVar = this.s1;
            long j2 = this.b1;
            qm6 qm6Var = vdbVar.m;
            frc frcVar = (frc) qm6Var.f(j2);
            if (frcVar == null) {
                frcVar = new frc(vdbVar.a, j2, vdbVar);
                qm6Var.k(j2, frcVar);
            }
            frcVar.b(true);
        }
        b1();
        this.j1 = i;
        if (i < 0) {
            this.j1 = 0;
        }
        this.w0 = 0L;
        this.y0 = false;
        this.i3 = null;
        this.j3 = null;
        boolean z2 = this.d1;
        kc8 kc8Var = this.C0;
        dkb dkbVar = this.j0;
        int i2 = 8;
        cd8 cd8Var = this.o1;
        if (z2) {
            l0();
            if (this.B1 == null && (this.e1 || cd8Var.f)) {
                f0();
            }
            if (this.B1 != null) {
                TLRPC.Chat M02 = qh7.s1(this.c2).M0(Long.valueOf(-this.b1));
                wb8 wb8Var = this.B1;
                if (cd8Var.f || (!u0() && this.e1 && (se2.q(M02) || se2.s0(M02)))) {
                    i2 = 0;
                }
                wb8Var.setVisibility(i2);
                wb8 wb8Var2 = this.B1;
                boolean z3 = cd8Var.f;
                p0(true);
                wb8Var2.T1(z3);
                this.B1.a2(cd8Var.f && !p0(true) && (this.V1 || this.B1.X0), true);
                fw3 editField = this.B1.getEditField();
                long j3 = this.b1;
                TL_stories.StoryItem storyItem = cd8Var.a;
                dkbVar.getClass();
                editField.setText(dkb.y(j3, storyItem));
                this.B1.L1(this.c2, this.b1);
                this.B1.A2(M02, null);
            }
            zn znVar = this.q0;
            b83 b83Var = this.b0;
            if (znVar == null) {
                zn znVar2 = new zn(false, false, false);
                this.q0 = znVar2;
                ec8 ec8Var = this.d0;
                znVar2.setCallback(ec8Var);
                this.q0.u(b83Var.j(svb.G6));
                this.q0.w(ul.M(14.0f));
                this.s0 = new zm(ec8Var);
            }
            ec8 ec8Var2 = this.p0;
            if (ec8Var2 != null && this.r0 == null) {
                zn znVar3 = new zn(false, false, false);
                this.r0 = znVar3;
                znVar3.setCallback(ec8Var2);
                this.r0.u(b83Var.j(svb.G6));
                this.r0.w(ul.M(14.0f));
                this.t0 = new zm(ec8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.a1 = getStoriesCount();
            kc8Var.invalidate();
            invalidate();
        } else if (this.c1) {
            l0();
            boolean z4 = cd8Var.f;
            ec8 ec8Var3 = this.w1;
            if (z4) {
                ec8Var3.setVisibility(8);
                if (this.B1 == null) {
                    f0();
                }
                this.B1.setVisibility(0);
            } else {
                ec8Var3.setVisibility(0);
                wb8 wb8Var3 = this.B1;
                if (wb8Var3 != null) {
                    wb8Var3.setVisibility(8);
                }
            }
            wb8 wb8Var4 = this.B1;
            if (wb8Var4 != null) {
                boolean z5 = cd8Var.f;
                p0(true);
                wb8Var4.T1(z5);
                this.B1.a2(cd8Var.f && !p0(true) && (this.V1 || this.B1.X0), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.Z0;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(dkbVar.P0));
                    if (indexOf < 0 && !this.Z0.isEmpty()) {
                        if (dkbVar.P0 > ((Integer) this.Z0.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (dkbVar.P0 < ((Integer) f10.g(1, this.Z0)).intValue()) {
                            indexOf = this.Z0.size() - 1;
                        }
                    }
                    this.j1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.W0.isEmpty();
                    ArrayList arrayList2 = this.V0;
                    if (isEmpty) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i3)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i3)).id > this.s1.f.get(this.b1)) {
                                this.j1 = i3;
                                break;
                            }
                        }
                    } else {
                        this.j1 = arrayList2.size();
                    }
                }
            }
            W0(false);
            kc8Var.invalidate();
            invalidate();
        } else {
            if (this.B1 == null) {
                f0();
            }
            if (this.f1 && this.G1 == null) {
                j0();
            }
            if (this.G1 != null) {
                if (this.f1 || this.g1) {
                    Y0();
                }
                this.G1.setVisibility(((!this.f1 || cd8Var.f) && !this.g1) ? 8 : 0);
            }
            vfb vfbVar = this.J1;
            if (vfbVar != null) {
                vfbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            wb8 wb8Var5 = this.B1;
            if (wb8Var5 != null) {
                wb8Var5.setVisibility((u0() || ijc.C(this.b1)) ? 8 : 0);
                wb8 wb8Var6 = this.B1;
                boolean z6 = cd8Var.f;
                p0(true);
                wb8Var6.T1(z6);
                this.B1.a2(cd8Var.f && !p0(true) && (this.V1 || this.B1.X0), true);
                fw3 editField2 = this.B1.getEditField();
                long j4 = this.b1;
                TL_stories.StoryItem storyItem2 = cd8Var.a;
                dkbVar.getClass();
                editField2.setText(dkb.y(j4, storyItem2));
                this.B1.L1(this.c2, this.b1);
                TLRPC.UserFull Y1 = qh7.s1(this.c2).Y1(this.b1);
                if (Y1 != null) {
                    this.B1.A2(null, Y1);
                } else {
                    qh7.s1(this.c2).f3(qh7.s1(this.c2).X1(Long.valueOf(this.b1)), this.Z1, false, null);
                }
            }
            this.a1 = getStoriesCount();
            ec8 ec8Var4 = this.w1;
            if (ec8Var4 != null) {
                ec8Var4.setVisibility(8);
            }
            kc8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.g1;
        TextView textView = this.H1;
        if (z) {
            if (textView != null) {
                textView.setText(fg6.M0(2131748567, null));
            }
            TextView textView2 = this.I1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(fg6.M0(this.e1 ? 2131744261 : 2131744089, null));
        }
        TextView textView3 = this.I1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.I1.setText(fg6.M0(2131744088, null));
        }
    }

    public final void Z() {
        oc8 oc8Var = this.k0;
        if (oc8Var.W.w()) {
            oc8Var.W.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.Z0;
        dkb dkbVar = this.j0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.W0;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((udb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == dkbVar.P0) {
                        this.j1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.Z0.indexOf(Integer.valueOf(dkbVar.P0));
            if (indexOf < 0 && !this.Z0.isEmpty()) {
                if (dkbVar.P0 > ((Integer) this.Z0.get(0)).intValue()) {
                    indexOf = 0;
                } else if (dkbVar.P0 < ((Integer) f10.g(1, this.Z0)).intValue()) {
                    indexOf = this.Z0.size() - 1;
                }
            }
            this.j1 = i + indexOf;
        } else {
            int i3 = dkbVar.e1.get(this.b1, -1);
            this.j1 = i3;
            if (i3 == -1 && !dkbVar.N0 && (peerStories = this.U0) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.V0;
                    if (i4 >= arrayList3.size()) {
                        break;
                    }
                    if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.U0.max_read_id) {
                        this.j1 = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        if (this.j1 == -1) {
            this.j1 = 0;
        }
    }

    public final void a0() {
        if (this.k1) {
            ((ujb) this.q1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.d3;
        if (c8Var == null || this.c3 == null || c8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(dkb.B1 - 0.2f) < 0.05f) {
                this.d3.setSubtext(fg6.M0(2131743168, null));
            } else if (Math.abs(dkb.B1 - 0.5f) < 0.05f) {
                this.d3.setSubtext(fg6.M0(2131743170, null));
            } else if (Math.abs(dkb.B1 - 1.0f) < 0.05f) {
                this.d3.setSubtext(fg6.M0(2131743171, null));
            } else if (Math.abs(dkb.B1 - 1.5f) < 0.05f) {
                this.d3.setSubtext(fg6.M0(2131743172, null));
            } else {
                float abs = Math.abs(dkb.B1 - 2.0f);
                c8 c8Var2 = this.d3;
                if (abs < 0.05f) {
                    c8Var2.setSubtext(fg6.M0(2131743169, null));
                } else {
                    c8Var2.setSubtext(fg6.a0(null, null, 2131743173, mwa.a(dkb.B1).concat("x")));
                }
            }
        }
        this.c3.D0(z, dkb.B1);
    }

    public final void b0(boolean z) {
        if (this.B1 != null && this.F2 && this.A0) {
            kb8 kb8Var = this.o3;
            ul.r(kb8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.s1.B;
            this.B1.Q(true);
            boolean z2 = this.f1;
            cd8 cd8Var = this.o1;
            if ((z2 && !cd8Var.f) || this.g1) {
                this.K2 = false;
                this.B1.setEnabled(false);
                this.B1.V1(" ", z);
                return;
            }
            if (this.h1 > 0) {
                this.K2 = false;
                this.B1.setEnabled(true);
                this.B1.V1(c7b.T0(fg6.a0(null, null, 2131743523, fg6.E(this.h1, ','))), z);
                return;
            }
            if (!cd8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.c2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.K2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.c2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.B1.getEditField().getPaint().measureText(fg6.a0(null, null, 2131744487, String.format(locale, "%02d:%02d", 99, 99)));
                    this.B1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.B1.getEditField().getMeasuredWidth();
                    wb8 wb8Var = this.B1;
                    if (f >= measuredWidth) {
                        String a0 = fg6.a0(null, null, 2131744487, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        wb8Var.e = a0;
                        wb8Var.f = format;
                        wb8Var.w2(z);
                    } else {
                        wb8Var.V1(fg6.a0(null, null, 2131744488, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    ul.f3(kb8Var, 1000L);
                    return;
                }
            }
            this.K2 = false;
            this.B1.setEnabled(true);
            boolean z3 = cd8Var.f;
            wb8 wb8Var2 = this.B1;
            if (!z3) {
                wb8Var2.V1(fg6.M0(this.e1 ? 2131745923 : 2131745928, null), z);
                return;
            }
            long starsPrice = wb8Var2.getStarsPrice();
            wb8 wb8Var3 = this.B1;
            if (starsPrice <= 0) {
                wb8Var3.V1(fg6.M0(2131751963, null), z);
                return;
            }
            wb8Var3.V1(c7b.Z0(false, fg6.a0(null, null, 2131751962, fg6.E((int) starsPrice, ',')), this.B1.i7), z);
            ro2 ro2Var = this.B1.i7[0];
            if (ro2Var != null) {
                ro2Var.H = 0.9f;
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        odb odbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.V0;
        arrayList.clear();
        dkb dkbVar = this.j0;
        if (!dkbVar.N0) {
            ArrayList arrayList2 = this.Z0;
            int i = 0;
            ArrayList arrayList3 = this.W0;
            if (arrayList2 != null && (odbVar = dkbVar.O0) != null) {
                if (odbVar instanceof idb) {
                    arrayList3.clear();
                    ArrayList E = qh7.s1(this.c2).O1().E(this.b1);
                    String str = ((idb) dkbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            udb udbVar = (udb) E.get(i2);
                            ufb ufbVar = udbVar.c;
                            if (ufbVar != null && !ufbVar.g && TextUtils.equals(ufbVar.K0, str)) {
                                arrayList3.add(udbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.Z0;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    k97 f = dkbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (dkbVar.O0 != null) {
                while (i < dkbVar.O0.i.size()) {
                    arrayList.add(((k97) dkbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = dkbVar.Q0;
                if (peerStories == null || ai3.n(peerStories.peer) != this.b1) {
                    x = this.s1.x(this.b1);
                    this.U0 = x;
                    if (x == null) {
                        x = this.s1.y(this.b1);
                        this.U0 = x;
                    }
                } else {
                    x = dkbVar.Q0;
                    this.U0 = x;
                }
                this.d2 = 0;
                if (x != null) {
                    this.d2 = x.stories.size();
                    arrayList.addAll(this.U0.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.s1.E(this.b1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        } else if (!dkbVar.S0) {
            arrayList.add(dkbVar.T0);
        }
        this.a1 = getStoriesCount();
    }

    public final boolean c0() {
        byte b = 1;
        if (this.S2) {
            if (this.R2.getReactionsWindow() == null) {
                Q0(false);
                return true;
            }
            int i = this.Y1;
            ib9 ib9Var = this.R2;
            if (i > 0) {
                ul.v1(ib9Var.getReactionsWindow().c);
                return true;
            }
            ib9Var.getReactionsWindow().d();
            return true;
        }
        hc8 hc8Var = this.J0;
        if (hc8Var != null) {
            uk5 uk5Var = hc8Var.c;
            if (uk5Var != null) {
                uk5Var.f(true);
                hc8Var.c = null;
            }
            hc8Var.b = null;
            hc8Var.invalidate();
            hc8Var.b(false);
        }
        oc8 oc8Var = this.k0;
        if (oc8Var.W.w()) {
            oc8Var.W.e(false);
            return true;
        }
        uk5 uk5Var2 = this.f0;
        if (uk5Var2 != null) {
            uk5Var2.f(true);
        }
        uk5 uk5Var3 = this.g0;
        if (uk5Var3 != null) {
            uk5Var3.f(true);
        }
        vk5 vk5Var = this.w2;
        if (vk5Var != null) {
            vk5Var.a();
        }
        yc8 yc8Var = this.T0;
        if (yc8Var != null && yc8Var.a) {
            yc8Var.a();
            return true;
        }
        wb8 wb8Var = this.B1;
        if (wb8Var != null && wb8Var.V0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
            boolean z = this.B1.d1;
            wd wdVar = alertDialog$Builder.a;
            if (z) {
                wdVar.S = fg6.M0(2131751353, null);
                wdVar.U = fg6.M0(2131751354, null);
            } else {
                wdVar.S = fg6.M0(2131751350, null);
                wdVar.U = fg6.M0(2131751351, null);
            }
            alertDialog$Builder.j(fg6.M0(2131751352, null), new ib8(this, b));
            alertDialog$Builder.g(fg6.M0(2131751729, null), null);
            ((ujb) this.q1).h(wdVar);
            return true;
        }
        ib9 ib9Var2 = this.F1;
        if (ib9Var2 != null && ib9Var2.getReactionsWindow() != null && !this.F1.getReactionsWindow().r) {
            this.F1.getReactionsWindow().d();
            return true;
        }
        wb8 wb8Var2 = this.B1;
        if (wb8Var2 != null && wb8Var2.T0()) {
            int i2 = this.Y1;
            wb8 wb8Var3 = this.B1;
            if (i2 > 0) {
                ul.v1(wb8Var3.getEmojiView());
                return true;
            }
            wb8Var3.N0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < ul.M(20.0f)) {
            if (oc8Var.getVisibility() != 0 || oc8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            oc8Var.D();
            this.G2 = false;
            this.C0.invalidate();
            return true;
        }
        wb8 wb8Var4 = this.B1;
        if (wb8Var4 != null) {
            long j = this.b1;
            TL_stories.StoryItem storyItem = this.o1.a;
            Editable editText = wb8Var4.getEditText();
            this.j0.getClass();
            dkb.N(j, storyItem, editText);
        }
        ul.v1(this.B1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        s02 s02Var;
        boolean z2;
        int i2;
        cd8 cd8Var = this.o1;
        TL_stories.StoryItem storyItem = cd8Var.a;
        if (storyItem == null) {
            storyItem = cd8Var.c;
        }
        boolean z3 = this.d1;
        if (z3 || this.c1) {
            if (storyItem == null) {
                this.a2.setText("");
                this.f2.setVisibility(8);
                this.b2.setVisibility(8);
                return;
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            dkb dkbVar = this.j0;
            ec8 ec8Var = this.d0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.a2.setText(dkbVar.O0 == null ? fg6.M0(2131747802, null) : fg6.M0(2131747801, null));
                    this.a2.setTranslationX(ul.M(16.0f));
                    this.b2.setVisibility(8);
                    this.f2.setVisibility(8);
                } else {
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= storyItem.views.recent_viewers.size()) {
                            i = i3;
                            break;
                        }
                        TLObject b2 = qh7.s1(this.c2).b2(storyItem.views.recent_viewers.get(i4).longValue());
                        if (b2 != null) {
                            this.b2.b(i5, this.c2, b2);
                            i5++;
                        }
                        i = i3;
                        if (i5 >= i) {
                            break;
                        }
                        i4++;
                        i3 = i;
                    }
                    int i6 = i5;
                    while (true) {
                        s02Var = this.b2;
                        if (i6 >= i) {
                            break;
                        }
                        s02Var.b(i6, this.c2, null);
                        i6++;
                    }
                    s02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        ro2 ro2Var = new ro2(R.drawable.mini_views_likes, 0);
                        ro2Var.y = -53704;
                        ro2Var.n = ul.M(0.2f);
                        spannableStringBuilder.setSpan(ro2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        ro2 ro2Var2 = new ro2(R.drawable.mini_repost_story, 0);
                        ro2Var2.y = -14161823;
                        ro2Var2.n = ul.M(0.2f);
                        spannableStringBuilder.setSpan(ro2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.a2.setText(spannableStringBuilder);
                    s02 s02Var2 = this.b2;
                    if (i5 == 0) {
                        s02Var2.setVisibility(8);
                        this.a2.setTranslationX(ul.M(16.0f));
                    } else {
                        s02Var2.setVisibility(0);
                        this.a2.setTranslationX(ul.M(10.0f) + iq1.j(i5, 1, ul.M(20.0f), ul.M(24.0f) + ul.M(13.0f)));
                    }
                    this.f2.setVisibility(0);
                }
                ec8Var.getLayoutParams().width = ul.M(40.0f);
                this.o0.requestLayout();
                return;
            }
            if (storyViews == null) {
                storyViews = new TL_stories.TL_storyViews();
                storyItem.views = storyViews;
            }
            if (storyViews.views_count <= 0) {
                storyViews.views_count = 1;
            }
            zn znVar = this.r0;
            if (znVar == null || (i2 = storyViews.forwards_count) <= 0) {
                this.v0 = false;
            } else {
                znVar.t(Integer.toString(i2), z && this.v0, true);
                this.v0 = true;
            }
            int i7 = storyItem.views.reactions_count;
            if (i7 > 0) {
                this.q0.t(Integer.toString(i7), z && this.u0, true);
                this.u0 = true;
                z2 = true;
            } else {
                this.u0 = false;
                z2 = false;
            }
            if (!z) {
                this.s0.e(true, z2 ? 1.0f : 0.0f);
                zm zmVar = this.t0;
                if (zmVar != null) {
                    zmVar.e(true, this.v0 ? 1.0f : 0.0f);
                }
            }
            TLRPC.Chat M0 = qh7.s1(this.c2).M0(Long.valueOf(-this.b1));
            if (!(this.e1 && (se2.q(M0) || se2.s0(M0))) && storyItem.views.views_count > 0) {
                this.a2.setText(dkbVar.O0 == null ? fg6.M0(2131747802, null) : fg6.M0(2131747801, null));
                this.a2.setTranslationX(ul.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new ro2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) ul.p0(storyItem.views.views_count, 0));
                this.a2.setText(spannableStringBuilder2);
            } else {
                this.a2.setText("");
            }
            ec8Var.getLayoutParams().width = (int) (ul.M(40.0f) + (this.u0 ? this.q0.d + ul.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.w1.getLayoutParams()).rightMargin = ul.M(40.0f) + ec8Var.getLayoutParams().width;
            ec8 ec8Var2 = this.p0;
            if (ec8Var2 != null) {
                ec8Var2.getLayoutParams().width = (int) (ul.M(40.0f) + (this.v0 ? this.r0.d + ul.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.w1.getLayoutParams()).rightMargin += ec8Var2.getLayoutParams().width;
                ec8Var2.requestLayout();
            }
            this.w1.requestLayout();
            ec8Var.requestLayout();
            this.b2.setVisibility(8);
            this.f2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = cd8Var.a;
            hc8 hc8Var = this.J0;
            if (storyItem2 == null) {
                hc8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < hc8Var.getChildCount(); i8++) {
                if (hc8Var.getChildAt(i8) instanceof shb) {
                    ((shb) hc8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.i2 == null) {
            j51 j51Var = new j51(this, getContext(), this.b0);
            this.i2 = j51Var;
            j51Var.d3 = new ac8(this);
            j51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            j51 j51Var2 = this.i2;
            j51Var2.X0 = true;
            j51Var2.v0();
            j51 j51Var3 = this.i2;
            j51Var3.Y0 = new bc8(this);
            j51Var3.j0().setText(this.B1.getFieldText());
        }
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    public final void d1() {
        /*
            Method dump skipped, instructions count: 1590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dd8.d1():void");
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ne6 ne6Var;
        int i3 = yt7.A5;
        dkb dkbVar = this.j0;
        boolean z = false;
        if (i == i3 || (i == yt7.C5 && dkbVar.O0 == objArr[0])) {
            zc8 zc8Var = this.q1;
            if (zc8Var == null || !((ujb) zc8Var).d.H0) {
                if (this.k1) {
                    b1();
                    if (this.a1 == 0) {
                        if (this.e2) {
                            return;
                        }
                        this.e2 = true;
                        ((ujb) this.q1).j();
                        return;
                    }
                    int i4 = this.j1;
                    ArrayList arrayList = this.V0;
                    int size = arrayList.size();
                    ArrayList arrayList2 = this.W0;
                    if (i4 >= arrayList2.size() + size) {
                        this.j1 = (arrayList2.size() + arrayList.size()) - 1;
                    }
                    W0(false);
                    if (this.c1 || this.d1) {
                        c1(true);
                    }
                }
                TL_stories.PeerStories peerStories = dkbVar.Q0;
                if (peerStories != null) {
                    this.s1.U(peerStories, true);
                } else {
                    long j = this.b1;
                    if (j != 0) {
                        vdb vdbVar = this.s1;
                        TL_stories.PeerStories x = vdbVar.x(j);
                        if (x == null) {
                            x = vdbVar.y(j);
                            z = true;
                        }
                        vdbVar.U(x, z);
                    }
                }
                c8 c8Var = this.S0;
                if (c8Var != null) {
                    c8Var.animate().alpha((this.s1.L(this.b1) && this.o1.e && !fma.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == yt7.p3) {
            W0(false);
            return;
        }
        if (i == yt7.n4) {
            this.k0.b0.invalidate();
            return;
        }
        if (i == yt7.I5) {
            b0(true);
            return;
        }
        if (i == yt7.e3) {
            py n = qh7.s1(this.c2).O1().n();
            if (n == null || !n.a(this.c2, 1) || this.q1 == null) {
                return;
            }
            uv0 uv0Var = new uv0(this, (byte) 9);
            Context X = ul.X(getContext());
            if (X == null) {
                X = LaunchActivity.H1;
            }
            ((ujb) this.q1).h(new z86(n.b(), this.c2, null, X, uv0Var));
            return;
        }
        if (i == yt7.l3) {
            TL_account.RequirementToContact P2 = qh7.s1(this.c2).P2(this.b1);
            boolean z2 = this.b1 >= 0 && !uic.h(this.c2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            if (this.f1 == z2 && this.h1 == ai3.j(P2)) {
                return;
            }
            this.f1 = z2;
            this.h1 = ai3.j(P2);
            W0(false);
            b0(true);
            return;
        }
        if (i == yt7.V) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.b1 == (-((TLRPC.ChatFull) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != yt7.H2) {
            if (i == yt7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (dkbVar == null || (ne6Var = dkbVar.B0) == null || ne6Var.j() != longValue) {
            return;
        }
        W0(false);
        wb8 wb8Var = this.B1;
        if (wb8Var != null) {
            wb8Var.Q(true);
            this.B1.F2(true);
            b0(true);
        }
        rb8 rb8Var = this.l0;
        if (rb8Var != null) {
            ne6 ne6Var2 = rb8Var.Q;
            if (rb8Var.I != (ne6Var2 != null ? ne6Var2.m() : 0L)) {
                rb8Var.e.O(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yx1 yx1Var;
        Canvas canvas2;
        zn znVar;
        zn znVar2;
        d1();
        if (this.d1 && (znVar2 = this.q0) != null) {
            znVar2.setBounds(0, 0, getMeasuredWidth(), ul.M(40.0f));
        }
        if (this.d1 && (znVar = this.r0) != null) {
            znVar.setBounds(0, 0, getMeasuredWidth(), ul.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.U2;
        LinearLayout linearLayout = this.o0;
        ec8 ec8Var = this.d0;
        if (z) {
            float measuredWidth = (ec8Var.getMeasuredWidth() / 2.0f) + ec8Var.getX() + linearLayout.getX();
            float measuredHeight = (ec8Var.getMeasuredHeight() / 2.0f) + ec8Var.getY() + linearLayout.getY();
            int M = ul.M(24.0f);
            float f = M / 2.0f;
            float T1 = ul.T1(this.W2, measuredWidth - f, n63.g.getInterpolation(this.V2));
            float T12 = ul.T1(this.X2, measuredHeight - f, this.V2);
            int W1 = ul.W1(this.V2, this.Y2, M);
            if (this.P2) {
                jm jmVar = this.O2;
                if (jmVar != null) {
                    float f2 = W1;
                    jmVar.setBounds((int) T1, (int) T12, (int) (T1 + f2), (int) (T12 + f2));
                    this.O2.draw(canvas);
                }
            } else {
                float f3 = W1;
                ImageReceiver imageReceiver = this.N2;
                imageReceiver.i0(T1, T12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.Q2) {
            float measuredWidth2 = (ec8Var.getMeasuredWidth() / 2.0f) + ec8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (ec8Var.getMeasuredHeight() / 2.0f) + ec8Var.getY() + linearLayout.getY();
            int M2 = ul.M(120.0f);
            if (this.P2) {
                lm lmVar = this.M2;
                if (lmVar != null) {
                    float f4 = M2 / 2.0f;
                    lmVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
                    this.M2.b(canvas);
                    if (this.M2.c()) {
                        this.M2.d(this);
                        this.M2 = null;
                        this.Q2 = false;
                    }
                } else {
                    this.Q2 = false;
                }
            } else {
                float f5 = M2;
                float f6 = f5 / 2.0f;
                float f7 = measuredWidth2 - f6;
                float f8 = measuredHeight2 - f6;
                ImageReceiver imageReceiver2 = this.L2;
                imageReceiver2.i0(f7, f8, f5, f5);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().w()) {
                    this.Q2 = false;
                }
            }
        }
        wb8 wb8Var = this.B1;
        if (wb8Var != null) {
            yx1 yx1Var2 = wb8Var.n2;
            yx1 yx1Var3 = wb8Var.o2;
            if (wb8Var.getAlpha() == 0.0f || (yx1Var = wb8Var.f1) == null || yx1Var.getParent() == null || wb8Var.f1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(wb8Var.f1.getX() + yx1Var2.getX() + yx1Var3.getX() + wb8Var.getX(), wb8Var.f1.getY() + yx1Var2.getY() + yx1Var3.getY() + wb8Var.getY());
            if (wb8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, wb8Var.getMeasuredWidth(), wb8Var.getMeasuredHeight(), (int) (wb8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            wb8Var.f1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        q35 q35Var;
        float M;
        if (view == this.D2) {
            canvas.save();
            canvas.clipRect(0.0f, this.D2.getY(), getMeasuredWidth(), this.D2.getY() + this.D2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        wb8 wb8Var = this.B1;
        Paint paint = this.N1;
        ec8 ec8Var = this.d0;
        bd8 bd8Var = this.X0;
        if (view == wb8Var) {
            float f = this.Q1;
            cd8 cd8Var = this.o1;
            if (f > 0.0f && !cd8Var.f) {
                bd8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), bd8Var.l);
            }
            RectF rectF = bd8Var.h;
            RectF rectF2 = bd8Var.i;
            RectF rectF3 = bd8Var.j;
            rectF.set(this.B1.getX(), this.B1.getY() + this.B1.getAnimatedTop() + ul.M(1.33f), this.B1.getX() + this.B1.getMeasuredWidth(), this.B1.getY() + this.B1.getMeasuredHeight());
            float M2 = ul.M(40.0f);
            if (cd8Var.f) {
                M = ul.M(46.0f);
                M2 = ul.M(46.0f);
                mo7 mo7Var = this.A1;
                if (mo7Var != null && mo7Var.getVisibility() == 0) {
                    M2 += ul.M(46.0f);
                }
            } else {
                if (this.s2) {
                    M2 += ul.M(46.0f);
                }
                if (this.t2 && this.d1) {
                    M2 += ul.M(46.0f);
                }
                if (ec8Var != null && ec8Var.getVisibility() == 0) {
                    M2 = (M2 - ul.M(40.0f)) + ec8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(ul.M(10.0f) + M, ((this.B1.getY() + this.B1.getMeasuredHeight()) - ul.M(5.0f)) - ul.M(38.0f), (getMeasuredWidth() - ul.M(10.0f)) - M2, (this.B1.getY() + this.B1.getMeasuredHeight()) - ul.M(5.0f));
            this.B1.setTranslationX((1.0f - this.Q1) * M);
            this.B1.getEditField().setTranslationY(xg4.A(1.0f, this.Q1, -ul.M(2.0f), this.B1.getMeasuredHeight() > ul.M(50.0f) ? ((1.0f - this.Q1) * (this.B1.getMeasuredHeight() - ul.M(50.0f))) + 0.0f : 0.0f));
            float M3 = ul.M(50.0f) / 2.0f;
            ul.X1(this.Q1, rectF2, bd8Var.h, rectF3);
            lm0 lm0Var = this.L1;
            if (lm0Var != null) {
                lm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                lm0Var.s(M3);
                lm0Var.setAlpha((int) ((1.0f - this.D3) * (1.0f - this.R1) * 255.0f * getHideInterfaceAlpha()));
                lm0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.Q1 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else {
            if (wb8Var != null && wb8Var.U0(view)) {
                float M4 = ul.M(30.0f);
                RectF rectF4 = bd8Var.k;
                RectF rectF5 = bd8Var.k;
                rectF4.set(0.0f, view.getY() + ul.M(1.0f), getWidth(), ul.M(20.0f) + getHeight());
                this.A3.rewind();
                this.A3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.A3);
                lm0 lm0Var2 = this.M1;
                if (lm0Var2 != null) {
                    lm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    lm0Var2.t(M4, M4, M4, M4);
                    lm0Var2.setAlpha(yt7.d4);
                    lm0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.F1 || this.B1 == null) {
                if (view == this.R2) {
                    view.setTranslationY((this.o0.getY() + (ec8Var.getY() + (-(r2.getMeasuredHeight() - this.R2.getPaddingBottom())))) - ul.M(18.0f));
                } else {
                    kc8 kc8Var = this.C0;
                    if (view == kc8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (q35Var = this.g3) != null && !q35Var.r) {
                        RecordingCanvas h = q35Var.h(getMeasuredWidth(), getMeasuredHeight());
                        h.drawColor(qo2.f(0.2f, -16777216, -1));
                        h.translate(kc8Var.getX(), kc8Var.getY());
                        view.draw(h);
                        q35Var.i();
                    }
                }
            } else {
                view.setTranslationY(((this.B1.getY() + this.B1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - ul.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.x1 != null || getContext() == null) {
            return;
        }
        xo2 xo2Var = new xo2(getContext(), this.h3);
        this.x1 = xo2Var;
        xo2Var.setOnClickListener(new lb8(this, (byte) 5));
        addView(this.x1, n0f.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        b83 b83Var = this.b0;
        wb8 wb8Var = new wb8(this, ul.X(getContext()), this, new tv0(b83Var, (byte) 4));
        this.B1 = wb8Var;
        fw3 editField = wb8Var.getEditField();
        editField.getClass();
        xv3 xv3Var = new xv3(editField, (byte) 0);
        editField.u0 = xv3Var;
        xv3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        xv3 xv3Var2 = new xv3(editField, (byte) 1);
        editField.v0 = xv3Var2;
        xv3Var2.b = 5;
        xv3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.B1.getEditField().setScaleX(0.0f);
        this.B1.setOverrideKeyboardAnimation(true);
        this.B1.setClipChildren(false);
        this.B1.setDelegate(new xb8(this));
        setDelegate(this.B1);
        wb8 wb8Var2 = this.B1;
        wb8Var2.i6 = false;
        wb8Var2.j6 = true;
        if (this.o1.f) {
            wb8Var2.F1(false, false, false);
        } else {
            wb8Var2.F1(true, true, false);
        }
        this.B1.updateColors();
        wb8 wb8Var3 = this.B1;
        wb8Var3.k6 = true;
        addView(wb8Var3, n0f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.n3 != null) {
            this.B1.F2(false);
        }
        this.B1.v3 = this.Z1;
        f40 f40Var = this.m2;
        ((ArrayList) f40Var.g).add(this.C0);
        ((ArrayList) f40Var.g).add(this);
        if (this.A0) {
            this.B1.i1();
        }
        b0(false);
        if (u0()) {
            this.B1.setVisibility(8);
        }
        b12 b12Var = new b12(getContext(), b83Var, this.h3, this.f3);
        this.C1 = b12Var;
        b12Var.setOnClickListener(new ib8(this, (byte) 2));
        addView(this.C1, n0f.e(57, yt7.W4, 85));
        this.C1.setVisibility(8);
        this.B1.setSideButtonsForAttach(this.C1);
        this.i0 = getChildCount();
    }

    public final void g0() {
        if (this.J1 != null) {
            return;
        }
        vfb vfbVar = new vfb(getContext(), this.b0);
        this.J1 = vfbVar;
        vfbVar.setOnClickListener(new lb8(this, (byte) 7));
        this.J1.setAlpha(0.0f);
        this.J1.setVisibility(8);
        addView(this.J1, n0f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.Z0;
    }

    public long getCurrentPeer() {
        return this.b1;
    }

    public int getListPosition() {
        return this.l1;
    }

    public Bitmap getPlayingBitmap() {
        kc8 kc8Var = this.C0;
        Bitmap createBitmap = Bitmap.createBitmap(kc8Var.getWidth(), kc8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.j1;
    }

    public vdb getStoriesController() {
        return qh7.s1(this.c2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.d2, this.V0.size()) + this.W0.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.V0;
    }

    public final void h0() {
        if (this.A1 != null || getContext() == null) {
            return;
        }
        mo7 mo7Var = new mo7(getContext(), this.h3);
        this.A1 = mo7Var;
        mo7Var.setOnClickListener(new lb8(this, (byte) 9));
        mo7 mo7Var2 = this.A1;
        ne6 ne6Var = ne6.N;
        boolean z = true;
        mo7Var2.b(ne6Var != null && ne6Var.r(), false);
        mo7 mo7Var3 = this.A1;
        ne6 ne6Var2 = ne6.N;
        if (ne6Var2 != null && !ne6Var2.G) {
            z = false;
        }
        mo7Var3.a(z, false);
        addView(this.A1, n0f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.z1 != null || getContext() == null) {
            return;
        }
        this.y1 = new n18(getContext(), this.c2);
        o18 o18Var = new o18(getContext(), this.y1, this.h3);
        this.z1 = o18Var;
        o18Var.setOnClickListener(new lb8(this, (byte) 10));
        this.z1.setOnLongClickListener(new nb8(this, (byte) 1));
        addView(this.z1, n0f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.y1, n0f.d(yt7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void j0() {
        if (this.G1 != null) {
            return;
        }
        if (this.B1 == null) {
            f0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.G1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(R.drawable.mini_switch_lock);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.H1 = textView;
        textView.setTextColor(-8026747);
        this.H1.setTextSize(1, 16.0f);
        this.H1.setText(fg6.M0(this.e1 ? 2131744261 : 2131744089, null));
        TextView textView2 = new TextView(getContext());
        this.I1 = textView2;
        textView2.setTextColor(-1);
        this.I1.setTextSize(1, 12.0f);
        TextView textView3 = this.I1;
        int M = ul.M(40.0f);
        textView3.setBackground(svb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.I1.setGravity(17);
        b7f.a(this.I1);
        this.I1.setText(fg6.M0(2131744088, null));
        this.I1.setPadding(ul.M(7.0f), 0, ul.M(7.0f), 0);
        this.G1.addView(imageView, n0f.t(22, 22, 16, 12, 1, 4, 0));
        this.G1.addView(this.H1, n0f.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.G1.addView(this.I1, n0f.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.B1.addView(this.G1, n0f.d(-1, -1.0f, yt7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.B2 != null) {
            return;
        }
        zb zbVar = new zb(getContext(), (byte) 29);
        this.B2 = zbVar;
        zbVar.setTextSize(1, 14.0f);
        this.B2.setTextColor(qo2.f(0.5f, -16777216, -1));
        this.B2.setGravity(19);
        this.B2.setText(fg6.M0(2131744087, null));
        addView(this.B2, n0f.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.w1 != null) {
            return;
        }
        ec8 ec8Var = new ec8(this, getContext(), (byte) 0);
        this.w1 = ec8Var;
        ec8Var.setClickable(true);
        addView(this.w1, n0f.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        e91 e91Var = new e91(this, getContext());
        this.f2 = e91Var;
        e91Var.setOnClickListener(new lb8(this, (byte) 8));
        this.w1.addView(this.f2, n0f.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        s02 s02Var = new s02((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.b2 = s02Var;
        s02Var.setAvatarsTextSize(ul.M(18.0f));
        this.w1.addView(this.b2, n0f.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.a2 = textView;
        textView.setTextSize(1, 14.0f);
        this.a2.setTextColor(-1);
        this.w1.addView(this.a2, n0f.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.X0.s);
        e91 e91Var2 = this.f2;
        int M = ul.M(15.0f);
        int o = qo2.o(-1, yt7.E1);
        e91Var2.setBackground(svb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(svb.N(qo2.o(-1, yt7.E1), -ul.M(2.0f), -ul.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.o1.f) {
            return;
        }
        boolean p = uic.h(this.c2).p();
        b83 b83Var = this.b0;
        if (p) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, fg6.M0(2131744486, null), false, b83Var).setOnClickListener(new lb8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(qo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        sb8 sb8Var = new sb8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, fg6.M0(2131744486, null), false, b83Var);
        c.setOnClickListener(new lb8(this, (byte) 13));
        c.setIcon(sb8Var);
    }

    public final void n0() {
        if (this.A2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(ul.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(fg6.M0(2131744049, null));
        int i = svb.G6;
        b83 b83Var = this.b0;
        qwb.X(textView, i, b83Var);
        TextView textView2 = new TextView(getContext());
        b7f.a(textView2);
        textView2.setText(fg6.M0(2131754215, null));
        int i2 = svb.Hi;
        qwb.X(textView2, i2, b83Var);
        textView2.setPadding(ul.M(16.0f), ul.M(12.0f), ul.M(16.0f), ul.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(ul.o());
        textView2.setTextSize(1, 15.0f);
        int M = ul.M(8.0f);
        int i3 = svb.Di;
        int w0 = svb.w0(i3, b83Var);
        int o = qo2.o(svb.w0(i2, b83Var), 30);
        kg0 i0 = svb.i0(M, M, M, M, w0, o, o);
        mwb M2 = qwb.M(i3);
        mwb g = qwb.g(i2, 30);
        textView2.setBackground(i0);
        qwb.j(textView2, i0, M2, g, b83Var);
        textView2.setOnClickListener(new lb8(this, (byte) 6));
        linearLayout.addView(textView, n0f.o(-1, -2));
        linearLayout.addView(textView2, n0f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, n0f.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.C0.addView(frameLayout);
        this.A2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
        String M0 = fg6.M0(u0() ? 2131751522 : 2131751445, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(u0() ? 2131751523 : 2131751446, null);
        alertDialog$Builder.j(fg6.M0(2131751556, null), new ib8(this, b));
        alertDialog$Builder.g(fg6.M0(2131752563, null), new hb8((byte) 1));
        ((ujb) this.q1).h(wdVar);
        wdVar.k();
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A0 = true;
        this.E0.I();
        this.G0.I();
        this.F0.I();
        this.L2.I();
        this.N2.I();
        wb8 wb8Var = this.B1;
        if (wb8Var != null) {
            wb8Var.i1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H0;
            if (i >= arrayList.size()) {
                yt7.f(this.c2).b(this, yt7.V);
                yt7.f(this.c2).b(this, yt7.H2);
                yt7.f(this.c2).b(this, yt7.A5);
                yt7.f(this.c2).b(this, yt7.p3);
                yt7.f(this.c2).b(this, yt7.C5);
                yt7.f(this.c2).b(this, yt7.I5);
                yt7.f(this.c2).b(this, yt7.e3);
                yt7.f(this.c2).b(this, yt7.l3);
                yt7.f(this.c2).b(this, yt7.E);
                yt7.e().b(this, yt7.n4);
                return;
            }
            ((qa9) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A0 = false;
        this.E0.K();
        this.G0.K();
        this.F0.K();
        this.L2.K();
        this.N2.K();
        wb8 wb8Var = this.B1;
        if (wb8Var != null) {
            wb8Var.h1();
        }
        jm jmVar = this.O2;
        if (jmVar != null) {
            jmVar.o(this);
            this.O2 = null;
        }
        lm lmVar = this.M2;
        if (lmVar != null) {
            lmVar.d(this);
            this.M2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H0;
            if (i >= arrayList.size()) {
                yt7.f(this.c2).n(this, yt7.V);
                yt7.f(this.c2).n(this, yt7.H2);
                yt7.f(this.c2).n(this, yt7.A5);
                yt7.f(this.c2).n(this, yt7.p3);
                yt7.f(this.c2).n(this, yt7.C5);
                yt7.f(this.c2).n(this, yt7.I5);
                yt7.f(this.c2).n(this, yt7.e3);
                yt7.f(this.c2).n(this, yt7.l3);
                yt7.f(this.c2).n(this, yt7.E);
                yt7.e().n(this, yt7.n4);
                return;
            }
            ((qa9) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // kua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.X0.d.setBounds(0, 0, getMeasuredWidth(), ul.M(72.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x042c  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        float f;
        char c;
        r rVar;
        boolean z;
        float M;
        FrameLayout.LayoutParams layoutParams;
        ib9 ib9Var;
        yb8 yb8Var;
        dkb dkbVar = this.j0;
        if (dkbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = ul.m;
        }
        byte b = 0;
        if (this.k1 && this.z2 == null) {
            this.Y1 = ((ujb) this.q1).d.q0;
        } else {
            this.Y1 = 0;
        }
        int size = dkbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.Y1;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.Y1 < ul.M(20.0f)) {
            this.Y1 = 0;
        }
        int i3 = this.Y1;
        ib9 ib9Var2 = this.R2;
        if (ib9Var2 == null || ib9Var2.getReactionsWindow() == null || this.R2.getReactionsWindow().r) {
            wb8 wb8Var = this.B1;
            if (wb8Var != null && (wb8Var.T0() || this.B1.Z3)) {
                int measuredHeight = this.B1.getEmojiView().getMeasuredHeight();
                wb8 wb8Var2 = this.B1;
                if (measuredHeight == 0) {
                    i3 = wb8Var2.getEmojiPadding();
                } else if (wb8Var2.o4) {
                    wb8Var2.R();
                    i3 = this.B1.getStickersExpandedHeight();
                } else {
                    i3 = wb8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.R2.getReactionsWindow().c.animate().translationY(-this.Y1).setDuration(250L).setInterpolator(jb.w).start();
            i3 = 0;
        }
        boolean z2 = this.V1;
        int i4 = this.O1;
        ad8 ad8Var = this.O0;
        byte b2 = 1;
        if (i4 != i3) {
            this.V1 = false;
            cd8 cd8Var = this.o1;
            if (i3 <= 0 || !this.k1) {
                f = 8.0f;
                wb8 wb8Var3 = this.B1;
                if (wb8Var3 != null) {
                    dkb.N(this.b1, cd8Var.a, wb8Var3.getEditText());
                }
            } else {
                this.V1 = true;
                this.I2 = false;
                this.T1 = i3;
                if (this.F1 == null) {
                    f = 8.0f;
                    ib9 ib9Var3 = new ib9(1, this.c2, new tv0(this.b0, (byte) 6), getContext(), LaunchActivity.Q());
                    this.F1 = ib9Var3;
                    ib9Var3.setHint(fg6.M0(this.e1 ? 2131744262 : 2131744099, null));
                    ib9 ib9Var4 = this.F1;
                    ib9Var4.O0 = true;
                    addView(ib9Var4, this.i0, n0f.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.F1.setDelegate(new gc8(this));
                    this.F1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.F1.setFragment(LaunchActivity.Q());
                this.F1.setHint(fg6.M0(this.e1 ? 2131744262 : 2131744099, null));
                sb9 sb9Var = sb9.B;
                if (sb9Var != null) {
                    sb9Var.l = true;
                }
                sb9 sb9Var2 = sb9.C;
                if (sb9Var2 != null) {
                    sb9Var2.l = true;
                }
            }
            wb8 wb8Var4 = this.B1;
            if (wb8Var4 != null) {
                wb8Var4.a2(cd8Var.f && !p0(true) && this.V1, true);
            }
            if (this.V1 && (yb8Var = this.D2) != null) {
                yb8Var.setVisibility(0);
            }
            if (!this.V1 && (ib9Var = this.F1) != null) {
                ib9Var.k();
            }
            ad8Var.setEnabled(!this.V1);
            if (this.B1 != null) {
                ul.V3(null, !this.V1, 0.1f, true, true);
            }
            if (this.k1 && this.V1) {
                dkb dkbVar2 = ((ujb) this.q1).d;
                if (!dkbVar2.y) {
                    dkbVar2.y = true;
                    dkbVar2.U();
                }
            }
            this.O1 = i3;
            ValueAnimator valueAnimator = this.P1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.n2.d();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h2, i3);
            this.P1 = ofFloat;
            ofFloat.addUpdateListener(new ob8(this, b));
            this.P1.addListener(new ub8(this, b2));
            boolean z3 = this.V1;
            ValueAnimator valueAnimator2 = this.P1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.P1.setInterpolator(jb.w);
                dkbVar.h();
            } else {
                valueAnimator2.setDuration(500L);
                this.P1.setInterpolator(n63.h);
            }
            this.P1.start();
            boolean z4 = this.V1;
            if (z4 != z2) {
                if (z4) {
                    wp wpVar = this.p1;
                    Canvas canvas = (Canvas) wpVar.b;
                    Bitmap bitmap = (Bitmap) wpVar.c;
                    q0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (ul.B(ul.J0(bitmap)) < 0.15f) {
                        canvas.drawColor(qo2.o(-1, yt7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (cd8Var.f) {
                        uk5 uk5Var = this.D1;
                        if (uk5Var != null) {
                            if (!uk5Var.W) {
                                removeView(uk5Var);
                            }
                        }
                        if (!p0(true) && qh7.e1().getInt("taptostoryhighlighthint", 0) < 3) {
                            qh7.e1().edit().putInt("taptostoryhighlighthint", qh7.e1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            uk5 uk5Var2 = new uk5(getContext(), 3);
                            this.D1 = uk5Var2;
                            uk5Var2.u(fg6.M0(2131748557, null));
                            this.D1.setPadding(ul.M(f), 0, ul.M(f), 0);
                            uk5 uk5Var3 = this.D1;
                            uk5Var3.L = Layout.Alignment.ALIGN_OPPOSITE;
                            uk5Var3.r0 = new b58(this, uk5Var2, (byte) 14);
                            addView(uk5Var3, n0f.e(-1, 100, 87));
                            this.D1.w();
                            d1();
                        }
                    }
                } else {
                    wb8 wb8Var5 = this.B1;
                    if (wb8Var5 != null) {
                        wb8Var5.getEditField().clearFocus();
                    }
                    uk5 uk5Var4 = this.D1;
                    if (uk5Var4 != null) {
                        uk5Var4.f(true);
                    }
                }
                this.U1 = true;
            } else {
                this.U1 = false;
            }
        } else {
            f = 8.0f;
        }
        wb8 wb8Var6 = this.B1;
        if (wb8Var6 != null && wb8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.B1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        kc8 kc8Var = this.C0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) kc8Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > ul.M(64.0f);
        this.X1 = z5;
        int M2 = (size - ((z5 ? ul.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.X1) {
            this.k2 = (((-M2) + size) - size2) - ul.M(64.0f);
        } else {
            this.k2 = ((-M2) + size) - size2;
        }
        if (this.X1 != this.W1) {
            kc8Var.setLayoutParams(layoutParams2);
        }
        ec8 ec8Var = this.w1;
        if (ec8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ec8Var.getLayoutParams();
            if (this.X1) {
                layoutParams3.topMargin = ul.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - ul.M(48.0f);
            }
        }
        zb zbVar = this.B2;
        if (zbVar != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) zbVar.getLayoutParams();
            boolean z6 = this.X1;
            zb zbVar2 = this.B2;
            if (z6) {
                c = 0;
                zbVar2.setTextColor(qo2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = ul.M(12.0f) + M2 + size2;
                rVar = this.j2;
                if (rVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) rVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = to9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = ul.M(64.0f) + i3;
                    }
                }
                z = this.X1;
                oc8 oc8Var = this.k0;
                LinearLayout linearLayout = this.o0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - ul.M(12.0f)) - ul.M(40.0f);
                    int M3 = this.c1 ? ul.M(40.0f) : ul.M(56.0f);
                    ((FrameLayout.LayoutParams) oc8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.W1 != this.X1) {
                        oc8Var.setLayoutParams((FrameLayout.LayoutParams) oc8Var.getLayoutParams());
                    }
                    oc8Var.u0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ul.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) oc8Var.getLayoutParams()).bottomMargin = ul.M(f);
                    if (this.W1 != this.X1) {
                        oc8Var.setLayoutParams((FrameLayout.LayoutParams) oc8Var.getLayoutParams());
                    }
                    oc8Var.u0 = ul.M(f);
                }
                this.v2 = true;
                M = ul.M(48.0f);
                if (this.c0.getVisibility() == 0) {
                    M += ul.M(60.0f);
                }
                if (this.V.getVisibility() == 0) {
                    M += ul.M(40.0f);
                }
                ig0 ig0Var = ad8Var.b;
                TextView[] textViewArr = ad8Var.c;
                layoutParams = (FrameLayout.LayoutParams) ig0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    ad8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.W1 = this.X1;
            }
            zbVar2.setTextColor(qo2.o(-1, yt7.U2));
            layoutParams4.topMargin = ((M2 + size2) - ul.M(12.0f)) - ul.M(40.0f);
        }
        c = 0;
        rVar = this.j2;
        if (rVar != null) {
        }
        z = this.X1;
        oc8 oc8Var2 = this.k0;
        LinearLayout linearLayout2 = this.o0;
        if (z) {
        }
        this.v2 = true;
        M = ul.M(48.0f);
        if (this.c0.getVisibility() == 0) {
        }
        if (this.V.getVisibility() == 0) {
        }
        ig0 ig0Var2 = ad8Var.b;
        TextView[] textViewArr2 = ad8Var.c;
        layoutParams = (FrameLayout.LayoutParams) ig0Var2.getLayoutParams();
        if (layoutParams.rightMargin != M) {
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.W1 = this.X1;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.Q1 = -1.0f;
        this.v2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        ne6 ne6Var;
        TLRPC.Peer l;
        long e = uic.h(this.c2).e();
        long j = this.b1;
        dkb dkbVar = this.j0;
        if (j >= 0) {
            if (dkbVar == null || (ne6Var = dkbVar.B0) == null || !ne6Var.o()) {
                return false;
            }
            return !z || (l = dkbVar.B0.l()) == null || this.b1 == ai3.n(l) || ai3.n(l) == e || this.b1 == e;
        }
        ne6 ne6Var2 = dkbVar.B0;
        if (ne6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = ne6Var2.l();
        TLRPC.Chat M0 = qh7.s1(this.c2).M0(Long.valueOf(-this.b1));
        if (dkbVar.B0.o() || se2.w(14, M0)) {
            return l2 == null || this.b1 == ai3.n(l2) || ai3.n(l2) == uic.h(this.c2).e();
        }
        return false;
    }

    public final void q0(Canvas canvas, int i, int i2) {
        f40 f40Var = this.m2;
        if (((ay) f40Var.e) != null) {
            if (((SurfaceView) f40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    ul.z0((SurfaceView) f40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) f40Var.f;
            if (textureView != null) {
                Bitmap bitmap = textureView.getBitmap(i, i2);
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
        }
        canvas.save();
        kc8 kc8Var = this.C0;
        canvas.scale(i / kc8Var.getMeasuredWidth(), i2 / kc8Var.getMeasuredHeight());
        this.E0.h(canvas, null);
        canvas.restore();
    }

    public final void r0(mhb mhbVar, TL_stories.StoryItem storyItem) {
        zc8 zc8Var = this.q1;
        ohb ohbVar = new ohb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.b0);
        ohbVar.M0(mhbVar);
        os1 os1Var = ohbVar.h1;
        if (os1Var != null) {
            for (View view : os1Var.getViewPages()) {
                if (view instanceof jhb) {
                    ((jhb) view).f(false);
                }
            }
        }
        ohbVar.G0(true);
        ohbVar.J1 = new ir6(this, storyItem, (byte) 27);
        ((ujb) zc8Var).h(ohbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.F1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        uk5 uk5Var;
        f40 f40Var;
        ay ayVar;
        if (viewGroup != null) {
            uk5 uk5Var2 = this.f0;
            if ((uk5Var2 == null || !uk5Var2.W) && ((uk5Var = this.g0) == null || !uk5Var.W)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        oc8 oc8Var = this.k0;
                        if (childAt == oc8Var) {
                            Rect rect = ul.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                yeb yebVar = oc8Var.b0;
                                if (yebVar.x == 1.0f && !oc8Var.s0) {
                                    if (top > yebVar.getTranslationY() + (oc8Var.r0.getTop() - oc8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = ul.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.C0 || (f40Var = this.m2) == null || (ayVar = (ay) f40Var.e) == null || !s0(ayVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            hc8 hc8Var = this.J0;
                            if (childAt == hc8Var && hc8Var.b == null && (f < ul.M(60.0f) || f > viewGroup.getMeasuredWidth() - ul.M(60.0f))) {
                                Matrix matrix = hc8Var.e;
                                float[] fArr = hc8Var.f;
                                for (int i2 = 0; i2 < hc8Var.getChildCount(); i2++) {
                                    View childAt2 = hc8Var.getChildAt(i2);
                                    if (childAt2 != hc8Var.d && (childAt2 instanceof shb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                rb8 rb8Var = this.l0;
                                if (childAt == rb8Var) {
                                    iwb iwbVar = rb8Var.f;
                                    xu xuVar = rb8Var.c;
                                    iwb iwbVar2 = rb8Var.f;
                                    iwbVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - rb8Var.getX()) - iwbVar2.getX()), (int) ((f2 - rb8Var.getY()) - iwbVar2.getY()))) {
                                        if (rb8Var.g0) {
                                            continue;
                                        } else if (!this.V1) {
                                            if (f2 <= rb8Var.r() + rb8Var.getY() && xuVar.F(f, (f2 - rb8Var.getY()) - xuVar.getY()) == null) {
                                            }
                                        }
                                    }
                                } else {
                                    if (this.V1) {
                                        if (childAt == this.B1 && f2 > rect2.top) {
                                        }
                                    }
                                    if (!z) {
                                        if (rect2.contains((int) f, (int) f2)) {
                                            if (!childAt.isClickable()) {
                                            }
                                            if (childAt.isEnabled()) {
                                            }
                                            wb8 wb8Var = this.B1;
                                            if (wb8Var != null && childAt == wb8Var.getRecordCircle()) {
                                            }
                                        }
                                    }
                                    if (childAt.isEnabled() && (childAt instanceof ViewGroup) && s0((ViewGroup) childAt, f - childAt.getX(), f2 - childAt.getY(), z)) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public void setAccount(int i) {
        this.c2 = i;
        this.s1 = qh7.s1(i).g0;
        this.K0.b = i;
        ib9 ib9Var = this.F1;
        if (ib9Var != null) {
            ib9Var.setCurrentAccount(i);
            this.F1.m(null, null, true);
        }
        ib9 ib9Var2 = this.R2;
        if (ib9Var2 != null) {
            ib9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(zc8 zc8Var) {
        this.q1 = zc8Var;
    }

    public void setIsVisible(boolean z) {
        if (this.F2 != z) {
            this.F2 = z;
            if (z) {
                this.E0.i1 = 1.0f;
                b0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.k1) {
            this.l2 = z;
            invalidate();
        }
    }

    public void setOffset(float f) {
        boolean z = f == 0.0f;
        if (this.B0 != z) {
            this.B0 = z;
            this.C0.invalidate();
            if (this.k1 && this.j0.a && Build.VERSION.SDK_INT < 33) {
                q97 q97Var = this.v3;
                if (z) {
                    ul.r(q97Var);
                    ul.f3(q97Var, 250L);
                } else {
                    ul.r(q97Var);
                    dkb dkbVar = ((ujb) this.q1).d;
                    dkbVar.l1 = true;
                    dkbVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.r1 != z) {
            this.r1 = z;
            am amVar = this.E0;
            if (z) {
                amVar.x0();
                amVar.u0 = false;
            } else {
                amVar.w0(false);
                amVar.u0 = true;
            }
            this.x0 = 0L;
            this.C0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        kc8 kc8Var = this.C0;
        float x2 = view.getX() + kc8Var.getX() + x;
        float y = view.getY() + kc8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        odb odbVar;
        dkb dkbVar = this.j0;
        return (dkbVar == null || (odbVar = dkbVar.O0) == null || odbVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        TLRPC.User X1;
        return u0() && (X1 = qh7.s1(this.c2).X1(Long.valueOf(this.j0.O0.d))) != null && X1.bot && X1.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.D3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-ul.M(8.0f)) * this.D3;
        ad8 ad8Var = this.O0;
        ad8Var.setTranslationY(f);
        ad8Var.setAlpha(1.0f - this.D3);
        float f2 = (-ul.M(8.0f)) * this.D3;
        ImageView imageView = this.T;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.D3);
        float f3 = (-ul.M(8.0f)) * this.D3;
        ImageView imageView2 = this.U;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.D3);
        float f4 = (-ul.M(8.0f)) * this.D3;
        b6 b6Var = this.V;
        b6Var.setTranslationY(f4);
        b6Var.setAlpha((1.0f - this.D3) * this.E2);
        ec8 ec8Var = this.w1;
        if (ec8Var != null) {
            ec8Var.setTranslationY(ul.M(8.0f) * this.D3);
            this.w1.setAlpha(1.0f - this.D3);
        }
        phb phbVar = this.c0;
        if (phbVar != null) {
            phbVar.setTranslationY((-ul.M(8.0f)) * this.D3);
            phbVar.setAlpha(1.0f - this.D3);
        }
        this.k0.setAlpha(1.0f - this.D3);
        zc8 zc8Var = this.q1;
        float f5 = zc8Var == null ? 0.0f : ((ujb) zc8Var).d.W;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        ec8 ec8Var2 = this.d0;
        if (ec8Var2 != null) {
            ec8Var2.setAlpha((1.0f - this.D3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.n0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.D3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ec8 ec8Var3 = this.p0;
        if (ec8Var3 != null) {
            ec8Var3.setAlpha((1.0f - this.D3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        wb8 wb8Var = this.B1;
        if (wb8Var != null) {
            wb8Var.setAlpha(1.0f - this.D3);
            invalidate();
        }
        this.C0.invalidate();
    }

    public final void y0(wb9 wb9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        cd8 cd8Var = this.o1;
        TL_stories.StoryItem storyItem = cd8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && wb9Var == null) {
            V();
            this.s1.i0(this.b1, cd8Var.a, null);
        } else if (wb9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(this.c2).r.get("❤");
            if (tL_availableReaction != null) {
                this.P2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = sb9.a();
                sr5 b = sr5.b(document);
                ImageReceiver imageReceiver = this.L2;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                this.Q2 = true;
                this.s1.i0(this.b1, cd8Var.a, wb9.c(tL_availableReaction));
            }
        } else {
            V();
            this.s1.i0(this.b1, cd8Var.a, wb9Var);
        }
        TL_stories.StoryItem storyItem2 = cd8Var.a;
        ec8 ec8Var = this.d0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.e0.setReaction(null);
            ec8Var.setContentDescription(fg6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.e0.setReaction(wb9.d(reaction));
            ec8Var.setContentDescription(fg6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.d1 && z2) {
            TL_stories.StoryItem storyItem3 = cd8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = cd8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = cd8Var.a;
        zb9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        ne6 ne6Var;
        if (this.n3 == null) {
            dkb dkbVar = this.j0;
            if (dkbVar != null && (ne6Var = dkbVar.B0) != null) {
                if (ne6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = qh7.s1(this.c2).L1(this.b1, true);
            this.n3 = L1;
            wb8 wb8Var = this.B1;
            if (wb8Var == null || L1 == null) {
                return;
            }
            wb8Var.F2(true);
        }
    }
}
