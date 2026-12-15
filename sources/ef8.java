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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public abstract class ef8 extends mwa implements nv7 {
    public static final /* synthetic */ int F3 = 0;
    public boolean A0;
    public o38 A1;
    public de8 A2;
    public float A3;
    public boolean B0;
    public fq7 B1;
    public FrameLayout B2;
    private final Path B3;
    public boolean C0;
    public xd8 C1;
    public ac C2;
    public boolean C3;
    public final ke8 D0;
    public c12 D1;
    public boolean D2;
    public ValueAnimator D3;
    public final FrameLayout E0;
    public um5 E1;
    public zd8 E2;
    public float E3;
    public final hm F0;
    public ValueAnimator F1;
    public float F2;
    public final ImageReceiver G0;
    public jd9 G1;
    public boolean G2;
    public final ImageReceiver H0;
    public LinearLayout H1;
    public boolean H2;
    public final ArrayList I0;
    public TextView I1;
    public boolean I2;
    public Runnable J0;
    public TextView J1;
    public boolean J2;
    public final ie8 K0;
    public eib K1;
    public boolean K2;
    public final uy3 L0;
    public ViewPropertyAnimator L1;
    public boolean L2;
    public eca M0;
    public final rm0 M1;
    public final ImageReceiver M2;
    public float N0;
    public final rm0 N1;
    public sm N2;
    public final ad0 O0;
    public final Paint O1;
    public final ImageReceiver O2;
    public final bf8 P0;
    public int P1;
    public qm P2;
    public final fib Q0;
    public ValueAnimator Q1;
    public boolean Q2;
    public yvf R0;
    public float R1;
    public boolean R2;
    public int S0;
    public float S1;
    public jd9 S2;
    public c8 T0;
    public float T1;
    public boolean T2;
    public final ImageView U;
    public ze8 U0;
    public int U1;
    public float U2;
    public final ImageView V;
    public TL_stories.PeerStories V0;
    public boolean V1;
    public boolean V2;
    public final b6 W;
    public final ArrayList W0;
    public boolean W1;
    public float W2;
    public final ArrayList X0;
    public boolean X1;
    public int X2;
    public final cf8 Y0;
    public boolean Y1;
    public int Y2;
    public final aw9 Z0;
    public int Z1;
    public int Z2;
    public final gb9 a0;
    public ArrayList a1;
    public final int a2;
    public ld8 a3;
    public final ImageView b0;
    public int b1;
    public TextView b2;
    public float b3;
    public final s83 c0;
    public long c1;
    public t02 c2;
    public boolean c3;
    public final zjb d0;
    public boolean d1;
    public int d2;
    public v37 d3;
    public final fe8 e0;
    public boolean e1;
    public int e2;
    public c8 e3;
    public fgb f0;
    public boolean f1;
    public boolean f2;
    public c8 f3;
    public um5 g0;
    public boolean g1;
    public n91 g2;
    public final tm0 g3;
    public um5 h0;
    public boolean h1;
    public boolean h2;
    public final m55 h3;
    public um5 i0;
    public long i1;
    public float i2;
    public final km0 i3;
    public int j0;
    public final float j1;
    public o51 j2;
    public TL_stories.TL_premium_boostsStatus j3;
    public final nmb k0;
    public int k1;
    public r k2;
    public ii1 k3;
    public final oe8 l0;
    public boolean l1;
    public int l2;
    public long l3;
    public final sd8 m0;
    public int m1;
    public boolean m2;
    public long m3;
    public final View n0;
    public int n1;
    public final k40 n2;
    public boolean n3;
    public final ImageView o0;
    public int o1;
    public final qo o2;
    public TLRPC.TL_channels_sendAsPeers o3;
    public final LinearLayout p0;
    public final df8 p1;
    public final gn p2;
    public final ld8 p3;
    public final fe8 q0;
    public final eq q1;
    public final gn q2;
    public int q3;
    public io r0;
    public af8 r1;
    public float r2;
    public final ld8 r3;
    public io s0;
    public boolean s1;
    public long s2;
    public final ArrayList s3;
    public gn t0;
    public bgb t1;
    public boolean t2;
    public final ArrayList t3;
    public gn u0;
    public boolean u1;
    public boolean u2;
    public boolean u3;
    public boolean v0;
    public boolean v1;
    public boolean v2;
    public boolean v3;
    public boolean w0;
    public boolean w1;
    public boolean w2;
    public final gd7 w3;
    public long x0;
    public fe8 x1;
    public vm5 x2;
    public final gn x3;
    public long y0;
    public op2 y1;
    public final xm8 y2;
    public final gn y3;
    public boolean z0;
    public n38 z1;
    public boolean z2;
    public final gn z3;

    /* JADX WARN: Multi-variable type inference failed */
    public ef8(Context context, final nmb nmbVar, cf8 cf8Var, s83 s83Var) {
        super(context, null);
        this.C0 = true;
        this.I0 = new ArrayList();
        this.S0 = -5;
        this.j1 = 1.0f;
        df8 df8Var = new df8(this);
        this.p1 = df8Var;
        this.R1 = -1.0f;
        this.S1 = -1.0f;
        this.T1 = -1.0f;
        this.a2 = ConnectionsManager.generateClassGuid();
        this.p2 = new gn(this);
        this.q2 = new gn(this);
        xm8 xm8Var = new xm8();
        this.y2 = xm8Var;
        this.F2 = 1.0f;
        this.p3 = new ld8(this, (byte) 0);
        this.r3 = new ld8(this, (byte) 1);
        this.s3 = new ArrayList();
        this.t3 = new ArrayList();
        this.w3 = new gd7(this, (byte) 7);
        this.x3 = new gn(this);
        this.y3 = new gn(this);
        this.z3 = new gn(this);
        this.B3 = new Path();
        xm8Var.E = new wl4((Object) this, (byte) 25);
        k40 k40Var = new k40();
        k40Var.g = new ArrayList();
        this.n2 = k40Var;
        this.o2 = new qo((int[]) null);
        this.W0 = new ArrayList();
        this.X0 = new ArrayList();
        hm hmVar = new hm(this, (byte) 5);
        this.F0 = hmVar;
        hmVar.B0 = false;
        hmVar.A1 = true;
        hmVar.y = true;
        hmVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.M2 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.O2 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.G0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.H0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        hmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.O0 = new ad0((yxb) null);
        this.k0 = nmbVar;
        this.Y0 = cf8Var;
        this.q1 = cf8Var.g;
        this.t1 = lj7.s1(dlc.t0).O1();
        cf8Var.l.setColor(-16777216);
        this.O1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.c0 = s83Var;
        setClipChildren(false);
        ie8 ie8Var = new ie8(this, context, this.D0, s83Var, nmbVar);
        this.K0 = ie8Var;
        km0 km0Var = new km0(s83Var, cyb.De, 0.8f);
        this.i3 = km0Var;
        i55 i55Var = new i55();
        i55Var.a(hp2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !goa.e()) {
            this.h3 = null;
        } else {
            m55 m55Var = new m55(i55Var);
            this.h3 = m55Var;
            m55Var.k(bm.M(8.0f));
            i55Var = m55Var;
        }
        gtc gtcVar = new gtc(this);
        tm0 tm0Var = new tm0(i55Var, i55Var, i55Var);
        tm0Var.h = gtcVar;
        tm0Var.i = this;
        this.g3 = tm0Var;
        this.M1 = tm0Var.c(this, km0Var, false);
        rm0 c = tm0Var.c(this, km0Var, false);
        this.N1 = c;
        c.v(bm.M(32.0f));
        ke8 ke8Var = new ke8(this, context, cf8Var, nmbVar);
        this.D0 = ke8Var;
        ke8Var.setClipChildren(false);
        this.L0 = new uy3(this.d2, ke8Var);
        ke8Var.addView(ie8Var, h3f.c(-1.0f, -1));
        oe8 oe8Var = new oe8(this, getContext(), nmbVar.E, nmbVar, s83Var);
        this.l0 = oe8Var;
        oe8Var.b0.setOnClickListener(new md8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.o0 = imageView;
        imageView.setImageDrawable(cf8Var.m);
        int M = bm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new md8(this, (byte) 2));
        imageView.setContentDescription(hi6.M0(2131745093, null));
        r9f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(cf8Var.n);
        imageView2.setPadding(M, M, M, M);
        fe8 fe8Var = new fe8(this, getContext(), (byte) 1);
        this.q0 = fe8Var;
        io ioVar = this.s0;
        if (ioVar != null) {
            ioVar.setCallback(fe8Var);
        }
        fe8Var.setWillNotDraw(false);
        fe8Var.setOnClickListener(new md8(this, (byte) 3));
        fe8 fe8Var2 = new fe8(this, getContext(), (byte) 2);
        this.e0 = fe8Var2;
        io ioVar2 = this.r0;
        if (ioVar2 != null) {
            ioVar2.setCallback(fe8Var2);
        }
        fe8Var2.setWillNotDraw(false);
        fe8Var2.setOnClickListener(new md8(this, (byte) 4));
        fe8Var2.setOnLongClickListener(new v0(this, nmbVar, (byte) 6));
        fgb fgbVar = new fgb(context, cf8Var);
        this.f0 = fgbVar;
        fgbVar.setPadding(M, M, M, M);
        fe8Var2.addView(this.f0, h3f.e(40, 40, 3));
        fe8Var.addView(imageView2, h3f.e(40, 40, 3));
        r9f.b(fe8Var2, 0.3f, 5.0f);
        r9f.b(fe8Var, 0.3f, 5.0f);
        final byte b = 1;
        hmVar.A1 = true;
        hmVar.p0(ke8Var);
        aw9 aw9Var = new aw9(10);
        this.Z0 = aw9Var;
        ke8Var.setOutlineProvider(aw9Var);
        ke8Var.setClipToOutline(true);
        addView(ke8Var);
        bf8 bf8Var = new bf8(context, df8Var);
        this.P0 = bf8Var;
        bf8Var.setOnClickListener(new View.OnClickListener(this) { // from class: nd8
            public final /* synthetic */ ef8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                nmb nmbVar2 = nmbVar;
                ef8 ef8Var = this.b;
                switch (b2) {
                    case 0:
                        if (!ef8Var.p1.h()) {
                            ef8Var.R0(true);
                            break;
                        } else {
                            nmbVar2.T();
                            if (!nmb.D1) {
                                lj7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            ef8Var.W.setContentDescription(hi6.M0(!nmb.D1 ? 2131748025 : 2131743407, null));
                            break;
                        }
                    default:
                        long j = dlc.h(ef8Var.d2).n;
                        long j2 = ef8Var.c1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                nmbVar2.L(gw1.da(j2));
                                break;
                            } else {
                                nmbVar2.L(ProfileActivity.b3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = d37.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", ef8Var.c1);
                            nmbVar2.L(new ws6(j3, null));
                            break;
                        }
                }
            }
        });
        ke8Var.addView(bf8Var, h3f.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.E0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.p0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, h3f.r(40, 40, 5));
        linearLayout.addView(fe8Var, h3f.r(40, 40, 5));
        linearLayout.addView(fe8Var2, h3f.r(40, 40, 5));
        addView(linearLayout, h3f.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.U = imageView3;
        imageView3.setImageDrawable(cf8Var.q);
        imageView3.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView3.setBackground(cyb.c0(-1, 1, -1));
        imageView3.setContentDescription(hi6.M0(2131754834, null));
        ke8Var.addView(imageView3, h3f.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.V = imageView4;
        imageView4.setImageDrawable(cf8Var.r);
        imageView4.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView4.setBackground(cyb.c0(-1, 1, -1));
        imageView4.setContentDescription(hi6.M0(2131754803, null));
        ke8Var.addView(imageView4, h3f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new dc7(nmbVar, (byte) 12));
        imageView3.setOnClickListener(new hi(this, s83Var, nmbVar, context, cf8Var, (byte) 12));
        b6 b6Var = new b6(context, (byte) 23);
        this.W = b6Var;
        ke8Var.addView(b6Var, h3f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        gb9 gb9Var = new gb9(context);
        this.a0 = gb9Var;
        gb9Var.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        b6Var.addView(gb9Var);
        ImageView imageView5 = new ImageView(context);
        this.b0 = imageView5;
        imageView5.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        imageView5.setImageDrawable(cf8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        zjb zjbVar = new zjb(context);
        this.d0 = zjbVar;
        zjbVar.setOnClickListener(new md8(this, (byte) 0));
        ke8Var.addView(zjbVar, h3f.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b2 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: nd8
            public final /* synthetic */ ef8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                nmb nmbVar2 = nmbVar;
                ef8 ef8Var = this.b;
                switch (b22) {
                    case 0:
                        if (!ef8Var.p1.h()) {
                            ef8Var.R0(true);
                            break;
                        } else {
                            nmbVar2.T();
                            if (!nmb.D1) {
                                lj7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            ef8Var.W.setContentDescription(hi6.M0(!nmb.D1 ? 2131748025 : 2131743407, null));
                            break;
                        }
                    default:
                        long j = dlc.h(ef8Var.d2).n;
                        long j2 = ef8Var.c1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                nmbVar2.L(gw1.da(j2));
                                break;
                            } else {
                                nmbVar2.L(ProfileActivity.b3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = d37.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", ef8Var.c1);
                            nmbVar2.L(new ws6(j3, null));
                            break;
                        }
                }
            }
        });
        this.Q0 = new fib(this, cf8Var);
        ke8Var.addView(oe8Var, h3f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.n0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        sd8 sd8Var = new sd8(this, context, nmbVar, nmbVar.w, view, frameLayout, nmbVar);
        this.m0 = sd8Var;
        ke8Var.addView(view, h3f.e(-1, rv7.d3, 87));
        ke8Var.addView(sd8Var, h3f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        ke8Var.addView(frameLayout, h3f.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = bm.M(20.0f);
        int o = hp2.o(-1, 100);
        b6Var.setBackground(cyb.g0(M2, M2, M2, M2, 0, o, o));
        int M3 = bm.M(20.0f);
        int o2 = hp2.o(-1, 100);
        imageView3.setBackground(cyb.g0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = bm.M(20.0f);
        int o3 = hp2.o(-1, 100);
        imageView4.setBackground(cyb.g0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = bm.M(20.0f);
        int o4 = hp2.o(-1, 100);
        imageView.setBackground(cyb.g0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = bm.M(20.0f);
        int o5 = hp2.o(-1, 100);
        fe8Var2.setBackground(cyb.g0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = bm.M(20.0f);
        int o6 = hp2.o(-1, 100);
        fe8Var.setBackground(cyb.g0(M7, M7, M7, M7, 0, o6, o6));
        owb owbVar = oe8Var.W;
        View m = owbVar.m(context);
        bm.E2(m);
        addView(m);
        owbVar.D = new dt1(this, (byte) 2);
        owbVar.Q(this);
    }

    public static void K0(agb agbVar, ImageReceiver imageReceiver, String str) {
        if (agbVar.s) {
            imageReceiver.Y(null, null, st5.g(agbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(st5.g(agbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.d2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.p2.c;
        eda edaVar = this.k0.x;
        return (1.0f - (edaVar == null ? 0.0f : edaVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        nmb nmbVar;
        if (!this.p1.f || (nmbVar = this.k0) == null || nmbVar.B0 == null || p0(true)) {
            return 0L;
        }
        return nmbVar.B0.m();
    }

    public final boolean A0() {
        xd8 xd8Var = this.C1;
        if (xd8Var == null) {
            return false;
        }
        boolean z = xd8Var.o3;
        if (z) {
            xd8Var.g2();
        }
        bm.g3(new ld8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        rd8 rd8Var;
        vy0 vy0Var;
        int i;
        lj7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.C1.getTextWithEntities();
        long e = dlc.h(this.d2).e();
        TLRPC.Peer l = this.k0.B0.l();
        if (l != null) {
            e = si3.n(l);
        }
        Context context = getContext();
        int i2 = this.d2;
        String r = si3.r(i2, this.c1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.l3;
        rd8 rd8Var2 = new rd8(this, (byte) 0);
        s83 s83Var = new s83();
        vy0 vy0Var2 = new vy0(1, (yxb) s83Var, context, false);
        vy0Var2.G();
        vy0Var2.u0 = false;
        LinearLayout i3 = ps9.i(context, 1);
        vy0Var2.N = i3;
        int[] iArr = lj7.s1(i2).W3;
        CharSequence j0 = ab7.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j2;
            rd8Var = rd8Var2;
            vy0Var = vy0Var2;
            i = ((bn[]) spannable.getSpans(0, j0.length(), bn.class)).length + ((ny3[]) spannable.getSpans(0, j0.length(), ny3.class)).length;
        } else {
            j = j2;
            rd8Var = rd8Var2;
            vy0Var = vy0Var2;
            i = 0;
        }
        int max = (int) Math.max(messageMinPrice, j <= 0 ? 100L : j);
        int length = (iArr.length / 7) - 1;
        while (true) {
            if (length < 0) {
                break;
            }
            int i4 = length * 7;
            int i5 = iArr[i4];
            int[] iArr2 = iArr;
            int i6 = iArr2[i4 + 2];
            if (i <= iArr2[i4 + 3] && j0.length() <= i6) {
                max = Math.max(max, i5);
                break;
            } else {
                length--;
                iArr = iArr2;
            }
        }
        long[] jArr = {max};
        View o61Var = new o61(null, context, true);
        fg6 fg6Var = new fg6();
        fg6Var.c = e;
        fg6Var.f = textWithEntities;
        fg6Var.g = jArr[0];
        ag6 ag6Var = new ag6(i2, context, true);
        LinearLayout i7 = ps9.i(context, 0);
        kd kdVar = new kd(context, hi6.M0(2131748532, null), s83Var);
        i7.addView(kdVar, h3f.q(-1, -1, 1.0f, rv7.w1, 0, 0, 5, 0));
        kd kdVar2 = new kd(context, hi6.M0(2131748533, null), s83Var);
        i7.addView(kdVar2, h3f.q(-1, -1, 1.0f, rv7.w1, 5, 0, 5, 0));
        kd kdVar3 = new kd(context, hi6.M0(2131748534, null), s83Var);
        i7.addView(kdVar3, h3f.q(-1, -1, 1.0f, rv7.w1, 5, 0, 0, 0));
        mm5 mm5Var = new mm5(context, s83Var, r6);
        rd8 rd8Var3 = rd8Var;
        xmc[] xmcVarArr = {new lm5(jArr, o61Var, new ip2[1], fg6Var, ag6Var, i2, kdVar, kdVar2, kdVar3, mm5Var, new boolean[]{true}, (byte) 0)};
        ag6Var.set(fg6Var);
        int i8 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = lj7.s1(i2).n4.U2.f();
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (true) {
            if (i9 >= i8) {
                break;
            }
            int[] iArr4 = iArr3;
            if (iArr3[i9] >= messageMinPrice) {
                if (i9 > 0 && arrayList.isEmpty() && iArr4[i9] > messageMinPrice) {
                    arrayList.add(Integer.valueOf((int) messageMinPrice));
                }
                int i10 = iArr4[i9];
                if (i10 > f) {
                    arrayList.add(Integer.valueOf(f));
                    break;
                } else {
                    arrayList.add(Integer.valueOf(i10));
                    if (iArr4[i9] == f) {
                        break;
                    }
                }
            }
            i9++;
            iArr3 = iArr4;
            i8 = 9;
        }
        if (arrayList.isEmpty() || ((Integer) o40.h(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            iArr5[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        mm5Var.f0 = iArr5;
        mm5Var.setValue((int) jArr[0]);
        i3.addView(mm5Var, h3f.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        xmcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        i3.addView(i7, h3f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i12 = cyb.d5;
        TextView b = kbf.b(context, 20.0f, i12, true, s83Var);
        ps9.p(b, 17, null, 2131748529);
        i3.addView(b, h3f.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = kbf.b(context, 14.0f, i12, false, s83Var);
        b2.setGravity(17);
        ps9.q(null, null, 2131748530, new Object[]{r}, b2);
        i3.addView(b2, h3f.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        i3.addView(ag6Var, h3f.t(-2, -2, 17, 42, 22, 42, 20));
        i3.addView(o61Var, h3f.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        vy0Var.show();
        o61Var.setOnClickListener(new tx4(rd8Var3, jArr, vy0Var, (byte) 5));
    }

    public final void C0() {
        df8 df8Var = this.p1;
        if (df8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = df8Var.a.id;
        tL_stories_exportStoryLink.peer = lj7.s1(this.d2).j1(this.c1);
        ConnectionsManager.getInstance(this.d2).sendRequest(tL_stories_exportStoryLink, new ee8());
    }

    public final void D0() {
        if (this.C1 == null) {
            return;
        }
        d0();
        this.j2.p1.getClass();
        ChatAttachAlertPhotoLayout.E0();
        this.j2.X0(-1, true);
        o51 o51Var = this.j2;
        o51Var.a1 = this.c1;
        o51Var.v0();
        this.j2.j0().setText(this.C1.getFieldText());
        ((emb) this.r1).h(this.j2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.c1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = lj7.s1(this.d2).S0(this.c1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.k0.L(new gw1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((iz9) r5).U == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((bz9) r5).b0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        pg6 pg6Var;
        gn8 gn8Var;
        gn8 gn8Var2;
        if (!this.l1) {
            this.n2.e = null;
            return;
        }
        df8 df8Var = this.p1;
        if (!df8Var.f) {
            if (!df8Var.e) {
                bg4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((emb) this.r1).c(null, null, 0L, this.n2);
                k40 k40Var = this.n2;
                k40Var.e = null;
                k40Var.a = false;
                return;
            }
            if (df8Var.c() == null || !new File(this.p1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.p1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.c1;
                    try {
                        document2 = bgb.B(this.d2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.p1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = wf4.H(this.d2).G(this.p1.a);
                            }
                            StringBuilder sb = new StringBuilder("?account=");
                            sb.append(this.d2);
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
                            sb.append(this.p1.a.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(wf4.C(document2), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = document2.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(this.p1.a.id);
                            sb.append("&did=");
                            sb.append(this.p1.a.dialogId);
                            Uri parse = Uri.parse("tg://" + wf4.s(null, document2) + sb.toString());
                            bg4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.s2 = (long) (ab7.H0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((emb) this.r1).c(document, uri, j, this.n2);
                            this.D0.invalidate();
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
                Uri fromFile = Uri.fromFile(new File(this.p1.c()));
                bg4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.s2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                bg4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((emb) this.r1).c(document, uri, j, this.n2);
            this.D0.invalidate();
            return;
        }
        af8 af8Var = this.r1;
        TL_stories.StoryItem storyItem3 = df8Var.a;
        long j2 = this.c1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        k40 k40Var2 = this.n2;
        emb embVar = (emb) af8Var;
        embVar.i(true, true);
        pg6 pg6Var2 = embVar.d.B0;
        if (pg6Var2 == null || pg6Var2.b != j2 || !pg6Var2.i(inputGroupCall)) {
            qg6 qg6Var = embVar.d.E0;
            if (qg6Var != null) {
                qg6Var.e(j2, null);
                qg6 qg6Var2 = embVar.d.E0;
                qg6Var2.getClass();
                fxb fxbVar = qg6Var2.c;
                if (fxbVar != null) {
                    fxbVar.a();
                }
                wg6 wg6Var = qg6Var2.e;
                if (wg6Var != null) {
                    if (wg6Var.d != 0 || wg6Var.e != 0) {
                        wg6Var.e = 0;
                        wg6Var.d = 0;
                        wg6Var.requestLayout();
                    }
                    n91 n91Var = qg6Var2.f;
                    n91Var.c = null;
                    n91Var.invalidate();
                }
                qg6Var2.y = false;
                qg6Var2.f(false, false);
            }
            tg6 tg6Var = tg6.E;
            if (tg6Var == null || tg6Var.b == null || (gn8Var2 = tg6Var.a) == null || !gn8Var2.g() || !tg6Var.b.i(inputGroupCall)) {
                pg6Var = null;
            } else {
                pg6Var = tg6Var.b;
                if (tg6Var.a != null) {
                    en8 en8Var = tg6Var.e;
                    tg6Var.e = null;
                    sg6 sg6Var = tg6Var.d;
                    if (sg6Var != null) {
                        sg6Var.a = null;
                    }
                    vg6 vg6Var = tg6Var.f;
                    tg6Var.f = null;
                    tg6Var.a.a(new l85(en8Var, vg6Var, (byte) 10));
                }
            }
            nmb nmbVar = embVar.d;
            pg6 pg6Var3 = nmbVar.B0;
            if (pg6Var3 != null && pg6Var3 != pg6Var) {
                if (pg6Var3.n || tg6.a(pg6Var3)) {
                    if (pg6Var == null) {
                        nmb nmbVar2 = embVar.d;
                        qg6 qg6Var3 = nmbVar2.E0;
                        pg6 pg6Var4 = nmbVar2.B0;
                        if (pg6Var4 instanceof iz9) {
                            wg6 wg6Var2 = qg6Var3.e;
                            if (wg6Var2 != null) {
                            }
                        } else if (pg6Var4 instanceof bz9) {
                            fxb fxbVar2 = qg6Var3.c;
                            if (fxbVar2 == null) {
                                fxbVar2 = null;
                            }
                            if (fxbVar2 != null) {
                            }
                        } else {
                            qg6Var3.getClass();
                        }
                    }
                    embVar.d.B0.d();
                } else {
                    embVar.d.B0.h();
                }
                nmbVar = embVar.d;
                nmbVar.B0 = null;
            }
            if (pg6Var != null) {
                nmbVar.B0 = pg6Var;
            }
            tg6 tg6Var2 = tg6.E;
            if (tg6Var2 != null && (gn8Var = tg6Var2.a) != null && gn8Var.g()) {
                tg6Var2.a.b();
            }
            nmb nmbVar3 = embVar.d;
            mmb mmbVar = nmbVar3.A0;
            if (mmbVar != null) {
                mmbVar.release(null);
                nmbVar3 = embVar.d;
                nmbVar3.A0 = null;
            }
            k40 k40Var3 = nmbVar3.G0;
            if (k40Var3 != null) {
                k40Var3.c = null;
                k40Var3.b = null;
                k40Var3.a = false;
                k40Var3.e = null;
                k40Var3.f = null;
                k40Var3.d = null;
                k40Var3.m();
                nmbVar3 = embVar.d;
                nmbVar3.G0 = null;
            }
            if (nmbVar3.B0 == null) {
                pg6 pg6Var5 = pg6.N;
                if (pg6Var5 == null || !pg6Var5.i(inputGroupCall)) {
                    nmb nmbVar4 = embVar.d;
                    nmbVar4.B0 = pg6.g(embVar.c, nmbVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    embVar.d.B0 = pg6.N;
                }
            }
            nmb nmbVar5 = embVar.d;
            nmbVar5.E0.a(nmbVar5.B0);
            nmb nmbVar6 = embVar.d;
            pg6 pg6Var6 = nmbVar6.B0;
            tg6 tg6Var3 = tg6.E;
            if (tg6Var3 == null) {
                tg6Var3 = new tg6();
                tg6.E = tg6Var3;
            }
            gn8 gn8Var3 = tg6Var3.a;
            if (gn8Var3 != null && gn8Var3.f()) {
                gn8 gn8Var4 = tg6Var3.a;
                if (gn8Var4.c != 0) {
                    if (tg6Var3.b != pg6Var6) {
                        gn8Var4.b();
                    }
                    nmb nmbVar7 = embVar.d;
                    nmbVar7.G0 = k40Var2;
                    k40Var2.a = false;
                    k40Var2.e = nmbVar7.z0;
                    k40Var2.f = nmbVar7.E0.getVideoTextureView();
                    nmb nmbVar8 = embVar.d;
                    k40 k40Var4 = nmbVar8.G0;
                    qg6 qg6Var4 = nmbVar8.E0;
                    qg6Var4.getClass();
                    k40Var4.d = null;
                    k40Var4.b = nmbVar8.B0;
                    qg6Var4.e(j2, k40Var4);
                    embVar.d.G0.m();
                }
            }
            tg6Var3.c = nmbVar6;
            tg6Var3.b(pg6Var6);
            gn8 gn8Var5 = tg6Var3.a;
            if (gn8Var5 == null || !gn8Var5.f()) {
                tg6Var3.a = bf3.c().k(tg6Var3);
            }
            rg6 rg6Var = tg6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.I1;
            LaunchActivity launchActivity2 = tg6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.a1.remove(rg6Var);
                }
                tg6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.a1.add(rg6Var);
                }
            }
            tg6Var3.a.e();
            nmb nmbVar72 = embVar.d;
            nmbVar72.G0 = k40Var2;
            k40Var2.a = false;
            k40Var2.e = nmbVar72.z0;
            k40Var2.f = nmbVar72.E0.getVideoTextureView();
            nmb nmbVar82 = embVar.d;
            k40 k40Var42 = nmbVar82.G0;
            qg6 qg6Var42 = nmbVar82.E0;
            qg6Var42.getClass();
            k40Var42.d = null;
            k40Var42.b = nmbVar82.B0;
            qg6Var42.e(j2, k40Var42);
            embVar.d.G0.m();
        }
        this.D0.invalidate();
    }

    public final void G0() {
        df8 df8Var = this.p1;
        TL_stories.StoryItem storyItem = df8Var.a;
        if ((storyItem == null && df8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = df8Var.f();
        boolean z = df8Var.e;
        if (f == null || !f.exists()) {
            P0();
            return;
        }
        MediaController.b0(f.toString(), getContext(), z ? 1 : 0, null, null, new va((byte) 4, this, z));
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
        if (uri == null || (storyItem = this.p1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        String uri2 = uri.toString();
        boolean z = true;
        if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
            try {
                str = uri2.split("/1/")[1];
                indexOf = str.indexOf("/ACTUAL");
            } catch (Exception e) {
                bg4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String U0 = bm.U0(parse);
                if (o21.b) {
                    if (U0 == null) {
                        String uri3 = parse.toString();
                        String p = MediaController.p(-1L, parse, "file");
                        if (p == null) {
                            O0();
                            return;
                        }
                        str2 = uri3;
                        U0 = p;
                        z = false;
                        if (z) {
                            qga.S(getAccountInstance(), null, null, parse, null, null, this.c1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            qga.S(getAccountInstance(), U0, str2, null, null, null, this.c1, null, null, storyItem, null, true, null, null);
                            return;
                        }
                    }
                    z = false;
                }
                str2 = U0;
                if (z) {
                }
            }
        }
        parse = uri;
        String U02 = bm.U0(parse);
        if (o21.b) {
        }
        str2 = U02;
        if (z) {
        }
    }

    public final void I0(long j, boolean z) {
        if (this.l1 != z) {
            this.l1 = z;
            gb9 gb9Var = this.a0;
            if (z) {
                if (this.k0.a && Build.VERSION.SDK_INT < 33) {
                    nmb nmbVar = ((emb) this.r1).d;
                    nmbVar.l1 = true;
                    nmbVar.U();
                    gd7 gd7Var = this.w3;
                    bm.r(gd7Var);
                    bm.g3(gd7Var, 100L);
                }
                F0(j);
                X0();
                gb9Var.setAnimation(this.Y0.u);
                this.l1 = true;
                this.P0.a.getImageReceiver().v0(true, true);
                df8 df8Var = this.p1;
                if (df8Var.a != null) {
                    bg4.b("StoryViewer displayed story dialogId=" + this.c1 + " storyId=" + df8Var.a.id + " " + df8Var.d());
                }
            } else {
                Z();
                gb9Var.a();
                this.M0 = null;
                this.m2 = false;
                this.p2.e(true, 0.0f);
                this.D0.invalidate();
                invalidate();
                a0();
                nmb nmbVar2 = ((emb) this.r1).d;
                nmbVar2.I0 = false;
                nmbVar2.U();
            }
            this.F0.T(this.l1 ? 3 : 2);
            this.G0.T(this.l1 ? 2 : 0);
            this.H0.T(this.l1 ? 2 : 0);
            if (this.d1 || this.e1) {
                bgb bgbVar = this.t1;
                long j2 = this.c1;
                boolean z2 = this.l1;
                to6 to6Var = bgbVar.m;
                ptc ptcVar = (ptc) to6Var.f(j2);
                if (ptcVar == null) {
                    ptcVar = new ptc(bgbVar.a, j2, bgbVar);
                    to6Var.k(j2, ptcVar);
                }
                ptcVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.c1 != j) {
            df8 df8Var = this.p1;
            df8Var.b = null;
            df8Var.a = null;
        }
        this.c1 = j;
        this.a1 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.k0.Q0;
        bgb bgbVar = this.t1;
        boolean z = true;
        if (peerStories != null) {
            bgbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = bgbVar.x(j);
        if (x == null) {
            x = bgbVar.y(j);
        } else {
            z = false;
        }
        bgbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.m3 && this.n3 == z2) {
            return;
        }
        this.m3 = j;
        this.n3 = z2;
        bf8 bf8Var = this.P0;
        if (j < 0) {
            TLRPC.Chat M0 = lj7.s1(this.d2).M0(Long.valueOf(-j));
            og0 og0Var = bf8Var.b;
            og0 og0Var2 = bf8Var.b;
            og0Var.l(bm.D2(M0 == null ? "" : M0.title), false);
            if (M0 == null || !M0.verified) {
                og0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(rv7.d4);
            lp2 lp2Var = new lp2(mutate, null);
            lp2Var.x = true;
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            lp2Var.h = M;
            lp2Var.n = M2;
            og0Var2.i(lp2Var);
            return;
        }
        if (this.d1 && !z2) {
            bf8Var.b.l(hi6.M0(2131745275, null), false);
            bf8Var.b.i(null);
            return;
        }
        TLRPC.User X1 = lj7.s1(this.d2).X1(Long.valueOf(j));
        if (X1 == null || !X1.verified) {
            bf8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(rv7.d4);
            lp2 lp2Var2 = new lp2(mutate2, null);
            lp2Var2.x = true;
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            lp2Var2.h = M3;
            lp2Var2.n = M4;
            bf8Var.b.i(lp2Var2);
        }
        if (X1 != null) {
            bf8Var.b.l(qy3.m(bm.D2(by2.p(X1)), bf8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            bf8Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, eca ecaVar) {
        this.N0 = f;
        this.b3 = 1.0f / f2;
        if (this.M0 != ecaVar) {
            this.M0 = ecaVar;
            if (ecaVar != null) {
                ImageReceiver imageReceiver = ecaVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    hm hmVar = this.F0;
                    hmVar.d0 = null;
                    hmVar.a1.setShader(null);
                    hmVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        df8 df8Var = this.p1;
        if (df8Var.a != null) {
            nmb nmbVar = this.k0;
            if (nmbVar.f != null) {
                String b = df8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.I1.startActivityForResult(Intent.createChooser(intent, hi6.M0(2131744406, null)), 500);
                    return;
                }
                de8 de8Var = new de8(this, nmbVar.f.getContext(), b, b, lj7.s1(this.d2).l5() && (!(this.e1 || rlc.C(this.c1)) || bf2.t0(this.e1 ? lj7.s1(this.d2).M0(Long.valueOf(-this.c1)) : null)), new yv0(this.c0, (byte) 5));
                this.A2 = de8Var;
                de8Var.Z1 = true;
                TL_stories.StoryItem storyItem = df8Var.a;
                storyItem.dialogId = this.c1;
                de8Var.w2 = storyItem;
                de8Var.j2 = new xl4((Object) this, (byte) 24);
                ((emb) this.r1).h(de8Var);
            }
        }
    }

    public final void O0() {
        ke8 ke8Var = this.D0;
        s83 s83Var = this.c0;
        new m41(ke8Var, s83Var).t(hi6.M0(2131743391, null), s83Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
        String M0 = hi6.M0(R.string.AppName, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(hi6.M0(2131747473, null), null);
        deVar.U = hi6.M0(2131746860, null);
        ((emb) this.r1).h(deVar);
    }

    public final void Q0(boolean z) {
        if (this.T2 != z) {
            df8 df8Var = this.p1;
            if (df8Var.a != null) {
                this.T2 = z;
                byte b = 0;
                if (z) {
                    this.S2.setVisibility(0);
                }
                this.S2.setStoryItem(df8Var.a);
                nmb nmbVar = ((emb) this.r1).d;
                nmbVar.p1 = z;
                nmbVar.U();
                if (!z) {
                    if (this.S2.getReactionsWindow() != null) {
                        this.S2.getReactionsWindow().e();
                    }
                    this.S2.animate().alpha(0.0f).setDuration(150L).setListener(new vd8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U2, z ? 1.0f : 0.0f);
                this.S2.setTransitionProgress(this.U2);
                ofFloat.addUpdateListener(new pd8(this, (byte) 1));
                ofFloat.addListener(new ud8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(f73.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.h0 == null) {
            um5 um5Var = new um5(getContext(), 1);
            um5Var.o(1.0f, -56.0f);
            this.h0 = um5Var;
            um5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
            this.D0.addView(this.h0, h3f.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.h0.u(hi6.M0(z ? 2131744164 : 2131744014, null));
        this.h0.w();
    }

    public final void S0() {
        if (this.h1) {
            return;
        }
        byte b = 1;
        if (this.f1) {
            if (this.j3 != null && this.k3 != null) {
                bb6.i1(new zv0(this, (byte) 9), this.j3, this.k3, this.c1, true);
                return;
            }
            nmb nmbVar = this.k0;
            if (nmbVar != null) {
                nmbVar.k1 = true;
                nmbVar.U();
            }
            lj7.s1(this.d2).G0().a(this.c1, new rd8(this, b));
            return;
        }
        xd8 xd8Var = this.C1;
        int i = -this.S0;
        this.S0 = i;
        bm.D3(i, xd8Var, null);
        gy0.E.a();
        String r = this.c1 >= 0 ? rlc.r(lj7.s1(this.d2).X1(Long.valueOf(this.c1))) : "";
        boolean N3 = lj7.s1(this.d2).N3();
        s83 s83Var = this.c0;
        ke8 ke8Var = this.D0;
        (N3 ? new m41(ke8Var, s83Var).Q(R.raw.star_premium_2, 36, bm.V2(hi6.a0(null, null, 2131743316, r))) : new m41(ke8Var, s83Var).K(R.raw.star_premium_2, bm.V2(hi6.a0(null, null, 2131743316, r)), hi6.M0(2131743317, null), new ld8(this, (byte) 11))).j();
    }

    public final boolean T0(boolean z) {
        if (this.k0.R0) {
            z = !z;
        }
        int i = this.k1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.k1++;
                W0(false);
                return true;
            }
        } else if (i > 0) {
            this.k1 = i - 1;
            W0(false);
            return true;
        }
        return false;
    }

    public final void U(boolean z) {
        ef8 currentPeerView;
        r rVar = this.k2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.c1;
        TL_stories.StoryItem storyItem = this.p1.a;
        nmb nmbVar = this.k0;
        nmbVar.getClass();
        if (j != 0 && storyItem != null) {
            nmb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.J2 = true;
        dmb dmbVar = nmbVar.o0;
        if (dmbVar != null && (currentPeerView = dmbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            e41 J = new m41(this.D0, this.c0).J(R.raw.forward, hi6.M0(2131748201, null), hi6.M0(2131743107, null), 5000, false, new ld8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        lj7.s1(this.d2).r0(this.c1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.d2;
        if (j > 0) {
            TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            chat = X1;
        } else {
            TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            chat = M0;
        }
        bm.g3(new du0(this, lj7.s1(this.d2), j, !z, str, chat), 200L);
    }

    public final void V() {
        fgb fgbVar = this.f0;
        fgbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new pl(fgbVar, (byte) 1)).setDuration(150L).start();
        int M = bm.M(8.0f);
        fgb fgbVar2 = new fgb(getContext(), this.Y0);
        this.f0 = fgbVar2;
        fgbVar2.setPadding(M, M, M, M);
        this.f0.setAlpha(0.0f);
        this.f0.setScaleX(0.8f);
        this.f0.setScaleY(0.8f);
        this.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.e0.addView(this.f0, h3f.e(40, 40, 3));
        this.R2 = false;
    }

    public final void V0() {
        if (lj7.s1(this.d2).l5()) {
            File f = this.p1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            de8 de8Var = this.A2;
            if (de8Var != null) {
                de8Var.dismiss();
            }
            bm.g3(new ld8(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E3, z ? 1.0f : 0.0f);
        this.D3 = ofFloat;
        ofFloat.addUpdateListener(new pd8(this, (byte) 2));
        this.D3.addListener(new ud8(this, z, (byte) 1));
        this.D3.setDuration(420L);
        this.D3.setInterpolator(f73.h);
        this.D3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, xdc.C0()))) goto L413;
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
        agb agbVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        kmb kmbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        agb agbVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        dib dibVar;
        dib dibVar2;
        nmb nmbVar;
        boolean z7;
        xd8 xd8Var;
        agb agbVar3;
        e41 e41Var;
        TL_stories.StoryItem storyItem5;
        agb agbVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        pg6 pg6Var;
        TLRPC.MessageMedia messageMedia2;
        um5 um5Var;
        um5 um5Var2;
        ufb ufbVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        df8 df8Var;
        af8 af8Var;
        boolean z8;
        LinearLayout linearLayout;
        xd8 xd8Var2;
        byte b3;
        xd8 xd8Var3;
        c12 c12Var;
        op2 op2Var;
        fq7 fq7Var;
        df8 df8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        agb agbVar5;
        agb agbVar6;
        um5 um5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        df8 df8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        pg6 pg6Var2;
        boolean z12;
        nmb nmbVar2;
        pg6 pg6Var3;
        String str;
        pg6 pg6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        agb agbVar7;
        TLRPC.MessageMedia messageMedia3;
        ufb ufbVar2;
        if (this.W0.isEmpty() && this.X0.isEmpty()) {
            return;
        }
        this.w2 = true;
        df8 df8Var4 = this.p1;
        TL_stories.StoryItem storyItem12 = df8Var4.a;
        agb agbVar8 = df8Var4.b;
        String s = rgb.s();
        this.A0 = false;
        this.D2 = false;
        int i7 = this.k1;
        boolean z13 = this.u1;
        boolean z14 = this.v1;
        boolean z15 = this.w1;
        nmb nmbVar3 = this.k0;
        if (nmbVar3 == null || (ufbVar2 = nmbVar3.O0) == null || ufbVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.W0.size()) ? null : (TL_stories.StoryItem) this.W0.get(i7);
            int size = i7 - this.W0.size();
            agbVar = (size < 0 || size >= this.X0.size()) ? null : (agb) this.X0.get(size);
        } else {
            agbVar = (i7 < 0 || i7 >= this.X0.size()) ? null : (agb) this.X0.get(i7);
            int size2 = i7 - this.X0.size();
            storyItem = (size2 < 0 || size2 >= this.W0.size()) ? null : (TL_stories.StoryItem) this.W0.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.p1.c = null;
        if (agbVar != null) {
            this.v1 = false;
            boolean z16 = agbVar.J;
            this.w1 = z16;
            this.u1 = !z16;
            hm hmVar = this.F0;
            hmVar.B0 = false;
            hmVar.t1 = (short) 150;
            Bitmap bitmap = agbVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (agbVar.s || agbVar.I) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                agbVar7 = agbVar;
                this.F0.Y(null, null, st5.g(agbVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                agbVar7 = agbVar;
                this.F0.Y(null, null, st5.g(agbVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            df8 df8Var5 = this.p1;
            df8Var5.b = agbVar7;
            df8Var5.j = null;
            df8Var5.i = null;
            df8Var5.a = null;
            df8Var5.d = false;
            df8Var5.e = df8Var5.j();
            TL_stories.StoryItem storyItem14 = df8Var5.a;
            df8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.K0.d(null, vib.a(agbVar7.c), this.L0);
            this.v2 = false;
            this.u2 = false;
            this.t2 = false;
        } else {
            i = i7;
            z2 = z13;
            z3 = z14;
            z4 = z15;
            this.u1 = false;
            this.v1 = false;
            this.w1 = false;
            if (storyItem13 == null) {
                nmb nmbVar4 = this.k0;
                if (nmbVar4 != null) {
                    nmbVar4.o(true);
                    return;
                }
                return;
            }
            agb s2 = this.t1.s(this.c1, storyItem13);
            if (s2 != null) {
                this.v1 = true;
                hm hmVar2 = this.F0;
                hmVar2.B0 = false;
                hmVar2.t1 = this.J0 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    agbVar2 = s2;
                    hmVar2.Z(null, null, st5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    agbVar2 = s2;
                    hmVar2.Z(null, null, st5.g(str2), s, null, 0L, null, null, 0);
                }
                df8 df8Var6 = this.p1;
                df8Var6.b = agbVar2;
                df8Var6.j = null;
                df8Var6.i = null;
                df8Var6.a = null;
                df8Var6.d = false;
                df8Var6.e = df8Var6.j();
                TL_stories.StoryItem storyItem15 = df8Var6.a;
                df8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.K0.d(null, vib.a(agbVar2.c), this.L0);
                this.p1.c = storyItem13;
                this.v2 = false;
                this.u2 = false;
                this.t2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && ab7.M4(messageMedia4.getDocument());
                storyItem13.dialogId = this.c1;
                hm hmVar3 = this.F0;
                hmVar3.B0 = z3;
                hmVar3.t1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.D2 = true;
                    lj7.s1(this.d2).O1().o(storyItem13.id, this.c1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? rt5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (rt5.z().F(st5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.F0.Y(null, null, st5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.F0.Y(null, null, st5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? rt5.i(photo.sizes) : null;
                            hm hmVar4 = this.F0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                hmVar4.Z(st5.g(str4), s, st5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                hmVar4.Z(st5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        nmb nmbVar5 = this.k0;
                        Drawable t = ((nmbVar5.O0 != null || nmbVar5.N0) && (kmbVar = nmbVar5.t0) != null && (imageReceiver = kmbVar.c) != null && kmbVar.o == storyItem13.id) ? imageReceiver.t() : null;
                        storyItem13.dialogId = this.c1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize v = wf4.v(1000, messageMedia7.getDocument().thumbs);
                            if (t == null) {
                                t = rt5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.F0.Y(null, null, st5.b(bgb.B(this.d2, storyItem13)), s.concat("_pframe"), st5.c(v, storyItem13.media.getDocument()), s, t, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.F0.f();
                            } else {
                                if (t == null) {
                                    t = rt5.i(arrayList);
                                }
                                TLRPC.PhotoSize v2 = wf4.v(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                wf4.v(800, photo2.sizes);
                                hm hmVar5 = this.F0;
                                st5 i10 = st5.i(v2, photo2);
                                z6 = z5;
                                hmVar5.Y(null, null, i10, s, null, null, t, 0L, null, storyItem13, 0);
                            }
                        }
                    }
                    z6 = z5;
                }
                storyItem13.dialogId = this.c1;
                this.K0.c(z ? null : storyItem13, this.L0);
                this.p1.k(storyItem13);
                boolean z19 = (this.D2 || (storyItem3 = this.p1.a) == null || (storyItem3 instanceof TL_stories.TL_storyItemDeleted) || (storyItem3 instanceof TL_stories.TL_storyItemSkipped)) ? false : true;
                this.v2 = z19;
                this.t2 = z19;
                if (z19) {
                    z19 = this.p1.a() && this.p1.a.isPublic;
                    this.t2 = z19;
                }
                if (z19) {
                    TL_stories.StoryItem storyItem16 = this.p1.a;
                    z19 = storyItem16.pinned || !rgb.w(this.d2, storyItem16);
                    this.t2 = z19;
                }
                this.u2 = z19;
                if (z19 && this.e1) {
                    TLRPC.Chat M0 = lj7.s1(this.d2).M0(Long.valueOf(-this.c1));
                    this.u2 = M0 != null && bf2.t0(M0);
                }
                if (this.v2) {
                    boolean z20 = this.e1;
                    int i11 = this.d2;
                    if (z20) {
                        TLRPC.Chat M02 = lj7.s1(i11).M0(Long.valueOf(-this.c1));
                        this.v2 = (M02 == null || bf2.K(M02, false) == null) ? false : true;
                    } else {
                        TLRPC.User X1 = lj7.s1(i11).X1(Long.valueOf(this.c1));
                        this.v2 = (X1 == null || rlc.p(X1) == null || !this.p1.a.isPublic) ? false : true;
                    }
                }
                px7.l0.b(new gx7(px7.n(this.d2), this.c1, storyItem13.id, (byte) 1));
                storyItem4 = this.p1.a;
                if (storyItem4 != null && !z) {
                    this.k0.P0 = storyItem4.id;
                }
                this.k0.o0.A();
                this.z2 = true;
                if (!this.d1 || this.e1) {
                    c1(false);
                }
                df8 df8Var7 = this.p1;
                TL_stories.StoryItem storyItem17 = df8Var7.a;
                agb agbVar9 = df8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (agbVar9 == null || (dibVar = agbVar9.c) == null) ? 0 : dibVar.f) == (storyItem12 == null ? storyItem12.id : (agbVar8 == null || (dibVar2 = agbVar8.c) == null) ? 0 : dibVar2.f) && (agbVar8 == null || storyItem17 == null || !TextUtils.equals(agbVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.v1 == z6 && this.u1 == z2 && this.w1 == z4)) ? false : true;
                nmbVar = this.k0;
                if (nmbVar != null && (pg6Var4 = nmbVar.B0) != null) {
                    i6 = this.q3;
                    groupCall = pg6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((agbVar8 != null || (str = agbVar8.e) == null || !str.equals(this.p1.c())) && (storyItem12 == null || (storyItem5 = this.p1.a) == null || storyItem12.id != storyItem5.id)) {
                            xd8Var = this.C1;
                            if (xd8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(xd8Var.getEditField().getText())) {
                                    nmb nmbVar6 = this.k0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.C1.getEditField().getText();
                                    nmbVar6.getClass();
                                    nmb.N(j2, storyItem12, text);
                                }
                                xw3 editField = this.C1.getEditField();
                                nmb nmbVar7 = this.k0;
                                long j3 = this.c1;
                                TL_stories.StoryItem storyItem18 = this.p1.a;
                                nmbVar7.getClass();
                                editField.setText(nmb.y(j3, storyItem18));
                                boolean z23 = this.p1.f;
                                xd8 xd8Var4 = this.C1;
                                if (z23) {
                                    xd8Var4.F1(false, false, false);
                                } else {
                                    xd8Var4.F1(true, true, false);
                                }
                            }
                            if (this.p1.f) {
                                z0();
                            }
                            this.L0.c();
                            this.x0 = 0L;
                            this.z0 = false;
                            agbVar3 = this.p1.b;
                            if (agbVar3 != null) {
                                ib9 ib9Var = this.P0.d;
                                if (ib9Var != null) {
                                    ib9Var.e(false, agbVar3.h);
                                }
                                this.P0.a.invalidate();
                            } else if (!z22) {
                                this.P0.h = 0.0f;
                            }
                            ke8 ke8Var = this.D0;
                            e41Var = e41.x;
                            if (e41Var != null && e41Var.h == ke8Var) {
                                e41Var.b();
                            }
                            this.l0.J();
                            a0();
                            z7 = true;
                        }
                        if (!z7 || (agbVar8 != null && this.p1.b == null)) {
                            this.P0.setOnSubtitleClick(null);
                            this.q3 = 0;
                            L0(this.c1, false, this.p1.f);
                            agbVar4 = this.p1.b;
                            if (agbVar4 != null) {
                                charSequence2 = agbVar4.J ? hi6.L0(2131750803) : rgb.u(this.P0.c[0], this.v1);
                            } else {
                                boolean u0 = u0();
                                df8 df8Var8 = this.p1;
                                if (u0) {
                                    TL_stories.StoryItem storyItem19 = df8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = hi6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = hi6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        nmb nmbVar8 = this.k0;
                                        if (nmbVar8 != null && (ufbVar = nmbVar8.O0) != null && (storyItem7 = this.p1.a) != null && ufbVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new ip2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.P0.b(charSequence, z22);
                                    }
                                    um5Var = this.g0;
                                    if (um5Var != null) {
                                        um5Var.f(false);
                                    }
                                    um5Var2 = this.h0;
                                    if (um5Var2 != null) {
                                        um5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = df8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.L0(2131748543));
                                        spannableStringBuilder.setSpan(new xf6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        nmb nmbVar9 = this.k0;
                                        if (nmbVar9 == null || (pg6Var = nmbVar9.B0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = pg6Var.s;
                                            i2 = 1;
                                            this.q3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) hi6.I(Math.max(i2, this.q3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = hi6.L0(2131752619);
                                    } else {
                                        b2 = 2;
                                        if (df8Var8.g() != null) {
                                            zgb g = this.p1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new ip2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                pd0 pd0Var = new pd0(15.0f, this.d2, this.P0.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(pd0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.d2;
                                                if (longValue > 0) {
                                                    TLRPC.User X12 = lj7.s1(i12).X1(g.b);
                                                    pd0Var.e(X12);
                                                    spannableStringBuilder2.append((CharSequence) rlc.r(X12));
                                                } else {
                                                    TLRPC.Chat M03 = lj7.s1(i12).M0(Long.valueOf(-g.b.longValue()));
                                                    pd0Var.b(M03);
                                                    if (M03 != null) {
                                                        spannableStringBuilder2.append((CharSequence) M03.title);
                                                    }
                                                }
                                            } else {
                                                String str5 = this.p1.a.fwd_from.from_name;
                                                if (str5 != null) {
                                                    spannableStringBuilder2.append((CharSequence) str5);
                                                }
                                            }
                                            this.P0.setOnSubtitleClick(new ey5(this, g, (byte) 21));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            ms3 ms3Var = new ms3();
                                            ms3Var.b = bm.M(1.5f);
                                            ms3Var.c = 5.0f;
                                            spannableString4.setSpan(ms3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) hi6.P(this.p1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.f1 || (storyItem6 = this.p1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = hi6.X(this.p1.a.date);
                                                String str6 = X;
                                                if (this.p1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    ms3 ms3Var2 = new ms3();
                                                    ms3Var2.b = bm.M(1.5f);
                                                    ms3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(ms3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) hi6.L0(2131751169));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                pd0 pd0Var2 = new pd0(15.0f, this.d2, this.P0.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(pd0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = si3.n(this.p1.a.from_id);
                                                int i13 = this.d2;
                                                if (n > 0) {
                                                    TLRPC.User X13 = lj7.s1(i13).X1(Long.valueOf(n));
                                                    pd0Var2.e(X13);
                                                    spannableStringBuilder3.append((CharSequence) rlc.r(X13));
                                                } else {
                                                    TLRPC.Chat M04 = lj7.s1(i13).M0(Long.valueOf(-n));
                                                    pd0Var2.b(M04);
                                                    if (M04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) M04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.P0.setOnSubtitleClick(new wz(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                ms3 ms3Var3 = new ms3();
                                                ms3Var3.b = bm.M(1.5f);
                                                ms3Var3.c = 5.0f;
                                                spannableString6.setSpan(ms3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) hi6.P(this.p1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    um5Var = this.g0;
                                    if (um5Var != null) {
                                    }
                                    um5Var2 = this.h0;
                                    if (um5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            um5Var = this.g0;
                            if (um5Var != null) {
                            }
                            um5Var2 = this.h0;
                            if (um5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        df8 df8Var9 = this.p1;
                        storyItem8 = df8Var9.a;
                        if (storyItem12 == storyItem8 && agbVar8 == df8Var9.b) {
                        }
                        this.p1.l();
                        df8Var = this.p1;
                        if ((!df8Var.g || storyItem12 != df8Var.a) && (af8Var = this.r1) != null) {
                            nmb nmbVar10 = ((emb) af8Var).d;
                            nmbVar10.Z0 = false;
                            nmbVar10.U();
                        }
                        df8 df8Var10 = this.p1;
                        z8 = (df8Var10.f || (nmbVar2 = this.k0) == null || (pg6Var3 = nmbVar2.B0) == null || !df8Var10.i(pg6Var3.j()) || !this.k0.B0.e()) ? false : true;
                        if (z8 != this.h1) {
                            this.h1 = z8;
                            if (z8) {
                                j0();
                            }
                            if (this.H1 != null && (this.g1 || this.h1)) {
                                Y0();
                            }
                            xd8 xd8Var5 = this.C1;
                            if (xd8Var5 != null) {
                                xd8Var5.setEnabled((!this.g1 || this.p1.f) && !this.h1);
                                z12 = true;
                                this.C1.F2(true);
                            } else {
                                z12 = true;
                            }
                            b0(z12);
                        }
                        linearLayout = this.H1;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(((!this.g1 || this.p1.f) && !this.h1) ? 8 : 0);
                        }
                        if (this.D2) {
                            n0();
                            k0();
                            this.B2.setVisibility(0);
                            this.C2.setVisibility(0);
                            this.v2 = false;
                            this.u2 = false;
                            this.t2 = false;
                            xd8 xd8Var6 = this.C1;
                            if (xd8Var6 != null) {
                                xd8Var6.setVisibility(8);
                            }
                            fe8 fe8Var = this.x1;
                            if (fe8Var != null) {
                                fe8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.p0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat M05 = this.c1 < j ? lj7.s1(this.d2).M0(Long.valueOf(-this.c1)) : null;
                            if (this.p1.f) {
                                if (this.C1 == null) {
                                    f0();
                                }
                                e0();
                                i0();
                                h0();
                                b3 = 0;
                                this.C1.setVisibility(0);
                            } else {
                                if ((rlc.C(this.c1) || u0()) && (xd8Var2 = this.C1) != null) {
                                    xd8Var2.setVisibility(8);
                                } else if (!this.d1 && ((!this.e1 || (this.f1 && (bf2.q(M05) || bf2.s0(M05)))) && (xd8Var3 = this.C1) != null)) {
                                    b3 = 0;
                                    xd8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            xd8 xd8Var7 = this.C1;
                            if (xd8Var7 != null) {
                                xd8Var7.setOnSendButtonLongClick(this.p1.f ? new od8(this, b3) : null);
                                xd8 xd8Var8 = this.C1;
                                boolean z24 = this.p1.f;
                                p0(true);
                                xd8Var8.T1(z24);
                                this.C1.a2(this.p1.f && !p0(true) && (this.W1 || this.C1.X0), true);
                            }
                            if (this.g1 && this.H1 == null) {
                                j0();
                            }
                            if (this.H1 != null) {
                                if (this.g1 || this.h1) {
                                    Y0();
                                }
                                this.H1.setVisibility(((!this.g1 || this.p1.f) && !this.h1) ? 8 : 0);
                            }
                            xd8 xd8Var9 = this.C1;
                            if (xd8Var9 != null) {
                                xd8Var9.setEnabled((!this.g1 || this.p1.f) && !this.h1);
                            }
                            fe8 fe8Var2 = this.x1;
                            if (fe8Var2 != null) {
                                fe8Var2.setVisibility((!this.d1 || this.p1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.B2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (rlc.C(this.c1)) {
                                k0();
                                this.C2.setVisibility(0);
                            } else {
                                ac acVar = this.C2;
                                if (acVar != null) {
                                    acVar.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.p0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(u0() ? 8 : 0);
                            }
                        }
                        c12Var = this.D1;
                        if (c12Var != null) {
                            xd8 xd8Var10 = this.C1;
                            c12Var.setVisibility((xd8Var10 == null || xd8Var10.getVisibility() != 0 || this.p1.f) ? 8 : 0);
                        }
                        op2Var = this.y1;
                        if (op2Var != null) {
                            op2Var.setVisibility((this.D2 || !this.p1.f) ? 8 : 0);
                            this.y1.a(this.m0.g0, false);
                            this.y1.setCount(this.m0.getUnreadMessagesCount());
                        }
                        fq7Var = this.B1;
                        if (fq7Var != null) {
                            if (!this.D2) {
                                df8 df8Var11 = this.p1;
                                if (df8Var11.f && (pg6Var2 = pg6.N) != null && df8Var11.i(pg6Var2.j())) {
                                    i5 = 0;
                                    fq7Var.setVisibility(i5);
                                    fq7 fq7Var2 = this.B1;
                                    pg6 pg6Var5 = pg6.N;
                                    fq7Var2.b(pg6Var5 == null && pg6Var5.r(), true);
                                    fq7 fq7Var3 = this.B1;
                                    pg6 pg6Var6 = pg6.N;
                                    fq7Var3.a(pg6Var6 != null || pg6Var6.G, true);
                                }
                            }
                            i5 = 8;
                            fq7Var.setVisibility(i5);
                            fq7 fq7Var22 = this.B1;
                            pg6 pg6Var52 = pg6.N;
                            fq7Var22.b(pg6Var52 == null && pg6Var52.r(), true);
                            fq7 fq7Var32 = this.B1;
                            pg6 pg6Var62 = pg6.N;
                            fq7Var32.a(pg6Var62 != null || pg6Var62.G, true);
                        }
                        if (this.A1 != null) {
                            this.z1.setVisibility((this.D2 || !this.p1.f) ? 8 : 0);
                            this.A1.setVisibility((this.D2 || !this.p1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.A1.getLayoutParams();
                            fq7 fq7Var4 = this.B1;
                            int M = bm.M((fq7Var4 == null || fq7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.A1.setLayoutParams(layoutParams);
                            }
                        }
                        df8Var2 = this.p1;
                        if (!df8Var2.f || ((df8Var2.h == null && df8Var2.g() == null && this.p1.e() == null) || this.D2)) {
                            if (this.l1) {
                                nmb nmbVar11 = ((emb) this.r1).d;
                                nmbVar11.L0 = false;
                                nmbVar11.U();
                                af8 af8Var2 = this.r1;
                                this.K2 = false;
                                ((emb) af8Var2).e();
                            }
                            this.l0.setVisibility(8);
                        } else {
                            dhb dhbVar = this.l0.b0;
                            df8 df8Var12 = this.p1;
                            CharSequence charSequence3 = df8Var12.h;
                            zgb g2 = df8Var12.g();
                            zgb e = this.p1.e();
                            if (this.k0.Z0) {
                                df8 df8Var13 = this.p1;
                                if (!df8Var13.g && (storyItem11 = df8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    dhbVar.b(charSequence3, g2, e, z11, storyItem12 != this.p1.a);
                                    this.l0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            dhbVar.b(charSequence3, g2, e, z11, storyItem12 != this.p1.a);
                            this.l0.setVisibility(0);
                        }
                        storyItem9 = this.p1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.m0.q(this.c1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.m0.p(false, false);
                                    this.l3 = j;
                                    xd8 xd8Var11 = this.C1;
                                    if (xd8Var11 != null) {
                                        xd8Var11.Q(true);
                                        this.C1.H2();
                                        b0(true);
                                    }
                                }
                                this.m0.setVisibility(0);
                                this.D0.invalidate();
                                if (this.r1 != null && w0()) {
                                    ((emb) this.r1).a(this.k1, this.c1);
                                }
                                z9 = this.e1;
                                ImageView imageView3 = this.o0;
                                boolean z25 = this.t2;
                                if (z9) {
                                    if (z25 && !this.p1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    fe8 fe8Var3 = this.q0;
                                    if (fe8Var3 != null) {
                                        fe8Var3.setVisibility(8);
                                    }
                                    this.e0.setVisibility((this.d1 || this.p1.f) ? 8 : 0);
                                    this.e0.getLayoutParams().width = bm.M(40.0f);
                                } else {
                                    if (z25 && !this.p1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    fe8 fe8Var4 = this.q0;
                                    if (fe8Var4 != null) {
                                        fe8Var4.setVisibility((!this.u2 || this.p1.f) ? 8 : 0);
                                    }
                                    this.e0.setVisibility((this.w1 || this.p1.f) ? 8 : 0);
                                }
                                this.e0.requestLayout();
                                this.k0.e1.append(this.c1, i);
                                if (this.l1) {
                                    F0(0L);
                                    X0();
                                    this.F0.b();
                                }
                                this.m0.setLivePlayer(this.k0.B0);
                                this.m1 = 0;
                                if (this.k0.O0 != null && (storyItem10 = this.p1.a) != null) {
                                    int i14 = storyItem10.id;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < this.k0.O0.i.size()) {
                                            ab7 ab7Var = (ab7) this.k0.O0.i.get(i4);
                                            if (ab7Var != null && ab7Var.f1() == i14) {
                                                this.m1 = i4;
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                int i15 = this.k1;
                                this.n1 = i15;
                                int i16 = this.b1;
                                this.o1 = i16;
                                if (this.k0.R0) {
                                    this.n1 = (i16 - 1) - i15;
                                }
                                z10 = this.p1.e;
                                b6 b6Var = this.W;
                                if (z10) {
                                    b6Var.setVisibility(8);
                                } else {
                                    b6Var.setVisibility(0);
                                    this.F2 = this.p1.h() ? 1.0f : 0.5f;
                                    boolean h = this.p1.h();
                                    gb9 gb9Var = this.a0;
                                    if (h) {
                                        gb9Var.setVisibility(0);
                                        this.b0.setVisibility(8);
                                        b6 b6Var2 = this.W;
                                        this.k0.getClass();
                                        b6Var2.setContentDescription(hi6.L0(!nmb.D1 ? 2131748025 : 2131743407));
                                    } else {
                                        gb9Var.setVisibility(8);
                                        this.b0.setVisibility(0);
                                        this.W.setContentDescription(hi6.L0(2131747797));
                                    }
                                    this.W.setAlpha((1.0f - this.E3) * this.F2);
                                }
                                df8 df8Var14 = this.p1;
                                agbVar5 = df8Var14.b;
                                if (agbVar5 == null) {
                                    this.d0.a(this.d1, agbVar5, z21 && this.C3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = df8Var14.a;
                                    zjb zjbVar = this.d0;
                                    boolean z26 = this.d1;
                                    if (storyItem21 != null) {
                                        zjbVar.b(z26, storyItem21, z21 && this.C3);
                                    } else {
                                        zjbVar.b(z26, null, z21 && this.C3);
                                    }
                                }
                                this.C3 = false;
                                this.d0.setTranslationX(this.W.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.R2 = false;
                                    TL_stories.StoryItem storyItem22 = this.p1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.f0.setReaction(null);
                                    } else {
                                        this.f0.setReaction(xd9.d(reaction));
                                    }
                                }
                                agbVar6 = this.p1.b;
                                if (agbVar6 == null && agbVar6.J) {
                                    g0();
                                    this.K1.set(this.p1.b.c.x);
                                    this.K1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.L1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.L1 = null;
                                    }
                                    eib eibVar = this.K1;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = eibVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(f73.h);
                                        this.L1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        eibVar.setAlpha(1.0f);
                                    }
                                } else if (this.K1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.L1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.L1 = null;
                                    }
                                    if (z21 && this.K1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.K1.animate().alpha(0.0f).setDuration(180L).setInterpolator(f73.h).withEndAction(new ld8(this, b2));
                                        this.L1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.K1.setAlpha(0.0f);
                                        this.K1.setVisibility(8);
                                    }
                                }
                                cf8 cf8Var = this.Y0;
                                this.k0.getClass();
                                cf8Var.a(nmb.D1, false);
                                if (this.l1 && this.p1.a != null) {
                                    bg4.b("StoryViewer displayed story dialogId=" + this.c1 + " storyId=" + this.p1.a.id + " " + this.p1.d());
                                }
                                if (this.d1) {
                                    xca.d(this.d2, this.c1, this.p1.a);
                                }
                                og0 og0Var = this.P0.b;
                                ufb ufbVar3 = this.k0.O0;
                                og0Var.setPadding(0, 0, (ufbVar3 != null || ufbVar3.g() == this.o1) ? 0 : bm.M(56.0f), 0);
                                lj7.s1(this.d2).l4.l(this.p1.a);
                                if (!z && !this.d1 && this.a3 == null && !goa.S && goa.T) {
                                    ld8 ld8Var = new ld8(this, (byte) 3);
                                    this.a3 = ld8Var;
                                    bm.g3(ld8Var, 500L);
                                }
                                um5Var3 = this.h0;
                                if ((um5Var3 != null || !um5Var3.W) && this.p1.h()) {
                                    this.k0.getClass();
                                    if (nmb.D1) {
                                        i3 = 0;
                                        if (lj7.e1().getInt("taptostorysoundhint", 0) < 2) {
                                            bm.r(this.r3);
                                            bm.g3(this.r3, 250L);
                                        }
                                        imageView = this.U;
                                        if (imageView != null) {
                                            imageView.setVisibility((!u0() || v0() || ((df8Var3 = this.p1) != null && df8Var3.e)) ? i3 : 8);
                                        }
                                        imageView2 = this.V;
                                        if (imageView2 != null) {
                                            imageView2.setVisibility((!this.p1.f || this.d0.f) ? 8 : i3);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                i3 = 0;
                                imageView = this.U;
                                if (imageView != null) {
                                }
                                imageView2 = this.V;
                                if (imageView2 != null) {
                                }
                            }
                        }
                        this.m0.q(this.c1, null);
                        this.m0.setVisibility(8);
                        this.D0.invalidate();
                        if (this.r1 != null) {
                            ((emb) this.r1).a(this.k1, this.c1);
                        }
                        z9 = this.e1;
                        ImageView imageView32 = this.o0;
                        boolean z252 = this.t2;
                        if (z9) {
                        }
                        this.e0.requestLayout();
                        this.k0.e1.append(this.c1, i);
                        if (this.l1) {
                        }
                        this.m0.setLivePlayer(this.k0.B0);
                        this.m1 = 0;
                        if (this.k0.O0 != null) {
                            int i142 = storyItem10.id;
                            i4 = 0;
                            while (true) {
                                if (i4 < this.k0.O0.i.size()) {
                                }
                                i4++;
                            }
                        }
                        int i152 = this.k1;
                        this.n1 = i152;
                        int i162 = this.b1;
                        this.o1 = i162;
                        if (this.k0.R0) {
                        }
                        z10 = this.p1.e;
                        b6 b6Var3 = this.W;
                        if (z10) {
                        }
                        df8 df8Var142 = this.p1;
                        agbVar5 = df8Var142.b;
                        if (agbVar5 == null) {
                        }
                        this.C3 = false;
                        this.d0.setTranslationX(this.W.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        agbVar6 = this.p1.b;
                        if (agbVar6 == null) {
                        }
                        if (this.K1 != null) {
                        }
                        cf8 cf8Var2 = this.Y0;
                        this.k0.getClass();
                        cf8Var2.a(nmb.D1, false);
                        if (this.l1) {
                            bg4.b("StoryViewer displayed story dialogId=" + this.c1 + " storyId=" + this.p1.a.id + " " + this.p1.d());
                        }
                        if (this.d1) {
                        }
                        og0 og0Var2 = this.P0.b;
                        ufb ufbVar32 = this.k0.O0;
                        og0Var2.setPadding(0, 0, (ufbVar32 != null || ufbVar32.g() == this.o1) ? 0 : bm.M(56.0f), 0);
                        lj7.s1(this.d2).l4.l(this.p1.a);
                        if (!z) {
                            ld8 ld8Var2 = new ld8(this, (byte) 3);
                            this.a3 = ld8Var2;
                            bm.g3(ld8Var2, 500L);
                        }
                        um5Var3 = this.h0;
                        if (um5Var3 != null) {
                        }
                        this.k0.getClass();
                        if (nmb.D1) {
                        }
                        i3 = 0;
                        imageView = this.U;
                        if (imageView != null) {
                        }
                        imageView2 = this.V;
                        if (imageView2 != null) {
                        }
                    }
                }
                z7 = false;
                if (agbVar8 != null) {
                }
                xd8Var = this.C1;
                if (xd8Var != null) {
                }
                if (this.p1.f) {
                }
                this.L0.c();
                this.x0 = 0L;
                this.z0 = false;
                agbVar3 = this.p1.b;
                if (agbVar3 != null) {
                }
                ke8 ke8Var2 = this.D0;
                e41Var = e41.x;
                if (e41Var != null) {
                    e41Var.b();
                }
                this.l0.J();
                a0();
                z7 = true;
                if (z7) {
                }
                this.P0.setOnSubtitleClick(null);
                this.q3 = 0;
                L0(this.c1, false, this.p1.f);
                agbVar4 = this.p1.b;
                if (agbVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                um5Var = this.g0;
                if (um5Var != null) {
                }
                um5Var2 = this.h0;
                if (um5Var2 != null) {
                }
                df8 df8Var92 = this.p1;
                storyItem8 = df8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.p1.l();
                df8Var = this.p1;
                if (!df8Var.g) {
                }
                nmb nmbVar102 = ((emb) af8Var).d;
                nmbVar102.Z0 = false;
                nmbVar102.U();
                df8 df8Var102 = this.p1;
                if (df8Var102.f) {
                }
                if (z8 != this.h1) {
                }
                linearLayout = this.H1;
                if (linearLayout != null) {
                }
                if (this.D2) {
                }
                c12Var = this.D1;
                if (c12Var != null) {
                }
                op2Var = this.y1;
                if (op2Var != null) {
                }
                fq7Var = this.B1;
                if (fq7Var != null) {
                }
                if (this.A1 != null) {
                }
                df8Var2 = this.p1;
                if (df8Var2.f) {
                }
                if (this.l1) {
                }
                this.l0.setVisibility(8);
                storyItem9 = this.p1.a;
                if (storyItem9 != null) {
                }
                this.m0.q(this.c1, null);
                this.m0.setVisibility(8);
                this.D0.invalidate();
                if (this.r1 != null) {
                }
                z9 = this.e1;
                ImageView imageView322 = this.o0;
                boolean z2522 = this.t2;
                if (z9) {
                }
                this.e0.requestLayout();
                this.k0.e1.append(this.c1, i);
                if (this.l1) {
                }
                this.m0.setLivePlayer(this.k0.B0);
                this.m1 = 0;
                if (this.k0.O0 != null) {
                }
                int i1522 = this.k1;
                this.n1 = i1522;
                int i1622 = this.b1;
                this.o1 = i1622;
                if (this.k0.R0) {
                }
                z10 = this.p1.e;
                b6 b6Var32 = this.W;
                if (z10) {
                }
                df8 df8Var1422 = this.p1;
                agbVar5 = df8Var1422.b;
                if (agbVar5 == null) {
                }
                this.C3 = false;
                this.d0.setTranslationX(this.W.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
                if (z7) {
                }
                agbVar6 = this.p1.b;
                if (agbVar6 == null) {
                }
                if (this.K1 != null) {
                }
                cf8 cf8Var22 = this.Y0;
                this.k0.getClass();
                cf8Var22.a(nmb.D1, false);
                if (this.l1) {
                }
                if (this.d1) {
                }
                og0 og0Var22 = this.P0.b;
                ufb ufbVar322 = this.k0.O0;
                og0Var22.setPadding(0, 0, (ufbVar322 != null || ufbVar322.g() == this.o1) ? 0 : bm.M(56.0f), 0);
                lj7.s1(this.d2).l4.l(this.p1.a);
                if (!z) {
                }
                um5Var3 = this.h0;
                if (um5Var3 != null) {
                }
                this.k0.getClass();
                if (nmb.D1) {
                }
                i3 = 0;
                imageView = this.U;
                if (imageView != null) {
                }
                imageView2 = this.V;
                if (imageView2 != null) {
                }
            }
        }
        z6 = z3;
        storyItem4 = this.p1.a;
        if (storyItem4 != null) {
            this.k0.P0 = storyItem4.id;
        }
        this.k0.o0.A();
        this.z2 = true;
        if (!this.d1) {
        }
        c1(false);
        df8 df8Var72 = this.p1;
        TL_stories.StoryItem storyItem172 = df8Var72.a;
        agb agbVar92 = df8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (agbVar92 == null || (dibVar = agbVar92.c) == null) ? 0 : dibVar.f) == (storyItem12 == null ? storyItem12.id : (agbVar8 == null || (dibVar2 = agbVar8.c) == null) ? 0 : dibVar2.f)) {
        }
        if (z21) {
        }
        nmbVar = this.k0;
        if (nmbVar != null) {
            i6 = this.q3;
            groupCall = pg6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (agbVar8 != null) {
        }
        xd8Var = this.C1;
        if (xd8Var != null) {
        }
        if (this.p1.f) {
        }
        this.L0.c();
        this.x0 = 0L;
        this.z0 = false;
        agbVar3 = this.p1.b;
        if (agbVar3 != null) {
        }
        ke8 ke8Var22 = this.D0;
        e41Var = e41.x;
        if (e41Var != null) {
        }
        this.l0.J();
        a0();
        z7 = true;
        if (z7) {
        }
        this.P0.setOnSubtitleClick(null);
        this.q3 = 0;
        L0(this.c1, false, this.p1.f);
        agbVar4 = this.p1.b;
        if (agbVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        um5Var = this.g0;
        if (um5Var != null) {
        }
        um5Var2 = this.h0;
        if (um5Var2 != null) {
        }
        df8 df8Var922 = this.p1;
        storyItem8 = df8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.p1.l();
        df8Var = this.p1;
        if (!df8Var.g) {
        }
        nmb nmbVar1022 = ((emb) af8Var).d;
        nmbVar1022.Z0 = false;
        nmbVar1022.U();
        df8 df8Var1022 = this.p1;
        if (df8Var1022.f) {
        }
        if (z8 != this.h1) {
        }
        linearLayout = this.H1;
        if (linearLayout != null) {
        }
        if (this.D2) {
        }
        c12Var = this.D1;
        if (c12Var != null) {
        }
        op2Var = this.y1;
        if (op2Var != null) {
        }
        fq7Var = this.B1;
        if (fq7Var != null) {
        }
        if (this.A1 != null) {
        }
        df8Var2 = this.p1;
        if (df8Var2.f) {
        }
        if (this.l1) {
        }
        this.l0.setVisibility(8);
        storyItem9 = this.p1.a;
        if (storyItem9 != null) {
        }
        this.m0.q(this.c1, null);
        this.m0.setVisibility(8);
        this.D0.invalidate();
        if (this.r1 != null) {
        }
        z9 = this.e1;
        ImageView imageView3222 = this.o0;
        boolean z25222 = this.t2;
        if (z9) {
        }
        this.e0.requestLayout();
        this.k0.e1.append(this.c1, i);
        if (this.l1) {
        }
        this.m0.setLivePlayer(this.k0.B0);
        this.m1 = 0;
        if (this.k0.O0 != null) {
        }
        int i15222 = this.k1;
        this.n1 = i15222;
        int i16222 = this.b1;
        this.o1 = i16222;
        if (this.k0.R0) {
        }
        z10 = this.p1.e;
        b6 b6Var322 = this.W;
        if (z10) {
        }
        df8 df8Var14222 = this.p1;
        agbVar5 = df8Var14222.b;
        if (agbVar5 == null) {
        }
        this.C3 = false;
        this.d0.setTranslationX(this.W.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
        if (z7) {
        }
        agbVar6 = this.p1.b;
        if (agbVar6 == null) {
        }
        if (this.K1 != null) {
        }
        cf8 cf8Var222 = this.Y0;
        this.k0.getClass();
        cf8Var222.a(nmb.D1, false);
        if (this.l1) {
        }
        if (this.d1) {
        }
        og0 og0Var222 = this.P0.b;
        ufb ufbVar3222 = this.k0.O0;
        og0Var222.setPadding(0, 0, (ufbVar3222 != null || ufbVar3222.g() == this.o1) ? 0 : bm.M(56.0f), 0);
        lj7.s1(this.d2).l4.l(this.p1.a);
        if (!z) {
        }
        um5Var3 = this.h0;
        if (um5Var3 != null) {
        }
        this.k0.getClass();
        if (nmb.D1) {
        }
        i3 = 0;
        imageView = this.U;
        if (imageView != null) {
        }
        imageView2 = this.V;
        if (imageView2 != null) {
        }
    }

    public final void X(Runnable runnable) {
        if (lj7.s1(this.d2).x2()) {
            i5.b(this.d2);
            return;
        }
        int i = goa.a0;
        if (i <= 0 || !this.L2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        goa.a0 = i2;
        goa.P(i2);
        de deVar = new de(0, this.c0, getContext());
        deVar.setTitle(hi6.M0(2131744445, null));
        deVar.n(hi6.M0(2131744446, null));
        String M0 = hi6.M0(2131746387, null);
        oe oeVar = new oe(runnable, (byte) 15);
        deVar.m0 = M0;
        deVar.n0 = oeVar;
        String M02 = hi6.M0(2131752564, null);
        id8 id8Var = new id8((byte) 3);
        deVar.o0 = M02;
        deVar.p0 = id8Var;
        deVar.show();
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
        int max = (int) (Math.max(bm.e1().x, bm.e1().y) / bm.p);
        String m = io4.m(max, max, "_");
        ArrayList arrayList11 = this.s3;
        arrayList11.clear();
        ArrayList arrayList12 = this.t3;
        arrayList12.clear();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.I0;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((rc9) arrayList.get(i6)).b(false);
            i6++;
        }
        arrayList.clear();
        int i7 = 0;
        while (i7 < 2) {
            int i8 = this.k1;
            if (i7 == 0) {
                i = i8 - 1;
                imageReceiver = this.G0;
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
                ArrayList arrayList14 = this.X0;
                isEmpty = arrayList14.isEmpty();
                arrayList2 = this.W0;
                if (isEmpty && i >= arrayList2.size()) {
                    K0((agb) arrayList14.get(i - arrayList2.size()), imageReceiver, m);
                } else if (!arrayList2.isEmpty()) {
                    if (i < 0) {
                        i = i5;
                    }
                    if (i >= arrayList2.size()) {
                        i = arrayList2.size() - 1;
                    }
                    TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList2.get(i);
                    long j = this.c1;
                    storyItem3.dialogId = j;
                    agb s = this.t1.s(j, storyItem3);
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
                        int i10 = (messageMedia == null || !ab7.M4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.Y(st5.g(str4), m.concat("_pframe"), st5.g(storyItem3.firstFramePath), m, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = m;
                                imageReceiver.Z(st5.g(str4), str5, null, null, null, 0L, null, null, 0);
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
                                TLRPC.PhotoSize x = wf4.x(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                st5 b = st5.b(bgb.B(this.d2, storyItem3));
                                String concat = m.concat("_pframe");
                                st5 c = st5.c(x, storyItem3.media.getDocument());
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
                                    TLRPC.PhotoSize x2 = wf4.x(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    wf4.v(800, photo.sizes);
                                    imageReceiver2.Y(null, null, st5.i(x2, photo), m, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !ab7.M4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = bgb.B(this.d2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = wf4.H(this.d2).G(storyItem);
                        }
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("?account=");
                            sb2.append(this.d2);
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
                            sb2.append(URLEncoder.encode(wf4.C(B), "UTF-8"));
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
                            arrayList7.add(Uri.parse("tg://" + wf4.s(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (ot3.d()) {
                                            wf4.H(this.d2).Z(B, storyItem, 1, 1);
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
                                rc9 rc9Var = new rc9(this);
                                rc9Var.e(xd9.d(tL_mediaAreaSuggestedReaction.reaction));
                                rc9Var.b(this.B0);
                                arrayList10 = arrayList5;
                                arrayList10.add(rc9Var);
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
                ImageReceiver imageReceiver3 = this.H0;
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
                    ArrayList arrayList142 = this.X0;
                    isEmpty = arrayList142.isEmpty();
                    arrayList2 = this.W0;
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
        emb embVar = (emb) this.r1;
        nmb nmbVar = embVar.d;
        if (goa.j() && goa.b()) {
            boolean z2 = nmbVar.H0;
            ArrayList arrayList17 = nmbVar.M0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((mmb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                mmb mmbVar = new mmb(nmbVar, nmbVar.D0, nmbVar.C0);
                mmbVar.setOnSeekUpdate(new seb((Object) embVar, (Object) mmbVar, (byte) 28));
                mmbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                mmbVar.document = document;
                if (document != null) {
                    hh4.J.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = hh4.I;
                }
                mmbVar.preparePlayer(uri, nmb.D1, nmb.B1);
                arrayList17.add(mmbVar);
                if (arrayList17.size() > 2) {
                    ((mmb) arrayList17.remove(i13)).release(null);
                }
            }
        }
    }

    public final void Y(int i) {
        this.f2 = false;
        this.w2 = true;
        this.c3 = false;
        this.e1 = false;
        this.f1 = false;
        long j = this.c1;
        bf8 bf8Var = this.P0;
        ad0 ad0Var = this.O0;
        if (j >= 0) {
            this.d1 = j == dlc.h(this.d2).e();
            TLRPC.User X1 = lj7.s1(this.d2).X1(Long.valueOf(this.c1));
            TL_account.RequirementToContact P2 = lj7.s1(this.d2).P2(this.c1);
            this.g1 = !dlc.h(this.d2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            this.i1 = si3.j(P2);
            ad0Var.q(X1);
            bf8Var.a.getImageReceiver().U(X1, ad0Var, null);
            L0(this.c1, true, false);
        } else {
            this.d1 = false;
            this.e1 = true;
            if (this.t1.g(j)) {
                this.c3 = true;
            } else {
                boolean z = o21.a;
            }
            TLRPC.Chat M0 = lj7.s1(this.d2).M0(Long.valueOf(-this.c1));
            boolean V = bf2.V(M0);
            this.f1 = !V;
            if (!V && lj7.s1(this.d2).N0(-this.c1) == null) {
                zl7.a0(this.d2).H0(-this.c1, true, new CountDownLatch(1), false, false, 0);
            }
            this.g1 = this.f1 && !bf2.q(M0);
            this.i1 = lj7.s1(this.d2).M1(this.c1);
            ad0Var.p(M0);
            bf8Var.a.getImageReceiver().U(M0, ad0Var, null);
            L0(this.c1, true, false);
        }
        if (this.l1 && (this.d1 || this.e1)) {
            bgb bgbVar = this.t1;
            long j2 = this.c1;
            to6 to6Var = bgbVar.m;
            ptc ptcVar = (ptc) to6Var.f(j2);
            if (ptcVar == null) {
                ptcVar = new ptc(bgbVar.a, j2, bgbVar);
                to6Var.k(j2, ptcVar);
            }
            ptcVar.b(true);
        }
        b1();
        this.k1 = i;
        if (i < 0) {
            this.k1 = 0;
        }
        this.x0 = 0L;
        this.z0 = false;
        this.j3 = null;
        this.k3 = null;
        boolean z2 = this.e1;
        ke8 ke8Var = this.D0;
        nmb nmbVar = this.k0;
        int i2 = 8;
        df8 df8Var = this.p1;
        if (z2) {
            l0();
            if (this.C1 == null && (this.f1 || df8Var.f)) {
                f0();
            }
            if (this.C1 != null) {
                TLRPC.Chat M02 = lj7.s1(this.d2).M0(Long.valueOf(-this.c1));
                xd8 xd8Var = this.C1;
                if (df8Var.f || (!u0() && this.f1 && (bf2.q(M02) || bf2.s0(M02)))) {
                    i2 = 0;
                }
                xd8Var.setVisibility(i2);
                xd8 xd8Var2 = this.C1;
                boolean z3 = df8Var.f;
                p0(true);
                xd8Var2.T1(z3);
                this.C1.a2(df8Var.f && !p0(true) && (this.W1 || this.C1.X0), true);
                xw3 editField = this.C1.getEditField();
                long j3 = this.c1;
                TL_stories.StoryItem storyItem = df8Var.a;
                nmbVar.getClass();
                editField.setText(nmb.y(j3, storyItem));
                this.C1.L1(this.d2, this.c1);
                this.C1.A2(M02, null);
            }
            io ioVar = this.r0;
            s83 s83Var = this.c0;
            if (ioVar == null) {
                io ioVar2 = new io(false, false, false);
                this.r0 = ioVar2;
                fe8 fe8Var = this.e0;
                ioVar2.setCallback(fe8Var);
                this.r0.u(s83Var.i(cyb.A6));
                this.r0.w(bm.M(14.0f));
                this.t0 = new gn(fe8Var);
            }
            fe8 fe8Var2 = this.q0;
            if (fe8Var2 != null && this.s0 == null) {
                io ioVar3 = new io(false, false, false);
                this.s0 = ioVar3;
                ioVar3.setCallback(fe8Var2);
                this.s0.u(s83Var.i(cyb.A6));
                this.s0.w(bm.M(14.0f));
                this.u0 = new gn(fe8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.b1 = getStoriesCount();
            ke8Var.invalidate();
            invalidate();
        } else if (this.d1) {
            l0();
            boolean z4 = df8Var.f;
            fe8 fe8Var3 = this.x1;
            if (z4) {
                fe8Var3.setVisibility(8);
                if (this.C1 == null) {
                    f0();
                }
                this.C1.setVisibility(0);
            } else {
                fe8Var3.setVisibility(0);
                xd8 xd8Var3 = this.C1;
                if (xd8Var3 != null) {
                    xd8Var3.setVisibility(8);
                }
            }
            xd8 xd8Var4 = this.C1;
            if (xd8Var4 != null) {
                boolean z5 = df8Var.f;
                p0(true);
                xd8Var4.T1(z5);
                this.C1.a2(df8Var.f && !p0(true) && (this.W1 || this.C1.X0), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.a1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(nmbVar.P0));
                    if (indexOf < 0 && !this.a1.isEmpty()) {
                        if (nmbVar.P0 > ((Integer) this.a1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (nmbVar.P0 < ((Integer) o40.h(1, this.a1)).intValue()) {
                            indexOf = this.a1.size() - 1;
                        }
                    }
                    this.k1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.X0.isEmpty();
                    ArrayList arrayList2 = this.W0;
                    if (isEmpty) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i3)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i3)).id > this.t1.f.get(this.c1)) {
                                this.k1 = i3;
                                break;
                            }
                        }
                    } else {
                        this.k1 = arrayList2.size();
                    }
                }
            }
            W0(false);
            ke8Var.invalidate();
            invalidate();
        } else {
            if (this.C1 == null) {
                f0();
            }
            if (this.g1 && this.H1 == null) {
                j0();
            }
            if (this.H1 != null) {
                if (this.g1 || this.h1) {
                    Y0();
                }
                this.H1.setVisibility(((!this.g1 || df8Var.f) && !this.h1) ? 8 : 0);
            }
            eib eibVar = this.K1;
            if (eibVar != null) {
                eibVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            xd8 xd8Var5 = this.C1;
            if (xd8Var5 != null) {
                xd8Var5.setVisibility((u0() || rlc.C(this.c1)) ? 8 : 0);
                xd8 xd8Var6 = this.C1;
                boolean z6 = df8Var.f;
                p0(true);
                xd8Var6.T1(z6);
                this.C1.a2(df8Var.f && !p0(true) && (this.W1 || this.C1.X0), true);
                xw3 editField2 = this.C1.getEditField();
                long j4 = this.c1;
                TL_stories.StoryItem storyItem2 = df8Var.a;
                nmbVar.getClass();
                editField2.setText(nmb.y(j4, storyItem2));
                this.C1.L1(this.d2, this.c1);
                TLRPC.UserFull Y1 = lj7.s1(this.d2).Y1(this.c1);
                if (Y1 != null) {
                    this.C1.A2(null, Y1);
                } else {
                    lj7.s1(this.d2).f3(lj7.s1(this.d2).X1(Long.valueOf(this.c1)), this.a2, false, null);
                }
            }
            this.b1 = getStoriesCount();
            fe8 fe8Var4 = this.x1;
            if (fe8Var4 != null) {
                fe8Var4.setVisibility(8);
            }
            ke8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.h1;
        TextView textView = this.I1;
        if (z) {
            if (textView != null) {
                textView.setText(hi6.M0(2131748541, null));
            }
            TextView textView2 = this.J1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(hi6.M0(this.f1 ? 2131744222 : 2131744050, null));
        }
        TextView textView3 = this.J1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.J1.setText(hi6.M0(2131744049, null));
        }
    }

    public final void Z() {
        oe8 oe8Var = this.l0;
        if (oe8Var.W.w()) {
            oe8Var.W.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.a1;
        nmb nmbVar = this.k0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.X0;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((agb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == nmbVar.P0) {
                        this.k1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.a1.indexOf(Integer.valueOf(nmbVar.P0));
            if (indexOf < 0 && !this.a1.isEmpty()) {
                if (nmbVar.P0 > ((Integer) this.a1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (nmbVar.P0 < ((Integer) o40.h(1, this.a1)).intValue()) {
                    indexOf = this.a1.size() - 1;
                }
            }
            this.k1 = i + indexOf;
        } else {
            int i3 = nmbVar.e1.get(this.c1, -1);
            this.k1 = i3;
            if (i3 == -1 && !nmbVar.N0 && (peerStories = this.V0) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.W0;
                    if (i4 >= arrayList3.size()) {
                        break;
                    }
                    if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.V0.max_read_id) {
                        this.k1 = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        if (this.k1 == -1) {
            this.k1 = 0;
        }
    }

    public final void a0() {
        if (this.l1) {
            ((emb) this.r1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.e3;
        if (c8Var == null || this.d3 == null || c8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(nmb.B1 - 0.2f) < 0.05f) {
                this.e3.setSubtext(hi6.M0(2131743129, null));
            } else if (Math.abs(nmb.B1 - 0.5f) < 0.05f) {
                this.e3.setSubtext(hi6.M0(2131743131, null));
            } else if (Math.abs(nmb.B1 - 1.0f) < 0.05f) {
                this.e3.setSubtext(hi6.M0(2131743132, null));
            } else if (Math.abs(nmb.B1 - 1.5f) < 0.05f) {
                this.e3.setSubtext(hi6.M0(2131743133, null));
            } else {
                float abs = Math.abs(nmb.B1 - 2.0f);
                c8 c8Var2 = this.e3;
                if (abs < 0.05f) {
                    c8Var2.setSubtext(hi6.M0(2131743130, null));
                } else {
                    c8Var2.setSubtext(hi6.a0(null, null, 2131743134, oya.a(nmb.B1).concat("x")));
                }
            }
        }
        this.d3.x0(z, nmb.B1);
    }

    public final void b0(boolean z) {
        if (this.C1 != null && this.G2 && this.B0) {
            ld8 ld8Var = this.p3;
            bm.r(ld8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.t1.B;
            this.C1.Q(true);
            boolean z2 = this.g1;
            df8 df8Var = this.p1;
            if ((z2 && !df8Var.f) || this.h1) {
                this.L2 = false;
                this.C1.setEnabled(false);
                this.C1.V1(" ", z);
                return;
            }
            if (this.i1 > 0) {
                this.L2 = false;
                this.C1.setEnabled(true);
                this.C1.V1(j9b.U0(hi6.a0(null, null, 2131743484, hi6.E(this.i1, ','))), z);
                return;
            }
            if (!df8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.d2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.L2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.d2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.C1.getEditField().getPaint().measureText(hi6.a0(null, null, 2131744448, String.format(locale, "%02d:%02d", 99, 99)));
                    this.C1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.C1.getEditField().getMeasuredWidth();
                    xd8 xd8Var = this.C1;
                    if (f >= measuredWidth) {
                        String a0 = hi6.a0(null, null, 2131744448, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        xd8Var.e = a0;
                        xd8Var.f = format;
                        xd8Var.w2(z);
                    } else {
                        xd8Var.V1(hi6.a0(null, null, 2131744449, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    bm.g3(ld8Var, 1000L);
                    return;
                }
            }
            this.L2 = false;
            this.C1.setEnabled(true);
            boolean z3 = df8Var.f;
            xd8 xd8Var2 = this.C1;
            if (!z3) {
                xd8Var2.V1(hi6.M0(this.f1 ? 2131745890 : 2131745895, null), z);
                return;
            }
            long starsPrice = xd8Var2.getStarsPrice();
            xd8 xd8Var3 = this.C1;
            if (starsPrice <= 0) {
                xd8Var3.V1(hi6.M0(2131751964, null), z);
                return;
            }
            xd8Var3.V1(j9b.a1(false, hi6.a0(null, null, 2131751963, hi6.E((int) starsPrice, ',')), this.C1.g7), z);
            ip2 ip2Var = this.C1.g7[0];
            if (ip2Var != null) {
                ip2Var.H = 0.9f;
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        ufb ufbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.W0;
        arrayList.clear();
        nmb nmbVar = this.k0;
        if (!nmbVar.N0) {
            ArrayList arrayList2 = this.a1;
            int i = 0;
            ArrayList arrayList3 = this.X0;
            if (arrayList2 != null && (ufbVar = nmbVar.O0) != null) {
                if (ufbVar instanceof ofb) {
                    arrayList3.clear();
                    ArrayList E = lj7.s1(this.d2).O1().E(this.c1);
                    String str = ((ofb) nmbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            agb agbVar = (agb) E.get(i2);
                            dib dibVar = agbVar.c;
                            if (dibVar != null && !dibVar.g && TextUtils.equals(dibVar.K0, str)) {
                                arrayList3.add(agbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.a1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    ab7 f = nmbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (nmbVar.O0 != null) {
                while (i < nmbVar.O0.i.size()) {
                    arrayList.add(((ab7) nmbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = nmbVar.Q0;
                if (peerStories == null || si3.n(peerStories.peer) != this.c1) {
                    x = this.t1.x(this.c1);
                    this.V0 = x;
                    if (x == null) {
                        x = this.t1.y(this.c1);
                        this.V0 = x;
                    }
                } else {
                    x = nmbVar.Q0;
                    this.V0 = x;
                }
                this.e2 = 0;
                if (x != null) {
                    this.e2 = x.stories.size();
                    arrayList.addAll(this.V0.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.t1.E(this.c1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        } else if (!nmbVar.S0) {
            arrayList.add(nmbVar.T0);
        }
        this.b1 = getStoriesCount();
    }

    public final boolean c0() {
        byte b = 1;
        if (this.T2) {
            if (this.S2.getReactionsWindow() == null) {
                Q0(false);
                return true;
            }
            int i = this.Z1;
            jd9 jd9Var = this.S2;
            if (i > 0) {
                bm.w1(jd9Var.getReactionsWindow().c);
                return true;
            }
            jd9Var.getReactionsWindow().d();
            return true;
        }
        ie8 ie8Var = this.K0;
        if (ie8Var != null) {
            um5 um5Var = ie8Var.c;
            if (um5Var != null) {
                um5Var.f(true);
                ie8Var.c = null;
            }
            ie8Var.b = null;
            ie8Var.invalidate();
            ie8Var.b(false);
        }
        oe8 oe8Var = this.l0;
        if (oe8Var.W.w()) {
            oe8Var.W.e(false);
            return true;
        }
        um5 um5Var2 = this.g0;
        if (um5Var2 != null) {
            um5Var2.f(true);
        }
        um5 um5Var3 = this.h0;
        if (um5Var3 != null) {
            um5Var3.f(true);
        }
        vm5 vm5Var = this.x2;
        if (vm5Var != null) {
            vm5Var.a();
        }
        ze8 ze8Var = this.U0;
        if (ze8Var != null && ze8Var.a) {
            ze8Var.a();
            return true;
        }
        xd8 xd8Var = this.C1;
        if (xd8Var != null && xd8Var.V0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
            boolean z = this.C1.d1;
            de deVar = alertDialog$Builder.a;
            if (z) {
                deVar.S = hi6.M0(2131751354, null);
                deVar.U = hi6.M0(2131751355, null);
            } else {
                deVar.S = hi6.M0(2131751351, null);
                deVar.U = hi6.M0(2131751352, null);
            }
            alertDialog$Builder.j(hi6.M0(2131751353, null), new jd8(this, b));
            alertDialog$Builder.g(hi6.M0(2131751730, null), null);
            ((emb) this.r1).h(deVar);
            return true;
        }
        jd9 jd9Var2 = this.G1;
        if (jd9Var2 != null && jd9Var2.getReactionsWindow() != null && !this.G1.getReactionsWindow().r) {
            this.G1.getReactionsWindow().d();
            return true;
        }
        xd8 xd8Var2 = this.C1;
        if (xd8Var2 != null && xd8Var2.T0()) {
            int i2 = this.Z1;
            xd8 xd8Var3 = this.C1;
            if (i2 > 0) {
                bm.w1(xd8Var3.getEmojiView());
                return true;
            }
            xd8Var3.N0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < bm.M(20.0f)) {
            if (oe8Var.getVisibility() != 0 || oe8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            oe8Var.D();
            this.H2 = false;
            this.D0.invalidate();
            return true;
        }
        xd8 xd8Var4 = this.C1;
        if (xd8Var4 != null) {
            long j = this.c1;
            TL_stories.StoryItem storyItem = this.p1.a;
            Editable editText = xd8Var4.getEditText();
            this.k0.getClass();
            nmb.N(j, storyItem, editText);
        }
        bm.w1(this.C1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        t02 t02Var;
        boolean z2;
        int i2;
        df8 df8Var = this.p1;
        TL_stories.StoryItem storyItem = df8Var.a;
        if (storyItem == null) {
            storyItem = df8Var.c;
        }
        boolean z3 = this.e1;
        if (z3 || this.d1) {
            if (storyItem == null) {
                this.b2.setText("");
                this.g2.setVisibility(8);
                this.c2.setVisibility(8);
                return;
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            nmb nmbVar = this.k0;
            fe8 fe8Var = this.e0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.b2.setText(nmbVar.O0 == null ? hi6.M0(2131747769, null) : hi6.M0(2131747768, null));
                    this.b2.setTranslationX(bm.M(16.0f));
                    this.c2.setVisibility(8);
                    this.g2.setVisibility(8);
                } else {
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= storyItem.views.recent_viewers.size()) {
                            i = i3;
                            break;
                        }
                        TLObject b2 = lj7.s1(this.d2).b2(storyItem.views.recent_viewers.get(i4).longValue());
                        if (b2 != null) {
                            this.c2.b(i5, this.d2, b2);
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
                        t02Var = this.c2;
                        if (i6 >= i) {
                            break;
                        }
                        t02Var.b(i6, this.d2, null);
                        i6++;
                    }
                    t02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        ip2 ip2Var = new ip2(R.drawable.mini_views_likes, 0);
                        ip2Var.y = -53704;
                        ip2Var.n = bm.M(0.2f);
                        spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        ip2 ip2Var2 = new ip2(R.drawable.mini_repost_story, 0);
                        ip2Var2.y = -14161823;
                        ip2Var2.n = bm.M(0.2f);
                        spannableStringBuilder.setSpan(ip2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.b2.setText(spannableStringBuilder);
                    t02 t02Var2 = this.c2;
                    if (i5 == 0) {
                        t02Var2.setVisibility(8);
                        this.b2.setTranslationX(bm.M(16.0f));
                    } else {
                        t02Var2.setVisibility(0);
                        this.b2.setTranslationX(bm.M(10.0f) + ds1.l(i5, 1, bm.M(20.0f), bm.M(24.0f) + bm.M(13.0f)));
                    }
                    this.g2.setVisibility(0);
                }
                fe8Var.getLayoutParams().width = bm.M(40.0f);
                this.p0.requestLayout();
                return;
            }
            if (storyViews == null) {
                storyViews = new TL_stories.TL_storyViews();
                storyItem.views = storyViews;
            }
            if (storyViews.views_count <= 0) {
                storyViews.views_count = 1;
            }
            io ioVar = this.s0;
            if (ioVar == null || (i2 = storyViews.forwards_count) <= 0) {
                this.w0 = false;
            } else {
                ioVar.t(Integer.toString(i2), z && this.w0, true);
                this.w0 = true;
            }
            int i7 = storyItem.views.reactions_count;
            if (i7 > 0) {
                this.r0.t(Integer.toString(i7), z && this.v0, true);
                this.v0 = true;
                z2 = true;
            } else {
                this.v0 = false;
                z2 = false;
            }
            if (!z) {
                this.t0.e(true, z2 ? 1.0f : 0.0f);
                gn gnVar = this.u0;
                if (gnVar != null) {
                    gnVar.e(true, this.w0 ? 1.0f : 0.0f);
                }
            }
            TLRPC.Chat M0 = lj7.s1(this.d2).M0(Long.valueOf(-this.c1));
            if (!(this.f1 && (bf2.q(M0) || bf2.s0(M0))) && storyItem.views.views_count > 0) {
                this.b2.setText(nmbVar.O0 == null ? hi6.M0(2131747769, null) : hi6.M0(2131747768, null));
                this.b2.setTranslationX(bm.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new ip2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) bm.p0(storyItem.views.views_count, 0));
                this.b2.setText(spannableStringBuilder2);
            } else {
                this.b2.setText("");
            }
            fe8Var.getLayoutParams().width = (int) (bm.M(40.0f) + (this.v0 ? this.r0.d + bm.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.x1.getLayoutParams()).rightMargin = bm.M(40.0f) + fe8Var.getLayoutParams().width;
            fe8 fe8Var2 = this.q0;
            if (fe8Var2 != null) {
                fe8Var2.getLayoutParams().width = (int) (bm.M(40.0f) + (this.w0 ? this.s0.d + bm.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.x1.getLayoutParams()).rightMargin += fe8Var2.getLayoutParams().width;
                fe8Var2.requestLayout();
            }
            this.x1.requestLayout();
            fe8Var.requestLayout();
            this.c2.setVisibility(8);
            this.g2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = df8Var.a;
            ie8 ie8Var = this.K0;
            if (storyItem2 == null) {
                ie8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < ie8Var.getChildCount(); i8++) {
                if (ie8Var.getChildAt(i8) instanceof ckb) {
                    ((ckb) ie8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.j2 == null) {
            o51 o51Var = new o51(this, getContext(), this.c0);
            this.j2 = o51Var;
            o51Var.d3 = new be8(this);
            o51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.E0();
            o51 o51Var2 = this.j2;
            o51Var2.X0 = true;
            o51Var2.v0();
            o51 o51Var3 = this.j2;
            o51Var3.Y0 = new ce8(this);
            o51Var3.j0().setText(this.C1.getFieldText());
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
        throw new UnsupportedOperationException("Method not decompiled: ef8.d1():void");
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pg6 pg6Var;
        int i3 = rv7.A5;
        nmb nmbVar = this.k0;
        boolean z = false;
        if (i == i3 || (i == rv7.C5 && nmbVar.O0 == objArr[0])) {
            af8 af8Var = this.r1;
            if (af8Var == null || !((emb) af8Var).d.H0) {
                if (this.l1) {
                    b1();
                    if (this.b1 == 0) {
                        if (this.f2) {
                            return;
                        }
                        this.f2 = true;
                        ((emb) this.r1).j();
                        return;
                    }
                    int i4 = this.k1;
                    ArrayList arrayList = this.W0;
                    int size = arrayList.size();
                    ArrayList arrayList2 = this.X0;
                    if (i4 >= arrayList2.size() + size) {
                        this.k1 = (arrayList2.size() + arrayList.size()) - 1;
                    }
                    W0(false);
                    if (this.d1 || this.e1) {
                        c1(true);
                    }
                }
                TL_stories.PeerStories peerStories = nmbVar.Q0;
                if (peerStories != null) {
                    this.t1.U(peerStories, true);
                } else {
                    long j = this.c1;
                    if (j != 0) {
                        bgb bgbVar = this.t1;
                        TL_stories.PeerStories x = bgbVar.x(j);
                        if (x == null) {
                            x = bgbVar.y(j);
                            z = true;
                        }
                        bgbVar.U(x, z);
                    }
                }
                c8 c8Var = this.T0;
                if (c8Var != null) {
                    c8Var.animate().alpha((this.t1.L(this.c1) && this.p1.e && !goa.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == rv7.p3) {
            W0(false);
            return;
        }
        if (i == rv7.n4) {
            this.l0.b0.invalidate();
            return;
        }
        if (i == rv7.I5) {
            b0(true);
            return;
        }
        if (i == rv7.e3) {
            uy n = lj7.s1(this.d2).O1().n();
            if (n == null || !n.a(this.d2, 1) || this.r1 == null) {
                return;
            }
            zv0 zv0Var = new zv0(this, (byte) 9);
            Context X = bm.X(getContext());
            if (X == null) {
                X = LaunchActivity.I1;
            }
            ((emb) this.r1).h(new bb6(n.b(), this.d2, null, X, zv0Var));
            return;
        }
        if (i == rv7.l3) {
            TL_account.RequirementToContact P2 = lj7.s1(this.d2).P2(this.c1);
            boolean z2 = this.c1 >= 0 && !dlc.h(this.d2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            if (this.g1 == z2 && this.i1 == si3.j(P2)) {
                return;
            }
            this.g1 = z2;
            this.i1 = si3.j(P2);
            W0(false);
            b0(true);
            return;
        }
        if (i == rv7.V) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.c1 == (-((TLRPC.ChatFull) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != rv7.H2) {
            if (i == rv7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (nmbVar == null || (pg6Var = nmbVar.B0) == null || pg6Var.j() != longValue) {
            return;
        }
        W0(false);
        xd8 xd8Var = this.C1;
        if (xd8Var != null) {
            xd8Var.Q(true);
            this.C1.F2(true);
            b0(true);
        }
        sd8 sd8Var = this.m0;
        if (sd8Var != null) {
            pg6 pg6Var2 = sd8Var.Q;
            if (sd8Var.I != (pg6Var2 != null ? pg6Var2.m() : 0L)) {
                sd8Var.e.O(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zx1 zx1Var;
        Canvas canvas2;
        io ioVar;
        io ioVar2;
        d1();
        if (this.e1 && (ioVar2 = this.r0) != null) {
            ioVar2.setBounds(0, 0, getMeasuredWidth(), bm.M(40.0f));
        }
        if (this.e1 && (ioVar = this.s0) != null) {
            ioVar.setBounds(0, 0, getMeasuredWidth(), bm.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.V2;
        LinearLayout linearLayout = this.p0;
        fe8 fe8Var = this.e0;
        if (z) {
            float measuredWidth = (fe8Var.getMeasuredWidth() / 2.0f) + fe8Var.getX() + linearLayout.getX();
            float measuredHeight = (fe8Var.getMeasuredHeight() / 2.0f) + fe8Var.getY() + linearLayout.getY();
            int M = bm.M(24.0f);
            float f = M / 2.0f;
            float U1 = bm.U1(this.X2, measuredWidth - f, f73.g.getInterpolation(this.W2));
            float U12 = bm.U1(this.Y2, measuredHeight - f, this.W2);
            int X1 = bm.X1(this.W2, this.Z2, M);
            if (this.Q2) {
                qm qmVar = this.P2;
                if (qmVar != null) {
                    float f2 = X1;
                    qmVar.setBounds((int) U1, (int) U12, (int) (U1 + f2), (int) (U12 + f2));
                    this.P2.draw(canvas);
                }
            } else {
                float f3 = X1;
                ImageReceiver imageReceiver = this.O2;
                imageReceiver.i0(U1, U12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.R2) {
            float measuredWidth2 = (fe8Var.getMeasuredWidth() / 2.0f) + fe8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (fe8Var.getMeasuredHeight() / 2.0f) + fe8Var.getY() + linearLayout.getY();
            int M2 = bm.M(120.0f);
            if (this.Q2) {
                sm smVar = this.N2;
                if (smVar != null) {
                    float f4 = M2 / 2.0f;
                    smVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
                    this.N2.b(canvas);
                    if (this.N2.c()) {
                        this.N2.d(this);
                        this.N2 = null;
                        this.R2 = false;
                    }
                } else {
                    this.R2 = false;
                }
            } else {
                float f5 = M2;
                float f6 = f5 / 2.0f;
                float f7 = measuredWidth2 - f6;
                float f8 = measuredHeight2 - f6;
                ImageReceiver imageReceiver2 = this.M2;
                imageReceiver2.i0(f7, f8, f5, f5);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().w()) {
                    this.R2 = false;
                }
            }
        }
        xd8 xd8Var = this.C1;
        if (xd8Var != null) {
            zx1 zx1Var2 = xd8Var.n2;
            zx1 zx1Var3 = xd8Var.o2;
            if (xd8Var.getAlpha() == 0.0f || (zx1Var = xd8Var.f1) == null || zx1Var.getParent() == null || xd8Var.f1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(xd8Var.f1.getX() + zx1Var2.getX() + zx1Var3.getX() + xd8Var.getX(), xd8Var.f1.getY() + zx1Var2.getY() + zx1Var3.getY() + xd8Var.getY());
            if (xd8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, xd8Var.getMeasuredWidth(), xd8Var.getMeasuredHeight(), (int) (xd8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            xd8Var.f1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        m55 m55Var;
        float M;
        if (view == this.E2) {
            canvas.save();
            canvas.clipRect(0.0f, this.E2.getY(), getMeasuredWidth(), this.E2.getY() + this.E2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        xd8 xd8Var = this.C1;
        Paint paint = this.O1;
        fe8 fe8Var = this.e0;
        cf8 cf8Var = this.Y0;
        if (view == xd8Var) {
            float f = this.R1;
            df8 df8Var = this.p1;
            if (f > 0.0f && !df8Var.f) {
                cf8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), cf8Var.l);
            }
            RectF rectF = cf8Var.h;
            RectF rectF2 = cf8Var.i;
            RectF rectF3 = cf8Var.j;
            rectF.set(this.C1.getX(), this.C1.getY() + this.C1.getAnimatedTop() + bm.M(1.33f), this.C1.getX() + this.C1.getMeasuredWidth(), this.C1.getY() + this.C1.getMeasuredHeight());
            float M2 = bm.M(40.0f);
            if (df8Var.f) {
                M = bm.M(46.0f);
                M2 = bm.M(46.0f);
                fq7 fq7Var = this.B1;
                if (fq7Var != null && fq7Var.getVisibility() == 0) {
                    M2 += bm.M(46.0f);
                }
            } else {
                if (this.t2) {
                    M2 += bm.M(46.0f);
                }
                if (this.u2 && this.e1) {
                    M2 += bm.M(46.0f);
                }
                if (fe8Var != null && fe8Var.getVisibility() == 0) {
                    M2 = (M2 - bm.M(40.0f)) + fe8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(bm.M(10.0f) + M, ((this.C1.getY() + this.C1.getMeasuredHeight()) - bm.M(5.0f)) - bm.M(38.0f), (getMeasuredWidth() - bm.M(10.0f)) - M2, (this.C1.getY() + this.C1.getMeasuredHeight()) - bm.M(5.0f));
            this.C1.setTranslationX((1.0f - this.R1) * M);
            this.C1.getEditField().setTranslationY(io4.z(1.0f, this.R1, -bm.M(2.0f), this.C1.getMeasuredHeight() > bm.M(50.0f) ? ((1.0f - this.R1) * (this.C1.getMeasuredHeight() - bm.M(50.0f))) + 0.0f : 0.0f));
            float M3 = bm.M(50.0f) / 2.0f;
            bm.Y1(this.R1, rectF2, cf8Var.h, rectF3);
            rm0 rm0Var = this.M1;
            if (rm0Var != null) {
                rm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                rm0Var.s(M3);
                rm0Var.setAlpha((int) ((1.0f - this.E3) * (1.0f - this.S1) * 255.0f * getHideInterfaceAlpha()));
                rm0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.R1 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else {
            if (xd8Var != null && xd8Var.U0(view)) {
                float M4 = bm.M(30.0f);
                RectF rectF4 = cf8Var.k;
                RectF rectF5 = cf8Var.k;
                rectF4.set(0.0f, view.getY() + bm.M(1.0f), getWidth(), bm.M(20.0f) + getHeight());
                this.B3.rewind();
                this.B3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.B3);
                rm0 rm0Var2 = this.N1;
                if (rm0Var2 != null) {
                    rm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    rm0Var2.t(M4, M4, M4, M4);
                    rm0Var2.setAlpha(rv7.d4);
                    rm0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.G1 || this.C1 == null) {
                if (view == this.S2) {
                    view.setTranslationY((this.p0.getY() + (fe8Var.getY() + (-(r2.getMeasuredHeight() - this.S2.getPaddingBottom())))) - bm.M(18.0f));
                } else {
                    ke8 ke8Var = this.D0;
                    if (view == ke8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (m55Var = this.h3) != null && !m55Var.r) {
                        RecordingCanvas h = m55Var.h(getMeasuredWidth(), getMeasuredHeight());
                        h.drawColor(hp2.f(0.2f, -16777216, -1));
                        h.translate(ke8Var.getX(), ke8Var.getY());
                        view.draw(h);
                        m55Var.i();
                    }
                }
            } else {
                view.setTranslationY(((this.C1.getY() + this.C1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - bm.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.y1 != null || getContext() == null) {
            return;
        }
        op2 op2Var = new op2(getContext(), this.i3);
        this.y1 = op2Var;
        op2Var.setOnClickListener(new md8(this, (byte) 5));
        addView(this.y1, h3f.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        s83 s83Var = this.c0;
        xd8 xd8Var = new xd8(this, bm.X(getContext()), this, new yv0(s83Var, (byte) 4));
        this.C1 = xd8Var;
        xw3 editField = xd8Var.getEditField();
        editField.getClass();
        pw3 pw3Var = new pw3(editField, (byte) 0);
        editField.u0 = pw3Var;
        pw3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        pw3 pw3Var2 = new pw3(editField, (byte) 1);
        editField.v0 = pw3Var2;
        pw3Var2.b = 5;
        pw3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.C1.getEditField().setScaleX(0.0f);
        this.C1.setOverrideKeyboardAnimation(true);
        this.C1.setClipChildren(false);
        this.C1.setDelegate(new yd8(this));
        setDelegate(this.C1);
        xd8 xd8Var2 = this.C1;
        xd8Var2.i6 = false;
        xd8Var2.j6 = true;
        if (this.p1.f) {
            xd8Var2.F1(false, false, false);
        } else {
            xd8Var2.F1(true, true, false);
        }
        this.C1.updateColors();
        xd8 xd8Var3 = this.C1;
        xd8Var3.k6 = true;
        addView(xd8Var3, h3f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.o3 != null) {
            this.C1.F2(false);
        }
        this.C1.v3 = this.a2;
        k40 k40Var = this.n2;
        ((ArrayList) k40Var.g).add(this.D0);
        ((ArrayList) k40Var.g).add(this);
        if (this.B0) {
            this.C1.i1();
        }
        b0(false);
        if (u0()) {
            this.C1.setVisibility(8);
        }
        c12 c12Var = new c12(getContext(), s83Var, this.i3, this.g3);
        this.D1 = c12Var;
        c12Var.setOnClickListener(new jd8(this, (byte) 2));
        addView(this.D1, h3f.e(57, rv7.W4, 85));
        this.D1.setVisibility(8);
        this.C1.setSideButtonsForAttach(this.D1);
        this.j0 = getChildCount();
    }

    public final void g0() {
        if (this.K1 != null) {
            return;
        }
        eib eibVar = new eib(getContext(), this.c0);
        this.K1 = eibVar;
        eibVar.setOnClickListener(new md8(this, (byte) 7));
        this.K1.setAlpha(0.0f);
        this.K1.setVisibility(8);
        addView(this.K1, h3f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.a1;
    }

    public long getCurrentPeer() {
        return this.c1;
    }

    public int getListPosition() {
        return this.m1;
    }

    public Bitmap getPlayingBitmap() {
        ke8 ke8Var = this.D0;
        Bitmap createBitmap = Bitmap.createBitmap(ke8Var.getWidth(), ke8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.k1;
    }

    public bgb getStoriesController() {
        return lj7.s1(this.d2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.e2, this.W0.size()) + this.X0.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.W0;
    }

    public final void h0() {
        if (this.B1 != null || getContext() == null) {
            return;
        }
        fq7 fq7Var = new fq7(getContext(), this.i3);
        this.B1 = fq7Var;
        fq7Var.setOnClickListener(new md8(this, (byte) 9));
        fq7 fq7Var2 = this.B1;
        pg6 pg6Var = pg6.N;
        boolean z = true;
        fq7Var2.b(pg6Var != null && pg6Var.r(), false);
        fq7 fq7Var3 = this.B1;
        pg6 pg6Var2 = pg6.N;
        if (pg6Var2 != null && !pg6Var2.G) {
            z = false;
        }
        fq7Var3.a(z, false);
        addView(this.B1, h3f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.A1 != null || getContext() == null) {
            return;
        }
        this.z1 = new n38(getContext(), this.d2);
        o38 o38Var = new o38(getContext(), this.z1, this.i3);
        this.A1 = o38Var;
        o38Var.setOnClickListener(new md8(this, (byte) 10));
        this.A1.setOnLongClickListener(new od8(this, (byte) 1));
        addView(this.A1, h3f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.z1, h3f.d(rv7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void j0() {
        if (this.H1 != null) {
            return;
        }
        if (this.C1 == null) {
            f0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.H1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(R.drawable.mini_switch_lock);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.I1 = textView;
        textView.setTextColor(-8026747);
        this.I1.setTextSize(1, 16.0f);
        this.I1.setText(hi6.M0(this.f1 ? 2131744222 : 2131744050, null));
        TextView textView2 = new TextView(getContext());
        this.J1 = textView2;
        textView2.setTextColor(-1);
        this.J1.setTextSize(1, 12.0f);
        TextView textView3 = this.J1;
        int M = bm.M(40.0f);
        textView3.setBackground(cyb.g0(M, M, M, M, 452984831, 855638015, 855638015));
        this.J1.setGravity(17);
        r9f.a(this.J1);
        this.J1.setText(hi6.M0(2131744049, null));
        this.J1.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        this.H1.addView(imageView, h3f.t(22, 22, 16, 12, 1, 4, 0));
        this.H1.addView(this.I1, h3f.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.H1.addView(this.J1, h3f.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.C1.addView(this.H1, h3f.d(-1, -1.0f, rv7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.C2 != null) {
            return;
        }
        ac acVar = new ac(getContext(), (byte) 29);
        this.C2 = acVar;
        acVar.setTextSize(1, 14.0f);
        this.C2.setTextColor(hp2.f(0.5f, -16777216, -1));
        this.C2.setGravity(19);
        this.C2.setText(hi6.M0(2131744048, null));
        addView(this.C2, h3f.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.x1 != null) {
            return;
        }
        fe8 fe8Var = new fe8(this, getContext(), (byte) 0);
        this.x1 = fe8Var;
        fe8Var.setClickable(true);
        addView(this.x1, h3f.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        n91 n91Var = new n91(this, getContext());
        this.g2 = n91Var;
        n91Var.setOnClickListener(new md8(this, (byte) 8));
        this.x1.addView(this.g2, h3f.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        t02 t02Var = new t02((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.c2 = t02Var;
        t02Var.setAvatarsTextSize(bm.M(18.0f));
        this.x1.addView(this.c2, h3f.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b2 = textView;
        textView.setTextSize(1, 14.0f);
        this.b2.setTextColor(-1);
        this.x1.addView(this.b2, h3f.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.Y0.s);
        n91 n91Var2 = this.g2;
        int M = bm.M(15.0f);
        int o = hp2.o(-1, rv7.E1);
        n91Var2.setBackground(cyb.g0(M, M, M, M, 0, o, o));
        imageView.setBackground(cyb.K(hp2.o(-1, rv7.E1), -bm.M(2.0f), -bm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.p1.f) {
            return;
        }
        boolean p = dlc.h(this.d2).p();
        s83 s83Var = this.c0;
        if (p) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, hi6.M0(2131744447, null), false, s83Var).setOnClickListener(new md8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(hp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        td8 td8Var = new td8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, hi6.M0(2131744447, null), false, s83Var);
        c.setOnClickListener(new md8(this, (byte) 13));
        c.setIcon(td8Var);
    }

    public final void n0() {
        if (this.B2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(hi6.M0(2131744010, null));
        int i = cyb.A6;
        s83 s83Var = this.c0;
        ezb.X(textView, i, s83Var);
        TextView textView2 = new TextView(getContext());
        r9f.a(textView2);
        textView2.setText(hi6.M0(2131754215, null));
        int i2 = cyb.Bi;
        ezb.X(textView2, i2, s83Var);
        textView2.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 15.0f);
        int M = bm.M(8.0f);
        int i3 = cyb.xi;
        int u0 = cyb.u0(i3, s83Var);
        int o = hp2.o(cyb.u0(i2, s83Var), 30);
        wv9 g0 = cyb.g0(M, M, M, M, u0, o, o);
        azb M2 = ezb.M(i3);
        azb g = ezb.g(i2, 30);
        textView2.setBackground(g0);
        ezb.j(textView2, g0, M2, g, s83Var);
        textView2.setOnClickListener(new md8(this, (byte) 6));
        linearLayout.addView(textView, h3f.o(-1, -2));
        linearLayout.addView(textView2, h3f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, h3f.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.D0.addView(frameLayout);
        this.B2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
        String M0 = hi6.M0(u0() ? 2131751523 : 2131751446, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(u0() ? 2131751524 : 2131751447, null);
        alertDialog$Builder.j(hi6.M0(2131751557, null), new jd8(this, b));
        alertDialog$Builder.g(hi6.M0(2131752564, null), new id8((byte) 2));
        ((emb) this.r1).h(deVar);
        deVar.i();
    }

    @Override // mwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0 = true;
        this.F0.I();
        this.H0.I();
        this.G0.I();
        this.M2.I();
        this.O2.I();
        xd8 xd8Var = this.C1;
        if (xd8Var != null) {
            xd8Var.i1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I0;
            if (i >= arrayList.size()) {
                rv7.f(this.d2).b(this, rv7.V);
                rv7.f(this.d2).b(this, rv7.H2);
                rv7.f(this.d2).b(this, rv7.A5);
                rv7.f(this.d2).b(this, rv7.p3);
                rv7.f(this.d2).b(this, rv7.C5);
                rv7.f(this.d2).b(this, rv7.I5);
                rv7.f(this.d2).b(this, rv7.e3);
                rv7.f(this.d2).b(this, rv7.l3);
                rv7.f(this.d2).b(this, rv7.E);
                rv7.e().b(this, rv7.n4);
                return;
            }
            ((rc9) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // mwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0 = false;
        this.F0.K();
        this.H0.K();
        this.G0.K();
        this.M2.K();
        this.O2.K();
        xd8 xd8Var = this.C1;
        if (xd8Var != null) {
            xd8Var.h1();
        }
        qm qmVar = this.P2;
        if (qmVar != null) {
            qmVar.o(this);
            this.P2 = null;
        }
        sm smVar = this.N2;
        if (smVar != null) {
            smVar.d(this);
            this.N2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I0;
            if (i >= arrayList.size()) {
                rv7.f(this.d2).n(this, rv7.V);
                rv7.f(this.d2).n(this, rv7.H2);
                rv7.f(this.d2).n(this, rv7.A5);
                rv7.f(this.d2).n(this, rv7.p3);
                rv7.f(this.d2).n(this, rv7.C5);
                rv7.f(this.d2).n(this, rv7.I5);
                rv7.f(this.d2).n(this, rv7.e3);
                rv7.f(this.d2).n(this, rv7.l3);
                rv7.f(this.d2).n(this, rv7.E);
                rv7.e().n(this, rv7.n4);
                return;
            }
            ((rc9) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // mwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.Y0.d.setBounds(0, 0, getMeasuredWidth(), bm.M(72.0f));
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
        jd9 jd9Var;
        zd8 zd8Var;
        nmb nmbVar = this.k0;
        if (nmbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = bm.m;
        }
        byte b = 0;
        if (this.l1 && this.A2 == null) {
            this.Z1 = ((emb) this.r1).d.q0;
        } else {
            this.Z1 = 0;
        }
        int size = nmbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.Z1;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.Z1 < bm.M(20.0f)) {
            this.Z1 = 0;
        }
        int i3 = this.Z1;
        jd9 jd9Var2 = this.S2;
        if (jd9Var2 == null || jd9Var2.getReactionsWindow() == null || this.S2.getReactionsWindow().r) {
            xd8 xd8Var = this.C1;
            if (xd8Var != null && (xd8Var.T0() || this.C1.Z3)) {
                int measuredHeight = this.C1.getEmojiView().getMeasuredHeight();
                xd8 xd8Var2 = this.C1;
                if (measuredHeight == 0) {
                    i3 = xd8Var2.getEmojiPadding();
                } else if (xd8Var2.o4) {
                    xd8Var2.R();
                    i3 = this.C1.getStickersExpandedHeight();
                } else {
                    i3 = xd8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.S2.getReactionsWindow().c.animate().translationY(-this.Z1).setDuration(250L).setInterpolator(kb.w).start();
            i3 = 0;
        }
        boolean z2 = this.W1;
        int i4 = this.P1;
        bf8 bf8Var = this.P0;
        byte b2 = 1;
        if (i4 != i3) {
            this.W1 = false;
            df8 df8Var = this.p1;
            if (i3 <= 0 || !this.l1) {
                f = 8.0f;
                xd8 xd8Var3 = this.C1;
                if (xd8Var3 != null) {
                    nmb.N(this.c1, df8Var.a, xd8Var3.getEditText());
                }
            } else {
                this.W1 = true;
                this.J2 = false;
                this.U1 = i3;
                if (this.G1 == null) {
                    f = 8.0f;
                    jd9 jd9Var3 = new jd9(1, this.d2, new yv0(this.c0, (byte) 6), getContext(), LaunchActivity.Q());
                    this.G1 = jd9Var3;
                    jd9Var3.setHint(hi6.M0(this.f1 ? 2131744223 : 2131744060, null));
                    jd9 jd9Var4 = this.G1;
                    jd9Var4.O0 = true;
                    addView(jd9Var4, this.j0, h3f.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.G1.setDelegate(new he8(this));
                    this.G1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.G1.setFragment(LaunchActivity.Q());
                this.G1.setHint(hi6.M0(this.f1 ? 2131744223 : 2131744060, null));
                td9 td9Var = td9.B;
                if (td9Var != null) {
                    td9Var.l = true;
                }
                td9 td9Var2 = td9.C;
                if (td9Var2 != null) {
                    td9Var2.l = true;
                }
            }
            xd8 xd8Var4 = this.C1;
            if (xd8Var4 != null) {
                xd8Var4.a2(df8Var.f && !p0(true) && this.W1, true);
            }
            if (this.W1 && (zd8Var = this.E2) != null) {
                zd8Var.setVisibility(0);
            }
            if (!this.W1 && (jd9Var = this.G1) != null) {
                jd9Var.k();
            }
            bf8Var.setEnabled(!this.W1);
            if (this.C1 != null) {
                bm.W3(null, !this.W1, 0.1f, true, true);
            }
            if (this.l1 && this.W1) {
                nmb nmbVar2 = ((emb) this.r1).d;
                if (!nmbVar2.y) {
                    nmbVar2.y = true;
                    nmbVar2.U();
                }
            }
            this.P1 = i3;
            ValueAnimator valueAnimator = this.Q1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.o2.d();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.i2, i3);
            this.Q1 = ofFloat;
            ofFloat.addUpdateListener(new pd8(this, b));
            this.Q1.addListener(new vd8(this, b2));
            boolean z3 = this.W1;
            ValueAnimator valueAnimator2 = this.Q1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.Q1.setInterpolator(kb.w);
                nmbVar.i();
            } else {
                valueAnimator2.setDuration(500L);
                this.Q1.setInterpolator(f73.h);
            }
            this.Q1.start();
            boolean z4 = this.W1;
            if (z4 != z2) {
                if (z4) {
                    eq eqVar = this.q1;
                    Canvas canvas = (Canvas) eqVar.b;
                    Bitmap bitmap = (Bitmap) eqVar.c;
                    q0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (bm.B(bm.J0(bitmap)) < 0.15f) {
                        canvas.drawColor(hp2.o(-1, rv7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (df8Var.f) {
                        um5 um5Var = this.E1;
                        if (um5Var != null) {
                            if (!um5Var.W) {
                                removeView(um5Var);
                            }
                        }
                        if (!p0(true) && lj7.e1().getInt("taptostoryhighlighthint", 0) < 3) {
                            lj7.e1().edit().putInt("taptostoryhighlighthint", lj7.e1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            um5 um5Var2 = new um5(getContext(), 3);
                            this.E1 = um5Var2;
                            um5Var2.u(hi6.M0(2131748531, null));
                            this.E1.setPadding(bm.M(f), 0, bm.M(f), 0);
                            um5 um5Var3 = this.E1;
                            um5Var3.L = Layout.Alignment.ALIGN_OPPOSITE;
                            um5Var3.r0 = new g28(this, um5Var2, (byte) 18);
                            addView(um5Var3, h3f.e(-1, 100, 87));
                            this.E1.w();
                            d1();
                        }
                    }
                } else {
                    xd8 xd8Var5 = this.C1;
                    if (xd8Var5 != null) {
                        xd8Var5.getEditField().clearFocus();
                    }
                    um5 um5Var4 = this.E1;
                    if (um5Var4 != null) {
                        um5Var4.f(true);
                    }
                }
                this.V1 = true;
            } else {
                this.V1 = false;
            }
        } else {
            f = 8.0f;
        }
        xd8 xd8Var6 = this.C1;
        if (xd8Var6 != null && xd8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.C1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        ke8 ke8Var = this.D0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ke8Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > bm.M(64.0f);
        this.Y1 = z5;
        int M2 = (size - ((z5 ? bm.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.Y1) {
            this.l2 = (((-M2) + size) - size2) - bm.M(64.0f);
        } else {
            this.l2 = ((-M2) + size) - size2;
        }
        if (this.Y1 != this.X1) {
            ke8Var.setLayoutParams(layoutParams2);
        }
        fe8 fe8Var = this.x1;
        if (fe8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) fe8Var.getLayoutParams();
            if (this.Y1) {
                layoutParams3.topMargin = bm.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - bm.M(48.0f);
            }
        }
        ac acVar = this.C2;
        if (acVar != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) acVar.getLayoutParams();
            boolean z6 = this.Y1;
            ac acVar2 = this.C2;
            if (z6) {
                c = 0;
                acVar2.setTextColor(hp2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = bm.M(12.0f) + M2 + size2;
                rVar = this.k2;
                if (rVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) rVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = ps9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = bm.M(64.0f) + i3;
                    }
                }
                z = this.Y1;
                oe8 oe8Var = this.l0;
                LinearLayout linearLayout = this.p0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - bm.M(12.0f)) - bm.M(40.0f);
                    int M3 = this.d1 ? bm.M(40.0f) : bm.M(56.0f);
                    ((FrameLayout.LayoutParams) oe8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.X1 != this.Y1) {
                        oe8Var.setLayoutParams((FrameLayout.LayoutParams) oe8Var.getLayoutParams());
                    }
                    oe8Var.u0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = bm.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) oe8Var.getLayoutParams()).bottomMargin = bm.M(f);
                    if (this.X1 != this.Y1) {
                        oe8Var.setLayoutParams((FrameLayout.LayoutParams) oe8Var.getLayoutParams());
                    }
                    oe8Var.u0 = bm.M(f);
                }
                this.w2 = true;
                M = bm.M(48.0f);
                if (this.d0.getVisibility() == 0) {
                    M += bm.M(60.0f);
                }
                if (this.W.getVisibility() == 0) {
                    M += bm.M(40.0f);
                }
                og0 og0Var = bf8Var.b;
                TextView[] textViewArr = bf8Var.c;
                layoutParams = (FrameLayout.LayoutParams) og0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    bf8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.X1 = this.Y1;
            }
            acVar2.setTextColor(hp2.o(-1, rv7.U2));
            layoutParams4.topMargin = ((M2 + size2) - bm.M(12.0f)) - bm.M(40.0f);
        }
        c = 0;
        rVar = this.k2;
        if (rVar != null) {
        }
        z = this.Y1;
        oe8 oe8Var2 = this.l0;
        LinearLayout linearLayout2 = this.p0;
        if (z) {
        }
        this.w2 = true;
        M = bm.M(48.0f);
        if (this.d0.getVisibility() == 0) {
        }
        if (this.W.getVisibility() == 0) {
        }
        og0 og0Var2 = bf8Var.b;
        TextView[] textViewArr2 = bf8Var.c;
        layoutParams = (FrameLayout.LayoutParams) og0Var2.getLayoutParams();
        if (layoutParams.rightMargin != M) {
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.X1 = this.Y1;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.R1 = -1.0f;
        this.w2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        pg6 pg6Var;
        TLRPC.Peer l;
        long e = dlc.h(this.d2).e();
        long j = this.c1;
        nmb nmbVar = this.k0;
        if (j >= 0) {
            if (nmbVar == null || (pg6Var = nmbVar.B0) == null || !pg6Var.o()) {
                return false;
            }
            return !z || (l = nmbVar.B0.l()) == null || this.c1 == si3.n(l) || si3.n(l) == e || this.c1 == e;
        }
        pg6 pg6Var2 = nmbVar.B0;
        if (pg6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = pg6Var2.l();
        TLRPC.Chat M0 = lj7.s1(this.d2).M0(Long.valueOf(-this.c1));
        if (nmbVar.B0.o() || bf2.w(14, M0)) {
            return l2 == null || this.c1 == si3.n(l2) || si3.n(l2) == dlc.h(this.d2).e();
        }
        return false;
    }

    public final void q0(Canvas canvas, int i, int i2) {
        k40 k40Var = this.n2;
        if (((gy) k40Var.e) != null) {
            if (((SurfaceView) k40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    bm.z0((SurfaceView) k40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) k40Var.f;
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
        ke8 ke8Var = this.D0;
        canvas.scale(i / ke8Var.getMeasuredWidth(), i2 / ke8Var.getMeasuredHeight());
        this.F0.h(canvas, null);
        canvas.restore();
    }

    public final void r0(wjb wjbVar, TL_stories.StoryItem storyItem) {
        af8 af8Var = this.r1;
        yjb yjbVar = new yjb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.c0);
        yjbVar.M0(wjbVar);
        rs1 rs1Var = yjbVar.h1;
        if (rs1Var != null) {
            for (View view : rs1Var.getViewPages()) {
                if (view instanceof sjb) {
                    ((sjb) view).f(false);
                }
            }
        }
        yjbVar.G0(true);
        yjbVar.J1 = new gt6(this, storyItem, (byte) 29);
        ((emb) af8Var).h(yjbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.G1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        um5 um5Var;
        k40 k40Var;
        gy gyVar;
        if (viewGroup != null) {
            um5 um5Var2 = this.g0;
            if ((um5Var2 == null || !um5Var2.W) && ((um5Var = this.h0) == null || !um5Var.W)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        oe8 oe8Var = this.l0;
                        if (childAt == oe8Var) {
                            Rect rect = bm.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                dhb dhbVar = oe8Var.b0;
                                if (dhbVar.x == 1.0f && !oe8Var.s0) {
                                    if (top > dhbVar.getTranslationY() + (oe8Var.r0.getTop() - oe8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = bm.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.D0 || (k40Var = this.n2) == null || (gyVar = (gy) k40Var.e) == null || !s0(gyVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            ie8 ie8Var = this.K0;
                            if (childAt == ie8Var && ie8Var.b == null && (f < bm.M(60.0f) || f > viewGroup.getMeasuredWidth() - bm.M(60.0f))) {
                                Matrix matrix = ie8Var.e;
                                float[] fArr = ie8Var.f;
                                for (int i2 = 0; i2 < ie8Var.getChildCount(); i2++) {
                                    View childAt2 = ie8Var.getChildAt(i2);
                                    if (childAt2 != ie8Var.d && (childAt2 instanceof ckb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                sd8 sd8Var = this.m0;
                                if (childAt == sd8Var) {
                                    syb sybVar = sd8Var.f;
                                    cv cvVar = sd8Var.c;
                                    syb sybVar2 = sd8Var.f;
                                    sybVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - sd8Var.getX()) - sybVar2.getX()), (int) ((f2 - sd8Var.getY()) - sybVar2.getY()))) {
                                        if (sd8Var.g0) {
                                            continue;
                                        } else if (!this.W1) {
                                            if (f2 <= sd8Var.r() + sd8Var.getY() && cvVar.G(f, (f2 - sd8Var.getY()) - cvVar.getY()) == null) {
                                            }
                                        }
                                    }
                                } else {
                                    if (this.W1) {
                                        if (childAt == this.C1 && f2 > rect2.top) {
                                        }
                                    }
                                    if (!z) {
                                        if (rect2.contains((int) f, (int) f2)) {
                                            if (!childAt.isClickable()) {
                                            }
                                            if (childAt.isEnabled()) {
                                            }
                                            xd8 xd8Var = this.C1;
                                            if (xd8Var != null && childAt == xd8Var.getRecordCircle()) {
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
        this.d2 = i;
        this.t1 = lj7.s1(i).g0;
        this.L0.b = i;
        jd9 jd9Var = this.G1;
        if (jd9Var != null) {
            jd9Var.setCurrentAccount(i);
            this.G1.m(null, null, true);
        }
        jd9 jd9Var2 = this.S2;
        if (jd9Var2 != null) {
            jd9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(af8 af8Var) {
        this.r1 = af8Var;
    }

    public void setIsVisible(boolean z) {
        if (this.G2 != z) {
            this.G2 = z;
            if (z) {
                this.F0.i1 = 1.0f;
                b0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.l1) {
            this.m2 = z;
            invalidate();
        }
    }

    public void setOffset(float f) {
        boolean z = f == 0.0f;
        if (this.C0 != z) {
            this.C0 = z;
            this.D0.invalidate();
            if (this.l1 && this.k0.a && Build.VERSION.SDK_INT < 33) {
                gd7 gd7Var = this.w3;
                if (z) {
                    bm.r(gd7Var);
                    bm.g3(gd7Var, 250L);
                } else {
                    bm.r(gd7Var);
                    nmb nmbVar = ((emb) this.r1).d;
                    nmbVar.l1 = true;
                    nmbVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.s1 != z) {
            this.s1 = z;
            hm hmVar = this.F0;
            if (z) {
                hmVar.x0();
                hmVar.u0 = false;
            } else {
                hmVar.w0(false);
                hmVar.u0 = true;
            }
            this.y0 = 0L;
            this.D0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        ke8 ke8Var = this.D0;
        float x2 = view.getX() + ke8Var.getX() + x;
        float y = view.getY() + ke8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        ufb ufbVar;
        nmb nmbVar = this.k0;
        return (nmbVar == null || (ufbVar = nmbVar.O0) == null || ufbVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        TLRPC.User X1;
        return u0() && (X1 = lj7.s1(this.d2).X1(Long.valueOf(this.k0.O0.d))) != null && X1.bot && X1.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.E3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-bm.M(8.0f)) * this.E3;
        bf8 bf8Var = this.P0;
        bf8Var.setTranslationY(f);
        bf8Var.setAlpha(1.0f - this.E3);
        float f2 = (-bm.M(8.0f)) * this.E3;
        ImageView imageView = this.U;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.E3);
        float f3 = (-bm.M(8.0f)) * this.E3;
        ImageView imageView2 = this.V;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.E3);
        float f4 = (-bm.M(8.0f)) * this.E3;
        b6 b6Var = this.W;
        b6Var.setTranslationY(f4);
        b6Var.setAlpha((1.0f - this.E3) * this.F2);
        fe8 fe8Var = this.x1;
        if (fe8Var != null) {
            fe8Var.setTranslationY(bm.M(8.0f) * this.E3);
            this.x1.setAlpha(1.0f - this.E3);
        }
        zjb zjbVar = this.d0;
        if (zjbVar != null) {
            zjbVar.setTranslationY((-bm.M(8.0f)) * this.E3);
            zjbVar.setAlpha(1.0f - this.E3);
        }
        this.l0.setAlpha(1.0f - this.E3);
        af8 af8Var = this.r1;
        float f5 = af8Var == null ? 0.0f : ((emb) af8Var).d.W;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        fe8 fe8Var2 = this.e0;
        if (fe8Var2 != null) {
            fe8Var2.setAlpha((1.0f - this.E3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.o0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.E3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        fe8 fe8Var3 = this.q0;
        if (fe8Var3 != null) {
            fe8Var3.setAlpha((1.0f - this.E3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        xd8 xd8Var = this.C1;
        if (xd8Var != null) {
            xd8Var.setAlpha(1.0f - this.E3);
            invalidate();
        }
        this.D0.invalidate();
    }

    public final void y0(xd9 xd9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        df8 df8Var = this.p1;
        TL_stories.StoryItem storyItem = df8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && xd9Var == null) {
            V();
            this.t1.i0(this.c1, df8Var.a, null);
        } else if (xd9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) py6.d0(this.d2).r.get("❤");
            if (tL_availableReaction != null) {
                this.Q2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = td9.a();
                st5 b = st5.b(document);
                ImageReceiver imageReceiver = this.M2;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                this.R2 = true;
                this.t1.i0(this.c1, df8Var.a, xd9.c(tL_availableReaction));
            }
        } else {
            V();
            this.t1.i0(this.c1, df8Var.a, xd9Var);
        }
        TL_stories.StoryItem storyItem2 = df8Var.a;
        fe8 fe8Var = this.e0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.f0.setReaction(null);
            fe8Var.setContentDescription(hi6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.f0.setReaction(xd9.d(reaction));
            fe8Var.setContentDescription(hi6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.e1 && z2) {
            TL_stories.StoryItem storyItem3 = df8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = df8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = df8Var.a;
        ae9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        pg6 pg6Var;
        if (this.o3 == null) {
            nmb nmbVar = this.k0;
            if (nmbVar != null && (pg6Var = nmbVar.B0) != null) {
                if (pg6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = lj7.s1(this.d2).L1(this.c1, true);
            this.o3 = L1;
            xd8 xd8Var = this.C1;
            if (xd8Var == null || L1 == null) {
                return;
            }
            xd8Var.F2(true);
        }
    }
}
