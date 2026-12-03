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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class nb8 extends osa implements zr7 {
    public static final /* synthetic */ int Y3 = 0;
    public ek5 A0;
    public boolean A1;
    public boolean A2;
    public final a35 A3;
    public ek5 B0;
    public long B1;
    public float B2;
    public final zl0 B3;
    public int C0;
    public final float C1;
    public d51 C2;
    public TL_stories.TL_premium_boostsStatus C3;
    public final gib D0;
    public int D1;
    public r D2;
    public xh1 D3;
    public final wa8 E0;
    public boolean E1;
    public int E2;
    public long E3;
    public final aa8 F0;
    public int F1;
    public boolean F2;
    public long F3;
    public final View G0;
    public int G1;
    public final z30 G2;
    public boolean G3;
    public final ImageView H0;
    public int H1;
    public final bo H2;
    public TLRPC.TL_channels_sendAsPeers H3;
    public final LinearLayout I0;
    public final mb8 I1;
    public final tm I2;
    public final t98 I3;
    public final na8 J0;
    public final qp J1;
    public final tm J2;
    public int J3;
    public tn K0;
    public ib8 K1;
    public float K2;
    public final t98 K3;
    public tn L0;
    public boolean L1;
    public long L2;
    public final ArrayList L3;
    public tm M0;
    public wbb M1;
    public boolean M2;
    public final ArrayList M3;
    public tm N0;
    public boolean N1;
    public boolean N2;
    public boolean N3;
    public boolean O0;
    public boolean O1;
    public boolean O2;
    public boolean O3;
    public boolean P0;
    public boolean P1;
    public boolean P2;
    public final y87 P3;
    public long Q0;
    public na8 Q1;
    public fk5 Q2;
    public final tm Q3;
    public long R0;
    public so2 R1;
    public final hj8 R2;
    public final tm R3;
    public boolean S0;
    public yz7 S1;
    public boolean S2;
    public final tm S3;
    public boolean T0;
    public zz7 T1;
    public la8 T2;
    public float T3;
    public boolean U0;
    public un7 U1;
    public FrameLayout U2;
    private final Path U3;
    public boolean V0;
    public fa8 V1;
    public xb V2;
    public boolean V3;
    public final sa8 W0;
    public w02 W1;
    public boolean W2;
    public ValueAnimator W3;
    public final FrameLayout X0;
    public ek5 X1;
    public ha8 X2;
    public float X3;
    public final ul Y0;
    public ValueAnimator Y1;
    public float Y2;
    public final ImageReceiver Z0;
    public q99 Z1;
    public boolean Z2;
    public final ImageReceiver a1;
    public LinearLayout a2;
    public boolean a3;
    public final ArrayList b1;
    public TextView b2;
    public boolean b3;
    public Runnable c1;
    public TextView c2;
    public boolean c3;
    public final qa8 d1;
    public wdb d2;
    public boolean d3;
    public final wx3 e1;
    public ViewPropertyAnimator e2;
    public boolean e3;
    public q8a f1;
    public final gm0 f2;
    public final ImageReceiver f3;
    public float g1;
    public final gm0 g2;
    public fm g3;
    public final oc0 h1;
    public final Paint h2;
    public final ImageReceiver h3;
    public final kb8 i1;
    public int i2;
    public dm i3;
    public final xdb j1;
    public ValueAnimator j2;
    public boolean j3;
    public prf k1;
    public float k2;
    public boolean k3;
    public int l1;
    public float l2;
    public q99 l3;
    public a8 m1;
    public float m2;
    public boolean m3;
    public hb8 n1;
    public int n2;
    public float n3;
    public TL_stories.PeerStories o1;
    public boolean o2;
    public boolean o3;
    public final ArrayList p1;
    public boolean p2;
    public float p3;
    public final ImageView q0;
    public final ArrayList q1;
    public boolean q2;
    public int q3;
    public final ImageView r0;
    public final lb8 r1;
    public boolean r2;
    public int r3;
    public final b6 s0;
    public final ms9 s1;
    public int s2;
    public int s3;
    public final n79 t0;
    public ArrayList t1;
    public final int t2;
    public t98 t3;
    public final ImageView u0;
    public int u1;
    public TextView u2;
    public float u3;
    public final w73 v0;
    public long v1;
    public n02 v2;
    public boolean v3;
    public final sfb w0;
    public boolean w1;
    public int w2;
    public n17 w3;
    public final na8 x0;
    public boolean x1;
    public int x2;
    public a8 x3;
    public acb y0;
    public boolean y1;
    public boolean y2;
    public a8 y3;
    public ek5 z0;
    public boolean z1;
    public y81 z2;
    public final im0 z3;

    /* JADX WARN: Multi-variable type inference failed */
    public nb8(Context context, final gib gibVar, lb8 lb8Var, w73 w73Var) {
        super(context, null);
        this.V0 = true;
        this.b1 = new ArrayList();
        this.l1 = -5;
        this.C1 = 1.0f;
        mb8 mb8Var = new mb8(this);
        this.I1 = mb8Var;
        this.k2 = -1.0f;
        this.l2 = -1.0f;
        this.m2 = -1.0f;
        this.t2 = ConnectionsManager.generateClassGuid();
        this.I2 = new tm(this);
        this.J2 = new tm(this);
        hj8 hj8Var = new hj8();
        this.R2 = hj8Var;
        this.Y2 = 1.0f;
        this.I3 = new t98(this, (byte) 0);
        this.K3 = new t98(this, (byte) 1);
        this.L3 = new ArrayList();
        this.M3 = new ArrayList();
        this.P3 = new y87(this, (byte) 8);
        this.Q3 = new tm(this);
        this.R3 = new tm(this);
        this.S3 = new tm(this);
        this.U3 = new Path();
        hj8Var.E = new nz3((Object) this, (byte) 25);
        z30 z30Var = new z30();
        z30Var.g = new ArrayList();
        this.G2 = z30Var;
        this.H2 = new bo((int[]) null);
        this.p1 = new ArrayList();
        this.q1 = new ArrayList();
        ul ulVar = new ul(this, (byte) 5);
        this.Y0 = ulVar;
        ulVar.B0 = false;
        ulVar.A1 = true;
        ulVar.y = true;
        ulVar.T(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.f3 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
        imageReceiver.T(3);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.h3 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.y = true;
        imageReceiver2.T(3);
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.Z0 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.y = true;
        imageReceiver3.T(0);
        ImageReceiver imageReceiver4 = new ImageReceiver(null);
        this.a1 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.y = true;
        imageReceiver4.T(0);
        ulVar.a = Arrays.asList(imageReceiver3, imageReceiver4);
        this.h1 = new oc0((rtb) null);
        this.D0 = gibVar;
        this.r1 = lb8Var;
        this.J1 = lb8Var.g;
        this.M1 = yg7.s1(xgc.t0).O1();
        lb8Var.l.setColor(-16777216);
        this.h2 = new Paint(1);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(687865855);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(352321535);
        this.v0 = w73Var;
        setClipChildren(false);
        qa8 qa8Var = new qa8(this, context, this.W0, w73Var, gibVar);
        this.d1 = qa8Var;
        zl0 zl0Var = new zl0(w73Var, wtb.Je, 0.8f);
        this.B3 = zl0Var;
        x25 x25Var = new x25();
        x25Var.a(lo2.f(0.2f, -16777216, -1));
        if (Build.VERSION.SDK_INT < 31 || !lka.e()) {
            this.A3 = null;
        } else {
            a35 a35Var = new a35(x25Var);
            this.A3 = a35Var;
            a35Var.l(ol.M(8.0f));
            x25Var = a35Var;
        }
        yoc yocVar = new yoc(this);
        im0 im0Var = new im0(x25Var, x25Var, x25Var);
        im0Var.h = yocVar;
        im0Var.i = this;
        this.z3 = im0Var;
        this.f2 = im0Var.c(this, zl0Var, false);
        gm0 c = im0Var.c(this, zl0Var, false);
        this.g2 = c;
        c.v(ol.M(32.0f));
        sa8 sa8Var = new sa8(this, context, lb8Var, gibVar);
        this.W0 = sa8Var;
        sa8Var.setClipChildren(false);
        this.e1 = new wx3(this.w2, sa8Var);
        sa8Var.addView(qa8Var, sye.c(-1.0f, -1));
        wa8 wa8Var = new wa8(this, getContext(), gibVar.E, gibVar, w73Var);
        this.E0 = wa8Var;
        wa8Var.b0.setOnClickListener(new u98(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.H0 = imageView;
        imageView.setImageDrawable(lb8Var.m);
        int M = ol.M(8.0f);
        imageView.setPadding(M, M, M, M);
        imageView.setOnClickListener(new u98(this, (byte) 2));
        imageView.setContentDescription(of6.M0(2131745174, null));
        d5f.a(imageView);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(lb8Var.n);
        imageView2.setPadding(M, M, M, M);
        na8 na8Var = new na8(this, getContext(), (byte) 1);
        this.J0 = na8Var;
        tn tnVar = this.L0;
        if (tnVar != null) {
            tnVar.setCallback(na8Var);
        }
        na8Var.setWillNotDraw(false);
        na8Var.setOnClickListener(new u98(this, (byte) 3));
        na8 na8Var2 = new na8(this, getContext(), (byte) 2);
        this.x0 = na8Var2;
        tn tnVar2 = this.K0;
        if (tnVar2 != null) {
            tnVar2.setCallback(na8Var2);
        }
        na8Var2.setWillNotDraw(false);
        byte b = 4;
        na8Var2.setOnClickListener(new u98(this, b));
        na8Var2.setOnLongClickListener(new v0(this, gibVar, b));
        acb acbVar = new acb(context, lb8Var);
        this.y0 = acbVar;
        acbVar.setPadding(M, M, M, M);
        na8Var2.addView(this.y0, sye.e(40, 40, 3));
        na8Var.addView(imageView2, sye.e(40, 40, 3));
        d5f.b(na8Var2, 0.3f, 5.0f);
        d5f.b(na8Var, 0.3f, 5.0f);
        final byte b2 = 1;
        ulVar.A1 = true;
        ulVar.p0(sa8Var);
        ms9 ms9Var = new ms9(10);
        this.s1 = ms9Var;
        sa8Var.setOutlineProvider(ms9Var);
        sa8Var.setClipToOutline(true);
        addView(sa8Var);
        kb8 kb8Var = new kb8(context, mb8Var);
        this.i1 = kb8Var;
        kb8Var.setOnClickListener(new View.OnClickListener(this) { // from class: v98
            public final /* synthetic */ nb8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                gib gibVar2 = gibVar;
                nb8 nb8Var = this.b;
                switch (b3) {
                    case 0:
                        if (!nb8Var.I1.h()) {
                            nb8Var.Z0(true);
                            break;
                        } else {
                            gibVar2.T();
                            if (!gib.D1) {
                                yg7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            nb8Var.s0.setContentDescription(of6.M0(!gib.D1 ? 2131748057 : 2131743490, null));
                            break;
                        }
                    default:
                        long j = xgc.h(nb8Var.w2).n;
                        long j2 = nb8Var.v1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                gibVar2.L(bw1.ga(j2));
                                break;
                            } else {
                                gibVar2.L(ProfileActivity.Q2(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = my6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", nb8Var.v1);
                            gibVar2.L(new cq6(j3, null));
                            break;
                        }
                }
            }
        });
        sa8Var.addView(kb8Var, sye.d(-1, -2.0f, 0, 0.0f, 17.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X0 = frameLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(150L);
        layoutTransition.disableTransitionType(2);
        layoutTransition.enableTransitionType(4);
        LinearLayout linearLayout = new LinearLayout(context);
        this.I0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.addView(imageView, sye.r(40, 40, 5));
        linearLayout.addView(na8Var, sye.r(40, 40, 5));
        linearLayout.addView(na8Var2, sye.r(40, 40, 5));
        addView(linearLayout, sye.d(-2, -2.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.q0 = imageView3;
        imageView3.setImageDrawable(lb8Var.q);
        imageView3.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        imageView3.setBackground(wtb.f0(-1, 1, -1));
        imageView3.setContentDescription(of6.M0(2131754834, null));
        sa8Var.addView(imageView3, sye.d(40, 40.0f, 53, 2.0f, 15.0f, 2.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        this.r0 = imageView4;
        imageView4.setImageDrawable(lb8Var.r);
        imageView4.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        imageView4.setBackground(wtb.f0(-1, 1, -1));
        imageView4.setContentDescription(of6.M0(2131754803, null));
        sa8Var.addView(imageView4, sye.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        imageView4.setOnClickListener(new nv7(gibVar, (byte) 8));
        imageView3.setOnClickListener(new uh(this, w73Var, gibVar, context, lb8Var, (byte) 11));
        b6 b6Var = new b6(context, (byte) 23);
        this.s0 = b6Var;
        sa8Var.addView(b6Var, sye.d(40, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        n79 n79Var = new n79(context);
        this.t0 = n79Var;
        n79Var.setPadding(ol.M(6.0f), ol.M(6.0f), ol.M(6.0f), ol.M(6.0f));
        b6Var.addView(n79Var);
        ImageView imageView5 = new ImageView(context);
        this.u0 = imageView5;
        imageView5.setPadding(ol.M(6.0f), ol.M(6.0f), ol.M(6.0f), ol.M(6.0f));
        imageView5.setImageDrawable(lb8Var.t);
        b6Var.addView(imageView5);
        imageView5.setVisibility(8);
        sfb sfbVar = new sfb(context);
        this.w0 = sfbVar;
        sfbVar.setOnClickListener(new u98(this, (byte) 0));
        sa8Var.addView(sfbVar, sye.d(60, 40.0f, 53, 2.0f, 15.0f, 42.0f, 0.0f));
        final byte b3 = 0;
        b6Var.setOnClickListener(new View.OnClickListener(this) { // from class: v98
            public final /* synthetic */ nb8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                gib gibVar2 = gibVar;
                nb8 nb8Var = this.b;
                switch (b32) {
                    case 0:
                        if (!nb8Var.I1.h()) {
                            nb8Var.Z0(true);
                            break;
                        } else {
                            gibVar2.T();
                            if (!gib.D1) {
                                yg7.e1().edit().putInt("taptostorysoundhint", 3).apply();
                            }
                            nb8Var.s0.setContentDescription(of6.M0(!gib.D1 ? 2131748057 : 2131743490, null));
                            break;
                        }
                    default:
                        long j = xgc.h(nb8Var.w2).n;
                        long j2 = nb8Var.v1;
                        if (j != j2) {
                            if (j2 <= 0) {
                                gibVar2.L(bw1.ga(j2));
                                break;
                            } else {
                                gibVar2.L(ProfileActivity.Q2(j2));
                                break;
                            }
                        } else {
                            Bundle j3 = my6.j(1, TeXSymbolParser.TYPE_ATTR);
                            j3.putLong("dialog_id", nb8Var.v1);
                            gibVar2.L(new cq6(j3, null));
                            break;
                        }
                }
            }
        });
        this.j1 = new xdb(this, lb8Var);
        sa8Var.addView(wa8Var, sye.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.G0 = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -16777216}));
        aa8 aa8Var = new aa8(this, context, gibVar, gibVar.w, view, frameLayout, gibVar);
        this.F0 = aa8Var;
        sa8Var.addView(view, sye.e(-1, ds7.d3, 87));
        sa8Var.addView(aa8Var, sye.d(-1, -1.0f, 0, 0.0f, 64.0f, 0.0f, 0.0f));
        sa8Var.addView(frameLayout, sye.d(-1, 100.0f, 0, 0.0f, 55.0f, 0.0f, 0.0f));
        int M2 = ol.M(20.0f);
        int o = lo2.o(-1, 100);
        b6Var.setBackground(wtb.i0(M2, M2, M2, M2, 0, o, o));
        int M3 = ol.M(20.0f);
        int o2 = lo2.o(-1, 100);
        imageView3.setBackground(wtb.i0(M3, M3, M3, M3, 0, o2, o2));
        int M4 = ol.M(20.0f);
        int o3 = lo2.o(-1, 100);
        imageView4.setBackground(wtb.i0(M4, M4, M4, M4, 0, o3, o3));
        int M5 = ol.M(20.0f);
        int o4 = lo2.o(-1, 100);
        imageView.setBackground(wtb.i0(M5, M5, M5, M5, 0, o4, o4));
        int M6 = ol.M(20.0f);
        int o5 = lo2.o(-1, 100);
        na8Var2.setBackground(wtb.i0(M6, M6, M6, M6, 0, o5, o5));
        int M7 = ol.M(20.0f);
        int o6 = lo2.o(-1, 100);
        na8Var.setBackground(wtb.i0(M7, M7, M7, M7, 0, o6, o6));
        hsb hsbVar = wa8Var.W;
        View m = hsbVar.m(context);
        ol.C2(m);
        addView(m);
        hsbVar.D = new us1(this, (byte) 2);
        hsbVar.Q(this);
    }

    public static void S0(vbb vbbVar, ImageReceiver imageReceiver, String str) {
        if (vbbVar.s) {
            imageReceiver.Y(null, null, cr5.g(vbbVar.f), str, null, null, null, 0L, null, null, 0);
        } else {
            imageReceiver.Z(cr5.g(vbbVar.e), str, null, null, null, 0L, null, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public k5 getAccountInstance() {
        return k5.a(this.w2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getHideInterfaceAlpha() {
        float f = 1.0f - this.I2.c;
        q9a q9aVar = this.D0.x;
        return (1.0f - (q9aVar == null ? 0.0f : q9aVar.f)) * f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getMessageMinPrice() {
        gib gibVar;
        if (!this.I1.f || (gibVar = this.D0) == null || gibVar.B0 == null || x0(true)) {
            return 0L;
        }
        return gibVar.B0.m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
    
        if (r3 == r10.Z1) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0(ViewGroup viewGroup, float f, float f2, boolean z) {
        ek5 ek5Var;
        z30 z30Var;
        ux uxVar;
        if (viewGroup != null) {
            ek5 ek5Var2 = this.z0;
            if ((ek5Var2 == null || !ek5Var2.W) && ((ek5Var = this.A0) == null || !ek5Var.W)) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        wa8 wa8Var = this.E0;
                        if (childAt == wa8Var) {
                            Rect rect = ol.Q;
                            childAt.getHitRect(rect);
                            if (rect.contains((int) f, (int) f2)) {
                                float top = f2 - childAt.getTop();
                                zcb zcbVar = wa8Var.b0;
                                if (zcbVar.x == 1.0f && !wa8Var.s0) {
                                    if (top > zcbVar.getTranslationY() + (wa8Var.r0.getTop() - wa8Var.getScrollY())) {
                                    }
                                }
                            }
                        }
                        Rect rect2 = ol.Q;
                        childAt.getHitRect(rect2);
                        if ((childAt != this.W0 || (z30Var = this.G2) == null || (uxVar = (ux) z30Var.e) == null || !A0(uxVar, f - childAt.getX(), f2 - childAt.getY(), z)) && (!childAt.isClickable() || !rect2.contains((int) f, (int) f2))) {
                            qa8 qa8Var = this.d1;
                            if (childAt == qa8Var && qa8Var.b == null && (f < ol.M(60.0f) || f > viewGroup.getMeasuredWidth() - ol.M(60.0f))) {
                                Matrix matrix = qa8Var.e;
                                float[] fArr = qa8Var.f;
                                for (int i2 = 0; i2 < qa8Var.getChildCount(); i2++) {
                                    View childAt2 = qa8Var.getChildAt(i2);
                                    if (childAt2 != qa8Var.d && (childAt2 instanceof vfb)) {
                                        childAt2.getMatrix().invert(matrix);
                                        fArr[0] = f;
                                        fArr[1] = f2;
                                        matrix.mapPoints(fArr);
                                        if (fArr[0] >= childAt2.getLeft() && fArr[0] <= childAt2.getRight() && fArr[1] >= childAt2.getTop() && fArr[1] <= childAt2.getBottom()) {
                                        }
                                    }
                                }
                            } else {
                                aa8 aa8Var = this.F0;
                                if (childAt == aa8Var) {
                                    mub mubVar = aa8Var.f;
                                    ru ruVar = aa8Var.c;
                                    mub mubVar2 = aa8Var.f;
                                    mubVar.getHitRect(rect2);
                                    if (!rect2.contains((int) ((f - aa8Var.getX()) - mubVar2.getX()), (int) ((f2 - aa8Var.getY()) - mubVar2.getY()))) {
                                        if (aa8Var.g0) {
                                            continue;
                                        } else if (!this.p2) {
                                            if (f2 <= aa8Var.r() + aa8Var.getY() && ruVar.F(f, (f2 - aa8Var.getY()) - ruVar.getY()) == null) {
                                            }
                                        }
                                    }
                                } else {
                                    if (this.p2) {
                                        if (childAt == this.V1 && f2 > rect2.top) {
                                        }
                                    }
                                    if (!z) {
                                        if (rect2.contains((int) f, (int) f2)) {
                                            if (!childAt.isClickable()) {
                                            }
                                            if (childAt.isEnabled()) {
                                            }
                                            fa8 fa8Var = this.V1;
                                            if (fa8Var != null && childAt == fa8Var.getRecordCircle()) {
                                            }
                                        }
                                    }
                                    if (childAt.isEnabled() && (childAt instanceof ViewGroup) && A0((ViewGroup) childAt, f - childAt.getX(), f2 - childAt.getY(), z)) {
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

    public final boolean B0(View view, MotionEvent motionEvent) {
        float x = getX();
        sa8 sa8Var = this.W0;
        float x2 = view.getX() + sa8Var.getX() + x;
        float y = view.getY() + sa8Var.getY() + getY();
        return motionEvent.getX() >= x2 && motionEvent.getX() <= x2 + ((float) view.getWidth()) && motionEvent.getY() >= y && motionEvent.getY() <= y + ((float) view.getHeight());
    }

    public final boolean C0() {
        pbb pbbVar;
        gib gibVar = this.D0;
        return (gibVar == null || (pbbVar = gibVar.O0) == null || pbbVar.e != 4) ? false : true;
    }

    public final boolean D0() {
        TLRPC.User X1;
        return C0() && (X1 = yg7.s1(this.w2).X1(Long.valueOf(this.D0.O0.d))) != null && X1.bot && X1.bot_can_edit;
    }

    public abstract boolean E0();

    public final void F0(ValueAnimator valueAnimator) {
        this.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = (-ol.M(8.0f)) * this.X3;
        kb8 kb8Var = this.i1;
        kb8Var.setTranslationY(f);
        kb8Var.setAlpha(1.0f - this.X3);
        float f2 = (-ol.M(8.0f)) * this.X3;
        ImageView imageView = this.q0;
        imageView.setTranslationY(f2);
        imageView.setAlpha(1.0f - this.X3);
        float f3 = (-ol.M(8.0f)) * this.X3;
        ImageView imageView2 = this.r0;
        imageView2.setTranslationY(f3);
        imageView2.setAlpha(1.0f - this.X3);
        float f4 = (-ol.M(8.0f)) * this.X3;
        b6 b6Var = this.s0;
        b6Var.setTranslationY(f4);
        b6Var.setAlpha((1.0f - this.X3) * this.Y2);
        na8 na8Var = this.Q1;
        if (na8Var != null) {
            na8Var.setTranslationY(ol.M(8.0f) * this.X3);
            this.Q1.setAlpha(1.0f - this.X3);
        }
        sfb sfbVar = this.w0;
        if (sfbVar != null) {
            sfbVar.setTranslationY((-ol.M(8.0f)) * this.X3);
            sfbVar.setAlpha(1.0f - this.X3);
        }
        this.E0.setAlpha(1.0f - this.X3);
        ib8 ib8Var = this.K1;
        float f5 = ib8Var == null ? 0.0f : ((xhb) ib8Var).d.W;
        float hideInterfaceAlpha = getHideInterfaceAlpha();
        na8 na8Var2 = this.x0;
        if (na8Var2 != null) {
            na8Var2.setAlpha((1.0f - this.X3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        ImageView imageView3 = this.H0;
        if (imageView3 != null) {
            imageView3.setAlpha((1.0f - this.X3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        na8 na8Var3 = this.J0;
        if (na8Var3 != null) {
            na8Var3.setAlpha((1.0f - this.X3) * (1.0f - f5) * hideInterfaceAlpha);
        }
        fa8 fa8Var = this.V1;
        if (fa8Var != null) {
            fa8Var.setAlpha(1.0f - this.X3);
            invalidate();
        }
        this.W0.invalidate();
    }

    public final void G0(ea9 ea9Var) {
        boolean z;
        TLRPC.Reaction reaction;
        mb8 mb8Var = this.I1;
        TL_stories.StoryItem storyItem = mb8Var.a;
        if (storyItem == null) {
            return;
        }
        TLRPC.Reaction reaction2 = storyItem.sent_reaction;
        boolean z2 = reaction2 != null;
        if (reaction2 != null && ea9Var == null) {
            d0();
            this.M1.i0(this.v1, mb8Var.a, null);
        } else if (ea9Var == null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(this.w2).r.get("❤");
            if (tL_availableReaction != null) {
                this.j3 = false;
                TLRPC.Document document = tL_availableReaction.around_animation;
                String a = aa9.a();
                cr5 b = cr5.b(document);
                ImageReceiver imageReceiver = this.f3;
                imageReceiver.d0(b, a, null, null, null, 0);
                if (imageReceiver.y() != null) {
                    imageReceiver.y().J(0, false, true);
                }
                this.k3 = true;
                this.M1.i0(this.v1, mb8Var.a, ea9.c(tL_availableReaction));
            }
        } else {
            d0();
            this.M1.i0(this.v1, mb8Var.a, ea9Var);
        }
        TL_stories.StoryItem storyItem2 = mb8Var.a;
        na8 na8Var = this.x0;
        if (storyItem2 == null || (reaction = storyItem2.sent_reaction) == null) {
            this.y0.setReaction(null);
            na8Var.setContentDescription(of6.M0(2131754846, null));
            z = false;
        } else {
            z2 = !z2;
            this.y0.setReaction(ea9.d(reaction));
            na8Var.setContentDescription(of6.M0(2131754845, null));
            try {
                performHapticFeedback(3);
            } catch (Exception unused) {
            }
            z = true;
        }
        if (this.x1 && z2) {
            TL_stories.StoryItem storyItem3 = mb8Var.a;
            if (storyItem3.views == null) {
                storyItem3.views = new TL_stories.TL_storyViews();
            }
            TL_stories.StoryViews storyViews = mb8Var.a.views;
            int i = storyViews.reactions_count + (z ? 1 : -1);
            storyViews.reactions_count = i;
            if (i < 0) {
                storyViews.reactions_count = 0;
            }
        }
        TL_stories.StoryItem storyItem4 = mb8Var.a;
        ha9.b(reaction2, storyItem4.sent_reaction, storyItem4.views);
        k1(true);
    }

    public final void H0() {
        wd6 wd6Var;
        if (this.H3 == null) {
            gib gibVar = this.D0;
            if (gibVar != null && (wd6Var = gibVar.B0) != null) {
                if (wd6Var.s == null ? false : !r1.messages_enabled) {
                    return;
                }
            }
            TLRPC.TL_channels_sendAsPeers L1 = yg7.s1(this.w2).L1(this.v1, true);
            this.H3 = L1;
            fa8 fa8Var = this.V1;
            if (fa8Var == null || L1 == null) {
                return;
            }
            fa8Var.H2(true);
        }
    }

    public final boolean I0() {
        fa8 fa8Var = this.V1;
        if (fa8Var == null) {
            return false;
        }
        boolean z = fa8Var.o3;
        if (z) {
            fa8Var.h2();
        }
        ol.e3(new t98(this, (byte) 5), 300L);
        return z;
    }

    public final void J0() {
        long j;
        z98 z98Var;
        ky0 ky0Var;
        int i;
        yg7.e1().edit().putInt("taptostoryhighlighthint", 3).apply();
        TLRPC.TL_textWithEntities textWithEntities = this.V1.getTextWithEntities();
        long e = xgc.h(this.w2).e();
        TLRPC.Peer l = this.D0.B0.l();
        if (l != null) {
            e = uh3.n(l);
        }
        Context context = getContext();
        int i2 = this.w2;
        String r = uh3.r(i2, this.v1);
        long messageMinPrice = getMessageMinPrice();
        long j2 = this.E3;
        z98 z98Var2 = new z98(this, (byte) 0);
        w73 w73Var = new w73();
        ky0 ky0Var2 = new ky0(1, (rtb) w73Var, context, false);
        ky0Var2.F();
        ky0Var2.u0 = false;
        LinearLayout j3 = cn9.j(context, 1);
        ky0Var2.N = j3;
        int[] iArr = yg7.s1(i2).U3;
        CharSequence j0 = s87.j0(textWithEntities, false, false, new TextPaint());
        if (j0 instanceof Spannable) {
            Spannable spannable = (Spannable) j0;
            j = j2;
            z98Var = z98Var2;
            ky0Var = ky0Var2;
            i = ((om[]) spannable.getSpans(0, j0.length(), om.class)).length + ((px3[]) spannable.getSpans(0, j0.length(), px3.class)).length;
        } else {
            j = j2;
            z98Var = z98Var2;
            ky0Var = ky0Var2;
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
        View a61Var = new a61(null, context, true);
        md6 md6Var = new md6();
        md6Var.c = e;
        md6Var.f = textWithEntities;
        md6Var.g = jArr[0];
        hd6 hd6Var = new hd6(i2, context, true);
        LinearLayout j4 = cn9.j(context, 0);
        gd gdVar = new gd(context, of6.M0(2131748557, null), w73Var);
        j4.addView(gdVar, sye.q(-1, -1, 1.0f, ds7.w1, 0, 0, 5, 0));
        gd gdVar2 = new gd(context, of6.M0(2131748558, null), w73Var);
        j4.addView(gdVar2, sye.q(-1, -1, 1.0f, ds7.w1, 5, 0, 5, 0));
        gd gdVar3 = new gd(context, of6.M0(2131748559, null), w73Var);
        j4.addView(gdVar3, sye.q(-1, -1, 1.0f, ds7.w1, 5, 0, 0, 0));
        wj5 wj5Var = new wj5(context, w73Var, r6);
        z98 z98Var3 = z98Var;
        pic[] picVarArr = {new vj5(jArr, a61Var, new mo2[1], md6Var, hd6Var, i2, gdVar, gdVar2, gdVar3, wj5Var, new boolean[]{true}, (byte) 0)};
        hd6Var.set(md6Var);
        int i6 = 9;
        int[] iArr3 = {1, 50, 100, 500, 1000, 2000, 5000, 7500, 10000};
        int f = yg7.s1(i2).l4.V2.f();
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
        if (arrayList.isEmpty() || ((Integer) z00.g(1, arrayList)).intValue() < f) {
            arrayList.add(Integer.valueOf(f));
        }
        int[] iArr5 = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr5[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        wj5Var.f0 = iArr5;
        wj5Var.setValue((int) jArr[0]);
        j3.addView(wj5Var, sye.k(0.0f, -52.0f, 0.0f, -42.0f, -1, -2));
        picVarArr[0].a(Integer.valueOf((int) jArr[0]));
        j3.addView(j4, sye.k(16.0f, 0.0f, 16.0f, 0.0f, -1, 56));
        int i10 = wtb.j5;
        TextView b = t6f.b(context, 20.0f, i10, true, w73Var);
        cn9.q(b, 17, null, 2131748554);
        j3.addView(b, sye.k(42.0f, 18.0f, 42.0f, 9.0f, -1, -2));
        TextView b2 = t6f.b(context, 14.0f, i10, false, w73Var);
        b2.setGravity(17);
        cn9.r(null, null, 2131748555, new Object[]{r}, b2);
        j3.addView(b2, sye.k(42.0f, 0.0f, 42.0f, 0.0f, -1, -2));
        j3.addView(hd6Var, sye.t(-2, -2, 17, 42, 22, 42, 20));
        j3.addView(a61Var, sye.k(16.0f, 0.0f, 16.0f, 12.0f, -1, 48));
        ky0Var.show();
        a61Var.setOnClickListener(new tz4(z98Var3, jArr, ky0Var, (byte) 4));
    }

    public final void K0() {
        mb8 mb8Var = this.I1;
        if (mb8Var.a == null) {
            return;
        }
        TL_stories.TL_stories_exportStoryLink tL_stories_exportStoryLink = new TL_stories.TL_stories_exportStoryLink();
        tL_stories_exportStoryLink.id = mb8Var.a.id;
        tL_stories_exportStoryLink.peer = yg7.s1(this.w2).j1(this.v1);
        ConnectionsManager.getInstance(this.w2).sendRequest(tL_stories_exportStoryLink, new ma8());
    }

    public final void L0() {
        if (this.V1 == null) {
            return;
        }
        l0();
        this.C2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.C2.X0(-1, true);
        d51 d51Var = this.C2;
        d51Var.a1 = this.v1;
        d51Var.v0();
        this.C2.j0().setText(this.V1.getFieldText());
        ((xhb) this.K1).h(this.C2);
    }

    public final void M0() {
        Bundle bundle = new Bundle();
        long j = this.v1;
        if (j < 0) {
            bundle.putLong("chat_id", -j);
        } else {
            bundle.putLong("user_id", j);
        }
        TLRPC.Dialog S0 = yg7.s1(this.w2).S0(this.v1);
        if (S0 != null) {
            bundle.putInt("message_id", S0.top_message);
        }
        this.D0.L(new bw1(bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e0, code lost:
    
        if (((tv9) r5).U == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        if (((mv9) r5).b0 == r8) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N0(long j) {
        TLRPC.Document document;
        Uri uri;
        TLRPC.Document document2;
        wd6 wd6Var;
        rj8 rj8Var;
        rj8 rj8Var2;
        if (!this.E1) {
            this.G2.e = null;
            return;
        }
        mb8 mb8Var = this.I1;
        if (!mb8Var.f) {
            if (!mb8Var.e) {
                ue4.b("PeerStoriesView.requestVideoPlayer(" + j + "): null, not a video");
                ((xhb) this.K1).c(null, null, 0L, this.G2);
                z30 z30Var = this.G2;
                z30Var.e = null;
                z30Var.a = false;
                return;
            }
            if (mb8Var.c() == null || !new File(this.I1.c()).exists()) {
                TL_stories.StoryItem storyItem = this.I1.a;
                if (storyItem != null) {
                    storyItem.dialogId = this.v1;
                    try {
                        document2 = wbb.B(this.w2, storyItem);
                        try {
                            TL_stories.StoryItem storyItem2 = this.I1.a;
                            if (storyItem2.fileReference == 0) {
                                storyItem2.fileReference = pe4.H(this.w2).G(this.I1.a);
                            }
                            StringBuilder sb = new StringBuilder("?account=");
                            sb.append(this.w2);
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
                            sb.append(this.I1.a.fileReference);
                            sb.append("&name=");
                            sb.append(URLEncoder.encode(pe4.C(document2), "UTF-8"));
                            sb.append("&reference=");
                            byte[] bArr = document2.file_reference;
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            sb.append(Utilities.f(bArr));
                            sb.append("&sid=");
                            sb.append(this.I1.a.id);
                            sb.append("&did=");
                            sb.append(this.I1.a.dialogId);
                            Uri parse = Uri.parse("tg://" + pe4.s(null, document2) + sb.toString());
                            ue4.b("StoryViewer requestVideoPlayer(" + j + "): playing from " + parse);
                            this.L2 = (long) (s87.H0(document2) * 1000.0d);
                            uri = parse;
                            document = document2;
                        } catch (Exception unused) {
                            document = document2;
                            uri = null;
                            if (uri == null) {
                            }
                            ((xhb) this.K1).c(document, uri, j, this.G2);
                            this.W0.invalidate();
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
                Uri fromFile = Uri.fromFile(new File(this.I1.c()));
                ue4.b("StoryViewer requestVideoPlayer(" + j + "): playing from attachPath " + fromFile);
                this.L2 = 0L;
                uri = fromFile;
                document = null;
            }
            if (uri == null) {
                ue4.b("PeerStoriesView.requestVideoPlayer(" + j + "): playing from null?");
            }
            ((xhb) this.K1).c(document, uri, j, this.G2);
            this.W0.invalidate();
            return;
        }
        ib8 ib8Var = this.K1;
        TL_stories.StoryItem storyItem3 = mb8Var.a;
        long j2 = this.v1;
        int i = storyItem3.id;
        TLRPC.TL_messageMediaVideoStream tL_messageMediaVideoStream = (TLRPC.TL_messageMediaVideoStream) storyItem3.media;
        boolean z = tL_messageMediaVideoStream.rtmp_stream;
        TLRPC.InputGroupCall inputGroupCall = tL_messageMediaVideoStream.call;
        z30 z30Var2 = this.G2;
        xhb xhbVar = (xhb) ib8Var;
        xhbVar.i(true, true);
        wd6 wd6Var2 = xhbVar.d.B0;
        if (wd6Var2 == null || wd6Var2.b != j2 || !wd6Var2.i(inputGroupCall)) {
            xd6 xd6Var = xhbVar.d.E0;
            if (xd6Var != null) {
                xd6Var.e(j2, null);
                xd6 xd6Var2 = xhbVar.d.E0;
                xd6Var2.getClass();
                ysb ysbVar = xd6Var2.c;
                if (ysbVar != null) {
                    ysbVar.a();
                }
                de6 de6Var = xd6Var2.e;
                if (de6Var != null) {
                    if (de6Var.d != 0 || de6Var.e != 0) {
                        de6Var.e = 0;
                        de6Var.d = 0;
                        de6Var.requestLayout();
                    }
                    y81 y81Var = xd6Var2.f;
                    y81Var.c = null;
                    y81Var.invalidate();
                }
                xd6Var2.y = false;
                xd6Var2.f(false, false);
            }
            ae6 ae6Var = ae6.E;
            if (ae6Var == null || ae6Var.b == null || (rj8Var2 = ae6Var.a) == null || !rj8Var2.g() || !ae6Var.b.i(inputGroupCall)) {
                wd6Var = null;
            } else {
                wd6Var = ae6Var.b;
                if (ae6Var.a != null) {
                    oj8 oj8Var = ae6Var.e;
                    ae6Var.e = null;
                    zd6 zd6Var = ae6Var.d;
                    if (zd6Var != null) {
                        zd6Var.a = null;
                    }
                    ce6 ce6Var = ae6Var.f;
                    ae6Var.f = null;
                    ae6Var.a.a(new t65(oj8Var, ce6Var, (byte) 8));
                }
            }
            gib gibVar = xhbVar.d;
            wd6 wd6Var3 = gibVar.B0;
            if (wd6Var3 != null && wd6Var3 != wd6Var) {
                if (wd6Var3.n || ae6.a(wd6Var3)) {
                    if (wd6Var == null) {
                        gib gibVar2 = xhbVar.d;
                        xd6 xd6Var3 = gibVar2.E0;
                        wd6 wd6Var4 = gibVar2.B0;
                        if (wd6Var4 instanceof tv9) {
                            de6 de6Var2 = xd6Var3.e;
                            if (de6Var2 != null) {
                            }
                        } else if (wd6Var4 instanceof mv9) {
                            ysb ysbVar2 = xd6Var3.c;
                            if (ysbVar2 == null) {
                                ysbVar2 = null;
                            }
                            if (ysbVar2 != null) {
                            }
                        } else {
                            xd6Var3.getClass();
                        }
                    }
                    xhbVar.d.B0.d();
                } else {
                    xhbVar.d.B0.h();
                }
                gibVar = xhbVar.d;
                gibVar.B0 = null;
            }
            if (wd6Var != null) {
                gibVar.B0 = wd6Var;
            }
            ae6 ae6Var2 = ae6.E;
            if (ae6Var2 != null && (rj8Var = ae6Var2.a) != null && rj8Var.g()) {
                ae6Var2.a.b();
            }
            gib gibVar3 = xhbVar.d;
            fib fibVar = gibVar3.A0;
            if (fibVar != null) {
                fibVar.release(null);
                gibVar3 = xhbVar.d;
                gibVar3.A0 = null;
            }
            z30 z30Var3 = gibVar3.G0;
            if (z30Var3 != null) {
                z30Var3.c = null;
                z30Var3.b = null;
                z30Var3.a = false;
                z30Var3.e = null;
                z30Var3.f = null;
                z30Var3.d = null;
                z30Var3.m();
                gibVar3 = xhbVar.d;
                gibVar3.G0 = null;
            }
            if (gibVar3.B0 == null) {
                wd6 wd6Var5 = wd6.N;
                if (wd6Var5 == null || !wd6Var5.i(inputGroupCall)) {
                    gib gibVar4 = xhbVar.d;
                    gibVar4.B0 = wd6.g(xhbVar.c, gibVar4.h, storyItem3, j2, i, z, inputGroupCall, false, false);
                } else {
                    xhbVar.d.B0 = wd6.N;
                }
            }
            gib gibVar5 = xhbVar.d;
            gibVar5.E0.a(gibVar5.B0);
            gib gibVar6 = xhbVar.d;
            wd6 wd6Var6 = gibVar6.B0;
            ae6 ae6Var3 = ae6.E;
            if (ae6Var3 == null) {
                ae6Var3 = new ae6();
                ae6.E = ae6Var3;
            }
            rj8 rj8Var3 = ae6Var3.a;
            if (rj8Var3 != null && rj8Var3.f()) {
                rj8 rj8Var4 = ae6Var3.a;
                if (rj8Var4.c != 0) {
                    if (ae6Var3.b != wd6Var6) {
                        rj8Var4.b();
                    }
                    gib gibVar7 = xhbVar.d;
                    gibVar7.G0 = z30Var2;
                    z30Var2.a = false;
                    z30Var2.e = gibVar7.z0;
                    z30Var2.f = gibVar7.E0.getVideoTextureView();
                    gib gibVar8 = xhbVar.d;
                    z30 z30Var4 = gibVar8.G0;
                    xd6 xd6Var4 = gibVar8.E0;
                    xd6Var4.getClass();
                    z30Var4.d = null;
                    z30Var4.b = gibVar8.B0;
                    xd6Var4.e(j2, z30Var4);
                    xhbVar.d.G0.m();
                }
            }
            ae6Var3.c = gibVar6;
            ae6Var3.c(wd6Var6);
            rj8 rj8Var5 = ae6Var3.a;
            if (rj8Var5 == null || !rj8Var5.f()) {
                ae6Var3.a = ee3.b().h(ae6Var3);
            }
            yd6 yd6Var = ae6Var3.w;
            LaunchActivity launchActivity = LaunchActivity.H1;
            LaunchActivity launchActivity2 = ae6Var3.x;
            if (launchActivity2 != launchActivity) {
                if (launchActivity2 != null) {
                    launchActivity2.a1.remove(yd6Var);
                }
                ae6Var3.x = launchActivity;
                if (launchActivity != null) {
                    launchActivity.a1.add(yd6Var);
                }
            }
            ae6Var3.a.e();
            gib gibVar72 = xhbVar.d;
            gibVar72.G0 = z30Var2;
            z30Var2.a = false;
            z30Var2.e = gibVar72.z0;
            z30Var2.f = gibVar72.E0.getVideoTextureView();
            gib gibVar82 = xhbVar.d;
            z30 z30Var42 = gibVar82.G0;
            xd6 xd6Var42 = gibVar82.E0;
            xd6Var42.getClass();
            z30Var42.d = null;
            z30Var42.b = gibVar82.B0;
            xd6Var42.e(j2, z30Var42);
            xhbVar.d.G0.m();
        }
        this.W0.invalidate();
    }

    public final void O0() {
        mb8 mb8Var = this.I1;
        TL_stories.StoryItem storyItem = mb8Var.a;
        if ((storyItem == null && mb8Var.b == null) || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        File f = mb8Var.f();
        boolean z = mb8Var.e;
        if (f == null || !f.exists()) {
            X0();
            return;
        }
        MediaController.f0(f.toString(), getContext(), z ? 1 : 0, null, null, new sa((byte) 4, this, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P0(Uri uri) {
        TL_stories.StoryItem storyItem;
        String str;
        int indexOf;
        Uri parse;
        String str2;
        if (uri == null || (storyItem = this.I1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        String uri2 = uri.toString();
        boolean z = true;
        if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
            try {
                str = uri2.split("/1/")[1];
                indexOf = str.indexOf("/ACTUAL");
            } catch (Exception e) {
                ue4.g(e, true);
            }
            if (indexOf != -1) {
                parse = Uri.parse(URLDecoder.decode(str.substring(0, indexOf), "UTF-8"));
                String T0 = ol.T0(parse);
                if (d21.b) {
                    if (T0 == null) {
                        String uri3 = parse.toString();
                        String p = MediaController.p(-1L, parse, "file");
                        if (p == null) {
                            W0();
                            return;
                        }
                        str2 = uri3;
                        T0 = p;
                        z = false;
                        if (z) {
                            cda.S(getAccountInstance(), null, null, parse, null, null, this.v1, null, null, storyItem, null, true, null, null);
                            return;
                        } else {
                            cda.S(getAccountInstance(), T0, str2, null, null, null, this.v1, null, null, storyItem, null, true, null, null);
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
        String T02 = ol.T0(parse);
        if (d21.b) {
        }
        str2 = T02;
        if (z) {
        }
    }

    public final void Q0(long j, boolean z) {
        if (this.E1 != z) {
            this.E1 = z;
            n79 n79Var = this.t0;
            if (z) {
                if (this.D0.a && Build.VERSION.SDK_INT < 33) {
                    gib gibVar = ((xhb) this.K1).d;
                    gibVar.l1 = true;
                    gibVar.U();
                    y87 y87Var = this.P3;
                    ol.r(y87Var);
                    ol.e3(y87Var, 100L);
                }
                N0(j);
                f1();
                n79Var.setAnimation(this.r1.u);
                this.E1 = true;
                this.i1.a.getImageReceiver().v0(true, true);
                mb8 mb8Var = this.I1;
                if (mb8Var.a != null) {
                    ue4.b("StoryViewer displayed story dialogId=" + this.v1 + " storyId=" + mb8Var.a.id + " " + mb8Var.d());
                }
            } else {
                h0();
                n79Var.a();
                this.f1 = null;
                this.F2 = false;
                this.I2.e(true, 0.0f);
                this.W0.invalidate();
                invalidate();
                i0();
                gib gibVar2 = ((xhb) this.K1).d;
                gibVar2.I0 = false;
                gibVar2.U();
            }
            this.Y0.T(this.E1 ? 3 : 2);
            this.Z0.T(this.E1 ? 2 : 0);
            this.a1.T(this.E1 ? 2 : 0);
            if (this.w1 || this.x1) {
                wbb wbbVar = this.M1;
                long j2 = this.v1;
                boolean z2 = this.E1;
                zl6 zl6Var = wbbVar.m;
                ipc ipcVar = (ipc) zl6Var.f(j2);
                if (ipcVar == null) {
                    ipcVar = new ipc(wbbVar.a, j2, wbbVar);
                    zl6Var.k(j2, ipcVar);
                }
                ipcVar.b(z2);
            }
        }
    }

    public final void R0(int i, long j) {
        if (this.v1 != j) {
            mb8 mb8Var = this.I1;
            mb8Var.b = null;
            mb8Var.a = null;
        }
        this.v1 = j;
        this.t1 = null;
        g0(i);
        TL_stories.PeerStories peerStories = this.D0.Q0;
        wbb wbbVar = this.M1;
        boolean z = true;
        if (peerStories != null) {
            wbbVar.U(peerStories, true);
            return;
        }
        TL_stories.PeerStories x = wbbVar.x(j);
        if (x == null) {
            x = wbbVar.y(j);
        } else {
            z = false;
        }
        wbbVar.U(x, z);
    }

    public final void T0(long j, boolean z, boolean z2) {
        if (!z && j == this.F3 && this.G3 == z2) {
            return;
        }
        this.F3 = j;
        this.G3 = z2;
        kb8 kb8Var = this.i1;
        if (j < 0) {
            TLRPC.Chat M0 = yg7.s1(this.w2).M0(Long.valueOf(-j));
            cg0 cg0Var = kb8Var.b;
            cg0 cg0Var2 = kb8Var.b;
            cg0Var.l(ol.B2(M0 == null ? "" : M0.title), false);
            if (M0 == null || !M0.verified) {
                cg0Var2.i(null);
                return;
            }
            Drawable mutate = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate.setAlpha(ds7.d4);
            po2 po2Var = new po2(mutate, null);
            po2Var.x = true;
            int M = ol.M(16.0f);
            int M2 = ol.M(16.0f);
            po2Var.h = M;
            po2Var.n = M2;
            cg0Var2.i(po2Var);
            return;
        }
        if (this.w1 && !z2) {
            kb8Var.b.l(of6.M0(2131745356, null), false);
            kb8Var.b.i(null);
            return;
        }
        TLRPC.User X1 = yg7.s1(this.w2).X1(Long.valueOf(j));
        if (X1 == null || !X1.verified) {
            kb8Var.b.i(null);
        } else {
            Drawable mutate2 = getContext().getDrawable(R.drawable.verified_profile).mutate();
            mutate2.setAlpha(ds7.d4);
            po2 po2Var2 = new po2(mutate2, null);
            po2Var2.x = true;
            int M3 = ol.M(16.0f);
            int M4 = ol.M(16.0f);
            po2Var2.h = M3;
            po2Var2.n = M4;
            kb8Var.b.i(po2Var2);
        }
        if (X1 != null) {
            kb8Var.b.l(sx3.m(ol.B2(ix2.p(X1)), kb8Var.b.getPaint().getFontMetricsInt(), false, null, 0), false);
        } else {
            kb8Var.b.l(null, false);
        }
    }

    public final void U0(float f, float f2, q8a q8aVar) {
        this.g1 = f;
        this.u3 = 1.0f / f2;
        if (this.f1 != q8aVar) {
            this.f1 = q8aVar;
            if (q8aVar != null) {
                ImageReceiver imageReceiver = q8aVar.a;
                if (imageReceiver.n() != null) {
                    Bitmap copy = imageReceiver.n().copy(Bitmap.Config.ARGB_8888, false);
                    ul ulVar = this.Y0;
                    ulVar.d0 = null;
                    ulVar.a1.setShader(null);
                    ulVar.u0(new BitmapDrawable(copy));
                }
            }
        }
    }

    public final void V0(boolean z) {
        mb8 mb8Var = this.I1;
        if (mb8Var.a != null) {
            gib gibVar = this.D0;
            if (gibVar.f != null) {
                String b = mb8Var.b();
                if (!z) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", b);
                    LaunchActivity.H1.startActivityForResult(Intent.createChooser(intent, of6.M0(2131744489, null)), 500);
                    return;
                }
                la8 la8Var = new la8(this, gibVar.f.getContext(), b, b, yg7.s1(this.w2).j5() && (!(this.x1 || lhc.C(this.v1)) || ne2.t0(this.x1 ? yg7.s1(this.w2).M0(Long.valueOf(-this.v1)) : null)), new nv0(this.v0, (byte) 5));
                this.T2 = la8Var;
                la8Var.Z1 = true;
                TL_stories.StoryItem storyItem = mb8Var.a;
                storyItem.dialogId = this.v1;
                la8Var.w2 = storyItem;
                la8Var.j2 = new bo4((Object) this, (byte) 24);
                ((xhb) this.K1).h(la8Var);
            }
        }
    }

    public final void W0() {
        sa8 sa8Var = this.W0;
        w73 w73Var = this.v0;
        new b41(sa8Var, w73Var).t(of6.M0(2131743474, null), w73Var).j();
    }

    public final void X0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.v0, getContext());
        String M0 = of6.M0(R.string.AppName, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        alertDialog$Builder.j(of6.M0(2131747545, null), null);
        pdVar.U = of6.M0(2131746932, null);
        ((xhb) this.K1).h(pdVar);
    }

    public final void Y0(boolean z) {
        if (this.m3 != z) {
            mb8 mb8Var = this.I1;
            if (mb8Var.a != null) {
                this.m3 = z;
                byte b = 0;
                if (z) {
                    this.l3.setVisibility(0);
                }
                this.l3.setStoryItem(mb8Var.a);
                gib gibVar = ((xhb) this.K1).d;
                gibVar.p1 = z;
                gibVar.U();
                if (!z) {
                    if (this.l3.getReactionsWindow() != null) {
                        this.l3.getReactionsWindow().e();
                    }
                    this.l3.animate().alpha(0.0f).setDuration(150L).setListener(new da8(this, b)).start();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n3, z ? 1.0f : 0.0f);
                this.l3.setTransitionProgress(this.n3);
                ofFloat.addUpdateListener(new x98(this, (byte) 1));
                ofFloat.addListener(new ca8(this, z, b));
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(j63.g);
                ofFloat.start();
            }
        }
    }

    public final void Z0(boolean z) {
        if (this.A0 == null) {
            ek5 ek5Var = new ek5(getContext(), 1);
            ek5Var.o(1.0f, -56.0f);
            this.A0 = ek5Var;
            ek5Var.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
            this.W0.addView(this.A0, sye.d(-1, -2.0f, 55, 0.0f, 52.0f, 0.0f, 0.0f));
        }
        this.A0.u(of6.M0(z ? 2131744247 : 2131744097, null));
        this.A0.w();
    }

    public final void a1() {
        if (this.A1) {
            return;
        }
        byte b = 1;
        if (this.y1) {
            if (this.C3 != null && this.D3 != null) {
                i86.i1(new ov0(this, (byte) 9), this.C3, this.D3, this.v1, true);
                return;
            }
            gib gibVar = this.D0;
            if (gibVar != null) {
                gibVar.k1 = true;
                gibVar.U();
            }
            yg7.s1(this.w2).G0().a(this.v1, new z98(this, b));
            return;
        }
        fa8 fa8Var = this.V1;
        int i = -this.l1;
        this.l1 = i;
        ol.B3(i, fa8Var, null);
        vx0.E.a();
        String r = this.v1 >= 0 ? lhc.r(yg7.s1(this.w2).X1(Long.valueOf(this.v1))) : "";
        boolean L3 = yg7.s1(this.w2).L3();
        w73 w73Var = this.v0;
        sa8 sa8Var = this.W0;
        (L3 ? new b41(sa8Var, w73Var).Q(R.raw.star_premium_2, 36, ol.T2(of6.a0(null, null, 2131743399, r))) : new b41(sa8Var, w73Var).K(R.raw.star_premium_2, ol.T2(of6.a0(null, null, 2131743399, r)), of6.M0(2131743400, null), new t98(this, (byte) 11))).j();
    }

    public final boolean b1(boolean z) {
        if (this.D0.R0) {
            z = !z;
        }
        int i = this.D1;
        if (z) {
            if (i < getStoriesCount() - 1) {
                this.D1++;
                e1(false);
                return true;
            }
        } else if (i > 0) {
            this.D1 = i - 1;
            e1(false);
            return true;
        }
        return false;
    }

    public final void c0(boolean z) {
        nb8 currentPeerView;
        r rVar = this.D2;
        if (rVar != null) {
            rVar.f(false);
        }
        long j = this.v1;
        TL_stories.StoryItem storyItem = this.I1.a;
        gib gibVar = this.D0;
        gibVar.getClass();
        if (j != 0 && storyItem != null) {
            gib.E1.remove(j + (j >> 16) + (storyItem.id << 16));
        }
        this.c3 = true;
        whb whbVar = gibVar.o0;
        if (whbVar != null && (currentPeerView = whbVar.getCurrentPeerView()) != null) {
            currentPeerView.k0();
        }
        if (z) {
            t31 J = new b41(this.W0, this.v0).J(R.raw.forward, of6.M0(2131748226, null), of6.M0(2131743190, null), 5000, false, new t98(this, (byte) 4));
            J.s = false;
            J.k(false);
        }
        yg7.s1(this.w2).r0(this.v1, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c1(long j) {
        String str;
        boolean z;
        TLRPC.Chat chat;
        int i = this.w2;
        if (j > 0) {
            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(j));
            str = X1.first_name;
            z = X1.stories_hidden;
            chat = X1;
        } else {
            TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j));
            str = M0.title;
            z = M0.stories_hidden;
            chat = M0;
        }
        ol.e3(new st0(this, yg7.s1(this.w2), j, !z, str, chat), 200L);
    }

    public final void d0() {
        acb acbVar = this.y0;
        acbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new cl(acbVar, (byte) 1)).setDuration(150L).start();
        int M = ol.M(8.0f);
        acb acbVar2 = new acb(getContext(), this.r1);
        this.y0 = acbVar2;
        acbVar2.setPadding(M, M, M, M);
        this.y0.setAlpha(0.0f);
        this.y0.setScaleX(0.8f);
        this.y0.setScaleY(0.8f);
        this.y0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L);
        this.x0.addView(this.y0, sye.e(40, 40, 3));
        this.k3 = false;
    }

    public final void d1() {
        if (yg7.s1(this.w2).j5()) {
            File f = this.I1.f();
            if (f == null || !f.exists()) {
                X0();
                return;
            }
            la8 la8Var = this.T2;
            if (la8Var != null) {
                la8Var.dismiss();
            }
            ol.e3(new t98(this, (byte) 8), 120L);
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wd6 wd6Var;
        int i3 = ds7.y5;
        gib gibVar = this.D0;
        boolean z = false;
        if (i == i3 || (i == ds7.A5 && gibVar.O0 == objArr[0])) {
            ib8 ib8Var = this.K1;
            if (ib8Var == null || !((xhb) ib8Var).d.H0) {
                if (this.E1) {
                    j1();
                    if (this.u1 == 0) {
                        if (this.y2) {
                            return;
                        }
                        this.y2 = true;
                        ((xhb) this.K1).j();
                        return;
                    }
                    int i4 = this.D1;
                    ArrayList arrayList = this.p1;
                    int size = arrayList.size();
                    ArrayList arrayList2 = this.q1;
                    if (i4 >= arrayList2.size() + size) {
                        this.D1 = (arrayList2.size() + arrayList.size()) - 1;
                    }
                    e1(false);
                    if (this.w1 || this.x1) {
                        k1(true);
                    }
                }
                TL_stories.PeerStories peerStories = gibVar.Q0;
                if (peerStories != null) {
                    this.M1.U(peerStories, true);
                } else {
                    long j = this.v1;
                    if (j != 0) {
                        wbb wbbVar = this.M1;
                        TL_stories.PeerStories x = wbbVar.x(j);
                        if (x == null) {
                            x = wbbVar.y(j);
                            z = true;
                        }
                        wbbVar.U(x, z);
                    }
                }
                a8 a8Var = this.m1;
                if (a8Var != null) {
                    a8Var.animate().alpha((this.M1.L(this.v1) && this.I1.e && !lka.b()) ? 0.5f : 1.0f).start();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ds7.n3) {
            e1(false);
            return;
        }
        if (i == ds7.l4) {
            this.E0.b0.invalidate();
            return;
        }
        if (i == ds7.G5) {
            j0(true);
            return;
        }
        if (i == ds7.c3) {
            jy n = yg7.s1(this.w2).O1().n();
            if (n == null || !n.a(this.w2, 1) || this.K1 == null) {
                return;
            }
            ov0 ov0Var = new ov0(this, (byte) 9);
            Context X = ol.X(getContext());
            if (X == null) {
                X = LaunchActivity.H1;
            }
            ((xhb) this.K1).h(new i86(n.b(), this.w2, null, X, ov0Var));
            return;
        }
        if (i == ds7.j3) {
            TL_account.RequirementToContact O2 = yg7.s1(this.w2).O2(this.v1);
            boolean z2 = this.v1 >= 0 && !xgc.h(this.w2).p() && (O2 instanceof TL_account.requirementToContactPremium);
            if (this.z1 == z2 && this.B1 == uh3.j(O2)) {
                return;
            }
            this.z1 = z2;
            this.B1 = uh3.j(O2);
            e1(false);
            j0(true);
            return;
        }
        if (i == ds7.T) {
            Object obj = objArr[0];
            if ((obj instanceof TLRPC.ChatFull) && this.v1 == (-((TLRPC.ChatFull) obj).id)) {
                e1(false);
                return;
            }
            return;
        }
        if (i != ds7.F2) {
            if (i == ds7.E && ((Boolean) objArr[2]).booleanValue()) {
                H0();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        if (gibVar == null || (wd6Var = gibVar.B0) == null || wd6Var.j() != longValue) {
            return;
        }
        e1(false);
        fa8 fa8Var = this.V1;
        if (fa8Var != null) {
            fa8Var.Q(true);
            this.V1.H2(true);
            j0(true);
        }
        aa8 aa8Var = this.F0;
        if (aa8Var != null) {
            wd6 wd6Var2 = aa8Var.Q;
            if (aa8Var.I != (wd6Var2 != null ? wd6Var2.m() : 0L)) {
                aa8Var.e.O(true);
            }
        }
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tx1 tx1Var;
        Canvas canvas2;
        tn tnVar;
        tn tnVar2;
        l1();
        if (this.x1 && (tnVar2 = this.K0) != null) {
            tnVar2.setBounds(0, 0, getMeasuredWidth(), ol.M(40.0f));
        }
        if (this.x1 && (tnVar = this.L0) != null) {
            tnVar.setBounds(0, 0, getMeasuredWidth(), ol.M(40.0f));
        }
        super.dispatchDraw(canvas);
        boolean z = this.o3;
        LinearLayout linearLayout = this.I0;
        na8 na8Var = this.x0;
        if (z) {
            float measuredWidth = (na8Var.getMeasuredWidth() / 2.0f) + na8Var.getX() + linearLayout.getX();
            float measuredHeight = (na8Var.getMeasuredHeight() / 2.0f) + na8Var.getY() + linearLayout.getY();
            int M = ol.M(24.0f);
            float f = M / 2.0f;
            float S1 = ol.S1(this.q3, measuredWidth - f, j63.g.getInterpolation(this.p3));
            float S12 = ol.S1(this.r3, measuredHeight - f, this.p3);
            int V1 = ol.V1(this.p3, this.s3, M);
            if (this.j3) {
                dm dmVar = this.i3;
                if (dmVar != null) {
                    float f2 = V1;
                    dmVar.setBounds((int) S1, (int) S12, (int) (S1 + f2), (int) (S12 + f2));
                    this.i3.draw(canvas);
                }
            } else {
                float f3 = V1;
                ImageReceiver imageReceiver = this.h3;
                imageReceiver.i0(S1, S12, f3, f3);
                imageReceiver.h(canvas, null);
            }
        }
        if (this.k3) {
            float measuredWidth2 = (na8Var.getMeasuredWidth() / 2.0f) + na8Var.getX() + linearLayout.getX();
            float measuredHeight2 = (na8Var.getMeasuredHeight() / 2.0f) + na8Var.getY() + linearLayout.getY();
            int M2 = ol.M(120.0f);
            if (this.j3) {
                fm fmVar = this.g3;
                if (fmVar != null) {
                    float f4 = M2 / 2.0f;
                    fmVar.e((int) (measuredWidth2 - f4), (int) (measuredHeight2 - f4), (int) (measuredWidth2 + f4), (int) (measuredHeight2 + f4));
                    this.g3.b(canvas);
                    if (this.g3.c()) {
                        this.g3.d(this);
                        this.g3 = null;
                        this.k3 = false;
                    }
                } else {
                    this.k3 = false;
                }
            } else {
                float f5 = M2;
                float f6 = f5 / 2.0f;
                float f7 = measuredWidth2 - f6;
                float f8 = measuredHeight2 - f6;
                ImageReceiver imageReceiver2 = this.f3;
                imageReceiver2.i0(f7, f8, f5, f5);
                imageReceiver2.h(canvas, null);
                if (imageReceiver2.y() != null && imageReceiver2.y().w()) {
                    this.k3 = false;
                }
            }
        }
        fa8 fa8Var = this.V1;
        if (fa8Var != null) {
            tx1 tx1Var2 = fa8Var.n2;
            tx1 tx1Var3 = fa8Var.o2;
            if (fa8Var.getAlpha() == 0.0f || (tx1Var = fa8Var.f1) == null || tx1Var.getParent() == null || fa8Var.f1.getVisibility() != 0) {
                return;
            }
            int save = canvas.save();
            canvas.translate(fa8Var.f1.getX() + tx1Var2.getX() + tx1Var3.getX() + fa8Var.getX(), fa8Var.f1.getY() + tx1Var2.getY() + tx1Var3.getY() + fa8Var.getY());
            if (fa8Var.getAlpha() != 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, fa8Var.getMeasuredWidth(), fa8Var.getMeasuredHeight(), (int) (fa8Var.getAlpha() * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            fa8Var.f1.draw(canvas2);
            canvas2.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a35 a35Var;
        float M;
        if (view == this.X2) {
            canvas.save();
            canvas.clipRect(0.0f, this.X2.getY(), getMeasuredWidth(), this.X2.getY() + this.X2.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        fa8 fa8Var = this.V1;
        Paint paint = this.h2;
        na8 na8Var = this.x0;
        lb8 lb8Var = this.r1;
        if (view == fa8Var) {
            float f = this.k2;
            mb8 mb8Var = this.I1;
            if (f > 0.0f && !mb8Var.f) {
                lb8Var.l.setAlpha((int) (f * 63.75f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), lb8Var.l);
            }
            RectF rectF = lb8Var.h;
            RectF rectF2 = lb8Var.i;
            RectF rectF3 = lb8Var.j;
            rectF.set(this.V1.getX(), this.V1.getY() + this.V1.getAnimatedTop() + ol.M(1.33f), this.V1.getX() + this.V1.getMeasuredWidth(), this.V1.getY() + this.V1.getMeasuredHeight());
            float M2 = ol.M(40.0f);
            if (mb8Var.f) {
                M = ol.M(46.0f);
                M2 = ol.M(46.0f);
                un7 un7Var = this.U1;
                if (un7Var != null && un7Var.getVisibility() == 0) {
                    M2 += ol.M(46.0f);
                }
            } else {
                if (this.M2) {
                    M2 += ol.M(46.0f);
                }
                if (this.N2 && this.x1) {
                    M2 += ol.M(46.0f);
                }
                if (na8Var != null && na8Var.getVisibility() == 0) {
                    M2 = (M2 - ol.M(40.0f)) + na8Var.getLayoutParams().width;
                }
                M = 0.0f;
            }
            rectF2.set(ol.M(10.0f) + M, ((this.V1.getY() + this.V1.getMeasuredHeight()) - ol.M(5.0f)) - ol.M(38.0f), (getMeasuredWidth() - ol.M(10.0f)) - M2, (this.V1.getY() + this.V1.getMeasuredHeight()) - ol.M(5.0f));
            this.V1.setTranslationX((1.0f - this.k2) * M);
            this.V1.getEditField().setTranslationY(ig4.A(1.0f, this.k2, -ol.M(2.0f), this.V1.getMeasuredHeight() > ol.M(50.0f) ? ((1.0f - this.k2) * (this.V1.getMeasuredHeight() - ol.M(50.0f))) + 0.0f : 0.0f));
            float M3 = ol.M(50.0f) / 2.0f;
            ol.W1(this.k2, rectF2, lb8Var.h, rectF3);
            gm0 gm0Var = this.f2;
            if (gm0Var != null) {
                gm0Var.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                gm0Var.s(M3);
                gm0Var.setAlpha((int) ((1.0f - this.X3) * (1.0f - this.l2) * 255.0f * getHideInterfaceAlpha()));
                gm0Var.draw(canvas);
            } else {
                canvas.drawRoundRect(rectF3, M3, M3, paint);
            }
            if (this.k2 < 0.5f) {
                canvas.save();
                canvas.clipRect(rectF3);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
        } else {
            if (fa8Var != null && fa8Var.V0(view)) {
                float M4 = ol.M(30.0f);
                RectF rectF4 = lb8Var.k;
                RectF rectF5 = lb8Var.k;
                rectF4.set(0.0f, view.getY() + ol.M(1.0f), getWidth(), ol.M(20.0f) + getHeight());
                this.U3.rewind();
                this.U3.addRoundRect(rectF5, M4, M4, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.U3);
                gm0 gm0Var2 = this.g2;
                if (gm0Var2 != null) {
                    gm0Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                    gm0Var2.t(M4, M4, M4, M4);
                    gm0Var2.setAlpha(ds7.d4);
                    gm0Var2.draw(canvas);
                } else {
                    canvas.drawRoundRect(rectF5, M4, M4, paint);
                }
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            if (view != this.Z1 || this.V1 == null) {
                if (view == this.l3) {
                    view.setTranslationY((this.I0.getY() + (na8Var.getY() + (-(r2.getMeasuredHeight() - this.l3.getPaddingBottom())))) - ol.M(18.0f));
                } else {
                    sa8 sa8Var = this.W0;
                    if (view == sa8Var && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (a35Var = this.A3) != null && !a35Var.r) {
                        RecordingCanvas i = a35Var.i(getMeasuredWidth(), getMeasuredHeight());
                        i.drawColor(lo2.f(0.2f, -16777216, -1));
                        i.translate(sa8Var.getX(), sa8Var.getY());
                        view.draw(i);
                        a35Var.j();
                    }
                }
            } else {
                view.setTranslationY(((this.V1.getY() + this.V1.getAnimatedTop()) + (-r2.getMeasuredHeight())) - ol.M(18.0f));
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e0(boolean z) {
        ValueAnimator valueAnimator = this.W3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X3, z ? 1.0f : 0.0f);
        this.W3 = ofFloat;
        ofFloat.addUpdateListener(new x98(this, (byte) 2));
        this.W3.addListener(new ca8(this, z, (byte) 1));
        this.W3.setDuration(420L);
        this.W3.setInterpolator(j63.h);
        this.W3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x092d, code lost:
    
        if (r1.g == (r6 == null && r6.translated && r6.translatedText != null && android.text.TextUtils.equals(r6.translatedLng, o9c.B0()))) goto L413;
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
    public final void e1(boolean z) {
        TL_stories.StoryItem storyItem;
        vbb vbbVar;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        dib dibVar;
        ImageReceiver imageReceiver;
        boolean z6;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        vbb vbbVar2;
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem4;
        vdb vdbVar;
        vdb vdbVar2;
        gib gibVar;
        boolean z7;
        fa8 fa8Var;
        vbb vbbVar3;
        t31 t31Var;
        TL_stories.StoryItem storyItem5;
        vbb vbbVar4;
        long j;
        byte b;
        byte b2;
        CharSequence charSequence;
        TL_stories.StoryItem storyItem6;
        int i2;
        wd6 wd6Var;
        TLRPC.MessageMedia messageMedia2;
        ek5 ek5Var;
        ek5 ek5Var2;
        pbb pbbVar;
        TL_stories.StoryItem storyItem7;
        CharSequence charSequence2;
        TL_stories.StoryItem storyItem8;
        mb8 mb8Var;
        ib8 ib8Var;
        boolean z8;
        LinearLayout linearLayout;
        fa8 fa8Var2;
        byte b3;
        fa8 fa8Var3;
        w02 w02Var;
        so2 so2Var;
        un7 un7Var;
        mb8 mb8Var2;
        TL_stories.StoryItem storyItem9;
        boolean z9;
        boolean z10;
        vbb vbbVar5;
        vbb vbbVar6;
        ek5 ek5Var3;
        int i3;
        ImageView imageView;
        ImageView imageView2;
        mb8 mb8Var3;
        TLRPC.Reaction reaction;
        TL_stories.StoryItem storyItem10;
        int i4;
        boolean z11;
        TL_stories.StoryItem storyItem11;
        int i5;
        wd6 wd6Var2;
        boolean z12;
        gib gibVar2;
        wd6 wd6Var3;
        String str;
        wd6 wd6Var4;
        int i6;
        TLRPC.GroupCall groupCall;
        BitmapDrawable bitmapDrawable;
        vbb vbbVar7;
        TLRPC.MessageMedia messageMedia3;
        pbb pbbVar2;
        if (this.p1.isEmpty() && this.q1.isEmpty()) {
            return;
        }
        this.P2 = true;
        mb8 mb8Var4 = this.I1;
        TL_stories.StoryItem storyItem12 = mb8Var4.a;
        vbb vbbVar8 = mb8Var4.b;
        String s = mcb.s();
        this.T0 = false;
        this.W2 = false;
        int i7 = this.D1;
        boolean z13 = this.N1;
        boolean z14 = this.O1;
        boolean z15 = this.P1;
        gib gibVar3 = this.D0;
        if (gibVar3 == null || (pbbVar2 = gibVar3.O0) == null || pbbVar2.e != 4) {
            storyItem = (i7 < 0 || i7 >= this.p1.size()) ? null : (TL_stories.StoryItem) this.p1.get(i7);
            int size = i7 - this.p1.size();
            vbbVar = (size < 0 || size >= this.q1.size()) ? null : (vbb) this.q1.get(size);
        } else {
            vbbVar = (i7 < 0 || i7 >= this.q1.size()) ? null : (vbb) this.q1.get(i7);
            int size2 = i7 - this.q1.size();
            storyItem = (size2 < 0 || size2 >= this.p1.size()) ? null : (TL_stories.StoryItem) this.p1.get(size2);
        }
        TL_stories.StoryItem storyItem13 = storyItem;
        this.I1.c = null;
        if (vbbVar != null) {
            this.O1 = false;
            boolean z16 = vbbVar.J;
            this.P1 = z16;
            this.N1 = !z16;
            ul ulVar = this.Y0;
            ulVar.B0 = false;
            ulVar.t1 = (short) 150;
            Bitmap bitmap = vbbVar.c.b1;
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                Utilities.blurBitmap(createBitmap, 3);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            } else {
                bitmapDrawable = null;
            }
            if (vbbVar.s || vbbVar.I) {
                i = i7;
                z2 = z13;
                z3 = z14;
                z4 = z15;
                vbbVar7 = vbbVar;
                this.Y0.Y(null, null, cr5.g(vbbVar7.f), s, null, null, bitmapDrawable, 0L, null, null, 0);
            } else {
                z3 = z14;
                i = i7;
                z2 = z13;
                z4 = z15;
                vbbVar7 = vbbVar;
                this.Y0.Y(null, null, cr5.g(vbbVar.e), s, null, null, bitmapDrawable, 0L, null, null, 0);
            }
            mb8 mb8Var5 = this.I1;
            mb8Var5.b = vbbVar7;
            mb8Var5.j = null;
            mb8Var5.i = null;
            mb8Var5.a = null;
            mb8Var5.d = false;
            mb8Var5.e = mb8Var5.j();
            TL_stories.StoryItem storyItem14 = mb8Var5.a;
            mb8Var5.f = (storyItem14 == null || (messageMedia3 = storyItem14.media) == null || !(messageMedia3 instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
            this.d1.d(null, oeb.a(vbbVar7.c), this.e1);
            this.O2 = false;
            this.N2 = false;
            this.M2 = false;
        } else {
            i = i7;
            z2 = z13;
            z3 = z14;
            z4 = z15;
            this.N1 = false;
            this.O1 = false;
            this.P1 = false;
            if (storyItem13 == null) {
                gib gibVar4 = this.D0;
                if (gibVar4 != null) {
                    gibVar4.o(true);
                    return;
                }
                return;
            }
            vbb s2 = this.M1.s(this.v1, storyItem13);
            if (s2 != null) {
                this.O1 = true;
                ul ulVar2 = this.Y0;
                ulVar2.B0 = false;
                ulVar2.t1 = this.c1 != null ? (short) 0 : (short) 150;
                boolean z17 = s2.s;
                String str2 = s2.f;
                if (z17) {
                    vbbVar2 = s2;
                    ulVar2.Z(null, null, cr5.g(str2), s, null, 0L, null, null, 0);
                } else {
                    vbbVar2 = s2;
                    ulVar2.Z(null, null, cr5.g(str2), s, null, 0L, null, null, 0);
                }
                mb8 mb8Var6 = this.I1;
                mb8Var6.b = vbbVar2;
                mb8Var6.j = null;
                mb8Var6.i = null;
                mb8Var6.a = null;
                mb8Var6.d = false;
                mb8Var6.e = mb8Var6.j();
                TL_stories.StoryItem storyItem15 = mb8Var6.a;
                mb8Var6.f = (storyItem15 == null || (messageMedia = storyItem15.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
                this.d1.d(null, oeb.a(vbbVar2.c), this.e1);
                this.I1.c = storyItem13;
                this.O2 = false;
                this.N2 = false;
                this.M2 = false;
            } else {
                TLRPC.MessageMedia messageMedia4 = storyItem13.media;
                boolean z18 = messageMedia4 != null && s87.J4(messageMedia4.getDocument());
                storyItem13.dialogId = this.v1;
                ul ulVar3 = this.Y0;
                ulVar3.B0 = z3;
                ulVar3.t1 = (short) 150;
                TLRPC.MessageMedia messageMedia5 = storyItem13.media;
                if (messageMedia5 instanceof TLRPC.TL_messageMediaUnsupported) {
                    this.W2 = true;
                    yg7.s1(this.w2).O1().o(storyItem13.id, this.v1);
                    z6 = z3;
                } else {
                    String str3 = storyItem13.attachPath;
                    if (str3 != null) {
                        if (messageMedia5 == null) {
                            z18 = str3.toLowerCase().endsWith(".mp4");
                        }
                        TLRPC.MessageMedia messageMedia6 = storyItem13.media;
                        if (z18) {
                            BitmapDrawable i8 = messageMedia6 != null ? br5.i(messageMedia6.getDocument().thumbs) : null;
                            if (storyItem13.firstFramePath != null) {
                                if (br5.z().F(cr5.g(storyItem13.firstFramePath).q(null, null, false) + "@" + s, false)) {
                                    z5 = z3;
                                    storyItem2 = storyItem13;
                                    this.Y0.Y(null, null, cr5.g(storyItem13.firstFramePath), s, null, null, i8, 0L, null, null, 0);
                                    storyItem13 = storyItem2;
                                }
                            }
                            z5 = z3;
                            storyItem2 = storyItem13;
                            this.Y0.Y(null, null, cr5.g(storyItem2.attachPath), s.concat("_pframe"), null, null, i8, 0L, null, null, 0);
                            storyItem13 = storyItem2;
                        } else {
                            z5 = z3;
                            TLRPC.Photo photo = messageMedia6 != null ? messageMedia6.photo : null;
                            BitmapDrawable i9 = photo != null ? br5.i(photo.sizes) : null;
                            ul ulVar4 = this.Y0;
                            String str4 = storyItem13.attachPath;
                            if (z5) {
                                ulVar4.Z(cr5.g(str4), s, cr5.g(storyItem13.firstFramePath), s, i9, 0L, null, null, 0);
                            } else {
                                ulVar4.Z(cr5.g(str4), s, null, null, i9, 0L, null, null, 0);
                            }
                        }
                    } else {
                        z5 = z3;
                        gib gibVar5 = this.D0;
                        Drawable t = ((gibVar5.O0 != null || gibVar5.N0) && (dibVar = gibVar5.t0) != null && (imageReceiver = dibVar.c) != null && dibVar.o == storyItem13.id) ? imageReceiver.t() : null;
                        storyItem13.dialogId = this.v1;
                        TLRPC.MessageMedia messageMedia7 = storyItem13.media;
                        if (z18) {
                            TLRPC.PhotoSize v = pe4.v(1000, messageMedia7.getDocument().thumbs);
                            if (t == null) {
                                t = br5.i(storyItem13.media.getDocument().thumbs);
                            }
                            this.Y0.Y(null, null, cr5.b(wbb.B(this.w2, storyItem13)), s.concat("_pframe"), cr5.c(v, storyItem13.media.getDocument()), s, t, 0L, null, storyItem13, 0);
                        } else {
                            TLRPC.Photo photo2 = messageMedia7 != null ? messageMedia7.photo : null;
                            if (photo2 == null || (arrayList = photo2.sizes) == null) {
                                z6 = z5;
                                this.Y0.f();
                            } else {
                                if (t == null) {
                                    t = br5.i(arrayList);
                                }
                                TLRPC.PhotoSize v2 = pe4.v(ConnectionsManager.DEFAULT_DATACENTER_ID, photo2.sizes);
                                pe4.v(800, photo2.sizes);
                                ul ulVar5 = this.Y0;
                                cr5 i10 = cr5.i(v2, photo2);
                                z6 = z5;
                                ulVar5.Y(null, null, i10, s, null, null, t, 0L, null, storyItem13, 0);
                            }
                        }
                    }
                    z6 = z5;
                }
                storyItem13.dialogId = this.v1;
                this.d1.c(z ? null : storyItem13, this.e1);
                this.I1.k(storyItem13);
                boolean z19 = (this.W2 || (storyItem3 = this.I1.a) == null || (storyItem3 instanceof TL_stories.TL_storyItemDeleted) || (storyItem3 instanceof TL_stories.TL_storyItemSkipped)) ? false : true;
                this.O2 = z19;
                this.M2 = z19;
                if (z19) {
                    z19 = this.I1.a() && this.I1.a.isPublic;
                    this.M2 = z19;
                }
                if (z19) {
                    TL_stories.StoryItem storyItem16 = this.I1.a;
                    z19 = storyItem16.pinned || !mcb.w(this.w2, storyItem16);
                    this.M2 = z19;
                }
                this.N2 = z19;
                if (z19 && this.x1) {
                    TLRPC.Chat M0 = yg7.s1(this.w2).M0(Long.valueOf(-this.v1));
                    this.N2 = M0 != null && ne2.t0(M0);
                }
                if (this.O2) {
                    boolean z20 = this.x1;
                    int i11 = this.w2;
                    if (z20) {
                        TLRPC.Chat M02 = yg7.s1(i11).M0(Long.valueOf(-this.v1));
                        this.O2 = (M02 == null || ne2.K(M02, false) == null) ? false : true;
                    } else {
                        TLRPC.User X1 = yg7.s1(i11).X1(Long.valueOf(this.v1));
                        this.O2 = (X1 == null || lhc.p(X1) == null || !this.I1.a.isPublic) ? false : true;
                    }
                }
                eu7.l0.c(new ut7(eu7.n(this.w2), this.v1, storyItem13.id, (byte) 1));
                storyItem4 = this.I1.a;
                if (storyItem4 != null && !z) {
                    this.D0.P0 = storyItem4.id;
                }
                this.D0.o0.A();
                this.S2 = true;
                if (!this.w1 || this.x1) {
                    k1(false);
                }
                mb8 mb8Var7 = this.I1;
                TL_stories.StoryItem storyItem17 = mb8Var7.a;
                vbb vbbVar9 = mb8Var7.b;
                boolean z21 = ((storyItem17 == null ? storyItem17.id : (vbbVar9 == null || (vdbVar = vbbVar9.c) == null) ? 0 : vdbVar.f) == (storyItem12 == null ? storyItem12.id : (vbbVar8 == null || (vdbVar2 = vbbVar8.c) == null) ? 0 : vdbVar2.f) && (vbbVar8 == null || storyItem17 == null || !TextUtils.equals(vbbVar8.e, storyItem17.attachPath))) ? false : true;
                boolean z22 = (z21 || (this.O1 == z6 && this.N1 == z2 && this.P1 == z4)) ? false : true;
                gibVar = this.D0;
                if (gibVar != null && (wd6Var4 = gibVar.B0) != null) {
                    i6 = this.J3;
                    groupCall = wd6Var4.s;
                    if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
                        z7 = true;
                        if ((vbbVar8 != null || (str = vbbVar8.e) == null || !str.equals(this.I1.c())) && (storyItem12 == null || (storyItem5 = this.I1.a) == null || storyItem12.id != storyItem5.id)) {
                            fa8Var = this.V1;
                            if (fa8Var != null) {
                                if (storyItem12 != null && !TextUtils.isEmpty(fa8Var.getEditField().getText())) {
                                    gib gibVar6 = this.D0;
                                    long j2 = storyItem12.dialogId;
                                    Editable text = this.V1.getEditField().getText();
                                    gibVar6.getClass();
                                    gib.N(j2, storyItem12, text);
                                }
                                zv3 editField = this.V1.getEditField();
                                gib gibVar7 = this.D0;
                                long j3 = this.v1;
                                TL_stories.StoryItem storyItem18 = this.I1.a;
                                gibVar7.getClass();
                                editField.setText(gib.y(j3, storyItem18));
                                boolean z23 = this.I1.f;
                                fa8 fa8Var4 = this.V1;
                                if (z23) {
                                    fa8Var4.G1(false, false, false);
                                } else {
                                    fa8Var4.G1(true, true, false);
                                }
                            }
                            if (this.I1.f) {
                                H0();
                            }
                            this.e1.c();
                            this.Q0 = 0L;
                            this.S0 = false;
                            vbbVar3 = this.I1.b;
                            if (vbbVar3 != null) {
                                p79 p79Var = this.i1.d;
                                if (p79Var != null) {
                                    p79Var.e(false, vbbVar3.h);
                                }
                                this.i1.a.invalidate();
                            } else if (!z22) {
                                this.i1.h = 0.0f;
                            }
                            sa8 sa8Var = this.W0;
                            t31Var = t31.x;
                            if (t31Var != null && t31Var.h == sa8Var) {
                                t31Var.b();
                            }
                            this.E0.J();
                            i0();
                            z7 = true;
                        }
                        if (!z7 || (vbbVar8 != null && this.I1.b == null)) {
                            this.i1.setOnSubtitleClick(null);
                            this.J3 = 0;
                            T0(this.v1, false, this.I1.f);
                            vbbVar4 = this.I1.b;
                            if (vbbVar4 != null) {
                                charSequence2 = vbbVar4.J ? of6.L0(2131750801) : mcb.u(this.i1.c[0], this.O1);
                            } else {
                                boolean C0 = C0();
                                mb8 mb8Var8 = this.I1;
                                if (C0) {
                                    TL_stories.StoryItem storyItem19 = mb8Var8.a;
                                    charSequence = "";
                                    if (storyItem19 != null && (messageMedia2 = storyItem19.media) != null) {
                                        if (messageMedia2.document != null) {
                                            charSequence2 = of6.X(r14.date);
                                        } else {
                                            if (messageMedia2.photo != null) {
                                                charSequence2 = of6.X(r11.date);
                                            }
                                        }
                                    }
                                    j = 0;
                                    b = 4;
                                    b2 = 2;
                                    if (charSequence != null) {
                                        gib gibVar8 = this.D0;
                                        if (gibVar8 != null && (pbbVar = gibVar8.O0) != null && (storyItem7 = this.I1.a) != null && pbbVar.m(storyItem7.id)) {
                                            if (!(charSequence instanceof SpannableStringBuilder)) {
                                                charSequence = new SpannableStringBuilder(charSequence);
                                            }
                                            SpannableString spannableString = new SpannableString("p ");
                                            spannableString.setSpan(new mo2(R.drawable.msg_pin_mini), 0, 1, 33);
                                            ((SpannableStringBuilder) charSequence).insert(0, (CharSequence) spannableString);
                                        }
                                        this.i1.b(charSequence, z22);
                                    }
                                    ek5Var = this.z0;
                                    if (ek5Var != null) {
                                        ek5Var.f(false);
                                    }
                                    ek5Var2 = this.A0;
                                    if (ek5Var2 != null) {
                                        ek5Var2.f(false);
                                    }
                                } else {
                                    TL_stories.StoryItem storyItem20 = mb8Var8.a;
                                    if (storyItem20 == null) {
                                        j = 0;
                                        b = 4;
                                        b2 = 2;
                                        charSequence = null;
                                    } else if (storyItem20.media instanceof TLRPC.TL_messageMediaVideoStream) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.L0(2131748568));
                                        spannableStringBuilder.setSpan(new ed6((byte) 1), 0, spannableStringBuilder.length(), 33);
                                        spannableStringBuilder.append((CharSequence) "  ");
                                        gib gibVar9 = this.D0;
                                        if (gibVar9 == null || (wd6Var = gibVar9.B0) == null) {
                                            i2 = 1;
                                        } else {
                                            TLRPC.GroupCall groupCall2 = wd6Var.s;
                                            i2 = 1;
                                            this.J3 = Math.max(1, groupCall2 == null ? 0 : groupCall2.participants_count);
                                        }
                                        spannableStringBuilder.append((CharSequence) of6.I(Math.max(i2, this.J3), "LiveStoryWatching"));
                                        charSequence2 = spannableStringBuilder;
                                    } else if (storyItem20.date == -1) {
                                        charSequence2 = of6.L0(2131752617);
                                    } else {
                                        b2 = 2;
                                        if (mb8Var8.g() != null) {
                                            vcb g = this.I1.g();
                                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                            j = 0;
                                            SpannableString spannableString2 = new SpannableString("r");
                                            spannableString2.setSpan(new mo2(R.drawable.mini_repost_story), 0, spannableString2.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) spannableString2).append((CharSequence) " ");
                                            if (g.b != null) {
                                                dd0 dd0Var = new dd0(15.0f, this.w2, this.i1.c[0]);
                                                SpannableString spannableString3 = new SpannableString("a");
                                                spannableString3.setSpan(dd0Var, 0, 1, 33);
                                                spannableStringBuilder2.append((CharSequence) spannableString3).append((CharSequence) " ");
                                                long longValue = g.b.longValue();
                                                int i12 = this.w2;
                                                if (longValue > 0) {
                                                    TLRPC.User X12 = yg7.s1(i12).X1(g.b);
                                                    dd0Var.e(X12);
                                                    spannableStringBuilder2.append((CharSequence) lhc.r(X12));
                                                } else {
                                                    TLRPC.Chat M03 = yg7.s1(i12).M0(Long.valueOf(-g.b.longValue()));
                                                    dd0Var.b(M03);
                                                    if (M03 != null) {
                                                        spannableStringBuilder2.append((CharSequence) M03.title);
                                                    }
                                                }
                                            } else {
                                                String str5 = this.I1.a.fwd_from.from_name;
                                                if (str5 != null) {
                                                    spannableStringBuilder2.append((CharSequence) str5);
                                                }
                                            }
                                            this.i1.setOnSubtitleClick(new qz5(this, g, (byte) 18));
                                            SpannableString spannableString4 = new SpannableString(".");
                                            or3 or3Var = new or3();
                                            or3Var.b = ol.M(1.5f);
                                            or3Var.c = 5.0f;
                                            spannableString4.setSpan(or3Var, 0, spannableString4.length(), 33);
                                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) spannableString4).append((CharSequence) " ").append((CharSequence) of6.P(this.I1.a.date));
                                            charSequence = spannableStringBuilder2;
                                            z22 = false;
                                            b = 4;
                                        } else {
                                            j = 0;
                                            if (!this.y1 || (storyItem6 = this.I1.a) == null || storyItem6.from_id == null) {
                                                b = 4;
                                                String X = of6.X(this.I1.a.date);
                                                String str6 = X;
                                                if (this.I1.a.edited) {
                                                    SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X);
                                                    or3 or3Var2 = new or3();
                                                    or3Var2.b = ol.M(1.5f);
                                                    or3Var2.c = 5.0f;
                                                    valueOf.append((CharSequence) " . ").setSpan(or3Var2, valueOf.length() - 2, valueOf.length() - 1, 0);
                                                    valueOf.append((CharSequence) of6.L0(2131751167));
                                                    str6 = valueOf;
                                                }
                                                charSequence = str6;
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                                dd0 dd0Var2 = new dd0(15.0f, this.w2, this.i1.c[0]);
                                                SpannableString spannableString5 = new SpannableString("a");
                                                spannableString5.setSpan(dd0Var2, 0, 1, 33);
                                                spannableStringBuilder3.append((CharSequence) spannableString5).append((CharSequence) " ");
                                                long n = uh3.n(this.I1.a.from_id);
                                                int i13 = this.w2;
                                                if (n > 0) {
                                                    TLRPC.User X13 = yg7.s1(i13).X1(Long.valueOf(n));
                                                    dd0Var2.e(X13);
                                                    spannableStringBuilder3.append((CharSequence) lhc.r(X13));
                                                } else {
                                                    TLRPC.Chat M04 = yg7.s1(i13).M0(Long.valueOf(-n));
                                                    dd0Var2.b(M04);
                                                    if (M04 != null) {
                                                        spannableStringBuilder3.append((CharSequence) M04.title);
                                                    }
                                                }
                                                b = 4;
                                                this.i1.setOnSubtitleClick(new kz(this, n, b));
                                                SpannableString spannableString6 = new SpannableString(".");
                                                or3 or3Var3 = new or3();
                                                or3Var3.b = ol.M(1.5f);
                                                or3Var3.c = 5.0f;
                                                spannableString6.setSpan(or3Var3, 0, spannableString6.length(), 33);
                                                spannableStringBuilder3.append((CharSequence) " ").append((CharSequence) spannableString6).append((CharSequence) " ").append((CharSequence) of6.P(this.I1.a.date));
                                                charSequence = spannableStringBuilder3;
                                                z22 = false;
                                            }
                                        }
                                    }
                                    if (charSequence != null) {
                                    }
                                    ek5Var = this.z0;
                                    if (ek5Var != null) {
                                    }
                                    ek5Var2 = this.A0;
                                    if (ek5Var2 != null) {
                                    }
                                }
                            }
                            j = 0;
                            charSequence = charSequence2;
                            b = 4;
                            b2 = 2;
                            if (charSequence != null) {
                            }
                            ek5Var = this.z0;
                            if (ek5Var != null) {
                            }
                            ek5Var2 = this.A0;
                            if (ek5Var2 != null) {
                            }
                        } else {
                            j = 0;
                            b = 4;
                            b2 = 2;
                        }
                        mb8 mb8Var9 = this.I1;
                        storyItem8 = mb8Var9.a;
                        if (storyItem12 == storyItem8 && vbbVar8 == mb8Var9.b) {
                        }
                        this.I1.l();
                        mb8Var = this.I1;
                        if ((!mb8Var.g || storyItem12 != mb8Var.a) && (ib8Var = this.K1) != null) {
                            gib gibVar10 = ((xhb) ib8Var).d;
                            gibVar10.Z0 = false;
                            gibVar10.U();
                        }
                        mb8 mb8Var10 = this.I1;
                        z8 = (mb8Var10.f || (gibVar2 = this.D0) == null || (wd6Var3 = gibVar2.B0) == null || !mb8Var10.i(wd6Var3.j()) || !this.D0.B0.e()) ? false : true;
                        if (z8 != this.A1) {
                            this.A1 = z8;
                            if (z8) {
                                r0();
                            }
                            if (this.a2 != null && (this.z1 || this.A1)) {
                                g1();
                            }
                            fa8 fa8Var5 = this.V1;
                            if (fa8Var5 != null) {
                                fa8Var5.setEnabled((!this.z1 || this.I1.f) && !this.A1);
                                z12 = true;
                                this.V1.H2(true);
                            } else {
                                z12 = true;
                            }
                            j0(z12);
                        }
                        linearLayout = this.a2;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(((!this.z1 || this.I1.f) && !this.A1) ? 8 : 0);
                        }
                        if (this.W2) {
                            v0();
                            s0();
                            this.U2.setVisibility(0);
                            this.V2.setVisibility(0);
                            this.O2 = false;
                            this.N2 = false;
                            this.M2 = false;
                            fa8 fa8Var6 = this.V1;
                            if (fa8Var6 != null) {
                                fa8Var6.setVisibility(8);
                            }
                            na8 na8Var = this.Q1;
                            if (na8Var != null) {
                                na8Var.setVisibility(8);
                            }
                            LinearLayout linearLayout2 = this.I0;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                        } else {
                            TLRPC.Chat M05 = this.v1 < j ? yg7.s1(this.w2).M0(Long.valueOf(-this.v1)) : null;
                            if (this.I1.f) {
                                if (this.V1 == null) {
                                    n0();
                                }
                                m0();
                                q0();
                                p0();
                                b3 = 0;
                                this.V1.setVisibility(0);
                            } else {
                                if ((lhc.C(this.v1) || C0()) && (fa8Var2 = this.V1) != null) {
                                    fa8Var2.setVisibility(8);
                                } else if (!this.w1 && ((!this.x1 || (this.y1 && (ne2.q(M05) || ne2.s0(M05)))) && (fa8Var3 = this.V1) != null)) {
                                    b3 = 0;
                                    fa8Var3.setVisibility(0);
                                }
                                b3 = 0;
                            }
                            fa8 fa8Var7 = this.V1;
                            if (fa8Var7 != null) {
                                fa8Var7.setOnSendButtonLongClick(this.I1.f ? new w98(this, b3) : null);
                                fa8 fa8Var8 = this.V1;
                                boolean z24 = this.I1.f;
                                x0(true);
                                fa8Var8.U1(z24);
                                this.V1.b2(this.I1.f && !x0(true) && (this.p2 || this.V1.X0), true);
                            }
                            if (this.z1 && this.a2 == null) {
                                r0();
                            }
                            if (this.a2 != null) {
                                if (this.z1 || this.A1) {
                                    g1();
                                }
                                this.a2.setVisibility(((!this.z1 || this.I1.f) && !this.A1) ? 8 : 0);
                            }
                            fa8 fa8Var9 = this.V1;
                            if (fa8Var9 != null) {
                                fa8Var9.setEnabled((!this.z1 || this.I1.f) && !this.A1);
                            }
                            na8 na8Var2 = this.Q1;
                            if (na8Var2 != null) {
                                na8Var2.setVisibility((!this.w1 || this.I1.f) ? 8 : 0);
                            }
                            FrameLayout frameLayout = this.U2;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            if (lhc.C(this.v1)) {
                                s0();
                                this.V2.setVisibility(0);
                            } else {
                                xb xbVar = this.V2;
                                if (xbVar != null) {
                                    xbVar.setVisibility(8);
                                }
                            }
                            LinearLayout linearLayout3 = this.I0;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(C0() ? 8 : 0);
                            }
                        }
                        w02Var = this.W1;
                        if (w02Var != null) {
                            fa8 fa8Var10 = this.V1;
                            w02Var.setVisibility((fa8Var10 == null || fa8Var10.getVisibility() != 0 || this.I1.f) ? 8 : 0);
                        }
                        so2Var = this.R1;
                        if (so2Var != null) {
                            so2Var.setVisibility((this.W2 || !this.I1.f) ? 8 : 0);
                            this.R1.a(this.F0.g0, false);
                            this.R1.setCount(this.F0.getUnreadMessagesCount());
                        }
                        un7Var = this.U1;
                        if (un7Var != null) {
                            if (!this.W2) {
                                mb8 mb8Var11 = this.I1;
                                if (mb8Var11.f && (wd6Var2 = wd6.N) != null && mb8Var11.i(wd6Var2.j())) {
                                    i5 = 0;
                                    un7Var.setVisibility(i5);
                                    un7 un7Var2 = this.U1;
                                    wd6 wd6Var5 = wd6.N;
                                    un7Var2.b(wd6Var5 == null && wd6Var5.r(), true);
                                    un7 un7Var3 = this.U1;
                                    wd6 wd6Var6 = wd6.N;
                                    un7Var3.a(wd6Var6 != null || wd6Var6.G, true);
                                }
                            }
                            i5 = 8;
                            un7Var.setVisibility(i5);
                            un7 un7Var22 = this.U1;
                            wd6 wd6Var52 = wd6.N;
                            un7Var22.b(wd6Var52 == null && wd6Var52.r(), true);
                            un7 un7Var32 = this.U1;
                            wd6 wd6Var62 = wd6.N;
                            un7Var32.a(wd6Var62 != null || wd6Var62.G, true);
                        }
                        if (this.T1 != null) {
                            this.S1.setVisibility((this.W2 || !this.I1.f) ? 8 : 0);
                            this.T1.setVisibility((this.W2 || !this.I1.f) ? 8 : 0);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T1.getLayoutParams();
                            un7 un7Var4 = this.U1;
                            int M = ol.M((un7Var4 == null || un7Var4.getVisibility() != 0) ? 7.0f : 54.0f);
                            if (layoutParams.rightMargin != M) {
                                layoutParams.rightMargin = M;
                                this.T1.setLayoutParams(layoutParams);
                            }
                        }
                        mb8Var2 = this.I1;
                        if (!mb8Var2.f || ((mb8Var2.h == null && mb8Var2.g() == null && this.I1.e() == null) || this.W2)) {
                            if (this.E1) {
                                gib gibVar11 = ((xhb) this.K1).d;
                                gibVar11.L0 = false;
                                gibVar11.U();
                                ib8 ib8Var2 = this.K1;
                                this.d3 = false;
                                ((xhb) ib8Var2).e();
                            }
                            this.E0.setVisibility(8);
                        } else {
                            zcb zcbVar = this.E0.b0;
                            mb8 mb8Var12 = this.I1;
                            CharSequence charSequence3 = mb8Var12.h;
                            vcb g2 = mb8Var12.g();
                            vcb e = this.I1.e();
                            if (this.D0.Z0) {
                                mb8 mb8Var13 = this.I1;
                                if (!mb8Var13.g && (storyItem11 = mb8Var13.a) != null && storyItem11.translated) {
                                    z11 = true;
                                    zcbVar.b(charSequence3, g2, e, z11, storyItem12 != this.I1.a);
                                    this.E0.setVisibility(0);
                                }
                            }
                            z11 = false;
                            zcbVar.b(charSequence3, g2, e, z11, storyItem12 != this.I1.a);
                            this.E0.setVisibility(0);
                        }
                        storyItem9 = this.I1.a;
                        if (storyItem9 != null) {
                            TLRPC.MessageMedia messageMedia8 = storyItem9.media;
                            if (messageMedia8 instanceof TLRPC.TL_messageMediaVideoStream) {
                                if (this.F0.q(this.v1, ((TLRPC.TL_messageMediaVideoStream) messageMedia8).call)) {
                                    this.F0.p(false, false);
                                    this.E3 = j;
                                    fa8 fa8Var11 = this.V1;
                                    if (fa8Var11 != null) {
                                        fa8Var11.Q(true);
                                        this.V1.J2();
                                        j0(true);
                                    }
                                }
                                this.F0.setVisibility(0);
                                this.W0.invalidate();
                                if (this.K1 != null && E0()) {
                                    ((xhb) this.K1).a(this.D1, this.v1);
                                }
                                z9 = this.x1;
                                ImageView imageView3 = this.H0;
                                boolean z25 = this.M2;
                                if (z9) {
                                    if (z25 && !this.I1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    na8 na8Var3 = this.J0;
                                    if (na8Var3 != null) {
                                        na8Var3.setVisibility(8);
                                    }
                                    this.x0.setVisibility((this.w1 || this.I1.f) ? 8 : 0);
                                    this.x0.getLayoutParams().width = ol.M(40.0f);
                                } else {
                                    if (z25 && !this.I1.f) {
                                        b = 0;
                                    }
                                    imageView3.setVisibility(b);
                                    na8 na8Var4 = this.J0;
                                    if (na8Var4 != null) {
                                        na8Var4.setVisibility((!this.N2 || this.I1.f) ? 8 : 0);
                                    }
                                    this.x0.setVisibility((this.P1 || this.I1.f) ? 8 : 0);
                                }
                                this.x0.requestLayout();
                                this.D0.e1.append(this.v1, i);
                                if (this.E1) {
                                    N0(0L);
                                    f1();
                                    this.Y0.b();
                                }
                                this.F0.setLivePlayer(this.D0.B0);
                                this.F1 = 0;
                                if (this.D0.O0 != null && (storyItem10 = this.I1.a) != null) {
                                    int i14 = storyItem10.id;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < this.D0.O0.i.size()) {
                                            s87 s87Var = (s87) this.D0.O0.i.get(i4);
                                            if (s87Var != null && s87Var.e1() == i14) {
                                                this.F1 = i4;
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                int i15 = this.D1;
                                this.G1 = i15;
                                int i16 = this.u1;
                                this.H1 = i16;
                                if (this.D0.R0) {
                                    this.G1 = (i16 - 1) - i15;
                                }
                                z10 = this.I1.e;
                                b6 b6Var = this.s0;
                                if (z10) {
                                    b6Var.setVisibility(8);
                                } else {
                                    b6Var.setVisibility(0);
                                    this.Y2 = this.I1.h() ? 1.0f : 0.5f;
                                    boolean h = this.I1.h();
                                    n79 n79Var = this.t0;
                                    if (h) {
                                        n79Var.setVisibility(0);
                                        this.u0.setVisibility(8);
                                        b6 b6Var2 = this.s0;
                                        this.D0.getClass();
                                        b6Var2.setContentDescription(of6.L0(!gib.D1 ? 2131748057 : 2131743490));
                                    } else {
                                        n79Var.setVisibility(8);
                                        this.u0.setVisibility(0);
                                        this.s0.setContentDescription(of6.L0(2131747869));
                                    }
                                    this.s0.setAlpha((1.0f - this.X3) * this.Y2);
                                }
                                mb8 mb8Var14 = this.I1;
                                vbbVar5 = mb8Var14.b;
                                if (vbbVar5 == null) {
                                    this.w0.a(this.w1, vbbVar5, z21 && this.V3);
                                } else {
                                    TL_stories.StoryItem storyItem21 = mb8Var14.a;
                                    sfb sfbVar = this.w0;
                                    boolean z26 = this.w1;
                                    if (storyItem21 != null) {
                                        sfbVar.b(z26, storyItem21, z21 && this.V3);
                                    } else {
                                        sfbVar.b(z26, null, z21 && this.V3);
                                    }
                                }
                                this.V3 = false;
                                this.w0.setTranslationX(this.s0.getVisibility() != 0 ? -ol.M(44.0f) : 0.0f);
                                if (z7) {
                                    this.k3 = false;
                                    TL_stories.StoryItem storyItem22 = this.I1.a;
                                    if (storyItem22 == null || (reaction = storyItem22.sent_reaction) == null) {
                                        this.y0.setReaction(null);
                                    } else {
                                        this.y0.setReaction(ea9.d(reaction));
                                    }
                                }
                                vbbVar6 = this.I1.b;
                                if (vbbVar6 == null && vbbVar6.J) {
                                    o0();
                                    this.d2.set(this.I1.b.c.x);
                                    this.d2.setVisibility(0);
                                    ViewPropertyAnimator viewPropertyAnimator = this.e2;
                                    if (viewPropertyAnimator != null) {
                                        viewPropertyAnimator.cancel();
                                        this.e2 = null;
                                    }
                                    wdb wdbVar = this.d2;
                                    if (z21) {
                                        ViewPropertyAnimator interpolator = wdbVar.animate().alpha(1.0f).setDuration(180L).setInterpolator(j63.h);
                                        this.e2 = interpolator;
                                        interpolator.start();
                                    } else {
                                        wdbVar.setAlpha(1.0f);
                                    }
                                } else if (this.d2 != null) {
                                    ViewPropertyAnimator viewPropertyAnimator2 = this.e2;
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.cancel();
                                        this.e2 = null;
                                    }
                                    if (z21 && this.d2.getVisibility() == 0) {
                                        ViewPropertyAnimator withEndAction = this.d2.animate().alpha(0.0f).setDuration(180L).setInterpolator(j63.h).withEndAction(new t98(this, b2));
                                        this.e2 = withEndAction;
                                        withEndAction.start();
                                    } else {
                                        this.d2.setAlpha(0.0f);
                                        this.d2.setVisibility(8);
                                    }
                                }
                                lb8 lb8Var = this.r1;
                                this.D0.getClass();
                                lb8Var.a(gib.D1, false);
                                if (this.E1 && this.I1.a != null) {
                                    ue4.b("StoryViewer displayed story dialogId=" + this.v1 + " storyId=" + this.I1.a.id + " " + this.I1.d());
                                }
                                if (this.w1) {
                                    j9a.d(this.w2, this.v1, this.I1.a);
                                }
                                cg0 cg0Var = this.i1.b;
                                pbb pbbVar3 = this.D0.O0;
                                cg0Var.setPadding(0, 0, (pbbVar3 != null || pbbVar3.g() == this.H1) ? 0 : ol.M(56.0f), 0);
                                yg7.s1(this.w2).j4.k(this.I1.a);
                                if (!z && !this.w1 && this.t3 == null && !lka.R && lka.S) {
                                    t98 t98Var = new t98(this, (byte) 3);
                                    this.t3 = t98Var;
                                    ol.e3(t98Var, 500L);
                                }
                                ek5Var3 = this.A0;
                                if ((ek5Var3 != null || !ek5Var3.W) && this.I1.h()) {
                                    this.D0.getClass();
                                    if (gib.D1) {
                                        i3 = 0;
                                        if (yg7.e1().getInt("taptostorysoundhint", 0) < 2) {
                                            ol.r(this.K3);
                                            ol.e3(this.K3, 250L);
                                        }
                                        imageView = this.q0;
                                        if (imageView != null) {
                                            imageView.setVisibility((!C0() || D0() || ((mb8Var3 = this.I1) != null && mb8Var3.e)) ? i3 : 8);
                                        }
                                        imageView2 = this.r0;
                                        if (imageView2 != null) {
                                            imageView2.setVisibility((!this.I1.f || this.w0.f) ? 8 : i3);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                i3 = 0;
                                imageView = this.q0;
                                if (imageView != null) {
                                }
                                imageView2 = this.r0;
                                if (imageView2 != null) {
                                }
                            }
                        }
                        this.F0.q(this.v1, null);
                        this.F0.setVisibility(8);
                        this.W0.invalidate();
                        if (this.K1 != null) {
                            ((xhb) this.K1).a(this.D1, this.v1);
                        }
                        z9 = this.x1;
                        ImageView imageView32 = this.H0;
                        boolean z252 = this.M2;
                        if (z9) {
                        }
                        this.x0.requestLayout();
                        this.D0.e1.append(this.v1, i);
                        if (this.E1) {
                        }
                        this.F0.setLivePlayer(this.D0.B0);
                        this.F1 = 0;
                        if (this.D0.O0 != null) {
                            int i142 = storyItem10.id;
                            i4 = 0;
                            while (true) {
                                if (i4 < this.D0.O0.i.size()) {
                                }
                                i4++;
                            }
                        }
                        int i152 = this.D1;
                        this.G1 = i152;
                        int i162 = this.u1;
                        this.H1 = i162;
                        if (this.D0.R0) {
                        }
                        z10 = this.I1.e;
                        b6 b6Var3 = this.s0;
                        if (z10) {
                        }
                        mb8 mb8Var142 = this.I1;
                        vbbVar5 = mb8Var142.b;
                        if (vbbVar5 == null) {
                        }
                        this.V3 = false;
                        this.w0.setTranslationX(this.s0.getVisibility() != 0 ? -ol.M(44.0f) : 0.0f);
                        if (z7) {
                        }
                        vbbVar6 = this.I1.b;
                        if (vbbVar6 == null) {
                        }
                        if (this.d2 != null) {
                        }
                        lb8 lb8Var2 = this.r1;
                        this.D0.getClass();
                        lb8Var2.a(gib.D1, false);
                        if (this.E1) {
                            ue4.b("StoryViewer displayed story dialogId=" + this.v1 + " storyId=" + this.I1.a.id + " " + this.I1.d());
                        }
                        if (this.w1) {
                        }
                        cg0 cg0Var2 = this.i1.b;
                        pbb pbbVar32 = this.D0.O0;
                        cg0Var2.setPadding(0, 0, (pbbVar32 != null || pbbVar32.g() == this.H1) ? 0 : ol.M(56.0f), 0);
                        yg7.s1(this.w2).j4.k(this.I1.a);
                        if (!z) {
                            t98 t98Var2 = new t98(this, (byte) 3);
                            this.t3 = t98Var2;
                            ol.e3(t98Var2, 500L);
                        }
                        ek5Var3 = this.A0;
                        if (ek5Var3 != null) {
                        }
                        this.D0.getClass();
                        if (gib.D1) {
                        }
                        i3 = 0;
                        imageView = this.q0;
                        if (imageView != null) {
                        }
                        imageView2 = this.r0;
                        if (imageView2 != null) {
                        }
                    }
                }
                z7 = false;
                if (vbbVar8 != null) {
                }
                fa8Var = this.V1;
                if (fa8Var != null) {
                }
                if (this.I1.f) {
                }
                this.e1.c();
                this.Q0 = 0L;
                this.S0 = false;
                vbbVar3 = this.I1.b;
                if (vbbVar3 != null) {
                }
                sa8 sa8Var2 = this.W0;
                t31Var = t31.x;
                if (t31Var != null) {
                    t31Var.b();
                }
                this.E0.J();
                i0();
                z7 = true;
                if (z7) {
                }
                this.i1.setOnSubtitleClick(null);
                this.J3 = 0;
                T0(this.v1, false, this.I1.f);
                vbbVar4 = this.I1.b;
                if (vbbVar4 != null) {
                }
                j = 0;
                charSequence = charSequence2;
                b = 4;
                b2 = 2;
                if (charSequence != null) {
                }
                ek5Var = this.z0;
                if (ek5Var != null) {
                }
                ek5Var2 = this.A0;
                if (ek5Var2 != null) {
                }
                mb8 mb8Var92 = this.I1;
                storyItem8 = mb8Var92.a;
                if (storyItem12 == storyItem8) {
                }
                this.I1.l();
                mb8Var = this.I1;
                if (!mb8Var.g) {
                }
                gib gibVar102 = ((xhb) ib8Var).d;
                gibVar102.Z0 = false;
                gibVar102.U();
                mb8 mb8Var102 = this.I1;
                if (mb8Var102.f) {
                }
                if (z8 != this.A1) {
                }
                linearLayout = this.a2;
                if (linearLayout != null) {
                }
                if (this.W2) {
                }
                w02Var = this.W1;
                if (w02Var != null) {
                }
                so2Var = this.R1;
                if (so2Var != null) {
                }
                un7Var = this.U1;
                if (un7Var != null) {
                }
                if (this.T1 != null) {
                }
                mb8Var2 = this.I1;
                if (mb8Var2.f) {
                }
                if (this.E1) {
                }
                this.E0.setVisibility(8);
                storyItem9 = this.I1.a;
                if (storyItem9 != null) {
                }
                this.F0.q(this.v1, null);
                this.F0.setVisibility(8);
                this.W0.invalidate();
                if (this.K1 != null) {
                }
                z9 = this.x1;
                ImageView imageView322 = this.H0;
                boolean z2522 = this.M2;
                if (z9) {
                }
                this.x0.requestLayout();
                this.D0.e1.append(this.v1, i);
                if (this.E1) {
                }
                this.F0.setLivePlayer(this.D0.B0);
                this.F1 = 0;
                if (this.D0.O0 != null) {
                }
                int i1522 = this.D1;
                this.G1 = i1522;
                int i1622 = this.u1;
                this.H1 = i1622;
                if (this.D0.R0) {
                }
                z10 = this.I1.e;
                b6 b6Var32 = this.s0;
                if (z10) {
                }
                mb8 mb8Var1422 = this.I1;
                vbbVar5 = mb8Var1422.b;
                if (vbbVar5 == null) {
                }
                this.V3 = false;
                this.w0.setTranslationX(this.s0.getVisibility() != 0 ? -ol.M(44.0f) : 0.0f);
                if (z7) {
                }
                vbbVar6 = this.I1.b;
                if (vbbVar6 == null) {
                }
                if (this.d2 != null) {
                }
                lb8 lb8Var22 = this.r1;
                this.D0.getClass();
                lb8Var22.a(gib.D1, false);
                if (this.E1) {
                }
                if (this.w1) {
                }
                cg0 cg0Var22 = this.i1.b;
                pbb pbbVar322 = this.D0.O0;
                cg0Var22.setPadding(0, 0, (pbbVar322 != null || pbbVar322.g() == this.H1) ? 0 : ol.M(56.0f), 0);
                yg7.s1(this.w2).j4.k(this.I1.a);
                if (!z) {
                }
                ek5Var3 = this.A0;
                if (ek5Var3 != null) {
                }
                this.D0.getClass();
                if (gib.D1) {
                }
                i3 = 0;
                imageView = this.q0;
                if (imageView != null) {
                }
                imageView2 = this.r0;
                if (imageView2 != null) {
                }
            }
        }
        z6 = z3;
        storyItem4 = this.I1.a;
        if (storyItem4 != null) {
            this.D0.P0 = storyItem4.id;
        }
        this.D0.o0.A();
        this.S2 = true;
        if (!this.w1) {
        }
        k1(false);
        mb8 mb8Var72 = this.I1;
        TL_stories.StoryItem storyItem172 = mb8Var72.a;
        vbb vbbVar92 = mb8Var72.b;
        if ((storyItem172 == null ? storyItem172.id : (vbbVar92 == null || (vdbVar = vbbVar92.c) == null) ? 0 : vdbVar.f) == (storyItem12 == null ? storyItem12.id : (vbbVar8 == null || (vdbVar2 = vbbVar8.c) == null) ? 0 : vdbVar2.f)) {
        }
        if (z21) {
        }
        gibVar = this.D0;
        if (gibVar != null) {
            i6 = this.J3;
            groupCall = wd6Var4.s;
            if (i6 != Math.max(1, groupCall != null ? 0 : groupCall.participants_count)) {
            }
        }
        z7 = false;
        if (vbbVar8 != null) {
        }
        fa8Var = this.V1;
        if (fa8Var != null) {
        }
        if (this.I1.f) {
        }
        this.e1.c();
        this.Q0 = 0L;
        this.S0 = false;
        vbbVar3 = this.I1.b;
        if (vbbVar3 != null) {
        }
        sa8 sa8Var22 = this.W0;
        t31Var = t31.x;
        if (t31Var != null) {
        }
        this.E0.J();
        i0();
        z7 = true;
        if (z7) {
        }
        this.i1.setOnSubtitleClick(null);
        this.J3 = 0;
        T0(this.v1, false, this.I1.f);
        vbbVar4 = this.I1.b;
        if (vbbVar4 != null) {
        }
        j = 0;
        charSequence = charSequence2;
        b = 4;
        b2 = 2;
        if (charSequence != null) {
        }
        ek5Var = this.z0;
        if (ek5Var != null) {
        }
        ek5Var2 = this.A0;
        if (ek5Var2 != null) {
        }
        mb8 mb8Var922 = this.I1;
        storyItem8 = mb8Var922.a;
        if (storyItem12 == storyItem8) {
        }
        this.I1.l();
        mb8Var = this.I1;
        if (!mb8Var.g) {
        }
        gib gibVar1022 = ((xhb) ib8Var).d;
        gibVar1022.Z0 = false;
        gibVar1022.U();
        mb8 mb8Var1022 = this.I1;
        if (mb8Var1022.f) {
        }
        if (z8 != this.A1) {
        }
        linearLayout = this.a2;
        if (linearLayout != null) {
        }
        if (this.W2) {
        }
        w02Var = this.W1;
        if (w02Var != null) {
        }
        so2Var = this.R1;
        if (so2Var != null) {
        }
        un7Var = this.U1;
        if (un7Var != null) {
        }
        if (this.T1 != null) {
        }
        mb8Var2 = this.I1;
        if (mb8Var2.f) {
        }
        if (this.E1) {
        }
        this.E0.setVisibility(8);
        storyItem9 = this.I1.a;
        if (storyItem9 != null) {
        }
        this.F0.q(this.v1, null);
        this.F0.setVisibility(8);
        this.W0.invalidate();
        if (this.K1 != null) {
        }
        z9 = this.x1;
        ImageView imageView3222 = this.H0;
        boolean z25222 = this.M2;
        if (z9) {
        }
        this.x0.requestLayout();
        this.D0.e1.append(this.v1, i);
        if (this.E1) {
        }
        this.F0.setLivePlayer(this.D0.B0);
        this.F1 = 0;
        if (this.D0.O0 != null) {
        }
        int i15222 = this.D1;
        this.G1 = i15222;
        int i16222 = this.u1;
        this.H1 = i16222;
        if (this.D0.R0) {
        }
        z10 = this.I1.e;
        b6 b6Var322 = this.s0;
        if (z10) {
        }
        mb8 mb8Var14222 = this.I1;
        vbbVar5 = mb8Var14222.b;
        if (vbbVar5 == null) {
        }
        this.V3 = false;
        this.w0.setTranslationX(this.s0.getVisibility() != 0 ? -ol.M(44.0f) : 0.0f);
        if (z7) {
        }
        vbbVar6 = this.I1.b;
        if (vbbVar6 == null) {
        }
        if (this.d2 != null) {
        }
        lb8 lb8Var222 = this.r1;
        this.D0.getClass();
        lb8Var222.a(gib.D1, false);
        if (this.E1) {
        }
        if (this.w1) {
        }
        cg0 cg0Var222 = this.i1.b;
        pbb pbbVar3222 = this.D0.O0;
        cg0Var222.setPadding(0, 0, (pbbVar3222 != null || pbbVar3222.g() == this.H1) ? 0 : ol.M(56.0f), 0);
        yg7.s1(this.w2).j4.k(this.I1.a);
        if (!z) {
        }
        ek5Var3 = this.A0;
        if (ek5Var3 != null) {
        }
        this.D0.getClass();
        if (gib.D1) {
        }
        i3 = 0;
        imageView = this.q0;
        if (imageView != null) {
        }
        imageView2 = this.r0;
        if (imageView2 != null) {
        }
    }

    public final void f0(Runnable runnable) {
        if (yg7.s1(this.w2).w2()) {
            i5.b(this.w2);
            return;
        }
        int i = lka.a0;
        if (i <= 0 || !this.e3) {
            runnable.run();
            return;
        }
        int i2 = i - 1;
        lka.a0 = i2;
        lka.Q(i2);
        pd pdVar = new pd(0, this.v0, getContext());
        pdVar.setTitle(of6.M0(2131744528, null));
        pdVar.m(of6.M0(2131744529, null));
        String M0 = of6.M0(2131746459, null);
        ae aeVar = new ae(runnable, (byte) 15);
        pdVar.m0 = M0;
        pdVar.n0 = aeVar;
        String M02 = of6.M0(2131752562, null);
        qt7 qt7Var = new qt7((byte) 27);
        pdVar.o0 = M02;
        pdVar.p0 = qt7Var;
        pdVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f1() {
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
        int max = (int) (Math.max(ol.c1().x, ol.c1().y) / ol.p);
        String m = ig4.m(max, max, "_");
        ArrayList arrayList11 = this.L3;
        arrayList11.clear();
        ArrayList arrayList12 = this.M3;
        arrayList12.clear();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            arrayList = this.b1;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((y89) arrayList.get(i6)).b(false);
            i6++;
        }
        arrayList.clear();
        int i7 = 0;
        while (i7 < 2) {
            int i8 = this.D1;
            if (i7 == 0) {
                i = i8 - 1;
                imageReceiver = this.Z0;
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
                ArrayList arrayList14 = this.q1;
                isEmpty = arrayList14.isEmpty();
                arrayList2 = this.p1;
                if (isEmpty && i >= arrayList2.size()) {
                    S0((vbb) arrayList14.get(i - arrayList2.size()), imageReceiver, m);
                } else if (!arrayList2.isEmpty()) {
                    if (i < 0) {
                        i = i5;
                    }
                    if (i >= arrayList2.size()) {
                        i = arrayList2.size() - 1;
                    }
                    TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList2.get(i);
                    long j = this.v1;
                    storyItem3.dialogId = j;
                    vbb s = this.M1.s(j, storyItem3);
                    if (s != null) {
                        S0(s, imageReceiver, m);
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        i4 = i5;
                        arrayList5 = arrayList;
                        i2 = i7;
                        str = null;
                        storyItem = storyItem3;
                    } else {
                        TLRPC.MessageMedia messageMedia = storyItem3.media;
                        int i10 = (messageMedia == null || !s87.J4(messageMedia.getDocument())) ? i5 : 1;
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
                                imageReceiver.Y(cr5.g(str4), m.concat("_pframe"), cr5.g(storyItem3.firstFramePath), m, null, null, null, 0L, null, null, 0);
                            } else {
                                arrayList3 = arrayList11;
                                arrayList4 = arrayList12;
                                i3 = i5;
                                arrayList5 = arrayList;
                                i2 = i7;
                                str2 = null;
                                storyItem2 = storyItem3;
                                String str5 = m;
                                imageReceiver.Z(cr5.g(str4), str5, null, null, null, 0L, null, null, 0);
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
                                TLRPC.PhotoSize x = pe4.x(messageMedia2.getDocument().thumbs, 1000, z, null, z);
                                cr5 b = cr5.b(wbb.B(this.w2, storyItem3));
                                String concat = m.concat("_pframe");
                                cr5 c = cr5.c(x, storyItem3.media.getDocument());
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
                                    TLRPC.PhotoSize x2 = pe4.x(arrayList6, ConnectionsManager.DEFAULT_DATACENTER_ID, z, null, z);
                                    pe4.v(800, photo.sizes);
                                    imageReceiver2.Y(null, null, cr5.i(x2, photo), m, null, null, null, 0L, null, storyItem, 0);
                                    i4 = z;
                                }
                            }
                        }
                    }
                    TLRPC.MessageMedia messageMedia3 = storyItem.media;
                    if (messageMedia3 == null || !s87.J4(messageMedia3.getDocument())) {
                        arrayList7 = arrayList3;
                        i7 = i2;
                        arrayList8 = arrayList4;
                    } else {
                        TLRPC.Document B = wbb.B(this.w2, storyItem);
                        if (storyItem.fileReference == 0) {
                            storyItem.fileReference = pe4.H(this.w2).G(storyItem);
                        }
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("?account=");
                            sb2.append(this.w2);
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
                            sb2.append(URLEncoder.encode(pe4.C(B), "UTF-8"));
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
                            arrayList7.add(Uri.parse("tg://" + pe4.s(str, B) + sb));
                            arrayList8 = arrayList4;
                            try {
                                arrayList8.add(B);
                                i7 = i2;
                                if (i7 == 1) {
                                    try {
                                        if (qs3.d()) {
                                            pe4.H(this.w2).Z(B, storyItem, 1, 1);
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
                                y89 y89Var = new y89(this);
                                y89Var.e(ea9.d(tL_mediaAreaSuggestedReaction.reaction));
                                y89Var.b(this.U0);
                                arrayList10 = arrayList5;
                                arrayList10.add(y89Var);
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
                ImageReceiver imageReceiver3 = this.a1;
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
                    ArrayList arrayList142 = this.q1;
                    isEmpty = arrayList142.isEmpty();
                    arrayList2 = this.p1;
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
        xhb xhbVar = (xhb) this.K1;
        gib gibVar = xhbVar.d;
        if (lka.j() && lka.b()) {
            boolean z2 = gibVar.H0;
            ArrayList arrayList17 = gibVar.M0;
            if (z2) {
                return;
            }
            for (int i14 = i13; i14 < arrayList17.size(); i14++) {
                for (int i15 = i13; i15 < arrayList15.size(); i15++) {
                    if (((Uri) arrayList15.get(i15)).equals(((fib) arrayList17.get(i14)).uri)) {
                        arrayList15.remove(i15);
                    }
                }
            }
            for (int i16 = i13; i16 < arrayList15.size(); i16++) {
                Uri uri = (Uri) arrayList15.get(i16);
                fib fibVar = new fib(gibVar, gibVar.D0, gibVar.C0);
                fibVar.setOnSeekUpdate(new heb((Object) xhbVar, (Object) fibVar, (byte) 7));
                fibVar.uri = uri;
                TLRPC.Document document = (TLRPC.Document) arrayList16.get(i16);
                fibVar.document = document;
                if (document != null) {
                    zf4.J.put(Long.valueOf(document.id), Integer.valueOf(i13));
                } else {
                    ConcurrentHashMap concurrentHashMap = zf4.I;
                }
                fibVar.preparePlayer(uri, gib.D1, gib.B1);
                arrayList17.add(fibVar);
                if (arrayList17.size() > 2) {
                    ((fib) arrayList17.remove(i13)).release(null);
                }
            }
        }
    }

    public final void g0(int i) {
        this.y2 = false;
        this.P2 = true;
        this.v3 = false;
        this.x1 = false;
        this.y1 = false;
        long j = this.v1;
        kb8 kb8Var = this.i1;
        oc0 oc0Var = this.h1;
        if (j >= 0) {
            this.w1 = j == xgc.h(this.w2).e();
            TLRPC.User X1 = yg7.s1(this.w2).X1(Long.valueOf(this.v1));
            TL_account.RequirementToContact O2 = yg7.s1(this.w2).O2(this.v1);
            this.z1 = !xgc.h(this.w2).p() && (O2 instanceof TL_account.requirementToContactPremium);
            this.B1 = uh3.j(O2);
            oc0Var.q(X1);
            kb8Var.a.getImageReceiver().U(X1, oc0Var, null);
            T0(this.v1, true, false);
        } else {
            this.w1 = false;
            this.x1 = true;
            if (this.M1.g(j)) {
                this.v3 = true;
            } else {
                boolean z = d21.a;
            }
            TLRPC.Chat M0 = yg7.s1(this.w2).M0(Long.valueOf(-this.v1));
            boolean V = ne2.V(M0);
            this.y1 = !V;
            if (!V && yg7.s1(this.w2).N0(-this.v1) == null) {
                oj7.a0(this.w2).F0(-this.v1, true, new CountDownLatch(1), false, false, 0);
            }
            this.z1 = this.y1 && !ne2.q(M0);
            this.B1 = yg7.s1(this.w2).M1(this.v1);
            oc0Var.p(M0);
            kb8Var.a.getImageReceiver().U(M0, oc0Var, null);
            T0(this.v1, true, false);
        }
        if (this.E1 && (this.w1 || this.x1)) {
            wbb wbbVar = this.M1;
            long j2 = this.v1;
            zl6 zl6Var = wbbVar.m;
            ipc ipcVar = (ipc) zl6Var.f(j2);
            if (ipcVar == null) {
                ipcVar = new ipc(wbbVar.a, j2, wbbVar);
                zl6Var.k(j2, ipcVar);
            }
            ipcVar.b(true);
        }
        j1();
        this.D1 = i;
        if (i < 0) {
            this.D1 = 0;
        }
        this.Q0 = 0L;
        this.S0 = false;
        this.C3 = null;
        this.D3 = null;
        boolean z2 = this.x1;
        sa8 sa8Var = this.W0;
        gib gibVar = this.D0;
        int i2 = 8;
        mb8 mb8Var = this.I1;
        if (z2) {
            t0();
            if (this.V1 == null && (this.y1 || mb8Var.f)) {
                n0();
            }
            if (this.V1 != null) {
                TLRPC.Chat M02 = yg7.s1(this.w2).M0(Long.valueOf(-this.v1));
                fa8 fa8Var = this.V1;
                if (mb8Var.f || (!C0() && this.y1 && (ne2.q(M02) || ne2.s0(M02)))) {
                    i2 = 0;
                }
                fa8Var.setVisibility(i2);
                fa8 fa8Var2 = this.V1;
                boolean z3 = mb8Var.f;
                x0(true);
                fa8Var2.U1(z3);
                this.V1.b2(mb8Var.f && !x0(true) && (this.p2 || this.V1.X0), true);
                zv3 editField = this.V1.getEditField();
                long j3 = this.v1;
                TL_stories.StoryItem storyItem = mb8Var.a;
                gibVar.getClass();
                editField.setText(gib.y(j3, storyItem));
                this.V1.M1(this.w2, this.v1);
                this.V1.C2(M02, null);
            }
            tn tnVar = this.K0;
            w73 w73Var = this.v0;
            if (tnVar == null) {
                tn tnVar2 = new tn(false, false, false);
                this.K0 = tnVar2;
                na8 na8Var = this.x0;
                tnVar2.setCallback(na8Var);
                this.K0.u(w73Var.i(wtb.G6));
                this.K0.w(ol.M(14.0f));
                this.M0 = new tm(na8Var);
            }
            na8 na8Var2 = this.J0;
            if (na8Var2 != null && this.L0 == null) {
                tn tnVar3 = new tn(false, false, false);
                this.L0 = tnVar3;
                tnVar3.setCallback(na8Var2);
                this.L0.u(w73Var.i(wtb.G6));
                this.L0.w(ol.M(14.0f));
                this.N0 = new tm(na8Var2);
            }
            if (i == -1) {
                h1();
            }
            e1(false);
            this.u1 = getStoriesCount();
            sa8Var.invalidate();
            invalidate();
        } else if (this.w1) {
            t0();
            boolean z4 = mb8Var.f;
            na8 na8Var3 = this.Q1;
            if (z4) {
                na8Var3.setVisibility(8);
                if (this.V1 == null) {
                    n0();
                }
                this.V1.setVisibility(0);
            } else {
                na8Var3.setVisibility(0);
                fa8 fa8Var3 = this.V1;
                if (fa8Var3 != null) {
                    fa8Var3.setVisibility(8);
                }
            }
            fa8 fa8Var4 = this.V1;
            if (fa8Var4 != null) {
                boolean z5 = mb8Var.f;
                x0(true);
                fa8Var4.U1(z5);
                this.V1.b2(mb8Var.f && !x0(true) && (this.p2 || this.V1.X0), true);
            }
            if (i == -1) {
                ArrayList arrayList = this.t1;
                if (arrayList != null) {
                    int indexOf = arrayList.indexOf(Integer.valueOf(gibVar.P0));
                    if (indexOf < 0 && !this.t1.isEmpty()) {
                        if (gibVar.P0 > ((Integer) this.t1.get(0)).intValue()) {
                            indexOf = 0;
                        } else if (gibVar.P0 < ((Integer) z00.g(1, this.t1)).intValue()) {
                            indexOf = this.t1.size() - 1;
                        }
                    }
                    this.D1 = Math.max(0, indexOf);
                } else {
                    boolean isEmpty = this.q1.isEmpty();
                    ArrayList arrayList2 = this.p1;
                    if (isEmpty) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            if (((TL_stories.StoryItem) arrayList2.get(i3)).justUploaded || ((TL_stories.StoryItem) arrayList2.get(i3)).id > this.M1.f.get(this.v1)) {
                                this.D1 = i3;
                                break;
                            }
                        }
                    } else {
                        this.D1 = arrayList2.size();
                    }
                }
            }
            e1(false);
            sa8Var.invalidate();
            invalidate();
        } else {
            if (this.V1 == null) {
                n0();
            }
            if (this.z1 && this.a2 == null) {
                r0();
            }
            if (this.a2 != null) {
                if (this.z1 || this.A1) {
                    g1();
                }
                this.a2.setVisibility(((!this.z1 || mb8Var.f) && !this.A1) ? 8 : 0);
            }
            wdb wdbVar = this.d2;
            if (wdbVar != null) {
                wdbVar.setVisibility(8);
            }
            if (i == -1) {
                h1();
            }
            e1(false);
            fa8 fa8Var5 = this.V1;
            if (fa8Var5 != null) {
                fa8Var5.setVisibility((C0() || lhc.C(this.v1)) ? 8 : 0);
                fa8 fa8Var6 = this.V1;
                boolean z6 = mb8Var.f;
                x0(true);
                fa8Var6.U1(z6);
                this.V1.b2(mb8Var.f && !x0(true) && (this.p2 || this.V1.X0), true);
                zv3 editField2 = this.V1.getEditField();
                long j4 = this.v1;
                TL_stories.StoryItem storyItem2 = mb8Var.a;
                gibVar.getClass();
                editField2.setText(gib.y(j4, storyItem2));
                this.V1.M1(this.w2, this.v1);
                TLRPC.UserFull Y1 = yg7.s1(this.w2).Y1(this.v1);
                if (Y1 != null) {
                    this.V1.C2(null, Y1);
                } else {
                    yg7.s1(this.w2).e3(yg7.s1(this.w2).X1(Long.valueOf(this.v1)), this.t2, false, null);
                }
            }
            this.u1 = getStoriesCount();
            na8 na8Var4 = this.Q1;
            if (na8Var4 != null) {
                na8Var4.setVisibility(8);
            }
            sa8Var.invalidate();
            invalidate();
        }
        j0(false);
    }

    public final void g1() {
        boolean z = this.A1;
        TextView textView = this.b2;
        if (z) {
            if (textView != null) {
                textView.setText(of6.M0(2131748566, null));
            }
            TextView textView2 = this.c2;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setText(of6.M0(this.y1 ? 2131744305 : 2131744133, null));
        }
        TextView textView3 = this.c2;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.c2.setText(of6.M0(2131744132, null));
        }
    }

    public ArrayList<Integer> getCurrentDay() {
        return this.t1;
    }

    public long getCurrentPeer() {
        return this.v1;
    }

    public int getListPosition() {
        return this.F1;
    }

    public Bitmap getPlayingBitmap() {
        sa8 sa8Var = this.W0;
        Bitmap createBitmap = Bitmap.createBitmap(sa8Var.getWidth(), sa8Var.getHeight(), Bitmap.Config.ARGB_8888);
        y0(new Canvas(createBitmap), createBitmap.getWidth(), createBitmap.getHeight());
        return createBitmap;
    }

    public int getSelectedPosition() {
        return this.D1;
    }

    public wbb getStoriesController() {
        return yg7.s1(this.w2).O1();
    }

    public int getStoriesCount() {
        return Math.max(this.x2, this.p1.size()) + this.q1.size();
    }

    public ArrayList<TL_stories.StoryItem> getStoryItems() {
        return this.p1;
    }

    public final void h0() {
        wa8 wa8Var = this.E0;
        if (wa8Var.W.w()) {
            wa8Var.W.e(false);
        }
    }

    public final void h1() {
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList arrayList = this.t1;
        gib gibVar = this.D0;
        if (arrayList != null) {
            ArrayList arrayList2 = this.q1;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i = 0;
            } else {
                i = arrayList2.size();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    long j = ((vbb) arrayList2.get(i2)).a;
                    if (((int) (j ^ (j >>> 32))) == gibVar.P0) {
                        this.D1 = i2;
                        return;
                    }
                }
            }
            int indexOf = this.t1.indexOf(Integer.valueOf(gibVar.P0));
            if (indexOf < 0 && !this.t1.isEmpty()) {
                if (gibVar.P0 > ((Integer) this.t1.get(0)).intValue()) {
                    indexOf = 0;
                } else if (gibVar.P0 < ((Integer) z00.g(1, this.t1)).intValue()) {
                    indexOf = this.t1.size() - 1;
                }
            }
            this.D1 = i + indexOf;
        } else {
            int i3 = gibVar.e1.get(this.v1, -1);
            this.D1 = i3;
            if (i3 == -1 && !gibVar.N0 && (peerStories = this.o1) != null && peerStories.max_read_id > 0) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList3 = this.p1;
                    if (i4 >= arrayList3.size()) {
                        break;
                    }
                    if (((TL_stories.StoryItem) arrayList3.get(i4)).id > this.o1.max_read_id) {
                        this.D1 = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        if (this.D1 == -1) {
            this.D1 = 0;
        }
    }

    public final void i0() {
        if (this.E1) {
            ((xhb) this.K1).d.U();
        }
    }

    public final void i1(boolean z) {
        a8 a8Var = this.x3;
        if (a8Var == null || this.w3 == null || a8Var.getVisibility() != 0) {
            return;
        }
        if (z) {
            if (Math.abs(gib.B1 - 0.2f) < 0.05f) {
                this.x3.setSubtext(of6.M0(2131743212, null));
            } else if (Math.abs(gib.B1 - 0.5f) < 0.05f) {
                this.x3.setSubtext(of6.M0(2131743214, null));
            } else if (Math.abs(gib.B1 - 1.0f) < 0.05f) {
                this.x3.setSubtext(of6.M0(2131743215, null));
            } else if (Math.abs(gib.B1 - 1.5f) < 0.05f) {
                this.x3.setSubtext(of6.M0(2131743216, null));
            } else {
                float abs = Math.abs(gib.B1 - 2.0f);
                a8 a8Var2 = this.x3;
                if (abs < 0.05f) {
                    a8Var2.setSubtext(of6.M0(2131743213, null));
                } else {
                    a8Var2.setSubtext(of6.a0(null, null, 2131743217, qua.a(gib.B1).concat("x")));
                }
            }
        }
        this.w3.E0(z, gib.B1);
    }

    public final void j0(boolean z) {
        if (this.V1 != null && this.Z2 && this.U0) {
            t98 t98Var = this.I3;
            ol.r(t98Var);
            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = this.M1.B;
            this.V1.Q(true);
            boolean z2 = this.z1;
            mb8 mb8Var = this.I1;
            if ((z2 && !mb8Var.f) || this.A1) {
                this.e3 = false;
                this.V1.setEnabled(false);
                this.V1.W1(" ", z);
                return;
            }
            if (this.B1 > 0) {
                this.e3 = false;
                this.V1.setEnabled(true);
                this.V1.W1(e5b.T0(of6.a0(null, null, 2131743567, of6.E(this.B1, ','))), z);
                return;
            }
            if (!mb8Var.f && tL_storiesStealthMode != null) {
                int currentTime = ConnectionsManager.getInstance(this.w2).getCurrentTime();
                int i = tL_storiesStealthMode.active_until_date;
                if (currentTime < i) {
                    this.e3 = true;
                    int currentTime2 = i - ConnectionsManager.getInstance(this.w2).getCurrentTime();
                    int i2 = currentTime2 / 60;
                    int i3 = currentTime2 % 60;
                    Locale locale = Locale.US;
                    int measureText = (int) this.V1.getEditField().getPaint().measureText(of6.a0(null, null, 2131744531, String.format(locale, "%02d:%02d", 99, 99)));
                    this.V1.setEnabled(true);
                    float f = measureText * 1.2f;
                    float measuredWidth = this.V1.getEditField().getMeasuredWidth();
                    fa8 fa8Var = this.V1;
                    if (f >= measuredWidth) {
                        String a0 = of6.a0(null, null, 2131744531, "");
                        String format = String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
                        fa8Var.e = a0;
                        fa8Var.f = format;
                        fa8Var.y2(z);
                    } else {
                        fa8Var.W1(of6.a0(null, null, 2131744532, String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3))), z);
                    }
                    ol.e3(t98Var, 1000L);
                    return;
                }
            }
            this.e3 = false;
            this.V1.setEnabled(true);
            boolean z3 = mb8Var.f;
            fa8 fa8Var2 = this.V1;
            if (!z3) {
                fa8Var2.W1(of6.M0(this.y1 ? 2131745964 : 2131745969, null), z);
                return;
            }
            long starsPrice = fa8Var2.getStarsPrice();
            fa8 fa8Var3 = this.V1;
            if (starsPrice <= 0) {
                fa8Var3.W1(of6.M0(2131751962, null), z);
                return;
            }
            fa8Var3.W1(e5b.Z0(false, of6.a0(null, null, 2131751961, of6.E((int) starsPrice, ',')), this.V1.k7), z);
            mo2 mo2Var = this.V1.k7[0];
            if (mo2Var != null) {
                mo2Var.H = 0.9f;
            }
        }
    }

    public final void j1() {
        TL_stories.PeerStories x;
        pbb pbbVar;
        TL_stories.StoryItem storyItem;
        ArrayList arrayList = this.p1;
        arrayList.clear();
        gib gibVar = this.D0;
        if (!gibVar.N0) {
            ArrayList arrayList2 = this.t1;
            int i = 0;
            ArrayList arrayList3 = this.q1;
            if (arrayList2 != null && (pbbVar = gibVar.O0) != null) {
                if (pbbVar instanceof jbb) {
                    arrayList3.clear();
                    ArrayList E = yg7.s1(this.w2).O1().E(this.v1);
                    String str = ((jbb) gibVar.O0).E;
                    if (E != null) {
                        for (int i2 = 0; i2 < E.size(); i2++) {
                            vbb vbbVar = (vbb) E.get(i2);
                            vdb vdbVar = vbbVar.c;
                            if (vdbVar != null && !vdbVar.g && TextUtils.equals(vdbVar.K0, str)) {
                                arrayList3.add(vbbVar);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = this.t1;
                int size = arrayList4.size();
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    s87 f = gibVar.O0.f(((Integer) obj).intValue());
                    if (f != null && (storyItem = f.l) != null) {
                        arrayList.add(storyItem);
                    }
                }
            } else if (gibVar.O0 != null) {
                while (i < gibVar.O0.i.size()) {
                    arrayList.add(((s87) gibVar.O0.i.get(i)).l);
                    i++;
                }
            } else {
                TL_stories.PeerStories peerStories = gibVar.Q0;
                if (peerStories == null || uh3.n(peerStories.peer) != this.v1) {
                    x = this.M1.x(this.v1);
                    this.o1 = x;
                    if (x == null) {
                        x = this.M1.y(this.v1);
                        this.o1 = x;
                    }
                } else {
                    x = gibVar.Q0;
                    this.o1 = x;
                }
                this.x2 = 0;
                if (x != null) {
                    this.x2 = x.stories.size();
                    arrayList.addAll(this.o1.stories);
                }
                arrayList3.clear();
                ArrayList E2 = this.M1.E(this.v1);
                if (E2 != null) {
                    arrayList3.addAll(E2);
                }
            }
        } else if (!gibVar.S0) {
            arrayList.add(gibVar.T0);
        }
        this.u1 = getStoriesCount();
    }

    public final boolean k0() {
        byte b = 1;
        if (this.m3) {
            if (this.l3.getReactionsWindow() == null) {
                Y0(false);
                return true;
            }
            int i = this.s2;
            q99 q99Var = this.l3;
            if (i > 0) {
                ol.u1(q99Var.getReactionsWindow().c);
                return true;
            }
            q99Var.getReactionsWindow().d();
            return true;
        }
        qa8 qa8Var = this.d1;
        if (qa8Var != null) {
            ek5 ek5Var = qa8Var.c;
            if (ek5Var != null) {
                ek5Var.f(true);
                qa8Var.c = null;
            }
            qa8Var.b = null;
            qa8Var.invalidate();
            qa8Var.b(false);
        }
        wa8 wa8Var = this.E0;
        if (wa8Var.W.w()) {
            wa8Var.W.e(false);
            return true;
        }
        ek5 ek5Var2 = this.z0;
        if (ek5Var2 != null) {
            ek5Var2.f(true);
        }
        ek5 ek5Var3 = this.A0;
        if (ek5Var3 != null) {
            ek5Var3.f(true);
        }
        fk5 fk5Var = this.Q2;
        if (fk5Var != null) {
            fk5Var.a();
        }
        hb8 hb8Var = this.n1;
        if (hb8Var != null && hb8Var.a) {
            hb8Var.a();
            return true;
        }
        fa8 fa8Var = this.V1;
        if (fa8Var != null && fa8Var.W0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.v0, getContext());
            boolean z = this.V1.d1;
            pd pdVar = alertDialog$Builder.a;
            if (z) {
                pdVar.S = of6.M0(2131751352, null);
                pdVar.U = of6.M0(2131751353, null);
            } else {
                pdVar.S = of6.M0(2131751349, null);
                pdVar.U = of6.M0(2131751350, null);
            }
            alertDialog$Builder.j(of6.M0(2131751351, null), new r98(this, b));
            alertDialog$Builder.g(of6.M0(2131751728, null), null);
            ((xhb) this.K1).h(pdVar);
            return true;
        }
        q99 q99Var2 = this.Z1;
        if (q99Var2 != null && q99Var2.getReactionsWindow() != null && !this.Z1.getReactionsWindow().r) {
            this.Z1.getReactionsWindow().d();
            return true;
        }
        fa8 fa8Var2 = this.V1;
        if (fa8Var2 != null && fa8Var2.U0()) {
            int i2 = this.s2;
            fa8 fa8Var3 = this.V1;
            if (i2 > 0) {
                ol.u1(fa8Var3.getEmojiView());
                return true;
            }
            fa8Var3.O0(true, false, true);
            return true;
        }
        if (getKeyboardHeight() < ol.M(20.0f)) {
            if (wa8Var.getVisibility() != 0 || wa8Var.getProgressToBlackout() <= 0.0f) {
                return false;
            }
            wa8Var.D();
            this.a3 = false;
            this.W0.invalidate();
            return true;
        }
        fa8 fa8Var4 = this.V1;
        if (fa8Var4 != null) {
            long j = this.v1;
            TL_stories.StoryItem storyItem = this.I1.a;
            Editable editText = fa8Var4.getEditText();
            this.D0.getClass();
            gib.N(j, storyItem, editText);
        }
        ol.u1(this.V1);
        return true;
    }

    public final void k1(boolean z) {
        int i;
        n02 n02Var;
        boolean z2;
        int i2;
        mb8 mb8Var = this.I1;
        TL_stories.StoryItem storyItem = mb8Var.a;
        if (storyItem == null) {
            storyItem = mb8Var.c;
        }
        boolean z3 = this.x1;
        if (z3 || this.w1) {
            if (storyItem == null) {
                this.u2.setText("");
                this.z2.setVisibility(8);
                this.v2.setVisibility(8);
                return;
            }
            TL_stories.StoryViews storyViews = storyItem.views;
            gib gibVar = this.D0;
            na8 na8Var = this.x0;
            if (!z3) {
                int i3 = 3;
                if (storyViews == null || storyViews.views_count <= 0) {
                    this.u2.setText(gibVar.O0 == null ? of6.M0(2131747841, null) : of6.M0(2131747840, null));
                    this.u2.setTranslationX(ol.M(16.0f));
                    this.v2.setVisibility(8);
                    this.z2.setVisibility(8);
                } else {
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= storyItem.views.recent_viewers.size()) {
                            i = i3;
                            break;
                        }
                        TLObject b2 = yg7.s1(this.w2).b2(storyItem.views.recent_viewers.get(i4).longValue());
                        if (b2 != null) {
                            this.v2.b(i5, this.w2, b2);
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
                        n02Var = this.v2;
                        if (i6 >= i) {
                            break;
                        }
                        n02Var.b(i6, this.w2, null);
                        i6++;
                    }
                    n02Var.a(false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.H(',', "Views", storyItem.views.views_count));
                    if (storyItem.views.reactions_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        mo2 mo2Var = new mo2(R.drawable.mini_views_likes, 0);
                        mo2Var.y = -53704;
                        mo2Var.n = ol.M(0.2f);
                        spannableStringBuilder.setSpan(mo2Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.reactions_count));
                    }
                    if (storyItem.views.forwards_count > 0) {
                        spannableStringBuilder.append((CharSequence) "  d ");
                        mo2 mo2Var2 = new mo2(R.drawable.mini_repost_story, 0);
                        mo2Var2.y = -14161823;
                        mo2Var2.n = ol.M(0.2f);
                        spannableStringBuilder.setSpan(mo2Var2, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
                        spannableStringBuilder.append((CharSequence) String.valueOf(storyItem.views.forwards_count));
                    }
                    this.u2.setText(spannableStringBuilder);
                    n02 n02Var2 = this.v2;
                    if (i5 == 0) {
                        n02Var2.setVisibility(8);
                        this.u2.setTranslationX(ol.M(16.0f));
                    } else {
                        n02Var2.setVisibility(0);
                        this.u2.setTranslationX(ol.M(10.0f) + cq1.h(i5, 1, ol.M(20.0f), ol.M(24.0f) + ol.M(13.0f)));
                    }
                    this.z2.setVisibility(0);
                }
                na8Var.getLayoutParams().width = ol.M(40.0f);
                this.I0.requestLayout();
                return;
            }
            if (storyViews == null) {
                storyViews = new TL_stories.TL_storyViews();
                storyItem.views = storyViews;
            }
            if (storyViews.views_count <= 0) {
                storyViews.views_count = 1;
            }
            tn tnVar = this.L0;
            if (tnVar == null || (i2 = storyViews.forwards_count) <= 0) {
                this.P0 = false;
            } else {
                tnVar.t(Integer.toString(i2), z && this.P0, true);
                this.P0 = true;
            }
            int i7 = storyItem.views.reactions_count;
            if (i7 > 0) {
                this.K0.t(Integer.toString(i7), z && this.O0, true);
                this.O0 = true;
                z2 = true;
            } else {
                this.O0 = false;
                z2 = false;
            }
            if (!z) {
                this.M0.e(true, z2 ? 1.0f : 0.0f);
                tm tmVar = this.N0;
                if (tmVar != null) {
                    tmVar.e(true, this.P0 ? 1.0f : 0.0f);
                }
            }
            TLRPC.Chat M0 = yg7.s1(this.w2).M0(Long.valueOf(-this.v1));
            if (!(this.y1 && (ne2.q(M0) || ne2.s0(M0))) && storyItem.views.views_count > 0) {
                this.u2.setText(gibVar.O0 == null ? of6.M0(2131747841, null) : of6.M0(2131747840, null));
                this.u2.setTranslationX(ol.M(16.0f));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "d  ");
                spannableStringBuilder2.setSpan(new mo2(R.drawable.filled_views, 0), spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                spannableStringBuilder2.append((CharSequence) ol.p0(storyItem.views.views_count, 0));
                this.u2.setText(spannableStringBuilder2);
            } else {
                this.u2.setText("");
            }
            na8Var.getLayoutParams().width = (int) (ol.M(40.0f) + (this.O0 ? this.K0.d + ol.M(4.0f) : 0.0f));
            ((ViewGroup.MarginLayoutParams) this.Q1.getLayoutParams()).rightMargin = ol.M(40.0f) + na8Var.getLayoutParams().width;
            na8 na8Var2 = this.J0;
            if (na8Var2 != null) {
                na8Var2.getLayoutParams().width = (int) (ol.M(40.0f) + (this.P0 ? this.L0.d + ol.M(4.0f) : 0.0f));
                ((ViewGroup.MarginLayoutParams) this.Q1.getLayoutParams()).rightMargin += na8Var2.getLayoutParams().width;
                na8Var2.requestLayout();
            }
            this.Q1.requestLayout();
            na8Var.requestLayout();
            this.v2.setVisibility(8);
            this.z2.setVisibility(8);
            TL_stories.StoryItem storyItem2 = mb8Var.a;
            qa8 qa8Var = this.d1;
            if (storyItem2 == null) {
                qa8Var.getClass();
                return;
            }
            for (int i8 = 0; i8 < qa8Var.getChildCount(); i8++) {
                if (qa8Var.getChildAt(i8) instanceof vfb) {
                    ((vfb) qa8Var.getChildAt(i8)).c(storyItem2.views, z);
                }
            }
        }
    }

    public final void l0() {
        if (this.C2 == null) {
            d51 d51Var = new d51(this, getContext(), this.v0);
            this.C2 = d51Var;
            d51Var.d3 = new ja8(this);
            d51Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            d51 d51Var2 = this.C2;
            d51Var2.X0 = true;
            d51Var2.v0();
            d51 d51Var3 = this.C2;
            d51Var3.Y0 = new ka8(this);
            d51Var3.j0().setText(this.V1.getFieldText());
        }
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    public final void l1() {
        /*
            Method dump skipped, instructions count: 1591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nb8.l1():void");
    }

    public final void m0() {
        if (this.R1 != null || getContext() == null) {
            return;
        }
        so2 so2Var = new so2(getContext(), this.B3);
        this.R1 = so2Var;
        so2Var.setOnClickListener(new u98(this, (byte) 5));
        addView(this.R1, sye.d(46, 42.0f, 83, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void n0() {
        w73 w73Var = this.v0;
        fa8 fa8Var = new fa8(this, ol.X(getContext()), this, new nv0(w73Var, (byte) 4));
        this.V1 = fa8Var;
        zv3 editField = fa8Var.getEditField();
        editField.getClass();
        rv3 rv3Var = new rv3(editField, (byte) 0);
        editField.u0 = rv3Var;
        rv3Var.q(true);
        editField.u0.u(editField.y0);
        editField.u0.w(editField.getPaint().getTextSize());
        rv3 rv3Var2 = new rv3(editField, (byte) 1);
        editField.v0 = rv3Var2;
        rv3Var2.b = 5;
        rv3Var2.u(editField.y0);
        editField.v0.w(editField.getPaint().getTextSize());
        this.V1.getEditField().setScaleX(0.0f);
        this.V1.setOverrideKeyboardAnimation(true);
        this.V1.setClipChildren(false);
        this.V1.setDelegate(new ga8(this));
        setDelegate(this.V1);
        fa8 fa8Var2 = this.V1;
        fa8Var2.j6 = false;
        fa8Var2.k6 = true;
        if (this.I1.f) {
            fa8Var2.G1(false, false, false);
        } else {
            fa8Var2.G1(true, true, false);
        }
        this.V1.updateColors();
        fa8 fa8Var3 = this.V1;
        fa8Var3.l6 = true;
        addView(fa8Var3, sye.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        if (this.H3 != null) {
            this.V1.H2(false);
        }
        this.V1.v3 = this.t2;
        z30 z30Var = this.G2;
        ((ArrayList) z30Var.g).add(this.W0);
        ((ArrayList) z30Var.g).add(this);
        if (this.U0) {
            this.V1.j1();
        }
        j0(false);
        if (C0()) {
            this.V1.setVisibility(8);
        }
        w02 w02Var = new w02(getContext(), w73Var, this.B3, this.z3);
        this.W1 = w02Var;
        w02Var.setOnClickListener(new r98(this, (byte) 2));
        addView(this.W1, sye.e(57, ds7.W4, 85));
        this.W1.setVisibility(8);
        this.V1.setSideButtonsForAttach(this.W1);
        this.C0 = getChildCount();
    }

    public final void o0() {
        if (this.d2 != null) {
            return;
        }
        wdb wdbVar = new wdb(getContext(), this.v0);
        this.d2 = wdbVar;
        wdbVar.setOnClickListener(new u98(this, (byte) 7));
        this.d2.setAlpha(0.0f);
        this.d2.setVisibility(8);
        addView(this.d2, sye.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U0 = true;
        this.Y0.I();
        this.a1.I();
        this.Z0.I();
        this.f3.I();
        this.h3.I();
        fa8 fa8Var = this.V1;
        if (fa8Var != null) {
            fa8Var.j1();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b1;
            if (i >= arrayList.size()) {
                ds7.f(this.w2).b(this, ds7.T);
                ds7.f(this.w2).b(this, ds7.F2);
                ds7.f(this.w2).b(this, ds7.y5);
                ds7.f(this.w2).b(this, ds7.n3);
                ds7.f(this.w2).b(this, ds7.A5);
                ds7.f(this.w2).b(this, ds7.G5);
                ds7.f(this.w2).b(this, ds7.c3);
                ds7.f(this.w2).b(this, ds7.j3);
                ds7.f(this.w2).b(this, ds7.E);
                ds7.e().b(this, ds7.l4);
                return;
            }
            ((y89) arrayList.get(i)).b(true);
            i++;
        }
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U0 = false;
        this.Y0.K();
        this.a1.K();
        this.Z0.K();
        this.f3.K();
        this.h3.K();
        fa8 fa8Var = this.V1;
        if (fa8Var != null) {
            fa8Var.i1();
        }
        dm dmVar = this.i3;
        if (dmVar != null) {
            dmVar.o(this);
            this.i3 = null;
        }
        fm fmVar = this.g3;
        if (fmVar != null) {
            fmVar.d(this);
            this.g3 = null;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b1;
            if (i >= arrayList.size()) {
                ds7.f(this.w2).n(this, ds7.T);
                ds7.f(this.w2).n(this, ds7.F2);
                ds7.f(this.w2).n(this, ds7.y5);
                ds7.f(this.w2).n(this, ds7.n3);
                ds7.f(this.w2).n(this, ds7.A5);
                ds7.f(this.w2).n(this, ds7.G5);
                ds7.f(this.w2).n(this, ds7.c3);
                ds7.f(this.w2).n(this, ds7.j3);
                ds7.f(this.w2).n(this, ds7.E);
                ds7.e().n(this, ds7.l4);
                return;
            }
            ((y89) arrayList.get(i)).b(false);
            i++;
        }
    }

    @Override // osa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.r1.d.setBounds(0, 0, getMeasuredWidth(), ol.M(72.0f));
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
        q99 q99Var;
        ha8 ha8Var;
        gib gibVar = this.D0;
        if (gibVar.b) {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = ol.m;
        }
        byte b = 0;
        if (this.E1 && this.T2 == null) {
            this.s2 = ((xhb) this.K1).d.q0;
        } else {
            this.s2 = 0;
        }
        int size = gibVar.b ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i2) + this.s2;
        int size2 = (int) ((View.MeasureSpec.getSize(i) * 16.0f) / 9.0f);
        if (size <= size2 || size2 > size) {
            size2 = size;
        }
        if (this.s2 < ol.M(20.0f)) {
            this.s2 = 0;
        }
        int i3 = this.s2;
        q99 q99Var2 = this.l3;
        if (q99Var2 == null || q99Var2.getReactionsWindow() == null || this.l3.getReactionsWindow().r) {
            fa8 fa8Var = this.V1;
            if (fa8Var != null && (fa8Var.U0() || this.V1.Z3)) {
                int measuredHeight = this.V1.getEmojiView().getMeasuredHeight();
                fa8 fa8Var2 = this.V1;
                if (measuredHeight == 0) {
                    i3 = fa8Var2.getEmojiPadding();
                } else if (fa8Var2.o4) {
                    fa8Var2.R();
                    i3 = this.V1.getStickersExpandedHeight();
                } else {
                    i3 = fa8Var2.getVisibleEmojiPadding();
                }
            }
        } else {
            this.l3.getReactionsWindow().c.animate().translationY(-this.s2).setDuration(250L).setInterpolator(hb.w).start();
            i3 = 0;
        }
        boolean z2 = this.p2;
        int i4 = this.i2;
        kb8 kb8Var = this.i1;
        byte b2 = 1;
        if (i4 != i3) {
            this.p2 = false;
            mb8 mb8Var = this.I1;
            if (i3 <= 0 || !this.E1) {
                f = 8.0f;
                fa8 fa8Var3 = this.V1;
                if (fa8Var3 != null) {
                    gib.N(this.v1, mb8Var.a, fa8Var3.getEditText());
                }
            } else {
                this.p2 = true;
                this.c3 = false;
                this.n2 = i3;
                if (this.Z1 == null) {
                    f = 8.0f;
                    q99 q99Var3 = new q99(1, this.w2, new nv0(this.v0, (byte) 6), getContext(), LaunchActivity.Q());
                    this.Z1 = q99Var3;
                    q99Var3.setHint(of6.M0(this.y1 ? 2131744306 : 2131744143, null));
                    q99 q99Var4 = this.Z1;
                    q99Var4.O0 = true;
                    addView(q99Var4, this.C0, sye.d(-2, 72.0f, 49, 0.0f, 0.0f, 0.0f, 64.0f));
                    this.Z1.setDelegate(new pa8(this));
                    this.Z1.m(null, null, true);
                } else {
                    f = 8.0f;
                }
                this.Z1.setFragment(LaunchActivity.Q());
                this.Z1.setHint(of6.M0(this.y1 ? 2131744306 : 2131744143, null));
                aa9 aa9Var = aa9.B;
                if (aa9Var != null) {
                    aa9Var.l = true;
                }
                aa9 aa9Var2 = aa9.C;
                if (aa9Var2 != null) {
                    aa9Var2.l = true;
                }
            }
            fa8 fa8Var4 = this.V1;
            if (fa8Var4 != null) {
                fa8Var4.b2(mb8Var.f && !x0(true) && this.p2, true);
            }
            if (this.p2 && (ha8Var = this.X2) != null) {
                ha8Var.setVisibility(0);
            }
            if (!this.p2 && (q99Var = this.Z1) != null) {
                q99Var.k();
            }
            kb8Var.setEnabled(!this.p2);
            if (this.V1 != null) {
                ol.U3(null, !this.p2, 0.1f, true, true);
            }
            if (this.E1 && this.p2) {
                gib gibVar2 = ((xhb) this.K1).d;
                if (!gibVar2.y) {
                    gibVar2.y = true;
                    gibVar2.U();
                }
            }
            this.i2 = i3;
            ValueAnimator valueAnimator = this.j2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.H2.d();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B2, i3);
            this.j2 = ofFloat;
            ofFloat.addUpdateListener(new x98(this, b));
            this.j2.addListener(new da8(this, b2));
            boolean z3 = this.p2;
            ValueAnimator valueAnimator2 = this.j2;
            if (z3) {
                valueAnimator2.setDuration(250L);
                this.j2.setInterpolator(hb.w);
                gibVar.h();
            } else {
                valueAnimator2.setDuration(500L);
                this.j2.setInterpolator(j63.h);
            }
            this.j2.start();
            boolean z4 = this.p2;
            if (z4 != z2) {
                if (z4) {
                    qp qpVar = this.J1;
                    Canvas canvas = (Canvas) qpVar.b;
                    Bitmap bitmap = (Bitmap) qpVar.c;
                    y0(canvas, bitmap.getWidth(), bitmap.getHeight());
                    if (ol.B(ol.J0(bitmap)) < 0.15f) {
                        canvas.drawColor(lo2.o(-1, ds7.m1));
                    }
                    Utilities.blurBitmap(bitmap, 3);
                    Utilities.blurBitmap(bitmap, 3);
                    if (mb8Var.f) {
                        ek5 ek5Var = this.X1;
                        if (ek5Var != null) {
                            if (!ek5Var.W) {
                                removeView(ek5Var);
                            }
                        }
                        if (!x0(true) && yg7.e1().getInt("taptostoryhighlighthint", 0) < 3) {
                            yg7.e1().edit().putInt("taptostoryhighlighthint", yg7.e1().getInt("taptostoryhighlighthint", 0) + 1).apply();
                            ek5 ek5Var2 = new ek5(getContext(), 3);
                            this.X1 = ek5Var2;
                            ek5Var2.u(of6.M0(2131748556, null));
                            this.X1.setPadding(ol.M(f), 0, ol.M(f), 0);
                            ek5 ek5Var3 = this.X1;
                            ek5Var3.L = Layout.Alignment.ALIGN_OPPOSITE;
                            ek5Var3.r0 = new c78(this, ek5Var2, (byte) 4);
                            addView(ek5Var3, sye.e(-1, 100, 87));
                            this.X1.w();
                            l1();
                        }
                    }
                } else {
                    fa8 fa8Var5 = this.V1;
                    if (fa8Var5 != null) {
                        fa8Var5.getEditField().clearFocus();
                    }
                    ek5 ek5Var4 = this.X1;
                    if (ek5Var4 != null) {
                        ek5Var4.f(true);
                    }
                }
                this.o2 = true;
            } else {
                this.o2 = false;
            }
        } else {
            f = 8.0f;
        }
        fa8 fa8Var6 = this.V1;
        if (fa8Var6 != null && fa8Var6.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) this.V1.getEmojiView().getLayoutParams()).gravity = 80;
        }
        sa8 sa8Var = this.W0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sa8Var.getLayoutParams();
        layoutParams2.height = size2;
        boolean z5 = size - size2 > ol.M(64.0f);
        this.r2 = z5;
        int M2 = (size - ((z5 ? ol.M(64.0f) : 0) + size2)) >> 1;
        layoutParams2.topMargin = M2;
        if (this.r2) {
            this.E2 = (((-M2) + size) - size2) - ol.M(64.0f);
        } else {
            this.E2 = ((-M2) + size) - size2;
        }
        if (this.r2 != this.q2) {
            sa8Var.setLayoutParams(layoutParams2);
        }
        na8 na8Var = this.Q1;
        if (na8Var != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) na8Var.getLayoutParams();
            if (this.r2) {
                layoutParams3.topMargin = ol.M(f) + M2 + size2;
            } else {
                layoutParams3.topMargin = (M2 + size2) - ol.M(48.0f);
            }
        }
        xb xbVar = this.V2;
        if (xbVar != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) xbVar.getLayoutParams();
            boolean z6 = this.r2;
            xb xbVar2 = this.V2;
            if (z6) {
                c = 0;
                xbVar2.setTextColor(lo2.f(0.5f, -16777216, -1));
                layoutParams4.topMargin = ol.M(12.0f) + M2 + size2;
                rVar = this.D2;
                if (rVar != null) {
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) rVar.getLayoutParams();
                    if (i3 == 0) {
                        layoutParams5.bottomMargin = cn9.f(64.0f, M2 + size2, size);
                    } else {
                        layoutParams5.bottomMargin = ol.M(64.0f) + i3;
                    }
                }
                z = this.r2;
                wa8 wa8Var = this.E0;
                LinearLayout linearLayout = this.I0;
                if (z) {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ((M2 + size2) - ol.M(12.0f)) - ol.M(40.0f);
                    int M3 = this.w1 ? ol.M(40.0f) : ol.M(56.0f);
                    ((FrameLayout.LayoutParams) wa8Var.getLayoutParams()).bottomMargin = M3;
                    if (this.q2 != this.r2) {
                        wa8Var.setLayoutParams((FrameLayout.LayoutParams) wa8Var.getLayoutParams());
                    }
                    wa8Var.u0 = M3;
                } else {
                    ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = ol.M(12.0f) + M2 + size2;
                    ((FrameLayout.LayoutParams) wa8Var.getLayoutParams()).bottomMargin = ol.M(f);
                    if (this.q2 != this.r2) {
                        wa8Var.setLayoutParams((FrameLayout.LayoutParams) wa8Var.getLayoutParams());
                    }
                    wa8Var.u0 = ol.M(f);
                }
                this.P2 = true;
                M = ol.M(48.0f);
                if (this.w0.getVisibility() == 0) {
                    M += ol.M(60.0f);
                }
                if (this.s0.getVisibility() == 0) {
                    M += ol.M(40.0f);
                }
                cg0 cg0Var = kb8Var.b;
                TextView[] textViewArr = kb8Var.c;
                layoutParams = (FrameLayout.LayoutParams) cg0Var.getLayoutParams();
                if (layoutParams.rightMargin != M) {
                    int i5 = (int) M;
                    layoutParams.rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[c].getLayoutParams()).rightMargin = i5;
                    ((FrameLayout.LayoutParams) textViewArr[1].getLayoutParams()).rightMargin = i5;
                    kb8Var.forceLayout();
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                this.q2 = this.r2;
            }
            xbVar2.setTextColor(lo2.o(-1, ds7.U2));
            layoutParams4.topMargin = ((M2 + size2) - ol.M(12.0f)) - ol.M(40.0f);
        }
        c = 0;
        rVar = this.D2;
        if (rVar != null) {
        }
        z = this.r2;
        wa8 wa8Var2 = this.E0;
        LinearLayout linearLayout2 = this.I0;
        if (z) {
        }
        this.P2 = true;
        M = ol.M(48.0f);
        if (this.w0.getVisibility() == 0) {
        }
        if (this.s0.getVisibility() == 0) {
        }
        cg0 cg0Var2 = kb8Var.b;
        TextView[] textViewArr2 = kb8Var.c;
        layoutParams = (FrameLayout.LayoutParams) cg0Var2.getLayoutParams();
        if (layoutParams.rightMargin != M) {
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.q2 = this.r2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.k2 = -1.0f;
        this.P2 = true;
        invalidate();
    }

    public final void p0() {
        if (this.U1 != null || getContext() == null) {
            return;
        }
        un7 un7Var = new un7(getContext(), this.B3);
        this.U1 = un7Var;
        un7Var.setOnClickListener(new u98(this, (byte) 9));
        un7 un7Var2 = this.U1;
        wd6 wd6Var = wd6.N;
        boolean z = true;
        un7Var2.b(wd6Var != null && wd6Var.r(), false);
        un7 un7Var3 = this.U1;
        wd6 wd6Var2 = wd6.N;
        if (wd6Var2 != null && !wd6Var2.G) {
            z = false;
        }
        un7Var3.a(z, false);
        addView(this.U1, sye.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
    }

    public final void q0() {
        if (this.T1 != null || getContext() == null) {
            return;
        }
        this.S1 = new yz7(getContext(), this.w2);
        zz7 zz7Var = new zz7(getContext(), this.S1, this.B3);
        this.T1 = zz7Var;
        zz7Var.setOnClickListener(new u98(this, (byte) 10));
        this.T1.setOnLongClickListener(new w98(this, (byte) 1));
        addView(this.T1, sye.d(46, 42.0f, 85, 7.0f, 0.0f, 7.0f, 3.0f));
        addView(this.S1, sye.d(ds7.d3, 200.0f, 85, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void r0() {
        if (this.a2 != null) {
            return;
        }
        if (this.V1 == null) {
            n0();
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.a2 = linearLayout;
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(1.35f);
        imageView.setScaleY(1.35f);
        imageView.setImageResource(R.drawable.mini_switch_lock);
        imageView.setColorFilter(new PorterDuffColorFilter(-8026747, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(getContext());
        this.b2 = textView;
        textView.setTextColor(-8026747);
        this.b2.setTextSize(1, 16.0f);
        this.b2.setText(of6.M0(this.y1 ? 2131744305 : 2131744133, null));
        TextView textView2 = new TextView(getContext());
        this.c2 = textView2;
        textView2.setTextColor(-1);
        this.c2.setTextSize(1, 12.0f);
        TextView textView3 = this.c2;
        int M = ol.M(40.0f);
        textView3.setBackground(wtb.i0(M, M, M, M, 452984831, 855638015, 855638015));
        this.c2.setGravity(17);
        d5f.a(this.c2);
        this.c2.setText(of6.M0(2131744132, null));
        this.c2.setPadding(ol.M(7.0f), 0, ol.M(7.0f), 0);
        this.a2.addView(imageView, sye.t(22, 22, 16, 12, 1, 4, 0));
        this.a2.addView(this.b2, sye.s(-2, -2, 16, 0.0f, -0.33f, 0.0f, 0.0f));
        this.a2.addView(this.c2, sye.s(-2, 19, 16, 5.0f, -0.33f, 0.0f, 0.0f));
        this.V1.addView(this.a2, sye.d(-1, -1.0f, ds7.D1, 14.0f, 0.0f, 8.0f, 0.0f));
    }

    public final void s0() {
        if (this.V2 != null) {
            return;
        }
        xb xbVar = new xb(getContext(), (byte) 29);
        this.V2 = xbVar;
        xbVar.setTextSize(1, 14.0f);
        this.V2.setTextColor(lo2.f(0.5f, -16777216, -1));
        this.V2.setGravity(19);
        this.V2.setText(of6.M0(2131744131, null));
        addView(this.V2, sye.d(-2, 40.0f, 3, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public void setAccount(int i) {
        this.w2 = i;
        this.M1 = yg7.s1(i).e0;
        this.e1.b = i;
        q99 q99Var = this.Z1;
        if (q99Var != null) {
            q99Var.setCurrentAccount(i);
            this.Z1.m(null, null, true);
        }
        q99 q99Var2 = this.l3;
        if (q99Var2 != null) {
            q99Var2.setCurrentAccount(i);
        }
    }

    public void setActive(boolean z) {
        Q0(0L, z);
    }

    public void setDelegate(ib8 ib8Var) {
        this.K1 = ib8Var;
    }

    public void setIsVisible(boolean z) {
        if (this.Z2 != z) {
            this.Z2 = z;
            if (z) {
                this.Y0.i1 = 1.0f;
                j0(false);
            }
        }
    }

    public void setLongpressed(boolean z) {
        if (this.E1) {
            this.F2 = z;
            invalidate();
        }
    }

    public void setOffset(float f) {
        boolean z = f == 0.0f;
        if (this.V0 != z) {
            this.V0 = z;
            this.W0.invalidate();
            if (this.E1 && this.D0.a && Build.VERSION.SDK_INT < 33) {
                y87 y87Var = this.P3;
                if (z) {
                    ol.r(y87Var);
                    ol.e3(y87Var, 250L);
                } else {
                    ol.r(y87Var);
                    gib gibVar = ((xhb) this.K1).d;
                    gibVar.l1 = true;
                    gibVar.U();
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.L1 != z) {
            this.L1 = z;
            ul ulVar = this.Y0;
            if (z) {
                ulVar.x0();
                ulVar.u0 = false;
            } else {
                ulVar.w0(false);
                ulVar.u0 = true;
            }
            this.R0 = 0L;
            this.W0.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0() {
        if (this.Q1 != null) {
            return;
        }
        na8 na8Var = new na8(this, getContext(), (byte) 0);
        this.Q1 = na8Var;
        na8Var.setClickable(true);
        addView(this.Q1, sye.d(-1, 48.0f, 48, 0.0f, 0.0f, 136.0f, 0.0f));
        y81 y81Var = new y81(this, getContext());
        this.z2 = y81Var;
        y81Var.setOnClickListener(new u98(this, (byte) 8));
        this.Q1.addView(this.z2, sye.d(-1, 32.0f, 0, 9.0f, 11.0f, 0.0f, 0.0f));
        n02 n02Var = new n02((byte) 1, getContext(), 0 == true ? 1 : 0);
        this.v2 = n02Var;
        n02Var.setAvatarsTextSize(ol.M(18.0f));
        this.Q1.addView(this.v2, sye.d(-1, 28.0f, 0, 13.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.u2 = textView;
        textView.setTextSize(1, 14.0f);
        this.u2.setTextColor(-1);
        this.Q1.addView(this.u2, sye.d(-2, -2.0f, 0, 0.0f, 16.0f, 0.0f, 9.0f));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(this.r1.s);
        y81 y81Var2 = this.z2;
        int M = ol.M(15.0f);
        int o = lo2.o(-1, ds7.E1);
        y81Var2.setBackground(wtb.i0(M, M, M, M, 0, o, o));
        imageView.setBackground(wtb.N(lo2.o(-1, ds7.E1), -ol.M(2.0f), -ol.M(2.0f)));
    }

    public final void u0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        if (C0() || this.I1.f) {
            return;
        }
        boolean p = xgc.h(this.w2).p();
        w73 w73Var = this.v0;
        if (p) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, of6.M0(2131744530, null), false, w73Var).setOnClickListener(new u98(this, (byte) 12));
            return;
        }
        Drawable drawable = getContext().getDrawable(R.drawable.msg_gallery_locked2);
        drawable.setColorFilter(new PorterDuffColorFilter(lo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        ba8 ba8Var = new ba8(getContext().getDrawable(R.drawable.msg_stealth_locked), drawable, (byte) 0);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stories_stealth2, of6.M0(2131744530, null), false, w73Var);
        c.setOnClickListener(new u98(this, (byte) 13));
        c.setIcon(ba8Var);
    }

    public final void v0() {
        if (this.U2 != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        textView.setTypeface(ol.o());
        textView.setGravity(1);
        textView.setTextSize(1, 16.0f);
        textView.setText(of6.M0(2131744093, null));
        int i = wtb.G6;
        w73 w73Var = this.v0;
        uub.X(textView, i, w73Var);
        TextView textView2 = new TextView(getContext());
        d5f.a(textView2);
        textView2.setText(of6.M0(2131754215, null));
        int i2 = wtb.Ji;
        uub.X(textView2, i2, w73Var);
        textView2.setPadding(ol.M(16.0f), ol.M(12.0f), ol.M(16.0f), ol.M(12.0f));
        textView2.setGravity(17);
        textView2.setTypeface(ol.o());
        textView2.setTextSize(1, 15.0f);
        int M = ol.M(8.0f);
        int i3 = wtb.Fi;
        int v0 = wtb.v0(i3, w73Var);
        int o = lo2.o(wtb.v0(i2, w73Var), 30);
        eg0 i0 = wtb.i0(M, M, M, M, v0, o, o);
        qub M2 = uub.M(i3);
        qub g = uub.g(i2, 30);
        textView2.setBackground(i0);
        uub.j(textView2, i0, M2, g, w73Var);
        textView2.setOnClickListener(new u98(this, (byte) 6));
        linearLayout.addView(textView, sye.o(-1, -2));
        linearLayout.addView(textView2, sye.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, sye.d(-1, -2.0f, 17, 72.0f, 0.0f, 72.0f, 0.0f));
        this.W0.addView(frameLayout);
        this.U2 = frameLayout;
    }

    public final void w0() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.v0, getContext());
        String M0 = of6.M0(C0() ? 2131751521 : 2131751444, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(C0() ? 2131751522 : 2131751445, null);
        alertDialog$Builder.j(of6.M0(2131751555, null), new r98(this, b));
        alertDialog$Builder.g(of6.M0(2131752562, null), new qt7((byte) 26));
        ((xhb) this.K1).h(pdVar);
        pdVar.h();
    }

    public final boolean x0(boolean z) {
        wd6 wd6Var;
        TLRPC.Peer l;
        long e = xgc.h(this.w2).e();
        long j = this.v1;
        gib gibVar = this.D0;
        if (j >= 0) {
            if (gibVar == null || (wd6Var = gibVar.B0) == null || !wd6Var.o()) {
                return false;
            }
            return !z || (l = gibVar.B0.l()) == null || this.v1 == uh3.n(l) || uh3.n(l) == e || this.v1 == e;
        }
        wd6 wd6Var2 = gibVar.B0;
        if (wd6Var2 == null || !z) {
            return false;
        }
        TLRPC.Peer l2 = wd6Var2.l();
        TLRPC.Chat M0 = yg7.s1(this.w2).M0(Long.valueOf(-this.v1));
        if (gibVar.B0.o() || ne2.w(14, M0)) {
            return l2 == null || this.v1 == uh3.n(l2) || uh3.n(l2) == xgc.h(this.w2).e();
        }
        return false;
    }

    public final void y0(Canvas canvas, int i, int i2) {
        z30 z30Var = this.G2;
        if (((ux) z30Var.e) != null) {
            if (((SurfaceView) z30Var.d) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                if (Build.VERSION.SDK_INT >= 24) {
                    ol.z0((SurfaceView) z30Var.d, createBitmap);
                }
                if (createBitmap != null) {
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                    return;
                }
                return;
            }
            TextureView textureView = (TextureView) z30Var.f;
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
        sa8 sa8Var = this.W0;
        canvas.scale(i / sa8Var.getMeasuredWidth(), i2 / sa8Var.getMeasuredHeight());
        this.Y0.h(canvas, null);
        canvas.restore();
    }

    public final void z0(pfb pfbVar, TL_stories.StoryItem storyItem) {
        ib8 ib8Var = this.K1;
        rfb rfbVar = new rfb(getContext(), storyItem.pinned ? ConnectionsManager.DEFAULT_DATACENTER_ID : storyItem.expire_date - storyItem.date, this.v0);
        rfbVar.M0(pfbVar);
        is1 is1Var = rfbVar.h1;
        if (is1Var != null) {
            for (View view : is1Var.getViewPages()) {
                if (view instanceof mfb) {
                    ((mfb) view).f(false);
                }
            }
        }
        rfbVar.G0(true);
        rfbVar.J1 = new pq6(this, storyItem, (byte) 27);
        ((xhb) ib8Var).h(rfbVar);
    }
}
