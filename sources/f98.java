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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class f98 extends gla implements fq7 {
    public static final /* synthetic */ int I3 = 0;
    public long A0;
    public j88 A1;
    public zh5 A2;
    public final un A3;
    public long B0;
    public pm2 B1;
    public final sg8 B2;
    public final un B3;
    public boolean C0;
    public oy7 C1;
    public boolean C2;
    public final un C3;
    public boolean D0;
    public py7 D1;
    public v D2;
    public float D3;
    public boolean E0;
    public vk7 E1;
    public FrameLayout E2;
    private final Path E3;
    public boolean F0;
    public d88 F1;
    public k27 F2;
    public boolean F3;
    public final m88 G0;
    public jz1 G1;
    public boolean G2;
    public ValueAnimator G3;
    public final FrameLayout H0;
    public yh5 H1;
    public g88 H2;
    public float H3;
    public final vm I0;
    public ValueAnimator I1;
    public float I2;
    public final ImageReceiver J0;
    public o59 J1;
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
    public final l88 N0;
    public t5b N1;
    public boolean N2;
    public final pw3 O0;
    public ViewPropertyAnimator O1;
    public boolean O2;
    public r2a P0;
    public final zm0 P1;
    public final ImageReceiver P2;
    public float Q0;
    public final zm0 Q1;
    public gn Q2;
    public final md0 R0;
    public final Paint R1;
    public final ImageReceiver R2;
    public final c98 S0;
    public int S1;
    public en S2;
    public final u5b T0;
    public ValueAnimator T1;
    public boolean T2;
    public gti U0;
    public float U1;
    public boolean U2;
    public int V0;
    public float V1;
    public o59 V2;
    public c8 W0;
    public float W1;
    public boolean W2;
    public a98 X0;
    public int X1;
    public float X2;
    public nmc Y0;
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
    public final d98 b1;
    public boolean b2;
    public int b3;
    public final c6 c0;
    public final om9 c1;
    public int c2;
    public int c3;
    public final p39 d0;
    public ArrayList d1;
    public final int d2;
    public r78 d3;
    public final ImageView e0;
    public int e1;
    public TextView e2;
    public float e3;
    public final e53 f0;
    public long f1;
    public az1 f2;
    public boolean f3;
    public final k7b g0;
    public boolean g1;
    public int g2;
    public qg2 g3;
    public final j88 h0;
    public boolean h1;
    public int h2;
    public c8 h3;
    public s3b i0;
    public boolean i1;
    public boolean i2;
    public c8 i3;
    public yh5 j0;
    public boolean j1;
    public c91 j2;
    public final bn0 j3;
    public yh5 k0;
    public boolean k1;
    public boolean k2;
    public final o25 k3;
    public yh5 l0;
    public long l1;
    public float l2;
    public final sm0 l3;
    public int m0;
    public final float m1;
    public f51 m2;
    public usd m3;
    public final v9b n0;
    public int n1;
    public s n2;
    public ph1 n3;
    public final q88 o0;
    public boolean o1;
    public int o2;
    public long o3;
    public final y78 p0;
    public int p1;
    public boolean p2;
    public long p3;
    public final View q0;
    public int q1;
    public final x40 q2;
    public boolean q3;
    public final ImageView r0;
    public int r1;
    public final ep r2;
    public ohd r3;
    public final LinearLayout s0;
    public final e98 s1;
    public final un s2;
    public final r78 s3;
    public final j88 t0;
    public final sq t1;
    public final un t2;
    public int t3;
    public wo u0;
    public b98 u1;
    public float u2;
    public final r78 u3;
    public wo v0;
    public boolean v1;
    public long v2;
    public final ArrayList v3;
    public un w0;
    public o3b w1;
    public boolean w2;
    public final ArrayList w3;
    public un x0;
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
    public final ci6 z3;

    /* JADX WARN: Multi-variable type inference failed */
    public f98(Context context, final v9b v9bVar, d98 d98Var, e53 e53Var) {
        super(context, null);
        this.F0 = true;
        this.L0 = new ArrayList();
        this.V0 = -5;
        this.m1 = 1.0f;
        e98 e98Var = new e98(this);
        this.s1 = e98Var;
        this.U1 = -1.0f;
        this.V1 = -1.0f;
        this.W1 = -1.0f;
        this.d2 = ConnectionsManager.generateClassGuid();
        this.s2 = new un(this);
        this.t2 = new un(this);
        sg8 sg8Var = new sg8();
        this.B2 = sg8Var;
        this.I2 = 1.0f;
        this.s3 = new r78(this, (byte) 0);
        this.u3 = new r78(this, (byte) 1);
        this.v3 = new ArrayList();
        this.w3 = new ArrayList();
        this.z3 = new ci6(this, (byte) 14);
        this.A3 = new un(this);
        this.B3 = new un(this);
        this.C3 = new un(this);
        this.E3 = new Path();
        sg8Var.E = new e88(this);
        x40 x40Var = new x40();
        x40Var.g = new ArrayList();
        this.q2 = x40Var;
        this.r2 = new ep((int[]) null);
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        vm vmVar = new vm(this, (byte) 4);
        this.I0 = vmVar;
        vmVar.E0 = false;
        vmVar.C1 = true;
        vmVar.y = true;
        vmVar.R(0);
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
        vmVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.R0 = new md0((ave) null);
        this.n0 = v9bVar;
        this.b1 = d98Var;
        this.t1 = d98Var.g;
        this.w1 = rd7.w1(yhf.w0).S1();
        d98Var.l.setColor(-16777216);
        this.R1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.f0 = e53Var;
        setClipChildren(false);
        l88 l88Var = new l88(this, context, this.G0, e53Var, v9bVar);
        this.N0 = l88Var;
        sm0 sm0Var = new sm0(0.8f, eve.De, e53Var);
        this.l3 = sm0Var;
        k25 k25Var = new k25();
        k25Var.a(im2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !yda.e()) {
            this.k3 = null;
        } else {
            o25 o25Var = new o25(k25Var);
            this.k3 = o25Var;
            o25Var.m(pm.M(8.0f));
            k25Var = o25Var;
        }
        vrf vrfVar = new vrf(this);
        bn0 bn0Var = new bn0(k25Var, k25Var, k25Var);
        bn0Var.h = vrfVar;
        bn0Var.i = this;
        this.j3 = bn0Var;
        this.P1 = bn0Var.c(this, sm0Var, false);
        zm0 c = bn0Var.c(this, sm0Var, false);
        this.Q1 = c;
        c.v(pm.M(32.0f));
        m88 m88Var = new m88(this, context, d98Var, v9bVar);
        this.G0 = m88Var;
        m88Var.setClipChildren(false);
        this.O0 = new pw3(this.g2, m88Var);
        m88Var.addView(l88Var, f2i.c(-1.0f, -1));
        q88 q88Var = new q88(this, getContext(), v9bVar.H, v9bVar, e53Var);
        this.o0 = q88Var;
        q88Var.e0.setOnClickListener(new s78(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.r0 = imageView;
        imageView.setImageDrawable(d98Var.m);
        int M = pm.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new s78(this, (byte) 2));
        imageView.setContentDescription(md6.M0(2131744982, null));
        bai.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(d98Var.n);
        imageView2.setPadding(M, M, M, M);
        j88 j88Var = new j88(this, getContext(), (byte) 1);
        this.t0 = j88Var;
        wo woVar = this.v0;
        if (woVar != null) {
            woVar.setCallback(j88Var);
        }
        j88Var.setWillNotDraw(false);
        j88Var.setOnClickListener(new s78(this, (byte) 3));
        j88 j88Var2 = new j88(this, getContext(), (byte) 2);
        this.h0 = j88Var2;
        wo woVar2 = this.u0;
        if (woVar2 != null) {
            woVar2.setCallback(j88Var2);
        }
        j88Var2.setWillNotDraw(false);
        j88Var2.setOnClickListener(new s78(this, (byte) 4));
        j88Var2.setOnLongClickListener(new u0(this, v9bVar, (byte) 6));
        s3b s3bVar = new s3b(context, d98Var);
        this.i0 = s3bVar;
        s3bVar.setPadding(M, M, M, M);
        j88Var2.addView(this.i0, f2i.e(40, 40, 3));
        j88Var.addView(imageView2, f2i.e(40, 40, 3));
        bai.b(j88Var2, 0.3f, 5.0f);
        bai.b(j88Var, 0.3f, 5.0f);
        final byte b = 1;
        vmVar.C1 = true;
        vmVar.n0(m88Var);
        om9 om9Var = new om9(10);
        this.c1 = om9Var;
        m88Var.setOutlineProvider(om9Var);
        m88Var.setClipToOutline(true);
        addView(m88Var);
        c98 c98Var = new c98(context, e98Var);
        this.S0 = c98Var;
        c98Var.setOnClickListener(new View.OnClickListener(this) { // from class: t78
            public final /* synthetic */ f98 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                v9b v9bVar2 = v9bVar;
                f98 f98Var = this.b;
                switch (b2) {
                    case 0:
                        if (!f98Var.s1.h()) {
                            f98Var.R0(true);
                            break;
                        } else {
                            v9bVar2.T();
                            if (!v9b.G1) {
                                rd7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            f98Var.c0.setContentDescription(md6.M0(!v9b.G1 ? 2131747915 : 2131743200, null));
                            break;
                        }
                    default:
                        long j = yhf.h(f98Var.g2).n;
                        long j2 = f98Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                v9bVar2.L(ku1.ra(j2));
                                break;
                            } else {
                                v9bVar2.L(ProfileActivity.m3(j2));
                                break;
                            }
                        } else {
                            Bundle h = s98.h(1, TeXSymbolParser.TYPE_ATTR);
                            h.putLong("dialog_id", f98Var.f1);
                            v9bVar2.L(new do6(h, null));
                            break;
                        }
                }
            }
        });
        m88Var.addView(c98Var, f2i.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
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
        linearLayout.addView(imageView, f2i.r(40, 40, 5));
        linearLayout.addView(j88Var, f2i.r(40, 40, 5));
        linearLayout.addView(j88Var2, f2i.r(40, 40, 5));
        addView(linearLayout, f2i.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.a0 = imageView3;
        imageView3.setImageDrawable(d98Var.q);
        imageView3.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        imageView3.setBackground(eve.d0(-1, 1, -1));
        imageView3.setContentDescription(md6.M0(2131754834, null));
        m88Var.addView(imageView3, f2i.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.b0 = imageView4;
        imageView4.setImageDrawable(d98Var.r);
        imageView4.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        imageView4.setBackground(eve.d0(-1, 1, -1));
        imageView4.setContentDescription(md6.M0(2131754803, null));
        m88Var.addView(imageView4, f2i.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new gl6(v9bVar, (byte) 15));
        imageView3.setOnClickListener(new aj(this, e53Var, v9bVar, context, d98Var, (byte) 11));
        c6 c6Var = new c6(context, (byte) 27);
        this.c0 = c6Var;
        m88Var.addView(c6Var, f2i.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        p39 p39Var = new p39(context);
        this.d0 = p39Var;
        p39Var.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
        c6Var.addView(p39Var);
        ImageView imageView5 = new ImageView(context);
        this.e0 = imageView5;
        imageView5.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
        imageView5.setImageDrawable(d98Var.t);
        c6Var.addView(imageView5);
        imageView5.setVisibility(8);
        k7b k7bVar = new k7b(context);
        this.g0 = k7bVar;
        k7bVar.setOnClickListener(new s78(this, (byte) 0));
        m88Var.addView(k7bVar, f2i.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b2 = 0;
        c6Var.setOnClickListener(new View.OnClickListener(this) { // from class: t78
            public final /* synthetic */ f98 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                v9b v9bVar2 = v9bVar;
                f98 f98Var = this.b;
                switch (b22) {
                    case 0:
                        if (!f98Var.s1.h()) {
                            f98Var.R0(true);
                            break;
                        } else {
                            v9bVar2.T();
                            if (!v9b.G1) {
                                rd7.g1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            f98Var.c0.setContentDescription(md6.M0(!v9b.G1 ? 2131747915 : 2131743200, null));
                            break;
                        }
                    default:
                        long j = yhf.h(f98Var.g2).n;
                        long j2 = f98Var.f1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                v9bVar2.L(ku1.ra(j2));
                                break;
                            } else {
                                v9bVar2.L(ProfileActivity.m3(j2));
                                break;
                            }
                        } else {
                            Bundle h = s98.h(1, TeXSymbolParser.TYPE_ATTR);
                            h.putLong("dialog_id", f98Var.f1);
                            v9bVar2.L(new do6(h, null));
                            break;
                        }
                }
            }
        });
        this.T0 = new u5b(this, d98Var);
        m88Var.addView(q88Var, f2i.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.q0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        y78 y78Var = new y78(this, context, v9bVar, v9bVar.w, view, frameLayout, v9bVar);
        this.p0 = y78Var;
        m88Var.addView(view, f2i.e(-1, jq7.d3, 87));
        m88Var.addView(y78Var, f2i.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        m88Var.addView(frameLayout, f2i.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = pm.M(20.0f);
        int p = im2.p(-1, 100);
        c6Var.setBackground(eve.h0(M2, M2, M2, M2, 0, p, p));
        int M3 = pm.M(20.0f);
        int p2 = im2.p(-1, 100);
        imageView3.setBackground(eve.h0(M3, M3, M3, M3, 0, p2, p2));
        int M4 = pm.M(20.0f);
        int p3 = im2.p(-1, 100);
        imageView4.setBackground(eve.h0(M4, M4, M4, M4, 0, p3, p3));
        int M5 = pm.M(20.0f);
        int p4 = im2.p(-1, 100);
        imageView.setBackground(eve.h0(M5, M5, M5, M5, 0, p4, p4));
        int M6 = pm.M(20.0f);
        int p5 = im2.p(-1, 100);
        j88Var2.setBackground(eve.h0(M6, M6, M6, M6, 0, p5, p5));
        int M7 = pm.M(20.0f);
        int p6 = im2.p(-1, 100);
        j88Var.setBackground(eve.h0(M7, M7, M7, M7, 0, p6, p6));
        nte nteVar = q88Var.c0;
        View m = nteVar.m(context);
        pm.F2(m);
        addView(m);
        nteVar.D = new vr1(this, (byte) 2);
        nteVar.Q(this);
    }

    public static void K0(n3b n3bVar, ImageReceiver imageReceiver, String str) {
        if (n3bVar.s) {
            imageReceiver.W(null, null, vo5.g(n3bVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.X(vo5.g(n3bVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l5 getAccountInstance() {
        return l5.a(this.g2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.s2.c;
        p3a p3aVar = this.n0.x;
        return (1.0f - (p3aVar == null ? 0.0f : p3aVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        v9b v9bVar;
        if (!this.s1.f || (v9bVar = this.n0) == null || v9bVar.E0 == null || p0(true)) {
            return 0L;
        }
        return v9bVar.E0.m();
    }

    public final boolean A0() {
        d88 d88Var = this.F1;
        if (d88Var == null) {
            return false;
        }
        boolean z = d88Var.r3;
        if (z) {
            d88Var.o2();
        }
        pm.i3(new r78(this, (byte) 5), 300L);
        return z;
    }

    public final void B0() {
        long j;
        x78 x78Var;
        ny0 ny0Var;
        int i;
        rd7.g1().edit().putInt("taptostoryhighlighthint", 3).apply();
        h1d textWithEntities = this.F1.getTextWithEntities();
        long e = yhf.h(this.g2).e();
        ylc l = this.n0.E0.l();
        if (l != null) {
            e = pth.n(l);
        }
        Context context = getContext();
        int i2 = this.g2;
        String r = pth.r(i2, this.f1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.o3;
        x78 x78Var2 = new x78(this, (byte) 0);
        e53 e53Var = new e53();
        ny0 ny0Var2 = new ny0(1, (ave) e53Var, context, false);
        ny0Var2.D();
        ny0Var2.x0 = false;
        LinearLayout j3 = s98.j(context, 1);
        ny0Var2.Q = j3;
        int[] iArr = rd7.w1(i2).Z3;
        CharSequence k0 = n57.k0(textWithEntities, false, false, new TextPaint());
        if (k0 instanceof Spannable) {
            Spannable spannable = (Spannable) k0;
            j = j2;
            x78Var = x78Var2;
            ny0Var = ny0Var2;
            i = ((pn[]) spannable.getSpans(0, k0.length(), pn.class)).length + ((iw3[]) spannable.getSpans(0, k0.length(), iw3.class)).length;
        } else {
            j = j2;
            x78Var = x78Var2;
            ny0Var = ny0Var2;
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
        View e61Var = new e61(null, context, true);
        wa6 wa6Var = new wa6();
        wa6Var.c = e;
        wa6Var.f = textWithEntities;
        wa6Var.g = jArr[0];
        ra6 ra6Var = new ra6(i2, context, true);
        LinearLayout j4 = s98.j(context, 0);
        ke keVar = new ke(context, md6.M0(2131748450, null), e53Var);
        j4.addView(keVar, f2i.q(-1, -1, 1.0f, jq7.w1, 0, 0, 5, 0));
        ke keVar2 = new ke(context, md6.M0(2131748451, null), e53Var);
        j4.addView(keVar2, f2i.q(-1, -1, 1.0f, jq7.w1, 5, 0, 5, 0));
        ke keVar3 = new ke(context, md6.M0(2131748452, null), e53Var);
        j4.addView(keVar3, f2i.q(-1, -1, 1.0f, jq7.w1, 5, 0, 0, 0));
        i00 i00Var = new i00(context, e53Var, r6);
        x78 x78Var3 = x78Var;
        xjf[] xjfVarArr = {new rh5(jArr, e61Var, new jm2[1], wa6Var, ra6Var, i2, keVar, keVar2, keVar3, i00Var, new boolean[]{true}, (byte) 0)};
        ra6Var.set(wa6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = rd7.w1(i2).r4.d3.f();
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
        if (arrayList.isEmpty() || ((Integer) b50.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        i00Var.i0 = iArr5;
        i00Var.setValue((int) jArr[0]);
        j3.addView(i00Var, f2i.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        xjfVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j3.addView(j4, f2i.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = eve.d5;
        TextView b = wdi.b(context, 20.0f, i10, true, e53Var);
        s98.o(b, 17, null, 2131748447);
        j3.addView(b, f2i.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = wdi.b(context, 14.0f, i10, false, e53Var);
        b2.setGravity(17);
        s98.p(null, null, 2131748448, new Object[]{r}, b2);
        j3.addView(b2, f2i.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j3.addView(ra6Var, f2i.t(-2, -2, 17, 42, 22, 42, 20));
        j3.addView(e61Var, f2i.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        ny0Var.show();
        e61Var.setOnClickListener(new zy4(x78Var3, jArr, ny0Var, (byte) 4));
    }

    public final void C0() {
        e98 e98Var = this.s1;
        if (e98Var.a == null) {
            return;
        }
        lme lmeVar = new lme();
        lmeVar.id = e98Var.a.id;
        lmeVar.peer = rd7.w1(this.g2).n1(this.f1);
        ConnectionsManager.getInstance(this.g2).sendRequest(lmeVar, new q80((byte) 1));
    }

    public final void D0() {
        if (this.F1 == null) {
            return;
        }
        d0();
        this.m2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.m2.X0(-1, true);
        f51 f51Var = this.m2;
        f51Var.d1 = this.f1;
        f51Var.v0();
        this.m2.j0().setText(this.F1.getFieldText());
        ((n9b) this.u1).h(this.m2);
    }

    public final void E0() {
        Bundle bundle = new Bundle();
        long j = this.f1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        krb U0 = rd7.w1(this.g2).U0(this.f1);
        if (U0 != null) {
            bundle.putInt("message_id", U0.top_message);
        }
        this.n0.L(new ku1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ec, code lost:
    
        if (((fq9) r5).X == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ff, code lost:
    
        if (((zp9) r5).e0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0359  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(long j) {
        dsb dsbVar;
        Uri uri;
        dsb dsbVar2;
        gb6 gb6Var;
        bh8 bh8Var;
        bh8 bh8Var2;
        if (!this.o1) {
            this.q2.e = null;
            return;
        }
        e98 e98Var = this.s1;
        if (!e98Var.f) {
            if (!e98Var.e) {
                xc4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((n9b) this.u1).c(null, null, 0L, this.q2);
                x40 x40Var = this.q2;
                x40Var.e = null;
                x40Var.a = false;
                return;
            }
            if (e98Var.c() == null || !new File(this.s1.c()).exists()) {
                i0d i0dVar = this.s1.a;
                if (i0dVar != null) {
                    i0dVar.dialogId = this.f1;
                    try {
                        dsbVar2 = o3b.B(this.g2, i0dVar);
                        try {
                            i0d i0dVar2 = this.s1.a;
                            if (i0dVar2.fileReference == 0) {
                                i0dVar2.fileReference = sc4.I(this.g2).H(this.s1.a);
                            }
                            StringBuilder sb = new StringBuilder("?account=");
                            sb.append(this.g2);
                            sb.append("&id=");
                            sb.append(dsbVar2.id);
                            sb.append("&hash=");
                            sb.append(dsbVar2.access_hash);
                            sb.append("&dc=");
                            sb.append(dsbVar2.dc_id);
                            sb.append("&size=");
                            sb.append(dsbVar2.size);
                            sb.append("&mime=");
                            sb.append(URLEncoder.encode(dsbVar2.mime_type, "UTF-8"));
                            sb.append("&rid=");
                            sb.append(this.s1.a.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(sc4.D(dsbVar2), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = dsbVar2.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(this.s1.a.id);
                            sb.append("&did=");
                            sb.append(this.s1.a.dialogId);
                            Uri parse = Uri.parse("tg://" + sc4.t(null, dsbVar2) + sb.toString());
                            xc4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.v2 = (long) (n57.K0(dsbVar2) * 1000.0d);
                            uri = parse;
                            dsbVar = dsbVar2;
                        } catch (Exception unused) {
                            dsbVar = dsbVar2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((n9b) this.u1).c(dsbVar, uri, j, this.q2);
                            this.G0.invalidate();
                            return;
                        }
                    } catch (Exception unused2) {
                        dsbVar2 = null;
                    }
                } else {
                    dsbVar = null;
                    uri = null;
                }
            } else {
                Uri fromFile = Uri.fromFile(new File(this.s1.c()));
                xc4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.v2 = 0L;
                uri = fromFile;
                dsbVar = null;
            }
            if (uri == null) {
                xc4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((n9b) this.u1).c(dsbVar, uri, j, this.q2);
            this.G0.invalidate();
            return;
        }
        b98 b98Var = this.u1;
        i0d i0dVar3 = e98Var.a;
        long j2 = this.f1;
        int i = i0dVar3.id;
        boolean z = ((hfc) kdi.a(i0dVar3)).rtmp_stream;
        j0c j0cVar = ((hfc) kdi.a(this.s1.a)).call;
        x40 x40Var2 = this.q2;
        n9b n9bVar = (n9b) b98Var;
        n9bVar.i(true, true);
        gb6 gb6Var2 = n9bVar.d.E0;
        if (gb6Var2 == null || gb6Var2.b != j2 || !gb6Var2.i(j0cVar)) {
            hb6 hb6Var = n9bVar.d.H0;
            if (hb6Var != null) {
                hb6Var.e(j2, null);
                hb6 hb6Var2 = n9bVar.d.H0;
                hb6Var2.getClass();
                hue hueVar = hb6Var2.c;
                if (hueVar != null) {
                    hueVar.a();
                }
                nb6 nb6Var = hb6Var2.e;
                if (nb6Var != null) {
                    if (nb6Var.d != 0 || nb6Var.e != 0) {
                        nb6Var.e = 0;
                        nb6Var.d = 0;
                        nb6Var.requestLayout();
                    }
                    c91 c91Var = hb6Var2.f;
                    c91Var.c = null;
                    c91Var.invalidate();
                }
                hb6Var2.y = false;
                hb6Var2.f(false, false);
            }
            kb6 kb6Var = kb6.H;
            if (kb6Var == null || kb6Var.b == null || (bh8Var2 = kb6Var.a) == null || !bh8Var2.g() || !kb6Var.b.i(j0cVar)) {
                gb6Var = null;
            } else {
                gb6Var = kb6Var.b;
                if (kb6Var.a != null) {
                    zg8 zg8Var = kb6Var.e;
                    kb6Var.e = null;
                    jb6 jb6Var = kb6Var.d;
                    if (jb6Var != null) {
                        jb6Var.a = null;
                    }
                    mb6 mb6Var = kb6Var.f;
                    kb6Var.f = null;
                    kb6Var.a.a(new m55((Object) zg8Var, (Object) mb6Var, (byte) 10));
                }
            }
            v9b v9bVar = n9bVar.d;
            gb6 gb6Var3 = v9bVar.E0;
            if (gb6Var3 != null && gb6Var3 != gb6Var) {
                if (gb6Var3.n || kb6.a(gb6Var3)) {
                    if (gb6Var == null) {
                        v9b v9bVar2 = n9bVar.d;
                        hb6 hb6Var3 = v9bVar2.H0;
                        gb6 gb6Var4 = v9bVar2.E0;
                        if (gb6Var4 instanceof fq9) {
                            nb6 nb6Var2 = hb6Var3.e;
                            if (nb6Var2 != null) {
                            }
                        } else if (gb6Var4 instanceof zp9) {
                            hue hueVar2 = hb6Var3.c;
                            if (hueVar2 == null) {
                                hueVar2 = null;
                            }
                            if (hueVar2 != null) {
                            }
                        } else {
                            hb6Var3.getClass();
                        }
                    }
                    n9bVar.d.E0.d();
                } else {
                    n9bVar.d.E0.h();
                }
                v9bVar = n9bVar.d;
                v9bVar.E0 = null;
            }
            if (gb6Var != null) {
                v9bVar.E0 = gb6Var;
            }
            kb6 kb6Var2 = kb6.H;
            if (kb6Var2 != null && (bh8Var = kb6Var2.a) != null && bh8Var.g()) {
                kb6Var2.a.b();
            }
            v9b v9bVar3 = n9bVar.d;
            u9b u9bVar = v9bVar3.D0;
            if (u9bVar != null) {
                u9bVar.release(null);
                v9bVar3 = n9bVar.d;
                v9bVar3.D0 = null;
            }
            x40 x40Var3 = v9bVar3.J0;
            if (x40Var3 != null) {
                x40Var3.c = null;
                x40Var3.b = null;
                x40Var3.a = false;
                x40Var3.e = null;
                x40Var3.f = null;
                x40Var3.d = null;
                x40Var3.m();
                v9bVar3 = n9bVar.d;
                v9bVar3.J0 = null;
            }
            if (v9bVar3.E0 == null) {
                gb6 gb6Var5 = gb6.Q;
                if (gb6Var5 == null || !gb6Var5.i(j0cVar)) {
                    v9b v9bVar4 = n9bVar.d;
                    v9bVar4.E0 = gb6.g(n9bVar.c, v9bVar4.h, i0dVar3, j2, i, z, j0cVar, false, false);
                } else {
                    n9bVar.d.E0 = gb6.Q;
                }
            }
            v9b v9bVar5 = n9bVar.d;
            v9bVar5.H0.a(v9bVar5.E0);
            v9b v9bVar6 = n9bVar.d;
            gb6 gb6Var6 = v9bVar6.E0;
            kb6 kb6Var3 = kb6.H;
            if (kb6Var3 == null) {
                kb6Var3 = new kb6();
                kb6.H = kb6Var3;
            }
            bh8 bh8Var3 = kb6Var3.a;
            if (bh8Var3 != null && bh8Var3.f()) {
                bh8 bh8Var4 = kb6Var3.a;
                if (bh8Var4.c != 0) {
                    if (kb6Var3.b != gb6Var6) {
                        bh8Var4.b();
                    }
                    v9b v9bVar7 = n9bVar.d;
                    v9bVar7.J0 = x40Var2;
                    x40Var2.a = false;
                    x40Var2.e = v9bVar7.C0;
                    x40Var2.f = v9bVar7.H0.getVideoTextureView();
                    v9b v9bVar8 = n9bVar.d;
                    x40 x40Var4 = v9bVar8.J0;
                    hb6 hb6Var4 = v9bVar8.H0;
                    hb6Var4.getClass();
                    x40Var4.d = null;
                    x40Var4.b = v9bVar8.E0;
                    hb6Var4.e(j2, x40Var4);
                    n9bVar.d.J0.m();
                }
            }
            kb6Var3.c = v9bVar6;
            kb6Var3.c(gb6Var6);
            bh8 bh8Var5 = kb6Var3.a;
            if (bh8Var5 == null || !bh8Var5.f()) {
                kb6Var3.a = cc3.b().i(kb6Var3);
            }
            ib6 ib6Var = kb6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.N1;
            LaunchActivity launchActivity2 = kb6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.d1.remove(ib6Var);
                }
                kb6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.d1.add(ib6Var);
                }
            }
            kb6Var3.a.e();
            v9b v9bVar72 = n9bVar.d;
            v9bVar72.J0 = x40Var2;
            x40Var2.a = false;
            x40Var2.e = v9bVar72.C0;
            x40Var2.f = v9bVar72.H0.getVideoTextureView();
            v9b v9bVar82 = n9bVar.d;
            x40 x40Var42 = v9bVar82.J0;
            hb6 hb6Var42 = v9bVar82.H0;
            hb6Var42.getClass();
            x40Var42.d = null;
            x40Var42.b = v9bVar82.E0;
            hb6Var42.e(j2, x40Var42);
            n9bVar.d.J0.m();
        }
        this.G0.invalidate();
    }

    public final void G0() {
        e98 e98Var = this.s1;
        i0d i0dVar = e98Var.a;
        if ((i0dVar == null && e98Var.b == null) || (i0dVar instanceof m0d)) {
            return;
        }
        File f = e98Var.f();
        boolean z = e98Var.e;
        if (f == null || !f.exists()) {
            P0();
            return;
        }
        MediaController.b0(f.toString(), getContext(), z ? 1 : 0, null, null, new va(this, z, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(Uri uri) {
        i0d i0dVar;
        String str;
        int indexOf;
        Uri parse;
        String str2;
        if (uri == null || (i0dVar = this.s1.a) == null || (i0dVar instanceof m0d)) {
            return;
        }
        String uri2 = uri.toString();
        boolean z = true;
        if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
            try {
                str = uri2.split("/1/")[1];
                indexOf = str.indexOf("/ACTUAL");
            } catch (Exception e) {
                xc4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String V0 = pm.V0(parse);
                if (i21.b) {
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
                            u6a.S(getAccountInstance(), null, null, parse, null, null, this.f1, null, null, i0dVar, null, true, null, null);
                            return;
                        } else {
                            u6a.S(getAccountInstance(), V0, str2, null, null, null, this.f1, null, null, i0dVar, null, true, null, null);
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
        String V02 = pm.V0(parse);
        if (i21.b) {
        }
        str2 = V02;
        if (z) {
        }
    }

    public final void I0(long j, boolean z) {
        if (this.o1 != z) {
            this.o1 = z;
            p39 p39Var = this.d0;
            if (z) {
                if (this.n0.a && Build.VERSION.SDK_INT < 33) {
                    v9b v9bVar = ((n9b) this.u1).d;
                    v9bVar.o1 = true;
                    v9bVar.U();
                    ci6 ci6Var = this.z3;
                    pm.r(ci6Var);
                    pm.i3(ci6Var, 100L);
                }
                F0(j);
                X0();
                p39Var.setAnimation(this.b1.u);
                this.o1 = true;
                this.S0.a.getImageReceiver().t0(true, true);
                e98 e98Var = this.s1;
                if (e98Var.a != null) {
                    xc4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + e98Var.a.id + " " + e98Var.d());
                }
            } else {
                Z();
                p39Var.a();
                this.P0 = null;
                this.p2 = false;
                this.s2.f(true, 0.0f);
                this.G0.invalidate();
                invalidate();
                a0();
                v9b v9bVar2 = ((n9b) this.u1).d;
                v9bVar2.L0 = false;
                v9bVar2.U();
            }
            this.I0.R(this.o1 ? 3 : 2);
            this.J0.R(this.o1 ? 2 : 0);
            this.K0.R(this.o1 ? 2 : 0);
            if (this.g1 || this.h1) {
                o3b o3bVar = this.w1;
                long j2 = this.f1;
                boolean z2 = this.o1;
                xj6 xj6Var = o3bVar.m;
                esf esfVar = (esf) xj6Var.f(j2);
                if (esfVar == null) {
                    esfVar = new esf(o3bVar.a, j2, o3bVar);
                    xj6Var.k(j2, esfVar);
                }
                esfVar.b(z2);
            }
        }
    }

    public final void J0(int i, long j) {
        if (this.f1 != j) {
            e98 e98Var = this.s1;
            e98Var.b = null;
            e98Var.a = null;
        }
        this.f1 = j;
        this.d1 = null;
        Y(i);
        nmc nmcVar = this.n0.T0;
        o3b o3bVar = this.w1;
        boolean z = true;
        if (nmcVar != null) {
            o3bVar.U(nmcVar, true);
            return;
        }
        nmc x = o3bVar.x(j);
        if (x == null) {
            x = o3bVar.y(j);
        } else {
            z = false;
        }
        o3bVar.U(x, z);
    }

    public final void L0(long j, boolean z, boolean z2) {
        if (!z && j == this.p3 && this.q3 == z2) {
            return;
        }
        this.p3 = j;
        this.q3 = z2;
        c98 c98Var = this.S0;
        if (j < 0) {
            jlb O0 = rd7.w1(this.g2).O0(Long.valueOf(-j));
            xg0 xg0Var = c98Var.b;
            xg0 xg0Var2 = c98Var.b;
            xg0Var.l(pm.E2(O0 == null ? "" : O0.title), false);
            if (O0 == null || !O0.verified) {
                xg0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(jq7.d4);
            mm2 mm2Var = new mm2(mutate, null);
            mm2Var.x = true;
            int M = pm.M(16.0f);
            int M2 = pm.M(16.0f);
            mm2Var.h = M;
            mm2Var.n = M2;
            xg0Var2.i(mm2Var);
            return;
        }
        if (this.g1 && !z2) {
            c98Var.b.l(md6.M0(2131745164, null), false);
            c98Var.b.i(null);
            return;
        }
        w8d b2 = rd7.w1(this.g2).b2(Long.valueOf(j));
        if (b2 == null || !b2.verified) {
            c98Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(jq7.d4);
            mm2 mm2Var2 = new mm2(mutate2, null);
            mm2Var2.x = true;
            int M3 = pm.M(16.0f);
            int M4 = pm.M(16.0f);
            mm2Var2.h = M3;
            mm2Var2.n = M4;
            c98Var.b.i(mm2Var2);
        }
        if (b2 != null) {
            c98Var.b.l(lw3.m(pm.E2(wu2.n(b2)), c98Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            c98Var.b.l(null, false);
        }
    }

    public final void M0(float f, float f2, r2a r2aVar) {
        this.Q0 = f;
        this.e3 = 1.0f / f2;
        if (this.P0 != r2aVar) {
            this.P0 = r2aVar;
            if (r2aVar != null) {
                ImageReceiver imageReceiver = r2aVar.a;
                if (imageReceiver.m() != null) {
                    Bitmap copy = imageReceiver.m().copy(Bitmap.Config.ARGB_8888, false);
                    vm vmVar = this.I0;
                    vmVar.g0 = null;
                    vmVar.d1.setShader(null);
                    vmVar.s0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void N0(boolean z) {
        e98 e98Var = this.s1;
        if (e98Var.a != null) {
            v9b v9bVar = this.n0;
            if (v9bVar.f != null) {
                String b = e98Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.N1.startActivityForResult(Intent.createChooser(intent, md6.M0(2131744229, null)), 500);
                    return;
                }
                v vVar = new v(this, v9bVar.f.getContext(), b, b, rd7.w1(this.g2).p5() && (!(this.h1 || hif.C(this.f1)) || lc2.t0(this.h1 ? rd7.w1(this.g2).O0(Long.valueOf(-this.f1)) : null)), new rv0(this.f0, (byte) 5));
                this.D2 = vVar;
                vVar.c2 = true;
                i0d i0dVar = e98Var.a;
                i0dVar.dialogId = this.f1;
                vVar.z2 = i0dVar;
                vVar.m2 = new e88(this);
                ((n9b) this.u1).h(vVar);
            }
        }
    }

    public final void O0() {
        m88 m88Var = this.G0;
        e53 e53Var = this.f0;
        new d41(m88Var, e53Var).t(md6.M0(2131743184, null), e53Var).j();
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = md6.M0(R.string.AppName, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.j(md6.M0(2131747363, null), null);
        bfVar.X = md6.M0(2131746749, null);
        ((n9b) this.u1).h(bfVar);
    }

    public final void Q0(boolean z) {
        if (this.W2 != z) {
            e98 e98Var = this.s1;
            if (e98Var.a != null) {
                this.W2 = z;
                byte b = 0;
                if (z) {
                    this.V2.setVisibility(0);
                }
                this.V2.setStoryItem(e98Var.a);
                v9b v9bVar = ((n9b) this.u1).d;
                v9bVar.s1 = z;
                v9bVar.U();
                if (!z) {
                    if (this.V2.getReactionsWindow() != null) {
                        this.V2.getReactionsWindow().e();
                    }
                    this.V2.animate().alpha(0.0f).setDuration(150L).setListener(new b88(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X2, z ? 1.0f : 0.0f);
                this.V2.setTransitionProgress(this.X2);
                ofFloat.addUpdateListener(new v78(this, (byte) 1));
                ofFloat.addListener(new a88(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(q33.g);
                ofFloat.start();
            }
        }
    }

    public final void R0(boolean z) {
        if (this.k0 == null) {
            yh5 yh5Var = new yh5(getContext(), 1);
            yh5Var.p(1.0f, -56.0f);
            this.k0 = yh5Var;
            yh5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
            this.G0.addView(this.k0, f2i.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.k0.v(md6.M0(z ? 2131743986 : 2131743809, null));
        this.k0.y();
    }

    public final void S0() {
        if (this.k1) {
            return;
        }
        byte b = 1;
        if (this.i1) {
            if (this.m3 != null && this.n3 != null) {
                u56.j1(new sv0(this, (byte) 9), this.m3, this.n3, this.f1, true);
                return;
            }
            v9b v9bVar = this.n0;
            if (v9bVar != null) {
                v9bVar.n1 = true;
                v9bVar.U();
            }
            rd7.w1(this.g2).I0().B(this.f1, new x78(this, b));
            return;
        }
        d88 d88Var = this.F1;
        int i = -this.V0;
        this.V0 = i;
        pm.F3(i, d88Var, null);
        yx0.H.a();
        String r = this.f1 >= 0 ? hif.r(rd7.w1(this.g2).b2(Long.valueOf(this.f1))) : "";
        boolean R3 = rd7.w1(this.g2).R3();
        e53 e53Var = this.f0;
        m88 m88Var = this.G0;
        (R3 ? new d41(m88Var, e53Var).Q(R.raw.star_premium_2, 36, pm.X2(md6.a0(null, null, 2131743109, r))) : new d41(m88Var, e53Var).K(R.raw.star_premium_2, pm.X2(md6.a0(null, null, 2131743109, r)), md6.M0(2131743110, null), new r78(this, (byte) 11))).j();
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
        f98 currentPeerView;
        s sVar = this.n2;
        if (sVar != null) {
            sVar.l(false);
        }
        long j = this.f1;
        i0d i0dVar = this.s1.a;
        v9b v9bVar = this.n0;
        v9bVar.getClass();
        if (j != 0 && i0dVar != null) {
            v9b.H1.remove(j + (j >> 16) + (i0dVar.id << 16));
        }
        this.M2 = true;
        m9b m9bVar = v9bVar.r0;
        if (m9bVar != null && (currentPeerView = m9bVar.getCurrentPeerView()) != null) {
            currentPeerView.c0();
        }
        if (z) {
            w31 J = new d41(this.G0, this.f0).J(R.raw.forward, md6.M0(2131748089, null), md6.M0(2131742899, null), 5000, false, new r78(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        rd7.w1(this.g2).s0(this.f1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(long j) {
        String str;
        boolean z;
        jlb jlbVar;
        int i = this.g2;
        if (j > 0) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
            str = b2.first_name;
            z = b2.stories_hidden;
            jlbVar = b2;
        } else {
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
            str = O0.title;
            z = O0.stories_hidden;
            jlbVar = O0;
        }
        pm.i3(new yt0(this, rd7.w1(this.g2), j, !z, str, jlbVar), 200L);
    }

    public final void V() {
        s3b s3bVar = this.i0;
        s3bVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new dm(s3bVar, (byte) 1)).setDuration(150L).start();
        int M = pm.M(8.0f);
        s3b s3bVar2 = new s3b(getContext(), this.b1);
        this.i0 = s3bVar2;
        s3bVar2.setPadding(M, M, M, M);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.8f);
        this.i0.setScaleY(0.8f);
        this.i0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.h0.addView(this.i0, f2i.e(40, 40, 3));
        this.U2 = false;
    }

    public final void V0() {
        if (rd7.w1(this.g2).p5()) {
            File f = this.s1.f();
            if (f == null || !f.exists()) {
                P0();
                return;
            }
            v vVar = this.D2;
            if (vVar != null) {
                vVar.dismiss();
            }
            pm.i3(new r78(this, (byte) 8), 120L);
        }
    }

    public final void W(boolean z) {
        ValueAnimator valueAnimator = this.G3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H3, z ? 1.0f : 0.0f);
        this.G3 = ofFloat;
        ofFloat.addUpdateListener(new v78(this, (byte) 2));
        this.G3.addListener(new a88(this, z, (byte) 1));
        this.G3.setDuration(420L);
        this.G3.setInterpolator(q33.h);
        this.G3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0991, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, qaf.E0()))) goto L414;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x099e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x09b6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x09d9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0a2e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0b9b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0bb5  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0bde  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0c24  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0c75  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0cbc  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0cf4  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0d49  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0d62  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0ddc  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0dfb  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0e10  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0e2a A[EDGE_INSN: B:315:0x0e2a->B:316:0x0e2a BREAK  A[LOOP:0: B:304:0x0e04->B:313:0x0e27], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0e3a  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0e49  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0eb3  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0ef8  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0f07  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0f2c  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0fca  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x1001  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x1016  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x103c  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x105d  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x1092  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x10b0  */
    /* JADX WARN: Removed duplicated region for block: B:414:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:419:0x1072  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0f74  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0f01  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0ec6  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0eaa  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0d95  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0cc3  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0cd5  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0a5d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x091e  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0962  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0969  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:688:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:698:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:713:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0623 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0972  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W0(boolean z) {
        i0d i0dVar;
        n3b n3bVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        s9b s9bVar;
        ImageReceiver imageReceiver;
        ArrayList<qnc> arrayList;
        i0d i0dVar2;
        i0d i0dVar3;
        n3b n3bVar2;
        i0d i0dVar4;
        s5b s5bVar;
        s5b s5bVar2;
        v9b v9bVar;
        boolean z6;
        d88 d88Var;
        n3b n3bVar3;
        w31 w31Var;
        i0d i0dVar5;
        n3b n3bVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        i0d i0dVar6;
        int i2;
        gb6 gb6Var;
        yh5 yh5Var;
        yh5 yh5Var2;
        g3b g3bVar;
        i0d i0dVar7;
        CharSequence charSequence2;
        i0d i0dVar8;
        e98 e98Var;
        b98 b98Var;
        boolean z7;
        LinearLayout linearLayout;
        d88 d88Var2;
        byte b3;
        d88 d88Var3;
        jz1 jz1Var;
        pm2 pm2Var;
        vk7 vk7Var;
        e98 e98Var2;
        i0d i0dVar9;
        boolean z8;
        boolean z9;
        n3b n3bVar5;
        n3b n3bVar6;
        yh5 yh5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        e98 e98Var3;
        zpc zpcVar;
        i0d i0dVar10;
        int i4;
        boolean z10;
        i0d i0dVar11;
        int i5;
        gb6 gb6Var2;
        v9b v9bVar2;
        gb6 gb6Var3;
        String str;
        gb6 gb6Var4;
        int i6;
        lwb lwbVar;
        BitmapDrawable bitmapDrawable;
        n3b n3bVar7;
        g3b g3bVar2;
        if (this.Z0.isEmpty() && this.a1.isEmpty()) {
            return;
        }
        this.z2 = true;
        e98 e98Var4 = this.s1;
        i0d i0dVar12 = e98Var4.a;
        n3b n3bVar8 = e98Var4.b;
        String s = c4b.s();
        this.D0 = false;
        this.G2 = false;
        int i7 = this.n1;
        boolean z11 = this.x1;
        boolean z12 = this.y1;
        boolean z13 = this.z1;
        v9b v9bVar3 = this.n0;
        if (v9bVar3 == null || (g3bVar2 = v9bVar3.R0) == null || g3bVar2.e != 4) {
            i0dVar = (i7 < 0 || i7 >= this.Z0.size()) ? null : (i0d) this.Z0.get(i7);
            int size = i7 - this.Z0.size();
            n3bVar = (size < 0 || size >= this.a1.size()) ? null : (n3b) this.a1.get(size);
        } else {
            n3bVar = (i7 < 0 || i7 >= this.a1.size()) ? null : (n3b) this.a1.get(i7);
            int size2 = i7 - this.a1.size();
            i0dVar = (size2 < 0 || size2 >= this.Z0.size()) ? null : (i0d) this.Z0.get(size2);
        }
        i0d i0dVar13 = i0dVar;
        this.s1.c = null;
        if (n3bVar != null) {
            this.y1 = false;
            boolean z14 = n3bVar.M;
            this.z1 = z14;
            this.x1 = !z14;
            vm vmVar = this.I0;
            vmVar.E0 = false;
            vmVar.v1 = (short) 150;
            Bitmap bitmap = n3bVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (n3bVar.s || n3bVar.L) {
                i = i7;
                z2 = z11;
                z3 = z12;
                z4 = z13;
                n3bVar7 = n3bVar;
                this.I0.W(null, null, vo5.g(n3bVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z12;
                i = i7;
                z2 = z11;
                z4 = z13;
                n3bVar7 = n3bVar;
                this.I0.W(null, null, vo5.g(n3bVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            e98 e98Var5 = this.s1;
            e98Var5.b = n3bVar7;
            e98Var5.j = null;
            e98Var5.i = null;
            e98Var5.a = null;
            e98Var5.d = false;
            e98Var5.e = e98Var5.j();
            i0d i0dVar14 = e98Var5.a;
            e98Var5.f = (i0dVar14 == null || kdi.a(i0dVar14) == null || !(kdi.a(e98Var5.a) instanceof hfc)) ? false : true;
            this.N0.d(null, k6b.a(n3bVar7.c), this.O0);
            this.y2 = false;
            this.x2 = false;
            this.w2 = false;
        } else {
            i = i7;
            z2 = z11;
            z3 = z12;
            z4 = z13;
            this.x1 = false;
            this.y1 = false;
            this.z1 = false;
            if (i0dVar13 == null) {
                v9b v9bVar4 = this.n0;
                if (v9bVar4 != null) {
                    v9bVar4.o(true);
                    return;
                }
                return;
            }
            n3b s2 = this.w1.s(this.f1, i0dVar13);
            if (s2 != null) {
                this.y1 = true;
                vm vmVar2 = this.I0;
                vmVar2.E0 = false;
                vmVar2.v1 = this.M0 != null ? (short) 0 : (short) 150;
                boolean z15 = s2.s;
                String str2 = s2.f;
                if (z15) {
                    n3bVar2 = s2;
                    vmVar2.X(null, null, vo5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    n3bVar2 = s2;
                    vmVar2.X(null, null, vo5.g(str2), s, null, 0L, null, null, 0);
                }
                e98 e98Var6 = this.s1;
                e98Var6.b = n3bVar2;
                e98Var6.j = null;
                e98Var6.i = null;
                e98Var6.a = null;
                e98Var6.d = false;
                e98Var6.e = e98Var6.j();
                i0d i0dVar15 = e98Var6.a;
                e98Var6.f = (i0dVar15 == null || kdi.a(i0dVar15) == null || !(kdi.a(e98Var6.a) instanceof hfc)) ? false : true;
                this.N0.d(null, k6b.a(n3bVar2.c), this.O0);
                this.s1.c = i0dVar13;
                this.y2 = false;
                this.x2 = false;
                this.w2 = false;
            } else {
                boolean z16 = kdi.a(i0dVar13) != null && n57.Y4(qvd.b(kdi.a(i0dVar13)));
                i0dVar13.dialogId = this.f1;
                vm vmVar3 = this.I0;
                vmVar3.E0 = z3;
                vmVar3.v1 = (short) 150;
                if (kdi.a(i0dVar13) instanceof ffc) {
                    this.G2 = true;
                    rd7.w1(this.g2).S1().o(i0dVar13.id, this.f1);
                    z5 = z3;
                } else if (i0dVar13.attachPath != null) {
                    if (kdi.a(i0dVar13) == null) {
                        z16 = i0dVar13.attachPath.toLowerCase().endsWith(".mp4");
                    }
                    if (z16) {
                        BitmapDrawable i8 = kdi.a(i0dVar13) != null ? uo5.i(qvd.b(kdi.a(i0dVar13)).thumbs) : null;
                        if (i0dVar13.firstFramePath != null) {
                            if (uo5.z().F(vo5.g(i0dVar13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                z5 = z3;
                                i0dVar2 = i0dVar13;
                                this.I0.W(null, null, vo5.g(i0dVar13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                            }
                        }
                        z5 = z3;
                        i0dVar2 = i0dVar13;
                        this.I0.W(null, null, vo5.g(i0dVar2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                    } else {
                        z5 = z3;
                        i0dVar2 = i0dVar13;
                        TLRPC.Photo photo = kdi.a(i0dVar2) != null ? kdi.a(i0dVar2).photo : null;
                        BitmapDrawable i9 = photo != null ? uo5.i(photo.sizes) : null;
                        vm vmVar4 = this.I0;
                        String str3 = i0dVar2.attachPath;
                        if (z5) {
                            vmVar4.X(vo5.g(str3), s, vo5.g(i0dVar2.firstFramePath), s, i9, 0L, null, null, 0);
                        } else {
                            vmVar4.X(vo5.g(str3), s, null, null, i9, 0L, null, null, 0);
                        }
                    }
                    i0dVar13 = i0dVar2;
                } else {
                    z5 = z3;
                    v9b v9bVar5 = this.n0;
                    Drawable s3 = ((v9bVar5.R0 != null || v9bVar5.Q0) && (s9bVar = v9bVar5.w0) != null && (imageReceiver = s9bVar.c) != null && s9bVar.o == i0dVar13.id) ? imageReceiver.s() : null;
                    i0dVar13.dialogId = this.f1;
                    if (z16) {
                        qnc w = sc4.w(1000, qvd.b(kdi.a(i0dVar13)).thumbs);
                        if (s3 == null) {
                            s3 = uo5.i(qvd.b(kdi.a(i0dVar13)).thumbs);
                        }
                        vm vmVar5 = this.I0;
                        vo5 b4 = vo5.b(o3b.B(this.g2, i0dVar13));
                        String concat = s.concat("_pframe");
                        vo5 c = vo5.c(w, qvd.b(kdi.a(i0dVar13)));
                        i0dVar13 = i0dVar13;
                        vmVar5.W(null, null, b4, concat, c, s, s3, 0L, null, i0dVar13, 0);
                    } else {
                        i0dVar13 = i0dVar13;
                        TLRPC.Photo photo2 = kdi.a(i0dVar13) != null ? kdi.a(i0dVar13).photo : null;
                        if (photo2 == null || (arrayList = photo2.sizes) == null) {
                            this.I0.f();
                        } else {
                            if (s3 == null) {
                                s3 = uo5.i(arrayList);
                            }
                            qnc w2 = sc4.w(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                            sc4.w(800, photo2.sizes);
                            this.I0.W(null, null, vo5.h(w2, photo2), s, null, null, s3, 0L, null, i0dVar13, 0);
                        }
                    }
                }
                i0dVar13.dialogId = this.f1;
                this.N0.c(z ? null : i0dVar13, this.O0);
                this.s1.k(i0dVar13);
                boolean z17 = (this.G2 || (i0dVar3 = this.s1.a) == null || (i0dVar3 instanceof l0d) || (i0dVar3 instanceof m0d)) ? false : true;
                this.y2 = z17;
                this.w2 = z17;
                if (z17) {
                    z17 = this.s1.a() && this.s1.a.isPublic;
                    this.w2 = z17;
                }
                if (z17) {
                    i0d i0dVar16 = this.s1.a;
                    z17 = i0dVar16.pinned || !c4b.w(this.g2, i0dVar16);
                    this.w2 = z17;
                }
                this.x2 = z17;
                if (z17 && this.h1) {
                    jlb O0 = rd7.w1(this.g2).O0(Long.valueOf(-this.f1));
                    this.x2 = O0 != null && lc2.t0(O0);
                }
                if (this.y2) {
                    boolean z18 = this.h1;
                    int i10 = this.g2;
                    if (z18) {
                        jlb O02 = rd7.w1(i10).O0(Long.valueOf(-this.f1));
                        this.y2 = (O02 == null || lc2.K(false, O02) == null) ? false : true;
                    } else {
                        w8d b22 = rd7.w1(i10).b2(Long.valueOf(this.f1));
                        this.y2 = (b22 == null || hif.p(b22) == null || !this.s1.a.isPublic) ? false : true;
                    }
                }
                is7.o0.b(new zr7(is7.o(this.g2), this.f1, i0dVar13.id, (byte) 1));
                i0dVar4 = this.s1.a;
                if (i0dVar4 != null && !z) {
                    this.n0.S0 = i0dVar4.id;
                }
                this.n0.r0.A();
                this.C2 = true;
                if (!this.g1 || this.h1) {
                    c1(false);
                }
                e98 e98Var7 = this.s1;
                i0d i0dVar17 = e98Var7.a;
                n3b n3bVar9 = e98Var7.b;
                boolean z19 = ((i0dVar17 == null ? i0dVar17.id : (n3bVar9 == null || (s5bVar = n3bVar9.c) == null) ? 0 : s5bVar.f) == (i0dVar12 == null ? i0dVar12.id : (n3bVar8 == null || (s5bVar2 = n3bVar8.c) == null) ? 0 : s5bVar2.f) && (n3bVar8 == null || i0dVar17 == null || !TextUtils.equals(n3bVar8.e, i0dVar17.attachPath))) ? false : true;
                boolean z20 = (z19 || (this.y1 == z5 && this.x1 == z2 && this.z1 == z4)) ? false : true;
                v9bVar = this.n0;
                if (v9bVar != null && (gb6Var4 = v9bVar.E0) != null) {
                    i6 = this.t3;
                    lwbVar = gb6Var4.s;
                    if (i6 != Math.max(1, lwbVar != null ? 0 : lwbVar.participants_count)) {
                        z6 = true;
                        if ((n3bVar8 != null || (str = n3bVar8.e) == null || !str.equals(this.s1.c())) && (i0dVar12 == null || (i0dVar5 = this.s1.a) == null || i0dVar12.id != i0dVar5.id)) {
                            d88Var = this.F1;
                            if (d88Var != null) {
                                if (i0dVar12 != null && !TextUtils.isEmpty(d88Var.getEditField().getText())) {
                                    v9b v9bVar6 = this.n0;
                                    long j2 = i0dVar12.dialogId;
                                    Editable text = this.F1.getEditField().getText();
                                    v9bVar6.getClass();
                                    v9b.N(j2, i0dVar12, text);
                                }
                                ou3 editField = this.F1.getEditField();
                                v9b v9bVar7 = this.n0;
                                long j3 = this.f1;
                                i0d i0dVar18 = this.s1.a;
                                v9bVar7.getClass();
                                editField.setText(v9b.y(j3, i0dVar18));
                                boolean z21 = this.s1.f;
                                d88 d88Var4 = this.F1;
                                if (z21) {
                                    d88Var4.N1(false, false, false);
                                } else {
                                    d88Var4.N1(true, true, false);
                                }
                            }
                            if (this.s1.f) {
                                z0();
                            }
                            this.O0.c();
                            this.A0 = 0L;
                            this.C0 = false;
                            n3bVar3 = this.s1.b;
                            if (n3bVar3 != null) {
                                r39 r39Var = this.S0.d;
                                if (r39Var != null) {
                                    r39Var.e(false, n3bVar3.h);
                                }
                                this.S0.a.invalidate();
                            } else if (!z20) {
                                this.S0.h = 0.0f;
                            }
                            m88 m88Var = this.G0;
                            w31Var = w31.x;
                            if (w31Var != null && w31Var.h == m88Var) {
                                w31Var.b();
                            }
                            this.o0.J();
                            a0();
                            z6 = true;
                        }
                        if (!z6 || (n3bVar8 != null && this.s1.b == null)) {
                            this.S0.setOnSubtitleClick(null);
                            this.t3 = 0;
                            L0(this.f1, false, this.s1.f);
                            n3bVar4 = this.s1.b;
                            if (n3bVar4 != null) {
                                charSequence2 = n3bVar4.M ? md6.L0(2131750767) : c4b.u(this.S0.c[0], this.y1);
                            } else {
                                boolean u0 = u0();
                                e98 e98Var8 = this.s1;
                                if (u0) {
                                    i0d i0dVar19 = e98Var8.a;
                                    charSequence = "";
                                    if (i0dVar19 != null && kdi.a(i0dVar19) != null) {
                                        dsb dsbVar = kdi.a(this.s1.a).document;
                                        e98 e98Var9 = this.s1;
                                        if (dsbVar != null) {
                                            charSequence2 = md6.X(kdi.a(e98Var9.a).document.date);
                                        } else if (kdi.a(e98Var9.a).photo != null) {
                                            charSequence2 = md6.X(kdi.a(this.s1.a).photo.date);
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        v9b v9bVar8 = this.n0;
                                        if (v9bVar8 != null && (g3bVar = v9bVar8.R0) != null && (i0dVar7 = this.s1.a) != null && g3bVar.m(i0dVar7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new jm2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.S0.b(charSequence, z20);
                                    }
                                    yh5Var = this.j0;
                                    if (yh5Var != null) {
                                        yh5Var.f(false);
                                    }
                                    yh5Var2 = this.k0;
                                    if (yh5Var2 != null) {
                                        yh5Var2.f(false);
                                    }
                                } else {
                                    i0d i0dVar20 = e98Var8.a;
                                    if (i0dVar20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (kdi.a(i0dVar20) instanceof hfc) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.L0(2131748461));
                                        spannableStringBuilder.setSpan(new oa6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        v9b v9bVar9 = this.n0;
                                        if (v9bVar9 == null || (gb6Var = v9bVar9.E0) == null) {
                                            i2 = 1;
                                        } else {
                                            lwb lwbVar2 = gb6Var.s;
                                            i2 = 1;
                                            this.t3 = Math.max(1, lwbVar2 == null ? 0 : lwbVar2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) md6.I(Math.max(i2, this.t3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else {
                                        e98 e98Var10 = this.s1;
                                        if (e98Var10.a.date == -1) {
                                            charSequence2 = md6.L0(2131752587);
                                        } else {
                                            b2 = 2;
                                            if (e98Var10.g() != null) {
                                                k4b g = this.s1.g();
                                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                                j = 0;
                                                SpannableString spannableString2 = new SpannableString("r");
                                                spannableString2.setSpan(new jm2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                                if (g.b != null) {
                                                    zd0 zd0Var = new zd0(15.0f, this.g2, this.S0.c[0]);
                                                    SpannableString spannableString3 = new SpannableString("a");
                                                    spannableString3.setSpan(zd0Var, 0, 1, 33);
                                                    spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                    long longValue = g.b.longValue();
                                                    int i11 = this.g2;
                                                    if (longValue > 0) {
                                                        w8d b23 = rd7.w1(i11).b2(g.b);
                                                        zd0Var.e(b23);
                                                        spannableStringBuilder2.append((CharSequence) hif.r(b23));
                                                    } else {
                                                        jlb O03 = rd7.w1(i11).O0(Long.valueOf(-g.b.longValue()));
                                                        zd0Var.b(O03);
                                                        if (O03 != null) {
                                                            spannableStringBuilder2.append((CharSequence) O03.title);
                                                        }
                                                    }
                                                } else {
                                                    String str4 = this.s1.a.fwd_from.from_name;
                                                    if (str4 != null) {
                                                        spannableStringBuilder2.append((CharSequence) str4);
                                                    }
                                                }
                                                this.S0.setOnSubtitleClick(new iv5(this, g, (byte) 20));
                                                SpannableString spannableString4 = new SpannableString(".");
                                                dq3 dq3Var = new dq3();
                                                dq3Var.b = pm.M(1.5f);
                                                dq3Var.c = 5.0f;
                                                spannableString4.setSpan(dq3Var, 0, spannableString4.length(), 33);
                                                spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) md6.P(this.s1.a.date));
                                                charSequence = spannableStringBuilder2;
                                                z20 = false;
                                                b = 4;
                                            } else {
                                                j = 0;
                                                if (!this.i1 || (i0dVar6 = this.s1.a) == null || i0dVar6.from_id == null) {
                                                    b = 4;
                                                    String X = md6.X(this.s1.a.date);
                                                    String str5 = X;
                                                    if (this.s1.a.edited) {
                                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                        dq3 dq3Var2 = new dq3();
                                                        dq3Var2.b = pm.M(1.5f);
                                                        dq3Var2.c = 5.0f;
                                                        valueOf.append((CharSequence) " . ").setSpan(dq3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                        valueOf.append((CharSequence) md6.L0(2131751133));
                                                        str5 = valueOf;
                                                    }
                                                    charSequence = str5;
                                                } else {
                                                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                    zd0 zd0Var2 = new zd0(15.0f, this.g2, this.S0.c[0]);
                                                    SpannableString spannableString5 = new SpannableString("a");
                                                    spannableString5.setSpan(zd0Var2, 0, 1, 33);
                                                    spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                    long n = pth.n(this.s1.a.from_id);
                                                    int i12 = this.g2;
                                                    if (n > 0) {
                                                        w8d b24 = rd7.w1(i12).b2(Long.valueOf(n));
                                                        zd0Var2.e(b24);
                                                        spannableStringBuilder3.append((CharSequence) hif.r(b24));
                                                    } else {
                                                        jlb O04 = rd7.w1(i12).O0(Long.valueOf(-n));
                                                        zd0Var2.b(O04);
                                                        if (O04 != null) {
                                                            spannableStringBuilder3.append((CharSequence) O04.title);
                                                        }
                                                    }
                                                    b = 4;
                                                    this.S0.setOnSubtitleClick(new g00(this, n, b));
                                                    SpannableString spannableString6 = new SpannableString(".");
                                                    dq3 dq3Var3 = new dq3();
                                                    dq3Var3.b = pm.M(1.5f);
                                                    dq3Var3.c = 5.0f;
                                                    spannableString6.setSpan(dq3Var3, 0, spannableString6.length(), 33);
                                                    spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) md6.P(this.s1.a.date));
                                                    charSequence = spannableStringBuilder3;
                                                    z20 = false;
                                                }
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    yh5Var = this.j0;
                                    if (yh5Var != null) {
                                    }
                                    yh5Var2 = this.k0;
                                    if (yh5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            yh5Var = this.j0;
                            if (yh5Var != null) {
                            }
                            yh5Var2 = this.k0;
                            if (yh5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        e98 e98Var11 = this.s1;
                        i0dVar8 = e98Var11.a;
                        if (i0dVar12 == i0dVar8 && n3bVar8 == e98Var11.b) {
                        }
                        this.s1.l();
                        e98Var = this.s1;
                        if ((!e98Var.g || i0dVar12 != e98Var.a) && (b98Var = this.u1) != null) {
                            v9b v9bVar10 = ((n9b) b98Var).d;
                            v9bVar10.c1 = false;
                            v9bVar10.U();
                        }
                        e98 e98Var12 = this.s1;
                        z7 = (e98Var12.f || (v9bVar2 = this.n0) == null || (gb6Var3 = v9bVar2.E0) == null || !e98Var12.i(gb6Var3.j()) || !this.n0.E0.e()) ? false : true;
                        if (z7 != this.k1) {
                            this.k1 = z7;
                            if (z7) {
                                j0();
                            }
                            if (this.K1 != null && (this.j1 || this.k1)) {
                                Y0();
                            }
                            d88 d88Var5 = this.F1;
                            if (d88Var5 != null) {
                                d88Var5.setEnabled((!this.j1 || this.s1.f) && !this.k1);
                                this.F1.P2();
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
                            d88 d88Var6 = this.F1;
                            if (d88Var6 != null) {
                                d88Var6.setVisibility(8);
                            }
                            j88 j88Var = this.A1;
                            if (j88Var != null) {
                                j88Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.s0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            jlb O05 = this.f1 < j ? rd7.w1(this.g2).O0(Long.valueOf(-this.f1)) : null;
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
                                if ((hif.C(this.f1) || u0()) && (d88Var2 = this.F1) != null) {
                                    d88Var2.setVisibility(8);
                                } else if (!this.g1 && ((!this.h1 || (this.i1 && (lc2.q(O05) || lc2.s0(O05)))) && (d88Var3 = this.F1) != null)) {
                                    b3 = 0;
                                    d88Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            d88 d88Var7 = this.F1;
                            if (d88Var7 != null) {
                                d88Var7.setOnSendButtonLongClick(this.s1.f ? new u78(this, b3) : null);
                                d88 d88Var8 = this.F1;
                                boolean z22 = this.s1.f;
                                p0(true);
                                d88Var8.b2(z22);
                                this.F1.i2(this.s1.f && !p0(true) && (this.Z1 || this.F1.a1), true);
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
                            d88 d88Var9 = this.F1;
                            if (d88Var9 != null) {
                                d88Var9.setEnabled((!this.j1 || this.s1.f) && !this.k1);
                            }
                            j88 j88Var2 = this.A1;
                            if (j88Var2 != null) {
                                j88Var2.setVisibility((!this.g1 || this.s1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.E2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (hif.C(this.f1)) {
                                k0();
                                this.F2.setVisibility(0);
                            } else {
                                k27 k27Var = this.F2;
                                if (k27Var != null) {
                                    k27Var.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.s0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(u0() ? 8 : 0);
                            }
                        }
                        jz1Var = this.G1;
                        if (jz1Var != null) {
                            d88 d88Var10 = this.F1;
                            jz1Var.setVisibility((d88Var10 == null || d88Var10.getVisibility() != 0 || this.s1.f) ? 8 : 0);
                        }
                        pm2Var = this.B1;
                        if (pm2Var != null) {
                            pm2Var.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.B1.a(this.p0.j0, false);
                            this.B1.setCount(this.p0.getUnreadMessagesCount());
                        }
                        vk7Var = this.E1;
                        if (vk7Var != null) {
                            if (!this.G2) {
                                e98 e98Var13 = this.s1;
                                if (e98Var13.f && (gb6Var2 = gb6.Q) != null && e98Var13.i(gb6Var2.j())) {
                                    i5 = 0;
                                    vk7Var.setVisibility(i5);
                                    vk7 vk7Var2 = this.E1;
                                    gb6 gb6Var5 = gb6.Q;
                                    vk7Var2.b(gb6Var5 == null && gb6Var5.r(), true);
                                    vk7 vk7Var3 = this.E1;
                                    gb6 gb6Var6 = gb6.Q;
                                    vk7Var3.a(gb6Var6 != null || gb6Var6.J, true);
                                }
                            }
                            i5 = 8;
                            vk7Var.setVisibility(i5);
                            vk7 vk7Var22 = this.E1;
                            gb6 gb6Var52 = gb6.Q;
                            vk7Var22.b(gb6Var52 == null && gb6Var52.r(), true);
                            vk7 vk7Var32 = this.E1;
                            gb6 gb6Var62 = gb6.Q;
                            vk7Var32.a(gb6Var62 != null || gb6Var62.J, true);
                        }
                        if (this.D1 != null) {
                            this.C1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            this.D1.setVisibility((this.G2 || !this.s1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.D1.getLayoutParams();
                            vk7 vk7Var4 = this.E1;
                            int M = pm.M((vk7Var4 == null || vk7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.D1.setLayoutParams(layoutParams);
                            }
                        }
                        e98Var2 = this.s1;
                        if (!e98Var2.f || ((e98Var2.h == null && e98Var2.g() == null && this.s1.e() == null) || this.G2)) {
                            if (this.o1) {
                                v9b v9bVar11 = ((n9b) this.u1).d;
                                v9bVar11.O0 = false;
                                v9bVar11.U();
                                b98 b98Var2 = this.u1;
                                this.N2 = false;
                                ((n9b) b98Var2).e();
                            }
                            this.o0.setVisibility(8);
                        } else {
                            o4b o4bVar = this.o0.e0;
                            e98 e98Var14 = this.s1;
                            CharSequence charSequence3 = e98Var14.h;
                            k4b g2 = e98Var14.g();
                            k4b e = this.s1.e();
                            if (this.n0.c1) {
                                e98 e98Var15 = this.s1;
                                if (!e98Var15.g && (i0dVar11 = e98Var15.a) != null && i0dVar11.translated) {
                                    z10 = true;
                                    o4bVar.b(charSequence3, g2, e, z10, i0dVar12 != this.s1.a);
                                    this.o0.setVisibility(0);
                                }
                            }
                            z10 = false;
                            o4bVar.b(charSequence3, g2, e, z10, i0dVar12 != this.s1.a);
                            this.o0.setVisibility(0);
                        }
                        i0dVar9 = this.s1.a;
                        if (i0dVar9 == null && (kdi.a(i0dVar9) instanceof hfc)) {
                            if (this.p0.q(this.f1, ((hfc) kdi.a(this.s1.a)).call)) {
                                this.p0.p(false, false);
                                this.o3 = j;
                                d88 d88Var11 = this.F1;
                                if (d88Var11 != null) {
                                    d88Var11.Q(true);
                                    this.F1.S2();
                                    b0(true);
                                }
                            }
                            this.p0.setVisibility(0);
                        } else {
                            this.p0.q(this.f1, null);
                            this.p0.setVisibility(8);
                        }
                        this.G0.invalidate();
                        if (this.u1 != null && w0()) {
                            ((n9b) this.u1).a(this.n1, this.f1);
                        }
                        z8 = this.h1;
                        ImageView imageView3 = this.r0;
                        boolean z23 = this.w2;
                        if (z8) {
                            if (z23 && !this.s1.f) {
                                b = 0;
                            }
                            imageView3.setVisibility(b);
                            j88 j88Var3 = this.t0;
                            if (j88Var3 != null) {
                                j88Var3.setVisibility((!this.x2 || this.s1.f) ? 8 : 0);
                            }
                            this.h0.setVisibility((this.z1 || this.s1.f) ? 8 : 0);
                        } else {
                            if (z23 && !this.s1.f) {
                                b = 0;
                            }
                            imageView3.setVisibility(b);
                            j88 j88Var4 = this.t0;
                            if (j88Var4 != null) {
                                j88Var4.setVisibility(8);
                            }
                            this.h0.setVisibility((this.g1 || this.s1.f) ? 8 : 0);
                            this.h0.getLayoutParams().width = pm.M(40.0f);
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
                        if (this.n0.R0 != null && (i0dVar10 = this.s1.a) != null) {
                            int i13 = i0dVar10.id;
                            i4 = 0;
                            while (true) {
                                if (i4 < this.n0.R0.i.size()) {
                                    n57 n57Var = (n57) this.n0.R0.i.get(i4);
                                    if (n57Var != null && n57Var.j1() == i13) {
                                        this.p1 = i4;
                                        break;
                                    }
                                    i4++;
                                } else {
                                    break;
                                }
                            }
                        }
                        int i14 = this.n1;
                        this.q1 = i14;
                        int i15 = this.e1;
                        this.r1 = i15;
                        if (this.n0.U0) {
                            this.q1 = (i15 - 1) - i14;
                        }
                        z9 = this.s1.e;
                        c6 c6Var = this.c0;
                        if (z9) {
                            c6Var.setVisibility(0);
                            this.I2 = this.s1.h() ? 1.0f : 0.5f;
                            boolean h = this.s1.h();
                            p39 p39Var = this.d0;
                            if (h) {
                                p39Var.setVisibility(0);
                                this.e0.setVisibility(8);
                                c6 c6Var2 = this.c0;
                                this.n0.getClass();
                                c6Var2.setContentDescription(md6.L0(!v9b.G1 ? 2131747915 : 2131743200));
                            } else {
                                p39Var.setVisibility(8);
                                this.e0.setVisibility(0);
                                this.c0.setContentDescription(md6.L0(2131747687));
                            }
                            this.c0.setAlpha((1.0f - this.H3) * this.I2);
                        } else {
                            c6Var.setVisibility(8);
                        }
                        e98 e98Var16 = this.s1;
                        n3bVar5 = e98Var16.b;
                        if (n3bVar5 != null) {
                            this.g0.a(this.g1, n3bVar5, z19 && this.F3);
                        } else {
                            i0d i0dVar21 = e98Var16.a;
                            k7b k7bVar = this.g0;
                            boolean z24 = this.g1;
                            if (i0dVar21 != null) {
                                k7bVar.b(z24, i0dVar21, z19 && this.F3);
                            } else {
                                k7bVar.b(z24, null, z19 && this.F3);
                            }
                        }
                        this.F3 = false;
                        this.g0.setTranslationX(this.c0.getVisibility() == 0 ? -pm.M(44.0f) : 0.0f);
                        if (z6) {
                            this.U2 = false;
                            i0d i0dVar22 = this.s1.a;
                            if (i0dVar22 == null || (zpcVar = i0dVar22.sent_reaction) == null) {
                                this.i0.setReaction(null);
                            } else {
                                this.i0.setReaction(a69.e(zpcVar));
                            }
                        }
                        n3bVar6 = this.s1.b;
                        if (n3bVar6 == null && n3bVar6.M) {
                            g0();
                            this.N1.set(this.s1.b.c.x);
                            this.N1.setVisibility(0);
                            ViewPropertyAnimator viewPropertyAnimator = this.O1;
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.cancel();
                                this.O1 = null;
                            }
                            t5b t5bVar = this.N1;
                            if (z19) {
                                ViewPropertyAnimator interpolator = t5bVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(q33.h);
                                this.O1 = interpolator;
                                interpolator.start();
                            } else {
                                t5bVar.setAlpha(1.0f);
                            }
                        } else if (this.N1 != null) {
                            ViewPropertyAnimator viewPropertyAnimator2 = this.O1;
                            if (viewPropertyAnimator2 != null) {
                                viewPropertyAnimator2.cancel();
                                this.O1 = null;
                            }
                            if (z19 && this.N1.getVisibility() == 0) {
                                ViewPropertyAnimator withEndAction = this.N1.animate().alpha(0.0f).setDuration(180L).setInterpolator(q33.h).withEndAction(new r78(this, b2));
                                this.O1 = withEndAction;
                                withEndAction.start();
                            } else {
                                this.N1.setAlpha(0.0f);
                                this.N1.setVisibility(8);
                            }
                        }
                        d98 d98Var = this.b1;
                        this.n0.getClass();
                        d98Var.a(v9b.G1, false);
                        if (this.o1 && this.s1.a != null) {
                            xc4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                        }
                        if (this.g1) {
                            i3a.d(this.g2, this.f1, this.s1.a);
                        }
                        xg0 xg0Var = this.S0.b;
                        g3b g3bVar3 = this.n0.R0;
                        xg0Var.setPadding(0, 0, (g3bVar3 != null || g3bVar3.g() == this.r1) ? 0 : pm.M(56.0f), 0);
                        rd7.w1(this.g2).o4.n(this.s1.a);
                        if (!z && !this.g1 && this.d3 == null && !yda.R && yda.S) {
                            r78 r78Var = new r78(this, (byte) 3);
                            this.d3 = r78Var;
                            pm.i3(r78Var, 500L);
                        }
                        yh5Var3 = this.k0;
                        if ((yh5Var3 != null || !yh5Var3.c0) && this.s1.h()) {
                            this.n0.getClass();
                            if (v9b.G1) {
                                i3 = 0;
                                if (rd7.g1().getInt("taptostorysoundhint", 0) < 2) {
                                    pm.r(this.u3);
                                    pm.i3(this.u3, 250L);
                                }
                                imageView = this.a0;
                                if (imageView != null) {
                                    imageView.setVisibility((!u0() || v0() || ((e98Var3 = this.s1) != null && e98Var3.e)) ? i3 : 8);
                                }
                                imageView2 = this.b0;
                                if (imageView2 == null) {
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
                        if (imageView2 == null) {
                        }
                    }
                }
                z6 = false;
                if (n3bVar8 != null) {
                }
                d88Var = this.F1;
                if (d88Var != null) {
                }
                if (this.s1.f) {
                }
                this.O0.c();
                this.A0 = 0L;
                this.C0 = false;
                n3bVar3 = this.s1.b;
                if (n3bVar3 != null) {
                }
                m88 m88Var2 = this.G0;
                w31Var = w31.x;
                if (w31Var != null) {
                    w31Var.b();
                }
                this.o0.J();
                a0();
                z6 = true;
                if (z6) {
                }
                this.S0.setOnSubtitleClick(null);
                this.t3 = 0;
                L0(this.f1, false, this.s1.f);
                n3bVar4 = this.s1.b;
                if (n3bVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                yh5Var = this.j0;
                if (yh5Var != null) {
                }
                yh5Var2 = this.k0;
                if (yh5Var2 != null) {
                }
                e98 e98Var112 = this.s1;
                i0dVar8 = e98Var112.a;
                if (i0dVar12 == i0dVar8) {
                }
                this.s1.l();
                e98Var = this.s1;
                if (!e98Var.g) {
                }
                v9b v9bVar102 = ((n9b) b98Var).d;
                v9bVar102.c1 = false;
                v9bVar102.U();
                e98 e98Var122 = this.s1;
                if (e98Var122.f) {
                }
                if (z7 != this.k1) {
                }
                linearLayout = this.K1;
                if (linearLayout != null) {
                }
                if (this.G2) {
                }
                jz1Var = this.G1;
                if (jz1Var != null) {
                }
                pm2Var = this.B1;
                if (pm2Var != null) {
                }
                vk7Var = this.E1;
                if (vk7Var != null) {
                }
                if (this.D1 != null) {
                }
                e98Var2 = this.s1;
                if (e98Var2.f) {
                }
                if (this.o1) {
                }
                this.o0.setVisibility(8);
                i0dVar9 = this.s1.a;
                if (i0dVar9 == null) {
                }
                this.p0.q(this.f1, null);
                this.p0.setVisibility(8);
                this.G0.invalidate();
                if (this.u1 != null) {
                    ((n9b) this.u1).a(this.n1, this.f1);
                }
                z8 = this.h1;
                ImageView imageView32 = this.r0;
                boolean z232 = this.w2;
                if (z8) {
                }
                this.h0.requestLayout();
                this.n0.h1.append(this.f1, i);
                if (this.o1) {
                }
                this.p0.setLivePlayer(this.n0.E0);
                this.p1 = 0;
                if (this.n0.R0 != null) {
                    int i132 = i0dVar10.id;
                    i4 = 0;
                    while (true) {
                        if (i4 < this.n0.R0.i.size()) {
                        }
                        i4++;
                    }
                }
                int i142 = this.n1;
                this.q1 = i142;
                int i152 = this.e1;
                this.r1 = i152;
                if (this.n0.U0) {
                }
                z9 = this.s1.e;
                c6 c6Var3 = this.c0;
                if (z9) {
                }
                e98 e98Var162 = this.s1;
                n3bVar5 = e98Var162.b;
                if (n3bVar5 != null) {
                }
                this.F3 = false;
                this.g0.setTranslationX(this.c0.getVisibility() == 0 ? -pm.M(44.0f) : 0.0f);
                if (z6) {
                }
                n3bVar6 = this.s1.b;
                if (n3bVar6 == null) {
                }
                if (this.N1 != null) {
                }
                d98 d98Var2 = this.b1;
                this.n0.getClass();
                d98Var2.a(v9b.G1, false);
                if (this.o1) {
                    xc4.b("StoryViewer displayed story dialogId=" + this.f1 + " storyId=" + this.s1.a.id + " " + this.s1.d());
                }
                if (this.g1) {
                }
                xg0 xg0Var2 = this.S0.b;
                g3b g3bVar32 = this.n0.R0;
                xg0Var2.setPadding(0, 0, (g3bVar32 != null || g3bVar32.g() == this.r1) ? 0 : pm.M(56.0f), 0);
                rd7.w1(this.g2).o4.n(this.s1.a);
                if (!z) {
                    r78 r78Var2 = new r78(this, (byte) 3);
                    this.d3 = r78Var2;
                    pm.i3(r78Var2, 500L);
                }
                yh5Var3 = this.k0;
                if (yh5Var3 != null) {
                }
                this.n0.getClass();
                if (v9b.G1) {
                }
                i3 = 0;
                imageView = this.a0;
                if (imageView != null) {
                }
                imageView2 = this.b0;
                if (imageView2 == null) {
                }
            }
        }
        z5 = z3;
        i0dVar4 = this.s1.a;
        if (i0dVar4 != null) {
            this.n0.S0 = i0dVar4.id;
        }
        this.n0.r0.A();
        this.C2 = true;
        if (!this.g1) {
        }
        c1(false);
        e98 e98Var72 = this.s1;
        i0d i0dVar172 = e98Var72.a;
        n3b n3bVar92 = e98Var72.b;
        if ((i0dVar172 == null ? i0dVar172.id : (n3bVar92 == null || (s5bVar = n3bVar92.c) == null) ? 0 : s5bVar.f) == (i0dVar12 == null ? i0dVar12.id : (n3bVar8 == null || (s5bVar2 = n3bVar8.c) == null) ? 0 : s5bVar2.f)) {
        }
        if (z19) {
        }
        v9bVar = this.n0;
        if (v9bVar != null) {
            i6 = this.t3;
            lwbVar = gb6Var4.s;
            if (i6 != Math.max(1, lwbVar != null ? 0 : lwbVar.participants_count)) {
            }
        }
        z6 = false;
        if (n3bVar8 != null) {
        }
        d88Var = this.F1;
        if (d88Var != null) {
        }
        if (this.s1.f) {
        }
        this.O0.c();
        this.A0 = 0L;
        this.C0 = false;
        n3bVar3 = this.s1.b;
        if (n3bVar3 != null) {
        }
        m88 m88Var22 = this.G0;
        w31Var = w31.x;
        if (w31Var != null) {
        }
        this.o0.J();
        a0();
        z6 = true;
        if (z6) {
        }
        this.S0.setOnSubtitleClick(null);
        this.t3 = 0;
        L0(this.f1, false, this.s1.f);
        n3bVar4 = this.s1.b;
        if (n3bVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        yh5Var = this.j0;
        if (yh5Var != null) {
        }
        yh5Var2 = this.k0;
        if (yh5Var2 != null) {
        }
        e98 e98Var1122 = this.s1;
        i0dVar8 = e98Var1122.a;
        if (i0dVar12 == i0dVar8) {
        }
        this.s1.l();
        e98Var = this.s1;
        if (!e98Var.g) {
        }
        v9b v9bVar1022 = ((n9b) b98Var).d;
        v9bVar1022.c1 = false;
        v9bVar1022.U();
        e98 e98Var1222 = this.s1;
        if (e98Var1222.f) {
        }
        if (z7 != this.k1) {
        }
        linearLayout = this.K1;
        if (linearLayout != null) {
        }
        if (this.G2) {
        }
        jz1Var = this.G1;
        if (jz1Var != null) {
        }
        pm2Var = this.B1;
        if (pm2Var != null) {
        }
        vk7Var = this.E1;
        if (vk7Var != null) {
        }
        if (this.D1 != null) {
        }
        e98Var2 = this.s1;
        if (e98Var2.f) {
        }
        if (this.o1) {
        }
        this.o0.setVisibility(8);
        i0dVar9 = this.s1.a;
        if (i0dVar9 == null) {
        }
        this.p0.q(this.f1, null);
        this.p0.setVisibility(8);
        this.G0.invalidate();
        if (this.u1 != null) {
        }
        z8 = this.h1;
        ImageView imageView322 = this.r0;
        boolean z2322 = this.w2;
        if (z8) {
        }
        this.h0.requestLayout();
        this.n0.h1.append(this.f1, i);
        if (this.o1) {
        }
        this.p0.setLivePlayer(this.n0.E0);
        this.p1 = 0;
        if (this.n0.R0 != null) {
        }
        int i1422 = this.n1;
        this.q1 = i1422;
        int i1522 = this.e1;
        this.r1 = i1522;
        if (this.n0.U0) {
        }
        z9 = this.s1.e;
        c6 c6Var32 = this.c0;
        if (z9) {
        }
        e98 e98Var1622 = this.s1;
        n3bVar5 = e98Var1622.b;
        if (n3bVar5 != null) {
        }
        this.F3 = false;
        this.g0.setTranslationX(this.c0.getVisibility() == 0 ? -pm.M(44.0f) : 0.0f);
        if (z6) {
        }
        n3bVar6 = this.s1.b;
        if (n3bVar6 == null) {
        }
        if (this.N1 != null) {
        }
        d98 d98Var22 = this.b1;
        this.n0.getClass();
        d98Var22.a(v9b.G1, false);
        if (this.o1) {
        }
        if (this.g1) {
        }
        xg0 xg0Var22 = this.S0.b;
        g3b g3bVar322 = this.n0.R0;
        xg0Var22.setPadding(0, 0, (g3bVar322 != null || g3bVar322.g() == this.r1) ? 0 : pm.M(56.0f), 0);
        rd7.w1(this.g2).o4.n(this.s1.a);
        if (!z) {
        }
        yh5Var3 = this.k0;
        if (yh5Var3 != null) {
        }
        this.n0.getClass();
        if (v9b.G1) {
        }
        i3 = 0;
        imageView = this.a0;
        if (imageView != null) {
        }
        imageView2 = this.b0;
        if (imageView2 == null) {
        }
    }

    public final void X(Runnable runnable) {
        if (rd7.w1(this.g2).B2()) {
            kzg.b(this.g2);
            return;
        }
        int i = yda.Z;
        if (i <= 0 || !this.O2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        yda.Z = i2;
        yda.R(i2);
        bf bfVar = new bf(0, this.f0, getContext());
        bfVar.setTitle(md6.M0(2131744290, null));
        bfVar.n(md6.M0(2131744291, null));
        String M0 = md6.M0(2131746276, null);
        gg ggVar = new gg(runnable, (byte) 15);
        bfVar.p0 = M0;
        bfVar.q0 = ggVar;
        String M02 = md6.M0(2131752532, null);
        r28 r28Var = new r28((byte) 7);
        bfVar.r0 = M02;
        bfVar.s0 = r28Var;
        bfVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02eb  */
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
        i0d i0dVar;
        ArrayList<qnc> arrayList6;
        int i3;
        String str2;
        i0d i0dVar2;
        int i4;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int max = (int) (Math.max(pm.f1().x, pm.f1().y) / pm.p);
        String p = vd4.p(max, max, "_");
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
            ((x49) arrayList.get(i6)).b(false);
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
                    K0((n3b) arrayList14.get(i - arrayList2.size()), imageReceiver, p);
                } else if (!arrayList2.isEmpty()) {
                    if (i < 0) {
                        i = i5;
                    }
                    if (i >= arrayList2.size()) {
                        i = arrayList2.size() - 1;
                    }
                    i0d i0dVar3 = (i0d) arrayList2.get(i);
                    long j = this.f1;
                    i0dVar3.dialogId = j;
                    n3b s = this.w1.s(j, i0dVar3);
                    if (s != null) {
                        K0(s, imageReceiver, p);
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        i4 = i5;
                        arrayList5 = arrayList;
                        i2 = i7;
                        str = null;
                        i0dVar = i0dVar3;
                    } else {
                        int i10 = (kdi.a(i0dVar3) == null || !n57.Y4(qvd.b(kdi.a(i0dVar3)))) ? i5 : 1;
                        if (i0dVar3.attachPath != null) {
                            int i11 = i10;
                            if (kdi.a(i0dVar3) == null) {
                                i11 = i0dVar3.attachPath.toLowerCase().endsWith(".mp4");
                            }
                            String str3 = i0dVar3.attachPath;
                            if (i11 != 0) {
                                str2 = null;
                                i0dVar2 = i0dVar3;
                                arrayList3 = arrayList11;
                                i2 = i7;
                                arrayList4 = arrayList12;
                                arrayList5 = arrayList;
                                i3 = i5;
                                imageReceiver.W(vo5.g(str3), p.concat("_pframe"), vo5.g(i0dVar3.firstFramePath), p, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                i0dVar2 = i0dVar3;
                                String str4 = p;
                                imageReceiver.X(vo5.g(str3), str4, null, null, null, 0L, null, null, 0);
                                p = str4;
                            }
                            str = str2;
                            i0dVar = i0dVar2;
                            i4 = i3;
                        } else {
                            arrayList3 = arrayList11;
                            arrayList4 = arrayList12;
                            boolean z = i5;
                            arrayList5 = arrayList;
                            i2 = i7;
                            ImageReceiver imageReceiver2 = imageReceiver;
                            if (i10 != 0) {
                                qnc y = sc4.y(qvd.b(kdi.a(i0dVar3)).thumbs, 1000, z, null, z);
                                i0dVar = i0dVar3;
                                vo5 b = vo5.b(o3b.B(this.g2, i0dVar));
                                String concat = p.concat("_pframe");
                                vo5 c = vo5.c(y, qvd.b(kdi.a(i0dVar)));
                                str = null;
                                imageReceiver2.W(b, concat, c, p, null, null, null, 0L, null, i0dVar, 0);
                                i4 = z;
                            } else {
                                str = null;
                                i0dVar = i0dVar3;
                                TLRPC.Photo photo = kdi.a(i0dVar) != null ? kdi.a(i0dVar).photo : null;
                                if (photo == null || (arrayList6 = photo.sizes) == null) {
                                    imageReceiver2.f();
                                    i4 = z;
                                } else {
                                    qnc y2 = sc4.y(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    sc4.w(800, photo.sizes);
                                    imageReceiver2.W(null, null, vo5.h(y2, photo), p, null, null, null, 0L, null, i0dVar, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    if (kdi.a(i0dVar) == null || !n57.Y4(qvd.b(kdi.a(i0dVar)))) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        dsb B = o3b.B(this.g2, i0dVar);
                        if (i0dVar.fileReference == 0) {
                            i0dVar.fileReference = sc4.I(this.g2).H(i0dVar);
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
                            sb.append(i0dVar.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(sc4.D(B), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = B.file_reference;
                            if (bArr == null) {
                                bArr = new byte[i4];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(i0dVar.id);
                            sb.append("&did=");
                            sb.append(i0dVar.dialogId);
                            String sb2 = sb.toString();
                            arrayList7 = arrayList3;
                            try {
                                arrayList7.add(Uri.parse("tg://" + sc4.t(str, B) + sb2));
                                arrayList8 = arrayList4;
                                try {
                                    arrayList8.add(B);
                                    i7 = i2;
                                    if (i7 == 1) {
                                        try {
                                            if ((gr3.c() >= 3000000 ? true : i4) != false) {
                                                sc4.I(this.g2).a0(B, i0dVar, 1, 1);
                                            }
                                        } catch (UnsupportedEncodingException e) {
                                            e = e;
                                            e.printStackTrace();
                                            if (i0dVar.media_areas != null) {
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
                                if (i0dVar.media_areas != null) {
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
                    if (i0dVar.media_areas != null) {
                        int i12 = i4;
                        while (i12 < i0dVar.media_areas.size()) {
                            if (i0dVar.media_areas.get(i12) instanceof w8c) {
                                w8c w8cVar = (w8c) i0dVar.media_areas.get(i12);
                                x49 x49Var = new x49(this);
                                x49Var.e(a69.e(w8cVar.reaction));
                                x49Var.b(this.E0);
                                arrayList10 = arrayList5;
                                arrayList10.add(x49Var);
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
        n9b n9bVar = (n9b) this.u1;
        v9b v9bVar = n9bVar.d;
        if (yda.j() && yda.b()) {
            boolean z2 = v9bVar.K0;
            ArrayList arrayList17 = v9bVar.P0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((u9b) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                u9b u9bVar = new u9b(v9bVar, v9bVar.G0, v9bVar.F0);
                u9bVar.setOnSeekUpdate(new l3b(n9bVar, u9bVar, (byte) 24));
                u9bVar.uri = uri;
                dsb dsbVar = (dsb) arrayList16.get(i16);
                u9bVar.document = dsbVar;
                if (dsbVar != null) {
                    fe4.M.put(Long.valueOf(dsbVar.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = fe4.L;
                }
                u9bVar.preparePlayer(uri, v9b.G1, v9b.E1);
                arrayList17.add(u9bVar);
                if (arrayList17.size() > 2) {
                    ((u9b) arrayList17.remove(i13)).release(null);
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
        c98 c98Var = this.S0;
        md0 md0Var = this.R0;
        if (j >= 0) {
            this.g1 = j == yhf.h(this.g2).e();
            w8d b2 = rd7.w1(this.g2).b2(Long.valueOf(this.f1));
            jrc R2 = rd7.w1(this.g2).R2(this.f1);
            this.j1 = !yhf.h(this.g2).p() && (R2 instanceof mrc);
            this.l1 = pth.j(R2);
            md0Var.p(b2);
            c98Var.a.getImageReceiver().S(b2, md0Var, null);
            L0(this.f1, true, false);
        } else {
            this.g1 = false;
            this.h1 = true;
            if (this.w1.g(j)) {
                this.f3 = true;
            } else {
                boolean z = i21.a;
            }
            jlb O0 = rd7.w1(this.g2).O0(Long.valueOf(-this.f1));
            boolean V = lc2.V(O0);
            this.i1 = !V;
            if (!V && rd7.w1(this.g2).P0(-this.f1) == null) {
                hg7.c0(this.g2).J0(-this.f1, true, new CountDownLatch(1), false, false, 0);
            }
            this.j1 = this.i1 && !lc2.q(O0);
            this.l1 = rd7.w1(this.g2).Q1(this.f1);
            md0Var.o(O0);
            c98Var.a.getImageReceiver().S(O0, md0Var, null);
            L0(this.f1, true, false);
        }
        if (this.o1 && (this.g1 || this.h1)) {
            o3b o3bVar = this.w1;
            long j2 = this.f1;
            xj6 xj6Var = o3bVar.m;
            esf esfVar = (esf) xj6Var.f(j2);
            if (esfVar == null) {
                esfVar = new esf(o3bVar.a, j2, o3bVar);
                xj6Var.k(j2, esfVar);
            }
            esfVar.b(true);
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
        m88 m88Var = this.G0;
        v9b v9bVar = this.n0;
        int i2 = 8;
        e98 e98Var = this.s1;
        if (z2) {
            l0();
            if (this.F1 == null && (this.i1 || e98Var.f)) {
                f0();
            }
            if (this.F1 != null) {
                jlb O02 = rd7.w1(this.g2).O0(Long.valueOf(-this.f1));
                d88 d88Var = this.F1;
                if (e98Var.f || (!u0() && this.i1 && (lc2.q(O02) || lc2.s0(O02)))) {
                    i2 = 0;
                }
                d88Var.setVisibility(i2);
                d88 d88Var2 = this.F1;
                boolean z3 = e98Var.f;
                p0(true);
                d88Var2.b2(z3);
                this.F1.i2(e98Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                ou3 editField = this.F1.getEditField();
                long j3 = this.f1;
                i0d i0dVar = e98Var.a;
                v9bVar.getClass();
                editField.setText(v9b.y(j3, i0dVar));
                this.F1.T1(this.g2, this.f1);
                this.F1.K2(O02, null);
            }
            wo woVar = this.u0;
            e53 e53Var = this.f0;
            if (woVar == null) {
                wo woVar2 = new wo(false, false, false);
                this.u0 = woVar2;
                j88 j88Var = this.h0;
                woVar2.setCallback(j88Var);
                this.u0.u(e53Var.h(eve.A6));
                this.u0.w(pm.M(14.0f));
                this.w0 = new un(j88Var);
            }
            j88 j88Var2 = this.t0;
            if (j88Var2 != null && this.v0 == null) {
                wo woVar3 = new wo(false, false, false);
                this.v0 = woVar3;
                woVar3.setCallback(j88Var2);
                this.v0.u(e53Var.h(eve.A6));
                this.v0.w(pm.M(14.0f));
                this.x0 = new un(j88Var2);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            this.e1 = getStoriesCount();
            m88Var.invalidate();
            invalidate();
        } else if (this.g1) {
            l0();
            boolean z4 = e98Var.f;
            j88 j88Var3 = this.A1;
            if (z4) {
                j88Var3.setVisibility(8);
                if (this.F1 == null) {
                    f0();
                }
                this.F1.setVisibility(0);
            } else {
                j88Var3.setVisibility(0);
                d88 d88Var3 = this.F1;
                if (d88Var3 != null) {
                    d88Var3.setVisibility(8);
                }
            }
            d88 d88Var4 = this.F1;
            if (d88Var4 != null) {
                boolean z5 = e98Var.f;
                p0(true);
                d88Var4.b2(z5);
                this.F1.i2(e98Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.d1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(v9bVar.S0));
                    if (indexOf < 0 && !this.d1.isEmpty()) {
                        if (v9bVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (v9bVar.S0 < ((Integer) b50.g(1, this.d1)).intValue()) {
                            indexOf = this.d1.size() - 1;
                        }
                    }
                    this.n1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.a1.isEmpty();
                    ArrayList arrayList2 = this.Z0;
                    if (isEmpty) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            if (((i0d) arrayList2.get(i3)).justUploaded || ((i0d) arrayList2.get(i3)).id > this.w1.f.get(this.f1)) {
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
            m88Var.invalidate();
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
                this.K1.setVisibility(((!this.j1 || e98Var.f) && !this.k1) ? 8 : 0);
            }
            t5b t5bVar = this.N1;
            if (t5bVar != null) {
                t5bVar.setVisibility(8);
            }
            if (i == -1) {
                Z0();
            }
            W0(false);
            d88 d88Var5 = this.F1;
            if (d88Var5 != null) {
                d88Var5.setVisibility((u0() || hif.C(this.f1)) ? 8 : 0);
                d88 d88Var6 = this.F1;
                boolean z6 = e98Var.f;
                p0(true);
                d88Var6.b2(z6);
                this.F1.i2(e98Var.f && !p0(true) && (this.Z1 || this.F1.a1), true);
                ou3 editField2 = this.F1.getEditField();
                long j4 = this.f1;
                i0d i0dVar2 = e98Var.a;
                v9bVar.getClass();
                editField2.setText(v9b.y(j4, i0dVar2));
                this.F1.T1(this.g2, this.f1);
                x8d c2 = rd7.w1(this.g2).c2(this.f1);
                if (c2 != null) {
                    this.F1.K2(null, c2);
                } else {
                    rd7.w1(this.g2).i3(rd7.w1(this.g2).b2(Long.valueOf(this.f1)), this.d2, false, null);
                }
            }
            this.e1 = getStoriesCount();
            j88 j88Var4 = this.A1;
            if (j88Var4 != null) {
                j88Var4.setVisibility(8);
            }
            m88Var.invalidate();
            invalidate();
        }
        b0(false);
    }

    public final void Y0() {
        boolean z = this.k1;
        TextView textView = this.L1;
        if (z) {
            if (textView != null) {
                textView.setText(md6.M0(2131748459, null));
            }
            TextView textView2 = this.M1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(md6.M0(this.i1 ? 2131744044 : 2131743854, null));
        }
        TextView textView3 = this.M1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.M1.setText(md6.M0(2131743853, null));
        }
    }

    public final void Z() {
        q88 q88Var = this.o0;
        if (q88Var.c0.w()) {
            q88Var.c0.e(false);
        }
    }

    public final void Z0() {
        nmc nmcVar;
        int i;
        ArrayList arrayList = this.d1;
        v9b v9bVar = this.n0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.a1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((n3b) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == v9bVar.S0) {
                        this.n1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.d1.indexOf(Integer.valueOf(v9bVar.S0));
            if (indexOf < 0 && !this.d1.isEmpty()) {
                if (v9bVar.S0 > ((Integer) this.d1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (v9bVar.S0 < ((Integer) b50.g(1, this.d1)).intValue()) {
                    indexOf = this.d1.size() - 1;
                }
            }
            this.n1 = i + indexOf;
        } else {
            int i3 = v9bVar.h1.get(this.f1, -1);
            this.n1 = i3;
            if (i3 == -1 && !v9bVar.Q0 && (nmcVar = this.Y0) != null && nmcVar.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.Z0;
                    if (i4 >= arrayList3.size()) {
                        break;
                    }
                    if (((i0d) arrayList3.get(i4)).id > this.Y0.max_read_id) {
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
            ((n9b) this.u1).d.U();
        }
    }

    public final void a1(boolean z) {
        c8 c8Var = this.h3;
        if (c8Var == null || this.g3 == null || c8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(v9b.E1 - 0.2f) < 0.05f) {
                this.h3.setSubtext(md6.M0(2131742921, null));
            } else if (Math.abs(v9b.E1 - 0.5f) < 0.05f) {
                this.h3.setSubtext(md6.M0(2131742923, null));
            } else if (Math.abs(v9b.E1 - 1.0f) < 0.05f) {
                this.h3.setSubtext(md6.M0(2131742924, null));
            } else if (Math.abs(v9b.E1 - 1.5f) < 0.05f) {
                this.h3.setSubtext(md6.M0(2131742925, null));
            } else {
                float abs = Math.abs(v9b.E1 - 2.0f);
                c8 c8Var2 = this.h3;
                if (abs < 0.05f) {
                    c8Var2.setSubtext(md6.M0(2131742922, null));
                } else {
                    c8Var2.setSubtext(md6.a0(null, null, 2131742926, hna.a(v9b.E1).concat("x")));
                }
            }
        }
        this.g3.O(z, v9b.E1);
    }

    public final void b0(boolean z) {
        if (this.F1 != null && this.J2 && this.E0) {
            r78 r78Var = this.s3;
            pm.r(r78Var);
            f0d f0dVar = this.w1.B;
            this.F1.Q(true);
            boolean z2 = this.j1;
            e98 e98Var = this.s1;
            if ((z2 && !e98Var.f) || this.k1) {
                this.O2 = false;
                this.F1.setEnabled(false);
                this.F1.d2(" ", z);
                return;
            }
            if (this.l1 > 0) {
                this.O2 = false;
                this.F1.setEnabled(true);
                this.F1.d2(oxa.c1(md6.a0(null, null, 2131743277, md6.E(this.l1, ','))), z);
                return;
            }
            if (!e98Var.f && f0dVar != null) {
                int currentTime = ConnectionsManager.getInstance(this.g2).getCurrentTime();
                int i = f0dVar.active_until_date;
                if (currentTime < i) {
                    this.O2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.g2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.F1.getEditField().getPaint().measureText(md6.a0(null, null, 2131744296, String.format(locale, "%02d:%02d", 99, 99)));
                    this.F1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.F1.getEditField().getMeasuredWidth();
                    d88 d88Var = this.F1;
                    if (f >= measuredWidth) {
                        String a0 = md6.a0(null, null, 2131744296, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        d88Var.e = a0;
                        d88Var.f = format;
                        d88Var.G2(z);
                    } else {
                        d88Var.d2(md6.a0(null, null, 2131744297, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    pm.i3(r78Var, 1000L);
                    return;
                }
            }
            this.O2 = false;
            this.F1.setEnabled(true);
            boolean z3 = e98Var.f;
            d88 d88Var2 = this.F1;
            if (!z3) {
                d88Var2.d2(md6.M0(this.i1 ? 2131745779 : 2131745784, null), z);
                return;
            }
            long starsPrice = d88Var2.getStarsPrice();
            d88 d88Var3 = this.F1;
            if (starsPrice <= 0) {
                d88Var3.d2(md6.M0(2131751928, null), z);
                return;
            }
            d88Var3.d2(oxa.h1(false, md6.a0(null, null, 2131751927, md6.E((int) starsPrice, ',')), this.F1.r7), z);
            jm2 jm2Var = this.F1.r7[0];
            if (jm2Var != null) {
                jm2Var.K = 0.9f;
            }
        }
    }

    public final void b1() {
        nmc x;
        g3b g3bVar;
        i0d i0dVar;
        ArrayList arrayList = this.Z0;
        arrayList.clear();
        v9b v9bVar = this.n0;
        if (!v9bVar.Q0) {
            ArrayList arrayList2 = this.d1;
            int i = 0;
            ArrayList arrayList3 = this.a1;
            if (arrayList2 != null && (g3bVar = v9bVar.R0) != null) {
                if (g3bVar instanceof a3b) {
                    arrayList3.clear();
                    ArrayList E = rd7.w1(this.g2).S1().E(this.f1);
                    String str = ((a3b) v9bVar.R0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            n3b n3bVar = (n3b) E.get(i2);
                            s5b s5bVar = n3bVar.c;
                            if (s5bVar != null && !s5bVar.g && TextUtils.equals(s5bVar.K0, str)) {
                                arrayList3.add(n3bVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.d1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    n57 f = v9bVar.R0.f(((Integer) obj).intValue());
                    if (f != null && (i0dVar = f.l) != null) {
                        arrayList.add(i0dVar);
                    }
                }
            } else if (v9bVar.R0 != null) {
                while (i < v9bVar.R0.i.size()) {
                    arrayList.add(((n57) v9bVar.R0.i.get(i)).l);
                    i++;
                }
            } else {
                nmc nmcVar = v9bVar.T0;
                if (nmcVar == null || pth.n(nmcVar.peer) != this.f1) {
                    x = this.w1.x(this.f1);
                    this.Y0 = x;
                    if (x == null) {
                        x = this.w1.y(this.f1);
                        this.Y0 = x;
                    }
                } else {
                    x = v9bVar.T0;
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
        } else if (!v9bVar.V0) {
            arrayList.add(v9bVar.W0);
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
            o59 o59Var = this.V2;
            if (i > 0) {
                pm.x1(o59Var.getReactionsWindow().c);
                return true;
            }
            o59Var.getReactionsWindow().d();
            return true;
        }
        l88 l88Var = this.N0;
        if (l88Var != null) {
            yh5 yh5Var = l88Var.c;
            if (yh5Var != null) {
                yh5Var.f(true);
                l88Var.c = null;
            }
            l88Var.b = null;
            l88Var.invalidate();
            l88Var.b(false);
        }
        q88 q88Var = this.o0;
        if (q88Var.c0.w()) {
            q88Var.c0.e(false);
            return true;
        }
        yh5 yh5Var2 = this.j0;
        if (yh5Var2 != null) {
            yh5Var2.f(true);
        }
        yh5 yh5Var3 = this.k0;
        if (yh5Var3 != null) {
            yh5Var3.f(true);
        }
        zh5 zh5Var = this.A2;
        if (zh5Var != null) {
            zh5Var.a();
        }
        a98 a98Var = this.X0;
        if (a98Var != null && a98Var.a) {
            a98Var.a();
            return true;
        }
        d88 d88Var = this.F1;
        if (d88Var != null && d88Var.c1()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
            boolean z = this.F1.g1;
            bf bfVar = alertDialog$Builder.a;
            if (z) {
                bfVar.V = md6.M0(2131751318, null);
                bfVar.X = md6.M0(2131751319, null);
            } else {
                bfVar.V = md6.M0(2131751315, null);
                bfVar.X = md6.M0(2131751316, null);
            }
            alertDialog$Builder.j(md6.M0(2131751317, null), new p78(this, b));
            alertDialog$Builder.g(md6.M0(2131751694, null), null);
            ((n9b) this.u1).h(bfVar);
            return true;
        }
        o59 o59Var2 = this.J1;
        if (o59Var2 != null && o59Var2.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
            this.J1.getReactionsWindow().d();
            return true;
        }
        d88 d88Var2 = this.F1;
        if (d88Var2 != null && d88Var2.a1()) {
            int i2 = this.c2;
            d88 d88Var3 = this.F1;
            if (i2 > 0) {
                pm.x1(d88Var3.getEmojiView());
                return true;
            }
            d88Var3.Q0();
            return true;
        }
        if (getKeyboardHeight() < pm.M(20.0f)) {
            if (q88Var.getVisibility() != 0 || q88Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            q88Var.D();
            this.K2 = false;
            this.G0.invalidate();
            return true;
        }
        d88 d88Var4 = this.F1;
        if (d88Var4 != null) {
            long j = this.f1;
            i0d i0dVar = this.s1.a;
            Editable editText = d88Var4.getEditText();
            this.n0.getClass();
            v9b.N(j, i0dVar, editText);
        }
        pm.x1(this.F1);
        return true;
    }

    public final void c1(boolean z) {
        int i;
        az1 az1Var;
        boolean z2;
        int i2;
        e98 e98Var = this.s1;
        i0d i0dVar = e98Var.a;
        if (i0dVar == null) {
            i0dVar = e98Var.c;
        }
        boolean z3 = this.h1;
        if (z3 || this.g1) {
            if (i0dVar == null) {
                this.e2.setText("");
                this.j2.setVisibility(8);
                this.f2.setVisibility(8);
                return;
            }
            c1d c1dVar = i0dVar.views;
            v9b v9bVar = this.n0;
            j88 j88Var = this.h0;
            if (!z3) {
                int i3 = 3;
                if (c1dVar == null || c1dVar.views_count <= 0) {
                    this.e2.setText(v9bVar.R0 == null ? md6.M0(2131747659, null) : md6.M0(2131747658, null));
                    this.e2.setTranslationX(pm.M(16.0f));
                    this.f2.setVisibility(8);
                    this.j2.setVisibility(8);
                } else {
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= i0dVar.views.recent_viewers.size()) {
                            i = i3;
                            break;
                        }
                        TLObject f2 = rd7.w1(this.g2).f2(i0dVar.views.recent_viewers.get(i4).longValue());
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
                        az1Var = this.f2;
                        if (i6 >= i) {
                            break;
                        }
                        az1Var.b(i6, this.g2, null);
                        i6++;
                    }
                    az1Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.H(',', "Views", i0dVar.views.views_count));
                    if (i0dVar.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        jm2 jm2Var = new jm2(R.drawable.mini_views_likes, 0);
                        jm2Var.y = -53704;
                        jm2Var.n = pm.M(0.2f);
                        spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(i0dVar.views.reactions_count));
                    }
                    if (i0dVar.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        jm2 jm2Var2 = new jm2(R.drawable.mini_repost_story, 0);
                        jm2Var2.y = -14161823;
                        jm2Var2.n = pm.M(0.2f);
                        spannableStringBuilder.setSpan(jm2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(i0dVar.views.forwards_count));
                    }
                    this.e2.setText(spannableStringBuilder);
                    az1 az1Var2 = this.f2;
                    if (i5 == 0) {
                        az1Var2.setVisibility(8);
                        this.e2.setTranslationX(pm.M(16.0f));
                    } else {
                        az1Var2.setVisibility(0);
                        this.e2.setTranslationX(pm.M(10.0f) + op1.i(i5, 1, pm.M(20.0f), pm.M(24.0f) + pm.M(13.0f)));
                    }
                    this.j2.setVisibility(0);
                }
                j88Var.getLayoutParams().width = pm.M(40.0f);
                this.s0.requestLayout();
                return;
            }
            if (c1dVar == null) {
                c1dVar = new d1d();
                i0dVar.views = c1dVar;
            }
            if (c1dVar.views_count <= 0) {
                c1dVar.views_count = 1;
            }
            wo woVar = this.v0;
            if (woVar == null || (i2 = c1dVar.forwards_count) <= 0) {
                this.z0 = false;
            } else {
                woVar.t(Integer.toString(i2), z && this.z0, true);
                this.z0 = true;
            }
            int i7 = i0dVar.views.reactions_count;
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
                un unVar = this.x0;
                if (unVar != null) {
                    unVar.f(true, this.z0 ? 1.0f : 0.0f);
                }
            }
            jlb O0 = rd7.w1(this.g2).O0(Long.valueOf(-this.f1));
            if (!(this.i1 && (lc2.q(O0) || lc2.s0(O0))) && i0dVar.views.views_count > 0) {
                this.e2.setText(v9bVar.R0 == null ? md6.M0(2131747659, null) : md6.M0(2131747658, null));
                this.e2.setTranslationX(pm.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new jm2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) pm.p0(i0dVar.views.views_count, 0));
                this.e2.setText(spannableStringBuilder2);
            } else {
                this.e2.setText("");
            }
            j88Var.getLayoutParams().width = (int) (pm.M(40.0f) + (this.y0 ? this.u0.d + pm.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin = pm.M(40.0f) + j88Var.getLayoutParams().width;
            j88 j88Var2 = this.t0;
            if (j88Var2 != null) {
                j88Var2.getLayoutParams().width = (int) (pm.M(40.0f) + (this.z0 ? this.v0.d + pm.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.A1.getLayoutParams()).rightMargin += j88Var2.getLayoutParams().width;
                j88Var2.requestLayout();
            }
            this.A1.requestLayout();
            j88Var.requestLayout();
            this.f2.setVisibility(8);
            this.j2.setVisibility(8);
            i0d i0dVar2 = e98Var.a;
            l88 l88Var = this.N0;
            if (i0dVar2 == null) {
                l88Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < l88Var.getChildCount(); i8++) {
                if (l88Var.getChildAt(i8) instanceof m7b) {
                    ((m7b) l88Var.getChildAt(i8)).c(i0dVar2.views, z);
                }
            }
        }
    }

    public final void d0() {
        if (this.m2 == null) {
            f51 f51Var = new f51(this, getContext(), this.f0);
            this.m2 = f51Var;
            f51Var.g3 = new i88(this, (byte) 0);
            f51Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            f51 f51Var2 = this.m2;
            f51Var2.a1 = true;
            f51Var2.v0();
            f51 f51Var3 = this.m2;
            f51Var3.b1 = new o02(this, (byte) 1);
            f51Var3.j0().setText(this.F1.getFieldText());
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
        throw new UnsupportedOperationException("Method not decompiled: f98.d1():void");
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gb6 gb6Var;
        int i3 = jq7.E5;
        v9b v9bVar = this.n0;
        boolean z = false;
        if (i == i3 || (i == jq7.G5 && v9bVar.R0 == objArr[0])) {
            b98 b98Var = this.u1;
            if (b98Var == null || !((n9b) b98Var).d.K0) {
                if (this.o1) {
                    b1();
                    if (this.e1 == 0) {
                        if (this.i2) {
                            return;
                        }
                        this.i2 = true;
                        ((n9b) this.u1).j();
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
                nmc nmcVar = v9bVar.T0;
                if (nmcVar != null) {
                    this.w1.U(nmcVar, true);
                } else {
                    long j = this.f1;
                    if (j != 0) {
                        o3b o3bVar = this.w1;
                        nmc x = o3bVar.x(j);
                        if (x == null) {
                            x = o3bVar.y(j);
                            z = true;
                        }
                        o3bVar.U(x, z);
                    }
                }
                c8 c8Var = this.W0;
                if (c8Var != null) {
                    c8Var.animate().alpha((this.w1.L(this.f1) && this.s1.e && !yda.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.s3) {
            W0(false);
            return;
        }
        if (i == jq7.r4) {
            this.o0.e0.invalidate();
            return;
        }
        if (i == jq7.M5) {
            b0(true);
            return;
        }
        if (i == jq7.e3) {
            dz n = rd7.w1(this.g2).S1().n();
            if (n == null || !n.a(this.g2, 1) || this.u1 == null) {
                return;
            }
            sv0 sv0Var = new sv0(this, (byte) 9);
            Context X = pm.X(getContext());
            if (X == null) {
                X = LaunchActivity.N1;
            }
            ((n9b) this.u1).h(new u56(n.b(), this.g2, null, X, sv0Var));
            return;
        }
        if (i == jq7.o3) {
            jrc R2 = rd7.w1(this.g2).R2(this.f1);
            boolean z2 = this.f1 >= 0 && !yhf.h(this.g2).p() && (R2 instanceof mrc);
            if (this.j1 == z2 && this.l1 == pth.j(R2)) {
                return;
            }
            this.j1 = z2;
            this.l1 = pth.j(R2);
            W0(false);
            b0(true);
            return;
        }
        if (i == jq7.V) {
            Object obj = objArr[0];
            if ((obj instanceof nlb) && this.f1 == (-((nlb) obj).id)) {
                W0(false);
                return;
            }
            return;
        }
        if (i != jq7.H2) {
            if (i == jq7.E && ((Boolean) objArr[2]).booleanValue()) {
                z0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (v9bVar == null || (gb6Var = v9bVar.E0) == null || gb6Var.j() != longValue) {
            return;
        }
        W0(false);
        d88 d88Var = this.F1;
        if (d88Var != null) {
            d88Var.Q(true);
            this.F1.Q2(true);
            b0(true);
        }
        y78 y78Var = this.p0;
        if (y78Var != null) {
            gb6 gb6Var2 = y78Var.T;
            if (y78Var.L != (gb6Var2 != null ? gb6Var2.m() : 0L)) {
                y78Var.e.O(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fw1 fw1Var;
        Canvas canvas2;
        wo woVar;
        wo woVar2;
        d1();
        if (this.h1 && (woVar2 = this.u0) != null) {
            woVar2.setBounds(0, 0, getMeasuredWidth(), pm.M(40.0f));
        }
        if (this.h1 && (woVar = this.v0) != null) {
            woVar.setBounds(0, 0, getMeasuredWidth(), pm.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.Y2;
        LinearLayout linearLayout = this.s0;
        j88 j88Var = this.h0;
        if (z) {
            float measuredWidth = (j88Var.getMeasuredWidth() / 2.0f) + j88Var.getX() + linearLayout.getX();
            float measuredHeight = (j88Var.getMeasuredHeight() / 2.0f) + j88Var.getY() + linearLayout.getY();
            int M = pm.M(24.0f);
            float f = M / 2.0f;
            float V1 = pm.V1(this.a3, measuredWidth - f, q33.g.getInterpolation(this.Z2));
            float V12 = pm.V1(this.b3, measuredHeight - f, this.Z2);
            int Y1 = pm.Y1(this.Z2, this.c3, M);
            if (this.T2) {
                en enVar = this.S2;
                if (enVar != null) {
                    float f2 = Y1;
                    enVar.setBounds((int) V1, (int) V12, (int) (V1 + f2), (int) (V12 + f2));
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
            float measuredWidth2 = (j88Var.getMeasuredWidth() / 2.0f) + j88Var.getX() + linearLayout.getX();
            float measuredHeight2 = (j88Var.getMeasuredHeight() / 2.0f) + j88Var.getY() + linearLayout.getY();
            int M2 = pm.M(120.0f);
            if (this.T2) {
                gn gnVar = this.Q2;
                if (gnVar != null) {
                    float f4 = M2 / 2.0f;
                    gnVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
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
        d88 d88Var = this.F1;
        if (d88Var != null) {
            fw1 fw1Var2 = d88Var.q2;
            fw1 fw1Var3 = d88Var.r2;
            if (d88Var.getAlpha() == 0.0f || (fw1Var = d88Var.i1) == null || fw1Var.getParent() == null || d88Var.i1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(d88Var.i1.getX() + fw1Var2.getX() + fw1Var3.getX() + d88Var.getX(), d88Var.i1.getY() + fw1Var2.getY() + fw1Var3.getY() + d88Var.getY());
            if (d88Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, d88Var.getMeasuredWidth(), d88Var.getMeasuredHeight(), (int) (d88Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            d88Var.i1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        o25 o25Var;
        float M;
        if (view == this.H2) {
            canvas.save();
            canvas.clipRect(0.0f, this.H2.getY(), getMeasuredWidth(), this.H2.getY() + this.H2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        d88 d88Var = this.F1;
        Paint paint = this.R1;
        j88 j88Var = this.h0;
        d98 d98Var = this.b1;
        if (view == d88Var) {
            float f = this.U1;
            e98 e98Var = this.s1;
            if (f > 0.0f && !e98Var.f) {
                d98Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), d98Var.l);
            }
            RectF rectF = d98Var.h;
            RectF rectF2 = d98Var.i;
            RectF rectF3 = d98Var.j;
            rectF.set(this.F1.getX(), this.F1.getY() + this.F1.getAnimatedTop() + pm.M(1.33f), this.F1.getX() + this.F1.getMeasuredWidth(), this.F1.getY() + this.F1.getMeasuredHeight());
            float M2 = pm.M(40.0f);
            if (e98Var.f) {
                M = pm.M(46.0f);
                M2 = pm.M(46.0f);
                vk7 vk7Var = this.E1;
                if (vk7Var != null && vk7Var.getVisibility() == 0) {
                    M2 += pm.M(46.0f);
                }
            } else {
                if (this.w2) {
                    M2 += pm.M(46.0f);
                }
                if (this.x2 && this.h1) {
                    M2 += pm.M(46.0f);
                }
                if (j88Var != null && j88Var.getVisibility() == 0) {
                    M2 = (M2 - pm.M(40.0f)) + j88Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(pm.M(10.0f) + M, ((this.F1.getY() + this.F1.getMeasuredHeight()) - pm.M(5.0f)) - pm.M(38.0f), (getMeasuredWidth() - pm.M(10.0f)) - M2, (this.F1.getY() + this.F1.getMeasuredHeight()) - pm.M(5.0f));
            this.F1.setTranslationX((1.0f - this.U1) * M);
            this.F1.getEditField().setTranslationY(vd4.A(1.0f, this.U1, -pm.M(2.0f), this.F1.getMeasuredHeight() > pm.M(50.0f) ? ((1.0f - this.U1) * (this.F1.getMeasuredHeight() - pm.M(50.0f))) + 0.0f : 0.0f));
            float M3 = pm.M(50.0f) / 2.0f;
            pm.Z1(this.U1, rectF2, d98Var.h, rectF3);
            zm0 zm0Var = this.P1;
            if (zm0Var != null) {
                zm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                zm0Var.s(M3);
                zm0Var.setAlpha((int) ((1.0f - this.H3) * (1.0f - this.V1) * 255.0f * getHideInterfaceAlpha()));
                zm0Var.draw(canvas);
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
            if (d88Var != null && d88Var.b1(view)) {
                float M4 = pm.M(30.0f);
                RectF rectF4 = d98Var.k;
                RectF rectF5 = d98Var.k;
                rectF4.set(0.0f, view.getY() + pm.M(1.0f), getWidth(), pm.M(20.0f) + getHeight());
                this.E3.rewind();
                this.E3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.E3);
                zm0 zm0Var2 = this.Q1;
                if (zm0Var2 != null) {
                    zm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    zm0Var2.t(M4, M4, M4, M4);
                    zm0Var2.setAlpha(jq7.d4);
                    zm0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.J1 || this.F1 == null) {
                if (view == this.V2) {
                    view.setTranslationY((this.s0.getY() + (j88Var.getY() + (-(r2.getMeasuredHeight() - this.V2.getPaddingBottom())))) - pm.M(18.0f));
                } else {
                    m88 m88Var = this.G0;
                    if (view == m88Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (o25Var = this.k3) != null && !o25Var.r) {
                        RecordingCanvas j2 = o25Var.j(getMeasuredWidth(), getMeasuredHeight());
                        j2.drawColor(im2.f(0.2f, -16777216, -1));
                        j2.translate(m88Var.getX(), m88Var.getY());
                        view.draw(j2);
                        o25Var.k();
                    }
                }
            } else {
                view.setTranslationY(((this.F1.getY() + this.F1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - pm.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0() {
        if (this.B1 != null || getContext() == null) {
            return;
        }
        pm2 pm2Var = new pm2(getContext(), this.l3);
        this.B1 = pm2Var;
        pm2Var.setOnClickListener(new s78(this, (byte) 5));
        addView(this.B1, f2i.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void f0() {
        e53 e53Var = this.f0;
        d88 d88Var = new d88(this, pm.X(getContext()), this, new rv0(e53Var, (byte) 4));
        this.F1 = d88Var;
        ou3 editField = d88Var.getEditField();
        editField.getClass();
        fu3 fu3Var = new fu3(editField, (byte) 0);
        editField.x0 = fu3Var;
        fu3Var.q(true);
        editField.x0.u(editField.B0);
        editField.x0.w(editField.getPaint().getTextSize());
        fu3 fu3Var2 = new fu3(editField, (byte) 1);
        editField.y0 = fu3Var2;
        fu3Var2.b = 5;
        fu3Var2.u(editField.B0);
        editField.y0.w(editField.getPaint().getTextSize());
        this.F1.getEditField().setScaleX(0.0f);
        this.F1.setOverrideKeyboardAnimation(true);
        this.F1.setClipChildren(false);
        this.F1.setDelegate(new f88(this));
        setDelegate(this.F1);
        d88 d88Var2 = this.F1;
        d88Var2.l6 = false;
        d88Var2.m6 = true;
        if (this.s1.f) {
            d88Var2.N1(false, false, false);
        } else {
            d88Var2.N1(true, true, false);
        }
        this.F1.updateColors();
        d88 d88Var3 = this.F1;
        d88Var3.n6 = true;
        addView(d88Var3, f2i.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.r3 != null) {
            this.F1.Q2(false);
        }
        this.F1.y3 = this.d2;
        x40 x40Var = this.q2;
        ((ArrayList) x40Var.g).add(this.G0);
        ((ArrayList) x40Var.g).add(this);
        if (this.E0) {
            this.F1.q1();
        }
        b0(false);
        if (u0()) {
            this.F1.setVisibility(8);
        }
        jz1 jz1Var = new jz1(getContext(), e53Var, this.l3, this.j3);
        this.G1 = jz1Var;
        jz1Var.setOnClickListener(new p78(this, (byte) 2));
        addView(this.G1, f2i.e(57, jq7.W4, 85));
        this.G1.setVisibility(8);
        this.F1.setSideButtonsForAttach(this.G1);
        this.m0 = getChildCount();
    }

    public final void g0() {
        if (this.N1 != null) {
            return;
        }
        t5b t5bVar = new t5b(getContext(), this.f0);
        this.N1 = t5bVar;
        t5bVar.setOnClickListener(new s78(this, (byte) 7));
        this.N1.setAlpha(0.0f);
        this.N1.setVisibility(8);
        addView(this.N1, f2i.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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
        m88 m88Var = this.G0;
        Bitmap createBitmap = Bitmap.createBitmap(m88Var.getWidth(), m88Var.getHeight(), Bitmap.Config.ARGB_8888);
        q0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.n1;
    }

    public o3b getStoriesController() {
        return rd7.w1(this.g2).S1();
    }

    public int getStoriesCount() {
        return Math.max(this.h2, this.Z0.size()) + this.a1.size();
    }

    public ArrayList<i0d> getStoryItems() {
        return this.Z0;
    }

    public final void h0() {
        if (this.E1 != null || getContext() == null) {
            return;
        }
        vk7 vk7Var = new vk7(getContext(), this.l3);
        this.E1 = vk7Var;
        vk7Var.setOnClickListener(new s78(this, (byte) 9));
        vk7 vk7Var2 = this.E1;
        gb6 gb6Var = gb6.Q;
        boolean z = true;
        vk7Var2.b(gb6Var != null && gb6Var.r(), false);
        vk7 vk7Var3 = this.E1;
        gb6 gb6Var2 = gb6.Q;
        if (gb6Var2 != null && !gb6Var2.J) {
            z = false;
        }
        vk7Var3.a(z, false);
        addView(this.E1, f2i.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void i0() {
        if (this.D1 != null || getContext() == null) {
            return;
        }
        this.C1 = new oy7(getContext(), this.g2);
        py7 py7Var = new py7(getContext(), this.C1, this.l3);
        this.D1 = py7Var;
        py7Var.setOnClickListener(new s78(this, (byte) 10));
        this.D1.setOnLongClickListener(new u78(this, (byte) 1));
        addView(this.D1, f2i.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.C1, f2i.d(jq7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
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
        this.L1.setText(md6.M0(this.i1 ? 2131744044 : 2131743854, null));
        TextView textView2 = new TextView(getContext());
        this.M1 = textView2;
        textView2.setTextColor(-1);
        this.M1.setTextSize(1, 12.0f);
        TextView textView3 = this.M1;
        int M = pm.M(40.0f);
        textView3.setBackground(eve.h0(M, M, M, M, 452984831, 855638015, 855638015));
        this.M1.setGravity(17);
        bai.a(this.M1);
        this.M1.setText(md6.M0(2131743853, null));
        this.M1.setPadding(pm.M(7.0f), 0, pm.M(7.0f), 0);
        this.K1.addView(imageView, f2i.t(22, 22, 16, 12, 1, 4, 0));
        this.K1.addView(this.L1, f2i.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.K1.addView(this.M1, f2i.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.F1.addView(this.K1, f2i.d(-1, -1.0f, jq7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void k0() {
        if (this.F2 != null) {
            return;
        }
        k27 k27Var = new k27(getContext(), (byte) 3);
        this.F2 = k27Var;
        k27Var.setTextSize(1, 14.0f);
        this.F2.setTextColor(im2.f(0.5f, -16777216, -1));
        this.F2.setGravity(19);
        this.F2.setText(md6.M0(2131743852, null));
        addView(this.F2, f2i.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        if (this.A1 != null) {
            return;
        }
        j88 j88Var = new j88(this, getContext(), (byte) 0);
        this.A1 = j88Var;
        j88Var.setClickable(true);
        addView(this.A1, f2i.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        c91 c91Var = new c91(this, getContext());
        this.j2 = c91Var;
        c91Var.setOnClickListener(new s78(this, (byte) 8));
        this.A1.addView(this.j2, f2i.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        az1 az1Var = new az1((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.f2 = az1Var;
        az1Var.setAvatarsTextSize(pm.M(18.0f));
        this.A1.addView(this.f2, f2i.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.e2 = textView;
        textView.setTextSize(1, 14.0f);
        this.e2.setTextColor(-1);
        this.A1.addView(this.e2, f2i.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.b1.s);
        c91 c91Var2 = this.j2;
        int M = pm.M(15.0f);
        int p = im2.p(-1, jq7.E1);
        c91Var2.setBackground(eve.h0(M, M, M, M, 0, p, p));
        imageView.setBackground(eve.L(im2.p(-1, jq7.E1), -pm.M(2.0f), -pm.M(2.0f)));
    }

    public final void m0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (u0() || this.s1.f) {
            return;
        }
        boolean p = yhf.h(this.g2).p();
        e53 e53Var = this.f0;
        if (p) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, md6.M0(2131744292, null), false, e53Var).setOnClickListener(new s78(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(im2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        z78 z78Var = new z78(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, md6.M0(2131744292, null), false, e53Var);
        c.setOnClickListener(new s78(this, (byte) 13));
        c.setIcon(z78Var);
    }

    public final void n0() {
        if (this.E2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(md6.M0(2131743805, null));
        int i = eve.A6;
        e53 e53Var = this.f0;
        fwe.X(textView, i, e53Var);
        TextView textView2 = new TextView(getContext());
        bai.a(textView2);
        textView2.setText(md6.M0(2131754183, null));
        int i2 = eve.Bi;
        fwe.X(textView2, i2, e53Var);
        textView2.setPadding(pm.M(16.0f), pm.M(12.0f), pm.M(16.0f), pm.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(pm.o());
        textView2.setTextSize(1, 15.0f);
        int M = pm.M(8.0f);
        int i3 = eve.xi;
        int u0 = eve.u0(i3, e53Var);
        int p = im2.p(eve.u0(i2, e53Var), 30);
        km9 h0 = eve.h0(M, M, M, M, u0, p, p);
        bwe M2 = fwe.M(i3);
        bwe g = fwe.g(i2, 30);
        textView2.setBackground(h0);
        fwe.j(textView2, h0, M2, g, e53Var);
        textView2.setOnClickListener(new s78(this, (byte) 6));
        linearLayout.addView(textView, f2i.o(-1, -2));
        linearLayout.addView(textView2, f2i.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, f2i.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.G0.addView(frameLayout);
        this.E2 = frameLayout;
    }

    public final void o0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.f0, getContext());
        String M0 = md6.M0(u0() ? 2131751487 : 2131751410, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(u0() ? 2131751488 : 2131751411, null);
        alertDialog$Builder.j(md6.M0(2131751521, null), new p78(this, b));
        alertDialog$Builder.g(md6.M0(2131752532, null), new r28((byte) 6));
        ((n9b) this.u1).h(bfVar);
        bfVar.i();
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0 = true;
        this.I0.H();
        this.K0.H();
        this.J0.H();
        this.P2.H();
        this.R2.H();
        d88 d88Var = this.F1;
        if (d88Var != null) {
            d88Var.q1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i >= arrayList.size()) {
                jq7.f(this.g2).b(this, jq7.V);
                jq7.f(this.g2).b(this, jq7.H2);
                jq7.f(this.g2).b(this, jq7.E5);
                jq7.f(this.g2).b(this, jq7.s3);
                jq7.f(this.g2).b(this, jq7.G5);
                jq7.f(this.g2).b(this, jq7.M5);
                jq7.f(this.g2).b(this, jq7.e3);
                jq7.f(this.g2).b(this, jq7.o3);
                jq7.f(this.g2).b(this, jq7.E);
                jq7.e().b(this, jq7.r4);
                return;
            }
            ((x49) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0 = false;
        this.I0.J();
        this.K0.J();
        this.J0.J();
        this.P2.J();
        this.R2.J();
        d88 d88Var = this.F1;
        if (d88Var != null) {
            d88Var.p1();
        }
        en enVar = this.S2;
        if (enVar != null) {
            enVar.o(this);
            this.S2 = null;
        }
        gn gnVar = this.Q2;
        if (gnVar != null) {
            gnVar.d(this);
            this.Q2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L0;
            if (i >= arrayList.size()) {
                jq7.f(this.g2).n(this, jq7.V);
                jq7.f(this.g2).n(this, jq7.H2);
                jq7.f(this.g2).n(this, jq7.E5);
                jq7.f(this.g2).n(this, jq7.s3);
                jq7.f(this.g2).n(this, jq7.G5);
                jq7.f(this.g2).n(this, jq7.M5);
                jq7.f(this.g2).n(this, jq7.e3);
                jq7.f(this.g2).n(this, jq7.o3);
                jq7.f(this.g2).n(this, jq7.E);
                jq7.e().n(this, jq7.r4);
                return;
            }
            ((x49) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b1.d.setBounds(0, 0, getMeasuredWidth(), pm.M(72.0f));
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
        o59 o59Var;
        g88 g88Var;
        v9b v9bVar = this.n0;
        if (v9bVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = pm.m;
        }
        byte b = 0;
        if (this.o1 && this.D2 == null) {
            this.c2 = ((n9b) this.u1).d.t0;
        } else {
            this.c2 = 0;
        }
        int size = v9bVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.c2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.c2 < pm.M(20.0f)) {
            this.c2 = 0;
        }
        int i3 = this.c2;
        o59 o59Var2 = this.V2;
        if (o59Var2 == null || o59Var2.getReactionsWindow() == null || this.V2.getReactionsWindow().r) {
            d88 d88Var = this.F1;
            if (d88Var != null && (d88Var.a1() || this.F1.c4)) {
                int measuredHeight = this.F1.getEmojiView().getMeasuredHeight();
                d88 d88Var2 = this.F1;
                if (measuredHeight == 0) {
                    i3 = d88Var2.getEmojiPadding();
                } else if (d88Var2.r4) {
                    d88Var2.S();
                    i3 = this.F1.getStickersExpandedHeight();
                } else {
                    i3 = d88Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.V2.getReactionsWindow().c.animate().translationY(-this.c2).setDuration(250L).setInterpolator(kb.w).start();
            i3 = 0;
        }
        boolean z2 = this.Z1;
        int i4 = this.S1;
        c98 c98Var = this.S0;
        byte b2 = 1;
        if (i4 != i3) {
            this.Z1 = false;
            e98 e98Var = this.s1;
            if (i3 <= 0 || !this.o1) {
                f = 8.0f;
                d88 d88Var3 = this.F1;
                if (d88Var3 != null) {
                    v9b.N(this.f1, e98Var.a, d88Var3.getEditText());
                }
            } else {
                this.Z1 = true;
                this.M2 = false;
                this.X1 = i3;
                if (this.J1 == null) {
                    f = 8.0f;
                    o59 o59Var3 = new o59(1, this.g2, new rv0(this.f0, (byte) 6), getContext(), LaunchActivity.R());
                    this.J1 = o59Var3;
                    o59Var3.setHint(md6.M0(this.i1 ? 2131744045 : 2131743864, null));
                    o59 o59Var4 = this.J1;
                    o59Var4.R0 = true;
                    addView(o59Var4, this.m0, f2i.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.J1.setDelegate(new f88(this));
                    this.J1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.J1.setFragment(LaunchActivity.R());
                this.J1.setHint(md6.M0(this.i1 ? 2131744045 : 2131743864, null));
                w59 w59Var = w59.B;
                if (w59Var != null) {
                    w59Var.l = true;
                }
                w59 w59Var2 = w59.C;
                if (w59Var2 != null) {
                    w59Var2.l = true;
                }
            }
            d88 d88Var4 = this.F1;
            if (d88Var4 != null) {
                d88Var4.i2(e98Var.f && !p0(true) && this.Z1, true);
            }
            if (this.Z1 && (g88Var = this.H2) != null) {
                g88Var.setVisibility(0);
            }
            if (!this.Z1 && (o59Var = this.J1) != null) {
                o59Var.k();
            }
            c98Var.setEnabled(!this.Z1);
            if (this.F1 != null) {
                pm.Y3(null, !this.Z1, 0.1f, true, true);
            }
            if (this.o1 && this.Z1) {
                v9b v9bVar2 = ((n9b) this.u1).d;
                if (!v9bVar2.y) {
                    v9bVar2.y = true;
                    v9bVar2.U();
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
            ofFloat.addUpdateListener(new v78(this, b));
            this.T1.addListener(new b88(this, b2));
            boolean z3 = this.Z1;
            ValueAnimator valueAnimator2 = this.T1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.T1.setInterpolator(kb.w);
                v9bVar.f();
            } else {
                valueAnimator2.setDuration(500L);
                this.T1.setInterpolator(q33.h);
            }
            this.T1.start();
            boolean z4 = this.Z1;
            if (z4 != z2) {
                if (z4) {
                    sq sqVar = this.t1;
                    Canvas canvas = (Canvas) sqVar.b;
                    Bitmap bitmap = (Bitmap) sqVar.c;
                    q0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (pm.B(pm.K0(bitmap)) < 0.15f) {
                        canvas.drawColor(im2.p(-1, jq7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (e98Var.f) {
                        yh5 yh5Var = this.H1;
                        if (yh5Var != null) {
                            if (!yh5Var.c0) {
                                removeView(yh5Var);
                            }
                        }
                        if (!p0(true) && rd7.g1().getInt("taptostoryhighlighthint", 0) < 3) {
                            rd7.g1().edit().putInt("taptostoryhighlighthint", rd7.g1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            yh5 yh5Var2 = new yh5(getContext(), 3);
                            this.H1 = yh5Var2;
                            yh5Var2.v(md6.M0(2131748449, null));
                            this.H1.setPadding(pm.M(f), 0, pm.M(f), 0);
                            yh5 yh5Var3 = this.H1;
                            yh5Var3.O = Layout.Alignment.ALIGN_OPPOSITE;
                            yh5Var3.u0 = new j58(this, yh5Var2, (byte) 5);
                            addView(yh5Var3, f2i.e(-1, 100, 87));
                            this.H1.y();
                            d1();
                        }
                    }
                } else {
                    d88 d88Var5 = this.F1;
                    if (d88Var5 != null) {
                        d88Var5.getEditField().clearFocus();
                    }
                    yh5 yh5Var4 = this.H1;
                    if (yh5Var4 != null) {
                        yh5Var4.f(true);
                    }
                }
                this.Y1 = true;
            } else {
                this.Y1 = false;
            }
        } else {
            f = 8.0f;
        }
        d88 d88Var6 = this.F1;
        if (d88Var6 != null && d88Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.F1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        m88 m88Var = this.G0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) m88Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > pm.M(64.0f);
        this.b2 = z5;
        int M2 = (size - ((z5 ? pm.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.b2) {
            this.o2 = (((-M2) + size) - size2) - pm.M(64.0f);
        } else {
            this.o2 = ((-M2) + size) - size2;
        }
        if (this.b2 != this.a2) {
            m88Var.setLayoutParams(layoutParams2);
        }
        j88 j88Var = this.A1;
        if (j88Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) j88Var.getLayoutParams();
            if (this.b2) {
                layoutParams3.topMargin = pm.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - pm.M(48.0f);
            }
        }
        k27 k27Var = this.F2;
        if (k27Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) k27Var.getLayoutParams();
            boolean z6 = this.b2;
            k27 k27Var2 = this.F2;
            if (z6) {
                c = 0;
                k27Var2.setTextColor(im2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = pm.M(12.0f) + M2 + size2;
                sVar = this.n2;
                if (sVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) sVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = s98.e(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = pm.M(64.0f) + i3;
                    }
                }
                z = this.b2;
                q88 q88Var = this.o0;
                LinearLayout linearLayout = this.s0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - pm.M(12.0f)) - pm.M(40.0f);
                    int M3 = this.g1 ? pm.M(40.0f) : pm.M(56.0f);
                    ((FrameLayout.LayoutParams) q88Var.getLayoutParams()).bottomMargin = M3;
                    if (this.a2 != this.b2) {
                        q88Var.setLayoutParams((FrameLayout.LayoutParams) q88Var.getLayoutParams());
                    }
                    q88Var.x0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = pm.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) q88Var.getLayoutParams()).bottomMargin = pm.M(f);
                    if (this.a2 != this.b2) {
                        q88Var.setLayoutParams((FrameLayout.LayoutParams) q88Var.getLayoutParams());
                    }
                    q88Var.x0 = pm.M(f);
                }
                this.z2 = true;
                M = pm.M(48.0f);
                if (this.g0.getVisibility() == 0) {
                    M += pm.M(60.0f);
                }
                if (this.c0.getVisibility() == 0) {
                    M += pm.M(40.0f);
                }
                xg0 xg0Var = c98Var.b;
                TextView[] textViewArr = c98Var.c;
                layoutParams = (FrameLayout.LayoutParams) xg0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    c98Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.a2 = this.b2;
            }
            k27Var2.setTextColor(im2.p(-1, jq7.U2));
            layoutParams4.topMargin = ((M2 + size2) - pm.M(12.0f)) - pm.M(40.0f);
        }
        c = 0;
        sVar = this.n2;
        if (sVar != null) {
        }
        z = this.b2;
        q88 q88Var2 = this.o0;
        LinearLayout linearLayout2 = this.s0;
        if (z) {
        }
        this.z2 = true;
        M = pm.M(48.0f);
        if (this.g0.getVisibility() == 0) {
        }
        if (this.c0.getVisibility() == 0) {
        }
        xg0 xg0Var2 = c98Var.b;
        TextView[] textViewArr2 = c98Var.c;
        layoutParams = (FrameLayout.LayoutParams) xg0Var2.getLayoutParams();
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
        gb6 gb6Var;
        ylc l;
        long e = yhf.h(this.g2).e();
        long j = this.f1;
        v9b v9bVar = this.n0;
        if (j >= 0) {
            if (v9bVar == null || (gb6Var = v9bVar.E0) == null || !gb6Var.o()) {
                return false;
            }
            return !z || (l = v9bVar.E0.l()) == null || this.f1 == pth.n(l) || pth.n(l) == e || this.f1 == e;
        }
        gb6 gb6Var2 = v9bVar.E0;
        if (gb6Var2 == null || !z) {
            return false;
        }
        ylc l2 = gb6Var2.l();
        jlb O0 = rd7.w1(this.g2).O0(Long.valueOf(-this.f1));
        if (v9bVar.E0.o() || lc2.w(14, O0)) {
            return l2 == null || this.f1 == pth.n(l2) || pth.n(l2) == yhf.h(this.g2).e();
        }
        return false;
    }

    public final void q0(Canvas canvas, int i, int i2) {
        x40 x40Var = this.q2;
        if (((my) x40Var.e) != null) {
            if (((SurfaceView) x40Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    pm.A0((SurfaceView) x40Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) x40Var.f;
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
        m88 m88Var = this.G0;
        canvas.scale(i / m88Var.getMeasuredWidth(), i2 / m88Var.getMeasuredHeight());
        this.I0.g(canvas);
        canvas.restore();
    }

    public final void r0(h7b h7bVar, i0d i0dVar) {
        b98 b98Var = this.u1;
        j7b j7bVar = new j7b(getContext(), i0dVar.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : i0dVar.expire_date - i0dVar.date, this.f0);
        j7bVar.N0(h7bVar);
        lr1 lr1Var = j7bVar.k1;
        if (lr1Var != null) {
            for (View view : lr1Var.getViewPages()) {
                if (view instanceof e7b) {
                    ((e7b) view).f(false);
                }
            }
        }
        j7bVar.H0(true);
        j7bVar.M1 = new n78((Object) this, (Object) i0dVar, (byte) 2);
        ((n9b) b98Var).h(j7bVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.J1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s0(ViewGroup viewGroup, float f, float f2, boolean z) {
        yh5 yh5Var;
        x40 x40Var;
        my myVar;
        if (viewGroup != null) {
            yh5 yh5Var2 = this.j0;
            if ((yh5Var2 == null || !yh5Var2.c0) && ((yh5Var = this.k0) == null || !yh5Var.c0)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        q88 q88Var = this.o0;
                        if (childAt == q88Var) {
                            Rect rect = pm.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                o4b o4bVar = q88Var.e0;
                                if (o4bVar.x == 1.0f && !q88Var.v0) {
                                    if (top > o4bVar.getTranslationY() + (q88Var.u0.getTop() - q88Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = pm.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.G0 || (x40Var = this.q2) == null || (myVar = (my) x40Var.e) == null || !s0(myVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            l88 l88Var = this.N0;
                            if (childAt == l88Var && l88Var.b == null && (f < pm.M(60.0f) || f > viewGroup.getMeasuredWidth() - pm.M(60.0f))) {
                                Matrix matrix = l88Var.e;
                                float[] fArr = l88Var.f;
                                for (int i2 = 0; i2 < l88Var.getChildCount(); i2++) {
                                    View childAt2 = l88Var.getChildAt(i2);
                                    if (childAt2 != l88Var.d && (childAt2 instanceof m7b)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                y78 y78Var = this.p0;
                                if (childAt == y78Var) {
                                    tve tveVar = y78Var.f;
                                    pv pvVar = y78Var.c;
                                    tve tveVar2 = y78Var.f;
                                    tveVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - y78Var.getX()) - tveVar2.getX()), (int) ((f2 - y78Var.getY()) - tveVar2.getY()))) {
                                        if (y78Var.j0) {
                                            continue;
                                        } else if (!this.Z1) {
                                            if (f2 <= y78Var.r() + y78Var.getY() && pvVar.H(f, (f2 - y78Var.getY()) - pvVar.getY()) == null) {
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
                                            d88 d88Var = this.F1;
                                            if (d88Var != null && childAt == d88Var.getRecordCircle()) {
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
        this.w1 = rd7.w1(i).j0;
        this.O0.b = i;
        o59 o59Var = this.J1;
        if (o59Var != null) {
            o59Var.setCurrentAccount(i);
            this.J1.m(null, null, true);
        }
        o59 o59Var2 = this.V2;
        if (o59Var2 != null) {
            o59Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        I0(0L, z);
    }

    public void setDelegate(b98 b98Var) {
        this.u1 = b98Var;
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
                ci6 ci6Var = this.z3;
                if (z) {
                    pm.r(ci6Var);
                    pm.i3(ci6Var, 250L);
                } else {
                    pm.r(ci6Var);
                    v9b v9bVar = ((n9b) this.u1).d;
                    v9bVar.o1 = true;
                    v9bVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.v1 != z) {
            this.v1 = z;
            vm vmVar = this.I0;
            if (z) {
                vmVar.v0();
                vmVar.x0 = false;
            } else {
                vmVar.u0(false);
                vmVar.x0 = true;
            }
            this.B0 = 0L;
            this.G0.invalidate();
        }
    }

    public final boolean t0(View view, MotionEvent motionEvent) {
        float x = getX();
        m88 m88Var = this.G0;
        float x2 = view.getX() + m88Var.getX() + x;
        float y = view.getY() + m88Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean u0() {
        g3b g3bVar;
        v9b v9bVar = this.n0;
        return (v9bVar == null || (g3bVar = v9bVar.R0) == null || g3bVar.e != 4) ? false : true;
    }

    public final boolean v0() {
        w8d b2;
        return u0() && (b2 = rd7.w1(this.g2).b2(Long.valueOf(this.n0.R0.d))) != null && b2.bot && b2.bot_can_edit;
    }

    public abstract boolean w0();

    public final void x0(ValueAnimator valueAnimator) {
        this.H3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-pm.M(8.0f)) * this.H3;
        c98 c98Var = this.S0;
        c98Var.setTranslationY(f);
        c98Var.setAlpha(1.0f - this.H3);
        float f2 = (-pm.M(8.0f)) * this.H3;
        ImageView imageView = this.a0;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.H3);
        float f3 = (-pm.M(8.0f)) * this.H3;
        ImageView imageView2 = this.b0;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.H3);
        float f4 = (-pm.M(8.0f)) * this.H3;
        c6 c6Var = this.c0;
        c6Var.setTranslationY(f4);
        c6Var.setAlpha((1.0f - this.H3) * this.I2);
        j88 j88Var = this.A1;
        if (j88Var != null) {
            j88Var.setTranslationY(pm.M(8.0f) * this.H3);
            this.A1.setAlpha(1.0f - this.H3);
        }
        k7b k7bVar = this.g0;
        if (k7bVar != null) {
            k7bVar.setTranslationY((-pm.M(8.0f)) * this.H3);
            k7bVar.setAlpha(1.0f - this.H3);
        }
        this.o0.setAlpha(1.0f - this.H3);
        b98 b98Var = this.u1;
        float f5 = b98Var == null ? 0.0f : ((n9b) b98Var).d.Z;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        j88 j88Var2 = this.h0;
        if (j88Var2 != null) {
            j88Var2.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.r0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        j88 j88Var3 = this.t0;
        if (j88Var3 != null) {
            j88Var3.setAlpha((1.0f - this.H3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        d88 d88Var = this.F1;
        if (d88Var != null) {
            d88Var.setAlpha(1.0f - this.H3);
            invalidate();
        }
        this.G0.invalidate();
    }

    public final void y0(a69 a69Var) {
        boolean z;
        zpc zpcVar;
        e98 e98Var = this.s1;
        i0d i0dVar = e98Var.a;
        if (i0dVar == null) {
            return;
        }
        zpc zpcVar2 = i0dVar.sent_reaction;
        boolean z2 = zpcVar2 != null;
        if (zpcVar2 != null && a69Var == null) {
            V();
            this.w1.i0(this.f1, e98Var.a, null);
        } else if (a69Var == null) {
            tfb tfbVar = (tfb) ut6.e0(this.g2).r.get("❤");
            if (tfbVar != null) {
                this.T2 = false;
                dsb dsbVar = tfbVar.around_animation;
                String a = w59.a();
                vo5 b = vo5.b(dsbVar);
                ImageReceiver imageReceiver = this.P2;
                imageReceiver.b0(b, a, null, null, null, 0);
                if (imageReceiver.x() != null) {
                    imageReceiver.x().J(0, false, true);
                }
                this.U2 = true;
                this.w1.i0(this.f1, e98Var.a, a69.b(tfbVar));
            }
        } else {
            V();
            this.w1.i0(this.f1, e98Var.a, a69Var);
        }
        i0d i0dVar2 = e98Var.a;
        j88 j88Var = this.h0;
        if (i0dVar2 == null || (zpcVar = i0dVar2.sent_reaction) == null) {
            this.i0.setReaction(null);
            j88Var.setContentDescription(md6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.i0.setReaction(a69.e(zpcVar));
            j88Var.setContentDescription(md6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.h1 && z2) {
            i0d i0dVar3 = e98Var.a;
            if (i0dVar3.views == null) {
                i0dVar3.views = new d1d();
            }
            c1d c1dVar = e98Var.a.views;
            int i = c1dVar.reactions_count + (z ? 1 : -1);
            c1dVar.reactions_count = i;
            if (i < 0) {
                c1dVar.reactions_count = 0;
            }
        }
        i0d i0dVar4 = e98Var.a;
        w7i.b(zpcVar2, i0dVar4.sent_reaction, i0dVar4.views);
        c1(true);
    }

    public final void z0() {
        gb6 gb6Var;
        if (this.r3 == null) {
            v9b v9bVar = this.n0;
            if (v9bVar != null && (gb6Var = v9bVar.E0) != null) {
                if (gb6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            ohd P1 = rd7.w1(this.g2).P1(this.f1, true);
            this.r3 = P1;
            d88 d88Var = this.F1;
            if (d88Var == null || P1 == null) {
                return;
            }
            d88Var.Q2(true);
        }
    }
}
