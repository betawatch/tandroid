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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class tg8 extends uwa implements ax7 {
    public static final /* synthetic */ int I3 = 0;
    public long A0;
    public vf8 A1;
    public bn5 A2;
    public final sn A3;
    public long B0;
    public zo2 B1;
    public final go8 B2;
    public final sn B3;
    public boolean C0;
    public o58 C1;
    public boolean C2;
    public final sn C3;
    public boolean D0;
    public p58 D1;
    public tf8 D2;
    public float D3;
    public boolean E0;
    public pr7 E1;
    public FrameLayout E2;
    private final Path E3;
    public boolean F0;
    public nf8 F1;
    public r87 F2;
    public boolean F3;
    public final ag8 G0;
    public a12 G1;
    public boolean G2;
    public ValueAnimator G3;
    public final FrameLayout H0;
    public an5 H1;
    public pf8 H2;
    public float H3;
    public final tm I0;
    public ValueAnimator I1;
    public float I2;
    public final ImageReceiver J0;
    public ne9 J1;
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
    public final yf8 N0;
    public gib N1;
    public boolean N2;
    public final sz3 O0;
    public ViewPropertyAnimator O1;
    public boolean O2;
    public dda P0;
    public final in0 P1;
    public final ImageReceiver P2;
    public float Q0;
    public final in0 Q1;
    public en Q2;
    public final sd0 R0;
    public final Paint R1;
    public final ImageReceiver R2;
    public final qg8 S0;
    public int S1;
    public cn S2;
    public final hib T0;
    public ValueAnimator T1;
    public boolean T2;
    public cmi U0;
    public float U1;
    public boolean U2;
    public int V0;
    public float V1;
    public ne9 V2;
    public a8 W0;
    public float W1;
    public boolean W2;
    public og8 X0;
    public int X1;
    public float X2;
    public flc Y0;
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
    public final rg8 b1;
    public boolean b2;
    public int b3;
    public final a6 c0;
    public final uw9 c1;
    public int c2;
    public int c3;
    public final lc9 d0;
    public ArrayList d1;
    public final int d2;
    public bf8 d3;
    public final ImageView e0;
    public int e1;
    public TextView e2;
    public float e3;
    public final y73 f0;
    public long f1;
    public r02 f2;
    public boolean f3;
    public final yjb g0;
    public boolean g1;
    public int g2;
    public d57 g3;
    public final vf8 h0;
    public boolean h1;
    public int h2;
    public a8 h3;
    public bgb i0;
    public boolean i1;
    public boolean i2;
    public a8 i3;
    public an5 j0;
    public boolean j1;
    public u91 j2;
    public final kn0 j3;
    public an5 k0;
    public boolean k1;
    public boolean k2;
    public final e75 k3;
    public an5 l0;
    public long l1;
    public float l2;
    public final bn0 l3;
    public int m0;
    public final float m1;
    public x51 m2;
    public ujd m3;
    public final lmb n0;
    public int n1;
    public s n2;
    public ki1 n3;
    public final eg8 o0;
    public boolean o1;
    public int o2;
    public long o3;
    public final if8 p0;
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
    public i9d r3;
    public final LinearLayout s0;
    public final sg8 s1;
    public final sn s2;
    public final bf8 s3;
    public final vf8 t0;
    public final qq t1;
    public final sn t2;
    public int t3;
    public uo u0;
    public pg8 u1;
    public float u2;
    public final bf8 u3;
    public uo v0;
    public boolean v1;
    public long v2;
    public final ArrayList v3;
    public sn w0;
    public xfb w1;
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
    public final hw6 z3;

    /* JADX WARN: Multi-variable type inference failed */
    public tg8(Context context, final lmb lmbVar, rg8 rg8Var, y73 y73Var) {
        super(context, null);
        this.F0 = true;
        this.L0 = new ArrayList();
        this.V0 = -5;
        this.m1 = 1.0f;
        sg8 sg8Var = new sg8(this);
        this.s1 = sg8Var;
        this.U1 = -1.0f;
        this.V1 = -1.0f;
        this.W1 = -1.0f;
        this.d2 = ConnectionsManager.generateClassGuid();
        this.s2 = new sn(this);
        this.t2 = new sn(this);
        go8 go8Var = new go8();
        this.B2 = go8Var;
        this.I2 = 1.0f;
        this.s3 = new bf8(this, (byte) 0);
        this.u3 = new bf8(this, (byte) 1);
        this.v3 = new ArrayList();
        this.w3 = new ArrayList();
        this.z3 = new hw6(this, (byte) 11);
        this.A3 = new sn(this);
        this.B3 = new sn(this);
        this.C3 = new sn(this);
        this.E3 = new Path();
        go8Var.E = new v87((Object) this, (byte) 7);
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
        this.R0 = new sd0((ule) null);
        this.n0 = lmbVar;
        this.b1 = rg8Var;
        this.t1 = rg8Var.g;
        this.w1 = mk7.w1(t9f.w0).S1();
        rg8Var.l.setColor(-16777216);
        this.R1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.f0 = y73Var;
        setClipChildren(false);
        yf8 yf8Var = new yf8(this, context, this.G0, y73Var, lmbVar);
        this.N0 = yf8Var;
        bn0 bn0Var = new bn0(0.8f, yle.De, y73Var);
        this.l3 = bn0Var;
        a75 a75Var = new a75();
        a75Var.a(so2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !apa.e()) {
            this.k3 = null;
        } else {
            e75 e75Var = new e75(a75Var);
            this.k3 = e75Var;
            e75Var.l(nm.M(8.0f));
            a75Var = e75Var;
        }
        tjf tjfVar = new tjf(this);
        kn0 kn0Var = new kn0(a75Var, a75Var, a75Var);
        kn0Var.h = tjfVar;
        kn0Var.i = this;
        this.j3 = kn0Var;
        this.P1 = kn0Var.c(this, bn0Var, false);
        in0 c = kn0Var.c(this, bn0Var, false);
        this.Q1 = c;
        c.v(nm.M(32.0f));
        ag8 ag8Var = new ag8(this, context, rg8Var, lmbVar);
        this.G0 = ag8Var;
        ag8Var.setClipChildren(false);
        this.O0 = new sz3(this.g2, ag8Var);
        ag8Var.addView(yf8Var, euh.c(-1.0f, -1));
        eg8 eg8Var = new eg8(this, getContext(), lmbVar.H, lmbVar, y73Var);
        this.o0 = eg8Var;
        eg8Var.e0.setOnClickListener(new cf8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.r0 = imageView;
        imageView.setImageDrawable(rg8Var.m);
        int M = nm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new cf8(this, (byte) 2));
        imageView.setContentDescription(fj6.M0(2131744982, null));
        u0i.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(rg8Var.n);
        imageView2.setPadding(M, M, M, M);
        vf8 vf8Var = new vf8(this, getContext(), (byte) 1);
        this.t0 = vf8Var;
        uo uoVar = this.v0;
        if (uoVar != null) {
            uoVar.setCallback(vf8Var);
        }
        vf8Var.setWillNotDraw(false);
        vf8Var.setOnClickListener(new cf8(this, (byte) 3));
        vf8 vf8Var2 = new vf8(this, getContext(), (byte) 2);
        this.h0 = vf8Var2;
        uo uoVar2 = this.u0;
        if (uoVar2 != null) {
            uoVar2.setCallback(vf8Var2);
        }
        vf8Var2.setWillNotDraw(false);
        vf8Var2.setOnClickListener(new cf8(this, (byte) 4));
        vf8Var2.setOnLongClickListener(new u0(this, lmbVar, (byte) 6));
        bgb bgbVar = new bgb(context, rg8Var);
        this.i0 = bgbVar;
        bgbVar.setPadding(M, M, M, M);
        vf8Var2.addView(this.i0, euh.e(40, 40, 3));
        vf8Var.addView(imageView2, euh.e(40, 40, 3));
        u0i.b(vf8Var2, 0.3f, 5.0f);
        u0i.b(vf8Var, 0.3f, 5.0f);
        final byte b = 1;
        tmVar.C1 = true;
        tmVar.n0(ag8Var);
        uw9 uw9Var = new uw9(10);
        this.c1 = uw9Var;
        ag8Var.setOutlineProvider(uw9Var);
        ag8Var.setClipToOutline(true);
        addView(ag8Var);
        qg8 qg8Var = new qg8(context, sg8Var);
        this.S0 = qg8Var;
        qg8Var.setOnClickListener(new View.OnClickListener(this) { // from class: df8
            public final /* synthetic */ tg8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                lmb lmbVar2 = lmbVar;
                tg8 tg8Var = this.b;
                switch (b2) {
                    case 0:
                        if (!tg8Var.s1.h()) {
                            tg8Var.R0(true);
                            break;
                        } else {
                            lmbVar2.T();
                            if (!lmb.G1) {
                                mk7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            tg8Var.c0.setContentDescription(fj6.M0(!lmb.G1 ? 2131747915 : 2131743264, null));
                            break;
                        }
                    default:
                        long j = t9f.h(tg8Var.g2).n;
                        long j2 = tg8Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                lmbVar2.L(yv1.ra(j2));
                                break;
                            } else {
                                lmbVar2.L(ProfileActivity.m3(j2));
                                break;
                            }
                        } else {
                            Bundle i = y69.i(1, TeXSymbolParser.TYPE_ATTR);
                            i.putLong("dialog_id", tg8Var.f1);
                            lmbVar2.L(new gu6(i, null));
                            break;
                        }
                }
            }
        });
        ag8Var.addView(qg8Var, euh.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, euh.r(40, 40, 5));
        linearLayout.addView(vf8Var, euh.r(40, 40, 5));
        linearLayout.addView(vf8Var2, euh.r(40, 40, 5));
        addView(linearLayout, euh.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.a0 = imageView3;
        imageView3.setImageDrawable(rg8Var.q);
        imageView3.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        imageView3.setBackground(yle.d0(-1, 1, -1));
        imageView3.setContentDescription(fj6.M0(2131754834, null));
        ag8Var.addView(imageView3, euh.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.b0 = imageView4;
        imageView4.setImageDrawable(rg8Var.r);
        imageView4.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        imageView4.setBackground(yle.d0(-1, 1, -1));
        imageView4.setContentDescription(fj6.M0(2131754803, null));
        ag8Var.addView(imageView4, euh.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new cr6(lmbVar, (byte) 15));
        imageView3.setOnClickListener(new yi(this, y73Var, lmbVar, context, rg8Var, (byte) 11));
        a6 a6Var = new a6(context, (byte) 27);
        this.c0 = a6Var;
        ag8Var.addView(a6Var, euh.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        lc9 lc9Var = new lc9(context);
        this.d0 = lc9Var;
        lc9Var.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
        a6Var.addView(lc9Var);
        ImageView imageView5 = new ImageView(context);
        this.e0 = imageView5;
        imageView5.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
        imageView5.setImageDrawable(rg8Var.t);
        a6Var.addView(imageView5);
        imageView5.setVisibility(8);
        yjb yjbVar = new yjb(context);
        this.g0 = yjbVar;
        yjbVar.setOnClickListener(new cf8(this, (byte) 0));
        ag8Var.addView(yjbVar, euh.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b2 = 0;
        a6Var.setOnClickListener(new View.OnClickListener(this) { // from class: df8
            public final /* synthetic */ tg8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                lmb lmbVar2 = lmbVar;
                tg8 tg8Var = this.b;
                switch (b22) {
                    case 0:
                        if (!tg8Var.s1.h()) {
                            tg8Var.R0(true);
                            break;
                        } else {
                            lmbVar2.T();
                            if (!lmb.G1) {
                                mk7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            tg8Var.c0.setContentDescription(fj6.M0(!lmb.G1 ? 2131747915 : 2131743264, null));
                            break;
                        }
                    default:
                        long j = t9f.h(tg8Var.g2).n;
                        long j2 = tg8Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                lmbVar2.L(yv1.ra(j2));
                                break;
                            } else {
                                lmbVar2.L(ProfileActivity.m3(j2));
                                break;
                            }
                        } else {
                            Bundle i = y69.i(1, TeXSymbolParser.TYPE_ATTR);
                            i.putLong("dialog_id", tg8Var.f1);
                            lmbVar2.L(new gu6(i, null));
                            break;
                        }
                }
            }
        });
        this.T0 = new hib(this, rg8Var);
        ag8Var.addView(eg8Var, euh.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.q0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        if8 if8Var = new if8(this, context, lmbVar, lmbVar.w, view, frameLayout, lmbVar);
        this.p0 = if8Var;
        ag8Var.addView(view, euh.e(-1, ex7.d3, 87));
        ag8Var.addView(if8Var, euh.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        ag8Var.addView(frameLayout, euh.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = nm.M(20.0f);
        int p = so2.p(-1, 100);
        a6Var.setBackground(yle.h0(M2, M2, M2, M2, 0, p, p));
        int M3 = nm.M(20.0f);
        int p2 = so2.p(-1, 100);
        imageView3.setBackground(yle.h0(M3, M3, M3, M3, 0, p2, p2));
        int M4 = nm.M(20.0f);
        int p3 = so2.p(-1, 100);
        imageView4.setBackground(yle.h0(M4, M4, M4, M4, 0, p3, p3));
        int M5 = nm.M(20.0f);
        int p4 = so2.p(-1, 100);
        imageView.setBackground(yle.h0(M5, M5, M5, M5, 0, p4, p4));
        int M6 = nm.M(20.0f);
        int p5 = so2.p(-1, 100);
        vf8Var2.setBackground(yle.h0(M6, M6, M6, M6, 0, p5, p5));
        int M7 = nm.M(20.0f);
        int p6 = so2.p(-1, 100);
        vf8Var.setBackground(yle.h0(M7, M7, M7, M7, 0, p6, p6));
        hke hkeVar = eg8Var.c0;
        View m = hkeVar.m(context);
        nm.F2(m);
        addView(m);
        hkeVar.D = new at1(this, (byte) 2);
        hkeVar.Q(this);
    }

    public static void K0(wfb wfbVar, ImageReceiver imageReceiver, String str) {
        if (wfbVar.s) {
            imageReceiver.W(null, null, au5.g(wfbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.X(au5.g(wfbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j5 getAccountInstance() {
        return j5.a(this.g2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.s2.c;
        dea deaVar = this.n0.x;
        return (1.0f - (deaVar == null ? 0.0f : deaVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        lmb lmbVar;
        if (!this.s1.f || (lmbVar = this.n0) == null || lmbVar.E0 == null || p0(true)) {
            return 0L;
        }
        return lmbVar.E0.m();
    }

    public final boolean A0() {
        nf8 nf8Var = this.F1;
        if (nf8Var == null) {
            return false;
        }
        boolean z = nf8Var.r3;
        if (z) {
            nf8Var.n2();
        }
        nm.i3(new bf8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        hf8 hf8Var;
        dz0 dz0Var;
        int i;
        mk7.g1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.F1.getTextWithEntities();
        long e = t9f.h(this.g2).e();
        ukc l = this.n0.E0.l();
        if (l != null) {
            e = gj3.n(l);
        }
        Context context = getContext();
        int i2 = this.g2;
        String r = gj3.r(i2, this.f1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.o3;
        hf8 hf8Var2 = new hf8(this, (byte) 0);
        y73 y73Var = new y73();
        dz0 dz0Var2 = new dz0(1, (ule) y73Var, context, false);
        dz0Var2.D();
        dz0Var2.x0 = false;
        LinearLayout j3 = y69.j(context, 1);
        dz0Var2.Q = j3;
        int[] iArr = mk7.w1(i2).Z3;
        CharSequence k0 = dc7.k0(textWithEntities, false, false, new TextPaint());
        if (k0 instanceof Spannable) {
            Spannable spannable = (Spannable) k0;
            j = j2;
            hf8Var = hf8Var2;
            dz0Var = dz0Var2;
            i = ((nn[]) spannable.getSpans(0, k0.length(), nn.class)).length + ((lz3[]) spannable.getSpans(0, k0.length(), lz3.class)).length;
        } else {
            j = j2;
            hf8Var = hf8Var2;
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
        View w61Var = new w61(null, context, true);
        mg6 mg6Var = new mg6();
        mg6Var.c = e;
        mg6Var.f = textWithEntities;
        mg6Var.g = jArr[0];
        hg6 hg6Var = new hg6(i2, context, true);
        LinearLayout j4 = y69.j(context, 0);
        ie ieVar = new ie(context, fj6.M0(2131748450, null), y73Var);
        j4.addView(ieVar, euh.q(-1, -1, 1.0f, ex7.w1, 0, 0, 5, 0));
        ie ieVar2 = new ie(context, fj6.M0(2131748451, null), y73Var);
        j4.addView(ieVar2, euh.q(-1, -1, 1.0f, ex7.w1, 5, 0, 5, 0));
        ie ieVar3 = new ie(context, fj6.M0(2131748452, null), y73Var);
        j4.addView(ieVar3, euh.q(-1, -1, 1.0f, ex7.w1, 5, 0, 0, 0));
        sm5 sm5Var = new sm5(context, y73Var, r6);
        hf8 hf8Var3 = hf8Var;
        ubf[] ubfVarArr = {new rm5(jArr, w61Var, new to2[1], mg6Var, hg6Var, i2, ieVar, ieVar2, ieVar3, sm5Var, new boolean[]{true}, (byte) 0)};
        hg6Var.set(mg6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = mk7.w1(i2).r4.d3.f();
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
        sm5Var.i0 = iArr5;
        sm5Var.setValue((int) jArr[0]);
        j3.addView(sm5Var, euh.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        ubfVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j3.addView(j4, euh.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = yle.d5;
        TextView b = s3i.b(context, 20.0f, i10, true, y73Var);
        y69.p(b, 17, null, 2131748447);
        j3.addView(b, euh.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = s3i.b(context, 14.0f, i10, false, y73Var);
        b2.setGravity(17);
        y69.q(null, null, 2131748448, new Object[]{r}, b2);
        j3.addView(b2, euh.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j3.addView(hg6Var, euh.t(-2, -2, 17, 42, 22, 42, 20));
        j3.addView(w61Var, euh.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        dz0Var.show();
        w61Var.setOnClickListener(new l35(hf8Var3, jArr, dz0Var, (byte) 4));
    }

    public final void C0() {
        sg8 sg8Var = this.s1;
        if (sg8Var.a == null) {
            return;
        }
        cde cdeVar = new cde();
        cdeVar.id = sg8Var.a.id;
        cdeVar.peer = mk7.w1(this.g2).n1(this.f1);
        ConnectionsManager.getInstance(this.g2).sendRequest(cdeVar, new uf8());
    }

    public final void D0() {
        if (this.F1 == null) {
            return;
        }
        d0();
        this.m2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.m2.X0(-1, true);
        x51 x51Var = this.m2;
        x51Var.d1 = this.f1;
        x51Var.v0();
        this.m2.j0().setText(this.F1.getFieldText());
        ((cmb) this.u1).h(this.m2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.f1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        g0c U0 = mk7.w1(this.g2).U0(this.f1);
        if (U0 != null) {
            bundle.putInt("message_id", U0.top_message);
        }
        this.n0.L(new yv1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((m0a) r5).X == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((g0a) r5).e0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        wg6 wg6Var;
        po8 po8Var;
        po8 po8Var2;
        if (!this.o1) {
            this.q2.e = null;
            return;
        }
        sg8 sg8Var = this.s1;
        if (!sg8Var.f) {
            if (!sg8Var.e) {
                ug4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((cmb) this.u1).c(null, null, 0L, this.q2);
                d50 d50Var = this.q2;
                d50Var.e = null;
                d50Var.a = false;
                return;
            }
            if (sg8Var.c() == null || !new File(this.s1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.s1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.f1;
                    try {
                        document2 = xfb.B(this.g2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.s1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = pg4.I(this.g2).H(this.s1.a);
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
                            sb.append(URLEncoder.encode(pg4.D(document2), "UTF-8"));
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
                            Uri parse = Uri.parse("tg://" + pg4.t(null, document2) + sb.toString());
                            ug4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.v2 = (long) (dc7.K0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((cmb) this.u1).c(document, uri, j, this.q2);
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
                ug4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.v2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                ug4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((cmb) this.u1).c(document, uri, j, this.q2);
            this.G0.invalidate();
            return;
        }
        pg8 pg8Var = this.u1;
        TL_stories.StoryItem storyItem3 = sg8Var.a;
        long j2 = this.f1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        y6c y6cVar = tL_messageMediaVideoStream.call;
        d50 d50Var2 = this.q2;
        cmb cmbVar = (cmb) pg8Var;
        cmbVar.i(true, true);
        wg6 wg6Var2 = cmbVar.d.E0;
        if (wg6Var2 == null || wg6Var2.b != j2 || !wg6Var2.i(y6cVar)) {
            xg6 xg6Var = cmbVar.d.H0;
            if (xg6Var != null) {
                xg6Var.e(j2, null);
                xg6 xg6Var2 = cmbVar.d.H0;
                xg6Var2.getClass();
                ble bleVar = xg6Var2.c;
                if (bleVar != null) {
                    bleVar.a();
                }
                dh6 dh6Var = xg6Var2.e;
                if (dh6Var != null) {
                    if (dh6Var.d != 0 || dh6Var.e != 0) {
                        dh6Var.e = 0;
                        dh6Var.d = 0;
                        dh6Var.requestLayout();
                    }
                    u91 u91Var = xg6Var2.f;
                    u91Var.c = null;
                    u91Var.invalidate();
                }
                xg6Var2.y = false;
                xg6Var2.f(false, false);
            }
            ah6 ah6Var = ah6.H;
            if (ah6Var == null || ah6Var.b == null || (po8Var2 = ah6Var.a) == null || !po8Var2.g() || !ah6Var.b.i(y6cVar)) {
                wg6Var = null;
            } else {
                wg6Var = ah6Var.b;
                if (ah6Var.a != null) {
                    no8 no8Var = ah6Var.e;
                    ah6Var.e = null;
                    zg6 zg6Var = ah6Var.d;
                    if (zg6Var != null) {
                        zg6Var.a = null;
                    }
                    ch6 ch6Var = ah6Var.f;
                    ah6Var.f = null;
                    ah6Var.a.a(new ca5((Object) no8Var, (Object) ch6Var, (byte) 10));
                }
            }
            lmb lmbVar = cmbVar.d;
            wg6 wg6Var3 = lmbVar.E0;
            if (wg6Var3 != null && wg6Var3 != wg6Var) {
                if (wg6Var3.n || ah6.a(wg6Var3)) {
                    if (wg6Var == null) {
                        lmb lmbVar2 = cmbVar.d;
                        xg6 xg6Var3 = lmbVar2.H0;
                        wg6 wg6Var4 = lmbVar2.E0;
                        if (wg6Var4 instanceof m0a) {
                            dh6 dh6Var2 = xg6Var3.e;
                            if (dh6Var2 != null) {
                            }
                        } else if (wg6Var4 instanceof g0a) {
                            ble bleVar2 = xg6Var3.c;
                            if (bleVar2 == null) {
                                bleVar2 = null;
                            }
                            if (bleVar2 != null) {
                            }
                        } else {
                            xg6Var3.getClass();
                        }
                    }
                    cmbVar.d.E0.d();
                } else {
                    cmbVar.d.E0.h();
                }
                lmbVar = cmbVar.d;
                lmbVar.E0 = null;
            }
            if (wg6Var != null) {
                lmbVar.E0 = wg6Var;
            }
            ah6 ah6Var2 = ah6.H;
            if (ah6Var2 != null && (po8Var = ah6Var2.a) != null && po8Var.g()) {
                ah6Var2.a.b();
            }
            lmb lmbVar3 = cmbVar.d;
            kmb kmbVar = lmbVar3.D0;
            if (kmbVar != null) {
                kmbVar.release(null);
                lmbVar3 = cmbVar.d;
                lmbVar3.D0 = null;
            }
            d50 d50Var3 = lmbVar3.J0;
            if (d50Var3 != null) {
                d50Var3.c = null;
                d50Var3.b = null;
                d50Var3.a = false;
                d50Var3.e = null;
                d50Var3.f = null;
                d50Var3.d = null;
                d50Var3.m();
                lmbVar3 = cmbVar.d;
                lmbVar3.J0 = null;
            }
            if (lmbVar3.E0 == null) {
                wg6 wg6Var5 = wg6.Q;
                if (wg6Var5 == null || !wg6Var5.i(y6cVar)) {
                    lmb lmbVar4 = cmbVar.d;
                    lmbVar4.E0 = wg6.g(cmbVar.c, lmbVar4.h, storyItem3, j2, i, z, y6cVar, false, false);
                } else {
                    cmbVar.d.E0 = wg6.Q;
                }
            }
            lmb lmbVar5 = cmbVar.d;
            lmbVar5.H0.a(lmbVar5.E0);
            lmb lmbVar6 = cmbVar.d;
            wg6 wg6Var6 = lmbVar6.E0;
            ah6 ah6Var3 = ah6.H;
            if (ah6Var3 == null) {
                ah6Var3 = new ah6();
                ah6.H = ah6Var3;
            }
            po8 po8Var3 = ah6Var3.a;
            if (po8Var3 != null && po8Var3.f()) {
                po8 po8Var4 = ah6Var3.a;
                if (po8Var4.c != 0) {
                    if (ah6Var3.b != wg6Var6) {
                        po8Var4.b();
                    }
                    lmb lmbVar7 = cmbVar.d;
                    lmbVar7.J0 = d50Var2;
                    d50Var2.a = false;
                    d50Var2.e = lmbVar7.C0;
                    d50Var2.f = lmbVar7.H0.getVideoTextureView();
                    lmb lmbVar8 = cmbVar.d;
                    d50 d50Var4 = lmbVar8.J0;
                    xg6 xg6Var4 = lmbVar8.H0;
                    xg6Var4.getClass();
                    d50Var4.d = null;
                    d50Var4.b = lmbVar8.E0;
                    xg6Var4.e(j2, d50Var4);
                    cmbVar.d.J0.m();
                }
            }
            ah6Var3.c = lmbVar6;
            ah6Var3.c(wg6Var6);
            po8 po8Var5 = ah6Var3.a;
            if (po8Var5 == null || !po8Var5.f()) {
                ah6Var3.a = xe3.b().h(ah6Var3);
            }
            yg6 yg6Var = ah6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.N1;
            LaunchActivity launchActivity2 = ah6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.d1.remove(yg6Var);
                }
                ah6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.d1.add(yg6Var);
                }
            }
            ah6Var3.a.e();
            lmb lmbVar72 = cmbVar.d;
            lmbVar72.J0 = d50Var2;
            d50Var2.a = false;
            d50Var2.e = lmbVar72.C0;
            d50Var2.f = lmbVar72.H0.getVideoTextureView();
            lmb lmbVar82 = cmbVar.d;
            d50 d50Var42 = lmbVar82.J0;
            xg6 xg6Var42 = lmbVar82.H0;
            xg6Var42.getClass();
            d50Var42.d = null;
            d50Var42.b = lmbVar82.E0;
            xg6Var42.e(j2, d50Var42);
            cmbVar.d.J0.m();
        }
        this.G0.invalidate();
    }

    public final void G0() {
        sg8 sg8Var = this.s1;
        TL_stories.StoryItem storyItem = sg8Var.a;
        if ((storyItem == null && sg8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = sg8Var.f();
        boolean z = sg8Var.e;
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
                ug4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String V0 = nm.V0(parse);
                if (z21.b) {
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
                            oha.S(getAccountInstance(), null, null, parse, null, null, this.f1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            oha.S(getAccountInstance(), V0, str2, null, null, null, this.f1, null, null, storyItem, null, true, null, null);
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
        if (z21.b) {
        }
        str2 = V02;
        if (z) {
        }
    }

    public final void I0(long j, boolean z) {
        if (this.o1 != z) {
            this.o1 = z;
            lc9 lc9Var = this.d0;
            if (z) {
                if (this.n0.a && Build.VERSION.SDK_INT < 33) {
                    lmb lmbVar = ((cmb) this.u1).d;
                    lmbVar.o1 = true;
                    lmbVar.U();
                    hw6 hw6Var = this.z3;
                    nm.r(hw6Var);
                    nm.i3(hw6Var, 100L);
                }
                F0(j);
                X0();
                lc9Var.setAnimation(this.b1.u);
                this.o1 = true;
                this.S0.a.getImageReceiver().t0(true, true);
                sg8 sg8Var = this.s1;
                if (sg8Var.a != null) {
                    ug4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + sg8Var.a.id + " " + sg8Var.d());
                }
            } else {
                Z();
                lc9Var.a();
                this.P0 = null;
                this.p2 = false;
                this.s2.f(true, 0.0f);
                this.G0.invalidate();
                invalidate();
                a0();
                lmb lmbVar2 = ((cmb) this.u1).d;
                lmbVar2.L0 = false;
                lmbVar2.U();
            }
            this.I0.R(this.o1 ? 3 : 2);
            this.J0.R(this.o1 ? 2 : 0);
            this.K0.R(this.o1 ? 2 : 0);
            if (this.g1 || this.h1) {
                xfb xfbVar = this.w1;
                long j2 = this.f1;
                boolean z2 = this.o1;
                sp6 sp6Var = xfbVar.m;
                ckf ckfVar = (ckf) sp6Var.f(j2);
                if (ckfVar == null) {
                    ckfVar = new ckf(xfbVar.a, j2, xfbVar);
                    sp6Var.k(j2, ckfVar);
                }
                ckfVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.f1 != j) {
            sg8 sg8Var = this.s1;
            sg8Var.b = null;
            sg8Var.a = null;
        }
        this.f1 = j;
        this.d1 = null;
        Y(i);
        flc flcVar = this.n0.T0;
        xfb xfbVar = this.w1;
        boolean z = true;
        if (flcVar != null) {
            xfbVar.U(flcVar, true);
            return;
        }
        flc x = xfbVar.x(j);
        if (x == null) {
            x = xfbVar.y(j);
        } else {
            z = false;
        }
        xfbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.p3 && this.q3 == z2) {
            return;
        }
        this.p3 = j;
        this.q3 = z2;
        qg8 qg8Var = this.S0;
        if (j < 0) {
            bxb O0 = mk7.w1(this.g2).O0(Long.valueOf(-j));
            eh0 eh0Var = qg8Var.b;
            eh0 eh0Var2 = qg8Var.b;
            eh0Var.l(nm.E2(O0 == null ? "" : O0.title), false);
            if (O0 == null || !O0.verified) {
                eh0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(ex7.d4);
            wo2 wo2Var = new wo2(mutate, null);
            wo2Var.x = true;
            int M = nm.M(16.0f);
            int M2 = nm.M(16.0f);
            wo2Var.h = M;
            wo2Var.n = M2;
            eh0Var2.i(wo2Var);
            return;
        }
        if (this.g1 && !z2) {
            qg8Var.b.l(fj6.M0(2131745164, null), false);
            qg8Var.b.i(null);
            return;
        }
        k2d b2 = mk7.w1(this.g2).b2(Long.valueOf(j));
        if (b2 == null || !b2.verified) {
            qg8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(ex7.d4);
            wo2 wo2Var2 = new wo2(mutate2, null);
            wo2Var2.x = true;
            int M3 = nm.M(16.0f);
            int M4 = nm.M(16.0f);
            wo2Var2.h = M3;
            wo2Var2.n = M4;
            qg8Var.b.i(wo2Var2);
        }
        if (b2 != null) {
            qg8Var.b.l(oz3.m(nm.E2(jx2.n(b2)), qg8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            qg8Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, dda ddaVar) {
        this.Q0 = f;
        this.e3 = 1.0f / f2;
        if (this.P0 != ddaVar) {
            this.P0 = ddaVar;
            if (ddaVar != null) {
                ImageReceiver imageReceiver = ddaVar.a;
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
        sg8 sg8Var = this.s1;
        if (sg8Var.a != null) {
            lmb lmbVar = this.n0;
            if (lmbVar.f != null) {
                String b = sg8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.N1.startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744266, null)), 500);
                    return;
                }
                tf8 tf8Var = new tf8(this, lmbVar.f.getContext(), b, b, mk7.w1(this.g2).p5() && (!(this.h1 || faf.C(this.f1)) || qe2.t0(this.h1 ? mk7.w1(this.g2).O0(Long.valueOf(-this.f1)) : null)), new gw0(this.f0, (byte) 5));
                this.D2 = tf8Var;
                tf8Var.c2 = true;
                TL_stories.StoryItem storyItem = sg8Var.a;
                storyItem.dialogId = this.f1;
                tf8Var.z2 = storyItem;
                tf8Var.m2 = new xa8((Object) this, (byte) 2);
                ((cmb) this.u1).h(tf8Var);
            }
        }
    }

    public final void O0() {
        ag8 ag8Var = this.G0;
        y73 y73Var = this.f0;
        new v41(ag8Var, y73Var).t(fj6.M0(2131743248, null), y73Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = fj6.M0(R.string.AppName, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        zeVar.X = fj6.M0(2131746749, null);
        ((cmb) this.u1).h(zeVar);
    }

    public final void Q0(boolean z) {
        if (this.W2 != z) {
            sg8 sg8Var = this.s1;
            if (sg8Var.a != null) {
                this.W2 = z;
                byte b = 0;
                if (z) {
                    this.V2.setVisibility(0);
                }
                this.V2.setStoryItem(sg8Var.a);
                lmb lmbVar = ((cmb) this.u1).d;
                lmbVar.s1 = z;
                lmbVar.U();
                if (!z) {
                    if (this.V2.getReactionsWindow() != null) {
                        this.V2.getReactionsWindow().e();
                    }
                    this.V2.animate().alpha(0.0f).setDuration(150L).setListener(new lf8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X2, z ? 1.0f : 0.0f);
                this.V2.setTransitionProgress(this.X2);
                ofFloat.addUpdateListener(new ff8(this, (byte) 1));
                ofFloat.addListener(new kf8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(i63.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.k0 == null) {
            an5 an5Var = new an5(getContext(), 1);
            an5Var.p(1.0f, -56.0f);
            this.k0 = an5Var;
            an5Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
            this.G0.addView(this.k0, euh.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.k0.v(fj6.M0(z ? 2131744023 : 2131743873, null));
        this.k0.y();
    }

    public final void S0() {
        if (this.k1) {
            return;
        }
        byte b = 1;
        if (this.i1) {
            if (this.m3 != null && this.n3 != null) {
                kb6.j1(new hw0(this, (byte) 9), this.m3, this.n3, this.f1, true);
                return;
            }
            lmb lmbVar = this.n0;
            if (lmbVar != null) {
                lmbVar.n1 = true;
                lmbVar.U();
            }
            mk7.w1(this.g2).I0().a(this.f1, new hf8(this, b));
            return;
        }
        nf8 nf8Var = this.F1;
        int i = -this.V0;
        this.V0 = i;
        nm.F3(i, nf8Var, null);
        oy0.H.a();
        String r = this.f1 >= 0 ? faf.r(mk7.w1(this.g2).b2(Long.valueOf(this.f1))) : "";
        boolean R3 = mk7.w1(this.g2).R3();
        y73 y73Var = this.f0;
        ag8 ag8Var = this.G0;
        (R3 ? new v41(ag8Var, y73Var).Q(R.raw.star_premium_2, 36, nm.X2(fj6.a0(null, null, 2131743173, r))) : new v41(ag8Var, y73Var).K(R.raw.star_premium_2, nm.X2(fj6.a0(null, null, 2131743173, r)), fj6.M0(2131743174, null), new bf8(this, (byte) 11))).j();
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
        tg8 currentPeerView;
        s sVar = this.n2;
        if (sVar != null) {
            sVar.l(false);
        }
        long j = this.f1;
        TL_stories.StoryItem storyItem = this.s1.a;
        lmb lmbVar = this.n0;
        lmbVar.getClass();
        if (j != 0 && storyItem != null) {
            lmb.H1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.M2 = true;
        bmb bmbVar = lmbVar.r0;
        if (bmbVar != null && (currentPeerView = bmbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            o41 J = new v41(this.G0, this.f0).J(R.raw.forward, fj6.M0(2131748089, null), fj6.M0(2131742963, null), 5000, false, new bf8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        mk7.w1(this.g2).s0(this.f1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        bxb bxbVar;
        int i = this.g2;
        if (j > 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
            str = b2.first_name;
            z = b2.stories_hidden;
            bxbVar = b2;
        } else {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
            str = O0.title;
            z = O0.stories_hidden;
            bxbVar = O0;
        }
        nm.i3(new mu0(this, mk7.w1(this.g2), j, !z, str, bxbVar), 200L);
    }

    public final void V() {
        bgb bgbVar = this.i0;
        bgbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new bm(bgbVar, (byte) 1)).setDuration(150L).start();
        int M = nm.M(8.0f);
        bgb bgbVar2 = new bgb(getContext(), this.b1);
        this.i0 = bgbVar2;
        bgbVar2.setPadding(M, M, M, M);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.8f);
        this.i0.setScaleY(0.8f);
        this.i0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.h0.addView(this.i0, euh.e(40, 40, 3));
        this.U2 = false;
    }

    public final void V0() {
        if (mk7.w1(this.g2).p5()) {
            File f = this.s1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            tf8 tf8Var = this.D2;
            if (tf8Var != null) {
                tf8Var.dismiss();
            }
            nm.i3(new bf8(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.G3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H3, z ? 1.0f : 0.0f);
        this.G3 = ofFloat;
        ofFloat.addUpdateListener(new ff8(this, (byte) 2));
        this.G3.addListener(new kf8(this, z, (byte) 1));
        this.G3.setDuration(420L);
        this.G3.setInterpolator(i63.h);
        this.G3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, h2f.E0()))) goto L413;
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
        wfb wfbVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        imb imbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        wfb wfbVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        fib fibVar;
        fib fibVar2;
        lmb lmbVar;
        boolean z7;
        nf8 nf8Var;
        wfb wfbVar3;
        o41 o41Var;
        TL_stories.StoryItem storyItem5;
        wfb wfbVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        wg6 wg6Var;
        TLRPC.MessageMedia messageMedia2;
        an5 an5Var;
        an5 an5Var2;
        pfb pfbVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        sg8 sg8Var;
        pg8 pg8Var;
        boolean z8;
        LinearLayout linearLayout;
        nf8 nf8Var2;
        byte b3;
        nf8 nf8Var3;
        a12 a12Var;
        zo2 zo2Var;
        pr7 pr7Var;
        sg8 sg8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        wfb wfbVar5;
        wfb wfbVar6;
        an5 an5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        sg8 sg8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        wg6 wg6Var2;
        boolean z12;
        lmb lmbVar2;
        wg6 wg6Var3;
        String str;
        wg6 wg6Var4;
        int i6;
        r3c r3cVar;
        BitmapDrawable bitmapDrawable;
        wfb wfbVar7;
        TLRPC.MessageMedia messageMedia3;
        pfb pfbVar2;
        if (this.Z0.isEmpty() && this.a1.isEmpty()) {
            return;
        }
        this.z2 = true;
        sg8 sg8Var4 = this.s1;
        TL_stories.StoryItem storyItem12 = sg8Var4.a;
        wfb wfbVar8 = sg8Var4.b;
        String s = mgb.s();
        this.D0 = false;
        this.G2 = false;
        int i7 = this.n1;
        boolean z13 = this.x1;
        boolean z14 = this.y1;
        boolean z15 = this.z1;
        lmb lmbVar3 = this.n0;
        if (lmbVar3 == null || (pfbVar2 = lmbVar3.R0) == null || pfbVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.Z0.size()) ? null : (TL_stories.StoryItem) this.Z0.get(i7);
            int size = i7 - this.Z0.size();
            wfbVar = (size < 0 || size >= this.a1.size()) ? null : (wfb) this.a1.get(size);
        } else {
            wfbVar = (i7 < 0 || i7 >= this.a1.size()) ? null : (wfb) this.a1.get(i7);
            int size2 = i7 - this.a1.size();
            storyItem = (size2 < 0 || size2 >= this.Z0.size()) ? null : (TL_stories.StoryItem) this.Z0.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.s1.c = null;
        if (wfbVar != null) {
            this.y1 = false;
            boolean z16 = wfbVar.M;
            this.z1 = z16;
            this.x1 = !z16;
            tm tmVar = this.I0;
            tmVar.E0 = false;
            tmVar.v1 = (short) 150;
            Bitmap bitmap = wfbVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (wfbVar.s || wfbVar.L) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                wfbVar7 = wfbVar;
                this.I0.W(null, null, au5.g(wfbVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                wfbVar7 = wfbVar;
                this.I0.W(null, null, au5.g(wfbVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            sg8 sg8Var5 = this.s1;
            sg8Var5.b = wfbVar7;
            sg8Var5.j = null;
            sg8Var5.i = null;
            sg8Var5.a = null;
            sg8Var5.d = false;
            sg8Var5.e = sg8Var5.j();
            TL_stories.StoryItem storyItem14 = sg8Var5.a;
            sg8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.N0.d(null, yib.a(wfbVar7.c), this.O0);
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
                lmb lmbVar4 = this.n0;
                if (lmbVar4 != null) {
                    lmbVar4.o(true);
                    return;
                }
                return;
            }
            wfb s2 = this.w1.s(this.f1, storyItem13);
            if (s2 != null) {
                this.y1 = true;
                tm tmVar2 = this.I0;
                tmVar2.E0 = false;
                tmVar2.v1 = this.M0 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    wfbVar2 = s2;
                    tmVar2.X(null, null, au5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    wfbVar2 = s2;
                    tmVar2.X(null, null, au5.g(str2), s, null, 0L, null, null, 0);
                }
                sg8 sg8Var6 = this.s1;
                sg8Var6.b = wfbVar2;
                sg8Var6.j = null;
                sg8Var6.i = null;
                sg8Var6.a = null;
                sg8Var6.d = false;
                sg8Var6.e = sg8Var6.j();
                TL_stories.StoryItem storyItem15 = sg8Var6.a;
                sg8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.N0.d(null, yib.a(wfbVar2.c), this.O0);
                this.s1.c = storyItem13;
                this.y2 = false;
                this.x2 = false;
                this.w2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && dc7.Y4(jmd.a(messageMedia4));
                storyItem13.dialogId = this.f1;
                tm tmVar3 = this.I0;
                tmVar3.E0 = z3;
                tmVar3.v1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.G2 = true;
                    mk7.w1(this.g2).S1().o(storyItem13.id, this.f1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? zt5.i(jmd.a(messageMedia6).thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (zt5.z().F(au5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.I0.W(null, null, au5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.I0.W(null, null, au5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? zt5.i(photo.sizes) : null;
                            tm tmVar4 = this.I0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                tmVar4.X(au5.g(str4), s, au5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                tmVar4.X(au5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        lmb lmbVar5 = this.n0;
                        Drawable s3 = ((lmbVar5.R0 != null || lmbVar5.Q0) && (imbVar = lmbVar5.w0) != null && (imageReceiver = imbVar.c) != null && imbVar.o == storyItem13.id) ? imageReceiver.s() : null;
                        storyItem13.dialogId = this.f1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize w = pg4.w(1000, jmd.a(messageMedia7).thumbs);
                            if (s3 == null) {
                                s3 = zt5.i(jmd.a(storyItem13.media).thumbs);
                            }
                            this.I0.W(null, null, au5.b(xfb.B(this.g2, storyItem13)), s.concat("_pframe"), au5.c(w, jmd.a(storyItem13.media)), s, s3, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.I0.f();
                            } else {
                                if (s3 == null) {
                                    s3 = zt5.i(arrayList);
                                }
                                TLRPC.PhotoSize w2 = pg4.w(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                pg4.w(800, photo2.sizes);
                                tm tmVar5 = this.I0;
                                au5 i10 = au5.i(w2, photo2);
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
                    z19 = storyItem16.pinned || !mgb.w(this.g2, storyItem16);
                    this.w2 = z19;
                }
                this.x2 = z19;
                if (z19 && this.h1) {
                    bxb O0 = mk7.w1(this.g2).O0(Long.valueOf(-this.f1));
                    this.x2 = O0 != null && qe2.t0(O0);
                }
                if (this.y2) {
                    boolean z20 = this.h1;
                    int i11 = this.g2;
                    if (z20) {
                        bxb O02 = mk7.w1(i11).O0(Long.valueOf(-this.f1));
                        this.y2 = (O02 == null || qe2.K(O02, false) == null) ? false : true;
                    } else {
                        k2d b22 = mk7.w1(i11).b2(Long.valueOf(this.f1));
                        this.y2 = (b22 == null || faf.p(b22) == null || !this.s1.a.isPublic) ? false : true;
                    }
                }
                dz7.o0.b(new uy7(dz7.n(this.g2), this.f1, storyItem13.id, (byte) 1));
                storyItem4 = this.s1.a;
                if (storyItem4 != null && !z) {
                    this.n0.S0 = storyItem4.id;
                }
                this.n0.r0.A();
                this.C2 = true;
                if (!this.g1 || this.h1) {
                    c1(false);
                }
                sg8 sg8Var7 = this.s1;
                TL_stories.StoryItem storyItem17 = sg8Var7.a;
                wfb wfbVar9 = sg8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (wfbVar9 == null || (fibVar = wfbVar9.c) == null) ? 0 : fibVar.f) == (storyItem12 == null ? storyItem12.id : (wfbVar8 == null || (fibVar2 = wfbVar8.c) == null) ? 0 : fibVar2.f) && (wfbVar8 == null || storyItem17 == null || !TextUtils.equals(wfbVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.y1 == z6 && this.x1 == z2 && this.z1 == z4)) ? false : true;
                lmbVar = this.n0;
                if (lmbVar != null && (wg6Var4 = lmbVar.E0) != null) {
                    i6 = this.t3;
                    r3cVar = wg6Var4.s;
                    if (i6 != Math.max(1, r3cVar != null ? 0 : r3cVar.participants_count)) {
                        z7 = true;
                        if ((wfbVar8 != null || (str = wfbVar8.e) == null || !str.equals(this.s1.c())) && (storyItem12 == null || (storyItem5 = this.s1.a) == null || storyItem12.id != storyItem5.id)) {
                            nf8Var = this.F1;
                            if (nf8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(nf8Var.getEditField().getText())) {
                                    lmb lmbVar6 = this.n0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.F1.getEditField().getText();
                                    lmbVar6.getClass();
                                    lmb.N(j2, storyItem12, text);
                                }
                                ox3 editField = this.F1.getEditField();
                                lmb lmbVar7 = this.n0;
                                long j3 = this.f1;
                                TL_stories.StoryItem storyItem18 = this.s1.a;
                                lmbVar7.getClass();
                                editField.setText(lmb.y(j3, storyItem18));
                                boolean z23 = this.s1.f;
                                nf8 nf8Var4 = this.F1;
                                if (z23) {
                                    nf8Var4.M1(false, false, false);
                                } else {
                                    nf8Var4.M1(true, true, false);
                                }
                            }
                            if (this.s1.f) {
                                z0();
                            }
                            this.O0.c();
                            this.A0 = 0L;
                            this.C0 = false;
                            wfbVar3 = this.s1.b;
                            if (wfbVar3 != null) {
                                nc9 nc9Var = this.S0.d;
                                if (nc9Var != null) {
                                    nc9Var.e(false, wfbVar3.h);
                                }
                                this.S0.a.invalidate();
                            } else if (!z22) {
                                this.S0.h = 0.0f;
                            }
                            ag8 ag8Var = this.G0;
                            o41Var = o41.x;
                            if (o41Var != null && o41Var.h == ag8Var) {
                                o41Var.b();
                            }
                            this.o0.J();
                            a0();
                            z7 = true;
                        }
                        if (!z7 || (wfbVar8 != null && this.s1.b == null)) {
                            this.S0.setOnSubtitleClick(null);
                            this.t3 = 0;
                            L0(this.f1, false, this.s1.f);
                            wfbVar4 = this.s1.b;
                            if (wfbVar4 != null) {
                                charSequence2 = wfbVar4.M ? fj6.L0(2131750767) : mgb.u(this.S0.c[0], this.y1);
                            } else {
                                boolean u0 = u0();
                                sg8 sg8Var8 = this.s1;
                                if (u0) {
                                    TL_stories.StoryItem storyItem19 = sg8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = fj6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = fj6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        lmb lmbVar8 = this.n0;
                                        if (lmbVar8 != null && (pfbVar = lmbVar8.R0) != null && (storyItem7 = this.s1.a) != null && pfbVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new to2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.S0.b(charSequence, z22);
                                    }
                                    an5Var = this.j0;
                                    if (an5Var != null) {
                                        an5Var.f(false);
                                    }
                                    an5Var2 = this.k0;
                                    if (an5Var2 != null) {
                                        an5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = sg8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.L0(2131748461));
                                        spannableStringBuilder.setSpan(new eg6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        lmb lmbVar9 = this.n0;
                                        if (lmbVar9 == null || (wg6Var = lmbVar9.E0) == null) {
                                            i2 = 1;
                                        } else {
                                            r3c r3cVar2 = wg6Var.s;
                                            i2 = 1;
                                            this.t3 = Math.max(1, r3cVar2 == null ? 0 : r3cVar2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) fj6.I(Math.max(i2, this.t3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = fj6.L0(2131752587);
                                    } else {
                                        b2 = 2;
                                        if (sg8Var8.g() != null) {
                                            ugb g = this.s1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new to2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                fe0 fe0Var = new fe0(15.0f, this.g2, this.S0.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(fe0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.g2;
                                                if (longValue > 0) {
                                                    k2d b23 = mk7.w1(i12).b2(g.b);
                                                    fe0Var.e(b23);
                                                    spannableStringBuilder2.append((CharSequence) faf.r(b23));
                                                } else {
                                                    bxb O03 = mk7.w1(i12).O0(Long.valueOf(-g.b.longValue()));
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
                                            this.S0.setOnSubtitleClick(new wy5(this, g, (byte) 21));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            dt3 dt3Var = new dt3();
                                            dt3Var.b = nm.M(1.5f);
                                            dt3Var.c = 5.0f;
                                            spannableString4.setSpan(dt3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) fj6.P(this.s1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.i1 || (storyItem6 = this.s1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = fj6.X(this.s1.a.date);
                                                String str6 = X;
                                                if (this.s1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    dt3 dt3Var2 = new dt3();
                                                    dt3Var2.b = nm.M(1.5f);
                                                    dt3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(dt3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) fj6.L0(2131751133));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                fe0 fe0Var2 = new fe0(15.0f, this.g2, this.S0.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(fe0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = gj3.n(this.s1.a.from_id);
                                                int i13 = this.g2;
                                                if (n > 0) {
                                                    k2d b24 = mk7.w1(i13).b2(Long.valueOf(n));
                                                    fe0Var2.e(b24);
                                                    spannableStringBuilder3.append((CharSequence) faf.r(b24));
                                                } else {
                                                    bxb O04 = mk7.w1(i13).O0(Long.valueOf(-n));
                                                    fe0Var2.b(O04);
                                                    if (O04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) O04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.S0.setOnSubtitleClick(new l00(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                dt3 dt3Var3 = new dt3();
                                                dt3Var3.b = nm.M(1.5f);
                                                dt3Var3.c = 5.0f;
                                                spannableString6.setSpan(dt3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) fj6.P(this.s1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    an5Var = this.j0;
                                    if (an5Var != null) {
                                    }
                                    an5Var2 = this.k0;
                                    if (an5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            an5Var = this.j0;
                            if (an5Var != null) {
                            }
                            an5Var2 = this.k0;
                            if (an5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        sg8 sg8Var9 = this.s1;
                        storyItem8 = sg8Var9.a;
                        if (storyItem12 == storyItem8 && wfbVar8 == sg8Var9.b) {
                        }
                        this.s1.l();
                        sg8Var = this.s1;
                        if ((!sg8Var.g || storyItem12 != sg8Var.a) && (pg8Var = this.u1) != null) {
                            lmb lmbVar10 = ((cmb) pg8Var).d;
                            lmbVar10.c1 = false;
                            lmbVar10.U();
                        }
                        sg8 sg8Var10 = this.s1;
                        z8 = (sg8Var10.f || (lmbVar2 = this.n0) == null || (wg6Var3 = lmbVar2.E0) == null || !sg8Var10.i(wg6Var3.j()) || !this.n0.E0.e()) ? false : true;
                        if (z8 != this.k1) {
                            this.k1 = z8;
                            if (z8) {
                                j0();
                            }
                            if (this.K1 != null && (this.j1 || this.k1)) {
                                Y0();
                            }
                            nf8 nf8Var5 = this.F1;
                            if (nf8Var5 != null) {
                                nf8Var5.setEnabled((!this.j1 || this.s1.f) && !this.k1);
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
                            nf8 nf8Var6 = this.F1;
                            if (nf8Var6 != null) {
                                nf8Var6.setVisibility(8);
                            }
                            vf8 vf8Var = this.A1;
                            if (vf8Var != null) {
                                vf8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.s0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            bxb O05 = this.f1 < j ? mk7.w1(this.g2).O0(Long.valueOf(-this.f1)) : null;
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
                                if ((faf.C(this.f1) || u0()) && (nf8Var2 = this.F1) != null) {
                                    nf8Var2.setVisibility(8);
                                } else if (!this.g1 && ((!this.h1 || (this.i1 && (qe2.q(O05) || qe2.s0(O05)))) && (nf8Var3 = this.F1) != null)) {
                                    b3 = 0;
                                    nf8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            nf8 nf8Var7 = this.F1;
                            if (nf8Var7 != null) {
                                nf8Var7.setOnSendButtonLongClick(this.s1.f ? new ef8(this, b3) : null);
                                nf8 nf8Var8 = this.F1;
                                boolean z24 = this.s1.f;
                                p0(true);
                                nf8Var8.a2(z24);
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
                            nf8 nf8Var9 = this.F1;
                            if (nf8Var9 != null) {
                                nf8Var9.setEnabled((!this.j1 || this.s1.f) && !this.k1);
                            }
                            vf8 vf8Var2 = this.A1;
                            if (vf8Var2 != null) {
                                vf8Var2.setVisibility((!this.g1 || this.s1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.E2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (faf.C(this.f1)) {
                                k0();
                                this.F2.setVisibility(0);
                            } else {
                                r87 r87Var = this.F2;
                                if (r87Var != null) {
                                    r87Var.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.s0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(u0() ? 8 : 0);
                            }
                        }
                        a12Var = this.G1;
                        if (a12Var != null) {
                            nf8 nf8Var10 = this.F1;
                            a12Var.setVisibility((nf8Var10 == null || nf8Var10.getVisibility() != 0 || this.s1.f) ? 8 : 0);
                        }
                        zo2Var = this.B1;
                        if (zo2Var != null) {
                            zo2Var.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.B1.a(this.p0.j0, false);
                            this.B1.setCount(this.p0.getUnreadMessagesCount());
                        }
                        pr7Var = this.E1;
                        if (pr7Var != null) {
                            if (!this.G2) {
                                sg8 sg8Var11 = this.s1;
                                if (sg8Var11.f && (wg6Var2 = wg6.Q) != null && sg8Var11.i(wg6Var2.j())) {
                                    i5 = 0;
                                    pr7Var.setVisibility(i5);
                                    pr7 pr7Var2 = this.E1;
                                    wg6 wg6Var5 = wg6.Q;
                                    pr7Var2.b(wg6Var5 == null && wg6Var5.r(), true);
                                    pr7 pr7Var3 = this.E1;
                                    wg6 wg6Var6 = wg6.Q;
                                    pr7Var3.a(wg6Var6 != null || wg6Var6.J, true);
                                }
                            }
                            i5 = 8;
                            pr7Var.setVisibility(i5);
                            pr7 pr7Var22 = this.E1;
                            wg6 wg6Var52 = wg6.Q;
                            pr7Var22.b(wg6Var52 == null && wg6Var52.r(), true);
                            pr7 pr7Var32 = this.E1;
                            wg6 wg6Var62 = wg6.Q;
                            pr7Var32.a(wg6Var62 != null || wg6Var62.J, true);
                        }
                        if (this.D1 != null) {
                            this.C1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.D1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.D1.getLayoutParams();
                            pr7 pr7Var4 = this.E1;
                            int M = nm.M((pr7Var4 == null || pr7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.D1.setLayoutParams(layoutParams);
                            }
                        }
                        sg8Var2 = this.s1;
                        if (!sg8Var2.f || ((sg8Var2.h == null && sg8Var2.g() == null && this.s1.e() == null) || this.G2)) {
                            if (this.o1) {
                                lmb lmbVar11 = ((cmb) this.u1).d;
                                lmbVar11.O0 = false;
                                lmbVar11.U();
                                pg8 pg8Var2 = this.u1;
                                this.N2 = false;
                                ((cmb) pg8Var2).e();
                            }
                            this.o0.setVisibility(8);
                        } else {
                            ygb ygbVar = this.o0.e0;
                            sg8 sg8Var12 = this.s1;
                            CharSequence charSequence3 = sg8Var12.h;
                            ugb g2 = sg8Var12.g();
                            ugb e = this.s1.e();
                            if (this.n0.c1) {
                                sg8 sg8Var13 = this.s1;
                                if (!sg8Var13.g && (storyItem11 = sg8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    ygbVar.b(charSequence3, g2, e, z11, storyItem12 != this.s1.a);
                                    this.o0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            ygbVar.b(charSequence3, g2, e, z11, storyItem12 != this.s1.a);
                            this.o0.setVisibility(0);
                        }
                        storyItem9 = this.s1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.p0.q(this.f1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.p0.p(false, false);
                                    this.o3 = j;
                                    nf8 nf8Var11 = this.F1;
                                    if (nf8Var11 != null) {
                                        nf8Var11.Q(true);
                                        this.F1.Q2();
                                        b0(true);
                                    }
                                }
                                this.p0.setVisibility(0);
                                this.G0.invalidate();
                                if (this.u1 != null && w0()) {
                                    ((cmb) this.u1).a(this.n1, this.f1);
                                }
                                z9 = this.h1;
                                ImageView imageView3 = this.r0;
                                boolean z25 = this.w2;
                                if (z9) {
                                    if (z25 && !this.s1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    vf8 vf8Var3 = this.t0;
                                    if (vf8Var3 != null) {
                                        vf8Var3.setVisibility(8);
                                    }
                                    this.h0.setVisibility((this.g1 || this.s1.f) ? 8 : 0);
                                    this.h0.getLayoutParams().width = nm.M(40.0f);
                                } else {
                                    if (z25 && !this.s1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    vf8 vf8Var4 = this.t0;
                                    if (vf8Var4 != null) {
                                        vf8Var4.setVisibility((!this.x2 || this.s1.f) ? 8 : 0);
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
                                            dc7 dc7Var = (dc7) this.n0.R0.i.get(i4);
                                            if (dc7Var != null && dc7Var.j1() == i14) {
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
                                    lc9 lc9Var = this.d0;
                                    if (h) {
                                        lc9Var.setVisibility(0);
                                        this.e0.setVisibility(8);
                                        a6 a6Var2 = this.c0;
                                        this.n0.getClass();
                                        a6Var2.setContentDescription(fj6.L0(!lmb.G1 ? 2131747915 : 2131743264));
                                    } else {
                                        lc9Var.setVisibility(8);
                                        this.e0.setVisibility(0);
                                        this.c0.setContentDescription(fj6.L0(2131747687));
                                    }
                                    this.c0.setAlpha((1.0f - this.H3) * this.I2);
                                }
                                sg8 sg8Var14 = this.s1;
                                wfbVar5 = sg8Var14.b;
                                if (wfbVar5 == null) {
                                    this.g0.a(this.g1, wfbVar5, z21 && this.F3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = sg8Var14.a;
                                    yjb yjbVar = this.g0;
                                    boolean z26 = this.g1;
                                    if (storyItem21 != null) {
                                        yjbVar.b(z26, storyItem21, z21 && this.F3);
                                    } else {
                                        yjbVar.b(z26, null, z21 && this.F3);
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
                                        this.i0.setReaction(af9.e(reaction));
                                    }
                                }
                                wfbVar6 = this.s1.b;
                                if (wfbVar6 == null && wfbVar6.M) {
                                    g0();
                                    this.N1.set(this.s1.b.c.x);
                                    this.N1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.O1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.O1 = null;
                                    }
                                    gib gibVar = this.N1;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = gibVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(i63.h);
                                        this.O1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        gibVar.setAlpha(1.0f);
                                    }
                                } else if (this.N1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.O1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.O1 = null;
                                    }
                                    if (z21 && this.N1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.N1.animate().alpha(0.0f).setDuration(180L).setInterpolator(i63.h).withEndAction(new bf8(this, b2));
                                        this.O1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.N1.setAlpha(0.0f);
                                        this.N1.setVisibility(8);
                                    }
                                }
                                rg8 rg8Var = this.b1;
                                this.n0.getClass();
                                rg8Var.a(lmb.G1, false);
                                if (this.o1 && this.s1.a != null) {
                                    ug4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                                }
                                if (this.g1) {
                                    wda.d(this.g2, this.f1, this.s1.a);
                                }
                                eh0 eh0Var = this.S0.b;
                                pfb pfbVar3 = this.n0.R0;
                                eh0Var.setPadding(0, 0, (pfbVar3 != null || pfbVar3.g() == this.r1) ? 0 : nm.M(56.0f), 0);
                                mk7.w1(this.g2).o4.n(this.s1.a);
                                if (!z && !this.g1 && this.d3 == null && !apa.R && apa.S) {
                                    bf8 bf8Var = new bf8(this, (byte) 3);
                                    this.d3 = bf8Var;
                                    nm.i3(bf8Var, 500L);
                                }
                                an5Var3 = this.k0;
                                if ((an5Var3 != null || !an5Var3.c0) && this.s1.h()) {
                                    this.n0.getClass();
                                    if (lmb.G1) {
                                        i3 = 0;
                                        if (mk7.g1().getInt("taptostorysoundhint", 0) < 2) {
                                            nm.r(this.u3);
                                            nm.i3(this.u3, 250L);
                                        }
                                        imageView = this.a0;
                                        if (imageView != null) {
                                            imageView.setVisibility((!u0() || v0() || ((sg8Var3 = this.s1) != null && sg8Var3.e)) ? i3 : 8);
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
                            ((cmb) this.u1).a(this.n1, this.f1);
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
                        sg8 sg8Var142 = this.s1;
                        wfbVar5 = sg8Var142.b;
                        if (wfbVar5 == null) {
                        }
                        this.F3 = false;
                        this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -nm.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        wfbVar6 = this.s1.b;
                        if (wfbVar6 == null) {
                        }
                        if (this.N1 != null) {
                        }
                        rg8 rg8Var2 = this.b1;
                        this.n0.getClass();
                        rg8Var2.a(lmb.G1, false);
                        if (this.o1) {
                            ug4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                        }
                        if (this.g1) {
                        }
                        eh0 eh0Var2 = this.S0.b;
                        pfb pfbVar32 = this.n0.R0;
                        eh0Var2.setPadding(0, 0, (pfbVar32 != null || pfbVar32.g() == this.r1) ? 0 : nm.M(56.0f), 0);
                        mk7.w1(this.g2).o4.n(this.s1.a);
                        if (!z) {
                            bf8 bf8Var2 = new bf8(this, (byte) 3);
                            this.d3 = bf8Var2;
                            nm.i3(bf8Var2, 500L);
                        }
                        an5Var3 = this.k0;
                        if (an5Var3 != null) {
                        }
                        this.n0.getClass();
                        if (lmb.G1) {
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
                if (wfbVar8 != null) {
                }
                nf8Var = this.F1;
                if (nf8Var != null) {
                }
                if (this.s1.f) {
                }
                this.O0.c();
                this.A0 = 0L;
                this.C0 = false;
                wfbVar3 = this.s1.b;
                if (wfbVar3 != null) {
                }
                ag8 ag8Var2 = this.G0;
                o41Var = o41.x;
                if (o41Var != null) {
                    o41Var.b();
                }
                this.o0.J();
                a0();
                z7 = true;
                if (z7) {
                }
                this.S0.setOnSubtitleClick(null);
                this.t3 = 0;
                L0(this.f1, false, this.s1.f);
                wfbVar4 = this.s1.b;
                if (wfbVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                an5Var = this.j0;
                if (an5Var != null) {
                }
                an5Var2 = this.k0;
                if (an5Var2 != null) {
                }
                sg8 sg8Var92 = this.s1;
                storyItem8 = sg8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.s1.l();
                sg8Var = this.s1;
                if (!sg8Var.g) {
                }
                lmb lmbVar102 = ((cmb) pg8Var).d;
                lmbVar102.c1 = false;
                lmbVar102.U();
                sg8 sg8Var102 = this.s1;
                if (sg8Var102.f) {
                }
                if (z8 != this.k1) {
                }
                linearLayout = this.K1;
                if (linearLayout != null) {
                }
                if (this.G2) {
                }
                a12Var = this.G1;
                if (a12Var != null) {
                }
                zo2Var = this.B1;
                if (zo2Var != null) {
                }
                pr7Var = this.E1;
                if (pr7Var != null) {
                }
                if (this.D1 != null) {
                }
                sg8Var2 = this.s1;
                if (sg8Var2.f) {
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
                sg8 sg8Var1422 = this.s1;
                wfbVar5 = sg8Var1422.b;
                if (wfbVar5 == null) {
                }
                this.F3 = false;
                this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -nm.M(44.0f) : 0.0f);
                if (z7) {
                }
                wfbVar6 = this.s1.b;
                if (wfbVar6 == null) {
                }
                if (this.N1 != null) {
                }
                rg8 rg8Var22 = this.b1;
                this.n0.getClass();
                rg8Var22.a(lmb.G1, false);
                if (this.o1) {
                }
                if (this.g1) {
                }
                eh0 eh0Var22 = this.S0.b;
                pfb pfbVar322 = this.n0.R0;
                eh0Var22.setPadding(0, 0, (pfbVar322 != null || pfbVar322.g() == this.r1) ? 0 : nm.M(56.0f), 0);
                mk7.w1(this.g2).o4.n(this.s1.a);
                if (!z) {
                }
                an5Var3 = this.k0;
                if (an5Var3 != null) {
                }
                this.n0.getClass();
                if (lmb.G1) {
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
        sg8 sg8Var72 = this.s1;
        TL_stories.StoryItem storyItem172 = sg8Var72.a;
        wfb wfbVar92 = sg8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (wfbVar92 == null || (fibVar = wfbVar92.c) == null) ? 0 : fibVar.f) == (storyItem12 == null ? storyItem12.id : (wfbVar8 == null || (fibVar2 = wfbVar8.c) == null) ? 0 : fibVar2.f)) {
        }
        if (z21) {
        }
        lmbVar = this.n0;
        if (lmbVar != null) {
            i6 = this.t3;
            r3cVar = wg6Var4.s;
            if (i6 != Math.max(1, r3cVar != null ? 0 : r3cVar.participants_count)) {
            }
        }
        z7 = false;
        if (wfbVar8 != null) {
        }
        nf8Var = this.F1;
        if (nf8Var != null) {
        }
        if (this.s1.f) {
        }
        this.O0.c();
        this.A0 = 0L;
        this.C0 = false;
        wfbVar3 = this.s1.b;
        if (wfbVar3 != null) {
        }
        ag8 ag8Var22 = this.G0;
        o41Var = o41.x;
        if (o41Var != null) {
        }
        this.o0.J();
        a0();
        z7 = true;
        if (z7) {
        }
        this.S0.setOnSubtitleClick(null);
        this.t3 = 0;
        L0(this.f1, false, this.s1.f);
        wfbVar4 = this.s1.b;
        if (wfbVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        an5Var = this.j0;
        if (an5Var != null) {
        }
        an5Var2 = this.k0;
        if (an5Var2 != null) {
        }
        sg8 sg8Var922 = this.s1;
        storyItem8 = sg8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.s1.l();
        sg8Var = this.s1;
        if (!sg8Var.g) {
        }
        lmb lmbVar1022 = ((cmb) pg8Var).d;
        lmbVar1022.c1 = false;
        lmbVar1022.U();
        sg8 sg8Var1022 = this.s1;
        if (sg8Var1022.f) {
        }
        if (z8 != this.k1) {
        }
        linearLayout = this.K1;
        if (linearLayout != null) {
        }
        if (this.G2) {
        }
        a12Var = this.G1;
        if (a12Var != null) {
        }
        zo2Var = this.B1;
        if (zo2Var != null) {
        }
        pr7Var = this.E1;
        if (pr7Var != null) {
        }
        if (this.D1 != null) {
        }
        sg8Var2 = this.s1;
        if (sg8Var2.f) {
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
        sg8 sg8Var14222 = this.s1;
        wfbVar5 = sg8Var14222.b;
        if (wfbVar5 == null) {
        }
        this.F3 = false;
        this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -nm.M(44.0f) : 0.0f);
        if (z7) {
        }
        wfbVar6 = this.s1.b;
        if (wfbVar6 == null) {
        }
        if (this.N1 != null) {
        }
        rg8 rg8Var222 = this.b1;
        this.n0.getClass();
        rg8Var222.a(lmb.G1, false);
        if (this.o1) {
        }
        if (this.g1) {
        }
        eh0 eh0Var222 = this.S0.b;
        pfb pfbVar3222 = this.n0.R0;
        eh0Var222.setPadding(0, 0, (pfbVar3222 != null || pfbVar3222.g() == this.r1) ? 0 : nm.M(56.0f), 0);
        mk7.w1(this.g2).o4.n(this.s1.a);
        if (!z) {
        }
        an5Var3 = this.k0;
        if (an5Var3 != null) {
        }
        this.n0.getClass();
        if (lmb.G1) {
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
        if (mk7.w1(this.g2).B2()) {
            csg.b(this.g2);
            return;
        }
        int i = apa.Z;
        if (i <= 0 || !this.O2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        apa.Z = i2;
        apa.R(i2);
        ze zeVar = new ze(0, this.f0, getContext());
        zeVar.setTitle(fj6.M0(2131744305, null));
        zeVar.n(fj6.M0(2131744306, null));
        String M0 = fj6.M0(2131746276, null);
        cg cgVar = new cg(runnable, (byte) 15);
        zeVar.p0 = M0;
        zeVar.q0 = cgVar;
        String M02 = fj6.M0(2131752532, null);
        s98 s98Var = new s98((byte) 7);
        zeVar.r0 = M02;
        zeVar.s0 = s98Var;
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
        String o = sh4.o(max, max, "_");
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
            ((wd9) arrayList.get(i6)).b(false);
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
                    K0((wfb) arrayList14.get(i - arrayList2.size()), imageReceiver, o);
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
                    wfb s = this.w1.s(j, storyItem3);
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
                        int i10 = (messageMedia == null || !dc7.Y4(jmd.a(messageMedia))) ? i5 : 1;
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
                                imageReceiver.W(au5.g(str4), o.concat("_pframe"), au5.g(storyItem3.firstFramePath), o, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = o;
                                imageReceiver.X(au5.g(str4), str5, null, null, null, 0L, null, null, 0);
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
                                TLRPC.PhotoSize y = pg4.y(jmd.a(messageMedia2).thumbs, 1000, z, null, z);
                                au5 b = au5.b(xfb.B(this.g2, storyItem3));
                                String concat = o.concat("_pframe");
                                au5 c = au5.c(y, jmd.a(storyItem3.media));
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
                                    TLRPC.PhotoSize y2 = pg4.y(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    pg4.w(800, photo.sizes);
                                    imageReceiver2.W(null, null, au5.i(y2, photo), o, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !dc7.Y4(jmd.a(messageMedia3))) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = xfb.B(this.g2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = pg4.I(this.g2).H(storyItem);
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
                            sb.append(URLEncoder.encode(pg4.D(B), "UTF-8"));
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
                                arrayList7.add(Uri.parse("tg://" + pg4.t(str, B) + sb2));
                                arrayList8 = arrayList4;
                                try {
                                    arrayList8.add(B);
                                    i7 = i2;
                                    if (i7 == 1) {
                                        try {
                                            if ((fu3.b() >= 3000000 ? true : i4) != false) {
                                                pg4.I(this.g2).a0(B, storyItem, 1, 1);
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
                            if (storyItem.media_areas.get(i12) instanceof wdc) {
                                wdc wdcVar = (wdc) storyItem.media_areas.get(i12);
                                wd9 wd9Var = new wd9(this);
                                wd9Var.e(af9.e(wdcVar.reaction));
                                wd9Var.b(this.E0);
                                arrayList10 = arrayList5;
                                arrayList10.add(wd9Var);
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
        cmb cmbVar = (cmb) this.u1;
        lmb lmbVar = cmbVar.d;
        if (apa.j() && apa.b()) {
            boolean z2 = lmbVar.K0;
            ArrayList arrayList17 = lmbVar.P0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((kmb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                kmb kmbVar = new kmb(lmbVar, lmbVar.G0, lmbVar.F0);
                kmbVar.setOnSeekUpdate(new ufb(cmbVar, kmbVar, (byte) 24));
                kmbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                kmbVar.document = document;
                if (document != null) {
                    ci4.M.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = ci4.L;
                }
                kmbVar.preparePlayer(uri, lmb.G1, lmb.E1);
                arrayList17.add(kmbVar);
                if (arrayList17.size() > 2) {
                    ((kmb) arrayList17.remove(i13)).release(null);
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
        qg8 qg8Var = this.S0;
        sd0 sd0Var = this.R0;
        if (j >= 0) {
            this.g1 = j == t9f.h(this.g2).e();
            k2d b2 = mk7.w1(this.g2).b2(Long.valueOf(this.f1));
            koc R2 = mk7.w1(this.g2).R2(this.f1);
            this.j1 = !t9f.h(this.g2).p() && (R2 instanceof noc);
            this.l1 = gj3.j(R2);
            sd0Var.p(b2);
            qg8Var.a.getImageReceiver().S(b2, sd0Var, null);
            L0(this.f1, true, false);
        } else {
            this.g1 = false;
            this.h1 = true;
            if (this.w1.g(j)) {
                this.f3 = true;
            } else {
                boolean z = z21.a;
            }
            bxb O0 = mk7.w1(this.g2).O0(Long.valueOf(-this.f1));
            boolean V = qe2.V(O0);
            this.i1 = !V;
            if (!V && mk7.w1(this.g2).P0(-this.f1) == null) {
                cn7.c0(this.g2).J0(-this.f1, true, new CountDownLatch(1), false, false, 0);
            }
            this.j1 = this.i1 && !qe2.q(O0);
            this.l1 = mk7.w1(this.g2).Q1(this.f1);
            sd0Var.o(O0);
            qg8Var.a.getImageReceiver().S(O0, sd0Var, null);
            L0(this.f1, true, false);
        }
        if (this.o1 && (this.g1 || this.h1)) {
            xfb xfbVar = this.w1;
            long j2 = this.f1;
            sp6 sp6Var = xfbVar.m;
            ckf ckfVar = (ckf) sp6Var.f(j2);
            if (ckfVar == null) {
                ckfVar = new ckf(xfbVar.a, j2, xfbVar);
                sp6Var.k(j2, ckfVar);
            }
            ckfVar.b(true);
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
        ag8 ag8Var = this.G0;
        lmb lmbVar = this.n0;
        int i2 = 8;
        sg8 sg8Var = this.s1;
        if (z2) {
            l0();
            if (this.F1 == null && (this.i1 || sg8Var.f)) {
                f0();
            }
            if (this.F1 != null) {
                bxb O02 = mk7.w1(this.g2).O0(Long.valueOf(-this.f1));
                nf8 nf8Var = this.F1;
                if (sg8Var.f || (!u0() && this.i1 && (qe2.q(O02) || qe2.s0(O02)))) {
                    i2 = 0;
                }
                nf8Var.setVisibility(i2);
                nf8 nf8Var2 = this.F1;
                boolean z3 = sg8Var.f;
                p0(true);
                nf8Var2.a2(z3);
                this.F1.h2(sg8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                ox3 editField = this.F1.getEditField();
                long j3 = this.f1;
                TL_stories.StoryItem storyItem = sg8Var.a;
                lmbVar.getClass();
                editField.setText(lmb.y(j3, storyItem));
                this.F1.S1(this.g2, this.f1);
                this.F1.J2(O02, null);
            }
            uo uoVar = this.u0;
            y73 y73Var = this.f0;
            if (uoVar == null) {
                uo uoVar2 = new uo(false, false, false);
                this.u0 = uoVar2;
                vf8 vf8Var = this.h0;
                uoVar2.setCallback(vf8Var);
                this.u0.u(y73Var.h(yle.A6));
                this.u0.w(nm.M(14.0f));
                this.w0 = new sn(vf8Var);
            }
            vf8 vf8Var2 = this.t0;
            if (vf8Var2 != null && this.v0 == null) {
                uo uoVar3 = new uo(false, false, false);
                this.v0 = uoVar3;
                uoVar3.setCallback(vf8Var2);
                this.v0.u(y73Var.h(yle.A6));
                this.v0.w(nm.M(14.0f));
                this.x0 = new sn(vf8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.e1 = getStoriesCount();
            ag8Var.invalidate();
            invalidate();
        } else if (this.g1) {
            l0();
            boolean z4 = sg8Var.f;
            vf8 vf8Var3 = this.A1;
            if (z4) {
                vf8Var3.setVisibility(8);
                if (this.F1 == null) {
                    f0();
                }
                this.F1.setVisibility(0);
            } else {
                vf8Var3.setVisibility(0);
                nf8 nf8Var3 = this.F1;
                if (nf8Var3 != null) {
                    nf8Var3.setVisibility(8);
                }
            }
            nf8 nf8Var4 = this.F1;
            if (nf8Var4 != null) {
                boolean z5 = sg8Var.f;
                p0(true);
                nf8Var4.a2(z5);
                this.F1.h2(sg8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.d1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(lmbVar.S0));
                    if (indexOf < 0 && !this.d1.isEmpty()) {
                        if (lmbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (lmbVar.S0 < ((Integer) h50.g(1, this.d1)).intValue()) {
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
            ag8Var.invalidate();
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
                this.K1.setVisibility(((!this.j1 || sg8Var.f) && !this.k1) ? 8 : 0);
            }
            gib gibVar = this.N1;
            if (gibVar != null) {
                gibVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            nf8 nf8Var5 = this.F1;
            if (nf8Var5 != null) {
                nf8Var5.setVisibility((u0() || faf.C(this.f1)) ? 8 : 0);
                nf8 nf8Var6 = this.F1;
                boolean z6 = sg8Var.f;
                p0(true);
                nf8Var6.a2(z6);
                this.F1.h2(sg8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                ox3 editField2 = this.F1.getEditField();
                long j4 = this.f1;
                TL_stories.StoryItem storyItem2 = sg8Var.a;
                lmbVar.getClass();
                editField2.setText(lmb.y(j4, storyItem2));
                this.F1.S1(this.g2, this.f1);
                l2d c2 = mk7.w1(this.g2).c2(this.f1);
                if (c2 != null) {
                    this.F1.J2(null, c2);
                } else {
                    mk7.w1(this.g2).i3(mk7.w1(this.g2).b2(Long.valueOf(this.f1)), this.d2, false, null);
                }
            }
            this.e1 = getStoriesCount();
            vf8 vf8Var4 = this.A1;
            if (vf8Var4 != null) {
                vf8Var4.setVisibility(8);
            }
            ag8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.k1;
        TextView textView = this.L1;
        if (z) {
            if (textView != null) {
                textView.setText(fj6.M0(2131748459, null));
            }
            TextView textView2 = this.M1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(fj6.M0(this.i1 ? 2131744081 : 2131743909, null));
        }
        TextView textView3 = this.M1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.M1.setText(fj6.M0(2131743908, null));
        }
    }

    public final void Z() {
        eg8 eg8Var = this.o0;
        if (eg8Var.c0.w()) {
            eg8Var.c0.e(false);
        }
    }

    public final void Z0() {
        flc flcVar;
        int i;
        ArrayList arrayList = this.d1;
        lmb lmbVar = this.n0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.a1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((wfb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == lmbVar.S0) {
                        this.n1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.d1.indexOf(Integer.valueOf(lmbVar.S0));
            if (indexOf < 0 && !this.d1.isEmpty()) {
                if (lmbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (lmbVar.S0 < ((Integer) h50.g(1, this.d1)).intValue()) {
                    indexOf = this.d1.size() - 1;
                }
            }
            this.n1 = i + indexOf;
        } else {
            int i3 = lmbVar.h1.get(this.f1, -1);
            this.n1 = i3;
            if (i3 == -1 && !lmbVar.Q0 && (flcVar = this.Y0) != null && flcVar.max_read_id > 0) {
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
            ((cmb) this.u1).d.U();
        }
    }

    public final void a1(boolean z) {
        a8 a8Var = this.h3;
        if (a8Var == null || this.g3 == null || a8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(lmb.E1 - 0.2f) < 0.05f) {
                this.h3.setSubtext(fj6.M0(2131742985, null));
            } else if (Math.abs(lmb.E1 - 0.5f) < 0.05f) {
                this.h3.setSubtext(fj6.M0(2131742987, null));
            } else if (Math.abs(lmb.E1 - 1.0f) < 0.05f) {
                this.h3.setSubtext(fj6.M0(2131742988, null));
            } else if (Math.abs(lmb.E1 - 1.5f) < 0.05f) {
                this.h3.setSubtext(fj6.M0(2131742989, null));
            } else {
                float abs = Math.abs(lmb.E1 - 2.0f);
                a8 a8Var2 = this.h3;
                if (abs < 0.05f) {
                    a8Var2.setSubtext(fj6.M0(2131742986, null));
                } else {
                    a8Var2.setSubtext(fj6.a0(null, null, 2131742990, vya.a(lmb.E1).concat("x")));
                }
            }
        }
        this.g3.u0(z, lmb.E1);
    }

    public final void b0(boolean z) {
        if (this.F1 != null && this.J2 && this.E0) {
            bf8 bf8Var = this.s3;
            nm.r(bf8Var);
            ouc oucVar = this.w1.B;
            this.F1.Q(true);
            boolean z2 = this.j1;
            sg8 sg8Var = this.s1;
            if ((z2 && !sg8Var.f) || this.k1) {
                this.O2 = false;
                this.F1.setEnabled(false);
                this.F1.c2(" ", z);
                return;
            }
            if (this.l1 > 0) {
                this.O2 = false;
                this.F1.setEnabled(true);
                this.F1.c2(l9b.b1(fj6.a0(null, null, 2131743341, fj6.E(this.l1, ','))), z);
                return;
            }
            if (!sg8Var.f && oucVar != null) {
                int currentTime = ConnectionsManager.getInstance(this.g2).getCurrentTime();
                int i = oucVar.active_until_date;
                if (currentTime < i) {
                    this.O2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.g2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.F1.getEditField().getPaint().measureText(fj6.a0(null, null, 2131744308, String.format(locale, "%02d:%02d", 99, 99)));
                    this.F1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.F1.getEditField().getMeasuredWidth();
                    nf8 nf8Var = this.F1;
                    if (f >= measuredWidth) {
                        String a0 = fj6.a0(null, null, 2131744308, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        nf8Var.e = a0;
                        nf8Var.f = format;
                        nf8Var.F2(z);
                    } else {
                        nf8Var.c2(fj6.a0(null, null, 2131744309, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    nm.i3(bf8Var, 1000L);
                    return;
                }
            }
            this.O2 = false;
            this.F1.setEnabled(true);
            boolean z3 = sg8Var.f;
            nf8 nf8Var2 = this.F1;
            if (!z3) {
                nf8Var2.c2(fj6.M0(this.i1 ? 2131745779 : 2131745784, null), z);
                return;
            }
            long starsPrice = nf8Var2.getStarsPrice();
            nf8 nf8Var3 = this.F1;
            if (starsPrice <= 0) {
                nf8Var3.c2(fj6.M0(2131751928, null), z);
                return;
            }
            nf8Var3.c2(l9b.h1(false, fj6.a0(null, null, 2131751927, fj6.E((int) starsPrice, ',')), this.F1.r7), z);
            to2 to2Var = this.F1.r7[0];
            if (to2Var != null) {
                to2Var.K = 0.9f;
            }
        }
    }

    public final void b1() {
        flc x;
        pfb pfbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.Z0;
        arrayList.clear();
        lmb lmbVar = this.n0;
        if (!lmbVar.Q0) {
            ArrayList arrayList2 = this.d1;
            int i = 0;
            ArrayList arrayList3 = this.a1;
            if (arrayList2 != null && (pfbVar = lmbVar.R0) != null) {
                if (pfbVar instanceof jfb) {
                    arrayList3.clear();
                    ArrayList E = mk7.w1(this.g2).S1().E(this.f1);
                    String str = ((jfb) lmbVar.R0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            wfb wfbVar = (wfb) E.get(i2);
                            fib fibVar = wfbVar.c;
                            if (fibVar != null && !fibVar.g && TextUtils.equals(fibVar.K0, str)) {
                                arrayList3.add(wfbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.d1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    dc7 f = lmbVar.R0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (lmbVar.R0 != null) {
                while (i < lmbVar.R0.i.size()) {
                    arrayList.add(((dc7) lmbVar.R0.i.get(i)).l);
                    i++;
                }
            } else {
                flc flcVar = lmbVar.T0;
                if (flcVar == null || gj3.n(flcVar.peer) != this.f1) {
                    x = this.w1.x(this.f1);
                    this.Y0 = x;
                    if (x == null) {
                        x = this.w1.y(this.f1);
                        this.Y0 = x;
                    }
                } else {
                    x = lmbVar.T0;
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
        } else if (!lmbVar.V0) {
            arrayList.add(lmbVar.W0);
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
            ne9 ne9Var = this.V2;
            if (i > 0) {
                nm.x1(ne9Var.getReactionsWindow().c);
                return true;
            }
            ne9Var.getReactionsWindow().d();
            return true;
        }
        yf8 yf8Var = this.N0;
        if (yf8Var != null) {
            an5 an5Var = yf8Var.c;
            if (an5Var != null) {
                an5Var.f(true);
                yf8Var.c = null;
            }
            yf8Var.b = null;
            yf8Var.invalidate();
            yf8Var.b(false);
        }
        eg8 eg8Var = this.o0;
        if (eg8Var.c0.w()) {
            eg8Var.c0.e(false);
            return true;
        }
        an5 an5Var2 = this.j0;
        if (an5Var2 != null) {
            an5Var2.f(true);
        }
        an5 an5Var3 = this.k0;
        if (an5Var3 != null) {
            an5Var3.f(true);
        }
        bn5 bn5Var = this.A2;
        if (bn5Var != null) {
            bn5Var.a();
        }
        og8 og8Var = this.X0;
        if (og8Var != null && og8Var.a) {
            og8Var.a();
            return true;
        }
        nf8 nf8Var = this.F1;
        if (nf8Var != null && nf8Var.b1()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
            boolean z = this.F1.g1;
            ze zeVar = alertDialog$Builder.a;
            if (z) {
                zeVar.V = fj6.M0(2131751318, null);
                zeVar.X = fj6.M0(2131751319, null);
            } else {
                zeVar.V = fj6.M0(2131751315, null);
                zeVar.X = fj6.M0(2131751316, null);
            }
            alertDialog$Builder.j(fj6.M0(2131751317, null), new ze8(this, b));
            alertDialog$Builder.g(fj6.M0(2131751694, null), null);
            ((cmb) this.u1).h(zeVar);
            return true;
        }
        ne9 ne9Var2 = this.J1;
        if (ne9Var2 != null && ne9Var2.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
            this.J1.getReactionsWindow().d();
            return true;
        }
        nf8 nf8Var2 = this.F1;
        if (nf8Var2 != null && nf8Var2.Z0()) {
            int i2 = this.c2;
            nf8 nf8Var3 = this.F1;
            if (i2 > 0) {
                nm.x1(nf8Var3.getEmojiView());
                return true;
            }
            nf8Var3.R0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < nm.M(20.0f)) {
            if (eg8Var.getVisibility() != 0 || eg8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            eg8Var.D();
            this.K2 = false;
            this.G0.invalidate();
            return true;
        }
        nf8 nf8Var4 = this.F1;
        if (nf8Var4 != null) {
            long j = this.f1;
            TL_stories.StoryItem storyItem = this.s1.a;
            Editable editText = nf8Var4.getEditText();
            this.n0.getClass();
            lmb.N(j, storyItem, editText);
        }
        nm.x1(this.F1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        r02 r02Var;
        boolean z2;
        int i2;
        sg8 sg8Var = this.s1;
        TL_stories.StoryItem storyItem = sg8Var.a;
        if (storyItem == null) {
            storyItem = sg8Var.c;
        }
        boolean z3 = this.h1;
        if (z3 || this.g1) {
            if (storyItem == null) {
                this.e2.setText("");
                this.j2.setVisibility(8);
                this.f2.setVisibility(8);
                return;
            }
            vuc vucVar = storyItem.views;
            lmb lmbVar = this.n0;
            vf8 vf8Var = this.h0;
            if (!z3) {
                int i3 = 3;
                if (vucVar == null || vucVar.views_count <= 0) {
                    this.e2.setText(lmbVar.R0 == null ? fj6.M0(2131747659, null) : fj6.M0(2131747658, null));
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
                        TLObject f2 = mk7.w1(this.g2).f2(storyItem.views.recent_viewers.get(i4).longValue());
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
                        r02Var = this.f2;
                        if (i6 >= i) {
                            break;
                        }
                        r02Var.b(i6, this.g2, null);
                        i6++;
                    }
                    r02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        to2 to2Var = new to2(R.drawable.mini_views_likes, 0);
                        to2Var.y = -53704;
                        to2Var.n = nm.M(0.2f);
                        spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        to2 to2Var2 = new to2(R.drawable.mini_repost_story, 0);
                        to2Var2.y = -14161823;
                        to2Var2.n = nm.M(0.2f);
                        spannableStringBuilder.setSpan(to2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.e2.setText(spannableStringBuilder);
                    r02 r02Var2 = this.f2;
                    if (i5 == 0) {
                        r02Var2.setVisibility(8);
                        this.e2.setTranslationX(nm.M(16.0f));
                    } else {
                        r02Var2.setVisibility(0);
                        this.e2.setTranslationX(nm.M(10.0f) + oq1.i(i5, 1, nm.M(20.0f), nm.M(24.0f) + nm.M(13.0f)));
                    }
                    this.j2.setVisibility(0);
                }
                vf8Var.getLayoutParams().width = nm.M(40.0f);
                this.s0.requestLayout();
                return;
            }
            if (vucVar == null) {
                vucVar = new wuc();
                storyItem.views = vucVar;
            }
            if (vucVar.views_count <= 0) {
                vucVar.views_count = 1;
            }
            uo uoVar = this.v0;
            if (uoVar == null || (i2 = vucVar.forwards_count) <= 0) {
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
            bxb O0 = mk7.w1(this.g2).O0(Long.valueOf(-this.f1));
            if (!(this.i1 && (qe2.q(O0) || qe2.s0(O0))) && storyItem.views.views_count > 0) {
                this.e2.setText(lmbVar.R0 == null ? fj6.M0(2131747659, null) : fj6.M0(2131747658, null));
                this.e2.setTranslationX(nm.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new to2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) nm.p0(storyItem.views.views_count, 0));
                this.e2.setText(spannableStringBuilder2);
            } else {
                this.e2.setText("");
            }
            vf8Var.getLayoutParams().width = (int) (nm.M(40.0f) + (this.y0 ? this.u0.d + nm.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin = nm.M(40.0f) + vf8Var.getLayoutParams().width;
            vf8 vf8Var2 = this.t0;
            if (vf8Var2 != null) {
                vf8Var2.getLayoutParams().width = (int) (nm.M(40.0f) + (this.z0 ? this.v0.d + nm.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin += vf8Var2.getLayoutParams().width;
                vf8Var2.requestLayout();
            }
            this.A1.requestLayout();
            vf8Var.requestLayout();
            this.f2.setVisibility(8);
            this.j2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = sg8Var.a;
            yf8 yf8Var = this.N0;
            if (storyItem2 == null) {
                yf8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < yf8Var.getChildCount(); i8++) {
                if (yf8Var.getChildAt(i8) instanceof akb) {
                    ((akb) yf8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.m2 == null) {
            x51 x51Var = new x51(this, getContext(), this.f0);
            this.m2 = x51Var;
            x51Var.g3 = new rf8(this);
            x51Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            x51 x51Var2 = this.m2;
            x51Var2.a1 = true;
            x51Var2.v0();
            x51 x51Var3 = this.m2;
            x51Var3.b1 = new sf8(this);
            x51Var3.j0().setText(this.F1.getFieldText());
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
        throw new UnsupportedOperationException("Method not decompiled: tg8.d1():void");
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wg6 wg6Var;
        int i3 = ex7.E5;
        lmb lmbVar = this.n0;
        boolean z = false;
        if (i == i3 || (i == ex7.G5 && lmbVar.R0 == objArr[0])) {
            pg8 pg8Var = this.u1;
            if (pg8Var == null || !((cmb) pg8Var).d.K0) {
                if (this.o1) {
                    b1();
                    if (this.e1 == 0) {
                        if (this.i2) {
                            return;
                        }
                        this.i2 = true;
                        ((cmb) this.u1).j();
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
                flc flcVar = lmbVar.T0;
                if (flcVar != null) {
                    this.w1.U(flcVar, true);
                } else {
                    long j = this.f1;
                    if (j != 0) {
                        xfb xfbVar = this.w1;
                        flc x = xfbVar.x(j);
                        if (x == null) {
                            x = xfbVar.y(j);
                            z = true;
                        }
                        xfbVar.U(x, z);
                    }
                }
                a8 a8Var = this.W0;
                if (a8Var != null) {
                    a8Var.animate().alpha((this.w1.L(this.f1) && this.s1.e && !apa.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ex7.s3) {
            W0(false);
            return;
        }
        if (i == ex7.r4) {
            this.o0.e0.invalidate();
            return;
        }
        if (i == ex7.M5) {
            b0(true);
            return;
        }
        if (i == ex7.e3) {
            iz n = mk7.w1(this.g2).S1().n();
            if (n == null || !n.a(this.g2, 1) || this.u1 == null) {
                return;
            }
            hw0 hw0Var = new hw0(this, (byte) 9);
            Context X = nm.X(getContext());
            if (X == null) {
                X = LaunchActivity.N1;
            }
            ((cmb) this.u1).h(new kb6(n.b(), this.g2, null, X, hw0Var));
            return;
        }
        if (i == ex7.o3) {
            koc R2 = mk7.w1(this.g2).R2(this.f1);
            boolean z2 = this.f1 >= 0 && !t9f.h(this.g2).p() && (R2 instanceof noc);
            if (this.j1 == z2 && this.l1 == gj3.j(R2)) {
                return;
            }
            this.j1 = z2;
            this.l1 = gj3.j(R2);
            W0(false);
            b0(true);
            return;
        }
        if (i == ex7.V) {
            Object obj = objArr[0];
            if ((obj instanceof dxb) && this.f1 == (-((dxb) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != ex7.H2) {
            if (i == ex7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (lmbVar == null || (wg6Var = lmbVar.E0) == null || wg6Var.j() != longValue) {
            return;
        }
        W0(false);
        nf8 nf8Var = this.F1;
        if (nf8Var != null) {
            nf8Var.Q(true);
            this.F1.O2(true);
            b0(true);
        }
        if8 if8Var = this.p0;
        if (if8Var != null) {
            wg6 wg6Var2 = if8Var.T;
            if (if8Var.L != (wg6Var2 != null ? wg6Var2.m() : 0L)) {
                if8Var.e.O(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tx1 tx1Var;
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
        vf8 vf8Var = this.h0;
        if (z) {
            float measuredWidth = (vf8Var.getMeasuredWidth() / 2.0f) + vf8Var.getX() + linearLayout.getX();
            float measuredHeight = (vf8Var.getMeasuredHeight() / 2.0f) + vf8Var.getY() + linearLayout.getY();
            int M = nm.M(24.0f);
            float f = M / 2.0f;
            float V1 = nm.V1(this.a3, measuredWidth - f, i63.g.getInterpolation(this.Z2));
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
            float measuredWidth2 = (vf8Var.getMeasuredWidth() / 2.0f) + vf8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (vf8Var.getMeasuredHeight() / 2.0f) + vf8Var.getY() + linearLayout.getY();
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
        nf8 nf8Var = this.F1;
        if (nf8Var != null) {
            tx1 tx1Var2 = nf8Var.q2;
            tx1 tx1Var3 = nf8Var.r2;
            if (nf8Var.getAlpha() == 0.0f || (tx1Var = nf8Var.i1) == null || tx1Var.getParent() == null || nf8Var.i1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(nf8Var.i1.getX() + tx1Var2.getX() + tx1Var3.getX() + nf8Var.getX(), nf8Var.i1.getY() + tx1Var2.getY() + tx1Var3.getY() + nf8Var.getY());
            if (nf8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, nf8Var.getMeasuredWidth(), nf8Var.getMeasuredHeight(), (int) (nf8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            nf8Var.i1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        e75 e75Var;
        float M;
        if (view == this.H2) {
            canvas.save();
            canvas.clipRect(0.0f, this.H2.getY(), getMeasuredWidth(), this.H2.getY() + this.H2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        nf8 nf8Var = this.F1;
        Paint paint = this.R1;
        vf8 vf8Var = this.h0;
        rg8 rg8Var = this.b1;
        if (view == nf8Var) {
            float f = this.U1;
            sg8 sg8Var = this.s1;
            if (f > 0.0f && !sg8Var.f) {
                rg8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rg8Var.l);
            }
            RectF rectF = rg8Var.h;
            RectF rectF2 = rg8Var.i;
            RectF rectF3 = rg8Var.j;
            rectF.set(this.F1.getX(), this.F1.getY() + this.F1.getAnimatedTop() + nm.M(1.33f), this.F1.getX() + this.F1.getMeasuredWidth(), this.F1.getY() + this.F1.getMeasuredHeight());
            float M2 = nm.M(40.0f);
            if (sg8Var.f) {
                M = nm.M(46.0f);
                M2 = nm.M(46.0f);
                pr7 pr7Var = this.E1;
                if (pr7Var != null && pr7Var.getVisibility() == 0) {
                    M2 += nm.M(46.0f);
                }
            } else {
                if (this.w2) {
                    M2 += nm.M(46.0f);
                }
                if (this.x2 && this.h1) {
                    M2 += nm.M(46.0f);
                }
                if (vf8Var != null && vf8Var.getVisibility() == 0) {
                    M2 = (M2 - nm.M(40.0f)) + vf8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(nm.M(10.0f) + M, ((this.F1.getY() + this.F1.getMeasuredHeight()) - nm.M(5.0f)) - nm.M(38.0f), (getMeasuredWidth() - nm.M(10.0f)) - M2, (this.F1.getY() + this.F1.getMeasuredHeight()) - nm.M(5.0f));
            this.F1.setTranslationX((1.0f - this.U1) * M);
            this.F1.getEditField().setTranslationY(sh4.z(1.0f, this.U1, -nm.M(2.0f), this.F1.getMeasuredHeight() > nm.M(50.0f) ? ((1.0f - this.U1) * (this.F1.getMeasuredHeight() - nm.M(50.0f))) + 0.0f : 0.0f));
            float M3 = nm.M(50.0f) / 2.0f;
            nm.Z1(this.U1, rectF2, rg8Var.h, rectF3);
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
            if (nf8Var != null && nf8Var.a1(view)) {
                float M4 = nm.M(30.0f);
                RectF rectF4 = rg8Var.k;
                RectF rectF5 = rg8Var.k;
                rectF4.set(0.0f, view.getY() + nm.M(1.0f), getWidth(), nm.M(20.0f) + getHeight());
                this.E3.rewind();
                this.E3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.E3);
                in0 in0Var2 = this.Q1;
                if (in0Var2 != null) {
                    in0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    in0Var2.t(M4, M4, M4, M4);
                    in0Var2.setAlpha(ex7.d4);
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
                    view.setTranslationY((this.s0.getY() + (vf8Var.getY() + (-(r2.getMeasuredHeight() - this.V2.getPaddingBottom())))) - nm.M(18.0f));
                } else {
                    ag8 ag8Var = this.G0;
                    if (view == ag8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (e75Var = this.k3) != null && !e75Var.r) {
                        RecordingCanvas i = e75Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i.drawColor(so2.f(0.2f, -16777216, -1));
                        i.translate(ag8Var.getX(), ag8Var.getY());
                        view.draw(i);
                        e75Var.j();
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
        zo2 zo2Var = new zo2(getContext(), this.l3);
        this.B1 = zo2Var;
        zo2Var.setOnClickListener(new cf8(this, (byte) 5));
        addView(this.B1, euh.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        y73 y73Var = this.f0;
        nf8 nf8Var = new nf8(this, nm.X(getContext()), this, new gw0(y73Var, (byte) 4));
        this.F1 = nf8Var;
        ox3 editField = nf8Var.getEditField();
        editField.getClass();
        fx3 fx3Var = new fx3(editField, (byte) 0);
        editField.x0 = fx3Var;
        fx3Var.q(true);
        editField.x0.u(editField.B0);
        editField.x0.w(editField.getPaint().getTextSize());
        fx3 fx3Var2 = new fx3(editField, (byte) 1);
        editField.y0 = fx3Var2;
        fx3Var2.b = 5;
        fx3Var2.u(editField.B0);
        editField.y0.w(editField.getPaint().getTextSize());
        this.F1.getEditField().setScaleX(0.0f);
        this.F1.setOverrideKeyboardAnimation(true);
        this.F1.setClipChildren(false);
        this.F1.setDelegate(new of8(this));
        setDelegate(this.F1);
        nf8 nf8Var2 = this.F1;
        nf8Var2.l6 = false;
        nf8Var2.m6 = true;
        if (this.s1.f) {
            nf8Var2.M1(false, false, false);
        } else {
            nf8Var2.M1(true, true, false);
        }
        this.F1.updateColors();
        nf8 nf8Var3 = this.F1;
        nf8Var3.n6 = true;
        addView(nf8Var3, euh.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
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
        a12 a12Var = new a12(getContext(), y73Var, this.l3, this.j3);
        this.G1 = a12Var;
        a12Var.setOnClickListener(new ze8(this, (byte) 2));
        addView(this.G1, euh.e(57, ex7.W4, 85));
        this.G1.setVisibility(8);
        this.F1.setSideButtonsForAttach(this.G1);
        this.m0 = getChildCount();
    }

    public final void g0() {
        if (this.N1 != null) {
            return;
        }
        gib gibVar = new gib(getContext(), this.f0);
        this.N1 = gibVar;
        gibVar.setOnClickListener(new cf8(this, (byte) 7));
        this.N1.setAlpha(0.0f);
        this.N1.setVisibility(8);
        addView(this.N1, euh.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        ag8 ag8Var = this.G0;
        Bitmap createBitmap = Bitmap.createBitmap(ag8Var.getWidth(), ag8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.n1;
    }

    public xfb getStoriesController() {
        return mk7.w1(this.g2).S1();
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
        pr7 pr7Var = new pr7(getContext(), this.l3);
        this.E1 = pr7Var;
        pr7Var.setOnClickListener(new cf8(this, (byte) 9));
        pr7 pr7Var2 = this.E1;
        wg6 wg6Var = wg6.Q;
        boolean z = true;
        pr7Var2.b(wg6Var != null && wg6Var.r(), false);
        pr7 pr7Var3 = this.E1;
        wg6 wg6Var2 = wg6.Q;
        if (wg6Var2 != null && !wg6Var2.J) {
            z = false;
        }
        pr7Var3.a(z, false);
        addView(this.E1, euh.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.D1 != null || getContext() == null) {
            return;
        }
        this.C1 = new o58(getContext(), this.g2);
        p58 p58Var = new p58(getContext(), this.C1, this.l3);
        this.D1 = p58Var;
        p58Var.setOnClickListener(new cf8(this, (byte) 10));
        this.D1.setOnLongClickListener(new ef8(this, (byte) 1));
        addView(this.D1, euh.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.C1, euh.d(ex7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        this.L1.setText(fj6.M0(this.i1 ? 2131744081 : 2131743909, null));
        TextView textView2 = new TextView(getContext());
        this.M1 = textView2;
        textView2.setTextColor(-1);
        this.M1.setTextSize(1, 12.0f);
        TextView textView3 = this.M1;
        int M = nm.M(40.0f);
        textView3.setBackground(yle.h0(M, M, M, M, 452984831, 855638015, 855638015));
        this.M1.setGravity(17);
        u0i.a(this.M1);
        this.M1.setText(fj6.M0(2131743908, null));
        this.M1.setPadding(nm.M(7.0f), 0, nm.M(7.0f), 0);
        this.K1.addView(imageView, euh.t(22, 22, 16, 12, 1, 4, 0));
        this.K1.addView(this.L1, euh.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.K1.addView(this.M1, euh.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.F1.addView(this.K1, euh.d(-1, -1.0f, ex7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.F2 != null) {
            return;
        }
        r87 r87Var = new r87(getContext(), (byte) 3);
        this.F2 = r87Var;
        r87Var.setTextSize(1, 14.0f);
        this.F2.setTextColor(so2.f(0.5f, -16777216, -1));
        this.F2.setGravity(19);
        this.F2.setText(fj6.M0(2131743907, null));
        addView(this.F2, euh.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.A1 != null) {
            return;
        }
        vf8 vf8Var = new vf8(this, getContext(), (byte) 0);
        this.A1 = vf8Var;
        vf8Var.setClickable(true);
        addView(this.A1, euh.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        u91 u91Var = new u91(this, getContext());
        this.j2 = u91Var;
        u91Var.setOnClickListener(new cf8(this, (byte) 8));
        this.A1.addView(this.j2, euh.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        r02 r02Var = new r02((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.f2 = r02Var;
        r02Var.setAvatarsTextSize(nm.M(18.0f));
        this.A1.addView(this.f2, euh.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.e2 = textView;
        textView.setTextSize(1, 14.0f);
        this.e2.setTextColor(-1);
        this.A1.addView(this.e2, euh.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.b1.s);
        u91 u91Var2 = this.j2;
        int M = nm.M(15.0f);
        int p = so2.p(-1, ex7.E1);
        u91Var2.setBackground(yle.h0(M, M, M, M, 0, p, p));
        imageView.setBackground(yle.L(so2.p(-1, ex7.E1), -nm.M(2.0f), -nm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.s1.f) {
            return;
        }
        boolean p = t9f.h(this.g2).p();
        y73 y73Var = this.f0;
        if (p) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, fj6.M0(2131744307, null), false, y73Var).setOnClickListener(new cf8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(so2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        jf8 jf8Var = new jf8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, fj6.M0(2131744307, null), false, y73Var);
        c.setOnClickListener(new cf8(this, (byte) 13));
        c.setIcon(jf8Var);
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
        textView.setText(fj6.M0(2131743869, null));
        int i = yle.A6;
        y73 y73Var = this.f0;
        ane.X(textView, i, y73Var);
        TextView textView2 = new TextView(getContext());
        u0i.a(textView2);
        textView2.setText(fj6.M0(2131754183, null));
        int i2 = yle.Bi;
        ane.X(textView2, i2, y73Var);
        textView2.setPadding(nm.M(16.0f), nm.M(12.0f), nm.M(16.0f), nm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(nm.o());
        textView2.setTextSize(1, 15.0f);
        int M = nm.M(8.0f);
        int i3 = yle.xi;
        int u0 = yle.u0(i3, y73Var);
        int p = so2.p(yle.u0(i2, y73Var), 30);
        qw9 h0 = yle.h0(M, M, M, M, u0, p, p);
        wme M2 = ane.M(i3);
        wme g = ane.g(i2, 30);
        textView2.setBackground(h0);
        ane.j(textView2, h0, M2, g, y73Var);
        textView2.setOnClickListener(new cf8(this, (byte) 6));
        linearLayout.addView(textView, euh.o(-1, -2));
        linearLayout.addView(textView2, euh.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, euh.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.G0.addView(frameLayout);
        this.E2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = fj6.M0(u0() ? 2131751487 : 2131751410, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(u0() ? 2131751488 : 2131751411, null);
        alertDialog$Builder.j(fj6.M0(2131751521, null), new ze8(this, b));
        alertDialog$Builder.g(fj6.M0(2131752532, null), new s98((byte) 6));
        ((cmb) this.u1).h(zeVar);
        zeVar.i();
    }

    @Override // uwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0 = true;
        this.I0.H();
        this.K0.H();
        this.J0.H();
        this.P2.H();
        this.R2.H();
        nf8 nf8Var = this.F1;
        if (nf8Var != null) {
            nf8Var.p1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i >= arrayList.size()) {
                ex7.f(this.g2).b(this, ex7.V);
                ex7.f(this.g2).b(this, ex7.H2);
                ex7.f(this.g2).b(this, ex7.E5);
                ex7.f(this.g2).b(this, ex7.s3);
                ex7.f(this.g2).b(this, ex7.G5);
                ex7.f(this.g2).b(this, ex7.M5);
                ex7.f(this.g2).b(this, ex7.e3);
                ex7.f(this.g2).b(this, ex7.o3);
                ex7.f(this.g2).b(this, ex7.E);
                ex7.e().b(this, ex7.r4);
                return;
            }
            ((wd9) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // uwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0 = false;
        this.I0.J();
        this.K0.J();
        this.J0.J();
        this.P2.J();
        this.R2.J();
        nf8 nf8Var = this.F1;
        if (nf8Var != null) {
            nf8Var.o1();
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
                ex7.f(this.g2).n(this, ex7.V);
                ex7.f(this.g2).n(this, ex7.H2);
                ex7.f(this.g2).n(this, ex7.E5);
                ex7.f(this.g2).n(this, ex7.s3);
                ex7.f(this.g2).n(this, ex7.G5);
                ex7.f(this.g2).n(this, ex7.M5);
                ex7.f(this.g2).n(this, ex7.e3);
                ex7.f(this.g2).n(this, ex7.o3);
                ex7.f(this.g2).n(this, ex7.E);
                ex7.e().n(this, ex7.r4);
                return;
            }
            ((wd9) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // uwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b1.d.setBounds(0, 0, getMeasuredWidth(), nm.M(72.0f));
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
        s sVar;
        boolean z;
        float M;
        FrameLayout.LayoutParams layoutParams;
        ne9 ne9Var;
        pf8 pf8Var;
        lmb lmbVar = this.n0;
        if (lmbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = nm.m;
        }
        byte b = 0;
        if (this.o1 && this.D2 == null) {
            this.c2 = ((cmb) this.u1).d.t0;
        } else {
            this.c2 = 0;
        }
        int size = lmbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.c2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.c2 < nm.M(20.0f)) {
            this.c2 = 0;
        }
        int i3 = this.c2;
        ne9 ne9Var2 = this.V2;
        if (ne9Var2 == null || ne9Var2.getReactionsWindow() == null || this.V2.getReactionsWindow().r) {
            nf8 nf8Var = this.F1;
            if (nf8Var != null && (nf8Var.Z0() || this.F1.c4)) {
                int measuredHeight = this.F1.getEmojiView().getMeasuredHeight();
                nf8 nf8Var2 = this.F1;
                if (measuredHeight == 0) {
                    i3 = nf8Var2.getEmojiPadding();
                } else if (nf8Var2.r4) {
                    nf8Var2.S();
                    i3 = this.F1.getStickersExpandedHeight();
                } else {
                    i3 = nf8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.V2.getReactionsWindow().c.animate().translationY(-this.c2).setDuration(250L).setInterpolator(ib.w).start();
            i3 = 0;
        }
        boolean z2 = this.Z1;
        int i4 = this.S1;
        qg8 qg8Var = this.S0;
        byte b2 = 1;
        if (i4 != i3) {
            this.Z1 = false;
            sg8 sg8Var = this.s1;
            if (i3 <= 0 || !this.o1) {
                f = 8.0f;
                nf8 nf8Var3 = this.F1;
                if (nf8Var3 != null) {
                    lmb.N(this.f1, sg8Var.a, nf8Var3.getEditText());
                }
            } else {
                this.Z1 = true;
                this.M2 = false;
                this.X1 = i3;
                if (this.J1 == null) {
                    f = 8.0f;
                    ne9 ne9Var3 = new ne9(1, this.g2, new gw0(this.f0, (byte) 6), getContext(), LaunchActivity.R());
                    this.J1 = ne9Var3;
                    ne9Var3.setHint(fj6.M0(this.i1 ? 2131744082 : 2131743919, null));
                    ne9 ne9Var4 = this.J1;
                    ne9Var4.R0 = true;
                    addView(ne9Var4, this.m0, euh.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.J1.setDelegate(new xf8(this));
                    this.J1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.J1.setFragment(LaunchActivity.R());
                this.J1.setHint(fj6.M0(this.i1 ? 2131744082 : 2131743919, null));
                we9 we9Var = we9.B;
                if (we9Var != null) {
                    we9Var.l = true;
                }
                we9 we9Var2 = we9.C;
                if (we9Var2 != null) {
                    we9Var2.l = true;
                }
            }
            nf8 nf8Var4 = this.F1;
            if (nf8Var4 != null) {
                nf8Var4.h2(sg8Var.f && !p0(true) && this.Z1, true);
            }
            if (this.Z1 && (pf8Var = this.H2) != null) {
                pf8Var.setVisibility(0);
            }
            if (!this.Z1 && (ne9Var = this.J1) != null) {
                ne9Var.k();
            }
            qg8Var.setEnabled(!this.Z1);
            if (this.F1 != null) {
                nm.Y3(null, !this.Z1, 0.1f, true, true);
            }
            if (this.o1 && this.Z1) {
                lmb lmbVar2 = ((cmb) this.u1).d;
                if (!lmbVar2.y) {
                    lmbVar2.y = true;
                    lmbVar2.U();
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
            ofFloat.addUpdateListener(new ff8(this, b));
            this.T1.addListener(new lf8(this, b2));
            boolean z3 = this.Z1;
            ValueAnimator valueAnimator2 = this.T1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.T1.setInterpolator(ib.w);
                lmbVar.j();
            } else {
                valueAnimator2.setDuration(500L);
                this.T1.setInterpolator(i63.h);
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
                        canvas.drawColor(so2.p(-1, ex7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (sg8Var.f) {
                        an5 an5Var = this.H1;
                        if (an5Var != null) {
                            if (!an5Var.c0) {
                                removeView(an5Var);
                            }
                        }
                        if (!p0(true) && mk7.g1().getInt("taptostoryhighlighthint", 0) < 3) {
                            mk7.g1().edit().putInt("taptostoryhighlighthint", mk7.g1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            an5 an5Var2 = new an5(getContext(), 3);
                            this.H1 = an5Var2;
                            an5Var2.v(fj6.M0(2131748449, null));
                            this.H1.setPadding(nm.M(f), 0, nm.M(f), 0);
                            an5 an5Var3 = this.H1;
                            an5Var3.O = Layout.Alignment.ALIGN_OPPOSITE;
                            an5Var3.u0 = new oc8(this, an5Var2, (byte) 5);
                            addView(an5Var3, euh.e(-1, 100, 87));
                            this.H1.y();
                            d1();
                        }
                    }
                } else {
                    nf8 nf8Var5 = this.F1;
                    if (nf8Var5 != null) {
                        nf8Var5.getEditField().clearFocus();
                    }
                    an5 an5Var4 = this.H1;
                    if (an5Var4 != null) {
                        an5Var4.f(true);
                    }
                }
                this.Y1 = true;
            } else {
                this.Y1 = false;
            }
        } else {
            f = 8.0f;
        }
        nf8 nf8Var6 = this.F1;
        if (nf8Var6 != null && nf8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.F1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        ag8 ag8Var = this.G0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ag8Var.getLayoutParams();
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
            ag8Var.setLayoutParams(layoutParams2);
        }
        vf8 vf8Var = this.A1;
        if (vf8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) vf8Var.getLayoutParams();
            if (this.b2) {
                layoutParams3.topMargin = nm.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - nm.M(48.0f);
            }
        }
        r87 r87Var = this.F2;
        if (r87Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) r87Var.getLayoutParams();
            boolean z6 = this.b2;
            r87 r87Var2 = this.F2;
            if (z6) {
                c = 0;
                r87Var2.setTextColor(so2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = nm.M(12.0f) + M2 + size2;
                sVar = this.n2;
                if (sVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) sVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = y69.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = nm.M(64.0f) + i3;
                    }
                }
                z = this.b2;
                eg8 eg8Var = this.o0;
                LinearLayout linearLayout = this.s0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - nm.M(12.0f)) - nm.M(40.0f);
                    int M3 = this.g1 ? nm.M(40.0f) : nm.M(56.0f);
                    ((FrameLayout.LayoutParams) eg8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.a2 != this.b2) {
                        eg8Var.setLayoutParams((FrameLayout.LayoutParams) eg8Var.getLayoutParams());
                    }
                    eg8Var.x0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = nm.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) eg8Var.getLayoutParams()).bottomMargin = nm.M(f);
                    if (this.a2 != this.b2) {
                        eg8Var.setLayoutParams((FrameLayout.LayoutParams) eg8Var.getLayoutParams());
                    }
                    eg8Var.x0 = nm.M(f);
                }
                this.z2 = true;
                M = nm.M(48.0f);
                if (this.g0.getVisibility() == 0) {
                    M += nm.M(60.0f);
                }
                if (this.c0.getVisibility() == 0) {
                    M += nm.M(40.0f);
                }
                eh0 eh0Var = qg8Var.b;
                TextView[] textViewArr = qg8Var.c;
                layoutParams = (FrameLayout.LayoutParams) eh0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    qg8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.a2 = this.b2;
            }
            r87Var2.setTextColor(so2.p(-1, ex7.U2));
            layoutParams4.topMargin = ((M2 + size2) - nm.M(12.0f)) - nm.M(40.0f);
        }
        c = 0;
        sVar = this.n2;
        if (sVar != null) {
        }
        z = this.b2;
        eg8 eg8Var2 = this.o0;
        LinearLayout linearLayout2 = this.s0;
        if (z) {
        }
        this.z2 = true;
        M = nm.M(48.0f);
        if (this.g0.getVisibility() == 0) {
        }
        if (this.c0.getVisibility() == 0) {
        }
        eh0 eh0Var2 = qg8Var.b;
        TextView[] textViewArr2 = qg8Var.c;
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
        wg6 wg6Var;
        ukc l;
        long e = t9f.h(this.g2).e();
        long j = this.f1;
        lmb lmbVar = this.n0;
        if (j >= 0) {
            if (lmbVar == null || (wg6Var = lmbVar.E0) == null || !wg6Var.o()) {
                return false;
            }
            return !z || (l = lmbVar.E0.l()) == null || this.f1 == gj3.n(l) || gj3.n(l) == e || this.f1 == e;
        }
        wg6 wg6Var2 = lmbVar.E0;
        if (wg6Var2 == null || !z) {
            return false;
        }
        ukc l2 = wg6Var2.l();
        bxb O0 = mk7.w1(this.g2).O0(Long.valueOf(-this.f1));
        if (lmbVar.E0.o() || qe2.w(14, O0)) {
            return l2 == null || this.f1 == gj3.n(l2) || gj3.n(l2) == t9f.h(this.g2).e();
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
        ag8 ag8Var = this.G0;
        canvas.scale(i / ag8Var.getMeasuredWidth(), i2 / ag8Var.getMeasuredHeight());
        this.I0.g(canvas);
        canvas.restore();
    }

    public final void r0(vjb vjbVar, TL_stories.StoryItem storyItem) {
        pg8 pg8Var = this.u1;
        xjb xjbVar = new xjb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.f0);
        xjbVar.N0(vjbVar);
        os1 os1Var = xjbVar.k1;
        if (os1Var != null) {
            for (View view : os1Var.getViewPages()) {
                if (view instanceof sjb) {
                    ((sjb) view).f(false);
                }
            }
        }
        xjbVar.H0(true);
        xjbVar.M1 = new ve8((Object) this, (Object) storyItem, (byte) 3);
        ((cmb) pg8Var).h(xjbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.J1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        an5 an5Var;
        d50 d50Var;
        ry ryVar;
        if (viewGroup != null) {
            an5 an5Var2 = this.j0;
            if ((an5Var2 == null || !an5Var2.c0) && ((an5Var = this.k0) == null || !an5Var.c0)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        eg8 eg8Var = this.o0;
                        if (childAt == eg8Var) {
                            Rect rect = nm.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                ygb ygbVar = eg8Var.e0;
                                if (ygbVar.x == 1.0f && !eg8Var.v0) {
                                    if (top > ygbVar.getTranslationY() + (eg8Var.u0.getTop() - eg8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = nm.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.G0 || (d50Var = this.q2) == null || (ryVar = (ry) d50Var.e) == null || !s0(ryVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            yf8 yf8Var = this.N0;
                            if (childAt == yf8Var && yf8Var.b == null && (f < nm.M(60.0f) || f > viewGroup.getMeasuredWidth() - nm.M(60.0f))) {
                                Matrix matrix = yf8Var.e;
                                float[] fArr = yf8Var.f;
                                for (int i2 = 0; i2 < yf8Var.getChildCount(); i2++) {
                                    View childAt2 = yf8Var.getChildAt(i2);
                                    if (childAt2 != yf8Var.d && (childAt2 instanceof akb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                if8 if8Var = this.p0;
                                if (childAt == if8Var) {
                                    ome omeVar = if8Var.f;
                                    ov ovVar = if8Var.c;
                                    ome omeVar2 = if8Var.f;
                                    omeVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - if8Var.getX()) - omeVar2.getX()), (int) ((f2 - if8Var.getY()) - omeVar2.getY()))) {
                                        if (if8Var.j0) {
                                            continue;
                                        } else if (!this.Z1) {
                                            if (f2 <= if8Var.r() + if8Var.getY() && ovVar.H(f, (f2 - if8Var.getY()) - ovVar.getY()) == null) {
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
                                            nf8 nf8Var = this.F1;
                                            if (nf8Var != null && childAt == nf8Var.getRecordCircle()) {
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
        this.w1 = mk7.w1(i).j0;
        this.O0.b = i;
        ne9 ne9Var = this.J1;
        if (ne9Var != null) {
            ne9Var.setCurrentAccount(i);
            this.J1.m(null, null, true);
        }
        ne9 ne9Var2 = this.V2;
        if (ne9Var2 != null) {
            ne9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(pg8 pg8Var) {
        this.u1 = pg8Var;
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
                hw6 hw6Var = this.z3;
                if (z) {
                    nm.r(hw6Var);
                    nm.i3(hw6Var, 250L);
                } else {
                    nm.r(hw6Var);
                    lmb lmbVar = ((cmb) this.u1).d;
                    lmbVar.o1 = true;
                    lmbVar.U();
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
        ag8 ag8Var = this.G0;
        float x2 = view.getX() + ag8Var.getX() + x;
        float y = view.getY() + ag8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        pfb pfbVar;
        lmb lmbVar = this.n0;
        return (lmbVar == null || (pfbVar = lmbVar.R0) == null || pfbVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        k2d b2;
        return u0() && (b2 = mk7.w1(this.g2).b2(Long.valueOf(this.n0.R0.d))) != null && b2.bot && b2.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.H3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-nm.M(8.0f)) * this.H3;
        qg8 qg8Var = this.S0;
        qg8Var.setTranslationY(f);
        qg8Var.setAlpha(1.0f - this.H3);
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
        vf8 vf8Var = this.A1;
        if (vf8Var != null) {
            vf8Var.setTranslationY(nm.M(8.0f) * this.H3);
            this.A1.setAlpha(1.0f - this.H3);
        }
        yjb yjbVar = this.g0;
        if (yjbVar != null) {
            yjbVar.setTranslationY((-nm.M(8.0f)) * this.H3);
            yjbVar.setAlpha(1.0f - this.H3);
        }
        this.o0.setAlpha(1.0f - this.H3);
        pg8 pg8Var = this.u1;
        float f5 = pg8Var == null ? 0.0f : ((cmb) pg8Var).d.Z;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        vf8 vf8Var2 = this.h0;
        if (vf8Var2 != null) {
            vf8Var2.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.r0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        vf8 vf8Var3 = this.t0;
        if (vf8Var3 != null) {
            vf8Var3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        nf8 nf8Var = this.F1;
        if (nf8Var != null) {
            nf8Var.setAlpha(1.0f - this.H3);
            invalidate();
        }
        this.G0.invalidate();
    }

    public final void y0(af9 af9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        sg8 sg8Var = this.s1;
        TL_stories.StoryItem storyItem = sg8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && af9Var == null) {
            V();
            this.w1.i0(this.f1, sg8Var.a, null);
        } else if (af9Var == null) {
            lsb lsbVar = (lsb) zz6.e0(this.g2).r.get("❤");
            if (lsbVar != null) {
                this.T2 = false;
                TLRPC.Document document = lsbVar.around_animation;
                String a = we9.a();
                au5 b = au5.b(document);
                ImageReceiver imageReceiver = this.P2;
                imageReceiver.b0(b, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.U2 = true;
                this.w1.i0(this.f1, sg8Var.a, af9.b(lsbVar));
            }
        } else {
            V();
            this.w1.i0(this.f1, sg8Var.a, af9Var);
        }
        TL_stories.StoryItem storyItem2 = sg8Var.a;
        vf8 vf8Var = this.h0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.i0.setReaction(null);
            vf8Var.setContentDescription(fj6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.i0.setReaction(af9.e(reaction));
            vf8Var.setContentDescription(fj6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.h1 && z2) {
            TL_stories.StoryItem storyItem3 = sg8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new wuc();
            }
            vuc vucVar = sg8Var.a.views;
            int i = vucVar.reactions_count + (z ? 1 : -1);
            vucVar.reactions_count = i;
            if (i < 0) {
                vucVar.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = sg8Var.a;
        df9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        wg6 wg6Var;
        if (this.r3 == null) {
            lmb lmbVar = this.n0;
            if (lmbVar != null && (wg6Var = lmbVar.E0) != null) {
                if (wg6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            i9d P1 = mk7.w1(this.g2).P1(this.f1, true);
            this.r3 = P1;
            nf8 nf8Var = this.F1;
            if (nf8Var == null || P1 == null) {
                return;
            }
            nf8Var.O2(true);
        }
    }
}
