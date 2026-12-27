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
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class fm8 extends c5b implements m28 {
    public static final /* synthetic */ int I3 = 0;
    public long A0;
    public hl8 A1;
    public ms5 A2;
    public final go A3;
    public long B0;
    public mr2 B1;
    public final yt8 B2;
    public final go B3;
    public boolean C0;
    public oa8 C1;
    public boolean C2;
    public final go C3;
    public boolean D0;
    public pa8 D1;
    public fl8 D2;
    public float D3;
    public boolean E0;
    public ax7 E1;
    public FrameLayout E2;
    private final Path E3;
    public boolean F0;
    public yk8 F1;
    public ac F2;
    public boolean F3;
    public final ml8 G0;
    public t22 G1;
    public boolean G2;
    public ValueAnimator G3;
    public final FrameLayout H0;
    public ls5 H1;
    public bl8 H2;
    public float H3;
    public final gn I0;
    public ValueAnimator I1;
    public float I2;
    public final ImageReceiver J0;
    public wk9 J1;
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
    public final kl8 N0;
    public wqb N1;
    public boolean N2;
    public final s24 O0;
    public ViewPropertyAnimator O1;
    public boolean O2;
    public lka P0;
    public final eo0 P1;
    public final ImageReceiver P2;
    public float Q0;
    public final eo0 Q1;
    public rn Q2;
    public final je0 R0;
    public final Paint R1;
    public final ImageReceiver R2;
    public final cm8 S0;
    public int S1;
    public pn S2;
    public final xqb T0;
    public ValueAnimator T1;
    public boolean T2;
    public mqh U0;
    public float U1;
    public boolean U2;
    public int V0;
    public float V1;
    public wk9 V2;
    public c8 W0;
    public float W1;
    public boolean W2;
    public am8 X0;
    public int X1;
    public float X2;
    public TL_stories.PeerStories Y0;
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
    public final dm8 b1;
    public boolean b2;
    public int b3;
    public final b6 c0;
    public final j3a c1;
    public int c2;
    public int c3;
    public final ti9 d0;
    public ArrayList d1;
    public final int d2;
    public lk8 d3;
    public final ImageView e0;
    public int e1;
    public TextView e2;
    public float e3;
    public final ta3 f0;
    public long f1;
    public k22 f2;
    public boolean f3;
    public final rsb g0;
    public boolean g1;
    public int g2;
    public fa7 g3;
    public final hl8 h0;
    public boolean h1;
    public int h2;
    public c8 h3;
    public rob i0;
    public boolean i1;
    public boolean i2;
    public c8 i3;
    public ls5 j0;
    public boolean j1;
    public xa1 j2;
    public final go0 j3;
    public ls5 k0;
    public boolean k1;
    public boolean k2;
    public final eb5 k3;
    public ls5 l0;
    public long l1;
    public float l2;
    public final xn0 l3;
    public int m0;
    public final float m1;
    public y61 m2;
    public goc m3;
    public final gvb n0;
    public int n1;
    public s n2;
    public tj1 n3;
    public final ql8 o0;
    public boolean o1;
    public int o2;
    public long o3;
    public final tk8 p0;
    public int p1;
    public boolean p2;
    public long p3;
    public final View q0;
    public int q1;
    public final s50 q2;
    public boolean q3;
    public final ImageView r0;
    public int r1;
    public final pp r2;
    public TLRPC.TL_channels_sendAsPeers r3;
    public final LinearLayout s0;
    public final em8 s1;
    public final go s2;
    public final lk8 s3;
    public final hl8 t0;
    public final dr t1;
    public final go t2;
    public int t3;
    public hp u0;
    public bm8 u1;
    public float u2;
    public final lk8 u3;
    public hp v0;
    public boolean v1;
    public long v2;
    public final ArrayList v3;
    public go w0;
    public nob w1;
    public boolean w2;
    public final ArrayList w3;
    public go x0;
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
    public final mj7 z3;

    /* JADX WARN: Multi-variable type inference failed */
    public fm8(Context context, final gvb gvbVar, dm8 dm8Var, ta3 ta3Var) {
        super(context, null);
        this.F0 = true;
        this.L0 = new ArrayList();
        this.V0 = -5;
        this.m1 = 1.0f;
        em8 em8Var = new em8(this);
        this.s1 = em8Var;
        this.U1 = -1.0f;
        this.V1 = -1.0f;
        this.W1 = -1.0f;
        this.d2 = ConnectionsManager.generateClassGuid();
        this.s2 = new go(this);
        this.t2 = new go(this);
        yt8 yt8Var = new yt8();
        this.B2 = yt8Var;
        this.I2 = 1.0f;
        byte b = 0;
        this.s3 = new lk8(this, b);
        this.u3 = new lk8(this, (byte) 1);
        this.v3 = new ArrayList();
        this.w3 = new ArrayList();
        this.z3 = new mj7(this, (byte) 7);
        this.A3 = new go(this);
        this.B3 = new go(this);
        this.C3 = new go(this);
        this.E3 = new Path();
        yt8Var.E = new zk8(this, b);
        s50 s50Var = new s50();
        s50Var.g = new ArrayList();
        this.q2 = s50Var;
        this.r2 = new pp((int[]) null);
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        gn gnVar = new gn(this, (byte) 4);
        this.I0 = gnVar;
        gnVar.E0 = false;
        gnVar.C1 = true;
        gnVar.y = true;
        gnVar.R(0);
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
        gnVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.R0 = new je0((bqd) null);
        this.n0 = gvbVar;
        this.b1 = dm8Var;
        this.t1 = dm8Var.g;
        this.w1 = wp7.w1(aee.w0).S1();
        dm8Var.l.setColor(-16777216);
        this.R1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.f0 = ta3Var;
        setClipChildren(false);
        kl8 kl8Var = new kl8(this, context, this.G0, ta3Var, gvbVar);
        this.N0 = kl8Var;
        xn0 xn0Var = new xn0(0.8f, fqd.De, ta3Var);
        this.l3 = xn0Var;
        ab5 ab5Var = new ab5();
        ab5Var.a(fr2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !pwa.e()) {
            this.k3 = null;
        } else {
            eb5 eb5Var = new eb5(ab5Var);
            this.k3 = eb5Var;
            eb5Var.m(an.M(8.0f));
            ab5Var = eb5Var;
        }
        tne tneVar = new tne(this);
        go0 go0Var = new go0(ab5Var, ab5Var, ab5Var);
        go0Var.h = tneVar;
        go0Var.i = this;
        this.j3 = go0Var;
        this.P1 = go0Var.c(this, xn0Var, false);
        eo0 c = go0Var.c(this, xn0Var, false);
        this.Q1 = c;
        c.v(an.M(32.0f));
        ml8 ml8Var = new ml8(this, context, dm8Var, gvbVar);
        this.G0 = ml8Var;
        ml8Var.setClipChildren(false);
        this.O0 = new s24(this.g2, ml8Var);
        ml8Var.addView(kl8Var, hyg.c(-1.0f, -1));
        ql8 ql8Var = new ql8(this, getContext(), gvbVar.H, gvbVar, ta3Var);
        this.o0 = ql8Var;
        ql8Var.e0.setOnClickListener(new mk8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.r0 = imageView;
        imageView.setImageDrawable(dm8Var.m);
        int M = an.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new mk8(this, (byte) 2));
        imageView.setContentDescription(oo6.M0(2131745015, null));
        y4h.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(dm8Var.n);
        imageView2.setPadding(M, M, M, M);
        hl8 hl8Var = new hl8(this, getContext(), (byte) 1);
        this.t0 = hl8Var;
        hp hpVar = this.v0;
        if (hpVar != null) {
            hpVar.setCallback(hl8Var);
        }
        hl8Var.setWillNotDraw(false);
        hl8Var.setOnClickListener(new mk8(this, (byte) 3));
        hl8 hl8Var2 = new hl8(this, getContext(), (byte) 2);
        this.h0 = hl8Var2;
        hp hpVar2 = this.u0;
        if (hpVar2 != null) {
            hpVar2.setCallback(hl8Var2);
        }
        hl8Var2.setWillNotDraw(false);
        hl8Var2.setOnClickListener(new mk8(this, (byte) 4));
        hl8Var2.setOnLongClickListener(new u0(this, gvbVar, (byte) 6));
        rob robVar = new rob(context, dm8Var);
        this.i0 = robVar;
        robVar.setPadding(M, M, M, M);
        hl8Var2.addView(this.i0, hyg.e(40, 40, 3));
        hl8Var.addView(imageView2, hyg.e(40, 40, 3));
        y4h.b(hl8Var2, 0.3f, 5.0f);
        y4h.b(hl8Var, 0.3f, 5.0f);
        final byte b2 = 1;
        gnVar.C1 = true;
        gnVar.o0(ml8Var);
        j3a j3aVar = new j3a(10);
        this.c1 = j3aVar;
        ml8Var.setOutlineProvider(j3aVar);
        ml8Var.setClipToOutline(true);
        addView(ml8Var);
        cm8 cm8Var = new cm8(context, em8Var);
        this.S0 = cm8Var;
        cm8Var.setOnClickListener(new View.OnClickListener(this) { // from class: nk8
            public final /* synthetic */ fm8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                gvb gvbVar2 = gvbVar;
                fm8 fm8Var = this.b;
                switch (b3) {
                    case 0:
                        if (!fm8Var.s1.h()) {
                            fm8Var.R0(true);
                            break;
                        } else {
                            gvbVar2.T();
                            if (!gvb.G1) {
                                wp7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            fm8Var.c0.setContentDescription(oo6.M0(!gvb.G1 ? 2131747948 : 2131743298, null));
                            break;
                        }
                    default:
                        long j = aee.h(fm8Var.g2).n;
                        long j2 = fm8Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                gvbVar2.L(qx1.ra(j2));
                                break;
                            } else {
                                gvbVar2.L(ProfileActivity.m3(j2));
                                break;
                            }
                        } else {
                            Bundle i = dd9.i(1, TeXSymbolParser.TYPE_ATTR);
                            i.putLong("dialog_id", fm8Var.f1);
                            gvbVar2.L(new jz6(i, null));
                            break;
                        }
                }
            }
        });
        ml8Var.addView(cm8Var, hyg.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, hyg.r(40, 40, 5));
        linearLayout.addView(hl8Var, hyg.r(40, 40, 5));
        linearLayout.addView(hl8Var2, hyg.r(40, 40, 5));
        addView(linearLayout, hyg.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.a0 = imageView3;
        imageView3.setImageDrawable(dm8Var.q);
        imageView3.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        imageView3.setBackground(fqd.d0(-1, 1, -1));
        imageView3.setContentDescription(oo6.M0(2131754834, null));
        ml8Var.addView(imageView3, hyg.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.b0 = imageView4;
        imageView4.setImageDrawable(dm8Var.r);
        imageView4.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        imageView4.setBackground(fqd.d0(-1, 1, -1));
        imageView4.setContentDescription(oo6.M0(2131754803, null));
        ml8Var.addView(imageView4, hyg.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new nw6(gvbVar, (byte) 15));
        imageView3.setOnClickListener(new hj(this, ta3Var, gvbVar, context, dm8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 24);
        this.c0 = b6Var;
        ml8Var.addView(b6Var, hyg.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        ti9 ti9Var = new ti9(context);
        this.d0 = ti9Var;
        ti9Var.setPadding(an.M(6.0f), an.M(6.0f), an.M(6.0f), an.M(6.0f));
        b6Var.addView(ti9Var);
        ImageView imageView5 = new ImageView(context);
        this.e0 = imageView5;
        imageView5.setPadding(an.M(6.0f), an.M(6.0f), an.M(6.0f), an.M(6.0f));
        imageView5.setImageDrawable(dm8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        rsb rsbVar = new rsb(context);
        this.g0 = rsbVar;
        rsbVar.setOnClickListener(new mk8(this, (byte) 0));
        ml8Var.addView(rsbVar, hyg.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b3 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: nk8
            public final /* synthetic */ fm8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                gvb gvbVar2 = gvbVar;
                fm8 fm8Var = this.b;
                switch (b32) {
                    case 0:
                        if (!fm8Var.s1.h()) {
                            fm8Var.R0(true);
                            break;
                        } else {
                            gvbVar2.T();
                            if (!gvb.G1) {
                                wp7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            fm8Var.c0.setContentDescription(oo6.M0(!gvb.G1 ? 2131747948 : 2131743298, null));
                            break;
                        }
                    default:
                        long j = aee.h(fm8Var.g2).n;
                        long j2 = fm8Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                gvbVar2.L(qx1.ra(j2));
                                break;
                            } else {
                                gvbVar2.L(ProfileActivity.m3(j2));
                                break;
                            }
                        } else {
                            Bundle i = dd9.i(1, TeXSymbolParser.TYPE_ATTR);
                            i.putLong("dialog_id", fm8Var.f1);
                            gvbVar2.L(new jz6(i, null));
                            break;
                        }
                }
            }
        });
        this.T0 = new xqb(this, dm8Var);
        ml8Var.addView(ql8Var, hyg.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.q0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        tk8 tk8Var = new tk8(this, context, gvbVar, gvbVar.w, view, frameLayout, gvbVar);
        this.p0 = tk8Var;
        ml8Var.addView(view, hyg.e(-1, q28.d3, 87));
        ml8Var.addView(tk8Var, hyg.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        ml8Var.addView(frameLayout, hyg.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = an.M(20.0f);
        int p = fr2.p(-1, 100);
        b6Var.setBackground(fqd.h0(M2, M2, M2, M2, 0, p, p));
        int M3 = an.M(20.0f);
        int p2 = fr2.p(-1, 100);
        imageView3.setBackground(fqd.h0(M3, M3, M3, M3, 0, p2, p2));
        int M4 = an.M(20.0f);
        int p3 = fr2.p(-1, 100);
        imageView4.setBackground(fqd.h0(M4, M4, M4, M4, 0, p3, p3));
        int M5 = an.M(20.0f);
        int p4 = fr2.p(-1, 100);
        imageView.setBackground(fqd.h0(M5, M5, M5, M5, 0, p4, p4));
        int M6 = an.M(20.0f);
        int p5 = fr2.p(-1, 100);
        hl8Var2.setBackground(fqd.h0(M6, M6, M6, M6, 0, p5, p5));
        int M7 = an.M(20.0f);
        int p6 = fr2.p(-1, 100);
        hl8Var.setBackground(fqd.h0(M7, M7, M7, M7, 0, p6, p6));
        qod qodVar = ql8Var.c0;
        View m = qodVar.m(context);
        an.F2(m);
        addView(m);
        qodVar.D = new ku1(this, (byte) 2);
        qodVar.Q(this);
    }

    public static void K0(mob mobVar, ImageReceiver imageReceiver, String str) {
        if (mobVar.s) {
            imageReceiver.X(null, null, mz5.g(mobVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Y(mz5.g(mobVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.g2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.s2.c;
        lla llaVar = this.n0.x;
        return (1.0f - (llaVar == null ? 0.0f : llaVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        gvb gvbVar;
        if (!this.s1.f || (gvbVar = this.n0) == null || gvbVar.E0 == null || p0(true)) {
            return 0L;
        }
        return gvbVar.E0.m();
    }

    public final boolean A0() {
        yk8 yk8Var = this.F1;
        if (yk8Var == null) {
            return false;
        }
        boolean z = yk8Var.r3;
        if (z) {
            yk8Var.n2();
        }
        an.i3(new lk8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        sk8 sk8Var;
        d01 d01Var;
        int i;
        wp7.g1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.F1.getTextWithEntities();
        long e = aee.h(this.g2).e();
        TLRPC.Peer l = this.n0.E0.l();
        if (l != null) {
            e = cm3.n(l);
        }
        Context context = getContext();
        int i2 = this.g2;
        String r = cm3.r(i2, this.f1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.o3;
        sk8 sk8Var2 = new sk8(this, (byte) 0);
        ta3 ta3Var = new ta3();
        d01 d01Var2 = new d01(1, (bqd) ta3Var, context, false);
        d01Var2.D();
        d01Var2.x0 = false;
        LinearLayout j3 = dd9.j(context, 1);
        d01Var2.Q = j3;
        int[] iArr = wp7.w1(i2).Z3;
        CharSequence k0 = hh7.k0(textWithEntities, false, false, new TextPaint());
        if (k0 instanceof Spannable) {
            Spannable spannable = (Spannable) k0;
            j = j2;
            sk8Var = sk8Var2;
            d01Var = d01Var2;
            i = ((ao[]) spannable.getSpans(0, k0.length(), ao.class)).length + ((l24[]) spannable.getSpans(0, k0.length(), l24.class)).length;
        } else {
            j = j2;
            sk8Var = sk8Var2;
            d01Var = d01Var2;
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
        View y71Var = new y71(null, context, true);
        mm6 mm6Var = new mm6();
        mm6Var.c = e;
        mm6Var.f = textWithEntities;
        mm6Var.g = jArr[0];
        hm6 hm6Var = new hm6(i2, context, true);
        LinearLayout j4 = dd9.j(context, 0);
        me meVar = new me(context, oo6.M0(2131748453, null), ta3Var);
        j4.addView(meVar, hyg.q(-1, -1, 1.0f, q28.w1, 0, 0, 5, 0));
        me meVar2 = new me(context, oo6.M0(2131748454, null), ta3Var);
        j4.addView(meVar2, hyg.q(-1, -1, 1.0f, q28.w1, 5, 0, 5, 0));
        me meVar3 = new me(context, oo6.M0(2131748455, null), ta3Var);
        j4.addView(meVar3, hyg.q(-1, -1, 1.0f, q28.w1, 5, 0, 0, 0));
        ds5 ds5Var = new ds5(context, ta3Var, r6);
        sk8 sk8Var3 = sk8Var;
        ege[] egeVarArr = {new cs5(jArr, y71Var, new gr2[1], mm6Var, hm6Var, i2, meVar, meVar2, meVar3, ds5Var, new boolean[]{true}, (byte) 0)};
        hm6Var.set(mm6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = wp7.w1(i2).r4.b3.f();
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
        if (arrayList.isEmpty() || ((Integer) w50.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        ds5Var.i0 = iArr5;
        ds5Var.setValue((int) jArr[0]);
        j3.addView(ds5Var, hyg.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        egeVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j3.addView(j4, hyg.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = fqd.d5;
        TextView b = q7h.b(context, 20.0f, i10, true, ta3Var);
        dd9.p(b, 17, null, 2131748450);
        j3.addView(b, hyg.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = q7h.b(context, 14.0f, i10, false, ta3Var);
        b2.setGravity(17);
        dd9.q(null, null, 2131748451, new Object[]{r}, b2);
        j3.addView(b2, hyg.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j3.addView(hm6Var, hyg.t(-2, -2, 17, 42, 22, 42, 20));
        j3.addView(y71Var, hyg.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        d01Var.show();
        y71Var.setOnClickListener(new k75(sk8Var3, jArr, d01Var, (byte) 4));
    }

    public final void C0() {
        em8 em8Var = this.s1;
        if (em8Var.a == null) {
            return;
        }
        xgd xgdVar = new xgd();
        xgdVar.id = em8Var.a.id;
        xgdVar.peer = wp7.w1(this.g2).n1(this.f1);
        ConnectionsManager.getInstance(this.g2).sendRequest(xgdVar, new gl8());
    }

    public final void D0() {
        if (this.F1 == null) {
            return;
        }
        d0();
        this.m2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.m2.X0(-1, true);
        y61 y61Var = this.m2;
        y61Var.d1 = this.f1;
        y61Var.v0();
        this.m2.j0().setText(this.F1.getFieldText());
        ((xub) this.u1).h(this.m2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.f1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog U0 = wp7.w1(this.g2).U0(this.f1);
        if (U0 != null) {
            bundle.putInt("message_id", U0.top_message);
        }
        this.n0.L(new qx1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((f7a) r5).X == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((y6a) r5).e0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        wm6 wm6Var;
        hu8 hu8Var;
        hu8 hu8Var2;
        if (!this.o1) {
            this.q2.e = null;
            return;
        }
        em8 em8Var = this.s1;
        if (!em8Var.f) {
            if (!em8Var.e) {
                lk4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((xub) this.u1).c(null, null, 0L, this.q2);
                s50 s50Var = this.q2;
                s50Var.e = null;
                s50Var.a = false;
                return;
            }
            if (em8Var.c() == null || !new File(this.s1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.s1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.f1;
                    try {
                        document2 = nob.B(this.g2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.s1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = gk4.I(this.g2).H(this.s1.a);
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
                            sb.append(URLEncoder.encode(gk4.D(document2), "UTF-8"));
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
                            Uri parse = Uri.parse("tg://" + gk4.t(null, document2) + sb.toString());
                            lk4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.v2 = (long) (hh7.K0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((xub) this.u1).c(document, uri, j, this.q2);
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
                lk4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.v2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                lk4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((xub) this.u1).c(document, uri, j, this.q2);
            this.G0.invalidate();
            return;
        }
        bm8 bm8Var = this.u1;
        TL_stories.StoryItem storyItem3 = em8Var.a;
        long j2 = this.f1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        s50 s50Var2 = this.q2;
        xub xubVar = (xub) bm8Var;
        xubVar.i(true, true);
        wm6 wm6Var2 = xubVar.d.E0;
        if (wm6Var2 == null || wm6Var2.b != j2 || !wm6Var2.i(inputGroupCall)) {
            xm6 xm6Var = xubVar.d.H0;
            if (xm6Var != null) {
                xm6Var.e(j2, null);
                xm6 xm6Var2 = xubVar.d.H0;
                xm6Var2.getClass();
                ipd ipdVar = xm6Var2.c;
                if (ipdVar != null) {
                    ipdVar.a();
                }
                dn6 dn6Var = xm6Var2.e;
                if (dn6Var != null) {
                    if (dn6Var.d != 0 || dn6Var.e != 0) {
                        dn6Var.e = 0;
                        dn6Var.d = 0;
                        dn6Var.requestLayout();
                    }
                    xa1 xa1Var = xm6Var2.f;
                    xa1Var.c = null;
                    xa1Var.invalidate();
                }
                xm6Var2.y = false;
                xm6Var2.f(false, false);
            }
            an6 an6Var = an6.H;
            if (an6Var == null || an6Var.b == null || (hu8Var2 = an6Var.a) == null || !hu8Var2.g() || !an6Var.b.i(inputGroupCall)) {
                wm6Var = null;
            } else {
                wm6Var = an6Var.b;
                if (an6Var.a != null) {
                    fu8 fu8Var = an6Var.e;
                    an6Var.e = null;
                    zm6 zm6Var = an6Var.d;
                    if (zm6Var != null) {
                        zm6Var.a = null;
                    }
                    cn6 cn6Var = an6Var.f;
                    an6Var.f = null;
                    an6Var.a.a(new de5((Object) fu8Var, (Object) cn6Var, (byte) 11));
                }
            }
            gvb gvbVar = xubVar.d;
            wm6 wm6Var3 = gvbVar.E0;
            if (wm6Var3 != null && wm6Var3 != wm6Var) {
                if (wm6Var3.n || an6.a(wm6Var3)) {
                    if (wm6Var == null) {
                        gvb gvbVar2 = xubVar.d;
                        xm6 xm6Var3 = gvbVar2.H0;
                        wm6 wm6Var4 = gvbVar2.E0;
                        if (wm6Var4 instanceof f7a) {
                            dn6 dn6Var2 = xm6Var3.e;
                            if (dn6Var2 != null) {
                            }
                        } else if (wm6Var4 instanceof y6a) {
                            ipd ipdVar2 = xm6Var3.c;
                            if (ipdVar2 == null) {
                                ipdVar2 = null;
                            }
                            if (ipdVar2 != null) {
                            }
                        } else {
                            xm6Var3.getClass();
                        }
                    }
                    xubVar.d.E0.d();
                } else {
                    xubVar.d.E0.h();
                }
                gvbVar = xubVar.d;
                gvbVar.E0 = null;
            }
            if (wm6Var != null) {
                gvbVar.E0 = wm6Var;
            }
            an6 an6Var2 = an6.H;
            if (an6Var2 != null && (hu8Var = an6Var2.a) != null && hu8Var.g()) {
                an6Var2.a.b();
            }
            gvb gvbVar3 = xubVar.d;
            fvb fvbVar = gvbVar3.D0;
            if (fvbVar != null) {
                fvbVar.release(null);
                gvbVar3 = xubVar.d;
                gvbVar3.D0 = null;
            }
            s50 s50Var3 = gvbVar3.J0;
            if (s50Var3 != null) {
                s50Var3.c = null;
                s50Var3.b = null;
                s50Var3.a = false;
                s50Var3.e = null;
                s50Var3.f = null;
                s50Var3.d = null;
                s50Var3.m();
                gvbVar3 = xubVar.d;
                gvbVar3.J0 = null;
            }
            if (gvbVar3.E0 == null) {
                wm6 wm6Var5 = wm6.Q;
                if (wm6Var5 == null || !wm6Var5.i(inputGroupCall)) {
                    gvb gvbVar4 = xubVar.d;
                    gvbVar4.E0 = wm6.g(xubVar.c, gvbVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    xubVar.d.E0 = wm6.Q;
                }
            }
            gvb gvbVar5 = xubVar.d;
            gvbVar5.H0.a(gvbVar5.E0);
            gvb gvbVar6 = xubVar.d;
            wm6 wm6Var6 = gvbVar6.E0;
            an6 an6Var3 = an6.H;
            if (an6Var3 == null) {
                an6Var3 = new an6();
                an6.H = an6Var3;
            }
            hu8 hu8Var3 = an6Var3.a;
            if (hu8Var3 != null && hu8Var3.f()) {
                hu8 hu8Var4 = an6Var3.a;
                if (hu8Var4.c != 0) {
                    if (an6Var3.b != wm6Var6) {
                        hu8Var4.b();
                    }
                    gvb gvbVar7 = xubVar.d;
                    gvbVar7.J0 = s50Var2;
                    s50Var2.a = false;
                    s50Var2.e = gvbVar7.C0;
                    s50Var2.f = gvbVar7.H0.getVideoTextureView();
                    gvb gvbVar8 = xubVar.d;
                    s50 s50Var4 = gvbVar8.J0;
                    xm6 xm6Var4 = gvbVar8.H0;
                    xm6Var4.getClass();
                    s50Var4.d = null;
                    s50Var4.b = gvbVar8.E0;
                    xm6Var4.e(j2, s50Var4);
                    xubVar.d.J0.m();
                }
            }
            an6Var3.c = gvbVar6;
            an6Var3.d(wm6Var6);
            hu8 hu8Var5 = an6Var3.a;
            if (hu8Var5 == null || !hu8Var5.f()) {
                an6Var3.a = qh3.c().h(an6Var3);
            }
            ym6 ym6Var = an6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.N1;
            LaunchActivity launchActivity2 = an6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.d1.remove(ym6Var);
                }
                an6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.d1.add(ym6Var);
                }
            }
            an6Var3.a.e();
            gvb gvbVar72 = xubVar.d;
            gvbVar72.J0 = s50Var2;
            s50Var2.a = false;
            s50Var2.e = gvbVar72.C0;
            s50Var2.f = gvbVar72.H0.getVideoTextureView();
            gvb gvbVar82 = xubVar.d;
            s50 s50Var42 = gvbVar82.J0;
            xm6 xm6Var42 = gvbVar82.H0;
            xm6Var42.getClass();
            s50Var42.d = null;
            s50Var42.b = gvbVar82.E0;
            xm6Var42.e(j2, s50Var42);
            xubVar.d.J0.m();
        }
        this.G0.invalidate();
    }

    public final void G0() {
        em8 em8Var = this.s1;
        TL_stories.StoryItem storyItem = em8Var.a;
        if ((storyItem == null && em8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = em8Var.f();
        boolean z = em8Var.e;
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
                lk4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String V0 = an.V0(parse);
                if (z31.b) {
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
                            xoa.S(getAccountInstance(), null, null, parse, null, null, this.f1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            xoa.S(getAccountInstance(), V0, str2, null, null, null, this.f1, null, null, storyItem, null, true, null, null);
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
        String V02 = an.V0(parse);
        if (z31.b) {
        }
        str2 = V02;
        if (z) {
        }
    }

    public final void I0(long j, boolean z) {
        if (this.o1 != z) {
            this.o1 = z;
            ti9 ti9Var = this.d0;
            if (z) {
                if (this.n0.a && Build.VERSION.SDK_INT < 33) {
                    gvb gvbVar = ((xub) this.u1).d;
                    gvbVar.o1 = true;
                    gvbVar.U();
                    mj7 mj7Var = this.z3;
                    an.r(mj7Var);
                    an.i3(mj7Var, 100L);
                }
                F0(j);
                X0();
                ti9Var.setAnimation(this.b1.u);
                this.o1 = true;
                this.S0.a.getImageReceiver().u0(true, true);
                em8 em8Var = this.s1;
                if (em8Var.a != null) {
                    lk4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + em8Var.a.id + " " + em8Var.d());
                }
            } else {
                Z();
                ti9Var.a();
                this.P0 = null;
                this.p2 = false;
                this.s2.f(true, 0.0f);
                this.G0.invalidate();
                invalidate();
                a0();
                gvb gvbVar2 = ((xub) this.u1).d;
                gvbVar2.L0 = false;
                gvbVar2.U();
            }
            this.I0.R(this.o1 ? 3 : 2);
            this.J0.R(this.o1 ? 2 : 0);
            this.K0.R(this.o1 ? 2 : 0);
            if (this.g1 || this.h1) {
                nob nobVar = this.w1;
                long j2 = this.f1;
                boolean z2 = this.o1;
                dv6 dv6Var = nobVar.m;
                coe coeVar = (coe) dv6Var.f(j2);
                if (coeVar == null) {
                    coeVar = new coe(nobVar.a, j2, nobVar);
                    dv6Var.k(j2, coeVar);
                }
                coeVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.f1 != j) {
            em8 em8Var = this.s1;
            em8Var.b = null;
            em8Var.a = null;
        }
        this.f1 = j;
        this.d1 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.n0.T0;
        nob nobVar = this.w1;
        boolean z = true;
        if (peerStories != null) {
            nobVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = nobVar.x(j);
        if (x == null) {
            x = nobVar.y(j);
        } else {
            z = false;
        }
        nobVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.p3 && this.q3 == z2) {
            return;
        }
        this.p3 = j;
        this.q3 = z2;
        cm8 cm8Var = this.S0;
        if (j < 0) {
            TLRPC.Chat O0 = wp7.w1(this.g2).O0(Long.valueOf(-j));
            xh0 xh0Var = cm8Var.b;
            xh0 xh0Var2 = cm8Var.b;
            xh0Var.l(an.E2(O0 == null ? "" : O0.title), false);
            if (O0 == null || !O0.verified) {
                xh0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(q28.d4);
            jr2 jr2Var = new jr2(mutate, null);
            jr2Var.x = true;
            int M = an.M(16.0f);
            int M2 = an.M(16.0f);
            jr2Var.h = M;
            jr2Var.n = M2;
            xh0Var2.i(jr2Var);
            return;
        }
        if (this.g1 && !z2) {
            cm8Var.b.l(oo6.M0(2131745197, null), false);
            cm8Var.b.i(null);
            return;
        }
        TLRPC.User b2 = wp7.w1(this.g2).b2(Long.valueOf(j));
        if (b2 == null || !b2.verified) {
            cm8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(q28.d4);
            jr2 jr2Var2 = new jr2(mutate2, null);
            jr2Var2.x = true;
            int M3 = an.M(16.0f);
            int M4 = an.M(16.0f);
            jr2Var2.h = M3;
            jr2Var2.n = M4;
            cm8Var.b.i(jr2Var2);
        }
        if (b2 != null) {
            cm8Var.b.l(o24.m(an.E2(a03.p(b2)), cm8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            cm8Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, lka lkaVar) {
        this.Q0 = f;
        this.e3 = 1.0f / f2;
        if (this.P0 != lkaVar) {
            this.P0 = lkaVar;
            if (lkaVar != null) {
                ImageReceiver imageReceiver = lkaVar.a;
                if (imageReceiver.m() != null) {
                    Bitmap copy = imageReceiver.m().copy(Bitmap.Config.ARGB_8888, false);
                    gn gnVar = this.I0;
                    gnVar.g0 = null;
                    gnVar.d1.setShader(null);
                    gnVar.t0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        em8 em8Var = this.s1;
        if (em8Var.a != null) {
            gvb gvbVar = this.n0;
            if (gvbVar.f != null) {
                String b = em8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.N1.startActivityForResult(Intent.createChooser(intent, oo6.M0(2131744299, null)), 500);
                    return;
                }
                fl8 fl8Var = new fl8(this, gvbVar.f.getContext(), b, b, wp7.w1(this.g2).r5() && (!(this.h1 || nee.C(this.f1)) || xg2.t0(this.h1 ? wp7.w1(this.g2).O0(Long.valueOf(-this.f1)) : null)), new gx0(this.f0, (byte) 5));
                this.D2 = fl8Var;
                fl8Var.c2 = true;
                TL_stories.StoryItem storyItem = em8Var.a;
                storyItem.dialogId = this.f1;
                fl8Var.z2 = storyItem;
                fl8Var.m2 = new al3((Object) this, (byte) 27);
                ((xub) this.u1).h(fl8Var);
            }
        }
    }

    public final void O0() {
        ml8 ml8Var = this.G0;
        ta3 ta3Var = this.f0;
        new w51(ml8Var, ta3Var).t(oo6.M0(2131743282, null), ta3Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = oo6.M0(R.string.AppName, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
        dfVar.X = oo6.M0(2131746782, null);
        ((xub) this.u1).h(dfVar);
    }

    public final void Q0(boolean z) {
        if (this.W2 != z) {
            em8 em8Var = this.s1;
            if (em8Var.a != null) {
                this.W2 = z;
                byte b = 0;
                if (z) {
                    this.V2.setVisibility(0);
                }
                this.V2.setStoryItem(em8Var.a);
                gvb gvbVar = ((xub) this.u1).d;
                gvbVar.s1 = z;
                gvbVar.U();
                if (!z) {
                    if (this.V2.getReactionsWindow() != null) {
                        this.V2.getReactionsWindow().e();
                    }
                    this.V2.animate().alpha(0.0f).setDuration(150L).setListener(new wk8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X2, z ? 1.0f : 0.0f);
                this.V2.setTransitionProgress(this.X2);
                ofFloat.addUpdateListener(new pk8(this, (byte) 1));
                ofFloat.addListener(new vk8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(c93.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.k0 == null) {
            ls5 ls5Var = new ls5(getContext(), 1);
            ls5Var.p(1.0f, -56.0f);
            this.k0 = ls5Var;
            ls5Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
            this.G0.addView(this.k0, hyg.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.k0.v(oo6.M0(z ? 2131744057 : 2131743907, null));
        this.k0.y();
    }

    public final void S0() {
        if (this.k1) {
            return;
        }
        byte b = 1;
        if (this.i1) {
            if (this.m3 != null && this.n3 != null) {
                ih6.j1(new hx0(this, (byte) 9), this.m3, this.n3, this.f1, true);
                return;
            }
            gvb gvbVar = this.n0;
            if (gvbVar != null) {
                gvbVar.n1 = true;
                gvbVar.U();
            }
            wp7.w1(this.g2).I0().a(this.f1, new sk8(this, b));
            return;
        }
        yk8 yk8Var = this.F1;
        int i = -this.V0;
        this.V0 = i;
        an.F3(i, yk8Var, null);
        oz0.H.a();
        String r = this.f1 >= 0 ? nee.r(wp7.w1(this.g2).b2(Long.valueOf(this.f1))) : "";
        boolean T3 = wp7.w1(this.g2).T3();
        ta3 ta3Var = this.f0;
        ml8 ml8Var = this.G0;
        (T3 ? new w51(ml8Var, ta3Var).Q(R.raw.star_premium_2, 36, an.X2(oo6.a0(null, null, 2131743207, r))) : new w51(ml8Var, ta3Var).K(R.raw.star_premium_2, an.X2(oo6.a0(null, null, 2131743207, r)), oo6.M0(2131743208, null), new lk8(this, (byte) 11))).j();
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
        fm8 currentPeerView;
        s sVar = this.n2;
        if (sVar != null) {
            sVar.l(false);
        }
        long j = this.f1;
        TL_stories.StoryItem storyItem = this.s1.a;
        gvb gvbVar = this.n0;
        gvbVar.getClass();
        if (j != 0 && storyItem != null) {
            gvb.H1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.M2 = true;
        wub wubVar = gvbVar.r0;
        if (wubVar != null && (currentPeerView = wubVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            p51 J = new w51(this.G0, this.f0).J(R.raw.forward, oo6.M0(2131748122, null), oo6.M0(2131742998, null), 5000, false, new lk8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        wp7.w1(this.g2).s0(this.f1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.g2;
        if (j > 0) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j));
            str = b2.first_name;
            z = b2.stories_hidden;
            chat = b2;
        } else {
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
            str = O0.title;
            z = O0.stories_hidden;
            chat = O0;
        }
        an.i3(new mv0(this, wp7.w1(this.g2), j, !z, str, chat), 200L);
    }

    public final void V() {
        rob robVar = this.i0;
        robVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new om(robVar, (byte) 1)).setDuration(150L).start();
        int M = an.M(8.0f);
        rob robVar2 = new rob(getContext(), this.b1);
        this.i0 = robVar2;
        robVar2.setPadding(M, M, M, M);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.8f);
        this.i0.setScaleY(0.8f);
        this.i0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.h0.addView(this.i0, hyg.e(40, 40, 3));
        this.U2 = false;
    }

    public final void V0() {
        if (wp7.w1(this.g2).r5()) {
            File f = this.s1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            fl8 fl8Var = this.D2;
            if (fl8Var != null) {
                fl8Var.dismiss();
            }
            an.i3(new lk8(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.G3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H3, z ? 1.0f : 0.0f);
        this.G3 = ofFloat;
        ofFloat.addUpdateListener(new pk8(this, (byte) 2));
        this.G3.addListener(new vk8(this, z, (byte) 1));
        this.G3.setDuration(420L);
        this.G3.setInterpolator(c93.h);
        this.G3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, o6e.D0()))) goto L413;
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
        mob mobVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        dvb dvbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        mob mobVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        vqb vqbVar;
        vqb vqbVar2;
        gvb gvbVar;
        boolean z7;
        yk8 yk8Var;
        mob mobVar3;
        p51 p51Var;
        TL_stories.StoryItem storyItem5;
        mob mobVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        wm6 wm6Var;
        TLRPC.MessageMedia messageMedia2;
        ls5 ls5Var;
        ls5 ls5Var2;
        gob gobVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        em8 em8Var;
        bm8 bm8Var;
        boolean z8;
        LinearLayout linearLayout;
        yk8 yk8Var2;
        byte b3;
        yk8 yk8Var3;
        t22 t22Var;
        mr2 mr2Var;
        ax7 ax7Var;
        em8 em8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        mob mobVar5;
        mob mobVar6;
        ls5 ls5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        em8 em8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        wm6 wm6Var2;
        boolean z12;
        gvb gvbVar2;
        wm6 wm6Var3;
        String str;
        wm6 wm6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        mob mobVar7;
        TLRPC.MessageMedia messageMedia3;
        gob gobVar2;
        if (this.Z0.isEmpty() && this.a1.isEmpty()) {
            return;
        }
        this.z2 = true;
        em8 em8Var4 = this.s1;
        TL_stories.StoryItem storyItem12 = em8Var4.a;
        mob mobVar8 = em8Var4.b;
        String s = epb.s();
        this.D0 = false;
        this.G2 = false;
        int i7 = this.n1;
        boolean z13 = this.x1;
        boolean z14 = this.y1;
        boolean z15 = this.z1;
        gvb gvbVar3 = this.n0;
        if (gvbVar3 == null || (gobVar2 = gvbVar3.R0) == null || gobVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.Z0.size()) ? null : (TL_stories.StoryItem) this.Z0.get(i7);
            int size = i7 - this.Z0.size();
            mobVar = (size < 0 || size >= this.a1.size()) ? null : (mob) this.a1.get(size);
        } else {
            mobVar = (i7 < 0 || i7 >= this.a1.size()) ? null : (mob) this.a1.get(i7);
            int size2 = i7 - this.a1.size();
            storyItem = (size2 < 0 || size2 >= this.Z0.size()) ? null : (TL_stories.StoryItem) this.Z0.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.s1.c = null;
        if (mobVar != null) {
            this.y1 = false;
            boolean z16 = mobVar.M;
            this.z1 = z16;
            this.x1 = !z16;
            gn gnVar = this.I0;
            gnVar.E0 = false;
            gnVar.v1 = (short) 150;
            Bitmap bitmap = mobVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (mobVar.s || mobVar.L) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                mobVar7 = mobVar;
                this.I0.X(null, null, mz5.g(mobVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                mobVar7 = mobVar;
                this.I0.X(null, null, mz5.g(mobVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            em8 em8Var5 = this.s1;
            em8Var5.b = mobVar7;
            em8Var5.j = null;
            em8Var5.i = null;
            em8Var5.a = null;
            em8Var5.d = false;
            em8Var5.e = em8Var5.j();
            TL_stories.StoryItem storyItem14 = em8Var5.a;
            em8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.N0.d(null, orb.a(mobVar7.c), this.O0);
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
                gvb gvbVar4 = this.n0;
                if (gvbVar4 != null) {
                    gvbVar4.o(true);
                    return;
                }
                return;
            }
            mob s2 = this.w1.s(this.f1, storyItem13);
            if (s2 != null) {
                this.y1 = true;
                gn gnVar2 = this.I0;
                gnVar2.E0 = false;
                gnVar2.v1 = this.M0 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    mobVar2 = s2;
                    gnVar2.Y(null, null, mz5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    mobVar2 = s2;
                    gnVar2.Y(null, null, mz5.g(str2), s, null, 0L, null, null, 0);
                }
                em8 em8Var6 = this.s1;
                em8Var6.b = mobVar2;
                em8Var6.j = null;
                em8Var6.i = null;
                em8Var6.a = null;
                em8Var6.d = false;
                em8Var6.e = em8Var6.j();
                TL_stories.StoryItem storyItem15 = em8Var6.a;
                em8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.N0.d(null, orb.a(mobVar2.c), this.O0);
                this.s1.c = storyItem13;
                this.y2 = false;
                this.x2 = false;
                this.w2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && hh7.W4(messageMedia4.getDocument());
                storyItem13.dialogId = this.f1;
                gn gnVar3 = this.I0;
                gnVar3.E0 = z3;
                gnVar3.v1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.G2 = true;
                    wp7.w1(this.g2).S1().o(storyItem13.id, this.f1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? lz5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (lz5.z().F(mz5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.I0.X(null, null, mz5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.I0.X(null, null, mz5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? lz5.i(photo.sizes) : null;
                            gn gnVar4 = this.I0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                gnVar4.Y(mz5.g(str4), s, mz5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                gnVar4.Y(mz5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        gvb gvbVar5 = this.n0;
                        Drawable s3 = ((gvbVar5.R0 != null || gvbVar5.Q0) && (dvbVar = gvbVar5.w0) != null && (imageReceiver = dvbVar.c) != null && dvbVar.o == storyItem13.id) ? imageReceiver.s() : null;
                        storyItem13.dialogId = this.f1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize w = gk4.w(1000, messageMedia7.getDocument().thumbs);
                            if (s3 == null) {
                                s3 = lz5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.I0.X(null, null, mz5.b(nob.B(this.g2, storyItem13)), s.concat("_pframe"), mz5.c(w, storyItem13.media.getDocument()), s, s3, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.I0.f();
                            } else {
                                if (s3 == null) {
                                    s3 = lz5.i(arrayList);
                                }
                                TLRPC.PhotoSize w2 = gk4.w(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                gk4.w(800, photo2.sizes);
                                gn gnVar5 = this.I0;
                                mz5 i10 = mz5.i(w2, photo2);
                                z6 = z5;
                                gnVar5.X(null, null, i10, s, null, null, s3, 0L, null, storyItem13, 0);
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
                    z19 = storyItem16.pinned || !epb.w(this.g2, storyItem16);
                    this.w2 = z19;
                }
                this.x2 = z19;
                if (z19 && this.h1) {
                    TLRPC.Chat O0 = wp7.w1(this.g2).O0(Long.valueOf(-this.f1));
                    this.x2 = O0 != null && xg2.t0(O0);
                }
                if (this.y2) {
                    boolean z20 = this.h1;
                    int i11 = this.g2;
                    if (z20) {
                        TLRPC.Chat O02 = wp7.w1(i11).O0(Long.valueOf(-this.f1));
                        this.y2 = (O02 == null || xg2.K(O02, false) == null) ? false : true;
                    } else {
                        TLRPC.User b22 = wp7.w1(i11).b2(Long.valueOf(this.f1));
                        this.y2 = (b22 == null || nee.p(b22) == null || !this.s1.a.isPublic) ? false : true;
                    }
                }
                o48.o0.b(new f48(o48.n(this.g2), this.f1, storyItem13.id, (byte) 1));
                storyItem4 = this.s1.a;
                if (storyItem4 != null && !z) {
                    this.n0.S0 = storyItem4.id;
                }
                this.n0.r0.A();
                this.C2 = true;
                if (!this.g1 || this.h1) {
                    c1(false);
                }
                em8 em8Var7 = this.s1;
                TL_stories.StoryItem storyItem17 = em8Var7.a;
                mob mobVar9 = em8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (mobVar9 == null || (vqbVar = mobVar9.c) == null) ? 0 : vqbVar.f) == (storyItem12 == null ? storyItem12.id : (mobVar8 == null || (vqbVar2 = mobVar8.c) == null) ? 0 : vqbVar2.f) && (mobVar8 == null || storyItem17 == null || !TextUtils.equals(mobVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.y1 == z6 && this.x1 == z2 && this.z1 == z4)) ? false : true;
                gvbVar = this.n0;
                if (gvbVar != null && (wm6Var4 = gvbVar.E0) != null) {
                    i6 = this.t3;
                    groupCall = wm6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((mobVar8 != null || (str = mobVar8.e) == null || !str.equals(this.s1.c())) && (storyItem12 == null || (storyItem5 = this.s1.a) == null || storyItem12.id != storyItem5.id)) {
                            yk8Var = this.F1;
                            if (yk8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(yk8Var.getEditField().getText())) {
                                    gvb gvbVar6 = this.n0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.F1.getEditField().getText();
                                    gvbVar6.getClass();
                                    gvb.N(j2, storyItem12, text);
                                }
                                n04 editField = this.F1.getEditField();
                                gvb gvbVar7 = this.n0;
                                long j3 = this.f1;
                                TL_stories.StoryItem storyItem18 = this.s1.a;
                                gvbVar7.getClass();
                                editField.setText(gvb.y(j3, storyItem18));
                                boolean z23 = this.s1.f;
                                yk8 yk8Var4 = this.F1;
                                if (z23) {
                                    yk8Var4.M1(false, false, false);
                                } else {
                                    yk8Var4.M1(true, true, false);
                                }
                            }
                            if (this.s1.f) {
                                z0();
                            }
                            this.O0.c();
                            this.A0 = 0L;
                            this.C0 = false;
                            mobVar3 = this.s1.b;
                            if (mobVar3 != null) {
                                vi9 vi9Var = this.S0.d;
                                if (vi9Var != null) {
                                    vi9Var.e(false, mobVar3.h);
                                }
                                this.S0.a.invalidate();
                            } else if (!z22) {
                                this.S0.h = 0.0f;
                            }
                            ml8 ml8Var = this.G0;
                            p51Var = p51.x;
                            if (p51Var != null && p51Var.h == ml8Var) {
                                p51Var.b();
                            }
                            this.o0.J();
                            a0();
                            z7 = true;
                        }
                        if (!z7 || (mobVar8 != null && this.s1.b == null)) {
                            this.S0.setOnSubtitleClick(null);
                            this.t3 = 0;
                            L0(this.f1, false, this.s1.f);
                            mobVar4 = this.s1.b;
                            if (mobVar4 != null) {
                                charSequence2 = mobVar4.M ? oo6.L0(2131750767) : epb.u(this.S0.c[0], this.y1);
                            } else {
                                boolean u0 = u0();
                                em8 em8Var8 = this.s1;
                                if (u0) {
                                    TL_stories.StoryItem storyItem19 = em8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = oo6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = oo6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        gvb gvbVar8 = this.n0;
                                        if (gvbVar8 != null && (gobVar = gvbVar8.R0) != null && (storyItem7 = this.s1.a) != null && gobVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new gr2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.S0.b(charSequence, z22);
                                    }
                                    ls5Var = this.j0;
                                    if (ls5Var != null) {
                                        ls5Var.f(false);
                                    }
                                    ls5Var2 = this.k0;
                                    if (ls5Var2 != null) {
                                        ls5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = em8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.L0(2131748464));
                                        spannableStringBuilder.setSpan(new em6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        gvb gvbVar9 = this.n0;
                                        if (gvbVar9 == null || (wm6Var = gvbVar9.E0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = wm6Var.s;
                                            i2 = 1;
                                            this.t3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) oo6.I(Math.max(i2, this.t3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = oo6.L0(2131752587);
                                    } else {
                                        b2 = 2;
                                        if (em8Var8.g() != null) {
                                            mpb g = this.s1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new gr2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                ye0 ye0Var = new ye0(15.0f, this.g2, this.S0.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(ye0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.g2;
                                                if (longValue > 0) {
                                                    TLRPC.User b23 = wp7.w1(i12).b2(g.b);
                                                    ye0Var.e(b23);
                                                    spannableStringBuilder2.append((CharSequence) nee.r(b23));
                                                } else {
                                                    TLRPC.Chat O03 = wp7.w1(i12).O0(Long.valueOf(-g.b.longValue()));
                                                    ye0Var.b(O03);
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
                                            this.S0.setOnSubtitleClick(new h46(this, g, (byte) 21));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            dw3 dw3Var = new dw3();
                                            dw3Var.b = an.M(1.5f);
                                            dw3Var.c = 5.0f;
                                            spannableString4.setSpan(dw3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) oo6.P(this.s1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.i1 || (storyItem6 = this.s1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = oo6.X(this.s1.a.date);
                                                String str6 = X;
                                                if (this.s1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    dw3 dw3Var2 = new dw3();
                                                    dw3Var2.b = an.M(1.5f);
                                                    dw3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(dw3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) oo6.L0(2131751133));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                ye0 ye0Var2 = new ye0(15.0f, this.g2, this.S0.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(ye0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = cm3.n(this.s1.a.from_id);
                                                int i13 = this.g2;
                                                if (n > 0) {
                                                    TLRPC.User b24 = wp7.w1(i13).b2(Long.valueOf(n));
                                                    ye0Var2.e(b24);
                                                    spannableStringBuilder3.append((CharSequence) nee.r(b24));
                                                } else {
                                                    TLRPC.Chat O04 = wp7.w1(i13).O0(Long.valueOf(-n));
                                                    ye0Var2.b(O04);
                                                    if (O04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) O04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.S0.setOnSubtitleClick(new a10(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                dw3 dw3Var3 = new dw3();
                                                dw3Var3.b = an.M(1.5f);
                                                dw3Var3.c = 5.0f;
                                                spannableString6.setSpan(dw3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) oo6.P(this.s1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    ls5Var = this.j0;
                                    if (ls5Var != null) {
                                    }
                                    ls5Var2 = this.k0;
                                    if (ls5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            ls5Var = this.j0;
                            if (ls5Var != null) {
                            }
                            ls5Var2 = this.k0;
                            if (ls5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        em8 em8Var9 = this.s1;
                        storyItem8 = em8Var9.a;
                        if (storyItem12 == storyItem8 && mobVar8 == em8Var9.b) {
                        }
                        this.s1.l();
                        em8Var = this.s1;
                        if ((!em8Var.g || storyItem12 != em8Var.a) && (bm8Var = this.u1) != null) {
                            gvb gvbVar10 = ((xub) bm8Var).d;
                            gvbVar10.c1 = false;
                            gvbVar10.U();
                        }
                        em8 em8Var10 = this.s1;
                        z8 = (em8Var10.f || (gvbVar2 = this.n0) == null || (wm6Var3 = gvbVar2.E0) == null || !em8Var10.i(wm6Var3.j()) || !this.n0.E0.e()) ? false : true;
                        if (z8 != this.k1) {
                            this.k1 = z8;
                            if (z8) {
                                j0();
                            }
                            if (this.K1 != null && (this.j1 || this.k1)) {
                                Y0();
                            }
                            yk8 yk8Var5 = this.F1;
                            if (yk8Var5 != null) {
                                yk8Var5.setEnabled((!this.j1 || this.s1.f) && !this.k1);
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
                            yk8 yk8Var6 = this.F1;
                            if (yk8Var6 != null) {
                                yk8Var6.setVisibility(8);
                            }
                            hl8 hl8Var = this.A1;
                            if (hl8Var != null) {
                                hl8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.s0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat O05 = this.f1 < j ? wp7.w1(this.g2).O0(Long.valueOf(-this.f1)) : null;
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
                                if ((nee.C(this.f1) || u0()) && (yk8Var2 = this.F1) != null) {
                                    yk8Var2.setVisibility(8);
                                } else if (!this.g1 && ((!this.h1 || (this.i1 && (xg2.q(O05) || xg2.s0(O05)))) && (yk8Var3 = this.F1) != null)) {
                                    b3 = 0;
                                    yk8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            yk8 yk8Var7 = this.F1;
                            if (yk8Var7 != null) {
                                yk8Var7.setOnSendButtonLongClick(this.s1.f ? new ok8(this, b3) : null);
                                yk8 yk8Var8 = this.F1;
                                boolean z24 = this.s1.f;
                                p0(true);
                                yk8Var8.a2(z24);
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
                            yk8 yk8Var9 = this.F1;
                            if (yk8Var9 != null) {
                                yk8Var9.setEnabled((!this.j1 || this.s1.f) && !this.k1);
                            }
                            hl8 hl8Var2 = this.A1;
                            if (hl8Var2 != null) {
                                hl8Var2.setVisibility((!this.g1 || this.s1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.E2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (nee.C(this.f1)) {
                                k0();
                                this.F2.setVisibility(0);
                            } else {
                                ac acVar = this.F2;
                                if (acVar != null) {
                                    acVar.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.s0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(u0() ? 8 : 0);
                            }
                        }
                        t22Var = this.G1;
                        if (t22Var != null) {
                            yk8 yk8Var10 = this.F1;
                            t22Var.setVisibility((yk8Var10 == null || yk8Var10.getVisibility() != 0 || this.s1.f) ? 8 : 0);
                        }
                        mr2Var = this.B1;
                        if (mr2Var != null) {
                            mr2Var.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.B1.a(this.p0.j0, false);
                            this.B1.setCount(this.p0.getUnreadMessagesCount());
                        }
                        ax7Var = this.E1;
                        if (ax7Var != null) {
                            if (!this.G2) {
                                em8 em8Var11 = this.s1;
                                if (em8Var11.f && (wm6Var2 = wm6.Q) != null && em8Var11.i(wm6Var2.j())) {
                                    i5 = 0;
                                    ax7Var.setVisibility(i5);
                                    ax7 ax7Var2 = this.E1;
                                    wm6 wm6Var5 = wm6.Q;
                                    ax7Var2.b(wm6Var5 == null && wm6Var5.r(), true);
                                    ax7 ax7Var3 = this.E1;
                                    wm6 wm6Var6 = wm6.Q;
                                    ax7Var3.a(wm6Var6 != null || wm6Var6.J, true);
                                }
                            }
                            i5 = 8;
                            ax7Var.setVisibility(i5);
                            ax7 ax7Var22 = this.E1;
                            wm6 wm6Var52 = wm6.Q;
                            ax7Var22.b(wm6Var52 == null && wm6Var52.r(), true);
                            ax7 ax7Var32 = this.E1;
                            wm6 wm6Var62 = wm6.Q;
                            ax7Var32.a(wm6Var62 != null || wm6Var62.J, true);
                        }
                        if (this.D1 != null) {
                            this.C1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.D1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.D1.getLayoutParams();
                            ax7 ax7Var4 = this.E1;
                            int M = an.M((ax7Var4 == null || ax7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.D1.setLayoutParams(layoutParams);
                            }
                        }
                        em8Var2 = this.s1;
                        if (!em8Var2.f || ((em8Var2.h == null && em8Var2.g() == null && this.s1.e() == null) || this.G2)) {
                            if (this.o1) {
                                gvb gvbVar11 = ((xub) this.u1).d;
                                gvbVar11.O0 = false;
                                gvbVar11.U();
                                bm8 bm8Var2 = this.u1;
                                this.N2 = false;
                                ((xub) bm8Var2).e();
                            }
                            this.o0.setVisibility(8);
                        } else {
                            qpb qpbVar = this.o0.e0;
                            em8 em8Var12 = this.s1;
                            CharSequence charSequence3 = em8Var12.h;
                            mpb g2 = em8Var12.g();
                            mpb e = this.s1.e();
                            if (this.n0.c1) {
                                em8 em8Var13 = this.s1;
                                if (!em8Var13.g && (storyItem11 = em8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    qpbVar.b(charSequence3, g2, e, z11, storyItem12 != this.s1.a);
                                    this.o0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            qpbVar.b(charSequence3, g2, e, z11, storyItem12 != this.s1.a);
                            this.o0.setVisibility(0);
                        }
                        storyItem9 = this.s1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.p0.q(this.f1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.p0.p(false, false);
                                    this.o3 = j;
                                    yk8 yk8Var11 = this.F1;
                                    if (yk8Var11 != null) {
                                        yk8Var11.R(true);
                                        this.F1.Q2();
                                        b0(true);
                                    }
                                }
                                this.p0.setVisibility(0);
                                this.G0.invalidate();
                                if (this.u1 != null && w0()) {
                                    ((xub) this.u1).a(this.n1, this.f1);
                                }
                                z9 = this.h1;
                                ImageView imageView3 = this.r0;
                                boolean z25 = this.w2;
                                if (z9) {
                                    if (z25 && !this.s1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    hl8 hl8Var3 = this.t0;
                                    if (hl8Var3 != null) {
                                        hl8Var3.setVisibility(8);
                                    }
                                    this.h0.setVisibility((this.g1 || this.s1.f) ? 8 : 0);
                                    this.h0.getLayoutParams().width = an.M(40.0f);
                                } else {
                                    if (z25 && !this.s1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    hl8 hl8Var4 = this.t0;
                                    if (hl8Var4 != null) {
                                        hl8Var4.setVisibility((!this.x2 || this.s1.f) ? 8 : 0);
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
                                            hh7 hh7Var = (hh7) this.n0.R0.i.get(i4);
                                            if (hh7Var != null && hh7Var.i1() == i14) {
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
                                b6 b6Var = this.c0;
                                if (z10) {
                                    b6Var.setVisibility(8);
                                } else {
                                    b6Var.setVisibility(0);
                                    this.I2 = this.s1.h() ? 1.0f : 0.5f;
                                    boolean h = this.s1.h();
                                    ti9 ti9Var = this.d0;
                                    if (h) {
                                        ti9Var.setVisibility(0);
                                        this.e0.setVisibility(8);
                                        b6 b6Var2 = this.c0;
                                        this.n0.getClass();
                                        b6Var2.setContentDescription(oo6.L0(!gvb.G1 ? 2131747948 : 2131743298));
                                    } else {
                                        ti9Var.setVisibility(8);
                                        this.e0.setVisibility(0);
                                        this.c0.setContentDescription(oo6.L0(2131747720));
                                    }
                                    this.c0.setAlpha((1.0f - this.H3) * this.I2);
                                }
                                em8 em8Var14 = this.s1;
                                mobVar5 = em8Var14.b;
                                if (mobVar5 == null) {
                                    this.g0.a(this.g1, mobVar5, z21 && this.F3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = em8Var14.a;
                                    rsb rsbVar = this.g0;
                                    boolean z26 = this.g1;
                                    if (storyItem21 != null) {
                                        rsbVar.b(z26, storyItem21, z21 && this.F3);
                                    } else {
                                        rsbVar.b(z26, null, z21 && this.F3);
                                    }
                                }
                                this.F3 = false;
                                this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -an.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.U2 = false;
                                    TL_stories.StoryItem storyItem22 = this.s1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.i0.setReaction(null);
                                    } else {
                                        this.i0.setReaction(kl9.d(reaction));
                                    }
                                }
                                mobVar6 = this.s1.b;
                                if (mobVar6 == null && mobVar6.M) {
                                    g0();
                                    this.N1.set(this.s1.b.c.x);
                                    this.N1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.O1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.O1 = null;
                                    }
                                    wqb wqbVar = this.N1;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = wqbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(c93.h);
                                        this.O1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        wqbVar.setAlpha(1.0f);
                                    }
                                } else if (this.N1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.O1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.O1 = null;
                                    }
                                    if (z21 && this.N1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.N1.animate().alpha(0.0f).setDuration(180L).setInterpolator(c93.h).withEndAction(new lk8(this, b2));
                                        this.O1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.N1.setAlpha(0.0f);
                                        this.N1.setVisibility(8);
                                    }
                                }
                                dm8 dm8Var = this.b1;
                                this.n0.getClass();
                                dm8Var.a(gvb.G1, false);
                                if (this.o1 && this.s1.a != null) {
                                    lk4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                                }
                                if (this.g1) {
                                    ela.d(this.g2, this.f1, this.s1.a);
                                }
                                xh0 xh0Var = this.S0.b;
                                gob gobVar3 = this.n0.R0;
                                xh0Var.setPadding(0, 0, (gobVar3 != null || gobVar3.g() == this.r1) ? 0 : an.M(56.0f), 0);
                                wp7.w1(this.g2).o4.l(this.s1.a);
                                if (!z && !this.g1 && this.d3 == null && !pwa.R && pwa.S) {
                                    lk8 lk8Var = new lk8(this, (byte) 3);
                                    this.d3 = lk8Var;
                                    an.i3(lk8Var, 500L);
                                }
                                ls5Var3 = this.k0;
                                if ((ls5Var3 != null || !ls5Var3.c0) && this.s1.h()) {
                                    this.n0.getClass();
                                    if (gvb.G1) {
                                        i3 = 0;
                                        if (wp7.g1().getInt("taptostorysoundhint", 0) < 2) {
                                            an.r(this.u3);
                                            an.i3(this.u3, 250L);
                                        }
                                        imageView = this.a0;
                                        if (imageView != null) {
                                            imageView.setVisibility((!u0() || v0() || ((em8Var3 = this.s1) != null && em8Var3.e)) ? i3 : 8);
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
                            ((xub) this.u1).a(this.n1, this.f1);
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
                        b6 b6Var3 = this.c0;
                        if (z10) {
                        }
                        em8 em8Var142 = this.s1;
                        mobVar5 = em8Var142.b;
                        if (mobVar5 == null) {
                        }
                        this.F3 = false;
                        this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -an.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        mobVar6 = this.s1.b;
                        if (mobVar6 == null) {
                        }
                        if (this.N1 != null) {
                        }
                        dm8 dm8Var2 = this.b1;
                        this.n0.getClass();
                        dm8Var2.a(gvb.G1, false);
                        if (this.o1) {
                            lk4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                        }
                        if (this.g1) {
                        }
                        xh0 xh0Var2 = this.S0.b;
                        gob gobVar32 = this.n0.R0;
                        xh0Var2.setPadding(0, 0, (gobVar32 != null || gobVar32.g() == this.r1) ? 0 : an.M(56.0f), 0);
                        wp7.w1(this.g2).o4.l(this.s1.a);
                        if (!z) {
                            lk8 lk8Var2 = new lk8(this, (byte) 3);
                            this.d3 = lk8Var2;
                            an.i3(lk8Var2, 500L);
                        }
                        ls5Var3 = this.k0;
                        if (ls5Var3 != null) {
                        }
                        this.n0.getClass();
                        if (gvb.G1) {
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
                if (mobVar8 != null) {
                }
                yk8Var = this.F1;
                if (yk8Var != null) {
                }
                if (this.s1.f) {
                }
                this.O0.c();
                this.A0 = 0L;
                this.C0 = false;
                mobVar3 = this.s1.b;
                if (mobVar3 != null) {
                }
                ml8 ml8Var2 = this.G0;
                p51Var = p51.x;
                if (p51Var != null) {
                    p51Var.b();
                }
                this.o0.J();
                a0();
                z7 = true;
                if (z7) {
                }
                this.S0.setOnSubtitleClick(null);
                this.t3 = 0;
                L0(this.f1, false, this.s1.f);
                mobVar4 = this.s1.b;
                if (mobVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                ls5Var = this.j0;
                if (ls5Var != null) {
                }
                ls5Var2 = this.k0;
                if (ls5Var2 != null) {
                }
                em8 em8Var92 = this.s1;
                storyItem8 = em8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.s1.l();
                em8Var = this.s1;
                if (!em8Var.g) {
                }
                gvb gvbVar102 = ((xub) bm8Var).d;
                gvbVar102.c1 = false;
                gvbVar102.U();
                em8 em8Var102 = this.s1;
                if (em8Var102.f) {
                }
                if (z8 != this.k1) {
                }
                linearLayout = this.K1;
                if (linearLayout != null) {
                }
                if (this.G2) {
                }
                t22Var = this.G1;
                if (t22Var != null) {
                }
                mr2Var = this.B1;
                if (mr2Var != null) {
                }
                ax7Var = this.E1;
                if (ax7Var != null) {
                }
                if (this.D1 != null) {
                }
                em8Var2 = this.s1;
                if (em8Var2.f) {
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
                b6 b6Var32 = this.c0;
                if (z10) {
                }
                em8 em8Var1422 = this.s1;
                mobVar5 = em8Var1422.b;
                if (mobVar5 == null) {
                }
                this.F3 = false;
                this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -an.M(44.0f) : 0.0f);
                if (z7) {
                }
                mobVar6 = this.s1.b;
                if (mobVar6 == null) {
                }
                if (this.N1 != null) {
                }
                dm8 dm8Var22 = this.b1;
                this.n0.getClass();
                dm8Var22.a(gvb.G1, false);
                if (this.o1) {
                }
                if (this.g1) {
                }
                xh0 xh0Var22 = this.S0.b;
                gob gobVar322 = this.n0.R0;
                xh0Var22.setPadding(0, 0, (gobVar322 != null || gobVar322.g() == this.r1) ? 0 : an.M(56.0f), 0);
                wp7.w1(this.g2).o4.l(this.s1.a);
                if (!z) {
                }
                ls5Var3 = this.k0;
                if (ls5Var3 != null) {
                }
                this.n0.getClass();
                if (gvb.G1) {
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
        em8 em8Var72 = this.s1;
        TL_stories.StoryItem storyItem172 = em8Var72.a;
        mob mobVar92 = em8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (mobVar92 == null || (vqbVar = mobVar92.c) == null) ? 0 : vqbVar.f) == (storyItem12 == null ? storyItem12.id : (mobVar8 == null || (vqbVar2 = mobVar8.c) == null) ? 0 : vqbVar2.f)) {
        }
        if (z21) {
        }
        gvbVar = this.n0;
        if (gvbVar != null) {
            i6 = this.t3;
            groupCall = wm6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (mobVar8 != null) {
        }
        yk8Var = this.F1;
        if (yk8Var != null) {
        }
        if (this.s1.f) {
        }
        this.O0.c();
        this.A0 = 0L;
        this.C0 = false;
        mobVar3 = this.s1.b;
        if (mobVar3 != null) {
        }
        ml8 ml8Var22 = this.G0;
        p51Var = p51.x;
        if (p51Var != null) {
        }
        this.o0.J();
        a0();
        z7 = true;
        if (z7) {
        }
        this.S0.setOnSubtitleClick(null);
        this.t3 = 0;
        L0(this.f1, false, this.s1.f);
        mobVar4 = this.s1.b;
        if (mobVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        ls5Var = this.j0;
        if (ls5Var != null) {
        }
        ls5Var2 = this.k0;
        if (ls5Var2 != null) {
        }
        em8 em8Var922 = this.s1;
        storyItem8 = em8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.s1.l();
        em8Var = this.s1;
        if (!em8Var.g) {
        }
        gvb gvbVar1022 = ((xub) bm8Var).d;
        gvbVar1022.c1 = false;
        gvbVar1022.U();
        em8 em8Var1022 = this.s1;
        if (em8Var1022.f) {
        }
        if (z8 != this.k1) {
        }
        linearLayout = this.K1;
        if (linearLayout != null) {
        }
        if (this.G2) {
        }
        t22Var = this.G1;
        if (t22Var != null) {
        }
        mr2Var = this.B1;
        if (mr2Var != null) {
        }
        ax7Var = this.E1;
        if (ax7Var != null) {
        }
        if (this.D1 != null) {
        }
        em8Var2 = this.s1;
        if (em8Var2.f) {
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
        b6 b6Var322 = this.c0;
        if (z10) {
        }
        em8 em8Var14222 = this.s1;
        mobVar5 = em8Var14222.b;
        if (mobVar5 == null) {
        }
        this.F3 = false;
        this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -an.M(44.0f) : 0.0f);
        if (z7) {
        }
        mobVar6 = this.s1.b;
        if (mobVar6 == null) {
        }
        if (this.N1 != null) {
        }
        dm8 dm8Var222 = this.b1;
        this.n0.getClass();
        dm8Var222.a(gvb.G1, false);
        if (this.o1) {
        }
        if (this.g1) {
        }
        xh0 xh0Var222 = this.S0.b;
        gob gobVar3222 = this.n0.R0;
        xh0Var222.setPadding(0, 0, (gobVar3222 != null || gobVar3222.g() == this.r1) ? 0 : an.M(56.0f), 0);
        wp7.w1(this.g2).o4.l(this.s1.a);
        if (!z) {
        }
        ls5Var3 = this.k0;
        if (ls5Var3 != null) {
        }
        this.n0.getClass();
        if (gvb.G1) {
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
        if (wp7.w1(this.g2).B2()) {
            i5.b(this.g2);
            return;
        }
        int i = pwa.Z;
        if (i <= 0 || !this.O2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        pwa.Z = i2;
        pwa.R(i2);
        df dfVar = new df(0, this.f0, getContext());
        dfVar.setTitle(oo6.M0(2131744338, null));
        dfVar.n(oo6.M0(2131744339, null));
        String M0 = oo6.M0(2131746309, null);
        pf pfVar = new pf(runnable, (byte) 15);
        dfVar.p0 = M0;
        dfVar.q0 = pfVar;
        String M02 = oo6.M0(2131752532, null);
        le8 le8Var = new le8((byte) 8);
        dfVar.r0 = M02;
        dfVar.s0 = le8Var;
        dfVar.show();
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
        int max = (int) (Math.max(an.f1().x, an.f1().y) / an.p);
        String o = jl4.o(max, max, "_");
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
            ((fk9) arrayList.get(i6)).b(false);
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
                    K0((mob) arrayList14.get(i - arrayList2.size()), imageReceiver, o);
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
                    mob s = this.w1.s(j, storyItem3);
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
                        int i10 = (messageMedia == null || !hh7.W4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.X(mz5.g(str4), o.concat("_pframe"), mz5.g(storyItem3.firstFramePath), o, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = o;
                                imageReceiver.Y(mz5.g(str4), str5, null, null, null, 0L, null, null, 0);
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
                                TLRPC.PhotoSize y = gk4.y(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                mz5 b = mz5.b(nob.B(this.g2, storyItem3));
                                String concat = o.concat("_pframe");
                                mz5 c = mz5.c(y, storyItem3.media.getDocument());
                                storyItem = storyItem3;
                                str = null;
                                imageReceiver2.X(b, concat, c, o, null, null, null, 0L, null, storyItem, 0);
                                i4 = z;
                            } else {
                                str = null;
                                storyItem = storyItem3;
                                TLRPC.Photo photo = messageMedia2 != null ? messageMedia2.photo : null;
                                if (photo == null || (arrayList6 = photo.sizes) == null) {
                                    imageReceiver2.f();
                                    i4 = z;
                                } else {
                                    TLRPC.PhotoSize y2 = gk4.y(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    gk4.w(800, photo.sizes);
                                    imageReceiver2.X(null, null, mz5.i(y2, photo), o, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !hh7.W4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = nob.B(this.g2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = gk4.I(this.g2).H(storyItem);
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
                            sb.append(URLEncoder.encode(gk4.D(B), "UTF-8"));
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
                                arrayList7.add(Uri.parse("tg://" + gk4.t(str, B) + sb2));
                                arrayList8 = arrayList4;
                                try {
                                    arrayList8.add(B);
                                    i7 = i2;
                                    if (i7 == 1) {
                                        try {
                                            if ((fx3.b() >= 3000000 ? true : i4) != false) {
                                                gk4.I(this.g2).a0(B, storyItem, 1, 1);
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
                            if (storyItem.media_areas.get(i12) instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = (TL_stories.TL_mediaAreaSuggestedReaction) storyItem.media_areas.get(i12);
                                fk9 fk9Var = new fk9(this);
                                fk9Var.e(kl9.d(tL_mediaAreaSuggestedReaction.reaction));
                                fk9Var.b(this.E0);
                                arrayList10 = arrayList5;
                                arrayList10.add(fk9Var);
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
        xub xubVar = (xub) this.u1;
        gvb gvbVar = xubVar.d;
        if (pwa.j() && pwa.b()) {
            boolean z2 = gvbVar.K0;
            ArrayList arrayList17 = gvbVar.P0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((fvb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                fvb fvbVar = new fvb(gvbVar, gvbVar.G0, gvbVar.F0);
                fvbVar.setOnSeekUpdate(new yob(xubVar, fvbVar, (byte) 19));
                fvbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                fvbVar.document = document;
                if (document != null) {
                    tl4.M.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = tl4.L;
                }
                fvbVar.preparePlayer(uri, gvb.G1, gvb.E1);
                arrayList17.add(fvbVar);
                if (arrayList17.size() > 2) {
                    ((fvb) arrayList17.remove(i13)).release(null);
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
        cm8 cm8Var = this.S0;
        je0 je0Var = this.R0;
        if (j >= 0) {
            this.g1 = j == aee.h(this.g2).e();
            TLRPC.User b2 = wp7.w1(this.g2).b2(Long.valueOf(this.f1));
            TL_account.RequirementToContact T2 = wp7.w1(this.g2).T2(this.f1);
            this.j1 = !aee.h(this.g2).p() && (T2 instanceof TL_account.requirementToContactPremium);
            this.l1 = cm3.j(T2);
            je0Var.q(b2);
            cm8Var.a.getImageReceiver().T(b2, je0Var, null);
            L0(this.f1, true, false);
        } else {
            this.g1 = false;
            this.h1 = true;
            if (this.w1.g(j)) {
                this.f3 = true;
            } else {
                boolean z = z31.a;
            }
            TLRPC.Chat O0 = wp7.w1(this.g2).O0(Long.valueOf(-this.f1));
            boolean V = xg2.V(O0);
            this.i1 = !V;
            if (!V && wp7.w1(this.g2).P0(-this.f1) == null) {
                ms7.b0(this.g2).I0(-this.f1, true, new CountDownLatch(1), false, false, 0);
            }
            this.j1 = this.i1 && !xg2.q(O0);
            this.l1 = wp7.w1(this.g2).Q1(this.f1);
            je0Var.p(O0);
            cm8Var.a.getImageReceiver().T(O0, je0Var, null);
            L0(this.f1, true, false);
        }
        if (this.o1 && (this.g1 || this.h1)) {
            nob nobVar = this.w1;
            long j2 = this.f1;
            dv6 dv6Var = nobVar.m;
            coe coeVar = (coe) dv6Var.f(j2);
            if (coeVar == null) {
                coeVar = new coe(nobVar.a, j2, nobVar);
                dv6Var.k(j2, coeVar);
            }
            coeVar.b(true);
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
        ml8 ml8Var = this.G0;
        gvb gvbVar = this.n0;
        int i2 = 8;
        em8 em8Var = this.s1;
        if (z2) {
            l0();
            if (this.F1 == null && (this.i1 || em8Var.f)) {
                f0();
            }
            if (this.F1 != null) {
                TLRPC.Chat O02 = wp7.w1(this.g2).O0(Long.valueOf(-this.f1));
                yk8 yk8Var = this.F1;
                if (em8Var.f || (!u0() && this.i1 && (xg2.q(O02) || xg2.s0(O02)))) {
                    i2 = 0;
                }
                yk8Var.setVisibility(i2);
                yk8 yk8Var2 = this.F1;
                boolean z3 = em8Var.f;
                p0(true);
                yk8Var2.a2(z3);
                this.F1.h2(em8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                n04 editField = this.F1.getEditField();
                long j3 = this.f1;
                TL_stories.StoryItem storyItem = em8Var.a;
                gvbVar.getClass();
                editField.setText(gvb.y(j3, storyItem));
                this.F1.S1(this.g2, this.f1);
                this.F1.J2(O02, null);
            }
            hp hpVar = this.u0;
            ta3 ta3Var = this.f0;
            if (hpVar == null) {
                hp hpVar2 = new hp(false, false, false);
                this.u0 = hpVar2;
                hl8 hl8Var = this.h0;
                hpVar2.setCallback(hl8Var);
                this.u0.u(ta3Var.h(fqd.A6));
                this.u0.w(an.M(14.0f));
                this.w0 = new go(hl8Var);
            }
            hl8 hl8Var2 = this.t0;
            if (hl8Var2 != null && this.v0 == null) {
                hp hpVar3 = new hp(false, false, false);
                this.v0 = hpVar3;
                hpVar3.setCallback(hl8Var2);
                this.v0.u(ta3Var.h(fqd.A6));
                this.v0.w(an.M(14.0f));
                this.x0 = new go(hl8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.e1 = getStoriesCount();
            ml8Var.invalidate();
            invalidate();
        } else if (this.g1) {
            l0();
            boolean z4 = em8Var.f;
            hl8 hl8Var3 = this.A1;
            if (z4) {
                hl8Var3.setVisibility(8);
                if (this.F1 == null) {
                    f0();
                }
                this.F1.setVisibility(0);
            } else {
                hl8Var3.setVisibility(0);
                yk8 yk8Var3 = this.F1;
                if (yk8Var3 != null) {
                    yk8Var3.setVisibility(8);
                }
            }
            yk8 yk8Var4 = this.F1;
            if (yk8Var4 != null) {
                boolean z5 = em8Var.f;
                p0(true);
                yk8Var4.a2(z5);
                this.F1.h2(em8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.d1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(gvbVar.S0));
                    if (indexOf < 0 && !this.d1.isEmpty()) {
                        if (gvbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (gvbVar.S0 < ((Integer) w50.g(1, this.d1)).intValue()) {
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
            ml8Var.invalidate();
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
                this.K1.setVisibility(((!this.j1 || em8Var.f) && !this.k1) ? 8 : 0);
            }
            wqb wqbVar = this.N1;
            if (wqbVar != null) {
                wqbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            yk8 yk8Var5 = this.F1;
            if (yk8Var5 != null) {
                yk8Var5.setVisibility((u0() || nee.C(this.f1)) ? 8 : 0);
                yk8 yk8Var6 = this.F1;
                boolean z6 = em8Var.f;
                p0(true);
                yk8Var6.a2(z6);
                this.F1.h2(em8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                n04 editField2 = this.F1.getEditField();
                long j4 = this.f1;
                TL_stories.StoryItem storyItem2 = em8Var.a;
                gvbVar.getClass();
                editField2.setText(gvb.y(j4, storyItem2));
                this.F1.S1(this.g2, this.f1);
                TLRPC.UserFull c2 = wp7.w1(this.g2).c2(this.f1);
                if (c2 != null) {
                    this.F1.J2(null, c2);
                } else {
                    wp7.w1(this.g2).k3(wp7.w1(this.g2).b2(Long.valueOf(this.f1)), this.d2, false, null);
                }
            }
            this.e1 = getStoriesCount();
            hl8 hl8Var4 = this.A1;
            if (hl8Var4 != null) {
                hl8Var4.setVisibility(8);
            }
            ml8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.k1;
        TextView textView = this.L1;
        if (z) {
            if (textView != null) {
                textView.setText(oo6.M0(2131748462, null));
            }
            TextView textView2 = this.M1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(oo6.M0(this.i1 ? 2131744115 : 2131743943, null));
        }
        TextView textView3 = this.M1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.M1.setText(oo6.M0(2131743942, null));
        }
    }

    public final void Z() {
        ql8 ql8Var = this.o0;
        if (ql8Var.c0.w()) {
            ql8Var.c0.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.d1;
        gvb gvbVar = this.n0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.a1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((mob) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == gvbVar.S0) {
                        this.n1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.d1.indexOf(Integer.valueOf(gvbVar.S0));
            if (indexOf < 0 && !this.d1.isEmpty()) {
                if (gvbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (gvbVar.S0 < ((Integer) w50.g(1, this.d1)).intValue()) {
                    indexOf = this.d1.size() - 1;
                }
            }
            this.n1 = i + indexOf;
        } else {
            int i3 = gvbVar.h1.get(this.f1, -1);
            this.n1 = i3;
            if (i3 == -1 && !gvbVar.Q0 && (peerStories = this.Y0) != null && peerStories.max_read_id > 0) {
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
            ((xub) this.u1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.h3;
        if (c8Var == null || this.g3 == null || c8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(gvb.E1 - 0.2f) < 0.05f) {
                this.h3.setSubtext(oo6.M0(2131743020, null));
            } else if (Math.abs(gvb.E1 - 0.5f) < 0.05f) {
                this.h3.setSubtext(oo6.M0(2131743022, null));
            } else if (Math.abs(gvb.E1 - 1.0f) < 0.05f) {
                this.h3.setSubtext(oo6.M0(2131743023, null));
            } else if (Math.abs(gvb.E1 - 1.5f) < 0.05f) {
                this.h3.setSubtext(oo6.M0(2131743024, null));
            } else {
                float abs = Math.abs(gvb.E1 - 2.0f);
                c8 c8Var2 = this.h3;
                if (abs < 0.05f) {
                    c8Var2.setSubtext(oo6.M0(2131743021, null));
                } else {
                    c8Var2.setSubtext(oo6.a0(null, null, 2131743025, d7b.a(gvb.E1).concat("x")));
                }
            }
        }
        this.g3.K0(z, gvb.E1);
    }

    public final void b0(boolean z) {
        if (this.F1 != null && this.J2 && this.E0) {
            lk8 lk8Var = this.s3;
            an.r(lk8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.w1.B;
            this.F1.R(true);
            boolean z2 = this.j1;
            em8 em8Var = this.s1;
            if ((z2 && !em8Var.f) || this.k1) {
                this.O2 = false;
                this.F1.setEnabled(false);
                this.F1.c2(" ", z);
                return;
            }
            if (this.l1 > 0) {
                this.O2 = false;
                this.F1.setEnabled(true);
                this.F1.c2(xhb.b1(oo6.a0(null, null, 2131743375, oo6.E(this.l1, ','))), z);
                return;
            }
            if (!em8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.g2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.O2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.g2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.F1.getEditField().getPaint().measureText(oo6.a0(null, null, 2131744341, String.format(locale, "%02d:%02d", 99, 99)));
                    this.F1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.F1.getEditField().getMeasuredWidth();
                    yk8 yk8Var = this.F1;
                    if (f >= measuredWidth) {
                        String a0 = oo6.a0(null, null, 2131744341, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        yk8Var.e = a0;
                        yk8Var.f = format;
                        yk8Var.F2(z);
                    } else {
                        yk8Var.c2(oo6.a0(null, null, 2131744342, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    an.i3(lk8Var, 1000L);
                    return;
                }
            }
            this.O2 = false;
            this.F1.setEnabled(true);
            boolean z3 = em8Var.f;
            yk8 yk8Var2 = this.F1;
            if (!z3) {
                yk8Var2.c2(oo6.M0(this.i1 ? 2131745812 : 2131745817, null), z);
                return;
            }
            long starsPrice = yk8Var2.getStarsPrice();
            yk8 yk8Var3 = this.F1;
            if (starsPrice <= 0) {
                yk8Var3.c2(oo6.M0(2131751928, null), z);
                return;
            }
            yk8Var3.c2(xhb.h1(false, oo6.a0(null, null, 2131751927, oo6.E((int) starsPrice, ',')), this.F1.r7), z);
            gr2 gr2Var = this.F1.r7[0];
            if (gr2Var != null) {
                gr2Var.K = 0.9f;
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        gob gobVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.Z0;
        arrayList.clear();
        gvb gvbVar = this.n0;
        if (!gvbVar.Q0) {
            ArrayList arrayList2 = this.d1;
            int i = 0;
            ArrayList arrayList3 = this.a1;
            if (arrayList2 != null && (gobVar = gvbVar.R0) != null) {
                if (gobVar instanceof aob) {
                    arrayList3.clear();
                    ArrayList E = wp7.w1(this.g2).S1().E(this.f1);
                    String str = ((aob) gvbVar.R0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            mob mobVar = (mob) E.get(i2);
                            vqb vqbVar = mobVar.c;
                            if (vqbVar != null && !vqbVar.g && TextUtils.equals(vqbVar.K0, str)) {
                                arrayList3.add(mobVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.d1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    hh7 f = gvbVar.R0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (gvbVar.R0 != null) {
                while (i < gvbVar.R0.i.size()) {
                    arrayList.add(((hh7) gvbVar.R0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = gvbVar.T0;
                if (peerStories == null || cm3.n(peerStories.peer) != this.f1) {
                    x = this.w1.x(this.f1);
                    this.Y0 = x;
                    if (x == null) {
                        x = this.w1.y(this.f1);
                        this.Y0 = x;
                    }
                } else {
                    x = gvbVar.T0;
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
        } else if (!gvbVar.V0) {
            arrayList.add(gvbVar.W0);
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
            wk9 wk9Var = this.V2;
            if (i > 0) {
                an.x1(wk9Var.getReactionsWindow().c);
                return true;
            }
            wk9Var.getReactionsWindow().d();
            return true;
        }
        kl8 kl8Var = this.N0;
        if (kl8Var != null) {
            ls5 ls5Var = kl8Var.c;
            if (ls5Var != null) {
                ls5Var.f(true);
                kl8Var.c = null;
            }
            kl8Var.b = null;
            kl8Var.invalidate();
            kl8Var.b(false);
        }
        ql8 ql8Var = this.o0;
        if (ql8Var.c0.w()) {
            ql8Var.c0.e(false);
            return true;
        }
        ls5 ls5Var2 = this.j0;
        if (ls5Var2 != null) {
            ls5Var2.f(true);
        }
        ls5 ls5Var3 = this.k0;
        if (ls5Var3 != null) {
            ls5Var3.f(true);
        }
        ms5 ms5Var = this.A2;
        if (ms5Var != null) {
            ms5Var.a();
        }
        am8 am8Var = this.X0;
        if (am8Var != null && am8Var.a) {
            am8Var.a();
            return true;
        }
        yk8 yk8Var = this.F1;
        if (yk8Var != null && yk8Var.b1()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
            boolean z = this.F1.g1;
            df dfVar = alertDialog$Builder.a;
            if (z) {
                dfVar.V = oo6.M0(2131751318, null);
                dfVar.X = oo6.M0(2131751319, null);
            } else {
                dfVar.V = oo6.M0(2131751315, null);
                dfVar.X = oo6.M0(2131751316, null);
            }
            alertDialog$Builder.j(oo6.M0(2131751317, null), new jk8(this, b));
            alertDialog$Builder.g(oo6.M0(2131751694, null), null);
            ((xub) this.u1).h(dfVar);
            return true;
        }
        wk9 wk9Var2 = this.J1;
        if (wk9Var2 != null && wk9Var2.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
            this.J1.getReactionsWindow().d();
            return true;
        }
        yk8 yk8Var2 = this.F1;
        if (yk8Var2 != null && yk8Var2.Z0()) {
            int i2 = this.c2;
            yk8 yk8Var3 = this.F1;
            if (i2 > 0) {
                an.x1(yk8Var3.getEmojiView());
                return true;
            }
            yk8Var3.R0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < an.M(20.0f)) {
            if (ql8Var.getVisibility() != 0 || ql8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            ql8Var.D();
            this.K2 = false;
            this.G0.invalidate();
            return true;
        }
        yk8 yk8Var4 = this.F1;
        if (yk8Var4 != null) {
            long j = this.f1;
            TL_stories.StoryItem storyItem = this.s1.a;
            Editable editText = yk8Var4.getEditText();
            this.n0.getClass();
            gvb.N(j, storyItem, editText);
        }
        an.x1(this.F1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        k22 k22Var;
        boolean z2;
        int i2;
        em8 em8Var = this.s1;
        TL_stories.StoryItem storyItem = em8Var.a;
        if (storyItem == null) {
            storyItem = em8Var.c;
        }
        boolean z3 = this.h1;
        if (z3 || this.g1) {
            if (storyItem == null) {
                this.e2.setText("");
                this.j2.setVisibility(8);
                this.f2.setVisibility(8);
                return;
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            gvb gvbVar = this.n0;
            hl8 hl8Var = this.h0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.e2.setText(gvbVar.R0 == null ? oo6.M0(2131747692, null) : oo6.M0(2131747691, null));
                    this.e2.setTranslationX(an.M(16.0f));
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
                        TLObject f2 = wp7.w1(this.g2).f2(storyItem.views.recent_viewers.get(i4).longValue());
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
                        k22Var = this.f2;
                        if (i6 >= i) {
                            break;
                        }
                        k22Var.b(i6, this.g2, null);
                        i6++;
                    }
                    k22Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        gr2 gr2Var = new gr2(R.drawable.mini_views_likes, 0);
                        gr2Var.y = -53704;
                        gr2Var.n = an.M(0.2f);
                        spannableStringBuilder.setSpan(gr2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        gr2 gr2Var2 = new gr2(R.drawable.mini_repost_story, 0);
                        gr2Var2.y = -14161823;
                        gr2Var2.n = an.M(0.2f);
                        spannableStringBuilder.setSpan(gr2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.e2.setText(spannableStringBuilder);
                    k22 k22Var2 = this.f2;
                    if (i5 == 0) {
                        k22Var2.setVisibility(8);
                        this.e2.setTranslationX(an.M(16.0f));
                    } else {
                        k22Var2.setVisibility(0);
                        this.e2.setTranslationX(an.M(10.0f) + wr1.i(i5, 1, an.M(20.0f), an.M(24.0f) + an.M(13.0f)));
                    }
                    this.j2.setVisibility(0);
                }
                hl8Var.getLayoutParams().width = an.M(40.0f);
                this.s0.requestLayout();
                return;
            }
            if (storyViews == null) {
                storyViews = new TL_stories.TL_storyViews();
                storyItem.views = storyViews;
            }
            if (storyViews.views_count <= 0) {
                storyViews.views_count = 1;
            }
            hp hpVar = this.v0;
            if (hpVar == null || (i2 = storyViews.forwards_count) <= 0) {
                this.z0 = false;
            } else {
                hpVar.t(Integer.toString(i2), z && this.z0, true);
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
                go goVar = this.x0;
                if (goVar != null) {
                    goVar.f(true, this.z0 ? 1.0f : 0.0f);
                }
            }
            TLRPC.Chat O0 = wp7.w1(this.g2).O0(Long.valueOf(-this.f1));
            if (!(this.i1 && (xg2.q(O0) || xg2.s0(O0))) && storyItem.views.views_count > 0) {
                this.e2.setText(gvbVar.R0 == null ? oo6.M0(2131747692, null) : oo6.M0(2131747691, null));
                this.e2.setTranslationX(an.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new gr2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) an.p0(storyItem.views.views_count, 0));
                this.e2.setText(spannableStringBuilder2);
            } else {
                this.e2.setText("");
            }
            hl8Var.getLayoutParams().width = (int) (an.M(40.0f) + (this.y0 ? this.u0.d + an.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin = an.M(40.0f) + hl8Var.getLayoutParams().width;
            hl8 hl8Var2 = this.t0;
            if (hl8Var2 != null) {
                hl8Var2.getLayoutParams().width = (int) (an.M(40.0f) + (this.z0 ? this.v0.d + an.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin += hl8Var2.getLayoutParams().width;
                hl8Var2.requestLayout();
            }
            this.A1.requestLayout();
            hl8Var.requestLayout();
            this.f2.setVisibility(8);
            this.j2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = em8Var.a;
            kl8 kl8Var = this.N0;
            if (storyItem2 == null) {
                kl8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < kl8Var.getChildCount(); i8++) {
                if (kl8Var.getChildAt(i8) instanceof usb) {
                    ((usb) kl8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.m2 == null) {
            y61 y61Var = new y61(this, getContext(), this.f0);
            this.m2 = y61Var;
            y61Var.g3 = new dl8(this);
            y61Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            y61 y61Var2 = this.m2;
            y61Var2.a1 = true;
            y61Var2.v0();
            y61 y61Var3 = this.m2;
            y61Var3.b1 = new el8(this);
            y61Var3.j0().setText(this.F1.getFieldText());
        }
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    public final void d1() {
        /*
            Method dump skipped, instructions count: 1594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fm8.d1():void");
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wm6 wm6Var;
        int i3 = q28.E5;
        gvb gvbVar = this.n0;
        boolean z = false;
        if (i == i3 || (i == q28.G5 && gvbVar.R0 == objArr[0])) {
            bm8 bm8Var = this.u1;
            if (bm8Var == null || !((xub) bm8Var).d.K0) {
                if (this.o1) {
                    b1();
                    if (this.e1 == 0) {
                        if (this.i2) {
                            return;
                        }
                        this.i2 = true;
                        ((xub) this.u1).j();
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
                TL_stories.PeerStories peerStories = gvbVar.T0;
                if (peerStories != null) {
                    this.w1.U(peerStories, true);
                } else {
                    long j = this.f1;
                    if (j != 0) {
                        nob nobVar = this.w1;
                        TL_stories.PeerStories x = nobVar.x(j);
                        if (x == null) {
                            x = nobVar.y(j);
                            z = true;
                        }
                        nobVar.U(x, z);
                    }
                }
                c8 c8Var = this.W0;
                if (c8Var != null) {
                    c8Var.animate().alpha((this.w1.L(this.f1) && this.s1.e && !pwa.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == q28.s3) {
            W0(false);
            return;
        }
        if (i == q28.r4) {
            this.o0.e0.invalidate();
            return;
        }
        if (i == q28.M5) {
            b0(true);
            return;
        }
        if (i == q28.e3) {
            xz n = wp7.w1(this.g2).S1().n();
            if (n == null || !n.a(this.g2, 1) || this.u1 == null) {
                return;
            }
            hx0 hx0Var = new hx0(this, (byte) 9);
            Context X = an.X(getContext());
            if (X == null) {
                X = LaunchActivity.N1;
            }
            ((xub) this.u1).h(new ih6(n.b(), this.g2, null, X, hx0Var));
            return;
        }
        if (i == q28.o3) {
            TL_account.RequirementToContact T2 = wp7.w1(this.g2).T2(this.f1);
            boolean z2 = this.f1 >= 0 && !aee.h(this.g2).p() && (T2 instanceof TL_account.requirementToContactPremium);
            if (this.j1 == z2 && this.l1 == cm3.j(T2)) {
                return;
            }
            this.j1 = z2;
            this.l1 = cm3.j(T2);
            W0(false);
            b0(true);
            return;
        }
        if (i == q28.V) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.f1 == (-((TLRPC.ChatFull) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != q28.H2) {
            if (i == q28.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (gvbVar == null || (wm6Var = gvbVar.E0) == null || wm6Var.j() != longValue) {
            return;
        }
        W0(false);
        yk8 yk8Var = this.F1;
        if (yk8Var != null) {
            yk8Var.R(true);
            this.F1.O2(true);
            b0(true);
        }
        tk8 tk8Var = this.p0;
        if (tk8Var != null) {
            wm6 wm6Var2 = tk8Var.T;
            if (tk8Var.L != (wm6Var2 != null ? wm6Var2.m() : 0L)) {
                tk8Var.e.O(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lz1 lz1Var;
        Canvas canvas2;
        hp hpVar;
        hp hpVar2;
        d1();
        if (this.h1 && (hpVar2 = this.u0) != null) {
            hpVar2.setBounds(0, 0, getMeasuredWidth(), an.M(40.0f));
        }
        if (this.h1 && (hpVar = this.v0) != null) {
            hpVar.setBounds(0, 0, getMeasuredWidth(), an.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.Y2;
        LinearLayout linearLayout = this.s0;
        hl8 hl8Var = this.h0;
        if (z) {
            float measuredWidth = (hl8Var.getMeasuredWidth() / 2.0f) + hl8Var.getX() + linearLayout.getX();
            float measuredHeight = (hl8Var.getMeasuredHeight() / 2.0f) + hl8Var.getY() + linearLayout.getY();
            int M = an.M(24.0f);
            float f = M / 2.0f;
            float V1 = an.V1(this.a3, measuredWidth - f, c93.g.getInterpolation(this.Z2));
            float V12 = an.V1(this.b3, measuredHeight - f, this.Z2);
            int Y1 = an.Y1(this.Z2, this.c3, M);
            if (this.T2) {
                pn pnVar = this.S2;
                if (pnVar != null) {
                    float f2 = Y1;
                    pnVar.setBounds((int) V1, (int) V12, (int) (V1 + f2), (int) (V12 + f2));
                    this.S2.draw(canvas);
                }
            } else {
                float f3 = Y1;
                ImageReceiver imageReceiver = this.R2;
                imageReceiver.h0(V1, V12, f3, f3);
                imageReceiver.g(canvas);
            }
        }
        if (this.U2) {
            float measuredWidth2 = (hl8Var.getMeasuredWidth() / 2.0f) + hl8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (hl8Var.getMeasuredHeight() / 2.0f) + hl8Var.getY() + linearLayout.getY();
            int M2 = an.M(120.0f);
            if (this.T2) {
                rn rnVar = this.Q2;
                if (rnVar != null) {
                    float f4 = M2 / 2.0f;
                    rnVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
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
                imageReceiver2.h0(f7, f8, f5, f5);
                imageReceiver2.g(canvas);
                if (imageReceiver2.x() != null && imageReceiver2.x().w()) {
                    this.U2 = false;
                }
            }
        }
        yk8 yk8Var = this.F1;
        if (yk8Var != null) {
            lz1 lz1Var2 = yk8Var.q2;
            lz1 lz1Var3 = yk8Var.r2;
            if (yk8Var.getAlpha() == 0.0f || (lz1Var = yk8Var.i1) == null || lz1Var.getParent() == null || yk8Var.i1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(yk8Var.i1.getX() + lz1Var2.getX() + lz1Var3.getX() + yk8Var.getX(), yk8Var.i1.getY() + lz1Var2.getY() + lz1Var3.getY() + yk8Var.getY());
            if (yk8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, yk8Var.getMeasuredWidth(), yk8Var.getMeasuredHeight(), (int) (yk8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            yk8Var.i1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        eb5 eb5Var;
        float M;
        if (view == this.H2) {
            canvas.save();
            canvas.clipRect(0.0f, this.H2.getY(), getMeasuredWidth(), this.H2.getY() + this.H2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        yk8 yk8Var = this.F1;
        Paint paint = this.R1;
        hl8 hl8Var = this.h0;
        dm8 dm8Var = this.b1;
        if (view == yk8Var) {
            float f = this.U1;
            em8 em8Var = this.s1;
            if (f > 0.0f && !em8Var.f) {
                dm8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), dm8Var.l);
            }
            RectF rectF = dm8Var.h;
            RectF rectF2 = dm8Var.i;
            RectF rectF3 = dm8Var.j;
            rectF.set(this.F1.getX(), this.F1.getY() + this.F1.getAnimatedTop() + an.M(1.33f), this.F1.getX() + this.F1.getMeasuredWidth(), this.F1.getY() + this.F1.getMeasuredHeight());
            float M2 = an.M(40.0f);
            if (em8Var.f) {
                M = an.M(46.0f);
                M2 = an.M(46.0f);
                ax7 ax7Var = this.E1;
                if (ax7Var != null && ax7Var.getVisibility() == 0) {
                    M2 += an.M(46.0f);
                }
            } else {
                if (this.w2) {
                    M2 += an.M(46.0f);
                }
                if (this.x2 && this.h1) {
                    M2 += an.M(46.0f);
                }
                if (hl8Var != null && hl8Var.getVisibility() == 0) {
                    M2 = (M2 - an.M(40.0f)) + hl8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(an.M(10.0f) + M, ((this.F1.getY() + this.F1.getMeasuredHeight()) - an.M(5.0f)) - an.M(38.0f), (getMeasuredWidth() - an.M(10.0f)) - M2, (this.F1.getY() + this.F1.getMeasuredHeight()) - an.M(5.0f));
            this.F1.setTranslationX((1.0f - this.U1) * M);
            this.F1.getEditField().setTranslationY(jl4.z(1.0f, this.U1, -an.M(2.0f), this.F1.getMeasuredHeight() > an.M(50.0f) ? ((1.0f - this.U1) * (this.F1.getMeasuredHeight() - an.M(50.0f))) + 0.0f : 0.0f));
            float M3 = an.M(50.0f) / 2.0f;
            an.Z1(this.U1, rectF2, dm8Var.h, rectF3);
            eo0 eo0Var = this.P1;
            if (eo0Var != null) {
                eo0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                eo0Var.s(M3);
                eo0Var.setAlpha((int) ((1.0f - this.H3) * (1.0f - this.V1) * 255.0f * getHideInterfaceAlpha()));
                eo0Var.draw(canvas);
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
            if (yk8Var != null && yk8Var.a1(view)) {
                float M4 = an.M(30.0f);
                RectF rectF4 = dm8Var.k;
                RectF rectF5 = dm8Var.k;
                rectF4.set(0.0f, view.getY() + an.M(1.0f), getWidth(), an.M(20.0f) + getHeight());
                this.E3.rewind();
                this.E3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.E3);
                eo0 eo0Var2 = this.Q1;
                if (eo0Var2 != null) {
                    eo0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    eo0Var2.t(M4, M4, M4, M4);
                    eo0Var2.setAlpha(q28.d4);
                    eo0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.J1 || this.F1 == null) {
                if (view == this.V2) {
                    view.setTranslationY((this.s0.getY() + (hl8Var.getY() + (-(r2.getMeasuredHeight() - this.V2.getPaddingBottom())))) - an.M(18.0f));
                } else {
                    ml8 ml8Var = this.G0;
                    if (view == ml8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (eb5Var = this.k3) != null && !eb5Var.r) {
                        RecordingCanvas j2 = eb5Var.j(getMeasuredWidth(), getMeasuredHeight());
                        j2.drawColor(fr2.f(0.2f, -16777216, -1));
                        j2.translate(ml8Var.getX(), ml8Var.getY());
                        view.draw(j2);
                        eb5Var.k();
                    }
                }
            } else {
                view.setTranslationY(((this.F1.getY() + this.F1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - an.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.B1 != null || getContext() == null) {
            return;
        }
        mr2 mr2Var = new mr2(getContext(), this.l3);
        this.B1 = mr2Var;
        mr2Var.setOnClickListener(new mk8(this, (byte) 5));
        addView(this.B1, hyg.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        ta3 ta3Var = this.f0;
        yk8 yk8Var = new yk8(this, an.X(getContext()), this, new gx0(ta3Var, (byte) 4));
        this.F1 = yk8Var;
        n04 editField = yk8Var.getEditField();
        editField.getClass();
        e04 e04Var = new e04(editField, (byte) 0);
        editField.x0 = e04Var;
        e04Var.q(true);
        editField.x0.u(editField.B0);
        editField.x0.w(editField.getPaint().getTextSize());
        e04 e04Var2 = new e04(editField, (byte) 1);
        editField.y0 = e04Var2;
        e04Var2.b = 5;
        e04Var2.u(editField.B0);
        editField.y0.w(editField.getPaint().getTextSize());
        this.F1.getEditField().setScaleX(0.0f);
        this.F1.setOverrideKeyboardAnimation(true);
        this.F1.setClipChildren(false);
        this.F1.setDelegate(new al8(this));
        setDelegate(this.F1);
        yk8 yk8Var2 = this.F1;
        yk8Var2.l6 = false;
        yk8Var2.m6 = true;
        if (this.s1.f) {
            yk8Var2.M1(false, false, false);
        } else {
            yk8Var2.M1(true, true, false);
        }
        this.F1.updateColors();
        yk8 yk8Var3 = this.F1;
        yk8Var3.n6 = true;
        addView(yk8Var3, hyg.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.r3 != null) {
            this.F1.O2(false);
        }
        this.F1.y3 = this.d2;
        s50 s50Var = this.q2;
        ((ArrayList) s50Var.g).add(this.G0);
        ((ArrayList) s50Var.g).add(this);
        if (this.E0) {
            this.F1.p1();
        }
        b0(false);
        if (u0()) {
            this.F1.setVisibility(8);
        }
        t22 t22Var = new t22(getContext(), ta3Var, this.l3, this.j3);
        this.G1 = t22Var;
        t22Var.setOnClickListener(new jk8(this, (byte) 2));
        addView(this.G1, hyg.e(57, q28.W4, 85));
        this.G1.setVisibility(8);
        this.F1.setSideButtonsForAttach(this.G1);
        this.m0 = getChildCount();
    }

    public final void g0() {
        if (this.N1 != null) {
            return;
        }
        wqb wqbVar = new wqb(getContext(), this.f0);
        this.N1 = wqbVar;
        wqbVar.setOnClickListener(new mk8(this, (byte) 7));
        this.N1.setAlpha(0.0f);
        this.N1.setVisibility(8);
        addView(this.N1, hyg.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        ml8 ml8Var = this.G0;
        Bitmap createBitmap = Bitmap.createBitmap(ml8Var.getWidth(), ml8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.n1;
    }

    public nob getStoriesController() {
        return wp7.w1(this.g2).S1();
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
        ax7 ax7Var = new ax7(getContext(), this.l3);
        this.E1 = ax7Var;
        ax7Var.setOnClickListener(new mk8(this, (byte) 9));
        ax7 ax7Var2 = this.E1;
        wm6 wm6Var = wm6.Q;
        boolean z = true;
        ax7Var2.b(wm6Var != null && wm6Var.r(), false);
        ax7 ax7Var3 = this.E1;
        wm6 wm6Var2 = wm6.Q;
        if (wm6Var2 != null && !wm6Var2.J) {
            z = false;
        }
        ax7Var3.a(z, false);
        addView(this.E1, hyg.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.D1 != null || getContext() == null) {
            return;
        }
        this.C1 = new oa8(getContext(), this.g2);
        pa8 pa8Var = new pa8(getContext(), this.C1, this.l3);
        this.D1 = pa8Var;
        pa8Var.setOnClickListener(new mk8(this, (byte) 10));
        this.D1.setOnLongClickListener(new ok8(this, (byte) 1));
        addView(this.D1, hyg.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.C1, hyg.d(q28.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        this.L1.setText(oo6.M0(this.i1 ? 2131744115 : 2131743943, null));
        TextView textView2 = new TextView(getContext());
        this.M1 = textView2;
        textView2.setTextColor(-1);
        this.M1.setTextSize(1, 12.0f);
        TextView textView3 = this.M1;
        int M = an.M(40.0f);
        textView3.setBackground(fqd.h0(M, M, M, M, 452984831, 855638015, 855638015));
        this.M1.setGravity(17);
        y4h.a(this.M1);
        this.M1.setText(oo6.M0(2131743942, null));
        this.M1.setPadding(an.M(7.0f), 0, an.M(7.0f), 0);
        this.K1.addView(imageView, hyg.t(22, 22, 16, 12, 1, 4, 0));
        this.K1.addView(this.L1, hyg.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.K1.addView(this.M1, hyg.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.F1.addView(this.K1, hyg.d(-1, -1.0f, q28.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.F2 != null) {
            return;
        }
        ac acVar = new ac(getContext(), (byte) 29);
        this.F2 = acVar;
        acVar.setTextSize(1, 14.0f);
        this.F2.setTextColor(fr2.f(0.5f, -16777216, -1));
        this.F2.setGravity(19);
        this.F2.setText(oo6.M0(2131743941, null));
        addView(this.F2, hyg.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.A1 != null) {
            return;
        }
        hl8 hl8Var = new hl8(this, getContext(), (byte) 0);
        this.A1 = hl8Var;
        hl8Var.setClickable(true);
        addView(this.A1, hyg.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        xa1 xa1Var = new xa1(this, getContext());
        this.j2 = xa1Var;
        xa1Var.setOnClickListener(new mk8(this, (byte) 8));
        this.A1.addView(this.j2, hyg.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        k22 k22Var = new k22((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.f2 = k22Var;
        k22Var.setAvatarsTextSize(an.M(18.0f));
        this.A1.addView(this.f2, hyg.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.e2 = textView;
        textView.setTextSize(1, 14.0f);
        this.e2.setTextColor(-1);
        this.A1.addView(this.e2, hyg.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.b1.s);
        xa1 xa1Var2 = this.j2;
        int M = an.M(15.0f);
        int p = fr2.p(-1, q28.E1);
        xa1Var2.setBackground(fqd.h0(M, M, M, M, 0, p, p));
        imageView.setBackground(fqd.L(fr2.p(-1, q28.E1), -an.M(2.0f), -an.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.s1.f) {
            return;
        }
        boolean p = aee.h(this.g2).p();
        ta3 ta3Var = this.f0;
        if (p) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, oo6.M0(2131744340, null), false, ta3Var).setOnClickListener(new mk8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(fr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        uk8 uk8Var = new uk8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, oo6.M0(2131744340, null), false, ta3Var);
        c.setOnClickListener(new mk8(this, (byte) 13));
        c.setIcon(uk8Var);
    }

    public final void n0() {
        if (this.E2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(an.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(oo6.M0(2131743903, null));
        int i = fqd.A6;
        ta3 ta3Var = this.f0;
        hrd.X(textView, i, ta3Var);
        TextView textView2 = new TextView(getContext());
        y4h.a(textView2);
        textView2.setText(oo6.M0(2131754183, null));
        int i2 = fqd.Bi;
        hrd.X(textView2, i2, ta3Var);
        textView2.setPadding(an.M(16.0f), an.M(12.0f), an.M(16.0f), an.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(an.o());
        textView2.setTextSize(1, 15.0f);
        int M = an.M(8.0f);
        int i3 = fqd.xi;
        int u0 = fqd.u0(i3, ta3Var);
        int p = fr2.p(fqd.u0(i2, ta3Var), 30);
        f3a h0 = fqd.h0(M, M, M, M, u0, p, p);
        drd M2 = hrd.M(i3);
        drd g = hrd.g(i2, 30);
        textView2.setBackground(h0);
        hrd.j(textView2, h0, M2, g, ta3Var);
        textView2.setOnClickListener(new mk8(this, (byte) 6));
        linearLayout.addView(textView, hyg.o(-1, -2));
        linearLayout.addView(textView2, hyg.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, hyg.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.G0.addView(frameLayout);
        this.E2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = oo6.M0(u0() ? 2131751487 : 2131751410, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(u0() ? 2131751488 : 2131751411, null);
        alertDialog$Builder.j(oo6.M0(2131751521, null), new jk8(this, b));
        alertDialog$Builder.g(oo6.M0(2131752532, null), new le8((byte) 7));
        ((xub) this.u1).h(dfVar);
        dfVar.i();
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0 = true;
        this.I0.H();
        this.K0.H();
        this.J0.H();
        this.P2.H();
        this.R2.H();
        yk8 yk8Var = this.F1;
        if (yk8Var != null) {
            yk8Var.p1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i >= arrayList.size()) {
                q28.f(this.g2).b(this, q28.V);
                q28.f(this.g2).b(this, q28.H2);
                q28.f(this.g2).b(this, q28.E5);
                q28.f(this.g2).b(this, q28.s3);
                q28.f(this.g2).b(this, q28.G5);
                q28.f(this.g2).b(this, q28.M5);
                q28.f(this.g2).b(this, q28.e3);
                q28.f(this.g2).b(this, q28.o3);
                q28.f(this.g2).b(this, q28.E);
                q28.e().b(this, q28.r4);
                return;
            }
            ((fk9) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0 = false;
        this.I0.J();
        this.K0.J();
        this.J0.J();
        this.P2.J();
        this.R2.J();
        yk8 yk8Var = this.F1;
        if (yk8Var != null) {
            yk8Var.o1();
        }
        pn pnVar = this.S2;
        if (pnVar != null) {
            pnVar.o(this);
            this.S2 = null;
        }
        rn rnVar = this.Q2;
        if (rnVar != null) {
            rnVar.d(this);
            this.Q2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i >= arrayList.size()) {
                q28.f(this.g2).n(this, q28.V);
                q28.f(this.g2).n(this, q28.H2);
                q28.f(this.g2).n(this, q28.E5);
                q28.f(this.g2).n(this, q28.s3);
                q28.f(this.g2).n(this, q28.G5);
                q28.f(this.g2).n(this, q28.M5);
                q28.f(this.g2).n(this, q28.e3);
                q28.f(this.g2).n(this, q28.o3);
                q28.f(this.g2).n(this, q28.E);
                q28.e().n(this, q28.r4);
                return;
            }
            ((fk9) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // c5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b1.d.setBounds(0, 0, getMeasuredWidth(), an.M(72.0f));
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
        wk9 wk9Var;
        bl8 bl8Var;
        gvb gvbVar = this.n0;
        if (gvbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = an.m;
        }
        byte b = 0;
        if (this.o1 && this.D2 == null) {
            this.c2 = ((xub) this.u1).d.t0;
        } else {
            this.c2 = 0;
        }
        int size = gvbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.c2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.c2 < an.M(20.0f)) {
            this.c2 = 0;
        }
        int i3 = this.c2;
        wk9 wk9Var2 = this.V2;
        if (wk9Var2 == null || wk9Var2.getReactionsWindow() == null || this.V2.getReactionsWindow().r) {
            yk8 yk8Var = this.F1;
            if (yk8Var != null && (yk8Var.Z0() || this.F1.c4)) {
                int measuredHeight = this.F1.getEmojiView().getMeasuredHeight();
                yk8 yk8Var2 = this.F1;
                if (measuredHeight == 0) {
                    i3 = yk8Var2.getEmojiPadding();
                } else if (yk8Var2.r4) {
                    yk8Var2.S();
                    i3 = this.F1.getStickersExpandedHeight();
                } else {
                    i3 = yk8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.V2.getReactionsWindow().c.animate().translationY(-this.c2).setDuration(250L).setInterpolator(kb.w).start();
            i3 = 0;
        }
        boolean z2 = this.Z1;
        int i4 = this.S1;
        cm8 cm8Var = this.S0;
        byte b2 = 1;
        if (i4 != i3) {
            this.Z1 = false;
            em8 em8Var = this.s1;
            if (i3 <= 0 || !this.o1) {
                f = 8.0f;
                yk8 yk8Var3 = this.F1;
                if (yk8Var3 != null) {
                    gvb.N(this.f1, em8Var.a, yk8Var3.getEditText());
                }
            } else {
                this.Z1 = true;
                this.M2 = false;
                this.X1 = i3;
                if (this.J1 == null) {
                    f = 8.0f;
                    wk9 wk9Var3 = new wk9(1, this.g2, new gx0(this.f0, (byte) 6), getContext(), LaunchActivity.R());
                    this.J1 = wk9Var3;
                    wk9Var3.setHint(oo6.M0(this.i1 ? 2131744116 : 2131743953, null));
                    wk9 wk9Var4 = this.J1;
                    wk9Var4.R0 = true;
                    addView(wk9Var4, this.m0, hyg.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.J1.setDelegate(new jl8(this));
                    this.J1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.J1.setFragment(LaunchActivity.R());
                this.J1.setHint(oo6.M0(this.i1 ? 2131744116 : 2131743953, null));
                gl9 gl9Var = gl9.B;
                if (gl9Var != null) {
                    gl9Var.l = true;
                }
                gl9 gl9Var2 = gl9.C;
                if (gl9Var2 != null) {
                    gl9Var2.l = true;
                }
            }
            yk8 yk8Var4 = this.F1;
            if (yk8Var4 != null) {
                yk8Var4.h2(em8Var.f && !p0(true) && this.Z1, true);
            }
            if (this.Z1 && (bl8Var = this.H2) != null) {
                bl8Var.setVisibility(0);
            }
            if (!this.Z1 && (wk9Var = this.J1) != null) {
                wk9Var.k();
            }
            cm8Var.setEnabled(!this.Z1);
            if (this.F1 != null) {
                an.Y3(null, !this.Z1, 0.1f, true, true);
            }
            if (this.o1 && this.Z1) {
                gvb gvbVar2 = ((xub) this.u1).d;
                if (!gvbVar2.y) {
                    gvbVar2.y = true;
                    gvbVar2.U();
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
            ofFloat.addUpdateListener(new pk8(this, b));
            this.T1.addListener(new wk8(this, b2));
            boolean z3 = this.Z1;
            ValueAnimator valueAnimator2 = this.T1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.T1.setInterpolator(kb.w);
                gvbVar.i();
            } else {
                valueAnimator2.setDuration(500L);
                this.T1.setInterpolator(c93.h);
            }
            this.T1.start();
            boolean z4 = this.Z1;
            if (z4 != z2) {
                if (z4) {
                    dr drVar = this.t1;
                    Canvas canvas = (Canvas) drVar.b;
                    Bitmap bitmap = (Bitmap) drVar.c;
                    q0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (an.B(an.K0(bitmap)) < 0.15f) {
                        canvas.drawColor(fr2.p(-1, q28.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (em8Var.f) {
                        ls5 ls5Var = this.H1;
                        if (ls5Var != null) {
                            if (!ls5Var.c0) {
                                removeView(ls5Var);
                            }
                        }
                        if (!p0(true) && wp7.g1().getInt("taptostoryhighlighthint", 0) < 3) {
                            wp7.g1().edit().putInt("taptostoryhighlighthint", wp7.g1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            ls5 ls5Var2 = new ls5(getContext(), 3);
                            this.H1 = ls5Var2;
                            ls5Var2.v(oo6.M0(2131748452, null));
                            this.H1.setPadding(an.M(f), 0, an.M(f), 0);
                            ls5 ls5Var3 = this.H1;
                            ls5Var3.O = Layout.Alignment.ALIGN_OPPOSITE;
                            ls5Var3.u0 = new qk8(this, ls5Var2, b);
                            addView(ls5Var3, hyg.e(-1, 100, 87));
                            this.H1.y();
                            d1();
                        }
                    }
                } else {
                    yk8 yk8Var5 = this.F1;
                    if (yk8Var5 != null) {
                        yk8Var5.getEditField().clearFocus();
                    }
                    ls5 ls5Var4 = this.H1;
                    if (ls5Var4 != null) {
                        ls5Var4.f(true);
                    }
                }
                this.Y1 = true;
            } else {
                this.Y1 = false;
            }
        } else {
            f = 8.0f;
        }
        yk8 yk8Var6 = this.F1;
        if (yk8Var6 != null && yk8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.F1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        ml8 ml8Var = this.G0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ml8Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > an.M(64.0f);
        this.b2 = z5;
        int M2 = (size - ((z5 ? an.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.b2) {
            this.o2 = (((-M2) + size) - size2) - an.M(64.0f);
        } else {
            this.o2 = ((-M2) + size) - size2;
        }
        if (this.b2 != this.a2) {
            ml8Var.setLayoutParams(layoutParams2);
        }
        hl8 hl8Var = this.A1;
        if (hl8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) hl8Var.getLayoutParams();
            if (this.b2) {
                layoutParams3.topMargin = an.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - an.M(48.0f);
            }
        }
        ac acVar = this.F2;
        if (acVar != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) acVar.getLayoutParams();
            boolean z6 = this.b2;
            ac acVar2 = this.F2;
            if (z6) {
                c = 0;
                acVar2.setTextColor(fr2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = an.M(12.0f) + M2 + size2;
                sVar = this.n2;
                if (sVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) sVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = dd9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = an.M(64.0f) + i3;
                    }
                }
                z = this.b2;
                ql8 ql8Var = this.o0;
                LinearLayout linearLayout = this.s0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - an.M(12.0f)) - an.M(40.0f);
                    int M3 = this.g1 ? an.M(40.0f) : an.M(56.0f);
                    ((FrameLayout.LayoutParams) ql8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.a2 != this.b2) {
                        ql8Var.setLayoutParams((FrameLayout.LayoutParams) ql8Var.getLayoutParams());
                    }
                    ql8Var.x0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = an.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) ql8Var.getLayoutParams()).bottomMargin = an.M(f);
                    if (this.a2 != this.b2) {
                        ql8Var.setLayoutParams((FrameLayout.LayoutParams) ql8Var.getLayoutParams());
                    }
                    ql8Var.x0 = an.M(f);
                }
                this.z2 = true;
                M = an.M(48.0f);
                if (this.g0.getVisibility() == 0) {
                    M += an.M(60.0f);
                }
                if (this.c0.getVisibility() == 0) {
                    M += an.M(40.0f);
                }
                xh0 xh0Var = cm8Var.b;
                TextView[] textViewArr = cm8Var.c;
                layoutParams = (FrameLayout.LayoutParams) xh0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    cm8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.a2 = this.b2;
            }
            acVar2.setTextColor(fr2.p(-1, q28.U2));
            layoutParams4.topMargin = ((M2 + size2) - an.M(12.0f)) - an.M(40.0f);
        }
        c = 0;
        sVar = this.n2;
        if (sVar != null) {
        }
        z = this.b2;
        ql8 ql8Var2 = this.o0;
        LinearLayout linearLayout2 = this.s0;
        if (z) {
        }
        this.z2 = true;
        M = an.M(48.0f);
        if (this.g0.getVisibility() == 0) {
        }
        if (this.c0.getVisibility() == 0) {
        }
        xh0 xh0Var2 = cm8Var.b;
        TextView[] textViewArr2 = cm8Var.c;
        layoutParams = (FrameLayout.LayoutParams) xh0Var2.getLayoutParams();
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
        wm6 wm6Var;
        TLRPC.Peer l;
        long e = aee.h(this.g2).e();
        long j = this.f1;
        gvb gvbVar = this.n0;
        if (j >= 0) {
            if (gvbVar == null || (wm6Var = gvbVar.E0) == null || !wm6Var.o()) {
                return false;
            }
            return !z || (l = gvbVar.E0.l()) == null || this.f1 == cm3.n(l) || cm3.n(l) == e || this.f1 == e;
        }
        wm6 wm6Var2 = gvbVar.E0;
        if (wm6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = wm6Var2.l();
        TLRPC.Chat O0 = wp7.w1(this.g2).O0(Long.valueOf(-this.f1));
        if (gvbVar.E0.o() || xg2.w(14, O0)) {
            return l2 == null || this.f1 == cm3.n(l2) || cm3.n(l2) == aee.h(this.g2).e();
        }
        return false;
    }

    public final void q0(Canvas canvas, int i, int i2) {
        s50 s50Var = this.q2;
        if (((gz) s50Var.e) != null) {
            if (((SurfaceView) s50Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    an.A0((SurfaceView) s50Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) s50Var.f;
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
        ml8 ml8Var = this.G0;
        canvas.scale(i / ml8Var.getMeasuredWidth(), i2 / ml8Var.getMeasuredHeight());
        this.I0.g(canvas);
        canvas.restore();
    }

    public final void r0(osb osbVar, TL_stories.StoryItem storyItem) {
        bm8 bm8Var = this.u1;
        qsb qsbVar = new qsb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.f0);
        qsbVar.N0(osbVar);
        yt1 yt1Var = qsbVar.k1;
        if (yt1Var != null) {
            for (View view : yt1Var.getViewPages()) {
                if (view instanceof lsb) {
                    ((lsb) view).f(false);
                }
            }
        }
        qsbVar.H0(true);
        qsbVar.M1 = new hk8((Object) this, (Object) storyItem, (byte) 2);
        ((xub) bm8Var).h(qsbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.J1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        ls5 ls5Var;
        s50 s50Var;
        gz gzVar;
        if (viewGroup != null) {
            ls5 ls5Var2 = this.j0;
            if ((ls5Var2 == null || !ls5Var2.c0) && ((ls5Var = this.k0) == null || !ls5Var.c0)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        ql8 ql8Var = this.o0;
                        if (childAt == ql8Var) {
                            Rect rect = an.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                qpb qpbVar = ql8Var.e0;
                                if (qpbVar.x == 1.0f && !ql8Var.v0) {
                                    if (top > qpbVar.getTranslationY() + (ql8Var.u0.getTop() - ql8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = an.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.G0 || (s50Var = this.q2) == null || (gzVar = (gz) s50Var.e) == null || !s0(gzVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            kl8 kl8Var = this.N0;
                            if (childAt == kl8Var && kl8Var.b == null && (f < an.M(60.0f) || f > viewGroup.getMeasuredWidth() - an.M(60.0f))) {
                                Matrix matrix = kl8Var.e;
                                float[] fArr = kl8Var.f;
                                for (int i2 = 0; i2 < kl8Var.getChildCount(); i2++) {
                                    View childAt2 = kl8Var.getChildAt(i2);
                                    if (childAt2 != kl8Var.d && (childAt2 instanceof usb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                tk8 tk8Var = this.p0;
                                if (childAt == tk8Var) {
                                    vqd vqdVar = tk8Var.f;
                                    cw cwVar = tk8Var.c;
                                    vqd vqdVar2 = tk8Var.f;
                                    vqdVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - tk8Var.getX()) - vqdVar2.getX()), (int) ((f2 - tk8Var.getY()) - vqdVar2.getY()))) {
                                        if (tk8Var.j0) {
                                            continue;
                                        } else if (!this.Z1) {
                                            if (f2 <= tk8Var.r() + tk8Var.getY() && cwVar.H(f, (f2 - tk8Var.getY()) - cwVar.getY()) == null) {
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
                                            yk8 yk8Var = this.F1;
                                            if (yk8Var != null && childAt == yk8Var.getRecordCircle()) {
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
        this.w1 = wp7.w1(i).j0;
        this.O0.b = i;
        wk9 wk9Var = this.J1;
        if (wk9Var != null) {
            wk9Var.setCurrentAccount(i);
            this.J1.m(null, null, true);
        }
        wk9 wk9Var2 = this.V2;
        if (wk9Var2 != null) {
            wk9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(bm8 bm8Var) {
        this.u1 = bm8Var;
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
                mj7 mj7Var = this.z3;
                if (z) {
                    an.r(mj7Var);
                    an.i3(mj7Var, 250L);
                } else {
                    an.r(mj7Var);
                    gvb gvbVar = ((xub) this.u1).d;
                    gvbVar.o1 = true;
                    gvbVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.v1 != z) {
            this.v1 = z;
            gn gnVar = this.I0;
            if (z) {
                gnVar.w0();
                gnVar.x0 = false;
            } else {
                gnVar.v0(false);
                gnVar.x0 = true;
            }
            this.B0 = 0L;
            this.G0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        ml8 ml8Var = this.G0;
        float x2 = view.getX() + ml8Var.getX() + x;
        float y = view.getY() + ml8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        gob gobVar;
        gvb gvbVar = this.n0;
        return (gvbVar == null || (gobVar = gvbVar.R0) == null || gobVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        TLRPC.User b2;
        return u0() && (b2 = wp7.w1(this.g2).b2(Long.valueOf(this.n0.R0.d))) != null && b2.bot && b2.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.H3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-an.M(8.0f)) * this.H3;
        cm8 cm8Var = this.S0;
        cm8Var.setTranslationY(f);
        cm8Var.setAlpha(1.0f - this.H3);
        float f2 = (-an.M(8.0f)) * this.H3;
        ImageView imageView = this.a0;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.H3);
        float f3 = (-an.M(8.0f)) * this.H3;
        ImageView imageView2 = this.b0;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.H3);
        float f4 = (-an.M(8.0f)) * this.H3;
        b6 b6Var = this.c0;
        b6Var.setTranslationY(f4);
        b6Var.setAlpha((1.0f - this.H3) * this.I2);
        hl8 hl8Var = this.A1;
        if (hl8Var != null) {
            hl8Var.setTranslationY(an.M(8.0f) * this.H3);
            this.A1.setAlpha(1.0f - this.H3);
        }
        rsb rsbVar = this.g0;
        if (rsbVar != null) {
            rsbVar.setTranslationY((-an.M(8.0f)) * this.H3);
            rsbVar.setAlpha(1.0f - this.H3);
        }
        this.o0.setAlpha(1.0f - this.H3);
        bm8 bm8Var = this.u1;
        float f5 = bm8Var == null ? 0.0f : ((xub) bm8Var).d.Z;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        hl8 hl8Var2 = this.h0;
        if (hl8Var2 != null) {
            hl8Var2.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.r0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        hl8 hl8Var3 = this.t0;
        if (hl8Var3 != null) {
            hl8Var3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        yk8 yk8Var = this.F1;
        if (yk8Var != null) {
            yk8Var.setAlpha(1.0f - this.H3);
            invalidate();
        }
        this.G0.invalidate();
    }

    public final void y0(kl9 kl9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        em8 em8Var = this.s1;
        TL_stories.StoryItem storyItem = em8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && kl9Var == null) {
            V();
            this.w1.i0(this.f1, em8Var.a, null);
        } else if (kl9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(this.g2).r.get("❤");
            if (tL_availableReaction != null) {
                this.T2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = gl9.a();
                mz5 b = mz5.b(document);
                ImageReceiver imageReceiver = this.P2;
                imageReceiver.c0(b, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.U2 = true;
                this.w1.i0(this.f1, em8Var.a, kl9.c(tL_availableReaction));
            }
        } else {
            V();
            this.w1.i0(this.f1, em8Var.a, kl9Var);
        }
        TL_stories.StoryItem storyItem2 = em8Var.a;
        hl8 hl8Var = this.h0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.i0.setReaction(null);
            hl8Var.setContentDescription(oo6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.i0.setReaction(kl9.d(reaction));
            hl8Var.setContentDescription(oo6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.h1 && z2) {
            TL_stories.StoryItem storyItem3 = em8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = em8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = em8Var.a;
        nl9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        wm6 wm6Var;
        if (this.r3 == null) {
            gvb gvbVar = this.n0;
            if (gvbVar != null && (wm6Var = gvbVar.E0) != null) {
                if (wm6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers P1 = wp7.w1(this.g2).P1(this.f1, true);
            this.r3 = P1;
            yk8 yk8Var = this.F1;
            if (yk8Var == null || P1 == null) {
                return;
            }
            yk8Var.O2(true);
        }
    }
}
