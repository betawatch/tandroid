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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class ff8 extends nwa implements ov7 {
    public static final /* synthetic */ int F3 = 0;
    public boolean A0;
    public p38 A1;
    public ee8 A2;
    public float A3;
    public boolean B0;
    public gq7 B1;
    public FrameLayout B2;
    private final Path B3;
    public boolean C0;
    public yd8 C1;
    public ac C2;
    public boolean C3;
    public final le8 D0;
    public c12 D1;
    public boolean D2;
    public ValueAnimator D3;
    public final FrameLayout E0;
    public vm5 E1;
    public ae8 E2;
    public float E3;
    public final hm F0;
    public ValueAnimator F1;
    public float F2;
    public final ImageReceiver G0;
    public kd9 G1;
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
    public final je8 K0;
    public hib K1;
    public boolean K2;
    public final vy3 L0;
    public ViewPropertyAnimator L1;
    public boolean L2;
    public fca M0;
    public final rm0 M1;
    public final ImageReceiver M2;
    public float N0;
    public final rm0 N1;
    public sm N2;
    public final ad0 O0;
    public final Paint O1;
    public final ImageReceiver O2;
    public final cf8 P0;
    public int P1;
    public qm P2;
    public final iib Q0;
    public ValueAnimator Q1;
    public boolean Q2;
    public awf R0;
    public float R1;
    public boolean R2;
    public int S0;
    public float S1;
    public kd9 S2;
    public c8 T0;
    public float T1;
    public boolean T2;
    public final ImageView U;
    public af8 U0;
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
    public final df8 Y0;
    public boolean Y1;
    public int Y2;
    public final bw9 Z0;
    public int Z1;
    public int Z2;
    public final hb9 a0;
    public ArrayList a1;
    public final int a2;
    public md8 a3;
    public final ImageView b0;
    public int b1;
    public TextView b2;
    public float b3;
    public final s83 c0;
    public long c1;
    public t02 c2;
    public boolean c3;
    public final ckb d0;
    public boolean d1;
    public int d2;
    public w37 d3;
    public final ge8 e0;
    public boolean e1;
    public int e2;
    public c8 e3;
    public ggb f0;
    public boolean f1;
    public boolean f2;
    public c8 f3;
    public vm5 g0;
    public boolean g1;
    public n91 g2;
    public final tm0 g3;
    public vm5 h0;
    public boolean h1;
    public boolean h2;
    public final n55 h3;
    public vm5 i0;
    public long i1;
    public float i2;
    public final km0 i3;
    public int j0;
    public final float j1;
    public o51 j2;
    public TL_stories.TL_premium_boostsStatus j3;
    public final qmb k0;
    public int k1;
    public r k2;
    public ii1 k3;
    public final pe8 l0;
    public boolean l1;
    public int l2;
    public long l3;
    public final td8 m0;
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
    public final ef8 p1;
    public final gn p2;
    public final md8 p3;
    public final ge8 q0;
    public final eq q1;
    public final gn q2;
    public int q3;
    public io r0;
    public bf8 r1;
    public float r2;
    public final md8 r3;
    public io s0;
    public boolean s1;
    public long s2;
    public final ArrayList s3;
    public gn t0;
    public cgb t1;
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
    public final hd7 w3;
    public long x0;
    public ge8 x1;
    public wm5 x2;
    public final gn x3;
    public long y0;
    public op2 y1;
    public final ym8 y2;
    public final gn y3;
    public boolean z0;
    public o38 z1;
    public boolean z2;
    public final gn z3;

    /* JADX WARN: Multi-variable type inference failed */
    public ff8(Context context, final qmb qmbVar, df8 df8Var, s83 s83Var) {
        super(context, null);
        this.C0 = true;
        this.I0 = new ArrayList();
        this.S0 = -5;
        this.j1 = 1.0f;
        ef8 ef8Var = new ef8(this);
        this.p1 = ef8Var;
        this.R1 = -1.0f;
        this.S1 = -1.0f;
        this.T1 = -1.0f;
        this.a2 = ConnectionsManager.generateClassGuid();
        this.p2 = new gn(this);
        this.q2 = new gn(this);
        ym8 ym8Var = new ym8();
        this.y2 = ym8Var;
        this.F2 = 1.0f;
        this.p3 = new md8(this, (byte) 0);
        this.r3 = new md8(this, (byte) 1);
        this.s3 = new ArrayList();
        this.t3 = new ArrayList();
        this.w3 = new hd7(this, (byte) 7);
        this.x3 = new gn(this);
        this.y3 = new gn(this);
        this.z3 = new gn(this);
        this.B3 = new Path();
        ym8Var.E = new xl4((Object) this, (byte) 25);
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
        this.O0 = new ad0((ayb) null);
        this.k0 = qmbVar;
        this.Y0 = df8Var;
        this.q1 = df8Var.g;
        this.t1 = mj7.s1(glc.t0).O1();
        df8Var.l.setColor(-16777216);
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
        je8 je8Var = new je8(this, context, this.D0, s83Var, qmbVar);
        this.K0 = je8Var;
        km0 km0Var = new km0(s83Var, eyb.De, 0.8f);
        this.i3 = km0Var;
        j55 j55Var = new j55();
        j55Var.a(hp2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !hoa.e()) {
            this.h3 = null;
        } else {
            n55 n55Var = new n55(j55Var);
            this.h3 = n55Var;
            n55Var.k(bm.M(8.0f));
            j55Var = n55Var;
        }
        itc itcVar = new itc(this);
        tm0 tm0Var = new tm0(j55Var, j55Var, j55Var);
        tm0Var.h = itcVar;
        tm0Var.i = this;
        this.g3 = tm0Var;
        this.M1 = tm0Var.c(this, km0Var, false);
        rm0 c = tm0Var.c(this, km0Var, false);
        this.N1 = c;
        c.v(bm.M(32.0f));
        le8 le8Var = new le8(this, context, df8Var, qmbVar);
        this.D0 = le8Var;
        le8Var.setClipChildren(false);
        this.L0 = new vy3(this.d2, le8Var);
        le8Var.addView(je8Var, j3f.c(-1.0f, -1));
        pe8 pe8Var = new pe8(this, getContext(), qmbVar.E, qmbVar, s83Var);
        this.l0 = pe8Var;
        pe8Var.b0.setOnClickListener(new nd8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.o0 = imageView;
        imageView.setImageDrawable(df8Var.m);
        int M = bm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new nd8(this, (byte) 2));
        imageView.setContentDescription(ii6.M0(2131745093, null));
        t9f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(df8Var.n);
        imageView2.setPadding(M, M, M, M);
        ge8 ge8Var = new ge8(this, getContext(), (byte) 1);
        this.q0 = ge8Var;
        io ioVar = this.s0;
        if (ioVar != null) {
            ioVar.setCallback(ge8Var);
        }
        ge8Var.setWillNotDraw(false);
        ge8Var.setOnClickListener(new nd8(this, (byte) 3));
        ge8 ge8Var2 = new ge8(this, getContext(), (byte) 2);
        this.e0 = ge8Var2;
        io ioVar2 = this.r0;
        if (ioVar2 != null) {
            ioVar2.setCallback(ge8Var2);
        }
        ge8Var2.setWillNotDraw(false);
        ge8Var2.setOnClickListener(new nd8(this, (byte) 4));
        ge8Var2.setOnLongClickListener(new v0(this, qmbVar, (byte) 6));
        ggb ggbVar = new ggb(context, df8Var);
        this.f0 = ggbVar;
        ggbVar.setPadding(M, M, M, M);
        ge8Var2.addView(this.f0, j3f.e(40, 40, 3));
        ge8Var.addView(imageView2, j3f.e(40, 40, 3));
        t9f.b(ge8Var2, 0.3f, 5.0f);
        t9f.b(ge8Var, 0.3f, 5.0f);
        final byte b = 1;
        hmVar.A1 = true;
        hmVar.p0(le8Var);
        bw9 bw9Var = new bw9(10);
        this.Z0 = bw9Var;
        le8Var.setOutlineProvider(bw9Var);
        le8Var.setClipToOutline(true);
        addView(le8Var);
        cf8 cf8Var = new cf8(context, ef8Var);
        this.P0 = cf8Var;
        cf8Var.setOnClickListener(new View.OnClickListener(this) { // from class: od8
            public final /* synthetic */ ff8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                qmb qmbVar2 = qmbVar;
                ff8 ff8Var = this.b;
                switch (b2) {
                    case 0:
                        if (!ff8Var.p1.h()) {
                            ff8Var.R0(true);
                            break;
                        } else {
                            qmbVar2.T();
                            if (!qmb.D1) {
                                mj7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            ff8Var.W.setContentDescription(ii6.M0(!qmb.D1 ? 2131748025 : 2131743407, null));
                            break;
                        }
                    default:
                        long j = glc.h(ff8Var.d2).n;
                        long j2 = ff8Var.c1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                qmbVar2.L(gw1.da(j2));
                                break;
                            } else {
                                qmbVar2.L(ProfileActivity.b3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = e37.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", ff8Var.c1);
                            qmbVar2.L(new xs6(j3, null));
                            break;
                        }
                }
            }
        });
        le8Var.addView(cf8Var, j3f.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, j3f.r(40, 40, 5));
        linearLayout.addView(ge8Var, j3f.r(40, 40, 5));
        linearLayout.addView(ge8Var2, j3f.r(40, 40, 5));
        addView(linearLayout, j3f.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.U = imageView3;
        imageView3.setImageDrawable(df8Var.q);
        imageView3.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView3.setBackground(eyb.c0(-1, 1, -1));
        imageView3.setContentDescription(ii6.M0(2131754834, null));
        le8Var.addView(imageView3, j3f.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.V = imageView4;
        imageView4.setImageDrawable(df8Var.r);
        imageView4.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView4.setBackground(eyb.c0(-1, 1, -1));
        imageView4.setContentDescription(ii6.M0(2131754803, null));
        le8Var.addView(imageView4, j3f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new ec7(qmbVar, (byte) 12));
        imageView3.setOnClickListener(new hi(this, s83Var, qmbVar, context, df8Var, (byte) 12));
        b6 b6Var = new b6(context, (byte) 23);
        this.W = b6Var;
        le8Var.addView(b6Var, j3f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        hb9 hb9Var = new hb9(context);
        this.a0 = hb9Var;
        hb9Var.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        b6Var.addView(hb9Var);
        ImageView imageView5 = new ImageView(context);
        this.b0 = imageView5;
        imageView5.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        imageView5.setImageDrawable(df8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        ckb ckbVar = new ckb(context);
        this.d0 = ckbVar;
        ckbVar.setOnClickListener(new nd8(this, (byte) 0));
        le8Var.addView(ckbVar, j3f.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b2 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: od8
            public final /* synthetic */ ff8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                qmb qmbVar2 = qmbVar;
                ff8 ff8Var = this.b;
                switch (b22) {
                    case 0:
                        if (!ff8Var.p1.h()) {
                            ff8Var.R0(true);
                            break;
                        } else {
                            qmbVar2.T();
                            if (!qmb.D1) {
                                mj7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            ff8Var.W.setContentDescription(ii6.M0(!qmb.D1 ? 2131748025 : 2131743407, null));
                            break;
                        }
                    default:
                        long j = glc.h(ff8Var.d2).n;
                        long j2 = ff8Var.c1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                qmbVar2.L(gw1.da(j2));
                                break;
                            } else {
                                qmbVar2.L(ProfileActivity.b3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = e37.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", ff8Var.c1);
                            qmbVar2.L(new xs6(j3, null));
                            break;
                        }
                }
            }
        });
        this.Q0 = new iib(this, df8Var);
        le8Var.addView(pe8Var, j3f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.n0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        td8 td8Var = new td8(this, context, qmbVar, qmbVar.w, view, frameLayout, qmbVar);
        this.m0 = td8Var;
        le8Var.addView(view, j3f.e(-1, sv7.d3, 87));
        le8Var.addView(td8Var, j3f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        le8Var.addView(frameLayout, j3f.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = bm.M(20.0f);
        int o = hp2.o(-1, 100);
        b6Var.setBackground(eyb.g0(M2, M2, M2, M2, 0, o, o));
        int M3 = bm.M(20.0f);
        int o2 = hp2.o(-1, 100);
        imageView3.setBackground(eyb.g0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = bm.M(20.0f);
        int o3 = hp2.o(-1, 100);
        imageView4.setBackground(eyb.g0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = bm.M(20.0f);
        int o4 = hp2.o(-1, 100);
        imageView.setBackground(eyb.g0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = bm.M(20.0f);
        int o5 = hp2.o(-1, 100);
        ge8Var2.setBackground(eyb.g0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = bm.M(20.0f);
        int o6 = hp2.o(-1, 100);
        ge8Var.setBackground(eyb.g0(M7, M7, M7, M7, 0, o6, o6));
        qwb qwbVar = pe8Var.W;
        View m = qwbVar.m(context);
        bm.E2(m);
        addView(m);
        qwbVar.D = new dt1(this, (byte) 2);
        qwbVar.Q(this);
    }

    public static void K0(bgb bgbVar, ImageReceiver imageReceiver, String str) {
        if (bgbVar.s) {
            imageReceiver.Y(null, null, tt5.g(bgbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(tt5.g(bgbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.d2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.p2.c;
        fda fdaVar = this.k0.x;
        return (1.0f - (fdaVar == null ? 0.0f : fdaVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        qmb qmbVar;
        if (!this.p1.f || (qmbVar = this.k0) == null || qmbVar.B0 == null || p0(true)) {
            return 0L;
        }
        return qmbVar.B0.m();
    }

    public final boolean A0() {
        yd8 yd8Var = this.C1;
        if (yd8Var == null) {
            return false;
        }
        boolean z = yd8Var.o3;
        if (z) {
            yd8Var.g2();
        }
        bm.g3(new md8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        sd8 sd8Var;
        vy0 vy0Var;
        int i;
        mj7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.C1.getTextWithEntities();
        long e = glc.h(this.d2).e();
        TLRPC.Peer l = this.k0.B0.l();
        if (l != null) {
            e = si3.n(l);
        }
        Context context = getContext();
        int i2 = this.d2;
        String r = si3.r(i2, this.c1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.l3;
        sd8 sd8Var2 = new sd8(this, (byte) 0);
        s83 s83Var = new s83();
        vy0 vy0Var2 = new vy0(1, (ayb) s83Var, context, false);
        vy0Var2.G();
        vy0Var2.u0 = false;
        LinearLayout i3 = qs9.i(context, 1);
        vy0Var2.N = i3;
        int[] iArr = mj7.s1(i2).W3;
        CharSequence j0 = bb7.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j2;
            sd8Var = sd8Var2;
            vy0Var = vy0Var2;
            i = ((bn[]) spannable.getSpans(0, j0.length(), bn.class)).length + ((oy3[]) spannable.getSpans(0, j0.length(), oy3.class)).length;
        } else {
            j = j2;
            sd8Var = sd8Var2;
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
        gg6 gg6Var = new gg6();
        gg6Var.c = e;
        gg6Var.f = textWithEntities;
        gg6Var.g = jArr[0];
        bg6 bg6Var = new bg6(i2, context, true);
        LinearLayout i7 = qs9.i(context, 0);
        kd kdVar = new kd(context, ii6.M0(2131748532, null), s83Var);
        i7.addView(kdVar, j3f.q(-1, -1, 1.0f, sv7.w1, 0, 0, 5, 0));
        kd kdVar2 = new kd(context, ii6.M0(2131748533, null), s83Var);
        i7.addView(kdVar2, j3f.q(-1, -1, 1.0f, sv7.w1, 5, 0, 5, 0));
        kd kdVar3 = new kd(context, ii6.M0(2131748534, null), s83Var);
        i7.addView(kdVar3, j3f.q(-1, -1, 1.0f, sv7.w1, 5, 0, 0, 0));
        nm5 nm5Var = new nm5(context, s83Var, r6);
        sd8 sd8Var3 = sd8Var;
        zmc[] zmcVarArr = {new mm5(jArr, o61Var, new ip2[1], gg6Var, bg6Var, i2, kdVar, kdVar2, kdVar3, nm5Var, new boolean[]{true}, (byte) 0)};
        bg6Var.set(gg6Var);
        int i8 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = mj7.s1(i2).n4.U2.f();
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
        nm5Var.f0 = iArr5;
        nm5Var.setValue((int) jArr[0]);
        i3.addView(nm5Var, j3f.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        zmcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        i3.addView(i7, j3f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i12 = eyb.d5;
        TextView b = mbf.b(context, 20.0f, i12, true, s83Var);
        qs9.p(b, 17, null, 2131748529);
        i3.addView(b, j3f.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = mbf.b(context, 14.0f, i12, false, s83Var);
        b2.setGravity(17);
        qs9.q(null, null, 2131748530, new Object[]{r}, b2);
        i3.addView(b2, j3f.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        i3.addView(bg6Var, j3f.t(-2, -2, 17, 42, 22, 42, 20));
        i3.addView(o61Var, j3f.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        vy0Var.show();
        o61Var.setOnClickListener(new ux4(sd8Var3, jArr, vy0Var, (byte) 5));
    }

    public final void C0() {
        ef8 ef8Var = this.p1;
        if (ef8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = ef8Var.a.id;
        tL_stories_exportStoryLink.peer = mj7.s1(this.d2).j1(this.c1);
        ConnectionsManager.getInstance(this.d2).sendRequest(tL_stories_exportStoryLink, new fe8());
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
        ((hmb) this.r1).h(this.j2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.c1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = mj7.s1(this.d2).S0(this.c1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.k0.L(new gw1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((jz9) r5).U == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((cz9) r5).b0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        qg6 qg6Var;
        hn8 hn8Var;
        hn8 hn8Var2;
        if (!this.l1) {
            this.n2.e = null;
            return;
        }
        ef8 ef8Var = this.p1;
        if (!ef8Var.f) {
            if (!ef8Var.e) {
                cg4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((hmb) this.r1).c(null, null, 0L, this.n2);
                k40 k40Var = this.n2;
                k40Var.e = null;
                k40Var.a = false;
                return;
            }
            if (ef8Var.c() == null || !new File(this.p1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.p1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.c1;
                    try {
                        document2 = cgb.B(this.d2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.p1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = xf4.H(this.d2).G(this.p1.a);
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
                            sb.append(URLEncoder.encode(xf4.C(document2), "UTF-8"));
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
                            Uri parse = Uri.parse("tg://" + xf4.s(null, document2) + sb.toString());
                            cg4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.s2 = (long) (bb7.H0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((hmb) this.r1).c(document, uri, j, this.n2);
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
                cg4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.s2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                cg4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((hmb) this.r1).c(document, uri, j, this.n2);
            this.D0.invalidate();
            return;
        }
        bf8 bf8Var = this.r1;
        TL_stories.StoryItem storyItem3 = ef8Var.a;
        long j2 = this.c1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        k40 k40Var2 = this.n2;
        hmb hmbVar = (hmb) bf8Var;
        hmbVar.i(true, true);
        qg6 qg6Var2 = hmbVar.d.B0;
        if (qg6Var2 == null || qg6Var2.b != j2 || !qg6Var2.i(inputGroupCall)) {
            rg6 rg6Var = hmbVar.d.E0;
            if (rg6Var != null) {
                rg6Var.e(j2, null);
                rg6 rg6Var2 = hmbVar.d.E0;
                rg6Var2.getClass();
                hxb hxbVar = rg6Var2.c;
                if (hxbVar != null) {
                    hxbVar.a();
                }
                xg6 xg6Var = rg6Var2.e;
                if (xg6Var != null) {
                    if (xg6Var.d != 0 || xg6Var.e != 0) {
                        xg6Var.e = 0;
                        xg6Var.d = 0;
                        xg6Var.requestLayout();
                    }
                    n91 n91Var = rg6Var2.f;
                    n91Var.c = null;
                    n91Var.invalidate();
                }
                rg6Var2.y = false;
                rg6Var2.f(false, false);
            }
            ug6 ug6Var = ug6.E;
            if (ug6Var == null || ug6Var.b == null || (hn8Var2 = ug6Var.a) == null || !hn8Var2.g() || !ug6Var.b.i(inputGroupCall)) {
                qg6Var = null;
            } else {
                qg6Var = ug6Var.b;
                if (ug6Var.a != null) {
                    fn8 fn8Var = ug6Var.e;
                    ug6Var.e = null;
                    tg6 tg6Var = ug6Var.d;
                    if (tg6Var != null) {
                        tg6Var.a = null;
                    }
                    wg6 wg6Var = ug6Var.f;
                    ug6Var.f = null;
                    ug6Var.a.a(new m85(fn8Var, wg6Var, (byte) 10));
                }
            }
            qmb qmbVar = hmbVar.d;
            qg6 qg6Var3 = qmbVar.B0;
            if (qg6Var3 != null && qg6Var3 != qg6Var) {
                if (qg6Var3.n || ug6.a(qg6Var3)) {
                    if (qg6Var == null) {
                        qmb qmbVar2 = hmbVar.d;
                        rg6 rg6Var3 = qmbVar2.E0;
                        qg6 qg6Var4 = qmbVar2.B0;
                        if (qg6Var4 instanceof jz9) {
                            xg6 xg6Var2 = rg6Var3.e;
                            if (xg6Var2 != null) {
                            }
                        } else if (qg6Var4 instanceof cz9) {
                            hxb hxbVar2 = rg6Var3.c;
                            if (hxbVar2 == null) {
                                hxbVar2 = null;
                            }
                            if (hxbVar2 != null) {
                            }
                        } else {
                            rg6Var3.getClass();
                        }
                    }
                    hmbVar.d.B0.d();
                } else {
                    hmbVar.d.B0.h();
                }
                qmbVar = hmbVar.d;
                qmbVar.B0 = null;
            }
            if (qg6Var != null) {
                qmbVar.B0 = qg6Var;
            }
            ug6 ug6Var2 = ug6.E;
            if (ug6Var2 != null && (hn8Var = ug6Var2.a) != null && hn8Var.g()) {
                ug6Var2.a.b();
            }
            qmb qmbVar3 = hmbVar.d;
            pmb pmbVar = qmbVar3.A0;
            if (pmbVar != null) {
                pmbVar.release(null);
                qmbVar3 = hmbVar.d;
                qmbVar3.A0 = null;
            }
            k40 k40Var3 = qmbVar3.G0;
            if (k40Var3 != null) {
                k40Var3.c = null;
                k40Var3.b = null;
                k40Var3.a = false;
                k40Var3.e = null;
                k40Var3.f = null;
                k40Var3.d = null;
                k40Var3.m();
                qmbVar3 = hmbVar.d;
                qmbVar3.G0 = null;
            }
            if (qmbVar3.B0 == null) {
                qg6 qg6Var5 = qg6.N;
                if (qg6Var5 == null || !qg6Var5.i(inputGroupCall)) {
                    qmb qmbVar4 = hmbVar.d;
                    qmbVar4.B0 = qg6.g(hmbVar.c, qmbVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    hmbVar.d.B0 = qg6.N;
                }
            }
            qmb qmbVar5 = hmbVar.d;
            qmbVar5.E0.a(qmbVar5.B0);
            qmb qmbVar6 = hmbVar.d;
            qg6 qg6Var6 = qmbVar6.B0;
            ug6 ug6Var3 = ug6.E;
            if (ug6Var3 == null) {
                ug6Var3 = new ug6();
                ug6.E = ug6Var3;
            }
            hn8 hn8Var3 = ug6Var3.a;
            if (hn8Var3 != null && hn8Var3.f()) {
                hn8 hn8Var4 = ug6Var3.a;
                if (hn8Var4.c != 0) {
                    if (ug6Var3.b != qg6Var6) {
                        hn8Var4.b();
                    }
                    qmb qmbVar7 = hmbVar.d;
                    qmbVar7.G0 = k40Var2;
                    k40Var2.a = false;
                    k40Var2.e = qmbVar7.z0;
                    k40Var2.f = qmbVar7.E0.getVideoTextureView();
                    qmb qmbVar8 = hmbVar.d;
                    k40 k40Var4 = qmbVar8.G0;
                    rg6 rg6Var4 = qmbVar8.E0;
                    rg6Var4.getClass();
                    k40Var4.d = null;
                    k40Var4.b = qmbVar8.B0;
                    rg6Var4.e(j2, k40Var4);
                    hmbVar.d.G0.m();
                }
            }
            ug6Var3.c = qmbVar6;
            ug6Var3.b(qg6Var6);
            hn8 hn8Var5 = ug6Var3.a;
            if (hn8Var5 == null || !hn8Var5.f()) {
                ug6Var3.a = bf3.c().k(ug6Var3);
            }
            sg6 sg6Var = ug6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.I1;
            LaunchActivity launchActivity2 = ug6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.a1.remove(sg6Var);
                }
                ug6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.a1.add(sg6Var);
                }
            }
            ug6Var3.a.e();
            qmb qmbVar72 = hmbVar.d;
            qmbVar72.G0 = k40Var2;
            k40Var2.a = false;
            k40Var2.e = qmbVar72.z0;
            k40Var2.f = qmbVar72.E0.getVideoTextureView();
            qmb qmbVar82 = hmbVar.d;
            k40 k40Var42 = qmbVar82.G0;
            rg6 rg6Var42 = qmbVar82.E0;
            rg6Var42.getClass();
            k40Var42.d = null;
            k40Var42.b = qmbVar82.B0;
            rg6Var42.e(j2, k40Var42);
            hmbVar.d.G0.m();
        }
        this.D0.invalidate();
    }

    public final void G0() {
        ef8 ef8Var = this.p1;
        TL_stories.StoryItem storyItem = ef8Var.a;
        if ((storyItem == null && ef8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = ef8Var.f();
        boolean z = ef8Var.e;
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
                cg4.g(e, true);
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
                            rga.S(getAccountInstance(), null, null, parse, null, null, this.c1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            rga.S(getAccountInstance(), U0, str2, null, null, null, this.c1, null, null, storyItem, null, true, null, null);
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
            hb9 hb9Var = this.a0;
            if (z) {
                if (this.k0.a && Build.VERSION.SDK_INT < 33) {
                    qmb qmbVar = ((hmb) this.r1).d;
                    qmbVar.l1 = true;
                    qmbVar.U();
                    hd7 hd7Var = this.w3;
                    bm.r(hd7Var);
                    bm.g3(hd7Var, 100L);
                }
                F0(j);
                X0();
                hb9Var.setAnimation(this.Y0.u);
                this.l1 = true;
                this.P0.a.getImageReceiver().v0(true, true);
                ef8 ef8Var = this.p1;
                if (ef8Var.a != null) {
                    cg4.b("StoryViewer displayed story dialogId=" + this.c1 + " storyId=" + ef8Var.a.id + " " + ef8Var.d());
                }
            } else {
                Z();
                hb9Var.a();
                this.M0 = null;
                this.m2 = false;
                this.p2.e(true, 0.0f);
                this.D0.invalidate();
                invalidate();
                a0();
                qmb qmbVar2 = ((hmb) this.r1).d;
                qmbVar2.I0 = false;
                qmbVar2.U();
            }
            this.F0.T(this.l1 ? 3 : 2);
            this.G0.T(this.l1 ? 2 : 0);
            this.H0.T(this.l1 ? 2 : 0);
            if (this.d1 || this.e1) {
                cgb cgbVar = this.t1;
                long j2 = this.c1;
                boolean z2 = this.l1;
                uo6 uo6Var = cgbVar.m;
                rtc rtcVar = (rtc) uo6Var.f(j2);
                if (rtcVar == null) {
                    rtcVar = new rtc(cgbVar.a, j2, cgbVar);
                    uo6Var.k(j2, rtcVar);
                }
                rtcVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.c1 != j) {
            ef8 ef8Var = this.p1;
            ef8Var.b = null;
            ef8Var.a = null;
        }
        this.c1 = j;
        this.a1 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.k0.Q0;
        cgb cgbVar = this.t1;
        boolean z = true;
        if (peerStories != null) {
            cgbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = cgbVar.x(j);
        if (x == null) {
            x = cgbVar.y(j);
        } else {
            z = false;
        }
        cgbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.m3 && this.n3 == z2) {
            return;
        }
        this.m3 = j;
        this.n3 = z2;
        cf8 cf8Var = this.P0;
        if (j < 0) {
            TLRPC.Chat M0 = mj7.s1(this.d2).M0(Long.valueOf(-j));
            og0 og0Var = cf8Var.b;
            og0 og0Var2 = cf8Var.b;
            og0Var.l(bm.D2(M0 == null ? "" : M0.title), false);
            if (M0 == null || !M0.verified) {
                og0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(sv7.d4);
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
            cf8Var.b.l(ii6.M0(2131745275, null), false);
            cf8Var.b.i(null);
            return;
        }
        TLRPC.User X1 = mj7.s1(this.d2).X1(Long.valueOf(j));
        if (X1 == null || !X1.verified) {
            cf8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(sv7.d4);
            lp2 lp2Var2 = new lp2(mutate2, null);
            lp2Var2.x = true;
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            lp2Var2.h = M3;
            lp2Var2.n = M4;
            cf8Var.b.i(lp2Var2);
        }
        if (X1 != null) {
            cf8Var.b.l(ry3.m(bm.D2(by2.p(X1)), cf8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            cf8Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, fca fcaVar) {
        this.N0 = f;
        this.b3 = 1.0f / f2;
        if (this.M0 != fcaVar) {
            this.M0 = fcaVar;
            if (fcaVar != null) {
                ImageReceiver imageReceiver = fcaVar.a;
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
        ef8 ef8Var = this.p1;
        if (ef8Var.a != null) {
            qmb qmbVar = this.k0;
            if (qmbVar.f != null) {
                String b = ef8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.I1.startActivityForResult(Intent.createChooser(intent, ii6.M0(2131744406, null)), 500);
                    return;
                }
                ee8 ee8Var = new ee8(this, qmbVar.f.getContext(), b, b, mj7.s1(this.d2).l5() && (!(this.e1 || tlc.C(this.c1)) || bf2.t0(this.e1 ? mj7.s1(this.d2).M0(Long.valueOf(-this.c1)) : null)), new yv0(this.c0, (byte) 5));
                this.A2 = ee8Var;
                ee8Var.Z1 = true;
                TL_stories.StoryItem storyItem = ef8Var.a;
                storyItem.dialogId = this.c1;
                ee8Var.w2 = storyItem;
                ee8Var.j2 = new yl4((Object) this, (byte) 24);
                ((hmb) this.r1).h(ee8Var);
            }
        }
    }

    public final void O0() {
        le8 le8Var = this.D0;
        s83 s83Var = this.c0;
        new m41(le8Var, s83Var).t(ii6.M0(2131743391, null), s83Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
        String M0 = ii6.M0(R.string.AppName, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(ii6.M0(2131747473, null), null);
        deVar.U = ii6.M0(2131746860, null);
        ((hmb) this.r1).h(deVar);
    }

    public final void Q0(boolean z) {
        if (this.T2 != z) {
            ef8 ef8Var = this.p1;
            if (ef8Var.a != null) {
                this.T2 = z;
                byte b = 0;
                if (z) {
                    this.S2.setVisibility(0);
                }
                this.S2.setStoryItem(ef8Var.a);
                qmb qmbVar = ((hmb) this.r1).d;
                qmbVar.p1 = z;
                qmbVar.U();
                if (!z) {
                    if (this.S2.getReactionsWindow() != null) {
                        this.S2.getReactionsWindow().e();
                    }
                    this.S2.animate().alpha(0.0f).setDuration(150L).setListener(new wd8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U2, z ? 1.0f : 0.0f);
                this.S2.setTransitionProgress(this.U2);
                ofFloat.addUpdateListener(new qd8(this, (byte) 1));
                ofFloat.addListener(new vd8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(f73.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.h0 == null) {
            vm5 vm5Var = new vm5(getContext(), 1);
            vm5Var.o(1.0f, -56.0f);
            this.h0 = vm5Var;
            vm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
            this.D0.addView(this.h0, j3f.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.h0.u(ii6.M0(z ? 2131744164 : 2131744014, null));
        this.h0.w();
    }

    public final void S0() {
        if (this.h1) {
            return;
        }
        byte b = 1;
        if (this.f1) {
            if (this.j3 != null && this.k3 != null) {
                cb6.i1(new zv0(this, (byte) 9), this.j3, this.k3, this.c1, true);
                return;
            }
            qmb qmbVar = this.k0;
            if (qmbVar != null) {
                qmbVar.k1 = true;
                qmbVar.U();
            }
            mj7.s1(this.d2).G0().a(this.c1, new sd8(this, b));
            return;
        }
        yd8 yd8Var = this.C1;
        int i = -this.S0;
        this.S0 = i;
        bm.D3(i, yd8Var, null);
        gy0.E.a();
        String r = this.c1 >= 0 ? tlc.r(mj7.s1(this.d2).X1(Long.valueOf(this.c1))) : "";
        boolean N3 = mj7.s1(this.d2).N3();
        s83 s83Var = this.c0;
        le8 le8Var = this.D0;
        (N3 ? new m41(le8Var, s83Var).Q(R.raw.star_premium_2, 36, bm.V2(ii6.a0(null, null, 2131743316, r))) : new m41(le8Var, s83Var).K(R.raw.star_premium_2, bm.V2(ii6.a0(null, null, 2131743316, r)), ii6.M0(2131743317, null), new md8(this, (byte) 11))).j();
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
        ff8 currentPeerView;
        r rVar = this.k2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.c1;
        TL_stories.StoryItem storyItem = this.p1.a;
        qmb qmbVar = this.k0;
        qmbVar.getClass();
        if (j != 0 && storyItem != null) {
            qmb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.J2 = true;
        gmb gmbVar = qmbVar.o0;
        if (gmbVar != null && (currentPeerView = gmbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            e41 J = new m41(this.D0, this.c0).J(R.raw.forward, ii6.M0(2131748201, null), ii6.M0(2131743107, null), 5000, false, new md8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        mj7.s1(this.d2).r0(this.c1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.d2;
        if (j > 0) {
            TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            chat = X1;
        } else {
            TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            chat = M0;
        }
        bm.g3(new du0(this, mj7.s1(this.d2), j, !z, str, chat), 200L);
    }

    public final void V() {
        ggb ggbVar = this.f0;
        ggbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new pl(ggbVar, (byte) 1)).setDuration(150L).start();
        int M = bm.M(8.0f);
        ggb ggbVar2 = new ggb(getContext(), this.Y0);
        this.f0 = ggbVar2;
        ggbVar2.setPadding(M, M, M, M);
        this.f0.setAlpha(0.0f);
        this.f0.setScaleX(0.8f);
        this.f0.setScaleY(0.8f);
        this.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.e0.addView(this.f0, j3f.e(40, 40, 3));
        this.R2 = false;
    }

    public final void V0() {
        if (mj7.s1(this.d2).l5()) {
            File f = this.p1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            ee8 ee8Var = this.A2;
            if (ee8Var != null) {
                ee8Var.dismiss();
            }
            bm.g3(new md8(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E3, z ? 1.0f : 0.0f);
        this.D3 = ofFloat;
        ofFloat.addUpdateListener(new qd8(this, (byte) 2));
        this.D3.addListener(new vd8(this, z, (byte) 1));
        this.D3.setDuration(420L);
        this.D3.setInterpolator(f73.h);
        this.D3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, zdc.C0()))) goto L413;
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
        bgb bgbVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        nmb nmbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        bgb bgbVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        gib gibVar;
        gib gibVar2;
        qmb qmbVar;
        boolean z7;
        yd8 yd8Var;
        bgb bgbVar3;
        e41 e41Var;
        TL_stories.StoryItem storyItem5;
        bgb bgbVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        qg6 qg6Var;
        TLRPC.MessageMedia messageMedia2;
        vm5 vm5Var;
        vm5 vm5Var2;
        vfb vfbVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        ef8 ef8Var;
        bf8 bf8Var;
        boolean z8;
        LinearLayout linearLayout;
        yd8 yd8Var2;
        byte b3;
        yd8 yd8Var3;
        c12 c12Var;
        op2 op2Var;
        gq7 gq7Var;
        ef8 ef8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        bgb bgbVar5;
        bgb bgbVar6;
        vm5 vm5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        ef8 ef8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        qg6 qg6Var2;
        boolean z12;
        qmb qmbVar2;
        qg6 qg6Var3;
        String str;
        qg6 qg6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        bgb bgbVar7;
        TLRPC.MessageMedia messageMedia3;
        vfb vfbVar2;
        if (this.W0.isEmpty() && this.X0.isEmpty()) {
            return;
        }
        this.w2 = true;
        ef8 ef8Var4 = this.p1;
        TL_stories.StoryItem storyItem12 = ef8Var4.a;
        bgb bgbVar8 = ef8Var4.b;
        String s = sgb.s();
        this.A0 = false;
        this.D2 = false;
        int i7 = this.k1;
        boolean z13 = this.u1;
        boolean z14 = this.v1;
        boolean z15 = this.w1;
        qmb qmbVar3 = this.k0;
        if (qmbVar3 == null || (vfbVar2 = qmbVar3.O0) == null || vfbVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.W0.size()) ? null : (TL_stories.StoryItem) this.W0.get(i7);
            int size = i7 - this.W0.size();
            bgbVar = (size < 0 || size >= this.X0.size()) ? null : (bgb) this.X0.get(size);
        } else {
            bgbVar = (i7 < 0 || i7 >= this.X0.size()) ? null : (bgb) this.X0.get(i7);
            int size2 = i7 - this.X0.size();
            storyItem = (size2 < 0 || size2 >= this.W0.size()) ? null : (TL_stories.StoryItem) this.W0.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.p1.c = null;
        if (bgbVar != null) {
            this.v1 = false;
            boolean z16 = bgbVar.J;
            this.w1 = z16;
            this.u1 = !z16;
            hm hmVar = this.F0;
            hmVar.B0 = false;
            hmVar.t1 = (short) 150;
            Bitmap bitmap = bgbVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (bgbVar.s || bgbVar.I) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                bgbVar7 = bgbVar;
                this.F0.Y(null, null, tt5.g(bgbVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                bgbVar7 = bgbVar;
                this.F0.Y(null, null, tt5.g(bgbVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            ef8 ef8Var5 = this.p1;
            ef8Var5.b = bgbVar7;
            ef8Var5.j = null;
            ef8Var5.i = null;
            ef8Var5.a = null;
            ef8Var5.d = false;
            ef8Var5.e = ef8Var5.j();
            TL_stories.StoryItem storyItem14 = ef8Var5.a;
            ef8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.K0.d(null, yib.a(bgbVar7.c), this.L0);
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
                qmb qmbVar4 = this.k0;
                if (qmbVar4 != null) {
                    qmbVar4.o(true);
                    return;
                }
                return;
            }
            bgb s2 = this.t1.s(this.c1, storyItem13);
            if (s2 != null) {
                this.v1 = true;
                hm hmVar2 = this.F0;
                hmVar2.B0 = false;
                hmVar2.t1 = this.J0 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    bgbVar2 = s2;
                    hmVar2.Z(null, null, tt5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    bgbVar2 = s2;
                    hmVar2.Z(null, null, tt5.g(str2), s, null, 0L, null, null, 0);
                }
                ef8 ef8Var6 = this.p1;
                ef8Var6.b = bgbVar2;
                ef8Var6.j = null;
                ef8Var6.i = null;
                ef8Var6.a = null;
                ef8Var6.d = false;
                ef8Var6.e = ef8Var6.j();
                TL_stories.StoryItem storyItem15 = ef8Var6.a;
                ef8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.K0.d(null, yib.a(bgbVar2.c), this.L0);
                this.p1.c = storyItem13;
                this.v2 = false;
                this.u2 = false;
                this.t2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && bb7.M4(messageMedia4.getDocument());
                storyItem13.dialogId = this.c1;
                hm hmVar3 = this.F0;
                hmVar3.B0 = z3;
                hmVar3.t1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.D2 = true;
                    mj7.s1(this.d2).O1().o(storyItem13.id, this.c1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? st5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (st5.z().F(tt5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.F0.Y(null, null, tt5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.F0.Y(null, null, tt5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? st5.i(photo.sizes) : null;
                            hm hmVar4 = this.F0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                hmVar4.Z(tt5.g(str4), s, tt5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                hmVar4.Z(tt5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        qmb qmbVar5 = this.k0;
                        Drawable t = ((qmbVar5.O0 != null || qmbVar5.N0) && (nmbVar = qmbVar5.t0) != null && (imageReceiver = nmbVar.c) != null && nmbVar.o == storyItem13.id) ? imageReceiver.t() : null;
                        storyItem13.dialogId = this.c1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize v = xf4.v(1000, messageMedia7.getDocument().thumbs);
                            if (t == null) {
                                t = st5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.F0.Y(null, null, tt5.b(cgb.B(this.d2, storyItem13)), s.concat("_pframe"), tt5.c(v, storyItem13.media.getDocument()), s, t, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.F0.f();
                            } else {
                                if (t == null) {
                                    t = st5.i(arrayList);
                                }
                                TLRPC.PhotoSize v2 = xf4.v(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                xf4.v(800, photo2.sizes);
                                hm hmVar5 = this.F0;
                                tt5 i10 = tt5.i(v2, photo2);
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
                    z19 = storyItem16.pinned || !sgb.w(this.d2, storyItem16);
                    this.t2 = z19;
                }
                this.u2 = z19;
                if (z19 && this.e1) {
                    TLRPC.Chat M0 = mj7.s1(this.d2).M0(Long.valueOf(-this.c1));
                    this.u2 = M0 != null && bf2.t0(M0);
                }
                if (this.v2) {
                    boolean z20 = this.e1;
                    int i11 = this.d2;
                    if (z20) {
                        TLRPC.Chat M02 = mj7.s1(i11).M0(Long.valueOf(-this.c1));
                        this.v2 = (M02 == null || bf2.K(M02, false) == null) ? false : true;
                    } else {
                        TLRPC.User X1 = mj7.s1(i11).X1(Long.valueOf(this.c1));
                        this.v2 = (X1 == null || tlc.p(X1) == null || !this.p1.a.isPublic) ? false : true;
                    }
                }
                qx7.l0.b(new hx7(qx7.n(this.d2), this.c1, storyItem13.id, (byte) 1));
                storyItem4 = this.p1.a;
                if (storyItem4 != null && !z) {
                    this.k0.P0 = storyItem4.id;
                }
                this.k0.o0.A();
                this.z2 = true;
                if (!this.d1 || this.e1) {
                    c1(false);
                }
                ef8 ef8Var7 = this.p1;
                TL_stories.StoryItem storyItem17 = ef8Var7.a;
                bgb bgbVar9 = ef8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (bgbVar9 == null || (gibVar = bgbVar9.c) == null) ? 0 : gibVar.f) == (storyItem12 == null ? storyItem12.id : (bgbVar8 == null || (gibVar2 = bgbVar8.c) == null) ? 0 : gibVar2.f) && (bgbVar8 == null || storyItem17 == null || !TextUtils.equals(bgbVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.v1 == z6 && this.u1 == z2 && this.w1 == z4)) ? false : true;
                qmbVar = this.k0;
                if (qmbVar != null && (qg6Var4 = qmbVar.B0) != null) {
                    i6 = this.q3;
                    groupCall = qg6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((bgbVar8 != null || (str = bgbVar8.e) == null || !str.equals(this.p1.c())) && (storyItem12 == null || (storyItem5 = this.p1.a) == null || storyItem12.id != storyItem5.id)) {
                            yd8Var = this.C1;
                            if (yd8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(yd8Var.getEditField().getText())) {
                                    qmb qmbVar6 = this.k0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.C1.getEditField().getText();
                                    qmbVar6.getClass();
                                    qmb.N(j2, storyItem12, text);
                                }
                                yw3 editField = this.C1.getEditField();
                                qmb qmbVar7 = this.k0;
                                long j3 = this.c1;
                                TL_stories.StoryItem storyItem18 = this.p1.a;
                                qmbVar7.getClass();
                                editField.setText(qmb.y(j3, storyItem18));
                                boolean z23 = this.p1.f;
                                yd8 yd8Var4 = this.C1;
                                if (z23) {
                                    yd8Var4.F1(false, false, false);
                                } else {
                                    yd8Var4.F1(true, true, false);
                                }
                            }
                            if (this.p1.f) {
                                z0();
                            }
                            this.L0.c();
                            this.x0 = 0L;
                            this.z0 = false;
                            bgbVar3 = this.p1.b;
                            if (bgbVar3 != null) {
                                jb9 jb9Var = this.P0.d;
                                if (jb9Var != null) {
                                    jb9Var.e(false, bgbVar3.h);
                                }
                                this.P0.a.invalidate();
                            } else if (!z22) {
                                this.P0.h = 0.0f;
                            }
                            le8 le8Var = this.D0;
                            e41Var = e41.x;
                            if (e41Var != null && e41Var.h == le8Var) {
                                e41Var.b();
                            }
                            this.l0.J();
                            a0();
                            z7 = true;
                        }
                        if (!z7 || (bgbVar8 != null && this.p1.b == null)) {
                            this.P0.setOnSubtitleClick(null);
                            this.q3 = 0;
                            L0(this.c1, false, this.p1.f);
                            bgbVar4 = this.p1.b;
                            if (bgbVar4 != null) {
                                charSequence2 = bgbVar4.J ? ii6.L0(2131750803) : sgb.u(this.P0.c[0], this.v1);
                            } else {
                                boolean u0 = u0();
                                ef8 ef8Var8 = this.p1;
                                if (u0) {
                                    TL_stories.StoryItem storyItem19 = ef8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = ii6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = ii6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        qmb qmbVar8 = this.k0;
                                        if (qmbVar8 != null && (vfbVar = qmbVar8.O0) != null && (storyItem7 = this.p1.a) != null && vfbVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new ip2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.P0.b(charSequence, z22);
                                    }
                                    vm5Var = this.g0;
                                    if (vm5Var != null) {
                                        vm5Var.f(false);
                                    }
                                    vm5Var2 = this.h0;
                                    if (vm5Var2 != null) {
                                        vm5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = ef8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.L0(2131748543));
                                        spannableStringBuilder.setSpan(new yf6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        qmb qmbVar9 = this.k0;
                                        if (qmbVar9 == null || (qg6Var = qmbVar9.B0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = qg6Var.s;
                                            i2 = 1;
                                            this.q3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) ii6.I(Math.max(i2, this.q3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = ii6.L0(2131752619);
                                    } else {
                                        b2 = 2;
                                        if (ef8Var8.g() != null) {
                                            ahb g = this.p1.g();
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
                                                    TLRPC.User X12 = mj7.s1(i12).X1(g.b);
                                                    pd0Var.e(X12);
                                                    spannableStringBuilder2.append((CharSequence) tlc.r(X12));
                                                } else {
                                                    TLRPC.Chat M03 = mj7.s1(i12).M0(Long.valueOf(-g.b.longValue()));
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
                                            this.P0.setOnSubtitleClick(new fy5(this, g, (byte) 21));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            ns3 ns3Var = new ns3();
                                            ns3Var.b = bm.M(1.5f);
                                            ns3Var.c = 5.0f;
                                            spannableString4.setSpan(ns3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) ii6.P(this.p1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.f1 || (storyItem6 = this.p1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = ii6.X(this.p1.a.date);
                                                String str6 = X;
                                                if (this.p1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    ns3 ns3Var2 = new ns3();
                                                    ns3Var2.b = bm.M(1.5f);
                                                    ns3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(ns3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) ii6.L0(2131751169));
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
                                                    TLRPC.User X13 = mj7.s1(i13).X1(Long.valueOf(n));
                                                    pd0Var2.e(X13);
                                                    spannableStringBuilder3.append((CharSequence) tlc.r(X13));
                                                } else {
                                                    TLRPC.Chat M04 = mj7.s1(i13).M0(Long.valueOf(-n));
                                                    pd0Var2.b(M04);
                                                    if (M04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) M04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.P0.setOnSubtitleClick(new wz(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                ns3 ns3Var3 = new ns3();
                                                ns3Var3.b = bm.M(1.5f);
                                                ns3Var3.c = 5.0f;
                                                spannableString6.setSpan(ns3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) ii6.P(this.p1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    vm5Var = this.g0;
                                    if (vm5Var != null) {
                                    }
                                    vm5Var2 = this.h0;
                                    if (vm5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            vm5Var = this.g0;
                            if (vm5Var != null) {
                            }
                            vm5Var2 = this.h0;
                            if (vm5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        ef8 ef8Var9 = this.p1;
                        storyItem8 = ef8Var9.a;
                        if (storyItem12 == storyItem8 && bgbVar8 == ef8Var9.b) {
                        }
                        this.p1.l();
                        ef8Var = this.p1;
                        if ((!ef8Var.g || storyItem12 != ef8Var.a) && (bf8Var = this.r1) != null) {
                            qmb qmbVar10 = ((hmb) bf8Var).d;
                            qmbVar10.Z0 = false;
                            qmbVar10.U();
                        }
                        ef8 ef8Var10 = this.p1;
                        z8 = (ef8Var10.f || (qmbVar2 = this.k0) == null || (qg6Var3 = qmbVar2.B0) == null || !ef8Var10.i(qg6Var3.j()) || !this.k0.B0.e()) ? false : true;
                        if (z8 != this.h1) {
                            this.h1 = z8;
                            if (z8) {
                                j0();
                            }
                            if (this.H1 != null && (this.g1 || this.h1)) {
                                Y0();
                            }
                            yd8 yd8Var5 = this.C1;
                            if (yd8Var5 != null) {
                                yd8Var5.setEnabled((!this.g1 || this.p1.f) && !this.h1);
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
                            yd8 yd8Var6 = this.C1;
                            if (yd8Var6 != null) {
                                yd8Var6.setVisibility(8);
                            }
                            ge8 ge8Var = this.x1;
                            if (ge8Var != null) {
                                ge8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.p0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat M05 = this.c1 < j ? mj7.s1(this.d2).M0(Long.valueOf(-this.c1)) : null;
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
                                if ((tlc.C(this.c1) || u0()) && (yd8Var2 = this.C1) != null) {
                                    yd8Var2.setVisibility(8);
                                } else if (!this.d1 && ((!this.e1 || (this.f1 && (bf2.q(M05) || bf2.s0(M05)))) && (yd8Var3 = this.C1) != null)) {
                                    b3 = 0;
                                    yd8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            yd8 yd8Var7 = this.C1;
                            if (yd8Var7 != null) {
                                yd8Var7.setOnSendButtonLongClick(this.p1.f ? new pd8(this, b3) : null);
                                yd8 yd8Var8 = this.C1;
                                boolean z24 = this.p1.f;
                                p0(true);
                                yd8Var8.T1(z24);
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
                            yd8 yd8Var9 = this.C1;
                            if (yd8Var9 != null) {
                                yd8Var9.setEnabled((!this.g1 || this.p1.f) && !this.h1);
                            }
                            ge8 ge8Var2 = this.x1;
                            if (ge8Var2 != null) {
                                ge8Var2.setVisibility((!this.d1 || this.p1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.B2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (tlc.C(this.c1)) {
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
                            yd8 yd8Var10 = this.C1;
                            c12Var.setVisibility((yd8Var10 == null || yd8Var10.getVisibility() != 0 || this.p1.f) ? 8 : 0);
                        }
                        op2Var = this.y1;
                        if (op2Var != null) {
                            op2Var.setVisibility((this.D2 || !this.p1.f) ? 8 : 0);
                            this.y1.a(this.m0.g0, false);
                            this.y1.setCount(this.m0.getUnreadMessagesCount());
                        }
                        gq7Var = this.B1;
                        if (gq7Var != null) {
                            if (!this.D2) {
                                ef8 ef8Var11 = this.p1;
                                if (ef8Var11.f && (qg6Var2 = qg6.N) != null && ef8Var11.i(qg6Var2.j())) {
                                    i5 = 0;
                                    gq7Var.setVisibility(i5);
                                    gq7 gq7Var2 = this.B1;
                                    qg6 qg6Var5 = qg6.N;
                                    gq7Var2.b(qg6Var5 == null && qg6Var5.r(), true);
                                    gq7 gq7Var3 = this.B1;
                                    qg6 qg6Var6 = qg6.N;
                                    gq7Var3.a(qg6Var6 != null || qg6Var6.G, true);
                                }
                            }
                            i5 = 8;
                            gq7Var.setVisibility(i5);
                            gq7 gq7Var22 = this.B1;
                            qg6 qg6Var52 = qg6.N;
                            gq7Var22.b(qg6Var52 == null && qg6Var52.r(), true);
                            gq7 gq7Var32 = this.B1;
                            qg6 qg6Var62 = qg6.N;
                            gq7Var32.a(qg6Var62 != null || qg6Var62.G, true);
                        }
                        if (this.A1 != null) {
                            this.z1.setVisibility((this.D2 || !this.p1.f) ? 8 : 0);
                            this.A1.setVisibility((this.D2 || !this.p1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.A1.getLayoutParams();
                            gq7 gq7Var4 = this.B1;
                            int M = bm.M((gq7Var4 == null || gq7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.A1.setLayoutParams(layoutParams);
                            }
                        }
                        ef8Var2 = this.p1;
                        if (!ef8Var2.f || ((ef8Var2.h == null && ef8Var2.g() == null && this.p1.e() == null) || this.D2)) {
                            if (this.l1) {
                                qmb qmbVar11 = ((hmb) this.r1).d;
                                qmbVar11.L0 = false;
                                qmbVar11.U();
                                bf8 bf8Var2 = this.r1;
                                this.K2 = false;
                                ((hmb) bf8Var2).e();
                            }
                            this.l0.setVisibility(8);
                        } else {
                            ehb ehbVar = this.l0.b0;
                            ef8 ef8Var12 = this.p1;
                            CharSequence charSequence3 = ef8Var12.h;
                            ahb g2 = ef8Var12.g();
                            ahb e = this.p1.e();
                            if (this.k0.Z0) {
                                ef8 ef8Var13 = this.p1;
                                if (!ef8Var13.g && (storyItem11 = ef8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    ehbVar.b(charSequence3, g2, e, z11, storyItem12 != this.p1.a);
                                    this.l0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            ehbVar.b(charSequence3, g2, e, z11, storyItem12 != this.p1.a);
                            this.l0.setVisibility(0);
                        }
                        storyItem9 = this.p1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.m0.q(this.c1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.m0.p(false, false);
                                    this.l3 = j;
                                    yd8 yd8Var11 = this.C1;
                                    if (yd8Var11 != null) {
                                        yd8Var11.Q(true);
                                        this.C1.H2();
                                        b0(true);
                                    }
                                }
                                this.m0.setVisibility(0);
                                this.D0.invalidate();
                                if (this.r1 != null && w0()) {
                                    ((hmb) this.r1).a(this.k1, this.c1);
                                }
                                z9 = this.e1;
                                ImageView imageView3 = this.o0;
                                boolean z25 = this.t2;
                                if (z9) {
                                    if (z25 && !this.p1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    ge8 ge8Var3 = this.q0;
                                    if (ge8Var3 != null) {
                                        ge8Var3.setVisibility(8);
                                    }
                                    this.e0.setVisibility((this.d1 || this.p1.f) ? 8 : 0);
                                    this.e0.getLayoutParams().width = bm.M(40.0f);
                                } else {
                                    if (z25 && !this.p1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    ge8 ge8Var4 = this.q0;
                                    if (ge8Var4 != null) {
                                        ge8Var4.setVisibility((!this.u2 || this.p1.f) ? 8 : 0);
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
                                            bb7 bb7Var = (bb7) this.k0.O0.i.get(i4);
                                            if (bb7Var != null && bb7Var.f1() == i14) {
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
                                    hb9 hb9Var = this.a0;
                                    if (h) {
                                        hb9Var.setVisibility(0);
                                        this.b0.setVisibility(8);
                                        b6 b6Var2 = this.W;
                                        this.k0.getClass();
                                        b6Var2.setContentDescription(ii6.L0(!qmb.D1 ? 2131748025 : 2131743407));
                                    } else {
                                        hb9Var.setVisibility(8);
                                        this.b0.setVisibility(0);
                                        this.W.setContentDescription(ii6.L0(2131747797));
                                    }
                                    this.W.setAlpha((1.0f - this.E3) * this.F2);
                                }
                                ef8 ef8Var14 = this.p1;
                                bgbVar5 = ef8Var14.b;
                                if (bgbVar5 == null) {
                                    this.d0.a(this.d1, bgbVar5, z21 && this.C3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = ef8Var14.a;
                                    ckb ckbVar = this.d0;
                                    boolean z26 = this.d1;
                                    if (storyItem21 != null) {
                                        ckbVar.b(z26, storyItem21, z21 && this.C3);
                                    } else {
                                        ckbVar.b(z26, null, z21 && this.C3);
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
                                        this.f0.setReaction(yd9.d(reaction));
                                    }
                                }
                                bgbVar6 = this.p1.b;
                                if (bgbVar6 == null && bgbVar6.J) {
                                    g0();
                                    this.K1.set(this.p1.b.c.x);
                                    this.K1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.L1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.L1 = null;
                                    }
                                    hib hibVar = this.K1;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = hibVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(f73.h);
                                        this.L1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        hibVar.setAlpha(1.0f);
                                    }
                                } else if (this.K1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.L1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.L1 = null;
                                    }
                                    if (z21 && this.K1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.K1.animate().alpha(0.0f).setDuration(180L).setInterpolator(f73.h).withEndAction(new md8(this, b2));
                                        this.L1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.K1.setAlpha(0.0f);
                                        this.K1.setVisibility(8);
                                    }
                                }
                                df8 df8Var = this.Y0;
                                this.k0.getClass();
                                df8Var.a(qmb.D1, false);
                                if (this.l1 && this.p1.a != null) {
                                    cg4.b("StoryViewer displayed story dialogId=" + this.c1 + " storyId=" + this.p1.a.id + " " + this.p1.d());
                                }
                                if (this.d1) {
                                    yca.d(this.d2, this.c1, this.p1.a);
                                }
                                og0 og0Var = this.P0.b;
                                vfb vfbVar3 = this.k0.O0;
                                og0Var.setPadding(0, 0, (vfbVar3 != null || vfbVar3.g() == this.o1) ? 0 : bm.M(56.0f), 0);
                                mj7.s1(this.d2).l4.l(this.p1.a);
                                if (!z && !this.d1 && this.a3 == null && !hoa.S && hoa.T) {
                                    md8 md8Var = new md8(this, (byte) 3);
                                    this.a3 = md8Var;
                                    bm.g3(md8Var, 500L);
                                }
                                vm5Var3 = this.h0;
                                if ((vm5Var3 != null || !vm5Var3.W) && this.p1.h()) {
                                    this.k0.getClass();
                                    if (qmb.D1) {
                                        i3 = 0;
                                        if (mj7.e1().getInt("taptostorysoundhint", 0) < 2) {
                                            bm.r(this.r3);
                                            bm.g3(this.r3, 250L);
                                        }
                                        imageView = this.U;
                                        if (imageView != null) {
                                            imageView.setVisibility((!u0() || v0() || ((ef8Var3 = this.p1) != null && ef8Var3.e)) ? i3 : 8);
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
                            ((hmb) this.r1).a(this.k1, this.c1);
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
                        ef8 ef8Var142 = this.p1;
                        bgbVar5 = ef8Var142.b;
                        if (bgbVar5 == null) {
                        }
                        this.C3 = false;
                        this.d0.setTranslationX(this.W.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        bgbVar6 = this.p1.b;
                        if (bgbVar6 == null) {
                        }
                        if (this.K1 != null) {
                        }
                        df8 df8Var2 = this.Y0;
                        this.k0.getClass();
                        df8Var2.a(qmb.D1, false);
                        if (this.l1) {
                            cg4.b("StoryViewer displayed story dialogId=" + this.c1 + " storyId=" + this.p1.a.id + " " + this.p1.d());
                        }
                        if (this.d1) {
                        }
                        og0 og0Var2 = this.P0.b;
                        vfb vfbVar32 = this.k0.O0;
                        og0Var2.setPadding(0, 0, (vfbVar32 != null || vfbVar32.g() == this.o1) ? 0 : bm.M(56.0f), 0);
                        mj7.s1(this.d2).l4.l(this.p1.a);
                        if (!z) {
                            md8 md8Var2 = new md8(this, (byte) 3);
                            this.a3 = md8Var2;
                            bm.g3(md8Var2, 500L);
                        }
                        vm5Var3 = this.h0;
                        if (vm5Var3 != null) {
                        }
                        this.k0.getClass();
                        if (qmb.D1) {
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
                if (bgbVar8 != null) {
                }
                yd8Var = this.C1;
                if (yd8Var != null) {
                }
                if (this.p1.f) {
                }
                this.L0.c();
                this.x0 = 0L;
                this.z0 = false;
                bgbVar3 = this.p1.b;
                if (bgbVar3 != null) {
                }
                le8 le8Var2 = this.D0;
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
                bgbVar4 = this.p1.b;
                if (bgbVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                vm5Var = this.g0;
                if (vm5Var != null) {
                }
                vm5Var2 = this.h0;
                if (vm5Var2 != null) {
                }
                ef8 ef8Var92 = this.p1;
                storyItem8 = ef8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.p1.l();
                ef8Var = this.p1;
                if (!ef8Var.g) {
                }
                qmb qmbVar102 = ((hmb) bf8Var).d;
                qmbVar102.Z0 = false;
                qmbVar102.U();
                ef8 ef8Var102 = this.p1;
                if (ef8Var102.f) {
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
                gq7Var = this.B1;
                if (gq7Var != null) {
                }
                if (this.A1 != null) {
                }
                ef8Var2 = this.p1;
                if (ef8Var2.f) {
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
                ef8 ef8Var1422 = this.p1;
                bgbVar5 = ef8Var1422.b;
                if (bgbVar5 == null) {
                }
                this.C3 = false;
                this.d0.setTranslationX(this.W.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
                if (z7) {
                }
                bgbVar6 = this.p1.b;
                if (bgbVar6 == null) {
                }
                if (this.K1 != null) {
                }
                df8 df8Var22 = this.Y0;
                this.k0.getClass();
                df8Var22.a(qmb.D1, false);
                if (this.l1) {
                }
                if (this.d1) {
                }
                og0 og0Var22 = this.P0.b;
                vfb vfbVar322 = this.k0.O0;
                og0Var22.setPadding(0, 0, (vfbVar322 != null || vfbVar322.g() == this.o1) ? 0 : bm.M(56.0f), 0);
                mj7.s1(this.d2).l4.l(this.p1.a);
                if (!z) {
                }
                vm5Var3 = this.h0;
                if (vm5Var3 != null) {
                }
                this.k0.getClass();
                if (qmb.D1) {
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
        ef8 ef8Var72 = this.p1;
        TL_stories.StoryItem storyItem172 = ef8Var72.a;
        bgb bgbVar92 = ef8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (bgbVar92 == null || (gibVar = bgbVar92.c) == null) ? 0 : gibVar.f) == (storyItem12 == null ? storyItem12.id : (bgbVar8 == null || (gibVar2 = bgbVar8.c) == null) ? 0 : gibVar2.f)) {
        }
        if (z21) {
        }
        qmbVar = this.k0;
        if (qmbVar != null) {
            i6 = this.q3;
            groupCall = qg6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (bgbVar8 != null) {
        }
        yd8Var = this.C1;
        if (yd8Var != null) {
        }
        if (this.p1.f) {
        }
        this.L0.c();
        this.x0 = 0L;
        this.z0 = false;
        bgbVar3 = this.p1.b;
        if (bgbVar3 != null) {
        }
        le8 le8Var22 = this.D0;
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
        bgbVar4 = this.p1.b;
        if (bgbVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        vm5Var = this.g0;
        if (vm5Var != null) {
        }
        vm5Var2 = this.h0;
        if (vm5Var2 != null) {
        }
        ef8 ef8Var922 = this.p1;
        storyItem8 = ef8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.p1.l();
        ef8Var = this.p1;
        if (!ef8Var.g) {
        }
        qmb qmbVar1022 = ((hmb) bf8Var).d;
        qmbVar1022.Z0 = false;
        qmbVar1022.U();
        ef8 ef8Var1022 = this.p1;
        if (ef8Var1022.f) {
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
        gq7Var = this.B1;
        if (gq7Var != null) {
        }
        if (this.A1 != null) {
        }
        ef8Var2 = this.p1;
        if (ef8Var2.f) {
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
        ef8 ef8Var14222 = this.p1;
        bgbVar5 = ef8Var14222.b;
        if (bgbVar5 == null) {
        }
        this.C3 = false;
        this.d0.setTranslationX(this.W.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
        if (z7) {
        }
        bgbVar6 = this.p1.b;
        if (bgbVar6 == null) {
        }
        if (this.K1 != null) {
        }
        df8 df8Var222 = this.Y0;
        this.k0.getClass();
        df8Var222.a(qmb.D1, false);
        if (this.l1) {
        }
        if (this.d1) {
        }
        og0 og0Var222 = this.P0.b;
        vfb vfbVar3222 = this.k0.O0;
        og0Var222.setPadding(0, 0, (vfbVar3222 != null || vfbVar3222.g() == this.o1) ? 0 : bm.M(56.0f), 0);
        mj7.s1(this.d2).l4.l(this.p1.a);
        if (!z) {
        }
        vm5Var3 = this.h0;
        if (vm5Var3 != null) {
        }
        this.k0.getClass();
        if (qmb.D1) {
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
        if (mj7.s1(this.d2).x2()) {
            i5.b(this.d2);
            return;
        }
        int i = hoa.a0;
        if (i <= 0 || !this.L2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        hoa.a0 = i2;
        hoa.P(i2);
        de deVar = new de(0, this.c0, getContext());
        deVar.setTitle(ii6.M0(2131744445, null));
        deVar.n(ii6.M0(2131744446, null));
        String M0 = ii6.M0(2131746387, null);
        oe oeVar = new oe(runnable, (byte) 15);
        deVar.m0 = M0;
        deVar.n0 = oeVar;
        String M02 = ii6.M0(2131752564, null);
        jd8 jd8Var = new jd8((byte) 3);
        deVar.o0 = M02;
        deVar.p0 = jd8Var;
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
        String m = jo4.m(max, max, "_");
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
            ((sc9) arrayList.get(i6)).b(false);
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
                    K0((bgb) arrayList14.get(i - arrayList2.size()), imageReceiver, m);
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
                    bgb s = this.t1.s(j, storyItem3);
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
                        int i10 = (messageMedia == null || !bb7.M4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.Y(tt5.g(str4), m.concat("_pframe"), tt5.g(storyItem3.firstFramePath), m, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = m;
                                imageReceiver.Z(tt5.g(str4), str5, null, null, null, 0L, null, null, 0);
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
                                TLRPC.PhotoSize x = xf4.x(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                tt5 b = tt5.b(cgb.B(this.d2, storyItem3));
                                String concat = m.concat("_pframe");
                                tt5 c = tt5.c(x, storyItem3.media.getDocument());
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
                                    TLRPC.PhotoSize x2 = xf4.x(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    xf4.v(800, photo.sizes);
                                    imageReceiver2.Y(null, null, tt5.i(x2, photo), m, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !bb7.M4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = cgb.B(this.d2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = xf4.H(this.d2).G(storyItem);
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
                            sb2.append(URLEncoder.encode(xf4.C(B), "UTF-8"));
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
                            arrayList7.add(Uri.parse("tg://" + xf4.s(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (pt3.d()) {
                                            xf4.H(this.d2).Z(B, storyItem, 1, 1);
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
                                sc9 sc9Var = new sc9(this);
                                sc9Var.e(yd9.d(tL_mediaAreaSuggestedReaction.reaction));
                                sc9Var.b(this.B0);
                                arrayList10 = arrayList5;
                                arrayList10.add(sc9Var);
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
        hmb hmbVar = (hmb) this.r1;
        qmb qmbVar = hmbVar.d;
        if (hoa.j() && hoa.b()) {
            boolean z2 = qmbVar.H0;
            ArrayList arrayList17 = qmbVar.M0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((pmb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                pmb pmbVar = new pmb(qmbVar, qmbVar.D0, qmbVar.C0);
                pmbVar.setOnSeekUpdate(new teb((Object) hmbVar, (Object) pmbVar, (byte) 29));
                pmbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                pmbVar.document = document;
                if (document != null) {
                    ih4.J.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = ih4.I;
                }
                pmbVar.preparePlayer(uri, qmb.D1, qmb.B1);
                arrayList17.add(pmbVar);
                if (arrayList17.size() > 2) {
                    ((pmb) arrayList17.remove(i13)).release(null);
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
        cf8 cf8Var = this.P0;
        ad0 ad0Var = this.O0;
        if (j >= 0) {
            this.d1 = j == glc.h(this.d2).e();
            TLRPC.User X1 = mj7.s1(this.d2).X1(Long.valueOf(this.c1));
            TL_account.RequirementToContact P2 = mj7.s1(this.d2).P2(this.c1);
            this.g1 = !glc.h(this.d2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            this.i1 = si3.j(P2);
            ad0Var.q(X1);
            cf8Var.a.getImageReceiver().U(X1, ad0Var, null);
            L0(this.c1, true, false);
        } else {
            this.d1 = false;
            this.e1 = true;
            if (this.t1.g(j)) {
                this.c3 = true;
            } else {
                boolean z = o21.a;
            }
            TLRPC.Chat M0 = mj7.s1(this.d2).M0(Long.valueOf(-this.c1));
            boolean V = bf2.V(M0);
            this.f1 = !V;
            if (!V && mj7.s1(this.d2).N0(-this.c1) == null) {
                am7.a0(this.d2).H0(-this.c1, true, new CountDownLatch(1), false, false, 0);
            }
            this.g1 = this.f1 && !bf2.q(M0);
            this.i1 = mj7.s1(this.d2).M1(this.c1);
            ad0Var.p(M0);
            cf8Var.a.getImageReceiver().U(M0, ad0Var, null);
            L0(this.c1, true, false);
        }
        if (this.l1 && (this.d1 || this.e1)) {
            cgb cgbVar = this.t1;
            long j2 = this.c1;
            uo6 uo6Var = cgbVar.m;
            rtc rtcVar = (rtc) uo6Var.f(j2);
            if (rtcVar == null) {
                rtcVar = new rtc(cgbVar.a, j2, cgbVar);
                uo6Var.k(j2, rtcVar);
            }
            rtcVar.b(true);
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
        le8 le8Var = this.D0;
        qmb qmbVar = this.k0;
        int i2 = 8;
        ef8 ef8Var = this.p1;
        if (z2) {
            l0();
            if (this.C1 == null && (this.f1 || ef8Var.f)) {
                f0();
            }
            if (this.C1 != null) {
                TLRPC.Chat M02 = mj7.s1(this.d2).M0(Long.valueOf(-this.c1));
                yd8 yd8Var = this.C1;
                if (ef8Var.f || (!u0() && this.f1 && (bf2.q(M02) || bf2.s0(M02)))) {
                    i2 = 0;
                }
                yd8Var.setVisibility(i2);
                yd8 yd8Var2 = this.C1;
                boolean z3 = ef8Var.f;
                p0(true);
                yd8Var2.T1(z3);
                this.C1.a2(ef8Var.f && !p0(true) && (this.W1 || this.C1.X0), true);
                yw3 editField = this.C1.getEditField();
                long j3 = this.c1;
                TL_stories.StoryItem storyItem = ef8Var.a;
                qmbVar.getClass();
                editField.setText(qmb.y(j3, storyItem));
                this.C1.L1(this.d2, this.c1);
                this.C1.A2(M02, null);
            }
            io ioVar = this.r0;
            s83 s83Var = this.c0;
            if (ioVar == null) {
                io ioVar2 = new io(false, false, false);
                this.r0 = ioVar2;
                ge8 ge8Var = this.e0;
                ioVar2.setCallback(ge8Var);
                this.r0.u(s83Var.i(eyb.A6));
                this.r0.w(bm.M(14.0f));
                this.t0 = new gn(ge8Var);
            }
            ge8 ge8Var2 = this.q0;
            if (ge8Var2 != null && this.s0 == null) {
                io ioVar3 = new io(false, false, false);
                this.s0 = ioVar3;
                ioVar3.setCallback(ge8Var2);
                this.s0.u(s83Var.i(eyb.A6));
                this.s0.w(bm.M(14.0f));
                this.u0 = new gn(ge8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.b1 = getStoriesCount();
            le8Var.invalidate();
            invalidate();
        } else if (this.d1) {
            l0();
            boolean z4 = ef8Var.f;
            ge8 ge8Var3 = this.x1;
            if (z4) {
                ge8Var3.setVisibility(8);
                if (this.C1 == null) {
                    f0();
                }
                this.C1.setVisibility(0);
            } else {
                ge8Var3.setVisibility(0);
                yd8 yd8Var3 = this.C1;
                if (yd8Var3 != null) {
                    yd8Var3.setVisibility(8);
                }
            }
            yd8 yd8Var4 = this.C1;
            if (yd8Var4 != null) {
                boolean z5 = ef8Var.f;
                p0(true);
                yd8Var4.T1(z5);
                this.C1.a2(ef8Var.f && !p0(true) && (this.W1 || this.C1.X0), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.a1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(qmbVar.P0));
                    if (indexOf < 0 && !this.a1.isEmpty()) {
                        if (qmbVar.P0 > ((Integer) this.a1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (qmbVar.P0 < ((Integer) o40.h(1, this.a1)).intValue()) {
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
            le8Var.invalidate();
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
                this.H1.setVisibility(((!this.g1 || ef8Var.f) && !this.h1) ? 8 : 0);
            }
            hib hibVar = this.K1;
            if (hibVar != null) {
                hibVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            yd8 yd8Var5 = this.C1;
            if (yd8Var5 != null) {
                yd8Var5.setVisibility((u0() || tlc.C(this.c1)) ? 8 : 0);
                yd8 yd8Var6 = this.C1;
                boolean z6 = ef8Var.f;
                p0(true);
                yd8Var6.T1(z6);
                this.C1.a2(ef8Var.f && !p0(true) && (this.W1 || this.C1.X0), true);
                yw3 editField2 = this.C1.getEditField();
                long j4 = this.c1;
                TL_stories.StoryItem storyItem2 = ef8Var.a;
                qmbVar.getClass();
                editField2.setText(qmb.y(j4, storyItem2));
                this.C1.L1(this.d2, this.c1);
                TLRPC.UserFull Y1 = mj7.s1(this.d2).Y1(this.c1);
                if (Y1 != null) {
                    this.C1.A2(null, Y1);
                } else {
                    mj7.s1(this.d2).f3(mj7.s1(this.d2).X1(Long.valueOf(this.c1)), this.a2, false, null);
                }
            }
            this.b1 = getStoriesCount();
            ge8 ge8Var4 = this.x1;
            if (ge8Var4 != null) {
                ge8Var4.setVisibility(8);
            }
            le8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.h1;
        TextView textView = this.I1;
        if (z) {
            if (textView != null) {
                textView.setText(ii6.M0(2131748541, null));
            }
            TextView textView2 = this.J1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(ii6.M0(this.f1 ? 2131744222 : 2131744050, null));
        }
        TextView textView3 = this.J1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.J1.setText(ii6.M0(2131744049, null));
        }
    }

    public final void Z() {
        pe8 pe8Var = this.l0;
        if (pe8Var.W.w()) {
            pe8Var.W.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.a1;
        qmb qmbVar = this.k0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.X0;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((bgb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == qmbVar.P0) {
                        this.k1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.a1.indexOf(Integer.valueOf(qmbVar.P0));
            if (indexOf < 0 && !this.a1.isEmpty()) {
                if (qmbVar.P0 > ((Integer) this.a1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (qmbVar.P0 < ((Integer) o40.h(1, this.a1)).intValue()) {
                    indexOf = this.a1.size() - 1;
                }
            }
            this.k1 = i + indexOf;
        } else {
            int i3 = qmbVar.e1.get(this.c1, -1);
            this.k1 = i3;
            if (i3 == -1 && !qmbVar.N0 && (peerStories = this.V0) != null && peerStories.max_read_id > 0) {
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
            ((hmb) this.r1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.e3;
        if (c8Var == null || this.d3 == null || c8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(qmb.B1 - 0.2f) < 0.05f) {
                this.e3.setSubtext(ii6.M0(2131743129, null));
            } else if (Math.abs(qmb.B1 - 0.5f) < 0.05f) {
                this.e3.setSubtext(ii6.M0(2131743131, null));
            } else if (Math.abs(qmb.B1 - 1.0f) < 0.05f) {
                this.e3.setSubtext(ii6.M0(2131743132, null));
            } else if (Math.abs(qmb.B1 - 1.5f) < 0.05f) {
                this.e3.setSubtext(ii6.M0(2131743133, null));
            } else {
                float abs = Math.abs(qmb.B1 - 2.0f);
                c8 c8Var2 = this.e3;
                if (abs < 0.05f) {
                    c8Var2.setSubtext(ii6.M0(2131743130, null));
                } else {
                    c8Var2.setSubtext(ii6.a0(null, null, 2131743134, pya.a(qmb.B1).concat("x")));
                }
            }
        }
        this.d3.x0(z, qmb.B1);
    }

    public final void b0(boolean z) {
        if (this.C1 != null && this.G2 && this.B0) {
            md8 md8Var = this.p3;
            bm.r(md8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.t1.B;
            this.C1.Q(true);
            boolean z2 = this.g1;
            ef8 ef8Var = this.p1;
            if ((z2 && !ef8Var.f) || this.h1) {
                this.L2 = false;
                this.C1.setEnabled(false);
                this.C1.V1(" ", z);
                return;
            }
            if (this.i1 > 0) {
                this.L2 = false;
                this.C1.setEnabled(true);
                this.C1.V1(k9b.U0(ii6.a0(null, null, 2131743484, ii6.E(this.i1, ','))), z);
                return;
            }
            if (!ef8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.d2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.L2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.d2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.C1.getEditField().getPaint().measureText(ii6.a0(null, null, 2131744448, String.format(locale, "%02d:%02d", 99, 99)));
                    this.C1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.C1.getEditField().getMeasuredWidth();
                    yd8 yd8Var = this.C1;
                    if (f >= measuredWidth) {
                        String a0 = ii6.a0(null, null, 2131744448, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        yd8Var.e = a0;
                        yd8Var.f = format;
                        yd8Var.w2(z);
                    } else {
                        yd8Var.V1(ii6.a0(null, null, 2131744449, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    bm.g3(md8Var, 1000L);
                    return;
                }
            }
            this.L2 = false;
            this.C1.setEnabled(true);
            boolean z3 = ef8Var.f;
            yd8 yd8Var2 = this.C1;
            if (!z3) {
                yd8Var2.V1(ii6.M0(this.f1 ? 2131745890 : 2131745895, null), z);
                return;
            }
            long starsPrice = yd8Var2.getStarsPrice();
            yd8 yd8Var3 = this.C1;
            if (starsPrice <= 0) {
                yd8Var3.V1(ii6.M0(2131751964, null), z);
                return;
            }
            yd8Var3.V1(k9b.a1(false, ii6.a0(null, null, 2131751963, ii6.E((int) starsPrice, ',')), this.C1.g7), z);
            ip2 ip2Var = this.C1.g7[0];
            if (ip2Var != null) {
                ip2Var.H = 0.9f;
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        vfb vfbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.W0;
        arrayList.clear();
        qmb qmbVar = this.k0;
        if (!qmbVar.N0) {
            ArrayList arrayList2 = this.a1;
            int i = 0;
            ArrayList arrayList3 = this.X0;
            if (arrayList2 != null && (vfbVar = qmbVar.O0) != null) {
                if (vfbVar instanceof pfb) {
                    arrayList3.clear();
                    ArrayList E = mj7.s1(this.d2).O1().E(this.c1);
                    String str = ((pfb) qmbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            bgb bgbVar = (bgb) E.get(i2);
                            gib gibVar = bgbVar.c;
                            if (gibVar != null && !gibVar.g && TextUtils.equals(gibVar.K0, str)) {
                                arrayList3.add(bgbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.a1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    bb7 f = qmbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (qmbVar.O0 != null) {
                while (i < qmbVar.O0.i.size()) {
                    arrayList.add(((bb7) qmbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = qmbVar.Q0;
                if (peerStories == null || si3.n(peerStories.peer) != this.c1) {
                    x = this.t1.x(this.c1);
                    this.V0 = x;
                    if (x == null) {
                        x = this.t1.y(this.c1);
                        this.V0 = x;
                    }
                } else {
                    x = qmbVar.Q0;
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
        } else if (!qmbVar.S0) {
            arrayList.add(qmbVar.T0);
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
            kd9 kd9Var = this.S2;
            if (i > 0) {
                bm.w1(kd9Var.getReactionsWindow().c);
                return true;
            }
            kd9Var.getReactionsWindow().d();
            return true;
        }
        je8 je8Var = this.K0;
        if (je8Var != null) {
            vm5 vm5Var = je8Var.c;
            if (vm5Var != null) {
                vm5Var.f(true);
                je8Var.c = null;
            }
            je8Var.b = null;
            je8Var.invalidate();
            je8Var.b(false);
        }
        pe8 pe8Var = this.l0;
        if (pe8Var.W.w()) {
            pe8Var.W.e(false);
            return true;
        }
        vm5 vm5Var2 = this.g0;
        if (vm5Var2 != null) {
            vm5Var2.f(true);
        }
        vm5 vm5Var3 = this.h0;
        if (vm5Var3 != null) {
            vm5Var3.f(true);
        }
        wm5 wm5Var = this.x2;
        if (wm5Var != null) {
            wm5Var.a();
        }
        af8 af8Var = this.U0;
        if (af8Var != null && af8Var.a) {
            af8Var.a();
            return true;
        }
        yd8 yd8Var = this.C1;
        if (yd8Var != null && yd8Var.V0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
            boolean z = this.C1.d1;
            de deVar = alertDialog$Builder.a;
            if (z) {
                deVar.S = ii6.M0(2131751354, null);
                deVar.U = ii6.M0(2131751355, null);
            } else {
                deVar.S = ii6.M0(2131751351, null);
                deVar.U = ii6.M0(2131751352, null);
            }
            alertDialog$Builder.j(ii6.M0(2131751353, null), new kd8(this, b));
            alertDialog$Builder.g(ii6.M0(2131751730, null), null);
            ((hmb) this.r1).h(deVar);
            return true;
        }
        kd9 kd9Var2 = this.G1;
        if (kd9Var2 != null && kd9Var2.getReactionsWindow() != null && !this.G1.getReactionsWindow().r) {
            this.G1.getReactionsWindow().d();
            return true;
        }
        yd8 yd8Var2 = this.C1;
        if (yd8Var2 != null && yd8Var2.T0()) {
            int i2 = this.Z1;
            yd8 yd8Var3 = this.C1;
            if (i2 > 0) {
                bm.w1(yd8Var3.getEmojiView());
                return true;
            }
            yd8Var3.N0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < bm.M(20.0f)) {
            if (pe8Var.getVisibility() != 0 || pe8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            pe8Var.D();
            this.H2 = false;
            this.D0.invalidate();
            return true;
        }
        yd8 yd8Var4 = this.C1;
        if (yd8Var4 != null) {
            long j = this.c1;
            TL_stories.StoryItem storyItem = this.p1.a;
            Editable editText = yd8Var4.getEditText();
            this.k0.getClass();
            qmb.N(j, storyItem, editText);
        }
        bm.w1(this.C1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        t02 t02Var;
        boolean z2;
        int i2;
        ef8 ef8Var = this.p1;
        TL_stories.StoryItem storyItem = ef8Var.a;
        if (storyItem == null) {
            storyItem = ef8Var.c;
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
            qmb qmbVar = this.k0;
            ge8 ge8Var = this.e0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.b2.setText(qmbVar.O0 == null ? ii6.M0(2131747769, null) : ii6.M0(2131747768, null));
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
                        TLObject b2 = mj7.s1(this.d2).b2(storyItem.views.recent_viewers.get(i4).longValue());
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.H(',', "Views", storyItem.views.views_count));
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
                ge8Var.getLayoutParams().width = bm.M(40.0f);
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
            TLRPC.Chat M0 = mj7.s1(this.d2).M0(Long.valueOf(-this.c1));
            if (!(this.f1 && (bf2.q(M0) || bf2.s0(M0))) && storyItem.views.views_count > 0) {
                this.b2.setText(qmbVar.O0 == null ? ii6.M0(2131747769, null) : ii6.M0(2131747768, null));
                this.b2.setTranslationX(bm.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new ip2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) bm.p0(storyItem.views.views_count, 0));
                this.b2.setText(spannableStringBuilder2);
            } else {
                this.b2.setText("");
            }
            ge8Var.getLayoutParams().width = (int) (bm.M(40.0f) + (this.v0 ? this.r0.d + bm.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.x1.getLayoutParams()).rightMargin = bm.M(40.0f) + ge8Var.getLayoutParams().width;
            ge8 ge8Var2 = this.q0;
            if (ge8Var2 != null) {
                ge8Var2.getLayoutParams().width = (int) (bm.M(40.0f) + (this.w0 ? this.s0.d + bm.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.x1.getLayoutParams()).rightMargin += ge8Var2.getLayoutParams().width;
                ge8Var2.requestLayout();
            }
            this.x1.requestLayout();
            ge8Var.requestLayout();
            this.c2.setVisibility(8);
            this.g2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = ef8Var.a;
            je8 je8Var = this.K0;
            if (storyItem2 == null) {
                je8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < je8Var.getChildCount(); i8++) {
                if (je8Var.getChildAt(i8) instanceof fkb) {
                    ((fkb) je8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.j2 == null) {
            o51 o51Var = new o51(this, getContext(), this.c0);
            this.j2 = o51Var;
            o51Var.d3 = new ce8(this);
            o51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.E0();
            o51 o51Var2 = this.j2;
            o51Var2.X0 = true;
            o51Var2.v0();
            o51 o51Var3 = this.j2;
            o51Var3.Y0 = new de8(this);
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
        throw new UnsupportedOperationException("Method not decompiled: ff8.d1():void");
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qg6 qg6Var;
        int i3 = sv7.A5;
        qmb qmbVar = this.k0;
        boolean z = false;
        if (i == i3 || (i == sv7.C5 && qmbVar.O0 == objArr[0])) {
            bf8 bf8Var = this.r1;
            if (bf8Var == null || !((hmb) bf8Var).d.H0) {
                if (this.l1) {
                    b1();
                    if (this.b1 == 0) {
                        if (this.f2) {
                            return;
                        }
                        this.f2 = true;
                        ((hmb) this.r1).j();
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
                TL_stories.PeerStories peerStories = qmbVar.Q0;
                if (peerStories != null) {
                    this.t1.U(peerStories, true);
                } else {
                    long j = this.c1;
                    if (j != 0) {
                        cgb cgbVar = this.t1;
                        TL_stories.PeerStories x = cgbVar.x(j);
                        if (x == null) {
                            x = cgbVar.y(j);
                            z = true;
                        }
                        cgbVar.U(x, z);
                    }
                }
                c8 c8Var = this.T0;
                if (c8Var != null) {
                    c8Var.animate().alpha((this.t1.L(this.c1) && this.p1.e && !hoa.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == sv7.p3) {
            W0(false);
            return;
        }
        if (i == sv7.n4) {
            this.l0.b0.invalidate();
            return;
        }
        if (i == sv7.I5) {
            b0(true);
            return;
        }
        if (i == sv7.e3) {
            uy n = mj7.s1(this.d2).O1().n();
            if (n == null || !n.a(this.d2, 1) || this.r1 == null) {
                return;
            }
            zv0 zv0Var = new zv0(this, (byte) 9);
            Context X = bm.X(getContext());
            if (X == null) {
                X = LaunchActivity.I1;
            }
            ((hmb) this.r1).h(new cb6(n.b(), this.d2, null, X, zv0Var));
            return;
        }
        if (i == sv7.l3) {
            TL_account.RequirementToContact P2 = mj7.s1(this.d2).P2(this.c1);
            boolean z2 = this.c1 >= 0 && !glc.h(this.d2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            if (this.g1 == z2 && this.i1 == si3.j(P2)) {
                return;
            }
            this.g1 = z2;
            this.i1 = si3.j(P2);
            W0(false);
            b0(true);
            return;
        }
        if (i == sv7.V) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.c1 == (-((TLRPC.ChatFull) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != sv7.H2) {
            if (i == sv7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (qmbVar == null || (qg6Var = qmbVar.B0) == null || qg6Var.j() != longValue) {
            return;
        }
        W0(false);
        yd8 yd8Var = this.C1;
        if (yd8Var != null) {
            yd8Var.Q(true);
            this.C1.F2(true);
            b0(true);
        }
        td8 td8Var = this.m0;
        if (td8Var != null) {
            qg6 qg6Var2 = td8Var.Q;
            if (td8Var.I != (qg6Var2 != null ? qg6Var2.m() : 0L)) {
                td8Var.e.O(true);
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
        ge8 ge8Var = this.e0;
        if (z) {
            float measuredWidth = (ge8Var.getMeasuredWidth() / 2.0f) + ge8Var.getX() + linearLayout.getX();
            float measuredHeight = (ge8Var.getMeasuredHeight() / 2.0f) + ge8Var.getY() + linearLayout.getY();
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
            float measuredWidth2 = (ge8Var.getMeasuredWidth() / 2.0f) + ge8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (ge8Var.getMeasuredHeight() / 2.0f) + ge8Var.getY() + linearLayout.getY();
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
        yd8 yd8Var = this.C1;
        if (yd8Var != null) {
            zx1 zx1Var2 = yd8Var.n2;
            zx1 zx1Var3 = yd8Var.o2;
            if (yd8Var.getAlpha() == 0.0f || (zx1Var = yd8Var.f1) == null || zx1Var.getParent() == null || yd8Var.f1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(yd8Var.f1.getX() + zx1Var2.getX() + zx1Var3.getX() + yd8Var.getX(), yd8Var.f1.getY() + zx1Var2.getY() + zx1Var3.getY() + yd8Var.getY());
            if (yd8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, yd8Var.getMeasuredWidth(), yd8Var.getMeasuredHeight(), (int) (yd8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            yd8Var.f1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        n55 n55Var;
        float M;
        if (view == this.E2) {
            canvas.save();
            canvas.clipRect(0.0f, this.E2.getY(), getMeasuredWidth(), this.E2.getY() + this.E2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        yd8 yd8Var = this.C1;
        Paint paint = this.O1;
        ge8 ge8Var = this.e0;
        df8 df8Var = this.Y0;
        if (view == yd8Var) {
            float f = this.R1;
            ef8 ef8Var = this.p1;
            if (f > 0.0f && !ef8Var.f) {
                df8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), df8Var.l);
            }
            RectF rectF = df8Var.h;
            RectF rectF2 = df8Var.i;
            RectF rectF3 = df8Var.j;
            rectF.set(this.C1.getX(), this.C1.getY() + this.C1.getAnimatedTop() + bm.M(1.33f), this.C1.getX() + this.C1.getMeasuredWidth(), this.C1.getY() + this.C1.getMeasuredHeight());
            float M2 = bm.M(40.0f);
            if (ef8Var.f) {
                M = bm.M(46.0f);
                M2 = bm.M(46.0f);
                gq7 gq7Var = this.B1;
                if (gq7Var != null && gq7Var.getVisibility() == 0) {
                    M2 += bm.M(46.0f);
                }
            } else {
                if (this.t2) {
                    M2 += bm.M(46.0f);
                }
                if (this.u2 && this.e1) {
                    M2 += bm.M(46.0f);
                }
                if (ge8Var != null && ge8Var.getVisibility() == 0) {
                    M2 = (M2 - bm.M(40.0f)) + ge8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(bm.M(10.0f) + M, ((this.C1.getY() + this.C1.getMeasuredHeight()) - bm.M(5.0f)) - bm.M(38.0f), (getMeasuredWidth() - bm.M(10.0f)) - M2, (this.C1.getY() + this.C1.getMeasuredHeight()) - bm.M(5.0f));
            this.C1.setTranslationX((1.0f - this.R1) * M);
            this.C1.getEditField().setTranslationY(jo4.z(1.0f, this.R1, -bm.M(2.0f), this.C1.getMeasuredHeight() > bm.M(50.0f) ? ((1.0f - this.R1) * (this.C1.getMeasuredHeight() - bm.M(50.0f))) + 0.0f : 0.0f));
            float M3 = bm.M(50.0f) / 2.0f;
            bm.Y1(this.R1, rectF2, df8Var.h, rectF3);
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
            if (yd8Var != null && yd8Var.U0(view)) {
                float M4 = bm.M(30.0f);
                RectF rectF4 = df8Var.k;
                RectF rectF5 = df8Var.k;
                rectF4.set(0.0f, view.getY() + bm.M(1.0f), getWidth(), bm.M(20.0f) + getHeight());
                this.B3.rewind();
                this.B3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.B3);
                rm0 rm0Var2 = this.N1;
                if (rm0Var2 != null) {
                    rm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    rm0Var2.t(M4, M4, M4, M4);
                    rm0Var2.setAlpha(sv7.d4);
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
                    view.setTranslationY((this.p0.getY() + (ge8Var.getY() + (-(r2.getMeasuredHeight() - this.S2.getPaddingBottom())))) - bm.M(18.0f));
                } else {
                    le8 le8Var = this.D0;
                    if (view == le8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (n55Var = this.h3) != null && !n55Var.r) {
                        RecordingCanvas h = n55Var.h(getMeasuredWidth(), getMeasuredHeight());
                        h.drawColor(hp2.f(0.2f, -16777216, -1));
                        h.translate(le8Var.getX(), le8Var.getY());
                        view.draw(h);
                        n55Var.i();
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
        op2Var.setOnClickListener(new nd8(this, (byte) 5));
        addView(this.y1, j3f.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        s83 s83Var = this.c0;
        yd8 yd8Var = new yd8(this, bm.X(getContext()), this, new yv0(s83Var, (byte) 4));
        this.C1 = yd8Var;
        yw3 editField = yd8Var.getEditField();
        editField.getClass();
        qw3 qw3Var = new qw3(editField, (byte) 0);
        editField.u0 = qw3Var;
        qw3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        qw3 qw3Var2 = new qw3(editField, (byte) 1);
        editField.v0 = qw3Var2;
        qw3Var2.b = 5;
        qw3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.C1.getEditField().setScaleX(0.0f);
        this.C1.setOverrideKeyboardAnimation(true);
        this.C1.setClipChildren(false);
        this.C1.setDelegate(new zd8(this));
        setDelegate(this.C1);
        yd8 yd8Var2 = this.C1;
        yd8Var2.i6 = false;
        yd8Var2.j6 = true;
        if (this.p1.f) {
            yd8Var2.F1(false, false, false);
        } else {
            yd8Var2.F1(true, true, false);
        }
        this.C1.updateColors();
        yd8 yd8Var3 = this.C1;
        yd8Var3.k6 = true;
        addView(yd8Var3, j3f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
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
        c12Var.setOnClickListener(new kd8(this, (byte) 2));
        addView(this.D1, j3f.e(57, sv7.W4, 85));
        this.D1.setVisibility(8);
        this.C1.setSideButtonsForAttach(this.D1);
        this.j0 = getChildCount();
    }

    public final void g0() {
        if (this.K1 != null) {
            return;
        }
        hib hibVar = new hib(getContext(), this.c0);
        this.K1 = hibVar;
        hibVar.setOnClickListener(new nd8(this, (byte) 7));
        this.K1.setAlpha(0.0f);
        this.K1.setVisibility(8);
        addView(this.K1, j3f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        le8 le8Var = this.D0;
        Bitmap createBitmap = Bitmap.createBitmap(le8Var.getWidth(), le8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.k1;
    }

    public cgb getStoriesController() {
        return mj7.s1(this.d2).O1();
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
        gq7 gq7Var = new gq7(getContext(), this.i3);
        this.B1 = gq7Var;
        gq7Var.setOnClickListener(new nd8(this, (byte) 9));
        gq7 gq7Var2 = this.B1;
        qg6 qg6Var = qg6.N;
        boolean z = true;
        gq7Var2.b(qg6Var != null && qg6Var.r(), false);
        gq7 gq7Var3 = this.B1;
        qg6 qg6Var2 = qg6.N;
        if (qg6Var2 != null && !qg6Var2.G) {
            z = false;
        }
        gq7Var3.a(z, false);
        addView(this.B1, j3f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.A1 != null || getContext() == null) {
            return;
        }
        this.z1 = new o38(getContext(), this.d2);
        p38 p38Var = new p38(getContext(), this.z1, this.i3);
        this.A1 = p38Var;
        p38Var.setOnClickListener(new nd8(this, (byte) 10));
        this.A1.setOnLongClickListener(new pd8(this, (byte) 1));
        addView(this.A1, j3f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.z1, j3f.d(sv7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        this.I1.setText(ii6.M0(this.f1 ? 2131744222 : 2131744050, null));
        TextView textView2 = new TextView(getContext());
        this.J1 = textView2;
        textView2.setTextColor(-1);
        this.J1.setTextSize(1, 12.0f);
        TextView textView3 = this.J1;
        int M = bm.M(40.0f);
        textView3.setBackground(eyb.g0(M, M, M, M, 452984831, 855638015, 855638015));
        this.J1.setGravity(17);
        t9f.a(this.J1);
        this.J1.setText(ii6.M0(2131744049, null));
        this.J1.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        this.H1.addView(imageView, j3f.t(22, 22, 16, 12, 1, 4, 0));
        this.H1.addView(this.I1, j3f.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.H1.addView(this.J1, j3f.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.C1.addView(this.H1, j3f.d(-1, -1.0f, sv7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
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
        this.C2.setText(ii6.M0(2131744048, null));
        addView(this.C2, j3f.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.x1 != null) {
            return;
        }
        ge8 ge8Var = new ge8(this, getContext(), (byte) 0);
        this.x1 = ge8Var;
        ge8Var.setClickable(true);
        addView(this.x1, j3f.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        n91 n91Var = new n91(this, getContext());
        this.g2 = n91Var;
        n91Var.setOnClickListener(new nd8(this, (byte) 8));
        this.x1.addView(this.g2, j3f.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        t02 t02Var = new t02((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.c2 = t02Var;
        t02Var.setAvatarsTextSize(bm.M(18.0f));
        this.x1.addView(this.c2, j3f.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b2 = textView;
        textView.setTextSize(1, 14.0f);
        this.b2.setTextColor(-1);
        this.x1.addView(this.b2, j3f.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.Y0.s);
        n91 n91Var2 = this.g2;
        int M = bm.M(15.0f);
        int o = hp2.o(-1, sv7.E1);
        n91Var2.setBackground(eyb.g0(M, M, M, M, 0, o, o));
        imageView.setBackground(eyb.K(hp2.o(-1, sv7.E1), -bm.M(2.0f), -bm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.p1.f) {
            return;
        }
        boolean p = glc.h(this.d2).p();
        s83 s83Var = this.c0;
        if (p) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, ii6.M0(2131744447, null), false, s83Var).setOnClickListener(new nd8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(hp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        ud8 ud8Var = new ud8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, ii6.M0(2131744447, null), false, s83Var);
        c.setOnClickListener(new nd8(this, (byte) 13));
        c.setIcon(ud8Var);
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
        textView.setText(ii6.M0(2131744010, null));
        int i = eyb.A6;
        s83 s83Var = this.c0;
        gzb.X(textView, i, s83Var);
        TextView textView2 = new TextView(getContext());
        t9f.a(textView2);
        textView2.setText(ii6.M0(2131754215, null));
        int i2 = eyb.Bi;
        gzb.X(textView2, i2, s83Var);
        textView2.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 15.0f);
        int M = bm.M(8.0f);
        int i3 = eyb.xi;
        int u0 = eyb.u0(i3, s83Var);
        int o = hp2.o(eyb.u0(i2, s83Var), 30);
        xv9 g0 = eyb.g0(M, M, M, M, u0, o, o);
        czb M2 = gzb.M(i3);
        czb g = gzb.g(i2, 30);
        textView2.setBackground(g0);
        gzb.j(textView2, g0, M2, g, s83Var);
        textView2.setOnClickListener(new nd8(this, (byte) 6));
        linearLayout.addView(textView, j3f.o(-1, -2));
        linearLayout.addView(textView2, j3f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, j3f.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.D0.addView(frameLayout);
        this.B2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
        String M0 = ii6.M0(u0() ? 2131751523 : 2131751446, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ii6.M0(u0() ? 2131751524 : 2131751447, null);
        alertDialog$Builder.j(ii6.M0(2131751557, null), new kd8(this, b));
        alertDialog$Builder.g(ii6.M0(2131752564, null), new jd8((byte) 2));
        ((hmb) this.r1).h(deVar);
        deVar.i();
    }

    @Override // nwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0 = true;
        this.F0.I();
        this.H0.I();
        this.G0.I();
        this.M2.I();
        this.O2.I();
        yd8 yd8Var = this.C1;
        if (yd8Var != null) {
            yd8Var.i1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I0;
            if (i >= arrayList.size()) {
                sv7.f(this.d2).b(this, sv7.V);
                sv7.f(this.d2).b(this, sv7.H2);
                sv7.f(this.d2).b(this, sv7.A5);
                sv7.f(this.d2).b(this, sv7.p3);
                sv7.f(this.d2).b(this, sv7.C5);
                sv7.f(this.d2).b(this, sv7.I5);
                sv7.f(this.d2).b(this, sv7.e3);
                sv7.f(this.d2).b(this, sv7.l3);
                sv7.f(this.d2).b(this, sv7.E);
                sv7.e().b(this, sv7.n4);
                return;
            }
            ((sc9) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // nwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0 = false;
        this.F0.K();
        this.H0.K();
        this.G0.K();
        this.M2.K();
        this.O2.K();
        yd8 yd8Var = this.C1;
        if (yd8Var != null) {
            yd8Var.h1();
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
                sv7.f(this.d2).n(this, sv7.V);
                sv7.f(this.d2).n(this, sv7.H2);
                sv7.f(this.d2).n(this, sv7.A5);
                sv7.f(this.d2).n(this, sv7.p3);
                sv7.f(this.d2).n(this, sv7.C5);
                sv7.f(this.d2).n(this, sv7.I5);
                sv7.f(this.d2).n(this, sv7.e3);
                sv7.f(this.d2).n(this, sv7.l3);
                sv7.f(this.d2).n(this, sv7.E);
                sv7.e().n(this, sv7.n4);
                return;
            }
            ((sc9) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // nwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        kd9 kd9Var;
        ae8 ae8Var;
        qmb qmbVar = this.k0;
        if (qmbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = bm.m;
        }
        byte b = 0;
        if (this.l1 && this.A2 == null) {
            this.Z1 = ((hmb) this.r1).d.q0;
        } else {
            this.Z1 = 0;
        }
        int size = qmbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.Z1;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.Z1 < bm.M(20.0f)) {
            this.Z1 = 0;
        }
        int i3 = this.Z1;
        kd9 kd9Var2 = this.S2;
        if (kd9Var2 == null || kd9Var2.getReactionsWindow() == null || this.S2.getReactionsWindow().r) {
            yd8 yd8Var = this.C1;
            if (yd8Var != null && (yd8Var.T0() || this.C1.Z3)) {
                int measuredHeight = this.C1.getEmojiView().getMeasuredHeight();
                yd8 yd8Var2 = this.C1;
                if (measuredHeight == 0) {
                    i3 = yd8Var2.getEmojiPadding();
                } else if (yd8Var2.o4) {
                    yd8Var2.R();
                    i3 = this.C1.getStickersExpandedHeight();
                } else {
                    i3 = yd8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.S2.getReactionsWindow().c.animate().translationY(-this.Z1).setDuration(250L).setInterpolator(kb.w).start();
            i3 = 0;
        }
        boolean z2 = this.W1;
        int i4 = this.P1;
        cf8 cf8Var = this.P0;
        byte b2 = 1;
        if (i4 != i3) {
            this.W1 = false;
            ef8 ef8Var = this.p1;
            if (i3 <= 0 || !this.l1) {
                f = 8.0f;
                yd8 yd8Var3 = this.C1;
                if (yd8Var3 != null) {
                    qmb.N(this.c1, ef8Var.a, yd8Var3.getEditText());
                }
            } else {
                this.W1 = true;
                this.J2 = false;
                this.U1 = i3;
                if (this.G1 == null) {
                    f = 8.0f;
                    kd9 kd9Var3 = new kd9(1, this.d2, new yv0(this.c0, (byte) 6), getContext(), LaunchActivity.Q());
                    this.G1 = kd9Var3;
                    kd9Var3.setHint(ii6.M0(this.f1 ? 2131744223 : 2131744060, null));
                    kd9 kd9Var4 = this.G1;
                    kd9Var4.O0 = true;
                    addView(kd9Var4, this.j0, j3f.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.G1.setDelegate(new ie8(this));
                    this.G1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.G1.setFragment(LaunchActivity.Q());
                this.G1.setHint(ii6.M0(this.f1 ? 2131744223 : 2131744060, null));
                ud9 ud9Var = ud9.B;
                if (ud9Var != null) {
                    ud9Var.l = true;
                }
                ud9 ud9Var2 = ud9.C;
                if (ud9Var2 != null) {
                    ud9Var2.l = true;
                }
            }
            yd8 yd8Var4 = this.C1;
            if (yd8Var4 != null) {
                yd8Var4.a2(ef8Var.f && !p0(true) && this.W1, true);
            }
            if (this.W1 && (ae8Var = this.E2) != null) {
                ae8Var.setVisibility(0);
            }
            if (!this.W1 && (kd9Var = this.G1) != null) {
                kd9Var.k();
            }
            cf8Var.setEnabled(!this.W1);
            if (this.C1 != null) {
                bm.W3(null, !this.W1, 0.1f, true, true);
            }
            if (this.l1 && this.W1) {
                qmb qmbVar2 = ((hmb) this.r1).d;
                if (!qmbVar2.y) {
                    qmbVar2.y = true;
                    qmbVar2.U();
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
            ofFloat.addUpdateListener(new qd8(this, b));
            this.Q1.addListener(new wd8(this, b2));
            boolean z3 = this.W1;
            ValueAnimator valueAnimator2 = this.Q1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.Q1.setInterpolator(kb.w);
                qmbVar.i();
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
                        canvas.drawColor(hp2.o(-1, sv7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (ef8Var.f) {
                        vm5 vm5Var = this.E1;
                        if (vm5Var != null) {
                            if (!vm5Var.W) {
                                removeView(vm5Var);
                            }
                        }
                        if (!p0(true) && mj7.e1().getInt("taptostoryhighlighthint", 0) < 3) {
                            mj7.e1().edit().putInt("taptostoryhighlighthint", mj7.e1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            vm5 vm5Var2 = new vm5(getContext(), 3);
                            this.E1 = vm5Var2;
                            vm5Var2.u(ii6.M0(2131748531, null));
                            this.E1.setPadding(bm.M(f), 0, bm.M(f), 0);
                            vm5 vm5Var3 = this.E1;
                            vm5Var3.L = Layout.Alignment.ALIGN_OPPOSITE;
                            vm5Var3.r0 = new h28(this, vm5Var2, (byte) 18);
                            addView(vm5Var3, j3f.e(-1, 100, 87));
                            this.E1.w();
                            d1();
                        }
                    }
                } else {
                    yd8 yd8Var5 = this.C1;
                    if (yd8Var5 != null) {
                        yd8Var5.getEditField().clearFocus();
                    }
                    vm5 vm5Var4 = this.E1;
                    if (vm5Var4 != null) {
                        vm5Var4.f(true);
                    }
                }
                this.V1 = true;
            } else {
                this.V1 = false;
            }
        } else {
            f = 8.0f;
        }
        yd8 yd8Var6 = this.C1;
        if (yd8Var6 != null && yd8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.C1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        le8 le8Var = this.D0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) le8Var.getLayoutParams();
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
            le8Var.setLayoutParams(layoutParams2);
        }
        ge8 ge8Var = this.x1;
        if (ge8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ge8Var.getLayoutParams();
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
                        layoutParams5.bottomMargin = qs9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = bm.M(64.0f) + i3;
                    }
                }
                z = this.Y1;
                pe8 pe8Var = this.l0;
                LinearLayout linearLayout = this.p0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - bm.M(12.0f)) - bm.M(40.0f);
                    int M3 = this.d1 ? bm.M(40.0f) : bm.M(56.0f);
                    ((FrameLayout.LayoutParams) pe8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.X1 != this.Y1) {
                        pe8Var.setLayoutParams((FrameLayout.LayoutParams) pe8Var.getLayoutParams());
                    }
                    pe8Var.u0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = bm.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) pe8Var.getLayoutParams()).bottomMargin = bm.M(f);
                    if (this.X1 != this.Y1) {
                        pe8Var.setLayoutParams((FrameLayout.LayoutParams) pe8Var.getLayoutParams());
                    }
                    pe8Var.u0 = bm.M(f);
                }
                this.w2 = true;
                M = bm.M(48.0f);
                if (this.d0.getVisibility() == 0) {
                    M += bm.M(60.0f);
                }
                if (this.W.getVisibility() == 0) {
                    M += bm.M(40.0f);
                }
                og0 og0Var = cf8Var.b;
                TextView[] textViewArr = cf8Var.c;
                layoutParams = (FrameLayout.LayoutParams) og0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    cf8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.X1 = this.Y1;
            }
            acVar2.setTextColor(hp2.o(-1, sv7.U2));
            layoutParams4.topMargin = ((M2 + size2) - bm.M(12.0f)) - bm.M(40.0f);
        }
        c = 0;
        rVar = this.k2;
        if (rVar != null) {
        }
        z = this.Y1;
        pe8 pe8Var2 = this.l0;
        LinearLayout linearLayout2 = this.p0;
        if (z) {
        }
        this.w2 = true;
        M = bm.M(48.0f);
        if (this.d0.getVisibility() == 0) {
        }
        if (this.W.getVisibility() == 0) {
        }
        og0 og0Var2 = cf8Var.b;
        TextView[] textViewArr2 = cf8Var.c;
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
        qg6 qg6Var;
        TLRPC.Peer l;
        long e = glc.h(this.d2).e();
        long j = this.c1;
        qmb qmbVar = this.k0;
        if (j >= 0) {
            if (qmbVar == null || (qg6Var = qmbVar.B0) == null || !qg6Var.o()) {
                return false;
            }
            return !z || (l = qmbVar.B0.l()) == null || this.c1 == si3.n(l) || si3.n(l) == e || this.c1 == e;
        }
        qg6 qg6Var2 = qmbVar.B0;
        if (qg6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = qg6Var2.l();
        TLRPC.Chat M0 = mj7.s1(this.d2).M0(Long.valueOf(-this.c1));
        if (qmbVar.B0.o() || bf2.w(14, M0)) {
            return l2 == null || this.c1 == si3.n(l2) || si3.n(l2) == glc.h(this.d2).e();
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
        le8 le8Var = this.D0;
        canvas.scale(i / le8Var.getMeasuredWidth(), i2 / le8Var.getMeasuredHeight());
        this.F0.h(canvas, null);
        canvas.restore();
    }

    public final void r0(zjb zjbVar, TL_stories.StoryItem storyItem) {
        bf8 bf8Var = this.r1;
        bkb bkbVar = new bkb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.c0);
        bkbVar.M0(zjbVar);
        rs1 rs1Var = bkbVar.h1;
        if (rs1Var != null) {
            for (View view : rs1Var.getViewPages()) {
                if (view instanceof vjb) {
                    ((vjb) view).f(false);
                }
            }
        }
        bkbVar.G0(true);
        bkbVar.J1 = new ht6(this, storyItem, (byte) 29);
        ((hmb) bf8Var).h(bkbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.G1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        vm5 vm5Var;
        k40 k40Var;
        gy gyVar;
        if (viewGroup != null) {
            vm5 vm5Var2 = this.g0;
            if ((vm5Var2 == null || !vm5Var2.W) && ((vm5Var = this.h0) == null || !vm5Var.W)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        pe8 pe8Var = this.l0;
                        if (childAt == pe8Var) {
                            Rect rect = bm.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                ehb ehbVar = pe8Var.b0;
                                if (ehbVar.x == 1.0f && !pe8Var.s0) {
                                    if (top > ehbVar.getTranslationY() + (pe8Var.r0.getTop() - pe8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = bm.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.D0 || (k40Var = this.n2) == null || (gyVar = (gy) k40Var.e) == null || !s0(gyVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            je8 je8Var = this.K0;
                            if (childAt == je8Var && je8Var.b == null && (f < bm.M(60.0f) || f > viewGroup.getMeasuredWidth() - bm.M(60.0f))) {
                                Matrix matrix = je8Var.e;
                                float[] fArr = je8Var.f;
                                for (int i2 = 0; i2 < je8Var.getChildCount(); i2++) {
                                    View childAt2 = je8Var.getChildAt(i2);
                                    if (childAt2 != je8Var.d && (childAt2 instanceof fkb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                td8 td8Var = this.m0;
                                if (childAt == td8Var) {
                                    uyb uybVar = td8Var.f;
                                    cv cvVar = td8Var.c;
                                    uyb uybVar2 = td8Var.f;
                                    uybVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - td8Var.getX()) - uybVar2.getX()), (int) ((f2 - td8Var.getY()) - uybVar2.getY()))) {
                                        if (td8Var.g0) {
                                            continue;
                                        } else if (!this.W1) {
                                            if (f2 <= td8Var.r() + td8Var.getY() && cvVar.G(f, (f2 - td8Var.getY()) - cvVar.getY()) == null) {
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
                                            yd8 yd8Var = this.C1;
                                            if (yd8Var != null && childAt == yd8Var.getRecordCircle()) {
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
        this.t1 = mj7.s1(i).g0;
        this.L0.b = i;
        kd9 kd9Var = this.G1;
        if (kd9Var != null) {
            kd9Var.setCurrentAccount(i);
            this.G1.m(null, null, true);
        }
        kd9 kd9Var2 = this.S2;
        if (kd9Var2 != null) {
            kd9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(bf8 bf8Var) {
        this.r1 = bf8Var;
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
                hd7 hd7Var = this.w3;
                if (z) {
                    bm.r(hd7Var);
                    bm.g3(hd7Var, 250L);
                } else {
                    bm.r(hd7Var);
                    qmb qmbVar = ((hmb) this.r1).d;
                    qmbVar.l1 = true;
                    qmbVar.U();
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
        le8 le8Var = this.D0;
        float x2 = view.getX() + le8Var.getX() + x;
        float y = view.getY() + le8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        vfb vfbVar;
        qmb qmbVar = this.k0;
        return (qmbVar == null || (vfbVar = qmbVar.O0) == null || vfbVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        TLRPC.User X1;
        return u0() && (X1 = mj7.s1(this.d2).X1(Long.valueOf(this.k0.O0.d))) != null && X1.bot && X1.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.E3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-bm.M(8.0f)) * this.E3;
        cf8 cf8Var = this.P0;
        cf8Var.setTranslationY(f);
        cf8Var.setAlpha(1.0f - this.E3);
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
        ge8 ge8Var = this.x1;
        if (ge8Var != null) {
            ge8Var.setTranslationY(bm.M(8.0f) * this.E3);
            this.x1.setAlpha(1.0f - this.E3);
        }
        ckb ckbVar = this.d0;
        if (ckbVar != null) {
            ckbVar.setTranslationY((-bm.M(8.0f)) * this.E3);
            ckbVar.setAlpha(1.0f - this.E3);
        }
        this.l0.setAlpha(1.0f - this.E3);
        bf8 bf8Var = this.r1;
        float f5 = bf8Var == null ? 0.0f : ((hmb) bf8Var).d.W;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        ge8 ge8Var2 = this.e0;
        if (ge8Var2 != null) {
            ge8Var2.setAlpha((1.0f - this.E3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.o0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.E3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ge8 ge8Var3 = this.q0;
        if (ge8Var3 != null) {
            ge8Var3.setAlpha((1.0f - this.E3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        yd8 yd8Var = this.C1;
        if (yd8Var != null) {
            yd8Var.setAlpha(1.0f - this.E3);
            invalidate();
        }
        this.D0.invalidate();
    }

    public final void y0(yd9 yd9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        ef8 ef8Var = this.p1;
        TL_stories.StoryItem storyItem = ef8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && yd9Var == null) {
            V();
            this.t1.i0(this.c1, ef8Var.a, null);
        } else if (yd9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qy6.d0(this.d2).r.get("❤");
            if (tL_availableReaction != null) {
                this.Q2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = ud9.a();
                tt5 b = tt5.b(document);
                ImageReceiver imageReceiver = this.M2;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                this.R2 = true;
                this.t1.i0(this.c1, ef8Var.a, yd9.c(tL_availableReaction));
            }
        } else {
            V();
            this.t1.i0(this.c1, ef8Var.a, yd9Var);
        }
        TL_stories.StoryItem storyItem2 = ef8Var.a;
        ge8 ge8Var = this.e0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.f0.setReaction(null);
            ge8Var.setContentDescription(ii6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.f0.setReaction(yd9.d(reaction));
            ge8Var.setContentDescription(ii6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.e1 && z2) {
            TL_stories.StoryItem storyItem3 = ef8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = ef8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = ef8Var.a;
        be9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        qg6 qg6Var;
        if (this.o3 == null) {
            qmb qmbVar = this.k0;
            if (qmbVar != null && (qg6Var = qmbVar.B0) != null) {
                if (qg6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = mj7.s1(this.d2).L1(this.c1, true);
            this.o3 = L1;
            yd8 yd8Var = this.C1;
            if (yd8Var == null || L1 == null) {
                return;
            }
            yd8Var.F2(true);
        }
    }
}
