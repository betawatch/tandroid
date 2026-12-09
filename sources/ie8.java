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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public abstract class ie8 extends hva implements zu7 {
    public static final /* synthetic */ int E3 = 0;
    public boolean A0;
    public tp7 A1;
    public FrameLayout A2;
    private final Path A3;
    public boolean B0;
    public bd8 B1;
    public ac B2;
    public boolean B3;
    public final od8 C0;
    public f12 C1;
    public boolean C2;
    public ValueAnimator C3;
    public final FrameLayout D0;
    public yl5 D1;
    public dd8 D2;
    public float D3;
    public final hm E0;
    public ValueAnimator E1;
    public float E2;
    public final ImageReceiver F0;
    public nc9 F1;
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
    public final md8 J0;
    public qgb J1;
    public boolean J2;
    public final hy3 K0;
    public ViewPropertyAnimator K1;
    public boolean K2;
    public eba L0;
    public final qm0 L1;
    public final ImageReceiver L2;
    public float M0;
    public final qm0 M1;
    public sm M2;
    public final zc0 N0;
    public final Paint N1;
    public final ImageReceiver N2;
    public final fe8 O0;
    public int O1;
    public qm O2;
    public final rgb P0;
    public ValueAnimator P1;
    public boolean P2;
    public duf Q0;
    public float Q1;
    public boolean Q2;
    public int R0;
    public float R1;
    public nc9 R2;
    public c8 S0;
    public float S1;
    public boolean S2;
    public final ImageView T;
    public de8 T0;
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
    public final la9 W;
    public final ArrayList W0;
    public boolean W1;
    public int W2;
    public final ge8 X0;
    public boolean X1;
    public int X2;
    public final zu9 Y0;
    public int Y1;
    public int Y2;
    public ArrayList Z0;
    public final int Z1;
    public pc8 Z2;
    public final ImageView a0;
    public int a1;
    public TextView a2;
    public float a3;
    public final g83 b0;
    public long b1;
    public w02 b2;
    public boolean b3;
    public final lib c0;
    public boolean c1;
    public int c2;
    public j37 c3;
    public final jd8 d0;
    public boolean d1;
    public int d2;
    public c8 d3;
    public veb e0;
    public boolean e1;
    public boolean e2;
    public c8 e3;
    public yl5 f0;
    public boolean f1;
    public k91 f2;
    public final sm0 f3;
    public yl5 g0;
    public boolean g1;
    public boolean g2;
    public final v45 g3;
    public yl5 h0;
    public long h1;
    public float h2;
    public final jm0 h3;
    public int i0;
    public final float i1;
    public o51 i2;
    public TL_stories.TL_premium_boostsStatus i3;
    public final zkb j0;
    public int j1;
    public r j2;
    public hi1 j3;
    public final sd8 k0;
    public boolean k1;
    public int k2;
    public long k3;
    public final wc8 l0;
    public int l1;
    public boolean l2;
    public long l3;
    public final View m0;
    public int m1;
    public final k40 m2;
    public boolean m3;
    public final ImageView n0;
    public int n1;
    public final po n2;
    public TLRPC.TL_channels_sendAsPeers n3;
    public final LinearLayout o0;
    public final he8 o1;
    public final gn o2;
    public final pc8 o3;
    public final jd8 p0;
    public final dq p1;
    public final gn p2;
    public int p3;
    public ho q0;
    public ee8 q1;
    public float q2;
    public final pc8 q3;
    public ho r0;
    public boolean r1;
    public long r2;
    public final ArrayList r3;
    public gn s0;
    public reb s1;
    public boolean s2;
    public final ArrayList s3;
    public gn t0;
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
    public final va7 v3;
    public long w0;
    public jd8 w1;
    public zl5 w2;
    public final gn w3;
    public long x0;
    public cp2 x1;
    public final em8 x2;
    public final gn x3;
    public boolean y0;
    public t28 y1;
    public boolean y2;
    public final gn y3;
    public boolean z0;
    public u28 z1;
    public hd8 z2;
    public float z3;

    /* JADX WARN: Multi-variable type inference failed */
    public ie8(Context context, final zkb zkbVar, ge8 ge8Var, g83 g83Var) {
        super(context, null);
        this.B0 = true;
        this.H0 = new ArrayList();
        this.R0 = -5;
        this.i1 = 1.0f;
        he8 he8Var = new he8(this);
        this.o1 = he8Var;
        this.Q1 = -1.0f;
        this.R1 = -1.0f;
        this.S1 = -1.0f;
        this.Z1 = ConnectionsManager.generateClassGuid();
        this.o2 = new gn(this);
        this.p2 = new gn(this);
        em8 em8Var = new em8();
        this.x2 = em8Var;
        this.E2 = 1.0f;
        this.o3 = new pc8(this, (byte) 0);
        this.q3 = new pc8(this, (byte) 1);
        this.r3 = new ArrayList();
        this.s3 = new ArrayList();
        this.v3 = new va7(this, (byte) 8);
        this.w3 = new gn(this);
        this.x3 = new gn(this);
        this.y3 = new gn(this);
        this.A3 = new Path();
        em8Var.E = new wr3((Object) this, (byte) 26);
        k40 k40Var = new k40();
        k40Var.g = new ArrayList();
        this.m2 = k40Var;
        this.n2 = new po((int[]) null);
        this.V0 = new ArrayList();
        this.W0 = new ArrayList();
        hm hmVar = new hm(this, (byte) 5);
        this.E0 = hmVar;
        hmVar.B0 = false;
        hmVar.A1 = true;
        hmVar.y = true;
        hmVar.T(0);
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
        hmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.N0 = new zc0((iwb) null);
        this.j0 = zkbVar;
        this.X0 = ge8Var;
        this.p1 = ge8Var.g;
        this.s1 = xi7.s1(njc.t0).O1();
        ge8Var.l.setColor(-16777216);
        this.N1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.b0 = g83Var;
        setClipChildren(false);
        md8 md8Var = new md8(this, context, this.C0, g83Var, zkbVar);
        this.J0 = md8Var;
        jm0 jm0Var = new jm0(g83Var, nwb.Je, 0.8f);
        this.h3 = jm0Var;
        s45 s45Var = new s45();
        s45Var.a(vo2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !bna.e()) {
            this.g3 = null;
        } else {
            v45 v45Var = new v45(s45Var);
            this.g3 = v45Var;
            v45Var.k(bm.M(8.0f));
            s45Var = v45Var;
        }
        prc prcVar = new prc(this);
        sm0 sm0Var = new sm0(s45Var, s45Var, s45Var);
        sm0Var.h = prcVar;
        sm0Var.i = this;
        this.f3 = sm0Var;
        this.L1 = sm0Var.c(this, jm0Var, false);
        qm0 c = sm0Var.c(this, jm0Var, false);
        this.M1 = c;
        c.v(bm.M(32.0f));
        od8 od8Var = new od8(this, context, ge8Var, zkbVar);
        this.C0 = od8Var;
        od8Var.setClipChildren(false);
        this.K0 = new hy3(this.c2, od8Var);
        od8Var.addView(md8Var, k1f.c(-1.0f, -1));
        sd8 sd8Var = new sd8(this, getContext(), zkbVar.E, zkbVar, g83Var);
        this.k0 = sd8Var;
        sd8Var.b0.setOnClickListener(new qc8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.n0 = imageView;
        imageView.setImageDrawable(ge8Var.m);
        int M = bm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new qc8(this, (byte) 2));
        imageView.setContentDescription(kh6.M0(2131745123, null));
        w7f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(ge8Var.n);
        imageView2.setPadding(M, M, M, M);
        jd8 jd8Var = new jd8(this, getContext(), (byte) 1);
        this.p0 = jd8Var;
        ho hoVar = this.r0;
        if (hoVar != null) {
            hoVar.setCallback(jd8Var);
        }
        jd8Var.setWillNotDraw(false);
        jd8Var.setOnClickListener(new qc8(this, (byte) 3));
        jd8 jd8Var2 = new jd8(this, getContext(), (byte) 2);
        this.d0 = jd8Var2;
        ho hoVar2 = this.q0;
        if (hoVar2 != null) {
            hoVar2.setCallback(jd8Var2);
        }
        jd8Var2.setWillNotDraw(false);
        jd8Var2.setOnClickListener(new qc8(this, (byte) 4));
        jd8Var2.setOnLongClickListener(new v0(this, zkbVar, (byte) 6));
        veb vebVar = new veb(context, ge8Var);
        this.e0 = vebVar;
        vebVar.setPadding(M, M, M, M);
        jd8Var2.addView(this.e0, k1f.e(40, 40, 3));
        jd8Var.addView(imageView2, k1f.e(40, 40, 3));
        w7f.b(jd8Var2, 0.3f, 5.0f);
        w7f.b(jd8Var, 0.3f, 5.0f);
        final byte b = 1;
        hmVar.A1 = true;
        hmVar.p0(od8Var);
        zu9 zu9Var = new zu9(10);
        this.Y0 = zu9Var;
        od8Var.setOutlineProvider(zu9Var);
        od8Var.setClipToOutline(true);
        addView(od8Var);
        fe8 fe8Var = new fe8(context, he8Var);
        this.O0 = fe8Var;
        fe8Var.setOnClickListener(new View.OnClickListener(this) { // from class: rc8
            public final /* synthetic */ ie8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                zkb zkbVar2 = zkbVar;
                ie8 ie8Var = this.b;
                switch (b2) {
                    case 0:
                        if (!ie8Var.o1.h()) {
                            ie8Var.R0(true);
                            break;
                        } else {
                            zkbVar2.T();
                            if (!zkb.D1) {
                                xi7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            ie8Var.V.setContentDescription(kh6.M0(!zkb.D1 ? 2131748049 : 2131743437, null));
                            break;
                        }
                    default:
                        long j = njc.h(ie8Var.c2).n;
                        long j2 = ie8Var.b1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                zkbVar2.L(kw1.ga(j2));
                                break;
                            } else {
                                zkbVar2.L(ProfileActivity.a3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = j07.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", ie8Var.b1);
                            zkbVar2.L(new as6(j3, null));
                            break;
                        }
                }
            }
        });
        od8Var.addView(fe8Var, k1f.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, k1f.r(40, 40, 5));
        linearLayout.addView(jd8Var, k1f.r(40, 40, 5));
        linearLayout.addView(jd8Var2, k1f.r(40, 40, 5));
        addView(linearLayout, k1f.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.T = imageView3;
        imageView3.setImageDrawable(ge8Var.q);
        imageView3.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView3.setBackground(nwb.f0(-1, 1, -1));
        imageView3.setContentDescription(kh6.M0(2131754834, null));
        od8Var.addView(imageView3, k1f.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.U = imageView4;
        imageView4.setImageDrawable(ge8Var.r);
        imageView4.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView4.setBackground(nwb.f0(-1, 1, -1));
        imageView4.setContentDescription(kh6.M0(2131754803, null));
        od8Var.addView(imageView4, k1f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new sc7(zkbVar, (byte) 11));
        imageView3.setOnClickListener(new hi(this, g83Var, zkbVar, context, ge8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.V = b6Var;
        od8Var.addView(b6Var, k1f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        la9 la9Var = new la9(context);
        this.W = la9Var;
        la9Var.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        b6Var.addView(la9Var);
        ImageView imageView5 = new ImageView(context);
        this.a0 = imageView5;
        imageView5.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        imageView5.setImageDrawable(ge8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        lib libVar = new lib(context);
        this.c0 = libVar;
        libVar.setOnClickListener(new qc8(this, (byte) 0));
        od8Var.addView(libVar, k1f.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b2 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: rc8
            public final /* synthetic */ ie8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                zkb zkbVar2 = zkbVar;
                ie8 ie8Var = this.b;
                switch (b22) {
                    case 0:
                        if (!ie8Var.o1.h()) {
                            ie8Var.R0(true);
                            break;
                        } else {
                            zkbVar2.T();
                            if (!zkb.D1) {
                                xi7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            ie8Var.V.setContentDescription(kh6.M0(!zkb.D1 ? 2131748049 : 2131743437, null));
                            break;
                        }
                    default:
                        long j = njc.h(ie8Var.c2).n;
                        long j2 = ie8Var.b1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                zkbVar2.L(kw1.ga(j2));
                                break;
                            } else {
                                zkbVar2.L(ProfileActivity.a3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = j07.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", ie8Var.b1);
                            zkbVar2.L(new as6(j3, null));
                            break;
                        }
                }
            }
        });
        this.P0 = new rgb(this, ge8Var);
        od8Var.addView(sd8Var, k1f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.m0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        wc8 wc8Var = new wc8(this, context, zkbVar, zkbVar.w, view, frameLayout, zkbVar);
        this.l0 = wc8Var;
        od8Var.addView(view, k1f.e(-1, dv7.d3, 87));
        od8Var.addView(wc8Var, k1f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        od8Var.addView(frameLayout, k1f.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = bm.M(20.0f);
        int o = vo2.o(-1, 100);
        b6Var.setBackground(nwb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = bm.M(20.0f);
        int o2 = vo2.o(-1, 100);
        imageView3.setBackground(nwb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = bm.M(20.0f);
        int o3 = vo2.o(-1, 100);
        imageView4.setBackground(nwb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = bm.M(20.0f);
        int o4 = vo2.o(-1, 100);
        imageView.setBackground(nwb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = bm.M(20.0f);
        int o5 = vo2.o(-1, 100);
        jd8Var2.setBackground(nwb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = bm.M(20.0f);
        int o6 = vo2.o(-1, 100);
        jd8Var.setBackground(nwb.i0(M7, M7, M7, M7, 0, o6, o6));
        yub yubVar = sd8Var.W;
        View m = yubVar.m(context);
        bm.E2(m);
        addView(m);
        yubVar.D = new ft1(this, (byte) 2);
        yubVar.Q(this);
    }

    public static void K0(qeb qebVar, ImageReceiver imageReceiver, String str) {
        if (qebVar.s) {
            imageReceiver.Y(null, null, ws5.g(qebVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(ws5.g(qebVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.c2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.o2.c;
        eca ecaVar = this.j0.x;
        return (1.0f - (ecaVar == null ? 0.0f : ecaVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        zkb zkbVar;
        if (!this.o1.f || (zkbVar = this.j0) == null || zkbVar.B0 == null || p0(true)) {
            return 0L;
        }
        return zkbVar.B0.m();
    }

    public final boolean A0() {
        bd8 bd8Var = this.B1;
        if (bd8Var == null) {
            return false;
        }
        boolean z = bd8Var.o3;
        if (z) {
            bd8Var.g2();
        }
        bm.g3(new pc8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        vc8 vc8Var;
        vy0 vy0Var;
        int i;
        xi7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.B1.getTextWithEntities();
        long e = njc.h(this.c2).e();
        TLRPC.Peer l = this.j0.B0.l();
        if (l != null) {
            e = gi3.n(l);
        }
        Context context = getContext();
        int i2 = this.c2;
        String r = gi3.r(i2, this.b1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.k3;
        vc8 vc8Var2 = new vc8(this, (byte) 0);
        g83 g83Var = new g83();
        vy0 vy0Var2 = new vy0(1, (iwb) g83Var, context, false);
        vy0Var2.G();
        vy0Var2.u0 = false;
        LinearLayout j3 = op9.j(context, 1);
        vy0Var2.N = j3;
        int[] iArr = xi7.s1(i2).W3;
        CharSequence j0 = pa7.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j2;
            vc8Var = vc8Var2;
            vy0Var = vy0Var2;
            i = ((bn[]) spannable.getSpans(0, j0.length(), bn.class)).length + ((ay3[]) spannable.getSpans(0, j0.length(), ay3.class)).length;
        } else {
            j = j2;
            vc8Var = vc8Var2;
            vy0Var = vy0Var2;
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
        View l61Var = new l61(null, context, true);
        if6 if6Var = new if6();
        if6Var.c = e;
        if6Var.f = textWithEntities;
        if6Var.g = jArr[0];
        df6 df6Var = new df6(i2, context, true);
        LinearLayout j4 = op9.j(context, 0);
        kd kdVar = new kd(context, kh6.M0(2131748549, null), g83Var);
        j4.addView(kdVar, k1f.q(-1, -1, 1.0f, dv7.w1, 0, 0, 5, 0));
        kd kdVar2 = new kd(context, kh6.M0(2131748550, null), g83Var);
        j4.addView(kdVar2, k1f.q(-1, -1, 1.0f, dv7.w1, 5, 0, 5, 0));
        kd kdVar3 = new kd(context, kh6.M0(2131748551, null), g83Var);
        j4.addView(kdVar3, k1f.q(-1, -1, 1.0f, dv7.w1, 5, 0, 0, 0));
        ql5 ql5Var = new ql5(context, g83Var, r6);
        vc8 vc8Var3 = vc8Var;
        glc[] glcVarArr = {new pl5(jArr, l61Var, new wo2[1], if6Var, df6Var, i2, kdVar, kdVar2, kdVar3, ql5Var, new boolean[]{true}, (byte) 0)};
        df6Var.set(if6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = xi7.s1(i2).n4.W2.f();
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
        if (arrayList.isEmpty() || ((Integer) k10.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        ql5Var.f0 = iArr5;
        ql5Var.setValue((int) jArr[0]);
        j3.addView(ql5Var, k1f.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        glcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j3.addView(j4, k1f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = nwb.j5;
        TextView b = n9f.b(context, 20.0f, i10, true, g83Var);
        op9.q(b, 17, null, 2131748546);
        j3.addView(b, k1f.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = n9f.b(context, 14.0f, i10, false, g83Var);
        b2.setGravity(17);
        op9.r(null, null, 2131748547, new Object[]{r}, b2);
        j3.addView(b2, k1f.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j3.addView(df6Var, k1f.t(-2, -2, 17, 42, 22, 42, 20));
        j3.addView(l61Var, k1f.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        vy0Var.show();
        l61Var.setOnClickListener(new n15(vc8Var3, jArr, vy0Var, (byte) 4));
    }

    public final void C0() {
        he8 he8Var = this.o1;
        if (he8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = he8Var.a.id;
        tL_stories_exportStoryLink.peer = xi7.s1(this.c2).j1(this.b1);
        ConnectionsManager.getInstance(this.c2).sendRequest(tL_stories_exportStoryLink, new id8());
    }

    public final void D0() {
        if (this.B1 == null) {
            return;
        }
        d0();
        this.i2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.i2.X0(-1, true);
        o51 o51Var = this.i2;
        o51Var.a1 = this.b1;
        o51Var.v0();
        this.i2.j0().setText(this.B1.getFieldText());
        ((qkb) this.q1).h(this.i2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.b1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = xi7.s1(this.c2).S0(this.b1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.j0.L(new kw1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((jy9) r5).U == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((cy9) r5).b0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        sf6 sf6Var;
        nm8 nm8Var;
        nm8 nm8Var2;
        if (!this.k1) {
            this.m2.e = null;
            return;
        }
        he8 he8Var = this.o1;
        if (!he8Var.f) {
            if (!he8Var.e) {
                mf4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((qkb) this.q1).c(null, null, 0L, this.m2);
                k40 k40Var = this.m2;
                k40Var.e = null;
                k40Var.a = false;
                return;
            }
            if (he8Var.c() == null || !new File(this.o1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.o1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.b1;
                    try {
                        document2 = reb.B(this.c2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.o1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = hf4.H(this.c2).G(this.o1.a);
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
                            sb.append(URLEncoder.encode(hf4.C(document2), "UTF-8"));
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
                            Uri parse = Uri.parse("tg://" + hf4.s(null, document2) + sb.toString());
                            mf4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.r2 = (long) (pa7.H0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((qkb) this.q1).c(document, uri, j, this.m2);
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
                mf4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.r2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                mf4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((qkb) this.q1).c(document, uri, j, this.m2);
            this.C0.invalidate();
            return;
        }
        ee8 ee8Var = this.q1;
        TL_stories.StoryItem storyItem3 = he8Var.a;
        long j2 = this.b1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        k40 k40Var2 = this.m2;
        qkb qkbVar = (qkb) ee8Var;
        qkbVar.i(true, true);
        sf6 sf6Var2 = qkbVar.d.B0;
        if (sf6Var2 == null || sf6Var2.b != j2 || !sf6Var2.i(inputGroupCall)) {
            tf6 tf6Var = qkbVar.d.E0;
            if (tf6Var != null) {
                tf6Var.e(j2, null);
                tf6 tf6Var2 = qkbVar.d.E0;
                tf6Var2.getClass();
                pvb pvbVar = tf6Var2.c;
                if (pvbVar != null) {
                    pvbVar.a();
                }
                zf6 zf6Var = tf6Var2.e;
                if (zf6Var != null) {
                    if (zf6Var.d != 0 || zf6Var.e != 0) {
                        zf6Var.e = 0;
                        zf6Var.d = 0;
                        zf6Var.requestLayout();
                    }
                    k91 k91Var = tf6Var2.f;
                    k91Var.c = null;
                    k91Var.invalidate();
                }
                tf6Var2.y = false;
                tf6Var2.f(false, false);
            }
            wf6 wf6Var = wf6.E;
            if (wf6Var == null || wf6Var.b == null || (nm8Var2 = wf6Var.a) == null || !nm8Var2.g() || !wf6Var.b.i(inputGroupCall)) {
                sf6Var = null;
            } else {
                sf6Var = wf6Var.b;
                if (wf6Var.a != null) {
                    lm8 lm8Var = wf6Var.e;
                    wf6Var.e = null;
                    vf6 vf6Var = wf6Var.d;
                    if (vf6Var != null) {
                        vf6Var.a = null;
                    }
                    yf6 yf6Var = wf6Var.f;
                    wf6Var.f = null;
                    wf6Var.a.a(new u75(lm8Var, yf6Var, (byte) 9));
                }
            }
            zkb zkbVar = qkbVar.d;
            sf6 sf6Var3 = zkbVar.B0;
            if (sf6Var3 != null && sf6Var3 != sf6Var) {
                if (sf6Var3.n || wf6.a(sf6Var3)) {
                    if (sf6Var == null) {
                        zkb zkbVar2 = qkbVar.d;
                        tf6 tf6Var3 = zkbVar2.E0;
                        sf6 sf6Var4 = zkbVar2.B0;
                        if (sf6Var4 instanceof jy9) {
                            zf6 zf6Var2 = tf6Var3.e;
                            if (zf6Var2 != null) {
                            }
                        } else if (sf6Var4 instanceof cy9) {
                            pvb pvbVar2 = tf6Var3.c;
                            if (pvbVar2 == null) {
                                pvbVar2 = null;
                            }
                            if (pvbVar2 != null) {
                            }
                        } else {
                            tf6Var3.getClass();
                        }
                    }
                    qkbVar.d.B0.d();
                } else {
                    qkbVar.d.B0.h();
                }
                zkbVar = qkbVar.d;
                zkbVar.B0 = null;
            }
            if (sf6Var != null) {
                zkbVar.B0 = sf6Var;
            }
            wf6 wf6Var2 = wf6.E;
            if (wf6Var2 != null && (nm8Var = wf6Var2.a) != null && nm8Var.g()) {
                wf6Var2.a.b();
            }
            zkb zkbVar3 = qkbVar.d;
            ykb ykbVar = zkbVar3.A0;
            if (ykbVar != null) {
                ykbVar.release(null);
                zkbVar3 = qkbVar.d;
                zkbVar3.A0 = null;
            }
            k40 k40Var3 = zkbVar3.G0;
            if (k40Var3 != null) {
                k40Var3.c = null;
                k40Var3.b = null;
                k40Var3.a = false;
                k40Var3.e = null;
                k40Var3.f = null;
                k40Var3.d = null;
                k40Var3.m();
                zkbVar3 = qkbVar.d;
                zkbVar3.G0 = null;
            }
            if (zkbVar3.B0 == null) {
                sf6 sf6Var5 = sf6.N;
                if (sf6Var5 == null || !sf6Var5.i(inputGroupCall)) {
                    zkb zkbVar4 = qkbVar.d;
                    zkbVar4.B0 = sf6.g(qkbVar.c, zkbVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    qkbVar.d.B0 = sf6.N;
                }
            }
            zkb zkbVar5 = qkbVar.d;
            zkbVar5.E0.a(zkbVar5.B0);
            zkb zkbVar6 = qkbVar.d;
            sf6 sf6Var6 = zkbVar6.B0;
            wf6 wf6Var3 = wf6.E;
            if (wf6Var3 == null) {
                wf6Var3 = new wf6();
                wf6.E = wf6Var3;
            }
            nm8 nm8Var3 = wf6Var3.a;
            if (nm8Var3 != null && nm8Var3.f()) {
                nm8 nm8Var4 = wf6Var3.a;
                if (nm8Var4.c != 0) {
                    if (wf6Var3.b != sf6Var6) {
                        nm8Var4.b();
                    }
                    zkb zkbVar7 = qkbVar.d;
                    zkbVar7.G0 = k40Var2;
                    k40Var2.a = false;
                    k40Var2.e = zkbVar7.z0;
                    k40Var2.f = zkbVar7.E0.getVideoTextureView();
                    zkb zkbVar8 = qkbVar.d;
                    k40 k40Var4 = zkbVar8.G0;
                    tf6 tf6Var4 = zkbVar8.E0;
                    tf6Var4.getClass();
                    k40Var4.d = null;
                    k40Var4.b = zkbVar8.B0;
                    tf6Var4.e(j2, k40Var4);
                    qkbVar.d.G0.m();
                }
            }
            wf6Var3.c = zkbVar6;
            wf6Var3.c(sf6Var6);
            nm8 nm8Var5 = wf6Var3.a;
            if (nm8Var5 == null || !nm8Var5.f()) {
                wf6Var3.a = pe3.b().h(wf6Var3);
            }
            uf6 uf6Var = wf6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.H1;
            LaunchActivity launchActivity2 = wf6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.a1.remove(uf6Var);
                }
                wf6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.a1.add(uf6Var);
                }
            }
            wf6Var3.a.e();
            zkb zkbVar72 = qkbVar.d;
            zkbVar72.G0 = k40Var2;
            k40Var2.a = false;
            k40Var2.e = zkbVar72.z0;
            k40Var2.f = zkbVar72.E0.getVideoTextureView();
            zkb zkbVar82 = qkbVar.d;
            k40 k40Var42 = zkbVar82.G0;
            tf6 tf6Var42 = zkbVar82.E0;
            tf6Var42.getClass();
            k40Var42.d = null;
            k40Var42.b = zkbVar82.B0;
            tf6Var42.e(j2, k40Var42);
            qkbVar.d.G0.m();
        }
        this.C0.invalidate();
    }

    public final void G0() {
        he8 he8Var = this.o1;
        TL_stories.StoryItem storyItem = he8Var.a;
        if ((storyItem == null && he8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = he8Var.f();
        boolean z = he8Var.e;
        if (f == null || !f.exists()) {
            P0();
            return;
        }
        MediaController.g0(f.toString(), getContext(), z ? 1 : 0, null, null, new va((byte) 4, this, z));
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
                mf4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String U0 = bm.U0(parse);
                if (o21.b) {
                    if (U0 == null) {
                        String uri3 = parse.toString();
                        String q = MediaController.q(-1L, parse, "file");
                        if (q == null) {
                            O0();
                            return;
                        }
                        str2 = uri3;
                        U0 = q;
                        z = false;
                        if (z) {
                            qfa.S(getAccountInstance(), null, null, parse, null, null, this.b1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            qfa.S(getAccountInstance(), U0, str2, null, null, null, this.b1, null, null, storyItem, null, true, null, null);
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
        if (this.k1 != z) {
            this.k1 = z;
            la9 la9Var = this.W;
            if (z) {
                if (this.j0.a && Build.VERSION.SDK_INT < 33) {
                    zkb zkbVar = ((qkb) this.q1).d;
                    zkbVar.l1 = true;
                    zkbVar.U();
                    va7 va7Var = this.v3;
                    bm.r(va7Var);
                    bm.g3(va7Var, 100L);
                }
                F0(j);
                X0();
                la9Var.setAnimation(this.X0.u);
                this.k1 = true;
                this.O0.a.getImageReceiver().v0(true, true);
                he8 he8Var = this.o1;
                if (he8Var.a != null) {
                    mf4.b("StoryViewer displayed story dialogId=" + this.b1 + " storyId=" + he8Var.a.id + " " + he8Var.d());
                }
            } else {
                Z();
                la9Var.a();
                this.L0 = null;
                this.l2 = false;
                this.o2.e(true, 0.0f);
                this.C0.invalidate();
                invalidate();
                a0();
                zkb zkbVar2 = ((qkb) this.q1).d;
                zkbVar2.I0 = false;
                zkbVar2.U();
            }
            this.E0.T(this.k1 ? 3 : 2);
            this.F0.T(this.k1 ? 2 : 0);
            this.G0.T(this.k1 ? 2 : 0);
            if (this.c1 || this.d1) {
                reb rebVar = this.s1;
                long j2 = this.b1;
                boolean z2 = this.k1;
                wn6 wn6Var = rebVar.m;
                yrc yrcVar = (yrc) wn6Var.f(j2);
                if (yrcVar == null) {
                    yrcVar = new yrc(rebVar.a, j2, rebVar);
                    wn6Var.k(j2, yrcVar);
                }
                yrcVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.b1 != j) {
            he8 he8Var = this.o1;
            he8Var.b = null;
            he8Var.a = null;
        }
        this.b1 = j;
        this.Z0 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.j0.Q0;
        reb rebVar = this.s1;
        boolean z = true;
        if (peerStories != null) {
            rebVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = rebVar.x(j);
        if (x == null) {
            x = rebVar.y(j);
        } else {
            z = false;
        }
        rebVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.l3 && this.m3 == z2) {
            return;
        }
        this.l3 = j;
        this.m3 = z2;
        fe8 fe8Var = this.O0;
        if (j < 0) {
            TLRPC.Chat M0 = xi7.s1(this.c2).M0(Long.valueOf(-j));
            ng0 ng0Var = fe8Var.b;
            ng0 ng0Var2 = fe8Var.b;
            ng0Var.l(bm.D2(M0 == null ? "" : M0.title), false);
            if (M0 == null || !M0.verified) {
                ng0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(dv7.d4);
            zo2 zo2Var = new zo2(mutate, null);
            zo2Var.x = true;
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            zo2Var.h = M;
            zo2Var.n = M2;
            ng0Var2.i(zo2Var);
            return;
        }
        if (this.c1 && !z2) {
            fe8Var.b.l(kh6.M0(2131745305, null), false);
            fe8Var.b.i(null);
            return;
        }
        TLRPC.User X1 = xi7.s1(this.c2).X1(Long.valueOf(j));
        if (X1 == null || !X1.verified) {
            fe8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(dv7.d4);
            zo2 zo2Var2 = new zo2(mutate2, null);
            zo2Var2.x = true;
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            zo2Var2.h = M3;
            zo2Var2.n = M4;
            fe8Var.b.i(zo2Var2);
        }
        if (X1 != null) {
            fe8Var.b.l(dy3.m(bm.D2(sx2.p(X1)), fe8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            fe8Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, eba ebaVar) {
        this.M0 = f;
        this.a3 = 1.0f / f2;
        if (this.L0 != ebaVar) {
            this.L0 = ebaVar;
            if (ebaVar != null) {
                ImageReceiver imageReceiver = ebaVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    hm hmVar = this.E0;
                    hmVar.d0 = null;
                    hmVar.a1.setShader(null);
                    hmVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        he8 he8Var = this.o1;
        if (he8Var.a != null) {
            zkb zkbVar = this.j0;
            if (zkbVar.f != null) {
                String b = he8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, kh6.M0(2131744436, null)), 500);
                    return;
                }
                hd8 hd8Var = new hd8(this, zkbVar.f.getContext(), b, b, xi7.s1(this.c2).l5() && (!(this.d1 || bkc.C(this.b1)) || we2.t0(this.d1 ? xi7.s1(this.c2).M0(Long.valueOf(-this.b1)) : null)), new yv0(this.b0, (byte) 5));
                this.z2 = hd8Var;
                hd8Var.Z1 = true;
                TL_stories.StoryItem storyItem = he8Var.a;
                storyItem.dialogId = this.b1;
                hd8Var.w2 = storyItem;
                hd8Var.j2 = new so4((Object) this, (byte) 23);
                ((qkb) this.q1).h(hd8Var);
            }
        }
    }

    public final void O0() {
        od8 od8Var = this.C0;
        g83 g83Var = this.b0;
        new m41(od8Var, g83Var).t(kh6.M0(2131743421, null), g83Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
        String M0 = kh6.M0(R.string.AppName, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        deVar.U = kh6.M0(2131746884, null);
        ((qkb) this.q1).h(deVar);
    }

    public final void Q0(boolean z) {
        if (this.S2 != z) {
            he8 he8Var = this.o1;
            if (he8Var.a != null) {
                this.S2 = z;
                byte b = 0;
                if (z) {
                    this.R2.setVisibility(0);
                }
                this.R2.setStoryItem(he8Var.a);
                zkb zkbVar = ((qkb) this.q1).d;
                zkbVar.p1 = z;
                zkbVar.U();
                if (!z) {
                    if (this.R2.getReactionsWindow() != null) {
                        this.R2.getReactionsWindow().e();
                    }
                    this.R2.animate().alpha(0.0f).setDuration(150L).setListener(new zc8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T2, z ? 1.0f : 0.0f);
                this.R2.setTransitionProgress(this.T2);
                ofFloat.addUpdateListener(new tc8(this, (byte) 1));
                ofFloat.addListener(new yc8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(t63.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.g0 == null) {
            yl5 yl5Var = new yl5(getContext(), 1);
            yl5Var.o(1.0f, -56.0f);
            this.g0 = yl5Var;
            yl5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
            this.C0.addView(this.g0, k1f.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.g0.u(kh6.M0(z ? 2131744194 : 2131744044, null));
        this.g0.w();
    }

    public final void S0() {
        if (this.g1) {
            return;
        }
        byte b = 1;
        if (this.e1) {
            if (this.i3 != null && this.j3 != null) {
                fa6.i1(new zv0(this, (byte) 9), this.i3, this.j3, this.b1, true);
                return;
            }
            zkb zkbVar = this.j0;
            if (zkbVar != null) {
                zkbVar.k1 = true;
                zkbVar.U();
            }
            xi7.s1(this.c2).G0().a(this.b1, new vc8(this, b));
            return;
        }
        bd8 bd8Var = this.B1;
        int i = -this.R0;
        this.R0 = i;
        bm.D3(i, bd8Var, null);
        gy0.E.a();
        String r = this.b1 >= 0 ? bkc.r(xi7.s1(this.c2).X1(Long.valueOf(this.b1))) : "";
        boolean N3 = xi7.s1(this.c2).N3();
        g83 g83Var = this.b0;
        od8 od8Var = this.C0;
        (N3 ? new m41(od8Var, g83Var).Q(R.raw.star_premium_2, 36, bm.V2(kh6.a0(null, null, 2131743346, r))) : new m41(od8Var, g83Var).K(R.raw.star_premium_2, bm.V2(kh6.a0(null, null, 2131743346, r)), kh6.M0(2131743347, null), new pc8(this, (byte) 11))).j();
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
        ie8 currentPeerView;
        r rVar = this.j2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.b1;
        TL_stories.StoryItem storyItem = this.o1.a;
        zkb zkbVar = this.j0;
        zkbVar.getClass();
        if (j != 0 && storyItem != null) {
            zkb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.I2 = true;
        pkb pkbVar = zkbVar.o0;
        if (pkbVar != null && (currentPeerView = pkbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            e41 J = new m41(this.C0, this.b0).J(R.raw.forward, kh6.M0(2131748218, null), kh6.M0(2131743137, null), 5000, false, new pc8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        xi7.s1(this.c2).r0(this.b1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.c2;
        if (j > 0) {
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            chat = X1;
        } else {
            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            chat = M0;
        }
        bm.g3(new du0(this, xi7.s1(this.c2), j, !z, str, chat), 200L);
    }

    public final void V() {
        veb vebVar = this.e0;
        vebVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new pl(vebVar, (byte) 1)).setDuration(150L).start();
        int M = bm.M(8.0f);
        veb vebVar2 = new veb(getContext(), this.X0);
        this.e0 = vebVar2;
        vebVar2.setPadding(M, M, M, M);
        this.e0.setAlpha(0.0f);
        this.e0.setScaleX(0.8f);
        this.e0.setScaleY(0.8f);
        this.e0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.d0.addView(this.e0, k1f.e(40, 40, 3));
        this.Q2 = false;
    }

    public final void V0() {
        if (xi7.s1(this.c2).l5()) {
            File f = this.o1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            hd8 hd8Var = this.z2;
            if (hd8Var != null) {
                hd8Var.dismiss();
            }
            bm.g3(new pc8(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.C3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D3, z ? 1.0f : 0.0f);
        this.C3 = ofFloat;
        ofFloat.addUpdateListener(new tc8(this, (byte) 2));
        this.C3.addListener(new yc8(this, z, (byte) 1));
        this.C3.setDuration(420L);
        this.C3.setInterpolator(t63.h);
        this.C3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, dcc.C0()))) goto L413;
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
        qeb qebVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        wkb wkbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        qeb qebVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        pgb pgbVar;
        pgb pgbVar2;
        zkb zkbVar;
        boolean z7;
        bd8 bd8Var;
        qeb qebVar3;
        e41 e41Var;
        TL_stories.StoryItem storyItem5;
        qeb qebVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        sf6 sf6Var;
        TLRPC.MessageMedia messageMedia2;
        yl5 yl5Var;
        yl5 yl5Var2;
        keb kebVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        he8 he8Var;
        ee8 ee8Var;
        boolean z8;
        LinearLayout linearLayout;
        bd8 bd8Var2;
        byte b3;
        bd8 bd8Var3;
        f12 f12Var;
        cp2 cp2Var;
        tp7 tp7Var;
        he8 he8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        qeb qebVar5;
        qeb qebVar6;
        yl5 yl5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        he8 he8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        sf6 sf6Var2;
        boolean z12;
        zkb zkbVar2;
        sf6 sf6Var3;
        String str;
        sf6 sf6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        qeb qebVar7;
        TLRPC.MessageMedia messageMedia3;
        keb kebVar2;
        if (this.V0.isEmpty() && this.W0.isEmpty()) {
            return;
        }
        this.v2 = true;
        he8 he8Var4 = this.o1;
        TL_stories.StoryItem storyItem12 = he8Var4.a;
        qeb qebVar8 = he8Var4.b;
        String s = hfb.s();
        this.z0 = false;
        this.C2 = false;
        int i7 = this.j1;
        boolean z13 = this.t1;
        boolean z14 = this.u1;
        boolean z15 = this.v1;
        zkb zkbVar3 = this.j0;
        if (zkbVar3 == null || (kebVar2 = zkbVar3.O0) == null || kebVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.V0.size()) ? null : (TL_stories.StoryItem) this.V0.get(i7);
            int size = i7 - this.V0.size();
            qebVar = (size < 0 || size >= this.W0.size()) ? null : (qeb) this.W0.get(size);
        } else {
            qebVar = (i7 < 0 || i7 >= this.W0.size()) ? null : (qeb) this.W0.get(i7);
            int size2 = i7 - this.W0.size();
            storyItem = (size2 < 0 || size2 >= this.V0.size()) ? null : (TL_stories.StoryItem) this.V0.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.o1.c = null;
        if (qebVar != null) {
            this.u1 = false;
            boolean z16 = qebVar.J;
            this.v1 = z16;
            this.t1 = !z16;
            hm hmVar = this.E0;
            hmVar.B0 = false;
            hmVar.t1 = (short) 150;
            Bitmap bitmap = qebVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (qebVar.s || qebVar.I) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                qebVar7 = qebVar;
                this.E0.Y(null, null, ws5.g(qebVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                qebVar7 = qebVar;
                this.E0.Y(null, null, ws5.g(qebVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            he8 he8Var5 = this.o1;
            he8Var5.b = qebVar7;
            he8Var5.j = null;
            he8Var5.i = null;
            he8Var5.a = null;
            he8Var5.d = false;
            he8Var5.e = he8Var5.j();
            TL_stories.StoryItem storyItem14 = he8Var5.a;
            he8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.J0.d(null, hhb.a(qebVar7.c), this.K0);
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
                zkb zkbVar4 = this.j0;
                if (zkbVar4 != null) {
                    zkbVar4.o(true);
                    return;
                }
                return;
            }
            qeb s2 = this.s1.s(this.b1, storyItem13);
            if (s2 != null) {
                this.u1 = true;
                hm hmVar2 = this.E0;
                hmVar2.B0 = false;
                hmVar2.t1 = this.I0 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    qebVar2 = s2;
                    hmVar2.Z(null, null, ws5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    qebVar2 = s2;
                    hmVar2.Z(null, null, ws5.g(str2), s, null, 0L, null, null, 0);
                }
                he8 he8Var6 = this.o1;
                he8Var6.b = qebVar2;
                he8Var6.j = null;
                he8Var6.i = null;
                he8Var6.a = null;
                he8Var6.d = false;
                he8Var6.e = he8Var6.j();
                TL_stories.StoryItem storyItem15 = he8Var6.a;
                he8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.J0.d(null, hhb.a(qebVar2.c), this.K0);
                this.o1.c = storyItem13;
                this.u2 = false;
                this.t2 = false;
                this.s2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && pa7.K4(messageMedia4.getDocument());
                storyItem13.dialogId = this.b1;
                hm hmVar3 = this.E0;
                hmVar3.B0 = z3;
                hmVar3.t1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.C2 = true;
                    xi7.s1(this.c2).O1().o(storyItem13.id, this.b1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? vs5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (vs5.z().F(ws5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.E0.Y(null, null, ws5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.E0.Y(null, null, ws5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? vs5.i(photo.sizes) : null;
                            hm hmVar4 = this.E0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                hmVar4.Z(ws5.g(str4), s, ws5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                hmVar4.Z(ws5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        zkb zkbVar5 = this.j0;
                        Drawable t = ((zkbVar5.O0 != null || zkbVar5.N0) && (wkbVar = zkbVar5.t0) != null && (imageReceiver = wkbVar.c) != null && wkbVar.o == storyItem13.id) ? imageReceiver.t() : null;
                        storyItem13.dialogId = this.b1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize v = hf4.v(1000, messageMedia7.getDocument().thumbs);
                            if (t == null) {
                                t = vs5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.E0.Y(null, null, ws5.b(reb.B(this.c2, storyItem13)), s.concat("_pframe"), ws5.c(v, storyItem13.media.getDocument()), s, t, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.E0.f();
                            } else {
                                if (t == null) {
                                    t = vs5.i(arrayList);
                                }
                                TLRPC.PhotoSize v2 = hf4.v(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                hf4.v(800, photo2.sizes);
                                hm hmVar5 = this.E0;
                                ws5 i10 = ws5.i(v2, photo2);
                                z6 = z5;
                                hmVar5.Y(null, null, i10, s, null, null, t, 0L, null, storyItem13, 0);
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
                    z19 = storyItem16.pinned || !hfb.w(this.c2, storyItem16);
                    this.s2 = z19;
                }
                this.t2 = z19;
                if (z19 && this.d1) {
                    TLRPC.Chat M0 = xi7.s1(this.c2).M0(Long.valueOf(-this.b1));
                    this.t2 = M0 != null && we2.t0(M0);
                }
                if (this.u2) {
                    boolean z20 = this.d1;
                    int i11 = this.c2;
                    if (z20) {
                        TLRPC.Chat M02 = xi7.s1(i11).M0(Long.valueOf(-this.b1));
                        this.u2 = (M02 == null || we2.K(M02, false) == null) ? false : true;
                    } else {
                        TLRPC.User X1 = xi7.s1(i11).X1(Long.valueOf(this.b1));
                        this.u2 = (X1 == null || bkc.p(X1) == null || !this.o1.a.isPublic) ? false : true;
                    }
                }
                cx7.l0.b(new sw7(cx7.n(this.c2), this.b1, storyItem13.id, (byte) 1));
                storyItem4 = this.o1.a;
                if (storyItem4 != null && !z) {
                    this.j0.P0 = storyItem4.id;
                }
                this.j0.o0.A();
                this.y2 = true;
                if (!this.c1 || this.d1) {
                    c1(false);
                }
                he8 he8Var7 = this.o1;
                TL_stories.StoryItem storyItem17 = he8Var7.a;
                qeb qebVar9 = he8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (qebVar9 == null || (pgbVar = qebVar9.c) == null) ? 0 : pgbVar.f) == (storyItem12 == null ? storyItem12.id : (qebVar8 == null || (pgbVar2 = qebVar8.c) == null) ? 0 : pgbVar2.f) && (qebVar8 == null || storyItem17 == null || !TextUtils.equals(qebVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.u1 == z6 && this.t1 == z2 && this.v1 == z4)) ? false : true;
                zkbVar = this.j0;
                if (zkbVar != null && (sf6Var4 = zkbVar.B0) != null) {
                    i6 = this.p3;
                    groupCall = sf6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((qebVar8 != null || (str = qebVar8.e) == null || !str.equals(this.o1.c())) && (storyItem12 == null || (storyItem5 = this.o1.a) == null || storyItem12.id != storyItem5.id)) {
                            bd8Var = this.B1;
                            if (bd8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(bd8Var.getEditField().getText())) {
                                    zkb zkbVar6 = this.j0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.B1.getEditField().getText();
                                    zkbVar6.getClass();
                                    zkb.N(j2, storyItem12, text);
                                }
                                jw3 editField = this.B1.getEditField();
                                zkb zkbVar7 = this.j0;
                                long j3 = this.b1;
                                TL_stories.StoryItem storyItem18 = this.o1.a;
                                zkbVar7.getClass();
                                editField.setText(zkb.y(j3, storyItem18));
                                boolean z23 = this.o1.f;
                                bd8 bd8Var4 = this.B1;
                                if (z23) {
                                    bd8Var4.F1(false, false, false);
                                } else {
                                    bd8Var4.F1(true, true, false);
                                }
                            }
                            if (this.o1.f) {
                                z0();
                            }
                            this.K0.c();
                            this.w0 = 0L;
                            this.y0 = false;
                            qebVar3 = this.o1.b;
                            if (qebVar3 != null) {
                                na9 na9Var = this.O0.d;
                                if (na9Var != null) {
                                    na9Var.e(false, qebVar3.h);
                                }
                                this.O0.a.invalidate();
                            } else if (!z22) {
                                this.O0.h = 0.0f;
                            }
                            od8 od8Var = this.C0;
                            e41Var = e41.x;
                            if (e41Var != null && e41Var.h == od8Var) {
                                e41Var.b();
                            }
                            this.k0.J();
                            a0();
                            z7 = true;
                        }
                        if (!z7 || (qebVar8 != null && this.o1.b == null)) {
                            this.O0.setOnSubtitleClick(null);
                            this.p3 = 0;
                            L0(this.b1, false, this.o1.f);
                            qebVar4 = this.o1.b;
                            if (qebVar4 != null) {
                                charSequence2 = qebVar4.J ? kh6.L0(2131750802) : hfb.u(this.O0.c[0], this.u1);
                            } else {
                                boolean u0 = u0();
                                he8 he8Var8 = this.o1;
                                if (u0) {
                                    TL_stories.StoryItem storyItem19 = he8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = kh6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = kh6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        zkb zkbVar8 = this.j0;
                                        if (zkbVar8 != null && (kebVar = zkbVar8.O0) != null && (storyItem7 = this.o1.a) != null && kebVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new wo2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.O0.b(charSequence, z22);
                                    }
                                    yl5Var = this.f0;
                                    if (yl5Var != null) {
                                        yl5Var.f(false);
                                    }
                                    yl5Var2 = this.g0;
                                    if (yl5Var2 != null) {
                                        yl5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = he8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.L0(2131748560));
                                        spannableStringBuilder.setSpan(new af6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        zkb zkbVar9 = this.j0;
                                        if (zkbVar9 == null || (sf6Var = zkbVar9.B0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = sf6Var.s;
                                            i2 = 1;
                                            this.p3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) kh6.I(Math.max(i2, this.p3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = kh6.L0(2131752618);
                                    } else {
                                        b2 = 2;
                                        if (he8Var8.g() != null) {
                                            pfb g = this.o1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new wo2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                od0 od0Var = new od0(15.0f, this.c2, this.O0.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(od0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.c2;
                                                if (longValue > 0) {
                                                    TLRPC.User X12 = xi7.s1(i12).X1(g.b);
                                                    od0Var.e(X12);
                                                    spannableStringBuilder2.append((CharSequence) bkc.r(X12));
                                                } else {
                                                    TLRPC.Chat M03 = xi7.s1(i12).M0(Long.valueOf(-g.b.longValue()));
                                                    od0Var.b(M03);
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
                                            this.O0.setOnSubtitleClick(new ix5(this, g, (byte) 21));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            yr3 yr3Var = new yr3();
                                            yr3Var.b = bm.M(1.5f);
                                            yr3Var.c = 5.0f;
                                            spannableString4.setSpan(yr3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) kh6.P(this.o1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.e1 || (storyItem6 = this.o1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = kh6.X(this.o1.a.date);
                                                String str6 = X;
                                                if (this.o1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    yr3 yr3Var2 = new yr3();
                                                    yr3Var2.b = bm.M(1.5f);
                                                    yr3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(yr3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) kh6.L0(2131751168));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                od0 od0Var2 = new od0(15.0f, this.c2, this.O0.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(od0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = gi3.n(this.o1.a.from_id);
                                                int i13 = this.c2;
                                                if (n > 0) {
                                                    TLRPC.User X13 = xi7.s1(i13).X1(Long.valueOf(n));
                                                    od0Var2.e(X13);
                                                    spannableStringBuilder3.append((CharSequence) bkc.r(X13));
                                                } else {
                                                    TLRPC.Chat M04 = xi7.s1(i13).M0(Long.valueOf(-n));
                                                    od0Var2.b(M04);
                                                    if (M04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) M04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.O0.setOnSubtitleClick(new wz(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                yr3 yr3Var3 = new yr3();
                                                yr3Var3.b = bm.M(1.5f);
                                                yr3Var3.c = 5.0f;
                                                spannableString6.setSpan(yr3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) kh6.P(this.o1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    yl5Var = this.f0;
                                    if (yl5Var != null) {
                                    }
                                    yl5Var2 = this.g0;
                                    if (yl5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            yl5Var = this.f0;
                            if (yl5Var != null) {
                            }
                            yl5Var2 = this.g0;
                            if (yl5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        he8 he8Var9 = this.o1;
                        storyItem8 = he8Var9.a;
                        if (storyItem12 == storyItem8 && qebVar8 == he8Var9.b) {
                        }
                        this.o1.l();
                        he8Var = this.o1;
                        if ((!he8Var.g || storyItem12 != he8Var.a) && (ee8Var = this.q1) != null) {
                            zkb zkbVar10 = ((qkb) ee8Var).d;
                            zkbVar10.Z0 = false;
                            zkbVar10.U();
                        }
                        he8 he8Var10 = this.o1;
                        z8 = (he8Var10.f || (zkbVar2 = this.j0) == null || (sf6Var3 = zkbVar2.B0) == null || !he8Var10.i(sf6Var3.j()) || !this.j0.B0.e()) ? false : true;
                        if (z8 != this.g1) {
                            this.g1 = z8;
                            if (z8) {
                                j0();
                            }
                            if (this.G1 != null && (this.f1 || this.g1)) {
                                Y0();
                            }
                            bd8 bd8Var5 = this.B1;
                            if (bd8Var5 != null) {
                                bd8Var5.setEnabled((!this.f1 || this.o1.f) && !this.g1);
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
                            bd8 bd8Var6 = this.B1;
                            if (bd8Var6 != null) {
                                bd8Var6.setVisibility(8);
                            }
                            jd8 jd8Var = this.w1;
                            if (jd8Var != null) {
                                jd8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.o0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat M05 = this.b1 < j ? xi7.s1(this.c2).M0(Long.valueOf(-this.b1)) : null;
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
                                if ((bkc.C(this.b1) || u0()) && (bd8Var2 = this.B1) != null) {
                                    bd8Var2.setVisibility(8);
                                } else if (!this.c1 && ((!this.d1 || (this.e1 && (we2.q(M05) || we2.s0(M05)))) && (bd8Var3 = this.B1) != null)) {
                                    b3 = 0;
                                    bd8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            bd8 bd8Var7 = this.B1;
                            if (bd8Var7 != null) {
                                bd8Var7.setOnSendButtonLongClick(this.o1.f ? new sc8(this, b3) : null);
                                bd8 bd8Var8 = this.B1;
                                boolean z24 = this.o1.f;
                                p0(true);
                                bd8Var8.T1(z24);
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
                            bd8 bd8Var9 = this.B1;
                            if (bd8Var9 != null) {
                                bd8Var9.setEnabled((!this.f1 || this.o1.f) && !this.g1);
                            }
                            jd8 jd8Var2 = this.w1;
                            if (jd8Var2 != null) {
                                jd8Var2.setVisibility((!this.c1 || this.o1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.A2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (bkc.C(this.b1)) {
                                k0();
                                this.B2.setVisibility(0);
                            } else {
                                ac acVar = this.B2;
                                if (acVar != null) {
                                    acVar.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.o0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(u0() ? 8 : 0);
                            }
                        }
                        f12Var = this.C1;
                        if (f12Var != null) {
                            bd8 bd8Var10 = this.B1;
                            f12Var.setVisibility((bd8Var10 == null || bd8Var10.getVisibility() != 0 || this.o1.f) ? 8 : 0);
                        }
                        cp2Var = this.x1;
                        if (cp2Var != null) {
                            cp2Var.setVisibility((this.C2 || !this.o1.f) ? 8 : 0);
                            this.x1.a(this.l0.g0, false);
                            this.x1.setCount(this.l0.getUnreadMessagesCount());
                        }
                        tp7Var = this.A1;
                        if (tp7Var != null) {
                            if (!this.C2) {
                                he8 he8Var11 = this.o1;
                                if (he8Var11.f && (sf6Var2 = sf6.N) != null && he8Var11.i(sf6Var2.j())) {
                                    i5 = 0;
                                    tp7Var.setVisibility(i5);
                                    tp7 tp7Var2 = this.A1;
                                    sf6 sf6Var5 = sf6.N;
                                    tp7Var2.b(sf6Var5 == null && sf6Var5.r(), true);
                                    tp7 tp7Var3 = this.A1;
                                    sf6 sf6Var6 = sf6.N;
                                    tp7Var3.a(sf6Var6 != null || sf6Var6.G, true);
                                }
                            }
                            i5 = 8;
                            tp7Var.setVisibility(i5);
                            tp7 tp7Var22 = this.A1;
                            sf6 sf6Var52 = sf6.N;
                            tp7Var22.b(sf6Var52 == null && sf6Var52.r(), true);
                            tp7 tp7Var32 = this.A1;
                            sf6 sf6Var62 = sf6.N;
                            tp7Var32.a(sf6Var62 != null || sf6Var62.G, true);
                        }
                        if (this.z1 != null) {
                            this.y1.setVisibility((this.C2 || !this.o1.f) ? 8 : 0);
                            this.z1.setVisibility((this.C2 || !this.o1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.z1.getLayoutParams();
                            tp7 tp7Var4 = this.A1;
                            int M = bm.M((tp7Var4 == null || tp7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.z1.setLayoutParams(layoutParams);
                            }
                        }
                        he8Var2 = this.o1;
                        if (!he8Var2.f || ((he8Var2.h == null && he8Var2.g() == null && this.o1.e() == null) || this.C2)) {
                            if (this.k1) {
                                zkb zkbVar11 = ((qkb) this.q1).d;
                                zkbVar11.L0 = false;
                                zkbVar11.U();
                                ee8 ee8Var2 = this.q1;
                                this.J2 = false;
                                ((qkb) ee8Var2).e();
                            }
                            this.k0.setVisibility(8);
                        } else {
                            tfb tfbVar = this.k0.b0;
                            he8 he8Var12 = this.o1;
                            CharSequence charSequence3 = he8Var12.h;
                            pfb g2 = he8Var12.g();
                            pfb e = this.o1.e();
                            if (this.j0.Z0) {
                                he8 he8Var13 = this.o1;
                                if (!he8Var13.g && (storyItem11 = he8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    tfbVar.b(charSequence3, g2, e, z11, storyItem12 != this.o1.a);
                                    this.k0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            tfbVar.b(charSequence3, g2, e, z11, storyItem12 != this.o1.a);
                            this.k0.setVisibility(0);
                        }
                        storyItem9 = this.o1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.l0.q(this.b1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.l0.p(false, false);
                                    this.k3 = j;
                                    bd8 bd8Var11 = this.B1;
                                    if (bd8Var11 != null) {
                                        bd8Var11.Q(true);
                                        this.B1.H2();
                                        b0(true);
                                    }
                                }
                                this.l0.setVisibility(0);
                                this.C0.invalidate();
                                if (this.q1 != null && w0()) {
                                    ((qkb) this.q1).a(this.j1, this.b1);
                                }
                                z9 = this.d1;
                                ImageView imageView3 = this.n0;
                                boolean z25 = this.s2;
                                if (z9) {
                                    if (z25 && !this.o1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    jd8 jd8Var3 = this.p0;
                                    if (jd8Var3 != null) {
                                        jd8Var3.setVisibility(8);
                                    }
                                    this.d0.setVisibility((this.c1 || this.o1.f) ? 8 : 0);
                                    this.d0.getLayoutParams().width = bm.M(40.0f);
                                } else {
                                    if (z25 && !this.o1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    jd8 jd8Var4 = this.p0;
                                    if (jd8Var4 != null) {
                                        jd8Var4.setVisibility((!this.t2 || this.o1.f) ? 8 : 0);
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
                                            pa7 pa7Var = (pa7) this.j0.O0.i.get(i4);
                                            if (pa7Var != null && pa7Var.f1() == i14) {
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
                                    la9 la9Var = this.W;
                                    if (h) {
                                        la9Var.setVisibility(0);
                                        this.a0.setVisibility(8);
                                        b6 b6Var2 = this.V;
                                        this.j0.getClass();
                                        b6Var2.setContentDescription(kh6.L0(!zkb.D1 ? 2131748049 : 2131743437));
                                    } else {
                                        la9Var.setVisibility(8);
                                        this.a0.setVisibility(0);
                                        this.V.setContentDescription(kh6.L0(2131747821));
                                    }
                                    this.V.setAlpha((1.0f - this.D3) * this.E2);
                                }
                                he8 he8Var14 = this.o1;
                                qebVar5 = he8Var14.b;
                                if (qebVar5 == null) {
                                    this.c0.a(this.c1, qebVar5, z21 && this.B3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = he8Var14.a;
                                    lib libVar = this.c0;
                                    boolean z26 = this.c1;
                                    if (storyItem21 != null) {
                                        libVar.b(z26, storyItem21, z21 && this.B3);
                                    } else {
                                        libVar.b(z26, null, z21 && this.B3);
                                    }
                                }
                                this.B3 = false;
                                this.c0.setTranslationX(this.V.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.Q2 = false;
                                    TL_stories.StoryItem storyItem22 = this.o1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.e0.setReaction(null);
                                    } else {
                                        this.e0.setReaction(bd9.d(reaction));
                                    }
                                }
                                qebVar6 = this.o1.b;
                                if (qebVar6 == null && qebVar6.J) {
                                    g0();
                                    this.J1.set(this.o1.b.c.x);
                                    this.J1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.K1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.K1 = null;
                                    }
                                    qgb qgbVar = this.J1;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = qgbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(t63.h);
                                        this.K1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        qgbVar.setAlpha(1.0f);
                                    }
                                } else if (this.J1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.K1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.K1 = null;
                                    }
                                    if (z21 && this.J1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.J1.animate().alpha(0.0f).setDuration(180L).setInterpolator(t63.h).withEndAction(new pc8(this, b2));
                                        this.K1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.J1.setAlpha(0.0f);
                                        this.J1.setVisibility(8);
                                    }
                                }
                                ge8 ge8Var = this.X0;
                                this.j0.getClass();
                                ge8Var.a(zkb.D1, false);
                                if (this.k1 && this.o1.a != null) {
                                    mf4.b("StoryViewer displayed story dialogId=" + this.b1 + " storyId=" + this.o1.a.id + " " + this.o1.d());
                                }
                                if (this.c1) {
                                    xba.d(this.c2, this.b1, this.o1.a);
                                }
                                ng0 ng0Var = this.O0.b;
                                keb kebVar3 = this.j0.O0;
                                ng0Var.setPadding(0, 0, (kebVar3 != null || kebVar3.g() == this.n1) ? 0 : bm.M(56.0f), 0);
                                xi7.s1(this.c2).l4.l(this.o1.a);
                                if (!z && !this.c1 && this.Z2 == null && !bna.S && bna.T) {
                                    pc8 pc8Var = new pc8(this, (byte) 3);
                                    this.Z2 = pc8Var;
                                    bm.g3(pc8Var, 500L);
                                }
                                yl5Var3 = this.g0;
                                if ((yl5Var3 != null || !yl5Var3.W) && this.o1.h()) {
                                    this.j0.getClass();
                                    if (zkb.D1) {
                                        i3 = 0;
                                        if (xi7.e1().getInt("taptostorysoundhint", 0) < 2) {
                                            bm.r(this.q3);
                                            bm.g3(this.q3, 250L);
                                        }
                                        imageView = this.T;
                                        if (imageView != null) {
                                            imageView.setVisibility((!u0() || v0() || ((he8Var3 = this.o1) != null && he8Var3.e)) ? i3 : 8);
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
                            ((qkb) this.q1).a(this.j1, this.b1);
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
                        he8 he8Var142 = this.o1;
                        qebVar5 = he8Var142.b;
                        if (qebVar5 == null) {
                        }
                        this.B3 = false;
                        this.c0.setTranslationX(this.V.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        qebVar6 = this.o1.b;
                        if (qebVar6 == null) {
                        }
                        if (this.J1 != null) {
                        }
                        ge8 ge8Var2 = this.X0;
                        this.j0.getClass();
                        ge8Var2.a(zkb.D1, false);
                        if (this.k1) {
                            mf4.b("StoryViewer displayed story dialogId=" + this.b1 + " storyId=" + this.o1.a.id + " " + this.o1.d());
                        }
                        if (this.c1) {
                        }
                        ng0 ng0Var2 = this.O0.b;
                        keb kebVar32 = this.j0.O0;
                        ng0Var2.setPadding(0, 0, (kebVar32 != null || kebVar32.g() == this.n1) ? 0 : bm.M(56.0f), 0);
                        xi7.s1(this.c2).l4.l(this.o1.a);
                        if (!z) {
                            pc8 pc8Var2 = new pc8(this, (byte) 3);
                            this.Z2 = pc8Var2;
                            bm.g3(pc8Var2, 500L);
                        }
                        yl5Var3 = this.g0;
                        if (yl5Var3 != null) {
                        }
                        this.j0.getClass();
                        if (zkb.D1) {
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
                if (qebVar8 != null) {
                }
                bd8Var = this.B1;
                if (bd8Var != null) {
                }
                if (this.o1.f) {
                }
                this.K0.c();
                this.w0 = 0L;
                this.y0 = false;
                qebVar3 = this.o1.b;
                if (qebVar3 != null) {
                }
                od8 od8Var2 = this.C0;
                e41Var = e41.x;
                if (e41Var != null) {
                    e41Var.b();
                }
                this.k0.J();
                a0();
                z7 = true;
                if (z7) {
                }
                this.O0.setOnSubtitleClick(null);
                this.p3 = 0;
                L0(this.b1, false, this.o1.f);
                qebVar4 = this.o1.b;
                if (qebVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                yl5Var = this.f0;
                if (yl5Var != null) {
                }
                yl5Var2 = this.g0;
                if (yl5Var2 != null) {
                }
                he8 he8Var92 = this.o1;
                storyItem8 = he8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.o1.l();
                he8Var = this.o1;
                if (!he8Var.g) {
                }
                zkb zkbVar102 = ((qkb) ee8Var).d;
                zkbVar102.Z0 = false;
                zkbVar102.U();
                he8 he8Var102 = this.o1;
                if (he8Var102.f) {
                }
                if (z8 != this.g1) {
                }
                linearLayout = this.G1;
                if (linearLayout != null) {
                }
                if (this.C2) {
                }
                f12Var = this.C1;
                if (f12Var != null) {
                }
                cp2Var = this.x1;
                if (cp2Var != null) {
                }
                tp7Var = this.A1;
                if (tp7Var != null) {
                }
                if (this.z1 != null) {
                }
                he8Var2 = this.o1;
                if (he8Var2.f) {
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
                he8 he8Var1422 = this.o1;
                qebVar5 = he8Var1422.b;
                if (qebVar5 == null) {
                }
                this.B3 = false;
                this.c0.setTranslationX(this.V.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
                if (z7) {
                }
                qebVar6 = this.o1.b;
                if (qebVar6 == null) {
                }
                if (this.J1 != null) {
                }
                ge8 ge8Var22 = this.X0;
                this.j0.getClass();
                ge8Var22.a(zkb.D1, false);
                if (this.k1) {
                }
                if (this.c1) {
                }
                ng0 ng0Var22 = this.O0.b;
                keb kebVar322 = this.j0.O0;
                ng0Var22.setPadding(0, 0, (kebVar322 != null || kebVar322.g() == this.n1) ? 0 : bm.M(56.0f), 0);
                xi7.s1(this.c2).l4.l(this.o1.a);
                if (!z) {
                }
                yl5Var3 = this.g0;
                if (yl5Var3 != null) {
                }
                this.j0.getClass();
                if (zkb.D1) {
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
        he8 he8Var72 = this.o1;
        TL_stories.StoryItem storyItem172 = he8Var72.a;
        qeb qebVar92 = he8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (qebVar92 == null || (pgbVar = qebVar92.c) == null) ? 0 : pgbVar.f) == (storyItem12 == null ? storyItem12.id : (qebVar8 == null || (pgbVar2 = qebVar8.c) == null) ? 0 : pgbVar2.f)) {
        }
        if (z21) {
        }
        zkbVar = this.j0;
        if (zkbVar != null) {
            i6 = this.p3;
            groupCall = sf6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (qebVar8 != null) {
        }
        bd8Var = this.B1;
        if (bd8Var != null) {
        }
        if (this.o1.f) {
        }
        this.K0.c();
        this.w0 = 0L;
        this.y0 = false;
        qebVar3 = this.o1.b;
        if (qebVar3 != null) {
        }
        od8 od8Var22 = this.C0;
        e41Var = e41.x;
        if (e41Var != null) {
        }
        this.k0.J();
        a0();
        z7 = true;
        if (z7) {
        }
        this.O0.setOnSubtitleClick(null);
        this.p3 = 0;
        L0(this.b1, false, this.o1.f);
        qebVar4 = this.o1.b;
        if (qebVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        yl5Var = this.f0;
        if (yl5Var != null) {
        }
        yl5Var2 = this.g0;
        if (yl5Var2 != null) {
        }
        he8 he8Var922 = this.o1;
        storyItem8 = he8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.o1.l();
        he8Var = this.o1;
        if (!he8Var.g) {
        }
        zkb zkbVar1022 = ((qkb) ee8Var).d;
        zkbVar1022.Z0 = false;
        zkbVar1022.U();
        he8 he8Var1022 = this.o1;
        if (he8Var1022.f) {
        }
        if (z8 != this.g1) {
        }
        linearLayout = this.G1;
        if (linearLayout != null) {
        }
        if (this.C2) {
        }
        f12Var = this.C1;
        if (f12Var != null) {
        }
        cp2Var = this.x1;
        if (cp2Var != null) {
        }
        tp7Var = this.A1;
        if (tp7Var != null) {
        }
        if (this.z1 != null) {
        }
        he8Var2 = this.o1;
        if (he8Var2.f) {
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
        he8 he8Var14222 = this.o1;
        qebVar5 = he8Var14222.b;
        if (qebVar5 == null) {
        }
        this.B3 = false;
        this.c0.setTranslationX(this.V.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
        if (z7) {
        }
        qebVar6 = this.o1.b;
        if (qebVar6 == null) {
        }
        if (this.J1 != null) {
        }
        ge8 ge8Var222 = this.X0;
        this.j0.getClass();
        ge8Var222.a(zkb.D1, false);
        if (this.k1) {
        }
        if (this.c1) {
        }
        ng0 ng0Var222 = this.O0.b;
        keb kebVar3222 = this.j0.O0;
        ng0Var222.setPadding(0, 0, (kebVar3222 != null || kebVar3222.g() == this.n1) ? 0 : bm.M(56.0f), 0);
        xi7.s1(this.c2).l4.l(this.o1.a);
        if (!z) {
        }
        yl5Var3 = this.g0;
        if (yl5Var3 != null) {
        }
        this.j0.getClass();
        if (zkb.D1) {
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
        if (xi7.s1(this.c2).x2()) {
            i5.b(this.c2);
            return;
        }
        int i = bna.a0;
        if (i <= 0 || !this.K2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        bna.a0 = i2;
        bna.P(i2);
        de deVar = new de(0, this.b0, getContext());
        deVar.setTitle(kh6.M0(2131744475, null));
        deVar.n(kh6.M0(2131744476, null));
        String M0 = kh6.M0(2131746411, null);
        oe oeVar = new oe(runnable, (byte) 15);
        deVar.m0 = M0;
        deVar.n0 = oeVar;
        String M02 = kh6.M0(2131752563, null);
        mc8 mc8Var = new mc8((byte) 2);
        deVar.o0 = M02;
        deVar.p0 = mc8Var;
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
        String m = bh4.m(max, max, "_");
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
            ((wb9) arrayList.get(i6)).b(false);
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
                    K0((qeb) arrayList14.get(i - arrayList2.size()), imageReceiver, m);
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
                    qeb s = this.s1.s(j, storyItem3);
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
                        int i10 = (messageMedia == null || !pa7.K4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.Y(ws5.g(str4), m.concat("_pframe"), ws5.g(storyItem3.firstFramePath), m, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = m;
                                imageReceiver.Z(ws5.g(str4), str5, null, null, null, 0L, null, null, 0);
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
                                TLRPC.PhotoSize x = hf4.x(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                ws5 b = ws5.b(reb.B(this.c2, storyItem3));
                                String concat = m.concat("_pframe");
                                ws5 c = ws5.c(x, storyItem3.media.getDocument());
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
                                    TLRPC.PhotoSize x2 = hf4.x(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    hf4.v(800, photo.sizes);
                                    imageReceiver2.Y(null, null, ws5.i(x2, photo), m, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !pa7.K4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = reb.B(this.c2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = hf4.H(this.c2).G(storyItem);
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
                            sb2.append(URLEncoder.encode(hf4.C(B), "UTF-8"));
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
                            arrayList7.add(Uri.parse("tg://" + hf4.s(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (at3.d()) {
                                            hf4.H(this.c2).Z(B, storyItem, 1, 1);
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
                                wb9 wb9Var = new wb9(this);
                                wb9Var.e(bd9.d(tL_mediaAreaSuggestedReaction.reaction));
                                wb9Var.b(this.A0);
                                arrayList10 = arrayList5;
                                arrayList10.add(wb9Var);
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
        qkb qkbVar = (qkb) this.q1;
        zkb zkbVar = qkbVar.d;
        if (bna.j() && bna.b()) {
            boolean z2 = zkbVar.H0;
            ArrayList arrayList17 = zkbVar.M0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((ykb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                ykb ykbVar = new ykb(zkbVar, zkbVar.D0, zkbVar.C0);
                ykbVar.setOnSeekUpdate(new xdb(qkbVar, ykbVar, (byte) 28));
                ykbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                ykbVar.document = document;
                if (document != null) {
                    sg4.J.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = sg4.I;
                }
                ykbVar.preparePlayer(uri, zkb.D1, zkb.B1);
                arrayList17.add(ykbVar);
                if (arrayList17.size() > 2) {
                    ((ykb) arrayList17.remove(i13)).release(null);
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
        fe8 fe8Var = this.O0;
        zc0 zc0Var = this.N0;
        if (j >= 0) {
            this.c1 = j == njc.h(this.c2).e();
            TLRPC.User X1 = xi7.s1(this.c2).X1(Long.valueOf(this.b1));
            TL_account.RequirementToContact P2 = xi7.s1(this.c2).P2(this.b1);
            this.f1 = !njc.h(this.c2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            this.h1 = gi3.j(P2);
            zc0Var.q(X1);
            fe8Var.a.getImageReceiver().U(X1, zc0Var, null);
            L0(this.b1, true, false);
        } else {
            this.c1 = false;
            this.d1 = true;
            if (this.s1.g(j)) {
                this.b3 = true;
            } else {
                boolean z = o21.a;
            }
            TLRPC.Chat M0 = xi7.s1(this.c2).M0(Long.valueOf(-this.b1));
            boolean V = we2.V(M0);
            this.e1 = !V;
            if (!V && xi7.s1(this.c2).N0(-this.b1) == null) {
                ml7.a0(this.c2).F0(-this.b1, true, new CountDownLatch(1), false, false, 0);
            }
            this.f1 = this.e1 && !we2.q(M0);
            this.h1 = xi7.s1(this.c2).M1(this.b1);
            zc0Var.p(M0);
            fe8Var.a.getImageReceiver().U(M0, zc0Var, null);
            L0(this.b1, true, false);
        }
        if (this.k1 && (this.c1 || this.d1)) {
            reb rebVar = this.s1;
            long j2 = this.b1;
            wn6 wn6Var = rebVar.m;
            yrc yrcVar = (yrc) wn6Var.f(j2);
            if (yrcVar == null) {
                yrcVar = new yrc(rebVar.a, j2, rebVar);
                wn6Var.k(j2, yrcVar);
            }
            yrcVar.b(true);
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
        od8 od8Var = this.C0;
        zkb zkbVar = this.j0;
        int i2 = 8;
        he8 he8Var = this.o1;
        if (z2) {
            l0();
            if (this.B1 == null && (this.e1 || he8Var.f)) {
                f0();
            }
            if (this.B1 != null) {
                TLRPC.Chat M02 = xi7.s1(this.c2).M0(Long.valueOf(-this.b1));
                bd8 bd8Var = this.B1;
                if (he8Var.f || (!u0() && this.e1 && (we2.q(M02) || we2.s0(M02)))) {
                    i2 = 0;
                }
                bd8Var.setVisibility(i2);
                bd8 bd8Var2 = this.B1;
                boolean z3 = he8Var.f;
                p0(true);
                bd8Var2.T1(z3);
                this.B1.a2(he8Var.f && !p0(true) && (this.V1 || this.B1.X0), true);
                jw3 editField = this.B1.getEditField();
                long j3 = this.b1;
                TL_stories.StoryItem storyItem = he8Var.a;
                zkbVar.getClass();
                editField.setText(zkb.y(j3, storyItem));
                this.B1.L1(this.c2, this.b1);
                this.B1.A2(M02, null);
            }
            ho hoVar = this.q0;
            g83 g83Var = this.b0;
            if (hoVar == null) {
                ho hoVar2 = new ho(false, false, false);
                this.q0 = hoVar2;
                jd8 jd8Var = this.d0;
                hoVar2.setCallback(jd8Var);
                this.q0.u(g83Var.j(nwb.G6));
                this.q0.w(bm.M(14.0f));
                this.s0 = new gn(jd8Var);
            }
            jd8 jd8Var2 = this.p0;
            if (jd8Var2 != null && this.r0 == null) {
                ho hoVar3 = new ho(false, false, false);
                this.r0 = hoVar3;
                hoVar3.setCallback(jd8Var2);
                this.r0.u(g83Var.j(nwb.G6));
                this.r0.w(bm.M(14.0f));
                this.t0 = new gn(jd8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.a1 = getStoriesCount();
            od8Var.invalidate();
            invalidate();
        } else if (this.c1) {
            l0();
            boolean z4 = he8Var.f;
            jd8 jd8Var3 = this.w1;
            if (z4) {
                jd8Var3.setVisibility(8);
                if (this.B1 == null) {
                    f0();
                }
                this.B1.setVisibility(0);
            } else {
                jd8Var3.setVisibility(0);
                bd8 bd8Var3 = this.B1;
                if (bd8Var3 != null) {
                    bd8Var3.setVisibility(8);
                }
            }
            bd8 bd8Var4 = this.B1;
            if (bd8Var4 != null) {
                boolean z5 = he8Var.f;
                p0(true);
                bd8Var4.T1(z5);
                this.B1.a2(he8Var.f && !p0(true) && (this.V1 || this.B1.X0), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.Z0;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(zkbVar.P0));
                    if (indexOf < 0 && !this.Z0.isEmpty()) {
                        if (zkbVar.P0 > ((Integer) this.Z0.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (zkbVar.P0 < ((Integer) k10.g(1, this.Z0)).intValue()) {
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
            od8Var.invalidate();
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
                this.G1.setVisibility(((!this.f1 || he8Var.f) && !this.g1) ? 8 : 0);
            }
            qgb qgbVar = this.J1;
            if (qgbVar != null) {
                qgbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            bd8 bd8Var5 = this.B1;
            if (bd8Var5 != null) {
                bd8Var5.setVisibility((u0() || bkc.C(this.b1)) ? 8 : 0);
                bd8 bd8Var6 = this.B1;
                boolean z6 = he8Var.f;
                p0(true);
                bd8Var6.T1(z6);
                this.B1.a2(he8Var.f && !p0(true) && (this.V1 || this.B1.X0), true);
                jw3 editField2 = this.B1.getEditField();
                long j4 = this.b1;
                TL_stories.StoryItem storyItem2 = he8Var.a;
                zkbVar.getClass();
                editField2.setText(zkb.y(j4, storyItem2));
                this.B1.L1(this.c2, this.b1);
                TLRPC.UserFull Y1 = xi7.s1(this.c2).Y1(this.b1);
                if (Y1 != null) {
                    this.B1.A2(null, Y1);
                } else {
                    xi7.s1(this.c2).f3(xi7.s1(this.c2).X1(Long.valueOf(this.b1)), this.Z1, false, null);
                }
            }
            this.a1 = getStoriesCount();
            jd8 jd8Var4 = this.w1;
            if (jd8Var4 != null) {
                jd8Var4.setVisibility(8);
            }
            od8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.g1;
        TextView textView = this.H1;
        if (z) {
            if (textView != null) {
                textView.setText(kh6.M0(2131748558, null));
            }
            TextView textView2 = this.I1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(kh6.M0(this.e1 ? 2131744252 : 2131744080, null));
        }
        TextView textView3 = this.I1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.I1.setText(kh6.M0(2131744079, null));
        }
    }

    public final void Z() {
        sd8 sd8Var = this.k0;
        if (sd8Var.W.w()) {
            sd8Var.W.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.Z0;
        zkb zkbVar = this.j0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.W0;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((qeb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == zkbVar.P0) {
                        this.j1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.Z0.indexOf(Integer.valueOf(zkbVar.P0));
            if (indexOf < 0 && !this.Z0.isEmpty()) {
                if (zkbVar.P0 > ((Integer) this.Z0.get(0)).intValue()) {
                    indexOf = 0;
                } else if (zkbVar.P0 < ((Integer) k10.g(1, this.Z0)).intValue()) {
                    indexOf = this.Z0.size() - 1;
                }
            }
            this.j1 = i + indexOf;
        } else {
            int i3 = zkbVar.e1.get(this.b1, -1);
            this.j1 = i3;
            if (i3 == -1 && !zkbVar.N0 && (peerStories = this.U0) != null && peerStories.max_read_id > 0) {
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
            ((qkb) this.q1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.d3;
        if (c8Var == null || this.c3 == null || c8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(zkb.B1 - 0.2f) < 0.05f) {
                this.d3.setSubtext(kh6.M0(2131743159, null));
            } else if (Math.abs(zkb.B1 - 0.5f) < 0.05f) {
                this.d3.setSubtext(kh6.M0(2131743161, null));
            } else if (Math.abs(zkb.B1 - 1.0f) < 0.05f) {
                this.d3.setSubtext(kh6.M0(2131743162, null));
            } else if (Math.abs(zkb.B1 - 1.5f) < 0.05f) {
                this.d3.setSubtext(kh6.M0(2131743163, null));
            } else {
                float abs = Math.abs(zkb.B1 - 2.0f);
                c8 c8Var2 = this.d3;
                if (abs < 0.05f) {
                    c8Var2.setSubtext(kh6.M0(2131743160, null));
                } else {
                    c8Var2.setSubtext(kh6.a0(null, null, 2131743164, ixa.a(zkb.B1).concat("x")));
                }
            }
        }
        this.c3.E0(z, zkb.B1);
    }

    public final void b0(boolean z) {
        if (this.B1 != null && this.F2 && this.A0) {
            pc8 pc8Var = this.o3;
            bm.r(pc8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.s1.B;
            this.B1.Q(true);
            boolean z2 = this.f1;
            he8 he8Var = this.o1;
            if ((z2 && !he8Var.f) || this.g1) {
                this.K2 = false;
                this.B1.setEnabled(false);
                this.B1.V1(" ", z);
                return;
            }
            if (this.h1 > 0) {
                this.K2 = false;
                this.B1.setEnabled(true);
                this.B1.V1(y7b.T0(kh6.a0(null, null, 2131743514, kh6.E(this.h1, ','))), z);
                return;
            }
            if (!he8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.c2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.K2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.c2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.B1.getEditField().getPaint().measureText(kh6.a0(null, null, 2131744478, String.format(locale, "%02d:%02d", 99, 99)));
                    this.B1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.B1.getEditField().getMeasuredWidth();
                    bd8 bd8Var = this.B1;
                    if (f >= measuredWidth) {
                        String a0 = kh6.a0(null, null, 2131744478, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        bd8Var.e = a0;
                        bd8Var.f = format;
                        bd8Var.w2(z);
                    } else {
                        bd8Var.V1(kh6.a0(null, null, 2131744479, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    bm.g3(pc8Var, 1000L);
                    return;
                }
            }
            this.K2 = false;
            this.B1.setEnabled(true);
            boolean z3 = he8Var.f;
            bd8 bd8Var2 = this.B1;
            if (!z3) {
                bd8Var2.V1(kh6.M0(this.e1 ? 2131745914 : 2131745919, null), z);
                return;
            }
            long starsPrice = bd8Var2.getStarsPrice();
            bd8 bd8Var3 = this.B1;
            if (starsPrice <= 0) {
                bd8Var3.V1(kh6.M0(2131751963, null), z);
                return;
            }
            bd8Var3.V1(y7b.Z0(false, kh6.a0(null, null, 2131751962, kh6.E((int) starsPrice, ',')), this.B1.i7), z);
            wo2 wo2Var = this.B1.i7[0];
            if (wo2Var != null) {
                wo2Var.H = 0.9f;
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        keb kebVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.V0;
        arrayList.clear();
        zkb zkbVar = this.j0;
        if (!zkbVar.N0) {
            ArrayList arrayList2 = this.Z0;
            int i = 0;
            ArrayList arrayList3 = this.W0;
            if (arrayList2 != null && (kebVar = zkbVar.O0) != null) {
                if (kebVar instanceof eeb) {
                    arrayList3.clear();
                    ArrayList E = xi7.s1(this.c2).O1().E(this.b1);
                    String str = ((eeb) zkbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            qeb qebVar = (qeb) E.get(i2);
                            pgb pgbVar = qebVar.c;
                            if (pgbVar != null && !pgbVar.g && TextUtils.equals(pgbVar.K0, str)) {
                                arrayList3.add(qebVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.Z0;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    pa7 f = zkbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (zkbVar.O0 != null) {
                while (i < zkbVar.O0.i.size()) {
                    arrayList.add(((pa7) zkbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = zkbVar.Q0;
                if (peerStories == null || gi3.n(peerStories.peer) != this.b1) {
                    x = this.s1.x(this.b1);
                    this.U0 = x;
                    if (x == null) {
                        x = this.s1.y(this.b1);
                        this.U0 = x;
                    }
                } else {
                    x = zkbVar.Q0;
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
        } else if (!zkbVar.S0) {
            arrayList.add(zkbVar.T0);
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
            nc9 nc9Var = this.R2;
            if (i > 0) {
                bm.w1(nc9Var.getReactionsWindow().c);
                return true;
            }
            nc9Var.getReactionsWindow().d();
            return true;
        }
        md8 md8Var = this.J0;
        if (md8Var != null) {
            yl5 yl5Var = md8Var.c;
            if (yl5Var != null) {
                yl5Var.f(true);
                md8Var.c = null;
            }
            md8Var.b = null;
            md8Var.invalidate();
            md8Var.b(false);
        }
        sd8 sd8Var = this.k0;
        if (sd8Var.W.w()) {
            sd8Var.W.e(false);
            return true;
        }
        yl5 yl5Var2 = this.f0;
        if (yl5Var2 != null) {
            yl5Var2.f(true);
        }
        yl5 yl5Var3 = this.g0;
        if (yl5Var3 != null) {
            yl5Var3.f(true);
        }
        zl5 zl5Var = this.w2;
        if (zl5Var != null) {
            zl5Var.a();
        }
        de8 de8Var = this.T0;
        if (de8Var != null && de8Var.a) {
            de8Var.a();
            return true;
        }
        bd8 bd8Var = this.B1;
        if (bd8Var != null && bd8Var.V0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
            boolean z = this.B1.d1;
            de deVar = alertDialog$Builder.a;
            if (z) {
                deVar.S = kh6.M0(2131751353, null);
                deVar.U = kh6.M0(2131751354, null);
            } else {
                deVar.S = kh6.M0(2131751350, null);
                deVar.U = kh6.M0(2131751351, null);
            }
            alertDialog$Builder.j(kh6.M0(2131751352, null), new nc8(this, b));
            alertDialog$Builder.g(kh6.M0(2131751729, null), null);
            ((qkb) this.q1).h(deVar);
            return true;
        }
        nc9 nc9Var2 = this.F1;
        if (nc9Var2 != null && nc9Var2.getReactionsWindow() != null && !this.F1.getReactionsWindow().r) {
            this.F1.getReactionsWindow().d();
            return true;
        }
        bd8 bd8Var2 = this.B1;
        if (bd8Var2 != null && bd8Var2.T0()) {
            int i2 = this.Y1;
            bd8 bd8Var3 = this.B1;
            if (i2 > 0) {
                bm.w1(bd8Var3.getEmojiView());
                return true;
            }
            bd8Var3.N0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < bm.M(20.0f)) {
            if (sd8Var.getVisibility() != 0 || sd8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            sd8Var.D();
            this.G2 = false;
            this.C0.invalidate();
            return true;
        }
        bd8 bd8Var4 = this.B1;
        if (bd8Var4 != null) {
            long j = this.b1;
            TL_stories.StoryItem storyItem = this.o1.a;
            Editable editText = bd8Var4.getEditText();
            this.j0.getClass();
            zkb.N(j, storyItem, editText);
        }
        bm.w1(this.B1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        w02 w02Var;
        boolean z2;
        int i2;
        he8 he8Var = this.o1;
        TL_stories.StoryItem storyItem = he8Var.a;
        if (storyItem == null) {
            storyItem = he8Var.c;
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
            zkb zkbVar = this.j0;
            jd8 jd8Var = this.d0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.a2.setText(zkbVar.O0 == null ? kh6.M0(2131747793, null) : kh6.M0(2131747792, null));
                    this.a2.setTranslationX(bm.M(16.0f));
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
                        TLObject b2 = xi7.s1(this.c2).b2(storyItem.views.recent_viewers.get(i4).longValue());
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
                        w02Var = this.b2;
                        if (i6 >= i) {
                            break;
                        }
                        w02Var.b(i6, this.c2, null);
                        i6++;
                    }
                    w02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        wo2 wo2Var = new wo2(R.drawable.mini_views_likes, 0);
                        wo2Var.y = -53704;
                        wo2Var.n = bm.M(0.2f);
                        spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        wo2 wo2Var2 = new wo2(R.drawable.mini_repost_story, 0);
                        wo2Var2.y = -14161823;
                        wo2Var2.n = bm.M(0.2f);
                        spannableStringBuilder.setSpan(wo2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.a2.setText(spannableStringBuilder);
                    w02 w02Var2 = this.b2;
                    if (i5 == 0) {
                        w02Var2.setVisibility(8);
                        this.a2.setTranslationX(bm.M(16.0f));
                    } else {
                        w02Var2.setVisibility(0);
                        this.a2.setTranslationX(bm.M(10.0f) + nq1.j(i5, 1, bm.M(20.0f), bm.M(24.0f) + bm.M(13.0f)));
                    }
                    this.f2.setVisibility(0);
                }
                jd8Var.getLayoutParams().width = bm.M(40.0f);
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
            ho hoVar = this.r0;
            if (hoVar == null || (i2 = storyViews.forwards_count) <= 0) {
                this.v0 = false;
            } else {
                hoVar.t(Integer.toString(i2), z && this.v0, true);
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
                gn gnVar = this.t0;
                if (gnVar != null) {
                    gnVar.e(true, this.v0 ? 1.0f : 0.0f);
                }
            }
            TLRPC.Chat M0 = xi7.s1(this.c2).M0(Long.valueOf(-this.b1));
            if (!(this.e1 && (we2.q(M0) || we2.s0(M0))) && storyItem.views.views_count > 0) {
                this.a2.setText(zkbVar.O0 == null ? kh6.M0(2131747793, null) : kh6.M0(2131747792, null));
                this.a2.setTranslationX(bm.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new wo2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) bm.p0(storyItem.views.views_count, 0));
                this.a2.setText(spannableStringBuilder2);
            } else {
                this.a2.setText("");
            }
            jd8Var.getLayoutParams().width = (int) (bm.M(40.0f) + (this.u0 ? this.q0.d + bm.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.w1.getLayoutParams()).rightMargin = bm.M(40.0f) + jd8Var.getLayoutParams().width;
            jd8 jd8Var2 = this.p0;
            if (jd8Var2 != null) {
                jd8Var2.getLayoutParams().width = (int) (bm.M(40.0f) + (this.v0 ? this.r0.d + bm.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.w1.getLayoutParams()).rightMargin += jd8Var2.getLayoutParams().width;
                jd8Var2.requestLayout();
            }
            this.w1.requestLayout();
            jd8Var.requestLayout();
            this.b2.setVisibility(8);
            this.f2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = he8Var.a;
            md8 md8Var = this.J0;
            if (storyItem2 == null) {
                md8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < md8Var.getChildCount(); i8++) {
                if (md8Var.getChildAt(i8) instanceof oib) {
                    ((oib) md8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.i2 == null) {
            o51 o51Var = new o51(this, getContext(), this.b0);
            this.i2 = o51Var;
            o51Var.d3 = new fd8(this);
            o51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            o51 o51Var2 = this.i2;
            o51Var2.X0 = true;
            o51Var2.v0();
            o51 o51Var3 = this.i2;
            o51Var3.Y0 = new gd8(this);
            o51Var3.j0().setText(this.B1.getFieldText());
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
        throw new UnsupportedOperationException("Method not decompiled: ie8.d1():void");
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sf6 sf6Var;
        int i3 = dv7.A5;
        zkb zkbVar = this.j0;
        boolean z = false;
        if (i == i3 || (i == dv7.C5 && zkbVar.O0 == objArr[0])) {
            ee8 ee8Var = this.q1;
            if (ee8Var == null || !((qkb) ee8Var).d.H0) {
                if (this.k1) {
                    b1();
                    if (this.a1 == 0) {
                        if (this.e2) {
                            return;
                        }
                        this.e2 = true;
                        ((qkb) this.q1).j();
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
                TL_stories.PeerStories peerStories = zkbVar.Q0;
                if (peerStories != null) {
                    this.s1.U(peerStories, true);
                } else {
                    long j = this.b1;
                    if (j != 0) {
                        reb rebVar = this.s1;
                        TL_stories.PeerStories x = rebVar.x(j);
                        if (x == null) {
                            x = rebVar.y(j);
                            z = true;
                        }
                        rebVar.U(x, z);
                    }
                }
                c8 c8Var = this.S0;
                if (c8Var != null) {
                    c8Var.animate().alpha((this.s1.L(this.b1) && this.o1.e && !bna.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == dv7.p3) {
            W0(false);
            return;
        }
        if (i == dv7.n4) {
            this.k0.b0.invalidate();
            return;
        }
        if (i == dv7.I5) {
            b0(true);
            return;
        }
        if (i == dv7.e3) {
            uy n = xi7.s1(this.c2).O1().n();
            if (n == null || !n.a(this.c2, 1) || this.q1 == null) {
                return;
            }
            zv0 zv0Var = new zv0(this, (byte) 9);
            Context X = bm.X(getContext());
            if (X == null) {
                X = LaunchActivity.H1;
            }
            ((qkb) this.q1).h(new fa6(n.b(), this.c2, null, X, zv0Var));
            return;
        }
        if (i == dv7.l3) {
            TL_account.RequirementToContact P2 = xi7.s1(this.c2).P2(this.b1);
            boolean z2 = this.b1 >= 0 && !njc.h(this.c2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            if (this.f1 == z2 && this.h1 == gi3.j(P2)) {
                return;
            }
            this.f1 = z2;
            this.h1 = gi3.j(P2);
            W0(false);
            b0(true);
            return;
        }
        if (i == dv7.V) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.b1 == (-((TLRPC.ChatFull) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != dv7.H2) {
            if (i == dv7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (zkbVar == null || (sf6Var = zkbVar.B0) == null || sf6Var.j() != longValue) {
            return;
        }
        W0(false);
        bd8 bd8Var = this.B1;
        if (bd8Var != null) {
            bd8Var.Q(true);
            this.B1.F2(true);
            b0(true);
        }
        wc8 wc8Var = this.l0;
        if (wc8Var != null) {
            sf6 sf6Var2 = wc8Var.Q;
            if (wc8Var.I != (sf6Var2 != null ? sf6Var2.m() : 0L)) {
                wc8Var.e.O(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        dy1 dy1Var;
        Canvas canvas2;
        ho hoVar;
        ho hoVar2;
        d1();
        if (this.d1 && (hoVar2 = this.q0) != null) {
            hoVar2.setBounds(0, 0, getMeasuredWidth(), bm.M(40.0f));
        }
        if (this.d1 && (hoVar = this.r0) != null) {
            hoVar.setBounds(0, 0, getMeasuredWidth(), bm.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.U2;
        LinearLayout linearLayout = this.o0;
        jd8 jd8Var = this.d0;
        if (z) {
            float measuredWidth = (jd8Var.getMeasuredWidth() / 2.0f) + jd8Var.getX() + linearLayout.getX();
            float measuredHeight = (jd8Var.getMeasuredHeight() / 2.0f) + jd8Var.getY() + linearLayout.getY();
            int M = bm.M(24.0f);
            float f = M / 2.0f;
            float U1 = bm.U1(this.W2, measuredWidth - f, t63.g.getInterpolation(this.V2));
            float U12 = bm.U1(this.X2, measuredHeight - f, this.V2);
            int X1 = bm.X1(this.V2, this.Y2, M);
            if (this.P2) {
                qm qmVar = this.O2;
                if (qmVar != null) {
                    float f2 = X1;
                    qmVar.setBounds((int) U1, (int) U12, (int) (U1 + f2), (int) (U12 + f2));
                    this.O2.draw(canvas);
                }
            } else {
                float f3 = X1;
                ImageReceiver imageReceiver = this.N2;
                imageReceiver.i0(U1, U12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.Q2) {
            float measuredWidth2 = (jd8Var.getMeasuredWidth() / 2.0f) + jd8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (jd8Var.getMeasuredHeight() / 2.0f) + jd8Var.getY() + linearLayout.getY();
            int M2 = bm.M(120.0f);
            if (this.P2) {
                sm smVar = this.M2;
                if (smVar != null) {
                    float f4 = M2 / 2.0f;
                    smVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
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
        bd8 bd8Var = this.B1;
        if (bd8Var != null) {
            dy1 dy1Var2 = bd8Var.n2;
            dy1 dy1Var3 = bd8Var.o2;
            if (bd8Var.getAlpha() == 0.0f || (dy1Var = bd8Var.f1) == null || dy1Var.getParent() == null || bd8Var.f1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(bd8Var.f1.getX() + dy1Var2.getX() + dy1Var3.getX() + bd8Var.getX(), bd8Var.f1.getY() + dy1Var2.getY() + dy1Var3.getY() + bd8Var.getY());
            if (bd8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, bd8Var.getMeasuredWidth(), bd8Var.getMeasuredHeight(), (int) (bd8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            bd8Var.f1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        v45 v45Var;
        float M;
        if (view == this.D2) {
            canvas.save();
            canvas.clipRect(0.0f, this.D2.getY(), getMeasuredWidth(), this.D2.getY() + this.D2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        bd8 bd8Var = this.B1;
        Paint paint = this.N1;
        jd8 jd8Var = this.d0;
        ge8 ge8Var = this.X0;
        if (view == bd8Var) {
            float f = this.Q1;
            he8 he8Var = this.o1;
            if (f > 0.0f && !he8Var.f) {
                ge8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ge8Var.l);
            }
            RectF rectF = ge8Var.h;
            RectF rectF2 = ge8Var.i;
            RectF rectF3 = ge8Var.j;
            rectF.set(this.B1.getX(), this.B1.getY() + this.B1.getAnimatedTop() + bm.M(1.33f), this.B1.getX() + this.B1.getMeasuredWidth(), this.B1.getY() + this.B1.getMeasuredHeight());
            float M2 = bm.M(40.0f);
            if (he8Var.f) {
                M = bm.M(46.0f);
                M2 = bm.M(46.0f);
                tp7 tp7Var = this.A1;
                if (tp7Var != null && tp7Var.getVisibility() == 0) {
                    M2 += bm.M(46.0f);
                }
            } else {
                if (this.s2) {
                    M2 += bm.M(46.0f);
                }
                if (this.t2 && this.d1) {
                    M2 += bm.M(46.0f);
                }
                if (jd8Var != null && jd8Var.getVisibility() == 0) {
                    M2 = (M2 - bm.M(40.0f)) + jd8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(bm.M(10.0f) + M, ((this.B1.getY() + this.B1.getMeasuredHeight()) - bm.M(5.0f)) - bm.M(38.0f), (getMeasuredWidth() - bm.M(10.0f)) - M2, (this.B1.getY() + this.B1.getMeasuredHeight()) - bm.M(5.0f));
            this.B1.setTranslationX((1.0f - this.Q1) * M);
            this.B1.getEditField().setTranslationY(bh4.A(1.0f, this.Q1, -bm.M(2.0f), this.B1.getMeasuredHeight() > bm.M(50.0f) ? ((1.0f - this.Q1) * (this.B1.getMeasuredHeight() - bm.M(50.0f))) + 0.0f : 0.0f));
            float M3 = bm.M(50.0f) / 2.0f;
            bm.Y1(this.Q1, rectF2, ge8Var.h, rectF3);
            qm0 qm0Var = this.L1;
            if (qm0Var != null) {
                qm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                qm0Var.s(M3);
                qm0Var.setAlpha((int) ((1.0f - this.D3) * (1.0f - this.R1) * 255.0f * getHideInterfaceAlpha()));
                qm0Var.draw(canvas);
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
            if (bd8Var != null && bd8Var.U0(view)) {
                float M4 = bm.M(30.0f);
                RectF rectF4 = ge8Var.k;
                RectF rectF5 = ge8Var.k;
                rectF4.set(0.0f, view.getY() + bm.M(1.0f), getWidth(), bm.M(20.0f) + getHeight());
                this.A3.rewind();
                this.A3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.A3);
                qm0 qm0Var2 = this.M1;
                if (qm0Var2 != null) {
                    qm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    qm0Var2.t(M4, M4, M4, M4);
                    qm0Var2.setAlpha(dv7.d4);
                    qm0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.F1 || this.B1 == null) {
                if (view == this.R2) {
                    view.setTranslationY((this.o0.getY() + (jd8Var.getY() + (-(r2.getMeasuredHeight() - this.R2.getPaddingBottom())))) - bm.M(18.0f));
                } else {
                    od8 od8Var = this.C0;
                    if (view == od8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (v45Var = this.g3) != null && !v45Var.r) {
                        RecordingCanvas h = v45Var.h(getMeasuredWidth(), getMeasuredHeight());
                        h.drawColor(vo2.f(0.2f, -16777216, -1));
                        h.translate(od8Var.getX(), od8Var.getY());
                        view.draw(h);
                        v45Var.i();
                    }
                }
            } else {
                view.setTranslationY(((this.B1.getY() + this.B1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - bm.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.x1 != null || getContext() == null) {
            return;
        }
        cp2 cp2Var = new cp2(getContext(), this.h3);
        this.x1 = cp2Var;
        cp2Var.setOnClickListener(new qc8(this, (byte) 5));
        addView(this.x1, k1f.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        g83 g83Var = this.b0;
        bd8 bd8Var = new bd8(this, bm.X(getContext()), this, new yv0(g83Var, (byte) 4));
        this.B1 = bd8Var;
        jw3 editField = bd8Var.getEditField();
        editField.getClass();
        bw3 bw3Var = new bw3(editField, (byte) 0);
        editField.u0 = bw3Var;
        bw3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        bw3 bw3Var2 = new bw3(editField, (byte) 1);
        editField.v0 = bw3Var2;
        bw3Var2.b = 5;
        bw3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.B1.getEditField().setScaleX(0.0f);
        this.B1.setOverrideKeyboardAnimation(true);
        this.B1.setClipChildren(false);
        this.B1.setDelegate(new cd8(this));
        setDelegate(this.B1);
        bd8 bd8Var2 = this.B1;
        bd8Var2.i6 = false;
        bd8Var2.j6 = true;
        if (this.o1.f) {
            bd8Var2.F1(false, false, false);
        } else {
            bd8Var2.F1(true, true, false);
        }
        this.B1.updateColors();
        bd8 bd8Var3 = this.B1;
        bd8Var3.k6 = true;
        addView(bd8Var3, k1f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.n3 != null) {
            this.B1.F2(false);
        }
        this.B1.v3 = this.Z1;
        k40 k40Var = this.m2;
        ((ArrayList) k40Var.g).add(this.C0);
        ((ArrayList) k40Var.g).add(this);
        if (this.A0) {
            this.B1.i1();
        }
        b0(false);
        if (u0()) {
            this.B1.setVisibility(8);
        }
        f12 f12Var = new f12(getContext(), g83Var, this.h3, this.f3);
        this.C1 = f12Var;
        f12Var.setOnClickListener(new nc8(this, (byte) 2));
        addView(this.C1, k1f.e(57, dv7.W4, 85));
        this.C1.setVisibility(8);
        this.B1.setSideButtonsForAttach(this.C1);
        this.i0 = getChildCount();
    }

    public final void g0() {
        if (this.J1 != null) {
            return;
        }
        qgb qgbVar = new qgb(getContext(), this.b0);
        this.J1 = qgbVar;
        qgbVar.setOnClickListener(new qc8(this, (byte) 7));
        this.J1.setAlpha(0.0f);
        this.J1.setVisibility(8);
        addView(this.J1, k1f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        od8 od8Var = this.C0;
        Bitmap createBitmap = Bitmap.createBitmap(od8Var.getWidth(), od8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.j1;
    }

    public reb getStoriesController() {
        return xi7.s1(this.c2).O1();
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
        tp7 tp7Var = new tp7(getContext(), this.h3);
        this.A1 = tp7Var;
        tp7Var.setOnClickListener(new qc8(this, (byte) 9));
        tp7 tp7Var2 = this.A1;
        sf6 sf6Var = sf6.N;
        boolean z = true;
        tp7Var2.b(sf6Var != null && sf6Var.r(), false);
        tp7 tp7Var3 = this.A1;
        sf6 sf6Var2 = sf6.N;
        if (sf6Var2 != null && !sf6Var2.G) {
            z = false;
        }
        tp7Var3.a(z, false);
        addView(this.A1, k1f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.z1 != null || getContext() == null) {
            return;
        }
        this.y1 = new t28(getContext(), this.c2);
        u28 u28Var = new u28(getContext(), this.y1, this.h3);
        this.z1 = u28Var;
        u28Var.setOnClickListener(new qc8(this, (byte) 10));
        this.z1.setOnLongClickListener(new sc8(this, (byte) 1));
        addView(this.z1, k1f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.y1, k1f.d(dv7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        this.H1.setText(kh6.M0(this.e1 ? 2131744252 : 2131744080, null));
        TextView textView2 = new TextView(getContext());
        this.I1 = textView2;
        textView2.setTextColor(-1);
        this.I1.setTextSize(1, 12.0f);
        TextView textView3 = this.I1;
        int M = bm.M(40.0f);
        textView3.setBackground(nwb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.I1.setGravity(17);
        w7f.a(this.I1);
        this.I1.setText(kh6.M0(2131744079, null));
        this.I1.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        this.G1.addView(imageView, k1f.t(22, 22, 16, 12, 1, 4, 0));
        this.G1.addView(this.H1, k1f.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.G1.addView(this.I1, k1f.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.B1.addView(this.G1, k1f.d(-1, -1.0f, dv7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.B2 != null) {
            return;
        }
        ac acVar = new ac(getContext(), (byte) 29);
        this.B2 = acVar;
        acVar.setTextSize(1, 14.0f);
        this.B2.setTextColor(vo2.f(0.5f, -16777216, -1));
        this.B2.setGravity(19);
        this.B2.setText(kh6.M0(2131744078, null));
        addView(this.B2, k1f.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.w1 != null) {
            return;
        }
        jd8 jd8Var = new jd8(this, getContext(), (byte) 0);
        this.w1 = jd8Var;
        jd8Var.setClickable(true);
        addView(this.w1, k1f.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        k91 k91Var = new k91(this, getContext());
        this.f2 = k91Var;
        k91Var.setOnClickListener(new qc8(this, (byte) 8));
        this.w1.addView(this.f2, k1f.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        w02 w02Var = new w02((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.b2 = w02Var;
        w02Var.setAvatarsTextSize(bm.M(18.0f));
        this.w1.addView(this.b2, k1f.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.a2 = textView;
        textView.setTextSize(1, 14.0f);
        this.a2.setTextColor(-1);
        this.w1.addView(this.a2, k1f.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.X0.s);
        k91 k91Var2 = this.f2;
        int M = bm.M(15.0f);
        int o = vo2.o(-1, dv7.E1);
        k91Var2.setBackground(nwb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(nwb.N(vo2.o(-1, dv7.E1), -bm.M(2.0f), -bm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.o1.f) {
            return;
        }
        boolean p = njc.h(this.c2).p();
        g83 g83Var = this.b0;
        if (p) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, kh6.M0(2131744477, null), false, g83Var).setOnClickListener(new qc8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(vo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        xc8 xc8Var = new xc8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, kh6.M0(2131744477, null), false, g83Var);
        c.setOnClickListener(new qc8(this, (byte) 13));
        c.setIcon(xc8Var);
    }

    public final void n0() {
        if (this.A2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(kh6.M0(2131744040, null));
        int i = nwb.G6;
        g83 g83Var = this.b0;
        lxb.X(textView, i, g83Var);
        TextView textView2 = new TextView(getContext());
        w7f.a(textView2);
        textView2.setText(kh6.M0(2131754215, null));
        int i2 = nwb.Hi;
        lxb.X(textView2, i2, g83Var);
        textView2.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 15.0f);
        int M = bm.M(8.0f);
        int i3 = nwb.Di;
        int w0 = nwb.w0(i3, g83Var);
        int o = vo2.o(nwb.w0(i2, g83Var), 30);
        pg0 i0 = nwb.i0(M, M, M, M, w0, o, o);
        hxb M2 = lxb.M(i3);
        hxb g = lxb.g(i2, 30);
        textView2.setBackground(i0);
        lxb.j(textView2, i0, M2, g, g83Var);
        textView2.setOnClickListener(new qc8(this, (byte) 6));
        linearLayout.addView(textView, k1f.o(-1, -2));
        linearLayout.addView(textView2, k1f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, k1f.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.C0.addView(frameLayout);
        this.A2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.b0, getContext());
        String M0 = kh6.M0(u0() ? 2131751522 : 2131751445, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(u0() ? 2131751523 : 2131751446, null);
        alertDialog$Builder.j(kh6.M0(2131751556, null), new nc8(this, b));
        alertDialog$Builder.g(kh6.M0(2131752563, null), new mc8((byte) 1));
        ((qkb) this.q1).h(deVar);
        deVar.i();
    }

    @Override // hva, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A0 = true;
        this.E0.I();
        this.G0.I();
        this.F0.I();
        this.L2.I();
        this.N2.I();
        bd8 bd8Var = this.B1;
        if (bd8Var != null) {
            bd8Var.i1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H0;
            if (i >= arrayList.size()) {
                dv7.f(this.c2).b(this, dv7.V);
                dv7.f(this.c2).b(this, dv7.H2);
                dv7.f(this.c2).b(this, dv7.A5);
                dv7.f(this.c2).b(this, dv7.p3);
                dv7.f(this.c2).b(this, dv7.C5);
                dv7.f(this.c2).b(this, dv7.I5);
                dv7.f(this.c2).b(this, dv7.e3);
                dv7.f(this.c2).b(this, dv7.l3);
                dv7.f(this.c2).b(this, dv7.E);
                dv7.e().b(this, dv7.n4);
                return;
            }
            ((wb9) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // hva, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A0 = false;
        this.E0.K();
        this.G0.K();
        this.F0.K();
        this.L2.K();
        this.N2.K();
        bd8 bd8Var = this.B1;
        if (bd8Var != null) {
            bd8Var.h1();
        }
        qm qmVar = this.O2;
        if (qmVar != null) {
            qmVar.o(this);
            this.O2 = null;
        }
        sm smVar = this.M2;
        if (smVar != null) {
            smVar.d(this);
            this.M2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H0;
            if (i >= arrayList.size()) {
                dv7.f(this.c2).n(this, dv7.V);
                dv7.f(this.c2).n(this, dv7.H2);
                dv7.f(this.c2).n(this, dv7.A5);
                dv7.f(this.c2).n(this, dv7.p3);
                dv7.f(this.c2).n(this, dv7.C5);
                dv7.f(this.c2).n(this, dv7.I5);
                dv7.f(this.c2).n(this, dv7.e3);
                dv7.f(this.c2).n(this, dv7.l3);
                dv7.f(this.c2).n(this, dv7.E);
                dv7.e().n(this, dv7.n4);
                return;
            }
            ((wb9) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // hva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.X0.d.setBounds(0, 0, getMeasuredWidth(), bm.M(72.0f));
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
        nc9 nc9Var;
        dd8 dd8Var;
        zkb zkbVar = this.j0;
        if (zkbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = bm.m;
        }
        byte b = 0;
        if (this.k1 && this.z2 == null) {
            this.Y1 = ((qkb) this.q1).d.q0;
        } else {
            this.Y1 = 0;
        }
        int size = zkbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.Y1;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.Y1 < bm.M(20.0f)) {
            this.Y1 = 0;
        }
        int i3 = this.Y1;
        nc9 nc9Var2 = this.R2;
        if (nc9Var2 == null || nc9Var2.getReactionsWindow() == null || this.R2.getReactionsWindow().r) {
            bd8 bd8Var = this.B1;
            if (bd8Var != null && (bd8Var.T0() || this.B1.Z3)) {
                int measuredHeight = this.B1.getEmojiView().getMeasuredHeight();
                bd8 bd8Var2 = this.B1;
                if (measuredHeight == 0) {
                    i3 = bd8Var2.getEmojiPadding();
                } else if (bd8Var2.o4) {
                    bd8Var2.R();
                    i3 = this.B1.getStickersExpandedHeight();
                } else {
                    i3 = bd8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.R2.getReactionsWindow().c.animate().translationY(-this.Y1).setDuration(250L).setInterpolator(kb.w).start();
            i3 = 0;
        }
        boolean z2 = this.V1;
        int i4 = this.O1;
        fe8 fe8Var = this.O0;
        byte b2 = 1;
        if (i4 != i3) {
            this.V1 = false;
            he8 he8Var = this.o1;
            if (i3 <= 0 || !this.k1) {
                f = 8.0f;
                bd8 bd8Var3 = this.B1;
                if (bd8Var3 != null) {
                    zkb.N(this.b1, he8Var.a, bd8Var3.getEditText());
                }
            } else {
                this.V1 = true;
                this.I2 = false;
                this.T1 = i3;
                if (this.F1 == null) {
                    f = 8.0f;
                    nc9 nc9Var3 = new nc9(1, this.c2, new yv0(this.b0, (byte) 6), getContext(), LaunchActivity.Q());
                    this.F1 = nc9Var3;
                    nc9Var3.setHint(kh6.M0(this.e1 ? 2131744253 : 2131744090, null));
                    nc9 nc9Var4 = this.F1;
                    nc9Var4.O0 = true;
                    addView(nc9Var4, this.i0, k1f.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.F1.setDelegate(new ld8(this));
                    this.F1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.F1.setFragment(LaunchActivity.Q());
                this.F1.setHint(kh6.M0(this.e1 ? 2131744253 : 2131744090, null));
                xc9 xc9Var = xc9.B;
                if (xc9Var != null) {
                    xc9Var.l = true;
                }
                xc9 xc9Var2 = xc9.C;
                if (xc9Var2 != null) {
                    xc9Var2.l = true;
                }
            }
            bd8 bd8Var4 = this.B1;
            if (bd8Var4 != null) {
                bd8Var4.a2(he8Var.f && !p0(true) && this.V1, true);
            }
            if (this.V1 && (dd8Var = this.D2) != null) {
                dd8Var.setVisibility(0);
            }
            if (!this.V1 && (nc9Var = this.F1) != null) {
                nc9Var.k();
            }
            fe8Var.setEnabled(!this.V1);
            if (this.B1 != null) {
                bm.W3(null, !this.V1, 0.1f, true, true);
            }
            if (this.k1 && this.V1) {
                zkb zkbVar2 = ((qkb) this.q1).d;
                if (!zkbVar2.y) {
                    zkbVar2.y = true;
                    zkbVar2.U();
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
            ofFloat.addUpdateListener(new tc8(this, b));
            this.P1.addListener(new zc8(this, b2));
            boolean z3 = this.V1;
            ValueAnimator valueAnimator2 = this.P1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.P1.setInterpolator(kb.w);
                zkbVar.h();
            } else {
                valueAnimator2.setDuration(500L);
                this.P1.setInterpolator(t63.h);
            }
            this.P1.start();
            boolean z4 = this.V1;
            if (z4 != z2) {
                if (z4) {
                    dq dqVar = this.p1;
                    Canvas canvas = (Canvas) dqVar.b;
                    Bitmap bitmap = (Bitmap) dqVar.c;
                    q0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (bm.B(bm.J0(bitmap)) < 0.15f) {
                        canvas.drawColor(vo2.o(-1, dv7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (he8Var.f) {
                        yl5 yl5Var = this.D1;
                        if (yl5Var != null) {
                            if (!yl5Var.W) {
                                removeView(yl5Var);
                            }
                        }
                        if (!p0(true) && xi7.e1().getInt("taptostoryhighlighthint", 0) < 3) {
                            xi7.e1().edit().putInt("taptostoryhighlighthint", xi7.e1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            yl5 yl5Var2 = new yl5(getContext(), 3);
                            this.D1 = yl5Var2;
                            yl5Var2.u(kh6.M0(2131748548, null));
                            this.D1.setPadding(bm.M(f), 0, bm.M(f), 0);
                            yl5 yl5Var3 = this.D1;
                            yl5Var3.L = Layout.Alignment.ALIGN_OPPOSITE;
                            yl5Var3.r0 = new y38(this, yl5Var2, (byte) 17);
                            addView(yl5Var3, k1f.e(-1, 100, 87));
                            this.D1.w();
                            d1();
                        }
                    }
                } else {
                    bd8 bd8Var5 = this.B1;
                    if (bd8Var5 != null) {
                        bd8Var5.getEditField().clearFocus();
                    }
                    yl5 yl5Var4 = this.D1;
                    if (yl5Var4 != null) {
                        yl5Var4.f(true);
                    }
                }
                this.U1 = true;
            } else {
                this.U1 = false;
            }
        } else {
            f = 8.0f;
        }
        bd8 bd8Var6 = this.B1;
        if (bd8Var6 != null && bd8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.B1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        od8 od8Var = this.C0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) od8Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > bm.M(64.0f);
        this.X1 = z5;
        int M2 = (size - ((z5 ? bm.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.X1) {
            this.k2 = (((-M2) + size) - size2) - bm.M(64.0f);
        } else {
            this.k2 = ((-M2) + size) - size2;
        }
        if (this.X1 != this.W1) {
            od8Var.setLayoutParams(layoutParams2);
        }
        jd8 jd8Var = this.w1;
        if (jd8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) jd8Var.getLayoutParams();
            if (this.X1) {
                layoutParams3.topMargin = bm.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - bm.M(48.0f);
            }
        }
        ac acVar = this.B2;
        if (acVar != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) acVar.getLayoutParams();
            boolean z6 = this.X1;
            ac acVar2 = this.B2;
            if (z6) {
                c = 0;
                acVar2.setTextColor(vo2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = bm.M(12.0f) + M2 + size2;
                rVar = this.j2;
                if (rVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) rVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = op9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = bm.M(64.0f) + i3;
                    }
                }
                z = this.X1;
                sd8 sd8Var = this.k0;
                LinearLayout linearLayout = this.o0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - bm.M(12.0f)) - bm.M(40.0f);
                    int M3 = this.c1 ? bm.M(40.0f) : bm.M(56.0f);
                    ((FrameLayout.LayoutParams) sd8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.W1 != this.X1) {
                        sd8Var.setLayoutParams((FrameLayout.LayoutParams) sd8Var.getLayoutParams());
                    }
                    sd8Var.u0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = bm.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) sd8Var.getLayoutParams()).bottomMargin = bm.M(f);
                    if (this.W1 != this.X1) {
                        sd8Var.setLayoutParams((FrameLayout.LayoutParams) sd8Var.getLayoutParams());
                    }
                    sd8Var.u0 = bm.M(f);
                }
                this.v2 = true;
                M = bm.M(48.0f);
                if (this.c0.getVisibility() == 0) {
                    M += bm.M(60.0f);
                }
                if (this.V.getVisibility() == 0) {
                    M += bm.M(40.0f);
                }
                ng0 ng0Var = fe8Var.b;
                TextView[] textViewArr = fe8Var.c;
                layoutParams = (FrameLayout.LayoutParams) ng0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    fe8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.W1 = this.X1;
            }
            acVar2.setTextColor(vo2.o(-1, dv7.U2));
            layoutParams4.topMargin = ((M2 + size2) - bm.M(12.0f)) - bm.M(40.0f);
        }
        c = 0;
        rVar = this.j2;
        if (rVar != null) {
        }
        z = this.X1;
        sd8 sd8Var2 = this.k0;
        LinearLayout linearLayout2 = this.o0;
        if (z) {
        }
        this.v2 = true;
        M = bm.M(48.0f);
        if (this.c0.getVisibility() == 0) {
        }
        if (this.V.getVisibility() == 0) {
        }
        ng0 ng0Var2 = fe8Var.b;
        TextView[] textViewArr2 = fe8Var.c;
        layoutParams = (FrameLayout.LayoutParams) ng0Var2.getLayoutParams();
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
        sf6 sf6Var;
        TLRPC.Peer l;
        long e = njc.h(this.c2).e();
        long j = this.b1;
        zkb zkbVar = this.j0;
        if (j >= 0) {
            if (zkbVar == null || (sf6Var = zkbVar.B0) == null || !sf6Var.o()) {
                return false;
            }
            return !z || (l = zkbVar.B0.l()) == null || this.b1 == gi3.n(l) || gi3.n(l) == e || this.b1 == e;
        }
        sf6 sf6Var2 = zkbVar.B0;
        if (sf6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = sf6Var2.l();
        TLRPC.Chat M0 = xi7.s1(this.c2).M0(Long.valueOf(-this.b1));
        if (zkbVar.B0.o() || we2.w(14, M0)) {
            return l2 == null || this.b1 == gi3.n(l2) || gi3.n(l2) == njc.h(this.c2).e();
        }
        return false;
    }

    public final void q0(Canvas canvas, int i, int i2) {
        k40 k40Var = this.m2;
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
        od8 od8Var = this.C0;
        canvas.scale(i / od8Var.getMeasuredWidth(), i2 / od8Var.getMeasuredHeight());
        this.E0.h(canvas, null);
        canvas.restore();
    }

    public final void r0(iib iibVar, TL_stories.StoryItem storyItem) {
        ee8 ee8Var = this.q1;
        kib kibVar = new kib(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.b0);
        kibVar.M0(iibVar);
        ts1 ts1Var = kibVar.h1;
        if (ts1Var != null) {
            for (View view : ts1Var.getViewPages()) {
                if (view instanceof fib) {
                    ((fib) view).f(false);
                }
            }
        }
        kibVar.G0(true);
        kibVar.J1 = new ns6(this, storyItem, (byte) 27);
        ((qkb) ee8Var).h(kibVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.F1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        yl5 yl5Var;
        k40 k40Var;
        gy gyVar;
        if (viewGroup != null) {
            yl5 yl5Var2 = this.f0;
            if ((yl5Var2 == null || !yl5Var2.W) && ((yl5Var = this.g0) == null || !yl5Var.W)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        sd8 sd8Var = this.k0;
                        if (childAt == sd8Var) {
                            Rect rect = bm.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                tfb tfbVar = sd8Var.b0;
                                if (tfbVar.x == 1.0f && !sd8Var.s0) {
                                    if (top > tfbVar.getTranslationY() + (sd8Var.r0.getTop() - sd8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = bm.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.C0 || (k40Var = this.m2) == null || (gyVar = (gy) k40Var.e) == null || !s0(gyVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            md8 md8Var = this.J0;
                            if (childAt == md8Var && md8Var.b == null && (f < bm.M(60.0f) || f > viewGroup.getMeasuredWidth() - bm.M(60.0f))) {
                                Matrix matrix = md8Var.e;
                                float[] fArr = md8Var.f;
                                for (int i2 = 0; i2 < md8Var.getChildCount(); i2++) {
                                    View childAt2 = md8Var.getChildAt(i2);
                                    if (childAt2 != md8Var.d && (childAt2 instanceof oib)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                wc8 wc8Var = this.l0;
                                if (childAt == wc8Var) {
                                    dxb dxbVar = wc8Var.f;
                                    cv cvVar = wc8Var.c;
                                    dxb dxbVar2 = wc8Var.f;
                                    dxbVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - wc8Var.getX()) - dxbVar2.getX()), (int) ((f2 - wc8Var.getY()) - dxbVar2.getY()))) {
                                        if (wc8Var.g0) {
                                            continue;
                                        } else if (!this.V1) {
                                            if (f2 <= wc8Var.r() + wc8Var.getY() && cvVar.F(f, (f2 - wc8Var.getY()) - cvVar.getY()) == null) {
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
                                            bd8 bd8Var = this.B1;
                                            if (bd8Var != null && childAt == bd8Var.getRecordCircle()) {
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
        this.s1 = xi7.s1(i).g0;
        this.K0.b = i;
        nc9 nc9Var = this.F1;
        if (nc9Var != null) {
            nc9Var.setCurrentAccount(i);
            this.F1.m(null, null, true);
        }
        nc9 nc9Var2 = this.R2;
        if (nc9Var2 != null) {
            nc9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(ee8 ee8Var) {
        this.q1 = ee8Var;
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
                va7 va7Var = this.v3;
                if (z) {
                    bm.r(va7Var);
                    bm.g3(va7Var, 250L);
                } else {
                    bm.r(va7Var);
                    zkb zkbVar = ((qkb) this.q1).d;
                    zkbVar.l1 = true;
                    zkbVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.r1 != z) {
            this.r1 = z;
            hm hmVar = this.E0;
            if (z) {
                hmVar.x0();
                hmVar.u0 = false;
            } else {
                hmVar.w0(false);
                hmVar.u0 = true;
            }
            this.x0 = 0L;
            this.C0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        od8 od8Var = this.C0;
        float x2 = view.getX() + od8Var.getX() + x;
        float y = view.getY() + od8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        keb kebVar;
        zkb zkbVar = this.j0;
        return (zkbVar == null || (kebVar = zkbVar.O0) == null || kebVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        TLRPC.User X1;
        return u0() && (X1 = xi7.s1(this.c2).X1(Long.valueOf(this.j0.O0.d))) != null && X1.bot && X1.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.D3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-bm.M(8.0f)) * this.D3;
        fe8 fe8Var = this.O0;
        fe8Var.setTranslationY(f);
        fe8Var.setAlpha(1.0f - this.D3);
        float f2 = (-bm.M(8.0f)) * this.D3;
        ImageView imageView = this.T;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.D3);
        float f3 = (-bm.M(8.0f)) * this.D3;
        ImageView imageView2 = this.U;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.D3);
        float f4 = (-bm.M(8.0f)) * this.D3;
        b6 b6Var = this.V;
        b6Var.setTranslationY(f4);
        b6Var.setAlpha((1.0f - this.D3) * this.E2);
        jd8 jd8Var = this.w1;
        if (jd8Var != null) {
            jd8Var.setTranslationY(bm.M(8.0f) * this.D3);
            this.w1.setAlpha(1.0f - this.D3);
        }
        lib libVar = this.c0;
        if (libVar != null) {
            libVar.setTranslationY((-bm.M(8.0f)) * this.D3);
            libVar.setAlpha(1.0f - this.D3);
        }
        this.k0.setAlpha(1.0f - this.D3);
        ee8 ee8Var = this.q1;
        float f5 = ee8Var == null ? 0.0f : ((qkb) ee8Var).d.W;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        jd8 jd8Var2 = this.d0;
        if (jd8Var2 != null) {
            jd8Var2.setAlpha((1.0f - this.D3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.n0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.D3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        jd8 jd8Var3 = this.p0;
        if (jd8Var3 != null) {
            jd8Var3.setAlpha((1.0f - this.D3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        bd8 bd8Var = this.B1;
        if (bd8Var != null) {
            bd8Var.setAlpha(1.0f - this.D3);
            invalidate();
        }
        this.C0.invalidate();
    }

    public final void y0(bd9 bd9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        he8 he8Var = this.o1;
        TL_stories.StoryItem storyItem = he8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && bd9Var == null) {
            V();
            this.s1.i0(this.b1, he8Var.a, null);
        } else if (bd9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) dy6.d0(this.c2).r.get("❤");
            if (tL_availableReaction != null) {
                this.P2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = xc9.a();
                ws5 b = ws5.b(document);
                ImageReceiver imageReceiver = this.L2;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                this.Q2 = true;
                this.s1.i0(this.b1, he8Var.a, bd9.c(tL_availableReaction));
            }
        } else {
            V();
            this.s1.i0(this.b1, he8Var.a, bd9Var);
        }
        TL_stories.StoryItem storyItem2 = he8Var.a;
        jd8 jd8Var = this.d0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.e0.setReaction(null);
            jd8Var.setContentDescription(kh6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.e0.setReaction(bd9.d(reaction));
            jd8Var.setContentDescription(kh6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.d1 && z2) {
            TL_stories.StoryItem storyItem3 = he8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = he8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = he8Var.a;
        ed9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        sf6 sf6Var;
        if (this.n3 == null) {
            zkb zkbVar = this.j0;
            if (zkbVar != null && (sf6Var = zkbVar.B0) != null) {
                if (sf6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = xi7.s1(this.c2).L1(this.b1, true);
            this.n3 = L1;
            bd8 bd8Var = this.B1;
            if (bd8Var == null || L1 == null) {
                return;
            }
            bd8Var.F2(true);
        }
    }
}
