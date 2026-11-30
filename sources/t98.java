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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class t98 extends rqa implements hq7 {
    public static final /* synthetic */ int U3 = 0;
    public final d98 A0;
    public boolean A1;
    public int A2;
    public long A3;
    public final h88 B0;
    public int B1;
    public boolean B2;
    public long B3;
    public final View C0;
    public int C1;
    public final c30 C2;
    public boolean C3;
    public final ImageView D0;
    public int D1;
    public final pn D2;
    public TLRPC.TL_channels_sendAsPeers D3;
    public final LinearLayout E0;
    public final s98 E1;
    public final mm E2;
    public final a88 E3;
    public final u88 F0;
    public final ep F1;
    public final mm F2;
    public int F3;
    public hn G0;
    public p98 G1;
    public float G2;
    public final a88 G3;
    public hn H0;
    public boolean H1;
    public long H2;
    public final ArrayList H3;
    public mm I0;
    public z9b I1;
    public boolean I2;
    public final ArrayList I3;
    public mm J0;
    public boolean J1;
    public boolean J2;
    public boolean J3;
    public boolean K0;
    public boolean K1;
    public boolean K2;
    public boolean K3;
    public boolean L0;
    public boolean L1;
    public boolean L2;
    public final wk7 L3;
    public long M0;
    public u88 M1;
    public oi5 M2;
    public final mm M3;
    public long N0;
    public nn2 N1;
    public final nh8 N2;
    public final mm N3;
    public boolean O0;
    public ey7 O1;
    public boolean O2;
    public final mm O3;
    public boolean P0;
    public fy7 P1;
    public s88 P2;
    public float P3;
    public boolean Q0;
    public fm7 Q1;
    public FrameLayout Q2;
    private final Path Q3;
    public boolean R0;
    public m88 R1;
    public xb R2;
    public boolean R3;
    public final z88 S0;
    public yz1 S1;
    public boolean S2;
    public ValueAnimator S3;
    public final FrameLayout T0;
    public ni5 T1;
    public o88 T2;
    public float T3;
    public final nl U0;
    public ValueAnimator U1;
    public float U2;
    public final ImageReceiver V0;
    public w79 V1;
    public boolean V2;
    public final ImageReceiver W0;
    public LinearLayout W1;
    public boolean W2;
    public final ArrayList X0;
    public TextView X1;
    public boolean X2;
    public Runnable Y0;
    public TextView Y1;
    public boolean Y2;
    public final x88 Z0;
    public acb Z1;
    public boolean Z2;
    public final fw3 a1;
    public ViewPropertyAnimator a2;
    public boolean a3;
    public y6a b1;
    public final jl0 b2;
    public final ImageReceiver b3;
    public float c1;
    public final jl0 c2;
    public yl c3;
    public final rb0 d1;
    public final Paint d2;
    public final ImageReceiver d3;
    public final q98 e1;
    public int e2;
    public wl e3;
    public final bcb f1;
    public ValueAnimator f2;
    public boolean f3;
    public npf g1;
    public float g2;
    public boolean g3;
    public int h1;
    public float h2;
    public w79 h3;
    public a8 i1;
    public float i2;
    public boolean i3;
    public o98 j1;
    public int j2;
    public float j3;
    public TL_stories.PeerStories k1;
    public boolean k2;
    public boolean k3;
    public final ArrayList l1;
    public boolean l2;
    public float l3;
    public final ImageView m0;
    public final ArrayList m1;
    public boolean m2;
    public int m3;
    public final ImageView n0;
    public final r98 n1;
    public boolean n2;
    public int n3;
    public final b6 o0;
    public final tq9 o1;
    public int o2;
    public int o3;
    public final s59 p0;
    public ArrayList p1;
    public final int p2;
    public a88 p3;
    public final ImageView q0;
    public int q1;
    public TextView q2;
    public float q3;
    public final j63 r0;
    public long r1;
    public pz1 r2;
    public boolean r3;
    public final vdb s0;
    public boolean s1;
    public int s2;
    public wz6 s3;
    public final u88 t0;
    public boolean t1;
    public int t2;
    public a8 t3;
    public dab u0;
    public boolean u1;
    public boolean u2;
    public a8 u3;
    public ni5 v0;
    public boolean v1;
    public b81 v2;
    public final ll0 v3;
    public ni5 w0;
    public boolean w1;
    public boolean w2;
    public final j15 w3;
    public ni5 x0;
    public long x1;
    public float x2;
    public final cl0 x3;
    public int y0;
    public final float y1;
    public g41 y2;
    public TL_stories.TL_premium_boostsStatus y3;
    public final jgb z0;
    public int z1;
    public r z2;
    public yg1 z3;

    /* JADX WARN: Multi-variable type inference failed */
    public t98(Context context, final jgb jgbVar, r98 r98Var, j63 j63Var) {
        super(context, null);
        this.R0 = true;
        this.X0 = new ArrayList();
        this.h1 = -5;
        this.y1 = 1.0f;
        s98 s98Var = new s98(this);
        this.E1 = s98Var;
        this.g2 = -1.0f;
        this.h2 = -1.0f;
        this.i2 = -1.0f;
        this.p2 = ConnectionsManager.generateClassGuid();
        this.E2 = new mm(this);
        this.F2 = new mm(this);
        nh8 nh8Var = new nh8();
        this.N2 = nh8Var;
        this.U2 = 1.0f;
        this.E3 = new a88(this, (byte) 0);
        this.G3 = new a88(this, (byte) 1);
        this.H3 = new ArrayList();
        this.I3 = new ArrayList();
        this.L3 = new wk7(this, (byte) 6);
        this.M3 = new mm(this);
        this.N3 = new mm(this);
        this.O3 = new mm(this);
        this.Q3 = new Path();
        nh8Var.E = new zh4((Object) this, (byte) 22);
        c30 c30Var = new c30();
        c30Var.g = new ArrayList();
        this.C2 = c30Var;
        this.D2 = new pn((int[]) null);
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        nl nlVar = new nl(this, (byte) 5);
        this.U0 = nlVar;
        nlVar.B0 = false;
        nlVar.A1 = true;
        nlVar.y = true;
        nlVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b3 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.d3 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.V0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.W0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        nlVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.d1 = new rb0((trb) null);
        this.z0 = jgbVar;
        this.n1 = r98Var;
        this.F1 = r98Var.g;
        this.I1 = ef7.s1(wec.t0).O1();
        r98Var.l.setColor(-16777216);
        this.d2 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.r0 = j63Var;
        setClipChildren(false);
        x88 x88Var = new x88(this, context, this.S0, j63Var, jgbVar);
        this.Z0 = x88Var;
        cl0 cl0Var = new cl0(j63Var, xrb.Je, 0.8f);
        this.x3 = cl0Var;
        g15 g15Var = new g15();
        g15Var.a(fn2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !qia.e()) {
            this.w3 = null;
        } else {
            j15 j15Var = new j15(g15Var);
            this.w3 = j15Var;
            j15Var.l(hl.M(8.0f));
            g15Var = j15Var;
        }
        xmc xmcVar = new xmc(this);
        ll0 ll0Var = new ll0(g15Var, g15Var, g15Var);
        ll0Var.h = xmcVar;
        ll0Var.i = this;
        this.v3 = ll0Var;
        this.b2 = ll0Var.c(this, cl0Var, false);
        jl0 c = ll0Var.c(this, cl0Var, false);
        this.c2 = c;
        c.v(hl.M(32.0f));
        z88 z88Var = new z88(this, context, r98Var, jgbVar);
        this.S0 = z88Var;
        z88Var.setClipChildren(false);
        this.a1 = new fw3(this.s2, z88Var);
        z88Var.addView(x88Var, rwe.c(-1.0f, -1));
        d98 d98Var = new d98(this, getContext(), jgbVar.E, jgbVar, j63Var);
        this.A0 = d98Var;
        d98Var.b0.setOnClickListener(new b88(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setImageDrawable(r98Var.m);
        int M = hl.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new b88(this, (byte) 2));
        imageView.setContentDescription(xd6.M0(2131745179, null));
        c3f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(r98Var.n);
        imageView2.setPadding(M, M, M, M);
        u88 u88Var = new u88(this, getContext(), (byte) 1);
        this.F0 = u88Var;
        hn hnVar = this.H0;
        if (hnVar != null) {
            hnVar.setCallback(u88Var);
        }
        u88Var.setWillNotDraw(false);
        u88Var.setOnClickListener(new b88(this, (byte) 3));
        u88 u88Var2 = new u88(this, getContext(), (byte) 2);
        this.t0 = u88Var2;
        hn hnVar2 = this.G0;
        if (hnVar2 != null) {
            hnVar2.setCallback(u88Var2);
        }
        u88Var2.setWillNotDraw(false);
        byte b = 4;
        u88Var2.setOnClickListener(new b88(this, b));
        u88Var2.setOnLongClickListener(new v0(this, jgbVar, b));
        dab dabVar = new dab(context, r98Var);
        this.u0 = dabVar;
        dabVar.setPadding(M, M, M, M);
        u88Var2.addView(this.u0, rwe.e(40, 40, 3));
        u88Var.addView(imageView2, rwe.e(40, 40, 3));
        c3f.b(u88Var2, 0.3f, 5.0f);
        c3f.b(u88Var, 0.3f, 5.0f);
        final byte b2 = 1;
        nlVar.A1 = true;
        nlVar.p0(z88Var);
        tq9 tq9Var = new tq9(10);
        this.o1 = tq9Var;
        z88Var.setOutlineProvider(tq9Var);
        z88Var.setClipToOutline(true);
        addView(z88Var);
        q98 q98Var = new q98(context, s98Var);
        this.e1 = q98Var;
        q98Var.setOnClickListener(new View.OnClickListener(this) { // from class: c88
            public final /* synthetic */ t98 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                jgb jgbVar2 = jgbVar;
                t98 t98Var = this.b;
                switch (b3) {
                    case 0:
                        if (!t98Var.E1.h()) {
                            t98Var.X0(true);
                            break;
                        } else {
                            jgbVar2.T();
                            if (!jgb.D1) {
                                ef7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            t98Var.o0.setContentDescription(xd6.M0(!jgb.D1 ? 2131748060 : 2131743496, null));
                            break;
                        }
                    default:
                        long j = wec.h(t98Var.s2).n;
                        long j2 = t98Var.r1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                jgbVar2.L(cv1.fa(j2));
                                break;
                            } else {
                                jgbVar2.L(ProfileActivity.P2(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = uv6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", t98Var.r1);
                            jgbVar2.L(new lo6(j3, null));
                            break;
                        }
                }
            }
        });
        z88Var.addView(q98Var, rwe.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.E0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, rwe.r(40, 40, 5));
        linearLayout.addView(u88Var, rwe.r(40, 40, 5));
        linearLayout.addView(u88Var2, rwe.r(40, 40, 5));
        addView(linearLayout, rwe.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageDrawable(r98Var.q);
        imageView3.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        imageView3.setBackground(xrb.f0(-1, 1, -1));
        imageView3.setContentDescription(xd6.M0(2131754834, null));
        z88Var.addView(imageView3, rwe.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.n0 = imageView4;
        imageView4.setImageDrawable(r98Var.r);
        imageView4.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        imageView4.setBackground(xrb.f0(-1, 1, -1));
        imageView4.setContentDescription(xd6.M0(2131754803, null));
        z88Var.addView(imageView4, rwe.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new tt7(jgbVar, (byte) 8));
        imageView3.setOnClickListener(new nh(this, j63Var, jgbVar, context, r98Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.o0 = b6Var;
        z88Var.addView(b6Var, rwe.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        s59 s59Var = new s59(context);
        this.p0 = s59Var;
        s59Var.setPadding(hl.M(6.0f), hl.M(6.0f), hl.M(6.0f), hl.M(6.0f));
        b6Var.addView(s59Var);
        ImageView imageView5 = new ImageView(context);
        this.q0 = imageView5;
        imageView5.setPadding(hl.M(6.0f), hl.M(6.0f), hl.M(6.0f), hl.M(6.0f));
        imageView5.setImageDrawable(r98Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        vdb vdbVar = new vdb(context);
        this.s0 = vdbVar;
        vdbVar.setOnClickListener(new b88(this, (byte) 0));
        z88Var.addView(vdbVar, rwe.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b3 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: c88
            public final /* synthetic */ t98 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                jgb jgbVar2 = jgbVar;
                t98 t98Var = this.b;
                switch (b32) {
                    case 0:
                        if (!t98Var.E1.h()) {
                            t98Var.X0(true);
                            break;
                        } else {
                            jgbVar2.T();
                            if (!jgb.D1) {
                                ef7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            t98Var.o0.setContentDescription(xd6.M0(!jgb.D1 ? 2131748060 : 2131743496, null));
                            break;
                        }
                    default:
                        long j = wec.h(t98Var.s2).n;
                        long j2 = t98Var.r1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                jgbVar2.L(cv1.fa(j2));
                                break;
                            } else {
                                jgbVar2.L(ProfileActivity.P2(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = uv6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", t98Var.r1);
                            jgbVar2.L(new lo6(j3, null));
                            break;
                        }
                }
            }
        });
        this.f1 = new bcb(this, r98Var);
        z88Var.addView(d98Var, rwe.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.C0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        h88 h88Var = new h88(this, context, jgbVar, jgbVar.w, view, frameLayout, jgbVar);
        this.B0 = h88Var;
        z88Var.addView(view, rwe.e(-1, lq7.d3, 87));
        z88Var.addView(h88Var, rwe.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        z88Var.addView(frameLayout, rwe.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = hl.M(20.0f);
        int o = fn2.o(-1, 100);
        b6Var.setBackground(xrb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = hl.M(20.0f);
        int o2 = fn2.o(-1, 100);
        imageView3.setBackground(xrb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = hl.M(20.0f);
        int o3 = fn2.o(-1, 100);
        imageView4.setBackground(xrb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = hl.M(20.0f);
        int o4 = fn2.o(-1, 100);
        imageView.setBackground(xrb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = hl.M(20.0f);
        int o5 = fn2.o(-1, 100);
        u88Var2.setBackground(xrb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = hl.M(20.0f);
        int o6 = fn2.o(-1, 100);
        u88Var.setBackground(xrb.i0(M7, M7, M7, M7, 0, o6, o6));
        hqb hqbVar = d98Var.W;
        View m = hqbVar.m(context);
        hl.C2(m);
        addView(m);
        hqbVar.D = new wr1(this, (byte) 2);
        hqbVar.Q(this);
    }

    public static void Q0(y9b y9bVar, ImageReceiver imageReceiver, String str) {
        if (y9bVar.s) {
            imageReceiver.Y(null, null, mp5.g(y9bVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(mp5.g(y9bVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.s2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.E2.c;
        y7a y7aVar = this.z0.x;
        return (1.0f - (y7aVar == null ? 0.0f : y7aVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        jgb jgbVar;
        if (!this.E1.f || (jgbVar = this.z0) == null || jgbVar.B0 == null || v0(true)) {
            return 0L;
        }
        return jgbVar.B0.m();
    }

    public final boolean A0() {
        s9b s9bVar;
        jgb jgbVar = this.z0;
        return (jgbVar == null || (s9bVar = jgbVar.O0) == null || s9bVar.e != 4) ? false : true;
    }

    public final boolean B0() {
        TLRPC.User X1;
        return A0() && (X1 = ef7.s1(this.s2).X1(Long.valueOf(this.z0.O0.d))) != null && X1.bot && X1.bot_can_edit;
    }

    public abstract boolean C0();

    public final void D0(ValueAnimator valueAnimator) {
        this.T3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-hl.M(8.0f)) * this.T3;
        q98 q98Var = this.e1;
        q98Var.setTranslationY(f);
        q98Var.setAlpha(1.0f - this.T3);
        float f2 = (-hl.M(8.0f)) * this.T3;
        ImageView imageView = this.m0;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.T3);
        float f3 = (-hl.M(8.0f)) * this.T3;
        ImageView imageView2 = this.n0;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.T3);
        float f4 = (-hl.M(8.0f)) * this.T3;
        b6 b6Var = this.o0;
        b6Var.setTranslationY(f4);
        b6Var.setAlpha((1.0f - this.T3) * this.U2);
        u88 u88Var = this.M1;
        if (u88Var != null) {
            u88Var.setTranslationY(hl.M(8.0f) * this.T3);
            this.M1.setAlpha(1.0f - this.T3);
        }
        vdb vdbVar = this.s0;
        if (vdbVar != null) {
            vdbVar.setTranslationY((-hl.M(8.0f)) * this.T3);
            vdbVar.setAlpha(1.0f - this.T3);
        }
        this.A0.setAlpha(1.0f - this.T3);
        p98 p98Var = this.G1;
        float f5 = p98Var == null ? 0.0f : ((agb) p98Var).d.W;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        u88 u88Var2 = this.t0;
        if (u88Var2 != null) {
            u88Var2.setAlpha((1.0f - this.T3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.D0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.T3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        u88 u88Var3 = this.F0;
        if (u88Var3 != null) {
            u88Var3.setAlpha((1.0f - this.T3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        m88 m88Var = this.R1;
        if (m88Var != null) {
            m88Var.setAlpha(1.0f - this.T3);
            invalidate();
        }
        this.S0.invalidate();
    }

    public final void E0(k89 k89Var) {
        boolean z;
        TLRPC.Reaction reaction;
        s98 s98Var = this.E1;
        TL_stories.StoryItem storyItem = s98Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && k89Var == null) {
            b0();
            this.I1.i0(this.r1, s98Var.a, null);
        } else if (k89Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(this.s2).r.get("❤");
            if (tL_availableReaction != null) {
                this.f3 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = g89.a();
                mp5 b = mp5.b(document);
                ImageReceiver imageReceiver = this.b3;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                this.g3 = true;
                this.I1.i0(this.r1, s98Var.a, k89.c(tL_availableReaction));
            }
        } else {
            b0();
            this.I1.i0(this.r1, s98Var.a, k89Var);
        }
        TL_stories.StoryItem storyItem2 = s98Var.a;
        u88 u88Var = this.t0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.u0.setReaction(null);
            u88Var.setContentDescription(xd6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.u0.setReaction(k89.d(reaction));
            u88Var.setContentDescription(xd6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.t1 && z2) {
            TL_stories.StoryItem storyItem3 = s98Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = s98Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = s98Var.a;
        n89.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        i1(true);
    }

    public final void F0() {
        fc6 fc6Var;
        if (this.D3 == null) {
            jgb jgbVar = this.z0;
            if (jgbVar != null && (fc6Var = jgbVar.B0) != null) {
                if (fc6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = ef7.s1(this.s2).L1(this.r1, true);
            this.D3 = L1;
            m88 m88Var = this.R1;
            if (m88Var == null || L1 == null) {
                return;
            }
            m88Var.I2(true);
        }
    }

    public final boolean G0() {
        m88 m88Var = this.R1;
        if (m88Var == null) {
            return false;
        }
        boolean z = m88Var.o3;
        if (z) {
            m88Var.h2();
        }
        hl.e3(new a88(this, (byte) 5), 300L);
        return z;
    }

    public final void H0() {
        long j;
        g88 g88Var;
        nx0 nx0Var;
        int i;
        ef7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.R1.getTextWithEntities();
        long e = wec.h(this.s2).e();
        TLRPC.Peer l = this.z0.B0.l();
        if (l != null) {
            e = ig3.n(l);
        }
        Context context = getContext();
        int i2 = this.s2;
        String r = ig3.r(i2, this.r1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.A3;
        g88 g88Var2 = new g88(this, (byte) 0);
        j63 j63Var = new j63();
        nx0 nx0Var2 = new nx0(1, (trb) j63Var, context, false);
        nx0Var2.J();
        nx0Var2.w0 = false;
        LinearLayout i3 = jl9.i(context, 1);
        nx0Var2.O = i3;
        int[] iArr = ef7.s1(i2).U3;
        CharSequence j0 = a77.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j2;
            g88Var = g88Var2;
            nx0Var = nx0Var2;
            i = ((hm[]) spannable.getSpans(0, j0.length(), hm.class)).length + ((yv3[]) spannable.getSpans(0, j0.length(), yv3.class)).length;
        } else {
            j = j2;
            g88Var = g88Var2;
            nx0Var = nx0Var2;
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
        View d51Var = new d51(null, context, true);
        vb6 vb6Var = new vb6();
        vb6Var.c = e;
        vb6Var.f = textWithEntities;
        vb6Var.g = jArr[0];
        qb6 qb6Var = new qb6(i2, context, true);
        LinearLayout i7 = jl9.i(context, 0);
        zc zcVar = new zc(context, xd6.M0(2131748560, null), j63Var);
        i7.addView(zcVar, rwe.q(-1, -1, 1.0f, lq7.w1, 0, 0, 5, 0));
        zc zcVar2 = new zc(context, xd6.M0(2131748561, null), j63Var);
        i7.addView(zcVar2, rwe.q(-1, -1, 1.0f, lq7.w1, 5, 0, 5, 0));
        zc zcVar3 = new zc(context, xd6.M0(2131748562, null), j63Var);
        i7.addView(zcVar3, rwe.q(-1, -1, 1.0f, lq7.w1, 5, 0, 0, 0));
        fi5 fi5Var = new fi5(context, j63Var, r6);
        g88 g88Var3 = g88Var;
        ngc[] ngcVarArr = {new ei5(jArr, d51Var, new gn2[1], vb6Var, qb6Var, i2, zcVar, zcVar2, zcVar3, fi5Var, new boolean[]{true}, (byte) 0)};
        qb6Var.set(vb6Var);
        int i8 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = ef7.s1(i2).l4.U2.f();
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
        if (arrayList.isEmpty() || ((Integer) b00.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            iArr5[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        fi5Var.f0 = iArr5;
        fi5Var.setValue((int) jArr[0]);
        i3.addView(fi5Var, rwe.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        ngcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        i3.addView(i7, rwe.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i12 = xrb.j5;
        TextView b = r4f.b(context, 20.0f, i12, true, j63Var);
        jl9.p(b, 17, null, 2131748557);
        i3.addView(b, rwe.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = r4f.b(context, 14.0f, i12, false, j63Var);
        b2.setGravity(17);
        jl9.q(null, null, 2131748558, new Object[]{r}, b2);
        i3.addView(b2, rwe.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        i3.addView(qb6Var, rwe.t(-2, -2, 17, 42, 22, 42, 20));
        i3.addView(d51Var, rwe.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        nx0Var.show();
        d51Var.setOnClickListener(new dy4(g88Var3, jArr, nx0Var, (byte) 4));
    }

    public final void I0() {
        s98 s98Var = this.E1;
        if (s98Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = s98Var.a.id;
        tL_stories_exportStoryLink.peer = ef7.s1(this.s2).j1(this.r1);
        ConnectionsManager.getInstance(this.s2).sendRequest(tL_stories_exportStoryLink, new t88());
    }

    public final void J0() {
        if (this.R1 == null) {
            return;
        }
        j0();
        this.y2.d2.getClass();
        ChatAttachAlertPhotoLayout.i0();
        this.y2.u1(-1, true);
        g41 g41Var = this.y2;
        g41Var.T1 = this.r1;
        g41Var.a1();
        this.y2.V0().setText(this.R1.getFieldText());
        ((agb) this.G1).h(this.y2);
    }

    public final void K0() {
        Bundle bundle = new Bundle();
        long j = this.r1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = ef7.s1(this.s2).S0(this.r1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.z0.L(new cv1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((bu9) r5).U == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((ut9) r5).b0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        fc6 fc6Var;
        wh8 wh8Var;
        wh8 wh8Var2;
        if (!this.A1) {
            this.C2.e = null;
            return;
        }
        s98 s98Var = this.E1;
        if (!s98Var.f) {
            if (!s98Var.e) {
                ed4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((agb) this.G1).c(null, null, 0L, this.C2);
                c30 c30Var = this.C2;
                c30Var.e = null;
                c30Var.a = false;
                return;
            }
            if (s98Var.c() == null || !new File(this.E1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.E1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.r1;
                    try {
                        document2 = z9b.B(this.s2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.E1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = zc4.H(this.s2).G(this.E1.a);
                            }
                            StringBuilder sb = new StringBuilder("?account=");
                            sb.append(this.s2);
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
                            sb.append(this.E1.a.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(zc4.C(document2), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = document2.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(this.E1.a.id);
                            sb.append("&did=");
                            sb.append(this.E1.a.dialogId);
                            Uri parse = Uri.parse("tg://" + zc4.s(null, document2) + sb.toString());
                            ed4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.H2 = (long) (a77.H0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((agb) this.G1).c(document, uri, j, this.C2);
                            this.S0.invalidate();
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
                Uri fromFile = Uri.fromFile(new File(this.E1.c()));
                ed4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.H2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                ed4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((agb) this.G1).c(document, uri, j, this.C2);
            this.S0.invalidate();
            return;
        }
        p98 p98Var = this.G1;
        TL_stories.StoryItem storyItem3 = s98Var.a;
        long j2 = this.r1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        c30 c30Var2 = this.C2;
        agb agbVar = (agb) p98Var;
        agbVar.i(true, true);
        fc6 fc6Var2 = agbVar.d.B0;
        if (fc6Var2 == null || fc6Var2.b != j2 || !fc6Var2.i(inputGroupCall)) {
            gc6 gc6Var = agbVar.d.E0;
            if (gc6Var != null) {
                gc6Var.e(j2, null);
                gc6 gc6Var2 = agbVar.d.E0;
                gc6Var2.getClass();
                zqb zqbVar = gc6Var2.c;
                if (zqbVar != null) {
                    zqbVar.a();
                }
                mc6 mc6Var = gc6Var2.e;
                if (mc6Var != null) {
                    if (mc6Var.d != 0 || mc6Var.e != 0) {
                        mc6Var.e = 0;
                        mc6Var.d = 0;
                        mc6Var.requestLayout();
                    }
                    b81 b81Var = gc6Var2.f;
                    b81Var.c = null;
                    b81Var.invalidate();
                }
                gc6Var2.y = false;
                gc6Var2.f(false, false);
            }
            jc6 jc6Var = jc6.E;
            if (jc6Var == null || jc6Var.b == null || (wh8Var2 = jc6Var.a) == null || !wh8Var2.g() || !jc6Var.b.i(inputGroupCall)) {
                fc6Var = null;
            } else {
                fc6Var = jc6Var.b;
                if (jc6Var.a != null) {
                    uh8 uh8Var = jc6Var.e;
                    jc6Var.e = null;
                    ic6 ic6Var = jc6Var.d;
                    if (ic6Var != null) {
                        ic6Var.a = null;
                    }
                    lc6 lc6Var = jc6Var.f;
                    jc6Var.f = null;
                    jc6Var.a.a(new c55(uh8Var, lc6Var, (byte) 8));
                }
            }
            jgb jgbVar = agbVar.d;
            fc6 fc6Var3 = jgbVar.B0;
            if (fc6Var3 != null && fc6Var3 != fc6Var) {
                if (fc6Var3.n || jc6.a(fc6Var3)) {
                    if (fc6Var == null) {
                        jgb jgbVar2 = agbVar.d;
                        gc6 gc6Var3 = jgbVar2.E0;
                        fc6 fc6Var4 = jgbVar2.B0;
                        if (fc6Var4 instanceof bu9) {
                            mc6 mc6Var2 = gc6Var3.e;
                            if (mc6Var2 != null) {
                            }
                        } else if (fc6Var4 instanceof ut9) {
                            zqb zqbVar2 = gc6Var3.c;
                            if (zqbVar2 == null) {
                                zqbVar2 = null;
                            }
                            if (zqbVar2 != null) {
                            }
                        } else {
                            gc6Var3.getClass();
                        }
                    }
                    agbVar.d.B0.d();
                } else {
                    agbVar.d.B0.h();
                }
                jgbVar = agbVar.d;
                jgbVar.B0 = null;
            }
            if (fc6Var != null) {
                jgbVar.B0 = fc6Var;
            }
            jc6 jc6Var2 = jc6.E;
            if (jc6Var2 != null && (wh8Var = jc6Var2.a) != null && wh8Var.g()) {
                jc6Var2.a.b();
            }
            jgb jgbVar3 = agbVar.d;
            igb igbVar = jgbVar3.A0;
            if (igbVar != null) {
                igbVar.release(null);
                jgbVar3 = agbVar.d;
                jgbVar3.A0 = null;
            }
            c30 c30Var3 = jgbVar3.G0;
            if (c30Var3 != null) {
                c30Var3.c = null;
                c30Var3.b = null;
                c30Var3.a = false;
                c30Var3.e = null;
                c30Var3.f = null;
                c30Var3.d = null;
                c30Var3.m();
                jgbVar3 = agbVar.d;
                jgbVar3.G0 = null;
            }
            if (jgbVar3.B0 == null) {
                fc6 fc6Var5 = fc6.N;
                if (fc6Var5 == null || !fc6Var5.i(inputGroupCall)) {
                    jgb jgbVar4 = agbVar.d;
                    jgbVar4.B0 = fc6.g(agbVar.c, jgbVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    agbVar.d.B0 = fc6.N;
                }
            }
            jgb jgbVar5 = agbVar.d;
            jgbVar5.E0.a(jgbVar5.B0);
            jgb jgbVar6 = agbVar.d;
            fc6 fc6Var6 = jgbVar6.B0;
            jc6 jc6Var3 = jc6.E;
            if (jc6Var3 == null) {
                jc6Var3 = new jc6();
                jc6.E = jc6Var3;
            }
            wh8 wh8Var3 = jc6Var3.a;
            if (wh8Var3 != null && wh8Var3.f()) {
                wh8 wh8Var4 = jc6Var3.a;
                if (wh8Var4.c != 0) {
                    if (jc6Var3.b != fc6Var6) {
                        wh8Var4.b();
                    }
                    jgb jgbVar7 = agbVar.d;
                    jgbVar7.G0 = c30Var2;
                    c30Var2.a = false;
                    c30Var2.e = jgbVar7.z0;
                    c30Var2.f = jgbVar7.E0.getVideoTextureView();
                    jgb jgbVar8 = agbVar.d;
                    c30 c30Var4 = jgbVar8.G0;
                    gc6 gc6Var4 = jgbVar8.E0;
                    gc6Var4.getClass();
                    c30Var4.d = null;
                    c30Var4.b = jgbVar8.B0;
                    gc6Var4.e(j2, c30Var4);
                    agbVar.d.G0.m();
                }
            }
            jc6Var3.c = jgbVar6;
            jc6Var3.c(fc6Var6);
            wh8 wh8Var5 = jc6Var3.a;
            if (wh8Var5 == null || !wh8Var5.f()) {
                jc6Var3.a = rc3.b().k(jc6Var3);
            }
            hc6 hc6Var = jc6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.H1;
            LaunchActivity launchActivity2 = jc6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.a1.remove(hc6Var);
                }
                jc6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.a1.add(hc6Var);
                }
            }
            jc6Var3.a.e();
            jgb jgbVar72 = agbVar.d;
            jgbVar72.G0 = c30Var2;
            c30Var2.a = false;
            c30Var2.e = jgbVar72.z0;
            c30Var2.f = jgbVar72.E0.getVideoTextureView();
            jgb jgbVar82 = agbVar.d;
            c30 c30Var42 = jgbVar82.G0;
            gc6 gc6Var42 = jgbVar82.E0;
            gc6Var42.getClass();
            c30Var42.d = null;
            c30Var42.b = jgbVar82.B0;
            gc6Var42.e(j2, c30Var42);
            agbVar.d.G0.m();
        }
        this.S0.invalidate();
    }

    public final void M0() {
        s98 s98Var = this.E1;
        TL_stories.StoryItem storyItem = s98Var.a;
        if ((storyItem == null && s98Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = s98Var.f();
        boolean z = s98Var.e;
        if (f == null || !f.exists()) {
            V0();
            return;
        }
        MediaController.g0(f.toString(), getContext(), z ? 1 : 0, null, null, new sa((byte) 4, this, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N0(Uri uri) {
        TL_stories.StoryItem storyItem;
        String str;
        int indexOf;
        Uri parse;
        String str2;
        if (uri == null || (storyItem = this.E1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        String uri2 = uri.toString();
        boolean z = true;
        if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
            try {
                str = uri2.split("/1/")[1];
                indexOf = str.indexOf("/ACTUAL");
            } catch (Exception e) {
                ed4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String T0 = hl.T0(parse);
                if (g11.b) {
                    if (T0 == null) {
                        String uri3 = parse.toString();
                        String q = MediaController.q(-1L, parse, "file");
                        if (q == null) {
                            U0();
                            return;
                        }
                        str2 = uri3;
                        T0 = q;
                        z = false;
                        if (z) {
                            kba.S(getAccountInstance(), null, null, parse, null, null, this.r1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            kba.S(getAccountInstance(), T0, str2, null, null, null, this.r1, null, null, storyItem, null, true, null, null);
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
        String T02 = hl.T0(parse);
        if (g11.b) {
        }
        str2 = T02;
        if (z) {
        }
    }

    public final void O0(long j, boolean z) {
        if (this.A1 != z) {
            this.A1 = z;
            s59 s59Var = this.p0;
            if (z) {
                if (this.z0.a && Build.VERSION.SDK_INT < 33) {
                    jgb jgbVar = ((agb) this.G1).d;
                    jgbVar.l1 = true;
                    jgbVar.U();
                    wk7 wk7Var = this.L3;
                    hl.r(wk7Var);
                    hl.e3(wk7Var, 100L);
                }
                L0(j);
                d1();
                s59Var.setAnimation(this.n1.u);
                this.A1 = true;
                this.e1.a.getImageReceiver().v0(true, true);
                s98 s98Var = this.E1;
                if (s98Var.a != null) {
                    ed4.b("StoryViewer displayed story dialogId=" + this.r1 + " storyId=" + s98Var.a.id + " " + s98Var.d());
                }
            } else {
                f0();
                s59Var.a();
                this.b1 = null;
                this.B2 = false;
                this.E2.e(true, 0.0f);
                this.S0.invalidate();
                invalidate();
                g0();
                jgb jgbVar2 = ((agb) this.G1).d;
                jgbVar2.I0 = false;
                jgbVar2.U();
            }
            this.U0.T(this.A1 ? 3 : 2);
            this.V0.T(this.A1 ? 2 : 0);
            this.W0.T(this.A1 ? 2 : 0);
            if (this.s1 || this.t1) {
                z9b z9bVar = this.I1;
                long j2 = this.r1;
                boolean z2 = this.A1;
                ik6 ik6Var = z9bVar.m;
                gnc gncVar = (gnc) ik6Var.f(j2);
                if (gncVar == null) {
                    gncVar = new gnc(z9bVar.a, j2, z9bVar);
                    ik6Var.k(j2, gncVar);
                }
                gncVar.b(z2);
            }
        }
    }

    public final void P0(int i, long j) {
        if (this.r1 != j) {
            s98 s98Var = this.E1;
            s98Var.b = null;
            s98Var.a = null;
        }
        this.r1 = j;
        this.p1 = null;
        e0(i);
        TL_stories.PeerStories peerStories = this.z0.Q0;
        z9b z9bVar = this.I1;
        boolean z = true;
        if (peerStories != null) {
            z9bVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = z9bVar.x(j);
        if (x == null) {
            x = z9bVar.y(j);
        } else {
            z = false;
        }
        z9bVar.U(x, z);
    }

    public final void R0(long j, boolean z, boolean z2) {
        if (!z && j == this.B3 && this.C3 == z2) {
            return;
        }
        this.B3 = j;
        this.C3 = z2;
        q98 q98Var = this.e1;
        if (j < 0) {
            TLRPC.Chat M0 = ef7.s1(this.s2).M0(Long.valueOf(-j));
            ff0 ff0Var = q98Var.b;
            ff0 ff0Var2 = q98Var.b;
            ff0Var.l(hl.B2(M0 == null ? "" : M0.title), false);
            if (M0 == null || !M0.verified) {
                ff0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(lq7.d4);
            jn2 jn2Var = new jn2(mutate, null);
            jn2Var.x = true;
            int M = hl.M(16.0f);
            int M2 = hl.M(16.0f);
            jn2Var.h = M;
            jn2Var.n = M2;
            ff0Var2.i(jn2Var);
            return;
        }
        if (this.s1 && !z2) {
            q98Var.b.l(xd6.M0(2131745361, null), false);
            q98Var.b.i(null);
            return;
        }
        TLRPC.User X1 = ef7.s1(this.s2).X1(Long.valueOf(j));
        if (X1 == null || !X1.verified) {
            q98Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(lq7.d4);
            jn2 jn2Var2 = new jn2(mutate2, null);
            jn2Var2.x = true;
            int M3 = hl.M(16.0f);
            int M4 = hl.M(16.0f);
            jn2Var2.h = M3;
            jn2Var2.n = M4;
            q98Var.b.i(jn2Var2);
        }
        if (X1 != null) {
            q98Var.b.l(bw3.m(hl.B2(wv2.p(X1)), q98Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            q98Var.b.l(null, false);
        }
    }

    public final void S0(float f, float f2, y6a y6aVar) {
        this.c1 = f;
        this.q3 = 1.0f / f2;
        if (this.b1 != y6aVar) {
            this.b1 = y6aVar;
            if (y6aVar != null) {
                ImageReceiver imageReceiver = y6aVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    nl nlVar = this.U0;
                    nlVar.d0 = null;
                    nlVar.a1.setShader(null);
                    nlVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void T0(boolean z) {
        s98 s98Var = this.E1;
        if (s98Var.a != null) {
            jgb jgbVar = this.z0;
            if (jgbVar.f != null) {
                String b = s98Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, xd6.M0(2131744495, null)), 500);
                    return;
                }
                s88 s88Var = new s88(this, jgbVar.f.getContext(), b, b, ef7.s1(this.s2).k5() && (!(this.t1 || jfc.C(this.r1)) || gd2.t0(this.t1 ? ef7.s1(this.s2).M0(Long.valueOf(-this.r1)) : null)), new pu0(this.r0, (byte) 5));
                this.P2 = s88Var;
                s88Var.d2 = true;
                TL_stories.StoryItem storyItem = s98Var.a;
                storyItem.dialogId = this.r1;
                s88Var.A2 = storyItem;
                s88Var.n2 = new bj4((Object) this, (byte) 24);
                ((agb) this.G1).h(s88Var);
            }
        }
    }

    public final void U0() {
        z88 z88Var = this.S0;
        j63 j63Var = this.r0;
        new e31(z88Var, j63Var).t(xd6.M0(2131743480, null), j63Var).j();
    }

    public final void V0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
        String M0 = xd6.M0(R.string.AppName, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
        idVar.U = xd6.M0(2131746937, null);
        ((agb) this.G1).h(idVar);
    }

    public final void W0(boolean z) {
        if (this.i3 != z) {
            s98 s98Var = this.E1;
            if (s98Var.a != null) {
                this.i3 = z;
                byte b = 0;
                if (z) {
                    this.h3.setVisibility(0);
                }
                this.h3.setStoryItem(s98Var.a);
                jgb jgbVar = ((agb) this.G1).d;
                jgbVar.p1 = z;
                jgbVar.U();
                if (!z) {
                    if (this.h3.getReactionsWindow() != null) {
                        this.h3.getReactionsWindow().e();
                    }
                    this.h3.animate().alpha(0.0f).setDuration(150L).setListener(new k88(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.j3, z ? 1.0f : 0.0f);
                this.h3.setTransitionProgress(this.j3);
                ofFloat.addUpdateListener(new e88(this, (byte) 1));
                ofFloat.addListener(new j88(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(v43.g);
                ofFloat.start();
            }
        }
    }

    public final void X0(boolean z) {
        if (this.w0 == null) {
            ni5 ni5Var = new ni5(getContext(), 1);
            ni5Var.o(1.0f, -56.0f);
            this.w0 = ni5Var;
            ni5Var.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
            this.S0.addView(this.w0, rwe.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.w0.u(xd6.M0(z ? 2131744253 : 2131744103, null));
        this.w0.w();
    }

    public final void Y0() {
        if (this.w1) {
            return;
        }
        byte b = 1;
        if (this.u1) {
            if (this.y3 != null && this.z3 != null) {
                s66.o1(new qu0(this, (byte) 9), this.y3, this.z3, this.r1, true);
                return;
            }
            jgb jgbVar = this.z0;
            if (jgbVar != null) {
                jgbVar.k1 = true;
                jgbVar.U();
            }
            ef7.s1(this.s2).G0().a(this.r1, new g88(this, b));
            return;
        }
        m88 m88Var = this.R1;
        int i = -this.h1;
        this.h1 = i;
        hl.B3(i, m88Var, null);
        yw0.E.a();
        String r = this.r1 >= 0 ? jfc.r(ef7.s1(this.s2).X1(Long.valueOf(this.r1))) : "";
        boolean M3 = ef7.s1(this.s2).M3();
        j63 j63Var = this.r0;
        z88 z88Var = this.S0;
        (M3 ? new e31(z88Var, j63Var).Q(R.raw.star_premium_2, 36, hl.T2(xd6.a0(null, null, 2131743405, r))) : new e31(z88Var, j63Var).K(R.raw.star_premium_2, hl.T2(xd6.a0(null, null, 2131743405, r)), xd6.M0(2131743406, null), new a88(this, (byte) 11))).j();
    }

    public final boolean Z0(boolean z) {
        if (this.z0.R0) {
            z = !z;
        }
        int i = this.z1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.z1++;
                c1(false);
                return true;
            }
        } else if (i > 0) {
            this.z1 = i - 1;
            c1(false);
            return true;
        }
        return false;
    }

    public final void a0(boolean z) {
        t98 currentPeerView;
        r rVar = this.z2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.r1;
        TL_stories.StoryItem storyItem = this.E1.a;
        jgb jgbVar = this.z0;
        jgbVar.getClass();
        if (j != 0 && storyItem != null) {
            jgb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.Y2 = true;
        zfb zfbVar = jgbVar.o0;
        if (zfbVar != null && (currentPeerView = zfbVar.getCurrentPeerView()) != null) {
            currentPeerView.i0();
        }
        if (z) {
            w21 J = new e31(this.S0, this.r0).J(R.raw.forward, xd6.M0(2131748229, null), xd6.M0(2131743196, null), 5000, false, new a88(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        ef7.s1(this.s2).r0(this.r1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a1(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.s2;
        if (j > 0) {
            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            chat = X1;
        } else {
            TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            chat = M0;
        }
        hl.e3(new us0(this, ef7.s1(this.s2), j, !z, str, chat), 200L);
    }

    public final void b0() {
        dab dabVar = this.u0;
        dabVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new vk(dabVar, (byte) 1)).setDuration(150L).start();
        int M = hl.M(8.0f);
        dab dabVar2 = new dab(getContext(), this.n1);
        this.u0 = dabVar2;
        dabVar2.setPadding(M, M, M, M);
        this.u0.setAlpha(0.0f);
        this.u0.setScaleX(0.8f);
        this.u0.setScaleY(0.8f);
        this.u0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.t0.addView(this.u0, rwe.e(40, 40, 3));
        this.g3 = false;
    }

    public final void b1() {
        if (ef7.s1(this.s2).k5()) {
            File f = this.E1.f();
            if (f == null || !f.exists()) {
                V0();
                return;
            }
            s88 s88Var = this.P2;
            if (s88Var != null) {
                s88Var.dismiss();
            }
            hl.e3(new a88(this, (byte) 8), 120L);
        }
    }

    public final void c0(boolean z) {
        ValueAnimator valueAnimator = this.S3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T3, z ? 1.0f : 0.0f);
        this.S3 = ofFloat;
        ofFloat.addUpdateListener(new e88(this, (byte) 2));
        this.S3.addListener(new j88(this, z, (byte) 1));
        this.S3.setDuration(420L);
        this.S3.setInterpolator(v43.h);
        this.S3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, p7c.H0()))) goto L413;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x093a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0975  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x09b2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x09ca  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0b37  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0b51  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0b7a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0bc0  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0c11  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0c58  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0c90  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0cdb  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0cf4  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0d6e  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0d8d  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0da2  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0dbc A[EDGE_INSN: B:315:0x0dbc->B:316:0x0dbc BREAK  A[LOOP:0: B:304:0x0d96->B:313:0x0db9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0dcc  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0ddb  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0e45  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0e8a  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0e99  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0ebe  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0f5c  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0f93  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0fa8  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0fce  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0fef  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x1024  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x1042  */
    /* JADX WARN: Removed duplicated region for block: B:414:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:419:0x1004  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0f06  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0e93  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0e58  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0e3c  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0d27  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0c5f  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0c71  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x09f9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:688:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:698:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:713:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x05e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x090e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c1(boolean z) {
        TL_stories.StoryItem storyItem;
        y9b y9bVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ggb ggbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        y9b y9bVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        zbb zbbVar;
        zbb zbbVar2;
        jgb jgbVar;
        boolean z7;
        m88 m88Var;
        y9b y9bVar3;
        w21 w21Var;
        TL_stories.StoryItem storyItem5;
        y9b y9bVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        fc6 fc6Var;
        TLRPC.MessageMedia messageMedia2;
        ni5 ni5Var;
        ni5 ni5Var2;
        s9b s9bVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        s98 s98Var;
        p98 p98Var;
        boolean z8;
        LinearLayout linearLayout;
        m88 m88Var2;
        byte b3;
        m88 m88Var3;
        yz1 yz1Var;
        nn2 nn2Var;
        fm7 fm7Var;
        s98 s98Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        y9b y9bVar5;
        y9b y9bVar6;
        ni5 ni5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        s98 s98Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        fc6 fc6Var2;
        jgb jgbVar2;
        fc6 fc6Var3;
        String str;
        fc6 fc6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        y9b y9bVar7;
        TLRPC.MessageMedia messageMedia3;
        s9b s9bVar2;
        if (this.l1.isEmpty() && this.m1.isEmpty()) {
            return;
        }
        this.L2 = true;
        s98 s98Var4 = this.E1;
        TL_stories.StoryItem storyItem12 = s98Var4.a;
        y9b y9bVar8 = s98Var4.b;
        String s = pab.s();
        this.P0 = false;
        this.S2 = false;
        int i7 = this.z1;
        boolean z12 = this.J1;
        boolean z13 = this.K1;
        boolean z14 = this.L1;
        jgb jgbVar3 = this.z0;
        if (jgbVar3 == null || (s9bVar2 = jgbVar3.O0) == null || s9bVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.l1.size()) ? null : (TL_stories.StoryItem) this.l1.get(i7);
            int size = i7 - this.l1.size();
            y9bVar = (size < 0 || size >= this.m1.size()) ? null : (y9b) this.m1.get(size);
        } else {
            y9bVar = (i7 < 0 || i7 >= this.m1.size()) ? null : (y9b) this.m1.get(i7);
            int size2 = i7 - this.m1.size();
            storyItem = (size2 < 0 || size2 >= this.l1.size()) ? null : (TL_stories.StoryItem) this.l1.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.E1.c = null;
        if (y9bVar != null) {
            this.K1 = false;
            boolean z15 = y9bVar.J;
            this.L1 = z15;
            this.J1 = !z15;
            nl nlVar = this.U0;
            nlVar.B0 = false;
            nlVar.t1 = (short) 150;
            Bitmap bitmap = y9bVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (y9bVar.s || y9bVar.I) {
                i = i7;
                z2 = z12;
                z3 = z13;
                z4 = z14;
                y9bVar7 = y9bVar;
                this.U0.Y(null, null, mp5.g(y9bVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z13;
                i = i7;
                z2 = z12;
                z4 = z14;
                y9bVar7 = y9bVar;
                this.U0.Y(null, null, mp5.g(y9bVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            s98 s98Var5 = this.E1;
            s98Var5.b = y9bVar7;
            s98Var5.j = null;
            s98Var5.i = null;
            s98Var5.a = null;
            s98Var5.d = false;
            s98Var5.e = s98Var5.j();
            TL_stories.StoryItem storyItem14 = s98Var5.a;
            s98Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.Z0.d(null, scb.a(y9bVar7.c), this.a1);
            this.K2 = false;
            this.J2 = false;
            this.I2 = false;
        } else {
            i = i7;
            z2 = z12;
            z3 = z13;
            z4 = z14;
            this.J1 = false;
            this.K1 = false;
            this.L1 = false;
            if (storyItem13 == null) {
                jgb jgbVar4 = this.z0;
                if (jgbVar4 != null) {
                    jgbVar4.o(true);
                    return;
                }
                return;
            }
            y9b s2 = this.I1.s(this.r1, storyItem13);
            if (s2 != null) {
                this.K1 = true;
                nl nlVar2 = this.U0;
                nlVar2.B0 = false;
                nlVar2.t1 = this.Y0 != null ? (short) 0 : (short) 150;
                boolean z16 = s2.s;
                String str2 = s2.f;
                if (z16) {
                    y9bVar2 = s2;
                    nlVar2.Z(null, null, mp5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    y9bVar2 = s2;
                    nlVar2.Z(null, null, mp5.g(str2), s, null, 0L, null, null, 0);
                }
                s98 s98Var6 = this.E1;
                s98Var6.b = y9bVar2;
                s98Var6.j = null;
                s98Var6.i = null;
                s98Var6.a = null;
                s98Var6.d = false;
                s98Var6.e = s98Var6.j();
                TL_stories.StoryItem storyItem15 = s98Var6.a;
                s98Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.Z0.d(null, scb.a(y9bVar2.c), this.a1);
                this.E1.c = storyItem13;
                this.K2 = false;
                this.J2 = false;
                this.I2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z17 = messageMedia4 != null && a77.J4(messageMedia4.getDocument());
                storyItem13.dialogId = this.r1;
                nl nlVar3 = this.U0;
                nlVar3.B0 = z3;
                nlVar3.t1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.S2 = true;
                    ef7.s1(this.s2).O1().o(storyItem13.id, this.r1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z17 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z17) {
                            BitmapDrawable i8 = messageMedia6 != null ? lp5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (lp5.z().F(mp5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.U0.Y(null, null, mp5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.U0.Y(null, null, mp5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? lp5.i(photo.sizes) : null;
                            nl nlVar4 = this.U0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                nlVar4.Z(mp5.g(str4), s, mp5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                nlVar4.Z(mp5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        jgb jgbVar5 = this.z0;
                        Drawable t = ((jgbVar5.O0 != null || jgbVar5.N0) && (ggbVar = jgbVar5.t0) != null && (imageReceiver = ggbVar.c) != null && ggbVar.o == storyItem13.id) ? imageReceiver.t() : null;
                        storyItem13.dialogId = this.r1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z17) {
                            TLRPC.PhotoSize v = zc4.v(1000, messageMedia7.getDocument().thumbs);
                            if (t == null) {
                                t = lp5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.U0.Y(null, null, mp5.b(z9b.B(this.s2, storyItem13)), s.concat("_pframe"), mp5.c(v, storyItem13.media.getDocument()), s, t, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.U0.f();
                            } else {
                                if (t == null) {
                                    t = lp5.i(arrayList);
                                }
                                TLRPC.PhotoSize v2 = zc4.v(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                zc4.v(800, photo2.sizes);
                                nl nlVar5 = this.U0;
                                mp5 i10 = mp5.i(v2, photo2);
                                z6 = z5;
                                nlVar5.Y(null, null, i10, s, null, null, t, 0L, null, storyItem13, 0);
                            }
                        }
                    }
                    z6 = z5;
                }
                storyItem13.dialogId = this.r1;
                this.Z0.c(z ? null : storyItem13, this.a1);
                this.E1.k(storyItem13);
                boolean z18 = (this.S2 || (storyItem3 = this.E1.a) == null || (storyItem3 instanceof TL_stories.TL_storyItemDeleted) || (storyItem3 instanceof TL_stories.TL_storyItemSkipped)) ? false : true;
                this.K2 = z18;
                this.I2 = z18;
                if (z18) {
                    z18 = this.E1.a() && this.E1.a.isPublic;
                    this.I2 = z18;
                }
                if (z18) {
                    TL_stories.StoryItem storyItem16 = this.E1.a;
                    z18 = storyItem16.pinned || !pab.w(this.s2, storyItem16);
                    this.I2 = z18;
                }
                this.J2 = z18;
                if (z18 && this.t1) {
                    TLRPC.Chat M0 = ef7.s1(this.s2).M0(Long.valueOf(-this.r1));
                    this.J2 = M0 != null && gd2.t0(M0);
                }
                if (this.K2) {
                    boolean z19 = this.t1;
                    int i11 = this.s2;
                    if (z19) {
                        TLRPC.Chat M02 = ef7.s1(i11).M0(Long.valueOf(-this.r1));
                        this.K2 = (M02 == null || gd2.K(M02, false) == null) ? false : true;
                    } else {
                        TLRPC.User X1 = ef7.s1(i11).X1(Long.valueOf(this.r1));
                        this.K2 = (X1 == null || jfc.p(X1) == null || !this.E1.a.isPublic) ? false : true;
                    }
                }
                ls7.l0.c(new bs7(ls7.n(this.s2), this.r1, storyItem13.id, (byte) 1));
                storyItem4 = this.E1.a;
                if (storyItem4 != null && !z) {
                    this.z0.P0 = storyItem4.id;
                }
                this.z0.o0.A();
                this.O2 = true;
                if (!this.s1 || this.t1) {
                    i1(false);
                }
                s98 s98Var7 = this.E1;
                TL_stories.StoryItem storyItem17 = s98Var7.a;
                y9b y9bVar9 = s98Var7.b;
                boolean z20 = ((storyItem17 == null ? storyItem17.id : (y9bVar9 == null || (zbbVar = y9bVar9.c) == null) ? 0 : zbbVar.f) == (storyItem12 == null ? storyItem12.id : (y9bVar8 == null || (zbbVar2 = y9bVar8.c) == null) ? 0 : zbbVar2.f) && (y9bVar8 == null || storyItem17 == null || !TextUtils.equals(y9bVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z21 = (z20 || (this.K1 == z6 && this.J1 == z2 && this.L1 == z4)) ? false : true;
                jgbVar = this.z0;
                if (jgbVar != null && (fc6Var4 = jgbVar.B0) != null) {
                    i6 = this.F3;
                    groupCall = fc6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((y9bVar8 != null || (str = y9bVar8.e) == null || !str.equals(this.E1.c())) && (storyItem12 == null || (storyItem5 = this.E1.a) == null || storyItem12.id != storyItem5.id)) {
                            m88Var = this.R1;
                            if (m88Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(m88Var.getEditField().getText())) {
                                    jgb jgbVar6 = this.z0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.R1.getEditField().getText();
                                    jgbVar6.getClass();
                                    jgb.N(j2, storyItem12, text);
                                }
                                lu3 editField = this.R1.getEditField();
                                jgb jgbVar7 = this.z0;
                                long j3 = this.r1;
                                TL_stories.StoryItem storyItem18 = this.E1.a;
                                jgbVar7.getClass();
                                editField.setText(jgb.x(j3, storyItem18));
                                boolean z22 = this.E1.f;
                                m88 m88Var4 = this.R1;
                                if (z22) {
                                    m88Var4.G1(false, false, false);
                                } else {
                                    m88Var4.G1(true, true, false);
                                }
                            }
                            if (this.E1.f) {
                                F0();
                            }
                            this.a1.c();
                            this.M0 = 0L;
                            this.O0 = false;
                            y9bVar3 = this.E1.b;
                            if (y9bVar3 != null) {
                                u59 u59Var = this.e1.d;
                                if (u59Var != null) {
                                    u59Var.e(false, y9bVar3.h);
                                }
                                this.e1.a.invalidate();
                            } else if (!z21) {
                                this.e1.h = 0.0f;
                            }
                            z88 z88Var = this.S0;
                            w21Var = w21.x;
                            if (w21Var != null && w21Var.h == z88Var) {
                                w21Var.b();
                            }
                            this.A0.J();
                            g0();
                            z7 = true;
                        }
                        if (!z7 || (y9bVar8 != null && this.E1.b == null)) {
                            this.e1.setOnSubtitleClick(null);
                            this.F3 = 0;
                            R0(this.r1, false, this.E1.f);
                            y9bVar4 = this.E1.b;
                            if (y9bVar4 != null) {
                                charSequence2 = y9bVar4.J ? xd6.L0(2131750801) : pab.u(this.e1.c[0], this.K1);
                            } else {
                                boolean A0 = A0();
                                s98 s98Var8 = this.E1;
                                if (A0) {
                                    TL_stories.StoryItem storyItem19 = s98Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = xd6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = xd6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        jgb jgbVar8 = this.z0;
                                        if (jgbVar8 != null && (s9bVar = jgbVar8.O0) != null && (storyItem7 = this.E1.a) != null && s9bVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new gn2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.e1.b(charSequence, z21);
                                    }
                                    ni5Var = this.v0;
                                    if (ni5Var != null) {
                                        ni5Var.f(false);
                                    }
                                    ni5Var2 = this.w0;
                                    if (ni5Var2 != null) {
                                        ni5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = s98Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.L0(2131748571));
                                        spannableStringBuilder.setSpan(new nb6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        jgb jgbVar9 = this.z0;
                                        if (jgbVar9 == null || (fc6Var = jgbVar9.B0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = fc6Var.s;
                                            i2 = 1;
                                            this.F3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) xd6.I(Math.max(i2, this.F3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = xd6.L0(2131752617);
                                    } else {
                                        b2 = 2;
                                        if (s98Var8.g() != null) {
                                            xab g = this.E1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new gn2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                gc0 gc0Var = new gc0(15.0f, this.s2, this.e1.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(gc0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.s2;
                                                if (longValue > 0) {
                                                    TLRPC.User X12 = ef7.s1(i12).X1(g.b);
                                                    gc0Var.e(X12);
                                                    spannableStringBuilder2.append((CharSequence) jfc.r(X12));
                                                } else {
                                                    TLRPC.Chat M03 = ef7.s1(i12).M0(Long.valueOf(-g.b.longValue()));
                                                    gc0Var.b(M03);
                                                    if (M03 != null) {
                                                        spannableStringBuilder2.append((CharSequence) M03.title);
                                                    }
                                                }
                                            } else {
                                                String str5 = this.E1.a.fwd_from.from_name;
                                                if (str5 != null) {
                                                    spannableStringBuilder2.append((CharSequence) str5);
                                                }
                                            }
                                            this.e1.setOnSubtitleClick(new yx5(this, g, (byte) 18));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            aq3 aq3Var = new aq3();
                                            aq3Var.b = hl.M(1.5f);
                                            aq3Var.c = 5.0f;
                                            spannableString4.setSpan(aq3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) xd6.P(this.E1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z21 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.u1 || (storyItem6 = this.E1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = xd6.X(this.E1.a.date);
                                                String str6 = X;
                                                if (this.E1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    aq3 aq3Var2 = new aq3();
                                                    aq3Var2.b = hl.M(1.5f);
                                                    aq3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(aq3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) xd6.L0(2131751167));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                gc0 gc0Var2 = new gc0(15.0f, this.s2, this.e1.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(gc0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = ig3.n(this.E1.a.from_id);
                                                int i13 = this.s2;
                                                if (n > 0) {
                                                    TLRPC.User X13 = ef7.s1(i13).X1(Long.valueOf(n));
                                                    gc0Var2.e(X13);
                                                    spannableStringBuilder3.append((CharSequence) jfc.r(X13));
                                                } else {
                                                    TLRPC.Chat M04 = ef7.s1(i13).M0(Long.valueOf(-n));
                                                    gc0Var2.b(M04);
                                                    if (M04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) M04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.e1.setOnSubtitleClick(new ly(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                aq3 aq3Var3 = new aq3();
                                                aq3Var3.b = hl.M(1.5f);
                                                aq3Var3.c = 5.0f;
                                                spannableString6.setSpan(aq3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) xd6.P(this.E1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z21 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    ni5Var = this.v0;
                                    if (ni5Var != null) {
                                    }
                                    ni5Var2 = this.w0;
                                    if (ni5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            ni5Var = this.v0;
                            if (ni5Var != null) {
                            }
                            ni5Var2 = this.w0;
                            if (ni5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        s98 s98Var9 = this.E1;
                        storyItem8 = s98Var9.a;
                        if (storyItem12 == storyItem8 && y9bVar8 == s98Var9.b) {
                        }
                        this.E1.l();
                        s98Var = this.E1;
                        if ((!s98Var.g || storyItem12 != s98Var.a) && (p98Var = this.G1) != null) {
                            jgb jgbVar10 = ((agb) p98Var).d;
                            jgbVar10.Z0 = false;
                            jgbVar10.U();
                        }
                        s98 s98Var10 = this.E1;
                        z8 = (s98Var10.f || (jgbVar2 = this.z0) == null || (fc6Var3 = jgbVar2.B0) == null || !s98Var10.i(fc6Var3.j()) || !this.z0.B0.e()) ? false : true;
                        if (z8 != this.w1) {
                            this.w1 = z8;
                            if (z8) {
                                p0();
                            }
                            if (this.W1 != null && (this.v1 || this.w1)) {
                                e1();
                            }
                            m88 m88Var5 = this.R1;
                            if (m88Var5 != null) {
                                m88Var5.setEnabled((!this.v1 || this.E1.f) && !this.w1);
                                this.R1.H2();
                            }
                            h0(true);
                        }
                        linearLayout = this.W1;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(((!this.v1 || this.E1.f) && !this.w1) ? 8 : 0);
                        }
                        if (this.S2) {
                            t0();
                            q0();
                            this.Q2.setVisibility(0);
                            this.R2.setVisibility(0);
                            this.K2 = false;
                            this.J2 = false;
                            this.I2 = false;
                            m88 m88Var6 = this.R1;
                            if (m88Var6 != null) {
                                m88Var6.setVisibility(8);
                            }
                            u88 u88Var = this.M1;
                            if (u88Var != null) {
                                u88Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.E0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat M05 = this.r1 < j ? ef7.s1(this.s2).M0(Long.valueOf(-this.r1)) : null;
                            if (this.E1.f) {
                                if (this.R1 == null) {
                                    l0();
                                }
                                k0();
                                o0();
                                n0();
                                b3 = 0;
                                this.R1.setVisibility(0);
                            } else {
                                if ((jfc.C(this.r1) || A0()) && (m88Var2 = this.R1) != null) {
                                    m88Var2.setVisibility(8);
                                } else if (!this.s1 && ((!this.t1 || (this.u1 && (gd2.q(M05) || gd2.s0(M05)))) && (m88Var3 = this.R1) != null)) {
                                    b3 = 0;
                                    m88Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            m88 m88Var7 = this.R1;
                            if (m88Var7 != null) {
                                m88Var7.setOnSendButtonLongClick(this.E1.f ? new d88(this, b3) : null);
                                m88 m88Var8 = this.R1;
                                boolean z23 = this.E1.f;
                                v0(true);
                                m88Var8.U1(z23);
                                this.R1.b2(this.E1.f && !v0(true) && (this.l2 || this.R1.X0), true);
                            }
                            if (this.v1 && this.W1 == null) {
                                p0();
                            }
                            if (this.W1 != null) {
                                if (this.v1 || this.w1) {
                                    e1();
                                }
                                this.W1.setVisibility(((!this.v1 || this.E1.f) && !this.w1) ? 8 : 0);
                            }
                            m88 m88Var9 = this.R1;
                            if (m88Var9 != null) {
                                m88Var9.setEnabled((!this.v1 || this.E1.f) && !this.w1);
                            }
                            u88 u88Var2 = this.M1;
                            if (u88Var2 != null) {
                                u88Var2.setVisibility((!this.s1 || this.E1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.Q2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (jfc.C(this.r1)) {
                                q0();
                                this.R2.setVisibility(0);
                            } else {
                                xb xbVar = this.R2;
                                if (xbVar != null) {
                                    xbVar.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.E0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(A0() ? 8 : 0);
                            }
                        }
                        yz1Var = this.S1;
                        if (yz1Var != null) {
                            m88 m88Var10 = this.R1;
                            yz1Var.setVisibility((m88Var10 == null || m88Var10.getVisibility() != 0 || this.E1.f) ? 8 : 0);
                        }
                        nn2Var = this.N1;
                        if (nn2Var != null) {
                            nn2Var.setVisibility((this.S2 || !this.E1.f) ? 8 : 0);
                            this.N1.a(this.B0.g0, false);
                            this.N1.setCount(this.B0.getUnreadMessagesCount());
                        }
                        fm7Var = this.Q1;
                        if (fm7Var != null) {
                            if (!this.S2) {
                                s98 s98Var11 = this.E1;
                                if (s98Var11.f && (fc6Var2 = fc6.N) != null && s98Var11.i(fc6Var2.j())) {
                                    i5 = 0;
                                    fm7Var.setVisibility(i5);
                                    fm7 fm7Var2 = this.Q1;
                                    fc6 fc6Var5 = fc6.N;
                                    fm7Var2.b(fc6Var5 == null && fc6Var5.r(), true);
                                    fm7 fm7Var3 = this.Q1;
                                    fc6 fc6Var6 = fc6.N;
                                    fm7Var3.a(fc6Var6 != null || fc6Var6.G, true);
                                }
                            }
                            i5 = 8;
                            fm7Var.setVisibility(i5);
                            fm7 fm7Var22 = this.Q1;
                            fc6 fc6Var52 = fc6.N;
                            fm7Var22.b(fc6Var52 == null && fc6Var52.r(), true);
                            fm7 fm7Var32 = this.Q1;
                            fc6 fc6Var62 = fc6.N;
                            fm7Var32.a(fc6Var62 != null || fc6Var62.G, true);
                        }
                        if (this.P1 != null) {
                            this.O1.setVisibility((this.S2 || !this.E1.f) ? 8 : 0);
                            this.P1.setVisibility((this.S2 || !this.E1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P1.getLayoutParams();
                            fm7 fm7Var4 = this.Q1;
                            int M = hl.M((fm7Var4 == null || fm7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.P1.setLayoutParams(layoutParams);
                            }
                        }
                        s98Var2 = this.E1;
                        if (!s98Var2.f || ((s98Var2.h == null && s98Var2.g() == null && this.E1.e() == null) || this.S2)) {
                            if (this.A1) {
                                jgb jgbVar11 = ((agb) this.G1).d;
                                jgbVar11.L0 = false;
                                jgbVar11.U();
                                p98 p98Var2 = this.G1;
                                this.Z2 = false;
                                ((agb) p98Var2).e();
                            }
                            this.A0.setVisibility(8);
                        } else {
                            bbb bbbVar = this.A0.b0;
                            s98 s98Var12 = this.E1;
                            CharSequence charSequence3 = s98Var12.h;
                            xab g2 = s98Var12.g();
                            xab e = this.E1.e();
                            if (this.z0.Z0) {
                                s98 s98Var13 = this.E1;
                                if (!s98Var13.g && (storyItem11 = s98Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    bbbVar.b(charSequence3, g2, e, z11, storyItem12 != this.E1.a);
                                    this.A0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            bbbVar.b(charSequence3, g2, e, z11, storyItem12 != this.E1.a);
                            this.A0.setVisibility(0);
                        }
                        storyItem9 = this.E1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.B0.q(this.r1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.B0.p(false, false);
                                    this.A3 = j;
                                    m88 m88Var11 = this.R1;
                                    if (m88Var11 != null) {
                                        m88Var11.P(true);
                                        this.R1.K2();
                                        h0(true);
                                    }
                                }
                                this.B0.setVisibility(0);
                                this.S0.invalidate();
                                if (this.G1 != null && C0()) {
                                    ((agb) this.G1).a(this.z1, this.r1);
                                }
                                z9 = this.t1;
                                ImageView imageView3 = this.D0;
                                boolean z24 = this.I2;
                                if (z9) {
                                    if (z24 && !this.E1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    u88 u88Var3 = this.F0;
                                    if (u88Var3 != null) {
                                        u88Var3.setVisibility(8);
                                    }
                                    this.t0.setVisibility((this.s1 || this.E1.f) ? 8 : 0);
                                    this.t0.getLayoutParams().width = hl.M(40.0f);
                                } else {
                                    if (z24 && !this.E1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    u88 u88Var4 = this.F0;
                                    if (u88Var4 != null) {
                                        u88Var4.setVisibility((!this.J2 || this.E1.f) ? 8 : 0);
                                    }
                                    this.t0.setVisibility((this.L1 || this.E1.f) ? 8 : 0);
                                }
                                this.t0.requestLayout();
                                this.z0.e1.append(this.r1, i);
                                if (this.A1) {
                                    L0(0L);
                                    d1();
                                    this.U0.b();
                                }
                                this.B0.setLivePlayer(this.z0.B0);
                                this.B1 = 0;
                                if (this.z0.O0 != null && (storyItem10 = this.E1.a) != null) {
                                    int i14 = storyItem10.id;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < this.z0.O0.i.size()) {
                                            a77 a77Var = (a77) this.z0.O0.i.get(i4);
                                            if (a77Var != null && a77Var.e1() == i14) {
                                                this.B1 = i4;
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                int i15 = this.z1;
                                this.C1 = i15;
                                int i16 = this.q1;
                                this.D1 = i16;
                                if (this.z0.R0) {
                                    this.C1 = (i16 - 1) - i15;
                                }
                                z10 = this.E1.e;
                                b6 b6Var = this.o0;
                                if (z10) {
                                    b6Var.setVisibility(8);
                                } else {
                                    b6Var.setVisibility(0);
                                    this.U2 = this.E1.h() ? 1.0f : 0.5f;
                                    boolean h = this.E1.h();
                                    s59 s59Var = this.p0;
                                    if (h) {
                                        s59Var.setVisibility(0);
                                        this.q0.setVisibility(8);
                                        b6 b6Var2 = this.o0;
                                        this.z0.getClass();
                                        b6Var2.setContentDescription(xd6.L0(!jgb.D1 ? 2131748060 : 2131743496));
                                    } else {
                                        s59Var.setVisibility(8);
                                        this.q0.setVisibility(0);
                                        this.o0.setContentDescription(xd6.L0(2131747874));
                                    }
                                    this.o0.setAlpha((1.0f - this.T3) * this.U2);
                                }
                                s98 s98Var14 = this.E1;
                                y9bVar5 = s98Var14.b;
                                if (y9bVar5 == null) {
                                    this.s0.a(this.s1, y9bVar5, z20 && this.R3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = s98Var14.a;
                                    vdb vdbVar = this.s0;
                                    boolean z25 = this.s1;
                                    if (storyItem21 != null) {
                                        vdbVar.b(z25, storyItem21, z20 && this.R3);
                                    } else {
                                        vdbVar.b(z25, null, z20 && this.R3);
                                    }
                                }
                                this.R3 = false;
                                this.s0.setTranslationX(this.o0.getVisibility() != 0 ? -hl.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.g3 = false;
                                    TL_stories.StoryItem storyItem22 = this.E1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.u0.setReaction(null);
                                    } else {
                                        this.u0.setReaction(k89.d(reaction));
                                    }
                                }
                                y9bVar6 = this.E1.b;
                                if (y9bVar6 == null && y9bVar6.J) {
                                    m0();
                                    this.Z1.set(this.E1.b.c.x);
                                    this.Z1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.a2;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.a2 = null;
                                    }
                                    acb acbVar = this.Z1;
                                    if (z20) {
                                        ViewPropertyAnimator interpolator = acbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(v43.h);
                                        this.a2 = interpolator;
                                        interpolator.start();
                                    } else {
                                        acbVar.setAlpha(1.0f);
                                    }
                                } else if (this.Z1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.a2;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.a2 = null;
                                    }
                                    if (z20 && this.Z1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.Z1.animate().alpha(0.0f).setDuration(180L).setInterpolator(v43.h).withEndAction(new a88(this, b2));
                                        this.a2 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.Z1.setAlpha(0.0f);
                                        this.Z1.setVisibility(8);
                                    }
                                }
                                r98 r98Var = this.n1;
                                this.z0.getClass();
                                r98Var.a(jgb.D1, false);
                                if (this.A1 && this.E1.a != null) {
                                    ed4.b("StoryViewer displayed story dialogId=" + this.r1 + " storyId=" + this.E1.a.id + " " + this.E1.d());
                                }
                                if (this.s1) {
                                    r7a.d(this.s2, this.r1, this.E1.a);
                                }
                                ff0 ff0Var = this.e1.b;
                                s9b s9bVar3 = this.z0.O0;
                                ff0Var.setPadding(0, 0, (s9bVar3 != null || s9bVar3.g() == this.D1) ? 0 : hl.M(56.0f), 0);
                                ef7.s1(this.s2).j4.k(this.E1.a);
                                if (!z && !this.s1 && this.p3 == null && !qia.S && qia.T) {
                                    a88 a88Var = new a88(this, (byte) 3);
                                    this.p3 = a88Var;
                                    hl.e3(a88Var, 500L);
                                }
                                ni5Var3 = this.w0;
                                if ((ni5Var3 != null || !ni5Var3.W) && this.E1.h()) {
                                    this.z0.getClass();
                                    if (jgb.D1) {
                                        i3 = 0;
                                        if (ef7.e1().getInt("taptostorysoundhint", 0) < 2) {
                                            hl.r(this.G3);
                                            hl.e3(this.G3, 250L);
                                        }
                                        imageView = this.m0;
                                        if (imageView != null) {
                                            imageView.setVisibility((!A0() || B0() || ((s98Var3 = this.E1) != null && s98Var3.e)) ? i3 : 8);
                                        }
                                        imageView2 = this.n0;
                                        if (imageView2 != null) {
                                            imageView2.setVisibility((!this.E1.f || this.s0.f) ? 8 : i3);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                i3 = 0;
                                imageView = this.m0;
                                if (imageView != null) {
                                }
                                imageView2 = this.n0;
                                if (imageView2 != null) {
                                }
                            }
                        }
                        this.B0.q(this.r1, null);
                        this.B0.setVisibility(8);
                        this.S0.invalidate();
                        if (this.G1 != null) {
                            ((agb) this.G1).a(this.z1, this.r1);
                        }
                        z9 = this.t1;
                        ImageView imageView32 = this.D0;
                        boolean z242 = this.I2;
                        if (z9) {
                        }
                        this.t0.requestLayout();
                        this.z0.e1.append(this.r1, i);
                        if (this.A1) {
                        }
                        this.B0.setLivePlayer(this.z0.B0);
                        this.B1 = 0;
                        if (this.z0.O0 != null) {
                            int i142 = storyItem10.id;
                            i4 = 0;
                            while (true) {
                                if (i4 < this.z0.O0.i.size()) {
                                }
                                i4++;
                            }
                        }
                        int i152 = this.z1;
                        this.C1 = i152;
                        int i162 = this.q1;
                        this.D1 = i162;
                        if (this.z0.R0) {
                        }
                        z10 = this.E1.e;
                        b6 b6Var3 = this.o0;
                        if (z10) {
                        }
                        s98 s98Var142 = this.E1;
                        y9bVar5 = s98Var142.b;
                        if (y9bVar5 == null) {
                        }
                        this.R3 = false;
                        this.s0.setTranslationX(this.o0.getVisibility() != 0 ? -hl.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        y9bVar6 = this.E1.b;
                        if (y9bVar6 == null) {
                        }
                        if (this.Z1 != null) {
                        }
                        r98 r98Var2 = this.n1;
                        this.z0.getClass();
                        r98Var2.a(jgb.D1, false);
                        if (this.A1) {
                            ed4.b("StoryViewer displayed story dialogId=" + this.r1 + " storyId=" + this.E1.a.id + " " + this.E1.d());
                        }
                        if (this.s1) {
                        }
                        ff0 ff0Var2 = this.e1.b;
                        s9b s9bVar32 = this.z0.O0;
                        ff0Var2.setPadding(0, 0, (s9bVar32 != null || s9bVar32.g() == this.D1) ? 0 : hl.M(56.0f), 0);
                        ef7.s1(this.s2).j4.k(this.E1.a);
                        if (!z) {
                            a88 a88Var2 = new a88(this, (byte) 3);
                            this.p3 = a88Var2;
                            hl.e3(a88Var2, 500L);
                        }
                        ni5Var3 = this.w0;
                        if (ni5Var3 != null) {
                        }
                        this.z0.getClass();
                        if (jgb.D1) {
                        }
                        i3 = 0;
                        imageView = this.m0;
                        if (imageView != null) {
                        }
                        imageView2 = this.n0;
                        if (imageView2 != null) {
                        }
                    }
                }
                z7 = false;
                if (y9bVar8 != null) {
                }
                m88Var = this.R1;
                if (m88Var != null) {
                }
                if (this.E1.f) {
                }
                this.a1.c();
                this.M0 = 0L;
                this.O0 = false;
                y9bVar3 = this.E1.b;
                if (y9bVar3 != null) {
                }
                z88 z88Var2 = this.S0;
                w21Var = w21.x;
                if (w21Var != null) {
                    w21Var.b();
                }
                this.A0.J();
                g0();
                z7 = true;
                if (z7) {
                }
                this.e1.setOnSubtitleClick(null);
                this.F3 = 0;
                R0(this.r1, false, this.E1.f);
                y9bVar4 = this.E1.b;
                if (y9bVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                ni5Var = this.v0;
                if (ni5Var != null) {
                }
                ni5Var2 = this.w0;
                if (ni5Var2 != null) {
                }
                s98 s98Var92 = this.E1;
                storyItem8 = s98Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.E1.l();
                s98Var = this.E1;
                if (!s98Var.g) {
                }
                jgb jgbVar102 = ((agb) p98Var).d;
                jgbVar102.Z0 = false;
                jgbVar102.U();
                s98 s98Var102 = this.E1;
                if (s98Var102.f) {
                }
                if (z8 != this.w1) {
                }
                linearLayout = this.W1;
                if (linearLayout != null) {
                }
                if (this.S2) {
                }
                yz1Var = this.S1;
                if (yz1Var != null) {
                }
                nn2Var = this.N1;
                if (nn2Var != null) {
                }
                fm7Var = this.Q1;
                if (fm7Var != null) {
                }
                if (this.P1 != null) {
                }
                s98Var2 = this.E1;
                if (s98Var2.f) {
                }
                if (this.A1) {
                }
                this.A0.setVisibility(8);
                storyItem9 = this.E1.a;
                if (storyItem9 != null) {
                }
                this.B0.q(this.r1, null);
                this.B0.setVisibility(8);
                this.S0.invalidate();
                if (this.G1 != null) {
                }
                z9 = this.t1;
                ImageView imageView322 = this.D0;
                boolean z2422 = this.I2;
                if (z9) {
                }
                this.t0.requestLayout();
                this.z0.e1.append(this.r1, i);
                if (this.A1) {
                }
                this.B0.setLivePlayer(this.z0.B0);
                this.B1 = 0;
                if (this.z0.O0 != null) {
                }
                int i1522 = this.z1;
                this.C1 = i1522;
                int i1622 = this.q1;
                this.D1 = i1622;
                if (this.z0.R0) {
                }
                z10 = this.E1.e;
                b6 b6Var32 = this.o0;
                if (z10) {
                }
                s98 s98Var1422 = this.E1;
                y9bVar5 = s98Var1422.b;
                if (y9bVar5 == null) {
                }
                this.R3 = false;
                this.s0.setTranslationX(this.o0.getVisibility() != 0 ? -hl.M(44.0f) : 0.0f);
                if (z7) {
                }
                y9bVar6 = this.E1.b;
                if (y9bVar6 == null) {
                }
                if (this.Z1 != null) {
                }
                r98 r98Var22 = this.n1;
                this.z0.getClass();
                r98Var22.a(jgb.D1, false);
                if (this.A1) {
                }
                if (this.s1) {
                }
                ff0 ff0Var22 = this.e1.b;
                s9b s9bVar322 = this.z0.O0;
                ff0Var22.setPadding(0, 0, (s9bVar322 != null || s9bVar322.g() == this.D1) ? 0 : hl.M(56.0f), 0);
                ef7.s1(this.s2).j4.k(this.E1.a);
                if (!z) {
                }
                ni5Var3 = this.w0;
                if (ni5Var3 != null) {
                }
                this.z0.getClass();
                if (jgb.D1) {
                }
                i3 = 0;
                imageView = this.m0;
                if (imageView != null) {
                }
                imageView2 = this.n0;
                if (imageView2 != null) {
                }
            }
        }
        z6 = z3;
        storyItem4 = this.E1.a;
        if (storyItem4 != null) {
            this.z0.P0 = storyItem4.id;
        }
        this.z0.o0.A();
        this.O2 = true;
        if (!this.s1) {
        }
        i1(false);
        s98 s98Var72 = this.E1;
        TL_stories.StoryItem storyItem172 = s98Var72.a;
        y9b y9bVar92 = s98Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (y9bVar92 == null || (zbbVar = y9bVar92.c) == null) ? 0 : zbbVar.f) == (storyItem12 == null ? storyItem12.id : (y9bVar8 == null || (zbbVar2 = y9bVar8.c) == null) ? 0 : zbbVar2.f)) {
        }
        if (z20) {
        }
        jgbVar = this.z0;
        if (jgbVar != null) {
            i6 = this.F3;
            groupCall = fc6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (y9bVar8 != null) {
        }
        m88Var = this.R1;
        if (m88Var != null) {
        }
        if (this.E1.f) {
        }
        this.a1.c();
        this.M0 = 0L;
        this.O0 = false;
        y9bVar3 = this.E1.b;
        if (y9bVar3 != null) {
        }
        z88 z88Var22 = this.S0;
        w21Var = w21.x;
        if (w21Var != null) {
        }
        this.A0.J();
        g0();
        z7 = true;
        if (z7) {
        }
        this.e1.setOnSubtitleClick(null);
        this.F3 = 0;
        R0(this.r1, false, this.E1.f);
        y9bVar4 = this.E1.b;
        if (y9bVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        ni5Var = this.v0;
        if (ni5Var != null) {
        }
        ni5Var2 = this.w0;
        if (ni5Var2 != null) {
        }
        s98 s98Var922 = this.E1;
        storyItem8 = s98Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.E1.l();
        s98Var = this.E1;
        if (!s98Var.g) {
        }
        jgb jgbVar1022 = ((agb) p98Var).d;
        jgbVar1022.Z0 = false;
        jgbVar1022.U();
        s98 s98Var1022 = this.E1;
        if (s98Var1022.f) {
        }
        if (z8 != this.w1) {
        }
        linearLayout = this.W1;
        if (linearLayout != null) {
        }
        if (this.S2) {
        }
        yz1Var = this.S1;
        if (yz1Var != null) {
        }
        nn2Var = this.N1;
        if (nn2Var != null) {
        }
        fm7Var = this.Q1;
        if (fm7Var != null) {
        }
        if (this.P1 != null) {
        }
        s98Var2 = this.E1;
        if (s98Var2.f) {
        }
        if (this.A1) {
        }
        this.A0.setVisibility(8);
        storyItem9 = this.E1.a;
        if (storyItem9 != null) {
        }
        this.B0.q(this.r1, null);
        this.B0.setVisibility(8);
        this.S0.invalidate();
        if (this.G1 != null) {
        }
        z9 = this.t1;
        ImageView imageView3222 = this.D0;
        boolean z24222 = this.I2;
        if (z9) {
        }
        this.t0.requestLayout();
        this.z0.e1.append(this.r1, i);
        if (this.A1) {
        }
        this.B0.setLivePlayer(this.z0.B0);
        this.B1 = 0;
        if (this.z0.O0 != null) {
        }
        int i15222 = this.z1;
        this.C1 = i15222;
        int i16222 = this.q1;
        this.D1 = i16222;
        if (this.z0.R0) {
        }
        z10 = this.E1.e;
        b6 b6Var322 = this.o0;
        if (z10) {
        }
        s98 s98Var14222 = this.E1;
        y9bVar5 = s98Var14222.b;
        if (y9bVar5 == null) {
        }
        this.R3 = false;
        this.s0.setTranslationX(this.o0.getVisibility() != 0 ? -hl.M(44.0f) : 0.0f);
        if (z7) {
        }
        y9bVar6 = this.E1.b;
        if (y9bVar6 == null) {
        }
        if (this.Z1 != null) {
        }
        r98 r98Var222 = this.n1;
        this.z0.getClass();
        r98Var222.a(jgb.D1, false);
        if (this.A1) {
        }
        if (this.s1) {
        }
        ff0 ff0Var222 = this.e1.b;
        s9b s9bVar3222 = this.z0.O0;
        ff0Var222.setPadding(0, 0, (s9bVar3222 != null || s9bVar3222.g() == this.D1) ? 0 : hl.M(56.0f), 0);
        ef7.s1(this.s2).j4.k(this.E1.a);
        if (!z) {
        }
        ni5Var3 = this.w0;
        if (ni5Var3 != null) {
        }
        this.z0.getClass();
        if (jgb.D1) {
        }
        i3 = 0;
        imageView = this.m0;
        if (imageView != null) {
        }
        imageView2 = this.n0;
        if (imageView2 != null) {
        }
    }

    public final void d0(Runnable runnable) {
        if (ef7.s1(this.s2).x2()) {
            i5.b(this.s2);
            return;
        }
        int i = qia.b0;
        if (i <= 0 || !this.a3) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        qia.b0 = i2;
        qia.Q(i2);
        id idVar = new id(0, this.r0, getContext());
        idVar.setTitle(xd6.M0(2131744534, null));
        idVar.m(xd6.M0(2131744535, null));
        String M0 = xd6.M0(2131746464, null);
        td tdVar = new td(runnable, (byte) 15);
        idVar.m0 = M0;
        idVar.n0 = tdVar;
        String M02 = xd6.M0(2131752562, null);
        xr7 xr7Var = new xr7((byte) 28);
        idVar.o0 = M02;
        idVar.p0 = xr7Var;
        idVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1() {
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
        int max = (int) (Math.max(hl.c1().x, hl.c1().y) / hl.p);
        String n = se4.n(max, max, "_");
        ArrayList arrayList11 = this.H3;
        arrayList11.clear();
        ArrayList arrayList12 = this.I3;
        arrayList12.clear();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.X0;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((d79) arrayList.get(i6)).b(false);
            i6++;
        }
        arrayList.clear();
        int i7 = 0;
        while (i7 < 2) {
            int i8 = this.z1;
            if (i7 == 0) {
                i = i8 - 1;
                imageReceiver = this.V0;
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
                ArrayList arrayList14 = this.m1;
                isEmpty = arrayList14.isEmpty();
                arrayList2 = this.l1;
                if (isEmpty && i >= arrayList2.size()) {
                    Q0((y9b) arrayList14.get(i - arrayList2.size()), imageReceiver, n);
                } else if (!arrayList2.isEmpty()) {
                    if (i < 0) {
                        i = i5;
                    }
                    if (i >= arrayList2.size()) {
                        i = arrayList2.size() - 1;
                    }
                    TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList2.get(i);
                    long j = this.r1;
                    storyItem3.dialogId = j;
                    y9b s = this.I1.s(j, storyItem3);
                    if (s != null) {
                        Q0(s, imageReceiver, n);
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        i4 = i5;
                        arrayList5 = arrayList;
                        i2 = i7;
                        str = null;
                        storyItem = storyItem3;
                    } else {
                        TLRPC.MessageMedia messageMedia = storyItem3.media;
                        int i10 = (messageMedia == null || !a77.J4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.Y(mp5.g(str4), n.concat("_pframe"), mp5.g(storyItem3.firstFramePath), n, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = n;
                                imageReceiver.Z(mp5.g(str4), str5, null, null, null, 0L, null, null, 0);
                                n = str5;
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
                                TLRPC.PhotoSize x = zc4.x(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                mp5 b = mp5.b(z9b.B(this.s2, storyItem3));
                                String concat = n.concat("_pframe");
                                mp5 c = mp5.c(x, storyItem3.media.getDocument());
                                storyItem = storyItem3;
                                str = null;
                                imageReceiver2.Y(b, concat, c, n, null, null, null, 0L, null, storyItem, 0);
                                i4 = z;
                            } else {
                                str = null;
                                storyItem = storyItem3;
                                TLRPC.Photo photo = messageMedia2 != null ? messageMedia2.photo : null;
                                if (photo == null || (arrayList6 = photo.sizes) == null) {
                                    imageReceiver2.f();
                                    i4 = z;
                                } else {
                                    TLRPC.PhotoSize x2 = zc4.x(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    zc4.v(800, photo.sizes);
                                    imageReceiver2.Y(null, null, mp5.i(x2, photo), n, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !a77.J4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = z9b.B(this.s2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = zc4.H(this.s2).G(storyItem);
                        }
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("?account=");
                            sb2.append(this.s2);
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
                            sb2.append(URLEncoder.encode(zc4.C(B), "UTF-8"));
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
                            arrayList7.add(Uri.parse("tg://" + zc4.s(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (cr3.d()) {
                                            zc4.H(this.s2).Y(B, storyItem, 1, 1);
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
                                d79 d79Var = new d79(this);
                                d79Var.e(k89.d(tL_mediaAreaSuggestedReaction.reaction));
                                d79Var.b(this.Q0);
                                arrayList10 = arrayList5;
                                arrayList10.add(d79Var);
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
                ImageReceiver imageReceiver3 = this.W0;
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
                    ArrayList arrayList142 = this.m1;
                    isEmpty = arrayList142.isEmpty();
                    arrayList2 = this.l1;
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
        agb agbVar = (agb) this.G1;
        jgb jgbVar = agbVar.d;
        if (qia.j() && qia.b()) {
            boolean z2 = jgbVar.H0;
            ArrayList arrayList17 = jgbVar.M0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((igb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                igb igbVar = new igb(jgbVar, jgbVar.D0, jgbVar.C0);
                igbVar.setOnSeekUpdate(new pcb((Object) agbVar, (Object) igbVar, (byte) 6));
                igbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                igbVar.document = document;
                if (document != null) {
                    je4.J.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = je4.I;
                }
                igbVar.preparePlayer(uri, jgb.D1, jgb.B1);
                arrayList17.add(igbVar);
                if (arrayList17.size() > 2) {
                    ((igb) arrayList17.remove(i13)).release(null);
                }
            }
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fc6 fc6Var;
        int i3 = lq7.y5;
        jgb jgbVar = this.z0;
        boolean z = false;
        if (i == i3 || (i == lq7.A5 && jgbVar.O0 == objArr[0])) {
            p98 p98Var = this.G1;
            if (p98Var == null || !((agb) p98Var).d.H0) {
                if (this.A1) {
                    h1();
                    if (this.q1 == 0) {
                        if (this.u2) {
                            return;
                        }
                        this.u2 = true;
                        ((agb) this.G1).j();
                        return;
                    }
                    int i4 = this.z1;
                    ArrayList arrayList = this.l1;
                    int size = arrayList.size();
                    ArrayList arrayList2 = this.m1;
                    if (i4 >= arrayList2.size() + size) {
                        this.z1 = (arrayList2.size() + arrayList.size()) - 1;
                    }
                    c1(false);
                    if (this.s1 || this.t1) {
                        i1(true);
                    }
                }
                TL_stories.PeerStories peerStories = jgbVar.Q0;
                if (peerStories != null) {
                    this.I1.U(peerStories, true);
                } else {
                    long j = this.r1;
                    if (j != 0) {
                        z9b z9bVar = this.I1;
                        TL_stories.PeerStories x = z9bVar.x(j);
                        if (x == null) {
                            x = z9bVar.y(j);
                            z = true;
                        }
                        z9bVar.U(x, z);
                    }
                }
                a8 a8Var = this.i1;
                if (a8Var != null) {
                    a8Var.animate().alpha((this.I1.L(this.r1) && this.E1.e && !qia.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == lq7.n3) {
            c1(false);
            return;
        }
        if (i == lq7.l4) {
            this.A0.b0.invalidate();
            return;
        }
        if (i == lq7.G5) {
            h0(true);
            return;
        }
        if (i == lq7.c3) {
            wx n = ef7.s1(this.s2).O1().n();
            if (n == null || !n.a(this.s2, 1) || this.G1 == null) {
                return;
            }
            qu0 qu0Var = new qu0(this, (byte) 9);
            Context X = hl.X(getContext());
            if (X == null) {
                X = LaunchActivity.H1;
            }
            ((agb) this.G1).h(new s66(n.b(), this.s2, null, X, qu0Var));
            return;
        }
        if (i == lq7.j3) {
            TL_account.RequirementToContact P2 = ef7.s1(this.s2).P2(this.r1);
            boolean z2 = this.r1 >= 0 && !wec.h(this.s2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            if (this.v1 == z2 && this.x1 == ig3.j(P2)) {
                return;
            }
            this.v1 = z2;
            this.x1 = ig3.j(P2);
            c1(false);
            h0(true);
            return;
        }
        if (i == lq7.T) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.r1 == (-((TLRPC.ChatFull) obj).id)) {
                c1(false);
                return;
            }
            return;
        }
        if (i != lq7.F2) {
            if (i == lq7.E && ((Boolean) objArr[2]).booleanValue()) {
                F0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (jgbVar == null || (fc6Var = jgbVar.B0) == null || fc6Var.j() != longValue) {
            return;
        }
        c1(false);
        m88 m88Var = this.R1;
        if (m88Var != null) {
            m88Var.P(true);
            this.R1.I2(true);
            h0(true);
        }
        h88 h88Var = this.B0;
        if (h88Var != null) {
            fc6 fc6Var2 = h88Var.Q;
            if (h88Var.I != (fc6Var2 != null ? fc6Var2.m() : 0L)) {
                h88Var.e.O(true);
            }
        }
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        uw1 uw1Var;
        Canvas canvas2;
        hn hnVar;
        hn hnVar2;
        j1();
        if (this.t1 && (hnVar2 = this.G0) != null) {
            hnVar2.setBounds(0, 0, getMeasuredWidth(), hl.M(40.0f));
        }
        if (this.t1 && (hnVar = this.H0) != null) {
            hnVar.setBounds(0, 0, getMeasuredWidth(), hl.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.k3;
        LinearLayout linearLayout = this.E0;
        u88 u88Var = this.t0;
        if (z) {
            float measuredWidth = (u88Var.getMeasuredWidth() / 2.0f) + u88Var.getX() + linearLayout.getX();
            float measuredHeight = (u88Var.getMeasuredHeight() / 2.0f) + u88Var.getY() + linearLayout.getY();
            int M = hl.M(24.0f);
            float f = M / 2.0f;
            float S1 = hl.S1(this.m3, measuredWidth - f, v43.g.getInterpolation(this.l3));
            float S12 = hl.S1(this.n3, measuredHeight - f, this.l3);
            int V1 = hl.V1(this.l3, this.o3, M);
            if (this.f3) {
                wl wlVar = this.e3;
                if (wlVar != null) {
                    float f2 = V1;
                    wlVar.setBounds((int) S1, (int) S12, (int) (S1 + f2), (int) (S12 + f2));
                    this.e3.draw(canvas);
                }
            } else {
                float f3 = V1;
                ImageReceiver imageReceiver = this.d3;
                imageReceiver.i0(S1, S12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.g3) {
            float measuredWidth2 = (u88Var.getMeasuredWidth() / 2.0f) + u88Var.getX() + linearLayout.getX();
            float measuredHeight2 = (u88Var.getMeasuredHeight() / 2.0f) + u88Var.getY() + linearLayout.getY();
            int M2 = hl.M(120.0f);
            if (this.f3) {
                yl ylVar = this.c3;
                if (ylVar != null) {
                    float f4 = M2 / 2.0f;
                    ylVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
                    this.c3.b(canvas);
                    if (this.c3.c()) {
                        this.c3.d(this);
                        this.c3 = null;
                        this.g3 = false;
                    }
                } else {
                    this.g3 = false;
                }
            } else {
                float f5 = M2;
                float f6 = f5 / 2.0f;
                float f7 = measuredWidth2 - f6;
                float f8 = measuredHeight2 - f6;
                ImageReceiver imageReceiver2 = this.b3;
                imageReceiver2.i0(f7, f8, f5, f5);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().v()) {
                    this.g3 = false;
                }
            }
        }
        m88 m88Var = this.R1;
        if (m88Var != null) {
            uw1 uw1Var2 = m88Var.n2;
            uw1 uw1Var3 = m88Var.o2;
            if (m88Var.getAlpha() == 0.0f || (uw1Var = m88Var.f1) == null || uw1Var.getParent() == null || m88Var.f1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(m88Var.f1.getX() + uw1Var2.getX() + uw1Var3.getX() + m88Var.getX(), m88Var.f1.getY() + uw1Var2.getY() + uw1Var3.getY() + m88Var.getY());
            if (m88Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, m88Var.getMeasuredWidth(), m88Var.getMeasuredHeight(), (int) (m88Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            m88Var.f1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j15 j15Var;
        float M;
        if (view == this.T2) {
            canvas.save();
            canvas.clipRect(0.0f, this.T2.getY(), getMeasuredWidth(), this.T2.getY() + this.T2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        m88 m88Var = this.R1;
        Paint paint = this.d2;
        u88 u88Var = this.t0;
        r98 r98Var = this.n1;
        if (view == m88Var) {
            float f = this.g2;
            s98 s98Var = this.E1;
            if (f > 0.0f && !s98Var.f) {
                r98Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), r98Var.l);
            }
            RectF rectF = r98Var.h;
            RectF rectF2 = r98Var.i;
            RectF rectF3 = r98Var.j;
            rectF.set(this.R1.getX(), this.R1.getY() + this.R1.getAnimatedTop() + hl.M(1.33f), this.R1.getX() + this.R1.getMeasuredWidth(), this.R1.getY() + this.R1.getMeasuredHeight());
            float M2 = hl.M(40.0f);
            if (s98Var.f) {
                M = hl.M(46.0f);
                M2 = hl.M(46.0f);
                fm7 fm7Var = this.Q1;
                if (fm7Var != null && fm7Var.getVisibility() == 0) {
                    M2 += hl.M(46.0f);
                }
            } else {
                if (this.I2) {
                    M2 += hl.M(46.0f);
                }
                if (this.J2 && this.t1) {
                    M2 += hl.M(46.0f);
                }
                if (u88Var != null && u88Var.getVisibility() == 0) {
                    M2 = (M2 - hl.M(40.0f)) + u88Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(hl.M(10.0f) + M, ((this.R1.getY() + this.R1.getMeasuredHeight()) - hl.M(5.0f)) - hl.M(38.0f), (getMeasuredWidth() - hl.M(10.0f)) - M2, (this.R1.getY() + this.R1.getMeasuredHeight()) - hl.M(5.0f));
            this.R1.setTranslationX((1.0f - this.g2) * M);
            this.R1.getEditField().setTranslationY(se4.A(1.0f, this.g2, -hl.M(2.0f), this.R1.getMeasuredHeight() > hl.M(50.0f) ? ((1.0f - this.g2) * (this.R1.getMeasuredHeight() - hl.M(50.0f))) + 0.0f : 0.0f));
            float M3 = hl.M(50.0f) / 2.0f;
            hl.W1(this.g2, rectF2, r98Var.h, rectF3);
            jl0 jl0Var = this.b2;
            if (jl0Var != null) {
                jl0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                jl0Var.s(M3);
                jl0Var.setAlpha((int) ((1.0f - this.T3) * (1.0f - this.h2) * 255.0f * getHideInterfaceAlpha()));
                jl0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.g2 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else {
            if (m88Var != null && m88Var.V0(view)) {
                float M4 = hl.M(30.0f);
                RectF rectF4 = r98Var.k;
                RectF rectF5 = r98Var.k;
                rectF4.set(0.0f, view.getY() + hl.M(1.0f), getWidth(), hl.M(20.0f) + getHeight());
                this.Q3.rewind();
                this.Q3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.Q3);
                jl0 jl0Var2 = this.c2;
                if (jl0Var2 != null) {
                    jl0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    jl0Var2.t(M4, M4, M4, M4);
                    jl0Var2.setAlpha(lq7.d4);
                    jl0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.V1 || this.R1 == null) {
                if (view == this.h3) {
                    view.setTranslationY((this.E0.getY() + (u88Var.getY() + (-(r2.getMeasuredHeight() - this.h3.getPaddingBottom())))) - hl.M(18.0f));
                } else {
                    z88 z88Var = this.S0;
                    if (view == z88Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (j15Var = this.w3) != null && !j15Var.r) {
                        RecordingCanvas i = j15Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i.drawColor(fn2.f(0.2f, -16777216, -1));
                        i.translate(z88Var.getX(), z88Var.getY());
                        view.draw(i);
                        j15Var.j();
                    }
                }
            } else {
                view.setTranslationY(((this.R1.getY() + this.R1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - hl.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0(int i) {
        this.u2 = false;
        this.L2 = true;
        this.r3 = false;
        this.t1 = false;
        this.u1 = false;
        long j = this.r1;
        q98 q98Var = this.e1;
        rb0 rb0Var = this.d1;
        if (j >= 0) {
            this.s1 = j == wec.h(this.s2).e();
            TLRPC.User X1 = ef7.s1(this.s2).X1(Long.valueOf(this.r1));
            TL_account.RequirementToContact P2 = ef7.s1(this.s2).P2(this.r1);
            this.v1 = !wec.h(this.s2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            this.x1 = ig3.j(P2);
            rb0Var.q(X1);
            q98Var.a.getImageReceiver().U(X1, rb0Var, null);
            R0(this.r1, true, false);
        } else {
            this.s1 = false;
            this.t1 = true;
            if (this.I1.g(j)) {
                this.r3 = true;
            } else {
                boolean z = g11.a;
            }
            TLRPC.Chat M0 = ef7.s1(this.s2).M0(Long.valueOf(-this.r1));
            boolean V = gd2.V(M0);
            this.u1 = !V;
            if (!V && ef7.s1(this.s2).N0(-this.r1) == null) {
                uh7.a0(this.s2).F0(-this.r1, true, new CountDownLatch(1), false, false, 0);
            }
            this.v1 = this.u1 && !gd2.q(M0);
            this.x1 = ef7.s1(this.s2).M1(this.r1);
            rb0Var.p(M0);
            q98Var.a.getImageReceiver().U(M0, rb0Var, null);
            R0(this.r1, true, false);
        }
        if (this.A1 && (this.s1 || this.t1)) {
            z9b z9bVar = this.I1;
            long j2 = this.r1;
            ik6 ik6Var = z9bVar.m;
            gnc gncVar = (gnc) ik6Var.f(j2);
            if (gncVar == null) {
                gncVar = new gnc(z9bVar.a, j2, z9bVar);
                ik6Var.k(j2, gncVar);
            }
            gncVar.b(true);
        }
        h1();
        this.z1 = i;
        if (i < 0) {
            this.z1 = 0;
        }
        this.M0 = 0L;
        this.O0 = false;
        this.y3 = null;
        this.z3 = null;
        boolean z2 = this.t1;
        z88 z88Var = this.S0;
        jgb jgbVar = this.z0;
        int i2 = 8;
        s98 s98Var = this.E1;
        if (z2) {
            r0();
            if (this.R1 == null && (this.u1 || s98Var.f)) {
                l0();
            }
            if (this.R1 != null) {
                TLRPC.Chat M02 = ef7.s1(this.s2).M0(Long.valueOf(-this.r1));
                m88 m88Var = this.R1;
                if (s98Var.f || (!A0() && this.u1 && (gd2.q(M02) || gd2.s0(M02)))) {
                    i2 = 0;
                }
                m88Var.setVisibility(i2);
                m88 m88Var2 = this.R1;
                boolean z3 = s98Var.f;
                v0(true);
                m88Var2.U1(z3);
                this.R1.b2(s98Var.f && !v0(true) && (this.l2 || this.R1.X0), true);
                lu3 editField = this.R1.getEditField();
                long j3 = this.r1;
                TL_stories.StoryItem storyItem = s98Var.a;
                jgbVar.getClass();
                editField.setText(jgb.x(j3, storyItem));
                this.R1.M1(this.s2, this.r1);
                this.R1.C2(M02, null);
            }
            hn hnVar = this.G0;
            j63 j63Var = this.r0;
            if (hnVar == null) {
                hn hnVar2 = new hn(false, false, false);
                this.G0 = hnVar2;
                u88 u88Var = this.t0;
                hnVar2.setCallback(u88Var);
                this.G0.u(j63Var.h(xrb.G6));
                this.G0.w(hl.M(14.0f));
                this.I0 = new mm(u88Var);
            }
            u88 u88Var2 = this.F0;
            if (u88Var2 != null && this.H0 == null) {
                hn hnVar3 = new hn(false, false, false);
                this.H0 = hnVar3;
                hnVar3.setCallback(u88Var2);
                this.H0.u(j63Var.h(xrb.G6));
                this.H0.w(hl.M(14.0f));
                this.J0 = new mm(u88Var2);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            this.q1 = getStoriesCount();
            z88Var.invalidate();
            invalidate();
        } else if (this.s1) {
            r0();
            boolean z4 = s98Var.f;
            u88 u88Var3 = this.M1;
            if (z4) {
                u88Var3.setVisibility(8);
                if (this.R1 == null) {
                    l0();
                }
                this.R1.setVisibility(0);
            } else {
                u88Var3.setVisibility(0);
                m88 m88Var3 = this.R1;
                if (m88Var3 != null) {
                    m88Var3.setVisibility(8);
                }
            }
            m88 m88Var4 = this.R1;
            if (m88Var4 != null) {
                boolean z5 = s98Var.f;
                v0(true);
                m88Var4.U1(z5);
                this.R1.b2(s98Var.f && !v0(true) && (this.l2 || this.R1.X0), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.p1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(jgbVar.P0));
                    if (indexOf < 0 && !this.p1.isEmpty()) {
                        if (jgbVar.P0 > ((Integer) this.p1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (jgbVar.P0 < ((Integer) b00.g(1, this.p1)).intValue()) {
                            indexOf = this.p1.size() - 1;
                        }
                    }
                    this.z1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.m1.isEmpty();
                    ArrayList arrayList2 = this.l1;
                    if (isEmpty) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i3)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i3)).id > this.I1.f.get(this.r1)) {
                                this.z1 = i3;
                                break;
                            }
                        }
                    } else {
                        this.z1 = arrayList2.size();
                    }
                }
            }
            c1(false);
            z88Var.invalidate();
            invalidate();
        } else {
            if (this.R1 == null) {
                l0();
            }
            if (this.v1 && this.W1 == null) {
                p0();
            }
            if (this.W1 != null) {
                if (this.v1 || this.w1) {
                    e1();
                }
                this.W1.setVisibility(((!this.v1 || s98Var.f) && !this.w1) ? 8 : 0);
            }
            acb acbVar = this.Z1;
            if (acbVar != null) {
                acbVar.setVisibility(8);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            m88 m88Var5 = this.R1;
            if (m88Var5 != null) {
                m88Var5.setVisibility((A0() || jfc.C(this.r1)) ? 8 : 0);
                m88 m88Var6 = this.R1;
                boolean z6 = s98Var.f;
                v0(true);
                m88Var6.U1(z6);
                this.R1.b2(s98Var.f && !v0(true) && (this.l2 || this.R1.X0), true);
                lu3 editField2 = this.R1.getEditField();
                long j4 = this.r1;
                TL_stories.StoryItem storyItem2 = s98Var.a;
                jgbVar.getClass();
                editField2.setText(jgb.x(j4, storyItem2));
                this.R1.M1(this.s2, this.r1);
                TLRPC.UserFull Y1 = ef7.s1(this.s2).Y1(this.r1);
                if (Y1 != null) {
                    this.R1.C2(null, Y1);
                } else {
                    ef7.s1(this.s2).f3(ef7.s1(this.s2).X1(Long.valueOf(this.r1)), this.p2, false, null);
                }
            }
            this.q1 = getStoriesCount();
            u88 u88Var4 = this.M1;
            if (u88Var4 != null) {
                u88Var4.setVisibility(8);
            }
            z88Var.invalidate();
            invalidate();
        }
        h0(false);
    }

    public final void e1() {
        boolean z = this.w1;
        TextView textView = this.X1;
        if (z) {
            if (textView != null) {
                textView.setText(xd6.M0(2131748569, null));
            }
            TextView textView2 = this.Y1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(xd6.M0(this.u1 ? 2131744311 : 2131744139, null));
        }
        TextView textView3 = this.Y1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.Y1.setText(xd6.M0(2131744138, null));
        }
    }

    public final void f0() {
        d98 d98Var = this.A0;
        if (d98Var.W.w()) {
            d98Var.W.e(false);
        }
    }

    public final void f1() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.p1;
        jgb jgbVar = this.z0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.m1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((y9b) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == jgbVar.P0) {
                        this.z1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.p1.indexOf(Integer.valueOf(jgbVar.P0));
            if (indexOf < 0 && !this.p1.isEmpty()) {
                if (jgbVar.P0 > ((Integer) this.p1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (jgbVar.P0 < ((Integer) b00.g(1, this.p1)).intValue()) {
                    indexOf = this.p1.size() - 1;
                }
            }
            this.z1 = i + indexOf;
        } else {
            int i3 = jgbVar.e1.get(this.r1, -1);
            this.z1 = i3;
            if (i3 == -1 && !jgbVar.N0 && (peerStories = this.k1) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.l1;
                    if (i4 >= arrayList3.size()) {
                        break;
                    }
                    if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.k1.max_read_id) {
                        this.z1 = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        if (this.z1 == -1) {
            this.z1 = 0;
        }
    }

    public final void g0() {
        if (this.A1) {
            ((agb) this.G1).d.U();
        }
    }

    public final void g1(boolean z) {
        a8 a8Var = this.t3;
        if (a8Var == null || this.s3 == null || a8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(jgb.B1 - 0.2f) < 0.05f) {
                this.t3.setSubtext(xd6.M0(2131743218, null));
            } else if (Math.abs(jgb.B1 - 0.5f) < 0.05f) {
                this.t3.setSubtext(xd6.M0(2131743220, null));
            } else if (Math.abs(jgb.B1 - 1.0f) < 0.05f) {
                this.t3.setSubtext(xd6.M0(2131743221, null));
            } else if (Math.abs(jgb.B1 - 1.5f) < 0.05f) {
                this.t3.setSubtext(xd6.M0(2131743222, null));
            } else {
                float abs = Math.abs(jgb.B1 - 2.0f);
                a8 a8Var2 = this.t3;
                if (abs < 0.05f) {
                    a8Var2.setSubtext(xd6.M0(2131743219, null));
                } else {
                    a8Var2.setSubtext(xd6.a0(null, null, 2131743223, tsa.a(jgb.B1).concat("x")));
                }
            }
        }
        this.s3.A0(z, jgb.B1);
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.p1;
    }

    public long getCurrentPeer() {
        return this.r1;
    }

    public int getListPosition() {
        return this.B1;
    }

    public Bitmap getPlayingBitmap() {
        z88 z88Var = this.S0;
        Bitmap createBitmap = Bitmap.createBitmap(z88Var.getWidth(), z88Var.getHeight(), Bitmap.Config.ARGB_8888);
        w0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.z1;
    }

    public z9b getStoriesController() {
        return ef7.s1(this.s2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.t2, this.l1.size()) + this.m1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.l1;
    }

    public final void h0(boolean z) {
        if (this.R1 != null && this.V2 && this.Q0) {
            a88 a88Var = this.E3;
            hl.r(a88Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.I1.B;
            this.R1.P(true);
            boolean z2 = this.v1;
            s98 s98Var = this.E1;
            if ((z2 && !s98Var.f) || this.w1) {
                this.a3 = false;
                this.R1.setEnabled(false);
                this.R1.W1(" ", z);
                return;
            }
            if (this.x1 > 0) {
                this.a3 = false;
                this.R1.setEnabled(true);
                this.R1.W1(h3b.S0(xd6.a0(null, null, 2131743573, xd6.E(this.x1, ','))), z);
                return;
            }
            if (!s98Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.s2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.a3 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.s2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.R1.getEditField().getPaint().measureText(xd6.a0(null, null, 2131744537, String.format(locale, "%02d:%02d", 99, 99)));
                    this.R1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.R1.getEditField().getMeasuredWidth();
                    m88 m88Var = this.R1;
                    if (f >= measuredWidth) {
                        String a0 = xd6.a0(null, null, 2131744537, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        m88Var.e = a0;
                        m88Var.f = format;
                        m88Var.y2(z);
                    } else {
                        m88Var.W1(xd6.a0(null, null, 2131744538, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    hl.e3(a88Var, 1000L);
                    return;
                }
            }
            this.a3 = false;
            this.R1.setEnabled(true);
            boolean z3 = s98Var.f;
            m88 m88Var2 = this.R1;
            if (!z3) {
                m88Var2.W1(xd6.M0(this.u1 ? 2131745969 : 2131745974, null), z);
                return;
            }
            long starsPrice = m88Var2.getStarsPrice();
            m88 m88Var3 = this.R1;
            if (starsPrice <= 0) {
                m88Var3.W1(xd6.M0(2131751962, null), z);
                return;
            }
            m88Var3.W1(h3b.Y0(false, xd6.a0(null, null, 2131751961, xd6.E((int) starsPrice, ',')), this.R1.j7), z);
            gn2 gn2Var = this.R1.j7[0];
            if (gn2Var != null) {
                gn2Var.H = 0.9f;
            }
        }
    }

    public final void h1() {
        TL_stories.PeerStories x;
        s9b s9bVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.l1;
        arrayList.clear();
        jgb jgbVar = this.z0;
        if (!jgbVar.N0) {
            ArrayList arrayList2 = this.p1;
            int i = 0;
            ArrayList arrayList3 = this.m1;
            if (arrayList2 != null && (s9bVar = jgbVar.O0) != null) {
                if (s9bVar instanceof m9b) {
                    arrayList3.clear();
                    ArrayList E = ef7.s1(this.s2).O1().E(this.r1);
                    String str = ((m9b) jgbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            y9b y9bVar = (y9b) E.get(i2);
                            zbb zbbVar = y9bVar.c;
                            if (zbbVar != null && !zbbVar.g && TextUtils.equals(zbbVar.K0, str)) {
                                arrayList3.add(y9bVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.p1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    a77 f = jgbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (jgbVar.O0 != null) {
                while (i < jgbVar.O0.i.size()) {
                    arrayList.add(((a77) jgbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = jgbVar.Q0;
                if (peerStories == null || ig3.n(peerStories.peer) != this.r1) {
                    x = this.I1.x(this.r1);
                    this.k1 = x;
                    if (x == null) {
                        x = this.I1.y(this.r1);
                        this.k1 = x;
                    }
                } else {
                    x = jgbVar.Q0;
                    this.k1 = x;
                }
                this.t2 = 0;
                if (x != null) {
                    this.t2 = x.stories.size();
                    arrayList.addAll(this.k1.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.I1.E(this.r1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        } else if (!jgbVar.S0) {
            arrayList.add(jgbVar.T0);
        }
        this.q1 = getStoriesCount();
    }

    public final boolean i0() {
        byte b = 1;
        if (this.i3) {
            if (this.h3.getReactionsWindow() == null) {
                W0(false);
                return true;
            }
            int i = this.o2;
            w79 w79Var = this.h3;
            if (i > 0) {
                hl.u1(w79Var.getReactionsWindow().c);
                return true;
            }
            w79Var.getReactionsWindow().d();
            return true;
        }
        x88 x88Var = this.Z0;
        if (x88Var != null) {
            ni5 ni5Var = x88Var.c;
            if (ni5Var != null) {
                ni5Var.f(true);
                x88Var.c = null;
            }
            x88Var.b = null;
            x88Var.invalidate();
            x88Var.b(false);
        }
        d98 d98Var = this.A0;
        if (d98Var.W.w()) {
            d98Var.W.e(false);
            return true;
        }
        ni5 ni5Var2 = this.v0;
        if (ni5Var2 != null) {
            ni5Var2.f(true);
        }
        ni5 ni5Var3 = this.w0;
        if (ni5Var3 != null) {
            ni5Var3.f(true);
        }
        oi5 oi5Var = this.M2;
        if (oi5Var != null) {
            oi5Var.a();
        }
        o98 o98Var = this.j1;
        if (o98Var != null && o98Var.a) {
            o98Var.a();
            return true;
        }
        m88 m88Var = this.R1;
        if (m88Var != null && m88Var.W0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
            boolean z = this.R1.d1;
            id idVar = alertDialog$Builder.a;
            if (z) {
                idVar.S = xd6.M0(2131751352, null);
                idVar.U = xd6.M0(2131751353, null);
            } else {
                idVar.S = xd6.M0(2131751349, null);
                idVar.U = xd6.M0(2131751350, null);
            }
            alertDialog$Builder.j(xd6.M0(2131751351, null), new y78(this, b));
            alertDialog$Builder.g(xd6.M0(2131751728, null), null);
            ((agb) this.G1).h(idVar);
            return true;
        }
        w79 w79Var2 = this.V1;
        if (w79Var2 != null && w79Var2.getReactionsWindow() != null && !this.V1.getReactionsWindow().r) {
            this.V1.getReactionsWindow().d();
            return true;
        }
        m88 m88Var2 = this.R1;
        if (m88Var2 != null && m88Var2.U0()) {
            int i2 = this.o2;
            m88 m88Var3 = this.R1;
            if (i2 > 0) {
                hl.u1(m88Var3.getEmojiView());
                return true;
            }
            m88Var3.O0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < hl.M(20.0f)) {
            if (d98Var.getVisibility() != 0 || d98Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            d98Var.D();
            this.W2 = false;
            this.S0.invalidate();
            return true;
        }
        m88 m88Var4 = this.R1;
        if (m88Var4 != null) {
            long j = this.r1;
            TL_stories.StoryItem storyItem = this.E1.a;
            Editable editText = m88Var4.getEditText();
            this.z0.getClass();
            jgb.N(j, storyItem, editText);
        }
        hl.u1(this.R1);
        return true;
    }

    public final void i1(boolean z) {
        int i;
        pz1 pz1Var;
        boolean z2;
        int i2;
        s98 s98Var = this.E1;
        TL_stories.StoryItem storyItem = s98Var.a;
        if (storyItem == null) {
            storyItem = s98Var.c;
        }
        boolean z3 = this.t1;
        if (z3 || this.s1) {
            if (storyItem == null) {
                this.q2.setText("");
                this.v2.setVisibility(8);
                this.r2.setVisibility(8);
                return;
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            jgb jgbVar = this.z0;
            u88 u88Var = this.t0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.q2.setText(jgbVar.O0 == null ? xd6.M0(2131747846, null) : xd6.M0(2131747845, null));
                    this.q2.setTranslationX(hl.M(16.0f));
                    this.r2.setVisibility(8);
                    this.v2.setVisibility(8);
                } else {
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= storyItem.views.recent_viewers.size()) {
                            i = i3;
                            break;
                        }
                        TLObject b2 = ef7.s1(this.s2).b2(storyItem.views.recent_viewers.get(i4).longValue());
                        if (b2 != null) {
                            this.r2.b(i5, this.s2, b2);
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
                        pz1Var = this.r2;
                        if (i6 >= i) {
                            break;
                        }
                        pz1Var.b(i6, this.s2, null);
                        i6++;
                    }
                    pz1Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        gn2 gn2Var = new gn2(R.drawable.mini_views_likes, 0);
                        gn2Var.y = -53704;
                        gn2Var.n = hl.M(0.2f);
                        spannableStringBuilder.setSpan(gn2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        gn2 gn2Var2 = new gn2(R.drawable.mini_repost_story, 0);
                        gn2Var2.y = -14161823;
                        gn2Var2.n = hl.M(0.2f);
                        spannableStringBuilder.setSpan(gn2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.q2.setText(spannableStringBuilder);
                    pz1 pz1Var2 = this.r2;
                    if (i5 == 0) {
                        pz1Var2.setVisibility(8);
                        this.q2.setTranslationX(hl.M(16.0f));
                    } else {
                        pz1Var2.setVisibility(0);
                        this.q2.setTranslationX(hl.M(10.0f) + dp1.h(i5, 1, hl.M(20.0f), hl.M(24.0f) + hl.M(13.0f)));
                    }
                    this.v2.setVisibility(0);
                }
                u88Var.getLayoutParams().width = hl.M(40.0f);
                this.E0.requestLayout();
                return;
            }
            if (storyViews == null) {
                storyViews = new TL_stories.TL_storyViews();
                storyItem.views = storyViews;
            }
            if (storyViews.views_count <= 0) {
                storyViews.views_count = 1;
            }
            hn hnVar = this.H0;
            if (hnVar == null || (i2 = storyViews.forwards_count) <= 0) {
                this.L0 = false;
            } else {
                hnVar.t(Integer.toString(i2), z && this.L0, true);
                this.L0 = true;
            }
            int i7 = storyItem.views.reactions_count;
            if (i7 > 0) {
                this.G0.t(Integer.toString(i7), z && this.K0, true);
                this.K0 = true;
                z2 = true;
            } else {
                this.K0 = false;
                z2 = false;
            }
            if (!z) {
                this.I0.e(true, z2 ? 1.0f : 0.0f);
                mm mmVar = this.J0;
                if (mmVar != null) {
                    mmVar.e(true, this.L0 ? 1.0f : 0.0f);
                }
            }
            TLRPC.Chat M0 = ef7.s1(this.s2).M0(Long.valueOf(-this.r1));
            if (!(this.u1 && (gd2.q(M0) || gd2.s0(M0))) && storyItem.views.views_count > 0) {
                this.q2.setText(jgbVar.O0 == null ? xd6.M0(2131747846, null) : xd6.M0(2131747845, null));
                this.q2.setTranslationX(hl.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new gn2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) hl.p0(storyItem.views.views_count, 0));
                this.q2.setText(spannableStringBuilder2);
            } else {
                this.q2.setText("");
            }
            u88Var.getLayoutParams().width = (int) (hl.M(40.0f) + (this.K0 ? this.G0.d + hl.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.M1.getLayoutParams()).rightMargin = hl.M(40.0f) + u88Var.getLayoutParams().width;
            u88 u88Var2 = this.F0;
            if (u88Var2 != null) {
                u88Var2.getLayoutParams().width = (int) (hl.M(40.0f) + (this.L0 ? this.H0.d + hl.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.M1.getLayoutParams()).rightMargin += u88Var2.getLayoutParams().width;
                u88Var2.requestLayout();
            }
            this.M1.requestLayout();
            u88Var.requestLayout();
            this.r2.setVisibility(8);
            this.v2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = s98Var.a;
            x88 x88Var = this.Z0;
            if (storyItem2 == null) {
                x88Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < x88Var.getChildCount(); i8++) {
                if (x88Var.getChildAt(i8) instanceof ydb) {
                    ((ydb) x88Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void j0() {
        if (this.y2 == null) {
            g41 g41Var = new g41(this, getContext(), this.r0);
            this.y2 = g41Var;
            g41Var.W3 = new q88(this);
            g41Var.d2.getClass();
            ChatAttachAlertPhotoLayout.i0();
            g41 g41Var2 = this.y2;
            g41Var2.Q1 = true;
            g41Var2.a1();
            g41 g41Var3 = this.y2;
            g41Var3.R1 = new r88(this);
            g41Var3.V0().setText(this.R1.getFieldText());
        }
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    public final void j1() {
        /*
            Method dump skipped, instructions count: 1591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t98.j1():void");
    }

    public final void k0() {
        if (this.N1 != null || getContext() == null) {
            return;
        }
        nn2 nn2Var = new nn2(getContext(), this.x3);
        this.N1 = nn2Var;
        nn2Var.setOnClickListener(new b88(this, (byte) 5));
        addView(this.N1, rwe.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void l0() {
        j63 j63Var = this.r0;
        m88 m88Var = new m88(this, hl.X(getContext()), this, new pu0(j63Var, (byte) 4));
        this.R1 = m88Var;
        lu3 editField = m88Var.getEditField();
        editField.getClass();
        du3 du3Var = new du3(editField, (byte) 0);
        editField.u0 = du3Var;
        du3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        du3 du3Var2 = new du3(editField, (byte) 1);
        editField.v0 = du3Var2;
        du3Var2.b = 5;
        du3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.R1.getEditField().setScaleX(0.0f);
        this.R1.setOverrideKeyboardAnimation(true);
        this.R1.setClipChildren(false);
        this.R1.setDelegate(new n88(this));
        setDelegate(this.R1);
        m88 m88Var2 = this.R1;
        m88Var2.i6 = false;
        m88Var2.j6 = true;
        if (this.E1.f) {
            m88Var2.G1(false, false, false);
        } else {
            m88Var2.G1(true, true, false);
        }
        this.R1.updateColors();
        m88 m88Var3 = this.R1;
        m88Var3.k6 = true;
        addView(m88Var3, rwe.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.D3 != null) {
            this.R1.I2(false);
        }
        this.R1.v3 = this.p2;
        c30 c30Var = this.C2;
        ((ArrayList) c30Var.g).add(this.S0);
        ((ArrayList) c30Var.g).add(this);
        if (this.Q0) {
            this.R1.j1();
        }
        h0(false);
        if (A0()) {
            this.R1.setVisibility(8);
        }
        yz1 yz1Var = new yz1(getContext(), j63Var, this.x3, this.v3);
        this.S1 = yz1Var;
        yz1Var.setOnClickListener(new y78(this, (byte) 2));
        addView(this.S1, rwe.e(57, lq7.W4, 85));
        this.S1.setVisibility(8);
        this.R1.setSideButtonsForAttach(this.S1);
        this.y0 = getChildCount();
    }

    public final void m0() {
        if (this.Z1 != null) {
            return;
        }
        acb acbVar = new acb(getContext(), this.r0);
        this.Z1 = acbVar;
        acbVar.setOnClickListener(new b88(this, (byte) 7));
        this.Z1.setAlpha(0.0f);
        this.Z1.setVisibility(8);
        addView(this.Z1, rwe.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void n0() {
        if (this.Q1 != null || getContext() == null) {
            return;
        }
        fm7 fm7Var = new fm7(getContext(), this.x3);
        this.Q1 = fm7Var;
        fm7Var.setOnClickListener(new b88(this, (byte) 9));
        fm7 fm7Var2 = this.Q1;
        fc6 fc6Var = fc6.N;
        boolean z = true;
        fm7Var2.b(fc6Var != null && fc6Var.r(), false);
        fm7 fm7Var3 = this.Q1;
        fc6 fc6Var2 = fc6.N;
        if (fc6Var2 != null && !fc6Var2.G) {
            z = false;
        }
        fm7Var3.a(z, false);
        addView(this.Q1, rwe.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void o0() {
        if (this.P1 != null || getContext() == null) {
            return;
        }
        this.O1 = new ey7(getContext(), this.s2);
        fy7 fy7Var = new fy7(getContext(), this.O1, this.x3);
        this.P1 = fy7Var;
        fy7Var.setOnClickListener(new b88(this, (byte) 10));
        this.P1.setOnLongClickListener(new d88(this, (byte) 1));
        addView(this.P1, rwe.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.O1, rwe.d(lq7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Q0 = true;
        this.U0.I();
        this.W0.I();
        this.V0.I();
        this.b3.I();
        this.d3.I();
        m88 m88Var = this.R1;
        if (m88Var != null) {
            m88Var.j1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X0;
            if (i >= arrayList.size()) {
                lq7.f(this.s2).b(this, lq7.T);
                lq7.f(this.s2).b(this, lq7.F2);
                lq7.f(this.s2).b(this, lq7.y5);
                lq7.f(this.s2).b(this, lq7.n3);
                lq7.f(this.s2).b(this, lq7.A5);
                lq7.f(this.s2).b(this, lq7.G5);
                lq7.f(this.s2).b(this, lq7.c3);
                lq7.f(this.s2).b(this, lq7.j3);
                lq7.f(this.s2).b(this, lq7.E);
                lq7.e().b(this, lq7.l4);
                return;
            }
            ((d79) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q0 = false;
        this.U0.K();
        this.W0.K();
        this.V0.K();
        this.b3.K();
        this.d3.K();
        m88 m88Var = this.R1;
        if (m88Var != null) {
            m88Var.i1();
        }
        wl wlVar = this.e3;
        if (wlVar != null) {
            wlVar.o(this);
            this.e3 = null;
        }
        yl ylVar = this.c3;
        if (ylVar != null) {
            ylVar.d(this);
            this.c3 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.X0;
            if (i >= arrayList.size()) {
                lq7.f(this.s2).n(this, lq7.T);
                lq7.f(this.s2).n(this, lq7.F2);
                lq7.f(this.s2).n(this, lq7.y5);
                lq7.f(this.s2).n(this, lq7.n3);
                lq7.f(this.s2).n(this, lq7.A5);
                lq7.f(this.s2).n(this, lq7.G5);
                lq7.f(this.s2).n(this, lq7.c3);
                lq7.f(this.s2).n(this, lq7.j3);
                lq7.f(this.s2).n(this, lq7.E);
                lq7.e().n(this, lq7.l4);
                return;
            }
            ((d79) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // rqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.n1.d.setBounds(0, 0, getMeasuredWidth(), hl.M(72.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x042b  */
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
        w79 w79Var;
        o88 o88Var;
        jgb jgbVar = this.z0;
        if (jgbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = hl.m;
        }
        byte b = 0;
        if (this.A1 && this.P2 == null) {
            this.o2 = ((agb) this.G1).d.q0;
        } else {
            this.o2 = 0;
        }
        int size = jgbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.o2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.o2 < hl.M(20.0f)) {
            this.o2 = 0;
        }
        int i3 = this.o2;
        w79 w79Var2 = this.h3;
        if (w79Var2 == null || w79Var2.getReactionsWindow() == null || this.h3.getReactionsWindow().r) {
            m88 m88Var = this.R1;
            if (m88Var != null && (m88Var.U0() || this.R1.Z3)) {
                int measuredHeight = this.R1.getEmojiView().getMeasuredHeight();
                m88 m88Var2 = this.R1;
                if (measuredHeight == 0) {
                    i3 = m88Var2.getEmojiPadding();
                } else if (m88Var2.o4) {
                    m88Var2.Q();
                    i3 = this.R1.getStickersExpandedHeight();
                } else {
                    i3 = m88Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.h3.getReactionsWindow().c.animate().translationY(-this.o2).setDuration(250L).setInterpolator(hb.w).start();
            i3 = 0;
        }
        boolean z2 = this.l2;
        int i4 = this.e2;
        q98 q98Var = this.e1;
        byte b2 = 1;
        if (i4 != i3) {
            this.l2 = false;
            s98 s98Var = this.E1;
            if (i3 <= 0 || !this.A1) {
                f = 8.0f;
                m88 m88Var3 = this.R1;
                if (m88Var3 != null) {
                    jgb.N(this.r1, s98Var.a, m88Var3.getEditText());
                }
            } else {
                this.l2 = true;
                this.Y2 = false;
                this.j2 = i3;
                if (this.V1 == null) {
                    f = 8.0f;
                    w79 w79Var3 = new w79(1, this.s2, new pu0(this.r0, (byte) 6), getContext(), LaunchActivity.Q());
                    this.V1 = w79Var3;
                    w79Var3.setHint(xd6.M0(this.u1 ? 2131744312 : 2131744149, null));
                    w79 w79Var4 = this.V1;
                    w79Var4.O0 = true;
                    addView(w79Var4, this.y0, rwe.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.V1.setDelegate(new w88(this));
                    this.V1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.V1.setFragment(LaunchActivity.Q());
                this.V1.setHint(xd6.M0(this.u1 ? 2131744312 : 2131744149, null));
                g89 g89Var = g89.B;
                if (g89Var != null) {
                    g89Var.l = true;
                }
                g89 g89Var2 = g89.C;
                if (g89Var2 != null) {
                    g89Var2.l = true;
                }
            }
            m88 m88Var4 = this.R1;
            if (m88Var4 != null) {
                m88Var4.b2(s98Var.f && !v0(true) && this.l2, true);
            }
            if (this.l2 && (o88Var = this.T2) != null) {
                o88Var.setVisibility(0);
            }
            if (!this.l2 && (w79Var = this.V1) != null) {
                w79Var.k();
            }
            q98Var.setEnabled(!this.l2);
            if (this.R1 != null) {
                hl.U3(null, !this.l2, 0.1f, true, true);
            }
            if (this.A1 && this.l2) {
                jgb jgbVar2 = ((agb) this.G1).d;
                if (!jgbVar2.y) {
                    jgbVar2.y = true;
                    jgbVar2.U();
                }
            }
            this.e2 = i3;
            ValueAnimator valueAnimator = this.f2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.D2.d();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x2, i3);
            this.f2 = ofFloat;
            ofFloat.addUpdateListener(new e88(this, b));
            this.f2.addListener(new k88(this, b2));
            boolean z3 = this.l2;
            ValueAnimator valueAnimator2 = this.f2;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.f2.setInterpolator(hb.w);
                jgbVar.h();
            } else {
                valueAnimator2.setDuration(500L);
                this.f2.setInterpolator(v43.h);
            }
            this.f2.start();
            boolean z4 = this.l2;
            if (z4 != z2) {
                if (z4) {
                    ep epVar = this.F1;
                    Canvas canvas = (Canvas) epVar.b;
                    Bitmap bitmap = (Bitmap) epVar.c;
                    w0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (hl.B(hl.J0(bitmap)) < 0.15f) {
                        canvas.drawColor(fn2.o(-1, lq7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (s98Var.f) {
                        ni5 ni5Var = this.T1;
                        if (ni5Var != null) {
                            if (!ni5Var.W) {
                                removeView(ni5Var);
                            }
                        }
                        if (!v0(true) && ef7.e1().getInt("taptostoryhighlighthint", 0) < 3) {
                            ef7.e1().edit().putInt("taptostoryhighlighthint", ef7.e1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            ni5 ni5Var2 = new ni5(getContext(), 3);
                            this.T1 = ni5Var2;
                            ni5Var2.u(xd6.M0(2131748559, null));
                            this.T1.setPadding(hl.M(f), 0, hl.M(f), 0);
                            ni5 ni5Var3 = this.T1;
                            ni5Var3.L = Layout.Alignment.ALIGN_OPPOSITE;
                            ni5Var3.r0 = new i58(this, ni5Var2, (byte) 4);
                            addView(ni5Var3, rwe.e(-1, 100, 87));
                            this.T1.w();
                            j1();
                        }
                    }
                } else {
                    m88 m88Var5 = this.R1;
                    if (m88Var5 != null) {
                        m88Var5.getEditField().clearFocus();
                    }
                    ni5 ni5Var4 = this.T1;
                    if (ni5Var4 != null) {
                        ni5Var4.f(true);
                    }
                }
                this.k2 = true;
            } else {
                this.k2 = false;
            }
        } else {
            f = 8.0f;
        }
        m88 m88Var6 = this.R1;
        if (m88Var6 != null && m88Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.R1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        z88 z88Var = this.S0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) z88Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > hl.M(64.0f);
        this.n2 = z5;
        int M2 = (size - ((z5 ? hl.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.n2) {
            this.A2 = (((-M2) + size) - size2) - hl.M(64.0f);
        } else {
            this.A2 = ((-M2) + size) - size2;
        }
        if (this.n2 != this.m2) {
            z88Var.setLayoutParams(layoutParams2);
        }
        u88 u88Var = this.M1;
        if (u88Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) u88Var.getLayoutParams();
            if (this.n2) {
                layoutParams3.topMargin = hl.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - hl.M(48.0f);
            }
        }
        xb xbVar = this.R2;
        if (xbVar != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) xbVar.getLayoutParams();
            boolean z6 = this.n2;
            xb xbVar2 = this.R2;
            if (z6) {
                c = 0;
                xbVar2.setTextColor(fn2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = hl.M(12.0f) + M2 + size2;
                rVar = this.z2;
                if (rVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) rVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = jl9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = hl.M(64.0f) + i3;
                    }
                }
                z = this.n2;
                d98 d98Var = this.A0;
                LinearLayout linearLayout = this.E0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - hl.M(12.0f)) - hl.M(40.0f);
                    int M3 = this.s1 ? hl.M(40.0f) : hl.M(56.0f);
                    ((FrameLayout.LayoutParams) d98Var.getLayoutParams()).bottomMargin = M3;
                    if (this.m2 != this.n2) {
                        d98Var.setLayoutParams((FrameLayout.LayoutParams) d98Var.getLayoutParams());
                    }
                    d98Var.u0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = hl.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) d98Var.getLayoutParams()).bottomMargin = hl.M(f);
                    if (this.m2 != this.n2) {
                        d98Var.setLayoutParams((FrameLayout.LayoutParams) d98Var.getLayoutParams());
                    }
                    d98Var.u0 = hl.M(f);
                }
                this.L2 = true;
                M = hl.M(48.0f);
                if (this.s0.getVisibility() == 0) {
                    M += hl.M(60.0f);
                }
                if (this.o0.getVisibility() == 0) {
                    M += hl.M(40.0f);
                }
                ff0 ff0Var = q98Var.b;
                TextView[] textViewArr = q98Var.c;
                layoutParams = (FrameLayout.LayoutParams) ff0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    q98Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.m2 = this.n2;
            }
            xbVar2.setTextColor(fn2.o(-1, lq7.U2));
            layoutParams4.topMargin = ((M2 + size2) - hl.M(12.0f)) - hl.M(40.0f);
        }
        c = 0;
        rVar = this.z2;
        if (rVar != null) {
        }
        z = this.n2;
        d98 d98Var2 = this.A0;
        LinearLayout linearLayout2 = this.E0;
        if (z) {
        }
        this.L2 = true;
        M = hl.M(48.0f);
        if (this.s0.getVisibility() == 0) {
        }
        if (this.o0.getVisibility() == 0) {
        }
        ff0 ff0Var2 = q98Var.b;
        TextView[] textViewArr2 = q98Var.c;
        layoutParams = (FrameLayout.LayoutParams) ff0Var2.getLayoutParams();
        if (layoutParams.rightMargin != M) {
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.m2 = this.n2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.g2 = -1.0f;
        this.L2 = true;
        invalidate();
    }

    public final void p0() {
        if (this.W1 != null) {
            return;
        }
        if (this.R1 == null) {
            l0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.W1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(R.drawable.mini_switch_lock);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.X1 = textView;
        textView.setTextColor(-8026747);
        this.X1.setTextSize(1, 16.0f);
        this.X1.setText(xd6.M0(this.u1 ? 2131744311 : 2131744139, null));
        TextView textView2 = new TextView(getContext());
        this.Y1 = textView2;
        textView2.setTextColor(-1);
        this.Y1.setTextSize(1, 12.0f);
        TextView textView3 = this.Y1;
        int M = hl.M(40.0f);
        textView3.setBackground(xrb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.Y1.setGravity(17);
        c3f.a(this.Y1);
        this.Y1.setText(xd6.M0(2131744138, null));
        this.Y1.setPadding(hl.M(7.0f), 0, hl.M(7.0f), 0);
        this.W1.addView(imageView, rwe.t(22, 22, 16, 12, 1, 4, 0));
        this.W1.addView(this.X1, rwe.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.W1.addView(this.Y1, rwe.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.R1.addView(this.W1, rwe.d(-1, -1.0f, lq7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void q0() {
        if (this.R2 != null) {
            return;
        }
        xb xbVar = new xb(getContext(), (byte) 29);
        this.R2 = xbVar;
        xbVar.setTextSize(1, 14.0f);
        this.R2.setTextColor(fn2.f(0.5f, -16777216, -1));
        this.R2.setGravity(19);
        this.R2.setText(xd6.M0(2131744137, null));
        addView(this.R2, rwe.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0() {
        if (this.M1 != null) {
            return;
        }
        u88 u88Var = new u88(this, getContext(), (byte) 0);
        this.M1 = u88Var;
        u88Var.setClickable(true);
        addView(this.M1, rwe.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        b81 b81Var = new b81(this, getContext());
        this.v2 = b81Var;
        b81Var.setOnClickListener(new b88(this, (byte) 8));
        this.M1.addView(this.v2, rwe.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        pz1 pz1Var = new pz1((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.r2 = pz1Var;
        pz1Var.setAvatarsTextSize(hl.M(18.0f));
        this.M1.addView(this.r2, rwe.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.q2 = textView;
        textView.setTextSize(1, 14.0f);
        this.q2.setTextColor(-1);
        this.M1.addView(this.q2, rwe.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.n1.s);
        b81 b81Var2 = this.v2;
        int M = hl.M(15.0f);
        int o = fn2.o(-1, lq7.E1);
        b81Var2.setBackground(xrb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(xrb.N(fn2.o(-1, lq7.E1), -hl.M(2.0f), -hl.M(2.0f)));
    }

    public final void s0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (A0() || this.E1.f) {
            return;
        }
        boolean p = wec.h(this.s2).p();
        j63 j63Var = this.r0;
        if (p) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, xd6.M0(2131744536, null), false, j63Var).setOnClickListener(new b88(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(fn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        i88 i88Var = new i88(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, xd6.M0(2131744536, null), false, j63Var);
        c.setOnClickListener(new b88(this, (byte) 13));
        c.setIcon(i88Var);
    }

    public void setAccount(int i) {
        this.s2 = i;
        this.I1 = ef7.s1(i).e0;
        this.a1.b = i;
        w79 w79Var = this.V1;
        if (w79Var != null) {
            w79Var.setCurrentAccount(i);
            this.V1.m(null, null, true);
        }
        w79 w79Var2 = this.h3;
        if (w79Var2 != null) {
            w79Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        O0(0L, z);
    }

    public void setDelegate(p98 p98Var) {
        this.G1 = p98Var;
    }

    public void setIsVisible(boolean z) {
        if (this.V2 != z) {
            this.V2 = z;
            if (z) {
                this.U0.i1 = 1.0f;
                h0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.A1) {
            this.B2 = z;
            invalidate();
        }
    }

    public void setOffset(float f) {
        boolean z = f == 0.0f;
        if (this.R0 != z) {
            this.R0 = z;
            this.S0.invalidate();
            if (this.A1 && this.z0.a && Build.VERSION.SDK_INT < 33) {
                wk7 wk7Var = this.L3;
                if (z) {
                    hl.r(wk7Var);
                    hl.e3(wk7Var, 250L);
                } else {
                    hl.r(wk7Var);
                    jgb jgbVar = ((agb) this.G1).d;
                    jgbVar.l1 = true;
                    jgbVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.H1 != z) {
            this.H1 = z;
            nl nlVar = this.U0;
            if (z) {
                nlVar.x0();
                nlVar.u0 = false;
            } else {
                nlVar.w0(false);
                nlVar.u0 = true;
            }
            this.N0 = 0L;
            this.S0.invalidate();
        }
    }

    public final void t0() {
        if (this.Q2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(hl.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(xd6.M0(2131744099, null));
        int i = xrb.G6;
        j63 j63Var = this.r0;
        vsb.X(textView, i, j63Var);
        TextView textView2 = new TextView(getContext());
        c3f.a(textView2);
        textView2.setText(xd6.M0(2131754215, null));
        int i2 = xrb.Ji;
        vsb.X(textView2, i2, j63Var);
        textView2.setPadding(hl.M(16.0f), hl.M(12.0f), hl.M(16.0f), hl.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(hl.o());
        textView2.setTextSize(1, 15.0f);
        int M = hl.M(8.0f);
        int i3 = xrb.Fi;
        int v0 = xrb.v0(i3, j63Var);
        int o = fn2.o(xrb.v0(i2, j63Var), 30);
        hf0 i0 = xrb.i0(M, M, M, M, v0, o, o);
        rsb M2 = vsb.M(i3);
        rsb g = vsb.g(i2, 30);
        textView2.setBackground(i0);
        vsb.j(textView2, i0, M2, g, j63Var);
        textView2.setOnClickListener(new b88(this, (byte) 6));
        linearLayout.addView(textView, rwe.o(-1, -2));
        linearLayout.addView(textView2, rwe.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, rwe.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.S0.addView(frameLayout);
        this.Q2 = frameLayout;
    }

    public final void u0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.r0, getContext());
        String M0 = xd6.M0(A0() ? 2131751521 : 2131751444, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(A0() ? 2131751522 : 2131751445, null);
        alertDialog$Builder.j(xd6.M0(2131751555, null), new y78(this, b));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new xr7((byte) 27));
        ((agb) this.G1).h(idVar);
        idVar.h();
    }

    public final boolean v0(boolean z) {
        fc6 fc6Var;
        TLRPC.Peer l;
        long e = wec.h(this.s2).e();
        long j = this.r1;
        jgb jgbVar = this.z0;
        if (j >= 0) {
            if (jgbVar == null || (fc6Var = jgbVar.B0) == null || !fc6Var.o()) {
                return false;
            }
            return !z || (l = jgbVar.B0.l()) == null || this.r1 == ig3.n(l) || ig3.n(l) == e || this.r1 == e;
        }
        fc6 fc6Var2 = jgbVar.B0;
        if (fc6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = fc6Var2.l();
        TLRPC.Chat M0 = ef7.s1(this.s2).M0(Long.valueOf(-this.r1));
        if (jgbVar.B0.o() || gd2.w(14, M0)) {
            return l2 == null || this.r1 == ig3.n(l2) || ig3.n(l2) == wec.h(this.s2).e();
        }
        return false;
    }

    public final void w0(Canvas canvas, int i, int i2) {
        c30 c30Var = this.C2;
        if (((ix) c30Var.e) != null) {
            if (((SurfaceView) c30Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    hl.z0((SurfaceView) c30Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) c30Var.f;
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
        z88 z88Var = this.S0;
        canvas.scale(i / z88Var.getMeasuredWidth(), i2 / z88Var.getMeasuredHeight());
        this.U0.h(canvas, null);
        canvas.restore();
    }

    public final void x0(sdb sdbVar, TL_stories.StoryItem storyItem) {
        p98 p98Var = this.G1;
        udb udbVar = new udb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.r0);
        udbVar.S0(sdbVar);
        kr1 kr1Var = udbVar.l1;
        if (kr1Var != null) {
            for (View view : kr1Var.getViewPages()) {
                if (view instanceof pdb) {
                    ((pdb) view).f(false);
                }
            }
        }
        udbVar.M0(true);
        udbVar.N1 = new yo6(this, storyItem, (byte) 27);
        ((agb) p98Var).h(udbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.V1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y0(ViewGroup viewGroup, float f, float f2, boolean z) {
        ni5 ni5Var;
        c30 c30Var;
        ix ixVar;
        if (viewGroup != null) {
            ni5 ni5Var2 = this.v0;
            if ((ni5Var2 == null || !ni5Var2.W) && ((ni5Var = this.w0) == null || !ni5Var.W)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        d98 d98Var = this.A0;
                        if (childAt == d98Var) {
                            Rect rect = hl.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                bbb bbbVar = d98Var.b0;
                                if (bbbVar.x == 1.0f && !d98Var.s0) {
                                    if (top > bbbVar.getTranslationY() + (d98Var.r0.getTop() - d98Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = hl.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.S0 || (c30Var = this.C2) == null || (ixVar = (ix) c30Var.e) == null || !y0(ixVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            x88 x88Var = this.Z0;
                            if (childAt == x88Var && x88Var.b == null && (f < hl.M(60.0f) || f > viewGroup.getMeasuredWidth() - hl.M(60.0f))) {
                                Matrix matrix = x88Var.e;
                                float[] fArr = x88Var.f;
                                for (int i2 = 0; i2 < x88Var.getChildCount(); i2++) {
                                    View childAt2 = x88Var.getChildAt(i2);
                                    if (childAt2 != x88Var.d && (childAt2 instanceof ydb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                h88 h88Var = this.B0;
                                if (childAt == h88Var) {
                                    nsb nsbVar = h88Var.f;
                                    fu fuVar = h88Var.c;
                                    nsb nsbVar2 = h88Var.f;
                                    nsbVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - h88Var.getX()) - nsbVar2.getX()), (int) ((f2 - h88Var.getY()) - nsbVar2.getY()))) {
                                        if (h88Var.g0) {
                                            continue;
                                        } else if (!this.l2) {
                                            if (f2 <= h88Var.r() + h88Var.getY() && fuVar.F(f, (f2 - h88Var.getY()) - fuVar.getY()) == null) {
                                            }
                                        }
                                    }
                                } else {
                                    if (this.l2) {
                                        if (childAt == this.R1 && f2 > rect2.top) {
                                        }
                                    }
                                    if (!z) {
                                        if (rect2.contains((int) f, (int) f2)) {
                                            if (!childAt.isClickable()) {
                                            }
                                            if (childAt.isEnabled()) {
                                            }
                                            m88 m88Var = this.R1;
                                            if (m88Var != null && childAt == m88Var.getRecordCircle()) {
                                            }
                                        }
                                    }
                                    if (childAt.isEnabled() && (childAt instanceof ViewGroup) && y0((ViewGroup) childAt, f - childAt.getX(), f2 - childAt.getY(), z)) {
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

    public final boolean z0(View view, MotionEvent motionEvent) {
        float x = getX();
        z88 z88Var = this.S0;
        float x2 = view.getX() + z88Var.getX() + x;
        float y = view.getY() + z88Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }
}
