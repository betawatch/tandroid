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
import org.telegram.tlgen.TLMethod_stories_exportStoryLink;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class jm8 extends j5b implements r28 {
    public static final /* synthetic */ int I3 = 0;
    public long A0;
    public ll8 A1;
    public ts5 A2;
    public final io A3;
    public long B0;
    public tr2 B1;
    public final cu8 B2;
    public final io B3;
    public boolean C0;
    public ta8 C1;
    public boolean C2;
    public final io C3;
    public boolean D0;
    public ua8 D1;
    public jl8 D2;
    public float D3;
    public boolean E0;
    public ex7 E1;
    public FrameLayout E2;
    private final Path E3;
    public boolean F0;
    public dl8 F1;
    public ac F2;
    public boolean F3;
    public final ql8 G0;
    public z22 G1;
    public boolean G2;
    public ValueAnimator G3;
    public final FrameLayout H0;
    public ss5 H1;
    public fl8 H2;
    public float H3;
    public final in I0;
    public ValueAnimator I1;
    public float I2;
    public final ImageReceiver J0;
    public bl9 J1;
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
    public final ol8 N0;
    public drb N1;
    public boolean N2;
    public final w24 O0;
    public ViewPropertyAnimator O1;
    public boolean O2;
    public ska P0;
    public final ho0 P1;
    public final ImageReceiver P2;
    public float Q0;
    public final ho0 Q1;
    public tn Q2;
    public final le0 R0;
    public final Paint R1;
    public final ImageReceiver R2;
    public final gm8 S0;
    public int S1;
    public rn S2;
    public final erb T0;
    public ValueAnimator T1;
    public boolean T2;
    public l7g U0;
    public float U1;
    public boolean U2;
    public int V0;
    public float V1;
    public bl9 V2;
    public c8 W0;
    public float W1;
    public boolean W2;
    public em8 X0;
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
    public final hm8 b1;
    public boolean b2;
    public int b3;
    public final b6 c0;
    public final o3a c1;
    public int c2;
    public int c3;
    public final yi9 d0;
    public ArrayList d1;
    public final int d2;
    public qk8 d3;
    public final ImageView e0;
    public int e1;
    public TextView e2;
    public float e3;
    public final ab3 f0;
    public long f1;
    public q22 f2;
    public boolean f3;
    public final zsb g0;
    public boolean g1;
    public int g2;
    public ma7 g3;
    public final ll8 h0;
    public boolean h1;
    public int h2;
    public c8 h3;
    public yob i0;
    public boolean i1;
    public boolean i2;
    public c8 i3;
    public ss5 j0;
    public boolean j1;
    public cb1 j2;
    public final jo0 j3;
    public ss5 k0;
    public boolean k1;
    public boolean k2;
    public final jb5 k3;
    public ss5 l0;
    public long l1;
    public float l2;
    public final ao0 l3;
    public int m0;
    public final float m1;
    public d71 m2;
    public TL_stories.TL_premium_boostsStatus m3;
    public final nvb n0;
    public int n1;
    public s n2;
    public yj1 n3;
    public final ul8 o0;
    public boolean o1;
    public int o2;
    public long o3;
    public final yk8 p0;
    public int p1;
    public boolean p2;
    public long p3;
    public final View q0;
    public int q1;
    public final u50 q2;
    public boolean q3;
    public final ImageView r0;
    public int r1;
    public final rp r2;
    public TLRPC.TL_channels_sendAsPeers r3;
    public final LinearLayout s0;
    public final im8 s1;
    public final io s2;
    public final qk8 s3;
    public final ll8 t0;
    public final fr t1;
    public final io t2;
    public int t3;
    public jp u0;
    public fm8 u1;
    public float u2;
    public final qk8 u3;
    public jp v0;
    public boolean v1;
    public long v2;
    public final ArrayList v3;
    public io w0;
    public uob w1;
    public boolean w2;
    public final ArrayList w3;
    public io x0;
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
    public final vj7 z3;

    /* JADX WARN: Multi-variable type inference failed */
    public jm8(Context context, final nvb nvbVar, hm8 hm8Var, ab3 ab3Var) {
        super(context, null);
        this.F0 = true;
        this.L0 = new ArrayList();
        this.V0 = -5;
        this.m1 = 1.0f;
        im8 im8Var = new im8(this);
        this.s1 = im8Var;
        this.U1 = -1.0f;
        this.V1 = -1.0f;
        this.W1 = -1.0f;
        this.d2 = ConnectionsManager.generateClassGuid();
        this.s2 = new io(this);
        this.t2 = new io(this);
        cu8 cu8Var = new cu8();
        this.B2 = cu8Var;
        this.I2 = 1.0f;
        this.s3 = new qk8(this, (byte) 0);
        this.u3 = new qk8(this, (byte) 1);
        this.v3 = new ArrayList();
        this.w3 = new ArrayList();
        this.z3 = new vj7(this, (byte) 7);
        this.A3 = new io(this);
        this.B3 = new io(this);
        this.C3 = new io(this);
        this.E3 = new Path();
        cu8Var.E = new mo4((Object) this, (byte) 24);
        u50 u50Var = new u50();
        u50Var.g = new ArrayList();
        this.q2 = u50Var;
        this.r2 = new rp((int[]) null);
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        in inVar = new in(this, (byte) 4);
        this.I0 = inVar;
        inVar.E0 = false;
        inVar.C1 = true;
        inVar.y = true;
        inVar.R(0);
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
        inVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.R0 = new le0((z6c) null);
        this.n0 = nvbVar;
        this.b1 = hm8Var;
        this.t1 = hm8Var.g;
        this.w1 = cq7.w1(yuc.w0).S1();
        hm8Var.l.setColor(-16777216);
        this.R1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.f0 = ab3Var;
        setClipChildren(false);
        ol8 ol8Var = new ol8(this, context, this.G0, ab3Var, nvbVar);
        this.N0 = ol8Var;
        ao0 ao0Var = new ao0(0.8f, d7c.De, ab3Var);
        this.l3 = ao0Var;
        fb5 fb5Var = new fb5();
        fb5Var.a(mr2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !xwa.e()) {
            this.k3 = null;
        } else {
            jb5 jb5Var = new jb5(fb5Var);
            this.k3 = jb5Var;
            jb5Var.m(cn.M(8.0f));
            fb5Var = jb5Var;
        }
        r4d r4dVar = new r4d(this);
        jo0 jo0Var = new jo0(fb5Var, fb5Var, fb5Var);
        jo0Var.h = r4dVar;
        jo0Var.i = this;
        this.j3 = jo0Var;
        this.P1 = jo0Var.c(this, ao0Var, false);
        ho0 c = jo0Var.c(this, ao0Var, false);
        this.Q1 = c;
        c.v(cn.M(32.0f));
        ql8 ql8Var = new ql8(this, context, hm8Var, nvbVar);
        this.G0 = ql8Var;
        ql8Var.setClipChildren(false);
        this.O0 = new w24(this.g2, ql8Var);
        ql8Var.addView(ol8Var, eff.c(-1.0f, -1));
        ul8 ul8Var = new ul8(this, getContext(), nvbVar.H, nvbVar, ab3Var);
        this.o0 = ul8Var;
        ul8Var.e0.setOnClickListener(new rk8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.r0 = imageView;
        imageView.setImageDrawable(hm8Var.m);
        int M = cn.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new rk8(this, (byte) 2));
        imageView.setContentDescription(uo6.M0(2131745015, null));
        slf.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(hm8Var.n);
        imageView2.setPadding(M, M, M, M);
        ll8 ll8Var = new ll8(this, getContext(), (byte) 1);
        this.t0 = ll8Var;
        jp jpVar = this.v0;
        if (jpVar != null) {
            jpVar.setCallback(ll8Var);
        }
        ll8Var.setWillNotDraw(false);
        ll8Var.setOnClickListener(new rk8(this, (byte) 3));
        ll8 ll8Var2 = new ll8(this, getContext(), (byte) 2);
        this.h0 = ll8Var2;
        jp jpVar2 = this.u0;
        if (jpVar2 != null) {
            jpVar2.setCallback(ll8Var2);
        }
        ll8Var2.setWillNotDraw(false);
        ll8Var2.setOnClickListener(new rk8(this, (byte) 4));
        ll8Var2.setOnLongClickListener(new u0(this, nvbVar, (byte) 6));
        yob yobVar = new yob(context, hm8Var);
        this.i0 = yobVar;
        yobVar.setPadding(M, M, M, M);
        ll8Var2.addView(this.i0, eff.e(40, 40, 3));
        ll8Var.addView(imageView2, eff.e(40, 40, 3));
        slf.b(ll8Var2, 0.3f, 5.0f);
        slf.b(ll8Var, 0.3f, 5.0f);
        final byte b = 1;
        inVar.C1 = true;
        inVar.o0(ql8Var);
        o3a o3aVar = new o3a(10);
        this.c1 = o3aVar;
        ql8Var.setOutlineProvider(o3aVar);
        ql8Var.setClipToOutline(true);
        addView(ql8Var);
        gm8 gm8Var = new gm8(context, im8Var);
        this.S0 = gm8Var;
        gm8Var.setOnClickListener(new View.OnClickListener(this) { // from class: sk8
            public final /* synthetic */ jm8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                nvb nvbVar2 = nvbVar;
                jm8 jm8Var = this.b;
                switch (b2) {
                    case 0:
                        if (!jm8Var.s1.h()) {
                            jm8Var.R0(true);
                            break;
                        } else {
                            nvbVar2.T();
                            if (!nvb.G1) {
                                cq7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            jm8Var.c0.setContentDescription(uo6.M0(!nvb.G1 ? 2131747948 : 2131743298, null));
                            break;
                        }
                    default:
                        long j = yuc.h(jm8Var.g2).n;
                        long j2 = jm8Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                nvbVar2.L(wx1.oa(j2));
                                break;
                            } else {
                                nvbVar2.L(ProfileActivity.m3(j2));
                                break;
                            }
                        } else {
                            Bundle i = hd9.i(1, TeXSymbolParser.TYPE_ATTR);
                            i.putLong("dialog_id", jm8Var.f1);
                            nvbVar2.L(new qz6(i, null));
                            break;
                        }
                }
            }
        });
        ql8Var.addView(gm8Var, eff.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, eff.r(40, 40, 5));
        linearLayout.addView(ll8Var, eff.r(40, 40, 5));
        linearLayout.addView(ll8Var2, eff.r(40, 40, 5));
        addView(linearLayout, eff.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.a0 = imageView3;
        imageView3.setImageDrawable(hm8Var.q);
        imageView3.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        imageView3.setBackground(d7c.d0(-1, 1, -1));
        imageView3.setContentDescription(uo6.M0(2131754834, null));
        ql8Var.addView(imageView3, eff.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.b0 = imageView4;
        imageView4.setImageDrawable(hm8Var.r);
        imageView4.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        imageView4.setBackground(d7c.d0(-1, 1, -1));
        imageView4.setContentDescription(uo6.M0(2131754803, null));
        ql8Var.addView(imageView4, eff.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new tw6(nvbVar, (byte) 15));
        imageView3.setOnClickListener(new ij(this, ab3Var, nvbVar, context, hm8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.c0 = b6Var;
        ql8Var.addView(b6Var, eff.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        yi9 yi9Var = new yi9(context);
        this.d0 = yi9Var;
        yi9Var.setPadding(cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f));
        b6Var.addView(yi9Var);
        ImageView imageView5 = new ImageView(context);
        this.e0 = imageView5;
        imageView5.setPadding(cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f));
        imageView5.setImageDrawable(hm8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        zsb zsbVar = new zsb(context);
        this.g0 = zsbVar;
        zsbVar.setOnClickListener(new rk8(this, (byte) 0));
        ql8Var.addView(zsbVar, eff.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b2 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: sk8
            public final /* synthetic */ jm8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                nvb nvbVar2 = nvbVar;
                jm8 jm8Var = this.b;
                switch (b22) {
                    case 0:
                        if (!jm8Var.s1.h()) {
                            jm8Var.R0(true);
                            break;
                        } else {
                            nvbVar2.T();
                            if (!nvb.G1) {
                                cq7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            jm8Var.c0.setContentDescription(uo6.M0(!nvb.G1 ? 2131747948 : 2131743298, null));
                            break;
                        }
                    default:
                        long j = yuc.h(jm8Var.g2).n;
                        long j2 = jm8Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                nvbVar2.L(wx1.oa(j2));
                                break;
                            } else {
                                nvbVar2.L(ProfileActivity.m3(j2));
                                break;
                            }
                        } else {
                            Bundle i = hd9.i(1, TeXSymbolParser.TYPE_ATTR);
                            i.putLong("dialog_id", jm8Var.f1);
                            nvbVar2.L(new qz6(i, null));
                            break;
                        }
                }
            }
        });
        this.T0 = new erb(this, hm8Var);
        ql8Var.addView(ul8Var, eff.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.q0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        yk8 yk8Var = new yk8(this, context, nvbVar, nvbVar.w, view, frameLayout, nvbVar);
        this.p0 = yk8Var;
        ql8Var.addView(view, eff.e(-1, v28.d3, 87));
        ql8Var.addView(yk8Var, eff.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        ql8Var.addView(frameLayout, eff.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = cn.M(20.0f);
        int p = mr2.p(-1, 100);
        b6Var.setBackground(d7c.h0(M2, M2, M2, M2, 0, p, p));
        int M3 = cn.M(20.0f);
        int p2 = mr2.p(-1, 100);
        imageView3.setBackground(d7c.h0(M3, M3, M3, M3, 0, p2, p2));
        int M4 = cn.M(20.0f);
        int p3 = mr2.p(-1, 100);
        imageView4.setBackground(d7c.h0(M4, M4, M4, M4, 0, p3, p3));
        int M5 = cn.M(20.0f);
        int p4 = mr2.p(-1, 100);
        imageView.setBackground(d7c.h0(M5, M5, M5, M5, 0, p4, p4));
        int M6 = cn.M(20.0f);
        int p5 = mr2.p(-1, 100);
        ll8Var2.setBackground(d7c.h0(M6, M6, M6, M6, 0, p5, p5));
        int M7 = cn.M(20.0f);
        int p6 = mr2.p(-1, 100);
        ll8Var.setBackground(d7c.h0(M7, M7, M7, M7, 0, p6, p6));
        o5c o5cVar = ul8Var.c0;
        View m = o5cVar.m(context);
        cn.F2(m);
        addView(m);
        o5cVar.D = new qu1(this, (byte) 2);
        o5cVar.Q(this);
    }

    public static void K0(tob tobVar, ImageReceiver imageReceiver, String str) {
        if (tobVar.s) {
            imageReceiver.X(null, null, tz5.g(tobVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Y(tz5.g(tobVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.g2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.s2.c;
        tla tlaVar = this.n0.x;
        return (1.0f - (tlaVar == null ? 0.0f : tlaVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        nvb nvbVar;
        if (!this.s1.f || (nvbVar = this.n0) == null || nvbVar.E0 == null || p0(true)) {
            return 0L;
        }
        return nvbVar.E0.m();
    }

    public final boolean A0() {
        dl8 dl8Var = this.F1;
        if (dl8Var == null) {
            return false;
        }
        boolean z = dl8Var.r3;
        if (z) {
            dl8Var.n2();
        }
        cn.h3(new qk8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        xk8 xk8Var;
        h01 h01Var;
        int i;
        cq7.g1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.F1.getTextWithEntities();
        long e = yuc.h(this.g2).e();
        TLRPC.Peer l = this.n0.E0.l();
        if (l != null) {
            e = im3.n(l);
        }
        Context context = getContext();
        int i2 = this.g2;
        String r = im3.r(i2, this.f1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.o3;
        xk8 xk8Var2 = new xk8(this, (byte) 0);
        ab3 ab3Var = new ab3();
        h01 h01Var2 = new h01(1, (z6c) ab3Var, context, false);
        h01Var2.E();
        h01Var2.x0 = false;
        LinearLayout j3 = hd9.j(context, 1);
        h01Var2.Q = j3;
        int[] iArr = cq7.w1(i2).Z3;
        CharSequence k0 = qh7.k0(textWithEntities, false, false, new TextPaint());
        if (k0 instanceof Spannable) {
            Spannable spannable = (Spannable) k0;
            j = j2;
            xk8Var = xk8Var2;
            h01Var = h01Var2;
            i = ((co[]) spannable.getSpans(0, k0.length(), co.class)).length + ((p24[]) spannable.getSpans(0, k0.length(), p24.class)).length;
        } else {
            j = j2;
            xk8Var = xk8Var2;
            h01Var = h01Var2;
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
        View d81Var = new d81(null, context, true);
        sm6 sm6Var = new sm6();
        sm6Var.c = e;
        sm6Var.f = textWithEntities;
        sm6Var.g = jArr[0];
        nm6 nm6Var = new nm6(i2, context, true);
        LinearLayout j4 = hd9.j(context, 0);
        me meVar = new me(context, uo6.M0(2131748453, null), ab3Var);
        j4.addView(meVar, eff.q(-1, -1, 1.0f, v28.w1, 0, 0, 5, 0));
        me meVar2 = new me(context, uo6.M0(2131748454, null), ab3Var);
        j4.addView(meVar2, eff.q(-1, -1, 1.0f, v28.w1, 5, 0, 5, 0));
        me meVar3 = new me(context, uo6.M0(2131748455, null), ab3Var);
        j4.addView(meVar3, eff.q(-1, -1, 1.0f, v28.w1, 5, 0, 0, 0));
        ks5 ks5Var = new ks5(context, ab3Var, r6);
        xk8 xk8Var3 = xk8Var;
        cxc[] cxcVarArr = {new js5(jArr, d81Var, new nr2[1], sm6Var, nm6Var, i2, meVar, meVar2, meVar3, ks5Var, new boolean[]{true}, (byte) 0)};
        nm6Var.set(sm6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = cq7.w1(i2).r4.a3.f();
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
        if (arrayList.isEmpty() || ((Integer) y50.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        ks5Var.i0 = iArr5;
        ks5Var.setValue((int) jArr[0]);
        j3.addView(ks5Var, eff.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        cxcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j3.addView(j4, eff.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = d7c.d5;
        TextView b = eof.b(context, 20.0f, i10, true, ab3Var);
        hd9.p(b, 17, null, 2131748450);
        j3.addView(b, eff.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = eof.b(context, 14.0f, i10, false, ab3Var);
        b2.setGravity(17);
        hd9.q(null, null, 2131748451, new Object[]{r}, b2);
        j3.addView(b2, eff.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j3.addView(nm6Var, eff.t(-2, -2, 17, 42, 22, 42, 20));
        j3.addView(d81Var, eff.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        h01Var.show();
        d81Var.setOnClickListener(new o75(xk8Var3, jArr, h01Var, (byte) 4));
    }

    public final void C0() {
        im8 im8Var = this.s1;
        if (im8Var.a == null) {
            return;
        }
        TLMethod_stories_exportStoryLink tLMethod_stories_exportStoryLink = new TLMethod_stories_exportStoryLink();
        tLMethod_stories_exportStoryLink.id = im8Var.a.id;
        tLMethod_stories_exportStoryLink.peer = cq7.w1(this.g2).n1(this.f1);
        ConnectionsManager.getInstance(this.g2).sendRequest(tLMethod_stories_exportStoryLink, new kl8());
    }

    public final void D0() {
        if (this.F1 == null) {
            return;
        }
        d0();
        this.m2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.m2.X0(-1, true);
        d71 d71Var = this.m2;
        d71Var.d1 = this.f1;
        d71Var.v0();
        this.m2.i0().setText(this.F1.getFieldText());
        ((evb) this.u1).h(this.m2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.f1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog U0 = cq7.w1(this.g2).U0(this.f1);
        if (U0 != null) {
            bundle.putInt("message_id", U0.top_message);
        }
        this.n0.L(new wx1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((l7a) r5).X == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((e7a) r5).e0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        cn6 cn6Var;
        lu8 lu8Var;
        lu8 lu8Var2;
        if (!this.o1) {
            this.q2.e = null;
            return;
        }
        im8 im8Var = this.s1;
        if (!im8Var.f) {
            if (!im8Var.e) {
                rk4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((evb) this.u1).c(null, null, 0L, this.q2);
                u50 u50Var = this.q2;
                u50Var.e = null;
                u50Var.a = false;
                return;
            }
            if (im8Var.c() == null || !new File(this.s1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.s1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.f1;
                    try {
                        document2 = uob.B(this.g2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.s1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = mk4.I(this.g2).H(this.s1.a);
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
                            sb.append(URLEncoder.encode(mk4.D(document2), "UTF-8"));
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
                            Uri parse = Uri.parse("tg://" + mk4.t(null, document2) + sb.toString());
                            rk4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.v2 = (long) (qh7.K0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((evb) this.u1).c(document, uri, j, this.q2);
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
                rk4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.v2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                rk4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((evb) this.u1).c(document, uri, j, this.q2);
            this.G0.invalidate();
            return;
        }
        fm8 fm8Var = this.u1;
        TL_stories.StoryItem storyItem3 = im8Var.a;
        long j2 = this.f1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        u50 u50Var2 = this.q2;
        evb evbVar = (evb) fm8Var;
        evbVar.i(true, true);
        cn6 cn6Var2 = evbVar.d.E0;
        if (cn6Var2 == null || cn6Var2.b != j2 || !cn6Var2.i(inputGroupCall)) {
            dn6 dn6Var = evbVar.d.H0;
            if (dn6Var != null) {
                dn6Var.e(j2, null);
                dn6 dn6Var2 = evbVar.d.H0;
                dn6Var2.getClass();
                g6c g6cVar = dn6Var2.c;
                if (g6cVar != null) {
                    g6cVar.a();
                }
                jn6 jn6Var = dn6Var2.e;
                if (jn6Var != null) {
                    if (jn6Var.d != 0 || jn6Var.e != 0) {
                        jn6Var.e = 0;
                        jn6Var.d = 0;
                        jn6Var.requestLayout();
                    }
                    cb1 cb1Var = dn6Var2.f;
                    cb1Var.c = null;
                    cb1Var.invalidate();
                }
                dn6Var2.y = false;
                dn6Var2.f(false, false);
            }
            gn6 gn6Var = gn6.H;
            if (gn6Var == null || gn6Var.b == null || (lu8Var2 = gn6Var.a) == null || !lu8Var2.g() || !gn6Var.b.i(inputGroupCall)) {
                cn6Var = null;
            } else {
                cn6Var = gn6Var.b;
                if (gn6Var.a != null) {
                    ju8 ju8Var = gn6Var.e;
                    gn6Var.e = null;
                    fn6 fn6Var = gn6Var.d;
                    if (fn6Var != null) {
                        fn6Var.a = null;
                    }
                    in6 in6Var = gn6Var.f;
                    gn6Var.f = null;
                    gn6Var.a.a(new fe5((Object) ju8Var, (Object) in6Var, (byte) 11));
                }
            }
            nvb nvbVar = evbVar.d;
            cn6 cn6Var3 = nvbVar.E0;
            if (cn6Var3 != null && cn6Var3 != cn6Var) {
                if (cn6Var3.n || gn6.b(cn6Var3)) {
                    if (cn6Var == null) {
                        nvb nvbVar2 = evbVar.d;
                        dn6 dn6Var3 = nvbVar2.H0;
                        cn6 cn6Var4 = nvbVar2.E0;
                        if (cn6Var4 instanceof l7a) {
                            jn6 jn6Var2 = dn6Var3.e;
                            if (jn6Var2 != null) {
                            }
                        } else if (cn6Var4 instanceof e7a) {
                            g6c g6cVar2 = dn6Var3.c;
                            if (g6cVar2 == null) {
                                g6cVar2 = null;
                            }
                            if (g6cVar2 != null) {
                            }
                        } else {
                            dn6Var3.getClass();
                        }
                    }
                    evbVar.d.E0.d();
                } else {
                    evbVar.d.E0.h();
                }
                nvbVar = evbVar.d;
                nvbVar.E0 = null;
            }
            if (cn6Var != null) {
                nvbVar.E0 = cn6Var;
            }
            gn6 gn6Var2 = gn6.H;
            if (gn6Var2 != null && (lu8Var = gn6Var2.a) != null && lu8Var.g()) {
                gn6Var2.a.b();
            }
            nvb nvbVar3 = evbVar.d;
            mvb mvbVar = nvbVar3.D0;
            if (mvbVar != null) {
                mvbVar.release(null);
                nvbVar3 = evbVar.d;
                nvbVar3.D0 = null;
            }
            u50 u50Var3 = nvbVar3.J0;
            if (u50Var3 != null) {
                u50Var3.c = null;
                u50Var3.b = null;
                u50Var3.a = false;
                u50Var3.e = null;
                u50Var3.f = null;
                u50Var3.d = null;
                u50Var3.m();
                nvbVar3 = evbVar.d;
                nvbVar3.J0 = null;
            }
            if (nvbVar3.E0 == null) {
                cn6 cn6Var5 = cn6.Q;
                if (cn6Var5 == null || !cn6Var5.i(inputGroupCall)) {
                    nvb nvbVar4 = evbVar.d;
                    nvbVar4.E0 = cn6.g(evbVar.c, nvbVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    evbVar.d.E0 = cn6.Q;
                }
            }
            nvb nvbVar5 = evbVar.d;
            nvbVar5.H0.a(nvbVar5.E0);
            nvb nvbVar6 = evbVar.d;
            cn6 cn6Var6 = nvbVar6.E0;
            gn6 gn6Var3 = gn6.H;
            if (gn6Var3 == null) {
                gn6Var3 = new gn6();
                gn6.H = gn6Var3;
            }
            lu8 lu8Var3 = gn6Var3.a;
            if (lu8Var3 != null && lu8Var3.f()) {
                lu8 lu8Var4 = gn6Var3.a;
                if (lu8Var4.c != 0) {
                    if (gn6Var3.b != cn6Var6) {
                        lu8Var4.b();
                    }
                    nvb nvbVar7 = evbVar.d;
                    nvbVar7.J0 = u50Var2;
                    u50Var2.a = false;
                    u50Var2.e = nvbVar7.C0;
                    u50Var2.f = nvbVar7.H0.getVideoTextureView();
                    nvb nvbVar8 = evbVar.d;
                    u50 u50Var4 = nvbVar8.J0;
                    dn6 dn6Var4 = nvbVar8.H0;
                    dn6Var4.getClass();
                    u50Var4.d = null;
                    u50Var4.b = nvbVar8.E0;
                    dn6Var4.e(j2, u50Var4);
                    evbVar.d.J0.m();
                }
            }
            gn6Var3.c = nvbVar6;
            gn6Var3.d(cn6Var6);
            lu8 lu8Var5 = gn6Var3.a;
            if (lu8Var5 == null || !lu8Var5.f()) {
                gn6Var3.a = xh3.c().h(gn6Var3);
            }
            en6 en6Var = gn6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.N1;
            LaunchActivity launchActivity2 = gn6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.d1.remove(en6Var);
                }
                gn6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.d1.add(en6Var);
                }
            }
            gn6Var3.a.e();
            nvb nvbVar72 = evbVar.d;
            nvbVar72.J0 = u50Var2;
            u50Var2.a = false;
            u50Var2.e = nvbVar72.C0;
            u50Var2.f = nvbVar72.H0.getVideoTextureView();
            nvb nvbVar82 = evbVar.d;
            u50 u50Var42 = nvbVar82.J0;
            dn6 dn6Var42 = nvbVar82.H0;
            dn6Var42.getClass();
            u50Var42.d = null;
            u50Var42.b = nvbVar82.E0;
            dn6Var42.e(j2, u50Var42);
            evbVar.d.J0.m();
        }
        this.G0.invalidate();
    }

    public final void G0() {
        im8 im8Var = this.s1;
        TL_stories.StoryItem storyItem = im8Var.a;
        if ((storyItem == null && im8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = im8Var.f();
        boolean z = im8Var.e;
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
                rk4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String V0 = cn.V0(parse);
                if (e41.b) {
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
                            epa.S(getAccountInstance(), null, null, parse, null, null, this.f1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            epa.S(getAccountInstance(), V0, str2, null, null, null, this.f1, null, null, storyItem, null, true, null, null);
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
        String V02 = cn.V0(parse);
        if (e41.b) {
        }
        str2 = V02;
        if (z) {
        }
    }

    public final void I0(long j, boolean z) {
        if (this.o1 != z) {
            this.o1 = z;
            yi9 yi9Var = this.d0;
            if (z) {
                if (this.n0.a && Build.VERSION.SDK_INT < 33) {
                    nvb nvbVar = ((evb) this.u1).d;
                    nvbVar.o1 = true;
                    nvbVar.U();
                    vj7 vj7Var = this.z3;
                    cn.r(vj7Var);
                    cn.h3(vj7Var, 100L);
                }
                F0(j);
                X0();
                yi9Var.setAnimation(this.b1.u);
                this.o1 = true;
                this.S0.a.getImageReceiver().u0(true, true);
                im8 im8Var = this.s1;
                if (im8Var.a != null) {
                    rk4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + im8Var.a.id + " " + im8Var.d());
                }
            } else {
                Z();
                yi9Var.a();
                this.P0 = null;
                this.p2 = false;
                this.s2.f(true, 0.0f);
                this.G0.invalidate();
                invalidate();
                a0();
                nvb nvbVar2 = ((evb) this.u1).d;
                nvbVar2.L0 = false;
                nvbVar2.U();
            }
            this.I0.R(this.o1 ? 3 : 2);
            this.J0.R(this.o1 ? 2 : 0);
            this.K0.R(this.o1 ? 2 : 0);
            if (this.g1 || this.h1) {
                uob uobVar = this.w1;
                long j2 = this.f1;
                boolean z2 = this.o1;
                jv6 jv6Var = uobVar.m;
                a5d a5dVar = (a5d) jv6Var.f(j2);
                if (a5dVar == null) {
                    a5dVar = new a5d(uobVar.a, j2, uobVar);
                    jv6Var.k(j2, a5dVar);
                }
                a5dVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.f1 != j) {
            im8 im8Var = this.s1;
            im8Var.b = null;
            im8Var.a = null;
        }
        this.f1 = j;
        this.d1 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.n0.T0;
        uob uobVar = this.w1;
        boolean z = true;
        if (peerStories != null) {
            uobVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = uobVar.x(j);
        if (x == null) {
            x = uobVar.y(j);
        } else {
            z = false;
        }
        uobVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.p3 && this.q3 == z2) {
            return;
        }
        this.p3 = j;
        this.q3 = z2;
        gm8 gm8Var = this.S0;
        if (j < 0) {
            TLRPC.Chat O0 = cq7.w1(this.g2).O0(Long.valueOf(-j));
            ai0 ai0Var = gm8Var.b;
            ai0 ai0Var2 = gm8Var.b;
            ai0Var.l(cn.E2(O0 == null ? "" : O0.title), false);
            if (O0 == null || !O0.verified) {
                ai0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(v28.d4);
            qr2 qr2Var = new qr2(mutate, null);
            qr2Var.x = true;
            int M = cn.M(16.0f);
            int M2 = cn.M(16.0f);
            qr2Var.h = M;
            qr2Var.n = M2;
            ai0Var2.i(qr2Var);
            return;
        }
        if (this.g1 && !z2) {
            gm8Var.b.l(uo6.M0(2131745197, null), false);
            gm8Var.b.i(null);
            return;
        }
        TLRPC.User b2 = cq7.w1(this.g2).b2(Long.valueOf(j));
        if (b2 == null || !b2.verified) {
            gm8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(v28.d4);
            qr2 qr2Var2 = new qr2(mutate2, null);
            qr2Var2.x = true;
            int M3 = cn.M(16.0f);
            int M4 = cn.M(16.0f);
            qr2Var2.h = M3;
            qr2Var2.n = M4;
            gm8Var.b.i(qr2Var2);
        }
        if (b2 != null) {
            gm8Var.b.l(s24.m(cn.E2(h03.p(b2)), gm8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            gm8Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, ska skaVar) {
        this.Q0 = f;
        this.e3 = 1.0f / f2;
        if (this.P0 != skaVar) {
            this.P0 = skaVar;
            if (skaVar != null) {
                ImageReceiver imageReceiver = skaVar.a;
                if (imageReceiver.m() != null) {
                    Bitmap copy = imageReceiver.m().copy(Bitmap.Config.ARGB_8888, false);
                    in inVar = this.I0;
                    inVar.g0 = null;
                    inVar.d1.setShader(null);
                    inVar.t0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        im8 im8Var = this.s1;
        if (im8Var.a != null) {
            nvb nvbVar = this.n0;
            if (nvbVar.f != null) {
                String b = im8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.N1.startActivityForResult(Intent.createChooser(intent, uo6.M0(2131744299, null)), 500);
                    return;
                }
                jl8 jl8Var = new jl8(this, nvbVar.f.getContext(), b, b, cq7.w1(this.g2).q5() && (!(this.h1 || lvc.C(this.f1)) || fh2.t0(this.h1 ? cq7.w1(this.g2).O0(Long.valueOf(-this.f1)) : null)), new kx0(this.f0, (byte) 5));
                this.D2 = jl8Var;
                jl8Var.c2 = true;
                TL_stories.StoryItem storyItem = im8Var.a;
                storyItem.dialogId = this.f1;
                jl8Var.z2 = storyItem;
                jl8Var.m2 = new ci3(this);
                ((evb) this.u1).h(jl8Var);
            }
        }
    }

    public final void O0() {
        ql8 ql8Var = this.G0;
        ab3 ab3Var = this.f0;
        new b61(ql8Var, ab3Var).t(uo6.M0(2131743282, null), ab3Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = uo6.M0(R.string.AppName, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        efVar.X = uo6.M0(2131746782, null);
        ((evb) this.u1).h(efVar);
    }

    public final void Q0(boolean z) {
        if (this.W2 != z) {
            im8 im8Var = this.s1;
            if (im8Var.a != null) {
                this.W2 = z;
                byte b = 0;
                if (z) {
                    this.V2.setVisibility(0);
                }
                this.V2.setStoryItem(im8Var.a);
                nvb nvbVar = ((evb) this.u1).d;
                nvbVar.s1 = z;
                nvbVar.U();
                if (!z) {
                    if (this.V2.getReactionsWindow() != null) {
                        this.V2.getReactionsWindow().e();
                    }
                    this.V2.animate().alpha(0.0f).setDuration(150L).setListener(new bl8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X2, z ? 1.0f : 0.0f);
                this.V2.setTransitionProgress(this.X2);
                ofFloat.addUpdateListener(new uk8(this, (byte) 1));
                ofFloat.addListener(new al8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(k93.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.k0 == null) {
            ss5 ss5Var = new ss5(getContext(), 1);
            ss5Var.p(1.0f, -56.0f);
            this.k0 = ss5Var;
            ss5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
            this.G0.addView(this.k0, eff.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.k0.v(uo6.M0(z ? 2131744057 : 2131743907, null));
        this.k0.y();
    }

    public final void S0() {
        if (this.k1) {
            return;
        }
        byte b = 1;
        if (this.i1) {
            if (this.m3 != null && this.n3 != null) {
                ph6.j1(new lx0(this, (byte) 9), this.m3, this.n3, this.f1, true);
                return;
            }
            nvb nvbVar = this.n0;
            if (nvbVar != null) {
                nvbVar.n1 = true;
                nvbVar.U();
            }
            cq7.w1(this.g2).I0().a(this.f1, new xk8(this, b));
            return;
        }
        dl8 dl8Var = this.F1;
        int i = -this.V0;
        this.V0 = i;
        cn.E3(i, dl8Var, null);
        sz0.H.a();
        String r = this.f1 >= 0 ? lvc.r(cq7.w1(this.g2).b2(Long.valueOf(this.f1))) : "";
        boolean S3 = cq7.w1(this.g2).S3();
        ab3 ab3Var = this.f0;
        ql8 ql8Var = this.G0;
        (S3 ? new b61(ql8Var, ab3Var).Q(R.raw.star_premium_2, 36, cn.W2(uo6.a0(null, null, 2131743207, r))) : new b61(ql8Var, ab3Var).K(R.raw.star_premium_2, cn.W2(uo6.a0(null, null, 2131743207, r)), uo6.M0(2131743208, null), new qk8(this, (byte) 11))).j();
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
        jm8 currentPeerView;
        s sVar = this.n2;
        if (sVar != null) {
            sVar.l(false);
        }
        long j = this.f1;
        TL_stories.StoryItem storyItem = this.s1.a;
        nvb nvbVar = this.n0;
        nvbVar.getClass();
        if (j != 0 && storyItem != null) {
            nvb.H1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.M2 = true;
        dvb dvbVar = nvbVar.r0;
        if (dvbVar != null && (currentPeerView = dvbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            u51 J = new b61(this.G0, this.f0).J(R.raw.forward, uo6.M0(2131748122, null), uo6.M0(2131742998, null), 5000, false, new qk8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        cq7.w1(this.g2).s0(this.f1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.g2;
        if (j > 0) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j));
            str = b2.first_name;
            z = b2.stories_hidden;
            chat = b2;
        } else {
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
            str = O0.title;
            z = O0.stories_hidden;
            chat = O0;
        }
        cn.h3(new qv0(this, cq7.w1(this.g2), j, !z, str, chat), 200L);
    }

    public final void V() {
        yob yobVar = this.i0;
        yobVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new qm(yobVar, (byte) 1)).setDuration(150L).start();
        int M = cn.M(8.0f);
        yob yobVar2 = new yob(getContext(), this.b1);
        this.i0 = yobVar2;
        yobVar2.setPadding(M, M, M, M);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.8f);
        this.i0.setScaleY(0.8f);
        this.i0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.h0.addView(this.i0, eff.e(40, 40, 3));
        this.U2 = false;
    }

    public final void V0() {
        if (cq7.w1(this.g2).q5()) {
            File f = this.s1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            jl8 jl8Var = this.D2;
            if (jl8Var != null) {
                jl8Var.dismiss();
            }
            cn.h3(new qk8(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.G3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H3, z ? 1.0f : 0.0f);
        this.G3 = ofFloat;
        ofFloat.addUpdateListener(new uk8(this, (byte) 2));
        this.G3.addListener(new al8(this, z, (byte) 1));
        this.G3.setDuration(420L);
        this.G3.setInterpolator(k93.h);
        this.G3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, onc.D0()))) goto L413;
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
    public final void W0(boolean z) {
        TL_stories.StoryItem storyItem;
        tob tobVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        kvb kvbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        tob tobVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        crb crbVar;
        crb crbVar2;
        nvb nvbVar;
        boolean z7;
        dl8 dl8Var;
        tob tobVar3;
        u51 u51Var;
        TL_stories.StoryItem storyItem5;
        tob tobVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        cn6 cn6Var;
        TLRPC.MessageMedia messageMedia2;
        ss5 ss5Var;
        ss5 ss5Var2;
        nob nobVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        im8 im8Var;
        fm8 fm8Var;
        boolean z8;
        LinearLayout linearLayout;
        dl8 dl8Var2;
        byte b3;
        dl8 dl8Var3;
        z22 z22Var;
        tr2 tr2Var;
        ex7 ex7Var;
        im8 im8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        tob tobVar5;
        tob tobVar6;
        ss5 ss5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        im8 im8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        cn6 cn6Var2;
        nvb nvbVar2;
        cn6 cn6Var3;
        String str;
        cn6 cn6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        tob tobVar7;
        TLRPC.MessageMedia messageMedia3;
        nob nobVar2;
        if (this.Z0.isEmpty() && this.a1.isEmpty()) {
            return;
        }
        this.z2 = true;
        im8 im8Var4 = this.s1;
        TL_stories.StoryItem storyItem12 = im8Var4.a;
        tob tobVar8 = im8Var4.b;
        String s = lpb.s();
        this.D0 = false;
        this.G2 = false;
        int i7 = this.n1;
        boolean z12 = this.x1;
        boolean z13 = this.y1;
        boolean z14 = this.z1;
        nvb nvbVar3 = this.n0;
        if (nvbVar3 == null || (nobVar2 = nvbVar3.R0) == null || nobVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.Z0.size()) ? null : (TL_stories.StoryItem) this.Z0.get(i7);
            int size = i7 - this.Z0.size();
            tobVar = (size < 0 || size >= this.a1.size()) ? null : (tob) this.a1.get(size);
        } else {
            tobVar = (i7 < 0 || i7 >= this.a1.size()) ? null : (tob) this.a1.get(i7);
            int size2 = i7 - this.a1.size();
            storyItem = (size2 < 0 || size2 >= this.Z0.size()) ? null : (TL_stories.StoryItem) this.Z0.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.s1.c = null;
        if (tobVar != null) {
            this.y1 = false;
            boolean z15 = tobVar.M;
            this.z1 = z15;
            this.x1 = !z15;
            in inVar = this.I0;
            inVar.E0 = false;
            inVar.v1 = (short) 150;
            Bitmap bitmap = tobVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (tobVar.s || tobVar.L) {
                i = i7;
                z2 = z12;
                z3 = z13;
                z4 = z14;
                tobVar7 = tobVar;
                this.I0.X(null, null, tz5.g(tobVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z13;
                i = i7;
                z2 = z12;
                z4 = z14;
                tobVar7 = tobVar;
                this.I0.X(null, null, tz5.g(tobVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            im8 im8Var5 = this.s1;
            im8Var5.b = tobVar7;
            im8Var5.j = null;
            im8Var5.i = null;
            im8Var5.a = null;
            im8Var5.d = false;
            im8Var5.e = im8Var5.j();
            TL_stories.StoryItem storyItem14 = im8Var5.a;
            im8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.N0.d(null, vrb.a(tobVar7.c), this.O0);
            this.y2 = false;
            this.x2 = false;
            this.w2 = false;
        } else {
            i = i7;
            z2 = z12;
            z3 = z13;
            z4 = z14;
            this.x1 = false;
            this.y1 = false;
            this.z1 = false;
            if (storyItem13 == null) {
                nvb nvbVar4 = this.n0;
                if (nvbVar4 != null) {
                    nvbVar4.o(true);
                    return;
                }
                return;
            }
            tob s2 = this.w1.s(this.f1, storyItem13);
            if (s2 != null) {
                this.y1 = true;
                in inVar2 = this.I0;
                inVar2.E0 = false;
                inVar2.v1 = this.M0 != null ? (short) 0 : (short) 150;
                boolean z16 = s2.s;
                String str2 = s2.f;
                if (z16) {
                    tobVar2 = s2;
                    inVar2.Y(null, null, tz5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    tobVar2 = s2;
                    inVar2.Y(null, null, tz5.g(str2), s, null, 0L, null, null, 0);
                }
                im8 im8Var6 = this.s1;
                im8Var6.b = tobVar2;
                im8Var6.j = null;
                im8Var6.i = null;
                im8Var6.a = null;
                im8Var6.d = false;
                im8Var6.e = im8Var6.j();
                TL_stories.StoryItem storyItem15 = im8Var6.a;
                im8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.N0.d(null, vrb.a(tobVar2.c), this.O0);
                this.s1.c = storyItem13;
                this.y2 = false;
                this.x2 = false;
                this.w2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z17 = messageMedia4 != null && qh7.W4(messageMedia4.getDocument());
                storyItem13.dialogId = this.f1;
                in inVar3 = this.I0;
                inVar3.E0 = z3;
                inVar3.v1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.G2 = true;
                    cq7.w1(this.g2).S1().o(storyItem13.id, this.f1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z17 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z17) {
                            BitmapDrawable i8 = messageMedia6 != null ? sz5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (sz5.z().F(tz5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.I0.X(null, null, tz5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.I0.X(null, null, tz5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? sz5.i(photo.sizes) : null;
                            in inVar4 = this.I0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                inVar4.Y(tz5.g(str4), s, tz5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                inVar4.Y(tz5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        nvb nvbVar5 = this.n0;
                        Drawable s3 = ((nvbVar5.R0 != null || nvbVar5.Q0) && (kvbVar = nvbVar5.w0) != null && (imageReceiver = kvbVar.c) != null && kvbVar.o == storyItem13.id) ? imageReceiver.s() : null;
                        storyItem13.dialogId = this.f1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z17) {
                            TLRPC.PhotoSize w = mk4.w(1000, messageMedia7.getDocument().thumbs);
                            if (s3 == null) {
                                s3 = sz5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.I0.X(null, null, tz5.b(uob.B(this.g2, storyItem13)), s.concat("_pframe"), tz5.c(w, storyItem13.media.getDocument()), s, s3, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.I0.f();
                            } else {
                                if (s3 == null) {
                                    s3 = sz5.i(arrayList);
                                }
                                TLRPC.PhotoSize w2 = mk4.w(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                mk4.w(800, photo2.sizes);
                                in inVar5 = this.I0;
                                tz5 i10 = tz5.i(w2, photo2);
                                z6 = z5;
                                inVar5.X(null, null, i10, s, null, null, s3, 0L, null, storyItem13, 0);
                            }
                        }
                    }
                    z6 = z5;
                }
                storyItem13.dialogId = this.f1;
                this.N0.c(z ? null : storyItem13, this.O0);
                this.s1.k(storyItem13);
                boolean z18 = (this.G2 || (storyItem3 = this.s1.a) == null || (storyItem3 instanceof TL_stories.TL_storyItemDeleted) || (storyItem3 instanceof TL_stories.TL_storyItemSkipped)) ? false : true;
                this.y2 = z18;
                this.w2 = z18;
                if (z18) {
                    z18 = this.s1.a() && this.s1.a.isPublic;
                    this.w2 = z18;
                }
                if (z18) {
                    TL_stories.StoryItem storyItem16 = this.s1.a;
                    z18 = storyItem16.pinned || !lpb.w(this.g2, storyItem16);
                    this.w2 = z18;
                }
                this.x2 = z18;
                if (z18 && this.h1) {
                    TLRPC.Chat O0 = cq7.w1(this.g2).O0(Long.valueOf(-this.f1));
                    this.x2 = O0 != null && fh2.t0(O0);
                }
                if (this.y2) {
                    boolean z19 = this.h1;
                    int i11 = this.g2;
                    if (z19) {
                        TLRPC.Chat O02 = cq7.w1(i11).O0(Long.valueOf(-this.f1));
                        this.y2 = (O02 == null || fh2.K(O02, false) == null) ? false : true;
                    } else {
                        TLRPC.User b22 = cq7.w1(i11).b2(Long.valueOf(this.f1));
                        this.y2 = (b22 == null || lvc.p(b22) == null || !this.s1.a.isPublic) ? false : true;
                    }
                }
                t48.o0.b(new k48(t48.n(this.g2), this.f1, storyItem13.id, (byte) 1));
                storyItem4 = this.s1.a;
                if (storyItem4 != null && !z) {
                    this.n0.S0 = storyItem4.id;
                }
                this.n0.r0.A();
                this.C2 = true;
                if (!this.g1 || this.h1) {
                    c1(false);
                }
                im8 im8Var7 = this.s1;
                TL_stories.StoryItem storyItem17 = im8Var7.a;
                tob tobVar9 = im8Var7.b;
                boolean z20 = ((storyItem17 == null ? storyItem17.id : (tobVar9 == null || (crbVar = tobVar9.c) == null) ? 0 : crbVar.f) == (storyItem12 == null ? storyItem12.id : (tobVar8 == null || (crbVar2 = tobVar8.c) == null) ? 0 : crbVar2.f) && (tobVar8 == null || storyItem17 == null || !TextUtils.equals(tobVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z21 = (z20 || (this.y1 == z6 && this.x1 == z2 && this.z1 == z4)) ? false : true;
                nvbVar = this.n0;
                if (nvbVar != null && (cn6Var4 = nvbVar.E0) != null) {
                    i6 = this.t3;
                    groupCall = cn6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((tobVar8 != null || (str = tobVar8.e) == null || !str.equals(this.s1.c())) && (storyItem12 == null || (storyItem5 = this.s1.a) == null || storyItem12.id != storyItem5.id)) {
                            dl8Var = this.F1;
                            if (dl8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(dl8Var.getEditField().getText())) {
                                    nvb nvbVar6 = this.n0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.F1.getEditField().getText();
                                    nvbVar6.getClass();
                                    nvb.N(j2, storyItem12, text);
                                }
                                r04 editField = this.F1.getEditField();
                                nvb nvbVar7 = this.n0;
                                long j3 = this.f1;
                                TL_stories.StoryItem storyItem18 = this.s1.a;
                                nvbVar7.getClass();
                                editField.setText(nvb.y(j3, storyItem18));
                                boolean z22 = this.s1.f;
                                dl8 dl8Var4 = this.F1;
                                if (z22) {
                                    dl8Var4.M1(false, false, false);
                                } else {
                                    dl8Var4.M1(true, true, false);
                                }
                            }
                            if (this.s1.f) {
                                z0();
                            }
                            this.O0.c();
                            this.A0 = 0L;
                            this.C0 = false;
                            tobVar3 = this.s1.b;
                            if (tobVar3 != null) {
                                aj9 aj9Var = this.S0.d;
                                if (aj9Var != null) {
                                    aj9Var.e(false, tobVar3.h);
                                }
                                this.S0.a.invalidate();
                            } else if (!z21) {
                                this.S0.h = 0.0f;
                            }
                            ql8 ql8Var = this.G0;
                            u51Var = u51.x;
                            if (u51Var != null && u51Var.h == ql8Var) {
                                u51Var.b();
                            }
                            this.o0.J();
                            a0();
                            z7 = true;
                        }
                        if (!z7 || (tobVar8 != null && this.s1.b == null)) {
                            this.S0.setOnSubtitleClick(null);
                            this.t3 = 0;
                            L0(this.f1, false, this.s1.f);
                            tobVar4 = this.s1.b;
                            if (tobVar4 != null) {
                                charSequence2 = tobVar4.M ? uo6.L0(2131750767) : lpb.u(this.S0.c[0], this.y1);
                            } else {
                                boolean u0 = u0();
                                im8 im8Var8 = this.s1;
                                if (u0) {
                                    TL_stories.StoryItem storyItem19 = im8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = uo6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = uo6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        nvb nvbVar8 = this.n0;
                                        if (nvbVar8 != null && (nobVar = nvbVar8.R0) != null && (storyItem7 = this.s1.a) != null && nobVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new nr2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.S0.b(charSequence, z21);
                                    }
                                    ss5Var = this.j0;
                                    if (ss5Var != null) {
                                        ss5Var.f(false);
                                    }
                                    ss5Var2 = this.k0;
                                    if (ss5Var2 != null) {
                                        ss5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = im8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.L0(2131748464));
                                        spannableStringBuilder.setSpan(new km6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        nvb nvbVar9 = this.n0;
                                        if (nvbVar9 == null || (cn6Var = nvbVar9.E0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = cn6Var.s;
                                            i2 = 1;
                                            this.t3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) uo6.I(Math.max(i2, this.t3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = uo6.L0(2131752587);
                                    } else {
                                        b2 = 2;
                                        if (im8Var8.g() != null) {
                                            tpb g = this.s1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new nr2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                af0 af0Var = new af0(15.0f, this.g2, this.S0.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(af0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.g2;
                                                if (longValue > 0) {
                                                    TLRPC.User b23 = cq7.w1(i12).b2(g.b);
                                                    af0Var.e(b23);
                                                    spannableStringBuilder2.append((CharSequence) lvc.r(b23));
                                                } else {
                                                    TLRPC.Chat O03 = cq7.w1(i12).O0(Long.valueOf(-g.b.longValue()));
                                                    af0Var.b(O03);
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
                                            this.S0.setOnSubtitleClick(new o46(this, g, (byte) 21));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            iw3 iw3Var = new iw3();
                                            iw3Var.b = cn.M(1.5f);
                                            iw3Var.c = 5.0f;
                                            spannableString4.setSpan(iw3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) uo6.P(this.s1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z21 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.i1 || (storyItem6 = this.s1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = uo6.X(this.s1.a.date);
                                                String str6 = X;
                                                if (this.s1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    iw3 iw3Var2 = new iw3();
                                                    iw3Var2.b = cn.M(1.5f);
                                                    iw3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(iw3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) uo6.L0(2131751133));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                af0 af0Var2 = new af0(15.0f, this.g2, this.S0.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(af0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = im3.n(this.s1.a.from_id);
                                                int i13 = this.g2;
                                                if (n > 0) {
                                                    TLRPC.User b24 = cq7.w1(i13).b2(Long.valueOf(n));
                                                    af0Var2.e(b24);
                                                    spannableStringBuilder3.append((CharSequence) lvc.r(b24));
                                                } else {
                                                    TLRPC.Chat O04 = cq7.w1(i13).O0(Long.valueOf(-n));
                                                    af0Var2.b(O04);
                                                    if (O04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) O04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.S0.setOnSubtitleClick(new c10(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                iw3 iw3Var3 = new iw3();
                                                iw3Var3.b = cn.M(1.5f);
                                                iw3Var3.c = 5.0f;
                                                spannableString6.setSpan(iw3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) uo6.P(this.s1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z21 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    ss5Var = this.j0;
                                    if (ss5Var != null) {
                                    }
                                    ss5Var2 = this.k0;
                                    if (ss5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            ss5Var = this.j0;
                            if (ss5Var != null) {
                            }
                            ss5Var2 = this.k0;
                            if (ss5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        im8 im8Var9 = this.s1;
                        storyItem8 = im8Var9.a;
                        if (storyItem12 == storyItem8 && tobVar8 == im8Var9.b) {
                        }
                        this.s1.l();
                        im8Var = this.s1;
                        if ((!im8Var.g || storyItem12 != im8Var.a) && (fm8Var = this.u1) != null) {
                            nvb nvbVar10 = ((evb) fm8Var).d;
                            nvbVar10.c1 = false;
                            nvbVar10.U();
                        }
                        im8 im8Var10 = this.s1;
                        z8 = (im8Var10.f || (nvbVar2 = this.n0) == null || (cn6Var3 = nvbVar2.E0) == null || !im8Var10.i(cn6Var3.j()) || !this.n0.E0.e()) ? false : true;
                        if (z8 != this.k1) {
                            this.k1 = z8;
                            if (z8) {
                                j0();
                            }
                            if (this.K1 != null && (this.j1 || this.k1)) {
                                Y0();
                            }
                            dl8 dl8Var5 = this.F1;
                            if (dl8Var5 != null) {
                                dl8Var5.setEnabled((!this.j1 || this.s1.f) && !this.k1);
                                this.F1.O2();
                            }
                            b0(true);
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
                            dl8 dl8Var6 = this.F1;
                            if (dl8Var6 != null) {
                                dl8Var6.setVisibility(8);
                            }
                            ll8 ll8Var = this.A1;
                            if (ll8Var != null) {
                                ll8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.s0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat O05 = this.f1 < j ? cq7.w1(this.g2).O0(Long.valueOf(-this.f1)) : null;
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
                                if ((lvc.C(this.f1) || u0()) && (dl8Var2 = this.F1) != null) {
                                    dl8Var2.setVisibility(8);
                                } else if (!this.g1 && ((!this.h1 || (this.i1 && (fh2.q(O05) || fh2.s0(O05)))) && (dl8Var3 = this.F1) != null)) {
                                    b3 = 0;
                                    dl8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            dl8 dl8Var7 = this.F1;
                            if (dl8Var7 != null) {
                                dl8Var7.setOnSendButtonLongClick(this.s1.f ? new tk8(this, b3) : null);
                                dl8 dl8Var8 = this.F1;
                                boolean z23 = this.s1.f;
                                p0(true);
                                dl8Var8.a2(z23);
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
                            dl8 dl8Var9 = this.F1;
                            if (dl8Var9 != null) {
                                dl8Var9.setEnabled((!this.j1 || this.s1.f) && !this.k1);
                            }
                            ll8 ll8Var2 = this.A1;
                            if (ll8Var2 != null) {
                                ll8Var2.setVisibility((!this.g1 || this.s1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.E2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (lvc.C(this.f1)) {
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
                        z22Var = this.G1;
                        if (z22Var != null) {
                            dl8 dl8Var10 = this.F1;
                            z22Var.setVisibility((dl8Var10 == null || dl8Var10.getVisibility() != 0 || this.s1.f) ? 8 : 0);
                        }
                        tr2Var = this.B1;
                        if (tr2Var != null) {
                            tr2Var.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.B1.a(this.p0.j0, false);
                            this.B1.setCount(this.p0.getUnreadMessagesCount());
                        }
                        ex7Var = this.E1;
                        if (ex7Var != null) {
                            if (!this.G2) {
                                im8 im8Var11 = this.s1;
                                if (im8Var11.f && (cn6Var2 = cn6.Q) != null && im8Var11.i(cn6Var2.j())) {
                                    i5 = 0;
                                    ex7Var.setVisibility(i5);
                                    ex7 ex7Var2 = this.E1;
                                    cn6 cn6Var5 = cn6.Q;
                                    ex7Var2.b(cn6Var5 == null && cn6Var5.r(), true);
                                    ex7 ex7Var3 = this.E1;
                                    cn6 cn6Var6 = cn6.Q;
                                    ex7Var3.a(cn6Var6 != null || cn6Var6.J, true);
                                }
                            }
                            i5 = 8;
                            ex7Var.setVisibility(i5);
                            ex7 ex7Var22 = this.E1;
                            cn6 cn6Var52 = cn6.Q;
                            ex7Var22.b(cn6Var52 == null && cn6Var52.r(), true);
                            ex7 ex7Var32 = this.E1;
                            cn6 cn6Var62 = cn6.Q;
                            ex7Var32.a(cn6Var62 != null || cn6Var62.J, true);
                        }
                        if (this.D1 != null) {
                            this.C1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.D1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.D1.getLayoutParams();
                            ex7 ex7Var4 = this.E1;
                            int M = cn.M((ex7Var4 == null || ex7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.D1.setLayoutParams(layoutParams);
                            }
                        }
                        im8Var2 = this.s1;
                        if (!im8Var2.f || ((im8Var2.h == null && im8Var2.g() == null && this.s1.e() == null) || this.G2)) {
                            if (this.o1) {
                                nvb nvbVar11 = ((evb) this.u1).d;
                                nvbVar11.O0 = false;
                                nvbVar11.U();
                                fm8 fm8Var2 = this.u1;
                                this.N2 = false;
                                ((evb) fm8Var2).e();
                            }
                            this.o0.setVisibility(8);
                        } else {
                            xpb xpbVar = this.o0.e0;
                            im8 im8Var12 = this.s1;
                            CharSequence charSequence3 = im8Var12.h;
                            tpb g2 = im8Var12.g();
                            tpb e = this.s1.e();
                            if (this.n0.c1) {
                                im8 im8Var13 = this.s1;
                                if (!im8Var13.g && (storyItem11 = im8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    xpbVar.b(charSequence3, g2, e, z11, storyItem12 != this.s1.a);
                                    this.o0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            xpbVar.b(charSequence3, g2, e, z11, storyItem12 != this.s1.a);
                            this.o0.setVisibility(0);
                        }
                        storyItem9 = this.s1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.p0.q(this.f1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.p0.p(false, false);
                                    this.o3 = j;
                                    dl8 dl8Var11 = this.F1;
                                    if (dl8Var11 != null) {
                                        dl8Var11.R(true);
                                        this.F1.R2();
                                        b0(true);
                                    }
                                }
                                this.p0.setVisibility(0);
                                this.G0.invalidate();
                                if (this.u1 != null && w0()) {
                                    ((evb) this.u1).a(this.n1, this.f1);
                                }
                                z9 = this.h1;
                                ImageView imageView3 = this.r0;
                                boolean z24 = this.w2;
                                if (z9) {
                                    if (z24 && !this.s1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    ll8 ll8Var3 = this.t0;
                                    if (ll8Var3 != null) {
                                        ll8Var3.setVisibility(8);
                                    }
                                    this.h0.setVisibility((this.g1 || this.s1.f) ? 8 : 0);
                                    this.h0.getLayoutParams().width = cn.M(40.0f);
                                } else {
                                    if (z24 && !this.s1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    ll8 ll8Var4 = this.t0;
                                    if (ll8Var4 != null) {
                                        ll8Var4.setVisibility((!this.x2 || this.s1.f) ? 8 : 0);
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
                                            qh7 qh7Var = (qh7) this.n0.R0.i.get(i4);
                                            if (qh7Var != null && qh7Var.i1() == i14) {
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
                                    yi9 yi9Var = this.d0;
                                    if (h) {
                                        yi9Var.setVisibility(0);
                                        this.e0.setVisibility(8);
                                        b6 b6Var2 = this.c0;
                                        this.n0.getClass();
                                        b6Var2.setContentDescription(uo6.L0(!nvb.G1 ? 2131747948 : 2131743298));
                                    } else {
                                        yi9Var.setVisibility(8);
                                        this.e0.setVisibility(0);
                                        this.c0.setContentDescription(uo6.L0(2131747720));
                                    }
                                    this.c0.setAlpha((1.0f - this.H3) * this.I2);
                                }
                                im8 im8Var14 = this.s1;
                                tobVar5 = im8Var14.b;
                                if (tobVar5 == null) {
                                    this.g0.a(this.g1, tobVar5, z20 && this.F3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = im8Var14.a;
                                    zsb zsbVar = this.g0;
                                    boolean z25 = this.g1;
                                    if (storyItem21 != null) {
                                        zsbVar.b(z25, storyItem21, z20 && this.F3);
                                    } else {
                                        zsbVar.b(z25, null, z20 && this.F3);
                                    }
                                }
                                this.F3 = false;
                                this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -cn.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.U2 = false;
                                    TL_stories.StoryItem storyItem22 = this.s1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.i0.setReaction(null);
                                    } else {
                                        this.i0.setReaction(pl9.d(reaction));
                                    }
                                }
                                tobVar6 = this.s1.b;
                                if (tobVar6 == null && tobVar6.M) {
                                    g0();
                                    this.N1.set(this.s1.b.c.x);
                                    this.N1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.O1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.O1 = null;
                                    }
                                    drb drbVar = this.N1;
                                    if (z20) {
                                        ViewPropertyAnimator interpolator = drbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(k93.h);
                                        this.O1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        drbVar.setAlpha(1.0f);
                                    }
                                } else if (this.N1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.O1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.O1 = null;
                                    }
                                    if (z20 && this.N1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.N1.animate().alpha(0.0f).setDuration(180L).setInterpolator(k93.h).withEndAction(new qk8(this, b2));
                                        this.O1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.N1.setAlpha(0.0f);
                                        this.N1.setVisibility(8);
                                    }
                                }
                                hm8 hm8Var = this.b1;
                                this.n0.getClass();
                                hm8Var.a(nvb.G1, false);
                                if (this.o1 && this.s1.a != null) {
                                    rk4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                                }
                                if (this.g1) {
                                    mla.d(this.g2, this.f1, this.s1.a);
                                }
                                ai0 ai0Var = this.S0.b;
                                nob nobVar3 = this.n0.R0;
                                ai0Var.setPadding(0, 0, (nobVar3 != null || nobVar3.g() == this.r1) ? 0 : cn.M(56.0f), 0);
                                cq7.w1(this.g2).o4.l(this.s1.a);
                                if (!z && !this.g1 && this.d3 == null && !xwa.R && xwa.S) {
                                    qk8 qk8Var = new qk8(this, (byte) 3);
                                    this.d3 = qk8Var;
                                    cn.h3(qk8Var, 500L);
                                }
                                ss5Var3 = this.k0;
                                if ((ss5Var3 != null || !ss5Var3.c0) && this.s1.h()) {
                                    this.n0.getClass();
                                    if (nvb.G1) {
                                        i3 = 0;
                                        if (cq7.g1().getInt("taptostorysoundhint", 0) < 2) {
                                            cn.r(this.u3);
                                            cn.h3(this.u3, 250L);
                                        }
                                        imageView = this.a0;
                                        if (imageView != null) {
                                            imageView.setVisibility((!u0() || v0() || ((im8Var3 = this.s1) != null && im8Var3.e)) ? i3 : 8);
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
                            ((evb) this.u1).a(this.n1, this.f1);
                        }
                        z9 = this.h1;
                        ImageView imageView32 = this.r0;
                        boolean z242 = this.w2;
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
                        im8 im8Var142 = this.s1;
                        tobVar5 = im8Var142.b;
                        if (tobVar5 == null) {
                        }
                        this.F3 = false;
                        this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -cn.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        tobVar6 = this.s1.b;
                        if (tobVar6 == null) {
                        }
                        if (this.N1 != null) {
                        }
                        hm8 hm8Var2 = this.b1;
                        this.n0.getClass();
                        hm8Var2.a(nvb.G1, false);
                        if (this.o1) {
                            rk4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                        }
                        if (this.g1) {
                        }
                        ai0 ai0Var2 = this.S0.b;
                        nob nobVar32 = this.n0.R0;
                        ai0Var2.setPadding(0, 0, (nobVar32 != null || nobVar32.g() == this.r1) ? 0 : cn.M(56.0f), 0);
                        cq7.w1(this.g2).o4.l(this.s1.a);
                        if (!z) {
                            qk8 qk8Var2 = new qk8(this, (byte) 3);
                            this.d3 = qk8Var2;
                            cn.h3(qk8Var2, 500L);
                        }
                        ss5Var3 = this.k0;
                        if (ss5Var3 != null) {
                        }
                        this.n0.getClass();
                        if (nvb.G1) {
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
                if (tobVar8 != null) {
                }
                dl8Var = this.F1;
                if (dl8Var != null) {
                }
                if (this.s1.f) {
                }
                this.O0.c();
                this.A0 = 0L;
                this.C0 = false;
                tobVar3 = this.s1.b;
                if (tobVar3 != null) {
                }
                ql8 ql8Var2 = this.G0;
                u51Var = u51.x;
                if (u51Var != null) {
                    u51Var.b();
                }
                this.o0.J();
                a0();
                z7 = true;
                if (z7) {
                }
                this.S0.setOnSubtitleClick(null);
                this.t3 = 0;
                L0(this.f1, false, this.s1.f);
                tobVar4 = this.s1.b;
                if (tobVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                ss5Var = this.j0;
                if (ss5Var != null) {
                }
                ss5Var2 = this.k0;
                if (ss5Var2 != null) {
                }
                im8 im8Var92 = this.s1;
                storyItem8 = im8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.s1.l();
                im8Var = this.s1;
                if (!im8Var.g) {
                }
                nvb nvbVar102 = ((evb) fm8Var).d;
                nvbVar102.c1 = false;
                nvbVar102.U();
                im8 im8Var102 = this.s1;
                if (im8Var102.f) {
                }
                if (z8 != this.k1) {
                }
                linearLayout = this.K1;
                if (linearLayout != null) {
                }
                if (this.G2) {
                }
                z22Var = this.G1;
                if (z22Var != null) {
                }
                tr2Var = this.B1;
                if (tr2Var != null) {
                }
                ex7Var = this.E1;
                if (ex7Var != null) {
                }
                if (this.D1 != null) {
                }
                im8Var2 = this.s1;
                if (im8Var2.f) {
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
                boolean z2422 = this.w2;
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
                im8 im8Var1422 = this.s1;
                tobVar5 = im8Var1422.b;
                if (tobVar5 == null) {
                }
                this.F3 = false;
                this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -cn.M(44.0f) : 0.0f);
                if (z7) {
                }
                tobVar6 = this.s1.b;
                if (tobVar6 == null) {
                }
                if (this.N1 != null) {
                }
                hm8 hm8Var22 = this.b1;
                this.n0.getClass();
                hm8Var22.a(nvb.G1, false);
                if (this.o1) {
                }
                if (this.g1) {
                }
                ai0 ai0Var22 = this.S0.b;
                nob nobVar322 = this.n0.R0;
                ai0Var22.setPadding(0, 0, (nobVar322 != null || nobVar322.g() == this.r1) ? 0 : cn.M(56.0f), 0);
                cq7.w1(this.g2).o4.l(this.s1.a);
                if (!z) {
                }
                ss5Var3 = this.k0;
                if (ss5Var3 != null) {
                }
                this.n0.getClass();
                if (nvb.G1) {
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
        im8 im8Var72 = this.s1;
        TL_stories.StoryItem storyItem172 = im8Var72.a;
        tob tobVar92 = im8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (tobVar92 == null || (crbVar = tobVar92.c) == null) ? 0 : crbVar.f) == (storyItem12 == null ? storyItem12.id : (tobVar8 == null || (crbVar2 = tobVar8.c) == null) ? 0 : crbVar2.f)) {
        }
        if (z20) {
        }
        nvbVar = this.n0;
        if (nvbVar != null) {
            i6 = this.t3;
            groupCall = cn6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (tobVar8 != null) {
        }
        dl8Var = this.F1;
        if (dl8Var != null) {
        }
        if (this.s1.f) {
        }
        this.O0.c();
        this.A0 = 0L;
        this.C0 = false;
        tobVar3 = this.s1.b;
        if (tobVar3 != null) {
        }
        ql8 ql8Var22 = this.G0;
        u51Var = u51.x;
        if (u51Var != null) {
        }
        this.o0.J();
        a0();
        z7 = true;
        if (z7) {
        }
        this.S0.setOnSubtitleClick(null);
        this.t3 = 0;
        L0(this.f1, false, this.s1.f);
        tobVar4 = this.s1.b;
        if (tobVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        ss5Var = this.j0;
        if (ss5Var != null) {
        }
        ss5Var2 = this.k0;
        if (ss5Var2 != null) {
        }
        im8 im8Var922 = this.s1;
        storyItem8 = im8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.s1.l();
        im8Var = this.s1;
        if (!im8Var.g) {
        }
        nvb nvbVar1022 = ((evb) fm8Var).d;
        nvbVar1022.c1 = false;
        nvbVar1022.U();
        im8 im8Var1022 = this.s1;
        if (im8Var1022.f) {
        }
        if (z8 != this.k1) {
        }
        linearLayout = this.K1;
        if (linearLayout != null) {
        }
        if (this.G2) {
        }
        z22Var = this.G1;
        if (z22Var != null) {
        }
        tr2Var = this.B1;
        if (tr2Var != null) {
        }
        ex7Var = this.E1;
        if (ex7Var != null) {
        }
        if (this.D1 != null) {
        }
        im8Var2 = this.s1;
        if (im8Var2.f) {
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
        boolean z24222 = this.w2;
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
        im8 im8Var14222 = this.s1;
        tobVar5 = im8Var14222.b;
        if (tobVar5 == null) {
        }
        this.F3 = false;
        this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -cn.M(44.0f) : 0.0f);
        if (z7) {
        }
        tobVar6 = this.s1.b;
        if (tobVar6 == null) {
        }
        if (this.N1 != null) {
        }
        hm8 hm8Var222 = this.b1;
        this.n0.getClass();
        hm8Var222.a(nvb.G1, false);
        if (this.o1) {
        }
        if (this.g1) {
        }
        ai0 ai0Var222 = this.S0.b;
        nob nobVar3222 = this.n0.R0;
        ai0Var222.setPadding(0, 0, (nobVar3222 != null || nobVar3222.g() == this.r1) ? 0 : cn.M(56.0f), 0);
        cq7.w1(this.g2).o4.l(this.s1.a);
        if (!z) {
        }
        ss5Var3 = this.k0;
        if (ss5Var3 != null) {
        }
        this.n0.getClass();
        if (nvb.G1) {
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
        if (cq7.w1(this.g2).B2()) {
            i5.b(this.g2);
            return;
        }
        int i = xwa.Z;
        if (i <= 0 || !this.O2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        xwa.Z = i2;
        xwa.R(i2);
        ef efVar = new ef(0, this.f0, getContext());
        efVar.setTitle(uo6.M0(2131744338, null));
        efVar.n(uo6.M0(2131744339, null));
        String M0 = uo6.M0(2131746309, null);
        qf qfVar = new qf(runnable, (byte) 15);
        efVar.p0 = M0;
        efVar.q0 = qfVar;
        String M02 = uo6.M0(2131752532, null);
        qe8 qe8Var = new qe8((byte) 8);
        efVar.r0 = M02;
        efVar.s0 = qe8Var;
        efVar.show();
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
        int max = (int) (Math.max(cn.f1().x, cn.f1().y) / cn.p);
        String o = pl4.o(max, max, "_");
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
            ((kk9) arrayList.get(i6)).b(false);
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
                    K0((tob) arrayList14.get(i - arrayList2.size()), imageReceiver, o);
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
                    tob s = this.w1.s(j, storyItem3);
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
                        int i10 = (messageMedia == null || !qh7.W4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.X(tz5.g(str4), o.concat("_pframe"), tz5.g(storyItem3.firstFramePath), o, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = o;
                                imageReceiver.Y(tz5.g(str4), str5, null, null, null, 0L, null, null, 0);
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
                                TLRPC.PhotoSize y = mk4.y(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                tz5 b = tz5.b(uob.B(this.g2, storyItem3));
                                String concat = o.concat("_pframe");
                                tz5 c = tz5.c(y, storyItem3.media.getDocument());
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
                                    TLRPC.PhotoSize y2 = mk4.y(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    mk4.w(800, photo.sizes);
                                    imageReceiver2.X(null, null, tz5.i(y2, photo), o, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !qh7.W4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = uob.B(this.g2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = mk4.I(this.g2).H(storyItem);
                        }
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("?account=");
                            sb2.append(this.g2);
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
                            sb2.append(URLEncoder.encode(mk4.D(B), "UTF-8"));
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
                            arrayList7.add(Uri.parse("tg://" + mk4.t(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (kx3.d()) {
                                            mk4.I(this.g2).a0(B, storyItem, 1, 1);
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
                                kk9 kk9Var = new kk9(this);
                                kk9Var.e(pl9.d(tL_mediaAreaSuggestedReaction.reaction));
                                kk9Var.b(this.E0);
                                arrayList10 = arrayList5;
                                arrayList10.add(kk9Var);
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
        evb evbVar = (evb) this.u1;
        nvb nvbVar = evbVar.d;
        if (xwa.j() && xwa.b()) {
            boolean z2 = nvbVar.K0;
            ArrayList arrayList17 = nvbVar.P0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((mvb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                mvb mvbVar = new mvb(nvbVar, nvbVar.G0, nvbVar.F0);
                mvbVar.setOnSeekUpdate(new epb(evbVar, mvbVar, (byte) 20));
                mvbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                mvbVar.document = document;
                if (document != null) {
                    zl4.M.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = zl4.L;
                }
                mvbVar.preparePlayer(uri, nvb.G1, nvb.E1);
                arrayList17.add(mvbVar);
                if (arrayList17.size() > 2) {
                    ((mvb) arrayList17.remove(i13)).release(null);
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
        gm8 gm8Var = this.S0;
        le0 le0Var = this.R0;
        if (j >= 0) {
            this.g1 = j == yuc.h(this.g2).e();
            TLRPC.User b2 = cq7.w1(this.g2).b2(Long.valueOf(this.f1));
            TL_account.RequirementToContact T2 = cq7.w1(this.g2).T2(this.f1);
            this.j1 = !yuc.h(this.g2).p() && (T2 instanceof TL_account.requirementToContactPremium);
            this.l1 = im3.j(T2);
            le0Var.q(b2);
            gm8Var.a.getImageReceiver().T(b2, le0Var, null);
            L0(this.f1, true, false);
        } else {
            this.g1 = false;
            this.h1 = true;
            if (this.w1.g(j)) {
                this.f3 = true;
            } else {
                boolean z = e41.a;
            }
            TLRPC.Chat O0 = cq7.w1(this.g2).O0(Long.valueOf(-this.f1));
            boolean V = fh2.V(O0);
            this.i1 = !V;
            if (!V && cq7.w1(this.g2).P0(-this.f1) == null) {
                qs7.a0(this.g2).H0(-this.f1, true, new CountDownLatch(1), false, false, 0);
            }
            this.j1 = this.i1 && !fh2.q(O0);
            this.l1 = cq7.w1(this.g2).Q1(this.f1);
            le0Var.p(O0);
            gm8Var.a.getImageReceiver().T(O0, le0Var, null);
            L0(this.f1, true, false);
        }
        if (this.o1 && (this.g1 || this.h1)) {
            uob uobVar = this.w1;
            long j2 = this.f1;
            jv6 jv6Var = uobVar.m;
            a5d a5dVar = (a5d) jv6Var.f(j2);
            if (a5dVar == null) {
                a5dVar = new a5d(uobVar.a, j2, uobVar);
                jv6Var.k(j2, a5dVar);
            }
            a5dVar.b(true);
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
        ql8 ql8Var = this.G0;
        nvb nvbVar = this.n0;
        int i2 = 8;
        im8 im8Var = this.s1;
        if (z2) {
            l0();
            if (this.F1 == null && (this.i1 || im8Var.f)) {
                f0();
            }
            if (this.F1 != null) {
                TLRPC.Chat O02 = cq7.w1(this.g2).O0(Long.valueOf(-this.f1));
                dl8 dl8Var = this.F1;
                if (im8Var.f || (!u0() && this.i1 && (fh2.q(O02) || fh2.s0(O02)))) {
                    i2 = 0;
                }
                dl8Var.setVisibility(i2);
                dl8 dl8Var2 = this.F1;
                boolean z3 = im8Var.f;
                p0(true);
                dl8Var2.a2(z3);
                this.F1.h2(im8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                r04 editField = this.F1.getEditField();
                long j3 = this.f1;
                TL_stories.StoryItem storyItem = im8Var.a;
                nvbVar.getClass();
                editField.setText(nvb.y(j3, storyItem));
                this.F1.S1(this.g2, this.f1);
                this.F1.J2(O02, null);
            }
            jp jpVar = this.u0;
            ab3 ab3Var = this.f0;
            if (jpVar == null) {
                jp jpVar2 = new jp(false, false, false);
                this.u0 = jpVar2;
                ll8 ll8Var = this.h0;
                jpVar2.setCallback(ll8Var);
                this.u0.u(ab3Var.h(d7c.A6));
                this.u0.w(cn.M(14.0f));
                this.w0 = new io(ll8Var);
            }
            ll8 ll8Var2 = this.t0;
            if (ll8Var2 != null && this.v0 == null) {
                jp jpVar3 = new jp(false, false, false);
                this.v0 = jpVar3;
                jpVar3.setCallback(ll8Var2);
                this.v0.u(ab3Var.h(d7c.A6));
                this.v0.w(cn.M(14.0f));
                this.x0 = new io(ll8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.e1 = getStoriesCount();
            ql8Var.invalidate();
            invalidate();
        } else if (this.g1) {
            l0();
            boolean z4 = im8Var.f;
            ll8 ll8Var3 = this.A1;
            if (z4) {
                ll8Var3.setVisibility(8);
                if (this.F1 == null) {
                    f0();
                }
                this.F1.setVisibility(0);
            } else {
                ll8Var3.setVisibility(0);
                dl8 dl8Var3 = this.F1;
                if (dl8Var3 != null) {
                    dl8Var3.setVisibility(8);
                }
            }
            dl8 dl8Var4 = this.F1;
            if (dl8Var4 != null) {
                boolean z5 = im8Var.f;
                p0(true);
                dl8Var4.a2(z5);
                this.F1.h2(im8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.d1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(nvbVar.S0));
                    if (indexOf < 0 && !this.d1.isEmpty()) {
                        if (nvbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (nvbVar.S0 < ((Integer) y50.g(1, this.d1)).intValue()) {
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
            ql8Var.invalidate();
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
                this.K1.setVisibility(((!this.j1 || im8Var.f) && !this.k1) ? 8 : 0);
            }
            drb drbVar = this.N1;
            if (drbVar != null) {
                drbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            dl8 dl8Var5 = this.F1;
            if (dl8Var5 != null) {
                dl8Var5.setVisibility((u0() || lvc.C(this.f1)) ? 8 : 0);
                dl8 dl8Var6 = this.F1;
                boolean z6 = im8Var.f;
                p0(true);
                dl8Var6.a2(z6);
                this.F1.h2(im8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                r04 editField2 = this.F1.getEditField();
                long j4 = this.f1;
                TL_stories.StoryItem storyItem2 = im8Var.a;
                nvbVar.getClass();
                editField2.setText(nvb.y(j4, storyItem2));
                this.F1.S1(this.g2, this.f1);
                TLRPC.UserFull c2 = cq7.w1(this.g2).c2(this.f1);
                if (c2 != null) {
                    this.F1.J2(null, c2);
                } else {
                    cq7.w1(this.g2).k3(cq7.w1(this.g2).b2(Long.valueOf(this.f1)), this.d2, false, null);
                }
            }
            this.e1 = getStoriesCount();
            ll8 ll8Var4 = this.A1;
            if (ll8Var4 != null) {
                ll8Var4.setVisibility(8);
            }
            ql8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.k1;
        TextView textView = this.L1;
        if (z) {
            if (textView != null) {
                textView.setText(uo6.M0(2131748462, null));
            }
            TextView textView2 = this.M1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(uo6.M0(this.i1 ? 2131744115 : 2131743943, null));
        }
        TextView textView3 = this.M1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.M1.setText(uo6.M0(2131743942, null));
        }
    }

    public final void Z() {
        ul8 ul8Var = this.o0;
        if (ul8Var.c0.w()) {
            ul8Var.c0.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.d1;
        nvb nvbVar = this.n0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.a1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((tob) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == nvbVar.S0) {
                        this.n1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.d1.indexOf(Integer.valueOf(nvbVar.S0));
            if (indexOf < 0 && !this.d1.isEmpty()) {
                if (nvbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (nvbVar.S0 < ((Integer) y50.g(1, this.d1)).intValue()) {
                    indexOf = this.d1.size() - 1;
                }
            }
            this.n1 = i + indexOf;
        } else {
            int i3 = nvbVar.h1.get(this.f1, -1);
            this.n1 = i3;
            if (i3 == -1 && !nvbVar.Q0 && (peerStories = this.Y0) != null && peerStories.max_read_id > 0) {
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
            ((evb) this.u1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.h3;
        if (c8Var == null || this.g3 == null || c8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(nvb.E1 - 0.2f) < 0.05f) {
                this.h3.setSubtext(uo6.M0(2131743020, null));
            } else if (Math.abs(nvb.E1 - 0.5f) < 0.05f) {
                this.h3.setSubtext(uo6.M0(2131743022, null));
            } else if (Math.abs(nvb.E1 - 1.0f) < 0.05f) {
                this.h3.setSubtext(uo6.M0(2131743023, null));
            } else if (Math.abs(nvb.E1 - 1.5f) < 0.05f) {
                this.h3.setSubtext(uo6.M0(2131743024, null));
            } else {
                float abs = Math.abs(nvb.E1 - 2.0f);
                c8 c8Var2 = this.h3;
                if (abs < 0.05f) {
                    c8Var2.setSubtext(uo6.M0(2131743021, null));
                } else {
                    c8Var2.setSubtext(uo6.a0(null, null, 2131743025, k7b.a(nvb.E1).concat("x")));
                }
            }
        }
        this.g3.H0(z, nvb.E1);
    }

    public final void b0(boolean z) {
        if (this.F1 != null && this.J2 && this.E0) {
            qk8 qk8Var = this.s3;
            cn.r(qk8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.w1.B;
            this.F1.R(true);
            boolean z2 = this.j1;
            im8 im8Var = this.s1;
            if ((z2 && !im8Var.f) || this.k1) {
                this.O2 = false;
                this.F1.setEnabled(false);
                this.F1.c2(" ", z);
                return;
            }
            if (this.l1 > 0) {
                this.O2 = false;
                this.F1.setEnabled(true);
                this.F1.c2(eib.b1(uo6.a0(null, null, 2131743375, uo6.E(this.l1, ','))), z);
                return;
            }
            if (!im8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.g2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.O2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.g2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.F1.getEditField().getPaint().measureText(uo6.a0(null, null, 2131744341, String.format(locale, "%02d:%02d", 99, 99)));
                    this.F1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.F1.getEditField().getMeasuredWidth();
                    dl8 dl8Var = this.F1;
                    if (f >= measuredWidth) {
                        String a0 = uo6.a0(null, null, 2131744341, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        dl8Var.e = a0;
                        dl8Var.f = format;
                        dl8Var.F2(z);
                    } else {
                        dl8Var.c2(uo6.a0(null, null, 2131744342, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    cn.h3(qk8Var, 1000L);
                    return;
                }
            }
            this.O2 = false;
            this.F1.setEnabled(true);
            boolean z3 = im8Var.f;
            dl8 dl8Var2 = this.F1;
            if (!z3) {
                dl8Var2.c2(uo6.M0(this.i1 ? 2131745812 : 2131745817, null), z);
                return;
            }
            long starsPrice = dl8Var2.getStarsPrice();
            dl8 dl8Var3 = this.F1;
            if (starsPrice <= 0) {
                dl8Var3.c2(uo6.M0(2131751928, null), z);
                return;
            }
            dl8Var3.c2(eib.h1(false, uo6.a0(null, null, 2131751927, uo6.E((int) starsPrice, ',')), this.F1.r7), z);
            nr2 nr2Var = this.F1.r7[0];
            if (nr2Var != null) {
                nr2Var.K = 0.9f;
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        nob nobVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.Z0;
        arrayList.clear();
        nvb nvbVar = this.n0;
        if (!nvbVar.Q0) {
            ArrayList arrayList2 = this.d1;
            int i = 0;
            ArrayList arrayList3 = this.a1;
            if (arrayList2 != null && (nobVar = nvbVar.R0) != null) {
                if (nobVar instanceof hob) {
                    arrayList3.clear();
                    ArrayList E = cq7.w1(this.g2).S1().E(this.f1);
                    String str = ((hob) nvbVar.R0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            tob tobVar = (tob) E.get(i2);
                            crb crbVar = tobVar.c;
                            if (crbVar != null && !crbVar.g && TextUtils.equals(crbVar.K0, str)) {
                                arrayList3.add(tobVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.d1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    qh7 f = nvbVar.R0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (nvbVar.R0 != null) {
                while (i < nvbVar.R0.i.size()) {
                    arrayList.add(((qh7) nvbVar.R0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = nvbVar.T0;
                if (peerStories == null || im3.n(peerStories.peer) != this.f1) {
                    x = this.w1.x(this.f1);
                    this.Y0 = x;
                    if (x == null) {
                        x = this.w1.y(this.f1);
                        this.Y0 = x;
                    }
                } else {
                    x = nvbVar.T0;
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
        } else if (!nvbVar.V0) {
            arrayList.add(nvbVar.W0);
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
            bl9 bl9Var = this.V2;
            if (i > 0) {
                cn.x1(bl9Var.getReactionsWindow().c);
                return true;
            }
            bl9Var.getReactionsWindow().d();
            return true;
        }
        ol8 ol8Var = this.N0;
        if (ol8Var != null) {
            ss5 ss5Var = ol8Var.c;
            if (ss5Var != null) {
                ss5Var.f(true);
                ol8Var.c = null;
            }
            ol8Var.b = null;
            ol8Var.invalidate();
            ol8Var.b(false);
        }
        ul8 ul8Var = this.o0;
        if (ul8Var.c0.w()) {
            ul8Var.c0.e(false);
            return true;
        }
        ss5 ss5Var2 = this.j0;
        if (ss5Var2 != null) {
            ss5Var2.f(true);
        }
        ss5 ss5Var3 = this.k0;
        if (ss5Var3 != null) {
            ss5Var3.f(true);
        }
        ts5 ts5Var = this.A2;
        if (ts5Var != null) {
            ts5Var.a();
        }
        em8 em8Var = this.X0;
        if (em8Var != null && em8Var.a) {
            em8Var.a();
            return true;
        }
        dl8 dl8Var = this.F1;
        if (dl8Var != null && dl8Var.b1()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
            boolean z = this.F1.g1;
            ef efVar = alertDialog$Builder.a;
            if (z) {
                efVar.V = uo6.M0(2131751318, null);
                efVar.X = uo6.M0(2131751319, null);
            } else {
                efVar.V = uo6.M0(2131751315, null);
                efVar.X = uo6.M0(2131751316, null);
            }
            alertDialog$Builder.j(uo6.M0(2131751317, null), new ok8(this, b));
            alertDialog$Builder.g(uo6.M0(2131751694, null), null);
            ((evb) this.u1).h(efVar);
            return true;
        }
        bl9 bl9Var2 = this.J1;
        if (bl9Var2 != null && bl9Var2.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
            this.J1.getReactionsWindow().d();
            return true;
        }
        dl8 dl8Var2 = this.F1;
        if (dl8Var2 != null && dl8Var2.Z0()) {
            int i2 = this.c2;
            dl8 dl8Var3 = this.F1;
            if (i2 > 0) {
                cn.x1(dl8Var3.getEmojiView());
                return true;
            }
            dl8Var3.R0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < cn.M(20.0f)) {
            if (ul8Var.getVisibility() != 0 || ul8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            ul8Var.D();
            this.K2 = false;
            this.G0.invalidate();
            return true;
        }
        dl8 dl8Var4 = this.F1;
        if (dl8Var4 != null) {
            long j = this.f1;
            TL_stories.StoryItem storyItem = this.s1.a;
            Editable editText = dl8Var4.getEditText();
            this.n0.getClass();
            nvb.N(j, storyItem, editText);
        }
        cn.x1(this.F1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        q22 q22Var;
        boolean z2;
        int i2;
        im8 im8Var = this.s1;
        TL_stories.StoryItem storyItem = im8Var.a;
        if (storyItem == null) {
            storyItem = im8Var.c;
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
            nvb nvbVar = this.n0;
            ll8 ll8Var = this.h0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.e2.setText(nvbVar.R0 == null ? uo6.M0(2131747692, null) : uo6.M0(2131747691, null));
                    this.e2.setTranslationX(cn.M(16.0f));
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
                        TLObject f2 = cq7.w1(this.g2).f2(storyItem.views.recent_viewers.get(i4).longValue());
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
                        q22Var = this.f2;
                        if (i6 >= i) {
                            break;
                        }
                        q22Var.b(i6, this.g2, null);
                        i6++;
                    }
                    q22Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        nr2 nr2Var = new nr2(R.drawable.mini_views_likes, 0);
                        nr2Var.y = -53704;
                        nr2Var.n = cn.M(0.2f);
                        spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        nr2 nr2Var2 = new nr2(R.drawable.mini_repost_story, 0);
                        nr2Var2.y = -14161823;
                        nr2Var2.n = cn.M(0.2f);
                        spannableStringBuilder.setSpan(nr2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.e2.setText(spannableStringBuilder);
                    q22 q22Var2 = this.f2;
                    if (i5 == 0) {
                        q22Var2.setVisibility(8);
                        this.e2.setTranslationX(cn.M(16.0f));
                    } else {
                        q22Var2.setVisibility(0);
                        this.e2.setTranslationX(cn.M(10.0f) + bs1.i(i5, 1, cn.M(20.0f), cn.M(24.0f) + cn.M(13.0f)));
                    }
                    this.j2.setVisibility(0);
                }
                ll8Var.getLayoutParams().width = cn.M(40.0f);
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
            jp jpVar = this.v0;
            if (jpVar == null || (i2 = storyViews.forwards_count) <= 0) {
                this.z0 = false;
            } else {
                jpVar.t(Integer.toString(i2), z && this.z0, true);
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
                io ioVar = this.x0;
                if (ioVar != null) {
                    ioVar.f(true, this.z0 ? 1.0f : 0.0f);
                }
            }
            TLRPC.Chat O0 = cq7.w1(this.g2).O0(Long.valueOf(-this.f1));
            if (!(this.i1 && (fh2.q(O0) || fh2.s0(O0))) && storyItem.views.views_count > 0) {
                this.e2.setText(nvbVar.R0 == null ? uo6.M0(2131747692, null) : uo6.M0(2131747691, null));
                this.e2.setTranslationX(cn.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new nr2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) cn.p0(storyItem.views.views_count, 0));
                this.e2.setText(spannableStringBuilder2);
            } else {
                this.e2.setText("");
            }
            ll8Var.getLayoutParams().width = (int) (cn.M(40.0f) + (this.y0 ? this.u0.d + cn.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin = cn.M(40.0f) + ll8Var.getLayoutParams().width;
            ll8 ll8Var2 = this.t0;
            if (ll8Var2 != null) {
                ll8Var2.getLayoutParams().width = (int) (cn.M(40.0f) + (this.z0 ? this.v0.d + cn.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin += ll8Var2.getLayoutParams().width;
                ll8Var2.requestLayout();
            }
            this.A1.requestLayout();
            ll8Var.requestLayout();
            this.f2.setVisibility(8);
            this.j2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = im8Var.a;
            ol8 ol8Var = this.N0;
            if (storyItem2 == null) {
                ol8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < ol8Var.getChildCount(); i8++) {
                if (ol8Var.getChildAt(i8) instanceof ctb) {
                    ((ctb) ol8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.m2 == null) {
            d71 d71Var = new d71(this, getContext(), this.f0);
            this.m2 = d71Var;
            d71Var.g3 = new hl8(this);
            d71Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            d71 d71Var2 = this.m2;
            d71Var2.a1 = true;
            d71Var2.v0();
            d71 d71Var3 = this.m2;
            d71Var3.b1 = new il8(this);
            d71Var3.i0().setText(this.F1.getFieldText());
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
        throw new UnsupportedOperationException("Method not decompiled: jm8.d1():void");
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cn6 cn6Var;
        int i3 = v28.E5;
        nvb nvbVar = this.n0;
        boolean z = false;
        if (i == i3 || (i == v28.G5 && nvbVar.R0 == objArr[0])) {
            fm8 fm8Var = this.u1;
            if (fm8Var == null || !((evb) fm8Var).d.K0) {
                if (this.o1) {
                    b1();
                    if (this.e1 == 0) {
                        if (this.i2) {
                            return;
                        }
                        this.i2 = true;
                        ((evb) this.u1).j();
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
                TL_stories.PeerStories peerStories = nvbVar.T0;
                if (peerStories != null) {
                    this.w1.U(peerStories, true);
                } else {
                    long j = this.f1;
                    if (j != 0) {
                        uob uobVar = this.w1;
                        TL_stories.PeerStories x = uobVar.x(j);
                        if (x == null) {
                            x = uobVar.y(j);
                            z = true;
                        }
                        uobVar.U(x, z);
                    }
                }
                c8 c8Var = this.W0;
                if (c8Var != null) {
                    c8Var.animate().alpha((this.w1.L(this.f1) && this.s1.e && !xwa.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == v28.s3) {
            W0(false);
            return;
        }
        if (i == v28.r4) {
            this.o0.e0.invalidate();
            return;
        }
        if (i == v28.M5) {
            b0(true);
            return;
        }
        if (i == v28.e3) {
            zz n = cq7.w1(this.g2).S1().n();
            if (n == null || !n.a(this.g2, 1) || this.u1 == null) {
                return;
            }
            lx0 lx0Var = new lx0(this, (byte) 9);
            Context X = cn.X(getContext());
            if (X == null) {
                X = LaunchActivity.N1;
            }
            ((evb) this.u1).h(new ph6(n.b(), this.g2, null, X, lx0Var));
            return;
        }
        if (i == v28.o3) {
            TL_account.RequirementToContact T2 = cq7.w1(this.g2).T2(this.f1);
            boolean z2 = this.f1 >= 0 && !yuc.h(this.g2).p() && (T2 instanceof TL_account.requirementToContactPremium);
            if (this.j1 == z2 && this.l1 == im3.j(T2)) {
                return;
            }
            this.j1 = z2;
            this.l1 = im3.j(T2);
            W0(false);
            b0(true);
            return;
        }
        if (i == v28.V) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.f1 == (-((TLRPC.ChatFull) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != v28.H2) {
            if (i == v28.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (nvbVar == null || (cn6Var = nvbVar.E0) == null || cn6Var.j() != longValue) {
            return;
        }
        W0(false);
        dl8 dl8Var = this.F1;
        if (dl8Var != null) {
            dl8Var.R(true);
            this.F1.P2(true);
            b0(true);
        }
        yk8 yk8Var = this.p0;
        if (yk8Var != null) {
            cn6 cn6Var2 = yk8Var.T;
            if (yk8Var.L != (cn6Var2 != null ? cn6Var2.m() : 0L)) {
                yk8Var.e.O(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rz1 rz1Var;
        Canvas canvas2;
        jp jpVar;
        jp jpVar2;
        d1();
        if (this.h1 && (jpVar2 = this.u0) != null) {
            jpVar2.setBounds(0, 0, getMeasuredWidth(), cn.M(40.0f));
        }
        if (this.h1 && (jpVar = this.v0) != null) {
            jpVar.setBounds(0, 0, getMeasuredWidth(), cn.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.Y2;
        LinearLayout linearLayout = this.s0;
        ll8 ll8Var = this.h0;
        if (z) {
            float measuredWidth = (ll8Var.getMeasuredWidth() / 2.0f) + ll8Var.getX() + linearLayout.getX();
            float measuredHeight = (ll8Var.getMeasuredHeight() / 2.0f) + ll8Var.getY() + linearLayout.getY();
            int M = cn.M(24.0f);
            float f = M / 2.0f;
            float V1 = cn.V1(this.a3, measuredWidth - f, k93.g.getInterpolation(this.Z2));
            float V12 = cn.V1(this.b3, measuredHeight - f, this.Z2);
            int Y1 = cn.Y1(this.Z2, this.c3, M);
            if (this.T2) {
                rn rnVar = this.S2;
                if (rnVar != null) {
                    float f2 = Y1;
                    rnVar.setBounds((int) V1, (int) V12, (int) (V1 + f2), (int) (V12 + f2));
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
            float measuredWidth2 = (ll8Var.getMeasuredWidth() / 2.0f) + ll8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (ll8Var.getMeasuredHeight() / 2.0f) + ll8Var.getY() + linearLayout.getY();
            int M2 = cn.M(120.0f);
            if (this.T2) {
                tn tnVar = this.Q2;
                if (tnVar != null) {
                    float f4 = M2 / 2.0f;
                    tnVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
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
        dl8 dl8Var = this.F1;
        if (dl8Var != null) {
            rz1 rz1Var2 = dl8Var.q2;
            rz1 rz1Var3 = dl8Var.r2;
            if (dl8Var.getAlpha() == 0.0f || (rz1Var = dl8Var.i1) == null || rz1Var.getParent() == null || dl8Var.i1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(dl8Var.i1.getX() + rz1Var2.getX() + rz1Var3.getX() + dl8Var.getX(), dl8Var.i1.getY() + rz1Var2.getY() + rz1Var3.getY() + dl8Var.getY());
            if (dl8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, dl8Var.getMeasuredWidth(), dl8Var.getMeasuredHeight(), (int) (dl8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            dl8Var.i1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jb5 jb5Var;
        float M;
        if (view == this.H2) {
            canvas.save();
            canvas.clipRect(0.0f, this.H2.getY(), getMeasuredWidth(), this.H2.getY() + this.H2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        dl8 dl8Var = this.F1;
        Paint paint = this.R1;
        ll8 ll8Var = this.h0;
        hm8 hm8Var = this.b1;
        if (view == dl8Var) {
            float f = this.U1;
            im8 im8Var = this.s1;
            if (f > 0.0f && !im8Var.f) {
                hm8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), hm8Var.l);
            }
            RectF rectF = hm8Var.h;
            RectF rectF2 = hm8Var.i;
            RectF rectF3 = hm8Var.j;
            rectF.set(this.F1.getX(), this.F1.getY() + this.F1.getAnimatedTop() + cn.M(1.33f), this.F1.getX() + this.F1.getMeasuredWidth(), this.F1.getY() + this.F1.getMeasuredHeight());
            float M2 = cn.M(40.0f);
            if (im8Var.f) {
                M = cn.M(46.0f);
                M2 = cn.M(46.0f);
                ex7 ex7Var = this.E1;
                if (ex7Var != null && ex7Var.getVisibility() == 0) {
                    M2 += cn.M(46.0f);
                }
            } else {
                if (this.w2) {
                    M2 += cn.M(46.0f);
                }
                if (this.x2 && this.h1) {
                    M2 += cn.M(46.0f);
                }
                if (ll8Var != null && ll8Var.getVisibility() == 0) {
                    M2 = (M2 - cn.M(40.0f)) + ll8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(cn.M(10.0f) + M, ((this.F1.getY() + this.F1.getMeasuredHeight()) - cn.M(5.0f)) - cn.M(38.0f), (getMeasuredWidth() - cn.M(10.0f)) - M2, (this.F1.getY() + this.F1.getMeasuredHeight()) - cn.M(5.0f));
            this.F1.setTranslationX((1.0f - this.U1) * M);
            this.F1.getEditField().setTranslationY(pl4.z(1.0f, this.U1, -cn.M(2.0f), this.F1.getMeasuredHeight() > cn.M(50.0f) ? ((1.0f - this.U1) * (this.F1.getMeasuredHeight() - cn.M(50.0f))) + 0.0f : 0.0f));
            float M3 = cn.M(50.0f) / 2.0f;
            cn.Z1(this.U1, rectF2, hm8Var.h, rectF3);
            ho0 ho0Var = this.P1;
            if (ho0Var != null) {
                ho0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                ho0Var.s(M3);
                ho0Var.setAlpha((int) ((1.0f - this.H3) * (1.0f - this.V1) * 255.0f * getHideInterfaceAlpha()));
                ho0Var.draw(canvas);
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
            if (dl8Var != null && dl8Var.a1(view)) {
                float M4 = cn.M(30.0f);
                RectF rectF4 = hm8Var.k;
                RectF rectF5 = hm8Var.k;
                rectF4.set(0.0f, view.getY() + cn.M(1.0f), getWidth(), cn.M(20.0f) + getHeight());
                this.E3.rewind();
                this.E3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.E3);
                ho0 ho0Var2 = this.Q1;
                if (ho0Var2 != null) {
                    ho0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    ho0Var2.t(M4, M4, M4, M4);
                    ho0Var2.setAlpha(v28.d4);
                    ho0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.J1 || this.F1 == null) {
                if (view == this.V2) {
                    view.setTranslationY((this.s0.getY() + (ll8Var.getY() + (-(r2.getMeasuredHeight() - this.V2.getPaddingBottom())))) - cn.M(18.0f));
                } else {
                    ql8 ql8Var = this.G0;
                    if (view == ql8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (jb5Var = this.k3) != null && !jb5Var.r) {
                        RecordingCanvas j2 = jb5Var.j(getMeasuredWidth(), getMeasuredHeight());
                        j2.drawColor(mr2.f(0.2f, -16777216, -1));
                        j2.translate(ql8Var.getX(), ql8Var.getY());
                        view.draw(j2);
                        jb5Var.k();
                    }
                }
            } else {
                view.setTranslationY(((this.F1.getY() + this.F1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - cn.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.B1 != null || getContext() == null) {
            return;
        }
        tr2 tr2Var = new tr2(getContext(), this.l3);
        this.B1 = tr2Var;
        tr2Var.setOnClickListener(new rk8(this, (byte) 5));
        addView(this.B1, eff.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        ab3 ab3Var = this.f0;
        dl8 dl8Var = new dl8(this, cn.X(getContext()), this, new kx0(ab3Var, (byte) 4));
        this.F1 = dl8Var;
        r04 editField = dl8Var.getEditField();
        editField.getClass();
        j04 j04Var = new j04(editField, (byte) 0);
        editField.x0 = j04Var;
        j04Var.q(true);
        editField.x0.u(editField.B0);
        editField.x0.w(editField.getPaint().getTextSize());
        j04 j04Var2 = new j04(editField, (byte) 1);
        editField.y0 = j04Var2;
        j04Var2.b = 5;
        j04Var2.u(editField.B0);
        editField.y0.w(editField.getPaint().getTextSize());
        this.F1.getEditField().setScaleX(0.0f);
        this.F1.setOverrideKeyboardAnimation(true);
        this.F1.setClipChildren(false);
        this.F1.setDelegate(new el8(this));
        setDelegate(this.F1);
        dl8 dl8Var2 = this.F1;
        dl8Var2.l6 = false;
        dl8Var2.m6 = true;
        if (this.s1.f) {
            dl8Var2.M1(false, false, false);
        } else {
            dl8Var2.M1(true, true, false);
        }
        this.F1.updateColors();
        dl8 dl8Var3 = this.F1;
        dl8Var3.n6 = true;
        addView(dl8Var3, eff.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.r3 != null) {
            this.F1.P2(false);
        }
        this.F1.y3 = this.d2;
        u50 u50Var = this.q2;
        ((ArrayList) u50Var.g).add(this.G0);
        ((ArrayList) u50Var.g).add(this);
        if (this.E0) {
            this.F1.p1();
        }
        b0(false);
        if (u0()) {
            this.F1.setVisibility(8);
        }
        z22 z22Var = new z22(getContext(), ab3Var, this.l3, this.j3);
        this.G1 = z22Var;
        z22Var.setOnClickListener(new ok8(this, (byte) 2));
        addView(this.G1, eff.e(57, v28.W4, 85));
        this.G1.setVisibility(8);
        this.F1.setSideButtonsForAttach(this.G1);
        this.m0 = getChildCount();
    }

    public final void g0() {
        if (this.N1 != null) {
            return;
        }
        drb drbVar = new drb(getContext(), this.f0);
        this.N1 = drbVar;
        drbVar.setOnClickListener(new rk8(this, (byte) 7));
        this.N1.setAlpha(0.0f);
        this.N1.setVisibility(8);
        addView(this.N1, eff.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        ql8 ql8Var = this.G0;
        Bitmap createBitmap = Bitmap.createBitmap(ql8Var.getWidth(), ql8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.n1;
    }

    public uob getStoriesController() {
        return cq7.w1(this.g2).S1();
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
        ex7 ex7Var = new ex7(getContext(), this.l3);
        this.E1 = ex7Var;
        ex7Var.setOnClickListener(new rk8(this, (byte) 9));
        ex7 ex7Var2 = this.E1;
        cn6 cn6Var = cn6.Q;
        boolean z = true;
        ex7Var2.b(cn6Var != null && cn6Var.r(), false);
        ex7 ex7Var3 = this.E1;
        cn6 cn6Var2 = cn6.Q;
        if (cn6Var2 != null && !cn6Var2.J) {
            z = false;
        }
        ex7Var3.a(z, false);
        addView(this.E1, eff.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.D1 != null || getContext() == null) {
            return;
        }
        this.C1 = new ta8(getContext(), this.g2);
        ua8 ua8Var = new ua8(getContext(), this.C1, this.l3);
        this.D1 = ua8Var;
        ua8Var.setOnClickListener(new rk8(this, (byte) 10));
        this.D1.setOnLongClickListener(new tk8(this, (byte) 1));
        addView(this.D1, eff.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.C1, eff.d(v28.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        this.L1.setText(uo6.M0(this.i1 ? 2131744115 : 2131743943, null));
        TextView textView2 = new TextView(getContext());
        this.M1 = textView2;
        textView2.setTextColor(-1);
        this.M1.setTextSize(1, 12.0f);
        TextView textView3 = this.M1;
        int M = cn.M(40.0f);
        textView3.setBackground(d7c.h0(M, M, M, M, 452984831, 855638015, 855638015));
        this.M1.setGravity(17);
        slf.a(this.M1);
        this.M1.setText(uo6.M0(2131743942, null));
        this.M1.setPadding(cn.M(7.0f), 0, cn.M(7.0f), 0);
        this.K1.addView(imageView, eff.t(22, 22, 16, 12, 1, 4, 0));
        this.K1.addView(this.L1, eff.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.K1.addView(this.M1, eff.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.F1.addView(this.K1, eff.d(-1, -1.0f, v28.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.F2 != null) {
            return;
        }
        ac acVar = new ac(getContext(), (byte) 29);
        this.F2 = acVar;
        acVar.setTextSize(1, 14.0f);
        this.F2.setTextColor(mr2.f(0.5f, -16777216, -1));
        this.F2.setGravity(19);
        this.F2.setText(uo6.M0(2131743941, null));
        addView(this.F2, eff.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.A1 != null) {
            return;
        }
        ll8 ll8Var = new ll8(this, getContext(), (byte) 0);
        this.A1 = ll8Var;
        ll8Var.setClickable(true);
        addView(this.A1, eff.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        cb1 cb1Var = new cb1(this, getContext());
        this.j2 = cb1Var;
        cb1Var.setOnClickListener(new rk8(this, (byte) 8));
        this.A1.addView(this.j2, eff.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        q22 q22Var = new q22((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.f2 = q22Var;
        q22Var.setAvatarsTextSize(cn.M(18.0f));
        this.A1.addView(this.f2, eff.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.e2 = textView;
        textView.setTextSize(1, 14.0f);
        this.e2.setTextColor(-1);
        this.A1.addView(this.e2, eff.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.b1.s);
        cb1 cb1Var2 = this.j2;
        int M = cn.M(15.0f);
        int p = mr2.p(-1, v28.E1);
        cb1Var2.setBackground(d7c.h0(M, M, M, M, 0, p, p));
        imageView.setBackground(d7c.L(mr2.p(-1, v28.E1), -cn.M(2.0f), -cn.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.s1.f) {
            return;
        }
        boolean p = yuc.h(this.g2).p();
        ab3 ab3Var = this.f0;
        if (p) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, uo6.M0(2131744340, null), false, ab3Var).setOnClickListener(new rk8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(mr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        zk8 zk8Var = new zk8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, uo6.M0(2131744340, null), false, ab3Var);
        c.setOnClickListener(new rk8(this, (byte) 13));
        c.setIcon(zk8Var);
    }

    public final void n0() {
        if (this.E2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(uo6.M0(2131743903, null));
        int i = d7c.A6;
        ab3 ab3Var = this.f0;
        f8c.X(textView, i, ab3Var);
        TextView textView2 = new TextView(getContext());
        slf.a(textView2);
        textView2.setText(uo6.M0(2131754183, null));
        int i2 = d7c.Bi;
        f8c.X(textView2, i2, ab3Var);
        textView2.setPadding(cn.M(16.0f), cn.M(12.0f), cn.M(16.0f), cn.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(cn.o());
        textView2.setTextSize(1, 15.0f);
        int M = cn.M(8.0f);
        int i3 = d7c.xi;
        int u0 = d7c.u0(i3, ab3Var);
        int p = mr2.p(d7c.u0(i2, ab3Var), 30);
        k3a h0 = d7c.h0(M, M, M, M, u0, p, p);
        b8c M2 = f8c.M(i3);
        b8c g = f8c.g(i2, 30);
        textView2.setBackground(h0);
        f8c.j(textView2, h0, M2, g, ab3Var);
        textView2.setOnClickListener(new rk8(this, (byte) 6));
        linearLayout.addView(textView, eff.o(-1, -2));
        linearLayout.addView(textView2, eff.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, eff.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.G0.addView(frameLayout);
        this.E2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = uo6.M0(u0() ? 2131751487 : 2131751410, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(u0() ? 2131751488 : 2131751411, null);
        alertDialog$Builder.j(uo6.M0(2131751521, null), new ok8(this, b));
        alertDialog$Builder.g(uo6.M0(2131752532, null), new qe8((byte) 7));
        ((evb) this.u1).h(efVar);
        efVar.i();
    }

    @Override // j5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0 = true;
        this.I0.H();
        this.K0.H();
        this.J0.H();
        this.P2.H();
        this.R2.H();
        dl8 dl8Var = this.F1;
        if (dl8Var != null) {
            dl8Var.p1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i >= arrayList.size()) {
                v28.f(this.g2).b(this, v28.V);
                v28.f(this.g2).b(this, v28.H2);
                v28.f(this.g2).b(this, v28.E5);
                v28.f(this.g2).b(this, v28.s3);
                v28.f(this.g2).b(this, v28.G5);
                v28.f(this.g2).b(this, v28.M5);
                v28.f(this.g2).b(this, v28.e3);
                v28.f(this.g2).b(this, v28.o3);
                v28.f(this.g2).b(this, v28.E);
                v28.e().b(this, v28.r4);
                return;
            }
            ((kk9) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // j5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0 = false;
        this.I0.J();
        this.K0.J();
        this.J0.J();
        this.P2.J();
        this.R2.J();
        dl8 dl8Var = this.F1;
        if (dl8Var != null) {
            dl8Var.o1();
        }
        rn rnVar = this.S2;
        if (rnVar != null) {
            rnVar.o(this);
            this.S2 = null;
        }
        tn tnVar = this.Q2;
        if (tnVar != null) {
            tnVar.d(this);
            this.Q2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i >= arrayList.size()) {
                v28.f(this.g2).n(this, v28.V);
                v28.f(this.g2).n(this, v28.H2);
                v28.f(this.g2).n(this, v28.E5);
                v28.f(this.g2).n(this, v28.s3);
                v28.f(this.g2).n(this, v28.G5);
                v28.f(this.g2).n(this, v28.M5);
                v28.f(this.g2).n(this, v28.e3);
                v28.f(this.g2).n(this, v28.o3);
                v28.f(this.g2).n(this, v28.E);
                v28.e().n(this, v28.r4);
                return;
            }
            ((kk9) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // j5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b1.d.setBounds(0, 0, getMeasuredWidth(), cn.M(72.0f));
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
        bl9 bl9Var;
        fl8 fl8Var;
        nvb nvbVar = this.n0;
        if (nvbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = cn.m;
        }
        byte b = 0;
        if (this.o1 && this.D2 == null) {
            this.c2 = ((evb) this.u1).d.t0;
        } else {
            this.c2 = 0;
        }
        int size = nvbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.c2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.c2 < cn.M(20.0f)) {
            this.c2 = 0;
        }
        int i3 = this.c2;
        bl9 bl9Var2 = this.V2;
        if (bl9Var2 == null || bl9Var2.getReactionsWindow() == null || this.V2.getReactionsWindow().r) {
            dl8 dl8Var = this.F1;
            if (dl8Var != null && (dl8Var.Z0() || this.F1.c4)) {
                int measuredHeight = this.F1.getEmojiView().getMeasuredHeight();
                dl8 dl8Var2 = this.F1;
                if (measuredHeight == 0) {
                    i3 = dl8Var2.getEmojiPadding();
                } else if (dl8Var2.r4) {
                    dl8Var2.S();
                    i3 = this.F1.getStickersExpandedHeight();
                } else {
                    i3 = dl8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.V2.getReactionsWindow().c.animate().translationY(-this.c2).setDuration(250L).setInterpolator(kb.w).start();
            i3 = 0;
        }
        boolean z2 = this.Z1;
        int i4 = this.S1;
        gm8 gm8Var = this.S0;
        byte b2 = 1;
        if (i4 != i3) {
            this.Z1 = false;
            im8 im8Var = this.s1;
            if (i3 <= 0 || !this.o1) {
                f = 8.0f;
                dl8 dl8Var3 = this.F1;
                if (dl8Var3 != null) {
                    nvb.N(this.f1, im8Var.a, dl8Var3.getEditText());
                }
            } else {
                this.Z1 = true;
                this.M2 = false;
                this.X1 = i3;
                if (this.J1 == null) {
                    f = 8.0f;
                    bl9 bl9Var3 = new bl9(1, this.g2, new kx0(this.f0, (byte) 6), getContext(), LaunchActivity.R());
                    this.J1 = bl9Var3;
                    bl9Var3.setHint(uo6.M0(this.i1 ? 2131744116 : 2131743953, null));
                    bl9 bl9Var4 = this.J1;
                    bl9Var4.R0 = true;
                    addView(bl9Var4, this.m0, eff.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.J1.setDelegate(new nl8(this));
                    this.J1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.J1.setFragment(LaunchActivity.R());
                this.J1.setHint(uo6.M0(this.i1 ? 2131744116 : 2131743953, null));
                ll9 ll9Var = ll9.B;
                if (ll9Var != null) {
                    ll9Var.l = true;
                }
                ll9 ll9Var2 = ll9.C;
                if (ll9Var2 != null) {
                    ll9Var2.l = true;
                }
            }
            dl8 dl8Var4 = this.F1;
            if (dl8Var4 != null) {
                dl8Var4.h2(im8Var.f && !p0(true) && this.Z1, true);
            }
            if (this.Z1 && (fl8Var = this.H2) != null) {
                fl8Var.setVisibility(0);
            }
            if (!this.Z1 && (bl9Var = this.J1) != null) {
                bl9Var.k();
            }
            gm8Var.setEnabled(!this.Z1);
            if (this.F1 != null) {
                cn.X3(null, !this.Z1, 0.1f, true, true);
            }
            if (this.o1 && this.Z1) {
                nvb nvbVar2 = ((evb) this.u1).d;
                if (!nvbVar2.y) {
                    nvbVar2.y = true;
                    nvbVar2.U();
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
            ofFloat.addUpdateListener(new uk8(this, b));
            this.T1.addListener(new bl8(this, b2));
            boolean z3 = this.Z1;
            ValueAnimator valueAnimator2 = this.T1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.T1.setInterpolator(kb.w);
                nvbVar.i();
            } else {
                valueAnimator2.setDuration(500L);
                this.T1.setInterpolator(k93.h);
            }
            this.T1.start();
            boolean z4 = this.Z1;
            if (z4 != z2) {
                if (z4) {
                    fr frVar = this.t1;
                    Canvas canvas = (Canvas) frVar.b;
                    Bitmap bitmap = (Bitmap) frVar.c;
                    q0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (cn.B(cn.K0(bitmap)) < 0.15f) {
                        canvas.drawColor(mr2.p(-1, v28.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (im8Var.f) {
                        ss5 ss5Var = this.H1;
                        if (ss5Var != null) {
                            if (!ss5Var.c0) {
                                removeView(ss5Var);
                            }
                        }
                        if (!p0(true) && cq7.g1().getInt("taptostoryhighlighthint", 0) < 3) {
                            cq7.g1().edit().putInt("taptostoryhighlighthint", cq7.g1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            ss5 ss5Var2 = new ss5(getContext(), 3);
                            this.H1 = ss5Var2;
                            ss5Var2.v(uo6.M0(2131748452, null));
                            this.H1.setPadding(cn.M(f), 0, cn.M(f), 0);
                            ss5 ss5Var3 = this.H1;
                            ss5Var3.O = Layout.Alignment.ALIGN_OPPOSITE;
                            ss5Var3.u0 = new vk8(this, ss5Var2, b);
                            addView(ss5Var3, eff.e(-1, 100, 87));
                            this.H1.y();
                            d1();
                        }
                    }
                } else {
                    dl8 dl8Var5 = this.F1;
                    if (dl8Var5 != null) {
                        dl8Var5.getEditField().clearFocus();
                    }
                    ss5 ss5Var4 = this.H1;
                    if (ss5Var4 != null) {
                        ss5Var4.f(true);
                    }
                }
                this.Y1 = true;
            } else {
                this.Y1 = false;
            }
        } else {
            f = 8.0f;
        }
        dl8 dl8Var6 = this.F1;
        if (dl8Var6 != null && dl8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.F1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        ql8 ql8Var = this.G0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ql8Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > cn.M(64.0f);
        this.b2 = z5;
        int M2 = (size - ((z5 ? cn.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.b2) {
            this.o2 = (((-M2) + size) - size2) - cn.M(64.0f);
        } else {
            this.o2 = ((-M2) + size) - size2;
        }
        if (this.b2 != this.a2) {
            ql8Var.setLayoutParams(layoutParams2);
        }
        ll8 ll8Var = this.A1;
        if (ll8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ll8Var.getLayoutParams();
            if (this.b2) {
                layoutParams3.topMargin = cn.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - cn.M(48.0f);
            }
        }
        ac acVar = this.F2;
        if (acVar != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) acVar.getLayoutParams();
            boolean z6 = this.b2;
            ac acVar2 = this.F2;
            if (z6) {
                c = 0;
                acVar2.setTextColor(mr2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = cn.M(12.0f) + M2 + size2;
                sVar = this.n2;
                if (sVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) sVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = hd9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = cn.M(64.0f) + i3;
                    }
                }
                z = this.b2;
                ul8 ul8Var = this.o0;
                LinearLayout linearLayout = this.s0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - cn.M(12.0f)) - cn.M(40.0f);
                    int M3 = this.g1 ? cn.M(40.0f) : cn.M(56.0f);
                    ((FrameLayout.LayoutParams) ul8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.a2 != this.b2) {
                        ul8Var.setLayoutParams((FrameLayout.LayoutParams) ul8Var.getLayoutParams());
                    }
                    ul8Var.x0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = cn.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) ul8Var.getLayoutParams()).bottomMargin = cn.M(f);
                    if (this.a2 != this.b2) {
                        ul8Var.setLayoutParams((FrameLayout.LayoutParams) ul8Var.getLayoutParams());
                    }
                    ul8Var.x0 = cn.M(f);
                }
                this.z2 = true;
                M = cn.M(48.0f);
                if (this.g0.getVisibility() == 0) {
                    M += cn.M(60.0f);
                }
                if (this.c0.getVisibility() == 0) {
                    M += cn.M(40.0f);
                }
                ai0 ai0Var = gm8Var.b;
                TextView[] textViewArr = gm8Var.c;
                layoutParams = (FrameLayout.LayoutParams) ai0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    gm8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.a2 = this.b2;
            }
            acVar2.setTextColor(mr2.p(-1, v28.U2));
            layoutParams4.topMargin = ((M2 + size2) - cn.M(12.0f)) - cn.M(40.0f);
        }
        c = 0;
        sVar = this.n2;
        if (sVar != null) {
        }
        z = this.b2;
        ul8 ul8Var2 = this.o0;
        LinearLayout linearLayout2 = this.s0;
        if (z) {
        }
        this.z2 = true;
        M = cn.M(48.0f);
        if (this.g0.getVisibility() == 0) {
        }
        if (this.c0.getVisibility() == 0) {
        }
        ai0 ai0Var2 = gm8Var.b;
        TextView[] textViewArr2 = gm8Var.c;
        layoutParams = (FrameLayout.LayoutParams) ai0Var2.getLayoutParams();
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
        cn6 cn6Var;
        TLRPC.Peer l;
        long e = yuc.h(this.g2).e();
        long j = this.f1;
        nvb nvbVar = this.n0;
        if (j >= 0) {
            if (nvbVar == null || (cn6Var = nvbVar.E0) == null || !cn6Var.o()) {
                return false;
            }
            return !z || (l = nvbVar.E0.l()) == null || this.f1 == im3.n(l) || im3.n(l) == e || this.f1 == e;
        }
        cn6 cn6Var2 = nvbVar.E0;
        if (cn6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = cn6Var2.l();
        TLRPC.Chat O0 = cq7.w1(this.g2).O0(Long.valueOf(-this.f1));
        if (nvbVar.E0.o() || fh2.w(14, O0)) {
            return l2 == null || this.f1 == im3.n(l2) || im3.n(l2) == yuc.h(this.g2).e();
        }
        return false;
    }

    public final void q0(Canvas canvas, int i, int i2) {
        u50 u50Var = this.q2;
        if (((iz) u50Var.e) != null) {
            if (((SurfaceView) u50Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    cn.A0((SurfaceView) u50Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) u50Var.f;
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
        ql8 ql8Var = this.G0;
        canvas.scale(i / ql8Var.getMeasuredWidth(), i2 / ql8Var.getMeasuredHeight());
        this.I0.g(canvas);
        canvas.restore();
    }

    public final void r0(wsb wsbVar, TL_stories.StoryItem storyItem) {
        fm8 fm8Var = this.u1;
        ysb ysbVar = new ysb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.f0);
        ysbVar.N0(wsbVar);
        eu1 eu1Var = ysbVar.k1;
        if (eu1Var != null) {
            for (View view : eu1Var.getViewPages()) {
                if (view instanceof ssb) {
                    ((ssb) view).f(false);
                }
            }
        }
        ysbVar.H0(true);
        ysbVar.M1 = new nk8((Object) this, (Object) storyItem, (byte) 1);
        ((evb) fm8Var).h(ysbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.J1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        ss5 ss5Var;
        u50 u50Var;
        iz izVar;
        if (viewGroup != null) {
            ss5 ss5Var2 = this.j0;
            if ((ss5Var2 == null || !ss5Var2.c0) && ((ss5Var = this.k0) == null || !ss5Var.c0)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        ul8 ul8Var = this.o0;
                        if (childAt == ul8Var) {
                            Rect rect = cn.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                xpb xpbVar = ul8Var.e0;
                                if (xpbVar.x == 1.0f && !ul8Var.v0) {
                                    if (top > xpbVar.getTranslationY() + (ul8Var.u0.getTop() - ul8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = cn.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.G0 || (u50Var = this.q2) == null || (izVar = (iz) u50Var.e) == null || !s0(izVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            ol8 ol8Var = this.N0;
                            if (childAt == ol8Var && ol8Var.b == null && (f < cn.M(60.0f) || f > viewGroup.getMeasuredWidth() - cn.M(60.0f))) {
                                Matrix matrix = ol8Var.e;
                                float[] fArr = ol8Var.f;
                                for (int i2 = 0; i2 < ol8Var.getChildCount(); i2++) {
                                    View childAt2 = ol8Var.getChildAt(i2);
                                    if (childAt2 != ol8Var.d && (childAt2 instanceof ctb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                yk8 yk8Var = this.p0;
                                if (childAt == yk8Var) {
                                    t7c t7cVar = yk8Var.f;
                                    ew ewVar = yk8Var.c;
                                    t7c t7cVar2 = yk8Var.f;
                                    t7cVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - yk8Var.getX()) - t7cVar2.getX()), (int) ((f2 - yk8Var.getY()) - t7cVar2.getY()))) {
                                        if (yk8Var.j0) {
                                            continue;
                                        } else if (!this.Z1) {
                                            if (f2 <= yk8Var.r() + yk8Var.getY() && ewVar.H(f, (f2 - yk8Var.getY()) - ewVar.getY()) == null) {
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
                                            dl8 dl8Var = this.F1;
                                            if (dl8Var != null && childAt == dl8Var.getRecordCircle()) {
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
        this.w1 = cq7.w1(i).j0;
        this.O0.b = i;
        bl9 bl9Var = this.J1;
        if (bl9Var != null) {
            bl9Var.setCurrentAccount(i);
            this.J1.m(null, null, true);
        }
        bl9 bl9Var2 = this.V2;
        if (bl9Var2 != null) {
            bl9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(fm8 fm8Var) {
        this.u1 = fm8Var;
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
                vj7 vj7Var = this.z3;
                if (z) {
                    cn.r(vj7Var);
                    cn.h3(vj7Var, 250L);
                } else {
                    cn.r(vj7Var);
                    nvb nvbVar = ((evb) this.u1).d;
                    nvbVar.o1 = true;
                    nvbVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.v1 != z) {
            this.v1 = z;
            in inVar = this.I0;
            if (z) {
                inVar.w0();
                inVar.x0 = false;
            } else {
                inVar.v0(false);
                inVar.x0 = true;
            }
            this.B0 = 0L;
            this.G0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        ql8 ql8Var = this.G0;
        float x2 = view.getX() + ql8Var.getX() + x;
        float y = view.getY() + ql8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        nob nobVar;
        nvb nvbVar = this.n0;
        return (nvbVar == null || (nobVar = nvbVar.R0) == null || nobVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        TLRPC.User b2;
        return u0() && (b2 = cq7.w1(this.g2).b2(Long.valueOf(this.n0.R0.d))) != null && b2.bot && b2.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.H3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-cn.M(8.0f)) * this.H3;
        gm8 gm8Var = this.S0;
        gm8Var.setTranslationY(f);
        gm8Var.setAlpha(1.0f - this.H3);
        float f2 = (-cn.M(8.0f)) * this.H3;
        ImageView imageView = this.a0;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.H3);
        float f3 = (-cn.M(8.0f)) * this.H3;
        ImageView imageView2 = this.b0;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.H3);
        float f4 = (-cn.M(8.0f)) * this.H3;
        b6 b6Var = this.c0;
        b6Var.setTranslationY(f4);
        b6Var.setAlpha((1.0f - this.H3) * this.I2);
        ll8 ll8Var = this.A1;
        if (ll8Var != null) {
            ll8Var.setTranslationY(cn.M(8.0f) * this.H3);
            this.A1.setAlpha(1.0f - this.H3);
        }
        zsb zsbVar = this.g0;
        if (zsbVar != null) {
            zsbVar.setTranslationY((-cn.M(8.0f)) * this.H3);
            zsbVar.setAlpha(1.0f - this.H3);
        }
        this.o0.setAlpha(1.0f - this.H3);
        fm8 fm8Var = this.u1;
        float f5 = fm8Var == null ? 0.0f : ((evb) fm8Var).d.Z;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        ll8 ll8Var2 = this.h0;
        if (ll8Var2 != null) {
            ll8Var2.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.r0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ll8 ll8Var3 = this.t0;
        if (ll8Var3 != null) {
            ll8Var3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        dl8 dl8Var = this.F1;
        if (dl8Var != null) {
            dl8Var.setAlpha(1.0f - this.H3);
            invalidate();
        }
        this.G0.invalidate();
    }

    public final void y0(pl9 pl9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        im8 im8Var = this.s1;
        TL_stories.StoryItem storyItem = im8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && pl9Var == null) {
            V();
            this.w1.i0(this.f1, im8Var.a, null);
        } else if (pl9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(this.g2).r.get("❤");
            if (tL_availableReaction != null) {
                this.T2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = ll9.a();
                tz5 b = tz5.b(document);
                ImageReceiver imageReceiver = this.P2;
                imageReceiver.c0(b, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.U2 = true;
                this.w1.i0(this.f1, im8Var.a, pl9.c(tL_availableReaction));
            }
        } else {
            V();
            this.w1.i0(this.f1, im8Var.a, pl9Var);
        }
        TL_stories.StoryItem storyItem2 = im8Var.a;
        ll8 ll8Var = this.h0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.i0.setReaction(null);
            ll8Var.setContentDescription(uo6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.i0.setReaction(pl9.d(reaction));
            ll8Var.setContentDescription(uo6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.h1 && z2) {
            TL_stories.StoryItem storyItem3 = im8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = im8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = im8Var.a;
        sl9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        cn6 cn6Var;
        if (this.r3 == null) {
            nvb nvbVar = this.n0;
            if (nvbVar != null && (cn6Var = nvbVar.E0) != null) {
                if (cn6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers P1 = cq7.w1(this.g2).P1(this.f1, true);
            this.r3 = P1;
            dl8 dl8Var = this.F1;
            if (dl8Var == null || P1 == null) {
                return;
            }
            dl8Var.P2(true);
        }
    }
}
