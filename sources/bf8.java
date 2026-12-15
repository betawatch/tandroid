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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public abstract class bf8 extends jwa implements kv7 {
    public static final /* synthetic */ int F3 = 0;
    public boolean A0;
    public k38 A1;
    public ae8 A2;
    public float A3;
    public boolean B0;
    public cq7 B1;
    public FrameLayout B2;
    private final Path B3;
    public boolean C0;
    public ud8 C1;
    public ac C2;
    public boolean C3;
    public final he8 D0;
    public c12 D1;
    public boolean D2;
    public ValueAnimator D3;
    public final FrameLayout E0;
    public sm5 E1;
    public wd8 E2;
    public float E3;
    public final hm F0;
    public ValueAnimator F1;
    public float F2;
    public final ImageReceiver G0;
    public gd9 G1;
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
    public final fe8 K0;
    public xhb K1;
    public boolean K2;
    public final sy3 L0;
    public ViewPropertyAnimator L1;
    public boolean L2;
    public bca M0;
    public final rm0 M1;
    public final ImageReceiver M2;
    public float N0;
    public final rm0 N1;
    public sm N2;
    public final ad0 O0;
    public final Paint O1;
    public final ImageReceiver O2;
    public final ye8 P0;
    public int P1;
    public qm P2;
    public final yhb Q0;
    public ValueAnimator Q1;
    public boolean Q2;
    public ovf R0;
    public float R1;
    public boolean R2;
    public int S0;
    public float S1;
    public gd9 S2;
    public c8 T0;
    public float T1;
    public boolean T2;
    public final ImageView U;
    public we8 U0;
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
    public final ze8 Y0;
    public boolean Y1;
    public int Y2;
    public final xv9 Z0;
    public int Z1;
    public int Z2;
    public final db9 a0;
    public ArrayList a1;
    public final int a2;
    public id8 a3;
    public final ImageView b0;
    public int b1;
    public TextView b2;
    public float b3;
    public final s83 c0;
    public long c1;
    public t02 c2;
    public boolean c3;
    public final sjb d0;
    public boolean d1;
    public int d2;
    public s37 d3;
    public final ce8 e0;
    public boolean e1;
    public int e2;
    public c8 e3;
    public cgb f0;
    public boolean f1;
    public boolean f2;
    public c8 f3;
    public sm5 g0;
    public boolean g1;
    public n91 g2;
    public final tm0 g3;
    public sm5 h0;
    public boolean h1;
    public boolean h2;
    public final k55 h3;
    public sm5 i0;
    public long i1;
    public float i2;
    public final km0 i3;
    public int j0;
    public final float j1;
    public o51 j2;
    public TL_stories.TL_premium_boostsStatus j3;
    public final gmb k0;
    public int k1;
    public r k2;
    public ii1 k3;
    public final le8 l0;
    public boolean l1;
    public int l2;
    public long l3;
    public final pd8 m0;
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
    public final af8 p1;
    public final gn p2;
    public final id8 p3;
    public final ce8 q0;
    public final eq q1;
    public final gn q2;
    public int q3;
    public io r0;
    public xe8 r1;
    public float r2;
    public final id8 r3;
    public io s0;
    public boolean s1;
    public long s2;
    public final ArrayList s3;
    public gn t0;
    public yfb t1;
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
    public final dd7 w3;
    public long x0;
    public ce8 x1;
    public tm5 x2;
    public final gn x3;
    public long y0;
    public op2 y1;
    public final um8 y2;
    public final gn y3;
    public boolean z0;
    public j38 z1;
    public boolean z2;
    public final gn z3;

    /* JADX WARN: Multi-variable type inference failed */
    public bf8(Context context, final gmb gmbVar, ze8 ze8Var, s83 s83Var) {
        super(context, null);
        this.C0 = true;
        this.I0 = new ArrayList();
        this.S0 = -5;
        this.j1 = 1.0f;
        af8 af8Var = new af8(this);
        this.p1 = af8Var;
        this.R1 = -1.0f;
        this.S1 = -1.0f;
        this.T1 = -1.0f;
        this.a2 = ConnectionsManager.generateClassGuid();
        this.p2 = new gn(this);
        this.q2 = new gn(this);
        um8 um8Var = new um8();
        this.y2 = um8Var;
        this.F2 = 1.0f;
        this.p3 = new id8(this, (byte) 0);
        this.r3 = new id8(this, (byte) 1);
        this.s3 = new ArrayList();
        this.t3 = new ArrayList();
        this.w3 = new dd7(this, (byte) 7);
        this.x3 = new gn(this);
        this.y3 = new gn(this);
        this.z3 = new gn(this);
        this.B3 = new Path();
        um8Var.E = new ul4((Object) this, (byte) 25);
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
        this.O0 = new ad0((rxb) null);
        this.k0 = gmbVar;
        this.Y0 = ze8Var;
        this.q1 = ze8Var.g;
        this.t1 = ij7.s1(wkc.t0).O1();
        ze8Var.l.setColor(-16777216);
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
        fe8 fe8Var = new fe8(this, context, this.D0, s83Var, gmbVar);
        this.K0 = fe8Var;
        km0 km0Var = new km0(s83Var, vxb.De, 0.8f);
        this.i3 = km0Var;
        g55 g55Var = new g55();
        g55Var.a(hp2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !doa.e()) {
            this.h3 = null;
        } else {
            k55 k55Var = new k55(g55Var);
            this.h3 = k55Var;
            k55Var.k(bm.M(8.0f));
            g55Var = k55Var;
        }
        ysc yscVar = new ysc(this);
        tm0 tm0Var = new tm0(g55Var, g55Var, g55Var);
        tm0Var.h = yscVar;
        tm0Var.i = this;
        this.g3 = tm0Var;
        this.M1 = tm0Var.c(this, km0Var, false);
        rm0 c = tm0Var.c(this, km0Var, false);
        this.N1 = c;
        c.v(bm.M(32.0f));
        he8 he8Var = new he8(this, context, ze8Var, gmbVar);
        this.D0 = he8Var;
        he8Var.setClipChildren(false);
        this.L0 = new sy3(this.d2, he8Var);
        he8Var.addView(fe8Var, x2f.c(-1.0f, -1));
        le8 le8Var = new le8(this, getContext(), gmbVar.E, gmbVar, s83Var);
        this.l0 = le8Var;
        le8Var.b0.setOnClickListener(new jd8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.o0 = imageView;
        imageView.setImageDrawable(ze8Var.m);
        int M = bm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new jd8(this, (byte) 2));
        imageView.setContentDescription(fi6.M0(2131745093, null));
        h9f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(ze8Var.n);
        imageView2.setPadding(M, M, M, M);
        ce8 ce8Var = new ce8(this, getContext(), (byte) 1);
        this.q0 = ce8Var;
        io ioVar = this.s0;
        if (ioVar != null) {
            ioVar.setCallback(ce8Var);
        }
        ce8Var.setWillNotDraw(false);
        ce8Var.setOnClickListener(new jd8(this, (byte) 3));
        ce8 ce8Var2 = new ce8(this, getContext(), (byte) 2);
        this.e0 = ce8Var2;
        io ioVar2 = this.r0;
        if (ioVar2 != null) {
            ioVar2.setCallback(ce8Var2);
        }
        ce8Var2.setWillNotDraw(false);
        ce8Var2.setOnClickListener(new jd8(this, (byte) 4));
        ce8Var2.setOnLongClickListener(new v0(this, gmbVar, (byte) 6));
        cgb cgbVar = new cgb(context, ze8Var);
        this.f0 = cgbVar;
        cgbVar.setPadding(M, M, M, M);
        ce8Var2.addView(this.f0, x2f.e(40, 40, 3));
        ce8Var.addView(imageView2, x2f.e(40, 40, 3));
        h9f.b(ce8Var2, 0.3f, 5.0f);
        h9f.b(ce8Var, 0.3f, 5.0f);
        final byte b = 1;
        hmVar.A1 = true;
        hmVar.p0(he8Var);
        xv9 xv9Var = new xv9(10);
        this.Z0 = xv9Var;
        he8Var.setOutlineProvider(xv9Var);
        he8Var.setClipToOutline(true);
        addView(he8Var);
        ye8 ye8Var = new ye8(context, af8Var);
        this.P0 = ye8Var;
        ye8Var.setOnClickListener(new View.OnClickListener(this) { // from class: kd8
            public final /* synthetic */ bf8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                gmb gmbVar2 = gmbVar;
                bf8 bf8Var = this.b;
                switch (b2) {
                    case 0:
                        if (!bf8Var.p1.h()) {
                            bf8Var.R0(true);
                            break;
                        } else {
                            gmbVar2.T();
                            if (!gmb.D1) {
                                ij7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            bf8Var.W.setContentDescription(fi6.M0(!gmb.D1 ? 2131748025 : 2131743407, null));
                            break;
                        }
                    default:
                        long j = wkc.h(bf8Var.d2).n;
                        long j2 = bf8Var.c1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                gmbVar2.L(gw1.da(j2));
                                break;
                            } else {
                                gmbVar2.L(ProfileActivity.b3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = a37.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", bf8Var.c1);
                            gmbVar2.L(new us6(j3, null));
                            break;
                        }
                }
            }
        });
        he8Var.addView(ye8Var, x2f.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, x2f.r(40, 40, 5));
        linearLayout.addView(ce8Var, x2f.r(40, 40, 5));
        linearLayout.addView(ce8Var2, x2f.r(40, 40, 5));
        addView(linearLayout, x2f.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.U = imageView3;
        imageView3.setImageDrawable(ze8Var.q);
        imageView3.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView3.setBackground(vxb.c0(-1, 1, -1));
        imageView3.setContentDescription(fi6.M0(2131754834, null));
        he8Var.addView(imageView3, x2f.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.V = imageView4;
        imageView4.setImageDrawable(ze8Var.r);
        imageView4.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        imageView4.setBackground(vxb.c0(-1, 1, -1));
        imageView4.setContentDescription(fi6.M0(2131754803, null));
        he8Var.addView(imageView4, x2f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new zb7(gmbVar, (byte) 12));
        imageView3.setOnClickListener(new hi(this, s83Var, gmbVar, context, ze8Var, (byte) 12));
        b6 b6Var = new b6(context, (byte) 23);
        this.W = b6Var;
        he8Var.addView(b6Var, x2f.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        db9 db9Var = new db9(context);
        this.a0 = db9Var;
        db9Var.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        b6Var.addView(db9Var);
        ImageView imageView5 = new ImageView(context);
        this.b0 = imageView5;
        imageView5.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        imageView5.setImageDrawable(ze8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        sjb sjbVar = new sjb(context);
        this.d0 = sjbVar;
        sjbVar.setOnClickListener(new jd8(this, (byte) 0));
        he8Var.addView(sjbVar, x2f.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b2 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: kd8
            public final /* synthetic */ bf8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                gmb gmbVar2 = gmbVar;
                bf8 bf8Var = this.b;
                switch (b22) {
                    case 0:
                        if (!bf8Var.p1.h()) {
                            bf8Var.R0(true);
                            break;
                        } else {
                            gmbVar2.T();
                            if (!gmb.D1) {
                                ij7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            bf8Var.W.setContentDescription(fi6.M0(!gmb.D1 ? 2131748025 : 2131743407, null));
                            break;
                        }
                    default:
                        long j = wkc.h(bf8Var.d2).n;
                        long j2 = bf8Var.c1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                gmbVar2.L(gw1.da(j2));
                                break;
                            } else {
                                gmbVar2.L(ProfileActivity.b3(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = a37.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", bf8Var.c1);
                            gmbVar2.L(new us6(j3, null));
                            break;
                        }
                }
            }
        });
        this.Q0 = new yhb(this, ze8Var);
        he8Var.addView(le8Var, x2f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.n0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        pd8 pd8Var = new pd8(this, context, gmbVar, gmbVar.w, view, frameLayout, gmbVar);
        this.m0 = pd8Var;
        he8Var.addView(view, x2f.e(-1, ov7.d3, 87));
        he8Var.addView(pd8Var, x2f.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        he8Var.addView(frameLayout, x2f.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = bm.M(20.0f);
        int o = hp2.o(-1, 100);
        b6Var.setBackground(vxb.g0(M2, M2, M2, M2, 0, o, o));
        int M3 = bm.M(20.0f);
        int o2 = hp2.o(-1, 100);
        imageView3.setBackground(vxb.g0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = bm.M(20.0f);
        int o3 = hp2.o(-1, 100);
        imageView4.setBackground(vxb.g0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = bm.M(20.0f);
        int o4 = hp2.o(-1, 100);
        imageView.setBackground(vxb.g0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = bm.M(20.0f);
        int o5 = hp2.o(-1, 100);
        ce8Var2.setBackground(vxb.g0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = bm.M(20.0f);
        int o6 = hp2.o(-1, 100);
        ce8Var.setBackground(vxb.g0(M7, M7, M7, M7, 0, o6, o6));
        hwb hwbVar = le8Var.W;
        View m = hwbVar.m(context);
        bm.E2(m);
        addView(m);
        hwbVar.D = new dt1(this, (byte) 2);
        hwbVar.Q(this);
    }

    public static void K0(xfb xfbVar, ImageReceiver imageReceiver, String str) {
        if (xfbVar.s) {
            imageReceiver.Y(null, null, qt5.g(xfbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(qt5.g(xfbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.d2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.p2.c;
        bda bdaVar = this.k0.x;
        return (1.0f - (bdaVar == null ? 0.0f : bdaVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        gmb gmbVar;
        if (!this.p1.f || (gmbVar = this.k0) == null || gmbVar.B0 == null || p0(true)) {
            return 0L;
        }
        return gmbVar.B0.m();
    }

    public final boolean A0() {
        ud8 ud8Var = this.C1;
        if (ud8Var == null) {
            return false;
        }
        boolean z = ud8Var.o3;
        if (z) {
            ud8Var.g2();
        }
        bm.g3(new id8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        od8 od8Var;
        vy0 vy0Var;
        int i;
        ij7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.C1.getTextWithEntities();
        long e = wkc.h(this.d2).e();
        TLRPC.Peer l = this.k0.B0.l();
        if (l != null) {
            e = ri3.n(l);
        }
        Context context = getContext();
        int i2 = this.d2;
        String r = ri3.r(i2, this.c1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.l3;
        od8 od8Var2 = new od8(this, (byte) 0);
        s83 s83Var = new s83();
        vy0 vy0Var2 = new vy0(1, (rxb) s83Var, context, false);
        vy0Var2.G();
        vy0Var2.u0 = false;
        LinearLayout i3 = ms9.i(context, 1);
        vy0Var2.N = i3;
        int[] iArr = ij7.s1(i2).W3;
        CharSequence j0 = xa7.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j2;
            od8Var = od8Var2;
            vy0Var = vy0Var2;
            i = ((bn[]) spannable.getSpans(0, j0.length(), bn.class)).length + ((ly3[]) spannable.getSpans(0, j0.length(), ly3.class)).length;
        } else {
            j = j2;
            od8Var = od8Var2;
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
        dg6 dg6Var = new dg6();
        dg6Var.c = e;
        dg6Var.f = textWithEntities;
        dg6Var.g = jArr[0];
        yf6 yf6Var = new yf6(i2, context, true);
        LinearLayout i7 = ms9.i(context, 0);
        kd kdVar = new kd(context, fi6.M0(2131748532, null), s83Var);
        i7.addView(kdVar, x2f.q(-1, -1, 1.0f, ov7.w1, 0, 0, 5, 0));
        kd kdVar2 = new kd(context, fi6.M0(2131748533, null), s83Var);
        i7.addView(kdVar2, x2f.q(-1, -1, 1.0f, ov7.w1, 5, 0, 5, 0));
        kd kdVar3 = new kd(context, fi6.M0(2131748534, null), s83Var);
        i7.addView(kdVar3, x2f.q(-1, -1, 1.0f, ov7.w1, 5, 0, 0, 0));
        km5 km5Var = new km5(context, s83Var, r6);
        od8 od8Var3 = od8Var;
        qmc[] qmcVarArr = {new jm5(jArr, o61Var, new ip2[1], dg6Var, yf6Var, i2, kdVar, kdVar2, kdVar3, km5Var, new boolean[]{true}, (byte) 0)};
        yf6Var.set(dg6Var);
        int i8 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = ij7.s1(i2).n4.U2.f();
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
        km5Var.f0 = iArr5;
        km5Var.setValue((int) jArr[0]);
        i3.addView(km5Var, x2f.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        qmcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        i3.addView(i7, x2f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i12 = vxb.d5;
        TextView b = abf.b(context, 20.0f, i12, true, s83Var);
        ms9.p(b, 17, null, 2131748529);
        i3.addView(b, x2f.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = abf.b(context, 14.0f, i12, false, s83Var);
        b2.setGravity(17);
        ms9.q(null, null, 2131748530, new Object[]{r}, b2);
        i3.addView(b2, x2f.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        i3.addView(yf6Var, x2f.t(-2, -2, 17, 42, 22, 42, 20));
        i3.addView(o61Var, x2f.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        vy0Var.show();
        o61Var.setOnClickListener(new rx4(od8Var3, jArr, vy0Var, (byte) 5));
    }

    public final void C0() {
        af8 af8Var = this.p1;
        if (af8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = af8Var.a.id;
        tL_stories_exportStoryLink.peer = ij7.s1(this.d2).j1(this.c1);
        ConnectionsManager.getInstance(this.d2).sendRequest(tL_stories_exportStoryLink, new be8());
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
        ((xlb) this.r1).h(this.j2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.c1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = ij7.s1(this.d2).S0(this.c1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.k0.L(new gw1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((fz9) r5).U == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((yy9) r5).b0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        ng6 ng6Var;
        dn8 dn8Var;
        dn8 dn8Var2;
        if (!this.l1) {
            this.n2.e = null;
            return;
        }
        af8 af8Var = this.p1;
        if (!af8Var.f) {
            if (!af8Var.e) {
                zf4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((xlb) this.r1).c(null, null, 0L, this.n2);
                k40 k40Var = this.n2;
                k40Var.e = null;
                k40Var.a = false;
                return;
            }
            if (af8Var.c() == null || !new File(this.p1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.p1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.c1;
                    try {
                        document2 = yfb.B(this.d2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.p1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = uf4.H(this.d2).G(this.p1.a);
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
                            sb.append(URLEncoder.encode(uf4.C(document2), "UTF-8"));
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
                            Uri parse = Uri.parse("tg://" + uf4.s(null, document2) + sb.toString());
                            zf4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.s2 = (long) (xa7.H0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((xlb) this.r1).c(document, uri, j, this.n2);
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
                zf4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.s2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                zf4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((xlb) this.r1).c(document, uri, j, this.n2);
            this.D0.invalidate();
            return;
        }
        xe8 xe8Var = this.r1;
        TL_stories.StoryItem storyItem3 = af8Var.a;
        long j2 = this.c1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        k40 k40Var2 = this.n2;
        xlb xlbVar = (xlb) xe8Var;
        xlbVar.i(true, true);
        ng6 ng6Var2 = xlbVar.d.B0;
        if (ng6Var2 == null || ng6Var2.b != j2 || !ng6Var2.i(inputGroupCall)) {
            og6 og6Var = xlbVar.d.E0;
            if (og6Var != null) {
                og6Var.e(j2, null);
                og6 og6Var2 = xlbVar.d.E0;
                og6Var2.getClass();
                ywb ywbVar = og6Var2.c;
                if (ywbVar != null) {
                    ywbVar.a();
                }
                ug6 ug6Var = og6Var2.e;
                if (ug6Var != null) {
                    if (ug6Var.d != 0 || ug6Var.e != 0) {
                        ug6Var.e = 0;
                        ug6Var.d = 0;
                        ug6Var.requestLayout();
                    }
                    n91 n91Var = og6Var2.f;
                    n91Var.c = null;
                    n91Var.invalidate();
                }
                og6Var2.y = false;
                og6Var2.f(false, false);
            }
            rg6 rg6Var = rg6.E;
            if (rg6Var == null || rg6Var.b == null || (dn8Var2 = rg6Var.a) == null || !dn8Var2.g() || !rg6Var.b.i(inputGroupCall)) {
                ng6Var = null;
            } else {
                ng6Var = rg6Var.b;
                if (rg6Var.a != null) {
                    bn8 bn8Var = rg6Var.e;
                    rg6Var.e = null;
                    qg6 qg6Var = rg6Var.d;
                    if (qg6Var != null) {
                        qg6Var.a = null;
                    }
                    tg6 tg6Var = rg6Var.f;
                    rg6Var.f = null;
                    rg6Var.a.a(new j85(bn8Var, tg6Var, (byte) 10));
                }
            }
            gmb gmbVar = xlbVar.d;
            ng6 ng6Var3 = gmbVar.B0;
            if (ng6Var3 != null && ng6Var3 != ng6Var) {
                if (ng6Var3.n || rg6.a(ng6Var3)) {
                    if (ng6Var == null) {
                        gmb gmbVar2 = xlbVar.d;
                        og6 og6Var3 = gmbVar2.E0;
                        ng6 ng6Var4 = gmbVar2.B0;
                        if (ng6Var4 instanceof fz9) {
                            ug6 ug6Var2 = og6Var3.e;
                            if (ug6Var2 != null) {
                            }
                        } else if (ng6Var4 instanceof yy9) {
                            ywb ywbVar2 = og6Var3.c;
                            if (ywbVar2 == null) {
                                ywbVar2 = null;
                            }
                            if (ywbVar2 != null) {
                            }
                        } else {
                            og6Var3.getClass();
                        }
                    }
                    xlbVar.d.B0.d();
                } else {
                    xlbVar.d.B0.h();
                }
                gmbVar = xlbVar.d;
                gmbVar.B0 = null;
            }
            if (ng6Var != null) {
                gmbVar.B0 = ng6Var;
            }
            rg6 rg6Var2 = rg6.E;
            if (rg6Var2 != null && (dn8Var = rg6Var2.a) != null && dn8Var.g()) {
                rg6Var2.a.b();
            }
            gmb gmbVar3 = xlbVar.d;
            fmb fmbVar = gmbVar3.A0;
            if (fmbVar != null) {
                fmbVar.release(null);
                gmbVar3 = xlbVar.d;
                gmbVar3.A0 = null;
            }
            k40 k40Var3 = gmbVar3.G0;
            if (k40Var3 != null) {
                k40Var3.c = null;
                k40Var3.b = null;
                k40Var3.a = false;
                k40Var3.e = null;
                k40Var3.f = null;
                k40Var3.d = null;
                k40Var3.m();
                gmbVar3 = xlbVar.d;
                gmbVar3.G0 = null;
            }
            if (gmbVar3.B0 == null) {
                ng6 ng6Var5 = ng6.N;
                if (ng6Var5 == null || !ng6Var5.i(inputGroupCall)) {
                    gmb gmbVar4 = xlbVar.d;
                    gmbVar4.B0 = ng6.g(xlbVar.c, gmbVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    xlbVar.d.B0 = ng6.N;
                }
            }
            gmb gmbVar5 = xlbVar.d;
            gmbVar5.E0.a(gmbVar5.B0);
            gmb gmbVar6 = xlbVar.d;
            ng6 ng6Var6 = gmbVar6.B0;
            rg6 rg6Var3 = rg6.E;
            if (rg6Var3 == null) {
                rg6Var3 = new rg6();
                rg6.E = rg6Var3;
            }
            dn8 dn8Var3 = rg6Var3.a;
            if (dn8Var3 != null && dn8Var3.f()) {
                dn8 dn8Var4 = rg6Var3.a;
                if (dn8Var4.c != 0) {
                    if (rg6Var3.b != ng6Var6) {
                        dn8Var4.b();
                    }
                    gmb gmbVar7 = xlbVar.d;
                    gmbVar7.G0 = k40Var2;
                    k40Var2.a = false;
                    k40Var2.e = gmbVar7.z0;
                    k40Var2.f = gmbVar7.E0.getVideoTextureView();
                    gmb gmbVar8 = xlbVar.d;
                    k40 k40Var4 = gmbVar8.G0;
                    og6 og6Var4 = gmbVar8.E0;
                    og6Var4.getClass();
                    k40Var4.d = null;
                    k40Var4.b = gmbVar8.B0;
                    og6Var4.e(j2, k40Var4);
                    xlbVar.d.G0.m();
                }
            }
            rg6Var3.c = gmbVar6;
            rg6Var3.b(ng6Var6);
            dn8 dn8Var5 = rg6Var3.a;
            if (dn8Var5 == null || !dn8Var5.f()) {
                rg6Var3.a = bf3.c().k(rg6Var3);
            }
            pg6 pg6Var = rg6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.I1;
            LaunchActivity launchActivity2 = rg6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.a1.remove(pg6Var);
                }
                rg6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.a1.add(pg6Var);
                }
            }
            rg6Var3.a.e();
            gmb gmbVar72 = xlbVar.d;
            gmbVar72.G0 = k40Var2;
            k40Var2.a = false;
            k40Var2.e = gmbVar72.z0;
            k40Var2.f = gmbVar72.E0.getVideoTextureView();
            gmb gmbVar82 = xlbVar.d;
            k40 k40Var42 = gmbVar82.G0;
            og6 og6Var42 = gmbVar82.E0;
            og6Var42.getClass();
            k40Var42.d = null;
            k40Var42.b = gmbVar82.B0;
            og6Var42.e(j2, k40Var42);
            xlbVar.d.G0.m();
        }
        this.D0.invalidate();
    }

    public final void G0() {
        af8 af8Var = this.p1;
        TL_stories.StoryItem storyItem = af8Var.a;
        if ((storyItem == null && af8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = af8Var.f();
        boolean z = af8Var.e;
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
                zf4.g(e, true);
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
                            nga.S(getAccountInstance(), null, null, parse, null, null, this.c1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            nga.S(getAccountInstance(), U0, str2, null, null, null, this.c1, null, null, storyItem, null, true, null, null);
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
            db9 db9Var = this.a0;
            if (z) {
                if (this.k0.a && Build.VERSION.SDK_INT < 33) {
                    gmb gmbVar = ((xlb) this.r1).d;
                    gmbVar.l1 = true;
                    gmbVar.U();
                    dd7 dd7Var = this.w3;
                    bm.r(dd7Var);
                    bm.g3(dd7Var, 100L);
                }
                F0(j);
                X0();
                db9Var.setAnimation(this.Y0.u);
                this.l1 = true;
                this.P0.a.getImageReceiver().v0(true, true);
                af8 af8Var = this.p1;
                if (af8Var.a != null) {
                    zf4.b("StoryViewer displayed story dialogId=" + this.c1 + " storyId=" + af8Var.a.id + " " + af8Var.d());
                }
            } else {
                Z();
                db9Var.a();
                this.M0 = null;
                this.m2 = false;
                this.p2.e(true, 0.0f);
                this.D0.invalidate();
                invalidate();
                a0();
                gmb gmbVar2 = ((xlb) this.r1).d;
                gmbVar2.I0 = false;
                gmbVar2.U();
            }
            this.F0.T(this.l1 ? 3 : 2);
            this.G0.T(this.l1 ? 2 : 0);
            this.H0.T(this.l1 ? 2 : 0);
            if (this.d1 || this.e1) {
                yfb yfbVar = this.t1;
                long j2 = this.c1;
                boolean z2 = this.l1;
                ro6 ro6Var = yfbVar.m;
                htc htcVar = (htc) ro6Var.f(j2);
                if (htcVar == null) {
                    htcVar = new htc(yfbVar.a, j2, yfbVar);
                    ro6Var.k(j2, htcVar);
                }
                htcVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.c1 != j) {
            af8 af8Var = this.p1;
            af8Var.b = null;
            af8Var.a = null;
        }
        this.c1 = j;
        this.a1 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.k0.Q0;
        yfb yfbVar = this.t1;
        boolean z = true;
        if (peerStories != null) {
            yfbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = yfbVar.x(j);
        if (x == null) {
            x = yfbVar.y(j);
        } else {
            z = false;
        }
        yfbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.m3 && this.n3 == z2) {
            return;
        }
        this.m3 = j;
        this.n3 = z2;
        ye8 ye8Var = this.P0;
        if (j < 0) {
            TLRPC.Chat M0 = ij7.s1(this.d2).M0(Long.valueOf(-j));
            og0 og0Var = ye8Var.b;
            og0 og0Var2 = ye8Var.b;
            og0Var.l(bm.D2(M0 == null ? "" : M0.title), false);
            if (M0 == null || !M0.verified) {
                og0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(ov7.d4);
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
            ye8Var.b.l(fi6.M0(2131745275, null), false);
            ye8Var.b.i(null);
            return;
        }
        TLRPC.User X1 = ij7.s1(this.d2).X1(Long.valueOf(j));
        if (X1 == null || !X1.verified) {
            ye8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(ov7.d4);
            lp2 lp2Var2 = new lp2(mutate2, null);
            lp2Var2.x = true;
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            lp2Var2.h = M3;
            lp2Var2.n = M4;
            ye8Var.b.i(lp2Var2);
        }
        if (X1 != null) {
            ye8Var.b.l(oy3.m(bm.D2(by2.p(X1)), ye8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            ye8Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, bca bcaVar) {
        this.N0 = f;
        this.b3 = 1.0f / f2;
        if (this.M0 != bcaVar) {
            this.M0 = bcaVar;
            if (bcaVar != null) {
                ImageReceiver imageReceiver = bcaVar.a;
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
        af8 af8Var = this.p1;
        if (af8Var.a != null) {
            gmb gmbVar = this.k0;
            if (gmbVar.f != null) {
                String b = af8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.I1.startActivityForResult(Intent.createChooser(intent, fi6.M0(2131744406, null)), 500);
                    return;
                }
                ae8 ae8Var = new ae8(this, gmbVar.f.getContext(), b, b, ij7.s1(this.d2).l5() && (!(this.e1 || klc.C(this.c1)) || bf2.t0(this.e1 ? ij7.s1(this.d2).M0(Long.valueOf(-this.c1)) : null)), new yv0(this.c0, (byte) 5));
                this.A2 = ae8Var;
                ae8Var.Z1 = true;
                TL_stories.StoryItem storyItem = af8Var.a;
                storyItem.dialogId = this.c1;
                ae8Var.w2 = storyItem;
                ae8Var.j2 = new vl4((Object) this, (byte) 24);
                ((xlb) this.r1).h(ae8Var);
            }
        }
    }

    public final void O0() {
        he8 he8Var = this.D0;
        s83 s83Var = this.c0;
        new m41(he8Var, s83Var).t(fi6.M0(2131743391, null), s83Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
        String M0 = fi6.M0(R.string.AppName, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(fi6.M0(2131747473, null), null);
        deVar.U = fi6.M0(2131746860, null);
        ((xlb) this.r1).h(deVar);
    }

    public final void Q0(boolean z) {
        if (this.T2 != z) {
            af8 af8Var = this.p1;
            if (af8Var.a != null) {
                this.T2 = z;
                byte b = 0;
                if (z) {
                    this.S2.setVisibility(0);
                }
                this.S2.setStoryItem(af8Var.a);
                gmb gmbVar = ((xlb) this.r1).d;
                gmbVar.p1 = z;
                gmbVar.U();
                if (!z) {
                    if (this.S2.getReactionsWindow() != null) {
                        this.S2.getReactionsWindow().e();
                    }
                    this.S2.animate().alpha(0.0f).setDuration(150L).setListener(new sd8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U2, z ? 1.0f : 0.0f);
                this.S2.setTransitionProgress(this.U2);
                ofFloat.addUpdateListener(new md8(this, (byte) 1));
                ofFloat.addListener(new rd8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(f73.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.h0 == null) {
            sm5 sm5Var = new sm5(getContext(), 1);
            sm5Var.o(1.0f, -56.0f);
            this.h0 = sm5Var;
            sm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
            this.D0.addView(this.h0, x2f.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.h0.u(fi6.M0(z ? 2131744164 : 2131744014, null));
        this.h0.w();
    }

    public final void S0() {
        if (this.h1) {
            return;
        }
        byte b = 1;
        if (this.f1) {
            if (this.j3 != null && this.k3 != null) {
                za6.i1(new zv0(this, (byte) 9), this.j3, this.k3, this.c1, true);
                return;
            }
            gmb gmbVar = this.k0;
            if (gmbVar != null) {
                gmbVar.k1 = true;
                gmbVar.U();
            }
            ij7.s1(this.d2).G0().a(this.c1, new od8(this, b));
            return;
        }
        ud8 ud8Var = this.C1;
        int i = -this.S0;
        this.S0 = i;
        bm.D3(i, ud8Var, null);
        gy0.E.a();
        String r = this.c1 >= 0 ? klc.r(ij7.s1(this.d2).X1(Long.valueOf(this.c1))) : "";
        boolean N3 = ij7.s1(this.d2).N3();
        s83 s83Var = this.c0;
        he8 he8Var = this.D0;
        (N3 ? new m41(he8Var, s83Var).Q(R.raw.star_premium_2, 36, bm.V2(fi6.a0(null, null, 2131743316, r))) : new m41(he8Var, s83Var).K(R.raw.star_premium_2, bm.V2(fi6.a0(null, null, 2131743316, r)), fi6.M0(2131743317, null), new id8(this, (byte) 11))).j();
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
        bf8 currentPeerView;
        r rVar = this.k2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.c1;
        TL_stories.StoryItem storyItem = this.p1.a;
        gmb gmbVar = this.k0;
        gmbVar.getClass();
        if (j != 0 && storyItem != null) {
            gmb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.J2 = true;
        wlb wlbVar = gmbVar.o0;
        if (wlbVar != null && (currentPeerView = wlbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            e41 J = new m41(this.D0, this.c0).J(R.raw.forward, fi6.M0(2131748201, null), fi6.M0(2131743107, null), 5000, false, new id8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        ij7.s1(this.d2).r0(this.c1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.d2;
        if (j > 0) {
            TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            chat = X1;
        } else {
            TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            chat = M0;
        }
        bm.g3(new du0(this, ij7.s1(this.d2), j, !z, str, chat), 200L);
    }

    public final void V() {
        cgb cgbVar = this.f0;
        cgbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new pl(cgbVar, (byte) 1)).setDuration(150L).start();
        int M = bm.M(8.0f);
        cgb cgbVar2 = new cgb(getContext(), this.Y0);
        this.f0 = cgbVar2;
        cgbVar2.setPadding(M, M, M, M);
        this.f0.setAlpha(0.0f);
        this.f0.setScaleX(0.8f);
        this.f0.setScaleY(0.8f);
        this.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.e0.addView(this.f0, x2f.e(40, 40, 3));
        this.R2 = false;
    }

    public final void V0() {
        if (ij7.s1(this.d2).l5()) {
            File f = this.p1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            ae8 ae8Var = this.A2;
            if (ae8Var != null) {
                ae8Var.dismiss();
            }
            bm.g3(new id8(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E3, z ? 1.0f : 0.0f);
        this.D3 = ofFloat;
        ofFloat.addUpdateListener(new md8(this, (byte) 2));
        this.D3.addListener(new rd8(this, z, (byte) 1));
        this.D3.setDuration(420L);
        this.D3.setInterpolator(f73.h);
        this.D3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, qdc.C0()))) goto L413;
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
        xfb xfbVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        dmb dmbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        xfb xfbVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        whb whbVar;
        whb whbVar2;
        gmb gmbVar;
        boolean z7;
        ud8 ud8Var;
        xfb xfbVar3;
        e41 e41Var;
        TL_stories.StoryItem storyItem5;
        xfb xfbVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        ng6 ng6Var;
        TLRPC.MessageMedia messageMedia2;
        sm5 sm5Var;
        sm5 sm5Var2;
        rfb rfbVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        af8 af8Var;
        xe8 xe8Var;
        boolean z8;
        LinearLayout linearLayout;
        ud8 ud8Var2;
        byte b3;
        ud8 ud8Var3;
        c12 c12Var;
        op2 op2Var;
        cq7 cq7Var;
        af8 af8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        xfb xfbVar5;
        xfb xfbVar6;
        sm5 sm5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        af8 af8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        ng6 ng6Var2;
        boolean z12;
        gmb gmbVar2;
        ng6 ng6Var3;
        String str;
        ng6 ng6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        xfb xfbVar7;
        TLRPC.MessageMedia messageMedia3;
        rfb rfbVar2;
        if (this.W0.isEmpty() && this.X0.isEmpty()) {
            return;
        }
        this.w2 = true;
        af8 af8Var4 = this.p1;
        TL_stories.StoryItem storyItem12 = af8Var4.a;
        xfb xfbVar8 = af8Var4.b;
        String s = ogb.s();
        this.A0 = false;
        this.D2 = false;
        int i7 = this.k1;
        boolean z13 = this.u1;
        boolean z14 = this.v1;
        boolean z15 = this.w1;
        gmb gmbVar3 = this.k0;
        if (gmbVar3 == null || (rfbVar2 = gmbVar3.O0) == null || rfbVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.W0.size()) ? null : (TL_stories.StoryItem) this.W0.get(i7);
            int size = i7 - this.W0.size();
            xfbVar = (size < 0 || size >= this.X0.size()) ? null : (xfb) this.X0.get(size);
        } else {
            xfbVar = (i7 < 0 || i7 >= this.X0.size()) ? null : (xfb) this.X0.get(i7);
            int size2 = i7 - this.X0.size();
            storyItem = (size2 < 0 || size2 >= this.W0.size()) ? null : (TL_stories.StoryItem) this.W0.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.p1.c = null;
        if (xfbVar != null) {
            this.v1 = false;
            boolean z16 = xfbVar.J;
            this.w1 = z16;
            this.u1 = !z16;
            hm hmVar = this.F0;
            hmVar.B0 = false;
            hmVar.t1 = (short) 150;
            Bitmap bitmap = xfbVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (xfbVar.s || xfbVar.I) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                xfbVar7 = xfbVar;
                this.F0.Y(null, null, qt5.g(xfbVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                xfbVar7 = xfbVar;
                this.F0.Y(null, null, qt5.g(xfbVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            af8 af8Var5 = this.p1;
            af8Var5.b = xfbVar7;
            af8Var5.j = null;
            af8Var5.i = null;
            af8Var5.a = null;
            af8Var5.d = false;
            af8Var5.e = af8Var5.j();
            TL_stories.StoryItem storyItem14 = af8Var5.a;
            af8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.K0.d(null, oib.a(xfbVar7.c), this.L0);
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
                gmb gmbVar4 = this.k0;
                if (gmbVar4 != null) {
                    gmbVar4.o(true);
                    return;
                }
                return;
            }
            xfb s2 = this.t1.s(this.c1, storyItem13);
            if (s2 != null) {
                this.v1 = true;
                hm hmVar2 = this.F0;
                hmVar2.B0 = false;
                hmVar2.t1 = this.J0 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    xfbVar2 = s2;
                    hmVar2.Z(null, null, qt5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    xfbVar2 = s2;
                    hmVar2.Z(null, null, qt5.g(str2), s, null, 0L, null, null, 0);
                }
                af8 af8Var6 = this.p1;
                af8Var6.b = xfbVar2;
                af8Var6.j = null;
                af8Var6.i = null;
                af8Var6.a = null;
                af8Var6.d = false;
                af8Var6.e = af8Var6.j();
                TL_stories.StoryItem storyItem15 = af8Var6.a;
                af8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.K0.d(null, oib.a(xfbVar2.c), this.L0);
                this.p1.c = storyItem13;
                this.v2 = false;
                this.u2 = false;
                this.t2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && xa7.M4(messageMedia4.getDocument());
                storyItem13.dialogId = this.c1;
                hm hmVar3 = this.F0;
                hmVar3.B0 = z3;
                hmVar3.t1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.D2 = true;
                    ij7.s1(this.d2).O1().o(storyItem13.id, this.c1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? pt5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (pt5.z().F(qt5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.F0.Y(null, null, qt5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.F0.Y(null, null, qt5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? pt5.i(photo.sizes) : null;
                            hm hmVar4 = this.F0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                hmVar4.Z(qt5.g(str4), s, qt5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                hmVar4.Z(qt5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        gmb gmbVar5 = this.k0;
                        Drawable t = ((gmbVar5.O0 != null || gmbVar5.N0) && (dmbVar = gmbVar5.t0) != null && (imageReceiver = dmbVar.c) != null && dmbVar.o == storyItem13.id) ? imageReceiver.t() : null;
                        storyItem13.dialogId = this.c1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize v = uf4.v(1000, messageMedia7.getDocument().thumbs);
                            if (t == null) {
                                t = pt5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.F0.Y(null, null, qt5.b(yfb.B(this.d2, storyItem13)), s.concat("_pframe"), qt5.c(v, storyItem13.media.getDocument()), s, t, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.F0.f();
                            } else {
                                if (t == null) {
                                    t = pt5.i(arrayList);
                                }
                                TLRPC.PhotoSize v2 = uf4.v(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                uf4.v(800, photo2.sizes);
                                hm hmVar5 = this.F0;
                                qt5 i10 = qt5.i(v2, photo2);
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
                    z19 = storyItem16.pinned || !ogb.w(this.d2, storyItem16);
                    this.t2 = z19;
                }
                this.u2 = z19;
                if (z19 && this.e1) {
                    TLRPC.Chat M0 = ij7.s1(this.d2).M0(Long.valueOf(-this.c1));
                    this.u2 = M0 != null && bf2.t0(M0);
                }
                if (this.v2) {
                    boolean z20 = this.e1;
                    int i11 = this.d2;
                    if (z20) {
                        TLRPC.Chat M02 = ij7.s1(i11).M0(Long.valueOf(-this.c1));
                        this.v2 = (M02 == null || bf2.K(M02, false) == null) ? false : true;
                    } else {
                        TLRPC.User X1 = ij7.s1(i11).X1(Long.valueOf(this.c1));
                        this.v2 = (X1 == null || klc.p(X1) == null || !this.p1.a.isPublic) ? false : true;
                    }
                }
                mx7.l0.b(new dx7(mx7.n(this.d2), this.c1, storyItem13.id, (byte) 1));
                storyItem4 = this.p1.a;
                if (storyItem4 != null && !z) {
                    this.k0.P0 = storyItem4.id;
                }
                this.k0.o0.A();
                this.z2 = true;
                if (!this.d1 || this.e1) {
                    c1(false);
                }
                af8 af8Var7 = this.p1;
                TL_stories.StoryItem storyItem17 = af8Var7.a;
                xfb xfbVar9 = af8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (xfbVar9 == null || (whbVar = xfbVar9.c) == null) ? 0 : whbVar.f) == (storyItem12 == null ? storyItem12.id : (xfbVar8 == null || (whbVar2 = xfbVar8.c) == null) ? 0 : whbVar2.f) && (xfbVar8 == null || storyItem17 == null || !TextUtils.equals(xfbVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.v1 == z6 && this.u1 == z2 && this.w1 == z4)) ? false : true;
                gmbVar = this.k0;
                if (gmbVar != null && (ng6Var4 = gmbVar.B0) != null) {
                    i6 = this.q3;
                    groupCall = ng6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((xfbVar8 != null || (str = xfbVar8.e) == null || !str.equals(this.p1.c())) && (storyItem12 == null || (storyItem5 = this.p1.a) == null || storyItem12.id != storyItem5.id)) {
                            ud8Var = this.C1;
                            if (ud8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(ud8Var.getEditField().getText())) {
                                    gmb gmbVar6 = this.k0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.C1.getEditField().getText();
                                    gmbVar6.getClass();
                                    gmb.N(j2, storyItem12, text);
                                }
                                vw3 editField = this.C1.getEditField();
                                gmb gmbVar7 = this.k0;
                                long j3 = this.c1;
                                TL_stories.StoryItem storyItem18 = this.p1.a;
                                gmbVar7.getClass();
                                editField.setText(gmb.y(j3, storyItem18));
                                boolean z23 = this.p1.f;
                                ud8 ud8Var4 = this.C1;
                                if (z23) {
                                    ud8Var4.F1(false, false, false);
                                } else {
                                    ud8Var4.F1(true, true, false);
                                }
                            }
                            if (this.p1.f) {
                                z0();
                            }
                            this.L0.c();
                            this.x0 = 0L;
                            this.z0 = false;
                            xfbVar3 = this.p1.b;
                            if (xfbVar3 != null) {
                                fb9 fb9Var = this.P0.d;
                                if (fb9Var != null) {
                                    fb9Var.e(false, xfbVar3.h);
                                }
                                this.P0.a.invalidate();
                            } else if (!z22) {
                                this.P0.h = 0.0f;
                            }
                            he8 he8Var = this.D0;
                            e41Var = e41.x;
                            if (e41Var != null && e41Var.h == he8Var) {
                                e41Var.b();
                            }
                            this.l0.J();
                            a0();
                            z7 = true;
                        }
                        if (!z7 || (xfbVar8 != null && this.p1.b == null)) {
                            this.P0.setOnSubtitleClick(null);
                            this.q3 = 0;
                            L0(this.c1, false, this.p1.f);
                            xfbVar4 = this.p1.b;
                            if (xfbVar4 != null) {
                                charSequence2 = xfbVar4.J ? fi6.L0(2131750803) : ogb.u(this.P0.c[0], this.v1);
                            } else {
                                boolean u0 = u0();
                                af8 af8Var8 = this.p1;
                                if (u0) {
                                    TL_stories.StoryItem storyItem19 = af8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = fi6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = fi6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        gmb gmbVar8 = this.k0;
                                        if (gmbVar8 != null && (rfbVar = gmbVar8.O0) != null && (storyItem7 = this.p1.a) != null && rfbVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new ip2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.P0.b(charSequence, z22);
                                    }
                                    sm5Var = this.g0;
                                    if (sm5Var != null) {
                                        sm5Var.f(false);
                                    }
                                    sm5Var2 = this.h0;
                                    if (sm5Var2 != null) {
                                        sm5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = af8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.L0(2131748543));
                                        spannableStringBuilder.setSpan(new vf6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        gmb gmbVar9 = this.k0;
                                        if (gmbVar9 == null || (ng6Var = gmbVar9.B0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = ng6Var.s;
                                            i2 = 1;
                                            this.q3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) fi6.I(Math.max(i2, this.q3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = fi6.L0(2131752619);
                                    } else {
                                        b2 = 2;
                                        if (af8Var8.g() != null) {
                                            wgb g = this.p1.g();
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
                                                    TLRPC.User X12 = ij7.s1(i12).X1(g.b);
                                                    pd0Var.e(X12);
                                                    spannableStringBuilder2.append((CharSequence) klc.r(X12));
                                                } else {
                                                    TLRPC.Chat M03 = ij7.s1(i12).M0(Long.valueOf(-g.b.longValue()));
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
                                            this.P0.setOnSubtitleClick(new cy5(this, g, (byte) 21));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            ks3 ks3Var = new ks3();
                                            ks3Var.b = bm.M(1.5f);
                                            ks3Var.c = 5.0f;
                                            spannableString4.setSpan(ks3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) fi6.P(this.p1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.f1 || (storyItem6 = this.p1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = fi6.X(this.p1.a.date);
                                                String str6 = X;
                                                if (this.p1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    ks3 ks3Var2 = new ks3();
                                                    ks3Var2.b = bm.M(1.5f);
                                                    ks3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(ks3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) fi6.L0(2131751169));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                pd0 pd0Var2 = new pd0(15.0f, this.d2, this.P0.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(pd0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = ri3.n(this.p1.a.from_id);
                                                int i13 = this.d2;
                                                if (n > 0) {
                                                    TLRPC.User X13 = ij7.s1(i13).X1(Long.valueOf(n));
                                                    pd0Var2.e(X13);
                                                    spannableStringBuilder3.append((CharSequence) klc.r(X13));
                                                } else {
                                                    TLRPC.Chat M04 = ij7.s1(i13).M0(Long.valueOf(-n));
                                                    pd0Var2.b(M04);
                                                    if (M04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) M04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.P0.setOnSubtitleClick(new wz(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                ks3 ks3Var3 = new ks3();
                                                ks3Var3.b = bm.M(1.5f);
                                                ks3Var3.c = 5.0f;
                                                spannableString6.setSpan(ks3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) fi6.P(this.p1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    sm5Var = this.g0;
                                    if (sm5Var != null) {
                                    }
                                    sm5Var2 = this.h0;
                                    if (sm5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            sm5Var = this.g0;
                            if (sm5Var != null) {
                            }
                            sm5Var2 = this.h0;
                            if (sm5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        af8 af8Var9 = this.p1;
                        storyItem8 = af8Var9.a;
                        if (storyItem12 == storyItem8 && xfbVar8 == af8Var9.b) {
                        }
                        this.p1.l();
                        af8Var = this.p1;
                        if ((!af8Var.g || storyItem12 != af8Var.a) && (xe8Var = this.r1) != null) {
                            gmb gmbVar10 = ((xlb) xe8Var).d;
                            gmbVar10.Z0 = false;
                            gmbVar10.U();
                        }
                        af8 af8Var10 = this.p1;
                        z8 = (af8Var10.f || (gmbVar2 = this.k0) == null || (ng6Var3 = gmbVar2.B0) == null || !af8Var10.i(ng6Var3.j()) || !this.k0.B0.e()) ? false : true;
                        if (z8 != this.h1) {
                            this.h1 = z8;
                            if (z8) {
                                j0();
                            }
                            if (this.H1 != null && (this.g1 || this.h1)) {
                                Y0();
                            }
                            ud8 ud8Var5 = this.C1;
                            if (ud8Var5 != null) {
                                ud8Var5.setEnabled((!this.g1 || this.p1.f) && !this.h1);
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
                            ud8 ud8Var6 = this.C1;
                            if (ud8Var6 != null) {
                                ud8Var6.setVisibility(8);
                            }
                            ce8 ce8Var = this.x1;
                            if (ce8Var != null) {
                                ce8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.p0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat M05 = this.c1 < j ? ij7.s1(this.d2).M0(Long.valueOf(-this.c1)) : null;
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
                                if ((klc.C(this.c1) || u0()) && (ud8Var2 = this.C1) != null) {
                                    ud8Var2.setVisibility(8);
                                } else if (!this.d1 && ((!this.e1 || (this.f1 && (bf2.q(M05) || bf2.s0(M05)))) && (ud8Var3 = this.C1) != null)) {
                                    b3 = 0;
                                    ud8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            ud8 ud8Var7 = this.C1;
                            if (ud8Var7 != null) {
                                ud8Var7.setOnSendButtonLongClick(this.p1.f ? new ld8(this, b3) : null);
                                ud8 ud8Var8 = this.C1;
                                boolean z24 = this.p1.f;
                                p0(true);
                                ud8Var8.T1(z24);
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
                            ud8 ud8Var9 = this.C1;
                            if (ud8Var9 != null) {
                                ud8Var9.setEnabled((!this.g1 || this.p1.f) && !this.h1);
                            }
                            ce8 ce8Var2 = this.x1;
                            if (ce8Var2 != null) {
                                ce8Var2.setVisibility((!this.d1 || this.p1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.B2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (klc.C(this.c1)) {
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
                            ud8 ud8Var10 = this.C1;
                            c12Var.setVisibility((ud8Var10 == null || ud8Var10.getVisibility() != 0 || this.p1.f) ? 8 : 0);
                        }
                        op2Var = this.y1;
                        if (op2Var != null) {
                            op2Var.setVisibility((this.D2 || !this.p1.f) ? 8 : 0);
                            this.y1.a(this.m0.g0, false);
                            this.y1.setCount(this.m0.getUnreadMessagesCount());
                        }
                        cq7Var = this.B1;
                        if (cq7Var != null) {
                            if (!this.D2) {
                                af8 af8Var11 = this.p1;
                                if (af8Var11.f && (ng6Var2 = ng6.N) != null && af8Var11.i(ng6Var2.j())) {
                                    i5 = 0;
                                    cq7Var.setVisibility(i5);
                                    cq7 cq7Var2 = this.B1;
                                    ng6 ng6Var5 = ng6.N;
                                    cq7Var2.b(ng6Var5 == null && ng6Var5.r(), true);
                                    cq7 cq7Var3 = this.B1;
                                    ng6 ng6Var6 = ng6.N;
                                    cq7Var3.a(ng6Var6 != null || ng6Var6.G, true);
                                }
                            }
                            i5 = 8;
                            cq7Var.setVisibility(i5);
                            cq7 cq7Var22 = this.B1;
                            ng6 ng6Var52 = ng6.N;
                            cq7Var22.b(ng6Var52 == null && ng6Var52.r(), true);
                            cq7 cq7Var32 = this.B1;
                            ng6 ng6Var62 = ng6.N;
                            cq7Var32.a(ng6Var62 != null || ng6Var62.G, true);
                        }
                        if (this.A1 != null) {
                            this.z1.setVisibility((this.D2 || !this.p1.f) ? 8 : 0);
                            this.A1.setVisibility((this.D2 || !this.p1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.A1.getLayoutParams();
                            cq7 cq7Var4 = this.B1;
                            int M = bm.M((cq7Var4 == null || cq7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.A1.setLayoutParams(layoutParams);
                            }
                        }
                        af8Var2 = this.p1;
                        if (!af8Var2.f || ((af8Var2.h == null && af8Var2.g() == null && this.p1.e() == null) || this.D2)) {
                            if (this.l1) {
                                gmb gmbVar11 = ((xlb) this.r1).d;
                                gmbVar11.L0 = false;
                                gmbVar11.U();
                                xe8 xe8Var2 = this.r1;
                                this.K2 = false;
                                ((xlb) xe8Var2).e();
                            }
                            this.l0.setVisibility(8);
                        } else {
                            ahb ahbVar = this.l0.b0;
                            af8 af8Var12 = this.p1;
                            CharSequence charSequence3 = af8Var12.h;
                            wgb g2 = af8Var12.g();
                            wgb e = this.p1.e();
                            if (this.k0.Z0) {
                                af8 af8Var13 = this.p1;
                                if (!af8Var13.g && (storyItem11 = af8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    ahbVar.b(charSequence3, g2, e, z11, storyItem12 != this.p1.a);
                                    this.l0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            ahbVar.b(charSequence3, g2, e, z11, storyItem12 != this.p1.a);
                            this.l0.setVisibility(0);
                        }
                        storyItem9 = this.p1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.m0.q(this.c1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.m0.p(false, false);
                                    this.l3 = j;
                                    ud8 ud8Var11 = this.C1;
                                    if (ud8Var11 != null) {
                                        ud8Var11.Q(true);
                                        this.C1.H2();
                                        b0(true);
                                    }
                                }
                                this.m0.setVisibility(0);
                                this.D0.invalidate();
                                if (this.r1 != null && w0()) {
                                    ((xlb) this.r1).a(this.k1, this.c1);
                                }
                                z9 = this.e1;
                                ImageView imageView3 = this.o0;
                                boolean z25 = this.t2;
                                if (z9) {
                                    if (z25 && !this.p1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    ce8 ce8Var3 = this.q0;
                                    if (ce8Var3 != null) {
                                        ce8Var3.setVisibility(8);
                                    }
                                    this.e0.setVisibility((this.d1 || this.p1.f) ? 8 : 0);
                                    this.e0.getLayoutParams().width = bm.M(40.0f);
                                } else {
                                    if (z25 && !this.p1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    ce8 ce8Var4 = this.q0;
                                    if (ce8Var4 != null) {
                                        ce8Var4.setVisibility((!this.u2 || this.p1.f) ? 8 : 0);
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
                                            xa7 xa7Var = (xa7) this.k0.O0.i.get(i4);
                                            if (xa7Var != null && xa7Var.f1() == i14) {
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
                                    db9 db9Var = this.a0;
                                    if (h) {
                                        db9Var.setVisibility(0);
                                        this.b0.setVisibility(8);
                                        b6 b6Var2 = this.W;
                                        this.k0.getClass();
                                        b6Var2.setContentDescription(fi6.L0(!gmb.D1 ? 2131748025 : 2131743407));
                                    } else {
                                        db9Var.setVisibility(8);
                                        this.b0.setVisibility(0);
                                        this.W.setContentDescription(fi6.L0(2131747797));
                                    }
                                    this.W.setAlpha((1.0f - this.E3) * this.F2);
                                }
                                af8 af8Var14 = this.p1;
                                xfbVar5 = af8Var14.b;
                                if (xfbVar5 == null) {
                                    this.d0.a(this.d1, xfbVar5, z21 && this.C3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = af8Var14.a;
                                    sjb sjbVar = this.d0;
                                    boolean z26 = this.d1;
                                    if (storyItem21 != null) {
                                        sjbVar.b(z26, storyItem21, z21 && this.C3);
                                    } else {
                                        sjbVar.b(z26, null, z21 && this.C3);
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
                                        this.f0.setReaction(ud9.d(reaction));
                                    }
                                }
                                xfbVar6 = this.p1.b;
                                if (xfbVar6 == null && xfbVar6.J) {
                                    g0();
                                    this.K1.set(this.p1.b.c.x);
                                    this.K1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.L1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.L1 = null;
                                    }
                                    xhb xhbVar = this.K1;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = xhbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(f73.h);
                                        this.L1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        xhbVar.setAlpha(1.0f);
                                    }
                                } else if (this.K1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.L1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.L1 = null;
                                    }
                                    if (z21 && this.K1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.K1.animate().alpha(0.0f).setDuration(180L).setInterpolator(f73.h).withEndAction(new id8(this, b2));
                                        this.L1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.K1.setAlpha(0.0f);
                                        this.K1.setVisibility(8);
                                    }
                                }
                                ze8 ze8Var = this.Y0;
                                this.k0.getClass();
                                ze8Var.a(gmb.D1, false);
                                if (this.l1 && this.p1.a != null) {
                                    zf4.b("StoryViewer displayed story dialogId=" + this.c1 + " storyId=" + this.p1.a.id + " " + this.p1.d());
                                }
                                if (this.d1) {
                                    uca.d(this.d2, this.c1, this.p1.a);
                                }
                                og0 og0Var = this.P0.b;
                                rfb rfbVar3 = this.k0.O0;
                                og0Var.setPadding(0, 0, (rfbVar3 != null || rfbVar3.g() == this.o1) ? 0 : bm.M(56.0f), 0);
                                ij7.s1(this.d2).l4.l(this.p1.a);
                                if (!z && !this.d1 && this.a3 == null && !doa.S && doa.T) {
                                    id8 id8Var = new id8(this, (byte) 3);
                                    this.a3 = id8Var;
                                    bm.g3(id8Var, 500L);
                                }
                                sm5Var3 = this.h0;
                                if ((sm5Var3 != null || !sm5Var3.W) && this.p1.h()) {
                                    this.k0.getClass();
                                    if (gmb.D1) {
                                        i3 = 0;
                                        if (ij7.e1().getInt("taptostorysoundhint", 0) < 2) {
                                            bm.r(this.r3);
                                            bm.g3(this.r3, 250L);
                                        }
                                        imageView = this.U;
                                        if (imageView != null) {
                                            imageView.setVisibility((!u0() || v0() || ((af8Var3 = this.p1) != null && af8Var3.e)) ? i3 : 8);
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
                            ((xlb) this.r1).a(this.k1, this.c1);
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
                        af8 af8Var142 = this.p1;
                        xfbVar5 = af8Var142.b;
                        if (xfbVar5 == null) {
                        }
                        this.C3 = false;
                        this.d0.setTranslationX(this.W.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        xfbVar6 = this.p1.b;
                        if (xfbVar6 == null) {
                        }
                        if (this.K1 != null) {
                        }
                        ze8 ze8Var2 = this.Y0;
                        this.k0.getClass();
                        ze8Var2.a(gmb.D1, false);
                        if (this.l1) {
                            zf4.b("StoryViewer displayed story dialogId=" + this.c1 + " storyId=" + this.p1.a.id + " " + this.p1.d());
                        }
                        if (this.d1) {
                        }
                        og0 og0Var2 = this.P0.b;
                        rfb rfbVar32 = this.k0.O0;
                        og0Var2.setPadding(0, 0, (rfbVar32 != null || rfbVar32.g() == this.o1) ? 0 : bm.M(56.0f), 0);
                        ij7.s1(this.d2).l4.l(this.p1.a);
                        if (!z) {
                            id8 id8Var2 = new id8(this, (byte) 3);
                            this.a3 = id8Var2;
                            bm.g3(id8Var2, 500L);
                        }
                        sm5Var3 = this.h0;
                        if (sm5Var3 != null) {
                        }
                        this.k0.getClass();
                        if (gmb.D1) {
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
                if (xfbVar8 != null) {
                }
                ud8Var = this.C1;
                if (ud8Var != null) {
                }
                if (this.p1.f) {
                }
                this.L0.c();
                this.x0 = 0L;
                this.z0 = false;
                xfbVar3 = this.p1.b;
                if (xfbVar3 != null) {
                }
                he8 he8Var2 = this.D0;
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
                xfbVar4 = this.p1.b;
                if (xfbVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                sm5Var = this.g0;
                if (sm5Var != null) {
                }
                sm5Var2 = this.h0;
                if (sm5Var2 != null) {
                }
                af8 af8Var92 = this.p1;
                storyItem8 = af8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.p1.l();
                af8Var = this.p1;
                if (!af8Var.g) {
                }
                gmb gmbVar102 = ((xlb) xe8Var).d;
                gmbVar102.Z0 = false;
                gmbVar102.U();
                af8 af8Var102 = this.p1;
                if (af8Var102.f) {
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
                cq7Var = this.B1;
                if (cq7Var != null) {
                }
                if (this.A1 != null) {
                }
                af8Var2 = this.p1;
                if (af8Var2.f) {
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
                af8 af8Var1422 = this.p1;
                xfbVar5 = af8Var1422.b;
                if (xfbVar5 == null) {
                }
                this.C3 = false;
                this.d0.setTranslationX(this.W.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
                if (z7) {
                }
                xfbVar6 = this.p1.b;
                if (xfbVar6 == null) {
                }
                if (this.K1 != null) {
                }
                ze8 ze8Var22 = this.Y0;
                this.k0.getClass();
                ze8Var22.a(gmb.D1, false);
                if (this.l1) {
                }
                if (this.d1) {
                }
                og0 og0Var22 = this.P0.b;
                rfb rfbVar322 = this.k0.O0;
                og0Var22.setPadding(0, 0, (rfbVar322 != null || rfbVar322.g() == this.o1) ? 0 : bm.M(56.0f), 0);
                ij7.s1(this.d2).l4.l(this.p1.a);
                if (!z) {
                }
                sm5Var3 = this.h0;
                if (sm5Var3 != null) {
                }
                this.k0.getClass();
                if (gmb.D1) {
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
        af8 af8Var72 = this.p1;
        TL_stories.StoryItem storyItem172 = af8Var72.a;
        xfb xfbVar92 = af8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (xfbVar92 == null || (whbVar = xfbVar92.c) == null) ? 0 : whbVar.f) == (storyItem12 == null ? storyItem12.id : (xfbVar8 == null || (whbVar2 = xfbVar8.c) == null) ? 0 : whbVar2.f)) {
        }
        if (z21) {
        }
        gmbVar = this.k0;
        if (gmbVar != null) {
            i6 = this.q3;
            groupCall = ng6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (xfbVar8 != null) {
        }
        ud8Var = this.C1;
        if (ud8Var != null) {
        }
        if (this.p1.f) {
        }
        this.L0.c();
        this.x0 = 0L;
        this.z0 = false;
        xfbVar3 = this.p1.b;
        if (xfbVar3 != null) {
        }
        he8 he8Var22 = this.D0;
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
        xfbVar4 = this.p1.b;
        if (xfbVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        sm5Var = this.g0;
        if (sm5Var != null) {
        }
        sm5Var2 = this.h0;
        if (sm5Var2 != null) {
        }
        af8 af8Var922 = this.p1;
        storyItem8 = af8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.p1.l();
        af8Var = this.p1;
        if (!af8Var.g) {
        }
        gmb gmbVar1022 = ((xlb) xe8Var).d;
        gmbVar1022.Z0 = false;
        gmbVar1022.U();
        af8 af8Var1022 = this.p1;
        if (af8Var1022.f) {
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
        cq7Var = this.B1;
        if (cq7Var != null) {
        }
        if (this.A1 != null) {
        }
        af8Var2 = this.p1;
        if (af8Var2.f) {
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
        af8 af8Var14222 = this.p1;
        xfbVar5 = af8Var14222.b;
        if (xfbVar5 == null) {
        }
        this.C3 = false;
        this.d0.setTranslationX(this.W.getVisibility() != 0 ? -bm.M(44.0f) : 0.0f);
        if (z7) {
        }
        xfbVar6 = this.p1.b;
        if (xfbVar6 == null) {
        }
        if (this.K1 != null) {
        }
        ze8 ze8Var222 = this.Y0;
        this.k0.getClass();
        ze8Var222.a(gmb.D1, false);
        if (this.l1) {
        }
        if (this.d1) {
        }
        og0 og0Var222 = this.P0.b;
        rfb rfbVar3222 = this.k0.O0;
        og0Var222.setPadding(0, 0, (rfbVar3222 != null || rfbVar3222.g() == this.o1) ? 0 : bm.M(56.0f), 0);
        ij7.s1(this.d2).l4.l(this.p1.a);
        if (!z) {
        }
        sm5Var3 = this.h0;
        if (sm5Var3 != null) {
        }
        this.k0.getClass();
        if (gmb.D1) {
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
        if (ij7.s1(this.d2).x2()) {
            i5.b(this.d2);
            return;
        }
        int i = doa.a0;
        if (i <= 0 || !this.L2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        doa.a0 = i2;
        doa.P(i2);
        de deVar = new de(0, this.c0, getContext());
        deVar.setTitle(fi6.M0(2131744445, null));
        deVar.n(fi6.M0(2131744446, null));
        String M0 = fi6.M0(2131746387, null);
        oe oeVar = new oe(runnable, (byte) 15);
        deVar.m0 = M0;
        deVar.n0 = oeVar;
        String M02 = fi6.M0(2131752564, null);
        fd8 fd8Var = new fd8((byte) 3);
        deVar.o0 = M02;
        deVar.p0 = fd8Var;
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
        String m = go4.m(max, max, "_");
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
            ((oc9) arrayList.get(i6)).b(false);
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
                    K0((xfb) arrayList14.get(i - arrayList2.size()), imageReceiver, m);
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
                    xfb s = this.t1.s(j, storyItem3);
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
                        int i10 = (messageMedia == null || !xa7.M4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.Y(qt5.g(str4), m.concat("_pframe"), qt5.g(storyItem3.firstFramePath), m, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = m;
                                imageReceiver.Z(qt5.g(str4), str5, null, null, null, 0L, null, null, 0);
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
                                TLRPC.PhotoSize x = uf4.x(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                qt5 b = qt5.b(yfb.B(this.d2, storyItem3));
                                String concat = m.concat("_pframe");
                                qt5 c = qt5.c(x, storyItem3.media.getDocument());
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
                                    TLRPC.PhotoSize x2 = uf4.x(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    uf4.v(800, photo.sizes);
                                    imageReceiver2.Y(null, null, qt5.i(x2, photo), m, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !xa7.M4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = yfb.B(this.d2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = uf4.H(this.d2).G(storyItem);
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
                            sb2.append(URLEncoder.encode(uf4.C(B), "UTF-8"));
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
                            arrayList7.add(Uri.parse("tg://" + uf4.s(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (mt3.d()) {
                                            uf4.H(this.d2).Z(B, storyItem, 1, 1);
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
                                oc9 oc9Var = new oc9(this);
                                oc9Var.e(ud9.d(tL_mediaAreaSuggestedReaction.reaction));
                                oc9Var.b(this.B0);
                                arrayList10 = arrayList5;
                                arrayList10.add(oc9Var);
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
        xlb xlbVar = (xlb) this.r1;
        gmb gmbVar = xlbVar.d;
        if (doa.j() && doa.b()) {
            boolean z2 = gmbVar.H0;
            ArrayList arrayList17 = gmbVar.M0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((fmb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                fmb fmbVar = new fmb(gmbVar, gmbVar.D0, gmbVar.C0);
                fmbVar.setOnSeekUpdate(new efb(xlbVar, fmbVar, (byte) 28));
                fmbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                fmbVar.document = document;
                if (document != null) {
                    fh4.J.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = fh4.I;
                }
                fmbVar.preparePlayer(uri, gmb.D1, gmb.B1);
                arrayList17.add(fmbVar);
                if (arrayList17.size() > 2) {
                    ((fmb) arrayList17.remove(i13)).release(null);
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
        ye8 ye8Var = this.P0;
        ad0 ad0Var = this.O0;
        if (j >= 0) {
            this.d1 = j == wkc.h(this.d2).e();
            TLRPC.User X1 = ij7.s1(this.d2).X1(Long.valueOf(this.c1));
            TL_account.RequirementToContact P2 = ij7.s1(this.d2).P2(this.c1);
            this.g1 = !wkc.h(this.d2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            this.i1 = ri3.j(P2);
            ad0Var.q(X1);
            ye8Var.a.getImageReceiver().U(X1, ad0Var, null);
            L0(this.c1, true, false);
        } else {
            this.d1 = false;
            this.e1 = true;
            if (this.t1.g(j)) {
                this.c3 = true;
            } else {
                boolean z = o21.a;
            }
            TLRPC.Chat M0 = ij7.s1(this.d2).M0(Long.valueOf(-this.c1));
            boolean V = bf2.V(M0);
            this.f1 = !V;
            if (!V && ij7.s1(this.d2).N0(-this.c1) == null) {
                wl7.a0(this.d2).G0(-this.c1, true, new CountDownLatch(1), false, false, 0);
            }
            this.g1 = this.f1 && !bf2.q(M0);
            this.i1 = ij7.s1(this.d2).M1(this.c1);
            ad0Var.p(M0);
            ye8Var.a.getImageReceiver().U(M0, ad0Var, null);
            L0(this.c1, true, false);
        }
        if (this.l1 && (this.d1 || this.e1)) {
            yfb yfbVar = this.t1;
            long j2 = this.c1;
            ro6 ro6Var = yfbVar.m;
            htc htcVar = (htc) ro6Var.f(j2);
            if (htcVar == null) {
                htcVar = new htc(yfbVar.a, j2, yfbVar);
                ro6Var.k(j2, htcVar);
            }
            htcVar.b(true);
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
        he8 he8Var = this.D0;
        gmb gmbVar = this.k0;
        int i2 = 8;
        af8 af8Var = this.p1;
        if (z2) {
            l0();
            if (this.C1 == null && (this.f1 || af8Var.f)) {
                f0();
            }
            if (this.C1 != null) {
                TLRPC.Chat M02 = ij7.s1(this.d2).M0(Long.valueOf(-this.c1));
                ud8 ud8Var = this.C1;
                if (af8Var.f || (!u0() && this.f1 && (bf2.q(M02) || bf2.s0(M02)))) {
                    i2 = 0;
                }
                ud8Var.setVisibility(i2);
                ud8 ud8Var2 = this.C1;
                boolean z3 = af8Var.f;
                p0(true);
                ud8Var2.T1(z3);
                this.C1.a2(af8Var.f && !p0(true) && (this.W1 || this.C1.X0), true);
                vw3 editField = this.C1.getEditField();
                long j3 = this.c1;
                TL_stories.StoryItem storyItem = af8Var.a;
                gmbVar.getClass();
                editField.setText(gmb.y(j3, storyItem));
                this.C1.L1(this.d2, this.c1);
                this.C1.A2(M02, null);
            }
            io ioVar = this.r0;
            s83 s83Var = this.c0;
            if (ioVar == null) {
                io ioVar2 = new io(false, false, false);
                this.r0 = ioVar2;
                ce8 ce8Var = this.e0;
                ioVar2.setCallback(ce8Var);
                this.r0.u(s83Var.i(vxb.A6));
                this.r0.w(bm.M(14.0f));
                this.t0 = new gn(ce8Var);
            }
            ce8 ce8Var2 = this.q0;
            if (ce8Var2 != null && this.s0 == null) {
                io ioVar3 = new io(false, false, false);
                this.s0 = ioVar3;
                ioVar3.setCallback(ce8Var2);
                this.s0.u(s83Var.i(vxb.A6));
                this.s0.w(bm.M(14.0f));
                this.u0 = new gn(ce8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.b1 = getStoriesCount();
            he8Var.invalidate();
            invalidate();
        } else if (this.d1) {
            l0();
            boolean z4 = af8Var.f;
            ce8 ce8Var3 = this.x1;
            if (z4) {
                ce8Var3.setVisibility(8);
                if (this.C1 == null) {
                    f0();
                }
                this.C1.setVisibility(0);
            } else {
                ce8Var3.setVisibility(0);
                ud8 ud8Var3 = this.C1;
                if (ud8Var3 != null) {
                    ud8Var3.setVisibility(8);
                }
            }
            ud8 ud8Var4 = this.C1;
            if (ud8Var4 != null) {
                boolean z5 = af8Var.f;
                p0(true);
                ud8Var4.T1(z5);
                this.C1.a2(af8Var.f && !p0(true) && (this.W1 || this.C1.X0), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.a1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(gmbVar.P0));
                    if (indexOf < 0 && !this.a1.isEmpty()) {
                        if (gmbVar.P0 > ((Integer) this.a1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (gmbVar.P0 < ((Integer) o40.h(1, this.a1)).intValue()) {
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
            he8Var.invalidate();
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
                this.H1.setVisibility(((!this.g1 || af8Var.f) && !this.h1) ? 8 : 0);
            }
            xhb xhbVar = this.K1;
            if (xhbVar != null) {
                xhbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            ud8 ud8Var5 = this.C1;
            if (ud8Var5 != null) {
                ud8Var5.setVisibility((u0() || klc.C(this.c1)) ? 8 : 0);
                ud8 ud8Var6 = this.C1;
                boolean z6 = af8Var.f;
                p0(true);
                ud8Var6.T1(z6);
                this.C1.a2(af8Var.f && !p0(true) && (this.W1 || this.C1.X0), true);
                vw3 editField2 = this.C1.getEditField();
                long j4 = this.c1;
                TL_stories.StoryItem storyItem2 = af8Var.a;
                gmbVar.getClass();
                editField2.setText(gmb.y(j4, storyItem2));
                this.C1.L1(this.d2, this.c1);
                TLRPC.UserFull Y1 = ij7.s1(this.d2).Y1(this.c1);
                if (Y1 != null) {
                    this.C1.A2(null, Y1);
                } else {
                    ij7.s1(this.d2).f3(ij7.s1(this.d2).X1(Long.valueOf(this.c1)), this.a2, false, null);
                }
            }
            this.b1 = getStoriesCount();
            ce8 ce8Var4 = this.x1;
            if (ce8Var4 != null) {
                ce8Var4.setVisibility(8);
            }
            he8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.h1;
        TextView textView = this.I1;
        if (z) {
            if (textView != null) {
                textView.setText(fi6.M0(2131748541, null));
            }
            TextView textView2 = this.J1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(fi6.M0(this.f1 ? 2131744222 : 2131744050, null));
        }
        TextView textView3 = this.J1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.J1.setText(fi6.M0(2131744049, null));
        }
    }

    public final void Z() {
        le8 le8Var = this.l0;
        if (le8Var.W.w()) {
            le8Var.W.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.a1;
        gmb gmbVar = this.k0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.X0;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((xfb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == gmbVar.P0) {
                        this.k1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.a1.indexOf(Integer.valueOf(gmbVar.P0));
            if (indexOf < 0 && !this.a1.isEmpty()) {
                if (gmbVar.P0 > ((Integer) this.a1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (gmbVar.P0 < ((Integer) o40.h(1, this.a1)).intValue()) {
                    indexOf = this.a1.size() - 1;
                }
            }
            this.k1 = i + indexOf;
        } else {
            int i3 = gmbVar.e1.get(this.c1, -1);
            this.k1 = i3;
            if (i3 == -1 && !gmbVar.N0 && (peerStories = this.V0) != null && peerStories.max_read_id > 0) {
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
            ((xlb) this.r1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.e3;
        if (c8Var == null || this.d3 == null || c8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(gmb.B1 - 0.2f) < 0.05f) {
                this.e3.setSubtext(fi6.M0(2131743129, null));
            } else if (Math.abs(gmb.B1 - 0.5f) < 0.05f) {
                this.e3.setSubtext(fi6.M0(2131743131, null));
            } else if (Math.abs(gmb.B1 - 1.0f) < 0.05f) {
                this.e3.setSubtext(fi6.M0(2131743132, null));
            } else if (Math.abs(gmb.B1 - 1.5f) < 0.05f) {
                this.e3.setSubtext(fi6.M0(2131743133, null));
            } else {
                float abs = Math.abs(gmb.B1 - 2.0f);
                c8 c8Var2 = this.e3;
                if (abs < 0.05f) {
                    c8Var2.setSubtext(fi6.M0(2131743130, null));
                } else {
                    c8Var2.setSubtext(fi6.a0(null, null, 2131743134, lya.a(gmb.B1).concat("x")));
                }
            }
        }
        this.d3.x0(z, gmb.B1);
    }

    public final void b0(boolean z) {
        if (this.C1 != null && this.G2 && this.B0) {
            id8 id8Var = this.p3;
            bm.r(id8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.t1.B;
            this.C1.Q(true);
            boolean z2 = this.g1;
            af8 af8Var = this.p1;
            if ((z2 && !af8Var.f) || this.h1) {
                this.L2 = false;
                this.C1.setEnabled(false);
                this.C1.V1(" ", z);
                return;
            }
            if (this.i1 > 0) {
                this.L2 = false;
                this.C1.setEnabled(true);
                this.C1.V1(g9b.U0(fi6.a0(null, null, 2131743484, fi6.E(this.i1, ','))), z);
                return;
            }
            if (!af8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.d2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.L2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.d2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.C1.getEditField().getPaint().measureText(fi6.a0(null, null, 2131744448, String.format(locale, "%02d:%02d", 99, 99)));
                    this.C1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.C1.getEditField().getMeasuredWidth();
                    ud8 ud8Var = this.C1;
                    if (f >= measuredWidth) {
                        String a0 = fi6.a0(null, null, 2131744448, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        ud8Var.e = a0;
                        ud8Var.f = format;
                        ud8Var.w2(z);
                    } else {
                        ud8Var.V1(fi6.a0(null, null, 2131744449, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    bm.g3(id8Var, 1000L);
                    return;
                }
            }
            this.L2 = false;
            this.C1.setEnabled(true);
            boolean z3 = af8Var.f;
            ud8 ud8Var2 = this.C1;
            if (!z3) {
                ud8Var2.V1(fi6.M0(this.f1 ? 2131745890 : 2131745895, null), z);
                return;
            }
            long starsPrice = ud8Var2.getStarsPrice();
            ud8 ud8Var3 = this.C1;
            if (starsPrice <= 0) {
                ud8Var3.V1(fi6.M0(2131751964, null), z);
                return;
            }
            ud8Var3.V1(g9b.a1(false, fi6.a0(null, null, 2131751963, fi6.E((int) starsPrice, ',')), this.C1.g7), z);
            ip2 ip2Var = this.C1.g7[0];
            if (ip2Var != null) {
                ip2Var.H = 0.9f;
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        rfb rfbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.W0;
        arrayList.clear();
        gmb gmbVar = this.k0;
        if (!gmbVar.N0) {
            ArrayList arrayList2 = this.a1;
            int i = 0;
            ArrayList arrayList3 = this.X0;
            if (arrayList2 != null && (rfbVar = gmbVar.O0) != null) {
                if (rfbVar instanceof lfb) {
                    arrayList3.clear();
                    ArrayList E = ij7.s1(this.d2).O1().E(this.c1);
                    String str = ((lfb) gmbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            xfb xfbVar = (xfb) E.get(i2);
                            whb whbVar = xfbVar.c;
                            if (whbVar != null && !whbVar.g && TextUtils.equals(whbVar.K0, str)) {
                                arrayList3.add(xfbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.a1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    xa7 f = gmbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (gmbVar.O0 != null) {
                while (i < gmbVar.O0.i.size()) {
                    arrayList.add(((xa7) gmbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = gmbVar.Q0;
                if (peerStories == null || ri3.n(peerStories.peer) != this.c1) {
                    x = this.t1.x(this.c1);
                    this.V0 = x;
                    if (x == null) {
                        x = this.t1.y(this.c1);
                        this.V0 = x;
                    }
                } else {
                    x = gmbVar.Q0;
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
        } else if (!gmbVar.S0) {
            arrayList.add(gmbVar.T0);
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
            gd9 gd9Var = this.S2;
            if (i > 0) {
                bm.w1(gd9Var.getReactionsWindow().c);
                return true;
            }
            gd9Var.getReactionsWindow().d();
            return true;
        }
        fe8 fe8Var = this.K0;
        if (fe8Var != null) {
            sm5 sm5Var = fe8Var.c;
            if (sm5Var != null) {
                sm5Var.f(true);
                fe8Var.c = null;
            }
            fe8Var.b = null;
            fe8Var.invalidate();
            fe8Var.b(false);
        }
        le8 le8Var = this.l0;
        if (le8Var.W.w()) {
            le8Var.W.e(false);
            return true;
        }
        sm5 sm5Var2 = this.g0;
        if (sm5Var2 != null) {
            sm5Var2.f(true);
        }
        sm5 sm5Var3 = this.h0;
        if (sm5Var3 != null) {
            sm5Var3.f(true);
        }
        tm5 tm5Var = this.x2;
        if (tm5Var != null) {
            tm5Var.a();
        }
        we8 we8Var = this.U0;
        if (we8Var != null && we8Var.a) {
            we8Var.a();
            return true;
        }
        ud8 ud8Var = this.C1;
        if (ud8Var != null && ud8Var.V0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
            boolean z = this.C1.d1;
            de deVar = alertDialog$Builder.a;
            if (z) {
                deVar.S = fi6.M0(2131751354, null);
                deVar.U = fi6.M0(2131751355, null);
            } else {
                deVar.S = fi6.M0(2131751351, null);
                deVar.U = fi6.M0(2131751352, null);
            }
            alertDialog$Builder.j(fi6.M0(2131751353, null), new gd8(this, b));
            alertDialog$Builder.g(fi6.M0(2131751730, null), null);
            ((xlb) this.r1).h(deVar);
            return true;
        }
        gd9 gd9Var2 = this.G1;
        if (gd9Var2 != null && gd9Var2.getReactionsWindow() != null && !this.G1.getReactionsWindow().r) {
            this.G1.getReactionsWindow().d();
            return true;
        }
        ud8 ud8Var2 = this.C1;
        if (ud8Var2 != null && ud8Var2.T0()) {
            int i2 = this.Z1;
            ud8 ud8Var3 = this.C1;
            if (i2 > 0) {
                bm.w1(ud8Var3.getEmojiView());
                return true;
            }
            ud8Var3.N0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < bm.M(20.0f)) {
            if (le8Var.getVisibility() != 0 || le8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            le8Var.D();
            this.H2 = false;
            this.D0.invalidate();
            return true;
        }
        ud8 ud8Var4 = this.C1;
        if (ud8Var4 != null) {
            long j = this.c1;
            TL_stories.StoryItem storyItem = this.p1.a;
            Editable editText = ud8Var4.getEditText();
            this.k0.getClass();
            gmb.N(j, storyItem, editText);
        }
        bm.w1(this.C1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        t02 t02Var;
        boolean z2;
        int i2;
        af8 af8Var = this.p1;
        TL_stories.StoryItem storyItem = af8Var.a;
        if (storyItem == null) {
            storyItem = af8Var.c;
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
            gmb gmbVar = this.k0;
            ce8 ce8Var = this.e0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.b2.setText(gmbVar.O0 == null ? fi6.M0(2131747769, null) : fi6.M0(2131747768, null));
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
                        TLObject b2 = ij7.s1(this.d2).b2(storyItem.views.recent_viewers.get(i4).longValue());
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.H(',', "Views", storyItem.views.views_count));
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
                ce8Var.getLayoutParams().width = bm.M(40.0f);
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
            TLRPC.Chat M0 = ij7.s1(this.d2).M0(Long.valueOf(-this.c1));
            if (!(this.f1 && (bf2.q(M0) || bf2.s0(M0))) && storyItem.views.views_count > 0) {
                this.b2.setText(gmbVar.O0 == null ? fi6.M0(2131747769, null) : fi6.M0(2131747768, null));
                this.b2.setTranslationX(bm.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new ip2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) bm.p0(storyItem.views.views_count, 0));
                this.b2.setText(spannableStringBuilder2);
            } else {
                this.b2.setText("");
            }
            ce8Var.getLayoutParams().width = (int) (bm.M(40.0f) + (this.v0 ? this.r0.d + bm.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.x1.getLayoutParams()).rightMargin = bm.M(40.0f) + ce8Var.getLayoutParams().width;
            ce8 ce8Var2 = this.q0;
            if (ce8Var2 != null) {
                ce8Var2.getLayoutParams().width = (int) (bm.M(40.0f) + (this.w0 ? this.s0.d + bm.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.x1.getLayoutParams()).rightMargin += ce8Var2.getLayoutParams().width;
                ce8Var2.requestLayout();
            }
            this.x1.requestLayout();
            ce8Var.requestLayout();
            this.c2.setVisibility(8);
            this.g2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = af8Var.a;
            fe8 fe8Var = this.K0;
            if (storyItem2 == null) {
                fe8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < fe8Var.getChildCount(); i8++) {
                if (fe8Var.getChildAt(i8) instanceof vjb) {
                    ((vjb) fe8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.j2 == null) {
            o51 o51Var = new o51(this, getContext(), this.c0);
            this.j2 = o51Var;
            o51Var.d3 = new yd8(this);
            o51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.E0();
            o51 o51Var2 = this.j2;
            o51Var2.X0 = true;
            o51Var2.v0();
            o51 o51Var3 = this.j2;
            o51Var3.Y0 = new zd8(this);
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
        throw new UnsupportedOperationException("Method not decompiled: bf8.d1():void");
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ng6 ng6Var;
        int i3 = ov7.A5;
        gmb gmbVar = this.k0;
        boolean z = false;
        if (i == i3 || (i == ov7.C5 && gmbVar.O0 == objArr[0])) {
            xe8 xe8Var = this.r1;
            if (xe8Var == null || !((xlb) xe8Var).d.H0) {
                if (this.l1) {
                    b1();
                    if (this.b1 == 0) {
                        if (this.f2) {
                            return;
                        }
                        this.f2 = true;
                        ((xlb) this.r1).j();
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
                TL_stories.PeerStories peerStories = gmbVar.Q0;
                if (peerStories != null) {
                    this.t1.U(peerStories, true);
                } else {
                    long j = this.c1;
                    if (j != 0) {
                        yfb yfbVar = this.t1;
                        TL_stories.PeerStories x = yfbVar.x(j);
                        if (x == null) {
                            x = yfbVar.y(j);
                            z = true;
                        }
                        yfbVar.U(x, z);
                    }
                }
                c8 c8Var = this.T0;
                if (c8Var != null) {
                    c8Var.animate().alpha((this.t1.L(this.c1) && this.p1.e && !doa.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ov7.p3) {
            W0(false);
            return;
        }
        if (i == ov7.n4) {
            this.l0.b0.invalidate();
            return;
        }
        if (i == ov7.I5) {
            b0(true);
            return;
        }
        if (i == ov7.e3) {
            uy n = ij7.s1(this.d2).O1().n();
            if (n == null || !n.a(this.d2, 1) || this.r1 == null) {
                return;
            }
            zv0 zv0Var = new zv0(this, (byte) 9);
            Context X = bm.X(getContext());
            if (X == null) {
                X = LaunchActivity.I1;
            }
            ((xlb) this.r1).h(new za6(n.b(), this.d2, null, X, zv0Var));
            return;
        }
        if (i == ov7.l3) {
            TL_account.RequirementToContact P2 = ij7.s1(this.d2).P2(this.c1);
            boolean z2 = this.c1 >= 0 && !wkc.h(this.d2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            if (this.g1 == z2 && this.i1 == ri3.j(P2)) {
                return;
            }
            this.g1 = z2;
            this.i1 = ri3.j(P2);
            W0(false);
            b0(true);
            return;
        }
        if (i == ov7.V) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.c1 == (-((TLRPC.ChatFull) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != ov7.H2) {
            if (i == ov7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (gmbVar == null || (ng6Var = gmbVar.B0) == null || ng6Var.j() != longValue) {
            return;
        }
        W0(false);
        ud8 ud8Var = this.C1;
        if (ud8Var != null) {
            ud8Var.Q(true);
            this.C1.F2(true);
            b0(true);
        }
        pd8 pd8Var = this.m0;
        if (pd8Var != null) {
            ng6 ng6Var2 = pd8Var.Q;
            if (pd8Var.I != (ng6Var2 != null ? ng6Var2.m() : 0L)) {
                pd8Var.e.O(true);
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
        ce8 ce8Var = this.e0;
        if (z) {
            float measuredWidth = (ce8Var.getMeasuredWidth() / 2.0f) + ce8Var.getX() + linearLayout.getX();
            float measuredHeight = (ce8Var.getMeasuredHeight() / 2.0f) + ce8Var.getY() + linearLayout.getY();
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
            float measuredWidth2 = (ce8Var.getMeasuredWidth() / 2.0f) + ce8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (ce8Var.getMeasuredHeight() / 2.0f) + ce8Var.getY() + linearLayout.getY();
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
        ud8 ud8Var = this.C1;
        if (ud8Var != null) {
            zx1 zx1Var2 = ud8Var.n2;
            zx1 zx1Var3 = ud8Var.o2;
            if (ud8Var.getAlpha() == 0.0f || (zx1Var = ud8Var.f1) == null || zx1Var.getParent() == null || ud8Var.f1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(ud8Var.f1.getX() + zx1Var2.getX() + zx1Var3.getX() + ud8Var.getX(), ud8Var.f1.getY() + zx1Var2.getY() + zx1Var3.getY() + ud8Var.getY());
            if (ud8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ud8Var.getMeasuredWidth(), ud8Var.getMeasuredHeight(), (int) (ud8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            ud8Var.f1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        k55 k55Var;
        float M;
        if (view == this.E2) {
            canvas.save();
            canvas.clipRect(0.0f, this.E2.getY(), getMeasuredWidth(), this.E2.getY() + this.E2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        ud8 ud8Var = this.C1;
        Paint paint = this.O1;
        ce8 ce8Var = this.e0;
        ze8 ze8Var = this.Y0;
        if (view == ud8Var) {
            float f = this.R1;
            af8 af8Var = this.p1;
            if (f > 0.0f && !af8Var.f) {
                ze8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ze8Var.l);
            }
            RectF rectF = ze8Var.h;
            RectF rectF2 = ze8Var.i;
            RectF rectF3 = ze8Var.j;
            rectF.set(this.C1.getX(), this.C1.getY() + this.C1.getAnimatedTop() + bm.M(1.33f), this.C1.getX() + this.C1.getMeasuredWidth(), this.C1.getY() + this.C1.getMeasuredHeight());
            float M2 = bm.M(40.0f);
            if (af8Var.f) {
                M = bm.M(46.0f);
                M2 = bm.M(46.0f);
                cq7 cq7Var = this.B1;
                if (cq7Var != null && cq7Var.getVisibility() == 0) {
                    M2 += bm.M(46.0f);
                }
            } else {
                if (this.t2) {
                    M2 += bm.M(46.0f);
                }
                if (this.u2 && this.e1) {
                    M2 += bm.M(46.0f);
                }
                if (ce8Var != null && ce8Var.getVisibility() == 0) {
                    M2 = (M2 - bm.M(40.0f)) + ce8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(bm.M(10.0f) + M, ((this.C1.getY() + this.C1.getMeasuredHeight()) - bm.M(5.0f)) - bm.M(38.0f), (getMeasuredWidth() - bm.M(10.0f)) - M2, (this.C1.getY() + this.C1.getMeasuredHeight()) - bm.M(5.0f));
            this.C1.setTranslationX((1.0f - this.R1) * M);
            this.C1.getEditField().setTranslationY(go4.z(1.0f, this.R1, -bm.M(2.0f), this.C1.getMeasuredHeight() > bm.M(50.0f) ? ((1.0f - this.R1) * (this.C1.getMeasuredHeight() - bm.M(50.0f))) + 0.0f : 0.0f));
            float M3 = bm.M(50.0f) / 2.0f;
            bm.Y1(this.R1, rectF2, ze8Var.h, rectF3);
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
            if (ud8Var != null && ud8Var.U0(view)) {
                float M4 = bm.M(30.0f);
                RectF rectF4 = ze8Var.k;
                RectF rectF5 = ze8Var.k;
                rectF4.set(0.0f, view.getY() + bm.M(1.0f), getWidth(), bm.M(20.0f) + getHeight());
                this.B3.rewind();
                this.B3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.B3);
                rm0 rm0Var2 = this.N1;
                if (rm0Var2 != null) {
                    rm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    rm0Var2.t(M4, M4, M4, M4);
                    rm0Var2.setAlpha(ov7.d4);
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
                    view.setTranslationY((this.p0.getY() + (ce8Var.getY() + (-(r2.getMeasuredHeight() - this.S2.getPaddingBottom())))) - bm.M(18.0f));
                } else {
                    he8 he8Var = this.D0;
                    if (view == he8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (k55Var = this.h3) != null && !k55Var.r) {
                        RecordingCanvas h = k55Var.h(getMeasuredWidth(), getMeasuredHeight());
                        h.drawColor(hp2.f(0.2f, -16777216, -1));
                        h.translate(he8Var.getX(), he8Var.getY());
                        view.draw(h);
                        k55Var.i();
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
        op2Var.setOnClickListener(new jd8(this, (byte) 5));
        addView(this.y1, x2f.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        s83 s83Var = this.c0;
        ud8 ud8Var = new ud8(this, bm.X(getContext()), this, new yv0(s83Var, (byte) 4));
        this.C1 = ud8Var;
        vw3 editField = ud8Var.getEditField();
        editField.getClass();
        nw3 nw3Var = new nw3(editField, (byte) 0);
        editField.u0 = nw3Var;
        nw3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        nw3 nw3Var2 = new nw3(editField, (byte) 1);
        editField.v0 = nw3Var2;
        nw3Var2.b = 5;
        nw3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.C1.getEditField().setScaleX(0.0f);
        this.C1.setOverrideKeyboardAnimation(true);
        this.C1.setClipChildren(false);
        this.C1.setDelegate(new vd8(this));
        setDelegate(this.C1);
        ud8 ud8Var2 = this.C1;
        ud8Var2.i6 = false;
        ud8Var2.j6 = true;
        if (this.p1.f) {
            ud8Var2.F1(false, false, false);
        } else {
            ud8Var2.F1(true, true, false);
        }
        this.C1.updateColors();
        ud8 ud8Var3 = this.C1;
        ud8Var3.k6 = true;
        addView(ud8Var3, x2f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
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
        c12Var.setOnClickListener(new gd8(this, (byte) 2));
        addView(this.D1, x2f.e(57, ov7.W4, 85));
        this.D1.setVisibility(8);
        this.C1.setSideButtonsForAttach(this.D1);
        this.j0 = getChildCount();
    }

    public final void g0() {
        if (this.K1 != null) {
            return;
        }
        xhb xhbVar = new xhb(getContext(), this.c0);
        this.K1 = xhbVar;
        xhbVar.setOnClickListener(new jd8(this, (byte) 7));
        this.K1.setAlpha(0.0f);
        this.K1.setVisibility(8);
        addView(this.K1, x2f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        he8 he8Var = this.D0;
        Bitmap createBitmap = Bitmap.createBitmap(he8Var.getWidth(), he8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.k1;
    }

    public yfb getStoriesController() {
        return ij7.s1(this.d2).O1();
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
        cq7 cq7Var = new cq7(getContext(), this.i3);
        this.B1 = cq7Var;
        cq7Var.setOnClickListener(new jd8(this, (byte) 9));
        cq7 cq7Var2 = this.B1;
        ng6 ng6Var = ng6.N;
        boolean z = true;
        cq7Var2.b(ng6Var != null && ng6Var.r(), false);
        cq7 cq7Var3 = this.B1;
        ng6 ng6Var2 = ng6.N;
        if (ng6Var2 != null && !ng6Var2.G) {
            z = false;
        }
        cq7Var3.a(z, false);
        addView(this.B1, x2f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.A1 != null || getContext() == null) {
            return;
        }
        this.z1 = new j38(getContext(), this.d2);
        k38 k38Var = new k38(getContext(), this.z1, this.i3);
        this.A1 = k38Var;
        k38Var.setOnClickListener(new jd8(this, (byte) 10));
        this.A1.setOnLongClickListener(new ld8(this, (byte) 1));
        addView(this.A1, x2f.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.z1, x2f.d(ov7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        this.I1.setText(fi6.M0(this.f1 ? 2131744222 : 2131744050, null));
        TextView textView2 = new TextView(getContext());
        this.J1 = textView2;
        textView2.setTextColor(-1);
        this.J1.setTextSize(1, 12.0f);
        TextView textView3 = this.J1;
        int M = bm.M(40.0f);
        textView3.setBackground(vxb.g0(M, M, M, M, 452984831, 855638015, 855638015));
        this.J1.setGravity(17);
        h9f.a(this.J1);
        this.J1.setText(fi6.M0(2131744049, null));
        this.J1.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        this.H1.addView(imageView, x2f.t(22, 22, 16, 12, 1, 4, 0));
        this.H1.addView(this.I1, x2f.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.H1.addView(this.J1, x2f.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.C1.addView(this.H1, x2f.d(-1, -1.0f, ov7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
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
        this.C2.setText(fi6.M0(2131744048, null));
        addView(this.C2, x2f.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.x1 != null) {
            return;
        }
        ce8 ce8Var = new ce8(this, getContext(), (byte) 0);
        this.x1 = ce8Var;
        ce8Var.setClickable(true);
        addView(this.x1, x2f.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        n91 n91Var = new n91(this, getContext());
        this.g2 = n91Var;
        n91Var.setOnClickListener(new jd8(this, (byte) 8));
        this.x1.addView(this.g2, x2f.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        t02 t02Var = new t02((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.c2 = t02Var;
        t02Var.setAvatarsTextSize(bm.M(18.0f));
        this.x1.addView(this.c2, x2f.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b2 = textView;
        textView.setTextSize(1, 14.0f);
        this.b2.setTextColor(-1);
        this.x1.addView(this.b2, x2f.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.Y0.s);
        n91 n91Var2 = this.g2;
        int M = bm.M(15.0f);
        int o = hp2.o(-1, ov7.E1);
        n91Var2.setBackground(vxb.g0(M, M, M, M, 0, o, o));
        imageView.setBackground(vxb.K(hp2.o(-1, ov7.E1), -bm.M(2.0f), -bm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.p1.f) {
            return;
        }
        boolean p = wkc.h(this.d2).p();
        s83 s83Var = this.c0;
        if (p) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, fi6.M0(2131744447, null), false, s83Var).setOnClickListener(new jd8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(hp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        qd8 qd8Var = new qd8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, fi6.M0(2131744447, null), false, s83Var);
        c.setOnClickListener(new jd8(this, (byte) 13));
        c.setIcon(qd8Var);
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
        textView.setText(fi6.M0(2131744010, null));
        int i = vxb.A6;
        s83 s83Var = this.c0;
        xyb.X(textView, i, s83Var);
        TextView textView2 = new TextView(getContext());
        h9f.a(textView2);
        textView2.setText(fi6.M0(2131754215, null));
        int i2 = vxb.Bi;
        xyb.X(textView2, i2, s83Var);
        textView2.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 15.0f);
        int M = bm.M(8.0f);
        int i3 = vxb.xi;
        int u0 = vxb.u0(i3, s83Var);
        int o = hp2.o(vxb.u0(i2, s83Var), 30);
        tv9 g0 = vxb.g0(M, M, M, M, u0, o, o);
        tyb M2 = xyb.M(i3);
        tyb g = xyb.g(i2, 30);
        textView2.setBackground(g0);
        xyb.j(textView2, g0, M2, g, s83Var);
        textView2.setOnClickListener(new jd8(this, (byte) 6));
        linearLayout.addView(textView, x2f.o(-1, -2));
        linearLayout.addView(textView2, x2f.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, x2f.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.D0.addView(frameLayout);
        this.B2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c0, getContext());
        String M0 = fi6.M0(u0() ? 2131751523 : 2131751446, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(u0() ? 2131751524 : 2131751447, null);
        alertDialog$Builder.j(fi6.M0(2131751557, null), new gd8(this, b));
        alertDialog$Builder.g(fi6.M0(2131752564, null), new fd8((byte) 2));
        ((xlb) this.r1).h(deVar);
        deVar.i();
    }

    @Override // jwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0 = true;
        this.F0.I();
        this.H0.I();
        this.G0.I();
        this.M2.I();
        this.O2.I();
        ud8 ud8Var = this.C1;
        if (ud8Var != null) {
            ud8Var.i1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I0;
            if (i >= arrayList.size()) {
                ov7.f(this.d2).b(this, ov7.V);
                ov7.f(this.d2).b(this, ov7.H2);
                ov7.f(this.d2).b(this, ov7.A5);
                ov7.f(this.d2).b(this, ov7.p3);
                ov7.f(this.d2).b(this, ov7.C5);
                ov7.f(this.d2).b(this, ov7.I5);
                ov7.f(this.d2).b(this, ov7.e3);
                ov7.f(this.d2).b(this, ov7.l3);
                ov7.f(this.d2).b(this, ov7.E);
                ov7.e().b(this, ov7.n4);
                return;
            }
            ((oc9) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // jwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0 = false;
        this.F0.K();
        this.H0.K();
        this.G0.K();
        this.M2.K();
        this.O2.K();
        ud8 ud8Var = this.C1;
        if (ud8Var != null) {
            ud8Var.h1();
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
                ov7.f(this.d2).n(this, ov7.V);
                ov7.f(this.d2).n(this, ov7.H2);
                ov7.f(this.d2).n(this, ov7.A5);
                ov7.f(this.d2).n(this, ov7.p3);
                ov7.f(this.d2).n(this, ov7.C5);
                ov7.f(this.d2).n(this, ov7.I5);
                ov7.f(this.d2).n(this, ov7.e3);
                ov7.f(this.d2).n(this, ov7.l3);
                ov7.f(this.d2).n(this, ov7.E);
                ov7.e().n(this, ov7.n4);
                return;
            }
            ((oc9) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // jwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        gd9 gd9Var;
        wd8 wd8Var;
        gmb gmbVar = this.k0;
        if (gmbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = bm.m;
        }
        byte b = 0;
        if (this.l1 && this.A2 == null) {
            this.Z1 = ((xlb) this.r1).d.q0;
        } else {
            this.Z1 = 0;
        }
        int size = gmbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.Z1;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.Z1 < bm.M(20.0f)) {
            this.Z1 = 0;
        }
        int i3 = this.Z1;
        gd9 gd9Var2 = this.S2;
        if (gd9Var2 == null || gd9Var2.getReactionsWindow() == null || this.S2.getReactionsWindow().r) {
            ud8 ud8Var = this.C1;
            if (ud8Var != null && (ud8Var.T0() || this.C1.Z3)) {
                int measuredHeight = this.C1.getEmojiView().getMeasuredHeight();
                ud8 ud8Var2 = this.C1;
                if (measuredHeight == 0) {
                    i3 = ud8Var2.getEmojiPadding();
                } else if (ud8Var2.o4) {
                    ud8Var2.R();
                    i3 = this.C1.getStickersExpandedHeight();
                } else {
                    i3 = ud8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.S2.getReactionsWindow().c.animate().translationY(-this.Z1).setDuration(250L).setInterpolator(kb.w).start();
            i3 = 0;
        }
        boolean z2 = this.W1;
        int i4 = this.P1;
        ye8 ye8Var = this.P0;
        byte b2 = 1;
        if (i4 != i3) {
            this.W1 = false;
            af8 af8Var = this.p1;
            if (i3 <= 0 || !this.l1) {
                f = 8.0f;
                ud8 ud8Var3 = this.C1;
                if (ud8Var3 != null) {
                    gmb.N(this.c1, af8Var.a, ud8Var3.getEditText());
                }
            } else {
                this.W1 = true;
                this.J2 = false;
                this.U1 = i3;
                if (this.G1 == null) {
                    f = 8.0f;
                    gd9 gd9Var3 = new gd9(1, this.d2, new yv0(this.c0, (byte) 6), getContext(), LaunchActivity.Q());
                    this.G1 = gd9Var3;
                    gd9Var3.setHint(fi6.M0(this.f1 ? 2131744223 : 2131744060, null));
                    gd9 gd9Var4 = this.G1;
                    gd9Var4.O0 = true;
                    addView(gd9Var4, this.j0, x2f.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.G1.setDelegate(new ee8(this));
                    this.G1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.G1.setFragment(LaunchActivity.Q());
                this.G1.setHint(fi6.M0(this.f1 ? 2131744223 : 2131744060, null));
                qd9 qd9Var = qd9.B;
                if (qd9Var != null) {
                    qd9Var.l = true;
                }
                qd9 qd9Var2 = qd9.C;
                if (qd9Var2 != null) {
                    qd9Var2.l = true;
                }
            }
            ud8 ud8Var4 = this.C1;
            if (ud8Var4 != null) {
                ud8Var4.a2(af8Var.f && !p0(true) && this.W1, true);
            }
            if (this.W1 && (wd8Var = this.E2) != null) {
                wd8Var.setVisibility(0);
            }
            if (!this.W1 && (gd9Var = this.G1) != null) {
                gd9Var.k();
            }
            ye8Var.setEnabled(!this.W1);
            if (this.C1 != null) {
                bm.W3(null, !this.W1, 0.1f, true, true);
            }
            if (this.l1 && this.W1) {
                gmb gmbVar2 = ((xlb) this.r1).d;
                if (!gmbVar2.y) {
                    gmbVar2.y = true;
                    gmbVar2.U();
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
            ofFloat.addUpdateListener(new md8(this, b));
            this.Q1.addListener(new sd8(this, b2));
            boolean z3 = this.W1;
            ValueAnimator valueAnimator2 = this.Q1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.Q1.setInterpolator(kb.w);
                gmbVar.i();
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
                        canvas.drawColor(hp2.o(-1, ov7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (af8Var.f) {
                        sm5 sm5Var = this.E1;
                        if (sm5Var != null) {
                            if (!sm5Var.W) {
                                removeView(sm5Var);
                            }
                        }
                        if (!p0(true) && ij7.e1().getInt("taptostoryhighlighthint", 0) < 3) {
                            ij7.e1().edit().putInt("taptostoryhighlighthint", ij7.e1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            sm5 sm5Var2 = new sm5(getContext(), 3);
                            this.E1 = sm5Var2;
                            sm5Var2.u(fi6.M0(2131748531, null));
                            this.E1.setPadding(bm.M(f), 0, bm.M(f), 0);
                            sm5 sm5Var3 = this.E1;
                            sm5Var3.L = Layout.Alignment.ALIGN_OPPOSITE;
                            sm5Var3.r0 = new p48(this, sm5Var2, (byte) 17);
                            addView(sm5Var3, x2f.e(-1, 100, 87));
                            this.E1.w();
                            d1();
                        }
                    }
                } else {
                    ud8 ud8Var5 = this.C1;
                    if (ud8Var5 != null) {
                        ud8Var5.getEditField().clearFocus();
                    }
                    sm5 sm5Var4 = this.E1;
                    if (sm5Var4 != null) {
                        sm5Var4.f(true);
                    }
                }
                this.V1 = true;
            } else {
                this.V1 = false;
            }
        } else {
            f = 8.0f;
        }
        ud8 ud8Var6 = this.C1;
        if (ud8Var6 != null && ud8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.C1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        he8 he8Var = this.D0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) he8Var.getLayoutParams();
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
            he8Var.setLayoutParams(layoutParams2);
        }
        ce8 ce8Var = this.x1;
        if (ce8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ce8Var.getLayoutParams();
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
                        layoutParams5.bottomMargin = ms9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = bm.M(64.0f) + i3;
                    }
                }
                z = this.Y1;
                le8 le8Var = this.l0;
                LinearLayout linearLayout = this.p0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - bm.M(12.0f)) - bm.M(40.0f);
                    int M3 = this.d1 ? bm.M(40.0f) : bm.M(56.0f);
                    ((FrameLayout.LayoutParams) le8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.X1 != this.Y1) {
                        le8Var.setLayoutParams((FrameLayout.LayoutParams) le8Var.getLayoutParams());
                    }
                    le8Var.u0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = bm.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) le8Var.getLayoutParams()).bottomMargin = bm.M(f);
                    if (this.X1 != this.Y1) {
                        le8Var.setLayoutParams((FrameLayout.LayoutParams) le8Var.getLayoutParams());
                    }
                    le8Var.u0 = bm.M(f);
                }
                this.w2 = true;
                M = bm.M(48.0f);
                if (this.d0.getVisibility() == 0) {
                    M += bm.M(60.0f);
                }
                if (this.W.getVisibility() == 0) {
                    M += bm.M(40.0f);
                }
                og0 og0Var = ye8Var.b;
                TextView[] textViewArr = ye8Var.c;
                layoutParams = (FrameLayout.LayoutParams) og0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    ye8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.X1 = this.Y1;
            }
            acVar2.setTextColor(hp2.o(-1, ov7.U2));
            layoutParams4.topMargin = ((M2 + size2) - bm.M(12.0f)) - bm.M(40.0f);
        }
        c = 0;
        rVar = this.k2;
        if (rVar != null) {
        }
        z = this.Y1;
        le8 le8Var2 = this.l0;
        LinearLayout linearLayout2 = this.p0;
        if (z) {
        }
        this.w2 = true;
        M = bm.M(48.0f);
        if (this.d0.getVisibility() == 0) {
        }
        if (this.W.getVisibility() == 0) {
        }
        og0 og0Var2 = ye8Var.b;
        TextView[] textViewArr2 = ye8Var.c;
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
        ng6 ng6Var;
        TLRPC.Peer l;
        long e = wkc.h(this.d2).e();
        long j = this.c1;
        gmb gmbVar = this.k0;
        if (j >= 0) {
            if (gmbVar == null || (ng6Var = gmbVar.B0) == null || !ng6Var.o()) {
                return false;
            }
            return !z || (l = gmbVar.B0.l()) == null || this.c1 == ri3.n(l) || ri3.n(l) == e || this.c1 == e;
        }
        ng6 ng6Var2 = gmbVar.B0;
        if (ng6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = ng6Var2.l();
        TLRPC.Chat M0 = ij7.s1(this.d2).M0(Long.valueOf(-this.c1));
        if (gmbVar.B0.o() || bf2.w(14, M0)) {
            return l2 == null || this.c1 == ri3.n(l2) || ri3.n(l2) == wkc.h(this.d2).e();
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
        he8 he8Var = this.D0;
        canvas.scale(i / he8Var.getMeasuredWidth(), i2 / he8Var.getMeasuredHeight());
        this.F0.h(canvas, null);
        canvas.restore();
    }

    public final void r0(pjb pjbVar, TL_stories.StoryItem storyItem) {
        xe8 xe8Var = this.r1;
        rjb rjbVar = new rjb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.c0);
        rjbVar.M0(pjbVar);
        rs1 rs1Var = rjbVar.h1;
        if (rs1Var != null) {
            for (View view : rs1Var.getViewPages()) {
                if (view instanceof ljb) {
                    ((ljb) view).f(false);
                }
            }
        }
        rjbVar.G0(true);
        rjbVar.J1 = new et6(this, storyItem, (byte) 29);
        ((xlb) xe8Var).h(rjbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.G1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        sm5 sm5Var;
        k40 k40Var;
        gy gyVar;
        if (viewGroup != null) {
            sm5 sm5Var2 = this.g0;
            if ((sm5Var2 == null || !sm5Var2.W) && ((sm5Var = this.h0) == null || !sm5Var.W)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        le8 le8Var = this.l0;
                        if (childAt == le8Var) {
                            Rect rect = bm.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                ahb ahbVar = le8Var.b0;
                                if (ahbVar.x == 1.0f && !le8Var.s0) {
                                    if (top > ahbVar.getTranslationY() + (le8Var.r0.getTop() - le8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = bm.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.D0 || (k40Var = this.n2) == null || (gyVar = (gy) k40Var.e) == null || !s0(gyVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            fe8 fe8Var = this.K0;
                            if (childAt == fe8Var && fe8Var.b == null && (f < bm.M(60.0f) || f > viewGroup.getMeasuredWidth() - bm.M(60.0f))) {
                                Matrix matrix = fe8Var.e;
                                float[] fArr = fe8Var.f;
                                for (int i2 = 0; i2 < fe8Var.getChildCount(); i2++) {
                                    View childAt2 = fe8Var.getChildAt(i2);
                                    if (childAt2 != fe8Var.d && (childAt2 instanceof vjb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                pd8 pd8Var = this.m0;
                                if (childAt == pd8Var) {
                                    lyb lybVar = pd8Var.f;
                                    cv cvVar = pd8Var.c;
                                    lyb lybVar2 = pd8Var.f;
                                    lybVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - pd8Var.getX()) - lybVar2.getX()), (int) ((f2 - pd8Var.getY()) - lybVar2.getY()))) {
                                        if (pd8Var.g0) {
                                            continue;
                                        } else if (!this.W1) {
                                            if (f2 <= pd8Var.r() + pd8Var.getY() && cvVar.G(f, (f2 - pd8Var.getY()) - cvVar.getY()) == null) {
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
                                            ud8 ud8Var = this.C1;
                                            if (ud8Var != null && childAt == ud8Var.getRecordCircle()) {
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
        this.t1 = ij7.s1(i).g0;
        this.L0.b = i;
        gd9 gd9Var = this.G1;
        if (gd9Var != null) {
            gd9Var.setCurrentAccount(i);
            this.G1.m(null, null, true);
        }
        gd9 gd9Var2 = this.S2;
        if (gd9Var2 != null) {
            gd9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(xe8 xe8Var) {
        this.r1 = xe8Var;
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
                dd7 dd7Var = this.w3;
                if (z) {
                    bm.r(dd7Var);
                    bm.g3(dd7Var, 250L);
                } else {
                    bm.r(dd7Var);
                    gmb gmbVar = ((xlb) this.r1).d;
                    gmbVar.l1 = true;
                    gmbVar.U();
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
        he8 he8Var = this.D0;
        float x2 = view.getX() + he8Var.getX() + x;
        float y = view.getY() + he8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        rfb rfbVar;
        gmb gmbVar = this.k0;
        return (gmbVar == null || (rfbVar = gmbVar.O0) == null || rfbVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        TLRPC.User X1;
        return u0() && (X1 = ij7.s1(this.d2).X1(Long.valueOf(this.k0.O0.d))) != null && X1.bot && X1.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.E3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-bm.M(8.0f)) * this.E3;
        ye8 ye8Var = this.P0;
        ye8Var.setTranslationY(f);
        ye8Var.setAlpha(1.0f - this.E3);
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
        ce8 ce8Var = this.x1;
        if (ce8Var != null) {
            ce8Var.setTranslationY(bm.M(8.0f) * this.E3);
            this.x1.setAlpha(1.0f - this.E3);
        }
        sjb sjbVar = this.d0;
        if (sjbVar != null) {
            sjbVar.setTranslationY((-bm.M(8.0f)) * this.E3);
            sjbVar.setAlpha(1.0f - this.E3);
        }
        this.l0.setAlpha(1.0f - this.E3);
        xe8 xe8Var = this.r1;
        float f5 = xe8Var == null ? 0.0f : ((xlb) xe8Var).d.W;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        ce8 ce8Var2 = this.e0;
        if (ce8Var2 != null) {
            ce8Var2.setAlpha((1.0f - this.E3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.o0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.E3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ce8 ce8Var3 = this.q0;
        if (ce8Var3 != null) {
            ce8Var3.setAlpha((1.0f - this.E3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ud8 ud8Var = this.C1;
        if (ud8Var != null) {
            ud8Var.setAlpha(1.0f - this.E3);
            invalidate();
        }
        this.D0.invalidate();
    }

    public final void y0(ud9 ud9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        af8 af8Var = this.p1;
        TL_stories.StoryItem storyItem = af8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && ud9Var == null) {
            V();
            this.t1.i0(this.c1, af8Var.a, null);
        } else if (ud9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) my6.d0(this.d2).r.get("❤");
            if (tL_availableReaction != null) {
                this.Q2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = qd9.a();
                qt5 b = qt5.b(document);
                ImageReceiver imageReceiver = this.M2;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                this.R2 = true;
                this.t1.i0(this.c1, af8Var.a, ud9.c(tL_availableReaction));
            }
        } else {
            V();
            this.t1.i0(this.c1, af8Var.a, ud9Var);
        }
        TL_stories.StoryItem storyItem2 = af8Var.a;
        ce8 ce8Var = this.e0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.f0.setReaction(null);
            ce8Var.setContentDescription(fi6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.f0.setReaction(ud9.d(reaction));
            ce8Var.setContentDescription(fi6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.e1 && z2) {
            TL_stories.StoryItem storyItem3 = af8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = af8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = af8Var.a;
        xd9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        ng6 ng6Var;
        if (this.o3 == null) {
            gmb gmbVar = this.k0;
            if (gmbVar != null && (ng6Var = gmbVar.B0) != null) {
                if (ng6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = ij7.s1(this.d2).L1(this.c1, true);
            this.o3 = L1;
            ud8 ud8Var = this.C1;
            if (ud8Var == null || L1 == null) {
                return;
            }
            ud8Var.F2(true);
        }
    }
}
