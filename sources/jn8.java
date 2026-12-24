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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class jn8 extends i6b implements f38 {
    public static final /* synthetic */ int I3 = 0;
    public long A0;
    public lm8 A1;
    public xs5 A2;
    public final io A3;
    public long B0;
    public vr2 B1;
    public final cv8 B2;
    public final io B3;
    public boolean C0;
    public sb8 C1;
    public boolean C2;
    public final io C3;
    public boolean D0;
    public tb8 D1;
    public jm8 D2;
    public float D3;
    public boolean E0;
    public sx7 E1;
    public FrameLayout E2;
    private final Path E3;
    public boolean F0;
    public dm8 F1;
    public ac F2;
    public boolean F3;
    public final qm8 G0;
    public b32 G1;
    public boolean G2;
    public ValueAnimator G3;
    public final FrameLayout H0;
    public ws5 H1;
    public fm8 H2;
    public float H3;
    public final in I0;
    public ValueAnimator I1;
    public float I2;
    public final ImageReceiver J0;
    public bm9 J1;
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
    public final om8 N0;
    public csb N1;
    public boolean N2;
    public final y24 O0;
    public ViewPropertyAnimator O1;
    public boolean O2;
    public tla P0;
    public final io0 P1;
    public final ImageReceiver P2;
    public float Q0;
    public final io0 Q1;
    public tn Q2;
    public final le0 R0;
    public final Paint R1;
    public final ImageReceiver R2;
    public final gn8 S0;
    public int S1;
    public rn S2;
    public final dsb T0;
    public ValueAnimator T1;
    public boolean T2;
    public u8g U0;
    public float U1;
    public boolean U2;
    public int V0;
    public float V1;
    public bm9 V2;
    public c8 W0;
    public float W1;
    public boolean W2;
    public en8 X0;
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
    public final hn8 b1;
    public boolean b2;
    public int b3;
    public final b6 c0;
    public final p4a c1;
    public int c2;
    public int c3;
    public final yj9 d0;
    public ArrayList d1;
    public final int d2;
    public rl8 d3;
    public final ImageView e0;
    public int e1;
    public TextView e2;
    public float e3;
    public final cb3 f0;
    public long f1;
    public s22 f2;
    public boolean f3;
    public final xtb g0;
    public boolean g1;
    public int g2;
    public bb7 g3;
    public final lm8 h0;
    public boolean h1;
    public int h2;
    public c8 h3;
    public ypb i0;
    public boolean i1;
    public boolean i2;
    public c8 i3;
    public ws5 j0;
    public boolean j1;
    public eb1 j2;
    public final ko0 j3;
    public ws5 k0;
    public boolean k1;
    public boolean k2;
    public final lb5 k3;
    public ws5 l0;
    public long l1;
    public float l2;
    public final bo0 l3;
    public int m0;
    public final float m1;
    public f71 m2;
    public TL_stories.TL_premium_boostsStatus m3;
    public final lwb n0;
    public int n1;
    public s n2;
    public ak1 n3;
    public final um8 o0;
    public boolean o1;
    public int o2;
    public long o3;
    public final yl8 p0;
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
    public final in8 s1;
    public final io s2;
    public final rl8 s3;
    public final lm8 t0;
    public final fr t1;
    public final io t2;
    public int t3;
    public jp u0;
    public fn8 u1;
    public float u2;
    public final rl8 u3;
    public jp v0;
    public boolean v1;
    public long v2;
    public final ArrayList v3;
    public io w0;
    public upb w1;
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
    public final kk7 z3;

    /* JADX WARN: Multi-variable type inference failed */
    public jn8(Context context, final lwb lwbVar, hn8 hn8Var, cb3 cb3Var) {
        super(context, null);
        this.F0 = true;
        this.L0 = new ArrayList();
        this.V0 = -5;
        this.m1 = 1.0f;
        in8 in8Var = new in8(this);
        this.s1 = in8Var;
        this.U1 = -1.0f;
        this.V1 = -1.0f;
        this.W1 = -1.0f;
        this.d2 = ConnectionsManager.generateClassGuid();
        this.s2 = new io(this);
        this.t2 = new io(this);
        cv8 cv8Var = new cv8();
        this.B2 = cv8Var;
        this.I2 = 1.0f;
        this.s3 = new rl8(this, (byte) 0);
        this.u3 = new rl8(this, (byte) 1);
        this.v3 = new ArrayList();
        this.w3 = new ArrayList();
        this.z3 = new kk7(this, (byte) 7);
        this.A3 = new io(this);
        this.B3 = new io(this);
        this.C3 = new io(this);
        this.E3 = new Path();
        cv8Var.E = new oo4((Object) this, (byte) 24);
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
        this.R0 = new le0((h8c) null);
        this.n0 = lwbVar;
        this.b1 = hn8Var;
        this.t1 = hn8Var.g;
        this.w1 = pq7.v1(hwc.w0).R1();
        hn8Var.l.setColor(-16777216);
        this.R1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.f0 = cb3Var;
        setClipChildren(false);
        om8 om8Var = new om8(this, context, this.G0, cb3Var, lwbVar);
        this.N0 = om8Var;
        bo0 bo0Var = new bo0(0.8f, l8c.De, cb3Var);
        this.l3 = bo0Var;
        hb5 hb5Var = new hb5();
        hb5Var.a(or2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !yxa.e()) {
            this.k3 = null;
        } else {
            lb5 lb5Var = new lb5(hb5Var);
            this.k3 = lb5Var;
            lb5Var.m(cn.M(8.0f));
            hb5Var = lb5Var;
        }
        c6d c6dVar = new c6d(this);
        ko0 ko0Var = new ko0(hb5Var, hb5Var, hb5Var);
        ko0Var.h = c6dVar;
        ko0Var.i = this;
        this.j3 = ko0Var;
        this.P1 = ko0Var.c(this, bo0Var, false);
        io0 c = ko0Var.c(this, bo0Var, false);
        this.Q1 = c;
        c.v(cn.M(32.0f));
        qm8 qm8Var = new qm8(this, context, hn8Var, lwbVar);
        this.G0 = qm8Var;
        qm8Var.setClipChildren(false);
        this.O0 = new y24(this.g2, qm8Var);
        qm8Var.addView(om8Var, mgf.c(-1.0f, -1));
        um8 um8Var = new um8(this, getContext(), lwbVar.H, lwbVar, cb3Var);
        this.o0 = um8Var;
        um8Var.e0.setOnClickListener(new sl8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.r0 = imageView;
        imageView.setImageDrawable(hn8Var.m);
        int M = cn.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new sl8(this, (byte) 2));
        imageView.setContentDescription(xo6.M0(2131745012, null));
        anf.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(hn8Var.n);
        imageView2.setPadding(M, M, M, M);
        lm8 lm8Var = new lm8(this, getContext(), (byte) 1);
        this.t0 = lm8Var;
        jp jpVar = this.v0;
        if (jpVar != null) {
            jpVar.setCallback(lm8Var);
        }
        lm8Var.setWillNotDraw(false);
        lm8Var.setOnClickListener(new sl8(this, (byte) 3));
        lm8 lm8Var2 = new lm8(this, getContext(), (byte) 2);
        this.h0 = lm8Var2;
        jp jpVar2 = this.u0;
        if (jpVar2 != null) {
            jpVar2.setCallback(lm8Var2);
        }
        lm8Var2.setWillNotDraw(false);
        lm8Var2.setOnClickListener(new sl8(this, (byte) 4));
        lm8Var2.setOnLongClickListener(new u0(this, lwbVar, (byte) 6));
        ypb ypbVar = new ypb(context, hn8Var);
        this.i0 = ypbVar;
        ypbVar.setPadding(M, M, M, M);
        lm8Var2.addView(this.i0, mgf.e(40, 40, 3));
        lm8Var.addView(imageView2, mgf.e(40, 40, 3));
        anf.b(lm8Var2, 0.3f, 5.0f);
        anf.b(lm8Var, 0.3f, 5.0f);
        final byte b = 1;
        inVar.C1 = true;
        inVar.o0(qm8Var);
        p4a p4aVar = new p4a(10);
        this.c1 = p4aVar;
        qm8Var.setOutlineProvider(p4aVar);
        qm8Var.setClipToOutline(true);
        addView(qm8Var);
        gn8 gn8Var = new gn8(context, in8Var);
        this.S0 = gn8Var;
        gn8Var.setOnClickListener(new View.OnClickListener(this) { // from class: tl8
            public final /* synthetic */ jn8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                lwb lwbVar2 = lwbVar;
                jn8 jn8Var = this.b;
                switch (b2) {
                    case 0:
                        if (!jn8Var.s1.h()) {
                            jn8Var.R0(true);
                            break;
                        } else {
                            lwbVar2.T();
                            if (!lwb.G1) {
                                pq7.f1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            jn8Var.c0.setContentDescription(xo6.M0(!lwb.G1 ? 2131747945 : 2131743295, null));
                            break;
                        }
                    default:
                        long j = hwc.h(jn8Var.g2).n;
                        long j2 = jn8Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                lwbVar2.L(yx1.na(j2));
                                break;
                            } else {
                                lwbVar2.L(ProfileActivity.m3(j2));
                                break;
                            }
                        } else {
                            Bundle i = dg9.i(1, TeXSymbolParser.TYPE_ATTR);
                            i.putLong("dialog_id", jn8Var.f1);
                            lwbVar2.L(new f07(i, null));
                            break;
                        }
                }
            }
        });
        qm8Var.addView(gn8Var, mgf.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, mgf.r(40, 40, 5));
        linearLayout.addView(lm8Var, mgf.r(40, 40, 5));
        linearLayout.addView(lm8Var2, mgf.r(40, 40, 5));
        addView(linearLayout, mgf.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.a0 = imageView3;
        imageView3.setImageDrawable(hn8Var.q);
        imageView3.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        imageView3.setBackground(l8c.d0(-1, 1, -1));
        imageView3.setContentDescription(xo6.M0(2131754834, null));
        qm8Var.addView(imageView3, mgf.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.b0 = imageView4;
        imageView4.setImageDrawable(hn8Var.r);
        imageView4.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        imageView4.setBackground(l8c.d0(-1, 1, -1));
        imageView4.setContentDescription(xo6.M0(2131754803, null));
        qm8Var.addView(imageView4, mgf.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new jx6(lwbVar, (byte) 14));
        imageView3.setOnClickListener(new ij(this, cb3Var, lwbVar, context, hn8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.c0 = b6Var;
        qm8Var.addView(b6Var, mgf.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        yj9 yj9Var = new yj9(context);
        this.d0 = yj9Var;
        yj9Var.setPadding(cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f));
        b6Var.addView(yj9Var);
        ImageView imageView5 = new ImageView(context);
        this.e0 = imageView5;
        imageView5.setPadding(cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f));
        imageView5.setImageDrawable(hn8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        xtb xtbVar = new xtb(context);
        this.g0 = xtbVar;
        xtbVar.setOnClickListener(new sl8(this, (byte) 0));
        qm8Var.addView(xtbVar, mgf.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b2 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: tl8
            public final /* synthetic */ jn8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                lwb lwbVar2 = lwbVar;
                jn8 jn8Var = this.b;
                switch (b22) {
                    case 0:
                        if (!jn8Var.s1.h()) {
                            jn8Var.R0(true);
                            break;
                        } else {
                            lwbVar2.T();
                            if (!lwb.G1) {
                                pq7.f1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            jn8Var.c0.setContentDescription(xo6.M0(!lwb.G1 ? 2131747945 : 2131743295, null));
                            break;
                        }
                    default:
                        long j = hwc.h(jn8Var.g2).n;
                        long j2 = jn8Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                lwbVar2.L(yx1.na(j2));
                                break;
                            } else {
                                lwbVar2.L(ProfileActivity.m3(j2));
                                break;
                            }
                        } else {
                            Bundle i = dg9.i(1, TeXSymbolParser.TYPE_ATTR);
                            i.putLong("dialog_id", jn8Var.f1);
                            lwbVar2.L(new f07(i, null));
                            break;
                        }
                }
            }
        });
        this.T0 = new dsb(this, hn8Var);
        qm8Var.addView(um8Var, mgf.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.q0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        yl8 yl8Var = new yl8(this, context, lwbVar, lwbVar.w, view, frameLayout, lwbVar);
        this.p0 = yl8Var;
        qm8Var.addView(view, mgf.e(-1, j38.d3, 87));
        qm8Var.addView(yl8Var, mgf.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        qm8Var.addView(frameLayout, mgf.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = cn.M(20.0f);
        int p = or2.p(-1, 100);
        b6Var.setBackground(l8c.h0(M2, M2, M2, M2, 0, p, p));
        int M3 = cn.M(20.0f);
        int p2 = or2.p(-1, 100);
        imageView3.setBackground(l8c.h0(M3, M3, M3, M3, 0, p2, p2));
        int M4 = cn.M(20.0f);
        int p3 = or2.p(-1, 100);
        imageView4.setBackground(l8c.h0(M4, M4, M4, M4, 0, p3, p3));
        int M5 = cn.M(20.0f);
        int p4 = or2.p(-1, 100);
        imageView.setBackground(l8c.h0(M5, M5, M5, M5, 0, p4, p4));
        int M6 = cn.M(20.0f);
        int p5 = or2.p(-1, 100);
        lm8Var2.setBackground(l8c.h0(M6, M6, M6, M6, 0, p5, p5));
        int M7 = cn.M(20.0f);
        int p6 = or2.p(-1, 100);
        lm8Var.setBackground(l8c.h0(M7, M7, M7, M7, 0, p6, p6));
        v6c v6cVar = um8Var.c0;
        View m = v6cVar.m(context);
        cn.F2(m);
        addView(m);
        v6cVar.D = new su1(this, (byte) 2);
        v6cVar.Q(this);
    }

    public static void K0(tpb tpbVar, ImageReceiver imageReceiver, String str) {
        if (tpbVar.s) {
            imageReceiver.X(null, null, xz5.g(tpbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Y(xz5.g(tpbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.g2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.s2.c;
        tma tmaVar = this.n0.x;
        return (1.0f - (tmaVar == null ? 0.0f : tmaVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        lwb lwbVar;
        if (!this.s1.f || (lwbVar = this.n0) == null || lwbVar.E0 == null || p0(true)) {
            return 0L;
        }
        return lwbVar.E0.m();
    }

    public final boolean A0() {
        dm8 dm8Var = this.F1;
        if (dm8Var == null) {
            return false;
        }
        boolean z = dm8Var.r3;
        if (z) {
            dm8Var.n2();
        }
        cn.h3(new rl8(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        xl8 xl8Var;
        i01 i01Var;
        int i;
        pq7.f1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.F1.getTextWithEntities();
        long e = hwc.h(this.g2).e();
        TLRPC.Peer l = this.n0.E0.l();
        if (l != null) {
            e = km3.n(l);
        }
        Context context = getContext();
        int i2 = this.g2;
        String r = km3.r(i2, this.f1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.o3;
        xl8 xl8Var2 = new xl8(this, (byte) 0);
        cb3 cb3Var = new cb3();
        i01 i01Var2 = new i01(1, (h8c) cb3Var, context, false);
        i01Var2.E();
        i01Var2.x0 = false;
        LinearLayout j3 = dg9.j(context, 1);
        i01Var2.Q = j3;
        int[] iArr = pq7.v1(i2).Z3;
        CharSequence k0 = fi7.k0(textWithEntities, false, false, new TextPaint());
        if (k0 instanceof Spannable) {
            Spannable spannable = (Spannable) k0;
            j = j2;
            xl8Var = xl8Var2;
            i01Var = i01Var2;
            i = ((co[]) spannable.getSpans(0, k0.length(), co.class)).length + ((r24[]) spannable.getSpans(0, k0.length(), r24.class)).length;
        } else {
            j = j2;
            xl8Var = xl8Var2;
            i01Var = i01Var2;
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
        View f81Var = new f81(null, context, true);
        vm6 vm6Var = new vm6();
        vm6Var.c = e;
        vm6Var.f = textWithEntities;
        vm6Var.g = jArr[0];
        qm6 qm6Var = new qm6(i2, context, true);
        LinearLayout j4 = dg9.j(context, 0);
        me meVar = new me(context, xo6.M0(2131748450, null), cb3Var);
        j4.addView(meVar, mgf.q(-1, -1, 1.0f, j38.w1, 0, 0, 5, 0));
        me meVar2 = new me(context, xo6.M0(2131748451, null), cb3Var);
        j4.addView(meVar2, mgf.q(-1, -1, 1.0f, j38.w1, 5, 0, 5, 0));
        me meVar3 = new me(context, xo6.M0(2131748452, null), cb3Var);
        j4.addView(meVar3, mgf.q(-1, -1, 1.0f, j38.w1, 5, 0, 0, 0));
        os5 os5Var = new os5(context, cb3Var, r6);
        xl8 xl8Var3 = xl8Var;
        kyc[] kycVarArr = {new ns5(jArr, f81Var, new pr2[1], vm6Var, qm6Var, i2, meVar, meVar2, meVar3, os5Var, new boolean[]{true}, (byte) 0)};
        qm6Var.set(vm6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = pq7.v1(i2).r4.a3.f();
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
        os5Var.i0 = iArr5;
        os5Var.setValue((int) jArr[0]);
        j3.addView(os5Var, mgf.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        kycVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j3.addView(j4, mgf.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = l8c.d5;
        TextView b = lpf.b(context, 20.0f, i10, true, cb3Var);
        dg9.q(b, 17, null, 2131748447);
        j3.addView(b, mgf.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = lpf.b(context, 14.0f, i10, false, cb3Var);
        b2.setGravity(17);
        dg9.r(null, null, 2131748448, new Object[]{r}, b2);
        j3.addView(b2, mgf.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j3.addView(qm6Var, mgf.t(-2, -2, 17, 42, 22, 42, 20));
        j3.addView(f81Var, mgf.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        i01Var.show();
        f81Var.setOnClickListener(new r75(xl8Var3, jArr, i01Var, (byte) 4));
    }

    public final void C0() {
        in8 in8Var = this.s1;
        if (in8Var.a == null) {
            return;
        }
        TLMethod_stories_exportStoryLink tLMethod_stories_exportStoryLink = new TLMethod_stories_exportStoryLink();
        tLMethod_stories_exportStoryLink.id = in8Var.a.id;
        tLMethod_stories_exportStoryLink.peer = pq7.v1(this.g2).m1(this.f1);
        ConnectionsManager.getInstance(this.g2).sendRequest(tLMethod_stories_exportStoryLink, new km8());
    }

    public final void D0() {
        if (this.F1 == null) {
            return;
        }
        d0();
        this.m2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.m2.X0(-1, true);
        f71 f71Var = this.m2;
        f71Var.d1 = this.f1;
        f71Var.u0();
        this.m2.i0().setText(this.F1.getFieldText());
        ((cwb) this.u1).h(this.m2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.f1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog T0 = pq7.v1(this.g2).T0(this.f1);
        if (T0 != null) {
            bundle.putInt("message_id", T0.top_message);
        }
        this.n0.L(new yx1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((l8a) r5).X == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((e8a) r5).e0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        fn6 fn6Var;
        lv8 lv8Var;
        lv8 lv8Var2;
        if (!this.o1) {
            this.q2.e = null;
            return;
        }
        in8 in8Var = this.s1;
        if (!in8Var.f) {
            if (!in8Var.e) {
                tk4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((cwb) this.u1).c(null, null, 0L, this.q2);
                u50 u50Var = this.q2;
                u50Var.e = null;
                u50Var.a = false;
                return;
            }
            if (in8Var.c() == null || !new File(this.s1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.s1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.f1;
                    try {
                        document2 = upb.B(this.g2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.s1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = ok4.I(this.g2).H(this.s1.a);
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
                            sb.append(URLEncoder.encode(ok4.D(document2), "UTF-8"));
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
                            Uri parse = Uri.parse("tg://" + ok4.t(null, document2) + sb.toString());
                            tk4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.v2 = (long) (fi7.K0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((cwb) this.u1).c(document, uri, j, this.q2);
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
                tk4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.v2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                tk4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((cwb) this.u1).c(document, uri, j, this.q2);
            this.G0.invalidate();
            return;
        }
        fn8 fn8Var = this.u1;
        TL_stories.StoryItem storyItem3 = in8Var.a;
        long j2 = this.f1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        u50 u50Var2 = this.q2;
        cwb cwbVar = (cwb) fn8Var;
        cwbVar.i(true, true);
        fn6 fn6Var2 = cwbVar.d.E0;
        if (fn6Var2 == null || fn6Var2.b != j2 || !fn6Var2.i(inputGroupCall)) {
            gn6 gn6Var = cwbVar.d.H0;
            if (gn6Var != null) {
                gn6Var.e(j2, null);
                gn6 gn6Var2 = cwbVar.d.H0;
                gn6Var2.getClass();
                n7c n7cVar = gn6Var2.c;
                if (n7cVar != null) {
                    n7cVar.a();
                }
                mn6 mn6Var = gn6Var2.e;
                if (mn6Var != null) {
                    if (mn6Var.d != 0 || mn6Var.e != 0) {
                        mn6Var.e = 0;
                        mn6Var.d = 0;
                        mn6Var.requestLayout();
                    }
                    eb1 eb1Var = gn6Var2.f;
                    eb1Var.c = null;
                    eb1Var.invalidate();
                }
                gn6Var2.y = false;
                gn6Var2.f(false, false);
            }
            jn6 jn6Var = jn6.H;
            if (jn6Var == null || jn6Var.b == null || (lv8Var2 = jn6Var.a) == null || !lv8Var2.g() || !jn6Var.b.i(inputGroupCall)) {
                fn6Var = null;
            } else {
                fn6Var = jn6Var.b;
                if (jn6Var.a != null) {
                    jv8 jv8Var = jn6Var.e;
                    jn6Var.e = null;
                    in6 in6Var = jn6Var.d;
                    if (in6Var != null) {
                        in6Var.a = null;
                    }
                    ln6 ln6Var = jn6Var.f;
                    jn6Var.f = null;
                    jn6Var.a.a(new je5((Object) jv8Var, (Object) ln6Var, (byte) 12));
                }
            }
            lwb lwbVar = cwbVar.d;
            fn6 fn6Var3 = lwbVar.E0;
            if (fn6Var3 != null && fn6Var3 != fn6Var) {
                if (fn6Var3.n || jn6.b(fn6Var3)) {
                    if (fn6Var == null) {
                        lwb lwbVar2 = cwbVar.d;
                        gn6 gn6Var3 = lwbVar2.H0;
                        fn6 fn6Var4 = lwbVar2.E0;
                        if (fn6Var4 instanceof l8a) {
                            mn6 mn6Var2 = gn6Var3.e;
                            if (mn6Var2 != null) {
                            }
                        } else if (fn6Var4 instanceof e8a) {
                            n7c n7cVar2 = gn6Var3.c;
                            if (n7cVar2 == null) {
                                n7cVar2 = null;
                            }
                            if (n7cVar2 != null) {
                            }
                        } else {
                            gn6Var3.getClass();
                        }
                    }
                    cwbVar.d.E0.d();
                } else {
                    cwbVar.d.E0.h();
                }
                lwbVar = cwbVar.d;
                lwbVar.E0 = null;
            }
            if (fn6Var != null) {
                lwbVar.E0 = fn6Var;
            }
            jn6 jn6Var2 = jn6.H;
            if (jn6Var2 != null && (lv8Var = jn6Var2.a) != null && lv8Var.g()) {
                jn6Var2.a.b();
            }
            lwb lwbVar3 = cwbVar.d;
            kwb kwbVar = lwbVar3.D0;
            if (kwbVar != null) {
                kwbVar.release(null);
                lwbVar3 = cwbVar.d;
                lwbVar3.D0 = null;
            }
            u50 u50Var3 = lwbVar3.J0;
            if (u50Var3 != null) {
                u50Var3.c = null;
                u50Var3.b = null;
                u50Var3.a = false;
                u50Var3.e = null;
                u50Var3.f = null;
                u50Var3.d = null;
                u50Var3.m();
                lwbVar3 = cwbVar.d;
                lwbVar3.J0 = null;
            }
            if (lwbVar3.E0 == null) {
                fn6 fn6Var5 = fn6.Q;
                if (fn6Var5 == null || !fn6Var5.i(inputGroupCall)) {
                    lwb lwbVar4 = cwbVar.d;
                    lwbVar4.E0 = fn6.g(cwbVar.c, lwbVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    cwbVar.d.E0 = fn6.Q;
                }
            }
            lwb lwbVar5 = cwbVar.d;
            lwbVar5.H0.a(lwbVar5.E0);
            lwb lwbVar6 = cwbVar.d;
            fn6 fn6Var6 = lwbVar6.E0;
            jn6 jn6Var3 = jn6.H;
            if (jn6Var3 == null) {
                jn6Var3 = new jn6();
                jn6.H = jn6Var3;
            }
            lv8 lv8Var3 = jn6Var3.a;
            if (lv8Var3 != null && lv8Var3.f()) {
                lv8 lv8Var4 = jn6Var3.a;
                if (lv8Var4.c != 0) {
                    if (jn6Var3.b != fn6Var6) {
                        lv8Var4.b();
                    }
                    lwb lwbVar7 = cwbVar.d;
                    lwbVar7.J0 = u50Var2;
                    u50Var2.a = false;
                    u50Var2.e = lwbVar7.C0;
                    u50Var2.f = lwbVar7.H0.getVideoTextureView();
                    lwb lwbVar8 = cwbVar.d;
                    u50 u50Var4 = lwbVar8.J0;
                    gn6 gn6Var4 = lwbVar8.H0;
                    gn6Var4.getClass();
                    u50Var4.d = null;
                    u50Var4.b = lwbVar8.E0;
                    gn6Var4.e(j2, u50Var4);
                    cwbVar.d.J0.m();
                }
            }
            jn6Var3.c = lwbVar6;
            jn6Var3.d(fn6Var6);
            lv8 lv8Var5 = jn6Var3.a;
            if (lv8Var5 == null || !lv8Var5.f()) {
                jn6Var3.a = zh3.c().h(jn6Var3);
            }
            hn6 hn6Var = jn6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.O1;
            LaunchActivity launchActivity2 = jn6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.d1.remove(hn6Var);
                }
                jn6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.d1.add(hn6Var);
                }
            }
            jn6Var3.a.e();
            lwb lwbVar72 = cwbVar.d;
            lwbVar72.J0 = u50Var2;
            u50Var2.a = false;
            u50Var2.e = lwbVar72.C0;
            u50Var2.f = lwbVar72.H0.getVideoTextureView();
            lwb lwbVar82 = cwbVar.d;
            u50 u50Var42 = lwbVar82.J0;
            gn6 gn6Var42 = lwbVar82.H0;
            gn6Var42.getClass();
            u50Var42.d = null;
            u50Var42.b = lwbVar82.E0;
            gn6Var42.e(j2, u50Var42);
            cwbVar.d.J0.m();
        }
        this.G0.invalidate();
    }

    public final void G0() {
        in8 in8Var = this.s1;
        TL_stories.StoryItem storyItem = in8Var.a;
        if ((storyItem == null && in8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = in8Var.f();
        boolean z = in8Var.e;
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
                tk4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String V0 = cn.V0(parse);
                if (g41.b) {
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
                            eqa.S(getAccountInstance(), null, null, parse, null, null, this.f1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            eqa.S(getAccountInstance(), V0, str2, null, null, null, this.f1, null, null, storyItem, null, true, null, null);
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
        if (g41.b) {
        }
        str2 = V02;
        if (z) {
        }
    }

    public final void I0(long j, boolean z) {
        if (this.o1 != z) {
            this.o1 = z;
            yj9 yj9Var = this.d0;
            if (z) {
                if (this.n0.a && Build.VERSION.SDK_INT < 33) {
                    lwb lwbVar = ((cwb) this.u1).d;
                    lwbVar.o1 = true;
                    lwbVar.U();
                    kk7 kk7Var = this.z3;
                    cn.r(kk7Var);
                    cn.h3(kk7Var, 100L);
                }
                F0(j);
                X0();
                yj9Var.setAnimation(this.b1.u);
                this.o1 = true;
                this.S0.a.getImageReceiver().u0(true, true);
                in8 in8Var = this.s1;
                if (in8Var.a != null) {
                    tk4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + in8Var.a.id + " " + in8Var.d());
                }
            } else {
                Z();
                yj9Var.a();
                this.P0 = null;
                this.p2 = false;
                this.s2.f(true, 0.0f);
                this.G0.invalidate();
                invalidate();
                a0();
                lwb lwbVar2 = ((cwb) this.u1).d;
                lwbVar2.L0 = false;
                lwbVar2.U();
            }
            this.I0.R(this.o1 ? 3 : 2);
            this.J0.R(this.o1 ? 2 : 0);
            this.K0.R(this.o1 ? 2 : 0);
            if (this.g1 || this.h1) {
                upb upbVar = this.w1;
                long j2 = this.f1;
                boolean z2 = this.o1;
                mv6 mv6Var = upbVar.m;
                l6d l6dVar = (l6d) mv6Var.f(j2);
                if (l6dVar == null) {
                    l6dVar = new l6d(upbVar.a, j2, upbVar);
                    mv6Var.k(j2, l6dVar);
                }
                l6dVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.f1 != j) {
            in8 in8Var = this.s1;
            in8Var.b = null;
            in8Var.a = null;
        }
        this.f1 = j;
        this.d1 = null;
        Y(i);
        TL_stories.PeerStories peerStories = this.n0.T0;
        upb upbVar = this.w1;
        boolean z = true;
        if (peerStories != null) {
            upbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = upbVar.x(j);
        if (x == null) {
            x = upbVar.y(j);
        } else {
            z = false;
        }
        upbVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.p3 && this.q3 == z2) {
            return;
        }
        this.p3 = j;
        this.q3 = z2;
        gn8 gn8Var = this.S0;
        if (j < 0) {
            TLRPC.Chat N0 = pq7.v1(this.g2).N0(Long.valueOf(-j));
            ai0 ai0Var = gn8Var.b;
            ai0 ai0Var2 = gn8Var.b;
            ai0Var.l(cn.E2(N0 == null ? "" : N0.title), false);
            if (N0 == null || !N0.verified) {
                ai0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(j38.d4);
            sr2 sr2Var = new sr2(mutate, null);
            sr2Var.x = true;
            int M = cn.M(16.0f);
            int M2 = cn.M(16.0f);
            sr2Var.h = M;
            sr2Var.n = M2;
            ai0Var2.i(sr2Var);
            return;
        }
        if (this.g1 && !z2) {
            gn8Var.b.l(xo6.M0(2131745194, null), false);
            gn8Var.b.i(null);
            return;
        }
        TLRPC.User a2 = pq7.v1(this.g2).a2(Long.valueOf(j));
        if (a2 == null || !a2.verified) {
            gn8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(j38.d4);
            sr2 sr2Var2 = new sr2(mutate2, null);
            sr2Var2.x = true;
            int M3 = cn.M(16.0f);
            int M4 = cn.M(16.0f);
            sr2Var2.h = M3;
            sr2Var2.n = M4;
            gn8Var.b.i(sr2Var2);
        }
        if (a2 != null) {
            gn8Var.b.l(u24.m(cn.E2(j03.p(a2)), gn8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            gn8Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, tla tlaVar) {
        this.Q0 = f;
        this.e3 = 1.0f / f2;
        if (this.P0 != tlaVar) {
            this.P0 = tlaVar;
            if (tlaVar != null) {
                ImageReceiver imageReceiver = tlaVar.a;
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
        in8 in8Var = this.s1;
        if (in8Var.a != null) {
            lwb lwbVar = this.n0;
            if (lwbVar.f != null) {
                String b = in8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.O1.startActivityForResult(Intent.createChooser(intent, xo6.M0(2131744296, null)), 500);
                    return;
                }
                jm8 jm8Var = new jm8(this, lwbVar.f.getContext(), b, b, pq7.v1(this.g2).p5() && (!(this.h1 || uwc.C(this.f1)) || hh2.t0(this.h1 ? pq7.v1(this.g2).N0(Long.valueOf(-this.f1)) : null)), new lx0(this.f0, (byte) 5));
                this.D2 = jm8Var;
                jm8Var.c2 = true;
                TL_stories.StoryItem storyItem = in8Var.a;
                storyItem.dialogId = this.f1;
                jm8Var.z2 = storyItem;
                jm8Var.m2 = new ei3(this);
                ((cwb) this.u1).h(jm8Var);
            }
        }
    }

    public final void O0() {
        qm8 qm8Var = this.G0;
        cb3 cb3Var = this.f0;
        new d61(qm8Var, cb3Var).t(xo6.M0(2131743279, null), cb3Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = xo6.M0(R.string.AppName, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
        efVar.X = xo6.M0(2131746779, null);
        ((cwb) this.u1).h(efVar);
    }

    public final void Q0(boolean z) {
        if (this.W2 != z) {
            in8 in8Var = this.s1;
            if (in8Var.a != null) {
                this.W2 = z;
                byte b = 0;
                if (z) {
                    this.V2.setVisibility(0);
                }
                this.V2.setStoryItem(in8Var.a);
                lwb lwbVar = ((cwb) this.u1).d;
                lwbVar.s1 = z;
                lwbVar.U();
                if (!z) {
                    if (this.V2.getReactionsWindow() != null) {
                        this.V2.getReactionsWindow().e();
                    }
                    this.V2.animate().alpha(0.0f).setDuration(150L).setListener(new bm8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X2, z ? 1.0f : 0.0f);
                this.V2.setTransitionProgress(this.X2);
                ofFloat.addUpdateListener(new vl8(this, (byte) 1));
                ofFloat.addListener(new am8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(m93.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.k0 == null) {
            ws5 ws5Var = new ws5(getContext(), 1);
            ws5Var.p(1.0f, -56.0f);
            this.k0 = ws5Var;
            ws5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
            this.G0.addView(this.k0, mgf.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.k0.v(xo6.M0(z ? 2131744054 : 2131743904, null));
        this.k0.y();
    }

    public final void S0() {
        if (this.k1) {
            return;
        }
        byte b = 1;
        if (this.i1) {
            if (this.m3 != null && this.n3 != null) {
                rh6.j1(new mx0(this, (byte) 9), this.m3, this.n3, this.f1, true);
                return;
            }
            lwb lwbVar = this.n0;
            if (lwbVar != null) {
                lwbVar.n1 = true;
                lwbVar.U();
            }
            pq7.v1(this.g2).H0().a(this.f1, new xl8(this, b));
            return;
        }
        dm8 dm8Var = this.F1;
        int i = -this.V0;
        this.V0 = i;
        cn.E3(i, dm8Var, null);
        tz0.H.a();
        String r = this.f1 >= 0 ? uwc.r(pq7.v1(this.g2).a2(Long.valueOf(this.f1))) : "";
        boolean R3 = pq7.v1(this.g2).R3();
        cb3 cb3Var = this.f0;
        qm8 qm8Var = this.G0;
        (R3 ? new d61(qm8Var, cb3Var).Q(R.raw.star_premium_2, 36, cn.W2(xo6.a0(null, null, 2131743204, r))) : new d61(qm8Var, cb3Var).K(R.raw.star_premium_2, cn.W2(xo6.a0(null, null, 2131743204, r)), xo6.M0(2131743205, null), new rl8(this, (byte) 11))).j();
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
        jn8 currentPeerView;
        s sVar = this.n2;
        if (sVar != null) {
            sVar.l(false);
        }
        long j = this.f1;
        TL_stories.StoryItem storyItem = this.s1.a;
        lwb lwbVar = this.n0;
        lwbVar.getClass();
        if (j != 0 && storyItem != null) {
            lwb.H1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.M2 = true;
        bwb bwbVar = lwbVar.r0;
        if (bwbVar != null && (currentPeerView = bwbVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            w51 J = new d61(this.G0, this.f0).J(R.raw.forward, xo6.M0(2131748119, null), xo6.M0(2131742995, null), 5000, false, new rl8(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        pq7.v1(this.g2).r0(this.f1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.g2;
        if (j > 0) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
            str = a2.first_name;
            z = a2.stories_hidden;
            chat = a2;
        } else {
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
            str = N0.title;
            z = N0.stories_hidden;
            chat = N0;
        }
        cn.h3(new rv0(this, pq7.v1(this.g2), j, !z, str, chat), 200L);
    }

    public final void V() {
        ypb ypbVar = this.i0;
        ypbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new qm(ypbVar, (byte) 1)).setDuration(150L).start();
        int M = cn.M(8.0f);
        ypb ypbVar2 = new ypb(getContext(), this.b1);
        this.i0 = ypbVar2;
        ypbVar2.setPadding(M, M, M, M);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.8f);
        this.i0.setScaleY(0.8f);
        this.i0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.h0.addView(this.i0, mgf.e(40, 40, 3));
        this.U2 = false;
    }

    public final void V0() {
        if (pq7.v1(this.g2).p5()) {
            File f = this.s1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            jm8 jm8Var = this.D2;
            if (jm8Var != null) {
                jm8Var.dismiss();
            }
            cn.h3(new rl8(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.G3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H3, z ? 1.0f : 0.0f);
        this.G3 = ofFloat;
        ofFloat.addUpdateListener(new vl8(this, (byte) 2));
        this.G3.addListener(new am8(this, z, (byte) 1));
        this.G3.setDuration(420L);
        this.G3.setInterpolator(m93.h);
        this.G3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, voc.D0()))) goto L413;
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
        tpb tpbVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        iwb iwbVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        tpb tpbVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        bsb bsbVar;
        bsb bsbVar2;
        lwb lwbVar;
        boolean z7;
        dm8 dm8Var;
        tpb tpbVar3;
        w51 w51Var;
        TL_stories.StoryItem storyItem5;
        tpb tpbVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        fn6 fn6Var;
        TLRPC.MessageMedia messageMedia2;
        ws5 ws5Var;
        ws5 ws5Var2;
        mpb mpbVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        in8 in8Var;
        fn8 fn8Var;
        boolean z8;
        LinearLayout linearLayout;
        dm8 dm8Var2;
        byte b3;
        dm8 dm8Var3;
        b32 b32Var;
        vr2 vr2Var;
        sx7 sx7Var;
        in8 in8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        tpb tpbVar5;
        tpb tpbVar6;
        ws5 ws5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        in8 in8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        fn6 fn6Var2;
        boolean z12;
        lwb lwbVar2;
        fn6 fn6Var3;
        String str;
        fn6 fn6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        tpb tpbVar7;
        TLRPC.MessageMedia messageMedia3;
        mpb mpbVar2;
        if (this.Z0.isEmpty() && this.a1.isEmpty()) {
            return;
        }
        this.z2 = true;
        in8 in8Var4 = this.s1;
        TL_stories.StoryItem storyItem12 = in8Var4.a;
        tpb tpbVar8 = in8Var4.b;
        String s = kqb.s();
        this.D0 = false;
        this.G2 = false;
        int i7 = this.n1;
        boolean z13 = this.x1;
        boolean z14 = this.y1;
        boolean z15 = this.z1;
        lwb lwbVar3 = this.n0;
        if (lwbVar3 == null || (mpbVar2 = lwbVar3.R0) == null || mpbVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.Z0.size()) ? null : (TL_stories.StoryItem) this.Z0.get(i7);
            int size = i7 - this.Z0.size();
            tpbVar = (size < 0 || size >= this.a1.size()) ? null : (tpb) this.a1.get(size);
        } else {
            tpbVar = (i7 < 0 || i7 >= this.a1.size()) ? null : (tpb) this.a1.get(i7);
            int size2 = i7 - this.a1.size();
            storyItem = (size2 < 0 || size2 >= this.Z0.size()) ? null : (TL_stories.StoryItem) this.Z0.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.s1.c = null;
        if (tpbVar != null) {
            this.y1 = false;
            boolean z16 = tpbVar.M;
            this.z1 = z16;
            this.x1 = !z16;
            in inVar = this.I0;
            inVar.E0 = false;
            inVar.v1 = (short) 150;
            Bitmap bitmap = tpbVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (tpbVar.s || tpbVar.L) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                tpbVar7 = tpbVar;
                this.I0.X(null, null, xz5.g(tpbVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                tpbVar7 = tpbVar;
                this.I0.X(null, null, xz5.g(tpbVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            in8 in8Var5 = this.s1;
            in8Var5.b = tpbVar7;
            in8Var5.j = null;
            in8Var5.i = null;
            in8Var5.a = null;
            in8Var5.d = false;
            in8Var5.e = in8Var5.j();
            TL_stories.StoryItem storyItem14 = in8Var5.a;
            in8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.N0.d(null, tsb.a(tpbVar7.c), this.O0);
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
                lwb lwbVar4 = this.n0;
                if (lwbVar4 != null) {
                    lwbVar4.o(true);
                    return;
                }
                return;
            }
            tpb s2 = this.w1.s(this.f1, storyItem13);
            if (s2 != null) {
                this.y1 = true;
                in inVar2 = this.I0;
                inVar2.E0 = false;
                inVar2.v1 = this.M0 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    tpbVar2 = s2;
                    inVar2.Y(null, null, xz5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    tpbVar2 = s2;
                    inVar2.Y(null, null, xz5.g(str2), s, null, 0L, null, null, 0);
                }
                in8 in8Var6 = this.s1;
                in8Var6.b = tpbVar2;
                in8Var6.j = null;
                in8Var6.i = null;
                in8Var6.a = null;
                in8Var6.d = false;
                in8Var6.e = in8Var6.j();
                TL_stories.StoryItem storyItem15 = in8Var6.a;
                in8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.N0.d(null, tsb.a(tpbVar2.c), this.O0);
                this.s1.c = storyItem13;
                this.y2 = false;
                this.x2 = false;
                this.w2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && fi7.W4(messageMedia4.getDocument());
                storyItem13.dialogId = this.f1;
                in inVar3 = this.I0;
                inVar3.E0 = z3;
                inVar3.v1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.G2 = true;
                    pq7.v1(this.g2).R1().o(storyItem13.id, this.f1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? wz5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (wz5.z().F(xz5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.I0.X(null, null, xz5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.I0.X(null, null, xz5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? wz5.i(photo.sizes) : null;
                            in inVar4 = this.I0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                inVar4.Y(xz5.g(str4), s, xz5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                inVar4.Y(xz5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        lwb lwbVar5 = this.n0;
                        Drawable s3 = ((lwbVar5.R0 != null || lwbVar5.Q0) && (iwbVar = lwbVar5.w0) != null && (imageReceiver = iwbVar.c) != null && iwbVar.o == storyItem13.id) ? imageReceiver.s() : null;
                        storyItem13.dialogId = this.f1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize w = ok4.w(1000, messageMedia7.getDocument().thumbs);
                            if (s3 == null) {
                                s3 = wz5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.I0.X(null, null, xz5.b(upb.B(this.g2, storyItem13)), s.concat("_pframe"), xz5.c(w, storyItem13.media.getDocument()), s, s3, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.I0.f();
                            } else {
                                if (s3 == null) {
                                    s3 = wz5.i(arrayList);
                                }
                                TLRPC.PhotoSize w2 = ok4.w(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                ok4.w(800, photo2.sizes);
                                in inVar5 = this.I0;
                                xz5 i10 = xz5.i(w2, photo2);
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
                boolean z19 = (this.G2 || (storyItem3 = this.s1.a) == null || (storyItem3 instanceof TL_stories.TL_storyItemDeleted) || (storyItem3 instanceof TL_stories.TL_storyItemSkipped)) ? false : true;
                this.y2 = z19;
                this.w2 = z19;
                if (z19) {
                    z19 = this.s1.a() && this.s1.a.isPublic;
                    this.w2 = z19;
                }
                if (z19) {
                    TL_stories.StoryItem storyItem16 = this.s1.a;
                    z19 = storyItem16.pinned || !kqb.w(this.g2, storyItem16);
                    this.w2 = z19;
                }
                this.x2 = z19;
                if (z19 && this.h1) {
                    TLRPC.Chat N0 = pq7.v1(this.g2).N0(Long.valueOf(-this.f1));
                    this.x2 = N0 != null && hh2.t0(N0);
                }
                if (this.y2) {
                    boolean z20 = this.h1;
                    int i11 = this.g2;
                    if (z20) {
                        TLRPC.Chat N02 = pq7.v1(i11).N0(Long.valueOf(-this.f1));
                        this.y2 = (N02 == null || hh2.K(N02, false) == null) ? false : true;
                    } else {
                        TLRPC.User a2 = pq7.v1(i11).a2(Long.valueOf(this.f1));
                        this.y2 = (a2 == null || uwc.p(a2) == null || !this.s1.a.isPublic) ? false : true;
                    }
                }
                h58.o0.b(new y48(h58.n(this.g2), this.f1, storyItem13.id, (byte) 1));
                storyItem4 = this.s1.a;
                if (storyItem4 != null && !z) {
                    this.n0.S0 = storyItem4.id;
                }
                this.n0.r0.A();
                this.C2 = true;
                if (!this.g1 || this.h1) {
                    c1(false);
                }
                in8 in8Var7 = this.s1;
                TL_stories.StoryItem storyItem17 = in8Var7.a;
                tpb tpbVar9 = in8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (tpbVar9 == null || (bsbVar = tpbVar9.c) == null) ? 0 : bsbVar.f) == (storyItem12 == null ? storyItem12.id : (tpbVar8 == null || (bsbVar2 = tpbVar8.c) == null) ? 0 : bsbVar2.f) && (tpbVar8 == null || storyItem17 == null || !TextUtils.equals(tpbVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.y1 == z6 && this.x1 == z2 && this.z1 == z4)) ? false : true;
                lwbVar = this.n0;
                if (lwbVar != null && (fn6Var4 = lwbVar.E0) != null) {
                    i6 = this.t3;
                    groupCall = fn6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((tpbVar8 != null || (str = tpbVar8.e) == null || !str.equals(this.s1.c())) && (storyItem12 == null || (storyItem5 = this.s1.a) == null || storyItem12.id != storyItem5.id)) {
                            dm8Var = this.F1;
                            if (dm8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(dm8Var.getEditField().getText())) {
                                    lwb lwbVar6 = this.n0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.F1.getEditField().getText();
                                    lwbVar6.getClass();
                                    lwb.N(j2, storyItem12, text);
                                }
                                t04 editField = this.F1.getEditField();
                                lwb lwbVar7 = this.n0;
                                long j3 = this.f1;
                                TL_stories.StoryItem storyItem18 = this.s1.a;
                                lwbVar7.getClass();
                                editField.setText(lwb.y(j3, storyItem18));
                                boolean z23 = this.s1.f;
                                dm8 dm8Var4 = this.F1;
                                if (z23) {
                                    dm8Var4.M1(false, false, false);
                                } else {
                                    dm8Var4.M1(true, true, false);
                                }
                            }
                            if (this.s1.f) {
                                z0();
                            }
                            this.O0.c();
                            this.A0 = 0L;
                            this.C0 = false;
                            tpbVar3 = this.s1.b;
                            if (tpbVar3 != null) {
                                ak9 ak9Var = this.S0.d;
                                if (ak9Var != null) {
                                    ak9Var.e(false, tpbVar3.h);
                                }
                                this.S0.a.invalidate();
                            } else if (!z22) {
                                this.S0.h = 0.0f;
                            }
                            qm8 qm8Var = this.G0;
                            w51Var = w51.x;
                            if (w51Var != null && w51Var.h == qm8Var) {
                                w51Var.b();
                            }
                            this.o0.J();
                            a0();
                            z7 = true;
                        }
                        if (!z7 || (tpbVar8 != null && this.s1.b == null)) {
                            this.S0.setOnSubtitleClick(null);
                            this.t3 = 0;
                            L0(this.f1, false, this.s1.f);
                            tpbVar4 = this.s1.b;
                            if (tpbVar4 != null) {
                                charSequence2 = tpbVar4.M ? xo6.L0(2131750767) : kqb.u(this.S0.c[0], this.y1);
                            } else {
                                boolean u0 = u0();
                                in8 in8Var8 = this.s1;
                                if (u0) {
                                    TL_stories.StoryItem storyItem19 = in8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = xo6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = xo6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        lwb lwbVar8 = this.n0;
                                        if (lwbVar8 != null && (mpbVar = lwbVar8.R0) != null && (storyItem7 = this.s1.a) != null && mpbVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new pr2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.S0.b(charSequence, z22);
                                    }
                                    ws5Var = this.j0;
                                    if (ws5Var != null) {
                                        ws5Var.f(false);
                                    }
                                    ws5Var2 = this.k0;
                                    if (ws5Var2 != null) {
                                        ws5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = in8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.L0(2131748461));
                                        spannableStringBuilder.setSpan(new nm6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        lwb lwbVar9 = this.n0;
                                        if (lwbVar9 == null || (fn6Var = lwbVar9.E0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = fn6Var.s;
                                            i2 = 1;
                                            this.t3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) xo6.I(Math.max(i2, this.t3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = xo6.L0(2131752587);
                                    } else {
                                        b2 = 2;
                                        if (in8Var8.g() != null) {
                                            sqb g = this.s1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new pr2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                af0 af0Var = new af0(15.0f, this.g2, this.S0.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(af0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.g2;
                                                if (longValue > 0) {
                                                    TLRPC.User a22 = pq7.v1(i12).a2(g.b);
                                                    af0Var.e(a22);
                                                    spannableStringBuilder2.append((CharSequence) uwc.r(a22));
                                                } else {
                                                    TLRPC.Chat N03 = pq7.v1(i12).N0(Long.valueOf(-g.b.longValue()));
                                                    af0Var.b(N03);
                                                    if (N03 != null) {
                                                        spannableStringBuilder2.append((CharSequence) N03.title);
                                                    }
                                                }
                                            } else {
                                                String str5 = this.s1.a.fwd_from.from_name;
                                                if (str5 != null) {
                                                    spannableStringBuilder2.append((CharSequence) str5);
                                                }
                                            }
                                            this.S0.setOnSubtitleClick(new r46(this, g, (byte) 21));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            kw3 kw3Var = new kw3();
                                            kw3Var.b = cn.M(1.5f);
                                            kw3Var.c = 5.0f;
                                            spannableString4.setSpan(kw3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) xo6.P(this.s1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.i1 || (storyItem6 = this.s1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = xo6.X(this.s1.a.date);
                                                String str6 = X;
                                                if (this.s1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    kw3 kw3Var2 = new kw3();
                                                    kw3Var2.b = cn.M(1.5f);
                                                    kw3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(kw3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) xo6.L0(2131751133));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                af0 af0Var2 = new af0(15.0f, this.g2, this.S0.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(af0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = km3.n(this.s1.a.from_id);
                                                int i13 = this.g2;
                                                if (n > 0) {
                                                    TLRPC.User a23 = pq7.v1(i13).a2(Long.valueOf(n));
                                                    af0Var2.e(a23);
                                                    spannableStringBuilder3.append((CharSequence) uwc.r(a23));
                                                } else {
                                                    TLRPC.Chat N04 = pq7.v1(i13).N0(Long.valueOf(-n));
                                                    af0Var2.b(N04);
                                                    if (N04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) N04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.S0.setOnSubtitleClick(new c10(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                kw3 kw3Var3 = new kw3();
                                                kw3Var3.b = cn.M(1.5f);
                                                kw3Var3.c = 5.0f;
                                                spannableString6.setSpan(kw3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) xo6.P(this.s1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    ws5Var = this.j0;
                                    if (ws5Var != null) {
                                    }
                                    ws5Var2 = this.k0;
                                    if (ws5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            ws5Var = this.j0;
                            if (ws5Var != null) {
                            }
                            ws5Var2 = this.k0;
                            if (ws5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        in8 in8Var9 = this.s1;
                        storyItem8 = in8Var9.a;
                        if (storyItem12 == storyItem8 && tpbVar8 == in8Var9.b) {
                        }
                        this.s1.l();
                        in8Var = this.s1;
                        if ((!in8Var.g || storyItem12 != in8Var.a) && (fn8Var = this.u1) != null) {
                            lwb lwbVar10 = ((cwb) fn8Var).d;
                            lwbVar10.c1 = false;
                            lwbVar10.U();
                        }
                        in8 in8Var10 = this.s1;
                        z8 = (in8Var10.f || (lwbVar2 = this.n0) == null || (fn6Var3 = lwbVar2.E0) == null || !in8Var10.i(fn6Var3.j()) || !this.n0.E0.e()) ? false : true;
                        if (z8 != this.k1) {
                            this.k1 = z8;
                            if (z8) {
                                j0();
                            }
                            if (this.K1 != null && (this.j1 || this.k1)) {
                                Y0();
                            }
                            dm8 dm8Var5 = this.F1;
                            if (dm8Var5 != null) {
                                dm8Var5.setEnabled((!this.j1 || this.s1.f) && !this.k1);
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
                            dm8 dm8Var6 = this.F1;
                            if (dm8Var6 != null) {
                                dm8Var6.setVisibility(8);
                            }
                            lm8 lm8Var = this.A1;
                            if (lm8Var != null) {
                                lm8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.s0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat N05 = this.f1 < j ? pq7.v1(this.g2).N0(Long.valueOf(-this.f1)) : null;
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
                                if ((uwc.C(this.f1) || u0()) && (dm8Var2 = this.F1) != null) {
                                    dm8Var2.setVisibility(8);
                                } else if (!this.g1 && ((!this.h1 || (this.i1 && (hh2.q(N05) || hh2.s0(N05)))) && (dm8Var3 = this.F1) != null)) {
                                    b3 = 0;
                                    dm8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            dm8 dm8Var7 = this.F1;
                            if (dm8Var7 != null) {
                                dm8Var7.setOnSendButtonLongClick(this.s1.f ? new ul8(this, b3) : null);
                                dm8 dm8Var8 = this.F1;
                                boolean z24 = this.s1.f;
                                p0(true);
                                dm8Var8.a2(z24);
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
                            dm8 dm8Var9 = this.F1;
                            if (dm8Var9 != null) {
                                dm8Var9.setEnabled((!this.j1 || this.s1.f) && !this.k1);
                            }
                            lm8 lm8Var2 = this.A1;
                            if (lm8Var2 != null) {
                                lm8Var2.setVisibility((!this.g1 || this.s1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.E2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (uwc.C(this.f1)) {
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
                        b32Var = this.G1;
                        if (b32Var != null) {
                            dm8 dm8Var10 = this.F1;
                            b32Var.setVisibility((dm8Var10 == null || dm8Var10.getVisibility() != 0 || this.s1.f) ? 8 : 0);
                        }
                        vr2Var = this.B1;
                        if (vr2Var != null) {
                            vr2Var.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.B1.a(this.p0.j0, false);
                            this.B1.setCount(this.p0.getUnreadMessagesCount());
                        }
                        sx7Var = this.E1;
                        if (sx7Var != null) {
                            if (!this.G2) {
                                in8 in8Var11 = this.s1;
                                if (in8Var11.f && (fn6Var2 = fn6.Q) != null && in8Var11.i(fn6Var2.j())) {
                                    i5 = 0;
                                    sx7Var.setVisibility(i5);
                                    sx7 sx7Var2 = this.E1;
                                    fn6 fn6Var5 = fn6.Q;
                                    sx7Var2.b(fn6Var5 == null && fn6Var5.r(), true);
                                    sx7 sx7Var3 = this.E1;
                                    fn6 fn6Var6 = fn6.Q;
                                    sx7Var3.a(fn6Var6 != null || fn6Var6.J, true);
                                }
                            }
                            i5 = 8;
                            sx7Var.setVisibility(i5);
                            sx7 sx7Var22 = this.E1;
                            fn6 fn6Var52 = fn6.Q;
                            sx7Var22.b(fn6Var52 == null && fn6Var52.r(), true);
                            sx7 sx7Var32 = this.E1;
                            fn6 fn6Var62 = fn6.Q;
                            sx7Var32.a(fn6Var62 != null || fn6Var62.J, true);
                        }
                        if (this.D1 != null) {
                            this.C1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.D1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.D1.getLayoutParams();
                            sx7 sx7Var4 = this.E1;
                            int M = cn.M((sx7Var4 == null || sx7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.D1.setLayoutParams(layoutParams);
                            }
                        }
                        in8Var2 = this.s1;
                        if (!in8Var2.f || ((in8Var2.h == null && in8Var2.g() == null && this.s1.e() == null) || this.G2)) {
                            if (this.o1) {
                                lwb lwbVar11 = ((cwb) this.u1).d;
                                lwbVar11.O0 = false;
                                lwbVar11.U();
                                fn8 fn8Var2 = this.u1;
                                this.N2 = false;
                                ((cwb) fn8Var2).e();
                            }
                            this.o0.setVisibility(8);
                        } else {
                            wqb wqbVar = this.o0.e0;
                            in8 in8Var12 = this.s1;
                            CharSequence charSequence3 = in8Var12.h;
                            sqb g2 = in8Var12.g();
                            sqb e = this.s1.e();
                            if (this.n0.c1) {
                                in8 in8Var13 = this.s1;
                                if (!in8Var13.g && (storyItem11 = in8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    wqbVar.b(charSequence3, g2, e, z11, storyItem12 != this.s1.a);
                                    this.o0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            wqbVar.b(charSequence3, g2, e, z11, storyItem12 != this.s1.a);
                            this.o0.setVisibility(0);
                        }
                        storyItem9 = this.s1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.p0.q(this.f1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.p0.p(false, false);
                                    this.o3 = j;
                                    dm8 dm8Var11 = this.F1;
                                    if (dm8Var11 != null) {
                                        dm8Var11.R(true);
                                        this.F1.Q2();
                                        b0(true);
                                    }
                                }
                                this.p0.setVisibility(0);
                                this.G0.invalidate();
                                if (this.u1 != null && w0()) {
                                    ((cwb) this.u1).a(this.n1, this.f1);
                                }
                                z9 = this.h1;
                                ImageView imageView3 = this.r0;
                                boolean z25 = this.w2;
                                if (z9) {
                                    if (z25 && !this.s1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    lm8 lm8Var3 = this.t0;
                                    if (lm8Var3 != null) {
                                        lm8Var3.setVisibility(8);
                                    }
                                    this.h0.setVisibility((this.g1 || this.s1.f) ? 8 : 0);
                                    this.h0.getLayoutParams().width = cn.M(40.0f);
                                } else {
                                    if (z25 && !this.s1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    lm8 lm8Var4 = this.t0;
                                    if (lm8Var4 != null) {
                                        lm8Var4.setVisibility((!this.x2 || this.s1.f) ? 8 : 0);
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
                                            fi7 fi7Var = (fi7) this.n0.R0.i.get(i4);
                                            if (fi7Var != null && fi7Var.i1() == i14) {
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
                                    yj9 yj9Var = this.d0;
                                    if (h) {
                                        yj9Var.setVisibility(0);
                                        this.e0.setVisibility(8);
                                        b6 b6Var2 = this.c0;
                                        this.n0.getClass();
                                        b6Var2.setContentDescription(xo6.L0(!lwb.G1 ? 2131747945 : 2131743295));
                                    } else {
                                        yj9Var.setVisibility(8);
                                        this.e0.setVisibility(0);
                                        this.c0.setContentDescription(xo6.L0(2131747717));
                                    }
                                    this.c0.setAlpha((1.0f - this.H3) * this.I2);
                                }
                                in8 in8Var14 = this.s1;
                                tpbVar5 = in8Var14.b;
                                if (tpbVar5 == null) {
                                    this.g0.a(this.g1, tpbVar5, z21 && this.F3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = in8Var14.a;
                                    xtb xtbVar = this.g0;
                                    boolean z26 = this.g1;
                                    if (storyItem21 != null) {
                                        xtbVar.b(z26, storyItem21, z21 && this.F3);
                                    } else {
                                        xtbVar.b(z26, null, z21 && this.F3);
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
                                        this.i0.setReaction(pm9.d(reaction));
                                    }
                                }
                                tpbVar6 = this.s1.b;
                                if (tpbVar6 == null && tpbVar6.M) {
                                    g0();
                                    this.N1.set(this.s1.b.c.x);
                                    this.N1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.O1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.O1 = null;
                                    }
                                    csb csbVar = this.N1;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = csbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(m93.h);
                                        this.O1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        csbVar.setAlpha(1.0f);
                                    }
                                } else if (this.N1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.O1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.O1 = null;
                                    }
                                    if (z21 && this.N1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.N1.animate().alpha(0.0f).setDuration(180L).setInterpolator(m93.h).withEndAction(new rl8(this, b2));
                                        this.O1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.N1.setAlpha(0.0f);
                                        this.N1.setVisibility(8);
                                    }
                                }
                                hn8 hn8Var = this.b1;
                                this.n0.getClass();
                                hn8Var.a(lwb.G1, false);
                                if (this.o1 && this.s1.a != null) {
                                    tk4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                                }
                                if (this.g1) {
                                    mma.d(this.g2, this.f1, this.s1.a);
                                }
                                ai0 ai0Var = this.S0.b;
                                mpb mpbVar3 = this.n0.R0;
                                ai0Var.setPadding(0, 0, (mpbVar3 != null || mpbVar3.g() == this.r1) ? 0 : cn.M(56.0f), 0);
                                pq7.v1(this.g2).o4.l(this.s1.a);
                                if (!z && !this.g1 && this.d3 == null && !yxa.R && yxa.S) {
                                    rl8 rl8Var = new rl8(this, (byte) 3);
                                    this.d3 = rl8Var;
                                    cn.h3(rl8Var, 500L);
                                }
                                ws5Var3 = this.k0;
                                if ((ws5Var3 != null || !ws5Var3.c0) && this.s1.h()) {
                                    this.n0.getClass();
                                    if (lwb.G1) {
                                        i3 = 0;
                                        if (pq7.f1().getInt("taptostorysoundhint", 0) < 2) {
                                            cn.r(this.u3);
                                            cn.h3(this.u3, 250L);
                                        }
                                        imageView = this.a0;
                                        if (imageView != null) {
                                            imageView.setVisibility((!u0() || v0() || ((in8Var3 = this.s1) != null && in8Var3.e)) ? i3 : 8);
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
                            ((cwb) this.u1).a(this.n1, this.f1);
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
                        in8 in8Var142 = this.s1;
                        tpbVar5 = in8Var142.b;
                        if (tpbVar5 == null) {
                        }
                        this.F3 = false;
                        this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -cn.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        tpbVar6 = this.s1.b;
                        if (tpbVar6 == null) {
                        }
                        if (this.N1 != null) {
                        }
                        hn8 hn8Var2 = this.b1;
                        this.n0.getClass();
                        hn8Var2.a(lwb.G1, false);
                        if (this.o1) {
                            tk4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                        }
                        if (this.g1) {
                        }
                        ai0 ai0Var2 = this.S0.b;
                        mpb mpbVar32 = this.n0.R0;
                        ai0Var2.setPadding(0, 0, (mpbVar32 != null || mpbVar32.g() == this.r1) ? 0 : cn.M(56.0f), 0);
                        pq7.v1(this.g2).o4.l(this.s1.a);
                        if (!z) {
                            rl8 rl8Var2 = new rl8(this, (byte) 3);
                            this.d3 = rl8Var2;
                            cn.h3(rl8Var2, 500L);
                        }
                        ws5Var3 = this.k0;
                        if (ws5Var3 != null) {
                        }
                        this.n0.getClass();
                        if (lwb.G1) {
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
                if (tpbVar8 != null) {
                }
                dm8Var = this.F1;
                if (dm8Var != null) {
                }
                if (this.s1.f) {
                }
                this.O0.c();
                this.A0 = 0L;
                this.C0 = false;
                tpbVar3 = this.s1.b;
                if (tpbVar3 != null) {
                }
                qm8 qm8Var2 = this.G0;
                w51Var = w51.x;
                if (w51Var != null) {
                    w51Var.b();
                }
                this.o0.J();
                a0();
                z7 = true;
                if (z7) {
                }
                this.S0.setOnSubtitleClick(null);
                this.t3 = 0;
                L0(this.f1, false, this.s1.f);
                tpbVar4 = this.s1.b;
                if (tpbVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                ws5Var = this.j0;
                if (ws5Var != null) {
                }
                ws5Var2 = this.k0;
                if (ws5Var2 != null) {
                }
                in8 in8Var92 = this.s1;
                storyItem8 = in8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.s1.l();
                in8Var = this.s1;
                if (!in8Var.g) {
                }
                lwb lwbVar102 = ((cwb) fn8Var).d;
                lwbVar102.c1 = false;
                lwbVar102.U();
                in8 in8Var102 = this.s1;
                if (in8Var102.f) {
                }
                if (z8 != this.k1) {
                }
                linearLayout = this.K1;
                if (linearLayout != null) {
                }
                if (this.G2) {
                }
                b32Var = this.G1;
                if (b32Var != null) {
                }
                vr2Var = this.B1;
                if (vr2Var != null) {
                }
                sx7Var = this.E1;
                if (sx7Var != null) {
                }
                if (this.D1 != null) {
                }
                in8Var2 = this.s1;
                if (in8Var2.f) {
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
                in8 in8Var1422 = this.s1;
                tpbVar5 = in8Var1422.b;
                if (tpbVar5 == null) {
                }
                this.F3 = false;
                this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -cn.M(44.0f) : 0.0f);
                if (z7) {
                }
                tpbVar6 = this.s1.b;
                if (tpbVar6 == null) {
                }
                if (this.N1 != null) {
                }
                hn8 hn8Var22 = this.b1;
                this.n0.getClass();
                hn8Var22.a(lwb.G1, false);
                if (this.o1) {
                }
                if (this.g1) {
                }
                ai0 ai0Var22 = this.S0.b;
                mpb mpbVar322 = this.n0.R0;
                ai0Var22.setPadding(0, 0, (mpbVar322 != null || mpbVar322.g() == this.r1) ? 0 : cn.M(56.0f), 0);
                pq7.v1(this.g2).o4.l(this.s1.a);
                if (!z) {
                }
                ws5Var3 = this.k0;
                if (ws5Var3 != null) {
                }
                this.n0.getClass();
                if (lwb.G1) {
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
        in8 in8Var72 = this.s1;
        TL_stories.StoryItem storyItem172 = in8Var72.a;
        tpb tpbVar92 = in8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (tpbVar92 == null || (bsbVar = tpbVar92.c) == null) ? 0 : bsbVar.f) == (storyItem12 == null ? storyItem12.id : (tpbVar8 == null || (bsbVar2 = tpbVar8.c) == null) ? 0 : bsbVar2.f)) {
        }
        if (z21) {
        }
        lwbVar = this.n0;
        if (lwbVar != null) {
            i6 = this.t3;
            groupCall = fn6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (tpbVar8 != null) {
        }
        dm8Var = this.F1;
        if (dm8Var != null) {
        }
        if (this.s1.f) {
        }
        this.O0.c();
        this.A0 = 0L;
        this.C0 = false;
        tpbVar3 = this.s1.b;
        if (tpbVar3 != null) {
        }
        qm8 qm8Var22 = this.G0;
        w51Var = w51.x;
        if (w51Var != null) {
        }
        this.o0.J();
        a0();
        z7 = true;
        if (z7) {
        }
        this.S0.setOnSubtitleClick(null);
        this.t3 = 0;
        L0(this.f1, false, this.s1.f);
        tpbVar4 = this.s1.b;
        if (tpbVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        ws5Var = this.j0;
        if (ws5Var != null) {
        }
        ws5Var2 = this.k0;
        if (ws5Var2 != null) {
        }
        in8 in8Var922 = this.s1;
        storyItem8 = in8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.s1.l();
        in8Var = this.s1;
        if (!in8Var.g) {
        }
        lwb lwbVar1022 = ((cwb) fn8Var).d;
        lwbVar1022.c1 = false;
        lwbVar1022.U();
        in8 in8Var1022 = this.s1;
        if (in8Var1022.f) {
        }
        if (z8 != this.k1) {
        }
        linearLayout = this.K1;
        if (linearLayout != null) {
        }
        if (this.G2) {
        }
        b32Var = this.G1;
        if (b32Var != null) {
        }
        vr2Var = this.B1;
        if (vr2Var != null) {
        }
        sx7Var = this.E1;
        if (sx7Var != null) {
        }
        if (this.D1 != null) {
        }
        in8Var2 = this.s1;
        if (in8Var2.f) {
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
        in8 in8Var14222 = this.s1;
        tpbVar5 = in8Var14222.b;
        if (tpbVar5 == null) {
        }
        this.F3 = false;
        this.g0.setTranslationX(this.c0.getVisibility() != 0 ? -cn.M(44.0f) : 0.0f);
        if (z7) {
        }
        tpbVar6 = this.s1.b;
        if (tpbVar6 == null) {
        }
        if (this.N1 != null) {
        }
        hn8 hn8Var222 = this.b1;
        this.n0.getClass();
        hn8Var222.a(lwb.G1, false);
        if (this.o1) {
        }
        if (this.g1) {
        }
        ai0 ai0Var222 = this.S0.b;
        mpb mpbVar3222 = this.n0.R0;
        ai0Var222.setPadding(0, 0, (mpbVar3222 != null || mpbVar3222.g() == this.r1) ? 0 : cn.M(56.0f), 0);
        pq7.v1(this.g2).o4.l(this.s1.a);
        if (!z) {
        }
        ws5Var3 = this.k0;
        if (ws5Var3 != null) {
        }
        this.n0.getClass();
        if (lwb.G1) {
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
        if (pq7.v1(this.g2).A2()) {
            i5.b(this.g2);
            return;
        }
        int i = yxa.Z;
        if (i <= 0 || !this.O2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        yxa.Z = i2;
        yxa.R(i2);
        ef efVar = new ef(0, this.f0, getContext());
        efVar.setTitle(xo6.M0(2131744335, null));
        efVar.n(xo6.M0(2131744336, null));
        String M0 = xo6.M0(2131746306, null);
        qf qfVar = new qf(runnable, (byte) 15);
        efVar.p0 = M0;
        efVar.q0 = qfVar;
        String M02 = xo6.M0(2131752532, null);
        qf8 qf8Var = new qf8((byte) 8);
        efVar.r0 = M02;
        efVar.s0 = qf8Var;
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
        String o = rl4.o(max, max, "_");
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
            ((kl9) arrayList.get(i6)).b(false);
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
                    K0((tpb) arrayList14.get(i - arrayList2.size()), imageReceiver, o);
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
                    tpb s = this.w1.s(j, storyItem3);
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
                        int i10 = (messageMedia == null || !fi7.W4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.X(xz5.g(str4), o.concat("_pframe"), xz5.g(storyItem3.firstFramePath), o, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = o;
                                imageReceiver.Y(xz5.g(str4), str5, null, null, null, 0L, null, null, 0);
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
                                TLRPC.PhotoSize y = ok4.y(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                xz5 b = xz5.b(upb.B(this.g2, storyItem3));
                                String concat = o.concat("_pframe");
                                xz5 c = xz5.c(y, storyItem3.media.getDocument());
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
                                    TLRPC.PhotoSize y2 = ok4.y(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    ok4.w(800, photo.sizes);
                                    imageReceiver2.X(null, null, xz5.i(y2, photo), o, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !fi7.W4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = upb.B(this.g2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = ok4.I(this.g2).H(storyItem);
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
                            sb2.append(URLEncoder.encode(ok4.D(B), "UTF-8"));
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
                            arrayList7.add(Uri.parse("tg://" + ok4.t(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (mx3.d()) {
                                            ok4.I(this.g2).a0(B, storyItem, 1, 1);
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
                                kl9 kl9Var = new kl9(this);
                                kl9Var.e(pm9.d(tL_mediaAreaSuggestedReaction.reaction));
                                kl9Var.b(this.E0);
                                arrayList10 = arrayList5;
                                arrayList10.add(kl9Var);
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
        cwb cwbVar = (cwb) this.u1;
        lwb lwbVar = cwbVar.d;
        if (yxa.j() && yxa.b()) {
            boolean z2 = lwbVar.K0;
            ArrayList arrayList17 = lwbVar.P0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((kwb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                kwb kwbVar = new kwb(lwbVar, lwbVar.G0, lwbVar.F0);
                kwbVar.setOnSeekUpdate(new rpb(cwbVar, kwbVar, (byte) 24));
                kwbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                kwbVar.document = document;
                if (document != null) {
                    bm4.M.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = bm4.L;
                }
                kwbVar.preparePlayer(uri, lwb.G1, lwb.E1);
                arrayList17.add(kwbVar);
                if (arrayList17.size() > 2) {
                    ((kwb) arrayList17.remove(i13)).release(null);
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
        gn8 gn8Var = this.S0;
        le0 le0Var = this.R0;
        if (j >= 0) {
            this.g1 = j == hwc.h(this.g2).e();
            TLRPC.User a2 = pq7.v1(this.g2).a2(Long.valueOf(this.f1));
            TL_account.RequirementToContact S2 = pq7.v1(this.g2).S2(this.f1);
            this.j1 = !hwc.h(this.g2).p() && (S2 instanceof TL_account.requirementToContactPremium);
            this.l1 = km3.j(S2);
            le0Var.q(a2);
            gn8Var.a.getImageReceiver().T(a2, le0Var, null);
            L0(this.f1, true, false);
        } else {
            this.g1 = false;
            this.h1 = true;
            if (this.w1.g(j)) {
                this.f3 = true;
            } else {
                boolean z = g41.a;
            }
            TLRPC.Chat N0 = pq7.v1(this.g2).N0(Long.valueOf(-this.f1));
            boolean V = hh2.V(N0);
            this.i1 = !V;
            if (!V && pq7.v1(this.g2).O0(-this.f1) == null) {
                et7.a0(this.g2).H0(-this.f1, true, new CountDownLatch(1), false, false, 0);
            }
            this.j1 = this.i1 && !hh2.q(N0);
            this.l1 = pq7.v1(this.g2).P1(this.f1);
            le0Var.p(N0);
            gn8Var.a.getImageReceiver().T(N0, le0Var, null);
            L0(this.f1, true, false);
        }
        if (this.o1 && (this.g1 || this.h1)) {
            upb upbVar = this.w1;
            long j2 = this.f1;
            mv6 mv6Var = upbVar.m;
            l6d l6dVar = (l6d) mv6Var.f(j2);
            if (l6dVar == null) {
                l6dVar = new l6d(upbVar.a, j2, upbVar);
                mv6Var.k(j2, l6dVar);
            }
            l6dVar.b(true);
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
        qm8 qm8Var = this.G0;
        lwb lwbVar = this.n0;
        int i2 = 8;
        in8 in8Var = this.s1;
        if (z2) {
            l0();
            if (this.F1 == null && (this.i1 || in8Var.f)) {
                f0();
            }
            if (this.F1 != null) {
                TLRPC.Chat N02 = pq7.v1(this.g2).N0(Long.valueOf(-this.f1));
                dm8 dm8Var = this.F1;
                if (in8Var.f || (!u0() && this.i1 && (hh2.q(N02) || hh2.s0(N02)))) {
                    i2 = 0;
                }
                dm8Var.setVisibility(i2);
                dm8 dm8Var2 = this.F1;
                boolean z3 = in8Var.f;
                p0(true);
                dm8Var2.a2(z3);
                this.F1.h2(in8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                t04 editField = this.F1.getEditField();
                long j3 = this.f1;
                TL_stories.StoryItem storyItem = in8Var.a;
                lwbVar.getClass();
                editField.setText(lwb.y(j3, storyItem));
                this.F1.S1(this.g2, this.f1);
                this.F1.J2(N02, null);
            }
            jp jpVar = this.u0;
            cb3 cb3Var = this.f0;
            if (jpVar == null) {
                jp jpVar2 = new jp(false, false, false);
                this.u0 = jpVar2;
                lm8 lm8Var = this.h0;
                jpVar2.setCallback(lm8Var);
                this.u0.u(cb3Var.h(l8c.A6));
                this.u0.w(cn.M(14.0f));
                this.w0 = new io(lm8Var);
            }
            lm8 lm8Var2 = this.t0;
            if (lm8Var2 != null && this.v0 == null) {
                jp jpVar3 = new jp(false, false, false);
                this.v0 = jpVar3;
                jpVar3.setCallback(lm8Var2);
                this.v0.u(cb3Var.h(l8c.A6));
                this.v0.w(cn.M(14.0f));
                this.x0 = new io(lm8Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.e1 = getStoriesCount();
            qm8Var.invalidate();
            invalidate();
        } else if (this.g1) {
            l0();
            boolean z4 = in8Var.f;
            lm8 lm8Var3 = this.A1;
            if (z4) {
                lm8Var3.setVisibility(8);
                if (this.F1 == null) {
                    f0();
                }
                this.F1.setVisibility(0);
            } else {
                lm8Var3.setVisibility(0);
                dm8 dm8Var3 = this.F1;
                if (dm8Var3 != null) {
                    dm8Var3.setVisibility(8);
                }
            }
            dm8 dm8Var4 = this.F1;
            if (dm8Var4 != null) {
                boolean z5 = in8Var.f;
                p0(true);
                dm8Var4.a2(z5);
                this.F1.h2(in8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.d1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(lwbVar.S0));
                    if (indexOf < 0 && !this.d1.isEmpty()) {
                        if (lwbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (lwbVar.S0 < ((Integer) y50.g(1, this.d1)).intValue()) {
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
            qm8Var.invalidate();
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
                this.K1.setVisibility(((!this.j1 || in8Var.f) && !this.k1) ? 8 : 0);
            }
            csb csbVar = this.N1;
            if (csbVar != null) {
                csbVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            dm8 dm8Var5 = this.F1;
            if (dm8Var5 != null) {
                dm8Var5.setVisibility((u0() || uwc.C(this.f1)) ? 8 : 0);
                dm8 dm8Var6 = this.F1;
                boolean z6 = in8Var.f;
                p0(true);
                dm8Var6.a2(z6);
                this.F1.h2(in8Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                t04 editField2 = this.F1.getEditField();
                long j4 = this.f1;
                TL_stories.StoryItem storyItem2 = in8Var.a;
                lwbVar.getClass();
                editField2.setText(lwb.y(j4, storyItem2));
                this.F1.S1(this.g2, this.f1);
                TLRPC.UserFull b2 = pq7.v1(this.g2).b2(this.f1);
                if (b2 != null) {
                    this.F1.J2(null, b2);
                } else {
                    pq7.v1(this.g2).j3(pq7.v1(this.g2).a2(Long.valueOf(this.f1)), this.d2, false, null);
                }
            }
            this.e1 = getStoriesCount();
            lm8 lm8Var4 = this.A1;
            if (lm8Var4 != null) {
                lm8Var4.setVisibility(8);
            }
            qm8Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.k1;
        TextView textView = this.L1;
        if (z) {
            if (textView != null) {
                textView.setText(xo6.M0(2131748459, null));
            }
            TextView textView2 = this.M1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(xo6.M0(this.i1 ? 2131744112 : 2131743940, null));
        }
        TextView textView3 = this.M1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.M1.setText(xo6.M0(2131743939, null));
        }
    }

    public final void Z() {
        um8 um8Var = this.o0;
        if (um8Var.c0.w()) {
            um8Var.c0.e(false);
        }
    }

    public final void Z0() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.d1;
        lwb lwbVar = this.n0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.a1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((tpb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == lwbVar.S0) {
                        this.n1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.d1.indexOf(Integer.valueOf(lwbVar.S0));
            if (indexOf < 0 && !this.d1.isEmpty()) {
                if (lwbVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (lwbVar.S0 < ((Integer) y50.g(1, this.d1)).intValue()) {
                    indexOf = this.d1.size() - 1;
                }
            }
            this.n1 = i + indexOf;
        } else {
            int i3 = lwbVar.h1.get(this.f1, -1);
            this.n1 = i3;
            if (i3 == -1 && !lwbVar.Q0 && (peerStories = this.Y0) != null && peerStories.max_read_id > 0) {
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
            ((cwb) this.u1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.h3;
        if (c8Var == null || this.g3 == null || c8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(lwb.E1 - 0.2f) < 0.05f) {
                this.h3.setSubtext(xo6.M0(2131743017, null));
            } else if (Math.abs(lwb.E1 - 0.5f) < 0.05f) {
                this.h3.setSubtext(xo6.M0(2131743019, null));
            } else if (Math.abs(lwb.E1 - 1.0f) < 0.05f) {
                this.h3.setSubtext(xo6.M0(2131743020, null));
            } else if (Math.abs(lwb.E1 - 1.5f) < 0.05f) {
                this.h3.setSubtext(xo6.M0(2131743021, null));
            } else {
                float abs = Math.abs(lwb.E1 - 2.0f);
                c8 c8Var2 = this.h3;
                if (abs < 0.05f) {
                    c8Var2.setSubtext(xo6.M0(2131743018, null));
                } else {
                    c8Var2.setSubtext(xo6.a0(null, null, 2131743022, j8b.a(lwb.E1).concat("x")));
                }
            }
        }
        this.g3.G0(z, lwb.E1);
    }

    public final void b0(boolean z) {
        if (this.F1 != null && this.J2 && this.E0) {
            rl8 rl8Var = this.s3;
            cn.r(rl8Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.w1.B;
            this.F1.R(true);
            boolean z2 = this.j1;
            in8 in8Var = this.s1;
            if ((z2 && !in8Var.f) || this.k1) {
                this.O2 = false;
                this.F1.setEnabled(false);
                this.F1.c2(" ", z);
                return;
            }
            if (this.l1 > 0) {
                this.O2 = false;
                this.F1.setEnabled(true);
                this.F1.c2(djb.b1(xo6.a0(null, null, 2131743372, xo6.E(this.l1, ','))), z);
                return;
            }
            if (!in8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.g2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.O2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.g2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.F1.getEditField().getPaint().measureText(xo6.a0(null, null, 2131744338, String.format(locale, "%02d:%02d", 99, 99)));
                    this.F1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.F1.getEditField().getMeasuredWidth();
                    dm8 dm8Var = this.F1;
                    if (f >= measuredWidth) {
                        String a0 = xo6.a0(null, null, 2131744338, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        dm8Var.e = a0;
                        dm8Var.f = format;
                        dm8Var.F2(z);
                    } else {
                        dm8Var.c2(xo6.a0(null, null, 2131744339, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    cn.h3(rl8Var, 1000L);
                    return;
                }
            }
            this.O2 = false;
            this.F1.setEnabled(true);
            boolean z3 = in8Var.f;
            dm8 dm8Var2 = this.F1;
            if (!z3) {
                dm8Var2.c2(xo6.M0(this.i1 ? 2131745809 : 2131745814, null), z);
                return;
            }
            long starsPrice = dm8Var2.getStarsPrice();
            dm8 dm8Var3 = this.F1;
            if (starsPrice <= 0) {
                dm8Var3.c2(xo6.M0(2131751928, null), z);
                return;
            }
            dm8Var3.c2(djb.h1(false, xo6.a0(null, null, 2131751927, xo6.E((int) starsPrice, ',')), this.F1.r7), z);
            pr2 pr2Var = this.F1.r7[0];
            if (pr2Var != null) {
                pr2Var.K = 0.9f;
            }
        }
    }

    public final void b1() {
        TL_stories.PeerStories x;
        mpb mpbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.Z0;
        arrayList.clear();
        lwb lwbVar = this.n0;
        if (!lwbVar.Q0) {
            ArrayList arrayList2 = this.d1;
            int i = 0;
            ArrayList arrayList3 = this.a1;
            if (arrayList2 != null && (mpbVar = lwbVar.R0) != null) {
                if (mpbVar instanceof gpb) {
                    arrayList3.clear();
                    ArrayList E = pq7.v1(this.g2).R1().E(this.f1);
                    String str = ((gpb) lwbVar.R0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            tpb tpbVar = (tpb) E.get(i2);
                            bsb bsbVar = tpbVar.c;
                            if (bsbVar != null && !bsbVar.g && TextUtils.equals(bsbVar.K0, str)) {
                                arrayList3.add(tpbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.d1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    fi7 f = lwbVar.R0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (lwbVar.R0 != null) {
                while (i < lwbVar.R0.i.size()) {
                    arrayList.add(((fi7) lwbVar.R0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = lwbVar.T0;
                if (peerStories == null || km3.n(peerStories.peer) != this.f1) {
                    x = this.w1.x(this.f1);
                    this.Y0 = x;
                    if (x == null) {
                        x = this.w1.y(this.f1);
                        this.Y0 = x;
                    }
                } else {
                    x = lwbVar.T0;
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
        } else if (!lwbVar.V0) {
            arrayList.add(lwbVar.W0);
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
            bm9 bm9Var = this.V2;
            if (i > 0) {
                cn.x1(bm9Var.getReactionsWindow().c);
                return true;
            }
            bm9Var.getReactionsWindow().d();
            return true;
        }
        om8 om8Var = this.N0;
        if (om8Var != null) {
            ws5 ws5Var = om8Var.c;
            if (ws5Var != null) {
                ws5Var.f(true);
                om8Var.c = null;
            }
            om8Var.b = null;
            om8Var.invalidate();
            om8Var.b(false);
        }
        um8 um8Var = this.o0;
        if (um8Var.c0.w()) {
            um8Var.c0.e(false);
            return true;
        }
        ws5 ws5Var2 = this.j0;
        if (ws5Var2 != null) {
            ws5Var2.f(true);
        }
        ws5 ws5Var3 = this.k0;
        if (ws5Var3 != null) {
            ws5Var3.f(true);
        }
        xs5 xs5Var = this.A2;
        if (xs5Var != null) {
            xs5Var.a();
        }
        en8 en8Var = this.X0;
        if (en8Var != null && en8Var.a) {
            en8Var.a();
            return true;
        }
        dm8 dm8Var = this.F1;
        if (dm8Var != null && dm8Var.b1()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
            boolean z = this.F1.g1;
            ef efVar = alertDialog$Builder.a;
            if (z) {
                efVar.V = xo6.M0(2131751318, null);
                efVar.X = xo6.M0(2131751319, null);
            } else {
                efVar.V = xo6.M0(2131751315, null);
                efVar.X = xo6.M0(2131751316, null);
            }
            alertDialog$Builder.j(xo6.M0(2131751317, null), new pl8(this, b));
            alertDialog$Builder.g(xo6.M0(2131751694, null), null);
            ((cwb) this.u1).h(efVar);
            return true;
        }
        bm9 bm9Var2 = this.J1;
        if (bm9Var2 != null && bm9Var2.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
            this.J1.getReactionsWindow().d();
            return true;
        }
        dm8 dm8Var2 = this.F1;
        if (dm8Var2 != null && dm8Var2.Z0()) {
            int i2 = this.c2;
            dm8 dm8Var3 = this.F1;
            if (i2 > 0) {
                cn.x1(dm8Var3.getEmojiView());
                return true;
            }
            dm8Var3.R0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < cn.M(20.0f)) {
            if (um8Var.getVisibility() != 0 || um8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            um8Var.D();
            this.K2 = false;
            this.G0.invalidate();
            return true;
        }
        dm8 dm8Var4 = this.F1;
        if (dm8Var4 != null) {
            long j = this.f1;
            TL_stories.StoryItem storyItem = this.s1.a;
            Editable editText = dm8Var4.getEditText();
            this.n0.getClass();
            lwb.N(j, storyItem, editText);
        }
        cn.x1(this.F1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        s22 s22Var;
        boolean z2;
        int i2;
        in8 in8Var = this.s1;
        TL_stories.StoryItem storyItem = in8Var.a;
        if (storyItem == null) {
            storyItem = in8Var.c;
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
            lwb lwbVar = this.n0;
            lm8 lm8Var = this.h0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.e2.setText(lwbVar.R0 == null ? xo6.M0(2131747689, null) : xo6.M0(2131747688, null));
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
                        TLObject e2 = pq7.v1(this.g2).e2(storyItem.views.recent_viewers.get(i4).longValue());
                        if (e2 != null) {
                            this.f2.b(i5, this.g2, e2);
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
                        s22Var = this.f2;
                        if (i6 >= i) {
                            break;
                        }
                        s22Var.b(i6, this.g2, null);
                        i6++;
                    }
                    s22Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        pr2 pr2Var = new pr2(R.drawable.mini_views_likes, 0);
                        pr2Var.y = -53704;
                        pr2Var.n = cn.M(0.2f);
                        spannableStringBuilder.setSpan(pr2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        pr2 pr2Var2 = new pr2(R.drawable.mini_repost_story, 0);
                        pr2Var2.y = -14161823;
                        pr2Var2.n = cn.M(0.2f);
                        spannableStringBuilder.setSpan(pr2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.e2.setText(spannableStringBuilder);
                    s22 s22Var2 = this.f2;
                    if (i5 == 0) {
                        s22Var2.setVisibility(8);
                        this.e2.setTranslationX(cn.M(16.0f));
                    } else {
                        s22Var2.setVisibility(0);
                        this.e2.setTranslationX(cn.M(10.0f) + ds1.i(i5, 1, cn.M(20.0f), cn.M(24.0f) + cn.M(13.0f)));
                    }
                    this.j2.setVisibility(0);
                }
                lm8Var.getLayoutParams().width = cn.M(40.0f);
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
            TLRPC.Chat N0 = pq7.v1(this.g2).N0(Long.valueOf(-this.f1));
            if (!(this.i1 && (hh2.q(N0) || hh2.s0(N0))) && storyItem.views.views_count > 0) {
                this.e2.setText(lwbVar.R0 == null ? xo6.M0(2131747689, null) : xo6.M0(2131747688, null));
                this.e2.setTranslationX(cn.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new pr2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) cn.p0(storyItem.views.views_count, 0));
                this.e2.setText(spannableStringBuilder2);
            } else {
                this.e2.setText("");
            }
            lm8Var.getLayoutParams().width = (int) (cn.M(40.0f) + (this.y0 ? this.u0.d + cn.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin = cn.M(40.0f) + lm8Var.getLayoutParams().width;
            lm8 lm8Var2 = this.t0;
            if (lm8Var2 != null) {
                lm8Var2.getLayoutParams().width = (int) (cn.M(40.0f) + (this.z0 ? this.v0.d + cn.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin += lm8Var2.getLayoutParams().width;
                lm8Var2.requestLayout();
            }
            this.A1.requestLayout();
            lm8Var.requestLayout();
            this.f2.setVisibility(8);
            this.j2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = in8Var.a;
            om8 om8Var = this.N0;
            if (storyItem2 == null) {
                om8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < om8Var.getChildCount(); i8++) {
                if (om8Var.getChildAt(i8) instanceof aub) {
                    ((aub) om8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.m2 == null) {
            f71 f71Var = new f71(this, getContext(), this.f0);
            this.m2 = f71Var;
            f71Var.g3 = new hm8(this);
            f71Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            f71 f71Var2 = this.m2;
            f71Var2.a1 = true;
            f71Var2.u0();
            f71 f71Var3 = this.m2;
            f71Var3.b1 = new im8(this);
            f71Var3.i0().setText(this.F1.getFieldText());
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
        throw new UnsupportedOperationException("Method not decompiled: jn8.d1():void");
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fn6 fn6Var;
        int i3 = j38.E5;
        lwb lwbVar = this.n0;
        boolean z = false;
        if (i == i3 || (i == j38.G5 && lwbVar.R0 == objArr[0])) {
            fn8 fn8Var = this.u1;
            if (fn8Var == null || !((cwb) fn8Var).d.K0) {
                if (this.o1) {
                    b1();
                    if (this.e1 == 0) {
                        if (this.i2) {
                            return;
                        }
                        this.i2 = true;
                        ((cwb) this.u1).j();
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
                TL_stories.PeerStories peerStories = lwbVar.T0;
                if (peerStories != null) {
                    this.w1.U(peerStories, true);
                } else {
                    long j = this.f1;
                    if (j != 0) {
                        upb upbVar = this.w1;
                        TL_stories.PeerStories x = upbVar.x(j);
                        if (x == null) {
                            x = upbVar.y(j);
                            z = true;
                        }
                        upbVar.U(x, z);
                    }
                }
                c8 c8Var = this.W0;
                if (c8Var != null) {
                    c8Var.animate().alpha((this.w1.L(this.f1) && this.s1.e && !yxa.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == j38.s3) {
            W0(false);
            return;
        }
        if (i == j38.r4) {
            this.o0.e0.invalidate();
            return;
        }
        if (i == j38.M5) {
            b0(true);
            return;
        }
        if (i == j38.e3) {
            zz n = pq7.v1(this.g2).R1().n();
            if (n == null || !n.a(this.g2, 1) || this.u1 == null) {
                return;
            }
            mx0 mx0Var = new mx0(this, (byte) 9);
            Context X = cn.X(getContext());
            if (X == null) {
                X = LaunchActivity.O1;
            }
            ((cwb) this.u1).h(new rh6(n.b(), this.g2, null, X, mx0Var));
            return;
        }
        if (i == j38.o3) {
            TL_account.RequirementToContact S2 = pq7.v1(this.g2).S2(this.f1);
            boolean z2 = this.f1 >= 0 && !hwc.h(this.g2).p() && (S2 instanceof TL_account.requirementToContactPremium);
            if (this.j1 == z2 && this.l1 == km3.j(S2)) {
                return;
            }
            this.j1 = z2;
            this.l1 = km3.j(S2);
            W0(false);
            b0(true);
            return;
        }
        if (i == j38.V) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.f1 == (-((TLRPC.ChatFull) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != j38.H2) {
            if (i == j38.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (lwbVar == null || (fn6Var = lwbVar.E0) == null || fn6Var.j() != longValue) {
            return;
        }
        W0(false);
        dm8 dm8Var = this.F1;
        if (dm8Var != null) {
            dm8Var.R(true);
            this.F1.O2(true);
            b0(true);
        }
        yl8 yl8Var = this.p0;
        if (yl8Var != null) {
            fn6 fn6Var2 = yl8Var.T;
            if (yl8Var.L != (fn6Var2 != null ? fn6Var2.m() : 0L)) {
                yl8Var.e.O(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tz1 tz1Var;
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
        lm8 lm8Var = this.h0;
        if (z) {
            float measuredWidth = (lm8Var.getMeasuredWidth() / 2.0f) + lm8Var.getX() + linearLayout.getX();
            float measuredHeight = (lm8Var.getMeasuredHeight() / 2.0f) + lm8Var.getY() + linearLayout.getY();
            int M = cn.M(24.0f);
            float f = M / 2.0f;
            float V1 = cn.V1(this.a3, measuredWidth - f, m93.g.getInterpolation(this.Z2));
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
            float measuredWidth2 = (lm8Var.getMeasuredWidth() / 2.0f) + lm8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (lm8Var.getMeasuredHeight() / 2.0f) + lm8Var.getY() + linearLayout.getY();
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
        dm8 dm8Var = this.F1;
        if (dm8Var != null) {
            tz1 tz1Var2 = dm8Var.q2;
            tz1 tz1Var3 = dm8Var.r2;
            if (dm8Var.getAlpha() == 0.0f || (tz1Var = dm8Var.i1) == null || tz1Var.getParent() == null || dm8Var.i1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(dm8Var.i1.getX() + tz1Var2.getX() + tz1Var3.getX() + dm8Var.getX(), dm8Var.i1.getY() + tz1Var2.getY() + tz1Var3.getY() + dm8Var.getY());
            if (dm8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, dm8Var.getMeasuredWidth(), dm8Var.getMeasuredHeight(), (int) (dm8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            dm8Var.i1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lb5 lb5Var;
        float M;
        if (view == this.H2) {
            canvas.save();
            canvas.clipRect(0.0f, this.H2.getY(), getMeasuredWidth(), this.H2.getY() + this.H2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        dm8 dm8Var = this.F1;
        Paint paint = this.R1;
        lm8 lm8Var = this.h0;
        hn8 hn8Var = this.b1;
        if (view == dm8Var) {
            float f = this.U1;
            in8 in8Var = this.s1;
            if (f > 0.0f && !in8Var.f) {
                hn8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), hn8Var.l);
            }
            RectF rectF = hn8Var.h;
            RectF rectF2 = hn8Var.i;
            RectF rectF3 = hn8Var.j;
            rectF.set(this.F1.getX(), this.F1.getY() + this.F1.getAnimatedTop() + cn.M(1.33f), this.F1.getX() + this.F1.getMeasuredWidth(), this.F1.getY() + this.F1.getMeasuredHeight());
            float M2 = cn.M(40.0f);
            if (in8Var.f) {
                M = cn.M(46.0f);
                M2 = cn.M(46.0f);
                sx7 sx7Var = this.E1;
                if (sx7Var != null && sx7Var.getVisibility() == 0) {
                    M2 += cn.M(46.0f);
                }
            } else {
                if (this.w2) {
                    M2 += cn.M(46.0f);
                }
                if (this.x2 && this.h1) {
                    M2 += cn.M(46.0f);
                }
                if (lm8Var != null && lm8Var.getVisibility() == 0) {
                    M2 = (M2 - cn.M(40.0f)) + lm8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(cn.M(10.0f) + M, ((this.F1.getY() + this.F1.getMeasuredHeight()) - cn.M(5.0f)) - cn.M(38.0f), (getMeasuredWidth() - cn.M(10.0f)) - M2, (this.F1.getY() + this.F1.getMeasuredHeight()) - cn.M(5.0f));
            this.F1.setTranslationX((1.0f - this.U1) * M);
            this.F1.getEditField().setTranslationY(rl4.z(1.0f, this.U1, -cn.M(2.0f), this.F1.getMeasuredHeight() > cn.M(50.0f) ? ((1.0f - this.U1) * (this.F1.getMeasuredHeight() - cn.M(50.0f))) + 0.0f : 0.0f));
            float M3 = cn.M(50.0f) / 2.0f;
            cn.Z1(this.U1, rectF2, hn8Var.h, rectF3);
            io0 io0Var = this.P1;
            if (io0Var != null) {
                io0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                io0Var.s(M3);
                io0Var.setAlpha((int) ((1.0f - this.H3) * (1.0f - this.V1) * 255.0f * getHideInterfaceAlpha()));
                io0Var.draw(canvas);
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
            if (dm8Var != null && dm8Var.a1(view)) {
                float M4 = cn.M(30.0f);
                RectF rectF4 = hn8Var.k;
                RectF rectF5 = hn8Var.k;
                rectF4.set(0.0f, view.getY() + cn.M(1.0f), getWidth(), cn.M(20.0f) + getHeight());
                this.E3.rewind();
                this.E3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.E3);
                io0 io0Var2 = this.Q1;
                if (io0Var2 != null) {
                    io0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    io0Var2.t(M4, M4, M4, M4);
                    io0Var2.setAlpha(j38.d4);
                    io0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.J1 || this.F1 == null) {
                if (view == this.V2) {
                    view.setTranslationY((this.s0.getY() + (lm8Var.getY() + (-(r2.getMeasuredHeight() - this.V2.getPaddingBottom())))) - cn.M(18.0f));
                } else {
                    qm8 qm8Var = this.G0;
                    if (view == qm8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (lb5Var = this.k3) != null && !lb5Var.r) {
                        RecordingCanvas j2 = lb5Var.j(getMeasuredWidth(), getMeasuredHeight());
                        j2.drawColor(or2.f(0.2f, -16777216, -1));
                        j2.translate(qm8Var.getX(), qm8Var.getY());
                        view.draw(j2);
                        lb5Var.k();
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
        vr2 vr2Var = new vr2(getContext(), this.l3);
        this.B1 = vr2Var;
        vr2Var.setOnClickListener(new sl8(this, (byte) 5));
        addView(this.B1, mgf.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        cb3 cb3Var = this.f0;
        dm8 dm8Var = new dm8(this, cn.X(getContext()), this, new lx0(cb3Var, (byte) 4));
        this.F1 = dm8Var;
        t04 editField = dm8Var.getEditField();
        editField.getClass();
        l04 l04Var = new l04(editField, (byte) 0);
        editField.x0 = l04Var;
        l04Var.q(true);
        editField.x0.u(editField.B0);
        editField.x0.w(editField.getPaint().getTextSize());
        l04 l04Var2 = new l04(editField, (byte) 1);
        editField.y0 = l04Var2;
        l04Var2.b = 5;
        l04Var2.u(editField.B0);
        editField.y0.w(editField.getPaint().getTextSize());
        this.F1.getEditField().setScaleX(0.0f);
        this.F1.setOverrideKeyboardAnimation(true);
        this.F1.setClipChildren(false);
        this.F1.setDelegate(new em8(this));
        setDelegate(this.F1);
        dm8 dm8Var2 = this.F1;
        dm8Var2.l6 = false;
        dm8Var2.m6 = true;
        if (this.s1.f) {
            dm8Var2.M1(false, false, false);
        } else {
            dm8Var2.M1(true, true, false);
        }
        this.F1.updateColors();
        dm8 dm8Var3 = this.F1;
        dm8Var3.n6 = true;
        addView(dm8Var3, mgf.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.r3 != null) {
            this.F1.O2(false);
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
        b32 b32Var = new b32(getContext(), cb3Var, this.l3, this.j3);
        this.G1 = b32Var;
        b32Var.setOnClickListener(new pl8(this, (byte) 2));
        addView(this.G1, mgf.e(57, j38.W4, 85));
        this.G1.setVisibility(8);
        this.F1.setSideButtonsForAttach(this.G1);
        this.m0 = getChildCount();
    }

    public final void g0() {
        if (this.N1 != null) {
            return;
        }
        csb csbVar = new csb(getContext(), this.f0);
        this.N1 = csbVar;
        csbVar.setOnClickListener(new sl8(this, (byte) 7));
        this.N1.setAlpha(0.0f);
        this.N1.setVisibility(8);
        addView(this.N1, mgf.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        qm8 qm8Var = this.G0;
        Bitmap createBitmap = Bitmap.createBitmap(qm8Var.getWidth(), qm8Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.n1;
    }

    public upb getStoriesController() {
        return pq7.v1(this.g2).R1();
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
        sx7 sx7Var = new sx7(getContext(), this.l3);
        this.E1 = sx7Var;
        sx7Var.setOnClickListener(new sl8(this, (byte) 9));
        sx7 sx7Var2 = this.E1;
        fn6 fn6Var = fn6.Q;
        boolean z = true;
        sx7Var2.b(fn6Var != null && fn6Var.r(), false);
        sx7 sx7Var3 = this.E1;
        fn6 fn6Var2 = fn6.Q;
        if (fn6Var2 != null && !fn6Var2.J) {
            z = false;
        }
        sx7Var3.a(z, false);
        addView(this.E1, mgf.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.D1 != null || getContext() == null) {
            return;
        }
        this.C1 = new sb8(getContext(), this.g2);
        tb8 tb8Var = new tb8(getContext(), this.C1, this.l3);
        this.D1 = tb8Var;
        tb8Var.setOnClickListener(new sl8(this, (byte) 10));
        this.D1.setOnLongClickListener(new ul8(this, (byte) 1));
        addView(this.D1, mgf.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.C1, mgf.d(j38.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        this.L1.setText(xo6.M0(this.i1 ? 2131744112 : 2131743940, null));
        TextView textView2 = new TextView(getContext());
        this.M1 = textView2;
        textView2.setTextColor(-1);
        this.M1.setTextSize(1, 12.0f);
        TextView textView3 = this.M1;
        int M = cn.M(40.0f);
        textView3.setBackground(l8c.h0(M, M, M, M, 452984831, 855638015, 855638015));
        this.M1.setGravity(17);
        anf.a(this.M1);
        this.M1.setText(xo6.M0(2131743939, null));
        this.M1.setPadding(cn.M(7.0f), 0, cn.M(7.0f), 0);
        this.K1.addView(imageView, mgf.t(22, 22, 16, 12, 1, 4, 0));
        this.K1.addView(this.L1, mgf.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.K1.addView(this.M1, mgf.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.F1.addView(this.K1, mgf.d(-1, -1.0f, j38.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.F2 != null) {
            return;
        }
        ac acVar = new ac(getContext(), (byte) 29);
        this.F2 = acVar;
        acVar.setTextSize(1, 14.0f);
        this.F2.setTextColor(or2.f(0.5f, -16777216, -1));
        this.F2.setGravity(19);
        this.F2.setText(xo6.M0(2131743938, null));
        addView(this.F2, mgf.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.A1 != null) {
            return;
        }
        lm8 lm8Var = new lm8(this, getContext(), (byte) 0);
        this.A1 = lm8Var;
        lm8Var.setClickable(true);
        addView(this.A1, mgf.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        eb1 eb1Var = new eb1(this, getContext());
        this.j2 = eb1Var;
        eb1Var.setOnClickListener(new sl8(this, (byte) 8));
        this.A1.addView(this.j2, mgf.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        s22 s22Var = new s22((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.f2 = s22Var;
        s22Var.setAvatarsTextSize(cn.M(18.0f));
        this.A1.addView(this.f2, mgf.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.e2 = textView;
        textView.setTextSize(1, 14.0f);
        this.e2.setTextColor(-1);
        this.A1.addView(this.e2, mgf.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.b1.s);
        eb1 eb1Var2 = this.j2;
        int M = cn.M(15.0f);
        int p = or2.p(-1, j38.E1);
        eb1Var2.setBackground(l8c.h0(M, M, M, M, 0, p, p));
        imageView.setBackground(l8c.L(or2.p(-1, j38.E1), -cn.M(2.0f), -cn.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.s1.f) {
            return;
        }
        boolean p = hwc.h(this.g2).p();
        cb3 cb3Var = this.f0;
        if (p) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, xo6.M0(2131744337, null), false, cb3Var).setOnClickListener(new sl8(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(or2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        zl8 zl8Var = new zl8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, xo6.M0(2131744337, null), false, cb3Var);
        c.setOnClickListener(new sl8(this, (byte) 13));
        c.setIcon(zl8Var);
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
        textView.setText(xo6.M0(2131743900, null));
        int i = l8c.A6;
        cb3 cb3Var = this.f0;
        n9c.X(textView, i, cb3Var);
        TextView textView2 = new TextView(getContext());
        anf.a(textView2);
        textView2.setText(xo6.M0(2131754183, null));
        int i2 = l8c.Bi;
        n9c.X(textView2, i2, cb3Var);
        textView2.setPadding(cn.M(16.0f), cn.M(12.0f), cn.M(16.0f), cn.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(cn.o());
        textView2.setTextSize(1, 15.0f);
        int M = cn.M(8.0f);
        int i3 = l8c.xi;
        int u0 = l8c.u0(i3, cb3Var);
        int p = or2.p(l8c.u0(i2, cb3Var), 30);
        l4a h0 = l8c.h0(M, M, M, M, u0, p, p);
        j9c M2 = n9c.M(i3);
        j9c g = n9c.g(i2, 30);
        textView2.setBackground(h0);
        n9c.j(textView2, h0, M2, g, cb3Var);
        textView2.setOnClickListener(new sl8(this, (byte) 6));
        linearLayout.addView(textView, mgf.o(-1, -2));
        linearLayout.addView(textView2, mgf.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, mgf.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.G0.addView(frameLayout);
        this.E2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = xo6.M0(u0() ? 2131751487 : 2131751410, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(u0() ? 2131751488 : 2131751411, null);
        alertDialog$Builder.j(xo6.M0(2131751521, null), new pl8(this, b));
        alertDialog$Builder.g(xo6.M0(2131752532, null), new qf8((byte) 7));
        ((cwb) this.u1).h(efVar);
        efVar.i();
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0 = true;
        this.I0.H();
        this.K0.H();
        this.J0.H();
        this.P2.H();
        this.R2.H();
        dm8 dm8Var = this.F1;
        if (dm8Var != null) {
            dm8Var.p1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i >= arrayList.size()) {
                j38.f(this.g2).b(this, j38.V);
                j38.f(this.g2).b(this, j38.H2);
                j38.f(this.g2).b(this, j38.E5);
                j38.f(this.g2).b(this, j38.s3);
                j38.f(this.g2).b(this, j38.G5);
                j38.f(this.g2).b(this, j38.M5);
                j38.f(this.g2).b(this, j38.e3);
                j38.f(this.g2).b(this, j38.o3);
                j38.f(this.g2).b(this, j38.E);
                j38.e().b(this, j38.r4);
                return;
            }
            ((kl9) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0 = false;
        this.I0.J();
        this.K0.J();
        this.J0.J();
        this.P2.J();
        this.R2.J();
        dm8 dm8Var = this.F1;
        if (dm8Var != null) {
            dm8Var.o1();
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
                j38.f(this.g2).n(this, j38.V);
                j38.f(this.g2).n(this, j38.H2);
                j38.f(this.g2).n(this, j38.E5);
                j38.f(this.g2).n(this, j38.s3);
                j38.f(this.g2).n(this, j38.G5);
                j38.f(this.g2).n(this, j38.M5);
                j38.f(this.g2).n(this, j38.e3);
                j38.f(this.g2).n(this, j38.o3);
                j38.f(this.g2).n(this, j38.E);
                j38.e().n(this, j38.r4);
                return;
            }
            ((kl9) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        bm9 bm9Var;
        fm8 fm8Var;
        lwb lwbVar = this.n0;
        if (lwbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = cn.m;
        }
        byte b = 0;
        if (this.o1 && this.D2 == null) {
            this.c2 = ((cwb) this.u1).d.t0;
        } else {
            this.c2 = 0;
        }
        int size = lwbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.c2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.c2 < cn.M(20.0f)) {
            this.c2 = 0;
        }
        int i3 = this.c2;
        bm9 bm9Var2 = this.V2;
        if (bm9Var2 == null || bm9Var2.getReactionsWindow() == null || this.V2.getReactionsWindow().r) {
            dm8 dm8Var = this.F1;
            if (dm8Var != null && (dm8Var.Z0() || this.F1.c4)) {
                int measuredHeight = this.F1.getEmojiView().getMeasuredHeight();
                dm8 dm8Var2 = this.F1;
                if (measuredHeight == 0) {
                    i3 = dm8Var2.getEmojiPadding();
                } else if (dm8Var2.r4) {
                    dm8Var2.S();
                    i3 = this.F1.getStickersExpandedHeight();
                } else {
                    i3 = dm8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.V2.getReactionsWindow().c.animate().translationY(-this.c2).setDuration(250L).setInterpolator(kb.w).start();
            i3 = 0;
        }
        boolean z2 = this.Z1;
        int i4 = this.S1;
        gn8 gn8Var = this.S0;
        byte b2 = 1;
        if (i4 != i3) {
            this.Z1 = false;
            in8 in8Var = this.s1;
            if (i3 <= 0 || !this.o1) {
                f = 8.0f;
                dm8 dm8Var3 = this.F1;
                if (dm8Var3 != null) {
                    lwb.N(this.f1, in8Var.a, dm8Var3.getEditText());
                }
            } else {
                this.Z1 = true;
                this.M2 = false;
                this.X1 = i3;
                if (this.J1 == null) {
                    f = 8.0f;
                    bm9 bm9Var3 = new bm9(1, this.g2, new lx0(this.f0, (byte) 6), getContext(), LaunchActivity.R());
                    this.J1 = bm9Var3;
                    bm9Var3.setHint(xo6.M0(this.i1 ? 2131744113 : 2131743950, null));
                    bm9 bm9Var4 = this.J1;
                    bm9Var4.R0 = true;
                    addView(bm9Var4, this.m0, mgf.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.J1.setDelegate(new nm8(this));
                    this.J1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.J1.setFragment(LaunchActivity.R());
                this.J1.setHint(xo6.M0(this.i1 ? 2131744113 : 2131743950, null));
                lm9 lm9Var = lm9.B;
                if (lm9Var != null) {
                    lm9Var.l = true;
                }
                lm9 lm9Var2 = lm9.C;
                if (lm9Var2 != null) {
                    lm9Var2.l = true;
                }
            }
            dm8 dm8Var4 = this.F1;
            if (dm8Var4 != null) {
                dm8Var4.h2(in8Var.f && !p0(true) && this.Z1, true);
            }
            if (this.Z1 && (fm8Var = this.H2) != null) {
                fm8Var.setVisibility(0);
            }
            if (!this.Z1 && (bm9Var = this.J1) != null) {
                bm9Var.k();
            }
            gn8Var.setEnabled(!this.Z1);
            if (this.F1 != null) {
                cn.X3(null, !this.Z1, 0.1f, true, true);
            }
            if (this.o1 && this.Z1) {
                lwb lwbVar2 = ((cwb) this.u1).d;
                if (!lwbVar2.y) {
                    lwbVar2.y = true;
                    lwbVar2.U();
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
            ofFloat.addUpdateListener(new vl8(this, b));
            this.T1.addListener(new bm8(this, b2));
            boolean z3 = this.Z1;
            ValueAnimator valueAnimator2 = this.T1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.T1.setInterpolator(kb.w);
                lwbVar.i();
            } else {
                valueAnimator2.setDuration(500L);
                this.T1.setInterpolator(m93.h);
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
                        canvas.drawColor(or2.p(-1, j38.m1));
                    }
                    byte b3 = 3;
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (in8Var.f) {
                        ws5 ws5Var = this.H1;
                        if (ws5Var != null) {
                            if (!ws5Var.c0) {
                                removeView(ws5Var);
                            }
                        }
                        if (!p0(true) && pq7.f1().getInt("taptostoryhighlighthint", 0) < 3) {
                            pq7.f1().edit().putInt("taptostoryhighlighthint", pq7.f1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            ws5 ws5Var2 = new ws5(getContext(), 3);
                            this.H1 = ws5Var2;
                            ws5Var2.v(xo6.M0(2131748449, null));
                            this.H1.setPadding(cn.M(f), 0, cn.M(f), 0);
                            ws5 ws5Var3 = this.H1;
                            ws5Var3.O = Layout.Alignment.ALIGN_OPPOSITE;
                            ws5Var3.u0 = new bj8(this, ws5Var2, b3);
                            addView(ws5Var3, mgf.e(-1, 100, 87));
                            this.H1.y();
                            d1();
                        }
                    }
                } else {
                    dm8 dm8Var5 = this.F1;
                    if (dm8Var5 != null) {
                        dm8Var5.getEditField().clearFocus();
                    }
                    ws5 ws5Var4 = this.H1;
                    if (ws5Var4 != null) {
                        ws5Var4.f(true);
                    }
                }
                this.Y1 = true;
            } else {
                this.Y1 = false;
            }
        } else {
            f = 8.0f;
        }
        dm8 dm8Var6 = this.F1;
        if (dm8Var6 != null && dm8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.F1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        qm8 qm8Var = this.G0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) qm8Var.getLayoutParams();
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
            qm8Var.setLayoutParams(layoutParams2);
        }
        lm8 lm8Var = this.A1;
        if (lm8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) lm8Var.getLayoutParams();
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
                acVar2.setTextColor(or2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = cn.M(12.0f) + M2 + size2;
                sVar = this.n2;
                if (sVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) sVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = dg9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = cn.M(64.0f) + i3;
                    }
                }
                z = this.b2;
                um8 um8Var = this.o0;
                LinearLayout linearLayout = this.s0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - cn.M(12.0f)) - cn.M(40.0f);
                    int M3 = this.g1 ? cn.M(40.0f) : cn.M(56.0f);
                    ((FrameLayout.LayoutParams) um8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.a2 != this.b2) {
                        um8Var.setLayoutParams((FrameLayout.LayoutParams) um8Var.getLayoutParams());
                    }
                    um8Var.x0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = cn.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) um8Var.getLayoutParams()).bottomMargin = cn.M(f);
                    if (this.a2 != this.b2) {
                        um8Var.setLayoutParams((FrameLayout.LayoutParams) um8Var.getLayoutParams());
                    }
                    um8Var.x0 = cn.M(f);
                }
                this.z2 = true;
                M = cn.M(48.0f);
                if (this.g0.getVisibility() == 0) {
                    M += cn.M(60.0f);
                }
                if (this.c0.getVisibility() == 0) {
                    M += cn.M(40.0f);
                }
                ai0 ai0Var = gn8Var.b;
                TextView[] textViewArr = gn8Var.c;
                layoutParams = (FrameLayout.LayoutParams) ai0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    gn8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.a2 = this.b2;
            }
            acVar2.setTextColor(or2.p(-1, j38.U2));
            layoutParams4.topMargin = ((M2 + size2) - cn.M(12.0f)) - cn.M(40.0f);
        }
        c = 0;
        sVar = this.n2;
        if (sVar != null) {
        }
        z = this.b2;
        um8 um8Var2 = this.o0;
        LinearLayout linearLayout2 = this.s0;
        if (z) {
        }
        this.z2 = true;
        M = cn.M(48.0f);
        if (this.g0.getVisibility() == 0) {
        }
        if (this.c0.getVisibility() == 0) {
        }
        ai0 ai0Var2 = gn8Var.b;
        TextView[] textViewArr2 = gn8Var.c;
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
        fn6 fn6Var;
        TLRPC.Peer l;
        long e = hwc.h(this.g2).e();
        long j = this.f1;
        lwb lwbVar = this.n0;
        if (j >= 0) {
            if (lwbVar == null || (fn6Var = lwbVar.E0) == null || !fn6Var.o()) {
                return false;
            }
            return !z || (l = lwbVar.E0.l()) == null || this.f1 == km3.n(l) || km3.n(l) == e || this.f1 == e;
        }
        fn6 fn6Var2 = lwbVar.E0;
        if (fn6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = fn6Var2.l();
        TLRPC.Chat N0 = pq7.v1(this.g2).N0(Long.valueOf(-this.f1));
        if (lwbVar.E0.o() || hh2.w(14, N0)) {
            return l2 == null || this.f1 == km3.n(l2) || km3.n(l2) == hwc.h(this.g2).e();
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
        qm8 qm8Var = this.G0;
        canvas.scale(i / qm8Var.getMeasuredWidth(), i2 / qm8Var.getMeasuredHeight());
        this.I0.g(canvas);
        canvas.restore();
    }

    public final void r0(utb utbVar, TL_stories.StoryItem storyItem) {
        fn8 fn8Var = this.u1;
        wtb wtbVar = new wtb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.f0);
        wtbVar.N0(utbVar);
        gu1 gu1Var = wtbVar.k1;
        if (gu1Var != null) {
            for (View view : gu1Var.getViewPages()) {
                if (view instanceof rtb) {
                    ((rtb) view).f(false);
                }
            }
        }
        wtbVar.H0(true);
        wtbVar.M1 = new ol8((Object) this, (Object) storyItem, (byte) 1);
        ((cwb) fn8Var).h(wtbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.J1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        ws5 ws5Var;
        u50 u50Var;
        iz izVar;
        if (viewGroup != null) {
            ws5 ws5Var2 = this.j0;
            if ((ws5Var2 == null || !ws5Var2.c0) && ((ws5Var = this.k0) == null || !ws5Var.c0)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        um8 um8Var = this.o0;
                        if (childAt == um8Var) {
                            Rect rect = cn.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                wqb wqbVar = um8Var.e0;
                                if (wqbVar.x == 1.0f && !um8Var.v0) {
                                    if (top > wqbVar.getTranslationY() + (um8Var.u0.getTop() - um8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = cn.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.G0 || (u50Var = this.q2) == null || (izVar = (iz) u50Var.e) == null || !s0(izVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            om8 om8Var = this.N0;
                            if (childAt == om8Var && om8Var.b == null && (f < cn.M(60.0f) || f > viewGroup.getMeasuredWidth() - cn.M(60.0f))) {
                                Matrix matrix = om8Var.e;
                                float[] fArr = om8Var.f;
                                for (int i2 = 0; i2 < om8Var.getChildCount(); i2++) {
                                    View childAt2 = om8Var.getChildAt(i2);
                                    if (childAt2 != om8Var.d && (childAt2 instanceof aub)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                yl8 yl8Var = this.p0;
                                if (childAt == yl8Var) {
                                    b9c b9cVar = yl8Var.f;
                                    ew ewVar = yl8Var.c;
                                    b9c b9cVar2 = yl8Var.f;
                                    b9cVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - yl8Var.getX()) - b9cVar2.getX()), (int) ((f2 - yl8Var.getY()) - b9cVar2.getY()))) {
                                        if (yl8Var.j0) {
                                            continue;
                                        } else if (!this.Z1) {
                                            if (f2 <= yl8Var.r() + yl8Var.getY() && ewVar.H(f, (f2 - yl8Var.getY()) - ewVar.getY()) == null) {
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
                                            dm8 dm8Var = this.F1;
                                            if (dm8Var != null && childAt == dm8Var.getRecordCircle()) {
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
        this.w1 = pq7.v1(i).j0;
        this.O0.b = i;
        bm9 bm9Var = this.J1;
        if (bm9Var != null) {
            bm9Var.setCurrentAccount(i);
            this.J1.m(null, null, true);
        }
        bm9 bm9Var2 = this.V2;
        if (bm9Var2 != null) {
            bm9Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(fn8 fn8Var) {
        this.u1 = fn8Var;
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
                kk7 kk7Var = this.z3;
                if (z) {
                    cn.r(kk7Var);
                    cn.h3(kk7Var, 250L);
                } else {
                    cn.r(kk7Var);
                    lwb lwbVar = ((cwb) this.u1).d;
                    lwbVar.o1 = true;
                    lwbVar.U();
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
        qm8 qm8Var = this.G0;
        float x2 = view.getX() + qm8Var.getX() + x;
        float y = view.getY() + qm8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        mpb mpbVar;
        lwb lwbVar = this.n0;
        return (lwbVar == null || (mpbVar = lwbVar.R0) == null || mpbVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        TLRPC.User a2;
        return u0() && (a2 = pq7.v1(this.g2).a2(Long.valueOf(this.n0.R0.d))) != null && a2.bot && a2.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.H3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-cn.M(8.0f)) * this.H3;
        gn8 gn8Var = this.S0;
        gn8Var.setTranslationY(f);
        gn8Var.setAlpha(1.0f - this.H3);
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
        lm8 lm8Var = this.A1;
        if (lm8Var != null) {
            lm8Var.setTranslationY(cn.M(8.0f) * this.H3);
            this.A1.setAlpha(1.0f - this.H3);
        }
        xtb xtbVar = this.g0;
        if (xtbVar != null) {
            xtbVar.setTranslationY((-cn.M(8.0f)) * this.H3);
            xtbVar.setAlpha(1.0f - this.H3);
        }
        this.o0.setAlpha(1.0f - this.H3);
        fn8 fn8Var = this.u1;
        float f5 = fn8Var == null ? 0.0f : ((cwb) fn8Var).d.Z;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        lm8 lm8Var2 = this.h0;
        if (lm8Var2 != null) {
            lm8Var2.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.r0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        lm8 lm8Var3 = this.t0;
        if (lm8Var3 != null) {
            lm8Var3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        dm8 dm8Var = this.F1;
        if (dm8Var != null) {
            dm8Var.setAlpha(1.0f - this.H3);
            invalidate();
        }
        this.G0.invalidate();
    }

    public final void y0(pm9 pm9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        in8 in8Var = this.s1;
        TL_stories.StoryItem storyItem = in8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && pm9Var == null) {
            V();
            this.w1.i0(this.f1, in8Var.a, null);
        } else if (pm9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(this.g2).r.get("❤");
            if (tL_availableReaction != null) {
                this.T2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = lm9.a();
                xz5 b = xz5.b(document);
                ImageReceiver imageReceiver = this.P2;
                imageReceiver.c0(b, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.U2 = true;
                this.w1.i0(this.f1, in8Var.a, pm9.c(tL_availableReaction));
            }
        } else {
            V();
            this.w1.i0(this.f1, in8Var.a, pm9Var);
        }
        TL_stories.StoryItem storyItem2 = in8Var.a;
        lm8 lm8Var = this.h0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.i0.setReaction(null);
            lm8Var.setContentDescription(xo6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.i0.setReaction(pm9.d(reaction));
            lm8Var.setContentDescription(xo6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.h1 && z2) {
            TL_stories.StoryItem storyItem3 = in8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = in8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = in8Var.a;
        sm9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        c1(true);
    }

    public final void z0() {
        fn6 fn6Var;
        if (this.r3 == null) {
            lwb lwbVar = this.n0;
            if (lwbVar != null && (fn6Var = lwbVar.E0) != null) {
                if (fn6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers O1 = pq7.v1(this.g2).O1(this.f1, true);
            this.r3 = O1;
            dm8 dm8Var = this.F1;
            if (dm8Var == null || O1 == null) {
                return;
            }
            dm8Var.O2(true);
        }
    }
}
