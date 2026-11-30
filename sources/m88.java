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
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public abstract class m88 extends jpa implements ap7 {
    public static final /* synthetic */ int O3 = 0;
    public gn A0;
    public i88 A1;
    public float A2;
    public final t68 A3;
    public gn B0;
    public boolean B1;
    public long B2;
    public final ArrayList B3;
    public lm C0;
    public s8b C1;
    public boolean C2;
    public final ArrayList C3;
    public lm D0;
    public boolean D1;
    public boolean D2;
    public boolean D3;
    public boolean E0;
    public boolean E1;
    public boolean E2;
    public boolean E3;
    public boolean F0;
    public boolean F1;
    public boolean F2;
    public final uj7 F3;
    public long G0;
    public n78 G1;
    public kh5 G2;
    public final lm G3;
    public long H0;
    public mn2 H1;
    public final fg8 H2;
    public final lm H3;
    public boolean I0;
    public xw7 I1;
    public boolean I2;
    public final lm I3;
    public boolean J0;
    public yw7 J1;
    public l78 J2;
    public float J3;
    public boolean K0;
    public dl7 K1;
    public FrameLayout K2;
    private final Path K3;
    public boolean L0;
    public f78 L1;
    public wb L2;
    public boolean L3;
    public final s78 M0;
    public yz1 M1;
    public boolean M2;
    public ValueAnimator M3;
    public final FrameLayout N0;
    public jh5 N1;
    public h78 N2;
    public float N3;
    public final ml O0;
    public ValueAnimator O1;
    public float O2;
    public final ImageReceiver P0;
    public q69 P1;
    public boolean P2;
    public final ImageReceiver Q0;
    public LinearLayout Q1;
    public boolean Q2;
    public final ArrayList R0;
    public TextView R1;
    public boolean R2;
    public Runnable S0;
    public TextView S1;
    public boolean S2;
    public final q78 T0;
    public sab T1;
    public boolean T2;
    public final cw3 U0;
    public ViewPropertyAnimator U1;
    public boolean U2;
    public r5a V0;
    public final jl0 V1;
    public final ImageReceiver V2;
    public float W0;
    public final jl0 W1;
    public xl W2;
    public final rb0 X0;
    public final Paint X1;
    public final ImageReceiver X2;
    public final j88 Y0;
    public int Y1;
    public vl Y2;
    public final tab Z0;
    public ValueAnimator Z1;
    public boolean Z2;
    public vnf a1;
    public float a2;
    public boolean a3;
    public int b1;
    public float b2;
    public q69 b3;
    public a8 c1;
    public float c2;
    public boolean c3;
    public h88 d1;
    public int d2;
    public float d3;
    public TL_stories.PeerStories e1;
    public boolean e2;
    public boolean e3;
    public final ArrayList f1;
    public boolean f2;
    public float f3;
    public final ImageView g0;
    public final ArrayList g1;
    public boolean g2;
    public int g3;
    public final ImageView h0;
    public final k88 h1;
    public boolean h2;
    public int h3;
    public final b6 i0;
    public final mp9 i1;
    public int i2;
    public int i3;
    public final m49 j0;
    public ArrayList j1;
    public final int j2;
    public t68 j3;
    public final ImageView k0;
    public int k1;
    public TextView k2;
    public float k3;
    public final g63 l0;
    public long l1;
    public pz1 l2;
    public boolean l3;
    public final pcb m0;
    public boolean m1;
    public int m2;
    public vy6 m3;
    public final n78 n0;
    public boolean n1;
    public int n2;
    public a8 n3;
    public w8b o0;
    public boolean o1;
    public boolean o2;
    public a8 o3;
    public jh5 p0;
    public boolean p1;
    public b81 p2;
    public final ll0 p3;
    public jh5 q0;
    public boolean q1;
    public boolean q2;
    public final o05 q3;
    public jh5 r0;
    public long r1;
    public float r2;
    public final cl0 r3;
    public int s0;
    public final float s1;
    public g41 s2;
    public TL_stories.TL_premium_boostsStatus s3;
    public final cfb t0;
    public int t1;
    public r t2;
    public yg1 t3;
    public final w78 u0;
    public boolean u1;
    public int u2;
    public long u3;
    public final a78 v0;
    public int v1;
    public boolean v2;
    public long v3;
    public final View w0;
    public int w1;
    public final c30 w2;
    public boolean w3;
    public final ImageView x0;
    public int x1;
    public final on x2;
    public TLRPC.TL_channels_sendAsPeers x3;
    public final LinearLayout y0;
    public final l88 y1;
    public final lm y2;
    public final t68 y3;
    public final n78 z0;
    public final ep z1;
    public final lm z2;
    public int z3;

    /* JADX WARN: Multi-variable type inference failed */
    public m88(Context context, final cfb cfbVar, k88 k88Var, g63 g63Var) {
        super(context, null);
        this.L0 = true;
        this.R0 = new ArrayList();
        this.b1 = -5;
        this.s1 = 1.0f;
        l88 l88Var = new l88(this);
        this.y1 = l88Var;
        this.a2 = -1.0f;
        this.b2 = -1.0f;
        this.c2 = -1.0f;
        this.j2 = ConnectionsManager.generateClassGuid();
        this.y2 = new lm(this);
        this.z2 = new lm(this);
        fg8 fg8Var = new fg8();
        this.H2 = fg8Var;
        this.O2 = 1.0f;
        this.y3 = new t68(this, (byte) 0);
        this.A3 = new t68(this, (byte) 1);
        this.B3 = new ArrayList();
        this.C3 = new ArrayList();
        this.F3 = new uj7(this, (byte) 6);
        this.G3 = new lm(this);
        this.H3 = new lm(this);
        this.I3 = new lm(this);
        this.K3 = new Path();
        fg8Var.E = new e44(this, (byte) 21);
        c30 c30Var = new c30();
        c30Var.g = new ArrayList();
        this.w2 = c30Var;
        this.x2 = new on(null);
        this.f1 = new ArrayList();
        this.g1 = new ArrayList();
        ml mlVar = new ml(this, (byte) 5);
        this.O0 = mlVar;
        mlVar.B0 = false;
        mlVar.A1 = true;
        mlVar.y = true;
        mlVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.V2 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.X2 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.P0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.Q0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        mlVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.X0 = new rb0((kqb) null);
        this.t0 = cfbVar;
        this.h1 = k88Var;
        this.z1 = k88Var.g;
        this.C1 = ce7.s1(pdc.t0).O1();
        k88Var.l.setColor(-16777216);
        this.X1 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.l0 = g63Var;
        setClipChildren(false);
        q78 q78Var = new q78(this, context, this.M0, g63Var, cfbVar);
        this.T0 = q78Var;
        cl0 cl0Var = new cl0(g63Var, pqb.Je, 0.8f);
        this.r3 = cl0Var;
        l05 l05Var = new l05();
        l05Var.a(en2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !kha.e()) {
            this.q3 = null;
        } else {
            o05 o05Var = new o05(l05Var);
            this.q3 = o05Var;
            o05Var.l(gl.M(8.0f));
            l05Var = o05Var;
        }
        plc plcVar = new plc(this);
        ll0 ll0Var = new ll0(l05Var, l05Var, l05Var);
        ll0Var.h = plcVar;
        ll0Var.i = this;
        this.p3 = ll0Var;
        this.V1 = ll0Var.c(this, cl0Var, false);
        jl0 c = ll0Var.c(this, cl0Var, false);
        this.W1 = c;
        c.v(gl.M(32.0f));
        s78 s78Var = new s78(this, context, k88Var, cfbVar);
        this.M0 = s78Var;
        s78Var.setClipChildren(false);
        this.U0 = new cw3(this.m2, s78Var);
        s78Var.addView(q78Var, que.c(-1.0f, -1));
        w78 w78Var = new w78(this, getContext(), cfbVar.E, cfbVar, g63Var);
        this.u0 = w78Var;
        w78Var.b0.setOnClickListener(new u68(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.x0 = imageView;
        imageView.setImageDrawable(k88Var.m);
        int M = gl.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new u68(this, (byte) 2));
        imageView.setContentDescription(sc6.M0(2131745179, null));
        g1f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(k88Var.n);
        imageView2.setPadding(M, M, M, M);
        n78 n78Var = new n78(this, getContext(), (byte) 1);
        this.z0 = n78Var;
        gn gnVar = this.B0;
        if (gnVar != null) {
            gnVar.setCallback(n78Var);
        }
        n78Var.setWillNotDraw(false);
        n78Var.setOnClickListener(new u68(this, (byte) 3));
        n78 n78Var2 = new n78(this, getContext(), (byte) 2);
        this.n0 = n78Var2;
        gn gnVar2 = this.A0;
        if (gnVar2 != null) {
            gnVar2.setCallback(n78Var2);
        }
        n78Var2.setWillNotDraw(false);
        n78Var2.setOnClickListener(new u68(this, (byte) 4));
        n78Var2.setOnLongClickListener(new v0(this, cfbVar, (byte) 3));
        w8b w8bVar = new w8b(context, k88Var);
        this.o0 = w8bVar;
        w8bVar.setPadding(M, M, M, M);
        n78Var2.addView(this.o0, que.e(40, 40, 3));
        n78Var.addView(imageView2, que.e(40, 40, 3));
        g1f.b(n78Var2, 0.3f, 5.0f);
        g1f.b(n78Var, 0.3f, 5.0f);
        final byte b = 1;
        mlVar.A1 = true;
        mlVar.p0(s78Var);
        mp9 mp9Var = new mp9(10);
        this.i1 = mp9Var;
        s78Var.setOutlineProvider(mp9Var);
        s78Var.setClipToOutline(true);
        addView(s78Var);
        j88 j88Var = new j88(context, l88Var);
        this.Y0 = j88Var;
        j88Var.setOnClickListener(new View.OnClickListener(this) { // from class: v68
            public final /* synthetic */ m88 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                cfb cfbVar2 = cfbVar;
                m88 m88Var = this.b;
                switch (b2) {
                    case 0:
                        if (!m88Var.y1.h()) {
                            m88Var.X0(true);
                            break;
                        } else {
                            cfbVar2.T();
                            if (!cfb.D1) {
                                ce7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            m88Var.i0.setContentDescription(sc6.M0(!cfb.D1 ? 2131748060 : 2131743496, null));
                            break;
                        }
                    default:
                        long j = pdc.h(m88Var.m2).n;
                        long j2 = m88Var.l1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                cfbVar2.L(cv1.ga(j2));
                                break;
                            } else {
                                cfbVar2.L(ProfileActivity.P2(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = uv6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", m88Var.l1);
                            cfbVar2.L(new jn6(j3, null));
                            break;
                        }
                }
            }
        });
        s78Var.addView(j88Var, que.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.N0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.y0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, que.r(40, 40, 5));
        linearLayout.addView(n78Var, que.r(40, 40, 5));
        linearLayout.addView(n78Var2, que.r(40, 40, 5));
        addView(linearLayout, que.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.g0 = imageView3;
        imageView3.setImageDrawable(k88Var.q);
        imageView3.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        imageView3.setBackground(pqb.f0(-1, 1, -1));
        imageView3.setContentDescription(sc6.M0(2131754834, null));
        s78Var.addView(imageView3, que.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.h0 = imageView4;
        imageView4.setImageDrawable(k88Var.r);
        imageView4.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        imageView4.setBackground(pqb.f0(-1, 1, -1));
        imageView4.setContentDescription(sc6.M0(2131754803, null));
        s78Var.addView(imageView4, que.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new ls7(cfbVar, (byte) 8));
        imageView3.setOnClickListener(new mh(this, g63Var, cfbVar, context, k88Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.i0 = b6Var;
        s78Var.addView(b6Var, que.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        m49 m49Var = new m49(context);
        this.j0 = m49Var;
        m49Var.setPadding(gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f));
        b6Var.addView(m49Var);
        ImageView imageView5 = new ImageView(context);
        this.k0 = imageView5;
        imageView5.setPadding(gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f));
        imageView5.setImageDrawable(k88Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        pcb pcbVar = new pcb(context);
        this.m0 = pcbVar;
        pcbVar.setOnClickListener(new u68(this, (byte) 0));
        s78Var.addView(pcbVar, que.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b2 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: v68
            public final /* synthetic */ m88 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                cfb cfbVar2 = cfbVar;
                m88 m88Var = this.b;
                switch (b22) {
                    case 0:
                        if (!m88Var.y1.h()) {
                            m88Var.X0(true);
                            break;
                        } else {
                            cfbVar2.T();
                            if (!cfb.D1) {
                                ce7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            m88Var.i0.setContentDescription(sc6.M0(!cfb.D1 ? 2131748060 : 2131743496, null));
                            break;
                        }
                    default:
                        long j = pdc.h(m88Var.m2).n;
                        long j2 = m88Var.l1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                cfbVar2.L(cv1.ga(j2));
                                break;
                            } else {
                                cfbVar2.L(ProfileActivity.P2(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = uv6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", m88Var.l1);
                            cfbVar2.L(new jn6(j3, null));
                            break;
                        }
                }
            }
        });
        this.Z0 = new tab(this, k88Var);
        s78Var.addView(w78Var, que.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        a78 a78Var = new a78(this, context, cfbVar, cfbVar.w, view, frameLayout, cfbVar);
        this.v0 = a78Var;
        s78Var.addView(view, que.e(-1, ep7.d3, 87));
        s78Var.addView(a78Var, que.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        s78Var.addView(frameLayout, que.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = gl.M(20.0f);
        int o = en2.o(-1, 100);
        b6Var.setBackground(pqb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = gl.M(20.0f);
        int o2 = en2.o(-1, 100);
        imageView3.setBackground(pqb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = gl.M(20.0f);
        int o3 = en2.o(-1, 100);
        imageView4.setBackground(pqb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = gl.M(20.0f);
        int o4 = en2.o(-1, 100);
        imageView.setBackground(pqb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = gl.M(20.0f);
        int o5 = en2.o(-1, 100);
        n78Var2.setBackground(pqb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = gl.M(20.0f);
        int o6 = en2.o(-1, 100);
        n78Var.setBackground(pqb.i0(M7, M7, M7, M7, 0, o6, o6));
        zob zobVar = w78Var.W;
        View m = zobVar.m(context);
        gl.C2(m);
        addView(m);
        zobVar.D = new wr1(this, (byte) 2);
        zobVar.Q(this);
    }

    public static void Q0(r8b r8bVar, ImageReceiver imageReceiver, String str) {
        if (r8bVar.s) {
            imageReceiver.Y(null, null, io5.g(r8bVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(io5.g(r8bVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.m2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.y2.c;
        r6a r6aVar = this.t0.x;
        return (1.0f - (r6aVar == null ? 0.0f : r6aVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        cfb cfbVar;
        if (!this.y1.f || (cfbVar = this.t0) == null || cfbVar.B0 == null || v0(true)) {
            return 0L;
        }
        return cfbVar.B0.m();
    }

    public final boolean A0() {
        l8b l8bVar;
        cfb cfbVar = this.t0;
        return (cfbVar == null || (l8bVar = cfbVar.O0) == null || l8bVar.e != 4) ? false : true;
    }

    public final boolean B0() {
        TLRPC.User X1;
        return A0() && (X1 = ce7.s1(this.m2).X1(Long.valueOf(this.t0.O0.d))) != null && X1.bot && X1.bot_can_edit;
    }

    public abstract boolean C0();

    public final void D0(ValueAnimator valueAnimator) {
        this.N3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-gl.M(8.0f)) * this.N3;
        j88 j88Var = this.Y0;
        j88Var.setTranslationY(f);
        j88Var.setAlpha(1.0f - this.N3);
        float f2 = (-gl.M(8.0f)) * this.N3;
        ImageView imageView = this.g0;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.N3);
        float f3 = (-gl.M(8.0f)) * this.N3;
        ImageView imageView2 = this.h0;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.N3);
        float f4 = (-gl.M(8.0f)) * this.N3;
        b6 b6Var = this.i0;
        b6Var.setTranslationY(f4);
        b6Var.setAlpha((1.0f - this.N3) * this.O2);
        n78 n78Var = this.G1;
        if (n78Var != null) {
            n78Var.setTranslationY(gl.M(8.0f) * this.N3);
            this.G1.setAlpha(1.0f - this.N3);
        }
        pcb pcbVar = this.m0;
        if (pcbVar != null) {
            pcbVar.setTranslationY((-gl.M(8.0f)) * this.N3);
            pcbVar.setAlpha(1.0f - this.N3);
        }
        this.u0.setAlpha(1.0f - this.N3);
        i88 i88Var = this.A1;
        float f5 = i88Var == null ? 0.0f : ((teb) i88Var).d.W;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        n78 n78Var2 = this.n0;
        if (n78Var2 != null) {
            n78Var2.setAlpha((1.0f - this.N3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.x0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.N3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        n78 n78Var3 = this.z0;
        if (n78Var3 != null) {
            n78Var3.setAlpha((1.0f - this.N3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        f78 f78Var = this.L1;
        if (f78Var != null) {
            f78Var.setAlpha(1.0f - this.N3);
            invalidate();
        }
        this.M0.invalidate();
    }

    public final void E0(e79 e79Var) {
        boolean z;
        TLRPC.Reaction reaction;
        l88 l88Var = this.y1;
        TL_stories.StoryItem storyItem = l88Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && e79Var == null) {
            b0();
            this.C1.i0(this.l1, l88Var.a, null);
        } else if (e79Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(this.m2).r.get("❤");
            if (tL_availableReaction != null) {
                this.Z2 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = a79.a();
                io5 b = io5.b(document);
                ImageReceiver imageReceiver = this.V2;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().I(0, false, true);
                }
                this.a3 = true;
                this.C1.i0(this.l1, l88Var.a, e79.c(tL_availableReaction));
            }
        } else {
            b0();
            this.C1.i0(this.l1, l88Var.a, e79Var);
        }
        TL_stories.StoryItem storyItem2 = l88Var.a;
        n78 n78Var = this.n0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.o0.setReaction(null);
            n78Var.setContentDescription(sc6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.o0.setReaction(e79.d(reaction));
            n78Var.setContentDescription(sc6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.n1 && z2) {
            TL_stories.StoryItem storyItem3 = l88Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = l88Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = l88Var.a;
        h79.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        i1(true);
    }

    public final void F0() {
        ab6 ab6Var;
        if (this.x3 == null) {
            cfb cfbVar = this.t0;
            if (cfbVar != null && (ab6Var = cfbVar.B0) != null) {
                if (ab6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = ce7.s1(this.m2).L1(this.l1, true);
            this.x3 = L1;
            f78 f78Var = this.L1;
            if (f78Var == null || L1 == null) {
                return;
            }
            f78Var.I2(true);
        }
    }

    public final boolean G0() {
        f78 f78Var = this.L1;
        if (f78Var == null) {
            return false;
        }
        boolean z = f78Var.o3;
        if (z) {
            f78Var.h2();
        }
        gl.e3(new t68(this, (byte) 5), 300L);
        return z;
    }

    public final void H0() {
        long j;
        z68 z68Var;
        nx0 nx0Var;
        int i;
        ce7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.L1.getTextWithEntities();
        long e = pdc.h(this.m2).e();
        TLRPC.Peer l = this.t0.B0.l();
        if (l != null) {
            e = fg3.n(l);
        }
        Context context = getContext();
        int i2 = this.m2;
        String r = fg3.r(i2, this.l1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.u3;
        z68 z68Var2 = new z68(this, (byte) 0);
        g63 g63Var = new g63();
        nx0 nx0Var2 = new nx0(1, (kqb) g63Var, context, false);
        nx0Var2.J();
        nx0Var2.w0 = false;
        LinearLayout j3 = ck9.j(context, 1);
        nx0Var2.O = j3;
        int[] iArr = ce7.s1(i2).U3;
        CharSequence j0 = y57.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j2;
            z68Var = z68Var2;
            nx0Var = nx0Var2;
            i = ((gm[]) spannable.getSpans(0, j0.length(), gm.class)).length + ((vv3[]) spannable.getSpans(0, j0.length(), vv3.class)).length;
        } else {
            j = j2;
            z68Var = z68Var2;
            nx0Var = nx0Var2;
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
        d51 d51Var = new d51(null, context, true);
        qa6 qa6Var = new qa6();
        qa6Var.c = e;
        qa6Var.f = textWithEntities;
        qa6Var.g = jArr[0];
        la6 la6Var = new la6(i2, context, true);
        LinearLayout j4 = ck9.j(context, 0);
        yc ycVar = new yc(context, sc6.M0(2131748560, null), g63Var);
        j4.addView(ycVar, que.q(-1, -1, 1.0f, ep7.w1, 0, 0, 5, 0));
        yc ycVar2 = new yc(context, sc6.M0(2131748561, null), g63Var);
        j4.addView(ycVar2, que.q(-1, -1, 1.0f, ep7.w1, 5, 0, 5, 0));
        yc ycVar3 = new yc(context, sc6.M0(2131748562, null), g63Var);
        j4.addView(ycVar3, que.q(-1, -1, 1.0f, ep7.w1, 5, 0, 0, 0));
        bh5 bh5Var = new bh5(context, g63Var, r6);
        z68 z68Var3 = z68Var;
        gfc[] gfcVarArr = {new ah5(jArr, d51Var, new fn2[1], qa6Var, la6Var, i2, ycVar, ycVar2, ycVar3, bh5Var, new boolean[]{true})};
        la6Var.set(qa6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = ce7.s1(i2).l4.T2.f();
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
        if (arrayList.isEmpty() || ((Integer) b00.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        bh5Var.f0 = iArr5;
        bh5Var.setValue((int) jArr[0]);
        j3.addView(bh5Var, que.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        gfcVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j3.addView(j4, que.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = pqb.j5;
        TextView b = y2f.b(context, 20.0f, i10, true, g63Var);
        ck9.q(b, 17, null, 2131748557);
        j3.addView(b, que.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = y2f.b(context, 14.0f, i10, false, g63Var);
        b2.setGravity(17);
        ck9.r(null, null, 2131748558, new Object[]{r}, b2);
        j3.addView(b2, que.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j3.addView(la6Var, que.t(-2, -2, 17, 42, 22, 42, 20));
        j3.addView(d51Var, que.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        nx0Var.show();
        d51Var.setOnClickListener(new ix4(z68Var3, jArr, nx0Var, (byte) 4));
    }

    public final void I0() {
        l88 l88Var = this.y1;
        if (l88Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = l88Var.a.id;
        tL_stories_exportStoryLink.peer = ce7.s1(this.m2).j1(this.l1);
        ConnectionsManager.getInstance(this.m2).sendRequest(tL_stories_exportStoryLink, new m78());
    }

    public final void J0() {
        if (this.L1 == null) {
            return;
        }
        j0();
        this.s2.d2.g0();
        this.s2.u1(-1, true);
        g41 g41Var = this.s2;
        g41Var.T1 = this.l1;
        g41Var.a1();
        this.s2.V0().setText(this.L1.getFieldText());
        ((teb) this.A1).h(this.s2);
    }

    public final void K0() {
        Bundle bundle = new Bundle();
        long j = this.l1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = ce7.s1(this.m2).S0(this.l1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.t0.L(new cv1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00df, code lost:
    
        if (((us9) r5).U == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f2, code lost:
    
        if (((ns9) r5).b0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        ab6 ab6Var;
        og8 og8Var;
        og8 og8Var2;
        if (!this.u1) {
            this.w2.e = null;
            return;
        }
        l88 l88Var = this.y1;
        if (!l88Var.f) {
            if (!l88Var.e) {
                yc4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((teb) this.A1).c(null, null, 0L, this.w2);
                c30 c30Var = this.w2;
                c30Var.e = null;
                c30Var.a = false;
                return;
            }
            if (l88Var.c() == null || !new File(this.y1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.y1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.l1;
                    try {
                        document2 = s8b.B(this.m2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.y1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = tc4.H(this.m2).G(this.y1.a);
                            }
                            StringBuilder sb = new StringBuilder("?account=");
                            sb.append(this.m2);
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
                            sb.append(this.y1.a.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(tc4.C(document2), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = document2.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(this.y1.a.id);
                            sb.append("&did=");
                            sb.append(this.y1.a.dialogId);
                            Uri parse = Uri.parse("tg://" + tc4.s(null, document2) + sb.toString());
                            yc4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.B2 = (long) (y57.H0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((teb) this.A1).c(document, uri, j, this.w2);
                            this.M0.invalidate();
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
                Uri fromFile = Uri.fromFile(new File(this.y1.c()));
                yc4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.B2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                yc4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((teb) this.A1).c(document, uri, j, this.w2);
            this.M0.invalidate();
            return;
        }
        i88 i88Var = this.A1;
        TL_stories.StoryItem storyItem3 = l88Var.a;
        long j2 = this.l1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        c30 c30Var2 = this.w2;
        teb tebVar = (teb) i88Var;
        tebVar.i(true, true);
        ab6 ab6Var2 = tebVar.d.B0;
        if (ab6Var2 == null || ab6Var2.b != j2 || !ab6Var2.i(inputGroupCall)) {
            bb6 bb6Var = tebVar.d.E0;
            if (bb6Var != null) {
                bb6Var.e(j2, null);
                bb6 bb6Var2 = tebVar.d.E0;
                bb6Var2.getClass();
                rpb rpbVar = bb6Var2.c;
                if (rpbVar != null) {
                    rpbVar.a();
                }
                ib6 ib6Var = bb6Var2.e;
                if (ib6Var != null) {
                    if (ib6Var.d != 0 || ib6Var.e != 0) {
                        ib6Var.e = 0;
                        ib6Var.d = 0;
                        ib6Var.requestLayout();
                    }
                    b81 b81Var = bb6Var2.f;
                    b81Var.c = null;
                    b81Var.invalidate();
                }
                bb6Var2.y = false;
                bb6Var2.f(false, false);
            }
            eb6 eb6Var = eb6.E;
            if (eb6Var == null || eb6Var.b == null || (og8Var2 = eb6Var.a) == null || !og8Var2.g() || !eb6Var.b.i(inputGroupCall)) {
                ab6Var = null;
            } else {
                ab6Var = eb6Var.b;
                if (eb6Var.a != null) {
                    mg8 mg8Var = eb6Var.e;
                    eb6Var.e = null;
                    db6 db6Var = eb6Var.d;
                    if (db6Var != null) {
                        db6Var.a = null;
                    }
                    hb6 hb6Var = eb6Var.f;
                    eb6Var.f = null;
                    eb6Var.a.a(new s45(mg8Var, hb6Var, (byte) 7));
                }
            }
            cfb cfbVar = tebVar.d;
            ab6 ab6Var3 = cfbVar.B0;
            if (ab6Var3 != null && ab6Var3 != ab6Var) {
                if (ab6Var3.n || eb6.a(ab6Var3)) {
                    if (ab6Var == null) {
                        cfb cfbVar2 = tebVar.d;
                        bb6 bb6Var3 = cfbVar2.E0;
                        ab6 ab6Var4 = cfbVar2.B0;
                        if (ab6Var4 instanceof us9) {
                            ib6 ib6Var2 = bb6Var3.e;
                            if (ib6Var2 != null) {
                            }
                        } else if (ab6Var4 instanceof ns9) {
                            rpb rpbVar2 = bb6Var3.c;
                            if (rpbVar2 == null) {
                                rpbVar2 = null;
                            }
                            if (rpbVar2 != null) {
                            }
                        } else {
                            bb6Var3.getClass();
                        }
                    }
                    tebVar.d.B0.d();
                } else {
                    tebVar.d.B0.h();
                }
                cfbVar = tebVar.d;
                cfbVar.B0 = null;
            }
            if (ab6Var != null) {
                cfbVar.B0 = ab6Var;
            }
            eb6 eb6Var2 = eb6.E;
            if (eb6Var2 != null && (og8Var = eb6Var2.a) != null && og8Var.g()) {
                eb6Var2.a.b();
            }
            cfb cfbVar3 = tebVar.d;
            bfb bfbVar = cfbVar3.A0;
            if (bfbVar != null) {
                bfbVar.release(null);
                cfbVar3 = tebVar.d;
                cfbVar3.A0 = null;
            }
            c30 c30Var3 = cfbVar3.G0;
            if (c30Var3 != null) {
                c30Var3.c = null;
                c30Var3.b = null;
                c30Var3.a = false;
                c30Var3.e = null;
                c30Var3.f = null;
                c30Var3.d = null;
                c30Var3.m();
                cfbVar3 = tebVar.d;
                cfbVar3.G0 = null;
            }
            if (cfbVar3.B0 == null) {
                ab6 ab6Var5 = ab6.N;
                if (ab6Var5 == null || !ab6Var5.i(inputGroupCall)) {
                    cfb cfbVar4 = tebVar.d;
                    cfbVar4.B0 = ab6.g(tebVar.c, cfbVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    tebVar.d.B0 = ab6.N;
                }
            }
            cfb cfbVar5 = tebVar.d;
            cfbVar5.E0.a(cfbVar5.B0);
            cfb cfbVar6 = tebVar.d;
            ab6 ab6Var6 = cfbVar6.B0;
            eb6 eb6Var3 = eb6.E;
            if (eb6Var3 == null) {
                eb6Var3 = new eb6();
                eb6.E = eb6Var3;
            }
            og8 og8Var3 = eb6Var3.a;
            if (og8Var3 != null && og8Var3.f()) {
                og8 og8Var4 = eb6Var3.a;
                if (og8Var4.c != 0) {
                    if (eb6Var3.b != ab6Var6) {
                        og8Var4.b();
                    }
                    cfb cfbVar7 = tebVar.d;
                    cfbVar7.G0 = c30Var2;
                    c30Var2.a = false;
                    c30Var2.e = cfbVar7.z0;
                    c30Var2.f = cfbVar7.E0.getVideoTextureView();
                    cfb cfbVar8 = tebVar.d;
                    c30 c30Var4 = cfbVar8.G0;
                    bb6 bb6Var4 = cfbVar8.E0;
                    bb6Var4.getClass();
                    c30Var4.d = null;
                    c30Var4.b = cfbVar8.B0;
                    bb6Var4.e(j2, c30Var4);
                    tebVar.d.G0.m();
                }
            }
            eb6Var3.c = cfbVar6;
            eb6Var3.c(ab6Var6);
            og8 og8Var5 = eb6Var3.a;
            if (og8Var5 == null || !og8Var5.f()) {
                eb6Var3.a = oc3.b().k(eb6Var3);
            }
            cb6 cb6Var = eb6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.H1;
            LaunchActivity launchActivity2 = eb6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.a1.remove(cb6Var);
                }
                eb6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.a1.add(cb6Var);
                }
            }
            eb6Var3.a.e();
            cfb cfbVar72 = tebVar.d;
            cfbVar72.G0 = c30Var2;
            c30Var2.a = false;
            c30Var2.e = cfbVar72.z0;
            c30Var2.f = cfbVar72.E0.getVideoTextureView();
            cfb cfbVar82 = tebVar.d;
            c30 c30Var42 = cfbVar82.G0;
            bb6 bb6Var42 = cfbVar82.E0;
            bb6Var42.getClass();
            c30Var42.d = null;
            c30Var42.b = cfbVar82.B0;
            bb6Var42.e(j2, c30Var42);
            tebVar.d.G0.m();
        }
        this.M0.invalidate();
    }

    public final void M0() {
        l88 l88Var = this.y1;
        TL_stories.StoryItem storyItem = l88Var.a;
        if ((storyItem == null && l88Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = l88Var.f();
        boolean z = l88Var.e;
        if (f == null || !f.exists()) {
            V0();
            return;
        }
        MediaController.h0(f.toString(), getContext(), z ? 1 : 0, null, null, new ra((byte) 4, this, z));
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
        if (uri == null || (storyItem = this.y1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        String uri2 = uri.toString();
        boolean z = true;
        if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
            try {
                str = uri2.split("/1/")[1];
                indexOf = str.indexOf("/ACTUAL");
            } catch (Exception e) {
                yc4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String T0 = gl.T0(parse);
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
                            eaa.S(getAccountInstance(), null, null, parse, null, null, this.l1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            eaa.S(getAccountInstance(), T0, str2, null, null, null, this.l1, null, null, storyItem, null, true, null, null);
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
        String T02 = gl.T0(parse);
        if (g11.b) {
        }
        str2 = T02;
        if (z) {
        }
    }

    public final void O0(long j, boolean z) {
        if (this.u1 != z) {
            this.u1 = z;
            m49 m49Var = this.j0;
            if (z) {
                if (this.t0.a && Build.VERSION.SDK_INT < 33) {
                    cfb cfbVar = ((teb) this.A1).d;
                    cfbVar.l1 = true;
                    cfbVar.U();
                    uj7 uj7Var = this.F3;
                    gl.r(uj7Var);
                    gl.e3(uj7Var, 100L);
                }
                L0(j);
                d1();
                m49Var.setAnimation(this.h1.u);
                this.u1 = true;
                this.Y0.a.getImageReceiver().v0(true, true);
                l88 l88Var = this.y1;
                if (l88Var.a != null) {
                    yc4.b("StoryViewer displayed story dialogId=" + this.l1 + " storyId=" + l88Var.a.id + " " + l88Var.d());
                }
            } else {
                f0();
                m49Var.a();
                this.V0 = null;
                this.v2 = false;
                this.y2.e(true, 0.0f);
                this.M0.invalidate();
                invalidate();
                g0();
                cfb cfbVar2 = ((teb) this.A1).d;
                cfbVar2.I0 = false;
                cfbVar2.U();
            }
            this.O0.T(this.u1 ? 3 : 2);
            this.P0.T(this.u1 ? 2 : 0);
            this.Q0.T(this.u1 ? 2 : 0);
            if (this.m1 || this.n1) {
                s8b s8bVar = this.C1;
                long j2 = this.l1;
                boolean z2 = this.u1;
                ej6 ej6Var = s8bVar.m;
                ylc ylcVar = (ylc) ej6Var.f(j2);
                if (ylcVar == null) {
                    ylcVar = new ylc(s8bVar.a, j2, s8bVar);
                    ej6Var.k(j2, ylcVar);
                }
                ylcVar.b(z2);
            }
        }
    }

    public final void P0(int i, long j) {
        if (this.l1 != j) {
            l88 l88Var = this.y1;
            l88Var.b = null;
            l88Var.a = null;
        }
        this.l1 = j;
        this.j1 = null;
        e0(i);
        TL_stories.PeerStories peerStories = this.t0.Q0;
        s8b s8bVar = this.C1;
        boolean z = true;
        if (peerStories != null) {
            s8bVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = s8bVar.x(j);
        if (x == null) {
            x = s8bVar.y(j);
        } else {
            z = false;
        }
        s8bVar.U(x, z);
    }

    public final void R0(long j, boolean z, boolean z2) {
        if (!z && j == this.v3 && this.w3 == z2) {
            return;
        }
        this.v3 = j;
        this.w3 = z2;
        j88 j88Var = this.Y0;
        if (j < 0) {
            TLRPC.Chat M0 = ce7.s1(this.m2).M0(Long.valueOf(-j));
            ff0 ff0Var = j88Var.b;
            ff0 ff0Var2 = j88Var.b;
            ff0Var.l(gl.B2(M0 == null ? "" : M0.title), false);
            if (M0 == null || !M0.verified) {
                ff0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(ep7.d4);
            in2 in2Var = new in2(mutate, null);
            in2Var.x = true;
            int M = gl.M(16.0f);
            int M2 = gl.M(16.0f);
            in2Var.h = M;
            in2Var.n = M2;
            ff0Var2.i(in2Var);
            return;
        }
        if (this.m1 && !z2) {
            j88Var.b.l(sc6.M0(2131745361, null), false);
            j88Var.b.i(null);
            return;
        }
        TLRPC.User X1 = ce7.s1(this.m2).X1(Long.valueOf(j));
        if (X1 == null || !X1.verified) {
            j88Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(ep7.d4);
            in2 in2Var2 = new in2(mutate2, null);
            in2Var2.x = true;
            int M3 = gl.M(16.0f);
            int M4 = gl.M(16.0f);
            in2Var2.h = M3;
            in2Var2.n = M4;
            j88Var.b.i(in2Var2);
        }
        if (X1 != null) {
            j88Var.b.l(yv3.m(gl.B2(uv2.p(X1)), j88Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            j88Var.b.l(null, false);
        }
    }

    public final void S0(float f, float f2, r5a r5aVar) {
        this.W0 = f;
        this.k3 = 1.0f / f2;
        if (this.V0 != r5aVar) {
            this.V0 = r5aVar;
            if (r5aVar != null) {
                ImageReceiver imageReceiver = r5aVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    ml mlVar = this.O0;
                    mlVar.d0 = null;
                    mlVar.a1.setShader(null);
                    mlVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void T0(boolean z) {
        l88 l88Var = this.y1;
        if (l88Var.a != null) {
            cfb cfbVar = this.t0;
            if (cfbVar.f != null) {
                String b = l88Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, sc6.M0(2131744495, null)), 500);
                    return;
                }
                l78 l78Var = new l78(this, cfbVar.f.getContext(), b, b, ce7.s1(this.m2).k5() && (!(this.n1 || cec.C(this.l1)) || fd2.t0(this.n1 ? ce7.s1(this.m2).M0(Long.valueOf(-this.l1)) : null)), new pu0(this.l0, (byte) 5));
                this.J2 = l78Var;
                l78Var.d2 = true;
                TL_stories.StoryItem storyItem = l88Var.a;
                storyItem.dialogId = this.l1;
                l78Var.A2 = storyItem;
                l78Var.n2 = new hk4((Object) this, (byte) 24);
                ((teb) this.A1).h(l78Var);
            }
        }
    }

    public final void U0() {
        s78 s78Var = this.M0;
        g63 g63Var = this.l0;
        new e31(s78Var, g63Var).t(sc6.M0(2131743480, null), g63Var).j();
    }

    public final void V0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.l0, getContext());
        String M0 = sc6.M0(R.string.AppName, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        hdVar.U = sc6.M0(2131746937, null);
        ((teb) this.A1).h(hdVar);
    }

    public final void W0(boolean z) {
        if (this.c3 != z) {
            l88 l88Var = this.y1;
            if (l88Var.a != null) {
                this.c3 = z;
                byte b = 0;
                if (z) {
                    this.b3.setVisibility(0);
                }
                this.b3.setStoryItem(l88Var.a);
                cfb cfbVar = ((teb) this.A1).d;
                cfbVar.p1 = z;
                cfbVar.U();
                if (!z) {
                    if (this.b3.getReactionsWindow() != null) {
                        this.b3.getReactionsWindow().e();
                    }
                    this.b3.animate().alpha(0.0f).setDuration(150L).setListener(new d78(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d3, z ? 1.0f : 0.0f);
                this.b3.setTransitionProgress(this.d3);
                ofFloat.addUpdateListener(new x68(this, (byte) 1));
                ofFloat.addListener(new c78(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(t43.g);
                ofFloat.start();
            }
        }
    }

    public final void X0(boolean z) {
        if (this.q0 == null) {
            jh5 jh5Var = new jh5(getContext(), 1);
            jh5Var.o(1.0f, -56.0f);
            this.q0 = jh5Var;
            jh5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
            this.M0.addView(this.q0, que.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.q0.u(sc6.M0(z ? 2131744253 : 2131744103, null));
        this.q0.w();
    }

    public final void Y0() {
        if (this.q1) {
            return;
        }
        byte b = 1;
        if (this.o1) {
            if (this.s3 != null && this.t3 != null) {
                o56.o1(new qu0(this, (byte) 9), this.s3, this.t3, this.l1, true);
                return;
            }
            cfb cfbVar = this.t0;
            if (cfbVar != null) {
                cfbVar.k1 = true;
                cfbVar.U();
            }
            ce7.s1(this.m2).G0().a(this.l1, new z68(this, b));
            return;
        }
        f78 f78Var = this.L1;
        int i = -this.b1;
        this.b1 = i;
        gl.B3(i, f78Var, null);
        yw0.E.a();
        String r = this.l1 >= 0 ? cec.r(ce7.s1(this.m2).X1(Long.valueOf(this.l1))) : "";
        boolean M3 = ce7.s1(this.m2).M3();
        g63 g63Var = this.l0;
        s78 s78Var = this.M0;
        (M3 ? new e31(s78Var, g63Var).Q(R.raw.star_premium_2, 36, gl.T2(sc6.a0(null, null, 2131743405, r))) : new e31(s78Var, g63Var).K(R.raw.star_premium_2, gl.T2(sc6.a0(null, null, 2131743405, r)), sc6.M0(2131743406, null), new t68(this, (byte) 11))).j();
    }

    public final boolean Z0(boolean z) {
        if (this.t0.R0) {
            z = !z;
        }
        int i = this.t1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.t1++;
                c1(false);
                return true;
            }
        } else if (i > 0) {
            this.t1 = i - 1;
            c1(false);
            return true;
        }
        return false;
    }

    public final void a0(boolean z) {
        m88 currentPeerView;
        r rVar = this.t2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.l1;
        TL_stories.StoryItem storyItem = this.y1.a;
        cfb cfbVar = this.t0;
        cfbVar.getClass();
        if (j != 0 && storyItem != null) {
            cfb.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.S2 = true;
        seb sebVar = cfbVar.o0;
        if (sebVar != null && (currentPeerView = sebVar.getCurrentPeerView()) != null) {
            currentPeerView.i0();
        }
        if (z) {
            w21 J = new e31(this.M0, this.l0).J(R.raw.forward, sc6.M0(2131748229, null), sc6.M0(2131743196, null), 5000, false, new t68(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        ce7.s1(this.m2).r0(this.l1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a1(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.m2;
        if (j > 0) {
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            chat = X1;
        } else {
            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            chat = M0;
        }
        gl.e3(new us0(this, ce7.s1(this.m2), j, !z, str, chat), 200L);
    }

    public final void b0() {
        w8b w8bVar = this.o0;
        w8bVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new uk(w8bVar, (byte) 1)).setDuration(150L).start();
        int M = gl.M(8.0f);
        w8b w8bVar2 = new w8b(getContext(), this.h1);
        this.o0 = w8bVar2;
        w8bVar2.setPadding(M, M, M, M);
        this.o0.setAlpha(0.0f);
        this.o0.setScaleX(0.8f);
        this.o0.setScaleY(0.8f);
        this.o0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.n0.addView(this.o0, que.e(40, 40, 3));
        this.a3 = false;
    }

    public final void b1() {
        if (ce7.s1(this.m2).k5()) {
            File f = this.y1.f();
            if (f == null || !f.exists()) {
                V0();
                return;
            }
            l78 l78Var = this.J2;
            if (l78Var != null) {
                l78Var.dismiss();
            }
            gl.e3(new t68(this, (byte) 8), 120L);
        }
    }

    public final void c0(boolean z) {
        ValueAnimator valueAnimator = this.M3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N3, z ? 1.0f : 0.0f);
        this.M3 = ofFloat;
        ofFloat.addUpdateListener(new x68(this, (byte) 2));
        this.M3.addListener(new c78(this, z, (byte) 1));
        this.M3.setDuration(420L);
        this.M3.setInterpolator(t43.h);
        this.M3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, i6c.H0()))) goto L413;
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
        r8b r8bVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        zeb zebVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        r8b r8bVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        rab rabVar;
        rab rabVar2;
        cfb cfbVar;
        boolean z7;
        f78 f78Var;
        r8b r8bVar3;
        w21 w21Var;
        TL_stories.StoryItem storyItem5;
        r8b r8bVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        ab6 ab6Var;
        TLRPC.MessageMedia messageMedia2;
        jh5 jh5Var;
        jh5 jh5Var2;
        l8b l8bVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        l88 l88Var;
        i88 i88Var;
        boolean z8;
        LinearLayout linearLayout;
        f78 f78Var2;
        byte b3;
        f78 f78Var3;
        yz1 yz1Var;
        mn2 mn2Var;
        dl7 dl7Var;
        l88 l88Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        r8b r8bVar5;
        r8b r8bVar6;
        jh5 jh5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        l88 l88Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        ab6 ab6Var2;
        cfb cfbVar2;
        ab6 ab6Var3;
        String str;
        ab6 ab6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        r8b r8bVar7;
        TLRPC.MessageMedia messageMedia3;
        l8b l8bVar2;
        if (this.f1.isEmpty() && this.g1.isEmpty()) {
            return;
        }
        this.F2 = true;
        l88 l88Var4 = this.y1;
        TL_stories.StoryItem storyItem12 = l88Var4.a;
        r8b r8bVar8 = l88Var4.b;
        String s = i9b.s();
        this.J0 = false;
        this.M2 = false;
        int i7 = this.t1;
        boolean z12 = this.D1;
        boolean z13 = this.E1;
        boolean z14 = this.F1;
        cfb cfbVar3 = this.t0;
        if (cfbVar3 == null || (l8bVar2 = cfbVar3.O0) == null || l8bVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.f1.size()) ? null : (TL_stories.StoryItem) this.f1.get(i7);
            int size = i7 - this.f1.size();
            r8bVar = (size < 0 || size >= this.g1.size()) ? null : (r8b) this.g1.get(size);
        } else {
            r8bVar = (i7 < 0 || i7 >= this.g1.size()) ? null : (r8b) this.g1.get(i7);
            int size2 = i7 - this.g1.size();
            storyItem = (size2 < 0 || size2 >= this.f1.size()) ? null : (TL_stories.StoryItem) this.f1.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.y1.c = null;
        if (r8bVar != null) {
            this.E1 = false;
            boolean z15 = r8bVar.J;
            this.F1 = z15;
            this.D1 = !z15;
            ml mlVar = this.O0;
            mlVar.B0 = false;
            mlVar.t1 = (short) 150;
            Bitmap bitmap = r8bVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (r8bVar.s || r8bVar.I) {
                i = i7;
                z2 = z12;
                z3 = z13;
                z4 = z14;
                r8bVar7 = r8bVar;
                this.O0.Y(null, null, io5.g(r8bVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z13;
                i = i7;
                z2 = z12;
                z4 = z14;
                r8bVar7 = r8bVar;
                this.O0.Y(null, null, io5.g(r8bVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            l88 l88Var5 = this.y1;
            l88Var5.b = r8bVar7;
            l88Var5.j = null;
            l88Var5.i = null;
            l88Var5.a = null;
            l88Var5.d = false;
            l88Var5.e = l88Var5.j();
            TL_stories.StoryItem storyItem14 = l88Var5.a;
            l88Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.T0.d(null, lbb.a(r8bVar7.c), this.U0);
            this.E2 = false;
            this.D2 = false;
            this.C2 = false;
        } else {
            i = i7;
            z2 = z12;
            z3 = z13;
            z4 = z14;
            this.D1 = false;
            this.E1 = false;
            this.F1 = false;
            if (storyItem13 == null) {
                cfb cfbVar4 = this.t0;
                if (cfbVar4 != null) {
                    cfbVar4.o(true);
                    return;
                }
                return;
            }
            r8b s2 = this.C1.s(this.l1, storyItem13);
            if (s2 != null) {
                this.E1 = true;
                ml mlVar2 = this.O0;
                mlVar2.B0 = false;
                mlVar2.t1 = this.S0 != null ? (short) 0 : (short) 150;
                boolean z16 = s2.s;
                String str2 = s2.f;
                if (z16) {
                    r8bVar2 = s2;
                    mlVar2.Z(null, null, io5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    r8bVar2 = s2;
                    mlVar2.Z(null, null, io5.g(str2), s, null, 0L, null, null, 0);
                }
                l88 l88Var6 = this.y1;
                l88Var6.b = r8bVar2;
                l88Var6.j = null;
                l88Var6.i = null;
                l88Var6.a = null;
                l88Var6.d = false;
                l88Var6.e = l88Var6.j();
                TL_stories.StoryItem storyItem15 = l88Var6.a;
                l88Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.T0.d(null, lbb.a(r8bVar2.c), this.U0);
                this.y1.c = storyItem13;
                this.E2 = false;
                this.D2 = false;
                this.C2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z17 = messageMedia4 != null && y57.J4(messageMedia4.getDocument());
                storyItem13.dialogId = this.l1;
                ml mlVar3 = this.O0;
                mlVar3.B0 = z3;
                mlVar3.t1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.M2 = true;
                    ce7.s1(this.m2).O1().o(storyItem13.id, this.l1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z17 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z17) {
                            BitmapDrawable i8 = messageMedia6 != null ? ho5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (ho5.z().F(io5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.O0.Y(null, null, io5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.O0.Y(null, null, io5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? ho5.i(photo.sizes) : null;
                            ml mlVar4 = this.O0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                mlVar4.Z(io5.g(str4), s, io5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                mlVar4.Z(io5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        cfb cfbVar5 = this.t0;
                        Drawable t = ((cfbVar5.O0 != null || cfbVar5.N0) && (zebVar = cfbVar5.t0) != null && (imageReceiver = zebVar.c) != null && zebVar.o == storyItem13.id) ? imageReceiver.t() : null;
                        storyItem13.dialogId = this.l1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z17) {
                            TLRPC.PhotoSize v = tc4.v(1000, messageMedia7.getDocument().thumbs);
                            if (t == null) {
                                t = ho5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.O0.Y(null, null, io5.b(s8b.B(this.m2, storyItem13)), s.concat("_pframe"), io5.c(v, storyItem13.media.getDocument()), s, t, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.O0.f();
                            } else {
                                if (t == null) {
                                    t = ho5.i(arrayList);
                                }
                                TLRPC.PhotoSize v2 = tc4.v(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                tc4.v(800, photo2.sizes);
                                ml mlVar5 = this.O0;
                                io5 i10 = io5.i(v2, photo2);
                                z6 = z5;
                                mlVar5.Y(null, null, i10, s, null, null, t, 0L, null, storyItem13, 0);
                            }
                        }
                    }
                    z6 = z5;
                }
                storyItem13.dialogId = this.l1;
                this.T0.c(z ? null : storyItem13, this.U0);
                this.y1.k(storyItem13);
                boolean z18 = (this.M2 || (storyItem3 = this.y1.a) == null || (storyItem3 instanceof TL_stories.TL_storyItemDeleted) || (storyItem3 instanceof TL_stories.TL_storyItemSkipped)) ? false : true;
                this.E2 = z18;
                this.C2 = z18;
                if (z18) {
                    z18 = this.y1.a() && this.y1.a.isPublic;
                    this.C2 = z18;
                }
                if (z18) {
                    TL_stories.StoryItem storyItem16 = this.y1.a;
                    z18 = storyItem16.pinned || !i9b.w(this.m2, storyItem16);
                    this.C2 = z18;
                }
                this.D2 = z18;
                if (z18 && this.n1) {
                    TLRPC.Chat M0 = ce7.s1(this.m2).M0(Long.valueOf(-this.l1));
                    this.D2 = M0 != null && fd2.t0(M0);
                }
                if (this.E2) {
                    boolean z19 = this.n1;
                    int i11 = this.m2;
                    if (z19) {
                        TLRPC.Chat M02 = ce7.s1(i11).M0(Long.valueOf(-this.l1));
                        this.E2 = (M02 == null || fd2.K(M02, false) == null) ? false : true;
                    } else {
                        TLRPC.User X1 = ce7.s1(i11).X1(Long.valueOf(this.l1));
                        this.E2 = (X1 == null || cec.p(X1) == null || !this.y1.a.isPublic) ? false : true;
                    }
                }
                dr7.l0.c(new tq7(dr7.n(this.m2), this.l1, storyItem13.id, (byte) 1));
                storyItem4 = this.y1.a;
                if (storyItem4 != null && !z) {
                    this.t0.P0 = storyItem4.id;
                }
                this.t0.o0.A();
                this.I2 = true;
                if (!this.m1 || this.n1) {
                    i1(false);
                }
                l88 l88Var7 = this.y1;
                TL_stories.StoryItem storyItem17 = l88Var7.a;
                r8b r8bVar9 = l88Var7.b;
                boolean z20 = ((storyItem17 == null ? storyItem17.id : (r8bVar9 == null || (rabVar = r8bVar9.c) == null) ? 0 : rabVar.f) == (storyItem12 == null ? storyItem12.id : (r8bVar8 == null || (rabVar2 = r8bVar8.c) == null) ? 0 : rabVar2.f) && (r8bVar8 == null || storyItem17 == null || !TextUtils.equals(r8bVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z21 = (z20 || (this.E1 == z6 && this.D1 == z2 && this.F1 == z4)) ? false : true;
                cfbVar = this.t0;
                if (cfbVar != null && (ab6Var4 = cfbVar.B0) != null) {
                    i6 = this.z3;
                    groupCall = ab6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((r8bVar8 != null || (str = r8bVar8.e) == null || !str.equals(this.y1.c())) && (storyItem12 == null || (storyItem5 = this.y1.a) == null || storyItem12.id != storyItem5.id)) {
                            f78Var = this.L1;
                            if (f78Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(f78Var.getEditField().getText())) {
                                    cfb cfbVar6 = this.t0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.L1.getEditField().getText();
                                    cfbVar6.getClass();
                                    cfb.N(j2, storyItem12, text);
                                }
                                hu3 editField = this.L1.getEditField();
                                cfb cfbVar7 = this.t0;
                                long j3 = this.l1;
                                TL_stories.StoryItem storyItem18 = this.y1.a;
                                cfbVar7.getClass();
                                editField.setText(cfb.x(j3, storyItem18));
                                boolean z22 = this.y1.f;
                                f78 f78Var4 = this.L1;
                                if (z22) {
                                    f78Var4.G1(false, false, false);
                                } else {
                                    f78Var4.G1(true, true, false);
                                }
                            }
                            if (this.y1.f) {
                                F0();
                            }
                            this.U0.c();
                            this.G0 = 0L;
                            this.I0 = false;
                            r8bVar3 = this.y1.b;
                            if (r8bVar3 != null) {
                                o49 o49Var = this.Y0.d;
                                if (o49Var != null) {
                                    o49Var.e(false, r8bVar3.h);
                                }
                                this.Y0.a.invalidate();
                            } else if (!z21) {
                                this.Y0.h = 0.0f;
                            }
                            s78 s78Var = this.M0;
                            w21Var = w21.x;
                            if (w21Var != null && w21Var.h == s78Var) {
                                w21Var.b();
                            }
                            this.u0.J();
                            g0();
                            z7 = true;
                        }
                        if (!z7 || (r8bVar8 != null && this.y1.b == null)) {
                            this.Y0.setOnSubtitleClick(null);
                            this.z3 = 0;
                            R0(this.l1, false, this.y1.f);
                            r8bVar4 = this.y1.b;
                            if (r8bVar4 != null) {
                                charSequence2 = r8bVar4.J ? sc6.L0(2131750801) : i9b.u(this.Y0.c[0], this.E1);
                            } else {
                                boolean A0 = A0();
                                l88 l88Var8 = this.y1;
                                if (A0) {
                                    TL_stories.StoryItem storyItem19 = l88Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = sc6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = sc6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        cfb cfbVar8 = this.t0;
                                        if (cfbVar8 != null && (l8bVar = cfbVar8.O0) != null && (storyItem7 = this.y1.a) != null && l8bVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new fn2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.Y0.b(charSequence, z21);
                                    }
                                    jh5Var = this.p0;
                                    if (jh5Var != null) {
                                        jh5Var.f(false);
                                    }
                                    jh5Var2 = this.q0;
                                    if (jh5Var2 != null) {
                                        jh5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = l88Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.L0(2131748571));
                                        spannableStringBuilder.setSpan(new ia6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        cfb cfbVar9 = this.t0;
                                        if (cfbVar9 == null || (ab6Var = cfbVar9.B0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = ab6Var.s;
                                            i2 = 1;
                                            this.z3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) sc6.I(Math.max(i2, this.z3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = sc6.L0(2131752617);
                                    } else {
                                        b2 = 2;
                                        if (l88Var8.g() != null) {
                                            q9b g = this.y1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new fn2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                gc0 gc0Var = new gc0(15.0f, this.m2, this.Y0.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(gc0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.m2;
                                                if (longValue > 0) {
                                                    TLRPC.User X12 = ce7.s1(i12).X1(g.b);
                                                    gc0Var.e(X12);
                                                    spannableStringBuilder2.append((CharSequence) cec.r(X12));
                                                } else {
                                                    TLRPC.Chat M03 = ce7.s1(i12).M0(Long.valueOf(-g.b.longValue()));
                                                    gc0Var.b(M03);
                                                    if (M03 != null) {
                                                        spannableStringBuilder2.append((CharSequence) M03.title);
                                                    }
                                                }
                                            } else {
                                                String str5 = this.y1.a.fwd_from.from_name;
                                                if (str5 != null) {
                                                    spannableStringBuilder2.append((CharSequence) str5);
                                                }
                                            }
                                            this.Y0.setOnSubtitleClick(new vw5(this, g, (byte) 18));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            xp3 xp3Var = new xp3();
                                            xp3Var.b = gl.M(1.5f);
                                            xp3Var.c = 5.0f;
                                            spannableString4.setSpan(xp3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) sc6.P(this.y1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z21 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.o1 || (storyItem6 = this.y1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = sc6.X(this.y1.a.date);
                                                String str6 = X;
                                                if (this.y1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    xp3 xp3Var2 = new xp3();
                                                    xp3Var2.b = gl.M(1.5f);
                                                    xp3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(xp3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) sc6.L0(2131751167));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                gc0 gc0Var2 = new gc0(15.0f, this.m2, this.Y0.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(gc0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = fg3.n(this.y1.a.from_id);
                                                int i13 = this.m2;
                                                if (n > 0) {
                                                    TLRPC.User X13 = ce7.s1(i13).X1(Long.valueOf(n));
                                                    gc0Var2.e(X13);
                                                    spannableStringBuilder3.append((CharSequence) cec.r(X13));
                                                } else {
                                                    TLRPC.Chat M04 = ce7.s1(i13).M0(Long.valueOf(-n));
                                                    gc0Var2.b(M04);
                                                    if (M04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) M04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.Y0.setOnSubtitleClick(new ly(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                xp3 xp3Var3 = new xp3();
                                                xp3Var3.b = gl.M(1.5f);
                                                xp3Var3.c = 5.0f;
                                                spannableString6.setSpan(xp3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) sc6.P(this.y1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z21 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    jh5Var = this.p0;
                                    if (jh5Var != null) {
                                    }
                                    jh5Var2 = this.q0;
                                    if (jh5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            jh5Var = this.p0;
                            if (jh5Var != null) {
                            }
                            jh5Var2 = this.q0;
                            if (jh5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        l88 l88Var9 = this.y1;
                        storyItem8 = l88Var9.a;
                        if (storyItem12 == storyItem8 && r8bVar8 == l88Var9.b) {
                        }
                        this.y1.l();
                        l88Var = this.y1;
                        if ((!l88Var.g || storyItem12 != l88Var.a) && (i88Var = this.A1) != null) {
                            cfb cfbVar10 = ((teb) i88Var).d;
                            cfbVar10.Z0 = false;
                            cfbVar10.U();
                        }
                        l88 l88Var10 = this.y1;
                        z8 = (l88Var10.f || (cfbVar2 = this.t0) == null || (ab6Var3 = cfbVar2.B0) == null || !l88Var10.i(ab6Var3.j()) || !this.t0.B0.e()) ? false : true;
                        if (z8 != this.q1) {
                            this.q1 = z8;
                            if (z8) {
                                p0();
                            }
                            if (this.Q1 != null && (this.p1 || this.q1)) {
                                e1();
                            }
                            f78 f78Var5 = this.L1;
                            if (f78Var5 != null) {
                                f78Var5.setEnabled((!this.p1 || this.y1.f) && !this.q1);
                                this.L1.H2();
                            }
                            h0(true);
                        }
                        linearLayout = this.Q1;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(((!this.p1 || this.y1.f) && !this.q1) ? 8 : 0);
                        }
                        if (this.M2) {
                            t0();
                            q0();
                            this.K2.setVisibility(0);
                            this.L2.setVisibility(0);
                            this.E2 = false;
                            this.D2 = false;
                            this.C2 = false;
                            f78 f78Var6 = this.L1;
                            if (f78Var6 != null) {
                                f78Var6.setVisibility(8);
                            }
                            n78 n78Var = this.G1;
                            if (n78Var != null) {
                                n78Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.y0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat M05 = this.l1 < j ? ce7.s1(this.m2).M0(Long.valueOf(-this.l1)) : null;
                            if (this.y1.f) {
                                if (this.L1 == null) {
                                    l0();
                                }
                                k0();
                                o0();
                                n0();
                                b3 = 0;
                                this.L1.setVisibility(0);
                            } else {
                                if ((cec.C(this.l1) || A0()) && (f78Var2 = this.L1) != null) {
                                    f78Var2.setVisibility(8);
                                } else if (!this.m1 && ((!this.n1 || (this.o1 && (fd2.q(M05) || fd2.s0(M05)))) && (f78Var3 = this.L1) != null)) {
                                    b3 = 0;
                                    f78Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            f78 f78Var7 = this.L1;
                            if (f78Var7 != null) {
                                f78Var7.setOnSendButtonLongClick(this.y1.f ? new w68(this, b3) : null);
                                f78 f78Var8 = this.L1;
                                boolean z23 = this.y1.f;
                                v0(true);
                                f78Var8.U1(z23);
                                this.L1.b2(this.y1.f && !v0(true) && (this.f2 || this.L1.X0), true);
                            }
                            if (this.p1 && this.Q1 == null) {
                                p0();
                            }
                            if (this.Q1 != null) {
                                if (this.p1 || this.q1) {
                                    e1();
                                }
                                this.Q1.setVisibility(((!this.p1 || this.y1.f) && !this.q1) ? 8 : 0);
                            }
                            f78 f78Var9 = this.L1;
                            if (f78Var9 != null) {
                                f78Var9.setEnabled((!this.p1 || this.y1.f) && !this.q1);
                            }
                            n78 n78Var2 = this.G1;
                            if (n78Var2 != null) {
                                n78Var2.setVisibility((!this.m1 || this.y1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.K2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (cec.C(this.l1)) {
                                q0();
                                this.L2.setVisibility(0);
                            } else {
                                wb wbVar = this.L2;
                                if (wbVar != null) {
                                    wbVar.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.y0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(A0() ? 8 : 0);
                            }
                        }
                        yz1Var = this.M1;
                        if (yz1Var != null) {
                            f78 f78Var10 = this.L1;
                            yz1Var.setVisibility((f78Var10 == null || f78Var10.getVisibility() != 0 || this.y1.f) ? 8 : 0);
                        }
                        mn2Var = this.H1;
                        if (mn2Var != null) {
                            mn2Var.setVisibility((this.M2 || !this.y1.f) ? 8 : 0);
                            this.H1.a(this.v0.g0, false);
                            this.H1.setCount(this.v0.getUnreadMessagesCount());
                        }
                        dl7Var = this.K1;
                        if (dl7Var != null) {
                            if (!this.M2) {
                                l88 l88Var11 = this.y1;
                                if (l88Var11.f && (ab6Var2 = ab6.N) != null && l88Var11.i(ab6Var2.j())) {
                                    i5 = 0;
                                    dl7Var.setVisibility(i5);
                                    dl7 dl7Var2 = this.K1;
                                    ab6 ab6Var5 = ab6.N;
                                    dl7Var2.b(ab6Var5 == null && ab6Var5.r(), true);
                                    dl7 dl7Var3 = this.K1;
                                    ab6 ab6Var6 = ab6.N;
                                    dl7Var3.a(ab6Var6 != null || ab6Var6.G, true);
                                }
                            }
                            i5 = 8;
                            dl7Var.setVisibility(i5);
                            dl7 dl7Var22 = this.K1;
                            ab6 ab6Var52 = ab6.N;
                            dl7Var22.b(ab6Var52 == null && ab6Var52.r(), true);
                            dl7 dl7Var32 = this.K1;
                            ab6 ab6Var62 = ab6.N;
                            dl7Var32.a(ab6Var62 != null || ab6Var62.G, true);
                        }
                        if (this.J1 != null) {
                            this.I1.setVisibility((this.M2 || !this.y1.f) ? 8 : 0);
                            this.J1.setVisibility((this.M2 || !this.y1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.J1.getLayoutParams();
                            dl7 dl7Var4 = this.K1;
                            int M = gl.M((dl7Var4 == null || dl7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.J1.setLayoutParams(layoutParams);
                            }
                        }
                        l88Var2 = this.y1;
                        if (!l88Var2.f || ((l88Var2.h == null && l88Var2.g() == null && this.y1.e() == null) || this.M2)) {
                            if (this.u1) {
                                cfb cfbVar11 = ((teb) this.A1).d;
                                cfbVar11.L0 = false;
                                cfbVar11.U();
                                i88 i88Var2 = this.A1;
                                this.T2 = false;
                                ((teb) i88Var2).e();
                            }
                            this.u0.setVisibility(8);
                        } else {
                            u9b u9bVar = this.u0.b0;
                            l88 l88Var12 = this.y1;
                            CharSequence charSequence3 = l88Var12.h;
                            q9b g2 = l88Var12.g();
                            q9b e = this.y1.e();
                            if (this.t0.Z0) {
                                l88 l88Var13 = this.y1;
                                if (!l88Var13.g && (storyItem11 = l88Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    u9bVar.b(charSequence3, g2, e, z11, storyItem12 != this.y1.a);
                                    this.u0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            u9bVar.b(charSequence3, g2, e, z11, storyItem12 != this.y1.a);
                            this.u0.setVisibility(0);
                        }
                        storyItem9 = this.y1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.v0.q(this.l1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.v0.p(false, false);
                                    this.u3 = j;
                                    f78 f78Var11 = this.L1;
                                    if (f78Var11 != null) {
                                        f78Var11.P(true);
                                        this.L1.K2();
                                        h0(true);
                                    }
                                }
                                this.v0.setVisibility(0);
                                this.M0.invalidate();
                                if (this.A1 != null && C0()) {
                                    ((teb) this.A1).a(this.t1, this.l1);
                                }
                                z9 = this.n1;
                                ImageView imageView3 = this.x0;
                                boolean z24 = this.C2;
                                if (z9) {
                                    if (z24 && !this.y1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    n78 n78Var3 = this.z0;
                                    if (n78Var3 != null) {
                                        n78Var3.setVisibility(8);
                                    }
                                    this.n0.setVisibility((this.m1 || this.y1.f) ? 8 : 0);
                                    this.n0.getLayoutParams().width = gl.M(40.0f);
                                } else {
                                    if (z24 && !this.y1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    n78 n78Var4 = this.z0;
                                    if (n78Var4 != null) {
                                        n78Var4.setVisibility((!this.D2 || this.y1.f) ? 8 : 0);
                                    }
                                    this.n0.setVisibility((this.F1 || this.y1.f) ? 8 : 0);
                                }
                                this.n0.requestLayout();
                                this.t0.e1.append(this.l1, i);
                                if (this.u1) {
                                    L0(0L);
                                    d1();
                                    this.O0.b();
                                }
                                this.v0.setLivePlayer(this.t0.B0);
                                this.v1 = 0;
                                if (this.t0.O0 != null && (storyItem10 = this.y1.a) != null) {
                                    int i14 = storyItem10.id;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < this.t0.O0.i.size()) {
                                            y57 y57Var = (y57) this.t0.O0.i.get(i4);
                                            if (y57Var != null && y57Var.e1() == i14) {
                                                this.v1 = i4;
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                int i15 = this.t1;
                                this.w1 = i15;
                                int i16 = this.k1;
                                this.x1 = i16;
                                if (this.t0.R0) {
                                    this.w1 = (i16 - 1) - i15;
                                }
                                z10 = this.y1.e;
                                b6 b6Var = this.i0;
                                if (z10) {
                                    b6Var.setVisibility(8);
                                } else {
                                    b6Var.setVisibility(0);
                                    this.O2 = this.y1.h() ? 1.0f : 0.5f;
                                    boolean h = this.y1.h();
                                    m49 m49Var = this.j0;
                                    if (h) {
                                        m49Var.setVisibility(0);
                                        this.k0.setVisibility(8);
                                        b6 b6Var2 = this.i0;
                                        this.t0.getClass();
                                        b6Var2.setContentDescription(sc6.L0(!cfb.D1 ? 2131748060 : 2131743496));
                                    } else {
                                        m49Var.setVisibility(8);
                                        this.k0.setVisibility(0);
                                        this.i0.setContentDescription(sc6.L0(2131747874));
                                    }
                                    this.i0.setAlpha((1.0f - this.N3) * this.O2);
                                }
                                l88 l88Var14 = this.y1;
                                r8bVar5 = l88Var14.b;
                                if (r8bVar5 == null) {
                                    this.m0.a(this.m1, r8bVar5, z20 && this.L3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = l88Var14.a;
                                    pcb pcbVar = this.m0;
                                    boolean z25 = this.m1;
                                    if (storyItem21 != null) {
                                        pcbVar.b(z25, storyItem21, z20 && this.L3);
                                    } else {
                                        pcbVar.b(z25, null, z20 && this.L3);
                                    }
                                }
                                this.L3 = false;
                                this.m0.setTranslationX(this.i0.getVisibility() != 0 ? -gl.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.a3 = false;
                                    TL_stories.StoryItem storyItem22 = this.y1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.o0.setReaction(null);
                                    } else {
                                        this.o0.setReaction(e79.d(reaction));
                                    }
                                }
                                r8bVar6 = this.y1.b;
                                if (r8bVar6 == null && r8bVar6.J) {
                                    m0();
                                    this.T1.set(this.y1.b.c.x);
                                    this.T1.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.U1;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.U1 = null;
                                    }
                                    sab sabVar = this.T1;
                                    if (z20) {
                                        ViewPropertyAnimator interpolator = sabVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(t43.h);
                                        this.U1 = interpolator;
                                        interpolator.start();
                                    } else {
                                        sabVar.setAlpha(1.0f);
                                    }
                                } else if (this.T1 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.U1;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.U1 = null;
                                    }
                                    if (z20 && this.T1.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.T1.animate().alpha(0.0f).setDuration(180L).setInterpolator(t43.h).withEndAction(new t68(this, b2));
                                        this.U1 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.T1.setAlpha(0.0f);
                                        this.T1.setVisibility(8);
                                    }
                                }
                                k88 k88Var = this.h1;
                                this.t0.getClass();
                                k88Var.a(cfb.D1, false);
                                if (this.u1 && this.y1.a != null) {
                                    yc4.b("StoryViewer displayed story dialogId=" + this.l1 + " storyId=" + this.y1.a.id + " " + this.y1.d());
                                }
                                if (this.m1) {
                                    k6a.d(this.m2, this.l1, this.y1.a);
                                }
                                ff0 ff0Var = this.Y0.b;
                                l8b l8bVar3 = this.t0.O0;
                                ff0Var.setPadding(0, 0, (l8bVar3 != null || l8bVar3.g() == this.x1) ? 0 : gl.M(56.0f), 0);
                                ce7.s1(this.m2).j4.k(this.y1.a);
                                if (!z && !this.m1 && this.j3 == null && !kha.S && kha.T) {
                                    t68 t68Var = new t68(this, (byte) 3);
                                    this.j3 = t68Var;
                                    gl.e3(t68Var, 500L);
                                }
                                jh5Var3 = this.q0;
                                if ((jh5Var3 != null || !jh5Var3.W) && this.y1.h()) {
                                    this.t0.getClass();
                                    if (cfb.D1) {
                                        i3 = 0;
                                        if (ce7.e1().getInt("taptostorysoundhint", 0) < 2) {
                                            gl.r(this.A3);
                                            gl.e3(this.A3, 250L);
                                        }
                                        imageView = this.g0;
                                        if (imageView != null) {
                                            imageView.setVisibility((!A0() || B0() || ((l88Var3 = this.y1) != null && l88Var3.e)) ? i3 : 8);
                                        }
                                        imageView2 = this.h0;
                                        if (imageView2 != null) {
                                            imageView2.setVisibility((!this.y1.f || this.m0.f) ? 8 : i3);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                i3 = 0;
                                imageView = this.g0;
                                if (imageView != null) {
                                }
                                imageView2 = this.h0;
                                if (imageView2 != null) {
                                }
                            }
                        }
                        this.v0.q(this.l1, null);
                        this.v0.setVisibility(8);
                        this.M0.invalidate();
                        if (this.A1 != null) {
                            ((teb) this.A1).a(this.t1, this.l1);
                        }
                        z9 = this.n1;
                        ImageView imageView32 = this.x0;
                        boolean z242 = this.C2;
                        if (z9) {
                        }
                        this.n0.requestLayout();
                        this.t0.e1.append(this.l1, i);
                        if (this.u1) {
                        }
                        this.v0.setLivePlayer(this.t0.B0);
                        this.v1 = 0;
                        if (this.t0.O0 != null) {
                            int i142 = storyItem10.id;
                            i4 = 0;
                            while (true) {
                                if (i4 < this.t0.O0.i.size()) {
                                }
                                i4++;
                            }
                        }
                        int i152 = this.t1;
                        this.w1 = i152;
                        int i162 = this.k1;
                        this.x1 = i162;
                        if (this.t0.R0) {
                        }
                        z10 = this.y1.e;
                        b6 b6Var3 = this.i0;
                        if (z10) {
                        }
                        l88 l88Var142 = this.y1;
                        r8bVar5 = l88Var142.b;
                        if (r8bVar5 == null) {
                        }
                        this.L3 = false;
                        this.m0.setTranslationX(this.i0.getVisibility() != 0 ? -gl.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        r8bVar6 = this.y1.b;
                        if (r8bVar6 == null) {
                        }
                        if (this.T1 != null) {
                        }
                        k88 k88Var2 = this.h1;
                        this.t0.getClass();
                        k88Var2.a(cfb.D1, false);
                        if (this.u1) {
                            yc4.b("StoryViewer displayed story dialogId=" + this.l1 + " storyId=" + this.y1.a.id + " " + this.y1.d());
                        }
                        if (this.m1) {
                        }
                        ff0 ff0Var2 = this.Y0.b;
                        l8b l8bVar32 = this.t0.O0;
                        ff0Var2.setPadding(0, 0, (l8bVar32 != null || l8bVar32.g() == this.x1) ? 0 : gl.M(56.0f), 0);
                        ce7.s1(this.m2).j4.k(this.y1.a);
                        if (!z) {
                            t68 t68Var2 = new t68(this, (byte) 3);
                            this.j3 = t68Var2;
                            gl.e3(t68Var2, 500L);
                        }
                        jh5Var3 = this.q0;
                        if (jh5Var3 != null) {
                        }
                        this.t0.getClass();
                        if (cfb.D1) {
                        }
                        i3 = 0;
                        imageView = this.g0;
                        if (imageView != null) {
                        }
                        imageView2 = this.h0;
                        if (imageView2 != null) {
                        }
                    }
                }
                z7 = false;
                if (r8bVar8 != null) {
                }
                f78Var = this.L1;
                if (f78Var != null) {
                }
                if (this.y1.f) {
                }
                this.U0.c();
                this.G0 = 0L;
                this.I0 = false;
                r8bVar3 = this.y1.b;
                if (r8bVar3 != null) {
                }
                s78 s78Var2 = this.M0;
                w21Var = w21.x;
                if (w21Var != null) {
                    w21Var.b();
                }
                this.u0.J();
                g0();
                z7 = true;
                if (z7) {
                }
                this.Y0.setOnSubtitleClick(null);
                this.z3 = 0;
                R0(this.l1, false, this.y1.f);
                r8bVar4 = this.y1.b;
                if (r8bVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                jh5Var = this.p0;
                if (jh5Var != null) {
                }
                jh5Var2 = this.q0;
                if (jh5Var2 != null) {
                }
                l88 l88Var92 = this.y1;
                storyItem8 = l88Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.y1.l();
                l88Var = this.y1;
                if (!l88Var.g) {
                }
                cfb cfbVar102 = ((teb) i88Var).d;
                cfbVar102.Z0 = false;
                cfbVar102.U();
                l88 l88Var102 = this.y1;
                if (l88Var102.f) {
                }
                if (z8 != this.q1) {
                }
                linearLayout = this.Q1;
                if (linearLayout != null) {
                }
                if (this.M2) {
                }
                yz1Var = this.M1;
                if (yz1Var != null) {
                }
                mn2Var = this.H1;
                if (mn2Var != null) {
                }
                dl7Var = this.K1;
                if (dl7Var != null) {
                }
                if (this.J1 != null) {
                }
                l88Var2 = this.y1;
                if (l88Var2.f) {
                }
                if (this.u1) {
                }
                this.u0.setVisibility(8);
                storyItem9 = this.y1.a;
                if (storyItem9 != null) {
                }
                this.v0.q(this.l1, null);
                this.v0.setVisibility(8);
                this.M0.invalidate();
                if (this.A1 != null) {
                }
                z9 = this.n1;
                ImageView imageView322 = this.x0;
                boolean z2422 = this.C2;
                if (z9) {
                }
                this.n0.requestLayout();
                this.t0.e1.append(this.l1, i);
                if (this.u1) {
                }
                this.v0.setLivePlayer(this.t0.B0);
                this.v1 = 0;
                if (this.t0.O0 != null) {
                }
                int i1522 = this.t1;
                this.w1 = i1522;
                int i1622 = this.k1;
                this.x1 = i1622;
                if (this.t0.R0) {
                }
                z10 = this.y1.e;
                b6 b6Var32 = this.i0;
                if (z10) {
                }
                l88 l88Var1422 = this.y1;
                r8bVar5 = l88Var1422.b;
                if (r8bVar5 == null) {
                }
                this.L3 = false;
                this.m0.setTranslationX(this.i0.getVisibility() != 0 ? -gl.M(44.0f) : 0.0f);
                if (z7) {
                }
                r8bVar6 = this.y1.b;
                if (r8bVar6 == null) {
                }
                if (this.T1 != null) {
                }
                k88 k88Var22 = this.h1;
                this.t0.getClass();
                k88Var22.a(cfb.D1, false);
                if (this.u1) {
                }
                if (this.m1) {
                }
                ff0 ff0Var22 = this.Y0.b;
                l8b l8bVar322 = this.t0.O0;
                ff0Var22.setPadding(0, 0, (l8bVar322 != null || l8bVar322.g() == this.x1) ? 0 : gl.M(56.0f), 0);
                ce7.s1(this.m2).j4.k(this.y1.a);
                if (!z) {
                }
                jh5Var3 = this.q0;
                if (jh5Var3 != null) {
                }
                this.t0.getClass();
                if (cfb.D1) {
                }
                i3 = 0;
                imageView = this.g0;
                if (imageView != null) {
                }
                imageView2 = this.h0;
                if (imageView2 != null) {
                }
            }
        }
        z6 = z3;
        storyItem4 = this.y1.a;
        if (storyItem4 != null) {
            this.t0.P0 = storyItem4.id;
        }
        this.t0.o0.A();
        this.I2 = true;
        if (!this.m1) {
        }
        i1(false);
        l88 l88Var72 = this.y1;
        TL_stories.StoryItem storyItem172 = l88Var72.a;
        r8b r8bVar92 = l88Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (r8bVar92 == null || (rabVar = r8bVar92.c) == null) ? 0 : rabVar.f) == (storyItem12 == null ? storyItem12.id : (r8bVar8 == null || (rabVar2 = r8bVar8.c) == null) ? 0 : rabVar2.f)) {
        }
        if (z20) {
        }
        cfbVar = this.t0;
        if (cfbVar != null) {
            i6 = this.z3;
            groupCall = ab6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (r8bVar8 != null) {
        }
        f78Var = this.L1;
        if (f78Var != null) {
        }
        if (this.y1.f) {
        }
        this.U0.c();
        this.G0 = 0L;
        this.I0 = false;
        r8bVar3 = this.y1.b;
        if (r8bVar3 != null) {
        }
        s78 s78Var22 = this.M0;
        w21Var = w21.x;
        if (w21Var != null) {
        }
        this.u0.J();
        g0();
        z7 = true;
        if (z7) {
        }
        this.Y0.setOnSubtitleClick(null);
        this.z3 = 0;
        R0(this.l1, false, this.y1.f);
        r8bVar4 = this.y1.b;
        if (r8bVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        jh5Var = this.p0;
        if (jh5Var != null) {
        }
        jh5Var2 = this.q0;
        if (jh5Var2 != null) {
        }
        l88 l88Var922 = this.y1;
        storyItem8 = l88Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.y1.l();
        l88Var = this.y1;
        if (!l88Var.g) {
        }
        cfb cfbVar1022 = ((teb) i88Var).d;
        cfbVar1022.Z0 = false;
        cfbVar1022.U();
        l88 l88Var1022 = this.y1;
        if (l88Var1022.f) {
        }
        if (z8 != this.q1) {
        }
        linearLayout = this.Q1;
        if (linearLayout != null) {
        }
        if (this.M2) {
        }
        yz1Var = this.M1;
        if (yz1Var != null) {
        }
        mn2Var = this.H1;
        if (mn2Var != null) {
        }
        dl7Var = this.K1;
        if (dl7Var != null) {
        }
        if (this.J1 != null) {
        }
        l88Var2 = this.y1;
        if (l88Var2.f) {
        }
        if (this.u1) {
        }
        this.u0.setVisibility(8);
        storyItem9 = this.y1.a;
        if (storyItem9 != null) {
        }
        this.v0.q(this.l1, null);
        this.v0.setVisibility(8);
        this.M0.invalidate();
        if (this.A1 != null) {
        }
        z9 = this.n1;
        ImageView imageView3222 = this.x0;
        boolean z24222 = this.C2;
        if (z9) {
        }
        this.n0.requestLayout();
        this.t0.e1.append(this.l1, i);
        if (this.u1) {
        }
        this.v0.setLivePlayer(this.t0.B0);
        this.v1 = 0;
        if (this.t0.O0 != null) {
        }
        int i15222 = this.t1;
        this.w1 = i15222;
        int i16222 = this.k1;
        this.x1 = i16222;
        if (this.t0.R0) {
        }
        z10 = this.y1.e;
        b6 b6Var322 = this.i0;
        if (z10) {
        }
        l88 l88Var14222 = this.y1;
        r8bVar5 = l88Var14222.b;
        if (r8bVar5 == null) {
        }
        this.L3 = false;
        this.m0.setTranslationX(this.i0.getVisibility() != 0 ? -gl.M(44.0f) : 0.0f);
        if (z7) {
        }
        r8bVar6 = this.y1.b;
        if (r8bVar6 == null) {
        }
        if (this.T1 != null) {
        }
        k88 k88Var222 = this.h1;
        this.t0.getClass();
        k88Var222.a(cfb.D1, false);
        if (this.u1) {
        }
        if (this.m1) {
        }
        ff0 ff0Var222 = this.Y0.b;
        l8b l8bVar3222 = this.t0.O0;
        ff0Var222.setPadding(0, 0, (l8bVar3222 != null || l8bVar3222.g() == this.x1) ? 0 : gl.M(56.0f), 0);
        ce7.s1(this.m2).j4.k(this.y1.a);
        if (!z) {
        }
        jh5Var3 = this.q0;
        if (jh5Var3 != null) {
        }
        this.t0.getClass();
        if (cfb.D1) {
        }
        i3 = 0;
        imageView = this.g0;
        if (imageView != null) {
        }
        imageView2 = this.h0;
        if (imageView2 != null) {
        }
    }

    public final void d0(Runnable runnable) {
        if (ce7.s1(this.m2).x2()) {
            i5.b(this.m2);
            return;
        }
        int i = kha.b0;
        if (i <= 0 || !this.U2) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        kha.b0 = i2;
        kha.Q(i2);
        hd hdVar = new hd(0, this.l0, getContext());
        hdVar.setTitle(sc6.M0(2131744534, null));
        hdVar.m(sc6.M0(2131744535, null));
        String M0 = sc6.M0(2131746464, null);
        sd sdVar = new sd(runnable, (byte) 15);
        hdVar.m0 = M0;
        hdVar.n0 = sdVar;
        String M02 = sc6.M0(2131752562, null);
        gw7 gw7Var = new gw7((byte) 18);
        hdVar.o0 = M02;
        hdVar.p0 = gw7Var;
        hdVar.show();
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
        int max = (int) (Math.max(gl.c1().x, gl.c1().y) / gl.p);
        String m = me4.m(max, max, "_");
        ArrayList arrayList11 = this.B3;
        arrayList11.clear();
        ArrayList arrayList12 = this.C3;
        arrayList12.clear();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.R0;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((x59) arrayList.get(i6)).b(false);
            i6++;
        }
        arrayList.clear();
        int i7 = 0;
        while (i7 < 2) {
            int i8 = this.t1;
            if (i7 == 0) {
                i = i8 - 1;
                imageReceiver = this.P0;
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
                ArrayList arrayList14 = this.g1;
                isEmpty = arrayList14.isEmpty();
                arrayList2 = this.f1;
                if (isEmpty && i >= arrayList2.size()) {
                    Q0((r8b) arrayList14.get(i - arrayList2.size()), imageReceiver, m);
                } else if (!arrayList2.isEmpty()) {
                    if (i < 0) {
                        i = i5;
                    }
                    if (i >= arrayList2.size()) {
                        i = arrayList2.size() - 1;
                    }
                    TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList2.get(i);
                    long j = this.l1;
                    storyItem3.dialogId = j;
                    r8b s = this.C1.s(j, storyItem3);
                    if (s != null) {
                        Q0(s, imageReceiver, m);
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        i4 = i5;
                        arrayList5 = arrayList;
                        i2 = i7;
                        str = null;
                        storyItem = storyItem3;
                    } else {
                        TLRPC.MessageMedia messageMedia = storyItem3.media;
                        int i10 = (messageMedia == null || !y57.J4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.Y(io5.g(str4), m.concat("_pframe"), io5.g(storyItem3.firstFramePath), m, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = m;
                                imageReceiver.Z(io5.g(str4), str5, null, null, null, 0L, null, null, 0);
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
                                TLRPC.PhotoSize x = tc4.x(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                io5 b = io5.b(s8b.B(this.m2, storyItem3));
                                String concat = m.concat("_pframe");
                                io5 c = io5.c(x, storyItem3.media.getDocument());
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
                                    TLRPC.PhotoSize x2 = tc4.x(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    tc4.v(800, photo.sizes);
                                    imageReceiver2.Y(null, null, io5.i(x2, photo), m, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !y57.J4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = s8b.B(this.m2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = tc4.H(this.m2).G(storyItem);
                        }
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("?account=");
                            sb2.append(this.m2);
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
                            sb2.append(URLEncoder.encode(tc4.C(B), "UTF-8"));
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
                            arrayList7.add(Uri.parse("tg://" + tc4.s(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (zq3.d()) {
                                            tc4.H(this.m2).Y(B, storyItem, 1, 1);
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
                                x59 x59Var = new x59(this);
                                x59Var.e(e79.d(tL_mediaAreaSuggestedReaction.reaction));
                                x59Var.b(this.K0);
                                arrayList10 = arrayList5;
                                arrayList10.add(x59Var);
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
                ImageReceiver imageReceiver3 = this.Q0;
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
                    ArrayList arrayList142 = this.g1;
                    isEmpty = arrayList142.isEmpty();
                    arrayList2 = this.f1;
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
        teb tebVar = (teb) this.A1;
        cfb cfbVar = tebVar.d;
        if (kha.j() && kha.b()) {
            boolean z2 = cfbVar.H0;
            ArrayList arrayList17 = cfbVar.M0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((bfb) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                bfb bfbVar = new bfb(cfbVar, cfbVar.D0, cfbVar.C0);
                bfbVar.setOnSeekUpdate(new pbb((Object) tebVar, (Object) bfbVar, (byte) 5));
                bfbVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                bfbVar.document = document;
                if (document != null) {
                    de4.J.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = de4.I;
                }
                bfbVar.preparePlayer(uri, cfb.D1, cfb.B1);
                arrayList17.add(bfbVar);
                if (arrayList17.size() > 2) {
                    ((bfb) arrayList17.remove(i13)).release(null);
                }
            }
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ab6 ab6Var;
        int i3 = ep7.y5;
        cfb cfbVar = this.t0;
        boolean z = false;
        if (i == i3 || (i == ep7.A5 && cfbVar.O0 == objArr[0])) {
            i88 i88Var = this.A1;
            if (i88Var == null || !((teb) i88Var).d.H0) {
                if (this.u1) {
                    h1();
                    if (this.k1 == 0) {
                        if (this.o2) {
                            return;
                        }
                        this.o2 = true;
                        ((teb) this.A1).j();
                        return;
                    }
                    int i4 = this.t1;
                    ArrayList arrayList = this.f1;
                    int size = arrayList.size();
                    ArrayList arrayList2 = this.g1;
                    if (i4 >= arrayList2.size() + size) {
                        this.t1 = (arrayList2.size() + arrayList.size()) - 1;
                    }
                    c1(false);
                    if (this.m1 || this.n1) {
                        i1(true);
                    }
                }
                TL_stories.PeerStories peerStories = cfbVar.Q0;
                if (peerStories != null) {
                    this.C1.U(peerStories, true);
                } else {
                    long j = this.l1;
                    if (j != 0) {
                        s8b s8bVar = this.C1;
                        TL_stories.PeerStories x = s8bVar.x(j);
                        if (x == null) {
                            x = s8bVar.y(j);
                            z = true;
                        }
                        s8bVar.U(x, z);
                    }
                }
                a8 a8Var = this.c1;
                if (a8Var != null) {
                    a8Var.animate().alpha((this.C1.L(this.l1) && this.y1.e && !kha.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ep7.o3) {
            c1(false);
            return;
        }
        if (i == ep7.l4) {
            this.u0.b0.invalidate();
            return;
        }
        if (i == ep7.G5) {
            h0(true);
            return;
        }
        if (i == ep7.d3) {
            wx n = ce7.s1(this.m2).O1().n();
            if (n == null || !n.a(this.m2, 1) || this.A1 == null) {
                return;
            }
            qu0 qu0Var = new qu0(this, (byte) 9);
            Context X = gl.X(getContext());
            if (X == null) {
                X = LaunchActivity.H1;
            }
            ((teb) this.A1).h(new o56(n.b(), this.m2, null, X, qu0Var));
            return;
        }
        if (i == ep7.k3) {
            TL_account.RequirementToContact P2 = ce7.s1(this.m2).P2(this.l1);
            boolean z2 = this.l1 >= 0 && !pdc.h(this.m2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            if (this.p1 == z2 && this.r1 == fg3.j(P2)) {
                return;
            }
            this.p1 = z2;
            this.r1 = fg3.j(P2);
            c1(false);
            h0(true);
            return;
        }
        if (i == ep7.T) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.l1 == (-((TLRPC.ChatFull) obj).id)) {
                c1(false);
                return;
            }
            return;
        }
        if (i != ep7.G2) {
            if (i == ep7.E && ((Boolean) objArr[2]).booleanValue()) {
                F0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (cfbVar == null || (ab6Var = cfbVar.B0) == null || ab6Var.j() != longValue) {
            return;
        }
        c1(false);
        f78 f78Var = this.L1;
        if (f78Var != null) {
            f78Var.P(true);
            this.L1.I2(true);
            h0(true);
        }
        a78 a78Var = this.v0;
        if (a78Var != null) {
            ab6 ab6Var2 = a78Var.Q;
            if (a78Var.I != (ab6Var2 != null ? ab6Var2.m() : 0L)) {
                a78Var.e.O(true);
            }
        }
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        uw1 uw1Var;
        Canvas canvas2;
        gn gnVar;
        gn gnVar2;
        j1();
        if (this.n1 && (gnVar2 = this.A0) != null) {
            gnVar2.setBounds(0, 0, getMeasuredWidth(), gl.M(40.0f));
        }
        if (this.n1 && (gnVar = this.B0) != null) {
            gnVar.setBounds(0, 0, getMeasuredWidth(), gl.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.e3;
        LinearLayout linearLayout = this.y0;
        n78 n78Var = this.n0;
        if (z) {
            float measuredWidth = (n78Var.getMeasuredWidth() / 2.0f) + n78Var.getX() + linearLayout.getX();
            float measuredHeight = (n78Var.getMeasuredHeight() / 2.0f) + n78Var.getY() + linearLayout.getY();
            int M = gl.M(24.0f);
            float f = M / 2.0f;
            float S1 = gl.S1(this.g3, measuredWidth - f, t43.g.getInterpolation(this.f3));
            float S12 = gl.S1(this.h3, measuredHeight - f, this.f3);
            int V1 = gl.V1(this.f3, this.i3, M);
            if (this.Z2) {
                vl vlVar = this.Y2;
                if (vlVar != null) {
                    float f2 = V1;
                    vlVar.setBounds((int) S1, (int) S12, (int) (S1 + f2), (int) (S12 + f2));
                    this.Y2.draw(canvas);
                }
            } else {
                float f3 = V1;
                ImageReceiver imageReceiver = this.X2;
                imageReceiver.i0(S1, S12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.a3) {
            float measuredWidth2 = (n78Var.getMeasuredWidth() / 2.0f) + n78Var.getX() + linearLayout.getX();
            float measuredHeight2 = (n78Var.getMeasuredHeight() / 2.0f) + n78Var.getY() + linearLayout.getY();
            int M2 = gl.M(120.0f);
            if (this.Z2) {
                xl xlVar = this.W2;
                if (xlVar != null) {
                    float f4 = M2 / 2.0f;
                    xlVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
                    this.W2.b(canvas);
                    if (this.W2.c()) {
                        this.W2.d(this);
                        this.W2 = null;
                        this.a3 = false;
                    }
                } else {
                    this.a3 = false;
                }
            } else {
                float f5 = M2;
                float f6 = f5 / 2.0f;
                float f7 = measuredWidth2 - f6;
                float f8 = measuredHeight2 - f6;
                ImageReceiver imageReceiver2 = this.V2;
                imageReceiver2.i0(f7, f8, f5, f5);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().v()) {
                    this.a3 = false;
                }
            }
        }
        f78 f78Var = this.L1;
        if (f78Var != null) {
            uw1 uw1Var2 = f78Var.n2;
            uw1 uw1Var3 = f78Var.o2;
            if (f78Var.getAlpha() == 0.0f || (uw1Var = f78Var.f1) == null || uw1Var.getParent() == null || f78Var.f1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(f78Var.f1.getX() + uw1Var2.getX() + uw1Var3.getX() + f78Var.getX(), f78Var.f1.getY() + uw1Var2.getY() + uw1Var3.getY() + f78Var.getY());
            if (f78Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, f78Var.getMeasuredWidth(), f78Var.getMeasuredHeight(), (int) (f78Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            f78Var.f1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        o05 o05Var;
        float M;
        if (view == this.N2) {
            canvas.save();
            canvas.clipRect(0.0f, this.N2.getY(), getMeasuredWidth(), this.N2.getY() + this.N2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        f78 f78Var = this.L1;
        Paint paint = this.X1;
        n78 n78Var = this.n0;
        k88 k88Var = this.h1;
        if (view == f78Var) {
            float f = this.a2;
            l88 l88Var = this.y1;
            if (f > 0.0f && !l88Var.f) {
                k88Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), k88Var.l);
            }
            RectF rectF = k88Var.h;
            RectF rectF2 = k88Var.i;
            RectF rectF3 = k88Var.j;
            rectF.set(this.L1.getX(), this.L1.getY() + this.L1.getAnimatedTop() + gl.M(1.33f), this.L1.getX() + this.L1.getMeasuredWidth(), this.L1.getY() + this.L1.getMeasuredHeight());
            float M2 = gl.M(40.0f);
            if (l88Var.f) {
                M = gl.M(46.0f);
                M2 = gl.M(46.0f);
                dl7 dl7Var = this.K1;
                if (dl7Var != null && dl7Var.getVisibility() == 0) {
                    M2 += gl.M(46.0f);
                }
            } else {
                if (this.C2) {
                    M2 += gl.M(46.0f);
                }
                if (this.D2 && this.n1) {
                    M2 += gl.M(46.0f);
                }
                if (n78Var != null && n78Var.getVisibility() == 0) {
                    M2 = (M2 - gl.M(40.0f)) + n78Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(gl.M(10.0f) + M, ((this.L1.getY() + this.L1.getMeasuredHeight()) - gl.M(5.0f)) - gl.M(38.0f), (getMeasuredWidth() - gl.M(10.0f)) - M2, (this.L1.getY() + this.L1.getMeasuredHeight()) - gl.M(5.0f));
            this.L1.setTranslationX((1.0f - this.a2) * M);
            this.L1.getEditField().setTranslationY(me4.A(1.0f, this.a2, -gl.M(2.0f), this.L1.getMeasuredHeight() > gl.M(50.0f) ? ((1.0f - this.a2) * (this.L1.getMeasuredHeight() - gl.M(50.0f))) + 0.0f : 0.0f));
            float M3 = gl.M(50.0f) / 2.0f;
            gl.W1(this.a2, rectF2, k88Var.h, rectF3);
            jl0 jl0Var = this.V1;
            if (jl0Var != null) {
                jl0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                jl0Var.s(M3);
                jl0Var.setAlpha((int) ((1.0f - this.N3) * (1.0f - this.b2) * 255.0f * getHideInterfaceAlpha()));
                jl0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.a2 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else {
            if (f78Var != null && f78Var.V0(view)) {
                float M4 = gl.M(30.0f);
                RectF rectF4 = k88Var.k;
                RectF rectF5 = k88Var.k;
                rectF4.set(0.0f, view.getY() + gl.M(1.0f), getWidth(), gl.M(20.0f) + getHeight());
                this.K3.rewind();
                this.K3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.K3);
                jl0 jl0Var2 = this.W1;
                if (jl0Var2 != null) {
                    jl0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    jl0Var2.t(M4, M4, M4, M4);
                    jl0Var2.setAlpha(ep7.d4);
                    jl0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.P1 || this.L1 == null) {
                if (view == this.b3) {
                    view.setTranslationY((this.y0.getY() + (n78Var.getY() + (-(r2.getMeasuredHeight() - this.b3.getPaddingBottom())))) - gl.M(18.0f));
                } else {
                    s78 s78Var = this.M0;
                    if (view == s78Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (o05Var = this.q3) != null && !o05Var.r) {
                        RecordingCanvas i = o05Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i.drawColor(en2.f(0.2f, -16777216, -1));
                        i.translate(s78Var.getX(), s78Var.getY());
                        view.draw(i);
                        o05Var.j();
                    }
                }
            } else {
                view.setTranslationY(((this.L1.getY() + this.L1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - gl.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0(int i) {
        this.o2 = false;
        this.F2 = true;
        this.l3 = false;
        this.n1 = false;
        this.o1 = false;
        long j = this.l1;
        j88 j88Var = this.Y0;
        rb0 rb0Var = this.X0;
        if (j >= 0) {
            this.m1 = j == pdc.h(this.m2).e();
            TLRPC.User X1 = ce7.s1(this.m2).X1(Long.valueOf(this.l1));
            TL_account.RequirementToContact P2 = ce7.s1(this.m2).P2(this.l1);
            this.p1 = !pdc.h(this.m2).p() && (P2 instanceof TL_account.requirementToContactPremium);
            this.r1 = fg3.j(P2);
            rb0Var.q(X1);
            j88Var.a.getImageReceiver().U(X1, rb0Var, null);
            R0(this.l1, true, false);
        } else {
            this.m1 = false;
            this.n1 = true;
            if (this.C1.g(j)) {
                this.l3 = true;
            } else {
                boolean z = g11.a;
            }
            TLRPC.Chat M0 = ce7.s1(this.m2).M0(Long.valueOf(-this.l1));
            boolean V = fd2.V(M0);
            this.o1 = !V;
            if (!V && ce7.s1(this.m2).N0(-this.l1) == null) {
                rg7.a0(this.m2).F0(-this.l1, true, new CountDownLatch(1), false, false, 0);
            }
            this.p1 = this.o1 && !fd2.q(M0);
            this.r1 = ce7.s1(this.m2).M1(this.l1);
            rb0Var.p(M0);
            j88Var.a.getImageReceiver().U(M0, rb0Var, null);
            R0(this.l1, true, false);
        }
        if (this.u1 && (this.m1 || this.n1)) {
            s8b s8bVar = this.C1;
            long j2 = this.l1;
            ej6 ej6Var = s8bVar.m;
            ylc ylcVar = (ylc) ej6Var.f(j2);
            if (ylcVar == null) {
                ylcVar = new ylc(s8bVar.a, j2, s8bVar);
                ej6Var.k(j2, ylcVar);
            }
            ylcVar.b(true);
        }
        h1();
        this.t1 = i;
        if (i < 0) {
            this.t1 = 0;
        }
        this.G0 = 0L;
        this.I0 = false;
        this.s3 = null;
        this.t3 = null;
        boolean z2 = this.n1;
        s78 s78Var = this.M0;
        cfb cfbVar = this.t0;
        int i2 = 8;
        l88 l88Var = this.y1;
        if (z2) {
            r0();
            if (this.L1 == null && (this.o1 || l88Var.f)) {
                l0();
            }
            if (this.L1 != null) {
                TLRPC.Chat M02 = ce7.s1(this.m2).M0(Long.valueOf(-this.l1));
                f78 f78Var = this.L1;
                if (l88Var.f || (!A0() && this.o1 && (fd2.q(M02) || fd2.s0(M02)))) {
                    i2 = 0;
                }
                f78Var.setVisibility(i2);
                f78 f78Var2 = this.L1;
                boolean z3 = l88Var.f;
                v0(true);
                f78Var2.U1(z3);
                this.L1.b2(l88Var.f && !v0(true) && (this.f2 || this.L1.X0), true);
                hu3 editField = this.L1.getEditField();
                long j3 = this.l1;
                TL_stories.StoryItem storyItem = l88Var.a;
                cfbVar.getClass();
                editField.setText(cfb.x(j3, storyItem));
                this.L1.M1(this.m2, this.l1);
                this.L1.C2(M02, null);
            }
            gn gnVar = this.A0;
            g63 g63Var = this.l0;
            if (gnVar == null) {
                gn gnVar2 = new gn(false, false, false);
                this.A0 = gnVar2;
                n78 n78Var = this.n0;
                gnVar2.setCallback(n78Var);
                this.A0.u(g63Var.h(pqb.G6));
                this.A0.w(gl.M(14.0f));
                this.C0 = new lm(n78Var);
            }
            n78 n78Var2 = this.z0;
            if (n78Var2 != null && this.B0 == null) {
                gn gnVar3 = new gn(false, false, false);
                this.B0 = gnVar3;
                gnVar3.setCallback(n78Var2);
                this.B0.u(g63Var.h(pqb.G6));
                this.B0.w(gl.M(14.0f));
                this.D0 = new lm(n78Var2);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            this.k1 = getStoriesCount();
            s78Var.invalidate();
            invalidate();
        } else if (this.m1) {
            r0();
            boolean z4 = l88Var.f;
            n78 n78Var3 = this.G1;
            if (z4) {
                n78Var3.setVisibility(8);
                if (this.L1 == null) {
                    l0();
                }
                this.L1.setVisibility(0);
            } else {
                n78Var3.setVisibility(0);
                f78 f78Var3 = this.L1;
                if (f78Var3 != null) {
                    f78Var3.setVisibility(8);
                }
            }
            f78 f78Var4 = this.L1;
            if (f78Var4 != null) {
                boolean z5 = l88Var.f;
                v0(true);
                f78Var4.U1(z5);
                this.L1.b2(l88Var.f && !v0(true) && (this.f2 || this.L1.X0), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.j1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(cfbVar.P0));
                    if (indexOf < 0 && !this.j1.isEmpty()) {
                        if (cfbVar.P0 > ((Integer) this.j1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (cfbVar.P0 < ((Integer) b00.g(1, this.j1)).intValue()) {
                            indexOf = this.j1.size() - 1;
                        }
                    }
                    this.t1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.g1.isEmpty();
                    ArrayList arrayList2 = this.f1;
                    if (isEmpty) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i3)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i3)).id > this.C1.f.get(this.l1)) {
                                this.t1 = i3;
                                break;
                            }
                        }
                    } else {
                        this.t1 = arrayList2.size();
                    }
                }
            }
            c1(false);
            s78Var.invalidate();
            invalidate();
        } else {
            if (this.L1 == null) {
                l0();
            }
            if (this.p1 && this.Q1 == null) {
                p0();
            }
            if (this.Q1 != null) {
                if (this.p1 || this.q1) {
                    e1();
                }
                this.Q1.setVisibility(((!this.p1 || l88Var.f) && !this.q1) ? 8 : 0);
            }
            sab sabVar = this.T1;
            if (sabVar != null) {
                sabVar.setVisibility(8);
            }
            if (i == -1) {
                f1();
            }
            c1(false);
            f78 f78Var5 = this.L1;
            if (f78Var5 != null) {
                f78Var5.setVisibility((A0() || cec.C(this.l1)) ? 8 : 0);
                f78 f78Var6 = this.L1;
                boolean z6 = l88Var.f;
                v0(true);
                f78Var6.U1(z6);
                this.L1.b2(l88Var.f && !v0(true) && (this.f2 || this.L1.X0), true);
                hu3 editField2 = this.L1.getEditField();
                long j4 = this.l1;
                TL_stories.StoryItem storyItem2 = l88Var.a;
                cfbVar.getClass();
                editField2.setText(cfb.x(j4, storyItem2));
                this.L1.M1(this.m2, this.l1);
                TLRPC.UserFull Y1 = ce7.s1(this.m2).Y1(this.l1);
                if (Y1 != null) {
                    this.L1.C2(null, Y1);
                } else {
                    ce7.s1(this.m2).f3(ce7.s1(this.m2).X1(Long.valueOf(this.l1)), this.j2, false, null);
                }
            }
            this.k1 = getStoriesCount();
            n78 n78Var4 = this.G1;
            if (n78Var4 != null) {
                n78Var4.setVisibility(8);
            }
            s78Var.invalidate();
            invalidate();
        }
        h0(false);
    }

    public final void e1() {
        boolean z = this.q1;
        TextView textView = this.R1;
        if (z) {
            if (textView != null) {
                textView.setText(sc6.M0(2131748569, null));
            }
            TextView textView2 = this.S1;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(sc6.M0(this.o1 ? 2131744311 : 2131744139, null));
        }
        TextView textView3 = this.S1;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.S1.setText(sc6.M0(2131744138, null));
        }
    }

    public final void f0() {
        w78 w78Var = this.u0;
        if (w78Var.W.w()) {
            w78Var.W.e(false);
        }
    }

    public final void f1() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.j1;
        cfb cfbVar = this.t0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.g1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((r8b) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == cfbVar.P0) {
                        this.t1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.j1.indexOf(Integer.valueOf(cfbVar.P0));
            if (indexOf < 0 && !this.j1.isEmpty()) {
                if (cfbVar.P0 > ((Integer) this.j1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (cfbVar.P0 < ((Integer) b00.g(1, this.j1)).intValue()) {
                    indexOf = this.j1.size() - 1;
                }
            }
            this.t1 = i + indexOf;
        } else {
            int i3 = cfbVar.e1.get(this.l1, -1);
            this.t1 = i3;
            if (i3 == -1 && !cfbVar.N0 && (peerStories = this.e1) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.f1;
                    if (i4 >= arrayList3.size()) {
                        break;
                    }
                    if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.e1.max_read_id) {
                        this.t1 = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        if (this.t1 == -1) {
            this.t1 = 0;
        }
    }

    public final void g0() {
        if (this.u1) {
            ((teb) this.A1).d.U();
        }
    }

    public final void g1(boolean z) {
        a8 a8Var = this.n3;
        if (a8Var == null || this.m3 == null || a8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(cfb.B1 - 0.2f) < 0.05f) {
                this.n3.setSubtext(sc6.M0(2131743218, null));
            } else if (Math.abs(cfb.B1 - 0.5f) < 0.05f) {
                this.n3.setSubtext(sc6.M0(2131743220, null));
            } else if (Math.abs(cfb.B1 - 1.0f) < 0.05f) {
                this.n3.setSubtext(sc6.M0(2131743221, null));
            } else if (Math.abs(cfb.B1 - 1.5f) < 0.05f) {
                this.n3.setSubtext(sc6.M0(2131743222, null));
            } else {
                float abs = Math.abs(cfb.B1 - 2.0f);
                a8 a8Var2 = this.n3;
                if (abs < 0.05f) {
                    a8Var2.setSubtext(sc6.M0(2131743219, null));
                } else {
                    a8Var2.setSubtext(sc6.a0(null, null, 2131743223, lra.a(cfb.B1).concat("x")));
                }
            }
        }
        this.m3.C0(z, cfb.B1);
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.j1;
    }

    public long getCurrentPeer() {
        return this.l1;
    }

    public int getListPosition() {
        return this.v1;
    }

    public Bitmap getPlayingBitmap() {
        s78 s78Var = this.M0;
        Bitmap createBitmap = Bitmap.createBitmap(s78Var.getWidth(), s78Var.getHeight(), Bitmap.Config.ARGB_8888);
        w0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.t1;
    }

    public s8b getStoriesController() {
        return ce7.s1(this.m2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.n2, this.f1.size()) + this.g1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.f1;
    }

    public final void h0(boolean z) {
        if (this.L1 != null && this.P2 && this.K0) {
            t68 t68Var = this.y3;
            gl.r(t68Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.C1.B;
            this.L1.P(true);
            boolean z2 = this.p1;
            l88 l88Var = this.y1;
            if ((z2 && !l88Var.f) || this.q1) {
                this.U2 = false;
                this.L1.setEnabled(false);
                this.L1.W1(" ", z);
                return;
            }
            if (this.r1 > 0) {
                this.U2 = false;
                this.L1.setEnabled(true);
                this.L1.W1(b2b.S0(sc6.a0(null, null, 2131743573, sc6.E(this.r1, ','))), z);
                return;
            }
            if (!l88Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.m2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.U2 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.m2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.L1.getEditField().getPaint().measureText(sc6.a0(null, null, 2131744537, String.format(locale, "%02d:%02d", 99, 99)));
                    this.L1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.L1.getEditField().getMeasuredWidth();
                    f78 f78Var = this.L1;
                    if (f >= measuredWidth) {
                        String a0 = sc6.a0(null, null, 2131744537, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        f78Var.e = a0;
                        f78Var.f = format;
                        f78Var.y2(z);
                    } else {
                        f78Var.W1(sc6.a0(null, null, 2131744538, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    gl.e3(t68Var, 1000L);
                    return;
                }
            }
            this.U2 = false;
            this.L1.setEnabled(true);
            boolean z3 = l88Var.f;
            f78 f78Var2 = this.L1;
            if (!z3) {
                f78Var2.W1(sc6.M0(this.o1 ? 2131745969 : 2131745974, null), z);
                return;
            }
            long starsPrice = f78Var2.getStarsPrice();
            f78 f78Var3 = this.L1;
            if (starsPrice <= 0) {
                f78Var3.W1(sc6.M0(2131751962, null), z);
                return;
            }
            f78Var3.W1(b2b.Y0(false, sc6.a0(null, null, 2131751961, sc6.E((int) starsPrice, ',')), this.L1.j7), z);
            fn2 fn2Var = this.L1.j7[0];
            if (fn2Var != null) {
                fn2Var.H = 0.9f;
            }
        }
    }

    public final void h1() {
        TL_stories.PeerStories x;
        l8b l8bVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.f1;
        arrayList.clear();
        cfb cfbVar = this.t0;
        if (!cfbVar.N0) {
            ArrayList arrayList2 = this.j1;
            int i = 0;
            ArrayList arrayList3 = this.g1;
            if (arrayList2 != null && (l8bVar = cfbVar.O0) != null) {
                if (l8bVar instanceof f8b) {
                    arrayList3.clear();
                    ArrayList E = ce7.s1(this.m2).O1().E(this.l1);
                    String str = ((f8b) cfbVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            r8b r8bVar = (r8b) E.get(i2);
                            rab rabVar = r8bVar.c;
                            if (rabVar != null && !rabVar.g && TextUtils.equals(rabVar.K0, str)) {
                                arrayList3.add(r8bVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.j1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    y57 f = cfbVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (cfbVar.O0 != null) {
                while (i < cfbVar.O0.i.size()) {
                    arrayList.add(((y57) cfbVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = cfbVar.Q0;
                if (peerStories == null || fg3.n(peerStories.peer) != this.l1) {
                    x = this.C1.x(this.l1);
                    this.e1 = x;
                    if (x == null) {
                        x = this.C1.y(this.l1);
                        this.e1 = x;
                    }
                } else {
                    x = cfbVar.Q0;
                    this.e1 = x;
                }
                this.n2 = 0;
                if (x != null) {
                    this.n2 = x.stories.size();
                    arrayList.addAll(this.e1.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.C1.E(this.l1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        } else if (!cfbVar.S0) {
            arrayList.add(cfbVar.T0);
        }
        this.k1 = getStoriesCount();
    }

    public final boolean i0() {
        byte b = 1;
        if (this.c3) {
            if (this.b3.getReactionsWindow() == null) {
                W0(false);
                return true;
            }
            int i = this.i2;
            q69 q69Var = this.b3;
            if (i > 0) {
                gl.u1(q69Var.getReactionsWindow().c);
                return true;
            }
            q69Var.getReactionsWindow().d();
            return true;
        }
        q78 q78Var = this.T0;
        if (q78Var != null) {
            jh5 jh5Var = q78Var.c;
            if (jh5Var != null) {
                jh5Var.f(true);
                q78Var.c = null;
            }
            q78Var.b = null;
            q78Var.invalidate();
            q78Var.b(false);
        }
        w78 w78Var = this.u0;
        if (w78Var.W.w()) {
            w78Var.W.e(false);
            return true;
        }
        jh5 jh5Var2 = this.p0;
        if (jh5Var2 != null) {
            jh5Var2.f(true);
        }
        jh5 jh5Var3 = this.q0;
        if (jh5Var3 != null) {
            jh5Var3.f(true);
        }
        kh5 kh5Var = this.G2;
        if (kh5Var != null) {
            kh5Var.a();
        }
        h88 h88Var = this.d1;
        if (h88Var != null && h88Var.a) {
            h88Var.a();
            return true;
        }
        f78 f78Var = this.L1;
        if (f78Var != null && f78Var.W0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.l0, getContext());
            boolean z = this.L1.d1;
            hd hdVar = alertDialog$Builder.a;
            if (z) {
                hdVar.S = sc6.M0(2131751352, null);
                hdVar.U = sc6.M0(2131751353, null);
            } else {
                hdVar.S = sc6.M0(2131751349, null);
                hdVar.U = sc6.M0(2131751350, null);
            }
            alertDialog$Builder.j(sc6.M0(2131751351, null), new r68(this, b));
            alertDialog$Builder.g(sc6.M0(2131751728, null), null);
            ((teb) this.A1).h(hdVar);
            return true;
        }
        q69 q69Var2 = this.P1;
        if (q69Var2 != null && q69Var2.getReactionsWindow() != null && !this.P1.getReactionsWindow().r) {
            this.P1.getReactionsWindow().d();
            return true;
        }
        f78 f78Var2 = this.L1;
        if (f78Var2 != null && f78Var2.U0()) {
            int i2 = this.i2;
            f78 f78Var3 = this.L1;
            if (i2 > 0) {
                gl.u1(f78Var3.getEmojiView());
                return true;
            }
            f78Var3.O0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < gl.M(20.0f)) {
            if (w78Var.getVisibility() != 0 || w78Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            w78Var.D();
            this.Q2 = false;
            this.M0.invalidate();
            return true;
        }
        f78 f78Var4 = this.L1;
        if (f78Var4 != null) {
            long j = this.l1;
            TL_stories.StoryItem storyItem = this.y1.a;
            Editable editText = f78Var4.getEditText();
            this.t0.getClass();
            cfb.N(j, storyItem, editText);
        }
        gl.u1(this.L1);
        return true;
    }

    public final void i1(boolean z) {
        int i;
        pz1 pz1Var;
        boolean z2;
        int i2;
        l88 l88Var = this.y1;
        TL_stories.StoryItem storyItem = l88Var.a;
        if (storyItem == null) {
            storyItem = l88Var.c;
        }
        boolean z3 = this.n1;
        if (z3 || this.m1) {
            if (storyItem == null) {
                this.k2.setText("");
                this.p2.setVisibility(8);
                this.l2.setVisibility(8);
                return;
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            cfb cfbVar = this.t0;
            n78 n78Var = this.n0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.k2.setText(cfbVar.O0 == null ? sc6.M0(2131747846, null) : sc6.M0(2131747845, null));
                    this.k2.setTranslationX(gl.M(16.0f));
                    this.l2.setVisibility(8);
                    this.p2.setVisibility(8);
                } else {
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= storyItem.views.recent_viewers.size()) {
                            i = i3;
                            break;
                        }
                        TLObject b2 = ce7.s1(this.m2).b2(storyItem.views.recent_viewers.get(i4).longValue());
                        if (b2 != null) {
                            this.l2.b(i5, this.m2, b2);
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
                        pz1Var = this.l2;
                        if (i6 >= i) {
                            break;
                        }
                        pz1Var.b(i6, this.m2, null);
                        i6++;
                    }
                    pz1Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        fn2 fn2Var = new fn2(R.drawable.mini_views_likes, 0);
                        fn2Var.y = -53704;
                        fn2Var.n = gl.M(0.2f);
                        spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        fn2 fn2Var2 = new fn2(R.drawable.mini_repost_story, 0);
                        fn2Var2.y = -14161823;
                        fn2Var2.n = gl.M(0.2f);
                        spannableStringBuilder.setSpan(fn2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.k2.setText(spannableStringBuilder);
                    pz1 pz1Var2 = this.l2;
                    if (i5 == 0) {
                        pz1Var2.setVisibility(8);
                        this.k2.setTranslationX(gl.M(16.0f));
                    } else {
                        pz1Var2.setVisibility(0);
                        this.k2.setTranslationX(gl.M(10.0f) + dp1.h(i5, 1, gl.M(20.0f), gl.M(24.0f) + gl.M(13.0f)));
                    }
                    this.p2.setVisibility(0);
                }
                n78Var.getLayoutParams().width = gl.M(40.0f);
                this.y0.requestLayout();
                return;
            }
            if (storyViews == null) {
                storyViews = new TL_stories.TL_storyViews();
                storyItem.views = storyViews;
            }
            if (storyViews.views_count <= 0) {
                storyViews.views_count = 1;
            }
            gn gnVar = this.B0;
            if (gnVar == null || (i2 = storyViews.forwards_count) <= 0) {
                this.F0 = false;
            } else {
                gnVar.t(Integer.toString(i2), z && this.F0, true);
                this.F0 = true;
            }
            int i7 = storyItem.views.reactions_count;
            if (i7 > 0) {
                this.A0.t(Integer.toString(i7), z && this.E0, true);
                this.E0 = true;
                z2 = true;
            } else {
                this.E0 = false;
                z2 = false;
            }
            if (!z) {
                this.C0.e(true, z2 ? 1.0f : 0.0f);
                lm lmVar = this.D0;
                if (lmVar != null) {
                    lmVar.e(true, this.F0 ? 1.0f : 0.0f);
                }
            }
            TLRPC.Chat M0 = ce7.s1(this.m2).M0(Long.valueOf(-this.l1));
            if (!(this.o1 && (fd2.q(M0) || fd2.s0(M0))) && storyItem.views.views_count > 0) {
                this.k2.setText(cfbVar.O0 == null ? sc6.M0(2131747846, null) : sc6.M0(2131747845, null));
                this.k2.setTranslationX(gl.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new fn2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) gl.p0(storyItem.views.views_count, 0));
                this.k2.setText(spannableStringBuilder2);
            } else {
                this.k2.setText("");
            }
            n78Var.getLayoutParams().width = (int) (gl.M(40.0f) + (this.E0 ? this.A0.d + gl.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.G1.getLayoutParams()).rightMargin = gl.M(40.0f) + n78Var.getLayoutParams().width;
            n78 n78Var2 = this.z0;
            if (n78Var2 != null) {
                n78Var2.getLayoutParams().width = (int) (gl.M(40.0f) + (this.F0 ? this.B0.d + gl.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.G1.getLayoutParams()).rightMargin += n78Var2.getLayoutParams().width;
                n78Var2.requestLayout();
            }
            this.G1.requestLayout();
            n78Var.requestLayout();
            this.l2.setVisibility(8);
            this.p2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = l88Var.a;
            q78 q78Var = this.T0;
            if (storyItem2 == null) {
                q78Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < q78Var.getChildCount(); i8++) {
                if (q78Var.getChildAt(i8) instanceof scb) {
                    ((scb) q78Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void j0() {
        if (this.s2 == null) {
            g41 g41Var = new g41(this, getContext(), this.l0);
            this.s2 = g41Var;
            g41Var.W3 = new j78(this);
            g41Var.d2.g0();
            g41 g41Var2 = this.s2;
            g41Var2.Q1 = true;
            g41Var2.a1();
            g41 g41Var3 = this.s2;
            g41Var3.R1 = new k78(this);
            g41Var3.V0().setText(this.L1.getFieldText());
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
        throw new UnsupportedOperationException("Method not decompiled: m88.j1():void");
    }

    public final void k0() {
        if (this.H1 != null || getContext() == null) {
            return;
        }
        mn2 mn2Var = new mn2(getContext(), this.r3);
        this.H1 = mn2Var;
        mn2Var.setOnClickListener(new u68(this, (byte) 5));
        addView(this.H1, que.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void l0() {
        g63 g63Var = this.l0;
        f78 f78Var = new f78(this, gl.X(getContext()), this, new pu0(g63Var, (byte) 4));
        this.L1 = f78Var;
        hu3 editField = f78Var.getEditField();
        editField.getClass();
        zt3 zt3Var = new zt3(editField, (byte) 0);
        editField.u0 = zt3Var;
        zt3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        zt3 zt3Var2 = new zt3(editField, (byte) 1);
        editField.v0 = zt3Var2;
        zt3Var2.b = 5;
        zt3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.L1.getEditField().setScaleX(0.0f);
        this.L1.setOverrideKeyboardAnimation(true);
        this.L1.setClipChildren(false);
        this.L1.setDelegate(new g78(this));
        setDelegate(this.L1);
        f78 f78Var2 = this.L1;
        f78Var2.i6 = false;
        f78Var2.j6 = true;
        if (this.y1.f) {
            f78Var2.G1(false, false, false);
        } else {
            f78Var2.G1(true, true, false);
        }
        this.L1.updateColors();
        f78 f78Var3 = this.L1;
        f78Var3.k6 = true;
        addView(f78Var3, que.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.x3 != null) {
            this.L1.I2(false);
        }
        this.L1.v3 = this.j2;
        c30 c30Var = this.w2;
        ((ArrayList) c30Var.g).add(this.M0);
        ((ArrayList) c30Var.g).add(this);
        if (this.K0) {
            this.L1.j1();
        }
        h0(false);
        if (A0()) {
            this.L1.setVisibility(8);
        }
        yz1 yz1Var = new yz1(getContext(), g63Var, this.r3, this.p3);
        this.M1 = yz1Var;
        yz1Var.setOnClickListener(new r68(this, (byte) 2));
        addView(this.M1, que.e(57, ep7.W4, 85));
        this.M1.setVisibility(8);
        this.L1.setSideButtonsForAttach(this.M1);
        this.s0 = getChildCount();
    }

    public final void m0() {
        if (this.T1 != null) {
            return;
        }
        sab sabVar = new sab(getContext(), this.l0);
        this.T1 = sabVar;
        sabVar.setOnClickListener(new u68(this, (byte) 7));
        this.T1.setAlpha(0.0f);
        this.T1.setVisibility(8);
        addView(this.T1, que.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void n0() {
        if (this.K1 != null || getContext() == null) {
            return;
        }
        dl7 dl7Var = new dl7(getContext(), this.r3);
        this.K1 = dl7Var;
        dl7Var.setOnClickListener(new u68(this, (byte) 9));
        dl7 dl7Var2 = this.K1;
        ab6 ab6Var = ab6.N;
        boolean z = true;
        dl7Var2.b(ab6Var != null && ab6Var.r(), false);
        dl7 dl7Var3 = this.K1;
        ab6 ab6Var2 = ab6.N;
        if (ab6Var2 != null && !ab6Var2.G) {
            z = false;
        }
        dl7Var3.a(z, false);
        addView(this.K1, que.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void o0() {
        if (this.J1 != null || getContext() == null) {
            return;
        }
        this.I1 = new xw7(getContext(), this.m2);
        yw7 yw7Var = new yw7(getContext(), this.I1, this.r3);
        this.J1 = yw7Var;
        yw7Var.setOnClickListener(new u68(this, (byte) 10));
        this.J1.setOnLongClickListener(new w68(this, (byte) 1));
        addView(this.J1, que.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.I1, que.d(ep7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K0 = true;
        this.O0.I();
        this.Q0.I();
        this.P0.I();
        this.V2.I();
        this.X2.I();
        f78 f78Var = this.L1;
        if (f78Var != null) {
            f78Var.j1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.R0;
            if (i >= arrayList.size()) {
                ep7.f(this.m2).b(this, ep7.T);
                ep7.f(this.m2).b(this, ep7.G2);
                ep7.f(this.m2).b(this, ep7.y5);
                ep7.f(this.m2).b(this, ep7.o3);
                ep7.f(this.m2).b(this, ep7.A5);
                ep7.f(this.m2).b(this, ep7.G5);
                ep7.f(this.m2).b(this, ep7.d3);
                ep7.f(this.m2).b(this, ep7.k3);
                ep7.f(this.m2).b(this, ep7.E);
                ep7.e().b(this, ep7.l4);
                return;
            }
            ((x59) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K0 = false;
        this.O0.K();
        this.Q0.K();
        this.P0.K();
        this.V2.K();
        this.X2.K();
        f78 f78Var = this.L1;
        if (f78Var != null) {
            f78Var.i1();
        }
        vl vlVar = this.Y2;
        if (vlVar != null) {
            vlVar.o(this);
            this.Y2 = null;
        }
        xl xlVar = this.W2;
        if (xlVar != null) {
            xlVar.d(this);
            this.W2 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.R0;
            if (i >= arrayList.size()) {
                ep7.f(this.m2).n(this, ep7.T);
                ep7.f(this.m2).n(this, ep7.G2);
                ep7.f(this.m2).n(this, ep7.y5);
                ep7.f(this.m2).n(this, ep7.o3);
                ep7.f(this.m2).n(this, ep7.A5);
                ep7.f(this.m2).n(this, ep7.G5);
                ep7.f(this.m2).n(this, ep7.d3);
                ep7.f(this.m2).n(this, ep7.k3);
                ep7.f(this.m2).n(this, ep7.E);
                ep7.e().n(this, ep7.l4);
                return;
            }
            ((x59) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h1.d.setBounds(0, 0, getMeasuredWidth(), gl.M(72.0f));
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
        r rVar;
        boolean z;
        float M;
        FrameLayout.LayoutParams layoutParams;
        q69 q69Var;
        h78 h78Var;
        cfb cfbVar = this.t0;
        if (cfbVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = gl.m;
        }
        byte b = 0;
        if (this.u1 && this.J2 == null) {
            this.i2 = ((teb) this.A1).d.q0;
        } else {
            this.i2 = 0;
        }
        int size = cfbVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.i2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.i2 < gl.M(20.0f)) {
            this.i2 = 0;
        }
        int i3 = this.i2;
        q69 q69Var2 = this.b3;
        if (q69Var2 == null || q69Var2.getReactionsWindow() == null || this.b3.getReactionsWindow().r) {
            f78 f78Var = this.L1;
            if (f78Var != null && (f78Var.U0() || this.L1.Z3)) {
                int measuredHeight = this.L1.getEmojiView().getMeasuredHeight();
                f78 f78Var2 = this.L1;
                if (measuredHeight == 0) {
                    i3 = f78Var2.getEmojiPadding();
                } else if (f78Var2.o4) {
                    f78Var2.Q();
                    i3 = this.L1.getStickersExpandedHeight();
                } else {
                    i3 = f78Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.b3.getReactionsWindow().c.animate().translationY(-this.i2).setDuration(250L).setInterpolator(gb.w).start();
            i3 = 0;
        }
        boolean z2 = this.f2;
        int i4 = this.Y1;
        j88 j88Var = this.Y0;
        byte b2 = 1;
        if (i4 != i3) {
            this.f2 = false;
            l88 l88Var = this.y1;
            if (i3 <= 0 || !this.u1) {
                f = 8.0f;
                f78 f78Var3 = this.L1;
                if (f78Var3 != null) {
                    cfb.N(this.l1, l88Var.a, f78Var3.getEditText());
                }
            } else {
                this.f2 = true;
                this.S2 = false;
                this.d2 = i3;
                if (this.P1 == null) {
                    f = 8.0f;
                    q69 q69Var3 = new q69(1, this.m2, new pu0(this.l0, (byte) 6), getContext(), LaunchActivity.Q());
                    this.P1 = q69Var3;
                    q69Var3.setHint(sc6.M0(this.o1 ? 2131744312 : 2131744149, null));
                    q69 q69Var4 = this.P1;
                    q69Var4.O0 = true;
                    addView(q69Var4, this.s0, que.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.P1.setDelegate(new p78(this));
                    this.P1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.P1.setFragment(LaunchActivity.Q());
                this.P1.setHint(sc6.M0(this.o1 ? 2131744312 : 2131744149, null));
                a79 a79Var = a79.B;
                if (a79Var != null) {
                    a79Var.l = true;
                }
                a79 a79Var2 = a79.C;
                if (a79Var2 != null) {
                    a79Var2.l = true;
                }
            }
            f78 f78Var4 = this.L1;
            if (f78Var4 != null) {
                f78Var4.b2(l88Var.f && !v0(true) && this.f2, true);
            }
            if (this.f2 && (h78Var = this.N2) != null) {
                h78Var.setVisibility(0);
            }
            if (!this.f2 && (q69Var = this.P1) != null) {
                q69Var.k();
            }
            j88Var.setEnabled(!this.f2);
            if (this.L1 != null) {
                gl.U3(null, !this.f2, 0.1f, true, true);
            }
            if (this.u1 && this.f2) {
                cfb cfbVar2 = ((teb) this.A1).d;
                if (!cfbVar2.y) {
                    cfbVar2.y = true;
                    cfbVar2.U();
                }
            }
            this.Y1 = i3;
            ValueAnimator valueAnimator = this.Z1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.x2.d();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r2, i3);
            this.Z1 = ofFloat;
            ofFloat.addUpdateListener(new x68(this, b));
            this.Z1.addListener(new d78(this, b2));
            boolean z3 = this.f2;
            ValueAnimator valueAnimator2 = this.Z1;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.Z1.setInterpolator(gb.w);
                cfbVar.i();
            } else {
                valueAnimator2.setDuration(500L);
                this.Z1.setInterpolator(t43.h);
            }
            this.Z1.start();
            boolean z4 = this.f2;
            if (z4 != z2) {
                if (z4) {
                    ep epVar = this.z1;
                    Canvas canvas = (Canvas) epVar.b;
                    Bitmap bitmap = (Bitmap) epVar.c;
                    w0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (gl.B(gl.J0(bitmap)) < 0.15f) {
                        canvas.drawColor(en2.o(-1, ep7.m1));
                    }
                    byte b3 = 3;
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (l88Var.f) {
                        jh5 jh5Var = this.N1;
                        if (jh5Var != null) {
                            if (!jh5Var.W) {
                                removeView(jh5Var);
                            }
                        }
                        if (!v0(true) && ce7.e1().getInt("taptostoryhighlighthint", 0) < 3) {
                            ce7.e1().edit().putInt("taptostoryhighlighthint", ce7.e1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            jh5 jh5Var2 = new jh5(getContext(), 3);
                            this.N1 = jh5Var2;
                            jh5Var2.u(sc6.M0(2131748559, null));
                            this.N1.setPadding(gl.M(f), 0, gl.M(f), 0);
                            jh5 jh5Var3 = this.N1;
                            jh5Var3.L = Layout.Alignment.ALIGN_OPPOSITE;
                            jh5Var3.r0 = new b48(this, jh5Var2, b3);
                            addView(jh5Var3, que.e(-1, 100, 87));
                            this.N1.w();
                            j1();
                        }
                    }
                } else {
                    f78 f78Var5 = this.L1;
                    if (f78Var5 != null) {
                        f78Var5.getEditField().clearFocus();
                    }
                    jh5 jh5Var4 = this.N1;
                    if (jh5Var4 != null) {
                        jh5Var4.f(true);
                    }
                }
                this.e2 = true;
            } else {
                this.e2 = false;
            }
        } else {
            f = 8.0f;
        }
        f78 f78Var6 = this.L1;
        if (f78Var6 != null && f78Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.L1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        s78 s78Var = this.M0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) s78Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > gl.M(64.0f);
        this.h2 = z5;
        int M2 = (size - ((z5 ? gl.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.h2) {
            this.u2 = (((-M2) + size) - size2) - gl.M(64.0f);
        } else {
            this.u2 = ((-M2) + size) - size2;
        }
        if (this.h2 != this.g2) {
            s78Var.setLayoutParams(layoutParams2);
        }
        n78 n78Var = this.G1;
        if (n78Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) n78Var.getLayoutParams();
            if (this.h2) {
                layoutParams3.topMargin = gl.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - gl.M(48.0f);
            }
        }
        wb wbVar = this.L2;
        if (wbVar != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) wbVar.getLayoutParams();
            boolean z6 = this.h2;
            wb wbVar2 = this.L2;
            if (z6) {
                c = 0;
                wbVar2.setTextColor(en2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = gl.M(12.0f) + M2 + size2;
                rVar = this.t2;
                if (rVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) rVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = ck9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = gl.M(64.0f) + i3;
                    }
                }
                z = this.h2;
                w78 w78Var = this.u0;
                LinearLayout linearLayout = this.y0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - gl.M(12.0f)) - gl.M(40.0f);
                    int M3 = this.m1 ? gl.M(40.0f) : gl.M(56.0f);
                    ((FrameLayout.LayoutParams) w78Var.getLayoutParams()).bottomMargin = M3;
                    if (this.g2 != this.h2) {
                        w78Var.setLayoutParams((FrameLayout.LayoutParams) w78Var.getLayoutParams());
                    }
                    w78Var.u0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = gl.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) w78Var.getLayoutParams()).bottomMargin = gl.M(f);
                    if (this.g2 != this.h2) {
                        w78Var.setLayoutParams((FrameLayout.LayoutParams) w78Var.getLayoutParams());
                    }
                    w78Var.u0 = gl.M(f);
                }
                this.F2 = true;
                M = gl.M(48.0f);
                if (this.m0.getVisibility() == 0) {
                    M += gl.M(60.0f);
                }
                if (this.i0.getVisibility() == 0) {
                    M += gl.M(40.0f);
                }
                ff0 ff0Var = j88Var.b;
                TextView[] textViewArr = j88Var.c;
                layoutParams = (FrameLayout.LayoutParams) ff0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    j88Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.g2 = this.h2;
            }
            wbVar2.setTextColor(en2.o(-1, ep7.U2));
            layoutParams4.topMargin = ((M2 + size2) - gl.M(12.0f)) - gl.M(40.0f);
        }
        c = 0;
        rVar = this.t2;
        if (rVar != null) {
        }
        z = this.h2;
        w78 w78Var2 = this.u0;
        LinearLayout linearLayout2 = this.y0;
        if (z) {
        }
        this.F2 = true;
        M = gl.M(48.0f);
        if (this.m0.getVisibility() == 0) {
        }
        if (this.i0.getVisibility() == 0) {
        }
        ff0 ff0Var2 = j88Var.b;
        TextView[] textViewArr2 = j88Var.c;
        layoutParams = (FrameLayout.LayoutParams) ff0Var2.getLayoutParams();
        if (layoutParams.rightMargin != M) {
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.g2 = this.h2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a2 = -1.0f;
        this.F2 = true;
        invalidate();
    }

    public final void p0() {
        if (this.Q1 != null) {
            return;
        }
        if (this.L1 == null) {
            l0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Q1 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(R.drawable.mini_switch_lock);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.R1 = textView;
        textView.setTextColor(-8026747);
        this.R1.setTextSize(1, 16.0f);
        this.R1.setText(sc6.M0(this.o1 ? 2131744311 : 2131744139, null));
        TextView textView2 = new TextView(getContext());
        this.S1 = textView2;
        textView2.setTextColor(-1);
        this.S1.setTextSize(1, 12.0f);
        TextView textView3 = this.S1;
        int M = gl.M(40.0f);
        textView3.setBackground(pqb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.S1.setGravity(17);
        g1f.a(this.S1);
        this.S1.setText(sc6.M0(2131744138, null));
        this.S1.setPadding(gl.M(7.0f), 0, gl.M(7.0f), 0);
        this.Q1.addView(imageView, que.t(22, 22, 16, 12, 1, 4, 0));
        this.Q1.addView(this.R1, que.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.Q1.addView(this.S1, que.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.L1.addView(this.Q1, que.d(-1, -1.0f, ep7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void q0() {
        if (this.L2 != null) {
            return;
        }
        wb wbVar = new wb(getContext(), (byte) 29);
        this.L2 = wbVar;
        wbVar.setTextSize(1, 14.0f);
        this.L2.setTextColor(en2.f(0.5f, -16777216, -1));
        this.L2.setGravity(19);
        this.L2.setText(sc6.M0(2131744137, null));
        addView(this.L2, que.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0() {
        if (this.G1 != null) {
            return;
        }
        n78 n78Var = new n78(this, getContext(), (byte) 0);
        this.G1 = n78Var;
        n78Var.setClickable(true);
        addView(this.G1, que.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        b81 b81Var = new b81(this, getContext());
        this.p2 = b81Var;
        b81Var.setOnClickListener(new u68(this, (byte) 8));
        this.G1.addView(this.p2, que.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        pz1 pz1Var = new pz1((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.l2 = pz1Var;
        pz1Var.setAvatarsTextSize(gl.M(18.0f));
        this.G1.addView(this.l2, que.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.k2 = textView;
        textView.setTextSize(1, 14.0f);
        this.k2.setTextColor(-1);
        this.G1.addView(this.k2, que.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.h1.s);
        b81 b81Var2 = this.p2;
        int M = gl.M(15.0f);
        int o = en2.o(-1, ep7.E1);
        b81Var2.setBackground(pqb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(pqb.N(en2.o(-1, ep7.E1), -gl.M(2.0f), -gl.M(2.0f)));
    }

    public final void s0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (A0() || this.y1.f) {
            return;
        }
        boolean p = pdc.h(this.m2).p();
        g63 g63Var = this.l0;
        if (p) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, sc6.M0(2131744536, null), false, g63Var).setOnClickListener(new u68(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(en2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        b78 b78Var = new b78(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, sc6.M0(2131744536, null), false, g63Var);
        c.setOnClickListener(new u68(this, (byte) 13));
        c.setIcon(b78Var);
    }

    public void setAccount(int i) {
        this.m2 = i;
        this.C1 = ce7.s1(i).e0;
        this.U0.b = i;
        q69 q69Var = this.P1;
        if (q69Var != null) {
            q69Var.setCurrentAccount(i);
            this.P1.m(null, null, true);
        }
        q69 q69Var2 = this.b3;
        if (q69Var2 != null) {
            q69Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        O0(0L, z);
    }

    public void setDelegate(i88 i88Var) {
        this.A1 = i88Var;
    }

    public void setIsVisible(boolean z) {
        if (this.P2 != z) {
            this.P2 = z;
            if (z) {
                this.O0.i1 = 1.0f;
                h0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.u1) {
            this.v2 = z;
            invalidate();
        }
    }

    public void setOffset(float f) {
        boolean z = f == 0.0f;
        if (this.L0 != z) {
            this.L0 = z;
            this.M0.invalidate();
            if (this.u1 && this.t0.a && Build.VERSION.SDK_INT < 33) {
                uj7 uj7Var = this.F3;
                if (z) {
                    gl.r(uj7Var);
                    gl.e3(uj7Var, 250L);
                } else {
                    gl.r(uj7Var);
                    cfb cfbVar = ((teb) this.A1).d;
                    cfbVar.l1 = true;
                    cfbVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.B1 != z) {
            this.B1 = z;
            ml mlVar = this.O0;
            if (z) {
                mlVar.x0();
                mlVar.u0 = false;
            } else {
                mlVar.w0(false);
                mlVar.u0 = true;
            }
            this.H0 = 0L;
            this.M0.invalidate();
        }
    }

    public final void t0() {
        if (this.K2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(sc6.M0(2131744099, null));
        int i = pqb.G6;
        g63 g63Var = this.l0;
        nrb.X(textView, i, g63Var);
        TextView textView2 = new TextView(getContext());
        g1f.a(textView2);
        textView2.setText(sc6.M0(2131754215, null));
        int i2 = pqb.Ji;
        nrb.X(textView2, i2, g63Var);
        textView2.setPadding(gl.M(16.0f), gl.M(12.0f), gl.M(16.0f), gl.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 15.0f);
        int M = gl.M(8.0f);
        int i3 = pqb.Fi;
        int v0 = pqb.v0(i3, g63Var);
        int o = en2.o(pqb.v0(i2, g63Var), 30);
        hf0 i0 = pqb.i0(M, M, M, M, v0, o, o);
        jrb M2 = nrb.M(i3);
        jrb g = nrb.g(i2, 30);
        textView2.setBackground(i0);
        nrb.j(textView2, i0, M2, g, g63Var);
        textView2.setOnClickListener(new u68(this, (byte) 6));
        linearLayout.addView(textView, que.o(-1, -2));
        linearLayout.addView(textView2, que.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, que.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.M0.addView(frameLayout);
        this.K2 = frameLayout;
    }

    public final void u0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.l0, getContext());
        String M0 = sc6.M0(A0() ? 2131751521 : 2131751444, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(A0() ? 2131751522 : 2131751445, null);
        alertDialog$Builder.j(sc6.M0(2131751555, null), new r68(this, b));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new gw7((byte) 17));
        ((teb) this.A1).h(hdVar);
        hdVar.h();
    }

    public final boolean v0(boolean z) {
        ab6 ab6Var;
        TLRPC.Peer l;
        long e = pdc.h(this.m2).e();
        long j = this.l1;
        cfb cfbVar = this.t0;
        if (j >= 0) {
            if (cfbVar == null || (ab6Var = cfbVar.B0) == null || !ab6Var.o()) {
                return false;
            }
            return !z || (l = cfbVar.B0.l()) == null || this.l1 == fg3.n(l) || fg3.n(l) == e || this.l1 == e;
        }
        ab6 ab6Var2 = cfbVar.B0;
        if (ab6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = ab6Var2.l();
        TLRPC.Chat M0 = ce7.s1(this.m2).M0(Long.valueOf(-this.l1));
        if (cfbVar.B0.o() || fd2.w(14, M0)) {
            return l2 == null || this.l1 == fg3.n(l2) || fg3.n(l2) == pdc.h(this.m2).e();
        }
        return false;
    }

    public final void w0(Canvas canvas, int i, int i2) {
        c30 c30Var = this.w2;
        if (((ix) c30Var.e) != null) {
            if (((SurfaceView) c30Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    gl.z0((SurfaceView) c30Var.d, createBitmap);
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
        s78 s78Var = this.M0;
        canvas.scale(i / s78Var.getMeasuredWidth(), i2 / s78Var.getMeasuredHeight());
        this.O0.h(canvas, null);
        canvas.restore();
    }

    public final void x0(mcb mcbVar, TL_stories.StoryItem storyItem) {
        i88 i88Var = this.A1;
        ocb ocbVar = new ocb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.l0);
        ocbVar.S0(mcbVar);
        kr1 kr1Var = ocbVar.l1;
        if (kr1Var != null) {
            for (View view : kr1Var.getViewPages()) {
                if (view instanceof jcb) {
                    ((jcb) view).f(false);
                }
            }
        }
        ocbVar.M0(true);
        ocbVar.N1 = new wn6(this, storyItem, (byte) 27);
        ((teb) i88Var).h(ocbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.P1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y0(ViewGroup viewGroup, float f, float f2, boolean z) {
        jh5 jh5Var;
        c30 c30Var;
        ix ixVar;
        if (viewGroup != null) {
            jh5 jh5Var2 = this.p0;
            if ((jh5Var2 == null || !jh5Var2.W) && ((jh5Var = this.q0) == null || !jh5Var.W)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        w78 w78Var = this.u0;
                        if (childAt == w78Var) {
                            Rect rect = gl.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                u9b u9bVar = w78Var.b0;
                                if (u9bVar.x == 1.0f && !w78Var.s0) {
                                    if (top > u9bVar.getTranslationY() + (w78Var.r0.getTop() - w78Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = gl.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.M0 || (c30Var = this.w2) == null || (ixVar = (ix) c30Var.e) == null || !y0(ixVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            q78 q78Var = this.T0;
                            if (childAt == q78Var && q78Var.b == null && (f < gl.M(60.0f) || f > viewGroup.getMeasuredWidth() - gl.M(60.0f))) {
                                Matrix matrix = q78Var.e;
                                float[] fArr = q78Var.f;
                                for (int i2 = 0; i2 < q78Var.getChildCount(); i2++) {
                                    View childAt2 = q78Var.getChildAt(i2);
                                    if (childAt2 != q78Var.d && (childAt2 instanceof scb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                a78 a78Var = this.v0;
                                if (childAt == a78Var) {
                                    frb frbVar = a78Var.f;
                                    fu fuVar = a78Var.c;
                                    frb frbVar2 = a78Var.f;
                                    frbVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - a78Var.getX()) - frbVar2.getX()), (int) ((f2 - a78Var.getY()) - frbVar2.getY()))) {
                                        if (a78Var.g0) {
                                            continue;
                                        } else if (!this.f2) {
                                            if (f2 <= a78Var.r() + a78Var.getY() && fuVar.F(f, (f2 - a78Var.getY()) - fuVar.getY()) == null) {
                                            }
                                        }
                                    }
                                } else {
                                    if (this.f2) {
                                        if (childAt == this.L1 && f2 > rect2.top) {
                                        }
                                    }
                                    if (!z) {
                                        if (rect2.contains((int) f, (int) f2)) {
                                            if (!childAt.isClickable()) {
                                            }
                                            if (childAt.isEnabled()) {
                                            }
                                            f78 f78Var = this.L1;
                                            if (f78Var != null && childAt == f78Var.getRecordCircle()) {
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
        s78 s78Var = this.M0;
        float x2 = view.getX() + s78Var.getX() + x;
        float y = view.getY() + s78Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }
}
