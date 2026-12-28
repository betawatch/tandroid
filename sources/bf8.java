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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class bf8 extends zua implements uv7 {
    public static final /* synthetic */ int I3 = 0;
    public long A0;
    public de8 A1;
    public zm5 A2;
    public final sn A3;
    public long B0;
    public yo2 B1;
    public final om8 B2;
    public final sn B3;
    public boolean C0;
    public v38 C1;
    public boolean C2;
    public final sn C3;
    public boolean D0;
    public w38 D1;
    public be8 D2;
    public float D3;
    public boolean E0;
    public kq7 E1;
    public FrameLayout E2;
    private final Path E3;
    public boolean F0;
    public vd8 F1;
    public l77 F2;
    public boolean F3;
    public final ie8 G0;
    public z02 G1;
    public boolean G2;
    public ValueAnimator G3;
    public final FrameLayout H0;
    public ym5 H1;
    public xd8 H2;
    public float H3;
    public final tm I0;
    public ValueAnimator I1;
    public float I2;
    public final ImageReceiver J0;
    public vc9 J1;
    public boolean J2;
    public final ImageReceiver K0;
    public LinearLayout K1;
    public boolean K2;
    public final ArrayList L0;
    public TextView L1;
    public boolean L2;
    public Runnable M0;
    public TextView M1;
    public boolean M2;
    public final ge8 N0;
    public lgb N1;
    public boolean N2;
    public final rz3 O0;
    public ViewPropertyAnimator O1;
    public boolean O2;
    public jba P0;
    public final in0 P1;
    public final ImageReceiver P2;
    public float Q0;
    public final in0 Q1;
    public en Q2;
    public final sd0 R0;
    public final Paint R1;
    public final ImageReceiver R2;
    public final ye8 S0;
    public int S1;
    public cn S2;
    public final mgb T0;
    public ValueAnimator T1;
    public boolean T2;
    public iii U0;
    public float U1;
    public boolean U2;
    public int V0;
    public float V1;
    public vc9 V2;
    public a8 W0;
    public float W1;
    public boolean W2;
    public we8 X0;
    public int X1;
    public float X2;
    public nic Y0;
    public boolean Y1;
    public boolean Y2;
    public final ArrayList Z0;
    public boolean Z1;
    public float Z2;
    public final ImageView a0;
    public final ArrayList a1;
    public boolean a2;
    public int a3;
    public final ImageView b0;
    public final ze8 b1;
    public boolean b2;
    public int b3;
    public final a6 c0;
    public final av9 c1;
    public int c2;
    public int c3;
    public final sa9 d0;
    public ArrayList d1;
    public final int d2;
    public id8 d3;
    public final ImageView e0;
    public int e1;
    public TextView e2;
    public float e3;
    public final x73 f0;
    public long f1;
    public q02 f2;
    public boolean f3;
    public final dib g0;
    public boolean g1;
    public int g2;
    public w37 g3;
    public final de8 h0;
    public boolean h1;
    public int h2;
    public a8 h3;
    public heb i0;
    public boolean i1;
    public boolean i2;
    public a8 i3;
    public ym5 j0;
    public boolean j1;
    public t91 j2;
    public final kn0 j3;
    public ym5 k0;
    public boolean k1;
    public boolean k2;
    public final d75 k3;
    public ym5 l0;
    public long l1;
    public float l2;
    public final bn0 l3;
    public int m0;
    public final float m1;
    public w51 m2;
    public ahd m3;
    public final qkb n0;
    public int n1;
    public s n2;
    public ji1 n3;
    public final me8 o0;
    public boolean o1;
    public int o2;
    public long o3;
    public final qd8 p0;
    public int p1;
    public boolean p2;
    public long p3;
    public final View q0;
    public int q1;
    public final d50 q2;
    public boolean q3;
    public final ImageView r0;
    public int r1;
    public final cp r2;
    public o6d r3;
    public final LinearLayout s0;
    public final af8 s1;
    public final sn s2;
    public final id8 s3;
    public final de8 t0;
    public final qq t1;
    public final sn t2;
    public int t3;
    public uo u0;
    public xe8 u1;
    public float u2;
    public final id8 u3;
    public uo v0;
    public boolean v1;
    public long v2;
    public final ArrayList v3;
    public sn w0;
    public deb w1;
    public boolean w2;
    public final ArrayList w3;
    public sn x0;
    public boolean x1;
    public boolean x2;
    public boolean x3;
    public boolean y0;
    public boolean y1;
    public boolean y2;
    public boolean y3;
    public boolean z0;
    public boolean z1;
    public boolean z2;
    public final bv6 z3;

    /* JADX WARN: Multi-variable type inference failed */
    public bf8(Context context, final qkb qkbVar, ze8 ze8Var, x73 x73Var) {
        super(context, null);
        this.F0 = true;
        this.L0 = new ArrayList();
        this.V0 = -5;
        this.m1 = 1.0f;
        af8 af8Var = new af8(this);
        this.s1 = af8Var;
        this.U1 = -1.0f;
        this.V1 = -1.0f;
        this.W1 = -1.0f;
        this.d2 = ConnectionsManager.generateClassGuid();
        this.s2 = new sn(this);
        this.t2 = new sn(this);
        om8 om8Var = new om8();
        this.B2 = om8Var;
        this.I2 = 1.0f;
        this.s3 = new id8(this, (byte) 0);
        this.u3 = new id8(this, (byte) 1);
        this.v3 = new ArrayList();
        this.w3 = new ArrayList();
        this.z3 = new bv6(this, (byte) 11);
        this.A3 = new sn(this);
        this.B3 = new sn(this);
        this.C3 = new sn(this);
        this.E3 = new Path();
        om8Var.E = new p77((Object) this, (byte) 7);
        d50 d50Var = new d50();
        d50Var.g = new ArrayList();
        this.q2 = d50Var;
        this.r2 = new cp((int[]) null);
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        tm tmVar = new tm(this, (byte) 4);
        this.I0 = tmVar;
        tmVar.E0 = false;
        tmVar.C1 = true;
        tmVar.y = true;
        tmVar.R(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.P2 = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
        imageReceiver.R(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.R2 = imageReceiver2;
        imageReceiver2.C1 = true;
        imageReceiver2.y = true;
        imageReceiver2.R(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.J0 = imageReceiver3;
        imageReceiver3.C1 = true;
        imageReceiver3.y = true;
        imageReceiver3.R(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.K0 = imageReceiver4;
        imageReceiver4.C1 = true;
        imageReceiver4.y = true;
        imageReceiver4.R(0);
        tmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.R0 = new sd0((wie) null);
        this.n0 = qkbVar;
        this.b1 = ze8Var;
        this.t1 = ze8Var.g;
        this.w1 = gj7.w1(b6f.w0).S1();
        ze8Var.l.setColor(-16777216);
        this.R1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.f0 = x73Var;
        setClipChildren(false);
        ge8 ge8Var = new ge8(this, context, this.G0, x73Var, qkbVar);
        this.N0 = ge8Var;
        bn0 bn0Var = new bn0(0.8f, aje.De, x73Var);
        this.l3 = bn0Var;
        z65 z65Var = new z65();
        z65Var.a(ro2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !fna.e()) {
            this.k3 = null;
        } else {
            d75 d75Var = new d75(z65Var);
            this.k3 = d75Var;
            d75Var.l(nm.M(8.0f));
            z65Var = d75Var;
        }
        wff wffVar = new wff(this);
        kn0 kn0Var = new kn0(z65Var, z65Var, z65Var);
        kn0Var.h = wffVar;
        kn0Var.i = this;
        this.j3 = kn0Var;
        this.P1 = kn0Var.c(this, bn0Var, false);
        in0 c = kn0Var.c(this, bn0Var, false);
        this.Q1 = c;
        c.v(nm.M(32.0f));
        ie8 ie8Var = new ie8(this, context, ze8Var, qkbVar);
        this.G0 = ie8Var;
        ie8Var.setClipChildren(false);
        this.O0 = new rz3(this.g2, ie8Var);
        ie8Var.addView(ge8Var, nqh.c(-1.0f, -1));
        me8 me8Var = new me8(this, getContext(), qkbVar.H, qkbVar, x73Var);
        this.o0 = me8Var;
        me8Var.e0.setOnClickListener(new jd8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.r0 = imageView;
        imageView.setImageDrawable(ze8Var.m);
        int M = nm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new jd8(this, (byte) 2));
        imageView.setContentDescription(ki6.M0(2131745015, null));
        cxh.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(ze8Var.n);
        imageView2.setPadding(M, M, M, M);
        de8 de8Var = new de8(this, getContext(), (byte) 1);
        this.t0 = de8Var;
        uo uoVar = this.v0;
        if (uoVar != null) {
            uoVar.setCallback(de8Var);
        }
        de8Var.setWillNotDraw(false);
        de8Var.setOnClickListener(new jd8(this, (byte) 3));
        de8 de8Var2 = new de8(this, getContext(), (byte) 2);
        this.h0 = de8Var2;
        uo uoVar2 = this.u0;
        if (uoVar2 != null) {
            uoVar2.setCallback(de8Var2);
        }
        de8Var2.setWillNotDraw(false);
        de8Var2.setOnClickListener(new jd8(this, (byte) 4));
        de8Var2.setOnLongClickListener(new u0(this, qkbVar, (byte) 6));
        heb hebVar = new heb(context, ze8Var);
        this.i0 = hebVar;
        hebVar.setPadding(M, M, M, M);
        de8Var2.addView(this.i0, nqh.e(40, 40, 3));
        de8Var.addView(imageView2, nqh.e(40, 40, 3));
        cxh.b(de8Var2, 0.3f, 5.0f);
        cxh.b(de8Var, 0.3f, 5.0f);
        final byte b = 1;
        tmVar.C1 = true;
        tmVar.n0(ie8Var);
        av9 av9Var = new av9(10);
        this.c1 = av9Var;
        ie8Var.setOutlineProvider(av9Var);
        ie8Var.setClipToOutline(true);
        addView(ie8Var);
        ye8 ye8Var = new ye8(context, af8Var);
        this.S0 = ye8Var;
        ye8Var.setOnClickListener(new View.OnClickListener(this) { // from class: kd8
            public final /* synthetic */ bf8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                qkb qkbVar2 = qkbVar;
                bf8 bf8Var = this.b;
                switch (b2) {
                    case 0:
                        if (!bf8Var.s1.h()) {
                            bf8Var.R0(true);
                            break;
                        } else {
                            qkbVar2.T();
                            if (!qkb.G1) {
                                gj7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            bf8Var.c0.setContentDescription(ki6.M0(!qkb.G1 ? 2131747948 : 2131743298, null));
                            break;
                        }
                    default:
                        long j = b6f.h(bf8Var.g2).n;
                        long j2 = bf8Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                qkbVar2.L(yv1.ra(j2));
                                break;
                            } else {
                                qkbVar2.L(ProfileActivity.m3(j2));
                                break;
                            }
                        } else {
                            Bundle i = g59.i(1, TeXSymbolParser.TYPE_ATTR);
                            i.putLong("dialog_id", bf8Var.f1);
                            qkbVar2.L(new zs6(i, null));
                            break;
                        }
                }
            }
        });
        ie8Var.addView(ye8Var, nqh.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.H0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.s0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, nqh.r(40, 40, 5));
        linearLayout.addView(de8Var, nqh.r(40, 40, 5));
        linearLayout.addView(de8Var2, nqh.r(40, 40, 5));
        addView(linearLayout, nqh.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.a0 = imageView3;
        imageView3.setImageDrawable(ze8Var.q);
        imageView3.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        imageView3.setBackground(aje.d0(-1, 1, -1));
        imageView3.setContentDescription(ki6.M0(2131754834, null));
        ie8Var.addView(imageView3, nqh.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.b0 = imageView4;
        imageView4.setImageDrawable(ze8Var.r);
        imageView4.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        imageView4.setBackground(aje.d0(-1, 1, -1));
        imageView4.setContentDescription(ki6.M0(2131754803, null));
        ie8Var.addView(imageView4, nqh.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new hq6(qkbVar, (byte) 15));
        imageView3.setOnClickListener(new yi(this, x73Var, qkbVar, context, ze8Var, (byte) 11));
        a6 a6Var = new a6(context, (byte) 27);
        this.c0 = a6Var;
        ie8Var.addView(a6Var, nqh.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        sa9 sa9Var = new sa9(context);
        this.d0 = sa9Var;
        sa9Var.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
        a6Var.addView(sa9Var);
        ImageView imageView5 = new ImageView(context);
        this.e0 = imageView5;
        imageView5.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
        imageView5.setImageDrawable(ze8Var.t);
        a6Var.addView(imageView5);
        imageView5.setVisibility(8);
        dib dibVar = new dib(context);
        this.g0 = dibVar;
        dibVar.setOnClickListener(new jd8(this, (byte) 0));
        ie8Var.addView(dibVar, nqh.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b2 = 0;
        a6Var.setOnClickListener(new View.OnClickListener(this) { // from class: kd8
            public final /* synthetic */ bf8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                qkb qkbVar2 = qkbVar;
                bf8 bf8Var = this.b;
                switch (b22) {
                    case 0:
                        if (!bf8Var.s1.h()) {
                            bf8Var.R0(true);
                            break;
                        } else {
                            qkbVar2.T();
                            if (!qkb.G1) {
                                gj7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            bf8Var.c0.setContentDescription(ki6.M0(!qkb.G1 ? 2131747948 : 2131743298, null));
                            break;
                        }
                    default:
                        long j = b6f.h(bf8Var.g2).n;
                        long j2 = bf8Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                qkbVar2.L(yv1.ra(j2));
                                break;
                            } else {
                                qkbVar2.L(ProfileActivity.m3(j2));
                                break;
                            }
                        } else {
                            Bundle i = g59.i(1, TeXSymbolParser.TYPE_ATTR);
                            i.putLong("dialog_id", bf8Var.f1);
                            qkbVar2.L(new zs6(i, null));
                            break;
                        }
                }
            }
        });
        this.T0 = new mgb(this, ze8Var);
        ie8Var.addView(me8Var, nqh.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.q0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        qd8 qd8Var = new qd8(this, context, qkbVar, qkbVar.w, view, frameLayout, qkbVar);
        this.p0 = qd8Var;
        ie8Var.addView(view, nqh.e(-1, yv7.d3, 87));
        ie8Var.addView(qd8Var, nqh.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        ie8Var.addView(frameLayout, nqh.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = nm.M(20.0f);
        int p = ro2.p(-1, 100);
        a6Var.setBackground(aje.h0(M2, M2, M2, M2, 0, p, p));
        int M3 = nm.M(20.0f);
        int p2 = ro2.p(-1, 100);
        imageView3.setBackground(aje.h0(M3, M3, M3, M3, 0, p2, p2));
        int M4 = nm.M(20.0f);
        int p3 = ro2.p(-1, 100);
        imageView4.setBackground(aje.h0(M4, M4, M4, M4, 0, p3, p3));
        int M5 = nm.M(20.0f);
        int p4 = ro2.p(-1, 100);
        imageView.setBackground(aje.h0(M5, M5, M5, M5, 0, p4, p4));
        int M6 = nm.M(20.0f);
        int p5 = ro2.p(-1, 100);
        de8Var2.setBackground(aje.h0(M6, M6, M6, M6, 0, p5, p5));
        int M7 = nm.M(20.0f);
        int p6 = ro2.p(-1, 100);
        de8Var.setBackground(aje.h0(M7, M7, M7, M7, 0, p6, p6));
        lhe lheVar = me8Var.c0;
        View m = lheVar.m(context);
        nm.F2(m);
        addView(m);
        lheVar.D = new ys1(this, (byte) 2);
        lheVar.Q(this);
    }

    public static void K0(ceb cebVar, ImageReceiver imageReceiver, String str) {
        if (cebVar.s) {
            imageReceiver.W(null, null, yt5.g(cebVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.X(yt5.g(cebVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j5 getAccountInstance() {
        return j5.a(this.g2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.s2.c;
        jca jcaVar = this.n0.x;
        return (1.0f - (jcaVar == null ? 0.0f : jcaVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        qkb qkbVar;
        if (!this.s1.f || (qkbVar = this.n0) == null || qkbVar.E0 == null || p0(true)) {
            return 0L;
        }
        return qkbVar.E0.m();
    }

    public final boolean A0() {
        vd8 vd8Var = this.F1;
        if (vd8Var == null) {
            return false;
        }
        boolean z = vd8Var.r3;
        if (z) {
            vd8Var.n2();
        }
        nm.i3(new id8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        pd8 pd8Var;
        dz0 dz0Var;
        int i;
        gj7.g1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.F1.getTextWithEntities();
        long e = b6f.h(this.g2).e();
        cic l = this.n0.E0.l();
        if (l != null) {
            e = fj3.n(l);
        }
        Context context = getContext();
        int i2 = this.g2;
        String r = fj3.r(i2, this.f1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.o3;
        pd8 pd8Var2 = new pd8(this, (byte) 0);
        x73 x73Var = new x73();
        dz0 dz0Var2 = new dz0(1, (wie) x73Var, context, false);
        dz0Var2.D();
        dz0Var2.x0 = false;
        LinearLayout j3 = g59.j(context, 1);
        dz0Var2.Q = j3;
        int[] iArr = gj7.w1(i2).Z3;
        CharSequence k0 = xa7.k0(textWithEntities, false, false, new TextPaint());
        if (k0 instanceof Spannable) {
            Spannable spannable = (Spannable) k0;
            j = j2;
            pd8Var = pd8Var2;
            dz0Var = dz0Var2;
            i = ((nn[]) spannable.getSpans(0, k0.length(), nn.class)).length + ((kz3[]) spannable.getSpans(0, k0.length(), kz3.class)).length;
        } else {
            j = j2;
            pd8Var = pd8Var2;
            dz0Var = dz0Var2;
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
            if (i <= iArr2[i3 + 3] && k0.length() <= i5) {
                max = Math.max(max, i4);
                break;
            } else {
                length--;
                iArr = iArr2;
            }
        }
        long[] jArr = {max};
        View v61Var = new v61(null, context, true);
        ig6 ig6Var = new ig6();
        ig6Var.c = e;
        ig6Var.f = textWithEntities;
        ig6Var.g = jArr[0];
        dg6 dg6Var = new dg6(i2, context, true);
        LinearLayout j4 = g59.j(context, 0);
        ie ieVar = new ie(context, ki6.M0(2131748453, null), x73Var);
        j4.addView(ieVar, nqh.q(-1, -1, 1.0f, yv7.w1, 0, 0, 5, 0));
        ie ieVar2 = new ie(context, ki6.M0(2131748454, null), x73Var);
        j4.addView(ieVar2, nqh.q(-1, -1, 1.0f, yv7.w1, 5, 0, 5, 0));
        ie ieVar3 = new ie(context, ki6.M0(2131748455, null), x73Var);
        j4.addView(ieVar3, nqh.q(-1, -1, 1.0f, yv7.w1, 5, 0, 0, 0));
        qm5 qm5Var = new qm5(context, x73Var, r6);
        pd8 pd8Var3 = pd8Var;
        d8f[] d8fVarArr = {new pm5(jArr, v61Var, new so2[1], ig6Var, dg6Var, i2, ieVar, ieVar2, ieVar3, qm5Var, new boolean[]{true}, (byte) 0)};
        dg6Var.set(ig6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = gj7.w1(i2).r4.b3.f();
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
        if (arrayList.isEmpty() || ((Integer) h50.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        qm5Var.i0 = iArr5;
        qm5Var.setValue((int) jArr[0]);
        j3.addView(qm5Var, nqh.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        d8fVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j3.addView(j4, nqh.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = aje.d5;
        TextView b = c0i.b(context, 20.0f, i10, true, x73Var);
        g59.p(b, 17, null, 2131748450);
        j3.addView(b, nqh.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = c0i.b(context, 14.0f, i10, false, x73Var);
        b2.setGravity(17);
        g59.q(null, null, 2131748451, new Object[]{r}, b2);
        j3.addView(b2, nqh.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j3.addView(dg6Var, nqh.t(-2, -2, 17, 42, 22, 42, 20));
        j3.addView(v61Var, nqh.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        dz0Var.show();
        v61Var.setOnClickListener(new k35(pd8Var3, jArr, dz0Var, (byte) 4));
    }

    public final void C0() {
        af8 af8Var = this.s1;
        if (af8Var.a == null) {
            return;
        }
        fae faeVar = new fae();
        faeVar.id = af8Var.a.id;
        faeVar.peer = gj7.w1(this.g2).n1(this.f1);
        ConnectionsManager.getInstance(this.g2).sendRequest(faeVar, new ce8());
    }

    public final void D0() {
        if (this.F1 == null) {
            return;
        }
        d0();
        this.m2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.m2.X0(-1, true);
        w51 w51Var = this.m2;
        w51Var.d1 = this.f1;
        w51Var.v0();
        this.m2.j0().setText(this.F1.getFieldText());
        ((hkb) this.u1).h(this.m2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.f1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        yxb U0 = gj7.w1(this.g2).U0(this.f1);
        if (U0 != null) {
            bundle.putInt("message_id", U0.top_message);
        }
        this.n0.L(new yv1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((ty9) r5).X == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((ny9) r5).e0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        sg6 sg6Var;
        xm8 xm8Var;
        xm8 xm8Var2;
        if (!this.o1) {
            this.q2.e = null;
            return;
        }
        af8 af8Var = this.s1;
        if (!af8Var.f) {
            if (!af8Var.e) {
                tg4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((hkb) this.u1).c(null, null, 0L, this.q2);
                d50 d50Var = this.q2;
                d50Var.e = null;
                d50Var.a = false;
                return;
            }
            if (af8Var.c() == null || !new File(this.s1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.s1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.f1;
                    try {
                        document2 = deb.B(this.g2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.s1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = og4.I(this.g2).H(this.s1.a);
                            }
                            StringBuilder sb = new StringBuilder("?account=");
                            sb.append(this.g2);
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
                            sb.append(this.s1.a.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(og4.D(document2), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = document2.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(this.s1.a.id);
                            sb.append("&did=");
                            sb.append(this.s1.a.dialogId);
                            Uri parse = Uri.parse("tg://" + og4.t(null, document2) + sb.toString());
                            tg4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.v2 = (long) (xa7.K0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((hkb) this.u1).c(document, uri, j, this.q2);
                            this.G0.invalidate();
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
                Uri fromFile = Uri.fromFile(new File(this.s1.c()));
                tg4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.v2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                tg4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((hkb) this.u1).c(document, uri, j, this.q2);
            this.G0.invalidate();
            return;
        }
        xe8 xe8Var = this.u1;
        TL_stories.StoryItem storyItem3 = af8Var.a;
        long j2 = this.f1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        h4c h4cVar = tL_messageMediaVideoStream.call;
        d50 d50Var2 = this.q2;
        hkb hkbVar = (hkb) xe8Var;
        hkbVar.i(true, true);
        sg6 sg6Var2 = hkbVar.d.E0;
        if (sg6Var2 == null || sg6Var2.b != j2 || !sg6Var2.i(h4cVar)) {
            tg6 tg6Var = hkbVar.d.H0;
            if (tg6Var != null) {
                tg6Var.e(j2, null);
                tg6 tg6Var2 = hkbVar.d.H0;
                tg6Var2.getClass();
                die dieVar = tg6Var2.c;
                if (dieVar != null) {
                    dieVar.a();
                }
                zg6 zg6Var = tg6Var2.e;
                if (zg6Var != null) {
                    if (zg6Var.d != 0 || zg6Var.e != 0) {
                        zg6Var.e = 0;
                        zg6Var.d = 0;
                        zg6Var.requestLayout();
                    }
                    t91 t91Var = tg6Var2.f;
                    t91Var.c = null;
                    t91Var.invalidate();
                }
                tg6Var2.y = false;
                tg6Var2.f(false, false);
            }
            wg6 wg6Var = wg6.H;
            if (wg6Var == null || wg6Var.b == null || (xm8Var2 = wg6Var.a) == null || !xm8Var2.g() || !wg6Var.b.i(h4cVar)) {
                sg6Var = null;
            } else {
                sg6Var = wg6Var.b;
                if (wg6Var.a != null) {
                    vm8 vm8Var = wg6Var.e;
                    wg6Var.e = null;
                    vg6 vg6Var = wg6Var.d;
                    if (vg6Var != null) {
                        vg6Var.a = null;
                    }
                    yg6 yg6Var = wg6Var.f;
                    wg6Var.f = null;
                    wg6Var.a.a(new aa5((Object) vm8Var, (Object) yg6Var, (byte) 11));
                }
            }
            qkb qkbVar = hkbVar.d;
            sg6 sg6Var3 = qkbVar.E0;
            if (sg6Var3 != null && sg6Var3 != sg6Var) {
                if (sg6Var3.n || wg6.a(sg6Var3)) {
                    if (sg6Var == null) {
                        qkb qkbVar2 = hkbVar.d;
                        tg6 tg6Var3 = qkbVar2.H0;
                        sg6 sg6Var4 = qkbVar2.E0;
                        if (sg6Var4 instanceof ty9) {
                            zg6 zg6Var2 = tg6Var3.e;
                            if (zg6Var2 != null) {
                            }
                        } else if (sg6Var4 instanceof ny9) {
                            die dieVar2 = tg6Var3.c;
                            if (dieVar2 == null) {
                                dieVar2 = null;
                            }
                            if (dieVar2 != null) {
                            }
                        } else {
                            tg6Var3.getClass();
                        }
                    }
                    hkbVar.d.E0.d();
                } else {
                    hkbVar.d.E0.h();
                }
                qkbVar = hkbVar.d;
                qkbVar.E0 = null;
            }
            if (sg6Var != null) {
                qkbVar.E0 = sg6Var;
            }
            wg6 wg6Var2 = wg6.H;
            if (wg6Var2 != null && (xm8Var = wg6Var2.a) != null && xm8Var.g()) {
                wg6Var2.a.b();
            }
            qkb qkbVar3 = hkbVar.d;
            pkb pkbVar = qkbVar3.D0;
            if (pkbVar != null) {
                pkbVar.release(null);
                qkbVar3 = hkbVar.d;
                qkbVar3.D0 = null;
            }
            d50 d50Var3 = qkbVar3.J0;
            if (d50Var3 != null) {
                d50Var3.c = null;
                d50Var3.b = null;
                d50Var3.a = false;
                d50Var3.e = null;
                d50Var3.f = null;
                d50Var3.d = null;
                d50Var3.m();
                qkbVar3 = hkbVar.d;
                qkbVar3.J0 = null;
            }
            if (qkbVar3.E0 == null) {
                sg6 sg6Var5 = sg6.Q;
                if (sg6Var5 == null || !sg6Var5.i(h4cVar)) {
                    qkb qkbVar4 = hkbVar.d;
                    qkbVar4.E0 = sg6.g(hkbVar.c, qkbVar4.h, storyItem3, j2, i, z, h4cVar, false, false);
                } else {
                    hkbVar.d.E0 = sg6.Q;
                }
            }
            qkb qkbVar5 = hkbVar.d;
            qkbVar5.H0.a(qkbVar5.E0);
            qkb qkbVar6 = hkbVar.d;
            sg6 sg6Var6 = qkbVar6.E0;
            wg6 wg6Var3 = wg6.H;
            if (wg6Var3 == null) {
                wg6Var3 = new wg6();
                wg6.H = wg6Var3;
            }
            xm8 xm8Var3 = wg6Var3.a;
            if (xm8Var3 != null && xm8Var3.f()) {
                xm8 xm8Var4 = wg6Var3.a;
                if (xm8Var4.c != 0) {
                    if (wg6Var3.b != sg6Var6) {
                        xm8Var4.b();
                    }
                    qkb qkbVar7 = hkbVar.d;
                    qkbVar7.J0 = d50Var2;
                    d50Var2.a = false;
                    d50Var2.e = qkbVar7.C0;
                    d50Var2.f = qkbVar7.H0.getVideoTextureView();
                    qkb qkbVar8 = hkbVar.d;
                    d50 d50Var4 = qkbVar8.J0;
                    tg6 tg6Var4 = qkbVar8.H0;
                    tg6Var4.getClass();
                    d50Var4.d = null;
                    d50Var4.b = qkbVar8.E0;
                    tg6Var4.e(j2, d50Var4);
                    hkbVar.d.J0.m();
                }
            }
            wg6Var3.c = qkbVar6;
            wg6Var3.c(sg6Var6);
            xm8 xm8Var5 = wg6Var3.a;
            if (xm8Var5 == null || !xm8Var5.f()) {
                wg6Var3.a = we3.b().h(wg6Var3);
            }
            ug6 ug6Var = wg6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.N1;
            LaunchActivity launchActivity2 = wg6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.d1.remove(ug6Var);
                }
                wg6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.d1.add(ug6Var);
                }
            }
            wg6Var3.a.e();
            qkb qkbVar72 = hkbVar.d;
            qkbVar72.J0 = d50Var2;
            d50Var2.a = false;
            d50Var2.e = qkbVar72.C0;
            d50Var2.f = qkbVar72.H0.getVideoTextureView();
            qkb qkbVar82 = hkbVar.d;
            d50 d50Var42 = qkbVar82.J0;
            tg6 tg6Var42 = qkbVar82.H0;
            tg6Var42.getClass();
            d50Var42.d = null;
            d50Var42.b = qkbVar82.E0;
            tg6Var42.e(j2, d50Var42);
            hkbVar.d.J0.m();
        }
        this.G0.invalidate();
    }

    public final void G0() {
        af8 af8Var = this.s1;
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
        MediaController.b0(f.toString(), getContext(), z ? 1 : 0, null, null, new ta(this, z, (byte) 4));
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
        if (uri == null || (storyItem = this.s1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        String uri2 = uri.toString();
        boolean z = true;
        if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
            try {
                str = uri2.split("/1/")[1];
                indexOf = str.indexOf("/ACTUAL");
            } catch (Exception e) {
                tg4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String V0 = nm.V0(parse);
                if (y21.b) {
                    if (V0 == null) {
                        String uri3 = parse.toString();
                        String o = MediaController.o(-1L, parse, "file");
                        if (o == null) {
                            O0();
                            return;
                        }
                        str2 = uri3;
                        V0 = o;
                        z = false;
                        if (z) {
                            vfa.S(getAccountInstance(), null, null, parse, null, null, this.f1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            vfa.S(getAccountInstance(), V0, str2, null, null, null, this.f1, null, null, storyItem, null, true, null, null);
                            return;
                        }
                    }
                    z = false;
                }
                str2 = V0;
                if (z) {
                }
            }
        }
        parse = uri;
        String V02 = nm.V0(parse);
        if (y21.b) {
        }
        str2 = V02;
        if (z) {
        }
    }

    public final void I0(long j, boolean z) {
        if (this.o1 != z) {
            this.o1 = z;
            sa9 sa9Var = this.d0;
            if (z) {
                if (this.n0.a && Build.VERSION.SDK_INT < 33) {
                    qkb qkbVar = ((hkb) this.u1).d;
                    qkbVar.o1 = true;
                    qkbVar.U();
                    bv6 bv6Var = this.z3;
                    nm.r(bv6Var);
                    nm.i3(bv6Var, 100L);
                }
                F0(j);
                X0();
                sa9Var.setAnimation(this.b1.u);
                this.o1 = true;
                this.S0.a.getImageReceiver().t0(true, true);
                af8 af8Var = this.s1;
                if (af8Var.a != null) {
                    tg4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + af8Var.a.id + " " + af8Var.d());
                }
            } else {
                Z();
                sa9Var.a();
                this.P0 = null;
                this.p2 = false;
                this.s2.f(true, 0.0f);
                this.G0.invalidate();
                invalidate();
                a0();
                qkb qkbVar2 = ((hkb) this.u1).d;
                qkbVar2.L0 = false;
                qkbVar2.U();
            }
            this.I0.R(this.o1 ? 3 : 2);
            this.J0.R(this.o1 ? 2 : 0);
            this.K0.R(this.o1 ? 2 : 0);
            if (this.g1 || this.h1) {
                deb debVar = this.w1;
                long j2 = this.f1;
                boolean z2 = this.o1;
                xo6 xo6Var = debVar.m;
                fgf fgfVar = (fgf) xo6Var.f(j2);
                if (fgfVar == null) {
                    fgfVar = new fgf(debVar.a, j2, debVar);
                    xo6Var.k(j2, fgfVar);
                }
                fgfVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.f1 != j) {
            af8 af8Var = this.s1;
            af8Var.b = null;
            af8Var.a = null;
        }
        this.f1 = j;
        this.d1 = null;
        Y(i);
        nic nicVar = this.n0.T0;
        deb debVar = this.w1;
        boolean z = true;
        if (nicVar != null) {
            debVar.U(nicVar, true);
            return;
        }
        nic x = debVar.x(j);
        if (x == null) {
            x = debVar.y(j);
        } else {
            z = false;
        }
        debVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.p3 && this.q3 == z2) {
            return;
        }
        this.p3 = j;
        this.q3 = z2;
        ye8 ye8Var = this.S0;
        if (j < 0) {
            tub O0 = gj7.w1(this.g2).O0(Long.valueOf(-j));
            eh0 eh0Var = ye8Var.b;
            eh0 eh0Var2 = ye8Var.b;
            eh0Var.l(nm.E2(O0 == null ? "" : O0.title), false);
            if (O0 == null || !O0.verified) {
                eh0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(yv7.d4);
            vo2 vo2Var = new vo2(mutate, null);
            vo2Var.x = true;
            int M = nm.M(16.0f);
            int M2 = nm.M(16.0f);
            vo2Var.h = M;
            vo2Var.n = M2;
            eh0Var2.i(vo2Var);
            return;
        }
        if (this.g1 && !z2) {
            ye8Var.b.l(ki6.M0(2131745197, null), false);
            ye8Var.b.i(null);
            return;
        }
        qzc b2 = gj7.w1(this.g2).b2(Long.valueOf(j));
        if (b2 == null || !b2.verified) {
            ye8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(yv7.d4);
            vo2 vo2Var2 = new vo2(mutate2, null);
            vo2Var2.x = true;
            int M3 = nm.M(16.0f);
            int M4 = nm.M(16.0f);
            vo2Var2.h = M3;
            vo2Var2.n = M4;
            ye8Var.b.i(vo2Var2);
        }
        if (b2 != null) {
            ye8Var.b.l(nz3.m(nm.E2(hx2.n(b2)), ye8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            ye8Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, jba jbaVar) {
        this.Q0 = f;
        this.e3 = 1.0f / f2;
        if (this.P0 != jbaVar) {
            this.P0 = jbaVar;
            if (jbaVar != null) {
                ImageReceiver imageReceiver = jbaVar.a;
                if (imageReceiver.m() != null) {
                    Bitmap copy = imageReceiver.m().copy(Bitmap.Config.ARGB_8888, false);
                    tm tmVar = this.I0;
                    tmVar.g0 = null;
                    tmVar.d1.setShader(null);
                    tmVar.s0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        af8 af8Var = this.s1;
        if (af8Var.a != null) {
            qkb qkbVar = this.n0;
            if (qkbVar.f != null) {
                String b = af8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.N1.startActivityForResult(Intent.createChooser(intent, ki6.M0(2131744299, null)), 500);
                    return;
                }
                be8 be8Var = new be8(this, qkbVar.f.getContext(), b, b, gj7.w1(this.g2).r5() && (!(this.h1 || n6f.C(this.f1)) || pe2.t0(this.h1 ? gj7.w1(this.g2).O0(Long.valueOf(-this.f1)) : null)), new gw0(this.f0, (byte) 5));
                this.D2 = be8Var;
                be8Var.c2 = true;
                TL_stories.StoryItem storyItem = af8Var.a;
                storyItem.dialogId = this.f1;
                be8Var.z2 = storyItem;
                be8Var.m2 = new f98((Object) this, (byte) 2);
                ((hkb) this.u1).h(be8Var);
            }
        }
    }

    public final void O0() {
        ie8 ie8Var = this.G0;
        x73 x73Var = this.f0;
        new u41(ie8Var, x73Var).t(ki6.M0(2131743282, null), x73Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = ki6.M0(R.string.AppName, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        zeVar.X = ki6.M0(2131746782, null);
        ((hkb) this.u1).h(zeVar);
    }

    public final void Q0(boolean z) {
        if (this.W2 != z) {
            af8 af8Var = this.s1;
            if (af8Var.a != null) {
                this.W2 = z;
                byte b = 0;
                if (z) {
                    this.V2.setVisibility(0);
                }
                this.V2.setStoryItem(af8Var.a);
                qkb qkbVar = ((hkb) this.u1).d;
                qkbVar.s1 = z;
                qkbVar.U();
                if (!z) {
                    if (this.V2.getReactionsWindow() != null) {
                        this.V2.getReactionsWindow().e();
                    }
                    this.V2.animate().alpha(0.0f).setDuration(150L).setListener(new td8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X2, z ? 1.0f : 0.0f);
                this.V2.setTransitionProgress(this.X2);
                ofFloat.addUpdateListener(new md8(this, (byte) 1));
                ofFloat.addListener(new sd8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(h63.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.k0 == null) {
            ym5 ym5Var = new ym5(getContext(), 1);
            ym5Var.p(1.0f, -56.0f);
            this.k0 = ym5Var;
            ym5Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
            this.G0.addView(this.k0, nqh.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.k0.v(ki6.M0(z ? 2131744057 : 2131743907, null));
        this.k0.y();
    }

    public final void S0() {
        if (this.k1) {
            return;
        }
        byte b = 1;
        if (this.i1) {
            if (this.m3 != null && this.n3 != null) {
                gb6.j1(new hw0(this, (byte) 9), this.m3, this.n3, this.f1, true);
                return;
            }
            qkb qkbVar = this.n0;
            if (qkbVar != null) {
                qkbVar.n1 = true;
                qkbVar.U();
            }
            gj7.w1(this.g2).I0().a(this.f1, new pd8(this, b));
            return;
        }
        vd8 vd8Var = this.F1;
        int i = -this.V0;
        this.V0 = i;
        nm.F3(i, vd8Var, null);
        oy0.H.a();
        String r = this.f1 >= 0 ? n6f.r(gj7.w1(this.g2).b2(Long.valueOf(this.f1))) : "";
        boolean T3 = gj7.w1(this.g2).T3();
        x73 x73Var = this.f0;
        ie8 ie8Var = this.G0;
        (T3 ? new u41(ie8Var, x73Var).Q(R.raw.star_premium_2, 36, nm.X2(ki6.a0(null, null, 2131743207, r))) : new u41(ie8Var, x73Var).K(R.raw.star_premium_2, nm.X2(ki6.a0(null, null, 2131743207, r)), ki6.M0(2131743208, null), new id8(this, (byte) 11))).j();
    }

    public final boolean T0(boolean z) {
        if (this.n0.U0) {
            z = !z;
        }
        int i = this.n1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.n1++;
                W0(false);
                return true;
            }
        } else if (i > 0) {
            this.n1 = i - 1;
            W0(false);
            return true;
        }
        return false;
    }

    public final void U(boolean z) {
        bf8 currentPeerView;
        s sVar = this.n2;
        if (sVar != null) {
            sVar.l(false);
        }
        long j = this.f1;
        TL_stories.StoryItem storyItem = this.s1.a;
        qkb qkbVar = this.n0;
        qkbVar.getClass();
        if (j != 0 && storyItem != null) {
            qkb.H1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.M2 = true;
        gkb gkbVar = qkbVar.r0;
        if (gkbVar != null && (currentPeerView = gkbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            n41 J = new u41(this.G0, this.f0).J(R.raw.forward, ki6.M0(2131748122, null), ki6.M0(2131742998, null), 5000, false, new id8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        gj7.w1(this.g2).s0(this.f1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        tub tubVar;
        int i = this.g2;
        if (j > 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
            str = b2.first_name;
            z = b2.stories_hidden;
            tubVar = b2;
        } else {
            tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
            str = O0.title;
            z = O0.stories_hidden;
            tubVar = O0;
        }
        nm.i3(new mu0(this, gj7.w1(this.g2), j, !z, str, tubVar), 200L);
    }

    public final void V() {
        heb hebVar = this.i0;
        hebVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new bm(hebVar, (byte) 1)).setDuration(150L).start();
        int M = nm.M(8.0f);
        heb hebVar2 = new heb(getContext(), this.b1);
        this.i0 = hebVar2;
        hebVar2.setPadding(M, M, M, M);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.8f);
        this.i0.setScaleY(0.8f);
        this.i0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.h0.addView(this.i0, nqh.e(40, 40, 3));
        this.U2 = false;
    }

    public final void V0() {
        if (gj7.w1(this.g2).r5()) {
            File f = this.s1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            be8 be8Var = this.D2;
            if (be8Var != null) {
                be8Var.dismiss();
            }
            nm.i3(new id8(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.G3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H3, z ? 1.0f : 0.0f);
        this.G3 = ofFloat;
        ofFloat.addUpdateListener(new md8(this, (byte) 2));
        this.G3.addListener(new sd8(this, z, (byte) 1));
        this.G3.setDuration(420L);
        this.G3.setInterpolator(h63.h);
        this.G3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, yye.D0()))) goto L413;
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
        ceb cebVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        nkb nkbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        ceb cebVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        kgb kgbVar;
        kgb kgbVar2;
        qkb qkbVar;
        boolean z7;
        vd8 vd8Var;
        ceb cebVar3;
        n41 n41Var;
        TL_stories.StoryItem storyItem5;
        ceb cebVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        sg6 sg6Var;
        TLRPC.MessageMedia messageMedia2;
        ym5 ym5Var;
        ym5 ym5Var2;
        wdb wdbVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        af8 af8Var;
        xe8 xe8Var;
        boolean z8;
        LinearLayout linearLayout;
        vd8 vd8Var2;
        byte b3;
        vd8 vd8Var3;
        z02 z02Var;
        yo2 yo2Var;
        kq7 kq7Var;
        af8 af8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        ceb cebVar5;
        ceb cebVar6;
        ym5 ym5Var3;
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
        sg6 sg6Var2;
        boolean z12;
        qkb qkbVar2;
        sg6 sg6Var3;
        String str;
        sg6 sg6Var4;
        int i6;
        a1c a1cVar;
        BitmapDrawable bitmapDrawable;
        ceb cebVar7;
        TLRPC.MessageMedia messageMedia3;
        wdb wdbVar2;
        if (this.Z0.isEmpty() && this.a1.isEmpty()) {
            return;
        }
        this.z2 = true;
        af8 af8Var4 = this.s1;
        TL_stories.StoryItem storyItem12 = af8Var4.a;
        ceb cebVar8 = af8Var4.b;
        String s = teb.s();
        this.D0 = false;
        this.G2 = false;
        int i7 = this.n1;
        boolean z13 = this.x1;
        boolean z14 = this.y1;
        boolean z15 = this.z1;
        qkb qkbVar3 = this.n0;
        if (qkbVar3 == null || (wdbVar2 = qkbVar3.R0) == null || wdbVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.Z0.size()) ? null : (TL_stories.StoryItem) this.Z0.get(i7);
            int size = i7 - this.Z0.size();
            cebVar = (size < 0 || size >= this.a1.size()) ? null : (ceb) this.a1.get(size);
        } else {
            cebVar = (i7 < 0 || i7 >= this.a1.size()) ? null : (ceb) this.a1.get(i7);
            int size2 = i7 - this.a1.size();
            storyItem = (size2 < 0 || size2 >= this.Z0.size()) ? null : (TL_stories.StoryItem) this.Z0.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.s1.c = null;
        if (cebVar != null) {
            this.y1 = false;
            boolean z16 = cebVar.M;
            this.z1 = z16;
            this.x1 = !z16;
            tm tmVar = this.I0;
            tmVar.E0 = false;
            tmVar.v1 = (short) 150;
            Bitmap bitmap = cebVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (cebVar.s || cebVar.L) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                cebVar7 = cebVar;
                this.I0.W(null, null, yt5.g(cebVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                cebVar7 = cebVar;
                this.I0.W(null, null, yt5.g(cebVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            af8 af8Var5 = this.s1;
            af8Var5.b = cebVar7;
            af8Var5.j = null;
            af8Var5.i = null;
            af8Var5.a = null;
            af8Var5.d = false;
            af8Var5.e = af8Var5.j();
            TL_stories.StoryItem storyItem14 = af8Var5.a;
            af8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.N0.d(null, chb.a(cebVar7.c), this.O0);
            this.y2 = false;
            this.x2 = false;
            this.w2 = false;
        } else {
            i = i7;
            z2 = z13;
            z3 = z14;
            z4 = z15;
            this.x1 = false;
            this.y1 = false;
            this.z1 = false;
            if (storyItem13 == null) {
                qkb qkbVar4 = this.n0;
                if (qkbVar4 != null) {
                    qkbVar4.o(true);
                    return;
                }
                return;
            }
            ceb s2 = this.w1.s(this.f1, storyItem13);
            if (s2 != null) {
                this.y1 = true;
                tm tmVar2 = this.I0;
                tmVar2.E0 = false;
                tmVar2.v1 = this.M0 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    cebVar2 = s2;
                    tmVar2.X(null, null, yt5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    cebVar2 = s2;
                    tmVar2.X(null, null, yt5.g(str2), s, null, 0L, null, null, 0);
                }
                af8 af8Var6 = this.s1;
                af8Var6.b = cebVar2;
                af8Var6.j = null;
                af8Var6.i = null;
                af8Var6.a = null;
                af8Var6.d = false;
                af8Var6.e = af8Var6.j();
                TL_stories.StoryItem storyItem15 = af8Var6.a;
                af8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.N0.d(null, chb.a(cebVar2.c), this.O0);
                this.s1.c = storyItem13;
                this.y2 = false;
                this.x2 = false;
                this.w2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && xa7.X4(ojd.a(messageMedia4));
                storyItem13.dialogId = this.f1;
                tm tmVar3 = this.I0;
                tmVar3.E0 = z3;
                tmVar3.v1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.G2 = true;
                    gj7.w1(this.g2).S1().o(storyItem13.id, this.f1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? xt5.i(ojd.a(messageMedia6).thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (xt5.z().F(yt5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.I0.W(null, null, yt5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.I0.W(null, null, yt5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? xt5.i(photo.sizes) : null;
                            tm tmVar4 = this.I0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                tmVar4.X(yt5.g(str4), s, yt5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                tmVar4.X(yt5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        qkb qkbVar5 = this.n0;
                        Drawable s3 = ((qkbVar5.R0 != null || qkbVar5.Q0) && (nkbVar = qkbVar5.w0) != null && (imageReceiver = nkbVar.c) != null && nkbVar.o == storyItem13.id) ? imageReceiver.s() : null;
                        storyItem13.dialogId = this.f1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize w = og4.w(1000, ojd.a(messageMedia7).thumbs);
                            if (s3 == null) {
                                s3 = xt5.i(ojd.a(storyItem13.media).thumbs);
                            }
                            this.I0.W(null, null, yt5.b(deb.B(this.g2, storyItem13)), s.concat("_pframe"), yt5.c(w, ojd.a(storyItem13.media)), s, s3, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.I0.f();
                            } else {
                                if (s3 == null) {
                                    s3 = xt5.i(arrayList);
                                }
                                TLRPC.PhotoSize w2 = og4.w(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                og4.w(800, photo2.sizes);
                                tm tmVar5 = this.I0;
                                yt5 i10 = yt5.i(w2, photo2);
                                z6 = z5;
                                tmVar5.W(null, null, i10, s, null, null, s3, 0L, null, storyItem13, 0);
                            }
                        }
                    }
                    z6 = z5;
                }
                storyItem13.dialogId = this.f1;
                this.N0.c(z ? null : storyItem13, this.O0);
                this.s1.k(storyItem13);
                boolean z19 = (this.G2 || (storyItem3 = this.s1.a) == null || (storyItem3 instanceof TL_stories.TL_storyItemDeleted) || (storyItem3 instanceof TL_stories.TL_storyItemSkipped)) ? false : true;
                this.y2 = z19;
                this.w2 = z19;
                if (z19) {
                    z19 = this.s1.a() && this.s1.a.isPublic;
                    this.w2 = z19;
                }
                if (z19) {
                    TL_stories.StoryItem storyItem16 = this.s1.a;
                    z19 = storyItem16.pinned || !teb.w(this.g2, storyItem16);
                    this.w2 = z19;
                }
                this.x2 = z19;
                if (z19 && this.h1) {
                    tub O0 = gj7.w1(this.g2).O0(Long.valueOf(-this.f1));
                    this.x2 = O0 != null && pe2.t0(O0);
                }
                if (this.y2) {
                    boolean z20 = this.h1;
                    int i11 = this.g2;
                    if (z20) {
                        tub O02 = gj7.w1(i11).O0(Long.valueOf(-this.f1));
                        this.y2 = (O02 == null || pe2.K(O02, false) == null) ? false : true;
                    } else {
                        qzc b22 = gj7.w1(i11).b2(Long.valueOf(this.f1));
                        this.y2 = (b22 == null || n6f.p(b22) == null || !this.s1.a.isPublic) ? false : true;
                    }
                }
                xx7.o0.b(new ox7(xx7.n(this.g2), this.f1, storyItem13.id, (byte) 1));
                storyItem4 = this.s1.a;
                if (storyItem4 != null && !z) {
                    this.n0.S0 = storyItem4.id;
                }
                this.n0.r0.A();
                this.C2 = true;
                if (!this.g1 || this.h1) {
                    c1(false);
                }
                af8 af8Var7 = this.s1;
                TL_stories.StoryItem storyItem17 = af8Var7.a;
                ceb cebVar9 = af8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (cebVar9 == null || (kgbVar = cebVar9.c) == null) ? 0 : kgbVar.f) == (storyItem12 == null ? storyItem12.id : (cebVar8 == null || (kgbVar2 = cebVar8.c) == null) ? 0 : kgbVar2.f) && (cebVar8 == null || storyItem17 == null || !TextUtils.equals(cebVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.y1 == z6 && this.x1 == z2 && this.z1 == z4)) ? false : true;
                qkbVar = this.n0;
                if (qkbVar != null && (sg6Var4 = qkbVar.E0) != null) {
                    i6 = this.t3;
                    a1cVar = sg6Var4.s;
                    if (i6 != Math.max(1, a1cVar != null ? 0 : a1cVar.participants_count)) {
                        z7 = true;
                        if ((cebVar8 != null || (str = cebVar8.e) == null || !str.equals(this.s1.c())) && (storyItem12 == null || (storyItem5 = this.s1.a) == null || storyItem12.id != storyItem5.id)) {
                            vd8Var = this.F1;
                            if (vd8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(vd8Var.getEditField().getText())) {
                                    qkb qkbVar6 = this.n0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.F1.getEditField().getText();
                                    qkbVar6.getClass();
                                    qkb.N(j2, storyItem12, text);
                                }
                                nx3 editField = this.F1.getEditField();
                                qkb qkbVar7 = this.n0;
                                long j3 = this.f1;
                                TL_stories.StoryItem storyItem18 = this.s1.a;
                                qkbVar7.getClass();
                                editField.setText(qkb.y(j3, storyItem18));
                                boolean z23 = this.s1.f;
                                vd8 vd8Var4 = this.F1;
                                if (z23) {
                                    vd8Var4.M1(false, false, false);
                                } else {
                                    vd8Var4.M1(true, true, false);
                                }
                            }
                            if (this.s1.f) {
                                z0();
                            }
                            this.O0.c();
                            this.A0 = 0L;
                            this.C0 = false;
                            cebVar3 = this.s1.b;
                            if (cebVar3 != null) {
                                ua9 ua9Var = this.S0.d;
                                if (ua9Var != null) {
                                    ua9Var.e(false, cebVar3.h);
                                }
                                this.S0.a.invalidate();
                            } else if (!z22) {
                                this.S0.h = 0.0f;
                            }
                            ie8 ie8Var = this.G0;
                            n41Var = n41.x;
                            if (n41Var != null && n41Var.h == ie8Var) {
                                n41Var.b();
                            }
                            this.o0.J();
                            a0();
                            z7 = true;
                        }
                        if (!z7 || (cebVar8 != null && this.s1.b == null)) {
                            this.S0.setOnSubtitleClick(null);
                            this.t3 = 0;
                            L0(this.f1, false, this.s1.f);
                            cebVar4 = this.s1.b;
                            if (cebVar4 != null) {
                                charSequence2 = cebVar4.M ? ki6.L0(2131750767) : teb.u(this.S0.c[0], this.y1);
                            } else {
                                boolean u0 = u0();
                                af8 af8Var8 = this.s1;
                                if (u0) {
                                    TL_stories.StoryItem storyItem19 = af8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = ki6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = ki6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        qkb qkbVar8 = this.n0;
                                        if (qkbVar8 != null && (wdbVar = qkbVar8.R0) != null && (storyItem7 = this.s1.a) != null && wdbVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new so2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.S0.b(charSequence, z22);
                                    }
                                    ym5Var = this.j0;
                                    if (ym5Var != null) {
                                        ym5Var.f(false);
                                    }
                                    ym5Var2 = this.k0;
                                    if (ym5Var2 != null) {
                                        ym5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = af8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.L0(2131748464));
                                        spannableStringBuilder.setSpan(new ag6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        qkb qkbVar9 = this.n0;
                                        if (qkbVar9 == null || (sg6Var = qkbVar9.E0) == null) {
                                            i2 = 1;
                                        } else {
                                            a1c a1cVar2 = sg6Var.s;
                                            i2 = 1;
                                            this.t3 = Math.max(1, a1cVar2 == null ? 0 : a1cVar2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) ki6.I(Math.max(i2, this.t3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = ki6.L0(2131752587);
                                    } else {
                                        b2 = 2;
                                        if (af8Var8.g() != null) {
                                            bfb g = this.s1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new so2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                fe0 fe0Var = new fe0(15.0f, this.g2, this.S0.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(fe0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.g2;
                                                if (longValue > 0) {
                                                    qzc b23 = gj7.w1(i12).b2(g.b);
                                                    fe0Var.e(b23);
                                                    spannableStringBuilder2.append((CharSequence) n6f.r(b23));
                                                } else {
                                                    tub O03 = gj7.w1(i12).O0(Long.valueOf(-g.b.longValue()));
                                                    fe0Var.b(O03);
                                                    if (O03 != null) {
                                                        spannableStringBuilder2.append((CharSequence) O03.title);
                                                    }
                                                }
                                            } else {
                                                String str5 = this.s1.a.fwd_from.from_name;
                                                if (str5 != null) {
                                                    spannableStringBuilder2.append((CharSequence) str5);
                                                }
                                            }
                                            this.S0.setOnSubtitleClick(new vy5(this, g, (byte) 21));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            ct3 ct3Var = new ct3();
                                            ct3Var.b = nm.M(1.5f);
                                            ct3Var.c = 5.0f;
                                            spannableString4.setSpan(ct3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) ki6.P(this.s1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.i1 || (storyItem6 = this.s1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = ki6.X(this.s1.a.date);
                                                String str6 = X;
                                                if (this.s1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    ct3 ct3Var2 = new ct3();
                                                    ct3Var2.b = nm.M(1.5f);
                                                    ct3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(ct3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) ki6.L0(2131751133));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                fe0 fe0Var2 = new fe0(15.0f, this.g2, this.S0.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(fe0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = fj3.n(this.s1.a.from_id);
                                                int i13 = this.g2;
                                                if (n > 0) {
                                                    qzc b24 = gj7.w1(i13).b2(Long.valueOf(n));
                                                    fe0Var2.e(b24);
                                                    spannableStringBuilder3.append((CharSequence) n6f.r(b24));
                                                } else {
                                                    tub O04 = gj7.w1(i13).O0(Long.valueOf(-n));
                                                    fe0Var2.b(O04);
                                                    if (O04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) O04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.S0.setOnSubtitleClick(new l00(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                ct3 ct3Var3 = new ct3();
                                                ct3Var3.b = nm.M(1.5f);
                                                ct3Var3.c = 5.0f;
                                                spannableString6.setSpan(ct3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) ki6.P(this.s1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    ym5Var = this.j0;
                                    if (ym5Var != null) {
                                    }
                                    ym5Var2 = this.k0;
                                    if (ym5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            ym5Var = this.j0;
                            if (ym5Var != null) {
                            }
                            ym5Var2 = this.k0;
                            if (ym5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        af8 af8Var9 = this.s1;
                        storyItem8 = af8Var9.a;
                        if (storyItem12 == storyItem8 && cebVar8 == af8Var9.b) {
                        }
                        this.s1.l();
                        af8Var = this.s1;
                        if ((!af8Var.g || storyItem12 != af8Var.a) && (xe8Var = this.u1) != null) {
                            qkb qkbVar10 = ((hkb) xe8Var).d;
                            qkbVar10.c1 = false;
                            qkbVar10.U();
                        }
                        af8 af8Var10 = this.s1;
                        z8 = (af8Var10.f || (qkbVar2 = this.n0) == null || (sg6Var3 = qkbVar2.E0) == null || !af8Var10.i(sg6Var3.j()) || !this.n0.E0.e()) ? false : true;
                        if (z8 != this.k1) {
                            this.k1 = z8;
                            if (z8) {
                                j0();
                            }
                            if (this.K1 != null && (this.j1 || this.k1)) {
                                Y0();
                            }
                            vd8 vd8Var5 = this.F1;
                            if (vd8Var5 != null) {
                                vd8Var5.setEnabled((!this.j1 || this.s1.f) && !this.k1);
                                z12 = true;
                                this.F1.O2(true);
                            } else {
                                z12 = true;
                            }
                            b0(z12);
                        }
                        linearLayout = this.K1;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(((!this.j1 || this.s1.f) && !this.k1) ? 8 : 0);
                        }
                        if (this.G2) {
                            n0();
                            k0();
                            this.E2.setVisibility(0);
                            this.F2.setVisibility(0);
                            this.y2 = false;
                            this.x2 = false;
                            this.w2 = false;
                            vd8 vd8Var6 = this.F1;
                            if (vd8Var6 != null) {
                                vd8Var6.setVisibility(8);
                            }
                            de8 de8Var = this.A1;
                            if (de8Var != null) {
                                de8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.s0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            tub O05 = this.f1 < j ? gj7.w1(this.g2).O0(Long.valueOf(-this.f1)) : null;
                            if (this.s1.f) {
                                if (this.F1 == null) {
                                    f0();
                                }
                                e0();
                                i0();
                                h0();
                                b3 = 0;
                                this.F1.setVisibility(0);
                            } else {
                                if ((n6f.C(this.f1) || u0()) && (vd8Var2 = this.F1) != null) {
                                    vd8Var2.setVisibility(8);
                                } else if (!this.g1 && ((!this.h1 || (this.i1 && (pe2.q(O05) || pe2.s0(O05)))) && (vd8Var3 = this.F1) != null)) {
                                    b3 = 0;
                                    vd8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            vd8 vd8Var7 = this.F1;
                            if (vd8Var7 != null) {
                                vd8Var7.setOnSendButtonLongClick(this.s1.f ? new ld8(this, b3) : null);
                                vd8 vd8Var8 = this.F1;
                                boolean z24 = this.s1.f;
                                p0(true);
                                vd8Var8.a2(z24);
                                this.F1.h2(this.s1.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                            }
                            if (this.j1 && this.K1 == null) {
                                j0();
                            }
                            if (this.K1 != null) {
                                if (this.j1 || this.k1) {
                                    Y0();
                                }
                                this.K1.setVisibility(((!this.j1 || this.s1.f) && !this.k1) ? 8 : 0);
                            }
                            vd8 vd8Var9 = this.F1;
                            if (vd8Var9 != null) {
                                vd8Var9.setEnabled((!this.j1 || this.s1.f) && !this.k1);
                            }
                            de8 de8Var2 = this.A1;
                            if (de8Var2 != null) {
                                de8Var2.setVisibility((!this.g1 || this.s1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.E2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (n6f.C(this.f1)) {
                                k0();
                                this.F2.setVisibility(0);
                            } else {
                                l77 l77Var = this.F2;
                                if (l77Var != null) {
                                    l77Var.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.s0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(u0() ? 8 : 0);
                            }
                        }
                        z02Var = this.G1;
                        if (z02Var != null) {
                            vd8 vd8Var10 = this.F1;
                            z02Var.setVisibility((vd8Var10 == null || vd8Var10.getVisibility() != 0 || this.s1.f) ? 8 : 0);
                        }
                        yo2Var = this.B1;
                        if (yo2Var != null) {
                            yo2Var.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.B1.a(this.p0.j0, false);
                            this.B1.setCount(this.p0.getUnreadMessagesCount());
                        }
                        kq7Var = this.E1;
                        if (kq7Var != null) {
                            if (!this.G2) {
                                af8 af8Var11 = this.s1;
                                if (af8Var11.f && (sg6Var2 = sg6.Q) != null && af8Var11.i(sg6Var2.j())) {
                                    i5 = 0;
                                    kq7Var.setVisibility(i5);
                                    kq7 kq7Var2 = this.E1;
                                    sg6 sg6Var5 = sg6.Q;
                                    kq7Var2.b(sg6Var5 == null && sg6Var5.r(), true);
                                    kq7 kq7Var3 = this.E1;
                                    sg6 sg6Var6 = sg6.Q;
                                    kq7Var3.a(sg6Var6 != null || sg6Var6.J, true);
                                }
                            }
                            i5 = 8;
                            kq7Var.setVisibility(i5);
                            kq7 kq7Var22 = this.E1;
                            sg6 sg6Var52 = sg6.Q;
                            kq7Var22.b(sg6Var52 == null && sg6Var52.r(), true);
                            kq7 kq7Var32 = this.E1;
                            sg6 sg6Var62 = sg6.Q;
                            kq7Var32.a(sg6Var62 != null || sg6Var62.J, true);
                        }
                        if (this.D1 != null) {
                            this.C1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.D1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.D1.getLayoutParams();
                            kq7 kq7Var4 = this.E1;
                            int M = nm.M((kq7Var4 == null || kq7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.D1.setLayoutParams(layoutParams);
                            }
                        }
                        af8Var2 = this.s1;
                        if (!af8Var2.f || ((af8Var2.h == null && af8Var2.g() == null && this.s1.e() == null) || this.G2)) {
                            if (this.o1) {
                                qkb qkbVar11 = ((hkb) this.u1).d;
                                qkbVar11.O0 = false;
                                qkbVar11.U();
                                xe8 xe8Var2 = this.u1;
                                this.N2 = false;
                                ((hkb) xe8Var2).e();
                            }
                            this.o0.setVisibility(8);
                        } else {
                            ffb ffbVar = this.o0.e0;
                            af8 af8Var12 = this.s1;
                            CharSequence charSequence3 = af8Var12.h;
                            bfb g2 = af8Var12.g();
                            bfb e = this.s1.e();
                            if (this.n0.c1) {
                                af8 af8Var13 = this.s1;
                                if (!af8Var13.g && (storyItem11 = af8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    ffbVar.b(charSequence3, g2, e, z11, storyItem12 != this.s1.a);
                                    this.o0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            ffbVar.b(charSequence3, g2, e, z11, storyItem12 != this.s1.a);
                            this.o0.setVisibility(0);
                        }
                        storyItem9 = this.s1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.p0.q(this.f1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.p0.p(false, false);
                                    this.o3 = j;
                                    vd8 vd8Var11 = this.F1;
                                    if (vd8Var11 != null) {
                                        vd8Var11.Q(true);
                                        this.F1.Q2();
                                        b0(true);
                                    }
                                }
                                this.p0.setVisibility(0);
                                this.G0.invalidate();
                                if (this.u1 != null && w0()) {
                                    ((hkb) this.u1).a(this.n1, this.f1);
                                }
                                z9 = this.h1;
                                ImageView imageView3 = this.r0;
                                boolean z25 = this.w2;
                                if (z9) {
                                    if (z25 && !this.s1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    de8 de8Var3 = this.t0;
                                    if (de8Var3 != null) {
                                        de8Var3.setVisibility(8);
                                    }
                                    this.h0.setVisibility((this.g1 || this.s1.f) ? 8 : 0);
                                    this.h0.getLayoutParams().width = nm.M(40.0f);
                                } else {
                                    if (z25 && !this.s1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    de8 de8Var4 = this.t0;
                                    if (de8Var4 != null) {
                                        de8Var4.setVisibility((!this.x2 || this.s1.f) ? 8 : 0);
                                    }
                                    this.h0.setVisibility((this.z1 || this.s1.f) ? 8 : 0);
                                }
                                this.h0.requestLayout();
                                this.n0.h1.append(this.f1, i);
                                if (this.o1) {
                                    F0(0L);
                                    X0();
                                    this.I0.b();
                                }
                                this.p0.setLivePlayer(this.n0.E0);
                                this.p1 = 0;
                                if (this.n0.R0 != null && (storyItem10 = this.s1.a) != null) {
                                    int i14 = storyItem10.id;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < this.n0.R0.i.size()) {
                                            xa7 xa7Var = (xa7) this.n0.R0.i.get(i4);
                                            if (xa7Var != null && xa7Var.j1() == i14) {
                                                this.p1 = i4;
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                int i15 = this.n1;
                                this.q1 = i15;
                                int i16 = this.e1;
                                this.r1 = i16;
                                if (this.n0.U0) {
                                    this.q1 = (i16 - 1) - i15;
                                }
                                z10 = this.s1.e;
                                a6 a6Var = this.c0;
                                if (z10) {
                                    a6Var.setVisibility(8);
                                } else {
                                    a6Var.setVisibility(0);
                                    this.I2 = this.s1.h() ? 1.0f : 0.5f;
                                    boolean h = this.s1.h();
                                    sa9 sa9Var = this.d0;
                                    if (h) {
                                        sa9Var.setVisibility(0);
                                        this.e0.setVisibility(8);
                                        a6 a6Var2 = this.c0;
                                        this.n0.getClass();
                                        a6Var2.setContentDescription(ki6.L0(!qkb.G1 ? 2131747948 : 2131743298));
                                    } else {
                                        sa9Var.setVisibility(8);
                                        this.e0.setVisibility(0);
                                        this.c0.setContentDescription(ki6.L0(2131747720));
                                    }
                                    this.c0.setAlpha((1.0f - this.H3) * this.I2);
                                }
                                af8 af8Var14 = this.s1;
                                cebVar5 = af8Var14.b;
                                if (cebVar5 == null) {
                                    this.g0.a(this.g1, cebVar5, z21 && this.F3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = af8Var14.a;
                                    dib dibVar = this.g0;
                                    boolean z26 = this.g1;
                                    if (storyItem21 != null) {
                                        dibVar.b(z26, storyItem21, z21 && this.F3);
                                    } else {
                                        dibVar.b(z26, null, z21 && this.F3);
                                    }
                                }
                                this.F3 = false;
                                this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -nm.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.U2 = false;
                                    TL_stories.StoryItem storyItem22 = this.s1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.i0.setReaction(null);
                                    } else {
                                        this.i0.setReaction(id9.e(reaction));
                                    }
                                }
                                cebVar6 = this.s1.b;
                                if (cebVar6 == null && cebVar6.M) {
                                    g0();
                                    this.N1.set(this.s1.b.c.x);
                                    this.N1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.O1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.O1 = null;
                                    }
                                    lgb lgbVar = this.N1;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = lgbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(h63.h);
                                        this.O1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        lgbVar.setAlpha(1.0f);
                                    }
                                } else if (this.N1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.O1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.O1 = null;
                                    }
                                    if (z21 && this.N1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.N1.animate().alpha(0.0f).setDuration(180L).setInterpolator(h63.h).withEndAction(new id8(this, b2));
                                        this.O1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.N1.setAlpha(0.0f);
                                        this.N1.setVisibility(8);
                                    }
                                }
                                ze8 ze8Var = this.b1;
                                this.n0.getClass();
                                ze8Var.a(qkb.G1, false);
                                if (this.o1 && this.s1.a != null) {
                                    tg4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                                }
                                if (this.g1) {
                                    cca.d(this.g2, this.f1, this.s1.a);
                                }
                                eh0 eh0Var = this.S0.b;
                                wdb wdbVar3 = this.n0.R0;
                                eh0Var.setPadding(0, 0, (wdbVar3 != null || wdbVar3.g() == this.r1) ? 0 : nm.M(56.0f), 0);
                                gj7.w1(this.g2).o4.l(this.s1.a);
                                if (!z && !this.g1 && this.d3 == null && !fna.R && fna.S) {
                                    id8 id8Var = new id8(this, (byte) 3);
                                    this.d3 = id8Var;
                                    nm.i3(id8Var, 500L);
                                }
                                ym5Var3 = this.k0;
                                if ((ym5Var3 != null || !ym5Var3.c0) && this.s1.h()) {
                                    this.n0.getClass();
                                    if (qkb.G1) {
                                        i3 = 0;
                                        if (gj7.g1().getInt("taptostorysoundhint", 0) < 2) {
                                            nm.r(this.u3);
                                            nm.i3(this.u3, 250L);
                                        }
                                        imageView = this.a0;
                                        if (imageView != null) {
                                            imageView.setVisibility((!u0() || v0() || ((af8Var3 = this.s1) != null && af8Var3.e)) ? i3 : 8);
                                        }
                                        imageView2 = this.b0;
                                        if (imageView2 != null) {
                                            imageView2.setVisibility((!this.s1.f || this.g0.f) ? 8 : i3);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                i3 = 0;
                                imageView = this.a0;
                                if (imageView != null) {
                                }
                                imageView2 = this.b0;
                                if (imageView2 != null) {
                                }
                            }
                        }
                        this.p0.q(this.f1, null);
                        this.p0.setVisibility(8);
                        this.G0.invalidate();
                        if (this.u1 != null) {
                            ((hkb) this.u1).a(this.n1, this.f1);
                        }
                        z9 = this.h1;
                        ImageView imageView32 = this.r0;
                        boolean z252 = this.w2;
                        if (z9) {
                        }
                        this.h0.requestLayout();
                        this.n0.h1.append(this.f1, i);
                        if (this.o1) {
                        }
                        this.p0.setLivePlayer(this.n0.E0);
                        this.p1 = 0;
                        if (this.n0.R0 != null) {
                            int i142 = storyItem10.id;
                            i4 = 0;
                            while (true) {
                                if (i4 < this.n0.R0.i.size()) {
                                }
                                i4++;
                            }
                        }
                        int i152 = this.n1;
                        this.q1 = i152;
                        int i162 = this.e1;
                        this.r1 = i162;
                        if (this.n0.U0) {
                        }
                        z10 = this.s1.e;
                        a6 a6Var3 = this.c0;
                        if (z10) {
                        }
                        af8 af8Var142 = this.s1;
                        cebVar5 = af8Var142.b;
                        if (cebVar5 == null) {
                        }
                        this.F3 = false;
                        this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -nm.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        cebVar6 = this.s1.b;
                        if (cebVar6 == null) {
                        }
                        if (this.N1 != null) {
                        }
                        ze8 ze8Var2 = this.b1;
                        this.n0.getClass();
                        ze8Var2.a(qkb.G1, false);
                        if (this.o1) {
                            tg4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                        }
                        if (this.g1) {
                        }
                        eh0 eh0Var2 = this.S0.b;
                        wdb wdbVar32 = this.n0.R0;
                        eh0Var2.setPadding(0, 0, (wdbVar32 != null || wdbVar32.g() == this.r1) ? 0 : nm.M(56.0f), 0);
                        gj7.w1(this.g2).o4.l(this.s1.a);
                        if (!z) {
                            id8 id8Var2 = new id8(this, (byte) 3);
                            this.d3 = id8Var2;
                            nm.i3(id8Var2, 500L);
                        }
                        ym5Var3 = this.k0;
                        if (ym5Var3 != null) {
                        }
                        this.n0.getClass();
                        if (qkb.G1) {
                        }
                        i3 = 0;
                        imageView = this.a0;
                        if (imageView != null) {
                        }
                        imageView2 = this.b0;
                        if (imageView2 != null) {
                        }
                    }
                }
                z7 = false;
                if (cebVar8 != null) {
                }
                vd8Var = this.F1;
                if (vd8Var != null) {
                }
                if (this.s1.f) {
                }
                this.O0.c();
                this.A0 = 0L;
                this.C0 = false;
                cebVar3 = this.s1.b;
                if (cebVar3 != null) {
                }
                ie8 ie8Var2 = this.G0;
                n41Var = n41.x;
                if (n41Var != null) {
                    n41Var.b();
                }
                this.o0.J();
                a0();
                z7 = true;
                if (z7) {
                }
                this.S0.setOnSubtitleClick(null);
                this.t3 = 0;
                L0(this.f1, false, this.s1.f);
                cebVar4 = this.s1.b;
                if (cebVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                ym5Var = this.j0;
                if (ym5Var != null) {
                }
                ym5Var2 = this.k0;
                if (ym5Var2 != null) {
                }
                af8 af8Var92 = this.s1;
                storyItem8 = af8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.s1.l();
                af8Var = this.s1;
                if (!af8Var.g) {
                }
                qkb qkbVar102 = ((hkb) xe8Var).d;
                qkbVar102.c1 = false;
                qkbVar102.U();
                af8 af8Var102 = this.s1;
                if (af8Var102.f) {
                }
                if (z8 != this.k1) {
                }
                linearLayout = this.K1;
                if (linearLayout != null) {
                }
                if (this.G2) {
                }
                z02Var = this.G1;
                if (z02Var != null) {
                }
                yo2Var = this.B1;
                if (yo2Var != null) {
                }
                kq7Var = this.E1;
                if (kq7Var != null) {
                }
                if (this.D1 != null) {
                }
                af8Var2 = this.s1;
                if (af8Var2.f) {
                }
                if (this.o1) {
                }
                this.o0.setVisibility(8);
                storyItem9 = this.s1.a;
                if (storyItem9 != null) {
                }
                this.p0.q(this.f1, null);
                this.p0.setVisibility(8);
                this.G0.invalidate();
                if (this.u1 != null) {
                }
                z9 = this.h1;
                ImageView imageView322 = this.r0;
                boolean z2522 = this.w2;
                if (z9) {
                }
                this.h0.requestLayout();
                this.n0.h1.append(this.f1, i);
                if (this.o1) {
                }
                this.p0.setLivePlayer(this.n0.E0);
                this.p1 = 0;
                if (this.n0.R0 != null) {
                }
                int i1522 = this.n1;
                this.q1 = i1522;
                int i1622 = this.e1;
                this.r1 = i1622;
                if (this.n0.U0) {
                }
                z10 = this.s1.e;
                a6 a6Var32 = this.c0;
                if (z10) {
                }
                af8 af8Var1422 = this.s1;
                cebVar5 = af8Var1422.b;
                if (cebVar5 == null) {
                }
                this.F3 = false;
                this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -nm.M(44.0f) : 0.0f);
                if (z7) {
                }
                cebVar6 = this.s1.b;
                if (cebVar6 == null) {
                }
                if (this.N1 != null) {
                }
                ze8 ze8Var22 = this.b1;
                this.n0.getClass();
                ze8Var22.a(qkb.G1, false);
                if (this.o1) {
                }
                if (this.g1) {
                }
                eh0 eh0Var22 = this.S0.b;
                wdb wdbVar322 = this.n0.R0;
                eh0Var22.setPadding(0, 0, (wdbVar322 != null || wdbVar322.g() == this.r1) ? 0 : nm.M(56.0f), 0);
                gj7.w1(this.g2).o4.l(this.s1.a);
                if (!z) {
                }
                ym5Var3 = this.k0;
                if (ym5Var3 != null) {
                }
                this.n0.getClass();
                if (qkb.G1) {
                }
                i3 = 0;
                imageView = this.a0;
                if (imageView != null) {
                }
                imageView2 = this.b0;
                if (imageView2 != null) {
                }
            }
        }
        z6 = z3;
        storyItem4 = this.s1.a;
        if (storyItem4 != null) {
            this.n0.S0 = storyItem4.id;
        }
        this.n0.r0.A();
        this.C2 = true;
        if (!this.g1) {
        }
        c1(false);
        af8 af8Var72 = this.s1;
        TL_stories.StoryItem storyItem172 = af8Var72.a;
        ceb cebVar92 = af8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (cebVar92 == null || (kgbVar = cebVar92.c) == null) ? 0 : kgbVar.f) == (storyItem12 == null ? storyItem12.id : (cebVar8 == null || (kgbVar2 = cebVar8.c) == null) ? 0 : kgbVar2.f)) {
        }
        if (z21) {
        }
        qkbVar = this.n0;
        if (qkbVar != null) {
            i6 = this.t3;
            a1cVar = sg6Var4.s;
            if (i6 != Math.max(1, a1cVar != null ? 0 : a1cVar.participants_count)) {
            }
        }
        z7 = false;
        if (cebVar8 != null) {
        }
        vd8Var = this.F1;
        if (vd8Var != null) {
        }
        if (this.s1.f) {
        }
        this.O0.c();
        this.A0 = 0L;
        this.C0 = false;
        cebVar3 = this.s1.b;
        if (cebVar3 != null) {
        }
        ie8 ie8Var22 = this.G0;
        n41Var = n41.x;
        if (n41Var != null) {
        }
        this.o0.J();
        a0();
        z7 = true;
        if (z7) {
        }
        this.S0.setOnSubtitleClick(null);
        this.t3 = 0;
        L0(this.f1, false, this.s1.f);
        cebVar4 = this.s1.b;
        if (cebVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        ym5Var = this.j0;
        if (ym5Var != null) {
        }
        ym5Var2 = this.k0;
        if (ym5Var2 != null) {
        }
        af8 af8Var922 = this.s1;
        storyItem8 = af8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.s1.l();
        af8Var = this.s1;
        if (!af8Var.g) {
        }
        qkb qkbVar1022 = ((hkb) xe8Var).d;
        qkbVar1022.c1 = false;
        qkbVar1022.U();
        af8 af8Var1022 = this.s1;
        if (af8Var1022.f) {
        }
        if (z8 != this.k1) {
        }
        linearLayout = this.K1;
        if (linearLayout != null) {
        }
        if (this.G2) {
        }
        z02Var = this.G1;
        if (z02Var != null) {
        }
        yo2Var = this.B1;
        if (yo2Var != null) {
        }
        kq7Var = this.E1;
        if (kq7Var != null) {
        }
        if (this.D1 != null) {
        }
        af8Var2 = this.s1;
        if (af8Var2.f) {
        }
        if (this.o1) {
        }
        this.o0.setVisibility(8);
        storyItem9 = this.s1.a;
        if (storyItem9 != null) {
        }
        this.p0.q(this.f1, null);
        this.p0.setVisibility(8);
        this.G0.invalidate();
        if (this.u1 != null) {
        }
        z9 = this.h1;
        ImageView imageView3222 = this.r0;
        boolean z25222 = this.w2;
        if (z9) {
        }
        this.h0.requestLayout();
        this.n0.h1.append(this.f1, i);
        if (this.o1) {
        }
        this.p0.setLivePlayer(this.n0.E0);
        this.p1 = 0;
        if (this.n0.R0 != null) {
        }
        int i15222 = this.n1;
        this.q1 = i15222;
        int i16222 = this.e1;
        this.r1 = i16222;
        if (this.n0.U0) {
        }
        z10 = this.s1.e;
        a6 a6Var322 = this.c0;
        if (z10) {
        }
        af8 af8Var14222 = this.s1;
        cebVar5 = af8Var14222.b;
        if (cebVar5 == null) {
        }
        this.F3 = false;
        this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -nm.M(44.0f) : 0.0f);
        if (z7) {
        }
        cebVar6 = this.s1.b;
        if (cebVar6 == null) {
        }
        if (this.N1 != null) {
        }
        ze8 ze8Var222 = this.b1;
        this.n0.getClass();
        ze8Var222.a(qkb.G1, false);
        if (this.o1) {
        }
        if (this.g1) {
        }
        eh0 eh0Var222 = this.S0.b;
        wdb wdbVar3222 = this.n0.R0;
        eh0Var222.setPadding(0, 0, (wdbVar3222 != null || wdbVar3222.g() == this.r1) ? 0 : nm.M(56.0f), 0);
        gj7.w1(this.g2).o4.l(this.s1.a);
        if (!z) {
        }
        ym5Var3 = this.k0;
        if (ym5Var3 != null) {
        }
        this.n0.getClass();
        if (qkb.G1) {
        }
        i3 = 0;
        imageView = this.a0;
        if (imageView != null) {
        }
        imageView2 = this.b0;
        if (imageView2 != null) {
        }
    }

    public final void X(Runnable runnable) {
        if (gj7.w1(this.g2).B2()) {
            jog.b(this.g2);
            return;
        }
        int i = fna.Z;
        if (i <= 0 || !this.O2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        fna.Z = i2;
        fna.R(i2);
        ze zeVar = new ze(0, this.f0, getContext());
        zeVar.setTitle(ki6.M0(2131744338, null));
        zeVar.n(ki6.M0(2131744339, null));
        String M0 = ki6.M0(2131746309, null);
        cg cgVar = new cg(runnable, (byte) 15);
        zeVar.p0 = M0;
        zeVar.q0 = cgVar;
        String M02 = ki6.M0(2131752532, null);
        q78 q78Var = new q78((byte) 8);
        zeVar.r0 = M02;
        zeVar.s0 = q78Var;
        zeVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02cf  */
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
        int max = (int) (Math.max(nm.f1().x, nm.f1().y) / nm.p);
        String o = rh4.o(max, max, "_");
        ArrayList arrayList11 = this.v3;
        arrayList11.clear();
        ArrayList arrayList12 = this.w3;
        arrayList12.clear();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.L0;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((ec9) arrayList.get(i6)).b(false);
            i6++;
        }
        arrayList.clear();
        int i7 = 0;
        while (i7 < 2) {
            int i8 = this.n1;
            if (i7 == 0) {
                i = i8 - 1;
                imageReceiver = this.J0;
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
                ArrayList arrayList14 = this.a1;
                isEmpty = arrayList14.isEmpty();
                arrayList2 = this.Z0;
                if (isEmpty && i >= arrayList2.size()) {
                    K0((ceb) arrayList14.get(i - arrayList2.size()), imageReceiver, o);
                } else if (!arrayList2.isEmpty()) {
                    if (i < 0) {
                        i = i5;
                    }
                    if (i >= arrayList2.size()) {
                        i = arrayList2.size() - 1;
                    }
                    TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList2.get(i);
                    long j = this.f1;
                    storyItem3.dialogId = j;
                    ceb s = this.w1.s(j, storyItem3);
                    if (s != null) {
                        K0(s, imageReceiver, o);
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        i4 = i5;
                        arrayList5 = arrayList;
                        i2 = i7;
                        str = null;
                        storyItem = storyItem3;
                    } else {
                        TLRPC.MessageMedia messageMedia = storyItem3.media;
                        int i10 = (messageMedia == null || !xa7.X4(ojd.a(messageMedia))) ? i5 : 1;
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
                                imageReceiver.W(yt5.g(str4), o.concat("_pframe"), yt5.g(storyItem3.firstFramePath), o, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = o;
                                imageReceiver.X(yt5.g(str4), str5, null, null, null, 0L, null, null, 0);
                                o = str5;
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
                                TLRPC.PhotoSize y = og4.y(ojd.a(messageMedia2).thumbs, 1000, z, null, z);
                                yt5 b = yt5.b(deb.B(this.g2, storyItem3));
                                String concat = o.concat("_pframe");
                                yt5 c = yt5.c(y, ojd.a(storyItem3.media));
                                storyItem = storyItem3;
                                str = null;
                                imageReceiver2.W(b, concat, c, o, null, null, null, 0L, null, storyItem, 0);
                                i4 = z;
                            } else {
                                str = null;
                                storyItem = storyItem3;
                                TLRPC.Photo photo = messageMedia2 != null ? messageMedia2.photo : null;
                                if (photo == null || (arrayList6 = photo.sizes) == null) {
                                    imageReceiver2.f();
                                    i4 = z;
                                } else {
                                    TLRPC.PhotoSize y2 = og4.y(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    og4.w(800, photo.sizes);
                                    imageReceiver2.W(null, null, yt5.i(y2, photo), o, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !xa7.X4(ojd.a(messageMedia3))) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = deb.B(this.g2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = og4.I(this.g2).H(storyItem);
                        }
                        try {
                            StringBuilder sb = new StringBuilder();
                            sb.append("?account=");
                            sb.append(this.g2);
                            sb.append("&id=");
                            sb.append(B.id);
                            sb.append("&hash=");
                            sb.append(B.access_hash);
                            sb.append("&dc=");
                            sb.append(B.dc_id);
                            sb.append("&size=");
                            sb.append(B.size);
                            sb.append("&mime=");
                            sb.append(URLEncoder.encode(B.mime_type, "UTF-8"));
                            sb.append("&rid=");
                            sb.append(storyItem.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(og4.D(B), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = B.file_reference;
                            if (bArr == null) {
                                bArr = new byte[i4];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(storyItem.id);
                            sb.append("&did=");
                            sb.append(storyItem.dialogId);
                            String sb2 = sb.toString();
                            arrayList7 = arrayList3;
                            try {
                                arrayList7.add(Uri.parse("tg://" + og4.t(str, B) + sb2));
                                arrayList8 = arrayList4;
                                try {
                                    arrayList8.add(B);
                                    i7 = i2;
                                    if (i7 == 1) {
                                        try {
                                            if ((eu3.b() >= 3000000 ? true : i4) != false) {
                                                og4.I(this.g2).a0(B, storyItem, 1, 1);
                                            }
                                        } catch (UnsupportedEncodingException e) {
                                            e = e;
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
                                } catch (UnsupportedEncodingException e2) {
                                    e = e2;
                                    i7 = i2;
                                }
                            } catch (UnsupportedEncodingException e3) {
                                e = e3;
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
                        } catch (UnsupportedEncodingException e4) {
                            e = e4;
                            arrayList7 = arrayList3;
                        }
                    }
                    if (storyItem.media_areas != null) {
                        int i12 = i4;
                        while (i12 < storyItem.media_areas.size()) {
                            if (storyItem.media_areas.get(i12) instanceof ebc) {
                                ebc ebcVar = (ebc) storyItem.media_areas.get(i12);
                                ec9 ec9Var = new ec9(this);
                                ec9Var.e(id9.e(ebcVar.reaction));
                                ec9Var.b(this.E0);
                                arrayList10 = arrayList5;
                                arrayList10.add(ec9Var);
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
                ImageReceiver imageReceiver3 = this.K0;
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
                    ArrayList arrayList142 = this.a1;
                    isEmpty = arrayList142.isEmpty();
                    arrayList2 = this.Z0;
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
        hkb hkbVar = (hkb) this.u1;
        qkb qkbVar = hkbVar.d;
        if (fna.j() && fna.b()) {
            boolean z2 = qkbVar.K0;
            ArrayList arrayList17 = qkbVar.P0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((pkb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                pkb pkbVar = new pkb(qkbVar, qkbVar.G0, qkbVar.F0);
                pkbVar.setOnSeekUpdate(new oeb(hkbVar, pkbVar, (byte) 19));
                pkbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                pkbVar.document = document;
                if (document != null) {
                    bi4.M.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = bi4.L;
                }
                pkbVar.preparePlayer(uri, qkb.G1, qkb.E1);
                arrayList17.add(pkbVar);
                if (arrayList17.size() > 2) {
                    ((pkb) arrayList17.remove(i13)).release(null);
                }
            }
        }
    }

    public final void Y(int i) {
        this.i2 = false;
        this.z2 = true;
        this.f3 = false;
        this.h1 = false;
        this.i1 = false;
        long j = this.f1;
        ye8 ye8Var = this.S0;
        sd0 sd0Var = this.R0;
        if (j >= 0) {
            this.g1 = j == b6f.h(this.g2).e();
            qzc b2 = gj7.w1(this.g2).b2(Long.valueOf(this.f1));
            slc T2 = gj7.w1(this.g2).T2(this.f1);
            this.j1 = !b6f.h(this.g2).p() && (T2 instanceof vlc);
            this.l1 = fj3.j(T2);
            sd0Var.p(b2);
            ye8Var.a.getImageReceiver().S(b2, sd0Var, null);
            L0(this.f1, true, false);
        } else {
            this.g1 = false;
            this.h1 = true;
            if (this.w1.g(j)) {
                this.f3 = true;
            } else {
                boolean z = y21.a;
            }
            tub O0 = gj7.w1(this.g2).O0(Long.valueOf(-this.f1));
            boolean V = pe2.V(O0);
            this.i1 = !V;
            if (!V && gj7.w1(this.g2).P0(-this.f1) == null) {
                xl7.b0(this.g2).I0(-this.f1, true, new CountDownLatch(1), false, false, 0);
            }
            this.j1 = this.i1 && !pe2.q(O0);
            this.l1 = gj7.w1(this.g2).Q1(this.f1);
            sd0Var.o(O0);
            ye8Var.a.getImageReceiver().S(O0, sd0Var, null);
            L0(this.f1, true, false);
        }
        if (this.o1 && (this.g1 || this.h1)) {
            deb debVar = this.w1;
            long j2 = this.f1;
            xo6 xo6Var = debVar.m;
            fgf fgfVar = (fgf) xo6Var.f(j2);
            if (fgfVar == null) {
                fgfVar = new fgf(debVar.a, j2, debVar);
                xo6Var.k(j2, fgfVar);
            }
            fgfVar.b(true);
        }
        b1();
        this.n1 = i;
        if (i < 0) {
            this.n1 = 0;
        }
        this.A0 = 0L;
        this.C0 = false;
        this.m3 = null;
        this.n3 = null;
        boolean z2 = this.h1;
        ie8 ie8Var = this.G0;
        qkb qkbVar = this.n0;
        int i2 = 8;
        af8 af8Var = this.s1;
        if (z2) {
            l0();
            if (this.F1 == null && (this.i1 || af8Var.f)) {
                f0();
            }
            if (this.F1 != null) {
                tub O02 = gj7.w1(this.g2).O0(Long.valueOf(-this.f1));
                vd8 vd8Var = this.F1;
                if (af8Var.f || (!u0() && this.i1 && (pe2.q(O02) || pe2.s0(O02)))) {
                    i2 = 0;
                }
                vd8Var.setVisibility(i2);
                vd8 vd8Var2 = this.F1;
                boolean z3 = af8Var.f;
                p0(true);
                vd8Var2.a2(z3);
                this.F1.h2(af8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                nx3 editField = this.F1.getEditField();
                long j3 = this.f1;
                TL_stories.StoryItem storyItem = af8Var.a;
                qkbVar.getClass();
                editField.setText(qkb.y(j3, storyItem));
                this.F1.S1(this.g2, this.f1);
                this.F1.J2(O02, null);
            }
            uo uoVar = this.u0;
            x73 x73Var = this.f0;
            if (uoVar == null) {
                uo uoVar2 = new uo(false, false, false);
                this.u0 = uoVar2;
                de8 de8Var = this.h0;
                uoVar2.setCallback(de8Var);
                this.u0.u(x73Var.h(aje.A6));
                this.u0.w(nm.M(14.0f));
                this.w0 = new sn(de8Var);
            }
            de8 de8Var2 = this.t0;
            if (de8Var2 != null && this.v0 == null) {
                uo uoVar3 = new uo(false, false, false);
                this.v0 = uoVar3;
                uoVar3.setCallback(de8Var2);
                this.v0.u(x73Var.h(aje.A6));
                this.v0.w(nm.M(14.0f));
                this.x0 = new sn(de8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.e1 = getStoriesCount();
            ie8Var.invalidate();
            invalidate();
        } else if (this.g1) {
            l0();
            boolean z4 = af8Var.f;
            de8 de8Var3 = this.A1;
            if (z4) {
                de8Var3.setVisibility(8);
                if (this.F1 == null) {
                    f0();
                }
                this.F1.setVisibility(0);
            } else {
                de8Var3.setVisibility(0);
                vd8 vd8Var3 = this.F1;
                if (vd8Var3 != null) {
                    vd8Var3.setVisibility(8);
                }
            }
            vd8 vd8Var4 = this.F1;
            if (vd8Var4 != null) {
                boolean z5 = af8Var.f;
                p0(true);
                vd8Var4.a2(z5);
                this.F1.h2(af8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.d1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(qkbVar.S0));
                    if (indexOf < 0 && !this.d1.isEmpty()) {
                        if (qkbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (qkbVar.S0 < ((Integer) h50.g(1, this.d1)).intValue()) {
                            indexOf = this.d1.size() - 1;
                        }
                    }
                    this.n1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.a1.isEmpty();
                    ArrayList arrayList2 = this.Z0;
                    if (isEmpty) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i3)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i3)).id > this.w1.f.get(this.f1)) {
                                this.n1 = i3;
                                break;
                            }
                        }
                    } else {
                        this.n1 = arrayList2.size();
                    }
                }
            }
            W0(false);
            ie8Var.invalidate();
            invalidate();
        } else {
            if (this.F1 == null) {
                f0();
            }
            if (this.j1 && this.K1 == null) {
                j0();
            }
            if (this.K1 != null) {
                if (this.j1 || this.k1) {
                    Y0();
                }
                this.K1.setVisibility(((!this.j1 || af8Var.f) && !this.k1) ? 8 : 0);
            }
            lgb lgbVar = this.N1;
            if (lgbVar != null) {
                lgbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            vd8 vd8Var5 = this.F1;
            if (vd8Var5 != null) {
                vd8Var5.setVisibility((u0() || n6f.C(this.f1)) ? 8 : 0);
                vd8 vd8Var6 = this.F1;
                boolean z6 = af8Var.f;
                p0(true);
                vd8Var6.a2(z6);
                this.F1.h2(af8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                nx3 editField2 = this.F1.getEditField();
                long j4 = this.f1;
                TL_stories.StoryItem storyItem2 = af8Var.a;
                qkbVar.getClass();
                editField2.setText(qkb.y(j4, storyItem2));
                this.F1.S1(this.g2, this.f1);
                rzc c2 = gj7.w1(this.g2).c2(this.f1);
                if (c2 != null) {
                    this.F1.J2(null, c2);
                } else {
                    gj7.w1(this.g2).k3(gj7.w1(this.g2).b2(Long.valueOf(this.f1)), this.d2, false, null);
                }
            }
            this.e1 = getStoriesCount();
            de8 de8Var4 = this.A1;
            if (de8Var4 != null) {
                de8Var4.setVisibility(8);
            }
            ie8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.k1;
        TextView textView = this.L1;
        if (z) {
            if (textView != null) {
                textView.setText(ki6.M0(2131748462, null));
            }
            TextView textView2 = this.M1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(ki6.M0(this.i1 ? 2131744115 : 2131743943, null));
        }
        TextView textView3 = this.M1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.M1.setText(ki6.M0(2131743942, null));
        }
    }

    public final void Z() {
        me8 me8Var = this.o0;
        if (me8Var.c0.w()) {
            me8Var.c0.e(false);
        }
    }

    public final void Z0() {
        nic nicVar;
        int i;
        ArrayList arrayList = this.d1;
        qkb qkbVar = this.n0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.a1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((ceb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == qkbVar.S0) {
                        this.n1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.d1.indexOf(Integer.valueOf(qkbVar.S0));
            if (indexOf < 0 && !this.d1.isEmpty()) {
                if (qkbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (qkbVar.S0 < ((Integer) h50.g(1, this.d1)).intValue()) {
                    indexOf = this.d1.size() - 1;
                }
            }
            this.n1 = i + indexOf;
        } else {
            int i3 = qkbVar.h1.get(this.f1, -1);
            this.n1 = i3;
            if (i3 == -1 && !qkbVar.Q0 && (nicVar = this.Y0) != null && nicVar.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.Z0;
                    if (i4 >= arrayList3.size()) {
                        break;
                    }
                    if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.Y0.max_read_id) {
                        this.n1 = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        if (this.n1 == -1) {
            this.n1 = 0;
        }
    }

    public final void a0() {
        if (this.o1) {
            ((hkb) this.u1).d.U();
        }
    }

    public final void a1(boolean z) {
        a8 a8Var = this.h3;
        if (a8Var == null || this.g3 == null || a8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(qkb.E1 - 0.2f) < 0.05f) {
                this.h3.setSubtext(ki6.M0(2131743020, null));
            } else if (Math.abs(qkb.E1 - 0.5f) < 0.05f) {
                this.h3.setSubtext(ki6.M0(2131743022, null));
            } else if (Math.abs(qkb.E1 - 1.0f) < 0.05f) {
                this.h3.setSubtext(ki6.M0(2131743023, null));
            } else if (Math.abs(qkb.E1 - 1.5f) < 0.05f) {
                this.h3.setSubtext(ki6.M0(2131743024, null));
            } else {
                float abs = Math.abs(qkb.E1 - 2.0f);
                a8 a8Var2 = this.h3;
                if (abs < 0.05f) {
                    a8Var2.setSubtext(ki6.M0(2131743021, null));
                } else {
                    a8Var2.setSubtext(ki6.a0(null, null, 2131743025, axa.a(qkb.E1).concat("x")));
                }
            }
        }
        this.g3.u0(z, qkb.E1);
    }

    public final void b0(boolean z) {
        if (this.F1 != null && this.J2 && this.E0) {
            id8 id8Var = this.s3;
            nm.r(id8Var);
            wrc wrcVar = this.w1.B;
            this.F1.Q(true);
            boolean z2 = this.j1;
            af8 af8Var = this.s1;
            if ((z2 && !af8Var.f) || this.k1) {
                this.O2 = false;
                this.F1.setEnabled(false);
                this.F1.c2(" ", z);
                return;
            }
            if (this.l1 > 0) {
                this.O2 = false;
                this.F1.setEnabled(true);
                this.F1.c2(s7b.b1(ki6.a0(null, null, 2131743375, ki6.E(this.l1, ','))), z);
                return;
            }
            if (!af8Var.f && wrcVar != null) {
                int currentTime = ConnectionsManager.getInstance(this.g2).getCurrentTime();
                int i = wrcVar.active_until_date;
                if (currentTime < i) {
                    this.O2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.g2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.F1.getEditField().getPaint().measureText(ki6.a0(null, null, 2131744341, String.format(locale, "%02d:%02d", 99, 99)));
                    this.F1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.F1.getEditField().getMeasuredWidth();
                    vd8 vd8Var = this.F1;
                    if (f >= measuredWidth) {
                        String a0 = ki6.a0(null, null, 2131744341, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        vd8Var.e = a0;
                        vd8Var.f = format;
                        vd8Var.F2(z);
                    } else {
                        vd8Var.c2(ki6.a0(null, null, 2131744342, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    nm.i3(id8Var, 1000L);
                    return;
                }
            }
            this.O2 = false;
            this.F1.setEnabled(true);
            boolean z3 = af8Var.f;
            vd8 vd8Var2 = this.F1;
            if (!z3) {
                vd8Var2.c2(ki6.M0(this.i1 ? 2131745812 : 2131745817, null), z);
                return;
            }
            long starsPrice = vd8Var2.getStarsPrice();
            vd8 vd8Var3 = this.F1;
            if (starsPrice <= 0) {
                vd8Var3.c2(ki6.M0(2131751928, null), z);
                return;
            }
            vd8Var3.c2(s7b.h1(false, ki6.a0(null, null, 2131751927, ki6.E((int) starsPrice, ',')), this.F1.r7), z);
            so2 so2Var = this.F1.r7[0];
            if (so2Var != null) {
                so2Var.K = 0.9f;
            }
        }
    }

    public final void b1() {
        nic x;
        wdb wdbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.Z0;
        arrayList.clear();
        qkb qkbVar = this.n0;
        if (!qkbVar.Q0) {
            ArrayList arrayList2 = this.d1;
            int i = 0;
            ArrayList arrayList3 = this.a1;
            if (arrayList2 != null && (wdbVar = qkbVar.R0) != null) {
                if (wdbVar instanceof qdb) {
                    arrayList3.clear();
                    ArrayList E = gj7.w1(this.g2).S1().E(this.f1);
                    String str = ((qdb) qkbVar.R0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            ceb cebVar = (ceb) E.get(i2);
                            kgb kgbVar = cebVar.c;
                            if (kgbVar != null && !kgbVar.g && TextUtils.equals(kgbVar.K0, str)) {
                                arrayList3.add(cebVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.d1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    xa7 f = qkbVar.R0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (qkbVar.R0 != null) {
                while (i < qkbVar.R0.i.size()) {
                    arrayList.add(((xa7) qkbVar.R0.i.get(i)).l);
                    i++;
                }
            } else {
                nic nicVar = qkbVar.T0;
                if (nicVar == null || fj3.n(nicVar.peer) != this.f1) {
                    x = this.w1.x(this.f1);
                    this.Y0 = x;
                    if (x == null) {
                        x = this.w1.y(this.f1);
                        this.Y0 = x;
                    }
                } else {
                    x = qkbVar.T0;
                    this.Y0 = x;
                }
                this.h2 = 0;
                if (x != null) {
                    this.h2 = x.stories.size();
                    arrayList.addAll(this.Y0.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.w1.E(this.f1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        } else if (!qkbVar.V0) {
            arrayList.add(qkbVar.W0);
        }
        this.e1 = getStoriesCount();
    }

    public final boolean c0() {
        byte b = 1;
        if (this.W2) {
            if (this.V2.getReactionsWindow() == null) {
                Q0(false);
                return true;
            }
            int i = this.c2;
            vc9 vc9Var = this.V2;
            if (i > 0) {
                nm.x1(vc9Var.getReactionsWindow().c);
                return true;
            }
            vc9Var.getReactionsWindow().d();
            return true;
        }
        ge8 ge8Var = this.N0;
        if (ge8Var != null) {
            ym5 ym5Var = ge8Var.c;
            if (ym5Var != null) {
                ym5Var.f(true);
                ge8Var.c = null;
            }
            ge8Var.b = null;
            ge8Var.invalidate();
            ge8Var.b(false);
        }
        me8 me8Var = this.o0;
        if (me8Var.c0.w()) {
            me8Var.c0.e(false);
            return true;
        }
        ym5 ym5Var2 = this.j0;
        if (ym5Var2 != null) {
            ym5Var2.f(true);
        }
        ym5 ym5Var3 = this.k0;
        if (ym5Var3 != null) {
            ym5Var3.f(true);
        }
        zm5 zm5Var = this.A2;
        if (zm5Var != null) {
            zm5Var.a();
        }
        we8 we8Var = this.X0;
        if (we8Var != null && we8Var.a) {
            we8Var.a();
            return true;
        }
        vd8 vd8Var = this.F1;
        if (vd8Var != null && vd8Var.b1()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
            boolean z = this.F1.g1;
            ze zeVar = alertDialog$Builder.a;
            if (z) {
                zeVar.V = ki6.M0(2131751318, null);
                zeVar.X = ki6.M0(2131751319, null);
            } else {
                zeVar.V = ki6.M0(2131751315, null);
                zeVar.X = ki6.M0(2131751316, null);
            }
            alertDialog$Builder.j(ki6.M0(2131751317, null), new gd8(this, b));
            alertDialog$Builder.g(ki6.M0(2131751694, null), null);
            ((hkb) this.u1).h(zeVar);
            return true;
        }
        vc9 vc9Var2 = this.J1;
        if (vc9Var2 != null && vc9Var2.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
            this.J1.getReactionsWindow().d();
            return true;
        }
        vd8 vd8Var2 = this.F1;
        if (vd8Var2 != null && vd8Var2.Z0()) {
            int i2 = this.c2;
            vd8 vd8Var3 = this.F1;
            if (i2 > 0) {
                nm.x1(vd8Var3.getEmojiView());
                return true;
            }
            vd8Var3.R0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < nm.M(20.0f)) {
            if (me8Var.getVisibility() != 0 || me8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            me8Var.D();
            this.K2 = false;
            this.G0.invalidate();
            return true;
        }
        vd8 vd8Var4 = this.F1;
        if (vd8Var4 != null) {
            long j = this.f1;
            TL_stories.StoryItem storyItem = this.s1.a;
            Editable editText = vd8Var4.getEditText();
            this.n0.getClass();
            qkb.N(j, storyItem, editText);
        }
        nm.x1(this.F1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        q02 q02Var;
        boolean z2;
        int i2;
        af8 af8Var = this.s1;
        TL_stories.StoryItem storyItem = af8Var.a;
        if (storyItem == null) {
            storyItem = af8Var.c;
        }
        boolean z3 = this.h1;
        if (z3 || this.g1) {
            if (storyItem == null) {
                this.e2.setText("");
                this.j2.setVisibility(8);
                this.f2.setVisibility(8);
                return;
            }
            dsc dscVar = storyItem.views;
            qkb qkbVar = this.n0;
            de8 de8Var = this.h0;
            if (!z3) {
                int i3 = 3;
                if (dscVar == null || dscVar.views_count <= 0) {
                    this.e2.setText(qkbVar.R0 == null ? ki6.M0(2131747692, null) : ki6.M0(2131747691, null));
                    this.e2.setTranslationX(nm.M(16.0f));
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                } else {
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= storyItem.views.recent_viewers.size()) {
                            i = i3;
                            break;
                        }
                        TLObject f2 = gj7.w1(this.g2).f2(storyItem.views.recent_viewers.get(i4).longValue());
                        if (f2 != null) {
                            this.f2.b(i5, this.g2, f2);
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
                        q02Var = this.f2;
                        if (i6 >= i) {
                            break;
                        }
                        q02Var.b(i6, this.g2, null);
                        i6++;
                    }
                    q02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        so2 so2Var = new so2(R.drawable.mini_views_likes, 0);
                        so2Var.y = -53704;
                        so2Var.n = nm.M(0.2f);
                        spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        so2 so2Var2 = new so2(R.drawable.mini_repost_story, 0);
                        so2Var2.y = -14161823;
                        so2Var2.n = nm.M(0.2f);
                        spannableStringBuilder.setSpan(so2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.e2.setText(spannableStringBuilder);
                    q02 q02Var2 = this.f2;
                    if (i5 == 0) {
                        q02Var2.setVisibility(8);
                        this.e2.setTranslationX(nm.M(16.0f));
                    } else {
                        q02Var2.setVisibility(0);
                        this.e2.setTranslationX(nm.M(10.0f) + mq1.i(i5, 1, nm.M(20.0f), nm.M(24.0f) + nm.M(13.0f)));
                    }
                    this.j2.setVisibility(0);
                }
                de8Var.getLayoutParams().width = nm.M(40.0f);
                this.s0.requestLayout();
                return;
            }
            if (dscVar == null) {
                dscVar = new esc();
                storyItem.views = dscVar;
            }
            if (dscVar.views_count <= 0) {
                dscVar.views_count = 1;
            }
            uo uoVar = this.v0;
            if (uoVar == null || (i2 = dscVar.forwards_count) <= 0) {
                this.z0 = false;
            } else {
                uoVar.t(Integer.toString(i2), z && this.z0, true);
                this.z0 = true;
            }
            int i7 = storyItem.views.reactions_count;
            if (i7 > 0) {
                this.u0.t(Integer.toString(i7), z && this.y0, true);
                this.y0 = true;
                z2 = true;
            } else {
                this.y0 = false;
                z2 = false;
            }
            if (!z) {
                this.w0.f(true, z2 ? 1.0f : 0.0f);
                sn snVar = this.x0;
                if (snVar != null) {
                    snVar.f(true, this.z0 ? 1.0f : 0.0f);
                }
            }
            tub O0 = gj7.w1(this.g2).O0(Long.valueOf(-this.f1));
            if (!(this.i1 && (pe2.q(O0) || pe2.s0(O0))) && storyItem.views.views_count > 0) {
                this.e2.setText(qkbVar.R0 == null ? ki6.M0(2131747692, null) : ki6.M0(2131747691, null));
                this.e2.setTranslationX(nm.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new so2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) nm.p0(storyItem.views.views_count, 0));
                this.e2.setText(spannableStringBuilder2);
            } else {
                this.e2.setText("");
            }
            de8Var.getLayoutParams().width = (int) (nm.M(40.0f) + (this.y0 ? this.u0.d + nm.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin = nm.M(40.0f) + de8Var.getLayoutParams().width;
            de8 de8Var2 = this.t0;
            if (de8Var2 != null) {
                de8Var2.getLayoutParams().width = (int) (nm.M(40.0f) + (this.z0 ? this.v0.d + nm.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin += de8Var2.getLayoutParams().width;
                de8Var2.requestLayout();
            }
            this.A1.requestLayout();
            de8Var.requestLayout();
            this.f2.setVisibility(8);
            this.j2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = af8Var.a;
            ge8 ge8Var = this.N0;
            if (storyItem2 == null) {
                ge8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < ge8Var.getChildCount(); i8++) {
                if (ge8Var.getChildAt(i8) instanceof fib) {
                    ((fib) ge8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.m2 == null) {
            w51 w51Var = new w51(this, getContext(), this.f0);
            this.m2 = w51Var;
            w51Var.g3 = new zd8(this);
            w51Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            w51 w51Var2 = this.m2;
            w51Var2.a1 = true;
            w51Var2.v0();
            w51 w51Var3 = this.m2;
            w51Var3.b1 = new ae8(this);
            w51Var3.j0().setText(this.F1.getFieldText());
        }
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    public final void d1() {
        /*
            Method dump skipped, instructions count: 1591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bf8.d1():void");
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sg6 sg6Var;
        int i3 = yv7.E5;
        qkb qkbVar = this.n0;
        boolean z = false;
        if (i == i3 || (i == yv7.G5 && qkbVar.R0 == objArr[0])) {
            xe8 xe8Var = this.u1;
            if (xe8Var == null || !((hkb) xe8Var).d.K0) {
                if (this.o1) {
                    b1();
                    if (this.e1 == 0) {
                        if (this.i2) {
                            return;
                        }
                        this.i2 = true;
                        ((hkb) this.u1).j();
                        return;
                    }
                    int i4 = this.n1;
                    ArrayList arrayList = this.Z0;
                    int size = arrayList.size();
                    ArrayList arrayList2 = this.a1;
                    if (i4 >= arrayList2.size() + size) {
                        this.n1 = (arrayList2.size() + arrayList.size()) - 1;
                    }
                    W0(false);
                    if (this.g1 || this.h1) {
                        c1(true);
                    }
                }
                nic nicVar = qkbVar.T0;
                if (nicVar != null) {
                    this.w1.U(nicVar, true);
                } else {
                    long j = this.f1;
                    if (j != 0) {
                        deb debVar = this.w1;
                        nic x = debVar.x(j);
                        if (x == null) {
                            x = debVar.y(j);
                            z = true;
                        }
                        debVar.U(x, z);
                    }
                }
                a8 a8Var = this.W0;
                if (a8Var != null) {
                    a8Var.animate().alpha((this.w1.L(this.f1) && this.s1.e && !fna.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == yv7.s3) {
            W0(false);
            return;
        }
        if (i == yv7.r4) {
            this.o0.e0.invalidate();
            return;
        }
        if (i == yv7.M5) {
            b0(true);
            return;
        }
        if (i == yv7.e3) {
            iz n = gj7.w1(this.g2).S1().n();
            if (n == null || !n.a(this.g2, 1) || this.u1 == null) {
                return;
            }
            hw0 hw0Var = new hw0(this, (byte) 9);
            Context X = nm.X(getContext());
            if (X == null) {
                X = LaunchActivity.N1;
            }
            ((hkb) this.u1).h(new gb6(n.b(), this.g2, null, X, hw0Var));
            return;
        }
        if (i == yv7.o3) {
            slc T2 = gj7.w1(this.g2).T2(this.f1);
            boolean z2 = this.f1 >= 0 && !b6f.h(this.g2).p() && (T2 instanceof vlc);
            if (this.j1 == z2 && this.l1 == fj3.j(T2)) {
                return;
            }
            this.j1 = z2;
            this.l1 = fj3.j(T2);
            W0(false);
            b0(true);
            return;
        }
        if (i == yv7.V) {
            Object obj = objArr[0];
            if ((obj instanceof vub) && this.f1 == (-((vub) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != yv7.H2) {
            if (i == yv7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (qkbVar == null || (sg6Var = qkbVar.E0) == null || sg6Var.j() != longValue) {
            return;
        }
        W0(false);
        vd8 vd8Var = this.F1;
        if (vd8Var != null) {
            vd8Var.Q(true);
            this.F1.O2(true);
            b0(true);
        }
        qd8 qd8Var = this.p0;
        if (qd8Var != null) {
            sg6 sg6Var2 = qd8Var.T;
            if (qd8Var.L != (sg6Var2 != null ? sg6Var2.m() : 0L)) {
                qd8Var.e.O(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sx1 sx1Var;
        Canvas canvas2;
        uo uoVar;
        uo uoVar2;
        d1();
        if (this.h1 && (uoVar2 = this.u0) != null) {
            uoVar2.setBounds(0, 0, getMeasuredWidth(), nm.M(40.0f));
        }
        if (this.h1 && (uoVar = this.v0) != null) {
            uoVar.setBounds(0, 0, getMeasuredWidth(), nm.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.Y2;
        LinearLayout linearLayout = this.s0;
        de8 de8Var = this.h0;
        if (z) {
            float measuredWidth = (de8Var.getMeasuredWidth() / 2.0f) + de8Var.getX() + linearLayout.getX();
            float measuredHeight = (de8Var.getMeasuredHeight() / 2.0f) + de8Var.getY() + linearLayout.getY();
            int M = nm.M(24.0f);
            float f = M / 2.0f;
            float V1 = nm.V1(this.a3, measuredWidth - f, h63.g.getInterpolation(this.Z2));
            float V12 = nm.V1(this.b3, measuredHeight - f, this.Z2);
            int Y1 = nm.Y1(this.Z2, this.c3, M);
            if (this.T2) {
                cn cnVar = this.S2;
                if (cnVar != null) {
                    float f2 = Y1;
                    cnVar.setBounds((int) V1, (int) V12, (int) (V1 + f2), (int) (V12 + f2));
                    this.S2.draw(canvas);
                }
            } else {
                float f3 = Y1;
                ImageReceiver imageReceiver = this.R2;
                imageReceiver.g0(V1, V12, f3, f3);
                imageReceiver.g(canvas);
            }
        }
        if (this.U2) {
            float measuredWidth2 = (de8Var.getMeasuredWidth() / 2.0f) + de8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (de8Var.getMeasuredHeight() / 2.0f) + de8Var.getY() + linearLayout.getY();
            int M2 = nm.M(120.0f);
            if (this.T2) {
                en enVar = this.Q2;
                if (enVar != null) {
                    float f4 = M2 / 2.0f;
                    enVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
                    this.Q2.b(canvas);
                    if (this.Q2.c()) {
                        this.Q2.d(this);
                        this.Q2 = null;
                        this.U2 = false;
                    }
                } else {
                    this.U2 = false;
                }
            } else {
                float f5 = M2;
                float f6 = f5 / 2.0f;
                float f7 = measuredWidth2 - f6;
                float f8 = measuredHeight2 - f6;
                ImageReceiver imageReceiver2 = this.P2;
                imageReceiver2.g0(f7, f8, f5, f5);
                imageReceiver2.g(canvas);
                if (imageReceiver2.x() != null && imageReceiver2.x().w()) {
                    this.U2 = false;
                }
            }
        }
        vd8 vd8Var = this.F1;
        if (vd8Var != null) {
            sx1 sx1Var2 = vd8Var.q2;
            sx1 sx1Var3 = vd8Var.r2;
            if (vd8Var.getAlpha() == 0.0f || (sx1Var = vd8Var.i1) == null || sx1Var.getParent() == null || vd8Var.i1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(vd8Var.i1.getX() + sx1Var2.getX() + sx1Var3.getX() + vd8Var.getX(), vd8Var.i1.getY() + sx1Var2.getY() + sx1Var3.getY() + vd8Var.getY());
            if (vd8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, vd8Var.getMeasuredWidth(), vd8Var.getMeasuredHeight(), (int) (vd8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            vd8Var.i1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d75 d75Var;
        float M;
        if (view == this.H2) {
            canvas.save();
            canvas.clipRect(0.0f, this.H2.getY(), getMeasuredWidth(), this.H2.getY() + this.H2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        vd8 vd8Var = this.F1;
        Paint paint = this.R1;
        de8 de8Var = this.h0;
        ze8 ze8Var = this.b1;
        if (view == vd8Var) {
            float f = this.U1;
            af8 af8Var = this.s1;
            if (f > 0.0f && !af8Var.f) {
                ze8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ze8Var.l);
            }
            RectF rectF = ze8Var.h;
            RectF rectF2 = ze8Var.i;
            RectF rectF3 = ze8Var.j;
            rectF.set(this.F1.getX(), this.F1.getY() + this.F1.getAnimatedTop() + nm.M(1.33f), this.F1.getX() + this.F1.getMeasuredWidth(), this.F1.getY() + this.F1.getMeasuredHeight());
            float M2 = nm.M(40.0f);
            if (af8Var.f) {
                M = nm.M(46.0f);
                M2 = nm.M(46.0f);
                kq7 kq7Var = this.E1;
                if (kq7Var != null && kq7Var.getVisibility() == 0) {
                    M2 += nm.M(46.0f);
                }
            } else {
                if (this.w2) {
                    M2 += nm.M(46.0f);
                }
                if (this.x2 && this.h1) {
                    M2 += nm.M(46.0f);
                }
                if (de8Var != null && de8Var.getVisibility() == 0) {
                    M2 = (M2 - nm.M(40.0f)) + de8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(nm.M(10.0f) + M, ((this.F1.getY() + this.F1.getMeasuredHeight()) - nm.M(5.0f)) - nm.M(38.0f), (getMeasuredWidth() - nm.M(10.0f)) - M2, (this.F1.getY() + this.F1.getMeasuredHeight()) - nm.M(5.0f));
            this.F1.setTranslationX((1.0f - this.U1) * M);
            this.F1.getEditField().setTranslationY(rh4.z(1.0f, this.U1, -nm.M(2.0f), this.F1.getMeasuredHeight() > nm.M(50.0f) ? ((1.0f - this.U1) * (this.F1.getMeasuredHeight() - nm.M(50.0f))) + 0.0f : 0.0f));
            float M3 = nm.M(50.0f) / 2.0f;
            nm.Z1(this.U1, rectF2, ze8Var.h, rectF3);
            in0 in0Var = this.P1;
            if (in0Var != null) {
                in0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                in0Var.s(M3);
                in0Var.setAlpha((int) ((1.0f - this.H3) * (1.0f - this.V1) * 255.0f * getHideInterfaceAlpha()));
                in0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.U1 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else {
            if (vd8Var != null && vd8Var.a1(view)) {
                float M4 = nm.M(30.0f);
                RectF rectF4 = ze8Var.k;
                RectF rectF5 = ze8Var.k;
                rectF4.set(0.0f, view.getY() + nm.M(1.0f), getWidth(), nm.M(20.0f) + getHeight());
                this.E3.rewind();
                this.E3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.E3);
                in0 in0Var2 = this.Q1;
                if (in0Var2 != null) {
                    in0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    in0Var2.t(M4, M4, M4, M4);
                    in0Var2.setAlpha(yv7.d4);
                    in0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.J1 || this.F1 == null) {
                if (view == this.V2) {
                    view.setTranslationY((this.s0.getY() + (de8Var.getY() + (-(r2.getMeasuredHeight() - this.V2.getPaddingBottom())))) - nm.M(18.0f));
                } else {
                    ie8 ie8Var = this.G0;
                    if (view == ie8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (d75Var = this.k3) != null && !d75Var.r) {
                        RecordingCanvas i = d75Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i.drawColor(ro2.f(0.2f, -16777216, -1));
                        i.translate(ie8Var.getX(), ie8Var.getY());
                        view.draw(i);
                        d75Var.j();
                    }
                }
            } else {
                view.setTranslationY(((this.F1.getY() + this.F1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - nm.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.B1 != null || getContext() == null) {
            return;
        }
        yo2 yo2Var = new yo2(getContext(), this.l3);
        this.B1 = yo2Var;
        yo2Var.setOnClickListener(new jd8(this, (byte) 5));
        addView(this.B1, nqh.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        x73 x73Var = this.f0;
        vd8 vd8Var = new vd8(this, nm.X(getContext()), this, new gw0(x73Var, (byte) 4));
        this.F1 = vd8Var;
        nx3 editField = vd8Var.getEditField();
        editField.getClass();
        ex3 ex3Var = new ex3(editField, (byte) 0);
        editField.x0 = ex3Var;
        ex3Var.q(true);
        editField.x0.u(editField.B0);
        editField.x0.w(editField.getPaint().getTextSize());
        ex3 ex3Var2 = new ex3(editField, (byte) 1);
        editField.y0 = ex3Var2;
        ex3Var2.b = 5;
        ex3Var2.u(editField.B0);
        editField.y0.w(editField.getPaint().getTextSize());
        this.F1.getEditField().setScaleX(0.0f);
        this.F1.setOverrideKeyboardAnimation(true);
        this.F1.setClipChildren(false);
        this.F1.setDelegate(new wd8(this));
        setDelegate(this.F1);
        vd8 vd8Var2 = this.F1;
        vd8Var2.l6 = false;
        vd8Var2.m6 = true;
        if (this.s1.f) {
            vd8Var2.M1(false, false, false);
        } else {
            vd8Var2.M1(true, true, false);
        }
        this.F1.updateColors();
        vd8 vd8Var3 = this.F1;
        vd8Var3.n6 = true;
        addView(vd8Var3, nqh.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.r3 != null) {
            this.F1.O2(false);
        }
        this.F1.y3 = this.d2;
        d50 d50Var = this.q2;
        ((ArrayList) d50Var.g).add(this.G0);
        ((ArrayList) d50Var.g).add(this);
        if (this.E0) {
            this.F1.p1();
        }
        b0(false);
        if (u0()) {
            this.F1.setVisibility(8);
        }
        z02 z02Var = new z02(getContext(), x73Var, this.l3, this.j3);
        this.G1 = z02Var;
        z02Var.setOnClickListener(new gd8(this, (byte) 2));
        addView(this.G1, nqh.e(57, yv7.W4, 85));
        this.G1.setVisibility(8);
        this.F1.setSideButtonsForAttach(this.G1);
        this.m0 = getChildCount();
    }

    public final void g0() {
        if (this.N1 != null) {
            return;
        }
        lgb lgbVar = new lgb(getContext(), this.f0);
        this.N1 = lgbVar;
        lgbVar.setOnClickListener(new jd8(this, (byte) 7));
        this.N1.setAlpha(0.0f);
        this.N1.setVisibility(8);
        addView(this.N1, nqh.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.d1;
    }

    public long getCurrentPeer() {
        return this.f1;
    }

    public int getListPosition() {
        return this.p1;
    }

    public Bitmap getPlayingBitmap() {
        ie8 ie8Var = this.G0;
        Bitmap createBitmap = Bitmap.createBitmap(ie8Var.getWidth(), ie8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.n1;
    }

    public deb getStoriesController() {
        return gj7.w1(this.g2).S1();
    }

    public int getStoriesCount() {
        return Math.max(this.h2, this.Z0.size()) + this.a1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.Z0;
    }

    public final void h0() {
        if (this.E1 != null || getContext() == null) {
            return;
        }
        kq7 kq7Var = new kq7(getContext(), this.l3);
        this.E1 = kq7Var;
        kq7Var.setOnClickListener(new jd8(this, (byte) 9));
        kq7 kq7Var2 = this.E1;
        sg6 sg6Var = sg6.Q;
        boolean z = true;
        kq7Var2.b(sg6Var != null && sg6Var.r(), false);
        kq7 kq7Var3 = this.E1;
        sg6 sg6Var2 = sg6.Q;
        if (sg6Var2 != null && !sg6Var2.J) {
            z = false;
        }
        kq7Var3.a(z, false);
        addView(this.E1, nqh.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.D1 != null || getContext() == null) {
            return;
        }
        this.C1 = new v38(getContext(), this.g2);
        w38 w38Var = new w38(getContext(), this.C1, this.l3);
        this.D1 = w38Var;
        w38Var.setOnClickListener(new jd8(this, (byte) 10));
        this.D1.setOnLongClickListener(new ld8(this, (byte) 1));
        addView(this.D1, nqh.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.C1, nqh.d(yv7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void j0() {
        if (this.K1 != null) {
            return;
        }
        if (this.F1 == null) {
            f0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.K1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(R.drawable.mini_switch_lock);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.L1 = textView;
        textView.setTextColor(-8026747);
        this.L1.setTextSize(1, 16.0f);
        this.L1.setText(ki6.M0(this.i1 ? 2131744115 : 2131743943, null));
        TextView textView2 = new TextView(getContext());
        this.M1 = textView2;
        textView2.setTextColor(-1);
        this.M1.setTextSize(1, 12.0f);
        TextView textView3 = this.M1;
        int M = nm.M(40.0f);
        textView3.setBackground(aje.h0(M, M, M, M, 452984831, 855638015, 855638015));
        this.M1.setGravity(17);
        cxh.a(this.M1);
        this.M1.setText(ki6.M0(2131743942, null));
        this.M1.setPadding(nm.M(7.0f), 0, nm.M(7.0f), 0);
        this.K1.addView(imageView, nqh.t(22, 22, 16, 12, 1, 4, 0));
        this.K1.addView(this.L1, nqh.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.K1.addView(this.M1, nqh.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.F1.addView(this.K1, nqh.d(-1, -1.0f, yv7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.F2 != null) {
            return;
        }
        l77 l77Var = new l77(getContext(), (byte) 3);
        this.F2 = l77Var;
        l77Var.setTextSize(1, 14.0f);
        this.F2.setTextColor(ro2.f(0.5f, -16777216, -1));
        this.F2.setGravity(19);
        this.F2.setText(ki6.M0(2131743941, null));
        addView(this.F2, nqh.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.A1 != null) {
            return;
        }
        de8 de8Var = new de8(this, getContext(), (byte) 0);
        this.A1 = de8Var;
        de8Var.setClickable(true);
        addView(this.A1, nqh.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        t91 t91Var = new t91(this, getContext());
        this.j2 = t91Var;
        t91Var.setOnClickListener(new jd8(this, (byte) 8));
        this.A1.addView(this.j2, nqh.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        q02 q02Var = new q02((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.f2 = q02Var;
        q02Var.setAvatarsTextSize(nm.M(18.0f));
        this.A1.addView(this.f2, nqh.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.e2 = textView;
        textView.setTextSize(1, 14.0f);
        this.e2.setTextColor(-1);
        this.A1.addView(this.e2, nqh.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.b1.s);
        t91 t91Var2 = this.j2;
        int M = nm.M(15.0f);
        int p = ro2.p(-1, yv7.E1);
        t91Var2.setBackground(aje.h0(M, M, M, M, 0, p, p));
        imageView.setBackground(aje.L(ro2.p(-1, yv7.E1), -nm.M(2.0f), -nm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.s1.f) {
            return;
        }
        boolean p = b6f.h(this.g2).p();
        x73 x73Var = this.f0;
        if (p) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, ki6.M0(2131744340, null), false, x73Var).setOnClickListener(new jd8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(ro2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        rd8 rd8Var = new rd8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, ki6.M0(2131744340, null), false, x73Var);
        c.setOnClickListener(new jd8(this, (byte) 13));
        c.setIcon(rd8Var);
    }

    public final void n0() {
        if (this.E2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(ki6.M0(2131743903, null));
        int i = aje.A6;
        x73 x73Var = this.f0;
        cke.X(textView, i, x73Var);
        TextView textView2 = new TextView(getContext());
        cxh.a(textView2);
        textView2.setText(ki6.M0(2131754183, null));
        int i2 = aje.Bi;
        cke.X(textView2, i2, x73Var);
        textView2.setPadding(nm.M(16.0f), nm.M(12.0f), nm.M(16.0f), nm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(nm.o());
        textView2.setTextSize(1, 15.0f);
        int M = nm.M(8.0f);
        int i3 = aje.xi;
        int u0 = aje.u0(i3, x73Var);
        int p = ro2.p(aje.u0(i2, x73Var), 30);
        wu9 h0 = aje.h0(M, M, M, M, u0, p, p);
        yje M2 = cke.M(i3);
        yje g = cke.g(i2, 30);
        textView2.setBackground(h0);
        cke.j(textView2, h0, M2, g, x73Var);
        textView2.setOnClickListener(new jd8(this, (byte) 6));
        linearLayout.addView(textView, nqh.o(-1, -2));
        linearLayout.addView(textView2, nqh.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, nqh.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.G0.addView(frameLayout);
        this.E2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = ki6.M0(u0() ? 2131751487 : 2131751410, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(u0() ? 2131751488 : 2131751411, null);
        alertDialog$Builder.j(ki6.M0(2131751521, null), new gd8(this, b));
        alertDialog$Builder.g(ki6.M0(2131752532, null), new q78((byte) 7));
        ((hkb) this.u1).h(zeVar);
        zeVar.i();
    }

    @Override // zua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0 = true;
        this.I0.H();
        this.K0.H();
        this.J0.H();
        this.P2.H();
        this.R2.H();
        vd8 vd8Var = this.F1;
        if (vd8Var != null) {
            vd8Var.p1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i >= arrayList.size()) {
                yv7.f(this.g2).b(this, yv7.V);
                yv7.f(this.g2).b(this, yv7.H2);
                yv7.f(this.g2).b(this, yv7.E5);
                yv7.f(this.g2).b(this, yv7.s3);
                yv7.f(this.g2).b(this, yv7.G5);
                yv7.f(this.g2).b(this, yv7.M5);
                yv7.f(this.g2).b(this, yv7.e3);
                yv7.f(this.g2).b(this, yv7.o3);
                yv7.f(this.g2).b(this, yv7.E);
                yv7.e().b(this, yv7.r4);
                return;
            }
            ((ec9) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // zua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0 = false;
        this.I0.J();
        this.K0.J();
        this.J0.J();
        this.P2.J();
        this.R2.J();
        vd8 vd8Var = this.F1;
        if (vd8Var != null) {
            vd8Var.o1();
        }
        cn cnVar = this.S2;
        if (cnVar != null) {
            cnVar.o(this);
            this.S2 = null;
        }
        en enVar = this.Q2;
        if (enVar != null) {
            enVar.d(this);
            this.Q2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i >= arrayList.size()) {
                yv7.f(this.g2).n(this, yv7.V);
                yv7.f(this.g2).n(this, yv7.H2);
                yv7.f(this.g2).n(this, yv7.E5);
                yv7.f(this.g2).n(this, yv7.s3);
                yv7.f(this.g2).n(this, yv7.G5);
                yv7.f(this.g2).n(this, yv7.M5);
                yv7.f(this.g2).n(this, yv7.e3);
                yv7.f(this.g2).n(this, yv7.o3);
                yv7.f(this.g2).n(this, yv7.E);
                yv7.e().n(this, yv7.r4);
                return;
            }
            ((ec9) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // zua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b1.d.setBounds(0, 0, getMeasuredWidth(), nm.M(72.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x042a  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        float f;
        char c;
        s sVar;
        boolean z;
        float M;
        FrameLayout.LayoutParams layoutParams;
        vc9 vc9Var;
        xd8 xd8Var;
        qkb qkbVar = this.n0;
        if (qkbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = nm.m;
        }
        byte b = 0;
        if (this.o1 && this.D2 == null) {
            this.c2 = ((hkb) this.u1).d.t0;
        } else {
            this.c2 = 0;
        }
        int size = qkbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.c2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.c2 < nm.M(20.0f)) {
            this.c2 = 0;
        }
        int i3 = this.c2;
        vc9 vc9Var2 = this.V2;
        if (vc9Var2 == null || vc9Var2.getReactionsWindow() == null || this.V2.getReactionsWindow().r) {
            vd8 vd8Var = this.F1;
            if (vd8Var != null && (vd8Var.Z0() || this.F1.c4)) {
                int measuredHeight = this.F1.getEmojiView().getMeasuredHeight();
                vd8 vd8Var2 = this.F1;
                if (measuredHeight == 0) {
                    i3 = vd8Var2.getEmojiPadding();
                } else if (vd8Var2.r4) {
                    vd8Var2.S();
                    i3 = this.F1.getStickersExpandedHeight();
                } else {
                    i3 = vd8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.V2.getReactionsWindow().c.animate().translationY(-this.c2).setDuration(250L).setInterpolator(ib.w).start();
            i3 = 0;
        }
        boolean z2 = this.Z1;
        int i4 = this.S1;
        ye8 ye8Var = this.S0;
        byte b2 = 1;
        if (i4 != i3) {
            this.Z1 = false;
            af8 af8Var = this.s1;
            if (i3 <= 0 || !this.o1) {
                f = 8.0f;
                vd8 vd8Var3 = this.F1;
                if (vd8Var3 != null) {
                    qkb.N(this.f1, af8Var.a, vd8Var3.getEditText());
                }
            } else {
                this.Z1 = true;
                this.M2 = false;
                this.X1 = i3;
                if (this.J1 == null) {
                    f = 8.0f;
                    vc9 vc9Var3 = new vc9(1, this.g2, new gw0(this.f0, (byte) 6), getContext(), LaunchActivity.R());
                    this.J1 = vc9Var3;
                    vc9Var3.setHint(ki6.M0(this.i1 ? 2131744116 : 2131743953, null));
                    vc9 vc9Var4 = this.J1;
                    vc9Var4.R0 = true;
                    addView(vc9Var4, this.m0, nqh.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.J1.setDelegate(new fe8(this));
                    this.J1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.J1.setFragment(LaunchActivity.R());
                this.J1.setHint(ki6.M0(this.i1 ? 2131744116 : 2131743953, null));
                ed9 ed9Var = ed9.B;
                if (ed9Var != null) {
                    ed9Var.l = true;
                }
                ed9 ed9Var2 = ed9.C;
                if (ed9Var2 != null) {
                    ed9Var2.l = true;
                }
            }
            vd8 vd8Var4 = this.F1;
            if (vd8Var4 != null) {
                vd8Var4.h2(af8Var.f && !p0(true) && this.Z1, true);
            }
            if (this.Z1 && (xd8Var = this.H2) != null) {
                xd8Var.setVisibility(0);
            }
            if (!this.Z1 && (vc9Var = this.J1) != null) {
                vc9Var.k();
            }
            ye8Var.setEnabled(!this.Z1);
            if (this.F1 != null) {
                nm.Y3(null, !this.Z1, 0.1f, true, true);
            }
            if (this.o1 && this.Z1) {
                qkb qkbVar2 = ((hkb) this.u1).d;
                if (!qkbVar2.y) {
                    qkbVar2.y = true;
                    qkbVar2.U();
                }
            }
            this.S1 = i3;
            ValueAnimator valueAnimator = this.T1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.r2.d();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.l2, i3);
            this.T1 = ofFloat;
            ofFloat.addUpdateListener(new md8(this, b));
            this.T1.addListener(new td8(this, b2));
            boolean z3 = this.Z1;
            ValueAnimator valueAnimator2 = this.T1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.T1.setInterpolator(ib.w);
                qkbVar.j();
            } else {
                valueAnimator2.setDuration(500L);
                this.T1.setInterpolator(h63.h);
            }
            this.T1.start();
            boolean z4 = this.Z1;
            if (z4 != z2) {
                if (z4) {
                    qq qqVar = this.t1;
                    Canvas canvas = (Canvas) qqVar.b;
                    Bitmap bitmap = (Bitmap) qqVar.c;
                    q0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (nm.B(nm.K0(bitmap)) < 0.15f) {
                        canvas.drawColor(ro2.p(-1, yv7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (af8Var.f) {
                        ym5 ym5Var = this.H1;
                        if (ym5Var != null) {
                            if (!ym5Var.c0) {
                                removeView(ym5Var);
                            }
                        }
                        if (!p0(true) && gj7.g1().getInt("taptostoryhighlighthint", 0) < 3) {
                            gj7.g1().edit().putInt("taptostoryhighlighthint", gj7.g1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            ym5 ym5Var2 = new ym5(getContext(), 3);
                            this.H1 = ym5Var2;
                            ym5Var2.v(ki6.M0(2131748452, null));
                            this.H1.setPadding(nm.M(f), 0, nm.M(f), 0);
                            ym5 ym5Var3 = this.H1;
                            ym5Var3.O = Layout.Alignment.ALIGN_OPPOSITE;
                            ym5Var3.u0 = new nd8(this, ym5Var2, b);
                            addView(ym5Var3, nqh.e(-1, 100, 87));
                            this.H1.y();
                            d1();
                        }
                    }
                } else {
                    vd8 vd8Var5 = this.F1;
                    if (vd8Var5 != null) {
                        vd8Var5.getEditField().clearFocus();
                    }
                    ym5 ym5Var4 = this.H1;
                    if (ym5Var4 != null) {
                        ym5Var4.f(true);
                    }
                }
                this.Y1 = true;
            } else {
                this.Y1 = false;
            }
        } else {
            f = 8.0f;
        }
        vd8 vd8Var6 = this.F1;
        if (vd8Var6 != null && vd8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.F1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        ie8 ie8Var = this.G0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ie8Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > nm.M(64.0f);
        this.b2 = z5;
        int M2 = (size - ((z5 ? nm.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.b2) {
            this.o2 = (((-M2) + size) - size2) - nm.M(64.0f);
        } else {
            this.o2 = ((-M2) + size) - size2;
        }
        if (this.b2 != this.a2) {
            ie8Var.setLayoutParams(layoutParams2);
        }
        de8 de8Var = this.A1;
        if (de8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) de8Var.getLayoutParams();
            if (this.b2) {
                layoutParams3.topMargin = nm.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - nm.M(48.0f);
            }
        }
        l77 l77Var = this.F2;
        if (l77Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) l77Var.getLayoutParams();
            boolean z6 = this.b2;
            l77 l77Var2 = this.F2;
            if (z6) {
                c = 0;
                l77Var2.setTextColor(ro2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = nm.M(12.0f) + M2 + size2;
                sVar = this.n2;
                if (sVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) sVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = g59.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = nm.M(64.0f) + i3;
                    }
                }
                z = this.b2;
                me8 me8Var = this.o0;
                LinearLayout linearLayout = this.s0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - nm.M(12.0f)) - nm.M(40.0f);
                    int M3 = this.g1 ? nm.M(40.0f) : nm.M(56.0f);
                    ((FrameLayout.LayoutParams) me8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.a2 != this.b2) {
                        me8Var.setLayoutParams((FrameLayout.LayoutParams) me8Var.getLayoutParams());
                    }
                    me8Var.x0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = nm.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) me8Var.getLayoutParams()).bottomMargin = nm.M(f);
                    if (this.a2 != this.b2) {
                        me8Var.setLayoutParams((FrameLayout.LayoutParams) me8Var.getLayoutParams());
                    }
                    me8Var.x0 = nm.M(f);
                }
                this.z2 = true;
                M = nm.M(48.0f);
                if (this.g0.getVisibility() == 0) {
                    M += nm.M(60.0f);
                }
                if (this.c0.getVisibility() == 0) {
                    M += nm.M(40.0f);
                }
                eh0 eh0Var = ye8Var.b;
                TextView[] textViewArr = ye8Var.c;
                layoutParams = (FrameLayout.LayoutParams) eh0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    ye8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.a2 = this.b2;
            }
            l77Var2.setTextColor(ro2.p(-1, yv7.U2));
            layoutParams4.topMargin = ((M2 + size2) - nm.M(12.0f)) - nm.M(40.0f);
        }
        c = 0;
        sVar = this.n2;
        if (sVar != null) {
        }
        z = this.b2;
        me8 me8Var2 = this.o0;
        LinearLayout linearLayout2 = this.s0;
        if (z) {
        }
        this.z2 = true;
        M = nm.M(48.0f);
        if (this.g0.getVisibility() == 0) {
        }
        if (this.c0.getVisibility() == 0) {
        }
        eh0 eh0Var2 = ye8Var.b;
        TextView[] textViewArr2 = ye8Var.c;
        layoutParams = (FrameLayout.LayoutParams) eh0Var2.getLayoutParams();
        if (layoutParams.rightMargin != M) {
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.a2 = this.b2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.U1 = -1.0f;
        this.z2 = true;
        invalidate();
    }

    public final boolean p0(boolean z) {
        sg6 sg6Var;
        cic l;
        long e = b6f.h(this.g2).e();
        long j = this.f1;
        qkb qkbVar = this.n0;
        if (j >= 0) {
            if (qkbVar == null || (sg6Var = qkbVar.E0) == null || !sg6Var.o()) {
                return false;
            }
            return !z || (l = qkbVar.E0.l()) == null || this.f1 == fj3.n(l) || fj3.n(l) == e || this.f1 == e;
        }
        sg6 sg6Var2 = qkbVar.E0;
        if (sg6Var2 == null || !z) {
            return false;
        }
        cic l2 = sg6Var2.l();
        tub O0 = gj7.w1(this.g2).O0(Long.valueOf(-this.f1));
        if (qkbVar.E0.o() || pe2.w(14, O0)) {
            return l2 == null || this.f1 == fj3.n(l2) || fj3.n(l2) == b6f.h(this.g2).e();
        }
        return false;
    }

    public final void q0(Canvas canvas, int i, int i2) {
        d50 d50Var = this.q2;
        if (((ry) d50Var.e) != null) {
            if (((SurfaceView) d50Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    nm.A0((SurfaceView) d50Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) d50Var.f;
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
        ie8 ie8Var = this.G0;
        canvas.scale(i / ie8Var.getMeasuredWidth(), i2 / ie8Var.getMeasuredHeight());
        this.I0.g(canvas);
        canvas.restore();
    }

    public final void r0(aib aibVar, TL_stories.StoryItem storyItem) {
        xe8 xe8Var = this.u1;
        cib cibVar = new cib(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.f0);
        cibVar.N0(aibVar);
        ms1 ms1Var = cibVar.k1;
        if (ms1Var != null) {
            for (View view : ms1Var.getViewPages()) {
                if (view instanceof xhb) {
                    ((xhb) view).f(false);
                }
            }
        }
        cibVar.H0(true);
        cibVar.M1 = new ed8((Object) this, (Object) storyItem, (byte) 2);
        ((hkb) xe8Var).h(cibVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.J1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        ym5 ym5Var;
        d50 d50Var;
        ry ryVar;
        if (viewGroup != null) {
            ym5 ym5Var2 = this.j0;
            if ((ym5Var2 == null || !ym5Var2.c0) && ((ym5Var = this.k0) == null || !ym5Var.c0)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        me8 me8Var = this.o0;
                        if (childAt == me8Var) {
                            Rect rect = nm.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                ffb ffbVar = me8Var.e0;
                                if (ffbVar.x == 1.0f && !me8Var.v0) {
                                    if (top > ffbVar.getTranslationY() + (me8Var.u0.getTop() - me8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = nm.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.G0 || (d50Var = this.q2) == null || (ryVar = (ry) d50Var.e) == null || !s0(ryVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            ge8 ge8Var = this.N0;
                            if (childAt == ge8Var && ge8Var.b == null && (f < nm.M(60.0f) || f > viewGroup.getMeasuredWidth() - nm.M(60.0f))) {
                                Matrix matrix = ge8Var.e;
                                float[] fArr = ge8Var.f;
                                for (int i2 = 0; i2 < ge8Var.getChildCount(); i2++) {
                                    View childAt2 = ge8Var.getChildAt(i2);
                                    if (childAt2 != ge8Var.d && (childAt2 instanceof fib)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                qd8 qd8Var = this.p0;
                                if (childAt == qd8Var) {
                                    qje qjeVar = qd8Var.f;
                                    ov ovVar = qd8Var.c;
                                    qje qjeVar2 = qd8Var.f;
                                    qjeVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - qd8Var.getX()) - qjeVar2.getX()), (int) ((f2 - qd8Var.getY()) - qjeVar2.getY()))) {
                                        if (qd8Var.j0) {
                                            continue;
                                        } else if (!this.Z1) {
                                            if (f2 <= qd8Var.r() + qd8Var.getY() && ovVar.H(f, (f2 - qd8Var.getY()) - ovVar.getY()) == null) {
                                            }
                                        }
                                    }
                                } else {
                                    if (this.Z1) {
                                        if (childAt == this.F1 && f2 > rect2.top) {
                                        }
                                    }
                                    if (!z) {
                                        if (rect2.contains((int) f, (int) f2)) {
                                            if (!childAt.isClickable()) {
                                            }
                                            if (childAt.isEnabled()) {
                                            }
                                            vd8 vd8Var = this.F1;
                                            if (vd8Var != null && childAt == vd8Var.getRecordCircle()) {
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
        this.g2 = i;
        this.w1 = gj7.w1(i).j0;
        this.O0.b = i;
        vc9 vc9Var = this.J1;
        if (vc9Var != null) {
            vc9Var.setCurrentAccount(i);
            this.J1.m(null, null, true);
        }
        vc9 vc9Var2 = this.V2;
        if (vc9Var2 != null) {
            vc9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(xe8 xe8Var) {
        this.u1 = xe8Var;
    }

    public void setIsVisible(boolean z) {
        if (this.J2 != z) {
            this.J2 = z;
            if (z) {
                this.I0.l1 = 1.0f;
                b0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.o1) {
            this.p2 = z;
            invalidate();
        }
    }

    public void setOffset(float f) {
        boolean z = f == 0.0f;
        if (this.F0 != z) {
            this.F0 = z;
            this.G0.invalidate();
            if (this.o1 && this.n0.a && Build.VERSION.SDK_INT < 33) {
                bv6 bv6Var = this.z3;
                if (z) {
                    nm.r(bv6Var);
                    nm.i3(bv6Var, 250L);
                } else {
                    nm.r(bv6Var);
                    qkb qkbVar = ((hkb) this.u1).d;
                    qkbVar.o1 = true;
                    qkbVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.v1 != z) {
            this.v1 = z;
            tm tmVar = this.I0;
            if (z) {
                tmVar.v0();
                tmVar.x0 = false;
            } else {
                tmVar.u0(false);
                tmVar.x0 = true;
            }
            this.B0 = 0L;
            this.G0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        ie8 ie8Var = this.G0;
        float x2 = view.getX() + ie8Var.getX() + x;
        float y = view.getY() + ie8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        wdb wdbVar;
        qkb qkbVar = this.n0;
        return (qkbVar == null || (wdbVar = qkbVar.R0) == null || wdbVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        qzc b2;
        return u0() && (b2 = gj7.w1(this.g2).b2(Long.valueOf(this.n0.R0.d))) != null && b2.bot && b2.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.H3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-nm.M(8.0f)) * this.H3;
        ye8 ye8Var = this.S0;
        ye8Var.setTranslationY(f);
        ye8Var.setAlpha(1.0f - this.H3);
        float f2 = (-nm.M(8.0f)) * this.H3;
        ImageView imageView = this.a0;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.H3);
        float f3 = (-nm.M(8.0f)) * this.H3;
        ImageView imageView2 = this.b0;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.H3);
        float f4 = (-nm.M(8.0f)) * this.H3;
        a6 a6Var = this.c0;
        a6Var.setTranslationY(f4);
        a6Var.setAlpha((1.0f - this.H3) * this.I2);
        de8 de8Var = this.A1;
        if (de8Var != null) {
            de8Var.setTranslationY(nm.M(8.0f) * this.H3);
            this.A1.setAlpha(1.0f - this.H3);
        }
        dib dibVar = this.g0;
        if (dibVar != null) {
            dibVar.setTranslationY((-nm.M(8.0f)) * this.H3);
            dibVar.setAlpha(1.0f - this.H3);
        }
        this.o0.setAlpha(1.0f - this.H3);
        xe8 xe8Var = this.u1;
        float f5 = xe8Var == null ? 0.0f : ((hkb) xe8Var).d.Z;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        de8 de8Var2 = this.h0;
        if (de8Var2 != null) {
            de8Var2.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.r0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        de8 de8Var3 = this.t0;
        if (de8Var3 != null) {
            de8Var3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        vd8 vd8Var = this.F1;
        if (vd8Var != null) {
            vd8Var.setAlpha(1.0f - this.H3);
            invalidate();
        }
        this.G0.invalidate();
    }

    public final void y0(id9 id9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        af8 af8Var = this.s1;
        TL_stories.StoryItem storyItem = af8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && id9Var == null) {
            V();
            this.w1.i0(this.f1, af8Var.a, null);
        } else if (id9Var == null) {
            dqb dqbVar = (dqb) sy6.e0(this.g2).r.get("❤");
            if (dqbVar != null) {
                this.T2 = false;
                TLRPC.Document document = dqbVar.around_animation;
                String a = ed9.a();
                yt5 b = yt5.b(document);
                ImageReceiver imageReceiver = this.P2;
                imageReceiver.b0(b, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.U2 = true;
                this.w1.i0(this.f1, af8Var.a, id9.b(dqbVar));
            }
        } else {
            V();
            this.w1.i0(this.f1, af8Var.a, id9Var);
        }
        TL_stories.StoryItem storyItem2 = af8Var.a;
        de8 de8Var = this.h0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.i0.setReaction(null);
            de8Var.setContentDescription(ki6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.i0.setReaction(id9.e(reaction));
            de8Var.setContentDescription(ki6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.h1 && z2) {
            TL_stories.StoryItem storyItem3 = af8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new esc();
            }
            dsc dscVar = af8Var.a.views;
            int i = dscVar.reactions_count + (z ? 1 : -1);
            dscVar.reactions_count = i;
            if (i < 0) {
                dscVar.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = af8Var.a;
        ld9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        sg6 sg6Var;
        if (this.r3 == null) {
            qkb qkbVar = this.n0;
            if (qkbVar != null && (sg6Var = qkbVar.E0) != null) {
                if (sg6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            o6d P1 = gj7.w1(this.g2).P1(this.f1, true);
            this.r3 = P1;
            vd8 vd8Var = this.F1;
            if (vd8Var == null || P1 == null) {
                return;
            }
            vd8Var.O2(true);
        }
    }
}
